package com.google.android.gms.common.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Objects;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class DeviceProperties {
    private static Boolean zza;
    private static Boolean zzb;
    private static Boolean zzc;
    private static Boolean zzd;
    private static Boolean zze;
    private static Boolean zzf;
    private static Boolean zzg;
    private static Boolean zzh;
    private static Boolean zzi;
    private static Boolean zzj;
    private static Boolean zzk;
    private static Boolean zzl;
    private static Boolean zzm;
    private static Boolean zzn;
    private static Boolean zzo;
    private static Boolean zzp;
    private static Boolean zzq;

    private DeviceProperties() {
    }

    public static boolean isAuto(Context context) {
        return zze(context.getPackageManager());
    }

    public static boolean isBstar(Context context) {
        Boolean bool = zzo;
        if (bool == null) {
            bool = Boolean.valueOf(PlatformVersion.isAtLeastR() && context.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE"));
            zzo = bool;
        }
        return bool.booleanValue();
    }

    public static boolean isFoldable(Context context) {
        Boolean bool = zzd;
        if (bool == null) {
            bool = Boolean.valueOf(PlatformVersion.isAtLeastR() && context.getPackageManager().hasSystemFeature("android.hardware.sensor.hinge_angle"));
            zzd = bool;
        }
        return bool.booleanValue();
    }

    public static boolean isLatchsky(Context context) {
        Boolean bool = zzh;
        if (bool == null) {
            PackageManager packageManager = context.getPackageManager();
            bool = Boolean.valueOf(packageManager.hasSystemFeature("com.google.android.feature.services_updater") && packageManager.hasSystemFeature("cn.google.services"));
            zzh = bool;
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0080, code lost:
    
        if (r0.booleanValue() != false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isPhone(Context context) {
        boolean z;
        Boolean bool = zza;
        if (bool == null) {
            if (!isFoldable(context)) {
                if (!isTablet(context) && !isWearable(context) && !zzd(context)) {
                    Boolean bool2 = zzk;
                    if (bool2 == null) {
                        bool2 = Boolean.valueOf(context.getPackageManager().hasSystemFeature("org.chromium.arc"));
                        zzk = bool2;
                    }
                    if (!bool2.booleanValue() && !isAuto(context) && !isTv(context)) {
                        Boolean bool3 = zzn;
                        if (bool3 == null) {
                            bool3 = Boolean.valueOf(context.getPackageManager().hasSystemFeature("com.google.android.feature.AMATI_EXPERIENCE"));
                            zzn = bool3;
                        }
                        if (!bool3.booleanValue() && !isBstar(context) && !isXr(context)) {
                            Boolean bool4 = zzq;
                            if (bool4 == null) {
                                bool4 = Boolean.valueOf(context.getPackageManager().hasSystemFeature("com.google.desktop.gms"));
                                zzq = bool4;
                            }
                        }
                    }
                }
                z = false;
                bool = Boolean.valueOf(z);
                zza = bool;
            }
            z = true;
            bool = Boolean.valueOf(z);
            zza = bool;
        }
        return bool.booleanValue();
    }

    public static boolean isPhoneGo(Context context) {
        ActivityManager activityManager;
        boolean z = false;
        if (context == null) {
            return false;
        }
        Boolean bool = zzb;
        if (bool == null) {
            if (isPhone(context)) {
                if (zzi == null && (activityManager = (ActivityManager) context.getSystemService("activity")) != null) {
                    zzi = Boolean.valueOf(activityManager.isLowRamDevice());
                }
                if (Objects.equal(zzi, Boolean.TRUE)) {
                    z = true;
                }
            }
            bool = Boolean.valueOf(z);
            zzb = bool;
        }
        return bool.booleanValue();
    }

    public static boolean isSevenInchTablet(Context context) {
        return zza(context.getResources());
    }

    public static boolean isSidewinder(Context context) {
        return zzc(context);
    }

    public static boolean isTablet(Context context) {
        return isTablet(context.getResources());
    }

    public static boolean isTablet(Resources resources) {
        if (resources == null) {
            return false;
        }
        Boolean bool = zzc;
        if (bool == null) {
            bool = Boolean.valueOf((resources.getConfiguration().screenLayout & 15) > 3 || zza(resources));
            zzc = bool;
        }
        return bool.booleanValue();
    }

    public static boolean isTv(Context context) {
        return zzf(context.getPackageManager());
    }

    public static boolean isUserBuild() {
        String str = GooglePlayServicesUtilLight.GOOGLE_PLAY_GAMES_PACKAGE;
        return "user".equals(Build.TYPE);
    }

    public static boolean isWearable(Context context) {
        return zzb(context.getPackageManager());
    }

    public static boolean isWearableWithoutPlayStore(Context context) {
        return (isWearable(context) && !PlatformVersion.isAtLeastN()) || (zzc(context) && (!PlatformVersion.isAtLeastO() || PlatformVersion.isAtLeastR()));
    }

    public static boolean isXr(Context context) {
        return zzg(context.getPackageManager());
    }

    public static boolean zza(Resources resources) {
        boolean z = false;
        if (resources == null) {
            return false;
        }
        Boolean bool = zze;
        if (bool == null) {
            Configuration configuration = resources.getConfiguration();
            if ((configuration.screenLayout & 15) <= 3 && configuration.smallestScreenWidthDp >= 600) {
                z = true;
            }
            bool = Boolean.valueOf(z);
            zze = bool;
        }
        return bool.booleanValue();
    }

    public static boolean zzb(PackageManager packageManager) {
        Boolean bool = zzf;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            zzf = bool;
        }
        return bool.booleanValue();
    }

    public static boolean zzc(Context context) {
        Boolean bool = zzg;
        if (bool == null) {
            bool = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
            zzg = bool;
        }
        return bool.booleanValue();
    }

    public static boolean zzd(Context context) {
        Boolean bool = zzj;
        if (bool == null) {
            bool = Boolean.valueOf(context.getPackageManager().hasSystemFeature(PlatformVersion.isAtLeastO() ? "android.hardware.type.embedded" : "android.hardware.type.iot"));
            zzj = bool;
        }
        return bool.booleanValue();
    }

    public static boolean zze(PackageManager packageManager) {
        Boolean bool = zzl;
        if (bool == null) {
            bool = Boolean.valueOf(PlatformVersion.isAtLeastO() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            zzl = bool;
        }
        return bool.booleanValue();
    }

    public static boolean zzf(PackageManager packageManager) {
        Boolean bool = zzm;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("com.google.android.tv") || packageManager.hasSystemFeature("android.hardware.type.television") || packageManager.hasSystemFeature("android.software.leanback") || packageManager.hasSystemFeature("com.google.android.feature.AMATI_EXPERIENCE"));
            zzm = bool;
        }
        return bool.booleanValue();
    }

    public static boolean zzg(PackageManager packageManager) {
        Boolean bool = zzp;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.software.xr.api.spatial"));
            zzp = bool;
        }
        return bool.booleanValue();
    }
}
