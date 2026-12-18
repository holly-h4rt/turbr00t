package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wy extends qk0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public double[] f15939;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public double f15940;

    @Override // i.qk0
    /* renamed from: ۦۗۛ */
    public final void mo3801(double d, double[] dArr) {
        for (int i2 = 0; i2 < this.f15939.length; i2++) {
            dArr[i2] = 0.0d;
        }
    }

    @Override // i.qk0
    /* renamed from: ۦۗۜ */
    public final double[] mo3802() {
        return new double[]{this.f15940};
    }

    @Override // i.qk0
    /* renamed from: ۦۗۥ */
    public final void mo3803(double d, float[] fArr) {
        int i2 = 0;
        while (true) {
            double[] dArr = this.f15939;
            if (i2 >= dArr.length) {
                return;
            }
            fArr[i2] = (float) dArr[i2];
            i2++;
        }
    }

    @Override // i.qk0
    /* renamed from: ۦۗۦ */
    public final double mo3804(double d) {
        return 0.0d;
    }

    @Override // i.qk0
    /* renamed from: ۦۗۧ */
    public final double mo3805(double d) {
        return this.f15939[0];
    }

    @Override // i.qk0
    /* renamed from: ۦۗۨ */
    public final void mo3806(double d, double[] dArr) {
        double[] dArr2 = this.f15939;
        System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
    }
}
