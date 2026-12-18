package i;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sx implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final tr0 f13651;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final tr0 f13652;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final m52 f13653;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f13654;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f13655;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final String f13656;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final long f13657;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f13649 = AtomicLongFieldUpdater.newUpdater(sx.class, "parkedWorkersStack$volatile");

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f13650 = AtomicLongFieldUpdater.newUpdater(sx.class, "controlState$volatile");

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13648 = AtomicIntegerFieldUpdater.newUpdater(sx.class, "_isTerminated$volatile");

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final ne0 f13647 = new ne0("NOT_IN_STACK", 6);

    /* JADX WARN: Type inference failed for: r5v3, types: [i.tr0, i.lb1] */
    /* JADX WARN: Type inference failed for: r5v4, types: [i.tr0, i.lb1] */
    public sx(int i2, int i3, long j, String str) {
        this.f13654 = i2;
        this.f13655 = i3;
        this.f13657 = j;
        this.f13656 = str;
        if (i2 < 1) {
            jk.m6317(f30.m5269(i2, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i3 < i2) {
            jk.m6317(vs1.m9735(i3, i2, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i3 > 2097150) {
            jk.m6317(f30.m5269(i3, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.f13651 = new lb1();
        this.f13652 = new lb1();
        this.f13653 = new m52((i2 + 1) << 1);
        this.controlState$volatile = i2 << 42;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static /* synthetic */ void m9198(sx sxVar, Runnable runnable, int i2) {
        sxVar.m9201(runnable, false, (i2 & 4) == 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        if (r0 == null) goto L31;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        int i2;
        bm2 bm2Var;
        if (f13648.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            qx qxVar = null;
            qx qxVar2 = currentThread instanceof qx ? (qx) currentThread : null;
            if (qxVar2 != null && qxVar2.f12570 == this) {
                qxVar = qxVar2;
            }
            synchronized (this.f13653) {
                i2 = (int) (f13650.get(this) & 2097151);
            }
            if (1 <= i2) {
                int i3 = 1;
                while (true) {
                    Object m7164 = this.f13653.m7164(i3);
                    m7164.getClass();
                    qx qxVar3 = (qx) m7164;
                    if (qxVar3 != qxVar) {
                        while (qxVar3.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(qxVar3);
                            qxVar3.join(10000L);
                        }
                        qxVar3.f12566.m5532(this.f13652);
                    }
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.f13652.m6737();
            this.f13651.m6737();
            while (true) {
                if (qxVar != null) {
                    bm2Var = qxVar.m8725(true);
                }
                bm2Var = (bm2) this.f13651.m6736();
                if (bm2Var == null && (bm2Var = (bm2) this.f13652.m6736()) == null) {
                    break;
                }
                try {
                    bm2Var.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (qxVar != null) {
                qxVar.m8723(rx.f13122);
            }
            f13649.set(this, 0L);
            f13650.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m9198(this, runnable, 6);
    }

    public final String toString() {
        StringBuilder sb;
        char c;
        ArrayList arrayList = new ArrayList();
        m52 m52Var = this.f13653;
        int m7165 = m52Var.m7165();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < m7165; i7++) {
            qx qxVar = (qx) m52Var.m7164(i7);
            if (qxVar != null) {
                int m5538 = qxVar.f12566.m5538();
                int ordinal = qxVar.f12569.ordinal();
                if (ordinal == 0) {
                    i2++;
                    sb = new StringBuilder();
                    sb.append(m5538);
                    c = 'c';
                } else if (ordinal == 1) {
                    i3++;
                    sb = new StringBuilder();
                    sb.append(m5538);
                    c = 'b';
                } else if (ordinal == 2) {
                    i4++;
                } else if (ordinal == 3) {
                    i5++;
                    if (m5538 > 0) {
                        sb = new StringBuilder();
                        sb.append(m5538);
                        c = 'd';
                    }
                } else {
                    if (ordinal != 4) {
                        jw0.m6365();
                        return null;
                    }
                    i6++;
                }
                sb.append(c);
                arrayList.add(sb.toString());
            }
        }
        long j = f13650.get(this);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f13656);
        sb2.append('@');
        sb2.append(e10.m5020(this));
        sb2.append("[Pool Size {core = ");
        int i8 = this.f13654;
        sb2.append(i8);
        sb2.append(", max = ");
        sb2.append(this.f13655);
        sb2.append("}, Worker States {CPU = ");
        sb2.append(i2);
        sb2.append(", blocking = ");
        sb2.append(i3);
        sb2.append(", parked = ");
        sb2.append(i4);
        sb2.append(", dormant = ");
        sb2.append(i5);
        sb2.append(", terminated = ");
        sb2.append(i6);
        sb2.append("}, running workers queues = ");
        sb2.append(arrayList);
        sb2.append(", global CPU queue size = ");
        sb2.append(this.f13651.m6739());
        sb2.append(", global blocking queue size = ");
        sb2.append(this.f13652.m6739());
        sb2.append(", Control State {created workers= ");
        sb2.append((int) (2097151 & j));
        sb2.append(", blocking tasks = ");
        sb2.append((int) ((4398044413952L & j) >> 21));
        sb2.append(", CPUs acquired = ");
        sb2.append(i8 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb2.append("}]");
        return sb2.toString();
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean m9199(long j) {
        int i2 = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.f13654;
        if (i2 >= i3) {
            return false;
        }
        int m9202 = m9202();
        if (m9202 == 1 && i3 > 1) {
            m9202();
        }
        return m9202 > 0;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m9200(qx qxVar, int i2, int i3) {
        sx sxVar;
        while (true) {
            long j = f13649.get(this);
            int i4 = (int) (2097151 & j);
            long j2 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j) & (-2097152);
            if (i4 == i2) {
                if (i3 == 0) {
                    Object m8726 = qxVar.m8726();
                    while (true) {
                        if (m8726 == f13647) {
                            i4 = -1;
                            break;
                        }
                        if (m8726 == null) {
                            i4 = 0;
                            break;
                        }
                        qx qxVar2 = (qx) m8726;
                        int m8724 = qxVar2.m8724();
                        if (m8724 != 0) {
                            i4 = m8724;
                            break;
                        }
                        m8726 = qxVar2.m8726();
                    }
                } else {
                    i4 = i3;
                }
            }
            if (i4 >= 0) {
                sxVar = this;
                if (f13649.compareAndSet(sxVar, j, j2 | i4)) {
                    return;
                }
            } else {
                sxVar = this;
            }
            this = sxVar;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m9201(Runnable runnable, boolean z, boolean z2) {
        bm2 cm2Var;
        rx rxVar;
        gm2.f6249.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof bm2) {
            cm2Var = (bm2) runnable;
            cm2Var.f3331 = nanoTime;
            cm2Var.f3332 = z;
        } else {
            cm2Var = new cm2(runnable, nanoTime, z);
        }
        boolean z3 = cm2Var.f3332;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f13650;
        long addAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) : 0L;
        Thread currentThread = Thread.currentThread();
        qx qxVar = null;
        qx qxVar2 = currentThread instanceof qx ? (qx) currentThread : null;
        if (qxVar2 != null && qxVar2.f12570 == this) {
            qxVar = qxVar2;
        }
        if (qxVar != null && (rxVar = qxVar.f12569) != rx.f13122 && (cm2Var.f3332 || rxVar != rx.f13125)) {
            qxVar.f12565 = true;
            cm2Var = qxVar.f12566.m5537(cm2Var, z2);
        }
        if (cm2Var != null) {
            if (!(cm2Var.f3332 ? this.f13652 : this.f13651).m6738(cm2Var)) {
                throw new RejectedExecutionException(vs1.m9757(new StringBuilder(), this.f13656, " was terminated"));
            }
        }
        boolean m9203 = m9203();
        if (z3) {
            if (m9203 || m9199(addAndGet)) {
                return;
            }
        } else if (m9203 || m9199(atomicLongFieldUpdater.get(this))) {
            return;
        }
        m9203();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m9202() {
        synchronized (this.f13653) {
            if (f13648.get(this) == 1) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = f13650;
            long j = atomicLongFieldUpdater.get(this);
            int i2 = (int) (j & 2097151);
            int i3 = i2 - ((int) ((j & 4398044413952L) >> 21));
            if (i3 < 0) {
                i3 = 0;
            }
            if (i3 >= this.f13654 || i2 >= this.f13655) {
                return 0;
            }
            int i4 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
            if (i4 <= 0 || this.f13653.m7164(i4) != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            qx qxVar = new qx(this, i4);
            this.f13653.m7166(i4, qxVar);
            if (i4 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i5 = i3 + 1;
            qxVar.start();
            return i5;
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final boolean m9203() {
        ne0 ne0Var;
        int i2;
        sx sxVar;
        while (true) {
            long j = f13649.get(this);
            qx qxVar = (qx) this.f13653.m7164((int) (2097151 & j));
            if (qxVar == null) {
                qxVar = null;
                sxVar = this;
            } else {
                long j2 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j) & (-2097152);
                Object m8726 = qxVar.m8726();
                while (true) {
                    ne0Var = f13647;
                    if (m8726 == ne0Var) {
                        i2 = -1;
                        break;
                    }
                    if (m8726 == null) {
                        i2 = 0;
                        break;
                    }
                    qx qxVar2 = (qx) m8726;
                    i2 = qxVar2.m8724();
                    if (i2 != 0) {
                        break;
                    }
                    m8726 = qxVar2.m8726();
                    j = j;
                }
                if (i2 >= 0) {
                    sx sxVar2 = this;
                    boolean compareAndSet = f13649.compareAndSet(sxVar2, j, i2 | j2);
                    sxVar = sxVar2;
                    if (compareAndSet) {
                        qxVar.m8722(ne0Var);
                    } else {
                        continue;
                    }
                } else {
                    sxVar = this;
                }
                this = sxVar;
            }
            if (qxVar == null) {
                return false;
            }
            if (qx.f12562.compareAndSet(qxVar, -1, 0)) {
                LockSupport.unpark(qxVar);
                return true;
            }
            this = sxVar;
        }
    }
}
