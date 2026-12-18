package com.google.android.gms.common;

import android.util.Log;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class zzy {
    private static final zzy zze = new zzy(true, 3, 1, null, null, -1);
    final boolean zza;
    final String zzb;
    final Throwable zzc;
    final int zzd;

    private zzy(boolean z, int i2, int i3, String str, Throwable th, long j) {
        this.zza = z;
        this.zzd = i2;
        this.zzb = str;
        this.zzc = th;
    }

    public /* synthetic */ zzy(boolean z, int i2, int i3, String str, Throwable th, long j, byte[] bArr) {
        this(false, 1, 5, null, null, -1L);
    }

    public static zzy zzb() {
        return zze;
    }

    public static zzy zzc(String str) {
        return new zzy(false, 1, 5, str, null, -1L);
    }

    public static zzy zzd(String str, Throwable th) {
        return new zzy(false, 1, 5, str, th, -1L);
    }

    public static zzy zzf(int i2, long j) {
        return new zzy(true, i2, 1, null, null, j);
    }

    public static zzy zzg(int i2, int i3, String str, Throwable th) {
        return new zzy(false, i2, i3, str, th, -1L);
    }

    public String zza() {
        return this.zzb;
    }

    public final void zze() {
        if (this.zza || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        zza();
    }
}
