package i;

import org.jsoup.internal.StringUtil;
import org.jsoup.parser.HtmlTreeBuilder;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum yu0 extends qv0 {
    public yu0() {
        super("InSelectInTable", 15);
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        String[] strArr = bd3.f3199;
        if (!u0Var.m9413() || !StringUtil.inSorted(((qn2) u0Var).m8851(), strArr)) {
            if (u0Var.m9412()) {
                pn2 pn2Var = (pn2) u0Var;
                if (StringUtil.inSorted(pn2Var.m8851(), strArr)) {
                    htmlTreeBuilder.m11135(this);
                    if (!htmlTreeBuilder.m11131(8, pn2Var.m8851())) {
                        return false;
                    }
                }
            }
            return qv0.f12542.mo3549(u0Var, htmlTreeBuilder);
        }
        htmlTreeBuilder.m11135(this);
        htmlTreeBuilder.m11152("select");
        htmlTreeBuilder.m11162();
        return htmlTreeBuilder.mo8899(u0Var);
    }
}
