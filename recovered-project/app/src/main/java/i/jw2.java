package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jw2 implements Comparable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f8031;

    public /* synthetic */ jw2(int i2) {
        this.f8031 = i2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return y21.m10004(this.f8031 ^ Integer.MIN_VALUE, ((jw2) obj).f8031 ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jw2) {
            if (this.f8031 == ((jw2) obj).f8031) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8031);
    }

    public final String toString() {
        return String.valueOf(this.f8031 & 4294967295L);
    }
}
