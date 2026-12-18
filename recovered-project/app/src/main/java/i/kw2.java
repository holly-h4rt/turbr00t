package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kw2 implements Comparable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final long f8693;

    public /* synthetic */ kw2(long j) {
        this.f8693 = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return y21.m10005(this.f8693 ^ Long.MIN_VALUE, ((kw2) obj).f8693 ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kw2) {
            if (this.f8693 == ((kw2) obj).f8693) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8693);
    }

    public final String toString() {
        long j = this.f8693;
        if (j >= 0) {
            y21.m9977(10);
            String l = Long.toString(j, 10);
            l.getClass();
            return l;
        }
        long j2 = ((j >>> 1) / 10) << 1;
        long j3 = j - (j2 * 10);
        if (j3 >= 10) {
            j3 -= 10;
            j2++;
        }
        y21.m9977(10);
        String l2 = Long.toString(j2, 10);
        l2.getClass();
        y21.m9977(10);
        String l3 = Long.toString(j3, 10);
        l3.getClass();
        return l2.concat(l3);
    }
}
