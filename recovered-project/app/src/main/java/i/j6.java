package i;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class j6 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ViewGroup.MarginLayoutParams f7606;

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f7606 = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m6193(View view) {
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
        if (layoutTransition == null || !layoutTransition.isChangingLayout()) {
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                if (!m6193(viewGroup.getChildAt(i2))) {
                }
            }
            return false;
        }
        return true;
    }
}
