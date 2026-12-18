package i;

import com.google.android.flexbox.FlexItem;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class xx2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Pattern f16448 = Pattern.compile("^https?://");

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Pattern f16447 = Pattern.compile("^[A-Za-z0-9_-]://");

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static int m9949(int i2, String str) {
        int i3 = i2 + 2;
        if (i3 < str.length()) {
            int m9950 = m9950(str.charAt(i2 + 1));
            int m99502 = m9950(str.charAt(i3));
            if (m9950 >= 0 && m99502 >= 0) {
                return (m9950 << 4) + m99502;
            }
        }
        jk.m6316("malformed URI sequence");
        return 0;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static int m9950(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return c - '7';
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static String m9951(int i2, String str) {
        char charAt;
        while (i2 < str.length() && (str.charAt(i2) == '/' || str.charAt(i2) == '\\')) {
            i2++;
        }
        int i3 = i2;
        while (i3 < str.length() && (charAt = str.charAt(i3)) != '/' && charAt != '?' && charAt != '#' && charAt != '\\') {
            i3++;
        }
        String substring = str.substring(i2, i3);
        int lastIndexOf = substring.lastIndexOf(64);
        if (lastIndexOf != -1) {
            substring = substring.substring(lastIndexOf + 1);
        }
        int lastIndexOf2 = substring.lastIndexOf(58);
        return (lastIndexOf2 == -1 || substring.indexOf(93) >= lastIndexOf2) ? substring : substring.substring(0, lastIndexOf2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b7, code lost:
    
        if (r5 < r4) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m9952(String str) {
        boolean z;
        String substring;
        char charAt;
        char c;
        int indexOf = str.indexOf(58);
        if (indexOf > 0 && (((charAt = str.charAt(0)) >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z'))) {
            for (int i2 = 1; i2 < indexOf; i2++) {
                char charAt2 = str.charAt(i2);
                if ((charAt2 >= 'a' && charAt2 <= 'z') || ((charAt2 >= 'A' && charAt2 <= 'Z') || ((charAt2 >= '0' && charAt2 <= '9') || charAt2 == '+' || charAt2 == '-' || charAt2 == '.'))) {
                }
            }
            String lowerCase = str.substring(0, indexOf).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case 3804:
                    if (lowerCase.equals("ws")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 101730:
                    if (lowerCase.equals("ftp")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 118039:
                    if (lowerCase.equals("wss")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3213448:
                    if (lowerCase.equals("http")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 99617003:
                    if (lowerCase.equals("https")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                    z = !m9951(indexOf + 1, str).isEmpty();
                    break;
                default:
                    z = true;
                    break;
            }
            if (z) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int indexOf2 = str.indexOf(63);
            int indexOf3 = str.indexOf(35);
            if (indexOf2 != -1) {
                if (indexOf3 == -1) {
                    indexOf3 = str.length();
                }
                int i3 = indexOf2 + 1;
                while (i3 <= indexOf3) {
                    int indexOf4 = str.indexOf(38, i3);
                    if (indexOf4 == -1 || indexOf4 > indexOf3) {
                        indexOf4 = indexOf3;
                    }
                    if (indexOf4 > i3) {
                        String substring2 = str.substring(i3, indexOf4);
                        int indexOf5 = substring2.indexOf(61);
                        if (indexOf5 == -1) {
                            substring = "";
                        } else {
                            String substring3 = substring2.substring(0, indexOf5);
                            substring = substring2.substring(indexOf5 + 1);
                            substring2 = substring3;
                        }
                        arrayList.add(new String[]{m9957(substring2), m9957(substring)});
                    }
                    i3 = indexOf4 + 1;
                }
            }
            return arrayList;
        }
        z = false;
        if (z) {
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static boolean m9953(String str) {
        int indexOf = str.indexOf(58);
        if (indexOf <= 0) {
            return false;
        }
        String substring = str.substring(0, indexOf);
        if (!substring.equalsIgnoreCase("http") && !substring.equalsIgnoreCase("https")) {
            return false;
        }
        String m9951 = m9951(indexOf + 1, str);
        if (m9951.isEmpty()) {
            return false;
        }
        for (int i2 = 0; i2 < m9951.length(); i2++) {
            char charAt = m9951.charAt(i2);
            if (charAt <= ' ' || charAt == '<' || charAt == '>' || charAt == '^' || charAt == '|' || charAt == '\"' || charAt == '`' || charAt == '{' || charAt == '}') {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r3 == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        r4 = -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        return (int) r4;
     */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m9954(String str) {
        boolean z;
        int length = str.length();
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            if (Character.isWhitespace(str.charAt(i2))) {
                i2++;
            } else if (str.charAt(i2) == '+' || str.charAt(i2) == '-') {
                z = str.charAt(i2) == '-';
                i2++;
            }
        }
        z = false;
        long j = 0;
        int i3 = i2;
        while (i3 < length && str.charAt(i3) >= '0' && str.charAt(i3) <= '9') {
            j = Math.min(2147483647L, (j * 10) + (str.charAt(i3) - '0'));
            i3++;
        }
        return 0;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static String m9955(String str) {
        int i2;
        int i3;
        if (str.indexOf(37) == -1) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        int i4 = 0;
        loop0: while (i4 < length) {
            char charAt = str.charAt(i4);
            if (charAt != '%') {
                sb.append(charAt);
                i4++;
            } else {
                int m9949 = m9949(i4, str);
                i4 += 3;
                if (m9949 >= 128) {
                    if ((m9949 & 224) == 192) {
                        i2 = m9949 & 31;
                        i3 = 1;
                    } else if ((m9949 & 240) == 224) {
                        i2 = m9949 & 15;
                        i3 = 2;
                    } else {
                        if ((m9949 & 248) != 240) {
                            jk.m6316("malformed URI sequence");
                            return null;
                        }
                        i2 = m9949 & 7;
                        i3 = 3;
                    }
                    int i5 = 0;
                    while (true) {
                        if (i5 < i3) {
                            if (i4 >= length || str.charAt(i4) != '%') {
                                break loop0;
                            }
                            int m99492 = m9949(i4, str);
                            if ((m99492 & 192) != 128) {
                                break loop0;
                            }
                            i2 = (i2 << 6) | (m99492 & 63);
                            i4 += 3;
                            i5++;
                        } else if ((i3 != 1 || i2 >= 128) && ((i3 != 2 || i2 >= 2048) && ((i3 != 3 || i2 >= 65536) && ((i2 < 55296 || i2 > 57343) && i2 <= 1114111)))) {
                            sb.appendCodePoint(i2);
                        }
                    }
                    jk.m6316("malformed URI sequence");
                    return null;
                }
                sb.append((char) m9949);
            }
        }
        return sb.toString();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m9956(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt != ' ' && charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r') {
                sb.append(charAt);
            }
        }
        int length = sb.length();
        if (length % 4 == 0 && length > 0) {
            int i3 = length - 1;
            if (sb.charAt(i3) == '=') {
                length -= 2;
                if (sb.charAt(length) != '=') {
                    length = i3;
                }
            }
        }
        if (length % 4 != 1) {
            StringBuilder sb2 = new StringBuilder((length * 3) / 4);
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < length; i6++) {
                char charAt2 = sb.charAt(i6);
                int i7 = (charAt2 < 'A' || charAt2 > 'Z') ? (charAt2 < 'a' || charAt2 > 'z') ? (charAt2 < '0' || charAt2 > '9') ? charAt2 == '+' ? 62 : charAt2 == '/' ? 63 : -1 : charAt2 + 4 : charAt2 - 'G' : charAt2 - 'A';
                if (i7 >= 0) {
                    i4 = ((i4 << 6) | i7) & FlexItem.MAX_SIZE;
                    int i8 = i5 + 6;
                    if (i8 >= 8) {
                        i5 -= 2;
                        sb2.append((char) ((i4 >> i5) & 255));
                    } else {
                        i5 = i8;
                    }
                }
            }
            return sb2.toString();
        }
        jk.m6316("invalid base64");
        return null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static String m9957(String str) {
        int i2;
        int i3;
        int i4;
        if (str.indexOf(37) == -1 && str.indexOf(43) == -1) {
            return str;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
        int i5 = 0;
        while (i5 < str.length()) {
            char charAt = str.charAt(i5);
            if (charAt == '+') {
                byteArrayOutputStream.write(32);
                i5++;
            } else {
                if (charAt == '%' && (i4 = i5 + 2) < str.length()) {
                    int i6 = i5 + 1;
                    if (m9950(str.charAt(i6)) >= 0 && m9950(str.charAt(i4)) >= 0) {
                        byteArrayOutputStream.write(m9950(str.charAt(i4)) + (m9950(str.charAt(i6)) << 4));
                        i5 += 3;
                    }
                }
                int codePointAt = str.codePointAt(i5);
                if (codePointAt <= 127) {
                    byteArrayOutputStream.write(codePointAt);
                } else {
                    if (codePointAt <= 2047) {
                        i3 = (codePointAt >>> 6) | 192;
                    } else if (codePointAt < 55296 || codePointAt > 57343) {
                        if (codePointAt <= 65535) {
                            i2 = (codePointAt >>> 12) | 224;
                        } else {
                            byteArrayOutputStream.write((codePointAt >>> 18) | 240);
                            i2 = ((codePointAt >>> 12) & 63) | 128;
                        }
                        byteArrayOutputStream.write(i2);
                        i3 = ((codePointAt >>> 6) & 63) | 128;
                    } else {
                        byteArrayOutputStream.write(63);
                    }
                    byteArrayOutputStream.write(i3);
                    byteArrayOutputStream.write((codePointAt & 63) | 128);
                }
                i5 = Character.charCount(codePointAt) + i5;
            }
        }
        return new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
    }
}
