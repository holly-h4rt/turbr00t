package com.google.firebase.inject;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface Deferred<T> {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public interface DeferredHandler<T> {
        void handle(Provider<T> provider);
    }

    void whenAvailable(DeferredHandler<T> deferredHandler);
}
