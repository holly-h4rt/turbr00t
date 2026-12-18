package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o12 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f10510;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f10511;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final e0 f10512;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object[] f10513;

    public o12(fr0 fr0Var, String str, Object[] objArr) {
        char charAt;
        this.f10512 = fr0Var;
        this.f10511 = str;
        this.f10513 = objArr;
        int charAt2 = str.charAt(0);
        if (charAt2 >= 55296) {
            int i2 = charAt2 & 8191;
            int i3 = 1;
            int i4 = 13;
            while (true) {
                int i5 = i3 + 1;
                charAt = str.charAt(i3);
                if (charAt < 55296) {
                    break;
                }
                i2 |= (charAt & 8191) << i4;
                i4 += 13;
                i3 = i5;
            }
            charAt2 = i2 | (charAt << i4);
        }
        this.f10510 = charAt2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m7623() {
        int i2 = this.f10510;
        if ((i2 & 1) != 0) {
            return 1;
        }
        return (i2 & 4) == 4 ? 3 : 2;
    }
}
