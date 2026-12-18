package i;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p70 extends r70 implements vx, bx {

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11550 = AtomicReferenceFieldUpdater.newUpdater(p70.class, Object.class, "_reusableCancellableContinuation$volatile");

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final /* synthetic */ long f11551 = sa2.f13416.objectFieldOffset(p70.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final cx f11552;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Object f11553;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final Object f11554;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final nx f11555;

    public p70(nx nxVar, cx cxVar) {
        super(-1);
        this.f11555 = nxVar;
        this.f11552 = cxVar;
        this.f11553 = ji.f7832;
        this.f11554 = qe3.m8539(cxVar.getContext());
    }

    @Override // i.vx
    public final vx getCallerFrame() {
        return this.f11552;
    }

    @Override // i.bx
    public final kx getContext() {
        return this.f11552.getContext();
    }

    @Override // i.bx
    public final void resumeWith(Object obj) {
        Throwable m3675 = b62.m3675(obj);
        Object atVar = m3675 == null ? obj : new at(false, m3675);
        cx cxVar = this.f11552;
        kx context = cxVar.getContext();
        nx nxVar = this.f11555;
        if (ji.m6283(nxVar, context)) {
            this.f11553 = atVar;
            this.f12778 = 0;
            ji.m6286(nxVar, cxVar.getContext(), this);
            return;
        }
        ah0 m8840 = rm2.m8840();
        if (m8840.f2723 >= 4294967296L) {
            this.f11553 = atVar;
            this.f12778 = 0;
            m8840.m3480(this);
            return;
        }
        m8840.m3476(true);
        try {
            kx context2 = cxVar.getContext();
            Object m8543 = qe3.m8543(context2, this.f11554);
            try {
                cxVar.resumeWith(obj);
                do {
                } while (m8840.m3478());
            } finally {
                qe3.m8522(context2, m8543);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f11555 + ", " + e10.m5054(this.f11552) + ']';
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final qn m8123() {
        f11550.getClass();
        Object objectVolatile = sa2.f13416.getObjectVolatile(this, f11551);
        if (objectVolatile instanceof qn) {
            return (qn) objectVolatile;
        }
        return null;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean m8124() {
        f11550.getClass();
        return sa2.f13416.getObjectVolatile(this, f11551) != null;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m8125() {
        do {
            f11550.getClass();
        } while (sa2.f13416.getObjectVolatile(this, f11551) == ji.f7833);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final qn m8126() {
        p70 p70Var;
        ne0 ne0Var = ji.f7833;
        while (true) {
            f11550.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f11551;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(this, j, ne0Var);
                return null;
            }
            if (objectVolatile instanceof qn) {
                while (true) {
                    Unsafe unsafe2 = sa2.f13416;
                    p70 p70Var2 = this;
                    boolean compareAndSwapObject = unsafe2.compareAndSwapObject(p70Var2, f11551, objectVolatile, ne0Var);
                    p70Var = p70Var2;
                    if (compareAndSwapObject) {
                        return (qn) objectVolatile;
                    }
                    if (unsafe2.getObjectVolatile(p70Var, j) == objectVolatile) {
                        this = p70Var;
                    }
                }
            } else {
                p70Var = this;
                if (objectVolatile != ne0Var && !(objectVolatile instanceof Throwable)) {
                    l50.m6675(objectVolatile, "Inconsistent state ");
                    return null;
                }
            }
            this = p70Var;
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Throwable m8127(qn qnVar) {
        Unsafe unsafe;
        p70 p70Var;
        qn qnVar2;
        while (true) {
            f11550.getClass();
            Unsafe unsafe2 = sa2.f13416;
            long j = f11551;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            ne0 ne0Var = ji.f7833;
            if (objectVolatile != ne0Var) {
                p70 p70Var2 = this;
                if (!(objectVolatile instanceof Throwable)) {
                    l50.m6675(objectVolatile, "Inconsistent state ");
                    return null;
                }
                do {
                    unsafe = sa2.f13416;
                    if (unsafe.compareAndSwapObject(p70Var2, f11551, objectVolatile, (Object) null)) {
                        return (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(p70Var2, j) == objectVolatile);
                jk.m6316("Failed requirement.");
                return null;
            }
            while (true) {
                Unsafe unsafe3 = sa2.f13416;
                p70Var = this;
                qnVar2 = qnVar;
                if (unsafe3.compareAndSwapObject(p70Var, f11551, ne0Var, qnVar2)) {
                    return null;
                }
                if (unsafe3.getObjectVolatile(p70Var, j) != ne0Var) {
                    break;
                }
                this = p70Var;
                qnVar = qnVar2;
            }
            this = p70Var;
            qnVar = qnVar2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        return true;
     */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m8128(Throwable th) {
        p70 p70Var;
        Throwable th2;
        Unsafe unsafe;
        loop0: while (true) {
            f11550.getClass();
            Unsafe unsafe2 = sa2.f13416;
            long j = f11551;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            ne0 ne0Var = ji.f7833;
            if (y21.m9980(objectVolatile, ne0Var)) {
                while (true) {
                    Unsafe unsafe3 = sa2.f13416;
                    p70 p70Var2 = this;
                    th2 = th;
                    p70Var = p70Var2;
                    if (unsafe3.compareAndSwapObject(p70Var2, f11551, ne0Var, th2)) {
                        break loop0;
                    }
                    if (unsafe3.getObjectVolatile(p70Var, j) == ne0Var) {
                        this = p70Var;
                        th = th2;
                    }
                }
                this = p70Var;
                th = th2;
            } else {
                p70Var = this;
                th2 = th;
                if (objectVolatile instanceof Throwable) {
                    break;
                }
                do {
                    unsafe = sa2.f13416;
                    if (unsafe.compareAndSwapObject(p70Var, f11551, objectVolatile, (Object) null)) {
                        return false;
                    }
                } while (unsafe.getObjectVolatile(p70Var, j) == objectVolatile);
                this = p70Var;
                th = th2;
            }
        }
    }

    @Override // i.r70
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final bx mo8129() {
        return this;
    }

    @Override // i.r70
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final Object mo8130() {
        Object obj = this.f11553;
        this.f11553 = ji.f7832;
        return obj;
    }
}
