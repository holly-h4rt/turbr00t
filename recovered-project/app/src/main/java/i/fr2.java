package i;

import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.dropbox.core.http.HttpRequestor;
import com.frostwire.jlibtorrent.TorrentHandle;
import com.frostwire.jlibtorrent.TorrentInfo;
import idm.internet.download.manager.DownloadService;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fr2 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final AtomicBoolean f5721 = new AtomicBoolean();

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f5722;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f5723;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f5724;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final yq2 f5725;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean f5726;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final TorrentHandle f5727;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ kr2 f5728;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public Boolean f5729;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f5730;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public long f5731;

    public fr2(kr2 kr2Var, String str, yq2 yq2Var, boolean z) {
        this.f5728 = kr2Var;
        this.f5724 = str;
        this.f5725 = yq2Var;
        this.f5727 = yq2Var.f16940;
        this.f5726 = z;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(4:3|(1:20)|20|(3:22|23|24)(2:26|(7:28|109|(1:34)(2:40|(1:48))|35|(1:39)|37|38)(1:53)))|125|126|(7:128|(3:130|(1:132)(1:134)|133)|135|(1:148)|140|(1:144)|145)|149|(14:160|(3:162|(1:168)(1:166)|167)|169|(1:171)|(1:173)(2:207|(1:209))|174|(8:175|2bd|195|196|(1:198)|37|38|185)|190|2d9|195|196|(0)|37|38)(4:153|(1:157)|158|159)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x00d4, code lost:
    
        r0 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x02fd, code lost:
    
        m5440(r0.booleanValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0305, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0306, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x029a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x029b, code lost:
    
        r0.printStackTrace();
        r0 = r19.f5727;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x02a0, code lost:
    
        if (r0 != null) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x02a8, code lost:
    
        r0 = r19.f5728.m6616();
        r2 = new i.ym0(r19, r4);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        DownloadService downloadService;
        cs2 cs2Var;
        char c;
        long j;
        boolean z;
        boolean containsKey;
        boolean z2;
        int i2 = 28;
        int i3 = 1;
        if (!this.f5722) {
            this.f5721.set(false);
            p7 p7Var = this.f5728.f8542;
            String str = this.f5724;
            p7Var.getClass();
            String m8076 = p7.m8076(str);
            long nanoTime = System.nanoTime();
            loop0: while (true) {
                synchronized (p7Var) {
                    while (true) {
                        cs2Var = (cs2) ((HashMap) p7Var.f11547).get(m8076);
                        if (cs2Var != null && cs2Var.f3838 > 0) {
                            long nanoTime2 = nanoTime - System.nanoTime();
                            if (nanoTime2 <= 0) {
                                break loop0;
                            }
                            try {
                                TimeUnit.NANOSECONDS.timedWait(p7Var, nanoTime2);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                c = 2;
                                if (c != 2) {
                                }
                            }
                        } else {
                            break;
                        }
                    }
                    cs2 cs2Var2 = cs2Var;
                    if (((HashSet) p7Var.f11549).contains(m8076)) {
                        break;
                    }
                    if (cs2Var == null) {
                        Object obj = new Object();
                        ((HashMap) p7Var.f11547).put(m8076, obj);
                        cs2Var2 = obj;
                    }
                    cs2 cs2Var3 = cs2Var2;
                    cs2Var3.f3837 += i3;
                    long j2 = cs2Var3.f3839;
                    try {
                        Boolean bool = Boolean.TRUE;
                        p7 p7Var2 = this.f5728.f8542;
                        j = 0;
                        try {
                            String str2 = this.f5724;
                            synchronized (p7Var2) {
                                containsKey = ((HashMap) p7Var2.f11545).containsKey(p7.m8076(str2));
                            }
                            z = bool.equals(Boolean.valueOf((containsKey || kr2.m6585(this.f5728, this.f5725, this.f5727)) ? i3 : 0));
                        } catch (Exception unused2) {
                            z = false;
                            synchronized (p7Var) {
                            }
                        }
                    } catch (Exception unused3) {
                        j = 0;
                    }
                    synchronized (p7Var) {
                        int i4 = cs2Var3.f3837 - 1;
                        cs2Var3.f3837 = i4;
                        boolean z3 = cs2Var3.f3839 == j2;
                        if (cs2Var3.f3838 == 0 && i4 == 0) {
                            ((HashMap) p7Var.f11547).remove(m8076);
                        }
                        if (((HashSet) p7Var.f11549).contains(m8076)) {
                            break;
                        }
                        if (z3) {
                            if (z) {
                                ((HashSet) p7Var.f11549).add(m8076);
                                c = 1;
                            } else {
                                c = 3;
                            }
                        } else if (nanoTime - System.nanoTime() <= j) {
                            break;
                        } else {
                            i3 = 1;
                        }
                    }
                }
            }
            c = 2;
            if (c != 2) {
                Handler m6616 = this.f5728.m6616();
                ym0 ym0Var = new ym0(this, i2);
                m6616.postDelayed(ym0Var, 500L);
                return;
            }
            if (c != 1) {
                synchronized (this.f5728.f8542) {
                    this.f5728.f8546.remove(this.f5724, this);
                    z2 = this.f5721.get();
                }
                if (z2) {
                    this.f5728.m6598(this.f5725, this.f5726);
                } else {
                    TorrentHandle torrentHandle = this.f5727;
                    if (torrentHandle != null && torrentHandle.isValid() && this.f5725.m10194() && this.f5725.f16933.isPausedOrPausing()) {
                        this.f5725.m10183(true);
                    }
                }
                downloadService = this.f5728.f8556;
                if (downloadService == null) {
                    return;
                }
                downloadService.m10643();
            }
            this.f5722 = true;
            this.f5729 = this.f5728.f8542.m8109(this.f5724);
        }
        if (!this.f5723) {
            if (this.f5729 == null) {
                TorrentInfo torrentInfo = this.f5727.torrentFile();
                yq2 yq2Var = this.f5725;
                yq2Var.m10198(true, torrentInfo == null ? null : kr2.O(yq2Var.f16933.getTorrent(), torrentInfo));
            }
            yq2 yq2Var2 = (yq2) this.f5728.f8549.m6134(this.f5724);
            if ((yq2Var2 == this.f5725 || (yq2Var2 != null && TextUtils.equals(yq2Var2.f16933.getUUID(), this.f5725.f16933.getUUID()))) && this.f5728.f8549.m6132(yq2Var2, this.f5724)) {
                this.f5728.f8541.remove(yq2Var2.f16933.getHash());
            }
            this.f5728.f8549.m6135(this.f5725.f16933.getUUID());
            TorrentHandle torrentHandle2 = this.f5727;
            if (torrentHandle2 != null && torrentHandle2.isValid()) {
                this.f5728.remove(this.f5727);
            }
            this.f5723 = true;
            this.f5731 = SystemClock.elapsedRealtime();
        }
        TorrentHandle torrentHandle3 = this.f5727;
        if (torrentHandle3 != null && torrentHandle3.isValid()) {
            if (!this.f5730 && SystemClock.elapsedRealtime() - this.f5731 >= HttpRequestor.DEFAULT_READ_TIMEOUT_MILLIS) {
                this.f5730 = true;
                this.f5725.f16933.getUUID();
            }
            this.f5728.m6616().postDelayed(new ym0(this, i2), 500L);
            return;
        }
        this.f5725.f16933.getUUID();
        SystemClock.elapsedRealtime();
        kr2.m6581(this.f5725);
        this.f5725.m10195();
        Boolean m8109 = this.f5728.f8542.m8109(this.f5724);
        if (m8109 != null) {
            this.f5729 = Boolean.valueOf(m8109.booleanValue() || Boolean.TRUE.equals(this.f5729));
        }
        Boolean bool2 = this.f5729;
        if (bool2 == null) {
            kr2.m6583(this.f5728, this.f5725);
            bool2 = this.f5728.f8542.m8109(this.f5724);
            this.f5729 = bool2;
        }
        if (bool2 != null) {
            m5440(bool2.booleanValue());
        } else {
            DownloadService downloadService2 = this.f5728.f8556;
            if (downloadService2 != null) {
                yq2 yq2Var3 = this.f5725;
                downloadService2.m10627(yq2Var3, yq2Var3.f16928, this.f5726);
            }
        }
        while (true) {
            synchronized (this.f5728.f8542) {
                Boolean m81092 = this.f5728.f8542.m8109(this.f5724);
                if (m81092 == null) {
                    break;
                }
            }
            downloadService = this.f5728.f8556;
            if (downloadService == null) {
                return;
            }
            downloadService.m10643();
        }
        this.f5728.f8546.remove(this.f5724, this);
        p7 p7Var3 = this.f5728.f8542;
        String str3 = this.f5724;
        synchronized (p7Var3) {
            try {
                String m80762 = p7.m8076(str3);
                ((HashSet) p7Var3.f11549).remove(m80762);
                ((HashSet) p7Var3.f11548).remove(m80762);
            } finally {
            }
        }
        downloadService = this.f5728.f8556;
        if (downloadService == null) {
        }
        downloadService.m10643();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5440(boolean z) {
        DownloadInfo downloadInfo = this.f5725.f16933;
        mz m9257 = t80.m9252().m9257();
        DownloadInfo m7722 = ((om2) m9257.f9939).m7722(this.f5724, this.f5725.f16933.getUUID());
        if (m7722 == null || (!m7722.getDir().equals(downloadInfo.getDir()) && !m7722.getName().equals(downloadInfo.getName()))) {
            d43.m4405(this.f5728.f8555, downloadInfo, z);
        }
        t80.m9252().m9258(this.f5725.f16933.getUUID());
        this.f5725.f16933.setState(107);
        DownloadService downloadService = this.f5728.f8556;
        if (downloadService != null) {
            yq2 yq2Var = this.f5725;
            downloadService.m10625(yq2Var, yq2Var.f16928);
        }
    }
}
