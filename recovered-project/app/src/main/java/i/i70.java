package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i70 extends do0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f7049;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ j70 f7050;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ n70 f7051;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i70(fg2 fg2Var, n70 n70Var, j70 j70Var) {
        super(fg2Var);
        this.f7051 = n70Var;
        this.f7050 = j70Var;
    }

    @Override // i.do0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        if (this.f7049) {
            return;
        }
        this.f7049 = true;
        n70 n70Var = this.f7051;
        j70 j70Var = this.f7050;
        synchronized (n70Var) {
            int i2 = j70Var.f7626 - 1;
            j70Var.f7626 = i2;
            if (i2 == 0 && j70Var.f7621) {
                n70Var.m7493(j70Var);
            }
        }
    }
}
