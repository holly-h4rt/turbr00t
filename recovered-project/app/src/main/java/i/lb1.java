package i;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class lb1 {
    private volatile /* synthetic */ Object _cur$volatile = new nb1(8, false);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8905 = AtomicReferenceFieldUpdater.newUpdater(lb1.class, Object.class, "_cur$volatile");

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final /* synthetic */ long f8904 = sa2.f13416.objectFieldOffset(lb1.class.getDeclaredField("_cur$volatile"));

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Object m6736() {
        lb1 lb1Var;
        while (true) {
            f8905.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f8904;
            nb1 nb1Var = (nb1) unsafe.getObjectVolatile(this, j);
            Object m7521 = nb1Var.m7521();
            if (m7521 != nb1.f10179) {
                return m7521;
            }
            nb1 m7522 = nb1Var.m7522();
            while (true) {
                Unsafe unsafe2 = sa2.f13416;
                lb1Var = this;
                if (!unsafe2.compareAndSwapObject(lb1Var, f8904, nb1Var, m7522) && unsafe2.getObjectVolatile(lb1Var, j) == nb1Var) {
                    this = lb1Var;
                }
            }
            this = lb1Var;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m6737() {
        lb1 lb1Var;
        while (true) {
            f8905.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f8904;
            nb1 nb1Var = (nb1) unsafe.getObjectVolatile(this, j);
            if (nb1Var.m7525()) {
                return;
            }
            nb1 m7522 = nb1Var.m7522();
            while (true) {
                Unsafe unsafe2 = sa2.f13416;
                lb1Var = this;
                if (!unsafe2.compareAndSwapObject(lb1Var, f8904, nb1Var, m7522) && unsafe2.getObjectVolatile(lb1Var, j) == nb1Var) {
                    this = lb1Var;
                }
            }
            this = lb1Var;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m6738(Runnable runnable) {
        lb1 lb1Var;
        while (true) {
            f8905.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f8904;
            nb1 nb1Var = (nb1) unsafe.getObjectVolatile(this, j);
            int m7524 = nb1Var.m7524(runnable);
            if (m7524 == 0) {
                return true;
            }
            if (m7524 == 1) {
                nb1 m7522 = nb1Var.m7522();
                while (true) {
                    Unsafe unsafe2 = sa2.f13416;
                    lb1Var = this;
                    if (!unsafe2.compareAndSwapObject(lb1Var, f8904, nb1Var, m7522) && unsafe2.getObjectVolatile(lb1Var, j) == nb1Var) {
                        this = lb1Var;
                    }
                }
            } else {
                if (m7524 == 2) {
                    return false;
                }
                lb1Var = this;
            }
            this = lb1Var;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m6739() {
        f8905.getClass();
        nb1 nb1Var = (nb1) sa2.f13416.getObjectVolatile(this, f8904);
        nb1Var.getClass();
        long j = nb1.f10178.get(nb1Var);
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }
}
