package com.codetroopers.betterpickers.calendardatepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class TextViewWithCircularIndicator extends AppCompatTextView {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Paint f1827;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f1828;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f1829;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f1830;

    public TextViewWithCircularIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1827 = new Paint();
        Resources resources = context.getResources();
        this.f1828 = resources.getColor(R.color.bpBlue);
        resources.getDimensionPixelOffset(R.dimen.month_select_circle_radius);
        this.f1830 = context.getResources().getString(R.string.item_is_selected);
        m2675();
    }

    public TextViewWithCircularIndicator(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        this.f1827 = new Paint();
        Resources resources = context.getResources();
        this.f1828 = resources.getColor(R.color.bpBlue);
        resources.getDimensionPixelOffset(R.dimen.month_select_circle_radius);
        this.f1830 = context.getResources().getString(R.string.item_is_selected);
        m2675();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        CharSequence text = getText();
        return this.f1829 ? String.format(this.f1830, text) : text;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f1829) {
            int width = getWidth();
            int height = getHeight();
            canvas.drawCircle(width / 2, height / 2, Math.min(width, height) / 2, this.f1827);
        }
    }

    public void setCircleColor(int i2) {
        this.f1828 = i2;
        m2675();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2675() {
        Paint paint = this.f1827;
        paint.setFakeBoldText(true);
        paint.setAntiAlias(true);
        paint.setColor(this.f1828);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setStyle(Paint.Style.FILL);
        paint.setAlpha(60);
    }
}
