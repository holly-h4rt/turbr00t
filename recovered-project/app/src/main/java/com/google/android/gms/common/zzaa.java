package com.google.android.gms.common;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.common.zzah;
import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class zzaa {
    private String zza = null;
    private long zzb = -1;
    private zzah zzc = zzah.zzj();
    private zzah zzd = zzah.zzj();

    public final zzaa zza(String str) {
        this.zza = str;
        return this;
    }

    public final zzaa zzb(long j) {
        this.zzb = j;
        return this;
    }

    public final zzaa zzc(List list) {
        Preconditions.checkNotNull(list);
        this.zzc = zzah.zzp(list);
        return this;
    }

    public final zzaa zzd(List list) {
        Preconditions.checkNotNull(list);
        this.zzd = zzah.zzp(list);
        return this;
    }

    public final zzab zze() {
        String str;
        if (this.zza == null) {
            str = "packageName must be defined";
        } else if (this.zzb < 0) {
            str = "minimumStampedVersionNumber must be greater than or equal to 0";
        } else {
            if (!this.zzc.isEmpty() || !this.zzd.isEmpty()) {
                return new zzab(this.zza, this.zzb, this.zzc, this.zzd, null);
            }
            str = "Either orderedTestCerts or orderedProdCerts must have at least one cert";
        }
        jk.m6318(str);
        return null;
    }
}
