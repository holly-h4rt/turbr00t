package i;

import android.text.TextUtils;
import com.google.android.gms.common.internal.ImagesContract;
import java.lang.reflect.Array;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class e {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final Pattern f4761;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final int[] f4763 = new int[0];

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final int[][] f4762 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 0, 0);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Pattern f4764 = Pattern.compile("[^\u0000-\\x7E]");

    static {
        Pattern.compile("^[#.]?[\\^*$\\[\\]\"'= \\w._-]+$", 2);
        f4761 = Pattern.compile("(?i)(wss://|ws://|intent://)");
    }

    public static void O(String str, boolean z, boolean z2, gb gbVar) {
        int length = str.length();
        int length2 = ((int[]) gbVar.f6062).length;
        int min = Math.min(length, (length2 - gbVar.f6061) << 1);
        boolean z3 = false;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < min; i4++) {
            char charAt = str.charAt(i4);
            if (m5011(charAt)) {
                if (!z3) {
                    i3 = 0;
                    z3 = true;
                    i2 = i4;
                }
                i3 = (i3 * 31) ^ charAt;
            } else if (z3) {
                if (i4 - i2 > 1 && (!z || i2 != 0)) {
                    gbVar.m5505(i3);
                }
                z3 = false;
            }
        }
        if (!z3 || z2 || str.length() - i2 <= 1 || gbVar.f6061 == length2) {
            return;
        }
        gbVar.m5505(i3);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static int[] m4985(int i2, int i3, String str) {
        int[] iArr = new int[2048];
        int i4 = 0;
        int i5 = 0;
        for (int i6 = i2 - 1; i6 >= 0; i6--) {
            char charAt = str.charAt(i6);
            if (charAt == '.' && i6 < i3) {
                iArr[i4] = i5;
                i4++;
            }
            i5 = (i5 * 31) ^ charAt;
        }
        iArr[i4] = i5;
        return Arrays.copyOfRange(iArr, 0, i4 + 1);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static byte[] m4986(int i2) {
        return i2 <= 127 ? new byte[]{(byte) i2} : new byte[]{-1, (byte) (i2 >>> 24), (byte) (i2 >>> 16), (byte) (i2 >>> 8), (byte) i2};
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static byte[] m4987() {
        return new byte[]{0, 0, 0, 20};
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static boolean m4988(String str, String str2) {
        int length = str2.length();
        if (str.length() < length) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            char charAt2 = str2.charAt(i2);
            if (charAt != charAt2 && Character.toLowerCase(charAt) != Character.toLowerCase(charAt2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static int m4989(byte[] bArr) {
        return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static boolean m4990(String str, String str2) {
        if (str == null || str2 == null || str.length() < str2.length()) {
            return false;
        }
        int length = str2.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != str2.charAt(i2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static boolean m4991(int i2, String str, String str2) {
        if (str == null || str2 == null || str.length() - i2 < str2.length()) {
            return false;
        }
        int length = str2.length() + i2;
        for (int i3 = i2; i3 < length; i3++) {
            if (str.charAt(i3) != str2.charAt(i3 - i2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int[] m4992(String str, String str2) {
        String str3;
        if (str2.indexOf(46) != -1) {
            try {
                str3 = str.substring(0, (str.length() - str2.substring(r0 + 1).length()) - 1);
            } catch (StringIndexOutOfBoundsException unused) {
            }
            return str3 == null ? m4985(str3.length(), str3.length(), str3) : f4763;
        }
        str3 = null;
        if (str3 == null) {
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static boolean m4993(int i2, int i3) {
        return (i2 & i3) == i3;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m4994(String str, StringBuilder sb, List list, boolean z) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator it = list.iterator();
        StringBuilder sb2 = null;
        int i2 = 0;
        while (it.hasNext()) {
            cy cyVar = (cy) it.next();
            String str2 = cyVar.f3923;
            if (m4993(cyVar.f3924, 128)) {
                if (sb2 == null) {
                    sb2 = new StringBuilder();
                }
                int i3 = 0;
                while (i3 < str2.length()) {
                    int m7997 = oy.m7997(i3, str2);
                    sb2.append((CharSequence) str2, i3, m7997);
                    m5001(sb2, str, z);
                    i3 = m7997 + 1;
                }
            } else {
                if (i2 == 1000) {
                    m5001(sb, str, z);
                    i2 = 0;
                }
                if (i2 > 0) {
                    sb.append(',');
                }
                sb.append(str2);
                i2++;
            }
        }
        if (i2 > 0) {
            m5001(sb, str, z);
        }
        if (sb2 != null) {
            sb.append((CharSequence) sb2);
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m4995(ArrayList arrayList, StringBuilder sb) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((cy) it.next()).f3919 != null) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                HashMap hashMap = new HashMap();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    cy cyVar = (cy) it2.next();
                    if (cyVar.f3921 != 2) {
                        String str = cyVar.f3919;
                        if (str == null) {
                            arrayList2.add(cyVar);
                        } else if (cyVar.f3917 != null) {
                            arrayList3.add(cyVar);
                        } else {
                            String m4429 = d43.m4429(str, "display: none !important;");
                            List list = (List) hashMap.get(m4429);
                            if (list == null) {
                                list = new ArrayList();
                                hashMap.put(m4429, list);
                            }
                            list.add(cyVar);
                        }
                    }
                }
                m4994("display: none !important;", sb, arrayList2, true);
                for (Map.Entry entry : hashMap.entrySet()) {
                    m4994((String) entry.getKey(), sb, (List) entry.getValue(), false);
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    cy cyVar2 = (cy) it3.next();
                    String str2 = cyVar2.f3923;
                    String str3 = cyVar2.f3919;
                    sb.append("@media ");
                    sb.append(cyVar2.f3917);
                    sb.append('{');
                    if (m4993(cyVar2.f3924, 128)) {
                        int i2 = 0;
                        while (i2 < str2.length()) {
                            int m7997 = oy.m7997(i2, str2);
                            String m44292 = d43.m4429(str3, "display: none !important;");
                            sb.append((CharSequence) str2, i2, m7997);
                            m5001(sb, m44292, false);
                            i2 = m7997 + 1;
                        }
                    } else {
                        int length = str2.length();
                        String m44293 = d43.m4429(str3, "display: none !important;");
                        sb.append((CharSequence) str2, 0, length);
                        m5001(sb, m44293, false);
                    }
                    sb.append('}');
                }
                return;
            }
        }
        m4994("display: none !important;", sb, arrayList, true);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static int m4996(int i2, int i3) {
        return i2 & (~i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static String m4997(String str) {
        int i2;
        int length = str.length();
        ArrayList arrayList = new ArrayList(length);
        int i3 = 0;
        while (i3 < length) {
            int i4 = i3 + 1;
            char charAt = str.charAt(i3);
            if (charAt >= 55296 && charAt <= 56319 && i4 < length) {
                i3 += 2;
                char charAt2 = str.charAt(i4);
                if ((64512 & charAt2) == 56320) {
                    arrayList.add(Integer.valueOf(((charAt & 1023) << 10) + (charAt2 & 1023) + 65536));
                }
            }
            arrayList.add(Integer.valueOf(charAt));
            i3 = i4;
        }
        int size = arrayList.size();
        StringBuilder sb = new StringBuilder(size);
        int i5 = 0;
        while (true) {
            i2 = 128;
            if (i5 >= arrayList.size()) {
                break;
            }
            int intValue = ((Integer) arrayList.get(i5)).intValue();
            if (intValue < 128) {
                sb.append(Character.toChars(intValue));
            }
            i5++;
        }
        int length2 = sb.length();
        if (length2 > 0) {
            sb.append('-');
        }
        int i6 = 72;
        int i7 = length2;
        int i8 = 0;
        while (i7 < size) {
            int i9 = Integer.MAX_VALUE;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                int intValue2 = ((Integer) arrayList.get(i11)).intValue();
                if (intValue2 >= i2 && intValue2 < i10) {
                    i10 = intValue2;
                }
            }
            int i12 = i7 + 1;
            int i13 = i10 - i2;
            if (i13 <= Math.floor((Integer.MAX_VALUE - i8) / i12)) {
                int i14 = (i13 * i12) + i8;
                int i15 = 0;
                while (i15 < arrayList.size()) {
                    int intValue3 = ((Integer) arrayList.get(i15)).intValue();
                    if (intValue3 >= i10 || (i14 = i14 + 1) <= i9) {
                        if (intValue3 == i10) {
                            int i16 = 36;
                            int i17 = i14;
                            while (true) {
                                int i18 = 1;
                                int i19 = i16 <= i6 ? 1 : i16 >= i6 + 26 ? 26 : i16 - i6;
                                if (i17 < i19) {
                                    break;
                                }
                                int i20 = ((i17 - i19) % (36 - i19)) + i19;
                                int i21 = i20 + 22;
                                if (i20 >= 26) {
                                    i18 = 0;
                                }
                                sb.append(Character.toChars((i18 * 75) + i21));
                                i17 = (int) Math.floor(r13 / r9);
                                i16 += 36;
                            }
                            sb.append(Character.toChars(((i17 < 26 ? 1 : 0) * 75) + i17 + 22));
                            i6 = m5002(i14, i12, i7 == length2);
                            i7++;
                            i14 = 0;
                        }
                        i15++;
                        i9 = Integer.MAX_VALUE;
                    }
                }
                i8 = i14 + 1;
                i2 = i10 + 1;
            }
            jk.m6316("Overflow: input needs wider integers to process");
            return null;
        }
        return sb.toString();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static String m4998(String str) {
        URL url = new URL(str);
        StringBuilder sb = new StringBuilder(url.getPath());
        if (url.getQuery() != null) {
            sb.append("?");
            sb.append(url.getQuery());
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0057, code lost:
    
        if (i.cy.m4140(r13 != null ? r13.intValue() : 0, r17, true) == null) goto L28;
     */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static bk0 m4999(String str, StringBuilder sb, ArrayList arrayList) {
        int i2;
        char charAt;
        int i3;
        char charAt2;
        bk0 m5000;
        bk0 bk0Var = bk0.NETWORK;
        bk0 bk0Var2 = bk0.COSMETIC;
        bk0 bk0Var3 = bk0.NOT_SUPPORTED;
        if (arrayList != null) {
            arrayList.clear();
        }
        if (str.length() >= 3) {
            char charAt3 = str.charAt(0);
            char charAt4 = str.charAt(1);
            if (charAt3 != '!' && ((charAt3 != '#' || charAt4 > ' ') && (charAt3 != '[' || !m4990(str, "[Adblock")))) {
                if ((charAt3 == '/' || charAt3 == '*') && str.indexOf(35) != -1) {
                    Integer num = d43.f4201;
                }
                if (charAt3 == ':' && (m5000 = m5000(str, sb, arrayList, true)) != null) {
                    return m5000;
                }
                char charAt5 = str.charAt(str.length() - 1);
                if (charAt3 == '$' || charAt3 == '&' || charAt3 == '*' || charAt3 == '-' || charAt3 == '.' || charAt3 == '/' || charAt3 == ':' || charAt3 == '=' || charAt3 == '?' || charAt3 == '@' || charAt3 == '_' || charAt3 == '|' || charAt5 == '|') {
                    return bk0Var;
                }
                int indexOf = str.indexOf(36);
                if (indexOf == -1 || indexOf == str.length() - 1 || ((charAt2 = str.charAt((i3 = indexOf + 1))) != '$' && (charAt2 != '@' || !m4991(i3, str, "@$")))) {
                    int indexOf2 = str.indexOf(35);
                    if (indexOf2 == -1 || indexOf2 == str.length() - 1 || ((charAt = str.charAt((i2 = indexOf2 + 1))) != '#' && ((charAt != '@' || !m4991(i2, str, "@#")) && ((charAt != '%' || !m4991(i2, str, "%#")) && ((charAt != '@' || !m4991(i2, str, "@%#")) && ((charAt != '$' || (!m4991(i2, str, "$#") && !m4991(i2, str, "$?#"))) && ((charAt != '?' || !m4991(i2, str, "?#")) && (charAt != '@' || (!m4991(i2, str, "@$#") && !m4991(i2, str, "@$?#") && !m4991(i2, str, "@?#")))))))))) {
                        bk0 m50002 = m5000(str, sb, arrayList, false);
                        return m50002 != null ? m50002 : bk0Var;
                    }
                    return bk0Var2;
                }
            }
        }
        return bk0Var3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x011e, code lost:
    
        if (m5006(r15) != false) goto L106;
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0121  */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static bk0 m5000(String str, StringBuilder sb, List list, boolean z) {
        boolean z2;
        int size;
        int length = str.length();
        int i2 = 1;
        while (true) {
            if (i2 >= length) {
                break;
            }
            if (str.charAt(i2) == '#' && m5012(str.charAt(i2 - 1))) {
                length = i2;
                break;
            }
            i2++;
        }
        ArrayList arrayList = new ArrayList(4);
        int i3 = 0;
        loop1: while (i3 < length) {
            while (i3 < length) {
                if (m5012(str.charAt(i3))) {
                    i3++;
                } else {
                    int i4 = i3;
                    while (i4 < length && !m5012(str.charAt(i4))) {
                        i4++;
                    }
                    arrayList.add(str.substring(i3, i4));
                    i3 = i4;
                }
            }
            break loop1;
        }
        if (!arrayList.isEmpty()) {
            String str2 = (String) arrayList.get(0);
            boolean z3 = true;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < str2.length() && z3; i7++) {
                char charAt = str2.charAt(i7);
                if (charAt == '.') {
                    if (i6 == 0) {
                        z3 = false;
                    }
                    i5++;
                    i6 = 0;
                } else if (charAt < '0' || charAt > '9' || (i6 = i6 + 1) > 3) {
                    z3 = false;
                }
            }
            if (!z3 || i5 != 3 || i6 <= 0) {
                int indexOf = str2.indexOf(37);
                if (indexOf != -1) {
                    str2 = str2.substring(0, indexOf);
                }
                if (str2.length() >= 2 && str2.indexOf(58) != -1) {
                    for (int i8 = 0; i8 < str2.length(); i8++) {
                        char charAt2 = str2.charAt(i8);
                        if ((charAt2 >= '0' && charAt2 <= '9') || ((charAt2 >= 'a' && charAt2 <= 'f') || ((charAt2 >= 'A' && charAt2 <= 'F') || charAt2 == ':' || charAt2 == '.'))) {
                        }
                    }
                }
                z2 = false;
                if (z || (z2 && arrayList.size() >= 2)) {
                    size = arrayList.size();
                    bk0 bk0Var = bk0.HOSTS;
                    if (size > 2) {
                        String m5004 = m5004((String) vs1.m9742(1, arrayList));
                        if (d43.m4292(m5004) && !m5004.equals("127.0.0.1") && !m5006(m5004)) {
                            sb.setLength(0);
                            sb.append(m5004);
                            if (list == null) {
                                return bk0Var;
                            }
                            list.add(m5004);
                            return bk0Var;
                        }
                        if (z2) {
                            if (arrayList.size() == 2) {
                            }
                        }
                    } else if (z2) {
                        boolean z4 = false;
                        for (int i9 = 1; i9 < arrayList.size(); i9++) {
                            String m50042 = m5004((String) arrayList.get(i9));
                            if (d43.m4292(m50042) && !m50042.equals("127.0.0.1") && !m5006(m50042)) {
                                if (!z4) {
                                    sb.setLength(0);
                                    sb.append(m50042);
                                    z4 = true;
                                }
                                if (list != null) {
                                    list.add(m50042);
                                }
                            }
                        }
                        if (z4) {
                            return bk0Var;
                        }
                        return bk0.NOT_SUPPORTED;
                    }
                }
            }
            z2 = true;
            if (z) {
            }
            size = arrayList.size();
            bk0 bk0Var2 = bk0.HOSTS;
            if (size > 2) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m5001(StringBuilder sb, String str, boolean z) {
        if (z) {
            sb.append("{display:none!important}");
            return;
        }
        sb.append('{');
        sb.append(str);
        sb.append('}');
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int m5002(int i2, int i3, boolean z) {
        int floor = (int) (Math.floor(r2 / i3) + (z ? (int) Math.floor(i2 / 700.0f) : i2 >> 1));
        int i4 = 0;
        while (floor > 455) {
            floor = (int) Math.floor(floor / 35.0f);
            i4 += 36;
        }
        return (int) Math.floor(((floor * 36) / (floor + 38)) + i4);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m5003(int i2, int[] iArr) {
        int i3;
        int length;
        if (iArr != null && (length = iArr.length) != 0) {
            int i4 = length - 1;
            int i5 = 0;
            while (i5 <= i4) {
                i3 = (i5 + i4) >>> 1;
                int i6 = iArr[i3];
                if (i6 >= i2) {
                    if (i6 <= i2) {
                        break;
                    }
                    i4 = i3 - 1;
                } else {
                    i5 = i3 + 1;
                }
            }
        }
        i3 = -1;
        return i3 != -1;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static String m5004(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (lowerCase.startsWith("https://")) {
            lowerCase = lowerCase.substring(8);
        }
        if (lowerCase.startsWith("http://")) {
            lowerCase = lowerCase.substring(7);
        }
        return lowerCase.startsWith("www.") ? lowerCase.substring(4) : lowerCase;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static int m5005(int i2, int i3) {
        return i2 | i3;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static boolean m5006(String str) {
        return str.equals("0.0.0.0") || str.equals("broadcasthost") || str.equals(ImagesContract.LOCAL) || str.equals("localhost") || str.equals("localhost.localdomain") || str.startsWith("ip6-");
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static String m5007(String str) {
        String[] split = str.replace("[\\x2E。．｡]", "\\x2E").split("\\.");
        int length = split.length;
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            strArr[i2] = f4764.matcher(split[i2]).find() ? "xn--".concat(m4997(split[i2])) : split[i2];
        }
        return TextUtils.join(".", strArr);
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static void m5008(String str, gb gbVar) {
        int length = str.length();
        int length2 = ((int[]) gbVar.f6062).length;
        int min = Math.min(length, (length2 - gbVar.f6061) << 1);
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < min; i4++) {
            char charAt = str.charAt(i4);
            if (m5011(charAt)) {
                if (!z) {
                    i3 = 0;
                    z = true;
                    i2 = i4;
                }
                i3 = (i3 * 31) ^ charAt;
            } else if (z) {
                if (i4 - i2 > 1) {
                    gbVar.m5505(i3);
                }
                z = false;
            }
        }
        if (!z || str.length() - i2 <= 1 || gbVar.f6061 == length2) {
            return;
        }
        gbVar.m5505(i3);
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static boolean m5009(ArrayList arrayList) {
        if (arrayList.size() == 0) {
            return false;
        }
        Iterator it = arrayList.iterator();
        cp1 cp1Var = null;
        int i2 = 0;
        while (it.hasNext()) {
            cp1 cp1Var2 = (cp1) it.next();
            int i3 = (2 >>> (cp1Var2.m4038() ? 1 : 0)) | (m4993(cp1Var2.f3823, 1048576) ? 4 : 0);
            if (i3 >= i2) {
                cp1Var = cp1Var2;
                i2 = i3;
            }
        }
        return cp1Var != null && cp1Var.m4038();
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static int m5010(String str) {
        return (str.length() <= 127 ? 1 : 5) + str.length();
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static boolean m5011(int i2) {
        return d43.m4701(i2) || d43.m4713(i2) || i2 == 37 || (i2 >= 192 && i2 <= 450) || (i2 >= 1024 && i2 <= 1279);
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static boolean m5012(char c) {
        return c == ' ' || c == '\t' || c == '\n' || c == 11 || c == '\f' || c == '\r';
    }
}
