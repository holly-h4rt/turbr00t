package idm.internet.download.manager;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.app.IDMContextWrapper;
import acr.browser.lightning.view.LightningView;
import android.app.DownloadManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteStatement;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcelable;
import android.os.PowerManager;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.text.Html;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.TorrentFile;
import com.aspsine.multithreaddownload.Tracker;
import com.aspsine.multithreaddownload.core.DataUsageInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.Resume;
import com.aspsine.multithreaddownload.util.Scheduler;
import com.aspsine.multithreaddownload.util.WebsiteLimit;
import com.frostwire.jlibtorrent.FileStorage;
import com.frostwire.jlibtorrent.Priority;
import com.frostwire.jlibtorrent.TorrentHandle;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.frostwire.jlibtorrent.swig.ip_filter;
import com.google.firebase.messaging.Constants;
import com.turbr00t.idm.R;
import i.a01;
import i.a90;
import i.at1;
import i.b90;
import i.ba0;
import i.bi1;
import i.c90;
import i.ca0;
import i.ct1;
import i.cz;
import i.d43;
import i.da0;
import i.dr2;
import i.e5;
import i.e90;
import i.ea0;
import i.eq1;
import i.f30;
import i.f62;
import i.fa0;
import i.fb;
import i.fq;
import i.ga0;
import i.gr2;
import i.h31;
import i.ha0;
import i.i9;
import i.i90;
import i.iq1;
import i.ir2;
import i.j8;
import i.jk;
import i.jr2;
import i.kb;
import i.kq1;
import i.kr2;
import i.l50;
import i.l90;
import i.la0;
import i.lx0;
import i.m90;
import i.ma0;
import i.mc0;
import i.mq1;
import i.mz;
import i.n90;
import i.na0;
import i.o80;
import i.o90;
import i.om2;
import i.ox0;
import i.p7;
import i.p90;
import i.pa0;
import i.pu;
import i.q80;
import i.q90;
import i.qa0;
import i.qc0;
import i.r90;
import i.rd0;
import i.rq1;
import i.rz0;
import i.s4;
import i.sa0;
import i.t8;
import i.t80;
import i.t90;
import i.ta0;
import i.u90;
import i.v80;
import i.v90;
import i.va3;
import i.w80;
import i.x90;
import i.xm;
import i.ym;
import i.yq2;
import i.yy;
import i.z4;
import i.z41;
import i.z80;
import i.z90;
import i.zi0;
import i.zw1;
import idm.internet.download.manager.DownloadService;
import java.io.File;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Timer;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.BiFunction;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DownloadService extends Service implements h31 {

    /* renamed from: ۦۚۖ, reason: contains not printable characters */
    public static kr2 f17625;

    /* renamed from: ۦۚۗ, reason: contains not printable characters */
    public static volatile boolean f17626;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Timer f17639;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final AtomicBoolean f17645;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final AtomicBoolean f17646;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final AtomicBoolean f17647;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public ct1 f17648;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public kr2 f17650;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final ThreadPoolExecutor f17652;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final HashMap f17653;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public PowerManager.WakeLock f17657;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public WifiManager.WifiLock f17660;

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public volatile DownloadInfo f17663;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public ArrayList f17664;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public final AtomicBoolean f17665;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public final AtomicBoolean f17666;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final ExecutorService f17667;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final Handler f17668;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public Integer f17669;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public volatile DataUsageInfo f17670;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public volatile DataUsageInfo f17671;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public volatile DataUsageInfo f17672;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final AtomicLong f17673;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public Timer f17674;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final AtomicLong f17675;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final AtomicBoolean f17676;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public Float f17677;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final AtomicReference f17678;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final HashSet f17679;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public volatile x90 f17680;

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public final AtomicLong f17681;

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public final ConcurrentHashMap f17682;

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public final ConcurrentHashMap f17683;

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public volatile long f17684;

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public final ThreadLocal f17685;

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final ConcurrentHashMap f17686;

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public volatile boolean f17687;

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public volatile ma0 f17688;

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public final AtomicLong f17689;

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public volatile boolean f17690;

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public int f17691;

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public final Object f17692;

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public final AtomicLong f17693;

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public final t80 f17694;

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public volatile mz f17695;

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public volatile p7 f17696;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public final Object f17697;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final AtomicInteger f17698;

    /* renamed from: ۦۚۜ, reason: contains not printable characters */
    public final e90 f17699;

    /* renamed from: ۦۚ۟, reason: contains not printable characters */
    public final j8 f17700;

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public volatile boolean f17701;

    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public boolean f17702;

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public final HashMap f17703;

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public volatile int f17704;

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public final AtomicReference f17705;

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public long f17706;

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public final ConcurrentHashMap f17707;

    /* renamed from: ۦۚۢ, reason: contains not printable characters */
    public static final Object f17633 = new Object();

    /* renamed from: ۦۚ۠, reason: contains not printable characters */
    public static final AtomicLong f17631 = new AtomicLong();

    /* renamed from: ۦۚۡ, reason: contains not printable characters */
    public static final Uri f17632 = Uri.parse("content://downloads/my_downloads");

    /* renamed from: ۦۚۚ, reason: contains not printable characters */
    public static final Set f17629 = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: ۦۚۛ, reason: contains not printable characters */
    public static final ConcurrentHashMap f17630 = new ConcurrentHashMap();

    /* renamed from: ۦۚۘ, reason: contains not printable characters */
    public static final Handler f17627 = new Handler(Looper.getMainLooper());

    /* renamed from: ۦۚۙ, reason: contains not printable characters */
    public static final Object f17628 = new Object();

    /* renamed from: ۦۛۧ, reason: contains not printable characters */
    public static final AtomicBoolean f17636 = new AtomicBoolean(false);

    /* renamed from: ۦۛۨ, reason: contains not printable characters */
    public static final e5 f17637 = new e5(5);

    /* renamed from: ۦۛۥ, reason: contains not printable characters */
    public static final AtomicLong f17634 = new AtomicLong();

    /* renamed from: ۦۛۦ, reason: contains not printable characters */
    public static final AtomicLong f17635 = new AtomicLong();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ConcurrentHashMap f17641 = new ConcurrentHashMap();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ConcurrentHashMap f17642 = new ConcurrentHashMap();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ConcurrentHashMap f17644 = new ConcurrentHashMap();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final yy f17643 = new yy(28);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ConcurrentHashMap f17638 = new ConcurrentHashMap();

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final AtomicBoolean f17640 = new AtomicBoolean(false);

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final AtomicBoolean f17661 = new AtomicBoolean(false);

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final AtomicBoolean f17662 = new AtomicBoolean(false);

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final AtomicBoolean f17656 = new AtomicBoolean(false);

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final AtomicBoolean f17654 = new AtomicBoolean(false);

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final AtomicLong f17655 = new AtomicLong(0);

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final AtomicLong f17659 = new AtomicLong(0);
    public final AtomicInteger O = new AtomicInteger(0);

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final AtomicInteger f17658 = new AtomicInteger(0);

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final AtomicLong f17651 = new AtomicLong(0);

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final ExecutorService f17649 = Executors.newCachedThreadPool();

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class SystemDownloadCompleteReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent == null || !"android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
                return;
            }
            long longExtra = intent.getLongExtra("extra_download_id", -1L);
            if (longExtra >= 0) {
                Intent intent2 = new Intent(context, (Class<?>) DownloadService.class);
                intent2.setAction("com.turbr00t.idm:action_system_download_complete");
                intent2.putExtra("system_download_id", longExtra);
                rz0.m9082(context, intent2);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v45, types: [i.e90] */
    public DownloadService() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f17652 = threadPoolExecutor;
        this.f17653 = new HashMap();
        this.f17646 = new AtomicBoolean(false);
        this.f17647 = new AtomicBoolean(false);
        this.f17645 = new AtomicBoolean(false);
        this.f17679 = new HashSet();
        this.f17675 = new AtomicLong(0L);
        this.f17673 = new AtomicLong();
        this.f17678 = new AtomicReference();
        this.f17676 = new AtomicBoolean(false);
        this.f17667 = Executors.newCachedThreadPool();
        this.f17668 = new Handler(Looper.getMainLooper());
        this.f17665 = new AtomicBoolean(false);
        this.f17666 = new AtomicBoolean(false);
        this.f17697 = new Object();
        this.f17698 = new AtomicInteger();
        this.f17693 = new AtomicLong();
        this.f17694 = new t80(15);
        this.f17692 = new Object();
        this.f17686 = new ConcurrentHashMap();
        this.f17689 = new AtomicLong();
        this.f17681 = new AtomicLong();
        this.f17685 = new ThreadLocal();
        this.f17682 = new ConcurrentHashMap();
        this.f17683 = new ConcurrentHashMap();
        this.f17707 = new ConcurrentHashMap();
        this.f17703 = new HashMap();
        this.f17705 = new AtomicReference();
        this.f17700 = new j8(this, 2);
        this.f17699 = new ClipboardManager.OnPrimaryClipChangedListener() { // from class: i.e90
            /* JADX WARN: Code restructure failed: missing block: B:108:0x01c8, code lost:
            
                if (i.d43.m4567(r3.getApplicationContext()).f11011 != false) goto L97;
             */
            /* JADX WARN: Code restructure failed: missing block: B:86:0x017c, code lost:
            
                if (i.d43.m4567(r3.getApplicationContext()).f11011 != false) goto L79;
             */
            @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onPrimaryClipChanged() {
                w90 w90Var;
                va3 va3Var;
                va3 va3Var2;
                kr2 kr2Var = DownloadService.f17625;
                long currentTimeMillis = System.currentTimeMillis();
                DownloadService downloadService = DownloadService.this;
                AtomicLong atomicLong = downloadService.f17651;
                if (currentTimeMillis - atomicLong.get() > 1000) {
                    atomicLong.set(System.currentTimeMillis());
                    try {
                        ClipboardManager clipboardManager = (ClipboardManager) downloadService.getSystemService("clipboard");
                        if (clipboardManager.hasPrimaryClip()) {
                            ClipData primaryClip = clipboardManager.getPrimaryClip();
                            if (primaryClip.getDescription().hasMimeType("text/*")) {
                                CharSequence label = primaryClip.getDescription().getLabel();
                                if (TextUtils.equals(label, "CPFROM1DM")) {
                                    return;
                                }
                                if (label == null || !label.toString().startsWith("CPFROM1DM:")) {
                                    String charSequence = primaryClip.getItemAt(0).getText().toString();
                                    if (d43.m4749(charSequence)) {
                                        return;
                                    }
                                    try {
                                        String trim = charSequence.replace("\r", "").trim();
                                        int indexOf = trim.indexOf("\n");
                                        if (indexOf > 0) {
                                            trim = trim.substring(0, indexOf).trim();
                                        }
                                        String str = trim;
                                        if (d43.m4749(str) || d43.m4635(str)) {
                                            return;
                                        }
                                        boolean m4754 = d43.m4754(str);
                                        if (d43.m4574(str) == va3.MEGA_FOLDER || m4754) {
                                            if (d43.m4567(downloadService.getApplicationContext()).f11011) {
                                                downloadService.O.incrementAndGet();
                                                new s90(downloadService, m4754, str, d43.m4567(downloadService.getApplicationContext()).f11013, false).execute();
                                                return;
                                            }
                                        } else if (d43.m4698(str)) {
                                            if (d43.m4567(downloadService.getApplicationContext()).f11011) {
                                                va3Var2 = va3.TUMBLR;
                                                downloadService.m10666(str, va3Var2, false, false);
                                                return;
                                            }
                                        } else if (d43.m4675(str)) {
                                            if (d43.m4567(downloadService.getApplicationContext()).f11011) {
                                                va3Var2 = va3.REDDIT;
                                                downloadService.m10666(str, va3Var2, false, false);
                                                return;
                                            }
                                        } else if (d43.m4205(str)) {
                                            if (d43.m4567(downloadService.getApplicationContext()).f11011) {
                                                va3Var2 = va3.TWITTER;
                                                downloadService.m10666(str, va3Var2, false, false);
                                                return;
                                            }
                                        } else if (d43.m4684(str)) {
                                            if (d43.m4567(downloadService.getApplicationContext()).f11011) {
                                                va3Var = va3.PINTEREST;
                                                downloadService.m10665(str, va3Var, false, false);
                                                return;
                                            }
                                        } else if (d43.m4753(str)) {
                                            if (d43.m4567(downloadService.getApplicationContext()).f11011) {
                                                va3Var = va3.GOOGLE_APP_IMAGE;
                                                downloadService.m10665(str, va3Var, false, false);
                                                return;
                                            }
                                        } else if (d43.m4279(str)) {
                                            if (d43.m4567(downloadService.getApplicationContext()).f11011) {
                                                va3Var = va3.TIKTOK;
                                                downloadService.m10665(str, va3Var, false, false);
                                                return;
                                            }
                                        } else if (d43.f4106.get()) {
                                            lx0 lx0Var = new lx0(str);
                                            if (!lx0Var.m7014() || !lx0Var.m7024()) {
                                                Uri parse = Uri.parse(str);
                                                if (parse == null || parse.getScheme() == null || !parse.getScheme().equalsIgnoreCase("magnet")) {
                                                    if (!d43.m4278(str)) {
                                                        return;
                                                    }
                                                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                                                    if (!downloadService.m10679(str, atomicBoolean)) {
                                                        if (atomicBoolean.get()) {
                                                            return;
                                                        }
                                                        w90Var = new w90(downloadService, str);
                                                        w90Var.execute();
                                                        return;
                                                    }
                                                    if (d43.m4567(downloadService.getApplicationContext()).f11011) {
                                                        downloadService.m10675(str, false);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                if (!str.toLowerCase(Locale.ROOT).endsWith(".torrent")) {
                                                    return;
                                                }
                                                if (d43.m4567(downloadService.getApplicationContext()).f11011) {
                                                    downloadService.m10675(str, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            if (!d43.m4278(str)) {
                                                return;
                                            }
                                            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                                            if (!downloadService.m10679(str, atomicBoolean2)) {
                                                if (atomicBoolean2.get()) {
                                                    return;
                                                }
                                                w90Var = new w90(downloadService, str);
                                                w90Var.execute();
                                                return;
                                            }
                                        }
                                        downloadService.m10671(rz0.m8974(downloadService.getApplicationContext()).addFlags(268435456).setData(Uri.parse(str)));
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        };
    }

    public static void O(DownloadService downloadService, kr2 kr2Var, List list) {
        if (list == null) {
            kr2Var.m6609(null);
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            DownloadInfo downloadInfo = (DownloadInfo) downloadService.f17643.m10248(str);
            if (downloadInfo == null || downloadInfo.isTorrent()) {
                if (!(downloadService.f17641.get(str) instanceof z90)) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        kr2Var.m6609(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005c, code lost:
    
        r7.m10695(r1, r8, true, null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0068, code lost:
    
        return;
     */
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m10507(DownloadService downloadService, long j) {
        DownloadInfo downloadInfo;
        Iterator it = downloadService.f17641.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                t80 m9252 = t80.m9252();
                Iterator it2 = ((om2) ((mz) m9252.f13863).f9939).m7705(downloadService.getApplicationContext(), null).iterator();
                while (it2.hasNext()) {
                    downloadInfo = (DownloadInfo) it2.next();
                    if (!downloadInfo.isSystemDownload() || downloadInfo.getSystemDownloadId() != j) {
                        j = j;
                    }
                }
                return;
            }
            downloadInfo = ((ym) it.next()).mo5748();
            if (downloadInfo.isSystemDownload() && downloadInfo.getSystemDownloadId() == j) {
                break;
            }
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static long m10508(DownloadService downloadService, String str) {
        ym ymVar = (ym) downloadService.f17641.get(str);
        if (ymVar == null) {
            return 0L;
        }
        long m10578 = m10578(ymVar);
        return m10578 != 0 ? m10578 : downloadService.m10682(str);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static void m10509(DownloadService downloadService, DownloadInfo downloadInfo, boolean z, boolean z2, boolean z3) {
        kr2 kr2Var = downloadService.f17650;
        if (!downloadInfo.isTorrent() || !d43.f4106.get()) {
            kr2Var = null;
        } else if (kr2Var == null) {
            kr2Var = kr2.m6591();
        }
        kr2 kr2Var2 = kr2Var;
        String hash = downloadInfo.getHash();
        if (kr2Var2 != null && !kr2Var2.m6605(hash, z)) {
            return;
        }
        try {
            downloadService.m10591(downloadInfo, z, z2, z3, kr2Var2);
            if (kr2Var2 != null) {
                kr2Var2.m6603(hash);
            }
        } finally {
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m10515(DownloadService downloadService, DownloadInfo downloadInfo, long j, String str, String str2, String str3) {
        ConcurrentHashMap concurrentHashMap = downloadService.f17641;
        ym ymVar = (ym) concurrentHashMap.get(downloadInfo.getUUID());
        if (ymVar != null && ymVar.mo5748() != downloadInfo) {
            downloadService.m10614("stale_terminal_ignored", "id=" + downloadInfo.getId());
            return;
        }
        downloadService.m10649(j, downloadInfo.getUUID(), "terminal");
        downloadService.m10614("transfer_terminal", "id=" + downloadInfo.getId() + " state=" + downloadInfo.getState() + " finished=" + downloadInfo.getFinished());
        m10545(downloadInfo, str, str2, str3);
        if (ymVar != null) {
            concurrentHashMap.remove(downloadInfo.getUUID(), ymVar);
        }
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static boolean m10526(DownloadService downloadService, Intent intent, boolean z) {
        return intent.hasExtra("com.turbr00t.idm:extra_toggle_start") ? true ^ intent.getBooleanExtra("com.turbr00t.idm:extra_toggle_start", true) : !z && (downloadService.f17641.size() > 0 || downloadService.f17643.m10272() > 0);
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static boolean m10528(DownloadService downloadService, DownloadInfo downloadInfo, Intent intent) {
        int length;
        kr2 kr2Var = downloadService.f17650;
        if (intent.hasExtra("torrent_sequential") && downloadInfo.isInProgressTorrent()) {
            if (kr2Var == null) {
                return false;
            }
            Torrent torrent = downloadInfo.getTorrent();
            Priority[] m4594 = d43.m4594(intent.getStringExtra("torrent_file_priorities"));
            if (m4594 == null || torrent.getFiles() == null || (length = m4594.length) != torrent.getFiles().length) {
                return false;
            }
            TorrentHandle m10293 = z41.m10293(kr2Var, torrent.getHash());
            TorrentInfo torrentInfo = (m10293 == null || !m10293.isValid()) ? null : m10293.torrentFile();
            if (torrentInfo == null) {
                if (d43.m4749(torrent.getTorrentFile())) {
                    return false;
                }
                try {
                    torrentInfo = new TorrentInfo(new File(torrent.getTorrentFile()));
                } catch (IllegalArgumentException unused) {
                    return false;
                }
            }
            if (!torrentInfo.isValid()) {
                return false;
            }
            FileStorage files = torrentInfo.files();
            int numFiles = torrentInfo.numFiles();
            Objects.requireNonNull(files);
            if (length != numFiles) {
                return false;
            }
            for (int i2 = 0; i2 < length; i2++) {
                Priority priority = m4594[i2];
                if (files.padFileAt(i2)) {
                    priority = Priority.IGNORE;
                }
                if (priority == Priority.IGNORE) {
                }
            }
            return false;
        }
        synchronized (t80.m9252().m9257()) {
            if (!intent.hasExtra("torrent_sequential")) {
                if (!intent.hasExtra("torrent_trackers")) {
                    if (intent.hasExtra("torrent_down_limit")) {
                        downloadInfo.setDownLimit(intent.getIntExtra("torrent_down_limit", 0));
                        downloadInfo.setUpLimit(intent.getIntExtra("torrent_up_limit", 0));
                    }
                    return false;
                }
                downloadInfo.getTorrent().setNewTrackers(intent.getStringArrayExtra("torrent_trackers"));
                t80.m9252().m9257().m7425(downloadInfo);
                return true;
            }
            if (downloadInfo.getTorrent().applyFilePriorities(intent.getStringExtra("torrent_file_priorities"), !downloadInfo.isInProgressTorrent())) {
                downloadInfo.getTorrent().setSequential(intent.getBooleanExtra("torrent_sequential", false));
                long j = 0;
                long j2 = 0;
                for (TorrentFile torrentFile : downloadInfo.getTorrent().getFiles()) {
                    if (torrentFile.getPriority() != Priority.IGNORE) {
                        j += torrentFile.getSize();
                        j2 += torrentFile.getDownloaded();
                    }
                }
                downloadInfo.setLength(j).setFinished(j2);
                if (j > 0 && !downloadInfo.isInProgressTorrent()) {
                    downloadInfo.setState(106);
                }
                t80.m9252().m9257().m7425(downloadInfo);
                return true;
            }
            return false;
        }
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static void m10530(DownloadService downloadService, Intent intent, DownloadInfo downloadInfo, boolean z) {
        Intent intent2 = new Intent("com.turbr00t.idm:action_torrent_apply_rejected").setPackage(downloadService.getPackageName());
        intent2.putExtra("extra_download_info_uuid", downloadInfo.getUUID());
        intent2.putExtra("torrent_edit", intent.getLongExtra("torrent_edit", 0L));
        intent2.putExtra("accepted", z);
        intent2.putExtra("files_apply", intent.hasExtra("torrent_sequential"));
        intent2.putExtra("torrent_file_priorities", downloadInfo.getTorrent().getFilePrioritiesText());
        intent2.putExtra("torrent_sequential", downloadInfo.getTorrent().isSequential());
        downloadService.sendBroadcast(intent2);
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static void m10531(DownloadService downloadService, Scheduler scheduler) {
        DownloadService downloadService2;
        Timer timer;
        DownloadService downloadService3;
        v90 m10594 = downloadService.m10594();
        if (scheduler.isValid()) {
            Calendar calendar = Calendar.getInstance();
            int i2 = calendar.get(12) + (calendar.get(11) * 60);
            int stop = scheduler.getStop() < 0 ? 1440 - i2 : scheduler.getStop() >= i2 ? scheduler.getStop() - i2 : (1440 - i2) + scheduler.getStop();
            if (stop >= 1 && stop < 1440) {
                downloadService.f17661.set(false);
                downloadService.f17640.set(true);
                downloadService.f17673.incrementAndGet();
                downloadService.f17678.set(null);
                downloadService.f17675.set(System.currentTimeMillis() + (60000 * stop));
                if (scheduler.isWifiOn()) {
                    WifiManager wifiManager = (WifiManager) downloadService.getSystemService("wifi");
                    if (!wifiManager.isWifiEnabled()) {
                        rz0.m9071(wifiManager, true);
                        try {
                            synchronized (downloadService) {
                                downloadService.wait(3333L);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                rz0.m9058(downloadService.getApplicationContext());
                Timer timer2 = downloadService.f17674;
                if (timer2 == null) {
                    timer = new Timer();
                } else {
                    timer2.cancel();
                    timer = new Timer();
                }
                downloadService.f17674 = timer;
                if (d43.m4660(downloadService.getApplicationContext())) {
                    downloadService.m10672(rz0.m8997(downloadService.getApplicationContext(), -1), null, true);
                    if (downloadService.f17641.size() == 0 && downloadService.f17643.m10272() == 0) {
                        downloadService.m10693();
                        return;
                    }
                    return;
                }
                if (zw1.m10435(downloadService, false)) {
                    downloadService3 = downloadService;
                } else {
                    downloadService.f17647.set(true);
                    downloadService3 = downloadService;
                    rz0.m8931(downloadService3, downloadService.getString(R.string.started), downloadService.getString(R.string.started), "", true, true, 0, false);
                }
                downloadService3.f17674.schedule(new p90(downloadService3, new AtomicInteger((stop * 12) - 1), m10594), 0L, 5000L);
                return;
            }
            downloadService2 = downloadService;
            if (downloadService2.f17641.size() != 0 || downloadService2.f17643.m10272() != 0) {
                return;
            }
        } else {
            downloadService2 = downloadService;
            if (downloadService2.f17641.size() != 0 || downloadService2.f17643.m10272() != 0) {
                return;
            }
        }
        downloadService2.m10693();
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static void m10532(DownloadService downloadService) {
        downloadService.m10652(false, true);
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static void m10533(DownloadService downloadService, int i2) {
        downloadService.m10654(false, false);
        t80 m9252 = t80.m9252();
        downloadService.m10670(i2, ((om2) ((mz) m9252.f13863).f9939).m7729(downloadService.getApplicationContext()), false);
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static void m10536(DownloadService downloadService) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (downloadService.f17688 == null || elapsedRealtime - downloadService.f17706 < 60000) {
            return;
        }
        Object obj = ma0.f9498;
        ox0 ox0Var = d43.f4089;
        if (ox0Var == null || !ox0Var.f11181) {
            return;
        }
        downloadService.f17706 = elapsedRealtime;
        try {
            Iterator it = downloadService.f17641.values().iterator();
            long j = 0;
            while (it.hasNext()) {
                j += ((ym) it.next()).mo5748().getFinished();
            }
            PowerManager powerManager = (PowerManager) downloadService.getSystemService("power");
            ma0 ma0Var = downloadService.f17688;
            int size = downloadService.f17641.size();
            int m10272 = downloadService.f17643.m10272();
            int i2 = downloadService.f17658.get();
            boolean z5 = downloadService.f17676.get();
            PowerManager.WakeLock wakeLock = downloadService.f17657;
            boolean z6 = false;
            boolean z7 = wakeLock != null && wakeLock.isHeld();
            WifiManager.WifiLock wifiLock = downloadService.f17660;
            if (wifiLock == null || !wifiLock.isHeld()) {
                z = false;
                z2 = true;
            } else {
                z = false;
                z6 = true;
                z2 = true;
            }
            int m10607 = downloadService.m10607();
            if (powerManager == null || !powerManager.isIgnoringBatteryOptimizations(downloadService.getPackageName())) {
                z3 = z;
            } else {
                z3 = z;
                z = z2;
            }
            if (powerManager == null || !powerManager.isPowerSaveMode()) {
                z4 = z2;
                z2 = z3;
            } else {
                z4 = z2;
            }
            if (powerManager != null && powerManager.isDeviceIdleMode()) {
                z3 = z4;
            }
            ma0Var.m7203(size, m10272, i2, z5, z7, z6, j, m10607, z, z2, z3);
        } catch (RuntimeException e) {
            downloadService.m10615("heartbeat_failed", e);
        }
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static void m10537(int i2, DownloadService downloadService, String str) {
        for (Map.Entry entry : downloadService.f17644.entrySet()) {
            ym ymVar = (ym) downloadService.f17641.get(entry.getKey());
            if (ymVar != null) {
                DownloadInfo mo5748 = ymVar.mo5748();
                synchronized (f17633) {
                    u90 u90Var = (u90) downloadService.f17644.get(entry.getKey());
                    if (u90Var != null && u90Var.f14514 == ((u90) entry.getValue()).f14514) {
                        downloadService.m10650(u90Var.f14514, mo5748, true);
                        mo5748.setState(i2).setError(i2);
                        t80.m9252().m9257().m7425(mo5748);
                        m10566(ymVar, new q80(i2, str), i2, mo5748.getLength());
                    }
                }
            }
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static void m10538(DownloadService downloadService, String str) {
        synchronized (downloadService.f17703) {
            Integer num = (Integer) downloadService.f17703.get(str);
            if (num == null || num.intValue() <= 1) {
                downloadService.f17703.remove(str);
            } else {
                downloadService.f17703.put(str, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static void m10539(DownloadService downloadService, HashMap hashMap) {
        if (downloadService.f17650 == null || hashMap == null || hashMap.size() <= 0) {
            return;
        }
        kr2 kr2Var = downloadService.f17650;
        kr2Var.getClass();
        for (Map.Entry entry : hashMap.entrySet()) {
            try {
                if (!TextUtils.isEmpty((CharSequence) entry.getValue()) && (TextUtils.isEmpty((CharSequence) entry.getKey()) || !kr2Var.f8549.containsKey(entry.getKey()))) {
                    if (!TextUtils.isEmpty((CharSequence) entry.getKey())) {
                        synchronized (kr2Var.f8548) {
                            try {
                                kr2Var.f8548.remove(entry.getKey());
                            } catch (Throwable th) {
                                throw th;
                                break;
                            }
                        }
                    }
                    TorrentHandle m10293 = z41.m10293(kr2Var, (String) entry.getValue());
                    if (m10293 != null) {
                        kr2Var.remove(m10293);
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static void m10540(DownloadService downloadService) {
        DownloadService downloadService2;
        ym ymVar;
        DownloadManager downloadManager;
        HashMap hashMap = new HashMap();
        synchronized (f17633) {
            if (!downloadService.f17645.get()) {
                for (Map.Entry entry : downloadService.f17644.entrySet()) {
                    ym ymVar2 = (ym) downloadService.f17641.get(entry.getKey());
                    if (ymVar2 != null) {
                        DownloadInfo mo5748 = ymVar2.mo5748();
                        if (mo5748.isSystemDownload() && mo5748.getSystemDownloadId() == ((u90) entry.getValue()).f14514 && !mo5748.isFinished() && !mo5748.isDeleted() && !mo5748.isDeleting()) {
                            hashMap.put((String) entry.getKey(), new ea0((u90) entry.getValue()));
                        }
                    }
                }
            }
        }
        if (hashMap.isEmpty()) {
            return;
        }
        int size = hashMap.size();
        long[] jArr = new long[size];
        Iterator it = hashMap.values().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            jArr[i2] = ((ea0) it.next()).f4948.f14514;
            i2++;
        }
        Context applicationContext = downloadService.getApplicationContext();
        HashMap hashMap2 = new HashMap();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 898;
            long[] copyOfRange = Arrays.copyOfRange(jArr, i3, Math.min(size, i4));
            try {
                downloadManager = (DownloadManager) applicationContext.getSystemService("download");
            } catch (Exception unused) {
            }
            if (downloadManager == null) {
                throw new IllegalStateException("Android DownloadManager is unavailable");
            }
            HashMap hashMap3 = new HashMap();
            Cursor query = downloadManager.query(new DownloadManager.Query().setFilterById(copyOfRange));
            if (query == null) {
                throw new IllegalStateException("Android DownloadManager returned no cursor");
                break;
            }
            try {
                int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
                while (query.moveToNext()) {
                    hashMap3.put(Long.valueOf(query.getLong(columnIndexOrThrow)), m10570(query));
                }
                query.close();
                for (long j : copyOfRange) {
                    hashMap2.put(Long.valueOf(j), (ga0) hashMap3.get(Long.valueOf(j)));
                }
                i3 = i4;
            } finally {
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            ea0 ea0Var = (ea0) entry2.getValue();
            if (!hashMap2.containsKey(Long.valueOf(ea0Var.f4948.f14514)) || (ymVar = (ym) downloadService.f17641.get(entry2.getKey())) == null) {
                downloadService2 = downloadService;
            } else {
                DownloadInfo mo57482 = ymVar.mo5748();
                long max = Math.max(1L, SystemClock.elapsedRealtime() - ea0Var.f4949);
                try {
                    long j2 = ea0Var.f4948.f14514;
                    downloadService2 = downloadService;
                    try {
                        if (downloadService2.m10695(mo57482, j2, false, ea0Var, (ga0) hashMap2.get(Long.valueOf(j2)))) {
                            downloadService2.m10685(mo57482, max);
                        }
                    } catch (Exception unused2) {
                        long j3 = ea0Var.f4948.f14514;
                        downloadService = downloadService2;
                    }
                } catch (Exception unused3) {
                    downloadService2 = downloadService;
                }
            }
            downloadService = downloadService2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        if (r2 != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        if (r0.isEmpty() != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        r7 = new java.util.ArrayList();
        r1 = new java.util.ArrayList();
        r2 = new java.util.ArrayList();
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r0.hasNext() == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
    
        r3 = (i.ca0) r0.next();
        r4 = r3.f3617;
        r5 = r3.f3618;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (r4 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0070, code lost:
    
        if (r5.isTorrent() == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
    
        if (r3.f3617 == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
    
        if (r5.isTorrent() == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        r4 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
    
        r4.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0085, code lost:
    
        if (r5.isSystemDownload() == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0087, code lost:
    
        r4 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0089, code lost:
    
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0072, code lost:
    
        r6.m10657(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008e, code lost:
    
        r6.m10664(r7);
        r6.m10664(r1);
        r6.m10664(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return;
     */
    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m10541(DownloadService downloadService, Intent intent) {
        int i2;
        if (downloadService.f17687) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (downloadService.f17692) {
            if (downloadService.f17687 || (i2 = downloadService.f17691) >= 3) {
                return;
            }
            downloadService.f17691 = i2 + 1;
            v90 v90Var = (v90) downloadService.f17685.get();
            downloadService.f17685.remove();
            try {
                try {
                    downloadService.f17687 = downloadService.m10638(intent, arrayList);
                    downloadService.f17690 = true;
                } catch (IOException | RuntimeException e) {
                    downloadService.m10615("recovery_failed", e);
                }
            } finally {
                downloadService.f17690 = true;
                if (v90Var != null) {
                    downloadService.f17685.set(v90Var);
                }
            }
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static void m10543(DownloadService downloadService, DownloadInfo downloadInfo, boolean z) {
        kr2 kr2Var;
        downloadService.getClass();
        String hash = downloadInfo.getHash();
        if (downloadInfo.isTorrent()) {
            downloadService.m10616();
            kr2Var = downloadService.f17650;
            if (kr2Var == null || !kr2Var.f8542.m8088(hash)) {
                return;
            }
        } else {
            kr2Var = null;
        }
        try {
            downloadService.m10611(downloadInfo, z);
        } finally {
            if (kr2Var != null) {
                kr2Var.m6603(hash);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004b A[Catch: all -> 0x0068, TRY_LEAVE, TryCatch #1 {all -> 0x0068, blocks: (B:19:0x0041, B:20:0x0045, B:22:0x004b, B:27:0x0054), top: B:18:0x0041 }] */
    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m10544(Context context, a01 a01Var, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        ArrayList arrayList3;
        Iterator it;
        t80.m9252().m9281(arrayList2);
        try {
            if (a01Var != null) {
                try {
                    a01Var.mo3310(arrayList2);
                } catch (Throwable unused) {
                }
                arrayList3 = new ArrayList(arrayList.size());
                it = arrayList.iterator();
                while (it.hasNext()) {
                    DownloadInfo downloadInfo = (DownloadInfo) it.next();
                    try {
                        d43.m4405(context, downloadInfo, z);
                    } catch (Throwable unused2) {
                    }
                    arrayList3.add(downloadInfo.getUUID());
                }
                return;
            }
            it = arrayList.iterator();
            while (it.hasNext()) {
            }
            return;
        } finally {
            t80.m9252().m9257().m7370(arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            DownloadInfo downloadInfo2 = (DownloadInfo) it2.next();
            if (downloadInfo2.isQueued()) {
                arrayList4.add(downloadInfo2);
            }
        }
        if (!arrayList4.isEmpty()) {
            m10562(context, arrayList4, z);
            arrayList.removeAll(arrayList4);
        }
        arrayList3 = new ArrayList(arrayList.size());
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static void m10545(DownloadInfo downloadInfo, String str, String str2, String str3) {
        try {
            if (TextUtils.isEmpty(downloadInfo.getScriptId()) || TextUtils.isEmpty(downloadInfo.getScriptDownloadId())) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("extra_script_id", downloadInfo.getScriptId());
            bundle.putString("extra_download_id", downloadInfo.getScriptDownloadId());
            bundle.putString("eventType", str);
            if ("onprogress".equals(str)) {
                bundle.putLong("loaded", downloadInfo.getFinished());
                bundle.putLong("total", downloadInfo.getLength());
                bundle.putBoolean("lengthComputable", downloadInfo.getResume() == Resume.YES);
                if (downloadInfo.isAudioVideo()) {
                    bundle.putLong("videoLoaded", downloadInfo.getAvTypeFinished(2));
                    bundle.putLong("videoTotal", downloadInfo.getAvTypeLength(2));
                    bundle.putLong("audioLoaded", downloadInfo.getAvTypeFinished(1));
                    bundle.putLong("audioTotal", downloadInfo.getAvTypeLength(1));
                }
            } else if ("onerror".equals(str) || "ontimeout".equals(str)) {
                bundle.putString(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str2);
                bundle.putString("details", str3);
            } else if ("onload".equals(str)) {
                bundle.putString("finalUrl", downloadInfo.getUri());
                if (downloadInfo.isAudioVideo()) {
                    bundle.putString("audioUrl", downloadInfo.getAudioUri());
                }
            }
            synchronized (f17628) {
                f17630.put(downloadInfo.getScriptId() + "_" + downloadInfo.getScriptDownloadId(), bundle);
                if (f17636.compareAndSet(false, true)) {
                    f17627.postDelayed(f17637, 1000L);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static ArrayList m10546(Context context, a01 a01Var, List list, boolean z) {
        ArrayList arrayList = new ArrayList(list);
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((DownloadInfo) it.next()).getUUID());
            }
            Set set = f17629;
            set.addAll(arrayList2);
            try {
                m10544(context, a01Var, arrayList, arrayList2, z);
            } finally {
                set.removeAll(arrayList2);
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static void m10547(DownloadInfo downloadInfo, String str) {
        File file;
        File parentFile;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Uri parse = Uri.parse(str);
        if (!"file".equalsIgnoreCase(parse.getScheme()) || TextUtils.isEmpty(parse.getPath()) || (parentFile = (file = new File(parse.getPath())).getParentFile()) == null) {
            return;
        }
        downloadInfo.setDir(parentFile.getAbsolutePath()).setName(file.getName());
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static void m10548(Context context, ArrayList arrayList, ArrayList arrayList2, String str, String str2, String str3, TreeMap treeMap, boolean z) {
        Intent intent = new Intent(context, (Class<?>) DownloadService.class);
        intent.setAction("com.turbr00t.idm:action_auto_download");
        intent.putExtra("extra_download_uri", arrayList);
        intent.putExtra("extra_title", arrayList2);
        intent.putExtra("extra_cookies", str);
        intent.putExtra("extra_useragent", str2);
        intent.putExtra("extra_referer", str3);
        intent.putExtra("extra_headers", d43.m4459(treeMap));
        intent.putExtra("secure_uri", z);
        rz0.m9082(context, intent);
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static void m10549(ArrayList arrayList, DownloadInfo downloadInfo, String str, boolean z, boolean z2) {
        if (downloadInfo == null || downloadInfo.isTorrent()) {
            return;
        }
        if (z && !d43.m4749(downloadInfo.getUri()) && d43.m4508(downloadInfo.getUri()).equals(str)) {
            if (arrayList.contains(downloadInfo.getUUID())) {
                return;
            }
        } else {
            if (!z2) {
                return;
            }
            if (d43.m4749(downloadInfo.getRefererOriginal()) || !d43.m4508(downloadInfo.getRefererOriginal()).equals(str)) {
                if (d43.m4749(downloadInfo.getReferer()) || !d43.m4508(downloadInfo.getReferer()).equals(str) || arrayList.contains(downloadInfo.getUUID())) {
                    return;
                }
            } else if (arrayList.contains(downloadInfo.getUUID())) {
                return;
            }
        }
        arrayList.add(downloadInfo.getUUID());
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static v90 m10550(Intent intent, long j) {
        if (intent == null || !intent.hasExtra("handoff_token")) {
            return new v90(intent != null ? Math.min(j, intent.getLongExtra("asked_request", j)) : j, 0L, false);
        }
        return new v90(j, intent.getLongExtra("handoff_token", 0L), true);
    }

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public static int m10551(long j) {
        if (j == 401) {
            return me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textColorAlertDialogListItem;
        }
        if (j == 404) {
            return me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor;
        }
        if (j == 403) {
            return me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMajor;
        }
        if (j == 407) {
            return me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowMinWidthMinor;
        }
        if (j == 410 || j == 400) {
            return 127;
        }
        if (j < 400 || j > 599) {
            if (j == 1006) {
                return me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBarOverlay;
            }
            if (j == 1007) {
                return me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor;
            }
            if (j == 1001 || j == 1009) {
                return me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionModeOverlay;
            }
            if (j == 1008) {
                return me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipFrameBackground;
            }
            if (j != 1002 && j != 1005) {
                return me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle;
            }
        }
        return me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public static long m10552(Context context, DownloadInfo downloadInfo) {
        String str;
        long j = 0;
        if (downloadInfo != null && downloadInfo.isSystemDownload()) {
            if (TextUtils.isEmpty(downloadInfo.getDir())) {
                throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor, context.getString(R.string.err_location_not_found));
            }
            lx0 lx0Var = new lx0(downloadInfo.getDir());
            lx0Var.m7027();
            if (!lx0Var.m7014()) {
                throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor, context.getString(R.string.err_location_not_found));
            }
            if (!lx0Var.m7005()) {
                throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionModeOverlay, context.getString(R.string.write_access_denied_use_other_location));
            }
            downloadInfo.setResume(Resume.NO).setAcceptRanges(false).setThreadnum(1, true).setThreadCount(1);
            DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
            if (downloadManager == null) {
                jk.m6318(context.getString(R.string.system_download_manager_unavailable));
            } else if (downloadInfo.isSystemDownload() && m10568(downloadInfo)) {
                d43.m4227(downloadInfo);
                DownloadManager.Request notificationVisibility = new DownloadManager.Request(Uri.parse(downloadInfo.getUri())).setDestinationUri(Uri.fromFile(new File(downloadInfo.getFile()))).setTitle(downloadInfo.getName()).setNotificationVisibility(0);
                if (!TextUtils.isEmpty(downloadInfo.getContentType())) {
                    notificationVisibility.setMimeType(downloadInfo.getContentType());
                }
                notificationVisibility.allowScanningByMediaScanner();
                if (downloadInfo.isWifiOnly()) {
                    notificationVisibility.setAllowedNetworkTypes(2);
                    notificationVisibility.setAllowedOverMetered(false);
                }
                Map<String, String> additionalHeadersMap = downloadInfo.getAdditionalHeadersMap();
                if (additionalHeadersMap == null) {
                    additionalHeadersMap = new TreeMap<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                } else {
                    boolean containsKey = additionalHeadersMap.containsKey("moz-Accept-Language");
                    String remove = additionalHeadersMap.remove("moz-Accept-Language");
                    if (!additionalHeadersMap.containsKey("Accept-Language") && !TextUtils.isEmpty(remove)) {
                        additionalHeadersMap.put("Accept-Language", remove);
                    }
                    if (containsKey) {
                        downloadInfo.setAdditionalHeaders(d43.m4459(additionalHeadersMap));
                    }
                }
                if (!TextUtils.isEmpty(downloadInfo.getCookies()) && !additionalHeadersMap.containsKey("Cookie")) {
                    additionalHeadersMap.put("Cookie", downloadInfo.getCookies());
                }
                String basicAuthorization = downloadInfo.getBasicAuthorization();
                if (!TextUtils.isEmpty(basicAuthorization) && !additionalHeadersMap.containsKey("Authorization")) {
                    additionalHeadersMap.put("Authorization", basicAuthorization);
                }
                String userAgent = downloadInfo.getUserAgent();
                if (TextUtils.isEmpty(userAgent) && !d43.m4270(downloadInfo.getUri())) {
                    userAgent = d43.m4525(context);
                }
                String m4516 = d43.m4516(downloadInfo.getUri());
                if (!d43.m4323(userAgent) && !"linksnappy.com".equals(m4516) && ((m4516 == null || !m4516.endsWith(".linksnappy.com")) && !additionalHeadersMap.containsKey("User-agent"))) {
                    additionalHeadersMap.put("User-agent", userAgent);
                }
                if (!additionalHeadersMap.containsKey("Accept")) {
                    additionalHeadersMap.put("Accept", "*/*");
                }
                if (downloadInfo.getUseReferer() != 13) {
                    String uri = TextUtils.isEmpty(downloadInfo.getRefererAny()) ? downloadInfo.getUri() : downloadInfo.getRefererAny();
                    if (!additionalHeadersMap.containsKey(LightningView.HEADER_REFERER)) {
                        additionalHeadersMap.put(LightningView.HEADER_REFERER, uri);
                    }
                    if (!additionalHeadersMap.containsKey("Origin")) {
                        additionalHeadersMap.put("Origin", d43.m4615(uri));
                    }
                }
                if ("null".equalsIgnoreCase(downloadInfo.getUserAgent())) {
                    additionalHeadersMap.remove("User-agent");
                }
                additionalHeadersMap.put("Cache-Control", "no-cache, no-store, must-revalidate");
                additionalHeadersMap.put("Pragma", "no-cache");
                for (Map.Entry<String, String> entry : additionalHeadersMap.entrySet()) {
                    if (!"Range".equalsIgnoreCase(entry.getKey()) && !"Accept-Encoding".equalsIgnoreCase(entry.getKey())) {
                        notificationVisibility.addRequestHeader(entry.getKey(), entry.getValue());
                    }
                }
                f17631.incrementAndGet();
                synchronized (f17633) {
                    j = downloadManager.enqueue(notificationVisibility);
                    downloadInfo.setSystemDownloadId(j);
                }
            } else {
                str = context.getString(R.string.system_download_manager_direct_http_only);
            }
            return j;
        }
        str = "System downloader flag is required";
        jk.m6316(str);
        return j;
    }

    /* renamed from: ۦۚۖ, reason: contains not printable characters */
    public static void m10553(Context context, ArrayList arrayList, int i2) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i3 = -1;
        while (it.hasNext()) {
            i3++;
            iArr[i3] = ((DownloadInfo) it.next()).getId();
        }
        try {
            Intent intent = new Intent(context, (Class<?>) DownloadService.class);
            intent.setAction("com.turbr00t.idm:action_force_download_list");
            intent.putExtra("sort", i2);
            Bundle bundle = new Bundle();
            bundle.putIntArray("ids", iArr);
            intent.putExtra("extra_download_info_ids", bundle);
            rz0.m9082(context, intent);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۚۗ, reason: contains not printable characters */
    public static void m10554(Context context, ArrayList arrayList, boolean z, int i2) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i3 = -1;
        while (it.hasNext()) {
            DownloadInfo downloadInfo = (DownloadInfo) it.next();
            if (z) {
                t80.m9252().m9257().m7414(downloadInfo, false);
            }
            i3++;
            iArr[i3] = downloadInfo.getId();
        }
        if (z) {
            context.sendBroadcast(new Intent("com.turbr00t.idm:ACTION_DOWNLOAD_ROW_INSERTED"));
        }
        try {
            Intent intent = new Intent(context, (Class<?>) DownloadService.class);
            intent.setAction("com.turbr00t.idm:action_download_list");
            intent.putExtra("sort", i2);
            Bundle bundle = new Bundle();
            bundle.putIntArray("ids", iArr);
            intent.putExtra("extra_download_info_ids", bundle);
            rz0.m9082(context, intent);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۚۘ, reason: contains not printable characters */
    public static void m10555(FragmentActivity fragmentActivity, DownloadInfo downloadInfo, boolean z, boolean z2) {
        Intent intent = new Intent(fragmentActivity, (Class<?>) DownloadService.class);
        intent.setAction("com.turbr00t.idm:ACTION_MERGE_FILES");
        intent.putExtra("extra_use_phone_storage", z);
        intent.putExtra("extra_skip_missing_parts", z2);
        intent.putExtra("extra_download_info_uuid", downloadInfo.getUUID());
        rz0.m9082(fragmentActivity, intent);
    }

    /* renamed from: ۦۚۙ, reason: contains not printable characters */
    public static void m10556(Context context, DownloadInfo downloadInfo) {
        try {
            Intent intent = new Intent(context, (Class<?>) DownloadService.class);
            intent.setAction("com.turbr00t.idm:action_pause");
            intent.putExtra("extra_download_info_uuid", downloadInfo.getUUID());
            rz0.m9082(context, intent);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۚۚ, reason: contains not printable characters */
    public static void m10557(Context context, String str, Boolean bool) {
        try {
            Intent intent = new Intent(context, (Class<?>) DownloadService.class);
            intent.setAction("com.turbr00t.idm:action_download");
            intent.putExtra("extra_download_info_uuid", str);
            if (bool != null) {
                intent.putExtra("system_download_override", bool);
            }
            rz0.m9082(context, intent);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۚۛ, reason: contains not printable characters */
    public static void m10558(Context context, String str, String str2, String str3, HashMap hashMap, String str4, String str5, String str6) {
        Intent intent = new Intent(context, (Class<?>) DownloadService.class);
        intent.setAction("com.turbr00t.idm:action_userscript_download");
        intent.putExtra("extra_script_id", str4);
        intent.putExtra("extra_download_id", str5);
        intent.putExtra("extra_url", str);
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("extra_audio_url", str2);
        }
        intent.putExtra("extra_filename", str3);
        intent.putExtra("extra_headers", hashMap);
        intent.putExtra("extra_conflictaction", str6);
        rz0.m9082(context, intent);
    }

    /* renamed from: ۦۚۜ, reason: contains not printable characters */
    public static void m10559(Context context, DownloadInfo downloadInfo, String str) {
        try {
            Intent intent = new Intent(context, (Class<?>) DownloadService.class);
            intent.setAction(str);
            intent.putExtra("extra_download_info_uuid", downloadInfo.getUUID());
            rz0.m9082(context, intent);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۚ۠, reason: contains not printable characters */
    public static void m10560(Context context, DownloadInfo downloadInfo, boolean z) {
        t80.m9252().m9257().m7423(downloadInfo, !z);
        try {
            Intent intent = new Intent(context, (Class<?>) DownloadService.class);
            intent.setAction("com.turbr00t.idm:action_download");
            intent.putExtra("extra_download_info_uuid", downloadInfo.getUUID());
            rz0.m9082(context, intent);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۚۡ, reason: contains not printable characters */
    public static void m10561(Context context, DownloadInfo downloadInfo) {
        t80.m9252().m9257().m7423(downloadInfo, true);
        try {
            Intent intent = new Intent(context, (Class<?>) DownloadService.class);
            intent.setAction("com.turbr00t.idm:action_force_download");
            intent.putExtra("extra_download_info_uuid", downloadInfo.getUUID());
            rz0.m9082(context, intent);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۚۢ, reason: contains not printable characters */
    public static void m10562(Context context, List list, boolean z) {
        int[] iArr = new int[list.size()];
        Iterator it = list.iterator();
        int i2 = -1;
        while (it.hasNext()) {
            i2++;
            iArr[i2] = ((DownloadInfo) it.next()).getId();
        }
        try {
            Intent intent = new Intent(context, (Class<?>) DownloadService.class);
            intent.setAction("com.turbr00t.idm:action_delete_list");
            intent.putExtra("extra_delete_file", z);
            Bundle bundle = new Bundle();
            bundle.putIntArray("ids", iArr);
            intent.putExtra("extra_download_info_ids", bundle);
            rz0.m9082(context, intent);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x002b. Please report as an issue. */
    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public static boolean m10563(ym ymVar) {
        int state;
        if ((!(ymVar instanceof z90) || !((z90) ymVar).f17193) && (state = ymVar.mo5748().getState()) != 112 && state != 131 && state != 144 && state != 158 && state != 160 && state != 170) {
            switch (state) {
                default:
                    switch (state) {
                        case 149:
                        case 150:
                        case 151:
                        case 152:
                        case 153:
                            break;
                        default:
                            return false;
                    }
                case 101:
                case 102:
                case 103:
                case 104:
                    return true;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b6, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b4, code lost:
    
        if (r0.isEmpty() != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0081, code lost:
    
        if (r2 != null) goto L32;
     */
    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m10564(Context context, HashSet hashSet) {
        Cursor query;
        Iterator it = hashSet.iterator();
        loop0: while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                return false;
            }
            HashSet hashSet2 = new HashSet();
            while (it.hasNext() && hashSet2.size() < 898) {
                hashSet2.add((Long) it.next());
            }
            String[] strArr = new String[hashSet2.size()];
            StringBuilder sb = new StringBuilder("(");
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                long longValue = ((Long) it2.next()).longValue();
                if (i2 > 0) {
                    sb.append(" OR ");
                }
                sb.append("_id = ?");
                strArr[i2] = Long.toString(longValue);
                i2++;
            }
            sb.append(") AND deleted != '1'");
            ContentResolver contentResolver = context.getContentResolver();
            String sb2 = sb.toString();
            query = contentResolver.query(f17632, new String[]{"_id", "status", "control"}, sb2, strArr, null);
            if (query != null) {
                try {
                    int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = query.getColumnIndexOrThrow("status");
                    int columnIndexOrThrow3 = query.getColumnIndexOrThrow("control");
                    while (true) {
                        if (!query.moveToNext()) {
                            break;
                        }
                        if (query.getInt(columnIndexOrThrow2) != 193 || query.getInt(columnIndexOrThrow3) != 1) {
                            break loop0;
                        }
                        hashSet2.remove(Long.valueOf(query.getLong(columnIndexOrThrow)));
                    }
                } finally {
                }
            }
            query.close();
        }
        return true;
    }

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public static boolean m10565(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            return downloadInfo.getState() == 158 || downloadInfo.getState() == 160 || downloadInfo.getState() == 170 || downloadInfo.isMergeStateAny(false, false) || downloadInfo.isSeeding();
        }
        return false;
    }

    /* renamed from: ۦۛۤ, reason: contains not printable characters */
    public static void m10566(ym ymVar, q80 q80Var, int i2, long j) {
        if (ymVar != null) {
            if ((ymVar instanceof z90) && !((z90) ymVar).m10343(i2)) {
                m10572(ymVar, "provider_failed");
            }
            p7.m8078().m8120(new i9(ymVar, q80Var, i2, j));
            t80.m9252().m9257().m7425(ymVar.mo5748());
        }
    }

    /* renamed from: ۦۛۧ, reason: contains not printable characters */
    public static void m10567(Context context, HashMap hashMap) {
        try {
            if (rz0.m9012(context)) {
                Intent intent = new Intent(context, (Class<?>) DownloadService.class);
                intent.setAction("com.turbr00t.idm:ACTION_REMOVE_NON_RUNNING_TORRENTS");
                intent.putExtra("extra_uuid_hash_pairs", hashMap);
                rz0.m9082(context, intent);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: ۦۛ۫, reason: contains not printable characters */
    public static boolean m10568(DownloadInfo downloadInfo) {
        if (downloadInfo == null || TextUtils.isEmpty(downloadInfo.getUri())) {
            return false;
        }
        String scheme = Uri.parse(downloadInfo.getUri()).getScheme();
        return ((!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) || downloadInfo.isTorrent() || downloadInfo.isM3u8() || downloadInfo.isOldM3u8Type() || downloadInfo.isM3u8EncryptedStream() || downloadInfo.isSplitFileType() || downloadInfo.isConversionNeeded() || downloadInfo.isForeverStream() || downloadInfo.isfFmpegConcatRequired() || downloadInfo.isfFmpegConcatRequiredForAudio() || downloadInfo.isfFmpegConcatRequiredForVideo() || downloadInfo.getLinkType() != 0 || downloadInfo.getSpecialType() != 0 || !TextUtils.isEmpty(downloadInfo.getAudioUri()) || !TextUtils.isEmpty(downloadInfo.getAdditionalFields()) || !TextUtils.isEmpty(downloadInfo.getIdentifier())) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x005e, code lost:
    
        if (r11 != null) goto L17;
     */
    /* renamed from: ۦۜۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static fa0 m10569(Context context, long j) {
        fa0 fa0Var;
        Cursor query = context.getContentResolver().query(ContentUris.withAppendedId(f17632, j), new String[]{"status", "control", "current_bytes", "total_bytes"}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    fa0Var = new fa0(query.getInt(query.getColumnIndexOrThrow("status")), query.getInt(query.getColumnIndexOrThrow("control")), Math.max(0L, query.getLong(query.getColumnIndexOrThrow("current_bytes"))), query.getLong(query.getColumnIndexOrThrow("total_bytes")));
                    query.close();
                    return fa0Var;
                }
            } finally {
            }
        }
        fa0Var = null;
    }

    /* renamed from: ۦۜۗ, reason: contains not printable characters */
    public static ga0 m10570(Cursor cursor) {
        int i2 = cursor.getInt(cursor.getColumnIndexOrThrow("status"));
        int columnIndex = cursor.getColumnIndex("reason");
        long j = columnIndex >= 0 ? cursor.getLong(columnIndex) : 0L;
        int columnIndex2 = cursor.getColumnIndex("bytes_so_far");
        long max = Math.max(0L, columnIndex2 >= 0 ? cursor.getLong(columnIndex2) : 0L);
        int columnIndex3 = cursor.getColumnIndex("total_size");
        long j2 = columnIndex3 >= 0 ? cursor.getLong(columnIndex3) : -1L;
        int columnIndex4 = cursor.getColumnIndex("last_modified_timestamp");
        long j3 = columnIndex4 >= 0 ? cursor.getLong(columnIndex4) : 0L;
        int columnIndex5 = cursor.getColumnIndex("local_uri");
        String string = columnIndex5 >= 0 ? cursor.getString(columnIndex5) : null;
        int columnIndex6 = cursor.getColumnIndex("media_type");
        return new ga0(i2, j, max, j2, j3, string, columnIndex6 >= 0 ? cursor.getString(columnIndex6) : null);
    }

    /* renamed from: ۦۜۙ, reason: contains not printable characters */
    public static ga0 m10571(Context context, long j) {
        DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
        if (downloadManager != null) {
            Cursor query = downloadManager.query(new DownloadManager.Query().setFilterById(j));
            if (query != null) {
                try {
                    r1 = query.moveToFirst() ? m10570(query) : null;
                    query.close();
                } catch (Throwable th) {
                    try {
                        query.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } else {
            jk.m6318(context.getString(R.string.system_download_manager_unavailable));
        }
        return r1;
    }

    /* renamed from: ۦۜۚ, reason: contains not printable characters */
    public static void m10572(ym ymVar, String str) {
        if (ymVar instanceof z90) {
            z90 z90Var = (z90) ymVar;
            z90Var.f17196.m10649(z90Var.f17192, z90Var.f17194.getUUID(), str);
        }
    }

    /* renamed from: ۦۜ۟, reason: contains not printable characters */
    public static boolean m10573(ym ymVar) {
        int state = ymVar.mo5748().getState();
        return state == 112 || (state == 106 && (ymVar instanceof z90) && ((z90) ymVar).f17193);
    }

    /* renamed from: ۦ۟ۖ, reason: contains not printable characters */
    public static void m10574(ContextWrapper contextWrapper, boolean z, Runnable runnable) {
        Context applicationContext = contextWrapper.getApplicationContext();
        i.j jVar = new i.j(applicationContext, z, runnable, 5);
        try {
            p7.m8078().m8121(new z4(25, applicationContext, jVar));
        } catch (RuntimeException unused) {
            jVar.run();
        }
    }

    /* renamed from: ۦ۟ۚ, reason: contains not printable characters */
    public static void m10575(Context context, DownloadInfo downloadInfo) {
        try {
            Intent intent = new Intent();
            intent.setAction("com.turbr00t.idm:ACTION_REMOVE_FILENAME_FROM_CACHE");
            intent.putExtra("extra_data", downloadInfo.getDir());
            intent.putExtra("extra_title", downloadInfo.getName());
            context.sendBroadcast(intent);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦ۟۟, reason: contains not printable characters */
    public static void m10576(String str, Intent intent, Context context) {
        intent.setClass(context, DownloadService.class).setAction("com.turbr00t.idm:action_torrent_apply_change");
        intent.putExtra("extra_download_info_uuid", str);
        rz0.m9082(context, intent);
    }

    /* renamed from: ۦ۟ۡ, reason: contains not printable characters */
    public static boolean m10577(ym ymVar) {
        if (!(ymVar instanceof z90)) {
            return false;
        }
        z90 z90Var = (z90) ymVar;
        DownloadInfo downloadInfo = z90Var.f17197;
        DownloadInfo downloadInfo2 = z90Var.f17198;
        return (downloadInfo != null && downloadInfo.getState() == 105) || (downloadInfo2 != null && downloadInfo2.getState() == 105);
    }

    /* renamed from: ۦ۟ۢ, reason: contains not printable characters */
    public static long m10578(ym ymVar) {
        if (ymVar instanceof ha0) {
            return ((ha0) ymVar).f6528;
        }
        if (ymVar instanceof z90) {
            return ((z90) ymVar).f17192;
        }
        return 0L;
    }

    /* renamed from: ۦ۟ۧ, reason: contains not printable characters */
    public static void m10579(ym ymVar, rd0 rd0Var) {
        if (ymVar instanceof z90) {
            z90 z90Var = (z90) ymVar;
            DownloadInfo downloadInfo = (DownloadInfo) rd0Var.f12875;
            if (downloadInfo != z90Var.f17197) {
                z90Var.f17198 = z90Var.f17197;
                if (downloadInfo.getState() == 105) {
                    downloadInfo = null;
                }
                z90Var.f17197 = downloadInfo;
            }
        }
    }

    /* renamed from: ۦ۟ۨ, reason: contains not printable characters */
    public static boolean m10580(ym ymVar, ym ymVar2) {
        return ymVar == ymVar2 || ((ymVar instanceof ha0) && (ymVar2 instanceof ha0) && m10578(ymVar) != 0 && m10578(ymVar) == m10578(ymVar2));
    }

    /* renamed from: ۦ۠۬, reason: contains not printable characters */
    public static long m10581() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = f17634.get();
        if (j == 0 || elapsedRealtime - j >= 10000) {
            return Math.max(0L, f17635.get() - elapsedRealtime);
        }
        return 100L;
    }

    /* renamed from: ۦۡۖ, reason: contains not printable characters */
    public static fa0 m10582(Context context, long j) {
        String str;
        f17631.incrementAndGet();
        ContentValues contentValues = new ContentValues();
        contentValues.put("control", (Integer) 1);
        if (context.getContentResolver().update(ContentUris.withAppendedId(f17632, j), contentValues, null, null) == 1) {
            fa0 m10569 = m10569(context, j);
            if (m10569 != null && m10569.f5453 == 1) {
                return m10569;
            }
            str = "Android DownloadManager did not retain pause control for row ";
        } else {
            str = "Android DownloadManager did not pause row ";
        }
        jk.m6318(f30.m5270(j, str));
        return null;
    }

    /* renamed from: ۦۡۙ, reason: contains not printable characters */
    public static fa0 m10583(Context context, long j) {
        f17631.incrementAndGet();
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 190);
        contentValues.put("control", (Integer) 0);
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = f17632;
        if (contentResolver.update(ContentUris.withAppendedId(uri, j), contentValues, null, null) != 1) {
            jk.m6318(f30.m5270(j, "Android DownloadManager did not resume row "));
            return null;
        }
        fa0 m10569 = m10569(context, j);
        if (m10569 != null && m10569.f5453 == 0 && m10569.f5454 != 193) {
            return m10569;
        }
        IllegalStateException illegalStateException = new IllegalStateException(f30.m5270(j, "Android DownloadManager cannot resume paused row "));
        if (m10569 == null) {
            throw illegalStateException;
        }
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("control", (Integer) 1);
        try {
            context.getContentResolver().update(ContentUris.withAppendedId(uri, j), contentValues2, null, null);
            throw illegalStateException;
        } catch (RuntimeException e) {
            illegalStateException.addSuppressed(e);
            throw illegalStateException;
        }
    }

    /* renamed from: ۦۡۤ, reason: contains not printable characters */
    public static void m10584(DownloadInfo downloadInfo, long j, long j2) {
        if (downloadInfo.getLength() <= 0 && j2 > 0) {
            downloadInfo.setLength(j2);
        }
        downloadInfo.setFinished(Math.max(0L, j));
        downloadInfo.setLeft(j2 > 0 ? Math.max(0L, j2 - j) : 0L);
        TreeMap<Integer, Float> treeMap = new TreeMap<>();
        if (j2 > 0) {
            treeMap.put(0, Float.valueOf(Math.min(1.0f, (float) (j / j2))));
        }
        downloadInfo.setPercents(treeMap);
        m10586(downloadInfo, j, j2);
    }

    /* renamed from: ۦۡۧ, reason: contains not printable characters */
    public static void m10585(ym ymVar, DownloadInfo downloadInfo, long j, long j2) {
        long j3;
        TreeMap treeMap = new TreeMap();
        if (j2 > 0) {
            j3 = j;
            treeMap.put(0, Float.valueOf(Math.min(1.0f, (float) (j3 / j2))));
        } else {
            j3 = j;
        }
        ymVar.mo5743(j3, j2, treeMap, 0, 0, 0, downloadInfo.getActiveTimeRaw(), 0L);
        if (j2 <= 0) {
            downloadInfo.setLeft(0L);
        }
        m10586(downloadInfo, j, j2);
    }

    /* renamed from: ۦۡۨ, reason: contains not printable characters */
    public static void m10586(DownloadInfo downloadInfo, long j, long j2) {
        ThreadInfo threadInfo = new ThreadInfo(Math.max(0L, j), Math.max(0L, j2), downloadInfo.getUUID(), 0);
        mz m9257 = t80.m9252().m9257();
        if (m9257.m7443(null, threadInfo) == 0) {
            synchronized (m9257) {
                ((om2) m9257.f9939).m7718(threadInfo);
            }
        }
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(IDMContextWrapper.wrap(context, d43.m4567(context).f11010));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f17680;
    }

    @Override // android.app.Service
    public final void onCreate() {
        f17631.incrementAndGet();
        super.onCreate();
        this.f17688 = new ma0(this);
        m10614("service_create", "sdk=" + Build.VERSION.SDK_INT + " version=30257");
        d43.f4113 = true;
        BrowserApp.initApp(getApplication(), getApplicationContext());
        this.f17656.set(false);
        this.f17676.set(false);
        this.f17645.set(false);
        m10654(true, false);
        this.f17680 = new x90(this);
        this.f17648 = new ct1(this);
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
        intentFilter.addAction("android.intent.action.MEDIA_EJECT");
        intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        ContextCompat.registerReceiver(this, this.f17700, intentFilter, 2);
        IntentFilter intentFilter2 = new IntentFilter("com.turbr00t.idm:ACTION_APP_RESUMED_OVERLAY_UPDATE");
        intentFilter2.addAction("com.turbr00t.idm:ACTION_APP_STOPPED_OVERLAY_UPDATE");
        intentFilter2.addAction("intent.action.ACTION_DOWNLOAD_LOCATION_SELECTED");
        intentFilter2.addAction("com.turbr00t.idm:ACTION_SAF_PERMISSION_CHANGED");
        intentFilter2.addAction("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_CHANGE");
        intentFilter2.addAction("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_TOGGLE");
        intentFilter2.addAction("com.turbr00t.idm:ACTION_TEMP_FILES_DELETED");
        intentFilter2.addAction("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_RESET");
        intentFilter2.addAction("com.turbr00t.idm:action_exit_service_tile");
        intentFilter2.addAction("com.turbr00t.idm:ACTION_SET_MEGA_SID");
        ContextCompat.registerReceiver(this, this.f17700, intentFilter2, 4);
        try {
            if (d43.m4567(getApplicationContext()).f11008) {
                ((ClipboardManager) getSystemService("clipboard")).addPrimaryClipChangedListener(this.f17699);
            }
        } catch (Throwable unused) {
        }
        m10618();
        sendBroadcast(new Intent("com.turbr00t.idm:action_service_started"));
        sendBroadcast(new Intent("com.turbr00t.idm:action_tile_update"));
    }

    /* JADX WARN: Finally extract failed */
    @Override // android.app.Service
    public final void onDestroy() {
        boolean z;
        m10614("service_destroy", "active=" + this.f17641.size() + " queued=" + this.f17643.m10272() + " explicitExit=" + this.f17656.get());
        this.f17677 = null;
        this.f17669 = null;
        int i2 = 1;
        this.f17645.set(true);
        int i3 = 0;
        this.f17676.set(false);
        this.f17675.set(0L);
        super.onDestroy();
        if (!this.f17654.get() || this.f17656.get()) {
            Intent intent = new Intent("com.turbr00t.idm:action_service_stopped").setPackage(getPackageName());
            if (this.f17656.get()) {
                Context applicationContext = getApplicationContext();
                LinkedHashMap linkedHashMap = rz0.O;
                if (rz0.m9015(applicationContext, true, applicationContext.getPackageName()) && d43.m4566(getApplicationContext()).m7605("idm_pref_close_app_on_exit_click", false)) {
                    z = true;
                    sendBroadcast(intent.putExtra("close_app", z));
                }
            }
            z = false;
            sendBroadcast(intent.putExtra("close_app", z));
        } else {
            try {
                ArrayList arrayList = this.f17664;
                if (arrayList != null && arrayList.size() != 0) {
                    try {
                        HashMap hashMap = new HashMap();
                        Iterator it = this.f17664.iterator();
                        while (it.hasNext()) {
                            DownloadInfo downloadInfo = (DownloadInfo) it.next();
                            hashMap.put(Integer.valueOf(downloadInfo.getId()), new IntegerPair(downloadInfo.getState(), downloadInfo.getRetries()));
                        }
                        Intent intent2 = new Intent("com.turbr00t.idm:action_download_state_broad_cast_minimal");
                        Bundle bundle = new Bundle();
                        int[] iArr = new int[hashMap.size()];
                        int[] iArr2 = new int[hashMap.size()];
                        int[] iArr3 = new int[hashMap.size()];
                        int i4 = -1;
                        for (Map.Entry entry : hashMap.entrySet()) {
                            i4++;
                            iArr[i4] = ((Integer) entry.getKey()).intValue();
                            iArr2[i4] = ((IntegerPair) entry.getValue()).f17888;
                            iArr3[i4] = ((IntegerPair) entry.getValue()).f17889;
                        }
                        bundle.putIntArray("ids", iArr);
                        bundle.putIntArray("states", iArr2);
                        bundle.putIntArray("retries", iArr3);
                        intent2.putExtra("result", bundle);
                        sendBroadcast(intent2);
                        hashMap.clear();
                    } catch (Throwable unused) {
                    }
                    this.f17664.clear();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        m10610();
        this.f17678.set(null);
        try {
            Timer timer = this.f17639;
            if (timer != null) {
                timer.cancel();
                this.f17639 = null;
            }
        } catch (Exception unused2) {
        }
        kr2 kr2Var = this.f17650;
        if (kr2Var != null) {
            kr2Var.f8551.set(true);
            kr2Var.f8543.incrementAndGet();
            try {
                kr2Var.f8550.set(true);
                try {
                    Handler handler = kr2Var.f8544;
                    if (handler != null) {
                        handler.removeCallbacks(kr2Var.f8557);
                    }
                } catch (Throwable unused3) {
                }
                synchronized (kr2Var.f8552) {
                    kr2Var.f8552.notifyAll();
                }
                kr2Var.f8549.clear();
                kr2Var.f8545.clear();
                kr2Var.f8538.clear();
                synchronized (kr2Var.f8548) {
                    kr2Var.f8548.clear();
                }
            } finally {
                try {
                } catch (Throwable th2) {
                }
            }
            kr2Var.f8543.decrementAndGet();
            this.f17650 = null;
            f17625 = kr2Var;
            kr2Var.f8543.incrementAndGet();
            try {
                p7.m8078().m8121(new i.n1(kr2Var, 14));
            } catch (RuntimeException e) {
                f17626 = true;
                kr2Var.f8543.decrementAndGet();
                m10615("engine_session_stop_rejected", e);
            }
        }
        ct1 ct1Var = this.f17648;
        ct1Var.getClass();
        try {
            ct1Var.f3846.post(new at1(ct1Var, i3));
        } catch (Throwable unused4) {
        }
        HandlerThread handlerThread = (HandlerThread) this.f17705.getAndSet(null);
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        m10598(false);
        m10596(false);
        try {
            unregisterReceiver(this.f17700);
        } catch (Throwable unused5) {
        }
        try {
            this.f17667.shutdownNow();
        } catch (Throwable unused6) {
        }
        stopForeground(true);
        try {
            this.f17649.execute(new c90(new v80(this, f17631.get(), i2), "Process exit check"));
        } catch (RuntimeException unused7) {
        }
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onLowMemory() {
        m10614("low_memory", "active=" + this.f17641.size());
        super.onLowMemory();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        Executor executor;
        ox0 ox0Var;
        String action = intent == null ? null : intent.getAction();
        this.f17701 = ("com.turbr00t.idm:action_get_state".equals(action) || "com.turbr00t.idm:action_main_app_stopped".equals(action) || "com.turbr00t.idm:action_refresh_settings".equals(action) || "com.turbr00t.idm:action_overlay_refresh_settings".equals(action) || "com.turbr00t.idm:action_refresh_credentials".equals(action) || "com.turbr00t.idm:action_refresh_website_limit".equals(action) || "com.turbr00t.idm:action_refresh_domain_part_limit".equals(action)) && (i3 == 1 || this.f17701);
        f17631.incrementAndGet();
        this.f17689.incrementAndGet();
        long incrementAndGet = this.f17681.incrementAndGet();
        this.f17704 = i3;
        boolean z = !this.f17690;
        StringBuilder sb = new StringBuilder("startId=");
        sb.append(i3);
        sb.append(" flags=");
        sb.append(i2);
        sb.append(" nullIntent=");
        sb.append(intent == null);
        m10614("service_start", sb.toString());
        try {
            this.f17668.removeCallbacksAndMessages(null);
            if (!this.f17645.get()) {
                if (intent != null && "com.turbr00t.idm:action_refresh_settings".equals(intent.getAction()) && intent.hasExtra("partial_items") && (ox0Var = d43.f4089) != null) {
                    try {
                        for (Map.Entry entry : ((HashMap) intent.getSerializableExtra("partial_items")).entrySet()) {
                            if ("app_icon".equals(entry.getKey())) {
                                ox0Var.f11185 = d43.m4499(ox0Var.f11185, entry.getValue());
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                this.f17654.set(false);
                if (!this.f17676.get()) {
                    m10654(true, false);
                }
                if (intent == null || !"com.turbr00t.idm:action_torrent_apply_change".equals(intent.getAction())) {
                    executor = this.f17649;
                } else {
                    String stringExtra = intent.getStringExtra("extra_download_info_uuid");
                    final String upperCase = stringExtra == null ? "" : stringExtra.toUpperCase(Locale.ROOT);
                    final int i4 = intent.hasExtra("torrent_sequential") ? 0 : intent.hasExtra("torrent_trackers") ? 2 : 1;
                    executor = new Executor() { // from class: i.d90
                        @Override // java.util.concurrent.Executor
                        public final void execute(Runnable runnable) {
                            DownloadService downloadService = this;
                            String str = upperCase;
                            int i5 = i4;
                            synchronized (downloadService.f17653) {
                                ArrayDeque arrayDeque = (ArrayDeque) downloadService.f17653.get(str);
                                if (arrayDeque != null) {
                                    Iterator it = arrayDeque.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            arrayDeque.add(new aa0(runnable, i5));
                                            break;
                                        }
                                        aa0 aa0Var = (aa0) it.next();
                                        if (aa0Var.f2611 == i5) {
                                            aa0Var.f2610 = runnable;
                                            downloadService.f17658.decrementAndGet();
                                            break;
                                        }
                                    }
                                } else {
                                    ArrayDeque arrayDeque2 = new ArrayDeque();
                                    arrayDeque2.add(new aa0(runnable, i5));
                                    downloadService.f17653.put(str, arrayDeque2);
                                    z4 z4Var = new z4(22, downloadService, str);
                                    try {
                                        downloadService.f17652.execute(z4Var);
                                    } catch (Throwable th) {
                                        ThreadPoolExecutor threadPoolExecutor = downloadService.f17652;
                                        if (threadPoolExecutor != null) {
                                            threadPoolExecutor.remove(z4Var);
                                        }
                                        downloadService.f17653.remove(str);
                                        throw th;
                                    }
                                }
                            }
                        }
                    };
                }
                m10612(new m90(this, intent, incrementAndGet, z), executor);
            }
            return m10600();
        } catch (Throwable th) {
            m10615("command_submit_failed", th);
            return m10600();
        }
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        m10614("task_removed", "active=" + this.f17641.size() + " queued=" + this.f17643.m10272());
        super.onTaskRemoved(intent);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        StringBuilder m10439 = zw1.m10439(i2, "level=", " active=");
        m10439.append(this.f17641.size());
        m10439.append(" queued=");
        m10439.append(this.f17643.m10272());
        m10614("trim_memory", m10439.toString());
        super.onTrimMemory(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01f4  */
    /* renamed from: ۥۡۤۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10587() {
        CharSequence string;
        Bundle bundle;
        Bundle bundle2;
        CharSequence notificationText;
        iq1 iq1Var;
        if (!rz0.m9072(getApplicationContext())) {
            stopForeground(true);
            this.f17676.set(false);
            return;
        }
        Context applicationContext = getApplicationContext();
        rz0.m9022(this);
        kq1 kq1Var = new kq1(applicationContext, "idm_plus_download_service_notification");
        kq1Var.f8530.icon = t8.m9246(getApplicationContext());
        kq1Var.f8530.when = System.currentTimeMillis();
        if (d43.m4567(getApplicationContext()).f11371) {
            kq1Var.f8512 = -1;
        }
        if (d43.m4567(getApplicationContext()).f11031 && !d43.m4567(getApplicationContext()).f11027 && d43.m4567(getApplicationContext()).f11029 && this.f17663 != null) {
            boolean isFinished = this.f17663.isFinished();
            DownloadInfo downloadInfo = this.f17663;
            if (isFinished) {
                kq1Var.m6570(downloadInfo.getName());
                if (d43.m4567(getApplicationContext()).f11038) {
                    int progressPercentage = this.f17663.getProgressPercentage();
                    kq1Var.f8513 = 100;
                    kq1Var.f8514 = progressPercentage;
                }
                notificationText = this.f17663.getNotificationText(this);
                kq1Var.f8520 = kq1.m6569(notificationText);
                iq1Var = new mq1();
            } else {
                boolean isPaused = downloadInfo.isPaused();
                DownloadInfo downloadInfo2 = this.f17663;
                if (isPaused) {
                    kq1Var.m6570(downloadInfo2.getName());
                    if (d43.m4567(getApplicationContext()).f11038) {
                        int progressPercentage2 = this.f17663.getProgressPercentage();
                        kq1Var.f8513 = 100;
                        kq1Var.f8514 = progressPercentage2;
                    }
                    notificationText = this.f17663.getNotificationText(this);
                    kq1Var.f8520 = kq1.m6569(notificationText);
                    iq1Var = new mq1();
                } else {
                    if (!downloadInfo2.isDeleted()) {
                        string = TextUtils.concat(getString(R.string.idle), ": ", this.f17663.getName());
                        kq1Var.m6570(string);
                        kq1Var.m6572();
                        eq1 eq1Var = new eq1(R.drawable.ic_action_ic_close, getString(R.string.exit).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 3, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_exit_service"), 201326592));
                        eq1 eq1Var2 = new eq1(R.drawable.ic_action_ic_start, getString(R.string.start_all).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 4, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_start_all"), 201326592));
                        eq1 eq1Var3 = new eq1(R.drawable.ic_action_ic_stop, getString(R.string.stop_all).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 5, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_stop_all_notification"), 201326592));
                        bundle = eq1Var.f5188;
                        if (bundle != null) {
                            bundle.putBoolean("pause", true);
                        }
                        bundle2 = eq1Var3.f5188;
                        if (bundle2 != null) {
                            bundle2.putBoolean("pause", true);
                        }
                        kq1Var.m6576(eq1Var);
                        kq1Var.m6576(eq1Var2);
                        kq1Var.m6576(eq1Var3);
                        kq1Var.f8524 = PendingIntent.getActivity(getApplicationContext(), 0, new Intent(getApplicationContext(), (Class<?>) MainActivity.class).setAction(Long.toString(System.currentTimeMillis())), 201326592);
                        if (Build.VERSION.SDK_INT >= 31) {
                            kq1Var.f8531 = 1;
                        }
                        startForeground(1, kq1Var.m6578());
                        this.f17676.set(true);
                    }
                    this.f17663 = null;
                }
            }
            iq1Var.f7400 = kq1.m6569(notificationText);
            kq1Var.m6573(iq1Var);
            kq1Var.m6572();
            eq1 eq1Var4 = new eq1(R.drawable.ic_action_ic_close, getString(R.string.exit).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 3, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_exit_service"), 201326592));
            eq1 eq1Var22 = new eq1(R.drawable.ic_action_ic_start, getString(R.string.start_all).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 4, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_start_all"), 201326592));
            eq1 eq1Var32 = new eq1(R.drawable.ic_action_ic_stop, getString(R.string.stop_all).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 5, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_stop_all_notification"), 201326592));
            bundle = eq1Var4.f5188;
            if (bundle != null) {
            }
            bundle2 = eq1Var32.f5188;
            if (bundle2 != null) {
            }
            kq1Var.m6576(eq1Var4);
            kq1Var.m6576(eq1Var22);
            kq1Var.m6576(eq1Var32);
            kq1Var.f8524 = PendingIntent.getActivity(getApplicationContext(), 0, new Intent(getApplicationContext(), (Class<?>) MainActivity.class).setAction(Long.toString(System.currentTimeMillis())), 201326592);
            if (Build.VERSION.SDK_INT >= 31) {
            }
            startForeground(1, kq1Var.m6578());
            this.f17676.set(true);
        }
        string = getString(R.string.idle);
        kq1Var.m6570(string);
        kq1Var.m6572();
        eq1 eq1Var42 = new eq1(R.drawable.ic_action_ic_close, getString(R.string.exit).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 3, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_exit_service"), 201326592));
        eq1 eq1Var222 = new eq1(R.drawable.ic_action_ic_start, getString(R.string.start_all).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 4, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_start_all"), 201326592));
        eq1 eq1Var322 = new eq1(R.drawable.ic_action_ic_stop, getString(R.string.stop_all).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 5, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_stop_all_notification"), 201326592));
        bundle = eq1Var42.f5188;
        if (bundle != null) {
        }
        bundle2 = eq1Var322.f5188;
        if (bundle2 != null) {
        }
        kq1Var.m6576(eq1Var42);
        kq1Var.m6576(eq1Var222);
        kq1Var.m6576(eq1Var322);
        kq1Var.f8524 = PendingIntent.getActivity(getApplicationContext(), 0, new Intent(getApplicationContext(), (Class<?>) MainActivity.class).setAction(Long.toString(System.currentTimeMillis())), 201326592);
        if (Build.VERSION.SDK_INT >= 31) {
        }
        startForeground(1, kq1Var.m6578());
        this.f17676.set(true);
    }

    /* renamed from: ۥۡۧۗ, reason: contains not printable characters */
    public final void m10588(String str, String str2) {
        Long l = (Long) this.f17686.remove(str);
        try {
            ((SQLiteDatabase) m10681().f9939).delete("download_service_work", "tag = ?", new String[]{mz.m7346(str)});
            m10614("work_released", "reason=".concat(str2));
        } catch (RuntimeException e) {
            m10635(Collections.singletonMap(str, Long.valueOf(l == null ? 0L : l.longValue())));
            m10615("work_release_failed", e);
        }
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public final void m10589(long j, String str, String str2) {
        try {
            m10681().m7364(j, str);
            m10614("work_released", "reason=".concat(str2));
        } catch (RuntimeException e) {
            m10635(Collections.singletonMap(str, Long.valueOf(j)));
            m10615("work_release_failed", e);
        }
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public final boolean m10590(String str) {
        try {
            Cursor rawQuery = ((SQLiteDatabase) m10681().f9939).rawQuery("SELECT state FROM downloads WHERE tag = ?", new String[]{mz.m7346(str)});
            try {
                if (!rawQuery.moveToFirst()) {
                    rawQuery.close();
                    return true;
                }
                int i2 = rawQuery.getInt(0);
                boolean z = i2 == 113 || i2 == 107;
                rawQuery.close();
                return z;
            } finally {
            }
        } catch (RuntimeException e) {
            m10615("work_state_unread", e);
            return true;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:14|(10:43|44|(1:46)|17|(1:19)|20|21|22|23|(3:25|(2:27|28)|29)(2:35|(3:37|28|29)(2:38|29)))|16|17|(0)|20|21|22|23|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(12:68|(12:99|100|(1:102)|71|(1:73)|74|75|76|(5:90|91|92|79|(1:81)(2:(1:86)|89))|78|79|(0)(0))|70|71|(0)|74|75|76|(0)|78|79|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01b9, code lost:
    
        if (r6.getName().equals(r14.getName()) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02a2, code lost:
    
        if (i.zw1.m10435(r13, false) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02bd, code lost:
    
        if (i.d43.m4567(getApplicationContext()).f11031 != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0345, code lost:
    
        if (r0 != null) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x03fe, code lost:
    
        com.arthenica.ffmpegkit.FFmpegKitConfig.nativeFFmpegCancel(r0.f13708);
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x03fc, code lost:
    
        if (r0 != null) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ae, code lost:
    
        if (r6.getName().equals(r14.getName()) == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0219, code lost:
    
        if (i.zw1.m10435(r13, false) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x02a4, code lost:
    
        r0 = m10609(r3, r4, r6, r7);
        r2 = r3.get();
        r3 = r7.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x02cc, code lost:
    
        i.rz0.m8931(r13, r0, r4, r6, r5, r2, r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0229, code lost:
    
        if (i.d43.m4567(getApplicationContext()).f11031 != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02bf, code lost:
    
        r0 = m10609(r3, r4, r6, r7);
        r2 = r3.get();
        r3 = r7.get();
        r5 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10591(DownloadInfo downloadInfo, boolean z, boolean z2, boolean z3, kr2 kr2Var) {
        int i2;
        i.t0 t0Var;
        Object[] objArr;
        AtomicBoolean atomicBoolean;
        StringBuilder sb;
        StringBuilder sb2;
        AtomicInteger atomicInteger;
        Object[] objArr2;
        boolean z4;
        String str;
        int i3;
        m10691(downloadInfo.getUUID());
        synchronized (this.f17692) {
            t80.m9252().m9257().m7427(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarStyle, downloadInfo.getUUID());
            m10588(downloadInfo.getUUID(), "delete");
        }
        boolean z5 = true;
        boolean z6 = true;
        if (this.f17641.containsKey(downloadInfo.getUUID())) {
            ((ym) this.f17641.get(downloadInfo.getUUID())).mo5746();
            ((ym) this.f17641.get(downloadInfo.getUUID())).mo5748().setDeleting(true);
        }
        boolean m10251 = this.f17643.m10251(downloadInfo.getUUID());
        if (downloadInfo.isSystemDownload()) {
            m10592(downloadInfo);
        }
        DownloadInfo m7722 = ((om2) t80.m9252().m9257().f9939).m7722(downloadInfo.getHash(), downloadInfo.getUUID());
        downloadInfo.resetRetries();
        if (m10251) {
            this.f17643.m10255(downloadInfo.getUUID());
            if (m7722 != null) {
                try {
                    if (!m7722.getDir().equals(downloadInfo.getDir())) {
                    }
                } catch (Exception unused) {
                }
                t80.m9252().m9258(downloadInfo.getUUID());
                downloadInfo.setState(107);
                if (z3) {
                    m10657(downloadInfo);
                }
                m10575(this, downloadInfo);
                this.f17642.remove(downloadInfo.getUUID());
                AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                StringBuilder sb3 = new StringBuilder();
                StringBuilder sb4 = new StringBuilder();
                AtomicInteger atomicInteger2 = new AtomicInteger(0);
                if (!this.f17640.get()) {
                    if (!zw1.m10435(this, false)) {
                        String m10609 = m10609(atomicBoolean2, sb3, sb4, atomicInteger2);
                        boolean z7 = atomicBoolean2.get();
                        int i4 = atomicInteger2.get();
                        z4 = z7;
                        str = m10609;
                        i3 = i4;
                        rz0.m8931(this, str, sb3, sb4, z6, z4, i3, true);
                    }
                    this.f17648.m4069(downloadInfo.getUUID());
                } else if (d43.m4567(getApplicationContext()).f11031) {
                    String m106092 = m10609(atomicBoolean2, sb3, sb4, atomicInteger2);
                    boolean z8 = atomicBoolean2.get();
                    int i5 = atomicInteger2.get();
                    z4 = z8;
                    str = m106092;
                    i3 = i5;
                    z6 = false;
                    rz0.m8931(this, str, sb3, sb4, z6, z4, i3, true);
                    this.f17648.m4069(downloadInfo.getUUID());
                } else {
                    rz0.m9051(getApplicationContext(), downloadInfo);
                    this.f17648.m4069(downloadInfo.getUUID());
                }
            }
            d43.m4405(getApplicationContext(), downloadInfo, z);
            t80.m9252().m9258(downloadInfo.getUUID());
            downloadInfo.setState(107);
            if (z3) {
            }
            m10575(this, downloadInfo);
            this.f17642.remove(downloadInfo.getUUID());
            AtomicBoolean atomicBoolean22 = new AtomicBoolean(false);
            StringBuilder sb32 = new StringBuilder();
            StringBuilder sb42 = new StringBuilder();
            AtomicInteger atomicInteger22 = new AtomicInteger(0);
            if (!this.f17640.get()) {
            }
        } else if (!downloadInfo.isTorrent()) {
            boolean m9273 = t80.m9252().m9273(downloadInfo.getUUID());
            ConcurrentHashMap concurrentHashMap = this.f17641;
            if (m9273) {
                if (concurrentHashMap.containsKey(downloadInfo.getUUID())) {
                    ((ym) this.f17641.get(downloadInfo.getUUID())).mo5748().setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarStyle);
                }
                downloadInfo.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarStyle);
                if (z3) {
                    m10657(downloadInfo);
                }
                t80 m9252 = t80.m9252();
                String uuid = downloadInfo.getUUID();
                if (((ConcurrentHashMap) m9252.f13865).containsKey(uuid)) {
                    qc0 qc0Var = (qc0) ((ConcurrentHashMap) m9252.f13865).get(uuid);
                    if (qc0Var != null) {
                        if (z) {
                            qc0Var.f12182 = true;
                        }
                        if (qc0Var.m8423() && qc0Var.f12190 != 158) {
                            qc0Var.f12210.set(true);
                            qc0Var.f12214.set(true);
                            kb kbVar = qc0Var.f12217;
                            kbVar.f8319 = true;
                            t0Var = kbVar.f8318;
                        } else if (qc0.m8402(qc0Var.f12190)) {
                            qc0Var.f12210.set(true);
                            qc0Var.f12214.set(true);
                        } else {
                            qc0Var.f12214.set(true);
                            try {
                                synchronized (qc0Var.f12205) {
                                    qc0Var.f12205.notifyAll();
                                }
                            } catch (Exception unused2) {
                            }
                            qc0Var.f12181 = 0L;
                            qc0Var.f12188 = 0L;
                            qc0Var.f12194.setDownloadInCurrentSession(0L);
                            qc0Var.f12185 = null;
                            qc0Var.f12186 = false;
                            qc0Var.f12183.set(false);
                            qc0Var.f12221.set(false);
                            qc0Var.f12184 = false;
                            qc0Var.f12225 = false;
                            pu puVar = qc0Var.f12195;
                            if (puVar != null) {
                                puVar.m8258();
                            }
                            for (pa0 pa0Var : qc0Var.f12192) {
                                pa0Var.f11604.set(107);
                                xm xmVar = pa0Var.f11602;
                                if (xmVar != null) {
                                    try {
                                        xmVar.cancel();
                                    } catch (Throwable unused3) {
                                    }
                                    pa0Var.f11602 = null;
                                }
                                Future future = pa0Var.f11599;
                                if (future != null) {
                                    try {
                                        future.cancel(true);
                                    } catch (Throwable unused4) {
                                    }
                                    pa0Var.f11599 = null;
                                }
                                d43.m4387(pa0Var.f11603);
                            }
                            synchronized (qc0Var.f12209) {
                                i2 = qc0Var.f12190;
                            }
                            if (i2 == 104) {
                                if (qc0Var.f12211) {
                                    qc0Var.m8408((ExecutorService) qc0Var.f12178.get(), new mc0(qc0Var, z5 ? 1 : 0));
                                }
                            } else if (qc0.m8402(i2)) {
                                qc0Var.f12210.set(true);
                                if (qc0Var.m8423() && i2 != 158) {
                                    kb kbVar2 = qc0Var.f12217;
                                    kbVar2.f8319 = true;
                                    t0Var = kbVar2.f8318;
                                }
                            } else if (i2 != 131) {
                                qc0Var.m8444();
                            }
                        }
                    }
                    if (qc0Var != null && (!qc0Var.f12210.get() || qc0Var.f12196)) {
                        ((ConcurrentHashMap) m9252.f13865).remove(uuid, qc0Var);
                    }
                }
            } else {
                concurrentHashMap.remove(downloadInfo.getUUID());
                try {
                    d43.m4405(getApplicationContext(), downloadInfo, z);
                } catch (Exception unused5) {
                }
                t80.m9252().m9258(downloadInfo.getUUID());
                downloadInfo.setState(107);
                this.f17648.m4069(downloadInfo.getUUID());
                if (z3) {
                    m10657(downloadInfo);
                }
                m10575(this, downloadInfo);
                if (this.f17642.containsKey(downloadInfo.getUUID())) {
                    try {
                        this.f17642.remove(downloadInfo.getUUID());
                    } catch (Exception unused6) {
                    }
                    objArr = true;
                    atomicBoolean = new AtomicBoolean(false);
                    sb = new StringBuilder();
                    sb2 = new StringBuilder();
                    atomicInteger = new AtomicInteger(0);
                    if (this.f17640.get()) {
                        if (objArr != false) {
                        }
                        rz0.m9051(getApplicationContext(), downloadInfo);
                    }
                }
                objArr = false;
                atomicBoolean = new AtomicBoolean(false);
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                atomicInteger = new AtomicInteger(0);
                if (this.f17640.get()) {
                }
            }
        } else if (kr2Var == null || !kr2Var.m6618(downloadInfo.getUUID(), downloadInfo.getHash())) {
            this.f17641.remove(downloadInfo.getUUID());
            if (m7722 != null) {
                try {
                    if (!m7722.getDir().equals(downloadInfo.getDir())) {
                    }
                } catch (Exception unused7) {
                }
                t80.m9252().m9258(downloadInfo.getUUID());
                downloadInfo.setState(107);
                this.f17648.m4069(downloadInfo.getUUID());
                if (z3) {
                    m10657(downloadInfo);
                }
                m10575(this, downloadInfo);
                if (this.f17642.containsKey(downloadInfo.getUUID())) {
                    try {
                        this.f17642.remove(downloadInfo.getUUID());
                    } catch (Exception unused8) {
                    }
                    objArr2 = true;
                    atomicBoolean = new AtomicBoolean(false);
                    sb = new StringBuilder();
                    sb2 = new StringBuilder();
                    atomicInteger = new AtomicInteger(0);
                    if (!this.f17640.get()) {
                        if (objArr2 != false) {
                        }
                        rz0.m9051(getApplicationContext(), downloadInfo);
                    }
                }
                objArr2 = false;
                atomicBoolean = new AtomicBoolean(false);
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                atomicInteger = new AtomicInteger(0);
                if (!this.f17640.get()) {
                }
            }
            d43.m4405(getApplicationContext(), downloadInfo, z);
            t80.m9252().m9258(downloadInfo.getUUID());
            downloadInfo.setState(107);
            this.f17648.m4069(downloadInfo.getUUID());
            if (z3) {
            }
            m10575(this, downloadInfo);
            if (this.f17642.containsKey(downloadInfo.getUUID())) {
            }
            objArr2 = false;
            atomicBoolean = new AtomicBoolean(false);
            sb = new StringBuilder();
            sb2 = new StringBuilder();
            atomicInteger = new AtomicInteger(0);
            if (!this.f17640.get()) {
            }
        } else {
            if (this.f17641.containsKey(downloadInfo.getUUID())) {
                ((ym) this.f17641.get(downloadInfo.getUUID())).mo5748().setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarStyle);
            }
            downloadInfo.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarStyle);
            if (z3) {
                m10657(downloadInfo);
            }
            p7 p7Var = kr2Var.f8542;
            String hash = downloadInfo.getHash();
            if (kr2Var.m6605(hash, z)) {
                try {
                    kr2Var.m6608(downloadInfo, z);
                } finally {
                    p7Var.m8084(hash);
                }
            }
        }
        if (z2) {
            m10643();
        }
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final boolean m10592(DownloadInfo downloadInfo) {
        synchronized (f17633) {
            long systemDownloadId = downloadInfo.getSystemDownloadId();
            if (systemDownloadId < 0) {
                return false;
            }
            m10650(systemDownloadId, downloadInfo, true);
            return true;
        }
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final void m10593(DownloadInfo downloadInfo) {
        rz0.m9051(getApplicationContext(), downloadInfo);
        if (!this.f17645.get()) {
            this.f17648.m4069(downloadInfo.getUUID());
        }
        m10575(this, downloadInfo);
        this.f17642.remove(downloadInfo.getUUID());
        m10643();
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final v90 m10594() {
        v90 v90Var = (v90) this.f17685.get();
        return v90Var == null ? new v90(this.f17681.incrementAndGet(), 0L, false) : v90Var;
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public final void m10595(DownloadInfo downloadInfo) {
        if (this.f17645.get()) {
            return;
        }
        synchronized (this.f17692) {
            if (downloadInfo != null) {
                if (!this.f17641.containsKey(downloadInfo.getUUID()) && !this.f17643.m10251(downloadInfo.getUUID()) && m10597(downloadInfo, 2, 0, false)) {
                    m10598(true);
                    m10654(false, false);
                    z90 z90Var = new z90(this, downloadInfo, getApplicationContext());
                    this.f17641.put(downloadInfo.getUUID(), z90Var);
                    this.f17642.put(downloadInfo.getUUID(), z90Var);
                    if (this.f17641.get(downloadInfo.getUUID()) == z90Var) {
                        rd0 rd0Var = new rd0(downloadInfo.clone(false), false);
                        m10579(z90Var, rd0Var);
                        try {
                            t80.m9252().m9261(this, rd0Var, downloadInfo.getUUID(), z90Var);
                        } catch (Exception e) {
                            m10613(downloadInfo, z90Var, e);
                            m10643();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final void m10596(boolean z) {
        try {
            if (!z) {
                WifiManager.WifiLock wifiLock = this.f17660;
                if (wifiLock == null || !wifiLock.isHeld()) {
                    return;
                }
                this.f17660.release();
                return;
            }
            if (d43.m4567(getApplicationContext()).f11059 || this.f17640.get()) {
                WifiManager.WifiLock wifiLock2 = this.f17660;
                if (wifiLock2 == null || !wifiLock2.isHeld()) {
                    WifiManager.WifiLock wifiLock3 = this.f17660;
                    if (wifiLock3 == null) {
                        wifiLock3 = ((WifiManager) getApplicationContext().getSystemService("wifi")).createWifiLock(3, "1DMP");
                        this.f17660 = wifiLock3;
                    }
                    wifiLock3.acquire();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final boolean m10597(DownloadInfo downloadInfo, int i2, int i3, boolean z) {
        AtomicBoolean atomicBoolean = this.f17676;
        String uuid = downloadInfo.getUUID();
        if (m10684(uuid)) {
            m10614("work_superseded", "reason=pause_all id=" + downloadInfo.getId());
        } else {
            try {
                fq m8112 = m10680().m8112(null);
                long m10682 = m10682(uuid);
                this.f17686.put(uuid, Long.valueOf(m10681().m7357(uuid, i2, i3, z, downloadInfo.isFromScheduler() ? this.f17675.get() : 0L, (z && m10578((ym) this.f17641.get(uuid)) == m10682) ? 0L : m10682, m8112.f5708)));
                m10687(m8112, uuid);
                this.f17689.incrementAndGet();
                m10614("work_accepted", "id=" + downloadInfo.getId() + " operation=" + i2 + " queued=" + z + " scheduler=" + downloadInfo.isFromScheduler() + " provider=" + downloadInfo.isSystemDownload());
                if (!atomicBoolean.get()) {
                    m10654(true, true);
                }
                if (atomicBoolean.get()) {
                    return true;
                }
                m10614("work_deferred", "reason=foreground_unavailable id=" + downloadInfo.getId());
            } catch (IOException | RuntimeException e) {
                m10615("work_accept_failed", e);
                m10657(downloadInfo.setState(130).setExtraMessage(getString(R.string.io_error)));
            }
        }
        return false;
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final void m10598(boolean z) {
        try {
            if (!z) {
                PowerManager.WakeLock wakeLock = this.f17657;
                if (wakeLock == null || !wakeLock.isHeld()) {
                    return;
                }
                this.f17657.release();
                return;
            }
            if (d43.m4567(getApplicationContext()).f11060 || this.f17640.get()) {
                PowerManager.WakeLock wakeLock2 = this.f17657;
                if (wakeLock2 == null || !wakeLock2.isHeld()) {
                    PowerManager.WakeLock wakeLock3 = this.f17657;
                    if (wakeLock3 == null) {
                        wakeLock3 = ((PowerManager) getApplicationContext().getSystemService("power")).newWakeLock(1, "idmp:wakelock");
                        this.f17657 = wakeLock3;
                    }
                    wakeLock3.acquire();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final long[] m10599(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3;
        int i2;
        long[] jArr = new long[arrayList.size()];
        if (!arrayList.isEmpty()) {
            AtomicBoolean atomicBoolean = this.f17676;
            if (!atomicBoolean.get()) {
                m10654(true, true);
            }
            boolean z = atomicBoolean.get();
            boolean z2 = !z;
            try {
                fq m8112 = m10680().m8112(null);
                yy m7358 = m10681().m7358(arrayList2, m8112.f5708);
                RuntimeException runtimeException = (RuntimeException) m7358.f17018;
                if (runtimeException != null) {
                    m10615("work_accept_failed", runtimeException);
                }
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j = ((long[]) m7358.f17017)[i3];
                    arrayList3 = arrayList;
                    try {
                        DownloadInfo downloadInfo = (DownloadInfo) arrayList3.get(i3);
                        if (j == 0 || j == -1) {
                            i2++;
                            m10657(downloadInfo.setState(130).setExtraMessage(getString(R.string.io_error)));
                        } else {
                            this.f17686.put(downloadInfo.getUUID(), Long.valueOf(j));
                            m10687(m8112, downloadInfo.getUUID());
                            if (z) {
                                jArr[i3] = j;
                            }
                        }
                    } catch (IOException | RuntimeException e) {
                        e = e;
                        m10615("work_accept_failed", e);
                        i2 = arrayList3.size();
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            m10657(((DownloadInfo) it.next()).setState(130).setExtraMessage(getString(R.string.io_error)));
                        }
                        this.f17689.incrementAndGet();
                        m10614("work_accepted", "count=" + (arrayList3.size() - i2) + " failed=" + i2 + " deferred=" + z2);
                        return jArr;
                    }
                }
                arrayList3 = arrayList;
            } catch (IOException | RuntimeException e2) {
                e = e2;
                arrayList3 = arrayList;
            }
            this.f17689.incrementAndGet();
            m10614("work_accepted", "count=" + (arrayList3.size() - i2) + " failed=" + i2 + " deferred=" + z2);
        }
        return jArr;
    }

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public final int m10600() {
        return (!this.f17690 || m10620() || d43.m4567(getApplicationContext()).f11008) ? 1 : 2;
    }

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public final int m10601() {
        int i2 = 0;
        try {
            Iterator it = this.f17641.values().iterator();
            while (it.hasNext()) {
                if (m10565(((ym) it.next()).mo5748())) {
                    i2++;
                }
            }
        } catch (Throwable unused) {
        }
        return i2;
    }

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public final void m10602(ArrayList arrayList, String str, boolean z, boolean z2, List list) {
        try {
            if (d43.m4749(str)) {
                return;
            }
            if (z || z2) {
                Iterator it = this.f17641.values().iterator();
                while (it.hasNext()) {
                    m10549(arrayList, ((ym) it.next()).mo5748(), str, z, z2);
                }
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    m10549(arrayList, (DownloadInfo) it2.next(), str, z, z2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public final q80 m10603(long j) {
        int i2;
        String string;
        q80 q80Var;
        int i3;
        int m10551 = m10551(j);
        if (m10551 == 110) {
            i2 = R.string.invalid_login_credentials_missing_browser_cookies;
        } else if (m10551 == 115) {
            i2 = R.string.resume_not_supported_server;
        } else if (m10551 == 125) {
            i2 = R.string.proxy_requires_auth;
        } else {
            if (m10551 != 127) {
                switch (m10551) {
                    case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBarOverlay /* 118 */:
                        i2 = R.string.not_enough_space;
                        break;
                    case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionModeOverlay /* 119 */:
                        i2 = R.string.write_permission_denied;
                        break;
                    case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor /* 120 */:
                        i2 = R.string.err_location_not_found;
                        break;
                    case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor /* 121 */:
                        i2 = R.string.file_not_found_server;
                        break;
                    case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMajor /* 122 */:
                        i2 = R.string.access_forbidden_server;
                        break;
                    default:
                        string = getString(R.string.unsupported_response_code) + ": " + j;
                        break;
                }
                q80Var = new q80(m10551, string);
                i3 = (int) j;
                if (j >= 400 && j <= 599) {
                    q80Var.f12083 = i3;
                }
                return q80Var;
            }
            i2 = R.string.download_link_expired;
        }
        string = getString(i2);
        q80Var = new q80(m10551, string);
        i3 = (int) j;
        if (j >= 400) {
            q80Var.f12083 = i3;
        }
        return q80Var;
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final void m10604(long j) {
        if (this.f17645.get() && j == f17631.get()) {
            v80 v80Var = new v80(this, j, 2);
            long m10581 = m10581();
            Handler handler = this.f17668;
            if (m10581 <= 0) {
                AtomicLong atomicLong = d43.f4208;
                if (atomicLong.get() > 0) {
                    long currentTimeMillis = System.currentTimeMillis() - atomicLong.get();
                    if (currentTimeMillis < 3000) {
                        m10581 = 3000 - currentTimeMillis;
                    }
                }
                v80Var.run();
                return;
            }
            v80Var = new v80(this, j, 3);
            handler.postDelayed(v80Var, m10581);
        }
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public final void m10605(boolean z) {
        AtomicReference atomicReference = this.f17678;
        da0 da0Var = (da0) atomicReference.get();
        if (da0Var != null) {
            if (z || this.f17641.isEmpty() || SystemClock.elapsedRealtime() >= da0Var.f4303) {
                while (!atomicReference.compareAndSet(da0Var, null)) {
                    if (atomicReference.get() != da0Var) {
                        return;
                    }
                }
                if (da0Var.f4302 != this.f17673.get() || this.f17645.get()) {
                    return;
                }
                m10686(da0Var.f4301);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:5|6|(4:7|8|9|(5:11|12|13|(1:58)(4:15|16|(1:18)(2:51|(1:53)(2:54|(1:56)(1:57)))|(1:50)(5:20|21|(3:45|(1:47)(1:49)|48)(1:27)|28|(1:44)(3:30|31|(3:36|37|38)(3:40|41|42))))|39)(1:65))|66|(2:68|(1:70)(1:98))(2:99|(1:101)(12:102|72|(1:74)|75|76|77|(1:79)(1:96)|80|(3:86|(1:94)(2:89|(1:91))|92)|95|62|63))|71|72|(0)|75|76|77|(0)(0)|80|(5:82|86|(0)|94|92)|95|62|63) */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0132 A[Catch: all -> 0x0196, TryCatch #0 {all -> 0x0196, blocks: (B:77:0x0110, B:79:0x0132, B:80:0x0168, B:86:0x0175, B:91:0x0182, B:92:0x0193, B:94:0x018c, B:96:0x015c), top: B:76:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015c A[Catch: all -> 0x0196, TryCatch #0 {all -> 0x0196, blocks: (B:77:0x0110, B:79:0x0132, B:80:0x0168, B:86:0x0175, B:91:0x0182, B:92:0x0193, B:94:0x018c, B:96:0x015c), top: B:76:0x0110 }] */
    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float m10606(StringBuilder sb) {
        float f;
        float f2;
        float f3;
        long j;
        float f4;
        int i2;
        long j2;
        String str;
        String string;
        ConcurrentHashMap concurrentHashMap = this.f17642;
        sb.setLength(0);
        if (concurrentHashMap.size() > 0) {
            Iterator it = concurrentHashMap.values().iterator();
            float f5 = 0.0f;
            f = 0.0f;
            int i3 = 0;
            int i4 = 0;
            boolean z = false;
            long j3 = 0;
            long j4 = 0;
            long j5 = 0;
            long j6 = 0;
            long j7 = 0;
            long j8 = 0;
            while (true) {
                try {
                    f2 = 100.0f;
                    if (!it.hasNext()) {
                        break;
                    }
                    try {
                        Object next = it.next();
                        if (next != null) {
                            DownloadInfo mo5748 = next instanceof ym ? ((ym) next).mo5748() : next instanceof DownloadInfo ? (DownloadInfo) next : next instanceof yq2 ? ((yq2) next).f16933 : null;
                            if (mo5748 != null) {
                                if (!mo5748.isM3u8() || mo5748.isFinished() || mo5748.isMergeStateAny(true, true)) {
                                    j4 += mo5748.getLength() > 0 ? mo5748.getLength() : mo5748.getFinished();
                                    j3 += mo5748.getFinished();
                                } else {
                                    i3++;
                                    f5 += mo5748.getProgressFloat();
                                    j6 += mo5748.getTotalPartsCount();
                                    j5 += mo5748.getTotalPartsFinishedUpToDate();
                                }
                                i4++;
                                if (mo5748.isDownloadInProgressOrConnectingOrQueued()) {
                                    if (mo5748.isTorrent() && d43.f4106.get()) {
                                        j7 += mo5748.getTorrent().getDownSpeed();
                                        j8 += mo5748.getTorrent().getUpSpeed();
                                        z = true;
                                    } else {
                                        j7 += mo5748.getSpeed();
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                }
            }
            if (i3 <= 0) {
                j = j5;
                if (j4 <= 0) {
                    f4 = 0.0f;
                    if (f4 > 100.0f) {
                        f4 = 100.0f;
                    }
                    sb.append(getString(R.string.files));
                    sb.append(": ");
                    sb.append(i4);
                    sb.append(" | ");
                    sb.append(d43.m4503(this, f4, j3, j4, i3, j, j6));
                    sb.append(" | ");
                    if (z) {
                        j2 = j7;
                        sb.append(d43.m4674(j2, true));
                        str = "/s";
                    } else {
                        j2 = j7;
                        sb.append(d43.m4673(j7, null, 1, true, false));
                        sb.append("/s<big>↓</big> ");
                        sb.append(d43.m4673(j8, null, 1, true, false));
                        str = "/s<big>↑</big>";
                    }
                    sb.append(str);
                    if (i3 <= 0 && (j4 <= 0 || j4 != j3)) {
                        sb.append(" | ");
                        if (j2 > 0 || j4 <= 0) {
                            string = getString(R.string.unknown);
                        } else if (j4 > j3) {
                            string = d43.m4252((j4 - j3) / j2, false, false);
                        }
                        sb.append(string);
                    }
                    f3 = f4;
                    return f3 / f2;
                }
                i2 = (int) ((j3 * 100.0d) / j4);
            } else if (j4 > 0) {
                j = j5;
                i2 = (int) ((((j3 * 100.0d) / j4) + ((f5 * 100.0f) / i3)) / 2.0d);
            } else {
                j = j5;
                i2 = (int) ((f5 * 100.0f) / i3);
            }
            f4 = i2;
            if (f4 > 100.0f) {
            }
            sb.append(getString(R.string.files));
            sb.append(": ");
            sb.append(i4);
            sb.append(" | ");
            sb.append(d43.m4503(this, f4, j3, j4, i3, j, j6));
            sb.append(" | ");
            if (z) {
            }
            sb.append(str);
            if (i3 <= 0) {
                sb.append(" | ");
                if (j2 > 0) {
                }
                string = getString(R.string.unknown);
                sb.append(string);
            }
            f3 = f4;
            return f3 / f2;
        }
        f = 0.0f;
        f2 = 100.0f;
        f3 = f;
        return f3 / f2;
    }

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public final int m10607() {
        try {
            return ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo().getType();
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public final void m10608(List list) {
        List<String> arrayList;
        HashMap hashMap = new HashMap();
        if (list != null) {
            arrayList = list;
        } else {
            yy yyVar = this.f17643;
            Lock readLock = ((ReentrantReadWriteLock) yyVar.f17018).readLock();
            try {
                readLock.lock();
                arrayList = new ArrayList(((LinkedHashMap) yyVar.f17017).keySet());
            } finally {
                readLock.unlock();
            }
        }
        for (String str : arrayList) {
            Long l = (Long) this.f17686.remove(str);
            hashMap.put(str, Long.valueOf(l == null ? 0L : l.longValue()));
        }
        try {
            if (list == null) {
                ((SQLiteDatabase) m10681().f9939).delete("download_service_work", "queued = 1", null);
                return;
            }
            SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) m10681().f9939;
            if (list.isEmpty()) {
                return;
            }
            sQLiteDatabase.beginTransaction();
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    sQLiteDatabase.delete("download_service_work", "tag = ?", new String[]{mz.m7346((String) it.next())});
                }
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            } catch (Throwable th) {
                sQLiteDatabase.endTransaction();
                throw th;
            }
        } catch (RuntimeException e) {
            m10615("queue_release_failed", e);
            m10635(hashMap);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0252 A[Catch: all -> 0x041c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x041c, blocks: (B:3:0x0019, B:5:0x0021, B:6:0x005a, B:8:0x0062, B:10:0x0068, B:12:0x006e, B:14:0x0088, B:16:0x008e, B:18:0x0094, B:20:0x009a, B:22:0x00a1, B:23:0x00d7, B:24:0x00be, B:26:0x00c6, B:27:0x00cf, B:28:0x00cb, B:29:0x00d9, B:31:0x00df, B:32:0x00ea, B:34:0x00f0, B:36:0x00f6, B:38:0x00fe, B:39:0x0115, B:41:0x011d, B:45:0x012b, B:47:0x0131, B:50:0x018f, B:55:0x0148, B:56:0x015f, B:58:0x0167, B:60:0x016a, B:62:0x0170, B:63:0x0173, B:65:0x0179, B:66:0x017c, B:68:0x0182, B:70:0x01a6, B:72:0x01ae, B:74:0x01b6, B:76:0x01c2, B:78:0x01cd, B:80:0x01d3, B:85:0x0075, B:87:0x0079, B:88:0x007c, B:90:0x0080, B:94:0x01e4, B:96:0x01ee, B:103:0x0205, B:108:0x0245, B:111:0x0252, B:132:0x0344, B:136:0x0355, B:137:0x0417, B:139:0x03b5, B:140:0x03f1, B:143:0x0227, B:146:0x0234), top: B:2:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x018f A[Catch: all -> 0x041c, TryCatch #0 {all -> 0x041c, blocks: (B:3:0x0019, B:5:0x0021, B:6:0x005a, B:8:0x0062, B:10:0x0068, B:12:0x006e, B:14:0x0088, B:16:0x008e, B:18:0x0094, B:20:0x009a, B:22:0x00a1, B:23:0x00d7, B:24:0x00be, B:26:0x00c6, B:27:0x00cf, B:28:0x00cb, B:29:0x00d9, B:31:0x00df, B:32:0x00ea, B:34:0x00f0, B:36:0x00f6, B:38:0x00fe, B:39:0x0115, B:41:0x011d, B:45:0x012b, B:47:0x0131, B:50:0x018f, B:55:0x0148, B:56:0x015f, B:58:0x0167, B:60:0x016a, B:62:0x0170, B:63:0x0173, B:65:0x0179, B:66:0x017c, B:68:0x0182, B:70:0x01a6, B:72:0x01ae, B:74:0x01b6, B:76:0x01c2, B:78:0x01cd, B:80:0x01d3, B:85:0x0075, B:87:0x0079, B:88:0x007c, B:90:0x0080, B:94:0x01e4, B:96:0x01ee, B:103:0x0205, B:108:0x0245, B:111:0x0252, B:132:0x0344, B:136:0x0355, B:137:0x0417, B:139:0x03b5, B:140:0x03f1, B:143:0x0227, B:146:0x0234), top: B:2:0x0019 }] */
    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m10609(AtomicBoolean atomicBoolean, StringBuilder sb, StringBuilder sb2, AtomicInteger atomicInteger) {
        int i2;
        long j;
        StringBuilder sb3;
        long j2;
        int i3;
        StringBuilder sb4;
        StringBuilder sb5;
        int i4;
        long j3;
        long j4;
        int i5;
        boolean z;
        int i6 = 0;
        sb.setLength(0);
        atomicInteger.set(0);
        boolean z2 = d43.m4567(getApplicationContext()).f11027;
        try {
            if (this.f17642.size() > 0) {
                StringBuilder sb6 = new StringBuilder();
                StringBuilder sb7 = new StringBuilder();
                StringBuilder sb8 = new StringBuilder();
                Iterator it = this.f17642.values().iterator();
                long j5 = 0;
                long j6 = 0;
                long j7 = 0;
                long j8 = 0;
                float f = 0.0f;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                boolean z3 = false;
                long j9 = 0;
                long j10 = 0;
                while (true) {
                    i2 = i8;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (next != null) {
                        i4 = i9;
                        DownloadInfo mo5748 = next instanceof ym ? ((ym) next).mo5748() : next instanceof DownloadInfo ? (DownloadInfo) next : next instanceof yq2 ? ((yq2) next).f16933 : null;
                        if (mo5748 != null) {
                            if (!mo5748.isPausedOrPausing()) {
                                if (!mo5748.isM3u8() || mo5748.isFinished() || mo5748.isMergeStateAny(true, true)) {
                                    j9 += mo5748.getLength() > 0 ? mo5748.getLength() : mo5748.getFinished();
                                    j10 += mo5748.getFinished();
                                } else {
                                    f += mo5748.getProgressFloat();
                                    j7 += mo5748.getTotalPartsCount();
                                    j8 += mo5748.getTotalPartsFinishedUpToDate();
                                    i10++;
                                }
                                i6++;
                            }
                            if (mo5748.isInProgress()) {
                                j3 = j9;
                                atomicBoolean.set(true);
                            } else {
                                j3 = j9;
                            }
                            if (mo5748.isDownloadingOrSeeding()) {
                                if (mo5748.isTorrent() && d43.f4106.get()) {
                                    j5 += mo5748.getTorrent().getDownSpeed();
                                    j6 += mo5748.getTorrent().getUpSpeed();
                                    z3 = true;
                                } else {
                                    j5 += mo5748.getSpeed();
                                }
                            }
                            if (z2) {
                                if (mo5748.isInProgressWithoutQueued()) {
                                    i5 = i2 + 1;
                                    if (mo5748.isDownloadingOrCreatingFileMovingOrOtherTorrentProgress()) {
                                        sb6.append("\n\n");
                                        j4 = j10;
                                        sb6.append(mo5748.getName());
                                        sb6.append("\n");
                                        sb6.append(mo5748.getNotificationText(this));
                                    } else {
                                        j4 = j10;
                                        sb7.append("\n\n");
                                        sb7.append(mo5748.getName());
                                        sb7.append("\n");
                                        sb7.append(mo5748.getNotificationText(this));
                                    }
                                } else {
                                    j4 = j10;
                                    if (mo5748.isFinished()) {
                                        i11++;
                                    } else if (mo5748.isError()) {
                                        i7++;
                                    } else if (mo5748.isQueued()) {
                                        i12++;
                                    } else if (mo5748.isPausedOrPausing()) {
                                        i4++;
                                    } else {
                                        i5 = i2;
                                    }
                                    i5 = i2;
                                    z = true;
                                    if (z) {
                                        sb8.append("\n\n");
                                        sb8.append(mo5748.getName());
                                        sb8.append("\n");
                                        sb8.append(mo5748.getNotificationText(this));
                                    }
                                    i8 = i5;
                                }
                                z = false;
                                if (z) {
                                }
                                i8 = i5;
                            } else {
                                j4 = j10;
                                if (mo5748.isInProgressWithoutQueued()) {
                                    int i13 = i2 + 1;
                                    if (sb2.length() == 0 && d43.m4567(getApplicationContext()).f11029) {
                                        sb2.append(mo5748.getName());
                                        this.f17663 = mo5748;
                                    }
                                    i8 = i13;
                                } else {
                                    if (mo5748.isQueued()) {
                                        i12++;
                                    }
                                    i8 = i2;
                                }
                            }
                            j9 = j3;
                            j10 = j4;
                            i9 = i4;
                        }
                    } else {
                        i4 = i9;
                    }
                    i8 = i2;
                    i9 = i4;
                }
                int i14 = i9;
                if (this.f17641.size() == 0 && this.f17643.m10272() == 0) {
                    j6 = 0;
                    j = 0;
                } else {
                    j = j5;
                }
                if (i10 <= 0 || j9 <= 0) {
                    sb3 = sb8;
                    if (i10 <= 0) {
                        if (j9 > 0) {
                            j2 = j10;
                            i3 = (int) ((j10 * 100.0d) / j9);
                        } else {
                            j2 = j10;
                            i3 = 0;
                        }
                        if (i3 > 100) {
                            i3 = 100;
                        }
                        atomicInteger.set(i3);
                        if (z2) {
                            long j11 = j6;
                            long j12 = j9;
                            if (i2 > 1) {
                                sb2.setLength(0);
                                this.f17663 = null;
                            }
                            if (i2 + i12 <= 0) {
                                sb4 = new StringBuilder();
                                sb4.append(getString(R.string.total));
                                sb4.append(": ");
                                sb4.append(i6);
                                sb4.append(" | ");
                                sb4.append(d43.m4503(this, i3, j2, j12, i10, j8, j7));
                            } else if (z3) {
                                sb4 = new StringBuilder();
                                sb4.append(getString(R.string.total));
                                sb4.append(": ");
                                sb4.append(i6);
                                sb4.append(" | ");
                                sb4.append(d43.m4503(this, i3, j2, j12, i10, j8, j7));
                                sb4.append(" | ");
                                sb4.append((Object) Html.fromHtml(d43.m4673(j, null, 1, true, false) + "/s<big>↓</big> " + d43.m4673(j11, null, 1, true, false) + "/s<big>↑</big>"));
                            } else {
                                sb4 = new StringBuilder();
                                sb4.append(getString(R.string.total));
                                sb4.append(": ");
                                sb4.append(i6);
                                sb4.append(" | ");
                                sb4.append(d43.m4503(this, i3, j2, j12, i10, j8, j7));
                                sb4.append(" | ");
                                sb4.append(d43.m4673(j, null, 2, true, false));
                                sb4.append("/s");
                            }
                            return sb4.toString();
                        }
                        String valueOf = String.valueOf(this.f17642.size());
                        String valueOf2 = String.valueOf(i11);
                        String valueOf3 = String.valueOf(i2);
                        String valueOf4 = String.valueOf(i12);
                        String valueOf5 = String.valueOf(i14);
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(i7);
                        sb9.append(" | ");
                        StringBuilder sb10 = sb3;
                        sb9.append(d43.m4503(this, i3, j2, j9, i10, j8, j7));
                        String string = getString(R.string.detailed_notification_format, valueOf, valueOf2, valueOf3, valueOf4, valueOf5, sb9.toString());
                        try {
                            sb.append(string);
                            sb.append((CharSequence) sb6);
                            sb.append((CharSequence) sb7);
                            sb.append((CharSequence) sb10);
                            sb6.setLength(0);
                            sb10.setLength(0);
                            sb7.setLength(0);
                            if (i2 + i12 <= 0) {
                                if (sb2.length() != 0) {
                                    return string;
                                }
                                sb2.append(getString(R.string.idle));
                                return string;
                            }
                            sb2.setLength(0);
                            sb2.append(getString(R.string.downloading_files));
                            sb2.append(" - ");
                            if (z3) {
                                sb5 = new StringBuilder();
                                sb5.append(d43.m4673(j, null, 1, true, false));
                                sb5.append("/s<big>↓</big> ");
                                sb5.append(d43.m4673(j6, null, 1, true, false));
                                sb5.append("/s<big>↑</big>");
                            } else {
                                sb5 = new StringBuilder();
                                sb5.append(d43.m4673(j, null, 2, true, false));
                                sb5.append("/s");
                            }
                            sb2.append((CharSequence) Html.fromHtml(sb5.toString()));
                            return string;
                        } catch (Throwable unused) {
                            return string;
                        }
                    }
                    i3 = (int) ((f * 100.0f) / i10);
                } else {
                    sb3 = sb8;
                    i3 = (int) ((((j10 * 100.0d) / j9) + ((f * 100.0f) / i10)) / 2.0d);
                }
                j2 = j10;
                if (i3 > 100) {
                }
                atomicInteger.set(i3);
                if (z2) {
                }
            }
        } catch (Throwable unused2) {
        }
        return "";
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public final void m10610() {
        if (this.f17640.get() || this.f17661.get()) {
            try {
                if (d43.m4625(getApplicationContext(), false).isWifiOff()) {
                    rz0.m9071((WifiManager) getSystemService("wifi"), false);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x024e  */
    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10611(DownloadInfo downloadInfo, boolean z) {
        ym z90Var;
        ym ymVar;
        boolean z2;
        if (this.f17645.get()) {
            return;
        }
        m10618();
        boolean z3 = true;
        m10598(true);
        m10596(true);
        m10654(false, false);
        downloadInfo.setRetriedInSession(false);
        if (downloadInfo.isTorrent()) {
            downloadInfo.setState(102);
            m10657(downloadInfo);
            m10616();
        }
        ym ymVar2 = (ym) this.f17641.get(downloadInfo.getUUID());
        if (ymVar2 != null) {
            if (!this.f17638.containsKey(downloadInfo.getUUID())) {
                if (downloadInfo.isTorrent()) {
                    kr2 kr2Var = this.f17650;
                    if (kr2Var != null) {
                        m10663(downloadInfo, kr2Var);
                    }
                } else if (downloadInfo.isSystemDownload() || !m10563(ymVar2)) {
                    if (!t80.m9252().m9273(downloadInfo.getUUID()) && !m10577(ymVar2) && !m10684(downloadInfo.getUUID()) && this.f17641.get(downloadInfo.getUUID()) == ymVar2) {
                        try {
                            ymVar2.mo5746();
                            m10674(downloadInfo, new rd0(downloadInfo.clone(false), false), ymVar2, false);
                        } catch (Exception unused) {
                        }
                    }
                } else if (m10573(ymVar2) && !m10684(downloadInfo.getUUID())) {
                    z2 = !m10660(ymVar2, downloadInfo.getUUID());
                    if (!z2) {
                        ymVar = (ym) this.f17641.get(downloadInfo.getUUID());
                        if (ymVar == null) {
                            return;
                        }
                        m10657(ymVar.mo5748());
                        return;
                    }
                }
            }
            z2 = false;
            if (!z2) {
            }
        }
        boolean z4 = !z && m10628(downloadInfo);
        kr2 kr2Var2 = null;
        kr2 m10669 = (z4 || !downloadInfo.isTorrent()) ? null : m10669();
        List list = Collections.EMPTY_LIST;
        synchronized (this.f17692) {
            boolean m10684 = m10684(downloadInfo.getUUID());
            boolean z5 = (m10684 || z4 || z || this.f17641.containsKey(downloadInfo.getUUID()) || !m10628(downloadInfo)) ? z4 : true;
            if (!m10684) {
                if (!z5 || !this.f17641.containsKey(downloadInfo.getUUID())) {
                    if (!m10597(downloadInfo, 0, 0, z5)) {
                        return;
                    }
                    if (!z5) {
                        if (!downloadInfo.isTorrent()) {
                            z90Var = new z90(this, downloadInfo, getApplicationContext());
                            if (!this.f17641.containsKey(downloadInfo.getUUID())) {
                                this.f17641.put(downloadInfo.getUUID(), z90Var);
                            }
                            this.f17642.put(downloadInfo.getUUID(), z90Var);
                        } else if (m10669 != null) {
                            yq2 yq2Var = new yq2(getApplicationContext(), m10669, downloadInfo);
                            z90Var = m10636(downloadInfo.getUUID(), yq2Var, m10682(downloadInfo.getUUID()));
                            this.f17642.put(downloadInfo.getUUID(), yq2Var);
                        }
                        this.f17643.m10255(downloadInfo.getUUID());
                        z3 = false;
                        if (m10684) {
                            m10677(list);
                            return;
                        }
                        if (z3) {
                            ymVar = (ym) this.f17641.get(downloadInfo.getUUID());
                            if (ymVar == null) {
                                return;
                            }
                            m10657(ymVar.mo5748());
                            return;
                        }
                        if (z5 && !m10628(downloadInfo)) {
                            m10643();
                        }
                        if (z90Var != null && downloadInfo.isTorrent()) {
                            kr2Var2 = m10669();
                        }
                        if (z90Var == null || this.f17641.get(downloadInfo.getUUID()) != z90Var) {
                            return;
                        }
                        if (downloadInfo.isTorrent()) {
                            if (kr2Var2 == null || kr2Var2.m6600(downloadInfo, m10578(z90Var))) {
                                return;
                            }
                            m10696(downloadInfo, z90Var, m10578(z90Var));
                            return;
                        }
                        try {
                            m10674(downloadInfo, new rd0(downloadInfo.clone(false), false), z90Var, false);
                            return;
                        } catch (Exception e) {
                            m10613(downloadInfo, (z90) z90Var, e);
                            m10643();
                            return;
                        }
                    }
                    this.f17643.m10257(downloadInfo.getUUID(), downloadInfo);
                    ym ymVar3 = (ym) this.f17641.remove(downloadInfo.getUUID());
                    if (ymVar3 != null) {
                        ymVar3.mo5746();
                        if (ymVar3 instanceof z90) {
                            ((z90) ymVar3).f17192 = 0L;
                        }
                    }
                    downloadInfo.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_viewInflaterClass);
                    this.f17642.put(downloadInfo.getUUID(), downloadInfo);
                    m10657(downloadInfo);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder();
                    AtomicInteger atomicInteger = new AtomicInteger(0);
                    if (this.f17640.get()) {
                        if (!d43.m4625(getApplicationContext(), false).isNotificationDisabled()) {
                            rz0.m8931(this, m10609(atomicBoolean, sb, sb2, atomicInteger), sb, sb2, true, atomicBoolean.get(), atomicInteger.get(), true);
                        }
                    } else if (d43.m4567(getApplicationContext()).f11031) {
                        rz0.m8931(this, m10609(atomicBoolean, sb, sb2, atomicInteger), sb, sb2, false, atomicBoolean.get(), atomicInteger.get(), true);
                    }
                }
                z90Var = null;
                if (m10684) {
                }
            } else if (!this.f17641.containsKey(downloadInfo.getUUID()) && !this.f17643.m10251(downloadInfo.getUUID()) && m10682(downloadInfo.getUUID()) == 0) {
                list = m10683(new ArrayList(Collections.singletonList(downloadInfo)));
            }
            z3 = false;
            z90Var = null;
            if (m10684) {
            }
        }
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public final void m10612(Runnable runnable, Executor executor) {
        AtomicInteger atomicInteger = this.f17658;
        atomicInteger.incrementAndGet();
        try {
            executor.execute(runnable);
        } catch (Throwable th) {
            if (executor instanceof ThreadPoolExecutor) {
                ((ThreadPoolExecutor) executor).remove(runnable);
            }
            atomicInteger.decrementAndGet();
            throw th;
        }
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public final void m10613(DownloadInfo downloadInfo, z90 z90Var, Exception exc) {
        this.f17641.remove(downloadInfo.getUUID(), z90Var);
        m10649(z90Var.f17192, downloadInfo.getUUID(), "start_failed");
        m10657(downloadInfo.setState(130).setExtraMessage(exc.getMessage()));
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public final void m10614(String str, String str2) {
        ma0 ma0Var = this.f17688;
        if (ma0Var != null) {
            ma0Var.m7205(str, str2);
        }
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final void m10615(String str, Throwable th) {
        ma0 ma0Var = this.f17688;
        if (ma0Var != null) {
            ma0Var.m7205(str, "exception=".concat(th.getClass().getName()));
        }
    }

    /* renamed from: ۦۚ۟, reason: contains not printable characters */
    public final void m10616() {
        kr2 kr2Var;
        if (this.f17645.get()) {
            return;
        }
        try {
            kr2 kr2Var2 = this.f17650;
            if ((kr2Var2 == null || kr2Var2.f8551.get()) && d43.f4106.get()) {
                synchronized (this.f17697) {
                    if (!this.f17645.get() && ((kr2Var = this.f17650) == null || kr2Var.f8551.get())) {
                        kr2 m6591 = kr2.m6591();
                        this.f17650 = m6591;
                        m6591.f8555 = getApplicationContext();
                        this.f17650.f8556 = this;
                        this.f17650.m6622(new w80(this, 1));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public final boolean m10617(long j) {
        return (this.f17645.get() || j != this.f17689.get() || m10620()) ? false : true;
    }

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public final synchronized void m10618() {
        if (this.f17639 == null) {
            Timer timer = new Timer();
            this.f17639 = timer;
            timer.schedule(new q90(this), 0L, 1000L);
        }
    }

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public final void m10619(Context context) {
        if (this.f17677 == null || this.f17669 == null) {
            BatteryManager batteryManager = (BatteryManager) context.getSystemService("batterymanager");
            this.f17677 = Float.valueOf(batteryManager.getIntProperty(4));
            this.f17669 = Integer.valueOf(batteryManager.getIntProperty(6));
        }
    }

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public final boolean m10620() {
        return !this.f17641.isEmpty() || this.f17643.m10272() > 0 || this.f17658.get() > 0 || this.O.get() > 0 || this.f17646.get() || this.f17647.get();
    }

    /* renamed from: ۦۛۖ, reason: contains not printable characters */
    public final void m10621(DownloadInfo downloadInfo, long j) {
        String str;
        DownloadService downloadService;
        String m10609;
        boolean z;
        int i2;
        boolean z2;
        String uuid = downloadInfo.getUUID();
        ConcurrentHashMap concurrentHashMap = this.f17641;
        ym ymVar = (ym) concurrentHashMap.get(uuid);
        if (m10676(downloadInfo.getUUID(), ymVar, j)) {
            m10614("torrent_stale_event", "event=failed");
            return;
        }
        StringBuilder sb = new StringBuilder("id=");
        sb.append(downloadInfo.getId());
        sb.append(" state=");
        sb.append(downloadInfo.getState());
        sb.append(" retry=false");
        if (d43.m4749(downloadInfo.getExtraMessage())) {
            str = "";
        } else {
            str = " msg=" + downloadInfo.getExtraMessage();
        }
        sb.append(str);
        m10614("torrent_failed", sb.toString());
        if (!this.f17645.get()) {
            m10637(j, downloadInfo.getUUID(), "torrent_failed");
        }
        downloadInfo.getUUID();
        boolean z3 = ymVar != null;
        if (m10676(downloadInfo.getUUID(), (ym) concurrentHashMap.get(downloadInfo.getUUID()), j)) {
            return;
        }
        if (!m10656(downloadInfo)) {
            if (z3) {
                concurrentHashMap.remove(downloadInfo.getUUID(), ymVar);
            }
            m10593(downloadInfo);
            return;
        }
        boolean isRetriedInSession = downloadInfo.isRetriedInSession();
        AtomicBoolean atomicBoolean = this.f17640;
        if (!isRetriedInSession && z3 && !atomicBoolean.get()) {
            downloadInfo.setRetriedInSession(true);
            ox0 m4567 = d43.m4567(getApplicationContext());
            String str2 = m4567.f10952 ? m4567.f11034 : "";
            ox0 m45672 = d43.m4567(getApplicationContext());
            m10642(m45672.f11006 ? m45672.f10999 : 0L, str2);
        }
        if (z3) {
            concurrentHashMap.remove(downloadInfo.getUUID(), ymVar);
        }
        this.f17648.m4069(downloadInfo.getUUID());
        if (d43.m4567(getApplicationContext()).f11032) {
            d43.m4315(getApplicationContext(), getString(R.string.download_error, downloadInfo.getName()), 1);
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        if (atomicBoolean.get()) {
            if (zw1.m10435(this, false)) {
                downloadService = this;
                downloadService.m10657(downloadInfo);
                downloadService.m10643();
            }
            m10609 = m10609(atomicBoolean2, sb2, sb3, atomicInteger);
            z = atomicBoolean2.get();
            i2 = atomicInteger.get();
            z2 = true;
            downloadService = this;
            rz0.m8931(downloadService, m10609, sb2, sb3, z2, z, i2, true);
            downloadService.m10657(downloadInfo);
            downloadService.m10643();
        }
        if (!d43.m4567(getApplicationContext()).f11031) {
            downloadService = this;
            rz0.m9060(downloadService, downloadInfo);
            downloadService.m10657(downloadInfo);
            downloadService.m10643();
        }
        m10609 = m10609(atomicBoolean2, sb2, sb3, atomicInteger);
        z = atomicBoolean2.get();
        i2 = atomicInteger.get();
        z2 = false;
        downloadService = this;
        rz0.m8931(downloadService, m10609, sb2, sb3, z2, z, i2, true);
        downloadService.m10657(downloadInfo);
        downloadService.m10643();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e5  */
    /* renamed from: ۦۛۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10622(yq2 yq2Var, long j) {
        DownloadInfo downloadInfo;
        DownloadService downloadService;
        boolean z;
        int i2;
        boolean z2;
        String str;
        ha0 ha0Var = new ha0(this, yq2Var, j);
        while (true) {
            downloadInfo = yq2Var.f16933;
            String uuid = downloadInfo.getUUID();
            ConcurrentHashMap concurrentHashMap = this.f17641;
            ym ymVar = (ym) concurrentHashMap.get(uuid);
            if (this.m10676(downloadInfo.getUUID(), ymVar, j)) {
                this.m10614("torrent_stale_event", "event=added");
                return;
            } else if (ymVar == null) {
                if (concurrentHashMap.putIfAbsent(downloadInfo.getUUID(), ha0Var) == null) {
                    break;
                } else {
                    this = this;
                }
            } else if (concurrentHashMap.replace(downloadInfo.getUUID(), ymVar, ha0Var)) {
                break;
            } else {
                this = this;
            }
        }
        downloadInfo.getUUID();
        this.f17642.put(downloadInfo.getUUID(), yq2Var);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicBoolean atomicBoolean2 = this.f17640;
        if (!atomicBoolean2.get()) {
            if (!d43.m4567(this.getApplicationContext()).f11031) {
                downloadService = this;
                rz0.m9060(downloadService, downloadInfo);
                if (!atomicBoolean2.get()) {
                }
                if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
                }
                downloadService.f17648.m4070(downloadInfo);
                downloadService.m10657(downloadInfo);
            }
            String m10609 = this.m10609(atomicBoolean, sb, sb2, atomicInteger);
            z = atomicBoolean.get();
            i2 = atomicInteger.get();
            z2 = false;
            str = m10609;
            downloadService = this;
            rz0.m8931(downloadService, str, sb, sb2, z2, z, i2, true);
            if (!atomicBoolean2.get()) {
            }
            if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
            }
            downloadService.f17648.m4070(downloadInfo);
            downloadService.m10657(downloadInfo);
        }
        if (zw1.m10435(this, false)) {
            downloadService = this;
            if (!atomicBoolean2.get()) {
                ox0 m4567 = d43.m4567(downloadService.getApplicationContext());
                downloadService.m10642(d43.m4567(downloadService.getApplicationContext()).m7934(), !m4567.f10952 ? m4567.f11036 : "");
            }
            if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
            }
            downloadService.f17648.m4070(downloadInfo);
            downloadService.m10657(downloadInfo);
        }
        String m106092 = this.m10609(atomicBoolean, sb, sb2, atomicInteger);
        z = atomicBoolean.get();
        i2 = atomicInteger.get();
        str = m106092;
        z2 = true;
        downloadService = this;
        rz0.m8931(downloadService, str, sb, sb2, z2, z, i2, true);
        if (!atomicBoolean2.get() && downloadInfo.getFinished() <= 0) {
            ox0 m45672 = d43.m4567(downloadService.getApplicationContext());
            downloadService.m10642(d43.m4567(downloadService.getApplicationContext()).m7934(), !m45672.f10952 ? m45672.f11036 : "");
        }
        if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext()) || !d43.m4567(downloadService.getApplicationContext()).f11148) {
            downloadService.f17648.m4070(downloadInfo);
        } else {
            StringBuilder sb3 = new StringBuilder();
            downloadService.f17648.m4068(Html.fromHtml(sb3.toString()), downloadService.m10606(sb3));
        }
        downloadService.m10657(downloadInfo);
    }

    /* renamed from: ۦۛۘ, reason: contains not printable characters */
    public final void m10623(yq2 yq2Var) {
        DownloadService downloadService;
        String m10609;
        boolean z;
        int i2;
        boolean z2;
        DownloadInfo downloadInfo = yq2Var.f16933;
        downloadInfo.getUUID();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        if (this.f17640.get()) {
            if (zw1.m10435(this, false)) {
                downloadService = this;
            } else {
                String m106092 = m10609(atomicBoolean, sb, sb2, atomicInteger);
                z = atomicBoolean.get();
                i2 = atomicInteger.get();
                z2 = true;
                m10609 = m106092;
                int i3 = i2;
                downloadService = this;
                rz0.m8931(downloadService, m10609, sb, sb2, z2, z, i3, true);
            }
        } else if (d43.m4567(getApplicationContext()).f11031) {
            m10609 = m10609(atomicBoolean, sb, sb2, atomicInteger);
            z = atomicBoolean.get();
            i2 = atomicInteger.get();
            z2 = false;
            int i32 = i2;
            downloadService = this;
            rz0.m8931(downloadService, m10609, sb, sb2, z2, z, i32, true);
        } else {
            downloadService = this;
            rz0.m9060(downloadService, downloadInfo);
        }
        if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext()) && d43.m4567(downloadService.getApplicationContext()).f11148) {
            StringBuilder sb3 = new StringBuilder();
            downloadService.f17648.m4068(Html.fromHtml(sb3.toString()), downloadService.m10606(sb3));
        } else {
            downloadService.f17648.m4070(downloadInfo);
        }
        downloadService.m10657(downloadInfo);
    }

    /* renamed from: ۦۛۙ, reason: contains not printable characters */
    public final void m10624(yq2 yq2Var, long j, boolean z) {
        DownloadService downloadService;
        String m10609;
        boolean z2;
        int i2;
        boolean z3;
        if (z || yq2Var.m10194()) {
            DownloadInfo downloadInfo = yq2Var.f16933;
            String uuid = downloadInfo.getUUID();
            ConcurrentHashMap concurrentHashMap = this.f17641;
            ym ymVar = (ym) concurrentHashMap.get(uuid);
            if (m10676(downloadInfo.getUUID(), ymVar, j)) {
                m10614("torrent_stale_event", "event=paused");
                return;
            }
            if (!this.f17645.get()) {
                m10637(j, downloadInfo.getUUID(), "torrent_paused");
            }
            downloadInfo.getUUID();
            boolean z4 = (ymVar == null || m10676(downloadInfo.getUUID(), (ym) concurrentHashMap.get(downloadInfo.getUUID()), j)) ? false : true;
            this.f17648.m4069(downloadInfo.getUUID());
            if (z4) {
                downloadInfo.updateStatusOnPause();
                DownloadInfo mo5748 = ymVar.mo5748();
                if (mo5748 != null && mo5748 != downloadInfo) {
                    mo5748.updateStatusOnPause();
                }
                try {
                    t80.m9252().m9257().m7427(downloadInfo.getState(), downloadInfo.getUUID());
                } catch (Throwable unused) {
                }
                if (concurrentHashMap.remove(downloadInfo.getUUID(), ymVar)) {
                    m10694(ymVar, downloadInfo.getUUID());
                }
                downloadInfo.resetRetries();
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                AtomicInteger atomicInteger = new AtomicInteger(0);
                if (this.f17640.get()) {
                    if (zw1.m10435(this, false)) {
                        downloadService = this;
                        downloadService.m10657(downloadInfo);
                    } else {
                        m10609 = m10609(atomicBoolean, sb, sb2, atomicInteger);
                        z2 = atomicBoolean.get();
                        i2 = atomicInteger.get();
                        z3 = true;
                        downloadService = this;
                        rz0.m8931(downloadService, m10609, sb, sb2, z3, z2, i2, true);
                        downloadService.m10657(downloadInfo);
                    }
                } else if (d43.m4567(getApplicationContext()).f11031) {
                    m10609 = m10609(atomicBoolean, sb, sb2, atomicInteger);
                    z2 = atomicBoolean.get();
                    i2 = atomicInteger.get();
                    z3 = false;
                    downloadService = this;
                    rz0.m8931(downloadService, m10609, sb, sb2, z3, z2, i2, true);
                    downloadService.m10657(downloadInfo);
                } else {
                    downloadService = this;
                    rz0.m9060(downloadService, downloadInfo);
                    downloadService.m10657(downloadInfo);
                }
            } else {
                downloadService = this;
            }
            downloadService.m10643();
        }
    }

    /* renamed from: ۦۛۚ, reason: contains not printable characters */
    public final void m10625(yq2 yq2Var, long j) {
        DownloadService downloadService;
        String m10609;
        boolean z;
        int i2;
        boolean z2;
        ConcurrentHashMap concurrentHashMap = this.f17642;
        String uuid = yq2Var.f16933.getUUID();
        ConcurrentHashMap concurrentHashMap2 = this.f17641;
        ym ymVar = (ym) concurrentHashMap2.get(uuid);
        DownloadInfo downloadInfo = yq2Var.f16933;
        if (m10676(downloadInfo.getUUID(), ymVar, j)) {
            m10614("torrent_stale_event", "event=removed");
            return;
        }
        if (this.f17645.get()) {
            downloadInfo.resetRetries();
            downloadInfo.setState(107);
            rz0.m9051(getApplicationContext(), downloadInfo);
            m10657(downloadInfo);
            m10575(this, downloadInfo);
            return;
        }
        m10637(j, downloadInfo.getUUID(), "torrent_removed");
        downloadInfo.getUUID();
        if (ymVar != null) {
            concurrentHashMap2.remove(downloadInfo.getUUID(), ymVar);
        }
        if (m10676(downloadInfo.getUUID(), (ym) concurrentHashMap2.get(downloadInfo.getUUID()), j)) {
            return;
        }
        downloadInfo.resetRetries();
        downloadInfo.setState(107);
        try {
            concurrentHashMap.remove(downloadInfo.getUUID());
        } catch (Exception unused) {
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        if (this.f17640.get()) {
            if (zw1.m10435(this, false)) {
                downloadService = this;
                t80.m9252().m9258(downloadInfo.getUUID());
                downloadService.f17648.m4069(downloadInfo.getUUID());
                downloadService.m10657(downloadInfo);
                m10575(downloadService, downloadInfo);
                downloadService.m10643();
            }
            String m106092 = m10609(atomicBoolean, sb, sb2, atomicInteger);
            z = atomicBoolean.get();
            i2 = atomicInteger.get();
            z2 = true;
            m10609 = m106092;
            int i3 = i2;
            downloadService = this;
            rz0.m8931(downloadService, m10609, sb, sb2, z2, z, i3, true);
            t80.m9252().m9258(downloadInfo.getUUID());
            downloadService.f17648.m4069(downloadInfo.getUUID());
            downloadService.m10657(downloadInfo);
            m10575(downloadService, downloadInfo);
            downloadService.m10643();
        }
        if (!d43.m4567(getApplicationContext()).f11031) {
            downloadService = this;
            rz0.m9051(downloadService, downloadInfo);
            t80.m9252().m9258(downloadInfo.getUUID());
            downloadService.f17648.m4069(downloadInfo.getUUID());
            downloadService.m10657(downloadInfo);
            m10575(downloadService, downloadInfo);
            downloadService.m10643();
        }
        m10609 = m10609(atomicBoolean, sb, sb2, atomicInteger);
        z = atomicBoolean.get();
        i2 = atomicInteger.get();
        z2 = false;
        int i32 = i2;
        downloadService = this;
        rz0.m8931(downloadService, m10609, sb, sb2, z2, z, i32, true);
        t80.m9252().m9258(downloadInfo.getUUID());
        downloadService.f17648.m4069(downloadInfo.getUUID());
        downloadService.m10657(downloadInfo);
        m10575(downloadService, downloadInfo);
        downloadService.m10643();
    }

    /* renamed from: ۦۛۛ, reason: contains not printable characters */
    public final void m10626(yq2 yq2Var, long j, boolean z) {
        String str;
        int i2;
        boolean z2;
        String str2;
        boolean z3;
        StringBuilder sb;
        String uuid = yq2Var.f16933.getUUID();
        ConcurrentHashMap concurrentHashMap = this.f17641;
        ym ymVar = (ym) concurrentHashMap.get(uuid);
        DownloadInfo downloadInfo = yq2Var.f16933;
        if (m10676(downloadInfo.getUUID(), ymVar, j)) {
            m10614("torrent_stale_event", "event=failed");
            return;
        }
        StringBuilder sb2 = new StringBuilder("id=");
        sb2.append(downloadInfo.getId());
        sb2.append(" retry=");
        sb2.append(z);
        if (d43.m4749(downloadInfo.getExtraMessage())) {
            str = "";
        } else {
            str = " msg=" + downloadInfo.getExtraMessage();
        }
        sb2.append(str);
        m10614("torrent_failed", sb2.toString());
        if (!z && !this.f17645.get()) {
            m10637(j, downloadInfo.getUUID(), "torrent_failed");
        }
        downloadInfo.getUUID();
        boolean z4 = ymVar != null;
        if (m10676(downloadInfo.getUUID(), (ym) concurrentHashMap.get(downloadInfo.getUUID()), j)) {
            return;
        }
        if (!z && !m10656(downloadInfo)) {
            if (z4) {
                concurrentHashMap.remove(downloadInfo.getUUID(), ymVar);
            }
            m10593(downloadInfo);
            return;
        }
        boolean isRetriedInSession = downloadInfo.isRetriedInSession();
        AtomicBoolean atomicBoolean = this.f17640;
        if (!isRetriedInSession && z4 && !atomicBoolean.get()) {
            downloadInfo.setRetriedInSession(true);
            ox0 m4567 = d43.m4567(getApplicationContext());
            String str3 = m4567.f10952 ? m4567.f11034 : "";
            ox0 m45672 = d43.m4567(getApplicationContext());
            m10642(m45672.f11006 ? m45672.f10999 : 0L, str3);
        }
        if (!z) {
            if (z4) {
                concurrentHashMap.remove(downloadInfo.getUUID(), ymVar);
            }
            this.f17648.m4069(downloadInfo.getUUID());
            if (d43.m4567(getApplicationContext()).f11032) {
                d43.m4315(getApplicationContext(), getString(R.string.download_error, downloadInfo.getName()), 1);
            }
        } else if (d43.m4567(getApplicationContext()).m7979(getApplicationContext()) && d43.m4567(getApplicationContext()).f11148) {
            StringBuilder sb3 = new StringBuilder();
            this.f17648.m4068(Html.fromHtml(sb3.toString()), m10606(sb3));
        } else {
            this.f17648.m4070(downloadInfo);
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        StringBuilder sb4 = new StringBuilder();
        StringBuilder sb5 = new StringBuilder();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        if (atomicBoolean.get()) {
            if (!zw1.m10435(this, false)) {
                str2 = m10609(atomicBoolean2, sb4, sb5, atomicInteger);
                boolean z5 = atomicBoolean2.get();
                i2 = atomicInteger.get();
                z3 = z5;
                sb = sb4;
                z2 = true;
                rz0.m8931(this, str2, sb, sb5, z2, z3, i2, true);
            }
            m10657(downloadInfo);
            m10643();
        }
        if (!d43.m4567(getApplicationContext()).f11031) {
            rz0.m9060(this, downloadInfo);
            m10657(downloadInfo);
            m10643();
        }
        String m10609 = m10609(atomicBoolean2, sb4, sb5, atomicInteger);
        boolean z6 = atomicBoolean2.get();
        i2 = atomicInteger.get();
        z2 = false;
        str2 = m10609;
        z3 = z6;
        sb = sb4;
        rz0.m8931(this, str2, sb, sb5, z2, z3, i2, true);
        m10657(downloadInfo);
        m10643();
    }

    /* renamed from: ۦۛۜ, reason: contains not printable characters */
    public final void m10627(yq2 yq2Var, long j, boolean z) {
        String uuid = yq2Var.f16933.getUUID();
        ConcurrentHashMap concurrentHashMap = this.f17641;
        ym ymVar = (ym) concurrentHashMap.get(uuid);
        DownloadInfo downloadInfo = yq2Var.f16933;
        if (m10676(downloadInfo.getUUID(), ymVar, j)) {
            m10614("torrent_stale_event", "event=completed");
            return;
        }
        m10637(j, downloadInfo.getUUID(), "torrent_completed");
        downloadInfo.getUUID();
        if (ymVar != null) {
            concurrentHashMap.remove(downloadInfo.getUUID(), ymVar);
        }
        if (m10676(downloadInfo.getUUID(), (ym) concurrentHashMap.get(downloadInfo.getUUID()), j)) {
            return;
        }
        downloadInfo.finished();
        t80.m9252().m9257().m7425(downloadInfo);
        if (!((om2) t80.m9252().m9257().f9939).m7710(downloadInfo.getUUID())) {
            m10593(downloadInfo);
            return;
        }
        if (this.f17645.get()) {
            m10641(yq2Var, z);
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicBoolean atomicBoolean2 = this.f17640;
        boolean z2 = true;
        if (!atomicBoolean2.get()) {
            if (d43.m4567(getApplicationContext()).f11031) {
                if (d43.m4567(getApplicationContext()).f11039) {
                    Context applicationContext = getApplicationContext();
                    LinkedHashMap linkedHashMap = rz0.O;
                    try {
                        new rq1(applicationContext.getApplicationContext()).m8885(1);
                        rz0.f13204.remove(1);
                    } catch (Throwable unused) {
                    }
                } else {
                    rz0.m8931(this, m10609(atomicBoolean, sb, sb2, atomicInteger), sb, sb2, false, atomicBoolean.get(), atomicInteger.get(), true);
                }
            } else if (d43.m4567(getApplicationContext()).f11039) {
                rz0.m9051(getApplicationContext(), downloadInfo);
            } else {
                rz0.m9060(this, downloadInfo);
            }
            if (d43.m4567(getApplicationContext()).f11033) {
                d43.m4244(getApplicationContext(), getString(R.string.download_complete, downloadInfo.getName()), 1);
            }
        } else if (!zw1.m10435(this, false)) {
            rz0.m8931(this, m10609(atomicBoolean, sb, sb2, atomicInteger), sb, sb2, true, atomicBoolean.get(), atomicInteger.get(), true);
        }
        if (d43.m4567(getApplicationContext()).f11148) {
            boolean z3 = this.f17643.m10272() == 0;
            if (z3) {
                z2 = concurrentHashMap.size() == 0;
            } else {
                z2 = z3;
            }
        }
        if (z2) {
            this.f17648.m4069(downloadInfo.getUUID());
        }
        m10657(downloadInfo);
        if (!atomicBoolean2.get() && !z) {
            ox0 m4567 = d43.m4567(getApplicationContext());
            String str = m4567.f10952 ? m4567.f11035 : "";
            ox0 m45672 = d43.m4567(getApplicationContext());
            m10642(m45672.f11006 ? m45672.f11044 : 0L, str);
        }
        m10641(yq2Var, z);
        m10643();
    }

    /* renamed from: ۦۛ۟, reason: contains not printable characters */
    public final boolean m10628(DownloadInfo downloadInfo) {
        if (!m10678(downloadInfo, Collections.EMPTY_LIST)) {
            if (this.f17641.size() < m10601() + d43.m4567(getApplicationContext()).f11065) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۛ۠, reason: contains not printable characters */
    public final void m10629(DownloadInfo downloadInfo, boolean z, boolean z2) {
        DownloadService downloadService;
        if (this.f17645.get()) {
            return;
        }
        synchronized (this.f17692) {
            if (downloadInfo != null) {
                if (!this.f17641.containsKey(downloadInfo.getUUID())) {
                    if (!((Set) t80.m9252().f13864).contains(downloadInfo.getUUID()) && !this.f17643.m10251(downloadInfo.getUUID())) {
                        if (m10597(downloadInfo, 1, (z2 ? 2 : 0) | (z ? 1 : 0), false)) {
                            m10598(true);
                            m10654(false, false);
                            z90 z90Var = new z90(this, downloadInfo, getApplicationContext());
                            this.f17641.put(downloadInfo.getUUID(), z90Var);
                            this.f17642.put(downloadInfo.getUUID(), z90Var);
                            if (this.f17641.get(downloadInfo.getUUID()) == z90Var) {
                                rd0 rd0Var = new rd0(downloadInfo.clone(false), false);
                                m10579(z90Var, rd0Var);
                                try {
                                    downloadService = this;
                                } catch (Exception e) {
                                    e = e;
                                    downloadService = this;
                                }
                                try {
                                    t80.m9252().m9268(downloadService, rd0Var, z, z2, downloadInfo.getUUID(), z90Var);
                                } catch (Exception e2) {
                                    e = e2;
                                    downloadService.m10613(downloadInfo, z90Var, e);
                                    downloadService.m10643();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: ۦۛۡ, reason: contains not printable characters */
    public final void m10630(String str, boolean z) {
        HashMap hashMap = d43.O;
        kr2 kr2Var = this.f17650;
        if (kr2Var != null && kr2Var.f8553.get()) {
            kr2 kr2Var2 = this.f17650;
            ip_filter ip_filterVar = (ip_filter) this.f17694.f13864;
            if (ip_filterVar == null) {
                ip_filterVar = new ip_filter();
            }
            if (kr2Var2.swig() != null && kr2Var2.swig().is_valid()) {
                kr2Var2.swig().set_ip_filter(ip_filterVar);
            }
        }
        if (z || d43.m4749(str)) {
            return;
        }
        if (d43.m4749(d43.m4567(getApplicationContext()).f11134) || !str.equals(d43.m4567(getApplicationContext()).f11134)) {
            d43.m4567(getApplicationContext()).f11134 = str;
            d43.m4566(getApplicationContext()).m7590("prev_ip_filter_path", str);
            p7.m8078().m8117(new w80(this, 11));
        }
    }

    /* renamed from: ۦۛۢ, reason: contains not printable characters */
    public final void m10631(yq2 yq2Var, q80 q80Var) {
        if (this.f17645.get()) {
            return;
        }
        m10653(yq2Var.f16933, q80Var);
    }

    /* renamed from: ۦۛۥ, reason: contains not printable characters */
    public final boolean m10632(Context context) {
        return (this.f17669 == null || this.f17677 == null || d43.m4567(context).f11160 <= 0 || this.f17669.intValue() == 2 || this.f17677.floatValue() >= ((float) d43.m4567(context).f11160)) ? false : true;
    }

    /* renamed from: ۦۛۦ, reason: contains not printable characters */
    public final boolean m10633() {
        for (StatusBarNotification statusBarNotification : ((NotificationManager) getSystemService("notification")).getActiveNotifications()) {
            if (statusBarNotification.getId() == 1) {
                if (statusBarNotification.getNotification() != null && statusBarNotification.getNotification().actions != null) {
                    for (Notification.Action action : statusBarNotification.getNotification().actions) {
                        if (action.getExtras() != null && action.getExtras().getBoolean("pause")) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0036 -> B:8:0x0037). Please report as a decompilation issue!!! */
    /* renamed from: ۦۛۨ, reason: contains not printable characters */
    public final boolean m10634(int i2) {
        boolean z = true;
        z = i2 != 0 ? false : false;
        return z;
    }

    /* renamed from: ۦۛ۬, reason: contains not printable characters */
    public final void m10635(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new qa0((String) entry.getKey(), ((Long) entry.getValue()).longValue()));
        }
        try {
            p7 m10680 = m10680();
            boolean z = true;
            if (!arrayList.isEmpty()) {
                boolean[] zArr = {true};
                m10680.m8112(new s4(23, arrayList, zArr));
                z = zArr[0];
            }
            if (z) {
                return;
            }
            m10614("work_cancel_unrecorded", "reason=records_full");
        } catch (IOException | RuntimeException e) {
            m10615("work_cancel_unrecorded", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        return r2;
     */
    /* renamed from: ۦۜۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ym m10636(String str, yq2 yq2Var, long j) {
        while (true) {
            ConcurrentHashMap concurrentHashMap = this.f17641;
            ym ymVar = (ym) concurrentHashMap.get(str);
            if (ymVar != null && (!(ymVar instanceof ha0) || m10578(ymVar) == j)) {
                return ymVar;
            }
            ha0 ha0Var = new ha0(this, ymVar != null ? ymVar.mo5747() : yq2Var, j);
            if (ymVar == null) {
                if (concurrentHashMap.putIfAbsent(str, ha0Var) == null) {
                    break;
                }
            } else if (concurrentHashMap.replace(str, ymVar, ha0Var)) {
                break;
            }
        }
    }

    /* renamed from: ۦۜۛ, reason: contains not printable characters */
    public final void m10637(long j, String str, String str2) {
        if (j == 0 || j == Long.MIN_VALUE) {
            return;
        }
        m10649(j, str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x01d4, code lost:
    
        if (r3.f8896 < r0.f13895) goto L93;
     */
    /* renamed from: ۦۜۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m10638(Intent intent, ArrayList arrayList) {
        char c;
        ArrayList arrayList2;
        String str;
        int i2;
        String str2;
        String str3;
        mz m10681 = m10681();
        la0 la0Var = null;
        String action = intent == null ? null : intent.getAction();
        String str4 = "recovery_skipped";
        if ("com.turbr00t.idm:action_pause_all".equals(action) || "com.turbr00t.idm:action_stop_all_notification".equals(action) || "com.turbr00t.idm:action_exit_service".equals(action)) {
            m10689("explicit_stop");
            m10659();
            m10614("recovery_skipped", "reason=explicit_stop");
            return true;
        }
        if ("com.turbr00t.idm:action_pause".equals(action) || "com.turbr00t.idm:action_pause_notification".equals(action) || "com.turbr00t.idm:action_stop_notification".equals(action) || "com.turbr00t.idm:action_delete".equals(action)) {
            String stringExtra = intent.getStringExtra("extra_download_info_uuid");
            DownloadInfo downloadInfo = (DownloadInfo) intent.getParcelableExtra("extra_download_info");
            if (downloadInfo != null) {
                stringExtra = downloadInfo.getUUID();
            }
            if (!d43.m4749(stringExtra)) {
                m10588(stringExtra, "cold_cancel");
            }
        }
        boolean z = false;
        if ("com.turbr00t.idm:action_remove_queue".equals(action)) {
            m10608(intent.getStringArrayListExtra("extra_download_info_ids"));
        } else if ("com.turbr00t.idm:action_delete_list".equals(action)) {
            Bundle bundleExtra = intent.getBundleExtra("extra_download_info_ids");
            int[] intArray = bundleExtra == null ? null : bundleExtra.getIntArray("ids");
            if (intArray != null) {
                ArrayList arrayList3 = new ArrayList(intArray.length);
                Iterator it = ((om2) ((mz) t80.m9252().f13863).f9939).m7703(intArray, false).iterator();
                while (it.hasNext()) {
                    arrayList3.add(((DownloadInfo) it.next()).getUUID());
                }
                m10608(arrayList3);
            }
        }
        fq m8112 = m10680().m8112(null);
        ArrayList arrayList4 = new ArrayList();
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) m10681.f9939;
        sQLiteDatabase.delete("download_service_work", "NOT EXISTS (SELECT 1 FROM downloads d WHERE d.tag = download_service_work.tag)", null);
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT w.tag, w.operation, w.flags, w.queued, w.scheduler_until, w.accepted_at, d.state, d.is_torrent, w.token, w.generation FROM download_service_work w JOIN downloads d ON d.tag = w.tag ORDER BY w.sequence", null);
        while (true) {
            try {
                c = 4;
                if (!rawQuery.moveToNext()) {
                    break;
                }
                String string = rawQuery.getString(0);
                int i3 = rawQuery.getInt(1);
                int i4 = rawQuery.getInt(2);
                boolean z2 = rawQuery.getInt(3) != 0;
                long j = rawQuery.getLong(4);
                long j2 = rawQuery.getLong(5);
                int i5 = rawQuery.getInt(6);
                rawQuery.getInt(7);
                arrayList4.add(new ta0(string, i3, i4, z2, j, j2, i5, rawQuery.getLong(8), rawQuery.getLong(9)));
            } finally {
            }
        }
        rawQuery.close();
        if (this.f17688 != null) {
            ma0 ma0Var = this.f17688;
            ma0Var.getClass();
            if (Build.VERSION.SDK_INT >= 30) {
                try {
                    la0 m3581 = i.b1.m3581(ma0Var.f9507);
                    if (m3581 != null) {
                        str2 = "previous_exit";
                        str3 = m3581.f8898;
                    } else {
                        str2 = "previous_exit_unavailable";
                        str3 = "";
                    }
                    ma0Var.m7205(str2, str3);
                    la0Var = m3581;
                } catch (RuntimeException e) {
                    ma0Var.m7205("exit_history_failed", "exception=".concat(e.getClass().getName()));
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Iterator it2 = arrayList4.iterator();
        int i6 = 0;
        while (it2.hasNext()) {
            ta0 ta0Var = (ta0) it2.next();
            if (this.f17645.get()) {
                return z;
            }
            char c2 = c;
            qa0 m5424 = m8112.m5424(ta0Var.f13899, ta0Var.f13901);
            if (m5424 != null) {
                hashSet.add(m5424);
            }
            HashSet hashSet2 = hashSet;
            String str5 = str4;
            boolean z3 = ta0Var.f13897 != m8112.f5708;
            if (z3 || m5424 != null || (i2 = ta0Var.f13898) == 106 || i2 == 107 || (i2 == 105 && (ta0Var.f13902 & 4) == 0)) {
                arrayList2 = arrayList5;
            } else {
                if (la0Var == null || !la0Var.f8897) {
                    arrayList2 = arrayList5;
                } else {
                    arrayList2 = arrayList5;
                }
                long j3 = ta0Var.f13894;
                if (j3 <= 0 || j3 > System.currentTimeMillis()) {
                    if (!this.f17641.containsKey(ta0Var.f13901) && !this.f17643.m10251(ta0Var.f13901)) {
                        try {
                            if (m10661(m10681, ta0Var, arrayList6, arrayList)) {
                                i6++;
                            }
                        } catch (RuntimeException e2) {
                            m10615("recovery_restore_failed", e2);
                        }
                    }
                    str = str5;
                    str4 = str;
                    arrayList5 = arrayList2;
                    hashSet = hashSet2;
                    c = c2;
                    z = false;
                }
            }
            if (m10658(m10681, ta0Var, z3 || m5424 != null) && m5424 != null) {
                arrayList2.add(m5424);
            }
            StringBuilder sb = new StringBuilder("reason=");
            sb.append(z3 ? "stopped" : m5424 != null ? "canceled" : "terminal_user_stop_or_scheduler_expired");
            str = str5;
            m10614(str, sb.toString());
            str4 = str;
            arrayList5 = arrayList2;
            hashSet = hashSet2;
            c = c2;
            z = false;
        }
        HashSet hashSet3 = hashSet;
        ArrayList arrayList7 = arrayList5;
        if (!arrayList6.isEmpty()) {
            try {
                m10681.m7416(arrayList6);
            } catch (RuntimeException e3) {
                m10615("recovery_queue_state_failed", e3);
            }
        }
        for (qa0 qa0Var : (List) m8112.f5709) {
            if (!hashSet3.contains(qa0Var)) {
                arrayList7.add(qa0Var);
            }
        }
        try {
            p7 m10680 = m10680();
            if (!arrayList7.isEmpty()) {
                m10680.m8112(new z80(arrayList7, 2));
            }
        } catch (IOException | RuntimeException e4) {
            m10615("recovery_cancel_unresolved", e4);
        }
        StringBuilder m10439 = zw1.m10439(i6, "restored=", " active=");
        m10439.append(this.f17641.size());
        m10439.append(" queued=");
        m10439.append(this.f17643.m10272());
        m10614("recovery_finished", m10439.toString());
        if (this.f17643.m10272() <= 0) {
            return true;
        }
        m10643();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x02b6, code lost:
    
        if (i.zw1.m10435(r16, false) == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x036d, code lost:
    
        r2 = m10609(r1, r3, r4, r5);
        r1 = r1.get();
        r5 = r5.get();
        r5 = r1;
        r1 = r2;
        r2 = r3;
        r3 = r4;
        r4 = true;
        r6 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02c6, code lost:
    
        if (r2 != false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x03aa, code lost:
    
        i.rz0.m9051(getApplicationContext(), r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x03a6, code lost:
    
        i.rz0.m9060(r16, r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x036b, code lost:
    
        if (i.zw1.m10435(r16, false) == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x03a4, code lost:
    
        if (r2 != false) goto L146;
     */
    /* renamed from: ۦۜ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10639(DownloadInfo downloadInfo, boolean z, kr2 kr2Var, long j) {
        boolean z2;
        qc0 qc0Var;
        AtomicBoolean atomicBoolean;
        StringBuilder sb;
        StringBuilder sb2;
        AtomicInteger atomicInteger;
        ym ymVar;
        ir2 ir2Var;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        long j2 = j;
        ym ymVar2 = (ym) this.f17641.get(downloadInfo.getUUID());
        if (ymVar2 == null || !ymVar2.mo5748().isDeleting()) {
            if (j2 == Long.MIN_VALUE) {
                m10691(downloadInfo.getUUID());
                if (m10667(downloadInfo.getUUID())) {
                    return;
                }
            }
            Long l = (Long) this.f17686.get(downloadInfo.getUUID());
            if (j2 == Long.MIN_VALUE) {
                String uuid = downloadInfo.getUUID();
                ym ymVar3 = (ym) this.f17641.get(uuid);
                if (ymVar3 == null) {
                    j2 = 0;
                } else {
                    long m10578 = m10578(ymVar3);
                    j2 = m10578 != 0 ? m10578 : m10682(uuid);
                }
                m10588(downloadInfo.getUUID(), "pause");
            } else if (!m10688(downloadInfo.getUUID(), (ym) this.f17641.get(downloadInfo.getUUID()), j2)) {
                return;
            }
            long j3 = j2;
            boolean z5 = downloadInfo.getState() == 111;
            ym ymVar4 = (ym) this.f17641.get(downloadInfo.getUUID());
            if (!downloadInfo.isSystemDownload()) {
                try {
                    if (downloadInfo.isTorrent()) {
                        t80.m9252().m9257().m7427(106, downloadInfo.getUUID());
                    } else {
                        t80.m9252().m9257().m7426(Collections.singletonList(downloadInfo.getUUID()), l == null ? Collections.EMPTY_MAP : Collections.singletonMap(downloadInfo.getUUID(), l));
                    }
                } catch (Throwable unused) {
                }
            }
            if (ymVar4 != null) {
                ymVar4.mo5746();
            }
            boolean m10251 = this.f17643.m10251(downloadInfo.getUUID());
            downloadInfo.resetRetries();
            if (m10251) {
                synchronized (this.f17692) {
                    boolean m10688 = m10688(downloadInfo.getUUID(), (ym) this.f17641.get(downloadInfo.getUUID()), j3);
                    z2 = !m10688;
                    if (m10688) {
                        this.f17643.m10255(downloadInfo.getUUID());
                    }
                }
            } else {
                z2 = false;
            }
            if (!z2) {
                if (m10251 && this.f17641.get(downloadInfo.getUUID()) == null) {
                    downloadInfo.setState(106);
                    m10657(downloadInfo);
                    this.f17642.put(downloadInfo.getUUID(), downloadInfo);
                    AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                    StringBuilder sb3 = new StringBuilder();
                    StringBuilder sb4 = new StringBuilder();
                    AtomicInteger atomicInteger2 = new AtomicInteger(0);
                    if (this.f17640.get()) {
                        if (!zw1.m10435(this, false)) {
                            String m10609 = m10609(atomicBoolean2, sb3, sb4, atomicInteger2);
                            z3 = atomicBoolean2.get();
                            str = m10609;
                            i2 = atomicInteger2.get();
                            z4 = true;
                            rz0.m8931(this, str, sb3, sb4, z4, z3, i2, true);
                        }
                        this.f17648.m4069(downloadInfo.getUUID());
                    } else if (d43.m4567(getApplicationContext()).f11031) {
                        String m106092 = m10609(atomicBoolean2, sb3, sb4, atomicInteger2);
                        z3 = atomicBoolean2.get();
                        str = m106092;
                        i2 = atomicInteger2.get();
                        z4 = false;
                        rz0.m8931(this, str, sb3, sb4, z4, z3, i2, true);
                        this.f17648.m4069(downloadInfo.getUUID());
                    } else {
                        rz0.m9060(this, downloadInfo);
                        this.f17648.m4069(downloadInfo.getUUID());
                    }
                } else {
                    if (downloadInfo.isTorrent()) {
                        if (kr2Var == null || !kr2Var.m6618(downloadInfo.getUUID(), downloadInfo.getHash())) {
                            String uuid2 = downloadInfo.getUUID();
                            ConcurrentHashMap concurrentHashMap = this.f17641;
                            do {
                                ymVar = (ym) concurrentHashMap.get(uuid2);
                                if (!m10688(uuid2, ymVar, j3)) {
                                    break;
                                } else if (ymVar == null) {
                                    break;
                                }
                            } while (!concurrentHashMap.remove(uuid2, ymVar));
                            downloadInfo.setState(106);
                            this.f17642.put(downloadInfo.getUUID(), downloadInfo);
                            atomicBoolean = new AtomicBoolean(false);
                            sb = new StringBuilder();
                            sb2 = new StringBuilder();
                            atomicInteger = new AtomicInteger(0);
                            if (!this.f17640.get()) {
                                if (!d43.m4567(getApplicationContext()).f11031) {
                                }
                                String m106093 = m10609(atomicBoolean, sb, sb2, atomicInteger);
                                boolean z6 = atomicBoolean.get();
                                int i3 = atomicInteger.get();
                                boolean z7 = z6;
                                String str2 = m106093;
                                StringBuilder sb5 = sb;
                                StringBuilder sb6 = sb2;
                                boolean z8 = false;
                                rz0.m8931(this, str2, sb5, sb6, z8, z7, i3, true);
                            }
                        } else if (m10688(downloadInfo.getUUID(), (ym) this.f17641.get(downloadInfo.getUUID()), j3)) {
                            DownloadInfo clone = downloadInfo.clone(true);
                            clone.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                            m10657(clone);
                            ym ymVar5 = (ym) this.f17641.get(downloadInfo.getUUID());
                            if (m10688(downloadInfo.getUUID(), ymVar5, j3)) {
                                if (ymVar5 != null) {
                                    ymVar5.mo5748().setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                                }
                                downloadInfo.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                                synchronized (kr2Var.f8548) {
                                    ir2Var = (ir2) kr2Var.f8548.remove(downloadInfo.getUUID());
                                }
                                jr2 jr2Var = (jr2) kr2Var.f8545.m6134(downloadInfo.getHash());
                                boolean z9 = jr2Var != null && jr2Var.m6349();
                                dr2 dr2Var = (dr2) kr2Var.f8547.m6135(downloadInfo.getUUID());
                                if (dr2Var != null) {
                                    dr2Var.f4576.countDown();
                                    if (dr2Var.f4581.f16928 == dr2Var.f4575 && kr2Var.f8547.m6134(downloadInfo.getUUID()) == null) {
                                        dr2Var.f4581.m10179(false);
                                    }
                                }
                                String hash = downloadInfo.getHash();
                                if (kr2Var.f8542.m8088(hash)) {
                                    try {
                                        kr2Var.m6613(downloadInfo, j3, ir2Var, z9);
                                    } finally {
                                        kr2Var.f8542.m8084(hash);
                                    }
                                }
                            }
                        }
                    } else if (downloadInfo.isSystemDownload()) {
                        try {
                            if (!m10640(downloadInfo)) {
                                if (ymVar4 != null) {
                                    ymVar4.mo5751();
                                } else {
                                    this.f17641.remove(downloadInfo.getUUID());
                                    downloadInfo.setError(0).setState(106);
                                    this.f17642.put(downloadInfo.getUUID(), downloadInfo);
                                    m10657(downloadInfo);
                                }
                                t80.m9252().m9257().m7425(downloadInfo);
                            }
                        } catch (RuntimeException unused2) {
                            downloadInfo.getUUID();
                        }
                    } else {
                        boolean m9273 = t80.m9252().m9273(downloadInfo.getUUID());
                        ConcurrentHashMap concurrentHashMap2 = this.f17641;
                        if (m9273) {
                            if (concurrentHashMap2.containsKey(downloadInfo.getUUID())) {
                                ((ym) this.f17641.get(downloadInfo.getUUID())).mo5748().setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                            }
                            downloadInfo.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                            m10657(downloadInfo);
                            t80 m9252 = t80.m9252();
                            String uuid3 = downloadInfo.getUUID();
                            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) m9252.f13865;
                            if (concurrentHashMap3.containsKey(uuid3) && (qc0Var = (qc0) concurrentHashMap3.get(uuid3)) != null && qc0Var.m8448()) {
                                qc0Var.m8462(true);
                            }
                        } else if (!m10577((ym) concurrentHashMap2.get(downloadInfo.getUUID()))) {
                            ym ymVar6 = (ym) this.f17641.remove(downloadInfo.getUUID());
                            downloadInfo.setState(106);
                            this.f17642.put(downloadInfo.getUUID(), downloadInfo);
                            m10694(ymVar6, downloadInfo.getUUID());
                            atomicBoolean = new AtomicBoolean(false);
                            sb = new StringBuilder();
                            sb2 = new StringBuilder();
                            atomicInteger = new AtomicInteger(0);
                            if (!this.f17640.get()) {
                                if (!d43.m4567(getApplicationContext()).f11031) {
                                }
                                String m1060932 = m10609(atomicBoolean, sb, sb2, atomicInteger);
                                boolean z62 = atomicBoolean.get();
                                int i32 = atomicInteger.get();
                                boolean z72 = z62;
                                String str22 = m1060932;
                                StringBuilder sb52 = sb;
                                StringBuilder sb62 = sb2;
                                boolean z82 = false;
                                rz0.m8931(this, str22, sb52, sb62, z82, z72, i32, true);
                            }
                        }
                    }
                    this.f17648.m4069(downloadInfo.getUUID());
                    m10657(downloadInfo);
                }
            }
            if (z) {
                m10643();
            }
        }
    }

    /* renamed from: ۦۜۡ, reason: contains not printable characters */
    public final boolean m10640(DownloadInfo downloadInfo) {
        boolean z;
        synchronized (f17633) {
            long systemDownloadId = downloadInfo.getSystemDownloadId();
            z = false;
            if (systemDownloadId >= 0) {
                u90 u90Var = (u90) this.f17644.get(downloadInfo.getUUID());
                if (u90Var != null) {
                    u90Var.f14512++;
                }
                ga0 m10571 = m10571(getApplicationContext(), systemDownloadId);
                if (m10571 == null) {
                    m10650(systemDownloadId, downloadInfo, false);
                } else {
                    fa0 m10582 = m10582(getApplicationContext(), systemDownloadId);
                    downloadInfo.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                    long j = m10582.f5452;
                    if (j <= 0) {
                        j = m10571.f6032;
                        if (j <= 0) {
                            j = Math.max(0L, downloadInfo.getLength());
                        }
                    }
                    long j2 = j;
                    ym ymVar = (ym) this.f17641.get(downloadInfo.getUUID());
                    if (ymVar == null) {
                        ymVar = new z90(this, downloadInfo, getApplicationContext());
                        this.f17641.put(downloadInfo.getUUID(), ymVar);
                        this.f17642.put(downloadInfo.getUUID(), ymVar);
                    }
                    m10585(ymVar, downloadInfo, m10582.f5455, j2);
                    if (u90Var == null || u90Var.f14514 != systemDownloadId) {
                        this.f17644.put(downloadInfo.getUUID(), new u90(systemDownloadId, Resume.YES.equals(downloadInfo.getResume())));
                    }
                    t80.m9252().m9257().m7425(downloadInfo);
                    m10657(downloadInfo);
                    z = true;
                }
            }
        }
        return z;
    }

    /* renamed from: ۦۜۢ, reason: contains not printable characters */
    public final void m10641(yq2 yq2Var, boolean z) {
        try {
            DownloadInfo downloadInfo = yq2Var.f16933;
            if (!downloadInfo.isHidden() && !z) {
                rz0.m9082(getApplicationContext(), new Intent(getApplicationContext(), (Class<?>) MediaScannerService.class).setAction("com.turbr00t.idm:action_media_scanner").putExtra("path", new lx0(downloadInfo.getDir(), downloadInfo.getName()).f9191.getAbsolutePath()));
            }
        } catch (Throwable unused) {
        }
        if (d43.m4566(getApplicationContext()).m7605("idm_pref_remove_link_download_finish", false)) {
            mz m9257 = t80.m9252().m9257();
            DownloadInfo downloadInfo2 = yq2Var.f16933;
            if (!m9257.m7424(downloadInfo2.getHash(), downloadInfo2.getUUID())) {
                d43.m4406(downloadInfo2.getTorrent().getResumeFile());
                d43.m4406(downloadInfo2.getTorrent().getTorrentFile());
            }
            yq2Var.m10195();
            t80.m9252().m9258(downloadInfo2.getUUID());
            downloadInfo2.setOriginalState(downloadInfo2.getState());
            downloadInfo2.setState(107);
            m10657(yq2Var.f16933);
        } else {
            DownloadInfo downloadInfo3 = yq2Var.f16933;
            try {
                Intent intent = new Intent();
                intent.setAction("com.turbr00t.idm:action_download_finished_minimal");
                intent.putExtra("extra_download_info", downloadInfo3.clone(true));
                sendBroadcast(intent);
            } catch (Throwable unused2) {
            }
        }
        m10575(this, yq2Var.f16933);
    }

    /* renamed from: ۦۜۤ, reason: contains not printable characters */
    public final void m10642(long j, String str) {
        if (!d43.m4749(str) || j > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            AtomicLong atomicLong = f17634;
            if (atomicLong.compareAndSet(0L, elapsedRealtime)) {
                try {
                    p7.m8078().m8121(new fb(getApplicationContext(), str, j, 1));
                } catch (Throwable unused) {
                    atomicLong.set(0L);
                }
            }
        }
    }

    /* renamed from: ۦۜۥ, reason: contains not printable characters */
    public final void m10643() {
        int size;
        yy yyVar;
        int i2;
        Map.Entry entry;
        DownloadInfo downloadInfo;
        ConcurrentHashMap concurrentHashMap = this.f17641;
        if (this.f17645.get()) {
            return;
        }
        DownloadInfo downloadInfo2 = null;
        long j = 0;
        try {
            size = concurrentHashMap.size();
            yyVar = this.f17643;
            i2 = 0;
        } catch (Throwable unused) {
        }
        if (size == 0 && yyVar.m10272() == 0) {
            long m10581 = m10581();
            if (m10581 > 0) {
                p7.m8078().m8118(new w80(this, i2), m10581);
                return;
            } else {
                m10693();
                return;
            }
        }
        if (yyVar.m10272() > 0 && concurrentHashMap.size() < d43.m4567(getApplicationContext()).f11065 + m10601()) {
            if (!((HashMap) d43.m4685(false)).isEmpty()) {
                Iterator it = yyVar.m10269().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        entry = null;
                        break;
                    }
                    DownloadInfo downloadInfo3 = (DownloadInfo) it.next();
                    if (!m10678(downloadInfo3, Collections.EMPTY_LIST) && (downloadInfo = (DownloadInfo) yyVar.m10255(downloadInfo3.getUUID())) != null) {
                        entry = new AbstractMap.SimpleImmutableEntry(downloadInfo3.getUUID(), downloadInfo);
                        break;
                    }
                }
            } else {
                entry = yyVar.m10274();
            }
            if (entry != null) {
                DownloadInfo downloadInfo4 = (DownloadInfo) entry.getValue();
                try {
                    j = m10682((String) entry.getKey());
                } catch (Throwable unused2) {
                }
                downloadInfo2 = downloadInfo4;
            }
        }
        if (downloadInfo2 != null) {
            try {
                Intent intent = new Intent(getApplicationContext(), (Class<?>) DownloadService.class);
                intent.setAction("com.turbr00t.idm:action_download");
                intent.putExtra("extra_download_info_uuid", downloadInfo2.getUUID());
                intent.putExtra("handoff_token", j);
                rz0.m9082(getApplicationContext(), intent);
            } catch (Throwable unused3) {
            }
        }
    }

    /* renamed from: ۦۜۦ, reason: contains not printable characters */
    public final void m10644(yq2 yq2Var) {
        DownloadService downloadService;
        boolean z;
        int i2;
        boolean z2;
        String str;
        if (yq2Var.f16933.getState() == 133) {
            if (yq2Var.f16932) {
                return;
            } else {
                yq2Var.f16932 = true;
            }
        } else if (yq2Var.f16933.getState() == 136) {
            if (yq2Var.f16936) {
                return;
            } else {
                yq2Var.f16936 = true;
            }
        } else if (yq2Var.f16933.getState() == 134) {
            if (yq2Var.f16937) {
                return;
            } else {
                yq2Var.f16937 = true;
            }
        } else if (yq2Var.f16933.getState() != 137 || yq2Var.f16934) {
            return;
        } else {
            yq2Var.f16934 = true;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        if (this.f17640.get()) {
            if (zw1.m10435(this, false)) {
                downloadService = this;
                downloadService.m10657(yq2Var.f16933);
            }
            String m10609 = m10609(atomicBoolean, sb, sb2, atomicInteger);
            z = atomicBoolean.get();
            i2 = atomicInteger.get();
            str = m10609;
            z2 = true;
            int i3 = i2;
            downloadService = this;
            rz0.m8931(downloadService, str, sb, sb2, z2, z, i3, true);
            downloadService.m10657(yq2Var.f16933);
        }
        if (!d43.m4567(getApplicationContext()).f11031) {
            downloadService = this;
            rz0.m9060(downloadService, yq2Var.f16933);
            downloadService.m10657(yq2Var.f16933);
        }
        String m106092 = m10609(atomicBoolean, sb, sb2, atomicInteger);
        z = atomicBoolean.get();
        i2 = atomicInteger.get();
        z2 = false;
        str = m106092;
        int i32 = i2;
        downloadService = this;
        rz0.m8931(downloadService, str, sb, sb2, z2, z, i32, true);
        downloadService.m10657(yq2Var.f16933);
    }

    /* renamed from: ۦۜۧ, reason: contains not printable characters */
    public final void m10645(yq2 yq2Var) {
        DownloadInfo downloadInfo = yq2Var.f16933;
        downloadInfo.getUUID();
        downloadInfo.getTorrent().setNewTrackers(null);
        om2 om2Var = (om2) t80.m9252().m9257().f9939;
        om2Var.getClass();
        try {
            ((cz) om2Var.f10826).getWritableDatabase().execSQL("update downloads set new_trackers = '' where upper(tag) = ?", new Object[]{downloadInfo.getUUID().toUpperCase(Locale.ROOT)});
        } catch (Exception unused) {
        }
        try {
            ArrayList<Tracker> trackersList = downloadInfo.getTorrent().getTrackersList();
            Intent intent = new Intent("com.turbr00t.idm:ACTION_TRACKER_REPLACED");
            intent.putExtra("extra_download_info_uuid", downloadInfo.getUUID());
            intent.putExtra("extra_tracker_list", trackersList);
            sendBroadcast(intent);
            trackersList.clear();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: ۦۜۨ, reason: contains not printable characters */
    public final void m10646(yq2 yq2Var, long j) {
        DownloadInfo downloadInfo = yq2Var.f16933;
        if (m10676(downloadInfo.getUUID(), (ym) this.f17641.get(downloadInfo.getUUID()), j)) {
            m10614("torrent_stale_event", "event=seed_start");
            return;
        }
        if (!this.f17645.get() && j != 0 && j != Long.MIN_VALUE && m10682(downloadInfo.getUUID()) == j) {
            try {
                mz m10681 = m10681();
                String uuid = downloadInfo.getUUID();
                SQLiteStatement compileStatement = ((SQLiteDatabase) m10681.f9939).compileStatement("UPDATE download_service_work SET flags = flags | 4 WHERE tag = ? AND token = ?");
                try {
                    compileStatement.bindString(1, mz.m7346(uuid));
                    compileStatement.bindLong(2, j);
                    if (compileStatement.executeUpdateDelete() > 0) {
                        m10614("work_seeding", "id=" + downloadInfo.getId());
                    }
                } finally {
                    compileStatement.close();
                }
            } catch (RuntimeException e) {
                m10615("work_seed_failed", e);
            }
        }
        if (!this.f17640.get()) {
            ox0 m4567 = d43.m4567(getApplicationContext());
            String str = m4567.f10952 ? m4567.f11035 : "";
            ox0 m45672 = d43.m4567(getApplicationContext());
            m10642(m45672.f11006 ? m45672.f11044 : 0L, str);
        }
        if (!d43.m4567(getApplicationContext()).m7979(getApplicationContext()) || !d43.m4567(getApplicationContext()).f11148) {
            this.f17648.m4070(downloadInfo);
        } else {
            StringBuilder sb = new StringBuilder();
            this.f17648.m4068(Html.fromHtml(sb.toString()), m10606(sb));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01b0, code lost:
    
        if (r6 != null) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d6 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018e A[Catch: all -> 0x0251, TryCatch #0 {all -> 0x0251, blocks: (B:31:0x00db, B:32:0x00df, B:34:0x00e5, B:36:0x00f3, B:38:0x00fd, B:40:0x0118, B:42:0x011e, B:47:0x0104, B:49:0x0108, B:50:0x010c, B:52:0x0110, B:56:0x0122, B:57:0x012a, B:59:0x0130, B:61:0x013e, B:63:0x0148, B:65:0x0163, B:67:0x0169, B:71:0x0176, B:73:0x017c, B:75:0x01b2, B:78:0x01b9, B:80:0x01bf, B:82:0x01c7, B:84:0x01d3, B:92:0x0184, B:94:0x018e, B:96:0x0196, B:98:0x01a0, B:100:0x01ac, B:104:0x014f, B:106:0x0153, B:107:0x0157, B:109:0x015b, B:113:0x01d8), top: B:30:0x00db }] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* renamed from: ۦۜ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m10647(long j, boolean z) {
        ?? r11;
        int i2;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        Iterator it3;
        qc0 qc0Var;
        boolean z2;
        HashMap hashMap = new HashMap();
        HashSet hashSet = new HashSet();
        synchronized (this.f17692) {
            int i3 = 0;
            if (j >= 0) {
                if (this.f17673.get() != j) {
                    return false;
                }
            }
            HashMap hashMap2 = new HashMap(this.f17686);
            m10689("pause_all");
            v90 v90Var = (v90) this.f17685.get();
            this.f17684 = Math.max(this.f17684, (v90Var == null || v90Var.f15078) ? this.f17681.incrementAndGet() : v90Var.f15079);
            m10614("pause_all", "scheduler=" + z);
            if (z) {
                m10692(false, true);
            }
            this.f17646.set(true);
            ArrayList m10269 = this.f17643.m10269();
            Iterator it4 = m10269.iterator();
            while (it4.hasNext()) {
                DownloadInfo downloadInfo = (DownloadInfo) it4.next();
                hashSet.add(downloadInfo.getUUID());
                this.f17643.m10255(downloadInfo.getUUID());
            }
            for (Map.Entry entry : this.f17641.entrySet()) {
                if (!((ym) entry.getValue()).mo5748().isDeleting()) {
                    hashMap.put((String) entry.getKey(), (ym) entry.getValue());
                    m10269.add(((ym) entry.getValue()).mo5748());
                }
            }
            try {
                Iterator it5 = hashSet.iterator();
                while (it5.hasNext()) {
                    String str = (String) it5.next();
                    if (this.f17642.containsKey(str)) {
                        Object obj = this.f17642.get(str);
                        DownloadInfo mo5748 = obj instanceof ym ? ((ym) obj).mo5748() : obj instanceof DownloadInfo ? (DownloadInfo) obj : obj instanceof yq2 ? ((yq2) obj).f16933 : null;
                        if (mo5748 != null && !mo5748.isTorrent()) {
                            mo5748.setState(106);
                        }
                    }
                }
                for (String str2 : hashMap.keySet()) {
                    if (this.f17642.containsKey(str2)) {
                        Object obj2 = this.f17642.get(str2);
                        DownloadInfo mo57482 = obj2 instanceof ym ? ((ym) obj2).mo5748() : obj2 instanceof DownloadInfo ? (DownloadInfo) obj2 : obj2 instanceof yq2 ? ((yq2) obj2).f16933 : null;
                        if (mo57482 != null) {
                            if (!mo57482.isTorrent()) {
                                if (mo57482.getState() == 111) {
                                    z2 = true;
                                    if (mo57482 != null || !mo57482.isSystemDownload() || !this.f17644.containsKey(str2)) {
                                        if (t80.m9252().m9273(str2)) {
                                            if (hashMap.get(str2) instanceof z90) {
                                                ((z90) hashMap.get(str2)).f17193 = true;
                                            }
                                            if (mo57482 != null && !m10577((ym) hashMap.get(str2))) {
                                                mo57482.setState(106);
                                            }
                                        }
                                        if (!z2 && mo57482 != null && mo57482.isPaused() && !this.f17640.get() && !d43.m4567(getApplicationContext()).f11031) {
                                            rz0.m9060(this, mo57482);
                                        }
                                    }
                                    mo57482.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                                    if (!z2) {
                                        rz0.m9060(this, mo57482);
                                    }
                                }
                            }
                        }
                        z2 = false;
                        if (mo57482 != null) {
                        }
                        if (t80.m9252().m9273(str2)) {
                        }
                        if (!z2) {
                        }
                    }
                }
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                try {
                    StringBuilder sb = new StringBuilder();
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        AtomicInteger atomicInteger = new AtomicInteger(0);
                        r11 = this.f17640.get();
                        try {
                            if (r11 == 0) {
                                ArrayList arrayList2 = m10269;
                                i2 = 112;
                                i3 = 106;
                                r11 = arrayList2;
                                if (d43.m4567(getApplicationContext()).f11031) {
                                    rz0.m8931(this, m10609(atomicBoolean, sb, sb2, atomicInteger), sb, sb2, false, atomicBoolean.get(), atomicInteger.get(), true);
                                    r11 = arrayList2;
                                }
                            } else if (d43.m4625(getApplicationContext(), false).isNotificationDisabled()) {
                                r11 = m10269;
                                i2 = 112;
                                i3 = 106;
                            } else {
                                r11 = m10269;
                                try {
                                    i2 = 112;
                                } catch (Throwable unused) {
                                    i2 = 112;
                                    i3 = 106;
                                    arrayList = new ArrayList();
                                    HashSet hashSet2 = new HashSet();
                                    it = r11.iterator();
                                    while (it.hasNext()) {
                                    }
                                    t80.m9252().m9257().m7426(arrayList, hashMap2);
                                    m10659();
                                    ArrayList arrayList3 = new ArrayList();
                                    it2 = r11.iterator();
                                    while (it2.hasNext()) {
                                    }
                                    it3 = arrayList3.iterator();
                                    while (it3.hasNext()) {
                                    }
                                    int i4 = 0;
                                    ct1 ct1Var = this.f17648;
                                    ct1Var.getClass();
                                    ct1Var.f3846.post(new at1(ct1Var, i4));
                                    m10652(false, true);
                                    return true;
                                }
                                try {
                                    try {
                                        i3 = 106;
                                        rz0.m8931(this, m10609(atomicBoolean, sb, sb2, atomicInteger), sb, sb2, true, atomicBoolean.get(), atomicInteger.get(), true);
                                        r11 = r11;
                                    } catch (Throwable unused2) {
                                        i3 = 106;
                                    }
                                } catch (Throwable unused3) {
                                    i3 = 106;
                                    arrayList = new ArrayList();
                                    HashSet hashSet22 = new HashSet();
                                    it = r11.iterator();
                                    while (it.hasNext()) {
                                    }
                                    t80.m9252().m9257().m7426(arrayList, hashMap2);
                                    m10659();
                                    ArrayList arrayList32 = new ArrayList();
                                    it2 = r11.iterator();
                                    while (it2.hasNext()) {
                                    }
                                    it3 = arrayList32.iterator();
                                    while (it3.hasNext()) {
                                    }
                                    int i42 = 0;
                                    ct1 ct1Var2 = this.f17648;
                                    ct1Var2.getClass();
                                    ct1Var2.f3846.post(new at1(ct1Var2, i42));
                                    m10652(false, true);
                                    return true;
                                }
                            }
                            this.f17642.clear();
                        } catch (Throwable unused4) {
                        }
                    } catch (Throwable unused5) {
                        r11 = m10269;
                    }
                } catch (Throwable unused6) {
                    r11 = m10269;
                    i3 = 106;
                    i2 = 112;
                }
            } catch (Throwable unused7) {
                r11 = m10269;
                i2 = 112;
                i3 = 106;
            }
            arrayList = new ArrayList();
            HashSet hashSet222 = new HashSet();
            it = r11.iterator();
            while (it.hasNext()) {
                DownloadInfo downloadInfo2 = (DownloadInfo) it.next();
                if (!downloadInfo2.isTorrent() && hashSet222.add(downloadInfo2.getUUID()) && (hashMap.get(downloadInfo2.getUUID()) == null || !downloadInfo2.isSystemDownload())) {
                    arrayList.add(downloadInfo2.getUUID());
                }
            }
            try {
                t80.m9252().m9257().m7426(arrayList, hashMap2);
            } catch (Throwable unused8) {
            }
            m10659();
            ArrayList arrayList322 = new ArrayList();
            it2 = r11.iterator();
            while (it2.hasNext()) {
                DownloadInfo downloadInfo3 = (DownloadInfo) it2.next();
                String uuid = downloadInfo3.getUUID();
                ym ymVar = (ym) hashMap.get(uuid);
                ym ymVar2 = (ym) this.f17641.get(uuid);
                if (ymVar == null) {
                    if (ymVar2 != null) {
                    }
                } else if (ymVar2 != ymVar) {
                    if ((ymVar2 instanceof ha0) && m10578(ymVar2) == m10578(ymVar)) {
                    }
                }
                if (downloadInfo3.isTorrent()) {
                    arrayList322.add(downloadInfo3);
                } else {
                    if (ymVar != null) {
                        ymVar.mo5746();
                    }
                    downloadInfo3.resetRetries();
                    if (hashSet.contains(uuid)) {
                        downloadInfo3.setState(i3);
                    } else if (downloadInfo3.isSystemDownload()) {
                        try {
                            if (!m10640(downloadInfo3)) {
                                ymVar.mo5751();
                                t80.m9252().m9257().m7425(downloadInfo3);
                            }
                        } catch (RuntimeException unused9) {
                        }
                    } else if (t80.m9252().m9273(uuid)) {
                        m10657(ymVar.mo5748().setState(i2));
                        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) t80.m9252().f13865;
                        if (concurrentHashMap.containsKey(uuid) && (qc0Var = (qc0) concurrentHashMap.get(uuid)) != null && qc0Var.m8448()) {
                            qc0Var.m8462(true);
                        }
                    } else if (!m10577(ymVar) && this.f17641.remove(uuid, ymVar)) {
                        downloadInfo3.setState(i3);
                        m10694(ymVar, uuid);
                    }
                }
            }
            it3 = arrayList322.iterator();
            while (it3.hasNext()) {
                DownloadInfo downloadInfo4 = (DownloadInfo) it3.next();
                ym ymVar3 = (ym) hashMap.get(downloadInfo4.getUUID());
                ym ymVar4 = (ym) this.f17641.get(downloadInfo4.getUUID());
                if (ymVar3 != null) {
                    if (ymVar4 != ymVar3) {
                        if ((ymVar4 instanceof ha0) && m10578(ymVar4) == m10578(ymVar3)) {
                        }
                    }
                    m10648(ymVar3 != null ? 0L : m10578(ymVar3), downloadInfo4, false);
                } else if (ymVar4 == null) {
                    m10648(ymVar3 != null ? 0L : m10578(ymVar3), downloadInfo4, false);
                }
            }
            int i422 = 0;
            ct1 ct1Var22 = this.f17648;
            ct1Var22.getClass();
            try {
                ct1Var22.f3846.post(new at1(ct1Var22, i422));
            } catch (Throwable unused10) {
            }
            m10652(false, true);
            return true;
        }
    }

    /* renamed from: ۦۜ۬, reason: contains not printable characters */
    public final void m10648(long j, DownloadInfo downloadInfo, boolean z) {
        kr2 kr2Var = this.f17650;
        if (!downloadInfo.isTorrent() || !d43.f4106.get()) {
            kr2Var = null;
        } else if (kr2Var == null) {
            kr2Var = kr2.m6591();
        }
        kr2 kr2Var2 = kr2Var;
        String hash = downloadInfo.getHash();
        if (kr2Var2 != null && !kr2Var2.f8542.m8088(hash)) {
            return;
        }
        try {
            m10639(downloadInfo, z, kr2Var2, j);
            if (kr2Var2 != null) {
                kr2Var2.m6603(hash);
            }
        } finally {
        }
    }

    /* renamed from: ۦ۟ۗ, reason: contains not printable characters */
    public final void m10649(long j, String str, String str2) {
        DownloadService downloadService;
        if (j == 0 || !this.f17686.remove(str, Long.valueOf(j))) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            m10589(j, str, str2);
            return;
        }
        try {
            downloadService = this;
            try {
                this.f17649.execute(new c90(new b90(downloadService, str, j, str2), "Work release"));
            } catch (RuntimeException e) {
                e = e;
                downloadService.m10615("work_release_rejected", e);
            }
        } catch (RuntimeException e2) {
            e = e2;
            downloadService = this;
        }
    }

    /* renamed from: ۦ۟ۘ, reason: contains not printable characters */
    public final void m10650(long j, DownloadInfo downloadInfo, boolean z) {
        DownloadManager downloadManager;
        f17631.incrementAndGet();
        String uuid = downloadInfo.getUUID();
        if (downloadInfo.getSystemDownloadId() == j) {
            downloadInfo.setSystemDownloadId(-1L);
        }
        ConcurrentHashMap concurrentHashMap = this.f17644;
        u90 u90Var = (u90) concurrentHashMap.get(uuid);
        if (u90Var == null || u90Var.f14514 == j) {
            concurrentHashMap.remove(uuid);
        }
        ym ymVar = (ym) this.f17641.get(uuid);
        if (ymVar != null && ymVar.mo5748().getSystemDownloadId() == j) {
            ymVar.mo5748().setSystemDownloadId(-1L);
        }
        if (!z || (downloadManager = (DownloadManager) getSystemService("download")) == null) {
            return;
        }
        try {
            downloadManager.remove(j);
        } catch (RuntimeException unused) {
        }
    }

    /* renamed from: ۦ۟ۙ, reason: contains not printable characters */
    public final void m10651(DownloadInfo downloadInfo) {
        DownloadService downloadService;
        String m10609;
        boolean z;
        int i2;
        boolean z2;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        if (this.f17640.get()) {
            if (zw1.m10435(this, false)) {
                downloadService = this;
            } else {
                String m106092 = m10609(atomicBoolean, sb, sb2, atomicInteger);
                z = atomicBoolean.get();
                i2 = atomicInteger.get();
                z2 = true;
                m10609 = m106092;
                int i3 = i2;
                downloadService = this;
                rz0.m8931(downloadService, m10609, sb, sb2, z2, z, i3, true);
            }
        } else if (d43.m4567(getApplicationContext()).f11031) {
            m10609 = m10609(atomicBoolean, sb, sb2, atomicInteger);
            z = atomicBoolean.get();
            i2 = atomicInteger.get();
            z2 = false;
            int i32 = i2;
            downloadService = this;
            rz0.m8931(downloadService, m10609, sb, sb2, z2, z, i32, true);
        } else {
            downloadService = this;
            rz0.m9060(downloadService, downloadInfo);
        }
        if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext()) && d43.m4567(downloadService.getApplicationContext()).f11148) {
            StringBuilder sb3 = new StringBuilder();
            downloadService.f17648.m4068(Html.fromHtml(sb3.toString()), downloadService.m10606(sb3));
        } else {
            downloadService.f17648.m4070(downloadInfo);
        }
        downloadService.m10657(downloadInfo);
    }

    /* renamed from: ۦ۟ۛ, reason: contains not printable characters */
    public final void m10652(boolean z, boolean z2) {
        int i2 = 0;
        this.f17646.set(false);
        try {
            HashMap hashMap = new HashMap();
            for (ym ymVar : this.f17641.values()) {
                hashMap.put(Integer.valueOf(ymVar.mo5748().getId()), new IntegerPair(ymVar.mo5748().getState(), ymVar.mo5748().getRetries()));
            }
            try {
                this.f17643.m10268(new z80(hashMap, i2));
            } catch (Throwable unused) {
            }
            Intent intent = new Intent();
            intent.setAction(z ? "com.turbr00t.idm:action_download_state_broad_cast_minimal" : "com.turbr00t.idm:action_download_state_broad_cast");
            Bundle bundle = new Bundle();
            int[] iArr = new int[hashMap.size()];
            int[] iArr2 = new int[hashMap.size()];
            int[] iArr3 = new int[hashMap.size()];
            int i3 = -1;
            for (Map.Entry entry : hashMap.entrySet()) {
                i3++;
                iArr[i3] = ((Integer) entry.getKey()).intValue();
                iArr2[i3] = ((IntegerPair) entry.getValue()).f17888;
                iArr3[i3] = ((IntegerPair) entry.getValue()).f17889;
            }
            bundle.putIntArray("ids", iArr);
            bundle.putIntArray("states", iArr2);
            bundle.putIntArray("retries", iArr3);
            intent.putExtra("result", bundle);
            sendBroadcast(intent);
            hashMap.clear();
        } catch (Throwable unused2) {
        }
        if (z2) {
            m10643();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [i.mq1, i.iq1] */
    /* renamed from: ۦ۟ۜ, reason: contains not printable characters */
    public final void m10653(DownloadInfo downloadInfo, q80 q80Var) {
        String m8371 = q80Var.m8371(this, false, downloadInfo.getLength(), downloadInfo);
        Context applicationContext = getApplicationContext();
        rz0.m9022(this);
        kq1 kq1Var = new kq1(applicationContext, "idm_plus_download_notification");
        ?? mq1Var = new mq1();
        mq1Var.f7400 = kq1.m6569(m8371);
        kq1Var.m6573(mq1Var);
        if (d43.m4567(getApplicationContext()).f11371) {
            kq1Var.f8512 = -1;
        }
        kq1Var.f8519 = kq1.m6569(getString(R.string.move_files_download_completion));
        kq1Var.f8520 = kq1.m6569(m8371);
        int m9246 = t8.m9246(getApplicationContext());
        Notification notification = kq1Var.f8530;
        notification.icon = m9246;
        kq1Var.m6574(2, false);
        kq1Var.m6574(16, true);
        kq1Var.m6574(8, true);
        notification.when = System.currentTimeMillis();
        rq1 rq1Var = new rq1(getApplicationContext());
        if (Build.VERSION.SDK_INT >= 31) {
            kq1Var.f8531 = 1;
        }
        rq1Var.m8886(downloadInfo.getUUID(), downloadInfo.getId(), kq1Var.m6578());
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0277, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 31) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* renamed from: ۦ۟۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10654(boolean z, boolean z2) {
        kq1 kq1Var;
        boolean z3;
        ?? r8;
        boolean z4;
        try {
            this.f17663 = null;
            if (!z) {
                new rq1(getApplicationContext()).m8885(1);
                if (!d43.m4567(getApplicationContext()).f11043 || d43.m4567(getApplicationContext()).f11031) {
                    return;
                }
                Context applicationContext = getApplicationContext();
                rz0.m9022(this);
                kq1Var = new kq1(applicationContext, "idm_plus_download_service_notification");
                kq1Var.f8519 = kq1.m6569(getString(R.string.started));
                kq1Var.m6574(8, true);
                kq1Var.f8530.icon = t8.m9246(getApplicationContext());
                if (d43.m4567(getApplicationContext()).f11371) {
                    kq1Var.f8512 = -1;
                }
                eq1 eq1Var = new eq1(R.drawable.ic_action_ic_close, getString(R.string.exit).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 9, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_exit_service"), 201326592));
                eq1 eq1Var2 = new eq1(R.drawable.ic_action_ic_start, getString(R.string.start_all).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 10, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_start_all"), 201326592));
                eq1 eq1Var3 = new eq1(R.drawable.ic_action_ic_stop, getString(R.string.stop_all).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 11, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_stop_all_notification"), 201326592));
                Bundle bundle = eq1Var.f5188;
                if (bundle != null) {
                    z3 = true;
                    bundle.putBoolean("pause", true);
                } else {
                    z3 = true;
                }
                Bundle bundle2 = eq1Var3.f5188;
                if (bundle2 != null) {
                    bundle2.putBoolean("pause", z3);
                }
                kq1Var.m6576(eq1Var);
                kq1Var.m6576(eq1Var2);
                kq1Var.m6576(eq1Var3);
                kq1Var.f8530.when = 0L;
                kq1Var.f8524 = PendingIntent.getActivity(getApplicationContext(), 0, new Intent(getApplicationContext(), (Class<?>) MainActivity.class).setAction(Long.toString(System.currentTimeMillis())), 201326592);
            } else {
                if (!z2 && !rz0.m9072(getApplicationContext())) {
                    return;
                }
                Context applicationContext2 = getApplicationContext();
                rz0.m9022(this);
                kq1Var = new kq1(applicationContext2, "idm_plus_download_service_notification");
                kq1Var.f8530.icon = t8.m9246(getApplicationContext());
                if (d43.m4567(getApplicationContext()).f11371) {
                    kq1Var.f8512 = -1;
                }
                kq1Var.f8530.when = System.currentTimeMillis();
                kq1Var.m6570(getString(R.string.started));
                kq1Var.m6572();
                eq1 eq1Var4 = new eq1(R.drawable.ic_action_ic_close, getString(R.string.exit).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 6, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_exit_service"), 201326592));
                eq1 eq1Var5 = new eq1(R.drawable.ic_action_ic_start, getString(R.string.start_all).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 7, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_start_all"), 201326592));
                eq1 eq1Var6 = new eq1(R.drawable.ic_action_ic_stop, getString(R.string.stop_all).toUpperCase(getResources().getConfiguration().locale), PendingIntent.getService(getApplicationContext(), 8, new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_stop_all_notification"), 201326592));
                Bundle bundle3 = eq1Var4.f5188;
                if (bundle3 != null) {
                    z4 = true;
                    bundle3.putBoolean("pause", true);
                } else {
                    z4 = true;
                }
                Bundle bundle4 = eq1Var6.f5188;
                if (bundle4 != null) {
                    bundle4.putBoolean("pause", z4);
                }
                kq1Var.m6576(eq1Var4);
                kq1Var.m6576(eq1Var5);
                kq1Var.m6576(eq1Var6);
                kq1Var.f8524 = PendingIntent.getActivity(getApplicationContext(), 0, new Intent(getApplicationContext(), (Class<?>) MainActivity.class).setAction(Long.toString(System.currentTimeMillis())), 201326592);
                if (Build.VERSION.SDK_INT >= 31) {
                    r8 = 1;
                    kq1Var.f8531 = 1;
                }
                r8 = 1;
            }
            startForeground(r8, kq1Var.m6578());
            this.f17676.set(r8);
            m10614("foreground_promoted", "");
        } catch (Exception e) {
            m10615("foreground_promotion_failed", e);
        }
    }

    /* renamed from: ۦ۟ۤ, reason: contains not printable characters */
    public final void m10655(v90 v90Var, Runnable runnable) {
        ThreadLocal threadLocal = this.f17685;
        v90 v90Var2 = (v90) threadLocal.get();
        threadLocal.set(v90Var);
        try {
            runnable.run();
            if (v90Var2 == null) {
                threadLocal.remove();
            } else {
                threadLocal.set(v90Var2);
            }
        } catch (Throwable th) {
            if (v90Var2 == null) {
                threadLocal.remove();
            } else {
                threadLocal.set(v90Var2);
            }
            throw th;
        }
    }

    /* renamed from: ۦ۟ۥ, reason: contains not printable characters */
    public final boolean m10656(DownloadInfo downloadInfo) {
        mz m9257;
        try {
            m9257 = t80.m9252().m9257();
        } catch (SQLiteException e) {
            m10615("torrent_error_row_unreadable", e);
        }
        synchronized (m9257) {
            if (!((om2) m9257.f9939).m7710(downloadInfo.getUUID())) {
                return false;
            }
            m9257.m7425(downloadInfo);
            return true;
        }
    }

    /* renamed from: ۦ۟ۦ, reason: contains not printable characters */
    public final void m10657(DownloadInfo downloadInfo) {
        try {
            Intent intent = new Intent();
            intent.setAction("com.turbr00t.idm:action_download_broad_cast");
            intent.putExtra("extra_download_info", downloadInfo.clone(true));
            sendBroadcast(intent);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦ۟۫, reason: contains not printable characters */
    public final boolean m10658(mz mzVar, ta0 ta0Var, boolean z) {
        long j = ta0Var.f13899;
        String str = ta0Var.f13901;
        try {
            mzVar.m7364(j, str);
            return true;
        } catch (RuntimeException e) {
            m10615("recovery_release_failed", e);
            if (!z) {
                m10635(Collections.singletonMap(str, Long.valueOf(j)));
            }
            return false;
        }
    }

    /* renamed from: ۦ۟۬, reason: contains not printable characters */
    public final void m10659() {
        synchronized (this.f17692) {
            try {
                m10681().m7439(m10680().m8112(null).f5708);
            } catch (IOException | RuntimeException e) {
                m10615("work_clear_failed", e);
            }
        }
    }

    /* renamed from: ۦ۠ۖ, reason: contains not printable characters */
    public final boolean m10660(ym ymVar, String str) {
        v90 m10594 = m10594();
        if (m10594.f15078) {
            m10594 = new v90(m10594.f15079, 0L, false);
        }
        ba0 ba0Var = new ba0(ymVar, m10594);
        a90 a90Var = new a90(1);
        ConcurrentHashMap concurrentHashMap = this.f17682;
        concurrentHashMap.merge(str, ba0Var, a90Var);
        if (m10580(ymVar, (ym) this.f17641.get(str))) {
            return true;
        }
        return true ^ concurrentHashMap.remove(str, ba0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f0, code lost:
    
        if (r8 == null) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.content.Context, idm.internet.download.manager.DownloadService] */
    /* JADX WARN: Type inference failed for: r8v18, types: [i.ym] */
    /* renamed from: ۦ۠ۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m10661(mz mzVar, ta0 ta0Var, ArrayList arrayList, ArrayList arrayList2) {
        kr2 kr2Var;
        t80 m9252 = t80.m9252();
        String str = ta0Var.f13901;
        int i2 = ta0Var.f13900;
        long j = ta0Var.f13894;
        DownloadInfo m7385 = ((mz) m9252.f13863).m7385(str);
        if (m7385 == null) {
            m10658(mzVar, ta0Var, false);
            return false;
        }
        if (j > 0) {
            this.f17640.set(true);
            this.f17675.set(j);
            m7385.setFromScheduler(true);
            Scheduler m4625 = d43.m4625(getApplicationContext(), false);
            m7385.setWifiOnlyScheduler(m4625.isWifi());
            m7385.setDownLimitScheduler(m4625.getDownLimit(true));
        }
        this.f17686.put(m7385.getUUID(), Long.valueOf(ta0Var.f13899));
        m10614("work_restore", "id=" + m7385.getId() + " operation=" + i2 + " provider=" + m7385.isSystemDownload());
        boolean z = ta0Var.f13896;
        ConcurrentHashMap concurrentHashMap = this.f17642;
        yy yyVar = this.f17643;
        if (z) {
            m10618();
            m10598(true);
            m10596(true);
            yyVar.m10257(m7385.getUUID(), m7385);
            concurrentHashMap.put(m7385.getUUID(), m7385);
            m10657(m7385.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_viewInflaterClass));
            arrayList.add(m7385.getUUID());
        } else {
            if (i2 != 2) {
                if (i2 == 1) {
                    int i3 = ta0Var.f13902;
                    m10629(m7385, i3 & 1, (i3 & 2) != 0);
                } else if (!m7385.isDecryptStateAny()) {
                    if (m7385.isMergeStateAny(true, true)) {
                        m10629(m7385, false, false);
                    } else if (!this.f17645.get()) {
                        z90 z90Var = null;
                        if (m7385.isTorrent()) {
                            kr2Var = this.f17650;
                            if (kr2Var == null && d43.f4106.get()) {
                                int[] iArr = kr2.f8537;
                                kr2Var = gr2.f6290;
                            }
                        } else {
                            kr2Var = null;
                        }
                        m10618();
                        m10598(true);
                        m10596(true);
                        m10654(false, false);
                        m7385.setRetriedInSession(false);
                        boolean m10628 = m10628(m7385);
                        if (m10597(m7385, 0, 0, m10628)) {
                            if (m10628) {
                                yyVar.m10257(m7385.getUUID(), m7385);
                                m7385.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_viewInflaterClass);
                                concurrentHashMap.put(m7385.getUUID(), m7385);
                            } else if (kr2Var != null) {
                                m7385.setState(102);
                                yq2 yq2Var = new yq2(getApplicationContext(), kr2Var, m7385);
                                ?? m10636 = m10636(m7385.getUUID(), yq2Var, m10682(m7385.getUUID()));
                                concurrentHashMap.put(m7385.getUUID(), yq2Var);
                                z90Var = m10636;
                            } else {
                                z90Var = new z90(this, m7385, getApplicationContext());
                                this.f17641.put(m7385.getUUID(), z90Var);
                                concurrentHashMap.put(m7385.getUUID(), z90Var);
                            }
                            if (z90Var != null) {
                                this.f17638.put(m7385.getUUID(), z90Var);
                            }
                            arrayList2.add(new ca0(m7385, z90Var, m10682(m7385.getUUID())));
                        }
                    }
                }
            }
            m10595(m7385);
        }
        return true;
    }

    /* renamed from: ۦ۠ۘ, reason: contains not printable characters */
    public final void m10662(String str, v90 v90Var) {
        if (this.f17645.get()) {
            return;
        }
        try {
            Intent intent = new Intent(getApplicationContext(), (Class<?>) DownloadService.class);
            intent.setAction("com.turbr00t.idm:action_download");
            intent.putExtra("extra_download_info_uuid", str);
            if (!v90Var.f15078) {
                intent.putExtra("asked_request", v90Var.f15079);
            }
            rz0.m9082(getApplicationContext(), intent);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦ۠ۙ, reason: contains not printable characters */
    public final void m10663(DownloadInfo downloadInfo, kr2 kr2Var) {
        synchronized (this.f17692) {
            if (m10590(downloadInfo.getUUID()) || !m10597(downloadInfo, 0, 0, false)) {
                return;
            }
            long m10682 = m10682(downloadInfo.getUUID());
            ym m10636 = m10636(downloadInfo.getUUID(), new yq2(getApplicationContext(), kr2Var, downloadInfo), m10682);
            v90 v90Var = (v90) this.f17685.get();
            final long j = (v90Var == null || v90Var.f15078) ? 0L : v90Var.f15079;
            this.f17707.computeIfPresent(downloadInfo.getUUID(), new BiFunction() { // from class: i.y80
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    Long l = (Long) obj2;
                    kr2 kr2Var2 = DownloadService.f17625;
                    if (l.longValue() <= j) {
                        return null;
                    }
                    return l;
                }
            });
            ym ymVar = (ym) this.f17641.get(downloadInfo.getUUID());
            if (ymVar == m10636 || ((ymVar instanceof ha0) && m10578(ymVar) == m10682)) {
                kr2Var.m6600(downloadInfo, m10682);
            }
        }
    }

    /* renamed from: ۦ۠ۚ, reason: contains not printable characters */
    public final void m10664(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        z4 z4Var = new z4(21, this, arrayList);
        try {
            m10612(new c90(z4Var, "Restore start"), this.f17649);
        } catch (Throwable unused) {
            this.f17658.incrementAndGet();
            z4Var.run();
        }
    }

    /* renamed from: ۦ۠ۛ, reason: contains not printable characters */
    public final void m10665(String str, va3 va3Var, boolean z, boolean z2) {
        v90 m10594 = m10594();
        this.O.incrementAndGet();
        new r90(this, va3Var, str, z, d43.m4567(getApplicationContext()).f11013, m10594, z2).execute();
    }

    /* renamed from: ۦ۠ۜ, reason: contains not printable characters */
    public final void m10666(String str, va3 va3Var, boolean z, boolean z2) {
        this.O.incrementAndGet();
        new t90(this, va3Var, str, z, d43.m4567(getApplicationContext()).f11013, z2).execute();
    }

    /* renamed from: ۦ۠۟, reason: contains not printable characters */
    public final boolean m10667(String str) {
        Long l = (Long) this.f17707.get(str);
        if (l == null || l.longValue() <= this.f17684) {
            return false;
        }
        Long l2 = (Long) this.f17683.get(str);
        return l2 == null || l.longValue() > l2.longValue();
    }

    /* renamed from: ۦ۠۠, reason: contains not printable characters */
    public final void m10668(DownloadInfo downloadInfo, ym ymVar) {
        kr2 m10669 = m10669();
        if (m10669 == null || m10684(downloadInfo.getUUID())) {
            return;
        }
        long m10578 = m10578(ymVar);
        String hash = downloadInfo.getHash();
        if (!m10669.f8542.m8088(hash)) {
            m10696(downloadInfo, ymVar, m10578);
            return;
        }
        try {
            if (this.f17641.get(downloadInfo.getUUID()) == ymVar && !m10669.m6600(downloadInfo, m10578)) {
                m10696(downloadInfo, ymVar, m10578);
            }
        } finally {
            m10669.m6603(hash);
        }
    }

    /* renamed from: ۦ۠ۡ, reason: contains not printable characters */
    public final kr2 m10669() {
        kr2 kr2Var = this.f17650;
        if (kr2Var != null && !kr2Var.f8551.get()) {
            return kr2Var;
        }
        m10616();
        return this.f17650;
    }

    /* JADX WARN: Code restructure failed: missing block: B:355:0x06c4, code lost:
    
        if (m10682(r3.getUUID()) != 0) goto L311;
     */
    /* renamed from: ۦ۠ۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10670(int i2, ArrayList arrayList, boolean z) {
        kr2 kr2Var;
        boolean m10684;
        long j;
        HashSet m7717;
        Set set;
        List m10683;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        HashMap hashMap;
        HashSet m77172;
        kr2 kr2Var2;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        ArrayList arrayList12;
        ArrayList arrayList13;
        ym ymVar;
        DownloadInfo mo5748;
        if (this.f17645.get()) {
            return;
        }
        if (arrayList.size() == 0) {
            this.f17646.set(false);
            m10643();
            return;
        }
        m10618();
        m10598(true);
        m10596(true);
        ArrayList arrayList14 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            DownloadInfo downloadInfo = (DownloadInfo) it.next();
            try {
                ymVar = (ym) this.f17641.get(downloadInfo.getUUID());
            } catch (Throwable unused) {
            }
            if (ymVar != null && (mo5748 = ymVar.mo5748()) != null) {
                arrayList14.add(mo5748);
            }
            arrayList14.add(downloadInfo);
        }
        if (arrayList14.size() > 0) {
            arrayList.clear();
            arrayList.addAll(arrayList14);
            arrayList14.clear();
        }
        if (i2 != -1) {
            try {
                Collections.sort(arrayList, new o80(i2, 0));
            } catch (Throwable unused2) {
            }
        }
        ArrayList<? extends Parcelable> arrayList15 = new ArrayList<>();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            DownloadInfo downloadInfo2 = (DownloadInfo) it2.next();
            if (downloadInfo2.isTorrent()) {
                arrayList15.add(downloadInfo2);
            }
        }
        if (arrayList15.size() > 0) {
            Iterator<? extends Parcelable> it3 = arrayList15.iterator();
            while (it3.hasNext()) {
                ((DownloadInfo) it3.next()).setState(102);
            }
            try {
                Intent intent = new Intent();
                intent.setAction("com.turbr00t.idm:action_download_broad_cast_multi");
                intent.putParcelableArrayListExtra("extra_download_info_list", arrayList15);
                sendBroadcast(intent);
            } catch (Throwable unused3) {
            }
            kr2Var = this.f17650;
            if (kr2Var == null && d43.f4106.get()) {
                int[] iArr = kr2.f8537;
                kr2Var = gr2.f6290;
            }
            arrayList15.clear();
        } else {
            kr2Var = null;
        }
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        ArrayList arrayList18 = new ArrayList();
        ArrayList arrayList19 = new ArrayList();
        List list = Collections.EMPTY_LIST;
        boolean z2 = d43.m4567(getApplicationContext()).f11075;
        v90 v90Var = (v90) this.f17685.get();
        kr2 kr2Var3 = kr2Var;
        long j2 = (v90Var == null || v90Var.f15078) ? 0L : v90Var.f15079;
        long j3 = 0;
        HashMap hashMap2 = new HashMap();
        synchronized (this.f17692) {
            m10684 = m10684(null);
            ArrayList arrayList20 = new ArrayList();
            ArrayList arrayList21 = new ArrayList();
            ArrayList arrayList22 = new ArrayList();
            HashSet hashSet = new HashSet();
            ArrayList arrayList23 = new ArrayList();
            j = j2;
            ArrayList arrayList24 = new ArrayList();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                Iterator it5 = it4;
                DownloadInfo downloadInfo3 = (DownloadInfo) it4.next();
                ArrayList arrayList25 = arrayList18;
                ArrayList arrayList26 = arrayList17;
                ym ymVar2 = (ym) this.f17641.get(downloadInfo3.getUUID());
                if (ymVar2 != null) {
                    if (m10684 || j == 0 || !(ymVar2 instanceof ha0) || m10578(ymVar2) == 0 || m10682(downloadInfo3.getUUID()) != 0) {
                        arrayList11 = arrayList22;
                        arrayList12 = arrayList21;
                        arrayList13 = arrayList20;
                    } else {
                        arrayList13 = arrayList20;
                        if (this.f17638.containsKey(downloadInfo3.getUUID())) {
                            arrayList11 = arrayList22;
                            arrayList12 = arrayList21;
                        } else {
                            arrayList11 = arrayList22;
                            arrayList12 = arrayList21;
                            this.f17707.merge(downloadInfo3.getUUID(), Long.valueOf(j), new a90(0));
                            hashMap2.put(downloadInfo3.getUUID(), ymVar2);
                        }
                    }
                    arrayList16.add(downloadInfo3);
                } else {
                    arrayList11 = arrayList22;
                    arrayList12 = arrayList21;
                    arrayList13 = arrayList20;
                    if (!this.f17643.m10251(downloadInfo3.getUUID())) {
                        if (((Set) t80.m9252().f13864).contains(downloadInfo3.getUUID())) {
                        }
                        if (hashSet.add(downloadInfo3.getUUID())) {
                            if (!m10684) {
                                arrayList23.add(downloadInfo3);
                                arrayList24.add(downloadInfo3.getUUID());
                            } else if (m10682(downloadInfo3.getUUID()) == 0 && !downloadInfo3.isDecryptStateAny() && !downloadInfo3.isMergeStateAny(true, true)) {
                                arrayList19.add(downloadInfo3);
                            }
                        }
                    }
                }
                it4 = it5;
                arrayList18 = arrayList25;
                arrayList17 = arrayList26;
                arrayList20 = arrayList13;
                arrayList22 = arrayList11;
                arrayList21 = arrayList12;
            }
            ArrayList arrayList27 = arrayList22;
            ArrayList arrayList28 = arrayList21;
            ArrayList arrayList29 = arrayList20;
            ArrayList arrayList30 = arrayList17;
            ArrayList arrayList31 = arrayList18;
            if (arrayList24.isEmpty()) {
                set = Collections.EMPTY_SET;
            } else {
                mz m9257 = t80.m9252().m9257();
                synchronized (m9257) {
                    try {
                        m7717 = ((om2) m9257.f9939).m7717(arrayList24, z2);
                    } finally {
                    }
                }
                set = m7717;
            }
            Iterator it6 = arrayList23.iterator();
            int i3 = 0;
            int i4 = 0;
            while (it6.hasNext()) {
                DownloadInfo downloadInfo4 = (DownloadInfo) it6.next();
                if (set.contains(downloadInfo4.getUUID().toUpperCase(Locale.ROOT))) {
                    i3++;
                    arrayList10 = arrayList29;
                    arrayList9 = arrayList27;
                    arrayList8 = arrayList28;
                } else {
                    downloadInfo4.setRetriedInSession(false);
                    downloadInfo4.setFromScheduler(z);
                    downloadInfo4.setWifiOnlyScheduler(z ? d43.m4625(getApplicationContext(), false).isWifi() : downloadInfo4.isWifiOnly());
                    downloadInfo4.setDownLimitScheduler(z ? d43.m4625(getApplicationContext(), false).getDownLimit(true) : -1);
                    arrayList8 = arrayList28;
                    boolean z3 = m10678(downloadInfo4, arrayList8) || this.f17641.size() + arrayList8.size() >= (d43.m4567(getApplicationContext()).f11065 + m10601()) + i4;
                    if (!z3 && downloadInfo4.isTorrent() && kr2Var3 == null) {
                        arrayList10 = arrayList29;
                        arrayList9 = arrayList27;
                    } else {
                        arrayList9 = arrayList27;
                        arrayList9.add(new sa0(downloadInfo4.getUUID(), downloadInfo4.isDecryptStateAny() ? 2 : downloadInfo4.isMergeStateAny(true, true) ? 1 : 0, z3, z ? this.f17675.get() : 0L, m10682(downloadInfo4.getUUID())));
                        arrayList10 = arrayList29;
                        arrayList10.add(downloadInfo4);
                        if (!z3) {
                            arrayList8.add(downloadInfo4);
                            if (m10565(downloadInfo4)) {
                                i4++;
                            }
                        }
                    }
                }
                arrayList28 = arrayList8;
                arrayList29 = arrayList10;
                arrayList27 = arrayList9;
            }
            ArrayList arrayList32 = arrayList29;
            ArrayList arrayList33 = arrayList27;
            if (i3 > 0) {
                m10614("work_settled", "reason=start_all count=" + i3);
            }
            m10683 = m10684 ? m10683(arrayList19) : list;
            long[] m10599 = m10599(arrayList32, arrayList33);
            int i5 = 0;
            while (i5 < arrayList32.size()) {
                if (m10599[i5] != j3) {
                    DownloadInfo downloadInfo5 = (DownloadInfo) arrayList32.get(i5);
                    if (((sa0) arrayList33.get(i5)).f13411) {
                        this.f17643.m10257(downloadInfo5.getUUID(), downloadInfo5);
                        ym ymVar3 = (ym) this.f17641.remove(downloadInfo5.getUUID());
                        if (ymVar3 != null) {
                            ymVar3.mo5746();
                            if (ymVar3 instanceof z90) {
                                ((z90) ymVar3).f17192 = j3;
                            }
                        }
                        downloadInfo5.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_viewInflaterClass);
                        this.f17642.put(downloadInfo5.getUUID(), downloadInfo5);
                    } else {
                        if (downloadInfo5.isTorrent()) {
                            kr2Var2 = kr2Var3;
                            yq2 yq2Var = new yq2(getApplicationContext(), kr2Var2, downloadInfo5);
                            ym m10636 = m10636(downloadInfo5.getUUID(), yq2Var, m10599[i5]);
                            this.f17642.put(downloadInfo5.getUUID(), yq2Var);
                            arrayList7 = arrayList30;
                            arrayList7.add(downloadInfo5);
                            arrayList6 = arrayList31;
                            arrayList6.add(m10636);
                            arrayList5 = arrayList16;
                        } else {
                            kr2Var2 = kr2Var3;
                            arrayList6 = arrayList31;
                            arrayList7 = arrayList30;
                            z90 z90Var = new z90(this, downloadInfo5, getApplicationContext());
                            arrayList5 = arrayList16;
                            if (!this.f17641.containsKey(downloadInfo5.getUUID())) {
                                this.f17641.put(downloadInfo5.getUUID(), z90Var);
                            }
                            this.f17642.put(downloadInfo5.getUUID(), z90Var);
                            arrayList7.add(downloadInfo5);
                            arrayList6.add(z90Var);
                        }
                        i5++;
                        arrayList16 = arrayList5;
                        arrayList30 = arrayList7;
                        arrayList31 = arrayList6;
                        kr2Var3 = kr2Var2;
                        j3 = 0;
                    }
                }
                kr2Var2 = kr2Var3;
                arrayList5 = arrayList16;
                arrayList6 = arrayList31;
                arrayList7 = arrayList30;
                i5++;
                arrayList16 = arrayList5;
                arrayList30 = arrayList7;
                arrayList31 = arrayList6;
                kr2Var3 = kr2Var2;
                j3 = 0;
            }
            arrayList2 = arrayList16;
            arrayList3 = arrayList31;
            arrayList4 = arrayList30;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            DownloadInfo mo57482 = ((ym) entry.getValue()).mo5748();
            if (!m10660((ym) entry.getValue(), (String) entry.getKey()) && mo57482 != null && mo57482.isPaused()) {
                m10662((String) entry.getKey(), m10594());
            }
        }
        if (m10684) {
            arrayList2.clear();
            m10677(m10683);
        }
        ArrayList arrayList34 = new ArrayList();
        ArrayList arrayList35 = new ArrayList();
        Iterator it7 = arrayList2.iterator();
        int i6 = 0;
        while (it7.hasNext()) {
            DownloadInfo downloadInfo6 = (DownloadInfo) it7.next();
            ym ymVar4 = (ym) this.f17641.get(downloadInfo6.getUUID());
            if (ymVar4 != null) {
                if (!downloadInfo6.isTorrent()) {
                    boolean z4 = ymVar4 instanceof z90;
                    DownloadInfo downloadInfo7 = z4 ? ((z90) ymVar4).f17197 : null;
                    if (!this.f17638.containsKey(downloadInfo6.getUUID())) {
                        if (downloadInfo6.isSystemDownload() || !m10563(ymVar4)) {
                            if (!t80.m9252().m9273(downloadInfo6.getUUID()) && !m10577(ymVar4)) {
                                mz m92572 = t80.m9252().m9257();
                                List singletonList = Collections.singletonList(downloadInfo6.getUUID());
                                synchronized (m92572) {
                                    m77172 = ((om2) m92572.f9939).m7717(singletonList, z2);
                                }
                                if (!m77172.isEmpty()) {
                                    hashMap = hashMap2;
                                    m10614("work_settled", "reason=start_all_live id=" + downloadInfo6.getId());
                                } else if (this.f17641.get(downloadInfo6.getUUID()) == ymVar4 && !m10684(downloadInfo6.getUUID())) {
                                    if ((z4 ? ((z90) ymVar4).f17197 : null) == downloadInfo7) {
                                        try {
                                            ymVar4.mo5746();
                                            downloadInfo6.setRetriedInSession(false);
                                            rd0 rd0Var = new rd0(downloadInfo6.clone(false), false);
                                            m10579(ymVar4, rd0Var);
                                            if (downloadInfo6.isDecryptStateAny()) {
                                                t80.m9252().m9261(this, rd0Var, downloadInfo6.getUUID(), ymVar4);
                                            } else if (downloadInfo6.isMergeStateAny(true, true)) {
                                                hashMap = hashMap2;
                                                try {
                                                    t80.m9252().m9268(this, rd0Var, false, false, downloadInfo6.getUUID(), ymVar4);
                                                } catch (Exception unused4) {
                                                }
                                            } else {
                                                hashMap = hashMap2;
                                                m10674(downloadInfo6, rd0Var, ymVar4, false);
                                            }
                                        } catch (Exception unused5) {
                                        }
                                    }
                                }
                                m10657(ymVar4.mo5748());
                                hashMap2 = hashMap;
                            }
                        } else if (m10573(ymVar4) && !m10684(downloadInfo6.getUUID()) && !m10660(ymVar4, downloadInfo6.getUUID())) {
                            m10662(downloadInfo6.getUUID(), m10594());
                        }
                    }
                    hashMap = hashMap2;
                    m10657(ymVar4.mo5748());
                    hashMap2 = hashMap;
                } else if (ymVar4.mo5747() == null || !ymVar4.mo5747().f16929) {
                    arrayList34.add(downloadInfo6);
                } else {
                    arrayList34.add(i6, downloadInfo6);
                    i6++;
                }
            }
            hashMap = hashMap2;
            hashMap2 = hashMap;
        }
        HashMap hashMap3 = hashMap2;
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            DownloadInfo downloadInfo8 = (DownloadInfo) arrayList4.get(i7);
            ym ymVar5 = (ym) arrayList3.get(i7);
            if (ymVar5 != null && this.f17641.get(downloadInfo8.getUUID()) == ymVar5 && !m10684(downloadInfo8.getUUID())) {
                if (downloadInfo8.isTorrent()) {
                    arrayList35.add(Integer.valueOf(i7));
                } else {
                    rd0 rd0Var2 = new rd0(downloadInfo8.clone(false), false);
                    m10579(ymVar5, rd0Var2);
                    try {
                        if (downloadInfo8.isDecryptStateAny()) {
                            t80.m9252().m9261(this, rd0Var2, downloadInfo8.getUUID(), ymVar5);
                        } else if (downloadInfo8.isMergeStateAny(true, true)) {
                            t80.m9252().m9268(this, rd0Var2, false, false, downloadInfo8.getUUID(), ymVar5);
                        } else {
                            m10674(downloadInfo8, rd0Var2, ymVar5, false);
                        }
                    } catch (Exception e) {
                        m10613(downloadInfo8, (z90) ymVar5, e);
                    }
                }
            }
        }
        Iterator it8 = arrayList34.iterator();
        while (it8.hasNext()) {
            DownloadInfo downloadInfo9 = (DownloadInfo) it8.next();
            ym ymVar6 = (ym) this.f17641.get(downloadInfo9.getUUID());
            if (ymVar6 != null) {
                kr2 kr2Var4 = this.f17650;
                if (kr2Var4 != null && !this.f17638.containsKey(downloadInfo9.getUUID())) {
                    String hash = downloadInfo9.getHash();
                    try {
                        if (!d43.m4749(hash)) {
                            TorrentHandle m10293 = z41.m10293(kr2Var4, hash);
                            if (m10293 != null) {
                                if (m10293.isValid()) {
                                    if (downloadInfo9.getTorrent().getNewTrackers() == null) {
                                        if (ymVar6 instanceof ha0) {
                                            if (m10578(ymVar6) != 0) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused6) {
                    }
                    if (kr2Var4.f8542.m8088(downloadInfo9.getHash())) {
                        try {
                            try {
                                m10663(downloadInfo9.setRetriedInSession(false), kr2Var4);
                            } finally {
                                kr2Var4.m6603(downloadInfo9.getHash());
                            }
                        } catch (RuntimeException e2) {
                            m10615("torrent_restart_failed", e2);
                        }
                    }
                }
                m10657(ymVar6.mo5748());
            }
        }
        Iterator it9 = arrayList35.iterator();
        while (it9.hasNext()) {
            int intValue = ((Integer) it9.next()).intValue();
            DownloadInfo downloadInfo10 = (DownloadInfo) arrayList4.get(intValue);
            ym ymVar7 = (ym) arrayList3.get(intValue);
            if (this.f17641.get(downloadInfo10.getUUID()) == ymVar7 && !m10684(downloadInfo10.getUUID())) {
                m10668(downloadInfo10, ymVar7);
            }
        }
        Iterator it10 = hashMap3.keySet().iterator();
        while (it10.hasNext()) {
            this.f17707.remove((String) it10.next(), Long.valueOf(j));
        }
        m10652(false, true);
    }

    /* renamed from: ۦ۠ۤ, reason: contains not printable characters */
    public final void m10671(Intent intent) {
        try {
            startActivity(intent);
        } catch (Throwable th) {
            d43.m4243(this, th);
        }
    }

    /* renamed from: ۦ۠ۥ, reason: contains not printable characters */
    public final void m10672(int i2, ArrayList arrayList, boolean z) {
        ArrayList m7705;
        m10654(false, false);
        if (z) {
            t80 m9252 = t80.m9252();
            m7705 = ((om2) ((mz) m9252.f13863).f9939).m7729(getApplicationContext());
        } else {
            t80 m92522 = t80.m9252();
            m7705 = ((om2) ((mz) m92522.f13863).f9939).m7705(getApplicationContext(), arrayList);
        }
        m10670(i2, m7705, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:188:0x00c8, code lost:
    
        if (r4.f9191.getName().toLowerCase(java.util.Locale.ROOT).endsWith(".torrent") != false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02dd A[Catch: all -> 0x0301, TryCatch #0 {all -> 0x0301, blocks: (B:104:0x026b, B:167:0x02dd, B:169:0x02f4, B:171:0x02fa), top: B:103:0x026b }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x034c A[Catch: all -> 0x037b, TryCatch #17 {all -> 0x037b, blocks: (B:30:0x0347, B:32:0x034c, B:33:0x035b), top: B:29:0x0347 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d5 A[Catch: all -> 0x0303, TRY_LEAVE, TryCatch #1 {all -> 0x0303, blocks: (B:59:0x00cf, B:61:0x00d5), top: B:58:0x00cf }] */
    /* renamed from: ۦ۠ۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10673(ArrayList arrayList, ArrayList arrayList2, String str, String str2, String str3, boolean z, String str4, boolean z2, boolean z3) {
        yy yyVar;
        ConcurrentHashMap concurrentHashMap;
        AtomicInteger atomicInteger;
        boolean z4;
        v90 v90Var;
        boolean z5;
        int i2;
        boolean z6;
        l90 l90Var;
        ExecutorService executorService;
        boolean z7;
        yy yyVar2;
        ConcurrentHashMap concurrentHashMap2;
        Uri parse;
        DownloadService downloadService = this;
        yy yyVar3 = downloadService.f17643;
        ConcurrentHashMap concurrentHashMap3 = downloadService.f17641;
        AtomicInteger atomicInteger2 = downloadService.O;
        v90 m10594 = downloadService.m10594();
        try {
            atomicInteger2.incrementAndGet();
            boolean z8 = true;
            boolean z9 = arrayList.size() <= 1;
            boolean z10 = z;
            int i3 = 0;
            while (i3 < arrayList.size()) {
                String str5 = (String) arrayList.get(i3);
                String str6 = i3 < arrayList2.size() ? (String) arrayList2.get(i3) : null;
                atomicInteger2.incrementAndGet();
                try {
                    if (d43.m4749(str5)) {
                        z4 = z9;
                        v90Var = m10594;
                        yyVar = yyVar3;
                        concurrentHashMap = concurrentHashMap3;
                        atomicInteger = atomicInteger2;
                        z5 = z8;
                        i2 = i3;
                        try {
                            atomicInteger.decrementAndGet();
                            if (concurrentHashMap.size() == 0 && yyVar.m10272() == 0) {
                                downloadService.m10693();
                            }
                        } catch (Throwable th) {
                            th = th;
                            th.printStackTrace();
                            if (z4) {
                            }
                            p7.m8078().m8118(new w80(downloadService, 8), 3500L);
                            i3 = i2 + 1;
                            m10594 = v90Var;
                            z9 = z4;
                            yyVar3 = yyVar;
                            concurrentHashMap3 = concurrentHashMap;
                            atomicInteger2 = atomicInteger;
                            z8 = z5;
                        }
                    } else {
                        try {
                            parse = Uri.parse(str5);
                        } catch (Throwable unused) {
                        }
                        try {
                            if (parse.getScheme() == null) {
                                lx0 lx0Var = new lx0(str5);
                                if (lx0Var.m7014()) {
                                    if (lx0Var.m7024()) {
                                    }
                                }
                                z6 = z10;
                                if (d43.m4749(str5)) {
                                }
                                z10 = z6;
                            } else if (!parse.getScheme().equalsIgnoreCase("magnet")) {
                                if (parse.getScheme().equalsIgnoreCase("file")) {
                                    str5 = parse.getPath();
                                    if (!d43.m4749(str5) && str5.toLowerCase(Locale.ROOT).endsWith(".torrent")) {
                                    }
                                    z6 = z10;
                                    if (d43.m4749(str5)) {
                                        DownloadInfo downloadInfo = new DownloadInfo(z8);
                                        downloadInfo.setCookies(str).setSecureUri(z2);
                                        downloadInfo.setAdditionalHeaders(str4);
                                        downloadInfo.setUserAgent(str2);
                                        AtomicInteger atomicInteger3 = atomicInteger2;
                                        try {
                                            downloadInfo.setReferer(str3);
                                            try {
                                                try {
                                                    downloadInfo.setDir(d43.m4505(downloadService.getApplicationContext(), d43.m4567(downloadService.getApplicationContext()).m7897(), 7, false));
                                                    try {
                                                        downloadInfo.setWifiOnly(d43.m4561(getApplicationContext(), false).f11001).setUri(str5).setRetry(d43.m4561(getApplicationContext(), false).f11024).setMaxRetries(d43.m4561(getApplicationContext(), false).f11026).setProxy(d43.m4561(getApplicationContext(), false).m7973()).setThreadnum(d43.m4561(getApplicationContext(), false).f11066, true).setDefaultLimits(getApplicationContext());
                                                        if (z6) {
                                                            try {
                                                                Torrent torrent = new Torrent();
                                                                torrent.setSequential(d43.m4567(getApplicationContext()).f11080);
                                                                downloadInfo.setDir(d43.m4505(getApplicationContext(), d43.m4567(getApplicationContext()).m7897(), 8, false));
                                                                downloadInfo.setTorrent(torrent);
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                downloadService = this;
                                                                z4 = z9;
                                                                v90Var = m10594;
                                                                yyVar = yyVar3;
                                                                concurrentHashMap = concurrentHashMap3;
                                                                i2 = i3;
                                                                atomicInteger = atomicInteger3;
                                                                z10 = z6;
                                                                z5 = true;
                                                                try {
                                                                    th.printStackTrace();
                                                                    if (z4) {
                                                                    }
                                                                    p7.m8078().m8118(new w80(downloadService, 8), 3500L);
                                                                    i3 = i2 + 1;
                                                                    m10594 = v90Var;
                                                                    z9 = z4;
                                                                    yyVar3 = yyVar;
                                                                    concurrentHashMap3 = concurrentHashMap;
                                                                    atomicInteger2 = atomicInteger;
                                                                    z8 = z5;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    atomicInteger.decrementAndGet();
                                                                    if (concurrentHashMap.size() == 0 && yyVar.m10272() == 0) {
                                                                        downloadService.m10693();
                                                                    }
                                                                    throw th;
                                                                }
                                                            }
                                                        }
                                                        downloadService = this;
                                                        boolean z11 = z9;
                                                        v90 v90Var2 = m10594;
                                                        try {
                                                            i90 i90Var = new i90(downloadService, z11, z3, downloadInfo, v90Var2);
                                                            m10594 = v90Var2;
                                                            try {
                                                                downloadService = this;
                                                                l90Var = new l90(downloadService, str2, downloadInfo, i90Var, arrayList, z2, z11, z3, m10594);
                                                                z4 = z11;
                                                                v90Var = m10594;
                                                                try {
                                                                    boolean z12 = d43.f4106.get();
                                                                    executorService = downloadService.f17667;
                                                                    if (z12) {
                                                                        try {
                                                                            if (downloadInfo.isTorrent()) {
                                                                                zi0 zi0Var = new zi0(downloadService, downloadInfo.getUri(), downloadInfo.getRefererAny(), downloadInfo.getTorrent().getTorrentFile(), i90Var, downloadInfo.isProxy());
                                                                                z7 = true;
                                                                                try {
                                                                                    zi0Var.f17328 = true;
                                                                                    executorService.execute(zi0Var);
                                                                                    downloadService = this;
                                                                                    z5 = true;
                                                                                    yyVar = yyVar3;
                                                                                    concurrentHashMap = concurrentHashMap3;
                                                                                    i2 = i3;
                                                                                    atomicInteger = atomicInteger3;
                                                                                } catch (Throwable th4) {
                                                                                    th = th4;
                                                                                    downloadService = this;
                                                                                    z5 = z7;
                                                                                    yyVar = yyVar3;
                                                                                    concurrentHashMap = concurrentHashMap3;
                                                                                    i2 = i3;
                                                                                    atomicInteger = atomicInteger3;
                                                                                    z10 = z6;
                                                                                    th.printStackTrace();
                                                                                    if (z4) {
                                                                                    }
                                                                                    p7.m8078().m8118(new w80(downloadService, 8), 3500L);
                                                                                    i3 = i2 + 1;
                                                                                    m10594 = v90Var;
                                                                                    z9 = z4;
                                                                                    yyVar3 = yyVar;
                                                                                    concurrentHashMap3 = concurrentHashMap;
                                                                                    atomicInteger2 = atomicInteger;
                                                                                    z8 = z5;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th5) {
                                                                            th = th5;
                                                                            z7 = true;
                                                                        }
                                                                    }
                                                                    yyVar2 = yyVar3;
                                                                    try {
                                                                        concurrentHashMap2 = concurrentHashMap3;
                                                                        try {
                                                                            i2 = i3;
                                                                        } catch (Throwable th6) {
                                                                            th = th6;
                                                                            downloadService = this;
                                                                            z5 = true;
                                                                            i2 = i3;
                                                                        }
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                        downloadService = this;
                                                                        z5 = true;
                                                                        concurrentHashMap = concurrentHashMap3;
                                                                        i2 = i3;
                                                                        atomicInteger = atomicInteger3;
                                                                    }
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    yyVar = yyVar3;
                                                                    concurrentHashMap = concurrentHashMap3;
                                                                    i2 = i3;
                                                                    atomicInteger = atomicInteger3;
                                                                    z5 = true;
                                                                    z10 = z6;
                                                                    th.printStackTrace();
                                                                    if (z4) {
                                                                    }
                                                                    p7.m8078().m8118(new w80(downloadService, 8), 3500L);
                                                                    i3 = i2 + 1;
                                                                    m10594 = v90Var;
                                                                    z9 = z4;
                                                                    yyVar3 = yyVar;
                                                                    concurrentHashMap3 = concurrentHashMap;
                                                                    atomicInteger2 = atomicInteger;
                                                                    z8 = z5;
                                                                }
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                downloadService = this;
                                                                z4 = z11;
                                                                v90Var = m10594;
                                                                yyVar = yyVar3;
                                                                concurrentHashMap = concurrentHashMap3;
                                                                i2 = i3;
                                                                atomicInteger = atomicInteger3;
                                                                z5 = true;
                                                                z10 = z6;
                                                                th.printStackTrace();
                                                                if (z4) {
                                                                }
                                                                p7.m8078().m8118(new w80(downloadService, 8), 3500L);
                                                                i3 = i2 + 1;
                                                                m10594 = v90Var;
                                                                z9 = z4;
                                                                yyVar3 = yyVar;
                                                                concurrentHashMap3 = concurrentHashMap;
                                                                atomicInteger2 = atomicInteger;
                                                                z8 = z5;
                                                            }
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            z4 = z11;
                                                            v90Var = v90Var2;
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        downloadService = this;
                                                        z5 = true;
                                                        z4 = z9;
                                                        v90Var = m10594;
                                                        yyVar = yyVar3;
                                                        concurrentHashMap = concurrentHashMap3;
                                                        i2 = i3;
                                                        atomicInteger = atomicInteger3;
                                                        z10 = z6;
                                                        th.printStackTrace();
                                                        if (z4) {
                                                        }
                                                        p7.m8078().m8118(new w80(downloadService, 8), 3500L);
                                                        i3 = i2 + 1;
                                                        m10594 = v90Var;
                                                        z9 = z4;
                                                        yyVar3 = yyVar;
                                                        concurrentHashMap3 = concurrentHashMap;
                                                        atomicInteger2 = atomicInteger;
                                                        z8 = z5;
                                                    }
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    downloadService = this;
                                                    z4 = z9;
                                                    v90Var = m10594;
                                                    yyVar = yyVar3;
                                                    concurrentHashMap = concurrentHashMap3;
                                                    i2 = i3;
                                                    atomicInteger = atomicInteger3;
                                                    z5 = true;
                                                    z10 = z6;
                                                    th.printStackTrace();
                                                    if (z4) {
                                                    }
                                                    p7.m8078().m8118(new w80(downloadService, 8), 3500L);
                                                    i3 = i2 + 1;
                                                    m10594 = v90Var;
                                                    z9 = z4;
                                                    yyVar3 = yyVar;
                                                    concurrentHashMap3 = concurrentHashMap;
                                                    atomicInteger2 = atomicInteger;
                                                    z8 = z5;
                                                }
                                            } catch (Throwable th13) {
                                                th = th13;
                                            }
                                        } catch (Throwable th14) {
                                            th = th14;
                                            z5 = z8;
                                        }
                                        try {
                                            atomicInteger = atomicInteger3;
                                            try {
                                                z5 = true;
                                                concurrentHashMap = concurrentHashMap2;
                                                yyVar = yyVar2;
                                                downloadService = this;
                                                try {
                                                    pu puVar = new pu(downloadService, null, downloadInfo.getUri(), downloadInfo.getDir(), downloadInfo.getFinished(), downloadInfo.getUser(), downloadInfo.getPass(), l90Var, downloadInfo.getUserAgent(), downloadInfo.getCookies(), true, downloadInfo.isProxy(), downloadInfo.getReferer(), downloadInfo.getRefererOriginal(), downloadInfo.isWifiOnly(), str6, downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                                                    puVar.f11849 = false;
                                                    executorService.execute(puVar);
                                                } catch (Throwable th15) {
                                                    th = th15;
                                                    z10 = z6;
                                                    th.printStackTrace();
                                                    if (z4) {
                                                        p7.m8078().m8117(new i.j(downloadService, z3, th, 4));
                                                    }
                                                    p7.m8078().m8118(new w80(downloadService, 8), 3500L);
                                                    i3 = i2 + 1;
                                                    m10594 = v90Var;
                                                    z9 = z4;
                                                    yyVar3 = yyVar;
                                                    concurrentHashMap3 = concurrentHashMap;
                                                    atomicInteger2 = atomicInteger;
                                                    z8 = z5;
                                                }
                                            } catch (Throwable th16) {
                                                th = th16;
                                                downloadService = this;
                                                z5 = true;
                                                concurrentHashMap = concurrentHashMap2;
                                                yyVar = yyVar2;
                                                z10 = z6;
                                                th.printStackTrace();
                                                if (z4) {
                                                }
                                                p7.m8078().m8118(new w80(downloadService, 8), 3500L);
                                                i3 = i2 + 1;
                                                m10594 = v90Var;
                                                z9 = z4;
                                                yyVar3 = yyVar;
                                                concurrentHashMap3 = concurrentHashMap;
                                                atomicInteger2 = atomicInteger;
                                                z8 = z5;
                                            }
                                        } catch (Throwable th17) {
                                            th = th17;
                                            downloadService = this;
                                            z5 = true;
                                            atomicInteger = atomicInteger3;
                                            concurrentHashMap = concurrentHashMap2;
                                            yyVar = yyVar2;
                                            z10 = z6;
                                            th.printStackTrace();
                                            if (z4) {
                                            }
                                            p7.m8078().m8118(new w80(downloadService, 8), 3500L);
                                            i3 = i2 + 1;
                                            m10594 = v90Var;
                                            z9 = z4;
                                            yyVar3 = yyVar;
                                            concurrentHashMap3 = concurrentHashMap;
                                            atomicInteger2 = atomicInteger;
                                            z8 = z5;
                                        }
                                    } else {
                                        z4 = z9;
                                        v90Var = m10594;
                                        yyVar = yyVar3;
                                        concurrentHashMap = concurrentHashMap3;
                                        atomicInteger = atomicInteger2;
                                        z5 = z8;
                                        i2 = i3;
                                        atomicInteger.decrementAndGet();
                                        if (concurrentHashMap.size() == 0 && yyVar.m10272() == 0) {
                                            downloadService.m10693();
                                        }
                                    }
                                    z10 = z6;
                                } else {
                                    if (parse.getScheme().equalsIgnoreCase("content")) {
                                        str5 = lx0.m6951(downloadService.getApplicationContext(), parse);
                                        if (!d43.m4749(str5) && str5.toLowerCase(Locale.ROOT).endsWith(".torrent")) {
                                        }
                                    }
                                    z6 = z10;
                                    if (d43.m4749(str5)) {
                                    }
                                    z10 = z6;
                                }
                            }
                            if (d43.m4749(str5)) {
                            }
                            z10 = z6;
                        } catch (Throwable th18) {
                            th = th18;
                            z4 = z9;
                            v90Var = m10594;
                            yyVar = yyVar3;
                            concurrentHashMap = concurrentHashMap3;
                            atomicInteger = atomicInteger2;
                            z5 = z8;
                            i2 = i3;
                        }
                        z6 = z8;
                    }
                } catch (Throwable th19) {
                    th = th19;
                    z4 = z9;
                    v90Var = m10594;
                    yyVar = yyVar3;
                    concurrentHashMap = concurrentHashMap3;
                    atomicInteger = atomicInteger2;
                    z5 = z8;
                    i2 = i3;
                }
                i3 = i2 + 1;
                m10594 = v90Var;
                z9 = z4;
                yyVar3 = yyVar;
                concurrentHashMap3 = concurrentHashMap;
                atomicInteger2 = atomicInteger;
                z8 = z5;
            }
            yy yyVar4 = yyVar3;
            atomicInteger2.decrementAndGet();
            if (concurrentHashMap3.size() == 0 && yyVar4.m10272() == 0) {
                downloadService.m10693();
            }
        } catch (Throwable th20) {
            th = th20;
            yyVar = yyVar3;
            concurrentHashMap = concurrentHashMap3;
            atomicInteger = atomicInteger2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x020b  */
    /* renamed from: ۦ۠ۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10674(DownloadInfo downloadInfo, rd0 rd0Var, ym ymVar, boolean z) {
        long j;
        q80 q80Var;
        long systemDownloadId;
        boolean z2;
        m10579(ymVar, rd0Var);
        if (!downloadInfo.isSystemDownload()) {
            t80 m9252 = t80.m9252();
            String uuid = downloadInfo.getUUID();
            if (m9252.m9260(uuid, z)) {
                qc0 qc0Var = new qc0(this, rd0Var, new yy(ymVar), (mz) m9252.f13863, uuid, m9252);
                ((ConcurrentHashMap) m9252.f13865).put(uuid, qc0Var);
                qc0Var.f12181 = 0L;
                qc0Var.f12188 = 0L;
                qc0Var.f12194.setDownloadInCurrentSession(0L);
                qc0Var.f12185 = null;
                qc0Var.f12186 = false;
                qc0Var.f12183.set(false);
                qc0Var.f12184 = false;
                qc0Var.f12221.set(false);
                qc0Var.f12225 = false;
                qc0Var.f12190 = 101;
                qc0Var.f12194.setState(qc0Var.f12190);
                yy yyVar = qc0Var.f12179;
                ((na0) yyVar.f17017).f10153 = 101;
                yyVar.m10256();
                qc0Var.f12198 = 0L;
                qc0Var.f12194.setLastActiveTime(System.currentTimeMillis());
                Context m8430 = qc0Var.m8430();
                rd0 rd0Var2 = qc0Var.f12177;
                DownloadInfo downloadInfo2 = (DownloadInfo) rd0Var2.f12875;
                pu puVar = new pu(m8430, downloadInfo2, downloadInfo2.getUri(), ((DownloadInfo) rd0Var2.f12875).getDir(), ((DownloadInfo) rd0Var2.f12875).getFinished(), ((DownloadInfo) rd0Var2.f12875).getUser(), ((DownloadInfo) rd0Var2.f12875).getPass(), qc0Var, ((DownloadInfo) rd0Var2.f12875).getUserAgent(), null, false, ((DownloadInfo) rd0Var2.f12875).isProxy(), ((DownloadInfo) rd0Var2.f12875).getReferer(), ((DownloadInfo) rd0Var2.f12875).getRefererOriginal(), ((DownloadInfo) rd0Var2.f12875).isWifiOnlySchedulerOrNotForced(), TextUtils.isEmpty(((DownloadInfo) rd0Var2.f12875).getName()) ? d43.m4429(((DownloadInfo) rd0Var2.f12875).getNameTitle(), ((DownloadInfo) rd0Var2.f12875).getNameOrig()) : null, ((DownloadInfo) rd0Var2.f12875).getUseReferer(), ((DownloadInfo) rd0Var2.f12875).getAdditionalHeadersMap());
                qc0Var.f12195 = puVar;
                qc0Var.m8407(puVar);
                return;
            }
            return;
        }
        synchronized (f17633) {
            if (!this.f17644.containsKey(downloadInfo.getUUID())) {
                try {
                    systemDownloadId = downloadInfo.getSystemDownloadId();
                } catch (Exception e) {
                    e = e;
                    j = -1;
                }
                if (systemDownloadId >= 0) {
                    ga0 m10571 = m10571(getApplicationContext(), systemDownloadId);
                    if (m10571 == null) {
                        m10650(systemDownloadId, downloadInfo, false);
                        throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, getString(R.string.system_download_manager_entry_not_found));
                    }
                    Resume resume = Resume.YES;
                    boolean equals = resume.equals(downloadInfo.getResume());
                    long j2 = m10571.f6036;
                    long j3 = m10571.f6032;
                    if (j3 <= 0) {
                        j3 = Math.max(0L, downloadInfo.getLength());
                    }
                    fa0 m10569 = m10569(getApplicationContext(), systemDownloadId);
                    if (m10571.f6035 == 4 || (m10569 != null && m10569.f5453 == 1)) {
                        try {
                            fa0 m10583 = m10583(getApplicationContext(), systemDownloadId);
                            long j4 = m10583.f5455;
                            long j5 = m10583.f5452;
                            if (j5 > 0) {
                                j3 = j5;
                            }
                            downloadInfo.setResume(resume).setAcceptRanges(true);
                            j2 = j4;
                            z2 = true;
                        } catch (IllegalStateException e2) {
                            throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipFrameBackground, getString(R.string.resume_not_supported_server), e2);
                        }
                    } else {
                        z2 = equals;
                    }
                    m10584(downloadInfo, j2, j3);
                    this.f17644.put(downloadInfo.getUUID(), new u90(systemDownloadId, z2));
                    int i2 = m10571.f6035;
                    if (i2 == 8 || i2 == 16) {
                        j = systemDownloadId;
                    } else {
                        ymVar.onStarted();
                        if (m10571.f6035 != 2) {
                            ymVar.onConnecting();
                        }
                        j = -1;
                    }
                    try {
                        t80.m9252().m9257().m7425(downloadInfo);
                    } catch (Exception e3) {
                        e = e3;
                        int i3 = (!(e instanceof q80) || ((q80) e).f12082 <= 0) ? 130 : ((q80) e).f12082;
                        q80Var = e instanceof q80 ? (q80) e : new q80(i3, d43.m4429(e.getMessage(), getString(R.string.some_error_occurred)), e);
                        downloadInfo.setState(i3).setError(i3);
                        t80.m9252().m9257().m7425(downloadInfo);
                        if (j < 0) {
                        }
                    }
                    if (j >= 0) {
                        q80Var = null;
                        if (j < 0) {
                            m10695(downloadInfo, j, true, null, null);
                        } else {
                            m10566(ymVar, q80Var, q80Var.f12082, downloadInfo.getLength());
                        }
                    }
                } else {
                    if (downloadInfo.isPaused()) {
                        throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipFrameBackground, getString(R.string.resume_not_supported_server));
                    }
                    downloadInfo.setFinished(0L).setLeft(Math.max(0L, downloadInfo.getLength())).setPercents(null).setResume(Resume.NO).setAcceptRanges(false).setThreadnum(1, true).setThreadCount(1);
                    this.f17644.put(downloadInfo.getUUID(), new u90(m10552(getApplicationContext(), downloadInfo), false));
                    mz m9257 = t80.m9252().m9257();
                    String uuid2 = downloadInfo.getUUID();
                    synchronized (m9257) {
                        try {
                            om2 om2Var = (om2) m9257.f9939;
                            om2Var.getClass();
                            try {
                                ((cz) om2Var.f10826).getWritableDatabase().execSQL("delete from threads where upper(tag) = ?", new Object[]{uuid2.toUpperCase(Locale.ROOT)});
                            } catch (Exception unused) {
                            }
                        } finally {
                        }
                    }
                    mz m92572 = t80.m9252().m9257();
                    ThreadInfo threadInfo = new ThreadInfo(0L, Math.max(0L, downloadInfo.getLength()), downloadInfo.getUUID(), 0);
                    synchronized (m92572) {
                        ((om2) m92572.f9939).m7718(threadInfo);
                    }
                    ymVar.onStarted();
                    ymVar.onConnecting();
                    t80.m9252().m9257().m7425(downloadInfo);
                }
            }
        }
    }

    /* renamed from: ۦ۠ۨ, reason: contains not printable characters */
    public final void m10675(String str, boolean z) {
        m10673(new ArrayList(Collections.singletonList(str)), new ArrayList(Collections.singletonList("")), null, null, null, z, null, false, false);
    }

    /* renamed from: ۦ۠۫, reason: contains not printable characters */
    public final boolean m10676(String str, ym ymVar, long j) {
        if (j == Long.MIN_VALUE) {
            return true;
        }
        long m10682 = m10682(str);
        if (j != 0) {
            long m10578 = m10578(ymVar);
            if (m10578 != 0) {
                m10682 = m10578;
            }
            if (m10682 != 0 && m10682 != j) {
                return true;
            }
        } else if (m10682 != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: ۦۡۗ, reason: contains not printable characters */
    public final void m10677(List list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
        Iterator it = ((om2) ((mz) t80.m9252().f13863).f9939).m7708(list).iterator();
        while (it.hasNext()) {
            DownloadInfo downloadInfo = (DownloadInfo) it.next();
            int originalState = downloadInfo.getOriginalState();
            if (originalState != 107 && originalState != 113) {
                if (originalState == 106) {
                    downloadInfo.setState(106);
                }
                arrayList.add(downloadInfo.clone(true));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("com.turbr00t.idm:action_download_broad_cast_multi");
            intent.putParcelableArrayListExtra("extra_download_info_list", arrayList);
            sendBroadcast(intent);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۡۘ, reason: contains not printable characters */
    public final boolean m10678(DownloadInfo downloadInfo, List list) {
        DownloadService downloadService;
        List list2;
        int i2;
        WebsiteLimit m4683;
        WebsiteLimit m46832;
        WebsiteLimit m46833;
        if (((HashMap) d43.m4685(false)).size() == 0) {
            return false;
        }
        String m4508 = d43.m4508(downloadInfo.getUri());
        String m45082 = d43.m4508(downloadInfo.getReferer());
        String m45083 = d43.m4508(downloadInfo.getRefererOriginal());
        ArrayList arrayList = new ArrayList();
        if (d43.m4749(m4508) || (m46833 = d43.m4683(m4508)) == null) {
            downloadService = this;
            list2 = list;
            i2 = 0;
        } else {
            i2 = m46833.isDownloadLink() ? m46833.getLimit() : 0;
            downloadService = this;
            list2 = list;
            downloadService.m10602(arrayList, m46833.getDomain(), m46833.isDownloadLink(), m46833.isRefererLink(), list2);
        }
        if (!d43.m4749(m45082) && (m46832 = d43.m4683(m45082)) != null && m46832.isRefererLink()) {
            downloadService.m10602(arrayList, m46832.getDomain(), m46832.isDownloadLink(), true, list2);
            if (m46832.getLimit() > 0 && (i2 <= 0 || m46832.getLimit() < i2)) {
                i2 = m46832.getLimit();
            }
        }
        if (!d43.m4749(m45083) && !d43.m4441(m45083, m45082) && (m4683 = d43.m4683(m45083)) != null && m4683.isRefererLink()) {
            downloadService.m10602(arrayList, m4683.getDomain(), m4683.isDownloadLink(), true, list2);
            if (m4683.getLimit() > 0 && (i2 <= 0 || m4683.getLimit() < i2)) {
                i2 = m4683.getLimit();
            }
        }
        return i2 > 0 && arrayList.size() >= i2;
    }

    /* renamed from: ۦۡۚ, reason: contains not printable characters */
    public final boolean m10679(String str, AtomicBoolean atomicBoolean) {
        if (d43.m4567(getApplicationContext()).f11009) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        if (!d43.m4348(str, sb)) {
            return false;
        }
        atomicBoolean.set(d43.m4567(getApplicationContext()).m7852(sb.toString()));
        return true ^ atomicBoolean.get();
    }

    /* renamed from: ۦۡۛ, reason: contains not printable characters */
    public final p7 m10680() {
        p7 p7Var = this.f17696;
        if (p7Var != null) {
            return p7Var;
        }
        p7 p7Var2 = new p7(getApplicationContext());
        this.f17696 = p7Var2;
        return p7Var2;
    }

    /* renamed from: ۦۡۜ, reason: contains not printable characters */
    public final mz m10681() {
        mz mzVar = this.f17695;
        if (mzVar == null) {
            synchronized (this.f17692) {
                mzVar = this.f17695;
                if (mzVar == null) {
                    mzVar = new mz(t80.m9252().m9257().m7396(), 16);
                    this.f17695 = mzVar;
                }
            }
        }
        return mzVar;
    }

    /* renamed from: ۦۡۡ, reason: contains not printable characters */
    public final long m10682(String str) {
        Long l = (Long) this.f17686.get(str);
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    /* renamed from: ۦۡۢ, reason: contains not printable characters */
    public final List m10683(ArrayList arrayList) {
        HashMap m7720;
        if (arrayList.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((DownloadInfo) it.next()).getUUID());
        }
        mz m9257 = t80.m9252().m9257();
        synchronized (m9257) {
            m7720 = ((om2) m9257.f9939).m7720(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(m7720.size());
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            DownloadInfo downloadInfo = (DownloadInfo) it2.next();
            Integer num = (Integer) m7720.get(downloadInfo.getUUID().toUpperCase(Locale.ROOT));
            if (num != null && num.intValue() != 107 && num.intValue() != 113) {
                if (num.intValue() == 106) {
                    i2++;
                }
                downloadInfo.setState(num.intValue());
                arrayList3.add(downloadInfo.getUUID());
            }
        }
        StringBuilder m10439 = zw1.m10439(i2, "reason=pause_all count=", " kept=");
        m10439.append(arrayList3.size() - i2);
        m10614("work_superseded", m10439.toString());
        return arrayList3;
    }

    /* renamed from: ۦۡۥ, reason: contains not printable characters */
    public final boolean m10684(String str) {
        v90 v90Var = (v90) this.f17685.get();
        if (v90Var != null) {
            if (!v90Var.f15078) {
                if (v90Var.f15079 >= this.f17684) {
                    Long l = str == null ? null : (Long) this.f17683.get(str);
                    if (l == null || v90Var.f15079 >= l.longValue()) {
                    }
                }
                return true;
            }
            if (v90Var.f15080 == 0 || str == null || m10682(str) != v90Var.f15080) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /* renamed from: ۦۡۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10685(DownloadInfo downloadInfo, long j) {
        DownloadService downloadService;
        String m10609;
        boolean z;
        int i2;
        boolean z2;
        long j2;
        qc0 qc0Var;
        if (!downloadInfo.isDownloadInProgressOrConnectingOrQueued() || downloadInfo.isDeleting()) {
            downloadInfo.setLastCompleted(downloadInfo.getFinished()).setSpeed(0L);
            return;
        }
        if (!downloadInfo.isQueued() && (!downloadInfo.isTorrent() || !d43.f4106.get())) {
            downloadInfo.generateSpeed(j);
            t80 m9252 = t80.m9252();
            String uuid = downloadInfo.getUUID();
            m9252.getClass();
            try {
                qc0Var = (qc0) ((ConcurrentHashMap) m9252.f13865).get(uuid);
            } catch (Throwable unused) {
            }
            if (qc0Var != null) {
                j2 = qc0Var.m8460(System.currentTimeMillis());
                if (j2 > 0) {
                    downloadInfo.setActiveTime(j2);
                }
            }
            j2 = -1;
            if (j2 > 0) {
            }
        }
        if (!downloadInfo.isDownloading()) {
            downloadInfo.setLastCompleted(downloadInfo.getFinished()).setSpeed(0L);
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        if (!this.f17640.get()) {
            if (!d43.m4567(getApplicationContext()).f11031) {
                downloadService = this;
                rz0.m9060(downloadService, downloadInfo);
                if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
                }
                downloadService.f17648.m4070(downloadInfo);
                return;
            }
            m10609 = m10609(atomicBoolean, sb, sb2, atomicInteger);
            z = atomicBoolean.get();
            i2 = atomicInteger.get();
            z2 = false;
            int i3 = i2;
            downloadService = this;
            rz0.m8931(downloadService, m10609, sb, sb2, z2, z, i3, true);
            if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
            }
            downloadService.f17648.m4070(downloadInfo);
            return;
        }
        if (zw1.m10435(this, false)) {
            downloadService = this;
            if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
            }
            downloadService.f17648.m4070(downloadInfo);
            return;
        }
        String m106092 = m10609(atomicBoolean, sb, sb2, atomicInteger);
        z = atomicBoolean.get();
        i2 = atomicInteger.get();
        z2 = true;
        m10609 = m106092;
        int i32 = i2;
        downloadService = this;
        rz0.m8931(downloadService, m10609, sb, sb2, z2, z, i32, true);
        if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext()) || !d43.m4567(downloadService.getApplicationContext()).f11148) {
            downloadService.f17648.m4070(downloadInfo);
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        downloadService.f17648.m4068(Html.fromHtml(sb3.toString()), downloadService.m10606(sb3));
    }

    /* renamed from: ۦۡ۫, reason: contains not printable characters */
    public final void m10686(long j) {
        int i2 = this.f17704;
        if (!m10617(j)) {
            m10614("idle_stop_skipped", "reason=new_work");
            return;
        }
        m10614("idle_stop", "startId=" + i2);
        if (i2 > 0) {
            stopSelfResult(i2);
        } else {
            stopSelf();
        }
    }

    /* renamed from: ۦۡ۬, reason: contains not printable characters */
    public final void m10687(fq fqVar, String str) {
        qa0 m5424 = fqVar.m5424(0L, str);
        if (m5424 != null) {
            try {
                p7 m10680 = m10680();
                List singletonList = Collections.singletonList(m5424);
                if (singletonList.isEmpty()) {
                    return;
                }
                m10680.m8112(new z80(singletonList, 2));
            } catch (IOException | RuntimeException e) {
                m10615("work_cancel_unresolved", e);
            }
        }
    }

    /* renamed from: ۦۢۖ, reason: contains not printable characters */
    public final boolean m10688(String str, ym ymVar, long j) {
        return (m10676(str, ymVar, j) || m10667(str)) ? false : true;
    }

    /* renamed from: ۦۢۗ, reason: contains not printable characters */
    public final void m10689(String str) {
        this.f17686.clear();
        try {
            m10680().m8112(new l50(10));
            m10614("work_stopped", "reason=".concat(str));
        } catch (IOException | RuntimeException e) {
            m10615("work_stop_unrecorded", e);
            try {
                ((SQLiteDatabase) m10681().f9939).delete("download_service_work", null, null);
                m10614("work_cleared", "reason=".concat(str));
            } catch (RuntimeException e2) {
                m10615("work_stop_not_durable", e2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:200:0x018d, code lost:
    
        if (i.d43.m4567(getApplicationContext()).f11327 != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x018f, code lost:
    
        if (r0 != false) goto L95;
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x021b A[Catch: all -> 0x03c2, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:10:0x0025, B:12:0x002d, B:14:0x0035, B:16:0x003d, B:18:0x0045, B:20:0x0049, B:22:0x0051, B:24:0x005b, B:26:0x006a, B:28:0x0072, B:30:0x007a, B:31:0x0085, B:33:0x008b, B:35:0x0091, B:37:0x0095, B:39:0x00af, B:41:0x00b5, B:43:0x00bd, B:47:0x00c5, B:54:0x00d3, B:56:0x00db, B:58:0x00e9, B:60:0x0109, B:63:0x012b, B:64:0x011a, B:66:0x0126, B:68:0x00f6, B:70:0x0102, B:72:0x0131, B:87:0x01a5, B:88:0x01a8, B:92:0x01b5, B:124:0x0206, B:126:0x021b, B:127:0x0257, B:129:0x025f, B:130:0x0288, B:132:0x028c, B:134:0x0290, B:135:0x0340, B:136:0x0297, B:144:0x02af, B:145:0x02db, B:146:0x02c5, B:147:0x02df, B:148:0x030b, B:149:0x02f5, B:151:0x0312, B:155:0x0322, B:157:0x032e, B:159:0x0334, B:162:0x033d, B:164:0x0345, B:165:0x035b, B:173:0x0389, B:175:0x038d, B:178:0x039a, B:182:0x03ab, B:184:0x03b5, B:186:0x03bb, B:205:0x009c, B:207:0x00a0, B:208:0x00a3, B:210:0x00a7), top: B:3:0x0003, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0257 A[Catch: all -> 0x03c2, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:10:0x0025, B:12:0x002d, B:14:0x0035, B:16:0x003d, B:18:0x0045, B:20:0x0049, B:22:0x0051, B:24:0x005b, B:26:0x006a, B:28:0x0072, B:30:0x007a, B:31:0x0085, B:33:0x008b, B:35:0x0091, B:37:0x0095, B:39:0x00af, B:41:0x00b5, B:43:0x00bd, B:47:0x00c5, B:54:0x00d3, B:56:0x00db, B:58:0x00e9, B:60:0x0109, B:63:0x012b, B:64:0x011a, B:66:0x0126, B:68:0x00f6, B:70:0x0102, B:72:0x0131, B:87:0x01a5, B:88:0x01a8, B:92:0x01b5, B:124:0x0206, B:126:0x021b, B:127:0x0257, B:129:0x025f, B:130:0x0288, B:132:0x028c, B:134:0x0290, B:135:0x0340, B:136:0x0297, B:144:0x02af, B:145:0x02db, B:146:0x02c5, B:147:0x02df, B:148:0x030b, B:149:0x02f5, B:151:0x0312, B:155:0x0322, B:157:0x032e, B:159:0x0334, B:162:0x033d, B:164:0x0345, B:165:0x035b, B:173:0x0389, B:175:0x038d, B:178:0x039a, B:182:0x03ab, B:184:0x03b5, B:186:0x03bb, B:205:0x009c, B:207:0x00a0, B:208:0x00a3, B:210:0x00a7), top: B:3:0x0003, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0372 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a5 A[Catch: all -> 0x03c2, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:10:0x0025, B:12:0x002d, B:14:0x0035, B:16:0x003d, B:18:0x0045, B:20:0x0049, B:22:0x0051, B:24:0x005b, B:26:0x006a, B:28:0x0072, B:30:0x007a, B:31:0x0085, B:33:0x008b, B:35:0x0091, B:37:0x0095, B:39:0x00af, B:41:0x00b5, B:43:0x00bd, B:47:0x00c5, B:54:0x00d3, B:56:0x00db, B:58:0x00e9, B:60:0x0109, B:63:0x012b, B:64:0x011a, B:66:0x0126, B:68:0x00f6, B:70:0x0102, B:72:0x0131, B:87:0x01a5, B:88:0x01a8, B:92:0x01b5, B:124:0x0206, B:126:0x021b, B:127:0x0257, B:129:0x025f, B:130:0x0288, B:132:0x028c, B:134:0x0290, B:135:0x0340, B:136:0x0297, B:144:0x02af, B:145:0x02db, B:146:0x02c5, B:147:0x02df, B:148:0x030b, B:149:0x02f5, B:151:0x0312, B:155:0x0322, B:157:0x032e, B:159:0x0334, B:162:0x033d, B:164:0x0345, B:165:0x035b, B:173:0x0389, B:175:0x038d, B:178:0x039a, B:182:0x03ab, B:184:0x03b5, B:186:0x03bb, B:205:0x009c, B:207:0x00a0, B:208:0x00a3, B:210:0x00a7), top: B:3:0x0003, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b5 A[Catch: all -> 0x03c2, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:10:0x0025, B:12:0x002d, B:14:0x0035, B:16:0x003d, B:18:0x0045, B:20:0x0049, B:22:0x0051, B:24:0x005b, B:26:0x006a, B:28:0x0072, B:30:0x007a, B:31:0x0085, B:33:0x008b, B:35:0x0091, B:37:0x0095, B:39:0x00af, B:41:0x00b5, B:43:0x00bd, B:47:0x00c5, B:54:0x00d3, B:56:0x00db, B:58:0x00e9, B:60:0x0109, B:63:0x012b, B:64:0x011a, B:66:0x0126, B:68:0x00f6, B:70:0x0102, B:72:0x0131, B:87:0x01a5, B:88:0x01a8, B:92:0x01b5, B:124:0x0206, B:126:0x021b, B:127:0x0257, B:129:0x025f, B:130:0x0288, B:132:0x028c, B:134:0x0290, B:135:0x0340, B:136:0x0297, B:144:0x02af, B:145:0x02db, B:146:0x02c5, B:147:0x02df, B:148:0x030b, B:149:0x02f5, B:151:0x0312, B:155:0x0322, B:157:0x032e, B:159:0x0334, B:162:0x033d, B:164:0x0345, B:165:0x035b, B:173:0x0389, B:175:0x038d, B:178:0x039a, B:182:0x03ab, B:184:0x03b5, B:186:0x03bb, B:205:0x009c, B:207:0x00a0, B:208:0x00a3, B:210:0x00a7), top: B:3:0x0003, inners: #5 }] */
    /* renamed from: ۦۢۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m10690(boolean z) {
        kr2 kr2Var;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Intent putExtra;
        Intent putExtra2;
        String str;
        long j;
        if (this.f17690 && !m10620()) {
            long j2 = this.f17689.get();
            sendBroadcast(new Intent("com.turbr00t.idm:action_tile_update"));
            if (!this.f17645.get() && this.O.get() <= 0 && this.f17658.get() <= 0 && !this.f17646.get() && !this.f17647.get() && ((kr2Var = this.f17650) == null || (kr2Var.f8541.size() <= 0 && this.f17650.f8546.isEmpty()))) {
                d43.f4146.clear();
                if (this.f17642.size() <= 0 || this.f17656.get() || this.f17662.get()) {
                    z2 = true;
                    z3 = true;
                } else {
                    Iterator it = this.f17642.values().iterator();
                    z3 = true;
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = true;
                            break;
                        }
                        Object next = it.next();
                        if (next != null) {
                            DownloadInfo mo5748 = next instanceof ym ? ((ym) next).mo5748() : next instanceof DownloadInfo ? (DownloadInfo) next : next instanceof yq2 ? ((yq2) next).f16933 : null;
                            if (mo5748 != null && !mo5748.isFinished() && (mo5748.getState() != 107 || mo5748.getOriginalState() != 105)) {
                                if (!mo5748.isError()) {
                                    z2 = false;
                                    z3 = false;
                                    break;
                                }
                                z3 = false;
                            }
                        }
                    }
                    if (z2) {
                        boolean z7 = this.f17640.get();
                        if (z7 && d43.m4625(getApplicationContext(), false).isSound()) {
                            str = d43.m4625(getApplicationContext(), false).getRingtone();
                        } else {
                            ox0 m4567 = d43.m4567(getApplicationContext());
                            str = m4567.f10952 ? m4567.f11041 : "";
                        }
                        if (z7 && d43.m4625(getApplicationContext(), false).isVibration()) {
                            j = 200;
                        } else {
                            ox0 m45672 = d43.m4567(getApplicationContext());
                            j = m45672.f11006 ? m45672.f11045 : 0L;
                        }
                        m10642(j, str);
                    }
                }
                m10598(false);
                m10596(false);
                if (this.f17642.size() > 0) {
                    Context applicationContext = getApplicationContext();
                    LinkedHashMap linkedHashMap = rz0.O;
                    if (rz0.m9015(applicationContext, true, applicationContext.getPackageName())) {
                        if (!d43.m4566(getApplicationContext()).m7605("switch_off_wifi_all_downloads_finish_only", false)) {
                            if (d43.m4566(getApplicationContext()).m7605("switch_off_wifi_all_downloads_finish", false)) {
                            }
                        }
                        z4 = z3;
                    } else {
                        if (!d43.m4567(getApplicationContext()).f11329) {
                        }
                        if (z3) {
                        }
                    }
                    if (z4) {
                        try {
                            rz0.m9071((WifiManager) getSystemService("wifi"), false);
                        } catch (Throwable unused) {
                        }
                    }
                    if (!z4) {
                        m10610();
                    }
                    z5 = this.f17642.size() <= 0;
                    if (z5) {
                        this.f17702 = true;
                        try {
                            ArrayList arrayList = this.f17664;
                            if (arrayList == null) {
                                this.f17664 = new ArrayList(this.f17642.size());
                            } else {
                                arrayList.clear();
                            }
                            for (Object obj : this.f17642.values()) {
                                if (obj != null) {
                                    DownloadInfo mo57482 = obj instanceof ym ? ((ym) obj).mo5748() : obj instanceof DownloadInfo ? (DownloadInfo) obj : obj instanceof yq2 ? ((yq2) obj).f16933 : null;
                                    if (mo57482 != null) {
                                        this.f17664.add(mo57482);
                                    }
                                }
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                    this.f17642.clear();
                    int i2 = 5;
                    int i3 = 4;
                    int i4 = 3;
                    int i5 = 2;
                    if (this.f17656.get()) {
                        if (this.f17662.get()) {
                            this.f17662.set(false);
                            rz0.m9058(getApplicationContext());
                            m10587();
                            p7.m8078().m8118(new w80(this, 6), 500L);
                            p7.m8078().m8118(new w80(this, 7), 1000L);
                        }
                        if (!this.f17701 || this.f17702) {
                            int i6 = d43.m4567(getApplicationContext()).f11248;
                            if (z5) {
                                if (i6 != 0 && i6 != 1) {
                                    if (i6 == 2) {
                                        putExtra = new Intent("com.turbr00t.idm:action_exit_app_ui").setPackage(getPackageName()).putExtra("extra_force", false);
                                    } else if (i6 != 3) {
                                        if (i6 == 4) {
                                            putExtra2 = new Intent("com.turbr00t.idm:action_exit_app_ui").setPackage(getPackageName()).putExtra("extra_force", false);
                                        } else if (i6 == 5) {
                                            putExtra2 = new Intent("com.turbr00t.idm:action_exit_app_ui").setPackage(getPackageName()).putExtra("extra_force", true);
                                        }
                                        sendBroadcast(putExtra2);
                                    } else {
                                        putExtra = new Intent("com.turbr00t.idm:action_exit_app_ui").setPackage(getPackageName()).putExtra("extra_force", true);
                                    }
                                    sendBroadcast(putExtra);
                                }
                                z6 = true;
                                if (!d43.m4567(getApplicationContext()).f11008) {
                                    try {
                                        if (!this.f17666.get() && this.f17639 != null) {
                                            m10605(true);
                                            this.f17639.cancel();
                                            this.f17639 = null;
                                        }
                                    } catch (Throwable unused3) {
                                    }
                                    if (this.f17650 != null) {
                                        this.f17693.set(j2);
                                        AtomicInteger atomicInteger = this.f17698;
                                        if (atomicInteger.getAndIncrement() <= 0) {
                                            try {
                                                p7.m8078().m8121(new w80(this, 9));
                                            } catch (RuntimeException e) {
                                                atomicInteger.set(0);
                                                m10615("idle_stop_rejected", e);
                                            }
                                        }
                                    }
                                    if (z || !m10633()) {
                                        m10587();
                                    }
                                } else if (!z6) {
                                    sendOrderedBroadcast(new Intent("com.turbr00t.idm:action_check_app_running_state"), null, new o90(this, j2, z5), null, 0, null, null);
                                } else if (i6 == 0 || d43.m4567(getApplicationContext()).f11369) {
                                    sendOrderedBroadcast(new Intent("com.turbr00t.idm:ACTION_APP_IN_FOREGROUND"), null, new n90(this, j2), null, 0, null, null);
                                } else {
                                    AtomicBoolean atomicBoolean = this.f17654;
                                    ArrayList arrayList2 = this.f17664;
                                    atomicBoolean.set(arrayList2 != null && arrayList2.size() > 0);
                                }
                            }
                            z6 = false;
                            if (!d43.m4567(getApplicationContext()).f11008) {
                            }
                        } else {
                            this.f17654.set(true);
                        }
                        m10686(j2);
                    } else {
                        rz0.m9058(getApplicationContext());
                        p7.m8078().m8118(new w80(this, i5), 500L);
                        p7.m8078().m8118(new w80(this, i4), 1000L);
                        m10686(j2);
                        p7.m8078().m8118(new w80(this, i3), 500L);
                        p7.m8078().m8118(new w80(this, i2), 1000L);
                    }
                }
                z4 = false;
                if (!z4) {
                }
                if (this.f17642.size() <= 0) {
                }
                if (z5) {
                }
                this.f17642.clear();
                int i22 = 5;
                int i32 = 4;
                int i42 = 3;
                int i52 = 2;
                if (this.f17656.get()) {
                }
            }
        }
    }

    /* renamed from: ۦۢۙ, reason: contains not printable characters */
    public final void m10691(String str) {
        ConcurrentHashMap concurrentHashMap;
        Long l;
        v90 v90Var = (v90) this.f17685.get();
        long incrementAndGet = (v90Var == null || v90Var.f15078) ? this.f17681.incrementAndGet() : v90Var.f15079;
        do {
            Long valueOf = Long.valueOf(incrementAndGet);
            concurrentHashMap = this.f17683;
            l = (Long) concurrentHashMap.putIfAbsent(str, valueOf);
            if (l == null || l.longValue() >= incrementAndGet) {
                return;
            }
        } while (!concurrentHashMap.replace(str, l, Long.valueOf(incrementAndGet)));
    }

    /* renamed from: ۦۢۚ, reason: contains not printable characters */
    public final void m10692(boolean z, boolean z2) {
        AtomicLong atomicLong = this.f17675;
        if (atomicLong.get() > 0) {
            try {
                if (System.currentTimeMillis() >= atomicLong.get() || z2) {
                    atomicLong.set(0L);
                    this.f17647.set(false);
                    this.f17661.set(true);
                    this.f17640.set(false);
                    try {
                        Timer timer = this.f17674;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception unused) {
                    }
                    if (z) {
                        fb fbVar = new fb(this, new v90(this.f17681.incrementAndGet(), 0L, false), this.f17673.get(), 2);
                        try {
                            m10612(fbVar, this.f17649);
                        } catch (Throwable unused2) {
                            this.f17658.incrementAndGet();
                            fbVar.run();
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: ۦۢۛ, reason: contains not printable characters */
    public final synchronized void m10693() {
        m10690(false);
    }

    /* renamed from: ۦۤۧۗ, reason: contains not printable characters */
    public final void m10694(ym ymVar, String str) {
        ConcurrentHashMap concurrentHashMap = this.f17682;
        ba0 ba0Var = ymVar == null ? null : (ba0) concurrentHashMap.get(str);
        if (ba0Var != null && m10580(ba0Var.f3098, ymVar) && concurrentHashMap.remove(str, ba0Var)) {
            m10662(str, ba0Var.f3097);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:184:0x0034, code lost:
    
        if (r32.f17641.containsKey(r33.getUUID()) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0093, code lost:
    
        if (r3 == null) goto L174;
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03f6 A[Catch: all -> 0x0427, TryCatch #2 {, blocks: (B:177:0x000c, B:179:0x0014, B:181:0x0022, B:183:0x002a, B:173:0x0421, B:5:0x0036, B:7:0x003e, B:9:0x004c, B:12:0x005c, B:14:0x0062, B:16:0x0068, B:18:0x006e, B:20:0x0078, B:29:0x00e6, B:31:0x00ec, B:34:0x00f4, B:37:0x00fa, B:39:0x0100, B:40:0x0108, B:42:0x0113, B:44:0x011d, B:46:0x0128, B:47:0x0136, B:53:0x0123, B:55:0x013a, B:56:0x0144, B:58:0x014e, B:59:0x016c, B:61:0x0176, B:64:0x0192, B:65:0x03a3, B:72:0x01c2, B:74:0x01cb, B:76:0x01d3, B:77:0x01e6, B:79:0x01f6, B:80:0x01fb, B:82:0x0201, B:83:0x0206, B:85:0x020c, B:86:0x021b, B:88:0x0223, B:89:0x0241, B:94:0x02a5, B:101:0x02bd, B:103:0x02c2, B:105:0x02ca, B:107:0x02d2, B:109:0x02de, B:111:0x02e9, B:113:0x0302, B:117:0x030a, B:119:0x0316, B:120:0x031f, B:122:0x0325, B:123:0x0329, B:124:0x031b, B:125:0x03f9, B:126:0x0404, B:130:0x0372, B:132:0x0378, B:135:0x02e4, B:136:0x02f7, B:140:0x03ee, B:142:0x03f6, B:143:0x02b4, B:144:0x024a, B:146:0x0250, B:150:0x017c, B:152:0x0142, B:158:0x0087, B:160:0x0097, B:163:0x009d, B:164:0x00b9, B:166:0x00c1, B:167:0x00d5, B:170:0x0406, B:172:0x0414), top: B:176:0x000c, inners: #0, #1 }] */
    /* renamed from: ۦۤ۬ۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m10695(DownloadInfo downloadInfo, long j, boolean z, ea0 ea0Var, ga0 ga0Var) {
        boolean z2;
        boolean z3;
        DownloadInfo downloadInfo2;
        ga0 ga0Var2;
        long j2;
        long j3;
        String str;
        u90 u90Var;
        long j4;
        DownloadInfo downloadInfo3;
        long j5;
        long j6;
        int i2;
        ym ymVar;
        int i3;
        DownloadInfo downloadInfo4;
        int i4;
        ym ymVar2;
        boolean z4;
        ym ymVar3;
        int i5;
        final ym ymVar4;
        q80 q80Var;
        final long j7;
        final long j8;
        int i6;
        synchronized (f17633) {
            if (ea0Var != null) {
                if (!this.f17645.get()) {
                    Object obj = this.f17644.get(downloadInfo.getUUID());
                    u90 u90Var2 = ea0Var.f4948;
                    if (obj == u90Var2) {
                        if (u90Var2.f14512 == ea0Var.f4947) {
                        }
                    }
                }
                z2 = false;
                z3 = z2;
            }
            if (downloadInfo.getSystemDownloadId() == j) {
                String uuid = downloadInfo.getUUID();
                ym ymVar5 = (ym) this.f17641.get(uuid);
                if (ymVar5 != null) {
                    DownloadInfo mo5748 = ymVar5.mo5748();
                    if (mo5748.getSystemDownloadId() == j) {
                        downloadInfo2 = mo5748;
                    }
                } else {
                    downloadInfo2 = downloadInfo;
                }
                if (!downloadInfo2.isSystemDownload() || downloadInfo2.isFinished() || downloadInfo2.isDeleted()) {
                    z2 = false;
                    m10650(j, downloadInfo2, downloadInfo2.isDeleted());
                    if (!downloadInfo2.isDeleted()) {
                        t80.m9252().m9257().m7425(downloadInfo2);
                    }
                    z3 = z2;
                } else {
                    u90 u90Var3 = (u90) this.f17644.get(uuid);
                    if (u90Var3 != null) {
                        u90Var3.f14512++;
                    }
                    q80 q80Var2 = null;
                    if (ea0Var != null) {
                        ga0Var2 = ga0Var;
                    } else {
                        try {
                            ga0Var2 = m10571(getApplicationContext(), j);
                        } catch (RuntimeException unused) {
                            if (!z) {
                                if (ymVar5 == null) {
                                    z90 z90Var = new z90(this, downloadInfo2, getApplicationContext());
                                    this.f17641.put(uuid, z90Var);
                                    this.f17642.put(uuid, z90Var);
                                    m10654(false, false);
                                    m10598(true);
                                    m10596(true);
                                }
                                if (!this.f17644.containsKey(uuid)) {
                                    this.f17644.put(uuid, new u90(j, Resume.YES.equals(downloadInfo2.getResume())));
                                }
                                return true;
                            }
                            ga0Var2 = null;
                        }
                    }
                    if (z) {
                        if (ymVar5 == null) {
                        }
                    }
                    if (ymVar5 != null || (!(downloadInfo2.getState() == 106 || downloadInfo2.getState() == 112) || ga0Var2 == null || (i6 = ga0Var2.f6035) == 8 || i6 == 16)) {
                        j2 = 0;
                    } else {
                        long j9 = ga0Var2.f6032;
                        if (j9 <= 0) {
                            j9 = Math.max(0L, downloadInfo2.getLength());
                        }
                        j2 = 0;
                        m10584(downloadInfo2, ga0Var2.f6036, j9);
                        if (ga0Var2.f6035 == 4) {
                            u90 u90Var4 = (u90) this.f17644.get(uuid);
                            if (u90Var4 == null || u90Var4.f14514 == j) {
                                this.f17644.remove(uuid);
                            }
                            downloadInfo2.setState(106);
                            t80.m9252().m9257().m7425(downloadInfo2);
                            z2 = false;
                            z3 = z2;
                        } else {
                            try {
                                m10582(getApplicationContext(), j);
                            } catch (RuntimeException unused2) {
                            }
                            downloadInfo2.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                        }
                    }
                    if (ymVar5 == null) {
                        ymVar5 = new z90(this, downloadInfo2, getApplicationContext());
                        this.f17641.put(uuid, ymVar5);
                        this.f17642.put(uuid, ymVar5);
                        m10654(false, false);
                        m10598(true);
                        m10596(true);
                    }
                    u90 u90Var5 = (u90) this.f17644.get(uuid);
                    if (u90Var5 == null || u90Var5.f14514 != j) {
                        u90Var5 = new u90(j, Resume.YES.equals(downloadInfo2.getResume()));
                        this.f17644.put(uuid, u90Var5);
                    }
                    if (ga0Var2 == null) {
                        m10650(j, downloadInfo2, false);
                        q80 q80Var3 = new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, getString(R.string.system_download_manager_entry_not_found));
                        downloadInfo2.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle).setError(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle);
                        t80.m9252().m9257().m7425(downloadInfo2);
                        q80Var = q80Var3;
                        i5 = 108;
                        ymVar4 = ymVar5;
                        j7 = j2;
                        j8 = j7;
                        j6 = j8;
                        z4 = false;
                        z2 = false;
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (u90Var5.f14510 == 2) {
                            j3 = elapsedRealtime;
                            if (j3 > u90Var5.f14515) {
                                long activeTimeRaw = (downloadInfo2.getActiveTimeRaw() + j3) - u90Var5.f14515;
                                downloadInfo2 = downloadInfo2;
                                downloadInfo2.setActiveTime(activeTimeRaw);
                            }
                        } else {
                            j3 = elapsedRealtime;
                        }
                        u90Var5.f14515 = j3;
                        u90Var5.f14510 = ga0Var2.f6035;
                        if (!TextUtils.isEmpty(ga0Var2.f6033)) {
                            downloadInfo2.setContentType(ga0Var2.f6033);
                        }
                        if (ga0Var2.f6035 == 8) {
                            m10547(downloadInfo2, ga0Var2.f6031);
                        }
                        long j10 = ga0Var2.f6032;
                        if (j10 <= j2) {
                            str = uuid;
                            j10 = Math.max(j2, downloadInfo2.getLength());
                        } else {
                            str = uuid;
                        }
                        long j11 = ga0Var2.f6036;
                        if (ga0Var2.f6035 == 8) {
                            u90Var = u90Var5;
                            j11 = Math.max(Math.max(j10, j11), new lx0(downloadInfo2.getFile()).m7021(false));
                            j4 = j11;
                        } else {
                            u90Var = u90Var5;
                            j4 = j10;
                        }
                        int i7 = ga0Var2.f6035;
                        if (i7 == 2 || i7 == 8) {
                            u90 u90Var6 = u90Var;
                            if (!u90Var6.f14511) {
                                downloadInfo3 = downloadInfo2;
                                j5 = j11;
                                j6 = 0;
                                ym ymVar6 = ymVar5;
                                i2 = 2;
                                ymVar = ymVar6;
                                z3 = true;
                                ymVar.mo5757(downloadInfo3.getUri(), downloadInfo3.getAudioUri(), j4, u90Var6.f14513, downloadInfo3.getDir(), downloadInfo3.getName(), d43.m4533(downloadInfo3.getName(), downloadInfo3.getContentType()), downloadInfo3.getContentType(), downloadInfo3.getContentEncoding(), 1, 1, downloadInfo3.getCookies(), null, downloadInfo3);
                                u90Var6.f14511 = true;
                                i3 = ga0Var2.f6035;
                                if (i3 != i2 || i3 == 8 || j5 > j6) {
                                    long j12 = j4;
                                    downloadInfo4 = downloadInfo3;
                                    m10585(ymVar, downloadInfo4, j5, j12);
                                    j4 = j12;
                                } else {
                                    downloadInfo4 = downloadInfo3;
                                }
                                if (ga0Var2.f6035 == 4 || !(downloadInfo4.getState() == 112 || downloadInfo4.getState() == 106)) {
                                    i4 = ga0Var2.f6035;
                                    if (i4 != z3 || i4 == 4) {
                                        if (downloadInfo4.getState() != 102) {
                                            ymVar.onConnecting();
                                        }
                                        t80.m9252().m9257().m7425(downloadInfo4);
                                    } else {
                                        ymVar2 = null;
                                        z4 = false;
                                    }
                                } else {
                                    String str2 = str;
                                    u90 u90Var7 = (u90) this.f17644.get(str2);
                                    if (u90Var7 == null || u90Var7.f14514 == j) {
                                        this.f17644.remove(str2);
                                    }
                                    t80.m9252().m9257().m7425(downloadInfo4);
                                    z4 = z3 ? 1 : 0;
                                    ymVar2 = ymVar;
                                }
                                if (!z4) {
                                    int i8 = ga0Var2.f6035;
                                    if (i8 != i2) {
                                        if (i8 == 8) {
                                            m10650(j, downloadInfo4, false);
                                            long addedOn = downloadInfo4.getAddedOn() > j6 ? downloadInfo4.getAddedOn() : System.currentTimeMillis();
                                            long j13 = ga0Var2.f6030;
                                            if (j13 <= j6) {
                                                j13 = System.currentTimeMillis();
                                            }
                                            z2 = false;
                                            downloadInfo4.setLength(j4).setType(d43.m4533(downloadInfo4.getName(), downloadInfo4.getContentType())).setResume(Resume.NO).setThreadnum(z3 ? 1 : 0, z3).setThreadCount(z3 ? 1 : 0).setAddedOn(addedOn).setCompletedOn(j13).setMissing(false).finished();
                                            t80.m9252().m9257().m7425(downloadInfo4);
                                            j6 = addedOn;
                                            ymVar4 = ymVar;
                                            j7 = j4;
                                            i5 = 0;
                                            q80Var = null;
                                            j8 = j13;
                                        }
                                    }
                                    t80.m9252().m9257().m7425(downloadInfo4);
                                }
                                z2 = false;
                                if (z4) {
                                    ymVar3 = ymVar2;
                                    i5 = 0;
                                } else if (ga0Var2.f6035 == 16) {
                                    m10650(j, downloadInfo4, z3);
                                    i5 = m10551(ga0Var2.f6034);
                                    q80Var2 = m10603(ga0Var2.f6034);
                                    downloadInfo4.setState(i5).setError(i5);
                                    t80.m9252().m9257().m7425(downloadInfo4);
                                    ymVar3 = ymVar;
                                }
                                ymVar4 = ymVar3;
                                q80Var = q80Var2;
                                j7 = j6;
                                j8 = j7;
                            }
                        }
                        j5 = j11;
                        ymVar = ymVar5;
                        downloadInfo3 = downloadInfo2;
                        i2 = 2;
                        z3 = true;
                        j6 = 0;
                        i3 = ga0Var2.f6035;
                        if (i3 != i2) {
                        }
                        long j122 = j4;
                        downloadInfo4 = downloadInfo3;
                        m10585(ymVar, downloadInfo4, j5, j122);
                        j4 = j122;
                        if (ga0Var2.f6035 == 4) {
                        }
                        i4 = ga0Var2.f6035;
                        if (i4 != z3) {
                        }
                        if (downloadInfo4.getState() != 102) {
                        }
                        t80.m9252().m9257().m7425(downloadInfo4);
                    }
                    if (q80Var != null) {
                        m10566(ymVar4, q80Var, i5, ymVar4.mo5748().getLength());
                    } else if (z4) {
                        m10572(ymVar4, "provider_paused");
                        p7.m8078().m8120(new bi1(ymVar4, 29));
                        t80.m9252().m9257().m7425(ymVar4.mo5748());
                    } else if (ymVar4 != null) {
                        m10572(ymVar4, "provider_completed");
                        final long j14 = j6;
                        p7.m8078().m8120(new f62() { // from class: i.x80
                            @Override // i.f62
                            public final Object run() {
                                kr2 kr2Var = DownloadService.f17625;
                                ym.this.mo5744(j7, j14, j8);
                                return Boolean.TRUE;
                            }
                        });
                    }
                    z3 = z2;
                }
            }
            z2 = false;
            z3 = z2;
        }
        return z3;
    }

    /* renamed from: ۦۥۖۗ, reason: contains not printable characters */
    public final void m10696(DownloadInfo downloadInfo, ym ymVar, long j) {
        m10614("torrent_start_refused", "id=" + downloadInfo.getId());
        if (ymVar != null) {
            this.f17641.remove(downloadInfo.getUUID(), ymVar);
        }
        m10637(j, downloadInfo.getUUID(), "torrent_refused");
        m10657(downloadInfo.setState(106));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b4  */
    /* renamed from: ۦۥۗۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10697(yq2 yq2Var, long j) {
        DownloadService downloadService;
        boolean z;
        int i2;
        boolean z2;
        String str;
        DownloadInfo downloadInfo = yq2Var.f16933;
        String uuid = downloadInfo.getUUID();
        ConcurrentHashMap concurrentHashMap = this.f17641;
        ym ymVar = (ym) concurrentHashMap.get(uuid);
        if (m10676(downloadInfo.getUUID(), ymVar, j)) {
            m10614("torrent_stale_event", "event=resumed");
            return;
        }
        downloadInfo.getUUID();
        downloadInfo.resetRetries();
        if (ymVar == null) {
            concurrentHashMap.putIfAbsent(downloadInfo.getUUID(), new ha0(this, yq2Var, j));
        }
        String uuid2 = downloadInfo.getUUID();
        ConcurrentHashMap concurrentHashMap2 = this.f17642;
        if (!concurrentHashMap2.containsKey(uuid2)) {
            concurrentHashMap2.put(downloadInfo.getUUID(), yq2Var);
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        if (!this.f17640.get()) {
            if (!d43.m4567(getApplicationContext()).f11031) {
                downloadService = this;
                rz0.m9060(downloadService, downloadInfo);
                if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
                }
                downloadService.f17648.m4070(downloadInfo);
                downloadService.m10657(downloadInfo);
            }
            String m10609 = m10609(atomicBoolean, sb, sb2, atomicInteger);
            z = atomicBoolean.get();
            i2 = atomicInteger.get();
            z2 = false;
            str = m10609;
            downloadService = this;
            rz0.m8931(downloadService, str, sb, sb2, z2, z, i2, true);
            if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
            }
            downloadService.f17648.m4070(downloadInfo);
            downloadService.m10657(downloadInfo);
        }
        if (zw1.m10435(this, false)) {
            downloadService = this;
            if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
            }
            downloadService.f17648.m4070(downloadInfo);
            downloadService.m10657(downloadInfo);
        }
        String m106092 = m10609(atomicBoolean, sb, sb2, atomicInteger);
        z = atomicBoolean.get();
        i2 = atomicInteger.get();
        str = m106092;
        z2 = true;
        downloadService = this;
        rz0.m8931(downloadService, str, sb, sb2, z2, z, i2, true);
        if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext()) || !d43.m4567(downloadService.getApplicationContext()).f11148) {
            downloadService.f17648.m4070(downloadInfo);
        } else {
            StringBuilder sb3 = new StringBuilder();
            downloadService.f17648.m4068(Html.fromHtml(sb3.toString()), downloadService.m10606(sb3));
        }
        downloadService.m10657(downloadInfo);
    }
}
