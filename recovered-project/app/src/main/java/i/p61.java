package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p61 extends l61 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final p7 f11534;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public p61 f11535;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final p61 f11536;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public String f11537;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f11538;

    public p61(int i2, p61 p61Var, p7 p7Var) {
        this.f8820 = i2;
        this.f11536 = p61Var;
        this.f11534 = p7Var;
        this.f8819 = -1;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int m8072(String str) {
        if (this.f8820 != 2 || this.f11538) {
            return 4;
        }
        this.f11538 = true;
        this.f11537 = str;
        p7 p7Var = this.f11534;
        if (p7Var == null || !p7Var.m8102(str)) {
            return this.f8819 < 0 ? 0 : 1;
        }
        throw new h61(f30.m5288("Duplicate field '", str, "'"), null, null);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int m8073() {
        int i2 = this.f8820;
        if (i2 == 2) {
            if (!this.f11538) {
                return 5;
            }
            this.f11538 = false;
            this.f8819++;
            return 2;
        }
        int i3 = this.f8819;
        if (i2 == 1) {
            this.f8819 = i3 + 1;
            return i3 >= 0 ? 1 : 0;
        }
        int i4 = i3 + 1;
        this.f8819 = i4;
        return i4 != 0 ? 3 : 0;
    }

    @Override // i.l61
    /* renamed from: ۦۖ۫ */
    public final String mo6023() {
        return this.f11537;
    }
}
