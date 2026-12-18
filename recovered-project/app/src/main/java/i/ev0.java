package i;

import org.jsoup.parser.HtmlTreeBuilder;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum ev0 extends qv0 {
    public ev0() {
        super("AfterAfterBody", 20);
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        if (u0Var.m9418()) {
            htmlTreeBuilder.m11156((mn2) u0Var, htmlTreeBuilder.f13070);
        } else {
            boolean m9415 = u0Var.m9415();
            mv0 mv0Var = qv0.f12526;
            if (m9415 || (u0Var.m9413() && ((qn2) u0Var).m8851().equals("html"))) {
                return mv0Var.mo3549(u0Var, htmlTreeBuilder);
            }
            if (qv0.m8699(u0Var)) {
                htmlTreeBuilder.m11160((ln2) u0Var, htmlTreeBuilder.f13070);
            } else if (!u0Var.m9416()) {
                htmlTreeBuilder.m11135(this);
                if (!htmlTreeBuilder.m11149("body")) {
                    htmlTreeBuilder.f13068.add(htmlTreeBuilder.f13070.body());
                }
                htmlTreeBuilder.f18590 = mv0Var;
                return htmlTreeBuilder.mo8899(u0Var);
            }
        }
        return true;
    }
}
