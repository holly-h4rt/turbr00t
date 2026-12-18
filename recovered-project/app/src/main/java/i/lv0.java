package i;

import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Element;
import org.jsoup.parser.HtmlTreeBuilder;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum lv0 extends qv0 {
    public lv0() {
        super("AfterHead", 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0084, code lost:
    
        if (r5.equals("head") != false) goto L38;
     */
    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        if (qv0.m8699(u0Var)) {
            htmlTreeBuilder.m11161((ln2) u0Var, false);
            return true;
        }
        if (u0Var.m9418()) {
            htmlTreeBuilder.m11155((mn2) u0Var);
            return true;
        }
        if (u0Var.m9415()) {
            htmlTreeBuilder.m11135(this);
            return true;
        }
        boolean m9413 = u0Var.m9413();
        kv0 kv0Var = qv0.f12530;
        if (!m9413) {
            if (u0Var.m9412()) {
                String m8851 = ((pn2) u0Var).m8851();
                if (!StringUtil.inSorted(m8851, bd3.f3186)) {
                    if (m8851.equals("template")) {
                        kv0Var.mo3549(u0Var, htmlTreeBuilder);
                        return true;
                    }
                    htmlTreeBuilder.m11135(this);
                    return false;
                }
            }
            htmlTreeBuilder.m8901("body");
            htmlTreeBuilder.f18594 = true;
            htmlTreeBuilder.mo8899(u0Var);
            return true;
        }
        qn2 qn2Var = (qn2) u0Var;
        String m88512 = qn2Var.m8851();
        boolean equals = m88512.equals("html");
        mv0 mv0Var = qv0.f12526;
        if (equals) {
            return mv0Var.mo3549(u0Var, htmlTreeBuilder);
        }
        if (m88512.equals("body")) {
            htmlTreeBuilder.m11154(qn2Var);
            htmlTreeBuilder.f18594 = false;
            htmlTreeBuilder.f18590 = mv0Var;
            return true;
        }
        if (m88512.equals("frameset")) {
            htmlTreeBuilder.m11154(qn2Var);
            htmlTreeBuilder.f18590 = qv0.f12536;
            return true;
        }
        if (StringUtil.inSorted(m88512, bd3.f3191)) {
            htmlTreeBuilder.m11135(this);
            Element element = htmlTreeBuilder.f18589;
            htmlTreeBuilder.f13068.add(element);
            htmlTreeBuilder.m8903(element);
            kv0Var.mo3549(u0Var, htmlTreeBuilder);
            htmlTreeBuilder.m11147(element);
            return true;
        }
    }
}
