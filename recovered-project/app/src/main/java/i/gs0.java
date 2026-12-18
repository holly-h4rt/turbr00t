package i;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.PathInterpolator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gs0 extends mz1 {

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final float[] f6293 = new float[100];

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final GradientDrawable f6294;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int[] f6295;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final float f6296;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean f6297;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f6298;

    static {
        PathInterpolator pathInterpolator = new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f);
        for (int i2 = 99; i2 >= 0; i2--) {
            f6293[i2] = pathInterpolator.getInterpolation((99 - i2) / 99.0f);
        }
    }

    public gs0(int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f6294 = gradientDrawable;
        this.f6295 = new int[100];
        this.f6298 = 0;
        this.f6296 = 1.2f;
        gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        this.f6297 = true;
        m5696(i2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5696(int i2) {
        if (this.f6298 != i2) {
            this.f6298 = i2;
            int[] iArr = this.f6295;
            for (int length = iArr.length - 1; length >= 0; length--) {
                iArr[length] = Color.argb((int) (f6293[length] * Color.alpha(i2)), Color.red(i2), Color.green(i2), Color.blue(i2));
            }
            GradientDrawable gradientDrawable = this.f6294;
            gradientDrawable.setColors(iArr);
            lz1 lz1Var = this.f9942;
            lz1Var.f9204 = gradientDrawable;
            fd1 fd1Var = lz1Var.f9206;
            if (fd1Var != null) {
                ((View) fd1Var.f5531).setBackground(gradientDrawable);
            }
        }
    }
}
