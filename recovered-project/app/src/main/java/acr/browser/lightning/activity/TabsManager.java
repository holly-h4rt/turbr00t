package acr.browser.lightning.activity;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.browser.BrowserPresenter;
import acr.browser.lightning.constant.BookmarkPage;
import acr.browser.lightning.constant.StartPageHelper;
import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.DismissListener;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.WClient;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.webkit.WebView;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.core.Pair;
import com.turbr00t.idm.R;
import i.ay2;
import i.bt1;
import i.cz;
import i.d43;
import i.de;
import i.e10;
import i.ei1;
import i.fd1;
import i.hr1;
import i.ir1;
import i.ll2;
import i.mz;
import i.ns1;
import i.ol;
import i.om2;
import i.p7;
import i.rl2;
import i.rz0;
import i.uj2;
import i.y7;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TabsManager {
    private static final String BUNDLE_KEY = "WEBVIEW_";
    public static final String DESKTOP_MODE_KEY = "DM_KEY";
    public static final String TAB_ID = "TAB_ID";
    private static final String TAG = "TabsManager";
    public static final String TITLE_KEY = "TITLE_KEY";
    public static final String URL_KEY = "URL_KEY";
    public static final String URL_KEY_RESTORE = "UK_RES";

    @Inject
    Application mApp;

    @Inject
    BookmarkManager mBookmarkManager;
    private BrowserPresenter mBrowserPresenter;
    private LightningView mCurrentTab;

    @Inject
    ol mEventBus;

    @Inject
    HistoryDatabase mHistoryManager;
    private int mLifecycleGeneration;
    private TabNumberChangedListener mTabNumberListener;
    private final WClient mWClient;
    private final List<LightningView> mTabList = new ArrayList(1);
    private final ConcurrentHashMap<Integer, UserscriptTabMapping> userscriptTabMapping = new ConcurrentHashMap<>();
    private boolean mIsInitialized = false;
    private final List<Runnable> mPostInitializationWorkList = new ArrayList();

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface TabNumberChangedListener {
        void tabNumberChanged(int i2);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class UserscriptTabMapping {
        private final String frameSessionId;
        private final int parentTabId;
        private final String scriptId;

        public /* synthetic */ UserscriptTabMapping(int i2, int i3, String str, String str2) {
            this(str, i2, str2);
        }

        private UserscriptTabMapping(String str, int i2, String str2) {
            this.scriptId = str;
            this.parentTabId = i2;
            this.frameSessionId = str2;
        }
    }

    public TabsManager(WClient wClient) {
        this.mWClient = wClient;
        BrowserApp.getAppComponent().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void finishInitialization() {
        this.mIsInitialized = true;
        Iterator<Runnable> it = this.mPostInitializationWorkList.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isEmpty(Collection collection) {
        return collection == null || collection.size() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLifecycleGenerationCurrent(int i2) {
        return this.mLifecycleGeneration == i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initializeTabs$0(Intent intent, Activity activity, boolean z, AtomicReference atomicReference, uj2 uj2Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Pair<Integer, LightningView> existingTabByUrl;
        ArrayList arrayList3;
        shutdown();
        int i2 = this.mLifecycleGeneration;
        if (intent != null) {
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("extra_download_info_list");
            if (parcelableArrayListExtra == null || parcelableArrayListExtra.size() == 0) {
                if (intent.getBooleanExtra("extra_url_list_from_clipboard", false)) {
                    ArrayList arrayList4 = (ArrayList) d43.m4603(d43.m4667(activity, null), true, true, false, null);
                    if (arrayList4.size() > 0) {
                        arrayList3 = new ArrayList(arrayList4.size());
                        Iterator it = arrayList4.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(new StringPair((String) it.next()));
                        }
                    } else {
                        arrayList3 = null;
                    }
                } else {
                    arrayList3 = (ArrayList) intent.getSerializableExtra("extra_url_title_list");
                }
                if (arrayList3 == null || arrayList3.size() == 0) {
                    String m4687 = d43.m4687(intent.getDataString(), false, false);
                    if (!TextUtils.isEmpty(m4687)) {
                        arrayList3 = new ArrayList(Collections.singletonList(new StringPair(m4687, null, intent.getBooleanExtra("extra_focus_existing_tab_with_same_url", false))));
                    }
                }
                arrayList2 = parcelableArrayListExtra;
                arrayList = arrayList3;
            } else {
                arrayList2 = parcelableArrayListExtra;
                arrayList = null;
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.mCurrentTab = null;
        int i3 = -1;
        try {
            i3 = PreferenceManager.getDefaultSharedPreferences(d43.f4112).getInt(z ? "blotabig" : "blotab", -1);
        } catch (Throwable unused) {
        }
        int i4 = i3;
        if (z) {
            restoreIncognitoSavedTabs(arrayList, activity, intent, uj2Var, arrayList2, i4, atomicReference, i2);
            return;
        }
        if (d43.m4567(activity).f11202) {
            restoreLostTabs(arrayList, activity, intent, uj2Var, arrayList2, i4, atomicReference, i2);
            return;
        }
        ArrayList arrayList5 = arrayList;
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                DownloadInfo downloadInfo = (DownloadInfo) it2.next();
                newTab(activity, 0, downloadInfo.getRefererAnyForRefresh(), z, downloadInfo, null, null);
            }
        } else if (arrayList5 == null || arrayList5.size() <= 0) {
            newTab(activity, null, z, null);
        } else {
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                StringPair stringPair = (StringPair) it3.next();
                if (!TextUtils.isEmpty(stringPair.getKey())) {
                    if (arrayList5.size() != 1 || !stringPair.isBol() || (existingTabByUrl = getExistingTabByUrl(stringPair.getKey())) == null || existingTabByUrl.getKey() == null || existingTabByUrl.getValue() == null) {
                        newTab(activity, 0, stringPair.getKey(), z, null, null, null);
                    } else {
                        atomicReference.set(existingTabByUrl.getValue());
                    }
                }
            }
        }
        finishInitialization();
        ((hr1) uj2Var).m5923();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$restoreIncognitoSavedTabs$1(int i2, uj2 uj2Var) {
        ArrayList m7359 = mz.m7342(this.mApp).m7359();
        om2 om2Var = (om2) mz.m7342(this.mApp).f9939;
        om2Var.getClass();
        try {
            ((cz) om2Var.f10826).getWritableDatabase().delete("incognito_browser_tab_urls", null, null);
        } catch (Throwable unused) {
        }
        Iterator it = m7359.iterator();
        int i3 = 0;
        int i4 = -1;
        while (it.hasNext()) {
            ll2 ll2Var = (ll2) it.next();
            String str = ll2Var.f9035;
            int i5 = ll2Var.f9034;
            String m3566 = ay2.m3566(this.mApp, str);
            if (m3566 != null) {
                str = m3566;
            }
            if (!d43.m4238("data:", str)) {
                if (i5 > i3) {
                    i3 = i5;
                }
                int i6 = ll2Var.f9032;
                if (i6 > i3) {
                    i3 = i6;
                }
                if (i4 == -1 && i5 == i2 && ay2.m3571(str)) {
                    i4 = i5;
                }
            }
        }
        Utils.setNextTabIdIfGreater(i3);
        Iterator it2 = m7359.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            ll2 ll2Var2 = (ll2) it2.next();
            String str2 = ll2Var2.f9035;
            int i7 = ll2Var2.f9034;
            String m35662 = ay2.m3566(this.mApp, str2);
            if (m35662 != null) {
                str2 = m35662;
            }
            if (!TextUtils.isEmpty(str2) && (m35662 != null || !"about:blank".equalsIgnoreCase(str2))) {
                if (!d43.m4238("data:", str2)) {
                    if (ay2.m3571(str2)) {
                        if (!z && (i4 == -1 || i4 == i7)) {
                            z = true;
                        }
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt(TAB_ID, i7);
                    bundle.putString(URL_KEY, str2);
                    bundle.putString(TITLE_KEY, d43.m4429(ll2Var2.f9037, str2));
                    bundle.putBoolean(DESKTOP_MODE_KEY, ll2Var2.f9036);
                    ((hr1) uj2Var).m5924(bundle);
                }
            }
        }
        ((hr1) uj2Var).m5923();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$restoreState$2(int i2, uj2 uj2Var) {
        p7 m8078 = p7.m8078();
        Application application = this.mApp;
        ((fd1) m8078.f11549).getClass();
        ArrayList m7393 = mz.m7342(application).m7393();
        Iterator it = m7393.iterator();
        int i3 = 0;
        int i4 = -1;
        while (it.hasNext()) {
            ll2 ll2Var = (ll2) it.next();
            String str = ll2Var.f9035;
            int i5 = ll2Var.f9034;
            String m3566 = ay2.m3566(this.mApp, str);
            if (m3566 != null) {
                str = m3566;
            }
            if (!d43.m4238("data:", str)) {
                if (i5 > i3) {
                    i3 = i5;
                }
                int i6 = ll2Var.f9032;
                if (i6 > i3) {
                    i3 = i6;
                }
                if (i4 == -1 && i5 == i2 && ay2.m3571(str)) {
                    i4 = i5;
                }
            }
        }
        Utils.setNextTabIdIfGreater(i3);
        Iterator it2 = m7393.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            ll2 ll2Var2 = (ll2) it2.next();
            String str2 = ll2Var2.f9035;
            int i7 = ll2Var2.f9034;
            String m35662 = ay2.m3566(this.mApp, str2);
            if (m35662 != null) {
                str2 = m35662;
            }
            if (!TextUtils.isEmpty(str2) && (m35662 != null || !"about:blank".equalsIgnoreCase(str2))) {
                if (!d43.m4238("data:", str2)) {
                    if (ay2.m3571(str2)) {
                        if (!z && (i4 == -1 || i4 == i7)) {
                            z = true;
                        }
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt(TAB_ID, i7);
                    bundle.putString(URL_KEY, str2);
                    bundle.putString(TITLE_KEY, d43.m4429(ll2Var2.f9037, str2));
                    bundle.putBoolean(DESKTOP_MODE_KEY, ll2Var2.f9036);
                    ((hr1) uj2Var).m5924(bundle);
                }
            }
        }
        ((hr1) uj2Var).m5923();
    }

    private synchronized void removeTab(int i2) {
        if (i2 < this.mTabList.size()) {
            LightningView remove = this.mTabList.remove(i2);
            notifyChildTabClosedToParentTab(remove.getId());
            if (this.mCurrentTab == remove) {
                this.mCurrentTab = null;
            }
            remove.onDestroy();
        }
    }

    private ir1 restoreIncognitoSavedTabs(int i2) {
        return new ir1(new rl2(this, i2, 0));
    }

    private void restoreIncognitoSavedTabs(final List<StringPair> list, final Activity activity, final Intent intent, final uj2 uj2Var, final List<DownloadInfo> list2, int i2, final AtomicReference<LightningView> atomicReference, final int i3) {
        ir1 restoreIncognitoSavedTabs = restoreIncognitoSavedTabs(i2);
        restoreIncognitoSavedTabs.f7405 = e10.m5018();
        restoreIncognitoSavedTabs.f7407 = e10.m5045();
        restoreIncognitoSavedTabs.m6151(new ns1() { // from class: acr.browser.lightning.activity.TabsManager.1
            /* JADX WARN: Code restructure failed: missing block: B:12:0x0043, code lost:
            
                if (r12.this$0.mTabList.isEmpty() != false) goto L42;
             */
            /* JADX WARN: Code restructure failed: missing block: B:41:0x00b8, code lost:
            
                if (r12.this$0.mTabList.isEmpty() != false) goto L42;
             */
            /* JADX WARN: Code restructure failed: missing block: B:47:0x00d1, code lost:
            
                if (r0.getBooleanExtra("extra_open_new_tab", false) == false) goto L43;
             */
            @Override // i.ns1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onComplete() {
                Pair<Integer, LightningView> existingTabByUrl;
                if (TabsManager.this.isLifecycleGenerationCurrent(i3)) {
                    List list3 = list2;
                    int i4 = 0;
                    if (list3 != null && list3.size() > 0) {
                        int size = list2.size();
                        while (i4 < size) {
                            DownloadInfo downloadInfo = (DownloadInfo) list2.get(i4);
                            TabsManager.this.newTab(activity, 0, downloadInfo.getRefererAnyForRefresh(), true, downloadInfo, null, null);
                            i4++;
                        }
                    } else if (TabsManager.isEmpty(list)) {
                        if (!TabsManager.this.mTabList.isEmpty()) {
                            Intent intent2 = intent;
                            if (intent2 != null) {
                            }
                        }
                        TabsManager.this.newTab(activity, null, true, null);
                    } else {
                        int size2 = list.size();
                        while (i4 < size2) {
                            StringPair stringPair = (StringPair) list.get(i4);
                            if (!TextUtils.isEmpty(stringPair.getKey())) {
                                if (list.size() != 1 || !stringPair.isBol() || (existingTabByUrl = TabsManager.this.getExistingTabByUrl(stringPair.getKey())) == null || existingTabByUrl.getKey() == null || existingTabByUrl.getValue() == null) {
                                    TabsManager.this.newTab(activity, 0, stringPair.getKey(), true, null, null, null);
                                } else {
                                    atomicReference.set(existingTabByUrl.getValue());
                                }
                            }
                            i4++;
                        }
                    }
                    TabsManager.this.finishInitialization();
                    ((hr1) uj2Var).m5923();
                }
            }

            @Override // i.ns1
            public void onNext(Bundle bundle) {
                List list3;
                if (TabsManager.this.isLifecycleGenerationCurrent(i3)) {
                    try {
                        String string = bundle.getString(TabsManager.URL_KEY);
                        if (!(TabsManager.isEmpty(list) && ((list3 = list2) == null || list3.size() == 0)) && (ay2.m3568(string) || ay2.m3570(string))) {
                            return;
                        }
                        TabsManager.this.newTab(activity, bundle.getInt(TabsManager.TAB_ID), "", true, null, bundle, Boolean.valueOf(bundle.getBoolean(TabsManager.DESKTOP_MODE_KEY)));
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    private void restoreLostTabs(final List<StringPair> list, final Activity activity, final Intent intent, final uj2 uj2Var, final List<DownloadInfo> list2, final int i2, final AtomicReference<LightningView> atomicReference, final int i3) {
        ir1 restoreState = restoreState(i2);
        restoreState.f7405 = e10.m5018();
        restoreState.f7407 = e10.m5045();
        restoreState.m6151(new ns1() { // from class: acr.browser.lightning.activity.TabsManager.2
            /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
            
                if (r17.this$0.mTabList.isEmpty() != false) goto L47;
             */
            /* JADX WARN: Code restructure failed: missing block: B:57:0x010f, code lost:
            
                if (r1.getBooleanExtra("extra_open_new_tab", false) == false) goto L49;
             */
            @Override // i.ns1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onComplete() {
                Pair<Integer, LightningView> existingTabByUrl;
                if (TabsManager.this.isLifecycleGenerationCurrent(i3)) {
                    List list3 = list2;
                    if (list3 == null || list3.size() <= 0) {
                        if (!TabsManager.isEmpty(list)) {
                            atomicReference.set(null);
                            int size = list.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                StringPair stringPair = (StringPair) list.get(i4);
                                if (!TextUtils.isEmpty(stringPair.getKey())) {
                                    if (list.size() != 1 || !stringPair.isBol() || (existingTabByUrl = TabsManager.this.getExistingTabByUrl(stringPair.getKey())) == null || existingTabByUrl.getKey() == null || existingTabByUrl.getValue() == null) {
                                        LightningView newTab = TabsManager.this.newTab(activity, 0, stringPair.getKey(), false, null, null, null);
                                        if (newTab != null) {
                                            p7.m8078().m8092(activity, newTab.getId(), stringPair.getKey(), null, false);
                                        }
                                    } else {
                                        atomicReference.set(existingTabByUrl.getValue());
                                    }
                                }
                            }
                            if (TabsManager.this.mTabList.isEmpty()) {
                                TabsManager.this.newTab(activity, null, false, null);
                            }
                        } else if (!TabsManager.this.mTabList.isEmpty()) {
                            Intent intent2 = intent;
                            if (intent2 != null) {
                            }
                        }
                        TabsManager.this.finishInitialization();
                        ((hr1) uj2Var).m5923();
                    }
                    int size2 = list2.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        DownloadInfo downloadInfo = (DownloadInfo) list2.get(i5);
                        LightningView newTab2 = TabsManager.this.newTab(activity, 0, downloadInfo.getRefererAnyForRefresh(), false, downloadInfo, null, null);
                        if (newTab2 != null) {
                            p7.m8078().m8092(activity, newTab2.getId(), downloadInfo.getRefererAnyForRefresh(), null, false);
                        }
                    }
                    TabsManager.this.newTab(activity, null, false, null);
                    atomicReference.set(null);
                    TabsManager.this.finishInitialization();
                    ((hr1) uj2Var).m5923();
                }
            }

            @Override // i.ns1
            public void onNext(Bundle bundle) {
                LightningView lightningView;
                List list3;
                if (!TabsManager.this.isLifecycleGenerationCurrent(i3)) {
                    return;
                }
                try {
                    String string = bundle.getString(TabsManager.URL_KEY);
                    if (!(TabsManager.isEmpty(list) && ((list3 = list2) == null || list3.size() == 0)) && (ay2.m3568(string) || ay2.m3570(string))) {
                        return;
                    }
                    lightningView = TabsManager.this.newTab(activity, bundle.getInt(TabsManager.TAB_ID), "", false, null, bundle, Boolean.valueOf(bundle.getBoolean(TabsManager.DESKTOP_MODE_KEY)));
                    if (lightningView != null) {
                        try {
                            if (i2 == bundle.getInt(TabsManager.TAB_ID)) {
                                atomicReference.set(lightningView);
                            }
                        } catch (Throwable unused) {
                            if (lightningView != null) {
                                try {
                                    if (TabsManager.this.size() > 1) {
                                        TabsManager tabsManager = TabsManager.this;
                                        tabsManager.deleteTab(activity, tabsManager.positionOf(lightningView));
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused3) {
                    lightningView = null;
                }
            }
        });
    }

    private ir1 restoreState(int i2) {
        return new ir1(new rl2(this, i2, 1));
    }

    public void addUserscriptTabMapping(int i2, int i3, String str, String str2) {
        this.userscriptTabMapping.put(Integer.valueOf(i2), new UserscriptTabMapping(i3, 0, str2, str));
    }

    public void cancelPendingWork() {
        this.mPostInitializationWorkList.clear();
    }

    public void clearSavedState() {
        try {
            p7 m8078 = p7.m8078();
            Application application = this.mApp;
            fd1 fd1Var = (fd1) m8078.f11549;
            fd1Var.getClass();
            try {
                ((ConcurrentHashMap) fd1Var.f5531).clear();
                ((ExecutorService) fd1Var.f5530).execute(new y7(application, 18));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized boolean deleteTab(Activity activity, int i2) {
        int positionOf;
        LightningView currentTab = getCurrentTab();
        positionOf = positionOf(currentTab);
        if (positionOf == i2) {
            if (size() == 1) {
                this.mCurrentTab = null;
            } else {
                int tabIndexById = (currentTab == null || currentTab.getOpenerTabId() <= 0) ? -1 : getTabIndexById(currentTab.getOpenerTabId());
                if (tabIndexById == -1) {
                    tabIndexById = positionOf < size() - 1 ? positionOf + 1 : positionOf - 1;
                }
                switchToTab(activity, tabIndexById);
            }
        }
        removeTab(i2);
        TabNumberChangedListener tabNumberChangedListener = this.mTabNumberListener;
        if (tabNumberChangedListener != null) {
            tabNumberChangedListener.tabNumberChanged(size());
        }
        return positionOf == i2;
    }

    public synchronized void doAfterInitialization(Runnable runnable) {
        if (this.mIsInitialized) {
            runnable.run();
        } else {
            this.mPostInitializationWorkList.add(runnable);
        }
    }

    public synchronized void freeMemory() {
        Iterator<LightningView> it = this.mTabList.iterator();
        while (it.hasNext()) {
            it.next().freeMemory();
        }
    }

    public LightningView getCurrentTab() {
        return this.mCurrentTab;
    }

    public synchronized WebView getCurrentWebView() {
        LightningView lightningView;
        lightningView = this.mCurrentTab;
        return lightningView != null ? lightningView.getWebView() : null;
    }

    public Pair<Integer, LightningView> getExistingTabByUrl(String str) {
        try {
            if (!TextUtils.isEmpty(str) && !"about:blank".equalsIgnoreCase(str) && !ay2.m3569(str)) {
                for (int size = this.mTabList.size() - 1; size >= 0; size--) {
                    LightningView lightningView = this.mTabList.get(size);
                    if (lightningView != null) {
                        if (d43.m4204(str, lightningView.isLazyLoad() ? d43.m4429(lightningView.getLazyLoadBundle().getString(URL_KEY), lightningView.getLazyLoadBundle().getString(URL_KEY_RESTORE)) : lightningView.getUrl())) {
                            return new Pair<>(Integer.valueOf(size), lightningView);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public synchronized LightningView getTabAtPosition(int i2) {
        if (i2 >= 0) {
            if (i2 < this.mTabList.size()) {
                return this.mTabList.get(i2);
            }
        }
        return null;
    }

    public synchronized LightningView getTabById(int i2) {
        for (int i3 = 0; i3 < this.mTabList.size(); i3++) {
            try {
                if (this.mTabList.get(i3).getId() == i2) {
                    return this.mTabList.get(i3);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public synchronized int getTabIndexById(int i2) {
        for (int i3 = 0; i3 < this.mTabList.size(); i3++) {
            try {
                if (this.mTabList.get(i3).getId() == i2) {
                    return i3;
                }
            } catch (Exception unused) {
            }
        }
        return -1;
    }

    public synchronized int indexOfCurrentTab() {
        return this.mTabList.indexOf(this.mCurrentTab);
    }

    public synchronized int indexOfTab(LightningView lightningView) {
        return this.mTabList.indexOf(lightningView);
    }

    public synchronized ir1 initializeTabs(Activity activity, Intent intent, boolean z, AtomicReference<LightningView> atomicReference) {
        Throwable th;
        try {
            try {
                return new ir1(new de(this, intent, activity, z, atomicReference));
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public boolean isUserscriptChildTab(int i2, int i3, String str) {
        UserscriptTabMapping userscriptTabMapping = this.userscriptTabMapping.get(Integer.valueOf(i2));
        return userscriptTabMapping != null && userscriptTabMapping.parentTabId == i3 && userscriptTabMapping.scriptId.equals(str);
    }

    public synchronized int last() {
        return this.mTabList.size() - 1;
    }

    public synchronized LightningView lastTab() {
        if (last() < 0) {
            return null;
        }
        return this.mTabList.get(last());
    }

    public synchronized LightningView newTab(Activity activity, int i2, String str, boolean z, DownloadInfo downloadInfo, Bundle bundle, Boolean bool) {
        return newTab(activity, i2, str, z, downloadInfo, bundle, bool, -1, -1);
    }

    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v4 */
    public synchronized LightningView newTab(Activity activity, int i2, String str, boolean z, DownloadInfo downloadInfo, Bundle bundle, Boolean bool, int i3, int i4) {
        Activity activity2;
        ?? r13;
        int i5;
        int i6;
        ei1 positiveText;
        DismissListener dismissListener;
        WClient wClient;
        BrowserPresenter browserPresenter;
        int i7;
        try {
            try {
                int nextTabId = i2 > 0 ? i2 : Utils.getNextTabId();
                wClient = this.mWClient;
                browserPresenter = this.mBrowserPresenter;
                r13 = 1;
                i5 = R.string.title_error;
                i7 = nextTabId;
                i6 = 2;
                activity2 = activity;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
            try {
                LightningView lightningView = new LightningView(i7, i4, activity2, str, z, wClient, downloadInfo, browserPresenter, bundle, bool);
                if (i3 < 0 || i3 >= this.mTabList.size()) {
                    this.mTabList.add(lightningView);
                } else {
                    this.mTabList.add(i3, lightningView);
                }
                TabNumberChangedListener tabNumberChangedListener = this.mTabNumberListener;
                if (tabNumberChangedListener != null) {
                    tabNumberChangedListener.tabNumberChanged(size());
                }
                return lightningView;
            } catch (PackageManager.NameNotFoundException e) {
                e = e;
                e.printStackTrace();
                CharSequence m8998 = rz0.m8998(activity2, r13);
                ei1 canceledOnTouchOutside = new ei1(activity2).title(i5).canceledOnTouchOutside(false);
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[0] = activity2.getString(R.string.err_make_sure_webview_installed_and_updated);
                charSequenceArr[r13] = m8998;
                positiveText = canceledOnTouchOutside.content(TextUtils.concat(charSequenceArr)).positiveText(R.string.close);
                dismissListener = new DismissListener() { // from class: acr.browser.lightning.activity.TabsManager.3
                    @Override // acr.browser.lightning.view.DismissListener
                    public void onDialogDismiss(DialogInterface dialogInterface) {
                        if (TabsManager.this.size() == 0) {
                            TabsManager.this.mBrowserPresenter.closeBrowser(false, false);
                        }
                    }
                };
                positiveText.dismissListener(dismissListener).show();
                return null;
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
                CharSequence m89982 = rz0.m8998(activity2, r13);
                ei1 canceledOnTouchOutside2 = new ei1(activity2).title(i5).canceledOnTouchOutside(false);
                String message = th.getMessage();
                String simpleName = th.getClass().getSimpleName();
                String string = activity2.getString(R.string.some_error_occurred);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[0] = message;
                charSequenceArr2[r13] = simpleName;
                charSequenceArr2[i6] = string;
                CharSequence[] charSequenceArr3 = new CharSequence[i6];
                charSequenceArr3[0] = d43.m4429(charSequenceArr2);
                charSequenceArr3[r13] = m89982;
                positiveText = canceledOnTouchOutside2.content(TextUtils.concat(charSequenceArr3)).positiveText(R.string.close);
                dismissListener = new DismissListener() { // from class: acr.browser.lightning.activity.TabsManager.4
                    @Override // acr.browser.lightning.view.DismissListener
                    public void onDialogDismiss(DialogInterface dialogInterface) {
                        if (TabsManager.this.size() == 0) {
                            TabsManager.this.mBrowserPresenter.closeBrowser(false, false);
                        }
                    }
                };
                positiveText.dismissListener(dismissListener).show();
                return null;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            e = e2;
            activity2 = activity;
            r13 = 1;
            i5 = R.string.title_error;
        } catch (Throwable th3) {
            th = th3;
            activity2 = activity;
            r13 = 1;
            i5 = R.string.title_error;
            i6 = 2;
        }
    }

    public synchronized LightningView newTab(Activity activity, String str, boolean z, DownloadInfo downloadInfo) {
        return newTab(activity, 0, str, z, downloadInfo, null, null);
    }

    public void notifyChildTabClosedToParentTab(int i2) {
        LightningView tabById;
        try {
            UserscriptTabMapping remove = this.userscriptTabMapping.remove(Integer.valueOf(i2));
            if (remove == null || (tabById = getTabById(remove.parentTabId)) == null || tabById.getUserScriptAPI() == null) {
                return;
            }
            tabById.getUserScriptAPI().m7120(i2, remove.frameSessionId, remove.scriptId);
        } catch (Throwable unused) {
        }
    }

    public void notifyConnectionStatus(boolean z) {
        Iterator<LightningView> it = this.mTabList.iterator();
        while (it.hasNext()) {
            EWebView webView = it.next().getWebView();
            if (webView != null) {
                webView.setNetworkAvailable(z);
            }
        }
    }

    public void pauseAll(MyAppCompatActivity myAppCompatActivity) {
        LightningView currentTab = getCurrentTab();
        if (currentTab != null) {
            if (myAppCompatActivity.isInMultiWindowMode()) {
                for (LightningView lightningView : this.mTabList) {
                    if (lightningView != null && lightningView != currentTab) {
                        lightningView.onPause();
                    }
                }
                return;
            }
            currentTab.pauseTimers();
        }
        for (LightningView lightningView2 : this.mTabList) {
            if (lightningView2 != null) {
                lightningView2.onPause();
            }
        }
    }

    public void pauseAllExceptCurrent(MyAppCompatActivity myAppCompatActivity) {
        LightningView currentTab = getCurrentTab();
        for (LightningView lightningView : this.mTabList) {
            if (lightningView != null && lightningView != currentTab) {
                lightningView.onPause();
            }
        }
    }

    public synchronized int positionOf(LightningView lightningView) {
        return this.mTabList.indexOf(lightningView);
    }

    public void resumeAll(Context context, boolean z) {
        LightningView currentTab = getCurrentTab();
        if (currentTab != null) {
            currentTab.resumeTimers();
        }
        for (LightningView lightningView : this.mTabList) {
            if (lightningView != null) {
                lightningView.onResume();
                if (z) {
                    lightningView.initializePreferences(context, false, null);
                }
            }
        }
    }

    public void saveState() {
    }

    public synchronized void saveTabOrder(boolean z) {
        if (this.mTabList.size() != 0) {
            int i2 = 0;
            if (z) {
                while (i2 < this.mTabList.size()) {
                    this.mTabList.get(i2).setOrderId(i2);
                    i2++;
                }
            } else {
                HashMap hashMap = new HashMap(this.mTabList.size());
                while (i2 < this.mTabList.size()) {
                    LightningView lightningView = this.mTabList.get(i2);
                    lightningView.setOrderId(i2);
                    hashMap.put(Integer.valueOf(lightningView.getId()), Integer.valueOf(lightningView.getOrderId()));
                    i2++;
                }
                p7 m8078 = p7.m8078();
                Application application = this.mApp;
                fd1 fd1Var = (fd1) m8078.f11549;
                fd1Var.getClass();
                try {
                    ((ExecutorService) fd1Var.f5530).execute(new bt1(13, application, hashMap));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    public void setBlockImagesEnabled(boolean z) {
        Iterator<LightningView> it = this.mTabList.iterator();
        while (it.hasNext()) {
            it.next().setBlockImagesEnabled(z);
        }
    }

    public TabsManager setBrowserPresenter(BrowserPresenter browserPresenter) {
        this.mBrowserPresenter = browserPresenter;
        return this;
    }

    public void setJavaScriptEnabled(boolean z) {
        Iterator<LightningView> it = this.mTabList.iterator();
        while (it.hasNext()) {
            it.next().setJavaScriptEnabled(z);
        }
    }

    public void setTabNumberChangedListener(TabNumberChangedListener tabNumberChangedListener) {
        this.mTabNumberListener = tabNumberChangedListener;
    }

    public synchronized void shutdown() {
        this.mLifecycleGeneration++;
        ArrayList arrayList = new ArrayList(this.mTabList);
        this.mTabList.clear();
        this.mIsInitialized = false;
        this.mCurrentTab = null;
        this.userscriptTabMapping.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LightningView lightningView = (LightningView) it.next();
            if (lightningView != null) {
                try {
                    lightningView.onDestroy();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public synchronized int size() {
        return this.mTabList.size();
    }

    public synchronized void swap(int i2, int i3) {
        Collections.swap(this.mTabList, i2, i3);
    }

    public synchronized LightningView switchToTab(Activity activity, int i2) {
        if (i2 >= 0) {
            if (i2 < this.mTabList.size()) {
                LightningView lightningView = this.mTabList.get(i2);
                if (lightningView != null) {
                    this.mCurrentTab = lightningView;
                    if (lightningView.isLazyLoad()) {
                        Bundle lazyLoadBundle = this.mCurrentTab.getLazyLoadBundle();
                        this.mCurrentTab.lazyLoadedUrl();
                        if (lazyLoadBundle != null) {
                            String string = lazyLoadBundle.getString(URL_KEY);
                            if (string == null || lightningView.getWebView() == null) {
                                if (lightningView.getWebView() != null) {
                                    String string2 = lazyLoadBundle.getString(URL_KEY_RESTORE);
                                    if (!TextUtils.isEmpty(string2)) {
                                        lightningView.loadUrl(string2);
                                    }
                                }
                            } else if (ay2.m3570(string)) {
                                new BookmarkPage(lightningView, lightningView.getAppActivity(), this.mBookmarkManager, false, null).execute();
                            } else if (ay2.m3568(string)) {
                                StartPageHelper.execute(lightningView, this.mApp, false);
                            } else {
                                lightningView.loadUrl(string);
                            }
                        }
                    }
                }
                return lightningView;
            }
        }
        return null;
    }
}
