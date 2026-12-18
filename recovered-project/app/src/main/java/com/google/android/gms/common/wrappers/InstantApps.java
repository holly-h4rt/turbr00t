package com.google.android.gms.common.wrappers;

import android.content.Context;
import com.google.android.gms.common.util.PlatformVersion;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class InstantApps {
    private static Context zza;
    private static Boolean zzb;

    public static synchronized boolean isInstantApp(Context context) {
        Boolean bool;
        boolean booleanValue;
        Boolean bool2;
        synchronized (InstantApps.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = zza;
            if (context2 == null || (bool2 = zzb) == null || context2 != applicationContext) {
                zzb = null;
                if (PlatformVersion.isAtLeastO()) {
                    bool = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
                } else {
                    try {
                        context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                        bool = Boolean.TRUE;
                        zzb = bool;
                    } catch (ClassNotFoundException unused) {
                        bool = Boolean.FALSE;
                    }
                    zza = applicationContext;
                    booleanValue = bool.booleanValue();
                }
                zzb = bool;
                zza = applicationContext;
                booleanValue = bool.booleanValue();
            } else {
                booleanValue = bool2.booleanValue();
            }
        }
        return booleanValue;
    }
}
