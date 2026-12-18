package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jm extends y52 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final b22 f7878;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final k70 f7879;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final String f7880;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f7881;

    public jm(k70 k70Var, String str, String str2) {
        this.f7879 = k70Var;
        this.f7881 = str;
        this.f7880 = str2;
        this.f7878 = new b22(new im((fg2) k70Var.f8232.get(1), this));
    }

    @Override // i.y52
    /* renamed from: ۦۖۛ */
    public final kl mo5454() {
        return this.f7878;
    }

    @Override // i.y52
    /* renamed from: ۦۖ۠ */
    public final ak1 mo5455() {
        String str = this.f7881;
        if (str != null) {
            n42 n42Var = ak1.f2766;
            try {
                return qe3.m8513(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Override // i.y52
    /* renamed from: ۦۖۢ */
    public final long mo5456() {
        String str = this.f7880;
        if (str != null) {
            byte[] bArr = te3.f14049;
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException unused) {
            }
        }
        return -1L;
    }
}
