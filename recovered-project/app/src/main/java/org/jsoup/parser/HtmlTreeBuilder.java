package org.jsoup.parser;

import acr.browser.lightning.view.BookmarksWriter;
import i.bd3;
import i.fd1;
import i.kn2;
import i.ln2;
import i.mn2;
import i.mq2;
import i.nv0;
import i.pn2;
import i.qn2;
import i.qu0;
import i.qv0;
import i.rt2;
import i.ru0;
import i.u0;
import i.un2;
import i.vs1;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.CDataNode;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.FormElement;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.NodeInternals;
import org.jsoup.nodes.TextNode;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class HtmlTreeBuilder extends rt2 {
    public static final int MaxScopeSearchDepth = 100;
    public boolean O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public qv0 f18587;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f18588;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public Element f18589;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public qv0 f18590;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public ArrayList f18591;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public ru0 f18592;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public ArrayList f18593;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f18594;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f18595;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public ArrayList f18596;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public pn2 f18597;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public FormElement f18598;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public Element f18599;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final String[] f18585 = {"mi", "mn", "mo", "ms", "mtext"};

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final String[] f18586 = {"desc", "foreignObject", BookmarksWriter.TITLE};

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final String[] f18584 = {"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public static Element m11129(Element element) {
        Element element2 = new Element(element.tag(), null, element.attributes().clone());
        NodeInternals.clearEndSourceRange(element2);
        return element2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0030, code lost:
    
        if (r0.equals("application/xhtml+xml") == false) goto L10;
     */
    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m11130(Element element) {
        if (Parser.NamespaceMathml.equals(element.tag().namespace()) && element.nameIs("annotation-xml")) {
            String normalize = Normalizer.normalize(element.attr("encoding"));
            if (!normalize.equals("text/html")) {
            }
        }
        return Parser.NamespaceSvg.equals(element.tag().namespace()) && StringUtil.in(element.tagName(), f18586);
    }

    public final void O() {
        m11145("tr", "template");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TreeBuilder{currentToken=");
        sb.append(this.f13073);
        sb.append(", state=");
        sb.append(this.f18590);
        sb.append(", currentElement=");
        sb.append(m8911() ? m8910() : "none");
        sb.append('}');
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x012f, code lost:
    
        if ("malignmark".equals(r2.f12972) == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0137, code lost:
    
        if (((org.jsoup.parser.Token$TokenType) r9.f14322) != org.jsoup.parser.Token$TokenType.Character) goto L65;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x001c. Please report as an issue. */
    @Override // i.rt2
    /* renamed from: ۥۡ۬ۗ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo8899(u0 u0Var) {
        ru0 ru0Var = this.f18592;
        ArrayList arrayList = this.f13068;
        boolean z = true;
        if (ru0Var != null) {
            qv0 qv0Var = this.f18590;
            nv0 nv0Var = qv0.f12527;
            if (qv0Var != nv0Var) {
                switch (qu0.f12520[((Token$TokenType) u0Var.f14322).ordinal()]) {
                    case 1:
                        qn2 qn2Var = (qn2) u0Var;
                        mq2 m11167 = m8920(qn2Var).m11167();
                        Element m11154 = m11154(qn2Var);
                        if (m11167 != null) {
                            if (!qn2Var.f12973) {
                                this.f13077.m9501(m11167);
                                this.f18587 = this.f18590;
                                this.f18590 = nv0Var;
                            } else if (m8910() == m11154) {
                                mo8906();
                            }
                        }
                        this.f18594 = false;
                        return true;
                    case 2:
                        String m8851 = ((pn2) u0Var).m8851();
                        ru0 ru0Var2 = (ru0) Validate.expectNotNull(this.f18592, "Bug: noscript end tag processed with no island state", new Object[0]);
                        if (m8851.equals("noscript") && ru0Var2.f13079 != this.f18599) {
                            m11137();
                            return true;
                        }
                        ru0 ru0Var3 = this.f18592;
                        if (ru0Var3 != null) {
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                Element element = (Element) arrayList.get(size);
                                if (element != ru0Var3.f13079) {
                                    if (element.nameIs(m8851)) {
                                        if (!m8908(m8851, Parser.NamespaceHtml)) {
                                            m11135(this.f18590);
                                        }
                                        m11152(m8851);
                                        return true;
                                    }
                                }
                            }
                        }
                        m11135(this.f18590);
                        return false;
                    case 3:
                        m11155((mn2) u0Var);
                        return true;
                    case 4:
                        ln2 ln2Var = (ln2) u0Var;
                        m11161(ln2Var, false);
                        if (StringUtil.isBlank(ln2Var.f9061.m5364())) {
                            return true;
                        }
                        this.f18594 = false;
                        return true;
                    case 5:
                        m11135(this.f18590);
                        return false;
                    case 6:
                        m11135(this.f18590);
                        m11137();
                        return mo8899(u0Var);
                    default:
                        Validate.wtf("Unexpected state: " + ((Token$TokenType) u0Var.f14322));
                        return false;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Element m8910 = m8910();
            String namespace = m8910.tag().namespace();
            if (!Parser.NamespaceHtml.equals(namespace)) {
                if (Parser.NamespaceMathml.equals(m8910.tag().namespace()) && StringUtil.inSorted(m8910.normalName(), f18585)) {
                    if (u0Var.m9413()) {
                        qn2 qn2Var2 = (qn2) u0Var;
                        if (!"mglyph".equals(qn2Var2.f12972)) {
                        }
                    }
                }
                if ((!Parser.NamespaceMathml.equals(namespace) || !m8910.nameIs("annotation-xml") || !u0Var.m9413() || !"svg".equals(((qn2) u0Var).f12972)) && (!m11130(m8910) || (!u0Var.m9413() && ((Token$TokenType) u0Var.f14322) != Token$TokenType.Character))) {
                    z = u0Var.m9416();
                }
            }
        }
        return (z ? this.f18590 : qv0.f12538).mo3549(u0Var, this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006c, code lost:
    
        if (r1.equals("script") == false) goto L21;
     */
    @Override // i.rt2
    /* renamed from: ۦۖۚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo8904(Element element) {
        this.f18590 = qv0.f12528;
        char c = 1;
        this.f18595 = true;
        if (element != null) {
            String normalName = element.normalName();
            Element element2 = new Element(element.tag(), this.f13069);
            this.f18599 = element2;
            element2.attributes().addAll(element.attributes());
            if (element.ownerDocument() != null) {
                this.f13070.quirksMode(element.ownerDocument().quirksMode());
            }
            Tag tag = this.f18599.tag();
            boolean equals = Parser.NamespaceHtml.equals(tag.namespace());
            mq2 m11167 = tag.m11167();
            if (m11167 == null) {
                m11167 = mq2.f9753;
            }
            normalName.getClass();
            switch (normalName.hashCode()) {
                case -1321546630:
                    if (normalName.equals("template")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -907685685:
                    break;
                case 1973234167:
                    if (normalName.equals("plaintext")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    if (equals) {
                        m11167 = mq2.f9753;
                        m11151(qv0.f12543);
                        break;
                    }
                    break;
                case 1:
                    if (!equals) {
                        if (Parser.NamespaceSvg.equals(tag.namespace())) {
                            m11167 = mq2.f9753;
                            break;
                        }
                    } else {
                        m11167 = mq2.f9751;
                        break;
                    }
                    break;
                case 2:
                    if (equals) {
                        m11167 = mq2.f9752;
                        break;
                    }
                    break;
            }
            this.f13077.m9501(m11167);
            this.f13070.appendChild(this.f18599);
            Element element3 = this.f18599;
            this.f13068.add(element3);
            m8903(element3);
            m11162();
            while (true) {
                if (element != null) {
                    if (element instanceof FormElement) {
                        this.f18598 = (FormElement) element;
                    } else {
                        element = element.parent();
                    }
                }
            }
            if (equals && normalName.equals("noscript")) {
                m11134(this.f18599);
            }
        }
    }

    @Override // i.rt2
    /* renamed from: ۦۖۛ */
    public final rt2 mo8905() {
        return new HtmlTreeBuilder();
    }

    @Override // i.rt2
    /* renamed from: ۦۖۡ */
    public final ParseSettings mo8909() {
        return ParseSettings.htmlDefault;
    }

    @Override // i.rt2
    /* renamed from: ۦۖۥ */
    public final void mo8912(Reader reader, String str, Parser parser) {
        super.mo8912(reader, str, parser);
        this.f18590 = qv0.f12528;
        this.f18587 = null;
        this.f18588 = false;
        this.f18589 = null;
        this.f18598 = null;
        this.f18599 = null;
        this.f18593 = new ArrayList();
        this.f18591 = new ArrayList();
        this.f18592 = null;
        this.f18596 = new ArrayList();
        this.f18597 = new pn2(this);
        this.f18594 = true;
        this.O = false;
        this.f18595 = false;
    }

    @Override // i.rt2
    /* renamed from: ۦۖۨ */
    public final List mo8915() {
        Node node;
        Element element = this.f18599;
        if (element != null) {
            List<Node> siblingNodes = element.siblingNodes();
            if (!siblingNodes.isEmpty()) {
                this.f18599.insertChildren(-1, siblingNodes);
            }
            node = this.f18599;
        } else {
            node = this.f13070;
        }
        return node.childNodes();
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final boolean m11131(int i2, String str) {
        ArrayList arrayList = this.f13068;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Element element = (Element) arrayList.get(size);
            Tag tag = element.tag();
            if (Parser.NamespaceHtml.equals(tag.namespace()) && element.normalName().equals(str)) {
                return true;
            }
            if (tag.m11168(i2)) {
                break;
            }
        }
        return false;
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final Element m11132(String str) {
        ArrayList arrayList = this.f13068;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Element element = (Element) arrayList.get(size);
            if (element.elementIs(str, Parser.NamespaceHtml)) {
                return element;
            }
        }
        return null;
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final boolean m11133(String str) {
        ArrayList arrayList = this.f13068;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Element element = (Element) arrayList.get(size);
            if (element.normalName().equals(str)) {
                return true;
            }
            if (!element.tag().m11168(16)) {
                break;
            }
        }
        return false;
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final void m11134(Element element) {
        this.f18592 = new ru0(element, this.f18598);
        this.f18598 = null;
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final void m11135(qv0 qv0Var) {
        if (this.f13076.getErrors().m11164()) {
            this.f13076.getErrors().add(new ParseError(this.f13075, "Unexpected %s token [%s] when in state [%s]", this.f13073.getClass().getSimpleName(), this.f13073, qv0Var));
        }
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final void m11136(Element element) {
        Element element2;
        int maxDepth = this.f13076.getMaxDepth();
        ArrayList arrayList = this.f13068;
        if (maxDepth != Integer.MAX_VALUE) {
            while (arrayList.size() >= maxDepth) {
                Element mo8906 = mo8906();
                if (mo8906 == this.f18589) {
                    this.f18589 = null;
                }
                if (mo8906 == this.f18598) {
                    this.f18598 = null;
                }
                m11146(mo8906);
                if (mo8906.nameIs("template")) {
                    m11144();
                    if (this.f18591.size() > 0) {
                        m11153();
                    }
                    m11162();
                } else {
                    ru0 ru0Var = this.f18592;
                    if (ru0Var != null && mo8906 == ru0Var.f13079) {
                        m11163();
                    }
                }
            }
        }
        if (this.f18598 != null && element.tag().f18620.equals(Parser.NamespaceHtml) && StringUtil.inSorted(element.normalName(), f18584)) {
            this.f18598.addElement(element);
        }
        if (this.f13076.getErrors().m11164() && element.hasAttr("xmlns") && !element.attr("xmlns").equals(element.tag().namespace())) {
            m8914("Invalid xmlns attribute [%s] on tag [%s]", element.attr("xmlns"), element.tagName());
        }
        Element m8917 = m8917();
        if (this.O && StringUtil.inSorted(m8917.normalName(), bd3.f3211)) {
            Element m11132 = m11132("table");
            boolean z = false;
            if (m11132 == null) {
                element2 = (Element) arrayList.get(0);
            } else if (m11132.parent() != null) {
                element2 = m11132.parent();
                z = true;
            } else {
                element2 = m11140(m11132);
            }
            if (z) {
                Validate.notNull(m11132);
                m11132.before((Node) element);
            } else {
                element2.appendChild(element);
            }
        } else {
            m8917.appendChild(element);
        }
        arrayList.add(element);
        m8903(element);
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final void m11137() {
        ru0 ru0Var = (ru0) Validate.expectNotNull(this.f18592, "Bug: noscript fallback closed with no island state", new Object[0]);
        ArrayList arrayList = this.f13068;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                size = -1;
                break;
            } else if (arrayList.get(size) == ru0Var.f13079) {
                break;
            } else {
                size--;
            }
        }
        if (size == -1) {
            m11135(this.f18590);
        } else {
            if (vs1.m9742(1, arrayList) != ru0Var.f13079) {
                m11135(this.f18590);
            }
            while (arrayList.size() > size) {
                mo8906();
            }
        }
        m11163();
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final void m11138(String str) {
        while (m8911() && m8910().tag().m11168(32)) {
            if (str != null && m8908(str, Parser.NamespaceHtml)) {
                return;
            } else {
                mo8906();
            }
        }
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final void m11139(boolean z) {
        int i2 = z ? 64 : 32;
        while (m8911() && m8910().tag().m11168(i2)) {
            mo8906();
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final Element m11140(Element element) {
        ArrayList arrayList = this.f13068;
        if (!arrayList.contains(element)) {
            return null;
        }
        for (int size = arrayList.size() - 1; size > 0; size--) {
            if (((Element) arrayList.get(size)) == element) {
                return (Element) arrayList.get(size - 1);
            }
        }
        return null;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m11141(Element element) {
        int size = this.f18593.size();
        int i2 = size - 13;
        int i3 = 0;
        if (i2 < 0) {
            i2 = 0;
        }
        for (int i4 = size - 1; i4 >= i2; i4--) {
            Element element2 = (Element) this.f18593.get(i4);
            if (element2 == null) {
                return;
            }
            if (element.normalName().equals(element2.normalName()) && element.attributes().equals(element2.attributes())) {
                i3++;
            }
            if (i3 == 3) {
                this.f18593.remove(i4);
                return;
            }
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final void m11142() {
        m11145("table", "template");
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final Element m11143(qn2 qn2Var, String str, boolean z) {
        Attributes attributes = qn2Var.f12974;
        if (attributes != null && !attributes.isEmpty()) {
            if (!z && !this.f13074.f18605) {
                attributes.normalize();
            }
            if (attributes.deduplicate(this.f13074) > 0) {
                m8914("Dropped duplicate attribute(s) in tag [%s]", qn2Var.f12972);
            }
            qn2Var.m8844(z ? ParseSettings.preserveCase : this.f13074);
        }
        Tag m11173 = this.f13071.m11173(qn2Var.f12975.m5364(), qn2Var.f12972, str, (z ? ParseSettings.preserveCase : this.f13074).preserveTagCase());
        return m11173.normalName().equals("form") ? new FormElement(m11173, null, attributes) : new Element(m11173, null, attributes);
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m11144() {
        while (!this.f18593.isEmpty()) {
            int size = this.f18593.size();
            if ((size > 0 ? (Element) this.f18593.remove(size - 1) : null) == null) {
                return;
            }
        }
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final void m11145(String... strArr) {
        ArrayList arrayList = this.f13068;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Element element = (Element) arrayList.get(size);
            if (Parser.NamespaceHtml.equals(element.tag().namespace()) && (StringUtil.in(element.normalName(), strArr) || element.nameIs("html"))) {
                return;
            }
            mo8906();
        }
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public final void m11146(Element element) {
        for (int size = this.f18593.size() - 1; size >= 0; size--) {
            if (((Element) this.f18593.get(size)) == element) {
                this.f18593.remove(size);
                return;
            }
        }
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public final void m11147(Element element) {
        ArrayList arrayList = this.f13068;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((Element) arrayList.get(size)) == element) {
                arrayList.remove(size);
                m8902(element);
                return;
            }
        }
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public final void m11148() {
        boolean z = true;
        Element element = this.f18593.size() > 0 ? (Element) vs1.m9742(1, this.f18593) : null;
        if (element == null) {
            return;
        }
        ArrayList arrayList = this.f13068;
        if (arrayList.contains(element)) {
            return;
        }
        int size = this.f18593.size();
        int i2 = size - 12;
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = size - 1;
        int i4 = i3;
        while (i4 != i2) {
            i4--;
            element = (Element) this.f18593.get(i4);
            if (element == null || arrayList.contains(element)) {
                z = false;
                break;
            }
        }
        while (true) {
            if (!z) {
                i4++;
                element = (Element) this.f18593.get(i4);
            }
            Validate.notNull(element);
            Element m11129 = m11129(element);
            m11136(m11129);
            this.f18593.set(i4, m11129);
            if (i4 == i3) {
                return;
            } else {
                z = false;
            }
        }
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final boolean m11149(String str) {
        return m11132(str) != null;
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final boolean m11150(String[] strArr) {
        ArrayList arrayList = this.f13068;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!StringUtil.inSorted(((Element) arrayList.get(size)).normalName(), strArr)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public final void m11151(qv0 qv0Var) {
        this.f18591.add(qv0Var);
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final void m11152(String str) {
        for (int size = this.f13068.size() - 1; size >= 0 && !mo8906().elementIs(str, Parser.NamespaceHtml); size--) {
        }
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public final void m11153() {
        if (this.f18591.size() > 0) {
        }
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final Element m11154(qn2 qn2Var) {
        Element m11143 = m11143(qn2Var, Parser.NamespaceHtml, false);
        m11136(m11143);
        if (qn2Var.f12973) {
            Tag tag = m11143.tag();
            tag.f18622 |= Tag.SeenSelfClose;
            if (!tag.isEmpty()) {
                if (tag.isKnownTag() && tag.isSelfClosing()) {
                    this.f13077.m9501(mq2.f9753);
                    un2 un2Var = this.f13077;
                    pn2 pn2Var = this.f18597;
                    pn2Var.mo6777();
                    pn2Var.m8845(m11143.tagName());
                    un2Var.m9505(pn2Var);
                } else {
                    un2 un2Var2 = this.f13077;
                    Object[] objArr = {tag.normalName()};
                    ParseErrorList parseErrorList = un2Var2.f14773;
                    if (parseErrorList.m11164()) {
                        parseErrorList.add(new ParseError(un2Var2.f14774, "Tag [%s] cannot be self-closing; not a void tag", objArr));
                    }
                }
            }
        }
        if (m11143.tag().isEmpty()) {
            mo8906();
        }
        return m11143;
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final void m11155(mn2 mn2Var) {
        m11156(mn2Var, m8917());
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final void m11156(mn2 mn2Var, Element element) {
        Comment comment = new Comment(mn2Var.f9719.m5364());
        element.appendChild(comment);
        m8903(comment);
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final void m11157(qn2 qn2Var, String str) {
        Element m11143 = m11143(qn2Var, str, true);
        m11136(m11143);
        if (qn2Var.f12973) {
            m11143.tag().f18622 |= Tag.SeenSelfClose;
            mo8906();
        }
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final void m11158(qn2 qn2Var, boolean z, boolean z2) {
        FormElement formElement = (FormElement) m11143(qn2Var, Parser.NamespaceHtml, false);
        if (!z2 || !m11149("template")) {
            this.f18598 = formElement;
        }
        m11136(formElement);
        if (z) {
            return;
        }
        mo8906();
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final Element m11159(qn2 qn2Var) {
        Element m11143 = m11143(qn2Var, Parser.NamespaceHtml, false);
        m11136(m11143);
        mo8906();
        return m11143;
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final void m11160(ln2 ln2Var, Element element) {
        String m5364 = ln2Var.f9061.m5364();
        Node cDataNode = ln2Var instanceof kn2 ? new CDataNode(m5364) : element.tag().is(Tag.Data) ? new DataNode(m5364) : new TextNode(m5364);
        element.appendChild(cDataNode);
        m8903(cDataNode);
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final void m11161(ln2 ln2Var, boolean z) {
        fd1 fd1Var = ln2Var.f9061;
        String m5364 = fd1Var.m5364();
        if (m5364.indexOf(0) != -1) {
            String replace = z ? m5364.replace((char) 0, (char) 65533) : m5364.replace(ln2.f9060, "");
            fd1Var.m5363();
            fd1Var.f5530 = replace;
        }
        m11160(ln2Var, m8917());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:64:0x00f2. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011b A[LOOP:0: B:5:0x0014->B:79:0x011b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0122 A[SYNTHETIC] */
    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m11162() {
        qv0 qv0Var;
        qv0 qv0Var2 = this.f18590;
        ArrayList arrayList = this.f13068;
        if (arrayList.size() == 0) {
            this.f18590 = qv0.f12526;
        }
        int size = arrayList.size() - 1;
        while (size >= 0) {
            boolean z = size == 0;
            Element element = (z && this.f18595) ? this.f18599 : (Element) arrayList.get(size);
            String normalName = (element == null || !Parser.NamespaceHtml.equals(element.tag().namespace())) ? "" : element.normalName();
            normalName.getClass();
            char c = 65535;
            switch (normalName.hashCode()) {
                case -1644953643:
                    if (normalName.equals("frameset")) {
                        c = 0;
                    }
                    switch (c) {
                        case 0:
                            qv0Var = qv0.f12536;
                            this.f18590 = qv0Var;
                            break;
                        case 1:
                            qv0Var = this.f18591.size() > 0 ? (qv0) vs1.m9742(1, this.f18591) : null;
                            Validate.notNull(qv0Var, "Bug: no template insertion mode on stack!");
                            this.f18590 = qv0Var;
                            break;
                        case 2:
                            qv0Var = qv0.f12542;
                            this.f18590 = qv0Var;
                            break;
                        case 3:
                            qv0Var = qv0.f12539;
                            this.f18590 = qv0Var;
                            break;
                        case 4:
                        case 5:
                            if (!z) {
                                qv0Var = qv0.f12545;
                                this.f18590 = qv0Var;
                                break;
                            }
                            if (z) {
                                qv0Var = qv0.f12526;
                                this.f18590 = qv0Var;
                            } else {
                                size--;
                            }
                        case 6:
                            qv0Var = qv0.f12544;
                            this.f18590 = qv0Var;
                            break;
                        case 7:
                            qv0Var = qv0.f12526;
                            this.f18590 = qv0Var;
                            break;
                        case '\b':
                            if (!z) {
                                qv0Var = qv0.f12530;
                                this.f18590 = qv0Var;
                                break;
                            }
                            if (z) {
                            }
                            break;
                        case '\t':
                            qv0Var = this.f18589 == null ? qv0.f12531 : qv0.f12525;
                            this.f18590 = qv0Var;
                            break;
                        case '\n':
                            qv0Var = qv0.f12546;
                            this.f18590 = qv0Var;
                            break;
                        case 11:
                        case '\f':
                        case '\r':
                            qv0Var = qv0.f12540;
                            this.f18590 = qv0Var;
                            break;
                        case 14:
                            qv0Var = qv0.f12541;
                            this.f18590 = qv0Var;
                            break;
                        default:
                            if (z) {
                            }
                            break;
                    }
                    return this.f18590 != qv0Var2;
                case -1321546630:
                    if (normalName.equals("template")) {
                        c = 1;
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                case -906021636:
                    if (normalName.equals("select")) {
                        c = 2;
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                case -636197633:
                    if (normalName.equals("colgroup")) {
                        c = 3;
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                case 3696:
                    if (normalName.equals("td")) {
                        c = 4;
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                case 3700:
                    if (normalName.equals("th")) {
                        c = 5;
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                case 3710:
                    if (normalName.equals("tr")) {
                        c = 6;
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                case 3029410:
                    if (normalName.equals("body")) {
                        c = 7;
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                case 3198432:
                    if (normalName.equals("head")) {
                        c = '\b';
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                case 3213227:
                    if (normalName.equals("html")) {
                        c = '\t';
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                case 110115790:
                    if (normalName.equals("table")) {
                        c = '\n';
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                case 110157846:
                    if (normalName.equals("tbody")) {
                        c = 11;
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                case 110277346:
                    if (normalName.equals("tfoot")) {
                        c = '\f';
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                case 110326868:
                    if (normalName.equals("thead")) {
                        c = '\r';
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                case 552573414:
                    if (normalName.equals("caption")) {
                        c = 14;
                    }
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
                default:
                    switch (c) {
                    }
                    if (this.f18590 != qv0Var2) {
                    }
                    break;
            }
        }
        if (this.f18590 != qv0Var2) {
        }
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final void m11163() {
        ru0 ru0Var = (ru0) Validate.expectNotNull(this.f18592, "Bug: no noscript island state to restore", new Object[0]);
        this.f18592 = null;
        this.f18598 = ru0Var.f13078;
    }
}
