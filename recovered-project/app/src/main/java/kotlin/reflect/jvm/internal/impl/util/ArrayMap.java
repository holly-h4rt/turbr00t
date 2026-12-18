package kotlin.reflect.jvm.internal.impl.util;

import i.g10;
import i.t61;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ArrayMap<T> implements Iterable<T>, t61 {
    private ArrayMap() {
    }

    public /* synthetic */ ArrayMap(g10 g10Var) {
        this();
    }

    public abstract T get(int i2);

    public abstract int getSize();

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public abstract void set(int i2, T t);
}
