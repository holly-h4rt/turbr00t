package kotlin.reflect.jvm.internal.impl.util;

import i.t61;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class EmptyArrayMap$iterator$1 implements Iterator, t61 {
    @Override // java.util.Iterator
    public boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public Void next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
