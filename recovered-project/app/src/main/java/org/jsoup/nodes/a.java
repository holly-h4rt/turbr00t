package org.jsoup.nodes;

import java.util.List;
import org.jsoup.helper.Validate;
import org.jsoup.helper.W3CDom;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Parser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class a {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static List m11100(String str, Element element, Class cls) {
        Validate.notEmpty(str);
        Validate.notNull(element);
        Validate.notNull(cls);
        W3CDom namespaceAware = new W3CDom().namespaceAware(false);
        return namespaceAware.sourceNodes(namespaceAware.selectXpath(str, namespaceAware.contextNode(namespaceAware.fromJsoup(element))), cls);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static Parser m11101(Node node) {
        Document ownerDocument = node.ownerDocument();
        return ownerDocument != null ? ownerDocument.parser() : new Parser(new HtmlTreeBuilder());
    }
}
