package i;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Html;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.TorrentFile;
import com.frostwire.jlibtorrent.Priority;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.HostsWhitelistManagement;
import idm.internet.download.manager.MainActivity;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j60 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Object f7607;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7608;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f7609;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f7610;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ c01 f7611;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j60(Activity activity, Activity activity2, c01 c01Var) {
        super(activity, true, -1);
        this.f7608 = 4;
        this.f7607 = activity2;
        this.f7611 = c01Var;
        this.f7609 = new ArrayList();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j60(Activity activity, ur2 ur2Var, DownloadInfo downloadInfo, lr2 lr2Var, mi1 mi1Var) {
        super(activity);
        this.f7608 = 0;
        this.f7610 = ur2Var;
        this.f7609 = downloadInfo;
        this.f7607 = lr2Var;
        this.f7611 = mi1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j60(kr0 kr0Var, Activity activity, DownloadInfo downloadInfo, List list, mi1 mi1Var, int i2) {
        super(activity, false, -1);
        this.f7608 = i2;
        this.f7607 = kr0Var;
        this.f7609 = downloadInfo;
        this.f7610 = list;
        this.f7611 = mi1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j60(HostsWhitelistManagement hostsWhitelistManagement, HostsWhitelistManagement hostsWhitelistManagement2, String str) {
        super(hostsWhitelistManagement2, false, -1);
        this.f7608 = 3;
        this.f7611 = hostsWhitelistManagement;
        this.f7607 = str;
        this.f7610 = null;
        this.f7609 = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j60(MainActivity mainActivity, MainActivity mainActivity2) {
        super(mainActivity2, true, -1, mainActivity2.getString(R.string.working));
        this.f7608 = 5;
        this.f7611 = mainActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j60(MainActivity mainActivity, MainActivity mainActivity2, Intent intent, String str) {
        super(mainActivity2, false, -1);
        this.f7608 = 8;
        this.f7611 = mainActivity;
        this.f7609 = intent;
        this.f7607 = str;
        this.f7610 = null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final Object m6194() {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        MainActivity mainActivity = (MainActivity) this.f7611;
        try {
            lx0 lx0Var = new lx0(d43.m4567(mainActivity.getApplicationContext()).m7897(), "logs");
            lx0Var.m7027();
            if (!lx0Var.m7005()) {
                lx0Var = new lx0(mainActivity.getCacheDir());
            }
            lx0 lx0Var2 = new lx0("1DMP_log_" + System.currentTimeMillis() + ".txt", lx0Var);
            this.f7607 = lx0Var2;
            fileOutputStream = lx0Var2.m7025(null);
            try {
                this.f7609 = Runtime.getRuntime().exec("logcat -d");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(((Process) this.f7609).getInputStream()));
                boolean m7202 = ma0.m7202(mainActivity.getApplicationContext(), fileOutputStream);
                fileOutputStream.write(new h30(mainActivity.getApplicationContext()).m5714(d43.m4719(mainActivity.getApplicationContext())).getBytes("UTF-8"));
                fileOutputStream.write("\n-------------------------------------------\n".getBytes("UTF-8"));
                lx0 lx0Var3 = new lx0(mainActivity.getApplicationContext().getCacheDir(), "idm_crash.log");
                if (lx0Var3.m7014()) {
                    fileOutputStream.write("Old crash logs: ".getBytes("UTF-8"));
                    fileOutputStream.write(rz0.m8985(mainActivity.getApplicationContext(), d43.m4493(lx0Var3.m7020())).toString().getBytes("UTF-8"));
                    fileOutputStream.write("\n...........................................\n".getBytes("UTF-8"));
                    try {
                        byte[] bArr = new byte[8192];
                        fileInputStream = lx0Var3.m7012();
                        while (true) {
                            try {
                                int read = fileInputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable unused2) {
                        fileInputStream = null;
                    }
                    d43.m4387(fileInputStream);
                    fileOutputStream.write("\n-------------------------------------------\n".getBytes("UTF-8"));
                }
                fileOutputStream.write("Current logcat: ".getBytes("UTF-8"));
                fileOutputStream.write(rz0.m8985(d43.f4112, Calendar.getInstance()).toString().getBytes("UTF-8"));
                fileOutputStream.write("\n...........................................\n".getBytes("UTF-8"));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        fileOutputStream.write(readLine.getBytes("UTF-8"));
                        fileOutputStream.write("\n".getBytes("UTF-8"));
                        m7202 = true;
                    } else {
                        try {
                            break;
                        } catch (Throwable unused3) {
                        }
                    }
                }
                ((Process) this.f7609).destroy();
                if (!((lx0) this.f7607).m7014()) {
                    this.f7610 = mainActivity.getString(R.string.io_error);
                } else if (!m7202) {
                    this.f7610 = mainActivity.getString(R.string.no_logs_found);
                    d43.m4387(fileOutputStream);
                    ((lx0) this.f7607).m7000();
                }
            } catch (Throwable th) {
                th = th;
                try {
                    ((Process) this.f7609).destroy();
                } catch (Throwable unused4) {
                }
                try {
                    if (((lx0) this.f7607) != null) {
                        d43.m4387(fileOutputStream);
                        ((lx0) this.f7607).m7000();
                    }
                    this.f7610 = TextUtils.isEmpty(th.getMessage()) ? mainActivity.getString(R.string.io_error) : th.getMessage();
                    return null;
                } finally {
                    d43.m4387(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:179:0x03f9, code lost:
    
        if (r3 == null) goto L251;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0010. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0403 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        boolean z;
        String string;
        boolean z2;
        Context applicationContext;
        DownloadInfo downloadInfo;
        FileOutputStream fileOutputStream;
        boolean z3;
        boolean z4;
        FileOutputStream fileOutputStream2;
        FileOutputStream m7025;
        int i2 = this.f7608;
        c01 c01Var = this.f7611;
        FileOutputStream fileOutputStream3 = null;
        switch (i2) {
            case 0:
                DownloadInfo downloadInfo2 = (DownloadInfo) this.f7609;
                ur2 ur2Var = (ur2) this.f7610;
                if (ur2Var.f14833) {
                    Collection<TorrentFile> filesForFolderView = downloadInfo2.getTorrent().getFilesForFolderView((lr2) this.f7607);
                    Map<String, TorrentFile> fileMap = downloadInfo2.getTorrent().getFileMap();
                    for (TorrentFile torrentFile : filesForFolderView) {
                        try {
                            TorrentFile torrentFile2 = fileMap.get(torrentFile.getFullpath());
                            if (torrentFile2 != null) {
                                torrentFile2.setSelected(torrentFile.isSelected());
                                torrentFile2.setPriority(torrentFile.isSelected() ? torrentFile.getPriority() == Priority.IGNORE ? Priority.NORMAL : torrentFile.getPriority() : Priority.IGNORE);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    fileMap.clear();
                } else {
                    for (TorrentFile torrentFile3 : ur2Var.m9536()) {
                        try {
                            if (torrentFile3.getIndex() >= 0) {
                                TorrentFile torrentFile4 = downloadInfo2.getTorrent().getFiles()[torrentFile3.getIndex()];
                                torrentFile4.setSelected(torrentFile3.isSelected());
                                torrentFile4.setPriority(torrentFile3.isSelected() ? torrentFile3.getPriority() == Priority.IGNORE ? Priority.NORMAL : torrentFile3.getPriority() : Priority.IGNORE);
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                }
                return null;
            case 1:
                DownloadInfo downloadInfo3 = (DownloadInfo) this.f7609;
                ArrayList arrayList = new ArrayList();
                tb0 tb0Var = (tb0) this.f7607;
                if (tb0Var.f13922.getTorrent().getNewTrackers() != null) {
                    Collections.addAll(arrayList, tb0Var.f13922.getTorrent().getNewTrackers());
                }
                String[] newTrackers = downloadInfo3.isTorrent() ? downloadInfo3.getTorrent().getNewTrackers() : null;
                if (newTrackers == null || newTrackers.length == 0) {
                    newTrackers = downloadInfo3.getTempTrackers();
                }
                if (newTrackers != null) {
                    z = false;
                    for (String str : newTrackers) {
                        if (!d43.m4749(str) && !str.equalsIgnoreCase("REMOVE") && !str.equalsIgnoreCase("ADD") && !arrayList.contains(str)) {
                            arrayList.add(str);
                            z = true;
                        }
                    }
                } else {
                    z = false;
                }
                if (z) {
                    tb0Var.f13922.getTorrent().setNewTrackers((String[]) arrayList.toArray(new String[0]));
                }
                try {
                    t80.m9252().m9258(downloadInfo3.getUUID());
                } catch (Throwable unused3) {
                }
                if (!t80.m9252().m9257().m7422(tb0Var.f13922, (List) this.f7610)) {
                    string = ((ub0) tb0Var.f13947).f14548.getString(R.string.some_error_occurred);
                    jk.m6318(string);
                    return null;
                }
                return null;
            case 2:
                DownloadInfo downloadInfo4 = (DownloadInfo) this.f7609;
                ArrayList arrayList2 = new ArrayList();
                tb0 tb0Var2 = (tb0) this.f7607;
                if (tb0Var2.f13922.getTorrent().getNewTrackers() != null) {
                    Collections.addAll(arrayList2, tb0Var2.f13922.getTorrent().getNewTrackers());
                }
                String[] newTrackers2 = downloadInfo4.isTorrent() ? downloadInfo4.getTorrent().getNewTrackers() : null;
                if (newTrackers2 == null || newTrackers2.length == 0) {
                    newTrackers2 = downloadInfo4.getTempTrackers();
                }
                if (newTrackers2 != null) {
                    z2 = false;
                    for (String str2 : newTrackers2) {
                        if (!d43.m4749(str2) && !str2.equalsIgnoreCase("REMOVE") && !str2.equalsIgnoreCase("ADD") && !arrayList2.contains(str2)) {
                            arrayList2.add(str2);
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    tb0Var2.f13922.getTorrent().setNewTrackers((String[]) arrayList2.toArray(new String[0]));
                }
                try {
                    t80.m9252().m9258(downloadInfo4.getUUID());
                } catch (Throwable unused4) {
                }
                boolean m7422 = t80.m9252().m9257().m7422(tb0Var2.f13922, (List) this.f7610);
                Downloader downloader = ((bc0) tb0Var2.f13947).f3147;
                if (!m7422) {
                    string = downloader.getString(R.string.some_error_occurred);
                    jk.m6318(string);
                    return null;
                }
                applicationContext = downloader.getApplicationContext();
                downloadInfo = tb0Var2.f13922;
                DownloadService.m10560(applicationContext, downloadInfo, false);
                return null;
            case 3:
                HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) c01Var;
                try {
                    lx0 lx0Var = new lx0(((String) this.f7607) + "/1DM_Hosts_Whitelist_" + d43.f4175.format(new Date()) + ".txt");
                    this.f7609 = lx0Var;
                    fileOutputStream = lx0Var.m7025(null);
                    for (int i3 = 0; i3 < ((ArrayList) hostsWhitelistManagement.f17839.f4834).size(); i3++) {
                        try {
                            try {
                                fileOutputStream.write(((HostSource) ((ArrayList) hostsWhitelistManagement.f17839.f4834).get(i3)).getUrl().getBytes());
                                fileOutputStream.write("\n".getBytes());
                            } catch (Exception e) {
                                e = e;
                                try {
                                    lx0 lx0Var2 = (lx0) this.f7609;
                                    if (lx0Var2 != null) {
                                        lx0Var2.m7000();
                                    }
                                } catch (Throwable unused5) {
                                }
                                this.f7610 = e;
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream3 = fileOutputStream;
                            if (fileOutputStream3 != null) {
                                try {
                                    fileOutputStream3.close();
                                } catch (Throwable unused6) {
                                }
                            }
                            throw th;
                        }
                    }
                    fileOutputStream.flush();
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileOutputStream3 != null) {
                    }
                    throw th;
                }
                try {
                    fileOutputStream.close();
                    return null;
                } catch (Throwable unused7) {
                    break;
                }
            case 4:
                ArrayList arrayList3 = (ArrayList) this.f7609;
                Activity activity = (Activity) this.f7607;
                try {
                    HashMap hashMap = new HashMap();
                    for (String str3 : d43.m4631().split("\r?\n")) {
                        if (str3.length() > 0) {
                            String[] split = str3.split("\\s+");
                            if (split.length > 1) {
                                hashMap.put(split[1].replace("\\040", " ").replace("\\ ", " "), split.length > 2 ? split[2].trim() : "");
                            }
                        }
                    }
                    String m4642 = d43.m4642(activity.getApplicationContext(), true);
                    String m46422 = d43.m4642(activity.getApplicationContext(), false);
                    String m7897 = d43.m4567(activity.getApplicationContext()).m7897();
                    if (!d43.m4749(m7897)) {
                        uh2 uh2Var = new uh2(m7897, activity.getString(R.string.title_download_location), false);
                        uh2Var.m9491(hashMap);
                        if (!d43.m4273(d43.m4567(activity.getApplicationContext()).m7897(), m4642, m46422)) {
                            long m7030 = new lx0(m7897).m7030(this);
                            if (m7030 < uh2Var.f14708) {
                                long j = uh2Var.f14707;
                                if (m7030 < j) {
                                    uh2Var.f14708 = m7030;
                                    uh2Var.f14699 = (int) ((m7030 * 100) / j);
                                }
                            }
                        }
                        arrayList3.add(uh2Var);
                    }
                    if (!d43.m4749(m4642)) {
                        uh2 uh2Var2 = new uh2(m4642, activity.getString(R.string.phone_storage), false);
                        uh2Var2.m9491(hashMap);
                        arrayList3.add(uh2Var2);
                    }
                    if (!d43.m4749(m46422)) {
                        uh2 uh2Var3 = new uh2(m46422, activity.getString(R.string.external_sd_card), false);
                        uh2Var3.m9491(hashMap);
                        arrayList3.add(uh2Var3);
                    }
                    if (d43.m4264(hashMap.keySet(), "/data/sdext2")) {
                        uh2 uh2Var4 = new uh2("/data/sdext2", activity.getString(R.string.sd_card_2nd_partition), false);
                        uh2Var4.m9491(hashMap);
                        arrayList3.add(uh2Var4);
                    }
                    uh2 uh2Var5 = new uh2("/data", activity.getString(R.string.internal), false);
                    uh2Var5.m9491(hashMap);
                    arrayList3.add(uh2Var5);
                    uh2 uh2Var6 = new uh2("/system", activity.getString(R.string.system), false);
                    uh2Var6.m9491(hashMap);
                    arrayList3.add(uh2Var6);
                    uh2 uh2Var7 = new uh2("/cache", activity.getString(R.string.cache_1), false);
                    uh2Var7.m9491(hashMap);
                    arrayList3.add(uh2Var7);
                    hashMap.clear();
                    return null;
                } catch (Throwable th3) {
                    this.f7610 = th3.getMessage();
                    return null;
                }
            case 5:
                return m6194();
            case 6:
                DownloadInfo downloadInfo5 = (DownloadInfo) this.f7609;
                ArrayList arrayList4 = new ArrayList();
                fe1 fe1Var = (fe1) this.f7607;
                if (fe1Var.f5543.getTorrent().getNewTrackers() != null) {
                    Collections.addAll(arrayList4, fe1Var.f5543.getTorrent().getNewTrackers());
                }
                String[] newTrackers3 = downloadInfo5.isTorrent() ? downloadInfo5.getTorrent().getNewTrackers() : null;
                if (newTrackers3 == null || newTrackers3.length == 0) {
                    newTrackers3 = downloadInfo5.getTempTrackers();
                }
                if (newTrackers3 != null) {
                    z3 = false;
                    for (String str4 : newTrackers3) {
                        if (!d43.m4749(str4) && !str4.equalsIgnoreCase("REMOVE") && !str4.equalsIgnoreCase("ADD") && !arrayList4.contains(str4)) {
                            arrayList4.add(str4);
                            z3 = true;
                        }
                    }
                } else {
                    z3 = false;
                }
                if (z3) {
                    fe1Var.f5543.getTorrent().setNewTrackers((String[]) arrayList4.toArray(new String[0]));
                }
                try {
                    t80.m9252().m9258(downloadInfo5.getUUID());
                } catch (Throwable unused8) {
                }
                t80.m9252().m9257().m7422(fe1Var.f5543, (List) this.f7610);
                return null;
            case 7:
                DownloadInfo downloadInfo6 = (DownloadInfo) this.f7609;
                ArrayList arrayList5 = new ArrayList();
                fe1 fe1Var2 = (fe1) this.f7607;
                if (fe1Var2.f5543.getTorrent().getNewTrackers() != null) {
                    Collections.addAll(arrayList5, fe1Var2.f5543.getTorrent().getNewTrackers());
                }
                String[] newTrackers4 = downloadInfo6.isTorrent() ? downloadInfo6.getTorrent().getNewTrackers() : null;
                if (newTrackers4 == null || newTrackers4.length == 0) {
                    newTrackers4 = downloadInfo6.getTempTrackers();
                }
                if (newTrackers4 != null) {
                    z4 = false;
                    for (String str5 : newTrackers4) {
                        if (!d43.m4749(str5) && !str5.equalsIgnoreCase("REMOVE") && !str5.equalsIgnoreCase("ADD") && !arrayList5.contains(str5)) {
                            arrayList5.add(str5);
                            z4 = true;
                        }
                    }
                } else {
                    z4 = false;
                }
                if (z4) {
                    fe1Var2.f5543.getTorrent().setNewTrackers((String[]) arrayList5.toArray(new String[0]));
                }
                try {
                    t80.m9252().m9258(downloadInfo6.getUUID());
                } catch (Throwable unused9) {
                }
                t80.m9252().m9257().m7422(fe1Var2.f5543, (List) this.f7610);
                applicationContext = ((je1) fe1Var2.f5568).f7775.getApplicationContext();
                downloadInfo = fe1Var2.f5543;
                DownloadService.m10560(applicationContext, downloadInfo, false);
                return null;
            default:
                MainActivity mainActivity = (MainActivity) c01Var;
                String str6 = (String) this.f7607;
                String stringExtra = ((Intent) this.f7609).getStringExtra("extra_data");
                DownloadInfo downloadInfo7 = !d43.m4749(stringExtra) ? (DownloadInfo) mainActivity.f17892.get(stringExtra) : null;
                try {
                    if (downloadInfo7 != null) {
                        try {
                            try {
                                lx0 lx0Var3 = new lx0(str6 + "/1DM_Download_" + downloadInfo7.getName() + "_" + d43.f4175.format(new Date()) + ".1dm");
                                this.f7610 = lx0Var3;
                                m7025 = lx0Var3.m7025(null);
                            } catch (IOException unused10) {
                                HashMap hashMap2 = d43.O;
                                d43.m4408((lx0) this.f7610);
                                lx0 lx0Var4 = new lx0(str6 + "/1DM_Download_" + d43.f4175.format(new Date()) + ".1dm");
                                this.f7610 = lx0Var4;
                                m7025 = lx0Var4.m7025(null);
                            }
                            fileOutputStream2 = m7025;
                        } catch (Exception e3) {
                            e = e3;
                            d43.m4408((lx0) this.f7610);
                            throw e;
                        }
                        try {
                            fileOutputStream2.write(d43.m4437(MainActivity.m10768(mainActivity, DocumentBuilderFactory.newInstance().newDocumentBuilder(), downloadInfo7, t80.m9252().m9257().m7402(downloadInfo7.getUUID()), false, false)).getBytes("UTF-8"));
                            fileOutputStream2.flush();
                            d43.m4387(fileOutputStream2);
                            return null;
                        } catch (Exception e4) {
                            e = e4;
                            d43.m4408((lx0) this.f7610);
                            throw e;
                        } catch (Throwable th4) {
                            th = th4;
                            d43.m4387(fileOutputStream2);
                            throw th;
                        }
                    }
                    return null;
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream2 = null;
                }
        }
    }

    @Override // i.kr0
    public void onCancelled2() {
        int i2 = this.f7608;
        super.onCancelled2();
        if (i2 == 5) {
            try {
                Process process = (Process) this.f7609;
                if (process != null) {
                    process.destroy();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0013. Please report as an issue. */
    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r8) {
        Downloader downloader;
        Context applicationContext;
        String string;
        Context applicationContext2;
        String message;
        ei1 positiveText;
        Context applicationContext3;
        String string2;
        int i2 = this.f7608;
        c01 c01Var = this.f7611;
        super.onPostExecute(r8);
        int i3 = 0;
        int i4 = 1;
        switch (i2) {
            case 0:
                ((mi1) c01Var).dismiss();
                return;
            case 1:
                tb0 tb0Var = (tb0) this.f7607;
                ub0 ub0Var = (ub0) tb0Var.f13947;
                if (!d43.m4567(ub0Var.f14548.getApplicationContext()).f11030) {
                    d43.m4244(ub0Var.f14548.getApplicationContext(), ub0Var.f14548.getString(R.string.trackers_added_x, tb0Var.f13922.getName()), 1);
                }
                downloader = ub0Var.f14548;
                idm.internet.download.manager.a.m10855(downloader.getApplicationContext(), (DownloadInfo) this.f7609, false);
                ((mi1) c01Var).dismiss();
                return;
            case 2:
                tb0 tb0Var2 = (tb0) this.f7607;
                bc0 bc0Var = (bc0) tb0Var2.f13947;
                if (!d43.m4567(bc0Var.f3147.getApplicationContext()).f11030) {
                    d43.m4244(bc0Var.f3147.getApplicationContext(), bc0Var.f3147.getString(R.string.trackers_added_x, tb0Var2.f13922.getName()), 1);
                }
                downloader = bc0Var.f3147;
                idm.internet.download.manager.a.m10855(downloader.getApplicationContext(), (DownloadInfo) this.f7609, false);
                ((mi1) c01Var).dismiss();
                return;
            case 3:
                HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) c01Var;
                if (((Exception) this.f7610) != null) {
                    applicationContext2 = hostsWhitelistManagement.getApplicationContext();
                    message = ((Exception) this.f7610).getMessage();
                    d43.m4315(applicationContext2, message, 1);
                    return;
                } else {
                    applicationContext = hostsWhitelistManagement.getApplicationContext();
                    string = hostsWhitelistManagement.getString(R.string.export_file_success, "<b>" + ((lx0) this.f7609).f9191.getAbsolutePath() + "</b>");
                    d43.m4244(applicationContext, Html.fromHtml(string), 1);
                    return;
                }
            case 4:
                boolean m4749 = d43.m4749((String) this.f7610);
                Activity activity = (Activity) this.f7607;
                if (!m4749) {
                    applicationContext2 = activity.getApplicationContext();
                    message = (String) this.f7610;
                    d43.m4315(applicationContext2, message, 1);
                    return;
                } else {
                    Integer m7862 = d43.m4567(activity.getApplicationContext()).m7862(null);
                    if (m7862 == null) {
                        m7862 = Integer.valueOf(activity.getResources().getColor(c01Var.isDarkTheme() ? R.color.back_dark : R.color.cccccc));
                    }
                    positiveText = new ei1(activity).title(activity.getString(R.string.storage_info)).listDividerColor(m7862.intValue()).adapter(new l5(activity, (ArrayList) this.f7609, 0), new jw0(14)).positiveText(activity.getString(R.string.close));
                    positiveText.show();
                    return;
                }
            case 5:
                MainActivity mainActivity = (MainActivity) c01Var;
                if (TextUtils.isEmpty((String) this.f7610)) {
                    positiveText = new ei1(mainActivity).title(R.string.log_saved).canceledOnTouchOutside(false).content(mainActivity.getBoldString(R.string.log_saved_at_location, ((lx0) this.f7607).f9191.getAbsolutePath())).positiveText(R.string.action_share).neutralText(R.string.close).negativeText(R.string.action_open).onNegative(new jd1(this, i4)).onPositive(new jd1(this, i3));
                    positiveText.show();
                    return;
                } else {
                    applicationContext2 = mainActivity.getApplicationContext();
                    message = (String) this.f7610;
                    d43.m4315(applicationContext2, message, 1);
                    return;
                }
            case 6:
                fe1 fe1Var = (fe1) this.f7607;
                ge1 ge1Var = (ge1) fe1Var.f5568;
                applicationContext3 = ge1Var.f6144.getApplicationContext();
                string2 = ge1Var.f6144.getString(R.string.trackers_added_x, fe1Var.f5543.getName());
                d43.m4244(applicationContext3, string2, 1);
                ((mi1) c01Var).dismiss();
                return;
            case 7:
                fe1 fe1Var2 = (fe1) this.f7607;
                je1 je1Var = (je1) fe1Var2.f5568;
                applicationContext3 = je1Var.f7775.getApplicationContext();
                string2 = je1Var.f7775.getString(R.string.trackers_added_x, fe1Var2.f5543.getName());
                d43.m4244(applicationContext3, string2, 1);
                ((mi1) c01Var).dismiss();
                return;
            default:
                MainActivity mainActivity2 = (MainActivity) c01Var;
                applicationContext = mainActivity2.getApplicationContext();
                string = mainActivity2.getString(R.string.export_download_success, "<b>" + ((lx0) this.f7610).f9191.getAbsolutePath() + "</b>");
                d43.m4244(applicationContext, Html.fromHtml(string), 1);
                return;
        }
    }
}
