package i;

import org.jsoup.nodes.Node;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vp1 extends xp1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f15392;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Class f15393;

    public vp1(Class cls, String str) {
        this.f15393 = cls;
        this.f15392 = "::".concat(str);
    }

    public final String toString() {
        return this.f15392;
    }

    @Override // i.xp1
    /* renamed from: ۦۖ۠ */
    public final boolean mo9375(Node node) {
        return this.f15393.isInstance(node);
    }

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖ۫ */
    public final int mo6556() {
        return 1;
    }
}
