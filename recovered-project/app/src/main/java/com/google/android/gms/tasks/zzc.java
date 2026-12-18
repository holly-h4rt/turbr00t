package com.google.android.gms.tasks;

import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class zzc implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzd zzb;

    public zzc(zzd zzdVar, Task task) {
        this.zza = task;
        Objects.requireNonNull(zzdVar);
        this.zzb = zzdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzd zzdVar;
        Task task = this.zza;
        boolean isCanceled = task.isCanceled();
        zzd zzdVar2 = this.zzb;
        if (isCanceled) {
            zzdVar2.zzd().zze();
            return;
        }
        try {
            this.zzb.zzd().zza(zzdVar2.zzc().then(task));
        } catch (RuntimeExecutionException e) {
            e = e;
            boolean z = e.getCause() instanceof Exception;
            zzdVar = this.zzb;
            if (z) {
                e = (Exception) e.getCause();
            }
            zzdVar.zzd().zzc(e);
        } catch (Exception e2) {
            e = e2;
            zzdVar = this.zzb;
            zzdVar.zzd().zzc(e);
        }
    }
}
