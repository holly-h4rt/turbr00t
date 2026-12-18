package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gl0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final long f6234;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static String m5678(long j) {
        return "(" + Float.intBitsToFloat((int) (j >> 32)) + ", " + Float.intBitsToFloat((int) (j & 4294967295L)) + ')';
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static long m5679(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gl0) {
            if (this.f6234 == ((gl0) obj).f6234) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6234);
    }

    public final String toString() {
        return m5678(this.f6234);
    }
}
