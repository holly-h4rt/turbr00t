package i;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutManager;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.ViewConfiguration;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class pe2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static volatile ArrayList f11659;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static volatile oe2 f11660;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static void m8182(Notification.Builder builder) {
        builder.setGroupAlertBehavior(0);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static void m8183(MenuItem menuItem, ColorStateList colorStateList) {
        menuItem.setIconTintList(colorStateList);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static void m8184(MenuItem menuItem, PorterDuff.Mode mode) {
        menuItem.setIconTintMode(mode);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static boolean m8185(Context context, ne2 ne2Var) {
        return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).requestPinShortcut(ne2Var.m7541(), null);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m8186(MenuItem menuItem, char c, int i2) {
        menuItem.setAlphabeticShortcut(c, i2);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static Intent m8187(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i2) {
        return ((i2 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i2 & 1) : context.registerReceiver(broadcastReceiver, intentFilter, ContextCompat.obtainAndCheckReceiverPermission(context), handler);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static Intent m8188(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i2) {
        return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i2);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static void m8189(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setContentDescription(charSequence);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m8190(Notification.Builder builder) {
        builder.setBadgeIconType(0);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static PackageInfo m8191() {
        return WebView.getCurrentWebViewPackage();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static float m8192(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHorizontalScrollFactor();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m8193(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        int m3919 = c5.m3919(configuration) & 3;
        int m39192 = c5.m3919(configuration2) & 3;
        if (m3919 != m39192) {
            c5.m3915(configuration3, c5.m3919(configuration3) | m39192);
        }
        int m39193 = c5.m3919(configuration) & 12;
        int m39194 = c5.m3919(configuration2) & 12;
        if (m39193 != m39194) {
            c5.m3915(configuration3, c5.m3919(configuration3) | m39194);
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static boolean m8194(File file, File file2) {
        try {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m8195(Window.Callback callback, boolean z) {
        callback.onPointerCaptureChanged(z);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static float m8196(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledVerticalScrollFactor();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static boolean m8197(Context context) {
        return ab2.m3410(context.getSystemService(ab2.m3404())).isRequestPinShortcutSupported();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m8198(NotificationManager notificationManager, NotificationChannel notificationChannel) {
        notificationManager.createNotificationChannel(notificationChannel);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static Notification.Builder m8199(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static Icon m8200(Bitmap bitmap) {
        return Icon.createWithAdaptiveBitmap(bitmap);
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static void m8201(Notification.Builder builder) {
        builder.setShortcutId(null);
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static void m8202(Notification.Builder builder, long j) {
        builder.setTimeoutAfter(j);
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static void m8203(Notification.Builder builder) {
        builder.setSettingsText(null);
    }

    /* JADX WARN: Type inference failed for: r10v9, types: [i.oe2, java.lang.Object] */
    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static boolean m8204(Context context, List list) {
        Bundle bundle;
        String string;
        Bitmap decodeStream;
        Objects.requireNonNull(list);
        if (Build.VERSION.SDK_INT <= 32) {
            ArrayList arrayList = new ArrayList(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((ne2) it.next()).getClass();
            }
            list = arrayList;
        }
        if (Build.VERSION.SDK_INT <= 29) {
            Iterator it2 = new ArrayList(list).iterator();
            while (it2.hasNext()) {
                ne2 ne2Var = (ne2) it2.next();
                IconCompat iconCompat = ne2Var.f10223;
                if (iconCompat != null) {
                    int i2 = iconCompat.f1037;
                    if (i2 == 6 || i2 == 4) {
                        InputStream m2251 = iconCompat.m2251(context);
                        if (m2251 != null && (decodeStream = BitmapFactory.decodeStream(m2251)) != null) {
                            IconCompat iconCompat2 = i2 == 6 ? new IconCompat(5) : new IconCompat(1);
                            iconCompat2.f1036 = decodeStream;
                            ne2Var.f10223 = iconCompat2;
                        }
                    }
                }
                list.remove(ne2Var);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((ne2) it3.next()).m7541());
        }
        if (ab2.m3410(context.getSystemService(ab2.m3404())).updateShortcuts(arrayList2)) {
            if (f11660 == null) {
                try {
                    f11660 = (oe2) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, pe2.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
                } catch (Exception unused) {
                }
                if (f11660 == null) {
                    f11660 = new Object();
                }
            }
            f11660.getClass();
            if (f11659 == null) {
                ArrayList arrayList3 = new ArrayList();
                PackageManager packageManager = context.getPackageManager();
                Intent intent = new Intent("androidx.core.content.pm.SHORTCUT_LISTENER");
                intent.setPackage(context.getPackageName());
                Iterator<ResolveInfo> it4 = packageManager.queryIntentActivities(intent, 128).iterator();
                while (it4.hasNext()) {
                    ActivityInfo activityInfo = it4.next().activityInfo;
                    if (activityInfo != null && (bundle = activityInfo.metaData) != null && (string = bundle.getString("androidx.core.content.pm.shortcut_listener_impl")) != null) {
                        try {
                            if (Class.forName(string, false, pe2.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context) != null) {
                                throw new ClassCastException();
                                break;
                            }
                            arrayList3.add(null);
                        } catch (Exception unused2) {
                            continue;
                        }
                    }
                }
                if (f11659 == null) {
                    f11659 = arrayList3;
                }
            }
            Iterator it5 = f11659.iterator();
            if (!it5.hasNext()) {
                return true;
            }
            it5.next().getClass();
            mw.m7332();
        }
        return false;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static void m8205(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setTooltipText(charSequence);
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static void m8206(Context context, Intent intent) {
        context.startForegroundService(intent);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static void m8207(MenuItem menuItem, char c, int i2) {
        menuItem.setNumericShortcut(c, i2);
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static void m8208(WebSettings webSettings, boolean z) {
        webSettings.setSafeBrowsingEnabled(z);
    }
}
