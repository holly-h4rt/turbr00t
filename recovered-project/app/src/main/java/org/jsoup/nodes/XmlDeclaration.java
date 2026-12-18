package org.jsoup.nodes;

import java.util.Iterator;
import org.jsoup.internal.QuietAppendable;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class XmlDeclaration extends LeafNode {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final boolean f18561;

    public XmlDeclaration(String str, boolean z) {
        super(str);
        this.f18561 = z;
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: clone */
    public XmlDeclaration mo11066clone() {
        return (XmlDeclaration) super.mo11066clone();
    }

    public String getWholeDeclaration() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        m11099(QuietAppendable.wrap(borrowBuilder), new Document.OutputSettings());
        return StringUtil.releaseBuilder(borrowBuilder).trim();
    }

    public String name() {
        return m11090();
    }

    @Override // org.jsoup.nodes.Node
    public String nodeName() {
        return "#declaration";
    }

    @Override // org.jsoup.nodes.Node
    public String toString() {
        return outerHtml();
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m11099(QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        Iterator<Attribute> it = attributes().iterator();
        while (it.hasNext()) {
            Attribute next = it.next();
            String key = next.getKey();
            String value = next.getValue();
            if (!key.equals(nodeName())) {
                quietAppendable.append(' ');
                quietAppendable.append(key);
                if (!value.isEmpty()) {
                    quietAppendable.append("=\"");
                    ThreadLocal threadLocal = Entities.f18523;
                    Entities.m11084(value, quietAppendable, outputSettings.escapeMode(), outputSettings.charset(), 2);
                    quietAppendable.append('\"');
                }
            }
        }
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۥ */
    public final void mo11065(QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        QuietAppendable append = quietAppendable.append("<");
        boolean z = this.f18561;
        append.append(z ? "!" : "?").append(m11090());
        m11099(quietAppendable, outputSettings);
        quietAppendable.append(z ? "" : "?").append(">");
    }
}
