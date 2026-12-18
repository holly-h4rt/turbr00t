package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pc2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean f11633;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public pc2 f11634;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f11635;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public pc2 f11636;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f11637;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final byte[] f11638;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f11639;

    public pc2() {
        this.f11638 = new byte[8192];
        this.f11633 = true;
        this.f11635 = false;
    }

    public pc2(byte[] bArr, int i2, int i3, boolean z) {
        bArr.getClass();
        this.f11638 = bArr;
        this.f11637 = i2;
        this.f11639 = i3;
        this.f11635 = z;
        this.f11633 = false;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m8166(pc2 pc2Var, int i2) {
        pc2Var.getClass();
        byte[] bArr = pc2Var.f11638;
        if (!pc2Var.f11633) {
            jk.m6318("only owner can write");
            return;
        }
        int i3 = pc2Var.f11639;
        int i4 = i3 + i2;
        if (i4 > 8192) {
            if (!pc2Var.f11635) {
                int i5 = pc2Var.f11637;
                if (i4 - i5 <= 8192) {
                    ja.m6214(bArr, 0, i5, bArr, i3);
                    i3 = pc2Var.f11639 - pc2Var.f11637;
                    pc2Var.f11639 = i3;
                    pc2Var.f11637 = 0;
                }
            }
            ab2.m3402();
            return;
        }
        int i6 = this.f11637;
        ja.m6214(this.f11638, i3, i6, bArr, i6 + i2);
        pc2Var.f11639 += i2;
        this.f11637 += i2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8167(pc2 pc2Var) {
        pc2Var.getClass();
        pc2Var.f11636 = this;
        pc2Var.f11634 = this.f11634;
        pc2 pc2Var2 = this.f11634;
        pc2Var2.getClass();
        pc2Var2.f11636 = pc2Var;
        this.f11634 = pc2Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final pc2 m8168() {
        pc2 pc2Var = this.f11634;
        if (pc2Var == this) {
            pc2Var = null;
        }
        pc2 pc2Var2 = this.f11636;
        pc2Var2.getClass();
        pc2Var2.f11634 = this.f11634;
        pc2 pc2Var3 = this.f11634;
        pc2Var3.getClass();
        pc2Var3.f11636 = this.f11636;
        this.f11634 = null;
        this.f11636 = null;
        return pc2Var;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final pc2 m8169() {
        this.f11635 = true;
        return new pc2(this.f11638, this.f11637, this.f11639, true);
    }
}
