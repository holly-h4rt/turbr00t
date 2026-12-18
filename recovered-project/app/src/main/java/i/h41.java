package i;

import java.math.BigDecimal;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class h41 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final g41 f6455 = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static BigDecimal m5715(String str) {
        int i2;
        long j;
        int i3;
        long j2;
        int i4;
        int i5;
        int i6;
        long j3;
        int i7;
        String str2;
        int length = str.length();
        f6455.getClass();
        try {
            if (length >= 32) {
                return g41.m5478(length, str);
            }
            char m5707 = h0.m5707(str, 0, length);
            boolean z = m5707 == '-';
            String str3 = "illegal syntax";
            if (z || m5707 == '+') {
                m5707 = h0.m5707(str, 1, length);
                if (m5707 == 0) {
                    throw new NumberFormatException("illegal syntax");
                }
                i2 = 1;
            } else {
                i2 = 0;
            }
            int i8 = 0;
            int i9 = i2;
            long j4 = 0;
            int i10 = -1;
            while (true) {
                if (i9 >= length) {
                    j = 0;
                    break;
                }
                m5707 = str.charAt(i9);
                if (!gi.m5596(m5707)) {
                    j = 0;
                    if (m5707 != '.') {
                        break;
                    }
                    i8 |= (~i10) >>> 31;
                    int i11 = i9;
                    while (true) {
                        if (i11 >= length - 4) {
                            str2 = str3;
                            break;
                        }
                        str2 = str3;
                        int i12 = i11 + 4;
                        long charAt = (str.charAt(i11 + 2) << 16) | str.charAt(i11 + 1) | (str.charAt(i11 + 3) << 32) | (str.charAt(i12) << 48);
                        long j5 = charAt - 13511005043687472L;
                        int i13 = (((charAt + 19703549022044230L) | j5) & (-35747867511423104L)) != 0 ? -1 : (int) ((j5 * 281475406208040961L) >>> 48);
                        if (i13 < 0) {
                            break;
                        }
                        j4 = (j4 * 10000) + i13;
                        i11 = i12;
                        str3 = str2;
                    }
                    int i14 = i9;
                    i9 = i11;
                    i10 = i14;
                } else {
                    j4 = ((j4 * 10) + m5707) - 48;
                    str2 = str3;
                }
                i9++;
                str3 = str2;
            }
            String str4 = str3;
            if (i10 < 0) {
                i3 = i9 - i2;
                i10 = i9;
                j2 = j;
            } else {
                i3 = (i9 - i2) - 1;
                j2 = (i10 - i9) + 1;
            }
            if ((m5707 | ' ') == 101) {
                int i15 = i9 + 1;
                char m57072 = h0.m5707(str, i15, length);
                boolean z2 = m57072 == '-';
                if (z2 || m57072 == '+') {
                    i15 = i9 + 2;
                    m57072 = h0.m5707(str, i15, length);
                }
                i8 |= !gi.m5596(m57072) ? 1 : 0;
                while (true) {
                    if (j < 2147483647L) {
                        i6 = i15;
                        i4 = i10;
                        j = ((j * 10) + m57072) - 48;
                    } else {
                        i6 = i15;
                        i4 = i10;
                    }
                    j3 = j;
                    i7 = i6 + 1;
                    char m57073 = h0.m5707(str, i7, length);
                    if (!gi.m5596(m57073)) {
                        break;
                    }
                    j = j3;
                    i10 = i4;
                    i15 = i7;
                    m57072 = m57073;
                }
                if (z2) {
                    j3 = -j3;
                }
                j2 += j3;
                i5 = i9;
                i9 = i7;
            } else {
                i4 = i10;
                i5 = length;
            }
            if (i8 != 0 || i9 < length || i3 == 0 || i3 > 1292782621) {
                throw new NumberFormatException(str4);
            }
            if (j2 <= -2147483648L || j2 > 2147483647L) {
                throw new NumberFormatException("value exceeds limits");
            }
            if (i3 > 18) {
                return g41.m5476(str, i2, i4, i4 + 1, i5, z, (int) j2);
            }
            if (z) {
                j4 = -j4;
            }
            return new BigDecimal(j4).scaleByPowerOfTen((int) j2);
        } catch (ArithmeticException e) {
            NumberFormatException numberFormatException = new NumberFormatException("value exceeds limits");
            numberFormatException.initCause(e);
            throw numberFormatException;
        }
    }
}
