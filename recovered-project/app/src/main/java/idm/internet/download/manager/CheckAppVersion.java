package idm.internet.download.manager;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.constant.StartPageClipboardImageProvider;
import acr.browser.lightning.constant.StartPageShortcutStore;
import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.view.BookmarkSort;
import android.app.ActivityManager;
import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import com.turbr00t.idm.R;
import i.an1;
import i.aq;
import i.b23;
import i.d43;
import i.e5;
import i.jk;
import i.k13;
import i.kj0;
import i.kq1;
import i.lx0;
import i.mg0;
import i.mz;
import i.nx0;
import i.om2;
import i.ox0;
import i.rk;
import i.rz0;
import i.t8;
import i.t80;
import i.v4;
import i.xm;
import i.zf;
import i.zp;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import java.util.zip.ZipFile;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class CheckAppVersion extends IntentService {

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final Pattern f17577 = Pattern.compile("(b_)?-?[0-9]+[.]png");

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static final Object f17578 = new Object();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f17579;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f17580;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f17581;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final an1 f17582;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final AtomicBoolean f17583;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Object f17584;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final AtomicReference f17585;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final ExecutorService f17586;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f17587;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f17588;

    public CheckAppVersion() {
        super("CheckAppVersion");
        this.f17582 = new an1();
        this.f17583 = new AtomicBoolean();
        this.f17585 = new AtomicReference();
        this.f17584 = new Object();
        this.f17586 = Executors.newSingleThreadExecutor();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static int m10483(Context context) {
        int i2;
        synchronized (f17578) {
            try {
                i2 = d43.m4566(context).m7598(Math.max(System.currentTimeMillis(), d43.m4566(context).m7599(0L, "ab_rebuild_wanted") + 1), "ab_rebuild_wanted");
            } catch (Throwable unused) {
                i2 = 0;
            }
        }
        Intent putExtra = new Intent(context, (Class<?>) CheckAppVersion.class).putExtra("extra_parse_ab_list", true);
        try {
            try {
                context.startService(putExtra);
                return 0;
            } catch (Throwable unused2) {
                context.startForegroundService(putExtra);
                return 0;
            }
        } catch (Throwable unused3) {
            return 2 >>> i2;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m10484(lx0 lx0Var, long j, kj0 kj0Var) {
        try {
            if (lx0Var.m7014() && lx0Var.m7023()) {
                lx0.m6991(lx0Var, System.currentTimeMillis() - j, kj0Var);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static boolean m10485(Context context) {
        String str;
        int m7600 = d43.m4566(context).m7600(0, "ab_rebuild_pid");
        if (m7600 <= 0) {
            return false;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == m7600 && (str = runningAppProcessInfo.processName) != null && str.endsWith(":CheckAppVersion")) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        BrowserApp.initApp(getApplication(), getApplicationContext());
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onDestroy() {
        this.f17582.m3522();
        this.f17583.set(true);
        xm xmVar = (xm) this.f17585.get();
        if (xmVar != null) {
            xmVar.cancel();
        }
        synchronized (this.f17584) {
            this.f17579 = this.f17588 ? 1 : 0;
            this.f17580 = 0;
            if (this.f17581 > 0) {
                this.f17581 = 0;
                this.f17587 = true;
                m10490(false);
            }
        }
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b A[Catch: all -> 0x032f, TRY_ENTER, TryCatch #11 {all -> 0x032f, blocks: (B:20:0x002c, B:23:0x0040, B:26:0x0047, B:28:0x004f, B:49:0x008b, B:51:0x00a0, B:53:0x00ab, B:55:0x00b7, B:56:0x00c7, B:58:0x00cc, B:60:0x00d4, B:139:0x0278, B:141:0x028d, B:142:0x0298, B:168:0x022b, B:178:0x032b, B:179:0x032e, B:175:0x003d, B:88:0x0152, B:90:0x015c, B:92:0x016a, B:22:0x0035), top: B:19:0x002c, inners: #7, #8, #19 }] */
    @Override // android.app.IntentService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onHandleIntent(Intent intent) {
        boolean z;
        int i2;
        boolean z2;
        synchronized (this.f17584) {
            this.f17588 = true;
        }
        boolean z3 = intent != null && intent.getBooleanExtra("extra_parse_ab_list", false);
        boolean z4 = z3 && m10487();
        try {
            z = m10486(getString(R.string.syncing_settings));
            try {
                d43.m4561(getApplicationContext(), true);
                AtomicBoolean atomicBoolean = d43.f4073;
                try {
                    d43.m4697();
                    d43.m4756();
                } finally {
                    try {
                        if (!z3) {
                        }
                    } finally {
                    }
                }
                if (!z3) {
                    if (!z4 || this.f17583.get()) {
                        z2 = z4;
                    } else {
                        m10494();
                        m10491();
                        z2 = this.f17582.f2793.get();
                    }
                    if (z3) {
                        m10488(z4 ? Boolean.valueOf(z2) : null);
                    }
                    synchronized (this.f17584) {
                        this.f17588 = false;
                        int i3 = this.f17579 - 1;
                        this.f17579 = i3;
                        if (i3 <= 0) {
                            if (z) {
                                stopForeground(true);
                            }
                            m10498();
                            Process.killProcess(Process.myPid());
                        }
                    }
                    return;
                }
                m10496(intent);
                String m7897 = d43.m4567(getApplicationContext()).m7897();
                if (!d43.m4749(m7897)) {
                    lx0 lx0Var = new lx0(m7897);
                    if (lx0Var.m7005()) {
                        if (d43.m4567(getApplicationContext()).f11004) {
                            lx0Var.m7027();
                        } else {
                            d43.m4417(lx0Var.f9191, d43.m4567(getApplicationContext()).f11093);
                        }
                    }
                }
                if (intent != null && intent.getBooleanExtra("create_folders", false)) {
                    m10497();
                    if (z3) {
                        m10488(z4 ? Boolean.valueOf(z4) : null);
                    }
                    synchronized (this.f17584) {
                        this.f17588 = false;
                        int i4 = this.f17579 - 1;
                        this.f17579 = i4;
                        if (i4 <= 0) {
                            if (z) {
                                stopForeground(true);
                            }
                            m10498();
                            Process.killProcess(Process.myPid());
                        }
                    }
                    return;
                }
                try {
                    if (d43.m4566(getApplicationContext()).m7600(0, "dtfurlupdate") < Calendar.getInstance().get(6)) {
                        d43.m4567(getApplicationContext()).m7969(d43.m4439(this, d43.m4567(this).f11348));
                        d43.m4566(getApplicationContext()).m7594(Calendar.getInstance().get(6), "dtfurlupdate");
                    }
                } catch (Throwable unused) {
                }
                try {
                    i2 = d43.m4566(this).m7600(0, "server_check_day");
                } catch (Throwable unused2) {
                    i2 = 0;
                }
                try {
                    if (i2 < Calendar.getInstance().get(6)) {
                        Map m4353 = d43.m4353(getApplicationContext());
                        if (!m4353.isEmpty()) {
                            rz0.m9054((String) m4353.get("b_i_list"), (String) m4353.get("b_e_list"), (String) m4353.get("b_d_list"), (String) m4353.get("b_r_list"));
                            zf m4562 = d43.m4562(getApplicationContext());
                            rz0.m9059(getApplicationContext(), m4562.f17300);
                            try {
                                sendBroadcast(new Intent("com.turbr00t.idm:action_refresh_settings").putExtra("items", m4562.f17300));
                            } catch (Throwable unused3) {
                            }
                        }
                        try {
                            File cacheDir = getCacheDir();
                            Context applicationContext = getApplicationContext();
                            ArrayList arrayList = new ArrayList(rz0.m8979(applicationContext).values());
                            BookmarkSort.sort(applicationContext, arrayList);
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                BookMarkItem bookMarkItem = (BookMarkItem) it.next();
                                try {
                                    if (!bookMarkItem.isJavaScript() && !bookMarkItem.isFolder()) {
                                        if (!new File(cacheDir, "b_" + bookMarkItem.getUrl().hashCode() + ".png").exists()) {
                                            rz0.m8943(this, bookMarkItem.getUrl(), d43.m4567(this).m7973(), null);
                                        }
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            arrayList.clear();
                            StartPageShortcutStore.cacheMissingFavicons(getApplicationContext(), this.f17583);
                        } catch (Throwable unused5) {
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                try {
                    new lx0(getFilesDir(), AdBlock.BLOCKED_DOMAINS_LIST_FILE_NAME).m7000();
                } catch (Throwable unused6) {
                }
                try {
                    lx0 lx0Var2 = new lx0(d43.m4567(getApplicationContext()).m7897(), ".tmppages");
                    if (lx0Var2.m7014() && lx0Var2.m7023()) {
                        lx0.m6990(lx0Var2);
                    }
                } catch (Throwable unused7) {
                }
                try {
                    lx0 lx0Var3 = new lx0(getCacheDir(), "archived_pages");
                    if (lx0Var3.m7014() && lx0Var3.m7023()) {
                        lx0.m6990(lx0Var3);
                    }
                } catch (Throwable unused8) {
                }
                StartPageClipboardImageProvider.cleanupCacheDirectory(getApplicationContext());
                StartPageShortcutStore.cleanupUnusedTileIcons(getApplicationContext());
                StartPageShortcutStore.cleanupDraftCacheDirectory(getApplicationContext());
                try {
                    k13.m6389(getApplicationContext()).m6417();
                } catch (SQLiteException unused9) {
                }
                lx0 lx0Var4 = new lx0(getCacheDir());
                m10484(new lx0("file_chooser_camera", lx0Var4), 21600000L, null);
                m10484(new lx0("download-diagnostics", lx0Var4), 21600000L, null);
                m10484(lx0Var4, 21600000L, new jk(15));
                m10484(lx0Var4, 86400000L, new jk(16));
                m10484(lx0Var4, 2592000000L, new jk(17));
                m10484(lx0Var4, 604800000L, new jk(18));
                m10484(new lx0("restore_backup", lx0Var4), 86400000L, null);
                m10497();
                m10492();
                m10500();
                if (z3) {
                    m10488(z4 ? Boolean.valueOf(z4) : null);
                }
                synchronized (this.f17584) {
                    this.f17588 = false;
                    int i5 = this.f17579 - 1;
                    this.f17579 = i5;
                    if (i5 <= 0) {
                        if (z) {
                            stopForeground(true);
                        }
                        m10498();
                        Process.killProcess(Process.myPid());
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    th.printStackTrace();
                    if (z3) {
                        m10488(z4 ? Boolean.valueOf(z4) : null);
                    }
                    synchronized (this.f17584) {
                        this.f17588 = false;
                        int i6 = this.f17579 - 1;
                        this.f17579 = i6;
                        if (i6 <= 0) {
                            if (z) {
                                stopForeground(true);
                            }
                            m10498();
                            Process.killProcess(Process.myPid());
                        }
                    }
                } catch (Throwable th3) {
                    if (z3) {
                        m10488(z4 ? Boolean.valueOf(z4) : null);
                    }
                    synchronized (this.f17584) {
                        this.f17588 = false;
                        int i7 = this.f17579 - 1;
                        this.f17579 = i7;
                        if (i7 <= 0) {
                            if (z) {
                                stopForeground(true);
                            }
                            m10498();
                            Process.killProcess(Process.myPid());
                        }
                        throw th3;
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        synchronized (this.f17584) {
            this.f17579++;
            if (intent != null && intent.getBooleanExtra("extra_parse_ab_list", false)) {
                this.f17580++;
                m10489();
            }
        }
        return super.onStartCommand(intent, i2, i3);
    }

    public final void onTimeout(int i2, int i3) {
        this.f17583.set(true);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final boolean m10486(CharSequence charSequence) {
        int i2 = Build.VERSION.SDK_INT;
        Context applicationContext = getApplicationContext();
        rz0.m9022(this);
        kq1 kq1Var = new kq1(applicationContext, "idm_plus_download_maintenance_notification");
        kq1Var.f8520 = kq1.m6569(charSequence);
        kq1Var.f8530.icon = t8.m9247(getApplicationContext());
        kq1Var.f8512 = -1;
        kq1Var.f8530.when = System.currentTimeMillis();
        kq1Var.m6570(getString(R.string.my_app_name));
        kq1Var.m6572();
        if (i2 >= 31) {
            kq1Var.f8531 = 1;
        }
        startForeground(2, kq1Var.m6578());
        return true;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean m10487() {
        boolean z;
        synchronized (this.f17584) {
            int i2 = this.f17580 - 1;
            this.f17580 = i2;
            z = i2 <= 0;
        }
        return z;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m10488(Boolean bool) {
        synchronized (this.f17584) {
            if (bool != null) {
                this.f17587 = bool.booleanValue();
            }
            int i2 = this.f17581;
            if (i2 > 0) {
                int i3 = i2 - 1;
                this.f17581 = i3;
                if (i3 == 0) {
                    m10490(false);
                }
            }
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m10489() {
        synchronized (this.f17584) {
            int i2 = this.f17581;
            this.f17581 = i2 + 1;
            if (i2 == 0) {
                this.f17587 = false;
                m10490(true);
            }
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m10490(boolean z) {
        this.f17586.execute(new zp(z ? Process.myPid() : 0, 0, getApplicationContext(), !z && this.f17587));
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m10491() {
        m10494();
        m10486(getString(R.string.parsing_source_files));
        long m7599 = d43.m4566(getApplicationContext()).m7599(0L, "ab_rebuild_wanted");
        ArrayList m7367 = mz.m7342(getApplicationContext()).m7367(new AtomicInteger(0));
        ArrayList arrayList = new ArrayList(m7367.size());
        Iterator it = m7367.iterator();
        while (it.hasNext()) {
            AdblockerListSource adblockerListSource = (AdblockerListSource) it.next();
            if (adblockerListSource.isEnabled()) {
                int sourceType = adblockerListSource.getSourceType();
                HashMap hashMap = v4.f14974;
                if (sourceType != 1 && d43.m4423(adblockerListSource.getLocalPath(true))) {
                    arrayList.add(adblockerListSource);
                }
            }
        }
        mg0 mg0Var = new mg0(null);
        Context applicationContext = getApplicationContext();
        an1 an1Var = this.f17582;
        mg0Var.m7260(applicationContext, arrayList, an1Var);
        if (!an1Var.f2793.get()) {
            m10495(m7599);
        }
        try {
            sendBroadcast(new Intent("intent.action.ACTION_REFRESH_ADBLOCK"));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m10492() {
        try {
            long m7599 = d43.m4566(getApplicationContext()).m7599(0L, "ab_rebuild_wanted");
            if (m7599 <= d43.m4566(getApplicationContext()).m7599(0L, "ab_rebuild_done") || m7599 <= d43.m4566(getApplicationContext()).m7599(0L, "ab_rebuild_retried")) {
                return;
            }
            boolean z = true;
            if (m10499(true)) {
                try {
                    if (d43.m4566(getApplicationContext()).m7598(m7599, "ab_rebuild_retried")) {
                        m10491();
                        z = this.f17582.f2793.get();
                    }
                    m10488(Boolean.valueOf(z));
                } catch (Throwable th) {
                    m10488(Boolean.TRUE);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean m10493(ArrayList arrayList, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4 = true;
        if (arrayList.size() == 0) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        boolean z5 = false;
        while (true) {
            ZipFile zipFile = null;
            long j = 0;
            if (!it.hasNext()) {
                break;
            }
            AdblockerListSource adblockerListSource = (AdblockerListSource) it.next();
            String localPath = adblockerListSource.getLocalPath(true);
            if (!TextUtils.isEmpty(localPath) && adblockerListSource.isEnabled()) {
                int sourceType = adblockerListSource.getSourceType();
                HashMap hashMap = v4.f14974;
                if (sourceType == 2 || adblockerListSource.getSourceType() == 3) {
                    if (!TextUtils.isEmpty(adblockerListSource.getSourceUrl())) {
                        boolean m4423 = d43.m4423(localPath);
                        if (z && m4423) {
                            lx0 lx0Var = new lx0(localPath);
                            AdblockerListSource lastStatusText = adblockerListSource.setLocalLastUpdated(lx0Var.m7020()).setLastStatusText(getString(R.string.file_not_changed));
                            try {
                                ZipFile zipFile2 = new ZipFile(lx0Var.f9191);
                                try {
                                    j = Math.max(0L, d43.m4247(zipFile2.entries().nextElement().getComment(), -1L));
                                    try {
                                        zipFile2.close();
                                    } catch (Throwable unused) {
                                    }
                                } catch (Throwable unused2) {
                                    zipFile = zipFile2;
                                    if (zipFile != null) {
                                        zipFile.close();
                                    }
                                    lastStatusText.setSourceSize(j).setLocalSize(lx0Var.m7021(false)).setLocalFileExists(true);
                                    mz.m7342(getApplicationContext()).m7354(adblockerListSource);
                                    z5 = true;
                                }
                            } catch (Throwable unused3) {
                            }
                            lastStatusText.setSourceSize(j).setLocalSize(lx0Var.m7021(false)).setLocalFileExists(true);
                            mz.m7342(getApplicationContext()).m7354(adblockerListSource);
                            z5 = true;
                        } else {
                            arrayList2.add(adblockerListSource);
                        }
                    }
                }
            }
        }
        int size = arrayList2.size();
        an1 an1Var = this.f17582;
        if (size > 0) {
            File filesDir = getFilesDir();
            File file = new File(filesDir, "abnfp.bin");
            File file2 = new File(filesDir, "abnhp.bin");
            File file3 = new File(filesDir, "abcfp.bin");
            if (!file.exists() || !file2.exists() || !file3.exists()) {
                z5 = true;
            }
            Iterator it2 = arrayList2.iterator();
            boolean z6 = z5;
            z2 = false;
            while (it2.hasNext()) {
                AdblockerListSource adblockerListSource2 = (AdblockerListSource) it2.next();
                adblockerListSource2.getName();
                m10486(TextUtils.concat(getString(R.string.downloading), " ", adblockerListSource2.getName()));
                int numberOfPartsForDownload = d43.m4460(getApplicationContext()).getNumberOfPartsForDownload();
                LinkedHashMap linkedHashMap = rz0.O;
                if (rz0.m8936(this, adblockerListSource2, false, numberOfPartsForDownload, an1Var, new AtomicBoolean(false))) {
                    z6 = true;
                    z2 = true;
                }
                if (!an1Var.f2793.get()) {
                    mz.m7342(getApplicationContext()).m7354(adblockerListSource2);
                }
            }
            z5 = z6;
        } else {
            z2 = z5;
        }
        if (z5) {
            long m7599 = d43.m4566(getApplicationContext()).m7599(0L, "ab_rebuild_wanted");
            ArrayList m7367 = mz.m7342(getApplicationContext()).m7367(new AtomicInteger(0));
            ArrayList arrayList3 = new ArrayList(m7367.size());
            Iterator it3 = m7367.iterator();
            while (true) {
                if (it3.hasNext()) {
                    AdblockerListSource adblockerListSource3 = (AdblockerListSource) it3.next();
                    if (adblockerListSource3.isEnabled()) {
                        int sourceType2 = adblockerListSource3.getSourceType();
                        HashMap hashMap2 = v4.f14974;
                        if (sourceType2 != 1 && d43.m4423(adblockerListSource3.getLocalPath(true))) {
                            arrayList3.add(adblockerListSource3);
                            if (z) {
                                try {
                                    FileInputStream m7012 = new lx0(adblockerListSource3.getLocalPath(true)).m7012();
                                    z3 = m7012 != null;
                                    d43.m4387(m7012);
                                } catch (Throwable unused4) {
                                    HashMap hashMap3 = d43.O;
                                    z3 = false;
                                }
                                if (!z3) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                } else if (m10499(false)) {
                    try {
                        m10486(getString(R.string.parsing_source_files));
                        new mg0(null).m7260(getApplicationContext(), arrayList3, an1Var);
                        boolean z7 = an1Var.f2793.get();
                        if (!z7) {
                            try {
                                m10495(m7599);
                            } catch (Throwable th) {
                                th = th;
                                z4 = z7;
                                m10488(Boolean.valueOf(z4));
                                throw th;
                            }
                        }
                        m10488(Boolean.valueOf(z7));
                        try {
                            sendBroadcast(new Intent("intent.action.ACTION_REFRESH_ADBLOCK"));
                        } catch (Throwable unused5) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
        if (!z || z2) {
            return true;
        }
        return false;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m10494() {
        RandomAccessFile randomAccessFile;
        File filesDir = getFilesDir();
        ReentrantLock reentrantLock = mg0.f9607;
        if (filesDir == null || !reentrantLock.tryLock()) {
            return;
        }
        FileLock fileLock = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(new File(filesDir, "ab_filter_compile.lock"), "rw");
                try {
                    try {
                        fileLock = randomAccessFile.getChannel().tryLock();
                        if (fileLock != null) {
                            mg0.m7235(filesDir);
                        }
                    } catch (OverlappingFileLockException unused) {
                    }
                } catch (IOException e) {
                    e = e;
                    e.printStackTrace();
                    mg0.m7228(fileLock, randomAccessFile);
                    reentrantLock.unlock();
                }
            } catch (Throwable th) {
                th = th;
                mg0.m7228(fileLock, randomAccessFile);
                reentrantLock.unlock();
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            randomAccessFile = null;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
            mg0.m7228(fileLock, randomAccessFile);
            reentrantLock.unlock();
            throw th;
        }
        mg0.m7228(fileLock, randomAccessFile);
        reentrantLock.unlock();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m10495(long j) {
        if (j > d43.m4566(getApplicationContext()).m7599(0L, "ab_rebuild_done")) {
            d43.m4566(getApplicationContext()).m7598(j, "ab_rebuild_done");
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m10496(Intent intent) {
        ArrayList m7723;
        if (intent == null || !intent.hasExtra("removing_uuids")) {
            return;
        }
        try {
            if (rz0.m9012(getApplicationContext())) {
                return;
            }
            mz m9257 = t80.m9252().m9257();
            synchronized (m9257) {
                m7723 = ((om2) m9257.f9939).m7723();
            }
            if (m7723.isEmpty()) {
                return;
            }
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("removing_uuids");
            ArrayList arrayList = new ArrayList();
            Iterator it = m7723.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (stringArrayListExtra != null) {
                    for (String str2 : stringArrayListExtra) {
                        if (str2 == null || !str2.equalsIgnoreCase(str)) {
                        }
                    }
                }
                DownloadInfo m7385 = m9257.m7385(str);
                if (m7385 != null && !m7385.isTorrent() && m7385.getOriginalState() == 113) {
                    d43.m4405(getApplicationContext(), m7385, false);
                    arrayList.add(str);
                }
            }
            synchronized (m9257) {
                ((om2) m9257.f9939).m7713(arrayList);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0117 A[Catch: all -> 0x01cc, TRY_LEAVE, TryCatch #2 {all -> 0x01cc, blocks: (B:3:0x0002, B:21:0x00b5, B:24:0x0117, B:27:0x0123, B:29:0x012d, B:31:0x013f, B:32:0x0194, B:37:0x0158, B:39:0x0164, B:41:0x016a, B:43:0x017c, B:45:0x019c, B:47:0x01b3, B:49:0x01ba, B:51:0x01c0, B:70:0x00fe, B:86:0x00b2), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10497() {
        mz mzVar;
        CheckAppVersion checkAppVersion;
        long j;
        mz m7342;
        AtomicInteger atomicInteger;
        nx0 m4566;
        CheckAppVersion checkAppVersion2;
        String replace;
        try {
            m10494();
            try {
                replace = d43.m4567(this).m7846("dummy").replace("{{internal}}", d43.m4642(d43.f4112, true)).replace("{{external}}", d43.m4642(d43.f4112, false));
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(replace)) {
                return;
            }
            if (!new lx0(new lx0(replace).f9191.getParentFile()).m7027()) {
                return;
            }
            try {
                int m7600 = d43.m4566(this).m7600(0, "srv_1dmfv");
                if (m7600 > d43.m4566(this).m7600(0, "local_1dmfv")) {
                    mzVar = mz.m7342(getApplicationContext());
                    AdblockerListSource m7363 = mzVar.m7363(d43.f4098);
                    try {
                        if (m7363 != null) {
                            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                            CheckAppVersion checkAppVersion3 = this;
                            if (rz0.m8936(checkAppVersion3, m7363, false, d43.m4460(getApplicationContext()).getNumberOfPartsForDownload(), this.f17582, atomicBoolean)) {
                                d43.m4566(checkAppVersion3).m7594(m7600, "local_1dmfv");
                                mz.m7342(checkAppVersion3.getApplicationContext()).m7354(m7363);
                                checkAppVersion = checkAppVersion3;
                            } else {
                                checkAppVersion = checkAppVersion3;
                                if (atomicBoolean.get()) {
                                    m4566 = d43.m4566(checkAppVersion3);
                                    checkAppVersion2 = checkAppVersion3;
                                }
                            }
                        } else {
                            CheckAppVersion checkAppVersion4 = this;
                            m4566 = d43.m4566(checkAppVersion4);
                            checkAppVersion2 = checkAppVersion4;
                        }
                        m4566.m7594(m7600, "local_1dmfv");
                        checkAppVersion = checkAppVersion2;
                    } catch (Throwable th) {
                        th = th;
                        th.printStackTrace();
                        checkAppVersion = mzVar;
                        j = d43.m4567(checkAppVersion).f11016;
                        if (j <= 0) {
                        }
                        d43.m4567(checkAppVersion).m7953(System.currentTimeMillis());
                    }
                } else {
                    checkAppVersion = this;
                }
            } catch (Throwable th2) {
                th = th2;
                mzVar = this;
            }
            j = d43.m4567(checkAppVersion).f11016;
            if (j <= 0) {
                boolean isEnableAutoUpdate = d43.m4460(checkAppVersion).isEnableAutoUpdate();
                TimeUnit timeUnit = TimeUnit.DAYS;
                if (isEnableAutoUpdate) {
                    int filterAutoUpdateIntervalInDays = d43.m4460(checkAppVersion).getFilterAutoUpdateIntervalInDays();
                    if (filterAutoUpdateIntervalInDays <= 0 || d43.m4645() - d43.m4500(j) < timeUnit.toMillis(filterAutoUpdateIntervalInDays)) {
                        return;
                    }
                    d43.m4567(checkAppVersion).m7953(System.currentTimeMillis());
                    m7342 = mz.m7342(checkAppVersion.getApplicationContext());
                    atomicInteger = new AtomicInteger(0);
                } else {
                    int m76002 = d43.m4566(checkAppVersion).m7600(0, "abfauis");
                    if (m76002 <= 0 || !d43.m4288(checkAppVersion)) {
                        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                        ArrayList m7409 = mz.m7342(checkAppVersion.getApplicationContext()).m7409(atomicBoolean2);
                        if (atomicBoolean2.get() || m7409.size() < 4 || !checkAppVersion.m10493(m7409, false)) {
                            return;
                        }
                    } else {
                        if (d43.m4645() - d43.m4500(j) < timeUnit.toMillis(m76002)) {
                            return;
                        }
                        d43.m4567(checkAppVersion).m7953(System.currentTimeMillis());
                        m7342 = mz.m7342(checkAppVersion.getApplicationContext());
                        atomicInteger = new AtomicInteger(0);
                    }
                }
                checkAppVersion.m10493(m7342.m7367(atomicInteger), false);
                return;
            }
            try {
                d43.m4409(new File(checkAppVersion.getFilesDir(), AdBlock.BLOCKED_DOMAINS_LIST_FILE_NAME));
            } catch (Throwable unused2) {
            }
            try {
                d43.m4409(new File(checkAppVersion.getFilesDir(), "hosts-online.txt"));
            } catch (Throwable unused3) {
            }
            try {
                File[] listFiles = checkAppVersion.getFilesDir().listFiles(new aq(0, Pattern.compile("^hosts-\\d+\\.txt$")));
                if (listFiles != null) {
                    for (File file : listFiles) {
                        d43.m4409(file);
                    }
                }
            } catch (Throwable unused4) {
            }
            if (!checkAppVersion.m10493(mz.m7342(checkAppVersion.getApplicationContext()).m7367(new AtomicInteger(0)), true)) {
                return;
            }
            d43.m4567(checkAppVersion).m7953(System.currentTimeMillis());
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10498() {
        try {
            this.f17586.submit(new e5(3)).get(5L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m10499(boolean z) {
        boolean z2;
        synchronized (this.f17584) {
            if (this.f17583.get() || this.f17582.f2793.get() || (z && this.f17580 > 0)) {
                z2 = false;
            } else {
                m10489();
                z2 = true;
            }
        }
        return z2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m10500() {
        try {
            ox0 m4567 = d43.m4567(getApplicationContext());
            if (m4567.f11177 && m4567.f11178 < d43.m4645() && d43.m4660(getApplicationContext())) {
                m10486(getString(R.string.userscript_update_checking));
                Context applicationContext = getApplicationContext();
                AtomicBoolean atomicBoolean = this.f17583;
                Objects.requireNonNull(atomicBoolean);
                boolean m3622 = b23.m3622(applicationContext, new rk(atomicBoolean), this.f17585);
                k13 m6389 = k13.m6389(getApplicationContext());
                synchronized (m6389.O) {
                    while (m6389.f8126) {
                        try {
                            m6389.O.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
                if (m3622) {
                    long currentTimeMillis = System.currentTimeMillis();
                    m4567.f11178 = currentTimeMillis;
                    d43.m4566(d43.f4112).m7598(currentTimeMillis, "us_update_last_run");
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
