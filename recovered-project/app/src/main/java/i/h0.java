package i;

import acr.browser.lightning.view.Barcode;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class h0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final byte[] f6401;

    static {
        byte[] bArr = new byte[Barcode.QR_CODE];
        f6401 = bArr;
        Arrays.fill(bArr, (byte) -1);
        for (char c = '0'; c <= '9'; c = (char) (c + 1)) {
            f6401[c] = (byte) (c - '0');
        }
        for (char c2 = 'A'; c2 <= 'F'; c2 = (char) (c2 + 1)) {
            f6401[c2] = (byte) (c2 - '7');
        }
        for (char c3 = 'a'; c3 <= 'f'; c3 = (char) (c3 + 1)) {
            f6401[c3] = (byte) (c3 - 'W');
        }
        for (char c4 = '.'; c4 <= '.'; c4 = (char) (c4 + 1)) {
            f6401[c4] = -4;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m5706(char c) {
        if (c < 128) {
            return f6401[c];
        }
        return -1;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static char m5707(CharSequence charSequence, int i2, int i3) {
        if (i2 < i3) {
            return charSequence.charAt(i2);
        }
        return (char) 0;
    }
}
