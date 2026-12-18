package i;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pq extends Drawable implements Animatable {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final LinearInterpolator f11780 = new LinearInterpolator();

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final oi0 f11781 = new oi0();

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final int[] f11782 = {-16777216};

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f11783;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f11784;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final oq f11785;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f11786;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final ValueAnimator f11787;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Resources f11788;

    public pq(Context context) {
        context.getClass();
        this.f11788 = context.getResources();
        oq oqVar = new oq();
        this.f11785 = oqVar;
        oqVar.f10854 = f11782;
        oqVar.m7744(0);
        oqVar.f10857 = 2.5f;
        oqVar.f10858.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new mq(this, oqVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f11780);
        ofFloat.addListener(new nq(this, oqVar));
        this.f11787 = ofFloat;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m8233(float f, oq oqVar) {
        if (f <= 0.75f) {
            oqVar.f10862 = oqVar.f10854[oqVar.f10855];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = oqVar.f10854;
        int i2 = oqVar.f10855;
        int i3 = iArr[i2];
        int i4 = iArr[(i2 + 1) % iArr.length];
        oqVar.f10862 = ((((i3 >> 24) & 255) + ((int) ((((i4 >> 24) & 255) - r1) * f2))) << 24) | ((((i3 >> 16) & 255) + ((int) ((((i4 >> 16) & 255) - r3) * f2))) << 16) | ((((i3 >> 8) & 255) + ((int) ((((i4 >> 8) & 255) - r4) * f2))) << 8) | ((i3 & 255) + ((int) (f2 * ((i4 & 255) - r2))));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f11786, bounds.exactCenterX(), bounds.exactCenterY());
        oq oqVar = this.f11785;
        Paint paint = oqVar.f10858;
        RectF rectF = oqVar.f10859;
        float f = oqVar.f10842;
        float f2 = (oqVar.f10857 / 2.0f) + f;
        if (f <= 0.0f) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((oqVar.f10843 * oqVar.f10849) / 2.0f, oqVar.f10857 / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = oqVar.f10851;
        float f4 = oqVar.f10856;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((oqVar.f10852 + f4) * 360.0f) - f5;
        paint.setColor(oqVar.f10862);
        paint.setAlpha(oqVar.f10861);
        float f7 = oqVar.f10857 / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, oqVar.f10853);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        Paint paint2 = oqVar.f10860;
        if (oqVar.f10846) {
            Path path = oqVar.f10850;
            if (path == null) {
                Path path2 = new Path();
                oqVar.f10850 = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f9 = (oqVar.f10843 * oqVar.f10849) / 2.0f;
            oqVar.f10850.moveTo(0.0f, 0.0f);
            oqVar.f10850.lineTo(oqVar.f10843 * oqVar.f10849, 0.0f);
            Path path3 = oqVar.f10850;
            float f10 = oqVar.f10843;
            float f11 = oqVar.f10849;
            path3.lineTo((f10 * f11) / 2.0f, oqVar.f10844 * f11);
            oqVar.f10850.offset((rectF.centerX() + min) - f9, (oqVar.f10857 / 2.0f) + rectF.centerY());
            oqVar.f10850.close();
            paint2.setColor(oqVar.f10862);
            paint2.setAlpha(oqVar.f10861);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(oqVar.f10850, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f11785.f10861;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f11787.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f11785.f10861 = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f11785.f10858.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        long j;
        ValueAnimator valueAnimator = this.f11787;
        valueAnimator.cancel();
        oq oqVar = this.f11785;
        float f = oqVar.f10851;
        oqVar.f10847 = f;
        float f2 = oqVar.f10852;
        oqVar.f10848 = f2;
        oqVar.f10845 = oqVar.f10856;
        if (f2 != f) {
            this.f11784 = true;
            j = 666;
        } else {
            oqVar.m7744(0);
            oqVar.f10847 = 0.0f;
            oqVar.f10848 = 0.0f;
            oqVar.f10845 = 0.0f;
            oqVar.f10851 = 0.0f;
            oqVar.f10852 = 0.0f;
            oqVar.f10856 = 0.0f;
            j = 1332;
        }
        valueAnimator.setDuration(j);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f11787.cancel();
        this.f11786 = 0.0f;
        oq oqVar = this.f11785;
        if (oqVar.f10846) {
            oqVar.f10846 = false;
        }
        oqVar.m7744(0);
        oqVar.f10847 = 0.0f;
        oqVar.f10848 = 0.0f;
        oqVar.f10845 = 0.0f;
        oqVar.f10851 = 0.0f;
        oqVar.f10852 = 0.0f;
        oqVar.f10856 = 0.0f;
        invalidateSelf();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8234(float f, float f2, float f3, float f4) {
        float f5 = this.f11788.getDisplayMetrics().density;
        float f6 = f2 * f5;
        oq oqVar = this.f11785;
        oqVar.f10857 = f6;
        oqVar.f10858.setStrokeWidth(f6);
        oqVar.f10842 = f * f5;
        oqVar.m7744(0);
        oqVar.f10843 = (int) (f3 * f5);
        oqVar.f10844 = (int) (f4 * f5);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8235(float f, oq oqVar, boolean z) {
        float f2;
        if (this.f11784) {
            m8233(f, oqVar);
            float floor = (float) (Math.floor(oqVar.f10845 / 0.8f) + 1.0d);
            float f3 = oqVar.f10847;
            float f4 = oqVar.f10848;
            oqVar.f10851 = (((f4 - 0.01f) - f3) * f) + f3;
            oqVar.f10852 = f4;
            float f5 = oqVar.f10845;
            oqVar.f10856 = f30.m5282(floor, f5, f, f5);
            return;
        }
        if (f != 1.0f || z) {
            float f6 = oqVar.f10845;
            float f7 = oqVar.f10847;
            oi0 oi0Var = f11781;
            if (f < 0.5f) {
                f2 = (oi0Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + f7;
            } else {
                float f8 = f7 + 0.79f;
                f7 = f8 - (((1.0f - oi0Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = f8;
            }
            float f9 = (0.20999998f * f) + f6;
            float f10 = (f + this.f11783) * 216.0f;
            oqVar.f10851 = f7;
            oqVar.f10852 = f2;
            oqVar.f10856 = f9;
            this.f11786 = f10;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m8236(int i2) {
        float f;
        float f2;
        float f3;
        float f4;
        if (i2 == 0) {
            f = 11.0f;
            f2 = 3.0f;
            f3 = 12.0f;
            f4 = 6.0f;
        } else {
            f = 7.5f;
            f2 = 2.5f;
            f3 = 10.0f;
            f4 = 5.0f;
        }
        m8234(f, f2, f3, f4);
        invalidateSelf();
    }
}
