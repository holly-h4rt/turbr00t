package i;

import java.util.List;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kn0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f8481;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public String f8482;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public List f8483;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kn0) {
            kn0 kn0Var = (kn0) obj;
            if (Objects.equals(this.f8482, kn0Var.f8482) && Objects.equals(this.f8481, kn0Var.f8481) && Objects.equals(this.f8483, kn0Var.f8483)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8482, this.f8481, this.f8483);
    }
}
