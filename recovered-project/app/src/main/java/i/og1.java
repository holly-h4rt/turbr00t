package i;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class og1 extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final String f10707;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean f10708;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final ArrayList f10709;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f10710;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f10711;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean f10712;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f10713;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public String f10714;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public String f10715;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public mi1 f10716;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f10717;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final AtomicReference f10718 = new AtomicReference();

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f10719 = 0;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Set f10720;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final ei1 f10721;

    public og1(MainActivity mainActivity, boolean z, int i2, Set set, ArrayList arrayList, boolean z2, boolean z3, String str, boolean z4) {
        this.f10717 = mainActivity;
        this.f10710 = i2;
        this.f10711 = z;
        this.f10709 = arrayList;
        this.f10720 = set;
        this.f10713 = z2;
        this.f10712 = z3;
        this.f10707 = d43.m4429(str, d43.m4567(mainActivity.getApplicationContext()).m7897());
        this.f10708 = z4;
        this.f10721 = new ei1(mainActivity).autoDismiss(false).cancelable(false).progress(true, 0).title(mainActivity.getString(z4 ? R.string.downloading : R.string.importing)).content(mainActivity.getString(R.string.please_wait)).positiveText(mainActivity.getString(R.string.action_cancel)).onPositive(new le1(this, 3));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m7656(ArrayList arrayList, String str) {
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x01f3 A[Catch: all -> 0x05e7, TryCatch #3 {all -> 0x05e7, blocks: (B:3:0x0003, B:6:0x0019, B:7:0x001d, B:9:0x0023, B:11:0x002f, B:13:0x0039, B:16:0x01ef, B:18:0x01f3, B:19:0x0212, B:21:0x0220, B:22:0x0237, B:24:0x023d, B:28:0x01f9, B:87:0x0470, B:89:0x0476, B:101:0x04ec, B:103:0x04f3, B:113:0x0518, B:115:0x051e, B:116:0x0524, B:118:0x0531, B:141:0x0580, B:143:0x0586, B:161:0x05a4, B:165:0x05a8, B:166:0x05ab, B:167:0x05ac, B:169:0x05b0, B:172:0x05c1, B:174:0x05b8, B:175:0x05c4, B:177:0x024d, B:178:0x0253, B:180:0x0259, B:182:0x0265, B:184:0x0419, B:186:0x041d, B:187:0x0440, B:189:0x044e, B:190:0x0465, B:192:0x046b, B:196:0x0423, B:139:0x057c, B:140:0x057f, B:148:0x059f, B:149:0x05a2, B:91:0x047d, B:92:0x0481, B:94:0x0487, B:96:0x049b, B:98:0x04ca), top: B:2:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0220 A[Catch: all -> 0x05e7, TryCatch #3 {all -> 0x05e7, blocks: (B:3:0x0003, B:6:0x0019, B:7:0x001d, B:9:0x0023, B:11:0x002f, B:13:0x0039, B:16:0x01ef, B:18:0x01f3, B:19:0x0212, B:21:0x0220, B:22:0x0237, B:24:0x023d, B:28:0x01f9, B:87:0x0470, B:89:0x0476, B:101:0x04ec, B:103:0x04f3, B:113:0x0518, B:115:0x051e, B:116:0x0524, B:118:0x0531, B:141:0x0580, B:143:0x0586, B:161:0x05a4, B:165:0x05a8, B:166:0x05ab, B:167:0x05ac, B:169:0x05b0, B:172:0x05c1, B:174:0x05b8, B:175:0x05c4, B:177:0x024d, B:178:0x0253, B:180:0x0259, B:182:0x0265, B:184:0x0419, B:186:0x041d, B:187:0x0440, B:189:0x044e, B:190:0x0465, B:192:0x046b, B:196:0x0423, B:139:0x057c, B:140:0x057f, B:148:0x059f, B:149:0x05a2, B:91:0x047d, B:92:0x0481, B:94:0x0487, B:96:0x049b, B:98:0x04ca), top: B:2:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x023d A[Catch: all -> 0x05e7, TryCatch #3 {all -> 0x05e7, blocks: (B:3:0x0003, B:6:0x0019, B:7:0x001d, B:9:0x0023, B:11:0x002f, B:13:0x0039, B:16:0x01ef, B:18:0x01f3, B:19:0x0212, B:21:0x0220, B:22:0x0237, B:24:0x023d, B:28:0x01f9, B:87:0x0470, B:89:0x0476, B:101:0x04ec, B:103:0x04f3, B:113:0x0518, B:115:0x051e, B:116:0x0524, B:118:0x0531, B:141:0x0580, B:143:0x0586, B:161:0x05a4, B:165:0x05a8, B:166:0x05ab, B:167:0x05ac, B:169:0x05b0, B:172:0x05c1, B:174:0x05b8, B:175:0x05c4, B:177:0x024d, B:178:0x0253, B:180:0x0259, B:182:0x0265, B:184:0x0419, B:186:0x041d, B:187:0x0440, B:189:0x044e, B:190:0x0465, B:192:0x046b, B:196:0x0423, B:139:0x057c, B:140:0x057f, B:148:0x059f, B:149:0x05a2, B:91:0x047d, B:92:0x0481, B:94:0x0487, B:96:0x049b, B:98:0x04ca), top: B:2:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0243 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01f9 A[Catch: all -> 0x05e7, TryCatch #3 {all -> 0x05e7, blocks: (B:3:0x0003, B:6:0x0019, B:7:0x001d, B:9:0x0023, B:11:0x002f, B:13:0x0039, B:16:0x01ef, B:18:0x01f3, B:19:0x0212, B:21:0x0220, B:22:0x0237, B:24:0x023d, B:28:0x01f9, B:87:0x0470, B:89:0x0476, B:101:0x04ec, B:103:0x04f3, B:113:0x0518, B:115:0x051e, B:116:0x0524, B:118:0x0531, B:141:0x0580, B:143:0x0586, B:161:0x05a4, B:165:0x05a8, B:166:0x05ab, B:167:0x05ac, B:169:0x05b0, B:172:0x05c1, B:174:0x05b8, B:175:0x05c4, B:177:0x024d, B:178:0x0253, B:180:0x0259, B:182:0x0265, B:184:0x0419, B:186:0x041d, B:187:0x0440, B:189:0x044e, B:190:0x0465, B:192:0x046b, B:196:0x0423, B:139:0x057c, B:140:0x057f, B:148:0x059f, B:149:0x05a2, B:91:0x047d, B:92:0x0481, B:94:0x0487, B:96:0x049b, B:98:0x04ca), top: B:2:0x0003, inners: #0, #2 }] */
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
            boolean z = this.f10713;
            ArrayList arrayList2 = this.f10709;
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
                    DownloadInfo dir = new DownloadInfo(true).setUri(p11Var.f11445).setName(p11Var.f11444).setDir(d43.m4505(this.f10717.getApplicationContext(), this.f10707, 7, false));
                    dir.setWifiOnly(d43.m4561(this.f10717.getApplicationContext(), false).f11001).setRetry(d43.m4561(this.f10717.getApplicationContext(), false).f11024).setAddedOn(currentTimeMillis).setMaxRetries(d43.m4561(this.f10717.getApplicationContext(), false).f11026).setProxy(d43.m4561(this.f10717.getApplicationContext(), false).m7973()).setThreadnum(d43.m4561(this.f10717.getApplicationContext(), false).f11066, true).setDefaultLimits(this.f10717.getApplicationContext());
                    currentTimeMillis++;
                    if (d43.f4106.get()) {
                        try {
                            lx0 lx0Var2 = new lx0(p11Var.f11445);
                            if (lx0Var2.m7014() && lx0Var2.m7024()) {
                                TorrentInfo torrentInfo = new TorrentInfo(lx0Var2.m7038());
                                if (torrentInfo.isValid() && !m7656(arrayList, z41.m10297(torrentInfo))) {
                                    DownloadInfo m7709 = ((om2) t80.m9252().m9257().f9939).m7709(z41.m10297(torrentInfo));
                                    if (m7709 == null) {
                                        Torrent torrent = new Torrent();
                                        torrent.setHash(z41.m10297(torrentInfo));
                                        dir.setName(torrentInfo.name());
                                        dir.setLength(torrentInfo.totalSize());
                                        torrent.setSequential(d43.m4567(this.f10717.getApplicationContext()).f11080);
                                        dir.setDir(d43.m4505(this.f10717.getApplicationContext(), this.f10707, 8, false));
                                        dir.setTorrent(torrent);
                                        if (!isCancelled()) {
                                            arrayList.add(new s80(dir, null));
                                            d43.m4322(torrent.getTorrentFile(), lx0Var2);
                                        }
                                    } else if (this.f10708 && !isCancelled()) {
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
                                    if (!m7656(arrayList, dir.getHash())) {
                                        DownloadInfo m77092 = ((om2) t80.m9252().m9257().f9939).m7709(dir.getHash());
                                        if (m77092 == null) {
                                            torrent2.setSequential(d43.m4567(this.f10717.getApplicationContext()).f11080);
                                            dir.setDir(d43.m4505(this.f10717.getApplicationContext(), this.f10707, 8, false));
                                            if (!isCancelled()) {
                                                s80Var = new s80(dir, null);
                                                arrayList.add(s80Var);
                                            }
                                        } else if (this.f10708 && !isCancelled()) {
                                            s80Var = new s80(m77092, null);
                                            arrayList.add(s80Var);
                                        }
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    s80 s80Var3 = this.f10712 ? new s80(dir, null) : rz0.m9046(this.f10717.getApplicationContext(), dir, this.f10707, new AtomicBoolean(), getCancelledFlag(), this.f10718);
                    if (!d43.m4567(this.f10717.getApplicationContext()).f11004) {
                        s80Var3.f13383.setDir(d43.m4505(this.f10717.getApplicationContext(), this.f10707, s80Var3.f13383.getType(), false));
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
                    if (!this.f10720.contains(p11Var2.f11445)) {
                        DownloadInfo dir2 = new DownloadInfo(z2).setUri(p11Var2.f11445).setName(p11Var2.f11444).setDir(d43.m4505(this.f10717.getApplicationContext(), this.f10707, i2, false));
                        dir2.setWifiOnly(d43.m4561(this.f10717.getApplicationContext(), false).f11001).setRetry(d43.m4561(this.f10717.getApplicationContext(), false).f11024).setAddedOn(currentTimeMillis).setMaxRetries(d43.m4561(this.f10717.getApplicationContext(), false).f11026).setProxy(d43.m4561(this.f10717.getApplicationContext(), false).m7973()).setThreadnum(d43.m4561(this.f10717.getApplicationContext(), false).f11066, z2).setDefaultLimits(this.f10717.getApplicationContext());
                        currentTimeMillis += j3;
                        if (d43.f4106.get()) {
                            try {
                                lx0Var = new lx0(p11Var2.f11445);
                            } catch (Throwable unused2) {
                            }
                            if (lx0Var.m7014() && lx0Var.m7024()) {
                                TorrentInfo torrentInfo2 = new TorrentInfo(lx0Var.m7038());
                                if (torrentInfo2.isValid() && !m7656(arrayList, z41.m10297(torrentInfo2))) {
                                    j2 = j3;
                                    try {
                                        DownloadInfo m77093 = ((om2) t80.m9252().m9257().f9939).m7709(z41.m10297(torrentInfo2));
                                        if (m77093 == null) {
                                            Torrent torrent3 = new Torrent();
                                            torrent3.setHash(z41.m10297(torrentInfo2));
                                            dir2.setName(torrentInfo2.name());
                                            dir2.setLength(torrentInfo2.totalSize());
                                            torrent3.setSequential(d43.m4567(this.f10717.getApplicationContext()).f11080);
                                            dir2.setDir(d43.m4505(this.f10717.getApplicationContext(), this.f10707, 8, false));
                                            dir2.setTorrent(torrent3);
                                            if (!isCancelled()) {
                                                arrayList.add(new s80(dir2, null));
                                                d43.m4322(torrent3.getTorrentFile(), lx0Var);
                                            }
                                        } else if (this.f10708 && !isCancelled()) {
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
                                    if (!m7656(arrayList, dir2.getHash())) {
                                        DownloadInfo m77094 = ((om2) t80.m9252().m9257().f9939).m7709(dir2.getHash());
                                        if (m77094 == null) {
                                            torrent4.setSequential(d43.m4567(this.f10717.getApplicationContext()).f11080);
                                            dir2.setDir(d43.m4505(this.f10717.getApplicationContext(), this.f10707, 8, false));
                                            if (!isCancelled()) {
                                                s80Var2 = new s80(dir2, null);
                                                arrayList.add(s80Var2);
                                            }
                                        } else if (this.f10708 && !isCancelled()) {
                                            s80Var2 = new s80(m77094, null);
                                            arrayList.add(s80Var2);
                                        }
                                    }
                                }
                                s80 s80Var4 = !this.f10712 ? new s80(dir2, null) : rz0.m9046(this.f10717.getApplicationContext(), dir2, this.f10707, new AtomicBoolean(), getCancelledFlag(), this.f10718);
                                if (!d43.m4567(this.f10717.getApplicationContext()).f11004) {
                                    s80Var4.f13383.setDir(d43.m4505(this.f10717.getApplicationContext(), this.f10707, s80Var4.f13383.getType(), false));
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
                        if (!this.f10712) {
                        }
                        if (!d43.m4567(this.f10717.getApplicationContext()).f11004) {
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
                            set = mz.m7342(this.f10717.getApplicationContext()).m7380(s80Var5.f13383.getDir(), null);
                            treeMap.put(s80Var5.f13383.getDir(), set);
                            set.addAll(new lx0(s80Var5.f13383.getDir()).m7028());
                        }
                        DownloadInfo downloadInfo = s80Var5.f13383;
                        this.f10717.getApplicationContext();
                        downloadInfo.setName(d43.m4507(s80Var5.f13383, false, set));
                        set.add(Integer.valueOf(d43.m4421(s80Var5.f13383.getName())));
                    }
                    treeMap.clear();
                    int i3 = this.f10710;
                    if (i3 >= 0) {
                        Collections.sort(arrayList, new o80(i3, 1));
                        try {
                            long currentTimeMillis2 = System.currentTimeMillis();
                            Iterator it4 = arrayList.iterator();
                            while (it4.hasNext()) {
                                ((s80) it4.next()).f13383.setAddedOn(currentTimeMillis2);
                                currentTimeMillis2 += j;
                            }
                        } catch (Throwable unused4) {
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(this.f10708 ? arrayList.size() : 0);
                    try {
                        synchronized (mz.m7342(this.f10717.getApplicationContext())) {
                            try {
                                sQLiteDatabase = mz.m7342(this.f10717.getApplicationContext()).m7396();
                                try {
                                    sQLiteDatabase.beginTransaction();
                                    qm qmVar = new qm(true, (xw0) this);
                                    Iterator it5 = arrayList.iterator();
                                    while (it5.hasNext()) {
                                        s80 s80Var6 = (s80) it5.next();
                                        qmVar.m8657(s80Var6);
                                        if (this.f10708) {
                                            arrayList3.add(s80Var6.f13383);
                                        }
                                    }
                                    qmVar.m8645(true);
                                    if (!isCancelled()) {
                                        sQLiteDatabase.setTransactionSuccessful();
                                    }
                                    this.f10719 = arrayList.size();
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
                            DownloadService.m10554(this.f10717.getApplicationContext(), arrayList3, false, R.id.date_asc);
                            arrayList3.clear();
                        }
                    } finally {
                    }
                } catch (Throwable th3) {
                    treeMap.clear();
                    throw th3;
                }
            }
            if (this.f10719 == 0) {
                this.f10714 = isCancelled() ? null : this.f10717.getString(R.string.no_link_imported);
            } else {
                this.f10715 = this.f10717.getString(R.string.total_links_imported, this.f10719 + "");
            }
        } catch (Throwable th4) {
            this.f10714 = th4.getMessage();
        }
        return null;
    }

    @Override // i.xg0
    public final void onCancelled(Object obj, Throwable th) {
        Context applicationContext;
        String string;
        boolean z = this.f10711;
        boolean z2 = this.f10708;
        MainActivity mainActivity = this.f10717;
        if (!z) {
            if (!d43.m4749(this.f10714)) {
                d43.m4315(mainActivity.getApplicationContext(), this.f10714, 1);
            } else if (!z2) {
                if (!d43.m4749(this.f10715)) {
                    applicationContext = mainActivity.getApplicationContext();
                    string = this.f10715;
                } else if (!isCancelled()) {
                    applicationContext = mainActivity.getApplicationContext();
                    string = mainActivity.getString(R.string.import_complete);
                }
                d43.m4244(applicationContext, string, 1);
            }
        }
        if (z2 || this.f10719 <= 0) {
            return;
        }
        new ng1(mainActivity, false).execute();
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        try {
            this.f10716.dismiss();
        } catch (Throwable unused) {
        }
        boolean z = this.f10711;
        MainActivity mainActivity = this.f10717;
        if (!z) {
            if (!d43.m4749(this.f10714)) {
                d43.m4315(mainActivity.getApplicationContext(), this.f10714, 1);
            } else if (!this.f10708) {
                if (!d43.m4749(this.f10715)) {
                    d43.m4244(mainActivity.getApplicationContext(), this.f10715, 1);
                } else if (!isCancelled()) {
                    d43.m4244(mainActivity.getApplicationContext(), mainActivity.getString(R.string.import_complete), 1);
                }
            }
        }
        new ng1(mainActivity, false).execute();
    }

    @Override // i.xg0
    public final void onPreExecute() {
        this.f10716 = this.f10721.show();
    }
}
