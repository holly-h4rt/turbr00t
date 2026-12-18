package i;

import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Parser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum bv0 extends qv0 {
    public bv0() {
        super("InFrameset", 18);
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        if (qv0.m8699(u0Var)) {
            htmlTreeBuilder.m11161((ln2) u0Var, false);
            return true;
        }
        if (u0Var.m9418()) {
            htmlTreeBuilder.m11155((mn2) u0Var);
            return true;
        }
        if (!u0Var.m9415()) {
            if (u0Var.m9413()) {
                qn2 qn2Var = (qn2) u0Var;
                String m8851 = qn2Var.m8851();
                m8851.getClass();
                char c = 65535;
                switch (m8851.hashCode()) {
                    case -1644953643:
                        if (m8851.equals("frameset")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 3213227:
                        if (m8851.equals("html")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 97692013:
                        if (m8851.equals("frame")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1192721831:
                        if (m8851.equals("noframes")) {
                            c = 3;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        htmlTreeBuilder.m11154(qn2Var);
                        return true;
                    case 1:
                        return qv0.f12526.mo3549(qn2Var, htmlTreeBuilder);
                    case 2:
                        htmlTreeBuilder.m11159(qn2Var);
                        return true;
                    case 3:
                        return qv0.f12530.mo3549(qn2Var, htmlTreeBuilder);
                }
            }
            if (u0Var.m9412() && ((pn2) u0Var).m8851().equals("frameset")) {
                if (htmlTreeBuilder.m8908("frameset", Parser.NamespaceHtml)) {
                    htmlTreeBuilder.mo8906();
                    if (htmlTreeBuilder.f18595 || htmlTreeBuilder.m8908("frameset", Parser.NamespaceHtml)) {
                        return true;
                    }
                    htmlTreeBuilder.f18590 = qv0.f12533;
                    return true;
                }
            } else if (u0Var.m9416()) {
                if (htmlTreeBuilder.m8908("html", Parser.NamespaceHtml)) {
                    return true;
                }
                htmlTreeBuilder.m11135(this);
                return true;
            }
        }
        htmlTreeBuilder.m11135(this);
        return false;
    }
}
