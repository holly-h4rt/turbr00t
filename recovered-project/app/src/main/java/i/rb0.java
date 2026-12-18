package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rb0 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12845;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ tb0 f12846;

    public /* synthetic */ rb0(tb0 tb0Var, int i2) {
        this.f12845 = i2;
        this.f12846 = tb0Var;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        sb0 sb0Var;
        int i2 = this.f12845;
        tb0 tb0Var = this.f12846;
        if (i2 == 0) {
            mi1Var.dismiss();
            tb0Var.f13939.requestFocusName();
            return;
        }
        ub0 ub0Var = (ub0) tb0Var.f13947;
        if (mi1Var.m7286() == 0) {
            sb0Var = new sb0(this, ub0Var.f14548, mi1Var, 0);
        } else {
            if (mi1Var.m7286() != 1) {
                idm.internet.download.manager.a.m10855(ub0Var.f14548.getApplicationContext(), tb0Var.f13942, true);
                mi1Var.dismiss();
                tb0Var.f13945.dismiss();
                return;
            }
            sb0Var = new sb0(this, ub0Var.f14548, mi1Var, 1);
        }
        sb0Var.execute();
    }
}
