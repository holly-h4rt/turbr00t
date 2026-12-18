package com.google.android.gms.internal.common;

import i.jk;
import i.vs1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zzai {
    public static Object[] zza(Object[] objArr, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                jk.m6313(vs1.m9732(new StringBuilder(String.valueOf(i3).length() + 9), "at index ", i3));
                return null;
            }
        }
        return objArr;
    }
}
