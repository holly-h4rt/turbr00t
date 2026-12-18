package androidx.core.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import i.b1;
import i.c1;
import i.e10;
import i.f30;
import i.fb1;
import i.gb1;
import i.i7;
import i.ji;
import i.jk;
import i.jw0;
import i.ns;
import i.pe2;
import i.q52;
import i.r52;
import i.rq1;
import i.t52;
import java.io.File;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ContextCompat {
    private static final String DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION_SUFFIX = ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
    public static final int RECEIVER_EXPORTED = 2;
    public static final int RECEIVER_NOT_EXPORTED = 4;
    public static final int RECEIVER_VISIBLE_TO_INSTANT_APPS = 1;
    private static final String TAG = "ContextCompat";
    private static final Object sSync = new Object();

    public static int checkSelfPermission(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : !new rq1(context).f12998.areNotificationsEnabled() ? -1 : 0;
        }
        jk.m6313("permission must be non-null");
        return 0;
    }

    public static Context createAttributionContext(Context context, String str) {
        return Build.VERSION.SDK_INT >= 30 ? b1.m3592(context, str) : context;
    }

    public static Context createDeviceProtectedStorageContext(Context context) {
        return context.createDeviceProtectedStorageContext();
    }

    private static File createFilesDir(File file) {
        synchronized (sSync) {
            if (!file.exists() && !file.mkdirs()) {
                file.getPath();
            }
        }
        return file;
    }

    public static String getAttributionTag(Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            return b1.m3585(context);
        }
        return null;
    }

    public static File getCodeCacheDir(Context context) {
        return context.getCodeCacheDir();
    }

    public static int getColor(Context context, int i2) {
        return context.getColor(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0040, code lost:
    
        if (r6 == r8.hashCode()) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList getColorStateList(Context context, int i2) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        q52 q52Var;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        r52 r52Var = new r52(resources, theme);
        synchronized (t52.f13828) {
            SparseArray sparseArray = (SparseArray) t52.f13826.get(r52Var);
            colorStateList = null;
            if (sparseArray != null && sparseArray.size() > 0 && (q52Var = (q52) sparseArray.get(i2)) != null) {
                if (q52Var.f12038.equals(resources.getConfiguration())) {
                    int i3 = q52Var.f12040;
                    if (theme == null) {
                        if (i3 != 0) {
                        }
                        colorStateList2 = q52Var.f12039;
                    }
                }
                sparseArray.remove(i2);
            }
            colorStateList2 = null;
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        ThreadLocal threadLocal = t52.f13827;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i2, typedValue, true);
        int i4 = typedValue.type;
        if (i4 < 28 || i4 > 31) {
            try {
                colorStateList = ns.m7569(resources, resources.getXml(i2), theme);
            } catch (Exception unused) {
            }
        }
        if (colorStateList == null) {
            return resources.getColorStateList(i2, theme);
        }
        synchronized (t52.f13828) {
            WeakHashMap weakHashMap = t52.f13826;
            SparseArray sparseArray2 = (SparseArray) weakHashMap.get(r52Var);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                weakHashMap.put(r52Var, sparseArray2);
            }
            sparseArray2.append(i2, new q52(colorStateList, r52Var.f12756.getConfiguration(), theme));
        }
        return colorStateList;
    }

    public static Context getContextForLanguage(Context context) {
        fb1 m5332;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            Object systemService = context.getSystemService("locale");
            m5332 = systemService != null ? new fb1(new gb1(c1.m3887(systemService))) : fb1.f5482;
        } else {
            m5332 = fb1.m5332(e10.m5043(context));
        }
        if (i2 > 32 || m5332.f5483.f6089.isEmpty()) {
            return context;
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocales(m5332.f5483.f6089);
        return context.createConfigurationContext(configuration);
    }

    public static File getDataDir(Context context) {
        return context.getDataDir();
    }

    public static Display getDisplayOrDefault(Context context) {
        return Build.VERSION.SDK_INT >= 30 ? b1.m3590(context) : ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    public static Drawable getDrawable(Context context, int i2) {
        return context.getDrawable(i2);
    }

    public static File[] getExternalCacheDirs(Context context) {
        return context.getExternalCacheDirs();
    }

    public static File[] getExternalFilesDirs(Context context, String str) {
        return context.getExternalFilesDirs(str);
    }

    public static Executor getMainExecutor(Context context) {
        return i7.m6044(context);
    }

    public static File getNoBackupFilesDir(Context context) {
        return context.getNoBackupFilesDir();
    }

    public static File[] getObbDirs(Context context) {
        return context.getObbDirs();
    }

    public static String getString(Context context, int i2) {
        return getContextForLanguage(context).getString(i2);
    }

    public static <T> T getSystemService(Context context, Class<T> cls) {
        return (T) context.getSystemService(cls);
    }

    public static String getSystemServiceName(Context context, Class<?> cls) {
        return context.getSystemServiceName(cls);
    }

    public static boolean isDeviceProtectedStorage(Context context) {
        return context.isDeviceProtectedStorage();
    }

    public static String obtainAndCheckReceiverPermission(Context context) {
        String str = context.getApplicationContext().getPackageName() + DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION_SUFFIX;
        if (ji.m6277(context, str) == 0) {
            return str;
        }
        String str2 = context.getOpPackageName() + DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION_SUFFIX;
        if (ji.m6277(context, str2) == 0) {
            return str2;
        }
        jw0.m6363(f30.m5288("Permission ", str2, " is required by your application to receive broadcasts, please add it to your manifest"));
        return null;
    }

    public static Intent registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i2) {
        return registerReceiver(context, broadcastReceiver, intentFilter, null, null, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i2) {
        String str2;
        if ((i2 & 1) != 0) {
            if ((i2 & 4) != 0) {
                str2 = "Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED";
                jk.m6316(str2);
                return null;
            }
            i2 |= 2;
        }
        if ((i2 & 2) == 0) {
            if ((i2 & 4) == 0) {
                str2 = "One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required";
                jk.m6316(str2);
                return null;
            }
            return Build.VERSION.SDK_INT < 33 ? pe2.m8188(context, broadcastReceiver, intentFilter, str, handler, i2) : pe2.m8187(context, broadcastReceiver, intentFilter, str, handler, i2);
        }
        if ((i2 & 4) != 0) {
            str2 = "Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED";
            jk.m6316(str2);
            return null;
        }
        if (Build.VERSION.SDK_INT < 33) {
        }
    }

    public static boolean startActivities(Context context, Intent[] intentArr) {
        return startActivities(context, intentArr, null);
    }

    public static boolean startActivities(Context context, Intent[] intentArr, Bundle bundle) {
        context.startActivities(intentArr, bundle);
        return true;
    }

    public static void startActivity(Context context, Intent intent, Bundle bundle) {
        context.startActivity(intent, bundle);
    }

    public static void startForegroundService(Context context, Intent intent) {
        pe2.m8206(context, intent);
    }
}
