package i;

import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ln2 extends u0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final String f9060 = String.valueOf((char) 0);

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final fd1 f9061;

    public ln2() {
        super(Token$TokenType.Character);
        this.f9061 = new fd1(17, false);
    }

    public ln2(ln2 ln2Var) {
        super(Token$TokenType.Character);
        fd1 fd1Var = new fd1(17, false);
        this.f9061 = fd1Var;
        this.f14320 = ln2Var.f14320;
        this.f14321 = ln2Var.f14321;
        String m5364 = ln2Var.f9061.m5364();
        fd1Var.m5363();
        fd1Var.f5530 = m5364;
    }

    public String toString() {
        return this.f9061.m5364();
    }

    @Override // i.u0
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void mo6777() {
        this.f14320 = -1;
        this.f14321 = -1;
        this.f9061.m5363();
    }
}
