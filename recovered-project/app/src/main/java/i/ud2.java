package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ud2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int[] f14618 = new int[10];

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f14619;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9478(int i2, int i3) {
        if (i2 >= 0) {
            int[] iArr = this.f14618;
            if (i2 < iArr.length) {
                this.f14619 = (1 << i2) | this.f14619;
                iArr[i2] = i3;
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m9479() {
        if ((this.f14619 & 16) != 0) {
            return this.f14618[4];
        }
        return 65535;
    }
}
