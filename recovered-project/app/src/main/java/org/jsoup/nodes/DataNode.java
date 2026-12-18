package org.jsoup.nodes;

import org.jsoup.internal.QuietAppendable;
import org.jsoup.nodes.Document;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DataNode extends LeafNode {
    public DataNode(String str) {
        super(str);
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: clone */
    public DataNode mo11066clone() {
        return (DataNode) super.mo11066clone();
    }

    public String getWholeData() {
        return m11090();
    }

    @Override // org.jsoup.nodes.Node
    public String nodeName() {
        return "#data";
    }

    public DataNode setWholeData(String str) {
        m11089(str);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۥ */
    public final void mo11065(QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        QuietAppendable append;
        String str;
        String wholeData = getWholeData();
        if (outputSettings.syntax() != Document.OutputSettings.Syntax.xml || wholeData.contains("<![CDATA[")) {
            quietAppendable.append(wholeData);
            return;
        }
        if (parentNameIs("script")) {
            append = quietAppendable.append("//<![CDATA[\n").append(wholeData);
            str = "\n//]]>";
        } else if (parentNameIs("style")) {
            append = quietAppendable.append("/*<![CDATA[*/\n").append(wholeData);
            str = "\n/*]]>*/";
        } else {
            append = quietAppendable.append("<![CDATA[").append(wholeData);
            str = "]]>";
        }
        append.append(str);
    }
}
