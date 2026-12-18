package i;

import java.io.IOException;
import java.io.InterruptedIOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nw0 implements fg2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f10397;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ pw0 f10398;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final long f10399;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f10400;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final zk f10402 = new Object();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final zk f10401 = new Object();

    /* JADX WARN: Type inference failed for: r1v1, types: [i.zk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [i.zk, java.lang.Object] */
    public nw0(pw0 pw0Var, long j, boolean z) {
        this.f10398 = pw0Var;
        this.f10399 = j;
        this.f10400 = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        pw0 pw0Var = this.f10398;
        synchronized (pw0Var) {
            this.f10397 = true;
            zk zkVar = this.f10401;
            j = zkVar.f17356;
            zkVar.skip(j);
            pw0Var.notifyAll();
        }
        if (j > 0) {
            pw0 pw0Var2 = this.f10398;
            String str = ve3.f15212;
            pw0Var2.f11870.m5946(j);
        }
        this.f10398.m8270();
    }

    @Override // i.fg2
    public final dn2 timeout() {
        return this.f10398.f11875;
    }

    @Override // i.fg2
    /* renamed from: ۦۖۙ */
    public final long mo3602(zk zkVar, long j) {
        boolean z;
        Throwable th;
        long j2;
        zkVar.getClass();
        long j3 = 0;
        if (j < 0) {
            jk.m6317(f30.m5270(j, "byteCount < 0: "));
            return 0L;
        }
        while (true) {
            pw0 pw0Var = this.f10398;
            synchronized (pw0Var) {
                pw0Var.f11870.getClass();
                mw0 mw0Var = pw0Var.f11878;
                boolean z2 = true;
                z = false;
                boolean z3 = mw0Var.f9865 || mw0Var.f9862;
                if (z3) {
                    pw0Var.f11875.m7646();
                }
                try {
                    if (pw0Var.m8264() == null || this.f10400) {
                        th = null;
                    } else {
                        th = pw0Var.f11876;
                        if (th == null) {
                            vg0 m8264 = pw0Var.m8264();
                            m8264.getClass();
                            th = new ti2(m8264);
                        }
                    }
                    if (this.f10397) {
                        throw new IOException("stream closed");
                    }
                    zk zkVar2 = this.f10401;
                    long j4 = zkVar2.f17356;
                    if (j4 > j3) {
                        j2 = zkVar2.mo3602(zkVar, Math.min(j, j4));
                        iu2.m6158(pw0Var.f11872, j2, 0L, 2);
                        long m6159 = pw0Var.f11872.m6159();
                        if (th == null && m6159 >= pw0Var.f11870.f6890.m9479() / 2) {
                            pw0Var.f11870.m5952(pw0Var.f11869, m6159);
                            iu2.m6158(pw0Var.f11872, 0L, m6159, 1);
                        }
                    } else {
                        if (this.f10400 || th != null) {
                            z2 = false;
                        } else {
                            try {
                                pw0Var.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        }
                        z = z2;
                        j2 = -1;
                    }
                } finally {
                    if (z3) {
                        pw0Var.f11875.m7773();
                    }
                }
            }
            this.f10398.f11870.O.getClass();
            if (!z) {
                if (j2 != -1) {
                    return j2;
                }
                if (th == null) {
                    return -1L;
                }
                throw th;
            }
            j3 = 0;
        }
    }
}
