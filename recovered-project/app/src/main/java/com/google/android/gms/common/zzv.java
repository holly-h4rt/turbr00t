package com.google.android.gms.common;

import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class zzv {
    private String zza = null;
    private Boolean zzb = null;
    private Boolean zzc = null;

    private zzv() {
    }

    public /* synthetic */ zzv(byte[] bArr) {
    }

    public final zzv zza(String str) {
        this.zza = str;
        return this;
    }

    public final zzv zzb(boolean z) {
        this.zzb = Boolean.valueOf(z);
        return this;
    }

    public final zzv zzc(boolean z) {
        this.zzc = Boolean.valueOf(z);
        return this;
    }

    public final zzw zzd() {
        String str;
        Boolean bool = this.zzb;
        if (bool == null) {
            str = "allowTestKeys must be set";
        } else {
            if (this.zzc != null) {
                return new zzw(this.zza, bool.booleanValue(), false, false, this.zzc.booleanValue(), false, null);
            }
            str = "isGoogleOrPlatformOnly must be set";
        }
        jk.m6318(str);
        return null;
    }
}
