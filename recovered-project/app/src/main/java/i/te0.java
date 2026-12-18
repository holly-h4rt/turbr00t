package i;

import java.util.function.BiConsumer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class te0 implements BiConsumer {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f14039;

    public /* synthetic */ te0(int i2) {
        this.f14039 = i2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i2 = this.f14039;
        if (i2 == 0) {
            ((Element) obj).prependChild((Node) obj2);
            return;
        }
        if (i2 == 1) {
            ((Element) obj).after((Node) obj2);
            return;
        }
        if (i2 == 2) {
            ((Element) obj).appendChild((Node) obj2);
        } else if (i2 != 3) {
            ((StringUtil.StringJoiner) obj).add((CharSequence) obj2);
        } else {
            ((Element) obj).before((Node) obj2);
        }
    }
}
