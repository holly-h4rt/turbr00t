package i;

import org.jsoup.internal.StringUtil;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Parser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum wu0 extends qv0 {
    public wu0() {
        super("InCell", 13);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r9.m11131(8, "td") != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0090, code lost:
    
        r9.m8900("th");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008c, code lost:
    
        r9.m8900("td");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008a, code lost:
    
        if (r9.m11131(8, "td") != false) goto L33;
     */
    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        boolean m9412 = u0Var.m9412();
        mv0 mv0Var = qv0.f12526;
        if (!m9412) {
            if (u0Var.m9413() && StringUtil.inSorted(((qn2) u0Var).m8851(), bd3.f3206)) {
                if (htmlTreeBuilder.m11131(8, "td") || htmlTreeBuilder.m11131(8, "th")) {
                }
                htmlTreeBuilder.m11135(this);
                return false;
            }
            return mv0Var.mo3549(u0Var, htmlTreeBuilder);
        }
        String m8851 = ((pn2) u0Var).m8851();
        if (!StringUtil.inSorted(m8851, bd3.f3213)) {
            if (!StringUtil.inSorted(m8851, bd3.f3207)) {
                if (StringUtil.inSorted(m8851, bd3.f3205)) {
                    if (htmlTreeBuilder.m11131(8, m8851)) {
                    }
                }
                return mv0Var.mo3549(u0Var, htmlTreeBuilder);
            }
            htmlTreeBuilder.m11135(this);
            return false;
        }
        boolean m11131 = htmlTreeBuilder.m11131(8, m8851);
        vu0 vu0Var = qv0.f12544;
        if (!m11131) {
            htmlTreeBuilder.m11135(this);
            htmlTreeBuilder.f18590 = vu0Var;
            return false;
        }
        htmlTreeBuilder.m11139(false);
        if (!htmlTreeBuilder.m8908(m8851, Parser.NamespaceHtml)) {
            htmlTreeBuilder.m11135(this);
        }
        htmlTreeBuilder.m11152(m8851);
        htmlTreeBuilder.m11144();
        htmlTreeBuilder.f18590 = vu0Var;
        return true;
        return htmlTreeBuilder.mo8899(u0Var);
    }
}
