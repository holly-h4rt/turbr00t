package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m22 extends h52 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ak1 f9333;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ i52 f9334;

    public m22(ak1 ak1Var, i52 i52Var) {
        this.f9333 = ak1Var;
        this.f9334 = i52Var;
    }

    @Override // i.h52
    public final long contentLength() {
        return this.f9334.contentLength();
    }

    @Override // i.h52
    public final ak1 contentType() {
        return this.f9333;
    }

    @Override // i.h52
    public final void writeTo(jl jlVar) {
        this.f9334.writeTo(new z12((a22) jlVar));
    }
}
