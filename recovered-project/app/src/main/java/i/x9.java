package i;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x9 implements Set {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ aa f16144;

    public x9(aa aaVar) {
        this.f16144 = aaVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f16144.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f16144.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f16144.m3386(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        aa aaVar = this.f16144;
        if (this != obj) {
            if (obj instanceof Set) {
                Set set = (Set) obj;
                try {
                    if (aaVar.f4431 == set.size()) {
                        if (!aaVar.m3386(set)) {
                        }
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        aa aaVar = this.f16144;
        int i2 = 0;
        for (int i3 = aaVar.f4431 - 1; i3 >= 0; i3--) {
            Object m4823 = aaVar.m4823(i3);
            i2 += m4823 == null ? 0 : m4823.hashCode();
        }
        return i2;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f16144.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new w9(this.f16144, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        aa aaVar = this.f16144;
        int m4824 = aaVar.m4824(obj);
        if (m4824 < 0) {
            return false;
        }
        aaVar.m4826(m4824);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f16144.m3384(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.f16144.m3385(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f16144.f4431;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        aa aaVar = this.f16144;
        int i2 = aaVar.f4431;
        Object[] objArr = new Object[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = aaVar.m4823(i3);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        aa aaVar = this.f16144;
        int i2 = aaVar.f4431;
        if (objArr.length < i2) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = aaVar.m4823(i3);
        }
        if (objArr.length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }
}
