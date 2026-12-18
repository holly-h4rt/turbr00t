package i;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g41 extends h0 {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003d  */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BigDecimal m5476(CharSequence charSequence, int i2, int i3, int i4, int i5, boolean z, int i6) {
        BigInteger bigInteger;
        TreeMap treeMap;
        BigInteger m3642;
        int i7 = (i5 - i3) - 1;
        int i8 = i5 - i4;
        int i9 = i3 - i2;
        if (i9 <= 0) {
            bigInteger = BigInteger.ZERO;
        } else {
            if (i9 > 400) {
                BigInteger[] bigIntegerArr = mi0.f9637;
                treeMap = new TreeMap();
                treeMap.put(0, BigInteger.ONE);
                treeMap.put(16, mi0.f9638);
                mi0.m7275(treeMap, i2, i3);
                bigInteger = b23.m3642(charSequence, i2, i3, treeMap);
                if (i7 > 0) {
                    if (i8 > 400) {
                        if (treeMap == null) {
                            BigInteger[] bigIntegerArr2 = mi0.f9637;
                            TreeMap treeMap2 = new TreeMap();
                            treeMap2.put(0, BigInteger.ONE);
                            treeMap2.put(16, mi0.f9638);
                            treeMap = treeMap2;
                        }
                        mi0.m7275(treeMap, i4, i5);
                        m3642 = b23.m3642(charSequence, i4, i5, treeMap);
                    } else {
                        m3642 = b23.m3642(charSequence, i4, i5, null);
                    }
                    if (bigInteger.signum() != 0) {
                        m3642 = hj0.m5838(bigInteger, mi0.m7274(treeMap, i7)).add(m3642);
                    }
                    bigInteger = m3642;
                }
                if (z) {
                    bigInteger = bigInteger.negate();
                }
                return new BigDecimal(bigInteger, -i6);
            }
            bigInteger = b23.m3642(charSequence, i2, i3, null);
        }
        treeMap = null;
        if (i7 > 0) {
        }
        if (z) {
        }
        return new BigDecimal(bigInteger, -i6);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static BigInteger m5477(CharSequence charSequence, int i2, int i3, boolean z) {
        int i4 = i3 - i2;
        if (i4 <= 18) {
            int i5 = (i4 & 7) + i2;
            long m5606 = gi.m5606(charSequence, i2, i5);
            int i6 = m5606 >= 0 ? 1 : 0;
            while (i5 < i3) {
                int m5608 = gi.m5608(i5, charSequence);
                i6 &= (~m5608) >>> 31;
                m5606 = (m5606 * 100000000) + m5608;
                i5 += 8;
            }
            if (i6 == 0) {
                throw new NumberFormatException("illegal syntax");
            }
            if (z) {
                m5606 = -m5606;
            }
            return BigInteger.valueOf(m5606);
        }
        while (i2 < i3 && charSequence.charAt(i2) == '0') {
            i2++;
        }
        if (i3 - i2 > 646456993) {
            throw new NumberFormatException("value exceeds limits");
        }
        BigInteger[] bigIntegerArr = mi0.f9637;
        TreeMap treeMap = new TreeMap();
        treeMap.put(0, BigInteger.valueOf(5L));
        treeMap.put(16, mi0.f9640);
        mi0.m7275(treeMap, i2, i3);
        for (Map.Entry entry : treeMap.entrySet()) {
            entry.setValue(((BigInteger) entry.getValue()).shiftLeft(((Integer) entry.getKey()).intValue()));
        }
        BigInteger m3642 = b23.m3642(charSequence, i2, i3, treeMap);
        return z ? m3642.negate() : m3642;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static BigDecimal m5478(int i2, CharSequence charSequence) {
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        int i8;
        long j;
        int i9;
        int i10;
        boolean z2;
        int i11;
        long j2;
        int i12;
        if (i2 > 1292782635) {
            throw new NumberFormatException("illegal syntax");
        }
        int i13 = 0;
        char m5707 = h0.m5707(charSequence, 0, i2);
        boolean z3 = true;
        boolean z4 = m5707 == '-';
        if (z4 || m5707 == '+') {
            m5707 = h0.m5707(charSequence, 1, i2);
            if (m5707 == 0) {
                throw new NumberFormatException("illegal syntax");
            }
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i14 = i3;
        while (true) {
            i4 = i2 - 8;
            i5 = 8;
            if (i14 >= i4) {
                break;
            }
            boolean z5 = true;
            for (int i15 = i13; i15 < 8; i15++) {
                z5 &= '0' == charSequence.charAt(i15 + i14);
            }
            if (!z5) {
                break;
            }
            i14 += 8;
            i13 = 0;
        }
        while (i14 < i2 && charSequence.charAt(i14) == '0') {
            i14++;
        }
        int i16 = i14;
        while (true) {
            if (i16 >= i4) {
                z = z3;
                break;
            }
            boolean z6 = z3;
            int i17 = 0;
            while (true) {
                z = z3;
                if (i17 >= 8) {
                    break;
                }
                z6 &= gi.m5596(charSequence.charAt(i17 + i16));
                i17++;
                z3 = z;
            }
            if (!z6) {
                break;
            }
            i16 += 8;
            z3 = z;
        }
        while (i16 < i2) {
            m5707 = charSequence.charAt(i16);
            if (!gi.m5596(m5707)) {
                break;
            }
            i16++;
        }
        if (m5707 == '.') {
            i7 = i16 + 1;
            while (i7 < i4) {
                boolean z7 = z;
                for (int i18 = 0; i18 < 8; i18++) {
                    z7 &= '0' == charSequence.charAt(i18 + i7) ? z : false;
                }
                if (!z7) {
                    break;
                }
                i7 += 8;
            }
            while (i7 < i2 && charSequence.charAt(i7) == '0') {
                i7++;
            }
            i6 = i7;
            while (i6 < i4) {
                boolean z8 = z;
                int i19 = 0;
                while (i19 < i5) {
                    z8 &= gi.m5596(charSequence.charAt(i19 + i6));
                    i19++;
                    i5 = 8;
                }
                if (!z8) {
                    break;
                }
                i6 += 8;
                i5 = 8;
            }
            while (i6 < i2) {
                m5707 = charSequence.charAt(i6);
                if (!gi.m5596(m5707)) {
                    break;
                }
                i6++;
            }
        } else {
            i6 = i16;
            i16 = -1;
            i7 = -1;
        }
        if (i16 < 0) {
            i8 = i6 - i14;
            i16 = i6;
            i7 = i16;
            j = 0;
        } else {
            i8 = i14 == i16 ? i6 - i7 : (i6 - i14) - 1;
            j = (i16 - i6) + 1;
        }
        if ((m5707 | ' ') == 101) {
            int i20 = i6 + 1;
            char m57072 = h0.m5707(charSequence, i20, i2);
            boolean z9 = m57072 == '-' ? z : false;
            if (z9 || m57072 == '+') {
                i20 = i6 + 2;
                m57072 = h0.m5707(charSequence, i20, i2);
            }
            boolean z10 = !gi.m5596(m57072);
            long j3 = 0;
            while (true) {
                if (j3 < 2147483647L) {
                    i11 = i20;
                    i9 = i7;
                    j3 = ((j3 * 10) + m57072) - 48;
                } else {
                    i11 = i20;
                    i9 = i7;
                }
                j2 = j3;
                i12 = i11 + 1;
                char m57073 = h0.m5707(charSequence, i12, i2);
                if (!gi.m5596(m57073)) {
                    break;
                }
                j3 = j2;
                i20 = i12;
                m57072 = m57073;
                i7 = i9;
            }
            if (z9) {
                j2 = -j2;
            }
            j += j2;
            z2 = z10;
            i10 = i6;
            i6 = i12;
        } else {
            i9 = i7;
            i10 = i2;
            z2 = false;
        }
        if (z2 || i6 < i2) {
            throw new NumberFormatException("illegal syntax");
        }
        if (i10 - i3 == 0) {
            throw new NumberFormatException("illegal syntax");
        }
        if (j < -2147483648L || j > 2147483647L || i8 > 1292782621) {
            throw new NumberFormatException("value exceeds limits");
        }
        return m5476(charSequence, i14, i16, i9, i10, z4, (int) j);
    }
}
