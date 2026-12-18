package org.jsoup.parser;

import i.ie3;
import i.kn2;
import i.ln2;
import i.mn2;
import i.mq2;
import i.nn2;
import i.pn2;
import i.qn2;
import i.rt2;
import i.sn2;
import i.u0;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jsoup.helper.Validate;
import org.jsoup.internal.NamespaceBindings;
import org.jsoup.internal.SharedConstants;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.CDataNode;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Entities;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.nodes.XmlDeclaration;
import org.jsoup.select.Elements;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class XmlTreeBuilder extends rt2 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final NamespaceBindings f18631 = new NamespaceBindings();

    @Override // i.rt2
    public String defaultNamespace() {
        return Parser.NamespaceXml;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0012. Please report as an issue. */
    @Override // i.rt2
    /* renamed from: ۥۡ۬ۗ */
    public final boolean mo8899(u0 u0Var) {
        String str;
        String str2;
        Node node;
        this.f13073 = u0Var;
        int i2 = ie3.f7238[((Token$TokenType) u0Var.f14322).ordinal()];
        ArrayList arrayList = this.f13068;
        Element element = null;
        switch (i2) {
            case 1:
                qn2 qn2Var = (qn2) u0Var;
                Attributes attributes = qn2Var.f12974;
                if (attributes != null) {
                    if (!this.f13074.f18605) {
                        attributes.normalize();
                    }
                    attributes.deduplicate(this.f13074);
                }
                int maxDepth = this.f13076.getMaxDepth();
                if (maxDepth != Integer.MAX_VALUE) {
                    while (arrayList.size() >= maxDepth) {
                        mo8906();
                    }
                }
                NamespaceBindings namespaceBindings = this.f18631;
                namespaceBindings.pushScope();
                if (attributes != null) {
                    namespaceBindings.applyDeclarations(attributes);
                    HashMap hashMap = new HashMap();
                    Iterator<Attribute> it = attributes.iterator();
                    while (it.hasNext()) {
                        Attribute next = it.next();
                        if (!NamespaceBindings.isDeclaration(next.getKey())) {
                            String prefix = next.prefix();
                            if (!prefix.isEmpty() && (str2 = namespaceBindings.get(prefix)) != null) {
                                hashMap.put(SharedConstants.XmlnsAttr.concat(prefix), str2);
                            }
                        }
                    }
                    for (Map.Entry entry : hashMap.entrySet()) {
                        attributes.userData((String) entry.getKey(), entry.getValue());
                    }
                    qn2Var.m8844(this.f13074);
                }
                String m5364 = qn2Var.f12975.m5364();
                String str3 = namespaceBindings.get("");
                int indexOf = m5364.indexOf(58);
                if (indexOf > 0 && (str = namespaceBindings.get(m5364.substring(0, indexOf))) != null) {
                    str3 = str;
                }
                Tag m11173 = this.f13071.m11173(m5364, qn2Var.f12972, str3, this.f13074.preserveTagCase());
                Element element2 = new Element(m11173, null, attributes);
                m8917().appendChild(element2);
                arrayList.add(element2);
                m8903(element2);
                if (qn2Var.f12973) {
                    m11173.f18622 |= Tag.SeenSelfClose;
                } else if (!m11173.isEmpty()) {
                    mq2 m11167 = m11173.m11167();
                    if (m11167 != null) {
                        this.f13077.m9501(m11167);
                    }
                    return true;
                }
                mo8906();
                return true;
            case 2:
                String normalizeTag = this.f13074.normalizeTag(((pn2) u0Var).f12975.m5364());
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        Element element3 = (Element) arrayList.get(size);
                        if (element3.nodeName().equals(normalizeTag)) {
                            element = element3;
                        } else {
                            size--;
                        }
                    }
                }
                if (element != null) {
                    for (int size2 = arrayList.size() - 1; size2 >= 0 && mo8906() != element; size2--) {
                    }
                }
                return true;
            case 3:
                node = new Comment(((mn2) u0Var).f9719.m5364());
                m8917().appendChild(node);
                m8903(node);
                return true;
            case 4:
                ln2 ln2Var = (ln2) u0Var;
                String m53642 = ln2Var.f9061.m5364();
                Node cDataNode = ln2Var instanceof kn2 ? new CDataNode(m53642) : m8917().tag().is(Tag.Data) ? new DataNode(m53642) : new TextNode(m53642);
                m8917().appendChild(cDataNode);
                m8903(cDataNode);
                return true;
            case 5:
                nn2 nn2Var = (nn2) u0Var;
                DocumentType documentType = new DocumentType(this.f13074.normalizeTag(nn2Var.f10322.m5364()), nn2Var.f10320.m5364(), nn2Var.f10321.m5364());
                documentType.setPubSysKey(nn2Var.f10319);
                node = documentType;
                if (nn2Var.f10325) {
                    documentType.setInternalSubset(nn2Var.f10324.m5364());
                    node = documentType;
                }
                m8917().appendChild(node);
                m8903(node);
                return true;
            case 6:
                sn2 sn2Var = (sn2) u0Var;
                XmlDeclaration xmlDeclaration = new XmlDeclaration(sn2Var.f12975.m5364(), sn2Var.f13553);
                node = xmlDeclaration;
                if (sn2Var.f12974 != null) {
                    xmlDeclaration.attributes().addAll(sn2Var.f12974);
                    node = xmlDeclaration;
                }
                m8917().appendChild(node);
                m8903(node);
                return true;
            case 7:
                return true;
            default:
                Validate.fail("Unexpected token type: " + ((Token$TokenType) u0Var.f14322));
                return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.rt2
    /* renamed from: ۦۖۚ */
    public final void mo8904(Element element) {
        if (element != null) {
            mq2 m11167 = element.tag().m11167();
            if (m11167 != null) {
                this.f13077.m9501(m11167);
            }
            Elements parents = element.parents();
            parents.add(0, element);
            for (int size = parents.size() - 1; size >= 0; size--) {
                Element element2 = (Element) parents.get(size);
                if (element2.attributesSize() > 0) {
                    this.f18631.applyDeclarations(element2.attributes());
                }
            }
        }
    }

    @Override // i.rt2
    /* renamed from: ۦۖۛ */
    public final rt2 mo8905() {
        return new XmlTreeBuilder();
    }

    @Override // i.rt2
    /* renamed from: ۦۖۜ */
    public final Element mo8906() {
        this.f18631.popScope();
        return super.mo8906();
    }

    @Override // i.rt2
    /* renamed from: ۦۖۡ */
    public final ParseSettings mo8909() {
        return ParseSettings.preserveCase;
    }

    @Override // i.rt2
    /* renamed from: ۦۖۥ */
    public final void mo8912(Reader reader, String str, Parser parser) {
        super.mo8912(reader, str, parser);
        this.f13070.outputSettings().syntax(Document.OutputSettings.Syntax.xml).escapeMode(Entities.EscapeMode.xhtml).prettyPrint(false);
        NamespaceBindings namespaceBindings = this.f18631;
        namespaceBindings.clear();
        namespaceBindings.put("xml", Parser.NamespaceXml);
        namespaceBindings.put("", Parser.NamespaceXml);
    }

    @Override // i.rt2
    /* renamed from: ۦۖۦ */
    public final TagSet mo8913() {
        return new TagSet();
    }

    @Override // i.rt2
    /* renamed from: ۦۖۨ */
    public final List mo8915() {
        return this.f13070.childNodes();
    }
}
