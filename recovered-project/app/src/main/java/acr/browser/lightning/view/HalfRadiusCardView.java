package acr.browser.lightning.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class HalfRadiusCardView extends CardView {
    public HalfRadiusCardView(Context context) {
        super(context, null);
    }

    public HalfRadiusCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HalfRadiusCardView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (measuredHeight <= 0.0f || ((int) getRadius()) == ((int) measuredHeight)) {
            return;
        }
        setRadius(measuredHeight);
    }
}
