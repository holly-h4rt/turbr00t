package i;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tk0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f14139;

    public tk0(Context context) {
        this.f14139 = context;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9339(t80 t80Var, sn snVar) {
        CancellationSignal cancellationSignal;
        if (snVar != null) {
            synchronized (snVar) {
                if (snVar.f13546 == null) {
                    CancellationSignal cancellationSignal2 = new CancellationSignal();
                    snVar.f13546 = cancellationSignal2;
                    if (snVar.f13545) {
                        cancellationSignal2.cancel();
                    }
                }
                cancellationSignal = snVar.f13546;
            }
        } else {
            cancellationSignal = null;
        }
        FingerprintManager m9163 = sk0.m9163(this.f14139);
        if (m9163 != null) {
            sk0.m9164(m9163, sk0.m9161(t80Var), cancellationSignal, new rk0());
        }
    }
}
