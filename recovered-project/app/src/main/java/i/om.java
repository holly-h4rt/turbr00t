package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class om {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final /* synthetic */ int f10794 = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f10795;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final boolean f10796;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final boolean f10797;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean f10798;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f10799;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f10800;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int f10801;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final boolean f10802;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean f10803;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int f10804;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f10805;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean f10806;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f10807;

    static {
        hq hqVar = gd0.f6101;
        long m5528 = gd0.m5528(uv2.m9588(Integer.MAX_VALUE), id0.SECONDS);
        if (m5528 < 0) {
            jk.m6317(f30.m5270(m5528, "maxStale < 0: "));
        }
    }

    public om(boolean z, boolean z2, int i2, int i3, boolean z3, boolean z4, boolean z5, int i4, int i5, boolean z6, boolean z7, boolean z8, String str) {
        this.f10806 = z;
        this.f10805 = z2;
        this.f10807 = i2;
        this.f10800 = i3;
        this.f10798 = z3;
        this.f10799 = z4;
        this.f10803 = z5;
        this.f10804 = i4;
        this.f10801 = i5;
        this.f10802 = z6;
        this.f10796 = z7;
        this.f10797 = z8;
        this.f10795 = str;
    }

    public final String toString() {
        String str = this.f10795;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f10806) {
            sb.append("no-cache, ");
        }
        if (this.f10805) {
            sb.append("no-store, ");
        }
        int i2 = this.f10807;
        if (i2 != -1) {
            sb.append("max-age=");
            sb.append(i2);
            sb.append(", ");
        }
        int i3 = this.f10800;
        if (i3 != -1) {
            sb.append("s-maxage=");
            sb.append(i3);
            sb.append(", ");
        }
        if (this.f10798) {
            sb.append("private, ");
        }
        if (this.f10799) {
            sb.append("public, ");
        }
        if (this.f10803) {
            sb.append("must-revalidate, ");
        }
        int i4 = this.f10804;
        if (i4 != -1) {
            sb.append("max-stale=");
            sb.append(i4);
            sb.append(", ");
        }
        int i5 = this.f10801;
        if (i5 != -1) {
            sb.append("min-fresh=");
            sb.append(i5);
            sb.append(", ");
        }
        if (this.f10802) {
            sb.append("only-if-cached, ");
        }
        if (this.f10796) {
            sb.append("no-transform, ");
        }
        if (this.f10797) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length()).getClass();
        String sb2 = sb.toString();
        this.f10795 = sb2;
        return sb2;
    }
}
