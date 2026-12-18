package acr.browser.lightning.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SafeFlexboxLayoutManager extends FlexboxLayoutManager {
    public SafeFlexboxLayoutManager(Context context) {
        super(context);
    }

    public SafeFlexboxLayoutManager(Context context, int i2) {
        super(context, i2);
    }

    public SafeFlexboxLayoutManager(Context context, int i2, int i3) {
        super(context, i2, i3);
    }

    public SafeFlexboxLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
    }

    @Override // androidx.recyclerview.widget.r
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new FlexboxLayoutManager.LayoutParams(layoutParams);
    }
}
