package i;

import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nn2 extends u0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public String f10319;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final fd1 f10320;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final fd1 f10321;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final fd1 f10322;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f10323;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final fd1 f10324;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f10325;

    public nn2() {
        super(Token$TokenType.Doctype);
        this.f10322 = new fd1(17, false);
        this.f10319 = null;
        this.f10320 = new fd1(17, false);
        this.f10321 = new fd1(17, false);
        this.f10324 = new fd1(17, false);
        this.f10325 = false;
        this.f10323 = false;
    }

    public final String toString() {
        return "<!doctype " + this.f10322.m5364() + ">";
    }

    @Override // i.u0
    /* renamed from: ۦۖۘ */
    public final void mo6777() {
        this.f14320 = -1;
        this.f14321 = -1;
        this.f10322.m5363();
        this.f10319 = null;
        this.f10320.m5363();
        this.f10321.m5363();
        this.f10324.m5363();
        this.f10325 = false;
        this.f10323 = false;
    }
}
