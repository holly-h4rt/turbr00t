package kotlin.reflect.jvm.internal;

import i.lq0;
import java.lang.ref.SoftReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ReflectProperties {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class LazySoftVal<T> extends Val<T> implements lq0 {
        private final lq0 initializer;
        private volatile SoftReference<Object> value;

        private static /* synthetic */ void $$$reportNull$$$0(int i2) {
            throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
        }

        public LazySoftVal(T t, lq0 lq0Var) {
            if (lq0Var == null) {
                $$$reportNull$$$0(0);
            }
            this.value = null;
            this.initializer = lq0Var;
            if (t != null) {
                this.value = new SoftReference<>(escape(t));
            }
        }

        @Override // kotlin.reflect.jvm.internal.ReflectProperties.Val, i.lq0
        public T invoke() {
            Object obj;
            SoftReference<Object> softReference = this.value;
            if (softReference != null && (obj = softReference.get()) != null) {
                return unescape(obj);
            }
            T t = (T) this.initializer.invoke();
            this.value = new SoftReference<>(escape(t));
            return t;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static abstract class Val<T> {
        private static final Object NULL_VALUE = new Object() { // from class: kotlin.reflect.jvm.internal.ReflectProperties.Val.1
        };

        public Object escape(T t) {
            return t == null ? NULL_VALUE : t;
        }

        public final T getValue(Object obj, Object obj2) {
            return invoke();
        }

        public abstract T invoke();

        /* JADX WARN: Multi-variable type inference failed */
        public T unescape(Object obj) {
            if (obj == NULL_VALUE) {
                return null;
            }
            return obj;
        }
    }

    private static /* synthetic */ void $$$reportNull$$$0(int i2) {
        throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
    }

    public static <T> LazySoftVal<T> lazySoft(lq0 lq0Var) {
        if (lq0Var == null) {
            $$$reportNull$$$0(1);
        }
        return lazySoft(null, lq0Var);
    }

    public static <T> LazySoftVal<T> lazySoft(T t, lq0 lq0Var) {
        if (lq0Var == null) {
            $$$reportNull$$$0(0);
        }
        return new LazySoftVal<>(t, lq0Var);
    }
}
