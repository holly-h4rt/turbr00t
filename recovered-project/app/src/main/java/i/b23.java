package i;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.ArrayMap;
import android.util.Log;
import android.util.TypedValue;
import androidx.activity.result.ActivityResult;
import com.arthenica.ffmpegkit.FFmpegKitConfig;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.google.firebase.messaging.Constants;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.Resource;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.UserScriptLog;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.net.Proxy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.zip.ZipException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class b23 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final ne0 f2960;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final ne0 f2961;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final ne0 f2962;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final ne0 f2965;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final i6 f2967;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final ne0 f2969;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final char[] f2968 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final tf0 f2966 = new tf0(false);

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final tf0 f2963 = new tf0(true);

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final bu0 f2964 = new bu0(18, 0);

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final nx0 f2958 = new nx0(0, null, false);

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final nx0 f2959 = new nx0(1, null, false);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final nx0 f2957 = new nx0(2, null, false);

    static {
        int i2 = 6;
        f2967 = new i6(i2);
        f2969 = new ne0("COMPLETING_ALREADY", i2);
        f2962 = new ne0("COMPLETING_WAITING_CHILDREN", i2);
        f2960 = new ne0("COMPLETING_RETRY", i2);
        f2961 = new ne0("TOO_LATE_TO_CANCEL", i2);
        f2965 = new ne0("SEALED", i2);
    }

    public static void O(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static UserScript m3613(Context context, UserScript userScript, xw0 xw0Var, AtomicReference atomicReference) {
        String str;
        String updateCheckUrl = userScript.getUpdateCheckUrl();
        if (TextUtils.isEmpty(updateCheckUrl)) {
            return null;
        }
        String m8044 = p13.m8044(atomicReference, updateCheckUrl);
        String m8045 = p13.m8045(m8044);
        if (m8045 == null) {
            throw new Exception("Missing userscript update metadata");
        }
        UserScript userScript2 = new UserScript();
        p13.m8057(userScript2, m8045, updateCheckUrl);
        String version = TextUtils.isEmpty(userScript.getContent()) ? userScript.getVersion() : p13.m8051(userScript.getContent());
        if (TextUtils.isEmpty(userScript2.getVersion()) || e23.m5062(userScript2.getVersion(), version) <= 0 || "none".equalsIgnoreCase(userScript2.getDownloadUrl())) {
            return null;
        }
        String[] strArr = {userScript2.getDownloadUrl(), userScript.getDownloadUrl(), userScript.getSourceUrl(), updateCheckUrl};
        int i2 = 0;
        while (true) {
            if (i2 >= 4) {
                str = null;
                break;
            }
            String str2 = strArr[i2];
            if (!TextUtils.isEmpty(str2)) {
                int length = str2.length();
                int indexOf = str2.indexOf(63);
                if (indexOf >= 0) {
                    length = indexOf;
                }
                int indexOf2 = str2.indexOf(35);
                if (indexOf2 >= 0 && indexOf2 < length) {
                    length = indexOf2;
                }
                if (!str2.substring(0, length).toLowerCase(Locale.ROOT).endsWith(".meta.js")) {
                    str = str2;
                    break;
                }
            }
            i2++;
        }
        if (str == null) {
            throw new Exception(context.getString(R.string.userscript_update_no_download_url));
        }
        if (!TextUtils.equals(updateCheckUrl, str)) {
            m8044 = p13.m8044(atomicReference, str);
        }
        String str3 = m8044;
        if (str3 == null || e23.m5062(p13.m8051(str3), version) <= 0) {
            return null;
        }
        UserScript m8034 = p13.m8034(context, str3, str, xw0Var, atomicReference, userScript, null);
        if (userScript.getSourceContentHash() != null && userScript.getSourceContentHash().equals(m8034.getSourceContentHash())) {
            return null;
        }
        if (userScript.getScriptHash() == null || !userScript.getScriptHash().equals(m8034.getScriptHash())) {
            return m8034;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [i.ug0, java.lang.Object] */
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static ug0 m3614(RandomAccessFile randomAccessFile) {
        long length = randomAccessFile.length();
        long j = length - 22;
        if (j < 0) {
            throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
        }
        long j2 = length - 65558;
        long j3 = j2 >= 0 ? j2 : 0L;
        do {
            randomAccessFile.seek(j);
            if (randomAccessFile.readInt() == 1347093766) {
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                ?? obj = new Object();
                obj.f14676 = Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                obj.f14677 = Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                return obj;
            }
            j--;
        } while (j >= j3);
        throw new ZipException("End Of Central Directory signature not found");
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static void m3615(SharedPreferences sharedPreferences, HashSet hashSet) {
        SharedPreferences.Editor editor = null;
        for (String str : sharedPreferences.getAll().keySet()) {
            if (!hashSet.contains(str)) {
                if (editor == null) {
                    editor = sharedPreferences.edit();
                }
                editor.remove(str);
            }
        }
        if (editor != null) {
            editor.apply();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v1, types: [i.on0, i.we0] */
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static on0 m3616(Context context) {
        ProviderInfo providerInfo;
        mn0 mn0Var;
        ApplicationInfo applicationInfo;
        hq hqVar = new hq(7);
        PackageManager packageManager = context.getPackageManager();
        lt2.m6865(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo != null) {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] mo5881 = hqVar.mo5881(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : mo5881) {
                    arrayList.add(signature.toByteArray());
                }
                mn0Var = new mn0(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
            }
            if (mn0Var == null) {
                return new we0(new nn0(context, mn0Var));
            }
            return null;
        }
        mn0Var = null;
        if (mn0Var == null) {
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final long m3617() {
        return Thread.currentThread().getId();
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static String m3618(String str) {
        return str.isEmpty() ? "(/.*)?" : str.replace("\\", "\\\\").replace(".", "\\.").replace("?", "\\?").replace("+", "\\+").replace("(", "\\(").replace(")", "\\)").replace("[", "\\[").replace("]", "\\]").replace("{", "\\{").replace("}", "\\}").replace("^", "\\^").replace("$", "\\$").replace("|", "\\|").replace("*", ".*");
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static boolean m3619(String str, String str2) {
        return str.equals(str2) || "*".equals(str) || !("self".equals(str) || "*".equals(str2) || "self".equals(str2) || !lt2.m6907(str, str2, null));
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static int m3620(Context context, int i2) {
        return (int) TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics());
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static boolean m3621(Context context, k13 k13Var, UserScript userScript, rk rkVar, AtomicReference atomicReference) {
        String str;
        int i2;
        String string;
        UserScript m3613 = m3613(context, userScript, rkVar, atomicReference);
        if (m3613 == null) {
            return false;
        }
        if (m3613.isSyntaxChecked()) {
            Iterator<Resource> it = m3613.getTempResourceList().iterator();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (it.hasNext()) {
                    Resource next = it.next();
                    if (next != null) {
                        if (next.isHashMismatch()) {
                            str = "a @require or @resource file failed its hash check";
                            break;
                        }
                        if (UserScript.RESOURCE_TYPE_REQUIRE.equals(next.getType()) && !TextUtils.isEmpty(next.getContent())) {
                            i3++;
                        } else if (UserScript.RESOURCE_TYPE_RESOURCE.equals(next.getType())) {
                            i4++;
                        }
                    }
                } else {
                    str = (i3 < m3613.getRequires().size() || i4 < m3613.getResources().size()) ? "a @require or @resource file could not be downloaded" : null;
                }
            }
        } else {
            str = "the syntax check could not run";
        }
        if (str != null) {
            string = context.getString(R.string.userscript_update_failed_log, str);
        } else {
            if (rkVar.f12944.get()) {
                return false;
            }
            String scriptId = userScript.getScriptId();
            String scriptHash = userScript.getScriptHash();
            synchronized (k13Var.f8123) {
                if (k13Var.m6445(scriptId)) {
                    synchronized (k13Var.f8122) {
                        try {
                            UserScript userScript2 = (UserScript) k13Var.f8110.get(scriptId);
                            if (userScript2 != null && userScript2.getId() > 0 && TextUtils.equals(userScript2.getScriptHash(), scriptHash)) {
                                userScript2.copyFieldsOnUpdate(m3613);
                                if (m3613.getAddedAccess().isEmpty()) {
                                    boolean[] m6460 = k13Var.m6460(Collections.singletonList(m3613), Collections.singletonMap(userScript2, Long.valueOf(userScript2.getHostPolicyRevision())));
                                    boolean z = m6460[0];
                                    if (m6460[1] || !z) {
                                        k13Var.m6448();
                                    }
                                    if (m6460[2]) {
                                        synchronized (k13Var.f8122) {
                                            try {
                                                UserScript userScript3 = (UserScript) k13Var.f8110.get(scriptId);
                                                if (userScript3 != null && userScript3.getId() > 0 && TextUtils.equals(userScript3.getScriptHash(), scriptHash)) {
                                                    userScript3.copyFieldsOnUpdate(m3613);
                                                    i2 = 3 >>> (m3613.getAddedAccess().isEmpty() ? 1 : 0);
                                                }
                                            } finally {
                                            }
                                        }
                                    } else {
                                        k13Var.m6428();
                                        k13Var.m6424(null);
                                        i2 = z ? 0 : 2;
                                    }
                                } else {
                                    i2 = 3;
                                }
                            }
                        } finally {
                        }
                    }
                }
                i2 = 1;
            }
            if (i2 == 1) {
                return false;
            }
            if (i2 == 3) {
                List<String> addedAccess = m3613.getAddedAccess();
                String scriptId2 = userScript.getScriptId();
                String version = m3613.getVersion();
                synchronized (b23.class) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("userscript_update_notified", 0);
                    String m4429 = d43.m4429(version, "");
                    if (m4429.equals(sharedPreferences.getString(scriptId2, null))) {
                        return false;
                    }
                    sharedPreferences.edit().putString(scriptId2, m4429).commit();
                    m3641(k13Var, userScript, UserScriptLog.LEVEL_INFO, context.getString(R.string.userscript_update_needs_review_log, m3613.getVersion(), TextUtils.join(", ", addedAccess)), m3613.getSourceUrl());
                    try {
                        String scriptId3 = userScript.getScriptId();
                        PendingIntent activity = PendingIntent.getActivity(context, scriptId3.hashCode(), new Intent(context, (Class<?>) UserScriptListActivity.class).setAction("idmp.userscript.REVIEW_UPDATE:" + scriptId3).putExtra("extra_script_id", scriptId3).addFlags(268435456), 201326592);
                        String m44292 = d43.m4429(userScript.getName(), scriptId3);
                        rz0.m9022(context);
                        kq1 kq1Var = new kq1(context, "idm_plus_userscript_notification");
                        kq1Var.f8530.icon = t8.m9246(context);
                        kq1Var.f8519 = kq1.m6569(context.getString(R.string.userscript_update_review_title, m44292));
                        kq1Var.f8520 = kq1.m6569(context.getString(R.string.userscript_update_review_text, m3613.getVersion()));
                        kq1Var.f8524 = activity;
                        kq1Var.m6574(16, true);
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                        if (notificationManager == null) {
                            return false;
                        }
                        notificationManager.notify("UserScriptUpdateChecker", scriptId3.hashCode(), kq1Var.m6578());
                        return false;
                    } catch (RuntimeException unused) {
                        return false;
                    }
                }
            }
            if (i2 == 0) {
                m3641(k13Var, m3613, UserScriptLog.LEVEL_INFO, context.getString(R.string.userscript_update_installed_log, m3613.getVersion()), m3613.getSourceUrl());
                return true;
            }
            string = context.getString(R.string.userscript_update_failed_log, "the new version could not be saved");
        }
        m3641(k13Var, userScript, UserScriptLog.LEVEL_ERROR, string, m3613.getSourceUrl());
        return false;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static boolean m3622(Context context, rk rkVar, AtomicReference atomicReference) {
        k13 m6389 = k13.m6389(context);
        if (!m6389.m6433()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        if (m6389.f8119.get()) {
            for (UserScript userScript : m6389.m6442()) {
                if (userScript.getId() > 0 && userScript.isEnabled() && !TextUtils.isEmpty(userScript.getUpdateCheckUrl())) {
                    arrayList.add(userScript);
                }
            }
        }
        synchronized (b23.class) {
            HashSet hashSet = new HashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                hashSet.add(((UserScript) it.next()).getScriptId());
            }
            m3615(context.getSharedPreferences("userscript_update_notified", 0), hashSet);
            m3615(context.getSharedPreferences("userscript_update_check_started", 0), hashSet);
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("userscript_update_check_started", 0);
        Collections.sort(arrayList, new uh1(sharedPreferences, 1));
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            UserScript userScript2 = (UserScript) it2.next();
            if (rkVar.f12944.get()) {
                break;
            }
            sharedPreferences.edit().putLong(userScript2.getScriptId(), System.currentTimeMillis()).commit();
            try {
                if (m3621(context, m6389, userScript2, rkVar, atomicReference)) {
                    i2++;
                }
            } catch (CancellationException unused) {
            } catch (Throwable th) {
                if (rkVar.f12944.get()) {
                    break;
                }
                m3641(m6389, userScript2, UserScriptLog.LEVEL_ERROR, context.getString(R.string.userscript_update_failed_log, d43.m4429(th.getMessage(), th.getClass().getSimpleName())), userScript2.getUpdateCheckUrl());
            }
        }
        if (i2 > 0) {
            Context context2 = m6389.f8109;
            try {
                context2.sendBroadcast(new Intent("idmp.userscript.SCRIPTS_CHANGED").setPackage(context2.getPackageName()).putExtra("sender_pid", Process.myPid()));
            } catch (RuntimeException unused2) {
            }
        }
        return !rkVar.f12944.get();
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static nx0 m3623(String str) {
        nx0 nx0Var = f2958;
        if (str == null) {
            return nx0Var;
        }
        String trim = str.trim();
        if (trim.isEmpty()) {
            return nx0Var;
        }
        if (trim.equals("*")) {
            return f2959;
        }
        if (trim.equals("<all_urls>")) {
            return f2957;
        }
        boolean z = false;
        if (trim.startsWith("/") && trim.endsWith("/") && trim.length() > 2) {
            Pattern m8486 = qe3.m8486(trim.substring(1, trim.length() - 1), true);
            return m8486 != null ? new nx0(3, m8486, false) : nx0Var;
        }
        StringBuilder sb = new StringBuilder(trim.length() + 16);
        sb.append('^');
        int indexOf = trim.indexOf("://");
        try {
            if (indexOf >= 0) {
                m3627(sb, trim.substring(0, indexOf), "[^:]*");
                sb.append("://");
                trim = trim.substring(indexOf + 3);
                int indexOf2 = trim.indexOf(47);
                if (indexOf2 >= 0) {
                    String substring = trim.substring(0, indexOf2);
                    if (substring.startsWith("*.")) {
                        sb.append("(?:[^/]*\\.)?");
                        substring = substring.substring(2);
                    }
                    String str2 = substring;
                    boolean z2 = str2.length() > 4 && str2.regionMatches(true, str2.length() + (-4), ".tld", 0, 4);
                    m3627(sb, str2, "[^/]*");
                    m3627(sb, trim.substring(indexOf2), ".*");
                    z = z2;
                    sb.append('$');
                    return new nx0(4, Pattern.compile(sb.toString(), 2), z);
                }
            }
            return new nx0(4, Pattern.compile(sb.toString(), 2), z);
        } catch (RuntimeException unused) {
            return nx0Var;
        }
        m3627(sb, trim, ".*");
        sb.append('$');
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static nx0 m3624(String str) {
        StringBuilder sb;
        String sb2;
        String str2;
        String str3;
        String str4;
        String quote;
        nx0 nx0Var = f2958;
        if (str == null) {
            return nx0Var;
        }
        String trim = str.trim();
        if (trim.equals("*")) {
            return f2959;
        }
        if (trim.equals("<all_urls>")) {
            return f2957;
        }
        if (trim.startsWith("/") && trim.endsWith("/") && trim.length() > 2) {
            Pattern m8486 = qe3.m8486(trim.substring(1, trim.length() - 1), false);
            return m8486 != null ? new nx0(3, m8486, false) : nx0Var;
        }
        if (trim.contains("://")) {
            if (trim.equals("<all_urls>")) {
                sb2 = "^(https?|file|ftp)://.*$";
            } else {
                int indexOf = trim.indexOf("://");
                if (indexOf > 0) {
                    String substring = trim.substring(0, indexOf);
                    String substring2 = trim.substring(indexOf + 3);
                    if (!substring2.isEmpty()) {
                        if (substring.equals("*") || substring.equals("http*")) {
                            str2 = "https?";
                        } else if (substring.endsWith("*")) {
                            str2 = Pattern.quote(substring.substring(0, substring.length() - 1)) + "[a-z]*";
                        } else {
                            str2 = Pattern.quote(substring);
                        }
                        if (substring.equals("file")) {
                            if (!substring2.startsWith("/")) {
                                substring2 = "/".concat(substring2);
                            }
                            sb = new StringBuilder("^file://");
                            sb.append(m3618(substring2));
                        } else {
                            int indexOf2 = substring2.indexOf(47);
                            if (indexOf2 >= 0) {
                                String substring3 = substring2.substring(0, indexOf2);
                                str3 = substring2.substring(indexOf2);
                                substring2 = substring3;
                            } else {
                                str3 = "";
                            }
                            int lastIndexOf = substring2.lastIndexOf(58);
                            if (lastIndexOf == -1 || lastIndexOf <= substring2.lastIndexOf(93) || lastIndexOf >= substring2.length() - 1) {
                                str4 = null;
                            } else {
                                String substring4 = substring2.substring(0, lastIndexOf);
                                String substring5 = substring2.substring(lastIndexOf + 1);
                                if (!substring5.isEmpty()) {
                                    str4 = substring5;
                                    substring2 = substring4;
                                }
                            }
                            if (substring2.equals("*")) {
                                quote = "(?:\\[[^\\]]+\\]|[^/:]+)";
                            } else if (substring2.startsWith("*.")) {
                                String substring6 = substring2.substring(2);
                                if (!substring6.contains("..")) {
                                    quote = "([^/:]+\\.)*" + Pattern.quote(substring6);
                                }
                            } else {
                                quote = Pattern.quote(substring2);
                            }
                            sb2 = vs1.m9757(zw1.m10437("^", str2, "://", quote, (str4 == null || str4.equals("*")) ? "(:\\d+)?" : ":" + Pattern.quote(str4)), m3618(str3), "$");
                        }
                    }
                }
                sb2 = "^$";
            }
            if (!sb2.equals("^$")) {
                return nx0Var;
            }
            try {
                return new nx0(4, Pattern.compile(sb2, trim.contains("://") ? 0 : 2), false);
            } catch (RuntimeException unused) {
                return nx0Var;
            }
        }
        sb = new StringBuilder("^");
        for (int i2 = 0; i2 < trim.length(); i2++) {
            char charAt = trim.charAt(i2);
            sb.append(charAt != '*' ? charAt != '?' ? Pattern.quote(String.valueOf(charAt)) : "." : ".*");
        }
        sb.append("$");
        sb2 = sb.toString();
        if (!sb2.equals("^$")) {
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final void m3625(Closeable closeable) {
        if (closeable != null) {
            synchronized (closeable) {
                closeable.close();
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static long m3626(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m3627(StringBuilder sb, String str, String str2) {
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (str.charAt(i3) == '*') {
                if (i3 > i2) {
                    sb.append(Pattern.quote(str.substring(i2, i3)));
                }
                sb.append(str2);
                i2 = i3 + 1;
            }
        }
        if (i2 < str.length()) {
            sb.append(Pattern.quote(str.substring(i2)));
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m3628(ArrayList arrayList, String str, Collection collection, Collection collection2) {
        if (collection != null) {
            Set hashSet = collection2 == null ? Collections.EMPTY_SET : new HashSet(collection2);
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!hashSet.contains(str2)) {
                    arrayList.add(str + str2);
                }
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final String m3629(String str, String str2, Charset charset) {
        str.getClass();
        str2.getClass();
        charset.getClass();
        byte[] bytes = (str + ':' + str2).getBytes(charset);
        bytes.getClass();
        return f30.m5292("Basic ", new xl(bytes).mo9138());
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static float m3630(int i2, float f, int i3, int i4) {
        float f2;
        if (f != -3.4028235E38f) {
            if (i2 == 0) {
                f2 = i4;
            } else if (i2 == 1) {
                f2 = i3;
            } else if (i2 == 2) {
                return f;
            }
            return f * f2;
        }
        return -3.4028235E38f;
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static void m3631(Context context, String str) {
        StringWriter stringWriter;
        PrintWriter printWriter;
        m3632();
        try {
            Field field = Class.forName(str).getField("mLoadedApk");
            field.setAccessible(true);
            Object obj = field.get(context);
            Field declaredField = Class.forName("android.app.LoadedApk").getDeclaredField("mReceivers");
            declaredField.setAccessible(true);
            Iterator it = ((ArrayMap) declaredField.get(obj)).values().iterator();
            Throwable th = null;
            while (it.hasNext()) {
                for (Object obj2 : ((ArrayMap) it.next()).keySet()) {
                    Class<?> cls = obj2.getClass();
                    if (cls.getName().contains("ProxyChangeListener")) {
                        try {
                            cls.getDeclaredMethod("onReceive", Context.class, Intent.class).invoke(obj2, context, new Intent("android.intent.action.PROXY_CHANGE"));
                        } catch (Throwable th2) {
                            if (th == null) {
                                th = th2;
                            }
                        }
                    }
                }
            }
            if (th != null) {
                throw th;
            }
        } catch (ClassNotFoundException e) {
            e = e;
            stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            e.printStackTrace(printWriter);
            stringWriter.toString();
            e.getMessage();
        } catch (IllegalAccessException e2) {
            e = e2;
            stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            e.printStackTrace(printWriter);
            stringWriter.toString();
            e.getMessage();
        } catch (IllegalArgumentException e3) {
            e = e3;
            stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            e.printStackTrace(printWriter);
            stringWriter.toString();
            e.getMessage();
        } catch (InstantiationException e4) {
            e = e4;
            stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            e.printStackTrace(printWriter);
            stringWriter.toString();
            e.getMessage();
        } catch (NoSuchFieldException e5) {
            e = e5;
            stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            e.printStackTrace(printWriter);
            stringWriter.toString();
            e.getMessage();
        } catch (NoSuchMethodException e6) {
            e = e6;
            stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            e.printStackTrace(printWriter);
            stringWriter.toString();
            e.getMessage();
        } catch (InvocationTargetException e7) {
            e = e7;
            stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            e.printStackTrace(printWriter);
            stringWriter.toString();
            e.getMessage();
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static void m3632() {
        System.setProperty("proxyHost", "");
        System.setProperty("proxyPort", "");
        System.setProperty("http.proxyHost", "");
        System.setProperty("http.proxyPort", "");
        System.setProperty("https.proxyHost", "");
        System.setProperty("https.proxyPort", "");
        System.setProperty("socks.proxyHost", "");
        System.setProperty("socks.proxyPort", "");
        System.setProperty("socksProxyHost", "");
        System.setProperty("socksProxyVersion", HomeTabInfo.UNFINISHED_FRAG_POS);
        System.setProperty("socksProxyPort", "");
        System.setProperty("java.net.socks.username", "");
        System.setProperty("java.net.socks.password", "");
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final void m3633(Path path, da1 da1Var) {
        path.rewind();
        int mo3951 = da1Var.mo3951();
        boolean z = true;
        for (int i2 = 0; i2 < mo3951; i2++) {
            py pyVar = (py) da1Var.get(i2);
            if (z) {
                float[] fArr = pyVar.f11894;
                path.moveTo(fArr[0], fArr[1]);
                z = false;
            }
            float[] fArr2 = pyVar.f11894;
            path.cubicTo(fArr2[2], fArr2[3], fArr2[4], fArr2[5], pyVar.m8286(), pyVar.m8285());
        }
        path.close();
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static q51 m3634(JsonReader jsonReader) {
        yi2 strictness = jsonReader.getStrictness();
        if (strictness == yi2.f16771) {
            jsonReader.setStrictness(yi2.f16770);
        }
        try {
            try {
                return y21.m10016(jsonReader);
            } catch (OutOfMemoryError | StackOverflowError e) {
                throw new RuntimeException("Failed parsing JSON source: " + jsonReader + " to Json", e);
            }
        } finally {
            jsonReader.setStrictness(strictness);
        }
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static q51 m3635(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            q51 m3634 = m3634(jsonReader);
            m3634.getClass();
            if ((m3634 instanceof a61) || jsonReader.peek() == JsonToken.END_DOCUMENT) {
                return m3634;
            }
            throw new RuntimeException("Did not consume the entire document.");
        } catch (MalformedJsonException | NumberFormatException e) {
            throw new RuntimeException(e);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [i.ch1, i.tl1] */
    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static tl1 m3636(MappedByteBuffer mappedByteBuffer) {
        long j;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i2 = duplicate.getShort() & 65535;
        if (i2 <= 100) {
            duplicate.position(duplicate.position() + 6);
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    j = -1;
                    break;
                }
                int i4 = duplicate.getInt();
                duplicate.position(duplicate.position() + 4);
                j = duplicate.getInt() & 4294967295L;
                duplicate.position(duplicate.position() + 4);
                if (1835365473 == i4) {
                    break;
                }
                i3++;
            }
            if (j != -1) {
                duplicate.position(duplicate.position() + ((int) (j - duplicate.position())));
                duplicate.position(duplicate.position() + 12);
                long j2 = duplicate.getInt() & 4294967295L;
                for (int i5 = 0; i5 < j2; i5++) {
                    int i6 = duplicate.getInt();
                    long j3 = duplicate.getInt() & 4294967295L;
                    duplicate.getInt();
                    if (1164798569 == i6 || 1701669481 == i6) {
                        duplicate.position((int) (j3 + j));
                        ?? ch1Var = new ch1();
                        duplicate.order(ByteOrder.LITTLE_ENDIAN);
                        int position = duplicate.position() + duplicate.getInt(duplicate.position());
                        ch1Var.f3721 = duplicate;
                        ch1Var.f3719 = position;
                        int i7 = position - duplicate.getInt(position);
                        ch1Var.f3720 = i7;
                        ch1Var.f3722 = ((ByteBuffer) ch1Var.f3721).getShort(i7);
                        return ch1Var;
                    }
                }
            }
        }
        vk0.m9708("Cannot read metadata.");
        return null;
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static void m3637(qy qyVar) {
        qyVar.f12588 = -3.4028235E38f;
        qyVar.f12587 = Integer.MIN_VALUE;
        CharSequence charSequence = qyVar.f12592;
        if (charSequence instanceof Spanned) {
            if (!(charSequence instanceof Spannable)) {
                qyVar.f12592 = SpannableString.valueOf(charSequence);
                qyVar.f12591 = null;
            }
            CharSequence charSequence2 = qyVar.f12592;
            charSequence2.getClass();
            Spannable spannable = (Spannable) charSequence2;
            for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                if ((obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan)) {
                    spannable.removeSpan(obj);
                }
            }
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final int m3638(ca caVar, Object obj, int i2) {
        int i3 = caVar.f3616;
        if (i3 == 0) {
            return -1;
        }
        try {
            int m8492 = qe3.m8492(i3, i2, caVar.f3614);
            if (m8492 < 0 || y21.m9980(obj, caVar.f3615[m8492])) {
                return m8492;
            }
            int i4 = m8492 + 1;
            while (i4 < i3 && caVar.f3614[i4] == i2) {
                if (y21.m9980(obj, caVar.f3615[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = m8492 - 1; i5 >= 0 && caVar.f3614[i5] == i2; i5--) {
                if (y21.m9980(obj, caVar.f3615[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static boolean m3639(int i2) {
        return Math.sqrt((((double) (Color.blue(i2) * Color.blue(i2))) * 0.068d) + ((((double) (Color.green(i2) * Color.green(i2))) * 0.691d) + (((double) (Color.red(i2) * Color.red(i2))) * 0.241d))) > 130.0d;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static Object m3640(Bundle bundle, String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c1.m3886(bundle, str);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (ActivityResult.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static void m3641(k13 k13Var, UserScript userScript, String str, String str2, String str3) {
        k13Var.m6435(new UserScriptLog(userScript.getScriptId(), d43.m4429(userScript.getName(), userScript.getScriptId()), str, "update", str2, str3));
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static BigInteger m3642(CharSequence charSequence, int i2, int i3, Map map) {
        long j;
        char c;
        int i4 = i3 - i2;
        if (i4 > 400) {
            BigInteger[] bigIntegerArr = mi0.f9637;
            int i5 = i3 - ((((i3 - ((i2 + i3) >>> 1)) + 15) >> 4) << 4);
            return m3642(charSequence, i5, i3, map).add(hj0.m5838(m3642(charSequence, i2, i5, map), (BigInteger) map.get(Integer.valueOf(i3 - i5))));
        }
        BigInteger[] bigIntegerArr2 = mi0.f9637;
        eh ehVar = new eh(((i4 * 3402) >>> 10) + 1);
        int[] iArr = (int[]) ehVar.f5044;
        int i6 = (i4 & 7) + i2;
        int m5606 = gi.m5606(charSequence, i2, i6);
        int i7 = (~m5606) >>> 31;
        int i8 = ehVar.f5043;
        long j2 = 0;
        if (m5606 == 0) {
            j = 0;
            c = ' ';
        } else {
            long j3 = m5606 & 4294967295L;
            int i9 = i8 - 1;
            while (j3 != j2) {
                long j4 = (iArr[i9] & 4294967295L) + j3;
                iArr[i9] = (int) j4;
                j3 = j4 >>> 32;
                i9--;
                j2 = j2;
            }
            j = j2;
            c = ' ';
            ehVar.f5042 = Math.min(ehVar.f5042, i9 + 1);
        }
        while (i6 < i3) {
            int m5608 = gi.m5608(i6, charSequence);
            i7 &= (~m5608) >>> 31;
            long j5 = m5608;
            int i10 = i8 - 1;
            while (i10 >= ehVar.f5042) {
                long j6 = ((iArr[i10] & 4294967295L) * 100000000) + j5;
                iArr[i10] = (int) j6;
                j5 = j6 >>> c;
                i10--;
            }
            if (j5 != j) {
                iArr[i10] = (int) j5;
                ehVar.f5042 = i10;
            }
            i6 += 8;
        }
        if (i7 == 0) {
            throw new NumberFormatException("illegal syntax");
        }
        int length = iArr.length;
        byte[] bArr = new byte[length << 2];
        IntBuffer asIntBuffer = ByteBuffer.wrap(bArr).asIntBuffer();
        for (int i11 = 0; i11 < length; i11++) {
            asIntBuffer.put(i11, iArr[i11]);
        }
        return new BigInteger(bArr);
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static boolean m3643(byte b) {
        return b > -65;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static in m3644(kx kxVar, oq0 oq0Var) {
        kxVar.getClass();
        return lt2.O(new ma1(kxVar, wx.f15926, oq0Var, 0));
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static Set m3645() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (invoke != null) {
                Set set = (Set) invoke;
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (it.next() instanceof int[]) {
                    }
                }
                return set;
            }
            return Collections.EMPTY_SET;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [i.t0, i.jj1] */
    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static jj1 m3646(String str) {
        ?? t0Var = new t0(new String[]{"-v", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "-hide_banner", "-print_format", "json", "-show_format", "-show_streams", "-show_chapters", "-i", str}, 5);
        FFmpegKitConfig.m2634(t0Var);
        return t0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a9, code lost:
    
        if (r7.canWrite() == false) goto L204;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x026a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m3647(Context context, Executor executor, sy1 sy1Var, boolean z) {
        PackageInfo packageInfo;
        File filesDir;
        FileInputStream fileInputStream;
        int i2;
        j30[] j30VarArr;
        j30[] j30VarArr2;
        j30[] j30VarArr3;
        byte[] bArr;
        boolean z2;
        ByteArrayInputStream byteArrayInputStream;
        FileOutputStream fileOutputStream;
        FileChannel channel;
        FileLock tryLock;
        ByteArrayOutputStream byteArrayOutputStream;
        i30 i30Var;
        FileInputStream m5982;
        DataInputStream dataInputStream;
        boolean z3;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            filesDir = context.getFilesDir();
        } catch (PackageManager.NameNotFoundException e) {
            sy1Var.mo3848(7, e);
        }
        if (!z) {
            File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
            if (file.exists()) {
                try {
                    dataInputStream = new DataInputStream(new FileInputStream(file));
                } catch (IOException unused) {
                }
                try {
                    long readLong = dataInputStream.readLong();
                    dataInputStream.close();
                    z3 = readLong == packageInfo.lastUpdateTime;
                    if (z3) {
                        sy1Var.mo3848(2, null);
                    }
                    if (z3) {
                        context.getPackageName();
                        uy1.m9603(context, false);
                        return;
                    }
                } finally {
                }
            }
            z3 = false;
            if (z3) {
            }
        }
        context.getPackageName();
        byte[] bArr2 = gi.f6193;
        File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
        i30 i30Var2 = new i30(assets, executor, sy1Var, name, file2);
        byte[] bArr3 = i30Var2.f6998;
        if (bArr3 == null) {
            i30Var2.m5981(3, Integer.valueOf(Build.VERSION.SDK_INT));
        } else {
            if (!file2.exists()) {
                try {
                    if (!file2.createNewFile()) {
                        i30Var2.m5981(4, null);
                    }
                } catch (IOException unused2) {
                    i30Var2.m5981(4, null);
                    z2 = false;
                    uy1.m9603(context, !z2 && z);
                }
            }
            i30Var2.f6992 = true;
            try {
                try {
                    fileInputStream = i30Var2.m5982(assets, "dexopt/baseline.prof");
                } catch (FileNotFoundException e2) {
                    sy1Var.mo3848(6, e2);
                    fileInputStream = null;
                    if (fileInputStream != null) {
                    }
                    j30VarArr2 = i30Var2.f6994;
                    if (j30VarArr2 != null) {
                    }
                    sy1 sy1Var2 = i30Var2.f6996;
                    j30VarArr3 = i30Var2.f6994;
                    byte[] bArr4 = i30Var2.f6998;
                    if (j30VarArr3 != null) {
                    }
                    bArr = i30Var2.f6995;
                    if (bArr != null) {
                    }
                    z2 = false;
                    if (z2) {
                    }
                    uy1.m9603(context, !z2 && z);
                } catch (IOException e3) {
                    sy1Var.mo3848(7, e3);
                    fileInputStream = null;
                    if (fileInputStream != null) {
                    }
                    j30VarArr2 = i30Var2.f6994;
                    if (j30VarArr2 != null) {
                    }
                    sy1 sy1Var22 = i30Var2.f6996;
                    j30VarArr3 = i30Var2.f6994;
                    byte[] bArr42 = i30Var2.f6998;
                    if (j30VarArr3 != null) {
                    }
                    bArr = i30Var2.f6995;
                    if (bArr != null) {
                    }
                    z2 = false;
                    if (z2) {
                    }
                    uy1.m9603(context, !z2 && z);
                }
                if (fileInputStream != null) {
                    try {
                    } catch (IOException e4) {
                        i2 = 7;
                        try {
                            sy1Var.mo3848(7, e4);
                            try {
                                fileInputStream.close();
                            } catch (IOException e5) {
                                sy1Var.mo3848(i2, e5);
                            }
                            j30VarArr = null;
                            i30Var2.f6994 = j30VarArr;
                            j30VarArr2 = i30Var2.f6994;
                            if (j30VarArr2 != null) {
                                try {
                                    m5982 = i30Var2.m5982(assets, "dexopt/baseline.profm");
                                    if (m5982 == null) {
                                    }
                                } catch (FileNotFoundException e6) {
                                    sy1Var.mo3848(9, e6);
                                } catch (IOException e7) {
                                    sy1Var.mo3848(7, e7);
                                } catch (IllegalStateException e8) {
                                    i30Var2.f6994 = null;
                                    sy1Var.mo3848(8, e8);
                                }
                            }
                            sy1 sy1Var222 = i30Var2.f6996;
                            j30VarArr3 = i30Var2.f6994;
                            byte[] bArr422 = i30Var2.f6998;
                            if (j30VarArr3 != null) {
                                if (i30Var2.f6992) {
                                }
                                jk.m6318("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            bArr = i30Var2.f6995;
                            if (bArr != null) {
                            }
                            z2 = false;
                            if (z2) {
                            }
                            uy1.m9603(context, !z2 && z);
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            try {
                                fileInputStream.close();
                                throw th2;
                            } catch (IOException e9) {
                                sy1Var.mo3848(i2, e9);
                                throw th2;
                            }
                        }
                    } catch (IllegalStateException e10) {
                        sy1Var.mo3848(8, e10);
                        i2 = 7;
                        fileInputStream.close();
                        j30VarArr = null;
                        i30Var2.f6994 = j30VarArr;
                        j30VarArr2 = i30Var2.f6994;
                        if (j30VarArr2 != null) {
                        }
                        sy1 sy1Var2222 = i30Var2.f6996;
                        j30VarArr3 = i30Var2.f6994;
                        byte[] bArr4222 = i30Var2.f6998;
                        if (j30VarArr3 != null) {
                        }
                        bArr = i30Var2.f6995;
                        if (bArr != null) {
                        }
                        z2 = false;
                        if (z2) {
                        }
                        uy1.m9603(context, !z2 && z);
                    }
                    if (!Arrays.equals(bArr2, ji.m6294(fileInputStream, 4))) {
                        throw new IllegalStateException("Invalid magic");
                    }
                    j30[] m5614 = gi.m5614(fileInputStream, ji.m6294(fileInputStream, 4), i30Var2.f6991);
                    try {
                        fileInputStream.close();
                    } catch (IOException e11) {
                        sy1Var.mo3848(7, e11);
                    }
                    j30VarArr = m5614;
                    i30Var2.f6994 = j30VarArr;
                }
                j30VarArr2 = i30Var2.f6994;
                if (j30VarArr2 != null && Build.VERSION.SDK_INT >= 31) {
                    m5982 = i30Var2.m5982(assets, "dexopt/baseline.profm");
                    if (m5982 == null) {
                        try {
                            if (!Arrays.equals(gi.f6191, ji.m6294(m5982, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            i30Var2.f6994 = gi.m5619(m5982, ji.m6294(m5982, 4), bArr3, j30VarArr2);
                            m5982.close();
                            i30Var = i30Var2;
                            if (i30Var != null) {
                                i30Var2 = i30Var;
                            }
                        } finally {
                        }
                    } else {
                        if (m5982 != null) {
                            m5982.close();
                        }
                        i30Var = null;
                        if (i30Var != null) {
                        }
                    }
                }
                sy1 sy1Var22222 = i30Var2.f6996;
                j30VarArr3 = i30Var2.f6994;
                byte[] bArr42222 = i30Var2.f6998;
                if (j30VarArr3 != null && bArr42222 != null) {
                    if (i30Var2.f6992) {
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byteArrayOutputStream.write(bArr2);
                                byteArrayOutputStream.write(bArr42222);
                            } finally {
                            }
                        } catch (IOException e12) {
                            sy1Var22222.mo3848(7, e12);
                        } catch (IllegalStateException e13) {
                            sy1Var22222.mo3848(8, e13);
                        }
                        if (gi.m5607(byteArrayOutputStream, bArr42222, j30VarArr3)) {
                            i30Var2.f6995 = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            i30Var2.f6994 = null;
                        } else {
                            sy1Var22222.mo3848(5, null);
                            i30Var2.f6994 = null;
                            byteArrayOutputStream.close();
                        }
                    }
                    jk.m6318("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                    return;
                }
                bArr = i30Var2.f6995;
                if (bArr != null) {
                    try {
                        if (i30Var2.f6992) {
                            try {
                                byteArrayInputStream = new ByteArrayInputStream(bArr);
                                try {
                                    fileOutputStream = new FileOutputStream(i30Var2.f6993);
                                    try {
                                        channel = fileOutputStream.getChannel();
                                        try {
                                            tryLock = channel.tryLock();
                                        } finally {
                                        }
                                    } finally {
                                    }
                                } finally {
                                }
                            } catch (FileNotFoundException e14) {
                                i30Var2.m5981(6, e14);
                                z2 = false;
                                if (z2) {
                                }
                                uy1.m9603(context, !z2 && z);
                            } catch (IOException e15) {
                                i30Var2.m5981(7, e15);
                                z2 = false;
                                if (z2) {
                                }
                                uy1.m9603(context, !z2 && z);
                            }
                            if (tryLock != null) {
                                try {
                                    if (tryLock.isValid()) {
                                        byte[] bArr5 = new byte[512];
                                        while (true) {
                                            int read = byteArrayInputStream.read(bArr5);
                                            if (read <= 0) {
                                                break;
                                            } else {
                                                fileOutputStream.write(bArr5, 0, read);
                                            }
                                        }
                                        i30Var2.m5981(1, null);
                                        tryLock.close();
                                        channel.close();
                                        fileOutputStream.close();
                                        byteArrayInputStream.close();
                                        i30Var2.f6995 = null;
                                        i30Var2.f6994 = null;
                                        z2 = true;
                                        if (z2) {
                                            O(packageInfo, filesDir);
                                        }
                                        uy1.m9603(context, !z2 && z);
                                    }
                                } finally {
                                }
                            }
                            throw new IOException("Unable to acquire a lock on the underlying file channel.");
                        }
                        jk.m6318("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        return;
                    } finally {
                        i30Var2.f6995 = null;
                        i30Var2.f6994 = null;
                    }
                }
                z2 = false;
                if (z2) {
                }
                uy1.m9603(context, !z2 && z);
            } catch (Throwable th3) {
                th = th3;
                i2 = 7;
            }
        }
        z2 = false;
        uy1.m9603(context, !z2 && z);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [i.r21, i.p21] */
    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static r21 m3648(int i2, int i3) {
        return i3 <= Integer.MIN_VALUE ? r21.f12676 : new p21(i2, i3 - 1, 1);
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static int m3649(Context context, String str) {
        Resources.Theme theme = context.getTheme();
        if (theme != null) {
            TypedValue typedValue = new TypedValue();
            int identifier = context.getResources().getIdentifier(str, "attr", context.getPackageName());
            if (identifier != 0) {
                theme.resolveAttribute(identifier, typedValue, true);
                return typedValue.data;
            }
        }
        return -1;
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static int m3650(Context context, int i2) {
        return (int) TypedValue.applyDimension(2, i2, context.getResources().getDisplayMetrics());
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static p21 m3651(r21 r21Var, int i2) {
        r21Var.getClass();
        boolean z = i2 > 0;
        Integer valueOf = Integer.valueOf(i2);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + valueOf + '.');
        }
        int i3 = r21Var.f11475;
        int i4 = r21Var.f11476;
        if (r21Var.f11477 <= 0) {
            i2 = -i2;
        }
        return new p21(i3, i4, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static final e72 m3652(e72 e72Var, Matrix matrix) {
        e72Var.getClass();
        matrix.getClass();
        fd1 fd1Var = new fd1(new float[2], matrix, 0 == true ? 1 : 0, 13);
        long m5051 = e10.m5051(gl0.m5679(e72Var.f4902, e72Var.f4904), fd1Var);
        da1 m8490 = qe3.m8490();
        List list = e72Var.f4903;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            m8490.add(((yi0) list.get(i2)).mo9805(fd1Var));
        }
        return new e72(qe3.m8497(m8490), e10.m5023(m5051), e10.m5017(m5051));
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static final Object m3653(Object obj) {
        t11 t11Var;
        u11 u11Var = obj instanceof u11 ? (u11) obj : null;
        return (u11Var == null || (t11Var = u11Var.f14368) == null) ? obj : t11Var;
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static int m3654(Context context, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(android.R.style.Animation.Activity, new int[]{i2});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static void m3655(Context context, String str, int i2, j01 j01Var) {
        m3632();
        Proxy.Type type = j01Var.f7484;
        String str2 = j01Var.f7481;
        String str3 = j01Var.f7480;
        if (type == Proxy.Type.SOCKS) {
            System.setProperty("socks.proxyHost", str);
            System.setProperty("socks.proxyPort", i2 + "");
            System.setProperty("socksProxyHost", str);
            System.setProperty("socksProxyPort", i2 + "");
            System.setProperty("socksProxyVersion", j01Var.f7482 == 2 ? HomeTabInfo.INACTIVE_FRAG_POS : HomeTabInfo.UNFINISHED_FRAG_POS);
            if (!d43.m4749(str3) && !d43.m4749(str2)) {
                System.setProperty("java.net.socks.username", str3);
                System.setProperty("java.net.socks.password", str2);
            }
        } else {
            System.setProperty("proxyHost", str);
            System.setProperty("proxyPort", i2 + "");
            System.setProperty("http.proxyHost", str);
            System.setProperty("http.proxyPort", i2 + "");
            System.setProperty("https.proxyHost", str);
            System.setProperty("https.proxyPort", i2 + "");
        }
        try {
            Field declaredField = Class.forName("android.app.Application").getDeclaredField("mLoadedApk");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(context);
            Field declaredField2 = Class.forName("android.app.LoadedApk").getDeclaredField("mReceivers");
            declaredField2.setAccessible(true);
            Iterator it = ((ArrayMap) declaredField2.get(obj)).values().iterator();
            Throwable th = null;
            while (it.hasNext()) {
                for (Object obj2 : ((ArrayMap) it.next()).keySet()) {
                    Class<?> cls = obj2.getClass();
                    if (cls.getName().contains("ProxyChangeListener")) {
                        try {
                            cls.getDeclaredMethod("onReceive", Context.class, Intent.class).invoke(obj2, context, new Intent("android.intent.action.PROXY_CHANGE"));
                        } catch (Throwable th2) {
                            if (th == null) {
                                th = th2;
                            }
                        }
                    }
                }
            }
            if (th != null) {
                throw th;
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
            th3.toString();
        }
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static boolean m3656(UserScript userScript, String str) {
        return !(userScript.hasRunIn("normal-tabs") || userScript.hasRunIn("incognito-tabs")) || userScript.hasRunIn(str);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean mo3657(j92 j92Var) {
        return true;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public abstract List mo3658(String str, List list);

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public abstract void mo3659(String str);
}
