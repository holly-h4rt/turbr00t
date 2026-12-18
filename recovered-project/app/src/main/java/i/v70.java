package i;

import android.view.DisplayCutout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v70 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final DisplayCutout f15033;

    public v70(DisplayCutout displayCutout) {
        this.f15033 = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v70.class != obj.getClass()) {
            return false;
        }
        return this.f15033.equals(((v70) obj).f15033);
    }

    public final int hashCode() {
        return this.f15033.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f15033 + "}";
    }
}
