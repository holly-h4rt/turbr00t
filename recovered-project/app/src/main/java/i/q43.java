package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class q43 extends p43 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f12021;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public av1[] f12022;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f12023;

    public q43() {
        this.f12022 = null;
        this.f12023 = 0;
    }

    public q43(q43 q43Var) {
        this.f12022 = null;
        this.f12023 = 0;
        this.f12021 = q43Var.f12021;
        av1[] av1VarArr = q43Var.f12022;
        int length = av1VarArr.length;
        av1[] av1VarArr2 = new av1[length];
        for (int i2 = 0; i2 < length; i2++) {
            av1VarArr2[i2] = new av1(av1VarArr[i2]);
        }
        this.f12022 = av1VarArr2;
    }

    public av1[] getPathData() {
        return this.f12022;
    }

    public String getPathName() {
        return this.f12021;
    }

    public void setPathData(av1[] av1VarArr) {
        int length;
        int length2;
        int i2;
        av1[] av1VarArr2 = this.f12022;
        if (av1VarArr2 != null && av1VarArr != null && (length = av1VarArr2.length) == (length2 = av1VarArr.length)) {
            for (0; i2 < length; i2 + 1) {
                av1 av1Var = av1VarArr2[i2];
                char c = av1Var.f2868;
                av1 av1Var2 = av1VarArr[i2];
                i2 = (c == av1Var2.f2868 && av1Var.f2867.length == av1Var2.f2867.length) ? i2 + 1 : 0;
            }
            av1[] av1VarArr3 = this.f12022;
            for (int i3 = 0; i3 < length2; i3++) {
                av1VarArr3[i3].f2868 = av1VarArr[i3].f2868;
                int i4 = 0;
                while (true) {
                    float[] fArr = av1VarArr[i3].f2867;
                    if (i4 < fArr.length) {
                        av1VarArr3[i3].f2867[i4] = fArr[i4];
                        i4++;
                    }
                }
            }
            return;
        }
        int length3 = av1VarArr.length;
        av1[] av1VarArr4 = new av1[length3];
        for (int i5 = 0; i5 < length3; i5++) {
            av1VarArr4[i5] = new av1(av1VarArr[i5]);
        }
        this.f12022 = av1VarArr4;
    }
}
