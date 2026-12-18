package i;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dt2 implements TypeEvaluator {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float[] f4608 = new float[9];

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float[] f4607 = new float[9];

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Matrix f4609 = new Matrix();

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        float[] fArr = this.f4608;
        ((Matrix) obj).getValues(fArr);
        float[] fArr2 = this.f4607;
        ((Matrix) obj2).getValues(fArr2);
        for (int i2 = 0; i2 < 9; i2++) {
            float f2 = fArr2[i2];
            float f3 = fArr[i2];
            fArr2[i2] = f30.m5282(f2, f3, f, f3);
        }
        Matrix matrix = this.f4609;
        matrix.setValues(fArr2);
        return matrix;
    }
}
