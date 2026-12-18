package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum o61 {
    f10580("NOT_AVAILABLE", null),
    f10581("START_OBJECT", "{"),
    f10575("END_OBJECT", "}"),
    f10573("START_ARRAY", "["),
    f10574("END_ARRAY", "]"),
    f10578("FIELD_NAME", null),
    f10579("VALUE_EMBEDDED_OBJECT", null),
    f10576("VALUE_STRING", null),
    O("VALUE_NUMBER_INT", null),
    f10577("VALUE_NUMBER_FLOAT", null),
    f10571("VALUE_TRUE", "true"),
    f10572("VALUE_FALSE", "false"),
    f10569("VALUE_NULL", "null");


    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final boolean f10582;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean f10583;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final boolean f10584;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f10585;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final char[] f10586;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f10587;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final byte[] f10588;

    o61(String str, String str2) {
        boolean z = false;
        if (str2 == null) {
            this.f10585 = null;
            this.f10586 = null;
            this.f10588 = null;
        } else {
            this.f10585 = str2;
            char[] charArray = str2.toCharArray();
            this.f10586 = charArray;
            int length = charArray.length;
            this.f10588 = new byte[length];
            for (int i2 = 0; i2 < length; i2++) {
                this.f10588[i2] = (byte) this.f10586[i2];
            }
        }
        this.f10587 = r4;
        boolean z2 = r4 == 1 || r4 == 3;
        this.f10582 = z2;
        boolean z3 = r4 == 2 || r4 == 4;
        this.f10583 = z3;
        if (!z2 && !z3 && r4 != 5 && r4 != -1) {
            z = true;
        }
        this.f10584 = z;
    }
}
