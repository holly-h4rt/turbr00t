package com.google.android.datatransport.runtime.synchronization;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface SynchronizationGuard {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public interface CriticalSection<T> {
        T execute();
    }

    <T> T runCriticalSection(CriticalSection<T> criticalSection);
}
