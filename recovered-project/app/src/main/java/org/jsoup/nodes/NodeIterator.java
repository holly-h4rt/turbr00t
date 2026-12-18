package org.jsoup.nodes;

import i.jw0;
import java.util.Iterator;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Node;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class NodeIterator<T extends Node> implements Iterator<T> {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Node f18539;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final Class f18540;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Node f18541;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Node f18542;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Node f18543;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Node f18544;

    public NodeIterator(Node node, Class<T> cls) {
        Validate.notNull(node);
        Validate.notNull(cls);
        this.f18540 = cls;
        restart(node);
    }

    public static NodeIterator<Node> from(Node node) {
        return new NodeIterator<>(node, Node.class);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        m11097();
        return this.f18542 != null;
    }

    @Override // java.util.Iterator
    public T next() {
        m11097();
        T t = (T) this.f18542;
        if (t == null) {
            jw0.m6360();
            return null;
        }
        this.f18543 = this.f18544;
        this.f18544 = t;
        this.f18539 = t.parent();
        this.f18542 = null;
        return t;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f18544.remove();
    }

    public void restart(Node node) {
        Class cls = this.f18540;
        if (cls.isInstance(node)) {
            this.f18542 = (Node) cls.cast(node);
        }
        this.f18544 = node;
        this.f18543 = node;
        this.f18541 = node;
        this.f18539 = node.parent();
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0031, code lost:
    
        if (r0.nextSibling() == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0033, code lost:
    
        r0 = r0.parent();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0037, code lost:
    
        if (r0 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x003f, code lost:
    
        if (r3.f18541.equals(r0) != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0045, code lost:
    
        if (r0.nextSibling() != null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0048, code lost:
    
        r0 = r0.nextSibling();
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m11097() {
        Node node;
        if (this.f18542 == null) {
            if (this.f18539 != null && !this.f18544.hasParent()) {
                this.f18544 = this.f18543;
            }
            Node node2 = this.f18544;
            loop0: while (true) {
                node = null;
                if (node2.childNodeSize() > 0) {
                    node2 = node2.childNode(0);
                } else if (this.f18541.equals(node2)) {
                    node2 = null;
                }
                if (node2 == null) {
                    break;
                }
                Class cls = this.f18540;
                if (cls.isInstance(node2)) {
                    node = (Node) cls.cast(node2);
                    break;
                }
            }
            this.f18542 = node;
        }
    }
}
