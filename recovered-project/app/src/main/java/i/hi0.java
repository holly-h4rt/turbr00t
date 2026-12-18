package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hi0 implements h72 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final g72 f6660;

    public hi0(Throwable th) {
        this.f6660 = new g72(this, null, th, 2);
    }

    @Override // i.h72
    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // i.h72
    /* renamed from: ۦۖۢ */
    public final g72 mo5730() {
        return this.f6660;
    }

    @Override // i.h72
    /* renamed from: ۦۖۦ */
    public final g72 mo5731() {
        return this.f6660;
    }

    @Override // i.h72
    /* renamed from: ۦۖۨ */
    public final g22 mo5732() {
        throw new IllegalStateException("unexpected call");
    }

    @Override // i.h72
    /* renamed from: ۦۖ۫ */
    public final h72 mo5733() {
        throw new IllegalStateException("unexpected retry");
    }

    @Override // i.h72
    /* renamed from: ۦۖ۬ */
    public final boolean mo5734() {
        return false;
    }
}
