package i;

import acr.browser.lightning.activity.UISettings;
import acr.browser.lightning.app.IDMContextWrapper;
import acr.browser.lightning.constant.StartPageShortcutStore;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.database.passwords.PasswordCredentialTarget;
import acr.browser.lightning.database.passwords.PasswordEntry;
import acr.browser.lightning.database.passwords.PasswordJsonCodec;
import acr.browser.lightning.database.passwords.PasswordTsvCodec;
import acr.browser.lightning.view.BookmarkSort;
import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.WebArchive;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.google.firebase.messaging.Constants;
import com.turbr00t.idm.R;
import idm.internet.download.manager.adblocker.HideElementInfo;
import idm.internet.download.manager.userscript.UserScriptWebsiteSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class lc {
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m6748(q61 q61Var, String str) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        try {
            q61Var.m8356(new ZipEntry("browser_passwords.json"));
            ((ZipOutputStream) q61Var.f12052).write(bytes);
            q61Var.m8349();
        } finally {
            Arrays.fill(bytes, (byte) 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:339:0x07cf, code lost:
    
        r9.m8349();
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x07d2, code lost:
    
        r4.close();
     */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static lx0 m6749(Context context, HistoryDatabase historyDatabase, String str, int i2, List list, xw0 xw0Var, String str2) {
        lx0 lx0Var;
        q61 q61Var;
        long j;
        lx0 lx0Var2;
        FileInputStream fileInputStream;
        int i3 = i2;
        q61 q61Var2 = null;
        try {
            ArrayList arrayList = new ArrayList();
            if (d43.m4746(list)) {
                throw new Exception(context.getString(R.string.no_option_selected));
            }
            lx0 lx0Var3 = new lx0(str + "/" + rz0.m8967(!TextUtils.isEmpty(str2)));
            try {
                FileOutputStream m7025 = lx0Var3.m7025(null);
                if (TextUtils.isEmpty(str2)) {
                    q61Var = new q61(m7025);
                } else {
                    try {
                        ic m6234 = jc.m6234(m7025, str2);
                        if (m6234 == null) {
                            d43.m4387(m7025);
                            throw new Exception(IDMContextWrapper.wrapWithAppLanguage(context).getString(R.string.backup_encryption_stream_init_failed));
                        }
                        q61Var = new q61(m6234);
                    } catch (Throwable th) {
                        th = th;
                        lx0Var = lx0Var3;
                        try {
                            d43.m4387(q61Var2);
                            d43.m4408(lx0Var);
                            throw th;
                        } catch (Throwable th2) {
                            d43.m4387(q61Var2);
                            throw th2;
                        }
                    }
                }
                try {
                    if (list.contains(0)) {
                        HashMap hashMap = new HashMap();
                        nx0 m4566 = d43.m4566(context);
                        boolean contains = list.contains(5);
                        j = 0;
                        TreeSet m4628 = d43.m4628("gdoauthinfo", "custom_rest_server_config");
                        Iterator it = m4566.m7606().iterator();
                        while (it.hasNext()) {
                            ot2 ot2Var = (ot2) it.next();
                            if (contains || !m4628.contains(ot2Var.f10878)) {
                                hashMap.put(ot2Var.f10878, ot2Var.f10876);
                            }
                        }
                        hashMap.put("abmfe", String.valueOf(d43.m4265()));
                        if (d43.m4575() > 0) {
                            hashMap.put("abmflut", String.valueOf(d43.m4575()));
                        }
                        if (!TextUtils.isEmpty(d43.m4258())) {
                            hashMap.put("dbfrl", d43.m4258());
                        }
                        String string = PreferenceManager.getDefaultSharedPreferences(context).getString("belpo", null);
                        if (!TextUtils.isEmpty(string)) {
                            hashMap.put("belpo", string);
                        }
                        q61Var.m8351(hashMap, "idm_settings.json");
                        hashMap.clear();
                        q61Var.m8351(UISettings.getInstance(context).exportToJson(), "ui_settings.json");
                        List O = rz0.O();
                        ArrayList m7407 = mz.m7342(context).m7407();
                        ArrayList arrayList2 = new ArrayList((O != null ? O.size() : 0) + m7407.size());
                        if (O != null) {
                            arrayList2.addAll(O);
                        }
                        if (xw0Var.isCancelled()) {
                            throw new e2();
                        }
                        if (!m7407.isEmpty()) {
                            arrayList2.addAll(m7407);
                            q61Var.m8352(p7.m8078().m8101(), "key_browser_menu_strip.json", m7407);
                            m7407.clear();
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            File file = new File(context.getFilesDir(), "icons");
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                MenuStripInfo menuStripInfo = (MenuStripInfo) it2.next();
                                if (xw0Var.isCancelled()) {
                                    throw new e2();
                                }
                                try {
                                    lx0 lx0Var4 = new lx0(menuStripInfo.getIconFile(file).getAbsolutePath());
                                    if (lx0Var4.m7014()) {
                                        try {
                                            fileInputStream = lx0Var4.m7012();
                                            try {
                                                q61Var.m8356(new ZipEntry("shortcut_icon_" + lx0Var4.m7008()));
                                                byte[] bArr = new byte[8096];
                                                while (true) {
                                                    int read = fileInputStream.read(bArr);
                                                    if (read < 0) {
                                                        break;
                                                    }
                                                    ((ZipOutputStream) q61Var.f12052).write(bArr, 0, read);
                                                }
                                                q61Var.m8349();
                                            } catch (Throwable unused) {
                                            }
                                        } catch (Throwable unused2) {
                                            fileInputStream = null;
                                        }
                                        d43.m4387(fileInputStream);
                                    }
                                } catch (Throwable unused3) {
                                }
                            }
                            arrayList2.clear();
                        }
                        File[] listFiles = StartPageShortcutStore.getPublishedTileIconDirectory(context).listFiles(new FilenameFilter() { // from class: i.kc
                            @Override // java.io.FilenameFilter
                            public final boolean accept(File file2, String str3) {
                                return str3.startsWith("tile_") && str3.endsWith(".png");
                            }
                        });
                        if (listFiles != null && listFiles.length > 0) {
                            Arrays.sort(listFiles, new k1(3));
                            for (File file2 : listFiles) {
                                if (xw0Var.isCancelled()) {
                                    throw new e2();
                                }
                                if (file2.isFile()) {
                                    m6750(q61Var, file2, file2.getName());
                                }
                            }
                        }
                    } else {
                        j = 0;
                    }
                    try {
                        if (!list.contains(1)) {
                            lx0Var = lx0Var3;
                        } else {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            DocumentBuilder newDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                            ArrayList m7704 = ((om2) ((mz) t80.m9252().f13863).f9939).m7704(false);
                            Collections.sort(m7704, new o80(i3, 0));
                            HashMap hashMap2 = new HashMap();
                            Iterator it3 = m7704.iterator();
                            int i4 = 0;
                            while (it3.hasNext()) {
                                DownloadInfo downloadInfo = (DownloadInfo) it3.next();
                                if (xw0Var.isCancelled()) {
                                    throw new e2();
                                }
                                LinkedHashMap linkedHashMap = (LinkedHashMap) hashMap2.get(Integer.valueOf(i4));
                                if (linkedHashMap != null) {
                                    lx0Var2 = lx0Var3;
                                    if (linkedHashMap.size() > 450) {
                                        i4++;
                                    } else {
                                        linkedHashMap.put(downloadInfo.getUUID(), downloadInfo);
                                        lx0Var3 = lx0Var2;
                                    }
                                } else {
                                    lx0Var2 = lx0Var3;
                                }
                                linkedHashMap = new LinkedHashMap();
                                hashMap2.put(Integer.valueOf(i4), linkedHashMap);
                                linkedHashMap.put(downloadInfo.getUUID(), downloadInfo);
                                lx0Var3 = lx0Var2;
                            }
                            lx0Var = lx0Var3;
                            m7704.clear();
                            for (Map.Entry entry : hashMap2.entrySet()) {
                                ArrayList<s80> m7384 = t80.m9252().m9257().m7384((LinkedHashMap) entry.getValue(), xw0Var);
                                if (xw0Var.isCancelled()) {
                                    throw new e2();
                                }
                                Collections.sort(m7384, new o80(i3, 2));
                                for (s80 s80Var : m7384) {
                                    if (xw0Var.isCancelled()) {
                                        throw new e2();
                                    }
                                    q61Var.m8351(m6752(newDocumentBuilder, s80Var.m9108(), s80Var.f13385), "download_info_" + s80Var.m9108().getId() + ".json");
                                }
                                m7384.clear();
                                ((LinkedHashMap) entry.getValue()).clear();
                                i3 = i2;
                            }
                            hashMap2.clear();
                        }
                        if (list.contains(2)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            y92 m8101 = p7.m8078().m8101();
                            ArrayList arrayList3 = new ArrayList(rz0.m8979(context).values());
                            BookmarkSort.sort(context, arrayList3);
                            q61Var.m8352(m8101, "key_bookmarks.json", arrayList3);
                        }
                        if (list.contains(3)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            q61Var.m8352(p7.m8078().m8101(), "key_history.json", historyDatabase.getAllHistoryRecordsForExport(xw0Var));
                        }
                        if (list.contains(4)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            ArrayList m7387 = mz.m7342(context).m7387();
                            if (!m7387.isEmpty()) {
                                q61Var.m8351(m7387, "key_last_saved_tabs_2.json");
                                m7387.clear();
                            }
                        }
                        if (list.contains(5)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            ArrayList m7389 = mz.m7342(context).m7389();
                            q61Var.m8351(m7389, "key_passwords.json");
                            m7389.clear();
                        }
                        if (list.contains(6)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            ArrayList m7397 = mz.m7342(context).m7397();
                            if (!m7397.isEmpty()) {
                                Iterator it4 = m7397.iterator();
                                while (it4.hasNext()) {
                                    WebArchive webArchive = (WebArchive) it4.next();
                                    if (xw0Var.isCancelled()) {
                                        throw new e2();
                                    }
                                    String name = new File(webArchive.getPath()).getName();
                                    if (!d43.m4238("page_", name)) {
                                        name = "page_filename_" + name;
                                    }
                                    String str3 = "icon_" + d43.m4429(webArchive.getUuid(), UUID.randomUUID().toString()) + ".png";
                                    arrayList.add(new StringPair(webArchive.getPath(), name));
                                    if (!TextUtils.isEmpty(webArchive.getIcon_path()) && new lx0(webArchive.getIcon_path()).m7014()) {
                                        arrayList.add(new StringPair(webArchive.getIcon_path(), str3));
                                    }
                                    webArchive.setPath(name);
                                    webArchive.setIcon_path(str3);
                                }
                                q61Var.m8352(p7.m8078().m8101(), "key_saved_pages.json", m7397);
                                m7397.clear();
                            }
                        }
                        if (list.contains(7)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            HashMap m7390 = mz.m7342(context).m7390();
                            q61Var.m8351(m7390.values(), "key_domain_part_limit.json");
                            m7390.clear();
                        }
                        if (list.contains(8)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            HashMap m7398 = mz.m7342(context).m7398();
                            q61Var.m8351(m7398.values(), "key_website_limit.json");
                            m7398.clear();
                        }
                        if (list.contains(9)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            ArrayList m7405 = mz.m7342(context).m7405();
                            q61Var.m8351(m7405, "key_adblock_whitelist2.json");
                            m7405.clear();
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            ArrayList m7367 = mz.m7342(context).m7367(new AtomicInteger(0));
                            q61Var.m8352(p7.m8078().m8101(), "key_adblock_filter_sources.json", m7367);
                            m7367.clear();
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            zj0 m8972 = rz0.m8972(context);
                            ArrayList m10382 = m8972.m10382();
                            q61Var.m8352(p7.m8078().m8101(), "key_adblock_manual_filters.json", m10382);
                            m10382.clear();
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            ArrayList m10381 = m8972.m10381();
                            q61Var.m8352(p7.m8078().m8101(), "key_adblock_bad_filters.json", m10381);
                            m10381.clear();
                        }
                        if (list.contains(10)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            HashMap m7399 = mz.m7342(context).m7399();
                            q61Var.m8351(m7399, "key_drm_video_play_response.json");
                            m7399.clear();
                        }
                        if (list.contains(11)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            HashSet m7386 = mz.m7342(context).m7386();
                            q61Var.m8351(m7386, "key_disable_context_menu_response.json");
                            m7386.clear();
                        }
                        if (list.contains(12)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            HashMap m7395 = mz.m7342(context).m7395();
                            q61Var.m8352(p7.m8078().m8101(), "key_site_settings.json", m7395.values());
                            m7395.clear();
                        }
                        if (list.contains(13)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            HashMap m7361 = mz.m7342(context).m7361();
                            q61Var.m8351(m7361, "key_domain_to_app_mapping.json");
                            m7361.clear();
                        }
                        if (list.contains(14)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            ArrayList m10380 = rz0.m8972(context).m10380();
                            if (!m10380.isEmpty()) {
                                Iterator it5 = m10380.iterator();
                                while (it5.hasNext()) {
                                    ((HideElementInfo) it5.next()).setId(0);
                                }
                                q61Var.m8352(p7.m8078().m8101(), "hide_element_rules.json", m10380);
                                m10380.clear();
                            }
                        }
                        if (list.contains(15)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            ArrayList m6751 = m6751(context);
                            if (!m6751.isEmpty()) {
                                m6748(q61Var, PasswordJsonCodec.encode(m6751));
                                m6751.clear();
                            }
                        }
                        if (list.contains(16)) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            k13 m6389 = k13.m6389(context);
                            ArrayList m6438 = m6389.m6438();
                            if (!m6438.isEmpty()) {
                                q61Var.m8351(m6438, "userscripts.json");
                                m6438.clear();
                            }
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            ArrayList m6421 = m6389.m6421();
                            if (!m6421.isEmpty()) {
                                Iterator it6 = m6421.iterator();
                                while (it6.hasNext()) {
                                    long j2 = j;
                                    ((UserScriptWebsiteSource) it6.next()).setId(j2);
                                    j = j2;
                                }
                                q61Var.m8351(m6421, "userscript_website_sources.json");
                                m6421.clear();
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            if (xw0Var.isCancelled()) {
                                throw new e2();
                            }
                            Iterator it7 = arrayList.iterator();
                            while (it7.hasNext()) {
                                StringPair stringPair = (StringPair) it7.next();
                                if (xw0Var.isCancelled()) {
                                    throw new e2();
                                }
                                FileInputStream m7012 = new lx0(stringPair.getKey()).m7012();
                                if (m7012 == null) {
                                    throw new IOException(context.getString(R.string.backup_read_failed, stringPair.getKey()));
                                }
                                try {
                                    q61Var.m8356(new ZipEntry(stringPair.getVal()));
                                    byte[] bArr2 = new byte[8096];
                                    while (true) {
                                        int read2 = m7012.read(bArr2);
                                        if (read2 < 0) {
                                            break;
                                        }
                                        if (xw0Var.isCancelled()) {
                                            throw new e2();
                                        }
                                        ((ZipOutputStream) q61Var.f12052).write(bArr2, 0, read2);
                                    }
                                } finally {
                                }
                            }
                            arrayList.clear();
                        }
                        if (xw0Var.isCancelled()) {
                            throw new e2();
                        }
                        ((ZipOutputStream) q61Var.f12052).flush();
                        q61Var.close();
                        HashMap hashMap3 = d43.O;
                        return lx0Var;
                    } catch (Throwable th3) {
                        th = th3;
                        q61Var2 = q61Var;
                        d43.m4387(q61Var2);
                        d43.m4408(lx0Var);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    lx0Var = lx0Var3;
                }
            } catch (Throwable th5) {
                th = th5;
                lx0Var = lx0Var3;
                q61Var2 = null;
            }
        } catch (Throwable th6) {
            th = th6;
            q61Var2 = null;
            lx0Var = null;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m6750(q61 q61Var, File file, String str) {
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new lx0(file).m7012();
            q61Var.m8356(new ZipEntry(str));
            byte[] bArr = new byte[8192];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read == -1) {
                    q61Var.m8349();
                    return;
                }
                ((ZipOutputStream) q61Var.f12052).write(bArr, 0, read);
            }
        } finally {
            d43.m4387(fileInputStream);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static ArrayList m6751(Context context) {
        List<PasswordEntry> m9041 = rz0.m9041(context, true);
        if (m9041 == null) {
            m9041 = Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(m9041.size());
        for (PasswordEntry passwordEntry : m9041) {
            String normalizeStoredTarget = PasswordCredentialTarget.normalizeStoredTarget(passwordEntry.getDomain());
            if (normalizeStoredTarget == null) {
                jk.m6318(IDMContextWrapper.wrapWithAppLanguage(context).getString(R.string.backup_password_export_invalid_credential_target));
                return null;
            }
            arrayList.add(new PasswordTsvCodec.Record(normalizeStoredTarget, passwordEntry.getUsername(), passwordEntry.hasStoredPassword() ? passwordEntry.getDecryptedPassword() : "", passwordEntry.getNotes(), passwordEntry.isHttpsOnly()));
        }
        return arrayList;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static String m6752(DocumentBuilder documentBuilder, DownloadInfo downloadInfo, List list) {
        documentBuilder.reset();
        Document newDocument = documentBuilder.newDocument();
        Element createElement = newDocument.createElement("idm");
        newDocument.appendChild(createElement);
        Element createElement2 = newDocument.createElement("downloadInfo");
        createElement.appendChild(createElement2);
        m6754(newDocument, createElement2, "version", 30257L);
        m6753(newDocument, createElement2, "tag", downloadInfo.getUUID());
        m6753(newDocument, createElement2, "userAgent", downloadInfo.getUserAgent());
        m6753(newDocument, createElement2, "dir", downloadInfo.getDir());
        m6755(newDocument, createElement2, "dirIsFolder", downloadInfo.isDirIsFolder());
        m6753(newDocument, createElement2, "name", downloadInfo.getName());
        m6753(newDocument, createElement2, "original_name", downloadInfo.getNameOrig());
        m6753(newDocument, createElement2, "uri", downloadInfo.getUri());
        m6753(newDocument, createElement2, "audio_uri", downloadInfo.getAudioUri());
        m6753(newDocument, createElement2, "referer", downloadInfo.getReferer());
        m6753(newDocument, createElement2, "refererOriginal", downloadInfo.getRefererOriginal());
        m6753(newDocument, createElement2, "contentType", downloadInfo.getContentType());
        m6754(newDocument, createElement2, "length", downloadInfo.getLength());
        m6755(newDocument, createElement2, "acceptRanges", downloadInfo.isAcceptRanges());
        m6754(newDocument, createElement2, "threadnum", downloadInfo.getThreadnum());
        m6754(newDocument, createElement2, "threadCount", downloadInfo.getThreadCount());
        m6753(newDocument, createElement2, "user", d43.m4437(downloadInfo.getUser()));
        m6753(newDocument, createElement2, "pass", d43.m4437(downloadInfo.getPass()));
        m6754(newDocument, createElement2, "state", downloadInfo.getState());
        m6754(newDocument, createElement2, Constants.IPC_BUNDLE_KEY_SEND_ERROR, downloadInfo.getError());
        m6754(newDocument, createElement2, "type", downloadInfo.getType());
        m6754(newDocument, createElement2, "maxRetries", downloadInfo.getMaxRetries());
        m6754(newDocument, createElement2, "resume", downloadInfo.getResume().getValue());
        m6754(newDocument, createElement2, "addedOn", downloadInfo.getAddedOn());
        m6754(newDocument, createElement2, "completedOn", downloadInfo.getCompletedOn());
        m6755(newDocument, createElement2, "scheduled", downloadInfo.isScheduled());
        m6754(newDocument, createElement2, "downLimit", downloadInfo.getDownLimitReal());
        m6754(newDocument, createElement2, "upLimit", downloadInfo.getUpLimitReal());
        m6755(newDocument, createElement2, "wifiOnly", downloadInfo.isWifiOnly());
        m6755(newDocument, createElement2, "proxy", downloadInfo.isProxy());
        m6755(newDocument, createElement2, "retry", downloadInfo.isRetry());
        m6755(newDocument, createElement2, "advanceDownloadMethod", downloadInfo.isAdvanceDownloadMethod());
        m6754(newDocument, createElement2, "linkType", downloadInfo.getLinkType());
        m6754(newDocument, createElement2, "specialType", downloadInfo.getSpecialType());
        m6754(newDocument, createElement2, "m3u8Threadnum", downloadInfo.getM3u8Threadnum());
        m6754(newDocument, createElement2, "useReferer", downloadInfo.getUseReferer());
        m6755(newDocument, createElement2, "useDBResume", downloadInfo.isUseDBResume());
        m6753(newDocument, createElement2, "cookies", downloadInfo.getCookies());
        m6755(newDocument, createElement2, "old_m3u8_type", downloadInfo.isOldM3u8Type());
        m6755(newDocument, createElement2, "has_no_audio", downloadInfo.isHasNoAudio());
        m6755(newDocument, createElement2, "old_parts_type", downloadInfo.isOldPartsType());
        m6755(newDocument, createElement2, "conversion_needed", downloadInfo.isConversionNeeded());
        m6753(newDocument, createElement2, "runtime", String.valueOf(downloadInfo.getRuntime()));
        m6755(newDocument, createElement2, "use_uuid4_parts", downloadInfo.isUseUuidForPartsName());
        m6753(newDocument, createElement2, "content_encoding", downloadInfo.getContentEncoding());
        m6754(newDocument, createElement2, "active_time", downloadInfo.getActiveTimeForSave());
        m6755(newDocument, createElement2, "is_m3u8", downloadInfo.isM3u8());
        m6755(newDocument, createElement2, "is_m3u8_encrypted", downloadInfo.isM3u8EncryptedStream());
        m6755(newDocument, createElement2, "is_split_type", downloadInfo.isSplitFileType());
        m6754(newDocument, createElement2, "part_count", downloadInfo.getTotalPartsCount());
        m6754(newDocument, createElement2, "m3u8_percent_completeion", downloadInfo.getTotalPartsFinished());
        m6754(newDocument, createElement2, "download_info_version", downloadInfo.getVersion());
        m6754(newDocument, createElement2, "torrent_finished", downloadInfo.getFinished());
        m6755(newDocument, createElement2, "ffmpeg_concat_required", downloadInfo.isfFmpegConcatRequired());
        m6755(newDocument, createElement2, "ffmpeg_concat_required_audio", downloadInfo.isfFmpegConcatRequiredForAudio());
        m6755(newDocument, createElement2, "ffmpeg_concat_required_video", downloadInfo.isfFmpegConcatRequiredForVideo());
        m6753(newDocument, createElement2, "identifier", downloadInfo.getIdentifier());
        m6753(newDocument, createElement2, "additional_headers", downloadInfo.getAdditionalHeaders());
        m6755(newDocument, createElement2, "m3u8_key_req", downloadInfo.isM3u8DecryptionKeyRequired());
        m6753(newDocument, createElement2, "initial_url", downloadInfo.getInitialUrl());
        m6755(newDocument, createElement2, "secure_uri", downloadInfo.isSecureUri());
        m6753(newDocument, createElement2, "additional_fields", downloadInfo.getAdditionalFields());
        m6754(newDocument, createElement2, "flags", downloadInfo.getFlags());
        m6753(newDocument, createElement2, "script_id", downloadInfo.getScriptId());
        m6753(newDocument, createElement2, "script_download_id", downloadInfo.getScriptDownloadId());
        m6755(newDocument, createElement2, "system_download", downloadInfo.isSystemDownload());
        m6754(newDocument, createElement2, "system_download_id", downloadInfo.getSystemDownloadId());
        m6755(newDocument, createElement2, "is_torrent", downloadInfo.isTorrent());
        if (downloadInfo.isTorrent()) {
            Torrent torrent = downloadInfo.getTorrent();
            m6753(newDocument, createElement2, "info_hash", torrent.getHash());
            m6755(newDocument, createElement2, "is_sequential", torrent.isSequential());
            m6753(newDocument, createElement2, "file_priorities", torrent.getFilePrioritiesText());
            m6753(newDocument, createElement2, "file_progress", torrent.getFileProgressText());
            m6753(newDocument, createElement2, "new_trackers", torrent.getNewTrackersText());
            m6754(newDocument, createElement2, "torrent_seeders", torrent.getSeeders());
            m6754(newDocument, createElement2, "torrent_leechers", torrent.getLeechers());
            m6755(newDocument, createElement2, "new_torrent", torrent.isNewTorrent());
        }
        m6755(newDocument, createElement2, "hidden", downloadInfo.isHidden());
        m6754(newDocument, createElement2, "ordernum", downloadInfo.getOrderNum());
        m6755(newDocument, createElement2, "move_file", downloadInfo.isMoveFile());
        m6755(newDocument, createElement2, "moved", downloadInfo.isMoved());
        Node createElement3 = newDocument.createElement("threadInfos");
        createElement.appendChild(createElement3);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ThreadInfo threadInfo = (ThreadInfo) it.next();
                Element createElement4 = newDocument.createElement("threadInfo");
                createElement3.appendChild(createElement4);
                m6754(newDocument, createElement4, "id", threadInfo.f1790);
                m6754(newDocument, createElement4, "start", threadInfo.f1793);
                m6754(newDocument, createElement4, "end", threadInfo.f1792);
                m6754(newDocument, createElement4, "finished", threadInfo.f1787);
                m6754(newDocument, createElement4, "length", threadInfo.f1788);
                m6754(newDocument, createElement4, "position", threadInfo.f1789);
                m6753(newDocument, createElement4, "threadUrl", threadInfo.m2646());
                m6753(newDocument, createElement4, "threadUrlResoluted", threadInfo.m2650());
                m6753(newDocument, createElement4, "m3u8key", threadInfo.m2653());
                m6753(newDocument, createElement4, "m3u8iv", threadInfo.m2652());
                m6754(newDocument, createElement4, "split_file_type", threadInfo.f1796);
                m6755(newDocument, createElement4, "has_byte_range", threadInfo.f1798);
                m6753(newDocument, createElement4, "content_encoding", threadInfo.m2656());
                m6754(newDocument, createElement4, "m3u8_thread_type", threadInfo.f1799);
                m6753(newDocument, createElement4, "m3u8_raw_url", threadInfo.m2647());
            }
        }
        Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
        DOMSource dOMSource = new DOMSource(newDocument);
        StringWriter stringWriter = new StringWriter();
        newTransformer.transform(dOMSource, new StreamResult(stringWriter));
        String stringBuffer = stringWriter.getBuffer().toString();
        stringWriter.close();
        return stringBuffer;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m6753(Document document, Element element, String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        Element createElement = document.createElement(str);
        createElement.appendChild(document.createTextNode(str2));
        element.appendChild(createElement);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m6754(Document document, Element element, String str, long j) {
        m6753(document, element, str, String.valueOf(j));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m6755(Document document, Element element, String str, boolean z) {
        m6753(document, element, str, String.valueOf(z));
    }
}
