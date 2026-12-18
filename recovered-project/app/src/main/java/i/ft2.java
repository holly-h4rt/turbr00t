package i;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ft2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public View f5772;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final HashMap f5773 = new HashMap();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList f5774 = new ArrayList();

    public ft2(View view) {
        this.f5772 = view;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ft2) {
            ft2 ft2Var = (ft2) obj;
            if (this.f5772 == ft2Var.f5772 && this.f5773.equals(ft2Var.f5773)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5773.hashCode() + (this.f5772.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder m5294 = f30.m5294("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        m5294.append(this.f5772);
        m5294.append("\n");
        String concat = m5294.toString().concat("    values:");
        HashMap hashMap = this.f5773;
        for (String str : hashMap.keySet()) {
            concat = concat + "    " + str + ": " + hashMap.get(str) + "\n";
        }
        return concat;
    }
}
