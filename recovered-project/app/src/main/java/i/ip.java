package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ip extends jp {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Throwable f7378;

    public ip(Throwable th) {
        this.f7378 = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ip) {
            if (y21.m9980(this.f7378, ((ip) obj).f7378)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f7378;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // i.jp
    public final String toString() {
        return "Closed(" + this.f7378 + ')';
    }
}
