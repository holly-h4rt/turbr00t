package i;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fl0 implements TypeEvaluator {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Object f5662;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f5663;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        if (this.f5663 == 0) {
            float[] fArr = (float[]) obj;
            float[] fArr2 = (float[]) obj2;
            float[] fArr3 = (float[]) this.f5662;
            for (int i2 = 0; i2 < fArr3.length; i2++) {
                float f2 = fArr[i2];
                fArr3[i2] = f30.m5282(fArr2[i2], f2, f, f2);
            }
            return fArr3;
        }
        Rect rect = (Rect) obj;
        Rect rect2 = (Rect) obj2;
        int i3 = rect.left + ((int) ((rect2.left - r0) * f));
        int i4 = rect.top + ((int) ((rect2.top - r1) * f));
        int i5 = rect.right + ((int) ((rect2.right - r2) * f));
        int i6 = rect.bottom + ((int) ((rect2.bottom - r6) * f));
        Rect rect3 = (Rect) this.f5662;
        if (rect3 == null) {
            return new Rect(i3, i4, i5, i6);
        }
        rect3.set(i3, i4, i5, i6);
        return rect3;
    }
}
