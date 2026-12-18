package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g72 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final h72 f5986;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final h72 f5987;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Throwable f5988;

    public g72(h72 h72Var, h72 h72Var2, Throwable th) {
        this.f5987 = h72Var;
        this.f5986 = h72Var2;
        this.f5988 = th;
    }

    public /* synthetic */ g72(h72 h72Var, ku kuVar, Throwable th, int i2) {
        this(h72Var, (i2 & 2) != 0 ? null : kuVar, (i2 & 4) != 0 ? null : th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g72) {
            g72 g72Var = (g72) obj;
            if (y21.m9980(this.f5987, g72Var.f5987) && y21.m9980(this.f5986, g72Var.f5986) && y21.m9980(this.f5988, g72Var.f5988)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f5987.hashCode() * 31;
        h72 h72Var = this.f5986;
        int hashCode2 = (hashCode + (h72Var == null ? 0 : h72Var.hashCode())) * 31;
        Throwable th = this.f5988;
        return hashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "ConnectResult(plan=" + this.f5987 + ", nextPlan=" + this.f5986 + ", throwable=" + this.f5988 + ')';
    }
}
