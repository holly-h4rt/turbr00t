package i;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.security.identity.PresentationSession;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mb extends BiometricPrompt$AuthenticationCallback {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ e10 f9515;

    public mb(e10 e10Var) {
        this.f9515 = e10Var;
    }

    public final void onAuthenticationError(int i2, CharSequence charSequence) {
        this.f9515.mo5056(i2, charSequence);
    }

    public final void onAuthenticationFailed() {
        this.f9515.O();
    }

    public final void onAuthenticationHelp(int i2, CharSequence charSequence) {
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        th thVar;
        int i2;
        int i3;
        BiometricPrompt.CryptoObject m6053;
        KeyAgreement m7618;
        PresentationSession m3884;
        IdentityCredential m3588;
        if (authenticationResult != null && (m6053 = i7.m6053(authenticationResult)) != null) {
            Cipher m6056 = i7.m6056(m6053);
            if (m6056 != null) {
                thVar = new th(m6056);
            } else {
                Signature m6063 = i7.m6063(m6053);
                if (m6063 != null) {
                    thVar = new th(m6063);
                } else {
                    Mac m6047 = i7.m6047(m6053);
                    if (m6047 != null) {
                        thVar = new th(m6047);
                    } else {
                        int i4 = Build.VERSION.SDK_INT;
                        if (i4 >= 30 && (m3588 = b1.m3588(m6053)) != null) {
                            thVar = new th(m3588);
                        } else if (i4 >= 33 && (m3884 = c1.m3884(m6053)) != null) {
                            thVar = new th(m3884);
                        } else if (i4 >= 36 && ky.m6639() >= 3600001 && (m7618 = ny.m7618(m6053)) != null) {
                            thVar = new th(m7618);
                        } else if (i4 >= 35) {
                            long m7045 = ly.m7045(m6053);
                            if (m7045 != 0) {
                                thVar = new th(m7045);
                            }
                        }
                    }
                }
            }
            i2 = Build.VERSION.SDK_INT;
            if (i2 < 30) {
                if (authenticationResult != null) {
                    i3 = b1.m3586(authenticationResult);
                }
                i3 = -1;
            } else {
                if (i2 != 29) {
                    i3 = 2;
                }
                i3 = -1;
            }
            this.f9515.mo5057(new sh(thVar, i3));
        }
        thVar = null;
        i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
        }
        this.f9515.mo5057(new sh(thVar, i3));
    }
}
