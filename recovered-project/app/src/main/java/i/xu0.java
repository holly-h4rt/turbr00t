package i;

import org.jsoup.internal.StringUtil;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum xu0 extends qv0 {
    public xu0() {
        super("InSelect", 14);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
    
        if (r0.equals("optgroup") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
    
        if (r14.m8908("optgroup", org.jsoup.parser.Parser.NamespaceHtml) != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ab, code lost:
    
        r14.mo8906();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ae, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a9, code lost:
    
        if (r14.m8908("option", org.jsoup.parser.Parser.NamespaceHtml) != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0110, code lost:
    
        if (r14.m11133("select") != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0112, code lost:
    
        r14.m11152("select");
        r14.m11162();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x011c, code lost:
    
        if (r14.m11133("select") != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:?, code lost:
    
        return r14.mo8899(r0);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x006b. Please report as an issue. */
    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        int i2 = hv0.f6863[((Token$TokenType) u0Var.f14322).ordinal()];
        kv0 kv0Var = qv0.f12530;
        if (i2 == 1) {
            htmlTreeBuilder.m11155((mn2) u0Var);
            return true;
        }
        char c = 3;
        if (i2 == 3) {
            qn2 qn2Var = (qn2) u0Var;
            String m8851 = qn2Var.m8851();
            if (m8851.equals("html")) {
                return qv0.f12526.mo3549(qn2Var, htmlTreeBuilder);
            }
            if (m8851.equals("option")) {
                if (htmlTreeBuilder.m8908("option", Parser.NamespaceHtml)) {
                    htmlTreeBuilder.m8900("option");
                }
            } else if (m8851.equals("optgroup")) {
                if (htmlTreeBuilder.m8908("option", Parser.NamespaceHtml)) {
                    htmlTreeBuilder.m8900("option");
                }
                if (htmlTreeBuilder.m8908("optgroup", Parser.NamespaceHtml)) {
                    htmlTreeBuilder.m8900("optgroup");
                }
            } else {
                if (m8851.equals("select")) {
                    htmlTreeBuilder.m11135(this);
                    return htmlTreeBuilder.m8900("select");
                }
                if (!StringUtil.inSorted(m8851, bd3.f3202)) {
                    if (!m8851.equals("script") && !m8851.equals("template")) {
                        if (m8851.equals("noscript")) {
                            htmlTreeBuilder.m11134(htmlTreeBuilder.m11154(qn2Var));
                            return true;
                        }
                        htmlTreeBuilder.m11135(this);
                    }
                    return kv0Var.mo3549(u0Var, htmlTreeBuilder);
                }
                htmlTreeBuilder.m11135(this);
            }
            htmlTreeBuilder.m11154(qn2Var);
            return true;
        }
        if (i2 == 4) {
            String m88512 = ((pn2) u0Var).m8851();
            m88512.getClass();
            switch (m88512.hashCode()) {
                case -1321546630:
                    if (m88512.equals("template")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1010136971:
                    if (m88512.equals("option")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -906021636:
                    if (m88512.equals("select")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -80773204:
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return kv0Var.mo3549(u0Var, htmlTreeBuilder);
                case 1:
                    break;
                case 2:
                    if (htmlTreeBuilder.m11133(m88512)) {
                        htmlTreeBuilder.m11152(m88512);
                        htmlTreeBuilder.m11162();
                        return true;
                    }
                    htmlTreeBuilder.m11135(this);
                    break;
                case 3:
                    if (htmlTreeBuilder.m8908("option", Parser.NamespaceHtml) && htmlTreeBuilder.m11140(htmlTreeBuilder.m8910()) != null && htmlTreeBuilder.m11140(htmlTreeBuilder.m8910()).nameIs("optgroup")) {
                        htmlTreeBuilder.m8900("option");
                    }
                    break;
                default:
                    htmlTreeBuilder.m11135(this);
                    break;
            }
        } else {
            if (i2 == 5) {
                htmlTreeBuilder.m11161((ln2) u0Var, false);
                return true;
            }
            if (i2 == 6) {
                if (htmlTreeBuilder.m8908("html", Parser.NamespaceHtml)) {
                    return true;
                }
                htmlTreeBuilder.m11135(this);
                return true;
            }
            htmlTreeBuilder.m11135(this);
        }
        return false;
    }
}
