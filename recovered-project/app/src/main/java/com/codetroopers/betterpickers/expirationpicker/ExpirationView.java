package com.codetroopers.betterpickers.expirationpicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.codetroopers.betterpickers.widget.PickerLinearLayout;
import com.codetroopers.betterpickers.widget.UnderlinePageIndicatorPicker;
import com.codetroopers.betterpickers.widget.ZeroTopPaddingTextView;
import com.turbr00t.idm.R;
import i.e02;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ExpirationView extends PickerLinearLayout {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1905;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public ColorStateList f1906;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1907;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1908;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public UnderlinePageIndicatorPicker f1909;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Typeface f1910;

    public ExpirationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1910 = Typeface.createFromAsset(context.getAssets(), "fonts/AndroidClockMono-Thin.ttf");
        Typeface.create(Typeface.SANS_SERIF, 1);
        this.f1906 = context.getResources().getColorStateList(R.color.dialog_text_color_holo_dark);
        setWillNotDraw(false);
    }

    public ZeroTopPaddingTextView getMonth() {
        return this.f1907;
    }

    public ZeroTopPaddingTextView getYear() {
        return this.f1908;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f1909.setTitleView(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f1907 = (ZeroTopPaddingTextView) findViewById(R.id.month);
        this.f1908 = (ZeroTopPaddingTextView) findViewById(R.id.year_label);
        this.f1905 = (ZeroTopPaddingTextView) findViewById(R.id.expiration_seperator);
        ZeroTopPaddingTextView zeroTopPaddingTextView = this.f1907;
        Typeface typeface = this.f1910;
        if (zeroTopPaddingTextView != null) {
            zeroTopPaddingTextView.setTypeface(typeface);
            this.f1907.m2705();
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = this.f1908;
        if (zeroTopPaddingTextView2 != null) {
            zeroTopPaddingTextView2.setTypeface(typeface);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView3 = this.f1905;
        if (zeroTopPaddingTextView3 != null) {
            zeroTopPaddingTextView3.setTypeface(typeface);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView4 = this.f1907;
        if (zeroTopPaddingTextView4 != null) {
            zeroTopPaddingTextView4.setTextColor(this.f1906);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView5 = this.f1908;
        if (zeroTopPaddingTextView5 != null) {
            zeroTopPaddingTextView5.setTextColor(this.f1906);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView6 = this.f1905;
        if (zeroTopPaddingTextView6 != null) {
            zeroTopPaddingTextView6.setTextColor(this.f1906);
        }
    }

    public void setOnClick(View.OnClickListener onClickListener) {
        this.f1907.setOnClickListener(onClickListener);
        this.f1908.setOnClickListener(onClickListener);
    }

    public void setTheme(int i2) {
        if (i2 != -1) {
            this.f1906 = getContext().obtainStyledAttributes(i2, e02.f4769).getColorStateList(8);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView = this.f1907;
        if (zeroTopPaddingTextView != null) {
            zeroTopPaddingTextView.setTextColor(this.f1906);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = this.f1908;
        if (zeroTopPaddingTextView2 != null) {
            zeroTopPaddingTextView2.setTextColor(this.f1906);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView3 = this.f1905;
        if (zeroTopPaddingTextView3 != null) {
            zeroTopPaddingTextView3.setTextColor(this.f1906);
        }
    }

    public void setUnderlinePage(UnderlinePageIndicatorPicker underlinePageIndicatorPicker) {
        this.f1909 = underlinePageIndicatorPicker;
    }

    @Override // com.codetroopers.betterpickers.widget.PickerLinearLayout
    /* renamed from: ۦۖ۫ */
    public final View mo2681(int i2) {
        int[] iArr = {0, 2};
        if (i2 > 2) {
            return null;
        }
        return getChildAt(iArr[i2]);
    }
}
