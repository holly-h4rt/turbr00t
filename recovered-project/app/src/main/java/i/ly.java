package i;

import android.hardware.biometrics.BiometricPrompt;
import androidx.core.widget.NestedScrollView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ly {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static long m7045(BiometricPrompt.CryptoObject cryptoObject) {
        return cryptoObject.getOperationHandle();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static BiometricPrompt.CryptoObject m7046(long j) {
        return new BiometricPrompt.CryptoObject(j);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m7047(NestedScrollView nestedScrollView, float f) {
        try {
            nestedScrollView.setFrameContentVelocity(f);
        } catch (LinkageError unused) {
        }
    }
}
