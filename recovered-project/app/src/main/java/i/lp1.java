package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lp1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean f9084;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f9085;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f9086;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean f9087;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean f9088;

    public lp1(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.f9087 = z;
        this.f9086 = z2;
        this.f9088 = z3;
        this.f9085 = z4;
        this.f9084 = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof lp1) {
            lp1 lp1Var = (lp1) obj;
            if (this.f9087 == lp1Var.f9087 && this.f9086 == lp1Var.f9086 && this.f9088 == lp1Var.f9088 && this.f9085 == lp1Var.f9085 && this.f9084 == lp1Var.f9084) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f9084) + ((Boolean.hashCode(this.f9085) + ((Boolean.hashCode(this.f9088) + ((Boolean.hashCode(this.f9086) + (Boolean.hashCode(this.f9087) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "NetworkState(isConnected=" + this.f9087 + ", isValidated=" + this.f9086 + ", isMetered=" + this.f9088 + ", isNotRoaming=" + this.f9085 + ", isBlocked=" + this.f9084 + ")";
    }
}
