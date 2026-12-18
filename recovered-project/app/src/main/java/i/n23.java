package i;

import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n23 extends gi {

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ int f9971;

    public /* synthetic */ n23(int i2) {
        this.f9971 = i2;
    }

    @Override // i.gi
    /* renamed from: ۥۡ۬ۗ */
    public final String mo5629(byte[] bArr, int i2, int i3) {
        if (this.f9971 == 0) {
            int length = bArr.length;
            if ((i2 | i3 | ((length - i2) - i3)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i2), Integer.valueOf(i3)));
            }
            int i4 = i2 + i3;
            char[] cArr = new char[i3];
            int i5 = 0;
            while (i2 < i4) {
                byte b = bArr[i2];
                if (b < 0) {
                    break;
                }
                i2++;
                cArr[i5] = (char) b;
                i5++;
            }
            while (i2 < i4) {
                int i6 = i2 + 1;
                byte b2 = bArr[i2];
                if (b2 >= 0) {
                    int i7 = i5 + 1;
                    cArr[i5] = (char) b2;
                    while (i6 < i4) {
                        byte b3 = bArr[i6];
                        if (b3 < 0) {
                            break;
                        }
                        i6++;
                        cArr[i7] = (char) b3;
                        i7++;
                    }
                    i5 = i7;
                    i2 = i6;
                } else if (b2 < -32) {
                    if (i6 < i4) {
                        i2 += 2;
                        byte b4 = bArr[i6];
                        int i8 = i5 + 1;
                        if (b2 >= -62 && !b23.m3643(b4)) {
                            cArr[i5] = (char) ((b4 & 63) | ((b2 & 31) << 6));
                            i5 = i8;
                        }
                    }
                } else if (b2 < -16) {
                    if (i6 < i4 - 1) {
                        int i9 = i2 + 2;
                        byte b5 = bArr[i6];
                        i2 += 3;
                        byte b6 = bArr[i9];
                        int i10 = i5 + 1;
                        if (!b23.m3643(b5) && ((b2 != -32 || b5 >= -96) && ((b2 != -19 || b5 < -96) && !b23.m3643(b6)))) {
                            cArr[i5] = (char) (((b5 & 63) << 6) | ((b2 & 15) << 12) | (b6 & 63));
                            i5 = i10;
                        }
                    }
                } else if (i6 < i4 - 2) {
                    byte b7 = bArr[i6];
                    int i11 = i2 + 3;
                    byte b8 = bArr[i2 + 2];
                    i2 += 4;
                    byte b9 = bArr[i11];
                    int i12 = i5 + 1;
                    if (!b23.m3643(b7)) {
                        if ((((b7 + 112) + (b2 << 28)) >> 30) == 0 && !b23.m3643(b8) && !b23.m3643(b9)) {
                            int i13 = ((b7 & 63) << 12) | ((b2 & 7) << 18) | ((b8 & 63) << 6) | (b9 & 63);
                            cArr[i5] = (char) ((i13 >>> 10) + 55232);
                            cArr[i12] = (char) ((i13 & 1023) + 56320);
                            i5 += 2;
                        }
                    }
                }
            }
            return new String(cArr, 0, i5);
        }
        Charset charset = w21.f15531;
        String str = new String(bArr, i2, i3, charset);
        if (str.indexOf(65533) < 0 || Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i2, i3 + i2))) {
            return str;
        }
        throw c31.m3906();
    }

    @Override // i.gi
    /* renamed from: ۦۖۗ */
    public final int mo5630(String str, byte[] bArr, int i2, int i3) {
        int i4;
        char charAt;
        int i5;
        char charAt2;
        char c = 2048;
        char c2 = 55296;
        char c3 = 128;
        if (this.f9971 == 0) {
            int length = str.length();
            int i6 = i3 + i2;
            int i7 = 0;
            while (i7 < length) {
                int i8 = i7 + i2;
                if (i8 >= i6 || (charAt = str.charAt(i7)) >= 128) {
                    break;
                }
                bArr[i8] = (byte) charAt;
                i7++;
            }
            if (i7 == length) {
                return i2 + length;
            }
            int i9 = i2 + i7;
            while (i7 < length) {
                char charAt3 = str.charAt(i7);
                if (charAt3 < 128 && i9 < i6) {
                    bArr[i9] = (byte) charAt3;
                    i9++;
                } else if (charAt3 < 2048 && i9 <= i6 - 2) {
                    int i10 = i9 + 1;
                    bArr[i9] = (byte) ((charAt3 >>> 6) | 960);
                    i9 += 2;
                    bArr[i10] = (byte) ((charAt3 & '?') | 128);
                } else {
                    if ((charAt3 >= 55296 && 57343 >= charAt3) || i9 > i6 - 3) {
                        if (i9 > i6 - 4) {
                            if (55296 <= charAt3 && charAt3 <= 57343 && ((i4 = i7 + 1) == str.length() || !Character.isSurrogatePair(charAt3, str.charAt(i4)))) {
                                throw new o23(i7, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt3 + " at index " + i9);
                        }
                        int i11 = i7 + 1;
                        if (i11 != str.length()) {
                            char charAt4 = str.charAt(i11);
                            if (Character.isSurrogatePair(charAt3, charAt4)) {
                                int codePoint = Character.toCodePoint(charAt3, charAt4);
                                bArr[i9] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i9 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i12 = i9 + 3;
                                bArr[i9 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i9 += 4;
                                bArr[i12] = (byte) ((codePoint & 63) | 128);
                                i7 = i11;
                            } else {
                                i7 = i11;
                            }
                        }
                        throw new o23(i7 - 1, length);
                    }
                    bArr[i9] = (byte) ((charAt3 >>> '\f') | 480);
                    int i13 = i9 + 2;
                    bArr[i9 + 1] = (byte) (((charAt3 >>> 6) & 63) | 128);
                    i9 += 3;
                    bArr[i13] = (byte) ((charAt3 & '?') | 128);
                }
                i7++;
            }
            return i9;
        }
        long j = i2;
        long j2 = i3 + j;
        int length2 = str.length();
        if (length2 > i3 || bArr.length - i3 < i2) {
            throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i2 + i3));
        }
        int i14 = 0;
        while (i14 < length2 && (charAt2 = str.charAt(i14)) < 128) {
            qx2.m8736(bArr, j, (byte) charAt2);
            i14++;
            j++;
        }
        if (i14 != length2) {
            while (i14 < length2) {
                char charAt5 = str.charAt(i14);
                if (charAt5 < c3 && j < j2) {
                    qx2.m8736(bArr, j, (byte) charAt5);
                    j++;
                } else if (charAt5 >= c || j > j2 - 2) {
                    int i15 = i14;
                    if ((charAt5 >= c2 && 57343 >= charAt5) || j > j2 - 3) {
                        if (j > j2 - 4) {
                            if (55296 <= charAt5 && charAt5 <= 57343 && ((i5 = i15 + 1) == length2 || !Character.isSurrogatePair(charAt5, str.charAt(i5)))) {
                                throw new o23(i15, length2);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt5 + " at index " + j);
                        }
                        i14 = i15 + 1;
                        if (i14 != length2) {
                            char charAt6 = str.charAt(i14);
                            if (Character.isSurrogatePair(charAt5, charAt6)) {
                                int codePoint2 = Character.toCodePoint(charAt5, charAt6);
                                qx2.m8736(bArr, j, (byte) ((codePoint2 >>> 18) | 240));
                                qx2.m8736(bArr, j + 1, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                long j3 = j + 3;
                                qx2.m8736(bArr, j + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                j += 4;
                                qx2.m8736(bArr, j3, (byte) ((codePoint2 & 63) | 128));
                            }
                        } else {
                            i14 = i15;
                        }
                        throw new o23(i14 - 1, length2);
                    }
                    qx2.m8736(bArr, j, (byte) ((charAt5 >>> '\f') | 480));
                    long j4 = j + 2;
                    qx2.m8736(bArr, j + 1, (byte) (((charAt5 >>> 6) & 63) | 128));
                    j += 3;
                    qx2.m8736(bArr, j4, (byte) ((charAt5 & '?') | 128));
                    i14 = i15;
                } else {
                    long j5 = j + 1;
                    qx2.m8736(bArr, j, (byte) ((charAt5 >>> 6) | 960));
                    j += 2;
                    qx2.m8736(bArr, j5, (byte) ((charAt5 & '?') | c3));
                    i14 = i14;
                }
                i14++;
                c = 2048;
                c2 = 55296;
                c3 = 128;
            }
        }
        return (int) j;
    }
}
