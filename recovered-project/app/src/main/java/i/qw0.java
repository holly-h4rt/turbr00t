package i;

import com.dropbox.core.util.IOUtil;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qw0 implements Closeable {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final Logger f12551 = Logger.getLogger(yv0.class.getName());

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ou0 f12552;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final jl f12553;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final zk f12554;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f12555;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f12556;

    /* JADX WARN: Type inference failed for: r2v1, types: [i.zk, java.lang.Object] */
    public qw0(a22 a22Var) {
        a22Var.getClass();
        this.f12553 = a22Var;
        ?? obj = new Object();
        this.f12554 = obj;
        this.f12556 = IOUtil.DEFAULT_COPY_BUFFER_SIZE;
        this.f12552 = new ou0(obj);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            this.f12555 = true;
            this.f12553.close();
        }
    }

    public final void flush() {
        synchronized (this) {
            if (this.f12555) {
                throw new IOException("closed");
            }
            this.f12553.flush();
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m8707(int i2, ArrayList arrayList, boolean z) {
        synchronized (this) {
            if (this.f12555) {
                throw new IOException("closed");
            }
            this.f12552.m7760(arrayList);
            long j = this.f12554.f17356;
            long min = Math.min(this.f12556, j);
            int i3 = j == min ? 4 : 0;
            if (z) {
                i3 |= 1;
            }
            m8708(i2, (int) min, 1, i3);
            this.f12553.write(this.f12554, min);
            if (j > min) {
                long j2 = j - min;
                while (j2 > 0) {
                    long min2 = Math.min(this.f12556, j2);
                    j2 -= min2;
                    m8708(i2, (int) min2, 9, j2 == 0 ? 4 : 0);
                    this.f12553.write(this.f12554, min2);
                }
            }
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m8708(int i2, int i3, int i4, int i5) {
        if (i4 != 8) {
            Level level = Level.FINE;
        }
        int i6 = this.f12556;
        if (i3 > i6) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + i6 + ": " + i3).toString());
        }
        if ((Integer.MIN_VALUE & i2) != 0) {
            jk.m6317(f30.m5276(i2, "reserved bit set: "));
            return;
        }
        byte[] bArr = te3.f14049;
        jl jlVar = this.f12553;
        jlVar.getClass();
        jlVar.writeByte((i3 >>> 16) & 255);
        jlVar.writeByte((i3 >>> 8) & 255);
        jlVar.writeByte(i3 & 255);
        jlVar.writeByte(i4 & 255);
        jlVar.writeByte(i5 & 255);
        jlVar.writeInt(i2 & Integer.MAX_VALUE);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m8709(int i2, vg0 vg0Var, byte[] bArr) {
        synchronized (this) {
            if (this.f12555) {
                throw new IOException("closed");
            }
            if (vg0Var.f15250 == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            m8708(0, bArr.length + 8, 7, 0);
            this.f12553.writeInt(i2);
            this.f12553.writeInt(vg0Var.f15250);
            if (bArr.length != 0) {
                this.f12553.write(bArr);
            }
            this.f12553.flush();
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m8710(boolean z, int i2, zk zkVar, int i3) {
        synchronized (this) {
            if (this.f12555) {
                throw new IOException("closed");
            }
            m8708(i2, i3, 0, z ? 1 : 0);
            if (i3 > 0) {
                jl jlVar = this.f12553;
                zkVar.getClass();
                jlVar.write(zkVar, i3);
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m8711(ud2 ud2Var) {
        ud2Var.getClass();
        synchronized (this) {
            if (this.f12555) {
                throw new IOException("closed");
            }
            int i2 = this.f12556;
            int i3 = ud2Var.f14619;
            if ((i3 & 32) != 0) {
                i2 = ud2Var.f14618[5];
            }
            this.f12556 = i2;
            int i4 = i3 & 2;
            if ((i4 != 0 ? ud2Var.f14618[1] : -1) != -1) {
                ou0 ou0Var = this.f12552;
                int i5 = i4 != 0 ? ud2Var.f14618[1] : -1;
                ou0Var.getClass();
                int min = Math.min(i5, IOUtil.DEFAULT_COPY_BUFFER_SIZE);
                int i6 = ou0Var.f10883;
                if (i6 != min) {
                    if (min < i6) {
                        ou0Var.f10886 = Math.min(ou0Var.f10886, min);
                    }
                    ou0Var.f10888 = true;
                    ou0Var.f10883 = min;
                    int i7 = ou0Var.f10885;
                    if (min < i7) {
                        if (min == 0) {
                            bt0[] bt0VarArr = ou0Var.f10881;
                            ja.m6210(bt0VarArr, null, 0, bt0VarArr.length);
                            ou0Var.f10882 = ou0Var.f10881.length - 1;
                            ou0Var.f10884 = 0;
                            ou0Var.f10885 = 0;
                        } else {
                            ou0Var.m7762(i7 - min);
                        }
                    }
                }
            }
            m8708(0, 0, 4, 1);
            this.f12553.flush();
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m8712(int i2, int i3, boolean z) {
        synchronized (this) {
            if (this.f12555) {
                throw new IOException("closed");
            }
            m8708(0, 8, 6, z ? 1 : 0);
            this.f12553.writeInt(i2);
            this.f12553.writeInt(i3);
            this.f12553.flush();
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final void m8713(int i2, long j) {
        synchronized (this) {
            if (this.f12555) {
                throw new IOException("closed");
            }
            if (j == 0 || j > 2147483647L) {
                throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
            }
            Level level = Level.FINE;
            m8708(i2, 4, 8, 0);
            this.f12553.writeInt((int) j);
            this.f12553.flush();
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m8714(int i2, vg0 vg0Var) {
        synchronized (this) {
            if (this.f12555) {
                throw new IOException("closed");
            }
            if (vg0Var.f15250 == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            m8708(i2, 4, 3, 0);
            this.f12553.writeInt(vg0Var.f15250);
            this.f12553.flush();
        }
    }
}
