package i;

import java.util.HashSet;
import java.util.function.Predicate;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class re0 implements Predicate {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f12896;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f12897;

    public /* synthetic */ re0(Object obj, int i2) {
        this.f12897 = i2;
        this.f12896 = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f12897;
        Object obj2 = this.f12896;
        if (i2 == 0) {
            return ((Class) obj2).isInstance((Node) obj);
        }
        if (i2 == 1) {
            return ((HashSet) obj2).add((Element) obj);
        }
        lz2 lz2Var = (lz2) obj2;
        lz2Var.getClass();
        return ((kz2) obj).f8718 == lz2Var;
    }
}
