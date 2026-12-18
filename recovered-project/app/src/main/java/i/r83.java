package i;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r83 extends u83 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public SparseArray f12794;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float[] f12795;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public String f12796;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public SparseArray f12797;

    @Override // i.u83
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo8769(int i2) {
        SparseArray sparseArray = this.f12797;
        int size = sparseArray.size();
        int m5211 = ((ev) sparseArray.valueAt(0)).m5211();
        double[] dArr = new double[size];
        int i3 = m5211 + 2;
        this.f12795 = new float[i3];
        this.f14495 = new float[m5211];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i3);
        for (int i4 = 0; i4 < size; i4++) {
            int keyAt = sparseArray.keyAt(i4);
            ev evVar = (ev) sparseArray.valueAt(i4);
            float[] fArr = (float[]) this.f12794.valueAt(i4);
            dArr[i4] = keyAt * 0.01d;
            evVar.m5209(this.f12795);
            int i5 = 0;
            while (true) {
                if (i5 < this.f12795.length) {
                    dArr2[i4][i5] = r10[i5];
                    i5++;
                }
            }
            double[] dArr3 = dArr2[i4];
            dArr3[m5211] = fArr[0];
            dArr3[m5211 + 1] = fArr[1];
        }
        this.f14498 = qk0.m8553(i2, dArr, dArr2);
    }

    @Override // i.u83
    /* renamed from: ۦۖۢ */
    public final boolean mo8373(float f, long j, View view, zf zfVar) {
        this.f14498.mo3803(f, this.f12795);
        float[] fArr = this.f12795;
        int length = fArr.length;
        float f2 = fArr[length - 2];
        float f3 = fArr[length - 1];
        long j2 = j - this.f14493;
        if (Float.isNaN(this.f14494)) {
            float m10361 = zfVar.m10361(view, this.f12796);
            this.f14494 = m10361;
            if (Float.isNaN(m10361)) {
                this.f14494 = 0.0f;
            }
        }
        float f4 = (float) ((((j2 * 1.0E-9d) * f2) + this.f14494) % 1.0d);
        this.f14494 = f4;
        this.f14493 = j;
        float m9453 = m9453(f4);
        this.f14496 = false;
        int i2 = 0;
        while (true) {
            float[] fArr2 = this.f14495;
            if (i2 >= fArr2.length) {
                break;
            }
            boolean z = this.f14496;
            float f5 = this.f12795[i2];
            this.f14496 = z | (((double) f5) != 0.0d);
            fArr2[i2] = (f5 * m9453) + f3;
            i2++;
        }
        y21.m10015((ev) this.f12797.valueAt(0), view, this.f14495);
        if (f2 != 0.0f) {
            this.f14496 = true;
        }
        return this.f14496;
    }

    @Override // i.u83
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo8770(float f, float f2, float f3, int i2, int i3) {
        throw new RuntimeException("Wrong call for custom attribute");
    }
}
