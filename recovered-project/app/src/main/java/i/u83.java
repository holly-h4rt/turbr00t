package i;

import android.view.View;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class u83 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f14490;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public String f14491;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public long f14493;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public qk0 f14498;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f14497 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int[] f14499 = new int[10];

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float[][] f14492 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float[] f14495 = new float[3];

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f14496 = false;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public float f14494 = Float.NaN;

    public final String toString() {
        String str = this.f14491;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i2 = 0; i2 < this.f14490; i2++) {
            StringBuilder m5294 = f30.m5294(str, "[");
            m5294.append(this.f14499[i2]);
            m5294.append(" , ");
            m5294.append(decimalFormat.format(this.f14492[i2]));
            m5294.append("] ");
            str = m5294.toString();
        }
        return str;
    }

    /* renamed from: ۦۖ۠ */
    public void mo8769(int i2) {
        int i3;
        float[][] fArr = this.f14492;
        int[] iArr = this.f14499;
        int i4 = this.f14490;
        if (i4 == 0) {
            System.err.println("Error no points added to " + this.f14491);
            return;
        }
        int i5 = 1;
        int length = iArr.length;
        int[] iArr2 = new int[length + 10];
        iArr2[0] = i4 - 1;
        iArr2[1] = 0;
        int i6 = 2;
        while (i6 > 0) {
            int i7 = i6 - 1;
            int i8 = iArr2[i7];
            int i9 = i6 - 2;
            int i10 = iArr2[i9];
            if (i8 < i10) {
                int i11 = iArr[i10];
                int i12 = i8;
                int i13 = i12;
                while (true) {
                    i3 = i5;
                    if (i12 >= i10) {
                        break;
                    }
                    int i14 = iArr[i12];
                    if (i14 <= i11) {
                        int i15 = iArr[i13];
                        iArr[i13] = i14;
                        iArr[i12] = i15;
                        float[] fArr2 = fArr[i13];
                        fArr[i13] = fArr[i12];
                        fArr[i12] = fArr2;
                        i13++;
                    }
                    i12++;
                    i5 = i3;
                }
                int i16 = iArr[i13];
                iArr[i13] = iArr[i10];
                iArr[i10] = i16;
                float[] fArr3 = fArr[i13];
                fArr[i13] = fArr[i10];
                fArr[i10] = fArr3;
                iArr2[i9] = i13 - 1;
                iArr2[i7] = i8;
                int i17 = i6 + 1;
                iArr2[i6] = i10;
                i6 += 2;
                iArr2[i17] = i13 + 1;
            } else {
                i3 = i5;
                i6 = i9;
            }
            i5 = i3;
        }
        int i18 = i5;
        int i19 = 0;
        while (i5 < length) {
            if (iArr[i5] != iArr[i5 - 1]) {
                i19++;
            }
            i5++;
        }
        if (i19 == 0) {
            i19 = i18;
        }
        double[] dArr = new double[i19];
        int[] iArr3 = new int[2];
        iArr3[i18] = 3;
        iArr3[0] = i19;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iArr3);
        int i20 = 0;
        for (int i21 = 0; i21 < this.f14490; i21++) {
            if (i21 <= 0 || iArr[i21] != iArr[i21 - 1]) {
                dArr[i20] = iArr[i21] * 0.01d;
                double[] dArr3 = dArr2[i20];
                float[] fArr4 = fArr[i21];
                dArr3[0] = fArr4[0];
                dArr3[i18] = fArr4[i18];
                dArr3[2] = fArr4[2];
                i20++;
            }
        }
        this.f14498 = qk0.m8553(i2, dArr, dArr2);
    }

    /* renamed from: ۦۖۢ */
    public abstract boolean mo8373(float f, long j, View view, zf zfVar);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float m9452(float f, long j, View view, zf zfVar) {
        HashMap hashMap;
        float f2;
        this.f14498.mo3803(f, this.f14495);
        float[] fArr = this.f14495;
        boolean z = true;
        float f3 = fArr[1];
        if (f3 == 0.0f) {
            this.f14496 = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f14494)) {
            float m10361 = zfVar.m10361(view, this.f14491);
            this.f14494 = m10361;
            if (Float.isNaN(m10361)) {
                this.f14494 = 0.0f;
            }
        }
        float f4 = (float) (((((j - this.f14493) * 1.0E-9d) * f3) + this.f14494) % 1.0d);
        this.f14494 = f4;
        String str = this.f14491;
        HashMap hashMap2 = zfVar.f17300;
        if (hashMap2.containsKey(view)) {
            hashMap = (HashMap) hashMap2.get(view);
            if (hashMap == null) {
                hashMap = new HashMap();
            }
            if (hashMap.containsKey(str)) {
                float[] fArr2 = (float[]) hashMap.get(str);
                if (fArr2 == null) {
                    fArr2 = new float[0];
                }
                if (fArr2.length <= 0) {
                    fArr2 = Arrays.copyOf(fArr2, 1);
                }
                fArr2[0] = f4;
                hashMap.put(str, fArr2);
                this.f14493 = j;
                f2 = this.f14495[0];
                float m9453 = (m9453(this.f14494) * f2) + this.f14495[2];
                if (f2 == 0.0f && f3 == 0.0f) {
                    z = false;
                }
                this.f14496 = z;
                return m9453;
            }
            hashMap.put(str, new float[]{f4});
        } else {
            hashMap = new HashMap();
            hashMap.put(str, new float[]{f4});
        }
        hashMap2.put(view, hashMap);
        this.f14493 = j;
        f2 = this.f14495[0];
        float m94532 = (m9453(this.f14494) * f2) + this.f14495[2];
        if (f2 == 0.0f) {
            z = false;
        }
        this.f14496 = z;
        return m94532;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0009. Please report as an issue. */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float m9453(float f) {
        float abs;
        double cos;
        switch (this.f14497) {
            case 1:
                return Math.signum(f * 6.2831855f);
            case 2:
                abs = Math.abs(f);
                return 1.0f - abs;
            case 3:
                return (((f * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                return 1.0f - (((f * 2.0f) + 1.0f) % 2.0f);
            case 5:
                cos = Math.cos(f * 6.2831855f);
                return (float) cos;
            case 6:
                float abs2 = 1.0f - Math.abs(((f * 4.0f) % 4.0f) - 2.0f);
                abs = abs2 * abs2;
                return 1.0f - abs;
            default:
                cos = Math.sin(f * 6.2831855f);
                return (float) cos;
        }
    }

    /* renamed from: ۦۖ۬ */
    public void mo8770(float f, float f2, float f3, int i2, int i3) {
        int[] iArr = this.f14499;
        int i4 = this.f14490;
        iArr[i4] = i2;
        float[] fArr = this.f14492[i4];
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        this.f14497 = Math.max(this.f14497, i3);
        this.f14490++;
    }
}
