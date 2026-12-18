package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class gr0 extends w51 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f6284;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public p61 f6285;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f6286;

    static {
        int i2 = v51.WRITE_NUMBERS_AS_STRINGS.f15006;
        int i3 = v51.ESCAPE_NON_ASCII.f15006;
        int i4 = v51.STRICT_DUPLICATE_DETECTION.f15006;
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public static void m5690(int i2, byte[] bArr) {
        int length = bArr.length;
        if (((length - i2) | i2) >= 0) {
            return;
        }
        w51.m9771(String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `byte[]` of length %d", 0, Integer.valueOf(i2), Integer.valueOf(length)));
        throw null;
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public static void m5691(char[] cArr, int i2) {
        if (cArr == null) {
            w51.m9771("Invalid `char[]` argument: `null`");
            throw null;
        }
        int length = cArr.length;
        if (((length - i2) | i2) >= 0) {
            return;
        }
        w51.m9771(String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `char[]` of length %d", 0, Integer.valueOf(i2), Integer.valueOf(length)));
        throw null;
    }

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public abstract void mo5692(String str);

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public final boolean m5693(v51 v51Var) {
        return (this.f6284 & v51Var.f15006) != 0;
    }
}
