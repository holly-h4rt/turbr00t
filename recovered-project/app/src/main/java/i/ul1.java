package i;

import android.util.SparseArray;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ul1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public fw2 f14744;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final SparseArray f14745;

    public ul1(int i2) {
        this.f14745 = new SparseArray(i2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9498(fw2 fw2Var, int i2, int i3) {
        int m5453 = fw2Var.m5453(i2);
        SparseArray sparseArray = this.f14745;
        ul1 ul1Var = sparseArray == null ? null : (ul1) sparseArray.get(m5453);
        if (ul1Var == null) {
            ul1Var = new ul1(1);
            sparseArray.put(fw2Var.m5453(i2), ul1Var);
        }
        if (i3 > i2) {
            ul1Var.m9498(fw2Var, i2 + 1, i3);
        } else {
            ul1Var.f14744 = fw2Var;
        }
    }
}
