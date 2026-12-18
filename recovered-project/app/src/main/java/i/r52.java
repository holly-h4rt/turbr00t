package i;

import android.content.res.Resources;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r52 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Resources.Theme f12755;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Resources f12756;

    public r52(Resources resources, Resources.Theme theme) {
        this.f12756 = resources;
        this.f12755 = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r52.class == obj.getClass()) {
            r52 r52Var = (r52) obj;
            if (this.f12756.equals(r52Var.f12756) && Objects.equals(this.f12755, r52Var.f12755)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f12756, this.f12755);
    }
}
