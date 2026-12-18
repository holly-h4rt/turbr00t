package i;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.Html;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.MediaScannerService;
import idm.internet.download.manager.TempFilesDeletionService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z90 implements ym {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public volatile long f17192;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public volatile boolean f17193;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final DownloadInfo f17194;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public volatile DownloadInfo f17195;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f17196;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public volatile DownloadInfo f17197;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public volatile DownloadInfo f17198;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public j3 f17199;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f17200;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Handler f17201;

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0062, code lost:
    
        if (r5 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (r4.get() != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (r3.compareAndSet(r5, null) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r3.get() != r5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0047, code lost:
    
        r5.quitSafely();
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z90(DownloadService downloadService, DownloadInfo downloadInfo, Context context) {
        Looper looper;
        this.f17196 = downloadService;
        this.f17200 = context;
        this.f17194 = downloadInfo;
        String uuid = downloadInfo.getUUID();
        kr2 kr2Var = DownloadService.f17625;
        this.f17192 = downloadService.m10682(uuid);
        AtomicBoolean atomicBoolean = downloadService.f17645;
        AtomicReference atomicReference = downloadService.f17705;
        HandlerThread handlerThread = (HandlerThread) atomicReference.get();
        if (handlerThread == null) {
            if (!atomicBoolean.get()) {
                handlerThread = new HandlerThread("DownloadRetries");
                handlerThread.start();
                handlerThread.getLooper();
                while (true) {
                    if (!atomicReference.compareAndSet(null, handlerThread)) {
                        if (atomicReference.get() != null) {
                            handlerThread.quitSafely();
                            handlerThread = (HandlerThread) atomicReference.get();
                        }
                    }
                    this.f17201 = looper != null ? new Handler(looper) : null;
                }
            }
            looper = null;
            this.f17201 = looper != null ? new Handler(looper) : null;
        }
        looper = handlerThread.getLooper();
        this.f17201 = looper != null ? new Handler(looper) : null;
    }

    @Override // i.ym
    public final boolean isDataUsageExceededLimitInCurrentSession() {
        DownloadService downloadService = this.f17196;
        return downloadService.m10634(downloadService.m10607());
    }

    @Override // i.ym
    public final boolean isLowBattery(Context context) {
        return this.f17196.m10632(context);
    }

    @Override // i.ym
    public final void onConnectTorrent(String str) {
        Context applicationContext;
        String m7897;
        kr2 kr2Var = this.f17196.f17650;
        if (kr2Var == null && d43.f4106.get()) {
            int[] iArr = kr2.f8537;
            kr2Var = gr2.f6290;
        }
        if (kr2Var != null) {
            t80 m9252 = t80.m9252();
            m9252.getClass();
            try {
                ((ConcurrentHashMap) m9252.f13865).remove(str);
            } catch (Exception unused) {
            }
            DownloadInfo m7722 = ((om2) t80.m9252().m9257().f9939).m7722(this.f17194.getHash(), str);
            if (m7722 != null && (m7722.getState() == 140 || m7722.getState() == 141)) {
                String uri = this.f17194.getUri();
                long addedOn = this.f17194.getAddedOn();
                this.f17194.copy(m7722, false);
                this.f17194.setUri(uri);
                this.f17194.setAddedOn(addedOn);
                this.f17194.setState(m7722.getState());
                mo5746();
                m10340("duplicate_torrent");
                this.f17196.f17642.remove(this.f17194.getUUID());
                this.f17196.f17648.m4069(this.f17194.getUUID());
                m10341(this.f17194);
                this.f17196.m10643();
                return;
            }
            Torrent torrent = new Torrent();
            torrent.setSequential(d43.m4567(this.f17196.getApplicationContext()).f11080);
            this.f17194.setDefaultLimits(this.f17196.getApplicationContext());
            if (d43.m4494(this.f17196.getApplicationContext(), this.f17194.getDir(), this.f17194.isHidden())) {
                boolean m4749 = d43.m4749(d43.m4567(this.f17196.getApplicationContext()).m7897());
                DownloadInfo downloadInfo = this.f17194;
                DownloadService downloadService = this.f17196;
                if (m4749) {
                    applicationContext = downloadService.getApplicationContext();
                    m7897 = d43.m4601();
                } else {
                    applicationContext = downloadService.getApplicationContext();
                    m7897 = d43.m4567(this.f17196.getApplicationContext()).m7897();
                }
                downloadInfo.setDir(d43.m4505(applicationContext, m7897, 8, this.f17194.isHidden()));
            }
            this.f17194.setTorrent(torrent);
            this.f17194.setState(134);
            mo5746();
            yq2 yq2Var = new yq2(this.f17196.getApplicationContext(), kr2Var, this.f17194);
            ha0 ha0Var = new ha0(this.f17196, yq2Var, this.f17192);
            boolean replace = this.f17196.f17641.replace(this.f17194.getUUID(), this, ha0Var);
            DownloadService downloadService2 = this.f17196;
            if (!replace) {
                downloadService2.m10614("torrent_conversion_stale", "id=" + this.f17194.getId());
                return;
            }
            downloadService2.f17642.remove(this.f17194.getUUID());
            this.f17196.f17642.put(this.f17194.getUUID(), yq2Var);
            long j = this.f17192;
            DownloadService downloadService3 = this.f17196;
            if (j != 0) {
                downloadService3.m10655(new v90(0L, this.f17192, true), new z4(29, this, ha0Var));
            } else {
                downloadService3.m10668(this.f17194, ha0Var);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a9  */
    @Override // i.ym
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onConnecting() {
        int i2;
        boolean z;
        String str;
        DownloadInfo downloadInfo = this.f17194;
        DownloadService downloadService = this.f17196;
        if (downloadService.f17641.containsKey(downloadInfo.getUUID())) {
            if (downloadInfo.isPausingOrCancelingOrMergingOrMoving()) {
                return;
            }
            if (downloadInfo.getState() != 111) {
                String str2 = "id=" + downloadInfo.getId();
                kr2 kr2Var = DownloadService.f17625;
                downloadService.m10614("transfer_onConnecting", str2);
                downloadInfo.setState(102);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                StringBuilder sb = new StringBuilder();
                boolean z2 = false;
                StringBuilder sb2 = new StringBuilder();
                AtomicInteger atomicInteger = new AtomicInteger(0);
                if (downloadService.f17640.get()) {
                    if (!zw1.m10435(downloadService, false)) {
                        String m10609 = downloadService.m10609(atomicBoolean, sb, sb2, atomicInteger);
                        boolean z3 = atomicBoolean.get();
                        i2 = atomicInteger.get();
                        z = z3;
                        str = m10609;
                        z2 = true;
                        rz0.m8931(downloadService, str, sb, sb2, z2, z, i2, true);
                    }
                    if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext()) || !d43.m4567(downloadService.getApplicationContext()).f11148) {
                        downloadService.f17648.m4070(downloadInfo);
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        downloadService.f17648.m4068(Html.fromHtml(sb3.toString()), downloadService.m10606(sb3));
                    }
                    m10341(downloadInfo);
                }
                if (!d43.m4567(downloadService.getApplicationContext()).f11031) {
                    rz0.m9060(downloadService, downloadInfo);
                    if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
                    }
                    downloadService.f17648.m4070(downloadInfo);
                    m10341(downloadInfo);
                }
                String m106092 = downloadService.m10609(atomicBoolean, sb, sb2, atomicInteger);
                boolean z4 = atomicBoolean.get();
                i2 = atomicInteger.get();
                z = z4;
                str = m106092;
                rz0.m8931(downloadService, str, sb, sb2, z2, z, i2, true);
                if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
                }
                downloadService.f17648.m4070(downloadInfo);
                m10341(downloadInfo);
            }
        }
    }

    @Override // i.ym
    public final void onCreateFile(long j, long j2) {
        DownloadService downloadService = this.f17196;
        DownloadInfo downloadInfo = this.f17194;
        if (downloadService.f17641.containsKey(downloadInfo.getUUID())) {
            if (downloadInfo.isPausingOrCancelingOrMergingOrMoving()) {
                return;
            }
            downloadInfo.setState(131);
            downloadInfo.setLength(j);
            downloadInfo.setCreated(j2);
            kr2 kr2Var = DownloadService.f17625;
            downloadService.m10651(downloadInfo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00d6  */
    @Override // i.ym
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStarted() {
        String m10609;
        boolean z;
        int i2;
        DownloadInfo downloadInfo = this.f17194;
        DownloadService downloadService = this.f17196;
        AtomicBoolean atomicBoolean = downloadService.f17640;
        if (downloadService.f17641.containsKey(downloadInfo.getUUID())) {
            if (downloadInfo.isPausingOrCanceling()) {
                return;
            }
            if (downloadInfo.getState() != 111) {
                String str = "id=" + downloadInfo.getId();
                kr2 kr2Var = DownloadService.f17625;
                downloadService.m10614("transfer_onStarted", str);
                downloadInfo.setState(101);
                if (!atomicBoolean.get() && downloadInfo.getFinished() <= 0) {
                    ox0 m4567 = d43.m4567(downloadService.getApplicationContext());
                    downloadService.m10642(d43.m4567(downloadService.getApplicationContext()).m7934(), m4567.f10952 ? m4567.f11036 : "");
                }
                AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                StringBuilder sb = new StringBuilder();
                boolean z2 = false;
                StringBuilder sb2 = new StringBuilder();
                AtomicInteger atomicInteger = new AtomicInteger(0);
                if (!atomicBoolean.get()) {
                    if (!d43.m4567(downloadService.getApplicationContext()).f11031) {
                        rz0.m9060(downloadService, downloadInfo);
                        if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
                        }
                        downloadService.f17648.m4070(downloadInfo);
                    } else {
                        m10609 = downloadService.m10609(atomicBoolean2, sb, sb2, atomicInteger);
                        z = atomicBoolean2.get();
                        i2 = atomicInteger.get();
                        rz0.m8931(downloadService, m10609, sb, sb2, z2, z, i2, true);
                        if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
                        }
                        downloadService.f17648.m4070(downloadInfo);
                    }
                }
                if (!zw1.m10435(downloadService, false)) {
                    m10609 = downloadService.m10609(atomicBoolean2, sb, sb2, atomicInteger);
                    z = atomicBoolean2.get();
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
            }
        }
    }

    @Override // i.ym
    /* renamed from: ۥۡ۬ۗ */
    public final void mo5742(int i2, String str, String str2) {
        DownloadInfo downloadInfo = this.f17194;
        downloadInfo.setDir(str);
        downloadInfo.setName(str2);
        downloadInfo.setType(i2);
        m10341(downloadInfo);
    }

    @Override // i.ym
    /* renamed from: ۦۖۖ */
    public final void mo5743(long j, long j2, TreeMap treeMap, int i2, int i3, int i4, long j3, long j4) {
        if (!this.f17194.isPausingOrCancelingOrMergingOrMoving()) {
            this.f17194.setState(104);
        }
        if (j2 > 0) {
            boolean isM3u8 = this.f17194.isM3u8();
            DownloadInfo downloadInfo = this.f17194;
            if (!isM3u8 ? downloadInfo.getLength() <= 0 : downloadInfo.getLength() < j2) {
                this.f17194.setLength(j2);
            }
        }
        this.f17194.setLeft(j2 - j);
        this.f17194.setPercents(treeMap);
        this.f17194.setFinished(j);
        this.f17194.setTotalPartsCount(i2);
        this.f17194.setTotalPartsFinished(i3);
        this.f17194.setM3u8PartsStatus(i4);
        this.f17194.setActiveTime(j3);
        this.f17194.setM3u8Eta(j4);
        DownloadInfo downloadInfo2 = this.f17195;
        if (downloadInfo2 != null) {
            this.f17194.copyAvProgress(downloadInfo2);
        }
        DownloadService.m10545(this.f17194, "onprogress", null, null);
    }

    @Override // i.ym
    /* renamed from: ۦۖۗ */
    public final void mo5744(long j, long j2, long j3) {
        mo5746();
        if (m10342()) {
            return;
        }
        boolean z = true;
        this.f17193 = true;
        if (this.f17194.getAddedOn() <= 0) {
            this.f17194.setAddedOn(j2);
        }
        if (j3 > 0) {
            this.f17194.setCompletedOn(j3);
        }
        if (this.f17194.getLength() <= 0) {
            this.f17194.setLength(j);
        }
        this.f17194.finished();
        DownloadService.m10515(this.f17196, this.f17194, this.f17192, "onload", null, null);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        boolean z2 = this.f17196.f17640.get();
        DownloadService downloadService = this.f17196;
        if (!z2) {
            boolean z3 = d43.m4567(downloadService.getApplicationContext()).f11031;
            DownloadService downloadService2 = this.f17196;
            if (z3) {
                boolean z4 = d43.m4567(downloadService2.getApplicationContext()).f11039;
                DownloadService downloadService3 = this.f17196;
                if (z4) {
                    Context applicationContext = downloadService3.getApplicationContext();
                    LinkedHashMap linkedHashMap = rz0.O;
                    try {
                        new rq1(applicationContext.getApplicationContext()).m8885(1);
                        rz0.f13204.remove(1);
                    } catch (Throwable unused) {
                    }
                } else {
                    rz0.m8931(downloadService3, downloadService3.m10609(atomicBoolean, sb, sb2, atomicInteger), sb, sb2, false, atomicBoolean.get(), atomicInteger.get(), true);
                }
            } else {
                boolean z5 = d43.m4567(downloadService2.getApplicationContext()).f11039;
                DownloadService downloadService4 = this.f17196;
                if (z5) {
                    rz0.m9051(downloadService4.getApplicationContext(), this.f17194);
                } else {
                    rz0.m9060(downloadService4, this.f17194);
                }
            }
            if (d43.m4567(this.f17196.getApplicationContext()).f11033) {
                d43.m4244(this.f17196.getApplicationContext(), this.f17196.getString(R.string.download_complete, this.f17194.getName()), 1);
            }
        } else if (!zw1.m10435(downloadService, false)) {
            DownloadService downloadService5 = this.f17196;
            rz0.m8931(downloadService5, downloadService5.m10609(atomicBoolean, sb, sb2, atomicInteger), sb, sb2, true, atomicBoolean.get(), atomicInteger.get(), true);
        }
        if (d43.m4567(this.f17196.getApplicationContext()).f11148) {
            boolean z6 = this.f17196.f17643.m10272() == 0;
            if (!z6) {
                z = z6;
            } else if (this.f17196.f17641.size() != 0) {
                z = false;
            }
        }
        if (z) {
            this.f17196.f17648.m4069(this.f17194.getUUID());
        }
        if (!this.f17196.f17640.get()) {
            DownloadService downloadService6 = this.f17196;
            ox0 m4567 = d43.m4567(downloadService6.getApplicationContext());
            String str = m4567.f10952 ? m4567.f11035 : "";
            ox0 m45672 = d43.m4567(this.f17196.getApplicationContext());
            downloadService6.m10642(m45672.f11006 ? m45672.f11044 : 0L, str);
        }
        try {
            if (!this.f17194.isHidden()) {
                rz0.m9082(this.f17196.getApplicationContext(), new Intent(this.f17196.getApplicationContext(), (Class<?>) MediaScannerService.class).setAction("com.turbr00t.idm:action_media_scanner").putExtra("path", new lx0(this.f17194.getDir(), this.f17194.getName()).f9191.getAbsolutePath()));
            }
        } catch (Throwable unused2) {
        }
        if (d43.m4566(this.f17196.getApplicationContext()).m7605("idm_pref_remove_link_download_finish", false)) {
            t80.m9252().m9258(this.f17194.getUUID());
            DownloadInfo downloadInfo = this.f17194;
            downloadInfo.setOriginalState(downloadInfo.getState());
            this.f17194.setState(107);
        }
        m10341(this.f17194);
        DownloadService.m10575(this.f17196, this.f17194);
        this.f17196.m10643();
    }

    @Override // i.ym
    /* renamed from: ۦۖۘ */
    public final void mo5745() {
        this.f17196.m10643();
    }

    @Override // i.ym
    /* renamed from: ۦۖۙ */
    public final void mo5746() {
        try {
            Handler handler = this.f17201;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // i.ym
    /* renamed from: ۦۖۚ */
    public final yq2 mo5747() {
        return null;
    }

    @Override // i.ym
    /* renamed from: ۦۖۛ */
    public final DownloadInfo mo5748() {
        return this.f17194;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0087  */
    @Override // i.ym
    /* renamed from: ۦۖۜ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo5749(float f, int i2) {
        boolean z;
        int i3;
        boolean z2;
        String str;
        DownloadInfo downloadInfo = this.f17194;
        DownloadService downloadService = this.f17196;
        if (downloadService.f17641.containsKey(downloadInfo.getUUID())) {
            if (downloadInfo.isPausingOrDeletingOrDeleted()) {
                return;
            }
            downloadInfo.setOriginalState(0);
            downloadInfo.setState(i2);
            downloadInfo.setPercent(f);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            AtomicInteger atomicInteger = new AtomicInteger(0);
            if (downloadService.f17640.get()) {
                if (!zw1.m10435(downloadService, false)) {
                    str = downloadService.m10609(atomicBoolean, sb, sb2, atomicInteger);
                    z = atomicBoolean.get();
                    i3 = atomicInteger.get();
                    z2 = true;
                    rz0.m8931(downloadService, str, sb, sb2, z2, z, i3, true);
                }
                if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext()) || !d43.m4567(downloadService.getApplicationContext()).f11148) {
                    downloadService.f17648.m4070(downloadInfo);
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    downloadService.f17648.m4068(Html.fromHtml(sb3.toString()), downloadService.m10606(sb3));
                }
                m10341(downloadInfo);
            }
            if (!d43.m4567(downloadService.getApplicationContext()).f11031) {
                rz0.m9060(downloadService, downloadInfo);
                if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
                }
                downloadService.f17648.m4070(downloadInfo);
                m10341(downloadInfo);
            }
            String m10609 = downloadService.m10609(atomicBoolean, sb, sb2, atomicInteger);
            z = atomicBoolean.get();
            i3 = atomicInteger.get();
            z2 = false;
            str = m10609;
            rz0.m8931(downloadService, str, sb, sb2, z2, z, i3, true);
            if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
            }
            downloadService.f17648.m4070(downloadInfo);
            m10341(downloadInfo);
        }
    }

    @Override // i.ym
    /* renamed from: ۦۖ۟ */
    public final void mo5750(q80 q80Var) {
        kr2 kr2Var = DownloadService.f17625;
        this.f17196.m10653(this.f17194, q80Var);
    }

    @Override // i.ym
    /* renamed from: ۦۖ۠ */
    public final void mo5751() {
        boolean z;
        boolean z2;
        int i2;
        DownloadService downloadService;
        String str;
        mo5746();
        if (m10342()) {
            return;
        }
        this.f17193 = true;
        this.f17194.setError(0);
        try {
            long j = this.f17192;
            t80.m9252().m9257().m7426(Collections.singletonList(this.f17194.getUUID()), j == 0 ? Collections.EMPTY_MAP : Collections.singletonMap(this.f17194.getUUID(), Long.valueOf(j)));
        } catch (Throwable unused) {
        }
        this.f17194.resetRetries();
        this.f17194.setState(106);
        DownloadService.m10515(this.f17196, this.f17194, this.f17192, "onerror", "not_succeeded", "Download paused");
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        boolean z3 = this.f17196.f17640.get();
        DownloadService downloadService2 = this.f17196;
        if (z3) {
            if (!zw1.m10435(downloadService2, false)) {
                DownloadService downloadService3 = this.f17196;
                str = downloadService3.m10609(atomicBoolean, sb, sb2, atomicInteger);
                z = atomicBoolean.get();
                z2 = true;
                i2 = atomicInteger.get();
                downloadService = downloadService3;
                rz0.m8931(downloadService, str, sb, sb2, z2, z, i2, true);
            }
            this.f17196.f17648.m4069(this.f17194.getUUID());
            m10341(this.f17194);
            this.f17196.m10694(this, this.f17194.getUUID());
            this.f17196.m10643();
        }
        boolean z4 = d43.m4567(downloadService2.getApplicationContext()).f11031;
        DownloadService downloadService4 = this.f17196;
        if (!z4) {
            rz0.m9060(downloadService4, this.f17194);
            this.f17196.f17648.m4069(this.f17194.getUUID());
            m10341(this.f17194);
            this.f17196.m10694(this, this.f17194.getUUID());
            this.f17196.m10643();
        }
        String m10609 = downloadService4.m10609(atomicBoolean, sb, sb2, atomicInteger);
        z = atomicBoolean.get();
        z2 = false;
        i2 = atomicInteger.get();
        downloadService = downloadService4;
        str = m10609;
        rz0.m8931(downloadService, str, sb, sb2, z2, z, i2, true);
        this.f17196.f17648.m4069(this.f17194.getUUID());
        m10341(this.f17194);
        this.f17196.m10694(this, this.f17194.getUUID());
        this.f17196.m10643();
    }

    @Override // i.ym
    /* renamed from: ۦۖۡ */
    public final void mo5752(float f) {
        DownloadService downloadService = this.f17196;
        DownloadInfo downloadInfo = this.f17194;
        if (downloadService.f17641.containsKey(downloadInfo.getUUID())) {
            if (downloadInfo.isPausingOrCancelingOrMergingNotCheckMoving()) {
                return;
            }
            downloadInfo.setState(158);
            downloadInfo.setPercent(f);
            kr2 kr2Var = DownloadService.f17625;
            downloadService.m10651(downloadInfo);
        }
    }

    @Override // i.ym
    /* renamed from: ۦۖۢ */
    public final void mo5753(boolean z, boolean z2, boolean z3) {
        DownloadInfo downloadInfo = this.f17194;
        downloadInfo.setfFmpegConcatRequired(z).setfFmpegConcatRequiredForAudio(z2).setfFmpegConcatRequiredForVideo(z3);
        m10341(downloadInfo);
    }

    @Override // i.ym
    /* renamed from: ۦۖۤ */
    public final void mo5754(int i2, boolean z) {
        try {
            DownloadInfo downloadInfo = this.f17194;
            if (downloadInfo != null) {
                downloadInfo.setThreadnum(i2, false).setAcceptRanges(z).setResume(z).setUseDBResume(true);
            }
        } catch (Exception unused) {
        }
    }

    @Override // i.ym
    /* renamed from: ۦۖۥ */
    public final void mo5755(String str, String str2) {
        DownloadService downloadService = this.f17196;
        DownloadInfo downloadInfo = this.f17194;
        downloadInfo.setDir(str);
        downloadInfo.setName(str2);
        downloadInfo.setMoved(true);
        if (downloadService.f17641.containsKey(downloadInfo.getUUID())) {
            if (downloadInfo.isPausingOrCancelingOrMergingNotCheckMoving()) {
                return;
            }
            downloadInfo.setState(158);
            downloadInfo.setPercent(100.0f);
            kr2 kr2Var = DownloadService.f17625;
            downloadService.m10651(downloadInfo);
        }
    }

    @Override // i.ym
    /* renamed from: ۦۖۦ */
    public final void mo5756(float f) {
        DownloadService downloadService = this.f17196;
        DownloadInfo downloadInfo = this.f17194;
        if (downloadService.f17641.containsKey(downloadInfo.getUUID())) {
            if (downloadInfo.isPausingOrCancelingOrMergingNotCheckMoving()) {
                return;
            }
            downloadInfo.setState(170);
            downloadInfo.setPercent(f);
            kr2 kr2Var = DownloadService.f17625;
            downloadService.m10651(downloadInfo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0187  */
    @Override // i.ym
    /* renamed from: ۦۖۧ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo5757(String str, String str2, long j, boolean z, String str3, String str4, int i2, String str5, String str6, int i3, int i4, String str7, String str8, DownloadInfo downloadInfo) {
        boolean z2;
        int i5;
        String str9;
        DownloadService downloadService;
        if (this.f17196.f17641.containsKey(this.f17194.getUUID())) {
            if (this.f17194.isPausingOrCancelingOrMergingOrMoving()) {
                return;
            }
            boolean z3 = false;
            this.f17194.setError(0);
            this.f17194.setState(103);
            this.f17194.resetRetries();
            this.f17194.setUri(str).setCookies(str7);
            this.f17194.setAudioUri(str2);
            this.f17194.setResume(z);
            this.f17194.setLength(j);
            this.f17194.setThreadCount(i4);
            this.f17194.setContentType(str5);
            this.f17194.setType(i2);
            this.f17194.setName(str4);
            this.f17194.setDir(str3);
            this.f17194.setUserAgent(downloadInfo.getUserAgent());
            this.f17194.setContentEncoding(str6);
            this.f17194.setThreadnum(i3, false);
            this.f17194.setM3u8EncryptedStream(downloadInfo.isM3u8EncryptedStream()).setM3u8(downloadInfo.isM3u8()).setSplitFileType(downloadInfo.isSplitFileType()).setLinkType(downloadInfo.getLinkType()).setSpecialType(downloadInfo.getSpecialType());
            this.f17194.setTotalPartsCount(downloadInfo.getTotalPartsCount()).setTotalPartsFinished(downloadInfo.getTotalPartsFinished()).setM3u8PartsStatus(downloadInfo.getM3u8PartsStatus()).setUseReferer(downloadInfo.getUseReferer());
            this.f17194.setConversionNeeded(downloadInfo.isConversionNeeded()).setRuntime(downloadInfo.getRuntime()).setIdentifier(downloadInfo.getIdentifier()).setAdditionalHeaders(downloadInfo.getAdditionalHeaders()).setM3u8DecryptionKeyRequired(downloadInfo.isM3u8DecryptionKeyRequired()).setInitialUrl(downloadInfo.getInitialUrl()).setAdditionalFields(downloadInfo.getAdditionalFields());
            if (!TextUtils.isEmpty(str8)) {
                this.f17194.setReferer(str8);
            }
            this.f17195 = downloadInfo.isAudioVideo() ? downloadInfo : null;
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            AtomicInteger atomicInteger = new AtomicInteger(0);
            boolean z4 = this.f17196.f17640.get();
            DownloadService downloadService2 = this.f17196;
            if (z4) {
                if (!zw1.m10435(downloadService2, false)) {
                    downloadService = this.f17196;
                    str9 = downloadService.m10609(atomicBoolean, sb, sb2, atomicInteger);
                    z2 = atomicBoolean.get();
                    i5 = atomicInteger.get();
                    z3 = true;
                    rz0.m8931(downloadService, str9, sb, sb2, z3, z2, i5, true);
                }
                if (d43.m4567(this.f17196.getApplicationContext()).m7979(this.f17196.getApplicationContext()) || !d43.m4567(this.f17196.getApplicationContext()).f11148) {
                    this.f17196.f17648.m4070(this.f17194);
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    this.f17196.f17648.m4068(Html.fromHtml(sb3.toString()), this.f17196.m10606(sb3));
                }
                m10341(this.f17194);
            }
            boolean z5 = d43.m4567(downloadService2.getApplicationContext()).f11031;
            DownloadService downloadService3 = this.f17196;
            if (!z5) {
                rz0.m9060(downloadService3, this.f17194);
                if (d43.m4567(this.f17196.getApplicationContext()).m7979(this.f17196.getApplicationContext())) {
                }
                this.f17196.f17648.m4070(this.f17194);
                m10341(this.f17194);
            }
            String m10609 = downloadService3.m10609(atomicBoolean, sb, sb2, atomicInteger);
            z2 = atomicBoolean.get();
            i5 = atomicInteger.get();
            str9 = m10609;
            downloadService = downloadService3;
            rz0.m8931(downloadService, str9, sb, sb2, z3, z2, i5, true);
            if (d43.m4567(this.f17196.getApplicationContext()).m7979(this.f17196.getApplicationContext())) {
            }
            this.f17196.f17648.m4070(this.f17194);
            m10341(this.f17194);
        }
    }

    @Override // i.ym
    /* renamed from: ۦۖۨ */
    public final void mo5758() {
        boolean z;
        boolean z2;
        int i2;
        DownloadService downloadService;
        String str;
        mo5746();
        if (m10342()) {
            return;
        }
        this.f17193 = true;
        this.f17194.resetRetries();
        this.f17194.setState(107);
        DownloadService.m10515(this.f17196, this.f17194, this.f17192, "onerror", "not_succeeded", "Download canceled");
        try {
            this.f17196.f17642.remove(this.f17194.getUUID());
        } catch (Exception unused) {
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        boolean z3 = this.f17196.f17640.get();
        DownloadService downloadService2 = this.f17196;
        if (z3) {
            if (!zw1.m10435(downloadService2, false)) {
                DownloadService downloadService3 = this.f17196;
                str = downloadService3.m10609(atomicBoolean, sb, sb2, atomicInteger);
                z = atomicBoolean.get();
                z2 = true;
                i2 = atomicInteger.get();
                downloadService = downloadService3;
                rz0.m8931(downloadService, str, sb, sb2, z2, z, i2, true);
            }
            this.f17196.f17648.m4069(this.f17194.getUUID());
            m10341(this.f17194);
            DownloadService.m10575(this.f17196, this.f17194);
            this.f17196.m10643();
        }
        boolean z4 = d43.m4567(downloadService2.getApplicationContext()).f11031;
        DownloadService downloadService4 = this.f17196;
        if (!z4) {
            rz0.m9051(downloadService4.getApplicationContext(), this.f17194);
            this.f17196.f17648.m4069(this.f17194.getUUID());
            m10341(this.f17194);
            DownloadService.m10575(this.f17196, this.f17194);
            this.f17196.m10643();
        }
        String m10609 = downloadService4.m10609(atomicBoolean, sb, sb2, atomicInteger);
        z = atomicBoolean.get();
        z2 = false;
        i2 = atomicInteger.get();
        downloadService = downloadService4;
        str = m10609;
        rz0.m8931(downloadService, str, sb, sb2, z2, z, i2, true);
        this.f17196.f17648.m4069(this.f17194.getUUID());
        m10341(this.f17194);
        DownloadService.m10575(this.f17196, this.f17194);
        this.f17196.m10643();
    }

    @Override // i.ym
    /* renamed from: ۦۖ۫ */
    public final void mo5759(float f) {
        DownloadService downloadService = this.f17196;
        DownloadInfo downloadInfo = this.f17194;
        if (downloadService.f17641.containsKey(downloadInfo.getUUID())) {
            if (downloadInfo.isPausingOrCancelingOrMergingOrMoving()) {
                return;
            }
            downloadInfo.setState(160);
            downloadInfo.setPercent(f);
            kr2 kr2Var = DownloadService.f17625;
            downloadService.m10651(downloadInfo);
        }
    }

    @Override // i.ym
    /* renamed from: ۦۖ۬ */
    public final void mo5760(ArrayList arrayList, boolean z) {
        DownloadService downloadService = this.f17196;
        String uuid = this.f17194.getUUID();
        synchronized (downloadService.f17703) {
            Integer num = (Integer) downloadService.f17703.get(uuid);
            if (num == null && downloadService.f17703.size() >= 4) {
                jk.m6318("The deletion service holds 4 cleanups");
                return;
            }
            downloadService.f17703.put(uuid, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            Intent intent = new Intent(this.f17196.getApplicationContext(), (Class<?>) TempFilesDeletionService.class);
            intent.setAction("com.turbr00t.idm:ACTION_DELETE_TEMP_FILES");
            intent.putExtra("extra_file_paths", arrayList);
            intent.putExtra("extra_fast_file_delete", z);
            intent.putExtra("extra_download_info_uuid", this.f17194.getUUID());
            try {
                try {
                    this.f17196.getApplicationContext().startService(intent);
                } catch (IllegalStateException unused) {
                    this.f17196.getApplicationContext().startForegroundService(intent);
                }
            } catch (Throwable th) {
                DownloadService.m10538(this.f17196, this.f17194.getUUID());
                throw th;
            }
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final void m10340(String str) {
        this.f17196.f17641.remove(this.f17194.getUUID(), this);
        this.f17196.m10649(this.f17192, this.f17194.getUUID(), str);
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m10341(DownloadInfo downloadInfo) {
        try {
            Intent intent = new Intent();
            intent.setAction("com.turbr00t.idm:action_download_broad_cast");
            intent.putExtra("extra_download_info", downloadInfo.clone(true));
            this.f17200.sendBroadcast(intent);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c8  */
    @Override // i.ym
    /* renamed from: ۦۗۤ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo5761(q80 q80Var, int i2, int i3) {
        boolean z;
        int i4;
        String str;
        DownloadService downloadService;
        boolean z2;
        int i5;
        int i6;
        Handler handler;
        DownloadService downloadService2 = this.f17196;
        String str2 = "id=" + this.f17194.getId() + " status=" + i2 + " retries=" + this.f17194.getRetries();
        kr2 kr2Var = DownloadService.f17625;
        downloadService2.m10614("transfer_failed", str2);
        if (m10342()) {
            mo5746();
            return;
        }
        final int i7 = 1;
        this.f17193 = true;
        boolean m4613 = d43.m4613(i2);
        if (m4613) {
            this.f17194.setOriginalState(i2);
            this.f17194.setState(145);
        }
        if (!this.f17194.isRetriedInSession() && this.f17196.f17641.containsKey(this.f17194.getUUID()) && !this.f17194.isPausingOrCancelingOrPausedOrCanceled() && !this.f17196.f17640.get()) {
            this.f17194.setRetriedInSession(true);
            DownloadService downloadService3 = this.f17196;
            ox0 m4567 = d43.m4567(downloadService3.getApplicationContext());
            String str3 = m4567.f10952 ? m4567.f11034 : "";
            ox0 m45672 = d43.m4567(this.f17196.getApplicationContext());
            downloadService3.m10642(m45672.f11006 ? m45672.f10999 : 0L, str3);
        }
        this.f17194.setExtraMessage(q80Var.getMessage()).setFlag(2, d43.m4724(q80Var));
        final int i8 = 0;
        if (!m10343(i2)) {
            mo5746();
            this.f17194.resetRetries();
            if (this.f17194.getState() == 112) {
                mo5751();
                return;
            }
            if (this.f17194.getState() == 113) {
                mo5758();
                return;
            }
            boolean z3 = (this.f17194.getState() == 106 || this.f17194.getState() == 107) ? false : true;
            if (z3 && !m4613) {
                this.f17194.setState(i2);
            }
            DownloadService.m10515(this.f17196, this.f17194, this.f17192, q80Var.f12082 == 174 ? "ontimeout" : "onerror", "not_succeeded", q80Var.getMessage());
            if (z3) {
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                AtomicInteger atomicInteger = new AtomicInteger(0);
                boolean z4 = this.f17196.f17640.get();
                DownloadService downloadService4 = this.f17196;
                if (!z4) {
                    boolean z5 = d43.m4567(downloadService4.getApplicationContext()).f11031;
                    DownloadService downloadService5 = this.f17196;
                    if (z5) {
                        rz0.m8931(downloadService5, downloadService5.m10609(atomicBoolean, sb, sb2, atomicInteger), sb, sb2, false, atomicBoolean.get(), atomicInteger.get(), true);
                    } else {
                        rz0.m9060(downloadService5, this.f17194);
                    }
                    if (d43.m4567(this.f17196.getApplicationContext()).f11032) {
                        d43.m4315(this.f17196.getApplicationContext(), this.f17196.getString(R.string.download_error, this.f17194.getName()) + ". " + q80Var.getMessage(), 1);
                    }
                } else if (!zw1.m10435(downloadService4, false)) {
                    DownloadService downloadService6 = this.f17196;
                    rz0.m8931(downloadService6, downloadService6.m10609(atomicBoolean, sb, sb2, atomicInteger), sb, sb2, true, atomicBoolean.get(), atomicInteger.get(), true);
                }
                this.f17196.f17648.m4069(this.f17194.getUUID());
                m10341(this.f17194);
            }
            this.f17196.m10643();
            return;
        }
        this.f17194.setError(i2).setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textColorSearchUrl);
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        AtomicInteger atomicInteger2 = new AtomicInteger(0);
        boolean z6 = this.f17196.f17640.get();
        DownloadService downloadService7 = this.f17196;
        if (z6) {
            if (!zw1.m10435(downloadService7, false)) {
                downloadService = this.f17196;
                str = downloadService.m10609(atomicBoolean2, sb3, sb4, atomicInteger2);
                z = atomicBoolean2.get();
                i4 = atomicInteger2.get();
                z2 = true;
                rz0.m8931(downloadService, str, sb3, sb4, z2, z, i4, true);
            }
            if (d43.m4567(this.f17196.getApplicationContext()).m7979(this.f17196.getApplicationContext()) || !d43.m4567(this.f17196.getApplicationContext()).f11148) {
                this.f17196.f17648.m4070(this.f17194);
            } else {
                StringBuilder sb5 = new StringBuilder();
                this.f17196.f17648.m4068(Html.fromHtml(sb5.toString()), this.f17196.m10606(sb5));
            }
            m10341(this.f17194);
            if (this.f17199 == null) {
                this.f17199 = new j3(this, i2, q80Var, 6);
            }
            i5 = d43.m4561(this.f17196.getApplicationContext(), false).f11022;
            i6 = q80Var.f12083;
            if (i6 != 429 || i6 == 509) {
                i5 = Math.max(Math.min(Math.max(1, this.f17194.getRetries()), 30) * 10000, i5);
            } else if (i5 < 5000 && (i2 == 128 || i2 == 129)) {
                i5 = 5000;
            }
            if (i3 <= i5) {
                i3 = i5;
            }
            handler = this.f17201;
            if (handler != null) {
                if (i3 > 0) {
                    handler.removeCallbacksAndMessages(null);
                    this.f17201.postDelayed(new Runnable(this) { // from class: i.y90

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ z90 f16646;

                        {
                            this.f16646 = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            ExecutorService executorService;
                            c90 c90Var;
                            int i9 = i8;
                            z90 z90Var = this.f16646;
                            if (i9 != 0) {
                                executorService = z90Var.f17196.f17649;
                                c90Var = new c90(z90Var.f17199, "Retry");
                            } else {
                                executorService = z90Var.f17196.f17649;
                                c90Var = new c90(z90Var.f17199, "Retry");
                            }
                            executorService.execute(c90Var);
                        }
                    }, i3);
                } else {
                    handler.post(new Runnable(this) { // from class: i.y90

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ z90 f16646;

                        {
                            this.f16646 = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            ExecutorService executorService;
                            c90 c90Var;
                            int i9 = i7;
                            z90 z90Var = this.f16646;
                            if (i9 != 0) {
                                executorService = z90Var.f17196.f17649;
                                c90Var = new c90(z90Var.f17199, "Retry");
                            } else {
                                executorService = z90Var.f17196.f17649;
                                c90Var = new c90(z90Var.f17199, "Retry");
                            }
                            executorService.execute(c90Var);
                        }
                    });
                }
            }
            this.f17193 = false;
        }
        boolean z7 = d43.m4567(downloadService7.getApplicationContext()).f11031;
        DownloadService downloadService8 = this.f17196;
        if (!z7) {
            rz0.m9060(downloadService8, this.f17194);
            if (d43.m4567(this.f17196.getApplicationContext()).m7979(this.f17196.getApplicationContext())) {
            }
            this.f17196.f17648.m4070(this.f17194);
            m10341(this.f17194);
            if (this.f17199 == null) {
            }
            i5 = d43.m4561(this.f17196.getApplicationContext(), false).f11022;
            i6 = q80Var.f12083;
            if (i6 != 429) {
            }
            i5 = Math.max(Math.min(Math.max(1, this.f17194.getRetries()), 30) * 10000, i5);
            if (i3 <= i5) {
            }
            handler = this.f17201;
            if (handler != null) {
            }
            this.f17193 = false;
        }
        String m10609 = downloadService8.m10609(atomicBoolean2, sb3, sb4, atomicInteger2);
        z = atomicBoolean2.get();
        i4 = atomicInteger2.get();
        str = m10609;
        downloadService = downloadService8;
        z2 = false;
        rz0.m8931(downloadService, str, sb3, sb4, z2, z, i4, true);
        if (d43.m4567(this.f17196.getApplicationContext()).m7979(this.f17196.getApplicationContext())) {
        }
        this.f17196.f17648.m4070(this.f17194);
        m10341(this.f17194);
        if (this.f17199 == null) {
        }
        i5 = d43.m4561(this.f17196.getApplicationContext(), false).f11022;
        i6 = q80Var.f12083;
        if (i6 != 429) {
        }
        i5 = Math.max(Math.min(Math.max(1, this.f17194.getRetries()), 30) * 10000, i5);
        if (i3 <= i5) {
        }
        handler = this.f17201;
        if (handler != null) {
        }
        this.f17193 = false;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final boolean m10342() {
        DownloadService downloadService = this.f17196;
        ConcurrentHashMap concurrentHashMap = downloadService.f17641;
        DownloadInfo downloadInfo = this.f17194;
        ym ymVar = (ym) concurrentHashMap.get(downloadInfo.getUUID());
        if (ymVar == null || ymVar.mo5748() == downloadInfo) {
            return false;
        }
        downloadService.m10614("stale_terminal_ignored", "id=" + downloadInfo.getId());
        return true;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final boolean m10343(int i2) {
        DownloadInfo downloadInfo = this.f17194;
        if (downloadInfo.isAudioVideo() && i2 == 115) {
            return false;
        }
        DownloadService downloadService = this.f17196;
        if (downloadService.f17641.get(downloadInfo.getUUID()) == this) {
            return downloadInfo.shouldRetry(i2, d43.m4561(downloadService.getApplicationContext(), false).f11026) || d43.m4567(downloadService.getApplicationContext()).m7930(i2) || (i2 == 127 && d43.m4750(downloadInfo.getUri(), downloadInfo.getReferer(), downloadInfo.getRefererOriginal()) && downloadInfo.getRetries() < 13) || ((i2 == 127 || i2 == 117) && d43.m4574(d43.m4429(downloadInfo.getReferer(), downloadInfo.getUri())) == va3.MEGA_FILE);
        }
        return false;
    }

    @Override // i.ym
    /* renamed from: ۦۗ۫ */
    public final boolean mo5762() {
        return d43.m4567(this.f17196.getApplicationContext()).f11025;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0095  */
    @Override // i.ym
    /* renamed from: ۦۗ۬ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo5763(int i2, long j, long j2, long j3) {
        String m10609;
        boolean z;
        int i3;
        DownloadInfo downloadInfo = this.f17194;
        DownloadService downloadService = this.f17196;
        if (downloadService.f17641.containsKey(downloadInfo.getUUID())) {
            if (downloadInfo.isPausingOrDeletingOrDeleted()) {
                return;
            }
            boolean z2 = false;
            downloadInfo.setOriginalState(0);
            if (j3 > 0) {
                downloadInfo.setCompletedOn(j3);
            }
            downloadInfo.setState(i2);
            downloadInfo.setFinished(j2);
            downloadInfo.setLength(j);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            AtomicInteger atomicInteger = new AtomicInteger(0);
            if (downloadService.f17640.get()) {
                if (!zw1.m10435(downloadService, false)) {
                    m10609 = downloadService.m10609(atomicBoolean, sb, sb2, atomicInteger);
                    z = atomicBoolean.get();
                    i3 = atomicInteger.get();
                    z2 = true;
                    boolean z3 = z2;
                    rz0.m8931(downloadService, m10609, sb, sb2, z3, z, i3, true);
                }
                if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext()) || !d43.m4567(downloadService.getApplicationContext()).f11148) {
                    downloadService.f17648.m4070(downloadInfo);
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    downloadService.f17648.m4068(Html.fromHtml(sb3.toString()), downloadService.m10606(sb3));
                }
                m10341(downloadInfo);
            }
            if (!d43.m4567(downloadService.getApplicationContext()).f11031) {
                rz0.m9060(downloadService, downloadInfo);
                if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
                }
                downloadService.f17648.m4070(downloadInfo);
                m10341(downloadInfo);
            }
            m10609 = downloadService.m10609(atomicBoolean, sb, sb2, atomicInteger);
            z = atomicBoolean.get();
            i3 = atomicInteger.get();
            boolean z32 = z2;
            rz0.m8931(downloadService, m10609, sb, sb2, z32, z, i3, true);
            if (d43.m4567(downloadService.getApplicationContext()).m7979(downloadService.getApplicationContext())) {
            }
            downloadService.f17648.m4070(downloadInfo);
            m10341(downloadInfo);
        }
    }
}
