package i;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pz1 extends AbstractList implements RandomAccess, v21 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final pz1 f11914 = new pz1(new Object[0], 0, false);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f11915;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object[] f11916;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f11917;

    public pz1(Object[] objArr, int i2, boolean z) {
        this.f11915 = z;
        this.f11916 = objArr;
        this.f11917 = i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        m8288();
        if (i2 < 0 || i2 > (i3 = this.f11917)) {
            ab2.m3407(this.f11917, zw1.m10439(i2, "Index:", ", Size:"));
            return;
        }
        Object[] objArr = this.f11916;
        if (i3 < objArr.length) {
            System.arraycopy(objArr, i2, objArr, i2 + 1, i3 - i2);
        } else {
            Object[] objArr2 = new Object[((i3 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i2);
            System.arraycopy(this.f11916, i2, objArr2, i2 + 1, this.f11917 - i2);
            this.f11916 = objArr2;
        }
        this.f11916[i2] = obj;
        this.f11917++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m8288();
        int i2 = this.f11917;
        Object[] objArr = this.f11916;
        if (i2 == objArr.length) {
            objArr = Arrays.copyOf(objArr, ((i2 * 3) / 2) + 1);
            this.f11916 = objArr;
        }
        int i3 = this.f11917;
        this.f11917 = i3 + 1;
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        m8288();
        return super.addAll(i2, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m8288();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m8288();
        super.clear();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            if (!(obj instanceof RandomAccess)) {
                return super.equals(obj);
            }
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                for (int i2 = 0; i2 < size; i2++) {
                    if (get(i2).equals(list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        m8289(i2);
        return this.f11916[i2];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i2 = 1;
        for (int i3 = 0; i3 < size; i3++) {
            i2 = (i2 * 31) + get(i3).hashCode();
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        m8288();
        m8289(i2);
        Object[] objArr = this.f11916;
        Object obj = objArr[i2];
        if (i2 < this.f11917 - 1) {
            System.arraycopy(objArr, i2 + 1, objArr, i2, (r2 - i2) - 1);
        }
        this.f11917--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m8288();
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        m8288();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        m8288();
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        m8288();
        m8289(i2);
        Object[] objArr = this.f11916;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11917;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8288() {
        if (!this.f11915) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8289(int i2) {
        if (i2 < 0 || i2 >= this.f11917) {
            ab2.m3407(this.f11917, zw1.m10439(i2, "Index:", ", Size:"));
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final pz1 m8290(int i2) {
        if (i2 >= this.f11917) {
            return new pz1(Arrays.copyOf(this.f11916, i2), this.f11917, true);
        }
        ab2.m3402();
        return null;
    }
}
