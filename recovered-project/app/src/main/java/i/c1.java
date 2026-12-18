package i;

import android.app.Activity;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Bundle;
import android.os.LocaleList;
import android.security.identity.PresentationSession;
import android.view.accessibility.AccessibilityNodeInfo;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.result.ActivityResult;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class c1 {
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m3881(Object obj, g8 g8Var) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback(g8Var);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static g8 m3882(Object obj, n8 n8Var) {
        g8 g8Var = new g8(n8Var, 0);
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, g8Var);
        return g8Var;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static void m3883(ShortcutInfo.Builder builder) {
        builder.setExcludedFromSurfaces(0);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static PresentationSession m3884(BiometricPrompt.CryptoObject cryptoObject) {
        return cryptoObject.getPresentationSession();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static String m3885(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static Object m3886(Bundle bundle, String str) {
        return bundle.getParcelable(str, ActivityResult.class);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static LocaleList m3887(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m3888(Object obj, LocaleList localeList) {
        ((LocaleManager) obj).setApplicationLocales(localeList);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static boolean m3889(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static LocaleList m3890(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static OnBackInvokedDispatcher m3891(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static BiometricPrompt.CryptoObject m3892(PresentationSession presentationSession) {
        return new BiometricPrompt.CryptoObject(presentationSession);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static PackageInfo m3893(PackageManager packageManager, Context context) {
        return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
    }
}
