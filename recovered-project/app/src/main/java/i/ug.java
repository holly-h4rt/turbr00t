package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.net.Uri;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ug extends xg0 {
    public final boolean O;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final MyAppCompatActivity f14645;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ei1 f14646;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public mi1 f14648;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final String f14649;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final int f14650;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final String f14651;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final boolean f14652;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final boolean f14653;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final boolean f14654;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final boolean f14655;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final boolean f14656;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final int f14657;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final ArrayList f14659;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final int f14660;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final boolean f14661;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final boolean f14662;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final String f14663;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final String f14664;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final oc1 f14667;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final boolean f14668;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final boolean f14669;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final boolean f14670;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final AtomicReference f14671;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final boolean f14672;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public long f14673;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final boolean f14674;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final String f14675;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final AtomicBoolean f14647 = new AtomicBoolean(false);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f14642 = false;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final AtomicInteger f14643 = new AtomicInteger(0);

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final AtomicInteger f14644 = new AtomicInteger(0);

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final AtomicInteger f14665 = new AtomicInteger(0);

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final AtomicInteger f14666 = new AtomicInteger(0);

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final ArrayList f14658 = new ArrayList();

    public ug(MyAppCompatActivity myAppCompatActivity, ArrayList arrayList, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i2, int i3, String str3, String str4, String str5, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, oc1 oc1Var) {
        this.f14660 = 0;
        ArrayList arrayList2 = new ArrayList();
        this.f14659 = arrayList2;
        this.f14673 = System.currentTimeMillis();
        this.f14671 = new AtomicReference();
        this.f14645 = myAppCompatActivity;
        this.f14667 = oc1Var;
        arrayList2.addAll(arrayList);
        this.f14660 = arrayList.size();
        this.f14663 = str;
        this.f14664 = str2;
        this.f14661 = z;
        this.O = z2;
        this.f14662 = z3;
        this.f14654 = z4;
        this.f14655 = z5;
        this.f14652 = z6;
        this.f14653 = z7;
        this.f14656 = z8;
        this.f14657 = i2;
        this.f14650 = i3;
        this.f14651 = str3;
        this.f14649 = str4;
        this.f14675 = str5;
        this.f14670 = z11;
        this.f14674 = z9;
        this.f14669 = z10;
        this.f14668 = z12;
        this.f14672 = z13;
        this.f14646 = new ei1(myAppCompatActivity).autoDismiss(false).cancelable(false).progress(true, 0).title(myAppCompatActivity.getString(z8 ? R.string.downloading : R.string.importing)).content(myAppCompatActivity.getString(R.string.please_wait)).positiveText(myAppCompatActivity.getString(R.string.action_cancel)).onPositive(new bi1(this, 13));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0069 A[Catch: all -> 0x0334, TryCatch #3 {all -> 0x0334, blocks: (B:3:0x0006, B:4:0x0023, B:7:0x0033, B:9:0x003f, B:11:0x0043, B:18:0x0063, B:20:0x0069, B:21:0x006d, B:50:0x01e8, B:52:0x01ef, B:57:0x0218, B:59:0x0228, B:60:0x0231, B:63:0x0237, B:65:0x023f, B:66:0x0256, B:69:0x025e, B:71:0x0262, B:72:0x0265, B:73:0x022e, B:79:0x01fe, B:109:0x0274, B:111:0x0280, B:113:0x0289, B:115:0x028d, B:116:0x02af, B:117:0x02c1, B:120:0x02c9, B:122:0x02d1, B:124:0x02de, B:130:0x02ef, B:134:0x02f3, B:136:0x0310, B:138:0x0317, B:143:0x031f, B:145:0x0325, B:146:0x0331), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ef A[Catch: all -> 0x0334, TRY_LEAVE, TryCatch #3 {all -> 0x0334, blocks: (B:3:0x0006, B:4:0x0023, B:7:0x0033, B:9:0x003f, B:11:0x0043, B:18:0x0063, B:20:0x0069, B:21:0x006d, B:50:0x01e8, B:52:0x01ef, B:57:0x0218, B:59:0x0228, B:60:0x0231, B:63:0x0237, B:65:0x023f, B:66:0x0256, B:69:0x025e, B:71:0x0262, B:72:0x0265, B:73:0x022e, B:79:0x01fe, B:109:0x0274, B:111:0x0280, B:113:0x0289, B:115:0x028d, B:116:0x02af, B:117:0x02c1, B:120:0x02c9, B:122:0x02d1, B:124:0x02de, B:130:0x02ef, B:134:0x02f3, B:136:0x0310, B:138:0x0317, B:143:0x031f, B:145:0x0325, B:146:0x0331), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0228 A[Catch: all -> 0x0334, TryCatch #3 {all -> 0x0334, blocks: (B:3:0x0006, B:4:0x0023, B:7:0x0033, B:9:0x003f, B:11:0x0043, B:18:0x0063, B:20:0x0069, B:21:0x006d, B:50:0x01e8, B:52:0x01ef, B:57:0x0218, B:59:0x0228, B:60:0x0231, B:63:0x0237, B:65:0x023f, B:66:0x0256, B:69:0x025e, B:71:0x0262, B:72:0x0265, B:73:0x022e, B:79:0x01fe, B:109:0x0274, B:111:0x0280, B:113:0x0289, B:115:0x028d, B:116:0x02af, B:117:0x02c1, B:120:0x02c9, B:122:0x02d1, B:124:0x02de, B:130:0x02ef, B:134:0x02f3, B:136:0x0310, B:138:0x0317, B:143:0x031f, B:145:0x0325, B:146:0x0331), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0235 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x025c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x022e A[Catch: all -> 0x0334, TryCatch #3 {all -> 0x0334, blocks: (B:3:0x0006, B:4:0x0023, B:7:0x0033, B:9:0x003f, B:11:0x0043, B:18:0x0063, B:20:0x0069, B:21:0x006d, B:50:0x01e8, B:52:0x01ef, B:57:0x0218, B:59:0x0228, B:60:0x0231, B:63:0x0237, B:65:0x023f, B:66:0x0256, B:69:0x025e, B:71:0x0262, B:72:0x0265, B:73:0x022e, B:79:0x01fe, B:109:0x0274, B:111:0x0280, B:113:0x0289, B:115:0x028d, B:116:0x02af, B:117:0x02c1, B:120:0x02c9, B:122:0x02d1, B:124:0x02de, B:130:0x02ef, B:134:0x02f3, B:136:0x0310, B:138:0x0317, B:143:0x031f, B:145:0x0325, B:146:0x0331), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e2  */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        AtomicBoolean atomicBoolean;
        MyAppCompatActivity myAppCompatActivity;
        ArrayList arrayList2;
        boolean z3;
        boolean z4;
        boolean z5;
        ArrayList arrayList3;
        String str;
        boolean z6;
        HashSet hashSet;
        long j;
        int i2;
        AtomicBoolean atomicBoolean2;
        s80 m9046;
        AtomicBoolean atomicBoolean3;
        lx0 lx0Var;
        ArrayList arrayList4 = this.f14659;
        String str2 = this.f14663;
        try {
            HashSet m7379 = t80.m9252().m9257().m7379();
            long currentTimeMillis = System.currentTimeMillis();
            int i3 = !TextUtils.isEmpty(str2) ? 1 : 0;
            Iterator it = arrayList4.iterator();
            String str3 = "";
            while (true) {
                boolean hasNext = it.hasNext();
                z = this.f14661;
                z2 = this.f14662;
                arrayList = this.f14658;
                atomicBoolean = this.f14647;
                myAppCompatActivity = this.f14645;
                if (!hasNext) {
                    break;
                }
                String str4 = (String) it.next();
                if (atomicBoolean.get()) {
                    break;
                }
                if (this.O && m7379.contains(str4)) {
                    arrayList3 = arrayList4;
                    str = str2;
                    hashSet = m7379;
                    i2 = i3;
                } else {
                    if (!z2) {
                        try {
                            arrayList3 = arrayList4;
                            try {
                                myAppCompatActivity.runOnUiThread(new n1(this, 5));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                        }
                        if (d43.m4749(str3)) {
                            str3 = d43.m4508(str4);
                        }
                        str = str2;
                        DownloadInfo credentials = new DownloadInfo(true).setUri(str4).setDir(this.f14664).setReferer(str2).setUseReferer(i3).setWifiOnly(this.f14654).setRetry(this.f14655).setAdvanceDownloadMethod(this.f14652).setMoveFile(this.f14672).setMaxRetries(d43.m4561(myAppCompatActivity, false).f11026).setProxy(this.f14653).setThreadnum(this.f14657, true).setDefaultLimits(myAppCompatActivity).setDownLimit(this.f14650).setUserAgent(this.f14651).setAddedOn(currentTimeMillis).setCredentials(this.f14649, this.f14675);
                        long j2 = currentTimeMillis + 1;
                        z6 = d43.f4106.get();
                        AtomicInteger atomicInteger = this.f14643;
                        AtomicInteger atomicInteger2 = this.f14665;
                        boolean z7 = this.f14670;
                        if (z6) {
                            hashSet = m7379;
                        } else {
                            hashSet = m7379;
                            try {
                                lx0Var = new lx0(str4);
                            } catch (Throwable unused3) {
                            }
                            if (lx0Var.m7014() && lx0Var.m7024()) {
                                j = j2;
                                try {
                                    TorrentInfo torrentInfo = new TorrentInfo(lx0Var.m7038());
                                    if (!torrentInfo.isValid()) {
                                        i2 = i3;
                                        atomicInteger.incrementAndGet();
                                    } else if (t80.m9252().m9257().m7418(z41.m10297(torrentInfo))) {
                                        i2 = i3;
                                    } else {
                                        Torrent torrent = new Torrent();
                                        torrent.setHash(z41.m10297(torrentInfo));
                                        credentials.setName(torrentInfo.name());
                                        i2 = i3;
                                        try {
                                            credentials.setLength(torrentInfo.totalSize());
                                            torrent.setSequential(d43.m4567(myAppCompatActivity).f11080);
                                            credentials.setDir(d43.m4505(myAppCompatActivity, d43.m4567(myAppCompatActivity).m7897(), 8, z7));
                                            credentials.setTorrent(torrent);
                                            if (!atomicBoolean.get()) {
                                                arrayList.add(new s80(credentials, null));
                                                d43.m4322(torrent.getTorrentFile(), lx0Var);
                                            }
                                            atomicInteger2.incrementAndGet();
                                            atomicInteger.incrementAndGet();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                } catch (Throwable unused5) {
                                }
                            } else {
                                j = j2;
                                i2 = i3;
                                Uri parse = Uri.parse(str4);
                                if (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("magnet")) {
                                    Torrent torrent2 = new Torrent();
                                    credentials.setTorrent(torrent2);
                                    d43.m4224(credentials);
                                    if (!t80.m9252().m9257().m7418(credentials.getHash())) {
                                        torrent2.setSequential(d43.m4567(myAppCompatActivity).f11080);
                                        credentials.setDir(d43.m4505(myAppCompatActivity, d43.m4567(myAppCompatActivity).m7897(), 8, z7));
                                        if (!atomicBoolean.get()) {
                                            arrayList.add(new s80(credentials, null));
                                        }
                                        atomicInteger2.incrementAndGet();
                                        atomicInteger.incrementAndGet();
                                    }
                                }
                                AtomicBoolean atomicBoolean4 = new AtomicBoolean(z2);
                                if (z2) {
                                    try {
                                        m9046 = new s80(credentials, null);
                                        atomicBoolean2 = atomicBoolean4;
                                        atomicBoolean3 = atomicBoolean;
                                    } catch (Throwable unused6) {
                                        return null;
                                    }
                                } else {
                                    atomicBoolean2 = atomicBoolean4;
                                    m9046 = rz0.m9046(myAppCompatActivity.getApplicationContext(), credentials, d43.m4567(myAppCompatActivity).m7897(), atomicBoolean2, atomicBoolean, this.f14671);
                                    atomicBoolean3 = atomicBoolean;
                                }
                                m9046.f13384 = !atomicBoolean2.get();
                                if (atomicBoolean2.get()) {
                                    atomicInteger2.incrementAndGet();
                                } else {
                                    this.f14644.incrementAndGet();
                                }
                                if (!this.f14668 && !z7 && !d43.m4567(myAppCompatActivity).f11004) {
                                    m9046.f13383.setDir(d43.m4505(myAppCompatActivity, d43.m4567(myAppCompatActivity).m7897(), m9046.f13383.getType(), z7));
                                }
                                if (!atomicBoolean3.get() && (!z || !m9046.f13384)) {
                                    arrayList.add(m9046);
                                }
                                atomicInteger.incrementAndGet();
                            }
                            currentTimeMillis = j;
                        }
                        j = j2;
                        i2 = i3;
                        AtomicBoolean atomicBoolean42 = new AtomicBoolean(z2);
                        if (z2) {
                        }
                        m9046.f13384 = !atomicBoolean2.get();
                        if (atomicBoolean2.get()) {
                        }
                        if (!this.f14668) {
                            m9046.f13383.setDir(d43.m4505(myAppCompatActivity, d43.m4567(myAppCompatActivity).m7897(), m9046.f13383.getType(), z7));
                        }
                        if (!atomicBoolean3.get()) {
                            arrayList.add(m9046);
                        }
                        atomicInteger.incrementAndGet();
                        currentTimeMillis = j;
                    }
                    arrayList3 = arrayList4;
                    if (d43.m4749(str3)) {
                    }
                    str = str2;
                    DownloadInfo credentials2 = new DownloadInfo(true).setUri(str4).setDir(this.f14664).setReferer(str2).setUseReferer(i3).setWifiOnly(this.f14654).setRetry(this.f14655).setAdvanceDownloadMethod(this.f14652).setMoveFile(this.f14672).setMaxRetries(d43.m4561(myAppCompatActivity, false).f11026).setProxy(this.f14653).setThreadnum(this.f14657, true).setDefaultLimits(myAppCompatActivity).setDownLimit(this.f14650).setUserAgent(this.f14651).setAddedOn(currentTimeMillis).setCredentials(this.f14649, this.f14675);
                    long j22 = currentTimeMillis + 1;
                    z6 = d43.f4106.get();
                    AtomicInteger atomicInteger3 = this.f14643;
                    AtomicInteger atomicInteger22 = this.f14665;
                    boolean z72 = this.f14670;
                    if (z6) {
                    }
                    j = j22;
                    i2 = i3;
                    AtomicBoolean atomicBoolean422 = new AtomicBoolean(z2);
                    if (z2) {
                    }
                    m9046.f13384 = !atomicBoolean2.get();
                    if (atomicBoolean2.get()) {
                    }
                    if (!this.f14668) {
                    }
                    if (!atomicBoolean3.get()) {
                    }
                    atomicInteger3.incrementAndGet();
                    currentTimeMillis = j;
                }
                arrayList4 = arrayList3;
                str2 = str;
                m7379 = hashSet;
                i3 = i2;
            }
            arrayList4.clear();
            if (atomicBoolean.get()) {
                arrayList2 = arrayList;
            } else {
                this.f14642 = true;
                if (d43.m4749(str3) || !this.f14674) {
                    z3 = z;
                    z4 = z2;
                    arrayList2 = arrayList;
                } else {
                    z4 = z2;
                    arrayList2 = arrayList;
                    z3 = z;
                    t80.m9252().m9257().m7437(0L, str3, this.f14649, this.f14675, this.f14669);
                }
                Collections.sort(arrayList2, new o80(1, 1));
                ArrayList arrayList5 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    boolean hasNext2 = it2.hasNext();
                    z5 = this.f14656;
                    if (!hasNext2) {
                        break;
                    }
                    s80 s80Var = (s80) it2.next();
                    if (z4 && System.currentTimeMillis() - this.f14673 > 1000) {
                        this.f14673 = System.currentTimeMillis();
                        try {
                            myAppCompatActivity.runOnUiThread(new n1(this, 5));
                        } catch (Throwable unused7) {
                        }
                    }
                    if (!z3 || !s80Var.f13384) {
                        DownloadInfo downloadInfo = s80Var.f13383;
                        downloadInfo.setName(d43.m4506(downloadInfo, false));
                        if (t80.m9252().m9257().m7415(s80Var.f13383, s80Var.f13385, false)) {
                            this.f14666.incrementAndGet();
                        }
                        if (z5) {
                            arrayList5.add(s80Var.f13383);
                        }
                    }
                }
                if (z5 && arrayList5.size() > 0) {
                    DownloadService.m10554(myAppCompatActivity, arrayList5, false, R.id.date_asc);
                    arrayList5.clear();
                }
            }
            arrayList2.clear();
            return null;
        } catch (Throwable unused8) {
            return null;
        }
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        try {
            this.f14648.dismiss();
        } catch (Throwable unused) {
        }
        if (this.f14642) {
            oc1 oc1Var = this.f14667;
            if (oc1Var != null) {
                MainActivity mainActivity = oc1Var.f10656;
                int i2 = MainActivity.f17890;
                new ng1(mainActivity, false).execute();
            }
            MyAppCompatActivity myAppCompatActivity = this.f14645;
            new ei1(myAppCompatActivity).title(myAppCompatActivity.getString(R.string.batch_download) + "!").content(m9488()).positiveText(myAppCompatActivity.getString(R.string.close)).show();
        }
    }

    @Override // i.xg0
    public final void onPreExecute() {
        this.f14648 = this.f14646.show();
        try {
            this.f14645.runOnUiThread(new n1(this, 5));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Spanned m9488() {
        StringBuilder sb = new StringBuilder();
        MyAppCompatActivity myAppCompatActivity = this.f14645;
        sb.append(myAppCompatActivity.getString(R.string.total));
        sb.append(": <b>");
        sb.append(this.f14660);
        sb.append("</b><br />");
        sb.append(myAppCompatActivity.getString(R.string.processed));
        sb.append(": <b>");
        sb.append(this.f14643.get());
        sb.append("</b><br />");
        sb.append(myAppCompatActivity.getString(R.string.successful));
        sb.append(": <b>");
        sb.append(this.f14665.get());
        sb.append("</b><br />");
        sb.append(myAppCompatActivity.getString(R.string.errored));
        sb.append(": <b>");
        sb.append(this.f14644.get());
        sb.append("</b><br />");
        sb.append(myAppCompatActivity.getString(this.f14656 ? R.string.downloading : R.string.added));
        sb.append(": <b>");
        sb.append(this.f14666.get());
        sb.append("</b>");
        return Html.fromHtml(sb.toString());
    }
}
