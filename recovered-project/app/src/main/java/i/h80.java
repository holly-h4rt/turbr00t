package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.Utils;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.DomainPartLimit;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DomainPartLimitActivity;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.HostsManagement;
import idm.internet.download.manager.HostsWhitelistManagement;
import idm.internet.download.manager.MainActivity;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import javax.xml.parsers.DocumentBuilderFactory;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h80 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6509;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f6510;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f6511;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f6512;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h80(MyAppCompatActivity myAppCompatActivity, MyAppCompatActivity myAppCompatActivity2, Object obj, int i2) {
        super(myAppCompatActivity2, false, -1);
        this.f6509 = i2;
        this.f6511 = myAppCompatActivity;
        this.f6512 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h80(Activity activity, String str, EditText editText) {
        super(activity, false, -1);
        this.f6509 = 6;
        this.f6512 = str;
        this.f6511 = editText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h80(HostsWhitelistManagement hostsWhitelistManagement, HostsWhitelistManagement hostsWhitelistManagement2, String str) {
        super(hostsWhitelistManagement2, false, -1);
        this.f6509 = 4;
        this.f6511 = hostsWhitelistManagement;
        this.f6510 = str;
        this.f6512 = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h80(MainActivity mainActivity, Activity activity, String str, SharedPreferences sharedPreferences, mi1 mi1Var) {
        super(activity, true, -1, str);
        this.f6509 = 5;
        this.f6511 = mainActivity;
        this.f6510 = sharedPreferences;
        this.f6512 = mi1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h80(MainActivity mainActivity, MainActivity mainActivity2, String str) {
        super(mainActivity2, false, -1);
        this.f6509 = 9;
        this.f6511 = mainActivity;
        this.f6510 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h80(Object obj, Activity activity, Object obj2, Object obj3, int i2) {
        super(activity, false, -1);
        this.f6509 = i2;
        this.f6511 = obj;
        this.f6510 = obj2;
        this.f6512 = obj3;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0013. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.BufferedReader] */
    @Override // i.xg0
    public final Object doInBackground() {
        Uri parse;
        Torrent torrent;
        String m10297;
        Context applicationContext;
        DownloadInfo downloadInfo;
        ?? r7;
        BufferedReader bufferedReader;
        String readLine;
        FileOutputStream fileOutputStream;
        BufferedReader bufferedReader2;
        lx0 lx0Var;
        String readLine2;
        HashSet hashSet;
        int i2 = this.f6509;
        Object obj = this.f6511;
        FileOutputStream fileOutputStream2 = null;
        switch (i2) {
            case 0:
                try {
                    this.f6510 = ((String) this.f6512) + "/1DM_Domain_part_limit_" + d43.f4175.format(new Date()) + ".txt";
                    FileOutputStream m7025 = new lx0((String) this.f6510).m7025(null);
                    try {
                        HashMap m7390 = mz.m7342(((DomainPartLimitActivity) obj).getApplicationContext()).m7390();
                        byte[] bytes = ",".getBytes();
                        byte[] bytes2 = "\n".getBytes();
                        for (DomainPartLimit domainPartLimit : m7390.values()) {
                            m7025.write(domainPartLimit.getDomain().getBytes());
                            m7025.write(bytes);
                            m7025.write(String.valueOf(domainPartLimit.getNumberOfParts()).getBytes());
                            m7025.write(bytes);
                            m7025.write((domainPartLimit.isUseForSubDomain() ? HomeTabInfo.ALL_FRAG_POS : "0").getBytes());
                            m7025.write(bytes2);
                        }
                        m7025.flush();
                        d43.m4387(m7025);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream2 = m7025;
                        d43.m4387(fileOutputStream2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            case 1:
                String str = (String) this.f6510;
                ub0 ub0Var = (ub0) obj;
                MaterialEditText materialEditText = ub0Var.f14544;
                MaterialEditText materialEditText2 = ub0Var.f14545;
                StringBuilder sb = ub0Var.f14550;
                Downloader downloader = ub0Var.f14548;
                DownloadInfo downloadInfo2 = ub0Var.f14547;
                if (!d43.m4747(materialEditText.getText())) {
                    if (!downloadInfo2.isTorrent() && d43.f4106.get()) {
                        lx0 lx0Var2 = new lx0(str);
                        if (!lx0Var2.m7014() || !lx0Var2.m7024()) {
                            Uri parse2 = Uri.parse(str);
                            if (parse2 != null && parse2.getScheme() != null && parse2.getScheme().equalsIgnoreCase("magnet")) {
                                downloadInfo2.setUri(str);
                                Torrent torrent2 = new Torrent();
                                torrent2.setSequential(d43.m4567(downloader.getApplicationContext()).f11080);
                                downloadInfo2.setDir(d43.m4505(downloader.getApplicationContext(), sb.toString(), 8, false));
                                materialEditText2.setTextProgrammatically(downloadInfo2.getDir());
                                downloadInfo2.setTorrent(torrent2);
                            }
                        } else if (lx0Var2.f9191.getName().toLowerCase(Locale.ROOT).endsWith(".torrent")) {
                            downloadInfo2.setUri(str);
                            torrent = new Torrent();
                            torrent.setSequential(d43.m4567(downloader.getApplicationContext()).f11080);
                            downloadInfo2.setDir(d43.m4505(downloader.getApplicationContext(), sb.toString(), 8, false));
                            materialEditText2.setTextProgrammatically(downloadInfo2.getDir());
                            downloadInfo2.setTorrent(torrent);
                            TorrentInfo torrentInfo = new TorrentInfo(lx0Var2.m7038());
                            if (torrentInfo.isValid()) {
                                m10297 = z41.m10297(torrentInfo);
                                torrent.setHash(m10297);
                                return null;
                            }
                        }
                    } else if (downloadInfo2.isTorrent() && d43.m4749(downloadInfo2.getHash()) && (parse = Uri.parse(str)) != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("magnet")) {
                        downloadInfo2.setUri(str);
                    }
                    d43.m4224(downloadInfo2);
                    return null;
                }
                return null;
            case 2:
                tb0 tb0Var = (tb0) obj;
                try {
                    t80.m9252().m9258(((DownloadInfo) this.f6510).getUUID());
                } catch (Throwable unused) {
                }
                applicationContext = ((bc0) tb0Var.f13947).f3147.getApplicationContext();
                downloadInfo = tb0Var.f13922;
                DownloadService.m10560(applicationContext, downloadInfo, true);
                return null;
            case 3:
                lx0 lx0Var3 = (lx0) this.f6512;
                HashSet hashSet2 = new HashSet();
                HostsManagement hostsManagement = (HostsManagement) obj;
                if (!d43.m4567(hostsManagement.getApplicationContext()).f11149) {
                    try {
                        r7 = new BufferedReader(new InputStreamReader(hostsManagement.getAssets().open(AdBlock.BLOCKED_DOMAINS_LIST_FILE_NAME)));
                    } catch (Exception unused2) {
                        r7 = 0;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    while (true) {
                        try {
                            readLine = r7.readLine();
                        } catch (Exception unused3) {
                        } catch (Throwable th4) {
                            th = th4;
                            fileOutputStream2 = r7;
                            throw th;
                        }
                        if (readLine != null) {
                            String trim = readLine.trim();
                            if (!d43.m4749(trim)) {
                                hashSet2.add(trim);
                            }
                        } else {
                            Utils.close((Closeable) r7);
                        }
                    }
                }
                try {
                    lx0Var = new lx0(hostsManagement.getFilesDir(), "hosts-" + System.currentTimeMillis() + ".txt");
                    fileOutputStream = lx0Var.m7025(null);
                    try {
                        bufferedReader2 = new BufferedReader(new InputStreamReader(lx0Var3.m7012()));
                    } catch (Throwable th5) {
                        th = th5;
                        bufferedReader2 = null;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    fileOutputStream = null;
                    bufferedReader2 = null;
                }
                while (true) {
                    try {
                        readLine2 = bufferedReader2.readLine();
                    } catch (Throwable th7) {
                        th = th7;
                        try {
                            this.f6510 = th;
                            return null;
                        } finally {
                            Utils.close(bufferedReader2);
                            Utils.close(fileOutputStream);
                            hashSet2.clear();
                        }
                    }
                    if (readLine2 == null) {
                        fileOutputStream.flush();
                        t80.m9252().m9257().m7441(new qt0(4, -1, lx0Var3.f9191.getName(), lx0Var.f9191.getName(), 0L, System.currentTimeMillis()));
                        return null;
                    }
                    try {
                        String m4569 = d43.m4569(readLine2);
                        if (!d43.m4749(m4569)) {
                            fileOutputStream.write(m4569.getBytes());
                            fileOutputStream.write("\n".getBytes());
                        }
                    } catch (Exception unused4) {
                    }
                }
            case 4:
                HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) obj;
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(new lx0((String) this.f6510).m7012()));
                    try {
                        hashSet = new HashSet();
                    } catch (Throwable th8) {
                        th = th8;
                        try {
                            this.f6512 = th;
                            return null;
                        } finally {
                            Utils.close(bufferedReader);
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    bufferedReader = null;
                }
                while (true) {
                    String readLine3 = bufferedReader.readLine();
                    if (readLine3 == null) {
                        if (hashSet.size() > 0) {
                            mz.m7342(hostsWhitelistManagement.getApplicationContext()).m7350(hashSet);
                            hostsWhitelistManagement.f17838.set(true);
                            hashSet.clear();
                        }
                        return null;
                    }
                    try {
                        String m45692 = d43.m4569(readLine3);
                        if (!d43.m4749(m45692)) {
                            hashSet.add(m45692);
                        }
                    } catch (Exception unused5) {
                    }
                }
            case 5:
                ((SharedPreferences) this.f6510).edit().putLong("idm_pref_manual_server_settings_refresh_last_time", System.currentTimeMillis()).commit();
                MainActivity mainActivity = (MainActivity) obj;
                Map m4353 = d43.m4353(mainActivity.getApplicationContext());
                if (m4353.isEmpty()) {
                    throw new Exception(mainActivity.getString(R.string.some_error_occurred));
                }
                if (!isCancelled()) {
                    if (!m4353.isEmpty()) {
                        rz0.m9054((String) m4353.get("b_i_list"), (String) m4353.get("b_e_list"), (String) m4353.get("b_d_list"), (String) m4353.get("b_r_list"));
                    }
                    HashMap hashMap = d43.m4562(mainActivity.getApplicationContext()).f17300;
                    rz0.m9059(mainActivity.getApplicationContext(), hashMap);
                    mainActivity.sendBroadcast(new Intent("com.turbr00t.idm:action_refresh_settings").putExtra("items", hashMap));
                    return null;
                }
                return null;
            case 6:
                this.f6510 = new String(new lx0((String) this.f6512).m7038());
                return null;
            case 7:
                String str2 = (String) this.f6510;
                ge1 ge1Var = (ge1) obj;
                if (str2.length() > 0) {
                    DownloadInfo downloadInfo3 = ge1Var.f6125;
                    MaterialEditText materialEditText3 = ge1Var.f6123;
                    StringBuilder sb2 = ge1Var.f6146;
                    MainActivity mainActivity2 = ge1Var.f6144;
                    if (!downloadInfo3.isTorrent() && d43.f4106.get()) {
                        lx0 lx0Var4 = new lx0(str2);
                        if (!lx0Var4.m7014() || !lx0Var4.m7024()) {
                            Uri parse3 = Uri.parse(str2);
                            if (parse3 != null && parse3.getScheme() != null && parse3.getScheme().equalsIgnoreCase("magnet")) {
                                downloadInfo3.setUri(str2);
                                Torrent torrent3 = new Torrent();
                                torrent3.setSequential(d43.m4567(mainActivity2.getApplicationContext()).f11080);
                                downloadInfo3.setDir(d43.m4505(mainActivity2.getApplicationContext(), sb2.toString(), 8, false));
                                materialEditText3.setTextProgrammatically(downloadInfo3.getDir());
                                downloadInfo3.setTorrent(torrent3);
                                d43.m4224(downloadInfo3);
                                return null;
                            }
                        } else if (lx0Var4.f9191.getName().toLowerCase(Locale.ROOT).endsWith(".torrent")) {
                            downloadInfo3.setUri(str2);
                            torrent = new Torrent();
                            torrent.setSequential(d43.m4567(mainActivity2.getApplicationContext()).f11080);
                            downloadInfo3.setDir(d43.m4505(mainActivity2.getApplicationContext(), sb2.toString(), 8, false));
                            materialEditText3.setTextProgrammatically(downloadInfo3.getDir());
                            downloadInfo3.setTorrent(torrent);
                            TorrentInfo torrentInfo2 = new TorrentInfo(lx0Var4.m7038());
                            if (torrentInfo2.isValid()) {
                                m10297 = z41.m10297(torrentInfo2);
                                torrent.setHash(m10297);
                                return null;
                            }
                        }
                    }
                }
                return null;
            case 8:
                fe1 fe1Var = (fe1) obj;
                try {
                    t80.m9252().m9258(((DownloadInfo) this.f6510).getUUID());
                } catch (Throwable unused6) {
                }
                applicationContext = ((je1) fe1Var.f5568).f7775.getApplicationContext();
                downloadInfo = fe1Var.f5543;
                DownloadService.m10560(applicationContext, downloadInfo, true);
                return null;
            default:
                MainActivity mainActivity3 = (MainActivity) obj;
                String m4413 = d43.m4413(d43.m4582(new lx0((String) this.f6510)));
                if (d43.m4749(m4413)) {
                    throw new Exception(mainActivity3.getString(R.string.invalid_file));
                }
                try {
                    s80 m10770 = MainActivity.m10770(mainActivity3, DocumentBuilderFactory.newInstance().newDocumentBuilder(), m4413, false);
                    this.f6512 = m10770;
                    if (m10770 == null || m10770.f13383 == null) {
                        throw new Exception(mainActivity3.getString(R.string.invalid_file));
                    }
                    if (t80.m9252().m9257().m7448(((s80) this.f6512).f13383.getUri())) {
                        throw new Exception(mainActivity3.getString(R.string.download_exists));
                    }
                    if (!((s80) this.f6512).f13383.isValid()) {
                        throw new Exception(mainActivity3.getString(R.string.invalid_file));
                    }
                    ((s80) this.f6512).f13383.createKey().setDir("");
                    boolean isAudioVideo = ((s80) this.f6512).f13383.isAudioVideo();
                    if (isAudioVideo) {
                        ((s80) this.f6512).f13383.setFinished(0L).setPercents(new TreeMap<>());
                    }
                    for (ThreadInfo threadInfo : ((s80) this.f6512).f13385) {
                        threadInfo.m2644(((s80) this.f6512).f13383.getUUID());
                        if (isAudioVideo) {
                            threadInfo.f1787 = 0L;
                        }
                    }
                    return null;
                } catch (Throwable th10) {
                    if (th10 instanceof r80) {
                        throw th10;
                    }
                    throw new Exception(mainActivity3.getString(R.string.invalid_file));
                }
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r24) {
        DownloadInfo downloadInfo;
        int i2 = this.f6509;
        Object obj = this.f6511;
        switch (i2) {
            case 0:
                super.onPostExecute(r24);
                DomainPartLimitActivity domainPartLimitActivity = (DomainPartLimitActivity) obj;
                d43.m4244(domainPartLimitActivity.getApplicationContext(), Html.fromHtml(domainPartLimitActivity.getString(R.string.export_file_success, vs1.m9757(new StringBuilder("<b>"), (String) this.f6510, "</b>"))), 1);
                return;
            case 1:
                super.onPostExecute(r24);
                ((mb0) this.f6512).run();
                return;
            case 2:
                super.onPostExecute(r24);
                tb0 tb0Var = (tb0) obj;
                bc0 bc0Var = (bc0) tb0Var.f13947;
                if (!d43.m4567(bc0Var.f3147.getApplicationContext()).f11030) {
                    d43.m4244(bc0Var.f3147.getApplicationContext(), bc0Var.f3147.getString(R.string.downloading_file, tb0Var.f13922.getName()), 1);
                }
                idm.internet.download.manager.a.m10855(bc0Var.f3147.getApplicationContext(), (DownloadInfo) this.f6510, false);
                break;
            case 3:
                HostsManagement hostsManagement = (HostsManagement) obj;
                if (((Throwable) this.f6510) != null) {
                    d43.m4315(hostsManagement.getApplicationContext(), ((Throwable) this.f6510).getMessage(), 1);
                } else {
                    new tt0(hostsManagement).execute();
                    d43.m4244(hostsManagement.getApplicationContext(), hostsManagement.getString(R.string.success_action), 1);
                }
                super.onPostExecute(r24);
                return;
            case 4:
                super.onPostExecute(r24);
                HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) obj;
                if (((Throwable) this.f6512) != null) {
                    d43.m4315(hostsWhitelistManagement.getApplicationContext(), ((Throwable) this.f6512).getMessage(), 1);
                    return;
                } else {
                    d43.m4244(hostsWhitelistManagement.getApplicationContext(), hostsWhitelistManagement.getString(R.string.success_action), 1);
                    new dg(hostsWhitelistManagement).execute();
                    return;
                }
            case 5:
                super.onPostExecute(r24);
                ((mi1) this.f6512).dismiss();
                MainActivity mainActivity = (MainActivity) obj;
                d43.m4244(mainActivity, mainActivity.getString(R.string.server_settings_refreshed), 1);
                return;
            case 6:
                super.onPostExecute(r24);
                EditText editText = (EditText) obj;
                editText.setText((String) this.f6510);
                editText.setSelection(editText.length());
                return;
            case 7:
                super.onPostExecute(r24);
                ((zd1) this.f6512).run();
                return;
            case 8:
                super.onPostExecute(r24);
                break;
            default:
                MainActivity mainActivity2 = (MainActivity) obj;
                super.onPostExecute(r24);
                s80 s80Var = (s80) this.f6512;
                if (s80Var == null || (downloadInfo = s80Var.f13383) == null || !downloadInfo.isValid()) {
                    d43.m4315(mainActivity2.getApplicationContext(), mainActivity2.getString(R.string.invalid_file), 1);
                    return;
                }
                s80 s80Var2 = (s80) this.f6512;
                DownloadInfo downloadInfo2 = s80Var2.f13383;
                List<ThreadInfo> list = s80Var2.f13385;
                int i3 = MainActivity.f17890;
                View inflate = mainActivity2.getLayoutInflater().inflate(R.layout.import_download, (ViewGroup) null);
                MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.link);
                MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.save);
                MaterialEditText materialEditText3 = (MaterialEditText) inflate.findViewById(R.id.location);
                TextView textView = (TextView) inflate.findViewById(R.id.size);
                ImageView imageView = (ImageView) inflate.findViewById(R.id.fmDestBrowse);
                CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.cbWifi);
                CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.cbRetry);
                CheckBox checkBox3 = (CheckBox) inflate.findViewById(R.id.cbAdvanceDownload);
                CheckBox checkBox4 = (CheckBox) inflate.findViewById(R.id.cbProxy);
                CheckBox checkBox5 = (CheckBox) inflate.findViewById(R.id.cbDisableFileMove);
                if (!TextUtils.isEmpty(d43.m4567(mainActivity2.getApplicationContext()).f11188)) {
                    checkBox5.setVisibility(0);
                    checkBox5.setChecked(downloadInfo2.isMoveFile());
                }
                mainActivity2.f17913 = materialEditText2;
                mainActivity2.f17910 = materialEditText3;
                checkBox.setChecked(downloadInfo2.isWifiOnly());
                checkBox2.setChecked(downloadInfo2.isRetry());
                checkBox3.setChecked(downloadInfo2.isAdvanceDownloadMethod());
                checkBox4.setChecked(downloadInfo2.isProxy());
                materialEditText.setText(downloadInfo2.isSecureUri() ? mainActivity2.getString(R.string.this_is_secure_url) : downloadInfo2.getUri());
                materialEditText2.setText(downloadInfo2.getName());
                rz0.m9047(textView, downloadInfo2.getLength(), downloadInfo2.getApproxLengthForM3u8(list), list != null ? list.size() : 0, downloadInfo2.getRuntime());
                imageView.setOnClickListener(new ad1(mainActivity2, downloadInfo2, materialEditText3));
                if (list != null && list.size() != 0) {
                    Iterator<ThreadInfo> it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next().f1787 > 0) {
                            new ei1(mainActivity2).autoDismiss(false).cancelable(false).showKeyboard(false).title(mainActivity2.getString(R.string.import_idm_download_format) + "!").customView(inflate, false).positiveText(mainActivity2.getString(R.string.start)).negativeText(mainActivity2.getString(R.string.action_cancel)).neutralText(mainActivity2.getString(R.string.add)).onPositive(new pf1(mainActivity2, materialEditText2, materialEditText3, downloadInfo2, checkBox, checkBox2, checkBox4, checkBox3, checkBox5, list, 1)).onNeutral(new pf1(mainActivity2, materialEditText2, materialEditText3, downloadInfo2, checkBox, checkBox2, checkBox4, checkBox3, checkBox5, list, 0)).onNegative(new hb1(7)).dismissListener(new nd1(mainActivity2, 1)).show();
                            return;
                        }
                    }
                }
                materialEditText3.setTextProgrammatically(d43.m4505(mainActivity2.getApplicationContext(), d43.m4567(mainActivity2.getApplicationContext()).m7897(), downloadInfo2.getType(), false));
                new ei1(mainActivity2).autoDismiss(false).cancelable(false).showKeyboard(false).title(mainActivity2.getString(R.string.import_idm_download_format) + "!").customView(inflate, false).positiveText(mainActivity2.getString(R.string.start)).negativeText(mainActivity2.getString(R.string.action_cancel)).neutralText(mainActivity2.getString(R.string.add)).onPositive(new pf1(mainActivity2, materialEditText2, materialEditText3, downloadInfo2, checkBox, checkBox2, checkBox4, checkBox3, checkBox5, list, 1)).onNeutral(new pf1(mainActivity2, materialEditText2, materialEditText3, downloadInfo2, checkBox, checkBox2, checkBox4, checkBox3, checkBox5, list, 0)).onNegative(new hb1(7)).dismissListener(new nd1(mainActivity2, 1)).show();
                return;
        }
        ((mi1) this.f6512).dismiss();
    }
}
