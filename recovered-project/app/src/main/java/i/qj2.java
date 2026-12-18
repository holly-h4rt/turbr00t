package i;

import java.util.Map;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.LeafNode;
import org.jsoup.nodes.Node;
import org.jsoup.select.Evaluator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class qj2 extends Evaluator {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f12342;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Evaluator f12343;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final og0 f12344 = new og0(new up(8), 2);

    public qj2(Evaluator evaluator) {
        this.f12343 = evaluator;
        this.f12342 = evaluator.mo8550();
    }

    @Override // org.jsoup.select.Evaluator
    public boolean matches(Element element, Element element2) {
        return mo6555(element, element2);
    }

    @Override // org.jsoup.select.Evaluator
    public final boolean matches(Element element, LeafNode leafNode) {
        return mo6555(element, leafNode);
    }

    /* renamed from: ۦۖ۠ */
    public abstract boolean mo6555(Element element, Node node);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean m8549(Element element, Node node) {
        return ((Boolean) ((Map) ((Map) this.f12344.get()).computeIfAbsent(element, new si1(19))).computeIfAbsent(node, new uy0(1, this, element))).booleanValue();
    }

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean mo8550() {
        return this.f12342;
    }

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖ۬ */
    public void mo7296() {
        this.f12344.remove();
        this.f12343.mo7296();
    }
}
