package i;

import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.database.HistoryRecord;
import acr.browser.lightning.utils.AdBlockRefreshEvent;
import acr.browser.lightning.view.BookmarkSort;
import acr.browser.lightning.view.BookmarksMap;
import acr.browser.lightning.view.BookmarksWriter;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Base64;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.WebArchive;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.DataUsageInfo;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import com.aspsine.multithreaddownload.util.Credential;
import com.aspsine.multithreaddownload.util.DomainPartLimit;
import com.aspsine.multithreaddownload.util.WebsiteLimit;
import com.turbr00t.idm.R;
import idm.internet.download.manager.CheckAppVersion;
import idm.internet.download.manager.IDMTileServicePrimary;
import idm.internet.download.manager.IDMTileServiceQuaternary;
import idm.internet.download.manager.IDMTileServiceSecondary;
import idm.internet.download.manager.IDMTileServiceTertiary;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.adblocker.BadFilterInfo;
import idm.internet.download.manager.adblocker.ManualFilterInfo;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class of1 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f10695;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public c62 f10696;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f10697;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f10698;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f10699;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f10700;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f10701;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ t80 f10702;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of1(t80 t80Var, Activity activity, ArrayList arrayList) {
        super(activity, false, -1);
        this.f10702 = t80Var;
        this.f10697 = arrayList;
        this.f10698 = false;
        this.f10699 = false;
        this.f10701 = false;
        this.f10700 = false;
        this.f10695 = false;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        synchronized (mz.m7342(((MainActivity) this.f10702.f13864).getApplicationContext())) {
            m7654();
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:9)(2:20|(1:22))|10|(2:12|13)(2:15|(2:17|18)(1:19)))(2:24|(1:26)(1:28)))(2:29|(1:31)(1:32))|27|6|7|(0)(0)|10|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0090 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:7:0x0077, B:9:0x007b, B:20:0x0090, B:22:0x0094), top: B:6:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x007b A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:7:0x0077, B:9:0x007b, B:20:0x0090, B:22:0x0094), top: B:6:0x0077 }] */
    @Override // i.kr0, i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostExecute(Void r9) {
        Context applicationContext;
        CharSequence string;
        MainActivity mainActivity = (MainActivity) this.f10702.f13864;
        super.onPostExecute(r9);
        c62 c62Var = this.f10696;
        if (c62Var != null) {
            if (c62Var.f3580) {
                d43.m4315(mainActivity.getApplicationContext(), this.f10696.f3579, 1);
                if (!this.f10700) {
                    rz0.m9082(mainActivity.getApplicationContext(), new Intent(mainActivity, (Class<?>) CheckAppVersion.class).putExtra("extra_parse_ab_list", true));
                } else if (this.f10701) {
                    rz0.m9086(mainActivity.getApplicationContext(), new AdBlockRefreshEvent());
                }
                if (this.f10698) {
                    if (this.f10699) {
                        new ng1(mainActivity, false, 0).execute();
                        return;
                    }
                    return;
                } else {
                    rz0.m9053(mainActivity.getApplicationContext());
                    Context applicationContext2 = mainActivity.getApplicationContext();
                    int[] iArr = t8.f13848;
                    p7.m8078().m8122(new y7(applicationContext2.getApplicationContext(), 1));
                    return;
                }
            }
            if (this.f10695) {
                applicationContext = mainActivity.getApplicationContext();
                string = TextUtils.concat(this.f10696.f3579, ". ", mainActivity.getString(R.string.device_restart_required_message));
            } else {
                applicationContext = mainActivity.getApplicationContext();
                string = this.f10696.f3579;
            }
        } else if (this.f10695) {
            applicationContext = mainActivity.getApplicationContext();
            string = TextUtils.concat(mainActivity.getString(R.string.import_complete), ". ", mainActivity.getString(R.string.device_restart_required_message));
        } else {
            applicationContext = mainActivity.getApplicationContext();
            string = mainActivity.getString(R.string.import_complete);
        }
        d43.m4244(applicationContext, string, 1);
        if (!this.f10700) {
        }
        if (this.f10698) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:526:0x0c9f, code lost:
    
        if (r17.getName().startsWith("page_") != false) goto L466;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0903 A[Catch: all -> 0x0d5c, TryCatch #35 {all -> 0x0d5c, blocks: (B:98:0x0d22, B:273:0x0673, B:275:0x0682, B:276:0x0695, B:278:0x06c6, B:279:0x06da, B:284:0x068f, B:286:0x06ce, B:288:0x06f4, B:292:0x070f, B:294:0x071f, B:296:0x072a, B:298:0x073f, B:299:0x0743, B:301:0x0749, B:303:0x076b, B:304:0x076e, B:305:0x0775, B:307:0x0781, B:309:0x078d, B:311:0x07a2, B:312:0x07a6, B:314:0x07ac, B:316:0x07c8, B:317:0x07cc, B:318:0x07d3, B:320:0x07df, B:322:0x07e5, B:324:0x07fa, B:326:0x0800, B:327:0x0810, B:329:0x0816, B:331:0x082a, B:334:0x083a, B:337:0x086c, B:338:0x087b, B:340:0x0887, B:342:0x088d, B:344:0x08a2, B:346:0x08a8, B:347:0x08c2, B:349:0x08c8, B:351:0x08e4, B:353:0x08ee, B:354:0x08f9, B:356:0x0903, B:358:0x0910, B:366:0x08f6, B:368:0x0921, B:370:0x0929, B:371:0x093d, B:372:0x0946, B:374:0x0952, B:376:0x0958, B:378:0x096d, B:380:0x0973, B:382:0x098e, B:383:0x0992, B:385:0x0998, B:387:0x09a8, B:389:0x09c4, B:396:0x09d5, B:397:0x09f9, B:399:0x09ff, B:400:0x0a98, B:402:0x09dd, B:403:0x09e5, B:405:0x09eb, B:408:0x0a0f, B:410:0x0a1d, B:412:0x0a23, B:414:0x0a38, B:416:0x0a3e, B:418:0x0a50, B:419:0x0a5d, B:421:0x0a63, B:423:0x0a79, B:428:0x0a7f, B:429:0x0a89, B:431:0x0a8f, B:433:0x0a9f, B:435:0x0aab, B:437:0x0ab7, B:439:0x0acc, B:441:0x0ad2, B:442:0x0ada, B:444:0x0ae0, B:446:0x0af3, B:449:0x0b05, B:452:0x0b17, B:453:0x0b1f, B:455:0x0b2b, B:457:0x0b37, B:459:0x0b4c, B:461:0x0b52, B:462:0x0b56, B:464:0x0b5c, B:466:0x0b6e, B:467:0x0b76, B:469:0x0b82, B:471:0x0b8e, B:473:0x0ba3, B:475:0x0ba9, B:476:0x0bad, B:478:0x0bb3, B:480:0x0bce, B:481:0x0bd7, B:483:0x0be3, B:485:0x0bef, B:487:0x0c04, B:489:0x0c0a, B:490:0x0c25, B:492:0x0c2b, B:522:0x0c7b, B:523:0x0c87, B:525:0x0c95, B:527:0x0ca1, B:546:0x0d15, B:549:0x0d1f, B:655:0x0d51), top: B:272:0x0673 }] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x091c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0df2 A[Catch: all -> 0x0df5, TRY_LEAVE, TryCatch #14 {all -> 0x0df5, blocks: (B:54:0x0ded, B:40:0x0df2), top: B:53:0x0ded }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0df7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0e0c A[Catch: all -> 0x0e14, TRY_LEAVE, TryCatch #31 {all -> 0x0e14, blocks: (B:46:0x0dfa, B:48:0x0e0c), top: B:45:0x0dfa }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0ded A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7654() {
        HashSet hashSet;
        DocumentBuilder documentBuilder;
        HashSet hashSet2;
        SQLiteDatabase sQLiteDatabase;
        String m7897;
        SQLiteDatabase sQLiteDatabase2;
        HashSet hashSet3;
        DocumentBuilder documentBuilder2;
        HashSet hashSet4;
        SQLiteDatabase sQLiteDatabase3;
        ZipInputStream zipInputStream;
        String str;
        File file;
        ZipInputStream zipInputStream2;
        SQLiteDatabase sQLiteDatabase4;
        InputStreamReader inputStreamReader;
        byte[] bArr;
        HashSet hashSet5;
        InputStreamReader inputStreamReader2;
        byte[] bArr2;
        String str2;
        qm qmVar;
        HashSet hashSet6;
        Integer num;
        Integer num2;
        HashSet hashSet7;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        lx0 lx0Var;
        Map map;
        Map map2;
        HashSet hashSet8;
        Iterator it;
        Integer num3;
        List list;
        Set set;
        Map map3;
        List<BadFilterInfo> list2;
        List list3;
        List list4;
        List<ManualFilterInfo> list5;
        List list6;
        Integer num4;
        List list7;
        List<HostSource> list8;
        List list9;
        HashSet hashSet9;
        String str3;
        List list10;
        HashSet hashSet10;
        String str4;
        Iterator it2;
        String path;
        HashSet hashSet11;
        String path2;
        List<StringPair> list11;
        List list12;
        boolean z;
        List<BookMarkItem> list13;
        FileOutputStream fileOutputStream3;
        List list14;
        SQLiteDatabase sQLiteDatabase5;
        String str5 = "/";
        Integer num5 = 9;
        Integer num6 = 0;
        t80 t80Var = this.f10702;
        lx0 lx0Var2 = (lx0) t80Var.f13865;
        MainActivity mainActivity = (MainActivity) t80Var.f13864;
        try {
            documentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            try {
                SQLiteDatabase m7396 = mz.m7342(mainActivity.getApplicationContext()).m7396();
                try {
                    m7396.beginTransaction();
                    HashSet m7377 = mz.m7342(mainActivity.getApplicationContext()).m7377();
                    try {
                        if (rz0.m9021(lx0Var2.m7008())) {
                            try {
                                try {
                                    qm qmVar2 = new qm(false, (xw0) this);
                                    try {
                                        ArrayList m8992 = rz0.m8992(mainActivity.getApplicationContext());
                                        if (m8992.size() > 0) {
                                            try {
                                                str = (String) m8992.get(0);
                                            } catch (Throwable th) {
                                                th = th;
                                                documentBuilder2 = documentBuilder;
                                                hashSet4 = m7377;
                                                sQLiteDatabase3 = m7396;
                                                zipInputStream = null;
                                            }
                                        } else {
                                            str = null;
                                        }
                                        file = new File(mainActivity.getFilesDir(), "icons");
                                        zipInputStream2 = new ZipInputStream(lx0Var2.m7012());
                                        try {
                                            inputStreamReader = new InputStreamReader(zipInputStream2);
                                            bArr = new byte[8192];
                                            hashSet5 = new HashSet();
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        documentBuilder2 = documentBuilder;
                                        hashSet4 = m7377;
                                        sQLiteDatabase3 = m7396;
                                        zipInputStream = null;
                                    }
                                    while (true) {
                                        ZipEntry nextEntry = zipInputStream2.getNextEntry();
                                        if (nextEntry == null) {
                                            break;
                                        }
                                        if (nextEntry.getName().equals("settings.txt")) {
                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                            while (true) {
                                                int read = zipInputStream2.read(bArr);
                                                if (read < 0) {
                                                    break;
                                                }
                                                DocumentBuilder documentBuilder3 = documentBuilder;
                                                try {
                                                    byteArrayOutputStream.write(bArr, 0, read);
                                                    documentBuilder = documentBuilder3;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    hashSet4 = m7377;
                                                    sQLiteDatabase3 = m7396;
                                                    zipInputStream = zipInputStream2;
                                                    documentBuilder2 = documentBuilder3;
                                                }
                                            }
                                            DocumentBuilder documentBuilder4 = documentBuilder;
                                            InputStreamReader inputStreamReader3 = inputStreamReader;
                                            HashSet hashSet12 = m7377;
                                            try {
                                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                bArr2 = bArr;
                                                hashSet7 = hashSet5;
                                                inputStreamReader2 = inputStreamReader3;
                                                documentBuilder = documentBuilder4;
                                                try {
                                                    m7655(documentBuilder, hashSet12, byteArray, str, hashSet7);
                                                    byteArrayOutputStream.reset();
                                                    documentBuilder2 = documentBuilder;
                                                    hashSet6 = hashSet12;
                                                    str2 = str5;
                                                    num = num5;
                                                    num2 = num6;
                                                    sQLiteDatabase5 = m7396;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    m7377 = hashSet12;
                                                    documentBuilder2 = documentBuilder;
                                                    hashSet4 = m7377;
                                                    sQLiteDatabase4 = m7396;
                                                    zipInputStream = zipInputStream2;
                                                    sQLiteDatabase3 = sQLiteDatabase4;
                                                    th.printStackTrace();
                                                    qmVar2.m8650();
                                                    throw th;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                m7377 = hashSet12;
                                                documentBuilder = documentBuilder4;
                                            }
                                        } else {
                                            inputStreamReader2 = inputStreamReader;
                                            bArr2 = bArr;
                                            HashSet hashSet13 = hashSet5;
                                            sQLiteDatabase4 = m7396;
                                            try {
                                                boolean equals = nextEntry.getName().equals("idm_settings.json");
                                                ArrayList arrayList = this.f10697;
                                                HashSet hashSet14 = hashSet13;
                                                str2 = str5;
                                                if (equals) {
                                                    try {
                                                        if (arrayList.contains(num6)) {
                                                            Map map4 = (Map) d43.m4565().m10089(inputStreamReader2, new xe1().getType());
                                                            String str6 = (String) map4.remove("abmfe");
                                                            String str7 = (String) map4.remove("abmflut");
                                                            String str8 = (String) map4.remove("dbfrl");
                                                            String str9 = (String) map4.remove("belpo");
                                                            d43.m4465("true".equalsIgnoreCase(str6));
                                                            if (TextUtils.isEmpty(str7)) {
                                                                qmVar = qmVar2;
                                                            } else {
                                                                qmVar = qmVar2;
                                                                try {
                                                                    d43.m4222(d43.m4247(str7, 0L));
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                    hashSet4 = m7377;
                                                                    qmVar2 = qmVar;
                                                                    documentBuilder2 = documentBuilder;
                                                                    zipInputStream = zipInputStream2;
                                                                    sQLiteDatabase3 = sQLiteDatabase4;
                                                                    th.printStackTrace();
                                                                    qmVar2.m8650();
                                                                    throw th;
                                                                }
                                                            }
                                                            if (!TextUtils.isEmpty(str8)) {
                                                                d43.m4477(str8);
                                                            }
                                                            if (!TextUtils.isEmpty(str9)) {
                                                                rz0.m9052(mainActivity.getApplicationContext(), str9);
                                                            }
                                                            nx0 m4566 = d43.m4566(mainActivity.getApplicationContext());
                                                            ((p7) m4566.f10423).getClass();
                                                            for (Map.Entry entry : map4.entrySet()) {
                                                                if (entry.getValue() != null) {
                                                                    m4566.m7590((String) entry.getKey(), (String) entry.getValue());
                                                                    if ("tile_action_p".equals(entry.getKey())) {
                                                                        try {
                                                                            if (!rz0.m9083(mainActivity, IDMTileServicePrimary.class, d43.m4248((String) entry.getValue()) != 16)) {
                                                                            }
                                                                        } catch (Throwable unused) {
                                                                        }
                                                                    } else if ("tile_action_s".equals(entry.getKey())) {
                                                                        if (!rz0.m9083(mainActivity, IDMTileServiceSecondary.class, d43.m4248((String) entry.getValue()) != 16)) {
                                                                        }
                                                                    } else if ("tile_action_t".equals(entry.getKey())) {
                                                                        if (!rz0.m9083(mainActivity, IDMTileServiceTertiary.class, d43.m4248((String) entry.getValue()) != 16)) {
                                                                        }
                                                                    } else if ("tile_action_q".equals(entry.getKey())) {
                                                                        if (!rz0.m9083(mainActivity, IDMTileServiceQuaternary.class, d43.m4248((String) entry.getValue()) != 16)) {
                                                                        }
                                                                    }
                                                                    this.f10695 = true;
                                                                }
                                                            }
                                                            map4.clear();
                                                            m4566.m7609("server_check_day");
                                                            ((p7) m4566.f10423).getClass();
                                                            d43.m4561(mainActivity.getApplicationContext(), true);
                                                            this.f10698 = true;
                                                            if (!d43.m4717(mainActivity.getApplicationContext())) {
                                                                d43.m4567(mainActivity.getApplicationContext()).getClass();
                                                                DataUsageInfo m7826 = ox0.m7826();
                                                                d43.m4567(mainActivity.getApplicationContext()).getClass();
                                                                DataUsageInfo m7829 = ox0.m7829();
                                                                d43.m4567(mainActivity.getApplicationContext()).getClass();
                                                                DataUsageInfo m7830 = ox0.m7830();
                                                                v00 v00Var = v00.f14937;
                                                                if (m7826 != null && m7826.isEnabled()) {
                                                                    m7826.setEnabled(false);
                                                                    d43.m4567(mainActivity.getApplicationContext()).getClass();
                                                                    ox0.m7832(m7826, v00Var);
                                                                }
                                                                if (m7829 != null && m7829.isEnabled()) {
                                                                    m7829.setEnabled(false);
                                                                    d43.m4567(mainActivity.getApplicationContext()).getClass();
                                                                    ox0.m7833(m7829, v00Var);
                                                                }
                                                                if (m7830 != null && m7830.isEnabled()) {
                                                                    m7830.setEnabled(false);
                                                                    d43.m4567(mainActivity.getApplicationContext()).getClass();
                                                                    ox0.m7834(m7830, v00Var);
                                                                }
                                                            }
                                                            rz0.m9059(mainActivity.getApplicationContext(), null);
                                                            qmVar2 = qmVar;
                                                        }
                                                        documentBuilder2 = documentBuilder;
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        qmVar = qmVar2;
                                                    }
                                                } else {
                                                    qmVar = qmVar2;
                                                    if (nextEntry.getName().equals("key_browser_menu_strip.json")) {
                                                        if (arrayList.contains(num6) && (list14 = (List) p7.m8078().m8079(inputStreamReader2, new gf1().getType())) != null && list14.size() > 0) {
                                                            mz.m7342(mainActivity.getApplicationContext()).m7445(list14);
                                                            list14.clear();
                                                        }
                                                    } else if (!nextEntry.getName().startsWith("shortcut_icon_")) {
                                                        if (nextEntry.getName().startsWith("download_info_")) {
                                                            try {
                                                                if (arrayList.contains(1)) {
                                                                    String str10 = (String) d43.m4565().m10085(inputStreamReader2, String.class);
                                                                    if (!TextUtils.isEmpty(str10)) {
                                                                        s80 m10770 = MainActivity.m10770(mainActivity, documentBuilder, str10, true);
                                                                        if (m10770 != null) {
                                                                            if (m7377.contains(m10770.m9108().getUUID().toUpperCase(Locale.ROOT))) {
                                                                                qmVar2 = qmVar;
                                                                            } else {
                                                                                qmVar2 = qmVar;
                                                                                qmVar2.m8657(m10770);
                                                                            }
                                                                            m10770.m9109();
                                                                        } else {
                                                                            qmVar2 = qmVar;
                                                                        }
                                                                        this.f10699 = true;
                                                                    }
                                                                }
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                qmVar2 = qmVar;
                                                                documentBuilder2 = documentBuilder;
                                                                hashSet4 = m7377;
                                                                zipInputStream = zipInputStream2;
                                                                sQLiteDatabase3 = sQLiteDatabase4;
                                                                th.printStackTrace();
                                                                qmVar2.m8650();
                                                                throw th;
                                                            }
                                                        } else {
                                                            qmVar2 = qmVar;
                                                            if (!nextEntry.getName().equals("key_bookmarks.json")) {
                                                                documentBuilder2 = documentBuilder;
                                                                if (nextEntry.getName().equals("key_history.json")) {
                                                                    if (arrayList.contains(3) && (list12 = (List) p7.m8078().m8079(inputStreamReader2, new if1().getType())) != null) {
                                                                        boolean beginTransaction = mainActivity.f17918.beginTransaction();
                                                                        try {
                                                                            for (Iterator it3 = list12.iterator(); it3.hasNext(); it3 = it3) {
                                                                                HistoryRecord historyRecord = (HistoryRecord) it3.next();
                                                                                List list15 = list12;
                                                                                z = beginTransaction;
                                                                                try {
                                                                                    mainActivity.f17918.visitHistoryItem(historyRecord.getUrl(), historyRecord.getTitle(), historyRecord.getModifiedDate());
                                                                                    list12 = list15;
                                                                                    beginTransaction = z;
                                                                                } catch (Throwable th10) {
                                                                                    th = th10;
                                                                                    if (z) {
                                                                                        mainActivity.f17918.endTransaction();
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                            List list16 = list12;
                                                                            if (beginTransaction) {
                                                                                mainActivity.f17918.setTransactionSuccessful();
                                                                                mainActivity.f17918.endTransaction();
                                                                            }
                                                                            list16.clear();
                                                                        } catch (Throwable th11) {
                                                                            th = th11;
                                                                            z = beginTransaction;
                                                                        }
                                                                    }
                                                                } else if (nextEntry.getName().equals("key_last_saved_tabs_2.json")) {
                                                                    if (arrayList.contains(4) && (list11 = (List) p7.m8078().m8079(inputStreamReader2, new jf1().getType())) != null) {
                                                                        mz.m7342(mainActivity.getApplicationContext()).m7368();
                                                                        int i2 = 0;
                                                                        for (StringPair stringPair : list11) {
                                                                            List list17 = list11;
                                                                            if (!d43.m4238("data:", stringPair.getKey())) {
                                                                                int i3 = i2 + 1;
                                                                                mz.m7342(mainActivity.getApplicationContext()).m7347(i3, stringPair.getKey(), stringPair.getVal(), stringPair.isBol(), 0);
                                                                                i2 = i3;
                                                                            }
                                                                            list11 = list17;
                                                                        }
                                                                        list11.clear();
                                                                    }
                                                                } else if (!nextEntry.getName().equals("key_passwords.json")) {
                                                                    if (nextEntry.getName().equals("key_saved_pages.json")) {
                                                                        if (!arrayList.contains(6) || TextUtils.isEmpty(str) || (list10 = (List) p7.m8078().m8079(inputStreamReader2, new lf1().getType())) == null) {
                                                                            hashSet6 = m7377;
                                                                            str3 = str2;
                                                                            hashSet7 = hashSet14;
                                                                        } else {
                                                                            HashSet m7403 = mz.m7342(mainActivity.getApplicationContext()).m7403();
                                                                            Iterator it4 = list10.iterator();
                                                                            while (it4.hasNext()) {
                                                                                WebArchive webArchive = (WebArchive) it4.next();
                                                                                List list18 = list10;
                                                                                if (m7403.contains(webArchive.getUrl())) {
                                                                                    hashSet4 = m7377;
                                                                                    hashSet10 = m7403;
                                                                                    str4 = str2;
                                                                                    it2 = it4;
                                                                                    path = webArchive.getPath();
                                                                                } else {
                                                                                    StringBuilder sb = new StringBuilder();
                                                                                    sb.append(str);
                                                                                    hashSet4 = m7377;
                                                                                    str4 = str2;
                                                                                    try {
                                                                                        sb.append(str4);
                                                                                        hashSet10 = m7403;
                                                                                        if (webArchive.getPath().startsWith("page_filename_")) {
                                                                                            it2 = it4;
                                                                                            path2 = webArchive.getPath().substring(14);
                                                                                        } else {
                                                                                            it2 = it4;
                                                                                            path2 = webArchive.getPath();
                                                                                        }
                                                                                        sb.append(path2);
                                                                                        webArchive.setPath(sb.toString());
                                                                                        webArchive.setIcon_path(str + str4 + webArchive.getIcon_path());
                                                                                        if (mz.m7342(mainActivity.getApplicationContext()).m7432(webArchive)) {
                                                                                            hashSet11 = hashSet14;
                                                                                            hashSet14 = hashSet11;
                                                                                            list10 = list18;
                                                                                            m7403 = hashSet10;
                                                                                            it4 = it2;
                                                                                            str2 = str4;
                                                                                            m7377 = hashSet4;
                                                                                        } else {
                                                                                            path = webArchive.getPath();
                                                                                        }
                                                                                    } catch (Throwable th12) {
                                                                                        th = th12;
                                                                                    }
                                                                                }
                                                                                hashSet11 = hashSet14;
                                                                                hashSet11.add(path);
                                                                                hashSet11.add(webArchive.getIcon_path());
                                                                                hashSet14 = hashSet11;
                                                                                list10 = list18;
                                                                                m7403 = hashSet10;
                                                                                it4 = it2;
                                                                                str2 = str4;
                                                                                m7377 = hashSet4;
                                                                            }
                                                                            hashSet6 = m7377;
                                                                            HashSet hashSet15 = m7403;
                                                                            str3 = str2;
                                                                            hashSet7 = hashSet14;
                                                                            hashSet15.clear();
                                                                            list10.clear();
                                                                        }
                                                                        str2 = str3;
                                                                    } else {
                                                                        hashSet6 = m7377;
                                                                        hashSet7 = hashSet14;
                                                                        if (nextEntry.getName().equals("key_domain_part_limit.json")) {
                                                                            if (arrayList.contains(7)) {
                                                                                List<DomainPartLimit> list19 = (List) p7.m8078().m8079(inputStreamReader2, new mf1().getType());
                                                                                if (list19 != null) {
                                                                                    for (DomainPartLimit domainPartLimit : list19) {
                                                                                        mz.m7342(mainActivity.getApplicationContext()).m7438(0L, domainPartLimit.getDomain(), domainPartLimit.getNumberOfParts(), domainPartLimit.isUseForSubDomain(), false);
                                                                                    }
                                                                                    list19.clear();
                                                                                }
                                                                                d43.m4513(true);
                                                                            }
                                                                        } else if (nextEntry.getName().equals("key_website_limit.json")) {
                                                                            if (arrayList.contains(8)) {
                                                                                List list20 = (List) p7.m8078().m8079(inputStreamReader2, new nf1().getType());
                                                                                if (list20 != null) {
                                                                                    for (Iterator it5 = list20.iterator(); it5.hasNext(); it5 = it5) {
                                                                                        WebsiteLimit websiteLimit = (WebsiteLimit) it5.next();
                                                                                        websiteLimit.setId(0L);
                                                                                        mz.m7342(mainActivity.getApplicationContext()).m7433(websiteLimit, false);
                                                                                        list20 = list20;
                                                                                    }
                                                                                    list20.clear();
                                                                                }
                                                                                d43.m4685(true);
                                                                            }
                                                                        } else if (nextEntry.getName().equals("key_adblock_whitelist2.json")) {
                                                                            if (arrayList.contains(num5) && (list8 = (List) p7.m8078().m8079(inputStreamReader2, new ne1().getType())) != null && list8.size() > 0) {
                                                                                HashSet m7406 = mz.m7342(mainActivity.getApplicationContext()).m7406();
                                                                                for (HostSource hostSource : list8) {
                                                                                    hostSource.setId(0);
                                                                                    if (m7406.contains(hostSource.getUrl())) {
                                                                                        mz.m7342(mainActivity.getApplicationContext()).m7453(hostSource);
                                                                                        list9 = list8;
                                                                                        hashSet9 = m7406;
                                                                                    } else {
                                                                                        list9 = list8;
                                                                                        hashSet9 = m7406;
                                                                                        ((cz) ((om2) mz.m7342(mainActivity.getApplicationContext()).f9939).f10826).getWritableDatabase().execSQL("insert into host_whitelist(host, selected) values(?, ?)", new Object[]{hostSource.getUrl(), Integer.valueOf(hostSource.isSelection() ? 1 : 0)});
                                                                                    }
                                                                                    list8 = list9;
                                                                                    m7406 = hashSet9;
                                                                                }
                                                                                this.f10701 = true;
                                                                                list8.clear();
                                                                                m7406.clear();
                                                                            }
                                                                        } else if (nextEntry.getName().equals("key_adblock_filter_sources.json")) {
                                                                            if (arrayList.contains(num5) && (list7 = (List) p7.m8078().m8079(inputStreamReader2, new oe1().getType())) != null && list7.size() > 0) {
                                                                                HashMap m7366 = mz.m7342(mainActivity.getApplicationContext()).m7366();
                                                                                HashMap hashMap = new HashMap(list7.size());
                                                                                Iterator it6 = list7.iterator();
                                                                                boolean z2 = false;
                                                                                while (it6.hasNext()) {
                                                                                    List list21 = list7;
                                                                                    AdblockerListSource adblockerListSource = (AdblockerListSource) it6.next();
                                                                                    Iterator it7 = it6;
                                                                                    String str11 = (String) m7366.get(adblockerListSource.getSourceUrl());
                                                                                    if (TextUtils.isEmpty(str11)) {
                                                                                        if (TextUtils.isEmpty(adblockerListSource.getUuid())) {
                                                                                            str11 = UUID.randomUUID().toString();
                                                                                        }
                                                                                        if (hashMap.containsKey(adblockerListSource.getSourceUrl())) {
                                                                                            hashMap.put(adblockerListSource.getSourceUrl(), adblockerListSource);
                                                                                            if (adblockerListSource.isEnabled() && d43.m4423(adblockerListSource.getLocalPath(true))) {
                                                                                                z2 = true;
                                                                                            }
                                                                                        }
                                                                                        it6 = it7;
                                                                                        list7 = list21;
                                                                                    }
                                                                                    adblockerListSource.setUuidAndLocalPath(str11);
                                                                                    if (hashMap.containsKey(adblockerListSource.getSourceUrl())) {
                                                                                    }
                                                                                    it6 = it7;
                                                                                    list7 = list21;
                                                                                }
                                                                                List list22 = list7;
                                                                                if (hashMap.size() > 0) {
                                                                                    mz.m7342(mainActivity.getApplicationContext()).m7353(hashMap.values());
                                                                                    this.f10700 = z2;
                                                                                    hashMap.clear();
                                                                                }
                                                                                list22.clear();
                                                                            }
                                                                        } else if (!nextEntry.getName().equals("key_adblock_manual_filters.json")) {
                                                                            num2 = num6;
                                                                            if (nextEntry.getName().equals("key_adblock_bad_filters.json")) {
                                                                                if (arrayList.contains(num5) && (list2 = (List) p7.m8078().m8079(inputStreamReader2, new qe1().getType())) != null && list2.size() > 0) {
                                                                                    zj0 m8972 = rz0.m8972(mainActivity.getApplicationContext());
                                                                                    HashSet m10379 = m8972.m10379();
                                                                                    if (m10379.size() > 0) {
                                                                                        ArrayList arrayList2 = new ArrayList(list2.size());
                                                                                        for (BadFilterInfo badFilterInfo : list2) {
                                                                                            List list23 = list2;
                                                                                            if (!m10379.contains(Integer.valueOf(badFilterInfo.getId()))) {
                                                                                                arrayList2.add(badFilterInfo);
                                                                                            }
                                                                                            list2 = list23;
                                                                                        }
                                                                                        list3 = list2;
                                                                                        m10379.clear();
                                                                                        list4 = arrayList2;
                                                                                    } else {
                                                                                        list3 = list2;
                                                                                        list4 = list3;
                                                                                    }
                                                                                    if (list4.size() > 0) {
                                                                                        m8972.m10387(list4);
                                                                                        this.f10701 = true;
                                                                                        list4.clear();
                                                                                    }
                                                                                    list3.clear();
                                                                                }
                                                                            } else if (nextEntry.getName().equals("key_drm_video_play_response.json")) {
                                                                                if (arrayList.contains(10) && (map3 = (Map) d43.m4565().m10089(inputStreamReader2, new re1().getType())) != null && map3.size() > 0) {
                                                                                    for (Map.Entry entry2 : map3.entrySet()) {
                                                                                        if (((Integer) entry2.getValue()).intValue() == 1) {
                                                                                            mz.m7342(mainActivity.getApplicationContext()).m7349((String) entry2.getKey());
                                                                                        } else {
                                                                                            mz.m7342(mainActivity.getApplicationContext()).m7374((String) entry2.getKey());
                                                                                        }
                                                                                    }
                                                                                    this.f10701 = true;
                                                                                    map3.clear();
                                                                                }
                                                                            } else if (nextEntry.getName().equals("key_disable_context_menu_response.json")) {
                                                                                if (arrayList.contains(11) && (set = (Set) d43.m4565().m10089(inputStreamReader2, new se1().getType())) != null && set.size() > 0) {
                                                                                    Iterator it8 = set.iterator();
                                                                                    while (it8.hasNext()) {
                                                                                        mz.m7342(mainActivity.getApplicationContext()).m7356((String) it8.next());
                                                                                    }
                                                                                    this.f10701 = true;
                                                                                    set.clear();
                                                                                }
                                                                            } else if (nextEntry.getName().equals("key_site_settings.json")) {
                                                                                if (arrayList.contains(12) && (list = (List) p7.m8078().m8079(inputStreamReader2, new te1().getType())) != null && list.size() > 0) {
                                                                                    for (Iterator it9 = list.iterator(); it9.hasNext(); it9 = it9) {
                                                                                        WebsiteSettingsInfo websiteSettingsInfo = (WebsiteSettingsInfo) it9.next();
                                                                                        websiteSettingsInfo.setId(0L);
                                                                                        mz.m7342(mainActivity.getApplicationContext()).m7436(websiteSettingsInfo);
                                                                                        list = list;
                                                                                    }
                                                                                    this.f10701 = true;
                                                                                    list.clear();
                                                                                }
                                                                            } else if (!nextEntry.getName().equals("key_domain_to_app_mapping.json")) {
                                                                                num = num5;
                                                                                if (!nextEntry.getName().startsWith("icon_")) {
                                                                                    sQLiteDatabase5 = sQLiteDatabase4;
                                                                                }
                                                                                sQLiteDatabase5 = sQLiteDatabase4;
                                                                                if (!hashSet7.contains(nextEntry.getName())) {
                                                                                    try {
                                                                                        if (nextEntry.getName().startsWith("page_filename_")) {
                                                                                            try {
                                                                                                lx0Var = new lx0(str, nextEntry.getName().substring(14));
                                                                                            } catch (Throwable unused2) {
                                                                                                fileOutputStream2 = null;
                                                                                                d43.m4387(fileOutputStream2);
                                                                                                sQLiteDatabase5 = sQLiteDatabase4;
                                                                                                zipInputStream2.closeEntry();
                                                                                                inputStreamReader = inputStreamReader2;
                                                                                                m7396 = sQLiteDatabase5;
                                                                                                num5 = num;
                                                                                                str5 = str2;
                                                                                                documentBuilder = documentBuilder2;
                                                                                                m7377 = hashSet6;
                                                                                                num6 = num2;
                                                                                                hashSet5 = hashSet7;
                                                                                                bArr = bArr2;
                                                                                            }
                                                                                        } else {
                                                                                            lx0Var = new lx0(str, nextEntry.getName());
                                                                                        }
                                                                                        fileOutputStream = null;
                                                                                    } catch (Throwable unused3) {
                                                                                        fileOutputStream = null;
                                                                                    }
                                                                                    try {
                                                                                        FileOutputStream m7025 = lx0Var.m7025(null);
                                                                                        while (true) {
                                                                                            try {
                                                                                                int read2 = zipInputStream2.read(bArr2);
                                                                                                if (read2 < 0) {
                                                                                                    break;
                                                                                                } else {
                                                                                                    m7025.write(bArr2, 0, read2);
                                                                                                }
                                                                                            } catch (Throwable unused4) {
                                                                                                fileOutputStream2 = m7025;
                                                                                                d43.m4387(fileOutputStream2);
                                                                                                sQLiteDatabase5 = sQLiteDatabase4;
                                                                                                zipInputStream2.closeEntry();
                                                                                                inputStreamReader = inputStreamReader2;
                                                                                                m7396 = sQLiteDatabase5;
                                                                                                num5 = num;
                                                                                                str5 = str2;
                                                                                                documentBuilder = documentBuilder2;
                                                                                                m7377 = hashSet6;
                                                                                                num6 = num2;
                                                                                                hashSet5 = hashSet7;
                                                                                                bArr = bArr2;
                                                                                            }
                                                                                        }
                                                                                        m7025.flush();
                                                                                        d43.m4387(m7025);
                                                                                        if (!lx0Var.m7014()) {
                                                                                            File file2 = new File(lx0Var.m7016() + ".bin");
                                                                                            if (file2.exists()) {
                                                                                                d43.m4375(file2, lx0Var.m7011());
                                                                                                d43.m4409(file2);
                                                                                            }
                                                                                        }
                                                                                        d43.m4387(m7025);
                                                                                        sQLiteDatabase5 = sQLiteDatabase4;
                                                                                    } catch (Throwable unused5) {
                                                                                        fileOutputStream2 = fileOutputStream;
                                                                                        d43.m4387(fileOutputStream2);
                                                                                        sQLiteDatabase5 = sQLiteDatabase4;
                                                                                        zipInputStream2.closeEntry();
                                                                                        inputStreamReader = inputStreamReader2;
                                                                                        m7396 = sQLiteDatabase5;
                                                                                        num5 = num;
                                                                                        str5 = str2;
                                                                                        documentBuilder = documentBuilder2;
                                                                                        m7377 = hashSet6;
                                                                                        num6 = num2;
                                                                                        hashSet5 = hashSet7;
                                                                                        bArr = bArr2;
                                                                                    }
                                                                                }
                                                                            } else if (arrayList.contains(13) && (map = (Map) d43.m4565().m10089(inputStreamReader2, new ue1().getType())) != null && map.size() > 0) {
                                                                                String string = mainActivity.getString(R.string.record_already_exists);
                                                                                HashSet m7360 = mz.m7342(mainActivity.getApplicationContext()).m7360();
                                                                                Iterator it10 = map.entrySet().iterator();
                                                                                while (it10.hasNext()) {
                                                                                    Map.Entry entry3 = (Map.Entry) it10.next();
                                                                                    if (!m7360.contains(entry3.getKey())) {
                                                                                        map2 = map;
                                                                                        try {
                                                                                            hashSet8 = m7360;
                                                                                            try {
                                                                                                it = it10;
                                                                                                num3 = num5;
                                                                                                try {
                                                                                                    mz.m7342(mainActivity.getApplicationContext()).m7442(new zx2(0L, (String) entry3.getKey(), (String) entry3.getValue()), string);
                                                                                                } catch (Throwable unused6) {
                                                                                                }
                                                                                            } catch (Throwable unused7) {
                                                                                            }
                                                                                        } catch (Throwable unused8) {
                                                                                        }
                                                                                        map = map2;
                                                                                        num5 = num3;
                                                                                        m7360 = hashSet8;
                                                                                        it10 = it;
                                                                                    }
                                                                                    map2 = map;
                                                                                    hashSet8 = m7360;
                                                                                    it = it10;
                                                                                    num3 = num5;
                                                                                    map = map2;
                                                                                    num5 = num3;
                                                                                    m7360 = hashSet8;
                                                                                    it10 = it;
                                                                                }
                                                                                Map map5 = map;
                                                                                num = num5;
                                                                                m7360.clear();
                                                                                map5.clear();
                                                                                sQLiteDatabase5 = sQLiteDatabase4;
                                                                            }
                                                                            num = num5;
                                                                            sQLiteDatabase5 = sQLiteDatabase4;
                                                                        } else if (!arrayList.contains(num5) || (list5 = (List) p7.m8078().m8079(inputStreamReader2, new pe1().getType())) == null || list5.size() <= 0) {
                                                                            num2 = num6;
                                                                            num = num5;
                                                                            sQLiteDatabase5 = sQLiteDatabase4;
                                                                        } else {
                                                                            HashSet hashSet16 = new HashSet(list5.size());
                                                                            zj0 m89722 = rz0.m8972(mainActivity.getApplicationContext());
                                                                            HashSet m10390 = m89722.m10390();
                                                                            if (m10390.size() > 0) {
                                                                                for (ManualFilterInfo manualFilterInfo : list5) {
                                                                                    if (TextUtils.isEmpty(manualFilterInfo.getFilter())) {
                                                                                        list6 = list5;
                                                                                        num4 = num6;
                                                                                    } else {
                                                                                        list6 = list5;
                                                                                        num4 = num6;
                                                                                        if (!m10390.contains(Integer.valueOf(manualFilterInfo.getFilter().toUpperCase(Locale.ROOT).hashCode()))) {
                                                                                            hashSet16.add(manualFilterInfo.getFilter());
                                                                                        }
                                                                                    }
                                                                                    list5 = list6;
                                                                                    num6 = num4;
                                                                                }
                                                                                list3 = list5;
                                                                                num2 = num6;
                                                                                m10390.clear();
                                                                            } else {
                                                                                list3 = list5;
                                                                                num2 = num6;
                                                                                Iterator it11 = list3.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    hashSet16.add(((ManualFilterInfo) it11.next()).getFilter());
                                                                                }
                                                                            }
                                                                            if (hashSet16.size() > 0) {
                                                                                m89722.m10386(hashSet16, false);
                                                                                this.f10701 = true;
                                                                                hashSet16.clear();
                                                                            }
                                                                            list3.clear();
                                                                            num = num5;
                                                                            sQLiteDatabase5 = sQLiteDatabase4;
                                                                        }
                                                                    }
                                                                    num = num5;
                                                                    num2 = num6;
                                                                    sQLiteDatabase5 = sQLiteDatabase4;
                                                                } else if (arrayList.contains(5)) {
                                                                    List<Credential> list24 = (List) p7.m8078().m8079(inputStreamReader2, new kf1().getType());
                                                                    if (list24 != null) {
                                                                        for (Credential credential : list24) {
                                                                            ((om2) mz.m7342(mainActivity.getApplicationContext()).f9939).m7715(0L, credential.getDomain(), credential.getUsername(), credential.getPassword(), credential.isUse4SubDomain(), false, false);
                                                                        }
                                                                        list24.clear();
                                                                    }
                                                                    d43.m4479(true);
                                                                }
                                                            } else if (arrayList.contains(2) && (list13 = (List) p7.m8078().m8079(inputStreamReader2, new hf1().getType())) != null) {
                                                                BookmarksMap m8979 = rz0.m8979(mainActivity.getApplicationContext());
                                                                for (BookMarkItem bookMarkItem : list13) {
                                                                    documentBuilder2 = documentBuilder;
                                                                    try {
                                                                        if (!m8979.containsKey(bookMarkItem.getUrl())) {
                                                                            bookMarkItem.setImageId(0);
                                                                            m8979.put(bookMarkItem.getUrl(), bookMarkItem);
                                                                        }
                                                                        documentBuilder = documentBuilder2;
                                                                    } catch (Throwable th13) {
                                                                        th = th13;
                                                                        hashSet4 = m7377;
                                                                        zipInputStream = zipInputStream2;
                                                                        sQLiteDatabase3 = sQLiteDatabase4;
                                                                        th.printStackTrace();
                                                                        qmVar2.m8650();
                                                                        throw th;
                                                                    }
                                                                }
                                                                documentBuilder2 = documentBuilder;
                                                                list13.clear();
                                                                ArrayList arrayList3 = new ArrayList(m8979.values());
                                                                m8979.clear();
                                                                BookmarkSort.sort(mainActivity, arrayList3);
                                                                new BookmarksWriter(arrayList3, mainActivity.getFilesDir()).run();
                                                            }
                                                        }
                                                        documentBuilder2 = documentBuilder;
                                                    } else if (arrayList.contains(num6)) {
                                                        try {
                                                            lx0 lx0Var3 = new lx0(file, nextEntry.getName().substring(14));
                                                            FileOutputStream m70252 = lx0Var3.m7025(null);
                                                            while (true) {
                                                                try {
                                                                    int read3 = zipInputStream2.read(bArr2);
                                                                    if (read3 < 0) {
                                                                        break;
                                                                    } else {
                                                                        m70252.write(bArr2, 0, read3);
                                                                    }
                                                                } catch (Throwable unused9) {
                                                                    fileOutputStream3 = m70252;
                                                                    d43.m4387(fileOutputStream3);
                                                                    qmVar2 = qmVar;
                                                                    documentBuilder2 = documentBuilder;
                                                                    hashSet6 = m7377;
                                                                    num = num5;
                                                                    num2 = num6;
                                                                    hashSet7 = hashSet14;
                                                                    sQLiteDatabase5 = sQLiteDatabase4;
                                                                    zipInputStream2.closeEntry();
                                                                    inputStreamReader = inputStreamReader2;
                                                                    m7396 = sQLiteDatabase5;
                                                                    num5 = num;
                                                                    str5 = str2;
                                                                    documentBuilder = documentBuilder2;
                                                                    m7377 = hashSet6;
                                                                    num6 = num2;
                                                                    hashSet5 = hashSet7;
                                                                    bArr = bArr2;
                                                                }
                                                            }
                                                            m70252.flush();
                                                            d43.m4387(m70252);
                                                            if (!lx0Var3.m7014()) {
                                                                File file3 = new File(lx0Var3.m7016() + ".bin");
                                                                if (file3.exists()) {
                                                                    d43.m4375(file3, lx0Var3.m7011());
                                                                    d43.m4409(file3);
                                                                }
                                                            }
                                                            d43.m4387(m70252);
                                                        } catch (Throwable unused10) {
                                                            fileOutputStream3 = null;
                                                        }
                                                    }
                                                    qmVar2 = qmVar;
                                                    documentBuilder2 = documentBuilder;
                                                }
                                                hashSet6 = m7377;
                                                num = num5;
                                                num2 = num6;
                                                hashSet7 = hashSet14;
                                                sQLiteDatabase5 = sQLiteDatabase4;
                                            } catch (Throwable th14) {
                                                th = th14;
                                            }
                                        }
                                        zipInputStream2.closeEntry();
                                        inputStreamReader = inputStreamReader2;
                                        m7396 = sQLiteDatabase5;
                                        num5 = num;
                                        str5 = str2;
                                        documentBuilder = documentBuilder2;
                                        m7377 = hashSet6;
                                        num6 = num2;
                                        hashSet5 = hashSet7;
                                        bArr = bArr2;
                                        th = th12;
                                        zipInputStream = zipInputStream2;
                                        sQLiteDatabase3 = sQLiteDatabase4;
                                        try {
                                            th.printStackTrace();
                                            qmVar2.m8650();
                                            throw th;
                                        } catch (Throwable th15) {
                                            d43.m4387(zipInputStream);
                                            throw th15;
                                        }
                                    }
                                    documentBuilder2 = documentBuilder;
                                    hashSet4 = m7377;
                                    sQLiteDatabase4 = m7396;
                                    try {
                                        zipInputStream2.closeEntry();
                                    } catch (Throwable unused11) {
                                    }
                                    qmVar2.m8645(true);
                                    d43.m4387(zipInputStream2);
                                    documentBuilder = documentBuilder2;
                                    hashSet3 = hashSet4;
                                    sQLiteDatabase2 = sQLiteDatabase4;
                                } catch (Throwable th16) {
                                    th = th16;
                                    documentBuilder = documentBuilder2;
                                    hashSet2 = hashSet4;
                                    sQLiteDatabase = sQLiteDatabase3;
                                    if (hashSet2 != null) {
                                    }
                                    if (documentBuilder != null) {
                                    }
                                    if (sQLiteDatabase != 0) {
                                    }
                                    try {
                                        m7897 = d43.m4567(mainActivity.getApplicationContext()).m7897();
                                        if (!d43.m4749(m7897)) {
                                        }
                                    } catch (Throwable unused12) {
                                    }
                                    rz0.m9049();
                                    throw th;
                                }
                            } catch (Throwable th17) {
                                th = th17;
                                documentBuilder2 = documentBuilder;
                                hashSet4 = m7377;
                                sQLiteDatabase3 = m7396;
                                documentBuilder = documentBuilder2;
                                hashSet2 = hashSet4;
                                sQLiteDatabase = sQLiteDatabase3;
                                if (hashSet2 != null) {
                                }
                                if (documentBuilder != null) {
                                }
                                if (sQLiteDatabase != 0) {
                                }
                                m7897 = d43.m4567(mainActivity.getApplicationContext()).m7897();
                                if (!d43.m4749(m7897)) {
                                }
                                rz0.m9049();
                                throw th;
                            }
                        } else {
                            sQLiteDatabase2 = m7396;
                            try {
                                byte[] m4606 = d43.m4606(lx0Var2);
                                documentBuilder = documentBuilder;
                                hashSet3 = m7377;
                                try {
                                    m7655(documentBuilder, hashSet3, m4606, null, new HashSet(0));
                                    sQLiteDatabase2 = sQLiteDatabase2;
                                } catch (Throwable th18) {
                                    th = th18;
                                    hashSet2 = hashSet3;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    if (hashSet2 != null) {
                                    }
                                    if (documentBuilder != null) {
                                    }
                                    if (sQLiteDatabase != 0) {
                                    }
                                    m7897 = d43.m4567(mainActivity.getApplicationContext()).m7897();
                                    if (!d43.m4749(m7897)) {
                                    }
                                    rz0.m9049();
                                    throw th;
                                }
                            } catch (Throwable th19) {
                                th = th19;
                                documentBuilder = documentBuilder;
                                hashSet3 = m7377;
                                hashSet2 = hashSet3;
                                sQLiteDatabase = sQLiteDatabase2;
                                if (hashSet2 != null) {
                                }
                                if (documentBuilder != null) {
                                }
                                if (sQLiteDatabase != 0) {
                                }
                                m7897 = d43.m4567(mainActivity.getApplicationContext()).m7897();
                                if (!d43.m4749(m7897)) {
                                }
                                rz0.m9049();
                                throw th;
                            }
                        }
                        sQLiteDatabase2.setTransactionSuccessful();
                        try {
                            hashSet3.clear();
                            if (documentBuilder != null) {
                                documentBuilder.reset();
                            }
                        } catch (Throwable unused13) {
                        }
                        sQLiteDatabase2.endTransaction();
                        try {
                            String m78972 = d43.m4567(mainActivity.getApplicationContext()).m7897();
                            if (!d43.m4749(m78972)) {
                                new lx0(m78972).m7027();
                            }
                        } catch (Throwable unused14) {
                        }
                        rz0.m9049();
                    } catch (Throwable th20) {
                        th = th20;
                        hashSet3 = m7377;
                        sQLiteDatabase2 = m7396;
                    }
                } catch (Throwable th21) {
                    th = th21;
                    sQLiteDatabase2 = m7396;
                    hashSet3 = null;
                }
            } catch (Throwable th22) {
                th = th22;
                hashSet = null;
                hashSet2 = hashSet;
                sQLiteDatabase = hashSet2;
                if (hashSet2 != null) {
                    try {
                        hashSet2.clear();
                    } catch (Throwable unused15) {
                        if (sQLiteDatabase != 0) {
                        }
                        m7897 = d43.m4567(mainActivity.getApplicationContext()).m7897();
                        if (!d43.m4749(m7897)) {
                        }
                        rz0.m9049();
                        throw th;
                    }
                }
                if (documentBuilder != null) {
                    documentBuilder.reset();
                }
                if (sQLiteDatabase != 0) {
                    sQLiteDatabase.endTransaction();
                }
                m7897 = d43.m4567(mainActivity.getApplicationContext()).m7897();
                if (!d43.m4749(m7897)) {
                    new lx0(m7897).m7027();
                }
                rz0.m9049();
                throw th;
            }
        } catch (Throwable th23) {
            th = th23;
            hashSet = null;
            documentBuilder = null;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7655(DocumentBuilder documentBuilder, HashSet hashSet, byte[] bArr, String str, HashSet hashSet2) {
        c62 c62Var;
        Object obj;
        Object obj2;
        Set set;
        Map map;
        List<WebArchive> list;
        List<StringPair> list2;
        boolean z;
        List<BookMarkItem> list3;
        List list4;
        s80 s80Var;
        Iterator it;
        Object obj3;
        ArrayList arrayList = this.f10697;
        MainActivity mainActivity = (MainActivity) this.f10702.f13864;
        try {
            this.f10698 = false;
            if (bArr == null || bArr.length == 0) {
                c62Var = new c62(true, mainActivity.getString(R.string.invalid_file));
            } else {
                Map map2 = (Map) d43.f4186.O(new String(Base64.decode(bArr, 2)), new yv2().getType());
                if (map2 != null) {
                    Object remove = map2.remove("key_downloads");
                    Object remove2 = map2.remove("key_bookmarks");
                    Object remove3 = map2.remove("key_history");
                    map2.remove("key_last_saved_tabs");
                    Object remove4 = map2.remove("key_last_saved_tabs_2");
                    Object remove5 = map2.remove("key_passwords");
                    Object remove6 = map2.remove("key_saved_pages");
                    if (TextUtils.isEmpty(str)) {
                        remove6 = null;
                    }
                    int i2 = 0;
                    Object remove7 = map2.remove("key_domain_part_limit");
                    Object remove8 = map2.remove("key_website_limit");
                    Object remove9 = map2.remove("key_drm_video_play_response");
                    Object remove10 = map2.remove("key_disable_context_menu_response");
                    if (arrayList.contains(0)) {
                        nx0 m4566 = d43.m4566(mainActivity.getApplicationContext());
                        obj = remove10;
                        ((p7) m4566.f10423).getClass();
                        Iterator it2 = map2.entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) it2.next();
                            if (entry.getValue() != null) {
                                it = it2;
                                obj3 = remove7;
                                m4566.m7590((String) entry.getKey(), entry.getValue().toString());
                            } else {
                                it = it2;
                                obj3 = remove7;
                            }
                            remove7 = obj3;
                            it2 = it;
                        }
                        obj2 = remove7;
                        m4566.m7609("server_check_day");
                        ((p7) m4566.f10423).getClass();
                        d43.m4561(mainActivity.getApplicationContext(), true);
                        this.f10698 = true;
                        rz0.m9059(mainActivity.getApplicationContext(), null);
                    } else {
                        obj = remove10;
                        obj2 = remove7;
                    }
                    if (arrayList.contains(1) && (remove instanceof List)) {
                        List list5 = (List) remove;
                        while (list5.size() > 0) {
                            s80 m10770 = MainActivity.m10770(mainActivity, documentBuilder, (String) list5.remove(i2), true);
                            if (m10770 != null) {
                                if (hashSet.contains(m10770.f13383.getUUID().toUpperCase(Locale.ROOT))) {
                                    s80Var = m10770;
                                    list4 = list5;
                                } else {
                                    list4 = list5;
                                    s80Var = m10770;
                                    t80.m9252().m9257().m7415(m10770.f13383, m10770.f13385, false);
                                }
                                s80Var.m9109();
                            } else {
                                list4 = list5;
                            }
                            list5 = list4;
                            i2 = 0;
                        }
                        this.f10699 = true;
                    }
                    if (arrayList.contains(2) && !d43.m4747(remove2) && (list3 = (List) d43.f4186.O(remove2.toString(), new yv2().getType())) != null) {
                        BookmarksMap m8979 = rz0.m8979(mainActivity.getApplicationContext());
                        for (BookMarkItem bookMarkItem : list3) {
                            if (!m8979.containsKey(bookMarkItem.getUrl())) {
                                bookMarkItem.setImageId(0);
                                m8979.put(bookMarkItem.getUrl(), bookMarkItem);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(m8979.values());
                        BookmarkSort.sort(mainActivity, arrayList2);
                        new BookmarksWriter(arrayList2, mainActivity.getFilesDir()).run();
                    }
                    if (arrayList.contains(3) && !d43.m4747(remove3)) {
                        List<HistoryRecord> list6 = (List) ((y92) p7.m8078().f11545).O(remove3.toString(), new yv2().getType());
                        if (list6 != null) {
                            boolean beginTransaction = mainActivity.f17918.beginTransaction();
                            try {
                                for (HistoryRecord historyRecord : list6) {
                                    z = beginTransaction;
                                    try {
                                        mainActivity.f17918.visitHistoryItem(historyRecord.getUrl(), historyRecord.getTitle(), historyRecord.getModifiedDate());
                                        beginTransaction = z;
                                    } catch (Throwable th) {
                                        th = th;
                                        if (z) {
                                            mainActivity.f17918.endTransaction();
                                        }
                                        throw th;
                                    }
                                }
                                z = beginTransaction;
                                if (z) {
                                    mainActivity.f17918.setTransactionSuccessful();
                                    mainActivity.f17918.endTransaction();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z = beginTransaction;
                            }
                        }
                    }
                    if (arrayList.contains(4) && !d43.m4747(remove4) && (list2 = (List) d43.f4186.O(remove4.toString(), new yv2().getType())) != null) {
                        mz.m7342(mainActivity.getApplicationContext()).m7368();
                        int i3 = 0;
                        for (StringPair stringPair : list2) {
                            if (!d43.m4238("data:", stringPair.getKey())) {
                                int i4 = i3 + 1;
                                mz.m7342(mainActivity.getApplicationContext()).m7347(i4, stringPair.getKey(), stringPair.getVal(), stringPair.isBol(), 0);
                                i3 = i4;
                            }
                        }
                    }
                    if (arrayList.contains(5) && !d43.m4747(remove5)) {
                        List<Credential> list7 = (List) d43.f4186.O(remove5.toString(), new yv2().getType());
                        if (list7 != null) {
                            for (Credential credential : list7) {
                                ((om2) mz.m7342(mainActivity.getApplicationContext()).f9939).m7715(0L, credential.getDomain(), credential.getUsername(), credential.getPassword(), credential.isUse4SubDomain(), false, false);
                            }
                        }
                        d43.m4479(true);
                    }
                    if (arrayList.contains(6) && !d43.m4747(remove6) && (list = (List) d43.f4186.O(remove6.toString(), new yv2().getType())) != null) {
                        HashSet m7403 = mz.m7342(mainActivity.getApplicationContext()).m7403();
                        for (WebArchive webArchive : list) {
                            if (!m7403.contains(webArchive.getUrl())) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(str);
                                sb.append("/");
                                sb.append(webArchive.getPath().startsWith("page_filename_") ? webArchive.getPath().substring(14) : webArchive.getPath());
                                webArchive.setPath(sb.toString());
                                webArchive.setIcon_path(str + "/" + webArchive.getIcon_path());
                                if (mz.m7342(mainActivity.getApplicationContext()).m7432(webArchive)) {
                                }
                            }
                            hashSet2.add(webArchive.getPath());
                            hashSet2.add(webArchive.getIcon_path());
                        }
                    }
                    if (arrayList.contains(7) && !d43.m4747(obj2)) {
                        List<DomainPartLimit> list8 = (List) d43.f4186.O(obj2.toString(), new yv2().getType());
                        if (list8 != null) {
                            for (DomainPartLimit domainPartLimit : list8) {
                                mz.m7342(mainActivity.getApplicationContext()).m7438(0L, domainPartLimit.getDomain(), domainPartLimit.getNumberOfParts(), domainPartLimit.isUseForSubDomain(), false);
                            }
                        }
                        d43.m4513(true);
                    }
                    if (arrayList.contains(8) && !d43.m4747(remove8)) {
                        List list9 = (List) d43.f4186.O(remove8.toString(), new yv2().getType());
                        if (list9 != null) {
                            Iterator it3 = list9.iterator();
                            while (it3.hasNext()) {
                                mz.m7342(mainActivity.getApplicationContext()).m7433((WebsiteLimit) it3.next(), false);
                            }
                        }
                        d43.m4685(true);
                    }
                    if (arrayList.contains(10) && !d43.m4747(remove9) && (map = (Map) d43.f4186.O(remove9.toString(), new yv2().getType())) != null && map.size() > 0) {
                        for (Map.Entry entry2 : map.entrySet()) {
                            if (((Integer) entry2.getValue()).intValue() == 1) {
                                mz.m7342(mainActivity.getApplicationContext()).m7349((String) entry2.getKey());
                            } else {
                                mz.m7342(mainActivity.getApplicationContext()).m7374((String) entry2.getKey());
                            }
                        }
                        this.f10701 = true;
                    }
                    if (arrayList.contains(11) && !d43.m4747(obj) && (set = (Set) d43.f4186.O(obj.toString(), new yv2().getType())) != null && set.size() > 0) {
                        Iterator it4 = set.iterator();
                        while (it4.hasNext()) {
                            mz.m7342(mainActivity.getApplicationContext()).m7356((String) it4.next());
                        }
                        this.f10701 = true;
                    }
                    this.f10696 = new c62(false, mainActivity.getString(R.string.import_settings_success));
                    map2.clear();
                    return;
                }
                c62Var = new c62(true, mainActivity.getString(R.string.invalid_file));
            }
            this.f10696 = c62Var;
        } catch (Throwable th3) {
            this.f10696 = new c62(true, th3.getMessage());
        }
    }
}
