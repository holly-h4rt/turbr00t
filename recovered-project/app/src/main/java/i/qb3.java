package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class qb3 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public j21[] f12171;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ac3 f12172;

    public qb3() {
        this(new ac3());
    }

    public qb3(ac3 ac3Var) {
        this.f12172 = ac3Var;
    }

    /* renamed from: ۦۖ۠ */
    public abstract void mo6745(j21 j21Var);

    /* renamed from: ۦۖۡ */
    public void mo7527(j21 j21Var) {
    }

    /* renamed from: ۦۖۢ */
    public void mo7528(j21 j21Var) {
    }

    /* renamed from: ۦۖۦ */
    public abstract void mo6746(j21 j21Var);

    /* renamed from: ۦۖۧ */
    public void mo7529(j21 j21Var) {
    }

    /* renamed from: ۦۖۨ */
    public abstract ac3 mo6747();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8397() {
        j21[] j21VarArr = this.f12171;
        if (j21VarArr != null) {
            j21 j21Var = j21VarArr[0];
            j21 j21Var2 = j21VarArr[1];
            ac3 ac3Var = this.f12172;
            if (j21Var2 == null) {
                j21Var2 = ac3Var.f2670.mo8815(2);
            }
            if (j21Var == null) {
                j21Var = ac3Var.f2670.mo8815(1);
            }
            mo6746(j21.m6188(j21Var, j21Var2));
            j21 j21Var3 = this.f12171[ji.m6296(16)];
            if (j21Var3 != null) {
                mo7527(j21Var3);
            }
            j21 j21Var4 = this.f12171[ji.m6296(32)];
            if (j21Var4 != null) {
                mo7528(j21Var4);
            }
            j21 j21Var5 = this.f12171[ji.m6296(64)];
            if (j21Var5 != null) {
                mo7529(j21Var5);
            }
        }
    }

    /* renamed from: ۦۖ۬ */
    public void mo7648(int i2, j21 j21Var) {
        if (this.f12171 == null) {
            this.f12171 = new j21[10];
        }
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                this.f12171[ji.m6296(i3)] = j21Var;
            }
        }
    }
}
