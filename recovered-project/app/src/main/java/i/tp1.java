package i;

import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Node;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tp1 extends xp1 {
    public final String toString() {
        return ":blank";
    }

    @Override // i.xp1
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean mo9375(Node node) {
        return StringUtil.isBlank(node.nodeValue());
    }

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖ۫ */
    public final int mo6556() {
        return 4;
    }
}
