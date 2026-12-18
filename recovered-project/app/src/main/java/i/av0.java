package i;

import org.jsoup.nodes.Element;
import org.jsoup.parser.HtmlTreeBuilder;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum av0 extends qv0 {
    public av0() {
        super("AfterBody", 17);
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        Element m11132 = htmlTreeBuilder.m11132("html");
        boolean m8699 = qv0.m8699(u0Var);
        mv0 mv0Var = qv0.f12526;
        if (m8699) {
            if (m11132 != null) {
                htmlTreeBuilder.m11160((ln2) u0Var, m11132);
            } else {
                mv0Var.mo3549(u0Var, htmlTreeBuilder);
            }
        } else {
            if (!u0Var.m9418()) {
                if (!u0Var.m9415()) {
                    if (u0Var.m9413() && ((qn2) u0Var).m8851().equals("html")) {
                        return mv0Var.mo3549(u0Var, htmlTreeBuilder);
                    }
                    if (u0Var.m9412() && ((pn2) u0Var).m8851().equals("html")) {
                        if (!htmlTreeBuilder.f18595) {
                            if (m11132 != null) {
                                htmlTreeBuilder.m8918(m11132, false);
                            }
                            htmlTreeBuilder.f18590 = qv0.f12534;
                        }
                    } else if (!u0Var.m9416()) {
                        htmlTreeBuilder.m11135(this);
                        if (!htmlTreeBuilder.m11149("body")) {
                            htmlTreeBuilder.f13068.add(htmlTreeBuilder.f13070.body());
                        }
                        htmlTreeBuilder.f18590 = mv0Var;
                        return htmlTreeBuilder.mo8899(u0Var);
                    }
                }
                htmlTreeBuilder.m11135(this);
                return false;
            }
            mn2 mn2Var = (mn2) u0Var;
            if (m11132 != null) {
                htmlTreeBuilder.m11156(mn2Var, m11132);
            } else {
                htmlTreeBuilder.m11155(mn2Var);
            }
        }
        return true;
    }
}
