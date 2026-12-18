package i;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ca1 extends f0 implements RandomAccess, Serializable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final da1 f3620;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Object[] f3621;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f3622;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final ca1 f3623;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f3624;

    public ca1(Object[] objArr, int i2, int i3, ca1 ca1Var, da1 da1Var) {
        int i4;
        objArr.getClass();
        da1Var.getClass();
        this.f3621 = objArr;
        this.f3622 = i2;
        this.f3624 = i3;
        this.f3623 = ca1Var;
        this.f3620 = da1Var;
        i4 = ((AbstractList) da1Var).modCount;
        ((AbstractList) this).modCount = i4;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        if (this.f3620.f4307) {
            return new kd2(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        m3948();
        m3944();
        int i3 = this.f3624;
        if (i2 < 0 || i2 > i3) {
            l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
        } else {
            m3943(this.f3622 + i2, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m3948();
        m3944();
        m3943(this.f3622 + this.f3624, obj);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        collection.getClass();
        m3948();
        m3944();
        int i3 = this.f3624;
        if (i2 < 0 || i2 > i3) {
            l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        m3945(this.f3622 + i2, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        m3948();
        m3944();
        int size = collection.size();
        m3945(this.f3622 + this.f3624, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m3948();
        m3944();
        m3946(this.f3622, this.f3624);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        m3944();
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            Object[] objArr = this.f3621;
            int i2 = this.f3624;
            if (i2 != list.size()) {
                return false;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                if (!y21.m9980(objArr[this.f3622 + i3], list.get(i3))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        m3944();
        int i3 = this.f3624;
        if (i2 >= 0 && i2 < i3) {
            return this.f3621[this.f3622 + i2];
        }
        l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        m3944();
        Object[] objArr = this.f3621;
        int i2 = this.f3624;
        int i3 = 1;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[this.f3622 + i4];
            i3 = (i3 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        m3944();
        for (int i2 = 0; i2 < this.f3624; i2++) {
            if (y21.m9980(this.f3621[this.f3622 + i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        m3944();
        return this.f3624 == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        m3944();
        for (int i2 = this.f3624 - 1; i2 >= 0; i2--) {
            if (y21.m9980(this.f3621[this.f3622 + i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        m3944();
        int i3 = this.f3624;
        if (i2 >= 0 && i2 <= i3) {
            return new ba1(this, i2);
        }
        l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m3948();
        m3944();
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        mo3950(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        m3948();
        m3944();
        return m3947(this.f3622, this.f3624, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        m3948();
        m3944();
        return m3947(this.f3622, this.f3624, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        m3948();
        m3944();
        int i3 = this.f3624;
        if (i2 < 0 || i2 >= i3) {
            l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.f3621;
        int i4 = this.f3622 + i2;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i2, int i3) {
        uv2.m9563(i2, i3, this.f3624);
        return new ca1(this.f3621, this.f3622 + i2, i3 - i2, this, this.f3620);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        m3944();
        Object[] objArr = this.f3621;
        int i2 = this.f3624;
        int i3 = this.f3622;
        return ja.m6209(i3, i2 + i3, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        m3944();
        int length = objArr.length;
        int i2 = this.f3624;
        Object[] objArr2 = this.f3621;
        int i3 = this.f3622;
        if (length < i2) {
            Object[] copyOfRange = Arrays.copyOfRange(objArr2, i3, i2 + i3, objArr.getClass());
            copyOfRange.getClass();
            return copyOfRange;
        }
        ja.m6208(objArr2, objArr, 0, i3, i2 + i3);
        int i4 = this.f3624;
        if (i4 < length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m3944();
        return qe3.m8499(this.f3621, this.f3622, this.f3624, this);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m3943(int i2, Object obj) {
        ((AbstractList) this).modCount++;
        da1 da1Var = this.f3620;
        ca1 ca1Var = this.f3623;
        if (ca1Var != null) {
            ca1Var.m3943(i2, obj);
        } else {
            da1 da1Var2 = da1.f4304;
            da1Var.m4793(i2, obj);
        }
        this.f3621 = da1Var.f4305;
        this.f3624++;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m3944() {
        int i2;
        i2 = ((AbstractList) this.f3620).modCount;
        if (i2 != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m3945(int i2, Collection collection, int i3) {
        ((AbstractList) this).modCount++;
        da1 da1Var = this.f3620;
        ca1 ca1Var = this.f3623;
        if (ca1Var != null) {
            ca1Var.m3945(i2, collection, i3);
        } else {
            da1 da1Var2 = da1.f4304;
            da1Var.m4795(i2, collection, i3);
        }
        this.f3621 = da1Var.f4305;
        this.f3624 += i3;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m3946(int i2, int i3) {
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        ca1 ca1Var = this.f3623;
        if (ca1Var != null) {
            ca1Var.m3946(i2, i3);
        } else {
            da1 da1Var = da1.f4304;
            this.f3620.m4796(i2, i3);
        }
        this.f3624 -= i3;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final int m3947(int i2, int i3, Collection collection, boolean z) {
        int m4797;
        ca1 ca1Var = this.f3623;
        if (ca1Var != null) {
            m4797 = ca1Var.m3947(i2, i3, collection, z);
        } else {
            da1 da1Var = da1.f4304;
            m4797 = this.f3620.m4797(i2, i3, collection, z);
        }
        if (m4797 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f3624 -= m4797;
        return m4797;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m3948() {
        if (this.f3620.f4307) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final Object m3949(int i2) {
        Object m4799;
        ((AbstractList) this).modCount++;
        ca1 ca1Var = this.f3623;
        if (ca1Var != null) {
            m4799 = ca1Var.m3949(i2);
        } else {
            da1 da1Var = da1.f4304;
            m4799 = this.f3620.m4799(i2);
        }
        this.f3624--;
        return m4799;
    }

    @Override // i.f0
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object mo3950(int i2) {
        m3948();
        m3944();
        int i3 = this.f3624;
        if (i2 >= 0 && i2 < i3) {
            return m3949(this.f3622 + i2);
        }
        l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
        return null;
    }

    @Override // i.f0
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int mo3951() {
        m3944();
        return this.f3624;
    }
}
