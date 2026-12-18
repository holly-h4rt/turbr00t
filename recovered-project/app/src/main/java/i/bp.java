package i;

import android.graphics.Matrix;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bp {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float f3343;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float f3344;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final View f3345;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Matrix f3346 = new Matrix();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float[] f3347;

    public bp(View view, float[] fArr) {
        this.f3345 = view;
        float[] fArr2 = (float[]) fArr.clone();
        this.f3347 = fArr2;
        this.f3344 = fArr2[2];
        this.f3343 = fArr2[5];
        m3811();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3811() {
        float f = this.f3344;
        float[] fArr = this.f3347;
        fArr[2] = f;
        fArr[5] = this.f3343;
        Matrix matrix = this.f3346;
        matrix.setValues(fArr);
        z83.f17189.mo5104(this.f3345, matrix);
    }
}
