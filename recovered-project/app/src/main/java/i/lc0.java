package i;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.Downloader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lc0 extends xg0 {
    public final String O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final boolean f8914;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final ArrayList f8915;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final Set f8916;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f8917;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f8918;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final String f8919;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f8920;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final /* synthetic */ Downloader f8921;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final boolean f8922;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final boolean f8923;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public String f8924;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public String f8926;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final String f8927;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final TreeMap f8928;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final String f8930;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final ei1 f8931;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public mi1 f8932;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final AtomicReference f8925 = new AtomicReference();

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f8929 = 0;

    public lc0(Downloader downloader, int i2, Set set, ArrayList arrayList, boolean z, boolean z2, String str, boolean z3, String str2, String str3, String str4, TreeMap treeMap, boolean z4, boolean z5) {
        this.f8921 = downloader;
        this.f8917 = i2;
        this.f8915 = arrayList;
        this.f8916 = set;
        this.f8918 = z;
        this.f8920 = z2;
        this.f8919 = d43.m4429(str, d43.m4567(downloader.getApplicationContext()).m7897());
        this.f8914 = z3;
        this.f8930 = str2;
        this.f8927 = str3;
        this.O = str4;
        this.f8928 = treeMap;
        this.f8922 = z4;
        this.f8923 = z5;
        this.f8931 = new ei1(downloader).autoDismiss(false).cancelable(false).progress(true, 0).title(downloader.getString(z3 ? R.string.downloading : R.string.working)).content(downloader.getString(R.string.please_wait)).positiveText(downloader.getString(R.string.action_cancel)).onPositive(new z80(this, 6));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m6756(ArrayList arrayList, String str) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            s80 s80Var = (s80) it.next();
            DownloadInfo downloadInfo = s80Var.f13383;
            if (downloadInfo != null && downloadInfo.isTorrent() && d43.m4339(s80Var.f13383.getHash(), str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0205 A[Catch: all -> 0x060f, TryCatch #11 {all -> 0x060f, blocks: (B:3:0x0003, B:6:0x0019, B:7:0x001d, B:9:0x0023, B:11:0x002f, B:13:0x0039, B:16:0x0201, B:18:0x0205, B:19:0x0220, B:21:0x022e, B:22:0x0245, B:24:0x024b, B:28:0x020b, B:87:0x048e, B:89:0x0494, B:101:0x050a, B:103:0x0511, B:111:0x0536, B:113:0x053c, B:114:0x0542, B:116:0x054f, B:139:0x059e, B:141:0x05a4, B:142:0x05b4, B:165:0x05d3, B:171:0x05d7, B:172:0x05da, B:173:0x05db, B:175:0x05df, B:178:0x05f0, B:180:0x05e7, B:181:0x05f3, B:184:0x0600, B:187:0x025b, B:188:0x0261, B:190:0x0267, B:192:0x0273, B:194:0x0439, B:196:0x043d, B:197:0x045e, B:199:0x046c, B:200:0x0483, B:202:0x0489, B:206:0x0443, B:137:0x059a, B:138:0x059d, B:152:0x05ce, B:153:0x05d1, B:91:0x049b, B:92:0x049f, B:94:0x04a5, B:96:0x04b9, B:98:0x04e8), top: B:2:0x0003, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x022e A[Catch: all -> 0x060f, TryCatch #11 {all -> 0x060f, blocks: (B:3:0x0003, B:6:0x0019, B:7:0x001d, B:9:0x0023, B:11:0x002f, B:13:0x0039, B:16:0x0201, B:18:0x0205, B:19:0x0220, B:21:0x022e, B:22:0x0245, B:24:0x024b, B:28:0x020b, B:87:0x048e, B:89:0x0494, B:101:0x050a, B:103:0x0511, B:111:0x0536, B:113:0x053c, B:114:0x0542, B:116:0x054f, B:139:0x059e, B:141:0x05a4, B:142:0x05b4, B:165:0x05d3, B:171:0x05d7, B:172:0x05da, B:173:0x05db, B:175:0x05df, B:178:0x05f0, B:180:0x05e7, B:181:0x05f3, B:184:0x0600, B:187:0x025b, B:188:0x0261, B:190:0x0267, B:192:0x0273, B:194:0x0439, B:196:0x043d, B:197:0x045e, B:199:0x046c, B:200:0x0483, B:202:0x0489, B:206:0x0443, B:137:0x059a, B:138:0x059d, B:152:0x05ce, B:153:0x05d1, B:91:0x049b, B:92:0x049f, B:94:0x04a5, B:96:0x04b9, B:98:0x04e8), top: B:2:0x0003, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x024b A[Catch: all -> 0x060f, TryCatch #11 {all -> 0x060f, blocks: (B:3:0x0003, B:6:0x0019, B:7:0x001d, B:9:0x0023, B:11:0x002f, B:13:0x0039, B:16:0x0201, B:18:0x0205, B:19:0x0220, B:21:0x022e, B:22:0x0245, B:24:0x024b, B:28:0x020b, B:87:0x048e, B:89:0x0494, B:101:0x050a, B:103:0x0511, B:111:0x0536, B:113:0x053c, B:114:0x0542, B:116:0x054f, B:139:0x059e, B:141:0x05a4, B:142:0x05b4, B:165:0x05d3, B:171:0x05d7, B:172:0x05da, B:173:0x05db, B:175:0x05df, B:178:0x05f0, B:180:0x05e7, B:181:0x05f3, B:184:0x0600, B:187:0x025b, B:188:0x0261, B:190:0x0267, B:192:0x0273, B:194:0x0439, B:196:0x043d, B:197:0x045e, B:199:0x046c, B:200:0x0483, B:202:0x0489, B:206:0x0443, B:137:0x059a, B:138:0x059d, B:152:0x05ce, B:153:0x05d1, B:91:0x049b, B:92:0x049f, B:94:0x04a5, B:96:0x04b9, B:98:0x04e8), top: B:2:0x0003, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0251 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x020b A[Catch: all -> 0x060f, TryCatch #11 {all -> 0x060f, blocks: (B:3:0x0003, B:6:0x0019, B:7:0x001d, B:9:0x0023, B:11:0x002f, B:13:0x0039, B:16:0x0201, B:18:0x0205, B:19:0x0220, B:21:0x022e, B:22:0x0245, B:24:0x024b, B:28:0x020b, B:87:0x048e, B:89:0x0494, B:101:0x050a, B:103:0x0511, B:111:0x0536, B:113:0x053c, B:114:0x0542, B:116:0x054f, B:139:0x059e, B:141:0x05a4, B:142:0x05b4, B:165:0x05d3, B:171:0x05d7, B:172:0x05da, B:173:0x05db, B:175:0x05df, B:178:0x05f0, B:180:0x05e7, B:181:0x05f3, B:184:0x0600, B:187:0x025b, B:188:0x0261, B:190:0x0267, B:192:0x0273, B:194:0x0439, B:196:0x043d, B:197:0x045e, B:199:0x046c, B:200:0x0483, B:202:0x0489, B:206:0x0443, B:137:0x059a, B:138:0x059d, B:152:0x05ce, B:153:0x05d1, B:91:0x049b, B:92:0x049f, B:94:0x04a5, B:96:0x04b9, B:98:0x04e8), top: B:2:0x0003, inners: #1, #4 }] */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        long j;
        s80 s80Var;
        SQLiteDatabase sQLiteDatabase;
        long j2;
        lx0 lx0Var;
        s80 s80Var2;
        try {
            ArrayList arrayList = new ArrayList();
            long currentTimeMillis = System.currentTimeMillis();
            boolean z = this.f8918;
            ArrayList arrayList2 = this.f8915;
            boolean z2 = true;
            int i2 = 7;
            long j3 = 1;
            if (!z) {
                j = 1;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    p11 p11Var = (p11) it.next();
                    if (isCancelled()) {
                        break;
                    }
                    DownloadInfo dir = new DownloadInfo(true).setUri(p11Var.f11445).setName(p11Var.f11444).setSecureUri(this.f8922).setDir(d43.m4505(this.f8921.getApplicationContext(), this.f8919, 7, false));
                    dir.setWifiOnly(d43.m4561(this.f8921.getApplicationContext(), false).f11001).setRetry(d43.m4561(this.f8921.getApplicationContext(), false).f11024).setMaxRetries(d43.m4561(this.f8921.getApplicationContext(), false).f11026).setProxy(this.f8923).setAddedOn(currentTimeMillis).setThreadnum(d43.m4561(this.f8921.getApplicationContext(), false).f11066, true).setDefaultLimits(this.f8921.getApplicationContext());
                    currentTimeMillis++;
                    dir.setCookies(this.f8930);
                    dir.setReferer(this.O);
                    dir.setUserAgent(this.f8927);
                    dir.setAdditionalHeaders(d43.m4459(this.f8928));
                    if (d43.f4106.get()) {
                        try {
                            lx0 lx0Var2 = new lx0(p11Var.f11445);
                            if (lx0Var2.m7014() && lx0Var2.m7024()) {
                                TorrentInfo torrentInfo = new TorrentInfo(lx0Var2.m7038());
                                if (torrentInfo.isValid() && !m6756(arrayList, z41.m10297(torrentInfo))) {
                                    DownloadInfo m7709 = ((om2) t80.m9252().m9257().f9939).m7709(z41.m10297(torrentInfo));
                                    if (m7709 == null) {
                                        Torrent torrent = new Torrent();
                                        torrent.setHash(z41.m10297(torrentInfo));
                                        dir.setName(torrentInfo.name());
                                        dir.setLength(torrentInfo.totalSize());
                                        torrent.setSequential(d43.m4567(this.f8921.getApplicationContext()).f11080);
                                        dir.setDir(d43.m4505(this.f8921.getApplicationContext(), this.f8919, 8, false));
                                        dir.setTorrent(torrent);
                                        if (!isCancelled()) {
                                            arrayList.add(new s80(dir, null));
                                            d43.m4322(torrent.getTorrentFile(), lx0Var2);
                                        }
                                    } else if (this.f8914 && !isCancelled()) {
                                        s80Var = new s80(m7709, null);
                                        arrayList.add(s80Var);
                                    }
                                }
                            } else {
                                Uri parse = Uri.parse(p11Var.f11445);
                                if (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("magnet")) {
                                    Torrent torrent2 = new Torrent();
                                    dir.setTorrent(torrent2);
                                    d43.m4224(dir);
                                    if (!m6756(arrayList, dir.getHash())) {
                                        DownloadInfo m77092 = ((om2) t80.m9252().m9257().f9939).m7709(dir.getHash());
                                        if (m77092 == null) {
                                            torrent2.setSequential(d43.m4567(this.f8921.getApplicationContext()).f11080);
                                            dir.setDir(d43.m4505(this.f8921.getApplicationContext(), this.f8919, 8, false));
                                            if (!isCancelled()) {
                                                s80Var = new s80(dir, null);
                                                arrayList.add(s80Var);
                                            }
                                        } else if (this.f8914 && !isCancelled()) {
                                            s80Var = new s80(m77092, null);
                                            arrayList.add(s80Var);
                                        }
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    s80 s80Var3 = this.f8920 ? new s80(dir, null) : Downloader.m10703(this.f8921, dir, this.f8919, new AtomicBoolean(), getCancelledFlag(), this.f8925);
                    if (!d43.m4567(this.f8921.getApplicationContext()).f11004) {
                        s80Var3.f13383.setDir(d43.m4505(this.f8921.getApplicationContext(), this.f8919, s80Var3.f13383.getType(), false));
                    }
                    if (!isCancelled()) {
                        arrayList.add(s80Var3);
                    }
                }
            } else {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    p11 p11Var2 = (p11) it2.next();
                    if (isCancelled()) {
                        break;
                    }
                    if (!this.f8916.contains(p11Var2.f11445)) {
                        DownloadInfo dir2 = new DownloadInfo(z2).setUri(p11Var2.f11445).setName(p11Var2.f11444).setSecureUri(this.f8922).setDir(d43.m4505(this.f8921.getApplicationContext(), this.f8919, i2, false));
                        dir2.setWifiOnly(d43.m4561(this.f8921.getApplicationContext(), false).f11001).setRetry(d43.m4561(this.f8921.getApplicationContext(), false).f11024).setMaxRetries(d43.m4561(this.f8921.getApplicationContext(), false).f11026).setProxy(this.f8923).setAddedOn(currentTimeMillis).setThreadnum(d43.m4561(this.f8921.getApplicationContext(), false).f11066, z2).setDefaultLimits(this.f8921.getApplicationContext());
                        currentTimeMillis += j3;
                        dir2.setCookies(this.f8930);
                        dir2.setReferer(this.O);
                        dir2.setUserAgent(this.f8927);
                        dir2.setAdditionalHeaders(d43.m4459(this.f8928));
                        if (d43.f4106.get()) {
                            try {
                                lx0Var = new lx0(p11Var2.f11445);
                            } catch (Throwable unused2) {
                            }
                            if (lx0Var.m7014() && lx0Var.m7024()) {
                                TorrentInfo torrentInfo2 = new TorrentInfo(lx0Var.m7038());
                                if (torrentInfo2.isValid() && !m6756(arrayList, z41.m10297(torrentInfo2))) {
                                    j2 = j3;
                                    try {
                                        DownloadInfo m77093 = ((om2) t80.m9252().m9257().f9939).m7709(z41.m10297(torrentInfo2));
                                        if (m77093 == null) {
                                            Torrent torrent3 = new Torrent();
                                            torrent3.setHash(z41.m10297(torrentInfo2));
                                            dir2.setName(torrentInfo2.name());
                                            dir2.setLength(torrentInfo2.totalSize());
                                            torrent3.setSequential(d43.m4567(this.f8921.getApplicationContext()).f11080);
                                            dir2.setDir(d43.m4505(this.f8921.getApplicationContext(), this.f8919, 8, false));
                                            dir2.setTorrent(torrent3);
                                            if (!isCancelled()) {
                                                arrayList.add(new s80(dir2, null));
                                                d43.m4322(torrent3.getTorrentFile(), lx0Var);
                                            }
                                        } else if (this.f8914 && !isCancelled()) {
                                            s80Var2 = new s80(m77093, null);
                                            arrayList.add(s80Var2);
                                        }
                                    } catch (Throwable unused3) {
                                    }
                                }
                            } else {
                                j2 = j3;
                                Uri parse2 = Uri.parse(p11Var2.f11445);
                                if (parse2 != null && parse2.getScheme() != null && parse2.getScheme().equalsIgnoreCase("magnet")) {
                                    Torrent torrent4 = new Torrent();
                                    dir2.setTorrent(torrent4);
                                    d43.m4224(dir2);
                                    if (!m6756(arrayList, dir2.getHash())) {
                                        DownloadInfo m77094 = ((om2) t80.m9252().m9257().f9939).m7709(dir2.getHash());
                                        if (m77094 == null) {
                                            torrent4.setSequential(d43.m4567(this.f8921.getApplicationContext()).f11080);
                                            dir2.setDir(d43.m4505(this.f8921.getApplicationContext(), this.f8919, 8, false));
                                            if (!isCancelled()) {
                                                s80Var2 = new s80(dir2, null);
                                                arrayList.add(s80Var2);
                                            }
                                        } else if (this.f8914 && !isCancelled()) {
                                            s80Var2 = new s80(m77094, null);
                                            arrayList.add(s80Var2);
                                        }
                                    }
                                }
                                s80 s80Var4 = !this.f8920 ? new s80(dir2, null) : Downloader.m10703(this.f8921, dir2, this.f8919, new AtomicBoolean(), getCancelledFlag(), this.f8925);
                                if (!d43.m4567(this.f8921.getApplicationContext()).f11004) {
                                    s80Var4.f13383.setDir(d43.m4505(this.f8921.getApplicationContext(), this.f8919, s80Var4.f13383.getType(), false));
                                }
                                if (isCancelled()) {
                                    arrayList.add(s80Var4);
                                }
                            }
                            j3 = j2;
                            z2 = true;
                            i2 = 7;
                        }
                        j2 = j3;
                        if (!this.f8920) {
                        }
                        if (!d43.m4567(this.f8921.getApplicationContext()).f11004) {
                        }
                        if (isCancelled()) {
                        }
                        j3 = j2;
                        z2 = true;
                        i2 = 7;
                    }
                    j2 = j3;
                    j3 = j2;
                    z2 = true;
                    i2 = 7;
                }
                j = j3;
            }
            if (!isCancelled()) {
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                try {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        s80 s80Var5 = (s80) it3.next();
                        Set set = (Set) treeMap.get(s80Var5.f13383.getDir());
                        if (set == null) {
                            set = mz.m7342(this.f8921.getApplicationContext()).m7380(s80Var5.f13383.getDir(), null);
                            treeMap.put(s80Var5.f13383.getDir(), set);
                            set.addAll(new lx0(s80Var5.f13383.getDir()).m7028());
                        }
                        DownloadInfo downloadInfo = s80Var5.f13383;
                        this.f8921.getApplicationContext();
                        downloadInfo.setName(d43.m4507(s80Var5.f13383, false, set));
                        set.add(Integer.valueOf(d43.m4421(s80Var5.f13383.getName())));
                    }
                    treeMap.clear();
                    int i3 = this.f8917;
                    if (i3 >= 0) {
                        Collections.sort(arrayList, new o80(i3, 3));
                    }
                    try {
                        long currentTimeMillis2 = System.currentTimeMillis();
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            ((s80) it4.next()).f13383.setAddedOn(currentTimeMillis2);
                            currentTimeMillis2 += j;
                        }
                    } catch (Throwable unused4) {
                    }
                    ArrayList arrayList3 = new ArrayList(this.f8914 ? arrayList.size() : 0);
                    try {
                        synchronized (mz.m7342(this.f8921.getApplicationContext())) {
                            try {
                                sQLiteDatabase = mz.m7342(this.f8921.getApplicationContext()).m7396();
                                try {
                                    sQLiteDatabase.beginTransaction();
                                    qm qmVar = new qm(true, (xw0) this);
                                    Iterator it5 = arrayList.iterator();
                                    while (it5.hasNext()) {
                                        s80 s80Var6 = (s80) it5.next();
                                        qmVar.m8657(s80Var6);
                                        if (this.f8914) {
                                            arrayList3.add(s80Var6.f13383);
                                        }
                                    }
                                    qmVar.m8645(true);
                                    if (!isCancelled()) {
                                        sQLiteDatabase.setTransactionSuccessful();
                                    }
                                    this.f8929 = arrayList.size();
                                    try {
                                        sQLiteDatabase.endTransaction();
                                    } catch (Throwable unused5) {
                                    }
                                    arrayList.clear();
                                } catch (Throwable th) {
                                    th = th;
                                    if (sQLiteDatabase != null) {
                                        try {
                                            sQLiteDatabase.endTransaction();
                                        } catch (Throwable unused6) {
                                        }
                                    }
                                    arrayList.clear();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                sQLiteDatabase = null;
                            }
                        }
                        if (arrayList3.size() > 0) {
                            DownloadService.m10554(this.f8921.getApplicationContext(), arrayList3, false, R.id.date_asc);
                            arrayList3.clear();
                        } else if (this.f8929 > 0) {
                            try {
                                this.f8921.sendBroadcast(new Intent("com.turbr00t.idm:ACTION_DOWNLOAD_ROW_INSERTED"));
                            } catch (Throwable unused7) {
                            }
                        }
                    } finally {
                    }
                } catch (Throwable th3) {
                    treeMap.clear();
                    throw th3;
                }
            }
            int i4 = this.f8929;
            if (i4 == 0) {
                this.f8926 = isCancelled() ? null : this.f8921.getString(R.string.no_link_imported);
            } else {
                this.f8924 = this.f8921.getString(this.f8914 ? R.string.n_links_downloaded : R.string.n_links_added, Integer.valueOf(i4));
            }
        } catch (Throwable th4) {
            this.f8926 = th4.getMessage();
        }
        return null;
    }

    @Override // i.xg0
    public final void onCancelled(Object obj, Throwable th) {
        boolean m4749 = d43.m4749(this.f8926);
        Downloader downloader = this.f8921;
        if (!m4749) {
            d43.m4315(downloader.getApplicationContext(), this.f8926, 1);
        } else if (!d43.m4749(this.f8924)) {
            d43.m4244(downloader.getApplicationContext(), this.f8924, 1);
        } else if (!isCancelled()) {
            d43.m4244(downloader.getApplicationContext(), downloader.getString(R.string.import_complete), 1);
        }
        downloader.finish();
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        try {
            this.f8932.dismiss();
        } catch (Throwable unused) {
        }
        boolean m4749 = d43.m4749(this.f8926);
        Downloader downloader = this.f8921;
        if (!m4749) {
            d43.m4315(downloader.getApplicationContext(), this.f8926, 1);
        } else if (!d43.m4749(this.f8924)) {
            d43.m4244(downloader.getApplicationContext(), this.f8924, 1);
        } else if (!isCancelled()) {
            d43.m4244(downloader.getApplicationContext(), downloader.getString(R.string.import_complete), 1);
        }
        downloader.finish();
    }

    @Override // i.xg0
    public final void onPreExecute() {
        this.f8932 = this.f8931.show();
    }
}
