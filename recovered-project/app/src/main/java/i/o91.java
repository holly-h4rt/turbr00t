package i;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o91 extends nx implements r20 {

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f10617 = AtomicIntegerFieldUpdater.newUpdater(o91.class, "runningWorkers$volatile");
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f10618;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final lb1 f10619;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final Object f10620;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final nx f10621;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ r20 f10622;

    /* JADX WARN: Multi-variable type inference failed */
    public o91(nx nxVar, int i2) {
        r20 r20Var = nxVar instanceof r20 ? (r20) nxVar : null;
        this.f10622 = r20Var == null ? n10.f9962 : r20Var;
        this.f10621 = nxVar;
        this.f10618 = i2;
        this.f10619 = new lb1();
        this.f10620 = new Object();
    }

    @Override // i.nx
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10621);
        sb.append(".limitedParallelism(");
        return f30.m5297(sb, this.f10618, ')');
    }

    @Override // i.r20
    /* renamed from: ۦۗۖ */
    public final void mo5374(long j, qn qnVar) {
        this.f10622.mo5374(j, qnVar);
    }

    @Override // i.r20
    /* renamed from: ۦۗۢ */
    public final x70 mo5375(long j, fn2 fn2Var, kx kxVar) {
        return this.f10622.mo5375(j, fn2Var, kxVar);
    }

    @Override // i.nx
    /* renamed from: ۦۙۥ */
    public final void mo4123(kx kxVar, Runnable runnable) {
        Runnable m7636;
        this.f10619.m6738(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f10617;
        if (atomicIntegerFieldUpdater.get(this) >= this.f10618 || !m7637() || (m7636 = m7636()) == null) {
            return;
        }
        try {
            this.f10621.mo4123(this, new xq0(this, m7636, false, 7));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public final Runnable m7636() {
        while (true) {
            Runnable runnable = (Runnable) this.f10619.m6736();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f10620) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f10617;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f10619.m6739() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public final boolean m7637() {
        synchronized (this.f10620) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f10617;
            if (atomicIntegerFieldUpdater.get(this) >= this.f10618) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // i.nx
    /* renamed from: ۦۙ۬ */
    public final void mo4124(kx kxVar, Runnable runnable) {
        Runnable m7636;
        this.f10619.m6738(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f10617;
        if (atomicIntegerFieldUpdater.get(this) >= this.f10618 || !m7637() || (m7636 = m7636()) == null) {
            return;
        }
        try {
            ji.m6286(this.f10621, this, new xq0(this, m7636, false, 7));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }
}
