package acr.browser.lightning.browser;

import acr.browser.lightning.activity.TabsManager;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.controller.UIController;
import acr.browser.lightning.utils.Animate;
import acr.browser.lightning.utils.ClosedTabInfo;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.core.Pair;
import com.turbr00t.idm.R;
import i.ay2;
import i.bi1;
import i.ce;
import i.d43;
import i.e10;
import i.fd1;
import i.h3;
import i.ir1;
import i.j;
import i.ns1;
import i.o7;
import i.ol;
import i.ox0;
import i.p7;
import i.qi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BrowserPresenter {
    private static final String TAG = "BrowserPresenter";
    private final List<ClosedTabInfo> closedTabInfoList = new ArrayList();
    private LightningView mCurrentTab;

    @Inject
    ol mEventBus;
    private final boolean mIsIncognito;
    private final TabsManager mTabsModel;
    private final BrowserView mView;

    public BrowserPresenter(BrowserView browserView, boolean z) {
        BrowserApp.getAppComponent().inject(this);
        TabsManager tabModel = ((UIController) browserView).getTabModel();
        this.mTabsModel = tabModel;
        this.mView = browserView;
        this.mIsIncognito = z;
        Objects.requireNonNull(browserView);
        tabModel.setTabNumberChangedListener(new bi1(browserView, 19));
    }

    private LightningView getLastTabIfEmpty() {
        try {
            LightningView lastTab = this.mTabsModel.lastTab();
            if (lastTab != null && !lastTab.isLazyLoad()) {
                String currentUrl = lastTab.getCurrentUrl();
                if (TextUtils.isEmpty(currentUrl) || "about:blank".equalsIgnoreCase(currentUrl)) {
                    return lastTab;
                }
                if (ay2.m3571(currentUrl)) {
                    return lastTab;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteTab$1(ClosedTabInfo closedTabInfo, boolean z) {
        undoTab(closedTabInfo, z || this.mView.isDrawerClosedOrClosing());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onNewIntent$2(Intent intent, Context context) {
        Context context2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ArrayList arrayList3;
        int i3;
        ArrayList arrayList4;
        boolean z;
        Pair<Integer, LightningView> existingTabByUrl;
        ArrayList arrayList5;
        int i4;
        int i5;
        ArrayList arrayList6;
        int i6 = (intent == null || intent.getExtras() == null) ? 0 : intent.getExtras().getInt("URL_INTENT_ORIGIN");
        if (intent != null) {
            context2 = context;
            if (intent.getBooleanExtra("extra_url_list_from_clipboard", false)) {
                ArrayList arrayList7 = (ArrayList) d43.m4603(d43.m4667(context2, null), true, true, false, null);
                if (arrayList7.size() > 0) {
                    arrayList6 = new ArrayList(arrayList7.size());
                    Iterator it = arrayList7.iterator();
                    while (it.hasNext()) {
                        arrayList6.add(new StringPair((String) it.next()));
                    }
                } else {
                    arrayList6 = null;
                }
                arrayList = arrayList6;
                arrayList2 = null;
            } else {
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("extra_download_info_list");
                if (i6 == 1 || parcelableArrayListExtra == null || parcelableArrayListExtra.size() == 0) {
                    ArrayList arrayList8 = (ArrayList) intent.getSerializableExtra("extra_url_title_list");
                    if (arrayList8 == null || arrayList8.size() == 0) {
                        String m4687 = d43.m4687(intent.getDataString(), false, false);
                        if (!TextUtils.isEmpty(m4687)) {
                            arrayList8 = new ArrayList(Collections.singletonList(new StringPair(m4687, null, intent.getBooleanExtra("extra_focus_existing_tab_with_same_url", false))));
                        }
                    }
                    arrayList2 = parcelableArrayListExtra;
                    arrayList = arrayList8;
                } else {
                    arrayList2 = parcelableArrayListExtra;
                    arrayList = null;
                }
            }
        } else {
            context2 = context;
            arrayList = null;
            arrayList2 = null;
        }
        if (i6 == 1) {
            if (arrayList != null && arrayList.size() > 0) {
                loadUrlInCurrentView(((StringPair) arrayList.get(0)).getKey());
            }
        } else if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                DownloadInfo downloadInfo = (DownloadInfo) arrayList2.get(i7);
                LightningView newTab = newTab(downloadInfo.getRefererAnyForRefresh(), i7 == size + (-1), downloadInfo, (Bundle) null, (Boolean) null, true);
                if (newTab == null || this.mIsIncognito) {
                    arrayList5 = arrayList2;
                    i4 = size;
                    i5 = i7;
                } else {
                    arrayList5 = arrayList2;
                    p7 m8078 = p7.m8078();
                    int id = newTab.getId();
                    String refererAnyForRefresh = downloadInfo.getRefererAnyForRefresh();
                    i4 = size;
                    i5 = i7;
                    m8078.m8092(context2, id, refererAnyForRefresh, null, false);
                }
                i7 = i5 + 1;
                context2 = context;
                size = i4;
                arrayList2 = arrayList5;
            }
        } else if (arrayList != null && arrayList.size() > 0) {
            int size2 = arrayList.size();
            int i8 = 0;
            while (i8 < size2) {
                StringPair stringPair = (StringPair) arrayList.get(i8);
                if (!TextUtils.isEmpty(stringPair.getKey())) {
                    if (arrayList.size() != 1 || !stringPair.isBol() || (existingTabByUrl = this.mTabsModel.getExistingTabByUrl(stringPair.getKey())) == null || existingTabByUrl.getKey() == null || existingTabByUrl.getValue() == null) {
                        LightningView lastTabIfEmpty = getLastTabIfEmpty();
                        if (lastTabIfEmpty == null) {
                            int i9 = size2;
                            String key = stringPair.getKey();
                            if (i8 == i9 - 1) {
                                arrayList4 = arrayList;
                                z = true;
                            } else {
                                arrayList4 = arrayList;
                                z = false;
                            }
                            arrayList3 = arrayList4;
                            i2 = i9;
                            i3 = i8;
                            lastTabIfEmpty = newTab(key, z, (DownloadInfo) null, (Bundle) null, (Boolean) null, true);
                        } else {
                            i2 = size2;
                            arrayList3 = arrayList;
                            i3 = i8;
                            lastTabIfEmpty.loadUrl(stringPair.getKey());
                        }
                        if (lastTabIfEmpty != null && !this.mIsIncognito) {
                            p7.m8078().m8092(context, lastTabIfEmpty.getId(), stringPair.getKey(), null, false);
                        }
                        i8 = i3 + 1;
                        arrayList = arrayList3;
                        size2 = i2;
                    } else {
                        tabChanged(existingTabByUrl.getKey().intValue(), false, true, Animate.NONE);
                        if (!this.mIsIncognito) {
                            p7.m8078().m8092(context, existingTabByUrl.getValue().getId(), stringPair.getKey(), null, false);
                        }
                    }
                }
                i2 = size2;
                arrayList3 = arrayList;
                i3 = i8;
                i8 = i3 + 1;
                arrayList = arrayList3;
                size2 = i2;
            }
        }
        if (intent == null || !intent.getBooleanExtra("extra_open_new_tab", false)) {
            return;
        }
        newTab(null, true, null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNewIntent$3(Context context, Intent intent) {
        this.mTabsModel.doAfterInitialization(new o7(this, intent, context, 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setupTabs$0(Intent intent) {
        final AtomicReference<LightningView> atomicReference = new AtomicReference<>();
        ir1 initializeTabs = this.mTabsModel.initializeTabs((Activity) this.mView, intent, this.mIsIncognito, atomicReference);
        initializeTabs.f7405 = e10.m5045();
        initializeTabs.m6151(new ns1() { // from class: acr.browser.lightning.browser.BrowserPresenter.1
            @Override // i.ns1
            public void onComplete() {
                BrowserPresenter.this.mView.notifyTabViewInitialized();
                BrowserPresenter.this.mView.updateTabNumber(BrowserPresenter.this.mTabsModel.size());
                int indexOfTab = BrowserPresenter.this.mTabsModel.indexOfTab((LightningView) atomicReference.get());
                if (indexOfTab < 0 || indexOfTab >= BrowserPresenter.this.mTabsModel.size()) {
                    indexOfTab = BrowserPresenter.this.mTabsModel.last();
                }
                BrowserPresenter.this.tabChanged(indexOfTab, false, true, Animate.NONE);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
    
        if (r5 != null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0009, code lost:
    
        if (r5 != null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        r5.pauseTimers();
        r3.mCurrentTab.onDestroy();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void onTabChanged(LightningView lightningView, boolean z, boolean z2, Animate animate) {
        LightningView lightningView2;
        if (lightningView == null) {
            this.mView.removeTabView();
            lightningView2 = this.mCurrentTab;
        } else if (lightningView.getWebView() == null) {
            this.mView.removeTabView();
            lightningView2 = this.mCurrentTab;
        } else {
            LightningView lightningView3 = this.mCurrentTab;
            if (lightningView3 != null) {
                lightningView3.setForegroundTab(false, z);
            }
            lightningView.resumeTimers();
            lightningView.onResume();
            lightningView.setForegroundTab(true, z);
            this.mView.updateProgress(lightningView.getProgress());
            this.mView.setNavigationButtonState(lightningView);
            this.mView.updateUrl(lightningView.getUrl(), true);
            this.mView.setTabView(lightningView.getWebView(), z, z2, animate);
            if (this.mTabsModel.indexOfTab(lightningView) >= 0) {
                this.mView.notifyTabViewChanged(this.mTabsModel.indexOfTab(lightningView), lightningView.getId(), z);
            }
        }
        LightningView lightningView4 = this.mCurrentTab;
        this.mCurrentTab = lightningView;
        this.mView.onCurrentTabChanged(lightningView4, lightningView);
    }

    public void closeAllOtherTabs() {
        while (this.mTabsModel.last() != this.mTabsModel.indexOfCurrentTab()) {
            deleteTab(this.mTabsModel.last());
        }
        while (this.mTabsModel.indexOfCurrentTab() != 0) {
            deleteTab(0);
        }
    }

    public void closeAllTabs() {
        newTab(null, true, null, true);
        closeAllOtherTabs();
    }

    public void closeBrowser(boolean z, boolean z2) {
        this.mView.closeBrowser(z, z2);
    }

    public void closeOtherBrowser() {
        this.mView.closeOtherBrowser();
    }

    public void deleteTab(int i2) {
        try {
            LightningView tabAtPosition = this.mTabsModel.getTabAtPosition(i2);
            if (tabAtPosition != null) {
                int i3 = 2;
                String m4429 = tabAtPosition.isLazyLoad() ? d43.m4429(tabAtPosition.getLazyLoadBundle().getString(TabsManager.URL_KEY), tabAtPosition.getLazyLoadBundle().getString(TabsManager.URL_KEY_RESTORE)) : tabAtPosition.getUrl();
                if (!ay2.m3571(m4429)) {
                    d43.m4567(d43.f4112).f11221 = m4429;
                }
                try {
                    if (!this.mIsIncognito) {
                        p7 m8078 = p7.m8078();
                        Context context = d43.f4112;
                        int id = tabAtPosition.getId();
                        fd1 fd1Var = (fd1) m8078.f11549;
                        fd1Var.getClass();
                        try {
                            ((ConcurrentHashMap) fd1Var.f5531).remove(Integer.valueOf(id));
                            ((ExecutorService) fd1Var.f5530).execute(new h3(id, 9, context));
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                boolean isShown = tabAtPosition.isShown();
                LightningView currentTab = this.mTabsModel.getCurrentTab();
                if (currentTab != null) {
                    String url = currentTab.getUrl();
                    if (this.mTabsModel.size() != 1 || (!ay2.m3571(url) && (url == null || !url.equals(d43.m4567(d43.f4112).m7895())))) {
                        if (isShown) {
                            this.mView.removeTabView();
                        }
                        boolean deleteTab = this.mTabsModel.deleteTab((Activity) this.mView, i2);
                        if (deleteTab) {
                            tabChanged(this.mTabsModel.indexOfCurrentTab(), true, true, Animate.NONE);
                        }
                        LightningView currentTab2 = this.mTabsModel.getCurrentTab();
                        this.mView.notifyTabViewRemoved(i2, tabAtPosition);
                        if (currentTab2 != null) {
                            if (currentTab2 != currentTab && this.mCurrentTab != null) {
                                this.mView.notifyTabViewChanged(this.mTabsModel.indexOfCurrentTab(), this.mCurrentTab.getId(), true);
                            }
                            this.mView.updateTabNumber(this.mTabsModel.size());
                            if (TextUtils.isEmpty(m4429) || "about:blank".equalsIgnoreCase(m4429) || ay2.m3571(m4429)) {
                                return;
                            }
                            String m44292 = d43.m4429(tabAtPosition.isLazyLoad() ? tabAtPosition.getLazyLoadBundle().getString(TabsManager.TITLE_KEY) : null, tabAtPosition.getTitle());
                            ClosedTabInfo closedTabInfo = new ClosedTabInfo(m4429, m44292, i2, tabAtPosition);
                            this.closedTabInfoList.add(closedTabInfo);
                            ox0 m4567 = d43.m4567(tabAtPosition.getAppActivity());
                            if (m4567.f11345) {
                                BrowserView browserView = this.mView;
                                browserView.showSnackView(browserView.getString(R.string.closed_x, d43.m4429(m44292, m4429)), this.mView.getString(R.string.undo), new j(this, closedTabInfo, deleteTab, i3), true, m4567.f11343);
                                return;
                            }
                            return;
                        }
                    }
                    this.mView.closeBrowser(false, false);
                }
            }
        } catch (Throwable th3) {
            th3.getMessage();
        }
    }

    public void deleteTab(LightningView lightningView) {
        deleteTab(this.mTabsModel.indexOfTab(lightningView));
    }

    public List<ClosedTabInfo> getClosedTabInfoList() {
        return this.closedTabInfoList;
    }

    public void loadUrlInCurrentView(String str) {
        LightningView currentTab = this.mTabsModel.getCurrentTab();
        if (currentTab != null) {
            currentTab.loadUrl(str);
        }
    }

    public synchronized LightningView newTab(String str, boolean z, DownloadInfo downloadInfo, Bundle bundle, Boolean bool, boolean z2) {
        return newTab(str, z, downloadInfo, bundle, bool, z2, -1, -1);
    }

    public synchronized LightningView newTab(String str, boolean z, DownloadInfo downloadInfo, Bundle bundle, Boolean bool, boolean z2, int i2, int i3) {
        LightningView newTab;
        newTab = this.mTabsModel.newTab((Activity) this.mView, 0, str, this.mIsIncognito, downloadInfo, bundle, bool, i2, i3);
        if (newTab != null) {
            if (this.mTabsModel.size() == 1) {
                newTab.resumeTimers();
            }
            int indexOfTab = this.mTabsModel.indexOfTab(newTab);
            this.mView.notifyTabViewAdded(indexOfTab);
            if (z) {
                onTabChanged(this.mTabsModel.switchToTab((Activity) this.mView, indexOfTab), false, z2, Animate.NONE);
            }
            this.mView.updateTabNumber(this.mTabsModel.size());
        }
        return newTab;
    }

    public synchronized LightningView newTab(String str, boolean z, DownloadInfo downloadInfo, boolean z2) {
        return newTab(str, z, downloadInfo, null, null, z2, -1, -1);
    }

    public synchronized LightningView newTab(String str, boolean z, DownloadInfo downloadInfo, boolean z2, int i2, int i3) {
        return newTab(str, z, downloadInfo, null, null, z2, i2, i3);
    }

    public void onAppLowMemory() {
        this.mTabsModel.freeMemory();
    }

    public void onAutoCompleteItemPressed() {
        LightningView currentTab = this.mTabsModel.getCurrentTab();
        if (currentTab != null) {
            currentTab.requestFocus();
        }
    }

    public void onNewIntent(Intent intent, Context context) {
        qi qiVar = new qi(1, this, context);
        if (intent == null || !intent.getBooleanExtra("extra_url_list_from_clipboard", false) || this.mView.isActivityInFocus()) {
            qiVar.mo1159(intent);
        } else {
            this.mView.runOnFocusReceived(qiVar, intent);
        }
    }

    public void setupTabs(Intent intent) {
        ce ceVar = new ce(this, 1);
        if (intent == null || !intent.getBooleanExtra("extra_url_list_from_clipboard", false) || this.mView.isActivityInFocus()) {
            ceVar.mo1159(intent);
        } else {
            this.mView.runOnFocusReceived(ceVar, intent);
        }
    }

    public void shutdown() {
        this.closedTabInfoList.clear();
        onTabChanged(null, false, true, Animate.NONE);
        this.mTabsModel.setTabNumberChangedListener(null);
        this.mTabsModel.cancelPendingWork();
    }

    public void tabChangeOccurred(LightningView lightningView, boolean z) {
        this.mView.notifyTabViewChanged(this.mTabsModel.indexOfTab(lightningView), lightningView != null ? lightningView.getId() : -1, z);
    }

    public synchronized void tabChanged(int i2, boolean z, boolean z2, Animate animate) {
        if (i2 >= 0) {
            if (i2 < this.mTabsModel.size()) {
                onTabChanged(this.mTabsModel.switchToTab((Activity) this.mView, i2), z, z2, animate);
            }
        }
    }

    public synchronized void undoLastClosedTab(Context context) {
        if (this.closedTabInfoList.size() == 0) {
            throw new Exception(context.getString(R.string.nothing_in_stack));
        }
        List<ClosedTabInfo> list = this.closedTabInfoList;
        if (undoTab(list.remove(list.size() - 1), true) == null) {
            throw new Exception(context.getString(R.string.some_error_occurred));
        }
    }

    public synchronized LightningView undoTab(ClosedTabInfo closedTabInfo, boolean z) {
        LightningView newTab;
        closedTabInfo.getPosition();
        this.closedTabInfoList.remove(closedTabInfo);
        newTab = this.mTabsModel.newTab((Activity) this.mView, 0, closedTabInfo.getUrl(), this.mIsIncognito, closedTabInfo.getDownloadInfo(), closedTabInfo.getLazyLoadBundle(), Boolean.valueOf(closedTabInfo.isDesktopMode()), closedTabInfo.getPosition(), closedTabInfo.getOrderId());
        if (newTab != null) {
            newTab.setOpenerTabId(closedTabInfo.getOpenerTabId());
            if (this.mTabsModel.size() == 1) {
                newTab.resumeTimers();
            }
            int positionOf = this.mTabsModel.positionOf(newTab);
            this.mView.notifyTabViewAdded(positionOf);
            if (z) {
                onTabChanged(this.mTabsModel.switchToTab((Activity) this.mView, positionOf), false, false, Animate.NONE);
            }
            this.mView.updateTabNumber(this.mTabsModel.size());
        }
        return newTab;
    }
}
