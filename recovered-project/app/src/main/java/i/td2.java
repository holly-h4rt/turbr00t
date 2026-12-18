package i;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class td2 extends g0 implements Serializable {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final td2 f14031 = new td2(dh1.f4456);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final dh1 f14032;

    public td2() {
        this.f14032 = new dh1();
    }

    public td2(int i2) {
        this.f14032 = new dh1(i2);
    }

    public td2(dh1 dh1Var) {
        dh1Var.getClass();
        this.f14032 = dh1Var;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        if (this.f14032.f4467) {
            return new kd2(this, 1);
        }
        throw new NotSerializableException("The set cannot be serialized while it is being built.");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, boolean] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return (~this.f14032.m4844(obj)) >>> 31;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        this.f14032.m4845();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f14032.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f14032.containsKey(obj);
    }

    @Override // i.g0
    public final int getSize() {
        return this.f14032.f4469;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f14032.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        dh1 dh1Var = this.f14032;
        dh1Var.getClass();
        return new ah1(dh1Var, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        dh1 dh1Var = this.f14032;
        dh1Var.m4845();
        int m4841 = dh1Var.m4841(obj);
        if (m4841 < 0) {
            return false;
        }
        dh1Var.m4835(m4841);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        this.f14032.m4845();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        this.f14032.m4845();
        return super.retainAll(collection);
    }
}
