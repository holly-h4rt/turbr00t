package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fy1 extends ba {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public eg2[] f5816;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public fd1 f5817;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public eg2[] f5818;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f5819;

    @Override // i.ba
    public final String toString() {
        fd1 fd1Var = this.f5817;
        String str = " goal -> (" + this.f3094 + ") : ";
        for (int i2 = 0; i2 < this.f5819; i2++) {
            fd1Var.f5530 = this.f5816[i2];
            str = str + fd1Var + " ";
        }
        return str;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m5461(eg2 eg2Var) {
        int i2 = 0;
        while (i2 < this.f5819) {
            if (this.f5816[i2] == eg2Var) {
                while (true) {
                    int i3 = this.f5819 - 1;
                    if (i2 >= i3) {
                        this.f5819 = i3;
                        eg2Var.f5033 = false;
                        return;
                    } else {
                        eg2[] eg2VarArr = this.f5816;
                        int i4 = i2 + 1;
                        eg2VarArr[i2] = eg2VarArr[i4];
                        i2 = i4;
                    }
                }
            } else {
                i2++;
            }
        }
    }

    @Override // i.ba
    /* renamed from: ۦۖ۠ */
    public final boolean mo3710() {
        return this.f5819 == 0;
    }

    @Override // i.ba
    /* renamed from: ۦۖۢ */
    public final eg2 mo3712(boolean[] zArr) {
        int i2 = -1;
        for (int i3 = 0; i3 < this.f5819; i3++) {
            eg2[] eg2VarArr = this.f5816;
            eg2 eg2Var = eg2VarArr[i3];
            if (!zArr[eg2Var.f5034]) {
                fd1 fd1Var = this.f5817;
                fd1Var.f5530 = eg2Var;
                int i4 = 8;
                if (i2 == -1) {
                    while (i4 >= 0) {
                        float f = ((eg2) fd1Var.f5530).f5040[i4];
                        if (f > 0.0f) {
                            break;
                        }
                        if (f < 0.0f) {
                            i2 = i3;
                            break;
                        }
                        i4--;
                    }
                } else {
                    eg2 eg2Var2 = eg2VarArr[i2];
                    while (true) {
                        if (i4 >= 0) {
                            float f2 = eg2Var2.f5040[i4];
                            float f3 = ((eg2) fd1Var.f5530).f5040[i4];
                            if (f3 == f2) {
                                i4--;
                            } else if (f3 >= f2) {
                            }
                        }
                    }
                }
            }
        }
        if (i2 == -1) {
            return null;
        }
        return this.f5816[i2];
    }

    @Override // i.ba
    /* renamed from: ۦۖۤ */
    public final void mo3713(r91 r91Var, ba baVar, boolean z) {
        eg2 eg2Var = baVar.f3095;
        if (eg2Var != null) {
            float[] fArr = eg2Var.f5040;
            u9 u9Var = baVar.f3093;
            int m9456 = u9Var.m9456();
            for (int i2 = 0; i2 < m9456; i2++) {
                eg2 m9454 = u9Var.m9454(i2);
                float m9455 = u9Var.m9455(i2);
                fd1 fd1Var = this.f5817;
                fd1Var.f5530 = m9454;
                if (m9454.f5033) {
                    boolean z2 = true;
                    for (int i3 = 0; i3 < 9; i3++) {
                        float[] fArr2 = ((eg2) fd1Var.f5530).f5040;
                        float f = (fArr[i3] * m9455) + fArr2[i3];
                        fArr2[i3] = f;
                        if (Math.abs(f) < 1.0E-4f) {
                            ((eg2) fd1Var.f5530).f5040[i3] = 0.0f;
                        } else {
                            z2 = false;
                        }
                    }
                    if (z2) {
                        ((fy1) fd1Var.f5531).m5461((eg2) fd1Var.f5530);
                    }
                } else {
                    for (int i4 = 0; i4 < 9; i4++) {
                        float f2 = fArr[i4];
                        if (f2 != 0.0f) {
                            float f3 = f2 * m9455;
                            if (Math.abs(f3) < 1.0E-4f) {
                                f3 = 0.0f;
                            }
                            ((eg2) fd1Var.f5530).f5040[i4] = f3;
                        } else {
                            ((eg2) fd1Var.f5530).f5040[i4] = 0.0f;
                        }
                    }
                    m5462(m9454);
                }
                this.f3094 = (baVar.f3094 * m9455) + this.f3094;
            }
            m5461(eg2Var);
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m5462(eg2 eg2Var) {
        int i2 = this.f5819 + 1;
        eg2[] eg2VarArr = this.f5816;
        int length = eg2VarArr.length;
        if (i2 > length) {
            eg2[] eg2VarArr2 = (eg2[]) Arrays.copyOf(eg2VarArr, length << 1);
            this.f5816 = eg2VarArr2;
            this.f5818 = (eg2[]) Arrays.copyOf(eg2VarArr2, eg2VarArr2.length << 1);
        }
        eg2[] eg2VarArr3 = this.f5816;
        int i3 = this.f5819;
        eg2VarArr3[i3] = eg2Var;
        int i4 = i3 + 1;
        this.f5819 = i4;
        if (i4 > 1) {
            int i5 = eg2Var.f5034;
        }
        eg2Var.f5033 = true;
        eg2Var.m5130(this);
    }
}
