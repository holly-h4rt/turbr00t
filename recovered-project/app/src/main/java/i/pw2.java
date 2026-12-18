package i;

import java.io.Writer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class pw2 extends Writer {
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static String m8272(int i2) {
        StringBuilder sb;
        String str;
        if (i2 > 1114111) {
            sb = new StringBuilder("Illegal character point (0x");
            sb.append(Integer.toHexString(i2));
            str = ") to output; max is 0x10FFFF as per RFC 4627";
        } else if (i2 >= 55296) {
            sb = i2 <= 56319 ? new StringBuilder("Unmatched first part of surrogate pair (0x") : new StringBuilder("Unmatched second part of surrogate pair (0x");
            sb.append(Integer.toHexString(i2));
            str = ")";
        } else {
            sb = new StringBuilder("Illegal character point (0x");
            sb.append(Integer.toHexString(i2));
            str = ") to output";
        }
        sb.append(str);
        return sb.toString();
    }
}
