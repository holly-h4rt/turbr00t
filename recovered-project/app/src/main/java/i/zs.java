package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zs implements bx {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final zs f17461 = new zs(0);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final zs f17462 = new zs(1);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17463;

    public /* synthetic */ zs(int i2) {
        this.f17463 = i2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m10423(Object obj) {
    }

    @Override // i.bx
    public final kx getContext() {
        if (this.f17463 != 0) {
            return vf0.f15229;
        }
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // i.bx
    public final void resumeWith(Object obj) {
        if (this.f17463 == 0) {
            throw new IllegalStateException("This continuation is already complete");
        }
    }

    public String toString() {
        return this.f17463 != 0 ? super.toString() : "This continuation is already complete";
    }
}
