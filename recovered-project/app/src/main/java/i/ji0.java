package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ji0 extends am2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ h72 f7840;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ ki0 f7841;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji0(String str, h72 h72Var, ki0 ki0Var) {
        super(str);
        this.f7840 = h72Var;
        this.f7841 = ki0Var;
    }

    @Override // i.am2
    /* renamed from: ۦۖ۫ */
    public final long mo3521() {
        g72 g72Var;
        h72 h72Var = this.f7840;
        try {
            g72Var = h72Var.mo5730();
        } catch (Throwable th) {
            g72Var = new g72(h72Var, null, th, 2);
        }
        ki0 ki0Var = this.f7841;
        if (!ki0Var.f8439.contains(h72Var)) {
            return -1L;
        }
        ki0Var.f8436.put(g72Var);
        return -1L;
    }
}
