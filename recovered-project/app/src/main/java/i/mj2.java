package i;

import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Evaluator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mj2 extends qj2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f9667;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList f9668;

    public mj2(Evaluator evaluator) {
        super(evaluator);
        ArrayList arrayList = new ArrayList();
        this.f9668 = arrayList;
        this.f9667 = 2;
        arrayList.add(evaluator);
        this.f9667 = evaluator.mo6556() + this.f9667;
    }

    public final String toString() {
        return StringUtil.join(this.f9668, " > ");
    }

    @Override // i.qj2
    /* renamed from: ۦۖ۠ */
    public final boolean mo6555(Element element, Node node) {
        if (node == element) {
            return false;
        }
        ArrayList arrayList = this.f9668;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (node == null || !((Evaluator) arrayList.get(size)).m11181(element, node)) {
                return false;
            }
            node = node.parent();
        }
        return true;
    }

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖ۫ */
    public final int mo6556() {
        return this.f9667;
    }

    @Override // i.qj2, org.jsoup.select.Evaluator
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo7296() {
        Iterator it = this.f9668.iterator();
        while (it.hasNext()) {
            ((Evaluator) it.next()).mo7296();
        }
        super.mo7296();
    }
}
