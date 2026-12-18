package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ac2 extends u implements vx {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final bx f2668;

    public ac2(bx bxVar, kx kxVar) {
        super(kxVar, true);
        this.f2668 = bxVar;
    }

    @Override // i.vx
    public final vx getCallerFrame() {
        bx bxVar = this.f2668;
        if (bxVar instanceof vx) {
            return (vx) bxVar;
        }
        return null;
    }

    @Override // i.i51
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public void mo3437(Object obj) {
        this.f2668.resumeWith(e10.m5036(obj));
    }

    @Override // i.i51
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public void mo3438(Object obj) {
        ji.m6285(y21.m9996(this.f2668), e10.m5036(obj));
    }

    @Override // i.i51
    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final boolean mo3439() {
        return true;
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public void mo3440() {
    }
}
