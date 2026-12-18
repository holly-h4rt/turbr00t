package kotlin.reflect.jvm.internal.impl.util;

import i.g10;
import i.ja;
import i.y;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ArrayMapImpl<T> extends ArrayMap<T> {
    public static final Companion Companion = new Companion(null);
    private Object[] data;
    private int size;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }
    }

    public ArrayMapImpl() {
        this(new Object[20], 0);
    }

    private ArrayMapImpl(Object[] objArr, int i2) {
        super(null);
        this.data = objArr;
        this.size = i2;
    }

    private final void ensureCapacity(int i2) {
        int length = this.data.length;
        if (length > i2) {
            return;
        }
        do {
            length <<= 1;
        } while (length <= i2);
        this.data = Arrays.copyOf(this.data, length);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public T get(int i2) {
        return (T) ja.m6230(i2, this.data);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public int getSize() {
        return this.size;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap, java.lang.Iterable
    public Iterator<T> iterator() {
        return new y(this) { // from class: kotlin.reflect.jvm.internal.impl.util.ArrayMapImpl$iterator$1
            private int index = -1;
            final /* synthetic */ ArrayMapImpl<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // i.y
            public void computeNext() {
                Object[] objArr;
                Object[] objArr2;
                Object[] objArr3;
                Object[] objArr4;
                do {
                    int i2 = this.index + 1;
                    this.index = i2;
                    objArr = ((ArrayMapImpl) this.this$0).data;
                    if (i2 >= objArr.length) {
                        break;
                    } else {
                        objArr4 = ((ArrayMapImpl) this.this$0).data;
                    }
                } while (objArr4[this.index] == null);
                int i3 = this.index;
                objArr2 = ((ArrayMapImpl) this.this$0).data;
                if (i3 >= objArr2.length) {
                    done();
                    return;
                }
                objArr3 = ((ArrayMapImpl) this.this$0).data;
                Object obj = objArr3[this.index];
                obj.getClass();
                setNext(obj);
            }
        };
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public void set(int i2, T t) {
        t.getClass();
        ensureCapacity(i2);
        if (this.data[i2] == null) {
            this.size = getSize() + 1;
        }
        this.data[i2] = t;
    }
}
