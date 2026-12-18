package i;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gd3 {
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final AtomicReferenceArray f6115 = new AtomicReferenceArray(128);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6113 = AtomicReferenceFieldUpdater.newUpdater(gd3.class, Object.class, "lastScheduledTask$volatile");

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final /* synthetic */ long f6111 = sa2.f13416.objectFieldOffset(gd3.class.getDeclaredField("lastScheduledTask$volatile"));

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6114 = AtomicIntegerFieldUpdater.newUpdater(gd3.class, "producerIndex$volatile");

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6112 = AtomicIntegerFieldUpdater.newUpdater(gd3.class, "consumerIndex$volatile");

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6110 = AtomicIntegerFieldUpdater.newUpdater(gd3.class, "blockingTasksInBuffer$volatile");

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final bm2 m5530() {
        f6113.getClass();
        bm2 bm2Var = (bm2) sa2.f13416.getAndSetObject(this, f6111, (Object) null);
        return bm2Var == null ? m5531() : bm2Var;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final bm2 m5531() {
        bm2 bm2Var;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6112;
            int i2 = atomicIntegerFieldUpdater.get(this);
            bm2Var = null;
            if (i2 - f6114.get(this) == 0) {
                break;
            }
            int i3 = i2 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 + 1) && (bm2Var = (bm2) this.f6115.getAndSet(i3, null)) != null) {
                if (bm2Var.f3332) {
                    f6110.decrementAndGet(this);
                }
            }
        }
        return bm2Var;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m5532(tr0 tr0Var) {
        f6113.getClass();
        bm2 bm2Var = (bm2) sa2.f13416.getAndSetObject(this, f6111, (Object) null);
        if (bm2Var == null) {
            tr0Var.m6738(bm2Var);
            while (true) {
                bm2 m5531 = m5531();
                if (m5531 == null) {
                    return;
                }
                tr0Var.m6738(m5531);
            }
        }
        tr0Var.m6738(m5531);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final long m5533(int i2, z32 z32Var) {
        gd3 gd3Var;
        while (true) {
            f6113.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f6111;
            bm2 bm2Var = (bm2) unsafe.getObjectVolatile(this, j);
            if (bm2Var == null || ((2 >>> (bm2Var.f3332 ? 1 : 0)) & i2) == 0) {
                break;
            }
            gm2.f6249.getClass();
            long nanoTime = System.nanoTime() - bm2Var.f3331;
            long j2 = gm2.f6251;
            if (nanoTime < j2) {
                return j2 - nanoTime;
            }
            while (true) {
                Unsafe unsafe2 = sa2.f13416;
                gd3Var = this;
                if (unsafe2.compareAndSwapObject(gd3Var, f6111, bm2Var, (Object) null)) {
                    z32Var.f17119 = bm2Var;
                    return -1L;
                }
                if (unsafe2.getObjectVolatile(gd3Var, j) != bm2Var) {
                    break;
                }
                this = gd3Var;
            }
            this = gd3Var;
        }
        return -2L;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final bm2 m5534() {
        gd3 gd3Var;
        while (true) {
            f6113.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f6111;
            bm2 bm2Var = (bm2) unsafe.getObjectVolatile(this, j);
            if (bm2Var == null || !bm2Var.f3332) {
                break;
            }
            while (true) {
                Unsafe unsafe2 = sa2.f13416;
                gd3Var = this;
                if (unsafe2.compareAndSwapObject(gd3Var, f6111, bm2Var, (Object) null)) {
                    return bm2Var;
                }
                if (unsafe2.getObjectVolatile(gd3Var, j) != bm2Var) {
                    break;
                }
                this = gd3Var;
            }
            this = gd3Var;
        }
        gd3 gd3Var2 = this;
        int i2 = f6112.get(gd3Var2);
        int i3 = f6114.get(gd3Var2);
        while (i2 != i3 && f6110.get(gd3Var2) != 0) {
            i3--;
            bm2 m5535 = gd3Var2.m5535(i3, true);
            if (m5535 != null) {
                return m5535;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
    
        if (r6 == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0019, code lost:
    
        i.gd3.f6110.decrementAndGet(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000f, code lost:
    
        if (r1.f3332 == r6) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if (r0.compareAndSet(r5, r1, null) == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
    
        if (r0.get(r5) != r1) goto L15;
     */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bm2 m5535(int i2, boolean z) {
        int i3 = i2 & 127;
        AtomicReferenceArray atomicReferenceArray = this.f6115;
        bm2 bm2Var = (bm2) atomicReferenceArray.get(i3);
        if (bm2Var != null) {
        }
        return null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final bm2 m5536(bm2 bm2Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6114;
        if (atomicIntegerFieldUpdater.get(this) - f6112.get(this) == 127) {
            return bm2Var;
        }
        if (bm2Var.f3332) {
            f6110.incrementAndGet(this);
        }
        int i2 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f6115;
            if (atomicReferenceArray.get(i2) == null) {
                atomicReferenceArray.lazySet(i2, bm2Var);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final bm2 m5537(bm2 bm2Var, boolean z) {
        if (!z) {
            f6113.getClass();
            bm2Var = (bm2) sa2.f13416.getAndSetObject(this, f6111, bm2Var);
            if (bm2Var == null) {
                return null;
            }
        }
        return m5536(bm2Var);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m5538() {
        f6113.getClass();
        Object objectVolatile = sa2.f13416.getObjectVolatile(this, f6111);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6112;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = f6114;
        return objectVolatile != null ? (atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this)) + 1 : atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this);
    }
}
