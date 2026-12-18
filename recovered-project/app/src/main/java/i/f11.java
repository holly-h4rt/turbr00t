package i;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Spliterator;
import java.util.Spliterators;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class f11 extends AbstractCollection implements Serializable {
    private static final long serialVersionUID = 912559;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Object[] f5310 = new Object[0];

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f5310);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int size = size();
        int length = objArr.length;
        if (length < size) {
            Object[] mo5251 = mo5251();
            if (mo5251 != null) {
                return Arrays.copyOfRange(mo5251, mo5246(), mo5248(), objArr.getClass());
            }
            if (length != 0) {
                objArr = Arrays.copyOf(objArr, 0);
            }
            objArr = Arrays.copyOf(objArr, size);
        } else if (length > size) {
            objArr[size] = null;
        }
        mo5249(objArr);
        return objArr;
    }

    public Object writeReplace() {
        return new h11(toArray(f5310));
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public abstract int mo5246();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public abstract boolean mo5247();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public abstract int mo5248();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public abstract int mo5249(Object[] objArr);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public abstract j11 mo5250();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public abstract Object[] mo5251();
}
