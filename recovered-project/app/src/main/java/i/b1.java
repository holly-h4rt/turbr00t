package i;

import acr.browser.lightning.view.Barcode;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.ext.SdkExtensions;
import android.security.identity.IdentityCredential;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class b1 {
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static void m3578(Context context, String str) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            activityManager.setProcessStateSummary(str.getBytes(StandardCharsets.UTF_8));
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m3579(Window window, boolean z) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-257) : systemUiVisibility | Barcode.QR_CODE);
        window.setDecorFitsSystemWindows(z);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m3580(Window window, boolean z) {
        window.setDecorFitsSystemWindows(z);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static la0 m3581(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 64);
            String str = context.getPackageName() + ":DownloadService";
            Iterator<ApplicationExitInfo> it = historicalProcessExitReasons.iterator();
            while (it.hasNext()) {
                ApplicationExitInfo m9711 = vk0.m9711(it.next());
                if (str.equals(m9711.getProcessName())) {
                    int reason = m9711.getReason();
                    return new la0(m9711.getTimestamp(), reason == 10 || reason == 11, m3587(m9711) + " lowMemoryReasonSupported=" + ActivityManager.isLowMemoryKillReportSupported());
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static ArrayList m3582(Context context) {
        String str;
        int length;
        ArrayList arrayList = new ArrayList(6);
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 64);
            String str2 = context.getPackageName() + ":DownloadService";
            for (ApplicationExitInfo applicationExitInfo : historicalProcessExitReasons) {
                if (arrayList.size() == 5) {
                    break;
                }
                if (str2.equals(applicationExitInfo.getProcessName())) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(m3587(applicationExitInfo));
                    byte[] processStateSummary = applicationExitInfo.getProcessStateSummary();
                    Object obj = ma0.f9498;
                    if (processStateSummary == null || (length = processStateSummary.length) == 0) {
                        str = "";
                    } else {
                        if (length <= 64) {
                            String str3 = new String(processStateSummary, StandardCharsets.UTF_8);
                            if (ma0.f9499.matcher(str3).matches()) {
                                str = " summary=".concat(str3);
                            }
                        }
                        str = " summary=unrecognized";
                    }
                    sb.append(str);
                    arrayList.add(sb.toString());
                }
            }
            if (!arrayList.isEmpty()) {
                arrayList.add("lowMemoryReasonSupported=" + ActivityManager.isLowMemoryKillReportSupported());
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static void m3583(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m3584(EditorInfo editorInfo, CharSequence charSequence) {
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static String m3585(Context context) {
        return context.getAttributionTag();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static int m3586(BiometricPrompt.AuthenticationResult authenticationResult) {
        return authenticationResult.getAuthenticationType();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static String m3587(ApplicationExitInfo applicationExitInfo) {
        return "timestamp=" + applicationExitInfo.getTimestamp() + " pid=" + applicationExitInfo.getPid() + " reason=" + applicationExitInfo.getReason() + " status=" + applicationExitInfo.getStatus() + " importance=" + applicationExitInfo.getImportance() + " pssKb=" + applicationExitInfo.getPss() + " rssKb=" + applicationExitInfo.getRss();
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static IdentityCredential m3588(BiometricPrompt.CryptoObject cryptoObject) {
        return cryptoObject.getIdentityCredential();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static CharSequence m3589(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static Display m3590(Context context) {
        try {
            return context.getDisplay();
        } catch (UnsupportedOperationException unused) {
            Objects.toString(context);
            return ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0);
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m3591(int i2) {
        SdkExtensions.getExtensionVersion(i2);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static Context m3592(Context context, String str) {
        return context.createAttributionContext(str);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static BiometricPrompt.CryptoObject m3593(IdentityCredential identityCredential) {
        return new BiometricPrompt.CryptoObject(identityCredential);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static Icon m3594(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }
}
