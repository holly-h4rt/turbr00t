package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class np extends op {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final np f10331 = new np("CharMatcher.ascii()", 0);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final np f10332 = new np("CharMatcher.none()", 1);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10333;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final String f10334;

    public np(String str, int i2) {
        this.f10333 = i2;
        this.f10334 = str;
    }

    public final String toString() {
        return this.f10334;
    }

    @Override // i.qk0
    /* renamed from: ۦۖۤ */
    public int mo7305(CharSequence charSequence) {
        if (this.f10333 != 1) {
            return super.mo7305(charSequence);
        }
        charSequence.getClass();
        return 0;
    }

    @Override // i.qk0
    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public int mo7560(CharSequence charSequence) {
        if (this.f10333 != 1) {
            return super.mo7560(charSequence);
        }
        charSequence.getClass();
        return -1;
    }

    @Override // i.qk0
    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public int mo7561(CharSequence charSequence, int i2) {
        if (this.f10333 != 1) {
            return super.mo7561(charSequence, i2);
        }
        y21.m9974(i2, charSequence.length());
        return -1;
    }

    @Override // i.qk0
    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public String mo7562(String str) {
        return this.f10333 != 1 ? super.mo7562(str) : str.toString();
    }

    @Override // i.qk0
    /* renamed from: ۦۘۦ */
    public boolean mo7306(CharSequence charSequence) {
        return this.f10333 != 1 ? super.mo7306(charSequence) : charSequence.length() == 0;
    }

    @Override // i.qk0
    /* renamed from: ۦۘۧ */
    public boolean mo7307(CharSequence charSequence) {
        if (this.f10333 != 1) {
            return super.mo7307(charSequence);
        }
        charSequence.getClass();
        return true;
    }

    @Override // i.qk0
    /* renamed from: ۦۘۨ */
    public final boolean mo7308(char c) {
        return this.f10333 == 0 && c <= 127;
    }
}
