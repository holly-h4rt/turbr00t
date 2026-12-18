package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d52 extends h52 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ak1 f4232;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ xl f4233;

    public d52(ak1 ak1Var, xl xlVar) {
        this.f4232 = ak1Var;
        this.f4233 = xlVar;
    }

    @Override // i.h52
    public final long contentLength() {
        return this.f4233.mo9134();
    }

    @Override // i.h52
    public final ak1 contentType() {
        return this.f4232;
    }

    @Override // i.h52
    public final void writeTo(jl jlVar) {
        ((a22) jlVar).mo3322(this.f4233);
    }
}
