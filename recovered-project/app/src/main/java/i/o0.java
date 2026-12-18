package i;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o0 extends j0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final AtomicReferenceFieldUpdater f10477;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final AtomicReferenceFieldUpdater f10478;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final AtomicReferenceFieldUpdater f10479;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final AtomicReferenceFieldUpdater f10480;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final AtomicReferenceFieldUpdater f10481;

    public o0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f10480 = atomicReferenceFieldUpdater;
        this.f10479 = atomicReferenceFieldUpdater2;
        this.f10481 = atomicReferenceFieldUpdater3;
        this.f10478 = atomicReferenceFieldUpdater4;
        this.f10477 = atomicReferenceFieldUpdater5;
    }

    @Override // i.j0
    /* renamed from: ۦۖ۠ */
    public final void mo6176(r0 r0Var, Thread thread) {
        this.f10480.lazySet(r0Var, thread);
    }

    @Override // i.j0
    /* renamed from: ۦۖۢ */
    public final void mo6177(r0 r0Var, r0 r0Var2) {
        this.f10479.lazySet(r0Var, r0Var2);
    }

    @Override // i.j0
    /* renamed from: ۦۖۨ */
    public final boolean mo6178(s0 s0Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f10477;
            if (atomicReferenceFieldUpdater.compareAndSet(s0Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(s0Var) == obj);
        return false;
    }

    @Override // i.j0
    /* renamed from: ۦۖ۫ */
    public final boolean mo6179(s0 s0Var, n0 n0Var, n0 n0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f10478;
            if (atomicReferenceFieldUpdater.compareAndSet(s0Var, n0Var, n0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(s0Var) == n0Var);
        return false;
    }

    @Override // i.j0
    /* renamed from: ۦۖ۬ */
    public final boolean mo6180(s0 s0Var, r0 r0Var, r0 r0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f10481;
            if (atomicReferenceFieldUpdater.compareAndSet(s0Var, r0Var, r0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(s0Var) == r0Var);
        return false;
    }
}
