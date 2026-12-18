package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sk2 extends tk2 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final iq0 f13513;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk2(bq0 bq0Var, String str) {
        super(bq0Var, str);
        bq0Var.getClass();
        str.getClass();
        this.f13513 = bq0Var.m3814(str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f13513.close();
        this.f14142 = true;
    }

    @Override // i.p72
    public final byte[] getBlob(int i2) {
        m9343();
        uv2.m9594(21, "no row");
        throw null;
    }

    @Override // i.p72
    public final int getColumnCount() {
        m9343();
        return 0;
    }

    @Override // i.p72
    public final String getColumnName(int i2) {
        m9343();
        uv2.m9594(21, "no row");
        throw null;
    }

    @Override // i.p72
    public final long getLong(int i2) {
        m9343();
        uv2.m9594(21, "no row");
        throw null;
    }

    @Override // i.p72
    public final String getText(int i2) {
        m9343();
        uv2.m9594(21, "no row");
        throw null;
    }

    @Override // i.p72
    public final boolean isNull(int i2) {
        m9343();
        uv2.m9594(21, "no row");
        throw null;
    }

    @Override // i.p72
    public final void reset() {
    }

    @Override // i.p72
    /* renamed from: ۦۖۨ */
    public final void mo6372(int i2, byte[] bArr) {
        m9343();
        this.f13513.mo5885(i2, bArr);
    }

    @Override // i.p72
    /* renamed from: ۦۖ۫ */
    public final void mo6373(int i2, long j) {
        m9343();
        this.f13513.mo5886(i2, j);
    }

    @Override // i.p72
    /* renamed from: ۦۖ۬ */
    public final void mo6374(int i2) {
        m9343();
        this.f13513.mo5887(i2);
    }

    @Override // i.p72
    /* renamed from: ۦۗۨ */
    public final void mo6375(int i2, String str) {
        str.getClass();
        m9343();
        this.f13513.mo5884(i2, str);
    }

    @Override // i.p72
    /* renamed from: ۦۘۡ */
    public final boolean mo6376() {
        m9343();
        this.f13513.f7399.execute();
        return false;
    }
}
