package i;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class j11 extends f11 implements List, RandomAccess {
    private static final long serialVersionUID = -889275714;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final g11 f7510 = new g11(o42.f10534, 0);

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static j11 m6182(Collection collection) {
        if (!(collection instanceof f11)) {
            return m6184(collection.toArray());
        }
        j11 mo5250 = ((f11) collection).mo5250();
        if (!mo5250.mo5247()) {
            return mo5250;
        }
        Object[] array = mo5250.toArray(f11.f5310);
        return m6183(array.length, array);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static o42 m6183(int i2, Object[] objArr) {
        return i2 == 0 ? o42.f10534 : new o42(objArr, i2);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static o42 m6184(Object... objArr) {
        int length = objArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (objArr[i2] == null) {
                jk.m6313(f30.m5276(i2, "at index "));
                return null;
            }
        }
        return m6183(length, objArr);
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [int, boolean] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return (~indexOf(obj)) >>> 31;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i2 = 0; i2 < size; i2++) {
                        if (Objects.equals(get(i2), list.get(i2))) {
                        }
                    }
                    return true;
                }
                Iterator it = iterator();
                Iterator it2 = list.iterator();
                while (it.hasNext()) {
                    if (it2.hasNext() && Objects.equals(it.next(), it2.next())) {
                    }
                }
                return true ^ it2.hasNext();
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i2 = 1;
        for (int i3 = 0; i3 < size; i3++) {
            i2 = ~(~(get(i3).hashCode() + (i2 * 31)));
        }
        return i2;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (obj.equals(get(i2))) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // i.f11
    public Object writeReplace() {
        return new h11(toArray(f11.f5310));
    }

    @Override // java.util.List
    /* renamed from: ۦۖۚ, reason: merged with bridge method [inline-methods] */
    public j11 subList(int i2, int i3) {
        y21.m9978(i2, i3, size());
        int i4 = i3 - i2;
        return i4 != size() ? i4 == 0 ? o42.f10534 : new i11(this, i2, i4) : this;
    }

    @Override // java.util.List
    /* renamed from: ۦۖۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final g11 listIterator(int i2) {
        y21.m9974(i2, size());
        return isEmpty() ? f7510 : new g11(this, i2);
    }

    @Override // i.f11
    /* renamed from: ۦۖۨ */
    public int mo5249(Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = get(i2);
        }
        return size;
    }

    @Override // i.f11
    /* renamed from: ۦۖ۫ */
    public final j11 mo5250() {
        return this;
    }
}
