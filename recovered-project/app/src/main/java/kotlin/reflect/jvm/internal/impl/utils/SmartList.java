package kotlin.reflect.jvm.internal.impl.utils;

import i.ab2;
import i.jw0;
import i.zw1;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class SmartList<E> extends AbstractList<E> implements RandomAccess {
    private Object myElem;
    private int mySize;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class EmptyIterator<T> implements Iterator<T> {
        private static final EmptyIterator INSTANCE = new EmptyIterator();

        private EmptyIterator() {
        }

        public static <T> EmptyIterator<T> getInstance() {
            return INSTANCE;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new IllegalStateException();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public class SingletonIterator extends SingletonIteratorBase<E> {
        private final int myInitialModCount;

        public SingletonIterator() {
            super();
            this.myInitialModCount = ((AbstractList) SmartList.this).modCount;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.SmartList.SingletonIteratorBase
        public void checkCoModification() {
            if (((AbstractList) SmartList.this).modCount == this.myInitialModCount) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) SmartList.this).modCount + "; expected: " + this.myInitialModCount);
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.SmartList.SingletonIteratorBase
        public E getElement() {
            return (E) SmartList.this.myElem;
        }

        @Override // java.util.Iterator
        public void remove() {
            checkCoModification();
            SmartList.this.clear();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static abstract class SingletonIteratorBase<T> implements Iterator<T> {
        private boolean myVisited;

        private SingletonIteratorBase() {
        }

        public abstract void checkCoModification();

        public abstract T getElement();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.myVisited;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.myVisited) {
                jw0.m6360();
                return null;
            }
            this.myVisited = true;
            checkCoModification();
            return getElement();
        }
    }

    private static /* synthetic */ void $$$reportNull$$$0(int i2) {
        String str = (i2 == 2 || i2 == 3 || i2 == 5 || i2 == 6 || i2 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i2 == 2 || i2 == 3 || i2 == 5 || i2 == 6 || i2 == 7) ? 2 : 3];
        switch (i2) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i2 == 2 || i2 == 3) {
            objArr[1] = "iterator";
        } else if (i2 == 5 || i2 == 6 || i2 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i2) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i2 != 2 && i2 != 3 && i2 != 5 && i2 != 6 && i2 != 7) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, E e) {
        int i3;
        if (i2 < 0 || i2 > (i3 = this.mySize)) {
            ab2.m3407(this.mySize, zw1.m10439(i2, "Index: ", ", Size: "));
            return;
        }
        if (i3 == 0) {
            this.myElem = e;
        } else if (i3 == 1 && i2 == 0) {
            this.myElem = new Object[]{e, this.myElem};
        } else {
            Object[] objArr = new Object[i3 + 1];
            Object obj = this.myElem;
            if (i3 == 1) {
                objArr[0] = obj;
            } else {
                Object[] objArr2 = (Object[]) obj;
                System.arraycopy(objArr2, 0, objArr, 0, i2);
                System.arraycopy(objArr2, i2, objArr, i2 + 1, this.mySize - i2);
            }
            objArr[i2] = e;
            this.myElem = objArr;
        }
        this.mySize++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        int i2 = this.mySize;
        if (i2 == 0) {
            this.myElem = e;
        } else {
            Object obj = this.myElem;
            if (i2 == 1) {
                this.myElem = new Object[]{obj, e};
            } else {
                Object[] objArr = (Object[]) obj;
                int length = objArr.length;
                if (i2 >= length) {
                    int i3 = ((length * 3) / 2) + 1;
                    int i4 = i2 + 1;
                    if (i3 < i4) {
                        i3 = i4;
                    }
                    Object[] objArr2 = new Object[i3];
                    this.myElem = objArr2;
                    System.arraycopy(objArr, 0, objArr2, 0, length);
                    objArr = objArr2;
                }
                i2 = this.mySize;
                objArr[i2] = e;
            }
        }
        this.mySize = i2 + 1;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.myElem = null;
        this.mySize = 0;
        ((AbstractList) this).modCount++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractList, java.util.List
    public E get(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.mySize)) {
            ab2.m3407(this.mySize, zw1.m10439(i2, "Index: ", ", Size: "));
            return null;
        }
        E e = (E) this.myElem;
        return i3 != 1 ? (E) ((Object[]) e)[i2] : e;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        Iterator<E> it;
        int i2;
        int i3 = this.mySize;
        if (i3 == 0) {
            it = EmptyIterator.getInstance();
            if (it != null) {
                return it;
            }
            i2 = 2;
        } else {
            if (i3 == 1) {
                return new SingletonIterator();
            }
            it = super.iterator();
            if (it != null) {
                return it;
            }
            i2 = 3;
        }
        $$$reportNull$$$0(i2);
        return it;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    @Override // java.util.AbstractList, java.util.List
    public E remove(int i2) {
        int i3;
        E e = null;
        if (i2 < 0 || i2 >= (i3 = this.mySize)) {
            ab2.m3407(this.mySize, zw1.m10439(i2, "Index: ", ", Size: "));
        } else {
            ?? r2 = this.myElem;
            if (i3 == 1) {
                this.myElem = null;
                e = r2;
            } else {
                ?? r22 = (Object[]) r2;
                ?? r4 = r22[i2];
                if (i3 == 2) {
                    this.myElem = r22[1 - i2];
                } else {
                    int i4 = (i3 - i2) - 1;
                    if (i4 > 0) {
                        System.arraycopy(r22, i2 + 1, r22, i2, i4);
                    }
                    i3 = this.mySize;
                    r22[i3 - 1] = 0;
                }
                e = r4;
            }
            this.mySize = i3 - 1;
            ((AbstractList) this).modCount++;
        }
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractList, java.util.List
    public E set(int i2, E e) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.mySize)) {
            ab2.m3407(this.mySize, zw1.m10439(i2, "Index: ", ", Size: "));
            return null;
        }
        E e2 = (E) this.myElem;
        if (i3 == 1) {
            this.myElem = e;
            return e2;
        }
        Object[] objArr = (Object[]) e2;
        E e3 = (E) objArr[i2];
        objArr[i2] = e;
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.mySize;
    }

    @Override // java.util.List
    public void sort(Comparator<? super E> comparator) {
        int i2 = this.mySize;
        if (i2 >= 2) {
            Arrays.sort((Object[]) this.myElem, 0, i2, comparator);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        if (tArr == 0) {
            $$$reportNull$$$0(4);
        }
        int length = tArr.length;
        int i2 = this.mySize;
        if (i2 == 1) {
            if (length == 0) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
                tArr2[0] = this.myElem;
                return tArr2;
            }
            tArr[0] = this.myElem;
        } else {
            if (length < i2) {
                T[] tArr3 = (T[]) Arrays.copyOf((Object[]) this.myElem, i2, tArr.getClass());
                if (tArr3 == null) {
                    $$$reportNull$$$0(6);
                }
                return tArr3;
            }
            if (i2 != 0) {
                System.arraycopy(this.myElem, 0, tArr, 0, i2);
            }
        }
        int i3 = this.mySize;
        if (length > i3) {
            tArr[i3] = 0;
        }
        return tArr;
    }
}
