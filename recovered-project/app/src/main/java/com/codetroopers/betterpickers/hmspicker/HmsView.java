package com.codetroopers.betterpickers.hmspicker;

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
public class HmsView extends LinearLayout {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1932;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final Typeface f1933;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public ColorStateList f1934;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1935;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1936;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1937;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1938;

    public HmsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1933 = Typeface.createFromAsset(context.getAssets(), "fonts/AndroidClockMono-Thin.ttf");
        this.f1934 = context.getResources().getColorStateList(R.color.dialog_text_color_holo_dark);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f1935 = (ZeroTopPaddingTextView) findViewById(R.id.hours_ones);
        this.f1938 = (ZeroTopPaddingTextView) findViewById(R.id.minutes_tens);
        this.f1936 = (ZeroTopPaddingTextView) findViewById(R.id.minutes_ones);
        this.f1932 = (ZeroTopPaddingTextView) findViewById(R.id.seconds_tens);
        this.f1937 = (ZeroTopPaddingTextView) findViewById(R.id.seconds_ones);
        ZeroTopPaddingTextView zeroTopPaddingTextView = this.f1935;
        if (zeroTopPaddingTextView != null) {
            zeroTopPaddingTextView.getTypeface();
            this.f1935.m2706();
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = this.f1938;
        if (zeroTopPaddingTextView2 != null) {
            zeroTopPaddingTextView2.m2706();
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView3 = this.f1936;
        if (zeroTopPaddingTextView3 != null) {
            zeroTopPaddingTextView3.m2706();
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView4 = this.f1932;
        Typeface typeface = this.f1933;
        if (zeroTopPaddingTextView4 != null) {
            zeroTopPaddingTextView4.setTypeface(typeface);
            this.f1932.m2705();
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView5 = this.f1937;
        if (zeroTopPaddingTextView5 != null) {
            zeroTopPaddingTextView5.setTypeface(typeface);
            this.f1937.m2705();
        }
    }

    public void setTheme(int i2) {
        if (i2 != -1) {
            this.f1934 = getContext().obtainStyledAttributes(i2, e02.f4769).getColorStateList(7);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView = this.f1935;
        if (zeroTopPaddingTextView != null) {
            zeroTopPaddingTextView.setTextColor(this.f1934);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = this.f1936;
        if (zeroTopPaddingTextView2 != null) {
            zeroTopPaddingTextView2.setTextColor(this.f1934);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView3 = this.f1938;
        if (zeroTopPaddingTextView3 != null) {
            zeroTopPaddingTextView3.setTextColor(this.f1934);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView4 = this.f1937;
        if (zeroTopPaddingTextView4 != null) {
            zeroTopPaddingTextView4.setTextColor(this.f1934);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView5 = this.f1932;
        if (zeroTopPaddingTextView5 != null) {
            zeroTopPaddingTextView5.setTextColor(this.f1934);
        }
    }
}
