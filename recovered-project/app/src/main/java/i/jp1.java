package i;

import android.net.NetworkRequest;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jp1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final /* synthetic */ int f7947 = 0;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object f7948;

    static {
        qb1.m8389("NetworkRequestCompat");
    }

    public jp1(NetworkRequest networkRequest) {
        this.f7948 = networkRequest;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof jp1) && y21.m9980(this.f7948, ((jp1) obj).f7948);
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.f7948;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f7948 + ")";
    }
}
