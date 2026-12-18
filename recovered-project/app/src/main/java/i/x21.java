package i;

import java.util.Arrays;
import java.util.Collection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x21 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final qk0 f16028 = qk0.m8566(".。．｡");

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final ct f16029 = new ct(new le1(new qp('.'), 15));

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final qk0 f16030;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final qk0 f16031;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final pp f16032;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final j11 f16034;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f16035;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f16036 = -2;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f16033 = -2;

    static {
        qk0 m8566 = qk0.m8566("-_");
        f16031 = m8566;
        pp ppVar = new pp('0', '9', 0);
        f16032 = ppVar;
        f16030 = new rp(new rp(ppVar, new rp(new pp('a', 'z', 0), new pp('A', 'Z', 0))), m8566);
    }

    public x21(String str) {
        j11 m6183;
        String m6282 = ji.m6282(f16028.mo7562(str));
        m6282 = m6282.endsWith(".") ? f30.m5277(1, 0, m6282) : m6282;
        if (!(m6282.length() <= 253)) {
            jk.m6316(lt2.m6878("Domain name too long: '%s':", m6282));
            throw null;
        }
        this.f16035 = m6282;
        ct ctVar = f16029;
        ctVar.getClass();
        Iterable qg2Var = new qg2(ctVar, m6282);
        g11 g11Var = j11.f7510;
        if (qg2Var instanceof Collection) {
            m6183 = j11.m6182((Collection) qg2Var);
        } else {
            pg2 pg2Var = (pg2) qg2Var.iterator();
            if (pg2Var.hasNext()) {
                Object next = pg2Var.next();
                if (pg2Var.hasNext()) {
                    bd3.m3741(4, "initialCapacity");
                    Object[] objArr = new Object[4];
                    next.getClass();
                    int m5028 = e10.m5028(4, 1);
                    objArr = m5028 > 4 ? Arrays.copyOf(objArr, m5028) : objArr;
                    objArr[0] = next;
                    int i2 = 1;
                    while (pg2Var.hasNext()) {
                        Object next2 = pg2Var.next();
                        next2.getClass();
                        int length = objArr.length;
                        int i3 = i2 + 1;
                        int m50282 = e10.m5028(length, i3);
                        if (m50282 > length) {
                            objArr = Arrays.copyOf(objArr, m50282);
                        }
                        objArr[i2] = next2;
                        i2 = i3;
                    }
                    m6183 = j11.m6183(i2, objArr);
                } else {
                    m6183 = j11.m6184(next);
                }
            } else {
                m6183 = o42.f10534;
            }
        }
        this.f16034 = m6183;
        if (m6183.size() > 127) {
            jk.m6316(lt2.m6878("Domain has too many parts: '%s'", m6282));
            throw null;
        }
        int size = m6183.size() - 1;
        if (m9870((String) m6183.get(size), true)) {
            for (int i4 = 0; i4 < size; i4++) {
                if (m9870((String) m6183.get(i4), false)) {
                }
            }
            return;
        }
        jk.m6316(lt2.m6878("Not a valid domain name: '%s'", m6282));
        throw null;
    }

    public x21(String str, j11 j11Var) {
        if (j11Var.isEmpty()) {
            jk.m6316("Cannot create an InternetDomainName with zero parts.");
            throw null;
        }
        this.f16035 = str;
        this.f16034 = j11Var;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static boolean m9870(String str, boolean z) {
        if (str.length() < 1 || str.length() > 63) {
            return false;
        }
        np npVar = np.f10331;
        npVar.getClass();
        mp mpVar = new mp(npVar);
        String str2 = str.toString();
        int mo7560 = mpVar.mo7560(str2);
        if (mo7560 != -1) {
            char[] charArray = str2.toCharArray();
            int i2 = 1;
            loop0: while (true) {
                mo7560++;
                while (mo7560 != charArray.length) {
                    if (mpVar.mo7308(charArray[mo7560])) {
                        break;
                    }
                    charArray[mo7560 - i2] = charArray[mo7560];
                    mo7560++;
                }
                i2++;
            }
            str2 = new String(charArray, 0, mo7560 - i2);
        }
        if (!f16030.mo7306(str2)) {
            return false;
        }
        char charAt = str.charAt(0);
        qk0 qk0Var = f16031;
        if (qk0Var.mo7308(charAt) || qk0Var.mo7308(str.charAt(str.length() - 1))) {
            return false;
        }
        return (z && f16032.mo7308(str.charAt(0))) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x21) {
            return this.f16035.equals(((x21) obj).f16035);
        }
        return false;
    }

    public final int hashCode() {
        return this.f16035.hashCode();
    }

    public final String toString() {
        return this.f16035;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m9871() {
        int i2 = this.f16036;
        if (i2 != -2) {
            return i2;
        }
        int m5368 = tz1.f14316.m5368(0, this.f16034);
        this.f16036 = m5368;
        return m5368;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final x21 m9872(int i2) {
        j11 j11Var = this.f16034;
        j11 subList = j11Var.subList(i2, j11Var.size());
        int i3 = i2;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += ((String) j11Var.get(i4)).length();
        }
        return new x21(this.f16035.substring(i3), subList);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m9873() {
        int i2 = this.f16033;
        if (i2 != -2) {
            return i2;
        }
        int m5368 = tz1.f14316.m5368(2, this.f16034);
        this.f16033 = m5368;
        return m5368;
    }
}
