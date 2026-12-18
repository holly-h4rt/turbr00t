package i;

import org.jsoup.internal.StringUtil;
import org.jsoup.parser.HtmlTreeBuilder;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum iv0 extends qv0 {
    public iv0() {
        super("BeforeHtml", 1);
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        if (!u0Var.m9415()) {
            if (u0Var.m9418()) {
                htmlTreeBuilder.m11155((mn2) u0Var);
            } else if (qv0.m8699(u0Var)) {
                htmlTreeBuilder.m11161((ln2) u0Var, false);
            } else {
                boolean m9413 = u0Var.m9413();
                jv0 jv0Var = qv0.f12531;
                if (m9413) {
                    qn2 qn2Var = (qn2) u0Var;
                    if (qn2Var.m8851().equals("html")) {
                        htmlTreeBuilder.m11154(qn2Var);
                        htmlTreeBuilder.f18590 = jv0Var;
                    }
                }
                if ((u0Var.m9412() && StringUtil.inSorted(((pn2) u0Var).m8851(), bd3.f3187)) || !u0Var.m9412()) {
                    htmlTreeBuilder.m8901("html");
                    htmlTreeBuilder.f18590 = jv0Var;
                    return htmlTreeBuilder.mo8899(u0Var);
                }
            }
            return true;
        }
        htmlTreeBuilder.m11135(this);
        return false;
    }
}
