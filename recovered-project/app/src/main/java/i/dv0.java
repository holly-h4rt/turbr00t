package i;

import org.jsoup.parser.HtmlTreeBuilder;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum dv0 extends qv0 {
    public dv0() {
        super("AfterFrameset", 19);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
    
        if (r4.m9416() != false) goto L27;
     */
    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        if (qv0.m8699(u0Var)) {
            htmlTreeBuilder.m11161((ln2) u0Var, false);
        } else {
            if (!u0Var.m9418()) {
                if (!u0Var.m9415()) {
                    if (u0Var.m9413() && ((qn2) u0Var).m8851().equals("html")) {
                        return qv0.f12526.mo3549(u0Var, htmlTreeBuilder);
                    }
                    if (u0Var.m9412() && ((pn2) u0Var).m8851().equals("html")) {
                        htmlTreeBuilder.f18590 = qv0.f12537;
                    } else if (u0Var.m9413() && ((qn2) u0Var).m8851().equals("noframes")) {
                        return qv0.f12530.mo3549(u0Var, htmlTreeBuilder);
                    }
                }
                htmlTreeBuilder.m11135(this);
                return false;
            }
            htmlTreeBuilder.m11155((mn2) u0Var);
        }
        return true;
    }
}
