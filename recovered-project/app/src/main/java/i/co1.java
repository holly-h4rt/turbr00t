package i;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class co1 extends vc2 implements zn1 {
    private volatile /* synthetic */ Object owner$volatile;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3796 = AtomicReferenceFieldUpdater.newUpdater(co1.class, Object.class, "owner$volatile");

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final /* synthetic */ long f3795 = sa2.f13416.objectFieldOffset(co1.class.getDeclaredField("owner$volatile"));

    public co1() {
        super(1);
        this.owner$volatile = y21.f16519;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(e10.m5020(this));
        sb.append("[isLocked=");
        sb.append(Math.max(vc2.f15159.get(this), 0) == 0);
        sb.append(",owner=");
        f3796.getClass();
        sb.append(sa2.f13416.getObjectVolatile(this, f3795));
        sb.append(']');
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0021, code lost:
    
        r5 = i.co1.f3796;
        r2 = r0.f3342;
        r5.set(r2, null);
        r5 = r0.f3341;
        r5.m8675(r1, r5.f12778, new i.pn(new i.s(r2, r0), 0));
     */
    @Override // i.zn1
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo4019(cx cxVar) {
        boolean m4020 = m4020();
        zw2 zw2Var = zw2.f17509;
        if (m4020) {
            return zw2Var;
        }
        qn m3765 = bd3.m3765(y21.m9996(cxVar));
        try {
            bo1 bo1Var = new bo1(this, m3765);
            while (true) {
                int andDecrement = vc2.f15159.getAndDecrement(this);
                if (andDecrement <= this.f15164) {
                    if (andDecrement > 0) {
                        break;
                    }
                    if (m9661(bo1Var)) {
                        break;
                    }
                }
            }
            Object m8664 = m3765.m8664();
            ux uxVar = ux.f14912;
            if (m8664 != uxVar) {
                m8664 = zw2Var;
            }
            return m8664 == uxVar ? m8664 : zw2Var;
        } catch (Throwable th) {
            m3765.O();
            throw th;
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean m4020() {
        int m4022 = m4022();
        if (m4022 == 0) {
            return true;
        }
        if (m4022 != 1) {
            if (m4022 == 2) {
                throw new IllegalStateException("This mutex is already locked by the specified owner: null");
            }
            jk.m6318("unexpected");
        }
        return false;
    }

    @Override // i.zn1
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo4021(Object obj) {
        co1 co1Var;
        while (Math.max(vc2.f15159.get(this), 0) == 0) {
            f3796.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f3795;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            ne0 ne0Var = y21.f16519;
            if (objectVolatile == ne0Var) {
                co1Var = this;
            } else {
                if (objectVolatile != obj && obj != null) {
                    ao1.m3529(objectVolatile, ", but ", obj, " is expected", "This mutex is locked by ");
                    return;
                }
                while (true) {
                    Unsafe unsafe2 = sa2.f13416;
                    co1Var = this;
                    if (unsafe2.compareAndSwapObject(co1Var, f3795, objectVolatile, ne0Var)) {
                        co1Var.m9660();
                        return;
                    } else if (unsafe2.getObjectVolatile(co1Var, j) == objectVolatile) {
                        this = co1Var;
                    }
                }
            }
            this = co1Var;
        }
        jk.m6318("This mutex is not locked");
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int m4022() {
        int i2;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = vc2.f15159;
            int i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = this.f15164;
            if (i3 > i4) {
                do {
                    i2 = atomicIntegerFieldUpdater.get(this);
                    if (i2 > i4) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, i4));
            } else {
                if (i3 <= 0) {
                    return 1;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i3, i3 - 1)) {
                    f3796.getClass();
                    sa2.f13416.putObjectVolatile(this, f3795, (Object) null);
                    return 0;
                }
            }
        }
    }
}
