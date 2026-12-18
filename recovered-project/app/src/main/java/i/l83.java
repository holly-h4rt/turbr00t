package i;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l83 extends o83 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public SparseArray f8869;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float[] f8870;

    @Override // i.o83
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo6721(int i2) {
        SparseArray sparseArray = this.f8869;
        int size = sparseArray.size();
        int m5211 = ((ev) sparseArray.valueAt(0)).m5211();
        double[] dArr = new double[size];
        this.f8870 = new float[m5211];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, m5211);
        for (int i3 = 0; i3 < size; i3++) {
            int keyAt = sparseArray.keyAt(i3);
            ev evVar = (ev) sparseArray.valueAt(i3);
            dArr[i3] = keyAt * 0.01d;
            evVar.m5209(this.f8870);
            int i4 = 0;
            while (true) {
                if (i4 < this.f8870.length) {
                    dArr2[i3][i4] = r7[i4];
                    i4++;
                }
            }
        }
        this.f10612 = qk0.m8553(i2, dArr, dArr2);
    }

    @Override // i.o83
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo6722(float f, int i2) {
        throw new RuntimeException("call of custom attribute setPoint");
    }

    @Override // i.o83
    /* renamed from: ۦۖ۬ */
    public final void mo6485(float f, View view) {
        this.f10612.mo3803(f, this.f8870);
        y21.m10015((ev) this.f8869.valueAt(0), view, this.f8870);
    }
}
