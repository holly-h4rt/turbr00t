package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jw extends kw {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f8026;

    public jw(int i2) {
        this.f8026 = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof jw) && this.f8026 == ((jw) obj).f8026;
        }
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8026);
    }

    public final String toString() {
        return f30.m5269(this.f8026, "ConstraintsNotMet(reason=", ")");
    }
}
