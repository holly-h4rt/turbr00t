package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w8 extends qk0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final v8[] f15598;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final double[] f15599;

    /* JADX WARN: Code restructure failed: missing block: B:82:0x002f, code lost:
    
        if (r5 == r3) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [i.w8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v15, types: [int] */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v0, types: [i.v8[]] */
    /* JADX WARN: Type inference failed for: r8v2, types: [i.v8, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w8(int[] iArr, double[] dArr, double[][] dArr2) {
        boolean z;
        ?? r15;
        double[] dArr3;
        boolean z2;
        double[] dArr4 = dArr;
        ?? obj = new Object();
        obj.f15599 = dArr4;
        int i2 = 1;
        obj.f15598 = new v8[dArr4.length - 1];
        char c = 0;
        int i3 = 0;
        int i4 = 1;
        int i5 = 1;
        w8 w8Var = obj;
        while (true) {
            ?? r7 = w8Var.f15598;
            if (i3 >= r7.length) {
                return;
            }
            int i6 = iArr[i3];
            if (i6 != 0) {
                if (i6 != i2) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                i5 = 4;
                            } else if (i6 == 5) {
                                i5 = 5;
                            }
                        }
                    }
                    i4 = 2;
                    i5 = i4;
                }
                i4 = i2;
                i5 = i4;
            } else {
                i5 = 3;
            }
            double d = dArr4[i3];
            int i7 = i3 + 1;
            double d2 = dArr4[i7];
            double[] dArr5 = dArr2[i3];
            double d3 = dArr5[c];
            int i8 = i2;
            int i9 = i3;
            double d4 = dArr5[i8];
            double[] dArr6 = dArr2[i7];
            ?? r22 = c;
            double d5 = dArr6[r22 == true ? 1 : 0];
            double d6 = dArr6[i8];
            ?? obj2 = new Object();
            obj2.f15039 = r22;
            int i10 = i4;
            double d7 = d5 - d3;
            double d8 = d6 - d4;
            ?? r152 = i8;
            if (i5 == r152) {
                obj2.f15038 = r152;
                z = r152;
            } else if (i5 != 4) {
                if (i5 == 5) {
                    z2 = (d8 > 0.0d ? 1 : (d8 == 0.0d ? 0 : -1)) >>> 31;
                    obj2.f15038 = z2;
                    z = true;
                }
                z2 = false;
                obj2.f15038 = z2;
                z = true;
            } else {
                if (d8 > 0.0d) {
                    z2 = true;
                    obj2.f15038 = z2;
                    z = true;
                }
                z2 = false;
                obj2.f15038 = z2;
                z = true;
            }
            obj2.f15055 = d;
            obj2.f15048 = d2;
            double d9 = d2 - d;
            double d10 = 1.0d / d9;
            obj2.f15049 = d10;
            if (3 == i5) {
                obj2.f15039 = z;
                r15 = z;
            } else if (Math.abs(d7) < 0.001d || Math.abs(d8) < 0.001d) {
                r15 = 1;
            } else {
                double[] dArr7 = new double[101];
                obj2.f15054 = dArr7;
                boolean z3 = obj2.f15038;
                obj2.f15050 = (z3 ? -1 : 1) * d7;
                obj2.f15042 = (z3 ? 1 : -1) * d8;
                obj2.f15043 = z3 ? d5 : d3;
                obj2.f15040 = z3 ? d4 : d6;
                double d11 = d4 - d6;
                double d12 = 0.0d;
                double d13 = 0.0d;
                double d14 = 0.0d;
                int i11 = 0;
                while (true) {
                    dArr3 = v8.f15037;
                    if (i11 >= 91) {
                        break;
                    }
                    double radians = Math.toRadians((i11 * 90.0d) / 90.0d);
                    double sin = Math.sin(radians) * d7;
                    double cos = Math.cos(radians) * d11;
                    if (i11 > 0) {
                        d12 += Math.hypot(sin - d13, cos - d14);
                        dArr3[i11] = d12;
                    }
                    i11++;
                    d14 = cos;
                    d13 = sin;
                }
                obj2.f15053 = d12;
                for (int i12 = 0; i12 < 91; i12++) {
                    dArr3[i12] = dArr3[i12] / d12;
                }
                for (int i13 = 0; i13 < 101; i13++) {
                    double d15 = i13 / 100.0d;
                    int binarySearch = Arrays.binarySearch(dArr3, d15);
                    if (binarySearch >= 0) {
                        dArr7[i13] = binarySearch / 90.0d;
                    } else if (binarySearch == -1) {
                        dArr7[i13] = 0.0d;
                    } else {
                        int i14 = -binarySearch;
                        int i15 = i14 - 2;
                        double d16 = dArr3[i15];
                        dArr7[i13] = (((d15 - d16) / (dArr3[i14 - 1] - d16)) + i15) / 90.0d;
                    }
                }
                obj2.f15041 = obj2.f15053 * obj2.f15049;
                r15 = 1;
                r7[i9] = obj2;
                w8Var = this;
                dArr4 = dArr;
                i2 = r15;
                i3 = i7;
                i4 = i10;
                c = 0;
            }
            obj2.f15039 = r15;
            obj2.f15046 = d3;
            obj2.f15047 = d5;
            obj2.f15051 = d4;
            obj2.f15052 = d6;
            double hypot = Math.hypot(d8, d7);
            obj2.f15053 = hypot;
            obj2.f15041 = hypot * d10;
            obj2.f15043 = d7 / d9;
            obj2.f15040 = d8 / d9;
            r7[i9] = obj2;
            w8Var = this;
            dArr4 = dArr;
            i2 = r15;
            i3 = i7;
            i4 = i10;
            c = 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0014, code lost:
    
        if (r8 > r1) goto L6;
     */
    @Override // i.qk0
    /* renamed from: ۦۗۛ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3801(double d, double[] dArr) {
        v8[] v8VarArr = this.f15598;
        double d2 = v8VarArr[0].f15055;
        if (d >= d2) {
            d2 = v8VarArr[v8VarArr.length - 1].f15048;
        }
        d = d2;
        for (int i2 = 0; i2 < v8VarArr.length; i2++) {
            v8 v8Var = v8VarArr[i2];
            if (d <= v8Var.f15048) {
                if (v8Var.f15039) {
                    dArr[0] = v8Var.f15043;
                    dArr[1] = v8Var.f15040;
                    return;
                } else {
                    v8Var.m9620(d);
                    dArr[0] = v8VarArr[i2].m9622();
                    dArr[1] = v8VarArr[i2].m9621();
                    return;
                }
            }
        }
    }

    @Override // i.qk0
    /* renamed from: ۦۗۜ */
    public final double[] mo3802() {
        return this.f15599;
    }

    @Override // i.qk0
    /* renamed from: ۦۗۥ */
    public final void mo3803(double d, float[] fArr) {
        v8[] v8VarArr = this.f15598;
        v8 v8Var = v8VarArr[0];
        double d2 = v8Var.f15055;
        if (d < d2) {
            double d3 = d - d2;
            if (v8Var.f15039) {
                double m9623 = v8Var.m9623(d2);
                v8 v8Var2 = v8VarArr[0];
                fArr[0] = (float) ((v8Var2.f15043 * d3) + m9623);
                fArr[1] = (float) ((d3 * v8VarArr[0].f15040) + v8Var2.m9619(d2));
                return;
            }
            v8Var.m9620(d2);
            fArr[0] = (float) ((v8VarArr[0].m9622() * d3) + v8VarArr[0].m9617());
            fArr[1] = (float) ((v8VarArr[0].m9621() * d3) + v8VarArr[0].m9618());
            return;
        }
        int length = v8VarArr.length;
        int i2 = length - 1;
        v8 v8Var3 = v8VarArr[i2];
        double d4 = v8Var3.f15048;
        if (d > d4) {
            double d5 = d - d4;
            if (!v8Var3.f15039) {
                v8Var3.m9620(d);
                fArr[0] = (float) v8VarArr[i2].m9617();
                fArr[1] = (float) v8VarArr[i2].m9618();
                return;
            } else {
                double m96232 = v8Var3.m9623(d4);
                v8 v8Var4 = v8VarArr[i2];
                fArr[0] = (float) ((v8Var4.f15043 * d5) + m96232);
                fArr[1] = (float) ((d5 * v8VarArr[i2].f15040) + v8Var4.m9619(d4));
                return;
            }
        }
        for (int i3 = 0; i3 < length; i3++) {
            v8 v8Var5 = v8VarArr[i3];
            if (d <= v8Var5.f15048) {
                if (v8Var5.f15039) {
                    fArr[0] = (float) v8Var5.m9623(d);
                    fArr[1] = (float) v8VarArr[i3].m9619(d);
                    return;
                } else {
                    v8Var5.m9620(d);
                    fArr[0] = (float) v8VarArr[i3].m9617();
                    fArr[1] = (float) v8VarArr[i3].m9618();
                    return;
                }
            }
        }
    }

    @Override // i.qk0
    /* renamed from: ۦۗۦ */
    public final double mo3804(double d) {
        v8[] v8VarArr = this.f15598;
        double d2 = v8VarArr[0].f15055;
        if (d < d2) {
            d = d2;
        }
        int length = v8VarArr.length;
        double d3 = v8VarArr[length - 1].f15048;
        if (d > d3) {
            d = d3;
        }
        for (int i2 = 0; i2 < length; i2++) {
            v8 v8Var = v8VarArr[i2];
            if (d <= v8Var.f15048) {
                if (v8Var.f15039) {
                    return v8Var.f15043;
                }
                v8Var.m9620(d);
                return v8VarArr[i2].m9622();
            }
        }
        return Double.NaN;
    }

    @Override // i.qk0
    /* renamed from: ۦۗۧ */
    public final double mo3805(double d) {
        v8[] v8VarArr = this.f15598;
        v8 v8Var = v8VarArr[0];
        double d2 = v8Var.f15055;
        if (d < d2) {
            double d3 = d - d2;
            if (v8Var.f15039) {
                return (d3 * v8VarArr[0].f15043) + v8Var.m9623(d2);
            }
            v8Var.m9620(d2);
            return (v8VarArr[0].m9622() * d3) + v8VarArr[0].m9617();
        }
        int length = v8VarArr.length;
        int i2 = length - 1;
        v8 v8Var2 = v8VarArr[i2];
        double d4 = v8Var2.f15048;
        if (d > d4) {
            return ((d - d4) * v8VarArr[i2].f15043) + v8Var2.m9623(d4);
        }
        for (int i3 = 0; i3 < length; i3++) {
            v8 v8Var3 = v8VarArr[i3];
            if (d <= v8Var3.f15048) {
                if (v8Var3.f15039) {
                    return v8Var3.m9623(d);
                }
                v8Var3.m9620(d);
                return v8VarArr[i3].m9617();
            }
        }
        return Double.NaN;
    }

    @Override // i.qk0
    /* renamed from: ۦۗۨ */
    public final void mo3806(double d, double[] dArr) {
        v8[] v8VarArr = this.f15598;
        v8 v8Var = v8VarArr[0];
        double d2 = v8Var.f15055;
        if (d < d2) {
            double d3 = d - d2;
            if (v8Var.f15039) {
                double m9623 = v8Var.m9623(d2);
                v8 v8Var2 = v8VarArr[0];
                dArr[0] = (v8Var2.f15043 * d3) + m9623;
                dArr[1] = (d3 * v8VarArr[0].f15040) + v8Var2.m9619(d2);
                return;
            }
            v8Var.m9620(d2);
            dArr[0] = (v8VarArr[0].m9622() * d3) + v8VarArr[0].m9617();
            dArr[1] = (v8VarArr[0].m9621() * d3) + v8VarArr[0].m9618();
            return;
        }
        int length = v8VarArr.length;
        int i2 = length - 1;
        v8 v8Var3 = v8VarArr[i2];
        double d4 = v8Var3.f15048;
        if (d > d4) {
            double d5 = d - d4;
            if (v8Var3.f15039) {
                double m96232 = v8Var3.m9623(d4);
                v8 v8Var4 = v8VarArr[i2];
                dArr[0] = (v8Var4.f15043 * d5) + m96232;
                dArr[1] = (d5 * v8VarArr[i2].f15040) + v8Var4.m9619(d4);
                return;
            }
            v8Var3.m9620(d);
            dArr[0] = (v8VarArr[i2].m9622() * d5) + v8VarArr[i2].m9617();
            dArr[1] = (v8VarArr[i2].m9621() * d5) + v8VarArr[i2].m9618();
            return;
        }
        for (int i3 = 0; i3 < length; i3++) {
            v8 v8Var5 = v8VarArr[i3];
            if (d <= v8Var5.f15048) {
                if (v8Var5.f15039) {
                    dArr[0] = v8Var5.m9623(d);
                    dArr[1] = v8VarArr[i3].m9619(d);
                    return;
                } else {
                    v8Var5.m9620(d);
                    dArr[0] = v8VarArr[i3].m9617();
                    dArr[1] = v8VarArr[i3].m9618();
                    return;
                }
            }
        }
    }
}
