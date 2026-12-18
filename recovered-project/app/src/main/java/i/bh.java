package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bh {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final byte[] f3258 = new byte[1792];

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public char f3259;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f3260;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final CharSequence f3261;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f3262;

    static {
        for (int i2 = 0; i2 < 1792; i2++) {
            f3258[i2] = Character.getDirectionality(i2);
        }
    }

    public bh(CharSequence charSequence) {
        this.f3261 = charSequence;
        this.f3260 = charSequence.length();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final byte m3789() {
        int i2 = this.f3262 - 1;
        CharSequence charSequence = this.f3261;
        char charAt = charSequence.charAt(i2);
        this.f3259 = charAt;
        boolean isLowSurrogate = Character.isLowSurrogate(charAt);
        int i3 = this.f3262;
        if (isLowSurrogate) {
            int codePointBefore = Character.codePointBefore(charSequence, i3);
            this.f3262 -= Character.charCount(codePointBefore);
            return Character.getDirectionality(codePointBefore);
        }
        this.f3262 = i3 - 1;
        char c = this.f3259;
        return c < 1792 ? f3258[c] : Character.getDirectionality(c);
    }
}
