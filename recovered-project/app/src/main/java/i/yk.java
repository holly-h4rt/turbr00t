package i;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yk extends InputStream {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16815;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ kl f16816;

    public /* synthetic */ yk(kl klVar, int i2) {
        this.f16815 = i2;
        this.f16816 = klVar;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m10143() {
    }

    @Override // java.io.InputStream
    public final int available() {
        zk zkVar;
        int i2 = this.f16815;
        kl klVar = this.f16816;
        if (i2 != 0) {
            b22 b22Var = (b22) klVar;
            if (b22Var.f2956) {
                vk0.m9708("closed");
                return 0;
            }
            zkVar = b22Var.f2955;
        } else {
            zkVar = (zk) klVar;
        }
        return (int) Math.min(zkVar.f17356, 2147483647L);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f16815 != 0) {
            ((b22) this.f16816).close();
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        byte readByte;
        int i2 = this.f16815;
        kl klVar = this.f16816;
        if (i2 != 0) {
            b22 b22Var = (b22) klVar;
            zk zkVar = b22Var.f2955;
            if (b22Var.f2956) {
                vk0.m9708("closed");
                return 0;
            }
            if (zkVar.f17356 == 0 && b22Var.f2954.mo3602(zkVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1;
            }
            readByte = zkVar.readByte();
        } else {
            zk zkVar2 = (zk) klVar;
            if (zkVar2.f17356 <= 0) {
                return -1;
            }
            readByte = zkVar2.readByte();
        }
        return readByte & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        int i4 = this.f16815;
        kl klVar = this.f16816;
        bArr.getClass();
        if (i4 == 0) {
            return ((zk) klVar).read(bArr, i2, i3);
        }
        b22 b22Var = (b22) klVar;
        zk zkVar = b22Var.f2955;
        if (b22Var.f2956) {
            vk0.m9708("closed");
            return 0;
        }
        lt2.m6863(bArr.length, i2, i3);
        if (zkVar.f17356 == 0 && b22Var.f2954.mo3602(zkVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return zkVar.read(bArr, i2, i3);
    }

    public final String toString() {
        StringBuilder sb;
        Object obj;
        int i2 = this.f16815;
        kl klVar = this.f16816;
        if (i2 != 0) {
            sb = new StringBuilder();
            obj = (b22) klVar;
        } else {
            sb = new StringBuilder();
            obj = (zk) klVar;
        }
        sb.append(obj);
        sb.append(".inputStream()");
        return sb.toString();
    }

    @Override // java.io.InputStream
    public long transferTo(OutputStream outputStream) {
        if (this.f16815 != 1) {
            return super.transferTo(outputStream);
        }
        outputStream.getClass();
        b22 b22Var = (b22) this.f16816;
        zk zkVar = b22Var.f2955;
        if (b22Var.f2956) {
            vk0.m9708("closed");
            return 0L;
        }
        long j = 0;
        while (true) {
            if (zkVar.f17356 == 0 && b22Var.f2954.mo3602(zkVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return j;
            }
            long j2 = zkVar.f17356;
            j += j2;
            lt2.m6863(j2, 0L, j2);
            pc2 pc2Var = zkVar.f17355;
            while (j2 > 0) {
                pc2Var.getClass();
                int min = (int) Math.min(j2, pc2Var.f11639 - pc2Var.f11637);
                outputStream.write(pc2Var.f11638, pc2Var.f11637, min);
                int i2 = pc2Var.f11637 + min;
                pc2Var.f11637 = i2;
                long j3 = min;
                zkVar.f17356 -= j3;
                j2 -= j3;
                if (i2 == pc2Var.f11639) {
                    pc2 m8168 = pc2Var.m8168();
                    zkVar.f17355 = m8168;
                    rc2.m8823(pc2Var);
                    pc2Var = m8168;
                }
            }
        }
    }
}
