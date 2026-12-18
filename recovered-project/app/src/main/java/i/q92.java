package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q92 implements j82 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f12134;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f12135;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public r92 f12136;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f12137;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f12138;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public float f12139;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f12140;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public float f12141;

    public q92(y92 y92Var, gg0 gg0Var) {
        ArrayList arrayList = new ArrayList();
        this.f12140 = arrayList;
        this.f12136 = null;
        this.f12134 = false;
        this.f12135 = true;
        this.f12137 = -1;
        if (gg0Var != null) {
            gg0Var.m5546(this);
            if (this.f12138) {
                this.f12136.m8794((r92) arrayList.get(this.f12137));
                arrayList.set(this.f12137, this.f12136);
                this.f12138 = false;
            }
            r92 r92Var = this.f12136;
            if (r92Var != null) {
                arrayList.add(r92Var);
            }
        }
    }

    @Override // i.j82
    public final void close() {
        this.f12140.add(this.f12136);
        mo5553(this.f12139, this.f12141);
        this.f12138 = true;
    }

    @Override // i.j82
    /* renamed from: ۦۖ۠ */
    public final void mo5553(float f, float f2) {
        this.f12136.m8795(f, f2);
        this.f12140.add(this.f12136);
        r92 r92Var = this.f12136;
        this.f12136 = new r92(f, f2, f - r92Var.f12829, f2 - r92Var.f12828);
        this.f12138 = false;
    }

    @Override // i.j82
    /* renamed from: ۦۖۢ */
    public final void mo5555(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        this.f12134 = true;
        this.f12135 = false;
        r92 r92Var = this.f12136;
        y92.m10060(r92Var.f12829, r92Var.f12828, f, f2, f3, z, z2, f4, f5, this);
        this.f12135 = true;
        this.f12138 = false;
    }

    @Override // i.j82
    /* renamed from: ۦۖۨ */
    public final void mo5560(float f, float f2) {
        boolean z = this.f12138;
        ArrayList arrayList = this.f12140;
        if (z) {
            this.f12136.m8794((r92) arrayList.get(this.f12137));
            arrayList.set(this.f12137, this.f12136);
            this.f12138 = false;
        }
        r92 r92Var = this.f12136;
        if (r92Var != null) {
            arrayList.add(r92Var);
        }
        this.f12139 = f;
        this.f12141 = f2;
        this.f12136 = new r92(f, f2, 0.0f, 0.0f);
        this.f12137 = arrayList.size();
    }

    @Override // i.j82
    /* renamed from: ۦۖ۫ */
    public final void mo5561(float f, float f2, float f3, float f4) {
        this.f12136.m8795(f, f2);
        this.f12140.add(this.f12136);
        this.f12136 = new r92(f3, f4, f3 - f, f4 - f2);
        this.f12138 = false;
    }

    @Override // i.j82
    /* renamed from: ۦۖ۬ */
    public final void mo5562(float f, float f2, float f3, float f4, float f5, float f6) {
        if (this.f12135 || this.f12134) {
            this.f12136.m8795(f, f2);
            this.f12140.add(this.f12136);
            this.f12134 = false;
        }
        this.f12136 = new r92(f5, f6, f5 - f3, f6 - f4);
        this.f12138 = false;
    }
}
