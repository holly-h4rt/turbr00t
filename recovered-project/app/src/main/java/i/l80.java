package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l80 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String[] f8857;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String[] f8858;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int[] f8859;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public transient p7[] f8860;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public transient p7[] f8861;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int[] f8862;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int[] f8863;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int[] f8864;

    public l80(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, String[] strArr, String[] strArr2) {
        this.f8863 = iArr;
        this.f8862 = iArr2;
        this.f8864 = iArr3;
        this.f8859 = iArr4;
        this.f8857 = strArr;
        this.f8858 = strArr2;
        this.f8860 = m6714(strArr);
        this.f8861 = m6714(strArr2);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static int m6708(int i2, String[] strArr, int i3) {
        if (strArr != null) {
            i2 = (i2 * 31) ^ i3;
            for (String str : strArr) {
                i2 = (i2 * 31) ^ str.length();
                for (int i4 = 0; i4 < str.length(); i4++) {
                    i2 = (i2 * 31) ^ str.charAt(i4);
                }
            }
        }
        return i2;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static boolean m6709(p7[] p7VarArr, String str, String str2) {
        if (p7VarArr == null) {
            return false;
        }
        for (p7 p7Var : p7VarArr) {
            String str3 = (String) p7Var.f11548;
            if (str != null && str.length() != 0) {
                Pattern pattern = (Pattern) p7Var.f11547;
                if (pattern == null) {
                    if (!str.equals(str3)) {
                        if (!str.endsWith("." + str3)) {
                            continue;
                        }
                    }
                    if (str2.startsWith((String) p7Var.f11545)) {
                        return true;
                    }
                } else {
                    if (pattern.matcher(str).find()) {
                        Pattern pattern2 = (Pattern) p7Var.f11549;
                        if (pattern2 != null && !pattern2.matcher(str2).find()) {
                        }
                        return true;
                    }
                    continue;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static l80 m6710(int i2, String str, boolean z) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i3 = 1;
        if (i2 >= 1) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i4 = 0;
            boolean z2 = false;
            boolean z3 = false;
            int i5 = 0;
            int i6 = 0;
            while (i4 <= str.length()) {
                if (i4 < str.length()) {
                    if (str.charAt(i4) == '|') {
                        int i7 = 0;
                        for (int i8 = i4 - 1; i8 >= 0 && str.charAt(i8) == '\\'; i8--) {
                            i7++;
                        }
                        if ((i7 & 1) != 0) {
                        }
                    }
                    i4++;
                    i3 = 1;
                }
                String substring = str.substring(i6, i4);
                i6 = i4 + 1;
                int i9 = (substring.length() <= 0 || substring.charAt(0) != '~') ? 0 : i3;
                String substring2 = i9 != 0 ? substring.substring(i3) : substring;
                if (z && substring2.length() >= 3 && substring2.charAt(0) == '/' && substring2.charAt(substring2.length() - 1) == '/') {
                    (i9 != 0 ? arrayList3 : arrayList2).add(substring2.replace("\\|", "|"));
                } else if (substring2.isEmpty() || substring.length() < i2) {
                    if (i9 == 0) {
                        z3 = true;
                    }
                    i4++;
                    i3 = 1;
                } else {
                    arrayList.add(substring);
                }
                i5 |= i9 ^ 1;
                z2 = true;
                i4++;
                i3 = 1;
            }
            if (z2 && (!z3 || i5 != 0)) {
                l80 m6711 = m6711((String[]) arrayList.toArray(new String[0]), i2);
                if (m6711 != null) {
                    int[] iArr5 = m6711.f8863;
                    int[] iArr6 = m6711.f8862;
                    int[] iArr7 = m6711.f8864;
                    iArr4 = m6711.f8859;
                    iArr = iArr5;
                    iArr2 = iArr6;
                    iArr3 = iArr7;
                } else {
                    iArr = null;
                    iArr2 = null;
                    iArr3 = null;
                    iArr4 = null;
                }
                return new l80(iArr, iArr2, iArr3, iArr4, arrayList2.size() != 0 ? (String[]) arrayList2.toArray(new String[0]) : null, arrayList3.size() != 0 ? (String[]) arrayList3.toArray(new String[0]) : null);
            }
        } else {
            jk.m6316("minLength must be positive");
        }
        return null;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static l80 m6711(String[] strArr, int i2) {
        if (strArr == null || (strArr.length) == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int i3 = 0;
        for (String str : strArr) {
            if (str != null && str.length() != 0) {
                int i4 = str.charAt(0) == '~' ? 1 : 0;
                if (str.length() >= i2) {
                    boolean z = str.length() - i4 >= 2 && str.charAt(str.length() - 1) == '*' && str.charAt(str.length() - 2) == '.';
                    int length = str.length();
                    if (z) {
                        length -= 2;
                    }
                    if (i4 != 0 || z) {
                        str = str.substring(i4, length);
                    }
                    Pattern pattern = e.f4761;
                    int i5 = 0;
                    for (int length2 = str.length() - 1; length2 >= 0; length2--) {
                        i5 = (i5 * 31) ^ str.charAt(length2);
                    }
                    Integer valueOf = Integer.valueOf(i5);
                    if (i4 != 0) {
                        if (z) {
                            arrayList2.add(valueOf);
                        } else {
                            arrayList4.add(valueOf);
                        }
                    } else if (z) {
                        arrayList.add(valueOf);
                    } else {
                        arrayList3.add(valueOf);
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        if (arrayList2.size() > 1) {
            Collections.sort(arrayList2);
        }
        if (arrayList3.size() > 1) {
            Collections.sort(arrayList3);
        }
        if (arrayList4.size() > 1) {
            Collections.sort(arrayList4);
        }
        return new l80(arrayList.size() > 0 ? arrayList.stream().mapToInt(new d(i3)).toArray() : null, arrayList3.size() > 0 ? arrayList3.stream().mapToInt(new d(i3)).toArray() : null, arrayList2.size() > 0 ? arrayList2.stream().mapToInt(new d(i3)).toArray() : null, arrayList4.size() > 0 ? arrayList4.stream().mapToInt(new d(i3)).toArray() : null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static l80 m6712(String[] strArr) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        String str;
        String str2;
        int length = strArr.length;
        if (length != 0) {
            ArrayList arrayList = new ArrayList(length);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (String str3 : strArr) {
                if (str3 != null) {
                    String trim = str3.trim();
                    if (trim.length() != 0) {
                        boolean z = trim.charAt(0) == '~';
                        String substring = z ? trim.substring(1) : trim;
                        if (substring.length() != 0) {
                            if (substring.startsWith("[$domain=/")) {
                                if (substring.endsWith("/]")) {
                                    str = f30.m5277(1, 9, substring);
                                }
                                str2 = null;
                                if ((substring.charAt(0) == '/' && !substring.startsWith("[$domain=/")) || str2 != null) {
                                    if (str2 != null || substring.indexOf(47) <= 0) {
                                        substring = str2;
                                    }
                                    if (substring != null) {
                                        (z ? arrayList3 : arrayList2).add(substring);
                                    } else {
                                        arrayList.add(trim);
                                    }
                                }
                            } else {
                                str = substring;
                            }
                            if (str.charAt(0) == '/' && str.length() >= 3 && str.charAt(str.length() - 1) == '/') {
                                str2 = str.replace("\\|", "|");
                                if (substring.charAt(0) == '/') {
                                }
                            }
                            str2 = null;
                            if (substring.charAt(0) == '/') {
                            }
                        }
                    }
                }
            }
            l80 m6711 = m6711((String[]) arrayList.toArray(new String[0]), 3);
            if (m6711 != null) {
                int[] iArr5 = m6711.f8863;
                int[] iArr6 = m6711.f8862;
                int[] iArr7 = m6711.f8864;
                iArr4 = m6711.f8859;
                iArr = iArr5;
                iArr2 = iArr6;
                iArr3 = iArr7;
            } else {
                iArr = null;
                iArr2 = null;
                iArr3 = null;
                iArr4 = null;
            }
            return new l80(iArr, iArr2, iArr3, iArr4, arrayList2.size() != 0 ? (String[]) arrayList2.toArray(new String[0]) : null, arrayList3.size() != 0 ? (String[]) arrayList3.toArray(new String[0]) : null);
        }
        return null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static l80 m6713(gb gbVar) {
        String[] strArr;
        int m5510;
        int m55102;
        int m5514 = gbVar.m5514();
        String[] strArr2 = null;
        int[] m5513 = (m5514 & 1) == 1 ? gbVar.m5513() : null;
        int[] m55132 = (m5514 & 2) == 2 ? gbVar.m5513() : null;
        int[] m55133 = (m5514 & 4) == 4 ? gbVar.m5513() : null;
        int[] m55134 = (m5514 & 8) == 8 ? gbVar.m5513() : null;
        if ((m5514 & 16) != 16 || (m55102 = gbVar.m5510()) == 0) {
            strArr = null;
        } else {
            strArr = new String[m55102];
            for (int i2 = 0; i2 < m55102; i2++) {
                strArr[i2] = gbVar.m5508();
            }
        }
        if ((m5514 & 32) == 32 && (m5510 = gbVar.m5510()) != 0) {
            strArr2 = new String[m5510];
            for (int i3 = 0; i3 < m5510; i3++) {
                strArr2[i3] = gbVar.m5508();
            }
        }
        return new l80(m5513, m55132, m55133, m55134, strArr, strArr2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static p7[] m6714(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        int length = strArr.length;
        p7[] p7VarArr = new p7[length];
        for (int i2 = 0; i2 < length; i2++) {
            p7VarArr[i2] = new p7(strArr[i2]);
        }
        return p7VarArr;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m6715(gb gbVar) {
        byte b;
        int i2 = gbVar.f6061;
        gbVar.m5500(0);
        int[] iArr = this.f8863;
        if (iArr != null) {
            gbVar.m5499(iArr);
            b = 1;
        } else {
            b = 0;
        }
        int[] iArr2 = this.f8862;
        if (iArr2 != null) {
            b = (byte) (b | 2);
            gbVar.m5499(iArr2);
        }
        int[] iArr3 = this.f8864;
        if (iArr3 != null) {
            b = (byte) (b | 4);
            gbVar.m5499(iArr3);
        }
        int[] iArr4 = this.f8859;
        if (iArr4 != null) {
            b = (byte) (b | 8);
            gbVar.m5499(iArr4);
        }
        String[] strArr = this.f8857;
        if (strArr != null) {
            b = (byte) (b | 16);
            gbVar.m5503(strArr.length);
            for (String str : strArr) {
                gbVar.m5507(str);
            }
        }
        String[] strArr2 = this.f8858;
        if (strArr2 != null) {
            b = (byte) (b | 32);
            gbVar.m5503(strArr2.length);
            for (String str2 : strArr2) {
                gbVar.m5507(str2);
            }
        }
        ((ql) gbVar.f6062).m8603(i2, b);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final int m6716(int i2) {
        int[] iArr = this.f8862;
        if (iArr != null) {
            for (int i3 : iArr) {
                i2 = (i2 * 31) ^ i3;
            }
        }
        int[] iArr2 = this.f8863;
        if (iArr2 != null) {
            for (int i4 : iArr2) {
                i2 = (i2 * 31) ^ i4;
            }
        }
        int[] iArr3 = this.f8859;
        if (iArr3 != null) {
            for (int i5 : iArr3) {
                i2 = (i2 * 31) ^ i5;
            }
        }
        int[] iArr4 = this.f8864;
        if (iArr4 != null) {
            for (int i6 : iArr4) {
                i2 = (i2 * 31) ^ i6;
            }
        }
        return m6708(m6708(i2, this.f8857, 17), this.f8858, 19);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m6717(int[] iArr, int[] iArr2, String str, String str2) {
        String[] strArr;
        String[] strArr2;
        int[] iArr3 = this.f8859;
        if (iArr3 != null) {
            for (int i2 : iArr) {
                if (e.m5003(i2, iArr3)) {
                    return false;
                }
            }
        }
        int[] iArr4 = this.f8864;
        if (iArr4 != null) {
            for (int i3 : iArr2) {
                if (e.m5003(i3, iArr4)) {
                    return false;
                }
            }
        }
        p7[] p7VarArr = this.f8861;
        if (p7VarArr == null && (strArr2 = this.f8858) != null) {
            p7VarArr = m6714(strArr2);
            this.f8861 = p7VarArr;
        }
        if (m6709(p7VarArr, str, str2)) {
            return false;
        }
        int[] iArr5 = this.f8862;
        if (iArr5 != null) {
            for (int i4 : iArr) {
                if (e.m5003(i4, iArr5)) {
                    break;
                }
            }
        }
        int[] iArr6 = this.f8863;
        if (iArr6 != null) {
            for (int i5 : iArr2) {
                if (e.m5003(i5, iArr6)) {
                    break;
                }
            }
        }
        p7[] p7VarArr2 = this.f8860;
        if (p7VarArr2 == null && (strArr = this.f8857) != null) {
            p7VarArr2 = m6714(strArr);
            this.f8860 = p7VarArr2;
        }
        if (!m6709(p7VarArr2, str, str2)) {
            return !m6718();
        }
        return true;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m6718() {
        return (this.f8862 == null && this.f8863 == null && this.f8857 == null) ? false : true;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean m6719() {
        boolean z = (this.f8862 == null && this.f8863 == null) ? false : true;
        String[] strArr = this.f8857;
        if (strArr != null) {
            int length = strArr.length;
            int i2 = 0;
            while (i2 < length) {
                String str = strArr[i2];
                int indexOf = str.indexOf(47);
                if (indexOf <= 0 || !cp1.m4036(str.substring(0, indexOf).toLowerCase(Locale.ROOT))) {
                    return false;
                }
                i2++;
                z = true;
            }
        }
        return z;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m6720() {
        int i2;
        int i3;
        int[] iArr = this.f8863;
        if (iArr != null) {
            Pattern pattern = e.f4761;
            int length = iArr.length;
            i2 = (length <= 127 ? 1 : 5) + (length << 2) + 1;
        } else {
            i2 = 1;
        }
        int[] iArr2 = this.f8862;
        if (iArr2 != null) {
            Pattern pattern2 = e.f4761;
            int length2 = iArr2.length;
            i2 += (length2 <= 127 ? 1 : 5) + (length2 << 2);
        }
        int[] iArr3 = this.f8859;
        if (iArr3 != null) {
            Pattern pattern3 = e.f4761;
            int length3 = iArr3.length;
            i2 += (length3 <= 127 ? 1 : 5) + (length3 << 2);
        }
        int[] iArr4 = this.f8864;
        if (iArr4 != null) {
            Pattern pattern4 = e.f4761;
            int length4 = iArr4.length;
            i2 += (length4 <= 127 ? 1 : 5) + (length4 << 2);
        }
        String[] strArr = this.f8857;
        int i4 = 0;
        if (strArr == null) {
            i3 = 0;
        } else {
            int length5 = strArr.length;
            Pattern pattern5 = e.f4761;
            i3 = length5 <= 127 ? 1 : 5;
            for (String str : strArr) {
                int length6 = e.m4997(str).length();
                i3 += (length6 <= 127 ? 1 : 5) + length6;
            }
        }
        int i5 = i2 + i3;
        String[] strArr2 = this.f8858;
        if (strArr2 != null) {
            int length7 = strArr2.length;
            Pattern pattern6 = e.f4761;
            int i6 = length7 <= 127 ? 1 : 5;
            while (i4 < length7) {
                int length8 = e.m4997(strArr2[i4]).length();
                i6 += (length8 <= 127 ? 1 : 5) + length8;
                i4++;
            }
            i4 = i6;
        }
        return i5 + i4;
    }
}
