package i;

import java.math.BigInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class i41 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final g41 f7015 = new Object();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static BigInteger m5985(String str) {
        int length = str.length();
        f7015.getClass();
        if (length >= 0) {
            try {
                if (length <= str.length() && length <= 1292782622) {
                    int i2 = 0;
                    char charAt = str.charAt(0);
                    boolean z = charAt == '-';
                    if (z || charAt == '+') {
                        if (h0.m5707(str, 1, length) == 0) {
                            throw new NumberFormatException("illegal syntax");
                        }
                        i2 = 1;
                    }
                    return g41.m5477(str, i2, length, z);
                }
            } catch (ArithmeticException e) {
                NumberFormatException numberFormatException = new NumberFormatException("value exceeds limits");
                numberFormatException.initCause(e);
                throw numberFormatException;
            }
        }
        throw new IllegalArgumentException("offset < 0 or length > str.length");
    }
}
