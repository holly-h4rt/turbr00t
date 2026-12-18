package i;

import acr.browser.lightning.activity.BrowserLauncherInternal;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.Html;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.DownloaderForSkipEditor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l90 implements lu {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f8873;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ boolean f8874;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f8875;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ String f8876;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f8877;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f8878;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ i90 f8879;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ v90 f8880;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f8881;

    public l90(DownloadService downloadService, String str, DownloadInfo downloadInfo, i90 i90Var, ArrayList arrayList, boolean z, boolean z2, boolean z3, v90 v90Var) {
        this.f8881 = downloadService;
        this.f8876 = str;
        this.f8877 = downloadInfo;
        this.f8879 = i90Var;
        this.f8878 = arrayList;
        this.f8873 = z;
        this.f8874 = z2;
        this.f8875 = z3;
        this.f8880 = v90Var;
    }

    @Override // i.lu
    public final boolean isDataUsageExceededLimitInCurrentSession() {
        DownloadService downloadService = this.f8881;
        return downloadService.m10634(downloadService.m10607());
    }

    @Override // i.lu
    public final boolean isLowBattery(Context context) {
        return this.f8881.m10632(context);
    }

    @Override // i.lu
    public final void onConnectCanceled() {
        DownloadService downloadService = this.f8881;
        downloadService.O.decrementAndGet();
        if (downloadService.f17641.size() == 0 && downloadService.f17643.m10272() == 0) {
            downloadService.m10693();
        }
    }

    @Override // i.lu
    public final void onConnectFailed(final q80 q80Var, final int i2, final long j) {
        p7 m8078 = p7.m8078();
        final boolean z = this.f8874;
        final DownloadInfo downloadInfo = this.f8877;
        final boolean z2 = this.f8875;
        m8078.m8117(new Runnable() { // from class: i.k90
            /* JADX WARN: Code restructure failed: missing block: B:20:0x007a, code lost:
            
                if (i.f30.m5290(r2, true) != false) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
            
                i.d43.m4535(r2.getApplicationContext(), 200);
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
            
                if (i.f30.m5290(r2, true) != false) goto L23;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                p7 m80782;
                j90 j90Var;
                l90 l90Var = l90.this;
                DownloadService downloadService = l90Var.f8881;
                int i3 = i2;
                boolean z3 = z;
                DownloadInfo downloadInfo2 = downloadInfo;
                if (i3 != 117) {
                    if (z3) {
                    }
                    if (z3) {
                        d43.m4315(downloadService.getApplicationContext(), Html.fromHtml(q80Var.m8371(downloadService, false, j, downloadInfo2)), 1);
                    }
                    m80782 = p7.m8078();
                    j90Var = new j90(l90Var, 2);
                } else if (d43.m4567(downloadService.getApplicationContext()).f11015) {
                    if (z3) {
                        if (f30.m5290(downloadService, true)) {
                            Context applicationContext = downloadService.getApplicationContext();
                            ox0 m4567 = d43.m4567(downloadService.getApplicationContext());
                            d43.m4535(applicationContext, m4567.f11006 ? m4567.f10999 : 0L);
                        }
                        Intent putExtra = new Intent(downloadService.getApplicationContext(), (Class<?>) BrowserLauncherInternal.class).addFlags(268435456).putExtra("extra_called_from_within_app", true).putExtra("extra_download_info_list", new ArrayList(Collections.singletonList(downloadInfo2.clone(true))));
                        kr2 kr2Var = DownloadService.f17625;
                        downloadService.m10671(putExtra);
                    }
                    m80782 = p7.m8078();
                    j90Var = new j90(l90Var, 1);
                } else {
                    if (z3) {
                    }
                    if (z3 && (!z2 || !d43.m4567(downloadService.getApplicationContext()).f11378)) {
                        d43.m4315(downloadService.getApplicationContext(), Html.fromHtml(q80Var.m8371(downloadService, false, j, downloadInfo2)), 1);
                    }
                    m80782 = p7.m8078();
                    j90Var = new j90(l90Var, 2);
                }
                m80782.m8118(j90Var, 3500L);
            }
        });
    }

    @Override // i.lu
    public final void onConnectPaused() {
        DownloadService downloadService = this.f8881;
        downloadService.O.decrementAndGet();
        if (downloadService.f17641.size() == 0 && downloadService.f17643.m10272() == 0) {
            downloadService.m10693();
        }
    }

    @Override // i.lu
    public final void onConnectTorrent(String str) {
    }

    @Override // i.lu
    public final void onConnected(String str, String str2, String str3, long j, long j2, boolean z, String str4, int i2, String str5, String str6, ArrayList arrayList, boolean z2, String str7, int i3, String str8, int i4, int i5, String str9, boolean z3, double d, boolean z4, boolean z5, boolean z6, int i6, String str10, String str11, boolean z7, String str12, String str13) {
        HashSet hashSet;
        HashSet hashSet2;
        HashSet hashSet3;
        Context applicationContext;
        String m7897;
        DownloadInfo downloadInfo = this.f8877;
        downloadInfo.setUri(str).setCookies(str8);
        downloadInfo.setAudioUri(str2);
        downloadInfo.setContentEncoding(str6);
        downloadInfo.setUserAgent(str3);
        downloadInfo.setType(i2).setConversionNeeded(z3).setRuntime(d).setM3u8(z2).setIdentifier(str10).setAdditionalHeaders(str11).setM3u8DecryptionKeyRequired(z7).setInitialUrl(str12).setAdditionalFields(str13);
        if (!TextUtils.isEmpty(str7)) {
            downloadInfo.setReferer(str7);
        }
        downloadInfo.setUseReferer(i3).setLinkType(i4).setSpecialType(i5);
        downloadInfo.setM3u8EncryptedStream(z5).setSplitFileType(z6).setTotalPartsCount(i6);
        boolean z8 = d43.f4106.get();
        DownloadService downloadService = this.f8881;
        int i7 = 0;
        int i8 = 1;
        if (z8 && ((!d43.m4749(str4) && str4.toLowerCase(Locale.ROOT).endsWith(".torrent")) || (!d43.m4749(str5) && str5.equalsIgnoreCase("application/x-bittorrent")))) {
            if (!downloadInfo.isTorrent()) {
                Torrent torrent = new Torrent();
                torrent.setSequential(d43.m4567(downloadService.getApplicationContext()).f11080);
                downloadInfo.setType(8);
                downloadInfo.setDir(d43.m4505(downloadService.getApplicationContext(), d43.m4567(downloadService.getApplicationContext()).m7897(), 8, false));
                downloadInfo.setTorrent(torrent);
            }
            zi0 zi0Var = new zi0(downloadService, downloadInfo.getUri(), downloadInfo.getRefererAny(), downloadInfo.getTorrent().getTorrentFile(), this.f8879, downloadInfo.isProxy());
            zi0Var.f17328 = true;
            downloadService.f17667.execute(zi0Var);
            return;
        }
        if (d43.m4749(downloadInfo.getName())) {
            if (d43.m4749(d43.m4567(downloadService.getApplicationContext()).m7897())) {
                applicationContext = downloadService.getApplicationContext();
                m7897 = d43.m4601();
            } else {
                applicationContext = downloadService.getApplicationContext();
                m7897 = d43.m4567(downloadService.getApplicationContext()).m7897();
            }
            downloadInfo.setDir(d43.m4505(applicationContext, m7897, downloadInfo.getType(), downloadInfo.isHidden()));
        }
        downloadInfo.resetDynamicData(true, false);
        downloadInfo.setName(str4);
        downloadInfo.setAcceptRanges(z);
        downloadInfo.setLength(j2);
        downloadInfo.setResume(z);
        downloadInfo.setContentType(str5);
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ThreadInfo) it.next()).m2644(downloadInfo.getUUID());
            }
        }
        boolean m7448 = ((mz) t80.m9252().f13863).m7448(str);
        boolean fileExists = downloadInfo.fileExists(new zi2(), 0L);
        boolean m4423 = d43.m4423(downloadInfo.getFile());
        boolean z9 = m7448 && ((hashSet2 = d43.m4567(downloadService.getApplicationContext()).f11298) == null || hashSet2.contains(0) || (((hashSet3 = d43.m4567(downloadService.getApplicationContext()).f11298) == null || hashSet3.contains(1)) && !m4423));
        if (this.f8878.size() == 1 && (z9 || (fileExists && ((hashSet = d43.m4567(downloadService.getApplicationContext()).f11298) == null || hashSet.contains(2))))) {
            Intent putExtra = new Intent(downloadService.getApplicationContext(), (Class<?>) DownloaderForSkipEditor.class).addFlags(268435456).setData(Uri.parse(str)).putExtra("secure_uri", this.f8873);
            putExtra.putExtra("extra_download_info", downloadInfo);
            putExtra.putExtra("extra_thread_infos", arrayList);
            putExtra.putExtra("extra_download_link_exists", m7448);
            if (z9) {
                fileExists = m4423;
            }
            putExtra.putExtra("extra_file_exists", fileExists);
            putExtra.putExtra("extra_download_file", true);
            kr2 kr2Var = DownloadService.f17625;
            downloadService.m10671(putExtra);
            p7.m8078().m8118(new j90(this, i7), 3500L);
            return;
        }
        boolean z10 = this.f8875;
        boolean z11 = this.f8874;
        if (m7448) {
            p7.m8078().m8117(new f90(this, z11, z10, i8));
            return;
        }
        if (fileExists) {
            downloadService.getApplicationContext();
            downloadInfo.setName(d43.m4506(downloadInfo, true));
        }
        t80.m9252().m9257().m7414(downloadInfo, z11);
        if (d43.m4567(downloadService.getApplicationContext()).f11013) {
            z4 z4Var = new z4(27, this, downloadInfo);
            kr2 kr2Var2 = DownloadService.f17625;
            downloadService.m10655(this.f8880, z4Var);
        } else {
            kr2 kr2Var3 = DownloadService.f17625;
            downloadService.m10657(downloadInfo);
        }
        p7.m8078().m8117(new g90(this, z11, z10, downloadInfo, 2));
    }

    @Override // i.lu
    public final void onConnecting() {
    }

    @Override // i.lu
    public final void onCreateFile(long j, long j2) {
    }

    @Override // i.lu
    public final void onM3u8Connected(List list, long j, int i2, String str, int i3, int i4) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 0) {
            vb1 vb1Var = (vb1) arrayList.get(0);
            String m9632 = vb1Var.m9632(true);
            String m9638 = vb1Var.m9638();
            long j2 = vb1Var.f15136;
            String m9641 = vb1Var.m9641();
            int m9642 = vb1Var.m9642();
            String str2 = vb1Var.f15138;
            ArrayList arrayList2 = vb1Var.f15139;
            boolean m9635 = vb1Var.m9635();
            double d = vb1Var.f15122;
            boolean m9628 = vb1Var.m9628();
            boolean z = vb1Var.f15135;
            ArrayList arrayList3 = vb1Var.f15139;
            onConnected(m9632, m9638, this.f8876, j, j2, true, m9641, m9642, str2, null, arrayList2, true, null, i2, str, i3, i4, null, m9635, d, false, m9628, z, arrayList3 != null ? arrayList3.size() : 0, vb1Var.f15142, vb1Var.f15147, vb1Var.f15148, null, null);
        }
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
}
