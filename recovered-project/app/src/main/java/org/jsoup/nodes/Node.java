package org.jsoup.nodes;

import i.jw0;
import i.se0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.jsoup.helper.Validate;
import org.jsoup.internal.QuietAppendable;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.parser.ParseSettings;
import org.jsoup.select.NodeFilter;
import org.jsoup.select.NodeVisitor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class Node implements Cloneable {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final List f18536 = Collections.EMPTY_LIST;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Element f18537;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f18538;

    public String absUrl(String str) {
        Validate.notEmpty(str);
        return (mo11079() && attributes().hasKeyIgnoreCase(str)) ? StringUtil.resolve(baseUri(), attributes().getIgnoreCase(str)) : "";
    }

    public Node after(String str) {
        m11096(siblingIndex() + 1, str);
        return this;
    }

    public Node after(Node node) {
        Validate.notNull(node);
        Validate.notNull(this.f18537);
        if (node.f18537 == this.f18537) {
            node.remove();
        }
        this.f18537.m11095(siblingIndex() + 1, node);
        return this;
    }

    public String attr(String str) {
        Validate.notNull(str);
        if (mo11079()) {
            String ignoreCase = attributes().getIgnoreCase(str);
            if (ignoreCase.length() > 0) {
                return ignoreCase;
            }
            if (str.startsWith("abs:")) {
                return absUrl(str.substring(4));
            }
        }
        return "";
    }

    public Node attr(String str, String str2) {
        Document ownerDocument = ownerDocument();
        attributes().m11059((ownerDocument != null ? ownerDocument.parser().settings() : ParseSettings.htmlDefault).normalizeAttribute(str), str2);
        return this;
    }

    public abstract Attributes attributes();

    public int attributesSize() {
        if (mo11079()) {
            return attributes().size();
        }
        return 0;
    }

    public abstract String baseUri();

    public Node before(String str) {
        m11096(siblingIndex(), str);
        return this;
    }

    public Node before(Node node) {
        Validate.notNull(node);
        Validate.notNull(this.f18537);
        if (node.f18537 == this.f18537) {
            node.remove();
        }
        this.f18537.m11095(siblingIndex(), node);
        return this;
    }

    public Node childNode(int i2) {
        return (Node) mo11077().get(i2);
    }

    public abstract int childNodeSize();

    public List<Node> childNodes() {
        if (childNodeSize() == 0) {
            return f18536;
        }
        List mo11077 = mo11077();
        ArrayList arrayList = new ArrayList(mo11077.size());
        arrayList.addAll(mo11077);
        return Collections.unmodifiableList(arrayList);
    }

    public List<Node> childNodesCopy() {
        List mo11077 = mo11077();
        ArrayList arrayList = new ArrayList(mo11077.size());
        Iterator it = mo11077.iterator();
        while (it.hasNext()) {
            arrayList.add(((Node) it.next()).mo11066clone());
        }
        return arrayList;
    }

    public Node clearAttributes() {
        if (mo11079()) {
            Iterator<Attribute> it = attributes().iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
        }
        return this;
    }

    @Override // 
    /* renamed from: clone */
    public Node mo11066clone() {
        Node mo11078 = mo11078(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(mo11078);
        while (!linkedList.isEmpty()) {
            Node node = (Node) linkedList.remove();
            int childNodeSize = node.childNodeSize();
            for (int i2 = 0; i2 < childNodeSize; i2++) {
                List mo11077 = node.mo11077();
                Node mo110782 = ((Node) mo11077.get(i2)).mo11078(node);
                mo11077.set(i2, mo110782);
                linkedList.add(mo110782);
            }
        }
        return mo11078;
    }

    public abstract Node empty();

    public boolean equals(Object obj) {
        return this == obj;
    }

    public Node filter(NodeFilter nodeFilter) {
        Validate.notNull(nodeFilter);
        nodeFilter.traverse(this);
        return this;
    }

    public Node firstChild() {
        if (childNodeSize() == 0) {
            return null;
        }
        return (Node) mo11077().get(0);
    }

    public Node firstSibling() {
        Element element = this.f18537;
        return element != null ? element.firstChild() : this;
    }

    public Node forEachNode(Consumer<? super Node> consumer) {
        Validate.notNull(consumer);
        nodeStream().forEach(consumer);
        return this;
    }

    public boolean hasAttr(String str) {
        Validate.notNull(str);
        if (!mo11079()) {
            return false;
        }
        if (str.startsWith("abs:")) {
            String substring = str.substring(4);
            if (attributes().hasKeyIgnoreCase(substring) && !absUrl(substring).isEmpty()) {
                return true;
            }
        }
        return attributes().hasKeyIgnoreCase(str);
    }

    public boolean hasParent() {
        return this.f18537 != null;
    }

    public boolean hasSameValue(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return outerHtml().equals(((Node) obj).outerHtml());
    }

    public int hashCode() {
        return super.hashCode();
    }

    public <T extends Appendable> T html(T t) {
        outerHtml(t);
        return t;
    }

    public Node lastChild() {
        int childNodeSize = childNodeSize();
        if (childNodeSize == 0) {
            return null;
        }
        return (Node) mo11077().get(childNodeSize - 1);
    }

    public Node lastSibling() {
        Element element = this.f18537;
        return element != null ? element.lastChild() : this;
    }

    public boolean nameIs(String str) {
        return normalName().equals(str);
    }

    public Element nextElementSibling() {
        do {
            this = this.nextSibling();
            if (this == null) {
                return null;
            }
        } while (!(this instanceof Element));
        return (Element) this;
    }

    public Node nextSibling() {
        Element element = this.f18537;
        if (element == null) {
            return null;
        }
        List mo11077 = element.mo11077();
        int siblingIndex = siblingIndex() + 1;
        ArrayList arrayList = (ArrayList) mo11077;
        if (arrayList.size() > siblingIndex) {
            return (Node) arrayList.get(siblingIndex);
        }
        return null;
    }

    public abstract String nodeName();

    public Stream<Node> nodeStream() {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new NodeIterator(this, Node.class), 273), false);
    }

    public <T extends Node> Stream<T> nodeStream(Class<T> cls) {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new NodeIterator(this, cls), 273), false);
    }

    public String nodeValue() {
        return "";
    }

    public String normalName() {
        return nodeName();
    }

    public <T extends Appendable> T outerHtml(T t) {
        mo11067(QuietAppendable.wrap(t));
        return t;
    }

    public String outerHtml() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        mo11067(QuietAppendable.wrap(borrowBuilder));
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    public Document ownerDocument() {
        while (this != null) {
            if (this instanceof Document) {
                return (Document) this;
            }
            this = this.f18537;
        }
        return null;
    }

    public Node parent() {
        return this.f18537;
    }

    public Element parentElement() {
        return this.f18537;
    }

    public boolean parentElementIs(String str, String str2) {
        Element element = this.f18537;
        return element != null && element.elementIs(str, str2);
    }

    public boolean parentNameIs(String str) {
        Element element = this.f18537;
        return element != null && element.normalName().equals(str);
    }

    public final Node parentNode() {
        return this.f18537;
    }

    public Element previousElementSibling() {
        do {
            this = this.previousSibling();
            if (this == null) {
                return null;
            }
        } while (!(this instanceof Element));
        return (Element) this;
    }

    public Node previousSibling() {
        if (this.f18537 == null || siblingIndex() <= 0) {
            return null;
        }
        return (Node) ((ArrayList) this.f18537.mo11077()).get(this.f18538 - 1);
    }

    public void remove() {
        Element element = this.f18537;
        if (element != null) {
            element.mo11086(this);
        }
    }

    public Node removeAttr(String str) {
        Validate.notNull(str);
        if (mo11079()) {
            attributes().removeIgnoreCase(str);
        }
        return this;
    }

    public void replaceWith(Node node) {
        Validate.notNull(node);
        Element element = this.f18537;
        if (element == null) {
            element = node.f18537;
            this.f18537 = element;
        }
        Validate.notNull(element);
        this.f18537.m11093(this, node);
    }

    public Node root() {
        while (true) {
            Element element = this.f18537;
            if (element == null) {
                return this;
            }
            this = element;
        }
    }

    public void setBaseUri(String str) {
        Validate.notNull(str);
        mo11076(str);
    }

    public Node shallowClone() {
        return mo11078(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int siblingIndex() {
        se0 se0Var;
        Element element = this.f18537;
        if (element != null) {
            se0 se0Var2 = element.f18520;
            if (!se0Var2.f13461) {
                int size = se0Var2.size();
                int i2 = 0;
                while (true) {
                    se0Var = element.f18520;
                    if (i2 >= size) {
                        break;
                    }
                    ((Node) se0Var.get(i2)).f18538 = i2;
                    i2++;
                }
                se0Var.f13461 = true;
            }
        }
        return this.f18538;
    }

    public List<Node> siblingNodes() {
        Element element = this.f18537;
        if (element == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = (ArrayList) element.mo11077();
        ArrayList arrayList2 = new ArrayList(arrayList.size() - 1);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Node node = (Node) it.next();
            if (node != this) {
                arrayList2.add(node);
            }
        }
        return arrayList2;
    }

    public Range sourceRange() {
        int[] iArr = Range.f18545;
        e mo11088 = mo11088();
        if (mo11088 != null) {
            int i2 = mo11088.f18569;
            int i3 = mo11088.f18571;
            if (i2 != -1) {
                return new Range(mo11088.f18570, i2, i3);
            }
        }
        return Range.f18548;
    }

    public String toString() {
        return outerHtml();
    }

    public Node traverse(NodeVisitor nodeVisitor) {
        Validate.notNull(nodeVisitor);
        nodeVisitor.traverse(this);
        return this;
    }

    public Node unwrap() {
        Validate.notNull(this.f18537);
        Node firstChild = firstChild();
        this.f18537.m11095(siblingIndex(), (Node[]) mo11077().toArray(new Node[0]));
        remove();
        return firstChild;
    }

    public Node wrap(String str) {
        Validate.notEmpty(str);
        Element element = this.f18537;
        if (element == null) {
            element = this instanceof Element ? (Element) this : null;
        }
        List<Node> parseFragmentInput = a.m11101(this).parseFragmentInput(str, element, baseUri());
        Node node = parseFragmentInput.get(0);
        if (node instanceof Element) {
            Element element2 = (Element) node;
            Element element3 = element2;
            for (Element firstElementChild = element2.firstElementChild(); firstElementChild != null; firstElementChild = firstElementChild.firstElementChild()) {
                element3 = firstElementChild;
            }
            Element element4 = this.f18537;
            if (element4 != null) {
                element4.m11093(this, element2);
            }
            element3.m11094(this);
            if (parseFragmentInput.size() > 0) {
                for (int i2 = 0; i2 < parseFragmentInput.size(); i2++) {
                    Node node2 = parseFragmentInput.get(i2);
                    if (element2 != node2) {
                        Element element5 = node2.f18537;
                        if (element5 != null) {
                            element5.mo11086(node2);
                        }
                        element2.after(node2);
                    }
                }
            }
        }
        return this;
    }

    /* renamed from: ۦۖۘ */
    public e mo11088() {
        if (mo11079()) {
            return attributes().m11054();
        }
        return null;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m11092(Node node) {
        Validate.isFalse(node == this, "Cannot add a node here because it would create a cycle.");
        if (node.childNodeSize() == 0) {
            return;
        }
        while (true) {
            this = this.f18537;
            if (this == null) {
                return;
            } else {
                Validate.isFalse(this == node, "Cannot add a node here because it would create a cycle.");
            }
        }
    }

    /* renamed from: ۦۖۚ */
    public void mo11086(Node node) {
        Validate.isTrue(node.f18537 == this);
        Element element = (Element) this;
        boolean z = element.f18520.f13461;
        List mo11077 = mo11077();
        if (z) {
            ((ArrayList) mo11077).remove(node.f18538);
        } else {
            ((ArrayList) mo11077).remove(node);
        }
        element.f18520.f13461 = false;
        node.f18537 = null;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m11093(Node node, Node node2) {
        Validate.isTrue(node.f18537 == this);
        Validate.notNull(node2);
        if (node != node2) {
            Element element = (Element) this;
            m11092(node2);
            Element element2 = node2.f18537;
            if (element2 != null) {
                element2.mo11086(node2);
            }
            node2.f18537 = element;
            int siblingIndex = node.siblingIndex();
            mo11077().set(siblingIndex, node2);
            node2.f18538 = siblingIndex;
            node.f18537 = null;
            element.f18520.m9154();
        }
    }

    /* renamed from: ۦۖ۠ */
    public abstract void mo11076(String str);

    /* renamed from: ۦۖۡ */
    public abstract List mo11077();

    /* renamed from: ۦۖۢ */
    public Node mo11078(Node node) {
        Document ownerDocument;
        try {
            Node node2 = (Node) super.clone();
            node2.f18537 = (Element) node;
            node2.f18538 = node == null ? 0 : siblingIndex();
            if (node != null || (this instanceof Document) || (ownerDocument = ownerDocument()) == null) {
                return node2;
            }
            Document shallowClone = ownerDocument.shallowClone();
            node2.f18537 = shallowClone;
            ((ArrayList) shallowClone.mo11077()).add(node2);
            return node2;
        } catch (CloneNotSupportedException e) {
            jw0.m6359(e);
            return null;
        }
    }

    /* renamed from: ۦۖۤ */
    public void mo11067(QuietAppendable quietAppendable) {
        d.m11109(this, quietAppendable).traverse(this);
    }

    /* renamed from: ۦۖۥ */
    public abstract void mo11065(QuietAppendable quietAppendable, Document.OutputSettings outputSettings);

    /* renamed from: ۦۖۦ */
    public e mo11091() {
        return attributes().m11058();
    }

    /* renamed from: ۦۖۧ */
    public abstract boolean mo11079();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m11094(Node... nodeArr) {
        Validate.notNull(nodeArr);
        for (Node node : nodeArr) {
            Validate.notNull(node, "Array must not contain any null objects");
            m11092(node);
        }
        List mo11077 = mo11077();
        Element element = (Element) this;
        for (Node node2 : nodeArr) {
            Element element2 = node2.f18537;
            if (element2 != null) {
                element2.mo11086(node2);
            }
            node2.f18537 = element;
            ((ArrayList) mo11077).add(node2);
            node2.f18538 = r4.size() - 1;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m11095(int i2, Node... nodeArr) {
        Validate.notNull(nodeArr);
        int length = nodeArr.length;
        if (length != 0) {
            Validate.notNull(nodeArr);
            for (Node node : nodeArr) {
                Validate.notNull(node, "Array must not contain any null objects");
                m11092(node);
            }
            List mo11077 = mo11077();
            Element element = (Element) this;
            Node parent = nodeArr[0].parent();
            if (parent != null && parent.childNodeSize() == length) {
                List mo110772 = parent.mo11077();
                int i3 = length;
                while (true) {
                    int i4 = i3 - 1;
                    if (i3 <= 0) {
                        parent.empty();
                        mo11077.addAll(i2, Arrays.asList(nodeArr));
                        while (true) {
                            int i5 = length - 1;
                            if (length <= 0) {
                                break;
                            }
                            Node node2 = nodeArr[i5];
                            Element element2 = node2.f18537;
                            if (element2 != null) {
                                element2.mo11086(node2);
                            }
                            node2.f18537 = element;
                            length = i5;
                        }
                    } else if (nodeArr[i4] != mo110772.get(i4)) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
            }
            for (Node node3 : nodeArr) {
                Element element3 = node3.f18537;
                if (element3 != null) {
                    element3.mo11086(node3);
                }
                node3.f18537 = element;
            }
            mo11077.addAll(i2, Arrays.asList(nodeArr));
            element.f18520.f13461 = false;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m11096(int i2, String str) {
        Validate.notNull(str);
        Validate.notNull(this.f18537);
        Element element = this.f18537;
        if (element == null) {
            element = null;
        }
        this.f18537.m11095(i2, (Node[]) a.m11101(this).parseFragmentInput(str, element, baseUri()).toArray(new Node[0]));
    }
}
