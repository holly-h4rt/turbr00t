package i;

import android.content.Context;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Base64;
import com.arthenica.ffmpegkit.FFmpegKitConfig;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.Resume;
import idm.internet.download.manager.DownloadService;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import me.zhanghai.android.materialprogressbar.R;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qc0 implements lu {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final WeakReference f12176;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final rd0 f12177;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final yy f12179;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final TreeMap f12180;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public volatile long f12181;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public boolean f12182;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final AtomicBoolean f12183;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public boolean f12184;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public q80 f12185;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public boolean f12186;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final TreeMap f12187;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public volatile long f12188;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final t80 f12189;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public volatile int f12190;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final String f12191;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final LinkedList f12192;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final DownloadInfo f12194;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public pu f12195;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public volatile boolean f12196;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final mz f12197;

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public long f12198;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public int f12199;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public boolean f12200;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public boolean f12201;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public long f12202;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final HashMap f12203;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final Object f12204;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public final Object f12205;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public boolean f12206;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public final HashMap f12207;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final AtomicBoolean f12208;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final Object f12209;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final AtomicBoolean f12210;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public volatile boolean f12211;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final AtomicBoolean f12212;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final AtomicBoolean f12213;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final AtomicBoolean f12214;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final AtomicBoolean f12215;

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public boolean f12216;

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public final kb f12217;

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public final AtomicBoolean f12218;

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public final zh1 f12219;

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public final HashMap f12220;

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public final AtomicBoolean f12221;

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public final HashMap f12222;

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public final boolean[] f12223;

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public final q80[] f12224;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public boolean f12225;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public boolean f12226;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final AtomicReference f12178 = new AtomicReference();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final AtomicReference f12173 = new AtomicReference();

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final AtomicReference f12174 = new AtomicReference();

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final AtomicReference f12175 = new AtomicReference();
    public final yy O = new yy(28);

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final HashMap f12193 = new HashMap();

    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, i.kb] */
    public qc0(DownloadService downloadService, rd0 rd0Var, yy yyVar, mz mzVar, String str, t80 t80Var) {
        this.f12186 = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f12183 = atomicBoolean;
        this.f12184 = false;
        TreeMap treeMap = new TreeMap();
        this.f12187 = treeMap;
        this.f12188 = 0L;
        this.f12181 = 0L;
        this.f12182 = false;
        this.f12180 = new TreeMap();
        this.f12215 = new AtomicBoolean(false);
        this.f12214 = new AtomicBoolean(false);
        this.f12209 = new Object();
        this.f12210 = new AtomicBoolean(false);
        this.f12208 = new AtomicBoolean(false);
        this.f12213 = new AtomicBoolean(false);
        this.f12212 = new AtomicBoolean(false);
        this.f12204 = new Object();
        this.f12203 = new HashMap();
        this.f12207 = new HashMap();
        this.f12205 = new Object();
        this.f12200 = false;
        this.f12201 = false;
        this.f12198 = 0L;
        this.f12199 = 0;
        this.f12225 = false;
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        this.f12221 = atomicBoolean2;
        this.f12222 = new HashMap();
        this.f12220 = new HashMap();
        this.f12223 = new boolean[3];
        this.f12224 = new q80[3];
        this.f12217 = new Object();
        this.f12218 = new AtomicBoolean(false);
        this.f12219 = new zh1(this, 6);
        this.f12177 = rd0Var;
        this.f12176 = new WeakReference(downloadService);
        this.f12179 = yyVar;
        this.f12197 = mzVar;
        this.f12191 = str;
        this.f12189 = t80Var;
        this.f12192 = new LinkedList();
        DownloadInfo downloadInfo = (DownloadInfo) rd0Var.f12875;
        this.f12194 = downloadInfo;
        this.f12181 = 0L;
        this.f12188 = 0L;
        downloadInfo.setDownloadInCurrentSession(0L);
        treeMap.clear();
        if (downloadInfo.getPercents() != null && downloadInfo.getPercents().size() > 0) {
            treeMap.putAll(downloadInfo.getPercents());
        }
        this.f12185 = null;
        this.f12186 = false;
        atomicBoolean.set(false);
        this.f12184 = false;
        this.f12225 = false;
        atomicBoolean2.set(false);
    }

    public static fd1 O(ArrayList arrayList) {
        for (int i2 = 0; i2 < 3 && i2 < arrayList.size(); i2++) {
            fd1 fd1Var = b23.m3646(((lx0) arrayList.get(i2)).O("r")).f7855;
            if (fd1Var != null) {
                return fd1Var;
            }
        }
        return null;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static void m8398(FileOutputStream fileOutputStream) {
        fileOutputStream.flush();
        fileOutputStream.getFD().sync();
        fileOutputStream.close();
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static boolean m8399(long j, lx0 lx0Var, long j2) {
        if (j <= 0 || !lx0Var.m7014()) {
            return false;
        }
        long m7021 = lx0Var.m7021(false);
        return m7021 > 0 && m7021 >= j2 / 2;
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static boolean m8400(lx0 lx0Var, long j) {
        String parent = lx0Var.f9191.getParent();
        if (parent == null || j <= 0) {
            return true;
        }
        uh2 uh2Var = new uh2(parent, parent, false);
        return uh2Var.f14707 <= 0 || uh2Var.f14701 >= j;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static int m8401(int i2) {
        if (i2 <= 8) {
            return m31.DEFAULT_DRAG_ANIMATION_DURATION;
        }
        if (i2 <= 12) {
            return 180;
        }
        if (i2 <= 16) {
            return 160;
        }
        if (i2 <= 20) {
            return 140;
        }
        if (i2 <= 24) {
            return R.styleable.AppCompatTheme_windowFixedHeightMajor;
        }
        return 100;
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static boolean m8402(int i2) {
        return i2 == 149 || i2 == 150 || i2 == 144 || i2 == 152 || i2 == 151 || i2 == 153 || i2 == 160 || i2 == 158 || i2 == 170;
    }

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public static void m8403(lx0 lx0Var, ArrayList arrayList) {
        BufferedOutputStream bufferedOutputStream = null;
        try {
            byte[] bytes = "file '".getBytes();
            byte[] bytes2 = "'\n".getBytes();
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(lx0Var.m7025(null));
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    lx0 lx0Var2 = (lx0) it.next();
                    bufferedOutputStream2.write(bytes);
                    bufferedOutputStream2.write(lx0Var2.O("r").replace("'", "'\\''").getBytes());
                    bufferedOutputStream2.write(bytes2);
                }
                bufferedOutputStream2.flush();
                d43.m4387(bufferedOutputStream2);
            } catch (Throwable th) {
                th = th;
                bufferedOutputStream = bufferedOutputStream2;
                d43.m4387(bufferedOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // i.lu
    public final boolean isDataUsageExceededLimitInCurrentSession() {
        return ((ym) this.f12179.f17018).isDataUsageExceededLimitInCurrentSession();
    }

    @Override // i.lu
    public final boolean isLowBattery(Context context) {
        return ((ym) this.f12179.f17018).isLowBattery(context);
    }

    @Override // i.lu
    public final synchronized void onConnectCanceled() {
        if (!this.f12196 && this.f12208.compareAndSet(false, true)) {
            d43.m4405(m8430(), this.f12194, this.f12182);
            this.f12197.m7375(this.f12191);
            this.f12190 = 107;
            this.f12194.setState(this.f12190);
            m8446(false);
            yy yyVar = this.f12179;
            ((na0) yyVar.f17017).f10153 = 107;
            yyVar.m10256();
        }
    }

    @Override // i.lu
    public final void onConnectFailed(q80 q80Var, int i2, long j) {
        if (this.f12196) {
            return;
        }
        this.f12181 = 0L;
        this.f12188 = 0L;
        this.f12194.setDownloadInCurrentSession(0L);
        if (this.f12195.isCanceled()) {
            onConnectCanceled();
            return;
        }
        if (this.f12195.m8252()) {
            m8437();
            return;
        }
        this.f12190 = i2;
        this.f12194.setState(this.f12190);
        m8446(true);
        yy yyVar = this.f12179;
        int i3 = this.f12190;
        na0 na0Var = (na0) yyVar.f17017;
        na0Var.f10147 = q80Var;
        na0Var.f10153 = i3;
        ((na0) yyVar.f17017).f10146 = j;
        yyVar.m10256();
    }

    @Override // i.lu
    public final void onConnectPaused() {
        if (this.f12196) {
            return;
        }
        m8437();
    }

    @Override // i.lu
    public final void onConnectTorrent(String str) {
        this.f12190 = 139;
        this.f12194.setState(this.f12190);
        yy yyVar = this.f12179;
        na0 na0Var = (na0) yyVar.f17017;
        na0Var.f10152 = str;
        na0Var.f10153 = 139;
        yyVar.m10256();
    }

    @Override // i.lu
    public final void onConnected(String str, String str2, String str3, long j, long j2, boolean z, String str4, int i2, String str5, String str6, ArrayList arrayList, boolean z2, String str7, int i3, String str8, int i4, int i5, String str9, boolean z3, double d, boolean z4, boolean z5, boolean z6, int i6, String str10, String str11, boolean z7, String str12, String str13) {
        boolean z8;
        ExecutorService newCachedThreadPool;
        ThreadInfo threadInfo;
        if (this.f12196) {
            return;
        }
        this.f12198 = System.currentTimeMillis();
        this.f12199 = this.f12194.getTotalPartsFinishedUpToDate();
        this.f12194.setLinkType(i4).setSpecialType(i5).setConversionNeeded(z3).setRuntime(d).setIdentifier(str10).setAdditionalHeaders(str11).setM3u8DecryptionKeyRequired(z7).setInitialUrl(str12).setAdditionalFields(str13);
        this.f12194.setUserAgent(str3);
        this.f12194.setContentEncoding(str6);
        ((DownloadInfo) this.f12177.f12875).setUri(str).setCookies(str8);
        ((DownloadInfo) this.f12177.f12875).setAudioUri(str2);
        if (!TextUtils.isEmpty(str7)) {
            ((DownloadInfo) this.f12177.f12875).setReferer(str7);
        }
        if (i3 == 13) {
            ((DownloadInfo) this.f12177.f12875).setUseReferer(i3);
        }
        if (this.f12195.isCanceled()) {
            onConnectCanceled();
            return;
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ThreadInfo) it.next()).m2644(this.f12194.getUUID());
            }
        }
        synchronized (this) {
            if (this.f12196) {
                return;
            }
            this.f12190 = 103;
            this.f12194.setState(this.f12190);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            AtomicInteger atomicInteger = new AtomicInteger();
            boolean m8424 = m8424(j2, z, arrayList, atomicBoolean, atomicBoolean2, atomicInteger, z4);
            if (atomicBoolean.get()) {
                boolean isAudioVideo = this.f12194.isAudioVideo();
                if (m8424) {
                    if (isAudioVideo) {
                        m8456(145);
                        return;
                    } else {
                        m8407(new nc0(this, 145, false, false));
                        return;
                    }
                }
                if (isAudioVideo && this.f12190 == 103) {
                    m8456(0);
                    return;
                }
                return;
            }
            if (m8424) {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.f12194.getDir());
                    sb.append(this.f12194.isOldPartsType() ? "" : "/.tmp");
                    new lx0(sb.toString()).m7027();
                } catch (RuntimeException unused) {
                }
            }
            synchronized (this.f12209) {
                z8 = this.f12196 || this.f12215.get() || this.f12214.get();
                if (!z8) {
                    DownloadInfo downloadInfo = this.f12194;
                    this.f12190 = 104;
                    downloadInfo.setState(104);
                }
            }
            if (z8) {
                m8410();
                return;
            }
            if (!atomicBoolean2.get()) {
                this.f12194.setSplitFileType(z6).setTotalPartsCount(i6).setTotalPartsFinished(0).setM3u8PartsStatus(0);
            }
            yy yyVar = this.f12179;
            long length = this.f12194.getLength();
            String dir = ((DownloadInfo) this.f12177.f12875).getDir();
            String name = ((DownloadInfo) this.f12177.f12875).getName();
            int type = ((DownloadInfo) this.f12177.f12875).getType();
            int threadnum = this.f12194.getThreadnum();
            ((DownloadInfo) this.f12177.f12875).getUseReferer();
            int threadCount = this.f12194.getThreadCount();
            String cookies = ((DownloadInfo) this.f12177.f12875).getCookies();
            DownloadInfo downloadInfo2 = this.f12194;
            ((na0) yyVar.f17017).getClass();
            na0 na0Var = (na0) yyVar.f17017;
            na0Var.f10151 = str;
            na0Var.f10137 = str7;
            na0Var.f10146 = length;
            na0 na0Var2 = (na0) yyVar.f17017;
            na0Var2.f10140 = dir;
            na0Var2.f10141 = name;
            na0Var2.f10150 = z;
            ((na0) yyVar.f17017).f10153 = 103;
            ((na0) yyVar.f17017).f10138 = type;
            na0 na0Var3 = (na0) yyVar.f17017;
            na0Var3.f10139 = str5;
            na0Var3.f10143 = str6;
            na0Var3.f10135 = threadnum;
            ((na0) yyVar.f17017).f10136 = threadCount;
            na0 na0Var4 = (na0) yyVar.f17017;
            na0Var4.f10157 = cookies;
            na0Var4.f10155 = downloadInfo2;
            na0 na0Var5 = (na0) yyVar.f17017;
            na0Var5.f10158 = downloadInfo2.getTotalPartsCount();
            na0Var5.f10156 = downloadInfo2.getTotalPartsFinished();
            yyVar.m10256();
            int m3u8Threadnum = (!m8424 || atomicInteger.get() <= this.f12194.getM3u8Threadnum()) ? atomicInteger.get() : this.f12194.getM3u8Threadnum();
            ExecutorService executorService = null;
            if (this.f12178.get() == null) {
                try {
                    if (this.f12194.getThreadCountUser() > 0 && (this.f12194.getThreadCountUser() < m3u8Threadnum || (m8424 && this.f12192.size() > 0 && (threadInfo = ((pa0) this.f12192.get(0)).f11611) != null && !m8426(new AtomicInteger(-1), d43.m4429(threadInfo.m2650(), threadInfo.m2646()), z4)))) {
                        m3u8Threadnum = this.f12194.getThreadCountUser();
                    }
                } catch (Throwable unused2) {
                }
                int i7 = (!this.f12194.isAudioVideo() || m3u8Threadnum >= 2) ? m3u8Threadnum : 2;
                int i8 = d43.f4072;
                if (i7 > i8) {
                    i7 = i8;
                }
                if (i7 > this.f12192.size()) {
                    i7 = this.f12192.size();
                }
                AtomicReference atomicReference = this.f12178;
                if (!this.f12196 && ((ExecutorService) atomicReference.get()) == null) {
                    try {
                        newCachedThreadPool = new ThreadPoolExecutor(i7, i7, 2L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    } catch (Throwable unused3) {
                        newCachedThreadPool = Executors.newCachedThreadPool();
                    }
                    while (true) {
                        if (!atomicReference.compareAndSet(null, newCachedThreadPool)) {
                            if (atomicReference.get() != null) {
                                newCachedThreadPool.shutdownNow();
                                break;
                            }
                        } else if (this.f12196) {
                            newCachedThreadPool.shutdownNow();
                        }
                    }
                }
            }
            if (!atomicBoolean2.get() && arrayList != null && arrayList.size() > 0) {
                mz mzVar = this.f12197;
                String uuid = this.f12194.getUUID();
                synchronized (mzVar) {
                    ((om2) mzVar.f9939).m7725(uuid, arrayList);
                }
            }
            for (pa0 pa0Var : this.f12192) {
                if (this.f12214.get() || this.f12215.get() || !m8459(pa0Var)) {
                    break;
                }
            }
            this.f12211 = true;
            if (this.f12214.get() || this.f12215.get()) {
                m8408((ExecutorService) this.f12178.get(), new mc0(this, 1));
            }
            AtomicReference atomicReference2 = this.f12174;
            if (!this.f12196) {
                ExecutorService executorService2 = (ExecutorService) atomicReference2.get();
                if (executorService2 == null) {
                    ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                    while (true) {
                        if (!atomicReference2.compareAndSet(null, newSingleThreadExecutor)) {
                            if (atomicReference2.get() != null) {
                                newSingleThreadExecutor.shutdownNow();
                                executorService = (ExecutorService) atomicReference2.get();
                                break;
                            }
                        } else {
                            if (this.f12196) {
                                newSingleThreadExecutor.shutdownNow();
                            }
                            executorService = newSingleThreadExecutor;
                        }
                    }
                } else {
                    executorService = executorService2;
                }
            }
            m8408(executorService, this.f12219);
        }
    }

    @Override // i.lu
    public final synchronized void onConnecting() {
        if (!this.f12196) {
            this.f12190 = 102;
            this.f12194.setState(this.f12190);
            yy yyVar = this.f12179;
            ((na0) yyVar.f17017).f10153 = 102;
            yyVar.m10256();
        }
    }

    @Override // i.lu
    public final synchronized void onCreateFile(long j, long j2) {
        if (!this.f12196) {
            this.f12190 = 131;
            this.f12194.setState(this.f12190);
            yy yyVar = this.f12179;
            ((na0) yyVar.f17017).f10153 = 131;
            na0 na0Var = (na0) yyVar.f17017;
            na0Var.f10142 = j2;
            na0Var.f10146 = j;
            yyVar.m10256();
        }
    }

    @Override // i.lu
    public final void onM3u8Connected(List list, long j, int i2, String str, int i3, int i4) {
    }

    @Override // i.lu
    public final void onPotentialM3u8AesKey(int i2, String str, String str2, String str3, String str4) {
    }

    @Override // i.lu
    public final void onResourcesNotFetched(int i2, Set set, boolean z) {
    }

    @Override // i.lu
    public final void onResponse(String str, int i2, int i3, int i4, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, String str8, String str9, List list, String str10, boolean z2, String str11, int i5, int i6, int i7, String str12, boolean z3, String str13, String str14) {
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m8404() {
        long j;
        HashMap hashMap = new HashMap();
        synchronized (this.f12204) {
            j = this.f12202;
            synchronized (this.f12180) {
                try {
                    hashMap.putAll(this.f12180);
                    this.f12180.clear();
                } finally {
                }
            }
        }
        if (hashMap.isEmpty()) {
            return;
        }
        Set keySet = hashMap.keySet();
        Set keySet2 = hashMap.keySet();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        try {
            for (pa0 pa0Var : this.f12192) {
                if (keySet2.contains(Integer.valueOf(pa0Var.mo5405())) && !pa0Var.m8160(hashSet2)) {
                    hashSet.add(Integer.valueOf(pa0Var.mo5405()));
                }
            }
        } catch (Throwable unused) {
            hashSet.addAll(keySet2);
        }
        keySet.removeAll(hashSet);
        synchronized (this.f12204) {
            if (!this.f12206) {
                Iterator it = this.f12203.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Long) entry.getValue()).longValue() > j) {
                        hashMap.remove(entry.getKey());
                    } else {
                        it.remove();
                    }
                }
                if (!hashMap.isEmpty()) {
                    try {
                        if (!this.f12197.m7430(this.f12194.getUUID(), hashMap)) {
                            synchronized (this.f12180) {
                                try {
                                    for (Map.Entry entry2 : hashMap.entrySet()) {
                                        if (!this.f12180.containsKey(entry2.getKey())) {
                                            this.f12180.put((Integer) entry2.getKey(), (Long) entry2.getValue());
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                    } catch (Throwable th) {
                        synchronized (this.f12180) {
                            try {
                                for (Map.Entry entry3 : hashMap.entrySet()) {
                                    if (!this.f12180.containsKey(entry3.getKey())) {
                                        this.f12180.put((Integer) entry3.getKey(), (Long) entry3.getValue());
                                    }
                                }
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m8405() {
        DownloadInfo downloadInfo = this.f12194;
        if (downloadInfo.getCompletedOn() > 0) {
            mz mzVar = this.f12197;
            String uuid = downloadInfo.getUUID();
            String dir = downloadInfo.getDir();
            String name = downloadInfo.getName();
            synchronized (mzVar) {
                ((om2) mzVar.f9939).m7721(uuid, dir, name, 0L, null);
            }
            downloadInfo.setCompletedOn(0L);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x014d, code lost:
    
        if (r1.m7014() != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x019b, code lost:
    
        if (r1.m7014() != false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01b6, code lost:
    
        if (r1.m7014() != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01be, code lost:
    
        if (m8453(r25) == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0202, code lost:
    
        if (r1.m7014() != false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0224, code lost:
    
        if (r1.m7014() != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x022b, code lost:
    
        if (m8422(r26) == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0267, code lost:
    
        if (r0.m7014() != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c4, code lost:
    
        if (i.d43.m4616(r10, r15).m7014() != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f9, code lost:
    
        if (r4.m7014() != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x026c, code lost:
    
        r0 = 151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0129, code lost:
    
        if (r1.m7014() != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x016f, code lost:
    
        if (r0 != false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0208, code lost:
    
        r0 = 150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0204, code lost:
    
        r0 = 154;
     */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0173  */
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m8406(LinkedList linkedList, lx0 lx0Var, lx0 lx0Var2, lx0 lx0Var3, int i2, boolean z) {
        int i3;
        int i4;
        boolean m7014;
        File file = lx0Var.f9191;
        if (linkedList.size() == 0) {
            return i2;
        }
        ThreadInfo threadInfo = (ThreadInfo) linkedList.get(0);
        int i5 = 1;
        ThreadInfo threadInfo2 = (ThreadInfo) linkedList.get(linkedList.size() - 1);
        DownloadInfo downloadInfo = this.f12194;
        if (lx0Var2 != null) {
            if (lx0Var3 != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= linkedList.size()) {
                        i6 = -1;
                        break;
                    }
                    if (((ThreadInfo) linkedList.get(i6)).f1796 == 1) {
                        break;
                    }
                    i6++;
                }
                if (downloadInfo.isfFmpegConcatRequired() || (downloadInfo.isfFmpegConcatRequiredForVideo() && downloadInfo.isfFmpegConcatRequiredForAudio())) {
                    i4 = i2;
                    if (!m8453(lx0Var2) || !m8422(lx0Var3)) {
                        lx0 m4496 = d43.m4496(downloadInfo, threadInfo);
                        if (d43.m4496(downloadInfo, threadInfo2).m7014()) {
                        }
                        if (!lx0Var.m7006() || m8434(lx0Var2, lx0Var3) == null) {
                            lx0 m4616 = d43.m4616(downloadInfo, threadInfo);
                            m7014 = d43.m4616(downloadInfo, threadInfo2).m7014();
                            boolean m70142 = m4616.m7014();
                            if (m7014) {
                                if (m70142 || !lx0Var2.m7014() || !lx0Var3.m7014()) {
                                    return i4;
                                }
                            }
                        }
                        i3 = 156;
                    }
                    i3 = 155;
                } else {
                    if (z) {
                        i4 = i2;
                        if (i4 != 149) {
                            ThreadInfo threadInfo3 = null;
                            int i7 = 2;
                            ThreadInfo threadInfo4 = null;
                            while (i7 >= i5) {
                                boolean isfFmpegConcatRequiredForVideo = i7 == 2 ? downloadInfo.isfFmpegConcatRequiredForVideo() : downloadInfo.isfFmpegConcatRequiredForAudio();
                                Iterator it = linkedList.iterator();
                                while (it.hasNext()) {
                                    ThreadInfo threadInfo5 = (ThreadInfo) it.next();
                                    int i8 = i5;
                                    if (threadInfo5.f1796 == i7) {
                                        if (isfFmpegConcatRequiredForVideo && !downloadInfo.isM3u8EncryptedStream()) {
                                            String m2656 = threadInfo5.m2656();
                                            CharSequence[] charSequenceArr = new CharSequence[2];
                                            charSequenceArr[0] = "gzip";
                                            charSequenceArr[i8] = "deflate";
                                            if (!d43.m4339(m2656, charSequenceArr)) {
                                            }
                                        }
                                        if (threadInfo3 == null) {
                                            threadInfo3 = threadInfo5;
                                        }
                                        threadInfo4 = threadInfo5;
                                    }
                                    i5 = i8;
                                }
                                i7--;
                            }
                            if (threadInfo3 != null) {
                                if (d43.m4616(downloadInfo, threadInfo3).m7014()) {
                                }
                            }
                        }
                        if (!lx0Var.m7006()) {
                        }
                        lx0 m46162 = d43.m4616(downloadInfo, threadInfo);
                        m7014 = d43.m4616(downloadInfo, threadInfo2).m7014();
                        boolean m701422 = m46162.m7014();
                        if (m7014) {
                        }
                    } else {
                        i4 = i2;
                    }
                    if (downloadInfo.isfFmpegConcatRequiredForVideo()) {
                        if (!lx0Var3.m7014() && !m8453(lx0Var2)) {
                            if (i6 > 0) {
                                lx0 m44962 = d43.m4496(downloadInfo, threadInfo);
                                if (d43.m4496(downloadInfo, (ThreadInfo) linkedList.get(i6 - 1)).m7014()) {
                                }
                            }
                            if (!lx0Var.m7006()) {
                            }
                            lx0 m461622 = d43.m4616(downloadInfo, threadInfo);
                            m7014 = d43.m4616(downloadInfo, threadInfo2).m7014();
                            boolean m7014222 = m461622.m7014();
                            if (m7014) {
                            }
                        }
                        i3 = 155;
                    } else {
                        if (downloadInfo.isfFmpegConcatRequiredForAudio()) {
                            if (!lx0Var2.m7014() && !m8422(lx0Var3)) {
                                if (i6 >= 0) {
                                    lx0 m44963 = d43.m4496(downloadInfo, (ThreadInfo) linkedList.get(i6));
                                    if (d43.m4496(downloadInfo, threadInfo2).m7014()) {
                                    }
                                }
                            }
                            i3 = 155;
                        }
                        if (!lx0Var.m7006()) {
                        }
                        lx0 m4616222 = d43.m4616(downloadInfo, threadInfo);
                        m7014 = d43.m4616(downloadInfo, threadInfo2).m7014();
                        boolean m70142222 = m4616222.m7014();
                        if (m7014) {
                        }
                    }
                }
            } else {
                lx0 m46163 = d43.m4616(downloadInfo, threadInfo);
                if (!d43.m4616(downloadInfo, threadInfo2).m7014()) {
                    if (downloadInfo.isfFmpegConcatRequiredForVideo()) {
                        lx0 m44964 = d43.m4496(downloadInfo, threadInfo);
                        if (d43.m4496(downloadInfo, threadInfo2).m7014()) {
                        }
                        i3 = 155;
                    }
                    if (!lx0Var2.m7014() || d43.m4273(lx0Var2.f9191.getAbsolutePath(), file.getAbsolutePath())) {
                        if (lx0Var.m7006() || m8434(lx0Var2, lx0Var3) == null) {
                            return i2;
                        }
                        i3 = 156;
                    }
                    i3 = 155;
                }
            }
        } else if (lx0Var3 != null) {
            lx0 m46164 = d43.m4616(downloadInfo, threadInfo);
            if (!d43.m4616(downloadInfo, threadInfo2).m7014()) {
                if (downloadInfo.isfFmpegConcatRequiredForAudio()) {
                    lx0 m44965 = d43.m4496(downloadInfo, threadInfo);
                    if (d43.m4496(downloadInfo, threadInfo2).m7014()) {
                    }
                    i3 = 155;
                }
                if (!lx0Var3.m7014() || d43.m4273(lx0Var3.f9191.getAbsolutePath(), file.getAbsolutePath())) {
                    if (lx0Var.m7006() || m8434(lx0Var2, lx0Var3) == null) {
                        return i2;
                    }
                    i3 = 156;
                }
                i3 = 155;
            }
        } else {
            lx0 m46165 = d43.m4616(downloadInfo, threadInfo);
            if (!d43.m4616(downloadInfo, threadInfo2).m7014()) {
                if (lx0Var.m7006()) {
                    return i2;
                }
                i3 = 156;
            }
        }
        return i3;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m8407(Runnable runnable) {
        AtomicReference atomicReference = this.f12173;
        ExecutorService executorService = null;
        if (!this.f12196) {
            ExecutorService executorService2 = (ExecutorService) atomicReference.get();
            if (executorService2 == null) {
                ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
                while (true) {
                    if (atomicReference.compareAndSet(null, newCachedThreadPool)) {
                        if (this.f12196) {
                            newCachedThreadPool.shutdownNow();
                        }
                        executorService = newCachedThreadPool;
                    } else if (atomicReference.get() != null) {
                        newCachedThreadPool.shutdownNow();
                        executorService = (ExecutorService) atomicReference.get();
                        break;
                    }
                }
            } else {
                executorService = executorService2;
            }
        }
        m8408(executorService, runnable);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m8408(ExecutorService executorService, Runnable runnable) {
        if (this.f12196 || executorService == null) {
            return;
        }
        try {
            executorService.execute(runnable);
        } catch (RejectedExecutionException e) {
            if (!this.f12196) {
                throw e;
            }
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m8409(int i2) {
        HashMap hashMap = this.f12203;
        Integer valueOf = Integer.valueOf(i2);
        long j = this.f12202 + 1;
        this.f12202 = j;
        hashMap.put(valueOf, Long.valueOf(j));
        synchronized (this.f12180) {
            this.f12180.remove(Integer.valueOf(i2));
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final boolean m8410() {
        if (this.f12196 || !(this.f12214.get() || this.f12215.get())) {
            return false;
        }
        if (this.f12214.get()) {
            m8444();
        } else {
            m8437();
        }
        return true;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final lx0 m8411() {
        Iterator it;
        lx0 lx0Var;
        StringBuilder sb = new StringBuilder();
        DownloadInfo downloadInfo = this.f12194;
        sb.append(downloadInfo.getDir());
        sb.append("/.tmp");
        lx0 lx0Var2 = new lx0(sb.toString(), downloadInfo.getUUID() + "_ofile" + d43.m4429(downloadInfo.getFileExtension(), ".mp4"));
        if (lx0Var2.m7014() && lx0Var2.m7021(false) > 0) {
            return lx0Var2;
        }
        String str = downloadInfo.getUUID() + "_ofile.";
        try {
            it = new lx0(d43.m4669(m8430())).m7032(null).iterator();
            lx0Var = null;
        } catch (Exception unused) {
        }
        while (it.hasNext()) {
            lx0 lx0Var3 = (lx0) it.next();
            if (lx0Var3.f9191.getName().startsWith(str) && lx0Var3.m7034() > 0) {
                if (lx0Var != null) {
                    return null;
                }
                lx0Var = lx0Var3;
            }
        }
        return lx0Var;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m8412(lx0 lx0Var, lx0 lx0Var2, lx0 lx0Var3) {
        File file = lx0Var3.f9191;
        if (lx0Var.m7023()) {
            m8413(lx0Var, lx0Var3, new AtomicLong(0L), new AtomicLong(0L));
            return;
        }
        String uuid = this.f12194.getUUID();
        HashMap hashMap = d43.O;
        lx0 lx0Var4 = new lx0(f30.m5288(".", uuid, ".move"), lx0Var2);
        try {
            m8413(lx0Var, lx0Var4, new AtomicLong(0L), new AtomicLong(0L));
            if (lx0Var4.m7037(file.getName())) {
                return;
            }
            throw new IOException("Could not name the moved file " + file.getAbsolutePath());
        } catch (Throwable th) {
            d43.m4408(lx0Var4);
            throw th;
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m8413(lx0 lx0Var, lx0 lx0Var2, AtomicLong atomicLong, AtomicLong atomicLong2) {
        FileOutputStream fileOutputStream;
        DownloadInfo downloadInfo = this.f12194;
        if (lx0.m6995(lx0Var.f9191).equals(lx0.m6995(lx0Var2.f9191))) {
            return;
        }
        if (lx0Var.m7023()) {
            lx0Var2.m7027();
            ArrayList m7029 = lx0Var.m7029();
            if (m7029 != null) {
                Iterator it = m7029.iterator();
                while (it.hasNext()) {
                    lx0 lx0Var3 = (lx0) it.next();
                    m8413(lx0Var3, new lx0(lx0Var2.f9191, lx0Var3.f9191.getName()), atomicLong, atomicLong2);
                }
                return;
            }
            return;
        }
        lx0Var2.m7000();
        FileInputStream fileInputStream = null;
        FileOutputStream fileOutputStream2 = null;
        try {
            FileInputStream m7012 = lx0Var.m7012();
            try {
                fileOutputStream2 = lx0Var2.m7025(null);
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = m7012.read(bArr);
                    if (read == -1) {
                        m8398(fileOutputStream2);
                        d43.m4387(m7012);
                        return;
                    }
                    fileOutputStream2.write(bArr, 0, read);
                    atomicLong2.addAndGet(read);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - atomicLong.get() >= 1000) {
                        atomicLong.set(currentTimeMillis);
                        yy yyVar = this.f12179;
                        float length = downloadInfo.getLength() > 0 ? (float) ((atomicLong2.get() * 100) / downloadInfo.getLength()) : 0.0f;
                        ((na0) yyVar.f17017).f10153 = 158;
                        na0 na0Var = (na0) yyVar.f17017;
                        if (length > 100.0f) {
                            length = 100.0f;
                        }
                        na0Var.f10154 = length;
                        yyVar.m10256();
                    }
                }
            } catch (Throwable th) {
                th = th;
                FileOutputStream fileOutputStream3 = fileOutputStream2;
                fileInputStream = m7012;
                fileOutputStream = fileOutputStream3;
                d43.m4387(fileInputStream);
                d43.m4387(fileOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:77|78|(2:80|(1:82)(1:278))(2:279|(2:281|(2:283|(1:285)(1:286))(1:287))(1:288))|(4:83|84|85|86)|(2:88|(1:90)(1:264))(2:265|(2:267|(1:269)(1:270))(11:271|93|94|95|(6:239|240|241|242|(3:244|(1:246)(1:249)|247)|250)(3:97|(1:99)|100)|(10:112|113|114|(8:213|214|215|216|217|218|219|220)(5:116|117|118|(1:120)|121)|(9:134|135|(2:137|(10:139|140|141|142|(1:144)(1:186)|(1:147)|(1:149)|(1:151)|(1:153)|155))|190|191|192|193|194|(10:201|140|141|142|(0)(0)|(1:147)|(0)|(0)|(0)|155)(2:198|199))(5:123|(2:132|133)|(1:126)|127|128)|131|109|46|47|48)(4:102|(2:110|111)|104|105)|108|109|46|47|48))|91|93|94|95|(0)(0)|(0)(0)|108|109|46|47|48) */
    /* JADX WARN: Can't wrap try/catch for region: R(26:5|(5:8|9|10|12|6)|29|30|31|(5:494|495|496|497|498)(1:33)|34|(4:463|464|(1:466)(1:489)|(3:468|(3:471|(1:482)(21:475|476|(1:478)(1:480)|479|37|(2:40|41)|(2:59|(1:61))|63|(8:447|448|449|450|451|(1:453)(1:457)|454|455)(3:65|(3:423|424|(9:426|427|428|429|430|431|432|433|434))|67)|68|69|(3:415|416|(6:418|72|73|(3:293|(2:295|(1:(6:300|301|302|303|(1:305)|307)(2:298|299))(7:(1:316)(1:370)|(1:369)(1:319)|(3:337|338|(5:342|343|(1:367)(1:347)|348|(7:350|(1:366)(1:354)|355|(1:365)(1:359)|360|361|(4:363|(1:323)|(4:325|(3:327|(1:329)|331)(1:(1:333)(2:334|335))|330|331)|336))))|321|(0)|(0)|336))(1:(2:372|(1:(6:377|378|379|380|(1:382)|307)(2:375|376))(4:(1:392)(1:410)|(1:409)(1:395)|(4:398|(3:400|(1:402)|404)(1:(1:406)(2:407|408))|403|404)|336))(2:411|412))|308)(1:(19:77|78|(2:80|(1:82)(1:278))(2:279|(2:281|(2:283|(1:285)(1:286))(1:287))(1:288))|83|84|85|86|(2:88|(1:90)(1:264))(2:265|(2:267|(1:269)(1:270))(11:271|93|94|95|(6:239|240|241|242|(3:244|(1:246)(1:249)|247)|250)(3:97|(1:99)|100)|(10:112|113|114|(8:213|214|215|216|217|218|219|220)(5:116|117|118|(1:120)|121)|(9:134|135|(2:137|(10:139|140|141|142|(1:144)(1:186)|(1:147)|(1:149)|(1:151)|(1:153)|155))|190|191|192|193|194|(10:201|140|141|142|(0)(0)|(1:147)|(0)|(0)|(0)|155)(2:198|199))(5:123|(2:132|133)|(1:126)|127|128)|131|109|46|47|48)(4:102|(2:110|111)|104|105)|108|109|46|47|48))|91|93|94|95|(0)(0)|(0)(0)|108|109|46|47|48)(3:290|291|292))|156|(9:158|159|160|162|163|(1:165)(1:171)|(1:167)|(1:169)|170)(4:177|(1:179)(1:182)|180|181)))|71|72|73|(0)|293|(0)(0)|308|156|(0)(0))|469)|484)(2:485|(18:487|488|(2:40|41)|(0)|63|(0)(0)|68|69|(0)|71|72|73|(0)|293|(0)(0)|308|156|(0)(0))))|36|37|(0)|(0)|63|(0)(0)|68|69|(0)|71|72|73|(0)|293|(0)(0)|308|156|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0a46, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0a47, code lost:
    
        r10 = r14;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0435, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0436, code lost:
    
        r4 = r2;
        r2 = r5;
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0630, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0631, code lost:
    
        r11 = 151;
        r4 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0a5b, code lost:
    
        r2 = r5;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0a52, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x0a57, code lost:
    
        r5 = r17;
        r4 = r22;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x0a54, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x0a55, code lost:
    
        r11 = 151(0x97, float:2.12E-43);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0449 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x050b A[Catch: all -> 0x05e0, TryCatch #0 {all -> 0x05e0, blocks: (B:142:0x04ff, B:144:0x050b, B:147:0x0547, B:149:0x0577, B:151:0x05ab, B:153:0x05d7), top: B:141:0x04ff }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0577 A[Catch: all -> 0x05e0, TryCatch #0 {all -> 0x05e0, blocks: (B:142:0x04ff, B:144:0x050b, B:147:0x0547, B:149:0x0577, B:151:0x05ab, B:153:0x05d7), top: B:141:0x04ff }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x05ab A[Catch: all -> 0x05e0, TryCatch #0 {all -> 0x05e0, blocks: (B:142:0x04ff, B:144:0x050b, B:147:0x0547, B:149:0x0577, B:151:0x05ab, B:153:0x05d7), top: B:141:0x04ff }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x05d7 A[Catch: all -> 0x05e0, TRY_LEAVE, TryCatch #0 {all -> 0x05e0, blocks: (B:142:0x04ff, B:144:0x050b, B:147:0x0547, B:149:0x0577, B:151:0x05ab, B:153:0x05d7), top: B:141:0x04ff }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x09ef A[Catch: all -> 0x0a46, TRY_ENTER, TRY_LEAVE, TryCatch #31 {all -> 0x0a46, blocks: (B:158:0x09ef, B:177:0x0a28, B:180:0x0a3b, B:181:0x0a45), top: B:156:0x09ed }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0a28 A[Catch: all -> 0x0a46, TRY_ENTER, TryCatch #31 {all -> 0x0a46, blocks: (B:158:0x09ef, B:177:0x0a28, B:180:0x0a3b, B:181:0x0a45), top: B:156:0x09ed }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0aaa  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0379 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x064f A[Catch: all -> 0x0a52, TRY_ENTER, TRY_LEAVE, TryCatch #37 {all -> 0x0a52, blocks: (B:291:0x0640, B:292:0x0644, B:295:0x064f, B:307:0x08e7, B:310:0x06e2, B:311:0x06e5, B:298:0x06e6, B:299:0x06ea, B:316:0x06ed, B:319:0x0717, B:325:0x07bf, B:327:0x07f3, B:329:0x07fa, B:331:0x0811, B:333:0x0802, B:334:0x0838, B:335:0x0850, B:372:0x0853, B:386:0x08f1, B:387:0x08f4, B:375:0x08f5, B:376:0x08f9, B:392:0x08fc, B:395:0x092a, B:398:0x0954, B:400:0x0988, B:402:0x098f, B:404:0x09a6, B:406:0x0997, B:407:0x09cc, B:408:0x09e4, B:411:0x0a4a, B:412:0x0a51), top: B:73:0x021d }] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x07bf A[Catch: all -> 0x0a52, TRY_ENTER, TryCatch #37 {all -> 0x0a52, blocks: (B:291:0x0640, B:292:0x0644, B:295:0x064f, B:307:0x08e7, B:310:0x06e2, B:311:0x06e5, B:298:0x06e6, B:299:0x06ea, B:316:0x06ed, B:319:0x0717, B:325:0x07bf, B:327:0x07f3, B:329:0x07fa, B:331:0x0811, B:333:0x0802, B:334:0x0838, B:335:0x0850, B:372:0x0853, B:386:0x08f1, B:387:0x08f4, B:375:0x08f5, B:376:0x08f9, B:392:0x08fc, B:395:0x092a, B:398:0x0954, B:400:0x0988, B:402:0x098f, B:404:0x09a6, B:406:0x0997, B:407:0x09cc, B:408:0x09e4, B:411:0x0a4a, B:412:0x0a51), top: B:73:0x021d }] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0851  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0123 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x020a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012a A[Catch: all -> 0x013d, TRY_LEAVE, TryCatch #27 {all -> 0x013d, blocks: (B:41:0x0125, B:59:0x012a), top: B:40:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x021f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x043e A[Catch: all -> 0x0630, TRY_ENTER, TRY_LEAVE, TryCatch #18 {all -> 0x0630, blocks: (B:94:0x0373, B:97:0x043e), top: B:93:0x0373 }] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v15, types: [i.oc0] */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lx0 m8414(lx0 lx0Var, lx0 lx0Var2, ArrayList arrayList, ArrayList arrayList2, lx0 lx0Var3, AtomicLong atomicLong) {
        lx0 lx0Var4;
        lx0 lx0Var5;
        int i2;
        lx0 lx0Var6;
        lx0 lx0Var7;
        lx0 lx0Var8;
        lx0 lx0Var9;
        ?? r17;
        int i3;
        lx0 lx0Var10;
        lx0 lx0Var11;
        lx0 lx0Var12;
        int i4;
        lx0 lx0Var13;
        oc0 oc0Var;
        int i5;
        lx0 lx0Var14;
        oc0 oc0Var2;
        int i6;
        oc0 oc0Var3;
        fd1 O;
        String str;
        int i7;
        lx0 lx0Var15;
        CharSequence charSequence;
        lx0 lx0Var16;
        lx0 lx0Var17;
        boolean z;
        boolean z2;
        int m8392;
        lx0 lx0Var18;
        int i8;
        lx0 lx0Var19;
        int i9;
        lx0 lx0Var20;
        lx0 lx0Var21;
        fd1 fd1Var;
        fd1 fd1Var2;
        boolean z3;
        lx0 lx0Var22;
        int i10;
        lx0 lx0Var23;
        int m83922;
        ?? r10;
        int i11;
        int i12;
        ?? r19;
        lx0 lx0Var24;
        int i13;
        ?? r5;
        int i14;
        int i15;
        lx0 lx0Var25;
        int i16;
        lx0 lx0Var26;
        lx0 lx0Var27 = lx0Var;
        lx0 lx0Var28 = lx0Var2;
        lx0 lx0Var29 = null;
        try {
            if (!d43.m4740(false)) {
                lx0Var4 = lx0Var3;
                lx0Var5 = null;
                i2 = 151;
                lx0Var6 = null;
                try {
                    throw new Exception("FFmpeg not found");
                } catch (Throwable th) {
                    th = th;
                    lx0Var7 = lx0Var4;
                    lx0Var8 = lx0Var5;
                    lx0Var29 = lx0Var8;
                    lx0Var9 = lx0Var6;
                    DownloadInfo downloadInfo = this.f12194;
                    int i17 = i2;
                    if (!(th instanceof pc0)) {
                    }
                    this.f12190 = i17;
                    downloadInfo.setState(i17);
                    lx0Var7.m7000();
                    throw th;
                }
            }
            DownloadInfo downloadInfo2 = this.f12194;
            this.f12190 = 152;
            downloadInfo2.setState(152);
            this.f12197.m7427(this.f12190, this.f12194.getUUID());
            m8466(0.0f, this.f12190);
            boolean m7006 = lx0Var3.m7006();
            long runtime = (long) (this.f12194.getRuntime() * 1000.0d);
            boolean m7605 = d43.m4566(m8430()).m7605("idm_convert_ts_files_ffmpeg_error", true);
            while (!d43.f4080.compareAndSet(false, true)) {
                try {
                    SystemClock.sleep(20L);
                } catch (Throwable th2) {
                    th = th2;
                    lx0Var7 = lx0Var3;
                    lx0Var8 = null;
                    i2 = 151;
                    lx0Var9 = null;
                    lx0Var6 = null;
                    try {
                        DownloadInfo downloadInfo3 = this.f12194;
                        int i172 = i2;
                        if (!(th instanceof pc0)) {
                        }
                        this.f12190 = i172;
                        downloadInfo3.setState(i172);
                        lx0Var7.m7000();
                        throw th;
                    } catch (Throwable th3) {
                        if (lx0Var29 != null) {
                            d43.m4408(lx0Var9);
                        }
                        if (lx0Var8 != null) {
                            d43.m4408(lx0Var6);
                        }
                        throw th3;
                    }
                }
            }
            try {
                FFmpegKitConfig.m2641();
                if (runtime > 0) {
                    try {
                        i3 = 1;
                        r17 = 0;
                        r17 = 0;
                    } catch (Throwable th4) {
                        th = th4;
                        r17 = 0;
                        lx0Var7 = lx0Var3;
                        lx0Var10 = r17;
                        lx0Var11 = lx0Var10;
                        oc0Var3 = r17;
                        i6 = 151;
                        oc0Var2 = oc0Var3;
                        lx0 lx0Var30 = lx0Var11;
                        lx0Var13 = lx0Var10;
                        lx0Var14 = lx0Var30;
                        lx0Var8 = lx0Var29;
                        lx0Var29 = null;
                        i5 = i6;
                        oc0Var = oc0Var2;
                        try {
                            FFmpegKitConfig.m2639();
                            FFmpegKitConfig.f1782 = oc0Var;
                            throw th;
                        } catch (Throwable th5) {
                            th = th5;
                            lx0Var12 = lx0Var14;
                            i4 = i5;
                            lx0Var6 = lx0Var12;
                            lx0Var9 = lx0Var13;
                            i2 = i4;
                            try {
                                d43.m4449();
                                d43.f4080.set(false);
                                throw th;
                            } catch (Throwable th6) {
                                th = th6;
                                DownloadInfo downloadInfo32 = this.f12194;
                                int i1722 = i2;
                                if (!(th instanceof pc0)) {
                                    i1722 = 155;
                                }
                                this.f12190 = i1722;
                                downloadInfo32.setState(i1722);
                                lx0Var7.m7000();
                                throw th;
                            }
                        }
                    }
                    try {
                        FFmpegKitConfig.f1782 = new oc0(this, atomicLong, runtime, 0);
                    } catch (Throwable th7) {
                        th = th7;
                        lx0Var7 = lx0Var3;
                        lx0Var10 = r17;
                        lx0Var11 = lx0Var10;
                        oc0Var3 = r17;
                        i6 = 151;
                        oc0Var2 = oc0Var3;
                        lx0 lx0Var302 = lx0Var11;
                        lx0Var13 = lx0Var10;
                        lx0Var14 = lx0Var302;
                        lx0Var8 = lx0Var29;
                        lx0Var29 = null;
                        i5 = i6;
                        oc0Var = oc0Var2;
                        FFmpegKitConfig.m2639();
                        FFmpegKitConfig.f1782 = oc0Var;
                        throw th;
                    }
                } else {
                    i3 = 1;
                    r17 = 0;
                }
                if (lx0Var28 != null) {
                    try {
                        O = arrayList2.size() > 0 ? O(arrayList2) : b23.m3646(lx0Var28.O("r")).f7855;
                    } catch (Throwable th8) {
                        th8.printStackTrace();
                    }
                    if (O != null) {
                        Iterator it = ((ArrayList) O.f5531).iterator();
                        while (it.hasNext()) {
                            ni2 ni2Var = (ni2) it.next();
                            String m7546 = ni2Var.m7546();
                            CharSequence[] charSequenceArr = new CharSequence[i3];
                            charSequenceArr[0] = "audio";
                            if (d43.m4339(m7546, charSequenceArr) && !TextUtils.isEmpty(ni2Var.m7547("codec_name"))) {
                                if (ni2Var.m7547("codec_name").equalsIgnoreCase("vorbis")) {
                                    str = ".ogg";
                                } else {
                                    str = "." + ni2Var.m7547("codec_name").toLowerCase(Locale.ROOT);
                                }
                                i7 = i3;
                                lx0Var11 = r17;
                                if (lx0Var28 != null && i7 == 0) {
                                    try {
                                        lx0Var28.m7008();
                                    } catch (Throwable th9) {
                                        th = th9;
                                        lx0Var7 = lx0Var3;
                                        lx0Var10 = r17;
                                        oc0Var3 = r17;
                                        i6 = 151;
                                        oc0Var2 = oc0Var3;
                                        lx0 lx0Var3022 = lx0Var11;
                                        lx0Var13 = lx0Var10;
                                        lx0Var14 = lx0Var3022;
                                        lx0Var8 = lx0Var29;
                                        lx0Var29 = null;
                                        i5 = i6;
                                        oc0Var = oc0Var2;
                                        FFmpegKitConfig.m2639();
                                        FFmpegKitConfig.f1782 = oc0Var;
                                        throw th;
                                    }
                                }
                                if (lx0Var27 == null) {
                                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                                    charSequenceArr2[0] = ".eac3";
                                    charSequenceArr2[i3] = ".ac3";
                                    if (d43.m4273(str, charSequenceArr2)) {
                                        str = ".aac";
                                    }
                                }
                                ?? r11 = ".mp4";
                                if (m7006) {
                                    charSequence = ".aac";
                                    if (lx0Var27 == null) {
                                        try {
                                            if (!d43.m4339(this.f12194.getFileExtension(), str)) {
                                                lx0Var26 = lx0Var3;
                                                try {
                                                    String m4587 = d43.m4587(lx0Var26.f9191.getName(), str);
                                                    lx0 lx0Var31 = new lx0(lx0Var26.m7019(), m4587);
                                                    try {
                                                        this.f12194.setName(m4587);
                                                        DownloadInfo downloadInfo4 = this.f12194;
                                                        m8430();
                                                        downloadInfo4.setName(d43.m4506(this.f12194, false));
                                                        this.f12197.m7419(this.f12194);
                                                        lx0Var16 = lx0Var11;
                                                        try {
                                                            this.f12179.m10258(this.f12194.getType(), this.f12194.getDir(), this.f12194.getName());
                                                            lx0Var7 = lx0Var31;
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            lx0Var7 = lx0Var31;
                                                            lx0Var11 = lx0Var16;
                                                            lx0Var10 = r17;
                                                            ?? r52 = 0;
                                                            lx0Var29 = r52;
                                                            oc0Var3 = r17;
                                                            i6 = 151;
                                                            oc0Var2 = oc0Var3;
                                                            lx0 lx0Var30222 = lx0Var11;
                                                            lx0Var13 = lx0Var10;
                                                            lx0Var14 = lx0Var30222;
                                                            lx0Var8 = lx0Var29;
                                                            lx0Var29 = null;
                                                            i5 = i6;
                                                            oc0Var = oc0Var2;
                                                            FFmpegKitConfig.m2639();
                                                            FFmpegKitConfig.f1782 = oc0Var;
                                                            throw th;
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        lx0Var16 = lx0Var11;
                                                    }
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    lx0Var16 = lx0Var11;
                                                    lx0Var7 = lx0Var26;
                                                    lx0Var11 = lx0Var16;
                                                    lx0Var10 = r17;
                                                    ?? r522 = 0;
                                                    lx0Var29 = r522;
                                                    oc0Var3 = r17;
                                                    i6 = 151;
                                                    oc0Var2 = oc0Var3;
                                                    lx0 lx0Var302222 = lx0Var11;
                                                    lx0Var13 = lx0Var10;
                                                    lx0Var14 = lx0Var302222;
                                                    lx0Var8 = lx0Var29;
                                                    lx0Var29 = null;
                                                    i5 = i6;
                                                    oc0Var = oc0Var2;
                                                    FFmpegKitConfig.m2639();
                                                    FFmpegKitConfig.f1782 = oc0Var;
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            lx0Var26 = lx0Var3;
                                        }
                                    }
                                    lx0Var16 = lx0Var11;
                                    lx0Var7 = lx0Var3;
                                } else {
                                    try {
                                        lx0Var15 = null;
                                        try {
                                            String m4669 = d43.m4669(m8430());
                                            StringBuilder sb = new StringBuilder();
                                            charSequence = ".aac";
                                            sb.append(this.f12194.getUUID());
                                            sb.append("_ofile");
                                            sb.append(lx0Var27 != null ? ".mp4" : str);
                                            lx0Var7 = new lx0(m4669, sb.toString());
                                            lx0Var16 = lx0Var11;
                                        } catch (Throwable th14) {
                                            th = th14;
                                            lx0Var7 = lx0Var3;
                                            lx0Var10 = r17;
                                            lx0Var29 = lx0Var15;
                                            oc0Var3 = r17;
                                            i6 = 151;
                                            oc0Var2 = oc0Var3;
                                            lx0 lx0Var3022222 = lx0Var11;
                                            lx0Var13 = lx0Var10;
                                            lx0Var14 = lx0Var3022222;
                                            lx0Var8 = lx0Var29;
                                            lx0Var29 = null;
                                            i5 = i6;
                                            oc0Var = oc0Var2;
                                            FFmpegKitConfig.m2639();
                                            FFmpegKitConfig.f1782 = oc0Var;
                                            throw th;
                                        }
                                    } catch (Throwable th15) {
                                        th = th15;
                                        lx0Var15 = null;
                                    }
                                }
                                lx0Var7.m7000();
                                if (!this.f12226) {
                                    try {
                                    } catch (Throwable th16) {
                                        th = th16;
                                        lx0Var11 = lx0Var16;
                                        lx0Var10 = r17;
                                        ?? r5222 = 0;
                                        lx0Var29 = r5222;
                                        oc0Var3 = r17;
                                        i6 = 151;
                                        oc0Var2 = oc0Var3;
                                        lx0 lx0Var30222222 = lx0Var11;
                                        lx0Var13 = lx0Var10;
                                        lx0Var14 = lx0Var30222222;
                                        lx0Var8 = lx0Var29;
                                        lx0Var29 = null;
                                        i5 = i6;
                                        oc0Var = oc0Var2;
                                        FFmpegKitConfig.m2639();
                                        FFmpegKitConfig.f1782 = oc0Var;
                                        throw th;
                                    }
                                    if (!m8400(lx0Var7, this.f12194.getLength())) {
                                        z = false;
                                        if (lx0Var27 == null && lx0Var28 != null) {
                                            if (!z) {
                                                throw m8445();
                                            }
                                            if (arrayList2.size() <= 0) {
                                                i10 = i7;
                                                z2 = m7006;
                                                if (lx0Var16 != null) {
                                                    lx0Var14 = lx0Var16;
                                                } else if (!lx0Var28.m7014()) {
                                                    lx0Var14 = m8428(lx0Var28);
                                                } else if (lx0Var28.m7006()) {
                                                    lx0Var14 = new lx0(lx0Var28.m7016() + str);
                                                } else {
                                                    lx0Var14 = new lx0(d43.m4669(m8430()), this.f12194.getUUID() + "_ofile_a" + str);
                                                }
                                            } else if (lx0Var28.m7006()) {
                                                i10 = i7;
                                                z2 = m7006;
                                                lx0Var14 = new lx0(lx0Var28.m7016() + str);
                                            } else {
                                                String m46692 = d43.m4669(m8430());
                                                i10 = i7;
                                                StringBuilder sb2 = new StringBuilder();
                                                z2 = m7006;
                                                sb2.append(this.f12194.getUUID());
                                                sb2.append("_ofile_a");
                                                sb2.append(str);
                                                lx0Var14 = new lx0(m46692, sb2.toString());
                                            }
                                            try {
                                                try {
                                                } catch (Throwable th17) {
                                                    th = th17;
                                                    lx0Var11 = lx0Var14;
                                                    lx0Var10 = r17;
                                                    ?? r52222 = 0;
                                                    lx0Var29 = r52222;
                                                    oc0Var3 = r17;
                                                    i6 = 151;
                                                    oc0Var2 = oc0Var3;
                                                    lx0 lx0Var302222222 = lx0Var11;
                                                    lx0Var13 = lx0Var10;
                                                    lx0Var14 = lx0Var302222222;
                                                    lx0Var8 = lx0Var29;
                                                    lx0Var29 = null;
                                                    i5 = i6;
                                                    oc0Var = oc0Var2;
                                                    FFmpegKitConfig.m2639();
                                                    FFmpegKitConfig.f1782 = oc0Var;
                                                    throw th;
                                                }
                                            } catch (Throwable th18) {
                                                th = th18;
                                                int i18 = 151;
                                                lx0Var11 = lx0Var14;
                                                lx0Var17 = r17;
                                            }
                                            if (arrayList.size() > 0) {
                                                if (lx0Var27.m7006()) {
                                                    lx0Var17 = new lx0(lx0Var27.m7016() + ".mp4");
                                                } else {
                                                    lx0Var17 = new lx0(d43.m4669(m8430()), this.f12194.getUUID() + "_ofile_v.mp4");
                                                }
                                            } else {
                                                if (!lx0Var27.m7014()) {
                                                    lx0Var17 = m8429(lx0Var);
                                                    if (arrayList2.size() <= 0) {
                                                        try {
                                                            lx0Var23 = new lx0(m8430().getCacheDir(), UUID.randomUUID() + ".txt");
                                                            try {
                                                                m8403(lx0Var23, arrayList2);
                                                                m83922 = qe3.m8518(new String[]{"-y", "-analyzeduration", "15M", "-f", "concat", "-safe", "0", "-i", lx0Var23.O("r"), "-c:a", "copy", "-bsf:a", "aac_adtstoasc", lx0Var14.O("w")}).m9223().m8392();
                                                                if (m83922 != 0) {
                                                                    lx0Var14.m7000();
                                                                    m8403(lx0Var23, arrayList2);
                                                                    m83922 = qe3.m8518(i10 != 0 ? new String[]{"-y", "-analyzeduration", "15M", "-f", "concat", "-safe", "0", "-i", lx0Var23.O("r"), "-c:a", "copy", lx0Var14.O("w")} : new String[]{"-y", "-analyzeduration", "15M", "-f", "concat", "-safe", "0", "-i", lx0Var23.O("r"), "-c:a", "copy", "-f", "matroska", lx0Var14.O("w")}).m9223().m8392();
                                                                }
                                                                d43.m4408(lx0Var23);
                                                                r10 = 1;
                                                            } catch (Throwable th19) {
                                                                th = th19;
                                                                d43.m4408(lx0Var23);
                                                                throw th;
                                                            }
                                                        } catch (Throwable th20) {
                                                            th = th20;
                                                            lx0Var23 = r17;
                                                        }
                                                    } else {
                                                        if (lx0Var28.m7014()) {
                                                            lx0Var14 = lx0Var28;
                                                        }
                                                        r10 = 0;
                                                        m83922 = 0;
                                                    }
                                                    if (m83922 != 0) {
                                                        try {
                                                            try {
                                                                if (arrayList.size() > 0) {
                                                                    try {
                                                                        File cacheDir = m8430().getCacheDir();
                                                                        StringBuilder sb3 = new StringBuilder();
                                                                        lx0Var3 = r10;
                                                                        try {
                                                                            sb3.append(UUID.randomUUID());
                                                                            sb3.append(".txt");
                                                                            lx0Var24 = new lx0(cacheDir, sb3.toString());
                                                                            try {
                                                                                m8403(lx0Var24, arrayList);
                                                                                int m83923 = qe3.m8518(new String[]{"-y", "-analyzeduration", "15M", "-f", "concat", "-safe", "0", "-i", lx0Var24.O("r"), "-c:v", "copy", lx0Var17.O("w")}).m9223().m8392();
                                                                                d43.m4408(lx0Var24);
                                                                                i13 = m83923;
                                                                                lx0Var13 = lx0Var17;
                                                                                r5 = 1;
                                                                            } catch (Throwable th21) {
                                                                                th = th21;
                                                                                d43.m4408(lx0Var24);
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th22) {
                                                                            th = th22;
                                                                            lx0Var24 = r17;
                                                                            d43.m4408(lx0Var24);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th23) {
                                                                        th = th23;
                                                                    }
                                                                } else {
                                                                    lx0Var3 = r10;
                                                                    try {
                                                                        if (lx0Var27.m7014()) {
                                                                            lx0Var17 = lx0Var27;
                                                                        }
                                                                        lx0Var13 = lx0Var17;
                                                                        r5 = 0;
                                                                        i13 = 0;
                                                                    } catch (Throwable th24) {
                                                                        th = th24;
                                                                        i11 = 151;
                                                                        r19 = 0;
                                                                        i12 = i11;
                                                                        lx0Var8 = lx0Var3;
                                                                        lx0Var13 = lx0Var17;
                                                                        lx0Var29 = r19;
                                                                        i5 = i12;
                                                                        oc0Var = r17;
                                                                        FFmpegKitConfig.m2639();
                                                                        FFmpegKitConfig.f1782 = oc0Var;
                                                                        throw th;
                                                                    }
                                                                }
                                                                if (i13 == 0) {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (arrayList.size() <= 0) {
                                                                                    if (arrayList2.size() <= 0) {
                                                                                        lx0Var20 = r5;
                                                                                        i16 = 151;
                                                                                        lx0Var25 = lx0Var3;
                                                                                        try {
                                                                                            boolean m4339 = d43.m4339(str, charSequence);
                                                                                            i9 = !m4339 ? qe3.m8518(new String[]{"-y", "-i", lx0Var13.O("r"), "-i", lx0Var14.O("r"), "-c", "copy", "-map", "0:v:0", "-map", "1:a:0", "-bsf:a", "aac_adtstoasc", "-f", "mp4", lx0Var7.O("w")}).m9223().m8392() : 1;
                                                                                            if (i9 != 0 && m4339) {
                                                                                                i9 = qe3.m8518(new String[]{"-y", "-i", lx0Var13.O("r"), "-i", lx0Var14.O("r"), "-c", "copy", "-bsf:a", "aac_adtstoasc", "-f", "mp4", lx0Var7.O("w")}).m9223().m8392();
                                                                                            }
                                                                                            if (i9 != 0) {
                                                                                                i9 = qe3.m8518(new String[]{"-y", "-i", lx0Var13.O("r"), "-i", lx0Var14.O("r"), "-c", "copy", "-map", "0:v:0", "-map", "1:a:0", "-f", "mp4", lx0Var7.O("w")}).m9223().m8392();
                                                                                            }
                                                                                            if (i9 != 0) {
                                                                                                i9 = qe3.m8518(new String[]{"-y", "-i", lx0Var13.O("r"), "-i", lx0Var14.O("r"), "-c", "copy", "-f", "mp4", lx0Var7.O("w")}).m9223().m8392();
                                                                                            }
                                                                                            if (i9 == 0) {
                                                                                                lx0Var13.m7000();
                                                                                                lx0Var14.m7000();
                                                                                            }
                                                                                            lx0Var21 = lx0Var25;
                                                                                            i2 = i16;
                                                                                        } catch (Throwable th25) {
                                                                                            th = th25;
                                                                                            lx0Var8 = lx0Var25;
                                                                                            int i19 = i16;
                                                                                            lx0Var29 = lx0Var20;
                                                                                            i5 = i19;
                                                                                            oc0Var = r17;
                                                                                            FFmpegKitConfig.m2639();
                                                                                            FFmpegKitConfig.f1782 = oc0Var;
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                m8416(151, d43.m4388(arrayList, arrayList2), true, atomicLong);
                                                                                if (!this.f12226 && !m8400(lx0Var7, this.f12194.getLength())) {
                                                                                    throw m8445();
                                                                                }
                                                                                lx0Var25 = null;
                                                                                lx0Var20 = null;
                                                                                boolean m43392 = d43.m4339(str, charSequence);
                                                                                if (!m43392) {
                                                                                }
                                                                                if (i9 != 0) {
                                                                                    i9 = qe3.m8518(new String[]{"-y", "-i", lx0Var13.O("r"), "-i", lx0Var14.O("r"), "-c", "copy", "-bsf:a", "aac_adtstoasc", "-f", "mp4", lx0Var7.O("w")}).m9223().m8392();
                                                                                }
                                                                                if (i9 != 0) {
                                                                                }
                                                                                if (i9 != 0) {
                                                                                }
                                                                                if (i9 == 0) {
                                                                                }
                                                                                lx0Var21 = lx0Var25;
                                                                                i2 = i16;
                                                                            } catch (Throwable th26) {
                                                                                th = th26;
                                                                                lx0 lx0Var32 = lx0Var13;
                                                                                lx0Var11 = lx0Var14;
                                                                                lx0Var10 = lx0Var32;
                                                                                int i20 = i15;
                                                                                lx0Var29 = null;
                                                                                i6 = i20;
                                                                                oc0Var2 = r17;
                                                                                lx0 lx0Var3022222222 = lx0Var11;
                                                                                lx0Var13 = lx0Var10;
                                                                                lx0Var14 = lx0Var3022222222;
                                                                                lx0Var8 = lx0Var29;
                                                                                lx0Var29 = null;
                                                                                i5 = i6;
                                                                                oc0Var = oc0Var2;
                                                                                FFmpegKitConfig.m2639();
                                                                                FFmpegKitConfig.f1782 = oc0Var;
                                                                                throw th;
                                                                            }
                                                                            i15 = 151;
                                                                            i16 = 151;
                                                                        } catch (Throwable th27) {
                                                                            th = th27;
                                                                            i15 = 151;
                                                                        }
                                                                    } catch (Throwable th28) {
                                                                        th = th28;
                                                                        i14 = 151;
                                                                    }
                                                                } else {
                                                                    i14 = 151;
                                                                    if (r5 != 0) {
                                                                        try {
                                                                            lx0Var13.m7000();
                                                                        } catch (Throwable th29) {
                                                                            th = th29;
                                                                        }
                                                                    }
                                                                    if (lx0Var3 != null) {
                                                                        lx0Var14.m7000();
                                                                    }
                                                                    throw new Exception("Error converting Video");
                                                                }
                                                                r19 = r5;
                                                                lx0Var17 = lx0Var13;
                                                                i12 = i14;
                                                            } catch (Throwable th30) {
                                                                th = th30;
                                                                i12 = 151;
                                                                r19 = 1;
                                                            }
                                                        } catch (Throwable th31) {
                                                            th = th31;
                                                            lx0Var3 = r10;
                                                        }
                                                        lx0Var8 = lx0Var3;
                                                        lx0Var13 = lx0Var17;
                                                        lx0Var29 = r19;
                                                        i5 = i12;
                                                        oc0Var = r17;
                                                        FFmpegKitConfig.m2639();
                                                        FFmpegKitConfig.f1782 = oc0Var;
                                                        throw th;
                                                    }
                                                    lx0Var3 = r10;
                                                    i11 = 151;
                                                    if (lx0Var3 != null) {
                                                        try {
                                                            lx0Var14.m7000();
                                                        } catch (Throwable th32) {
                                                            th = th32;
                                                        }
                                                    }
                                                    throw new Exception("Error converting Audio");
                                                    r19 = 0;
                                                    i12 = i11;
                                                    lx0Var8 = lx0Var3;
                                                    lx0Var13 = lx0Var17;
                                                    lx0Var29 = r19;
                                                    i5 = i12;
                                                    oc0Var = r17;
                                                    FFmpegKitConfig.m2639();
                                                    FFmpegKitConfig.f1782 = oc0Var;
                                                    throw th;
                                                }
                                                if (lx0Var27.m7006()) {
                                                    lx0Var17 = new lx0(lx0Var27.m7016() + ".mp4");
                                                } else {
                                                    lx0Var17 = new lx0(d43.m4669(m8430()), this.f12194.getUUID() + "_ofile_v.mp4");
                                                }
                                            }
                                            if (arrayList2.size() <= 0) {
                                            }
                                            if (m83922 != 0) {
                                            }
                                            r19 = 0;
                                            i12 = i11;
                                            lx0Var8 = lx0Var3;
                                            lx0Var13 = lx0Var17;
                                            lx0Var29 = r19;
                                            i5 = i12;
                                            oc0Var = r17;
                                            FFmpegKitConfig.m2639();
                                            FFmpegKitConfig.f1782 = oc0Var;
                                            throw th;
                                        }
                                        z2 = m7006;
                                        i2 = 151;
                                        if (lx0Var28 == null) {
                                            if (arrayList2.size() <= 0) {
                                                int m83924 = z ? qe3.m8518(new String[]{"-y", "-i", lx0Var28.O("r"), "-c:a", "copy", "-bsf:a", "aac_adtstoasc", lx0Var7.O("w")}).m9223().m8392() : 1;
                                                m8392 = (!z || m83924 == 0) ? m83924 : qe3.m8518(new String[]{"-y", "-i", lx0Var28.O("r"), "-c:a", "copy", lx0Var7.O("w")}).m9223().m8392();
                                                if (m8392 == 0) {
                                                    try {
                                                        fd1Var = b23.m3646(lx0Var28.O("r")).f7855;
                                                    } catch (Throwable unused) {
                                                    }
                                                    if (fd1Var != null && (fd1Var2 = b23.m3646(lx0Var7.O("r")).f7855) != null) {
                                                        JSONObject optJSONObject = ((JSONObject) fd1Var2.f5530).optJSONObject("format");
                                                        if (d43.m4497((optJSONObject == null || !optJSONObject.has("duration")) ? r17 : optJSONObject.optString("duration")) > 0.0d) {
                                                            JSONObject optJSONObject2 = ((JSONObject) fd1Var2.f5530).optJSONObject("format");
                                                            double m4497 = d43.m4497((optJSONObject2 == null || !optJSONObject2.has("duration")) ? r17 : optJSONObject2.optString("duration"));
                                                            JSONObject optJSONObject3 = ((JSONObject) fd1Var.f5530).optJSONObject("format");
                                                            if (m4497 < d43.m4497((optJSONObject3 == null || !optJSONObject3.has("duration")) ? r17 : optJSONObject3.optString("duration")) * 0.9d) {
                                                                z3 = true;
                                                                if (m8392 == 0) {
                                                                    m7605 = z3;
                                                                }
                                                                if (m7605) {
                                                                    lx0Var7.m7000();
                                                                    String dir = this.f12194.getDir();
                                                                    String name = this.f12194.getName();
                                                                    String m4545 = d43.m4545(this.f12194.getDir(), this.f12194.getNameWithNewExtension(".ts"));
                                                                    File file = new File(this.f12194.getDir(), m4545);
                                                                    if (lx0Var28.m7037(file.getAbsolutePath())) {
                                                                        this.f12194.setName(m4545);
                                                                        if (!z2) {
                                                                            lx0Var22 = new lx0(file);
                                                                        }
                                                                        this.f12197.m7419(this.f12194);
                                                                        d43.m4220(dir, name, true);
                                                                        this.f12179.m10258(this.f12194.getType(), this.f12194.getDir(), this.f12194.getName());
                                                                        lx0Var28 = r17;
                                                                        m8392 = 0;
                                                                    } else {
                                                                        if (z2) {
                                                                            throw new IOException("Could not move " + lx0Var28.m7016());
                                                                        }
                                                                        this.f12194.setName(m4545);
                                                                        lx0Var22 = new lx0(lx0Var28.m7011());
                                                                    }
                                                                    lx0Var7 = lx0Var22;
                                                                    this.f12197.m7419(this.f12194);
                                                                    d43.m4220(dir, name, true);
                                                                    this.f12179.m10258(this.f12194.getType(), this.f12194.getDir(), this.f12194.getName());
                                                                    lx0Var28 = r17;
                                                                    m8392 = 0;
                                                                }
                                                                i8 = m8392;
                                                            }
                                                        }
                                                    }
                                                }
                                                z3 = false;
                                                if (m8392 == 0) {
                                                }
                                                if (m7605) {
                                                }
                                                i8 = m8392;
                                            } else {
                                                if (!z) {
                                                    throw m8445();
                                                }
                                                try {
                                                    lx0Var19 = new lx0(m8430().getCacheDir(), UUID.randomUUID() + ".txt");
                                                    try {
                                                        m8403(lx0Var19, arrayList2);
                                                        i8 = qe3.m8518(new String[]{"-y", "-analyzeduration", "15M", "-f", "concat", "-safe", "0", "-i", lx0Var19.O("r"), "-c:a", "copy", "-bsf:a", "aac_adtstoasc", lx0Var7.O("w")}).m9223().m8392();
                                                        if (i8 != 0) {
                                                            m8403(lx0Var19, arrayList2);
                                                            i8 = qe3.m8518(new String[]{"-y", "-analyzeduration", "15M", "-f", "concat", "-safe", "0", "-i", lx0Var19.O("r"), "-c:a", "copy", lx0Var7.O("w")}).m9223().m8392();
                                                        }
                                                        d43.m4408(lx0Var19);
                                                    } catch (Throwable th33) {
                                                        th = th33;
                                                        d43.m4408(lx0Var19);
                                                        throw th;
                                                    }
                                                } catch (Throwable th34) {
                                                    th = th34;
                                                    lx0Var19 = r17;
                                                }
                                            }
                                        } else {
                                            if (lx0Var27 == null) {
                                                throw new Exception("Audio or Video not found");
                                            }
                                            if (arrayList.size() <= 0) {
                                                int m83925 = z ? qe3.m8518(new String[]{"-y", "-i", lx0Var27.O("r"), "-c", "copy", "-bsf:a", "aac_adtstoasc", "-f", "mp4", lx0Var7.O("w")}).m9223().m8392() : 1;
                                                m8392 = (!z || m83925 == 0) ? m83925 : qe3.m8518(new String[]{"-y", "-i", lx0Var27.O("r"), "-c", "copy", "-f", "mp4", lx0Var7.O("w")}).m9223().m8392();
                                                if (m8392 != 0 && m7605) {
                                                    lx0Var7.m7000();
                                                    String dir2 = this.f12194.getDir();
                                                    String name2 = this.f12194.getName();
                                                    String m45452 = d43.m4545(this.f12194.getDir(), this.f12194.getNameWithNewExtension(".ts"));
                                                    File file2 = new File(this.f12194.getDir(), m45452);
                                                    if (lx0Var27.m7037(file2.getAbsolutePath())) {
                                                        this.f12194.setName(m45452);
                                                        if (!z2) {
                                                            lx0Var18 = new lx0(file2);
                                                        }
                                                        this.f12197.m7419(this.f12194);
                                                        d43.m4220(dir2, name2, true);
                                                        this.f12179.m10258(this.f12194.getType(), this.f12194.getDir(), this.f12194.getName());
                                                        lx0Var27 = r17;
                                                        i8 = 0;
                                                    } else {
                                                        if (z2) {
                                                            throw new IOException("Could not move " + lx0Var27.m7016());
                                                        }
                                                        this.f12194.setName(m45452);
                                                        lx0Var18 = new lx0(lx0Var27.m7011());
                                                    }
                                                    lx0Var7 = lx0Var18;
                                                    this.f12197.m7419(this.f12194);
                                                    d43.m4220(dir2, name2, true);
                                                    this.f12179.m10258(this.f12194.getType(), this.f12194.getDir(), this.f12194.getName());
                                                    lx0Var27 = r17;
                                                    i8 = 0;
                                                }
                                                i8 = m8392;
                                            } else {
                                                if (!z) {
                                                    throw m8445();
                                                }
                                                try {
                                                    lx0Var19 = new lx0(m8430().getCacheDir(), UUID.randomUUID() + ".txt");
                                                    try {
                                                        m8403(lx0Var19, arrayList);
                                                        i8 = qe3.m8518(new String[]{"-y", "-analyzeduration", "15M", "-f", "concat", "-safe", "0", "-i", lx0Var19.O("r"), "-c", "copy", "-bsf:a", "aac_adtstoasc", "-f", "mp4", lx0Var7.O("w")}).m9223().m8392();
                                                        if (i8 != 0) {
                                                            m8403(lx0Var19, arrayList);
                                                            i8 = qe3.m8518(new String[]{"-y", "-analyzeduration", "15M", "-f", "concat", "-safe", "0", "-i", lx0Var19.O("r"), "-c", "copy", "-f", "mp4", lx0Var7.O("w")}).m9223().m8392();
                                                        }
                                                        d43.m4408(lx0Var19);
                                                    } catch (Throwable th35) {
                                                        th = th35;
                                                        d43.m4408(lx0Var19);
                                                        throw th;
                                                    }
                                                } catch (Throwable th36) {
                                                    th = th36;
                                                    lx0Var19 = r17;
                                                }
                                            }
                                        }
                                        i9 = i8;
                                        lx0Var13 = r17;
                                        lx0Var14 = lx0Var16;
                                        lx0Var20 = null;
                                        lx0Var21 = null;
                                        if (i9 == 0) {
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append("Error converting ");
                                            sb4.append(lx0Var27 != null ? "Video" : "Audio");
                                            throw new Exception(sb4.toString());
                                        }
                                        m8466(100.0f, this.f12190);
                                        d43.m4408(lx0Var27);
                                        d43.m4408(lx0Var28);
                                        try {
                                            FFmpegKitConfig.m2639();
                                            FFmpegKitConfig.f1782 = r17;
                                            try {
                                                d43.m4449();
                                                d43.f4080.set(false);
                                                lx0 lx0Var33 = !z2 ? lx0Var7 : r17;
                                                if (lx0Var20 != null) {
                                                    d43.m4408(lx0Var13);
                                                }
                                                if (lx0Var21 != null) {
                                                    d43.m4408(lx0Var14);
                                                }
                                                return lx0Var33;
                                            } catch (Throwable th37) {
                                                th = th37;
                                                lx0Var6 = lx0Var14;
                                                lx0Var9 = lx0Var13;
                                                lx0Var8 = lx0Var21;
                                                lx0Var29 = lx0Var20;
                                                DownloadInfo downloadInfo322 = this.f12194;
                                                int i17222 = i2;
                                                if (!(th instanceof pc0)) {
                                                }
                                                this.f12190 = i17222;
                                                downloadInfo322.setState(i17222);
                                                lx0Var7.m7000();
                                                throw th;
                                            }
                                        } catch (Throwable th38) {
                                            th = th38;
                                            lx0Var12 = lx0Var14;
                                            lx0Var8 = lx0Var21;
                                            lx0Var29 = lx0Var20;
                                            i4 = i2;
                                            lx0Var6 = lx0Var12;
                                            lx0Var9 = lx0Var13;
                                            i2 = i4;
                                            d43.m4449();
                                            d43.f4080.set(false);
                                            throw th;
                                        }
                                    }
                                }
                                z = true;
                                if (lx0Var27 == null) {
                                }
                                z2 = m7006;
                                i2 = 151;
                                if (lx0Var28 == null) {
                                }
                                i9 = i8;
                                lx0Var13 = r17;
                                lx0Var14 = lx0Var16;
                                lx0Var20 = null;
                                lx0Var21 = null;
                                if (i9 == 0) {
                                }
                            }
                        }
                    } else if (!lx0Var28.m7014()) {
                        lx0Var11 = m8428(lx0Var28);
                        str = ".aac";
                        i7 = 0;
                        if (lx0Var28 != null) {
                            lx0Var28.m7008();
                        }
                        if (lx0Var27 == null) {
                        }
                        ?? r112 = ".mp4";
                        if (m7006) {
                        }
                        lx0Var7.m7000();
                        if (!this.f12226) {
                        }
                        z = true;
                        if (lx0Var27 == null) {
                        }
                        z2 = m7006;
                        i2 = 151;
                        if (lx0Var28 == null) {
                        }
                        i9 = i8;
                        lx0Var13 = r17;
                        lx0Var14 = lx0Var16;
                        lx0Var20 = null;
                        lx0Var21 = null;
                        if (i9 == 0) {
                        }
                    }
                }
                str = ".aac";
                i7 = 0;
                lx0Var11 = r17;
                if (lx0Var28 != null) {
                }
                if (lx0Var27 == null) {
                }
                ?? r1122 = ".mp4";
                if (m7006) {
                }
                lx0Var7.m7000();
                if (!this.f12226) {
                }
                z = true;
                if (lx0Var27 == null) {
                }
                z2 = m7006;
                i2 = 151;
                if (lx0Var28 == null) {
                }
                i9 = i8;
                lx0Var13 = r17;
                lx0Var14 = lx0Var16;
                lx0Var20 = null;
                lx0Var21 = null;
                if (i9 == 0) {
                }
            } catch (Throwable th39) {
                th = th39;
                i2 = 151;
                lx0Var6 = null;
                lx0Var7 = lx0Var3;
                lx0Var9 = null;
                lx0Var8 = null;
                lx0Var29 = null;
            }
        } catch (Throwable th40) {
            th = th40;
            lx0Var4 = lx0Var3;
            lx0Var5 = null;
            i2 = 151;
            lx0Var6 = null;
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m8415(String str) {
        DownloadInfo downloadInfo = this.f12194;
        if (downloadInfo.isUseUuidForPartsName()) {
            try {
                String str2 = downloadInfo.getUUID() + ".";
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(downloadInfo.isOldPartsType() ? "" : "/.tmp");
                ArrayList m7033 = new lx0(sb.toString()).m7033(new mf(str2, 2));
                if (m7033 != null) {
                    Iterator it = m7033.iterator();
                    while (it.hasNext()) {
                        ((lx0) it.next()).m6999();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m8416(int i2, ArrayList arrayList, boolean z, AtomicLong atomicLong) {
        Exception exc;
        boolean z2 = z && d43.m4567(m8430()).f11395;
        if (((ym) this.f12179.f17018).mo5762()) {
            DownloadInfo downloadInfo = this.f12194;
            this.f12190 = i2;
            downloadInfo.setState(i2);
            this.f12197.m7427(this.f12190, this.f12194.getUUID());
            m8466(0.0f, this.f12190);
            try {
                ((lx0) arrayList.get(0)).m7000();
                if (arrayList.size() > 1) {
                    ((lx0) arrayList.get(arrayList.size() - 1)).m7000();
                }
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(m31.DEFAULT_DRAG_ANIMATION_DURATION);
                for (int i3 = 0; i3 < size; i3++) {
                    lx0 lx0Var = (lx0) arrayList.get(i3);
                    if (arrayList2.size() >= 200) {
                        ((ym) this.f12179.f17018).mo5760(arrayList2, z2);
                        arrayList2.clear();
                    }
                    arrayList2.add(lx0Var.f9191.getAbsolutePath());
                    if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                        atomicLong.set(System.currentTimeMillis());
                        m8466((i3 * 100.0f) / size, this.f12190);
                    }
                }
                if (arrayList2.size() > 0) {
                    ((ym) this.f12179.f17018).mo5760(arrayList2, z2);
                    arrayList2.clear();
                }
                m8466(100.0f, this.f12190);
                return;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        DownloadInfo downloadInfo2 = this.f12194;
        if (z2) {
            try {
                this.f12190 = i2;
                downloadInfo2.setState(i2);
                this.f12197.m7427(this.f12190, this.f12194.getUUID());
                m8466(0.0f, this.f12190);
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    lx0 lx0Var2 = (lx0) arrayList.get(i4);
                    if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                        atomicLong.set(System.currentTimeMillis());
                        m8466((i4 * 100.0f) / size2, this.f12190);
                    }
                    try {
                        lx0Var2.m6999();
                    } catch (Throwable unused) {
                    }
                }
                m8466(100.0f, this.f12190);
                return;
            } finally {
            }
        }
        try {
            this.f12190 = i2;
            downloadInfo2.setState(i2);
            this.f12197.m7427(this.f12190, this.f12194.getUUID());
            m8466(0.0f, this.f12190);
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                lx0 lx0Var3 = (lx0) arrayList.get(i5);
                if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                    atomicLong.set(System.currentTimeMillis());
                    m8466((i5 * 100.0f) / size3, this.f12190);
                }
                try {
                    lx0Var3.m7000();
                } catch (Throwable unused2) {
                }
            }
            m8466(100.0f, this.f12190);
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f4 A[EDGE_INSN: B:43:0x00f4->B:44:0x00f4 BREAK  A[LOOP:0: B:17:0x00ed->B:38:0x01b6], EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fc A[Catch: all -> 0x01bc, TRY_ENTER, TryCatch #6 {all -> 0x01bc, blocks: (B:16:0x0083, B:17:0x00ed, B:46:0x00fc, B:47:0x0102, B:21:0x0164, B:23:0x016a, B:24:0x0173, B:28:0x0183, B:29:0x018d, B:32:0x0196, B:35:0x01ac), top: B:15:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0114 A[Catch: all -> 0x01bf, TRY_LEAVE, TryCatch #7 {all -> 0x01bf, blocks: (B:13:0x007d, B:48:0x0105, B:50:0x0114), top: B:12:0x007d }] */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8417(Map map) {
        lx0 lx0Var;
        InputStream inputStream;
        FileOutputStream m7025;
        byte[] bArr;
        boolean z;
        int i2;
        int read;
        byte[] bArr2;
        long j;
        FileOutputStream fileOutputStream = null;
        try {
            DownloadInfo downloadInfo = this.f12194;
            this.f12190 = 170;
            downloadInfo.setState(170);
            this.f12197.m7427(this.f12190, this.f12194.getUUID());
            lx0 lx0Var2 = new lx0(this.f12194.getDir(), this.f12194.getName());
            String dir = this.f12194.getDir();
            m8430();
            lx0Var = new lx0(dir, d43.m4506(this.f12194, false));
            try {
                hy hyVar = new hy(lx0Var2.m7012());
                try {
                    try {
                        try {
                            if ("gzip".equalsIgnoreCase(this.f12194.getContentEncoding())) {
                                inputStream = new GZIPInputStream(hyVar);
                            } else {
                                if (!"deflate".equalsIgnoreCase(this.f12194.getContentEncoding())) {
                                    inputStream = hyVar;
                                    m7025 = lx0Var.m7025(null);
                                    bArr = new byte[8192];
                                    long m7021 = lx0Var2.m7021(false);
                                    String str = (String) map.get("key");
                                    String str2 = (String) map.get("iv");
                                    z = true;
                                    String m4429 = d43.m4429((CharSequence) map.get("algo"), "AES");
                                    String m44292 = d43.m4429((CharSequence) map.get("trans"), "AES/CTR/NoPadding");
                                    i2 = 0;
                                    IvParameterSpec ivParameterSpec = new IvParameterSpec(d43.m4678(d43.m4429(str2, "00000000000000000000000000000000")));
                                    SecretKeySpec secretKeySpec = new SecretKeySpec(d43.m4678(str), m4429);
                                    Cipher cipher = Cipher.getInstance(m44292);
                                    cipher.init(2, secretKeySpec, ivParameterSpec);
                                    long j2 = 0;
                                    while (true) {
                                        read = inputStream.read(bArr);
                                        if (read != -1) {
                                            try {
                                                break;
                                            } catch (Throwable unused) {
                                                bArr2 = null;
                                            }
                                        } else {
                                            int i3 = i2;
                                            byte[] update = cipher.update(bArr, i3, read);
                                            if (update != null) {
                                                j = 0;
                                                m7025.write(update, i3, update.length);
                                            } else {
                                                j = 0;
                                            }
                                            long currentTimeMillis = System.currentTimeMillis();
                                            if (currentTimeMillis - j2 >= 1000) {
                                                float f = m7021 > j ? (float) ((hyVar.f6913 * 100) / m7021) : 0.0f;
                                                yy yyVar = this.f12179;
                                                if (f > 100.0f) {
                                                    f = 100.0f;
                                                }
                                                ((na0) yyVar.f17017).f10153 = 170;
                                                ((na0) yyVar.f17017).f10154 = f > 100.0f ? 100.0f : f;
                                                ((ym) yyVar.f17018).mo5756(f);
                                                j2 = currentTimeMillis;
                                            }
                                            z = true;
                                            i2 = 0;
                                        }
                                    }
                                    bArr2 = cipher.doFinal();
                                    if (bArr2 != null) {
                                        m7025.write(bArr2, i2, bArr2.length);
                                    }
                                    m8398(m7025);
                                    lx0Var2.m7000();
                                    if (!lx0Var.m7037(lx0Var2.f9191.getName())) {
                                        String dir2 = this.f12194.getDir();
                                        String name = this.f12194.getName();
                                        this.f12194.setDir(lx0Var.f9191.getParent());
                                        this.f12194.setName(lx0Var.f9191.getName());
                                        try {
                                            this.f12197.m7419(this.f12194);
                                            d43.m4220(dir2, name, z);
                                            this.f12179.m10258(this.f12194.getType(), this.f12194.getDir(), this.f12194.getName());
                                        } catch (Throwable th) {
                                            th = th;
                                            lx0Var = null;
                                            fileOutputStream = null;
                                            try {
                                                th.printStackTrace();
                                                d43.m4408(lx0Var);
                                                throw new q80(171, th);
                                            } catch (Throwable th2) {
                                                d43.m4387(inputStream);
                                                d43.m4387(fileOutputStream);
                                                throw th2;
                                            }
                                        }
                                    }
                                    d43.m4387(inputStream);
                                    return;
                                }
                                inputStream = new InflaterInputStream(hyVar, new Inflater(true));
                            }
                            bArr = new byte[8192];
                            long m70212 = lx0Var2.m7021(false);
                            String str3 = (String) map.get("key");
                            String str22 = (String) map.get("iv");
                            z = true;
                            String m44293 = d43.m4429((CharSequence) map.get("algo"), "AES");
                            String m442922 = d43.m4429((CharSequence) map.get("trans"), "AES/CTR/NoPadding");
                            i2 = 0;
                            IvParameterSpec ivParameterSpec2 = new IvParameterSpec(d43.m4678(d43.m4429(str22, "00000000000000000000000000000000")));
                            SecretKeySpec secretKeySpec2 = new SecretKeySpec(d43.m4678(str3), m44293);
                            Cipher cipher2 = Cipher.getInstance(m442922);
                            cipher2.init(2, secretKeySpec2, ivParameterSpec2);
                            long j22 = 0;
                            while (true) {
                                read = inputStream.read(bArr);
                                if (read != -1) {
                                }
                                z = true;
                                i2 = 0;
                            }
                            bArr2 = cipher2.doFinal();
                            if (bArr2 != null) {
                            }
                            m8398(m7025);
                            lx0Var2.m7000();
                            if (!lx0Var.m7037(lx0Var2.f9191.getName())) {
                            }
                            d43.m4387(inputStream);
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = m7025;
                            th.printStackTrace();
                            d43.m4408(lx0Var);
                            throw new q80(171, th);
                        }
                        m7025 = lx0Var.m7025(null);
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    inputStream = null;
                }
            } catch (Throwable th6) {
                th = th6;
                inputStream = null;
                fileOutputStream = null;
                th.printStackTrace();
                d43.m4408(lx0Var);
                throw new q80(171, th);
            }
        } catch (Throwable th7) {
            th = th7;
            lx0Var = null;
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final ArrayList m8418(LinkedList linkedList, lx0 lx0Var, lx0 lx0Var2, ArrayList arrayList, ArrayList arrayList2, AtomicLong atomicLong, boolean z) {
        boolean z2;
        float m8454;
        float f;
        m8463(154, linkedList, z);
        try {
            DownloadInfo downloadInfo = this.f12194;
            this.f12190 = 149;
            downloadInfo.setState(149);
            this.f12197.m7427(this.f12190, this.f12194.getUUID());
            ArrayList arrayList3 = new ArrayList(linkedList.size());
            m8466(0.0f, this.f12190);
            boolean z3 = true;
            if (lx0Var != null && lx0Var2 != null) {
                if (this.f12194.isfFmpegConcatRequired()) {
                    f = m8455(linkedList, 2, arrayList3, arrayList, 0.0f, atomicLong, z);
                } else {
                    if ((this.f12194.isfFmpegConcatRequiredForVideo() || m8452(linkedList, 2, false, z)) && !this.f12194.isfFmpegConcatRequiredForVideo()) {
                        this.f12194.setfFmpegConcatRequiredForVideo(true);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((this.f12194.isfFmpegConcatRequiredForAudio() || m8452(linkedList, 1, false, z)) && !this.f12194.isfFmpegConcatRequiredForAudio()) {
                        this.f12194.setfFmpegConcatRequiredForAudio(true);
                    } else {
                        z3 = z2;
                    }
                    if (z3) {
                        this.f12197.m7396().execSQL("update downloads set ffmpeg_concat_required_audio = 1, ffmpeg_concat_required_video = 1 where tag = ?", new Object[]{this.f12194.getUUID()});
                        this.f12179.m10267(this.f12194.isfFmpegConcatRequired(), this.f12194.isfFmpegConcatRequiredForAudio(), this.f12194.isfFmpegConcatRequiredForVideo());
                    }
                    if (this.f12194.isfFmpegConcatRequiredForVideo()) {
                        m8454 = m8455(linkedList, 2, arrayList3, arrayList, 0.0f, atomicLong, z);
                    } else {
                        m8454 = m8454(linkedList, 2, lx0Var, arrayList3, 0.0f, atomicLong, z);
                        arrayList3 = arrayList3;
                    }
                    f = m8454;
                    if (!this.f12194.isfFmpegConcatRequiredForAudio()) {
                        ArrayList arrayList4 = arrayList3;
                        m8454(linkedList, 1, lx0Var2, arrayList4, f, atomicLong, z);
                        arrayList3 = arrayList4;
                    }
                }
                m8455(linkedList, 1, arrayList3, arrayList2, f, atomicLong, z);
            } else if (lx0Var2 != null) {
                if (this.f12194.isfFmpegConcatRequiredForAudio() || m8452(linkedList, 0, true, z)) {
                    if (!this.f12194.isfFmpegConcatRequiredForAudio()) {
                        this.f12194.setfFmpegConcatRequiredForAudio(true);
                        this.f12197.m7396().execSQL("update downloads set ffmpeg_concat_required_audio = 1 where tag = ?", new Object[]{this.f12194.getUUID()});
                        this.f12179.m10267(this.f12194.isfFmpegConcatRequired(), this.f12194.isfFmpegConcatRequiredForAudio(), this.f12194.isfFmpegConcatRequiredForVideo());
                    }
                    m8455(linkedList, 0, arrayList3, arrayList2, 0.0f, atomicLong, z);
                } else {
                    m8454(linkedList, 0, lx0Var2, arrayList3, 0.0f, atomicLong, z);
                    arrayList3 = arrayList3;
                }
            } else if (lx0Var != null) {
                if (this.f12194.isfFmpegConcatRequiredForVideo() || m8452(linkedList, 0, false, z)) {
                    if (!this.f12194.isfFmpegConcatRequiredForVideo()) {
                        this.f12194.setfFmpegConcatRequiredForVideo(true);
                        this.f12197.m7396().execSQL("update downloads set ffmpeg_concat_required_video = 1 where tag = ?", new Object[]{this.f12194.getUUID()});
                        this.f12179.m10267(this.f12194.isfFmpegConcatRequired(), this.f12194.isfFmpegConcatRequiredForAudio(), this.f12194.isfFmpegConcatRequiredForVideo());
                    }
                    m8455(linkedList, 0, arrayList3, arrayList, 0.0f, atomicLong, z);
                } else {
                    m8454(linkedList, 0, lx0Var, arrayList3, 0.0f, atomicLong, z);
                    arrayList3 = arrayList3;
                }
            }
            m8466(100.0f, this.f12190);
            return arrayList3;
        } catch (Throwable th) {
            DownloadInfo downloadInfo2 = this.f12194;
            this.f12190 = 154;
            downloadInfo2.setState(154);
            d43.m4408(lx0Var);
            d43.m4408(lx0Var2);
            HashSet hashSet = new HashSet();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                hashSet.add(d43.m4616(this.f12194, (ThreadInfo) it.next()));
            }
            Iterator it2 = d43.m4388(arrayList, arrayList2).iterator();
            while (it2.hasNext()) {
                lx0 lx0Var3 = (lx0) it2.next();
                if (!hashSet.contains(lx0Var3)) {
                    d43.m4408(lx0Var3);
                }
            }
            throw th;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m8419() {
        if (!this.f12214.get() && !this.f12217.f8319) {
            return false;
        }
        if (this.f12208.get()) {
            d43.m4405(m8430(), this.f12194, this.f12182);
            this.f12197.m7375(this.f12191);
        } else {
            m8444();
        }
        return true;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8420(ArrayList arrayList, long j, int i2, int i3) {
        long j2;
        long j3;
        long j4 = i2;
        long j5 = (j / j4) - j4;
        long j6 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i2 - 1) {
                j3 = j - 1;
                j2 = j - j6;
            } else {
                j2 = j5 + i4;
                j3 = (j6 + j2) - 1;
            }
            long j7 = j2;
            long j8 = j3;
            ThreadInfo threadInfo = new ThreadInfo(arrayList.size(), this.f12191, j6, j8, j7);
            threadInfo.f1796 = i3;
            arrayList.add(threadInfo);
            j6 = j8 + 1;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m8421(String str, String str2, boolean z) {
        if (!this.f12214.get() && !this.f12217.f8319) {
            return false;
        }
        if (z) {
            d43.m4405(m8430(), this.f12194.clone(true).setDir(str).setName(str2), this.f12182);
        }
        return m8419();
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final boolean m8422(lx0 lx0Var) {
        return lx0Var.m7014() || m8428(lx0Var) != null;
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final boolean m8423() {
        return this.f12194.isAudioVideo() && (this.f12190 == 152 || this.f12190 == 153 || (this.f12190 == 158 && this.f12218.get()));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:1|(2:3|(13:382|(4:384|(1:386)|387|(1:393))|394|(1:396)(1:440)|397|(1:399)|400|(1:406)|407|(1:409)(2:437|(1:439))|(1:411)(2:429|(2:434|(1:436))(1:433))|412|(21:414|415|11|(1:381)(1:15)|16|(1:380)(1:22)|23|(1:25e)|46|(1:48)|(2:50|(2:51|(1:58)(2:53|(2:55|56)(1:57))))(0)|59|(17:61|(6:64|(1:66)(1:79)|67|(4:73|(1:75)(1:78)|76|77)(1:71)|72|62)|80|81|(1:83)(1:227)|84|(7:86|(2:88|(7:90|(1:92)(1:136)|93|(3:95|(4:97|(4:100|(3:102|103|104)(1:106)|105|98)|107|108)|112)(2:113|(4:129|(1:131)(1:134)|132|133)(2:116|(6:121|(2:124|122)|125|126|127|111)(1:120)))|109|110|111))|137|112|109|110|111)|138|139|(7:4df|214|(2:217|215)|218|219|(2:222|220)|223)|143|(2:144|(1:146)(1:147))|148|(6:151|(1:153)(1:161)|154|(2:156|157)(2:159|160)|158|149)|162|163|(1:165)(2:203|(1:205)(1:206)))(9:228|(11:258|(1:(13:308|(1:310)(1:366)|311|(5:313|(2:316|314)|317|318|(2:331|(2:333|(1:341)(2:336|(1:340))))(1:322))|342|81b|357|168|169|170|(3:172|(4:175|(2:177|178)(1:180)|179|173)|181)(2:184|(3:186|(4:189|(2:191|192)(1:194)|193|187)|195)(3:196|(3:199|200|197)|201))|182|183)(1:263))(2:367|(3:369|(4:372|(3:374|375|376)(1:378)|377|370)|379))|264|(2:267|265)|268|(5:275|(3:278|(2:291|(4:296|286|287|288)(4:297|298|299|288))(2:280|(4:285|286|287|288)(2:289|288))|276)|301|302|(2:304|(1:306))(1:307))(1:274)|169|170|(0)(0)|182|183)(6:233|234|235|(2:237|(1:239)(9:240|(1:242)(1:254)|243|(2:246|244)|247|248|(2:251|249)|252|253))|256|(0)(0))|167|168|169|170|(0)(0)|182|183)|166|167|168|169|170|(0)(0)|182|183)(3:416|(2:417|(3:419|(2:421|422)(2:424|425)|423)(1:426))|427))(24:7|(1:9)|10|11|(1:13)|381|16|(0)|380|23|(1:25e)|46|(0)|(0)(0)|59|(0)(0)|166|167|168|169|170|(0)(0)|182|183))(1:441)|428|415|11|(0)|381|16|(0)|380|23|(0)|46|(0)|(0)(0)|59|(0)(0)|166|167|168|169|170|(0)(0)|182|183|(1:(0))) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0986 A[Catch: all -> 0x0a0b, TryCatch #4 {all -> 0x0a0b, blocks: (B:170:0x097a, B:172:0x0986, B:173:0x0990, B:175:0x0998, B:179:0x099f, B:184:0x09b1, B:186:0x09bd, B:187:0x09c7, B:189:0x09cf, B:193:0x09d6, B:196:0x09e8, B:197:0x09f7, B:199:0x09fd), top: B:169:0x097a }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x09b1 A[Catch: all -> 0x0a0b, TryCatch #4 {all -> 0x0a0b, blocks: (B:170:0x097a, B:172:0x0986, B:173:0x0990, B:175:0x0998, B:179:0x099f, B:184:0x09b1, B:186:0x09bd, B:187:0x09c7, B:189:0x09cf, B:193:0x09d6, B:196:0x09e8, B:197:0x09f7, B:199:0x09fd), top: B:169:0x097a }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0219 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0256 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x025f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02d4  */
    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m8424(long j, boolean z, ArrayList arrayList, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, AtomicInteger atomicInteger, boolean z2) {
        boolean z3;
        qc0 qc0Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        List<ThreadInfo> list;
        boolean z4;
        boolean z5;
        qc0 qc0Var2;
        boolean z6;
        boolean z7;
        boolean z8;
        qc0 qc0Var3;
        int i2;
        LinkedList linkedList;
        fn1 fn1Var;
        boolean z9;
        long j2;
        DownloadInfo m7707;
        DownloadInfo downloadInfo;
        qc0 qc0Var4;
        ArrayList arrayList4;
        int[] iArr;
        long j3;
        int i3;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int i4;
        long j4;
        long j5;
        rd0 rd0Var = this.f12177;
        DownloadInfo downloadInfo2 = this.f12194;
        LinkedList m7402 = this.f12197.m7402(this.f12191);
        if (m7402.isEmpty()) {
            AtomicInteger atomicInteger2 = new AtomicInteger(-1);
            atomicBoolean2.set(false);
            if (arrayList != null && arrayList.size() > 0) {
                m8426(atomicInteger2, d43.m4429(((ThreadInfo) arrayList.get(0)).m2650(), ((ThreadInfo) arrayList.get(0)).m2646()), z2);
                if (atomicInteger2.get() > 0) {
                    atomicInteger.set(atomicInteger2.get());
                }
                z3 = true;
                qc0Var = this;
                list = arrayList;
                if (list.size() > 0) {
                }
                z4 = false;
                if (atomicBoolean2.get()) {
                }
                z5 = z3;
                qc0Var2 = qc0Var;
                if (!atomicBoolean2.get()) {
                    synchronized (this) {
                    }
                }
                if (atomicInteger.get() <= 0) {
                }
                if (z6) {
                }
                qc0Var2.f12194.setM3u8EncryptedStream(qc0Var2.f12200).setM3u8(qc0Var2.f12201);
                qc0Var2.f12192.clear();
                qc0Var2.f12193.clear();
                qc0Var2.O.m10254();
                if (!qc0Var2.f12194.isAudioVideo()) {
                }
                z7 = z6;
                z8 = z7;
                i2 = 0;
                if (qc0Var3.f12194.getM3u8Threadnum() <= atomicInteger.get()) {
                }
                return z8;
            }
            boolean m8426 = m8426(atomicInteger2, null, z2);
            if (downloadInfo2.isAudioVideo()) {
                AtomicInteger atomicInteger3 = new AtomicInteger(-1);
                if (m8426(atomicInteger3, downloadInfo2.getAudioUri(), z2)) {
                    m8426 = true;
                }
                if (atomicInteger3.get() > 0 && (atomicInteger2.get() <= 0 || atomicInteger3.get() < atomicInteger2.get())) {
                    atomicInteger2.set(atomicInteger3.get());
                }
            }
            long threadnum = ((DownloadInfo) rd0Var.f12875).getThreadnum() > 0 ? ((DownloadInfo) rd0Var.f12875).getThreadnum() : 10L;
            long j6 = d43.f4072;
            if (threadnum > j6) {
                threadnum = j6;
            }
            atomicInteger.set((int) threadnum);
            if (!m8426 && ((DownloadInfo) rd0Var.f12875).isAdvanceDownloadMethod() && j >= 33554432) {
                threadnum <<= 1;
            }
            long ceil = (long) Math.ceil(j / 2097152.0d);
            int i5 = (ceil > 1L ? 1 : (ceil == 1L ? 0 : -1));
            if (i5 <= 0) {
                atomicInteger.set(1);
                i4 = i5;
            } else {
                i4 = i5;
                if (atomicInteger.get() > ceil) {
                    atomicInteger.set((int) ceil);
                }
            }
            if (i4 <= 0) {
                threadnum = 1;
            } else if (atomicInteger2.get() > 0 && atomicInteger2.get() < Math.min(ceil, threadnum)) {
                threadnum = atomicInteger2.get();
            } else if (threadnum > ceil) {
                threadnum = ceil;
            }
            int i6 = (int) threadnum;
            downloadInfo2.setThreadCount(i6);
            if (downloadInfo2.isAudioVideo()) {
                long avTypeLength = downloadInfo2.getAvTypeLength(2);
                long avTypeLength2 = downloadInfo2.getAvTypeLength(1);
                int max = Math.max(2, i6);
                int m8435 = m8435(2, max, avTypeLength);
                int max2 = Math.max(1, Math.min(max - Math.max(1, Math.min((int) Math.round((avTypeLength * max) / Math.max(1L, avTypeLength + avTypeLength2)), m8435)), m8435(1, max, avTypeLength2)));
                int max3 = Math.max(1, Math.min(max - max2, m8435));
                arrayList3 = new ArrayList(max3 + max2);
                qc0Var = this;
                z3 = true;
                qc0Var.m8420(arrayList3, avTypeLength, max3, 2);
                qc0Var.m8420(arrayList3, avTypeLength2, max2, 1);
                atomicInteger.set(Math.max(2, atomicInteger.get()));
                downloadInfo2.setThreadCount(arrayList3.size());
                list = arrayList3;
                if (list.size() > 0 || d43.m4749(((ThreadInfo) list.get(0)).m2646())) {
                    z4 = false;
                }
                if (!atomicBoolean2.get() || z4 || z || qc0Var.f12194.isAudioVideo()) {
                    z5 = z3;
                    qc0Var2 = qc0Var;
                } else {
                    list.clear();
                    qc0Var2 = this;
                    z6 = z4;
                    z5 = z3;
                    list.add(new ThreadInfo(0, qc0Var.f12191, 0L, j, j));
                    atomicInteger.set(z5 ? 1 : 0);
                    qc0Var2.f12194.setThreadCount(z5 ? 1 : 0);
                }
                if (!atomicBoolean2.get() && (arrayList == null || arrayList.size() == 0)) {
                    synchronized (this) {
                        if (!qc0Var2.f12196) {
                            mz mzVar = qc0Var2.f12197;
                            String uuid = qc0Var2.f12194.getUUID();
                            synchronized (mzVar) {
                                ((om2) mzVar.f9939).m7725(uuid, list);
                            }
                        }
                    }
                }
                if (atomicInteger.get() <= 0) {
                    atomicInteger.set(qc0Var2.f12194.getThreadnum());
                }
                if (z6) {
                    qc0Var2.f12201 = z5;
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (!d43.m4749(((ThreadInfo) it.next()).m2653())) {
                            qc0Var2.f12200 = z5;
                            break;
                        }
                    }
                }
                qc0Var2.f12194.setM3u8EncryptedStream(qc0Var2.f12200).setM3u8(qc0Var2.f12201);
                qc0Var2.f12192.clear();
                qc0Var2.f12193.clear();
                qc0Var2.O.m10254();
                if (!qc0Var2.f12194.isAudioVideo()) {
                    if (z6 || !z || j > 0) {
                        z7 = z6;
                        if (z7) {
                            z8 = z7;
                            qc0Var3 = qc0Var2;
                            if (!z) {
                                for (ThreadInfo threadInfo : list) {
                                    if (threadInfo.f1788 != threadInfo.f1787) {
                                        threadInfo.f1787 = 0L;
                                    }
                                }
                            }
                        } else {
                            if (!z || j <= 0) {
                                boolean z10 = qc0Var2.f12194.getResume() == Resume.YES;
                                LinkedList m74022 = qc0Var2.f12197.m7402(qc0Var2.f12191);
                                if (!m74022.isEmpty()) {
                                    Iterator it2 = m74022.iterator();
                                    long j7 = 0;
                                    while (it2.hasNext()) {
                                        j7 += ((ThreadInfo) it2.next()).f1787;
                                    }
                                    qc0Var2.f12194.setFinished(j7);
                                    if ((j > 0 && j7 >= j) || qc0Var2.f12194.isFinished() || (m74022.size() == 1 && ((ThreadInfo) m74022.get(0)).f1788 > 0 && ((ThreadInfo) m74022.get(0)).f1788 == ((ThreadInfo) m74022.get(0)).f1787)) {
                                        atomicBoolean.set(true);
                                        qc0Var2.m8441();
                                        qc0Var2.m8464();
                                    } else if (j7 > 0) {
                                        if (m74022.size() > 1 || z10) {
                                            qc0Var2.f12190 = R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
                                            qc0Var2.f12194.setState(qc0Var2.f12190);
                                            atomicBoolean.set(true);
                                            qc0Var2.m8446(true);
                                            yy yyVar = qc0Var2.f12179;
                                            q80 q80Var = new q80(qc0Var2.f12190, qc0Var2.m8430().getString(com.turbr00t.idm.R.string.connect_error));
                                            q80Var.f12083 = 509;
                                            yyVar.m10266(q80Var, qc0Var2.f12190, 15000);
                                            d43.m4340(qc0Var2.f12194.getUri());
                                        } else if (!qc0Var2.f12177.f12874 || !d43.m4567(qc0Var2.m8430()).f11152) {
                                            qc0Var2.f12190 = R.styleable.AppCompatTheme_tooltipFrameBackground;
                                            qc0Var2.f12194.setResume(false);
                                            qc0Var2.f12194.setState(qc0Var2.f12190);
                                            atomicBoolean.set(true);
                                            qc0Var2.m8446(true);
                                            qc0Var2.f12179.m10266(new q80(qc0Var2.f12190, qc0Var2.m8430().getString(com.turbr00t.idm.R.string.resume_not_supported_server)), qc0Var2.f12190, 0);
                                        }
                                    }
                                }
                                qc0Var2.f12194.setFinished(0L);
                                qc0Var2.f12194.setResume(false);
                                qc0Var2.f12194.setThreadnum(1, false);
                                qc0Var2.m8457();
                                z8 = z7;
                                ThreadInfo threadInfo2 = new ThreadInfo(0, qc0Var2.f12191, 0L, j, j);
                                synchronized (this) {
                                    try {
                                        if (!qc0Var2.f12196) {
                                            mz mzVar2 = qc0Var2.f12197;
                                            synchronized (mzVar2) {
                                                ((om2) mzVar2.f9939).m7718(threadInfo2);
                                            }
                                        }
                                    } finally {
                                        th = th;
                                        qc0 qc0Var5 = qc0Var2;
                                        while (true) {
                                            try {
                                                break;
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        }
                                    }
                                }
                                LinkedList linkedList2 = qc0Var2.f12192;
                                qc0Var3 = qc0Var2;
                                if2 if2Var = new if2(qc0Var2.m8430(), qc0Var2.f12194, 1, threadInfo2, qc0Var2.f12197, qc0Var3, ((DownloadInfo) qc0Var2.f12177.f12875).getUserAgent());
                                if2Var.f7246 = z8;
                                linkedList2.add(if2Var);
                                i2 = 0;
                                if (qc0Var3.f12194.getM3u8Threadnum() <= atomicInteger.get()) {
                                    int m8401 = m8401(atomicInteger.get());
                                    int i7 = i2;
                                    int i8 = i7;
                                    while (i7 < qc0Var3.f12194.getM3u8Threadnum()) {
                                        if (i8 >= atomicInteger.get()) {
                                            i8 = i2;
                                        }
                                        ((pa0) qc0Var3.f12192.get(i7)).mo5411(i8 * m8401);
                                        i8++;
                                        i7++;
                                    }
                                } else if (qc0Var3.f12192.size() > atomicInteger.get()) {
                                    int m84012 = m8401(atomicInteger.get());
                                    int i9 = i2;
                                    int i10 = i9;
                                    while (i9 < qc0Var3.f12192.size()) {
                                        if (i10 >= atomicInteger.get()) {
                                            i10 = i2;
                                        }
                                        ((pa0) qc0Var3.f12192.get(i9)).mo5411(i10 * m84012);
                                        i10++;
                                        i9++;
                                    }
                                } else {
                                    int m84013 = m8401(atomicInteger.get());
                                    Iterator it3 = qc0Var3.f12192.iterator();
                                    int i11 = i2;
                                    while (it3.hasNext()) {
                                        ((pa0) it3.next()).mo5411(i11 * m84013);
                                        i11++;
                                    }
                                }
                                return z8;
                            }
                            z8 = z7;
                            qc0Var3 = qc0Var2;
                        }
                        Iterator it4 = list.iterator();
                        long j8 = 0;
                        while (it4.hasNext()) {
                            j8 += ((ThreadInfo) it4.next()).f1787;
                        }
                        if (z8 || !atomicBoolean2.get() || j == qc0Var3.f12194.getLength()) {
                            i2 = 0;
                            qc0Var3.f12194.setResume(z);
                            qc0Var3.f12194.setThreadnum(atomicInteger.get(), false);
                            qc0Var3.f12194.setFinished(j8);
                            for (ThreadInfo threadInfo3 : list) {
                                long j9 = threadInfo3.f1788;
                                if (z8) {
                                    if (j9 <= 0 || threadInfo3.f1787 < j9) {
                                        linkedList = qc0Var3.f12192;
                                        fn1Var = new fn1(qc0Var3.m8430(), qc0Var3.f12194, list.size(), threadInfo3, qc0Var3.f12197, qc0Var3, ((DownloadInfo) qc0Var3.f12177.f12875).getUserAgent());
                                        fn1Var.f5686 = z8;
                                        linkedList.add(fn1Var);
                                    } else {
                                        qc0Var3.f12193.put(Integer.valueOf(threadInfo3.f1790), Long.valueOf(threadInfo3.f1788));
                                    }
                                } else if (j9 <= 0 || threadInfo3.f1787 < j9) {
                                    linkedList = qc0Var3.f12192;
                                    fn1Var = new fn1(qc0Var3.m8430(), qc0Var3.f12194, list.size(), threadInfo3, qc0Var3.f12197, qc0Var3, ((DownloadInfo) qc0Var3.f12177.f12875).getUserAgent());
                                    fn1Var.f5686 = z8;
                                    linkedList.add(fn1Var);
                                }
                            }
                            if (qc0Var3.f12192.size() == 0) {
                                atomicBoolean.set(true);
                                if (!z8) {
                                    qc0Var3.m8441();
                                    qc0Var3.m8464();
                                }
                            } else {
                                qc0Var3.m8457();
                            }
                        } else {
                            qc0Var3.f12190 = R.styleable.AppCompatTheme_tooltipForegroundColor;
                            qc0Var3.f12194.setState(qc0Var3.f12190);
                            atomicBoolean.set(true);
                            qc0Var3.m8446(true);
                            i2 = 0;
                            qc0Var3.f12179.m10266(new q80(qc0Var3.f12190, qc0Var3.m8430().getString(com.turbr00t.idm.R.string.wrong_filesize_from_server)), qc0Var3.f12190, 0);
                        }
                        if (qc0Var3.f12194.getM3u8Threadnum() <= atomicInteger.get()) {
                        }
                        return z8;
                    }
                    mz mzVar3 = qc0Var2.f12197;
                    String str = qc0Var2.f12191;
                    om2 om2Var = (om2) mzVar3.f9939;
                    om2Var.getClass();
                    try {
                        m7707 = om2Var.m7707(str, null, null);
                    } catch (Throwable unused) {
                    }
                    if (m7707 != null) {
                        z9 = m7707.isFinished();
                        if (z9) {
                            LinkedList<ThreadInfo> m74023 = qc0Var2.f12197.m7402(qc0Var2.f12191);
                            if (m74023.isEmpty()) {
                                j2 = j;
                                m74023.add(new ThreadInfo(0, qc0Var2.f12191, 0L, j2, j));
                            } else {
                                j2 = j;
                                atomicBoolean2.set(true);
                            }
                            Iterator it5 = m74023.iterator();
                            long j10 = 0;
                            while (it5.hasNext()) {
                                j10 += ((ThreadInfo) it5.next()).f1787;
                            }
                            qc0Var2.f12194.setResume(z);
                            qc0Var2.f12194.setThreadnum(atomicInteger.get(), false);
                            qc0Var2.f12194.setFinished(j10);
                            qc0Var2.f12194.setLength(j2);
                            for (ThreadInfo threadInfo4 : m74023) {
                                LinkedList linkedList3 = qc0Var2.f12192;
                                fn1 fn1Var2 = new fn1(qc0Var2.m8430(), qc0Var2.f12194, m74023.size(), threadInfo4, qc0Var2.f12197, qc0Var2, ((DownloadInfo) qc0Var2.f12177.f12875).getUserAgent());
                                fn1Var2.f5686 = z6;
                                linkedList3.add(fn1Var2);
                            }
                            z7 = z6;
                            qc0Var2.m8457();
                        } else {
                            atomicBoolean.set(true);
                            qc0Var2.m8441();
                            qc0Var2.m8464();
                        }
                    }
                    z9 = false;
                    if (z9) {
                    }
                    z8 = z7;
                    i2 = 0;
                    if (qc0Var3.f12194.getM3u8Threadnum() <= atomicInteger.get()) {
                    }
                    return z8;
                }
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                long[] jArr = new long[3];
                long[] jArr2 = new long[3];
                int[] iArr2 = new int[3];
                qc0Var2.f12222.clear();
                qc0Var2.f12220.clear();
                long j11 = 0;
                for (ThreadInfo threadInfo5 : list) {
                    int i12 = threadInfo5.f1796 == z5 ? z5 : 2;
                    long j12 = threadInfo5.f1787;
                    j11 += j12;
                    boolean z11 = z5;
                    jArr[i12] = jArr[i12] + threadInfo5.f1788;
                    jArr2[i12] = jArr2[i12] + j12;
                    iArr2[i12] = iArr2[i12] + 1;
                    qc0Var2.f12222.put(Integer.valueOf(threadInfo5.f1790), Integer.valueOf(i12));
                    qc0Var2.f12220.put(Integer.valueOf(threadInfo5.f1790), Long.valueOf(threadInfo5.f1787));
                    long j13 = threadInfo5.f1788;
                    if (j13 <= 0 || threadInfo5.f1787 < j13) {
                        (i12 == z11 ? arrayList8 : arrayList7).add(threadInfo5);
                    }
                    z5 = true;
                }
                long j14 = 0;
                boolean z12 = qc0Var2.f12194.getResume() == Resume.YES;
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                qc0Var2.f12216 = d43.m4567(qc0Var2.m8430()).f11152;
                int i13 = 2;
                int[] iArr3 = {2, 1};
                long j15 = j11;
                int i14 = 0;
                while (i14 < i13) {
                    int i15 = iArr3[i14];
                    if (!qc0Var2.f12194.isAvTypeAcceptRanges(i15)) {
                        long j16 = jArr2[i15];
                        if (j16 < jArr[i15]) {
                            if (i15 != 1) {
                                arrayList6 = arrayList7;
                            }
                            if (j16 <= j14) {
                                iArr = iArr2;
                                if (iArr[i15] > 1) {
                                    ArrayList<ThreadInfo> arrayList11 = arrayList6;
                                    ThreadInfo threadInfo6 = (ThreadInfo) arrayList11.get(0);
                                    i3 = i14;
                                    arrayList5 = arrayList8;
                                    threadInfo6.f1793 = j14;
                                    long j17 = jArr[i15];
                                    j3 = j15;
                                    threadInfo6.f1792 = j17 - 1;
                                    threadInfo6.f1788 = j17;
                                    for (ThreadInfo threadInfo7 : arrayList11) {
                                        if (threadInfo7 != threadInfo6) {
                                            list.remove(threadInfo7);
                                            qc0Var2.f12222.remove(Integer.valueOf(threadInfo7.f1790));
                                            qc0Var2.f12220.remove(Integer.valueOf(threadInfo7.f1790));
                                            arrayList9.add(Integer.valueOf(threadInfo7.f1790));
                                        }
                                    }
                                    arrayList11.clear();
                                    arrayList11.add(threadInfo6);
                                    iArr[i15] = 1;
                                }
                                j3 = j15;
                                i3 = i14;
                            } else {
                                iArr = iArr2;
                                j3 = j15;
                                i3 = i14;
                                arrayList5 = arrayList8;
                                ArrayList arrayList12 = arrayList6;
                                if (iArr[i15] > 1 || z12) {
                                    qc0Var2.f12190 = R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
                                    qc0Var2.f12194.setState(qc0Var2.f12190);
                                    atomicBoolean.set(true);
                                    qc0Var2.m8446(true);
                                    yy yyVar2 = qc0Var2.f12179;
                                    q80 q80Var2 = new q80(qc0Var2.f12190, qc0Var2.m8430().getString(com.turbr00t.idm.R.string.connect_error));
                                    q80Var2.f12083 = 509;
                                    yyVar2.m10266(q80Var2, qc0Var2.f12190, 15000);
                                    DownloadInfo downloadInfo3 = qc0Var2.f12194;
                                    d43.m4340(i15 == 1 ? downloadInfo3.getAudioUri() : downloadInfo3.getUri());
                                    return false;
                                }
                                if (!qc0Var2.f12177.f12874 || qc0Var2.f12216) {
                                    j15 = j3;
                                    for (Iterator it6 = arrayList12.iterator(); it6.hasNext(); it6 = it6) {
                                        ThreadInfo threadInfo8 = (ThreadInfo) it6.next();
                                        j15 -= threadInfo8.f1787;
                                        threadInfo8.f1787 = 0L;
                                        qc0Var2.f12220.put(Integer.valueOf(threadInfo8.f1790), 0L);
                                        arrayList10.add(Integer.valueOf(threadInfo8.f1790));
                                    }
                                    jArr2[i15] = 0;
                                    arrayList8 = arrayList5;
                                    i14 = i3 + 1;
                                    iArr2 = iArr;
                                    i13 = 2;
                                    j14 = 0;
                                } else {
                                    qc0Var2.f12223[i15] = true;
                                    arrayList12.clear();
                                }
                            }
                            j15 = j3;
                            arrayList8 = arrayList5;
                            i14 = i3 + 1;
                            iArr2 = iArr;
                            i13 = 2;
                            j14 = 0;
                        }
                    }
                    iArr = iArr2;
                    j3 = j15;
                    i3 = i14;
                    j15 = j3;
                    arrayList8 = arrayList5;
                    i14 = i3 + 1;
                    iArr2 = iArr;
                    i13 = 2;
                    j14 = 0;
                }
                long j18 = j15;
                ArrayList arrayList13 = arrayList8;
                if (!arrayList9.isEmpty() || !arrayList10.isEmpty()) {
                    synchronized (this) {
                        if (!qc0Var2.f12196) {
                            qc0Var2.f12197.m7412(qc0Var2.f12194.getUUID(), list);
                        }
                    }
                    qc0Var2.f12194.setThreadCount(list.size());
                    Iterator it7 = arrayList9.iterator();
                    while (it7.hasNext()) {
                        qc0Var2.f12187.remove((Integer) it7.next());
                    }
                    Iterator it8 = arrayList10.iterator();
                    while (it8.hasNext()) {
                        qc0Var2.f12187.put((Integer) it8.next(), Float.valueOf(0.0f));
                    }
                }
                int[] iArr4 = {2, 1};
                int i16 = 0;
                while (true) {
                    downloadInfo = qc0Var2.f12194;
                    if (i16 >= 2) {
                        break;
                    }
                    int i17 = iArr4[i16];
                    downloadInfo.setAvTypeLength(i17, jArr[i17]);
                    qc0Var2.f12194.setAvTypeFinished(i17, jArr2[i17]);
                    i16++;
                }
                downloadInfo.setResume(z);
                qc0Var2.f12194.setThreadnum(atomicInteger.get(), false);
                qc0Var2.f12194.setFinished(j18);
                int i18 = 0;
                while (i18 < Math.max(arrayList7.size(), arrayList13.size())) {
                    if (i18 < arrayList7.size()) {
                        LinkedList linkedList4 = qc0Var2.f12192;
                        qc0Var4 = qc0Var2;
                        fn1 fn1Var3 = new fn1(qc0Var2.m8430(), qc0Var2.f12194, list.size(), (ThreadInfo) arrayList7.get(i18), qc0Var2.f12197, qc0Var4, ((DownloadInfo) qc0Var2.f12177.f12875).getUserAgent());
                        fn1Var3.f5686 = false;
                        linkedList4.add(fn1Var3);
                    } else {
                        qc0Var4 = qc0Var2;
                    }
                    if (i18 < arrayList13.size()) {
                        LinkedList linkedList5 = qc0Var4.f12192;
                        arrayList4 = arrayList13;
                        fn1 fn1Var4 = new fn1(qc0Var4.m8430(), qc0Var4.f12194, list.size(), (ThreadInfo) arrayList4.get(i18), qc0Var4.f12197, qc0Var4, ((DownloadInfo) qc0Var4.f12177.f12875).getUserAgent());
                        qc0Var2 = qc0Var4;
                        fn1Var4.f5686 = false;
                        linkedList5.add(fn1Var4);
                    } else {
                        arrayList4 = arrayList13;
                        qc0Var2 = qc0Var4;
                    }
                    i18++;
                    arrayList13 = arrayList4;
                }
                q80 m8436 = qc0Var2.m8436();
                if (m8436 != null) {
                    qc0Var2.f12190 = m8436.f12082;
                    qc0Var2.f12194.setState(qc0Var2.f12190);
                    atomicBoolean.set(true);
                    qc0Var2.m8446(true);
                    qc0Var2.f12179.m10266(m8436, qc0Var2.f12190, 0);
                } else if (qc0Var2.f12192.size() == 0) {
                    atomicBoolean.set(true);
                } else {
                    qc0Var2.m8457();
                }
                z7 = z6;
                z8 = z7;
                i2 = 0;
                if (qc0Var3.f12194.getM3u8Threadnum() <= atomicInteger.get()) {
                }
                return z8;
            }
            qc0Var = this;
            z3 = true;
            long j19 = (j / threadnum) - threadnum;
            int i19 = 0;
            long j20 = 0;
            while (true) {
                long j21 = i19;
                if (j21 >= threadnum) {
                    break;
                }
                if (j21 == threadnum - 1) {
                    j5 = j - 1;
                    j4 = j - j20;
                } else {
                    j4 = j19 + j21;
                    j5 = (j20 + j4) - 1;
                }
                long j22 = j5;
                int i20 = i19;
                m7402.add(new ThreadInfo(i20, qc0Var.f12191, j20, j22, j4));
                j20 = j22 + 1;
                i19 = i20 + 1;
            }
            arrayList2 = m7402;
        } else {
            z3 = true;
            qc0Var = this;
            arrayList2 = m7402;
            atomicInteger.set(downloadInfo2.getThreadnum());
            atomicBoolean2.set(true);
        }
        arrayList3 = arrayList2;
        list = arrayList3;
        if (list.size() > 0) {
        }
        z4 = false;
        if (atomicBoolean2.get()) {
        }
        z5 = z3;
        qc0Var2 = qc0Var;
        if (!atomicBoolean2.get()) {
        }
        if (atomicInteger.get() <= 0) {
        }
        if (z6) {
        }
        qc0Var2.f12194.setM3u8EncryptedStream(qc0Var2.f12200).setM3u8(qc0Var2.f12201);
        qc0Var2.f12192.clear();
        qc0Var2.f12193.clear();
        qc0Var2.O.m10254();
        if (!qc0Var2.f12194.isAudioVideo()) {
        }
        z7 = z6;
        z8 = z7;
        i2 = 0;
        if (qc0Var3.f12194.getM3u8Threadnum() <= atomicInteger.get()) {
        }
        return z8;
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final long m8425(int i2) {
        if (this.f12201 || this.f12200) {
            return 0L;
        }
        long j = 0;
        for (Map.Entry entry : this.f12193.entrySet()) {
            if (((Integer) entry.getKey()).intValue() < i2 && ((Long) entry.getValue()).longValue() > 0) {
                j += ((Long) entry.getValue()).longValue();
            }
        }
        for (pa0 pa0Var : this.f12192) {
            if (pa0Var.mo5405() < i2 && pa0Var.mo5407() > 0) {
                j = pa0Var.mo5407() + j;
            }
        }
        return j;
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final boolean m8426(AtomicInteger atomicInteger, String str, boolean z) {
        try {
            if (z) {
                atomicInteger.set(1);
            } else {
                boolean isEmpty = TextUtils.isEmpty(str);
                DownloadInfo downloadInfo = this.f12194;
                if (isEmpty) {
                    str = downloadInfo.getUri();
                }
                String m4508 = d43.m4508(str);
                if (!d43.m4700(m4508, atomicInteger)) {
                    HashSet hashSet = new HashSet(3);
                    hashSet.add(m4508);
                    hashSet.add(d43.m4508(downloadInfo.getReferer()));
                    hashSet.add(d43.m4508(downloadInfo.getRefererOriginal()));
                    boolean z2 = !TextUtils.isEmpty(m4508) && d43.m4703(m4508, atomicInteger);
                    Iterator it = hashSet.iterator();
                    boolean z3 = false;
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (!TextUtils.isEmpty(str2)) {
                            if (z2 || (!m4508.equals(str2) && d43.m4703(str2, atomicInteger))) {
                                if (atomicInteger.get() < 8 && d43.m4751(hashSet)) {
                                    atomicInteger.set(8);
                                }
                            } else if (ok1.m7674(str2)) {
                                z3 = true;
                            }
                        }
                    }
                    if (z3) {
                        atomicInteger.set(10);
                    } else {
                        if (d43.f4141.size() > 0) {
                            return false;
                        }
                        if (!m4508.equals("googleusercontent.com") && !m4508.endsWith(".googleusercontent.com") && !m4508.equals("drive.google.com") && !m4508.endsWith(".drive.google.com") && !m4508.equals("googleapis.com") && !m4508.endsWith(".googleapis.com") && !m4508.equals("docs.google.com") && !m4508.endsWith(".docs.google.com")) {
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

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final boolean m8427(int i2) {
        Future future;
        q80 q80Var;
        boolean isAudioVideo = this.f12194.isAudioVideo();
        LinkedList<pa0> linkedList = this.f12192;
        if (!isAudioVideo && (!this.f12201 || i2 != 121 || ((q80Var = this.f12185) != null && q80Var.f12082 != 121))) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                if (((pa0) it.next()).f11606.get() == 104) {
                    return false;
                }
            }
            return true;
        }
        for (pa0 pa0Var : linkedList) {
            boolean isAudioVideo2 = pa0Var.f11593.isAudioVideo();
            AtomicInteger atomicInteger = pa0Var.f11606;
            if (isAudioVideo2) {
                int i3 = atomicInteger.get();
                if (pa0Var.f11604.get() != 0) {
                    continue;
                } else if (i3 != 0 && i3 != 104) {
                }
            } else if (atomicInteger.get() != 104) {
                try {
                    if (atomicInteger.get() == 0 && (future = pa0Var.f11599) != null && !future.isCancelled()) {
                    }
                } catch (Throwable unused) {
                    continue;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0145, code lost:
    
        if (r5 == null) goto L51;
     */
    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lx0 m8428(lx0 lx0Var) {
        lx0 lx0Var2;
        Iterator it;
        lx0 lx0Var3;
        lx0 lx0Var4;
        Iterator it2;
        Iterator it3;
        String str = lx0Var.f9191.getName() + ".";
        StringBuilder sb = new StringBuilder();
        File file = lx0Var.f9191;
        sb.append(file.getName());
        sb.append(".mp4");
        String sb2 = sb.toString();
        lx0 lx0Var5 = new lx0(file.getParentFile());
        lx0 lx0Var6 = null;
        try {
            it3 = lx0Var5.m7032(null).iterator();
            lx0Var2 = null;
        } catch (Exception unused) {
        }
        while (it3.hasNext()) {
            lx0 lx0Var7 = (lx0) it3.next();
            if (lx0Var7.f9191.getName().startsWith(str) && !lx0Var7.f9191.getName().equals(sb2) && lx0Var7.m7034() > 0) {
                if (lx0Var2 != null) {
                    lx0Var2 = null;
                    break;
                }
                lx0Var2 = lx0Var7;
            }
        }
        if (lx0Var2 == null) {
            String m4642 = d43.m4642(m8430(), false);
            String str2 = this.f12194.getUUID() + "_ofile_a.";
            if (!TextUtils.isEmpty(m4642)) {
                StringBuilder m5294 = f30.m5294(m4642, "/Android/data/");
                m5294.append(m8430().getPackageName());
                m5294.append("/cache/.tmp");
                try {
                    it2 = new lx0(m5294.toString()).m7032(null).iterator();
                    lx0Var4 = null;
                } catch (Exception unused2) {
                }
                while (it2.hasNext()) {
                    lx0 lx0Var8 = (lx0) it2.next();
                    if (lx0Var8.f9191.getName().startsWith(str2) && lx0Var8.m7034() > 0) {
                        if (lx0Var4 != null) {
                            lx0Var4 = null;
                            break;
                        }
                        lx0Var4 = lx0Var8;
                    }
                }
                if (lx0Var4 != null) {
                    return lx0Var4;
                }
            }
            String m46422 = d43.m4642(m8430(), true);
            if (!TextUtils.isEmpty(m46422)) {
                StringBuilder m52942 = f30.m5294(m46422, "/Android/data/");
                m52942.append(m8430().getPackageName());
                m52942.append("/cache/.tmp");
                try {
                    it = new lx0(m52942.toString()).m7032(null).iterator();
                    lx0Var3 = null;
                } catch (Exception unused3) {
                }
                while (it.hasNext()) {
                    lx0 lx0Var9 = (lx0) it.next();
                    if (lx0Var9.f9191.getName().startsWith(str2) && lx0Var9.m7034() > 0) {
                        if (lx0Var3 != null) {
                            lx0Var2 = null;
                            break;
                        }
                        lx0Var3 = lx0Var9;
                    }
                }
                lx0Var2 = lx0Var3;
            }
            try {
                Iterator it4 = new lx0(m8430().getCacheDir().getAbsolutePath() + "/.tmp").m7032(null).iterator();
                lx0 lx0Var10 = null;
                while (true) {
                    if (!it4.hasNext()) {
                        lx0Var6 = lx0Var10;
                        break;
                    }
                    lx0 lx0Var11 = (lx0) it4.next();
                    if (lx0Var11.f9191.getName().startsWith(str2) && lx0Var11.m7034() > 0) {
                        if (lx0Var10 != null) {
                            break;
                        }
                        lx0Var10 = lx0Var11;
                    }
                }
            } catch (Exception unused4) {
            }
            lx0Var2 = lx0Var6;
        }
        return lx0Var2;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final lx0 m8429(lx0 lx0Var) {
        lx0 lx0Var2 = new lx0(lx0Var.f9191.getAbsolutePath() + ".mp4");
        if (lx0Var2.m7014() && lx0Var2.m7021(false) > 0) {
            return lx0Var2;
        }
        String m4642 = d43.m4642(m8430(), false);
        boolean isEmpty = TextUtils.isEmpty(m4642);
        DownloadInfo downloadInfo = this.f12194;
        if (!isEmpty) {
            StringBuilder m5294 = f30.m5294(m4642, "/Android/data/");
            m5294.append(m8430().getPackageName());
            m5294.append("/cache/.tmp");
            lx0 lx0Var3 = new lx0(m5294.toString(), downloadInfo.getUUID() + "_ofile_v.mp4");
            if (lx0Var3.m7014() && lx0Var3.m7021(false) > 0) {
                return lx0Var3;
            }
        }
        String m46422 = d43.m4642(m8430(), true);
        if (!TextUtils.isEmpty(m46422)) {
            StringBuilder m52942 = f30.m5294(m46422, "/Android/data/");
            m52942.append(m8430().getPackageName());
            m52942.append("/cache/.tmp");
            lx0 lx0Var4 = new lx0(m52942.toString(), downloadInfo.getUUID() + "_ofile_v.mp4");
            if (lx0Var4.m7014() && lx0Var4.m7021(false) > 0) {
                return lx0Var4;
            }
        }
        lx0 lx0Var5 = new lx0(m8430().getCacheDir().getAbsolutePath() + "/.tmp", downloadInfo.getUUID() + "_ofile_v.mp4");
        if (!lx0Var5.m7014() || lx0Var5.m7021(false) <= 0) {
            return null;
        }
        return lx0Var5;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final Context m8430() {
        WeakReference weakReference = this.f12176;
        return weakReference.get() == null ? d43.f4112 : (Context) weakReference.get();
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final ArrayList m8431(LinkedList linkedList, ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2) {
        int i2;
        ArrayList arrayList3 = new ArrayList(linkedList.size());
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ThreadInfo threadInfo = (ThreadInfo) it.next();
            DownloadInfo downloadInfo = this.f12194;
            lx0 m4616 = d43.m4616(downloadInfo, threadInfo);
            if (!z2 || m4616.m7014()) {
                arrayList3.add(m4616);
                if (downloadInfo.isfFmpegConcatRequired()) {
                    int i3 = threadInfo.f1796;
                    if (i3 == 2) {
                        arrayList.add(d43.m4496(downloadInfo, threadInfo));
                    } else if (i3 == 1) {
                        arrayList2.add(d43.m4496(downloadInfo, threadInfo));
                    }
                } else {
                    if (downloadInfo.isfFmpegConcatRequiredForVideo() && ((i2 = threadInfo.f1796) == 2 || (i2 == 0 && !z))) {
                        arrayList.add(d43.m4496(downloadInfo, threadInfo));
                    }
                    if (downloadInfo.isfFmpegConcatRequiredForAudio()) {
                        int i4 = threadInfo.f1796;
                        if (i4 != 1) {
                            if (i4 == 0 && z) {
                            }
                        }
                        arrayList2.add(d43.m4496(downloadInfo, threadInfo));
                    }
                }
            }
        }
        return arrayList3;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final synchronized int m8432() {
        int i2;
        if (this.f12188 == 0) {
            this.f12188 = System.currentTimeMillis();
            return 0;
        }
        int downLimitScheduler = this.f12194.getDownLimitScheduler();
        long j = downLimitScheduler << 9;
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - this.f12188;
        int i3 = downLimitScheduler > 24 ? downLimitScheduler <= 48 ? 80 : downLimitScheduler <= 64 ? 60 : downLimitScheduler <= 96 ? 48 : downLimitScheduler <= 128 ? 36 : downLimitScheduler <= 256 ? 16 : downLimitScheduler <= 512 ? 8 : downLimitScheduler <= 1024 ? 4 : downLimitScheduler <= 1536 ? 2 : 1 : 96;
        if (j2 < 500) {
            long downloadInCurrentSession = (this.f12181 - this.f12194.getDownloadInCurrentSession()) + j;
            if (downloadInCurrentSession <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                i2 = (int) (downloadInCurrentSession / i3);
                return i2;
            }
        } else {
            this.f12181 = this.f12194.getDownloadInCurrentSession();
            this.f12188 = currentTimeMillis;
        }
        i2 = 8192 / i3;
        return i2;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final q61 m8433(long j, String str, String str2) {
        q61 m7018;
        if (this.f12194.isM3u8()) {
            new lx0(str).m7027();
            q61 m70182 = new lx0(str, str2).m7018(m8430());
            m70182.m8355(j);
            return m70182;
        }
        synchronized (this) {
            new lx0(str).m7027();
            m7018 = new lx0(str, str2).m7018(m8430());
            m7018.m8355(j);
        }
        return m7018;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0118, code lost:
    
        if (r15.m7014() == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0061, code lost:
    
        if (r2.m7021(false) != 0) goto L13;
     */
    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lx0 m8434(lx0 lx0Var, lx0 lx0Var2) {
        lx0 lx0Var3;
        String m4642 = d43.m4642(m8430(), false);
        boolean isEmpty = TextUtils.isEmpty(m4642);
        DownloadInfo downloadInfo = this.f12194;
        lx0 lx0Var4 = null;
        if (!isEmpty) {
            StringBuilder m5294 = f30.m5294(m4642, "/Android/data/");
            m5294.append(m8430().getPackageName());
            m5294.append("/cache/.tmp");
            String sb = m5294.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(downloadInfo.getUUID());
            sb2.append("_ofile");
            sb2.append(lx0Var != null ? ".mp4" : downloadInfo.getFileExtension());
            lx0Var3 = new lx0(sb, sb2.toString());
            if (lx0Var3.m7014()) {
            }
        }
        lx0Var3 = null;
        if (lx0Var3 == null) {
            String m46422 = d43.m4642(m8430(), true);
            if (!TextUtils.isEmpty(m46422)) {
                StringBuilder m52942 = f30.m5294(m46422, "/Android/data/");
                m52942.append(m8430().getPackageName());
                m52942.append("/cache/.tmp");
                String sb3 = m52942.toString();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(downloadInfo.getUUID());
                sb4.append("_ofile");
                sb4.append(lx0Var != null ? ".mp4" : downloadInfo.getFileExtension());
                lx0Var3 = new lx0(sb3, sb4.toString());
                if (!lx0Var3.m7014() || lx0Var3.m7021(false) == 0) {
                    lx0Var3 = null;
                }
            }
        }
        if (lx0Var3 == null) {
            String str = m8430().getCacheDir().getAbsolutePath() + "/.tmp";
            StringBuilder sb5 = new StringBuilder();
            sb5.append(downloadInfo.getUUID());
            sb5.append("_ofile");
            sb5.append(lx0Var == null ? downloadInfo.getFileExtension() : ".mp4");
            lx0 lx0Var5 = new lx0(str, sb5.toString());
            if (lx0Var5.m7014() && lx0Var5.m7021(false) != 0) {
                lx0Var4 = lx0Var5;
            }
        } else {
            lx0Var4 = lx0Var3;
        }
        if (lx0Var4 == null) {
            if (lx0Var2 != null) {
                if (lx0Var == null) {
                }
            }
            lx0Var2 = lx0Var4;
            return (lx0Var == null || !lx0Var.m7014()) ? lx0Var2 : lx0Var;
        }
        return lx0Var4;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final int m8435(int i2, int i3, long j) {
        if (this.f12194.isAvTypeAcceptRanges(i2)) {
            return (int) Math.max(1L, Math.min(i3 - 1, (long) Math.ceil(j / 2097152.0d)));
        }
        return 1;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final q80 m8436() {
        q80 q80Var = null;
        if (!this.f12194.isAudioVideo() || this.f12216) {
            return null;
        }
        Iterator it = this.f12192.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            boolean[] zArr = this.f12223;
            if (!hasNext) {
                int[] iArr = {1, 2};
                for (int i2 = 0; i2 < 2; i2++) {
                    int i3 = iArr[i2];
                    if (zArr[i3]) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(m8430().getString(i3 == 1 ? com.turbr00t.idm.R.string.av_audio_link : com.turbr00t.idm.R.string.av_video_link));
                        sb.append(": ");
                        String sb2 = sb.toString();
                        q80 q80Var2 = this.f12224[i3];
                        if (q80Var2 != null) {
                            int i4 = q80Var2.f12082;
                            if (!d43.m4305(i4)) {
                                StringBuilder m10436 = zw1.m10436(sb2);
                                m10436.append(d43.m4429(q80Var2.f12081, q80Var2.getMessage()));
                                q80 q80Var3 = new q80(i4, m10436.toString(), q80Var2);
                                q80Var3.f12083 = q80Var2.f12083;
                                return q80Var3;
                            }
                        }
                        if (q80Var == null) {
                            StringBuilder m104362 = zw1.m10436(sb2);
                            m104362.append(m8430().getString(com.turbr00t.idm.R.string.resume_not_supported_server));
                            q80Var = new q80(R.styleable.AppCompatTheme_tooltipFrameBackground, m104362.toString());
                        }
                    }
                }
                return q80Var;
            }
            pa0 pa0Var = (pa0) it.next();
            Integer num = (Integer) this.f12222.get(Integer.valueOf(pa0Var.mo5405()));
            if (num != null && !zArr[num.intValue()] && pa0Var.f11606.get() != 105) {
                return null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (r8.f12213.compareAndSet(false, true) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        m8461();
        r0 = r8.f12209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        monitor-enter(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        r3 = r8.f12214.get();
        r4 = r8.f12183.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (r3 != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (r4 == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        r7 = 157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        r8.f12190 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        r7 = 106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        monitor-exit(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
    
        if (r3 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
    
        m8444();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        if (r4 == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        r8.f12184 = false;
        r8.f12225 = false;
        r8.f12194.setState(r8.f12190);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        if (r8.f12192.size() <= 4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006e, code lost:
    
        if (r8.f12194.getThreadCountUser() <= 4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r8.f12194.setThreadCountUser(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0075, code lost:
    
        m8446(true);
        r0 = r8.f12179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007c, code lost:
    
        if (r8.f12185 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007e, code lost:
    
        r1 = new java.lang.Exception(r8.f12185);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0096, code lost:
    
        r0.m10266(r1, r8.f12190, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0086, code lost:
    
        r1 = new i.q80(157, m8430().getString(com.turbr00t.idm.R.string.access_denied_resume_later));
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009c, code lost:
    
        r8.f12184 = false;
        r8.f12225 = false;
        r8.f12194.setState(r8.f12190);
        m8446(true);
        r0 = r8.f12179;
        ((i.na0) r0.f17017).f10153 = 106;
        r0.m10256();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Exception] */
    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m8437() {
        if (!this.f12196) {
            Iterator it = this.f12192.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((pa0) it.next()).f11606.get() == 104) {
                    break;
                }
            }
        }
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public final synchronized void m8438(int i2, long j, long j2, long j3, long j4, long j5) {
        Integer num;
        this.f12221.set(true);
        if (this.f12194.isAudioVideo() && (num = (Integer) this.f12222.get(Integer.valueOf(i2))) != null) {
            Long l = (Long) this.f12220.put(Integer.valueOf(i2), Long.valueOf(j));
            this.f12194.addAvTypeFinished(num.intValue(), j - (l != null ? l.longValue() : 0L));
        }
        if (this.f12194.getLength() > 0) {
            this.f12187.put(Integer.valueOf(i2), Float.valueOf(j2 > 0 ? j >= j2 ? 1.0f : (float) (j / j2) : 0.0f));
        }
        long currentTimeMillis = System.currentTimeMillis();
        m8460(currentTimeMillis);
        if (this.f12201) {
            if (this.f12194.getTotalPartsCount() > 0) {
                if (this.f12198 == 0) {
                    this.f12198 = currentTimeMillis;
                    this.f12199 = this.f12194.getTotalPartsFinishedUpToDate();
                } else {
                    int totalPartsFinishedUpToDate = this.f12194.getTotalPartsFinishedUpToDate();
                    int i3 = totalPartsFinishedUpToDate - this.f12199;
                    int totalPartsCount = this.f12194.getTotalPartsCount() - totalPartsFinishedUpToDate;
                    long j6 = currentTimeMillis - this.f12198;
                    if (i3 > 0 && j6 > 0) {
                        this.f12194.setM3u8Eta((totalPartsCount * j6) / i3);
                    }
                }
            }
            this.f12194.setM3u8Eta(-1L);
        }
        DownloadInfo downloadInfo = this.f12194;
        downloadInfo.setDownloadInCurrentSession(downloadInfo.getDownloadInCurrentSession() + j5);
        synchronized (this.f12180) {
            try {
                this.f12180.put(Integer.valueOf(i2), Long.valueOf(j));
            } finally {
            }
        }
        this.f12179.m10260(j3, j4, this.f12187, this.f12194.getActiveTimeRaw(), this.f12194.getM3u8Eta());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0269 A[Catch: all -> 0x02eb, TryCatch #6 {all -> 0x02eb, blocks: (B:120:0x0261, B:122:0x0269, B:124:0x027f, B:126:0x028b, B:127:0x02a6, B:129:0x02b6, B:131:0x02bc, B:133:0x0290, B:135:0x0296, B:137:0x02a2), top: B:119:0x0261 }] */
    /* JADX WARN: Type inference failed for: r2v32, types: [i.q80, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r3v0, types: [i.q80, java.lang.Exception] */
    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8439() {
        int i2;
        lx0 lx0Var;
        lx0 lx0Var2;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        lx0 lx0Var3;
        float f;
        int i3;
        Map.Entry m10274;
        pa0 pa0Var;
        int indexOf;
        if (this.f12201) {
            yy yyVar = this.f12179;
            int totalPartsFinished = this.f12194.getTotalPartsFinished();
            ((na0) yyVar.f17017).f10153 = 104;
            ((na0) yyVar.f17017).f10156 = totalPartsFinished;
            yyVar.m10256();
        }
        if (m8410()) {
            return;
        }
        int i4 = -1;
        try {
            if (this.O.m10272() > 0 && (m10274 = this.O.m10274()) != null && (indexOf = this.f12192.indexOf((pa0Var = (pa0) m10274.getValue()))) != -1) {
                pa0 mo5406 = pa0Var.mo5406();
                this.f12192.set(indexOf, mo5406);
                if (m8459(mo5406)) {
                    return;
                }
                m8410();
                return;
            }
        } catch (Throwable th) {
            this.f12185 = new Exception(th);
        }
        q80 m8436 = m8436();
        Iterator it = this.f12192.iterator();
        while (true) {
            int i5 = 0;
            lx0 lx0Var4 = null;
            if (it.hasNext()) {
                if (((pa0) it.next()).f11606.get() != 105) {
                    break;
                }
            } else if (m8436 == null) {
                if (this.f12201) {
                    m8407(new mc0(this, 3));
                    return;
                }
                if (this.f12194.isAudioVideo()) {
                    m8456(0);
                    return;
                }
                Map<String, String> additionalFieldsMap = this.f12194.getAdditionalFieldsMap();
                if (additionalFieldsMap != null && additionalFieldsMap.size() > 0 && (!TextUtils.isEmpty(additionalFieldsMap.get("key")) || !TextUtils.isEmpty(additionalFieldsMap.get("iv")))) {
                    try {
                        m8417(additionalFieldsMap);
                    } catch (q80 e) {
                        if (m8419()) {
                            return;
                        }
                        this.f12184 = false;
                        this.f12225 = false;
                        this.f12190 = e.f12082;
                        this.f12194.setState(this.f12190);
                        m8446(true);
                        this.f12179.m10266(e, this.f12190, 0);
                        return;
                    }
                } else if (!this.f12194.isM3u8() && d43.m4339(this.f12194.getContentEncoding(), "gzip", "deflate")) {
                    try {
                        lx0Var = new lx0(this.f12194.getDir(), this.f12194.getName());
                        try {
                            String dir = this.f12194.getDir();
                            m8430();
                            lx0Var2 = new lx0(dir, d43.m4506(this.f12194, false));
                            try {
                                hy hyVar = new hy(lx0Var.m7012());
                                if ("gzip".equalsIgnoreCase(this.f12194.getContentEncoding())) {
                                    try {
                                        inputStream = new GZIPInputStream(hyVar);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        inputStream = null;
                                        i2 = i5;
                                        fileOutputStream = lx0Var4;
                                        lx0Var4 = lx0Var2;
                                        try {
                                            th.printStackTrace();
                                            d43.m4408(lx0Var4);
                                            if (lx0Var != null) {
                                            }
                                            m8441();
                                            m8464();
                                            return;
                                        } finally {
                                            d43.m4387(inputStream);
                                            d43.m4387(fileOutputStream);
                                        }
                                    }
                                } else {
                                    inputStream = new InflaterInputStream(hyVar, new Inflater(true));
                                }
                                try {
                                    FileOutputStream m7025 = lx0Var2.m7025(null);
                                    try {
                                        byte[] bArr = new byte[8192];
                                        long m7021 = lx0Var.m7021(false);
                                        long j = 0;
                                        while (true) {
                                            int read = inputStream.read(bArr);
                                            if (read == i4) {
                                                break;
                                            }
                                            m7025.write(bArr, i5, read);
                                            long currentTimeMillis = System.currentTimeMillis();
                                            if (currentTimeMillis - j >= 1000) {
                                                if (m7021 > 0) {
                                                    lx0Var3 = lx0Var;
                                                    try {
                                                        f = (float) ((hyVar.f6913 * 100) / m7021);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        i2 = i5;
                                                        lx0Var4 = lx0Var2;
                                                        fileOutputStream = m7025;
                                                        lx0Var = lx0Var3;
                                                        th.printStackTrace();
                                                        d43.m4408(lx0Var4);
                                                        if (lx0Var != null) {
                                                        }
                                                        m8441();
                                                        m8464();
                                                        return;
                                                    }
                                                } else {
                                                    lx0Var3 = lx0Var;
                                                    f = 0.0f;
                                                }
                                                yy yyVar2 = this.f12179;
                                                if (f > 100.0f) {
                                                    f = 100.0f;
                                                }
                                                i2 = i5;
                                                try {
                                                    ((na0) yyVar2.f17017).f10153 = 160;
                                                    ((na0) yyVar2.f17017).f10154 = f > 100.0f ? 100.0f : f;
                                                    ((ym) yyVar2.f17018).mo5759(f);
                                                    j = currentTimeMillis;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    lx0Var4 = lx0Var2;
                                                    fileOutputStream = m7025;
                                                    lx0Var = lx0Var3;
                                                    th.printStackTrace();
                                                    d43.m4408(lx0Var4);
                                                    if (lx0Var != null) {
                                                    }
                                                    m8441();
                                                    m8464();
                                                    return;
                                                }
                                            } else {
                                                lx0Var3 = lx0Var;
                                                i2 = i5;
                                            }
                                            lx0Var = lx0Var3;
                                            i5 = i2;
                                            i4 = -1;
                                            lx0Var4 = null;
                                        }
                                        m8398(m7025);
                                        try {
                                            lx0Var.m7000();
                                            if (!lx0Var2.m7037(lx0Var.f9191.getName())) {
                                                String dir2 = this.f12194.getDir();
                                                String name = this.f12194.getName();
                                                this.f12194.setDir(lx0Var2.f9191.getParent());
                                                this.f12194.setName(lx0Var2.f9191.getName());
                                                try {
                                                    this.f12197.m7419(this.f12194);
                                                    d43.m4220(dir2, name, true);
                                                    this.f12179.m10258(this.f12194.getType(), this.f12194.getDir(), this.f12194.getName());
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    i2 = i5;
                                                    fileOutputStream = lx0Var4;
                                                    th.printStackTrace();
                                                    d43.m4408(lx0Var4);
                                                    if (lx0Var != null) {
                                                    }
                                                    m8441();
                                                    m8464();
                                                    return;
                                                }
                                            }
                                            d43.m4387(inputStream);
                                        } catch (Throwable th6) {
                                            th = th6;
                                            i2 = i5;
                                            fileOutputStream = lx0Var4;
                                            lx0Var4 = lx0Var2;
                                            th.printStackTrace();
                                            d43.m4408(lx0Var4);
                                            if (lx0Var != null) {
                                            }
                                            m8441();
                                            m8464();
                                            return;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        lx0Var3 = lx0Var;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    i2 = 0;
                                    lx0Var4 = lx0Var2;
                                    fileOutputStream = null;
                                    th.printStackTrace();
                                    d43.m4408(lx0Var4);
                                    if (lx0Var != null) {
                                        String contentEncoding = this.f12194.getContentEncoding();
                                        String name2 = lx0Var.f9191.getName();
                                        if ("gzip".equalsIgnoreCase(contentEncoding)) {
                                            if (!name2.toLowerCase(Locale.ROOT).endsWith(".gz")) {
                                                name2 = name2.concat(".gz");
                                            }
                                        } else if ("deflate".equalsIgnoreCase(contentEncoding) && !name2.toLowerCase(Locale.ROOT).endsWith(".zip")) {
                                            name2 = name2.concat(".zip");
                                        }
                                        CharSequence[] charSequenceArr = new CharSequence[1];
                                        charSequenceArr[i2] = lx0Var.f9191.getName();
                                        if (!d43.m4339(name2, charSequenceArr) && lx0Var.m7037(name2)) {
                                            this.f12194.setName(name2);
                                            this.f12194.setType(1);
                                            this.f12197.m7419(this.f12194);
                                            this.f12179.m10258(this.f12194.getType(), this.f12194.getDir(), this.f12194.getName());
                                        }
                                    }
                                    m8441();
                                    m8464();
                                    return;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                i2 = 0;
                                lx0Var = lx0Var;
                                inputStream = null;
                                lx0Var4 = lx0Var2;
                                fileOutputStream = null;
                                th.printStackTrace();
                                d43.m4408(lx0Var4);
                                if (lx0Var != null) {
                                }
                                m8441();
                                m8464();
                                return;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            i2 = 0;
                            lx0Var = lx0Var;
                            lx0Var2 = null;
                            inputStream = null;
                            lx0Var4 = lx0Var2;
                            fileOutputStream = null;
                            th.printStackTrace();
                            d43.m4408(lx0Var4);
                            if (lx0Var != null) {
                            }
                            m8441();
                            m8464();
                            return;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        i2 = 0;
                        lx0Var = null;
                    }
                }
                m8441();
                m8464();
                return;
            }
        }
        if (m8427(0)) {
            if (this.f12185 == null && m8436 == null) {
                return;
            }
            this.f12184 = false;
            this.f12225 = false;
            if (m8436 != null) {
                this.f12185 = m8436;
            } else if (!d43.m4263(this.f12194.getUri(), this.f12194.getReferer()) && !d43.m4726(this.f12185.f12082)) {
                i3 = R.styleable.AppCompatTheme_textAppearanceSearchResultTitle;
                this.f12190 = i3;
                this.f12194.setState(this.f12190);
                m8446(true);
                this.f12179.m10266(new Exception(this.f12185), this.f12190, 0);
                this.f12185 = null;
            }
            i3 = this.f12185.f12082;
            this.f12190 = i3;
            this.f12194.setState(this.f12190);
            m8446(true);
            this.f12179.m10266(new Exception(this.f12185), this.f12190, 0);
            this.f12185 = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:170:0x0039, code lost:
    
        if (i.d43.m4726(r10.f12082) != false) goto L24;
     */
    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8440(q80 q80Var, int i2, pa0 pa0Var) {
        int i3;
        pa0 pa0Var2;
        if (!pa0Var.m8160(new HashSet())) {
            synchronized (this.f12204) {
                m8409(pa0Var.mo5405());
            }
        }
        if (this.f12196 || m8410()) {
            return;
        }
        if (q80Var.f12083 == 416) {
            this.f12186 = true;
        }
        if (i2 != 157) {
        }
        for (int size = this.f12192.size() - 1; size >= 0; size--) {
            try {
                pa0 pa0Var3 = (pa0) this.f12192.get(size);
                AtomicInteger atomicInteger = pa0Var3.f11604;
                if (atomicInteger.get() != 106 && atomicInteger.get() != 107 && pa0Var3.f11606.get() == 0 && pa0Var3.f11603 == null) {
                    atomicInteger.set(100);
                    xm xmVar = pa0Var3.f11602;
                    if (xmVar != null) {
                        try {
                            xmVar.cancel();
                        } catch (Throwable unused) {
                        }
                        pa0Var3.f11602 = null;
                    }
                    Future future = pa0Var3.f11599;
                    if (future != null) {
                        try {
                            future.cancel(true);
                        } catch (Throwable unused2) {
                        }
                        pa0Var3.f11599 = null;
                    }
                }
            } catch (Throwable unused3) {
            }
        }
        if (i2 == 157) {
            this.f12185 = q80Var;
            this.f12183.set(true);
            m8462(false);
            m8410();
            return;
        }
        Integer num = this.f12194.isAudioVideo() ? (Integer) this.f12222.get(Integer.valueOf(pa0Var.mo5405())) : null;
        if (num != null && !this.f12194.isAvTypeAcceptRanges(num.intValue()) && this.f12194.getAvTypeFinished(num.intValue()) > 0) {
            this.f12223[num.intValue()] = true;
            this.f12224[num.intValue()] = q80Var;
        }
        boolean m8427 = m8427(q80Var.f12082);
        if (m8427 && !this.f12184) {
            this.f12184 = true;
            m8461();
            q80 m8436 = m8436();
            if (m8436 != null) {
                i2 = m8436.f12082;
                q80Var = m8436;
            }
            this.f12190 = i2;
            this.f12194.setState(this.f12190);
            if (!this.f12194.isM3u8() && !this.f12194.isAudioVideo() && this.f12192.size() > 1 && this.f12186 && !this.f12194.hasStarted() && this.f12194.getFinished() <= 0) {
                this.f12194.resetDynamicData(false, false);
                this.f12194.setThreadnum(1, false).setAcceptRanges(false).setResume(false).setUseDBResume(true);
                yy yyVar = this.f12179;
                ((na0) yyVar.f17017).f10153 = 143;
                na0 na0Var = (na0) yyVar.f17017;
                na0Var.f10135 = 1;
                na0Var.f10150 = false;
                yyVar.m10256();
                mz mzVar = this.f12197;
                String uuid = this.f12194.getUUID();
                synchronized (mzVar) {
                    om2 om2Var = (om2) mzVar.f9939;
                    om2Var.getClass();
                    try {
                        ((cz) om2Var.f10826).getWritableDatabase().execSQL("delete from threads where upper(tag) = ?", new Object[]{uuid.toUpperCase(Locale.ROOT)});
                    } catch (Exception unused4) {
                    }
                }
            }
            m8446(true);
            this.f12179.m10266(q80Var, i2, 0);
            return;
        }
        if (m8410()) {
            return;
        }
        if (m8427 || (i3 = q80Var.f12083) == 416 || i3 == 429 || i3 == 509 || !d43.m4305(q80Var.f12082) || d43.m4750(this.f12194.getUri(), this.f12194.getReferer(), this.f12194.getRefererOriginal()) || d43.m4263(this.f12194.getUri(), this.f12194.getReferer()) || !this.f12194.isWifiOk(m8430()) || this.f12201 || !(num == null || this.f12194.isAvTypeAcceptRanges(num.intValue()))) {
            if (this.f12185 == null || !d43.m4726(q80Var.f12082)) {
                this.f12185 = q80Var;
                return;
            }
            return;
        }
        if (pa0Var.O()) {
            try {
                if (this.f12194.isAudioVideo()) {
                    int indexOf = this.f12192.indexOf(pa0Var);
                    pa0Var2 = pa0Var.mo5406();
                    pa0Var2.mo5411(pa0Var.mo5403());
                    this.f12192.set(indexOf, pa0Var2);
                } else {
                    pa0Var2 = pa0Var;
                }
            } catch (Throwable unused5) {
                pa0Var2 = pa0Var;
            }
            try {
                pa0Var2.mo5411(Math.max(pa0Var2.mo5403(), 3000));
                this.O.m10255(Integer.valueOf(pa0Var2.mo5405()));
                if (m8459(pa0Var2)) {
                    return;
                }
                m8410();
                return;
            } catch (Throwable unused6) {
                if (!this.f12194.isAudioVideo() || pa0Var2 == pa0Var) {
                    pa0Var = pa0Var2;
                } else {
                    LinkedList linkedList = this.f12192;
                    linkedList.set(linkedList.indexOf(pa0Var2), pa0Var);
                }
                if (this.O.m10251(Integer.valueOf(pa0Var.mo5405()))) {
                    return;
                }
                this.O.m10257(Integer.valueOf(pa0Var.mo5405()), pa0Var);
            }
        }
        if (this.O.m10251(Integer.valueOf(pa0Var.mo5405()))) {
            return;
        }
        this.O.m10257(Integer.valueOf(pa0Var.mo5405()), pa0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x02de, code lost:
    
        if (r10 == false) goto L126;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0317 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0331 A[Catch: all -> 0x03f4, TryCatch #7 {all -> 0x03f4, blocks: (B:70:0x02d4, B:75:0x02e0, B:78:0x02e8, B:79:0x02ec, B:81:0x02f8, B:86:0x031b, B:88:0x0321, B:89:0x0328, B:90:0x0329, B:92:0x0331, B:97:0x0348, B:99:0x034e, B:100:0x03e6, B:101:0x0359, B:103:0x0363, B:105:0x0377, B:106:0x037f, B:108:0x038f, B:110:0x039f, B:112:0x03af, B:114:0x03b3, B:116:0x03b7, B:117:0x03bf, B:120:0x03c7, B:121:0x03cd, B:122:0x03d5, B:123:0x03df), top: B:69:0x02d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03eb A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0348 A[Catch: all -> 0x03f4, TryCatch #7 {all -> 0x03f4, blocks: (B:70:0x02d4, B:75:0x02e0, B:78:0x02e8, B:79:0x02ec, B:81:0x02f8, B:86:0x031b, B:88:0x0321, B:89:0x0328, B:90:0x0329, B:92:0x0331, B:97:0x0348, B:99:0x034e, B:100:0x03e6, B:101:0x0359, B:103:0x0363, B:105:0x0377, B:106:0x037f, B:108:0x038f, B:110:0x039f, B:112:0x03af, B:114:0x03b3, B:116:0x03b7, B:117:0x03bf, B:120:0x03c7, B:121:0x03cd, B:122:0x03d5, B:123:0x03df), top: B:69:0x02d4 }] */
    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8441() {
        lx0 lx0Var;
        String str;
        lx0 lx0Var2;
        boolean z;
        String str2;
        boolean z2;
        String str3;
        boolean z3;
        String str4;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String str5;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        yy yyVar;
        q80 q80Var;
        String dir;
        String name;
        boolean z12;
        if (!this.f12194.isMoveFile() || this.f12194.isMoved()) {
            return;
        }
        String m7603 = d43.m4566(m8430()).m7603("idm_pref_move_files_download_finish_path", "");
        if (TextUtils.isEmpty(m7603) || m7603.equals(this.f12194.getDir())) {
            return;
        }
        lx0 lx0Var3 = new lx0(this.f12194.getDir(), this.f12194.getName());
        boolean m6966 = lx0.m6966(lx0Var3, new lx0(m7603));
        if (d43.m4566(m8430()).m7605("idm_pref_move_files_different_storage", true) && m6966) {
            return;
        }
        lx0 lx0Var4 = new lx0(d43.m4584(this.f12194.getDir(), m7603, d43.m4566(m8430()).m7605("idm_pref_move_file_disable_cataloguing", true)));
        if (lx0Var4.f9191.equals(lx0Var3.f9191.getParentFile()) || lx0Var4.f9191.equals(lx0Var3.f9191)) {
            return;
        }
        boolean isAudioVideo = this.f12194.isAudioVideo();
        try {
            DownloadInfo downloadInfo = this.f12194;
            this.f12190 = 158;
            downloadInfo.setState(158);
            this.f12197.m7427(this.f12190, this.f12194.getUUID());
            yy yyVar2 = this.f12179;
            ((na0) yyVar2.f17017).f10153 = 158;
            ((na0) yyVar2.f17017).f10154 = 0.0f;
            yyVar2.m10256();
            str = xm1.m9930(lx0Var4);
        } catch (Throwable th) {
            th = th;
            lx0Var = null;
            str = null;
        }
        if (!xm1.m9934(str)) {
            throw new IOException("Move destination is in use " + lx0Var4.f9191.getAbsolutePath());
        }
        try {
            lx0Var4.m7027();
            dir = this.f12194.getDir();
            name = this.f12194.getName();
            DownloadInfo downloadInfo2 = new DownloadInfo();
            downloadInfo2.setDir(lx0Var4.f9191.getAbsolutePath());
            downloadInfo2.setName(this.f12194.getName());
            m8430();
            downloadInfo2.setName(d43.m4506(downloadInfo2, false));
            lx0Var = new lx0(downloadInfo2.getName(), lx0Var4);
            try {
                str3 = xm1.m9930(lx0Var);
                str4 = xm1.m9930(lx0Var3);
            } catch (Throwable th2) {
                th = th2;
                lx0Var2 = lx0Var;
                z = false;
                str2 = null;
                z2 = false;
                str3 = null;
                str4 = str2;
                z7 = false;
                lx0Var = lx0Var2;
                z5 = z;
                z3 = z2;
                z6 = z7;
                z4 = false;
                z7 = z6;
                str5 = str4;
                z8 = false;
                z9 = z4;
                z10 = z3;
                z11 = z5;
                try {
                    th.printStackTrace();
                    if (z10) {
                    }
                    if (!isAudioVideo) {
                    }
                    if (d43.m4724(th)) {
                    }
                } finally {
                    if (str3 != null) {
                        xm1.m9931(str3, str5);
                    }
                    if (str != null) {
                        xm1.m9935(str);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            lx0Var = null;
        }
        if (!xm1.m9933(str3, str4)) {
            throw new IOException("Move destination is in use " + lx0Var.f9191.getAbsolutePath());
        }
        try {
        } catch (Throwable th4) {
            th = th4;
            lx0Var2 = lx0Var;
            str2 = str4;
            z = false;
            z2 = false;
        }
        if (lx0Var.m7014()) {
            throw new IOException("Move destination already exists " + lx0Var.f9191.getAbsolutePath());
        }
        try {
            if (isAudioVideo) {
                m8412(lx0Var3, lx0Var4, lx0Var);
                if (this.f12217.f8319) {
                    throw new Exception();
                }
                try {
                    mz mzVar = this.f12197;
                    String uuid = this.f12194.getUUID();
                    String absolutePath = lx0Var4.f9191.getAbsolutePath();
                    String name2 = lx0Var.f9191.getName();
                    synchronized (mzVar) {
                        ((om2) mzVar.f9939).m7716(uuid, absolutePath, name2);
                    }
                } catch (Throwable th5) {
                    th = th5;
                    z = true;
                    lx0Var2 = lx0Var;
                    str2 = str4;
                    z2 = true;
                    str4 = str2;
                    z7 = false;
                    lx0Var = lx0Var2;
                    z5 = z;
                    z3 = z2;
                    z6 = z7;
                    z4 = false;
                    z7 = z6;
                    str5 = str4;
                    z8 = false;
                    z9 = z4;
                    z10 = z3;
                    z11 = z5;
                    th.printStackTrace();
                    if (z10) {
                        if (isAudioVideo) {
                            if (z8) {
                            }
                            if (!lx0Var.equals(lx0Var4)) {
                                if (!z7) {
                                    d43.m4408(lx0Var);
                                } else if (!lx0Var.m7037(lx0Var3.f9191.getAbsolutePath())) {
                                    th = new IOException("Moved file retained at " + lx0Var.f9191.getAbsolutePath() + "; restore failed", th);
                                }
                            }
                        }
                    }
                    if (!isAudioVideo && !z8 && (z11 || this.f12217.f8319)) {
                        throw new IllegalStateException("Audio/video output move was not recorded", th);
                    }
                    if (d43.m4724(th)) {
                        this.f12179.m10259(new q80(159, m8430().getString(com.turbr00t.idm.R.string.file_too_large_for_location), th));
                    } else {
                        if (d43.m4658(th)) {
                            yyVar = this.f12179;
                            q80Var = new q80(R.styleable.AppCompatTheme_windowActionBarOverlay, th);
                        } else if (d43.m4749(th.getMessage())) {
                            yyVar = this.f12179;
                            q80Var = new q80(159, th);
                        } else {
                            String message = th.getMessage();
                            Locale locale = Locale.ROOT;
                            if (message.toLowerCase(locale).contains("permission denied")) {
                                yyVar = this.f12179;
                                q80Var = new q80(R.styleable.AppCompatTheme_windowActionModeOverlay, th);
                            } else if (th.getMessage().toLowerCase(locale).contains("read-only file system") || th.getMessage().toLowerCase(locale).contains("read only file system") || th.getMessage().toLowerCase(locale).contains("readonly file system")) {
                                yyVar = this.f12179;
                                q80Var = new q80(R.styleable.AppCompatTheme_windowFixedWidthMinor, th);
                            } else if ((th instanceof FileNotFoundException) || (th instanceof NullPointerException)) {
                                boolean m7005 = lx0Var.m7005();
                                yyVar = this.f12179;
                                q80Var = !m7005 ? new q80(R.styleable.AppCompatTheme_windowActionModeOverlay, th) : new q80(R.styleable.AppCompatTheme_windowFixedHeightMajor, th);
                            } else {
                                yyVar = this.f12179;
                                q80Var = new q80(159, th);
                            }
                        }
                        yyVar.m10259(q80Var);
                    }
                    if (str == null) {
                        return;
                    }
                }
                try {
                    this.f12194.setDir(lx0Var4.f9191.getAbsolutePath()).setName(lx0Var.f9191.getName()).setMoved(true);
                    lx0Var3.m7000();
                    z12 = false;
                    z7 = false;
                    z8 = true;
                    z11 = true;
                } catch (Throwable th6) {
                    th = th6;
                    str5 = str4;
                    z10 = true;
                    z9 = false;
                    z7 = false;
                    z8 = true;
                    z11 = true;
                    th.printStackTrace();
                    if (z10) {
                    }
                    if (!isAudioVideo) {
                    }
                    if (d43.m4724(th)) {
                    }
                }
            } else {
                boolean z13 = m6966 && lx0Var3.m7037(lx0Var.f9191.getAbsolutePath());
                if (!z13) {
                    try {
                        m8412(lx0Var3, lx0Var4, lx0Var);
                    } catch (Throwable th7) {
                        th = th7;
                        z7 = z13;
                        z = false;
                        z2 = true;
                        z5 = z;
                        z3 = z2;
                        z6 = z7;
                        z4 = false;
                        z7 = z6;
                        str5 = str4;
                        z8 = false;
                        z9 = z4;
                        z10 = z3;
                        z11 = z5;
                        th.printStackTrace();
                        if (z10) {
                        }
                        if (!isAudioVideo) {
                        }
                        if (d43.m4724(th)) {
                        }
                    }
                }
                try {
                    mz mzVar2 = this.f12197;
                    String uuid2 = this.f12194.getUUID();
                    String absolutePath2 = lx0Var4.f9191.getAbsolutePath();
                    String name3 = lx0Var.f9191.getName();
                    synchronized (mzVar2) {
                        z7 = z13;
                        try {
                            ((om2) mzVar2.f9939).m7716(uuid2, absolutePath2, name3);
                            try {
                            } catch (Throwable th8) {
                                th = th8;
                                z = false;
                                z5 = z;
                                z3 = z2;
                                z6 = z7;
                                z4 = false;
                                z7 = z6;
                                str5 = str4;
                                z8 = false;
                                z9 = z4;
                                z10 = z3;
                                z11 = z5;
                                th.printStackTrace();
                                if (z10) {
                                }
                                if (!isAudioVideo) {
                                }
                                if (d43.m4724(th)) {
                                }
                            }
                        } finally {
                            th = th;
                            z2 = true;
                            while (true) {
                                try {
                                    try {
                                        break;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        z = false;
                                        z5 = z;
                                        z3 = z2;
                                        z6 = z7;
                                        z4 = false;
                                        z7 = z6;
                                        str5 = str4;
                                        z8 = false;
                                        z9 = z4;
                                        z10 = z3;
                                        z11 = z5;
                                        th.printStackTrace();
                                        if (z10) {
                                        }
                                        if (!isAudioVideo) {
                                        }
                                        if (d43.m4724(th)) {
                                        }
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                }
                            }
                        }
                    }
                    try {
                        this.f12194.setDir(lx0Var4.f9191.getAbsolutePath());
                        this.f12194.setName(lx0Var.f9191.getName());
                        try {
                            this.f12194.setMoved(true);
                            if (!z7) {
                                try {
                                    lx0Var3.m7000();
                                } catch (Throwable th11) {
                                    th = th11;
                                    z6 = z7;
                                    z5 = false;
                                    z4 = true;
                                    z3 = true;
                                    z7 = z6;
                                    str5 = str4;
                                    z8 = false;
                                    z9 = z4;
                                    z10 = z3;
                                    z11 = z5;
                                    th.printStackTrace();
                                    if (z10) {
                                    }
                                    if (!isAudioVideo) {
                                    }
                                    if (d43.m4724(th)) {
                                    }
                                }
                            }
                            this.f12197.m7419(this.f12194);
                            z12 = true;
                            z8 = false;
                            z11 = false;
                        } catch (Throwable th12) {
                            th = th12;
                            z4 = true;
                            z3 = z4;
                            z6 = z7;
                            z5 = false;
                            z7 = z6;
                            str5 = str4;
                            z8 = false;
                            z9 = z4;
                            z10 = z3;
                            z11 = z5;
                            th.printStackTrace();
                            if (z10) {
                            }
                            if (!isAudioVideo) {
                            }
                            if (d43.m4724(th)) {
                            }
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        z4 = true;
                    }
                } catch (Throwable th14) {
                    th = th14;
                    z7 = z13;
                }
            }
            z10 = true;
            try {
                d43.m4220(dir, name, true);
                if (this.f12194.isM3u8()) {
                    m8415(dir);
                }
                yy yyVar3 = this.f12179;
                String dir2 = this.f12194.getDir();
                String name4 = this.f12194.getName();
                ((na0) yyVar3.f17017).f10153 = 158;
                na0 na0Var = (na0) yyVar3.f17017;
                na0Var.f10140 = dir2;
                na0Var.f10141 = name4;
                ((ym) yyVar3.f17018).mo5755(dir2, name4);
                if (str3 != null) {
                    xm1.m9931(str3, str4);
                }
                if (str == null) {
                }
            } catch (Throwable th15) {
                th = th15;
                z9 = z12;
                str5 = str4;
                th.printStackTrace();
                if (z10) {
                }
                if (!isAudioVideo) {
                }
                if (d43.m4724(th)) {
                }
            }
        } catch (Throwable th16) {
            th = th16;
            z = false;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.OutputStream] */
    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final void m8442(lx0 lx0Var, lx0 lx0Var2, AtomicLong atomicLong) {
        FileInputStream fileInputStream;
        ?? r5;
        double d;
        FileInputStream fileInputStream2 = null;
        try {
            if (lx0Var == null) {
                throw new FileNotFoundException();
            }
            if (lx0.m6995(lx0Var.f9191).equals(lx0.m6995(lx0Var2.f9191))) {
                HashMap hashMap = d43.O;
                return;
            }
            DownloadInfo downloadInfo = this.f12194;
            this.f12190 = 153;
            downloadInfo.setState(153);
            this.f12197.m7427(this.f12190, this.f12194.getUUID());
            FileInputStream m7012 = lx0Var.m7012();
            try {
                if (this.f12194.isAudioVideo()) {
                    FileOutputStream m7025 = lx0Var2.m7025(null);
                    r5 = m7025;
                    if (m7025 == null) {
                        throw new FileNotFoundException(lx0Var2.f9191.getAbsolutePath());
                    }
                } else {
                    r5 = lx0Var2.m7025(null);
                }
                try {
                    byte[] bArr = new byte[8192];
                    long m7021 = lx0Var.m7021(false);
                    m8466(0.0f, this.f12190);
                    int i2 = -1;
                    if (m7021 <= 0) {
                        while (true) {
                            int read = m7012.read(bArr);
                            if (read == -1) {
                                break;
                            } else {
                                r5.write(bArr, 0, read);
                            }
                        }
                    } else {
                        double d2 = 0.0d;
                        while (true) {
                            int read2 = m7012.read(bArr);
                            if (read2 == i2) {
                                break;
                            }
                            r5.write(bArr, 0, read2);
                            double d3 = d2 + read2;
                            if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                                atomicLong.set(System.currentTimeMillis());
                                d = d3;
                                m8466((float) ((100.0d * d3) / m7021), this.f12190);
                            } else {
                                d = d3;
                            }
                            d2 = d;
                            i2 = -1;
                        }
                    }
                    m8466(100.0f, this.f12190);
                    r5.flush();
                    d43.m4387(m7012);
                    r5.close();
                    lx0Var.m7000();
                    d43.m4387(m7012);
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = r5;
                    fileInputStream = fileInputStream2;
                    fileInputStream2 = m7012;
                    try {
                        DownloadInfo downloadInfo2 = this.f12194;
                        this.f12190 = 156;
                        downloadInfo2.setState(156);
                        d43.m4387(fileInputStream2);
                        d43.m4387(fileInputStream);
                        lx0Var2.m7000();
                        throw th;
                    } catch (Throwable th2) {
                        d43.m4387(fileInputStream2);
                        d43.m4387(fileInputStream);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:11|12|(1:14)(3:315|(2:317|(1:319)(1:320))(1:322)|321)|15|(2:18|16)|19|20|(1:22)|(3:273|274|(10:(1:311)(6:286|(1:288)(2:308|(1:310))|289|(2:291|(2:293|294))|307|294)|295|296|297|298|(3:300|301|302)|(3:80|81|(2:252|(6:254|(1:256)|257|(2:259|191)|97|(3:(1:100)(1:105)|101|(2:103|104))))(5:85|(6:87|(1:89)(1:106)|90|(1:92)|93|(1:95))(4:107|(1:251)(2:111|(2:113|(4:138|(1:140)(1:144)|141|(1:143))(5:119|(4:122|(2:128|129)(1:126)|127|120)|130|131|(1:137)))(2:145|(9:217|(1:250)(1:223)|(1:249)(1:229)|230|(2:(1:246)(1:248)|247)|(1:237)|(1:239)|240|(2:242|191))(2:149|(1:216)(17:152|153|(1:213)(1:157)|158|(1:160)(1:212)|161|(1:163)(1:211)|164|(2:167|165)|168|169|429|175|176|177|178|(2:183|(4:185|(1:187)|188|(2:190|191)))(1:182)))))|97|(0))|96|97|(0)))(1:36)|37|38|39))|24|(1:26)|80|81|(1:83)|252|(0)|37|38|39) */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x05e4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x05e5, code lost:
    
        r2 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x064e, code lost:
    
        r25.f12194.setDir(r11);
        r25.f12194.setName(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0660, code lost:
    
        r2 = i.d43.m4724(r0);
        r25.f12197.m7419(r25.f12194.setState(r25.f12190).setFlag(2, r2));
        m8446(false);
        r3 = r25.f12179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x067c, code lost:
    
        if (r2 != false) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x067e, code lost:
    
        r2 = new i.q80(r25.f12190, m8430().getString(com.turbr00t.idm.R.string.file_too_large_for_location), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0696, code lost:
    
        r10 = false;
        r3.m10266(r2, r25.f12190, 0);
        r25.f12185 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0691, code lost:
    
        r2 = new java.lang.Exception(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:254:0x059a A[Catch: all -> 0x05e4, TryCatch #4 {all -> 0x05e4, blocks: (B:97:0x05be, B:100:0x05c6, B:101:0x05d7, B:105:0x05d4, B:178:0x0459, B:180:0x0461, B:182:0x0469, B:183:0x0475, B:185:0x0495, B:187:0x049b, B:188:0x04a1, B:190:0x04ac, B:191:0x05bb, B:203:0x04c5, B:205:0x04cd, B:208:0x04da, B:209:0x04df, B:216:0x04e0, B:217:0x04f0, B:219:0x0504, B:221:0x050a, B:225:0x0515, B:227:0x051b, B:230:0x0524, B:232:0x052c, B:234:0x0534, B:237:0x054a, B:239:0x054f, B:240:0x0552, B:242:0x0558, B:247:0x0545, B:251:0x0565, B:252:0x0574, B:254:0x059a, B:256:0x05a0, B:257:0x05a6, B:259:0x05b0), top: B:81:0x0293 }] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x064e A[Catch: all -> 0x06a2, TryCatch #2 {all -> 0x06a2, blocks: (B:3:0x000f, B:5:0x0026, B:262:0x0649, B:264:0x064e, B:265:0x0658, B:267:0x0660, B:269:0x067e, B:270:0x0696, B:272:0x0691), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0660 A[Catch: all -> 0x06a2, TryCatch #2 {all -> 0x06a2, blocks: (B:3:0x000f, B:5:0x0026, B:262:0x0649, B:264:0x064e, B:265:0x0658, B:267:0x0660, B:269:0x067e, B:270:0x0696, B:272:0x0691), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x05c4  */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Exception] */
    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8443(int i2, boolean z, boolean z2) {
        String str;
        String str2;
        AtomicLong atomicLong;
        int i3;
        int i4;
        int i5;
        int i6;
        String str3;
        lx0 lx0Var;
        lx0 lx0Var2;
        lx0 lx0Var3;
        AtomicLong atomicLong2;
        lx0 lx0Var4;
        lx0 lx0Var5;
        boolean z3;
        lx0 lx0Var6;
        LinkedList linkedList;
        String str4;
        lx0 lx0Var7;
        lx0 lx0Var8;
        lx0 lx0Var9;
        boolean z4;
        String str5;
        AtomicLong atomicLong3;
        lx0 m8414;
        lx0 lx0Var10;
        int i7 = i2;
        String str6 = "_v.ts";
        boolean z5 = false;
        try {
            this.f12226 = z2;
            if (i7 > 0) {
                try {
                    this.f12190 = i7;
                    yy yyVar = this.f12179;
                    ((na0) yyVar.f17017).f10153 = 101;
                    yyVar.m10256();
                } catch (Throwable th) {
                    th = th;
                    this.f12225 = z5;
                    throw th;
                }
            }
            String dir = this.f12194.getDir();
            String name = this.f12194.getName();
            if (z) {
                try {
                    String m4505 = d43.m4505(m8430(), d43.m4567(m8430()).m7888(true), this.f12194.getType(), this.f12194.isHidden());
                    new lx0(m4505 + "/.tmp").m7027();
                    this.f12194.setDir(m4505);
                    DownloadInfo downloadInfo = this.f12194;
                    m8430();
                    downloadInfo.setName(d43.m4506(this.f12194, false));
                    String name2 = this.f12194.getName();
                    this.f12194.setDir(dir);
                    this.f12194.setName(name);
                    str = m4505;
                    str2 = name2;
                } catch (Throwable th2) {
                    th = th2;
                    str6 = name;
                    th.printStackTrace();
                    if (z) {
                    }
                    if (!m8419()) {
                    }
                    boolean z6 = false;
                    this.f12225 = z6;
                }
            } else {
                str = dir;
                str2 = name;
            }
            try {
                atomicLong = new AtomicLong(System.currentTimeMillis());
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                lx0 lx0Var11 = new lx0(str, str2);
                if (this.f12194.isSplitFileType()) {
                    StringBuilder sb = new StringBuilder();
                    str3 = str2;
                    sb.append(this.f12194.getUUID());
                    sb.append("_v.ts");
                    lx0 lx0Var12 = new lx0(str + "/.tmp", sb.toString());
                    lx0Var3 = new lx0(str + "/.tmp", this.f12194.getUUID() + "_a.ts");
                    lx0Var2 = lx0Var12;
                } else {
                    str3 = str2;
                    if (!this.f12194.isConversionNeeded()) {
                        lx0Var = lx0Var11;
                    } else if (this.f12194.getType() == 3) {
                        lx0Var3 = new lx0(str + "/.tmp", this.f12194.getUUID() + "_a.ts");
                        lx0Var2 = null;
                    } else {
                        lx0Var = new lx0(str + "/.tmp", this.f12194.getUUID() + "_v.ts");
                    }
                    lx0Var2 = lx0Var;
                    lx0Var3 = null;
                }
                LinkedList m7402 = this.f12197.m7402(this.f12194.getUUID());
                Iterator it = m7402.iterator();
                long j = 0;
                while (it.hasNext()) {
                    j += ((ThreadInfo) it.next()).m2658();
                }
                if (this.f12194.getLength() != j) {
                    this.f12194.setLength(j);
                    this.f12197.m7444(j, this.f12194.getUUID());
                }
                if (i7 > 0) {
                    try {
                        if (this.f12194.isSplitFileType() || this.f12194.isConversionNeeded()) {
                            if (lx0Var2 == null || lx0Var3 == null || this.f12194.isfFmpegConcatRequired() || !this.f12194.isfFmpegConcatRequiredForVideo() || !this.f12194.isfFmpegConcatRequiredForAudio()) {
                                atomicLong2 = atomicLong;
                                lx0Var4 = lx0Var3;
                                lx0Var5 = lx0Var11;
                                z3 = false;
                                lx0Var6 = lx0Var2;
                                i3 = 156;
                            } else {
                                if (lx0Var2.m7014()) {
                                    this.f12194.setfFmpegConcatRequiredForVideo(false);
                                } else if (lx0Var3.m7014()) {
                                    this.f12194.setfFmpegConcatRequiredForAudio(false);
                                }
                                if (this.f12194.isfFmpegConcatRequiredForVideo()) {
                                    if (this.f12194.isfFmpegConcatRequiredForAudio()) {
                                        z4 = false;
                                        atomicLong2 = atomicLong;
                                        lx0Var4 = lx0Var3;
                                        lx0Var5 = lx0Var11;
                                        z3 = z4;
                                        i3 = 156;
                                        lx0Var6 = lx0Var2;
                                    }
                                }
                                z4 = true;
                                atomicLong2 = atomicLong;
                                lx0Var4 = lx0Var3;
                                lx0Var5 = lx0Var11;
                                z3 = z4;
                                i3 = 156;
                                lx0Var6 = lx0Var2;
                            }
                            linkedList = m7402;
                            str4 = str3;
                            try {
                                int m8406 = m8406(linkedList, lx0Var5, lx0Var6, lx0Var4, i7, z3);
                                lx0Var7 = lx0Var5;
                                lx0Var8 = lx0Var6;
                                lx0Var9 = lx0Var4;
                                if (m8406 != i7) {
                                    try {
                                        DownloadInfo downloadInfo2 = this.f12194;
                                        this.f12190 = m8406;
                                        downloadInfo2.setState(m8406);
                                        this.f12197.m7427(this.f12190, this.f12194.getUUID());
                                        i7 = m8406;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        i7 = m8406;
                                        if (i7 != 149) {
                                            i4 = 154;
                                            if (i7 != 154) {
                                                if (i7 != 150) {
                                                    if (i7 == 144 || i7 == 145) {
                                                        this.f12190 = 145;
                                                    } else if (i7 != 151) {
                                                        if (i7 != 152) {
                                                            i6 = 155;
                                                            if (i7 != 155) {
                                                                this.f12190 = (i7 == 153 || i7 == i3) ? i3 : (this.f12194.isSplitFileType() || this.f12194.isConversionNeeded()) ? 154 : 145;
                                                            }
                                                        } else {
                                                            i6 = 155;
                                                        }
                                                        i5 = i6;
                                                    } else {
                                                        this.f12190 = 151;
                                                    }
                                                    this.f12194.setState(this.f12190);
                                                    throw th;
                                                }
                                                i5 = 150;
                                                this.f12190 = i5;
                                                this.f12194.setState(this.f12190);
                                                throw th;
                                            }
                                        } else {
                                            i4 = 154;
                                        }
                                        i5 = i4;
                                        this.f12190 = i5;
                                        this.f12194.setState(this.f12190);
                                        throw th;
                                    }
                                }
                                if (i7 <= 0 && this.f12194.isMoved() && !d43.m4272(i7, 150, 151, 152, 155, 153, 156) && ((linkedList.isEmpty() || !d43.m4616(this.f12194, (ThreadInfo) linkedList.get(0)).m7014()) && new lx0(dir, name).m7014())) {
                                    m8464();
                                } else if (i7 != 149 || i7 == 154) {
                                    LinkedList linkedList2 = linkedList;
                                    lx0 lx0Var13 = lx0Var8;
                                    str5 = name;
                                    atomicLong3 = atomicLong2;
                                    lx0 lx0Var14 = lx0Var9;
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    ArrayList m8418 = m8418(linkedList2, lx0Var13, lx0Var14, arrayList, arrayList2, atomicLong3, z2);
                                    if (!m8421(str, str4, z)) {
                                        if (m8418.size() > 0) {
                                            m8416(150, m8418, true, atomicLong3);
                                        }
                                        m8414 = m8414(lx0Var13, lx0Var14, arrayList, arrayList2, lx0Var7, atomicLong3);
                                        if (m8414 != null) {
                                            lx0Var10 = new lx0(this.f12194.getFile());
                                            m8442(m8414, lx0Var10, atomicLong3);
                                        }
                                        if (!m8421(str, str4, z)) {
                                            if (z) {
                                                this.f12194.setDir(str);
                                                this.f12194.setName(str4);
                                                m8415(dir);
                                            } else {
                                                m8441();
                                            }
                                            m8464();
                                            if (z) {
                                                d43.m4220(dir, str5, true);
                                            }
                                        }
                                    }
                                } else {
                                    if (i7 == 150) {
                                        ArrayList arrayList3 = new ArrayList();
                                        ArrayList arrayList4 = new ArrayList();
                                        ArrayList m8431 = m8431(linkedList, arrayList3, arrayList4, lx0Var8 == null, z2);
                                        if (m8431.size() > 0) {
                                            m8416(150, m8431, false, atomicLong2);
                                        }
                                        AtomicLong atomicLong4 = atomicLong2;
                                        lx0 m84142 = m8414(lx0Var8, lx0Var9, arrayList3, arrayList4, lx0Var7, atomicLong4);
                                        if (m84142 != null) {
                                            m8442(m84142, new lx0(this.f12194.getFile()), atomicLong4);
                                        }
                                    } else {
                                        LinkedList<ThreadInfo> linkedList3 = linkedList;
                                        AtomicLong atomicLong5 = atomicLong2;
                                        lx0 lx0Var15 = lx0Var8;
                                        lx0 lx0Var16 = lx0Var9;
                                        if (i7 == 144 || i7 == 145) {
                                            str5 = name;
                                            m8416(151, m8450(linkedList3, lx0Var15, atomicLong5, z2), true, atomicLong5);
                                        } else if (i7 != 151) {
                                            lx0 lx0Var17 = lx0Var7;
                                            if (i7 == 152 || i7 == 155) {
                                                str5 = name;
                                                atomicLong3 = atomicLong5;
                                                ArrayList arrayList5 = new ArrayList();
                                                ArrayList arrayList6 = new ArrayList();
                                                boolean z7 = lx0Var15 != null && (lx0Var15.m7014() || m8453(lx0Var15));
                                                boolean z8 = lx0Var16 != null && (lx0Var16.m7014() || m8422(lx0Var16));
                                                if ((this.f12194.isfFmpegConcatRequired() || this.f12194.isfFmpegConcatRequiredForVideo() || this.f12194.isfFmpegConcatRequiredForAudio()) && (!z7 || !z8)) {
                                                    m8451(linkedList3, arrayList5, arrayList6, lx0Var15 == null);
                                                }
                                                if (z7) {
                                                    arrayList5.clear();
                                                }
                                                if (z8) {
                                                    arrayList6.clear();
                                                }
                                                m8414 = m8414(lx0Var15, lx0Var16, arrayList5, arrayList6, lx0Var17, atomicLong3);
                                                if (m8414 != null) {
                                                    lx0Var10 = new lx0(this.f12194.getFile());
                                                    m8442(m8414, lx0Var10, atomicLong3);
                                                }
                                            } else if (i7 == 153 || i7 == i3) {
                                                str5 = name;
                                                m8442(m8434(lx0Var15, lx0Var16), lx0Var17, atomicLong5);
                                            } else {
                                                try {
                                                    DownloadInfo downloadInfo3 = this.f12194;
                                                    int i8 = (downloadInfo3.isSplitFileType() || this.f12194.isConversionNeeded()) ? 149 : 144;
                                                    this.f12190 = i8;
                                                    downloadInfo3.setState(i8);
                                                    this.f12194.setAddedOn(this.f12194.getAddedOn() > 0 ? this.f12194.getAddedOn() : System.currentTimeMillis()).setCompletedOn(this.f12194.getCompletedOn() > 0 ? this.f12194.getCompletedOn() : System.currentTimeMillis());
                                                    this.f12197.m7419(this.f12194);
                                                    HashMap hashMap = new HashMap(linkedList3.size());
                                                    for (ThreadInfo threadInfo : linkedList3) {
                                                        hashMap.put(Integer.valueOf(threadInfo.m2651()), Long.valueOf(threadInfo.m2655()));
                                                    }
                                                    synchronized (this.f12204) {
                                                        try {
                                                            try {
                                                                this.f12206 = true;
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                while (true) {
                                                                    try {
                                                                        break;
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                    }
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            DownloadInfo downloadInfo4 = this.f12194;
                                                            int i9 = (downloadInfo4.isSplitFileType() || this.f12194.isConversionNeeded()) ? 154 : 145;
                                                            this.f12190 = i9;
                                                            downloadInfo4.setState(i9);
                                                            throw th;
                                                        }
                                                    }
                                                    this.f12197.m7430(this.f12194.getUUID(), hashMap);
                                                    str5 = name;
                                                    m8467(this.f12190, this.f12194.getLength(), this.f12194.getFinished(), this.f12194.getCompletedOn());
                                                    if (this.f12194.isSplitFileType() || this.f12194.isConversionNeeded()) {
                                                        ArrayList arrayList7 = new ArrayList();
                                                        ArrayList arrayList8 = new ArrayList();
                                                        atomicLong3 = atomicLong5;
                                                        ArrayList m84182 = m8418(linkedList3, lx0Var15, lx0Var16, arrayList7, arrayList8, atomicLong3, z2);
                                                        if (!m8421(str, str4, z)) {
                                                            if (m84182.size() > 0) {
                                                                m8416(150, m84182, true, atomicLong3);
                                                            }
                                                            m8414 = m8414(lx0Var15, lx0Var16, arrayList7, arrayList8, lx0Var17, atomicLong3);
                                                            if (m8414 != null) {
                                                                lx0Var10 = new lx0(this.f12194.getFile());
                                                                m8442(m8414, lx0Var10, atomicLong3);
                                                            }
                                                        }
                                                    } else {
                                                        m8416(151, m8450(linkedList3, lx0Var15, atomicLong5, z2), true, atomicLong5);
                                                    }
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                }
                                            }
                                        } else if (this.f12194.isfFmpegConcatRequired() || this.f12194.isfFmpegConcatRequiredForVideo() || this.f12194.isfFmpegConcatRequiredForAudio()) {
                                            ArrayList arrayList9 = new ArrayList();
                                            ArrayList arrayList10 = new ArrayList();
                                            m8451(linkedList3, arrayList9, arrayList10, lx0Var15 == null);
                                            m8416(151, d43.m4388(arrayList9, arrayList10), false, atomicLong5);
                                            arrayList9.clear();
                                            arrayList10.clear();
                                            lx0 m84143 = m8414(lx0Var15, lx0Var16, arrayList9, arrayList10, lx0Var7, atomicLong5);
                                            if (m84143 != null) {
                                                m8442(m84143, new lx0(this.f12194.getFile()), atomicLong5);
                                            }
                                        } else {
                                            ArrayList arrayList11 = new ArrayList(linkedList3.size());
                                            Iterator it2 = linkedList3.iterator();
                                            while (it2.hasNext()) {
                                                lx0 m4616 = d43.m4616(this.f12194, (ThreadInfo) it2.next());
                                                if (!z2 || m4616.m7014()) {
                                                    arrayList11.add(m4616);
                                                }
                                            }
                                            m8416(151, arrayList11, false, atomicLong5);
                                            if ((this.f12194.isSplitFileType() || this.f12194.isConversionNeeded()) && !lx0Var7.m7006()) {
                                                m8442(m8434(lx0Var15, lx0Var16), lx0Var7, atomicLong5);
                                            }
                                        }
                                        if (!m8421(str, str4, z)) {
                                        }
                                    }
                                    str5 = name;
                                    if (!m8421(str, str4, z)) {
                                    }
                                }
                                boolean z62 = false;
                                this.f12225 = z62;
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        i3 = 156;
                    }
                }
                lx0Var8 = lx0Var2;
                atomicLong2 = atomicLong;
                lx0Var7 = lx0Var11;
                i3 = 156;
                linkedList = m7402;
                str4 = str3;
                lx0Var9 = lx0Var3;
                if (i7 <= 0) {
                }
                if (i7 != 149) {
                }
                LinkedList linkedList22 = linkedList;
                lx0 lx0Var132 = lx0Var8;
                str5 = name;
                atomicLong3 = atomicLong2;
                lx0 lx0Var142 = lx0Var9;
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList m84183 = m8418(linkedList22, lx0Var132, lx0Var142, arrayList12, arrayList22, atomicLong3, z2);
                if (!m8421(str, str4, z)) {
                }
                boolean z622 = false;
                this.f12225 = z622;
            } catch (Throwable th11) {
                th = th11;
                i3 = 156;
            }
        } catch (Throwable th12) {
            th = th12;
            z5 = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0026, code lost:
    
        if (r4.f12208.compareAndSet(false, true) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        r4.f12184 = false;
        r4.f12225 = false;
        i.d43.m4405(m8430(), r4.f12194, r4.f12182);
        r4.f12197.m7375(r4.f12191);
        r4.f12190 = 107;
        r4.f12194.setState(r4.f12190);
        m8446(false);
        r1 = r4.f12179;
        ((i.na0) r1.f17017).f10153 = 107;
        r1.m10256();
     */
    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m8444() {
        Iterator it = this.f12192.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (((pa0) it.next()).f11606.get() == 104) {
                break;
            }
        }
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final q80 m8445() {
        return new q80(R.styleable.AppCompatTheme_windowActionBarOverlay, m8430().getString(com.turbr00t.idm.R.string.not_enough_space));
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public final void m8446(boolean z) {
        this.f12194.setState(this.f12190);
        if ((this.f12194.isMpd() || (this.f12194.getLength() <= 0 && !this.f12194.isM3u8())) && this.f12194.isFinished()) {
            DownloadInfo downloadInfo = this.f12194;
            downloadInfo.setLength(downloadInfo.getFinished());
        }
        if (z) {
            try {
                this.f12194.setPercents(new TreeMap<>((SortedMap) this.f12187));
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.f12197.m7419(this.f12194);
        }
        this.f12193.clear();
        m8447();
        t80 t80Var = this.f12189;
        ((ConcurrentHashMap) t80Var.f13865).remove(this.f12191, this);
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final synchronized void m8447() {
        this.f12196 = true;
        synchronized (this.f12204) {
            try {
                this.f12206 = true;
            } finally {
            }
        }
        pu puVar = this.f12195;
        if (puVar != null) {
            puVar.f11854 = true;
            puVar.f11850.set(true);
            puVar.f11837 = 106;
            puVar.f11855 = true;
        }
        try {
            for (int size = this.f12192.size() - 1; size >= 0; size--) {
                try {
                    pa0 pa0Var = (pa0) this.f12192.get(size);
                    AtomicInteger atomicInteger = pa0Var.f11604;
                    if (atomicInteger.get() != 106 && atomicInteger.get() != 107) {
                        if (pa0Var.f11606.get() == 0 && pa0Var.f11603 == null) {
                            atomicInteger.set(100);
                            xm xmVar = pa0Var.f11602;
                            if (xmVar != null) {
                                try {
                                    xmVar.cancel();
                                } catch (Throwable unused) {
                                }
                                pa0Var.f11602 = null;
                            }
                            Future future = pa0Var.f11599;
                            if (future != null) {
                                try {
                                    future.cancel(true);
                                } catch (Throwable unused2) {
                                }
                                pa0Var.f11599 = null;
                            }
                        } else {
                            pa0Var.m8158();
                        }
                    }
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
        try {
            ExecutorService executorService = (ExecutorService) this.f12178.get();
            if (executorService != null) {
                executorService.shutdownNow();
            }
        } catch (Throwable unused5) {
        }
        try {
            ExecutorService executorService2 = (ExecutorService) this.f12174.get();
            if (executorService2 != null) {
                executorService2.shutdownNow();
            }
        } catch (Throwable unused6) {
        }
        try {
            ExecutorService executorService3 = (ExecutorService) this.f12175.get();
            if (executorService3 != null) {
                executorService3.shutdownNow();
            }
        } catch (Throwable unused7) {
        }
        try {
            ExecutorService executorService4 = (ExecutorService) this.f12173.get();
            if (executorService4 != null) {
                executorService4.shutdownNow();
            }
        } catch (Throwable unused8) {
        }
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final boolean m8448() {
        return this.f12190 == 101 || this.f12190 == 102 || this.f12190 == 103 || this.f12190 == 104 || this.f12190 == 131 || this.f12190 == 149 || this.f12190 == 150 || this.f12190 == 144 || this.f12190 == 152 || this.f12190 == 151 || this.f12190 == 153 || this.f12190 == 160 || this.f12190 == 158 || this.f12190 == 170;
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final long m8449(int i2, LinkedList linkedList, boolean z) {
        Iterator it = linkedList.iterator();
        long j = 0;
        while (it.hasNext()) {
            ThreadInfo threadInfo = (ThreadInfo) it.next();
            if ((i2 != 1 && i2 != 2) || i2 == threadInfo.f1796) {
                if (!z || this.f12194.isM3u8EncryptedStream() || d43.m4339(threadInfo.m2656(), "gzip", "deflate")) {
                    j += threadInfo.f1787;
                }
            }
        }
        return j;
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final ArrayList m8450(LinkedList linkedList, lx0 lx0Var, AtomicLong atomicLong, boolean z) {
        qc0 qc0Var;
        lx0 lx0Var2;
        m8463(145, linkedList, z);
        try {
            DownloadInfo downloadInfo = this.f12194;
            this.f12190 = 144;
            downloadInfo.setState(144);
            this.f12197.m7427(this.f12190, this.f12194.getUUID());
            ArrayList arrayList = new ArrayList(linkedList.size());
            m8466(0.0f, this.f12190);
            qc0Var = this;
            lx0Var2 = lx0Var;
            try {
                qc0Var.m8454(linkedList, 0, lx0Var2, arrayList, 0.0f, atomicLong, z);
                qc0Var.m8466(100.0f, qc0Var.f12190);
                return arrayList;
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                DownloadInfo downloadInfo2 = qc0Var.f12194;
                qc0Var.f12190 = 145;
                downloadInfo2.setState(145);
                if (lx0Var2 == null) {
                    throw th2;
                }
                lx0Var2.m7000();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            qc0Var = this;
            lx0Var2 = lx0Var;
        }
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final void m8451(LinkedList linkedList, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        int i2;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ThreadInfo threadInfo = (ThreadInfo) it.next();
            DownloadInfo downloadInfo = this.f12194;
            lx0 m4496 = (downloadInfo.isM3u8EncryptedStream() || d43.m4339(threadInfo.m2656(), "gzip", "deflate")) ? d43.m4496(downloadInfo, threadInfo) : d43.m4616(downloadInfo, threadInfo);
            if (downloadInfo.isfFmpegConcatRequired()) {
                int i3 = threadInfo.f1796;
                if (i3 == 2) {
                    arrayList.add(m4496);
                } else if (i3 == 1) {
                    arrayList2.add(m4496);
                }
            } else {
                if (downloadInfo.isfFmpegConcatRequiredForVideo() && ((i2 = threadInfo.f1796) == 2 || (i2 == 0 && !z))) {
                    arrayList.add(m4496);
                }
                if (downloadInfo.isfFmpegConcatRequiredForAudio()) {
                    int i4 = threadInfo.f1796;
                    if (i4 != 1) {
                        if (i4 == 0 && z) {
                        }
                    }
                    arrayList2.add(m4496);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0131, code lost:
    
        r0 = r15.doFinal();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0135, code lost:
    
        if (r0 == null) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0137, code lost:
    
        r13.append(new java.lang.String(r0, 0, r0.length));
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0080, code lost:
    
        if (r0.m7014() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012f, code lost:
    
        if (r15 == null) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x012f A[EDGE_INSN: B:125:0x012f->B:66:0x012f BREAK  A[LOOP:2: B:45:0x00a3->B:122:0x012c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a9  */
    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m8452(LinkedList linkedList, int i2, boolean z, boolean z2) {
        int i3;
        HashMap hashMap;
        int i4;
        int i5;
        int i6;
        StringBuilder sb;
        int i7;
        InputStream inputStream;
        InputStream m7013;
        Cipher cipher;
        int read;
        DownloadInfo downloadInfo = this.f12194;
        if (downloadInfo.isMpd()) {
            return false;
        }
        byte[] bArr = new byte[8192];
        i3 = 1;
        hashMap = (z || i2 == 1) ? d43.f4158 : d43.f4159;
        if (hashMap == null || hashMap.size() == 0) {
            return false;
        }
        int i8 = 0;
        int i9 = 0;
        for (String str : hashMap.keySet()) {
            if (str != null) {
                i8 += str.length();
                i9 = Math.max(i9, str.length());
            }
        }
        int max = Math.max(1000, i8);
        Iterator it = linkedList.iterator();
        i4 = -1;
        i5 = 0;
        i6 = -1;
        loop1: while (it.hasNext()) {
            ThreadInfo threadInfo = (ThreadInfo) it.next();
            if ((i2 != i3 && i2 != 2) || i2 == threadInfo.f1796) {
                sb = new StringBuilder();
                if (i6 == i4) {
                    try {
                        i6 = threadInfo.f1790;
                    } catch (Throwable unused) {
                        sb.setLength(0);
                        i3 = 1;
                        i4 = -1;
                    }
                }
                i7 = i6;
                try {
                    lx0 m4616 = d43.m4616(downloadInfo, threadInfo);
                    if (z2) {
                        try {
                        } catch (Throwable th) {
                            th = th;
                            inputStream = null;
                            d43.m4387(inputStream);
                            throw th;
                        }
                    }
                    m7013 = m4616.m7013(threadInfo.m2656());
                    if (downloadInfo.isM3u8EncryptedStream()) {
                        String m2653 = threadInfo.m2653();
                        String m2652 = threadInfo.m2652();
                        int i10 = threadInfo.f1790;
                        if (i7 > 0) {
                            i10 -= i7;
                        }
                        cipher = d43.m4551(i10, m2653, m2652);
                        while (true) {
                            try {
                                read = m7013.read(bArr);
                                if (read == i4) {
                                    break;
                                }
                                if (cipher != null) {
                                    byte[] update = cipher.update(bArr, 0, read);
                                    if (update != null) {
                                        sb.append(new String(update, 0, update.length));
                                    }
                                } else {
                                    sb.append(new String(bArr, 0, read));
                                }
                                String trim = sb.toString().trim();
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (!TextUtils.isEmpty((CharSequence) entry.getKey())) {
                                        if (entry.getValue() == null || !((Boolean) entry.getValue()).booleanValue()) {
                                            if (trim.contains((CharSequence) entry.getKey())) {
                                                break loop1;
                                            }
                                        } else if (!trim.startsWith((String) entry.getKey())) {
                                        }
                                    }
                                }
                                if (sb.length() > max) {
                                    sb.replace(0, sb.length() - i9, "");
                                }
                                i4 = -1;
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream = m7013;
                                d43.m4387(inputStream);
                                throw th;
                            }
                        }
                        d43.m4387(m7013);
                        sb.setLength(0);
                        return true;
                    }
                    cipher = null;
                    while (true) {
                        read = m7013.read(bArr);
                        if (read == i4) {
                        }
                        i4 = -1;
                    }
                    d43.m4387(m7013);
                    sb.setLength(0);
                    return true;
                } catch (Throwable unused2) {
                    i6 = i7;
                    sb.setLength(0);
                    i3 = 1;
                    i4 = -1;
                }
            }
            i3 = 1;
            i4 = -1;
        }
        return false;
        d43.m4387(m7013);
        i5++;
        if (i5 >= 5) {
            sb.setLength(0);
            return false;
        }
        String trim2 = sb.toString().trim();
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) entry2.getKey())) {
                if (entry2.getValue() == null || !((Boolean) entry2.getValue()).booleanValue()) {
                    if (trim2.contains((CharSequence) entry2.getKey())) {
                        sb.setLength(0);
                        return true;
                    }
                } else if (trim2.startsWith((String) entry2.getKey())) {
                    sb.setLength(0);
                    return true;
                }
            }
        }
        sb.setLength(0);
        i6 = i7;
        i3 = 1;
        i4 = -1;
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final boolean m8453(lx0 lx0Var) {
        return lx0Var.m7014() || m8429(lx0Var) != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c9, code lost:
    
        if ("R0lGODlh".equals(r0) == false) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0187 A[EDGE_INSN: B:101:0x0187->B:102:0x0187 BREAK  A[LOOP:1: B:85:0x0180->B:93:0x0180], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b5 A[Catch: all -> 0x020d, TRY_LEAVE, TryCatch #7 {all -> 0x020d, blocks: (B:10:0x0045, B:11:0x004d, B:13:0x0053, B:16:0x0062, B:19:0x006c, B:22:0x0071, B:28:0x007a, B:104:0x019e, B:106:0x01b5, B:160:0x01e0, B:161:0x01e3, B:166:0x01e4, B:167:0x01ef, B:168:0x005e, B:173:0x0203, B:40:0x00a2, B:42:0x00aa, B:44:0x00b2, B:52:0x00d3, B:65:0x00f7, B:68:0x0116, B:79:0x013b, B:81:0x015a, B:83:0x0163, B:85:0x0180, B:112:0x0191, B:103:0x0196, B:95:0x01d0, B:98:0x01d6, B:91:0x01db, B:120:0x0154, B:123:0x0168, B:124:0x016b, B:135:0x016c, B:142:0x010e, B:145:0x0175, B:146:0x0178, B:157:0x00ce), top: B:9:0x0045, inners: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0189 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015a A[Catch: all -> 0x01df, TryCatch #16 {all -> 0x01df, blocks: (B:40:0x00a2, B:42:0x00aa, B:44:0x00b2, B:52:0x00d3, B:65:0x00f7, B:68:0x0116, B:79:0x013b, B:81:0x015a, B:83:0x0163, B:85:0x0180, B:112:0x0191, B:103:0x0196, B:95:0x01d0, B:98:0x01d6, B:91:0x01db, B:120:0x0154, B:123:0x0168, B:124:0x016b, B:135:0x016c, B:142:0x010e, B:145:0x0175, B:146:0x0178, B:157:0x00ce, B:119:0x0151, B:47:0x00b7, B:49:0x00c3, B:141:0x010b), top: B:39:0x00a2, outer: #7, inners: #3, #6, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01cd  */
    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float m8454(LinkedList linkedList, int i2, lx0 lx0Var, ArrayList arrayList, float f, AtomicLong atomicLong, boolean z) {
        LinkedList linkedList2;
        long m8449;
        FileOutputStream fileOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        float f2;
        Iterator it;
        int i3;
        lx0 m4616;
        int i4;
        InputStream m7013;
        Cipher cipher;
        int i5;
        float f3;
        int read;
        byte[] bArr;
        int read2;
        ByteArrayOutputStream byteArrayOutputStream2;
        boolean z2;
        boolean z3;
        ByteArrayOutputStream byteArrayOutputStream3;
        ByteArrayOutputStream byteArrayOutputStream4;
        Cipher cipher2;
        int i6 = i2;
        FileOutputStream fileOutputStream2 = null;
        try {
            int size = linkedList.size();
            byte[] bArr2 = new byte[8192];
            int i7 = 2;
            byte[] bArr3 = new byte[2];
            byte[] bArr4 = new byte[6];
            byte[] bArr5 = new byte[4];
            if (z) {
                m8449 = 0;
                linkedList2 = linkedList;
            } else {
                linkedList2 = linkedList;
                m8449 = m8449(i6, linkedList2, false);
            }
            if (!m8400(lx0Var, m8449)) {
                try {
                    if (!lx0Var.m7000() || !m8400(lx0Var, m8449)) {
                        throw m8445();
                    }
                } catch (Throwable th) {
                    th = th;
                    d43.m4387(fileOutputStream2);
                    throw th;
                }
            }
            FileOutputStream m7025 = lx0Var.m7025(null);
            try {
                Iterator it2 = linkedList2.iterator();
                int i8 = -1;
                float f4 = f;
                int i9 = -1;
                while (it2.hasNext()) {
                    ThreadInfo threadInfo = (ThreadInfo) it2.next();
                    if ((i6 != 1 && i6 != i7) || i6 == threadInfo.f1796) {
                        m4616 = d43.m4616(this.f12194, threadInfo);
                        if (i6 == 1 && i9 == i8) {
                            i9 = threadInfo.f1790;
                        }
                        i4 = i9;
                        if (!z || m4616.m7014()) {
                            m7013 = m4616.m7013(threadInfo.m2656());
                            if (m7013 == null) {
                                throw new FileNotFoundException(m4616.f9191.getAbsolutePath());
                            }
                            try {
                                if (this.f12194.isM3u8EncryptedStream()) {
                                    String m2653 = threadInfo.m2653();
                                    String m2652 = threadInfo.m2652();
                                    int i10 = threadInfo.f1790;
                                    if (i4 > 0) {
                                        i10 -= i4;
                                    }
                                    cipher2 = d43.m4551(i10, m2653, m2652);
                                } else {
                                    cipher2 = null;
                                }
                                cipher = cipher2;
                            } catch (Throwable unused) {
                                cipher = null;
                            }
                            try {
                                if (this.f12194.isM3u8() && !this.f12194.isM3u8EncryptedStream()) {
                                    read2 = m7013.read(bArr4);
                                    try {
                                        String encodeToString = Base64.encodeToString(bArr4, 2);
                                        if (!"R0lGODdh".equals(encodeToString)) {
                                        }
                                    } catch (Throwable th2) {
                                        th2.printStackTrace();
                                    }
                                }
                                i5 = i4;
                                it = it2;
                                f3 = f4;
                                i3 = 2;
                                while (true) {
                                    read = m7013.read(bArr2);
                                    if (read != -1) {
                                        break;
                                    }
                                    if (cipher != null) {
                                        byte[] update = cipher.update(bArr2, 0, read);
                                        if (update != null) {
                                            m7025.write(update, 0, update.length);
                                        }
                                    } else {
                                        m7025.write(bArr2, 0, read);
                                    }
                                }
                                if (cipher != null) {
                                    try {
                                        bArr = cipher.doFinal();
                                    } catch (Throwable unused2) {
                                        bArr = null;
                                    }
                                    if (bArr != null) {
                                        m7025.write(bArr, 0, bArr.length);
                                    }
                                }
                                m7025.flush();
                                arrayList.add(m4616);
                                d43.m4387(m7013);
                                float f5 = f3 + 1.0f;
                                if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                                    atomicLong.set(System.currentTimeMillis());
                                    m8466((100.0f * f5) / size, this.f12190);
                                }
                                f2 = f5;
                                i9 = i5;
                                i6 = i2;
                                i7 = i3;
                                it2 = it;
                                f4 = f2;
                                i8 = -1;
                            } catch (Throwable th3) {
                                d43.m4387(m7013);
                                throw th3;
                            }
                        } else {
                            i9 = i4;
                        }
                    }
                    it = it2;
                    f2 = f4;
                    i3 = i7;
                    i6 = i2;
                    i7 = i3;
                    it2 = it;
                    f4 = f2;
                    i8 = -1;
                }
                float f6 = f4;
                if (m7025 != null) {
                    m7025.close();
                    fileOutputStream = null;
                } else {
                    fileOutputStream = m7025;
                }
                return f6;
                if (read2 > 0) {
                    int read3 = m7013.read(bArr3);
                    i5 = i4;
                    try {
                        ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                        try {
                            byteArrayOutputStream5.write(bArr4);
                            byteArrayOutputStream5.write(bArr3);
                            byteArrayOutputStream4 = byteArrayOutputStream5;
                            try {
                                it = it2;
                                try {
                                    z2 = "iVBORw0KGgo=".equals(Base64.encodeToString(byteArrayOutputStream4.toByteArray(), 2));
                                    d43.m4387(byteArrayOutputStream4);
                                } catch (Throwable th4) {
                                    th = th4;
                                    byteArrayOutputStream2 = byteArrayOutputStream4;
                                    try {
                                        th.printStackTrace();
                                        d43.m4387(byteArrayOutputStream);
                                        z2 = false;
                                        if (!z2) {
                                            if (read3 > 0) {
                                                int read4 = m7013.read(bArr5);
                                                try {
                                                    ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                                                    try {
                                                        byteArrayOutputStream6.write(bArr4);
                                                        byteArrayOutputStream6.write(bArr3);
                                                        byteArrayOutputStream6.write(bArr5);
                                                        byteArrayOutputStream3 = byteArrayOutputStream6;
                                                        try {
                                                            f3 = f4;
                                                            i3 = 2;
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            f3 = f4;
                                                            i3 = 2;
                                                            byteArrayOutputStream = byteArrayOutputStream3;
                                                            try {
                                                                th.printStackTrace();
                                                                d43.m4387(byteArrayOutputStream);
                                                                z3 = false;
                                                                if (!z3) {
                                                                    m7025.write(bArr4, 0, read2);
                                                                    m7025.write(bArr3, 0, read3);
                                                                    if (read4 > 0) {
                                                                        m7025.write(bArr5, 0, read4);
                                                                    }
                                                                }
                                                                while (true) {
                                                                    read = m7013.read(bArr2);
                                                                    if (read != -1) {
                                                                    }
                                                                }
                                                                if (cipher != null) {
                                                                }
                                                                m7025.flush();
                                                                arrayList.add(m4616);
                                                                d43.m4387(m7013);
                                                                float f52 = f3 + 1.0f;
                                                                if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                                                                }
                                                                f2 = f52;
                                                                i9 = i5;
                                                                i6 = i2;
                                                                i7 = i3;
                                                                it2 = it;
                                                                f4 = f2;
                                                                i8 = -1;
                                                            } finally {
                                                            }
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        byteArrayOutputStream3 = byteArrayOutputStream6;
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    f3 = f4;
                                                    i3 = 2;
                                                    byteArrayOutputStream = null;
                                                }
                                                try {
                                                    z3 = "/9j/4AAQSkZJRgAB".equals(Base64.encodeToString(byteArrayOutputStream3.toByteArray(), 2));
                                                    d43.m4387(byteArrayOutputStream3);
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    byteArrayOutputStream = byteArrayOutputStream3;
                                                    th.printStackTrace();
                                                    d43.m4387(byteArrayOutputStream);
                                                    z3 = false;
                                                    if (!z3) {
                                                    }
                                                    while (true) {
                                                        read = m7013.read(bArr2);
                                                        if (read != -1) {
                                                        }
                                                    }
                                                    if (cipher != null) {
                                                    }
                                                    m7025.flush();
                                                    arrayList.add(m4616);
                                                    d43.m4387(m7013);
                                                    float f522 = f3 + 1.0f;
                                                    if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                                                    }
                                                    f2 = f522;
                                                    i9 = i5;
                                                    i6 = i2;
                                                    i7 = i3;
                                                    it2 = it;
                                                    f4 = f2;
                                                    i8 = -1;
                                                }
                                                if (!z3) {
                                                }
                                            } else {
                                                f3 = f4;
                                                i3 = 2;
                                                m7025.write(bArr4, 0, read2);
                                            }
                                            while (true) {
                                                read = m7013.read(bArr2);
                                                if (read != -1) {
                                                }
                                            }
                                            if (cipher != null) {
                                            }
                                            m7025.flush();
                                            arrayList.add(m4616);
                                            d43.m4387(m7013);
                                            float f5222 = f3 + 1.0f;
                                            if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                                            }
                                            f2 = f5222;
                                            i9 = i5;
                                            i6 = i2;
                                            i7 = i3;
                                            it2 = it;
                                            f4 = f2;
                                            i8 = -1;
                                        }
                                        f3 = f4;
                                        i3 = 2;
                                        while (true) {
                                            read = m7013.read(bArr2);
                                            if (read != -1) {
                                            }
                                        }
                                        if (cipher != null) {
                                        }
                                        m7025.flush();
                                        arrayList.add(m4616);
                                        d43.m4387(m7013);
                                        float f52222 = f3 + 1.0f;
                                        if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                                        }
                                        f2 = f52222;
                                        i9 = i5;
                                        i6 = i2;
                                        i7 = i3;
                                        it2 = it;
                                        f4 = f2;
                                        i8 = -1;
                                    } finally {
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                it = it2;
                                byteArrayOutputStream2 = byteArrayOutputStream4;
                                th.printStackTrace();
                                d43.m4387(byteArrayOutputStream);
                                z2 = false;
                                if (!z2) {
                                }
                                f3 = f4;
                                i3 = 2;
                                while (true) {
                                    read = m7013.read(bArr2);
                                    if (read != -1) {
                                    }
                                }
                                if (cipher != null) {
                                }
                                m7025.flush();
                                arrayList.add(m4616);
                                d43.m4387(m7013);
                                float f522222 = f3 + 1.0f;
                                if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                                }
                                f2 = f522222;
                                i9 = i5;
                                i6 = i2;
                                i7 = i3;
                                it2 = it;
                                f4 = f2;
                                i8 = -1;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            byteArrayOutputStream4 = byteArrayOutputStream5;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        it = it2;
                        byteArrayOutputStream2 = null;
                    }
                    if (!z2) {
                    }
                    f3 = f4;
                    i3 = 2;
                    while (true) {
                        read = m7013.read(bArr2);
                        if (read != -1) {
                        }
                    }
                    if (cipher != null) {
                    }
                    m7025.flush();
                    arrayList.add(m4616);
                    d43.m4387(m7013);
                    float f5222222 = f3 + 1.0f;
                    if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                    }
                    f2 = f5222222;
                    i9 = i5;
                    i6 = i2;
                    i7 = i3;
                    it2 = it;
                    f4 = f2;
                    i8 = -1;
                }
                i5 = i4;
                it = it2;
                f3 = f4;
                i3 = 2;
                while (true) {
                    read = m7013.read(bArr2);
                    if (read != -1) {
                    }
                }
                if (cipher != null) {
                }
                m7025.flush();
                arrayList.add(m4616);
                d43.m4387(m7013);
                float f52222222 = f3 + 1.0f;
                if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                }
                f2 = f52222222;
                i9 = i5;
                i6 = i2;
                i7 = i3;
                it2 = it;
                f4 = f2;
                i8 = -1;
            } catch (Throwable th12) {
                th = th12;
                fileOutputStream2 = m7025;
                d43.m4387(fileOutputStream2);
                throw th;
            }
        } catch (Throwable th13) {
            th = th13;
            fileOutputStream2 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f7 A[EDGE_INSN: B:81:0x00f7->B:82:0x00f7 BREAK  A[LOOP:2: B:69:0x00f1->B:77:0x0148], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float m8455(LinkedList linkedList, int i2, ArrayList arrayList, ArrayList arrayList2, float f, AtomicLong atomicLong, boolean z) {
        float f2;
        FileOutputStream fileOutputStream;
        Cipher cipher;
        int read;
        byte[] bArr;
        int i3 = 2;
        int i4 = 1;
        if (!z && !linkedList.isEmpty()) {
            lx0 m4496 = d43.m4496(this.f12194, (ThreadInfo) linkedList.get(0));
            long m8449 = m8449(i2, linkedList, true);
            if (!m8400(m4496, m8449)) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    ThreadInfo threadInfo = (ThreadInfo) it.next();
                    if ((i2 != 1 && i2 != 2) || i2 == threadInfo.f1796) {
                        d43.m4408(d43.m4496(this.f12194, threadInfo));
                    }
                }
                if (!m8400(m4496, m8449)) {
                    throw m8445();
                }
            }
        }
        int size = linkedList.size();
        byte[] bArr2 = new byte[8192];
        Iterator it2 = linkedList.iterator();
        int i5 = -1;
        float f3 = f;
        int i6 = -1;
        while (it2.hasNext()) {
            ThreadInfo threadInfo2 = (ThreadInfo) it2.next();
            if ((i2 != i4 && i2 != i3) || i2 == threadInfo2.f1796) {
                lx0 m4616 = d43.m4616(this.f12194, threadInfo2);
                if (this.f12194.isM3u8EncryptedStream()) {
                    f2 = 1.0f;
                } else {
                    String m2656 = threadInfo2.m2656();
                    f2 = 1.0f;
                    CharSequence[] charSequenceArr = new CharSequence[i3];
                    charSequenceArr[0] = "gzip";
                    charSequenceArr[i4] = "deflate";
                    if (!d43.m4339(m2656, charSequenceArr)) {
                        if (!z || m4616.m7014()) {
                            arrayList2.add(m4616);
                            f3 += f2;
                            if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                                atomicLong.set(System.currentTimeMillis());
                                m8466((100.0f * f3) / size, this.f12190);
                            }
                        }
                        f3 += f2;
                    }
                }
                if (i2 == i4 && i6 == i5) {
                    i6 = threadInfo2.f1790;
                }
                if (!z || m4616.m7014()) {
                    lx0 m44962 = d43.m4496(this.f12194, threadInfo2);
                    arrayList2.add(m44962);
                    InputStream m7013 = m4616.m7013(threadInfo2.m2656());
                    if (m7013 == null) {
                        throw new FileNotFoundException(m4616.f9191.getAbsolutePath());
                    }
                    try {
                        FileOutputStream m7025 = m44962.m7025(null);
                        if (this.f12194.isM3u8EncryptedStream()) {
                            String m2653 = threadInfo2.m2653();
                            String m2652 = threadInfo2.m2652();
                            int i7 = threadInfo2.f1790;
                            if (i6 > 0) {
                                i7 -= i6;
                            }
                            cipher = d43.m4551(i7, m2653, m2652);
                            while (true) {
                                try {
                                    read = m7013.read(bArr2);
                                    if (read != i5) {
                                        break;
                                    }
                                    if (cipher != null) {
                                        byte[] update = cipher.update(bArr2, 0, read);
                                        if (update != null) {
                                            m7025.write(update, 0, update.length);
                                        }
                                    } else {
                                        m7025.write(bArr2, 0, read);
                                    }
                                    i5 = -1;
                                } catch (Throwable th) {
                                    th = th;
                                    fileOutputStream = m7025;
                                    d43.m4387(fileOutputStream);
                                    d43.m4387(m7013);
                                    throw th;
                                }
                            }
                            if (cipher != null) {
                                try {
                                    bArr = cipher.doFinal();
                                } catch (Throwable unused) {
                                    bArr = null;
                                }
                                if (bArr != null) {
                                    m7025.write(bArr, 0, bArr.length);
                                }
                            }
                            m7025.flush();
                            m7025.close();
                            arrayList.add(m4616);
                            d43.m4387(m7013);
                            f3 += f2;
                            if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                            }
                        }
                        cipher = null;
                        while (true) {
                            read = m7013.read(bArr2);
                            if (read != i5) {
                            }
                            i5 = -1;
                        }
                        if (cipher != null) {
                        }
                        m7025.flush();
                        m7025.close();
                        arrayList.add(m4616);
                        d43.m4387(m7013);
                        f3 += f2;
                        if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                    }
                }
                f3 += f2;
            }
            i3 = 2;
            i4 = 1;
            i5 = -1;
        }
        return f3;
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final void m8456(int i2) {
        int i3 = 1;
        if (this.f12218.compareAndSet(false, true)) {
            this.f12190 = 152;
            m8407(new h3(i2, i3, this));
        }
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public final synchronized void m8457() {
        if (!this.f12196) {
            this.f12197.m7419(this.f12194.setState(104));
        }
    }

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public final void m8458() {
        if (this.f12196) {
            return;
        }
        AtomicReference atomicReference = this.f12175;
        ExecutorService executorService = null;
        if (!this.f12196) {
            ExecutorService executorService2 = (ExecutorService) atomicReference.get();
            if (executorService2 == null) {
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                while (true) {
                    if (atomicReference.compareAndSet(null, newSingleThreadExecutor)) {
                        if (this.f12196) {
                            newSingleThreadExecutor.shutdownNow();
                        }
                        executorService = newSingleThreadExecutor;
                    } else if (atomicReference.get() != null) {
                        newSingleThreadExecutor.shutdownNow();
                        executorService = (ExecutorService) atomicReference.get();
                        break;
                    }
                }
            } else {
                executorService = executorService2;
            }
        }
        m8408(executorService, new mc0(this, 2));
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public final boolean m8459(pa0 pa0Var) {
        ExecutorService executorService = (ExecutorService) this.f12178.get();
        if (!this.f12196 && !this.f12215.get() && !this.f12214.get() && executorService != null) {
            try {
                Future<?> submit = executorService.submit(pa0Var);
                pa0Var.f11599 = submit;
                if (!this.f12196) {
                    return true;
                }
                submit.cancel(true);
            } catch (RejectedExecutionException e) {
                if (!this.f12196) {
                    throw e;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public final long m8460(long j) {
        DownloadInfo downloadInfo = this.f12194;
        long lastActiveTime = downloadInfo.getLastActiveTime();
        if (lastActiveTime > 0 && j > lastActiveTime) {
            downloadInfo.setActiveTime((downloadInfo.getActiveTimeRaw() + j) - lastActiveTime);
        }
        downloadInfo.setLastActiveTime(j);
        return downloadInfo.getActiveTimeRaw();
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public final void m8461() {
        try {
            synchronized (this.f12204) {
                if (!this.f12206) {
                    this.f12206 = true;
                    if (!this.f12207.isEmpty()) {
                        HashMap hashMap = new HashMap(this.f12207);
                        this.f12207.clear();
                        this.f12197.m7430(this.f12194.getUUID(), hashMap);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public final void m8462(boolean z) {
        int i2;
        if (m8402(this.f12190)) {
            return;
        }
        int i3 = 1;
        this.f12215.set(true);
        try {
            synchronized (this.f12205) {
                this.f12205.notifyAll();
            }
        } catch (Exception unused) {
        }
        this.f12181 = 0L;
        this.f12188 = 0L;
        this.f12194.setDownloadInCurrentSession(0L);
        if (z) {
            this.f12185 = null;
            this.f12183.set(false);
        }
        this.f12186 = false;
        this.f12184 = false;
        this.f12221.set(false);
        this.f12225 = false;
        pu puVar = this.f12195;
        if (puVar != null) {
            puVar.f11854 = true;
            puVar.f11850.set(true);
            puVar.f11837 = 106;
            puVar.f11855 = true;
        }
        Iterator it = this.f12192.iterator();
        while (it.hasNext()) {
            ((pa0) it.next()).m8158();
        }
        synchronized (this.f12209) {
            i2 = this.f12190;
        }
        if (i2 == 104) {
            if (this.f12211) {
                m8408((ExecutorService) this.f12178.get(), new mc0(this, i3));
            }
        } else {
            if (i2 == 131 || m8402(i2)) {
                return;
            }
            m8437();
        }
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public final void m8463(int i2, LinkedList linkedList, boolean z) {
        if (z || linkedList.isEmpty()) {
            return;
        }
        lx0 m4616 = d43.m4616(this.f12194, (ThreadInfo) linkedList.get(0));
        if (m4616.m7014()) {
            return;
        }
        DownloadInfo downloadInfo = this.f12194;
        this.f12190 = i2;
        downloadInfo.setState(i2);
        throw new FileNotFoundException(m4616.f9191.getAbsolutePath());
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public final void m8464() {
        if (m8419()) {
            return;
        }
        this.f12184 = false;
        this.f12194.setState(105);
        this.f12190 = 105;
        if (this.f12194.getAddedOn() <= 0) {
            this.f12194.setAddedOn(System.currentTimeMillis());
        }
        if (this.f12194.getCompletedOn() <= 0) {
            this.f12194.setCompletedOn(System.currentTimeMillis());
        }
        if ((this.f12194.isMpd() || (this.f12194.getLength() <= 0 && !this.f12194.isM3u8())) && this.f12194.isFinished()) {
            DownloadInfo downloadInfo = this.f12194;
            downloadInfo.setLength(downloadInfo.getFinished());
        }
        this.f12197.m7419(this.f12194);
        m8446(false);
        yy yyVar = this.f12179;
        long finished = this.f12194.getFinished();
        long addedOn = this.f12194.getAddedOn();
        long completedOn = this.f12194.getCompletedOn();
        na0 na0Var = (na0) yyVar.f17017;
        na0Var.f10144.set(finished);
        na0Var.f10149 = addedOn;
        na0Var.f10145 = completedOn;
        na0Var.f10153 = 105;
        yyVar.m10256();
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public final boolean m8465(int i2) {
        if (this.f12201 || this.f12200 || i2 == 0) {
            return true;
        }
        int i3 = i2 - 1;
        Long l = (Long) this.f12193.get(Integer.valueOf(i3));
        if (l != null && l.longValue() > 0) {
            return true;
        }
        Iterator it = this.f12192.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            pa0 pa0Var = (pa0) it.next();
            if (pa0Var.mo5405() == i3) {
                if (pa0Var.mo5407() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public final void m8466(float f, int i2) {
        yy yyVar = this.f12179;
        na0 na0Var = (na0) yyVar.f17017;
        if (f > 100.0f) {
            f = 100.0f;
        }
        na0Var.f10154 = f;
        na0Var.f10153 = i2;
        yyVar.m10256();
        if (this.f12225) {
            return;
        }
        this.f12225 = true;
        ym ymVar = (ym) this.f12179.f17018;
        if (ymVar != null) {
            ymVar.mo5745();
        }
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final void m8467(int i2, long j, long j2, long j3) {
        yy yyVar = this.f12179;
        na0 na0Var = (na0) yyVar.f17017;
        na0Var.f10154 = -1.0f;
        na0Var.f10146 = j;
        na0Var.f10144.set(j2);
        na0Var.f10145 = j3;
        na0Var.f10153 = i2;
        yyVar.m10256();
        if (this.f12225) {
            return;
        }
        this.f12225 = true;
        ym ymVar = (ym) this.f12179.f17018;
        if (ymVar != null) {
            ymVar.mo5745();
        }
    }
}
