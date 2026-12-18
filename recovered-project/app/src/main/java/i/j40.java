package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class j40 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7554;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ n9 f7555;

    public /* synthetic */ j40(n9 n9Var, int i2) {
        this.f7554 = i2;
        this.f7555 = n9Var;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        Integer valueOf;
        int i2 = this.f7554;
        n9 n9Var = this.f7555;
        if (i2 != 0) {
            valueOf = null;
        } else {
            int m4499 = d43.m4499(0, mi1Var.f9660.getText());
            if (m4499 < 10) {
                m4499 = -1;
            }
            valueOf = Integer.valueOf(m4499);
        }
        n9Var.mo1159(valueOf);
        mi1Var.dismiss();
    }
}
