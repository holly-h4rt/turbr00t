package i;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ph {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static BiometricManager m8209(Context context) {
        return (BiometricManager) context.getSystemService(BiometricManager.class);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int m8210(BiometricManager biometricManager) {
        return biometricManager.canAuthenticate();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static Method m8211() {
        try {
            return BiometricManager.class.getMethod("canAuthenticate", BiometricPrompt.CryptoObject.class);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
