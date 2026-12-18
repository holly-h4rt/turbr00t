package i;

import acr.browser.lightning.view.BookmarkSort;
import android.content.Context;
import android.content.Intent;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.WebArchive;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class me1 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f9572;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9573;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public c62 f9574;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f9575;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Intent f9576;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me1(MainActivity mainActivity, MainActivity mainActivity2, Intent intent, String str, int i2) {
        super(mainActivity2, true, -1, mainActivity2.getString(R.string.working));
        this.f9573 = i2;
        this.f9572 = mainActivity;
        this.f9576 = intent;
        this.f9575 = str;
        if (i2 != 1) {
        } else {
            super(mainActivity2, false, -1);
        }
    }

    @Override // i.xg0
    public final Object doInBackground() {
        if (this.f9573 != 0) {
            try {
                ArrayList m8993 = rz0.m8993(this.f9576.getSerializableExtra("extra_return_object"));
                if (m8993.size() > 0) {
                    boolean contains = m8993.contains(0);
                    StringBuilder sb = new StringBuilder();
                    ArrayList arrayList = new ArrayList(this.f9572.f17892.size());
                    for (DownloadInfo downloadInfo : this.f9572.f17892.values()) {
                        if (!downloadInfo.isSecureUri() && ((m8993.contains(2) && m8993.contains(3) && m8993.contains(4)) || ((m8993.contains(2) && downloadInfo.isError()) || ((m8993.contains(3) && downloadInfo.isFinished()) || (m8993.contains(1) && !downloadInfo.isError() && !downloadInfo.isFinished()))))) {
                            arrayList.add(downloadInfo);
                        }
                    }
                    Collections.sort(arrayList, new o80(this.f9572.f17907, 0));
                    Iterator it = arrayList.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        DownloadInfo downloadInfo2 = (DownloadInfo) it.next();
                        sb.append(downloadInfo2.getUri());
                        if (contains) {
                            sb.append("\t");
                            sb.append(downloadInfo2.getName());
                        }
                        sb.append("\n");
                        i2++;
                    }
                    arrayList.clear();
                    if (sb.length() > 0) {
                        lx0 lx0Var = new lx0(this.f9575 + "/1DM_export-" + d43.f4175.format(new Date()) + ".txt");
                        FileOutputStream m7025 = lx0Var.m7025(null);
                        try {
                            m7025.write(sb.toString().getBytes("UTF-8"));
                            m7025.flush();
                            m7025.close();
                            this.f9574 = new c62(false, this.f9572.getString(R.string.download_exported, i2 + "", "\"" + lx0Var.f9191.getAbsolutePath() + "\""));
                        } finally {
                        }
                    } else {
                        this.f9574 = new c62(true, this.f9572.getString(R.string.no_download_link_export));
                    }
                }
            } catch (Exception e) {
                this.f9574 = new c62(true, e.getMessage());
            }
        } else {
            doInBackground();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x06ff A[Catch: all -> 0x0716, TryCatch #5 {all -> 0x0716, blocks: (B:28:0x06f5, B:30:0x06ff, B:36:0x0703), top: B:27:0x06f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0703 A[Catch: all -> 0x0716, TRY_LEAVE, TryCatch #5 {all -> 0x0716, blocks: (B:28:0x06f5, B:30:0x06ff, B:36:0x0703), top: B:27:0x06f5 }] */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Void doInBackground() {
        boolean z;
        lx0 lx0Var;
        q61 q61Var;
        ArrayList arrayList;
        ArrayList m8993;
        int i2;
        int i3;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        MainActivity mainActivity = this.f9572;
        try {
            arrayList = new ArrayList();
            m8993 = rz0.m8993(this.f9576.getSerializableExtra("extra_return_object"));
        } catch (Throwable th) {
            th = th;
            z = true;
        }
        if (m8993.size() == 0) {
            z = true;
            try {
                throw new Exception(mainActivity.getString(R.string.no_option_selected));
            } catch (Throwable th2) {
                th = th2;
                lx0Var = null;
                q61Var = null;
                d43.m4387(q61Var);
                d43.m4408(lx0Var);
                if (th instanceof e2) {
                }
                d43.m4387(q61Var);
                return null;
            }
        }
        lx0Var = new lx0(this.f9575 + "/" + rz0.m8967(false));
        try {
            q61Var = new q61(lx0Var);
            try {
                if (m8993.contains(0)) {
                    HashMap hashMap = new HashMap();
                    nx0 m4566 = d43.m4566(mainActivity.getApplicationContext());
                    boolean contains = m8993.contains(5);
                    TreeSet m4628 = d43.m4628("gdoauthinfo");
                    Iterator it = m4566.m7606().iterator();
                    while (it.hasNext()) {
                        z = true;
                        try {
                            ot2 ot2Var = (ot2) it.next();
                            if (contains || !m4628.contains(ot2Var.f10878)) {
                                hashMap.put(ot2Var.f10878, ot2Var.f10876);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                d43.m4387(q61Var);
                                d43.m4408(lx0Var);
                                if (th instanceof e2) {
                                    this.f9574 = null;
                                } else {
                                    this.f9574 = new c62(z, th.getMessage());
                                }
                                d43.m4387(q61Var);
                                return null;
                            } finally {
                                d43.m4387(q61Var);
                            }
                        }
                    }
                    i2 = 1;
                    hashMap.put("abmfe", String.valueOf(d43.m4265()));
                    if (d43.m4575() > 0) {
                        hashMap.put("abmflut", String.valueOf(d43.m4575()));
                    }
                    if (!TextUtils.isEmpty(d43.m4258())) {
                        hashMap.put("dbfrl", d43.m4258());
                    }
                    String string = PreferenceManager.getDefaultSharedPreferences(mainActivity.getApplicationContext()).getString("belpo", null);
                    if (!TextUtils.isEmpty(string)) {
                        hashMap.put("belpo", string);
                    }
                    q61Var.m8351(hashMap, "idm_settings.json");
                    hashMap.clear();
                    List O = rz0.O();
                    ArrayList m7407 = mz.m7342(mainActivity.getApplicationContext()).m7407();
                    ArrayList arrayList2 = new ArrayList((O != null ? O.size() : 0) + m7407.size());
                    if (O != null) {
                        arrayList2.addAll(O);
                    }
                    if (isCancelled()) {
                        throw new e2();
                    }
                    if (m7407.size() > 0) {
                        arrayList2.addAll(m7407);
                        q61Var.m8352(p7.m8078().m8101(), "key_browser_menu_strip.json", m7407);
                        m7407.clear();
                        if (isCancelled()) {
                            throw new e2();
                        }
                    }
                    if (arrayList2.size() > 0) {
                        File file = new File(mainActivity.getFilesDir(), "icons");
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            MenuStripInfo menuStripInfo = (MenuStripInfo) it2.next();
                            if (isCancelled()) {
                                throw new e2();
                            }
                            try {
                                lx0 lx0Var2 = new lx0(menuStripInfo.getIconFile(file).getAbsolutePath());
                                if (lx0Var2.m7014()) {
                                    try {
                                        fileInputStream2 = lx0Var2.m7012();
                                        try {
                                            q61Var.m8356(new ZipEntry("shortcut_icon_" + lx0Var2.m7008()));
                                            byte[] bArr = new byte[8096];
                                            while (true) {
                                                int read = fileInputStream2.read(bArr);
                                                if (read < 0) {
                                                    break;
                                                }
                                                ((ZipOutputStream) q61Var.f12052).write(bArr, 0, read);
                                            }
                                            q61Var.m8349();
                                        } catch (Throwable unused) {
                                        }
                                    } catch (Throwable unused2) {
                                        fileInputStream2 = null;
                                    }
                                }
                            } catch (Throwable unused3) {
                            }
                        }
                        arrayList2.clear();
                    }
                } else {
                    i2 = 1;
                }
                int i4 = 2;
                if (!m8993.contains(Integer.valueOf(i2))) {
                    i3 = 2;
                } else {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    DocumentBuilder newDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                    ArrayList m7704 = ((om2) ((mz) t80.m9252().f13863).f9939).m7704(false);
                    Collections.sort(m7704, new o80(mainActivity.f17907, 0));
                    HashMap hashMap2 = new HashMap();
                    Iterator it3 = m7704.iterator();
                    int i5 = 0;
                    while (it3.hasNext()) {
                        DownloadInfo downloadInfo = (DownloadInfo) it3.next();
                        if (isCancelled()) {
                            throw new e2();
                        }
                        LinkedHashMap linkedHashMap = (LinkedHashMap) hashMap2.get(Integer.valueOf(i5));
                        if (linkedHashMap != null) {
                            if (linkedHashMap.size() > 450) {
                                i5++;
                            } else {
                                linkedHashMap.put(downloadInfo.getUUID(), downloadInfo);
                            }
                        }
                        linkedHashMap = new LinkedHashMap();
                        hashMap2.put(Integer.valueOf(i5), linkedHashMap);
                        linkedHashMap.put(downloadInfo.getUUID(), downloadInfo);
                    }
                    m7704.clear();
                    for (Map.Entry entry : hashMap2.entrySet()) {
                        ArrayList<s80> m7384 = t80.m9252().m9257().m7384((LinkedHashMap) entry.getValue(), this);
                        if (isCancelled()) {
                            throw new e2();
                        }
                        Collections.sort(m7384, new o80(mainActivity.f17907, i4));
                        for (s80 s80Var : m7384) {
                            if (isCancelled()) {
                                throw new e2();
                            }
                            q61Var.m8351(MainActivity.m10768(this.f9572, newDocumentBuilder, s80Var.m9108(), s80Var.f13385, true, true), "download_info_" + s80Var.m9108().getId() + ".json");
                            i4 = i4;
                        }
                        m7384.clear();
                        ((LinkedHashMap) entry.getValue()).clear();
                        i4 = i4;
                    }
                    i3 = i4;
                    hashMap2.clear();
                }
                if (m8993.contains(Integer.valueOf(i3))) {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    y92 m8101 = p7.m8078().m8101();
                    Context applicationContext = mainActivity.getApplicationContext();
                    ArrayList arrayList3 = new ArrayList(rz0.m8979(applicationContext).values());
                    BookmarkSort.sort(applicationContext, arrayList3);
                    q61Var.m8352(m8101, "key_bookmarks.json", arrayList3);
                }
                if (m8993.contains(3)) {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    q61Var.m8352(p7.m8078().m8101(), "key_history.json", mainActivity.f17918.getAllHistoryRecordsForExport(this));
                }
                if (m8993.contains(4)) {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    ArrayList m7387 = mz.m7342(mainActivity.getApplicationContext()).m7387();
                    if (m7387.size() > 0) {
                        q61Var.m8351(m7387, "key_last_saved_tabs_2.json");
                        m7387.clear();
                    }
                }
                if (m8993.contains(5)) {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    ArrayList m7389 = mz.m7342(mainActivity.getApplicationContext()).m7389();
                    q61Var.m8351(m7389, "key_passwords.json");
                    m7389.clear();
                }
                if (m8993.contains(6)) {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    ArrayList m7397 = mz.m7342(mainActivity.getApplicationContext()).m7397();
                    if (m7397.size() > 0) {
                        Iterator it4 = m7397.iterator();
                        while (it4.hasNext()) {
                            WebArchive webArchive = (WebArchive) it4.next();
                            if (isCancelled()) {
                                throw new e2();
                            }
                            String name = new File(webArchive.getPath()).getName();
                            if (!d43.m4238("page_", name)) {
                                name = "page_filename_" + name;
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("icon_");
                            String uuid = webArchive.getUuid();
                            String uuid2 = UUID.randomUUID().toString();
                            int i6 = i3;
                            CharSequence[] charSequenceArr = new CharSequence[i6];
                            charSequenceArr[0] = uuid;
                            charSequenceArr[i2] = uuid2;
                            sb.append(d43.m4429(charSequenceArr));
                            sb.append(".png");
                            String sb2 = sb.toString();
                            arrayList.add(new StringPair(webArchive.getPath(), name));
                            arrayList.add(new StringPair(webArchive.getIcon_path(), sb2));
                            webArchive.setPath(name);
                            webArchive.setIcon_path(sb2);
                            i3 = i6;
                        }
                        q61Var.m8352(p7.m8078().m8101(), "key_saved_pages.json", m7397);
                        m7397.clear();
                    }
                }
                if (m8993.contains(7)) {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    HashMap m7390 = mz.m7342(mainActivity.getApplicationContext()).m7390();
                    q61Var.m8351(m7390.values(), "key_domain_part_limit.json");
                    m7390.clear();
                }
                if (m8993.contains(8)) {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    HashMap m7398 = mz.m7342(mainActivity.getApplicationContext()).m7398();
                    q61Var.m8351(m7398.values(), "key_website_limit.json");
                    m7398.clear();
                }
                if (m8993.contains(9)) {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    ArrayList m7405 = mz.m7342(mainActivity.getApplicationContext()).m7405();
                    q61Var.m8351(m7405, "key_adblock_whitelist2.json");
                    m7405.clear();
                    if (isCancelled()) {
                        throw new e2();
                    }
                    ArrayList m7367 = mz.m7342(mainActivity.getApplicationContext()).m7367(new AtomicInteger(0));
                    q61Var.m8352(p7.m8078().m8101(), "key_adblock_filter_sources.json", m7367);
                    m7367.clear();
                    if (isCancelled()) {
                        throw new e2();
                    }
                    zj0 m8972 = rz0.m8972(mainActivity.getApplicationContext());
                    ArrayList m10382 = m8972.m10382();
                    q61Var.m8352(p7.m8078().m8101(), "key_adblock_manual_filters.json", m10382);
                    m10382.clear();
                    if (isCancelled()) {
                        throw new e2();
                    }
                    ArrayList m10381 = m8972.m10381();
                    q61Var.m8352(p7.m8078().m8101(), "key_adblock_bad_filters.json", m10381);
                    m10381.clear();
                }
                if (m8993.contains(10)) {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    HashMap m7399 = mz.m7342(mainActivity.getApplicationContext()).m7399();
                    q61Var.m8351(m7399, "key_drm_video_play_response.json");
                    m7399.clear();
                }
                if (m8993.contains(11)) {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    HashSet m7386 = mz.m7342(mainActivity.getApplicationContext()).m7386();
                    q61Var.m8351(m7386, "key_disable_context_menu_response.json");
                    m7386.clear();
                }
                if (m8993.contains(12)) {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    HashMap m7395 = mz.m7342(mainActivity.getApplicationContext()).m7395();
                    q61Var.m8352(p7.m8078().m8101(), "key_site_settings.json", m7395.values());
                    m7395.clear();
                }
                if (m8993.contains(13)) {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    HashMap m7361 = mz.m7342(mainActivity.getApplicationContext()).m7361();
                    q61Var.m8351(m7361, "key_domain_to_app_mapping.json");
                    m7361.clear();
                }
                if (arrayList.size() > 0) {
                    if (isCancelled()) {
                        throw new e2();
                    }
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        StringPair stringPair = (StringPair) it5.next();
                        if (isCancelled()) {
                            throw new e2();
                        }
                        try {
                            fileInputStream = new lx0(stringPair.getKey()).m7012();
                            try {
                                q61Var.m8356(new ZipEntry(stringPair.getVal()));
                                byte[] bArr2 = new byte[8096];
                                while (true) {
                                    int read2 = fileInputStream.read(bArr2);
                                    if (read2 < 0) {
                                        break;
                                    }
                                    ((ZipOutputStream) q61Var.f12052).write(bArr2, 0, read2);
                                }
                                q61Var.m8349();
                            } catch (Throwable unused4) {
                            }
                        } catch (Throwable unused5) {
                            fileInputStream = null;
                        }
                        d43.m4387(fileInputStream);
                    }
                    arrayList.clear();
                }
            } catch (Throwable th4) {
                th = th4;
                z = true;
            }
        } catch (Throwable th5) {
            th = th5;
            z = true;
            q61Var = null;
            d43.m4387(q61Var);
            d43.m4408(lx0Var);
            if (th instanceof e2) {
            }
            d43.m4387(q61Var);
            return null;
        }
        if (isCancelled()) {
            throw new e2();
        }
        ((ZipOutputStream) q61Var.f12052).flush();
        d43.m4387(q61Var);
        this.f9574 = new c62(false, lx0Var.m7016());
        d43.m4387(q61Var);
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r5) {
        int i2 = this.f9573;
        MainActivity mainActivity = this.f9572;
        super.onPostExecute(r5);
        c62 c62Var = this.f9574;
        if (i2 != 0) {
            if (c62Var == null) {
                return;
            }
            if (!c62Var.f3580) {
                d43.m4244(mainActivity.getApplicationContext(), this.f9574.f3579, 1);
                return;
            }
        } else {
            if (c62Var == null) {
                return;
            }
            if (!c62Var.f3580) {
                new ei1(mainActivity).title(R.string.information).canceledOnTouchOutside(false).content(mainActivity.getBoldString(R.string.export_settings_success, this.f9574.f3579)).positiveText(R.string.action_ok).neutralText(R.string.action_share).onNeutral(new le1(this, 0)).show();
                return;
            }
        }
        d43.m4315(mainActivity.getApplicationContext(), this.f9574.f3579, 1);
    }
}
