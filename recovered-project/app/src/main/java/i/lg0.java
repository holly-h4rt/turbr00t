package i;

import acr.browser.lightning.view.Barcode;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lg0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Object f8967;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f8968;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean[] f8969;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int[] f8970;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f8971;

    public lg0(int i2, int i3) {
        if (i3 != 1) {
            this.f8970 = new int[Barcode.UPC_E];
            this.f8969 = new boolean[Barcode.UPC_E];
            this.f8971 = i2;
            this.f8967 = new byte[i2 << 10];
            return;
        }
        int i4 = 16;
        int max = Math.max(16, ((int) (Math.min(Math.max(i2, 16), 65536) / 0.65f)) + 1);
        while (i4 < max && i4 > 0) {
            i4 <<= 1;
        }
        this.f8970 = new int[i4];
        this.f8967 = new int[i4];
        this.f8969 = new boolean[i4];
        this.f8968 = Math.max(1, (int) (i4 * 0.65f));
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static int m6764(int i2) {
        int i3 = (i2 ^ (i2 >>> 16)) * 2146121005;
        int i4 = (i3 ^ (i3 >>> 15)) * (-2073254261);
        return i4 ^ (i4 >>> 16);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int m6765(int i2) {
        int i3;
        int length = this.f8970.length - 1;
        int m5544 = gg0.m5544(i2);
        while (true) {
            i3 = m5544 & length;
            if (!this.f8969[i3] || this.f8970[i3] == i2) {
                break;
            }
            m5544 = i3 + 1;
        }
        return i3;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int m6766(int i2) {
        int length = this.f8970.length - 1;
        int m6764 = m6764(i2);
        while (true) {
            int i3 = m6764 & length;
            if (!this.f8969[i3]) {
                return 0;
            }
            if (this.f8970[i3] == i2) {
                return ((int[]) this.f8967)[i3];
            }
            m6764 = i3 + 1;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m6767() {
        this.f8970 = null;
        this.f8967 = null;
        this.f8969 = null;
        this.f8971 = 0;
        this.f8968 = 0;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public void m6768(int i2) {
        int i3;
        boolean[] zArr;
        int length = this.f8970.length - 1;
        int m6764 = m6764(i2);
        while (true) {
            int i4 = m6764 & length;
            boolean[] zArr2 = this.f8969;
            if (!zArr2[i4]) {
                if (this.f8971 + 1 > this.f8968) {
                    int[] iArr = this.f8970;
                    int[] iArr2 = (int[]) this.f8967;
                    int length2 = iArr.length;
                    int i5 = length2 << 1;
                    if (i5 <= 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f8970 = new int[i5];
                    this.f8967 = new int[i5];
                    this.f8969 = new boolean[i5];
                    this.f8968 = Math.max(1, (int) (i5 * 0.65f));
                    this.f8971 = 0;
                    for (int i6 = 0; i6 < length2; i6++) {
                        if (zArr2[i6]) {
                            int i7 = iArr[i6];
                            int i8 = iArr2[i6];
                            int length3 = this.f8970.length - 1;
                            int m67642 = m6764(i7);
                            while (true) {
                                i3 = m67642 & length3;
                                zArr = this.f8969;
                                if (!zArr[i3]) {
                                    break;
                                } else {
                                    m67642 = i3 + 1;
                                }
                            }
                            zArr[i3] = true;
                            this.f8970[i3] = i7;
                            ((int[]) this.f8967)[i3] = i8;
                            this.f8971++;
                        }
                    }
                    int length4 = this.f8970.length - 1;
                    int m67643 = m6764(i2);
                    while (true) {
                        i4 = m67643 & length4;
                        zArr2 = this.f8969;
                        if (!zArr2[i4]) {
                            break;
                        } else {
                            m67643 = i4 + 1;
                        }
                    }
                }
                zArr2[i4] = true;
                this.f8970[i4] = i2;
                ((int[]) this.f8967)[i4] = 1;
                this.f8971++;
                return;
            }
            if (this.f8970[i4] == i2) {
                int[] iArr3 = (int[]) this.f8967;
                iArr3[i4] = iArr3[i4] + 1;
                return;
            }
            m6764 = i4 + 1;
        }
    }
}
