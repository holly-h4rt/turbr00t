package org.jsoup.nodes;

import java.nio.charset.Charset;
import org.jsoup.internal.QuietAppendable;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Entities;
import org.jsoup.select.NodeVisitor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class d implements NodeVisitor {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Node f18563;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final QuietAppendable f18564;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Document.OutputSettings f18565;

    public d(Node node, QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        this.f18563 = node;
        this.f18564 = quietAppendable;
        this.f18565 = outputSettings;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static d m11109(Node node, QuietAppendable quietAppendable) {
        Document ownerDocument = node.ownerDocument();
        if (ownerDocument == null) {
            ownerDocument = new Document("");
        }
        Document.OutputSettings outputSettings = ownerDocument.outputSettings();
        if (!outputSettings.outline() && !outputSettings.prettyPrint()) {
            return new d(node, quietAppendable, outputSettings);
        }
        return new c(node, quietAppendable, outputSettings);
    }

    @Override // org.jsoup.select.NodeVisitor
    public final void head(Node node, int i2) {
        if (node.getClass() == TextNode.class) {
            mo11105((TextNode) node, 0, i2);
        } else if (node instanceof Element) {
            mo11107((Element) node, i2);
        } else {
            mo11106((LeafNode) node, i2);
        }
    }

    @Override // org.jsoup.select.NodeVisitor
    public final void tail(Node node, int i2) {
        if (node instanceof Element) {
            mo11108((Element) node, i2);
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m11110(int i2) {
        QuietAppendable append = this.f18564.append('\n');
        Document.OutputSettings outputSettings = this.f18565;
        append.append(StringUtil.padding(outputSettings.indentAmount() * i2, outputSettings.maxPaddingWidth()));
    }

    /* renamed from: ۦۖۢ */
    public void mo11105(TextNode textNode, int i2, int i3) {
        String m11090 = textNode.m11090();
        ThreadLocal threadLocal = Entities.f18523;
        Document.OutputSettings outputSettings = this.f18565;
        Entities.EscapeMode escapeMode = outputSettings.escapeMode();
        Charset charset = outputSettings.charset();
        Entities.m11084(m11090, this.f18564, escapeMode, charset, i2 | 1);
    }

    /* renamed from: ۦۖۨ */
    public void mo11106(LeafNode leafNode, int i2) {
        leafNode.mo11065(this.f18564, this.f18565);
    }

    /* renamed from: ۦۖ۫ */
    public void mo11107(Element element, int i2) {
        element.mo11065(this.f18564, this.f18565);
    }

    /* renamed from: ۦۖ۬ */
    public void mo11108(Element element, int i2) {
        element.mo11081(this.f18564, this.f18565);
    }
}
