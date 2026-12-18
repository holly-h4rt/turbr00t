package i;

import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Node;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class up1 extends xp1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f14806;

    public up1(String str) {
        this.f14806 = Normalizer.lowerCase(StringUtil.normaliseWhitespace(str));
    }

    public final String toString() {
        return f30.m5288(":contains(", this.f14806, ")");
    }

    @Override // i.xp1
    /* renamed from: ۦۖ۠ */
    public final boolean mo9375(Node node) {
        return Normalizer.lowerCase(node.nodeValue()).contains(this.f14806);
    }

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖ۫ */
    public final int mo6556() {
        return 6;
    }
}
