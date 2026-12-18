package org.jsoup.select;

import org.jsoup.nodes.Node;

/* compiled from: RBMods */
@FunctionalInterface
/* loaded from: classes3.dex */
public interface NodeVisitor {
    void head(Node node, int i2);

    default void tail(Node node, int i2) {
    }

    default void traverse(Node node) {
        NodeTraversor.traverse(this, node);
    }
}
