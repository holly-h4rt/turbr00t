package i;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.parser.HtmlTreeBuilder;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum cv0 extends qv0 {
    public cv0() {
        super("Initial", 0);
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        if (qv0.m8699(u0Var)) {
            return true;
        }
        if (u0Var.m9418()) {
            htmlTreeBuilder.m11155((mn2) u0Var);
            return true;
        }
        boolean m9415 = u0Var.m9415();
        iv0 iv0Var = qv0.f12529;
        if (!m9415) {
            htmlTreeBuilder.f13070.quirksMode(Document.QuirksMode.quirks);
            htmlTreeBuilder.f18590 = iv0Var;
            return htmlTreeBuilder.mo8899(u0Var);
        }
        nn2 nn2Var = (nn2) u0Var;
        DocumentType documentType = new DocumentType(htmlTreeBuilder.f13074.normalizeTag(nn2Var.f10322.m5364()), nn2Var.f10320.m5364(), nn2Var.f10321.m5364());
        documentType.setPubSysKey(nn2Var.f10319);
        htmlTreeBuilder.f13070.appendChild(documentType);
        htmlTreeBuilder.m8903(documentType);
        if (nn2Var.f10323 || !documentType.name().equals("html") || documentType.publicId().equalsIgnoreCase("HTML")) {
            htmlTreeBuilder.f13070.quirksMode(Document.QuirksMode.quirks);
        }
        htmlTreeBuilder.f18590 = iv0Var;
        return true;
    }
}
