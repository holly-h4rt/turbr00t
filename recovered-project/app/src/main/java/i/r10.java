package i;

import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r10 implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final r10 f12646;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f12649;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f12648 = 2;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final char[] f12647 = new char[32];

    static {
        String str;
        try {
            str = System.getProperty("line.separator");
        } catch (Throwable unused) {
            str = "\n";
        }
        f12646 = new r10(str);
    }

    public r10(String str) {
        int i2 = 0;
        for (int i3 = 0; i3 < 16; i3++) {
            "  ".getChars(0, 2, this.f12647, i2);
            i2 += 2;
        }
        this.f12649 = str;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8757(w51 w51Var, int i2) {
        w51Var.mo5814(this.f12649);
        if (i2 <= 0) {
            return;
        }
        int i3 = i2 * this.f12648;
        while (true) {
            char[] cArr = this.f12647;
            int length = cArr.length;
            if (i3 <= length) {
                w51Var.mo5812(cArr, i3);
                return;
            } else {
                w51Var.mo5812(cArr, length);
                i3 -= length;
            }
        }
    }
}
