package i;

import org.jsoup.internal.StringUtil;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum uu0 extends qv0 {
    public uu0() {
        super("InTableBody", 11);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m9549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        if (!htmlTreeBuilder.m11131(8, "tbody") && !htmlTreeBuilder.m11131(8, "thead") && !htmlTreeBuilder.m11131(8, "tfoot")) {
            htmlTreeBuilder.m11135(this);
            return false;
        }
        htmlTreeBuilder.m11145("tbody", "tfoot", "thead", "template");
        htmlTreeBuilder.m8900(htmlTreeBuilder.m8910().normalName());
        return htmlTreeBuilder.mo8899(u0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        if (org.jsoup.internal.StringUtil.inSorted(r0, i.bd3.O) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008d, code lost:
    
        if (org.jsoup.internal.StringUtil.inSorted(r2, i.bd3.f3208) != false) goto L25;
     */
    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        int i2 = hv0.f6863[((Token$TokenType) u0Var.f14322).ordinal()];
        ov0 ov0Var = qv0.f12546;
        if (i2 != 3) {
            if (i2 == 4) {
                String m8851 = ((pn2) u0Var).m8851();
                if (!StringUtil.inSorted(m8851, bd3.f3200)) {
                    if (!m8851.equals("table")) {
                    }
                    return m9549(u0Var, htmlTreeBuilder);
                }
                if (htmlTreeBuilder.m11131(8, m8851)) {
                    htmlTreeBuilder.m11145("tbody", "tfoot", "thead", "template");
                    htmlTreeBuilder.mo8906();
                    htmlTreeBuilder.f18590 = ov0Var;
                    return true;
                }
                htmlTreeBuilder.m11135(this);
                return false;
            }
            return ov0Var.mo3549(u0Var, htmlTreeBuilder);
        }
        qn2 qn2Var = (qn2) u0Var;
        String m88512 = qn2Var.m8851();
        if (m88512.equals("tr")) {
            htmlTreeBuilder.m11145("tbody", "tfoot", "thead", "template");
            htmlTreeBuilder.m11154(qn2Var);
            htmlTreeBuilder.f18590 = qv0.f12544;
            return true;
        }
        if (StringUtil.inSorted(m88512, bd3.f3213)) {
            htmlTreeBuilder.m11135(this);
            htmlTreeBuilder.m8901("tr");
            return htmlTreeBuilder.mo8899(qn2Var);
        }
    }
}
