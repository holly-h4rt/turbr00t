package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ak1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String[] f2768;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f2769;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final n42 f2767 = new n42("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final n42 f2766 = new n42(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    public ak1(String str, String str2, String str3, String[] strArr) {
        str.getClass();
        strArr.getClass();
        this.f2769 = str;
        this.f2768 = strArr;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ak1) && y21.m9980(((ak1) obj).f2769, this.f2769);
    }

    public final int hashCode() {
        return this.f2769.hashCode();
    }

    public final String toString() {
        return this.f2769;
    }
}
