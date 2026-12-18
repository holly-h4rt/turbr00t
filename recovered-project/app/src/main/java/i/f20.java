package i;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f20 implements nf2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final OutputStream f5327;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final bg2 f5328;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ p7 f5329;

    public f20(p7 p7Var) {
        this.f5329 = p7Var;
        Socket socket = (Socket) p7Var.f11547;
        this.f5327 = socket.getOutputStream();
        this.f5328 = new bg2(socket);
    }

    @Override // i.nf2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        int i2;
        OutputStream outputStream = this.f5327;
        p7 p7Var = this.f5329;
        bg2 bg2Var = this.f5328;
        bg2Var.m7646();
        try {
            AtomicInteger atomicInteger = (AtomicInteger) p7Var.f11549;
            Socket socket = (Socket) p7Var.f11547;
            atomicInteger.getClass();
            while (true) {
                int i3 = atomicInteger.get();
                if ((i3 & 1) != 0) {
                    i2 = 0;
                    break;
                }
                int i4 = i3 | 1;
                if (atomicInteger.compareAndSet(i3, i4)) {
                    i2 = i4;
                    break;
                }
            }
            if (i2 != 0) {
                if (i2 == 3) {
                    socket.close();
                } else if (!socket.isClosed() && !socket.isOutputShutdown()) {
                    outputStream.flush();
                    try {
                        socket.shutdownOutput();
                    } catch (UnsupportedOperationException unused) {
                        outputStream.close();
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

    @Override // i.nf2, java.io.Flushable
    public final void flush() {
        bg2 bg2Var = this.f5328;
        bg2Var.m7646();
        try {
            this.f5327.flush();
            if (bg2Var.m7645()) {
                throw bg2Var.mo3788(null);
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

    @Override // i.nf2
    public final dn2 timeout() {
        return this.f5328;
    }

    public final String toString() {
        return "sink(" + ((Socket) this.f5329.f11547) + ')';
    }

    @Override // i.nf2
    public final void write(zk zkVar, long j) {
        zkVar.getClass();
        lt2.m6863(zkVar.f17356, 0L, j);
        while (j > 0) {
            bg2 bg2Var = this.f5328;
            bg2Var.mo4015();
            pc2 pc2Var = zkVar.f17355;
            pc2Var.getClass();
            int min = (int) Math.min(j, pc2Var.f11639 - pc2Var.f11637);
            bg2Var.m7646();
            try {
                this.f5327.write(pc2Var.f11638, pc2Var.f11637, min);
                if (bg2Var.m7645()) {
                    throw bg2Var.mo3788(null);
                }
                int i2 = pc2Var.f11637 + min;
                pc2Var.f11637 = i2;
                long j2 = min;
                j -= j2;
                zkVar.f17356 -= j2;
                if (i2 == pc2Var.f11639) {
                    zkVar.f17355 = pc2Var.m8168();
                    rc2.m8823(pc2Var);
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
    }
}
