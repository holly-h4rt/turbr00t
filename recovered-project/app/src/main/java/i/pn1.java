package i;

import android.graphics.Matrix;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pn1 extends py {
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m8232(fd1 fd1Var, int i2) {
        float[] fArr = this.f11894;
        float f = fArr[i2];
        int i3 = i2 + 1;
        float f2 = fArr[i3];
        float[] fArr2 = (float[]) fd1Var.f5530;
        fArr2[0] = f;
        fArr2[1] = f2;
        ((Matrix) fd1Var.f5531).mapPoints(fArr2);
        long m5679 = gl0.m5679(fArr2[0], fArr2[1]);
        fArr[i2] = Float.intBitsToFloat((int) (m5679 >> 32));
        fArr[i3] = Float.intBitsToFloat((int) (m5679 & 4294967295L));
    }
}
