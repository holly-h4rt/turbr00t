package i;

import java.util.Iterator;
import org.jsoup.nodes.Attribute;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ra implements Iterator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Iterator f12836;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Attribute f12837;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ sa f12838;

    public ra(sa saVar) {
        this.f12838 = saVar;
        this.f12836 = saVar.f13406.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            Iterator it = this.f12836;
            if (!it.hasNext()) {
                return false;
            }
            Attribute attribute = (Attribute) it.next();
            this.f12837 = attribute;
            String str = attribute.f18495;
            if (str.startsWith("data-") && str.length() > 5) {
                return true;
            }
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        return new Attribute(this.f12837.getKey().substring(5), this.f12837.getValue());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f12838.f13406.remove(this.f12837.getKey());
    }
}
