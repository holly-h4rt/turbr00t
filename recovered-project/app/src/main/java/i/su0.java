package i;

import org.jsoup.internal.StringUtil;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Parser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum su0 extends qv0 {
    public su0() {
        super("InCaption", 9);
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        boolean m9412 = u0Var.m9412();
        ov0 ov0Var = qv0.f12546;
        if (m9412 && ((pn2) u0Var).m8851().equals("caption")) {
            if (htmlTreeBuilder.m11131(8, "caption")) {
                htmlTreeBuilder.m11139(false);
                if (!htmlTreeBuilder.m8908("caption", Parser.NamespaceHtml)) {
                    htmlTreeBuilder.m11135(this);
                }
                htmlTreeBuilder.m11152("caption");
                htmlTreeBuilder.m11144();
                htmlTreeBuilder.f18590 = ov0Var;
                return true;
            }
            htmlTreeBuilder.m11135(this);
            return false;
        }
        if ((u0Var.m9413() && StringUtil.inSorted(((qn2) u0Var).m8851(), bd3.f3206)) || (u0Var.m9412() && ((pn2) u0Var).m8851().equals("table"))) {
            if (htmlTreeBuilder.m11131(8, "caption")) {
                htmlTreeBuilder.m11139(false);
                if (!htmlTreeBuilder.m8908("caption", Parser.NamespaceHtml)) {
                    htmlTreeBuilder.m11135(this);
                }
                htmlTreeBuilder.m11152("caption");
                htmlTreeBuilder.m11144();
                htmlTreeBuilder.f18590 = ov0Var;
                ov0Var.mo3549(u0Var, htmlTreeBuilder);
                return true;
            }
        } else if (!u0Var.m9412() || !StringUtil.inSorted(((pn2) u0Var).m8851(), bd3.f3203)) {
            return qv0.f12526.mo3549(u0Var, htmlTreeBuilder);
        }
        htmlTreeBuilder.m11135(this);
        return false;
    }
}
