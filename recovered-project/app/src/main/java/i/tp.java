package i;

import acr.browser.lightning.view.Barcode;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class tp {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final int[] f14211;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final int[] f14212;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final int[] f14213;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final int[] f14215;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final int[] f14216;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final int[] f14217;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final int[] f14218;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final char[] f14220 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final char[] f14219 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final byte[] f14221 = new byte[16];

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final byte[] f14214 = new byte[16];

    static {
        for (int i2 = 0; i2 < 16; i2++) {
            f14221[i2] = (byte) f14220[i2];
            f14214[i2] = (byte) f14219[i2];
        }
        int[] iArr = new int[Barcode.QR_CODE];
        for (int i3 = 0; i3 < 32; i3++) {
            iArr[i3] = -1;
        }
        iArr[34] = 1;
        iArr[92] = 1;
        f14212 = iArr;
        int[] iArr2 = new int[Barcode.QR_CODE];
        System.arraycopy(iArr, 0, iArr2, 0, Barcode.QR_CODE);
        for (int i4 = 128; i4 < 256; i4++) {
            iArr2[i4] = (i4 & 224) == 192 ? 2 : (i4 & 240) == 224 ? 3 : (i4 & 248) == 240 ? 4 : -1;
        }
        f14213 = iArr2;
        int[] iArr3 = new int[Barcode.QR_CODE];
        Arrays.fill(iArr3, -1);
        for (int i5 = 33; i5 < 256; i5++) {
            if (Character.isJavaIdentifierPart((char) i5)) {
                iArr3[i5] = 0;
            }
        }
        iArr3[64] = 0;
        iArr3[35] = 0;
        iArr3[42] = 0;
        iArr3[45] = 0;
        iArr3[43] = 0;
        f14217 = iArr3;
        int[] iArr4 = new int[Barcode.QR_CODE];
        System.arraycopy(iArr3, 0, iArr4, 0, Barcode.QR_CODE);
        Arrays.fill(iArr4, 128, 128, 0);
        f14218 = iArr4;
        int[] iArr5 = new int[Barcode.QR_CODE];
        int[] iArr6 = f14213;
        System.arraycopy(iArr6, 128, iArr5, 128, 128);
        Arrays.fill(iArr5, 0, 32, -1);
        iArr5[9] = 0;
        iArr5[10] = 10;
        iArr5[13] = 13;
        iArr5[42] = 42;
        f14215 = iArr5;
        int[] iArr7 = new int[Barcode.QR_CODE];
        System.arraycopy(iArr6, 128, iArr7, 128, 128);
        Arrays.fill(iArr7, 0, 32, -1);
        iArr7[32] = 1;
        iArr7[9] = 1;
        iArr7[10] = 10;
        iArr7[13] = 13;
        iArr7[47] = 47;
        iArr7[35] = 35;
        int[] iArr8 = new int[128];
        for (int i6 = 0; i6 < 32; i6++) {
            iArr8[i6] = -1;
        }
        iArr8[34] = 34;
        iArr8[92] = 92;
        iArr8[8] = 98;
        iArr8[9] = 116;
        iArr8[12] = 102;
        iArr8[10] = 110;
        iArr8[13] = 114;
        f14216 = iArr8;
        int[] iArr9 = new int[Barcode.QR_CODE];
        f14211 = iArr9;
        Arrays.fill(iArr9, -1);
        for (int i7 = 0; i7 < 10; i7++) {
            f14211[i7 + 48] = i7;
        }
        for (int i8 = 0; i8 < 6; i8++) {
            int[] iArr10 = f14211;
            int i9 = i8 + 10;
            iArr10[i8 + 97] = i9;
            iArr10[i8 + 65] = i9;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int[] m9371(int i2) {
        int[] iArr = f14216;
        if (i2 == 34) {
            return iArr;
        }
        int[][] iArr2 = sp.f13573.f13574;
        int[] iArr3 = iArr2[i2];
        if (iArr3 != null) {
            return iArr3;
        }
        int[] copyOf = Arrays.copyOf(iArr, 128);
        if (copyOf[i2] == 0) {
            copyOf[i2] = -1;
        }
        iArr2[i2] = copyOf;
        return copyOf;
    }
}
