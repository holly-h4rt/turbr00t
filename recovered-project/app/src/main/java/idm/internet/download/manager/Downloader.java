package idm.internet.download.manager;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.app.IDMContextWrapper;
import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import acr.browser.lightning.view.BookmarksWriter;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.Resume;
import com.rengwuxian.materialedittext.MaterialEditText;
import i.c01;
import i.ck1;
import i.d43;
import i.ec0;
import i.fc0;
import i.ib;
import i.j8;
import i.lx0;
import i.nk1;
import i.o01;
import i.o7;
import i.r11;
import i.rz0;
import i.s80;
import i.t80;
import i.v7;
import i.va3;
import i.vb1;
import i.vw0;
import i.w52;
import i.x30;
import i.xa0;
import i.y2;
import i.ya0;
import i.z80;
import i.za0;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Downloader extends v7 implements c01, nk1, vw0, o01 {

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static final /* synthetic */ int f17708 = 0;
    public String O;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Intent f17710;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public MaterialEditText f17712;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public Uri f17716;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public Uri f17717;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public ExecutorService f17719;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public String f17720;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public Boolean f17723;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public String f17725;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public String f17726;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public y2 f17729;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final AtomicBoolean f17713 = new AtomicBoolean(false);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final IntentFilter f17715 = new IntentFilter("com.turbr00t.idm:action_check_app_running_state");

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public volatile boolean f17714 = false;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public volatile boolean f17709 = true;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f17711 = false;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f17730 = false;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f17724 = false;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public String f17722 = null;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final AtomicBoolean f17727 = new AtomicBoolean(false);

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public boolean f17728 = false;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final AtomicBoolean f17718 = new AtomicBoolean(false);

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final j8 f17721 = new j8(this, 3);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static boolean m10698(Intent intent) {
        return intent.getBooleanExtra("extra_download_and_merge", false) && !TextUtils.isEmpty(intent.getStringExtra("extra_audio_url"));
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static ArrayList m10699(Object obj) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        if (obj.getClass().isArray()) {
            Object[] objArr = (Object[]) obj;
            while (i2 < objArr.length) {
                Object obj2 = objArr[i2];
                if (obj2 != null) {
                    arrayList.add(obj2.toString());
                }
                i2++;
            }
        } else if (List.class.isAssignableFrom(obj.getClass())) {
            List list = (List) obj;
            while (i2 < list.size()) {
                Object obj3 = list.get(i2);
                if (obj3 != null) {
                    arrayList.add(obj3.toString());
                }
                i2++;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static String m10700(Map map, List list, String... strArr) {
        Object obj;
        Object obj2;
        int length = strArr.length;
        int i2 = 0;
        Map map2 = map;
        while (i2 < length) {
            try {
                Object obj3 = map2.get(strArr[i2]);
                if (obj3 != null && CharSequence.class.isAssignableFrom(obj3.getClass())) {
                    return obj3.toString();
                }
            } catch (Throwable unused) {
            }
            i2++;
            map2 = map2;
        }
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            ?? r7 = map2;
            while (it.hasNext()) {
                try {
                    Object obj4 = r7.get((String) it.next());
                    if (obj4 != null) {
                        Class<?> cls = obj4.getClass();
                        if (List.class.isAssignableFrom(cls)) {
                            List list2 = (List) obj4;
                            int i3 = 0;
                            r7 = r7;
                            while (i3 < list2.size() - 1) {
                                if (i3 % 2 == 0) {
                                    try {
                                        if (d43.m4339(list2.get(i3).toString(), strArr) && (obj2 = list2.get(i3 + 1)) != null && CharSequence.class.isAssignableFrom(obj2.getClass())) {
                                            return obj2.toString();
                                        }
                                    } catch (Throwable unused2) {
                                        continue;
                                    }
                                }
                                i3++;
                                r7 = r7;
                            }
                        } else {
                            if (Map.class.isAssignableFrom(cls)) {
                                r7 = m10700((Map) obj4, null, strArr);
                                return r7;
                            }
                            if (cls.isArray()) {
                                Object[] objArr = (Object[]) obj4;
                                int i4 = 0;
                                r7 = r7;
                                while (i4 < objArr.length - 1) {
                                    if (i4 % 2 == 0) {
                                        try {
                                            if (d43.m4339(objArr[i4].toString(), strArr) && (obj = objArr[i4 + 1]) != null && CharSequence.class.isAssignableFrom(obj.getClass())) {
                                                return obj.toString();
                                            }
                                        } catch (Throwable unused3) {
                                            continue;
                                        }
                                    }
                                    i4++;
                                    r7 = r7;
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        continue;
                    }
                } catch (Throwable unused4) {
                }
                r7 = r7;
            }
        }
        return null;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static void m10701(ArrayList arrayList, ArrayList arrayList2, String str, String str2, String str3) {
        if (arrayList.isEmpty()) {
            arrayList.add(str);
            arrayList2.add(str2);
        }
        if (arrayList.contains(str3)) {
            return;
        }
        arrayList.add(str3);
        arrayList2.add(null);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static String m10702(TreeMap treeMap, String str, String... strArr) {
        try {
            String m10700 = m10700(treeMap, null, strArr);
            if (TextUtils.isEmpty(m10700) || d43.m4339(str, m10700) || d43.m4402(m10700)) {
                return null;
            }
            return d43.m4354(d43.m4345(m10700));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0398 A[Catch: all -> 0x03a4, TRY_LEAVE, TryCatch #2 {all -> 0x03a4, blocks: (B:109:0x033f, B:110:0x0343, B:112:0x0349, B:102:0x0377, B:104:0x0398), top: B:108:0x033f }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x035d A[Catch: all -> 0x03a9, TryCatch #4 {all -> 0x03a9, blocks: (B:44:0x0135, B:46:0x0150, B:53:0x0166, B:56:0x0172, B:60:0x017f, B:63:0x018c, B:70:0x0207, B:90:0x0268, B:92:0x02b8, B:94:0x02be, B:96:0x02f5, B:97:0x02f9, B:99:0x030c, B:100:0x0336, B:115:0x0312, B:117:0x0318, B:118:0x0357, B:120:0x035d, B:121:0x0360, B:123:0x0366, B:124:0x0373, B:126:0x0369, B:128:0x0371), top: B:43:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0366 A[Catch: all -> 0x03a9, TryCatch #4 {all -> 0x03a9, blocks: (B:44:0x0135, B:46:0x0150, B:53:0x0166, B:56:0x0172, B:60:0x017f, B:63:0x018c, B:70:0x0207, B:90:0x0268, B:92:0x02b8, B:94:0x02be, B:96:0x02f5, B:97:0x02f9, B:99:0x030c, B:100:0x0336, B:115:0x0312, B:117:0x0318, B:118:0x0357, B:120:0x035d, B:121:0x0360, B:123:0x0366, B:124:0x0373, B:126:0x0369, B:128:0x0371), top: B:43:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0369 A[Catch: all -> 0x03a9, TryCatch #4 {all -> 0x03a9, blocks: (B:44:0x0135, B:46:0x0150, B:53:0x0166, B:56:0x0172, B:60:0x017f, B:63:0x018c, B:70:0x0207, B:90:0x0268, B:92:0x02b8, B:94:0x02be, B:96:0x02f5, B:97:0x02f9, B:99:0x030c, B:100:0x0336, B:115:0x0312, B:117:0x0318, B:118:0x0357, B:120:0x035d, B:121:0x0360, B:123:0x0366, B:124:0x0373, B:126:0x0369, B:128:0x0371), top: B:43:0x0135 }] */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static s80 m10703(Downloader downloader, DownloadInfo downloadInfo, String str, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, AtomicReference atomicReference) {
        w52 w52Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        va3 m4574;
        String mo8308;
        boolean m4290;
        String m4471;
        String m4536;
        ArrayList m4554;
        Resume resume;
        ck1 m4579;
        w52 w52Var2 = null;
        try {
            m4574 = d43.m4574(downloadInfo.getUri());
            try {
            } catch (Throwable unused) {
                arrayList = null;
            }
        } catch (Throwable unused2) {
            w52Var = null;
        }
        if (m4574 != va3.NONE) {
            if (m4574 == va3.MEGA_FILE && (m4579 = d43.m4579(downloader, downloadInfo.getUri(), downloadInfo.isProxy(), atomicReference)) != null) {
                downloadInfo.setUri(m4579.f3768);
                downloadInfo.setReferer(m4579.f3767);
                String m4354 = d43.m4354(m4579.f3762);
                String m4459 = d43.m4459(d43.m4576("key", "iv", m4579.f3761, m4579.f3765));
                if (!TextUtils.isEmpty(downloadInfo.getName())) {
                    if (!downloadInfo.getName().contains(".")) {
                        String m4542 = d43.m4542(m4354, false);
                        if (!TextUtils.isEmpty(m4542)) {
                            m4354 = downloadInfo.getName() + m4542;
                        }
                    }
                    downloadInfo.setAdditionalFields(m4459);
                }
                downloadInfo.setName(m4354);
                downloader.getApplicationContext();
                downloadInfo.setName(d43.m4506(downloadInfo, false));
                downloadInfo.setAdditionalFields(m4459);
            }
            return new s80(downloadInfo, null);
        }
        String cookies = downloadInfo.getCookies();
        try {
            if (TextUtils.isEmpty(cookies)) {
                cookies = d43.m4480(downloadInfo.getUri());
            }
        } catch (Throwable unused3) {
        }
        String str2 = cookies;
        String basicAuthorization = downloadInfo.getBasicAuthorization();
        downloadInfo.setCookies(str2);
        String userAgent = downloadInfo.getUserAgent();
        if (d43.m4749(userAgent) && !d43.m4270(downloadInfo.getUri())) {
            userAgent = d43.m4525(downloader.getApplicationContext());
        }
        String str3 = userAgent;
        int m7904 = d43.m4567(downloader.getApplicationContext()).m7904();
        String refererAny = downloadInfo.getUseReferer() == 13 ? "" : !d43.m4749(downloadInfo.getRefererAny()) ? downloadInfo.getRefererAny() : downloadInfo.getUri();
        StringBuilder sb = new StringBuilder();
        AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
        AtomicInteger atomicInteger = new AtomicInteger(downloadInfo.getSpecialType());
        Map<String, String> additionalHeadersMap = downloadInfo.getAdditionalHeadersMap();
        w52Var = d43.m4590(sb, downloadInfo.getUri(), downloadInfo.isProxy(), str2, basicAuthorization, downloadInfo.getUser(), downloadInfo.getPass(), str3, downloadInfo.getUserAgent(), refererAny, m7904, "bytes=0-", d43.f4076, false, atomicBoolean3, atomicInteger, atomicReference, additionalHeadersMap);
        try {
            downloadInfo.setAdditionalHeaders(w52Var.getAdditionalHeaders());
            mo8308 = w52Var.mo8308(str3);
            downloadInfo.setSpecialType(atomicInteger.get());
            if (atomicBoolean3.get()) {
                try {
                    downloadInfo.setUseReferer(13);
                } catch (Throwable unused4) {
                    arrayList2 = null;
                    arrayList = arrayList2;
                    w52Var2 = w52Var;
                    d43.m4387(w52Var2);
                    arrayList2 = arrayList;
                    return new s80(downloadInfo, arrayList2);
                }
            }
            atomicBoolean.set(w52Var.mo8313() == 200 || w52Var.mo8313() == 206);
            long m4484 = d43.m4484(w52Var, w52Var.mo8313() == 206);
            if (m4484 > 0) {
                downloadInfo.setLength(m4484);
            }
            if (sb.length() > 0) {
                downloadInfo.setUri(sb.toString());
            }
            m4290 = d43.m4290(downloadInfo.getName());
            m4471 = d43.m4471(d43.m4429(sb, w52Var.mo8325(), w52Var.mo8315()), w52Var, downloadInfo.getLength(), downloadInfo.getType());
            m4536 = d43.m4536(d43.m4429(sb, w52Var.mo8325(), w52Var.mo8315()), w52Var.header("Content-Disposition"), m4471, null);
        } catch (Throwable unused5) {
            w52Var2 = w52Var;
            arrayList = null;
            d43.m4387(w52Var2);
            arrayList2 = arrayList;
            return new s80(downloadInfo, arrayList2);
        }
        if (!TextUtils.isEmpty(downloadInfo.getName())) {
            if (!m4290 && m4536.contains(".")) {
                m4536 = downloadInfo.getName() + m4536.substring(m4536.lastIndexOf(46));
            }
            if (!d43.f4106.get() && ((!d43.m4749(downloadInfo.getName()) && downloadInfo.getName().toLowerCase(Locale.ROOT).endsWith(".torrent")) || (!d43.m4749(m4471) && m4471.equalsIgnoreCase("application/x-bittorrent")))) {
                Torrent torrent = new Torrent();
                torrent.setSequential(d43.m4567(downloader.getApplicationContext()).f11080);
                downloadInfo.setDir(d43.m4505(downloader.getApplicationContext(), str, 8, false));
                downloadInfo.setTorrent(torrent);
                s80 s80Var = new s80(downloadInfo, null);
                d43.m4387(w52Var);
                return s80Var;
            }
            m4554 = d43.m4554(false, false, w52Var, downloadInfo.getUri(), sb.toString(), m4471, downloadInfo.getLength(), basicAuthorization, downloadInfo.getUser(), downloadInfo.getPass(), mo8308, null, downloadInfo.getRefererAny(), null, downloadInfo.isProxy(), new AtomicBoolean(), atomicBoolean2, null, atomicInteger, atomicReference, null, additionalHeadersMap, downloadInfo.getAudioUri());
            if (m4554 != null || m4554.size() <= 0) {
                if (!d43.m4749(m4471)) {
                    downloadInfo.setContentType(m4471);
                }
                if (w52Var.mo8313() != 200) {
                    resume = Resume.NO;
                } else {
                    if (w52Var.mo8313() == 206) {
                        resume = Resume.YES;
                    }
                    arrayList2 = null;
                }
                downloadInfo.setResume(resume);
                arrayList2 = null;
            } else {
                vb1 m4538 = d43.m4538(m4554);
                downloadInfo.setSpecialType(atomicInteger.get());
                downloadInfo.setLength(m4538.f15136);
                downloadInfo.setResume(Resume.YES);
                downloadInfo.setConversionNeeded(m4538.m9635());
                downloadInfo.setRuntime(m4538.f15122);
                downloadInfo.setIdentifier(m4538.f15142);
                downloadInfo.setAdditionalHeaders(m4538.f15147);
                downloadInfo.setM3u8DecryptionKeyRequired(m4538.f15148);
                downloadInfo.setM3u8(true);
                downloadInfo.setLinkType(m4538.f15144 ? 2 : downloadInfo.getLinkType());
                String m9641 = m4538.m9641();
                if (TextUtils.isEmpty(downloadInfo.getName())) {
                    downloadInfo.setName(m9641);
                } else if (!m4290 && m9641.contains(".")) {
                    downloadInfo.setName(downloadInfo.getName() + m9641.substring(m9641.lastIndexOf(46)));
                }
                downloadInfo.setContentType(m4538.f15138);
                arrayList2 = m4538.f15139;
                if (arrayList2 != null) {
                    try {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            ((ThreadInfo) it.next()).m2644(downloadInfo.getUUID());
                        }
                    } catch (Throwable unused6) {
                        arrayList = arrayList2;
                        w52Var2 = w52Var;
                        d43.m4387(w52Var2);
                        arrayList2 = arrayList;
                        return new s80(downloadInfo, arrayList2);
                    }
                }
            }
            downloadInfo.setType(d43.m4533(downloadInfo.getName(), downloadInfo.getContentType()));
            if (!d43.m4273(downloadInfo.getUri(), w52Var.mo8317())) {
                downloadInfo.setInitialUrl(w52Var.mo8317());
            }
            d43.m4387(w52Var);
            return new s80(downloadInfo, arrayList2);
        }
        downloadInfo.setName(m4536);
        if (!d43.f4106.get()) {
        }
        m4554 = d43.m4554(false, false, w52Var, downloadInfo.getUri(), sb.toString(), m4471, downloadInfo.getLength(), basicAuthorization, downloadInfo.getUser(), downloadInfo.getPass(), mo8308, null, downloadInfo.getRefererAny(), null, downloadInfo.isProxy(), new AtomicBoolean(), atomicBoolean2, null, atomicInteger, atomicReference, null, additionalHeadersMap, downloadInfo.getAudioUri());
        if (m4554 != null) {
        }
        if (!d43.m4749(m4471)) {
        }
        if (w52Var.mo8313() != 200) {
        }
        downloadInfo.setResume(resume);
        arrayList2 = null;
        downloadInfo.setType(d43.m4533(downloadInfo.getName(), downloadInfo.getContentType()));
        if (!d43.m4273(downloadInfo.getUri(), w52Var.mo8317())) {
        }
        d43.m4387(w52Var);
        return new s80(downloadInfo, arrayList2);
    }

    @Override // i.v7, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(IDMContextWrapper.wrap(context, d43.m4567(context).f11010));
    }

    @Override // i.c01
    public final Activity getActivity2() {
        return this;
    }

    @Override // i.c01
    public final View getAnchorView() {
        return findViewById(R.id.content);
    }

    @Override // i.c01
    public final View getDecorView() {
        return getWindow().getDecorView();
    }

    @Override // i.c01
    public final View getElevatedAnchorView() {
        return null;
    }

    @Override // i.c01
    public final Fragment getFragment() {
        return null;
    }

    @Override // i.c01
    public final boolean isActivityDestroyed() {
        return this.f17714;
    }

    @Override // i.c01, i.o01
    public final boolean isDarkTheme() {
        Boolean bool = this.f17723;
        if (bool == null) {
            bool = Boolean.valueOf(d43.m4567(this).m7921());
            this.f17723 = bool;
        }
        return bool.booleanValue();
    }

    @Override // androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        y2 y2Var = this.f17729;
        if (y2Var != null) {
            y2Var.onActivityResult(i2, i3, intent);
            return;
        }
        if (i2 == 123 && this.f17712 != null && i3 == -1) {
            String stringExtra = intent.getStringExtra("result");
            if (d43.m4749(stringExtra)) {
                return;
            }
            this.f17713.set(true);
            this.f17712.setEnabled(true);
            this.f17712.setText(stringExtra);
            MaterialEditText materialEditText = this.f17712;
            materialEditText.setSelection(materialEditText.length());
            t80.m9252().m9257().m7348(stringExtra);
        }
    }

    @Override // i.tt, android.app.Activity
    public final void onBackPressed() {
        if (this.f17727.get()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // i.p80
    public final void onCancel() {
        try {
            if (this.f17714) {
                return;
            }
            finish();
        } catch (Throwable unused) {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        rz0.m9050();
        BrowserApp.initApp(getApplication(), getApplicationContext());
        if (isDarkTheme()) {
            setTheme(com.turbr00t.idm.R.style.DialogDark);
        }
        super.onCreate(bundle);
        this.f17714 = false;
        this.f17715.addAction("com.turbr00t.idm:action_userscript_download_cancel");
        if (rz0.f13213.get() <= 0) {
            this.f17715.addAction("com.turbr00t.idm:ACTION_APP_IN_FOREGROUND");
            this.f17715.addAction("android.intent.action.MEDIA_MOUNTED");
            this.f17715.addAction("android.intent.action.MEDIA_REMOVED");
            this.f17715.addAction("android.intent.action.MEDIA_EJECT");
            this.f17715.addAction("intent.action.ACTION_DOWNLOAD_LOCATION_SELECTED");
            this.f17715.addAction("com.turbr00t.idm:ACTION_SAF_PERMISSION_CHANGED");
            this.f17715.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
            this.f17715.addAction("android.intent.action.MEDIA_UNMOUNTED");
            d43.m4734(this, this.f17721, this.f17715);
            this.f17718.set(true);
            if (rz0.m9012(getApplicationContext())) {
                rz0.m9082(getApplicationContext(), new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_main_app_started"));
            }
            d43.m4752(getApplicationContext());
        }
        setTitle("");
        d43.m4474(System.currentTimeMillis());
        m10707(getIntent());
    }

    @Override // i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f17714 = true;
        ExecutorService executorService = this.f17719;
        if (executorService != null) {
            executorService.shutdownNow();
        }
        super.onDestroy();
        try {
            unregisterReceiver(this.f17721);
        } catch (Throwable unused) {
        }
        if (rz0.f13213.get() > 0 || rz0.f13206) {
            return;
        }
        try {
            if (rz0.m9012(getApplicationContext())) {
                rz0.m9082(getApplicationContext(), new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_main_app_stopped"));
            }
        } catch (Exception unused2) {
        }
    }

    @Override // i.p80
    public final void onDismiss() {
        try {
            if (this.f17714) {
                return;
            }
            finish();
        } catch (Throwable unused) {
        }
    }

    @Override // i.nk1
    public final void onFilesLoaded(List list) {
    }

    @Override // i.p80
    public final void onFinish(boolean z) {
        try {
            if (this.f17714) {
                return;
            }
            finish();
        } catch (Throwable unused) {
        }
    }

    @Override // i.tt, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Intent intent2 = new Intent(intent).setClass(this, Downloader.class);
        intent2.setFlags(intent2.getFlags() & (-2138763265));
        startActivity(intent2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        Intent intent;
        super.onWindowFocusChanged(z);
        this.f17711 = z;
        if (!z || (intent = this.f17710) == null) {
            return;
        }
        m10707(intent);
    }

    @Override // i.vw0
    public final void setActivityResultListener(y2 y2Var) {
        this.f17729 = y2Var;
    }

    @Override // i.c01
    public final void setDisableBackPress(boolean z) {
        this.f17727.set(z);
    }

    @Override // i.p80
    public final void showAddDialog(DownloadInfo downloadInfo, List list, String str, boolean z) {
        m10705(downloadInfo, list, new AtomicBoolean(true), str, true, new AtomicBoolean(true), z);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m10704(View view, View view2, DownloadInfo downloadInfo, ThreadInfo threadInfo) {
        int i2 = 1;
        int i3 = 0;
        if (downloadInfo.getType() == 3 || downloadInfo.getType() == 4 || (downloadInfo.getContentType() != null && (downloadInfo.getContentType().startsWith("audio/") || downloadInfo.getContentType().startsWith("video/")))) {
            view.setVisibility(downloadInfo.isSecureUri() ? 8 : 0);
            view2.setVisibility(0);
            boolean z = downloadInfo.getType() == 3 || (downloadInfo.getContentType() != null && downloadInfo.getContentType().startsWith("audio/"));
            view.setOnClickListener(new x30(this, downloadInfo, threadInfo, z, 1));
            view2.setOnClickListener(new za0(this, downloadInfo, z, i3));
            return;
        }
        if (downloadInfo.getType() == 5) {
            view2.setVisibility(0);
            view2.setOnClickListener(new xa0(this, downloadInfo, i2));
        } else {
            view.setVisibility(8);
            view2.setVisibility(8);
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m10705(DownloadInfo downloadInfo, List list, AtomicBoolean atomicBoolean, String str, boolean z, AtomicBoolean atomicBoolean2, boolean z2) {
        AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
        ya0 ya0Var = new ya0(this, downloadInfo, list, z, atomicBoolean2, str, atomicBoolean3, z2, atomicBoolean);
        if (!d43.f4106.get() || TextUtils.isEmpty(downloadInfo.getUri()) || d43.m4402(downloadInfo.getUri())) {
            ya0Var.run();
        } else {
            new ec0(this, this, downloadInfo, atomicBoolean, atomicBoolean3, ya0Var, 0).execute();
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m10706(DownloadInfo downloadInfo, AtomicBoolean atomicBoolean, String str) {
        m10705(downloadInfo, null, atomicBoolean, str, false, new AtomicBoolean(true), false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:(4:68|69|70|(3:71|72|(1:74)))|75|76|(1:78)|79|(1:85)|86|88|89|90|91|92|(6:(38:94|95|96|97|98|99|(1:101)|102|(1:104)|105|(10:108|109|110|111|(1:113)(5:118|(3:204|205|(3:209|(1:211)(2:212|(1:214)(2:215|(1:217)(2:218|(1:220)(2:221|(1:223)(2:224|(1:226)(2:227|(1:229)(2:230|(1:232))))))))|136))|120|121|(4:123|(4:126|(4:128|129|130|131)(2:133|134)|132|124)|135|136)(3:137|138|(6:140|(6:143|(3:145|(2:147|148)(2:150|(2:152|153))|149)|154|155|149|141)|156|115|116|117)(3:157|(3:159|(4:162|(1:174)(2:164|(2:166|167)(2:169|(2:171|172)(1:173)))|168|160)|175)(2:176|(3:178|(4:181|(5:183|184|(1:186)(1:190)|187|188)(1:191)|189|179)|192)(4:193|194|195|(2:197|198)(1:199)))|117)))|114|115|116|117|106)|382|383|(5:385|386|(6:389|(1:391)(1:396)|392|393|394|387)|397|398)(1:429)|399|(4:401|(4:404|(2:406|407)(2:409|410)|408|402)|411|412)|413|(4:415|(4:418|(2:420|421)(2:423|424)|422|416)|425|426)|236|237|238|239|240|241|242|243|244|245|246|247|248|249|250|251|252|(2:368|369)|254|(4:256|(1:258)|259|260)(3:261|(1:263)|(5:280|281|282|283|(8:340|341|342|343|344|345|346|347)(4:285|(9:290|(5:292|293|(2:295|(2:299|300))(2:329|(2:331|(2:333|334)(2:335|(1:337))))|301|(2:304|(2:327|328)(4:307|(1:309)(2:312|(1:314)(6:315|(1:321)|322|(1:324)|325|326))|310|311)))|339|301|(0)|304|(0)|327|328)|288|289))(6:267|(1:269)|270|(4:272|(1:274)|275|(1:277))|278|279)))|251|252|(0)|254|(0)(0))|433|236|237|238|239|240|241|242|243|244|245|246|247|248|249|250) */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x08bd, code lost:
    
        if (r0.toLowerCase(java.util.Locale.ROOT).endsWith(".torrent") != false) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x0a15, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0a16, code lost:
    
        r8 = r41;
        r10 = r23;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0077 A[Catch: Exception -> 0x0250, TRY_ENTER, TryCatch #13 {Exception -> 0x0250, blocks: (B:11:0x0077, B:13:0x0086, B:14:0x008f, B:16:0x009b, B:18:0x020a, B:21:0x00a7, B:22:0x01dc, B:28:0x00b9, B:30:0x00bd, B:32:0x0121, B:46:0x010e, B:47:0x0111, B:51:0x0119, B:53:0x011d, B:55:0x0124, B:57:0x0137, B:59:0x019f, B:61:0x01ae, B:63:0x01b9, B:65:0x01c5, B:67:0x01d1, B:74:0x01f2, B:78:0x0217, B:81:0x0232, B:83:0x023a, B:85:0x0242, B:35:0x00c1, B:37:0x00cd, B:40:0x00f7, B:43:0x0104), top: B:9:0x0075, inners: #15, #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0682 A[Catch: Exception -> 0x07ea, TRY_ENTER, TryCatch #1 {Exception -> 0x07ea, blocks: (B:369:0x0651, B:256:0x0682, B:258:0x06b3, B:259:0x06be, B:263:0x0743, B:265:0x0760, B:267:0x076c, B:269:0x0772, B:270:0x0793, B:272:0x07b3, B:274:0x07c2, B:275:0x07cb, B:277:0x07d7, B:278:0x07e6), top: B:368:0x0651 }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x073d A[Catch: Exception -> 0x0a13, TRY_ENTER, TRY_LEAVE, TryCatch #20 {Exception -> 0x0a13, blocks: (B:252:0x0630, B:254:0x065d, B:261:0x073d, B:281:0x07f9), top: B:251:0x0630 }] */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0a39  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0651 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0104 -> B:38:0x020a). Please report as a decompilation issue!!! */
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10707(Intent intent) {
        Downloader downloader;
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        String str;
        boolean z4;
        ArrayList arrayList2;
        Uri uri;
        String str2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        String string;
        String str3;
        Downloader downloader2;
        boolean z5;
        boolean m4754;
        MultiPostSocialMediaDownloadDialog multiPostSocialMediaDownloadDialog;
        Bundle extras;
        Bundle bundle;
        String str4;
        String str5;
        Map map;
        Object[] objArr;
        Bundle bundle2;
        String str6;
        TreeMap treeMap;
        Context applicationContext;
        String string2;
        try {
            if (m10709()) {
                this.f17709 = true;
                try {
                    if (intent != null) {
                        try {
                            this.f17728 = intent.getBooleanExtra("extra_same_app", this.f17728);
                            if (intent.getBooleanExtra("force_editor", false)) {
                                z3 = true;
                                if (intent != null) {
                                    if (d43.m4567(getApplicationContext()).m7982(true)) {
                                        d43.m4535(getApplicationContext(), 200L);
                                    }
                                    if (!d43.m4567(getApplicationContext()).f11011 || !d43.m4567(getApplicationContext()).f11378) {
                                        applicationContext = getApplicationContext();
                                        string2 = getString(com.turbr00t.idm.R.string.err_invalid_url);
                                        d43.m4316(applicationContext, string2);
                                    }
                                } else {
                                    try {
                                        if (intent.getBooleanExtra("extra_read_aloud_url_from_clipboard", false)) {
                                            if (this.f17711 || this.f17710 != null) {
                                                try {
                                                    this.f17710 = null;
                                                    String m4667 = d43.m4667(this, null);
                                                    if (d43.m4277(m4667)) {
                                                        d43.m4240(this, new Intent("android.intent.action.VIEW").setData(Uri.parse("https://www.google.com/readit?url=" + URLEncoder.encode(m4667))).addFlags(268435456));
                                                    } else {
                                                        d43.m4316(this, getString(com.turbr00t.idm.R.string.invalid_url));
                                                    }
                                                } finally {
                                                    try {
                                                    } finally {
                                                    }
                                                }
                                            }
                                            this.f17710 = intent;
                                            return;
                                        }
                                        if (intent.getBooleanExtra("extra_url_list_from_clipboard", false)) {
                                            if (this.f17711 || this.f17710 != null) {
                                                this.f17710 = null;
                                                arrayList2 = (ArrayList) d43.m4603(d43.m4667(this, null), true, true, true, null);
                                                uri = arrayList2.size() > 0 ? Uri.parse((String) arrayList2.get(0)) : null;
                                            }
                                            this.f17710 = intent;
                                            return;
                                        }
                                        ArrayList arrayList7 = new ArrayList();
                                        try {
                                            try {
                                                String lowerCase = intent.getData().toString().toLowerCase(Locale.ROOT);
                                                if (lowerCase.startsWith("1dmdownload:") || lowerCase.startsWith("idmdownload:")) {
                                                    intent.setData(Uri.parse(intent.getData().toString().substring(12)));
                                                }
                                            } catch (Throwable unused) {
                                            }
                                            arrayList = arrayList7;
                                            z4 = true;
                                            str = null;
                                        } catch (Throwable unused2) {
                                            arrayList = arrayList7;
                                            str = null;
                                            z4 = true;
                                        }
                                        try {
                                            d43.m4472(intent, str, false, z4);
                                            uri = intent.getData() != null ? intent.getData() : null;
                                            arrayList2 = arrayList;
                                        } catch (Exception unused3) {
                                            arrayList2 = arrayList;
                                            uri = null;
                                        }
                                        if (uri == null) {
                                            if (d43.m4567(getApplicationContext()).m7982(true)) {
                                                d43.m4535(getApplicationContext(), 200L);
                                            }
                                            if (z3 || !d43.m4567(getApplicationContext()).f11011 || !d43.m4567(getApplicationContext()).f11378) {
                                                applicationContext = getApplicationContext();
                                                string2 = getString(com.turbr00t.idm.R.string.err_invalid_url);
                                                d43.m4316(applicationContext, string2);
                                            }
                                        } else {
                                            try {
                                                str2 = "extra_cookies";
                                                try {
                                                    if (d43.f4087.matcher(uri.toString()).find()) {
                                                        startActivity(new Intent(getApplicationContext(), (Class<?>) CustomThemePreviewActivity.class).setData(uri).addFlags(402653184));
                                                    }
                                                } catch (Throwable unused4) {
                                                }
                                            } catch (Throwable unused5) {
                                                str2 = "extra_cookies";
                                            }
                                            if (!intent.getBooleanExtra("extra_read_aloud_url_from_clipboard", false)) {
                                                intent.getBooleanExtra("extra_url_list_from_clipboard", false);
                                            }
                                            this.O = intent.getStringExtra("extra_script_id");
                                            this.f17726 = intent.getStringExtra("extra_download_id");
                                            if (!TextUtils.isEmpty(this.O) && !TextUtils.isEmpty(this.f17726) && !this.f17718.get()) {
                                                d43.m4734(this, this.f17721, this.f17715);
                                                this.f17718.set(true);
                                            }
                                            Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                                            TreeMap treeMap2 = new TreeMap(comparator);
                                            TreeMap treeMap3 = new TreeMap(comparator);
                                            ArrayList arrayList8 = new ArrayList();
                                            ArrayList arrayList9 = new ArrayList();
                                            Uri uri2 = uri;
                                            ArrayList arrayList10 = new ArrayList();
                                            ArrayList arrayList11 = new ArrayList();
                                            try {
                                                arrayList3 = new ArrayList();
                                                arrayList4 = new ArrayList();
                                                arrayList5 = new ArrayList();
                                                try {
                                                    extras = intent.getExtras();
                                                } catch (Throwable unused6) {
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                z = true;
                                                downloader = this;
                                            }
                                            try {
                                                if (extras != null) {
                                                    ArrayList arrayList12 = arrayList5;
                                                    try {
                                                        ArrayList arrayList13 = arrayList2;
                                                        try {
                                                            String m4429 = d43.m4429(extras.getString("url_list_delimited.delimiter"), "\\\\n");
                                                            String str7 = extras.containsKey("video_list.filename") ? "video_list.filename" : "video_list.name";
                                                            String str8 = extras.containsKey("subs.filename") ? "subs.filename" : "subs.name";
                                                            Iterator<String> it = extras.keySet().iterator();
                                                            while (it.hasNext()) {
                                                                Iterator<String> it2 = it;
                                                                String next = it.next();
                                                                TreeMap treeMap4 = treeMap2;
                                                                try {
                                                                    Object obj = extras.get(next);
                                                                    if (obj == null) {
                                                                        str4 = m4429;
                                                                        bundle = extras;
                                                                    } else {
                                                                        treeMap3.put(next, obj);
                                                                        if (!"android.media.intent.extra.HTTP_HEADERS".equalsIgnoreCase(next)) {
                                                                            try {
                                                                                if (!"extra_headers".equalsIgnoreCase(next) && !"headers".equalsIgnoreCase(next)) {
                                                                                    bundle = extras;
                                                                                    if ("video_list".equalsIgnoreCase(next)) {
                                                                                        arrayList8.addAll(m10699(obj));
                                                                                    } else if ("subs".equalsIgnoreCase(next)) {
                                                                                        arrayList10.addAll(m10699(obj));
                                                                                    } else if ("url_list".equalsIgnoreCase(next)) {
                                                                                        arrayList3.addAll(m10699(obj));
                                                                                    } else if (str7.equalsIgnoreCase(next)) {
                                                                                        arrayList9.addAll(m10699(obj));
                                                                                    } else if (str8.equalsIgnoreCase(next)) {
                                                                                        arrayList11.addAll(m10699(obj));
                                                                                    } else if ("url_list.filename".equalsIgnoreCase(next)) {
                                                                                        arrayList4.addAll(m10699(obj));
                                                                                    } else if ("url_list_delimited".equalsIgnoreCase(next)) {
                                                                                        Collections.addAll(arrayList3, obj.toString().split(m4429));
                                                                                    } else if ("url_list_delimited.filename".equalsIgnoreCase(next)) {
                                                                                        Collections.addAll(arrayList4, obj.toString().split(m4429));
                                                                                    }
                                                                                    str4 = m4429;
                                                                                }
                                                                            } catch (Throwable unused7) {
                                                                                arrayList6 = arrayList12;
                                                                                treeMap2 = treeMap4;
                                                                                arrayList2 = arrayList13;
                                                                                String uri3 = uri2.toString();
                                                                                List asList = Arrays.asList("headers", "header", "request", "android.media.intent.extra.HTTP_HEADERS", "extra_headers");
                                                                                String m10700 = m10700(treeMap3, asList, "extra_referer", "referer", "referrer");
                                                                                CharSequence charSequence = (CharSequence) treeMap2.get("extra_referer");
                                                                                CharSequence charSequence2 = (CharSequence) treeMap2.get("referrer");
                                                                                CharSequence charSequence3 = (CharSequence) treeMap2.get("referer");
                                                                                CharSequence[] charSequenceArr = new CharSequence[4];
                                                                                charSequenceArr[0] = m10700;
                                                                                boolean z6 = true;
                                                                                charSequenceArr[1] = charSequence;
                                                                                charSequenceArr[2] = charSequence2;
                                                                                int i2 = 3;
                                                                                charSequenceArr[3] = charSequence3;
                                                                                String m44292 = d43.m4429(charSequenceArr);
                                                                                String str9 = str2;
                                                                                String m107002 = m10700(treeMap3, asList, str9, "cookie", "cookies");
                                                                                CharSequence charSequence4 = (CharSequence) treeMap2.get(str9);
                                                                                CharSequence charSequence5 = (CharSequence) treeMap2.get("cookie");
                                                                                CharSequence charSequence6 = (CharSequence) treeMap2.get("cookies");
                                                                                CharSequence[] charSequenceArr2 = new CharSequence[4];
                                                                                charSequenceArr2[0] = m107002;
                                                                                charSequenceArr2[1] = charSequence4;
                                                                                charSequenceArr2[2] = charSequence5;
                                                                                charSequenceArr2[3] = charSequence6;
                                                                                String m44293 = d43.m4429(charSequenceArr2);
                                                                                String m107003 = m10700(treeMap3, asList, "extra_useragent", "user-agent", "useragent");
                                                                                CharSequence charSequence7 = (CharSequence) treeMap2.get("extra_useragent");
                                                                                CharSequence charSequence8 = (CharSequence) treeMap2.get("user-agent");
                                                                                CharSequence charSequence9 = (CharSequence) treeMap2.get("useragent");
                                                                                CharSequence[] charSequenceArr3 = new CharSequence[4];
                                                                                charSequenceArr3[0] = m107003;
                                                                                z6 = true;
                                                                                charSequenceArr3[1] = charSequence7;
                                                                                charSequenceArr3[2] = charSequence8;
                                                                                charSequenceArr3[3] = charSequence9;
                                                                                downloader = this;
                                                                                downloader.f17725 = d43.m4429(charSequenceArr3);
                                                                                downloader.f17730 = intent.getBooleanExtra("hide_browser_option", downloader.f17730);
                                                                                downloader.f17724 = intent.getBooleanExtra("link_text_used_as_filename", false);
                                                                                String stringExtra = intent.getStringExtra("extra_filename");
                                                                                if (downloader.f17724) {
                                                                                }
                                                                                z = intent.getBooleanExtra("use_proxy", d43.m4561(downloader.getApplicationContext(), false).m7973());
                                                                                boolean booleanExtra = intent.getBooleanExtra("secure_uri", false);
                                                                                String stringExtra2 = intent.getStringExtra("extra_audio_url");
                                                                                if (!m10698(intent)) {
                                                                                }
                                                                            }
                                                                        }
                                                                        bundle = extras;
                                                                        if (obj instanceof Bundle) {
                                                                            Bundle bundle3 = (Bundle) obj;
                                                                            for (String str10 : bundle3.keySet()) {
                                                                                if (TextUtils.isEmpty(str10)) {
                                                                                    bundle2 = bundle3;
                                                                                    str6 = m4429;
                                                                                    treeMap = treeMap4;
                                                                                } else {
                                                                                    str6 = m4429;
                                                                                    String string3 = bundle3.getString(str10);
                                                                                    bundle2 = bundle3;
                                                                                    treeMap = treeMap4;
                                                                                    treeMap.put(str10, string3);
                                                                                }
                                                                                treeMap4 = treeMap;
                                                                                m4429 = str6;
                                                                                bundle3 = bundle2;
                                                                            }
                                                                            str4 = m4429;
                                                                        } else {
                                                                            str4 = m4429;
                                                                            treeMap2 = treeMap4;
                                                                            if (obj.getClass().isArray()) {
                                                                                Object[] objArr2 = (Object[]) obj;
                                                                                String str11 = "";
                                                                                int i3 = 0;
                                                                                while (i3 < objArr2.length) {
                                                                                    Object obj2 = objArr2[i3];
                                                                                    if (obj2 != null) {
                                                                                        if (i3 % 2 == 0) {
                                                                                            str11 = obj2.toString();
                                                                                            objArr = objArr2;
                                                                                        } else if (!TextUtils.isEmpty(str11)) {
                                                                                            objArr = objArr2;
                                                                                            treeMap2.put(str11, obj2.toString());
                                                                                            str11 = str11;
                                                                                        }
                                                                                        i3++;
                                                                                        objArr2 = objArr;
                                                                                    }
                                                                                    objArr = objArr2;
                                                                                    str11 = str11;
                                                                                    i3++;
                                                                                    objArr2 = objArr;
                                                                                }
                                                                                str5 = str8;
                                                                                str8 = str5;
                                                                                it = it2;
                                                                                extras = bundle;
                                                                                m4429 = str4;
                                                                            } else {
                                                                                if (List.class.isAssignableFrom(obj.getClass())) {
                                                                                    List list = (List) obj;
                                                                                    str5 = str8;
                                                                                    String str12 = "";
                                                                                    for (int i4 = 0; i4 < list.size(); i4++) {
                                                                                        Object obj3 = list.get(i4);
                                                                                        if (obj3 != null) {
                                                                                            if (i4 % 2 == 0) {
                                                                                                str12 = obj3.toString();
                                                                                            } else if (!TextUtils.isEmpty(str12)) {
                                                                                                treeMap2.put(str12, obj3.toString());
                                                                                                str12 = "";
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    str5 = str8;
                                                                                    if (Map.class.isAssignableFrom(obj.getClass())) {
                                                                                        for (Map.Entry entry : ((Map) obj).entrySet()) {
                                                                                            if (!d43.m4747(entry.getKey())) {
                                                                                                treeMap2.put(entry.getKey().toString(), entry.getValue() != null ? entry.getValue().toString() : "");
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        try {
                                                                                            try {
                                                                                                map = (Map) d43.m4565().O(obj.toString(), new b().getType());
                                                                                            } catch (Throwable unused8) {
                                                                                                map = (Map) d43.m4565().O(d43.m4412(obj.toString()), new c().getType());
                                                                                            }
                                                                                        } catch (Throwable unused9) {
                                                                                            map = null;
                                                                                        }
                                                                                        if (map != null) {
                                                                                            treeMap2.putAll(map);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                str8 = str5;
                                                                                it = it2;
                                                                                extras = bundle;
                                                                                m4429 = str4;
                                                                            }
                                                                        }
                                                                    }
                                                                    treeMap2 = treeMap4;
                                                                    str5 = str8;
                                                                    str8 = str5;
                                                                    it = it2;
                                                                    extras = bundle;
                                                                    m4429 = str4;
                                                                } catch (Throwable unused10) {
                                                                    treeMap2 = treeMap4;
                                                                    arrayList6 = arrayList12;
                                                                    arrayList2 = arrayList13;
                                                                    String uri32 = uri2.toString();
                                                                    List asList2 = Arrays.asList("headers", "header", "request", "android.media.intent.extra.HTTP_HEADERS", "extra_headers");
                                                                    String m107004 = m10700(treeMap3, asList2, "extra_referer", "referer", "referrer");
                                                                    CharSequence charSequence10 = (CharSequence) treeMap2.get("extra_referer");
                                                                    CharSequence charSequence22 = (CharSequence) treeMap2.get("referrer");
                                                                    CharSequence charSequence32 = (CharSequence) treeMap2.get("referer");
                                                                    CharSequence[] charSequenceArr4 = new CharSequence[4];
                                                                    charSequenceArr4[0] = m107004;
                                                                    boolean z62 = true;
                                                                    charSequenceArr4[1] = charSequence10;
                                                                    charSequenceArr4[2] = charSequence22;
                                                                    int i22 = 3;
                                                                    charSequenceArr4[3] = charSequence32;
                                                                    String m442922 = d43.m4429(charSequenceArr4);
                                                                    String str92 = str2;
                                                                    String m1070022 = m10700(treeMap3, asList2, str92, "cookie", "cookies");
                                                                    CharSequence charSequence42 = (CharSequence) treeMap2.get(str92);
                                                                    CharSequence charSequence52 = (CharSequence) treeMap2.get("cookie");
                                                                    CharSequence charSequence62 = (CharSequence) treeMap2.get("cookies");
                                                                    CharSequence[] charSequenceArr22 = new CharSequence[4];
                                                                    charSequenceArr22[0] = m1070022;
                                                                    charSequenceArr22[1] = charSequence42;
                                                                    charSequenceArr22[2] = charSequence52;
                                                                    charSequenceArr22[3] = charSequence62;
                                                                    String m442932 = d43.m4429(charSequenceArr22);
                                                                    String m1070032 = m10700(treeMap3, asList2, "extra_useragent", "user-agent", "useragent");
                                                                    CharSequence charSequence72 = (CharSequence) treeMap2.get("extra_useragent");
                                                                    CharSequence charSequence82 = (CharSequence) treeMap2.get("user-agent");
                                                                    CharSequence charSequence92 = (CharSequence) treeMap2.get("useragent");
                                                                    CharSequence[] charSequenceArr32 = new CharSequence[4];
                                                                    charSequenceArr32[0] = m1070032;
                                                                    z62 = true;
                                                                    charSequenceArr32[1] = charSequence72;
                                                                    charSequenceArr32[2] = charSequence82;
                                                                    charSequenceArr32[3] = charSequence92;
                                                                    downloader = this;
                                                                    downloader.f17725 = d43.m4429(charSequenceArr32);
                                                                    downloader.f17730 = intent.getBooleanExtra("hide_browser_option", downloader.f17730);
                                                                    downloader.f17724 = intent.getBooleanExtra("link_text_used_as_filename", false);
                                                                    String stringExtra3 = intent.getStringExtra("extra_filename");
                                                                    if (downloader.f17724) {
                                                                    }
                                                                    z = intent.getBooleanExtra("use_proxy", d43.m4561(downloader.getApplicationContext(), false).m7973());
                                                                    boolean booleanExtra2 = intent.getBooleanExtra("secure_uri", false);
                                                                    String stringExtra22 = intent.getStringExtra("extra_audio_url");
                                                                    if (!m10698(intent)) {
                                                                    }
                                                                }
                                                            }
                                                            if (arrayList8.size() > 0) {
                                                                arrayList2 = arrayList13;
                                                                arrayList2.addAll(arrayList8);
                                                                int i5 = 0;
                                                                while (i5 < arrayList8.size()) {
                                                                    arrayList6 = arrayList12;
                                                                    try {
                                                                        arrayList6.add(i5 < arrayList9.size() ? (String) arrayList9.get(i5) : null);
                                                                        i5++;
                                                                        arrayList12 = arrayList6;
                                                                    } catch (Throwable unused11) {
                                                                    }
                                                                }
                                                                arrayList6 = arrayList12;
                                                                arrayList8.clear();
                                                                arrayList9.clear();
                                                            } else {
                                                                arrayList6 = arrayList12;
                                                                arrayList2 = arrayList13;
                                                            }
                                                            if (arrayList10.size() > 0) {
                                                                arrayList2.addAll(arrayList10);
                                                                int i6 = 0;
                                                                while (i6 < arrayList10.size()) {
                                                                    arrayList6.add(i6 < arrayList11.size() ? (String) arrayList11.get(i6) : null);
                                                                    i6++;
                                                                }
                                                                arrayList10.clear();
                                                                arrayList11.clear();
                                                            }
                                                            if (arrayList3.size() > 0) {
                                                                arrayList2.addAll(arrayList3);
                                                                int i7 = 0;
                                                                while (i7 < arrayList3.size()) {
                                                                    arrayList6.add(i7 < arrayList4.size() ? (String) arrayList4.get(i7) : null);
                                                                    i7++;
                                                                }
                                                                arrayList3.clear();
                                                                arrayList4.clear();
                                                            }
                                                        } catch (Throwable unused12) {
                                                        }
                                                    } catch (Throwable unused13) {
                                                        arrayList6 = arrayList12;
                                                    }
                                                    String uri322 = uri2.toString();
                                                    List asList22 = Arrays.asList("headers", "header", "request", "android.media.intent.extra.HTTP_HEADERS", "extra_headers");
                                                    String m1070042 = m10700(treeMap3, asList22, "extra_referer", "referer", "referrer");
                                                    CharSequence charSequence102 = (CharSequence) treeMap2.get("extra_referer");
                                                    CharSequence charSequence222 = (CharSequence) treeMap2.get("referrer");
                                                    CharSequence charSequence322 = (CharSequence) treeMap2.get("referer");
                                                    CharSequence[] charSequenceArr42 = new CharSequence[4];
                                                    charSequenceArr42[0] = m1070042;
                                                    boolean z622 = true;
                                                    charSequenceArr42[1] = charSequence102;
                                                    charSequenceArr42[2] = charSequence222;
                                                    int i222 = 3;
                                                    charSequenceArr42[3] = charSequence322;
                                                    String m4429222 = d43.m4429(charSequenceArr42);
                                                    String str922 = str2;
                                                    String m10700222 = m10700(treeMap3, asList22, str922, "cookie", "cookies");
                                                    CharSequence charSequence422 = (CharSequence) treeMap2.get(str922);
                                                    CharSequence charSequence522 = (CharSequence) treeMap2.get("cookie");
                                                    CharSequence charSequence622 = (CharSequence) treeMap2.get("cookies");
                                                    CharSequence[] charSequenceArr222 = new CharSequence[4];
                                                    charSequenceArr222[0] = m10700222;
                                                    charSequenceArr222[1] = charSequence422;
                                                    charSequenceArr222[2] = charSequence522;
                                                    charSequenceArr222[3] = charSequence622;
                                                    String m4429322 = d43.m4429(charSequenceArr222);
                                                    String m10700322 = m10700(treeMap3, asList22, "extra_useragent", "user-agent", "useragent");
                                                    CharSequence charSequence722 = (CharSequence) treeMap2.get("extra_useragent");
                                                    CharSequence charSequence822 = (CharSequence) treeMap2.get("user-agent");
                                                    CharSequence charSequence922 = (CharSequence) treeMap2.get("useragent");
                                                    CharSequence[] charSequenceArr322 = new CharSequence[4];
                                                    charSequenceArr322[0] = m10700322;
                                                    z622 = true;
                                                    charSequenceArr322[1] = charSequence722;
                                                    charSequenceArr322[2] = charSequence822;
                                                    charSequenceArr322[3] = charSequence922;
                                                    downloader = this;
                                                    downloader.f17725 = d43.m4429(charSequenceArr322);
                                                    downloader.f17730 = intent.getBooleanExtra("hide_browser_option", downloader.f17730);
                                                    downloader.f17724 = intent.getBooleanExtra("link_text_used_as_filename", false);
                                                    String stringExtra32 = intent.getStringExtra("extra_filename");
                                                    if (downloader.f17724) {
                                                        try {
                                                            downloader.f17722 = stringExtra32;
                                                            downloader.f17724 = !TextUtils.isEmpty(stringExtra32);
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            z2 = z3;
                                                            z = true;
                                                            if (d43.m4567(downloader.getApplicationContext()).m7982(z)) {
                                                            }
                                                            if (!z2) {
                                                            }
                                                            d43.m4316(downloader.getApplicationContext(), e.getMessage());
                                                            downloader.finish();
                                                        }
                                                    }
                                                    z = intent.getBooleanExtra("use_proxy", d43.m4561(downloader.getApplicationContext(), false).m7973());
                                                    boolean booleanExtra22 = intent.getBooleanExtra("secure_uri", false);
                                                    String stringExtra222 = intent.getStringExtra("extra_audio_url");
                                                    if (!m10698(intent)) {
                                                        DownloadInfo dir = new DownloadInfo(true).setScriptId(downloader.O).setScriptDownloadId(downloader.f17726).setDir(d43.m4505(downloader.getApplicationContext(), d43.m4567(downloader.getApplicationContext()).m7897(), 4, false));
                                                        if (!TextUtils.isEmpty(stringExtra32)) {
                                                            dir.setName(stringExtra32).setNameOrig(stringExtra32).setNameTitle(stringExtra32);
                                                        }
                                                        dir.setCookies(m4429322);
                                                        dir.setUserAgent(downloader.f17725);
                                                        dir.setReferer(m4429222);
                                                        dir.setAdditionalHeaders(d43.m4459(treeMap2));
                                                        dir.setSecureUri(booleanExtra22);
                                                        dir.setWifiOnly(d43.m4561(downloader.getApplicationContext(), false).m7937()).setUri(uri322).setAudioUri(stringExtra222).setRetry(d43.m4561(downloader.getApplicationContext(), false).m7943()).setMaxRetries(d43.m4561(downloader.getApplicationContext(), false).m7919()).setProxy(z).setThreadnum(d43.m4561(downloader.getApplicationContext(), false).m7903(), true).setDefaultLimits(downloader.getApplicationContext());
                                                        downloader.f17713.set(false);
                                                        downloader.f17712 = ib.m6085(downloader, dir, downloader.f17713, new z80(downloader, i222));
                                                        return;
                                                    }
                                                    if (!TextUtils.isEmpty(stringExtra222)) {
                                                        m10701(arrayList2, arrayList6, uri322, m10702(treeMap3, uri322, "extra_filename", "com.android.extra.filename", "filename", "song", BookmarksWriter.TITLE, "android.intent.extra.TEXT", "android.intent.extra.SUBJECT", "text"), stringExtra222);
                                                    }
                                                    if (!z3 && d43.m4567(downloader.getApplicationContext()).f11011) {
                                                        if (arrayList2.size() == 0) {
                                                            arrayList2.add(uri322);
                                                            arrayList6.clear();
                                                            arrayList6.add(m10702(treeMap3, uri322, "extra_filename", "com.android.extra.filename", "filename", "song", BookmarksWriter.TITLE, "android.intent.extra.TEXT", "android.intent.extra.SUBJECT", "text"));
                                                        }
                                                        ArrayList arrayList14 = arrayList2;
                                                        DownloadService.m10548(downloader.getApplicationContext(), arrayList14, arrayList6, m4429322, downloader.f17725, m4429222, treeMap2, booleanExtra22);
                                                        if (arrayList14.size() > 1) {
                                                            if (d43.m4567(downloader.getApplicationContext()).m7982(false)) {
                                                                d43.m4535(downloader.getApplicationContext(), 200L);
                                                            }
                                                            if (!d43.m4567(downloader.getApplicationContext()).f11378) {
                                                                d43.m4244(downloader.getApplicationContext(), downloader.getString(com.turbr00t.idm.R.string.links_added_for_processing), 1);
                                                            }
                                                        }
                                                        downloader.finish();
                                                        return;
                                                    }
                                                    TreeMap treeMap5 = treeMap2;
                                                    ArrayList arrayList15 = arrayList2;
                                                    try {
                                                        if (arrayList15.size() > 1) {
                                                            try {
                                                                string = downloader.getString(com.turbr00t.idm.R.string.working);
                                                                str3 = downloader.getString(com.turbr00t.idm.R.string.download_files) + "!";
                                                                downloader2 = downloader;
                                                                z = true;
                                                            } catch (Exception e3) {
                                                                e = e3;
                                                                z = true;
                                                            }
                                                            try {
                                                                fc0 fc0Var = new fc0(downloader2, m4429322, m4429222, treeMap5, booleanExtra22, z);
                                                                downloader2 = this;
                                                                new r11(downloader2, this, this, arrayList15, arrayList6, booleanExtra22, string, str3, fc0Var).execute();
                                                                return;
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                downloader = downloader2;
                                                                z2 = z3;
                                                                if (d43.m4567(downloader.getApplicationContext()).m7982(z)) {
                                                                }
                                                                if (!z2) {
                                                                }
                                                                d43.m4316(downloader.getApplicationContext(), e.getMessage());
                                                                downloader.finish();
                                                            }
                                                        }
                                                        boolean booleanExtra3 = intent.getBooleanExtra("allow_empty_url", false);
                                                        if (!d43.m4749(uri322) || booleanExtra3) {
                                                            if (uri2.getScheme() != null) {
                                                                if (uri2.getScheme().equalsIgnoreCase("file")) {
                                                                    uri322 = uri2.getPath();
                                                                    z5 = !d43.m4749(uri322) && uri322.toLowerCase(Locale.ROOT).endsWith(".torrent");
                                                                } else if (uri2.getScheme().equalsIgnoreCase("content")) {
                                                                    if (!uri2.equals(downloader.f17717)) {
                                                                        downloader.m10708(intent, uri2);
                                                                        return;
                                                                    } else {
                                                                        uri322 = downloader.f17720;
                                                                        downloader.f17717 = null;
                                                                        if (!d43.m4749(uri322)) {
                                                                        }
                                                                    }
                                                                }
                                                                if (d43.m4749(uri322) || booleanExtra3) {
                                                                    m4754 = d43.m4754(uri322);
                                                                    if (d43.m4574(uri322) != va3.MEGA_FOLDER || m4754) {
                                                                        fc0 fc0Var2 = new fc0(downloader, uri322, z, downloader);
                                                                        fc0Var2.m5341(m4754);
                                                                        fc0Var2.m5342();
                                                                        return;
                                                                    }
                                                                    if (d43.m4698(uri322)) {
                                                                        multiPostSocialMediaDownloadDialog = new MultiPostSocialMediaDownloadDialog(uri322, va3.TUMBLR, z, downloader);
                                                                    } else {
                                                                        if (!d43.m4205(uri322)) {
                                                                            DownloadInfo dir2 = new DownloadInfo(true).setScriptId(downloader.O).setScriptDownloadId(downloader.f17726).setDir(d43.m4505(downloader.getApplicationContext(), d43.m4567(downloader.getApplicationContext()).m7897(), 7, false));
                                                                            if (!TextUtils.isEmpty(downloader.O) && !TextUtils.isEmpty(downloader.f17726) && !TextUtils.isEmpty(stringExtra32)) {
                                                                                dir2.setName(stringExtra32).setNameOrig(stringExtra32).setNameTitle(stringExtra32);
                                                                            }
                                                                            dir2.setCookies(m4429322).setSecureUri(booleanExtra22);
                                                                            dir2.setUserAgent(downloader.f17725);
                                                                            dir2.setReferer(m4429222);
                                                                            dir2.setAdditionalHeaders(d43.m4459(treeMap5));
                                                                            dir2.setWifiOnly(d43.m4561(downloader.getApplicationContext(), false).m7937()).setUri(uri322).setRetry(d43.m4561(downloader.getApplicationContext(), false).m7943()).setMaxRetries(d43.m4561(downloader.getApplicationContext(), false).m7919()).setProxy(z).setThreadnum(d43.m4561(downloader.getApplicationContext(), false).m7903(), true).setDefaultLimits(downloader.getApplicationContext());
                                                                            if (z5) {
                                                                                Torrent torrent = new Torrent();
                                                                                torrent.setSequential(d43.m4567(downloader.getApplicationContext()).m7944());
                                                                                dir2.setDir(d43.m4505(downloader.getApplicationContext(), d43.m4567(downloader.getApplicationContext()).m7897(), 8, false));
                                                                                dir2.setTorrent(torrent);
                                                                            }
                                                                            downloader.m10706(dir2, new AtomicBoolean(true), m10702(treeMap3, dir2.getUri(), "extra_filename", "com.android.extra.filename", "filename", "song", BookmarksWriter.TITLE, "android.intent.extra.TEXT", "android.intent.extra.SUBJECT", "text"));
                                                                            return;
                                                                        }
                                                                        multiPostSocialMediaDownloadDialog = new MultiPostSocialMediaDownloadDialog(uri322, va3.TWITTER, z, downloader);
                                                                    }
                                                                    multiPostSocialMediaDownloadDialog.load(downloader);
                                                                    return;
                                                                }
                                                            }
                                                            if (d43.m4749(uri322)) {
                                                            }
                                                            m4754 = d43.m4754(uri322);
                                                            if (d43.m4574(uri322) != va3.MEGA_FOLDER) {
                                                            }
                                                            fc0 fc0Var22 = new fc0(downloader, uri322, z, downloader);
                                                            fc0Var22.m5341(m4754);
                                                            fc0Var22.m5342();
                                                            return;
                                                        }
                                                        downloader.finish();
                                                        return;
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                    }
                                                }
                                                downloader.f17725 = d43.m4429(charSequenceArr322);
                                                downloader.f17730 = intent.getBooleanExtra("hide_browser_option", downloader.f17730);
                                                downloader.f17724 = intent.getBooleanExtra("link_text_used_as_filename", false);
                                                String stringExtra322 = intent.getStringExtra("extra_filename");
                                                if (downloader.f17724) {
                                                }
                                                z = intent.getBooleanExtra("use_proxy", d43.m4561(downloader.getApplicationContext(), false).m7973());
                                                boolean booleanExtra222 = intent.getBooleanExtra("secure_uri", false);
                                                String stringExtra2222 = intent.getStringExtra("extra_audio_url");
                                                if (!m10698(intent)) {
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                z = true;
                                                z2 = z3;
                                                if (d43.m4567(downloader.getApplicationContext()).m7982(z)) {
                                                }
                                                if (!z2) {
                                                }
                                                d43.m4316(downloader.getApplicationContext(), e.getMessage());
                                                downloader.finish();
                                            }
                                            arrayList6 = arrayList5;
                                            String uri3222 = uri2.toString();
                                            List asList222 = Arrays.asList("headers", "header", "request", "android.media.intent.extra.HTTP_HEADERS", "extra_headers");
                                            String m10700422 = m10700(treeMap3, asList222, "extra_referer", "referer", "referrer");
                                            CharSequence charSequence1022 = (CharSequence) treeMap2.get("extra_referer");
                                            CharSequence charSequence2222 = (CharSequence) treeMap2.get("referrer");
                                            CharSequence charSequence3222 = (CharSequence) treeMap2.get("referer");
                                            CharSequence[] charSequenceArr422 = new CharSequence[4];
                                            charSequenceArr422[0] = m10700422;
                                            boolean z6222 = true;
                                            charSequenceArr422[1] = charSequence1022;
                                            charSequenceArr422[2] = charSequence2222;
                                            int i2222 = 3;
                                            charSequenceArr422[3] = charSequence3222;
                                            String m44292222 = d43.m4429(charSequenceArr422);
                                            String str9222 = str2;
                                            String m107002222 = m10700(treeMap3, asList222, str9222, "cookie", "cookies");
                                            CharSequence charSequence4222 = (CharSequence) treeMap2.get(str9222);
                                            CharSequence charSequence5222 = (CharSequence) treeMap2.get("cookie");
                                            CharSequence charSequence6222 = (CharSequence) treeMap2.get("cookies");
                                            CharSequence[] charSequenceArr2222 = new CharSequence[4];
                                            charSequenceArr2222[0] = m107002222;
                                            charSequenceArr2222[1] = charSequence4222;
                                            charSequenceArr2222[2] = charSequence5222;
                                            charSequenceArr2222[3] = charSequence6222;
                                            String m44293222 = d43.m4429(charSequenceArr2222);
                                            String m107003222 = m10700(treeMap3, asList222, "extra_useragent", "user-agent", "useragent");
                                            CharSequence charSequence7222 = (CharSequence) treeMap2.get("extra_useragent");
                                            CharSequence charSequence8222 = (CharSequence) treeMap2.get("user-agent");
                                            CharSequence charSequence9222 = (CharSequence) treeMap2.get("useragent");
                                            CharSequence[] charSequenceArr3222 = new CharSequence[4];
                                            charSequenceArr3222[0] = m107003222;
                                            z6222 = true;
                                            charSequenceArr3222[1] = charSequence7222;
                                            charSequenceArr3222[2] = charSequence8222;
                                            charSequenceArr3222[3] = charSequence9222;
                                            downloader = this;
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        downloader = this;
                                    }
                                }
                                return;
                            }
                        } catch (Exception e8) {
                            e = e8;
                            downloader = this;
                            z2 = false;
                            z = true;
                            if (d43.m4567(downloader.getApplicationContext()).m7982(z)) {
                            }
                            if (!z2) {
                            }
                            d43.m4316(downloader.getApplicationContext(), e.getMessage());
                            downloader.finish();
                        }
                    }
                    if (intent != null) {
                    }
                    return;
                } catch (Exception e9) {
                    e = e9;
                    downloader = this;
                }
                z3 = false;
            } else {
                try {
                    startActivity(new Intent(this, (Class<?>) MainActivity.class).addFlags(268566528));
                    return;
                } catch (Exception e10) {
                    e = e10;
                    downloader = this;
                    z = true;
                    z2 = false;
                }
            }
        } catch (Exception e11) {
            e = e11;
            downloader = this;
            z = true;
            z2 = false;
        }
        if (d43.m4567(downloader.getApplicationContext()).m7982(z)) {
            d43.m4535(downloader.getApplicationContext(), 200L);
        }
        if (!z2 || !d43.m4567(downloader.getApplicationContext()).f11011 || !d43.m4567(downloader.getApplicationContext()).f11378) {
            d43.m4316(downloader.getApplicationContext(), e.getMessage());
        }
        downloader.finish();
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m10708(Intent intent, Uri uri) {
        if (uri.equals(this.f17716)) {
            return;
        }
        this.f17716 = uri;
        ExecutorService executorService = this.f17719;
        if (executorService == null) {
            executorService = Executors.newSingleThreadExecutor();
            this.f17719 = executorService;
        }
        executorService.execute(new o7(this, uri, intent, 21));
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean m10709() {
        if (Build.VERSION.SDK_INT < 33 && ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            return false;
        }
        String m7897 = d43.m4567(getApplicationContext()).m7897();
        if (TextUtils.isEmpty(m7897)) {
            return false;
        }
        return new lx0(m7897).m7005();
    }
}
