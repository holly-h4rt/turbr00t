package i;

import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mn2 extends u0 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final fd1 f9719;

    public mn2() {
        super(Token$TokenType.Comment);
        this.f9719 = new fd1(17, false);
    }

    public final String toString() {
        return "<!--" + this.f9719.m5364() + "-->";
    }

    @Override // i.u0
    /* renamed from: ۦۖۘ */
    public final void mo6777() {
        this.f14320 = -1;
        this.f14321 = -1;
        this.f9719.m5363();
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m7304(char c) {
        this.f9719.m5367(c);
    }
}
