package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class vz1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final xl f15495;

    static {
        xl xlVar = xl.f16322;
        f15495 = p12.m8025("xn--");
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m9763(int i2) {
        if (i2 < 26) {
            return i2 + 97;
        }
        if (i2 < 36) {
            return i2 + 22;
        }
        throw new IllegalStateException(("unexpected digit: " + i2).toString());
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int m9764(int i2, int i3, boolean z) {
        int i4 = z ? i2 / 700 : i2 / 2;
        int i5 = (i4 / i3) + i4;
        int i6 = 0;
        while (i5 > 455) {
            i5 /= 35;
            i6 += 36;
        }
        return ((i5 * 36) / (i5 + 38)) + i6;
    }
}
