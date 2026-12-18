package i;

import java.util.AbstractMap;
import java.util.Set;
import org.jsoup.nodes.Attributes;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sa extends AbstractMap {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Attributes f13406;

    public sa(Attributes attributes) {
        this.f13406 = attributes;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new v9(this, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj2;
        String m5292 = f30.m5292("data-", (String) obj);
        Attributes attributes = this.f13406;
        String str2 = attributes.hasKey(m5292) ? attributes.get(m5292) : null;
        attributes.put(m5292, str);
        return str2;
    }
}
