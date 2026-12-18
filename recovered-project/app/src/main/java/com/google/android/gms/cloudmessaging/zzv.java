package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zzv {
    private static zzv zza;
    private final Context zzb;
    private final ScheduledExecutorService zzc;
    private zzp zzd = new zzp(this, null);
    private int zze = 1;

    public zzv(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.zzc = scheduledExecutorService;
        this.zzb = context.getApplicationContext();
    }

    public static synchronized zzv zza(Context context) {
        zzv zzvVar;
        synchronized (zzv.class) {
            zzvVar = zza;
            if (zzvVar == null) {
                com.google.android.gms.internal.cloudmessaging.zzu.zza();
                zzvVar = new zzv(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new NamedThreadFactory("MessengerIpcClient"))));
                zza = zzvVar;
            }
        }
        return zzvVar;
    }

    private final synchronized Task zzf(zzs zzsVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            "Queueing ".concat(zzsVar.toString());
        }
        if (!this.zzd.zza(zzsVar)) {
            zzp zzpVar = new zzp(this, null);
            this.zzd = zzpVar;
            zzpVar.zza(zzsVar);
        }
        return zzsVar.zzb.getTask();
    }

    private final synchronized int zzg() {
        int i2;
        i2 = this.zze;
        this.zze = i2 + 1;
        return i2;
    }

    public final Task zzb(int i2, Bundle bundle) {
        return zzf(new zzr(zzg(), i2, bundle));
    }

    public final Task zzc(int i2, Bundle bundle) {
        return zzf(new zzu(zzg(), i2, bundle));
    }

    public final /* synthetic */ Context zzd() {
        return this.zzb;
    }

    public final /* synthetic */ ScheduledExecutorService zze() {
        return this.zzc;
    }
}
