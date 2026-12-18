package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h62 implements h72 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final g22 f6491;

    public h62(g22 g22Var) {
        g22Var.getClass();
        this.f6491 = g22Var;
    }

    @Override // i.h72
    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // i.h72
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final g72 mo5730() {
        throw new IllegalStateException("already connected");
    }

    @Override // i.h72
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final g72 mo5731() {
        throw new IllegalStateException("already connected");
    }

    @Override // i.h72
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final g22 mo5732() {
        return this.f6491;
    }

    @Override // i.h72
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final h72 mo5733() {
        throw new IllegalStateException("unexpected retry");
    }

    @Override // i.h72
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean mo5734() {
        return true;
    }
}
