package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vg {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final mz f15240;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f15239 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f15241 = -1;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f15238 = -1;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Object f15237 = null;

    public vg(mz mzVar) {
        this.f15240 = mzVar;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9695(int i2, int i3, Object obj) {
        int i4;
        int i5;
        int i6;
        if (this.f15239 == 3 && i2 <= (i5 = this.f15238 + (i4 = this.f15241)) && (i6 = i2 + i3) >= i4 && this.f15237 == obj) {
            this.f15241 = Math.min(i2, i4);
            this.f15238 = Math.max(i5, i6) - this.f15241;
            return;
        }
        m9696();
        this.f15241 = i2;
        this.f15238 = i3;
        this.f15237 = obj;
        this.f15239 = 3;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9696() {
        ur2 ur2Var = (ur2) this.f15240.f9939;
        int i2 = this.f15239;
        if (i2 != 0) {
            if (i2 == 1) {
                ur2Var.notifyItemRangeInserted(this.f15241, this.f15238);
            } else if (i2 == 2) {
                ur2Var.notifyItemRangeRemoved(this.f15241, this.f15238);
            } else if (i2 == 3) {
                ur2Var.notifyItemRangeChanged(this.f15241, this.f15238, this.f15237);
            }
            this.f15237 = null;
            this.f15239 = 0;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9697(int i2, int i3) {
        m9696();
        ((ur2) this.f15240.f9939).notifyItemMoved(i2, i3);
    }
}
