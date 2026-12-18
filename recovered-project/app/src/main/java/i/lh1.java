package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lh1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final r21 f8977;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f8978;

    public lh1(String str, r21 r21Var) {
        this.f8978 = str;
        this.f8977 = r21Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof lh1) {
                lh1 lh1Var = (lh1) obj;
                if (!this.f8978.equals(lh1Var.f8978) || !this.f8977.equals(lh1Var.f8977)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f8977.hashCode() + (this.f8978.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f8978 + ", range=" + this.f8977 + ')';
    }
}
