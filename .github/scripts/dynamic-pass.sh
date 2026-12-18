#!/usr/bin/env bash
# Runs inside reactivecircus/android-emulator-runner. That action executes each
# line of its `script` input as a separate `sh -c`, so state such as `cd` and
# variables does not survive between lines. Keeping the logic in this file gives
# us normal shell semantics.
set -eu

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
cd "$ROOT"

mkdir -p out/dynamic
cd out/dynamic
cp ../../dmr.apk .

timeout 120 adb wait-for-device
adb root || true
timeout 120 adb wait-for-device
adb shell whoami || true

FRIDA_VER=$(frida --version)
echo "frida client: $FRIDA_VER"
curl -fsSL -o frida-server.xz \
  "https://github.com/frida/frida/releases/download/${FRIDA_VER}/frida-server-${FRIDA_VER}-android-x86_64.xz"
unxz -f frida-server.xz
adb push frida-server /data/local/tmp/frida-server
adb shell chmod 755 /data/local/tmp/frida-server
adb shell "/data/local/tmp/frida-server >/dev/null 2>&1 &"

for _ in $(seq 1 15); do
  if frida-ps -U >/dev/null 2>&1; then
    break
  fi
  sleep 2
done
if ! frida-ps -U >/dev/null 2>&1; then
  echo "::error::frida-server did not start on the emulator"
  exit 1
fi
frida-ps -U | head -30 || true

adb install -r dmr.apk

# A provided package may not match the APK; only trust it if it is installed.
if [ -n "${PKG:-}" ] && ! adb shell pm list packages | tr -d '\r' | grep -qx "package:$PKG"; then
  echo "::warning::package '$PKG' not installed; auto-detecting from APK"
  PKG=""
fi
if [ -z "${PKG:-}" ]; then
  PKG=$(aapt dump badging dmr.apk | sed -n "s/.*package: name='\([^']*\)'.*/\1/p")
fi
if [ -z "${PKG:-}" ]; then
  PKG=$(adb shell pm list packages | tr -d '\r' | sed 's/package://' | head -1)
fi
if [ -z "${PKG:-}" ]; then
  echo "::error::could not determine the package name"
  exit 1
fi
if ! adb shell pm list packages | tr -d '\r' | grep -qx "package:$PKG"; then
  echo "::error::package '$PKG' is not installed"
  exit 1
fi
echo "testing package: $PKG"
echo "$PKG" > package.txt

cat > hook.js <<'JS'
console.log("[*] hook loaded");
Java.perform(function () {
  function hookIfaces() {
    Java.enumerateLoadedClasses({
      onMatch: function (cls) {
        try {
          var c = Java.use(cls);
          var ifaces = c.class.getInterfaces();
          for (var i = 0; i < ifaces.length; i++) {
            var n = ifaces[i].getName();
            if (n === "okhttp3.Interceptor" || n === "okhttp3.Call" || n === "retrofit2.Call") {
              console.log("[iface] " + cls + " implements " + n);
            }
          }
        } catch (e) { }
      },
      onComplete: function () { console.log("[*] class scan done"); }
    });
  }
  setTimeout(hookIfaces, 1000);

  // framework-level wiretap (unobfuscated)
  try {
    var Log = Java.use("android.util.Log");
    ["d","e","i","w","v"].forEach(function (ch) {
      Log[ch].overload("java.lang.String","java.lang.String").implementation =
        function (t, m) { console.log("[" + ch + "] " + t + ": " + m); return this[ch](t, m); };
    });
  } catch (e) { console.log("log hook failed: " + e); }

  // okhttp presence check (signature-based, not name-based)
  try {
    var Req = Java.use("okhttp3.Request");
    var bu = Req.Builder;
    console.log("[*] okhttp3.Request.Builder available");
  } catch (e) { console.log("okhttp not loaded yet: " + e); }
});
JS

# console.log goes to stdout — redirect, don't use -o
# frida 17 resumes after spawning by default; --no-pause was removed
frida -U -f "$PKG" -l hook.js > frida.log 2>&1 &
FPID=$!
sleep 3
if ! kill -0 "$FPID" 2>/dev/null; then
  echo "::error::Frida exited during startup"
  head -100 frida.log || true
  exit 1
fi
sleep 17
# simple interaction: launch + swipe (edit for the actual app)
adb shell monkey -p "$PKG" -c android.intent.category.LAUNCHER 1 || true
sleep 5
adb shell input swipe 540 1600 540 600 200 || true
sleep 3
kill "$FPID" 2>/dev/null || true
wait "$FPID" 2>/dev/null || true

echo "=== frida log (head) ==="
head -100 frida.log || true
if ! grep -q "hook loaded" frida.log; then
  echo "::error::Frida did not load hook.js into $PKG"
  exit 1
fi
if grep -qiE "frida: error:|failed to (spawn|connect|attach)|unable to connect" frida.log; then
  echo "::error::Frida could not attach to $PKG"
  exit 1
fi
