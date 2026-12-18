package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tc0 extends Drawable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final float f13952 = 0.7853982f;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final float f13953;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final int f13954;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final float f13955;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f13956;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final float f13957;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f13958;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public float f13959;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Path f13960;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int f13961;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float f13962;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Paint f13963;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float f13964;

    public tc0(Context context) {
        Paint paint = new Paint();
        this.f13963 = paint;
        this.f13960 = new Path();
        this.f13958 = false;
        this.f13954 = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, t02.f13744, R.attr.drawerArrowStyle, 2132017384);
        int color = obtainStyledAttributes.getColor(3, 0);
        if (color != paint.getColor()) {
            paint.setColor(color);
            invalidateSelf();
        }
        float dimension = obtainStyledAttributes.getDimension(7, 0.0f);
        if (paint.getStrokeWidth() != dimension) {
            paint.setStrokeWidth(dimension);
            this.f13953 = (float) (Math.cos(f13952) * (dimension / 2.0f));
            invalidateSelf();
        }
        boolean z = obtainStyledAttributes.getBoolean(6, true);
        if (this.f13956 != z) {
            this.f13956 = z;
            invalidateSelf();
        }
        float round = Math.round(obtainStyledAttributes.getDimension(5, 0.0f));
        if (round != this.f13955) {
            this.f13955 = round;
            invalidateSelf();
        }
        this.f13961 = obtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f13964 = Math.round(obtainStyledAttributes.getDimension(2, 0.0f));
        this.f13962 = Math.round(obtainStyledAttributes.getDimension(0, 0.0f));
        this.f13957 = obtainStyledAttributes.getDimension(1, 0.0f);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static float m9298(float f, float f2, float f3) {
        return f30.m5282(f2, f, f3, f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f;
        float f2;
        Rect bounds = getBounds();
        int i2 = this.f13954;
        boolean z = i2 != 0 && (i2 == 1 || (i2 == 3 ? getLayoutDirection() == 0 : getLayoutDirection() == 1));
        float f3 = this.f13962;
        float sqrt = (float) Math.sqrt(f3 * f3 * 2.0f);
        float f4 = this.f13959;
        float f5 = this.f13964;
        float m9298 = m9298(f5, sqrt, f4);
        float m92982 = m9298(f5, this.f13957, this.f13959);
        float f6 = this.f13959;
        float f7 = this.f13953;
        float round = Math.round(m9298(0.0f, f7, f6));
        float m92983 = m9298(0.0f, f13952, this.f13959);
        if (z) {
            f = 0.0f;
            f2 = 180.0f;
        } else {
            f = -180.0f;
            f2 = 0.0f;
        }
        float m92984 = m9298(f, f2, this.f13959);
        double d = m9298;
        double d2 = m92983;
        float round2 = (float) Math.round(Math.cos(d2) * d);
        float round3 = (float) Math.round(Math.sin(d2) * d);
        Path path = this.f13960;
        path.rewind();
        Paint paint = this.f13963;
        float strokeWidth = paint.getStrokeWidth();
        float f8 = this.f13955;
        float m92985 = m9298(strokeWidth + f8, -f7, this.f13959);
        float f9 = (-m92982) / 2.0f;
        path.moveTo(f9 + round, 0.0f);
        path.rLineTo(m92982 - (round * 2.0f), 0.0f);
        path.moveTo(f9, m92985);
        path.rLineTo(round2, round3);
        path.moveTo(f9, -m92985);
        path.rLineTo(round2, -round3);
        path.close();
        canvas.save();
        canvas.translate(bounds.centerX(), (paint.getStrokeWidth() * 1.5f) + f8 + ((((int) ((bounds.height() - (3.0f * r4)) - (f8 * 2.0f))) / 4) << 1));
        if (this.f13956) {
            canvas.rotate((this.f13958 ^ z ? -1 : 1) * m92984);
        } else if (z) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(path, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f13961;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f13961;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        Paint paint = this.f13963;
        if (i2 != paint.getAlpha()) {
            paint.setAlpha(i2);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f13963.setColorFilter(colorFilter);
        invalidateSelf();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9299(float f) {
        if (this.f13959 != f) {
            this.f13959 = f;
            invalidateSelf();
        }
    }
}
