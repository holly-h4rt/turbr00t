package i;

import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum tu0 extends qv0 {
    public tu0() {
        super("InColumnGroup", 10);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m9391(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        if (!htmlTreeBuilder.m8908("colgroup", Parser.NamespaceHtml)) {
            htmlTreeBuilder.m11135(this);
            return false;
        }
        htmlTreeBuilder.mo8906();
        htmlTreeBuilder.f18590 = qv0.f12546;
        htmlTreeBuilder.mo8899(u0Var);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        if (r12.m8908("html", org.jsoup.parser.Parser.NamespaceHtml) != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008c, code lost:
    
        if (r5.equals("template") == false) goto L37;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x008f. Please report as an issue. */
    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        boolean z = false;
        if (qv0.m8699(u0Var)) {
            htmlTreeBuilder.m11161((ln2) u0Var, false);
        } else {
            int i2 = hv0.f6863[((Token$TokenType) u0Var.f14322).ordinal()];
            if (i2 == 1) {
                htmlTreeBuilder.m11155((mn2) u0Var);
            } else if (i2 != 2) {
                kv0 kv0Var = qv0.f12530;
                if (i2 == 3) {
                    qn2 qn2Var = (qn2) u0Var;
                    String m8851 = qn2Var.m8851();
                    m8851.getClass();
                    switch (m8851.hashCode()) {
                        case -1321546630:
                            break;
                        case 98688:
                            if (m8851.equals("col")) {
                                z = true;
                                break;
                            }
                            z = -1;
                            break;
                        case 3213227:
                            if (m8851.equals("html")) {
                                z = 2;
                                break;
                            }
                            z = -1;
                            break;
                        default:
                            z = -1;
                            break;
                    }
                    switch (z) {
                        case false:
                            kv0Var.mo3549(u0Var, htmlTreeBuilder);
                            break;
                        case true:
                            htmlTreeBuilder.m11159(qn2Var);
                            break;
                        case true:
                            return qv0.f12526.mo3549(u0Var, htmlTreeBuilder);
                        default:
                            return m9391(u0Var, htmlTreeBuilder);
                    }
                } else {
                    if (i2 != 4) {
                        if (i2 == 6) {
                        }
                        return m9391(u0Var, htmlTreeBuilder);
                    }
                    String m88512 = ((pn2) u0Var).m8851();
                    m88512.getClass();
                    if (!m88512.equals("template")) {
                        if (m88512.equals("colgroup")) {
                            if (!htmlTreeBuilder.m8908(m88512, Parser.NamespaceHtml)) {
                                htmlTreeBuilder.m11135(this);
                                return false;
                            }
                            htmlTreeBuilder.mo8906();
                            htmlTreeBuilder.f18590 = qv0.f12546;
                        }
                        return m9391(u0Var, htmlTreeBuilder);
                    }
                    kv0Var.mo3549(u0Var, htmlTreeBuilder);
                }
            } else {
                htmlTreeBuilder.m11135(this);
            }
        }
        return true;
    }
}
