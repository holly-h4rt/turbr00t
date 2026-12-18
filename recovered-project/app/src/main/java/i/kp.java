package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kp {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final jp f8492 = new Object();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object f8493;

    public /* synthetic */ kp(Object obj) {
        this.f8493 = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kp) {
            if (y21.m9980(this.f8493, ((kp) obj).f8493)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f8493;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f8493;
        if (obj instanceof ip) {
            return ((ip) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
