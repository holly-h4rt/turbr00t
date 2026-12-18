package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rl1 implements xb2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final bx2 f12958;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final e0 f12959;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ai0 f12960;

    public rl1(bx2 bx2Var, ai0 ai0Var, e0 e0Var) {
        this.f12958 = bx2Var;
        ai0Var.getClass();
        this.f12960 = ai0Var;
        this.f12959 = e0Var;
    }

    @Override // i.xb2
    /* renamed from: ۦۖ۠ */
    public final void mo8621(Object obj, mz mzVar) {
        this.f12960.getClass();
        f30.m5295(obj);
        throw null;
    }

    @Override // i.xb2
    /* renamed from: ۦۖۡ */
    public final int mo8622(fr0 fr0Var) {
        this.f12958.getClass();
        return fr0Var.unknownFields.hashCode();
    }

    @Override // i.xb2
    /* renamed from: ۦۖۢ */
    public final boolean mo8623(Object obj) {
        this.f12960.getClass();
        f30.m5295(obj);
        throw null;
    }

    @Override // i.xb2
    /* renamed from: ۦۖۤ */
    public final int mo8624(fr0 fr0Var) {
        this.f12958.getClass();
        ax2 ax2Var = fr0Var.unknownFields;
        int i2 = ax2Var.f2895;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < ax2Var.f2897; i4++) {
            int i5 = ax2Var.f2896[i4] >>> 3;
            i3 += hr.m5890(3, (yl) ax2Var.f2898[i4]) + hr.m5891(i5) + hr.m5894(2) + (hr.m5894(1) << 1);
        }
        ax2Var.f2895 = i3;
        return i3;
    }

    @Override // i.xb2
    /* renamed from: ۦۖۦ */
    public final void mo8626(Object obj, lq lqVar, zh0 zh0Var) {
        this.f12958.getClass();
        bx2.m3871(obj);
        this.f12960.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // i.xb2
    /* renamed from: ۦۖۧ */
    public final fr0 mo8627() {
        e0 e0Var = this.f12959;
        return e0Var instanceof fr0 ? ((fr0) e0Var).m5436() : ((dr0) ((fr0) e0Var).mo5439(5)).m4903();
    }

    @Override // i.xb2
    /* renamed from: ۦۖۨ */
    public final boolean mo8628(fr0 fr0Var, fr0 fr0Var2) {
        this.f12958.getClass();
        return fr0Var.unknownFields.equals(fr0Var2.unknownFields);
    }

    @Override // i.xb2
    /* renamed from: ۦۖ۫ */
    public final void mo8629(Object obj, Object obj2) {
        yb2.m10117(this.f12958, obj, obj2);
    }

    @Override // i.xb2
    /* renamed from: ۦۖ۬ */
    public final void mo8630(Object obj) {
        this.f12958.getClass();
        ax2 ax2Var = ((fr0) obj).unknownFields;
        if (ax2Var.f2894) {
            ax2Var.f2894 = false;
        }
        this.f12960.getClass();
        f30.m5295(obj);
        throw null;
    }
}
