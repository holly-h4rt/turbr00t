package acr.browser.lightning.utils;

import acr.browser.lightning.app.BrowserApp;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.util.AdblockerSettingsInfo;
import i.a52;
import i.ai;
import i.ay2;
import i.bk0;
import i.cp1;
import i.cz;
import i.d43;
import i.fp1;
import i.fy;
import i.g3;
import i.gy;
import i.h3;
import i.hm2;
import i.i3;
import i.j3;
import i.k3;
import i.lt1;
import i.mg0;
import i.mm;
import i.mz;
import i.om2;
import i.ox0;
import i.p7;
import i.rz0;
import i.t42;
import i.tj2;
import i.u02;
import i.xx2;
import i.z0;
import i.zj0;
import idm.internet.download.manager.adblocker.ManualFilterInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.inject.Inject;
import javax.inject.Singleton;

/* compiled from: RBMods */
@Singleton
/* loaded from: classes3.dex */
public class AdBlock implements IBadFilter {
    public static final String BLOCKED_DOMAINS_LIST_FILE_NAME = "hosts.txt";
    private static final String TAG = "1DMAdBlock";
    private final Delegate mDelegate;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.utils.AdBlock$1 */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends BroadcastReceiver {
        public AnonymousClass1() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                if (intent.getAction().equals("intent.action.ACTION_REFRESH_ADBLOCK")) {
                    AdBlock.this.mDelegate.reload(d43.f4112, true);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Delegate implements IBadFilter {
        private static volatile Delegate INSTANCE = null;
        private static final int MAX_PAGE_STATES_PER_TAB = 4;
        private static final int MAX_PAGE_STATE_TABS = 64;
        private int baseEngineLoadGeneration;
        private int completedBaseEngineLoadGeneration;
        private int completedManualEngineLoadGeneration;
        private long cosmeticEngineLoadVersion;
        private int manualEngineLoadGeneration;
        private final Set<Integer> badFilters = new HashSet();
        private final mg0 mBaseEngine = new mg0(this);
        private final mg0 mManualEngine = new mg0(this);
        private final hm2 mTempEngine = new hm2(this);
        private final ExecutorService manualFiltersExecutor = Executors.newSingleThreadExecutor();
        private final Object cosmeticEngineLoadLock = new Object();
        private final AtomicBoolean initializationStarted = new AtomicBoolean(false);
        private final LinkedHashMap<Integer, PageStateCache> pageStates = new LinkedHashMap<>(16, 0.75f, true);
        private final AtomicLong pageStateVersion = new AtomicLong();

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class PageState {
            final List<cp1> baseDocumentHideExceptions;
            final a52 documentRequest;
            final List<cp1> manualDocumentHideExceptions;
            final List<cp1> mergedDocumentHideExceptions;
            final String pageUrl;
            final lt1 switches;
            final long version;

            public PageState(String str, long j, a52 a52Var, lt1 lt1Var, List<cp1> list, List<cp1> list2) {
                this.pageUrl = str;
                this.version = j;
                this.documentRequest = a52Var;
                this.switches = lt1Var;
                this.manualDocumentHideExceptions = list;
                this.baseDocumentHideExceptions = list2;
                ArrayList arrayList = new ArrayList(list2.size() + list.size());
                this.mergedDocumentHideExceptions = arrayList;
                arrayList.addAll(list);
                arrayList.addAll(list2);
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class PageStateCache {
            private final LinkedHashMap<String, PageState> entries;

            private PageStateCache() {
                this.entries = new LinkedHashMap<>(4, 0.75f, true);
            }

            public /* synthetic */ PageStateCache(int i2) {
                this();
            }

            public synchronized void clear() {
                this.entries.clear();
            }

            public synchronized PageState get(String str, long j) {
                PageState pageState = this.entries.get(str);
                if (pageState == null || pageState.version == j) {
                    return pageState;
                }
                this.entries.remove(str);
                return null;
            }

            public synchronized void put(PageState pageState) {
                this.entries.put(pageState.pageUrl, pageState);
                while (this.entries.size() > 4) {
                    this.entries.remove(this.entries.keySet().iterator().next());
                }
            }
        }

        private Delegate() {
        }

        private static void addAll(List<cp1> list, List<cp1> list2) {
            if (list2 != null) {
                list.addAll(list2);
            }
        }

        public synchronized void addBadFilterToManualEngine(int i2) {
            try {
                this.badFilters.add(Integer.valueOf(i2));
            } catch (Throwable unused) {
            }
            invalidatePageSwitches();
        }

        public synchronized void addDomainToManualEngineHosts(String str) {
            mg0 mg0Var = this.mManualEngine;
            mg0Var.getClass();
            try {
                mg0Var.f9611.m5554(d43.m4432(str));
            } catch (Throwable unused) {
            }
        }

        public synchronized void addFilterToTempEngine(cp1 cp1Var) {
            hm2 hm2Var = this.mTempEngine;
            cp1Var.f3811 = zj0.f17346;
            hm2Var.m5869(cp1Var);
            invalidatePageSwitches();
        }

        private boolean beginInitialization() {
            return this.initializationStarted.compareAndSet(false, true);
        }

        public void clearPageState(int i2) {
            synchronized (this.pageStates) {
                this.pageStates.remove(Integer.valueOf(i2));
            }
        }

        private void completeBaseEngineLoad(int i2) {
            synchronized (this.cosmeticEngineLoadLock) {
                if (this.baseEngineLoadGeneration == i2) {
                    this.completedBaseEngineLoadGeneration = i2;
                }
            }
            invalidatePageSwitches();
            notifyIfCosmeticEnginesLoaded();
        }

        private void completeManualEngineLoad(int i2) {
            synchronized (this.cosmeticEngineLoadLock) {
                if (this.manualEngineLoadGeneration == i2) {
                    this.completedManualEngineLoadGeneration = i2;
                }
            }
            invalidatePageSwitches();
            notifyIfCosmeticEnginesLoaded();
        }

        public long getCompletedCosmeticEngineLoadVersion() {
            long j;
            synchronized (this.cosmeticEngineLoadLock) {
                j = (this.completedManualEngineLoadGeneration == this.manualEngineLoadGeneration && this.completedBaseEngineLoadGeneration == this.baseEngineLoadGeneration) ? this.cosmeticEngineLoadVersion : -1L;
            }
            return j;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
        
            r3 = false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public gy[] getCosmeticsFilters(int i2, String str, boolean z) {
            boolean z2;
            PageState pageState = getPageState(i2, str, true);
            if (pageState == null || (pageState.switches.f9146 & 1) != 0) {
                return new gy[0];
            }
            mg0 mg0Var = this.mManualEngine;
            List<cp1> list = pageState.manualDocumentHideExceptions;
            mg0Var.getClass();
            Iterator<cp1> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    mg0 mg0Var2 = this.mBaseEngine;
                    List<cp1> list2 = pageState.baseDocumentHideExceptions;
                    mg0Var2.getClass();
                    Iterator<cp1> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (it2.next().f3824) {
                        }
                    }
                    z2 = true;
                } else if (it.next().f3824) {
                    break;
                }
            }
            mm m7261 = this.mManualEngine.m7261(pageState.documentRequest);
            gy m7249 = this.mManualEngine.m7249(pageState.documentRequest, pageState.mergedDocumentHideExceptions, z2, z, this.mBaseEngine.m7261(pageState.documentRequest));
            gy m72492 = this.mBaseEngine.m7249(pageState.documentRequest, pageState.mergedDocumentHideExceptions, z2, z, m7261);
            return m7249 != null ? m72492 != null ? new gy[]{m72492, m7249} : new gy[]{m7249} : m72492 != null ? new gy[]{m72492} : new gy[0];
        }

        public static Delegate getInstance() {
            if (INSTANCE == null) {
                synchronized (Delegate.class) {
                    if (INSTANCE == null) {
                        INSTANCE = new Delegate();
                    }
                }
            }
            return INSTANCE;
        }

        private PageState getPageState(int i2, String str) {
            return getPageState(i2, str, false);
        }

        private PageState getPageState(int i2, String str, boolean z) {
            PageStateCache pageStateCache;
            boolean z2;
            RuntimeException runtimeException;
            if (!TextUtils.isEmpty(str)) {
                String withoutFragment = withoutFragment(str);
                if (!TextUtils.isEmpty(withoutFragment)) {
                    int i3 = 0;
                    while (i3 < 2) {
                        long j = this.pageStateVersion.get();
                        synchronized (this.pageStates) {
                            pageStateCache = this.pageStates.get(Integer.valueOf(i2));
                        }
                        PageState pageState = pageStateCache != null ? pageStateCache.get(withoutFragment, j) : null;
                        if (pageState != null) {
                            return pageState;
                        }
                        try {
                            int i4 = i3;
                            a52 m3332 = a52.m3332(i2, withoutFragment, withoutFragment, null, Boolean.TRUE, null, null, null, null, null, null, null, null);
                            ArrayList m7248 = this.mManualEngine.m7248(m3332);
                            ArrayList m72482 = this.mBaseEngine.m7248(m3332);
                            hm2 hm2Var = this.mTempEngine;
                            lt1 lt1Var = lt1.f9144;
                            Iterator it = hm2Var.m5867(hm2Var.f6755, m3332).iterator();
                            int i5 = 0;
                            cp1 cp1Var = null;
                            while (it.hasNext()) {
                                cp1 cp1Var2 = (cp1) it.next();
                                fp1 fp1Var = cp1Var2.f3812;
                                if (fp1Var != null && (fp1Var.f5705 & 16) != 0) {
                                    i5 |= 2;
                                    if (cp1Var == null) {
                                        cp1Var = cp1Var2;
                                    }
                                }
                                if (fp1Var != null && (fp1Var.f5705 & 8) != 0) {
                                    i5 |= 4;
                                }
                            }
                            if (i5 != 0) {
                                lt1Var = new lt1(i5, cp1Var);
                            }
                            PageState pageState2 = new PageState(withoutFragment, j, m3332, orNone(lt1Var).m6858(orNone(this.mManualEngine.m7246(m3332, false, m7248))).m6858(orNone(this.mBaseEngine.m7246(m3332, true, m72482))), m7248, m72482);
                            synchronized (this.pageStates) {
                                if (j == this.pageStateVersion.get()) {
                                    if (pageStateCache != null && this.pageStates.get(Integer.valueOf(i2)) == pageStateCache) {
                                        pageStateCache.put(pageState2);
                                    }
                                    return pageState2;
                                }
                            }
                            i3 = i4 + 1;
                        } finally {
                            if (z) {
                                if (z2) {
                                }
                            }
                        }
                    }
                }
            }
            return null;
        }

        public lt1 getPageSwitches(int i2, String str) {
            PageState pageState = getPageState(i2, str);
            return pageState != null ? pageState.switches : lt1.f9144;
        }

        public String[] getSharedCosmeticStylesheets() {
            mg0 mg0Var = this.mBaseEngine;
            fy fyVar = mg0Var.f9618;
            String str = "";
            String str2 = (!mg0Var.f9621.get() || fyVar == null) ? "" : fyVar.m5459().f7402;
            mg0 mg0Var2 = this.mManualEngine;
            fy fyVar2 = mg0Var2.f9618;
            if (mg0Var2.f9621.get() && fyVar2 != null) {
                str = fyVar2.m5459().f7402;
            }
            return new String[]{str2, str};
        }

        /* JADX WARN: Code restructure failed: missing block: B:155:0x01d0, code lost:
        
            if (r11 != false) goto L286;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String getUrlSkipTarget(int i2, String str, boolean z) {
            String str2;
            int i3;
            ArrayList m9952;
            String str3;
            String str4;
            ArrayList m99522;
            PageState pageState = getPageState(i2, str);
            if (pageState != null && (pageState.switches.f9146 & 1) == 0) {
                List<cp1> matchUrlSkips = matchUrlSkips(pageState.documentRequest);
                Pattern pattern = xx2.f16447;
                Iterator<cp1> it = matchUrlSkips.iterator();
                ArrayList arrayList = null;
                while (true) {
                    if (it.hasNext()) {
                        cp1 next = it.next();
                        if (next.m4038()) {
                            fp1 fp1Var = next.f3812;
                            String str5 = fp1Var != null ? fp1Var.f5702 : null;
                            if (str5 == null || str5.isEmpty()) {
                                break;
                            }
                            if (arrayList == null) {
                                arrayList = new ArrayList(2);
                            }
                            arrayList.add(str5);
                        }
                    } else {
                        for (cp1 cp1Var : matchUrlSkips) {
                            if (!cp1Var.m4038()) {
                                fp1 fp1Var2 = cp1Var.f3812;
                                String str6 = fp1Var2 != null ? fp1Var2.f5702 : null;
                                if (str6 != null && (arrayList == null || !arrayList.contains(str6))) {
                                    try {
                                        String[] split = str6.indexOf(32) != -1 ? str6.split(" +", -1) : new String[]{str6};
                                        int length = split.length;
                                        int i4 = 0;
                                        str2 = str;
                                        int i5 = 0;
                                        boolean z2 = false;
                                        while (true) {
                                            if (i5 < length) {
                                                String str7 = split[i5];
                                                if (str7.isEmpty()) {
                                                    break;
                                                }
                                                char charAt = str7.charAt(i4);
                                                if (charAt == '#' && str7.equals("#")) {
                                                    int indexOf = str2.indexOf(35);
                                                    if (indexOf != -1) {
                                                        str4 = str2.substring(indexOf + 1);
                                                    } else {
                                                        str2 = "";
                                                        i3 = i4;
                                                        i5++;
                                                        i4 = i3;
                                                    }
                                                } else if (charAt == '&') {
                                                    int m9954 = xx2.m9954(str7.substring(1)) - 1;
                                                    if (m9954 < 0 || (m99522 = xx2.m9952(str2)) == null || m9954 >= m99522.size()) {
                                                        break;
                                                    }
                                                    str4 = xx2.m9955(((String[]) m99522.get(m9954))[i4]);
                                                } else if (charAt == '+' && str7.equals("+https")) {
                                                    String replaceFirst = xx2.f16448.matcher(str2).replaceFirst("");
                                                    if (xx2.f16447.matcher(replaceFirst).find()) {
                                                        break;
                                                    }
                                                    str4 = "https://" + replaceFirst;
                                                } else {
                                                    if (charAt == '-') {
                                                        i3 = i4;
                                                        if (str7.equals("-base64")) {
                                                            str2 = xx2.m9956(str2);
                                                        } else if (str7.equals("-safebase64")) {
                                                            str2 = xx2.m9956(str2.replace('-', '+').replace('_', '/'));
                                                        } else if (str7.equals("-uricomponent")) {
                                                            str2 = xx2.m9955(str2);
                                                        } else if (str7.equals("-blocked")) {
                                                            z2 = true;
                                                        }
                                                        i5++;
                                                        i4 = i3;
                                                    } else {
                                                        i3 = i4;
                                                    }
                                                    if (charAt == '/') {
                                                        Matcher matcher = Pattern.compile(str7.substring(1, str7.length() - 1)).matcher(str2);
                                                        if (!matcher.find() || matcher.groupCount() < 1 || (str2 = matcher.group(1)) == null) {
                                                            break;
                                                        }
                                                    } else {
                                                        if (charAt != '?' || (m9952 = xx2.m9952(str2)) == null) {
                                                            break;
                                                        }
                                                        String substring = str7.substring(1);
                                                        Iterator it2 = m9952.iterator();
                                                        while (true) {
                                                            if (!it2.hasNext()) {
                                                                str3 = null;
                                                                break;
                                                            }
                                                            String[] strArr = (String[]) it2.next();
                                                            if (strArr[i3].equals(substring)) {
                                                                str3 = strArr[1];
                                                                break;
                                                            }
                                                        }
                                                        if (str3 == null) {
                                                            break;
                                                        }
                                                        if (str3.indexOf(32) != -1) {
                                                            str3 = str3.replace(" ", "%20");
                                                        }
                                                        str2 = str3;
                                                    }
                                                    i5++;
                                                    i4 = i3;
                                                }
                                                str2 = str4;
                                                i3 = i4;
                                                i5++;
                                                i4 = i3;
                                            } else if (xx2.m9953(str2)) {
                                                if (z) {
                                                }
                                            }
                                        }
                                    } catch (RuntimeException | StackOverflowError unused) {
                                    }
                                    str2 = null;
                                    if (str2 != null && !str2.equals(str)) {
                                        return str2;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return null;
        }

        private void invalidatePageSwitches() {
            synchronized (this.pageStates) {
                this.pageStateVersion.incrementAndGet();
                Iterator<PageStateCache> it = this.pageStates.values().iterator();
                while (it.hasNext()) {
                    it.next().clear();
                }
            }
        }

        public boolean isCosmeticEngineLoadVersionCurrent(long j) {
            boolean z;
            synchronized (this.cosmeticEngineLoadLock) {
                z = j == this.cosmeticEngineLoadVersion && this.completedManualEngineLoadGeneration == this.manualEngineLoadGeneration && this.completedBaseEngineLoadGeneration == this.baseEngineLoadGeneration;
            }
            return z;
        }

        public boolean isWebSocketFilter() {
            if (!this.mBaseEngine.f9609 && !this.mManualEngine.f9609) {
                if (!this.mTempEngine.f6752) {
                    return false;
                }
            }
            return true;
        }

        public static /* synthetic */ boolean lambda$loadEngine$0() {
            return false;
        }

        public /* synthetic */ void lambda$loadEngine$1(Context context, int i2) {
            try {
                this.mTempEngine.m5868();
                this.mManualEngine.m7247();
                this.mManualEngine.m7256();
                loadBadFilters();
                this.mManualEngine.O(context, new z0(15));
            } finally {
                try {
                } finally {
                }
            }
        }

        public /* synthetic */ void lambda$loadEngine$2(Context context, boolean z, int i2) {
            try {
                this.mBaseEngine.m7247();
            } finally {
                if (!z) {
                    try {
                    } finally {
                    }
                }
            }
            if (!mg0.m7240(context)) {
                throw new Exception("Need to reparse filter lists");
            }
            mg0.m7230(context, this.mBaseEngine, !z);
        }

        public /* synthetic */ void lambda$refreshBadFilters$6() {
            try {
                loadBadFilters();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        public static /* synthetic */ boolean lambda$refreshManualFilters$3() {
            return false;
        }

        public void lambda$refreshManualFilters$4(int i2) {
            try {
                this.mTempEngine.m5868();
                this.mManualEngine.m7247();
                this.mManualEngine.O(d43.f4112, new z0(16));
            } finally {
                try {
                } finally {
                }
            }
        }

        public /* synthetic */ void lambda$refreshWhitelist$5() {
            try {
                this.mManualEngine.m7256();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        public void loadBadFilters() {
            try {
                HashSet m10379 = rz0.m8972(d43.f4112).m10379();
                this.badFilters.clear();
                this.badFilters.addAll(m10379);
                zj0.m10374(rz0.m8972(d43.f4112).getReadableDatabase());
            } catch (Throwable unused) {
            }
            invalidatePageSwitches();
        }

        private void loadEngine(Context context, boolean z, boolean z2) {
            int i2;
            int i3;
            synchronized (this.cosmeticEngineLoadLock) {
                i2 = this.manualEngineLoadGeneration + 1;
                this.manualEngineLoadGeneration = i2;
                i3 = this.baseEngineLoadGeneration + 1;
                this.baseEngineLoadGeneration = i3;
                this.cosmeticEngineLoadVersion++;
            }
            j3 j3Var = new j3(this, context, i2, 0);
            if (z) {
                p7.m8078().m8100().execute(j3Var);
            } else {
                j3Var.run();
            }
            k3 k3Var = new k3(this, context, z2, i3);
            if (z) {
                p7.m8078().m8100().execute(k3Var);
            } else {
                k3Var.run();
            }
        }

        public ai matchNetwork(a52 a52Var) {
            return matchNetwork(a52Var, false);
        }

        public ai matchNetwork(a52 a52Var, boolean z) {
            ArrayList arrayList;
            boolean z2;
            ArrayList arrayList2;
            boolean z3;
            ai m7254;
            a52 a52Var2 = a52Var;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = z ? new ArrayList() : null;
            ai aiVar = null;
            ai aiVar2 = null;
            int i2 = 0;
            for (int i3 = 0; i3 < 3; i3++) {
                boolean z4 = z && aiVar == null;
                if (i3 == 0) {
                    hm2 hm2Var = this.mTempEngine;
                    aiVar2 = z ? hm2Var.m5865(a52Var2, arrayList3, arrayList4, z4) : hm2Var.m5865(a52Var2, arrayList3, null, false);
                    arrayList = arrayList4;
                    z2 = z4;
                } else if (i3 == 1) {
                    mg0 mg0Var = this.mManualEngine;
                    if (z) {
                        m7254 = mg0Var.m7254(a52Var2, true, arrayList3, arrayList4, z4);
                        arrayList = arrayList4;
                        z2 = z4;
                    } else {
                        arrayList = arrayList4;
                        z2 = z4;
                        m7254 = mg0Var.m7254(a52Var, true, arrayList3, null, false);
                    }
                    HashMap hashMap = d43.O;
                    if (m7254 != null) {
                        aiVar2 = m7254;
                    }
                    a52Var2 = a52Var;
                } else {
                    arrayList = arrayList4;
                    z2 = z4;
                    mg0 mg0Var2 = this.mBaseEngine;
                    if (z) {
                        arrayList2 = arrayList;
                        z3 = z2;
                    } else {
                        arrayList2 = null;
                        z3 = false;
                    }
                    a52Var2 = a52Var;
                    aiVar2 = mg0Var2.m7254(a52Var2, false, arrayList3, arrayList2, z3);
                }
                i2++;
                if (aiVar2 != null) {
                    if (z2 && (aiVar2.f2733 != null || aiVar2.f2734 != null)) {
                        if (!aiVar2.m3483()) {
                            arrayList4 = null;
                            aiVar = aiVar2;
                            if (!aiVar2.f2738 || aiVar2.m3485()) {
                                break;
                                break;
                            }
                        } else {
                            aiVar = aiVar2;
                        }
                    }
                    arrayList4 = arrayList;
                    if (!aiVar2.f2738) {
                        break;
                    }
                } else {
                    arrayList4 = arrayList;
                }
            }
            if (aiVar2 != null && aiVar2.f2738 && !aiVar2.m3485()) {
                if (i2 < 2) {
                    arrayList3.addAll(this.mManualEngine.m7259(a52Var2));
                }
                if (i2 < 3) {
                    arrayList3.addAll(this.mBaseEngine.m7259(a52Var2));
                }
                cp1 cp1Var = aiVar2.f2739;
                if (cp1Var != null && i.e.m4993(cp1Var.f3823, 1048576) && cp1Var.m4049()) {
                    arrayList3.add(cp1Var);
                }
                String[] strArr = mg0.f9606;
                if (aiVar2.f2738 && !aiVar2.m3485()) {
                    cp1 cp1Var2 = (cp1) mg0.m7227(arrayList3, false).f17018;
                    if (cp1Var2 != null) {
                        aiVar2.f2739 = cp1Var2;
                        aiVar2.f2736 = false;
                    } else {
                        cp1 cp1Var3 = aiVar2.f2739;
                        if (cp1Var3 != null && cp1Var3.m4049()) {
                            aiVar2.f2736 = true;
                        }
                    }
                }
            } else if ((aiVar2 == null || !aiVar2.m3485()) && aiVar != null && aiVar.m3483()) {
                if (aiVar2 == null) {
                    aiVar2 = new ai();
                }
                cp1 cp1Var4 = aiVar.f2733;
                aiVar2.f2733 = cp1Var4;
                aiVar2.f2734 = aiVar.f2734;
                aiVar2.f2729 = aiVar.f2729;
                if (i.e.m4993(cp1Var4.f3823, 1048576) && cp1Var4.m4049()) {
                    arrayList4.add(cp1Var4);
                }
                String[] strArr2 = mg0.f9606;
                if (aiVar2.m3483()) {
                    cp1 cp1Var5 = (cp1) mg0.m7227(arrayList4, false).f17018;
                    if (cp1Var5 != null) {
                        aiVar2.f2733 = cp1Var5;
                        aiVar2.f2729 = false;
                    } else if (aiVar2.f2733.m4049()) {
                        aiVar2.f2729 = true;
                    }
                }
            }
            return aiVar2;
        }

        public ai matchPopup(a52 a52Var) {
            hm2 hm2Var = this.mTempEngine;
            hm2Var.getClass();
            ai aiVar = new ai();
            cp1 m5870 = hm2Var.m5870(hm2Var.f6756, a52Var);
            aiVar.f2739 = m5870;
            if (m5870 == null) {
                aiVar.f2739 = hm2Var.m5870(hm2Var.f6749, a52Var);
                aiVar.f2737 = hm2Var.m5870(hm2Var.f6754, a52Var);
            }
            boolean z = aiVar.f2737 == null && aiVar.f2739 != null;
            aiVar.f2738 = z;
            if (!z && !aiVar.m3485()) {
                ai m7255 = this.mManualEngine.m7255(a52Var, true);
                HashMap hashMap = d43.O;
                if (m7255 != null) {
                    aiVar = m7255;
                }
            }
            return (aiVar.f2738 || aiVar.m3485()) ? aiVar : this.mBaseEngine.m7255(a52Var, false);
        }

        private List<cp1> matchUrlSkips(a52 a52Var) {
            ArrayList m5867;
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3 = new ArrayList();
            hm2 hm2Var = this.mTempEngine;
            if (a52Var == null) {
                hm2Var.getClass();
                m5867 = new ArrayList(0);
            } else {
                m5867 = hm2Var.m5867(hm2Var.f6750, a52Var);
                Pattern pattern = xx2.f16447;
                if (m5867.size() > 1) {
                    Collections.sort(m5867, new t42(5));
                }
            }
            addAll(arrayList3, m5867);
            mg0 mg0Var = this.mManualEngine;
            p7 p7Var = mg0Var.f9617;
            if (a52Var == null || p7Var == null || !mg0Var.f9622.get()) {
                arrayList = new ArrayList(0);
            } else {
                arrayList = p7Var.m8097(a52Var);
                Pattern pattern2 = xx2.f16447;
                if (arrayList.size() > 1) {
                    Collections.sort(arrayList, new t42(5));
                }
            }
            addAll(arrayList3, arrayList);
            mg0 mg0Var2 = this.mBaseEngine;
            p7 p7Var2 = mg0Var2.f9617;
            if (a52Var == null || p7Var2 == null || !mg0Var2.f9622.get()) {
                arrayList2 = new ArrayList(0);
            } else {
                arrayList2 = p7Var2.m8097(a52Var);
                Pattern pattern3 = xx2.f16447;
                if (arrayList2.size() > 1) {
                    Collections.sort(arrayList2, new t42(5));
                }
            }
            addAll(arrayList3, arrayList2);
            return arrayList3;
        }

        private void notifyIfCosmeticEnginesLoaded() {
            if (getCompletedCosmeticEngineLoadVersion() >= 0) {
                rz0.m9086(d43.f4112, new CosmeticEnginesLoadedEvent());
            }
        }

        private static lt1 orNone(lt1 lt1Var) {
            return lt1Var == null ? lt1.f9144 : lt1Var;
        }

        public void refreshBadFilters() {
            try {
                this.manualFiltersExecutor.execute(new i3(this, 0));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        public void refreshManualFilters() {
            int i2;
            synchronized (this.cosmeticEngineLoadLock) {
                i2 = this.manualEngineLoadGeneration + 1;
                this.manualEngineLoadGeneration = i2;
                this.cosmeticEngineLoadVersion++;
            }
            try {
                this.manualFiltersExecutor.execute(new h3(i2, 0, this));
            } catch (Throwable th) {
                completeManualEngineLoad(i2);
                th.printStackTrace();
            }
        }

        public void refreshWhitelist() {
            try {
                this.manualFiltersExecutor.execute(new i3(this, 1));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        public void registerPageState(int i2) {
            synchronized (this.pageStates) {
                if (this.pageStates.get(Integer.valueOf(i2)) == null) {
                    this.pageStates.put(Integer.valueOf(i2), new PageStateCache(0));
                    if (this.pageStates.size() > 64) {
                        LinkedHashMap<Integer, PageStateCache> linkedHashMap = this.pageStates;
                        linkedHashMap.remove(linkedHashMap.keySet().iterator().next());
                    }
                }
            }
        }

        public void reload(Context context, boolean z) {
            loadEngine(context, z, !beginInitialization());
        }

        public synchronized void removeDomainFromManualEngineHosts(Context context, zj0 zj0Var, int i2, String str) {
            if (!TextUtils.isEmpty(str)) {
                zj0Var.m10377(Collections.singletonList(new ManualFilterInfo(i2, str)));
                mz m7342 = mz.m7342(context);
                HostSource hostSource = new HostSource(0, str, false);
                ((cz) ((om2) m7342.f9939).f10826).getWritableDatabase().execSQL("delete from host_whitelist where _id = ? or host = ?", new Object[]{Integer.valueOf(hostSource.getId()), hostSource.getUrl()});
                mg0 mg0Var = this.mManualEngine;
                mg0Var.getClass();
                try {
                    mg0Var.f9623.remove(Integer.valueOf(i2));
                } catch (Throwable unused) {
                }
            }
        }

        private static String withoutFragment(String str) {
            int indexOf = str.indexOf(35);
            return indexOf >= 0 ? str.substring(0, indexOf) : str;
        }

        public void initialize(Context context, boolean z) {
            if (beginInitialization()) {
                try {
                    loadEngine(context, z, false);
                } catch (Throwable unused) {
                    this.initializationStarted.set(false);
                }
            }
        }

        @Override // acr.browser.lightning.utils.IBadFilter
        public boolean isBadFilter(int i2) {
            try {
                return this.badFilters.contains(Integer.valueOf(i2));
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface ResourceTypeHintWaiter {
        u02 awaitHint();
    }

    @Inject
    public AdBlock(Context context) {
        Delegate delegate = Delegate.getInstance();
        this.mDelegate = delegate;
        try {
            delegate.initialize(context, true);
        } catch (RuntimeException unused) {
        }
        BrowserApp.getAppComponent().inject(this);
        try {
            BrowserApp.getBus(context).m7682(this);
        } catch (Throwable unused2) {
        }
        try {
            d43.m4734(context.getApplicationContext(), new BroadcastReceiver() { // from class: acr.browser.lightning.utils.AdBlock.1
                public AnonymousClass1() {
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    try {
                        if (intent.getAction().equals("intent.action.ACTION_REFRESH_ADBLOCK")) {
                            AdBlock.this.mDelegate.reload(d43.f4112, true);
                        }
                    } catch (Throwable unused3) {
                    }
                }
            }, new IntentFilter("intent.action.ACTION_REFRESH_ADBLOCK"));
        } catch (Throwable unused3) {
        }
    }

    private ai applyPageSwitches(int i2, String str, a52 a52Var) {
        lt1 pageSwitches = this.mDelegate.getPageSwitches(i2, str);
        int i3 = pageSwitches.f9146;
        if ((i3 & 3) == 0) {
            a52Var.f2526 = (i3 & 4) != 0;
            return null;
        }
        ai aiVar = new ai();
        aiVar.f2737 = pageSwitches.f9145;
        aiVar.f2730 = true;
        aiVar.f2731 = a52Var;
        return aiVar;
    }

    private ai getAdblockResponseFromEngine(a52 a52Var) {
        return this.mDelegate.matchNetwork(a52Var);
    }

    private static Boolean getWebsiteBooleanOverride(int i2) {
        if (i2 == 1) {
            return Boolean.TRUE;
        }
        if (i2 == 0) {
            return Boolean.FALSE;
        }
        return null;
    }

    private static boolean hasKnownOtherDestination(Map<String, String> map) {
        if (map == null) {
            return false;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if ("Sec-Fetch-Dest".equalsIgnoreCase(entry.getKey()) && entry.getValue() != null) {
                String trim = entry.getValue().trim();
                return "empty".equalsIgnoreCase(trim) || "json".equalsIgnoreCase(trim) || "text".equalsIgnoreCase(trim) || "webidentity".equalsIgnoreCase(trim);
            }
        }
        return false;
    }

    public static void lambda$addContextMenuDisable$2(String str) {
        try {
            String m4508 = d43.m4508(str);
            if (d43.m4749(m4508)) {
                return;
            }
            WebsiteSettingsInfo m4679 = d43.m4679(str, true);
            if (m4679 == null) {
                m4679 = new WebsiteSettingsInfo();
                m4679.setDomain(m4508);
            }
            m4679.setForceEnableContextMenu(1);
            d43.m4216(m4679);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void lambda$addWhiteList$0(String str) {
        try {
            String m4508 = d43.m4508(str);
            if (d43.m4749(m4508)) {
                return;
            }
            WebsiteSettingsInfo m4679 = d43.m4679(str, true);
            if (m4679 == null) {
                m4679 = new WebsiteSettingsInfo();
                m4679.setDomain(m4508);
            }
            m4679.setAdblock(0);
            d43.m4216(m4679);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void lambda$removeContextMenuDisable$3(String str) {
        WebsiteSettingsInfo m4679;
        try {
            if (d43.m4749(d43.m4508(str)) || (m4679 = d43.m4679(str, true)) == null) {
                return;
            }
            m4679.setForceEnableContextMenu(0);
            d43.m4216(m4679);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void lambda$removeWhiteList$1(String str) {
        WebsiteSettingsInfo m4679;
        try {
            if (d43.m4749(d43.m4508(str)) || (m4679 = d43.m4679(str, true)) == null) {
                return;
            }
            m4679.setAdblock(-1);
            d43.m4216(m4679);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void addBadFilterToManualEngine(int i2) {
        this.mDelegate.addBadFilterToManualEngine(i2);
    }

    public void addContextMenuDisable(Context context, String str) {
        p7.m8078().m8122(new g3(str, 3));
    }

    public void addDomainToManualEngineHosts(String str) {
        this.mDelegate.addDomainToManualEngineHosts(str);
    }

    public void addFilterToTempEngine(cp1 cp1Var) {
        this.mDelegate.addFilterToTempEngine(cp1Var);
    }

    public void addWhiteList(Context context, String str) {
        p7.m8078().m8122(new g3(str, 1));
    }

    public void clearPageState(int i2) {
        this.mDelegate.clearPageState(i2);
    }

    public ai getAjaxResponse(boolean z, int i2, String str, String str2, boolean z2) {
        return getAjaxResponse(z, i2, str, str2, z2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0106 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ai getAjaxResponse(boolean z, int i2, String str, String str2, boolean z2, String str3) {
        a52 a52Var;
        ai aiVar;
        String upperCase;
        int i3;
        Throwable th = null;
        try {
            a52Var = a52.m3332(i2, str, str2, null, null, null, Boolean.TRUE, null, null, null, null, null, null);
        } catch (Throwable th2) {
            th = th2;
            a52Var = null;
        }
        try {
            if (str3 != null) {
                try {
                    upperCase = str3.toUpperCase(Locale.ROOT);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!d43.m4749(str2)) {
                    }
                    aiVar = new ai();
                    aiVar.f2731 = a52Var;
                    return aiVar;
                }
                if (upperCase != null) {
                    i3 = 1;
                    char c = 65535;
                    switch (upperCase.hashCode()) {
                        case -1335458389:
                            if (upperCase.equals("delete")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -1249474914:
                            if (upperCase.equals("options")) {
                                c = 1;
                                break;
                            }
                            break;
                        case -531492226:
                            if (upperCase.equals("OPTIONS")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 70454:
                            if (upperCase.equals("GET")) {
                                c = 3;
                                break;
                            }
                            break;
                        case 79599:
                            if (upperCase.equals("PUT")) {
                                c = 4;
                                break;
                            }
                            break;
                        case 102230:
                            if (upperCase.equals("get")) {
                                c = 5;
                                break;
                            }
                            break;
                        case 111375:
                            if (upperCase.equals("put")) {
                                c = 6;
                                break;
                            }
                            break;
                        case 2213344:
                            if (upperCase.equals("HEAD")) {
                                c = 7;
                                break;
                            }
                            break;
                        case 2461856:
                            if (upperCase.equals("POST")) {
                                c = '\b';
                                break;
                            }
                            break;
                        case 3198432:
                            if (upperCase.equals("head")) {
                                c = '\t';
                                break;
                            }
                            break;
                        case 3446944:
                            if (upperCase.equals("post")) {
                                c = '\n';
                                break;
                            }
                            break;
                        case 75900968:
                            if (upperCase.equals("PATCH")) {
                                c = 11;
                                break;
                            }
                            break;
                        case 106438728:
                            if (upperCase.equals("patch")) {
                                c = '\f';
                                break;
                            }
                            break;
                        case 951351530:
                            if (upperCase.equals("connect")) {
                                c = '\r';
                                break;
                            }
                            break;
                        case 1669334218:
                            if (upperCase.equals("CONNECT")) {
                                c = 14;
                                break;
                            }
                            break;
                        case 2012838315:
                            if (upperCase.equals("DELETE")) {
                                c = 15;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                        case 15:
                            i3 = 2;
                            break;
                        case 1:
                        case 2:
                            i3 = 16;
                            break;
                        case 3:
                        case 5:
                            i3 = 4;
                            break;
                        case 4:
                        case 6:
                            i3 = 128;
                            break;
                        case 7:
                        case '\t':
                            i3 = 8;
                            break;
                        case '\b':
                        case '\n':
                            i3 = 64;
                            break;
                        case 11:
                        case '\f':
                            i3 = 32;
                            break;
                    }
                    a52Var.f2525 = i3;
                    if (!d43.m4749(str2) || !z2) {
                        aiVar = new ai();
                    } else {
                        if (a52Var == null) {
                            throw th;
                        }
                        ai applyPageSwitches = applyPageSwitches(i2, str, a52Var);
                        if (applyPageSwitches != null) {
                            return applyPageSwitches;
                        }
                        aiVar = getAdblockResponseFromEngine(a52Var);
                        if (aiVar == null) {
                            return aiVar;
                        }
                    }
                    aiVar.f2731 = a52Var;
                    return aiVar;
                }
            }
            if (!d43.m4749(str2)) {
            }
            aiVar = new ai();
            aiVar.f2731 = a52Var;
            return aiVar;
        } catch (Throwable unused) {
            ai aiVar2 = new ai(0);
            aiVar2.f2731 = a52Var;
            return aiVar2;
        }
        i3 = 0;
        a52Var.f2525 = i3;
    }

    public long getCompletedCosmeticEngineLoadVersion() {
        return this.mDelegate.getCompletedCosmeticEngineLoadVersion();
    }

    public gy[] getCosmeticsFilters(int i2, String str) {
        ox0 ox0Var;
        ox0 ox0Var2;
        AdblockerSettingsInfo adblockerSettingsInfo;
        if (ay2.m3571(str)) {
            return new gy[0];
        }
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        Boolean websiteBooleanOverride = m4679 != null ? getWebsiteBooleanOverride(m4679.getAdblock()) : null;
        if (websiteBooleanOverride == null) {
            ox0 m4567 = d43.m4567(d43.f4112);
            ox0Var = m4567;
            websiteBooleanOverride = Boolean.valueOf(m4567.f11217);
        } else {
            ox0Var = null;
        }
        if (!websiteBooleanOverride.booleanValue()) {
            return new gy[0];
        }
        Boolean websiteBooleanOverride2 = m4679 != null ? getWebsiteBooleanOverride(m4679.getCosmeticFiltersEnabled()) : null;
        if (websiteBooleanOverride2 == null) {
            if (ox0Var == null) {
                ox0Var = d43.m4567(d43.f4112);
            }
            AdblockerSettingsInfo m7847 = ox0Var.m7847();
            ox0 ox0Var3 = ox0Var;
            adblockerSettingsInfo = m7847;
            websiteBooleanOverride2 = Boolean.valueOf(m7847.isUseCosmeticFilters());
            ox0Var2 = ox0Var3;
        } else {
            ox0Var2 = ox0Var;
            adblockerSettingsInfo = null;
        }
        if (!websiteBooleanOverride2.booleanValue()) {
            return new gy[0];
        }
        Boolean websiteBooleanOverride3 = m4679 != null ? getWebsiteBooleanOverride(m4679.getGenericCosmeticFiltersEnabled()) : null;
        if (websiteBooleanOverride3 == null) {
            if (ox0Var2 == null) {
                ox0Var2 = d43.m4567(d43.f4112);
            }
            if (adblockerSettingsInfo == null) {
                adblockerSettingsInfo = ox0Var2.m7847();
            }
            websiteBooleanOverride3 = Boolean.valueOf(adblockerSettingsInfo.isUseGenericCosmeticFilters());
        }
        try {
            return this.mDelegate.getCosmeticsFilters(i2, str, websiteBooleanOverride3.booleanValue());
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public ai getDownloadResponse(boolean z, int i2, String str, String str2, boolean z2) {
        ai aiVar;
        a52 a52Var = null;
        try {
            a52Var = a52.m3332(i2, str, str2, null, null, null, null, null, null, Boolean.TRUE, null, null, null);
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (d43.m4749(str2) || !z2) {
                aiVar = new ai();
            } else {
                if (a52Var == null) {
                    throw th;
                }
                ai applyPageSwitches = applyPageSwitches(i2, str, a52Var);
                if (applyPageSwitches != null) {
                    return applyPageSwitches;
                }
                aiVar = getAdblockResponseFromEngine(a52Var);
                if (aiVar == null) {
                    return aiVar;
                }
            }
            aiVar.f2731 = a52Var;
            return aiVar;
        } catch (Throwable unused) {
            ai aiVar2 = new ai(0);
            aiVar2.f2731 = a52Var;
            return aiVar2;
        }
    }

    public ai getLoadUrlResponse(boolean z, int i2, String str, String str2, boolean z2) {
        ai aiVar;
        a52 a52Var = null;
        try {
            a52Var = a52.m3332(i2, str, str2, null, null, null, null, null, null, null, null, Boolean.TRUE, null);
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (d43.m4749(str2) || !z2) {
                aiVar = new ai();
            } else {
                if (a52Var == null) {
                    throw th;
                }
                ai applyPageSwitches = applyPageSwitches(i2, str, a52Var);
                if (applyPageSwitches != null) {
                    return applyPageSwitches;
                }
                aiVar = getAdblockResponseFromEngine(a52Var);
                if (aiVar == null) {
                    return aiVar;
                }
            }
            aiVar.f2731 = a52Var;
            return aiVar;
        } catch (Throwable unused) {
            ai aiVar2 = new ai(0);
            aiVar2.f2731 = a52Var;
            return aiVar2;
        }
    }

    public ai getNetworkResponse(boolean z, int i2, String str, String str2, boolean z2, Map<String, String> map, Boolean bool, Boolean bool2, Boolean bool3) {
        return getNetworkResponse(z, i2, str, str2, z2, isBlockAd(str), map, bool, bool2, bool3);
    }

    public ai getNetworkResponse(boolean z, int i2, String str, String str2, boolean z2, boolean z3, Map<String, String> map, Boolean bool, Boolean bool2, Boolean bool3) {
        return getNetworkResponse(z, i2, str, str2, z2, z3, map, bool, bool2, bool3, null);
    }

    public ai getNetworkResponse(boolean z, int i2, String str, String str2, boolean z2, boolean z3, Map<String, String> map, Boolean bool, Boolean bool2, Boolean bool3, String str3) {
        return getNetworkResponse(z, i2, str, str2, z2, z3, map, bool, bool2, bool3, str3, null);
    }

    public ai getNetworkResponse(boolean z, int i2, String str, String str2, boolean z2, boolean z3, Map<String, String> map, Boolean bool, Boolean bool2, Boolean bool3, String str3, u02 u02Var) {
        return getNetworkResponse(z, i2, str, str2, z2, z3, map, bool, bool2, bool3, str3, u02Var, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0111 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ai getNetworkResponse(boolean z, int i2, String str, String str2, boolean z2, boolean z3, Map<String, String> map, Boolean bool, Boolean bool2, Boolean bool3, String str3, u02 u02Var, ResourceTypeHintWaiter resourceTypeHintWaiter) {
        a52 a52Var;
        ai aiVar;
        String upperCase;
        char c;
        int i3;
        Throwable th = null;
        try {
            a52Var = a52.m3332(i2, str, str2, map, bool, bool2, bool3, null, null, null, null, null, u02Var);
        } catch (Throwable th2) {
            th = th2;
            a52Var = null;
        }
        try {
            if (str3 != null) {
                try {
                    upperCase = str3.toUpperCase(Locale.ROOT);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!d43.m4749(str2)) {
                    }
                    aiVar = new ai();
                    aiVar.f2731 = a52Var;
                    return aiVar;
                }
                if (upperCase != null) {
                    switch (upperCase.hashCode()) {
                        case -1335458389:
                            if (upperCase.equals("delete")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1249474914:
                            if (upperCase.equals("options")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case -531492226:
                            if (upperCase.equals("OPTIONS")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 70454:
                            if (upperCase.equals("GET")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case 79599:
                            if (upperCase.equals("PUT")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 102230:
                            if (upperCase.equals("get")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case 111375:
                            if (upperCase.equals("put")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case 2213344:
                            if (upperCase.equals("HEAD")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case 2461856:
                            if (upperCase.equals("POST")) {
                                c = '\b';
                                break;
                            }
                            c = 65535;
                            break;
                        case 3198432:
                            if (upperCase.equals("head")) {
                                c = '\t';
                                break;
                            }
                            c = 65535;
                            break;
                        case 3446944:
                            if (upperCase.equals("post")) {
                                c = '\n';
                                break;
                            }
                            c = 65535;
                            break;
                        case 75900968:
                            if (upperCase.equals("PATCH")) {
                                c = 11;
                                break;
                            }
                            c = 65535;
                            break;
                        case 106438728:
                            if (upperCase.equals("patch")) {
                                c = '\f';
                                break;
                            }
                            c = 65535;
                            break;
                        case 951351530:
                            if (upperCase.equals("connect")) {
                                c = '\r';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1669334218:
                            if (upperCase.equals("CONNECT")) {
                                c = 14;
                                break;
                            }
                            c = 65535;
                            break;
                        case 2012838315:
                            if (upperCase.equals("DELETE")) {
                                c = 15;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                        case 15:
                            i3 = 2;
                            break;
                        case 1:
                        case 2:
                            i3 = 16;
                            break;
                        case 3:
                        case 5:
                            i3 = 4;
                            break;
                        case 4:
                        case 6:
                            i3 = 128;
                            break;
                        case 7:
                        case '\t':
                            i3 = 8;
                            break;
                        case '\b':
                        case '\n':
                            i3 = 64;
                            break;
                        case 11:
                        case '\f':
                            i3 = 32;
                            break;
                        case '\r':
                        case 14:
                            i3 = 1;
                            break;
                    }
                    a52Var.f2525 = i3;
                    if (!d43.m4749(str2) || (!z2 && !z3)) {
                        aiVar = new ai();
                    } else if (d43.m4749(d43.m4508(str2))) {
                        aiVar = new ai();
                    } else {
                        if (a52Var == null) {
                            throw th;
                        }
                        ai applyPageSwitches = applyPageSwitches(i2, str, a52Var);
                        if (applyPageSwitches != null) {
                            return applyPageSwitches;
                        }
                        boolean z4 = resourceTypeHintWaiter != null && a52Var.f2541 == u02.other && !hasKnownOtherDestination(map) && (a52Var.f2540 || a52Var.f2542);
                        ai matchNetwork = this.mDelegate.matchNetwork(a52Var, z4);
                        if (z4 && matchNetwork != null && !matchNetwork.f2738 && !matchNetwork.m3485() && matchNetwork.m3483()) {
                            u02 awaitHint = resourceTypeHintWaiter.awaitHint();
                            u02 u02Var2 = u02.script;
                            if (awaitHint == u02Var2) {
                                a52Var = a52Var.m3334(u02Var2);
                                matchNetwork.f2739 = matchNetwork.f2733;
                                matchNetwork.f2737 = matchNetwork.f2734;
                                matchNetwork.f2738 = matchNetwork.m3483();
                                matchNetwork.f2732 = bk0.NETWORK;
                                matchNetwork.f2736 = matchNetwork.f2729;
                            } else {
                                u02 u02Var3 = u02.stylesheet;
                                if (awaitHint == u02Var3) {
                                    a52Var = a52Var.m3334(u02Var3);
                                    aiVar = getAdblockResponseFromEngine(a52Var);
                                    if (aiVar != null) {
                                        return aiVar;
                                    }
                                }
                            }
                        }
                        aiVar = matchNetwork;
                        if (aiVar != null) {
                        }
                    }
                    aiVar.f2731 = a52Var;
                    return aiVar;
                }
            }
            if (!d43.m4749(str2)) {
            }
            aiVar = new ai();
            aiVar.f2731 = a52Var;
            return aiVar;
        } catch (Throwable unused) {
            ai aiVar2 = new ai(0);
            aiVar2.f2731 = a52Var;
            return aiVar2;
        }
        i3 = 0;
        a52Var.f2525 = i3;
    }

    public ai getPopupResponse(int i2, String str, String str2, boolean z, boolean z2) {
        ai aiVar;
        a52 a52Var = null;
        try {
            a52Var = a52.m3332(i2, str, str2, null, null, null, null, Boolean.valueOf(z), Boolean.valueOf(!z), null, null, null, null);
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (d43.m4749(str2) || !z2) {
                aiVar = new ai();
            } else {
                if (a52Var == null) {
                    throw th;
                }
                ai applyPageSwitches = applyPageSwitches(i2, str, a52Var);
                if (applyPageSwitches != null) {
                    return applyPageSwitches;
                }
                aiVar = this.mDelegate.matchPopup(a52Var);
                if (aiVar == null) {
                    return aiVar;
                }
            }
            aiVar.f2731 = a52Var;
            return aiVar;
        } catch (Throwable unused) {
            ai aiVar2 = new ai(0);
            aiVar2.f2731 = a52Var;
            return aiVar2;
        }
    }

    public String[] getSharedCosmeticStylesheets() {
        return this.mDelegate.getSharedCosmeticStylesheets();
    }

    public String getUrlSkipTarget(int i2, String str, boolean z) {
        if (!d43.m4749(str) && !ay2.m3571(str) && isBlockAd(str)) {
            try {
                return this.mDelegate.getUrlSkipTarget(i2, str, z);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0102 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ai getWebSocketResponse(boolean z, int i2, String str, String str2, boolean z2) {
        a52 a52Var;
        ai aiVar;
        String upperCase;
        int i3;
        Throwable th = null;
        try {
            a52Var = a52.m3332(i2, str, str2, null, null, null, null, null, null, null, Boolean.TRUE, null, null);
            try {
                upperCase = "GET".toUpperCase(Locale.ROOT);
            } catch (Throwable th2) {
                th = th2;
                th = th;
                if (!d43.m4749(str2)) {
                }
                aiVar = new ai();
                aiVar.f2731 = a52Var;
                return aiVar;
            }
        } catch (Throwable th3) {
            th = th3;
            a52Var = null;
        }
        try {
            if (upperCase != null) {
                i3 = 1;
                char c = 65535;
                switch (upperCase.hashCode()) {
                    case -1335458389:
                        if (upperCase.equals("delete")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1249474914:
                        if (upperCase.equals("options")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -531492226:
                        if (upperCase.equals("OPTIONS")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 70454:
                        if (upperCase.equals("GET")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 79599:
                        if (upperCase.equals("PUT")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 102230:
                        if (upperCase.equals("get")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 111375:
                        if (upperCase.equals("put")) {
                            c = 6;
                            break;
                        }
                        break;
                    case 2213344:
                        if (upperCase.equals("HEAD")) {
                            c = 7;
                            break;
                        }
                        break;
                    case 2461856:
                        if (upperCase.equals("POST")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case 3198432:
                        if (upperCase.equals("head")) {
                            c = '\t';
                            break;
                        }
                        break;
                    case 3446944:
                        if (upperCase.equals("post")) {
                            c = '\n';
                            break;
                        }
                        break;
                    case 75900968:
                        if (upperCase.equals("PATCH")) {
                            c = 11;
                            break;
                        }
                        break;
                    case 106438728:
                        if (upperCase.equals("patch")) {
                            c = '\f';
                            break;
                        }
                        break;
                    case 951351530:
                        if (upperCase.equals("connect")) {
                            c = '\r';
                            break;
                        }
                        break;
                    case 1669334218:
                        if (upperCase.equals("CONNECT")) {
                            c = 14;
                            break;
                        }
                        break;
                    case 2012838315:
                        if (upperCase.equals("DELETE")) {
                            c = 15;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                    case 15:
                        i3 = 2;
                        break;
                    case 1:
                    case 2:
                        i3 = 16;
                        break;
                    case 3:
                    case 5:
                        i3 = 4;
                        break;
                    case 4:
                    case 6:
                        i3 = 128;
                        break;
                    case 7:
                    case '\t':
                        i3 = 8;
                        break;
                    case '\b':
                    case '\n':
                        i3 = 64;
                        break;
                    case 11:
                    case '\f':
                        i3 = 32;
                        break;
                }
                a52Var.f2525 = i3;
                if (!d43.m4749(str2) || !z2) {
                    aiVar = new ai();
                } else {
                    if (a52Var == null) {
                        throw th;
                    }
                    ai applyPageSwitches = applyPageSwitches(i2, str, a52Var);
                    if (applyPageSwitches != null) {
                        return applyPageSwitches;
                    }
                    aiVar = getAdblockResponseFromEngine(a52Var);
                    if (aiVar == null) {
                        return aiVar;
                    }
                }
                aiVar.f2731 = a52Var;
                return aiVar;
            }
            if (!d43.m4749(str2)) {
            }
            aiVar = new ai();
            aiVar.f2731 = a52Var;
            return aiVar;
        } catch (Throwable unused) {
            ai aiVar2 = new ai(0);
            aiVar2.f2731 = a52Var;
            return aiVar2;
        }
        i3 = 0;
        a52Var.f2525 = i3;
    }

    @Override // acr.browser.lightning.utils.IBadFilter
    public boolean isBadFilter(int i2) {
        return this.mDelegate.isBadFilter(i2);
    }

    public boolean isBlockAd(String str) {
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        Boolean websiteBooleanOverride = m4679 != null ? getWebsiteBooleanOverride(m4679.getAdblock()) : null;
        return websiteBooleanOverride != null ? websiteBooleanOverride.booleanValue() : d43.m4567(d43.f4112).f11217;
    }

    public boolean isContextMenuDisabled(String str) {
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        return m4679 != null && m4679.getForceEnableContextMenu() == 1;
    }

    public boolean isCosmeticEngineLoadVersionCurrent(long j) {
        return this.mDelegate.isCosmeticEngineLoadVersionCurrent(j);
    }

    public boolean isCosmeticFilterEnabled(String str) {
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        Boolean websiteBooleanOverride = m4679 != null ? getWebsiteBooleanOverride(m4679.getCosmeticFiltersEnabled()) : null;
        return websiteBooleanOverride != null ? websiteBooleanOverride.booleanValue() : d43.m4460(d43.f4112).isUseCosmeticFilters();
    }

    public boolean isGenericCosmeticFilterEnabledUseAfterCheckingIsCosmeticFilterEnabledMethod(String str) {
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        Boolean websiteBooleanOverride = m4679 != null ? getWebsiteBooleanOverride(m4679.getGenericCosmeticFiltersEnabled()) : null;
        return websiteBooleanOverride != null ? websiteBooleanOverride.booleanValue() : d43.m4460(d43.f4112).isUseGenericCosmeticFilters();
    }

    public boolean isWebSocketFilter() {
        return this.mDelegate.isWebSocketFilter();
    }

    public boolean isWhiteListed(String str) {
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        return m4679 != null && m4679.getAdblock() == 0;
    }

    public void loadBadFilters() {
        this.mDelegate.loadBadFilters();
    }

    @tj2
    public void onAdBlockBadFilterRefreshed(AdBlockBadFilterRefreshEvent adBlockBadFilterRefreshEvent) {
        this.mDelegate.refreshBadFilters();
    }

    @tj2
    public void onAdBlockRefreshed(AdBlockRefreshEvent adBlockRefreshEvent) {
        try {
            this.mDelegate.reload(d43.f4112, true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @tj2
    public void onAdBlockWhitelistRefreshed(AdBlockWhitelistRefreshEvent adBlockWhitelistRefreshEvent) {
        this.mDelegate.refreshWhitelist();
    }

    @tj2
    public void onManualAdBlockRefreshed(ManualAdBlockRefreshEvent manualAdBlockRefreshEvent) {
        this.mDelegate.refreshManualFilters();
    }

    public void registerPageState(int i2) {
        this.mDelegate.registerPageState(i2);
    }

    public void reload(Context context) {
        this.mDelegate.reload(context, false);
    }

    public void removeContextMenuDisable(Context context, String str) {
        p7.m8078().m8122(new g3(str, 2));
    }

    public void removeDomainFromManualEngineHosts(Context context, zj0 zj0Var, int i2, String str) {
        this.mDelegate.removeDomainFromManualEngineHosts(context, zj0Var, i2, str);
    }

    public void removeWhiteList(Context context, String str) {
        p7.m8078().m8122(new g3(str, 0));
    }
}
