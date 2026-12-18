package i;

import org.jsoup.helper.Regex;
import org.jsoup.nodes.Node;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wp1 extends xp1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Regex f15860;

    public wp1(Regex regex) {
        this.f15860 = regex;
    }

    public final String toString() {
        return String.format(":matches(%s)", this.f15860);
    }

    @Override // i.xp1
    /* renamed from: ۦۖ۠ */
    public final boolean mo9375(Node node) {
        return this.f15860.matcher(node.nodeValue()).find();
    }

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖ۫ */
    public final int mo6556() {
        return 8;
    }
}
