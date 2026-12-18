package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yc0 implements Iterator, t61 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16692 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Iterator f16693;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f16694;

    public yc0(zc0 zc0Var) {
        this.f16693 = zc0Var.f17236.iterator();
        this.f16694 = zc0Var.f17235;
    }

    public yc0(Iterator it) {
        it.getClass();
        this.f16693 = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f16692;
        Iterator it = this.f16693;
        if (i2 == 0) {
            while (this.f16694 > 0 && it.hasNext()) {
                it.next();
                this.f16694--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f16692;
        Iterator it = this.f16693;
        if (i2 == 0) {
            while (this.f16694 > 0 && it.hasNext()) {
                it.next();
                this.f16694--;
            }
            return it.next();
        }
        int i3 = this.f16694;
        this.f16694 = i3 + 1;
        if (i3 >= 0) {
            return new v11(i3, it.next());
        }
        mr.m7317();
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f16692 == 0) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
