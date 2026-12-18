package idm.internet.download.manager;

import acr.browser.lightning.app.BrowserApp;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import i.fu;
import i.kq1;
import i.pa;
import i.rz0;
import i.t8;
import i.xq0;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MediaScannerService extends Service {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ExecutorService f17962 = Executors.newCachedThreadPool();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final fu f17963 = new fu();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Handler f17965 = new Handler(Looper.getMainLooper());

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public volatile boolean f17964 = false;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        BrowserApp.initApp(getApplication(), getApplicationContext());
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        try {
            this.f17965.removeCallbacksAndMessages(null);
            this.f17962.shutdownNow();
            if (this.f17964) {
                stopForeground(true);
            }
        } catch (Throwable unused) {
        }
        Process.killProcess(Process.myPid());
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        try {
            if (!this.f17964) {
                this.f17964 = m10823();
            }
            if (intent != null) {
                String action = intent.getAction();
                if (!TextUtils.isEmpty(action) && action.equals("com.turbr00t.idm:action_media_scanner")) {
                    String stringExtra = intent.getStringExtra("path");
                    if (!TextUtils.isEmpty(stringExtra)) {
                        this.f17963.m5447(this.f17962.submit(new xq0(this, stringExtra, false, 8)));
                        return 2;
                    }
                }
            }
            m10822();
            return 2;
        } catch (Throwable unused) {
            m10822();
            return 2;
        }
    }

    public final void onTimeout(int i2, int i3) {
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10822() {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f17963.m5445(new pa(atomicBoolean, 1));
        if (atomicBoolean.get()) {
            stopSelf();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m10823() {
        int i2 = Build.VERSION.SDK_INT;
        Context applicationContext = getApplicationContext();
        rz0.m9022(this);
        kq1 kq1Var = new kq1(applicationContext, "idm_plus_download_maintenance_notification");
        kq1Var.f8520 = kq1.m6569(getString(R.string.syncing));
        kq1Var.f8530.icon = t8.m9247(getApplicationContext());
        kq1Var.f8512 = -1;
        kq1Var.f8530.when = System.currentTimeMillis();
        kq1Var.m6570(getString(R.string.my_app_name));
        kq1Var.m6572();
        if (i2 >= 31) {
            kq1Var.f8531 = 1;
        }
        startForeground(3, kq1Var.m6578());
        return true;
    }
}
