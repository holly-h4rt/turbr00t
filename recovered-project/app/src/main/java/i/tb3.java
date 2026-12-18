package i;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class tb3 extends sb3 {
    public tb3(ac3 ac3Var, WindowInsets windowInsets) {
        super(ac3Var, windowInsets);
    }

    @Override // i.rb3, i.xb3
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tb3) {
            tb3 tb3Var = (tb3) obj;
            if (Objects.equals(this.f12862, tb3Var.f12862) && Objects.equals(this.f12860, tb3Var.f12860) && rb3.O(this.f12861, tb3Var.f12861)) {
                return true;
            }
        }
        return false;
    }

    @Override // i.xb3
    public int hashCode() {
        return this.f12862.hashCode();
    }

    @Override // i.xb3
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public v70 mo9296() {
        DisplayCutout displayCutout = this.f12862.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new v70(displayCutout);
    }

    @Override // i.xb3
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ac3 mo9297() {
        return ac3.m3442(null, this.f12862.consumeDisplayCutout());
    }
}
