package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vy1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final yi0 f15487;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float f15488;

    public vy1(float f, yi0 yi0Var) {
        yi0Var.getClass();
        this.f15488 = f;
        this.f15487 = yi0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vy1) {
            vy1 vy1Var = (vy1) obj;
            if (Float.compare(this.f15488, vy1Var.f15488) == 0 && y21.m9980(this.f15487, vy1Var.f15487)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f15487.hashCode() + (Float.hashCode(this.f15488) * 31);
    }

    public final String toString() {
        return "ProgressableFeature(progress=" + this.f15488 + ", feature=" + this.f15487 + ')';
    }
}
