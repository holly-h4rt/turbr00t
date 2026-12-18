package i;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sc2 extends xl {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final transient byte[][] f13428;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final transient int[] f13429;

    public sc2(byte[][] bArr, int[] iArr) {
        super(xl.f16322.f16323);
        this.f13428 = bArr;
        this.f13429 = iArr;
    }

    private final Object writeReplace() {
        return m9141();
    }

    @Override // i.xl
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof xl)) {
                return false;
            }
            xl xlVar = (xl) obj;
            if (xlVar.mo9134() != mo9134() || !mo9130(0, xlVar, mo9134())) {
                return false;
            }
        }
        return true;
    }

    @Override // i.xl
    public final int hashCode() {
        int i2 = this.f16324;
        if (i2 != 0) {
            return i2;
        }
        byte[][] bArr = this.f13428;
        int length = bArr.length;
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int[] iArr = this.f13429;
            int i6 = iArr[length + i4];
            int i7 = iArr[i4];
            byte[] bArr2 = bArr[i4];
            int i8 = (i7 - i5) + i6;
            while (i6 < i8) {
                i3 = (i3 * 31) + bArr2[i6];
                i6++;
            }
            i4++;
            i5 = i7;
        }
        this.f16324 = i3;
        return i3;
    }

    @Override // i.xl
    public final String toString() {
        return m9141().toString();
    }

    @Override // i.xl
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final xl mo9126() {
        return m9141().mo9126();
    }

    @Override // i.xl
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void mo9127(zk zkVar, int i2) {
        int m10014 = y21.m10014(this, 0);
        int i3 = 0;
        while (i3 < i2) {
            int[] iArr = this.f13429;
            int i4 = m10014 == 0 ? 0 : iArr[m10014 - 1];
            int i5 = iArr[m10014] - i4;
            byte[][] bArr = this.f13428;
            int i6 = iArr[bArr.length + m10014];
            int min = Math.min(i2, i5 + i4) - i3;
            int i7 = (i3 - i4) + i6;
            pc2 pc2Var = new pc2(bArr[m10014], i7, i7 + min, true);
            pc2 pc2Var2 = zkVar.f17355;
            if (pc2Var2 == null) {
                pc2Var.f11636 = pc2Var;
                pc2Var.f11634 = pc2Var;
                zkVar.f17355 = pc2Var;
            } else {
                pc2 pc2Var3 = pc2Var2.f11636;
                pc2Var3.getClass();
                pc2Var3.m8167(pc2Var);
            }
            i3 += min;
            m10014++;
        }
        zkVar.f17356 += i2;
    }

    @Override // i.xl
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean mo9128(int i2, byte[] bArr, int i3, int i4) {
        bArr.getClass();
        if (i2 < 0 || i2 > mo9134() - i4 || i3 < 0 || i3 > bArr.length - i4) {
            return false;
        }
        int i5 = i4 + i2;
        int m10014 = y21.m10014(this, i2);
        while (i2 < i5) {
            int[] iArr = this.f13429;
            int i6 = m10014 == 0 ? 0 : iArr[m10014 - 1];
            int i7 = iArr[m10014] - i6;
            byte[][] bArr2 = this.f13428;
            int i8 = iArr[bArr2.length + m10014];
            int min = Math.min(i5, i7 + i6) - i2;
            if (!lt2.m6877(bArr2[m10014], (i2 - i6) + i8, i3, bArr, min)) {
                return false;
            }
            i3 += min;
            i2 += min;
            m10014++;
        }
        return true;
    }

    @Override // i.xl
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String mo9129(Charset charset) {
        charset.getClass();
        return m9141().mo9129(charset);
    }

    @Override // i.xl
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final boolean mo9130(int i2, xl xlVar, int i3) {
        xlVar.getClass();
        if (i2 < 0 || i2 > mo9134() - i3) {
            return false;
        }
        int i4 = i3 + i2;
        int m10014 = y21.m10014(this, i2);
        int i5 = 0;
        while (i2 < i4) {
            int[] iArr = this.f13429;
            int i6 = m10014 == 0 ? 0 : iArr[m10014 - 1];
            int i7 = iArr[m10014] - i6;
            byte[][] bArr = this.f13428;
            int i8 = iArr[bArr.length + m10014];
            int min = Math.min(i4, i7 + i6) - i2;
            if (!xlVar.mo9128(i5, bArr[m10014], (i2 - i6) + i8, min)) {
                return false;
            }
            i5 += min;
            i2 += min;
            m10014++;
        }
        return true;
    }

    @Override // i.xl
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final xl mo9131(int i2, int i3) {
        String m5269;
        if (i3 == -1234567890) {
            i3 = mo9134();
        }
        if (i2 < 0) {
            m5269 = f30.m5269(i2, "beginIndex=", " < 0");
        } else {
            if (i3 > mo9134()) {
                StringBuilder m10439 = zw1.m10439(i3, "endIndex=", " > length(");
                m10439.append(mo9134());
                m10439.append(')');
                throw new IllegalArgumentException(m10439.toString().toString());
            }
            int i4 = i3 - i2;
            if (i4 >= 0) {
                if (i2 == 0 && i3 == mo9134()) {
                    return this;
                }
                if (i2 == i3) {
                    return xl.f16322;
                }
                int m10014 = y21.m10014(this, i2);
                int m100142 = y21.m10014(this, i3 - 1);
                byte[][] bArr = this.f13428;
                byte[][] bArr2 = (byte[][]) ja.m6209(m10014, m100142 + 1, bArr);
                int length = bArr2.length;
                int[] iArr = new int[length << 1];
                int[] iArr2 = this.f13429;
                if (m10014 <= m100142) {
                    int i5 = m10014;
                    int i6 = 0;
                    while (true) {
                        iArr[i6] = Math.min(iArr2[i5] - i2, i4);
                        int i7 = i6 + 1;
                        iArr[i6 + length] = iArr2[bArr.length + i5];
                        if (i5 == m100142) {
                            break;
                        }
                        i5++;
                        i6 = i7;
                    }
                }
                iArr[length] = (i2 - (m10014 != 0 ? iArr2[m10014 - 1] : 0)) + iArr[length];
                return new sc2(bArr2, iArr);
            }
            m5269 = vs1.m9735(i3, i2, "endIndex=", " < beginIndex=");
        }
        jk.m6317(m5269);
        return null;
    }

    @Override // i.xl
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String mo9132() {
        return m9141().mo9132();
    }

    @Override // i.xl
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int mo9133(int i2, byte[] bArr) {
        bArr.getClass();
        return m9141().mo9133(i2, bArr);
    }

    @Override // i.xl
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int mo9134() {
        return this.f13429[this.f13428.length - 1];
    }

    @Override // i.xl
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final byte mo9135(int i2) {
        byte[][] bArr = this.f13428;
        int length = bArr.length;
        int[] iArr = this.f13429;
        lt2.m6863(iArr[length - 1], i2, 1L);
        int m10014 = y21.m10014(this, i2);
        return bArr[m10014][(i2 - (m10014 == 0 ? 0 : iArr[m10014 - 1])) + iArr[length + m10014]];
    }

    @Override // i.xl
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final int mo9136(byte[] bArr) {
        bArr.getClass();
        return m9141().mo9136(bArr);
    }

    @Override // i.xl
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final byte[] mo9137() {
        return m9140();
    }

    @Override // i.xl
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String mo9138() {
        throw null;
    }

    @Override // i.xl
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final xl mo9139(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f13428;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int[] iArr = this.f13429;
            int i4 = iArr[length + i2];
            int i5 = iArr[i2];
            messageDigest.update(bArr[i2], i4, i5 - i3);
            i2++;
            i3 = i5;
        }
        byte[] digest = messageDigest.digest();
        digest.getClass();
        return new xl(digest);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final byte[] m9140() {
        byte[] bArr = new byte[mo9134()];
        byte[][] bArr2 = this.f13428;
        int length = bArr2.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.f13429;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = i6 - i3;
            ja.m6214(bArr2[i2], i4, i5, bArr, i5 + i7);
            i4 += i7;
            i2++;
            i3 = i6;
        }
        return bArr;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final xl m9141() {
        return new xl(m9140());
    }
}
