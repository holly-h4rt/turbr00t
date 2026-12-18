package i;

import android.os.CancellationSignal;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tn {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public sn f14197;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public CancellationSignal f14198;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9363() {
        CancellationSignal cancellationSignal = this.f14198;
        if (cancellationSignal != null) {
            try {
                cancellationSignal.cancel();
            } catch (NullPointerException unused) {
            }
            this.f14198 = null;
        }
        sn snVar = this.f14197;
        if (snVar != null) {
            try {
                snVar.m9181();
            } catch (NullPointerException unused2) {
            }
            this.f14197 = null;
        }
    }
}
