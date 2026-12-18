package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e7 implements z6 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public f7 f4896;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public g7 f4897;

    @Override // i.z6
    /* renamed from: ۦۖ۠ */
    public final void mo3377(a7 a7Var) {
    }

    @Override // i.z6
    /* renamed from: ۦۖۨ */
    public final void mo3379(a7 a7Var) {
    }

    @Override // i.z6
    /* renamed from: ۦۖ۫ */
    public final void mo3380(a7 a7Var) {
    }

    @Override // i.z6
    /* renamed from: ۦۖ۬ */
    public final void mo3381(a7 a7Var) {
        d7 d7Var;
        f7 f7Var = this.f4896;
        g7 g7Var = this.f4897;
        if (g7Var.f5973) {
            return;
        }
        int size = f7Var.f5421.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                d7Var = null;
                break;
            }
            d7Var = (d7) f7Var.f5421.get(i2);
            d7Var.getClass();
            if (d7Var.f4241.f5418 == a7Var) {
                a7Var.m3343(this);
                break;
            }
            i2++;
        }
        f7Var.f5421.remove(d7Var);
        if (f7Var.f5421.size() == 0) {
            f7Var.f5418.mo3346();
            g7Var.f5970.add(f7Var.f5418);
        }
    }
}
