package com.google.android.gms.tasks;

import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class zze implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzf zzb;

    public zze(zzf zzfVar, Task task) {
        this.zza = task;
        Objects.requireNonNull(zzfVar);
        this.zzb = zzfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzf zzfVar;
        try {
            Task task = (Task) this.zzb.zzc().then(this.zza);
            zzf zzfVar2 = this.zzb;
            if (task == null) {
                zzfVar2.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = TaskExecutors.zza;
            task.addOnSuccessListener(executor, zzfVar2);
            task.addOnFailureListener(executor, zzfVar2);
            task.addOnCanceledListener(executor, zzfVar2);
        } catch (RuntimeExecutionException e) {
            e = e;
            boolean z = e.getCause() instanceof Exception;
            zzfVar = this.zzb;
            if (z) {
                e = (Exception) e.getCause();
            }
            zzfVar.zzd().zzc(e);
        } catch (Exception e2) {
            e = e2;
            zzfVar = this.zzb;
            zzfVar.zzd().zzc(e);
        }
    }
}
