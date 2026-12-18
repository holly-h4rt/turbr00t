package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g01 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public char[] f5846;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final bl f5847;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final qi2 f5848;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f5849;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public char[] f5850;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public char[] f5851;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public byte[] f5852;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public byte[] f5853;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f5854;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ww f5855;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f5856;

    public g01(qi2 qi2Var, bl blVar, ww wwVar, boolean z) {
        this.f5848 = qi2Var == null ? qi2.f12329 : qi2Var;
        this.f5847 = blVar;
        this.f5855 = wwVar;
        this.f5854 = wwVar.f15920;
        this.f5849 = z;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m5463(Object obj) {
        if (obj != null) {
            jk.m6318("Trying to call same allocXxx() method second time");
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5464(byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = this.f5852;
            if (bArr != bArr2 && bArr.length < bArr2.length) {
                jk.m6316("Trying to release buffer smaller than original");
            } else {
                this.f5852 = null;
                this.f5847.f3316.set(0, bArr);
            }
        }
    }
}
