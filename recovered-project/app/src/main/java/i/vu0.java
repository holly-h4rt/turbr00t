package i;

import org.jsoup.internal.StringUtil;
import org.jsoup.parser.HtmlTreeBuilder;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum vu0 extends qv0 {
    public vu0() {
        super("InRow", 12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (r10.m11131(8, "tr") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r10.m11131(8, "tr") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0097, code lost:
    
        if (org.jsoup.internal.StringUtil.inSorted(r0, i.bd3.f3201) != false) goto L34;
     */
    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        boolean m9413 = u0Var.m9413();
        ov0 ov0Var = qv0.f12546;
        uu0 uu0Var = qv0.f12540;
        if (m9413) {
            qn2 qn2Var = (qn2) u0Var;
            String m8851 = qn2Var.m8851();
            if (!StringUtil.inSorted(m8851, bd3.f3213)) {
                if (StringUtil.inSorted(m8851, bd3.f3209)) {
                }
                return ov0Var.mo3549(u0Var, htmlTreeBuilder);
            }
            htmlTreeBuilder.O();
            htmlTreeBuilder.m11154(qn2Var);
            htmlTreeBuilder.f18590 = qv0.f12545;
            htmlTreeBuilder.f18593.add(null);
            return true;
        }
        if (u0Var.m9412()) {
            String m88512 = ((pn2) u0Var).m8851();
            if (m88512.equals("tr")) {
                if (htmlTreeBuilder.m11131(8, m88512)) {
                    htmlTreeBuilder.O();
                    htmlTreeBuilder.mo8906();
                    htmlTreeBuilder.f18590 = uu0Var;
                    return true;
                }
            } else if (!m88512.equals("table")) {
                if (StringUtil.inSorted(m88512, bd3.f3178)) {
                    if (htmlTreeBuilder.m11131(8, m88512)) {
                        if (!htmlTreeBuilder.m11131(8, "tr")) {
                            return false;
                        }
                        htmlTreeBuilder.O();
                        htmlTreeBuilder.mo8906();
                        htmlTreeBuilder.f18590 = uu0Var;
                        return htmlTreeBuilder.mo8899(u0Var);
                    }
                }
            }
            htmlTreeBuilder.m11135(this);
            return false;
        }
        return ov0Var.mo3549(u0Var, htmlTreeBuilder);
    }
}
