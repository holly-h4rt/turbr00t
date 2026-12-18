package idm.internet.download.manager;

import acr.browser.lightning.app.BrowserApp;
import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.turbr00t.idm.R;
import i.d43;
import i.kq1;
import i.lx0;
import i.rz0;
import i.t8;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.Calendar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class LogcatCaptureService extends IntentService {
    public LogcatCaptureService() {
        super("LogcatCaptureService");
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m10760() {
        FileOutputStream fileOutputStream = null;
        try {
            SystemClock.sleep(2000L);
            lx0 lx0Var = new lx0(d43.f4112.getCacheDir(), "idm_crash.log");
            lx0Var.m7000();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("logcat -d").getInputStream()));
            fileOutputStream = lx0Var.m7025(null);
            fileOutputStream.write("Time: ".getBytes("UTF-8"));
            fileOutputStream.write(rz0.m8985(d43.f4112, Calendar.getInstance()).toString().getBytes("UTF-8"));
            fileOutputStream.write("\n".getBytes("UTF-8"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!d43.m4229(readLine)) {
                    fileOutputStream.write(readLine.getBytes("UTF-8"));
                    fileOutputStream.write("\n".getBytes("UTF-8"));
                }
            }
            fileOutputStream.flush();
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        BrowserApp.initApp(getApplication(), getApplicationContext());
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if (r2 != false) goto L13;
     */
    @Override // android.app.IntentService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onHandleIntent(Intent intent) {
        boolean z = false;
        try {
            z = m10761(getString(R.string.capture_app_log));
            if (intent != null && "android.1dm.action.CAPTURE_LOGCAT".equals(intent.getAction())) {
                m10760();
            }
        } catch (Throwable th) {
            try {
                th.printStackTrace();
            } finally {
                if (z) {
                    stopForeground(true);
                }
                Process.killProcess(Process.myPid());
            }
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
    public final boolean m10761(String str) {
        int i2 = Build.VERSION.SDK_INT;
        Context applicationContext = getApplicationContext();
        rz0.m9022(this);
        kq1 kq1Var = new kq1(applicationContext, "idm_plus_download_maintenance_notification");
        kq1Var.f8520 = kq1.m6569(str);
        kq1Var.f8530.icon = t8.m9247(getApplicationContext());
        kq1Var.f8512 = -1;
        kq1Var.f8530.when = System.currentTimeMillis();
        kq1Var.m6570(getString(R.string.my_app_name));
        kq1Var.m6572();
        if (i2 >= 31) {
            kq1Var.f8531 = 1;
        }
        startForeground(6, kq1Var.m6578());
        return true;
    }
}
