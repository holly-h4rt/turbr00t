package i;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class er extends fr {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f5190;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f5191;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final byte[] f5192;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f5193;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f5194 = Integer.MAX_VALUE;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f5195;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f5196;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final FileInputStream f5197;

    public er(FileInputStream fileInputStream) {
        byte[] bArr = w21.f15530;
        this.f5197 = fileInputStream;
        this.f5192 = new byte[4096];
        this.f5190 = 0;
        this.f5195 = 0;
        this.f5193 = 0;
    }

    public final ArrayList O(int i2) {
        ArrayList arrayList = new ArrayList();
        while (i2 > 0) {
            int min = Math.min(i2, 4096);
            byte[] bArr = new byte[min];
            int i3 = 0;
            while (i3 < min) {
                int read = this.f5197.read(bArr, i3, min - i3);
                if (read == -1) {
                    throw c31.m3903();
                }
                this.f5193 += read;
                i3 += read;
            }
            i2 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    @Override // i.fr
    /* renamed from: ۥۡ۬ۗ */
    public final int mo4873() {
        int m5199 = m5199();
        return (-(m5199 & 1)) ^ (m5199 >>> 1);
    }

    @Override // i.fr
    /* renamed from: ۦۖۖ */
    public final long mo4874() {
        long m5196 = m5196();
        return (-(m5196 & 1)) ^ (m5196 >>> 1);
    }

    @Override // i.fr
    /* renamed from: ۦۖۗ */
    public final String mo4875() {
        String str;
        int m5199 = m5199();
        byte[] bArr = this.f5192;
        if (m5199 > 0) {
            int i2 = this.f5190;
            int i3 = this.f5195;
            if (m5199 <= i2 - i3) {
                str = new String(bArr, i3, m5199, w21.f15531);
                this.f5195 += m5199;
                return str;
            }
        }
        if (m5199 == 0) {
            return "";
        }
        if (m5199 < 0) {
            throw c31.m3904();
        }
        if (m5199 > this.f5190) {
            return new String(m5204(m5199), w21.f15531);
        }
        m5201(m5199);
        str = new String(bArr, this.f5195, m5199, w21.f15531);
        this.f5195 += m5199;
        return str;
    }

    @Override // i.fr
    /* renamed from: ۦۖۘ */
    public final int mo4876() {
        return m5199();
    }

    @Override // i.fr
    /* renamed from: ۦۖۙ */
    public final long mo4877() {
        return m5196();
    }

    @Override // i.fr
    /* renamed from: ۦۖۚ */
    public final long mo4878() {
        return m5198();
    }

    @Override // i.fr
    /* renamed from: ۦۖۛ */
    public final float mo4879() {
        return Float.intBitsToFloat(m5203());
    }

    @Override // i.fr
    /* renamed from: ۦۖۜ */
    public final long mo4880() {
        return m5198();
    }

    @Override // i.fr
    /* renamed from: ۦۖ۟ */
    public final int mo4881() {
        return m5203();
    }

    @Override // i.fr
    /* renamed from: ۦۖ۠ */
    public final int mo4882(int i2) {
        if (i2 < 0) {
            throw c31.m3904();
        }
        int i3 = this.f5193 + this.f5195 + i2;
        if (i3 < 0) {
            throw new IOException("Failed to parse the message.");
        }
        int i4 = this.f5194;
        if (i3 > i4) {
            throw c31.m3903();
        }
        this.f5194 = i3;
        m5200();
        return i4;
    }

    @Override // i.fr
    /* renamed from: ۦۖۡ */
    public final boolean mo4883() {
        return m5196() != 0;
    }

    @Override // i.fr
    /* renamed from: ۦۖۢ */
    public final void mo4884(int i2) {
        this.f5194 = i2;
        m5200();
    }

    @Override // i.fr
    /* renamed from: ۦۖۤ */
    public final int mo4885() {
        return m5199();
    }

    @Override // i.fr
    /* renamed from: ۦۖۥ */
    public final int mo4886() {
        return m5203();
    }

    @Override // i.fr
    /* renamed from: ۦۖۦ */
    public final wl mo4887() {
        int m5199 = m5199();
        int i2 = this.f5190;
        int i3 = this.f5195;
        int i4 = i2 - i3;
        byte[] bArr = this.f5192;
        if (m5199 <= i4 && m5199 > 0) {
            wl m10149 = yl.m10149(bArr, i3, m5199);
            this.f5195 += m5199;
            return m10149;
        }
        if (m5199 == 0) {
            return yl.f16823;
        }
        if (m5199 < 0) {
            throw c31.m3904();
        }
        byte[] m5202 = m5202(m5199);
        if (m5202 != null) {
            return yl.m10149(m5202, 0, m5202.length);
        }
        int i5 = this.f5195;
        int i6 = this.f5190;
        int i7 = i6 - i5;
        this.f5193 += i6;
        this.f5195 = 0;
        this.f5190 = 0;
        ArrayList O = O(m5199 - i7);
        byte[] bArr2 = new byte[m5199];
        System.arraycopy(bArr, i5, bArr2, 0, i7);
        Iterator it = O.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i7, length);
            i7 += length;
        }
        wl wlVar = yl.f16823;
        return new wl(bArr2);
    }

    @Override // i.fr
    /* renamed from: ۦۖۧ */
    public final double mo4888() {
        return Double.longBitsToDouble(m5198());
    }

    @Override // i.fr
    /* renamed from: ۦۖۨ */
    public final int mo4889() {
        return this.f5193 + this.f5195;
    }

    @Override // i.fr
    /* renamed from: ۦۖ۫ */
    public final void mo4890(int i2) {
        if (this.f5196 != i2) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // i.fr
    /* renamed from: ۦۖ۬ */
    public final boolean mo4891() {
        return this.f5195 == this.f5190 && !m5195(1);
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final void m5194(int i2) {
        int i3 = this.f5190;
        int i4 = this.f5195;
        int i5 = i3 - i4;
        if (i2 <= i5 && i2 >= 0) {
            this.f5195 = i4 + i2;
            return;
        }
        FileInputStream fileInputStream = this.f5197;
        if (i2 < 0) {
            throw c31.m3904();
        }
        int i6 = this.f5193;
        int i7 = i6 + i4;
        int i8 = i7 + i2;
        int i9 = this.f5194;
        if (i8 > i9) {
            m5194((i9 - i6) - i4);
            throw c31.m3903();
        }
        this.f5193 = i7;
        this.f5190 = 0;
        this.f5195 = 0;
        while (i5 < i2) {
            long j = i2 - i5;
            try {
                try {
                    long skip = fileInputStream.skip(j);
                    if (skip >= 0 && skip <= j) {
                        if (skip == 0) {
                            break;
                        } else {
                            i5 += (int) skip;
                        }
                    } else {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                    }
                } catch (c31 e) {
                    e.f3549 = true;
                    throw e;
                }
            } finally {
                this.f5193 += i5;
                m5200();
            }
        }
        if (i5 >= i2) {
            return;
        }
        int i10 = this.f5190;
        int i11 = i10 - this.f5195;
        this.f5195 = i10;
        m5201(1);
        while (true) {
            int i12 = i2 - i11;
            int i13 = this.f5190;
            if (i12 <= i13) {
                this.f5195 = i12;
                return;
            } else {
                i11 += i13;
                this.f5195 = i13;
                m5201(1);
            }
        }
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final boolean m5195(int i2) {
        FileInputStream fileInputStream = this.f5197;
        int i3 = this.f5195;
        int i4 = i3 + i2;
        int i5 = this.f5190;
        if (i4 <= i5) {
            jk.m6318(f30.m5269(i2, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i6 = this.f5193;
        if (i2 > (Integer.MAX_VALUE - i6) - i3 || i6 + i3 + i2 > this.f5194) {
            return false;
        }
        byte[] bArr = this.f5192;
        if (i3 > 0) {
            if (i5 > i3) {
                System.arraycopy(bArr, i3, bArr, 0, i5 - i3);
            }
            i6 = this.f5193 + i3;
            this.f5193 = i6;
            i5 = this.f5190 - i3;
            this.f5190 = i5;
            this.f5195 = 0;
        }
        int length = bArr.length;
        try {
            int read = fileInputStream.read(bArr, i5, Math.min(length - i5, (Integer.MAX_VALUE - i6) - i5));
            if (read == 0 || read < -1 || read > length) {
                throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
            }
            if (read <= 0) {
                return false;
            }
            this.f5190 += read;
            m5200();
            if (this.f5190 >= i2) {
                return true;
            }
            return m5195(i2);
        } catch (c31 e) {
            e.f3549 = true;
            throw e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ad, code lost:
    
        if (r3[r1] < 0) goto L43;
     */
    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m5196() {
        int i2;
        long j;
        long j2;
        long j3;
        long j4;
        int i3 = this.f5195;
        int i4 = this.f5190;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f5192;
            byte b = bArr[i3];
            if (b >= 0) {
                this.f5195 = i5;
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
                    this.f5195 = i2;
                    return j;
                }
                j4 = i7 ^ (-128);
                i2 = i6;
                j = j4;
                this.f5195 = i2;
                return j;
            }
        }
        return m5197();
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final long m5197() {
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            if (this.f5195 == this.f5190) {
                m5201(1);
            }
            int i3 = this.f5195;
            this.f5195 = i3 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i2;
            if ((this.f5192[i3] & 128) == 0) {
                return j;
            }
        }
        throw c31.m3907();
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final long m5198() {
        int i2 = this.f5195;
        if (this.f5190 - i2 < 8) {
            m5201(8);
            i2 = this.f5195;
        }
        this.f5195 = i2 + 8;
        byte[] bArr = this.f5192;
        return ((bArr[i2 + 1] & 255) << 8) | (bArr[i2] & 255) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 24) | ((bArr[i2 + 4] & 255) << 32) | ((bArr[i2 + 5] & 255) << 40) | ((bArr[i2 + 6] & 255) << 48) | ((bArr[i2 + 7] & 255) << 56);
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final int m5199() {
        int i2;
        int i3;
        int i4;
        int i5 = this.f5195;
        int i6 = this.f5190;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f5192;
            byte b = bArr[i5];
            if (b >= 0) {
                this.f5195 = i7;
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
                this.f5195 = i8;
                return i4;
            }
        }
        return (int) m5197();
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final void m5200() {
        int i2 = this.f5190 + this.f5191;
        this.f5190 = i2;
        int i3 = this.f5193 + i2;
        int i4 = this.f5194;
        if (i3 <= i4) {
            this.f5191 = 0;
            return;
        }
        int i5 = i3 - i4;
        this.f5191 = i5;
        this.f5190 = i2 - i5;
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final void m5201(int i2) {
        if (m5195(i2)) {
            return;
        }
        if (i2 <= (Integer.MAX_VALUE - this.f5193) - this.f5195) {
            throw c31.m3903();
        }
        throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    @Override // i.fr
    /* renamed from: ۦۗۡ */
    public final long mo4895() {
        return m5196();
    }

    @Override // i.fr
    /* renamed from: ۦۗۢ */
    public final boolean mo4896(int i2) {
        int i3;
        int i4 = i2 & 7;
        int i5 = 0;
        if (i4 == 0) {
            int i6 = this.f5190 - this.f5195;
            byte[] bArr = this.f5192;
            if (i6 >= 10) {
                while (i5 < 10) {
                    int i7 = this.f5195;
                    this.f5195 = i7 + 1;
                    if (bArr[i7] < 0) {
                        i5++;
                    }
                }
                throw c31.m3907();
            }
            while (i5 < 10) {
                if (this.f5195 == this.f5190) {
                    m5201(1);
                }
                int i8 = this.f5195;
                this.f5195 = i8 + 1;
                if (bArr[i8] < 0) {
                    i5++;
                }
            }
            throw c31.m3907();
        }
        if (i4 == 1) {
            i3 = 8;
        } else if (i4 == 2) {
            i3 = m5199();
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
            m5194(4);
        }
        m5194(i3);
        return true;
    }

    @Override // i.fr
    /* renamed from: ۦۗۤ */
    public final int mo4897() {
        return m5199();
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final byte[] m5202(int i2) {
        if (i2 == 0) {
            return w21.f15530;
        }
        if (i2 < 0) {
            throw c31.m3904();
        }
        int i3 = this.f5193;
        int i4 = this.f5195;
        int i5 = i3 + i4 + i2;
        if (i5 - Integer.MAX_VALUE > 0) {
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i6 = this.f5194;
        if (i5 > i6) {
            m5194((i6 - i3) - i4);
            throw c31.m3903();
        }
        int i7 = this.f5190 - i4;
        int i8 = i2 - i7;
        FileInputStream fileInputStream = this.f5197;
        if (i8 >= 4096) {
            try {
                if (i8 > fileInputStream.available()) {
                    return null;
                }
            } catch (c31 e) {
                e.f3549 = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.f5192, this.f5195, bArr, 0, i7);
        this.f5193 += this.f5190;
        this.f5195 = 0;
        this.f5190 = 0;
        while (i7 < i2) {
            int read = fileInputStream.read(bArr, i7, i2 - i7);
            if (read == -1) {
                throw c31.m3903();
            }
            this.f5193 += read;
            i7 += read;
        }
        return bArr;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final int m5203() {
        int i2 = this.f5195;
        if (this.f5190 - i2 < 4) {
            m5201(4);
            i2 = this.f5195;
        }
        this.f5195 = i2 + 4;
        byte[] bArr = this.f5192;
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final byte[] m5204(int i2) {
        byte[] m5202 = m5202(i2);
        if (m5202 != null) {
            return m5202;
        }
        int i3 = this.f5195;
        int i4 = this.f5190;
        int i5 = i4 - i3;
        this.f5193 += i4;
        this.f5195 = 0;
        this.f5190 = 0;
        ArrayList O = O(i2 - i5);
        byte[] bArr = new byte[i2];
        System.arraycopy(this.f5192, i3, bArr, 0, i5);
        Iterator it = O.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i5, length);
            i5 += length;
        }
        return bArr;
    }

    @Override // i.fr
    /* renamed from: ۦۗ۫ */
    public final String mo4901() {
        int m5199 = m5199();
        int i2 = this.f5195;
        int i3 = this.f5190;
        int i4 = i3 - i2;
        byte[] bArr = this.f5192;
        if (m5199 <= i4 && m5199 > 0) {
            this.f5195 = i2 + m5199;
        } else {
            if (m5199 == 0) {
                return "";
            }
            if (m5199 < 0) {
                throw c31.m3904();
            }
            i2 = 0;
            if (m5199 <= i3) {
                m5201(m5199);
                this.f5195 = m5199;
            } else {
                bArr = m5204(m5199);
            }
        }
        return p23.f11483.mo5629(bArr, i2, m5199);
    }

    @Override // i.fr
    /* renamed from: ۦۗ۬ */
    public final int mo4902() {
        if (mo4891()) {
            this.f5196 = 0;
            return 0;
        }
        int m5199 = m5199();
        this.f5196 = m5199;
        if ((m5199 >>> 3) != 0) {
            return m5199;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }
}
