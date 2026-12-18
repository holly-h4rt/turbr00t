package i;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class eh1 extends g0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5046;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final dh1 f5047;

    public /* synthetic */ eh1(dh1 dh1Var, int i2) {
        this.f5046 = i2;
        this.f5047 = dh1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        if (this.f5046 != 0) {
            throw new UnsupportedOperationException();
        }
        ((Map.Entry) obj).getClass();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int i2 = this.f5046;
        collection.getClass();
        if (i2 != 0) {
            throw new UnsupportedOperationException();
        }
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f5047.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i2 = this.f5046;
        dh1 dh1Var = this.f5047;
        if (i2 != 0) {
            return dh1Var.containsKey(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            dh1Var.getClass();
            int m4841 = dh1Var.m4841(entry.getKey());
            if (m4841 >= 0) {
                Object[] objArr = dh1Var.f4461;
                objArr.getClass();
                return y21.m9980(objArr[m4841], entry.getValue());
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        if (this.f5046 != 0) {
            return super.containsAll(collection);
        }
        collection.getClass();
        return this.f5047.m4836(collection);
    }

    @Override // i.g0
    public final int getSize() {
        return this.f5047.f4469;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f5047.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i2 = this.f5046;
        dh1 dh1Var = this.f5047;
        dh1Var.getClass();
        return i2 != 0 ? new ah1(dh1Var, 1) : new ah1(dh1Var, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i2 = this.f5046;
        dh1 dh1Var = this.f5047;
        if (i2 != 0) {
            dh1Var.m4845();
            int m4841 = dh1Var.m4841(obj);
            if (m4841 >= 0) {
                dh1Var.m4835(m4841);
                return true;
            }
        } else if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            dh1Var.getClass();
            dh1Var.m4845();
            int m48412 = dh1Var.m4841(entry.getKey());
            if (m48412 >= 0) {
                Object[] objArr = dh1Var.f4461;
                objArr.getClass();
                if (y21.m9980(objArr[m48412], entry.getValue())) {
                    dh1Var.m4835(m48412);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        dh1 dh1Var = this.f5047;
        collection.getClass();
        dh1Var.m4845();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        dh1 dh1Var = this.f5047;
        collection.getClass();
        dh1Var.m4845();
        return super.retainAll(collection);
    }
}
