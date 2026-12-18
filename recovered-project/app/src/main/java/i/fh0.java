package i;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class fh0 extends ah0 implements r20 {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5604 = AtomicReferenceFieldUpdater.newUpdater(fh0.class, Object.class, "_queue$volatile");

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final /* synthetic */ long f5605;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final /* synthetic */ long f5606;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5607;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5608;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = sa2.f13416;
        f5605 = unsafe.objectFieldOffset(fh0.class.getDeclaredField("_queue$volatile"));
        f5607 = AtomicReferenceFieldUpdater.newUpdater(fh0.class, Object.class, "_delayed$volatile");
        f5606 = unsafe.objectFieldOffset(fh0.class.getDeclaredField("_delayed$volatile"));
        f5608 = AtomicIntegerFieldUpdater.newUpdater(fh0.class, "_isCompleted$volatile");
    }

    @Override // i.ah0
    public void shutdown() {
        rm2.f12969.set(null);
        f5608.set(this, 1);
        m5383();
        do {
        } while (mo3477() <= 0);
        m5386();
    }

    @Override // i.r20
    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final void mo5374(long j, qn qnVar) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            bh0 bh0Var = new bh0(this, j2 + nanoTime, qnVar);
            m5384(nanoTime, bh0Var);
            qnVar.m8678(new ln(bh0Var, 2));
        }
    }

    @Override // i.r20
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public x70 mo5375(long j, fn2 fn2Var, kx kxVar) {
        return n10.f9962.mo5375(j, fn2Var, kxVar);
    }

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public final void m5376() {
        dh0 dh0Var;
        f5607.getClass();
        eh0 eh0Var = (eh0) sa2.f13416.getObjectVolatile(this, f5606);
        if (eh0Var == null || tm2.f14195.get(eh0Var) == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (eh0Var) {
                dh0[] dh0VarArr = eh0Var.f14196;
                dh0Var = null;
                dh0 dh0Var2 = dh0VarArr != null ? dh0VarArr[0] : null;
                if (dh0Var2 != null) {
                    if (nanoTime - dh0Var2.f4454 >= 0 ? m5379(dh0Var2) : false) {
                        dh0Var = eh0Var.m9360(0);
                    }
                }
            }
        } while (dh0Var != null);
    }

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public abstract Thread mo5377();

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public final boolean m5378() {
        t9 t9Var = this.f2721;
        if (t9Var != null ? t9Var.isEmpty() : true) {
            f5607.getClass();
            Unsafe unsafe = sa2.f13416;
            eh0 eh0Var = (eh0) unsafe.getObjectVolatile(this, f5606);
            if (eh0Var == null || tm2.f14195.get(eh0Var) == 0) {
                f5604.getClass();
                Object objectVolatile = unsafe.getObjectVolatile(this, f5605);
                if (objectVolatile == null) {
                    return true;
                }
                if (objectVolatile instanceof nb1) {
                    long j = nb1.f10178.get((nb1) objectVolatile);
                    if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                } else if (objectVolatile == e10.f4794) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public final boolean m5379(Runnable runnable) {
        fh0 fh0Var;
        Unsafe unsafe;
        Unsafe unsafe2;
        while (true) {
            f5604.getClass();
            Unsafe unsafe3 = sa2.f13416;
            long j = f5605;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (f5608.get(this) == 1) {
                break;
            }
            if (objectVolatile != null) {
                fh0Var = this;
                if (!(objectVolatile instanceof nb1)) {
                    if (objectVolatile == e10.f4794) {
                        break;
                    }
                    nb1 nb1Var = new nb1(8, true);
                    nb1Var.m7524((Runnable) objectVolatile);
                    nb1Var.m7524(runnable);
                    do {
                        unsafe = sa2.f13416;
                        if (unsafe.compareAndSwapObject(fh0Var, f5605, objectVolatile, nb1Var)) {
                            return true;
                        }
                    } while (unsafe.getObjectVolatile(fh0Var, j) == objectVolatile);
                } else {
                    nb1 nb1Var2 = (nb1) objectVolatile;
                    int m7524 = nb1Var2.m7524(runnable);
                    if (m7524 == 0) {
                        return true;
                    }
                    if (m7524 == 1) {
                        nb1 m7522 = nb1Var2.m7522();
                        do {
                            unsafe2 = sa2.f13416;
                            if (!unsafe2.compareAndSwapObject(fh0Var, f5605, objectVolatile, m7522)) {
                            }
                        } while (unsafe2.getObjectVolatile(fh0Var, j) == objectVolatile);
                    } else if (m7524 == 2) {
                        break;
                    }
                }
            } else {
                while (true) {
                    Unsafe unsafe4 = sa2.f13416;
                    fh0Var = this;
                    if (unsafe4.compareAndSwapObject(fh0Var, f5605, (Object) null, runnable)) {
                        return true;
                    }
                    if (unsafe4.getObjectVolatile(fh0Var, j) == null) {
                        this = fh0Var;
                    }
                }
            }
            this = fh0Var;
        }
        return false;
    }

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public final long m5380() {
        dh0 dh0Var;
        t9 t9Var = this.f2721;
        long j = Long.MAX_VALUE;
        if (((t9Var == null || t9Var.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        f5604.getClass();
        Unsafe unsafe = sa2.f13416;
        Object objectVolatile = unsafe.getObjectVolatile(this, f5605);
        if (objectVolatile != null) {
            if (!(objectVolatile instanceof nb1)) {
                if (objectVolatile != e10.f4794) {
                    return 0L;
                }
                return j;
            }
            long j2 = nb1.f10178.get((nb1) objectVolatile);
            if (((int) (1073741823 & j2)) != ((int) ((j2 & 1152921503533105152L) >> 30))) {
                return 0L;
            }
        }
        f5607.getClass();
        eh0 eh0Var = (eh0) unsafe.getObjectVolatile(this, f5606);
        if (eh0Var != null) {
            synchronized (eh0Var) {
                dh0[] dh0VarArr = eh0Var.f14196;
                dh0Var = dh0VarArr != null ? dh0VarArr[0] : null;
            }
            if (dh0Var != null) {
                j = dh0Var.f4454 - System.nanoTime();
                if (j < 0) {
                    return 0L;
                }
            }
        }
        return j;
    }

    @Override // i.ah0
    /* renamed from: ۦۙۜ */
    public final long mo3477() {
        if (m3478()) {
            return 0L;
        }
        m5376();
        Runnable m5381 = m5381();
        if (m5381 == null) {
            return m5380();
        }
        m5381.run();
        return 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0055, code lost:
    
        return null;
     */
    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Runnable m5381() {
        fh0 fh0Var;
        Unsafe unsafe;
        while (true) {
            f5604.getClass();
            Unsafe unsafe2 = sa2.f13416;
            long j = f5605;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                break;
            }
            if (objectVolatile instanceof nb1) {
                nb1 nb1Var = (nb1) objectVolatile;
                Object m7521 = nb1Var.m7521();
                if (m7521 != nb1.f10179) {
                    return (Runnable) m7521;
                }
                nb1 m7522 = nb1Var.m7522();
                while (true) {
                    Unsafe unsafe3 = sa2.f13416;
                    fh0Var = this;
                    if (!unsafe3.compareAndSwapObject(fh0Var, f5605, objectVolatile, m7522) && unsafe3.getObjectVolatile(fh0Var, j) == objectVolatile) {
                        this = fh0Var;
                    }
                }
            } else {
                fh0Var = this;
                if (objectVolatile == e10.f4794) {
                    break;
                }
                do {
                    unsafe = sa2.f13416;
                    if (unsafe.compareAndSwapObject(fh0Var, f5605, objectVolatile, (Object) null)) {
                        return (Runnable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(fh0Var, j) == objectVolatile);
            }
            this = fh0Var;
        }
    }

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public void mo5382(Runnable runnable) {
        m5376();
        if (!m5379(runnable)) {
            m10.f9322.mo5382(runnable);
            return;
        }
        Thread mo5377 = mo5377();
        if (Thread.currentThread() != mo5377) {
            LockSupport.unpark(mo5377);
        }
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public final void m5383() {
        fh0 fh0Var;
        Unsafe unsafe;
        ne0 ne0Var = e10.f4794;
        while (true) {
            f5604.getClass();
            Unsafe unsafe2 = sa2.f13416;
            long j = f5605;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe3 = sa2.f13416;
                    fh0Var = this;
                    if (unsafe3.compareAndSwapObject(fh0Var, f5605, (Object) null, ne0Var)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(fh0Var, j) == null) {
                        this = fh0Var;
                    }
                }
            } else {
                fh0Var = this;
                if (objectVolatile instanceof nb1) {
                    ((nb1) objectVolatile).m7525();
                    return;
                }
                if (objectVolatile == ne0Var) {
                    return;
                }
                nb1 nb1Var = new nb1(8, true);
                nb1Var.m7524((Runnable) objectVolatile);
                do {
                    unsafe = sa2.f13416;
                    if (unsafe.compareAndSwapObject(fh0Var, f5605, objectVolatile, nb1Var)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(fh0Var, j) == objectVolatile);
            }
            this = fh0Var;
        }
    }

    @Override // i.nx
    /* renamed from: ۦۙ۬ */
    public final void mo4124(kx kxVar, Runnable runnable) {
        mo5382(runnable);
    }

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public final void m5384(long j, dh0 dh0Var) {
        Thread mo5377;
        int m5385 = m5385(j, dh0Var);
        if (m5385 == 0) {
            if (!m5388(dh0Var) || Thread.currentThread() == (mo5377 = mo5377())) {
                return;
            }
            LockSupport.unpark(mo5377);
            return;
        }
        if (m5385 == 1) {
            mo5389(j, dh0Var);
        } else if (m5385 != 2) {
            jk.m6318("unexpected result");
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [i.eh0, java.lang.Object] */
    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public final int m5385(long j, dh0 dh0Var) {
        fh0 fh0Var;
        Unsafe unsafe;
        if (f5608.get(this) == 1) {
            return 1;
        }
        f5607.getClass();
        Unsafe unsafe2 = sa2.f13416;
        long j2 = f5606;
        eh0 eh0Var = (eh0) unsafe2.getObjectVolatile(this, j2);
        if (eh0Var == null) {
            ?? obj = new Object();
            obj.f5045 = j;
            while (true) {
                unsafe = sa2.f13416;
                fh0Var = this;
                if (unsafe.compareAndSwapObject(fh0Var, f5606, (Object) null, (Object) obj) || unsafe.getObjectVolatile(fh0Var, j2) != null) {
                    break;
                }
                this = fh0Var;
            }
            Object objectVolatile = unsafe.getObjectVolatile(fh0Var, j2);
            objectVolatile.getClass();
            eh0Var = (eh0) objectVolatile;
        } else {
            fh0Var = this;
        }
        return dh0Var.m4834(j, eh0Var, fh0Var);
    }

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public final void m5386() {
        dh0 m9360;
        long nanoTime = System.nanoTime();
        while (true) {
            f5607.getClass();
            eh0 eh0Var = (eh0) sa2.f13416.getObjectVolatile(this, f5606);
            if (eh0Var == null) {
                return;
            }
            synchronized (eh0Var) {
                m9360 = tm2.f14195.get(eh0Var) > 0 ? eh0Var.m9360(0) : null;
            }
            if (m9360 == null) {
                return;
            } else {
                mo5389(nanoTime, m9360);
            }
        }
    }

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public final void m5387() {
        f5604.getClass();
        Unsafe unsafe = sa2.f13416;
        unsafe.putObjectVolatile(this, f5605, (Object) null);
        f5607.getClass();
        unsafe.putObjectVolatile(this, f5606, (Object) null);
    }

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public final boolean m5388(dh0 dh0Var) {
        f5607.getClass();
        eh0 eh0Var = (eh0) sa2.f13416.getObjectVolatile(this, f5606);
        if (eh0Var != null) {
            synchronized (eh0Var) {
                dh0[] dh0VarArr = eh0Var.f14196;
                r0 = dh0VarArr != null ? dh0VarArr[0] : null;
            }
        }
        return r0 == dh0Var;
    }

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public void mo5389(long j, dh0 dh0Var) {
        m10.f9322.m5384(j, dh0Var);
    }
}
