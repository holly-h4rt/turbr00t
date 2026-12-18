package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jw1 implements p72 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final p72 f8028;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final long f8029;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ qw1 f8030;

    public jw1(qw1 qw1Var, p72 p72Var) {
        p72Var.getClass();
        this.f8030 = qw1Var;
        this.f8028 = p72Var;
        this.f8029 = b23.m3617();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f8030.f12557.get()) {
            uv2.m9594(21, "Statement is recycled");
            throw null;
        }
        if (this.f8029 == b23.m3617()) {
            this.f8028.close();
        } else {
            uv2.m9594(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // i.p72
    public final byte[] getBlob(int i2) {
        if (this.f8030.f12557.get()) {
            uv2.m9594(21, "Statement is recycled");
            throw null;
        }
        if (this.f8029 == b23.m3617()) {
            return this.f8028.getBlob(i2);
        }
        uv2.m9594(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // i.p72
    public final int getColumnCount() {
        if (this.f8030.f12557.get()) {
            uv2.m9594(21, "Statement is recycled");
            throw null;
        }
        if (this.f8029 == b23.m3617()) {
            return this.f8028.getColumnCount();
        }
        uv2.m9594(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // i.p72
    public final String getColumnName(int i2) {
        if (this.f8030.f12557.get()) {
            uv2.m9594(21, "Statement is recycled");
            throw null;
        }
        if (this.f8029 == b23.m3617()) {
            return this.f8028.getColumnName(i2);
        }
        uv2.m9594(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // i.p72
    public final long getLong(int i2) {
        if (this.f8030.f12557.get()) {
            uv2.m9594(21, "Statement is recycled");
            throw null;
        }
        if (this.f8029 == b23.m3617()) {
            return this.f8028.getLong(i2);
        }
        uv2.m9594(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // i.p72
    public final String getText(int i2) {
        if (this.f8030.f12557.get()) {
            uv2.m9594(21, "Statement is recycled");
            throw null;
        }
        if (this.f8029 == b23.m3617()) {
            return this.f8028.getText(i2);
        }
        uv2.m9594(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // i.p72
    public final boolean isNull(int i2) {
        if (this.f8030.f12557.get()) {
            uv2.m9594(21, "Statement is recycled");
            throw null;
        }
        if (this.f8029 == b23.m3617()) {
            return this.f8028.isNull(i2);
        }
        uv2.m9594(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // i.p72
    public final void reset() {
        if (this.f8030.f12557.get()) {
            uv2.m9594(21, "Statement is recycled");
            throw null;
        }
        if (this.f8029 == b23.m3617()) {
            this.f8028.reset();
        } else {
            uv2.m9594(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // i.p72
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo6372(int i2, byte[] bArr) {
        if (this.f8030.f12557.get()) {
            uv2.m9594(21, "Statement is recycled");
            throw null;
        }
        if (this.f8029 == b23.m3617()) {
            this.f8028.mo6372(i2, bArr);
        } else {
            uv2.m9594(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // i.p72
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo6373(int i2, long j) {
        if (this.f8030.f12557.get()) {
            uv2.m9594(21, "Statement is recycled");
            throw null;
        }
        if (this.f8029 == b23.m3617()) {
            this.f8028.mo6373(i2, j);
        } else {
            uv2.m9594(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // i.p72
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo6374(int i2) {
        if (this.f8030.f12557.get()) {
            uv2.m9594(21, "Statement is recycled");
            throw null;
        }
        if (this.f8029 == b23.m3617()) {
            this.f8028.mo6374(i2);
        } else {
            uv2.m9594(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // i.p72
    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final void mo6375(int i2, String str) {
        str.getClass();
        if (this.f8030.f12557.get()) {
            uv2.m9594(21, "Statement is recycled");
            throw null;
        }
        if (this.f8029 == b23.m3617()) {
            this.f8028.mo6375(i2, str);
        } else {
            uv2.m9594(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // i.p72
    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public final boolean mo6376() {
        if (this.f8030.f12557.get()) {
            uv2.m9594(21, "Statement is recycled");
            throw null;
        }
        if (this.f8029 == b23.m3617()) {
            return this.f8028.mo6376();
        }
        uv2.m9594(21, "Attempted to use statement on a different thread");
        throw null;
    }
}
