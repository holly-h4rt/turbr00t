package com.google.android.gms.common.api.internal;

import i.jk;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zab extends ActivityLifecycleObserver {
    private final WeakReference zaa;

    public zab(zaa zaaVar) {
        this.zaa = new WeakReference(zaaVar);
    }

    @Override // com.google.android.gms.common.api.internal.ActivityLifecycleObserver
    public final ActivityLifecycleObserver onStopCallOnce(Runnable runnable) {
        zaa zaaVar = (zaa) this.zaa.get();
        if (zaaVar != null) {
            zaaVar.zab(runnable);
            return this;
        }
        jk.m6318("The target activity has already been GC'd");
        return null;
    }
}
