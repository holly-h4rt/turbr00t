package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q9 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final byte[] f12124;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f12125;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f12126;

    public q9(int i2) {
        this.f12125 = i2;
        if (i2 != 2) {
            this.f12124 = new byte[24];
        } else {
            this.f12124 = new byte[15];
        }
    }

    public q9(byte[] bArr) {
        this.f12125 = 0;
        this.f12124 = bArr;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static long m8374(long j, long j2, long j3) {
        long m5048 = ((j * j3) >>> 1) + e10.m5048(j2, j3);
        return (e10.m5048(j, j3) + (m5048 >>> 63)) | (((m5048 & Long.MAX_VALUE) + Long.MAX_VALUE) >>> 63);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static int m8375(long j, long j2) {
        long m5048 = e10.m5048(j, j2);
        return (int) ((((m5048 & 4294967295L) + 4294967295L) >>> 32) | (m5048 >>> 31));
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public void m8376(int i2, int i3, int i4) {
        int i5;
        long j;
        long j2;
        int i6;
        int i7 = i3 & 1;
        long j3 = i3 << 2;
        long j4 = j3 + 2;
        if ((i3 != 8388608) || (i2 == -149)) {
            j = j3 - 2;
            i5 = 1;
            j2 = i2 * 661971961083L;
        } else {
            i5 = 1;
            j = j3 - 1;
            j2 = (i2 * 661971961083L) - 274743187321L;
        }
        int i8 = (int) (j2 >> 41);
        int i9 = ((int) (((-i8) * 913124641741L) >> 38)) + i2 + 33;
        long j5 = e10.f4785[(i8 + 324) << i5] + 1;
        int m8375 = m8375(j5, j3 << i9);
        int m83752 = m8375(j5, j << i9);
        int m83753 = m8375(j5, j4 << i9);
        int i10 = m8375 >> 2;
        if (i10 >= 100) {
            int i11 = ((int) ((i10 * 1717986919) >>> 34)) * 10;
            int i12 = i11 + 10;
            int i13 = m83752 + i7 <= (i11 << 2) ? i5 : 0;
            if (i13 != ((i12 << 2) + i7 <= m83753 ? i5 : 0)) {
                if (i13 == 0) {
                    i11 = i12;
                }
                m8378(i11, i8);
                return;
            }
        }
        int i14 = i10 + 1;
        int i15 = m83752 + i7 <= (i10 << 2) ? i5 : 0;
        if (i15 == ((i14 << 2) + i7 <= m83753 ? i5 : 0) ? !((i6 = m8375 - ((i10 + i14) << i5)) < 0 || (i6 == 0 && (i10 & 1) == 0)) : i15 == 0) {
            i10 = i14;
        }
        m8378(i10, i8 + i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cb, code lost:
    
        if (r6 != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00de, code lost:
    
        if ((1 & r13) != 0) goto L45;
     */
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m8377(int i2, int i3, long j) {
        int i4;
        char c;
        long j2;
        long j3;
        int i5 = ((int) j) & 1;
        long j4 = j << 2;
        long j5 = j4 + 2;
        if ((j != 4503599627370496L) || (i2 == -1074)) {
            j2 = j4 - 2;
            i4 = 1;
            c = 2;
            j3 = i2 * 661971961083L;
        } else {
            i4 = 1;
            c = 2;
            j2 = j4 - 1;
            j3 = (i2 * 661971961083L) - 274743187321L;
        }
        int i6 = (int) (j3 >> 41);
        int i7 = ((int) (((-i6) * 913124641741L) >> 38)) + i2 + 2;
        long[] jArr = e10.f4785;
        int i8 = (i6 + 324) << i4;
        long j6 = jArr[i8];
        long j7 = jArr[i8 | i4];
        long m8374 = m8374(j6, j7, j4 << i7);
        long m83742 = m8374(j6, j7, j2 << i7);
        long m83743 = m8374(j6, j7, j5 << i7);
        long j8 = m8374 >> c;
        int i9 = i4;
        if (j8 >= 100) {
            long m5048 = e10.m5048(j8, 1844674407370955168L) * 10;
            long j9 = m5048 + 10;
            long j10 = i5;
            int i10 = m83742 + j10 <= (m5048 << c) ? i9 : 0;
            if (i10 != ((j9 << c) + j10 <= m83743 ? i9 : 0)) {
                m8379(i6, i10 != 0 ? m5048 : j9);
                return;
            }
        }
        long j11 = j8 + 1;
        long j12 = i5;
        int i11 = m83742 + j12 <= (j8 << c) ? i9 : 0;
        if (i11 == ((j11 << c) + j12 <= m83743 ? i9 : 0)) {
            long j13 = m8374 - ((j8 + j11) << i9);
            if (j13 >= 0) {
                if (j13 == 0) {
                }
                j8 = j11;
            }
            m8379(i6 + i3, j8);
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public void m8378(int i2, int i3) {
        int numberOfLeadingZeros = (int) (((32 - Integer.numberOfLeadingZeros(i2)) * 661971961083L) >> 41);
        long j = i2;
        long[] jArr = e10.f4787;
        if (j >= jArr[numberOfLeadingZeros]) {
            numberOfLeadingZeros++;
        }
        int i4 = (int) (j * jArr[9 - numberOfLeadingZeros]);
        int i5 = i3 + numberOfLeadingZeros;
        int i6 = (int) ((i4 * 1441151881) >>> 57);
        int i7 = i4 - (100000000 * i6);
        int i8 = 1;
        if (i5 > 0 && i5 <= 7) {
            m8387(i6);
            int m5048 = ((int) (e10.m5048((i7 + 1) << 28, 193428131138340668L) >>> 20)) - 1;
            while (i8 < i5) {
                int i9 = m5048 * 10;
                m8387(i9 >>> 28);
                m5048 = i9 & 268435455;
                i8++;
            }
            m8386(46);
            while (i8 <= 8) {
                int i10 = m5048 * 10;
                m8387(i10 >>> 28);
                m5048 = i10 & 268435455;
                i8++;
            }
        } else {
            if (-3 >= i5 || i5 > 0) {
                m8387(i6);
                m8386(46);
                m8385(i7);
                m8384();
                int i11 = i5 - 1;
                m8386(69);
                if (i11 < 0) {
                    m8386(45);
                    i11 = -i11;
                }
                if (i11 >= 10) {
                    int i12 = (i11 * 103) >>> 10;
                    m8387(i12);
                    i11 -= i12 * 10;
                }
                m8387(i11);
                return;
            }
            m8387(0);
            m8386(46);
            while (i5 < 0) {
                m8387(0);
                i5++;
            }
            m8387(i6);
            m8385(i7);
        }
        m8384();
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public void m8379(int i2, long j) {
        int numberOfLeadingZeros = (int) (((64 - Long.numberOfLeadingZeros(j)) * 661971961083L) >> 41);
        long[] jArr = e10.f4787;
        if (j >= jArr[numberOfLeadingZeros]) {
            numberOfLeadingZeros++;
        }
        long j2 = j * jArr[17 - numberOfLeadingZeros];
        int i3 = i2 + numberOfLeadingZeros;
        long m5048 = e10.m5048(j2, 193428131138340668L) >>> 20;
        int i4 = (int) (j2 - (100000000 * m5048));
        int i5 = (int) ((1441151881 * m5048) >>> 57);
        int i6 = (int) (m5048 - (100000000 * i5));
        int i7 = 1;
        if (i3 > 0 && i3 <= 7) {
            m8387(i5);
            int m50482 = ((int) (e10.m5048((i6 + 1) << 28, 193428131138340668L) >>> 20)) - 1;
            while (i7 < i3) {
                int i8 = m50482 * 10;
                m8387(i8 >>> 28);
                m50482 = i8 & 268435455;
                i7++;
            }
            m8386(46);
            while (i7 <= 8) {
                int i9 = m50482 * 10;
                m8387(i9 >>> 28);
                m50482 = i9 & 268435455;
                i7++;
            }
        } else {
            if (-3 >= i3 || i3 > 0) {
                m8387(i5);
                m8386(46);
                m8385(i6);
                m8382(i4);
                int i10 = i3 - 1;
                m8386(69);
                if (i10 < 0) {
                    m8386(45);
                    i10 = -i10;
                }
                if (i10 >= 10) {
                    if (i10 >= 100) {
                        int i11 = (i10 * 1311) >>> 17;
                        m8387(i11);
                        i10 -= i11 * 100;
                    }
                    int i12 = (i10 * 103) >>> 10;
                    m8387(i12);
                    i10 -= i12 * 10;
                }
                m8387(i10);
                return;
            }
            m8387(0);
            m8386(46);
            while (i3 < 0) {
                m8387(0);
                i3++;
            }
            m8387(i5);
            m8385(i6);
        }
        m8382(i4);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int m8380(int i2) {
        byte[] bArr = this.f12124;
        if (i2 < 0 || i2 > 24 || m8381() < i2) {
            this.f12126 = bArr.length << 3;
            return -1;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = this.f12126;
            i3 = (i3 << 1) | ((bArr[i5 >> 3] >> (7 - (i5 & 7))) & 1);
            this.f12126 = i5 + 1;
        }
        return i3;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int m8381() {
        return (this.f12124.length << 3) - this.f12126;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public void m8382(int i2) {
        int i3;
        byte b;
        if (i2 != 0) {
            m8385(i2);
        }
        while (true) {
            i3 = this.f12126;
            b = this.f12124[i3];
            if (b != 48) {
                break;
            } else {
                this.f12126 = i3 - 1;
            }
        }
        if (b == 46) {
            this.f12126 = i3 + 1;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean m8383(int i2) {
        if (i2 < 0 || m8381() < i2) {
            this.f12126 = this.f12124.length << 3;
            return false;
        }
        this.f12126 += i2;
        return true;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void m8384() {
        int i2;
        byte b;
        while (true) {
            i2 = this.f12126;
            b = this.f12124[i2];
            if (b != 48) {
                break;
            } else {
                this.f12126 = i2 - 1;
            }
        }
        if (b == 46) {
            this.f12126 = i2 + 1;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m8385(int i2) {
        int i3 = i2 + 1;
        int i4 = 0;
        if (this.f12125 != 1) {
            int m5048 = ((int) (e10.m5048(i3 << 28, 193428131138340668L) >>> 20)) - 1;
            while (i4 < 8) {
                int i5 = m5048 * 10;
                m8387(i5 >>> 28);
                m5048 = i5 & 268435455;
                i4++;
            }
            return;
        }
        int m50482 = ((int) (e10.m5048(i3 << 28, 193428131138340668L) >>> 20)) - 1;
        while (i4 < 8) {
            int i6 = m50482 * 10;
            m8387(i6 >>> 28);
            m50482 = i6 & 268435455;
            i4++;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m8386(int i2) {
        int i3 = this.f12125;
        byte[] bArr = this.f12124;
        int i4 = this.f12126 + 1;
        this.f12126 = i4;
        byte b = (byte) i2;
        if (i3 != 1) {
            bArr[i4] = b;
        } else {
            bArr[i4] = b;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public void m8387(int i2) {
        int i3 = this.f12125;
        byte[] bArr = this.f12124;
        int i4 = this.f12126 + 1;
        this.f12126 = i4;
        byte b = (byte) (i2 + 48);
        if (i3 != 1) {
            bArr[i4] = b;
        } else {
            bArr[i4] = b;
        }
    }
}
