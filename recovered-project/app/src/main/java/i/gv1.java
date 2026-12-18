package i;

import acr.browser.lightning.view.Barcode;
import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gv1 {

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public boolean f6337;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f6338;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f6339;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public byte[] f6340;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f6343;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f6344;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final xj2 f6345;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f6346;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int[] f6347;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f6341 = -1;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f6342 = -1;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public long f6336 = -1;

    public gv1(ArrayList arrayList, xj2 xj2Var) {
        this.f6346 = arrayList;
        this.f6345 = xj2Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m5702(gv1 gv1Var, byte[] bArr, int i2, int i3, int i4, long j) {
        int[] iArr;
        int i5;
        int i6;
        double d;
        double d2;
        double d3;
        double d4;
        byte[] bArr2;
        int i7;
        byte[] bArr3;
        int[] iArr2;
        Bitmap m5941;
        xj2 xj2Var = gv1Var.f6345;
        ArrayList arrayList = gv1Var.f6346;
        int i8 = 128;
        if (i2 == 128) {
            byte[] bArr4 = gv1Var.f6340;
            if (bArr4 == null || (iArr = gv1Var.f6347) == null || (i5 = gv1Var.f6338) <= 0 || (i6 = gv1Var.f6339) <= 0) {
                return;
            }
            Bitmap m59412 = hv1.m5941(bArr4, i5, i6, iArr, xj2Var);
            if (m59412 != null) {
                gv1Var.f6337 = true;
                long j2 = gv1Var.f6336;
                arrayList.add(hv1.m5940(j2 >= 0 ? j2 : 0L, 2147483647L, m59412, gv1Var.f6343, gv1Var.f6344, gv1Var.f6341, gv1Var.f6342));
            }
            gv1Var.f6340 = null;
            return;
        }
        int i9 = 0;
        byte b = 255;
        switch (i2) {
            case 20:
                if (gv1Var.f6347 == null) {
                    gv1Var.f6347 = new int[Barcode.QR_CODE];
                }
                int i10 = i3 + 2;
                while (true) {
                    int i11 = i10 + 4;
                    if (i11 >= i3 + i4) {
                        return;
                    }
                    int i12 = bArr[i10] & b;
                    int i13 = bArr[i10 + 1] & b;
                    int i14 = bArr[i10 + 2] & b;
                    int i15 = bArr[i10 + 3] & b;
                    int i16 = bArr[i11] & b;
                    int[] iArr3 = gv1Var.f6347;
                    int i17 = gv1Var.f6344;
                    int i18 = i8;
                    double d5 = (i13 - 16) * 1.16438356d;
                    if (((i17 <= 0 || i17 > 576) ? 1 : i9) != 0) {
                        d = 1.79274107d;
                        d2 = 0.21324861d;
                        d3 = 0.53290933d;
                        d4 = 2.11240179d;
                    } else {
                        d = 1.59602678d;
                        d2 = 0.39176229d;
                        d3 = 0.81296765d;
                        d4 = 2.01723214d;
                    }
                    double d6 = i14 - i18;
                    int min = Math.min(255, Math.max(i9, (int) Math.round((d * d6) + d5)));
                    double d7 = i15 - 128;
                    iArr3[i12] = (min << 16) | (i16 << 24) | (Math.min(255, Math.max(0, (int) Math.round((d5 - (d2 * d7)) - (d3 * d6)))) << 8) | Math.min(255, Math.max(0, (int) Math.round((d4 * d7) + d5)));
                    i10 += 5;
                    i9 = 0;
                    b = 255;
                    i8 = 128;
                }
                break;
            case 21:
                if (i4 >= 4) {
                    if ((bArr[i3 + 3] & 128) == 0) {
                        int i19 = 4 + i3;
                        int i20 = i4 - 4;
                        if (i20 <= 0 || (bArr2 = gv1Var.f6340) == null) {
                            return;
                        }
                        int length = bArr2.length;
                        byte[] bArr5 = new byte[length + i20];
                        System.arraycopy(bArr2, 0, bArr5, 0, length);
                        System.arraycopy(bArr, i19, bArr5, gv1Var.f6340.length, i20);
                        gv1Var.f6340 = bArr5;
                        return;
                    }
                    if (i4 >= 11) {
                        int i21 = ((((bArr[i3 + 4] & 255) << 16) | ((bArr[i3 + 5] & 255) << 8)) | (bArr[i3 + 6] & 255)) - 4;
                        gv1Var.f6338 = hv1.m5938(i3 + 7, bArr);
                        int m5938 = hv1.m5938(i3 + 9, bArr);
                        gv1Var.f6339 = m5938;
                        if (!qe3.m8510(gv1Var.f6338, m5938) || i21 < 0) {
                            gv1Var.f6340 = null;
                            gv1Var.f6338 = 0;
                            gv1Var.f6339 = 0;
                            return;
                        }
                        int i22 = i3 + 11;
                        int i23 = i4 - 11;
                        if (i23 > 0) {
                            byte[] bArr6 = new byte[i23];
                            gv1Var.f6340 = bArr6;
                            System.arraycopy(bArr, i22, bArr6, 0, i23);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                if (i4 >= 11) {
                    int i24 = (bArr[i3 + 7] & 255) >> 6;
                    int i25 = bArr[i3 + 10] & 255;
                    if (i24 != 0) {
                        if (gv1Var.f6337 && (bArr3 = gv1Var.f6340) != null && (iArr2 = gv1Var.f6347) != null && (m5941 = hv1.m5941(bArr3, gv1Var.f6338, gv1Var.f6339, iArr2, xj2Var)) != null) {
                            long j3 = gv1Var.f6336;
                            arrayList.add(hv1.m5940(j3, j > j3 ? j : 2147483647L, m5941, gv1Var.f6343, gv1Var.f6344, gv1Var.f6341, gv1Var.f6342));
                        }
                        gv1Var.f6337 = false;
                        gv1Var.f6347 = null;
                        gv1Var.f6340 = null;
                        gv1Var.f6338 = 0;
                        gv1Var.f6339 = 0;
                        gv1Var.f6341 = -1;
                        gv1Var.f6342 = -1;
                    }
                    gv1Var.f6336 = j;
                    gv1Var.f6343 = hv1.m5938(i3, bArr);
                    gv1Var.f6344 = hv1.m5938(i3 + 2, bArr);
                    if (i25 == 0) {
                        if (!gv1Var.f6337 || arrayList.isEmpty()) {
                            return;
                        }
                        cj0 cj0Var = (cj0) vs1.m9742(1, arrayList);
                        arrayList.set(arrayList.size() - 1, new cj0(cj0Var.f3744, j, cj0Var.f3745));
                        gv1Var.f6337 = false;
                        return;
                    }
                    if (i4 >= 19) {
                        gv1Var.f6341 = hv1.m5938(i3 + 15, bArr);
                        int m59382 = hv1.m5938(i3 + 17, bArr);
                        gv1Var.f6342 = m59382;
                        int i26 = gv1Var.f6343;
                        if (i26 <= 0 || (i7 = gv1Var.f6344) <= 0 || gv1Var.f6341 >= i26 || m59382 >= i7) {
                            gv1Var.f6341 = 0;
                            gv1Var.f6342 = 0;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }
}
