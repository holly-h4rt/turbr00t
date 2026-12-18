package i;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fh1 extends AbstractCollection implements Collection, t61 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final dh1 f5609;

    public fh1(dh1 dh1Var) {
        this.f5609 = dh1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f5609.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f5609.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.f5609.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        dh1 dh1Var = this.f5609;
        dh1Var.getClass();
        return new ah1(dh1Var, 2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        dh1 dh1Var = this.f5609;
        dh1Var.m4845();
        int m4842 = dh1Var.m4842(obj);
        if (m4842 < 0) {
            return false;
        }
        dh1Var.m4835(m4842);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        this.f5609.m4845();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        this.f5609.m4845();
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f5609.f4469;
    }
}
