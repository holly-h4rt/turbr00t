package kotlin.reflect.jvm.internal.impl.utils;

import i.a0;
import i.g0;
import i.g10;
import i.ja;
import i.jw0;
import i.kh1;
import i.t61;
import i.uv2;
import i.y21;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class SmartSet<T> extends g0 {
    public static final Companion Companion = new Companion(null);
    private Object data;
    private int size;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class ArrayIterator<T> implements Iterator<T>, t61 {
        private final Iterator<T> arrayIterator;

        public ArrayIterator(T[] tArr) {
            tArr.getClass();
            this.arrayIterator = new a0(tArr);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.arrayIterator.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.arrayIterator.next();
        }

        @Override // java.util.Iterator
        public Void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }

        public final <T> SmartSet<T> create() {
            return new SmartSet<>(null);
        }

        public final <T> SmartSet<T> create(Collection<? extends T> collection) {
            collection.getClass();
            SmartSet<T> smartSet = new SmartSet<>(null);
            smartSet.addAll(collection);
            return smartSet;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class SingletonIterator<T> implements Iterator<T>, t61 {
        private final T element;
        private boolean hasNext = true;

        public SingletonIterator(T t) {
            this.element = t;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.hasNext;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.hasNext) {
                this.hasNext = false;
                return this.element;
            }
            jw0.m6360();
            return null;
        }

        @Override // java.util.Iterator
        public Void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private SmartSet() {
    }

    public /* synthetic */ SmartSet(g10 g10Var) {
        this();
    }

    public static final <T> SmartSet<T> create() {
        return Companion.create();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if (i.uv2.m9560(r3).add(r6) == false) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean add(T t) {
        Object[] objArr;
        if (size() == 0) {
            this.data = t;
        } else {
            if (size() == 1) {
                if (!y21.m9980(this.data, t)) {
                    this.data = new Object[]{this.data, t};
                }
                return false;
            }
            int size = size();
            Object obj = this.data;
            obj.getClass();
            if (size < 5) {
                Object[] objArr2 = (Object[]) obj;
                if (ja.m6229(objArr2, t) < 0) {
                    if (size() == 4) {
                        Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length);
                        LinkedHashSet linkedHashSet = new LinkedHashSet(kh1.m6547(copyOf.length));
                        ja.m6217(copyOf, linkedHashSet);
                        linkedHashSet.add(t);
                        objArr = linkedHashSet;
                    } else {
                        Object[] copyOf2 = Arrays.copyOf(objArr2, size() + 1);
                        copyOf2[copyOf2.length - 1] = t;
                        objArr = copyOf2;
                    }
                    this.data = objArr;
                }
                return false;
            }
        }
        setSize(size() + 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.data = null;
        setSize(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return y21.m9980(this.data, obj);
        }
        int size = size();
        Object obj2 = this.data;
        obj2.getClass();
        return size < 5 ? ja.m6229((Object[]) obj2, obj) >= 0 : ((Set) obj2).contains(obj);
    }

    @Override // i.g0
    public int getSize() {
        return this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<T> iterator() {
        Set m9560;
        if (size() == 0) {
            m9560 = Collections.EMPTY_SET;
        } else {
            if (size() == 1) {
                return new SingletonIterator(this.data);
            }
            int size = size();
            Object obj = this.data;
            if (size < 5) {
                obj.getClass();
                return new ArrayIterator((Object[]) obj);
            }
            obj.getClass();
            m9560 = uv2.m9560(obj);
        }
        return m9560.iterator();
    }

    public void setSize(int i2) {
        this.size = i2;
    }
}
