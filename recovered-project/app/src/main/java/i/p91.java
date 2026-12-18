package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p91 extends qk0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public double[][] f11581;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public double[] f11582;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public double[] f11583;

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0015, code lost:
    
        if (r10 >= r4) goto L6;
     */
    @Override // i.qk0
    /* renamed from: ۦۗۛ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3801(double d, double[] dArr) {
        double[] dArr2 = this.f11583;
        int length = dArr2.length;
        double[][] dArr3 = this.f11581;
        int length2 = dArr3[0].length;
        double d2 = dArr2[0];
        if (d > d2) {
            d2 = dArr2[length - 1];
        }
        d = d2;
        int i2 = 0;
        while (i2 < length - 1) {
            int i3 = i2 + 1;
            double d3 = dArr2[i3];
            if (d <= d3) {
                double d4 = d3 - dArr2[i2];
                for (int i4 = 0; i4 < length2; i4++) {
                    dArr[i4] = (dArr3[i3][i4] - dArr3[i2][i4]) / d4;
                }
                return;
            }
            i2 = i3;
        }
    }

    @Override // i.qk0
    /* renamed from: ۦۗۜ */
    public final double[] mo3802() {
        return this.f11583;
    }

    @Override // i.qk0
    /* renamed from: ۦۗۥ */
    public final void mo3803(double d, float[] fArr) {
        double[] dArr = this.f11582;
        double[] dArr2 = this.f11583;
        int length = dArr2.length;
        double[][] dArr3 = this.f11581;
        int i2 = 0;
        int length2 = dArr3[0].length;
        double d2 = dArr2[0];
        if (d <= d2) {
            mo3801(d2, dArr);
            for (int i3 = 0; i3 < length2; i3++) {
                fArr[i3] = (float) (((d - dArr2[0]) * dArr[i3]) + dArr3[0][i3]);
            }
            return;
        }
        int i4 = length - 1;
        double d3 = dArr2[i4];
        if (d >= d3) {
            mo3801(d3, dArr);
            while (i2 < length2) {
                fArr[i2] = (float) (((d - dArr2[i4]) * dArr[i2]) + dArr3[i4][i2]);
                i2++;
            }
            return;
        }
        int i5 = 0;
        while (i5 < i4) {
            if (d == dArr2[i5]) {
                for (int i6 = 0; i6 < length2; i6++) {
                    fArr[i6] = (float) dArr3[i5][i6];
                }
            }
            int i7 = i5 + 1;
            double d4 = dArr2[i7];
            if (d < d4) {
                double d5 = dArr2[i5];
                double d6 = (d - d5) / (d4 - d5);
                while (i2 < length2) {
                    fArr[i2] = (float) ((dArr3[i7][i2] * d6) + ((1.0d - d6) * dArr3[i5][i2]));
                    i2++;
                }
                return;
            }
            i5 = i7;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r9 >= r3) goto L6;
     */
    @Override // i.qk0
    /* renamed from: ۦۗۦ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final double mo3804(double d) {
        double[] dArr = this.f11583;
        int length = dArr.length;
        double d2 = dArr[0];
        if (d >= d2) {
            d2 = dArr[length - 1];
        }
        d = d2;
        int i2 = 0;
        while (i2 < length - 1) {
            int i3 = i2 + 1;
            double d3 = dArr[i3];
            if (d <= d3) {
                double d4 = d3 - dArr[i2];
                double[][] dArr2 = this.f11581;
                return (dArr2[i3][0] - dArr2[i2][0]) / d4;
            }
            i2 = i3;
        }
        return 0.0d;
    }

    @Override // i.qk0
    /* renamed from: ۦۗۧ */
    public final double mo3805(double d) {
        double d2;
        double[][] dArr = this.f11581;
        double[] dArr2 = this.f11583;
        int length = dArr2.length;
        double d3 = dArr2[0];
        if (d <= d3) {
            d2 = dArr[0][0];
        } else {
            int i2 = length - 1;
            d3 = dArr2[i2];
            if (d < d3) {
                int i3 = 0;
                while (i3 < i2) {
                    double d4 = dArr2[i3];
                    if (d == d4) {
                        return dArr[i3][0];
                    }
                    int i4 = i3 + 1;
                    double d5 = dArr2[i4];
                    if (d < d5) {
                        double d6 = (d - d4) / (d5 - d4);
                        return (dArr[i4][0] * d6) + ((1.0d - d6) * dArr[i3][0]);
                    }
                    i3 = i4;
                }
                return 0.0d;
            }
            d2 = dArr[i2][0];
        }
        return (mo3804(d3) * (d - d3)) + d2;
    }

    @Override // i.qk0
    /* renamed from: ۦۗۨ */
    public final void mo3806(double d, double[] dArr) {
        double[] dArr2 = this.f11582;
        double[] dArr3 = this.f11583;
        int length = dArr3.length;
        double[][] dArr4 = this.f11581;
        int i2 = 0;
        int length2 = dArr4[0].length;
        double d2 = dArr3[0];
        if (d <= d2) {
            mo3801(d2, dArr2);
            for (int i3 = 0; i3 < length2; i3++) {
                dArr[i3] = ((d - dArr3[0]) * dArr2[i3]) + dArr4[0][i3];
            }
            return;
        }
        int i4 = length - 1;
        double d3 = dArr3[i4];
        if (d >= d3) {
            mo3801(d3, dArr2);
            while (i2 < length2) {
                dArr[i2] = ((d - dArr3[i4]) * dArr2[i2]) + dArr4[i4][i2];
                i2++;
            }
            return;
        }
        int i5 = 0;
        while (i5 < i4) {
            if (d == dArr3[i5]) {
                for (int i6 = 0; i6 < length2; i6++) {
                    dArr[i6] = dArr4[i5][i6];
                }
            }
            int i7 = i5 + 1;
            double d4 = dArr3[i7];
            if (d < d4) {
                double d5 = dArr3[i5];
                double d6 = (d - d5) / (d4 - d5);
                while (i2 < length2) {
                    dArr[i2] = (dArr4[i7][i2] * d6) + ((1.0d - d6) * dArr4[i5][i2]);
                    i2++;
                }
                return;
            }
            i5 = i7;
        }
    }
}
