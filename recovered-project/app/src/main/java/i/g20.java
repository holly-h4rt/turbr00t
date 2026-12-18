package i;

import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g20 implements fg2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final InputStream f5881;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final bg2 f5882;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ p7 f5883;

    public g20(p7 p7Var) {
        this.f5883 = p7Var;
        Socket socket = (Socket) p7Var.f11547;
        this.f5881 = socket.getInputStream();
        this.f5882 = new bg2(socket);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i2;
        p7 p7Var = this.f5883;
        bg2 bg2Var = this.f5882;
        bg2Var.m7646();
        try {
            AtomicInteger atomicInteger = (AtomicInteger) p7Var.f11549;
            Socket socket = (Socket) p7Var.f11547;
            atomicInteger.getClass();
            while (true) {
                int i3 = atomicInteger.get();
                if ((i3 & 2) != 0) {
                    i2 = 0;
                    break;
                }
                int i4 = i3 | 2;
                if (atomicInteger.compareAndSet(i3, i4)) {
                    i2 = i4;
                    break;
                }
            }
            if (i2 != 0) {
                if (i2 == 3) {
                    socket.close();
                } else if (!socket.isClosed() && !socket.isInputShutdown()) {
                    try {
                        socket.shutdownInput();
                    } catch (UnsupportedOperationException unused) {
                        this.f5881.close();
                    }
                }
                if (bg2Var.m7645()) {
                    throw bg2Var.mo3788(null);
                }
            }
        } catch (IOException e) {
            if (!bg2Var.m7645()) {
                throw e;
            }
            throw bg2Var.mo3788(e);
        } finally {
            bg2Var.m7645();
        }
    }

    @Override // i.fg2
    public final dn2 timeout() {
        return this.f5882;
    }

    public final String toString() {
        return "source(" + ((Socket) this.f5883.f11547) + ')';
    }

    @Override // i.fg2
    /* renamed from: ۦۖۙ */
    public final long mo3602(zk zkVar, long j) {
        zkVar.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            jk.m6317(f30.m5270(j, "byteCount < 0: "));
            return 0L;
        }
        bg2 bg2Var = this.f5882;
        bg2Var.mo4015();
        pc2 m10412 = zkVar.m10412(1);
        int min = (int) Math.min(j, 8192 - m10412.f11639);
        try {
            bg2Var.m7646();
            try {
                int read = this.f5881.read(m10412.f11638, m10412.f11639, min);
                if (bg2Var.m7645()) {
                    throw bg2Var.mo3788(null);
                }
                if (read == -1) {
                    if (m10412.f11637 == m10412.f11639) {
                        zkVar.f17355 = m10412.m8168();
                        rc2.m8823(m10412);
                    }
                    return -1L;
                }
                m10412.f11639 += read;
                long j2 = read;
                zkVar.f17356 += j2;
                return j2;
            } catch (IOException e) {
                if (bg2Var.m7645()) {
                    throw bg2Var.mo3788(e);
                }
                throw e;
            } finally {
                bg2Var.m7645();
            }
        } catch (AssertionError e2) {
            if (se3.m9155(e2)) {
                throw new IOException(e2);
            }
            throw e2;
        }
    }
}
