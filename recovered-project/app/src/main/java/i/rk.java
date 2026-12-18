package i;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.select.NodeFilter;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class rk implements li1, xw0, NodeFilter {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f12944;

    public /* synthetic */ rk(AtomicBoolean atomicBoolean) {
        this.f12944 = atomicBoolean;
    }

    @Override // org.jsoup.select.NodeFilter
    public NodeFilter.FilterResult head(Node node, int i2) {
        List list = Element.f18517;
        if (!(node instanceof TextNode) || ((TextNode) node).isBlank()) {
            return NodeFilter.FilterResult.CONTINUE;
        }
        this.f12944.set(true);
        return NodeFilter.FilterResult.STOP;
    }

    @Override // i.xw0
    public boolean isCancelled() {
        return this.f12944.get();
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        this.f12944.set(true);
    }
}
