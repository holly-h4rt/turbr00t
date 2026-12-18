package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class px extends v {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final hq f11886 = new hq(5);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f11887;

    public px() {
        super(f11886);
        this.f11887 = "Room Invalidation Tracker Refresh";
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof px) && y21.m9980(this.f11887, ((px) obj).f11887);
        }
        return true;
    }

    public final int hashCode() {
        return this.f11887.hashCode();
    }

    public final String toString() {
        return zw1.m10446(new StringBuilder("CoroutineName("), this.f11887, ')');
    }
}
