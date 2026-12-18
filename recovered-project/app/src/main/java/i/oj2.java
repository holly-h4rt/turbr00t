package i;

import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class oj2 extends qj2 {
    public final String toString() {
        return String.format("%s ~ ", this.f12343);
    }

    @Override // i.qj2
    /* renamed from: ۦۖ۠ */
    public final boolean mo6555(Element element, Node node) {
        if (element == node) {
            return false;
        }
        for (Node firstSibling = node.firstSibling(); firstSibling != null && firstSibling != node; firstSibling = firstSibling.nextSibling()) {
            if (m8549(element, firstSibling)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖ۫ */
    public final int mo6556() {
        return this.f12343.mo6556() * 3;
    }
}
