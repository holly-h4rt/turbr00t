package i;

import android.support.v4.media.session.PlaybackStateCompat;
import java.nio.ByteBuffer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a22 implements jl {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final nf2 f2492;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final zk f2493;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f2494;

    /* JADX WARN: Type inference failed for: r1v1, types: [i.zk, java.lang.Object] */
    public a22(nf2 nf2Var) {
        nf2Var.getClass();
        this.f2492 = nf2Var;
        this.f2493 = new Object();
    }

    @Override // i.nf2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        nf2 nf2Var = this.f2492;
        if (this.f2494) {
            return;
        }
        try {
            zk zkVar = this.f2493;
            long j = zkVar.f17356;
            if (j > 0) {
                nf2Var.write(zkVar, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            nf2Var.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f2494 = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // i.jl, i.nf2, java.io.Flushable
    public final void flush() {
        if (this.f2494) {
            jk.m6318("closed");
            return;
        }
        zk zkVar = this.f2493;
        long j = zkVar.f17356;
        nf2 nf2Var = this.f2492;
        if (j > 0) {
            nf2Var.write(zkVar, j);
        }
        nf2Var.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f2494;
    }

    @Override // i.nf2
    public final dn2 timeout() {
        return this.f2492.timeout();
    }

    public final String toString() {
        return "buffer(" + this.f2492 + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.f2494) {
            jk.m6318("closed");
            return 0;
        }
        int write = this.f2493.write(byteBuffer);
        m3318();
        return write;
    }

    @Override // i.jl
    public final jl write(byte[] bArr) {
        if (this.f2494) {
            jk.m6318("closed");
            return null;
        }
        this.f2493.write(bArr, 0, bArr.length);
        m3318();
        return this;
    }

    @Override // i.nf2
    public final void write(zk zkVar, long j) {
        zkVar.getClass();
        if (this.f2494) {
            jk.m6318("closed");
        } else {
            this.f2493.write(zkVar, j);
            m3318();
        }
    }

    @Override // i.jl
    public final jl writeByte(int i2) {
        if (this.f2494) {
            jk.m6318("closed");
            return null;
        }
        this.f2493.m10413(i2);
        m3318();
        return this;
    }

    @Override // i.jl
    public final jl writeInt(int i2) {
        if (this.f2494) {
            jk.m6318("closed");
            return null;
        }
        this.f2493.m10405(i2);
        m3318();
        return this;
    }

    @Override // i.jl
    public final jl writeShort(int i2) {
        if (this.f2494) {
            jk.m6318("closed");
            return null;
        }
        this.f2493.m10408(i2);
        m3318();
        return this;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final jl m3318() {
        if (this.f2494) {
            jk.m6318("closed");
            return null;
        }
        zk zkVar = this.f2493;
        long j = zkVar.f17356;
        if (j == 0) {
            j = 0;
        } else {
            pc2 pc2Var = zkVar.f17355;
            pc2Var.getClass();
            pc2 pc2Var2 = pc2Var.f11636;
            pc2Var2.getClass();
            if (pc2Var2.f11639 < 8192 && pc2Var2.f11633) {
                j -= r6 - pc2Var2.f11637;
            }
        }
        if (j <= 0) {
            return this;
        }
        this.f2492.write(zkVar, j);
        return this;
    }

    @Override // i.jl
    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final jl mo3319(String str) {
        str.getClass();
        if (this.f2494) {
            jk.m6318("closed");
            return null;
        }
        this.f2493.m10406(str);
        m3318();
        return this;
    }

    @Override // i.jl
    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final long mo3320(fg2 fg2Var) {
        fg2Var.getClass();
        long j = 0;
        while (true) {
            long mo3602 = fg2Var.mo3602(this.f2493, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (mo3602 == -1) {
                return j;
            }
            j += mo3602;
            m3318();
        }
    }

    @Override // i.jl
    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public final jl mo3321(long j) {
        if (this.f2494) {
            jk.m6318("closed");
            return null;
        }
        this.f2493.m10414(j);
        m3318();
        return this;
    }

    @Override // i.jl
    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final jl mo3322(xl xlVar) {
        xlVar.getClass();
        if (this.f2494) {
            jk.m6318("closed");
            return null;
        }
        this.f2493.m10410(xlVar);
        m3318();
        return this;
    }
}
