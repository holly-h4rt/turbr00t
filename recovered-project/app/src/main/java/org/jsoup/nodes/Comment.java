package org.jsoup.nodes;

import java.util.List;
import org.jsoup.internal.QuietAppendable;
import org.jsoup.nodes.Document;
import org.jsoup.parser.Parser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Comment extends LeafNode {
    public Comment(String str) {
        super(str);
    }

    public XmlDeclaration asXmlDeclaration() {
        List<Node> parseFragmentInput = Parser.xmlParser().parseFragmentInput("<" + getData() + ">", (Element) null, "");
        if (parseFragmentInput.isEmpty() || !(parseFragmentInput.get(0) instanceof XmlDeclaration)) {
            return null;
        }
        return (XmlDeclaration) parseFragmentInput.get(0);
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: clone */
    public Comment mo11066clone() {
        return (Comment) super.mo11066clone();
    }

    public String getData() {
        return m11090();
    }

    public boolean isXmlDeclaration() {
        String data = getData();
        return data.length() > 1 && (data.startsWith("!") || data.startsWith("?"));
    }

    @Override // org.jsoup.nodes.Node
    public String nodeName() {
        return "#comment";
    }

    public Comment setData(String str) {
        m11089(str);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۥ */
    public final void mo11065(QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        quietAppendable.append("<!--").append(getData()).append("-->");
    }
}
