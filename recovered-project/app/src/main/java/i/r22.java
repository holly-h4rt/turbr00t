package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r22 extends y52 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f12677;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final b22 f12678;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final long f12679;

    public r22(String str, long j, b22 b22Var) {
        this.f12677 = str;
        this.f12679 = j;
        this.f12678 = b22Var;
    }

    @Override // i.y52
    /* renamed from: ۦۖۛ */
    public final kl mo5454() {
        return this.f12678;
    }

    @Override // i.y52
    /* renamed from: ۦۖ۠ */
    public final ak1 mo5455() {
        String str = this.f12677;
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
        return this.f12679;
    }
}
