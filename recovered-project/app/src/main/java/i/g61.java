package i;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g61 extends q51 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Serializable f5966;

    public g61(Boolean bool) {
        this.f5966 = bool;
    }

    public g61(Number number) {
        this.f5966 = number;
    }

    public g61(String str) {
        Objects.requireNonNull(str);
        this.f5966 = str;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static boolean m5483(g61 g61Var) {
        Serializable serializable = g61Var.f5966;
        if (serializable instanceof Number) {
            Number number = (Number) serializable;
            if ((number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && g61.class == obj.getClass()) {
                g61 g61Var = (g61) obj;
                Serializable serializable = g61Var.f5966;
                Serializable serializable2 = this.f5966;
                if (serializable2 == null) {
                    if (serializable == null) {
                    }
                } else if (m5483(this) && m5483(g61Var)) {
                    if ((serializable2 instanceof BigInteger) || (serializable instanceof BigInteger)) {
                        return m5485().equals(g61Var.m5485());
                    }
                    if (m5484().longValue() == g61Var.m5484().longValue()) {
                    }
                } else {
                    if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
                        return serializable2.equals(serializable);
                    }
                    boolean z2 = serializable2 instanceof BigDecimal;
                    if (z2 && ((z = serializable instanceof BigDecimal))) {
                        if ((z2 ? (BigDecimal) serializable2 : y21.m10020(mo5487())).compareTo(z ? (BigDecimal) serializable : y21.m10020(g61Var.mo5487())) == 0) {
                        }
                    } else {
                        double doubleValue = m5484().doubleValue();
                        double doubleValue2 = g61Var.m5484().doubleValue();
                        if (doubleValue == doubleValue2 || (Double.isNaN(doubleValue) && Double.isNaN(doubleValue2))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long doubleToLongBits;
        Serializable serializable = this.f5966;
        if (serializable == null) {
            return 31;
        }
        if (m5483(this)) {
            doubleToLongBits = m5484().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(m5484().doubleValue());
        }
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Number m5484() {
        Serializable serializable = this.f5966;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new r71((String) serializable);
        }
        jw0.m6358("Primitive is neither a number nor a string");
        return null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final BigInteger m5485() {
        Serializable serializable = this.f5966;
        if (serializable instanceof BigInteger) {
            return (BigInteger) serializable;
        }
        if (m5483(this)) {
            return BigInteger.valueOf(m5484().longValue());
        }
        String mo5487 = mo5487();
        y21.m9973(mo5487);
        return new BigInteger(mo5487);
    }

    @Override // i.q51
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int mo5486() {
        return this.f5966 instanceof Number ? m5484().intValue() : Integer.parseInt(mo5487());
    }

    @Override // i.q51
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String mo5487() {
        Serializable serializable = this.f5966;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return m5484().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }
}
