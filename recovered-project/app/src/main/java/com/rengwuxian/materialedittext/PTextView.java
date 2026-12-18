package com.rengwuxian.materialedittext;

import android.content.Context;
import android.util.AttributeSet;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PTextView extends ETextView {
    public PTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // com.rengwuxian.materialedittext.ETextView
    public final Integer getCustomIconColor(Context context) {
        return d43.m4567(context).m7861(null);
    }

    @Override // com.rengwuxian.materialedittext.ETextView
    public final Integer getCustomTextColor(Context context) {
        return d43.m4567(context).m7854(null);
    }
}
