package i;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.InterruptedIOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mw0 implements nf2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean f9862;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final zk f9863 = new Object();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ pw0 f9864;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f9865;

    /* JADX WARN: Type inference failed for: r1v1, types: [i.zk, java.lang.Object] */
    public mw0(pw0 pw0Var, boolean z) {
        this.f9864 = pw0Var;
        this.f9862 = z;
    }

    @Override // i.nf2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        pw0 pw0Var = this.f9864;
        String str = ve3.f15212;
        synchronized (pw0Var) {
            if (this.f9865) {
                return;
            }
            boolean z = pw0Var.m8264() == null;
            pw0 pw0Var2 = this.f9864;
            if (!pw0Var2.f11878.f9862) {
                if (this.f9863.f17356 > 0) {
                    while (this.f9863.f17356 > 0) {
                        m7333(true);
                    }
                } else if (z) {
                    pw0Var2.f11870.m5951(pw0Var2.f11869, true, null, 0L);
                }
            }
            pw0 pw0Var3 = this.f9864;
            synchronized (pw0Var3) {
                this.f9865 = true;
                pw0Var3.notifyAll();
            }
            this.f9864.f11870.flush();
            this.f9864.m8270();
        }
    }

    @Override // i.nf2, java.io.Flushable
    public final void flush() {
        pw0 pw0Var = this.f9864;
        String str = ve3.f15212;
        synchronized (pw0Var) {
            pw0Var.m8269();
        }
        while (this.f9863.f17356 > 0) {
            m7333(false);
            this.f9864.f11870.flush();
        }
    }

    @Override // i.nf2
    public final dn2 timeout() {
        return this.f9864.f11873;
    }

    @Override // i.nf2
    public final void write(zk zkVar, long j) {
        zkVar.getClass();
        String str = ve3.f15212;
        zk zkVar2 = this.f9863;
        zkVar2.write(zkVar, j);
        while (zkVar2.f17356 >= PlaybackStateCompat.ACTION_PREPARE) {
            m7333(false);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m7333(boolean z) {
        long min;
        boolean z2;
        pw0 pw0Var = this.f9864;
        synchronized (pw0Var) {
            pw0Var.f11873.m7646();
            while (pw0Var.f11871 >= pw0Var.f11866 && !this.f9862 && !this.f9865 && pw0Var.m8264() == null) {
                try {
                    try {
                        pw0Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    pw0Var.f11873.m7773();
                    throw th;
                }
            }
            pw0Var.f11873.m7773();
            pw0Var.m8269();
            min = Math.min(pw0Var.f11866 - pw0Var.f11871, this.f9863.f17356);
            pw0Var.f11871 += min;
            z2 = z && min == this.f9863.f17356;
        }
        this.f9864.f11873.m7646();
        try {
            pw0 pw0Var2 = this.f9864;
            pw0Var2.f11870.m5951(pw0Var2.f11869, z2, this.f9863, min);
        } finally {
            this.f9864.f11873.m7773();
        }
    }
}
