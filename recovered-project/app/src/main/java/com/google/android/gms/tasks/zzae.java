package com.google.android.gms.tasks;

import java.util.concurrent.ExecutionException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zzae<T> implements zzab<T> {
    private final Object zza = new Object();
    private final int zzb;
    private final zzw zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private Exception zzg;
    private boolean zzh;

    public zzae(int i2, zzw zzwVar) {
        this.zzb = i2;
        this.zzc = zzwVar;
    }

    private final void zza() {
        int i2 = this.zzd;
        int i3 = this.zze;
        int i4 = i2 + i3 + this.zzf;
        int i5 = this.zzb;
        if (i4 == i5) {
            if (this.zzg == null) {
                boolean z = this.zzh;
                zzw zzwVar = this.zzc;
                if (z) {
                    zzwVar.zze();
                    return;
                } else {
                    zzwVar.zza(null);
                    return;
                }
            }
            zzw zzwVar2 = this.zzc;
            int length = String.valueOf(i3).length();
            StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + length + 8 + 24);
            sb.append(i3);
            sb.append(" out of ");
            sb.append(i5);
            sb.append(" underlying tasks failed");
            zzwVar2.zzc(new ExecutionException(sb.toString(), this.zzg));
        }
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        synchronized (this.zza) {
            this.zzf++;
            this.zzh = true;
            zza();
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        synchronized (this.zza) {
            this.zze++;
            this.zzg = exc;
            zza();
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(T t) {
        synchronized (this.zza) {
            this.zzd++;
            zza();
        }
    }
}
