package i;

import java.util.ListIterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n62 implements ListIterator, t61 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ListIterator f10020;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ o62 f10021;

    public n62(o62 o62Var, int i2) {
        this.f10021 = o62Var;
        this.f10020 = o62Var.f10589.listIterator(lr.m6829(o62Var, i2));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        ListIterator listIterator = this.f10020;
        listIterator.add(obj);
        listIterator.previous();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f10020.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10020.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f10020.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return (this.f10021.size() - 1) - this.f10020.previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f10020.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return (this.f10021.size() - 1) - this.f10020.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.f10020.remove();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f10020.set(obj);
    }
}
