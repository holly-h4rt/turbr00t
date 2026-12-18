package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class jj2 extends ij2 {
    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public static boolean m6304(String str, String str2) {
        return str == null ? str2 == null : str.equalsIgnoreCase(str2);
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public static boolean m6305(int i2, int i3, int i4, String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.regionMatches(i2, str2, i3, i4) : str.regionMatches(z, i2, str2, i3, i4);
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public static boolean m6306(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.endsWith(str2) : str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length());
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public static boolean m6307(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.startsWith(str2) : m6305(0, 0, str2.length(), str, str2, z);
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public static String m6308(String str, String str2, String str3) {
        str.getClass();
        int m3989 = cj2.m3989(str2, 0, false, str);
        if (m3989 < 0) {
            return str;
        }
        int length = str2.length();
        int i2 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i3 = 0;
        do {
            sb.append((CharSequence) str, i3, m3989);
            sb.append(str3);
            i3 = m3989 + length;
            if (m3989 >= str.length()) {
                break;
            }
            m3989 = cj2.m3989(str2, m3989 + i2, false, str);
        } while (m3989 > 0);
        sb.append((CharSequence) str, i3, str.length());
        return sb.toString();
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public static boolean m6309(String str, int i2, String str2, boolean z) {
        str.getClass();
        return !z ? str.startsWith(str2, i2) : m6305(i2, 0, str2.length(), str, str2, z);
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public static Integer m6310(String str) {
        int i2;
        boolean z;
        int i3;
        y21.m9977(10);
        int length = str.length();
        if (length != 0) {
            int i4 = 0;
            char charAt = str.charAt(0);
            int i5 = -2147483647;
            if (y21.m10004(charAt, 48) < 0) {
                z = true;
                if (length != 1) {
                    if (charAt == '+') {
                        i2 = 1;
                        z = false;
                    } else if (charAt == '-') {
                        i5 = Integer.MIN_VALUE;
                        i2 = 1;
                    }
                }
            } else {
                i2 = 0;
                z = false;
            }
            int i6 = -59652323;
            while (i2 < length) {
                int digit = Character.digit((int) str.charAt(i2), 10);
                if (digit >= 0 && ((i4 >= i6 || (i6 == -59652323 && i4 >= (i6 = i5 / 10))) && (i3 = i4 * 10) >= i5 + digit)) {
                    i4 = i3 - digit;
                    i2++;
                }
            }
            return z ? Integer.valueOf(i4) : Integer.valueOf(-i4);
        }
        return null;
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public static String m6311(int i2, String str) {
        if (i2 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i2 + '.').toString());
        }
        if (i2 != 0) {
            int i3 = 1;
            if (i2 == 1) {
                return str.toString();
            }
            int length = str.length();
            if (length != 0) {
                if (length != 1) {
                    StringBuilder sb = new StringBuilder(str.length() * i2);
                    if (1 <= i2) {
                        while (true) {
                            sb.append((CharSequence) str);
                            if (i3 == i2) {
                                break;
                            }
                            i3++;
                        }
                    }
                    return sb.toString();
                }
                char charAt = str.charAt(0);
                char[] cArr = new char[i2];
                for (int i4 = 0; i4 < i2; i4++) {
                    cArr[i4] = charAt;
                }
                return new String(cArr);
            }
        }
        return "";
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public static String m6312(String str, char c, char c2) {
        str.getClass();
        String replace = str.replace(c, c2);
        replace.getClass();
        return replace;
    }
}
