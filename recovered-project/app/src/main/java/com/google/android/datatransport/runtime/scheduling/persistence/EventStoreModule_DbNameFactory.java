package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class EventStoreModule_DbNameFactory implements Factory<String> {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class InstanceHolder {
        static final EventStoreModule_DbNameFactory INSTANCE = new EventStoreModule_DbNameFactory();

        private InstanceHolder() {
        }
    }

    public static EventStoreModule_DbNameFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static String dbName() {
        return (String) Preconditions.checkNotNullFromProvides(EventStoreModule.dbName());
    }

    @Override // javax.inject.Provider
    public String get() {
        return dbName();
    }
}
