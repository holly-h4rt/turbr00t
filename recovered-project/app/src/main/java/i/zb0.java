package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zb0 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17230;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ tb0 f17231;

    public /* synthetic */ zb0(tb0 tb0Var, int i2) {
        this.f17230 = i2;
        this.f17231 = tb0Var;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        ac0 ac0Var;
        int i2 = this.f17230;
        tb0 tb0Var = this.f17231;
        if (i2 == 0) {
            mi1Var.dismiss();
            tb0Var.f13939.requestFocusName();
            return;
        }
        bc0 bc0Var = (bc0) tb0Var.f13947;
        if (mi1Var.m7286() == 0) {
            ac0Var = new ac0(this, bc0Var.f3147, mi1Var, 0);
        } else {
            if (mi1Var.m7286() != 1) {
                idm.internet.download.manager.a.m10855(bc0Var.f3147.getApplicationContext(), tb0Var.f13942, true);
                mi1Var.dismiss();
                tb0Var.f13945.dismiss();
                return;
            }
            ac0Var = new ac0(this, bc0Var.f3147, mi1Var, 1);
        }
        ac0Var.execute();
    }
}
