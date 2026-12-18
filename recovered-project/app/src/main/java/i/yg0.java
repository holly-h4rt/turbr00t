package i;

import java.util.function.Predicate;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Evaluator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class yg0 implements Predicate {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f16747;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f16748;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f16749;

    public /* synthetic */ yg0(int i2, Object obj, Object obj2) {
        this.f16748 = i2;
        this.f16747 = obj;
        this.f16749 = obj2;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f16748;
        Object obj2 = this.f16749;
        Object obj3 = this.f16747;
        if (i2 == 0) {
            return ((Evaluator) obj3).m11181((Element) obj2, (Node) obj);
        }
        if (i2 == 1) {
            return ((Evaluator) obj3).matches((Element) obj2, (Element) obj);
        }
        lz2 lz2Var = (lz2) obj3;
        String str = (String) obj;
        if (!str.contains((String) obj2)) {
            return false;
        }
        lz2Var.f9258.remove(str);
        lz2Var.f9266.remove(str);
        return true;
    }
}
