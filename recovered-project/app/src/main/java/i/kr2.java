package i;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.system.Os;
import android.system.OsConstants;
import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.TorrentFile;
import com.aspsine.multithreaddownload.util.PosixCalls;
import com.dropbox.core.util.IOUtil;
import com.frostwire.jlibtorrent.ErrorCode;
import com.frostwire.jlibtorrent.FileStorage;
import com.frostwire.jlibtorrent.Priority;
import com.frostwire.jlibtorrent.SessionManager;
import com.frostwire.jlibtorrent.SettingsPack;
import com.frostwire.jlibtorrent.TorrentFlags;
import com.frostwire.jlibtorrent.TorrentHandle;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.frostwire.jlibtorrent.TorrentStatus;
import com.frostwire.jlibtorrent.Vectors;
import com.frostwire.jlibtorrent.alerts.AlertType;
import com.frostwire.jlibtorrent.alerts.FileErrorAlert;
import com.frostwire.jlibtorrent.swig.add_torrent_params;
import com.frostwire.jlibtorrent.swig.byte_vector;
import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.int_vector;
import com.frostwire.jlibtorrent.swig.ip_filter;
import com.frostwire.jlibtorrent.swig.session;
import com.frostwire.jlibtorrent.swig.settings_pack;
import com.frostwire.jlibtorrent.swig.status_flags_t;
import com.frostwire.jlibtorrent.swig.string_vector;
import com.frostwire.jlibtorrent.swig.torrent_flags_t;
import com.frostwire.jlibtorrent.swig.torrent_handle;
import com.frostwire.jlibtorrent.swig.torrent_info;
import idm.internet.download.manager.DownloadService;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kr2 extends SessionManager implements p01 {

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final int[] f8537 = {AlertType.ADD_TORRENT.swig(), AlertType.METADATA_RECEIVED.swig(), AlertType.STATE_CHANGED.swig(), AlertType.TORRENT_FINISHED.swig(), AlertType.TORRENT_REMOVED.swig(), AlertType.TORRENT_PAUSED.swig(), AlertType.TORRENT_RESUMED.swig(), AlertType.FILE_ERROR.swig(), AlertType.STATE_UPDATE.swig(), AlertType.SAVE_RESUME_DATA.swig(), AlertType.PIECE_FINISHED.swig()};
    public boolean O;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public Handler f8544;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Context f8555;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public volatile DownloadService f8556;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public hr2 f8559;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public ThreadPoolExecutor f8560;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public String f8561;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public hr2 f8563;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public ThreadPoolExecutor f8566;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final io f8549 = new ConcurrentHashMap();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final io f8547 = new ConcurrentHashMap();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final LinkedHashMap f8548 = new LinkedHashMap();

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Object f8552 = new Object();

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final AtomicBoolean f8553 = new AtomicBoolean(false);

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final AtomicBoolean f8550 = new AtomicBoolean(false);

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final AtomicBoolean f8551 = new AtomicBoolean(false);

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final AtomicInteger f8543 = new AtomicInteger();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ConcurrentHashMap f8541 = new ConcurrentHashMap();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final p7 f8542 = new p7(18);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ConcurrentHashMap f8546 = new ConcurrentHashMap();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final io f8545 = new ConcurrentHashMap();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final io f8538 = new ConcurrentHashMap();

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final ConcurrentHashMap.KeySetView f8539 = ConcurrentHashMap.newKeySet();

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final ConcurrentHashMap.KeySetView f8540 = ConcurrentHashMap.newKeySet();

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final ConcurrentHashMap f8565 = new ConcurrentHashMap();

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final Object f8558 = new Object();

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final Object f8564 = new Object();

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final Semaphore f8562 = new Semaphore(10);

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final zh1 f8557 = new zh1(this, 23);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ed1 f8554 = new ed1(this, 27);

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.ConcurrentHashMap, i.io] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.concurrent.ConcurrentHashMap, i.io] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.concurrent.ConcurrentHashMap, i.io] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.concurrent.ConcurrentHashMap, i.io] */
    public kr2() {
        try {
            HandlerThread handlerThread = new HandlerThread("TorrentEngine2");
            handlerThread.start();
            this.f8544 = new Handler(handlerThread.getLooper());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static Priority[] O(Torrent torrent, TorrentInfo torrentInfo) {
        FileStorage files = torrentInfo.files();
        TorrentFile[] files2 = torrent.getFiles();
        int i2 = 0;
        int length = files2 == null ? 0 : files2.length;
        int numFiles = torrentInfo.numFiles();
        Priority[] priorityArr = new Priority[numFiles];
        while (i2 < numFiles) {
            Priority priority = i2 < length ? files2[i2].getPriority() : Priority.NORMAL;
            if (files.padFileAt(i2)) {
                priority = Priority.IGNORE;
            }
            priorityArr[i2] = priority;
            i2++;
        }
        return priorityArr;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static void m6581(yq2 yq2Var) {
        if (PosixCalls.f1806) {
            DownloadInfo downloadInfo = yq2Var.f16933;
            String dir = downloadInfo == null ? null : downloadInfo.getDir();
            if (dir != null) {
                PosixCalls.m2665(new lx0(dir).f9191.getAbsolutePath());
            }
        }
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static SettingsPack m6582() {
        SettingsPack settingsPack = new SettingsPack();
        settingsPack.maxQueuedDiskBytes(5365760);
        settingsPack.sendBufferWatermark(2097152);
        settingsPack.tickInterval(1000);
        settingsPack.inactivityTimeout(60);
        settingsPack.seedingOutgoingConnections(false);
        return settingsPack;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(3:191|192|(18:194|(9:172|173|174|175|176|177|178|179|180)(1:101)|102|103|104|105|106|1cc|113|114|115|116|117|(4:129|130|(1:140)(1:135)|(2:137|138))|119|120|(2:122|(1:124))|(3:127|79|80)(1:128)))|99|(0)(0)|102|103|104|105|106|1cc) */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0280, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0285, code lost:
    
        r21 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0282, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0283, code lost:
    
        r20 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0308, code lost:
    
        if (r4.m7037(r5.f9191.getAbsolutePath()) == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x030a, code lost:
    
        r2 = new java.io.IOException("Complete torrent retained at " + r4.f9191.getAbsolutePath() + "; restore failed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0344, code lost:
    
        r0.addSuppressed(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x032b, code lost:
    
        if (r4.m7000() == false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x032d, code lost:
    
        r2 = new java.io.IOException("Unable to remove partial destination " + r4.f9191.getAbsolutePath());
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0358, code lost:
    
        if (i.d43.m4749(r0.getMessage()) == false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x035a, code lost:
    
        r2 = r0.getMessage();
        r6 = java.util.Locale.ROOT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x036c, code lost:
    
        if (r2.toLowerCase(r6).contains("permission denied") != false) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x036e, code lost:
    
        r1 = r1.f8556;
        r2 = new i.q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionModeOverlay, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x03e1, code lost:
    
        r1.m10631(r3, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0384, code lost:
    
        if (r0.getMessage().toLowerCase(r6).contains("read-only file system") != false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x03a8, code lost:
    
        if ((r0 instanceof java.io.FileNotFoundException) != false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x03ae, code lost:
    
        r1 = r1.f8556;
        r2 = new i.q80(159, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x03b6, code lost:
    
        if (r4 == null) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x03be, code lost:
    
        r1 = r1.f8556;
        r2 = new i.q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionModeOverlay, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x03c6, code lost:
    
        r1 = r1.f8556;
        r2 = new i.q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x03d0, code lost:
    
        r1 = r1.f8556;
        r2 = new i.q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x03da, code lost:
    
        r1 = r1.f8556;
        r2 = new i.q80(159, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0179 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02fa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02fe A[Catch: all -> 0x03ea, TRY_ENTER, TryCatch #4 {all -> 0x03ea, blocks: (B:44:0x02fe, B:46:0x030a, B:47:0x0344, B:48:0x0327, B:50:0x032d, B:51:0x0347, B:53:0x034e, B:55:0x035a, B:57:0x036e, B:58:0x03e1, B:60:0x0376, B:62:0x0386, B:64:0x0396, B:66:0x03a6, B:68:0x03aa, B:70:0x03ae, B:72:0x03b8, B:74:0x03be, B:75:0x03c6, B:76:0x03d0, B:77:0x03da), top: B:40:0x02f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0327 A[Catch: all -> 0x03ea, TryCatch #4 {all -> 0x03ea, blocks: (B:44:0x02fe, B:46:0x030a, B:47:0x0344, B:48:0x0327, B:50:0x032d, B:51:0x0347, B:53:0x034e, B:55:0x035a, B:57:0x036e, B:58:0x03e1, B:60:0x0376, B:62:0x0386, B:64:0x0396, B:66:0x03a6, B:68:0x03aa, B:70:0x03ae, B:72:0x03b8, B:74:0x03be, B:75:0x03c6, B:76:0x03d0, B:77:0x03da), top: B:40:0x02f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x034e A[Catch: all -> 0x03ea, TryCatch #4 {all -> 0x03ea, blocks: (B:44:0x02fe, B:46:0x030a, B:47:0x0344, B:48:0x0327, B:50:0x032d, B:51:0x0347, B:53:0x034e, B:55:0x035a, B:57:0x036e, B:58:0x03e1, B:60:0x0376, B:62:0x0386, B:64:0x0396, B:66:0x03a6, B:68:0x03aa, B:70:0x03ae, B:72:0x03b8, B:74:0x03be, B:75:0x03c6, B:76:0x03d0, B:77:0x03da), top: B:40:0x02f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m6583(kr2 kr2Var, yq2 yq2Var) {
        yq2 yq2Var2;
        lx0 lx0Var;
        String str;
        lx0 lx0Var2;
        String str2;
        String str3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str4;
        boolean z5;
        boolean z6;
        boolean z7;
        String dir;
        String name;
        boolean z8;
        boolean z9;
        boolean z10;
        String str5;
        boolean z11;
        mz m7342;
        boolean z12;
        kr2 kr2Var2 = kr2Var;
        if (!yq2Var.f16933.isMoveFile() || yq2Var.f16933.isMoved()) {
            return;
        }
        String m7603 = d43.m4566(kr2Var2.f8555).m7603("idm_pref_move_files_download_finish_path", "");
        lx0 lx0Var3 = new lx0(yq2Var.f16933.getDir(), yq2Var.f16933.getName());
        if (TextUtils.isEmpty(m7603) || m7603.equals(yq2Var.f16933.getDir())) {
            return;
        }
        if (lx0Var3.m7023() && d43.m4647(m7603, lx0Var3.f9191.getAbsolutePath())) {
            return;
        }
        boolean m6966 = lx0.m6966(lx0Var3, new lx0(m7603));
        if (d43.m4566(kr2Var2.f8555).m7605("idm_pref_move_files_different_storage", true) && m6966) {
            return;
        }
        lx0 lx0Var4 = new lx0(d43.m4584(yq2Var.f16933.getDir(), m7603, d43.m4566(kr2Var2.f8555).m7605("idm_pref_move_file_disable_cataloguing", true)));
        if (lx0Var4.f9191.equals(lx0Var3.f9191.getParentFile()) || lx0Var4.f9191.equals(lx0Var3.f9191)) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        try {
            yq2Var.f16933.setState(158);
            mz.m7342(kr2Var2.f8555).m7427(yq2Var.f16933.getState(), yq2Var.f16933.getUUID());
            if (kr2Var2.f8556 != null) {
                try {
                    DownloadService downloadService = kr2Var2.f8556;
                    if (!downloadService.f17645.get()) {
                        DownloadInfo downloadInfo = yq2Var.f16933;
                        downloadInfo.setState(158);
                        downloadInfo.setPercent(0.0f);
                        downloadService.m10651(downloadInfo);
                    }
                } catch (Throwable th) {
                    th = th;
                    yq2Var2 = yq2Var;
                    lx0Var = lx0Var3;
                    str = null;
                    lx0Var2 = null;
                    str3 = str;
                    str2 = str3;
                    z4 = false;
                    z = z4;
                    z3 = false;
                    z2 = false;
                    try {
                        if (!z3) {
                        }
                        th.printStackTrace();
                        if (kr2Var2.f8556 != null) {
                        }
                    } finally {
                        if (str3 != null) {
                            xm1.m9931(str3, str2);
                        }
                    }
                }
            }
            lx0Var2 = new lx0(yq2Var.f16933.getName(), lx0Var4);
            try {
                str3 = xm1.m9930(lx0Var2);
                str2 = xm1.m9930(lx0Var3);
            } catch (Throwable th2) {
                th = th2;
                yq2Var2 = yq2Var;
                lx0Var = lx0Var3;
                str = null;
            }
        } catch (Throwable th3) {
            th = th3;
            yq2Var2 = yq2Var;
            lx0Var = lx0Var3;
            str = null;
            lx0Var2 = null;
        }
        if (!xm1.m9933(str3, str2)) {
            yq2Var2 = yq2Var;
            lx0Var = lx0Var3;
            str = null;
            try {
                throw new IOException("Move destination is in use " + lx0Var2.f9191.getAbsolutePath());
            } catch (Throwable th4) {
                th = th4;
                str3 = str;
                str2 = str3;
                z4 = false;
                z = z4;
                z3 = false;
                z2 = false;
                if (!z3) {
                    if (!z2) {
                    }
                }
                th.printStackTrace();
                if (kr2Var2.f8556 != null) {
                }
            }
        }
        try {
            if (!lx0Var4.m7027()) {
                try {
                    if (!lx0Var4.m7023()) {
                        throw new IOException("Unable to create move destination " + lx0Var4.f9191.getAbsolutePath());
                    }
                } catch (Throwable th5) {
                    th = th5;
                    z4 = false;
                    kr2Var2 = kr2Var;
                    yq2Var2 = yq2Var;
                    lx0Var = lx0Var3;
                    z = z4;
                    z3 = false;
                    z2 = false;
                    if (!z3) {
                    }
                    th.printStackTrace();
                    if (kr2Var2.f8556 != null) {
                    }
                }
            }
            dir = yq2Var.f16933.getDir();
            name = yq2Var.f16933.getName();
        } catch (Throwable th6) {
            th = th6;
        }
        if (lx0Var2.m7014()) {
            yq2Var2 = yq2Var;
        } else {
            String name2 = lx0Var2.f9191.getName();
            Objects.requireNonNull(name2);
            try {
                try {
                } catch (Throwable th7) {
                    th = th7;
                    kr2Var2 = kr2Var;
                    yq2Var2 = yq2Var;
                    lx0Var = lx0Var3;
                    str4 = str3;
                    z5 = false;
                    z6 = false;
                    z = z6;
                    z7 = false;
                    z2 = z5;
                    z3 = z7;
                    str3 = str4;
                    if (!z3) {
                    }
                    th.printStackTrace();
                    if (kr2Var2.f8556 != null) {
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                kr2Var2 = kr2Var;
                yq2Var2 = yq2Var;
                lx0Var = lx0Var3;
                str4 = str3;
                z5 = false;
                z6 = false;
                z = z6;
                z7 = false;
                z2 = z5;
                z3 = z7;
                str3 = str4;
                if (!z3) {
                }
                th.printStackTrace();
                if (kr2Var2.f8556 != null) {
                }
            }
            if (lx0Var4.m7042(new mf(name2, 3), null)) {
                kr2Var2 = kr2Var;
                yq2Var2 = yq2Var;
            } else {
                if (m6966) {
                    try {
                    } catch (Throwable th9) {
                        th = th9;
                        z4 = true;
                        kr2Var2 = kr2Var;
                        yq2Var2 = yq2Var;
                        lx0Var = lx0Var3;
                        z = z4;
                        z3 = false;
                        z2 = false;
                        if (!z3) {
                        }
                        th.printStackTrace();
                        if (kr2Var2.f8556 != null) {
                        }
                    }
                    if (lx0Var3.m7037(lx0Var2.f9191.getAbsolutePath())) {
                        z8 = true;
                        if (z8) {
                            try {
                                try {
                                    kr2Var2 = kr2Var;
                                    str5 = name;
                                    try {
                                        kr2Var2.m6601(yq2Var, lx0Var3, lx0Var2, new AtomicLong(0L), new AtomicLong(0L), atomicBoolean);
                                        lx0Var = lx0Var3;
                                        yq2Var2 = yq2Var;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        lx0Var = lx0Var3;
                                        yq2Var2 = yq2Var;
                                        z9 = z8;
                                        str4 = str3;
                                        z10 = false;
                                        z7 = z10;
                                        z5 = z9;
                                        z = true;
                                        z2 = z5;
                                        z3 = z7;
                                        str3 = str4;
                                        if (!z3) {
                                        }
                                        th.printStackTrace();
                                        if (kr2Var2.f8556 != null) {
                                        }
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    kr2Var2 = kr2Var;
                                    lx0Var = lx0Var3;
                                    yq2Var2 = yq2Var;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                kr2Var2 = kr2Var;
                                yq2Var2 = yq2Var;
                                lx0Var = lx0Var3;
                            }
                        } else {
                            kr2Var2 = kr2Var;
                            str5 = name;
                            lx0Var = lx0Var3;
                            yq2Var2 = yq2Var;
                        }
                        m7342 = mz.m7342(kr2Var2.f8555);
                        String uuid = yq2Var2.f16933.getUUID();
                        String absolutePath = lx0Var4.f9191.getAbsolutePath();
                        z9 = z8;
                        String name3 = lx0Var2.f9191.getName();
                        synchronized (m7342) {
                            str4 = str3;
                            try {
                                ((om2) m7342.f9939).m7716(uuid, absolutePath, name3);
                                try {
                                } catch (Throwable th13) {
                                    th = th13;
                                    z6 = z11;
                                    z5 = z9;
                                    z = z6;
                                    z7 = false;
                                    z2 = z5;
                                    z3 = z7;
                                    str3 = str4;
                                    if (!z3) {
                                    }
                                    th.printStackTrace();
                                    if (kr2Var2.f8556 != null) {
                                    }
                                }
                            } finally {
                                th = th;
                                z11 = true;
                                while (true) {
                                    try {
                                        try {
                                            break;
                                        } catch (Throwable th14) {
                                            th = th14;
                                            z6 = z11;
                                            z5 = z9;
                                            z = z6;
                                            z7 = false;
                                            z2 = z5;
                                            z3 = z7;
                                            str3 = str4;
                                            if (!z3) {
                                            }
                                            th.printStackTrace();
                                            if (kr2Var2.f8556 != null) {
                                            }
                                        }
                                    } catch (Throwable th15) {
                                        th = th15;
                                    }
                                }
                            }
                        }
                        try {
                            yq2Var2.f16933.setDir(lx0Var4.f9191.getAbsolutePath());
                            yq2Var2.f16933.setName(lx0Var2.f9191.getName());
                            z12 = true;
                            try {
                                yq2Var2.f16933.setMoved(true);
                                if (!z9) {
                                    try {
                                        if (!((d43.m4729() && !atomicBoolean.get() && lx0Var.m7023()) ? lx0Var.m7001() : lx0Var.m7000())) {
                                            throw new IOException("Torrent moved, but unable to delete original " + lx0Var.f9191.getAbsolutePath());
                                        }
                                    } catch (Throwable th16) {
                                        th = th16;
                                        z10 = true;
                                        z7 = z10;
                                        z5 = z9;
                                        z = true;
                                        z2 = z5;
                                        z3 = z7;
                                        str3 = str4;
                                        if (!z3) {
                                        }
                                        th.printStackTrace();
                                        if (kr2Var2.f8556 != null) {
                                        }
                                    }
                                }
                                z12 = true;
                                d43.m4220(dir, str5, true);
                                if (kr2Var2.f8556 != null) {
                                    DownloadService downloadService2 = kr2Var2.f8556;
                                    String dir2 = yq2Var2.f16933.getDir();
                                    String name4 = yq2Var2.f16933.getName();
                                    if (!downloadService2.f17645.get()) {
                                        DownloadInfo downloadInfo2 = yq2Var2.f16933;
                                        downloadInfo2.setState(158);
                                        downloadInfo2.setPercent(100.0f);
                                        downloadInfo2.setDir(dir2);
                                        downloadInfo2.setName(name4);
                                        downloadService2.m10651(downloadInfo2);
                                    }
                                }
                            } catch (Throwable th17) {
                                th = th17;
                                z7 = z12;
                                z = z7;
                                z5 = z9;
                                z2 = z5;
                                z3 = z7;
                                str3 = str4;
                                if (!z3) {
                                }
                                th.printStackTrace();
                                if (kr2Var2.f8556 != null) {
                                }
                            }
                        } catch (Throwable th18) {
                            th = th18;
                            z12 = true;
                        }
                        if (str4 != null) {
                            str3 = str4;
                        }
                        return;
                    }
                }
                z8 = false;
                if (z8) {
                }
                m7342 = mz.m7342(kr2Var2.f8555);
                String uuid2 = yq2Var2.f16933.getUUID();
                String absolutePath2 = lx0Var4.f9191.getAbsolutePath();
                z9 = z8;
                String name32 = lx0Var2.f9191.getName();
                synchronized (m7342) {
                }
            }
        }
        lx0Var = lx0Var3;
        str4 = str3;
        try {
            throw new IOException("Move destination already exists " + lx0Var2.f9191.getAbsolutePath());
        } catch (Throwable th19) {
            th = th19;
            z5 = false;
            z6 = false;
            z = z6;
            z7 = false;
            z2 = z5;
            z3 = z7;
            str3 = str4;
            if (!z3) {
            }
            th.printStackTrace();
            if (kr2Var2.f8556 != null) {
            }
        }
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static boolean m6585(kr2 kr2Var, yq2 yq2Var, TorrentHandle torrentHandle) {
        TorrentInfo torrentInfo;
        if (torrentHandle != null && torrentHandle.isValid() && !yq2Var.f16933.isDeletingOrDeleted() && !d43.m4567(kr2Var.f8555).f11075 && (torrentInfo = torrentHandle.torrentFile()) != null) {
            TorrentStatus status = torrentHandle.status(a43.f2511);
            try {
                if (status.isFinished() && d43.m4280(torrentHandle, null, O(yq2Var.f16933.getTorrent(), torrentInfo))) {
                    return true;
                }
            } finally {
                d43.m4462(status);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0076, code lost:
    
        r1.f6828.countDown();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0074, code lost:
    
        if (r4 != false) goto L36;
     */
    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static hr2 m6586(kr2 kr2Var, CountDownLatch countDownLatch) {
        hr2 hr2Var;
        hr2 hr2Var2;
        boolean z;
        synchronized (kr2Var.f8558) {
            hr2Var = kr2Var.f8559;
            if (hr2Var == null) {
                hr2 hr2Var3 = kr2Var.f8563;
                hr2 hr2Var4 = new hr2(new lc1(kr2Var.f8555));
                kr2Var.f8559 = hr2Var4;
                hr2Var2 = hr2Var3;
                hr2Var = hr2Var4;
                z = true;
            } else {
                hr2Var2 = null;
                z = false;
            }
            hr2Var.f6827++;
        }
        try {
            if (!z) {
                long nanoTime = System.nanoTime() + 20000000000L;
                while (countDownLatch.getCount() > 0 && !hr2Var.f6828.await(50L, TimeUnit.MILLISECONDS) && System.nanoTime() - nanoTime <= 0) {
                }
            } else if (hr2Var2 == null || hr2Var2.f6830.await(10L, TimeUnit.SECONDS)) {
                synchronized (kr2Var.f8558) {
                    try {
                        kr2Var.f8563 = hr2Var;
                    } finally {
                    }
                }
                hr2Var.f6829.start();
                hr2Var.f6826 = true;
            }
        } catch (Throwable unused) {
        }
        return hr2Var;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static void m6587(kr2 kr2Var, hr2 hr2Var) {
        if (hr2Var != null) {
            synchronized (kr2Var.f8558) {
                int i2 = hr2Var.f6827 - 1;
                hr2Var.f6827 = i2;
                if (i2 > 0) {
                    return;
                }
                if (kr2Var.f8559 == hr2Var) {
                    kr2Var.f8559 = null;
                }
                try {
                    hr2Var.f6829.stop();
                } finally {
                    hr2Var.f6830.countDown();
                }
            }
        }
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static void m6588(TorrentHandle torrentHandle) {
        if (!PosixCalls.f1806 || torrentHandle == null) {
            return;
        }
        try {
            if (torrentHandle.isValid()) {
                HashMap hashMap = d43.O;
                TorrentStatus status = torrentHandle.status(torrent_handle.query_save_path);
                try {
                    String save_path = status.swig().getSave_path();
                    d43.m4462(status);
                    PosixCalls.m2665(new lx0(save_path).f9191.getAbsolutePath());
                } catch (Throwable th) {
                    d43.m4462(status);
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static void m6589(kr2 kr2Var, yq2 yq2Var, FileErrorAlert fileErrorAlert) {
        TorrentStatus status;
        String hash = yq2Var.f16933.getHash();
        if (m6595(fileErrorAlert.handle(), yq2Var.f16940) && kr2Var.f8542.m8088(hash)) {
            TorrentStatus torrentStatus = null;
            r1 = null;
            r1 = null;
            r1 = null;
            r1 = null;
            Boolean bool = null;
            try {
                TorrentHandle torrentHandle = yq2Var.f16940;
                HashMap hashMap = d43.O;
                status = torrentHandle.status(a43.f2511);
            } catch (Throwable th) {
                th = th;
            }
            try {
                torrent_flags_t flags = yq2Var.f16940.flags();
                try {
                    torrent_flags_t and_ = flags.and_(TorrentFlags.UPLOAD_MODE);
                    try {
                        boolean nonZero = and_.nonZero();
                        flags.delete();
                        if (!yq2Var.f16929 && !yq2Var.f16930 && kr2Var.f8549.m6134(hash) == yq2Var && !status.isFinished() && (nonZero || status.errorCode().value() != 0)) {
                            bool = kr2Var.m6597(yq2Var, m6594(fileErrorAlert.error()), fileErrorAlert.error().message() + ": " + fileErrorAlert.filename());
                        }
                        d43.m4462(status);
                        kr2Var.f8542.m8084(hash);
                        if (bool == null || kr2Var.f8556 == null) {
                            return;
                        }
                        kr2Var.f8556.m10626(yq2Var, yq2Var.f16928, bool.booleanValue());
                    } finally {
                        and_.delete();
                    }
                } catch (Throwable th2) {
                    flags.delete();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                torrentStatus = status;
                d43.m4462(torrentStatus);
                kr2Var.f8542.m8084(hash);
                throw th;
            }
        }
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static void m6590(TorrentHandle torrentHandle, Priority[] priorityArr) {
        if (torrentHandle.torrentFile().numFiles() == priorityArr.length) {
            torrentHandle.prioritizeFiles(priorityArr);
        }
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static kr2 m6591() {
        if (gr2.f6290.f8543.get() > 0) {
            for (int i2 = 0; i2 < 130; i2++) {
                try {
                    kr2 kr2Var = gr2.f6290;
                    synchronized (kr2Var) {
                        kr2Var.wait(100L);
                    }
                } catch (Throwable unused) {
                }
                if (gr2.f6290.f8543.get() <= 0) {
                    break;
                }
            }
        }
        return gr2.f6290;
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static void m6592(Runnable runnable) {
        c90 c90Var = new c90(runnable);
        try {
            p7.m8078().m8121(c90Var);
        } catch (Throwable unused) {
            c90Var.run();
        }
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public static void m6593(SessionManager sessionManager) {
        try {
            Field declaredField = SessionManager.class.getDeclaredField("alertsLoop");
            declaredField.setAccessible(true);
            if (declaredField.get(sessionManager) == Thread.currentThread()) {
                declaredField.set(sessionManager, null);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022 A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m6594(ErrorCode errorCode) {
        int i2;
        if (errorCode.value() > 0) {
            if (errorCode.message().equals(Os.strerror(errorCode.value()))) {
                i2 = errorCode.value();
                if (i2 != OsConstants.ENOSPC) {
                    return R.styleable.AppCompatTheme_windowActionBarOverlay;
                }
                if (i2 == OsConstants.EACCES || i2 == OsConstants.EPERM) {
                    return R.styleable.AppCompatTheme_windowActionModeOverlay;
                }
                if (i2 == OsConstants.EROFS) {
                    return R.styleable.AppCompatTheme_windowFixedWidthMinor;
                }
                return 130;
            }
        }
        i2 = 0;
        if (i2 != OsConstants.ENOSPC) {
        }
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public static boolean m6595(TorrentHandle torrentHandle, TorrentHandle torrentHandle2) {
        return (torrentHandle == null || torrentHandle2 == null || !torrentHandle.swig().op_eq(torrentHandle2.swig())) ? false : true;
    }

    @Override // com.frostwire.jlibtorrent.SessionManager
    public final boolean isPaused() {
        return swig() != null && super.isPaused();
    }

    @Override // com.frostwire.jlibtorrent.SessionManager
    public final void onAfterStart() {
        super.onAfterStart();
        this.f8553.set(true);
        if (this.f8556 != null) {
            ip_filter ip_filterVar = (ip_filter) this.f8556.f17694.f13864;
            if (ip_filterVar == null) {
                ip_filterVar = new ip_filter();
            }
            if (swig() != null && swig().is_valid()) {
                swig().set_ip_filter(ip_filterVar);
            }
        }
        synchronized (this.f8564) {
            this.f8561 = null;
            this.O = true;
        }
        m6624(false);
        if (this.f8556 != null) {
            this.f8556.getClass();
        }
        this.f8550.set(false);
        zh1 zh1Var = this.f8557;
        try {
            Handler m6616 = m6616();
            m6616.removeCallbacks(zh1Var);
            m6616.post(zh1Var);
        } catch (Throwable unused) {
        }
        synchronized (this.f8548) {
            ArrayList arrayList = new ArrayList(this.f8548.values());
            this.f8548.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ir2 ir2Var = (ir2) it.next();
                m6600(ir2Var.f7409, ir2Var.f7408);
            }
        }
    }

    @Override // com.frostwire.jlibtorrent.SessionManager
    public final void onAfterStop() {
        super.onAfterStop();
        PosixCalls.m2665("");
    }

    @Override // com.frostwire.jlibtorrent.SessionManager
    public final void onApplySettings(SettingsPack settingsPack) {
        m6623();
    }

    @Override // com.frostwire.jlibtorrent.SessionManager
    public final void onBeforeStart() {
        addListener(this.f8554);
    }

    @Override // com.frostwire.jlibtorrent.SessionManager
    public final void onBeforeStop() {
        synchronized (this.f8564) {
            this.O = false;
        }
        removeListener(this.f8554);
        m6593(this);
        this.f8550.set(true);
        try {
            Handler handler = this.f8544;
            if (handler != null) {
                handler.removeCallbacks(this.f8557);
            }
        } catch (Throwable unused) {
        }
        m6623();
        try {
            synchronized (this.f8552) {
                this.f8552.notifyAll();
            }
            this.f8549.clear();
            this.f8545.clear();
            this.f8538.clear();
            synchronized (this.f8548) {
                this.f8548.clear();
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:54:0x0158
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    @Override // com.frostwire.jlibtorrent.SessionManager
    public final void start() {
        /*
            Method dump skipped, instructions count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i.kr2.start():void");
    }

    @Override // com.frostwire.jlibtorrent.SessionManager
    public final void stop() {
        ThreadPoolExecutor threadPoolExecutor;
        ThreadPoolExecutor threadPoolExecutor2;
        this.f8551.set(true);
        this.f8543.incrementAndGet();
        try {
            synchronized (this.f8558) {
                threadPoolExecutor = this.f8566;
                threadPoolExecutor2 = this.f8560;
            }
            if (threadPoolExecutor != null) {
                threadPoolExecutor.shutdown();
            }
            if (threadPoolExecutor2 != null) {
                threadPoolExecutor2.shutdown();
            }
        } catch (Throwable unused) {
        }
        try {
            super.stop();
        } finally {
            this.f8543.decrementAndGet();
        }
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final yq2 m6596(DownloadInfo downloadInfo, TorrentHandle torrentHandle) {
        yq2 yq2Var = (yq2) this.f8549.m6134(downloadInfo.getHash());
        if (yq2Var == null) {
            return new yq2(this.f8555, this, torrentHandle, downloadInfo);
        }
        if (yq2Var.f16940 == null) {
            yq2Var.f16940 = torrentHandle;
        }
        DownloadInfo downloadInfo2 = yq2Var.f16933;
        if (downloadInfo2 == downloadInfo) {
            return yq2Var;
        }
        downloadInfo2.getTorrent().setPriorities(downloadInfo.getTorrent().getFiles());
        return yq2Var;
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final Boolean m6597(yq2 yq2Var, int i2, String str) {
        String hash = yq2Var.f16933.getHash();
        DownloadInfo downloadInfo = yq2Var.f16933;
        ox0 m4567 = d43.m4567(this.f8555);
        int i3 = 1;
        if (i2 != 130 || (!downloadInfo.shouldRetry(i2, m4567.f11026) && !m4567.m7930(i2))) {
            yq2Var.f16929 = true;
            yq2Var.f16940.pause();
            synchronized (this.f8541) {
                if (this.f8549.m6132(yq2Var, hash)) {
                    this.f8541.remove(hash);
                }
            }
            this.f8549.m6132(yq2Var, yq2Var.f16933.getUUID());
            downloadInfo.setState(i2).setExtraMessage(str).resetRetries();
            return Boolean.FALSE;
        }
        long j = yq2Var.f16928;
        er2 er2Var = (er2) this.f8538.m6134(hash);
        if (er2Var != null && er2Var.f5200 == yq2Var && er2Var.f5199 == j) {
            return null;
        }
        downloadInfo.setState(R.styleable.AppCompatTheme_textColorSearchUrl).setError(i2).setExtraMessage(str);
        er2 er2Var2 = new er2(yq2Var, j);
        this.f8538.put(er2Var2, hash);
        yq2Var.f16940.pause();
        m6616().postDelayed(new zq2(this, er2Var2, i3), Math.max(m4567.f11022, 3000));
        return Boolean.TRUE;
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final void m6598(yq2 yq2Var, boolean z) {
        fr2 fr2Var;
        String upperCase = yq2Var.f16933.getHash().toUpperCase(Locale.ROOT);
        fr2 fr2Var2 = new fr2(this, upperCase, yq2Var, z);
        synchronized (this.f8542) {
            fr2Var = (fr2) this.f8546.putIfAbsent(upperCase, fr2Var2);
            if (fr2Var != null) {
                fr2Var.f5721.set(true);
            }
        }
        if (fr2Var == null) {
            p7.m8078().m8121(fr2Var2);
        }
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final void m6599(TorrentInfo torrentInfo, File file, lx0 lx0Var, Torrent torrent, Priority[] priorityArr) {
        String str;
        if (swig() != null) {
            if (torrentInfo.isValid()) {
                torrent_info swig = torrentInfo.swig();
                String m10294 = (swig == null || !swig.is_valid()) ? "" : z41.m10294(swig.info_hashes());
                if (!d43.m4749(m10294)) {
                    String upperCase = m10294.toUpperCase(Locale.ROOT);
                    synchronized (this.f8565.computeIfAbsent(upperCase, new si1(22))) {
                        m6604(torrentInfo, m10294, upperCase, file, lx0Var, torrent, priorityArr);
                    }
                    return;
                }
                str = "torrent info hash not available";
            } else {
                str = "torrent info not valid";
            }
            jk.m6316(str);
        }
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final boolean m6600(DownloadInfo downloadInfo, long j) {
        if (downloadInfo != null) {
            String hash = downloadInfo.getHash();
            p7 p7Var = this.f8542;
            if (p7Var.m8088(hash)) {
                try {
                    m6602(downloadInfo, j);
                    p7Var.m8084(hash);
                    return true;
                } catch (Throwable th) {
                    p7Var.m8084(hash);
                    throw th;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final void m6601(yq2 yq2Var, lx0 lx0Var, lx0 lx0Var2, AtomicLong atomicLong, AtomicLong atomicLong2, AtomicBoolean atomicBoolean) {
        StringBuilder sb;
        if (lx0.m6995(lx0Var.f9191).equals(lx0.m6995(lx0Var2.f9191))) {
            return;
        }
        if (lx0Var.m7023()) {
            if (lx0Var2.m7027()) {
                Iterator it = lx0Var.m7032(atomicBoolean).iterator();
                while (it.hasNext()) {
                    lx0 lx0Var3 = (lx0) it.next();
                    m6601(yq2Var, lx0Var3, new lx0(lx0Var2.f9191, lx0Var3.f9191.getName()), atomicLong, atomicLong2, atomicBoolean);
                }
                return;
            }
            sb = new StringBuilder("Unable to create destination directory ");
        } else if (lx0Var2.m7000()) {
            FileInputStream m7012 = lx0Var.m7012();
            try {
                FileOutputStream m7025 = lx0Var2.m7025(null);
                try {
                    if (m7012 == null || m7025 == null) {
                        throw new FileNotFoundException("Unable to open torrent move streams");
                    }
                    byte[] bArr = new byte[IOUtil.DEFAULT_COPY_BUFFER_SIZE];
                    while (true) {
                        int read = m7012.read(bArr);
                        if (read == -1) {
                            m7025.flush();
                            m7025.getFD().sync();
                            m7025.close();
                            m7012.close();
                            return;
                        }
                        m7025.write(bArr, 0, read);
                        atomicLong2.addAndGet(read);
                        if (this.f8556 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (currentTimeMillis - atomicLong.get() >= 1000) {
                                atomicLong.set(currentTimeMillis);
                                float length = yq2Var.f16933.getLength() > 0 ? (float) ((atomicLong2.get() * 100) / yq2Var.f16933.getLength()) : 0.0f;
                                DownloadService downloadService = this.f8556;
                                if (length > 100.0f) {
                                    length = 100.0f;
                                }
                                if (!downloadService.f17645.get()) {
                                    DownloadInfo downloadInfo = yq2Var.f16933;
                                    downloadInfo.setState(158);
                                    downloadInfo.setPercent(length);
                                    downloadService.m10651(downloadInfo);
                                }
                            }
                        }
                    }
                } finally {
                }
            } finally {
            }
        } else {
            sb = new StringBuilder("Unable to replace destination ");
        }
        vk0.m9708(f30.m5293(lx0Var2.f9191, sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
    
        if (r0 != null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
    
        r13 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ba, code lost:
    
        if (r0 != null) goto L42;
     */
    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6602(final DownloadInfo downloadInfo, long j) {
        kr2 kr2Var;
        yq2 yq2Var;
        Priority[] priorityArr;
        kr2 kr2Var2;
        TorrentHandle torrentHandle;
        DownloadInfo downloadInfo2;
        long j2;
        yq2 yq2Var2;
        yq2 yq2Var3;
        DownloadService downloadService;
        DownloadInfo downloadInfo3;
        yq2 yq2Var4;
        DownloadInfo downloadInfo4;
        dr2 dr2Var = (dr2) this.f8547.m6134(downloadInfo.getUUID());
        if (dr2Var != null && dr2Var.f4575 != j && this.f8547.m6132(dr2Var, downloadInfo.getUUID())) {
            dr2Var.f4576.countDown();
        }
        final int i2 = 1;
        try {
            if (!TextUtils.isEmpty(downloadInfo.getHash()) && (yq2Var4 = (yq2) this.f8549.m6134(downloadInfo.getHash())) != null && (downloadInfo4 = yq2Var4.f16933) != null && downloadInfo4.isForceDownload() && !yq2Var4.f16933.isPausedOrPausingOrDeletingOrDeleted()) {
                downloadInfo.setForceDownload(true);
            }
        } catch (Throwable unused) {
        }
        Torrent torrent = downloadInfo.getTorrent();
        if (this.f8556 != null) {
            if (this.f8556.m10632(this.f8555)) {
                downloadInfo.setState(148);
                yq2 yq2Var5 = d43.m4749(torrent.getHash()) ? null : (yq2) this.f8549.m6135(torrent.getHash());
                downloadService = this.f8556;
                if (yq2Var5 != null) {
                    downloadInfo3 = yq2Var5.f16933;
                }
                downloadService.m10621(downloadInfo, j);
            }
            DownloadService downloadService2 = this.f8556;
            if (downloadService2.m10634(downloadService2.m10607())) {
                downloadInfo.setState(162);
                yq2 yq2Var6 = d43.m4749(torrent.getHash()) ? null : (yq2) this.f8549.m6135(torrent.getHash());
                downloadService = this.f8556;
                if (yq2Var6 != null) {
                    downloadInfo3 = yq2Var6.f16933;
                }
                downloadService.m10621(downloadInfo, j);
            }
        }
        final int i3 = 0;
        if (swig() == null) {
            yq2 yq2Var7 = (yq2) this.f8549.m6134(downloadInfo.getUUID());
            if (yq2Var7 == null) {
                yq2Var7 = new yq2(this.f8555, this, downloadInfo);
                yq2Var7.f16929 = false;
            } else {
                yq2Var7.m10185();
            }
            synchronized (this.f8548) {
                this.f8548.put(downloadInfo.getUUID(), new ir2(downloadInfo, j));
            }
            yq2Var7.f16928 = j;
            yq2Var7.f16933.setState(102);
            if (this.f8556 != null) {
                this.f8556.m10623(yq2Var7);
                return;
            }
            return;
        }
        jr2 jr2Var = (jr2) this.f8545.m6134(torrent.getHash());
        if (jr2Var != null) {
            synchronized (jr2Var) {
                if (jr2Var.f7966.f8545.m6134(jr2Var.f7962) == jr2Var) {
                    jr2Var.f7964 = downloadInfo;
                    jr2Var.f7959 = j;
                    jr2Var.f7960 = false;
                    return;
                }
            }
        }
        if (!d43.m4749(torrent.getHash()) && downloadInfo.isWifiOnlySchedulerOrNotForced() && !d43.m4288(this.f8555)) {
            if (downloadInfo.getRetries() < 1) {
                mz.m7342(this.f8555).m7427(128, downloadInfo.getUUID());
            }
            downloadInfo.setState(R.styleable.AppCompatTheme_textColorSearchUrl).setError(128).incrementRetries();
            yq2 yq2Var8 = (yq2) this.f8549.m6134(torrent.getHash());
            if (yq2Var8 == null) {
                yq2Var8 = new yq2(this.f8555, this, downloadInfo);
                this.f8549.put(yq2Var8, torrent.getHash());
            } else {
                yq2Var8.m10185();
                yq2Var8.f16933.copy(downloadInfo, false);
            }
            yq2Var8.f16928 = j;
            if (this.f8556 != null) {
                this.f8556.m10626(yq2Var8, j, true);
            }
            int i4 = d43.m4567(this.f8555).f11022;
            if (i4 < 5000) {
                i4 = 5000;
            }
            Handler handler = this.f8544;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                this.f8544 = handler;
            }
            handler.postDelayed(new Runnable(this) { // from class: i.ar2

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ kr2 f2819;

                {
                    this.f2819 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String hash;
                    b90 b90Var;
                    int i5 = i3;
                    kr2 kr2Var3 = this.f2819;
                    DownloadInfo downloadInfo5 = downloadInfo;
                    io ioVar = kr2Var3.f8549;
                    if (i5 != 0) {
                        yq2 yq2Var9 = (yq2) ioVar.m6134(downloadInfo5.getHash());
                        if (yq2Var9 == null) {
                            return;
                        }
                        long j3 = yq2Var9.f16928;
                        hash = downloadInfo5.getHash();
                        b90Var = new b90(kr2Var3, downloadInfo5, yq2Var9, j3, 1);
                    } else {
                        yq2 yq2Var10 = (yq2) ioVar.m6134(downloadInfo5.getHash());
                        if (yq2Var10 == null) {
                            return;
                        }
                        long j4 = yq2Var10.f16928;
                        hash = downloadInfo5.getHash();
                        b90Var = new b90(kr2Var3, downloadInfo5, yq2Var10, j4, 1);
                    }
                    kr2Var3.m6625(b90Var, hash);
                }
            }, i4);
            return;
        }
        if (!d43.m4749(torrent.getHash()) && downloadInfo.getState() == 138) {
            if (downloadInfo.getRetries() < 1) {
                mz.m7342(this.f8555).m7427(134, downloadInfo.getUUID());
            }
            downloadInfo.setState(R.styleable.AppCompatTheme_textColorSearchUrl).setError(134).incrementRetries();
            yq2 yq2Var9 = (yq2) this.f8549.m6134(torrent.getHash());
            if (yq2Var9 == null) {
                yq2Var9 = new yq2(this.f8555, this, downloadInfo);
                this.f8549.put(yq2Var9, torrent.getHash());
            } else {
                yq2Var9.m10185();
                yq2Var9.f16933.copy(downloadInfo, false);
            }
            yq2Var9.f16928 = j;
            if (this.f8556 != null) {
                this.f8556.m10626(yq2Var9, j, true);
            }
            Handler handler2 = this.f8544;
            if (handler2 == null) {
                handler2 = new Handler(Looper.getMainLooper());
                this.f8544 = handler2;
            }
            handler2.postDelayed(new Runnable(this) { // from class: i.ar2

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ kr2 f2819;

                {
                    this.f2819 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String hash;
                    b90 b90Var;
                    int i5 = i2;
                    kr2 kr2Var3 = this.f2819;
                    DownloadInfo downloadInfo5 = downloadInfo;
                    io ioVar = kr2Var3.f8549;
                    if (i5 != 0) {
                        yq2 yq2Var92 = (yq2) ioVar.m6134(downloadInfo5.getHash());
                        if (yq2Var92 == null) {
                            return;
                        }
                        long j3 = yq2Var92.f16928;
                        hash = downloadInfo5.getHash();
                        b90Var = new b90(kr2Var3, downloadInfo5, yq2Var92, j3, 1);
                    } else {
                        yq2 yq2Var10 = (yq2) ioVar.m6134(downloadInfo5.getHash());
                        if (yq2Var10 == null) {
                            return;
                        }
                        long j4 = yq2Var10.f16928;
                        hash = downloadInfo5.getHash();
                        b90Var = new b90(kr2Var3, downloadInfo5, yq2Var10, j4, 1);
                    }
                    kr2Var3.m6625(b90Var, hash);
                }
            }, Math.max(d43.m4567(this.f8555).f11022, 1000));
            return;
        }
        TorrentHandle m10293 = z41.m10293(this, torrent.getHash());
        if (m10293 != null) {
            kr2Var = this;
            yq2Var = (yq2) kr2Var.f8549.m6134(torrent.getHash());
            TorrentStatus status = m10293.status(a43.f2511);
            try {
                boolean isFinished = status.isFinished();
                try {
                    if (new File(torrent.getTorrentFile()).exists()) {
                        try {
                            priorityArr = O(torrent, z41.m10288(new File(torrent.getTorrentFile())));
                        } catch (Throwable th) {
                            throw th;
                        }
                    } else {
                        try {
                            priorityArr = O(torrent, m10293.torrentFile());
                        } catch (Throwable unused2) {
                            priorityArr = null;
                        }
                    }
                    if (priorityArr != null) {
                        m6590(m10293, priorityArr);
                    }
                } catch (Throwable unused3) {
                    priorityArr = null;
                }
                status = m10293.status(a43.f2511);
                if (status.isFinished()) {
                    if (!d43.m4280(m10293, null, priorityArr)) {
                        torrentHandle = m10293;
                        downloadInfo2 = downloadInfo;
                        j2 = j;
                        yq2Var2 = yq2Var;
                        kr2Var.m6607(yq2Var2, torrentHandle, downloadInfo2, j2);
                        return;
                    }
                    if (!d43.m4567(kr2Var.f8555).f11075) {
                        yq2 m6596 = kr2Var.m6596(downloadInfo, m10293);
                        m6596.f16928 = j;
                        kr2Var.m6598(m6596, isFinished);
                        return;
                    }
                }
                kr2Var2 = kr2Var;
                if (yq2Var == null) {
                    yq2Var = new yq2(kr2Var2.f8555, kr2Var2, m10293, downloadInfo);
                    kr2Var2.f8549.put(yq2Var, torrent.getHash());
                } else {
                    yq2Var.m10185();
                    yq2Var.f16933.copy(downloadInfo, false);
                }
                yq2Var.f16928 = j;
                yq2Var.f16929 = false;
                if (kr2Var2.f8556 != null) {
                    kr2Var2.f8556.m10623(yq2Var);
                }
                if (yq2Var.f16940 == null) {
                    yq2Var.f16940 = m10293;
                }
                if (yq2Var.f16933.getTorrent().getNewTrackers() != null) {
                    yq2Var.m10184();
                } else {
                    i2 = 0;
                }
                yq2Var.m10186(yq2Var.f16933.getDownLimitScheduler());
                yq2Var.m10201(yq2Var.f16933.getUpLimit());
                boolean isSequential = downloadInfo.getTorrent().isSequential();
                boolean z = d43.m4567(kr2Var2.f8555).f11113;
                d43.O(m10293, new torrent_flags_t[]{TorrentFlags.AUTO_MANAGED, TorrentFlags.UPLOAD_MODE, isSequential ? null : TorrentFlags.SEQUENTIAL_DOWNLOAD, z ? TorrentFlags.DISABLE_PEX : null}, new torrent_flags_t[]{isSequential ? TorrentFlags.SEQUENTIAL_DOWNLOAD : null, z ? null : TorrentFlags.DISABLE_PEX});
                m10293.resume();
                yq2Var.m10199(false);
                if (kr2Var2.f8556 != null) {
                    kr2Var2.f8556.m10622(yq2Var, yq2Var.f16928);
                    if (i2 == 0) {
                        return;
                    }
                    kr2Var2.f8556.m10645(yq2Var);
                    return;
                }
                return;
            } catch (Throwable th2) {
                d43.m4462(status);
                throw th2;
            }
        }
        if (d43.m4749(torrent.getTorrentFile())) {
            if (!d43.m4749(downloadInfo.getUri())) {
                yq2Var3 = new yq2(this.f8555, this, downloadInfo);
                yq2Var3.f16928 = j;
                this.f8549.put(yq2Var3, downloadInfo.getUUID());
                m6615(yq2Var3, j);
                return;
            }
            downloadInfo.setState(138);
            if (this.f8556 == null) {
                return;
            }
            downloadService = this.f8556;
        } else {
            if (new File(torrent.getTorrentFile()).exists()) {
                downloadInfo.setState(102);
                TorrentInfo m10288 = z41.m10288(new File(torrent.getTorrentFile()));
                try {
                    TorrentHandle m102932 = z41.m10293(this, z41.m10297(m10288));
                    Priority[] O = O(torrent, m10288);
                    if (m102932 == null) {
                        File file = new File(downloadInfo.getDir());
                        lx0 lx0Var = new lx0(torrent.getResumeFile());
                        yq2 yq2Var10 = new yq2(this.f8555, this, downloadInfo);
                        yq2Var10.f16929 = false;
                        yq2Var10.f16928 = j;
                        if (this.f8556 != null) {
                            this.f8556.m10623(yq2Var10);
                        }
                        this.f8549.put(yq2Var10, z41.m10297(m10288));
                        kr2Var = this;
                        kr2Var.m6599(m10288, file, lx0Var, torrent, O);
                    } else {
                        kr2Var = this;
                    }
                    if (m102932 != null) {
                        status_flags_t status_flags_tVar = a43.f2511;
                        TorrentStatus status2 = m102932.status(status_flags_tVar);
                        try {
                            boolean isFinished2 = status2.isFinished();
                            d43.m4462(status2);
                            m6590(m102932, O);
                            try {
                                if (m102932.status(status_flags_tVar).isFinished()) {
                                    if (!d43.m4280(m102932, null, O)) {
                                        torrentHandle = m102932;
                                        yq2Var2 = (yq2) kr2Var.f8549.m6134(downloadInfo.getHash());
                                        downloadInfo2 = downloadInfo;
                                        j2 = j;
                                        kr2Var.m6607(yq2Var2, torrentHandle, downloadInfo2, j2);
                                        return;
                                    }
                                    if (!d43.m4567(kr2Var.f8555).f11075) {
                                        yq2 m65962 = kr2Var.m6596(downloadInfo, m102932);
                                        m65962.f16928 = j;
                                        kr2Var.m6598(m65962, isFinished2);
                                        return;
                                    }
                                }
                                yq2Var = (yq2) kr2Var.f8549.m6134(torrent.getHash());
                                if (yq2Var == null) {
                                    yq2Var = new yq2(kr2Var.f8555, kr2Var, m102932, downloadInfo);
                                    kr2Var.f8549.put(yq2Var, torrent.getHash());
                                } else {
                                    yq2Var.m10185();
                                    yq2Var.f16933.copy(downloadInfo, false);
                                }
                                yq2Var.f16928 = j;
                                yq2Var.f16929 = false;
                                if (kr2Var.f8556 != null) {
                                    kr2Var.f8556.m10623(yq2Var);
                                }
                                if (yq2Var.f16940 == null) {
                                    yq2Var.f16940 = m102932;
                                }
                                if (yq2Var.f16933.getTorrent().getNewTrackers() != null) {
                                    yq2Var.m10184();
                                } else {
                                    i2 = 0;
                                }
                                yq2Var.m10186(yq2Var.f16933.getDownLimitScheduler());
                                yq2Var.m10201(yq2Var.f16933.getUpLimit());
                                boolean isSequential2 = downloadInfo.getTorrent().isSequential();
                                boolean z2 = d43.m4567(kr2Var.f8555).f11113;
                                d43.O(m102932, new torrent_flags_t[]{TorrentFlags.AUTO_MANAGED, TorrentFlags.UPLOAD_MODE, isSequential2 ? null : TorrentFlags.SEQUENTIAL_DOWNLOAD, z2 ? TorrentFlags.DISABLE_PEX : null}, new torrent_flags_t[]{isSequential2 ? TorrentFlags.SEQUENTIAL_DOWNLOAD : null, z2 ? null : TorrentFlags.DISABLE_PEX});
                                m102932.resume();
                                yq2Var.m10199(false);
                                if (kr2Var.f8556 != null) {
                                    kr2Var.f8556.m10622(yq2Var, yq2Var.f16928);
                                    if (i2 != 0) {
                                        kr2Var2 = kr2Var;
                                        kr2Var2.f8556.m10645(yq2Var);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } finally {
                            }
                        } finally {
                        }
                    }
                    return;
                } finally {
                    m10288.swig().delete();
                }
            }
            if (!d43.m4749(downloadInfo.getUri())) {
                yq2Var3 = (yq2) this.f8549.m6134(downloadInfo.getHash());
                if (yq2Var3 == null) {
                    yq2Var3 = new yq2(this.f8555, this, downloadInfo);
                    this.f8549.put(yq2Var3, downloadInfo.getHash());
                } else {
                    yq2Var3.m10185();
                    yq2Var3.f16933.copy(downloadInfo, false);
                }
                yq2Var3.f16928 = j;
                m6615(yq2Var3, j);
                return;
            }
            downloadInfo.setState(138);
            if (this.f8556 == null) {
                return;
            }
            downloadService = this.f8556;
        }
        downloadService.m10621(downloadInfo, j);
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final void m6603(String str) {
        this.f8542.m8084(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01b2, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x011c, code lost:
    
        r10.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x011a, code lost:
    
        if (r10 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010a, code lost:
    
        if (r10 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x011f, code lost:
    
        if (r11 != null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0121, code lost:
    
        r11 = com.frostwire.jlibtorrent.swig.add_torrent_params.create_instance();
        r11.setAdded_time(r7);
        r11.setActive_time(r3);
        r11.setSeeding_time(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x012e, code lost:
    
        if (r13 == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0130, code lost:
    
        r11.set_trackers(r13);
        r11.set_tracker_tiers(r14);
        r13.delete();
        r14.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x013c, code lost:
    
        if (r0 == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x013e, code lost:
    
        r3 = r11.getFlags().or_(com.frostwire.jlibtorrent.TorrentFlags.OVERRIDE_TRACKERS);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0148, code lost:
    
        r11.setFlags(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x014f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0150, code lost:
    
        r3.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0153, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0154, code lost:
    
        r11.set_ti(r17.swig());
        r11.setSave_path(r20.getAbsolutePath());
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0162, code lost:
    
        if (r23 == null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0164, code lost:
    
        r0 = r17.files().numFiles();
        r3 = r23.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x016d, code lost:
    
        if (r0 != r3) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x016f, code lost:
    
        r0 = new com.frostwire.jlibtorrent.swig.byte_vector();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0174, code lost:
    
        if (r5 >= r3) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        r0.add(java.lang.Byte.valueOf((byte) r23[r5].swig()));
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0187, code lost:
    
        r11.set_file_priorities2(r0);
        r0.delete();
        r0 = new com.frostwire.jlibtorrent.swig.byte_vector();
        r11.set_piece_priorities2(r0);
        r0.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0199, code lost:
    
        i.jk.m6316("priorities count should be equals to the number of files");
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x019d, code lost:
    
        r0 = i.d43.m4567(r16.f8555).f11113;
        r2 = r11.getFlags();
        r3 = com.frostwire.jlibtorrent.TorrentFlags.AUTO_MANAGED;
        r4 = com.frostwire.jlibtorrent.TorrentFlags.UPLOAD_MODE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ad, code lost:
    
        if (r0 == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01af, code lost:
    
        r5 = com.frostwire.jlibtorrent.TorrentFlags.DISABLE_PEX;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b3, code lost:
    
        r3 = new com.frostwire.jlibtorrent.swig.torrent_flags_t[]{r3, r4, r5};
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01b7, code lost:
    
        if (r0 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b9, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01bd, code lost:
    
        r2 = i.d43.m4361(r2, r3, new com.frostwire.jlibtorrent.swig.torrent_flags_t[]{r0});
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01c5, code lost:
    
        if (r2 == null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01cd, code lost:
    
        r11.setFlags(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01d0, code lost:
    
        if (r6 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01d2, code lost:
    
        if (r6 == r2) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01d4, code lost:
    
        r6.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01d7, code lost:
    
        r2.delete();
        r2 = new com.frostwire.jlibtorrent.swig.error_code();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01df, code lost:
    
        swig().add_torrent(r11, r2).delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01f1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01f2, code lost:
    
        r2.delete();
        r11.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01f8, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01f9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01fa, code lost:
    
        if (r6 != null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01fe, code lost:
    
        r6.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0201, code lost:
    
        r2.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0204, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01c7, code lost:
    
        r6 = r2.or_(com.frostwire.jlibtorrent.TorrentFlags.UPDATE_SUBSCRIBE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01bb, code lost:
    
        r0 = com.frostwire.jlibtorrent.TorrentFlags.DISABLE_PEX;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0107  */
    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6604(TorrentInfo torrentInfo, String str, String str2, File file, lx0 lx0Var, Torrent torrent, Priority[] priorityArr) {
        Priority[] array;
        byte_vector byte_vectorVar;
        error_code error_codeVar;
        int i2;
        int i3;
        add_torrent_params add_torrent_paramsVar;
        boolean z;
        string_vector string_vectorVar;
        int_vector int_vectorVar;
        if (swig() == null) {
            return;
        }
        torrent_handle m10291 = z41.m10291(swig(), str);
        int i4 = 0;
        if (m10291 != null) {
            try {
                if (m10291.is_valid()) {
                    if (priorityArr == null) {
                        array = Priority.array(Priority.NORMAL, torrentInfo.numFiles());
                    } else {
                        if (torrentInfo.numFiles() != priorityArr.length) {
                            throw new IllegalArgumentException("priorities count should be equals to the number of files");
                        }
                        array = priorityArr;
                    }
                    int_vector int_vectorVar2 = new int_vector();
                    while (i4 < array.length) {
                        int_vectorVar2.add(Integer.valueOf(array[i4].swig()));
                        i4++;
                    }
                    try {
                        m10291.prioritize_files2(int_vectorVar2);
                        return;
                    } finally {
                        int_vectorVar2.delete();
                    }
                }
            } finally {
                m10291.delete();
            }
        }
        boolean remove = this.f8540.remove(str2);
        if (torrent != null && torrent.takeIgnoreResumeFile()) {
            remove = true;
        }
        torrent_flags_t torrent_flags_tVar = null;
        long j = 0;
        try {
            byte[] m4606 = d43.m4606(lx0Var);
            if (m4606 != null) {
                error_codeVar = new error_code();
                try {
                    byte_vectorVar = Vectors.bytes2byte_vector(m4606);
                    try {
                        add_torrent_paramsVar = add_torrent_params.read_resume_data(byte_vectorVar, error_codeVar);
                        try {
                            if (remove) {
                                if (error_codeVar.value() == 0) {
                                    j = add_torrent_paramsVar.getAdded_time();
                                    i2 = add_torrent_paramsVar.getActive_time();
                                    try {
                                        i3 = add_torrent_paramsVar.getSeeding_time();
                                    } catch (Throwable unused) {
                                        i3 = 0;
                                    }
                                    try {
                                        string_vectorVar = add_torrent_paramsVar.get_trackers();
                                        try {
                                            int_vectorVar = add_torrent_paramsVar.get_tracker_tiers();
                                            try {
                                                torrent_flags_t and_ = add_torrent_paramsVar.getFlags().and_(TorrentFlags.OVERRIDE_TRACKERS);
                                                try {
                                                    z = and_.nonZero();
                                                    and_.delete();
                                                } catch (Throwable th) {
                                                    and_.delete();
                                                    throw th;
                                                }
                                            } catch (Throwable unused2) {
                                                z = false;
                                                if (byte_vectorVar != null) {
                                                    byte_vectorVar.delete();
                                                }
                                            }
                                        } catch (Throwable unused3) {
                                            z = false;
                                            int_vectorVar = null;
                                        }
                                    } catch (Throwable unused4) {
                                        z = false;
                                        string_vectorVar = null;
                                        int_vectorVar = null;
                                        if (byte_vectorVar != null) {
                                        }
                                    }
                                } else {
                                    z = false;
                                    i2 = 0;
                                    i3 = 0;
                                    string_vectorVar = null;
                                    int_vectorVar = null;
                                }
                                try {
                                    d43.m4408(lx0Var);
                                    add_torrent_paramsVar.delete();
                                    add_torrent_paramsVar = null;
                                    if (byte_vectorVar != null) {
                                        byte_vectorVar.delete();
                                    }
                                } catch (Throwable unused5) {
                                    if (byte_vectorVar != null) {
                                    }
                                }
                            } else if (error_codeVar.value() != 0) {
                                throw new IllegalArgumentException("Unable to read the resume data: " + error_codeVar.message());
                            }
                        } catch (Throwable unused6) {
                            i2 = 0;
                            i3 = 0;
                        }
                    } catch (Throwable unused7) {
                        i2 = 0;
                        i3 = 0;
                        add_torrent_paramsVar = null;
                        z = false;
                        string_vectorVar = null;
                        int_vectorVar = null;
                        if (byte_vectorVar != null) {
                        }
                    }
                } catch (Throwable unused8) {
                    byte_vectorVar = null;
                }
            } else {
                byte_vectorVar = null;
                error_codeVar = null;
                add_torrent_paramsVar = null;
            }
            z = false;
            i2 = 0;
            i3 = 0;
            string_vectorVar = null;
            int_vectorVar = null;
            if (byte_vectorVar != null) {
            }
        } catch (Throwable unused9) {
            byte_vectorVar = null;
            error_codeVar = null;
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final boolean m6605(String str, boolean z) {
        p7 p7Var = this.f8542;
        synchronized (p7Var) {
            String m8076 = p7.m8076(str);
            if (((HashSet) p7Var.f11549).contains(m8076)) {
                p7Var.m8095(m8076, z);
                return false;
            }
            return p7Var.m8088(m8076);
        }
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public final boolean m6606(String str) {
        TorrentHandle torrentHandle;
        try {
            yq2 yq2Var = (yq2) this.f8549.m6134(str);
            if (yq2Var != null && (torrentHandle = yq2Var.f16940) != null && torrentHandle.isValid()) {
                yq2Var.f16940.forceReannounce();
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public final void m6607(yq2 yq2Var, TorrentHandle torrentHandle, DownloadInfo downloadInfo, long j) {
        jr2 jr2Var = new jr2(this, downloadInfo.getHash(), torrentHandle, downloadInfo, j);
        this.f8545.put(jr2Var, jr2Var.f7962);
        if (yq2Var != null) {
            synchronized (this.f8541) {
                if (this.f8549.m6132(yq2Var, yq2Var.f16933.getHash())) {
                    this.f8541.remove(yq2Var.f16933.getHash());
                }
            }
            this.f8549.m6132(yq2Var, yq2Var.f16933.getUUID());
        }
        remove(torrentHandle);
        m6616().postDelayed(jr2Var, 500L);
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public final void m6608(DownloadInfo downloadInfo, boolean z) {
        TorrentHandle m10293;
        try {
            synchronized (this.f8548) {
                this.f8548.remove(downloadInfo.getUUID());
            }
            dr2 dr2Var = (dr2) this.f8547.m6135(downloadInfo.getUUID());
            if (dr2Var != null) {
                dr2Var.f4576.countDown();
            }
            jr2 jr2Var = (jr2) this.f8545.m6134(downloadInfo.getHash());
            if (jr2Var != null) {
                jr2Var.m6349();
            }
            yq2 yq2Var = (yq2) this.f8549.m6134(downloadInfo.getHash());
            if (yq2Var != null) {
                yq2Var.f16935 = z;
                if (yq2Var.f16940 == null && (m10293 = z41.m10293(this, downloadInfo.getHash())) != null && m10293.isValid()) {
                    yq2Var.f16940 = m10293;
                }
                TorrentHandle torrentHandle = yq2Var.f16940;
                if (torrentHandle != null && torrentHandle.isValid()) {
                    this.f8542.m8095(downloadInfo.getHash(), z);
                    m6598(yq2Var, true);
                    t80.m9252().m9258(downloadInfo.getUUID());
                }
                this.f8549.m6135(downloadInfo.getHash());
                try {
                    DownloadInfo m7722 = ((om2) t80.m9252().m9257().f9939).m7722(yq2Var.f16933.getHash(), yq2Var.f16933.getUUID());
                    if (m7722 == null || (!m7722.getDir().equals(yq2Var.f16933.getDir()) && !m7722.getName().equals(yq2Var.f16933.getName()))) {
                        d43.m4405(this.f8555, yq2Var.f16933, yq2Var.f16935);
                    }
                } catch (Throwable unused) {
                }
                try {
                    t80.m9252().m9258(yq2Var.f16933.getUUID());
                } catch (Exception unused2) {
                }
                yq2Var.m10195();
                if (this.f8556 != null) {
                    this.f8556.m10625(yq2Var, yq2Var.f16928);
                }
            } else {
                this.f8549.m6135(downloadInfo.getUUID());
                TorrentHandle m102932 = z41.m10293(this, downloadInfo.getHash());
                if (m102932 != null && m102932.isValid()) {
                    yq2 yq2Var2 = new yq2(this.f8555, this, m102932, downloadInfo);
                    yq2Var2.f16935 = z;
                    this.f8549.put(yq2Var2, downloadInfo.getHash());
                    this.f8542.m8095(downloadInfo.getHash(), z);
                    m6598(yq2Var2, true);
                    t80.m9252().m9258(downloadInfo.getUUID());
                }
                try {
                    DownloadInfo m77222 = ((om2) t80.m9252().m9257().f9939).m7722(downloadInfo.getHash(), downloadInfo.getUUID());
                    if (m77222 == null || (!m77222.getDir().equals(downloadInfo.getDir()) && !m77222.getName().equals(downloadInfo.getName()))) {
                        d43.m4405(this.f8555, downloadInfo, z);
                    }
                } catch (Throwable unused3) {
                }
                try {
                    t80.m9252().m9258(downloadInfo.getUUID());
                } catch (Exception unused4) {
                }
                if (this.f8556 != null) {
                    this.f8556.m10625(new yq2(this.f8555, this, downloadInfo), 0L);
                }
            }
            t80.m9252().m9258(downloadInfo.getUUID());
        } catch (Throwable unused5) {
        }
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public final void m6609(ArrayList arrayList) {
        synchronized (this.f8548) {
            if (arrayList == null) {
                this.f8548.clear();
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f8548.remove((String) it.next());
                }
            }
        }
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final void m6610(int i2) {
        try {
            HashSet hashSet = new HashSet(this.f8549.size());
            for (V v : this.f8549.values()) {
                v.f16933.setState(i2).resetRetries();
                TorrentHandle torrentHandle = v.f16940;
                if (torrentHandle == null || !torrentHandle.isValid()) {
                    hashSet.add(v.f16933.getUUID());
                    if (!TextUtils.isEmpty(v.f16933.getHash())) {
                        hashSet.add(v.f16933.getHash());
                    }
                } else {
                    v.f16929 = true;
                    v.f16940.pause();
                }
                if (this.f8556 != null) {
                    this.f8556.m10626(v, v.f16928, false);
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                this.f8549.m6135((String) it.next());
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(74:1|(7:2|3|(1:5)(1:226)|6|(1:8)|9|10)|(6:(2:12|(91:14|(2:(1:(2:18|(1:20)(1:22)))(2:218|(1:220)(1:221))|21)(1:222)|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|42|43|(1:45)(1:206)|46|(1:48)(1:205)|49|(1:204)|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|(1:93)(1:(1:178)(1:179))|94|95|96|97|(1:99)(1:(1:173)(1:174))|100|101|102|103|104|105|106|(5:108|109|110|111|112)(3:(1:161)(1:(1:165)(1:166))|162|163)|113|114|115|(9:117|118|119|120|121|122|123|124|125)(5:149|150|151|152|153)|126|(1:130)|132|133|134|(2:137|135)|138|139))|133|134|(1:135)|138|139)|223|224|40|42|43|(0)(0)|46|(0)(0)|49|(0)|204|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|(0)(0)|94|95|96|97|(0)(0)|100|101|102|103|104|105|106|(0)(0)|113|114|115|(0)(0)|126|(2:128|130)|132|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(80:1|2|3|(1:5)(1:226)|6|(1:8)|9|10|(6:(2:12|(91:14|(2:(1:(2:18|(1:20)(1:22)))(2:218|(1:220)(1:221))|21)(1:222)|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|42|43|(1:45)(1:206)|46|(1:48)(1:205)|49|(1:204)|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|(1:93)(1:(1:178)(1:179))|94|95|96|97|(1:99)(1:(1:173)(1:174))|100|101|102|103|104|105|106|(5:108|109|110|111|112)(3:(1:161)(1:(1:165)(1:166))|162|163)|113|114|115|(9:117|118|119|120|121|122|123|124|125)(5:149|150|151|152|153)|126|(1:130)|132|133|134|(2:137|135)|138|139))|133|134|(1:135)|138|139)|223|224|40|42|43|(0)(0)|46|(0)(0)|49|(0)|204|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|(0)(0)|94|95|96|97|(0)(0)|100|101|102|103|104|105|106|(0)(0)|113|114|115|(0)(0)|126|(2:128|130)|132|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(85:1|2|3|(1:5)(1:226)|6|(1:8)|9|10|(2:12|(91:14|(2:(1:(2:18|(1:20)(1:22)))(2:218|(1:220)(1:221))|21)(1:222)|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|42|43|(1:45)(1:206)|46|(1:48)(1:205)|49|(1:204)|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|(1:93)(1:(1:178)(1:179))|94|95|96|97|(1:99)(1:(1:173)(1:174))|100|101|102|103|104|105|106|(5:108|109|110|111|112)(3:(1:161)(1:(1:165)(1:166))|162|163)|113|114|115|(9:117|118|119|120|121|122|123|124|125)(5:149|150|151|152|153)|126|(1:130)|132|133|134|(2:137|135)|138|139))|223|224|40|42|43|(0)(0)|46|(0)(0)|49|(0)|204|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|(0)(0)|94|95|96|97|(0)(0)|100|101|102|103|104|105|106|(0)(0)|113|114|115|(0)(0)|126|(2:128|130)|132|133|134|(1:135)|138|139|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0269 A[Catch: all -> 0x02ef, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x02ef, blocks: (B:3:0x0003, B:6:0x0010, B:8:0x001c, B:12:0x0024, B:14:0x002c, B:18:0x003a, B:20:0x0040, B:22:0x0043, B:23:0x0055, B:26:0x0062, B:29:0x006d, B:32:0x0078, B:35:0x0083, B:38:0x008e, B:49:0x00fc, B:54:0x011f, B:57:0x013c, B:60:0x014d, B:63:0x015e, B:66:0x016f, B:69:0x0180, B:72:0x0191, B:75:0x01a2, B:78:0x01b3, B:82:0x01bd, B:85:0x01d2, B:88:0x01e7, B:91:0x01fc, B:93:0x0206, B:94:0x0222, B:97:0x0229, B:99:0x0233, B:100:0x024f, B:103:0x0256, B:108:0x0269, B:111:0x0278, B:114:0x02a7, B:117:0x02b1, B:121:0x02bc, B:124:0x02c5, B:128:0x02e3, B:130:0x02e9, B:149:0x02cf, B:152:0x02d8, B:161:0x0284, B:162:0x02a0, B:165:0x028f, B:166:0x0298, B:173:0x023e, B:174:0x0247, B:178:0x0211, B:179:0x021a, B:204:0x0115, B:218:0x0046, B:220:0x004c, B:221:0x004f, B:222:0x0053, B:223:0x0098, B:226:0x000c), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02b1 A[Catch: all -> 0x02ef, TRY_LEAVE, TryCatch #10 {all -> 0x02ef, blocks: (B:3:0x0003, B:6:0x0010, B:8:0x001c, B:12:0x0024, B:14:0x002c, B:18:0x003a, B:20:0x0040, B:22:0x0043, B:23:0x0055, B:26:0x0062, B:29:0x006d, B:32:0x0078, B:35:0x0083, B:38:0x008e, B:49:0x00fc, B:54:0x011f, B:57:0x013c, B:60:0x014d, B:63:0x015e, B:66:0x016f, B:69:0x0180, B:72:0x0191, B:75:0x01a2, B:78:0x01b3, B:82:0x01bd, B:85:0x01d2, B:88:0x01e7, B:91:0x01fc, B:93:0x0206, B:94:0x0222, B:97:0x0229, B:99:0x0233, B:100:0x024f, B:103:0x0256, B:108:0x0269, B:111:0x0278, B:114:0x02a7, B:117:0x02b1, B:121:0x02bc, B:124:0x02c5, B:128:0x02e3, B:130:0x02e9, B:149:0x02cf, B:152:0x02d8, B:161:0x0284, B:162:0x02a0, B:165:0x028f, B:166:0x0298, B:173:0x023e, B:174:0x0247, B:178:0x0211, B:179:0x021a, B:204:0x0115, B:218:0x0046, B:220:0x004c, B:221:0x004f, B:222:0x0053, B:223:0x0098, B:226:0x000c), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0302 A[Catch: all -> 0x031b, LOOP:0: B:135:0x02fc->B:137:0x0302, LOOP_END, TRY_LEAVE, TryCatch #28 {all -> 0x031b, blocks: (B:134:0x02f2, B:135:0x02fc, B:137:0x0302), top: B:133:0x02f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02cf A[Catch: all -> 0x02ef, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x02ef, blocks: (B:3:0x0003, B:6:0x0010, B:8:0x001c, B:12:0x0024, B:14:0x002c, B:18:0x003a, B:20:0x0040, B:22:0x0043, B:23:0x0055, B:26:0x0062, B:29:0x006d, B:32:0x0078, B:35:0x0083, B:38:0x008e, B:49:0x00fc, B:54:0x011f, B:57:0x013c, B:60:0x014d, B:63:0x015e, B:66:0x016f, B:69:0x0180, B:72:0x0191, B:75:0x01a2, B:78:0x01b3, B:82:0x01bd, B:85:0x01d2, B:88:0x01e7, B:91:0x01fc, B:93:0x0206, B:94:0x0222, B:97:0x0229, B:99:0x0233, B:100:0x024f, B:103:0x0256, B:108:0x0269, B:111:0x0278, B:114:0x02a7, B:117:0x02b1, B:121:0x02bc, B:124:0x02c5, B:128:0x02e3, B:130:0x02e9, B:149:0x02cf, B:152:0x02d8, B:161:0x0284, B:162:0x02a0, B:165:0x028f, B:166:0x0298, B:173:0x023e, B:174:0x0247, B:178:0x0211, B:179:0x021a, B:204:0x0115, B:218:0x0046, B:220:0x004c, B:221:0x004f, B:222:0x0053, B:223:0x0098, B:226:0x000c), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x00f9 A[Catch: all -> 0x00fc, TRY_LEAVE, TryCatch #17 {all -> 0x00fc, blocks: (B:43:0x00a7, B:45:0x00d4, B:46:0x00e3, B:48:0x00ed, B:205:0x00f9, B:206:0x00e0), top: B:42:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x00e0 A[Catch: all -> 0x00fc, TryCatch #17 {all -> 0x00fc, blocks: (B:43:0x00a7, B:45:0x00d4, B:46:0x00e3, B:48:0x00ed, B:205:0x00f9, B:206:0x00e0), top: B:42:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d4 A[Catch: all -> 0x00fc, TryCatch #17 {all -> 0x00fc, blocks: (B:43:0x00a7, B:45:0x00d4, B:46:0x00e3, B:48:0x00ed, B:205:0x00f9, B:206:0x00e0), top: B:42:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ed A[Catch: all -> 0x00fc, TryCatch #17 {all -> 0x00fc, blocks: (B:43:0x00a7, B:45:0x00d4, B:46:0x00e3, B:48:0x00ed, B:205:0x00f9, B:206:0x00e0), top: B:42:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0206 A[Catch: all -> 0x02ef, TryCatch #10 {all -> 0x02ef, blocks: (B:3:0x0003, B:6:0x0010, B:8:0x001c, B:12:0x0024, B:14:0x002c, B:18:0x003a, B:20:0x0040, B:22:0x0043, B:23:0x0055, B:26:0x0062, B:29:0x006d, B:32:0x0078, B:35:0x0083, B:38:0x008e, B:49:0x00fc, B:54:0x011f, B:57:0x013c, B:60:0x014d, B:63:0x015e, B:66:0x016f, B:69:0x0180, B:72:0x0191, B:75:0x01a2, B:78:0x01b3, B:82:0x01bd, B:85:0x01d2, B:88:0x01e7, B:91:0x01fc, B:93:0x0206, B:94:0x0222, B:97:0x0229, B:99:0x0233, B:100:0x024f, B:103:0x0256, B:108:0x0269, B:111:0x0278, B:114:0x02a7, B:117:0x02b1, B:121:0x02bc, B:124:0x02c5, B:128:0x02e3, B:130:0x02e9, B:149:0x02cf, B:152:0x02d8, B:161:0x0284, B:162:0x02a0, B:165:0x028f, B:166:0x0298, B:173:0x023e, B:174:0x0247, B:178:0x0211, B:179:0x021a, B:204:0x0115, B:218:0x0046, B:220:0x004c, B:221:0x004f, B:222:0x0053, B:223:0x0098, B:226:0x000c), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0233 A[Catch: all -> 0x02ef, TryCatch #10 {all -> 0x02ef, blocks: (B:3:0x0003, B:6:0x0010, B:8:0x001c, B:12:0x0024, B:14:0x002c, B:18:0x003a, B:20:0x0040, B:22:0x0043, B:23:0x0055, B:26:0x0062, B:29:0x006d, B:32:0x0078, B:35:0x0083, B:38:0x008e, B:49:0x00fc, B:54:0x011f, B:57:0x013c, B:60:0x014d, B:63:0x015e, B:66:0x016f, B:69:0x0180, B:72:0x0191, B:75:0x01a2, B:78:0x01b3, B:82:0x01bd, B:85:0x01d2, B:88:0x01e7, B:91:0x01fc, B:93:0x0206, B:94:0x0222, B:97:0x0229, B:99:0x0233, B:100:0x024f, B:103:0x0256, B:108:0x0269, B:111:0x0278, B:114:0x02a7, B:117:0x02b1, B:121:0x02bc, B:124:0x02c5, B:128:0x02e3, B:130:0x02e9, B:149:0x02cf, B:152:0x02d8, B:161:0x0284, B:162:0x02a0, B:165:0x028f, B:166:0x0298, B:173:0x023e, B:174:0x0247, B:178:0x0211, B:179:0x021a, B:204:0x0115, B:218:0x0046, B:220:0x004c, B:221:0x004f, B:222:0x0053, B:223:0x0098, B:226:0x000c), top: B:2:0x0003 }] */
    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6611() {
        SettingsPack settingsPack;
        j01 m4596;
        int i2;
        int i3;
        int swigValue;
        settings_pack.enc_policy enc_policyVar;
        int i4;
        int swigValue2;
        settings_pack.enc_policy enc_policyVar2;
        int i5;
        int swigValue3;
        settings_pack.enc_level enc_levelVar;
        settings_pack.proxy_type_t proxy_type_tVar;
        try {
            settingsPack = swig() == null ? null : settings();
            m4596 = d43.m4567(this.f8555).m7973() ? d43.m4596() : null;
        } catch (Throwable unused) {
        }
        try {
            if (m4596 != null) {
                String str = m4596.f7480;
                if (m4596.m6181()) {
                    settings_pack.proxy_type_t proxy_type_tVar2 = settings_pack.proxy_type_t.none;
                    int m9748 = vs1.m9748(m4596.f7482);
                    if (m9748 != 1) {
                        if (m9748 == 2) {
                            proxy_type_tVar = TextUtils.isEmpty(str) ? settings_pack.proxy_type_t.socks5 : settings_pack.proxy_type_t.socks5_pw;
                        } else if (m9748 == 3) {
                            proxy_type_tVar = TextUtils.isEmpty(str) ? settings_pack.proxy_type_t.http : settings_pack.proxy_type_t.http_pw;
                        }
                        proxy_type_tVar2 = proxy_type_tVar;
                    } else {
                        proxy_type_tVar2 = settings_pack.proxy_type_t.socks4;
                    }
                    try {
                        settingsPack.setInteger(settings_pack.int_types.proxy_type.swigValue(), proxy_type_tVar2.swigValue());
                    } catch (Throwable unused2) {
                    }
                    try {
                        settingsPack.setInteger(settings_pack.int_types.proxy_port.swigValue(), m4596.f7485);
                    } catch (Throwable unused3) {
                    }
                    try {
                        settingsPack.setString(settings_pack.string_types.proxy_hostname.swigValue(), m4596.f7483);
                    } catch (Throwable unused4) {
                    }
                    try {
                        settingsPack.setString(settings_pack.string_types.proxy_username.swigValue(), m4596.f7480);
                    } catch (Throwable unused5) {
                    }
                    try {
                        settingsPack.setString(settings_pack.string_types.proxy_password.swigValue(), m4596.f7481);
                    } catch (Throwable unused6) {
                    }
                    settingsPack.setBoolean(settings_pack.bool_types.proxy_peer_connections.swigValue(), true);
                    settingsPack.activeDownloads(d43.m4567(this.f8555).f11065);
                    settingsPack.activeSeeds(d43.m4567(this.f8555).f11065);
                    settingsPack.activeLimit(d43.m4567(this.f8555).f11065);
                    if (d43.m4567(this.f8555).f11106 <= 0) {
                        settingsPack.maxPeerlistSize(d43.m4567(this.f8555).f11106);
                    } else {
                        settingsPack.maxPeerlistSize(500);
                    }
                    if (d43.m4567(this.f8555).f11105 <= 0) {
                        settingsPack.connectionsLimit(d43.m4567(this.f8555).f11105);
                    } else {
                        settingsPack.connectionsLimit(500);
                    }
                    i2 = d43.m4567(this.f8555).f11118;
                    if (!d43.m4567(this.f8555).f11077 || i2 <= 0 || i2 > 99999) {
                        i2 = d43.m4595(37000, 57000);
                    }
                    settingsPack.setString(settings_pack.string_types.listen_interfaces.swigValue(), "0.0.0.0:" + i2 + ",[::]:" + i2);
                    settingsPack.setBoolean(settings_pack.bool_types.validate_https_trackers.swigValue(), d43.m4567(this.f8555).f11115);
                    settingsPack.setBoolean(settings_pack.bool_types.enable_dht.swigValue(), d43.m4567(this.f8555).f11114);
                    settingsPack.setBoolean(settings_pack.bool_types.enable_lsd.swigValue(), d43.m4567(this.f8555).f11112);
                    settingsPack.setBoolean(settings_pack.bool_types.enable_incoming_utp.swigValue(), d43.m4567(this.f8555).f11117);
                    settingsPack.setBoolean(settings_pack.bool_types.enable_outgoing_utp.swigValue(), d43.m4567(this.f8555).f11117);
                    settingsPack.setBoolean(settings_pack.bool_types.enable_upnp.swigValue(), d43.m4567(this.f8555).f11116);
                    settingsPack.setBoolean(settings_pack.bool_types.enable_natpmp.swigValue(), d43.m4567(this.f8555).f11108);
                    settingsPack.setBoolean(settings_pack.bool_types.no_atime_storage.swigValue(), false);
                    settingsPack.setBoolean((settings_pack.type_bases.bool_type_base.swigValue() + settings_pack.num_bool_settings) - 1, d43.m4567(this.f8555).f11107);
                    settingsPack.setInteger((settings_pack.type_bases.int_type_base.swigValue() + settings_pack.num_int_settings) - 2, d43.m4567(this.f8555).f11111);
                    settingsPack.setInteger((settings_pack.type_bases.int_type_base.swigValue() + settings_pack.num_int_settings) - 1, d43.m4567(this.f8555).f11109);
                    i3 = d43.m4567(this.f8555).f11110;
                    if (i3 != 1) {
                        swigValue = settings_pack.int_types.in_enc_policy.swigValue();
                        enc_policyVar = settings_pack.enc_policy.pe_forced;
                    } else if (i3 == 2) {
                        swigValue = settings_pack.int_types.in_enc_policy.swigValue();
                        enc_policyVar = settings_pack.enc_policy.pe_disabled;
                    } else {
                        swigValue = settings_pack.int_types.in_enc_policy.swigValue();
                        enc_policyVar = settings_pack.enc_policy.pe_enabled;
                    }
                    settingsPack.setInteger(swigValue, enc_policyVar.swigValue());
                    i4 = d43.m4567(this.f8555).f11098;
                    if (i4 != 1) {
                        swigValue2 = settings_pack.int_types.out_enc_policy.swigValue();
                        enc_policyVar2 = settings_pack.enc_policy.pe_forced;
                    } else if (i4 == 2) {
                        swigValue2 = settings_pack.int_types.out_enc_policy.swigValue();
                        enc_policyVar2 = settings_pack.enc_policy.pe_disabled;
                    } else {
                        swigValue2 = settings_pack.int_types.out_enc_policy.swigValue();
                        enc_policyVar2 = settings_pack.enc_policy.pe_enabled;
                    }
                    settingsPack.setInteger(swigValue2, enc_policyVar2.swigValue());
                    i5 = d43.m4567(this.f8555).f11100;
                    settingsPack.setBoolean(settings_pack.bool_types.prefer_rc4.swigValue(), false);
                    if (i5 != 1) {
                        try {
                            settingsPack.setInteger(settings_pack.int_types.allowed_enc_level.swigValue(), settings_pack.enc_level.pe_both.swigValue());
                        } catch (Throwable unused7) {
                        }
                        settingsPack.setBoolean(settings_pack.bool_types.prefer_rc4.swigValue(), true);
                    } else {
                        if (i5 == 2) {
                            swigValue3 = settings_pack.int_types.allowed_enc_level.swigValue();
                            enc_levelVar = settings_pack.enc_level.pe_plaintext;
                        } else if (i5 == 3) {
                            swigValue3 = settings_pack.int_types.allowed_enc_level.swigValue();
                            enc_levelVar = settings_pack.enc_level.pe_rc4;
                        } else {
                            swigValue3 = settings_pack.int_types.allowed_enc_level.swigValue();
                            enc_levelVar = settings_pack.enc_level.pe_both;
                        }
                        settingsPack.setInteger(swigValue3, enc_levelVar.swigValue());
                    }
                    if (d43.m4567(this.f8555).f11046) {
                        try {
                            settingsPack.setBoolean(settings_pack.bool_types.announce_to_all_tiers.swigValue(), false);
                        } catch (Throwable unused8) {
                        }
                        settingsPack.setBoolean(settings_pack.bool_types.announce_to_all_trackers.swigValue(), false);
                    } else {
                        try {
                            settingsPack.setInteger(settings_pack.int_types.max_concurrent_http_announces.swigValue(), 1000);
                        } catch (Throwable unused9) {
                        }
                        try {
                            settingsPack.setBoolean(settings_pack.bool_types.announce_to_all_tiers.swigValue(), true);
                        } catch (Throwable unused10) {
                        }
                        settingsPack.setBoolean(settings_pack.bool_types.announce_to_all_trackers.swigValue(), true);
                    }
                    if (settingsPack != null && swig() != null) {
                        applySettings(settingsPack);
                        m6623();
                    }
                    m6624(true);
                    for (V v : this.f8549.values()) {
                        v.m10201(v.f16933.getUpLimit());
                        v.m10186(v.f16933.getDownLimitScheduler());
                    }
                    return;
                }
            }
            while (r9.hasNext()) {
            }
            return;
        } catch (Throwable unused11) {
            return;
        }
        settingsPack.setInteger(settings_pack.int_types.proxy_type.swigValue(), settings_pack.proxy_type_t.none.swigValue());
        settingsPack.activeDownloads(d43.m4567(this.f8555).f11065);
        settingsPack.activeSeeds(d43.m4567(this.f8555).f11065);
        settingsPack.activeLimit(d43.m4567(this.f8555).f11065);
        if (d43.m4567(this.f8555).f11106 <= 0) {
        }
        if (d43.m4567(this.f8555).f11105 <= 0) {
        }
        i2 = d43.m4567(this.f8555).f11118;
        if (!d43.m4567(this.f8555).f11077) {
        }
        i2 = d43.m4595(37000, 57000);
        settingsPack.setString(settings_pack.string_types.listen_interfaces.swigValue(), "0.0.0.0:" + i2 + ",[::]:" + i2);
        settingsPack.setBoolean(settings_pack.bool_types.validate_https_trackers.swigValue(), d43.m4567(this.f8555).f11115);
        settingsPack.setBoolean(settings_pack.bool_types.enable_dht.swigValue(), d43.m4567(this.f8555).f11114);
        settingsPack.setBoolean(settings_pack.bool_types.enable_lsd.swigValue(), d43.m4567(this.f8555).f11112);
        settingsPack.setBoolean(settings_pack.bool_types.enable_incoming_utp.swigValue(), d43.m4567(this.f8555).f11117);
        settingsPack.setBoolean(settings_pack.bool_types.enable_outgoing_utp.swigValue(), d43.m4567(this.f8555).f11117);
        settingsPack.setBoolean(settings_pack.bool_types.enable_upnp.swigValue(), d43.m4567(this.f8555).f11116);
        settingsPack.setBoolean(settings_pack.bool_types.enable_natpmp.swigValue(), d43.m4567(this.f8555).f11108);
        settingsPack.setBoolean(settings_pack.bool_types.no_atime_storage.swigValue(), false);
        settingsPack.setBoolean((settings_pack.type_bases.bool_type_base.swigValue() + settings_pack.num_bool_settings) - 1, d43.m4567(this.f8555).f11107);
        settingsPack.setInteger((settings_pack.type_bases.int_type_base.swigValue() + settings_pack.num_int_settings) - 2, d43.m4567(this.f8555).f11111);
        settingsPack.setInteger((settings_pack.type_bases.int_type_base.swigValue() + settings_pack.num_int_settings) - 1, d43.m4567(this.f8555).f11109);
        i3 = d43.m4567(this.f8555).f11110;
        if (i3 != 1) {
        }
        settingsPack.setInteger(swigValue, enc_policyVar.swigValue());
        i4 = d43.m4567(this.f8555).f11098;
        if (i4 != 1) {
        }
        settingsPack.setInteger(swigValue2, enc_policyVar2.swigValue());
        i5 = d43.m4567(this.f8555).f11100;
        settingsPack.setBoolean(settings_pack.bool_types.prefer_rc4.swigValue(), false);
        if (i5 != 1) {
        }
        if (d43.m4567(this.f8555).f11046) {
        }
        if (settingsPack != null) {
            applySettings(settingsPack);
            m6623();
        }
        m6624(true);
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final void m6612() {
        m6624(false);
        try {
            for (V v : this.f8549.values()) {
                if (v.f16933.isWifiOnlySchedulerOrNotForced() && !d43.m4288(this.f8555)) {
                    v.f16930 = true;
                    mz.m7342(this.f8555).m7427(128, v.f16933.getUUID());
                    v.f16933.setState(R.styleable.AppCompatTheme_textColorSearchUrl).setError(128).resetRetries();
                    TorrentHandle torrentHandle = v.f16940;
                    if (torrentHandle != null && torrentHandle.isValid()) {
                        v.f16929 = true;
                        v.f16940.pause();
                    }
                    if (this.f8556 != null) {
                        this.f8556.m10626(v, v.f16928, true);
                    }
                } else if (v.f16930 || !m6621(v)) {
                    v.f16930 = false;
                    m6600(v.f16933, v.f16928);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final void m6613(DownloadInfo downloadInfo, long j, ir2 ir2Var, boolean z) {
        yq2 yq2Var = (yq2) this.f8549.m6134(downloadInfo.getHash());
        if (yq2Var != null) {
            yq2Var.f16929 = true;
            yq2Var.f16930 = false;
            if (yq2Var.f16940 == null || z) {
                if (z) {
                    synchronized (this.f8541) {
                        if (this.f8549.m6132(yq2Var, downloadInfo.getHash())) {
                            this.f8541.remove(yq2Var.f16933.getHash());
                        }
                    }
                } else {
                    this.f8549.m6135(downloadInfo.getHash());
                }
            } else if (m6614(yq2Var)) {
                return;
            }
            if (this.f8556 != null) {
                this.f8556.m10624(yq2Var, j, true);
                return;
            }
            return;
        }
        TorrentHandle m10293 = z41.m10293(this, downloadInfo.getHash());
        if (m10293 != null && m10293.isValid()) {
            yq2 yq2Var2 = new yq2(this.f8555, this, m10293, downloadInfo);
            yq2Var2.f16929 = true;
            this.f8549.put(yq2Var2, downloadInfo.getHash());
            if (m6614(yq2Var2) || this.f8556 == null) {
                return;
            }
            this.f8556.m10624(yq2Var2, j, true);
            return;
        }
        if ((ir2Var != null || z) && this.f8556 != null) {
            yq2 yq2Var3 = (yq2) this.f8549.m6134(downloadInfo.getUUID());
            DownloadService downloadService = this.f8556;
            if (yq2Var3 == null) {
                Context context = this.f8555;
                if (ir2Var != null) {
                    downloadInfo = ir2Var.f7409;
                }
                yq2Var3 = new yq2(context, this, downloadInfo);
            }
            downloadService.m10624(yq2Var3, j, true);
        }
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public final boolean m6614(yq2 yq2Var) {
        Object obj;
        boolean m10192;
        TorrentHandle torrentHandle = yq2Var.f16940;
        try {
            if (torrentHandle != null && torrentHandle.isValid()) {
                TorrentStatus status = torrentHandle.status(a43.f2511);
                try {
                    if (status.hasMetadata()) {
                        synchronized (this.f8541) {
                            if (this.f8549.m6134(yq2Var.f16933.getHash()) == yq2Var) {
                                obj = new Object();
                                this.f8541.put(yq2Var.f16933.getHash(), obj);
                            }
                        }
                        m10192 = yq2Var.m10192();
                        if (!m10192 && obj != null) {
                        }
                        return m10192;
                    }
                } finally {
                    d43.m4462(status);
                }
            }
            m10192 = yq2Var.m10192();
            if (!m10192) {
            }
            return m10192;
        } finally {
            if (obj != null) {
                this.f8541.remove(yq2Var.f16933.getHash(), obj);
            }
        }
        obj = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00f9  */
    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6615(yq2 yq2Var, long j) {
        ThreadPoolExecutor threadPoolExecutor;
        ThreadPoolExecutor threadPoolExecutor2;
        String m10609;
        boolean z;
        int i2;
        boolean z2;
        if (yq2Var.f16928 == j) {
            dr2 dr2Var = new dr2(this, yq2Var, j);
            dr2 dr2Var2 = (dr2) this.f8547.put(dr2Var, yq2Var.f16933.getUUID());
            if (dr2Var2 != null) {
                dr2Var2.f4576.countDown();
            }
            if (this.f8556 != null) {
                DownloadService downloadService = this.f8556;
                yq2Var.m10179(true);
                ConcurrentHashMap concurrentHashMap = downloadService.f17642;
                ConcurrentHashMap concurrentHashMap2 = downloadService.f17641;
                ym ymVar = (ym) concurrentHashMap2.get(yq2Var.f16933.getUUID());
                DownloadInfo downloadInfo = yq2Var.f16933;
                if (downloadService.m10676(downloadInfo.getUUID(), ymVar, j)) {
                    downloadService.m10614("torrent_stale_event", "event=metadata");
                } else {
                    downloadInfo.getUUID();
                    if (ymVar == null) {
                        concurrentHashMap2.putIfAbsent(downloadInfo.getUUID(), new ha0(downloadService, yq2Var, j));
                    }
                    if (!concurrentHashMap.containsKey(downloadInfo.getUUID())) {
                        concurrentHashMap.put(downloadInfo.getUUID(), yq2Var);
                    }
                    if (d43.m4272(downloadInfo.getState(), 0, 106, 102)) {
                        downloadInfo.setState(134);
                    }
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder();
                    AtomicInteger atomicInteger = new AtomicInteger(0);
                    if (downloadService.f17640.get()) {
                        if (!zw1.m10435(downloadService, false)) {
                            m10609 = downloadService.m10609(atomicBoolean, sb, sb2, atomicInteger);
                            z = atomicBoolean.get();
                            i2 = atomicInteger.get();
                            z2 = true;
                            rz0.m8931(downloadService, m10609, sb, sb2, z2, z, i2, true);
                        }
                        if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext()) || !d43.m4567(downloadService.getApplicationContext()).f11148) {
                            downloadService.f17648.m4070(downloadInfo);
                        } else {
                            StringBuilder sb3 = new StringBuilder();
                            downloadService.f17648.m4068(Html.fromHtml(sb3.toString()), downloadService.m10606(sb3));
                        }
                        downloadService.m10657(downloadInfo);
                    } else if (d43.m4567(downloadService.getApplicationContext()).f11031) {
                        m10609 = downloadService.m10609(atomicBoolean, sb, sb2, atomicInteger);
                        z = atomicBoolean.get();
                        i2 = atomicInteger.get();
                        z2 = false;
                        rz0.m8931(downloadService, m10609, sb, sb2, z2, z, i2, true);
                        if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
                        }
                        downloadService.f17648.m4070(downloadInfo);
                        downloadService.m10657(downloadInfo);
                    } else {
                        rz0.m9060(downloadService, downloadInfo);
                        if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
                        }
                        downloadService.f17648.m4070(downloadInfo);
                        downloadService.m10657(downloadInfo);
                    }
                }
            }
            if (dr2Var.m4909()) {
                this.f8547.m6132(dr2Var, yq2Var.f16933.getUUID());
                return;
            }
            if (new lx0(yq2Var.f16933.getUri()).m7014() || !yq2Var.f16933.getUri().toLowerCase(Locale.ROOT).startsWith("magnet:?")) {
                dr2Var.execute();
                return;
            }
            if (!this.f8562.tryAcquire()) {
                synchronized (this.f8558) {
                    ThreadPoolExecutor threadPoolExecutor3 = this.f8560;
                    if (threadPoolExecutor3 == null || threadPoolExecutor3.isShutdown() || this.f8560.isTerminated()) {
                        ThreadPoolExecutor threadPoolExecutor4 = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                        threadPoolExecutor4.allowCoreThreadTimeOut(true);
                        this.f8560 = threadPoolExecutor4;
                    }
                    threadPoolExecutor2 = this.f8560;
                }
                dr2Var.execute(threadPoolExecutor2);
                return;
            }
            dr2Var.f4577 = true;
            try {
                synchronized (this.f8558) {
                    ThreadPoolExecutor threadPoolExecutor5 = this.f8566;
                    if (threadPoolExecutor5 == null || threadPoolExecutor5.isShutdown() || this.f8566.isTerminated()) {
                        ThreadPoolExecutor threadPoolExecutor6 = new ThreadPoolExecutor(10, 10, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                        threadPoolExecutor6.allowCoreThreadTimeOut(true);
                        this.f8566 = threadPoolExecutor6;
                    }
                    threadPoolExecutor = this.f8566;
                }
                dr2Var.execute(threadPoolExecutor);
            } catch (Throwable th) {
                dr2Var.f4577 = false;
                this.f8562.release();
                throw th;
            }
        }
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final Handler m6616() {
        Handler handler = this.f8544;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.f8544 = handler2;
        return handler2;
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final boolean m6617(String str) {
        boolean contains;
        p7 p7Var = this.f8542;
        synchronized (p7Var) {
            contains = ((HashSet) p7Var.f11549).contains(p7.m8076(str));
        }
        return contains;
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final boolean m6618(String str, String str2) {
        boolean z;
        try {
            if (d43.m4749(str2)) {
                return false;
            }
            TorrentHandle m10293 = z41.m10293(this, str2);
            if ((m10293 == null || !m10293.isValid()) && !this.f8549.containsKey(str2)) {
                synchronized (this.f8548) {
                    if (!this.f8548.containsKey(str)) {
                        jr2 jr2Var = (jr2) this.f8545.m6134(str2);
                        if (jr2Var == null) {
                            return false;
                        }
                        synchronized (jr2Var) {
                            if (!jr2Var.f7960) {
                                if (jr2Var.f7966.f8545.m6134(jr2Var.f7962) == jr2Var) {
                                    z = true;
                                }
                            }
                            z = false;
                        }
                        if (!z) {
                            return false;
                        }
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final void m6619(DownloadInfo downloadInfo, long j) {
        yq2 yq2Var = (yq2) this.f8549.m6134(downloadInfo.getHash());
        if (yq2Var != null) {
            yq2Var.m10197(true);
            return;
        }
        TorrentHandle m10293 = z41.m10293(this, downloadInfo.getHash());
        if (m10293 != null) {
            yq2 yq2Var2 = new yq2(this.f8555, this, m10293, downloadInfo);
            yq2Var2.f16928 = j;
            this.f8549.put(yq2Var2, downloadInfo.getHash());
            yq2Var2.m10197(true);
            return;
        }
        Torrent torrent = downloadInfo.getTorrent();
        File file = new File(downloadInfo.getDir());
        lx0 lx0Var = new lx0(torrent.getResumeFile());
        TorrentInfo m10288 = z41.m10288(new File(torrent.getTorrentFile()));
        try {
            Priority[] O = O(torrent, m10288);
            yq2 yq2Var3 = new yq2(this.f8555, this, downloadInfo);
            yq2Var3.f16929 = false;
            yq2Var3.f16927 = true;
            yq2Var3.f16928 = j;
            if (this.f8556 != null) {
                this.f8556.m10623(yq2Var3);
            }
            this.f8549.put(yq2Var3, z41.m10297(m10288));
            m6599(m10288, file, lx0Var, torrent, O);
        } finally {
            m10288.swig().delete();
        }
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final boolean m6620(DownloadInfo downloadInfo, long j) {
        if (!TextUtils.isEmpty(downloadInfo.getHash())) {
            String hash = downloadInfo.getHash();
            p7 p7Var = this.f8542;
            if (p7Var.m8088(hash)) {
                try {
                    m6619(downloadInfo, j);
                    p7Var.m8084(hash);
                    return true;
                } catch (Throwable th) {
                    p7Var.m8084(hash);
                    throw th;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final boolean m6621(yq2 yq2Var) {
        er2 er2Var = (er2) this.f8538.m6134(yq2Var.f16933.getHash());
        return er2Var != null && er2Var.f5200 == yq2Var;
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public final void m6622(w80 w80Var) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        p7.m8078().m8121(new bt1(15, this, countDownLatch));
        start();
        CountDownLatch countDownLatch2 = new CountDownLatch(1);
        p7.m8078().m8121(new bt1(16, w80Var, countDownLatch2));
        try {
            countDownLatch2.await();
        } catch (Throwable unused) {
        }
        try {
            countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public final void m6623() {
        if (swig() != null) {
            try {
                lx0 lx0Var = new lx0(d43.m4627(this.f8555));
                byte[] saveState = saveState();
                if (lx0Var.m7041(saveState)) {
                    int length = saveState.length;
                }
            } catch (Throwable th) {
                Log.getStackTraceString(th);
            }
        }
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public final void m6624(boolean z) {
        try {
            synchronized (this.f8564) {
                session swig = swig();
                if (this.O && swig != null) {
                    String[] m4404 = d43.m4404(this.f8555);
                    z41.m10289(swig, m4404[0], (z || !m4404[1].equals(this.f8561)) && d43.m4567(this.f8555).f11108);
                    this.f8561 = m4404[1];
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public final void m6625(Runnable runnable, String str) {
        String upperCase = str == null ? "" : str.toUpperCase(Locale.ROOT);
        if (this.f8539.add(upperCase)) {
            m6592(new br2(this, runnable, upperCase));
        } else {
            m6616().postDelayed(new br2(this, str, runnable), 500L);
        }
    }
}
