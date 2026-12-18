package i;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r71 extends Number {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f12779;

    public r71(String str) {
        this.f12779 = str;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() {
        return y21.m10020(this.f12779);
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f12779);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r71) {
            return this.f12779.equals(((r71) obj).f12779);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f12779);
    }

    public final int hashCode() {
        return this.f12779.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.f12779;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(str);
            }
        } catch (NumberFormatException unused2) {
            return y21.m10020(str).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.f12779;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return y21.m10020(str).longValue();
        }
    }

    public final String toString() {
        return this.f12779;
    }
}
