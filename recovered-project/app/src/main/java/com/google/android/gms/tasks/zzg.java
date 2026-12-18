package com.google.android.gms.tasks;

import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class zzg implements Runnable {
    final /* synthetic */ zzh zza;

    public zzg(zzh zzhVar) {
        Objects.requireNonNull(zzhVar);
        this.zza = zzhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzh zzhVar = this.zza;
        synchronized (zzhVar.zzc()) {
            if (zzhVar.zzd() != null) {
                zzhVar.zzd().onCanceled();
            }
        }
    }
}
