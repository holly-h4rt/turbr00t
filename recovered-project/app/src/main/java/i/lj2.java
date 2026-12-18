package i;

import java.util.Iterator;
import org.jsoup.internal.SoftPool;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.NodeIterator;
import org.jsoup.select.CombiningEvaluator;
import org.jsoup.select.Evaluator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lj2 extends qj2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final SoftPool f9008 = new SoftPool(new up(9));

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f9009;

    public lj2(Evaluator evaluator) {
        super(evaluator);
        boolean z;
        if (evaluator instanceof CombiningEvaluator) {
            Iterator it = ((CombiningEvaluator) evaluator).f18642.iterator();
            while (it.hasNext()) {
                Evaluator evaluator2 = (Evaluator) it.next();
                if ((evaluator2 instanceof oj2) || (evaluator2 instanceof nj2)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        this.f9009 = z;
    }

    @Override // i.qj2, org.jsoup.select.Evaluator
    public final boolean matches(Element element, Element element2) {
        boolean z = this.f9009;
        Evaluator evaluator = this.f12343;
        if (z) {
            for (Element firstElementSibling = element2.firstElementSibling(); firstElementSibling != null; firstElementSibling = firstElementSibling.nextElementSibling()) {
                if (firstElementSibling != element2 && evaluator.matches(element2, firstElementSibling)) {
                    return true;
                }
            }
        }
        SoftPool softPool = f9008;
        NodeIterator nodeIterator = (NodeIterator) softPool.borrow();
        nodeIterator.restart(element2);
        while (nodeIterator.hasNext()) {
            try {
                Node next = nodeIterator.next();
                if (next != element2 && evaluator.m11181(element2, next)) {
                    return true;
                }
            } finally {
                softPool.release(nodeIterator);
            }
        }
        softPool.release(nodeIterator);
        return false;
    }

    public final String toString() {
        return String.format(":has(%s)", this.f12343);
    }

    @Override // i.qj2
    /* renamed from: ۦۖ۠ */
    public final boolean mo6555(Element element, Node node) {
        return false;
    }

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖ۫ */
    public final int mo6556() {
        return this.f12343.mo6556() * 10;
    }
}
