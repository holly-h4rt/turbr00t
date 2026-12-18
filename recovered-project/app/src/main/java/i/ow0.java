package i;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ow0 extends oa {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ pw0 f10898;

    public ow0(pw0 pw0Var) {
        this.f10898 = pw0Var;
    }

    @Override // i.oa
    /* renamed from: ۦۖۚ */
    public final void mo3787() {
        this.f10898.m8263(vg0.CANCEL);
        hw0 hw0Var = this.f10898.f11870;
        synchronized (hw0Var) {
            long j = hw0Var.f6892;
            long j2 = hw0Var.f6891;
            if (j < j2) {
                return;
            }
            hw0Var.f6891 = j2 + 1;
            hw0Var.f6889 = System.nanoTime() + 1000000000;
            dm2.m4862(hw0Var.f6893, vs1.m9757(new StringBuilder(), hw0Var.f6877, " ping"), new ga(hw0Var, 6));
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m7773() {
        if (m7645()) {
            throw mo3788(null);
        }
    }

    @Override // i.oa
    /* renamed from: ۦۖۥ */
    public final IOException mo3788(IOException iOException) {
        return new SocketTimeoutException("timeout");
    }
}
