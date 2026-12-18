package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n80 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final qn1 f10096;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final qn1 f10097;

    static {
        Float valueOf = Float.valueOf(0.0f);
        ut1 ut1Var = new ut1(valueOf, valueOf);
        Float valueOf2 = Float.valueOf(0.5f);
        new n80(ut1Var, new ut1(valueOf2, valueOf2));
    }

    public n80(ut1... ut1VarArr) {
        int length = ut1VarArr.length;
        this.f10097 = new qn1(length);
        this.f10096 = new qn1(length);
        int i2 = 0;
        while (true) {
            qn1 qn1Var = this.f10097;
            if (i2 >= length) {
                qk0.m8591(qn1Var);
                qk0.m8591(this.f10096);
                return;
            } else {
                qn1Var.m8686(((Number) ut1VarArr[i2].f14851).floatValue());
                this.f10096.m8686(((Number) ut1VarArr[i2].f14852).floatValue());
                i2++;
            }
        }
    }
}
