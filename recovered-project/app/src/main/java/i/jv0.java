package i;

import org.jsoup.internal.StringUtil;
import org.jsoup.parser.HtmlTreeBuilder;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum jv0 extends qv0 {
    public jv0() {
        super("BeforeHead", 2);
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        if (qv0.m8699(u0Var)) {
            htmlTreeBuilder.m11161((ln2) u0Var, false);
        } else {
            if (!u0Var.m9418()) {
                if (!u0Var.m9415()) {
                    if (u0Var.m9413() && ((qn2) u0Var).m8851().equals("html")) {
                        return qv0.f12526.mo3549(u0Var, htmlTreeBuilder);
                    }
                    if (u0Var.m9413()) {
                        qn2 qn2Var = (qn2) u0Var;
                        if (qn2Var.m8851().equals("head")) {
                            htmlTreeBuilder.f18589 = htmlTreeBuilder.m11154(qn2Var);
                            htmlTreeBuilder.f18590 = qv0.f12530;
                        }
                    }
                    if ((u0Var.m9412() && StringUtil.inSorted(((pn2) u0Var).m8851(), bd3.f3187)) || !u0Var.m9412()) {
                        htmlTreeBuilder.m8901("head");
                        return htmlTreeBuilder.mo8899(u0Var);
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
