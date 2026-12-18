package i;

import org.jsoup.parser.HtmlTreeBuilder;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum fv0 extends qv0 {
    public fv0() {
        super("AfterAfterFrameset", 21);
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        if (u0Var.m9418()) {
            htmlTreeBuilder.m11156((mn2) u0Var, htmlTreeBuilder.f13070);
        } else {
            if (u0Var.m9415() || qv0.m8699(u0Var) || (u0Var.m9413() && ((qn2) u0Var).m8851().equals("html"))) {
                return qv0.f12526.mo3549(u0Var, htmlTreeBuilder);
            }
            if (!u0Var.m9416()) {
                if (u0Var.m9413() && ((qn2) u0Var).m8851().equals("noframes")) {
                    return qv0.f12530.mo3549(u0Var, htmlTreeBuilder);
                }
                htmlTreeBuilder.m11135(this);
                return false;
            }
        }
        return true;
    }
}
