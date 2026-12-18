package i;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class qc2 extends du implements cq1 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f12229 = AtomicIntegerFieldUpdater.newUpdater(qc2.class, "cleanedAndPointers$volatile");
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final long f12230;

    public qc2(long j, qc2 qc2Var, int i2) {
        super(qc2Var);
        this.f12230 = j;
        this.cleanedAndPointers$volatile = i2 << 16;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m8468() {
        if (f12229.incrementAndGet(this) == mo6781()) {
            m4920();
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean m8469() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f12229;
            i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 == mo6781() && m4923() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 65536 + i2));
        return true;
    }

    /* renamed from: ۦۖۚ */
    public abstract int mo6781();

    /* renamed from: ۦۖۛ */
    public abstract void mo6782(int i2, kx kxVar);

    @Override // i.du
    /* renamed from: ۦۖۡ */
    public final boolean mo4916() {
        return f12229.get(this) == mo6781() && m4923() != null;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final boolean m8470() {
        return f12229.addAndGet(this, -65536) == mo6781() && m4923() != null;
    }
}
