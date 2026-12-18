package com.google.android.vending.licensing.util;

import com.aspsine.multithreaddownload.core.DataUsageInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import i.f30;
import i.vs1;
import i.zw1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Base64 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final boolean DECODE = false;
    public static final boolean ENCODE = true;
    private static final byte[] ALPHABET = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    private static final byte[] WEBSAFE_ALPHABET = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    private static final byte WHITE_SPACE_ENC = -5;
    private static final byte EQUALS_SIGN = 61;
    private static final byte EQUALS_SIGN_ENC = -1;
    private static final byte NEW_LINE = 10;
    private static final byte[] DECODABET = {-9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, WHITE_SPACE_ENC, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, EQUALS_SIGN, -9, -9, -9, EQUALS_SIGN_ENC, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, NEW_LINE, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};
    private static final byte[] WEBSAFE_DECODABET = {-9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, WHITE_SPACE_ENC, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, EQUALS_SIGN, -9, -9, -9, EQUALS_SIGN_ENC, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, NEW_LINE, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};

    private Base64() {
    }

    public static String Decode(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        String[] strArr = {" ", "A", DataUsageInfo.BOTH, "C", DataUsageInfo.DAY, "E", "F", "G", DataUsageInfo.HOUR, "I", "J", "K", "0", HomeTabInfo.ALL_FRAG_POS, HomeTabInfo.DOWNLOADING_FRAG_POS, HomeTabInfo.ACTIVE_FRAG_POS, HomeTabInfo.MISSING_FILES_FRAG_POS, HomeTabInfo.SCHEDULED_FILES_FRAG_POS, "L", DataUsageInfo.MOBILE, "N", "O", "P", "Q", "R", "S", "T", "U", HomeTabInfo.INACTIVE_FRAG_POS, HomeTabInfo.UNFINISHED_FRAG_POS, HomeTabInfo.FINISHED_FRAG_POS, HomeTabInfo.ERROR_FRAG_POS, "V", "W", "X", "Y", "Z", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"};
        String[] strArr2 = {" ", HomeTabInfo.FINISHED_FRAG_POS, HomeTabInfo.SCHEDULED_FILES_FRAG_POS, HomeTabInfo.DOWNLOADING_FRAG_POS, "0", HomeTabInfo.MISSING_FILES_FRAG_POS, HomeTabInfo.ALL_FRAG_POS, HomeTabInfo.INACTIVE_FRAG_POS, HomeTabInfo.ACTIVE_FRAG_POS, HomeTabInfo.UNFINISHED_FRAG_POS, HomeTabInfo.ERROR_FRAG_POS, "O", "W", "F", DataUsageInfo.BOTH, "S", "V", "A", DataUsageInfo.MOBILE, "G", DataUsageInfo.HOUR, "U", "X", "C", "Y", "L", "E", "Q", "I", "R", "Z", "P", "N", "K", "J", "T", DataUsageInfo.DAY, "c", "l", "i", "w", "h", "r", "v", "g", "b", "e", "s", "j", "a", "u", "z", "x", "t", "n", "q", "d", "o", "y", "p", "m", "k", "f"};
        for (int i2 = 0; i2 < str.length(); i2++) {
            int i3 = 0;
            while (true) {
                if (i3 >= 63) {
                    break;
                }
                if (charArray[i2] == strArr2[i3].charAt(0)) {
                    charArray[i2] = strArr[i3].charAt(0);
                    break;
                }
                i3++;
            }
        }
        return new String(charArray);
    }

    public static byte[] DecodePath(String str) {
        char[] charArray = str.toCharArray();
        String[] strArr = {" ", "A", DataUsageInfo.BOTH, "C", DataUsageInfo.DAY, "E", "F", "G", DataUsageInfo.HOUR, "I", "J", "K", "0", HomeTabInfo.ALL_FRAG_POS, HomeTabInfo.DOWNLOADING_FRAG_POS, HomeTabInfo.ACTIVE_FRAG_POS, HomeTabInfo.MISSING_FILES_FRAG_POS, HomeTabInfo.SCHEDULED_FILES_FRAG_POS, "L", DataUsageInfo.MOBILE, "N", "O", "P", "Q", "R", "S", "T", "U", HomeTabInfo.INACTIVE_FRAG_POS, HomeTabInfo.UNFINISHED_FRAG_POS, HomeTabInfo.FINISHED_FRAG_POS, HomeTabInfo.ERROR_FRAG_POS, "V", "W", "X", "Y", "Z", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"};
        String[] strArr2 = {" ", HomeTabInfo.FINISHED_FRAG_POS, HomeTabInfo.SCHEDULED_FILES_FRAG_POS, HomeTabInfo.DOWNLOADING_FRAG_POS, "0", HomeTabInfo.MISSING_FILES_FRAG_POS, HomeTabInfo.ALL_FRAG_POS, HomeTabInfo.INACTIVE_FRAG_POS, HomeTabInfo.ACTIVE_FRAG_POS, HomeTabInfo.UNFINISHED_FRAG_POS, HomeTabInfo.ERROR_FRAG_POS, "O", "W", "F", DataUsageInfo.BOTH, "S", "V", "A", DataUsageInfo.MOBILE, "G", DataUsageInfo.HOUR, "U", "X", "C", "Y", "L", "E", "Q", "I", "R", "Z", "P", "N", "K", "J", "T", DataUsageInfo.DAY, "c", "l", "i", "w", "h", "r", "v", "g", "b", "e", "s", "j", "a", "u", "z", "x", "t", "n", "q", "d", "o", "y", "p", "m", "k", "f"};
        for (int i2 = 0; i2 < str.length(); i2++) {
            int i3 = 0;
            while (true) {
                if (i3 >= 63) {
                    break;
                }
                if (charArray[i2] == strArr2[i3].charAt(0)) {
                    charArray[i2] = strArr[i3].charAt(0);
                    break;
                }
                i3++;
            }
        }
        byte[] bytes = new String(charArray).getBytes();
        return decode(bytes, 0, bytes.length);
    }

    public static byte[] decode(String str) {
        byte[] bytes = str.getBytes();
        return decode(bytes, 0, bytes.length);
    }

    public static byte[] decode(byte[] bArr) {
        return decode(bArr, 0, bArr.length);
    }

    public static byte[] decode(byte[] bArr, int i2, int i3) {
        return decode(bArr, i2, i3, DECODABET);
    }

    public static byte[] decode(byte[] bArr, int i2, int i3, byte[] bArr2) {
        byte[] bArr3 = new byte[((i3 * 3) / 4) + 2];
        byte[] bArr4 = new byte[4];
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i4 >= i3) {
                break;
            }
            int i7 = i4 + i2;
            byte b = (byte) (bArr[i7] & Byte.MAX_VALUE);
            byte b2 = bArr2[b];
            if (b2 < -5) {
                throw new Base64DecoderException(vs1.m9731(zw1.m10439(i4, "Bad Base64 input character at ", ": "), bArr[i7], "(decimal)"));
            }
            if (b2 >= -1) {
                if (b == 61) {
                    int i8 = i3 - i4;
                    byte b3 = (byte) (bArr[(i3 - 1) + i2] & Byte.MAX_VALUE);
                    if (i5 == 0 || i5 == 1) {
                        throw new Base64DecoderException(f30.m5276(i4, "invalid padding byte '=' at byte offset "));
                    }
                    if ((i5 == 3 && i8 > 2) || (i5 == 4 && i8 > 1)) {
                        throw new Base64DecoderException(f30.m5276(i4, "padding byte '=' falsely signals end of encoded value at offset "));
                    }
                    if (b3 != 61 && b3 != 10) {
                        throw new Base64DecoderException("encoded value has invalid trailing byte");
                    }
                } else {
                    int i9 = i5 + 1;
                    bArr4[i5] = b;
                    if (i9 == 4) {
                        i6 += decode4to3(bArr4, 0, bArr3, i6, bArr2);
                        i5 = 0;
                    } else {
                        i5 = i9;
                    }
                }
            }
            i4++;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                throw new Base64DecoderException("single trailing character at offset " + (i3 - 1));
            }
            bArr4[i5] = EQUALS_SIGN;
            i6 += decode4to3(bArr4, 0, bArr3, i6, bArr2);
        }
        byte[] bArr5 = new byte[i6];
        System.arraycopy(bArr3, 0, bArr5, 0, i6);
        return bArr5;
    }

    private static int decode4to3(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3) {
        byte b = bArr[i2 + 2];
        if (b == 61) {
            bArr2[i3] = (byte) ((((bArr3[bArr[i2 + 1]] << 24) >>> 12) | ((bArr3[bArr[i2]] << 24) >>> 6)) >>> 16);
            return 1;
        }
        byte b2 = bArr[i2 + 3];
        if (b2 == 61) {
            int i4 = ((bArr3[bArr[i2 + 1]] << 24) >>> 12) | ((bArr3[bArr[i2]] << 24) >>> 6) | ((bArr3[b] << 24) >>> 18);
            bArr2[i3] = (byte) (i4 >>> 16);
            bArr2[i3 + 1] = (byte) (i4 >>> 8);
            return 2;
        }
        int i5 = ((bArr3[bArr[i2 + 1]] << 24) >>> 12) | ((bArr3[bArr[i2]] << 24) >>> 6) | ((bArr3[b] << 24) >>> 18) | ((bArr3[b2] << 24) >>> 24);
        bArr2[i3] = (byte) (i5 >> 16);
        bArr2[i3 + 1] = (byte) (i5 >> 8);
        bArr2[i3 + 2] = (byte) i5;
        return 3;
    }

    public static byte[] decodeWebSafe(String str) {
        byte[] bytes = str.getBytes();
        return decodeWebSafe(bytes, 0, bytes.length);
    }

    public static byte[] decodeWebSafe(byte[] bArr) {
        return decodeWebSafe(bArr, 0, bArr.length);
    }

    public static byte[] decodeWebSafe(byte[] bArr, int i2, int i3) {
        return decode(bArr, i2, i3, WEBSAFE_DECODABET);
    }

    public static String encode(byte[] bArr) {
        return encode(bArr, 0, bArr.length, ALPHABET, true);
    }

    public static String encode(byte[] bArr, int i2, int i3, byte[] bArr2, boolean z) {
        byte[] encode = encode(bArr, i2, i3, bArr2, Integer.MAX_VALUE);
        int length = encode.length;
        while (!z && length > 0) {
            int i4 = length - 1;
            if (encode[i4] != 61) {
                break;
            }
            length = i4;
        }
        return new String(encode, 0, length);
    }

    public static byte[] encode(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) {
        int i5 = ((i3 + 2) / 3) << 2;
        byte[] bArr3 = new byte[(i5 / i4) + i5];
        int i6 = i3 - 2;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < i6) {
            int i10 = ((bArr[i7 + i2] << 24) >>> 8) | ((bArr[(i7 + 1) + i2] << 24) >>> 16) | ((bArr[(i7 + 2) + i2] << 24) >>> 24);
            bArr3[i8] = bArr2[i10 >>> 18];
            int i11 = i8 + 1;
            bArr3[i11] = bArr2[(i10 >>> 12) & 63];
            bArr3[i8 + 2] = bArr2[(i10 >>> 6) & 63];
            bArr3[i8 + 3] = bArr2[i10 & 63];
            i9 += 4;
            if (i9 == i4) {
                bArr3[i8 + 4] = NEW_LINE;
                i9 = 0;
                i8 = i11;
            }
            i7 += 3;
            i8 += 4;
        }
        if (i7 < i3) {
            encode3to4(bArr, i7 + i2, i3 - i7, bArr3, i8, bArr2);
            if (i9 + 4 == i4) {
                bArr3[i8 + 4] = NEW_LINE;
            }
        }
        return bArr3;
    }

    private static byte[] encode3to4(byte[] bArr, int i2, int i3, byte[] bArr2, int i4, byte[] bArr3) {
        int i5 = (i3 > 0 ? (bArr[i2] << 24) >>> 8 : 0) | (i3 > 1 ? (bArr[i2 + 1] << 24) >>> 16 : 0) | (i3 > 2 ? (bArr[i2 + 2] << 24) >>> 24 : 0);
        if (i3 == 1) {
            bArr2[i4] = bArr3[i5 >>> 18];
            bArr2[i4 + 1] = bArr3[(i5 >>> 12) & 63];
            bArr2[i4 + 2] = EQUALS_SIGN;
            bArr2[i4 + 3] = EQUALS_SIGN;
        } else if (i3 == 2) {
            bArr2[i4] = bArr3[i5 >>> 18];
            bArr2[i4 + 1] = bArr3[(i5 >>> 12) & 63];
            bArr2[i4 + 2] = bArr3[(i5 >>> 6) & 63];
            bArr2[i4 + 3] = EQUALS_SIGN;
        } else if (i3 == 3) {
            bArr2[i4] = bArr3[i5 >>> 18];
            bArr2[i4 + 1] = bArr3[(i5 >>> 12) & 63];
            bArr2[i4 + 2] = bArr3[(i5 >>> 6) & 63];
            bArr2[i4 + 3] = bArr3[i5 & 63];
        }
        return bArr2;
    }

    public static String encodeWebSafe(byte[] bArr, boolean z) {
        return encode(bArr, 0, bArr.length, WEBSAFE_ALPHABET, z);
    }

    public static String parse(String str) {
        return parse(str, false);
    }

    public static String parse(String str, boolean z) {
        if (str == null || str.length() == 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        String[] strArr = {" ", "A", DataUsageInfo.BOTH, "C", DataUsageInfo.DAY, "E", "F", "G", DataUsageInfo.HOUR, "I", "J", "K", "0", HomeTabInfo.ALL_FRAG_POS, HomeTabInfo.DOWNLOADING_FRAG_POS, HomeTabInfo.ACTIVE_FRAG_POS, HomeTabInfo.MISSING_FILES_FRAG_POS, HomeTabInfo.SCHEDULED_FILES_FRAG_POS, "L", DataUsageInfo.MOBILE, "N", "O", "P", "Q", "R", "S", "T", "U", HomeTabInfo.INACTIVE_FRAG_POS, HomeTabInfo.UNFINISHED_FRAG_POS, HomeTabInfo.FINISHED_FRAG_POS, HomeTabInfo.ERROR_FRAG_POS, "V", "W", "X", "Y", "Z", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"};
        String[] strArr2 = {" ", HomeTabInfo.FINISHED_FRAG_POS, HomeTabInfo.SCHEDULED_FILES_FRAG_POS, HomeTabInfo.DOWNLOADING_FRAG_POS, "0", HomeTabInfo.MISSING_FILES_FRAG_POS, HomeTabInfo.ALL_FRAG_POS, HomeTabInfo.INACTIVE_FRAG_POS, HomeTabInfo.ACTIVE_FRAG_POS, HomeTabInfo.UNFINISHED_FRAG_POS, HomeTabInfo.ERROR_FRAG_POS, "O", "W", "F", DataUsageInfo.BOTH, "S", "V", "A", DataUsageInfo.MOBILE, "G", DataUsageInfo.HOUR, "U", "X", "C", "Y", "L", "E", "Q", "I", "R", "Z", "P", "N", "K", "J", "T", DataUsageInfo.DAY, "c", "l", "i", "w", "h", "r", "v", "g", "b", "e", "s", "j", "a", "u", "z", "x", "t", "n", "q", "d", "o", "y", "p", "m", "k", "f"};
        for (int i2 = 0; i2 < str.length(); i2++) {
            int i3 = 0;
            while (true) {
                if (i3 >= 63) {
                    break;
                }
                if (charArray[i2] == strArr2[i3].charAt(0)) {
                    charArray[i2] = strArr[i3].charAt(0);
                    break;
                }
                i3++;
            }
        }
        byte[] bytes = new String(charArray).getBytes();
        try {
            return new String(decode(bytes, 0, bytes.length));
        } catch (Exception e) {
            return z ? "" : e.getMessage();
        }
    }
}
