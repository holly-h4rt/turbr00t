package i;

import acr.browser.lightning.view.Barcode;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cy implements b01 {

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final int[][] f3916 = {new int[0]};

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String f3917;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f3918;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f3919;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int[][] f3920;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public byte f3921;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public Integer f3922;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f3923;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f3924;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final l80 f3925;

    public cy(int i2, String str, l80 l80Var, String str2, String str3, boolean z) {
        this.f3924 = i2;
        this.f3923 = str;
        this.f3925 = l80Var;
        this.f3919 = str2;
        this.f3917 = str3;
        this.f3918 = z;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static boolean m4125(String str) {
        for (int i2 = 1; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt != '-' && charAt != '_' && ((charAt < '0' || charAt > '9') && ((charAt < 'A' || charAt > 'Z') && (charAt < 'a' || charAt > 'z')))) {
                if (i2 < str.length() - 1) {
                    char charAt2 = str.charAt(i2 + 1);
                    if (charAt == '[' || charAt == '.' || charAt == ':') {
                        return true;
                    }
                    if (charAt == ' ' && (charAt2 == '>' || charAt2 == '+' || charAt2 == '~' || charAt2 == '.' || charAt2 == '#')) {
                        return true;
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static boolean m4126(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static boolean m4127(int i2, String str) {
        int i3 = 0;
        for (int i4 = i2 - 1; i4 >= 0 && str.charAt(i4) == '\\'; i4--) {
            i3++;
        }
        return i3 & 1;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static boolean m4128(String str) {
        String str2;
        int i2;
        int i3;
        int length = str.length();
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            char charAt = str.charAt(i4);
            if (charAt == '/' && (i3 = i4 + 1) < length && str.charAt(i3) == '*') {
                int indexOf = str.indexOf("*/", i4 + 2);
                if (indexOf == -1) {
                    return true;
                }
                i4 = indexOf + 1;
                str2 = str;
                i4++;
                str = str2;
            } else {
                if (charAt == '\\') {
                    int i6 = i4 + 1;
                    str2 = str;
                    if (i6 < length) {
                        i4 = i6;
                    }
                } else if (charAt == '\'' || charAt == '\"') {
                    str2 = str;
                    while (true) {
                        i2 = i4 + 1;
                        if (i2 >= length) {
                            break;
                        }
                        char charAt2 = str2.charAt(i2);
                        if (charAt2 != '\\' || (i4 = i4 + 2) >= length) {
                            if (charAt2 == charAt) {
                                break;
                            }
                            i4 = i2;
                        }
                    }
                    i4 = i2;
                } else {
                    if (charAt == '[') {
                        int i7 = i4 + 1;
                        while (i7 < length && Character.isWhitespace(str.charAt(i7))) {
                            i7++;
                        }
                        str2 = str;
                        if (!str2.regionMatches(true, i7, "-ext-", 0, 5) && !str2.regionMatches(true, i7, "-abp-", 0, 5)) {
                            i5++;
                        }
                        return true;
                    }
                    str2 = str;
                    if (charAt == ']') {
                        if (i5 != 0) {
                            i5--;
                        }
                    } else if (i5 == 0 && charAt == ':') {
                        int i8 = i4 + 1;
                        if (i8 < length && str2.charAt(i8) == ':') {
                            i8 = i4 + 2;
                        }
                        int i9 = i8;
                        int i10 = i9;
                        while (i10 < length) {
                            char charAt3 = str2.charAt(i10);
                            if (charAt3 != '-' && charAt3 != '_' && ((charAt3 < '0' || charAt3 > '9') && ((charAt3 < 'A' || charAt3 > 'Z') && (charAt3 < 'a' || charAt3 > 'z')))) {
                                break;
                            }
                            i10++;
                        }
                        if (!m4133(i9, i10, str2, "empty-trimmed")) {
                            if (i10 >= length) {
                                continue;
                            } else if (str2.charAt(i10) != '(') {
                                continue;
                            } else if ((i10 - i9 < 5 || !str2.regionMatches(true, i9, "-abp-", 0, 5)) && !m4133(i9, i10, str2, "abp-contains") && !m4133(i9, i10, str2, "contains") && !m4133(i9, i10, str2, "has-text") && !m4133(i9, i10, str2, "if-not") && !m4133(i9, i10, str2, "if") && !m4133(i9, i10, str2, "matches-css-after") && !m4133(i9, i10, str2, "matches-css-before") && !m4133(i9, i10, str2, "matches-css") && !m4133(i9, i10, str2, "matches-attr") && !m4133(i9, i10, str2, "matches-property") && !m4133(i9, i10, str2, "min-text-length") && !m4133(i9, i10, str2, "nth-ancestor") && !m4133(i9, i10, str2, "others") && !m4133(i9, i10, str2, "properties") && !m4133(i9, i10, str2, "remove") && !m4133(i9, i10, str2, "remove-attr") && !m4133(i9, i10, str2, "remove-class") && !m4133(i9, i10, str2, "shadow") && !m4133(i9, i10, str2, "style") && !m4133(i9, i10, str2, "subject") && !m4133(i9, i10, str2, "upward") && !m4133(i9, i10, str2, "watch-attrs") && !m4133(i9, i10, str2, "watch-attr") && !m4133(i9, i10, str2, "xpath") && !m4133(i9, i10, str2, "matches-media") && !m4133(i9, i10, str2, "matches-path") && !m4133(i9, i10, str2, "matches-prop")) {
                            }
                        }
                        return true;
                    }
                }
                i4++;
                str = str2;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0006, code lost:
    
        if (i.oy.m8010(r0) != false) goto L5;
     */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m4129(String str, String str2) {
        if (str != null) {
        }
        if (str2 != null) {
            if (!oy.m8009(str2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static cy m4130(gb gbVar, boolean z) {
        String str;
        byte b;
        String str2;
        int m5514 = gbVar.m5514() & 255;
        boolean m4993 = e.m4993(m5514, 4);
        int m55142 = gbVar.m5514();
        if ((m55142 & 32) != 0) {
            m5514 |= Barcode.QR_CODE;
        }
        int i2 = m5514;
        String m5508 = m4993 ? gbVar.m5508() : gbVar.m5516();
        l80 m6713 = (m55142 & 1) == 1 ? l80.m6713(gbVar) : null;
        String m5516 = (m55142 & 2) == 2 ? gbVar.m5516() : null;
        String m55162 = (m55142 & 4) == 4 ? gbVar.m5516() : null;
        if ((m55142 & 16) == 0) {
            if (!z) {
                String m7988 = oy.m7988(m5516);
                String m79882 = oy.m7988(m55162);
                str2 = m7988;
                b = ((m7988 == m5516 && m79882 == m55162) || m4129(m7988, m79882)) ? (byte) 1 : (byte) 2;
                str = m79882;
            } else if (m4129(m5516, m55162)) {
                str2 = m5516;
                b = 1;
                str = m55162;
            }
            cy cyVar = new cy(i2, m5508, m6713, str2, str, (m55142 & 8) == 8);
            cyVar.f3921 = b;
            return cyVar;
        }
        str = m55162;
        b = 2;
        str2 = m5516;
        cy cyVar2 = new cy(i2, m5508, m6713, str2, str, (m55142 & 8) == 8);
        cyVar2.f3921 = b;
        return cyVar2;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static String m4131(String str, String str2, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder(str2.length() + str.length() + 16);
        sb.append(str);
        sb.append(str2.length());
        sb.append(':');
        sb.append(str2);
        sb.append(':');
        sb.append(arrayList.size());
        sb.append(':');
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            sb.append(str3.length());
            sb.append(':');
            sb.append(str3);
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0089, code lost:
    
        if (r4 != r10.length()) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return new i.ct(r0, r3, r1);
     */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ct m4132(String str) {
        int i2;
        int parseInt;
        if (str.length() != 0) {
            if (str.startsWith("\u0001\u0002\u0003")) {
                i2 = 1;
            } else if (str.startsWith("\u0002\u0003\u0001")) {
                i2 = 2;
            }
            try {
                int indexOf = str.indexOf(58, 3);
                if (indexOf != -1) {
                    int parseInt2 = Integer.parseInt(str.substring(3, indexOf));
                    int i3 = indexOf + 1;
                    int i4 = i3 + parseInt2;
                    if (parseInt2 > 0 && i4 < str.length() && str.charAt(i4) == ':') {
                        String substring = str.substring(i3, i4);
                        int i5 = i4 + 1;
                        int indexOf2 = str.indexOf(58, i5);
                        if (indexOf2 != -1 && (parseInt = Integer.parseInt(str.substring(i5, indexOf2))) >= 0) {
                            int i6 = indexOf2 + 1;
                            List arrayList = parseInt == 0 ? Collections.EMPTY_LIST : new ArrayList(parseInt);
                            int i7 = 0;
                            while (true) {
                                if (i7 >= parseInt) {
                                    break;
                                }
                                int indexOf3 = str.indexOf(58, i6);
                                if (indexOf3 == -1) {
                                    break;
                                }
                                int parseInt3 = Integer.parseInt(str.substring(i6, indexOf3));
                                int i8 = indexOf3 + 1;
                                int i9 = i8 + parseInt3;
                                if (parseInt3 < 0 || i9 > str.length()) {
                                    break;
                                }
                                arrayList.add(str.substring(i8, i9));
                                i7++;
                                i6 = i9;
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static boolean m4133(int i2, int i3, String str, String str2) {
        return i3 - i2 == str2.length() && str.regionMatches(true, i2, str2, 0, str2.length());
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static int m4134(int i2, String str) {
        while (true) {
            i2++;
            if (i2 >= str.length()) {
                return -1;
            }
            if (str.charAt(i2) == '/' && !m4127(i2, str)) {
                return i2;
            }
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static ArrayList m4135(String str, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i2 = 0;
        Character ch = null;
        while (i2 < length) {
            while (i2 < length && Character.isWhitespace(str.charAt(i2))) {
                i2++;
            }
            if (i2 == length) {
                break;
            }
            char charAt = str.charAt(i2);
            if (charAt == '\'' || charAt == '\"' || (z2 && charAt == '`')) {
                int i3 = i2 + 1;
                int i4 = i3;
                while (true) {
                    if (i4 >= length) {
                        i4 = -1;
                        break;
                    }
                    if (str.charAt(i4) == charAt && !m4127(i4, str)) {
                        break;
                    }
                    i4++;
                }
                int i5 = i4 + 1;
                if (i4 != -1) {
                    while (i5 < length && Character.isWhitespace(str.charAt(i5))) {
                        i5++;
                    }
                }
                if (i4 != -1 && (i5 == length || str.charAt(i5) == ',')) {
                    if (z) {
                        if (ch == null) {
                            ch = Character.valueOf(charAt);
                        } else if (ch.charValue() != charAt) {
                        }
                    }
                    arrayList.add(m4139(charAt, str.substring(i3, i4)));
                    if (i5 < length) {
                        i5++;
                        if (z) {
                            int i6 = i5;
                            while (i6 < length && Character.isWhitespace(str.charAt(i6))) {
                                i6++;
                            }
                            if (i6 == length) {
                            }
                        }
                    }
                    i2 = i5;
                } else if (z) {
                }
                return null;
            }
            if (z) {
                return null;
            }
            int i7 = i2;
            while (i7 < length && (str.charAt(i7) != ',' || m4127(i7, str))) {
                i7++;
            }
            arrayList.add(m4139(',', str.substring(i2, i7).trim()));
            if (i7 < length) {
                i7++;
            }
            i2 = i7;
        }
        if (z) {
            return arrayList;
        }
        for (int i8 = length - 1; i8 >= 0; i8--) {
            if (!Character.isWhitespace(str.charAt(i8))) {
                if (str.charAt(i8) != ',' || m4127(i8, str)) {
                    return arrayList;
                }
                arrayList.add("");
                return arrayList;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
    
        if (r8 == r3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
    
        if (r1.length() <= 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
    
        r1.append(',');
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        r1.append((java.lang.CharSequence) r10, r2, r8);
        r2 = r10.charAt(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
    
        if (r2 != '|') goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (r2 != ']') goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        if (r8 >= r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        if (r10.charAt(r8) != '#') goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        r1.append((java.lang.CharSequence) r10, r8, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        return r1.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return null;
     */
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m4136(String str) {
        int i2;
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i3 = 9;
        while (true) {
            int i4 = (i3 >= length || str.charAt(i3) != '~') ? i3 : i3 + 1;
            if (i4 >= length || str.charAt(i4) != '/') {
                i2 = i4;
                while (i2 < length && str.charAt(i2) != '|' && str.charAt(i2) != ']' && str.charAt(i2) != ',') {
                    i2++;
                }
            } else {
                int m4134 = m4134(i4, str);
                if (m4134 == -1) {
                    return null;
                }
                i2 = m4134 + 1;
            }
            return null;
            i3 = i2 + 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x005d -> B:11:0x005f). Please report as a decompilation issue!!! */
    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String[] m4137(String str) {
        int indexOf;
        int i2;
        String trim;
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            int i4 = str.charAt(i3) == '~' ? i3 + 1 : i3;
            if (i4 >= length) {
                return null;
            }
            if (str.charAt(i4) == '/') {
                indexOf = m4134(i4, str);
                if (indexOf == -1) {
                    return null;
                }
                indexOf++;
                if (indexOf < length) {
                    if (!Character.isWhitespace(str.charAt(indexOf))) {
                        if (str.charAt(indexOf) != ',') {
                            return null;
                        }
                    }
                    indexOf++;
                    if (indexOf < length) {
                    }
                }
                trim = str.substring(i3, indexOf).trim();
                if (trim.length() != 0) {
                    return null;
                }
                arrayList.add(trim);
                if (indexOf == length) {
                    break;
                }
                i3 = indexOf + 1;
                if (i3 == length) {
                    return null;
                }
            } else {
                if (e.m4991(i4, str, "[$domain=/")) {
                    int m4134 = m4134(i4 + 9, str);
                    if (m4134 == -1 || (i2 = m4134 + 1) >= length || str.charAt(i2) != ']') {
                        return null;
                    }
                    indexOf = m4134 + 2;
                } else {
                    indexOf = str.indexOf(44, i4);
                    if (indexOf == -1) {
                        indexOf = length;
                    }
                }
                if (indexOf < length) {
                }
                trim = str.substring(i3, indexOf).trim();
                if (trim.length() != 0) {
                }
            }
        }
        if (arrayList.size() != 0) {
            return (String[]) arrayList.toArray(new String[0]);
        }
        return null;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static String m4138(String str, l80 l80Var, boolean z, boolean z2, int i2) {
        idm.internet.download.manager.adblocker.a m10901;
        String str2 = "remove-attr";
        int m7991 = oy.m7991(str, "remove-attr");
        if (m7991 == -1) {
            m7991 = oy.m7991(str, "remove-class");
            str2 = "remove-class";
        }
        if (m7991 == -1) {
            return null;
        }
        boolean equals = "remove-class".equals(str2);
        String m7989 = oy.m7989(m7991, str, str2);
        String substring = str.substring(0, oy.m8005(0, m7991, str));
        String m8007 = oy.m8007(substring);
        if (m8007 != null) {
            substring = m8007;
        }
        if (m7989 != null) {
            int i3 = 0;
            while (true) {
                if (i3 < m7989.length()) {
                    char charAt = m7989.charAt(i3);
                    if ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && ((charAt < '0' || charAt > '9') && charAt != '-' && charAt != '_' && (equals || (charAt != ':' && charAt != '.'))))) {
                        break;
                    }
                    i3++;
                } else if (m7989.length() > 0 && oy.m8016(substring) && !m4128(substring) && oy.m8001(i2, substring) != -1 && ((!equals || oy.m7997(0, substring) == substring.length()) && ((z || (l80Var != null && l80Var.m6719())) && (m10901 = idm.internet.download.manager.adblocker.b.m10901(1, str2)) != null && (z || !m10901.f18054 || z2)))) {
                    ArrayList arrayList = new ArrayList(3);
                    arrayList.add(m7989);
                    arrayList.add(substring);
                    arrayList.add("stay");
                    return m4131("\u0001\u0002\u0003", m10901.f18056, arrayList);
                }
            }
        }
        return "";
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static String m4139(char c, String str) {
        StringBuilder sb = null;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (str.charAt(i3) == c && m4127(i3, str)) {
                if (sb == null) {
                    sb = new StringBuilder(str.length());
                }
                sb.append((CharSequence) str, i2, i3 - 1);
                sb.append(c);
                i2 = i3 + 1;
            }
        }
        if (sb == null) {
            return str;
        }
        sb.append((CharSequence) str, i2, str.length());
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x043f, code lost:
    
        if (r1.startsWith("href=\"", 2) != false) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0458, code lost:
    
        if (r1.startsWith("href=\"", 1) != false) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x03bf, code lost:
    
        if (r0 == 1) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x032e, code lost:
    
        if (i.oy.m8010(r3) != false) goto L233;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0396 A[Catch: all -> 0x046a, TryCatch #0 {all -> 0x046a, blocks: (B:3:0x0008, B:5:0x0012, B:7:0x0019, B:9:0x0022, B:11:0x002c, B:13:0x00b5, B:15:0x00bd, B:17:0x00c3, B:20:0x00ce, B:25:0x00da, B:32:0x00ed, B:34:0x00f5, B:36:0x00fd, B:38:0x0104, B:40:0x010e, B:42:0x0111, B:44:0x0116, B:47:0x011e, B:49:0x0122, B:55:0x0138, B:57:0x0146, B:59:0x0152, B:61:0x0158, B:64:0x0160, B:68:0x03c9, B:70:0x03d5, B:71:0x03d7, B:73:0x03df, B:75:0x03e6, B:77:0x03f1, B:78:0x03f7, B:80:0x03fe, B:83:0x0406, B:85:0x040c, B:88:0x0413, B:97:0x042f, B:99:0x0435, B:101:0x043b, B:103:0x045a, B:106:0x0447, B:108:0x044e, B:110:0x0454, B:114:0x045c, B:118:0x0168, B:120:0x0174, B:122:0x017a, B:124:0x0180, B:128:0x0205, B:130:0x0140, B:51:0x0132, B:137:0x018e, B:139:0x019b, B:141:0x01a3, B:143:0x01aa, B:145:0x01b4, B:147:0x01b7, B:150:0x01bf, B:152:0x01c7, B:154:0x01d3, B:156:0x01d9, B:159:0x01e1, B:162:0x01e9, B:164:0x01f5, B:166:0x01fb, B:171:0x020c, B:173:0x0212, B:176:0x021a, B:177:0x0228, B:179:0x0233, B:181:0x023d, B:185:0x0244, B:190:0x0256, B:192:0x025a, B:194:0x0390, B:196:0x0396, B:198:0x039c, B:201:0x03a3, B:206:0x03af, B:208:0x03b5, B:214:0x03c1, B:217:0x026a, B:219:0x026e, B:220:0x027c, B:222:0x0287, B:224:0x0291, B:226:0x0295, B:228:0x029d, B:237:0x0330, B:239:0x0336, B:241:0x033c, B:243:0x0342, B:248:0x0357, B:250:0x0363, B:252:0x0369, B:254:0x0377, B:255:0x0379, B:257:0x031b, B:260:0x0302, B:263:0x02ab, B:265:0x0300, B:275:0x02bf, B:280:0x02c8, B:287:0x02d3, B:290:0x02dd, B:295:0x02ef, B:299:0x02f6, B:304:0x02f9, B:312:0x024e, B:316:0x0034, B:318:0x003c, B:320:0x0043, B:322:0x004b, B:325:0x0050, B:327:0x0058, B:329:0x005c, B:331:0x0064, B:332:0x0069, B:334:0x0071, B:336:0x0076, B:338:0x007e, B:339:0x0085, B:341:0x008d, B:342:0x0094, B:344:0x009c, B:345:0x00a4, B:347:0x00ac), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03d5 A[Catch: all -> 0x046a, TryCatch #0 {all -> 0x046a, blocks: (B:3:0x0008, B:5:0x0012, B:7:0x0019, B:9:0x0022, B:11:0x002c, B:13:0x00b5, B:15:0x00bd, B:17:0x00c3, B:20:0x00ce, B:25:0x00da, B:32:0x00ed, B:34:0x00f5, B:36:0x00fd, B:38:0x0104, B:40:0x010e, B:42:0x0111, B:44:0x0116, B:47:0x011e, B:49:0x0122, B:55:0x0138, B:57:0x0146, B:59:0x0152, B:61:0x0158, B:64:0x0160, B:68:0x03c9, B:70:0x03d5, B:71:0x03d7, B:73:0x03df, B:75:0x03e6, B:77:0x03f1, B:78:0x03f7, B:80:0x03fe, B:83:0x0406, B:85:0x040c, B:88:0x0413, B:97:0x042f, B:99:0x0435, B:101:0x043b, B:103:0x045a, B:106:0x0447, B:108:0x044e, B:110:0x0454, B:114:0x045c, B:118:0x0168, B:120:0x0174, B:122:0x017a, B:124:0x0180, B:128:0x0205, B:130:0x0140, B:51:0x0132, B:137:0x018e, B:139:0x019b, B:141:0x01a3, B:143:0x01aa, B:145:0x01b4, B:147:0x01b7, B:150:0x01bf, B:152:0x01c7, B:154:0x01d3, B:156:0x01d9, B:159:0x01e1, B:162:0x01e9, B:164:0x01f5, B:166:0x01fb, B:171:0x020c, B:173:0x0212, B:176:0x021a, B:177:0x0228, B:179:0x0233, B:181:0x023d, B:185:0x0244, B:190:0x0256, B:192:0x025a, B:194:0x0390, B:196:0x0396, B:198:0x039c, B:201:0x03a3, B:206:0x03af, B:208:0x03b5, B:214:0x03c1, B:217:0x026a, B:219:0x026e, B:220:0x027c, B:222:0x0287, B:224:0x0291, B:226:0x0295, B:228:0x029d, B:237:0x0330, B:239:0x0336, B:241:0x033c, B:243:0x0342, B:248:0x0357, B:250:0x0363, B:252:0x0369, B:254:0x0377, B:255:0x0379, B:257:0x031b, B:260:0x0302, B:263:0x02ab, B:265:0x0300, B:275:0x02bf, B:280:0x02c8, B:287:0x02d3, B:290:0x02dd, B:295:0x02ef, B:299:0x02f6, B:304:0x02f9, B:312:0x024e, B:316:0x0034, B:318:0x003c, B:320:0x0043, B:322:0x004b, B:325:0x0050, B:327:0x0058, B:329:0x005c, B:331:0x0064, B:332:0x0069, B:334:0x0071, B:336:0x0076, B:338:0x007e, B:339:0x0085, B:341:0x008d, B:342:0x0094, B:344:0x009c, B:345:0x00a4, B:347:0x00ac), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x03df A[Catch: all -> 0x046a, TryCatch #0 {all -> 0x046a, blocks: (B:3:0x0008, B:5:0x0012, B:7:0x0019, B:9:0x0022, B:11:0x002c, B:13:0x00b5, B:15:0x00bd, B:17:0x00c3, B:20:0x00ce, B:25:0x00da, B:32:0x00ed, B:34:0x00f5, B:36:0x00fd, B:38:0x0104, B:40:0x010e, B:42:0x0111, B:44:0x0116, B:47:0x011e, B:49:0x0122, B:55:0x0138, B:57:0x0146, B:59:0x0152, B:61:0x0158, B:64:0x0160, B:68:0x03c9, B:70:0x03d5, B:71:0x03d7, B:73:0x03df, B:75:0x03e6, B:77:0x03f1, B:78:0x03f7, B:80:0x03fe, B:83:0x0406, B:85:0x040c, B:88:0x0413, B:97:0x042f, B:99:0x0435, B:101:0x043b, B:103:0x045a, B:106:0x0447, B:108:0x044e, B:110:0x0454, B:114:0x045c, B:118:0x0168, B:120:0x0174, B:122:0x017a, B:124:0x0180, B:128:0x0205, B:130:0x0140, B:51:0x0132, B:137:0x018e, B:139:0x019b, B:141:0x01a3, B:143:0x01aa, B:145:0x01b4, B:147:0x01b7, B:150:0x01bf, B:152:0x01c7, B:154:0x01d3, B:156:0x01d9, B:159:0x01e1, B:162:0x01e9, B:164:0x01f5, B:166:0x01fb, B:171:0x020c, B:173:0x0212, B:176:0x021a, B:177:0x0228, B:179:0x0233, B:181:0x023d, B:185:0x0244, B:190:0x0256, B:192:0x025a, B:194:0x0390, B:196:0x0396, B:198:0x039c, B:201:0x03a3, B:206:0x03af, B:208:0x03b5, B:214:0x03c1, B:217:0x026a, B:219:0x026e, B:220:0x027c, B:222:0x0287, B:224:0x0291, B:226:0x0295, B:228:0x029d, B:237:0x0330, B:239:0x0336, B:241:0x033c, B:243:0x0342, B:248:0x0357, B:250:0x0363, B:252:0x0369, B:254:0x0377, B:255:0x0379, B:257:0x031b, B:260:0x0302, B:263:0x02ab, B:265:0x0300, B:275:0x02bf, B:280:0x02c8, B:287:0x02d3, B:290:0x02dd, B:295:0x02ef, B:299:0x02f6, B:304:0x02f9, B:312:0x024e, B:316:0x0034, B:318:0x003c, B:320:0x0043, B:322:0x004b, B:325:0x0050, B:327:0x0058, B:329:0x005c, B:331:0x0064, B:332:0x0069, B:334:0x0071, B:336:0x0076, B:338:0x007e, B:339:0x0085, B:341:0x008d, B:342:0x0094, B:344:0x009c, B:345:0x00a4, B:347:0x00ac), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03f1 A[Catch: all -> 0x046a, TryCatch #0 {all -> 0x046a, blocks: (B:3:0x0008, B:5:0x0012, B:7:0x0019, B:9:0x0022, B:11:0x002c, B:13:0x00b5, B:15:0x00bd, B:17:0x00c3, B:20:0x00ce, B:25:0x00da, B:32:0x00ed, B:34:0x00f5, B:36:0x00fd, B:38:0x0104, B:40:0x010e, B:42:0x0111, B:44:0x0116, B:47:0x011e, B:49:0x0122, B:55:0x0138, B:57:0x0146, B:59:0x0152, B:61:0x0158, B:64:0x0160, B:68:0x03c9, B:70:0x03d5, B:71:0x03d7, B:73:0x03df, B:75:0x03e6, B:77:0x03f1, B:78:0x03f7, B:80:0x03fe, B:83:0x0406, B:85:0x040c, B:88:0x0413, B:97:0x042f, B:99:0x0435, B:101:0x043b, B:103:0x045a, B:106:0x0447, B:108:0x044e, B:110:0x0454, B:114:0x045c, B:118:0x0168, B:120:0x0174, B:122:0x017a, B:124:0x0180, B:128:0x0205, B:130:0x0140, B:51:0x0132, B:137:0x018e, B:139:0x019b, B:141:0x01a3, B:143:0x01aa, B:145:0x01b4, B:147:0x01b7, B:150:0x01bf, B:152:0x01c7, B:154:0x01d3, B:156:0x01d9, B:159:0x01e1, B:162:0x01e9, B:164:0x01f5, B:166:0x01fb, B:171:0x020c, B:173:0x0212, B:176:0x021a, B:177:0x0228, B:179:0x0233, B:181:0x023d, B:185:0x0244, B:190:0x0256, B:192:0x025a, B:194:0x0390, B:196:0x0396, B:198:0x039c, B:201:0x03a3, B:206:0x03af, B:208:0x03b5, B:214:0x03c1, B:217:0x026a, B:219:0x026e, B:220:0x027c, B:222:0x0287, B:224:0x0291, B:226:0x0295, B:228:0x029d, B:237:0x0330, B:239:0x0336, B:241:0x033c, B:243:0x0342, B:248:0x0357, B:250:0x0363, B:252:0x0369, B:254:0x0377, B:255:0x0379, B:257:0x031b, B:260:0x0302, B:263:0x02ab, B:265:0x0300, B:275:0x02bf, B:280:0x02c8, B:287:0x02d3, B:290:0x02dd, B:295:0x02ef, B:299:0x02f6, B:304:0x02f9, B:312:0x024e, B:316:0x0034, B:318:0x003c, B:320:0x0043, B:322:0x004b, B:325:0x0050, B:327:0x0058, B:329:0x005c, B:331:0x0064, B:332:0x0069, B:334:0x0071, B:336:0x0076, B:338:0x007e, B:339:0x0085, B:341:0x008d, B:342:0x0094, B:344:0x009c, B:345:0x00a4, B:347:0x00ac), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03fe A[Catch: all -> 0x046a, TryCatch #0 {all -> 0x046a, blocks: (B:3:0x0008, B:5:0x0012, B:7:0x0019, B:9:0x0022, B:11:0x002c, B:13:0x00b5, B:15:0x00bd, B:17:0x00c3, B:20:0x00ce, B:25:0x00da, B:32:0x00ed, B:34:0x00f5, B:36:0x00fd, B:38:0x0104, B:40:0x010e, B:42:0x0111, B:44:0x0116, B:47:0x011e, B:49:0x0122, B:55:0x0138, B:57:0x0146, B:59:0x0152, B:61:0x0158, B:64:0x0160, B:68:0x03c9, B:70:0x03d5, B:71:0x03d7, B:73:0x03df, B:75:0x03e6, B:77:0x03f1, B:78:0x03f7, B:80:0x03fe, B:83:0x0406, B:85:0x040c, B:88:0x0413, B:97:0x042f, B:99:0x0435, B:101:0x043b, B:103:0x045a, B:106:0x0447, B:108:0x044e, B:110:0x0454, B:114:0x045c, B:118:0x0168, B:120:0x0174, B:122:0x017a, B:124:0x0180, B:128:0x0205, B:130:0x0140, B:51:0x0132, B:137:0x018e, B:139:0x019b, B:141:0x01a3, B:143:0x01aa, B:145:0x01b4, B:147:0x01b7, B:150:0x01bf, B:152:0x01c7, B:154:0x01d3, B:156:0x01d9, B:159:0x01e1, B:162:0x01e9, B:164:0x01f5, B:166:0x01fb, B:171:0x020c, B:173:0x0212, B:176:0x021a, B:177:0x0228, B:179:0x0233, B:181:0x023d, B:185:0x0244, B:190:0x0256, B:192:0x025a, B:194:0x0390, B:196:0x0396, B:198:0x039c, B:201:0x03a3, B:206:0x03af, B:208:0x03b5, B:214:0x03c1, B:217:0x026a, B:219:0x026e, B:220:0x027c, B:222:0x0287, B:224:0x0291, B:226:0x0295, B:228:0x029d, B:237:0x0330, B:239:0x0336, B:241:0x033c, B:243:0x0342, B:248:0x0357, B:250:0x0363, B:252:0x0369, B:254:0x0377, B:255:0x0379, B:257:0x031b, B:260:0x0302, B:263:0x02ab, B:265:0x0300, B:275:0x02bf, B:280:0x02c8, B:287:0x02d3, B:290:0x02dd, B:295:0x02ef, B:299:0x02f6, B:304:0x02f9, B:312:0x024e, B:316:0x0034, B:318:0x003c, B:320:0x0043, B:322:0x004b, B:325:0x0050, B:327:0x0058, B:329:0x005c, B:331:0x0064, B:332:0x0069, B:334:0x0071, B:336:0x0076, B:338:0x007e, B:339:0x0085, B:341:0x008d, B:342:0x0094, B:344:0x009c, B:345:0x00a4, B:347:0x00ac), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0428  */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v46 */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static cy m4140(int i2, String str, boolean z) {
        String str2;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String[] strArr;
        l80 l80Var;
        int i4;
        int i5;
        String substring;
        String substring2;
        String str3;
        String str4;
        String str5;
        cy cyVar;
        int m7996;
        int i6;
        boolean z8;
        String str6;
        String str7;
        ?? r22;
        ArrayList m4135;
        idm.internet.download.manager.adblocker.a m10901;
        String str8;
        boolean z9;
        boolean z10;
        int i7;
        char charAt;
        char c;
        boolean z11;
        boolean z12;
        l80 m6712;
        try {
            if (!str.startsWith("[$domain=") || (str2 = m4136(str)) == null) {
                str2 = str;
            }
            int indexOf = str2.indexOf(35);
            if (indexOf != -1) {
                int i8 = 1;
                if (e.m4991(indexOf, str2, "#@%#")) {
                    i3 = indexOf + 4;
                    z5 = true;
                    z6 = true;
                    z2 = false;
                    z4 = false;
                } else {
                    if (e.m4991(indexOf, str2, "#%#")) {
                        i3 = indexOf + 3;
                        z7 = true;
                        z2 = false;
                        z4 = false;
                    } else {
                        if (e.m4991(indexOf, str2, "#@$?#")) {
                            i3 = indexOf + 5;
                            z2 = true;
                        } else {
                            if (e.m4991(indexOf, str2, "#$?#")) {
                                i3 = indexOf + 4;
                                z2 = true;
                            } else if (e.m4991(indexOf, str2, "#@?#")) {
                                i3 = indexOf + 4;
                                z2 = true;
                                z4 = false;
                                z7 = false;
                            } else {
                                if (e.m4991(indexOf, str2, "#?#")) {
                                    i3 = indexOf + 3;
                                    z2 = true;
                                    z3 = false;
                                } else if (e.m4991(indexOf, str2, "#@$#")) {
                                    i3 = indexOf + 4;
                                    z4 = true;
                                    z5 = true;
                                    z2 = false;
                                    z6 = false;
                                } else if (e.m4991(indexOf, str2, "#$#")) {
                                    i3 = indexOf + 3;
                                    z2 = false;
                                } else if (e.m4991(indexOf, str2, "#@#")) {
                                    i3 = indexOf + 3;
                                    z3 = true;
                                    z2 = false;
                                } else if (e.m4991(indexOf, str2, "##")) {
                                    i3 = indexOf + 2;
                                    z2 = false;
                                }
                                z6 = false;
                                z5 = z3;
                                z4 = false;
                            }
                            z4 = true;
                            z5 = false;
                            z6 = false;
                        }
                        z4 = z2;
                        z7 = false;
                    }
                    z6 = z7;
                    z5 = z2;
                }
                String substring3 = indexOf > 0 ? str2.substring(0, indexOf) : null;
                if (substring3 != null) {
                    strArr = m4137(substring3);
                    l80Var = (strArr == null || (m6712 = l80.m6712(strArr)) == null) ? null : m6712;
                } else {
                    strArr = null;
                }
                if (i3 < str2.length() && (z6 || z4 || z2 || str2.charAt(i3) != '^')) {
                    String str9 = "";
                    if (z6 || z4 || z2 || !e.m4991(i3, str2, "+js")) {
                        if (z6) {
                            ?? r14 = (z5 ? 1 : 0) | 2;
                            String substring4 = str2.substring(i3);
                            if (substring4.startsWith("//scriptlet")) {
                                if (substring4.startsWith("//scriptlet(")) {
                                    int length = substring4.length() - 1;
                                    while (true) {
                                        if (length < 0) {
                                            break;
                                        }
                                        if (Character.isWhitespace(substring4.charAt(length))) {
                                            length--;
                                        } else if (substring4.charAt(length) == ')' && ((length <= 0 || substring4.charAt(length - 1) != '\\') && (m4135 = m4135(substring4.substring(12, length), true, false)) != null)) {
                                            if (m4135.size() != 0) {
                                                String str10 = (String) m4135.remove(0);
                                                if (!m4126(str10) && (m10901 = idm.internet.download.manager.adblocker.b.m10901(2, str10)) != null && (e.m4993(r14 == true ? 1 : 0, 1) || z)) {
                                                    str8 = "\u0002\u0003\u0001";
                                                    z9 = r14;
                                                }
                                            } else if (e.m4993(r14 == true ? 1 : 0, 1) && l80Var != null) {
                                                z11 = r14;
                                                if (!l80Var.m6719()) {
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (!m4126(substring4) && (e.m4993(r14 == true ? 1 : 0, 1) || z)) {
                                str9 = "\u0003\u0001\u0002".concat(substring4);
                                z11 = r14;
                            }
                            r22 = 0;
                            str4 = str9;
                            str6 = null;
                            str7 = null;
                            z10 = z11;
                            i7 = z10;
                            if (e.f4764.matcher(str4).find()) {
                                i7 = (z10 ? 1 : 0) | 4;
                            }
                            if (!e.m4993(i7 == true ? 1 : 0, 64) && !e.m4993(i7 == true ? 1 : 0, 2)) {
                                charAt = str4.charAt(0);
                                char charAt2 = str4.length() <= 1 ? str4.charAt(1) : (char) 0;
                                char charAt3 = str4.length() > 2 ? str4.charAt(2) : (char) 0;
                                if (charAt != '.' && m4125(str4)) {
                                    i7 = (i7 == true ? 1 : 0) | '\b';
                                } else if (charAt == '#' || !m4125(str4)) {
                                    if (charAt == 'a') {
                                        c = '[';
                                        if (charAt2 == '[') {
                                            if (charAt3 == 'h') {
                                                if (!str4.startsWith("href^=\"", 2)) {
                                                    if (!str4.startsWith("href*=\"", 2)) {
                                                    }
                                                }
                                                i7 = (i7 == true ? 1 : 0) | ' ';
                                            }
                                        }
                                        if (charAt == c) {
                                            if (charAt2 == 'h') {
                                                if (str4.startsWith("href^=\"", 1)) {
                                                    if (str4.startsWith("href*=\"", 1)) {
                                                    }
                                                }
                                                i7 = (i7 == true ? 1 : 0) | ' ';
                                            }
                                        }
                                    }
                                    c = '[';
                                    if (charAt == c) {
                                    }
                                } else {
                                    i7 = (i7 == true ? 1 : 0) | 16;
                                }
                            }
                            cyVar = new cy(i7, str4, l80Var, str6, str7, r22);
                        } else {
                            String substring5 = str2.substring(i3);
                            int length2 = substring5.length() - 1;
                            while (length2 >= 0 && Character.isWhitespace(substring5.charAt(length2))) {
                                length2--;
                            }
                            qm m8014 = (z4 || (length2 >= 0 && substring5.charAt(length2) == '}')) ? oy.m8014(substring5, z4) : null;
                            if (z4) {
                                if (m8014 != null && !m8014.f12392) {
                                    str4 = (String) m8014.f12393;
                                    str3 = (String) m8014.f12394;
                                    str5 = (String) m8014.f12391;
                                }
                            } else if (m8014 == null) {
                                HashMap hashMap = oy.f11398;
                                int length3 = substring5.length();
                                int i9 = 0;
                                int i10 = 0;
                                int i11 = 0;
                                while (true) {
                                    if (i9 < length3) {
                                        char charAt4 = substring5.charAt(i9);
                                        i4 = i8;
                                        if (charAt4 == '/' && (i6 = i9 + 1) < length3 && substring5.charAt(i6) == '*') {
                                            i9 = oy.m7995(i9 + 2, length3, substring5);
                                            if (i9 == -1) {
                                                break;
                                            }
                                            i9++;
                                            i8 = i4;
                                        } else if (charAt4 == '\\') {
                                            m7996 = oy.m8003(i9, substring5, false, length3);
                                            if (m7996 == -1) {
                                                break;
                                            }
                                            i9 = m7996 - 1;
                                            i9++;
                                            i8 = i4;
                                        } else if (charAt4 == '\'' || charAt4 == '\"') {
                                            m7996 = oy.m7996(i9, length3, substring5);
                                            if (m7996 == -1) {
                                                break;
                                            }
                                            i9 = m7996 - 1;
                                            i9++;
                                            i8 = i4;
                                        } else {
                                            if (charAt4 == '[') {
                                                i10++;
                                            } else if (charAt4 == ']') {
                                                if (i10 == 0) {
                                                    break;
                                                }
                                                i10--;
                                            } else if (i10 != 0) {
                                                continue;
                                            } else if (charAt4 == ':' && i11 == 0 && oy.O(i9 + 1, substring5, "style(")) {
                                                if (oy.m8000(i9 + 6, length3, substring5) == length3 - 1) {
                                                    i5 = -2;
                                                }
                                            } else if (charAt4 == '(') {
                                                i11++;
                                            } else if (charAt4 == ')') {
                                                if (i11 == 0) {
                                                    break;
                                                }
                                                i11--;
                                            } else {
                                                continue;
                                            }
                                            i9++;
                                            i8 = i4;
                                        }
                                    } else {
                                        i4 = i8;
                                        if (i10 == 0 && i11 == 0) {
                                            i5 = -2;
                                            i9 = -1;
                                        }
                                    }
                                    if (oy.m8016(str4)) {
                                    }
                                }
                                i5 = -2;
                                i9 = -2;
                                if (i9 != i5) {
                                    if (i9 == -1) {
                                        substring = substring5;
                                        substring2 = null;
                                    } else {
                                        substring = substring5.substring(0, i9);
                                        substring2 = substring5.substring(i9 + 7, substring5.length() - 1);
                                    }
                                    int m7991 = oy.m7991(substring, "matches-media");
                                    if (m7991 > 0) {
                                        String m7989 = oy.m7989(m7991, substring, "matches-media");
                                        if (m7989 != null && oy.m8009(m7989)) {
                                            String substring6 = substring.substring(0, oy.m8005(0, m7991, substring));
                                            if (substring2 == null) {
                                                substring2 = "display:none!important";
                                            }
                                            String str11 = substring2;
                                            str5 = m7989;
                                            str4 = substring6;
                                            str3 = str11;
                                        }
                                    } else {
                                        if (substring2 == null) {
                                            String m4138 = m4138(substring, l80Var, e.m4993(z5 ? 1 : 0, i4), z, i2);
                                            if (m4138 != null) {
                                                if (m4138.length() != 0) {
                                                    int i12 = (z5 ? 1 : 0) | 258;
                                                    if (e.f4764.matcher(m4138).find()) {
                                                        i12 = (z5 ? 1 : 0) | 262;
                                                    }
                                                    cyVar = new cy(i12, m4138, l80Var, null, null, false);
                                                }
                                            }
                                        }
                                        str3 = substring2;
                                        str4 = substring;
                                        str5 = null;
                                    }
                                }
                            } else if (!m8014.f12392) {
                                str4 = (String) m8014.f12393;
                                str3 = (String) m8014.f12394;
                                str5 = (String) m8014.f12391;
                                if (oy.m8016(str4)) {
                                    String m8007 = oy.m8007(str4);
                                    if (m8007 != null) {
                                        if (m8007.length() != 0) {
                                            str4 = m8007;
                                        }
                                    }
                                    String m8004 = oy.m8004(str4);
                                    boolean z13 = m8004 != null;
                                    if (z13) {
                                        str4 = m8004;
                                    }
                                    if (!m4128(str4) && (r0 = oy.m8001(i2, str4)) != -1) {
                                        if (!z13) {
                                            z8 = z5;
                                        }
                                        z8 = (z5 ? 1 : 0) | 128;
                                        str6 = str3;
                                        str7 = str5;
                                        r22 = i8;
                                        z10 = z8;
                                        i7 = z10;
                                        if (e.f4764.matcher(str4).find()) {
                                        }
                                        if (!e.m4993(i7 == true ? 1 : 0, 64)) {
                                            charAt = str4.charAt(0);
                                            if (str4.length() <= 1) {
                                            }
                                            if (str4.length() > 2) {
                                            }
                                            if (charAt != '.') {
                                            }
                                            if (charAt == '#') {
                                            }
                                            if (charAt == 'a') {
                                            }
                                            c = '[';
                                            if (charAt == c) {
                                            }
                                        }
                                        cyVar = new cy(i7, str4, l80Var, str6, str7, r22);
                                    }
                                }
                            }
                            i8 = 0;
                            if (oy.m8016(str4)) {
                            }
                        }
                    } else if (e.m4991(i3, str2, "+js(")) {
                        int length4 = str2.length() - 1;
                        while (length4 >= i3 && Character.isWhitespace(str2.charAt(length4))) {
                            length4--;
                        }
                        if (length4 - i3 >= 4 && str2.charAt(length4) == ')') {
                            if (strArr != null) {
                                for (String str12 : strArr) {
                                    if ("*".equals(str12.trim())) {
                                        z12 = true;
                                        break;
                                    }
                                }
                            }
                            z12 = false;
                            if ((l80Var != null && l80Var.m6718()) || z12 || e.m4993(z5 ? 1 : 0, 1)) {
                                ?? r142 = (z5 ? 1 : 0) | 2;
                                m4135 = m4135(str2.substring(i3 + 4, length4), false, true);
                                if (m4135 != null) {
                                    if (m4135.size() != 0) {
                                        String str13 = (String) m4135.remove(0);
                                        if (!m4126(str13) && (m10901 = idm.internet.download.manager.adblocker.b.m10901(1, str13)) != null && (e.m4993(r142 == true ? 1 : 0, 1) || !m10901.f18054 || z)) {
                                            str8 = "\u0001\u0002\u0003";
                                            z9 = r142;
                                            str9 = m4131(str8, m10901.f18056, m4135);
                                            z11 = z9;
                                            r22 = 0;
                                            str4 = str9;
                                            str6 = null;
                                            str7 = null;
                                            z10 = z11;
                                            i7 = z10;
                                            if (e.f4764.matcher(str4).find()) {
                                            }
                                            if (!e.m4993(i7 == true ? 1 : 0, 64)) {
                                            }
                                            cyVar = new cy(i7, str4, l80Var, str6, str7, r22);
                                        }
                                    } else if (e.m4993(r142 == true ? 1 : 0, 1) && l80Var != null) {
                                        z11 = r142;
                                        if (!l80Var.m6719()) {
                                        }
                                        r22 = 0;
                                        str4 = str9;
                                        str6 = null;
                                        str7 = null;
                                        z10 = z11;
                                        i7 = z10;
                                        if (e.f4764.matcher(str4).find()) {
                                        }
                                        if (!e.m4993(i7 == true ? 1 : 0, 64)) {
                                        }
                                        cyVar = new cy(i7, str4, l80Var, str6, str7, r22);
                                    }
                                }
                            }
                        }
                    }
                    return cyVar;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final boolean m4141() {
        return e.m4993(this.f3924, 1);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean m4142() {
        l80 l80Var;
        return m4141() && !m4144() && ((l80Var = this.f3925) == null || !l80Var.m6718());
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final boolean m4143() {
        return e.m4993(this.f3924, Barcode.QR_CODE);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean m4144() {
        return e.m4993(this.f3924, 2);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int m4145() {
        Integer num = this.f3922;
        if (num == null) {
            int i2 = (this.f3924 & 255) ^ 168547;
            int i3 = 0;
            while (true) {
                String str = this.f3923;
                if (i3 >= str.length()) {
                    break;
                }
                i2 = (i2 * 31) ^ str.charAt(i3);
                i3++;
            }
            l80 l80Var = this.f3925;
            if (l80Var != null) {
                i2 = l80Var.m6716(i2);
            }
            String str2 = this.f3919;
            if (str2 != null) {
                for (int i4 = 0; i4 < str2.length(); i4++) {
                    i2 = (i2 * 31) ^ str2.charAt(i4);
                }
            }
            String str3 = this.f3917;
            if (str3 != null) {
                for (int i5 = 0; i5 < str3.length(); i5++) {
                    i2 = (i2 * 31) ^ str3.charAt(i5);
                }
            }
            if (this.f3918) {
                i2 = (i2 * 31) ^ 1;
            }
            num = Integer.valueOf(i2);
            this.f3922 = num;
        }
        return num.intValue();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [int, byte] */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final int m4146() {
        int m5010;
        boolean m4993 = e.m4993(this.f3924, 4);
        String str = this.f3923;
        if (m4993) {
            int length = e.m4997(str).length();
            m5010 = (length <= 127 ? 1 : 5) + length + 2;
        } else {
            m5010 = e.m5010(str) + 2;
        }
        l80 l80Var = this.f3925;
        if (l80Var != null) {
            m5010 += l80Var.m6720();
        }
        byte b = this.f3921;
        String str2 = this.f3917;
        String str3 = this.f3919;
        byte b2 = b;
        if (b == 0) {
            ?? r0 = 2 >>> (m4129(str3, str2) ? 1 : 0);
            this.f3921 = r0;
            b2 = r0;
        }
        boolean z = b2 == 2;
        if (str3 != null || z) {
            m5010 += e.m5010(z ? "" : oy.m8013(str3));
        }
        return (str2 == null || z) ? m5010 : m5010 + e.m5010(oy.m8013(str2));
    }

    @Override // i.b01
    /* renamed from: ۦۖۨ */
    public final boolean mo3575() {
        return false;
    }

    @Override // i.b01
    /* renamed from: ۦۖ۫ */
    public final void mo3576() {
        this.f3920 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a6  */
    @Override // i.b01
    /* renamed from: ۦۖ۬ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[][] mo3577() {
        char charAt;
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        int indexOf;
        int[][] iArr = this.f3920;
        if (iArr != null) {
            return iArr;
        }
        ArrayList arrayList = new ArrayList();
        int[][] iArr2 = f3916;
        l80 l80Var = this.f3925;
        if (l80Var != null && l80Var.f8857 != null) {
            this.f3920 = iArr2;
            return iArr2;
        }
        if (l80Var != null) {
            int[] iArr3 = l80Var.f8862;
            if (iArr3 != null) {
                for (int i3 : iArr3) {
                    arrayList.add(new int[]{i3});
                }
            }
            int[] iArr4 = l80Var.f8863;
            if (iArr4 != null) {
                for (int i4 : iArr4) {
                    arrayList.add(new int[]{i4});
                }
            }
        }
        if (arrayList.size() == 0 && !m4141()) {
            int i5 = this.f3924;
            boolean m4993 = e.m4993(i5, 16);
            String str = this.f3923;
            if (m4993 || e.m4993(i5, 8)) {
                int i6 = 1;
                while (i6 < str.length() && (charAt = str.charAt(i6)) != ' ' && charAt != '.' && charAt != ':' && charAt != '[') {
                    i6++;
                }
                arrayList.add(new int[]{d43.m4433(str, 1, i6)});
            } else if (e.m4993(i5, 32)) {
                int indexOf2 = str.indexOf("href");
                if (indexOf2 == -1) {
                    int[][] iArr5 = e.f4762;
                    this.f3920 = iArr5;
                    return iArr5;
                }
                int i7 = indexOf2 + 4;
                if (str.charAt(i7) == '*') {
                    i7 = indexOf2 + 5;
                    z = true;
                } else if (str.charAt(i7) == '^') {
                    i2 = indexOf2 + 5;
                    z2 = false;
                    z3 = true;
                    int i8 = i2 + 2;
                    indexOf = str.indexOf(34, i8);
                    if (indexOf != -1) {
                        int[][] iArr6 = e.f4762;
                        this.f3920 = iArr6;
                        return iArr6;
                    }
                    String substring = str.substring(i8, indexOf);
                    gb gbVar = new gb(7, false);
                    e.O(substring, z2, z3, gbVar);
                    arrayList.add(Arrays.copyOfRange((int[]) gbVar.f6062, 0, gbVar.f6061));
                } else {
                    z = false;
                }
                z3 = z;
                i2 = i7;
                z2 = z3;
                int i82 = i2 + 2;
                indexOf = str.indexOf(34, i82);
                if (indexOf != -1) {
                }
            }
        }
        if (arrayList.size() != 0) {
            int[][] iArr7 = (int[][]) arrayList.toArray((int[][]) Array.newInstance((Class<?>) Integer.TYPE, 0, 0));
            this.f3920 = iArr7;
            return iArr7;
        }
        if (!m4141() || !m4144()) {
            iArr2 = e.f4762;
        }
        this.f3920 = iArr2;
        return iArr2;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final boolean m4147(rr rrVar) {
        if (this.f3921 != 2) {
            l80 l80Var = this.f3925;
            if (l80Var == null) {
                return true;
            }
            String str = (String) rrVar.f13007;
            if (str != null) {
                return l80Var.m6717((int[]) rrVar.f13004, (int[]) rrVar.f13005, str, (String) rrVar.f13006);
            }
        }
        return false;
    }
}
