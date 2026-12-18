package i;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dd2 implements Iterator, bx, t61 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f4366;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f4367;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public bx f4368;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Iterator f4369;

    @Override // i.bx
    public final kx getContext() {
        return vf0.f15229;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i2 = this.f4366;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2 || i2 == 3) {
                        return true;
                    }
                    if (i2 == 4) {
                        return false;
                    }
                    throw m4813();
                }
                Iterator it = this.f4369;
                it.getClass();
                if (it.hasNext()) {
                    this.f4366 = 2;
                    return true;
                }
                this.f4369 = null;
            }
            this.f4366 = 5;
            bx bxVar = this.f4368;
            bxVar.getClass();
            this.f4368 = null;
            bxVar.resumeWith(zw2.f17509);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f4366;
        if (i2 == 0 || i2 == 1) {
            if (hasNext()) {
                return next();
            }
            jw0.m6360();
            return null;
        }
        if (i2 == 2) {
            this.f4366 = 1;
            Iterator it = this.f4369;
            it.getClass();
            return it.next();
        }
        if (i2 != 3) {
            throw m4813();
        }
        this.f4366 = 0;
        Object obj = this.f4367;
        this.f4367 = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // i.bx
    public final void resumeWith(Object obj) {
        qk0.m8597(obj);
        this.f4366 = 4;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final RuntimeException m4813() {
        int i2 = this.f4366;
        if (i2 == 4) {
            return new NoSuchElementException();
        }
        if (i2 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f4366);
    }
}
