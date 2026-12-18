package org.jsoup.internal;

import i.og0;
import i.up;
import java.lang.ref.SoftReference;
import java.util.ArrayDeque;
import java.util.function.Supplier;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class SoftPool<T> {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Supplier f18482;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final og0 f18483 = new og0(new up(6), 1);

    public SoftPool(Supplier<T> supplier) {
        this.f18482 = supplier;
    }

    public T borrow() {
        og0 og0Var = this.f18483;
        ArrayDeque arrayDeque = (ArrayDeque) ((SoftReference) og0Var.get()).get();
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            og0Var.set(new SoftReference(arrayDeque));
        }
        return !arrayDeque.isEmpty() ? (T) arrayDeque.pop() : (T) this.f18482.get();
    }

    public void release(T t) {
        og0 og0Var = this.f18483;
        ArrayDeque arrayDeque = (ArrayDeque) ((SoftReference) og0Var.get()).get();
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            og0Var.set(new SoftReference(arrayDeque));
        }
        if (arrayDeque.size() < 12) {
            arrayDeque.push(t);
        }
    }
}
