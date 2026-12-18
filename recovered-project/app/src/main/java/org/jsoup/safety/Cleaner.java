package org.jsoup.safety;

import i.wq;
import org.jsoup.helper.Validate;
import org.jsoup.internal.SharedConstants;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.ParseErrorList;
import org.jsoup.parser.Parser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Cleaner {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Safelist f18632;

    public Cleaner(Safelist safelist) {
        Validate.notNull(safelist);
        this.f18632 = safelist;
    }

    public Document clean(Document document) {
        Validate.notNull(document);
        Document createShell = Document.createShell(document.baseUri());
        Element body = document.body();
        new wq(this, body, createShell.body()).traverse(body);
        createShell.outputSettings(document.outputSettings().clone());
        return createShell;
    }

    public boolean isValid(Document document) {
        Validate.notNull(document);
        Document createShell = Document.createShell(document.baseUri());
        Element body = document.body();
        wq wqVar = new wq(this, body, createShell.body());
        wqVar.traverse(body);
        return wqVar.f15861 == 0 && document.head().childNodes().isEmpty();
    }

    public boolean isValidBodyHtml(String str) {
        String str2 = this.f18632.preserveRelativeLinks() ? SharedConstants.DummyUri : "";
        Document createShell = Document.createShell(str2);
        Document createShell2 = Document.createShell(str2);
        ParseErrorList tracking = ParseErrorList.tracking(1);
        createShell2.body().insertChildren(0, Parser.parseFragment(str, createShell2.body(), str2, tracking));
        Element body = createShell2.body();
        wq wqVar = new wq(this, body, createShell.body());
        wqVar.traverse(body);
        return wqVar.f15861 == 0 && tracking.isEmpty();
    }
}
