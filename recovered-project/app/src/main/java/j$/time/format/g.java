package j$.time.format;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g extends i {
    public final boolean g;

    public g(j$.time.temporal.q qVar, int i2, int i3, boolean z, int i4) {
        super(qVar, i2, i3, u.NOT_NEGATIVE, i4);
        this.g = z;
    }

    @Override // j$.time.format.i
    public final i a() {
        if (this.e == -1) {
            return this;
        }
        return new g(this.a, this.b, this.c, this.g, -1);
    }

    @Override // j$.time.format.i
    public final i b(int i2) {
        return new g(this.a, this.b, this.c, this.g, this.e + i2);
    }

    @Override // j$.time.format.i, j$.time.format.f
    public final boolean r(p pVar, StringBuilder sb) {
        j$.time.temporal.q qVar = this.a;
        Long a = pVar.a(qVar);
        if (a == null) {
            return false;
        }
        s sVar = pVar.b.c;
        long longValue = a.longValue();
        j$.time.temporal.u z = qVar.z();
        z.b(longValue, qVar);
        BigDecimal valueOf = BigDecimal.valueOf(z.a);
        BigDecimal add = BigDecimal.valueOf(z.d).subtract(valueOf).add(BigDecimal.ONE);
        BigDecimal subtract = BigDecimal.valueOf(longValue).subtract(valueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal divide = subtract.divide(add, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (divide.compareTo(bigDecimal) != 0) {
            bigDecimal = divide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : divide.stripTrailingZeros();
        }
        int scale = bigDecimal.scale();
        boolean z2 = this.g;
        int i2 = this.b;
        if (scale != 0) {
            String substring = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), i2), this.c), roundingMode).toPlainString().substring(2);
            sVar.getClass();
            if (z2) {
                sb.append('.');
            }
            sb.append(substring);
        } else if (i2 > 0) {
            if (z2) {
                sVar.getClass();
                sb.append('.');
            }
            for (int i3 = 0; i3 < i2; i3++) {
                sVar.getClass();
                sb.append('0');
            }
        }
        return true;
    }

    @Override // j$.time.format.i
    public final String toString() {
        return "Fraction(" + this.a + "," + this.b + "," + this.c + (this.g ? ",DecimalPoint" : "") + ")";
    }
}
