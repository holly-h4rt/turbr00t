package i;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uf2 extends AbstractMap {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ int f14636 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Map f14637;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public List f14638;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Map f14639;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public volatile v9 f14640;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f14641;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractMap, i.uf2] */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static uf2 m9480() {
        ?? abstractMap = new AbstractMap();
        abstractMap.f14638 = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        abstractMap.f14639 = map;
        abstractMap.f14637 = map;
        return abstractMap;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m9485();
        if (!this.f14638.isEmpty()) {
            this.f14638.clear();
        }
        if (this.f14639.isEmpty()) {
            return;
        }
        this.f14639.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m9486(comparable) >= 0 || this.f14639.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f14640 == null) {
            this.f14640 = new v9(this, 2);
        }
        return this.f14640;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof uf2)) {
                return super.equals(obj);
            }
            uf2 uf2Var = (uf2) obj;
            int size = size();
            if (size == uf2Var.size()) {
                int size2 = this.f14638.size();
                if (size2 != uf2Var.f14638.size()) {
                    return ((AbstractSet) entrySet()).equals(uf2Var.entrySet());
                }
                for (int i2 = 0; i2 < size2; i2++) {
                    if (m9487(i2).equals(uf2Var.m9487(i2))) {
                    }
                }
                if (size2 != size) {
                    return this.f14639.equals(uf2Var.f14639);
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int m9486 = m9486(comparable);
        return m9486 >= 0 ? ((vf2) this.f14638.get(m9486)).f15235 : this.f14639.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f14638.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((vf2) this.f14638.get(i3)).hashCode();
        }
        return this.f14639.size() > 0 ? i2 + this.f14639.hashCode() : i2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m9485();
        Comparable comparable = (Comparable) obj;
        int m9486 = m9486(comparable);
        if (m9486 >= 0) {
            return m9484(m9486);
        }
        if (this.f14639.isEmpty()) {
            return null;
        }
        return this.f14639.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f14639.size() + this.f14638.size();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final SortedMap m9481() {
        m9485();
        if (this.f14639.isEmpty() && !(this.f14639 instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f14639 = treeMap;
            this.f14637 = treeMap.descendingMap();
        }
        return (SortedMap) this.f14639;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Set m9482() {
        return this.f14639.isEmpty() ? Collections.EMPTY_SET : this.f14639.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: ۦۖۦ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m9485();
        int m9486 = m9486(comparable);
        if (m9486 >= 0) {
            return ((vf2) this.f14638.get(m9486)).setValue(obj);
        }
        m9485();
        if (this.f14638.isEmpty() && !(this.f14638 instanceof ArrayList)) {
            this.f14638 = new ArrayList(16);
        }
        int i2 = -(m9486 + 1);
        if (i2 >= 16) {
            return m9481().put(comparable, obj);
        }
        if (this.f14638.size() == 16) {
            vf2 vf2Var = (vf2) this.f14638.remove(15);
            m9481().put(vf2Var.f15234, vf2Var.f15235);
        }
        this.f14638.add(i2, new vf2(this, comparable, obj));
        return null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final Object m9484(int i2) {
        m9485();
        Object obj = ((vf2) this.f14638.remove(i2)).f15235;
        if (!this.f14639.isEmpty()) {
            Iterator it = m9481().entrySet().iterator();
            List list = this.f14638;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new vf2(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9485() {
        if (this.f14641) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m9486(Comparable comparable) {
        int size = this.f14638.size();
        int i2 = size - 1;
        if (i2 >= 0) {
            int compareTo = comparable.compareTo(((vf2) this.f14638.get(i2)).f15234);
            if (compareTo <= 0) {
                if (compareTo == 0) {
                    return i2;
                }
            }
            return -(size + 1);
        }
        size = 0;
        while (size <= i2) {
            int i3 = (size + i2) / 2;
            int compareTo2 = comparable.compareTo(((vf2) this.f14638.get(i3)).f15234);
            if (compareTo2 < 0) {
                i2 = i3 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i3;
                }
                size = i3 + 1;
            }
        }
        return -(size + 1);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Map.Entry m9487(int i2) {
        return (Map.Entry) this.f14638.get(i2);
    }
}
