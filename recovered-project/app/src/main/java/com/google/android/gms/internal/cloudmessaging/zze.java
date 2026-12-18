package com.google.android.gms.internal.cloudmessaging;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.cloudmessaging.RegisterRequest;
import com.google.android.gms.cloudmessaging.UnregisterRequest;
import com.google.android.gms.common.api.ApiMetadata;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zze extends zza implements IInterface {
    public zze(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
    }

    public final void zzc(zzg zzgVar, RegisterRequest registerRequest, ApiMetadata apiMetadata) {
        Parcel zza = zza();
        zzc.zzc(zza, zzgVar);
        zzc.zzb(zza, registerRequest);
        zzc.zzb(zza, apiMetadata);
        zzb(1, zza);
    }

    public final void zzd(IStatusCallback iStatusCallback, UnregisterRequest unregisterRequest, ApiMetadata apiMetadata) {
        Parcel zza = zza();
        zzc.zzc(zza, iStatusCallback);
        zzc.zzb(zza, unregisterRequest);
        zzc.zzb(zza, apiMetadata);
        zzb(2, zza);
    }
}
