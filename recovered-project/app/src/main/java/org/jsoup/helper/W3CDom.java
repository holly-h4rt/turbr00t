package org.jsoup.helper;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import javax.xml.xpath.XPathFactoryConfigurationException;
import org.jsoup.internal.NamespaceBindings;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.CDataNode;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.TextNode;
import org.jsoup.nodes.XmlDeclaration;
import org.jsoup.parser.Parser;
import org.jsoup.select.Elements;
import org.jsoup.select.NodeVisitor;
import org.jsoup.select.Selector;
import org.w3c.dom.DOMException;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class W3CDom {
    public static final String SourceProperty = "jsoupSource";
    public static final String XPathFactoryProperty = "javax.xml.xpath.XPathFactory:jsoup";

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f18431 = true;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final DocumentBuilderFactory f18432;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class W3CBuilder implements NodeVisitor {

        /* renamed from: ۦۗ۫, reason: contains not printable characters */
        public static final Pattern f18433 = Pattern.compile("^([^:]+):(.+)$");

        /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
        public Node f18434;

        /* renamed from: ۦۖۖ, reason: contains not printable characters */
        public Document.OutputSettings.Syntax f18435;

        /* renamed from: ۦۖۗ, reason: contains not printable characters */
        public final Element f18436;

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public final org.w3c.dom.Document f18437;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public final NamespaceBindings f18438;

        /* renamed from: ۦۖۜ, reason: contains not printable characters */
        public boolean f18439;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public final NamespaceBindings f18440;

        public W3CBuilder(org.w3c.dom.Document document) {
            NamespaceBindings namespaceBindings = new NamespaceBindings();
            this.f18438 = namespaceBindings;
            NamespaceBindings namespaceBindings2 = new NamespaceBindings();
            this.f18440 = namespaceBindings2;
            this.f18439 = true;
            this.f18435 = Document.OutputSettings.Syntax.xml;
            this.f18437 = document;
            this.f18434 = document;
            namespaceBindings.put("xml", Parser.NamespaceXml);
            namespaceBindings2.put("xml", Parser.NamespaceXml);
            this.f18436 = (Element) document.getUserData("jsoupContextSource");
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
        
            if (r8.tag().prefix().isEmpty() != false) goto L18;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00b3  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x00da  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // org.jsoup.select.NodeVisitor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void head(org.jsoup.nodes.Node node, int i2) {
            Node createProcessingInstruction;
            String wholeData;
            Node createComment;
            org.jsoup.nodes.Node node2;
            org.jsoup.nodes.Node node3;
            org.jsoup.nodes.Node node4;
            String str;
            Iterator<Attribute> it;
            Iterator<Attribute> it2;
            boolean z = node instanceof Element;
            org.w3c.dom.Document document = this.f18437;
            if (!z) {
                try {
                    if (node instanceof DocumentType) {
                        DocumentType documentType = (DocumentType) node;
                        createProcessingInstruction = document.getImplementation().createDocumentType(documentType.name(), documentType.publicId(), documentType.systemId());
                        node2 = documentType;
                    } else if (node instanceof CDataNode) {
                        CDataNode cDataNode = (CDataNode) node;
                        try {
                            m11040(document.createCDATASection(cDataNode.getWholeText()), cDataNode);
                            return;
                        } catch (DOMException unused) {
                            wholeData = cDataNode.getWholeText();
                            node4 = cDataNode;
                        }
                    } else if (node instanceof TextNode) {
                        wholeData = ((TextNode) node).getWholeText();
                        node4 = node;
                    } else if (node instanceof Comment) {
                        createComment = document.createComment(((Comment) node).getData());
                        node3 = node;
                        m11040(createComment, node3);
                    } else if (node instanceof DataNode) {
                        wholeData = ((DataNode) node).getWholeData();
                        node4 = node;
                    } else {
                        if (!(node instanceof XmlDeclaration)) {
                            return;
                        }
                        XmlDeclaration xmlDeclaration = (XmlDeclaration) node;
                        if (!xmlDeclaration.outerHtml().startsWith("<?") || xmlDeclaration.name().equalsIgnoreCase("xml")) {
                            return;
                        }
                        createProcessingInstruction = document.createProcessingInstruction(xmlDeclaration.name(), xmlDeclaration.getWholeDeclaration());
                        node2 = xmlDeclaration;
                    }
                    m11040(createProcessingInstruction, node2);
                    return;
                } catch (DOMException unused2) {
                    return;
                }
            }
            Element element = (Element) node;
            NamespaceBindings namespaceBindings = this.f18438;
            if (i2 == 0) {
                Elements parents = element.parents();
                for (int size = parents.size() - 1; size >= 0; size--) {
                    Element element2 = (Element) parents.get(size);
                    if (element2.attributesSize() > 0) {
                        namespaceBindings.applyDeclarations(element2.attributes());
                    }
                }
            }
            namespaceBindings.pushScope();
            this.f18440.pushScope();
            namespaceBindings.applyDeclarations(element.attributes());
            if (this.f18439) {
                str = element.tag().namespace();
                if (Parser.NamespaceXml.equals(str)) {
                }
                String m11038 = m11038(element.tagName(), Document.OutputSettings.Syntax.xml);
                if (str == null) {
                    try {
                        if (m11038.contains(":")) {
                            str = "";
                        }
                    } catch (DOMException unused3) {
                        wholeData = "<" + m11038 + ">";
                        node4 = element;
                    }
                }
                org.w3c.dom.Element createElementNS = document.createElementNS(str, m11038);
                Attributes attributes = element.attributes();
                it = attributes.iterator();
                while (it.hasNext()) {
                    Attribute next = it.next();
                    if (NamespaceBindings.isDeclaration(next.getKey())) {
                        try {
                            m11041(createElementNS, next, this.f18435);
                        } catch (DOMException unused4) {
                            Document.OutputSettings.Syntax syntax = this.f18435;
                            Document.OutputSettings.Syntax syntax2 = Document.OutputSettings.Syntax.xml;
                            if (syntax != syntax2) {
                                try {
                                    m11041(createElementNS, next, syntax2);
                                } catch (DOMException unused5) {
                                }
                            }
                        }
                    }
                }
                it2 = attributes.iterator();
                while (it2.hasNext()) {
                    Attribute next2 = it2.next();
                    if (!NamespaceBindings.isDeclaration(next2.getKey())) {
                        try {
                            m11041(createElementNS, next2, this.f18435);
                        } catch (DOMException unused6) {
                            Document.OutputSettings.Syntax syntax3 = this.f18435;
                            Document.OutputSettings.Syntax syntax4 = Document.OutputSettings.Syntax.xml;
                            if (syntax3 != syntax4) {
                                try {
                                    m11041(createElementNS, next2, syntax4);
                                } catch (DOMException unused7) {
                                }
                            }
                        }
                    }
                }
                m11040(createElementNS, element);
                if (element == this.f18436) {
                    document.setUserData("jsoupContextNode", createElementNS, null);
                }
                this.f18434 = createElementNS;
                return;
            }
            str = null;
            String m110382 = m11038(element.tagName(), Document.OutputSettings.Syntax.xml);
            if (str == null) {
            }
            org.w3c.dom.Element createElementNS2 = document.createElementNS(str, m110382);
            Attributes attributes2 = element.attributes();
            it = attributes2.iterator();
            while (it.hasNext()) {
            }
            it2 = attributes2.iterator();
            while (it2.hasNext()) {
            }
            m11040(createElementNS2, element);
            if (element == this.f18436) {
            }
            this.f18434 = createElementNS2;
            return;
            createComment = document.createTextNode(wholeData);
            node3 = node4;
            m11040(createComment, node3);
        }

        @Override // org.jsoup.select.NodeVisitor
        public void tail(org.jsoup.nodes.Node node, int i2) {
            boolean z = node instanceof Element;
            if (z && this.f18434.getUserData(W3CDom.SourceProperty) == node && this.f18434.getParentNode() != null) {
                this.f18434 = this.f18434.getParentNode();
            }
            if (z) {
                this.f18438.popScope();
                this.f18440.popScope();
            }
        }

        /* renamed from: ۦۖ۠, reason: contains not printable characters */
        public final String m11037(String str) {
            if (m11039(str)) {
                return str;
            }
            String concat = StringUtil.concat('_', str);
            return m11039(concat) ? concat : Attribute.getValidKey(str.replace(':', '_'), Document.OutputSettings.Syntax.xml);
        }

        /* renamed from: ۦۖۢ, reason: contains not printable characters */
        public final String m11038(String str, Document.OutputSettings.Syntax syntax) {
            String validKey = Attribute.getValidKey(str, syntax);
            if (validKey.indexOf(58) == -1) {
                return validKey;
            }
            Matcher matcher = f18433.matcher(validKey);
            if (!matcher.matches()) {
                return m11037(validKey.replace(':', '_'));
            }
            return m11037(matcher.group(1)) + ':' + m11037(matcher.group(2));
        }

        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        public final boolean m11039(String str) {
            try {
                this.f18437.createAttributeNS("undefined", "p:" + str);
                return true;
            } catch (DOMException unused) {
                return false;
            }
        }

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final void m11040(Node node, org.jsoup.nodes.Node node2) {
            node.setUserData(W3CDom.SourceProperty, node2, null);
            this.f18434.appendChild(node);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
        
            if (r4.isEmpty() != false) goto L16;
         */
        /* renamed from: ۦۖ۬, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m11041(org.w3c.dom.Element element, Attribute attribute, Document.OutputSettings.Syntax syntax) {
            String str;
            String m11038 = m11038(attribute.getKey(), syntax);
            String declarationPrefix = NamespaceBindings.declarationPrefix(m11038);
            NamespaceBindings namespaceBindings = this.f18440;
            if (declarationPrefix != null) {
                String value = attribute.getValue();
                if (this.f18439) {
                    element.setAttributeNS("http://www.w3.org/2000/xmlns/", m11038, value);
                } else {
                    element.setAttribute(m11038, value);
                }
                namespaceBindings.put(declarationPrefix, attribute.getValue());
                return;
            }
            int indexOf = m11038.indexOf(58);
            if (indexOf == -1) {
                element.setAttribute(m11038, attribute.getValue());
                return;
            }
            String substring = m11038.substring(0, indexOf);
            String prefix = attribute.prefix();
            boolean z = this.f18439;
            NamespaceBindings namespaceBindings2 = this.f18438;
            if (z) {
                str = attribute.namespace();
            }
            str = namespaceBindings2.get(prefix);
            if (str == null || str.isEmpty()) {
                str = "undefined";
            }
            boolean z2 = this.f18439;
            String value2 = attribute.getValue();
            if (z2) {
                element.setAttributeNS(str, m11038, value2);
            } else {
                element.setAttribute(m11038, value2);
            }
            if (str.equals(namespaceBindings.get(substring))) {
                return;
            }
            String concat = "xmlns:".concat(substring);
            if (this.f18439) {
                element.setAttributeNS("http://www.w3.org/2000/xmlns/", concat, str);
            } else {
                element.setAttribute(concat, str);
            }
            namespaceBindings.put(substring, str);
        }
    }

    public W3CDom() {
        DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
        this.f18432 = newInstance;
        newInstance.setNamespaceAware(true);
    }

    public static HashMap<String, String> OutputHtml() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("method", "html");
        return hashMap;
    }

    public static HashMap<String, String> OutputXml() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("method", "xml");
        return hashMap;
    }

    public static String asString(org.w3c.dom.Document document, Map<String, String> map) {
        String str;
        try {
            DOMSource dOMSource = new DOMSource(document);
            StringWriter stringWriter = new StringWriter();
            StreamResult streamResult = new StreamResult(stringWriter);
            Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
            if (map != null) {
                Properties properties = new Properties();
                properties.putAll(map);
                newTransformer.setOutputProperties(properties);
            }
            if (document.getDoctype() != null) {
                org.w3c.dom.DocumentType doctype = document.getDoctype();
                if (!StringUtil.isBlank(doctype.getPublicId())) {
                    newTransformer.setOutputProperty("doctype-public", doctype.getPublicId());
                }
                if (!StringUtil.isBlank(doctype.getSystemId())) {
                    str = doctype.getSystemId();
                } else if (doctype.getName().equalsIgnoreCase("html") && StringUtil.isBlank(doctype.getPublicId()) && StringUtil.isBlank(doctype.getSystemId())) {
                    str = "about:legacy-compat";
                }
                newTransformer.setOutputProperty("doctype-system", str);
            }
            newTransformer.transform(dOMSource, streamResult);
            return stringWriter.toString();
        } catch (TransformerException e) {
            throw new IllegalStateException(e);
        }
    }

    public static org.w3c.dom.Document convert(Document document) {
        return new W3CDom().fromJsoup(document);
    }

    public String asString(org.w3c.dom.Document document) {
        return asString(document, null);
    }

    public Node contextNode(org.w3c.dom.Document document) {
        return (Node) document.getUserData("jsoupContextNode");
    }

    public void convert(Document document, org.w3c.dom.Document document2) {
        convert((Element) document, document2);
    }

    public void convert(Element element, org.w3c.dom.Document document) {
        W3CBuilder w3CBuilder = new W3CBuilder(document);
        w3CBuilder.f18439 = this.f18431;
        Document ownerDocument = element.ownerDocument();
        if (ownerDocument != null) {
            if (!StringUtil.isBlank(ownerDocument.location())) {
                document.setDocumentURI(ownerDocument.location());
            }
            w3CBuilder.f18435 = ownerDocument.outputSettings().syntax();
        }
        if (!(element instanceof Document)) {
            w3CBuilder.traverse(element);
            return;
        }
        Document document2 = (Document) element;
        Element firstElementChild = document2.firstElementChild();
        for (org.jsoup.nodes.Node node : document2.childNodes()) {
            if (node == firstElementChild || (node instanceof DocumentType) || (node instanceof Comment) || (node instanceof XmlDeclaration)) {
                w3CBuilder.traverse(node);
            }
        }
    }

    public org.w3c.dom.Document fromJsoup(Document document) {
        return fromJsoup((Element) document);
    }

    public org.w3c.dom.Document fromJsoup(Element element) {
        Validate.notNull(element);
        try {
            org.w3c.dom.Document newDocument = this.f18432.newDocumentBuilder().newDocument();
            Document ownerDocument = element.ownerDocument();
            newDocument.setXmlStandalone(true);
            newDocument.setUserData("jsoupContextSource", element instanceof Document ? element.firstElementChild() : element, null);
            if (ownerDocument != null) {
                element = ownerDocument;
            }
            convert(element, newDocument);
            return newDocument;
        } catch (ParserConfigurationException e) {
            throw new IllegalStateException(e);
        }
    }

    public W3CDom namespaceAware(boolean z) {
        this.f18431 = z;
        this.f18432.setNamespaceAware(z);
        return this;
    }

    public boolean namespaceAware() {
        return this.f18431;
    }

    public NodeList selectXpath(String str, org.w3c.dom.Document document) {
        return selectXpath(str, (Node) document);
    }

    public NodeList selectXpath(String str, Node node) {
        Validate.notEmptyParam(str, "xpath");
        Validate.notNullParam(node, "contextNode");
        try {
            NodeList nodeList = (NodeList) (System.getProperty(XPathFactoryProperty) != null ? XPathFactory.newInstance("jsoup") : XPathFactory.newInstance()).newXPath().compile(str).evaluate(node, XPathConstants.NODESET);
            Validate.notNull(nodeList);
            return nodeList;
        } catch (XPathExpressionException | XPathFactoryConfigurationException e) {
            throw new Selector.SelectorParseException(e, "Could not evaluate XPath query [%s]: %s", str, e.getMessage());
        }
    }

    public <T extends org.jsoup.nodes.Node> List<T> sourceNodes(NodeList nodeList, Class<T> cls) {
        Validate.notNull(nodeList);
        Validate.notNull(cls);
        ArrayList arrayList = new ArrayList(nodeList.getLength());
        for (int i2 = 0; i2 < nodeList.getLength(); i2++) {
            Object userData = nodeList.item(i2).getUserData(SourceProperty);
            if (cls.isInstance(userData)) {
                arrayList.add(cls.cast(userData));
            }
        }
        return arrayList;
    }
}
