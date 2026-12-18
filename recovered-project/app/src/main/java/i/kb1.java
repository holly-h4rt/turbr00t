package i;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class kb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final /* synthetic */ long f8323;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ long f8324;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8325 = AtomicReferenceFieldUpdater.newUpdater(kb1.class, Object.class, "_next$volatile");

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8326;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ long f8327;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8328;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = sa2.f13416;
        f8327 = unsafe.objectFieldOffset(kb1.class.getDeclaredField("_next$volatile"));
        f8326 = AtomicReferenceFieldUpdater.newUpdater(kb1.class, Object.class, "_prev$volatile");
        f8323 = unsafe.objectFieldOffset(kb1.class.getDeclaredField("_prev$volatile"));
        f8328 = AtomicReferenceFieldUpdater.newUpdater(kb1.class, Object.class, "_removedRef$volatile");
        f8324 = unsafe.objectFieldOffset(kb1.class.getDeclaredField("_removedRef$volatile"));
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static kb1 m6500(kb1 kb1Var) {
        while (kb1Var.mo6501()) {
            f8326.getClass();
            kb1Var = (kb1) sa2.f13416.getObjectVolatile(kb1Var, f8323);
        }
        return kb1Var;
    }

    public String toString() {
        return new gz1(this, e10.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + e10.m5020(this);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean mo6501() {
        return m6510() instanceof p42;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final kb1 m6502() {
        kb1 kb1Var;
        while (true) {
            Object m6510 = this.m6510();
            if (m6510 instanceof p42) {
                return ((p42) m6510).f11497;
            }
            if (m6510 == this) {
                return (kb1) m6510;
            }
            m6510.getClass();
            kb1 kb1Var2 = (kb1) m6510;
            p42 m6505 = kb1Var2.m6505();
            while (true) {
                f8325.getClass();
                Unsafe unsafe = sa2.f13416;
                long j = f8327;
                kb1Var = this;
                if (unsafe.compareAndSwapObject(kb1Var, j, m6510, m6505)) {
                    kb1Var2.m6511();
                    return null;
                }
                if (unsafe.getObjectVolatile(kb1Var, j) != m6510) {
                    break;
                }
                this = kb1Var;
            }
            this = kb1Var;
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final kb1 m6503() {
        Object m6510 = m6510();
        p42 p42Var = m6510 instanceof p42 ? (p42) m6510 : null;
        if (p42Var != null) {
            return p42Var.f11497;
        }
        m6510.getClass();
        return (kb1) m6510;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final kb1 m6504() {
        kb1 m6511 = m6511();
        if (m6511 != null) {
            return m6511;
        }
        f8326.getClass();
        return m6500((kb1) sa2.f13416.getObjectVolatile(this, f8323));
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final p42 m6505() {
        f8328.getClass();
        Unsafe unsafe = sa2.f13416;
        long j = f8324;
        p42 p42Var = (p42) unsafe.getObjectVolatile(this, j);
        if (p42Var != null) {
            return p42Var;
        }
        p42 p42Var2 = new p42(this);
        unsafe.putObjectVolatile(this, j, p42Var2);
        return p42Var2;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m6506(kb1 kb1Var, kb1 kb1Var2) {
        f8326.getClass();
        Unsafe unsafe = sa2.f13416;
        unsafe.putObjectVolatile(kb1Var, f8323, this);
        f8325.getClass();
        long j = f8327;
        unsafe.putObjectVolatile(kb1Var, j, kb1Var2);
        while (true) {
            Unsafe unsafe2 = sa2.f13416;
            kb1 kb1Var3 = this;
            kb1 kb1Var4 = kb1Var;
            kb1 kb1Var5 = kb1Var2;
            if (unsafe2.compareAndSwapObject(kb1Var3, f8327, kb1Var5, kb1Var4)) {
                kb1Var4.m6509(kb1Var5);
                return true;
            }
            if (unsafe2.getObjectVolatile(kb1Var3, j) != kb1Var5) {
                return false;
            }
            this = kb1Var3;
            kb1Var2 = kb1Var5;
            kb1Var = kb1Var4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        r9 = r4;
        r10 = r8;
     */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6507(yp1 yp1Var) {
        f8326.getClass();
        Unsafe unsafe = sa2.f13416;
        unsafe.putObjectVolatile(yp1Var, f8323, this);
        f8325.getClass();
        long j = f8327;
        unsafe.putObjectVolatile(yp1Var, j, this);
        while (this.m6510() == this) {
            while (true) {
                Unsafe unsafe2 = sa2.f13416;
                kb1 kb1Var = this;
                yp1 yp1Var2 = yp1Var;
                if (unsafe2.compareAndSwapObject(kb1Var, f8327, this, yp1Var2)) {
                    yp1Var2.m6509(kb1Var);
                    return;
                } else {
                    if (unsafe2.getObjectVolatile(kb1Var, j) != kb1Var) {
                        break;
                    }
                    this = kb1Var;
                    yp1Var = yp1Var2;
                }
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m6508(kb1 kb1Var, int i2) {
        while (true) {
            kb1 m6504 = m6504();
            if (m6504 instanceof ea1) {
                if ((((ea1) m6504).f4950 & i2) != 0 || !m6504.m6508(kb1Var, i2)) {
                    return false;
                }
            } else if (m6504.m6506(kb1Var, this)) {
                break;
            }
        }
        return true;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m6509(kb1 kb1Var) {
        kb1 kb1Var2;
        while (true) {
            f8326.getClass();
            if (kb1Var == null) {
                mw.m7332();
                return;
            }
            Unsafe unsafe = sa2.f13416;
            long j = f8323;
            kb1 kb1Var3 = (kb1) unsafe.getObjectVolatile(kb1Var, j);
            if (this.m6510() != kb1Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = sa2.f13416;
                kb1Var2 = this;
                kb1 kb1Var4 = kb1Var;
                if (unsafe2.compareAndSwapObject(kb1Var4, f8323, kb1Var3, kb1Var2)) {
                    if (kb1Var2.mo6501()) {
                        kb1Var4.m6511();
                        return;
                    }
                    return;
                } else {
                    kb1Var = kb1Var4;
                    if (unsafe2.getObjectVolatile(kb1Var4, j) != kb1Var3) {
                        break;
                    } else {
                        this = kb1Var2;
                    }
                }
            }
            this = kb1Var2;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final Object m6510() {
        f8325.getClass();
        return sa2.f13416.getObjectVolatile(this, f8327);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final kb1 m6511() {
        kb1 kb1Var;
        kb1 kb1Var2;
        kb1 kb1Var3;
        Unsafe unsafe;
        loop0: while (true) {
            f8326.getClass();
            Unsafe unsafe2 = sa2.f13416;
            long j = f8323;
            kb1 kb1Var4 = (kb1) unsafe2.getObjectVolatile(this, j);
            kb1 kb1Var5 = null;
            kb1Var = kb1Var4;
            while (true) {
                f8325.getClass();
                if (kb1Var == null) {
                    mw.m7332();
                    return null;
                }
                Unsafe unsafe3 = sa2.f13416;
                long j2 = f8327;
                Object objectVolatile = unsafe3.getObjectVolatile(kb1Var, j2);
                if (objectVolatile != this) {
                    kb1 kb1Var6 = kb1Var4;
                    kb1Var2 = this;
                    if (kb1Var2.mo6501()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof p42)) {
                        objectVolatile.getClass();
                        kb1Var3 = (kb1) objectVolatile;
                    } else if (kb1Var5 != null) {
                        kb1 kb1Var7 = ((p42) objectVolatile).f11497;
                        do {
                            kb1 kb1Var8 = kb1Var;
                            unsafe = sa2.f13416;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(kb1Var5, f8327, kb1Var8, kb1Var7);
                            kb1Var = kb1Var8;
                            if (compareAndSwapObject) {
                                kb1Var = kb1Var5;
                                kb1Var5 = null;
                                this = kb1Var2;
                                kb1Var4 = kb1Var6;
                            }
                        } while (unsafe.getObjectVolatile(kb1Var5, j2) == kb1Var);
                    } else {
                        kb1Var3 = (kb1) unsafe3.getObjectVolatile(kb1Var, j);
                        kb1Var = kb1Var5;
                    }
                    kb1Var5 = kb1Var;
                    kb1Var = kb1Var3;
                    this = kb1Var2;
                    kb1Var4 = kb1Var6;
                } else {
                    if (kb1Var4 == kb1Var) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = sa2.f13416;
                        kb1 kb1Var9 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(kb1Var9, f8323, kb1Var4, kb1Var);
                        kb1 kb1Var10 = kb1Var4;
                        kb1Var2 = kb1Var9;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(kb1Var2, j) == kb1Var10) {
                            this = kb1Var2;
                            kb1Var4 = kb1Var10;
                        }
                    }
                }
            }
            this = kb1Var2;
        }
        return kb1Var;
    }
}
