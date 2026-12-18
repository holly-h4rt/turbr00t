package i;

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g11 implements ListIterator, Iterator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f5872;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f5873;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final j11 f5874;

    public g11(j11 j11Var, int i2) {
        int size = j11Var.size();
        y21.m9974(i2, size);
        this.f5872 = size;
        this.f5873 = i2;
        this.f5874 = j11Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f5873 < this.f5872;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f5873 > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            jw0.m6360();
            return null;
        }
        int i2 = this.f5873;
        this.f5873 = i2 + 1;
        return m5465(i2);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f5873;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            jw0.m6360();
            return null;
        }
        int i2 = this.f5873 - 1;
        this.f5873 = i2;
        return m5465(i2);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f5873 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object m5465(int i2) {
        return this.f5874.get(i2);
    }
}
