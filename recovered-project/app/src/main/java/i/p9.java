package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p9 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f11575;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final byte[] f11576;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f11577 = 0;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f11571 = 1;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f11569 = 2;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f11570 = 3;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f11573 = 0;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f11574 = 2;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f11572 = -1;

    public p9(byte[] bArr) {
        this.f11576 = bArr;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8131(int i2, int i3) {
        if (i2 == 1) {
            this.f11571 = i3;
            return;
        }
        if (i2 == 2) {
            this.f11569 = i3;
        } else if (i2 != 3) {
            this.f11577 = i3;
        } else {
            this.f11570 = i3;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m8132(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? this.f11577 : this.f11570 : this.f11569 : this.f11571;
    }
}
