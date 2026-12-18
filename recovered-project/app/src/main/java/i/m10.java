package i;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m10 extends fh0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static final m10 f9322;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final long f9323;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.m10, i.ah0, i.nx] */
    static {
        Long l;
        ?? nxVar = new nx();
        f9322 = nxVar;
        nxVar.m3476(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        f9323 = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
    
        i.m10._thread = null;
        m7150();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0064, code lost:
    
        if (m5378() != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        rm2.f12969.set(this);
        try {
            synchronized (this) {
                int i2 = debugStatus;
                if (i2 != 2 && i2 != 3) {
                    debugStatus = 1;
                    notifyAll();
                    long j = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long mo3477 = mo3477();
                        if (mo3477 == Long.MAX_VALUE) {
                            long nanoTime = System.nanoTime();
                            if (j == Long.MAX_VALUE) {
                                j = f9323 + nanoTime;
                            }
                            long j2 = j - nanoTime;
                            if (j2 <= 0) {
                                _thread = null;
                                m7150();
                                if (m5378()) {
                                    return;
                                }
                            } else if (mo3477 > j2) {
                                mo3477 = j2;
                            }
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        if (mo3477 > 0) {
                            int i3 = debugStatus;
                            if (i3 == 2 || i3 == 3) {
                                break;
                            } else {
                                LockSupport.parkNanos(this, mo3477);
                            }
                        }
                    }
                }
            }
        } finally {
            _thread = null;
            m7150();
            if (!m5378()) {
                mo5377();
            }
        }
    }

    @Override // i.fh0, i.ah0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // i.nx
    public final String toString() {
        return "DefaultExecutor";
    }

    @Override // i.fh0, i.r20
    /* renamed from: ۦۗۢ */
    public final x70 mo5375(long j, fn2 fn2Var, kx kxVar) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 >= 4611686018427387903L) {
            return aq1.f2815;
        }
        long nanoTime = System.nanoTime();
        ch0 ch0Var = new ch0(j2 + nanoTime, fn2Var);
        m5384(nanoTime, ch0Var);
        return ch0Var;
    }

    @Override // i.fh0
    /* renamed from: ۦۙۗ */
    public final Thread mo5377() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "i.m10");
                    _thread = thread;
                    thread.setContextClassLoader(f9322.getClass().getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // i.fh0
    /* renamed from: ۦۙ۠ */
    public final void mo5382(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.mo5382(runnable);
    }

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public final synchronized void m7150() {
        int i2 = debugStatus;
        if (i2 == 2 || i2 == 3) {
            debugStatus = 3;
            m5387();
            notifyAll();
        }
    }

    @Override // i.fh0
    /* renamed from: ۦۚ۬ */
    public final void mo5389(long j, dh0 dh0Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }
}
