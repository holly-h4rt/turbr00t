package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class a40 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2503;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f2504;

    public /* synthetic */ a40(mi1 mi1Var, int i2) {
        this.f2503 = i2;
        this.f2504 = mi1Var;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f2503;
        mi1 mi1Var2 = this.f2504;
        if (i2 == 0 || i2 == 1) {
            mi1Var.dismiss();
        }
        mi1Var2.dismiss();
    }
}
