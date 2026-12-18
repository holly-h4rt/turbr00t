package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fd2 implements Iterator, t61 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f5532 = true;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f5533;

    public fd2(Object obj) {
        this.f5533 = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5532;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f5532) {
            this.f5532 = false;
            return this.f5533;
        }
        jw0.m6360();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
