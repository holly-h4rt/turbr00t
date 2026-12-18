package org.jsoup.select;

import java.util.Iterator;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeFilter;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class NodeTraversor {
    public static NodeFilter.FilterResult filter(NodeFilter nodeFilter, Node node) {
        Node node2 = node;
        int i2 = 0;
        while (node2 != null) {
            NodeFilter.FilterResult head = nodeFilter.head(node2, i2);
            if (head == NodeFilter.FilterResult.STOP) {
                return head;
            }
            if (head != NodeFilter.FilterResult.CONTINUE || node2.childNodeSize() <= 0) {
                while (node2.nextSibling() == null && i2 > 0) {
                    NodeFilter.FilterResult filterResult = NodeFilter.FilterResult.CONTINUE;
                    if ((head == filterResult || head == NodeFilter.FilterResult.SKIP_CHILDREN) && (head = nodeFilter.tail(node2, i2)) == NodeFilter.FilterResult.STOP) {
                        return head;
                    }
                    Node parentNode = node2.parentNode();
                    i2--;
                    if (head == NodeFilter.FilterResult.REMOVE) {
                        node2.remove();
                    }
                    head = filterResult;
                    node2 = parentNode;
                }
                if ((head == NodeFilter.FilterResult.CONTINUE || head == NodeFilter.FilterResult.SKIP_CHILDREN) && (head = nodeFilter.tail(node2, i2)) == NodeFilter.FilterResult.STOP) {
                    return head;
                }
                if (node2 == node) {
                    return head;
                }
                Node nextSibling = node2.nextSibling();
                if (head == NodeFilter.FilterResult.REMOVE) {
                    node2.remove();
                }
                node2 = nextSibling;
            } else {
                node2 = node2.childNode(0);
                i2++;
            }
        }
        return NodeFilter.FilterResult.CONTINUE;
    }

    public static void filter(NodeFilter nodeFilter, Elements elements) {
        Validate.notNull(nodeFilter);
        Validate.notNull(elements);
        Iterator<T> it = elements.iterator();
        while (it.hasNext() && filter(nodeFilter, (Element) it.next()) != NodeFilter.FilterResult.STOP) {
        }
    }

    public static void traverse(NodeVisitor nodeVisitor, Node node) {
        Validate.notNull(nodeVisitor);
        Validate.notNull(node);
        Node nextSibling = node.nextSibling();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (z) {
                if (!z || node.childNodeSize() <= 0) {
                    nodeVisitor.tail(node, i2);
                    Node nextSibling2 = node.nextSibling();
                    if (i2 == 0) {
                        if (nextSibling2 == null || nextSibling2 == nextSibling) {
                            return;
                        }
                    } else if (nextSibling2 == null) {
                        node = node.parentNode();
                        i2--;
                        z = 2;
                    }
                    node = nextSibling2;
                } else {
                    node = node.childNode(0);
                    i2++;
                }
                z = false;
            } else {
                Node parentNode = node.parentNode();
                Node nextSibling3 = node.nextSibling();
                int siblingIndex = parentNode != null ? node.siblingIndex() : 0;
                nodeVisitor.head(node, i2);
                if (parentNode != null && node.parentNode() != parentNode) {
                    node = siblingIndex < parentNode.childNodeSize() ? parentNode.childNode(siblingIndex) : null;
                    Node node2 = i2 == 0 ? nextSibling : nextSibling3;
                    if (node == null || node == node2) {
                        if (i2 == 0) {
                            return;
                        }
                        if (nextSibling3 == null || nextSibling3.parentNode() != parentNode) {
                            i2--;
                            z = 2;
                            node = parentNode;
                        } else {
                            node = nextSibling3;
                        }
                    }
                }
                z = true;
            }
        }
    }

    public static void traverse(NodeVisitor nodeVisitor, Elements elements) {
        Validate.notNull(nodeVisitor);
        Validate.notNull(elements);
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            traverse(nodeVisitor, (Element) it.next());
        }
    }
}
