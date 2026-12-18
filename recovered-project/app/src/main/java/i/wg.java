package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wg extends lg {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ int f15749;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f15750;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg(np1 np1Var, int i2) {
        super(np1Var);
        this.f15749 = i2;
        np1Var.getClass();
        this.f15750 = 7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg(ov ovVar, int i2) {
        super(ovVar);
        this.f15749 = i2;
        ovVar.getClass();
        this.f15750 = i2 != 4 ? 6 : 9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg(xg xgVar) {
        super(xgVar);
        this.f15749 = 1;
        xgVar.getClass();
        this.f15750 = 5;
    }

    @Override // i.lg
    /* renamed from: ۦۖ۠ */
    public final boolean mo5684(Object obj) {
        int i2 = this.f15749;
        if (i2 != 0 && i2 != 1) {
            if (i2 == 2) {
                lp1 lp1Var = (lp1) obj;
                lp1Var.getClass();
                if (lp1Var.f9084 || !lp1Var.f9087 || !lp1Var.f9086) {
                    return true;
                }
            } else if (i2 == 3) {
                lp1 lp1Var2 = (lp1) obj;
                lp1Var2.getClass();
                if (!lp1Var2.f9087 || lp1Var2.f9088 || lp1Var2.f9084) {
                    return true;
                }
            }
            return false;
        }
        return true ^ ((Boolean) obj).booleanValue();
    }

    @Override // i.lg
    /* renamed from: ۦۖۢ */
    public final int mo5685() {
        return this.f15750;
    }

    @Override // i.fv
    /* renamed from: ۦۖ۬ */
    public final boolean mo5451(jd3 jd3Var) {
        int i2 = this.f15749;
        jd3Var.getClass();
        if (i2 == 0) {
            return jd3Var.f7712.f6360;
        }
        gw gwVar = jd3Var.f7712;
        if (i2 == 1) {
            return gwVar.f6352;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                return gwVar.f6353;
            }
            if (gwVar.f6359 == op1.f10841) {
                return true;
            }
        } else if (gwVar.f6359 == op1.f10839) {
            return true;
        }
        return false;
    }
}
