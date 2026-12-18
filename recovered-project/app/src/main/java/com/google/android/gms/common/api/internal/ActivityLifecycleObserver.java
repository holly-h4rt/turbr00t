package com.google.android.gms.common.api.internal;

import android.app.Activity;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public abstract class ActivityLifecycleObserver {
    public static final ActivityLifecycleObserver of(Activity activity) {
        return new zab(zaa.zaa(activity));
    }

    public abstract ActivityLifecycleObserver onStopCallOnce(Runnable runnable);
}
