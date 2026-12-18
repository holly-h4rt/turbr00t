package kotlin.reflect.jvm.internal.impl.storage;

import i.jk;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
class SingleThreadValue<T> {
    private final Thread thread = Thread.currentThread();
    private final T value;

    public SingleThreadValue(T t) {
        this.value = t;
    }

    public T getValue() {
        if (hasValue()) {
            return this.value;
        }
        jk.m6318("No value in this thread (hasValue should be checked before)");
        return null;
    }

    public boolean hasValue() {
        return this.thread == Thread.currentThread();
    }
}
