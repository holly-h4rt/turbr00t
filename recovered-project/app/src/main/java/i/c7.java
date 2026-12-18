package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c7 implements z6 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ g7 f3581;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final g7 f3582;

    public c7(g7 g7Var, g7 g7Var2) {
        this.f3581 = g7Var;
        this.f3582 = g7Var2;
    }

    @Override // i.z6
    /* renamed from: ۦۖ۠ */
    public final void mo3377(a7 a7Var) {
        a7Var.m3343(this);
        g7 g7Var = this.f3581;
        g7Var.f5970.remove(a7Var);
        g7 g7Var2 = this.f3582;
        ((f7) g7Var2.f5972.get(a7Var)).f5417 = true;
        if (g7Var.f5973) {
            return;
        }
        ArrayList arrayList = g7Var2.f5967;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!((f7) arrayList.get(i2)).f5417) {
                return;
            }
        }
        ArrayList arrayList2 = g7Var.f2560;
        if (arrayList2 != null) {
            ArrayList arrayList3 = (ArrayList) arrayList2.clone();
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((z6) arrayList3.get(i3)).mo3377(g7Var2);
            }
        }
        g7Var2.f5974 = false;
    }

    @Override // i.z6
    /* renamed from: ۦۖۨ */
    public final void mo3379(a7 a7Var) {
        ArrayList arrayList;
        g7 g7Var = this.f3581;
        if (g7Var.f5973 || g7Var.f5970.size() != 0 || (arrayList = g7Var.f2560) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((z6) g7Var.f2560.get(i2)).mo3379(this.f3582);
        }
    }

    @Override // i.z6
    /* renamed from: ۦۖ۫ */
    public final void mo3380(a7 a7Var) {
    }

    @Override // i.z6
    /* renamed from: ۦۖ۬ */
    public final void mo3381(a7 a7Var) {
    }
}
