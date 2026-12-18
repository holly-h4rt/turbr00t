package org.jsoup.nodes;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b extends c {
    @Override // org.jsoup.nodes.c
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean mo11102(Node node) {
        return (node == null || node == this.f18563 || this.f18562 || c.m11104(node) || ((node instanceof TextNode) && node.previousSibling() == null && node.nextSibling() == null)) ? false : true;
    }

    @Override // org.jsoup.nodes.c
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean mo11103(Node node) {
        return node != null;
    }
}
