package i;

import android.app.Activity;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.Insets;
import android.os.Trace;
import android.webkit.WebSettings;
import androidx.work.impl.foreground.SystemForegroundService;
import i.iy1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class n7 {
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m7466(SystemForegroundService systemForegroundService, int i2, Notification notification, int i3) {
        systemForegroundService.startForeground(i2, notification, i3);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m7467(SystemForegroundService systemForegroundService, int i2, Notification notification, int i3) {
        try {
            systemForegroundService.startForeground(i2, notification, i3);
        } catch (ForegroundServiceStartNotAllowedException | SecurityException unused) {
            qb1 m8390 = qb1.m8390();
            int i4 = SystemForegroundService.f1732;
            m8390.getClass();
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static void m7468(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static void m7469(WebSettings webSettings, int i2) {
        webSettings.setForceDark(i2);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static Object m7470() {
        switch (vs1.m9748(1)) {
            case 0:
                return BlendMode.CLEAR;
            case 1:
                return BlendMode.SRC;
            case 2:
                return BlendMode.DST;
            case 3:
                return BlendMode.SRC_OVER;
            case 4:
                return BlendMode.DST_OVER;
            case 5:
                return BlendMode.SRC_IN;
            case 6:
                return BlendMode.DST_IN;
            case 7:
                return BlendMode.SRC_OUT;
            case 8:
                return BlendMode.DST_OUT;
            case 9:
                return BlendMode.SRC_ATOP;
            case 10:
                return BlendMode.DST_ATOP;
            case 11:
                return BlendMode.XOR;
            case 12:
                return BlendMode.PLUS;
            case 13:
                return BlendMode.MODULATE;
            case 14:
                return BlendMode.SCREEN;
            case 15:
                return BlendMode.OVERLAY;
            case 16:
                return BlendMode.DARKEN;
            case 17:
                return BlendMode.LIGHTEN;
            case 18:
                return BlendMode.COLOR_DODGE;
            case 19:
                return BlendMode.COLOR_BURN;
            case 20:
                return BlendMode.HARD_LIGHT;
            case 21:
                return BlendMode.SOFT_LIGHT;
            case 22:
                return BlendMode.DIFFERENCE;
            case 23:
                return BlendMode.EXCLUSION;
            case 24:
                return BlendMode.MULTIPLY;
            case 25:
                return BlendMode.HUE;
            case 26:
                return BlendMode.SATURATION;
            case 27:
                return BlendMode.COLOR;
            case 28:
                return BlendMode.LUMINOSITY;
            default:
                return null;
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static Insets m7471(int i2, int i3, int i4, int i5) {
        return Insets.of(i2, i3, i4, i5);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static boolean m7472() {
        return Trace.isEnabled();
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static void m7473(Notification.Builder builder, boolean z) {
        builder.setAllowSystemGeneratedContextualActions(z);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m7474(Notification.Builder builder) {
        builder.setBubbleMetadata(null);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m7475(Resources.Theme theme) {
        theme.rebase();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final void m7476(Activity activity, iy1.a aVar) {
        activity.registerActivityLifecycleCallbacks(aVar);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m7477(WebSettings webSettings) {
        return webSettings.getForceDark();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static ColorFilter m7478(Object obj) {
        return new BlendModeColorFilter(0, (BlendMode) obj);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static String m7479(Context context) {
        return context.getOpPackageName();
    }
}
