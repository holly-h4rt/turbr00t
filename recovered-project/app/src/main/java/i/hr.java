package i;

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hr {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final Logger f6811 = Logger.getLogger(hr.class.getName());

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final boolean f6812 = qx2.f12573;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final z12 f6813;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f6814;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final byte[] f6815;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public mz f6816;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f6817;

    public hr(z12 z12Var, int i2) {
        if (i2 < 0) {
            jk.m6316("bufferSize must be >= 0");
            throw null;
        }
        int max = Math.max(i2, 20);
        this.f6815 = new byte[max];
        this.f6817 = max;
        this.f6813 = z12Var;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static int m5890(int i2, yl ylVar) {
        int m5894 = m5894(i2);
        int size = ylVar.size();
        return m5891(size) + size + m5894;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static int m5891(int i2) {
        return (352 - (Integer.numberOfLeadingZeros(i2) * 9)) >>> 6;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static int m5892(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m5893(String str) {
        int length;
        try {
            length = p23.m8061(str);
        } catch (o23 unused) {
            length = str.getBytes(w21.f15531).length;
        }
        return m5891(length) + length;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static int m5894(int i2) {
        return m5891(i2 << 3);
    }

    public final void O(int i2, int i3) {
        m5910((i2 << 3) | i3);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m5895(yl ylVar) {
        m5910(ylVar.size());
        wl wlVar = (wl) ylVar;
        m5913(wlVar.f15808, wlVar.mo9495(), wlVar.size());
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m5896(int i2, int i3) {
        m5901(14);
        m5908(i2, 5);
        m5907(i3);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m5897(int i2) {
        m5901(4);
        m5907(i2);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m5898(byte b) {
        if (this.f6814 == this.f6817) {
            m5900();
        }
        int i2 = this.f6814;
        this.f6814 = i2 + 1;
        this.f6815[i2] = b;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m5899(byte[] bArr, int i2, int i3) {
        int i4 = this.f6814;
        int i5 = this.f6817;
        int i6 = i5 - i4;
        byte[] bArr2 = this.f6815;
        if (i6 >= i3) {
            System.arraycopy(bArr, i2, bArr2, i4, i3);
            this.f6814 += i3;
            return;
        }
        System.arraycopy(bArr, i2, bArr2, i4, i6);
        int i7 = i2 + i6;
        int i8 = i3 - i6;
        this.f6814 = i5;
        m5900();
        if (i8 > i5) {
            this.f6813.write(bArr, i7, i8);
        } else {
            System.arraycopy(bArr, i7, bArr2, 0, i8);
            this.f6814 = i8;
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m5900() {
        this.f6813.write(this.f6815, 0, this.f6814);
        this.f6814 = 0;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m5901(int i2) {
        if (this.f6817 - this.f6814 < i2) {
            m5900();
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m5902(int i2, yl ylVar) {
        O(i2, 2);
        m5895(ylVar);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m5903(int i2, boolean z) {
        m5901(11);
        m5908(i2, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i3 = this.f6814;
        this.f6814 = i3 + 1;
        this.f6815[i3] = b;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m5904(long j) {
        boolean z = f6812;
        byte[] bArr = this.f6815;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i2 = this.f6814;
                if (j2 == 0) {
                    this.f6814 = i2 + 1;
                    qx2.m8736(bArr, i2, (byte) j);
                    return;
                } else {
                    this.f6814 = i2 + 1;
                    qx2.m8736(bArr, i2, (byte) ((((int) j) | 128) & 255));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i3 = this.f6814;
                if (j3 == 0) {
                    this.f6814 = i3 + 1;
                    bArr[i3] = (byte) j;
                    return;
                } else {
                    this.f6814 = i3 + 1;
                    bArr[i3] = (byte) ((((int) j) | 128) & 255);
                    j >>>= 7;
                }
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m5905(int i2) {
        boolean z = f6812;
        byte[] bArr = this.f6815;
        if (z) {
            while (true) {
                int i3 = i2 & (-128);
                int i4 = this.f6814;
                if (i3 == 0) {
                    this.f6814 = i4 + 1;
                    qx2.m8736(bArr, i4, (byte) i2);
                    return;
                } else {
                    this.f6814 = i4 + 1;
                    qx2.m8736(bArr, i4, (byte) ((i2 | 128) & 255));
                    i2 >>>= 7;
                }
            }
        } else {
            while (true) {
                int i5 = i2 & (-128);
                int i6 = this.f6814;
                if (i5 == 0) {
                    this.f6814 = i6 + 1;
                    bArr[i6] = (byte) i2;
                    return;
                } else {
                    this.f6814 = i6 + 1;
                    bArr[i6] = (byte) ((i2 | 128) & 255);
                    i2 >>>= 7;
                }
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5906(long j) {
        int i2 = this.f6814;
        int i3 = i2 + 1;
        this.f6814 = i3;
        byte[] bArr = this.f6815;
        bArr[i2] = (byte) (j & 255);
        int i4 = i2 + 2;
        this.f6814 = i4;
        bArr[i3] = (byte) ((j >> 8) & 255);
        int i5 = i2 + 3;
        this.f6814 = i5;
        bArr[i4] = (byte) ((j >> 16) & 255);
        int i6 = i2 + 4;
        this.f6814 = i6;
        bArr[i5] = (byte) ((j >> 24) & 255);
        int i7 = i2 + 5;
        this.f6814 = i7;
        bArr[i6] = (byte) (((int) (j >> 32)) & 255);
        int i8 = i2 + 6;
        this.f6814 = i8;
        bArr[i7] = (byte) (((int) (j >> 40)) & 255);
        int i9 = i2 + 7;
        this.f6814 = i9;
        bArr[i8] = (byte) (((int) (j >> 48)) & 255);
        this.f6814 = i2 + 8;
        bArr[i9] = (byte) (((int) (j >> 56)) & 255);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5907(int i2) {
        int i3 = this.f6814;
        int i4 = i3 + 1;
        this.f6814 = i4;
        byte[] bArr = this.f6815;
        bArr[i3] = (byte) (i2 & 255);
        int i5 = i3 + 2;
        this.f6814 = i5;
        bArr[i4] = (byte) ((i2 >> 8) & 255);
        int i6 = i3 + 3;
        this.f6814 = i6;
        bArr[i5] = (byte) ((i2 >> 16) & 255);
        this.f6814 = i3 + 4;
        bArr[i6] = (byte) ((i2 >> 24) & 255);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5908(int i2, int i3) {
        m5905((i2 << 3) | i3);
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final void m5909(long j) {
        m5901(10);
        m5904(j);
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final void m5910(int i2) {
        m5901(5);
        m5905(i2);
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final void m5911(int i2, long j) {
        m5901(20);
        m5908(i2, 0);
        m5904(j);
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final void m5912(int i2) {
        if (i2 >= 0) {
            m5910(i2);
        } else {
            m5909(i2);
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m5913(byte[] bArr, int i2, int i3) {
        m5899(bArr, i2, i3);
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void m5914(int i2, int i3) {
        m5901(20);
        m5908(i2, 0);
        if (i3 >= 0) {
            m5905(i3);
        } else {
            m5904(i3);
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final void m5915(String str) {
        try {
            int length = str.length() * 3;
            int m5891 = m5891(length);
            int i2 = m5891 + length;
            int i3 = this.f6817;
            if (i2 > i3) {
                byte[] bArr = new byte[length];
                int mo5630 = p23.f11483.mo5630(str, bArr, 0, length);
                m5910(mo5630);
                m5899(bArr, 0, mo5630);
                return;
            }
            if (i2 > i3 - this.f6814) {
                m5900();
            }
            int m58912 = m5891(str.length());
            int i4 = this.f6814;
            byte[] bArr2 = this.f6815;
            try {
                if (m58912 == m5891) {
                    int i5 = i4 + m58912;
                    this.f6814 = i5;
                    int mo56302 = p23.f11483.mo5630(str, bArr2, i5, i3 - i5);
                    this.f6814 = i4;
                    m5905((mo56302 - i4) - m58912);
                    this.f6814 = mo56302;
                } else {
                    int m8061 = p23.m8061(str);
                    m5905(m8061);
                    this.f6814 = p23.f11483.mo5630(str, bArr2, this.f6814, m8061);
                }
            } catch (o23 e) {
                this.f6814 = i4;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new gr(e2);
            }
        } catch (o23 unused) {
            Level level = Level.WARNING;
            f6811.getClass();
            byte[] bytes = str.getBytes(w21.f15531);
            try {
                m5910(bytes.length);
                m5913(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e3) {
                throw new gr(e3);
            }
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final void m5916(int i2, int i3) {
        m5901(20);
        m5908(i2, 0);
        m5905(i3);
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m5917(int i2, e0 e0Var, xb2 xb2Var) {
        O(i2, 2);
        m5910(e0Var.mo5014(xb2Var));
        xb2Var.mo8621(e0Var, this.f6816);
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final void m5918(int i2, String str) {
        O(i2, 2);
        m5915(str);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m5919(int i2, long j) {
        m5901(18);
        m5908(i2, 1);
        m5906(j);
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void m5920(long j) {
        m5901(8);
        m5906(j);
    }
}
