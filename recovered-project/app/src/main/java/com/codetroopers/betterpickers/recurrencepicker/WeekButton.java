package com.codetroopers.betterpickers.recurrencepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ToggleButton;
import i.i63;
import i.u53;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class WeekButton extends ToggleButton {
    public WeekButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public WeekButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public static void setSuggestedWidth(int i2) {
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        if (measuredHeight > 0 && measuredWidth > 0) {
            if (measuredWidth < measuredHeight) {
                u53 u53Var = i63.f7043;
                if (View.MeasureSpec.getMode(getMeasuredHeightAndState()) != 1073741824) {
                    measuredHeight = measuredWidth;
                }
            } else if (measuredHeight < measuredWidth) {
                u53 u53Var2 = i63.f7043;
                if (View.MeasureSpec.getMode(getMeasuredWidthAndState()) != 1073741824) {
                    measuredWidth = measuredHeight;
                }
            }
            setMeasuredDimension(measuredHeight, measuredWidth);
        }
        measuredWidth = measuredHeight;
        measuredHeight = measuredWidth;
        setMeasuredDimension(measuredHeight, measuredWidth);
    }
}
