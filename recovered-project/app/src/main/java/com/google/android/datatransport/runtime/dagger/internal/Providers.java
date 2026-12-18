package com.google.android.datatransport.runtime.dagger.internal;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class Providers {
    private Providers() {
    }

    public static <T> Provider<T> asDaggerProvider(final javax.inject.Provider<T> provider) {
        Preconditions.checkNotNull(provider);
        return provider instanceof Provider ? (Provider) provider : new Provider<T>() { // from class: com.google.android.datatransport.runtime.dagger.internal.Providers.1
            @Override // javax.inject.Provider
            public T get() {
                return (T) javax.inject.Provider.this.get();
            }
        };
    }
}
