package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class l61 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f8819;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f8820;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f8821;

    public final String toString() {
        char c;
        StringBuilder sb = new StringBuilder(64);
        int i2 = this.f8820;
        if (i2 != 0) {
            if (i2 != 1) {
                sb.append('{');
                String mo6023 = mo6023();
                if (mo6023 != null) {
                    sb.append('\"');
                    int[] iArr = tp.f14216;
                    int length = iArr.length;
                    int length2 = mo6023.length();
                    while (r3 < length2) {
                        char charAt = mo6023.charAt(r3);
                        if (charAt < length && iArr[charAt] != 0) {
                            sb.append('\\');
                            int i3 = iArr[charAt];
                            if (i3 < 0) {
                                sb.append("u00");
                                char[] cArr = tp.f14220;
                                sb.append(cArr[charAt >> 4]);
                                charAt = cArr[charAt & 15];
                            } else {
                                charAt = (char) i3;
                            }
                        }
                        sb.append(charAt);
                        r3++;
                    }
                    sb.append('\"');
                } else {
                    sb.append('?');
                }
                c = '}';
            } else {
                sb.append('[');
                int i4 = this.f8819;
                sb.append(i4 >= 0 ? i4 : 0);
                c = ']';
            }
            sb.append(c);
        } else {
            sb.append("/");
        }
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String m6681() {
        int i2 = this.f8820;
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? "?" : "Object" : "Array" : "root";
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m6682() {
        return this.f8820 == 0;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m6683() {
        return this.f8820 == 1;
    }

    /* renamed from: ۦۖ۫ */
    public abstract String mo6023();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m6684() {
        return this.f8820 == 2;
    }
}
