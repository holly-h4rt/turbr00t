package i;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class da1 extends f0 implements RandomAccess, Serializable {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final da1 f4304;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Object[] f4305;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f4306;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f4307;

    static {
        da1 da1Var = new da1(0);
        da1Var.f4307 = true;
        f4304 = da1Var;
    }

    public da1(int i2) {
        if (i2 >= 0) {
            this.f4305 = new Object[i2];
        } else {
            jk.m6316("capacity must be non-negative.");
            throw null;
        }
    }

    private final Object writeReplace() {
        if (this.f4307) {
            return new kd2(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        m4794();
        int i3 = this.f4306;
        if (i2 < 0 || i2 > i3) {
            l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
            return;
        }
        ((AbstractList) this).modCount++;
        m4798(i2, 1);
        this.f4305[i2] = obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m4794();
        int i2 = this.f4306;
        ((AbstractList) this).modCount++;
        m4798(i2, 1);
        this.f4305[i2] = obj;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        collection.getClass();
        m4794();
        int i3 = this.f4306;
        if (i2 < 0 || i2 > i3) {
            l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        m4795(i2, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        m4794();
        int size = collection.size();
        m4795(this.f4306, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m4794();
        m4796(0, this.f4306);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            Object[] objArr = this.f4305;
            int i2 = this.f4306;
            if (i2 != list.size()) {
                return false;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                if (!y21.m9980(objArr[i3], list.get(i3))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        int i3 = this.f4306;
        if (i2 >= 0 && i2 < i3) {
            return this.f4305[i2];
        }
        l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f4305;
        int i2 = this.f4306;
        int i3 = 1;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            i3 = (i3 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i2 = 0; i2 < this.f4306; i2++) {
            if (y21.m9980(this.f4305[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f4306 == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i2 = this.f4306 - 1; i2 >= 0; i2--) {
            if (y21.m9980(this.f4305[i2], obj)) {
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
        int i3 = this.f4306;
        if (i2 >= 0 && i2 <= i3) {
            return new ba1(this, i2);
        }
        l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m4794();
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
        m4794();
        return m4797(0, this.f4306, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        m4794();
        return m4797(0, this.f4306, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        m4794();
        int i3 = this.f4306;
        if (i2 < 0 || i2 >= i3) {
            l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.f4305;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i2, int i3) {
        uv2.m9563(i2, i3, this.f4306);
        return new ca1(this.f4305, i2, i3 - i2, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return ja.m6209(0, this.f4306, this.f4305);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i2 = this.f4306;
        Object[] objArr2 = this.f4305;
        if (length < i2) {
            Object[] copyOfRange = Arrays.copyOfRange(objArr2, 0, i2, objArr.getClass());
            copyOfRange.getClass();
            return copyOfRange;
        }
        ja.m6208(objArr2, objArr, 0, 0, i2);
        int i3 = this.f4306;
        if (i3 < length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return qe3.m8499(this.f4305, 0, this.f4306, this);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m4793(int i2, Object obj) {
        ((AbstractList) this).modCount++;
        m4798(i2, 1);
        this.f4305[i2] = obj;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m4794() {
        if (this.f4307) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m4795(int i2, Collection collection, int i3) {
        ((AbstractList) this).modCount++;
        m4798(i2, i3);
        Iterator it = collection.iterator();
        for (int i4 = 0; i4 < i3; i4++) {
            this.f4305[i2 + i4] = it.next();
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m4796(int i2, int i3) {
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f4305;
        ja.m6208(objArr, objArr, i2, i2 + i3, this.f4306);
        Object[] objArr2 = this.f4305;
        int i4 = this.f4306;
        qe3.m8527(i4 - i3, i4, objArr2);
        this.f4306 -= i3;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final int m4797(int i2, int i3, Collection collection, boolean z) {
        Object[] objArr;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr = this.f4305;
            if (i4 >= i3) {
                break;
            }
            int i6 = i2 + i4;
            if (collection.contains(objArr[i6]) == z) {
                Object[] objArr2 = this.f4305;
                i4++;
                objArr2[i5 + i2] = objArr2[i6];
                i5++;
            } else {
                i4++;
            }
        }
        int i7 = i3 - i5;
        ja.m6208(objArr, objArr, i2 + i5, i3 + i2, this.f4306);
        Object[] objArr3 = this.f4305;
        int i8 = this.f4306;
        qe3.m8527(i8 - i7, i8, objArr3);
        if (i7 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f4306 -= i7;
        return i7;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m4798(int i2, int i3) {
        int i4 = this.f4306 + i3;
        if (i4 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f4305;
        int length = objArr.length;
        if (i4 > length) {
            int i5 = length + (length >> 1);
            if (i5 - i4 < 0) {
                i5 = i4;
            }
            if (i5 - 2147483639 > 0) {
                i5 = i4 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            objArr = Arrays.copyOf(objArr, i5);
            this.f4305 = objArr;
        }
        ja.m6208(objArr, objArr, i2 + i3, i2, this.f4306);
        this.f4306 += i3;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final Object m4799(int i2) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f4305;
        Object obj = objArr[i2];
        ja.m6208(objArr, objArr, i2, i2 + 1, this.f4306);
        Object[] objArr2 = this.f4305;
        int i3 = this.f4306 - 1;
        objArr2.getClass();
        objArr2[i3] = null;
        this.f4306--;
        return obj;
    }

    @Override // i.f0
    /* renamed from: ۦۖۨ */
    public final Object mo3950(int i2) {
        m4794();
        int i3 = this.f4306;
        if (i2 >= 0 && i2 < i3) {
            return m4799(i2);
        }
        l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
        return null;
    }

    @Override // i.f0
    /* renamed from: ۦۖ۫ */
    public final int mo3951() {
        return this.f4306;
    }
}
