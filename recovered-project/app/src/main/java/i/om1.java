package i;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class om1 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MotionLayout f10813;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f10814;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Paint f10816;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final Paint f10817;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Path f10818;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final Paint f10819;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final float[] f10820;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Paint f10821;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final Paint f10822;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int[] f10823;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public float[] f10824;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float[] f10825;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final Rect f10815 = new Rect();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f10812 = 1;

    public om1(MotionLayout motionLayout) {
        this.f10813 = motionLayout;
        Paint paint = new Paint();
        this.f10816 = paint;
        paint.setAntiAlias(true);
        paint.setColor(-21965);
        paint.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.f10817 = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(-2067046);
        paint2.setStrokeWidth(2.0f);
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f10821 = paint3;
        paint3.setAntiAlias(true);
        paint3.setColor(-13391360);
        paint3.setStrokeWidth(2.0f);
        paint3.setStyle(style);
        Paint paint4 = new Paint();
        this.f10822 = paint4;
        paint4.setAntiAlias(true);
        paint4.setColor(-13391360);
        paint4.setTextSize(motionLayout.getContext().getResources().getDisplayMetrics().density * 12.0f);
        this.f10820 = new float[8];
        Paint paint5 = new Paint();
        this.f10819 = paint5;
        paint5.setAntiAlias(true);
        paint3.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
        this.f10825 = new float[100];
        this.f10823 = new int[50];
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m7684(Canvas canvas, float f, float f2, int i2, int i3) {
        MotionLayout motionLayout = this.f10813;
        String valueOf = String.valueOf(((int) ((((f - (i2 / 2)) * 100.0f) / (motionLayout.getWidth() - i2)) + 0.5d)) / 100.0f);
        int length = valueOf.length();
        Paint paint = this.f10822;
        Rect rect = this.f10815;
        paint.getTextBounds(valueOf, 0, length, rect);
        canvas.drawText(valueOf, ((f / 2.0f) - (rect.width() / 2)) + 0.0f, f2 - 20.0f, paint);
        Paint paint2 = this.f10821;
        canvas.drawLine(f, f2, 0.0f, f2, paint2);
        String valueOf2 = String.valueOf(((int) ((((f2 - (i3 / 2)) * 100.0f) / (motionLayout.getHeight() - i3)) + 0.5d)) / 100.0f);
        paint.getTextBounds(valueOf2, 0, valueOf2.length(), rect);
        canvas.drawText(valueOf2, f + 5.0f, 0.0f - ((f2 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f, f2, f, 1.0f, paint2);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m7685(Canvas canvas, float f, float f2) {
        float[] fArr = this.f10824;
        float f3 = fArr[0];
        float f4 = fArr[1];
        int length = fArr.length;
        float f5 = fArr[length - 2];
        float f6 = fArr[length - 1];
        float hypot = (float) Math.hypot(f3 - f5, f4 - f6);
        float f7 = f5 - f3;
        float f8 = f6 - f4;
        float f9 = (((f2 - f4) * f8) + ((f - f3) * f7)) / (hypot * hypot);
        float f10 = (f7 * f9) + f3;
        float f11 = (f9 * f8) + f4;
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f10, f11);
        float hypot2 = (float) Math.hypot(f10 - f, f11 - f2);
        String valueOf = String.valueOf(((int) ((hypot2 * 100.0f) / hypot)) / 100.0f);
        int length2 = valueOf.length();
        Paint paint = this.f10822;
        paint.getTextBounds(valueOf, 0, length2, this.f10815);
        canvas.drawTextOnPath(valueOf, path, (hypot2 / 2.0f) - (r7.width() / 2), -20.0f, paint);
        canvas.drawLine(f, f2, f10, f11, this.f10821);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7686(Canvas canvas) {
        float[] fArr = this.f10824;
        float f = fArr[0];
        float f2 = fArr[1];
        int length = fArr.length;
        float f3 = fArr[length - 2];
        float f4 = fArr[length - 1];
        float min = Math.min(f, f3);
        float max = Math.max(f2, f4);
        float max2 = Math.max(f, f3);
        float max3 = Math.max(f2, f4);
        Paint paint = this.f10821;
        canvas.drawLine(min, max, max2, max3, paint);
        canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), paint);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7687(Canvas canvas, int i2, int i3, jm1 jm1Var) {
        Canvas canvas2;
        int i4;
        int i5;
        boolean z;
        float f;
        Paint paint = this.f10821;
        int[] iArr = this.f10823;
        boolean z2 = false;
        int i6 = 4;
        if (i2 == 4) {
            int i7 = 0;
            boolean z3 = false;
            boolean z4 = false;
            while (i7 < this.f10814) {
                int i8 = iArr[i7];
                boolean z5 = z3;
                if (i8 == 1) {
                    z5 = true;
                }
                if (i8 == 0) {
                    z4 = true;
                }
                i7++;
                z3 = z5;
                z4 = z4;
            }
            if (z3) {
                float[] fArr = this.f10824;
                float f2 = fArr[0];
                float f3 = fArr[1];
                int length = fArr.length;
                canvas.drawLine(f2, f3, fArr[length - 2], fArr[length - 1], paint);
            }
            if (z4) {
                m7686(canvas);
            }
        }
        if (i2 == 2) {
            float[] fArr2 = this.f10824;
            float f4 = fArr2[0];
            float f5 = fArr2[1];
            int length2 = fArr2.length;
            float f6 = fArr2[length2 - 2];
            float f7 = fArr2[length2 - 1];
            canvas2 = canvas;
            canvas2.drawLine(f4, f5, f6, f7, paint);
        } else {
            canvas2 = canvas;
        }
        if (i2 == 3) {
            m7686(canvas);
        }
        canvas2.drawLines(this.f10824, this.f10816);
        View view = jm1Var.f7902;
        if (view != null) {
            i4 = view.getWidth();
            i5 = jm1Var.f7902.getHeight();
        } else {
            i4 = 0;
            i5 = 0;
        }
        int i9 = 1;
        while (i9 < i3 - 1) {
            if (i2 == i6 && iArr[i9 - 1] == 0) {
                z = z2;
            } else {
                int i10 = i9 << 1;
                float[] fArr3 = this.f10825;
                float f8 = fArr3[i10];
                float f9 = fArr3[i10 + 1];
                this.f10818.reset();
                z = z2;
                this.f10818.moveTo(f8, f9 + 10.0f);
                this.f10818.lineTo(f8 + 10.0f, f9);
                this.f10818.lineTo(f8, f9 - 10.0f);
                this.f10818.lineTo(f8 - 10.0f, f9);
                this.f10818.close();
                int i11 = i9 - 1;
                Paint paint2 = this.f10819;
                if (i2 == i6) {
                    int i12 = iArr[i11];
                    if (i12 == 1) {
                        m7685(canvas2, f8 - 0.0f, f9 - 0.0f);
                    } else if (i12 == 0) {
                        m7688(canvas2, f8 - 0.0f, f9 - 0.0f);
                    } else if (i12 == 2) {
                        f = f9;
                        m7684(canvas2, f8 - 0.0f, f - 0.0f, i4, i5);
                        canvas2.drawPath(this.f10818, paint2);
                    }
                    f = f9;
                    canvas2.drawPath(this.f10818, paint2);
                } else {
                    f = f9;
                }
                if (i2 == 2) {
                    m7685(canvas2, f8 - 0.0f, f - 0.0f);
                }
                if (i2 == 3) {
                    m7688(canvas2, f8 - 0.0f, f - 0.0f);
                }
                if (i2 == 6) {
                    m7684(canvas2, f8 - 0.0f, f - 0.0f, i4, i5);
                }
                canvas2.drawPath(this.f10818, paint2);
            }
            i9++;
            z2 = z;
            i6 = 4;
        }
        boolean z6 = z2;
        float[] fArr4 = this.f10824;
        if (fArr4.length > 1) {
            float f10 = fArr4[z6 ? 1 : 0];
            float f11 = fArr4[1];
            Paint paint3 = this.f10817;
            canvas2.drawCircle(f10, f11, 8.0f, paint3);
            float[] fArr5 = this.f10824;
            int length3 = fArr5.length;
            canvas2.drawCircle(fArr5[length3 - 2], fArr5[length3 - 1], 8.0f, paint3);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7688(Canvas canvas, float f, float f2) {
        float[] fArr = this.f10824;
        float f3 = fArr[0];
        float f4 = fArr[1];
        int length = fArr.length;
        float f5 = fArr[length - 2];
        float f6 = fArr[length - 1];
        float min = Math.min(f3, f5);
        float max = Math.max(f4, f6);
        float min2 = f - Math.min(f3, f5);
        float max2 = Math.max(f4, f6) - f2;
        String valueOf = String.valueOf(((int) (((min2 * 100.0f) / Math.abs(f5 - f3)) + 0.5d)) / 100.0f);
        int length2 = valueOf.length();
        Paint paint = this.f10822;
        Rect rect = this.f10815;
        paint.getTextBounds(valueOf, 0, length2, rect);
        canvas.drawText(valueOf, ((min2 / 2.0f) - (rect.width() / 2)) + min, f2 - 20.0f, paint);
        float min3 = Math.min(f3, f5);
        Paint paint2 = this.f10821;
        canvas.drawLine(f, f2, min3, f2, paint2);
        String valueOf2 = String.valueOf(((int) (((max2 * 100.0f) / Math.abs(f6 - f4)) + 0.5d)) / 100.0f);
        paint.getTextBounds(valueOf2, 0, valueOf2.length(), rect);
        canvas.drawText(valueOf2, f + 5.0f, max - ((max2 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f, f2, f, Math.max(f4, f6), paint2);
    }
}
