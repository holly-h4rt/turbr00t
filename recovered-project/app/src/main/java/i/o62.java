package i;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o62 extends f0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f10589;

    public o62(ArrayList arrayList) {
        this.f10589 = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        this.f10589.add(lr.m6829(this, i2), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f10589.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return this.f10589.get(lr.m6828(this, i2));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new n62(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new n62(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        return new n62(this, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        return this.f10589.set(lr.m6828(this, i2), obj);
    }

    @Override // i.f0
    /* renamed from: ۦۖۨ */
    public final Object mo3950(int i2) {
        return this.f10589.remove(lr.m6828(this, i2));
    }

    @Override // i.f0
    /* renamed from: ۦۖ۫ */
    public final int mo3951() {
        return this.f10589.size();
    }
}
