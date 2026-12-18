package i;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lp extends qc2 {

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final gl f9073;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReferenceArray f9074;

    public lp(long j, lp lpVar, gl glVar, int i2) {
        super(j, lpVar, i2);
        this.f9073 = glVar;
        this.f9074 = new AtomicReferenceArray(il.f7324 << 1);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m6778(int i2, boolean z) {
        if (z) {
            gl glVar = this.f9073;
            glVar.getClass();
            glVar.m5674((this.f12230 * il.f7324) + i2);
        }
        m8468();
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m6779(int i2, Object obj) {
        this.f9074.set(i2 << 1, obj);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m6780(int i2, Object obj) {
        this.f9074.set((i2 << 1) + 1, obj);
    }

    @Override // i.qc2
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final int mo6781() {
        return il.f7324;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        r2.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0042, code lost:
    
        m6779(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0045, code lost:
    
        if (r0 == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return;
     */
    @Override // i.qc2
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo6782(int i2, kx kxVar) {
        int i3 = il.f7324;
        boolean z = i2 >= i3;
        if (z) {
            i2 -= i3;
        }
        this.f9074.get(i2 << 1);
        while (true) {
            Object m6783 = m6783(i2);
            boolean z2 = m6783 instanceof s93;
            gl glVar = this.f9073;
            if (z2 || (m6783 instanceof t93)) {
                if (m6784(i2, m6783, z ? il.f7321 : il.f7313)) {
                    m6779(i2, null);
                    m6778(i2, !z);
                    if (!z) {
                        return;
                    }
                }
            } else {
                if (m6783 == il.f7321 || m6783 == il.f7313) {
                    break;
                }
                if (m6783 != il.f7322 && m6783 != il.f7318) {
                    if (m6783 == il.f7320 || m6783 == il.f7319 || m6783 == il.f7314) {
                        return;
                    }
                    l50.m6675(m6783, "unexpected state: ");
                    return;
                }
            }
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Object m6783(int i2) {
        return this.f9074.get((i2 << 1) + 1);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean m6784(int i2, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i3 = (i2 << 1) + 1;
        do {
            atomicReferenceArray = this.f9074;
            if (atomicReferenceArray.compareAndSet(i3, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i3) == obj);
        return false;
    }
}
