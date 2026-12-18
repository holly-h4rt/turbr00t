package i;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qx extends Thread {

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f12562 = AtomicIntegerFieldUpdater.newUpdater(qx.class, "workerCtl$volatile");
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public long f12563;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f12564;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f12565;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final gd3 f12566;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final z32 f12567;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public long f12568;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public rx f12569;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ sx f12570;

    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, i.z32] */
    public qx(sx sxVar, int i2) {
        this.f12570 = sxVar;
        setDaemon(true);
        setContextClassLoader(sx.class.getClassLoader());
        this.f12566 = new gd3();
        this.f12567 = new Object();
        this.f12569 = rx.f13126;
        this.nextParkedWorker = sx.f13647;
        int nanoTime = (int) System.nanoTime();
        this.f12564 = nanoTime == 0 ? 42 : nanoTime;
        m8719(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        long j2;
        long j3;
        int i2;
        loop0: while (true) {
            boolean z = false;
            while (sx.f13648.get(this.f12570) != 1) {
                rx rxVar = this.f12569;
                rx rxVar2 = rx.f13122;
                if (rxVar == rxVar2) {
                    break loop0;
                }
                bm2 m8725 = m8725(this.f12565);
                if (m8725 != null) {
                    this.f12563 = 0L;
                    sx sxVar = this.f12570;
                    this.f12568 = 0L;
                    if (this.f12569 == rx.f13127) {
                        this.f12569 = rx.f13125;
                    }
                    if (m8725.f3332) {
                        if (m8723(rx.f13125) && !sxVar.m9203() && !sxVar.m9199(sx.f13650.get(sxVar))) {
                            sxVar.m9203();
                        }
                        try {
                            m8725.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        sx.f13650.addAndGet(sxVar, -2097152L);
                        if (this.f12569 != rxVar2) {
                            this.f12569 = rx.f13126;
                        }
                    } else {
                        try {
                            m8725.run();
                        } catch (Throwable th2) {
                            Thread currentThread2 = Thread.currentThread();
                            currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th2);
                        }
                    }
                } else {
                    this.f12565 = false;
                    if (this.f12563 == 0) {
                        Object obj = this.nextParkedWorker;
                        ne0 ne0Var = sx.f13647;
                        if (obj != ne0Var) {
                            f12562.set(this, -1);
                            while (this.nextParkedWorker != sx.f13647) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f12562;
                                if (atomicIntegerFieldUpdater.get(this) == -1) {
                                    sx sxVar2 = this.f12570;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = sx.f13648;
                                    if (atomicIntegerFieldUpdater2.get(sxVar2) != 1) {
                                        rx rxVar3 = this.f12569;
                                        rx rxVar4 = rx.f13122;
                                        if (rxVar3 != rxVar4) {
                                            m8723(rx.f13127);
                                            Thread.interrupted();
                                            if (this.f12568 == 0) {
                                                j = 2097151;
                                                this.f12568 = System.nanoTime() + this.f12570.f13657;
                                            } else {
                                                j = 2097151;
                                            }
                                            LockSupport.parkNanos(this.f12570.f13657);
                                            if (System.nanoTime() - this.f12568 >= 0) {
                                                this.f12568 = 0L;
                                                sx sxVar3 = this.f12570;
                                                synchronized (sxVar3.f13653) {
                                                    if (atomicIntegerFieldUpdater2.get(sxVar3) != 1) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = sx.f13650;
                                                        if (((int) (atomicLongFieldUpdater.get(sxVar3) & j)) > sxVar3.f13654 && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                            int i3 = this.indexInArray;
                                                            m8719(0);
                                                            sxVar3.m9200(this, i3, 0);
                                                            int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(sxVar3) & j);
                                                            if (andDecrement != i3) {
                                                                Object m7164 = sxVar3.f13653.m7164(andDecrement);
                                                                m7164.getClass();
                                                                qx qxVar = (qx) m7164;
                                                                sxVar3.f13653.m7166(i3, qxVar);
                                                                qxVar.m8719(i3);
                                                                sxVar3.m9200(qxVar, andDecrement, i3);
                                                            }
                                                            sxVar3.f13653.m7166(andDecrement, null);
                                                            this.f12569 = rxVar4;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            sx sxVar4 = this.f12570;
                            if (this.nextParkedWorker == ne0Var) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = sx.f13649;
                                do {
                                    j2 = atomicLongFieldUpdater2.get(sxVar4);
                                    j3 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j2) & (-2097152);
                                    i2 = this.indexInArray;
                                    this.nextParkedWorker = sxVar4.f13653.m7164((int) (j2 & 2097151));
                                } while (!sx.f13649.compareAndSet(sxVar4, j2, j3 | i2));
                            }
                        }
                    } else if (z) {
                        m8723(rx.f13127);
                        Thread.interrupted();
                        LockSupport.parkNanos(this.f12563);
                        this.f12563 = 0L;
                    } else {
                        z = true;
                    }
                }
            }
            break loop0;
        }
        m8723(rx.f13122);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final bm2 m8718() {
        Object m6736;
        int m8720 = m8720(2);
        sx sxVar = this.f12570;
        tr0 tr0Var = sxVar.f13652;
        tr0 tr0Var2 = sxVar.f13651;
        if (m8720 == 0) {
            bm2 bm2Var = (bm2) tr0Var2.m6736();
            if (bm2Var != null) {
                return bm2Var;
            }
            m6736 = tr0Var.m6736();
        } else {
            bm2 bm2Var2 = (bm2) tr0Var.m6736();
            if (bm2Var2 != null) {
                return bm2Var2;
            }
            m6736 = tr0Var2.m6736();
        }
        return (bm2) m6736;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m8719(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12570.f13656);
        sb.append("-worker-");
        sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
        setName(sb.toString());
        this.indexInArray = i2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m8720(int i2) {
        int i3 = this.f12564;
        int i4 = i3 ^ (i3 << 13);
        int i5 = i4 ^ (i4 >> 17);
        int i6 = i5 ^ (i5 << 5);
        this.f12564 = i6;
        int i7 = i2 - 1;
        return (i7 & i2) == 0 ? i7 & i6 : (i6 & Integer.MAX_VALUE) % i2;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final bm2 m8721(int i2) {
        bm2 bm2Var;
        long m5533;
        AtomicLongFieldUpdater atomicLongFieldUpdater = sx.f13650;
        sx sxVar = this.f12570;
        int i3 = (int) (atomicLongFieldUpdater.get(sxVar) & 2097151);
        if (i3 < 2) {
            return null;
        }
        int m8720 = m8720(i3);
        long j = Long.MAX_VALUE;
        for (int i4 = 0; i4 < i3; i4++) {
            m8720++;
            if (m8720 > i3) {
                m8720 = 1;
            }
            qx qxVar = (qx) sxVar.f13653.m7164(m8720);
            if (qxVar != null && qxVar != this) {
                gd3 gd3Var = qxVar.f12566;
                if (i2 == 3) {
                    bm2Var = gd3Var.m5531();
                } else {
                    gd3Var.getClass();
                    int i5 = gd3.f6112.get(gd3Var);
                    int i6 = gd3.f6114.get(gd3Var);
                    boolean z = i2 == 1;
                    while (i5 != i6 && (!z || gd3.f6110.get(gd3Var) != 0)) {
                        int i7 = i5 + 1;
                        bm2Var = gd3Var.m5535(i5, z);
                        if (bm2Var != null) {
                            break;
                        }
                        i5 = i7;
                    }
                    bm2Var = null;
                }
                z32 z32Var = this.f12567;
                if (bm2Var != null) {
                    z32Var.f17119 = bm2Var;
                    m5533 = -1;
                } else {
                    m5533 = gd3Var.m5533(i2, z32Var);
                }
                if (m5533 == -1) {
                    bm2 bm2Var2 = (bm2) z32Var.f17119;
                    z32Var.f17119 = null;
                    return bm2Var2;
                }
                if (m5533 > 0) {
                    j = Math.min(j, m5533);
                }
            }
        }
        if (j == Long.MAX_VALUE) {
            j = 0;
        }
        this.f12563 = j;
        return null;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m8722(Object obj) {
        this.nextParkedWorker = obj;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean m8723(rx rxVar) {
        rx rxVar2 = this.f12569;
        boolean z = rxVar2 == rx.f13124;
        if (z) {
            sx.f13650.addAndGet(this.f12570, 4398046511104L);
        }
        if (rxVar2 != rxVar) {
            this.f12569 = rxVar;
        }
        return z;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m8724() {
        return this.indexInArray;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final bm2 m8725(boolean z) {
        bm2 m8718;
        bm2 m87182;
        long j;
        rx rxVar = this.f12569;
        sx sxVar = this.f12570;
        gd3 gd3Var = this.f12566;
        rx rxVar2 = rx.f13124;
        if (rxVar != rxVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = sx.f13650;
            do {
                j = atomicLongFieldUpdater.get(sxVar);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    bm2 m5534 = gd3Var.m5534();
                    if (m5534 != null) {
                        return m5534;
                    }
                    bm2 bm2Var = (bm2) sxVar.f13652.m6736();
                    return bm2Var == null ? m8721(1) : bm2Var;
                }
            } while (!sx.f13650.compareAndSet(sxVar, j, j - 4398046511104L));
            this.f12569 = rxVar2;
        }
        if (z) {
            boolean z2 = m8720(sxVar.f13654 << 1) == 0;
            if (z2 && (m87182 = m8718()) != null) {
                return m87182;
            }
            bm2 m5530 = gd3Var.m5530();
            if (m5530 != null) {
                return m5530;
            }
            if (!z2 && (m8718 = m8718()) != null) {
                return m8718;
            }
        } else {
            bm2 m87183 = m8718();
            if (m87183 != null) {
                return m87183;
            }
        }
        return m8721(3);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object m8726() {
        return this.nextParkedWorker;
    }
}
