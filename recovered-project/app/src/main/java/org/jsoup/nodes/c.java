package org.jsoup.nodes;

import org.jsoup.internal.QuietAppendable;
import org.jsoup.nodes.Document;
import org.jsoup.parser.Tag;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class c extends d {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f18562;

    public c(Node node, QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        super(node, quietAppendable, outputSettings);
        this.f18562 = false;
        while (node != null) {
            int i2 = Tag.PreserveWhitespace;
            if ((node instanceof Element) && ((Element) node).f18522.is(i2)) {
                this.f18562 = true;
                return;
            }
            node = node.parentNode();
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static boolean m11104(Node node) {
        return (node instanceof TextNode) && ((TextNode) node).isBlank();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        if (org.jsoup.internal.StringUtil.isWhitespace(r2.nodeValue().codePointAt(0)) != false) goto L28;
     */
    @Override // org.jsoup.nodes.d
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo11105(TextNode textNode, int i2, int i3) {
        int i4 = 0;
        if (!this.f18562) {
            int i5 = 4;
            if (mo11103(textNode.f18537)) {
                Node previousSibling = textNode.previousSibling();
                Node nextSibling = textNode.nextSibling();
                if ((!(previousSibling instanceof Element) || mo11103(previousSibling)) && (previousSibling == null || (!(previousSibling instanceof TextNode) && mo11102(previousSibling)))) {
                    i5 = 12;
                }
                if (nextSibling != null && ((nextSibling instanceof TextNode) || !mo11102(nextSibling))) {
                    while (m11104(nextSibling)) {
                        nextSibling = nextSibling.nextSibling();
                    }
                    if (nextSibling instanceof TextNode) {
                    }
                }
                i5 |= 16;
            }
            i4 = i5;
            if (!textNode.isBlank() && mo11103(textNode.f18537) && mo11102(textNode)) {
                m11110(i3);
            }
        }
        super.mo11105(textNode, i4, i3);
    }

    /* renamed from: ۦۖۤ */
    public boolean mo11102(Node node) {
        if (node == null || node == this.f18563 || this.f18562 || m11104(node)) {
            return false;
        }
        if (!mo11103(node)) {
            Node previousSibling = node.previousSibling();
            while (m11104(previousSibling)) {
                previousSibling = previousSibling.previousSibling();
            }
            if (!mo11103(previousSibling)) {
                Element element = node.f18537;
                if (!mo11103(element) || element.tag().is(Tag.InlineContainer)) {
                    return false;
                }
                Node firstChild = element.firstChild();
                for (int i2 = 0; i2 < 5 && firstChild != null; i2++) {
                    if (firstChild instanceof TextNode) {
                        firstChild = firstChild.nextSibling();
                    } else if (previousSibling != null) {
                        if (previousSibling instanceof TextNode) {
                            return false;
                        }
                        if (!mo11103(previousSibling) && (previousSibling instanceof Element)) {
                            return false;
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۖۧ */
    public boolean mo11103(Node node) {
        if (node == null || !(node instanceof Element)) {
            return false;
        }
        Element element = (Element) node;
        if (!element.nameIs("br") && !element.isBlock()) {
            if (element.f18522.isKnownTag()) {
                return false;
            }
            if (!(element.f18537 instanceof Document)) {
                Element firstElementChild = element.firstElementChild();
                for (int i2 = 0; i2 < 5 && firstElementChild != null; i2++) {
                    if (!firstElementChild.isBlock() && firstElementChild.f18522.isKnownTag()) {
                        firstElementChild = firstElementChild.nextElementSibling();
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // org.jsoup.nodes.d
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo11106(LeafNode leafNode, int i2) {
        if (mo11102(leafNode)) {
            m11110(i2);
        }
        super.mo11106(leafNode, i2);
    }

    @Override // org.jsoup.nodes.d
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo11107(Element element, int i2) {
        if (mo11102(element)) {
            m11110(i2);
        }
        super.mo11107(element, i2);
        if (element.f18522.is(Tag.PreserveWhitespace)) {
            this.f18562 = true;
        }
    }

    @Override // org.jsoup.nodes.d
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo11108(Element element, int i2) {
        Node firstChild = element.firstChild();
        while (m11104(firstChild)) {
            firstChild = firstChild.nextSibling();
        }
        if (mo11102(firstChild)) {
            m11110(i2);
        }
        element.mo11081(this.f18564, this.f18565);
        if (!this.f18562 || !element.f18522.is(Tag.PreserveWhitespace)) {
            return;
        }
        do {
            element = element.parent();
            if (element == null) {
                this.f18562 = false;
                return;
            }
        } while (!element.tag().preserveWhitespace());
    }
}
