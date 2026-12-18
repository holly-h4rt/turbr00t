package i;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class nk0 extends vq0 implements mq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final nk0 f10285 = new vq0(1, qk0.class, "checkForFingerprintPreAuthenticationErrors", "checkForFingerprintPreAuthenticationErrors(Landroidx/biometric/internal/FingerprintManagerCompat;)I", 1);

    @Override // i.mq0
    public final Object invoke(Object obj) {
        int i2;
        tk0 tk0Var = (tk0) obj;
        tk0Var.getClass();
        Context context = tk0Var.f14139;
        FingerprintManager m9163 = sk0.m9163(context);
        if (m9163 == null || !sk0.m9162(m9163)) {
            i2 = 12;
        } else {
            FingerprintManager m91632 = sk0.m9163(context);
            i2 = (m91632 == null || !sk0.m9165(m91632)) ? 11 : 0;
        }
        return Integer.valueOf(i2);
    }
}
