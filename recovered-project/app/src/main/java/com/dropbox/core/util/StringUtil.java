package com.dropbox.core.util;

import i.ab2;
import i.jk;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class StringUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String Base64Digits = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
    public static final String UrlSafeBase64Digits = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_";
    public static final Charset UTF8 = Charset.forName("UTF-8");
    private static final char[] HexDigits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String base64Encode(byte[] bArr) {
        return base64EncodeGeneric(Base64Digits, bArr);
    }

    public static String base64EncodeGeneric(String str, byte[] bArr) {
        String str2;
        if (bArr == null) {
            str2 = "'data' can't be null";
        } else {
            if (str != null) {
                if (str.length() != 64) {
                    ab2.m3406(jq(str), "'digits' must be 64 characters long: ");
                    return null;
                }
                int length = bArr.length;
                StringBuilder sb = new StringBuilder(((length + 2) / 3) << 2);
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 3;
                    if (i3 > length) {
                        break;
                    }
                    byte b = bArr[i2];
                    byte b2 = bArr[i2 + 1];
                    byte b3 = bArr[i2 + 2];
                    int i4 = (b & 255) >>> 2;
                    sb.append(str.charAt(i4));
                    sb.append(str.charAt(((b & 3) << 4) | ((b2 & 255) >>> 4)));
                    sb.append(str.charAt(((b2 & 15) << 2) | ((b3 & 255) >>> 6)));
                    sb.append(str.charAt(b3 & 63));
                    i2 = i3;
                }
                int i5 = length - i2;
                if (i5 != 0) {
                    if (i5 == 1) {
                        byte b4 = bArr[i2];
                        sb.append(str.charAt((b4 & 255) >>> 2));
                        sb.append(str.charAt((b4 & 3) << 4));
                        sb.append("==");
                    } else {
                        if (i5 != 2) {
                            throw new AssertionError("data.length: " + length + ", i: " + i2);
                        }
                        int i6 = i2 + 1;
                        byte b5 = bArr[i2];
                        byte b6 = bArr[i6];
                        sb.append(str.charAt((b5 & 255) >>> 2));
                        sb.append(str.charAt(((b5 & 3) << 4) | ((b6 & 255) >>> 4)));
                        sb.append(str.charAt((b6 & 15) << 2));
                        sb.append('=');
                    }
                }
                return sb.toString();
            }
            str2 = "'digits' can't be null";
        }
        jk.m6316(str2);
        return null;
    }

    public static String binaryToHex(byte[] bArr) {
        return binaryToHex(bArr, 0, bArr.length);
    }

    public static String binaryToHex(byte[] bArr, int i2, int i3) {
        int i4 = i2 + i3;
        char[] cArr = new char[i3 << 1];
        int i5 = 0;
        while (i2 < i4) {
            byte b = bArr[i2];
            int i6 = i5 + 1;
            cArr[i5] = hexDigit((b >>> 4) & 15);
            i5 += 2;
            cArr[i6] = hexDigit(b & 15);
            i2++;
        }
        return new String(cArr);
    }

    public static char hexDigit(int i2) {
        return HexDigits[i2];
    }

    public static String javaQuotedLiteral(String str) {
        String str2;
        StringBuilder sb = new StringBuilder(str.length() << 1);
        sb.append('\"');
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt == 0) {
                str2 = "\\000";
            } else if (charAt == '\r') {
                str2 = "\\t";
            } else if (charAt == '\"') {
                str2 = "\\\"";
            } else if (charAt == '\\') {
                str2 = "\\\\";
            } else if (charAt == '\t') {
                str2 = "\\r";
            } else if (charAt != '\n') {
                if (charAt < ' ' || charAt > '~') {
                    sb.append("\\u");
                    sb.append(hexDigit((charAt >> '\f') & 15));
                    sb.append(hexDigit((charAt >> '\b') & 15));
                    sb.append(hexDigit((charAt >> 4) & 15));
                    charAt = hexDigit(charAt & 15);
                }
                sb.append(charAt);
            } else {
                str2 = "\\n";
            }
            sb.append(str2);
        }
        sb.append('\"');
        return sb.toString();
    }

    public static String javaQuotedLiterals(Iterable<String> iterable) {
        StringBuilder sb = new StringBuilder();
        String str = "";
        for (String str2 : iterable) {
            sb.append(str);
            sb.append(javaQuotedLiteral(str2));
            str = ", ";
        }
        return sb.toString();
    }

    public static String javaQuotedLiterals(String[] strArr) {
        return javaQuotedLiterals(Arrays.asList(strArr));
    }

    public static String join(Collection<String> collection, String str) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (String str2 : collection) {
            if (i2 > 0) {
                sb.append(str);
            }
            sb.append(str2);
            i2++;
        }
        return sb.toString();
    }

    public static String jq(Iterable<String> iterable) {
        return javaQuotedLiterals(iterable);
    }

    public static String jq(String str) {
        return javaQuotedLiteral(str);
    }

    public static String jq(String[] strArr) {
        return javaQuotedLiterals(strArr);
    }

    public static boolean secureStringEquals(String str, String str2) {
        if (str.length() != str2.length()) {
            return false;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            i2 |= str.charAt(i3) ^ str2.charAt(i3);
        }
        return i2 == 0;
    }

    public static byte[] stringToUtf8(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw LangUtil.mkAssert("UTF-8 should always be supported", e);
        }
    }

    public static String urlSafeBase64Encode(byte[] bArr) {
        return base64EncodeGeneric(UrlSafeBase64Digits, bArr);
    }

    public static String utf8ToString(byte[] bArr) {
        return utf8ToString(bArr, 0, bArr.length);
    }

    public static String utf8ToString(byte[] bArr, int i2, int i3) {
        return UTF8.newDecoder().decode(ByteBuffer.wrap(bArr, i2, i3)).toString();
    }
}
