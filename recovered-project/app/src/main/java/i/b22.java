package i;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b22 implements kl {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final fg2 f2954;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final zk f2955;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f2956;

    /* JADX WARN: Type inference failed for: r1v1, types: [i.zk, java.lang.Object] */
    public b22(fg2 fg2Var) {
        fg2Var.getClass();
        this.f2954 = fg2Var;
        this.f2955 = new Object();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f2956) {
            return;
        }
        this.f2956 = true;
        this.f2954.close();
        zk zkVar = this.f2955;
        zkVar.skip(zkVar.f17356);
    }

    @Override // i.kl
    public final InputStream inputStream() {
        return new yk(this, 1);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f2956;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        zk zkVar = this.f2955;
        if (zkVar.f17356 == 0 && this.f2954.mo3602(zkVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return zkVar.read(byteBuffer);
    }

    @Override // i.kl
    public final byte readByte() {
        mo3612(1L);
        return this.f2955.readByte();
    }

    @Override // i.kl
    public final int readInt() {
        mo3612(4L);
        return this.f2955.readInt();
    }

    @Override // i.kl
    public final short readShort() {
        mo3612(2L);
        return this.f2955.readShort();
    }

    @Override // i.kl
    public final void skip(long j) {
        if (this.f2956) {
            jk.m6318("closed");
            return;
        }
        while (j > 0) {
            zk zkVar = this.f2955;
            if (zkVar.f17356 == 0 && this.f2954.mo3602(zkVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j, zkVar.f17356);
            zkVar.skip(min);
            j -= min;
        }
    }

    @Override // i.fg2
    public final dn2 timeout() {
        return this.f2954.timeout();
    }

    public final String toString() {
        return "buffer(" + this.f2954 + ')';
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final short m3601() {
        mo3612(2L);
        return this.f2955.m10403();
    }

    @Override // i.fg2
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final long mo3602(zk zkVar, long j) {
        zkVar.getClass();
        if (j < 0) {
            jk.m6317(f30.m5270(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.f2956) {
            jk.m6318("closed");
            return 0L;
        }
        zk zkVar2 = this.f2955;
        if (zkVar2.f17356 == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.f2954.mo3602(zkVar2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
        }
        return zkVar2.mo3602(zkVar, Math.min(j, zkVar2.f17356));
    }

    @Override // i.kl
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final xl mo3603(long j) {
        mo3612(j);
        return this.f2955.mo3603(j);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final int m3604() {
        mo3612(4L);
        int readInt = this.f2955.readInt();
        return ((readInt & 255) << 24) | (((-16777216) & readInt) >>> 24) | ((16711680 & readInt) >>> 8) | ((65280 & readInt) << 8);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final long m3605() {
        char c;
        char c2;
        long j;
        mo3612(8L);
        zk zkVar = this.f2955;
        if (zkVar.f17356 < 8) {
            throw new EOFException();
        }
        pc2 pc2Var = zkVar.f17355;
        pc2Var.getClass();
        int i2 = pc2Var.f11637;
        int i3 = pc2Var.f11639;
        if (i3 - i2 < 8) {
            j = ((zkVar.readInt() & 4294967295L) << 32) | (zkVar.readInt() & 4294967295L);
            c = '(';
            c2 = 24;
        } else {
            byte[] bArr = pc2Var.f11638;
            c = '(';
            c2 = 24;
            int i4 = i2 + 7;
            long j2 = ((bArr[i2] & 255) << 56) | ((bArr[i2 + 1] & 255) << 48) | ((bArr[i2 + 2] & 255) << 40) | ((bArr[i2 + 3] & 255) << 32) | ((bArr[i2 + 4] & 255) << 24) | ((bArr[i2 + 5] & 255) << 16) | ((bArr[i2 + 6] & 255) << 8);
            int i5 = i2 + 8;
            j = j2 | (bArr[i4] & 255);
            zkVar.f17356 -= 8;
            if (i5 == i3) {
                zkVar.f17355 = pc2Var.m8168();
                rc2.m8823(pc2Var);
            } else {
                pc2Var.f11637 = i5;
            }
        }
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> c) | ((280375465082880L & j) >>> c2) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << c2) | ((65280 & j) << c);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final long m3606(byte b, long j, long j2) {
        if (this.f2956) {
            jk.m6318("closed");
            return 0L;
        }
        if (0 > j2) {
            jk.m6317(f30.m5270(j2, "fromIndex=0 toIndex="));
            return 0L;
        }
        long j3 = 0;
        while (j3 < j2) {
            zk zkVar = this.f2955;
            byte b2 = b;
            long j4 = j2;
            long m10395 = zkVar.m10395(b2, j3, j4);
            if (m10395 == -1) {
                long j5 = zkVar.f17356;
                if (j5 >= j4 || this.f2954.mo3602(zkVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    break;
                }
                j3 = Math.max(j3, j5);
                b = b2;
                j2 = j4;
            } else {
                return m10395;
            }
        }
        return -1L;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m3607() {
        if (this.f2956) {
            jk.m6318("closed");
            return false;
        }
        zk zkVar = this.f2955;
        return zkVar.m10396() && this.f2954.mo3602(zkVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final String m3608(long j) {
        mo3612(j);
        return this.f2955.m10402(j, yp.f16917);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [i.zk, java.lang.Object] */
    @Override // i.kl
    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final String mo3609(long j) {
        if (j < 0) {
            jk.m6317(f30.m5270(j, "limit < 0: "));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long m3606 = m3606((byte) 10, 0L, j2);
        zk zkVar = this.f2955;
        if (m3606 != -1) {
            return b.m3573(zkVar, m3606);
        }
        if (j2 < Long.MAX_VALUE && m3610(j2) && zkVar.m10394(j2 - 1) == 13 && m3610(j2 + 1) && zkVar.m10394(j2) == 10) {
            return b.m3573(zkVar, j2);
        }
        ?? obj = new Object();
        zkVar.m10397(obj, 0L, Math.min(32L, zkVar.f17356));
        throw new EOFException("\\n not found: limit=" + Math.min(zkVar.f17356, j) + " content=" + obj.mo3603(obj.f17356).mo9132() + (char) 8230);
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final boolean m3610(long j) {
        zk zkVar;
        if (j < 0) {
            jk.m6317(f30.m5270(j, "byteCount < 0: "));
            return false;
        }
        if (this.f2956) {
            jk.m6318("closed");
            return false;
        }
        do {
            zkVar = this.f2955;
            if (zkVar.f17356 >= j) {
                return true;
            }
        } while (this.f2954.mo3602(zkVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return false;
    }

    @Override // i.kl
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final byte[] mo3611() {
        fg2 fg2Var = this.f2954;
        zk zkVar = this.f2955;
        zkVar.mo3320(fg2Var);
        return zkVar.m10401(zkVar.f17356);
    }

    @Override // i.kl
    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public final void mo3612(long j) {
        if (!m3610(j)) {
            throw new EOFException();
        }
    }
}
