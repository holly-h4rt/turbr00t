package i;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ko extends LinkedHashSet {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final HashMap f8487 = new HashMap();

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        String str = (String) obj;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        HashMap hashMap = this.f8487;
        String str2 = (String) hashMap.get(lowerCase);
        if (str2 != null) {
            super.remove(str2);
        }
        hashMap.put(lowerCase, str);
        return super.add(str);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            String lowerCase = str.toLowerCase(Locale.ROOT);
            HashMap hashMap = this.f8487;
            String str2 = (String) hashMap.get(lowerCase);
            if (str2 != null) {
                super.remove(str2);
            }
            hashMap.put(lowerCase, str);
            z |= super.add(str);
        }
        return z;
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f8487.clear();
        super.clear();
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.f8487.containsKey(((String) obj).toLowerCase(Locale.ROOT));
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (obj instanceof String) {
            String str = (String) this.f8487.remove(((String) obj).toLowerCase(Locale.ROOT));
            if (str != null && super.remove(str)) {
                return true;
            }
        }
        return false;
    }
}
