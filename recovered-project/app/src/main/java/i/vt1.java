package i;

import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vt1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f15432;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object f15433;

    public vt1(Object obj, Object obj2) {
        this.f15433 = obj;
        this.f15432 = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vt1)) {
            return false;
        }
        vt1 vt1Var = (vt1) obj;
        return Objects.equals(vt1Var.f15433, this.f15433) && Objects.equals(vt1Var.f15432, this.f15432);
    }

    public final int hashCode() {
        Object obj = this.f15433;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f15432;
        return hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "Pair{" + this.f15433 + " " + this.f15432 + "}";
    }
}
