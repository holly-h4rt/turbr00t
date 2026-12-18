package i;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yj2 {
    public int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f16780;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f16781;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f16782;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f16783;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f16784;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public Bitmap f16785;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public float f16786;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f16787;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public float f16788;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final float f16789;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final TextPaint f16790;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final float f16791;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public CharSequence f16792;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public Layout.Alignment f16793;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Paint f16794;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final Paint f16795;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float f16796;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float f16797;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float f16798;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public Rect f16799;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public StaticLayout f16800;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f16801;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f16802;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public StaticLayout f16803;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public int f16804;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public int f16805;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f16806;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public float f16807;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f16808;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f16809;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f16810;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public float f16811;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public float f16812;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f16813;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f16814;

    public yj2(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f16789 = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f16791 = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f16797 = round;
        this.f16796 = round;
        this.f16798 = round;
        TextPaint textPaint = new TextPaint();
        this.f16790 = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f16794 = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f16795 = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10142(Canvas canvas, boolean z) {
        Canvas canvas2;
        boolean z2;
        if (!z) {
            this.f16799.getClass();
            this.f16785.getClass();
            canvas.drawBitmap(this.f16785, (Rect) null, this.f16799, this.f16795);
            return;
        }
        StaticLayout staticLayout = this.f16803;
        StaticLayout staticLayout2 = this.f16800;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(this.f16801, this.f16804);
        if (Color.alpha(this.f16814) > 0) {
            int i2 = this.f16814;
            Paint paint = this.f16794;
            paint.setColor(i2);
            canvas2 = canvas;
            canvas2.drawRect(-this.f16805, 0.0f, staticLayout.getWidth() + this.f16805, staticLayout.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        int i3 = this.f16806;
        TextPaint textPaint = this.f16790;
        if (i3 == 1) {
            textPaint.setStrokeJoin(Paint.Join.ROUND);
            textPaint.setStrokeWidth(this.f16797);
            textPaint.setColor(this.f16808);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else {
            float f = this.f16796;
            if (i3 == 2) {
                float f2 = this.f16798;
                textPaint.setShadowLayer(f, f2, f2, this.f16808);
            } else {
                if (i3 != 3) {
                    z2 = i3 != 4;
                }
                int i4 = this.f16808;
                int i5 = -1;
                if (z2) {
                    i5 = i4;
                    i4 = -1;
                }
                float f3 = f / 2.0f;
                textPaint.setColor(this.f16782);
                textPaint.setStyle(Paint.Style.FILL);
                float f4 = -f3;
                textPaint.setShadowLayer(f, f4, f4, i4);
                staticLayout2.draw(canvas2);
                textPaint.setShadowLayer(f, f3, f3, i5);
            }
        }
        textPaint.setColor(this.f16782);
        textPaint.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(save);
    }
}
