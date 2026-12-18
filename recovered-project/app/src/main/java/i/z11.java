package i;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z11 implements fg2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final b22 f17084;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Inflater f17085;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f17086;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f17087;

    public z11(b22 b22Var, Inflater inflater) {
        this.f17084 = b22Var;
        this.f17085 = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f17086) {
            return;
        }
        this.f17085.end();
        this.f17086 = true;
        this.f17084.close();
    }

    @Override // i.fg2
    public final dn2 timeout() {
        return this.f17084.f2954.timeout();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085 A[SYNTHETIC] */
    @Override // i.fg2
    /* renamed from: ۦۖۙ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo3602(zk zkVar, long j) {
        long j2;
        zkVar.getClass();
        while (j >= 0) {
            if (this.f17086) {
                jk.m6318("closed");
                return 0L;
            }
            b22 b22Var = this.f17084;
            Inflater inflater = this.f17085;
            if (j != 0) {
                try {
                    pc2 m10412 = zkVar.m10412(1);
                    int min = (int) Math.min(j, 8192 - m10412.f11639);
                    if (inflater.needsInput() && !b22Var.m3607()) {
                        pc2 pc2Var = b22Var.f2955.f17355;
                        pc2Var.getClass();
                        int i2 = pc2Var.f11639;
                        int i3 = pc2Var.f11637;
                        int i4 = i2 - i3;
                        this.f17087 = i4;
                        inflater.setInput(pc2Var.f11638, i3, i4);
                    }
                    int inflate = inflater.inflate(m10412.f11638, m10412.f11639, min);
                    int i5 = this.f17087;
                    if (i5 != 0) {
                        int remaining = i5 - inflater.getRemaining();
                        this.f17087 -= remaining;
                        b22Var.skip(remaining);
                    }
                    if (inflate > 0) {
                        m10412.f11639 += inflate;
                        j2 = inflate;
                        zkVar.f17356 += j2;
                        if (j2 <= 0) {
                            return j2;
                        }
                        if (inflater.finished() || inflater.needsDictionary()) {
                            return -1L;
                        }
                        if (b22Var.m3607()) {
                            throw new EOFException("source exhausted prematurely");
                        }
                    } else if (m10412.f11637 == m10412.f11639) {
                        zkVar.f17355 = m10412.m8168();
                        rc2.m8823(m10412);
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            }
            j2 = 0;
            if (j2 <= 0) {
            }
        }
        jk.m6317(f30.m5270(j, "byteCount < 0: "));
        return 0L;
    }
}
