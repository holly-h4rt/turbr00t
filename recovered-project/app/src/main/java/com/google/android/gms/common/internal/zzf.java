package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zzf extends zza {
    public final IBinder zze;
    final /* synthetic */ BaseGmsClient zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzf(BaseGmsClient baseGmsClient, int i2, IBinder iBinder, Bundle bundle) {
        super(baseGmsClient, i2, bundle);
        java.util.Objects.requireNonNull(baseGmsClient);
        this.zzf = baseGmsClient;
        this.zze = iBinder;
    }

    @Override // com.google.android.gms.common.internal.zza
    public final boolean zza() {
        try {
            IBinder iBinder = this.zze;
            Preconditions.checkNotNull(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            BaseGmsClient baseGmsClient = this.zzf;
            if (baseGmsClient.getServiceDescriptor().equals(interfaceDescriptor)) {
                IInterface createServiceInterface = baseGmsClient.createServiceInterface(this.zze);
                if (createServiceInterface != null && (baseGmsClient.zze(2, 4, createServiceInterface) || baseGmsClient.zze(3, 4, createServiceInterface))) {
                    baseGmsClient.zzn(null);
                    BaseGmsClient.BaseConnectionCallbacks zzk = baseGmsClient.zzk();
                    Bundle connectionHint = baseGmsClient.getConnectionHint();
                    if (zzk != null) {
                        baseGmsClient.zzk().onConnected(connectionHint);
                    }
                    return true;
                }
            } else {
                new StringBuilder(String.valueOf(baseGmsClient.getServiceDescriptor()).length() + 34 + String.valueOf(interfaceDescriptor).length());
            }
        } catch (RemoteException unused) {
        }
        return false;
    }

    @Override // com.google.android.gms.common.internal.zza
    public final void zzb(ConnectionResult connectionResult) {
        BaseGmsClient baseGmsClient = this.zzf;
        if (baseGmsClient.zzl() != null) {
            baseGmsClient.zzl().onConnectionFailed(connectionResult);
        }
        baseGmsClient.onConnectionFailed(connectionResult);
    }
}
