package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.base.R;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import i.df2;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zaf {
    private static final df2 zaa = new df2(0);
    private static Locale zab;

    public static String zaa(Context context, int i2) {
        int i3;
        String str;
        Resources resources = context.getResources();
        switch (i2) {
            case 1:
                i3 = R.string.common_google_play_services_install_title;
                return resources.getString(i3);
            case 2:
                i3 = R.string.common_google_play_services_update_title;
                return resources.getString(i3);
            case 3:
                i3 = R.string.common_google_play_services_enable_title;
                return resources.getString(i3);
            case 4:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 16:
            case 18:
                return null;
            case 5:
                str = "common_google_play_services_invalid_account_title";
                break;
            case 7:
                str = "common_google_play_services_network_error_title";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                new StringBuilder(String.valueOf(i2).length() + 22);
                return null;
            case 17:
                str = "common_google_play_services_sign_in_failed_title";
                break;
            case 20:
                str = "common_google_play_services_restricted_profile_title";
                break;
        }
        return zah(context, str);
    }

    public static String zab(Context context, int i2) {
        String zah = i2 == 6 ? zah(context, "common_google_play_services_resolution_required_title") : zaa(context, i2);
        return zah == null ? context.getResources().getString(R.string.common_google_play_services_notification_ticker) : zah;
    }

    public static String zac(Context context, int i2) {
        String str;
        Resources resources = context.getResources();
        String zaf = zaf(context);
        if (i2 == 1) {
            return resources.getString(R.string.common_google_play_services_install_text, zaf);
        }
        if (i2 == 2) {
            return DeviceProperties.isWearableWithoutPlayStore(context) ? resources.getString(R.string.common_google_play_services_wear_update_text) : resources.getString(R.string.common_google_play_services_update_text, zaf);
        }
        if (i2 == 3) {
            return resources.getString(R.string.common_google_play_services_enable_text, zaf);
        }
        if (i2 == 5) {
            str = "common_google_play_services_invalid_account_text";
        } else if (i2 == 7) {
            str = "common_google_play_services_network_error_text";
        } else {
            if (i2 == 9) {
                return resources.getString(R.string.common_google_play_services_unsupported_text, zaf);
            }
            if (i2 != 20) {
                switch (i2) {
                    case 16:
                        str = "common_google_play_services_api_unavailable_text";
                        break;
                    case 17:
                        str = "common_google_play_services_sign_in_failed_text";
                        break;
                    case 18:
                        return resources.getString(R.string.common_google_play_services_updating_text, zaf);
                    default:
                        return resources.getString(com.google.android.gms.common.R.string.common_google_play_services_unknown_issue, zaf);
                }
            } else {
                str = "common_google_play_services_restricted_profile_text";
            }
        }
        return zag(context, str, zaf);
    }

    public static String zad(Context context, int i2) {
        return (i2 == 6 || i2 == 19) ? zag(context, "common_google_play_services_resolution_required_text", zaf(context)) : zac(context, i2);
    }

    public static String zae(Context context, int i2) {
        return context.getResources().getString(i2 != 1 ? i2 != 2 ? i2 != 3 ? android.R.string.ok : R.string.common_google_play_services_enable_button : R.string.common_google_play_services_update_button : R.string.common_google_play_services_install_button);
    }

    public static String zaf(Context context) {
        String packageName = context.getPackageName();
        try {
            return Wrappers.packageManager(context).getApplicationLabel(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            if (!TextUtils.isEmpty(str)) {
                packageName = str;
            }
            return packageName;
        }
    }

    private static String zag(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String zah = zah(context, str);
        if (zah == null) {
            zah = resources.getString(com.google.android.gms.common.R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, zah, str2);
    }

    private static String zah(Context context, String str) {
        df2 df2Var = zaa;
        synchronized (df2Var) {
            Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            if (!locale.equals(zab)) {
                df2Var.clear();
                zab = locale;
            }
            String str2 = (String) df2Var.get(str);
            if (str2 == null) {
                Resources remoteResource = GooglePlayServicesUtil.getRemoteResource(context);
                if (remoteResource != null) {
                    int identifier = remoteResource.getIdentifier(str, "string", "com.google.android.gms");
                    if (identifier == 0) {
                        new StringBuilder(str.length() + 18);
                    } else {
                        String string = remoteResource.getString(identifier);
                        if (!TextUtils.isEmpty(string)) {
                            df2Var.put(str, string);
                            return string;
                        }
                        new StringBuilder(str.length() + 20);
                    }
                }
                str2 = null;
            }
            return str2;
        }
    }
}
