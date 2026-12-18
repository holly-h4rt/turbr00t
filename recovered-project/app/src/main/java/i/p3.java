package i;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class p3 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f11484;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f11485;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f11486;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Object f11487;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p3) {
            p3 p3Var = (p3) obj;
            int i2 = this.f11486;
            if (i2 == p3Var.f11486) {
                if (i2 == 8 && Math.abs(this.f11484 - this.f11485) == 1 && this.f11484 == p3Var.f11485 && this.f11485 == p3Var.f11484) {
                    return true;
                }
                if (this.f11484 == p3Var.f11484 && this.f11485 == p3Var.f11485) {
                    Object obj2 = this.f11487;
                    Object obj3 = p3Var.f11487;
                    if (obj2 != null) {
                        if (obj2.equals(obj3)) {
                            return true;
                        }
                    } else if (obj3 == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f11486 * 31) + this.f11485) * 31) + this.f11484;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i2 = this.f11486;
        sb.append(i2 != 1 ? i2 != 2 ? i2 != 4 ? i2 != 8 ? "??" : "mv" : "up" : "rm" : "add");
        sb.append(",s:");
        sb.append(this.f11485);
        sb.append("c:");
        sb.append(this.f11484);
        sb.append(",p:");
        sb.append(this.f11487);
        sb.append("]");
        return sb.toString();
    }
}
