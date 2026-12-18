package i;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class du {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final /* synthetic */ long f4610;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4611;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4612 = AtomicReferenceFieldUpdater.newUpdater(du.class, Object.class, "_next$volatile");

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final /* synthetic */ long f4613;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = sa2.f13416;
        f4613 = unsafe.objectFieldOffset(du.class.getDeclaredField("_next$volatile"));
        f4611 = AtomicReferenceFieldUpdater.newUpdater(du.class, Object.class, "_prev$volatile");
        f4610 = unsafe.objectFieldOffset(du.class.getDeclaredField("_prev$volatile"));
    }

    public du(qc2 qc2Var) {
        this._prev$volatile = qc2Var;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final du m4915() {
        f4611.getClass();
        return (du) sa2.f13416.getObjectVolatile(this, f4610);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public abstract boolean mo4916();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Object m4917() {
        f4612.getClass();
        return sa2.f13416.getObjectVolatile(this, f4613);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean m4918(qc2 qc2Var) {
        while (true) {
            f4612.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f4613;
            du duVar = this;
            qc2 qc2Var2 = qc2Var;
            if (unsafe.compareAndSwapObject(duVar, j, (Object) null, qc2Var2)) {
                return true;
            }
            if (unsafe.getObjectVolatile(duVar, j) != null) {
                return false;
            }
            this = duVar;
            qc2Var = qc2Var2;
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean m4919() {
        ne0 ne0Var = uv2.f14904;
        while (true) {
            f4612.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f4613;
            du duVar = this;
            if (unsafe.compareAndSwapObject(duVar, j, (Object) null, ne0Var)) {
                return true;
            }
            if (unsafe.getObjectVolatile(duVar, j) != null) {
                return false;
            }
            this = duVar;
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m4920() {
        du duVar;
        Unsafe unsafe;
        if (m4923() == null) {
            return;
        }
        while (true) {
            du m4921 = m4921();
            du m4923 = m4923();
            m4923.getClass();
            do {
                duVar = m4923;
                if (!duVar.mo4916()) {
                    break;
                } else {
                    m4923 = duVar.m4923();
                }
            } while (m4923 != null);
            while (true) {
                f4611.getClass();
                Unsafe unsafe2 = sa2.f13416;
                long j = f4610;
                Object objectVolatile = unsafe2.getObjectVolatile(duVar, j);
                du duVar2 = ((du) objectVolatile) == null ? null : m4921;
                do {
                    unsafe = sa2.f13416;
                    if (unsafe.compareAndSwapObject(duVar, f4610, objectVolatile, duVar2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(duVar, j) == objectVolatile);
            }
            if (m4921 != null) {
                f4612.getClass();
                unsafe.putObjectVolatile(m4921, f4613, duVar);
            }
            if (!duVar.mo4916() || duVar.m4923() == null) {
                if (m4921 == null || !m4921.mo4916()) {
                    return;
                }
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final du m4921() {
        du m4915 = m4915();
        while (m4915 != null && m4915.mo4916()) {
            f4611.getClass();
            m4915 = (du) sa2.f13416.getObjectVolatile(m4915, f4610);
        }
        return m4915;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m4922() {
        f4611.getClass();
        sa2.f13416.putObjectVolatile(this, f4610, (Object) null);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final du m4923() {
        Object m4917 = m4917();
        if (m4917 == uv2.f14904) {
            return null;
        }
        return (du) m4917;
    }
}
