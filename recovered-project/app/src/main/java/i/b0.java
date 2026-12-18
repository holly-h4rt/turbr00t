package i;

import java.util.ListIterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b0 extends a0 implements ListIterator {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ d0 f2934;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var, int i2) {
        super(d0Var, 0);
        this.f2934 = d0Var;
        int mo3796 = d0Var.mo3796();
        if (i2 < 0 || i2 > mo3796) {
            l50.m6673(vs1.m9735(i2, mo3796, "index: ", ", size: "));
            throw null;
        }
        this.f2456 = i2;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2456 > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2456;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            jw0.m6360();
            return null;
        }
        int i2 = this.f2456 - 1;
        this.f2456 = i2;
        return this.f2934.get(i2);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2456 - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
