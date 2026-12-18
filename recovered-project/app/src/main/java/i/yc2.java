package i;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yc2 extends qc2 {

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReferenceArray f16698;

    public yc2(long j, yc2 yc2Var, int i2) {
        super(j, yc2Var, i2);
        this.f16698 = new AtomicReferenceArray(xc2.f16199);
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f12230 + ", hashCode=" + hashCode() + ']';
    }

    @Override // i.qc2
    /* renamed from: ۦۖۚ */
    public final int mo6781() {
        return xc2.f16199;
    }

    @Override // i.qc2
    /* renamed from: ۦۖۛ */
    public final void mo6782(int i2, kx kxVar) {
        this.f16698.set(i2, xc2.f16198);
        m8468();
    }
}
