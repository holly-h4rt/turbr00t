package com.codetroopers.betterpickers.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.codetroopers.betterpickers.widget.ZeroTopPaddingTextView;
import com.turbr00t.idm.R;
import i.e02;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TimerView extends LinearLayout {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Typeface f2035;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Typeface f2036;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f2037;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f2038;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f2039;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f2040;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ZeroTopPaddingTextView f2041;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public ColorStateList f2042;

    public TimerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2035 = Typeface.createFromAsset(context.getAssets(), "fonts/AndroidClockMono-Thin.ttf");
        this.f2042 = context.getResources().getColorStateList(R.color.dialog_text_color_holo_dark);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f2041 = (ZeroTopPaddingTextView) findViewById(R.id.hours_tens);
        this.f2040 = (ZeroTopPaddingTextView) findViewById(R.id.minutes_tens);
        this.f2038 = (ZeroTopPaddingTextView) findViewById(R.id.hours_ones);
        this.f2039 = (ZeroTopPaddingTextView) findViewById(R.id.minutes_ones);
        this.f2037 = (ZeroTopPaddingTextView) findViewById(R.id.hours_seperator);
        ZeroTopPaddingTextView zeroTopPaddingTextView = this.f2038;
        if (zeroTopPaddingTextView != null) {
            this.f2036 = zeroTopPaddingTextView.getTypeface();
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = this.f2040;
        Typeface typeface = this.f2035;
        if (zeroTopPaddingTextView2 != null) {
            zeroTopPaddingTextView2.setTypeface(typeface);
            this.f2040.m2705();
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView3 = this.f2039;
        if (zeroTopPaddingTextView3 != null) {
            zeroTopPaddingTextView3.setTypeface(typeface);
            this.f2039.m2705();
        }
    }

    public void setTheme(int i2) {
        if (i2 != -1) {
            this.f2042 = getContext().obtainStyledAttributes(i2, e02.f4769).getColorStateList(7);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView = this.f2038;
        if (zeroTopPaddingTextView != null) {
            zeroTopPaddingTextView.setTextColor(this.f2042);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = this.f2039;
        if (zeroTopPaddingTextView2 != null) {
            zeroTopPaddingTextView2.setTextColor(this.f2042);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView3 = this.f2041;
        if (zeroTopPaddingTextView3 != null) {
            zeroTopPaddingTextView3.setTextColor(this.f2042);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView4 = this.f2040;
        if (zeroTopPaddingTextView4 != null) {
            zeroTopPaddingTextView4.setTextColor(this.f2042);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView5 = this.f2037;
        if (zeroTopPaddingTextView5 != null) {
            zeroTopPaddingTextView5.setTextColor(this.f2042);
        }
    }
}
