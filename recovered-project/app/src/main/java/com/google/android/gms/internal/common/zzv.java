package com.google.android.gms.internal.common;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
abstract class zzv extends zzk {
    final CharSequence zzb;
    final zzp zzc;
    final boolean zzd;
    int zze = 0;
    int zzf = Integer.MAX_VALUE;

    public zzv(zzw zzwVar, CharSequence charSequence) {
        this.zzc = zzwVar.zzf();
        this.zzd = zzwVar.zzg();
        this.zzb = charSequence;
    }

    @Override // com.google.android.gms.internal.common.zzk
    public final /* bridge */ /* synthetic */ Object zza() {
        int zzc;
        int zzd;
        int i2 = this.zze;
        while (true) {
            int i3 = this.zze;
            if (i3 == -1) {
                zzb();
                return null;
            }
            zzc = zzc(i3);
            if (zzc == -1) {
                zzc = this.zzb.length();
                this.zze = -1;
                zzd = -1;
            } else {
                zzd = zzd(zzc);
                this.zze = zzd;
            }
            if (zzd == i2) {
                int i4 = zzd + 1;
                this.zze = i4;
                if (i4 > this.zzb.length()) {
                    this.zze = -1;
                }
            } else {
                if (i2 < zzc) {
                    this.zzb.charAt(i2);
                    this.zzb.charAt(zzc - 1);
                }
                if (!this.zzd || i2 != zzc) {
                    break;
                }
                i2 = this.zze;
            }
        }
        int i5 = this.zzf;
        if (i5 == 1) {
            CharSequence charSequence = this.zzb;
            int length = charSequence.length();
            this.zze = -1;
            if (length > i2) {
                charSequence.charAt(length - 1);
            }
            zzc = length;
        } else {
            this.zzf = i5 - 1;
        }
        return this.zzb.subSequence(i2, zzc).toString();
    }

    public abstract int zzc(int i2);

    public abstract int zzd(int i2);
}
