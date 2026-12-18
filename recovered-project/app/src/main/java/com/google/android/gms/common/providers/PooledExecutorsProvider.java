package com.google.android.gms.common.providers;

import java.util.concurrent.ScheduledExecutorService;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class PooledExecutorsProvider {
    private static PooledExecutorFactory zza;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public interface PooledExecutorFactory {
        ScheduledExecutorService newSingleThreadScheduledExecutor();
    }

    private PooledExecutorsProvider() {
    }

    public static synchronized PooledExecutorFactory getInstance() {
        PooledExecutorFactory pooledExecutorFactory;
        synchronized (PooledExecutorsProvider.class) {
            pooledExecutorFactory = zza;
            if (pooledExecutorFactory == null) {
                pooledExecutorFactory = new zza();
                zza = pooledExecutorFactory;
            }
        }
        return pooledExecutorFactory;
    }
}
