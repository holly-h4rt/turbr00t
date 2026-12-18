package i;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vc0 extends y0 {
    @Override // i.y0
    public final void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
        super.onInitializeAccessibilityNodeInfo(view, f1Var);
        if (DrawerLayout.includeChildForAccessibility(view)) {
            return;
        }
        f1Var.f5306.setParent(null);
    }
}
