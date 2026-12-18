package com.codetroopers.betterpickers.numberpicker;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import i.zh1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class NumberPickerErrorTextView extends AppCompatTextView {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final zh1 f1962;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Handler f1963;

    public NumberPickerErrorTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1962 = new zh1(this, 16);
        this.f1963 = new Handler();
    }

    public NumberPickerErrorTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f1962 = new zh1(this, 16);
        this.f1963 = new Handler();
    }
}
