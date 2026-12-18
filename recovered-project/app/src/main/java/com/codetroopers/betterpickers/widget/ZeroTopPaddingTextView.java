package com.codetroopers.betterpickers.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ZeroTopPaddingTextView extends AppCompatTextView {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final Typeface f2055 = Typeface.create("san-serif", 1);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final Typeface f2056 = Typeface.create("sans-serif-condensed", 1);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f2057;

    public ZeroTopPaddingTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZeroTopPaddingTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2057 = 0;
        context.getResources().getString(R.string.number_picker_seperator);
        context.getResources().getString(R.string.time_picker_time_seperator);
        setIncludeFontPadding(false);
        m2705();
    }

    public void setPaddingRight(int i2) {
        this.f2057 = i2;
        m2705();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2705() {
        float f;
        float f2;
        float f3 = 0.208f;
        if (getPaint().getTypeface() == null || !getPaint().getTypeface().equals(Typeface.DEFAULT_BOLD)) {
            f = 0.328f;
            f2 = 0.25f;
        } else {
            f = 0.208f;
            f2 = 0.208f;
        }
        if (getTypeface() != null && getTypeface().equals(f2055)) {
            f = 0.208f;
            f2 = 0.208f;
        }
        if (getTypeface() == null || !getTypeface().equals(f2056)) {
            f3 = f;
        } else {
            f2 = 0.208f;
        }
        setPadding(0, (int) (getTextSize() * (-f3)), this.f2057, (int) (getTextSize() * (-f2)));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2706() {
        setPadding(0, (int) (getTextSize() * (-0.208f)), this.f2057, (int) (getTextSize() * (-0.208f)));
    }
}
