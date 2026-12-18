package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qr {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f12437;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f12438;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f12439;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f12440;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final /* synthetic */ rr f12441;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f12442;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f12443;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f12444;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f12445;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f12446;

    public qr(rr rrVar, int i2, int i3) {
        this.f12441 = rrVar;
        this.f12445 = i2;
        this.f12444 = i3;
        m8692();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m8691() {
        return ((this.f12440 - this.f12443) + 1) * ((this.f12442 - this.f12438) + 1) * ((this.f12437 - this.f12439) + 1);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8692() {
        rr rrVar = this.f12441;
        int[] iArr = (int[]) rrVar.f13004;
        int[] iArr2 = (int[]) rrVar.f13005;
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MIN_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = 0;
        int i7 = Integer.MAX_VALUE;
        int i8 = Integer.MAX_VALUE;
        for (int i9 = this.f12445; i9 <= this.f12444; i9++) {
            int i10 = iArr[i9];
            i6 += iArr2[i10];
            int i11 = (i10 >> 10) & 31;
            int i12 = (i10 >> 5) & 31;
            int i13 = i10 & 31;
            if (i11 > i3) {
                i3 = i11;
            }
            if (i11 < i2) {
                i2 = i11;
            }
            if (i12 > i4) {
                i4 = i12;
            }
            if (i12 < i7) {
                i7 = i12;
            }
            if (i13 > i5) {
                i5 = i13;
            }
            if (i13 < i8) {
                i8 = i13;
            }
        }
        this.f12439 = i2;
        this.f12437 = i3;
        this.f12438 = i7;
        this.f12442 = i4;
        this.f12443 = i8;
        this.f12440 = i5;
        this.f12446 = i6;
    }
}
