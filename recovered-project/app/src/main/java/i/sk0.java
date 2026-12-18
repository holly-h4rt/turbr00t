package i;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class sk0 {
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static FingerprintManager.CryptoObject m9161(t80 t80Var) {
        if (t80Var == null) {
            return null;
        }
        Mac mac = (Mac) t80Var.f13864;
        Signature signature = (Signature) t80Var.f13863;
        Cipher cipher = (Cipher) t80Var.f13865;
        if (cipher != null) {
            return new FingerprintManager.CryptoObject(cipher);
        }
        if (signature != null) {
            return new FingerprintManager.CryptoObject(signature);
        }
        if (mac != null) {
            return new FingerprintManager.CryptoObject(mac);
        }
        return null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static boolean m9162(Object obj) {
        return ((FingerprintManager) obj).isHardwareDetected();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static FingerprintManager m9163(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }
        return null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9164(Object obj, Object obj2, CancellationSignal cancellationSignal, rk0 rk0Var) {
        ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, 0, rk0Var, null);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m9165(Object obj) {
        return ((FingerprintManager) obj).hasEnrolledFingerprints();
    }
}
