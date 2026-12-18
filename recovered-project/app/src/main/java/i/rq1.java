package i;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rq1 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static String f12995;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static qq1 f12996;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final NotificationManager f12998;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f12999;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Object f12997 = new Object();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static HashSet f12993 = new HashSet();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final Object f12994 = new Object();

    public rq1(Context context) {
        this.f12999 = context;
        this.f12998 = (NotificationManager) context.getSystemService("notification");
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8884(NotificationChannel notificationChannel) {
        pe2.m8198(this.f12998, notificationChannel);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8885(int i2) {
        this.f12998.cancel(null, i2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m8886(String str, int i2, Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            this.f12998.notify(str, i2, notification);
            return;
        }
        nq1 nq1Var = new nq1(this.f12999.getPackageName(), i2, str, notification);
        synchronized (f12994) {
            qq1 qq1Var = f12996;
            if (qq1Var == null) {
                qq1Var = new qq1(this.f12999.getApplicationContext());
                f12996 = qq1Var;
            }
            qq1Var.f12426.obtainMessage(0, nq1Var).sendToTarget();
        }
        this.f12998.cancel(str, i2);
    }
}
