package i;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class qn extends r70 implements on, vx, s93 {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f12406 = AtomicIntegerFieldUpdater.newUpdater(qn.class, "_decisionAndIndex$volatile");

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f12407 = AtomicReferenceFieldUpdater.newUpdater(qn.class, Object.class, "_state$volatile");

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final /* synthetic */ long f12408;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f12409;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final /* synthetic */ long f12410;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final kx f12411;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final bx f12412;

    static {
        Unsafe unsafe = sa2.f13416;
        f12408 = unsafe.objectFieldOffset(qn.class.getDeclaredField("_state$volatile"));
        f12409 = AtomicReferenceFieldUpdater.newUpdater(qn.class, Object.class, "_parentHandle$volatile");
        f12410 = unsafe.objectFieldOffset(qn.class.getDeclaredField("_parentHandle$volatile"));
    }

    public qn(int i2, bx bxVar) {
        super(i2);
        this.f12412 = bxVar;
        this.f12411 = bxVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = o2.f10514;
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static Object m8661(cq1 cq1Var, Object obj, int i2, pq0 pq0Var) {
        if (obj instanceof at) {
            return obj;
        }
        if (i2 != 1 && i2 != 2) {
            return obj;
        }
        if (pq0Var != null || (cq1Var instanceof ln)) {
            return new ys(obj, cq1Var instanceof ln ? (ln) cq1Var : null, pq0Var, (Throwable) null, 16);
        }
        return obj;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static void m8662(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public final void O() {
        Throwable m8127;
        bx bxVar = this.f12412;
        p70 p70Var = bxVar instanceof p70 ? (p70) bxVar : null;
        if (p70Var == null || (m8127 = p70Var.m8127(this)) == null) {
            return;
        }
        m8670();
        m8666(m8127);
    }

    @Override // i.vx
    public final vx getCallerFrame() {
        bx bxVar = this.f12412;
        if (bxVar instanceof vx) {
            return (vx) bxVar;
        }
        return null;
    }

    @Override // i.bx
    public final kx getContext() {
        return this.f12411;
    }

    @Override // i.bx
    public final void resumeWith(Object obj) {
        Throwable m3675 = b62.m3675(obj);
        if (m3675 != null) {
            obj = new at(false, m3675);
        }
        m8675(obj, this.f12778, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo5309());
        sb.append('(');
        sb.append(e10.m5054(this.f12412));
        sb.append("){");
        Object m8682 = m8682();
        sb.append(m8682 instanceof cq1 ? "Active" : m8682 instanceof un ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(e10.m5020(this));
        return sb.toString();
    }

    /* renamed from: ۥۡ۬ۗ */
    public Throwable mo5308(i51 i51Var) {
        return i51Var.mo3329();
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final x70 m8663() {
        f12409.getClass();
        return (x70) sa2.f13416.getObjectVolatile(this, f12410);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final Object m8664() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        a51 a51Var;
        boolean m8681 = m8681();
        do {
            atomicIntegerFieldUpdater = f12406;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    jk.m6318("Already suspended");
                    return null;
                }
                if (m8681) {
                    O();
                }
                Object m8682 = m8682();
                if (m8682 instanceof at) {
                    throw ((at) m8682).f2842;
                }
                int i4 = this.f12778;
                if ((i4 != 1 && i4 != 2) || (a51Var = (a51) this.f12411.mo5993(p12.f11460)) == null || a51Var.isActive()) {
                    return mo8672(m8682);
                }
                CancellationException mo3329 = a51Var.mo3329();
                mo8673(mo3329);
                throw mo3329;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, (536870911 & i2) + 536870912));
        if (m8663() == null) {
            m8679();
        }
        if (m8681) {
            O();
        }
        return ux.f14912;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m8665(qc2 qc2Var, Throwable th) {
        kx kxVar = this.f12411;
        int i2 = f12406.get(this) & 536870911;
        if (i2 == 536870911) {
            jk.m6318("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            qc2Var.mo6782(i2, kxVar);
        } catch (Throwable th2) {
            bd3.m3758(kxVar, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean m8666(Throwable th) {
        Throwable th2;
        qn qnVar;
        while (true) {
            f12407.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f12408;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof cq1)) {
                return false;
            }
            boolean z = (objectVolatile instanceof ln) || (objectVolatile instanceof qc2);
            if (th == null) {
                th2 = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                th2 = th;
            }
            at atVar = new at(z, th2);
            while (true) {
                Unsafe unsafe2 = sa2.f13416;
                qnVar = this;
                if (unsafe2.compareAndSwapObject(qnVar, f12408, objectVolatile, atVar)) {
                    cq1 cq1Var = (cq1) objectVolatile;
                    if (cq1Var instanceof ln) {
                        qnVar.m8667((ln) objectVolatile, th);
                    } else if (cq1Var instanceof qc2) {
                        qnVar.m8665((qc2) objectVolatile, th);
                    }
                    if (!qnVar.m8681()) {
                        qnVar.m8670();
                    }
                    qnVar.m8669(qnVar.f12778);
                    return true;
                }
                if (unsafe2.getObjectVolatile(qnVar, j) != objectVolatile) {
                    break;
                }
                this = qnVar;
            }
            this = qnVar;
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m8667(ln lnVar, Throwable th) {
        try {
            int i2 = lnVar.f9054;
            Object obj = lnVar.f9053;
            if (i2 == 0) {
                ((ScheduledFuture) obj).cancel(false);
            } else if (i2 != 1) {
                ((x70) obj).mo3544();
            } else {
                ((mq0) obj).invoke(th);
            }
        } catch (Throwable th2) {
            bd3.m3758(this.f12411, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m8668(pq0 pq0Var, Throwable th, Object obj) {
        kx kxVar = this.f12411;
        try {
            pq0Var.invoke(th, obj, kxVar);
        } catch (Throwable th2) {
            bd3.m3758(kxVar, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m8669(int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f12406;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    jk.m6318("Already resumed");
                    return;
                }
                boolean z = i2 == 4;
                bx bxVar = this.f12412;
                if (!z && (bxVar instanceof p70)) {
                    boolean z2 = i2 == 1 || i2 == 2;
                    int i5 = this.f12778;
                    if (z2 == (i5 == 1 || i5 == 2)) {
                        p70 p70Var = (p70) bxVar;
                        nx nxVar = p70Var.f11555;
                        kx context = p70Var.f11552.getContext();
                        if (ji.m6283(nxVar, context)) {
                            ji.m6286(nxVar, context, this);
                            return;
                        }
                        ah0 m8840 = rm2.m8840();
                        if (m8840.f2723 >= 4294967296L) {
                            m8840.m3480(this);
                            return;
                        }
                        m8840.m3476(true);
                        try {
                            y21.m10010(this, bxVar, true);
                            do {
                            } while (m8840.m3478());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                y21.m10010(this, bxVar, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, (536870911 & i3) + 1073741824));
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m8670() {
        x70 m8663 = m8663();
        if (m8663 != null) {
            m8663.mo3544();
            f12409.getClass();
            sa2.f13416.putObjectVolatile(this, f12410, aq1.f2815);
        }
    }

    @Override // i.r70
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Throwable mo8671(Object obj) {
        Throwable mo8671 = super.mo8671(obj);
        if (mo8671 == null) {
            return null;
        }
        return mo8671;
    }

    @Override // i.r70
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final Object mo8672(Object obj) {
        return obj instanceof ys ? ((ys) obj).f16958 : obj;
    }

    @Override // i.r70
    /* renamed from: ۦۖۢ */
    public final bx mo8129() {
        return this.f12412;
    }

    @Override // i.on
    /* renamed from: ۦۖۤ */
    public final void mo3807(Object obj) {
        m8669(this.f12778);
    }

    @Override // i.r70
    /* renamed from: ۦۖۥ */
    public final Object mo8130() {
        return m8682();
    }

    @Override // i.on
    /* renamed from: ۦۖۧ */
    public final void mo3808(Object obj, pq0 pq0Var) {
        m8675(obj, this.f12778, pq0Var);
    }

    @Override // i.s93
    /* renamed from: ۦۖۨ */
    public final void mo3809(qc2 qc2Var, int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f12406;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                jk.m6318("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i2));
        m8678(qc2Var);
    }

    @Override // i.on
    /* renamed from: ۦۖ۫ */
    public final ne0 mo3810(Object obj, pq0 pq0Var) {
        return m8674(obj, pq0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007c, code lost:
    
        i.jk.m6318(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
    
        return;
     */
    @Override // i.r70
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo8673(CancellationException cancellationException) {
        String str;
        CancellationException cancellationException2;
        qn qnVar;
        while (true) {
            f12407.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f12408;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof cq1) {
                str = "Not completed";
                break;
            }
            if (objectVolatile instanceof at) {
                return;
            }
            if (objectVolatile instanceof ys) {
                ys ysVar = (ys) objectVolatile;
                if (ysVar.f16955 != null) {
                    str = "Must be called at most once";
                    break;
                }
                ys m10215 = ys.m10215(ysVar, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = sa2.f13416;
                    qn qnVar2 = this;
                    if (unsafe2.compareAndSwapObject(qnVar2, f12408, objectVolatile, m10215)) {
                        ln lnVar = ysVar.f16957;
                        if (lnVar != null) {
                            qnVar2.m8667(lnVar, cancellationException);
                        }
                        pq0 pq0Var = ysVar.f16959;
                        if (pq0Var != null) {
                            qnVar2.m8668(pq0Var, cancellationException, ysVar.f16958);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(qnVar2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        qnVar = qnVar2;
                        break;
                    }
                    this = qnVar2;
                }
            } else {
                qn qnVar3 = this;
                CancellationException cancellationException3 = cancellationException;
                ys ysVar2 = new ys(objectVolatile, (ln) null, (pq0) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    ys ysVar3 = ysVar2;
                    Unsafe unsafe3 = sa2.f13416;
                    qnVar = qnVar3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(qnVar, f12408, objectVolatile, ysVar3);
                    ysVar2 = ysVar3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(qnVar, j) != objectVolatile) {
                        break;
                    } else {
                        qnVar3 = qnVar;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = qnVar;
        }
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final ne0 m8674(Object obj, pq0 pq0Var) {
        qn qnVar;
        ne0 ne0Var = y21.f16518;
        while (true) {
            f12407.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f12408;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof cq1)) {
                return null;
            }
            Object m8661 = m8661((cq1) objectVolatile, obj, this.f12778, pq0Var);
            while (true) {
                Unsafe unsafe2 = sa2.f13416;
                qnVar = this;
                if (unsafe2.compareAndSwapObject(qnVar, f12408, objectVolatile, m8661)) {
                    if (qnVar.m8681()) {
                        return ne0Var;
                    }
                    qnVar.m8670();
                    return ne0Var;
                }
                if (unsafe2.getObjectVolatile(qnVar, j) != objectVolatile) {
                    break;
                }
                this = qnVar;
            }
            this = qnVar;
        }
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final void m8675(Object obj, int i2, pq0 pq0Var) {
        qn qnVar;
        while (true) {
            f12407.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f12408;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof cq1)) {
                qn qnVar2 = this;
                if (objectVolatile instanceof un) {
                    un unVar = (un) objectVolatile;
                    if (un.f14753.compareAndSet(unVar, 0, 1)) {
                        if (pq0Var != null) {
                            qnVar2.m8668(pq0Var, unVar.f2842, obj);
                            return;
                        }
                        return;
                    }
                }
                l50.m6675(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object m8661 = m8661((cq1) objectVolatile, obj, i2, pq0Var);
            while (true) {
                Unsafe unsafe2 = sa2.f13416;
                qnVar = this;
                if (unsafe2.compareAndSwapObject(qnVar, f12408, objectVolatile, m8661)) {
                    if (!qnVar.m8681()) {
                        qnVar.m8670();
                    }
                    qnVar.m8669(i2);
                    return;
                } else if (unsafe2.getObjectVolatile(qnVar, j) != objectVolatile) {
                    break;
                } else {
                    this = qnVar;
                }
            }
            this = qnVar;
        }
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final void m8676(nx nxVar) {
        bx bxVar = this.f12412;
        p70 p70Var = bxVar instanceof p70 ? (p70) bxVar : null;
        m8675(zw2.f17509, (p70Var != null ? p70Var.f11555 : null) == nxVar ? 4 : this.f12778, null);
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final void m8677(mq0 mq0Var) {
        m8678(new ln(mq0Var, 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c0, code lost:
    
        m8662(r11, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c3, code lost:
    
        throw null;
     */
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8678(cq1 cq1Var) {
        qn qnVar;
        Unsafe unsafe;
        qn qnVar2;
        while (true) {
            f12407.getClass();
            Unsafe unsafe2 = sa2.f13416;
            long j = f12408;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof o2)) {
                qnVar = this;
                if ((objectVolatile instanceof ln) || (objectVolatile instanceof qc2)) {
                    break;
                }
                if (objectVolatile instanceof at) {
                    at atVar = (at) objectVolatile;
                    if (at.f2841.compareAndSet(atVar, 0, 1)) {
                        if (objectVolatile instanceof un) {
                            Throwable th = atVar.f2842;
                            if (cq1Var instanceof ln) {
                                qnVar.m8667((ln) cq1Var, th);
                                return;
                            } else {
                                cq1Var.getClass();
                                qnVar.m8665((qc2) cq1Var, th);
                                return;
                            }
                        }
                        return;
                    }
                } else if (objectVolatile instanceof ys) {
                    ys ysVar = (ys) objectVolatile;
                    if (ysVar.f16957 != null) {
                        break;
                    }
                    if (cq1Var instanceof qc2) {
                        return;
                    }
                    cq1Var.getClass();
                    ln lnVar = (ln) cq1Var;
                    Throwable th2 = ysVar.f16955;
                    if (th2 != null) {
                        qnVar.m8667(lnVar, th2);
                        return;
                    }
                    ys m10215 = ys.m10215(ysVar, lnVar, null, 29);
                    do {
                        unsafe = sa2.f13416;
                        qnVar2 = qnVar;
                        if (unsafe.compareAndSwapObject(qnVar, f12408, objectVolatile, m10215)) {
                            return;
                        } else {
                            qnVar = qnVar2;
                        }
                    } while (unsafe.getObjectVolatile(qnVar2, j) == objectVolatile);
                } else {
                    qn qnVar3 = qnVar;
                    if (cq1Var instanceof qc2) {
                        return;
                    }
                    cq1Var.getClass();
                    ys ysVar2 = new ys(objectVolatile, (ln) cq1Var, (pq0) null, (Throwable) null, 28);
                    while (true) {
                        ys ysVar3 = ysVar2;
                        Unsafe unsafe3 = sa2.f13416;
                        qnVar = qnVar3;
                        boolean compareAndSwapObject = unsafe3.compareAndSwapObject(qnVar, f12408, objectVolatile, ysVar3);
                        ysVar2 = ysVar3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe3.getObjectVolatile(qnVar, j) != objectVolatile) {
                            break;
                        } else {
                            qnVar3 = qnVar;
                        }
                    }
                }
            } else {
                while (true) {
                    Unsafe unsafe4 = sa2.f13416;
                    qnVar = this;
                    if (unsafe4.compareAndSwapObject(qnVar, f12408, objectVolatile, cq1Var)) {
                        return;
                    }
                    if (unsafe4.getObjectVolatile(qnVar, j) == objectVolatile) {
                        this = qnVar;
                    }
                }
            }
            this = qnVar;
        }
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final x70 m8679() {
        a51 a51Var = (a51) this.f12411.mo5993(p12.f11460);
        if (a51Var == null) {
            return null;
        }
        x70 m3755 = bd3.m3755(a51Var, true, new cq(this));
        while (true) {
            f12409.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f12410;
            qn qnVar = this;
            if (unsafe.compareAndSwapObject(qnVar, j, (Object) null, m3755) || unsafe.getObjectVolatile(qnVar, j) != null) {
                break;
            }
            this = qnVar;
        }
        return m3755;
    }

    /* renamed from: ۦۗۥ */
    public String mo5309() {
        return "CancellableContinuation";
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final boolean m8680() {
        f12407.getClass();
        Unsafe unsafe = sa2.f13416;
        long j = f12408;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if ((objectVolatile instanceof ys) && ((ys) objectVolatile).f16956 != null) {
            m8670();
            return false;
        }
        f12406.set(this, 536870911);
        unsafe.putObjectVolatile(this, j, o2.f10514);
        return true;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final boolean m8681() {
        return this.f12778 == 2 && ((p70) this.f12412).m8124();
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Object m8682() {
        f12407.getClass();
        return sa2.f13416.getObjectVolatile(this, f12408);
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void m8683() {
        x70 m8679 = m8679();
        if (m8679 == null || (m8682() instanceof cq1)) {
            return;
        }
        m8679.mo3544();
        f12409.getClass();
        sa2.f13416.putObjectVolatile(this, f12410, aq1.f2815);
    }
}
