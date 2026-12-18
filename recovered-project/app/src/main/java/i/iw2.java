package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class iw2 implements Comparable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final byte f7453;

    public /* synthetic */ iw2(byte b) {
        this.f7453 = b;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return y21.m10004(this.f7453 & 255, ((iw2) obj).f7453 & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iw2) {
            if (this.f7453 == ((iw2) obj).f7453) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f7453);
    }

    public final String toString() {
        return String.valueOf(this.f7453 & 255);
    }
}
