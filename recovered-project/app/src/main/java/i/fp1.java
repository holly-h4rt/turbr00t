package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fp1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f5701;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String f5702;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final l80 f5703;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f5704;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f5705;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f5706;

    public fp1(int i2, int i3, int i4, l80 l80Var, int i5, String str) {
        this.f5705 = i2;
        this.f5704 = i3;
        this.f5706 = i4;
        this.f5703 = l80Var;
        this.f5701 = i5;
        this.f5702 = str;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static fp1 m5414(int i2, int i3, int i4, l80 l80Var, int i5, String str) {
        if (i2 == 0 && i3 == 0 && i4 == 0 && l80Var == null && i5 == 0 && str == null) {
            return null;
        }
        return new fp1(i2, i3, i4, l80Var, i5, str);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m5415(int i2) {
        int i3 = (((((((i2 * 31) ^ 25976) * 31) ^ this.f5705) * 31) ^ this.f5704) * 31) ^ this.f5706;
        l80 l80Var = this.f5703;
        if (l80Var != null) {
            i3 = l80Var.m6716((i3 * 31) ^ 29807);
        }
        int i4 = (i3 * 31) ^ this.f5701;
        String str = this.f5702;
        if (str != null) {
            i4 = (i4 * 31) ^ 30067;
            for (int i5 = 0; i5 < str.length(); i5++) {
                i4 = (i4 * 31) ^ str.charAt(i5);
            }
        }
        return i4;
    }
}
