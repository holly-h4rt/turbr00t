package i;

import java.util.ArrayList;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Element;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum gv0 extends qv0 {
    public gv0() {
        super("ForeignContent", 22);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static boolean m5701(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        while (!htmlTreeBuilder.f13068.isEmpty()) {
            Element m8910 = htmlTreeBuilder.m8910();
            if (Parser.NamespaceHtml.equals(m8910.tag().namespace()) || ((Parser.NamespaceMathml.equals(m8910.tag().namespace()) && StringUtil.inSorted(m8910.normalName(), HtmlTreeBuilder.f18585)) || HtmlTreeBuilder.m11130(m8910))) {
                break;
            }
            htmlTreeBuilder.mo8906();
        }
        return htmlTreeBuilder.f18590.mo3549(u0Var, htmlTreeBuilder);
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        Attributes attributes;
        Attributes attributes2;
        Attributes attributes3;
        ArrayList arrayList = htmlTreeBuilder.f13068;
        switch (hv0.f6863[((Token$TokenType) u0Var.f14322).ordinal()]) {
            case 1:
                htmlTreeBuilder.m11155((mn2) u0Var);
                return true;
            case 2:
                htmlTreeBuilder.m11135(this);
                return true;
            case 3:
                qn2 qn2Var = (qn2) u0Var;
                if (!StringUtil.in(qn2Var.f12972, bd3.f3198) && (!qn2Var.f12972.equals("font") || (((attributes = qn2Var.f12974) == null || !attributes.hasKeyIgnoreCase("color")) && (((attributes2 = qn2Var.f12974) == null || !attributes2.hasKeyIgnoreCase("face")) && ((attributes3 = qn2Var.f12974) == null || !attributes3.hasKeyIgnoreCase("size")))))) {
                    String namespace = htmlTreeBuilder.m8910().tag().namespace();
                    htmlTreeBuilder.m11157(qn2Var, namespace);
                    mq2 m11167 = htmlTreeBuilder.f13071.m11173(qn2Var.f12975.m5364(), qn2Var.f12972, namespace, htmlTreeBuilder.f13074.preserveTagCase()).m11167();
                    if (m11167 == null) {
                        return true;
                    }
                    boolean equals = qn2Var.f12972.equals("script");
                    un2 un2Var = htmlTreeBuilder.f13077;
                    if (equals) {
                        un2Var.m9501(mq2.f9751);
                        return true;
                    }
                    un2Var.m9501(m11167);
                    return true;
                }
                break;
            case 4:
                pn2 pn2Var = (pn2) u0Var;
                if (!pn2Var.f12972.equals("br") && !pn2Var.f12972.equals("p")) {
                    if (pn2Var.f12972.equals("script") && htmlTreeBuilder.m8908("script", Parser.NamespaceSvg)) {
                        htmlTreeBuilder.mo8906();
                        return true;
                    }
                    if (arrayList.isEmpty()) {
                        Validate.wtf("Stack unexpectedly empty");
                    }
                    int size = arrayList.size() - 1;
                    Element element = (Element) arrayList.get(size);
                    if (!element.nameIs(pn2Var.f12972)) {
                        htmlTreeBuilder.m11135(this);
                    }
                    while (size != 0) {
                        if (element.nameIs(pn2Var.f12972)) {
                            String normalName = element.normalName();
                            for (int size2 = arrayList.size() - 1; size2 >= 0 && !htmlTreeBuilder.mo8906().nameIs(normalName); size2--) {
                            }
                            return true;
                        }
                        size--;
                        element = (Element) arrayList.get(size);
                        if (element.tag().namespace().equals(Parser.NamespaceHtml)) {
                            return htmlTreeBuilder.f18590.mo3549(u0Var, htmlTreeBuilder);
                        }
                    }
                    return true;
                }
                break;
            case 5:
                ln2 ln2Var = (ln2) u0Var;
                if (qv0.m8699(ln2Var)) {
                    htmlTreeBuilder.m11161(ln2Var, false);
                    return true;
                }
                htmlTreeBuilder.m11161(ln2Var, true);
                htmlTreeBuilder.f18594 = false;
                return true;
            case 6:
                return true;
            default:
                Validate.wtf("Unexpected state: " + ((Token$TokenType) u0Var.f14322));
                return true;
        }
        return m5701(u0Var, htmlTreeBuilder);
    }
}
