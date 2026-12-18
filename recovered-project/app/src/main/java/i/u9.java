package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u9 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ba f14507;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final t80 f14509;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f14508 = 0;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f14502 = 8;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int[] f14500 = new int[8];

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int[] f14501 = new int[8];

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float[] f14505 = new float[8];

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f14506 = -1;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f14503 = -1;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean f14504 = false;

    public u9(ba baVar, t80 t80Var) {
        this.f14507 = baVar;
        this.f14509 = t80Var;
    }

    public final String toString() {
        int i2 = this.f14506;
        String str = "";
        for (int i3 = 0; i2 != -1 && i3 < this.f14508; i3++) {
            StringBuilder m10436 = zw1.m10436(str.concat(" -> "));
            m10436.append(this.f14505[i2]);
            m10436.append(" : ");
            StringBuilder m104362 = zw1.m10436(m10436.toString());
            m104362.append(((eg2[]) this.f14509.f13864)[this.f14500[i2]]);
            str = m104362.toString();
            i2 = this.f14501[i2];
        }
        return str;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final eg2 m9454(int i2) {
        int i3 = this.f14506;
        for (int i4 = 0; i3 != -1 && i4 < this.f14508; i4++) {
            if (i4 == i2) {
                return ((eg2[]) this.f14509.f13864)[this.f14500[i3]];
            }
            i3 = this.f14501[i3];
        }
        return null;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final float m9455(int i2) {
        int i3 = this.f14506;
        for (int i4 = 0; i3 != -1 && i4 < this.f14508; i4++) {
            if (i4 == i2) {
                return this.f14505[i3];
            }
            i3 = this.f14501[i3];
        }
        return 0.0f;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m9456() {
        return this.f14508;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m9457(eg2 eg2Var, float f) {
        int[] iArr;
        int length;
        if (f == 0.0f) {
            m9458(eg2Var, true);
            return;
        }
        int i2 = this.f14506;
        ba baVar = this.f14507;
        if (i2 == -1) {
            this.f14506 = 0;
            this.f14505[0] = f;
            this.f14500[0] = eg2Var.f5034;
            this.f14501[0] = -1;
            eg2Var.f5037++;
            eg2Var.m5130(baVar);
            this.f14508++;
            if (this.f14504) {
                return;
            }
            int i3 = this.f14503 + 1;
            this.f14503 = i3;
            length = this.f14500.length;
            if (i3 < length) {
                return;
            }
        } else {
            int i4 = -1;
            for (int i5 = 0; i2 != -1 && i5 < this.f14508; i5++) {
                int i6 = this.f14500[i2];
                int i7 = eg2Var.f5034;
                if (i6 == i7) {
                    this.f14505[i2] = f;
                    return;
                }
                if (i6 < i7) {
                    i4 = i2;
                }
                i2 = this.f14501[i2];
            }
            int i8 = this.f14503;
            int i9 = i8 + 1;
            if (this.f14504) {
                int[] iArr2 = this.f14500;
                if (iArr2[i8] != -1) {
                    i8 = iArr2.length;
                }
            } else {
                i8 = i9;
            }
            int[] iArr3 = this.f14500;
            int length2 = iArr3.length;
            if (i8 >= length2 && this.f14508 < length2) {
                int i10 = 0;
                while (true) {
                    iArr = this.f14500;
                    if (i10 >= iArr.length) {
                        iArr3 = iArr;
                        break;
                    } else {
                        if (iArr[i10] == -1) {
                            i8 = i10;
                            break;
                        }
                        i10++;
                    }
                }
            }
            iArr = iArr3;
            int length3 = iArr.length;
            if (i8 >= length3) {
                int i11 = this.f14502 << 1;
                this.f14502 = i11;
                this.f14504 = false;
                this.f14503 = length3 - 1;
                this.f14505 = Arrays.copyOf(this.f14505, i11);
                this.f14500 = Arrays.copyOf(this.f14500, this.f14502);
                this.f14501 = Arrays.copyOf(this.f14501, this.f14502);
                i8 = length3;
            }
            this.f14500[i8] = eg2Var.f5034;
            this.f14505[i8] = f;
            int[] iArr4 = this.f14501;
            if (i4 != -1) {
                iArr4[i8] = iArr4[i4];
                iArr4[i4] = i8;
            } else {
                iArr4[i8] = this.f14506;
                this.f14506 = i8;
            }
            eg2Var.f5037++;
            eg2Var.m5130(baVar);
            int i12 = this.f14508 + 1;
            this.f14508 = i12;
            if (!this.f14504) {
                this.f14503++;
            }
            length = this.f14500.length;
            if (i12 >= length) {
                this.f14504 = true;
            }
            if (this.f14503 < length) {
                return;
            }
        }
        this.f14504 = true;
        this.f14503 = length - 1;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final float m9458(eg2 eg2Var, boolean z) {
        int i2 = this.f14506;
        if (i2 != -1) {
            int i3 = 0;
            int i4 = -1;
            while (i2 != -1 && i3 < this.f14508) {
                if (this.f14500[i2] == eg2Var.f5034) {
                    int i5 = this.f14506;
                    int[] iArr = this.f14501;
                    if (i2 == i5) {
                        this.f14506 = iArr[i2];
                    } else {
                        iArr[i4] = iArr[i2];
                    }
                    if (z) {
                        eg2Var.m5129(this.f14507);
                    }
                    eg2Var.f5037--;
                    this.f14508--;
                    this.f14500[i2] = -1;
                    if (this.f14504) {
                        this.f14503 = i2;
                    }
                    return this.f14505[i2];
                }
                i3++;
                i4 = i2;
                i2 = this.f14501[i2];
            }
        }
        return 0.0f;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9459() {
        int i2 = this.f14506;
        for (int i3 = 0; i2 != -1 && i3 < this.f14508; i3++) {
            eg2 eg2Var = ((eg2[]) this.f14509.f13864)[this.f14500[i2]];
            if (eg2Var != null) {
                eg2Var.m5129(this.f14507);
            }
            i2 = this.f14501[i2];
        }
        this.f14506 = -1;
        this.f14503 = -1;
        this.f14504 = false;
        this.f14508 = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0103  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9460(eg2 eg2Var, float f, boolean z) {
        int[] iArr;
        int length;
        int i2;
        int length2;
        if (f <= -0.001f || f >= 0.001f) {
            int i3 = this.f14506;
            ba baVar = this.f14507;
            if (i3 == -1) {
                this.f14506 = 0;
                this.f14505[0] = f;
                this.f14500[0] = eg2Var.f5034;
                this.f14501[0] = -1;
                eg2Var.f5037++;
                eg2Var.m5130(baVar);
                this.f14508++;
                if (this.f14504) {
                    return;
                }
                int i4 = this.f14503 + 1;
                this.f14503 = i4;
                length2 = this.f14500.length;
                if (i4 < length2) {
                    return;
                }
            } else {
                int i5 = -1;
                for (int i6 = 0; i3 != -1 && i6 < this.f14508; i6++) {
                    int i7 = this.f14500[i3];
                    int i8 = eg2Var.f5034;
                    if (i7 == i8) {
                        float[] fArr = this.f14505;
                        float f2 = fArr[i3] + f;
                        if (f2 > -0.001f && f2 < 0.001f) {
                            f2 = 0.0f;
                        }
                        fArr[i3] = f2;
                        if (f2 == 0.0f) {
                            int i9 = this.f14506;
                            int[] iArr2 = this.f14501;
                            if (i3 == i9) {
                                this.f14506 = iArr2[i3];
                            } else {
                                iArr2[i5] = iArr2[i3];
                            }
                            if (z) {
                                eg2Var.m5129(baVar);
                            }
                            if (this.f14504) {
                                this.f14503 = i3;
                            }
                            eg2Var.f5037--;
                            this.f14508--;
                            return;
                        }
                        return;
                    }
                    if (i7 < i8) {
                        i5 = i3;
                    }
                    i3 = this.f14501[i3];
                }
                int i10 = this.f14503;
                int i11 = i10 + 1;
                if (this.f14504) {
                    int[] iArr3 = this.f14500;
                    if (iArr3[i10] != -1) {
                        i10 = iArr3.length;
                    }
                } else {
                    i10 = i11;
                }
                int[] iArr4 = this.f14500;
                int length3 = iArr4.length;
                if (i10 >= length3 && this.f14508 < length3) {
                    int i12 = 0;
                    while (true) {
                        iArr = this.f14500;
                        if (i12 >= iArr.length) {
                            iArr4 = iArr;
                            break;
                        } else {
                            if (iArr[i12] == -1) {
                                i10 = i12;
                                break;
                            }
                            i12++;
                        }
                    }
                    length = iArr.length;
                    if (i10 >= length) {
                        int i13 = this.f14502 << 1;
                        this.f14502 = i13;
                        this.f14504 = false;
                        this.f14503 = length - 1;
                        this.f14505 = Arrays.copyOf(this.f14505, i13);
                        this.f14500 = Arrays.copyOf(this.f14500, this.f14502);
                        this.f14501 = Arrays.copyOf(this.f14501, this.f14502);
                        i10 = length;
                    }
                    this.f14500[i10] = eg2Var.f5034;
                    this.f14505[i10] = f;
                    int[] iArr5 = this.f14501;
                    if (i5 == -1) {
                        iArr5[i10] = iArr5[i5];
                        iArr5[i5] = i10;
                    } else {
                        iArr5[i10] = this.f14506;
                        this.f14506 = i10;
                    }
                    eg2Var.f5037++;
                    eg2Var.m5130(baVar);
                    this.f14508++;
                    if (!this.f14504) {
                        this.f14503++;
                    }
                    i2 = this.f14503;
                    length2 = this.f14500.length;
                    if (i2 < length2) {
                        return;
                    }
                }
                iArr = iArr4;
                length = iArr.length;
                if (i10 >= length) {
                }
                this.f14500[i10] = eg2Var.f5034;
                this.f14505[i10] = f;
                int[] iArr52 = this.f14501;
                if (i5 == -1) {
                }
                eg2Var.f5037++;
                eg2Var.m5130(baVar);
                this.f14508++;
                if (!this.f14504) {
                }
                i2 = this.f14503;
                length2 = this.f14500.length;
                if (i2 < length2) {
                }
            }
            this.f14504 = true;
            this.f14503 = length2 - 1;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float m9461(eg2 eg2Var) {
        int i2 = this.f14506;
        for (int i3 = 0; i2 != -1 && i3 < this.f14508; i3++) {
            if (this.f14500[i2] == eg2Var.f5034) {
                return this.f14505[i2];
            }
            i2 = this.f14501[i2];
        }
        return 0.0f;
    }
}
