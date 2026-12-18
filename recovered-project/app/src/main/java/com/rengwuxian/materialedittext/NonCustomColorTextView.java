package com.rengwuxian.materialedittext;

import android.content.Context;
import android.util.AttributeSet;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class NonCustomColorTextView extends ETextView {
    public NonCustomColorTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NonCustomColorTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // com.rengwuxian.materialedittext.ETextView
    public final Integer getCustomIconColor(Context context) {
        return null;
    }

    @Override // com.rengwuxian.materialedittext.ETextView
    public final Integer getCustomTextColor(Context context) {
        return null;
    }
}
