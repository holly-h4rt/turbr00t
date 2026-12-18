package i;

import i.ab2;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class tq1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String f14225 = String.valueOf(Long.MIN_VALUE).substring(1);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final String f14224 = String.valueOf(Long.MAX_VALUE);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static long m9377(char[] cArr, int i2, int i3) {
        int i4 = i3 - 9;
        return (m9380(cArr, i2, i4) * 1000000000) + m9380(cArr, i2 + i4, 9);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static BigInteger m9378(String str, boolean z) {
        if (!z) {
            return new BigInteger(str);
        }
        try {
            return i41.m5985(str);
        } catch (NumberFormatException e) {
            if (str.length() > 1000) {
                str = str.substring(0, 1000).concat(" [truncated]");
            }
            StringBuilder m9758 = vs1.m9758("Value \"", str, "\" can not be represented as `java.math.BigInteger`, reason: ");
            m9758.append(e.getMessage());
            throw new NumberFormatException(m9758.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.math.BigDecimal] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v8, types: [char[]] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static BigDecimal m9379(String str, boolean z) {
        String m9731;
        if (z) {
            try {
                return h41.m5715(str);
            } catch (NumberFormatException e) {
                if (str.length() > 1000) {
                    str = str.substring(0, 1000).concat(" [truncated]");
                }
                StringBuilder m9758 = vs1.m9758("Value \"", str, "\" can not be represented as `java.math.BigDecimal`, reason: ");
                m9758.append(e.getMessage());
                throw new NumberFormatException(m9758.toString());
            }
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        try {
            charArray = length < 500 ? new BigDecimal((char[]) charArray, 0, length) : bd3.m3777(charArray, length, length / 10);
            return charArray;
        } catch (ArithmeticException | NumberFormatException e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "Not a valid number representation";
            }
            if (length <= 1000) {
                m9731 = new String(charArray, 0, length);
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(new String(Arrays.copyOfRange(charArray, 0, 1000)));
                sb.append("(truncated, full length is ");
                m9731 = vs1.m9731(sb, length, " chars)");
            }
            throw new NumberFormatException(ab2.AnonymousClass0.m("Value \"", m9731, "\" can not be represented as `java.math.BigDecimal`, reason: ", message));
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0014. Please report as an issue. */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static int m9380(char[] cArr, int i2, int i3) {
        if (i3 > 0 && cArr[i2] == '+') {
            i2++;
            i3--;
        }
        int i4 = cArr[(i2 + i3) - 1] - '0';
        switch (i3) {
            case 9:
                i4 += (cArr[i2] - '0') * 100000000;
                i2++;
            case 8:
                i4 += (cArr[i2] - '0') * 10000000;
                i2++;
            case 7:
                i4 += (cArr[i2] - '0') * 1000000;
                i2++;
            case 6:
                i4 += (cArr[i2] - '0') * 100000;
                i2++;
            case 5:
                i4 += (cArr[i2] - '0') * 10000;
                i2++;
            case 4:
                i4 += (cArr[i2] - '0') * 1000;
                i2++;
            case 3:
                i4 += (cArr[i2] - '0') * 100;
                i2++;
            case 2:
                return i4 + ((cArr[i2] - '0') * 10);
            default:
                return i4;
        }
    }
}
