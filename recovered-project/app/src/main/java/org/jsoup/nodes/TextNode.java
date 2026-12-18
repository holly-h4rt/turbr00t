package org.jsoup.nodes;

import org.jsoup.helper.Validate;
import org.jsoup.internal.QuietAppendable;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class TextNode extends LeafNode {
    public TextNode(String str) {
        super(str);
    }

    public static TextNode createFromEncoded(String str) {
        return new TextNode(Entities.unescape(str));
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static boolean m11098(StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() - 1) == ' ';
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: clone */
    public TextNode mo11066clone() {
        return (TextNode) super.mo11066clone();
    }

    public String getWholeText() {
        return m11090();
    }

    public boolean isBlank() {
        return StringUtil.isBlank(m11090());
    }

    @Override // org.jsoup.nodes.Node
    public String nodeName() {
        return "#text";
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, boolean] */
    public TextNode splitText(int i2) {
        String m11090 = m11090();
        Validate.isTrue((~i2) >>> 31, "Split offset must be not be negative");
        Validate.isTrue(i2 < m11090.length(), "Split offset must not be greater than current text length");
        String substring = m11090.substring(0, i2);
        String substring2 = m11090.substring(i2);
        text(substring);
        TextNode textNode = new TextNode(substring2);
        Element element = this.f18537;
        if (element != null) {
            element.m11095(siblingIndex() + 1, textNode);
        }
        return textNode;
    }

    public String text() {
        return StringUtil.normaliseWhitespace(getWholeText());
    }

    public TextNode text(String str) {
        m11089(str);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public String toString() {
        return outerHtml();
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۥ */
    public void mo11065(QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        String m11090 = m11090();
        ThreadLocal threadLocal = Entities.f18523;
        Entities.m11084(m11090, quietAppendable, outputSettings.escapeMode(), outputSettings.charset(), 1);
    }
}
