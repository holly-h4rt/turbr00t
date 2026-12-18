package i;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z9 implements Collection {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ aa f17191;

    public z9(aa aaVar) {
        this.f17191 = aaVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f17191.clear();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, boolean] */
    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return (~this.f17191.m4829(obj)) >>> 31;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f17191.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new w9(this.f17191, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        aa aaVar = this.f17191;
        int m4829 = aaVar.m4829(obj);
        if (m4829 < 0) {
            return false;
        }
        aaVar.m4826(m4829);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        aa aaVar = this.f17191;
        int i2 = aaVar.f4431;
        int i3 = 0;
        boolean z = false;
        while (i3 < i2) {
            if (collection.contains(aaVar.m4825(i3))) {
                aaVar.m4826(i3);
                i3--;
                i2--;
                z = true;
            }
            i3++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        aa aaVar = this.f17191;
        int i2 = aaVar.f4431;
        int i3 = 0;
        boolean z = false;
        while (i3 < i2) {
            if (!collection.contains(aaVar.m4825(i3))) {
                aaVar.m4826(i3);
                i3--;
                i2--;
                z = true;
            }
            i3++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f17191.f4431;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        aa aaVar = this.f17191;
        int i2 = aaVar.f4431;
        Object[] objArr = new Object[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = aaVar.m4825(i3);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        aa aaVar = this.f17191;
        int i2 = aaVar.f4431;
        if (objArr.length < i2) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = aaVar.m4825(i3);
        }
        if (objArr.length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }
}
