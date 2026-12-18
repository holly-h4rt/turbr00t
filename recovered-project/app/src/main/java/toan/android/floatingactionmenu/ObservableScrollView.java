package toan.android.floatingactionmenu;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;
import i.kr1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ObservableScrollView extends ScrollView {
    public ObservableScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
    }

    public void setOnScrollChangedListener(kr1 kr1Var) {
    }
}
