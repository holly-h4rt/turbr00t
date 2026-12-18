package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lw2 implements Comparable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final short f9177;

    public /* synthetic */ lw2(short s) {
        this.f9177 = s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return y21.m10004(this.f9177 & 65535, ((lw2) obj).f9177 & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lw2) {
            if (this.f9177 == ((lw2) obj).f9177) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f9177);
    }

    public final String toString() {
        return String.valueOf(this.f9177 & 65535);
    }
}
