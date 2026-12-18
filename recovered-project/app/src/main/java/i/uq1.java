package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class uq1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String f14810 = String.valueOf(Integer.MIN_VALUE);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final String f14809 = String.valueOf(Long.MIN_VALUE);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final int[] f14811 = new int[1000];

    static {
        int i2 = 0;
        for (int i3 = 0; i3 < 10; i3++) {
            for (int i4 = 0; i4 < 10; i4++) {
                int i5 = 0;
                while (i5 < 10) {
                    f14811[i2] = ((i3 + 48) << 16) | ((i4 + 48) << 8) | (i5 + 48);
                    i5++;
                    i2++;
                }
            }
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static String m9519(double d, boolean z) {
        if (!z) {
            return Double.toString(d);
        }
        q9 q9Var = new q9(1);
        long doubleToRawLongBits = Double.doubleToRawLongBits(d);
        long j = 4503599627370495L & doubleToRawLongBits;
        int i2 = ((int) (doubleToRawLongBits >>> 52)) & 2047;
        if (i2 >= 2047) {
            return j != 0 ? "NaN" : doubleToRawLongBits > 0 ? "Infinity" : "-Infinity";
        }
        q9Var.f12126 = -1;
        if (doubleToRawLongBits < 0) {
            q9Var.m8386(45);
        }
        if (i2 != 0) {
            int i3 = 1075 - i2;
            long j2 = j | 4503599627370496L;
            if ((i3 > 0) & (i3 < 53)) {
                long j3 = j2 >> i3;
                if ((j3 << i3) == j2) {
                    q9Var.m8379(0, j3);
                }
            }
            q9Var.m8377(-i3, 0, j2);
        } else {
            if (j == 0) {
                return doubleToRawLongBits == 0 ? "0.0" : "-0.0";
            }
            if (j < 3) {
                q9Var.m8377(-1074, -1, j * 10);
            } else {
                q9Var.m8377(-1074, 0, j);
            }
        }
        return new String(q9Var.f12124, 0, 0, q9Var.f12126 + 1);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static String m9520(float f, boolean z) {
        if (!z) {
            return Float.toString(f);
        }
        q9 q9Var = new q9(2);
        int floatToRawIntBits = Float.floatToRawIntBits(f);
        int i2 = 8388607 & floatToRawIntBits;
        int i3 = (floatToRawIntBits >>> 23) & 255;
        if (i3 >= 255) {
            return i2 != 0 ? "NaN" : floatToRawIntBits > 0 ? "Infinity" : "-Infinity";
        }
        q9Var.f12126 = -1;
        if (floatToRawIntBits < 0) {
            q9Var.m8386(45);
        }
        if (i3 != 0) {
            int i4 = 150 - i3;
            int i5 = i2 | 8388608;
            if ((i4 > 0) & (i4 < 24)) {
                int i6 = i5 >> i4;
                if ((i6 << i4) == i5) {
                    q9Var.m8378(i6, 0);
                }
            }
            q9Var.m8376(-i4, i5, 0);
        } else {
            if (i2 == 0) {
                return floatToRawIntBits == 0 ? "0.0" : "-0.0";
            }
            if (i2 < 8) {
                q9Var.m8376(-149, i2 * 10, -1);
            } else {
                q9Var.m8376(-149, i2, 0);
            }
        }
        return new String(q9Var.f12124, 0, 0, q9Var.f12126 + 1);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static int m9521(byte[] bArr, int i2, int i3) {
        int i4 = i2 / 1000;
        int i5 = i2 - (i4 * 1000);
        int i6 = i4 / 1000;
        int i7 = i4 - (i6 * 1000);
        int[] iArr = f14811;
        int i8 = iArr[i6];
        bArr[i3] = (byte) (i8 >> 16);
        bArr[i3 + 1] = (byte) (i8 >> 8);
        bArr[i3 + 2] = (byte) i8;
        int i9 = iArr[i7];
        bArr[i3 + 3] = (byte) (i9 >> 16);
        bArr[i3 + 4] = (byte) (i9 >> 8);
        bArr[i3 + 5] = (byte) i9;
        int i10 = iArr[i5];
        bArr[i3 + 6] = (byte) (i10 >> 16);
        int i11 = i3 + 8;
        bArr[i3 + 7] = (byte) (i10 >> 8);
        int i12 = i3 + 9;
        bArr[i11] = (byte) i10;
        return i12;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static int m9522(char[] cArr, int i2, int i3) {
        int i4 = i2 / 1000;
        int i5 = i2 - (i4 * 1000);
        int i6 = i4 / 1000;
        int[] iArr = f14811;
        int i7 = iArr[i6];
        cArr[i3] = (char) (i7 >> 16);
        cArr[i3 + 1] = (char) ((i7 >> 8) & 127);
        cArr[i3 + 2] = (char) (i7 & 127);
        int i8 = iArr[i4 - (i6 * 1000)];
        cArr[i3 + 3] = (char) (i8 >> 16);
        cArr[i3 + 4] = (char) ((i8 >> 8) & 127);
        cArr[i3 + 5] = (char) (i8 & 127);
        int i9 = iArr[i5];
        cArr[i3 + 6] = (char) (i9 >> 16);
        int i10 = i3 + 8;
        cArr[i3 + 7] = (char) ((i9 >> 8) & 127);
        int i11 = i3 + 9;
        cArr[i10] = (char) (i9 & 127);
        return i11;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static int m9523(char[] cArr, int i2, int i3) {
        int i4 = f14811[i2];
        if (i2 > 9) {
            if (i2 > 99) {
                cArr[i3] = (char) (i4 >> 16);
                i3++;
            }
            cArr[i3] = (char) ((i4 >> 8) & 127);
            i3++;
        }
        int i5 = i3 + 1;
        cArr[i3] = (char) (i4 & 127);
        return i5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0037, code lost:
    
        if (r6 <= 2147483647L) goto L14;
     */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m9524(long j, int i2, byte[] bArr) {
        int m9521;
        if (j < 0) {
            if (j <= -2147483648L) {
                if (j == Long.MIN_VALUE) {
                    String str = f14809;
                    int length = str.length();
                    int i3 = 0;
                    while (i3 < length) {
                        bArr[i2] = (byte) str.charAt(i3);
                        i3++;
                        i2++;
                    }
                    return i2;
                }
                bArr[i2] = 45;
                j = -j;
                i2++;
                long j2 = j / 1000000000;
                long j3 = j - (j2 * 1000000000);
                if (j2 < 1000000000) {
                    int i4 = (int) j2;
                    int[] iArr = f14811;
                    if (i4 >= 1000000) {
                        int i5 = i4 / 1000;
                        int i6 = i4 - (i5 * 1000);
                        int i7 = i5 / 1000;
                        int m9530 = m9530(bArr, i7, i2);
                        int i8 = iArr[i5 - (i7 * 1000)];
                        bArr[m9530] = (byte) (i8 >> 16);
                        bArr[m9530 + 1] = (byte) (i8 >> 8);
                        bArr[m9530 + 2] = (byte) i8;
                        int i9 = iArr[i6];
                        bArr[m9530 + 3] = (byte) (i9 >> 16);
                        int i10 = m9530 + 5;
                        bArr[m9530 + 4] = (byte) (i9 >> 8);
                        m9521 = m9530 + 6;
                        bArr[i10] = (byte) i9;
                    } else if (i4 < 1000) {
                        m9521 = m9530(bArr, i4, i2);
                    } else {
                        int i11 = i4 / 1000;
                        int i12 = i4 - (i11 * 1000);
                        int i13 = iArr[i11];
                        if (i11 > 9) {
                            if (i11 > 99) {
                                bArr[i2] = (byte) (i13 >> 16);
                                i2++;
                            }
                            bArr[i2] = (byte) (i13 >> 8);
                            i2++;
                        }
                        bArr[i2] = (byte) i13;
                        int i14 = iArr[i12];
                        bArr[i2 + 1] = (byte) (i14 >> 16);
                        int i15 = i2 + 3;
                        bArr[i2 + 2] = (byte) (i14 >> 8);
                        m9521 = i2 + 4;
                        bArr[i15] = (byte) i14;
                    }
                } else {
                    long j4 = j2 / 1000000000;
                    int m95302 = m9530(bArr, (int) j4, i2);
                    m9521 = m9521(bArr, (int) (j2 - (1000000000 * j4)), m95302);
                }
                return m9521(bArr, (int) j3, m9521);
            }
            return m9526(bArr, (int) j, i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x002d, code lost:
    
        if (r6 <= 2147483647L) goto L13;
     */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m9525(long j, char[] cArr, int i2) {
        int m9522;
        if (j < 0) {
            if (j <= -2147483648L) {
                if (j == Long.MIN_VALUE) {
                    String str = f14809;
                    int length = str.length();
                    str.getChars(0, length, cArr, i2);
                    return length + i2;
                }
                cArr[i2] = '-';
                j = -j;
                i2++;
                long j2 = j / 1000000000;
                long j3 = j - (j2 * 1000000000);
                if (j2 < 1000000000) {
                    int i3 = (int) j2;
                    int[] iArr = f14811;
                    if (i3 >= 1000000) {
                        int i4 = i3 / 1000;
                        int i5 = i3 - (i4 * 1000);
                        int i6 = i4 / 1000;
                        int m9523 = m9523(cArr, i6, i2);
                        int i7 = iArr[i4 - (i6 * 1000)];
                        cArr[m9523] = (char) (i7 >> 16);
                        cArr[m9523 + 1] = (char) ((i7 >> 8) & 127);
                        cArr[m9523 + 2] = (char) (i7 & 127);
                        int i8 = iArr[i5];
                        cArr[m9523 + 3] = (char) (i8 >> 16);
                        int i9 = m9523 + 5;
                        cArr[m9523 + 4] = (char) ((i8 >> 8) & 127);
                        m9522 = m9523 + 6;
                        cArr[i9] = (char) (i8 & 127);
                    } else if (i3 < 1000) {
                        m9522 = m9523(cArr, i3, i2);
                    } else {
                        int i10 = i3 / 1000;
                        int i11 = i3 - (i10 * 1000);
                        int i12 = iArr[i10];
                        if (i10 > 9) {
                            if (i10 > 99) {
                                cArr[i2] = (char) (i12 >> 16);
                                i2++;
                            }
                            cArr[i2] = (char) ((i12 >> 8) & 127);
                            i2++;
                        }
                        cArr[i2] = (char) (i12 & 127);
                        int i13 = iArr[i11];
                        cArr[i2 + 1] = (char) (i13 >> 16);
                        int i14 = i2 + 3;
                        cArr[i2 + 2] = (char) ((i13 >> 8) & 127);
                        m9522 = i2 + 4;
                        cArr[i14] = (char) (i13 & 127);
                    }
                } else {
                    long j4 = j2 / 1000000000;
                    int m95232 = m9523(cArr, (int) j4, i2);
                    m9522 = m9522(cArr, (int) (j2 - (1000000000 * j4)), m95232);
                }
                return m9522(cArr, (int) j3, m9522);
            }
            return m9527(cArr, (int) j, i2);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m9526(byte[] bArr, int i2, int i3) {
        int i4;
        int m9529;
        int i5;
        if (i2 < 0) {
            if (i2 == Integer.MIN_VALUE) {
                String str = f14810;
                int length = str.length();
                int i6 = 0;
                while (i6 < length) {
                    bArr[i3] = (byte) str.charAt(i6);
                    i6++;
                    i3++;
                }
                return i3;
            }
            bArr[i3] = 45;
            i2 = -i2;
            i3++;
        }
        if (i2 < 1000000) {
            if (i2 < 1000) {
                if (i2 >= 10) {
                    return m9530(bArr, i2, i3);
                }
                int i7 = i3 + 1;
                bArr[i3] = (byte) (i2 + 48);
                return i7;
            }
            int i8 = i2 / 1000;
            i4 = i2 - (i8 * 1000);
            m9529 = m9530(bArr, i8, i3);
        } else {
            if (i2 >= 1000000000) {
                int i9 = i2 - 1000000000;
                if (i9 >= 1000000000) {
                    i9 = i2 - 2000000000;
                    i5 = i3 + 1;
                    bArr[i3] = 50;
                } else {
                    i5 = i3 + 1;
                    bArr[i3] = 49;
                }
                return m9521(bArr, i9, i5);
            }
            int i10 = i2 / 1000;
            i4 = i2 - (i10 * 1000);
            int i11 = i10 / 1000;
            m9529 = m9529(bArr, i10 - (i11 * 1000), m9530(bArr, i11, i3));
        }
        return m9529(bArr, i4, m9529);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static int m9527(char[] cArr, int i2, int i3) {
        int i4;
        int m9528;
        int i5;
        if (i2 < 0) {
            if (i2 == Integer.MIN_VALUE) {
                String str = f14810;
                int length = str.length();
                str.getChars(0, length, cArr, i3);
                return length + i3;
            }
            cArr[i3] = '-';
            i2 = -i2;
            i3++;
        }
        if (i2 < 1000000) {
            if (i2 < 1000) {
                if (i2 >= 10) {
                    return m9523(cArr, i2, i3);
                }
                cArr[i3] = (char) (i2 + 48);
                return i3 + 1;
            }
            int i6 = i2 / 1000;
            i4 = i2 - (i6 * 1000);
            m9528 = m9523(cArr, i6, i3);
        } else {
            if (i2 >= 1000000000) {
                int i7 = i2 - 1000000000;
                if (i7 >= 1000000000) {
                    i7 = i2 - 2000000000;
                    i5 = i3 + 1;
                    cArr[i3] = '2';
                } else {
                    i5 = i3 + 1;
                    cArr[i3] = '1';
                }
                return m9522(cArr, i7, i5);
            }
            int i8 = i2 / 1000;
            i4 = i2 - (i8 * 1000);
            int i9 = i8 / 1000;
            m9528 = m9528(cArr, i8 - (i9 * 1000), m9523(cArr, i9, i3));
        }
        return m9528(cArr, i4, m9528);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m9528(char[] cArr, int i2, int i3) {
        int i4 = f14811[i2];
        cArr[i3] = (char) (i4 >> 16);
        int i5 = i3 + 2;
        cArr[i3 + 1] = (char) ((i4 >> 8) & 127);
        int i6 = i3 + 3;
        cArr[i5] = (char) (i4 & 127);
        return i6;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int m9529(byte[] bArr, int i2, int i3) {
        int i4 = f14811[i2];
        bArr[i3] = (byte) (i4 >> 16);
        int i5 = i3 + 2;
        bArr[i3 + 1] = (byte) (i4 >> 8);
        int i6 = i3 + 3;
        bArr[i5] = (byte) i4;
        return i6;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static int m9530(byte[] bArr, int i2, int i3) {
        int i4 = f14811[i2];
        if (i2 > 9) {
            if (i2 > 99) {
                bArr[i3] = (byte) (i4 >> 16);
                i3++;
            }
            bArr[i3] = (byte) (i4 >> 8);
            i3++;
        }
        int i5 = i3 + 1;
        bArr[i3] = (byte) i4;
        return i5;
    }
}
