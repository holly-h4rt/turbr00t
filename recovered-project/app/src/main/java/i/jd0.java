package i;

import acr.browser.lightning.view.Barcode;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jd0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f7695 = -1;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int[] f7694 = new int[4];

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int[] f7696 = new int[16];

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int[] f7693 = new int[Barcode.QR_CODE];

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00a8, code lost:
    
        if ((r3 & 64) != 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d5, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d6, code lost:
    
        r6 = r6 + r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00d3, code lost:
    
        if ((r3 & 64) == 0) goto L88;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jd0 m6239() {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        jd0 jd0Var = new jd0();
        int[] iArr = jd0Var.f7694;
        iArr[0] = 0;
        int i7 = 1;
        iArr[1] = -1;
        iArr[2] = -16777216;
        iArr[3] = -8421505;
        int[] iArr2 = jd0Var.f7696;
        iArr2[0] = 0;
        int i8 = 1;
        while (true) {
            int i9 = 127;
            if (i8 >= iArr2.length) {
                break;
            }
            int i10 = (i8 & 1) != 0 ? i8 < 8 ? 255 : 127 : 0;
            int i11 = (i8 & 2) != 0 ? i8 < 8 ? 255 : 127 : 0;
            if ((i8 & 4) == 0) {
                i9 = 0;
            } else if (i8 < 8) {
                i9 = 255;
            }
            iArr2[i8] = (i10 << 16) | (-16777216) | (i11 << 8) | i9;
            i8++;
        }
        int[] iArr3 = jd0Var.f7693;
        iArr3[0] = 0;
        while (i7 < iArr3.length) {
            if (i7 < 8) {
                i2 = (i7 & 1) != 0 ? 255 : 0;
                i4 = (i7 & 2) != 0 ? 255 : 0;
                i3 = (i7 & 4) != 0 ? 255 : 0;
                i5 = 63;
            } else {
                int i12 = i7 & 136;
                if (i12 == 0) {
                    i2 = ((i7 & 1) != 0 ? 85 : 0) + ((i7 & 16) != 0 ? 170 : 0);
                    int i13 = ((i7 & 2) != 0 ? 85 : 0) + ((i7 & 32) != 0 ? 170 : 0);
                    i3 = ((i7 & 4) == 0 ? 0 : 85) + ((i7 & 64) == 0 ? 0 : 170);
                    i4 = i13;
                } else if (i12 != 8) {
                    if (i12 != 128) {
                        i2 = ((i7 & 1) != 0 ? 43 : 0) + ((i7 & 16) != 0 ? 85 : 0);
                        i4 = ((i7 & 2) != 0 ? 43 : 0) + ((i7 & 32) != 0 ? 85 : 0);
                        i6 = (i7 & 4) == 0 ? 0 : 43;
                    } else {
                        i2 = ((i7 & 1) != 0 ? 43 : 0) + 127 + ((i7 & 16) != 0 ? 85 : 0);
                        i4 = ((i7 & 2) != 0 ? 43 : 0) + 127 + ((i7 & 32) != 0 ? 85 : 0);
                        i6 = ((i7 & 4) == 0 ? 0 : 43) + 127;
                    }
                } else {
                    i2 = ((i7 & 1) != 0 ? 85 : 0) + ((i7 & 16) != 0 ? 170 : 0);
                    int i14 = ((i7 & 2) != 0 ? 85 : 0) + ((i7 & 32) != 0 ? 170 : 0);
                    i3 = ((i7 & 4) == 0 ? 0 : 85) + ((i7 & 64) == 0 ? 0 : 170);
                    i4 = i14;
                    i5 = 127;
                }
                i5 = 255;
            }
            iArr3[i7] = (qd0.m8474(i2) << 16) | (i5 << 24) | (qd0.m8474(i4) << 8) | qd0.m8474(i3);
            i7++;
        }
        return jd0Var;
    }
}
