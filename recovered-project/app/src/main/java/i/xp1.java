package i;

import org.jsoup.nodes.Element;
import org.jsoup.nodes.LeafNode;
import org.jsoup.nodes.Node;
import org.jsoup.select.Evaluator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class xp1 extends Evaluator {
    @Override // org.jsoup.select.Evaluator
    public final boolean matches(Element element, Element element2) {
        return mo9375(element2);
    }

    @Override // org.jsoup.select.Evaluator
    public final boolean matches(Element element, LeafNode leafNode) {
        return mo9375(leafNode);
    }

    /* renamed from: ۦۖ۠ */
    public abstract boolean mo9375(Node node);

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖۢ */
    public final boolean mo8550() {
        return true;
    }
}
