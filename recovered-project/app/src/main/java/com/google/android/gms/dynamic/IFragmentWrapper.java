package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zzc;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface IFragmentWrapper extends IInterface {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static abstract class Stub extends com.google.android.gms.internal.common.zzb implements IFragmentWrapper {
        public Stub() {
            super("com.google.android.gms.dynamic.IFragmentWrapper");
        }

        public static IFragmentWrapper asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IFragmentWrapper");
            return queryLocalInterface instanceof IFragmentWrapper ? (IFragmentWrapper) queryLocalInterface : new zza(iBinder);
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:1:0x0000. Please report as an issue. */
        @Override // com.google.android.gms.internal.common.zzb
        public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) {
            IInterface zzb;
            int i4;
            int i5;
            int i6;
            switch (i2) {
                case 2:
                    zzb = zzb();
                    parcel2.writeNoException();
                    zzc.zze(parcel2, zzb);
                    return true;
                case 3:
                    Bundle zzc = zzc();
                    parcel2.writeNoException();
                    zzc.zzd(parcel2, zzc);
                    return true;
                case 4:
                    i4 = zzd();
                    parcel2.writeNoException();
                    i5 = i4;
                    parcel2.writeInt(i5);
                    return true;
                case 5:
                    zzb = zze();
                    parcel2.writeNoException();
                    zzc.zze(parcel2, zzb);
                    return true;
                case 6:
                    zzb = zzf();
                    parcel2.writeNoException();
                    zzc.zze(parcel2, zzb);
                    return true;
                case 7:
                    i6 = zzg();
                    parcel2.writeNoException();
                    int i7 = zzc.zza;
                    i5 = i6;
                    parcel2.writeInt(i5);
                    return true;
                case 8:
                    String zzh = zzh();
                    parcel2.writeNoException();
                    parcel2.writeString(zzh);
                    return true;
                case 9:
                    zzb = zzi();
                    parcel2.writeNoException();
                    zzc.zze(parcel2, zzb);
                    return true;
                case 10:
                    i4 = zzj();
                    parcel2.writeNoException();
                    i5 = i4;
                    parcel2.writeInt(i5);
                    return true;
                case 11:
                    i6 = zzk();
                    parcel2.writeNoException();
                    int i72 = zzc.zza;
                    i5 = i6;
                    parcel2.writeInt(i5);
                    return true;
                case 12:
                    zzb = zzl();
                    parcel2.writeNoException();
                    zzc.zze(parcel2, zzb);
                    return true;
                case 13:
                    i6 = zzm();
                    parcel2.writeNoException();
                    int i722 = zzc.zza;
                    i5 = i6;
                    parcel2.writeInt(i5);
                    return true;
                case 14:
                    i6 = zzn();
                    parcel2.writeNoException();
                    int i7222 = zzc.zza;
                    i5 = i6;
                    parcel2.writeInt(i5);
                    return true;
                case 15:
                    i6 = zzo();
                    parcel2.writeNoException();
                    int i72222 = zzc.zza;
                    i5 = i6;
                    parcel2.writeInt(i5);
                    return true;
                case 16:
                    i6 = zzp();
                    parcel2.writeNoException();
                    int i722222 = zzc.zza;
                    i5 = i6;
                    parcel2.writeInt(i5);
                    return true;
                case 17:
                    i6 = zzq();
                    parcel2.writeNoException();
                    int i7222222 = zzc.zza;
                    i5 = i6;
                    parcel2.writeInt(i5);
                    return true;
                case 18:
                    i6 = zzr();
                    parcel2.writeNoException();
                    int i72222222 = zzc.zza;
                    i5 = i6;
                    parcel2.writeInt(i5);
                    return true;
                case 19:
                    i6 = zzs();
                    parcel2.writeNoException();
                    int i722222222 = zzc.zza;
                    i5 = i6;
                    parcel2.writeInt(i5);
                    return true;
                case 20:
                    IObjectWrapper asInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    zzc.zzf(parcel);
                    zzt(asInterface);
                    parcel2.writeNoException();
                    return true;
                case 21:
                    boolean zza = zzc.zza(parcel);
                    zzc.zzf(parcel);
                    zzu(zza);
                    parcel2.writeNoException();
                    return true;
                case 22:
                    boolean zza2 = zzc.zza(parcel);
                    zzc.zzf(parcel);
                    zzv(zza2);
                    parcel2.writeNoException();
                    return true;
                case 23:
                    boolean zza3 = zzc.zza(parcel);
                    zzc.zzf(parcel);
                    zzw(zza3);
                    parcel2.writeNoException();
                    return true;
                case 24:
                    boolean zza4 = zzc.zza(parcel);
                    zzc.zzf(parcel);
                    zzx(zza4);
                    parcel2.writeNoException();
                    return true;
                case 25:
                    Intent intent = (Intent) zzc.zzb(parcel, Intent.CREATOR);
                    zzc.zzf(parcel);
                    zzy(intent);
                    parcel2.writeNoException();
                    return true;
                case 26:
                    Intent intent2 = (Intent) zzc.zzb(parcel, Intent.CREATOR);
                    int readInt = parcel.readInt();
                    zzc.zzf(parcel);
                    zzz(intent2, readInt);
                    parcel2.writeNoException();
                    return true;
                case 27:
                    IObjectWrapper asInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    zzc.zzf(parcel);
                    zzA(asInterface2);
                    parcel2.writeNoException();
                    return true;
                default:
                    return false;
            }
        }
    }

    void zzA(IObjectWrapper iObjectWrapper);

    IObjectWrapper zzb();

    Bundle zzc();

    int zzd();

    IFragmentWrapper zze();

    IObjectWrapper zzf();

    boolean zzg();

    String zzh();

    IFragmentWrapper zzi();

    int zzj();

    boolean zzk();

    IObjectWrapper zzl();

    boolean zzm();

    boolean zzn();

    boolean zzo();

    boolean zzp();

    boolean zzq();

    boolean zzr();

    boolean zzs();

    void zzt(IObjectWrapper iObjectWrapper);

    void zzu(boolean z);

    void zzv(boolean z);

    void zzw(boolean z);

    void zzx(boolean z);

    void zzy(Intent intent);

    void zzz(Intent intent, int i2);
}
