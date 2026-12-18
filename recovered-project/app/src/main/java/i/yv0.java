package i;

import acr.browser.lightning.view.Barcode;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class yv0 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final String[] f16994;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final String[] f16995;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final xl f16996;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final String[] f16997;

    static {
        String[] strArr;
        xl xlVar = xl.f16322;
        f16996 = p12.m8025("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f16995 = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f16997 = new String[64];
        String[] strArr2 = new String[Barcode.QR_CODE];
        for (int i2 = 0; i2 < 256; i2++) {
            String binaryString = Integer.toBinaryString(i2);
            binaryString.getClass();
            String replace = ve3.m9665("%8s", binaryString).replace(' ', '0');
            replace.getClass();
            strArr2[i2] = replace;
        }
        f16994 = strArr2;
        String[] strArr3 = f16997;
        strArr3[0] = "";
        strArr3[1] = "END_STREAM";
        int[] iArr = {1};
        strArr3[8] = "PADDED";
        int i3 = iArr[0];
        strArr3[i3 | 8] = vs1.m9757(new StringBuilder(), strArr3[i3], "|PADDED");
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        int i4 = 0;
        while (true) {
            strArr = f16997;
            if (i4 >= 3) {
                break;
            }
            int i5 = iArr2[i4];
            int i6 = iArr[0];
            int i7 = i6 | i5;
            strArr[i7] = strArr[i6] + '|' + strArr[i5];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr[i6]);
            sb.append('|');
            strArr[i7 | 8] = vs1.m9757(sb, strArr[i5], "|PADDED");
            i4++;
        }
        int length = strArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            String[] strArr4 = f16997;
            if (strArr4[i8] == null) {
                strArr4[i8] = f16994[i8];
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static String m10222(int i2, int i3, int i4, int i5, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        String m10223 = m10223(i4);
        if (i5 == 0) {
            str = "";
        } else {
            String[] strArr = f16994;
            if (i4 != 2 && i4 != 3) {
                if (i4 == 4 || i4 == 6) {
                    str = i5 == 1 ? "ACK" : strArr[i5];
                } else if (i4 != 7 && i4 != 8) {
                    String[] strArr2 = f16997;
                    if (i5 < strArr2.length) {
                        str2 = strArr2[i5];
                        str2.getClass();
                    } else {
                        str2 = strArr[i5];
                    }
                    if (i4 == 5 && (i5 & 4) != 0) {
                        str3 = "HEADERS";
                        str4 = "PUSH_PROMISE";
                    } else if (i4 != 0 || (i5 & 32) == 0) {
                        str = str2;
                    } else {
                        str3 = "PRIORITY";
                        str4 = "COMPRESSED";
                    }
                    str = jj2.m6308(str2, str3, str4);
                }
            }
            str = strArr[i5];
        }
        return ve3.m9665("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i2), Integer.valueOf(i3), m10223, str);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m10223(int i2) {
        String[] strArr = f16995;
        return i2 < strArr.length ? strArr[i2] : ve3.m9665("0x%02x", Integer.valueOf(i2));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static String m10224(boolean z, int i2, int i3, long j) {
        return ve3.m9665("%s 0x%08x %5d %-13s %d", z ? "<<" : ">>", Integer.valueOf(i2), Integer.valueOf(i3), m10223(8), Long.valueOf(j));
    }
}
