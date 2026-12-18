package acr.browser.lightning.app;

import acr.browser.lightning.activity.UISettings;
import acr.browser.lightning.utils.AdBlock;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.webkit.WebView;
import com.aspsine.multithreaddownload.util.PosixCalls;
import com.frostwire.jlibtorrent.swig.libtorrent;
import com.frostwire.jlibtorrent.swig.libtorrent_jni;
import com.frostwire.jlibtorrent.swig.posix_wrapper;
import i.bn1;
import i.cz;
import i.d43;
import i.jy1;
import i.k13;
import i.ky0;
import i.mz;
import i.ol;
import i.om2;
import i.p7;
import i.rz0;
import i.t80;
import i.y7;
import i.zc3;
import java.lang.Thread;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class BrowserApp extends bn1 {
    private static AppComponent mAppComponent;
    private static AppModule mAppModule;
    private static final AtomicBoolean mInitialized = new AtomicBoolean(false);

    public static Application get(Context context) {
        return (Application) (context == null ? d43.f4112 : context.getApplicationContext());
    }

    public static AppComponent getAppComponent() {
        return mAppComponent;
    }

    public static ol getBus(Context context) {
        Application application;
        if (context != null) {
            if (!(context instanceof Application)) {
                if (context.getApplicationContext() instanceof Application) {
                    context = context.getApplicationContext();
                }
            }
            application = (Application) context;
            initApp(application, null);
        } else {
            Context context2 = d43.f4112;
            if (context2 instanceof Application) {
                application = (Application) context2;
                initApp(application, null);
            }
        }
        return mAppModule.provideBus();
    }

    private static String getNameFromActivityThread() {
        try {
            return Application.getProcessName();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void init(Context context) {
        AtomicBoolean atomicBoolean = d43.f4073;
        try {
            d43.m4697();
            d43.m4756();
            d43.m4479(true);
            d43.m4685(true);
            d43.m4352(d43.f4112);
            AtomicInteger atomicInteger = d43.f4115;
            om2 om2Var = (om2) t80.m9252().m9257().f9939;
            om2Var.getClass();
            int i2 = 0;
            Cursor cursor = null;
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select max(ordernum) as ordernum from downloads", null);
                if (cursor.moveToNext()) {
                    i2 = cursor.getInt(cursor.getColumnIndex("ordernum"));
                }
            } catch (Throwable unused) {
            }
            d43.m4385(cursor);
            atomicInteger.set(i2);
            d43.m4211(d43.m4562(context));
            atomicBoolean.set(true);
            d43.m4740(true);
            rz0.m9022(context);
        } catch (Throwable th) {
            atomicBoolean.set(true);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x01ba, code lost:
    
        if (i.d43.m4273(r0, r9.getPackageName() + ":DownloadService", r9.getPackageName() + ":IDMVpnService") == false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void initApp(Application application, Context context) {
        AtomicBoolean atomicBoolean = mInitialized;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        if (application == null && (context instanceof Application)) {
            application = (Application) context;
        }
        Context applicationContext = application.getApplicationContext();
        String nameFromActivityThread = getNameFromActivityThread();
        boolean m4273 = d43.m4273(nameFromActivityThread, application.getPackageName() + ":MediaPlaybackService");
        d43.f4112 = applicationContext;
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null && !(defaultUncaughtExceptionHandler instanceof ky0)) {
            Thread.setDefaultUncaughtExceptionHandler(new ky0(defaultUncaughtExceptionHandler, m4273));
        }
        mAppModule = new AppModule(application);
        if (nameFromActivityThread != null) {
            try {
                if (!d43.m4339(nameFromActivityThread, application.getPackageName())) {
                    String[] split = nameFromActivityThread.split(":");
                    WebView.setDataDirectorySuffix(split.length > 1 ? split[split.length - 1] : nameFromActivityThread);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (m4273) {
            return;
        }
        int i2 = 3;
        int i3 = 4;
        if (d43.m4273(nameFromActivityThread, application.getPackageName() + ":MediaScannerService", application.getPackageName() + ":IDMTileService", application.getPackageName() + ":DownloadReceiver", application.getPackageName() + ":CheckAppVersion", application.getPackageName() + ":ActionBackup", application.getPackageName() + ":PassDownloadTo1DMPlusSettings", application.getPackageName() + ":UpdateSettingsService", application.getPackageName() + ":TempFilesDeletionService", application.getPackageName() + ":LogcatCaptureService")) {
            return;
        }
        boolean z = d43.m4567(applicationContext).f11381;
        LinkedHashMap linkedHashMap = rz0.O;
        try {
            WebView.setWebContentsDebuggingEnabled(z);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            p7.m8078().m8122(new y7(applicationContext, i2));
        } catch (Throwable unused) {
            init(applicationContext);
        }
        if (!TextUtils.isEmpty(nameFromActivityThread)) {
        }
        p7.m8078().m8121(new y7(applicationContext, i3));
        mAppComponent = DaggerAppComponent.builder().appModule(mAppModule).build();
        ActivityLifecycleListener activityLifecycleListener = new ActivityLifecycleListener();
        application.registerActivityLifecycleCallbacks(activityLifecycleListener);
        jy1.f8041.f8043.mo5099(activityLifecycleListener);
        try {
            if (!d43.m4567(applicationContext).f11288 && TextUtils.isEmpty(d43.m4567(applicationContext).f11293) && applicationContext == null) {
                throw new IllegalArgumentException("Please provide a valid Context.");
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        t80 m9252 = t80.m9252();
        m9252.getClass();
        m9252.f13863 = mz.m7342(applicationContext);
        try {
            d43.m4469(true);
            d43.f4101.set(true);
            libtorrent_jni.version();
            if (d43.m4567(applicationContext).f11151) {
                d43.m4469(false);
            }
        } catch (Throwable unused2) {
            d43.m4469(false);
            d43.f4101.set(false);
        }
        try {
            if (d43.f4106.get()) {
                posix_wrapper posix_wrapperVar = new posix_wrapper();
                posix_wrapperVar.swigReleaseOwnership();
                libtorrent.set_posix_wrapper(posix_wrapperVar);
                PosixCalls.f1806 = true;
            }
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
    }

    public static boolean isRelease() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$initApp$1(Context context) {
        try {
            rz0.m9036(context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            d43.m4239(false);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            k13.m6389(context).m6433();
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        try {
            context.getClass();
            zc3.m10348(context).m10350("idm_userscript_update_check");
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        try {
            rz0.m9041(context, false);
        } catch (Throwable unused) {
        }
        try {
            rz0.m9031(context, null, false);
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        try {
            UISettings.getInstance(context);
        } catch (Throwable th6) {
            th6.printStackTrace();
        }
        try {
            d43.m4294(false);
        } catch (Throwable th7) {
            th7.printStackTrace();
        }
        try {
            AdBlock.Delegate.getInstance().initialize(context, false);
        } catch (Throwable th8) {
            th8.printStackTrace();
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        initApp(this, getApplicationContext());
    }
}
