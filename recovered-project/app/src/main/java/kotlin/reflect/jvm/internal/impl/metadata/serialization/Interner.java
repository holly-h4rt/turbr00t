package kotlin.reflect.jvm.internal.impl.metadata.serialization;

import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class Interner<T> {
    private final int firstIndex;
    private final HashMap<T, Integer> interned;
    private final Interner<T> parent;

    private final Integer find(T t) {
        Integer find;
        Interner<T> interner = this.parent;
        if (interner != null) {
            interner.interned.size();
            interner = this.parent;
            int i2 = interner.firstIndex;
        }
        return (interner == null || (find = interner.find(t)) == null) ? this.interned.get(t) : find;
    }

    public final int intern(T t) {
        Integer find = find(t);
        if (find != null) {
            return find.intValue();
        }
        int size = this.firstIndex + this.interned.size();
        this.interned.put(t, Integer.valueOf(size));
        return size;
    }
}
