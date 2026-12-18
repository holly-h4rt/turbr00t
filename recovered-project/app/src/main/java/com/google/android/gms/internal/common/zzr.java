package com.google.android.gms.internal.common;

import i.jk;
import i.l50;
import i.vs1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zzr {
    public static void zza(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static int zzb(int i2, int i3, String str) {
        String zza;
        if (i2 >= 0 && i2 < i3) {
            return i2;
        }
        if (i2 < 0) {
            zza = zzx.zza("%s (%s) must not be negative", "index", Integer.valueOf(i2));
        } else {
            if (i3 < 0) {
                jk.m6316(vs1.m9732(new StringBuilder(String.valueOf(i3).length() + 15), "negative size: ", i3));
                return 0;
            }
            zza = zzx.zza("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IndexOutOfBoundsException(zza);
    }

    public static int zzc(int i2, int i3, String str) {
        if (i2 >= 0 && i2 <= i3) {
            return i2;
        }
        l50.m6673(zze(i2, i3, "index"));
        return 0;
    }

    public static void zzd(int i2, int i3, int i4) {
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            throw new IndexOutOfBoundsException((i2 < 0 || i2 > i4) ? zze(i2, i4, "start index") : (i3 < 0 || i3 > i4) ? zze(i3, i4, "end index") : zzx.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2)));
        }
    }

    private static String zze(int i2, int i3, String str) {
        if (i2 < 0) {
            return zzx.zza("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return zzx.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        jk.m6316(vs1.m9732(new StringBuilder(String.valueOf(i3).length() + 15), "negative size: ", i3));
        return null;
    }
}
