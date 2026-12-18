package i;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import org.jsoup.nodes.Attribute;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class v9 extends AbstractSet {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15076;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Map f15077;

    public /* synthetic */ v9(Map map, int i2) {
        this.f15076 = i2;
        this.f15077 = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        if (this.f15076 != 2) {
            return super.add(obj);
        }
        Map.Entry entry = (Map.Entry) obj;
        if (contains(entry)) {
            return false;
        }
        ((uf2) this.f15077).put((Comparable) entry.getKey(), entry.getValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (this.f15076 != 2) {
            super.clear();
        } else {
            ((uf2) this.f15077).clear();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (this.f15076 != 2) {
            return super.contains(obj);
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = ((uf2) this.f15077).get(entry.getKey());
        Object value = entry.getValue();
        return obj2 == value || (obj2 != null && obj2.equals(value));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        int i2 = this.f15076;
        Map map = this.f15077;
        return i2 != 0 ? i2 != 1 ? new wf2((uf2) map) : new ra((sa) map) : new y9((aa) map);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (this.f15076 != 2) {
            return super.remove(obj);
        }
        Map.Entry entry = (Map.Entry) obj;
        if (!contains(entry)) {
            return false;
        }
        ((uf2) this.f15077).remove(entry.getKey());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i2 = this.f15076;
        Map map = this.f15077;
        if (i2 == 0) {
            return ((aa) map).f4431;
        }
        if (i2 != 1) {
            return ((uf2) map).size();
        }
        Iterator<Attribute> it = ((sa) map).f13406.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            String str = it.next().f18495;
            if (str.startsWith("data-") && str.length() > 5) {
                i3++;
            }
        }
        return i3;
    }
}
