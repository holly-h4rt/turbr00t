package i;

import android.view.View;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class o83 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public String f10609;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f10610;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public qk0 f10612;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int[] f10611 = new int[10];

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public float[] f10613 = new float[10];

    public final String toString() {
        String str = this.f10609;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i2 = 0; i2 < this.f10610; i2++) {
            StringBuilder m5294 = f30.m5294(str, "[");
            m5294.append(this.f10611[i2]);
            m5294.append(" , ");
            m5294.append(decimalFormat.format(this.f10613[i2]));
            m5294.append("] ");
            str = m5294.toString();
        }
        return str;
    }

    /* renamed from: ۦۖۢ */
    public void mo6721(int i2) {
        int i3;
        int i4 = this.f10610;
        if (i4 != 0) {
            int[] iArr = this.f10611;
            float[] fArr = this.f10613;
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i4 - 1;
            iArr2[1] = 0;
            int i5 = 2;
            while (i5 > 0) {
                int i6 = i5 - 1;
                int i7 = iArr2[i6];
                int i8 = i5 - 2;
                int i9 = iArr2[i8];
                if (i7 < i9) {
                    int i10 = iArr[i9];
                    int i11 = i7;
                    int i12 = i11;
                    while (i11 < i9) {
                        int i13 = iArr[i11];
                        if (i13 <= i10) {
                            int i14 = iArr[i12];
                            iArr[i12] = i13;
                            iArr[i11] = i14;
                            float f = fArr[i12];
                            fArr[i12] = fArr[i11];
                            fArr[i11] = f;
                            i12++;
                        }
                        i11++;
                    }
                    int i15 = iArr[i12];
                    iArr[i12] = iArr[i9];
                    iArr[i9] = i15;
                    float f2 = fArr[i12];
                    fArr[i12] = fArr[i9];
                    fArr[i9] = f2;
                    iArr2[i8] = i12 - 1;
                    iArr2[i6] = i7;
                    int i16 = i5 + 1;
                    iArr2[i5] = i9;
                    i5 += 2;
                    iArr2[i16] = i12 + 1;
                } else {
                    i5 = i8;
                }
            }
            int i17 = 1;
            for (int i18 = 1; i18 < this.f10610; i18++) {
                int[] iArr3 = this.f10611;
                if (iArr3[i18 - 1] != iArr3[i18]) {
                    i17++;
                }
            }
            double[] dArr = new double[i17];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i17, 1);
            int i19 = 0;
            for (0; i3 < this.f10610; i3 + 1) {
                if (i3 > 0) {
                    int[] iArr4 = this.f10611;
                    i3 = iArr4[i3] == iArr4[i3 - 1] ? i3 + 1 : 0;
                }
                dArr[i19] = this.f10611[i3] * 0.01d;
                dArr2[i19][0] = this.f10613[i3];
                i19++;
            }
            this.f10612 = qk0.m8553(i2, dArr, dArr2);
        }
    }

    /* renamed from: ۦۖۨ */
    public void mo6722(float f, int i2) {
        int[] iArr = this.f10611;
        int length = iArr.length;
        if (length < this.f10610 + 1) {
            this.f10611 = Arrays.copyOf(iArr, length << 1);
            float[] fArr = this.f10613;
            this.f10613 = Arrays.copyOf(fArr, fArr.length << 1);
        }
        int[] iArr2 = this.f10611;
        int i3 = this.f10610;
        iArr2[i3] = i2;
        this.f10613[i3] = f;
        this.f10610 = i3 + 1;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float m7635(float f) {
        return (float) this.f10612.mo3805(f);
    }

    /* renamed from: ۦۖ۬ */
    public abstract void mo6485(float f, View view);
}
