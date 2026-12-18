package i;

import android.hardware.biometrics.BiometricPrompt;
import javax.crypto.KeyAgreement;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ny {
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static KeyAgreement m7618(BiometricPrompt.CryptoObject cryptoObject) {
        return cryptoObject.getKeyAgreement();
    }
}
