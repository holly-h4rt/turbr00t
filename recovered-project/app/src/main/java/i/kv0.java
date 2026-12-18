package i;

import acr.browser.lightning.view.BookmarksWriter;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Element;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum kv0 extends qv0 {
    public kv0() {
        super("InHead", 3);
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        mq2 m11167;
        if (qv0.m8699(u0Var)) {
            htmlTreeBuilder.m11161((ln2) u0Var, false);
            return true;
        }
        int i2 = hv0.f6863[((Token$TokenType) u0Var.f14322).ordinal()];
        if (i2 == 1) {
            htmlTreeBuilder.m11155((mn2) u0Var);
            return true;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    String m8851 = ((pn2) u0Var).m8851();
                    if (m8851.equals("head")) {
                        htmlTreeBuilder.mo8906();
                        htmlTreeBuilder.f18590 = qv0.f12525;
                        return true;
                    }
                    if (!StringUtil.inSorted(m8851, bd3.f3188)) {
                        if (m8851.equals("template")) {
                            Element m11132 = htmlTreeBuilder.m11132(m8851);
                            if (m11132 == null || m11132 == htmlTreeBuilder.f18599) {
                                htmlTreeBuilder.m11135(this);
                                return true;
                            }
                            htmlTreeBuilder.m11139(true);
                            if (!htmlTreeBuilder.m8908(m8851, Parser.NamespaceHtml)) {
                                htmlTreeBuilder.m11135(this);
                            }
                            htmlTreeBuilder.m11152(m8851);
                            htmlTreeBuilder.m11144();
                            htmlTreeBuilder.m11153();
                            htmlTreeBuilder.m11162();
                            return true;
                        }
                    }
                }
                htmlTreeBuilder.m8900("head");
                return htmlTreeBuilder.mo8899(u0Var);
            }
            qn2 qn2Var = (qn2) u0Var;
            String m88512 = qn2Var.m8851();
            if (m88512.equals("html")) {
                return qv0.f12526.mo3549(u0Var, htmlTreeBuilder);
            }
            if (StringUtil.inSorted(m88512, bd3.f3193)) {
                Element m11159 = htmlTreeBuilder.m11159(qn2Var);
                if (!m88512.equals("base") || !m11159.hasAttr("href") || htmlTreeBuilder.f18588) {
                    return true;
                }
                String absUrl = m11159.absUrl("href");
                if (absUrl.length() == 0) {
                    return true;
                }
                htmlTreeBuilder.f13069 = absUrl;
                htmlTreeBuilder.f18588 = true;
                htmlTreeBuilder.f13070.setBaseUri(absUrl);
                return true;
            }
            if (m88512.equals("meta")) {
                htmlTreeBuilder.m11159(qn2Var);
                return true;
            }
            if (m88512.equals(BookmarksWriter.TITLE) || StringUtil.inSorted(m88512, bd3.f3195)) {
                m11167 = htmlTreeBuilder.m8920(qn2Var).m11167();
            } else {
                if (m88512.equals("noscript")) {
                    htmlTreeBuilder.m11134(htmlTreeBuilder.m11154(qn2Var));
                    return true;
                }
                if (m88512.equals("script")) {
                    m11167 = mq2.f9751;
                } else if (!m88512.equals("head")) {
                    if (m88512.equals("template")) {
                        htmlTreeBuilder.m11154(qn2Var);
                        htmlTreeBuilder.f18593.add(null);
                        htmlTreeBuilder.f18594 = false;
                        zu0 zu0Var = qv0.f12543;
                        htmlTreeBuilder.f18590 = zu0Var;
                        htmlTreeBuilder.m11151(zu0Var);
                        return true;
                    }
                    htmlTreeBuilder.m8900("head");
                    return htmlTreeBuilder.mo8899(u0Var);
                }
            }
            qv0.m8698(qn2Var, htmlTreeBuilder, m11167);
            return true;
        }
        htmlTreeBuilder.m11135(this);
        return false;
    }
}
