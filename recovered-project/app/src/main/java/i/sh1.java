package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public interface sh1 {
    boolean isDisablePopup(View view);

    default boolean showPopup(View view) {
        return false;
    }
}
