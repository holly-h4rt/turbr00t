package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kv1 extends i93 {
    @Override // i.dw
    /* renamed from: ۦۖۨ */
    public final void mo4954(r91 r91Var, boolean z) {
        super.mo4954(r91Var, z);
        if (this.f8571 > 0) {
            dw dwVar = this.f8570[0];
            dwVar.m4963();
            dwVar.f4696 = 0.5f;
            dwVar.f4701 = 0.5f;
            dwVar.m4947(2, this, 2, 0);
            dwVar.m4947(4, this, 4, 0);
            dwVar.m4947(3, this, 3, 0);
            dwVar.m4947(5, this, 5, 0);
        }
    }

    @Override // i.i93
    /* renamed from: ۦۘۚ */
    public final void mo6079(int i2, int i3, int i4, int i5) {
        int i6 = this.f7111 + this.f7115;
        int i7 = this.f7116 + this.f7112;
        if (this.f8571 > 0) {
            i6 += this.f8570[0].m4940();
            i7 += this.f8570[0].m4945();
        }
        int max = Math.max(this.f4669, i6);
        int max2 = Math.max(this.f4700, i7);
        if (i2 != 1073741824) {
            i3 = i2 == Integer.MIN_VALUE ? Math.min(max, i3) : i2 == 0 ? max : 0;
        }
        if (i4 != 1073741824) {
            i5 = i4 == Integer.MIN_VALUE ? Math.min(max2, i5) : i4 == 0 ? max2 : 0;
        }
        this.f7107 = i3;
        this.f7106 = i5;
        m4975(i3);
        m4978(i5);
        this.f7114 = this.f8571 > 0;
    }
}
