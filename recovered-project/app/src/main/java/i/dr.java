package i;

import java.io.IOException;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dr extends fr {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f4564;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f4565;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f4566;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f4567 = Integer.MAX_VALUE;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int f4568;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f4569;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final byte[] f4570;

    public dr(byte[] bArr, int i2, int i3, boolean z) {
        this.f4570 = bArr;
        this.f4566 = i3 + i2;
        this.f4565 = i2;
        this.f4568 = i2;
    }

    public final int O() {
        int i2;
        int i3;
        int i4;
        int i5 = this.f4565;
        int i6 = this.f4566;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f4570;
            byte b = bArr[i5];
            if (b >= 0) {
                this.f4565 = i7;
                return b;
            }
            if (i6 - i7 >= 9) {
                int i8 = i5 + 2;
                int i9 = (bArr[i7] << 7) ^ b;
                if (i9 < 0) {
                    i4 = i9 ^ (-128);
                } else {
                    int i10 = i5 + 3;
                    int i11 = (bArr[i8] << 14) ^ i9;
                    if (i11 >= 0) {
                        i3 = i11 ^ 16256;
                    } else {
                        i2 = i5 + 4;
                        int i12 = i11 ^ (bArr[i10] << 21);
                        if (i12 < 0) {
                            i3 = i12 ^ (-2080896);
                        } else {
                            i10 = i5 + 5;
                            byte b2 = bArr[i2];
                            i3 = (i12 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i2 = i5 + 6;
                                if (bArr[i10] < 0) {
                                    i10 = i5 + 7;
                                    if (bArr[i2] < 0) {
                                        i2 = i5 + 8;
                                        if (bArr[i10] < 0) {
                                            i10 = i5 + 9;
                                            if (bArr[i2] < 0) {
                                                int i13 = i5 + 10;
                                                if (bArr[i10] >= 0) {
                                                    i4 = i3;
                                                    i8 = i13;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i4 = i3;
                        i8 = i2;
                    }
                    i2 = i10;
                    i4 = i3;
                    i8 = i2;
                }
                this.f4565 = i8;
                return i4;
            }
        }
        return (int) m4893();
    }

    @Override // i.fr
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int mo4873() {
        int O = O();
        return (-(O & 1)) ^ (O >>> 1);
    }

    @Override // i.fr
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final long mo4874() {
        long m4899 = m4899();
        return (-(m4899 & 1)) ^ (m4899 >>> 1);
    }

    @Override // i.fr
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final String mo4875() {
        int O = O();
        if (O > 0) {
            int i2 = this.f4566;
            int i3 = this.f4565;
            if (O <= i2 - i3) {
                String str = new String(this.f4570, i3, O, w21.f15531);
                this.f4565 += O;
                return str;
            }
        }
        if (O == 0) {
            return "";
        }
        if (O < 0) {
            throw c31.m3904();
        }
        throw c31.m3903();
    }

    @Override // i.fr
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int mo4876() {
        return O();
    }

    @Override // i.fr
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final long mo4877() {
        return m4899();
    }

    @Override // i.fr
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final long mo4878() {
        return m4898();
    }

    @Override // i.fr
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final float mo4879() {
        return Float.intBitsToFloat(m4900());
    }

    @Override // i.fr
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final long mo4880() {
        return m4898();
    }

    @Override // i.fr
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int mo4881() {
        return m4900();
    }

    @Override // i.fr
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int mo4882(int i2) {
        if (i2 < 0) {
            throw c31.m3904();
        }
        int mo4889 = mo4889() + i2;
        if (mo4889 < 0) {
            throw new IOException("Failed to parse the message.");
        }
        int i3 = this.f4567;
        if (mo4889 > i3) {
            throw c31.m3903();
        }
        this.f4567 = mo4889;
        m4894();
        return i3;
    }

    @Override // i.fr
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean mo4883() {
        return m4899() != 0;
    }

    @Override // i.fr
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo4884(int i2) {
        this.f4567 = i2;
        m4894();
    }

    @Override // i.fr
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int mo4885() {
        return O();
    }

    @Override // i.fr
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final int mo4886() {
        return m4900();
    }

    @Override // i.fr
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final wl mo4887() {
        byte[] bArr;
        int O = O();
        byte[] bArr2 = this.f4570;
        if (O > 0) {
            int i2 = this.f4566;
            int i3 = this.f4565;
            if (O <= i2 - i3) {
                wl m10149 = yl.m10149(bArr2, i3, O);
                this.f4565 += O;
                return m10149;
            }
        }
        if (O == 0) {
            return yl.f16823;
        }
        if (O > 0) {
            int i4 = this.f4566;
            int i5 = this.f4565;
            if (O > i4 - i5) {
                throw c31.m3903();
            }
            int i6 = O + i5;
            this.f4565 = i6;
            bArr = Arrays.copyOfRange(bArr2, i5, i6);
        } else {
            if (O != 0) {
                throw c31.m3904();
            }
            bArr = w21.f15530;
        }
        wl wlVar = yl.f16823;
        return new wl(bArr);
    }

    @Override // i.fr
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final double mo4888() {
        return Double.longBitsToDouble(m4898());
    }

    @Override // i.fr
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int mo4889() {
        return this.f4565 - this.f4568;
    }

    @Override // i.fr
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo4890(int i2) {
        if (this.f4569 != i2) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // i.fr
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean mo4891() {
        return this.f4565 == this.f4566;
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final void m4892(int i2) {
        if (i2 < 0) {
            throw c31.m3904();
        }
        int i3 = this.f4566;
        int i4 = this.f4565;
        if (i2 > i3 - i4) {
            throw c31.m3903();
        }
        this.f4565 = i4 + i2;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final long m4893() {
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            int i3 = this.f4565;
            if (i3 == this.f4566) {
                throw c31.m3903();
            }
            this.f4565 = i3 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i2;
            if ((this.f4570[i3] & 128) == 0) {
                return j;
            }
        }
        throw c31.m3907();
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final void m4894() {
        int i2 = this.f4566 + this.f4564;
        this.f4566 = i2;
        int i3 = i2 - this.f4568;
        int i4 = this.f4567;
        if (i3 <= i4) {
            this.f4564 = 0;
            return;
        }
        int i5 = i3 - i4;
        this.f4564 = i5;
        this.f4566 = i2 - i5;
    }

    @Override // i.fr
    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final long mo4895() {
        return m4899();
    }

    @Override // i.fr
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final boolean mo4896(int i2) {
        int i3;
        int i4 = i2 & 7;
        int i5 = 0;
        if (i4 == 0) {
            int i6 = this.f4566 - this.f4565;
            byte[] bArr = this.f4570;
            if (i6 >= 10) {
                while (i5 < 10) {
                    int i7 = this.f4565;
                    this.f4565 = i7 + 1;
                    if (bArr[i7] < 0) {
                        i5++;
                    }
                }
                throw c31.m3907();
            }
            while (i5 < 10) {
                int i8 = this.f4565;
                if (i8 == this.f4566) {
                    throw c31.m3903();
                }
                this.f4565 = i8 + 1;
                if (bArr[i8] < 0) {
                    i5++;
                }
            }
            throw c31.m3907();
        }
        if (i4 == 1) {
            i3 = 8;
        } else if (i4 == 2) {
            i3 = O();
        } else if (i4 == 3) {
            m5430();
            mo4890(((i2 >>> 3) << 3) | 4);
        } else {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw c31.m3905();
            }
            m4892(4);
        }
        m4892(i3);
        return true;
    }

    @Override // i.fr
    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final int mo4897() {
        return O();
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final long m4898() {
        int i2 = this.f4565;
        if (this.f4566 - i2 < 8) {
            throw c31.m3903();
        }
        this.f4565 = i2 + 8;
        byte[] bArr = this.f4570;
        return ((bArr[i2 + 1] & 255) << 8) | (bArr[i2] & 255) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 24) | ((bArr[i2 + 4] & 255) << 32) | ((bArr[i2 + 5] & 255) << 40) | ((bArr[i2 + 6] & 255) << 48) | ((bArr[i2 + 7] & 255) << 56);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ad, code lost:
    
        if (r3[r1] < 0) goto L43;
     */
    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m4899() {
        int i2;
        long j;
        long j2;
        long j3;
        long j4;
        int i3 = this.f4565;
        int i4 = this.f4566;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f4570;
            byte b = bArr[i3];
            if (b >= 0) {
                this.f4565 = i5;
                return b;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b;
                if (i7 >= 0) {
                    i2 = i3 + 3;
                    int i8 = (bArr[i6] << 14) ^ i7;
                    if (i8 >= 0) {
                        j = i8 ^ 16256;
                    } else {
                        int i9 = i3 + 4;
                        int i10 = i8 ^ (bArr[i2] << 21);
                        if (i10 < 0) {
                            j = i10 ^ (-2080896);
                        } else {
                            long j5 = i10;
                            i6 = i3 + 5;
                            long j6 = j5 ^ (bArr[i9] << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i9 = i3 + 6;
                                long j7 = j6 ^ (bArr[i6] << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i6 = i3 + 7;
                                    j6 = j7 ^ (bArr[i9] << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i9 = i3 + 8;
                                        j7 = j6 ^ (bArr[i6] << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            long j8 = (j7 ^ (bArr[i9] << 56)) ^ 71499008037633920L;
                                            int i11 = j8 < 0 ? i3 + 10 : i3 + 9;
                                            i2 = i11;
                                            j = j8;
                                        }
                                    }
                                }
                                j = j2 ^ j7;
                            }
                            j4 = j3 ^ j6;
                        }
                        i2 = i9;
                    }
                    this.f4565 = i2;
                    return j;
                }
                j4 = i7 ^ (-128);
                i2 = i6;
                j = j4;
                this.f4565 = i2;
                return j;
            }
        }
        return m4893();
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final int m4900() {
        int i2 = this.f4565;
        if (this.f4566 - i2 < 4) {
            throw c31.m3903();
        }
        this.f4565 = i2 + 4;
        byte[] bArr = this.f4570;
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    @Override // i.fr
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final String mo4901() {
        int O = O();
        if (O > 0) {
            int i2 = this.f4566;
            int i3 = this.f4565;
            if (O <= i2 - i3) {
                String mo5629 = p23.f11483.mo5629(this.f4570, i3, O);
                this.f4565 += O;
                return mo5629;
            }
        }
        if (O == 0) {
            return "";
        }
        if (O <= 0) {
            throw c31.m3904();
        }
        throw c31.m3903();
    }

    @Override // i.fr
    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final int mo4902() {
        if (mo4891()) {
            this.f4569 = 0;
            return 0;
        }
        int O = O();
        this.f4569 = O;
        if ((O >>> 3) != 0) {
            return O;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }
}
