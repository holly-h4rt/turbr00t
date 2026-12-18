package acr.browser.lightning.database.passwords;

import i.f30;
import i.sw0;
import i.tw0;
import i.x11;
import i.zw1;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class PasswordCredentialTarget {
    private static final int HTTPS_PORT = 443;
    private static final int HTTP_PORT = 80;

    private PasswordCredentialTarget() {
    }

    public static boolean browserUrlMatches(String str, String str2) {
        String normalizeBrowserUrl = normalizeBrowserUrl(str);
        return normalizeBrowserUrl != null && normalizeBrowserUrl.equals(normalizeStoredTarget(str2));
    }

    public static boolean browserUrlMatches(String str, String str2, boolean z) {
        return browserUrlMatches(str, str2) && (!z || isHttpsUrl(str));
    }

    private static String buildOrigin(String str, String str2, int i2) {
        StringBuilder m5294 = f30.m5294(str, "://");
        m5294.append(buildTarget(str2, -1));
        m5294.append(i2 == defaultPort(str) ? "" : f30.m5276(i2, ":"));
        return m5294.toString();
    }

    private static String buildTarget(String str, int i2) {
        if (str.indexOf(58) >= 0) {
            str = f30.m5288("[", str, "]");
        }
        return str.concat(i2 > 0 ? f30.m5276(i2, ":") : "");
    }

    private static boolean containsControlCharacter(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (Character.isISOControl(str.charAt(i2))) {
                return true;
            }
        }
        return false;
    }

    private static String defaultManualScheme(String str) {
        tw0 parse = parse(f30.m5292("https://", str));
        if (parse == null) {
            return "https";
        }
        String str2 = parse.f14279;
        x11 x11Var = x11.f16020;
        return (x11Var.m9867(str2.endsWith(".") ? f30.m5277(1, 0, str2) : str2) || x11Var.m9869(str2)) ? "http" : "https";
    }

    private static int defaultPort(String str) {
        if ("https".equals(str)) {
            return HTTPS_PORT;
        }
        return 80;
    }

    private static boolean endsInIpv4Number(String str) {
        int i2;
        if (str.endsWith(".")) {
            str = f30.m5277(1, 0, str);
        }
        String substring = str.substring(str.lastIndexOf(46) + 1);
        if (substring.length() == 0) {
            return false;
        }
        int i3 = 2;
        if (substring.length() < 2 || substring.charAt(0) != '0') {
            i3 = 0;
            i2 = 10;
        } else {
            char charAt = substring.charAt(1);
            if (charAt == 'x' || charAt == 'X') {
                i2 = 16;
            } else {
                i2 = 8;
                i3 = 1;
            }
        }
        if (i3 != substring.length()) {
            while (true) {
                if (i3 >= substring.length()) {
                    break;
                }
                char charAt2 = substring.charAt(i3);
                boolean z = charAt2 >= '0' && charAt2 <= '9' && charAt2 + 65488 < i2;
                if (!z && i2 == 16) {
                    z = (charAt2 >= 'a' && charAt2 <= 'f') || (charAt2 >= 'A' && charAt2 <= 'F');
                }
                if (z) {
                    i3++;
                } else if (i2 == 10 || !isAsciiDigits(substring)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean hasExplicitStoredPort(String str) {
        int i2;
        if (str.charAt(0) == '[') {
            int indexOf = str.indexOf(93);
            if (indexOf < 0 || (i2 = indexOf + 1) >= str.length() || str.charAt(i2) != ':') {
                return false;
            }
        } else if (str.indexOf(58) < 0) {
            return false;
        }
        return true;
    }

    private static boolean hasExplicitWebScheme(String str) {
        return str.regionMatches(true, 0, "http://", 0, 7) || str.regionMatches(true, 0, "https://", 0, 8);
    }

    private static boolean isAsciiDigits(String str) {
        if (str.length() == 0) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt < '0' || charAt > '9') {
                return false;
            }
        }
        return true;
    }

    public static boolean isCredentialTransportAllowed(boolean z, String str, String str2) {
        return !z || (isHttpsUrl(str) && isHttpsUrl(str2));
    }

    public static boolean isHttpsUrl(String str) {
        tw0 parseWebUrl = parseWebUrl(str, false);
        return parseWebUrl != null && "https".equalsIgnoreCase(parseWebUrl.f14283);
    }

    public static boolean isValidStoredTarget(String str) {
        return normalizeStoredTarget(str) != null;
    }

    public static boolean matches(String str, String str2) {
        String normalizeStoredTarget = normalizeStoredTarget(str);
        return normalizeStoredTarget != null && normalizeStoredTarget.equals(normalizeStoredTarget(str2));
    }

    public static String normalizeBrowserOrigin(String str) {
        String validatedHost;
        tw0 parseWebUrl = parseWebUrl(str, false);
        if (parseWebUrl == null || (validatedHost = validatedHost(parseWebUrl)) == null) {
            return null;
        }
        return buildOrigin(parseWebUrl.f14283.toLowerCase(Locale.ROOT), validatedHost, parseWebUrl.f14277);
    }

    public static String normalizeBrowserUrl(String str) {
        return normalizeCredentialTarget(str, false);
    }

    private static String normalizeCredentialTarget(String str, boolean z) {
        String validatedHost;
        tw0 parseWebUrl = parseWebUrl(str, z);
        if (parseWebUrl == null || (validatedHost = validatedHost(parseWebUrl)) == null) {
            return null;
        }
        String lowerCase = parseWebUrl.f14283.toLowerCase(Locale.ROOT);
        int i2 = parseWebUrl.f14277;
        if (i2 == defaultPort(lowerCase)) {
            i2 = -1;
        }
        return buildTarget(validatedHost, i2);
    }

    public static String normalizeStoredTarget(String str) {
        tw0 parse;
        String validatedHost;
        if (str == null || !PasswordCredentialLimits.isWellFormedUtf16(str) || str.length() == 0 || !str.equals(str.trim()) || containsControlCharacter(str) || hasExplicitWebScheme(str) || str.contains("://") || str.indexOf(47) >= 0 || str.indexOf(92) >= 0 || str.indexOf(63) >= 0 || str.indexOf(35) >= 0 || str.indexOf(64) >= 0 || (parse = parse("https://".concat(str))) == null || (validatedHost = validatedHost(parse)) == null) {
            return null;
        }
        String buildTarget = buildTarget(validatedHost, hasExplicitStoredPort(str) ? parse.f14277 : -1);
        if (buildTarget.equals(str)) {
            return buildTarget;
        }
        return null;
    }

    public static String normalizeUserInput(String str) {
        return normalizeCredentialTarget(str, true);
    }

    private static tw0 parse(String str) {
        try {
            str.getClass();
            sw0 sw0Var = new sw0();
            sw0Var.m9195(null, str);
            return sw0Var.m9194();
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    private static tw0 parseWebUrl(String str, boolean z) {
        if (str == null || !PasswordCredentialLimits.isWellFormedUtf16(str)) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() == 0 || containsControlCharacter(trim)) {
            return null;
        }
        if (!hasExplicitWebScheme(trim)) {
            if (!z || trim.contains("://")) {
                return null;
            }
            trim = zw1.m10438(new StringBuilder(), defaultManualScheme(trim), "://", trim);
        }
        tw0 parse = parse(trim);
        if (parse == null) {
            return null;
        }
        String lowerCase = parse.f14283.toLowerCase(Locale.ROOT);
        if ("http".equals(lowerCase) || "https".equals(lowerCase)) {
            return parse;
        }
        return null;
    }

    private static String validatedHost(tw0 tw0Var) {
        String lowerCase = tw0Var.f14279.toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0 || lowerCase.indexOf(42) >= 0) {
            return null;
        }
        x11 x11Var = x11.f16020;
        String m5277 = lowerCase.endsWith(".") ? f30.m5277(1, 0, lowerCase) : lowerCase;
        if (x11Var.m9867(m5277)) {
            lowerCase = m5277;
        } else if (!x11Var.m9869(lowerCase) && endsInIpv4Number(lowerCase)) {
            return null;
        }
        int i2 = tw0Var.f14277;
        if (i2 < 1 || i2 > 65535) {
            return null;
        }
        return lowerCase;
    }
}
