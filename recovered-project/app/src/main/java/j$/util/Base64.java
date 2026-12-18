package j$.util;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Base64 {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class Encoder {
        public static final char[] a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        public static final Encoder b = new Object();

        public String encodeToString(byte[] bArr) {
            int length = bArr.length;
            int i2 = ((length + 2) / 3) << 2;
            byte[] bArr2 = new byte[i2];
            int i3 = (length / 3) * 3;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                char[] cArr = a;
                if (i4 >= i3) {
                    if (i4 < length) {
                        int i6 = i4 + 1;
                        int i7 = bArr[i4] & 255;
                        int i8 = i5 + 1;
                        bArr2[i5] = (byte) cArr[i7 >> 2];
                        if (i6 == length) {
                            bArr2[i8] = (byte) cArr[(i7 << 4) & 48];
                            int i9 = i5 + 3;
                            bArr2[i5 + 2] = 61;
                            i5 += 4;
                            bArr2[i9] = 61;
                        } else {
                            int i10 = bArr[i6] & 255;
                            bArr2[i8] = (byte) cArr[((i7 << 4) & 48) | (i10 >> 4)];
                            int i11 = i5 + 3;
                            bArr2[i5 + 2] = (byte) cArr[(i10 << 2) & 60];
                            i5 += 4;
                            bArr2[i11] = 61;
                        }
                    }
                    if (i5 != i2) {
                        bArr2 = Arrays.copyOf(bArr2, i5);
                    }
                    return new String(bArr2, 0, 0, bArr2.length);
                }
                int min = Math.min(i4 + i3, i3);
                int i12 = i4;
                int i13 = i5;
                while (i12 < min) {
                    int i14 = i12 + 2;
                    int i15 = ((bArr[i12 + 1] & 255) << 8) | ((bArr[i12] & 255) << 16);
                    i12 += 3;
                    int i16 = i15 | (bArr[i14] & 255);
                    bArr2[i13] = (byte) cArr[i16 >>> 18];
                    bArr2[i13 + 1] = (byte) cArr[(i16 >>> 12) & 63];
                    int i17 = i13 + 3;
                    bArr2[i13 + 2] = (byte) cArr[(i16 >>> 6) & 63];
                    i13 += 4;
                    bArr2[i17] = (byte) cArr[i16 & 63];
                }
                int i18 = ((min - i4) / 3) << 2;
                i5 += i18;
                if (i18 == -1 && min < length) {
                    throw null;
                }
                i4 = min;
            }
        }
    }

    public static Encoder getEncoder() {
        return Encoder.b;
    }
}
