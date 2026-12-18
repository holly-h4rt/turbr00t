package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fh2 implements bx, vx {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final bx f5610;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final kx f5611;

    public fh2(bx bxVar, kx kxVar) {
        this.f5610 = bxVar;
        this.f5611 = kxVar;
    }

    @Override // i.vx
    public final vx getCallerFrame() {
        bx bxVar = this.f5610;
        if (bxVar instanceof vx) {
            return (vx) bxVar;
        }
        return null;
    }

    @Override // i.bx
    public final kx getContext() {
        return this.f5611;
    }

    @Override // i.bx
    public final void resumeWith(Object obj) {
        this.f5610.resumeWith(obj);
    }
}
