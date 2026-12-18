package i;

import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fz2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f5834;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final hz2 f5835;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean f5836;

    public fz2(hz2 hz2Var, boolean z, boolean z2) {
        this.f5835 = hz2Var;
        this.f5834 = z;
        this.f5836 = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fz2) {
            fz2 fz2Var = (fz2) obj;
            if (this.f5834 == fz2Var.f5834 && this.f5836 == fz2Var.f5836 && Objects.equals(this.f5835, fz2Var.f5835)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f5835, Boolean.valueOf(this.f5834), Boolean.valueOf(this.f5836));
    }
}
