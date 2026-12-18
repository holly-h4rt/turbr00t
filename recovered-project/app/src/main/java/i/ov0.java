package i;

import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Attributes;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum ov0 extends qv0 {
    public ov0() {
        super("InTable", 7);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m7765(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        htmlTreeBuilder.m11135(this);
        htmlTreeBuilder.O = true;
        qv0.f12526.mo3549(u0Var, htmlTreeBuilder);
        htmlTreeBuilder.O = false;
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        qv0 qv0Var;
        if (((Token$TokenType) u0Var.f14322) != Token$TokenType.Character || !htmlTreeBuilder.m8911() || !StringUtil.inSorted(htmlTreeBuilder.m8910().normalName(), bd3.f3211)) {
            if (u0Var.m9418()) {
                htmlTreeBuilder.m11155((mn2) u0Var);
                return true;
            }
            if (!u0Var.m9415()) {
                boolean m9413 = u0Var.m9413();
                kv0 kv0Var = qv0.f12530;
                if (m9413) {
                    qn2 qn2Var = (qn2) u0Var;
                    String m8851 = qn2Var.m8851();
                    if (m8851.equals("caption")) {
                        htmlTreeBuilder.m11142();
                        htmlTreeBuilder.f18593.add(null);
                        htmlTreeBuilder.m11154(qn2Var);
                        qv0Var = qv0.f12541;
                    } else if (m8851.equals("colgroup")) {
                        htmlTreeBuilder.m11142();
                        htmlTreeBuilder.m11154(qn2Var);
                        qv0Var = qv0.f12539;
                    } else if (m8851.equals("col")) {
                        htmlTreeBuilder.m11142();
                        htmlTreeBuilder.m8901("colgroup");
                    } else if (StringUtil.inSorted(m8851, bd3.f3178)) {
                        htmlTreeBuilder.m11142();
                        htmlTreeBuilder.m11154(qn2Var);
                        qv0Var = qv0.f12540;
                    } else {
                        if (!StringUtil.inSorted(m8851, bd3.f3179)) {
                            if (m8851.equals("table")) {
                                htmlTreeBuilder.m11135(this);
                                if (htmlTreeBuilder.m11131(8, m8851)) {
                                    htmlTreeBuilder.m11152(m8851);
                                    if (!htmlTreeBuilder.m11162()) {
                                        htmlTreeBuilder.m11154(qn2Var);
                                        return true;
                                    }
                                }
                            } else {
                                if (StringUtil.inSorted(m8851, bd3.f3212)) {
                                    return kv0Var.mo3549(u0Var, htmlTreeBuilder);
                                }
                                if (m8851.equals("noscript")) {
                                    htmlTreeBuilder.m11134(htmlTreeBuilder.m11154(qn2Var));
                                    return true;
                                }
                                if (m8851.equals("input")) {
                                    Attributes attributes = qn2Var.f12974;
                                    if (attributes != null && attributes.get("type").equalsIgnoreCase("hidden")) {
                                        htmlTreeBuilder.m11159(qn2Var);
                                        return true;
                                    }
                                } else if (m8851.equals("form")) {
                                    htmlTreeBuilder.m11135(this);
                                    if (htmlTreeBuilder.f18598 == null && !htmlTreeBuilder.m11149("template")) {
                                        htmlTreeBuilder.m11158(qn2Var, false, false);
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        htmlTreeBuilder.m11142();
                        htmlTreeBuilder.m8901("tbody");
                    }
                    htmlTreeBuilder.f18590 = qv0Var;
                    return true;
                }
                if (u0Var.m9412()) {
                    String m88512 = ((pn2) u0Var).m8851();
                    if (m88512.equals("table")) {
                        if (htmlTreeBuilder.m11131(8, m88512)) {
                            htmlTreeBuilder.m11152("table");
                            htmlTreeBuilder.m11162();
                            return true;
                        }
                    } else if (!StringUtil.inSorted(m88512, bd3.f3210)) {
                        if (m88512.equals("template")) {
                            kv0Var.mo3549(u0Var, htmlTreeBuilder);
                            return true;
                        }
                    }
                } else if (u0Var.m9416()) {
                    if (!htmlTreeBuilder.m8908("html", Parser.NamespaceHtml)) {
                        return true;
                    }
                    htmlTreeBuilder.m11135(this);
                    return true;
                }
                m7765(u0Var, htmlTreeBuilder);
                return true;
            }
            htmlTreeBuilder.m11135(this);
            return false;
        }
        htmlTreeBuilder.f18596.clear();
        htmlTreeBuilder.f18587 = htmlTreeBuilder.f18590;
        htmlTreeBuilder.f18590 = qv0.f12547;
        return htmlTreeBuilder.mo8899(u0Var);
    }
}
