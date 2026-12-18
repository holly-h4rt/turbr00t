package com.codetroopers.betterpickers.numberpicker;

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
public class NumberView extends LinearLayout {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Typeface f1964;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Typeface f1965;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public ColorStateList f1966;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1967;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1968;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1969;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ZeroTopPaddingTextView f1970;

    public NumberView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1964 = Typeface.createFromAsset(context.getAssets(), "fonts/AndroidClockMono-Thin.ttf");
        this.f1966 = context.getResources().getColorStateList(R.color.dialog_text_color_holo_dark);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f1967 = (ZeroTopPaddingTextView) findViewById(R.id.number);
        this.f1968 = (ZeroTopPaddingTextView) findViewById(R.id.decimal);
        this.f1970 = (ZeroTopPaddingTextView) findViewById(R.id.decimal_separator);
        this.f1969 = (ZeroTopPaddingTextView) findViewById(R.id.minus_label);
        ZeroTopPaddingTextView zeroTopPaddingTextView = this.f1967;
        if (zeroTopPaddingTextView != null) {
            this.f1965 = zeroTopPaddingTextView.getTypeface();
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = this.f1967;
        Typeface typeface = this.f1964;
        if (zeroTopPaddingTextView2 != null) {
            zeroTopPaddingTextView2.setTypeface(typeface);
            this.f1967.m2705();
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView3 = this.f1968;
        if (zeroTopPaddingTextView3 != null) {
            zeroTopPaddingTextView3.setTypeface(typeface);
            this.f1968.m2705();
        }
        m2693();
    }

    public void setTheme(int i2) {
        if (i2 != -1) {
            this.f1966 = getContext().obtainStyledAttributes(i2, e02.f4769).getColorStateList(7);
        }
        m2693();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2692(String str, String str2, boolean z, boolean z2) {
        this.f1969.setVisibility(z2 ? 0 : 8);
        ZeroTopPaddingTextView zeroTopPaddingTextView = this.f1967;
        Typeface typeface = this.f1964;
        if (zeroTopPaddingTextView != null) {
            boolean equals = str.equals("");
            ZeroTopPaddingTextView zeroTopPaddingTextView2 = this.f1967;
            if (equals) {
                zeroTopPaddingTextView2.setText("-");
                this.f1967.setTypeface(typeface);
                this.f1967.setEnabled(false);
            } else {
                zeroTopPaddingTextView2.setText(str);
                ZeroTopPaddingTextView zeroTopPaddingTextView3 = this.f1967;
                if (z) {
                    zeroTopPaddingTextView3.setTypeface(this.f1965);
                    this.f1967.setEnabled(true);
                    this.f1967.m2706();
                    this.f1967.setVisibility(0);
                } else {
                    zeroTopPaddingTextView3.setTypeface(typeface);
                    this.f1967.setEnabled(true);
                }
            }
            this.f1967.m2705();
            this.f1967.setVisibility(0);
        }
        if (this.f1968 != null) {
            boolean equals2 = str2.equals("");
            ZeroTopPaddingTextView zeroTopPaddingTextView4 = this.f1968;
            if (equals2) {
                zeroTopPaddingTextView4.setVisibility(8);
            } else {
                zeroTopPaddingTextView4.setText(str2);
                this.f1968.setTypeface(typeface);
                this.f1968.setEnabled(true);
                this.f1968.m2705();
                this.f1968.setVisibility(0);
            }
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView5 = this.f1970;
        if (zeroTopPaddingTextView5 != null) {
            zeroTopPaddingTextView5.setVisibility(z ? 0 : 8);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2693() {
        ZeroTopPaddingTextView zeroTopPaddingTextView = this.f1967;
        if (zeroTopPaddingTextView != null) {
            zeroTopPaddingTextView.setTextColor(this.f1966);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = this.f1968;
        if (zeroTopPaddingTextView2 != null) {
            zeroTopPaddingTextView2.setTextColor(this.f1966);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView3 = this.f1970;
        if (zeroTopPaddingTextView3 != null) {
            zeroTopPaddingTextView3.setTextColor(this.f1966);
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView4 = this.f1969;
        if (zeroTopPaddingTextView4 != null) {
            zeroTopPaddingTextView4.setTextColor(this.f1966);
        }
    }
}
