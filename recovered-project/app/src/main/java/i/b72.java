package i;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class b72 extends Drawable {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float f3042;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Rect f3044;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public PorterDuffColorFilter f3045;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public ColorStateList f3046;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public ColorStateList f3048;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Paint f3049;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public float f3050;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final RectF f3051;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f3043 = false;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f3047 = true;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public PorterDuff.Mode f3041 = PorterDuff.Mode.SRC_IN;

    public b72(float f, ColorStateList colorStateList) {
        this.f3050 = f;
        Paint paint = new Paint(5);
        this.f3049 = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f3048 = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f3048.getDefaultColor()));
        this.f3051 = new RectF();
        this.f3044 = new Rect();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        PorterDuffColorFilter porterDuffColorFilter = this.f3045;
        Paint paint = this.f3049;
        if (porterDuffColorFilter == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f3045);
            z = true;
        }
        RectF rectF = this.f3051;
        float f = this.f3050;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f3044, this.f3050);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f3046;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f3048) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m3689(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f3048;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f3049;
        boolean z = colorForState != paint.getColor();
        if (z) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f3046;
        if (colorStateList2 == null || (mode = this.f3041) == null) {
            return z;
        }
        this.f3045 = m3690(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f3049.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f3049.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f3046 = colorStateList;
        this.f3045 = m3690(colorStateList, this.f3041);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f3041 = mode;
        this.f3045 = m3690(this.f3046, mode);
        invalidateSelf();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m3689(Rect rect) {
        float f;
        if (rect == null) {
            rect = getBounds();
        }
        float f2 = rect.left;
        float f3 = rect.top;
        float f4 = rect.right;
        float f5 = rect.bottom;
        RectF rectF = this.f3051;
        rectF.set(f2, f3, f4, f5);
        Rect rect2 = this.f3044;
        rect2.set(rect);
        if (this.f3043) {
            float f6 = this.f3042;
            float f7 = this.f3050;
            if (this.f3047) {
                double d = (1.0d - c72.f3596) * f7;
                f = (float) ((1.5f * f6) + d);
                f6 = (float) (d + f6);
            } else {
                f = f6 * 1.5f;
            }
            rect2.inset((int) Math.ceil(f6), (int) Math.ceil(f));
            rectF.set(rect2);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final PorterDuffColorFilter m3690(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }
}
