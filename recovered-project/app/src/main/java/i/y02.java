package i;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y02 extends View {
    public int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Typeface f16470;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public String[] f16471;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public String[] f16472;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Paint f16473;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f16474;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Typeface f16475;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f16476;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public float f16477;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public float[] f16478;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public float[] f16479;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public float f16480;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public float f16481;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public float f16482;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public boolean f16483;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public float[] f16484;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public float[] f16485;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public float f16486;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public float f16487;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public float f16488;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public float f16489;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f16490;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public float f16491;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public float f16492;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f16493;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f16494;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public w02 f16495;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public yq1 f16496;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public yq1 f16497;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public float f16498;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public float f16499;

    public y02(Context context) {
        super(context);
        this.f16473 = new Paint();
        this.f16476 = false;
    }

    public yq1 getDisappearAnimator() {
        yq1 yq1Var;
        if (this.f16476 && this.f16474 && (yq1Var = this.f16496) != null) {
            return yq1Var;
        }
        return null;
    }

    public yq1 getReappearAnimator() {
        yq1 yq1Var;
        if (this.f16476 && this.f16474 && (yq1Var = this.f16497) != null) {
            return yq1Var;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        y02 y02Var;
        if (getWidth() == 0 || !this.f16476) {
            return;
        }
        if (!this.f16474) {
            this.O = getWidth() / 2;
            this.f16490 = getHeight() / 2;
            float min = Math.min(this.O, r0) * this.f16488;
            this.f16482 = min;
            if (!this.f16493) {
                this.f16490 = (int) (this.f16490 - ((this.f16486 * min) / 2.0f));
            }
            this.f16480 = this.f16492 * min;
            if (this.f16494) {
                this.f16481 = min * this.f16489;
            }
            jz1 m6383 = jz1.m6383("animationRadiusMultiplier", new l71(0.0f, 1.0f), new l71(0.2f, this.f16499), new l71(1.0f, this.f16498));
            jz1 m63832 = jz1.m6383("alpha", new l71(0.0f, 1.0f), new l71(1.0f, 0.0f));
            boolean z = b7.f3011;
            yq1 m10174 = yq1.m10174(z ? b7.m3677(this) : this, m6383, m63832);
            m10174.m10176(500L);
            this.f16496 = m10174;
            m10174.m6475(this.f16495);
            float f = this.f16498;
            yq1 m101742 = yq1.m10174(z ? b7.m3677(this) : this, jz1.m6383("animationRadiusMultiplier", new l71(0.0f, f), new l71(0.2f, f), new l71(0.84f, this.f16499), new l71(1.0f, 1.0f)), jz1.m6383("alpha", new l71(0.0f, 0.0f), new l71(0.2f, 0.0f), new l71(1.0f, 1.0f)));
            m101742.m10176(625L);
            this.f16497 = m101742;
            m101742.m6475(this.f16495);
            this.f16483 = true;
            this.f16474 = true;
        }
        if (this.f16483) {
            y02Var = this;
            y02Var.m9964(this.f16477 * this.f16482 * this.f16487, this.O, this.f16490, this.f16480, this.f16484, this.f16485);
            if (y02Var.f16494) {
                y02Var.m9964(y02Var.f16477 * y02Var.f16482 * y02Var.f16491, y02Var.O, y02Var.f16490, y02Var.f16481, y02Var.f16478, y02Var.f16479);
            }
            y02Var.f16483 = false;
        } else {
            y02Var = this;
        }
        y02Var.m9963(canvas, y02Var.f16480, y02Var.f16475, y02Var.f16471, y02Var.f16485, y02Var.f16484);
        if (y02Var.f16494) {
            y02Var.m9963(canvas, y02Var.f16481, y02Var.f16470, y02Var.f16472, y02Var.f16479, y02Var.f16478);
        }
    }

    public void setAnimationRadiusMultiplier(float f) {
        this.f16477 = f;
        this.f16483 = true;
    }

    public void setTheme(TypedArray typedArray) {
        this.f16473.setColor(typedArray.getColor(8, getResources().getColor(R.color.numbers_text_color)));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9963(Canvas canvas, float f, Typeface typeface, String[] strArr, float[] fArr, float[] fArr2) {
        Paint paint = this.f16473;
        paint.setTextSize(f);
        paint.setTypeface(typeface);
        canvas.drawText(strArr[0], fArr[3], fArr2[0], paint);
        canvas.drawText(strArr[1], fArr[4], fArr2[1], paint);
        canvas.drawText(strArr[2], fArr[5], fArr2[2], paint);
        canvas.drawText(strArr[3], fArr[6], fArr2[3], paint);
        canvas.drawText(strArr[4], fArr[5], fArr2[4], paint);
        canvas.drawText(strArr[5], fArr[4], fArr2[5], paint);
        canvas.drawText(strArr[6], fArr[3], fArr2[6], paint);
        canvas.drawText(strArr[7], fArr[2], fArr2[5], paint);
        canvas.drawText(strArr[8], fArr[1], fArr2[4], paint);
        canvas.drawText(strArr[9], fArr[0], fArr2[3], paint);
        canvas.drawText(strArr[10], fArr[1], fArr2[2], paint);
        canvas.drawText(strArr[11], fArr[2], fArr2[1], paint);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9964(float f, float f2, float f3, float f4, float[] fArr, float[] fArr2) {
        float f5 = (1.7320508f * f) / 2.0f;
        float f6 = f / 2.0f;
        Paint paint = this.f16473;
        paint.setTextSize(f4);
        float ascent = f3 - ((paint.ascent() + paint.descent()) / 2.0f);
        fArr[0] = ascent - f;
        fArr2[0] = f2 - f;
        fArr[1] = ascent - f5;
        fArr2[1] = f2 - f5;
        fArr[2] = ascent - f6;
        fArr2[2] = f2 - f6;
        fArr[3] = ascent;
        fArr2[3] = f2;
        fArr[4] = ascent + f6;
        fArr2[4] = f6 + f2;
        fArr[5] = ascent + f5;
        fArr2[5] = f5 + f2;
        fArr[6] = ascent + f;
        fArr2[6] = f2 + f;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9965(Resources resources, String[] strArr, String[] strArr2, boolean z, boolean z2) {
        if (this.f16476) {
            return;
        }
        int color = resources.getColor(R.color.numbers_text_color);
        Paint paint = this.f16473;
        paint.setColor(color);
        this.f16475 = Typeface.create(resources.getString(R.string.radial_numbers_typeface), 0);
        this.f16470 = Typeface.create(resources.getString(R.string.sans_serif), 0);
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        this.f16471 = strArr;
        this.f16472 = strArr2;
        this.f16493 = z;
        this.f16494 = strArr2 != null;
        if (z) {
            this.f16488 = Float.parseFloat(resources.getString(R.string.circle_radius_multiplier_24HourMode));
        } else {
            this.f16488 = Float.parseFloat(resources.getString(R.string.circle_radius_multiplier));
            this.f16486 = Float.parseFloat(resources.getString(R.string.ampm_circle_radius_multiplier));
        }
        this.f16484 = new float[7];
        this.f16485 = new float[7];
        if (this.f16494) {
            this.f16487 = Float.parseFloat(resources.getString(R.string.numbers_radius_multiplier_outer));
            this.f16492 = Float.parseFloat(resources.getString(R.string.text_size_multiplier_outer));
            this.f16491 = Float.parseFloat(resources.getString(R.string.numbers_radius_multiplier_inner));
            this.f16489 = Float.parseFloat(resources.getString(R.string.text_size_multiplier_inner));
            this.f16478 = new float[7];
            this.f16479 = new float[7];
        } else {
            this.f16487 = Float.parseFloat(resources.getString(R.string.numbers_radius_multiplier_normal));
            this.f16492 = Float.parseFloat(resources.getString(R.string.text_size_multiplier_normal));
        }
        this.f16477 = 1.0f;
        this.f16499 = ((z2 ? -1 : 1) * 0.05f) + 1.0f;
        this.f16498 = ((z2 ? 1 : -1) * 0.3f) + 1.0f;
        this.f16495 = new w02(1, this);
        this.f16483 = true;
        this.f16476 = true;
    }
}
