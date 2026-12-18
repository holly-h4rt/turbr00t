package i;

import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Element;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum zu0 extends qv0 {
    public zu0() {
        super("InTemplate", 16);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0013. Please report as an issue. */
    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        qv0 qv0Var;
        int i2 = hv0.f6863[((Token$TokenType) u0Var.f14322).ordinal()];
        mv0 mv0Var = qv0.f12526;
        kv0 kv0Var = qv0.f12530;
        switch (i2) {
            case 1:
            case 2:
            case 5:
                mv0Var.mo3549(u0Var, htmlTreeBuilder);
                return true;
            case 3:
                String m8851 = ((qn2) u0Var).m8851();
                if (!StringUtil.inSorted(m8851, bd3.f3204)) {
                    if (StringUtil.inSorted(m8851, bd3.f3197)) {
                        htmlTreeBuilder.m11153();
                        qv0Var = qv0.f12546;
                    } else if (m8851.equals("col")) {
                        htmlTreeBuilder.m11153();
                        qv0Var = qv0.f12539;
                    } else if (m8851.equals("tr")) {
                        htmlTreeBuilder.m11153();
                        qv0Var = qv0.f12540;
                    } else {
                        if (!m8851.equals("td") && !m8851.equals("th")) {
                            htmlTreeBuilder.m11153();
                            htmlTreeBuilder.m11151(mv0Var);
                            htmlTreeBuilder.f18590 = mv0Var;
                            return htmlTreeBuilder.mo8899(u0Var);
                        }
                        htmlTreeBuilder.m11153();
                        qv0Var = qv0.f12544;
                    }
                    htmlTreeBuilder.m11151(qv0Var);
                    htmlTreeBuilder.f18590 = qv0Var;
                    return htmlTreeBuilder.mo8899(u0Var);
                }
                kv0Var.mo3549(u0Var, htmlTreeBuilder);
                return true;
            case 4:
                if (!((pn2) u0Var).m8851().equals("template")) {
                    htmlTreeBuilder.m11135(this);
                    return false;
                }
                kv0Var.mo3549(u0Var, htmlTreeBuilder);
                return true;
            case 6:
                Element m11132 = htmlTreeBuilder.m11132("template");
                if (m11132 == null || m11132 == htmlTreeBuilder.f18599) {
                    return true;
                }
                htmlTreeBuilder.m11135(this);
                htmlTreeBuilder.m11152("template");
                htmlTreeBuilder.m11144();
                htmlTreeBuilder.m11153();
                htmlTreeBuilder.m11162();
                if (htmlTreeBuilder.f18590 == qv0.f12543 || htmlTreeBuilder.f18591.size() >= 12) {
                    return true;
                }
                return htmlTreeBuilder.mo8899(u0Var);
            default:
                Validate.wtf("Unexpected state: " + ((Token$TokenType) u0Var.f14322));
                return true;
        }
    }
}
