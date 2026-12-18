package com.frostwire.jlibtorrent;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class Hex {
    private static final char[] DIGITS_LOWER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    private Hex() {
    }

    public static byte[] decode(String str) {
        return decode(str.toCharArray());
    }

    public static byte[] decode(char[] cArr) {
        int length = cArr.length;
        byte[] bArr = new byte[length >> 1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i2 + 1;
            int digit = (toDigit(cArr[i2], i2) << 4) | toDigit(cArr[i4], i4);
            i2 += 2;
            bArr[i3] = (byte) (digit & 255);
            i3++;
        }
        return bArr;
    }

    public static String encode(byte[] bArr) {
        return new String(encode(bArr, DIGITS_LOWER));
    }

    private static char[] encode(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i2 = 0;
        for (byte b : bArr) {
            int i3 = i2 + 1;
            cArr2[i2] = cArr[(b & 240) >>> 4];
            i2 += 2;
            cArr2[i3] = cArr[b & 15];
        }
        return cArr2;
    }

    private static int toDigit(char c, int i2) {
        int digit = Character.digit(c, 16);
        if (digit != -1) {
            return digit;
        }
        throw new IllegalArgumentException("Illegal hexadecimal character " + c + " at index " + i2);
    }
}
