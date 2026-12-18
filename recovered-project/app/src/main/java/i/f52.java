package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f52 extends h52 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ak1 f5400;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f5401;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int f5402;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ byte[] f5403;

    public f52(ak1 ak1Var, byte[] bArr, int i2, int i3) {
        this.f5400 = ak1Var;
        this.f5401 = i2;
        this.f5403 = bArr;
        this.f5402 = i3;
    }

    @Override // i.h52
    public final long contentLength() {
        return this.f5401;
    }

    @Override // i.h52
    public final ak1 contentType() {
        return this.f5400;
    }

    @Override // i.h52
    public final void writeTo(jl jlVar) {
        a22 a22Var = (a22) jlVar;
        byte[] bArr = this.f5403;
        bArr.getClass();
        if (a22Var.f2494) {
            jk.m6318("closed");
        } else {
            a22Var.f2493.write(bArr, this.f5402, this.f5401);
            a22Var.m3318();
        }
    }
}
