package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pp extends op {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final char f11772;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final char f11773;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final /* synthetic */ int f11774;

    public pp(char c, char c2, int i2) {
        this.f11774 = i2;
        if (i2 != 1) {
            y21.m9975(c2 >= c);
        }
        this.f11772 = c;
        this.f11773 = c2;
    }

    public final String toString() {
        StringBuilder sb;
        String str;
        int i2 = this.f11774;
        char c = this.f11773;
        char c2 = this.f11772;
        if (i2 != 0) {
            sb = new StringBuilder("CharMatcher.anyOf(\"");
            sb.append(qk0.m8565(c2));
            sb.append(qk0.m8565(c));
            str = "\")";
        } else {
            sb = new StringBuilder("CharMatcher.inRange('");
            sb.append(qk0.m8565(c2));
            sb.append("', '");
            sb.append(qk0.m8565(c));
            str = "')";
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // i.qk0
    /* renamed from: ۦۘۨ */
    public final boolean mo7308(char c) {
        int i2 = this.f11774;
        char c2 = this.f11772;
        if (i2 != 0) {
            if (c != c2 && c != this.f11773) {
                return false;
            }
        } else if (c2 > c || c > this.f11773) {
            return false;
        }
        return true;
    }
}
