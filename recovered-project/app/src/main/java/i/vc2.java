package i;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class vc2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15157;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f15158;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f15159;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f15160;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15161 = AtomicReferenceFieldUpdater.newUpdater(vc2.class, Object.class, "head$volatile");

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final /* synthetic */ long f15162;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final /* synthetic */ long f15163;
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f15164;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final pn f15165;

    static {
        Unsafe unsafe = sa2.f13416;
        f15162 = unsafe.objectFieldOffset(vc2.class.getDeclaredField("head$volatile"));
        f15160 = AtomicLongFieldUpdater.newUpdater(vc2.class, "deqIdx$volatile");
        f15157 = AtomicReferenceFieldUpdater.newUpdater(vc2.class, Object.class, "tail$volatile");
        f15163 = unsafe.objectFieldOffset(vc2.class.getDeclaredField("tail$volatile"));
        f15158 = AtomicLongFieldUpdater.newUpdater(vc2.class, "enqIdx$volatile");
        f15159 = AtomicIntegerFieldUpdater.newUpdater(vc2.class, "_availablePermits$volatile");
    }

    public vc2(int i2) {
        this.f15164 = i2;
        if (i2 <= 0) {
            jk.m6317(f30.m5276(i2, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i2 < 0) {
            jk.m6317(f30.m5276(i2, "The number of acquired permits should be in 0.."));
            throw null;
        }
        yc2 yc2Var = new yc2(0L, null, 2);
        this.head$volatile = yc2Var;
        this.tail$volatile = yc2Var;
        this._availablePermits$volatile = i2;
        this.f15165 = new pn(this, 2);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9660() {
        int i2;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15159;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i3 = this.f15164;
            if (andIncrement >= i3) {
                do {
                    i2 = atomicIntegerFieldUpdater.get(this);
                    if (i2 <= i3) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, i3));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i3).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!m9662());
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m9661(s93 s93Var) {
        Object m9557;
        Unsafe unsafe;
        vc2 vc2Var = this;
        f15157.getClass();
        Unsafe unsafe2 = sa2.f13416;
        long j = f15163;
        yc2 yc2Var = (yc2) unsafe2.getObjectVolatile(vc2Var, j);
        long andIncrement = f15158.getAndIncrement(vc2Var);
        tc2 tc2Var = tc2.f13968;
        long j2 = andIncrement / xc2.f16199;
        loop0: while (true) {
            m9557 = uv2.m9557(yc2Var, j2, tc2Var);
            if (lt2.m6886(m9557)) {
                break;
            }
            qc2 m6881 = lt2.m6881(m9557);
            while (true) {
                qc2 qc2Var = (qc2) sa2.f13416.getObjectVolatile(vc2Var, j);
                if (qc2Var.f12230 >= m6881.f12230) {
                    vc2Var = this;
                    break loop0;
                }
                if (!m6881.m8469()) {
                    break;
                }
                do {
                    unsafe = sa2.f13416;
                    vc2Var = this;
                    if (unsafe.compareAndSwapObject(vc2Var, f15163, qc2Var, m6881)) {
                        if (qc2Var.m8470()) {
                            qc2Var.m4920();
                        }
                    }
                } while (unsafe.getObjectVolatile(vc2Var, j) == qc2Var);
                if (m6881.m8470()) {
                    m6881.m4920();
                }
            }
            vc2Var = this;
        }
        yc2 yc2Var2 = (yc2) lt2.m6881(m9557);
        AtomicReferenceArray atomicReferenceArray = yc2Var2.f16698;
        int i2 = (int) (andIncrement % xc2.f16199);
        while (!atomicReferenceArray.compareAndSet(i2, null, s93Var)) {
            if (atomicReferenceArray.get(i2) != null) {
                ne0 ne0Var = xc2.f16201;
                ne0 ne0Var2 = xc2.f16203;
                while (!atomicReferenceArray.compareAndSet(i2, ne0Var, ne0Var2)) {
                    if (atomicReferenceArray.get(i2) != ne0Var) {
                        return false;
                    }
                }
                ((on) s93Var).mo3808(zw2.f17509, vc2Var.f15165);
                return true;
            }
        }
        s93Var.mo3809(yc2Var2, i2);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
    
        if (r14.m8470() == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0063, code lost:
    
        r14.m4920();
     */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m9662() {
        Object m9557;
        vc2 vc2Var;
        f15161.getClass();
        Unsafe unsafe = sa2.f13416;
        long j = f15162;
        yc2 yc2Var = (yc2) unsafe.getObjectVolatile(this, j);
        long andIncrement = f15160.getAndIncrement(this);
        long j2 = andIncrement / xc2.f16199;
        uc2 uc2Var = uc2.f14581;
        loop0: while (true) {
            m9557 = uv2.m9557(yc2Var, j2, uc2Var);
            if (lt2.m6886(m9557)) {
                break;
            }
            qc2 m6881 = lt2.m6881(m9557);
            while (true) {
                qc2 qc2Var = (qc2) sa2.f13416.getObjectVolatile(this, j);
                if (qc2Var.f12230 >= m6881.f12230) {
                    break loop0;
                }
                if (!m6881.m8469()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = sa2.f13416;
                    vc2Var = this;
                    if (!unsafe2.compareAndSwapObject(vc2Var, f15162, qc2Var, m6881)) {
                        if (unsafe2.getObjectVolatile(vc2Var, j) != qc2Var) {
                            break;
                        }
                        this = vc2Var;
                    } else if (qc2Var.m8470()) {
                        qc2Var.m4920();
                    }
                }
                this = vc2Var;
            }
        }
        vc2Var = this;
        yc2 yc2Var2 = (yc2) lt2.m6881(m9557);
        AtomicReferenceArray atomicReferenceArray = yc2Var2.f16698;
        yc2Var2.m4922();
        boolean z = false;
        if (yc2Var2.f12230 > j2) {
            return false;
        }
        int i2 = (int) (andIncrement % xc2.f16199);
        Object andSet = atomicReferenceArray.getAndSet(i2, xc2.f16201);
        if (andSet == null) {
            int i3 = xc2.f16202;
            for (int i4 = 0; i4 < i3; i4++) {
                if (atomicReferenceArray.get(i2) != xc2.f16203) {
                }
            }
            ne0 ne0Var = xc2.f16201;
            ne0 ne0Var2 = xc2.f16200;
            while (true) {
                if (atomicReferenceArray.compareAndSet(i2, ne0Var, ne0Var2)) {
                    z = true;
                    break;
                }
                if (atomicReferenceArray.get(i2) != ne0Var) {
                    break;
                }
            }
            return !z;
        }
        if (andSet == xc2.f16198) {
            return false;
        }
        if (!(andSet instanceof on)) {
            l50.m6675(andSet, "unexpected: ");
            return false;
        }
        on onVar = (on) andSet;
        ne0 mo3810 = onVar.mo3810(zw2.f17509, vc2Var.f15165);
        if (mo3810 == null) {
            return false;
        }
        onVar.mo3807(mo3810);
        return true;
    }
}
