package org.jsoup.nodes;

import i.v71;
import java.util.List;
import org.jsoup.helper.Validate;
import org.jsoup.internal.SharedConstants;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class LeafNode extends Node {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f18535;

    public LeafNode() {
        this.f18535 = "";
    }

    public LeafNode(String str) {
        Validate.notNull(str);
        this.f18535 = str;
    }

    @Override // org.jsoup.nodes.Node
    public String absUrl(String str) {
        m11087();
        return super.absUrl(str);
    }

    @Override // org.jsoup.nodes.Node
    public String attr(String str) {
        return !(this.f18535 instanceof Attributes) ? nodeName().equals(str) ? m11090() : "" : super.attr(str);
    }

    @Override // org.jsoup.nodes.Node
    public Node attr(String str, String str2) {
        if ((this.f18535 instanceof Attributes) || !str.equals(nodeName())) {
            m11087();
            super.attr(str, str2);
        } else {
            m11089(str2);
        }
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public final Attributes attributes() {
        m11087();
        return (Attributes) this.f18535;
    }

    @Override // org.jsoup.nodes.Node
    public String baseUri() {
        Element element = this.f18537;
        return element != null ? element.baseUri() : "";
    }

    @Override // org.jsoup.nodes.Node
    public int childNodeSize() {
        return 0;
    }

    @Override // org.jsoup.nodes.Node
    public Node empty() {
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public boolean hasAttr(String str) {
        m11087();
        return super.hasAttr(str);
    }

    @Override // org.jsoup.nodes.Node
    public String nodeValue() {
        return m11090();
    }

    @Override // org.jsoup.nodes.Node
    public Element parent() {
        return this.f18537;
    }

    @Override // org.jsoup.nodes.Node
    public Node removeAttr(String str) {
        m11087();
        return super.removeAttr(str);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m11087() {
        if (this.f18535 instanceof Attributes) {
            return;
        }
        String m11090 = m11090();
        Attributes attributes = new Attributes();
        e mo11088 = mo11088();
        this.f18535 = attributes;
        attributes.put(nodeName(), m11090);
        if (mo11088 != null) {
            int m11057 = attributes.m11057(SharedConstants.RangeSpansKey);
            if (m11057 == -1) {
                attributes.m11063(mo11088, SharedConstants.RangeSpansKey);
            } else {
                attributes.f18500[m11057] = mo11088;
            }
        }
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final e mo11088() {
        Object obj = this.f18535;
        return obj instanceof v71 ? ((v71) obj).f15034 : super.mo11088();
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m11089(String str) {
        Object obj = this.f18535;
        if (obj instanceof Attributes) {
            ((Attributes) obj).put(nodeName(), str);
        } else if (obj instanceof v71) {
            ((v71) obj).f15035 = str;
        } else {
            this.f18535 = str;
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String m11090() {
        Object obj = this.f18535;
        return obj instanceof Attributes ? ((Attributes) obj).get(nodeName()) : obj instanceof v71 ? ((v71) obj).f15035 : (String) obj;
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖ۠ */
    public final void mo11076(String str) {
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۡ */
    public final List mo11077() {
        return Node.f18536;
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۢ */
    public final Node mo11078(Node node) {
        LeafNode leafNode = (LeafNode) super.mo11078(node);
        Object obj = this.f18535;
        if (obj instanceof Attributes) {
            leafNode.f18535 = ((Attributes) obj).clone();
        } else if (obj instanceof v71) {
            v71 v71Var = (v71) obj;
            leafNode.f18535 = new v71(v71Var.f15035, v71Var.f15034.m11111());
        }
        return leafNode;
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final e mo11091() {
        Object obj = this.f18535;
        if (obj instanceof v71) {
            return ((v71) obj).f15034;
        }
        if (obj instanceof Attributes) {
            return ((Attributes) obj).m11058();
        }
        e eVar = new e();
        this.f18535 = new v71((String) obj, eVar);
        return eVar;
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۧ */
    public final boolean mo11079() {
        return this.f18535 instanceof Attributes;
    }
}
