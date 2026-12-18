package com.google.android.gms.tasks;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class zzo implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzp zzb;

    public zzo(zzp zzpVar, Task task) {
        this.zza = task;
        Objects.requireNonNull(zzpVar);
        this.zzb = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzp zzpVar;
        Task then;
        try {
            then = this.zzb.zzc().then(this.zza.getResult());
            zzpVar = this.zzb;
        } catch (RuntimeExecutionException e) {
            e = e;
            boolean z = e.getCause() instanceof Exception;
            zzpVar = this.zzb;
            if (z) {
                e = (Exception) e.getCause();
            }
        } catch (CancellationException unused) {
            this.zzb.onCanceled();
            return;
        } catch (Exception e2) {
            e = e2;
            zzpVar = this.zzb;
        }
        if (then == null) {
            e = new NullPointerException("Continuation returned null");
            zzpVar.onFailure(e);
        } else {
            Executor executor = TaskExecutors.zza;
            then.addOnSuccessListener(executor, zzpVar);
            then.addOnFailureListener(executor, zzpVar);
            then.addOnCanceledListener(executor, zzpVar);
        }
    }
}
