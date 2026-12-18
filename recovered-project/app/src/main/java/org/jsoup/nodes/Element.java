package org.jsoup.nodes;

import i.f30;
import i.l50;
import i.mz;
import i.re0;
import i.rk;
import i.se0;
import i.vd0;
import i.w4;
import i.z80;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Spliterators;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.jsoup.helper.Regex;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.QuietAppendable;
import org.jsoup.internal.SharedConstants;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Tag;
import org.jsoup.parser.TokenQueue;
import org.jsoup.select.Collector;
import org.jsoup.select.Elements;
import org.jsoup.select.Evaluator;
import org.jsoup.select.NodeFilter;
import org.jsoup.select.NodeVisitor;
import org.jsoup.select.Nodes;
import org.jsoup.select.Selector;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Element extends Node implements Iterable<Element> {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final List f18517 = Collections.EMPTY_LIST;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final se0 f18518 = new se0(0);

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final String f18519 = "/baseUri";

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public se0 f18520;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Attributes f18521;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Tag f18522;

    public Element(String str) {
        this(str, Parser.NamespaceHtml);
    }

    public Element(String str, String str2) {
        this(Tag.valueOf(str, str2, ParseSettings.preserveCase), (String) null);
    }

    public Element(Tag tag, String str) {
        this(tag, str, null);
    }

    public Element(Tag tag, String str, Attributes attributes) {
        Validate.notNull(tag);
        this.f18520 = f18518;
        this.f18521 = attributes;
        this.f18522 = tag;
        if (StringUtil.isBlank(str)) {
            return;
        }
        setBaseUri(str);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static int m11070(int i2, int i3, String str) {
        while (i2 < i3 && !StringUtil.isWhitespace(str.charAt(i2))) {
            i2++;
        }
        return i2;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m11071(StringBuilder sb, TextNode textNode) {
        String wholeText = textNode.getWholeText();
        Element element = textNode.f18537;
        if (element != null) {
            int i2 = 0;
            while (!element.f18522.preserveWhitespace()) {
                element = element.parent();
                i2++;
                if (i2 < 6 && element != null) {
                }
            }
            sb.append(wholeText);
        }
        if (!(textNode instanceof CDataNode)) {
            StringUtil.appendNormalisedWhitespace(sb, wholeText, TextNode.m11098(sb));
            return;
        }
        sb.append(wholeText);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static int m11072(int i2, int i3, String str) {
        while (i2 < i3 && StringUtil.isWhitespace(str.charAt(i2))) {
            i2++;
        }
        return i2;
    }

    public Element addClass(String str) {
        Validate.notNull(str);
        Set<String> classNames = classNames();
        classNames.add(str);
        classNames(classNames);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Element after(String str) {
        return (Element) super.after(str);
    }

    @Override // org.jsoup.nodes.Node
    public Element after(Node node) {
        return (Element) super.after(node);
    }

    public Element append(String str) {
        Validate.notNull(str);
        m11094((Node[]) a.m11101(this).parseFragmentInput(str, this, baseUri()).toArray(new Node[0]));
        return this;
    }

    public Element appendChild(Node node) {
        Validate.notNull(node);
        node.getClass();
        Validate.notNull(this);
        m11092(node);
        Element element = node.f18537;
        if (element != null) {
            element.mo11086(node);
        }
        node.f18537 = this;
        mo11077();
        this.f18520.add(node);
        node.f18538 = this.f18520.size() - 1;
        return this;
    }

    public Element appendChildren(Collection<? extends Node> collection) {
        insertChildren(-1, collection);
        return this;
    }

    public Element appendElement(String str) {
        return appendElement(str, this.f18522.namespace());
    }

    public Element appendElement(String str, String str2) {
        Parser m11101 = a.m11101(this);
        Element element = new Element(m11101.tagSet().valueOf(str, str2, m11101.settings()), baseUri());
        appendChild(element);
        return element;
    }

    public Element appendText(String str) {
        Validate.notNull(str);
        appendChild(new TextNode(str));
        return this;
    }

    public Element appendTo(Element element) {
        Validate.notNull(element);
        element.appendChild(this);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Element attr(String str, String str2) {
        super.attr(str, str2);
        return this;
    }

    public Element attr(String str, boolean z) {
        attributes().put(str, z);
        return this;
    }

    public Attribute attribute(String str) {
        if (mo11079()) {
            return attributes().attribute(str);
        }
        return null;
    }

    @Override // org.jsoup.nodes.Node
    public Attributes attributes() {
        Attributes attributes = this.f18521;
        if (attributes != null) {
            return attributes;
        }
        Attributes attributes2 = new Attributes();
        this.f18521 = attributes2;
        return attributes2;
    }

    @Override // org.jsoup.nodes.Node
    public String baseUri() {
        String str;
        while (true) {
            if (this == null) {
                str = null;
                break;
            }
            Attributes attributes = this.f18521;
            if (attributes != null) {
                String str2 = f18519;
                if (attributes.hasKey(str2)) {
                    str = this.f18521.get(str2);
                    break;
                }
            }
            this = this.parent();
        }
        return str == null ? "" : str;
    }

    @Override // org.jsoup.nodes.Node
    public Element before(String str) {
        return (Element) super.before(str);
    }

    @Override // org.jsoup.nodes.Node
    public Element before(Node node) {
        return (Element) super.before(node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int, boolean] */
    public Element child(int i2) {
        Validate.isTrue((~i2) >>> 31, "Index must be >= 0");
        List m11075 = m11075();
        if (m11075 != null) {
            return (Element) m11075.get(i2);
        }
        int size = this.f18520.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Node node = (Node) this.f18520.get(i4);
            if (node instanceof Element) {
                int i5 = i3 + 1;
                if (i3 == i2) {
                    return (Element) node;
                }
                i3 = i5;
            }
        }
        l50.m6673(f30.m5276(i2, "No child at index: "));
        return null;
    }

    @Override // org.jsoup.nodes.Node
    public int childNodeSize() {
        return this.f18520.size();
    }

    public Elements children() {
        return new Elements((List<Element>) m11073());
    }

    public int childrenSize() {
        if (childNodeSize() == 0) {
            return 0;
        }
        return m11073().size();
    }

    public List<String> classList() {
        String ignoreCase;
        int length;
        int m11072;
        Attributes attributes = this.f18521;
        if (attributes == null || (m11072 = m11072(0, (length = (ignoreCase = attributes.getIgnoreCase("class")).length()), ignoreCase)) == length) {
            return Collections.EMPTY_LIST;
        }
        int m11070 = m11070(m11072, length, ignoreCase);
        String substring = (m11072 == 0 && m11070 == ignoreCase.length()) ? ignoreCase : ignoreCase.substring(m11072, m11070);
        int m110722 = m11072(m11070, length, ignoreCase);
        if (m110722 == length) {
            return Collections.singletonList(substring);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(substring);
        do {
            int m110702 = m11070(m110722, length, ignoreCase);
            arrayList.add((m110722 == 0 && m110702 == ignoreCase.length()) ? ignoreCase : ignoreCase.substring(m110722, m110702));
            m110722 = m11072(m110702, length, ignoreCase);
        } while (m110722 < length);
        return Collections.unmodifiableList(arrayList);
    }

    public String className() {
        return attr("class").trim();
    }

    public Set<String> classNames() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(4);
        Attributes attributes = this.f18521;
        if (attributes != null) {
            String ignoreCase = attributes.getIgnoreCase("class");
            int length = ignoreCase.length();
            int i2 = 0;
            while (i2 < length) {
                int m11072 = m11072(i2, length, ignoreCase);
                if (m11072 == length) {
                    break;
                }
                int m11070 = m11070(m11072, length, ignoreCase);
                linkedHashSet.add((m11072 == 0 && m11070 == ignoreCase.length()) ? ignoreCase : ignoreCase.substring(m11072, m11070));
                i2 = m11070;
            }
        }
        return linkedHashSet;
    }

    public Element classNames(Set<String> set) {
        Validate.notNull(set);
        if (set.isEmpty()) {
            attributes().remove("class");
        } else {
            attributes().put("class", StringUtil.join(set, " "));
        }
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Element clearAttributes() {
        if (this.f18521 != null) {
            super.clearAttributes();
            if (this.f18521.f18498 == 0) {
                this.f18521 = null;
            }
        }
        return this;
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Element mo11066clone() {
        return (Element) super.mo11066clone();
    }

    public Element closest(String str) {
        return closest(Selector.evaluatorOf(str));
    }

    public Element closest(Evaluator evaluator) {
        Validate.notNull(evaluator);
        Element root = root();
        while (!evaluator.matches(root, this)) {
            this = this.parent();
            if (this == null) {
                return null;
            }
        }
        return this;
    }

    public String cssSelector() {
        Document ownerDocument = ownerDocument();
        String m11080 = m11080(ownerDocument);
        if (!m11080.isEmpty()) {
            return m11080;
        }
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        while (true) {
            if (this == null || (this instanceof Document)) {
                break;
            }
            String m110802 = this.m11080(ownerDocument);
            if (!m110802.isEmpty()) {
                borrowBuilder.insert(0, m110802);
                break;
            }
            String replace = TokenQueue.escapeCssIdentifier(this.tagName()).replace("\\:", "|");
            StringBuilder borrowBuilder2 = StringUtil.borrowBuilder();
            borrowBuilder2.append(replace);
            String str = (String) this.classNames().stream().map(new w4(3)).collect(StringUtil.joining("."));
            if (!str.isEmpty()) {
                borrowBuilder2.append('.');
                borrowBuilder2.append(str);
            }
            if (this.parent() != null && !(this.parent() instanceof Document)) {
                borrowBuilder2.insert(0, " > ");
                if (this.parent().select(borrowBuilder2.toString()).size() > 1) {
                    borrowBuilder2.append(String.format(":nth-child(%d)", Integer.valueOf(this.elementSiblingIndex() + 1)));
                }
            }
            borrowBuilder.insert(0, StringUtil.releaseBuilder(borrowBuilder2));
            this = this.parent();
        }
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    public String data() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        traverse((NodeVisitor) new z80(borrowBuilder, 9));
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    public List<DataNode> dataNodes() {
        return m11074(DataNode.class);
    }

    public Map<String, String> dataset() {
        return attributes().dataset();
    }

    public boolean elementIs(String str, String str2) {
        return this.f18522.normalName().equals(str) && this.f18522.namespace().equals(str2);
    }

    public int elementSiblingIndex() {
        if (parent() == null) {
            return 0;
        }
        List m11073 = parent().m11073();
        int size = m11073.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (m11073.get(i2) == this) {
                return i2;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.jsoup.nodes.Node
    public Element empty() {
        int size = this.f18520.size();
        int i2 = 0;
        while (true) {
            se0 se0Var = this.f18520;
            if (i2 >= size) {
                se0Var.clear();
                return this;
            }
            ((Node) se0Var.get(i2)).f18537 = null;
            i2++;
        }
    }

    public Range endSourceRange() {
        int[] iArr = Range.f18545;
        e mo11088 = mo11088();
        if (mo11088 != null) {
            int i2 = mo11088.f18568;
            int i3 = mo11088.f18566;
            if (i2 != -1) {
                return new Range(mo11088.f18570, i2, i3);
            }
        }
        return Range.f18548;
    }

    public Element expectFirst(String str) {
        return (Element) Validate.expectNotNull(Selector.selectFirst(str, this), parent() != null ? "No elements matched the query '%s' on element '%s'." : "No elements matched the query '%s' in the document.", str, tagName());
    }

    public <T extends Node> T expectFirstNode(String str, Class<T> cls) {
        return (T) Validate.expectNotNull(selectFirstNode(str, cls), parent() != null ? "No nodes matched the query '%s' on element '%s'." : "No nodes matched the query '%s' in the document.", str, tagName());
    }

    @Override // org.jsoup.nodes.Node
    public Element filter(NodeFilter nodeFilter) {
        return (Element) super.filter(nodeFilter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Element firstElementChild() {
        int size = this.f18520.size();
        for (int i2 = 0; i2 < size; i2++) {
            Node node = (Node) this.f18520.get(i2);
            if (node instanceof Element) {
                return (Element) node;
            }
        }
        return null;
    }

    public Element firstElementSibling() {
        return parent() != null ? parent().firstElementChild() : this;
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super Element> consumer) {
        stream().forEach(consumer);
    }

    @Override // org.jsoup.nodes.Node
    public Element forEachNode(Consumer<? super Node> consumer) {
        return (Element) super.forEachNode(consumer);
    }

    @Override // org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ Node forEachNode(Consumer consumer) {
        return forEachNode((Consumer<? super Node>) consumer);
    }

    public Elements getAllElements() {
        return Collector.collect(new Evaluator.AllElements(), this);
    }

    public Element getElementById(String str) {
        Validate.notEmpty(str);
        return Collector.findFirst(new Evaluator.Id(str), this);
    }

    public Elements getElementsByAttribute(String str) {
        Validate.notEmpty(str);
        return Collector.collect(new Evaluator.Attribute(str.trim()), this);
    }

    public Elements getElementsByAttributeStarting(String str) {
        Validate.notEmpty(str);
        return Collector.collect(new Evaluator.AttributeStarting(str.trim()), this);
    }

    public Elements getElementsByAttributeValue(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValue(str, str2), this);
    }

    public Elements getElementsByAttributeValueContaining(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValueContaining(str, str2), this);
    }

    public Elements getElementsByAttributeValueEnding(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValueEnding(str, str2), this);
    }

    public Elements getElementsByAttributeValueMatching(String str, String str2) {
        try {
            return Collector.collect(new Evaluator.AttributeWithValueMatching(str, Regex.compile(str2)), this);
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException(f30.m5292("Pattern syntax error: ", str2), e);
        }
    }

    public Elements getElementsByAttributeValueMatching(String str, Pattern pattern) {
        return Collector.collect(new Evaluator.AttributeWithValueMatching(str, pattern), this);
    }

    public Elements getElementsByAttributeValueNot(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValueNot(str, str2), this);
    }

    public Elements getElementsByAttributeValueStarting(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValueStarting(str, str2), this);
    }

    public Elements getElementsByClass(String str) {
        Validate.notEmpty(str);
        return Collector.collect(new Evaluator.Class(str), this);
    }

    public Elements getElementsByIndexEquals(int i2) {
        return Collector.collect(new Evaluator.IndexEquals(i2), this);
    }

    public Elements getElementsByIndexGreaterThan(int i2) {
        return Collector.collect(new Evaluator.IndexGreaterThan(i2), this);
    }

    public Elements getElementsByIndexLessThan(int i2) {
        return Collector.collect(new Evaluator.IndexLessThan(i2), this);
    }

    public Elements getElementsByTag(String str) {
        Validate.notEmpty(str);
        return Collector.collect(new Evaluator.Tag(Normalizer.normalize(str)), this);
    }

    public Elements getElementsContainingOwnText(String str) {
        return Collector.collect(new Evaluator.ContainsOwnText(str), this);
    }

    public Elements getElementsContainingText(String str) {
        return Collector.collect(new Evaluator.ContainsText(str), this);
    }

    public Elements getElementsMatchingOwnText(String str) {
        try {
            return Collector.collect(new Evaluator.MatchesOwn(Regex.compile(str)), this);
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException(f30.m5292("Pattern syntax error: ", str), e);
        }
    }

    public Elements getElementsMatchingOwnText(Pattern pattern) {
        return Collector.collect(new Evaluator.MatchesOwn(pattern), this);
    }

    public Elements getElementsMatchingText(String str) {
        try {
            return Collector.collect(new Evaluator.Matches(Regex.compile(str)), this);
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException(f30.m5292("Pattern syntax error: ", str), e);
        }
    }

    public Elements getElementsMatchingText(Pattern pattern) {
        return Collector.collect(new Evaluator.Matches(pattern), this);
    }

    public boolean hasClass(String str) {
        String str2;
        Attributes attributes = this.f18521;
        if (attributes == null) {
            return false;
        }
        String ignoreCase = attributes.getIgnoreCase("class");
        int length = ignoreCase.length();
        int length2 = str.length();
        if (length == 0 || length < length2) {
            return false;
        }
        if (length == length2) {
            return str.equalsIgnoreCase(ignoreCase);
        }
        int i2 = 0;
        while (i2 < length) {
            int m11072 = m11072(i2, length, ignoreCase);
            if (m11072 == length) {
                return false;
            }
            int m11070 = m11070(m11072, length, ignoreCase);
            if (m11070 - m11072 == length2) {
                str2 = str;
                if (ignoreCase.regionMatches(true, m11072, str2, 0, length2)) {
                    return true;
                }
            } else {
                str2 = str;
            }
            str = str2;
            i2 = m11070;
        }
        return false;
    }

    public boolean hasText() {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        filter((NodeFilter) new rk(atomicBoolean));
        return atomicBoolean.get();
    }

    @Override // org.jsoup.nodes.Node
    public <T extends Appendable> T html(T t) {
        QuietAppendable wrap = QuietAppendable.wrap(t);
        Node firstChild = firstChild();
        if (firstChild != null) {
            d m11109 = d.m11109(firstChild, wrap);
            while (firstChild != null) {
                m11109.traverse(firstChild);
                firstChild = firstChild.nextSibling();
            }
        }
        return t;
    }

    public String html() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        html((Element) borrowBuilder);
        String releaseBuilder = StringUtil.releaseBuilder(borrowBuilder);
        Document ownerDocument = ownerDocument();
        if (ownerDocument == null) {
            ownerDocument = new Document("");
        }
        return ownerDocument.outputSettings().prettyPrint() ? releaseBuilder.trim() : releaseBuilder;
    }

    public Element html(String str) {
        empty();
        append(str);
        return this;
    }

    public String id() {
        Attributes attributes = this.f18521;
        return attributes != null ? attributes.getIgnoreCase("id") : "";
    }

    public Element id(String str) {
        Validate.notNull(str);
        attr("id", str);
        return this;
    }

    public Element insertChildren(int i2, Collection<? extends Node> collection) {
        Validate.notNull(collection, "Children collection to be inserted must not be null.");
        int childNodeSize = childNodeSize();
        if (i2 < 0) {
            i2 += childNodeSize + 1;
        }
        Validate.isTrue(i2 >= 0 && i2 <= childNodeSize, "Insert position out of bounds.");
        m11095(i2, (Node[]) collection.toArray(new Node[0]));
        return this;
    }

    public Element insertChildren(int i2, Node... nodeArr) {
        Validate.notNull(nodeArr, "Children collection to be inserted must not be null.");
        int childNodeSize = childNodeSize();
        if (i2 < 0) {
            i2 += childNodeSize + 1;
        }
        Validate.isTrue(i2 >= 0 && i2 <= childNodeSize, "Insert position out of bounds.");
        m11095(i2, nodeArr);
        return this;
    }

    public boolean is(String str) {
        return is(Selector.evaluatorOf(str));
    }

    public boolean is(Evaluator evaluator) {
        return evaluator.matches(root(), this);
    }

    public boolean isBlock() {
        return this.f18522.isBlock();
    }

    @Override // java.lang.Iterable
    public Iterator<Element> iterator() {
        return new NodeIterator(this, Element.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Element lastElementChild() {
        for (int size = this.f18520.size() - 1; size >= 0; size--) {
            Node node = (Node) this.f18520.get(size);
            if (node instanceof Element) {
                return (Element) node;
            }
        }
        return null;
    }

    public Element lastElementSibling() {
        return parent() != null ? parent().lastElementChild() : this;
    }

    public Elements nextElementSiblings() {
        Elements elements = new Elements();
        if (this.f18537 == null) {
            return elements;
        }
        elements.add(this);
        return elements.nextAll();
    }

    @Override // org.jsoup.nodes.Node
    public String nodeName() {
        return this.f18522.getName();
    }

    @Override // org.jsoup.nodes.Node
    public String nodeValue() {
        return wholeOwnText();
    }

    @Override // org.jsoup.nodes.Node
    public String normalName() {
        return this.f18522.normalName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String ownText() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        for (int i2 = 0; i2 < childNodeSize(); i2++) {
            Node node = (Node) this.f18520.get(i2);
            if (node instanceof TextNode) {
                m11071(borrowBuilder, (TextNode) node);
            } else if (node.nameIs("br") && !TextNode.m11098(borrowBuilder)) {
                borrowBuilder.append(" ");
            }
        }
        return StringUtil.releaseBuilder(borrowBuilder).trim();
    }

    @Override // org.jsoup.nodes.Node
    public final Element parent() {
        return this.f18537;
    }

    public Elements parents() {
        Elements elements = new Elements();
        for (Element parent = parent(); parent != null && !parent.nameIs("#root"); parent = parent.parent()) {
            elements.add(parent);
        }
        return elements;
    }

    public Element prepend(String str) {
        Validate.notNull(str);
        m11095(0, (Node[]) a.m11101(this).parseFragmentInput(str, this, baseUri()).toArray(new Node[0]));
        return this;
    }

    public Element prependChild(Node node) {
        Validate.notNull(node);
        m11095(0, node);
        return this;
    }

    public Element prependChildren(Collection<? extends Node> collection) {
        insertChildren(0, collection);
        return this;
    }

    public Element prependElement(String str) {
        return prependElement(str, this.f18522.namespace());
    }

    public Element prependElement(String str, String str2) {
        Parser m11101 = a.m11101(this);
        Element element = new Element(m11101.tagSet().valueOf(str, str2, m11101.settings()), baseUri());
        prependChild(element);
        return element;
    }

    public Element prependText(String str) {
        Validate.notNull(str);
        prependChild(new TextNode(str));
        return this;
    }

    public Elements previousElementSiblings() {
        Elements elements = new Elements();
        if (this.f18537 == null) {
            return elements;
        }
        elements.add(this);
        return elements.prevAll();
    }

    @Override // org.jsoup.nodes.Node
    public Element removeAttr(String str) {
        return (Element) super.removeAttr(str);
    }

    public Element removeClass(String str) {
        Validate.notNull(str);
        Set<String> classNames = classNames();
        classNames.remove(str);
        classNames(classNames);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Element root() {
        return (Element) super.root();
    }

    public Elements select(String str) {
        return Selector.select(str, this);
    }

    public Elements select(Evaluator evaluator) {
        return Selector.select(evaluator, this);
    }

    public Element selectFirst(String str) {
        return Selector.selectFirst(str, this);
    }

    public Element selectFirst(Evaluator evaluator) {
        return Collector.findFirst(evaluator, this);
    }

    public <T extends Node> T selectFirstNode(String str, Class<T> cls) {
        return (T) selectFirstNode(Selector.evaluatorOf(str), cls);
    }

    public <T extends Node> T selectFirstNode(Evaluator evaluator, Class<T> cls) {
        return (T) Collector.findFirstNode(evaluator, this, cls);
    }

    public Nodes<Node> selectNodes(String str) {
        return selectNodes(str, Node.class);
    }

    public <T extends Node> Nodes<T> selectNodes(String str, Class<T> cls) {
        Validate.notEmpty(str);
        return selectNodes(Selector.evaluatorOf(str), cls);
    }

    public Nodes<Node> selectNodes(Evaluator evaluator) {
        return selectNodes(evaluator, Node.class);
    }

    public <T extends Node> Nodes<T> selectNodes(Evaluator evaluator, Class<T> cls) {
        Validate.notNull(evaluator);
        return Collector.collectNodes(evaluator, this, cls);
    }

    public Stream<Element> selectStream(String str) {
        return Selector.selectStream(str, this);
    }

    public Stream<Element> selectStream(Evaluator evaluator) {
        return Selector.selectStream(evaluator, this);
    }

    public <T extends Node> List<T> selectXpath(String str, Class<T> cls) {
        return a.m11100(str, this, cls);
    }

    public Elements selectXpath(String str) {
        return new Elements((List<Element>) a.m11100(str, this, Element.class));
    }

    @Override // org.jsoup.nodes.Node
    public Element shallowClone() {
        String baseUri = baseUri();
        if (baseUri.isEmpty()) {
            baseUri = null;
        }
        Tag tag = this.f18522;
        Attributes attributes = this.f18521;
        return new Element(tag, baseUri, attributes != null ? attributes.clone() : null);
    }

    public Elements siblingElements() {
        if (this.f18537 == null) {
            return new Elements(0);
        }
        List<Element> m11073 = parent().m11073();
        Elements elements = new Elements(m11073.size() - 1);
        for (Element element : m11073) {
            if (element != this) {
                elements.add(element);
            }
        }
        return elements;
    }

    public Stream<Element> stream() {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new NodeIterator(this, Element.class), 273), false);
    }

    public Element tag(Tag tag) {
        Validate.notNull(tag);
        this.f18522 = tag;
        return this;
    }

    public Tag tag() {
        return this.f18522;
    }

    public String tagName() {
        return this.f18522.getName();
    }

    public Element tagName(String str) {
        return tagName(str, this.f18522.namespace());
    }

    public Element tagName(String str, String str2) {
        Validate.notEmptyParam(str, "tagName");
        Validate.notEmptyParam(str2, "namespace");
        Parser m11101 = a.m11101(this);
        this.f18522 = m11101.tagSet().valueOf(str, str2, m11101.settings());
        return this;
    }

    public String text() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        new mz(borrowBuilder, 18).traverse(this);
        return StringUtil.releaseBuilder(borrowBuilder).trim();
    }

    public Element text(String str) {
        Validate.notNull(str);
        empty();
        appendChild(tag().is(Tag.Data) ? new DataNode(str) : new TextNode(str));
        return this;
    }

    public List<TextNode> textNodes() {
        return m11074(TextNode.class);
    }

    public Element toggleClass(String str) {
        Validate.notNull(str);
        Set<String> classNames = classNames();
        if (classNames.contains(str)) {
            classNames.remove(str);
        } else {
            classNames.add(str);
        }
        classNames(classNames);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Element traverse(NodeVisitor nodeVisitor) {
        return (Element) super.traverse(nodeVisitor);
    }

    public String val() {
        return elementIs("textarea", Parser.NamespaceHtml) ? text() : attr("value");
    }

    public Element val(String str) {
        if (elementIs("textarea", Parser.NamespaceHtml)) {
            text(str);
        } else {
            attr("value", str);
        }
        return this;
    }

    public String wholeOwnText() {
        return (String) this.f18520.stream().map(new w4(2)).collect(StringUtil.joining(""));
    }

    public String wholeText() {
        return (String) nodeStream().map(new w4(2)).collect(StringUtil.joining(""));
    }

    @Override // org.jsoup.nodes.Node
    public Element wrap(String str) {
        return (Element) super.wrap(str);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final List m11073() {
        List list;
        if (childNodeSize() == 0) {
            return f18517;
        }
        synchronized (this.f18520) {
            List m11075 = m11075();
            if (m11075 == null) {
                m11075 = m11074(Element.class);
                Map m11055 = attributes().m11055();
                m11055.put("jsoup.childEls", new WeakReference(m11075));
                m11055.put("jsoup.childElsMod", Integer.valueOf(this.f18520.m9153()));
            }
            list = m11075;
        }
        return list;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final List m11074(Class cls) {
        return (List) this.f18520.stream().filter(new re0(cls, 0)).map(new vd0(cls, 2)).collect(Collectors.collectingAndThen(Collectors.toList(), new w4(1)));
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final List m11075() {
        List list;
        Integer num;
        Attributes attributes = this.f18521;
        if (attributes == null || !attributes.hasKey(SharedConstants.UserDataKey)) {
            return null;
        }
        Map m11055 = this.f18521.m11055();
        WeakReference weakReference = (WeakReference) m11055.get("jsoup.childEls");
        if (weakReference == null || (list = (List) weakReference.get()) == null || (num = (Integer) m11055.get("jsoup.childElsMod")) == null || num.intValue() != this.f18520.m9153()) {
            return null;
        }
        return list;
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo11076(String str) {
        attributes().put(f18519, str);
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final List mo11077() {
        se0 se0Var = this.f18520;
        if (se0Var != f18518) {
            return se0Var;
        }
        se0 se0Var2 = new se0(4);
        this.f18520 = se0Var2;
        return se0Var2;
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Node mo11078(Node node) {
        Element element = (Element) super.mo11078(node);
        se0 se0Var = new se0(this.f18520.size());
        element.f18520 = se0Var;
        se0Var.addAll(this.f18520);
        Attributes attributes = this.f18521;
        if (attributes != null) {
            Attributes clone = attributes.clone();
            element.f18521 = clone;
            clone.userData("jsoup.childEls", null);
        }
        return element;
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۥ */
    public void mo11065(QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        Document.OutputSettings.Syntax syntax = outputSettings.syntax();
        Document.OutputSettings.Syntax syntax2 = Document.OutputSettings.Syntax.xml;
        String validKey = syntax == syntax2 ? Attribute.getValidKey(tagName(), syntax2) : tagName();
        quietAppendable.append('<').append(validKey);
        Attributes attributes = this.f18521;
        if (attributes != null) {
            attributes.m11056(quietAppendable, outputSettings);
        }
        if (this.f18520.isEmpty()) {
            boolean z = outputSettings.syntax() == syntax2 || !this.f18522.namespace().equals(Parser.NamespaceHtml);
            if (z && (this.f18522.is(Tag.SeenSelfClose) || (this.f18522.isKnownTag() && (this.f18522.isEmpty() || this.f18522.isSelfClosing())))) {
                quietAppendable.append(" />");
                return;
            } else if (z || !this.f18522.isEmpty()) {
                quietAppendable.append("></").append(validKey).append('>');
                return;
            }
        }
        quietAppendable.append('>');
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean mo11079() {
        return this.f18521 != null;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final String m11080(Document document) {
        String id = id();
        if (!id.isEmpty()) {
            String str = "#" + TokenQueue.escapeCssIdentifier(id);
            if (document == null) {
                return str;
            }
            Elements select = document.select(str);
            if (select.size() == 1 && select.get(0) == this) {
                return str;
            }
        }
        return "";
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public void mo11081(QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        if (this.f18520.isEmpty()) {
            return;
        }
        QuietAppendable append = quietAppendable.append("</");
        Document.OutputSettings.Syntax syntax = outputSettings.syntax();
        Document.OutputSettings.Syntax syntax2 = Document.OutputSettings.Syntax.xml;
        String tagName = tagName();
        if (syntax == syntax2) {
            tagName = Attribute.getValidKey(tagName, syntax2);
        }
        append.append(tagName).append('>');
    }
}
