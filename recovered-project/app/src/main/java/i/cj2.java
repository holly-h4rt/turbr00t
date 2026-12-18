package i;

import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class cj2 extends jj2 {
    /* renamed from: ۦۙۖ */
    public static boolean m3980(String str) {
        str.getClass();
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (!y21.m9991(str.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۙۗ */
    public static List m3981(String str) {
        s91 s91Var = new s91(str);
        if (!s91Var.hasNext()) {
            return xf0.f16260;
        }
        Object next = s91Var.next();
        if (!s91Var.hasNext()) {
            return qe3.m8502(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (s91Var.hasNext()) {
            arrayList.add(s91Var.next());
        }
        return arrayList;
    }

    /* renamed from: ۦۙۘ */
    public static String m3982(String str) {
        CharSequence charSequence;
        if (8 <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(8);
            int length = 8 - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequence = sb;
        }
        return charSequence.toString();
    }

    /* renamed from: ۦۙۙ */
    public static int m3983(int i2, int i3, String str, String str2) {
        if ((i3 & 2) != 0) {
            str.getClass();
            i2 = str.length() - 1;
        }
        str.getClass();
        str2.getClass();
        return str.lastIndexOf(str2, i2);
    }

    /* renamed from: ۦۙۚ */
    public static int m3984(String str, char c, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = str.length() - 1;
        }
        return str.lastIndexOf(c, i2);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [int, boolean] */
    /* renamed from: ۦۙۛ */
    public static boolean m3985(String str, CharSequence charSequence) {
        charSequence.getClass();
        str.getClass();
        return (~m3987(str, 0, 2, charSequence)) >>> 31;
    }

    /* renamed from: ۦۙۜ */
    public static boolean m3986(char c, String str) {
        str.getClass();
        return str.length() > 0 && y21.O(str.charAt(str.length() - 1), c, false);
    }

    /* renamed from: ۦۙ۟ */
    public static /* synthetic */ int m3987(String str, int i2, int i3, CharSequence charSequence) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return m3989(str, i2, false, charSequence);
    }

    /* renamed from: ۦۙ۠ */
    public static final int m3988(CharSequence charSequence, char[] cArr, int i2, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(ja.m6222(cArr), i2);
        }
        if (i2 < 0) {
            i2 = 0;
        }
        int length = charSequence.length() - 1;
        if (i2 <= length) {
            while (true) {
                char charAt = charSequence.charAt(i2);
                for (char c : cArr) {
                    if (y21.O(c, charAt, z)) {
                        return i2;
                    }
                }
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return -1;
    }

    /* renamed from: ۦۙۡ */
    public static final int m3989(String str, int i2, boolean z, CharSequence charSequence) {
        charSequence.getClass();
        str.getClass();
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i2);
        }
        int length = charSequence.length();
        if (i2 < 0) {
            i2 = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        p21 p21Var = new p21(i2, length, 1);
        boolean z2 = charSequence instanceof String;
        int i3 = p21Var.f11477;
        int i4 = p21Var.f11476;
        int i5 = p21Var.f11475;
        if (!z2) {
            boolean z3 = z;
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (true) {
                    CharSequence charSequence2 = charSequence;
                    boolean z4 = z3;
                    int i6 = i5;
                    if (!m4004(str, 0, charSequence2, i6, str.length(), z4)) {
                        if (i6 == i4) {
                            break;
                        }
                        i5 = i6 + i3;
                        charSequence = charSequence2;
                        z3 = z4;
                    } else {
                        return i6;
                    }
                }
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            int i7 = i5;
            while (true) {
                String str2 = str;
                boolean z5 = z;
                if (!jj2.m6305(0, i7, str.length(), str2, (String) charSequence, z5)) {
                    if (i7 == i4) {
                        break;
                    }
                    i7 += i3;
                    str = str2;
                    z = z5;
                } else {
                    return i7;
                }
            }
        }
        return -1;
    }

    /* renamed from: ۦۙۢ */
    public static int m3990(CharSequence charSequence, char c, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? m3988(charSequence, new char[]{c}, i2, false) : ((String) charSequence).indexOf(c, i2);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [int, boolean] */
    /* renamed from: ۦۙۨ */
    public static boolean m3991(CharSequence charSequence, char c) {
        charSequence.getClass();
        return (~m3990(charSequence, c, 0, 2)) >>> 31;
    }

    /* renamed from: ۦۚۖ */
    public static CharSequence m3992(String str) {
        str.getClass();
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean m9991 = y21.m9991(str.charAt(!z ? i2 : length));
            if (z) {
                if (!m9991) {
                    break;
                }
                length--;
            } else if (m9991) {
                i2++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i2, length + 1);
    }

    /* renamed from: ۦۚۜ */
    public static String m3993(String str) {
        str.getClass();
        int m3983 = m3983(0, 6, str, ".");
        return m3983 != -1 ? str.substring(m3983 + 1, str.length()) : str;
    }

    /* renamed from: ۦۚ۟ */
    public static String m3994(char c, String str) {
        int m3984 = m3984(str, c, 0, 6);
        return m3984 != -1 ? str.substring(m3984 + 1, str.length()) : str;
    }

    /* renamed from: ۦۚ۠ */
    public static String m3995(String str, String str2) {
        str.getClass();
        int m3987 = m3987(str2, 0, 6, str);
        return m3987 != -1 ? str.substring(0, m3987) : str;
    }

    /* renamed from: ۦۚۡ */
    public static String m3996(int i2, String str) {
        str.getClass();
        if (i2 < 0) {
            jk.m6317(f30.m5269(i2, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i2 > length) {
            i2 = length;
        }
        return str.substring(0, i2);
    }

    /* renamed from: ۦۚۢ */
    public static String m3997(char c, String str) {
        str.getClass();
        int m3990 = m3990(str, c, 0, 6);
        return m3990 != -1 ? str.substring(0, m3990) : str;
    }

    /* renamed from: ۦۚۤ */
    public static final List m3998(String str, CharSequence charSequence) {
        int m3989 = m3989(str, 0, false, charSequence);
        if (m3989 == -1) {
            return qe3.m8502(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        int i2 = 0;
        do {
            arrayList.add(charSequence.subSequence(i2, m3989).toString());
            i2 = str.length() + m3989;
            m3989 = m3989(str, i2, false, charSequence);
        } while (m3989 != -1);
        arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
        return arrayList;
    }

    /* renamed from: ۦۚۥ */
    public static List m3999(String str, char[] cArr) {
        int i2 = 1;
        if (cArr.length == 1) {
            return m3998(String.valueOf(cArr[0]), str);
        }
        v20<r21> v20Var = new v20(str, new la2(cArr, i2));
        ArrayList arrayList = new ArrayList(nr.m7566(new ha(v20Var, 2), 10));
        for (r21 r21Var : v20Var) {
            r21Var.getClass();
            arrayList.add(str.subSequence(r21Var.f11475, r21Var.f11476 + 1).toString());
        }
        return arrayList;
    }

    /* renamed from: ۦۚۦ */
    public static String m4000(String str, String str2) {
        str.getClass();
        str2.getClass();
        return jj2.m6307(str, str2, false) ? str.substring(str2.length()) : str;
    }

    /* renamed from: ۦۚۧ */
    public static String m4001(String str, String str2) {
        str.getClass();
        return jj2.m6306(str, str2, false) ? str.substring(0, str.length() - str2.length()) : str;
    }

    /* renamed from: ۦۚۨ */
    public static String m4002(String str, String str2) {
        str.getClass();
        str2.getClass();
        int m3987 = m3987(str2, 0, 6, str);
        return m3987 != -1 ? str.substring(str2.length() + m3987, str.length()) : str;
    }

    /* renamed from: ۦۚ۫ */
    public static String m4003(String str) {
        int m3990 = m3990(str, '$', 0, 6);
        return m3990 != -1 ? str.substring(m3990 + 1, str.length()) : str;
    }

    /* renamed from: ۦۚ۬ */
    public static final boolean m4004(CharSequence charSequence, int i2, CharSequence charSequence2, int i3, int i4, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i3 < 0 || i2 < 0 || i2 > charSequence.length() - i4 || i3 > charSequence2.length() - i4) {
            return false;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if (!y21.O(charSequence.charAt(i2 + i5), charSequence2.charAt(i3 + i5), z)) {
                return false;
            }
        }
        return true;
    }
}
