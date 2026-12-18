package i;

import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class rv0 implements fg2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final tw0 f13087;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final eo0 f13088;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ xv0 f13089;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f13090;

    public rv0(xv0 xv0Var, tw0 tw0Var) {
        tw0Var.getClass();
        this.f13089 = xv0Var;
        this.f13087 = tw0Var;
        this.f13088 = new eo0(((b22) xv0Var.f16416.f13865).f2954.timeout());
    }

    @Override // i.fg2
    public final dn2 timeout() {
        return this.f13088;
    }

    @Override // i.fg2
    /* renamed from: ۦۖۙ */
    public long mo3602(zk zkVar, long j) {
        xv0 xv0Var = this.f13089;
        zkVar.getClass();
        try {
            return ((b22) xv0Var.f16416.f13865).mo3602(zkVar, j);
        } catch (IOException e) {
            xv0Var.f16414.mo5467();
            this.m8921(xv0.f16411);
            throw e;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m8921(it0 it0Var) {
        rr1 rr1Var;
        hq hqVar;
        it0Var.getClass();
        xv0 xv0Var = this.f13089;
        int i2 = xv0Var.f16413;
        if (i2 != 6) {
            if (i2 != 5) {
                ao1.m3533(i2, "state: ");
                return;
            }
            eo0 eo0Var = this.f13088;
            dn2 dn2Var = eo0Var.f5162;
            eo0Var.f5162 = dn2.f4547;
            dn2Var.mo4870();
            dn2Var.mo4869();
            xv0Var.f16413 = 6;
            if (it0Var.size() <= 0 || (rr1Var = xv0Var.f16415) == null || (hqVar = rr1Var.f13024) == null) {
                return;
            }
            rw0.m8925(hqVar, this.f13087, it0Var);
        }
    }
}
