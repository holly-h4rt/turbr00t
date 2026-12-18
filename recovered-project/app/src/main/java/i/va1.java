package i;

import androidx.fragment.app.Fragment;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class va1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final nr1 f15100;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f15101;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ wa1 f15102;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f15103 = -1;

    public va1(wa1 wa1Var, nr1 nr1Var) {
        this.f15102 = wa1Var;
        this.f15100 = nr1Var;
    }

    /* renamed from: ۦۖۡ */
    public abstract boolean mo9289();

    /* renamed from: ۦۖۨ */
    public void mo9464() {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9626(boolean z) {
        if (z != this.f15101) {
            this.f15101 = z;
            int i2 = z ? 1 : -1;
            wa1 wa1Var = this.f15102;
            int i3 = wa1Var.f15680;
            wa1Var.f15680 = i2 + i3;
            if (!wa1Var.f15673) {
                wa1Var.f15673 = true;
                while (true) {
                    try {
                        int i4 = wa1Var.f15680;
                        if (i3 == i4) {
                            break;
                        } else {
                            i3 = i4;
                        }
                    } finally {
                        wa1Var.f15673 = false;
                    }
                }
            }
            if (this.f15101) {
                wa1Var.m9785(this);
            }
        }
    }

    /* renamed from: ۦۖ۬ */
    public boolean mo9465(Fragment fragment) {
        return false;
    }
}
