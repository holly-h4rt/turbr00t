package i;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zk implements kl, jl, Cloneable, ByteChannel {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public pc2 f17355;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public long f17356;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.zk, java.lang.Object] */
    public final Object clone() {
        ?? obj = new Object();
        if (this.f17356 != 0) {
            pc2 pc2Var = this.f17355;
            pc2Var.getClass();
            pc2 m8169 = pc2Var.m8169();
            obj.f17355 = m8169;
            m8169.f11636 = m8169;
            m8169.f11634 = m8169;
            pc2 pc2Var2 = pc2Var;
            while (true) {
                pc2Var2 = pc2Var2.f11634;
                if (pc2Var2 == pc2Var) {
                    break;
                }
                pc2 pc2Var3 = m8169.f11636;
                pc2Var3.getClass();
                pc2Var2.getClass();
                pc2Var3.m8167(pc2Var2.m8169());
            }
            obj.f17356 = this.f17356;
        }
        return obj;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, i.nf2
    public final void close() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zk) {
            long j = this.f17356;
            zk zkVar = (zk) obj;
            if (j == zkVar.f17356) {
                if (j == 0) {
                    return true;
                }
                pc2 pc2Var = this.f17355;
                pc2Var.getClass();
                pc2 pc2Var2 = zkVar.f17355;
                pc2Var2.getClass();
                int i2 = pc2Var.f11637;
                int i3 = pc2Var2.f11637;
                long j2 = 0;
                while (j2 < this.f17356) {
                    long min = Math.min(pc2Var.f11639 - i2, pc2Var2.f11639 - i3);
                    long j3 = 0;
                    while (j3 < min) {
                        int i4 = i2 + 1;
                        int i5 = i3 + 1;
                        if (pc2Var.f11638[i2] == pc2Var2.f11638[i3]) {
                            j3++;
                            i2 = i4;
                            i3 = i5;
                        }
                    }
                    if (i2 == pc2Var.f11639) {
                        pc2Var = pc2Var.f11634;
                        pc2Var.getClass();
                        i2 = pc2Var.f11637;
                    }
                    if (i3 == pc2Var2.f11639) {
                        pc2Var2 = pc2Var2.f11634;
                        pc2Var2.getClass();
                        i3 = pc2Var2.f11637;
                    }
                    j2 += min;
                }
                return true;
            }
        }
        return false;
    }

    @Override // i.jl, i.nf2, java.io.Flushable
    public final void flush() {
    }

    public final int hashCode() {
        pc2 pc2Var = this.f17355;
        if (pc2Var == null) {
            return 0;
        }
        int i2 = 1;
        do {
            int i3 = pc2Var.f11639;
            for (int i4 = pc2Var.f11637; i4 < i3; i4++) {
                i2 = (i2 * 31) + pc2Var.f11638[i4];
            }
            pc2Var = pc2Var.f11634;
            pc2Var.getClass();
        } while (pc2Var != this.f17355);
        return i2;
    }

    @Override // i.kl
    public final InputStream inputStream() {
        return new yk(this, 0);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        pc2 pc2Var = this.f17355;
        if (pc2Var == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), pc2Var.f11639 - pc2Var.f11637);
        byteBuffer.put(pc2Var.f11638, pc2Var.f11637, min);
        int i2 = pc2Var.f11637 + min;
        pc2Var.f11637 = i2;
        this.f17356 -= min;
        if (i2 == pc2Var.f11639) {
            this.f17355 = pc2Var.m8168();
            rc2.m8823(pc2Var);
        }
        return min;
    }

    public final int read(byte[] bArr, int i2, int i3) {
        lt2.m6863(bArr.length, i2, i3);
        pc2 pc2Var = this.f17355;
        if (pc2Var == null) {
            return -1;
        }
        int min = Math.min(i3, pc2Var.f11639 - pc2Var.f11637);
        byte[] bArr2 = pc2Var.f11638;
        int i4 = pc2Var.f11637;
        ja.m6214(bArr2, i2, i4, bArr, i4 + min);
        int i5 = pc2Var.f11637 + min;
        pc2Var.f11637 = i5;
        this.f17356 -= min;
        if (i5 == pc2Var.f11639) {
            this.f17355 = pc2Var.m8168();
            rc2.m8823(pc2Var);
        }
        return min;
    }

    @Override // i.kl
    public final byte readByte() {
        if (this.f17356 == 0) {
            throw new EOFException();
        }
        pc2 pc2Var = this.f17355;
        pc2Var.getClass();
        int i2 = pc2Var.f11637;
        int i3 = pc2Var.f11639;
        int i4 = i2 + 1;
        byte b = pc2Var.f11638[i2];
        this.f17356--;
        if (i4 == i3) {
            this.f17355 = pc2Var.m8168();
            rc2.m8823(pc2Var);
        } else {
            pc2Var.f11637 = i4;
        }
        return b;
    }

    @Override // i.kl
    public final int readInt() {
        if (this.f17356 < 4) {
            throw new EOFException();
        }
        pc2 pc2Var = this.f17355;
        pc2Var.getClass();
        int i2 = pc2Var.f11637;
        int i3 = pc2Var.f11639;
        if (i3 - i2 < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = pc2Var.f11638;
        int i4 = i2 + 3;
        int i5 = ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 2] & 255) << 8);
        int i6 = i2 + 4;
        int i7 = (bArr[i4] & 255) | i5;
        this.f17356 -= 4;
        if (i6 == i3) {
            this.f17355 = pc2Var.m8168();
            rc2.m8823(pc2Var);
        } else {
            pc2Var.f11637 = i6;
        }
        return i7;
    }

    @Override // i.kl
    public final short readShort() {
        if (this.f17356 < 2) {
            throw new EOFException();
        }
        pc2 pc2Var = this.f17355;
        pc2Var.getClass();
        int i2 = pc2Var.f11637;
        int i3 = pc2Var.f11639;
        if (i3 - i2 < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = pc2Var.f11638;
        int i4 = i2 + 1;
        int i5 = (bArr[i2] & 255) << 8;
        int i6 = i2 + 2;
        int i7 = (bArr[i4] & 255) | i5;
        this.f17356 -= 2;
        if (i6 == i3) {
            this.f17355 = pc2Var.m8168();
            rc2.m8823(pc2Var);
        } else {
            pc2Var.f11637 = i6;
        }
        return (short) i7;
    }

    @Override // i.kl
    public final void skip(long j) {
        while (j > 0) {
            pc2 pc2Var = this.f17355;
            if (pc2Var == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j, pc2Var.f11639 - pc2Var.f11637);
            long j2 = min;
            this.f17356 -= j2;
            j -= j2;
            int i2 = pc2Var.f11637 + min;
            pc2Var.f11637 = i2;
            if (i2 == pc2Var.f11639) {
                this.f17355 = pc2Var.m8168();
                rc2.m8823(pc2Var);
            }
        }
    }

    @Override // i.fg2
    public final dn2 timeout() {
        return dn2.f4547;
    }

    public final String toString() {
        long j = this.f17356;
        if (j <= 2147483647L) {
            return m10411((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + j).toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int remaining = byteBuffer.remaining();
        int i2 = remaining;
        while (i2 > 0) {
            pc2 m10412 = m10412(1);
            int min = Math.min(i2, 8192 - m10412.f11639);
            byteBuffer.get(m10412.f11638, m10412.f11639, min);
            i2 -= min;
            m10412.f11639 += min;
        }
        this.f17356 += remaining;
        return remaining;
    }

    @Override // i.jl
    public final jl write(byte[] bArr) {
        write(bArr, 0, bArr.length);
        return this;
    }

    @Override // i.nf2
    public final void write(zk zkVar, long j) {
        String str;
        pc2 m8822;
        zkVar.getClass();
        if (zkVar != this) {
            lt2.m6863(zkVar.f17356, 0L, j);
            while (j > 0) {
                pc2 pc2Var = zkVar.f17355;
                pc2Var.getClass();
                int i2 = pc2Var.f11639;
                pc2 pc2Var2 = zkVar.f17355;
                pc2Var2.getClass();
                long j2 = i2 - pc2Var2.f11637;
                int i3 = 0;
                if (j < j2) {
                    pc2 pc2Var3 = this.f17355;
                    pc2 pc2Var4 = pc2Var3 != null ? pc2Var3.f11636 : null;
                    if (pc2Var4 != null && pc2Var4.f11633) {
                        if ((pc2Var4.f11639 + j) - (pc2Var4.f11635 ? 0 : pc2Var4.f11637) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                            pc2 pc2Var5 = zkVar.f17355;
                            pc2Var5.getClass();
                            pc2Var5.m8166(pc2Var4, (int) j);
                            zkVar.f17356 -= j;
                            this.f17356 += j;
                            return;
                        }
                    }
                    pc2 pc2Var6 = zkVar.f17355;
                    pc2Var6.getClass();
                    int i4 = (int) j;
                    if (i4 <= 0 || i4 > pc2Var6.f11639 - pc2Var6.f11637) {
                        str = "byteCount out of range";
                    } else {
                        if (i4 >= 1024) {
                            m8822 = pc2Var6.m8169();
                        } else {
                            m8822 = rc2.m8822();
                            byte[] bArr = pc2Var6.f11638;
                            byte[] bArr2 = m8822.f11638;
                            int i5 = pc2Var6.f11637;
                            ja.m6214(bArr, 0, i5, bArr2, i5 + i4);
                        }
                        m8822.f11639 = m8822.f11637 + i4;
                        pc2Var6.f11637 += i4;
                        pc2 pc2Var7 = pc2Var6.f11636;
                        pc2Var7.getClass();
                        pc2Var7.m8167(m8822);
                        zkVar.f17355 = m8822;
                    }
                }
                pc2 pc2Var8 = zkVar.f17355;
                pc2Var8.getClass();
                long j3 = pc2Var8.f11639 - pc2Var8.f11637;
                zkVar.f17355 = pc2Var8.m8168();
                pc2 pc2Var9 = this.f17355;
                if (pc2Var9 == null) {
                    this.f17355 = pc2Var8;
                    pc2Var8.f11636 = pc2Var8;
                    pc2Var8.f11634 = pc2Var8;
                } else {
                    pc2 pc2Var10 = pc2Var9.f11636;
                    pc2Var10.getClass();
                    pc2Var10.m8167(pc2Var8);
                    pc2 pc2Var11 = pc2Var8.f11636;
                    if (pc2Var11 == pc2Var8) {
                        jk.m6318("cannot compact");
                        return;
                    }
                    pc2Var11.getClass();
                    if (pc2Var11.f11633) {
                        int i6 = pc2Var8.f11639 - pc2Var8.f11637;
                        pc2 pc2Var12 = pc2Var8.f11636;
                        pc2Var12.getClass();
                        int i7 = 8192 - pc2Var12.f11639;
                        pc2 pc2Var13 = pc2Var8.f11636;
                        pc2Var13.getClass();
                        if (!pc2Var13.f11635) {
                            pc2 pc2Var14 = pc2Var8.f11636;
                            pc2Var14.getClass();
                            i3 = pc2Var14.f11637;
                        }
                        if (i6 <= i7 + i3) {
                            pc2 pc2Var15 = pc2Var8.f11636;
                            pc2Var15.getClass();
                            pc2Var8.m8166(pc2Var15, i6);
                            pc2Var8.m8168();
                            rc2.m8823(pc2Var8);
                        }
                    }
                }
                zkVar.f17356 -= j3;
                this.f17356 += j3;
                j -= j3;
            }
            return;
        }
        str = "source == this";
        jk.m6316(str);
    }

    public final void write(byte[] bArr, int i2, int i3) {
        bArr.getClass();
        long j = i3;
        lt2.m6863(bArr.length, i2, j);
        int i4 = i3 + i2;
        while (i2 < i4) {
            pc2 m10412 = m10412(1);
            int min = Math.min(i4 - i2, 8192 - m10412.f11639);
            int i5 = i2 + min;
            ja.m6214(bArr, m10412.f11639, i2, m10412.f11638, i5);
            m10412.f11639 += min;
            i2 = i5;
        }
        this.f17356 += j;
    }

    @Override // i.jl
    public final /* bridge */ /* synthetic */ jl writeByte(int i2) {
        m10413(i2);
        return this;
    }

    @Override // i.jl
    public final /* bridge */ /* synthetic */ jl writeInt(int i2) {
        m10405(i2);
        return this;
    }

    @Override // i.jl
    public final /* bridge */ /* synthetic */ jl writeShort(int i2) {
        m10408(i2);
        return this;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final long m10393(xl xlVar) {
        int i2;
        xlVar.getClass();
        pc2 pc2Var = this.f17355;
        if (pc2Var != null) {
            long j = this.f17356;
            long j2 = 0;
            if (j < 0) {
                while (j > 0) {
                    pc2Var = pc2Var.f11636;
                    pc2Var.getClass();
                    j -= pc2Var.f11639 - pc2Var.f11637;
                }
                if (xlVar.mo9134() == 2) {
                    byte mo9135 = xlVar.mo9135(0);
                    byte mo91352 = xlVar.mo9135(1);
                    while (j < this.f17356) {
                        byte[] bArr = pc2Var.f11638;
                        i2 = (int) ((pc2Var.f11637 + j2) - j);
                        int i3 = pc2Var.f11639;
                        while (i2 < i3) {
                            byte b = bArr[i2];
                            if (b != mo9135 && b != mo91352) {
                                i2++;
                            }
                            return (i2 - pc2Var.f11637) + j;
                        }
                        j2 = (pc2Var.f11639 - pc2Var.f11637) + j;
                        pc2Var = pc2Var.f11634;
                        pc2Var.getClass();
                        j = j2;
                    }
                } else {
                    byte[] mo9137 = xlVar.mo9137();
                    while (j < this.f17356) {
                        byte[] bArr2 = pc2Var.f11638;
                        i2 = (int) ((pc2Var.f11637 + j2) - j);
                        int i4 = pc2Var.f11639;
                        while (i2 < i4) {
                            byte b2 = bArr2[i2];
                            for (byte b3 : mo9137) {
                                if (b2 == b3) {
                                    return (i2 - pc2Var.f11637) + j;
                                }
                            }
                            i2++;
                        }
                        j2 = (pc2Var.f11639 - pc2Var.f11637) + j;
                        pc2Var = pc2Var.f11634;
                        pc2Var.getClass();
                        j = j2;
                    }
                }
            } else {
                j = 0;
                while (true) {
                    long j3 = (pc2Var.f11639 - pc2Var.f11637) + j;
                    if (j3 > 0) {
                        break;
                    }
                    pc2Var = pc2Var.f11634;
                    pc2Var.getClass();
                    j = j3;
                }
                if (xlVar.mo9134() == 2) {
                    byte mo91353 = xlVar.mo9135(0);
                    byte mo91354 = xlVar.mo9135(1);
                    while (j < this.f17356) {
                        byte[] bArr3 = pc2Var.f11638;
                        i2 = (int) ((pc2Var.f11637 + j2) - j);
                        int i5 = pc2Var.f11639;
                        while (i2 < i5) {
                            byte b4 = bArr3[i2];
                            if (b4 != mo91353 && b4 != mo91354) {
                                i2++;
                            }
                            return (i2 - pc2Var.f11637) + j;
                        }
                        j2 = (pc2Var.f11639 - pc2Var.f11637) + j;
                        pc2Var = pc2Var.f11634;
                        pc2Var.getClass();
                        j = j2;
                    }
                } else {
                    byte[] mo91372 = xlVar.mo9137();
                    while (j < this.f17356) {
                        byte[] bArr4 = pc2Var.f11638;
                        i2 = (int) ((pc2Var.f11637 + j2) - j);
                        int i6 = pc2Var.f11639;
                        while (i2 < i6) {
                            byte b5 = bArr4[i2];
                            for (byte b6 : mo91372) {
                                if (b5 == b6) {
                                    return (i2 - pc2Var.f11637) + j;
                                }
                            }
                            i2++;
                        }
                        j2 = (pc2Var.f11639 - pc2Var.f11637) + j;
                        pc2Var = pc2Var.f11634;
                        pc2Var.getClass();
                        j = j2;
                    }
                }
            }
        }
        return -1L;
    }

    @Override // i.fg2
    /* renamed from: ۦۖۙ */
    public final long mo3602(zk zkVar, long j) {
        zkVar.getClass();
        if (j < 0) {
            jk.m6317(f30.m5270(j, "byteCount < 0: "));
            return 0L;
        }
        long j2 = this.f17356;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        zkVar.write(this, j);
        return j;
    }

    @Override // i.kl
    /* renamed from: ۦۖۚ */
    public final xl mo3603(long j) {
        if (j < 0 || j > 2147483647L) {
            jk.m6317(f30.m5270(j, "byteCount: "));
            return null;
        }
        if (this.f17356 < j) {
            throw new EOFException();
        }
        if (j < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new xl(m10401(j));
        }
        xl m10411 = m10411((int) j);
        skip(j);
        return m10411;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final byte m10394(long j) {
        lt2.m6863(this.f17356, j, 1L);
        pc2 pc2Var = this.f17355;
        pc2Var.getClass();
        long j2 = this.f17356;
        if (j2 - j < j) {
            while (j2 > j) {
                pc2Var = pc2Var.f11636;
                pc2Var.getClass();
                j2 -= pc2Var.f11639 - pc2Var.f11637;
            }
            return pc2Var.f11638[(int) ((pc2Var.f11637 + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i2 = pc2Var.f11639;
            int i3 = pc2Var.f11637;
            long j4 = (i2 - i3) + j3;
            if (j4 > j) {
                return pc2Var.f11638[(int) ((i3 + j) - j3)];
            }
            pc2Var = pc2Var.f11634;
            pc2Var.getClass();
            j3 = j4;
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final long m10395(byte b, long j, long j2) {
        pc2 pc2Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + this.f17356 + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long j4 = this.f17356;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j != j2 && (pc2Var = this.f17355) != null) {
            if (j4 - j < j) {
                while (j4 > j) {
                    pc2Var = pc2Var.f11636;
                    pc2Var.getClass();
                    j4 -= pc2Var.f11639 - pc2Var.f11637;
                }
                while (j4 < j2) {
                    byte[] bArr = pc2Var.f11638;
                    int min = (int) Math.min(pc2Var.f11639, (pc2Var.f11637 + j2) - j4);
                    for (int i2 = (int) ((pc2Var.f11637 + j) - j4); i2 < min; i2++) {
                        if (bArr[i2] == b) {
                            return (i2 - pc2Var.f11637) + j4;
                        }
                    }
                    j4 += pc2Var.f11639 - pc2Var.f11637;
                    pc2Var = pc2Var.f11634;
                    pc2Var.getClass();
                    j = j4;
                }
            } else {
                while (true) {
                    long j5 = (pc2Var.f11639 - pc2Var.f11637) + j3;
                    if (j5 > j) {
                        break;
                    }
                    pc2Var = pc2Var.f11634;
                    pc2Var.getClass();
                    j3 = j5;
                }
                while (j3 < j2) {
                    byte[] bArr2 = pc2Var.f11638;
                    int min2 = (int) Math.min(pc2Var.f11639, (pc2Var.f11637 + j2) - j3);
                    for (int i3 = (int) ((pc2Var.f11637 + j) - j3); i3 < min2; i3++) {
                        if (bArr2[i3] == b) {
                            return (i3 - pc2Var.f11637) + j3;
                        }
                    }
                    j3 += pc2Var.f11639 - pc2Var.f11637;
                    pc2Var = pc2Var.f11634;
                    pc2Var.getClass();
                    j = j3;
                }
            }
        }
        return -1L;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m10396() {
        return this.f17356 == 0;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m10397(zk zkVar, long j, long j2) {
        zkVar.getClass();
        long j3 = j;
        lt2.m6863(this.f17356, j3, j2);
        if (j2 != 0) {
            zkVar.f17356 += j2;
            pc2 pc2Var = this.f17355;
            while (true) {
                pc2Var.getClass();
                long j4 = pc2Var.f11639 - pc2Var.f11637;
                if (j3 < j4) {
                    break;
                }
                j3 -= j4;
                pc2Var = pc2Var.f11634;
            }
            long j5 = j2;
            while (j5 > 0) {
                pc2Var.getClass();
                pc2 m8169 = pc2Var.m8169();
                int i2 = m8169.f11637 + ((int) j3);
                m8169.f11637 = i2;
                m8169.f11639 = Math.min(i2 + ((int) j5), m8169.f11639);
                pc2 pc2Var2 = zkVar.f17355;
                if (pc2Var2 == null) {
                    m8169.f11636 = m8169;
                    m8169.f11634 = m8169;
                    zkVar.f17355 = m8169;
                } else {
                    pc2 pc2Var3 = pc2Var2.f11636;
                    pc2Var3.getClass();
                    pc2Var3.m8167(m8169);
                }
                j5 -= m8169.f11639 - m8169.f11637;
                pc2Var = pc2Var.f11634;
                j3 = 0;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008f A[EDGE_INSN: B:40:0x008f->B:37:0x008f BREAK  A[LOOP:0: B:4:0x000b->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0085  */
    /* JADX WARN: Type inference failed for: r14v3, types: [i.zk, java.lang.Object] */
    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m10398() {
        int i2;
        if (this.f17356 == 0) {
            throw new EOFException();
        }
        int i3 = 0;
        boolean z = false;
        long j = 0;
        do {
            pc2 pc2Var = this.f17355;
            pc2Var.getClass();
            byte[] bArr = pc2Var.f11638;
            int i4 = pc2Var.f11637;
            int i5 = pc2Var.f11639;
            while (i4 < i5) {
                byte b = bArr[i4];
                if (b >= 48 && b <= 57) {
                    i2 = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i2 = b - 87;
                } else if (b >= 65 && b <= 70) {
                    i2 = b - 55;
                } else {
                    if (i3 == 0) {
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(lt2.m6898(b)));
                    }
                    z = true;
                    if (i4 != i5) {
                        this.f17355 = pc2Var.m8168();
                        rc2.m8823(pc2Var);
                    } else {
                        pc2Var.f11637 = i4;
                    }
                    if (!z) {
                        break;
                    }
                }
                if (((-1152921504606846976L) & j) != 0) {
                    ?? obj = new Object();
                    obj.m10404(j);
                    obj.m10413(b);
                    throw new NumberFormatException("Number too large: ".concat(obj.m10415()));
                }
                j = (j << 4) | i2;
                i4++;
                i3++;
            }
            if (i4 != i5) {
            }
            if (!z) {
            }
        } while (this.f17355 != null);
        this.f17356 -= i3;
        return j;
    }

    @Override // i.jl
    /* renamed from: ۦۗۜ */
    public final /* bridge */ /* synthetic */ jl mo3319(String str) {
        m10406(str);
        return this;
    }

    @Override // i.jl
    /* renamed from: ۦۗ۠ */
    public final long mo3320(fg2 fg2Var) {
        fg2Var.getClass();
        long j = 0;
        while (true) {
            long mo3602 = fg2Var.mo3602(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (mo3602 == -1) {
                return j;
            }
            j += mo3602;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0126, code lost:
    
        if (r0 == (-1)) goto L62;
     */
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m10399(xl xlVar) {
        boolean z;
        long j;
        pc2 pc2Var;
        long j2;
        long j3;
        xlVar.getClass();
        int mo9134 = xlVar.mo9134();
        if (mo9134 >= 0) {
            long j4 = mo9134;
            if (j4 <= this.f17356 && mo9134 <= xlVar.mo9134()) {
                if (mo9134 != 0) {
                    long[] jArr = b.f2932;
                    lt2.m6863(xlVar.mo9134(), 0L, j4);
                    if (mo9134 > 0) {
                        long j5 = this.f17356;
                        long j6 = 1;
                        long j7 = 1 > j5 ? j5 : 1L;
                        if (0 == j7 || (pc2Var = this.f17355) == null) {
                            z = false;
                        } else if (j5 < 0) {
                            while (j5 > 0) {
                                pc2Var = pc2Var.f11636;
                                pc2Var.getClass();
                                j5 -= pc2Var.f11639 - pc2Var.f11637;
                                j6 = j6;
                            }
                            long j8 = j6;
                            z = false;
                            byte[] mo9137 = xlVar.mo9137();
                            byte b = mo9137[0];
                            long min = Math.min(j7, (this.f17356 - j4) + j8);
                            long j9 = 0;
                            loop1: while (j5 < min) {
                                byte[] bArr = pc2Var.f11638;
                                j2 = j5;
                                int min2 = (int) Math.min(pc2Var.f11639, (pc2Var.f11637 + min) - j5);
                                for (int i2 = (int) ((pc2Var.f11637 + j9) - j2); i2 < min2; i2++) {
                                    if (bArr[i2] == b && b.m3574(pc2Var, i2 + 1, mo9137, 1, mo9134)) {
                                        j3 = i2 - pc2Var.f11637;
                                        j = j3 + j2;
                                        break loop1;
                                    }
                                }
                                j9 = j2 + (pc2Var.f11639 - pc2Var.f11637);
                                pc2Var = pc2Var.f11634;
                                pc2Var.getClass();
                                j5 = j9;
                            }
                        } else {
                            z = false;
                            long j10 = 0;
                            while (true) {
                                long j11 = (pc2Var.f11639 - pc2Var.f11637) + j10;
                                if (j11 > 0) {
                                    break;
                                }
                                pc2Var = pc2Var.f11634;
                                pc2Var.getClass();
                                j10 = j11;
                            }
                            byte[] mo91372 = xlVar.mo9137();
                            byte b2 = mo91372[0];
                            long min3 = Math.min(j7, (this.f17356 - j4) + 1);
                            long j12 = 0;
                            loop4: while (j10 < min3) {
                                byte[] bArr2 = pc2Var.f11638;
                                j2 = j10;
                                int min4 = (int) Math.min(pc2Var.f11639, (pc2Var.f11637 + min3) - j10);
                                for (int i3 = (int) ((pc2Var.f11637 + j12) - j2); i3 < min4; i3++) {
                                    if (bArr2[i3] == b2 && b.m3574(pc2Var, i3 + 1, mo91372, 1, mo9134)) {
                                        j3 = i3 - pc2Var.f11637;
                                        j = j3 + j2;
                                        break loop1;
                                    }
                                }
                                j12 = j2 + (pc2Var.f11639 - pc2Var.f11637);
                                pc2Var = pc2Var.f11634;
                                pc2Var.getClass();
                                j10 = j12;
                            }
                        }
                        j = -1;
                    } else {
                        z = false;
                        jk.m6316("byteCount == 0");
                    }
                    return z;
                }
                return true;
            }
        }
        z = false;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [i.zk, java.lang.Object] */
    @Override // i.kl
    /* renamed from: ۦۗۥ */
    public final String mo3609(long j) {
        if (j < 0) {
            jk.m6317(f30.m5270(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long m10395 = m10395((byte) 10, 0L, j2);
        if (m10395 != -1) {
            return b.m3573(this, m10395);
        }
        if (j2 < this.f17356 && m10394(j2 - 1) == 13 && m10394(j2) == 10) {
            return b.m3573(this, j2);
        }
        ?? obj = new Object();
        m10397(obj, 0L, Math.min(32L, this.f17356));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f17356, j) + " content=" + obj.mo3603(obj.f17356).mo9132() + (char) 8230);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0097, code lost:
    
        r2 = r19.f17356 - r1;
        r19.f17356 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009f, code lost:
    
        if (r1 >= (r16 << r5)) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a3, code lost:
    
        if (r2 == r17) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a5, code lost:
    
        if (r5 == 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a7, code lost:
    
        r1 = "Expected a digit";
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ac, code lost:
    
        r1 = i.f30.m5294(r1, " but was 0x");
        r1.append(i.lt2.m6898(m10394(r17)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c8, code lost:
    
        throw new java.lang.NumberFormatException(r1.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00aa, code lost:
    
        r1 = "Expected a digit or '-'";
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ce, code lost:
    
        throw new java.io.EOFException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cf, code lost:
    
        if (r5 != 0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d2, code lost:
    
        return -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Type inference failed for: r0v6, types: [i.zk, java.lang.Object] */
    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m10400() {
        long j;
        int i2;
        byte b;
        long j2 = 0;
        if (this.f17356 == 0) {
            throw new EOFException();
        }
        int i3 = 0;
        boolean z = false;
        long j3 = 0;
        long j4 = -7;
        int i4 = 0;
        loop0: while (true) {
            pc2 pc2Var = this.f17355;
            pc2Var.getClass();
            byte[] bArr = pc2Var.f11638;
            int i5 = pc2Var.f11637;
            int i6 = pc2Var.f11639;
            while (i5 < i6) {
                b = bArr[i5];
                i2 = 1;
                if (b >= 48 && b <= 57) {
                    int i7 = 48 - b;
                    if (j3 < -922337203685477580L) {
                        break loop0;
                    }
                    j = j2;
                    if (j3 == -922337203685477580L && i7 < j4) {
                        break loop0;
                    }
                    j3 = (j3 * 10) + i7;
                } else {
                    j = j2;
                    if (b != 45 || i3 != 0) {
                        z = true;
                        break;
                    }
                    j4--;
                    i4 = 1;
                }
                i5++;
                i3++;
                j2 = j;
            }
            j = j2;
            i2 = 1;
            if (i5 == i6) {
                this.f17355 = pc2Var.m8168();
                rc2.m8823(pc2Var);
            } else {
                pc2Var.f11637 = i5;
            }
            if (z || this.f17355 == null) {
                break;
            }
            j2 = j;
        }
        ?? obj = new Object();
        obj.m10414(j3);
        obj.m10413(b);
        if (i4 == 0) {
            obj.readByte();
        }
        throw new NumberFormatException("Number too large: ".concat(obj.m10415()));
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final byte[] m10401(long j) {
        if (j < 0 || j > 2147483647L) {
            jk.m6317(f30.m5270(j, "byteCount: "));
            return null;
        }
        if (this.f17356 < j) {
            throw new EOFException();
        }
        int i2 = (int) j;
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int read = read(bArr, i3, i2 - i3);
            if (read == -1) {
                throw new EOFException();
            }
            i3 += read;
        }
        return bArr;
    }

    @Override // i.kl
    /* renamed from: ۦۗ۫ */
    public final byte[] mo3611() {
        return m10401(this.f17356);
    }

    @Override // i.jl
    /* renamed from: ۦۘۙ */
    public final /* bridge */ /* synthetic */ jl mo3321(long j) {
        m10414(j);
        return this;
    }

    @Override // i.kl
    /* renamed from: ۦۘ۟ */
    public final void mo3612(long j) {
        if (this.f17356 < j) {
            throw new EOFException();
        }
    }

    @Override // i.jl
    /* renamed from: ۦۘۥ */
    public final /* bridge */ /* synthetic */ jl mo3322(xl xlVar) {
        m10410(xlVar);
        return this;
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final String m10402(long j, Charset charset) {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            jk.m6317(f30.m5270(j, "byteCount: "));
            return null;
        }
        if (this.f17356 < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        pc2 pc2Var = this.f17355;
        pc2Var.getClass();
        int i2 = pc2Var.f11637;
        if (i2 + j > pc2Var.f11639) {
            return new String(m10401(j), charset);
        }
        int i3 = (int) j;
        String str = new String(pc2Var.f11638, i2, i3, charset);
        int i4 = pc2Var.f11637 + i3;
        pc2Var.f11637 = i4;
        this.f17356 -= j;
        if (i4 == pc2Var.f11639) {
            this.f17355 = pc2Var.m8168();
            rc2.m8823(pc2Var);
        }
        return str;
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final short m10403() {
        short readShort = readShort();
        return (short) (((readShort & 255) << 8) | ((65280 & readShort) >>> 8));
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final void m10404(long j) {
        if (j == 0) {
            m10413(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i2 = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        pc2 m10412 = m10412(i2);
        byte[] bArr = m10412.f11638;
        int i3 = m10412.f11639;
        for (int i4 = (i3 + i2) - 1; i4 >= i3; i4--) {
            bArr[i4] = b.f2933[(int) (15 & j)];
            j >>>= 4;
        }
        m10412.f11639 += i2;
        this.f17356 += i2;
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public final void m10405(int i2) {
        pc2 m10412 = m10412(4);
        byte[] bArr = m10412.f11638;
        int i3 = m10412.f11639;
        bArr[i3] = (byte) ((i2 >>> 24) & 255);
        bArr[i3 + 1] = (byte) ((i2 >>> 16) & 255);
        bArr[i3 + 2] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 3] = (byte) (i2 & 255);
        m10412.f11639 = i3 + 4;
        this.f17356 += 4;
    }

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public final void m10406(String str) {
        str.getClass();
        m10409(0, str.length(), str);
    }

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public final void m10407(int i2) {
        long j;
        long j2;
        if (i2 < 128) {
            m10413(i2);
            return;
        }
        if (i2 < 2048) {
            pc2 m10412 = m10412(2);
            byte[] bArr = m10412.f11638;
            int i3 = m10412.f11639;
            bArr[i3] = (byte) ((i2 >> 6) | 192);
            bArr[i3 + 1] = (byte) ((i2 & 63) | 128);
            m10412.f11639 = i3 + 2;
            j = this.f17356;
            j2 = 2;
        } else {
            if (55296 <= i2 && i2 < 57344) {
                m10413(63);
                return;
            }
            if (i2 < 65536) {
                pc2 m104122 = m10412(3);
                byte[] bArr2 = m104122.f11638;
                int i4 = m104122.f11639;
                bArr2[i4] = (byte) ((i2 >> 12) | 224);
                bArr2[i4 + 1] = (byte) (((i2 >> 6) & 63) | 128);
                bArr2[i4 + 2] = (byte) ((i2 & 63) | 128);
                m104122.f11639 = i4 + 3;
                j = this.f17356;
                j2 = 3;
            } else {
                if (i2 > 1114111) {
                    jk.m6316("Unexpected code point: 0x".concat(lt2.m6899(i2)));
                    return;
                }
                pc2 m104123 = m10412(4);
                byte[] bArr3 = m104123.f11638;
                int i5 = m104123.f11639;
                bArr3[i5] = (byte) ((i2 >> 18) | 240);
                bArr3[i5 + 1] = (byte) (((i2 >> 12) & 63) | 128);
                bArr3[i5 + 2] = (byte) (((i2 >> 6) & 63) | 128);
                bArr3[i5 + 3] = (byte) ((i2 & 63) | 128);
                m104123.f11639 = i5 + 4;
                j = this.f17356;
                j2 = 4;
            }
        }
        this.f17356 = j + j2;
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public final void m10408(int i2) {
        pc2 m10412 = m10412(2);
        byte[] bArr = m10412.f11638;
        int i3 = m10412.f11639;
        bArr[i3] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 1] = (byte) (i2 & 255);
        m10412.f11639 = i3 + 2;
        this.f17356 += 2;
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public final void m10409(int i2, int i3, String str) {
        String m5276;
        long j;
        str.getClass();
        if (i2 < 0) {
            m5276 = f30.m5276(i2, "beginIndex < 0: ");
        } else {
            if (i3 >= i2) {
                if (i3 > str.length()) {
                    StringBuilder m10439 = zw1.m10439(i3, "endIndex > string.length: ", " > ");
                    m10439.append(str.length());
                    throw new IllegalArgumentException(m10439.toString().toString());
                }
                while (i2 < i3) {
                    char charAt = str.charAt(i2);
                    if (charAt < 128) {
                        pc2 m10412 = m10412(1);
                        byte[] bArr = m10412.f11638;
                        int i4 = m10412.f11639 - i2;
                        int min = Math.min(i3, 8192 - i4);
                        int i5 = i2 + 1;
                        bArr[i2 + i4] = (byte) charAt;
                        while (i5 < min) {
                            char charAt2 = str.charAt(i5);
                            if (charAt2 >= 128) {
                                break;
                            }
                            bArr[i5 + i4] = (byte) charAt2;
                            i5++;
                        }
                        int i6 = m10412.f11639;
                        int i7 = (i4 + i5) - i6;
                        m10412.f11639 = i6 + i7;
                        this.f17356 += i7;
                        i2 = i5;
                    } else {
                        if (charAt < 2048) {
                            pc2 m104122 = m10412(2);
                            byte[] bArr2 = m104122.f11638;
                            int i8 = m104122.f11639;
                            bArr2[i8] = (byte) ((charAt >> 6) | 192);
                            bArr2[i8 + 1] = (byte) ((charAt & '?') | 128);
                            m104122.f11639 = i8 + 2;
                            j = 2;
                        } else if (charAt < 55296 || charAt > 57343) {
                            pc2 m104123 = m10412(3);
                            byte[] bArr3 = m104123.f11638;
                            int i9 = m104123.f11639;
                            bArr3[i9] = (byte) ((charAt >> '\f') | 224);
                            bArr3[i9 + 1] = (byte) ((63 & (charAt >> 6)) | 128);
                            bArr3[i9 + 2] = (byte) ((charAt & '?') | 128);
                            m104123.f11639 = i9 + 3;
                            j = 3;
                        } else {
                            int i10 = i2 + 1;
                            char charAt3 = i10 < i3 ? str.charAt(i10) : (char) 0;
                            if (charAt > 56319 || 56320 > charAt3 || charAt3 >= 57344) {
                                m10413(63);
                                i2 = i10;
                            } else {
                                int i11 = (((charAt & 1023) << 10) | (charAt3 & 1023)) + 65536;
                                pc2 m104124 = m10412(4);
                                byte[] bArr4 = m104124.f11638;
                                int i12 = m104124.f11639;
                                bArr4[i12] = (byte) ((i11 >> 18) | 240);
                                bArr4[i12 + 1] = (byte) (((i11 >> 12) & 63) | 128);
                                bArr4[i12 + 2] = (byte) (((i11 >> 6) & 63) | 128);
                                bArr4[i12 + 3] = (byte) ((i11 & 63) | 128);
                                m104124.f11639 = i12 + 4;
                                this.f17356 += 4;
                                i2 += 2;
                            }
                        }
                        this.f17356 += j;
                        i2++;
                    }
                }
                return;
            }
            m5276 = vs1.m9735(i3, i2, "endIndex < beginIndex: ", " < ");
        }
        jk.m6317(m5276);
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public final void m10410(xl xlVar) {
        xlVar.getClass();
        xlVar.mo9127(this, xlVar.mo9134());
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public final xl m10411(int i2) {
        if (i2 == 0) {
            return xl.f16322;
        }
        lt2.m6863(this.f17356, 0L, i2);
        pc2 pc2Var = this.f17355;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            pc2Var.getClass();
            int i6 = pc2Var.f11639;
            int i7 = pc2Var.f11637;
            if (i6 == i7) {
                jk.m6315("s.limit == s.pos");
                return null;
            }
            i4 += i6 - i7;
            i5++;
            pc2Var = pc2Var.f11634;
        }
        byte[][] bArr = new byte[i5];
        int[] iArr = new int[i5 << 1];
        pc2 pc2Var2 = this.f17355;
        int i8 = 0;
        while (i3 < i2) {
            pc2Var2.getClass();
            bArr[i8] = pc2Var2.f11638;
            i3 += pc2Var2.f11639 - pc2Var2.f11637;
            iArr[i8] = Math.min(i3, i2);
            iArr[i8 + i5] = pc2Var2.f11637;
            pc2Var2.f11635 = true;
            i8++;
            pc2Var2 = pc2Var2.f11634;
        }
        return new sc2(bArr, iArr);
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public final pc2 m10412(int i2) {
        if (i2 < 1 || i2 > 8192) {
            jk.m6316("unexpected capacity");
            return null;
        }
        pc2 pc2Var = this.f17355;
        if (pc2Var == null) {
            pc2 m8822 = rc2.m8822();
            this.f17355 = m8822;
            m8822.f11636 = m8822;
            m8822.f11634 = m8822;
            return m8822;
        }
        pc2 pc2Var2 = pc2Var.f11636;
        pc2Var2.getClass();
        if (pc2Var2.f11639 + i2 <= 8192 && pc2Var2.f11633) {
            return pc2Var2;
        }
        pc2 m88222 = rc2.m8822();
        pc2Var2.m8167(m88222);
        return m88222;
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public final void m10413(int i2) {
        pc2 m10412 = m10412(1);
        byte[] bArr = m10412.f11638;
        int i3 = m10412.f11639;
        m10412.f11639 = i3 + 1;
        bArr[i3] = (byte) i2;
        this.f17356++;
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public final void m10414(long j) {
        boolean z;
        if (j == 0) {
            m10413(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                m10406("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        long[] jArr = b.f2932;
        int numberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i2 = numberOfLeadingZeros + (j <= b.f2932[numberOfLeadingZeros] ? 0 : 1);
        if (z) {
            i2++;
        }
        pc2 m10412 = m10412(i2);
        byte[] bArr = m10412.f11638;
        int i3 = m10412.f11639 + i2;
        while (j != 0) {
            i3--;
            bArr[i3] = b.f2933[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i3 - 1] = 45;
        }
        m10412.f11639 += i2;
        this.f17356 += i2;
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final String m10415() {
        return m10402(this.f17356, yp.f16917);
    }
}
