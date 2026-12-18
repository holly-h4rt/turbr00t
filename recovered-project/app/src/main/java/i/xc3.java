package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xc3 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f16204;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f16205;

    public xc3(String str, int i2) {
        str.getClass();
        this.f16205 = str;
        this.f16204 = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xc3) {
            xc3 xc3Var = (xc3) obj;
            if (y21.m9980(this.f16205, xc3Var.f16205) && this.f16204 == xc3Var.f16204) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f16204) + (this.f16205.hashCode() * 31);
    }

    public final String toString() {
        return "WorkGenerationalId(workSpecId=" + this.f16205 + ", generation=" + this.f16204 + ")";
    }
}
