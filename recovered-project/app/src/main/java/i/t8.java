package i;

import acr.browser.lightning.activity.BrowserLauncher;
import acr.browser.lightning.activity.BrowserLauncherInternal;
import acr.browser.lightning.activity.IncognitoActivity;
import acr.browser.lightning.activity.IncognitoActivityLauncher;
import acr.browser.lightning.activity.IncognitoBrowserNewTabLauncherInternal;
import acr.browser.lightning.activity.MainActivityLauncher;
import acr.browser.lightning.activity.NormalBrowserNewTabLauncherInternal;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.turbr00t.idm.R;
import idm.internet.download.manager.AppIconRestartActivity;
import idm.internet.download.manager.CustomThemePreviewActivity;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.IDMTileSettingsActivity;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.NotificationOptOutActivity;
import idm.internet.download.manager.TorrentDetails;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class t8 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String[] f13855 = {"idm.internet.download.manager.LauncherDefault", "idm.internet.download.manager.LauncherAlt01", "idm.internet.download.manager.LauncherAlt02", "idm.internet.download.manager.LauncherAlt03", "idm.internet.download.manager.LauncherAlt04"};

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final String[] f13854 = {MainActivityLauncher.class.getName(), "acr.browser.lightning.activity.MainActivityLauncherAlt01", "acr.browser.lightning.activity.MainActivityLauncherAlt02", "acr.browser.lightning.activity.MainActivityLauncherAlt03", "acr.browser.lightning.activity.MainActivityLauncherAlt04"};

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final String[] f13856 = {IncognitoActivityLauncher.class.getName(), "acr.browser.lightning.activity.IncognitoActivityLauncherAlt01", "acr.browser.lightning.activity.IncognitoActivityLauncherAlt02", "acr.browser.lightning.activity.IncognitoActivityLauncherAlt03", "acr.browser.lightning.activity.IncognitoActivityLauncherAlt04"};

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final int[] f13850 = {R.mipmap.ic_launcher, R.mipmap.ic_launcher_alt_01, R.mipmap.ic_launcher_alt_02, R.mipmap.ic_launcher_alt_03, R.mipmap.ic_launcher_alt_04};

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final int[] f13848 = {R.mipmap.ic_launcher_browser, R.mipmap.ic_launcher_browser_alt_01, R.mipmap.ic_launcher_browser_alt_02, R.mipmap.ic_launcher_browser_alt_03, R.mipmap.ic_launcher_browser_alt_04};

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final int[] f13849 = {R.drawable.idm_notification_white, R.drawable.idm_notification_alt_01, R.drawable.idm_notification_alt_02, R.drawable.idm_notification_alt_03, R.drawable.idm_notification_alt_04};

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final int[] f13852 = {R.drawable.idm_notification, R.drawable.idm_notification_alt_01_light, R.drawable.idm_notification_alt_02_light, R.drawable.idm_notification_alt_03_light, R.drawable.idm_notification_alt_04_light};

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final int[] f13853 = {R.string.launcher_icon_default_name, R.string.launcher_icon_alt_01_name, R.string.launcher_icon_alt_02_name, R.string.launcher_icon_alt_03_name, R.string.launcher_icon_alt_04_name};

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final int[] f13851 = {0, 3, 1, 2, 4};

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static boolean m9240(int i2) {
        return i2 >= 0 && i2 < 5;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static int m9241(Context context) {
        int i2 = d43.m4567(context).f11185;
        if (m9240(i2)) {
            return i2;
        }
        return 0;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static int m9242(int i2) {
        if (!m9240(i2)) {
            i2 = 0;
        }
        return f13850[i2];
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [i.ne2, java.lang.Object] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static ne2 m9243(Context context, int i2) {
        String str;
        String string = context.getString(R.string.app_name_browser);
        ?? obj = new Object();
        obj.f10227 = context;
        obj.f10226 = "idm_plus_browser_shortcut_l";
        obj.f10224 = string;
        obj.f10222 = string;
        obj.f10223 = IconCompat.m2243(context, f13848[i2]);
        obj.f10228 = new Intent[]{new Intent(context, (Class<?>) BrowserLauncher.class).setAction("android.intent.action.VIEW").putExtra("extra_data", "MainActivity")};
        if (TextUtils.isEmpty(obj.f10224)) {
            str = "Shortcut must have a non-empty label";
        } else {
            Intent[] intentArr = obj.f10228;
            if (intentArr != null && intentArr.length != 0) {
                return obj;
            }
            str = "Shortcut must have an intent";
        }
        jk.m6316(str);
        return null;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static int m9244(int i2, boolean z) {
        int[] iArr = z ? f13849 : f13852;
        if (!m9240(i2)) {
            i2 = 0;
        }
        return iArr[i2];
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static boolean m9245(String str) {
        if (str.equals(MainActivity.class.getName()) || str.equals(acr.browser.lightning.activity.MainActivity.class.getName()) || str.equals(IncognitoActivity.class.getName()) || str.equals(BrowserLauncher.class.getName()) || str.equals(BrowserLauncherInternal.class.getName()) || str.equals(NormalBrowserNewTabLauncherInternal.class.getName()) || str.equals(IncognitoBrowserNewTabLauncherInternal.class.getName()) || str.equals(IDMTileSettingsActivity.class.getName()) || str.equals(IDMSettingsActivity.class.getName()) || str.equals(TorrentDetails.class.getName()) || str.equals(UserScriptListActivity.class.getName()) || str.equals(AppIconRestartActivity.class.getName()) || str.equals(NotificationOptOutActivity.class.getName()) || str.equals(CustomThemePreviewActivity.class.getName())) {
            return true;
        }
        for (int i2 = 0; i2 < 5; i2++) {
            if (f13855[i2].equals(str) || f13854[i2].equals(str) || f13856[i2].equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m9246(Context context) {
        return f13849[m9241(context)];
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static int m9247(Context context) {
        if (d43.f4089 != null && !d43.f4089.f11078.get()) {
            return m9246(context);
        }
        int i2 = context.getSharedPreferences("app_icon_copy", 0).getInt("app_icon", 0);
        return f13849[m9240(i2) ? i2 : 0];
    }

    /* JADX WARN: Type inference failed for: r7v4, types: [i.ne2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [i.ne2, java.lang.Object] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m9248(Context context, boolean z) {
        boolean z2;
        String[] strArr;
        ShortcutManager m3410;
        Intent intent;
        int m9241 = m9241(context);
        int i2 = d43.m4567(context).f11182;
        PackageManager packageManager = context.getPackageManager();
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(9);
        int i3 = 5;
        if (z) {
            String[] strArr2 = f13855;
            arrayList.add(new ComponentName(context.getPackageName(), strArr2[m9241]));
            int i4 = 0;
            z2 = false;
            while (i4 < 5) {
                ComponentName componentName = new ComponentName(context.getPackageName(), strArr2[i4]);
                if (i4 != m9241) {
                    boolean z3 = i4 == 0;
                    int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
                    if (componentEnabledSetting != 0) {
                        z3 = componentEnabledSetting == 1;
                    }
                    if (z3) {
                        arrayList2.add(componentName);
                        z2 = true;
                    }
                }
                i4++;
            }
        } else {
            z2 = false;
        }
        int i5 = 0;
        while (true) {
            strArr = f13854;
            if (i5 >= i3) {
                break;
            }
            ((i2 == 1 && i5 == m9241) ? arrayList : arrayList2).add(new ComponentName(context.getPackageName(), strArr[i5]));
            ((i2 == 2 && i5 == m9241) ? arrayList : arrayList2).add(new ComponentName(context.getPackageName(), f13856[i5]));
            i5++;
            i3 = 5;
        }
        if (i2 != 1 || m9241 != 0) {
            int componentEnabledSetting2 = packageManager.getComponentEnabledSetting(new ComponentName(context.getPackageName(), strArr[0]));
            if (componentEnabledSetting2 != 0 && componentEnabledSetting2 == 1 && (m3410 = ab2.m3410(context.getSystemService(ab2.m3404()))) != null) {
                for (ShortcutInfo shortcutInfo : m3410.getPinnedShortcuts()) {
                    Intent intent2 = shortcutInfo.getIntent();
                    if ("idm_plus_browser_shortcut_l".equals(shortcutInfo.getId()) && shortcutInfo.isEnabled() && intent2 != null && intent2.getComponent() != null && !BrowserLauncher.class.getName().equals(intent2.getComponent().getClassName()) && !pe2.m8204(context, Collections.singletonList(m9243(context, m9241)))) {
                        throw new IllegalStateException();
                    }
                }
            }
        }
        if (z2) {
            List<ActivityManager.AppTask> appTasks = ((ActivityManager) context.getSystemService("activity")).getAppTasks();
            context.startActivity(new Intent(context, (Class<?>) AppIconRestartActivity.class).addFlags(402653184));
            for (ActivityManager.AppTask appTask : appTasks) {
                try {
                    intent = appTask.getTaskInfo().baseIntent;
                    ComponentName component = intent.getComponent();
                    if (component != null && m9245(component.getClassName())) {
                        appTask.finishAndRemoveTask();
                    }
                } catch (Throwable unused) {
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 33) {
            ArrayList arrayList3 = new ArrayList(arrayList2.size() + arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.add(new PackageManager.ComponentEnabledSetting((ComponentName) it.next(), 1, 1));
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new PackageManager.ComponentEnabledSetting((ComponentName) it2.next(), 2, 1));
            }
            packageManager.setComponentEnabledSettings(arrayList3);
        } else {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                packageManager.setComponentEnabledSetting((ComponentName) it3.next(), 1, 1);
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                packageManager.setComponentEnabledSetting((ComponentName) it4.next(), 2, 1);
            }
        }
        if (z2) {
            try {
                IconCompat m2243 = IconCompat.m2243(context, f13848[m9241]);
                String string = context.getString(R.string.app_name_browser);
                Intent action = new Intent(context, (Class<?>) BrowserLauncher.class).setAction("android.intent.action.VIEW");
                ArrayList arrayList4 = new ArrayList(3);
                ?? obj = new Object();
                obj.f10227 = context;
                obj.f10226 = "idm_plus_browser_shortcut";
                obj.f10224 = string;
                obj.f10222 = string;
                obj.f10223 = m2243;
                obj.f10228 = new Intent[]{action};
                if (TextUtils.isEmpty(string)) {
                    throw new IllegalArgumentException("Shortcut must have a non-empty label");
                }
                Intent[] intentArr = obj.f10228;
                if (intentArr == null || intentArr.length == 0) {
                    throw new IllegalArgumentException("Shortcut must have an intent");
                }
                arrayList4.add(obj);
                ?? obj2 = new Object();
                obj2.f10227 = context;
                obj2.f10226 = "idm_plus_browser_shortcut_i";
                obj2.f10224 = string;
                obj2.f10222 = string;
                obj2.f10223 = m2243;
                obj2.f10228 = new Intent[]{action};
                if (TextUtils.isEmpty(string)) {
                    throw new IllegalArgumentException("Shortcut must have a non-empty label");
                }
                Intent[] intentArr2 = obj2.f10228;
                if (intentArr2 == null || intentArr2.length == 0) {
                    throw new IllegalArgumentException("Shortcut must have an intent");
                }
                arrayList4.add(obj2);
                arrayList4.add(m9243(context, m9241));
                pe2.m8204(context, arrayList4);
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static synchronized void m9249(Context context) {
        synchronized (t8.class) {
            try {
                HashMap hashMap = new HashMap(1);
                hashMap.put("app_icon", String.valueOf(m9241(context)));
                if (rz0.m9012(context)) {
                    rz0.m9082(context, new Intent(context, (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_refresh_settings").putExtra("partial_items", hashMap));
                }
            } catch (Throwable unused) {
            }
            m9248(context, true);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static synchronized void m9250(Context context) {
        synchronized (t8.class) {
            m9248(context.getApplicationContext(), false);
        }
    }
}
