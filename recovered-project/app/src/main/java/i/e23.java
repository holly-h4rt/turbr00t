package i;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class e23 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final d23 f4810;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final c23 f4811;

    static {
        BigInteger bigInteger = BigInteger.ZERO;
        f4811 = new c23(bigInteger, null, bigInteger, null);
        f4810 = new d23(2, (char) 0, false, "");
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static int m5060(boolean z, char c) {
        if (c == 0) {
            return 3;
        }
        if (c == '+') {
            return 7;
        }
        if (c == '.') {
            return z ? 4 : 1;
        }
        if (c != '_') {
            return 6;
        }
        return z ? 5 : 1;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m5061(char c) {
        return c >= '0' && c <= '9';
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d1, code lost:
    
        if (r5 != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x013a, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0138, code lost:
    
        r3 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0136, code lost:
    
        if (r3 == r5) goto L85;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m5062(String str, String str2) {
        int i2;
        int compareToIgnoreCase;
        fd1 m5063 = m5063(str);
        List list = (List) m5063.f5531;
        fd1 m50632 = m5063(str2);
        List list2 = (List) m50632.f5531;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i3 >= 4) {
                if (list.isEmpty() || list2.isEmpty()) {
                    return Boolean.compare(list.isEmpty(), list2.isEmpty());
                }
                int max = Math.max(list.size(), list2.size());
                int i5 = 0;
                while (i5 < max) {
                    int size = list.size();
                    d23 d23Var = f4810;
                    d23 d23Var2 = i5 < size ? (d23) list.get(i5) : d23Var;
                    d23 d23Var3 = i5 < list2.size() ? (d23) list2.get(i5) : d23Var;
                    int i6 = d23Var2.f4022;
                    int i7 = d23Var3.f4022;
                    String str3 = d23Var3.f4020;
                    if (i6 != i7) {
                        i2 = Integer.compare(i6, i7);
                    } else if (d23Var2 != d23Var && d23Var3 != d23Var) {
                        boolean z = d23Var2.f4023;
                        if (z == d23Var3.f4023) {
                            String str4 = d23Var2.f4020;
                            if (z) {
                                int i8 = 0;
                                while (i8 < str4.length() - 1 && str4.charAt(i8) == '0') {
                                    i8++;
                                }
                                String substring = str4.substring(i8);
                                int i9 = 0;
                                while (i9 < str3.length() - 1 && str3.charAt(i9) == '0') {
                                    i9++;
                                }
                                String substring2 = str3.substring(i9);
                                compareToIgnoreCase = substring.length() != substring2.length() ? Integer.compare(substring.length(), substring2.length()) : substring.compareTo(substring2);
                            } else {
                                compareToIgnoreCase = str4.compareToIgnoreCase(str3);
                            }
                            i2 = compareToIgnoreCase != 0 ? compareToIgnoreCase : Character.compare(d23Var2.f4021, d23Var3.f4021);
                        }
                    } else if (d23Var2 == d23Var3) {
                        i2 = 0;
                    }
                    if (i2 != 0) {
                        return i2;
                    }
                    i5++;
                }
                return 0;
            }
            ArrayList arrayList = (ArrayList) m5063.f5530;
            int size2 = arrayList.size();
            c23 c23Var = f4811;
            c23 c23Var2 = i3 < size2 ? (c23) arrayList.get(i3) : c23Var;
            ArrayList arrayList2 = (ArrayList) m50632.f5530;
            if (i3 < arrayList2.size()) {
                c23Var = (c23) arrayList2.get(i3);
            }
            int compareTo = c23Var2.f3537.compareTo(c23Var.f3537);
            if (compareTo == 0) {
                String str5 = c23Var2.f3536;
                String str6 = c23Var.f3536;
                compareTo = str5 != null ? str6 == null ? -1 : str5.compareToIgnoreCase(str6) : str6 == null ? 0 : 1;
                if (compareTo == 0 && (compareTo = c23Var2.f3538.compareTo(c23Var.f3538)) == 0) {
                    String str7 = c23Var2.f3535;
                    String str8 = c23Var.f3535;
                    if (str7 != null) {
                        i4 = str8 == null ? -1 : str7.compareToIgnoreCase(str8);
                    } else if (str8 == null) {
                        i4 = 0;
                    }
                    compareTo = i4;
                }
            }
            if (compareTo != 0) {
                return compareTo;
            }
            i3++;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static fd1 m5063(String str) {
        boolean z;
        List list;
        BigInteger bigInteger;
        c23 c23Var;
        int i2;
        int i3;
        String trim = str == null ? "" : str.trim();
        loop0: while (true) {
            z = true;
            for (boolean z2 = true; z2 && !trim.isEmpty(); z2 = false) {
                int length = trim.length();
                int i4 = length - 1;
                if (Character.isLetterOrDigit(trim.charAt(i4))) {
                    int i5 = length;
                    while (i5 > 0) {
                        int i6 = i5 - 1;
                        if (trim.charAt(i6) != '0') {
                            break;
                        }
                        i5 = i6;
                    }
                    if (i5 < length && i5 > 1) {
                        i4 = i5 - 1;
                        if (trim.charAt(i4) != '.' && trim.charAt(i4) != '_') {
                        }
                    }
                }
                trim = trim.substring(0, i4);
            }
        }
        ArrayList arrayList = new ArrayList(4);
        int length2 = trim.length();
        int i7 = 0;
        while (i7 < length2 && arrayList.size() < 4) {
            boolean z3 = (trim.charAt(i7) == '-' && (i3 = i7 + 1) < length2 && m5061(trim.charAt(i3)) && (i7 == 0 || trim.charAt(i7 + (-1)) == '.')) ? z : false;
            int i8 = z3 ? i7 + 1 : i7;
            int i9 = i8;
            while (i9 < length2 && m5061(trim.charAt(i9))) {
                i9++;
            }
            int i10 = i9;
            while (i10 < length2 && Character.isLetterOrDigit(trim.charAt(i10))) {
                i10++;
            }
            if (i9 != i8) {
                bigInteger = new BigInteger(trim.substring(i8, i9));
            } else {
                if (i10 == i9) {
                    break;
                }
                bigInteger = BigInteger.ZERO;
            }
            if (z3) {
                bigInteger = bigInteger.negate();
            }
            String substring = trim.substring(i9, i10);
            if (substring.isEmpty()) {
                c23Var = new c23(bigInteger, null, BigInteger.ZERO, null);
            } else {
                int i11 = 0;
                while (i11 < substring.length() && !m5061(substring.charAt(i11))) {
                    i11++;
                }
                int i12 = i11;
                while (i12 < substring.length() && m5061(substring.charAt(i12))) {
                    i12++;
                }
                c23Var = new c23(bigInteger, i11 == 0 ? null : substring.substring(0, i11), i12 == i11 ? BigInteger.ZERO : new BigInteger(substring.substring(i11, i12)), i12 < substring.length() ? substring.substring(i12) : null);
            }
            arrayList.add(c23Var);
            if (arrayList.size() < 4 && (i7 = i10 + 1) < length2 && trim.charAt(i10) == '.') {
                char charAt = trim.charAt(i7);
                if (Character.isLetterOrDigit(charAt) || (charAt == '-' && (i2 = i10 + 2) < trim.length() && m5061(trim.charAt(i2)))) {
                    z = true;
                }
            }
            i7 = i10;
            break;
        }
        if (i7 >= trim.length()) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            char c = 0;
            while (i7 < trim.length()) {
                char charAt2 = trim.charAt(i7);
                if (Character.isLetterOrDigit(charAt2)) {
                    boolean m5061 = m5061(charAt2);
                    int i13 = i7;
                    while (i13 < trim.length() && Character.isLetterOrDigit(trim.charAt(i13)) && m5061(trim.charAt(i13)) == m5061) {
                        i13++;
                    }
                    arrayList2.add(new d23(m5060(m5061, c), c, m5061, trim.substring(i7, i13)));
                    z4 = false;
                    c = 0;
                    i7 = i13;
                } else {
                    if (z4) {
                        arrayList2.add(new d23(m5060(false, c), c, false, ""));
                    }
                    i7++;
                    c = charAt2;
                    z4 = true;
                }
            }
            list = arrayList2;
        }
        return new fd1(arrayList, list, false, 22);
    }
}
