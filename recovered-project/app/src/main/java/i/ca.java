package i;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ca implements Collection, Set, t61, u61 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int[] f3614;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object[] f3615;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f3616;

    public ca(int i2) {
        this.f3614 = qe3.f12286;
        this.f3615 = qe3.f12285;
        if (i2 > 0) {
            this.f3614 = new int[i2];
            this.f3615 = new Object[i2];
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i2;
        int m3638;
        int i3 = this.f3616;
        if (obj == null) {
            m3638 = b23.m3638(this, null, 0);
            i2 = 0;
        } else {
            int hashCode = obj.hashCode();
            i2 = hashCode;
            m3638 = b23.m3638(this, obj, hashCode);
        }
        if (m3638 >= 0) {
            return false;
        }
        int i4 = ~m3638;
        int[] iArr = this.f3614;
        int length = iArr.length;
        if (i3 >= length) {
            int i5 = 8;
            if (i3 >= 8) {
                i5 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i5 = 4;
            }
            Object[] objArr = this.f3615;
            int[] iArr2 = new int[i5];
            this.f3614 = iArr2;
            this.f3615 = new Object[i5];
            if (i3 != this.f3616) {
                throw new ConcurrentModificationException();
            }
            if (i5 != 0) {
                ja.m6213(0, 0, iArr, iArr2, length);
                ja.m6211(objArr, this.f3615, 0, objArr.length, 6);
            }
        }
        if (i4 < i3) {
            int[] iArr3 = this.f3614;
            int i6 = i4 + 1;
            ja.m6213(i6, i4, iArr3, iArr3, i3);
            Object[] objArr2 = this.f3615;
            ja.m6208(objArr2, objArr2, i6, i4, i3);
        }
        int i7 = this.f3616;
        if (i3 == i7) {
            int[] iArr4 = this.f3614;
            if (i4 < iArr4.length) {
                iArr4[i4] = i2;
                this.f3615[i4] = obj;
                this.f3616 = i7 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        int size = collection.size() + this.f3616;
        int i2 = this.f3616;
        int[] iArr = this.f3614;
        boolean z = false;
        if (iArr.length < size) {
            Object[] objArr = this.f3615;
            int[] iArr2 = new int[size];
            this.f3614 = iArr2;
            this.f3615 = new Object[size];
            if (i2 > 0) {
                ja.m6213(0, 0, iArr, iArr2, i2);
                ja.m6211(objArr, this.f3615, 0, this.f3616, 6);
            }
        }
        if (this.f3616 != i2) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i2 = this.f3616;
        if (i2 != 0) {
            this.f3614 = qe3.f12286;
            this.f3615 = qe3.f12285;
            i2 = 0;
            this.f3616 = 0;
        }
        if (i2 != 0) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [int, boolean] */
    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int hashCode;
        if (obj == null) {
            obj = null;
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return (~b23.m3638(this, obj, hashCode)) >>> 31;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && this.f3616 == ((Set) obj).size()) {
            try {
                int i2 = this.f3616;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (((Set) obj).contains(this.f3615[i3])) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f3614;
        int i2 = this.f3616;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += iArr[i4];
        }
        return i3;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f3616 <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new w9(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int m3638 = obj == null ? b23.m3638(this, null, 0) : b23.m3638(this, obj, obj.hashCode());
        if (m3638 < 0) {
            return false;
        }
        m3941(m3638);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int i2 = this.f3616 - 1; -1 < i2; i2--) {
            if (!lr.m6831(collection, this.f3615[i2])) {
                m3941(i2);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f3616;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return ja.m6209(0, this.f3616, this.f3615);
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int i2 = this.f3616;
        int length = objArr.length;
        if (length < i2) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        } else if (length > i2) {
            objArr[i2] = null;
        }
        ja.m6208(this.f3615, objArr, 0, 0, this.f3616);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3616 * 14);
        sb.append('{');
        int i2 = this.f3616;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = this.f3615[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object m3941(int i2) {
        int i3 = this.f3616;
        Object[] objArr = this.f3615;
        Object obj = objArr[i2];
        if (i3 <= 1) {
            clear();
        } else {
            int i4 = i3 - 1;
            int[] iArr = this.f3614;
            int length = iArr.length;
            if (length <= 8 || i3 >= length / 3) {
                if (i2 < i4) {
                    int i5 = i2 + 1;
                    ja.m6213(i2, i5, iArr, iArr, i3);
                    Object[] objArr2 = this.f3615;
                    ja.m6208(objArr2, objArr2, i2, i5, i3);
                }
                this.f3615[i4] = null;
            } else {
                int i6 = i3 > 8 ? i3 + (i3 >> 1) : 8;
                int[] iArr2 = new int[i6];
                this.f3614 = iArr2;
                this.f3615 = new Object[i6];
                if (i2 > 0) {
                    ja.m6213(0, 0, iArr, iArr2, i2);
                    ja.m6211(objArr, this.f3615, 0, i2, 6);
                }
                if (i2 < i4) {
                    int i7 = i2 + 1;
                    ja.m6213(i2, i7, iArr, this.f3614, i3);
                    ja.m6208(objArr, this.f3615, i2, i7, i3);
                }
            }
            if (i3 != this.f3616) {
                throw new ConcurrentModificationException();
            }
            this.f3616 = i4;
        }
        return obj;
    }
}
