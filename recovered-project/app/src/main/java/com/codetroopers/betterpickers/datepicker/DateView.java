package com.codetroopers.betterpickers.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.View;
import com.codetroopers.betterpickers.widget.PickerLinearLayout;
import com.codetroopers.betterpickers.widget.UnderlinePageIndicatorPicker;
import com.codetroopers.betterpickers.widget.ZeroTopPaddingTextView;
import com.turbr00t.idm.R;
import i.e02;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DateView extends PickerLinearLayout {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Typeface f1870;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public UnderlinePageIndicatorPicker f1871;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public ColorStateList f1872;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1873;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1874;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Typeface f1875;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1876;

    public DateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1875 = Typeface.createFromAsset(context.getAssets(), "fonts/AndroidClockMono-Thin.ttf");
        this.f1870 = Typeface.create(Typeface.SANS_SERIF, 1);
        this.f1872 = context.getResources().getColorStateList(R.color.dialog_text_color_holo_dark);
        setWillNotDraw(false);
    }

    public ZeroTopPaddingTextView getDate() {
        return this.f1874;
    }

    public ZeroTopPaddingTextView getMonth() {
        return this.f1873;
    }

    public ZeroTopPaddingTextView getYear() {
        return this.f1876;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f1871.setTitleView(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        ZeroTopPaddingTextView zeroTopPaddingTextView;
        super.onFinishInflate();
        this.f1873 = (ZeroTopPaddingTextView) findViewById(R.id.month);
        this.f1874 = (ZeroTopPaddingTextView) findViewById(R.id.date);
        this.f1876 = (ZeroTopPaddingTextView) findViewById(R.id.year_label);
        char[] dateFormatOrder = DateFormat.getDateFormatOrder(getContext());
        removeAllViews();
        for (char c : dateFormatOrder) {
            if (c == 'M') {
                zeroTopPaddingTextView = this.f1873;
            } else if (c == 'd') {
                zeroTopPaddingTextView = this.f1874;
            } else if (c == 'y') {
                zeroTopPaddingTextView = this.f1876;
            }
            addView(zeroTopPaddingTextView);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = this.f1874;
        Typeface typeface = this.f1875;
        if (zeroTopPaddingTextView2 != null) {
            zeroTopPaddingTextView2.setTypeface(typeface);
            this.f1874.m2705();
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView3 = this.f1873;
        if (zeroTopPaddingTextView3 != null) {
            zeroTopPaddingTextView3.setTypeface(typeface);
            this.f1873.m2705();
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView4 = this.f1873;
        if (zeroTopPaddingTextView4 != null) {
            zeroTopPaddingTextView4.setTextColor(this.f1872);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView5 = this.f1874;
        if (zeroTopPaddingTextView5 != null) {
            zeroTopPaddingTextView5.setTextColor(this.f1872);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView6 = this.f1876;
        if (zeroTopPaddingTextView6 != null) {
            zeroTopPaddingTextView6.setTextColor(this.f1872);
        }
    }

    public void setOnClick(View.OnClickListener onClickListener) {
        this.f1874.setOnClickListener(onClickListener);
        this.f1873.setOnClickListener(onClickListener);
        this.f1876.setOnClickListener(onClickListener);
    }

    public void setTheme(int i2) {
        if (i2 != -1) {
            this.f1872 = getContext().obtainStyledAttributes(i2, e02.f4769).getColorStateList(8);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView = this.f1873;
        if (zeroTopPaddingTextView != null) {
            zeroTopPaddingTextView.setTextColor(this.f1872);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = this.f1874;
        if (zeroTopPaddingTextView2 != null) {
            zeroTopPaddingTextView2.setTextColor(this.f1872);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView3 = this.f1876;
        if (zeroTopPaddingTextView3 != null) {
            zeroTopPaddingTextView3.setTextColor(this.f1872);
        }
    }

    public void setUnderlinePage(UnderlinePageIndicatorPicker underlinePageIndicatorPicker) {
        this.f1871 = underlinePageIndicatorPicker;
    }

    @Override // com.codetroopers.betterpickers.widget.PickerLinearLayout
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final View mo2681(int i2) {
        return getChildAt(i2);
    }
}
