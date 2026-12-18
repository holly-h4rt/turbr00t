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
import i.im2;
import i.kq1;
import i.pa;
import i.rz0;
import i.t8;
import i.z81;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class TempFilesDeletionService extends Service {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final /* synthetic */ int f18010 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public volatile boolean f18011;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f18012;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ThreadPoolExecutor f18013;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final HashMap f18014;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Handler f18015;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final fu f18016;

    public TempFilesDeletionService() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(8, 8, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f18013 = threadPoolExecutor;
        this.f18014 = new HashMap();
        this.f18016 = new fu();
        this.f18015 = new Handler(Looper.getMainLooper());
        this.f18011 = false;
    }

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
            this.f18015.removeCallbacksAndMessages(null);
            this.f18013.shutdownNow();
            if (this.f18011) {
                stopForeground(true);
            }
        } catch (Throwable unused) {
        }
        Process.killProcess(Process.myPid());
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        ArrayList<String> stringArrayListExtra;
        this.f18012 = i3;
        try {
            if (!this.f18011) {
                this.f18011 = m10834();
            }
            if (intent != null) {
                String action = intent.getAction();
                if (!TextUtils.isEmpty(action) && action.equals("com.turbr00t.idm:ACTION_DELETE_TEMP_FILES") && (stringArrayListExtra = intent.getStringArrayListExtra("extra_file_paths")) != null && stringArrayListExtra.size() > 0) {
                    m10835(intent.getStringExtra("extra_download_info_uuid"), new z81(this, intent, stringArrayListExtra, 11));
                    return 2;
                }
            }
            m10833();
            return 2;
        } catch (Throwable unused) {
            m10833();
            return 2;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m10832(String str) {
        Runnable runnable;
        boolean isEmpty;
        synchronized (this.f18014) {
            runnable = (Runnable) ((ArrayDeque) this.f18014.get(str)).poll();
        }
        try {
            runnable.run();
            if (!str.isEmpty()) {
                try {
                    sendBroadcast(new Intent("com.turbr00t.idm:ACTION_TEMP_FILES_DELETED").setPackage(getPackageName()).putExtra("extra_download_info_uuid", str));
                } catch (Throwable unused) {
                }
            }
            synchronized (this.f18014) {
                isEmpty = ((ArrayDeque) this.f18014.get(str)).isEmpty();
                if (isEmpty) {
                    this.f18014.remove(str);
                }
            }
            if (isEmpty) {
                return;
            }
            this.f18016.m5447(this.f18013.submit(new im2(this, str, 1)));
        } catch (Throwable th) {
            if (!str.isEmpty()) {
                try {
                    sendBroadcast(new Intent("com.turbr00t.idm:ACTION_TEMP_FILES_DELETED").setPackage(getPackageName()).putExtra("extra_download_info_uuid", str));
                } catch (Throwable unused2) {
                }
            }
            synchronized (this.f18014) {
                boolean isEmpty2 = ((ArrayDeque) this.f18014.get(str)).isEmpty();
                if (isEmpty2) {
                    this.f18014.remove(str);
                }
                if (isEmpty2) {
                    throw th;
                }
                this.f18016.m5447(this.f18013.submit(new im2(this, str, 1)));
                throw th;
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10833() {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f18016.m5445(new pa(atomicBoolean, 2));
        if (atomicBoolean.get()) {
            stopSelf(this.f18012);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m10834() {
        int i2 = Build.VERSION.SDK_INT;
        Context applicationContext = getApplicationContext();
        rz0.m9022(this);
        kq1 kq1Var = new kq1(applicationContext, "idm_plus_download_maintenance_notification");
        kq1Var.f8520 = kq1.m6569(getString(R.string.deleting));
        kq1Var.f8530.icon = t8.m9247(getApplicationContext());
        kq1Var.f8512 = -1;
        kq1Var.f8530.when = System.currentTimeMillis();
        kq1Var.m6570(getString(R.string.my_app_name));
        kq1Var.m6572();
        if (i2 >= 31) {
            kq1Var.f8531 = 1;
        }
        startForeground(4, kq1Var.m6578());
        return true;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m10835(String str, z81 z81Var) {
        if (str == null) {
            str = "";
        }
        synchronized (this.f18014) {
            ArrayDeque arrayDeque = (ArrayDeque) this.f18014.get(str);
            if (arrayDeque != null) {
                arrayDeque.add(z81Var);
                return;
            }
            ArrayDeque arrayDeque2 = new ArrayDeque();
            arrayDeque2.add(z81Var);
            this.f18014.put(str, arrayDeque2);
            this.f18016.m5447(this.f18013.submit(new im2(this, str, 0)));
        }
    }
}
