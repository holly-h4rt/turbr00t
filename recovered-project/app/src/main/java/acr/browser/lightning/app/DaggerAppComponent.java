package acr.browser.lightning.app;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import acr.browser.lightning.activity.AdblockerSourceManagementActivity_MembersInjector;
import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.BrowserActivity_MembersInjector;
import acr.browser.lightning.activity.BrowserHistoryActivity;
import acr.browser.lightning.activity.BrowserHistoryActivity_MembersInjector;
import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.activity.PageResourceListActivity;
import acr.browser.lightning.activity.PageResourceListActivity_MembersInjector;
import acr.browser.lightning.activity.ReadingActivity;
import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity;
import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity_MembersInjector;
import acr.browser.lightning.activity.TabsManager;
import acr.browser.lightning.activity.TabsManager_MembersInjector;
import acr.browser.lightning.activity.ThemableBrowserActivity;
import acr.browser.lightning.activity.ThemableSettingsActivity;
import acr.browser.lightning.bottomsheets.PopupBottomSheet;
import acr.browser.lightning.bottomsheets.PopupBottomSheet_MembersInjector;
import acr.browser.lightning.browser.BrowserPresenter;
import acr.browser.lightning.browser.BrowserPresenter_MembersInjector;
import acr.browser.lightning.constant.StartPage;
import acr.browser.lightning.constant.StartPage2;
import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.database.BookmarkManager_Factory;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.database.HistoryDatabase_Factory;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.dialog.LightningDialogBuilder_Factory;
import acr.browser.lightning.dialog.LightningDialogBuilder_MembersInjector;
import acr.browser.lightning.download.LightningDownloadListener;
import acr.browser.lightning.fragment.BookmarkSettingsFragment;
import acr.browser.lightning.fragment.BookmarkSettingsFragment_MembersInjector;
import acr.browser.lightning.fragment.BookmarksFragment;
import acr.browser.lightning.fragment.BookmarksFragment_MembersInjector;
import acr.browser.lightning.fragment.LightningPreferenceFragment;
import acr.browser.lightning.fragment.PrivacySettingsFragment;
import acr.browser.lightning.fragment.PrivacySettingsFragment_MembersInjector;
import acr.browser.lightning.fragment.TabsFragment;
import acr.browser.lightning.fragment.TabsFragment_MembersInjector;
import acr.browser.lightning.fragment.WebsitePermissionsFragment;
import acr.browser.lightning.search.SuggestionsAdapter;
import acr.browser.lightning.search.SuggestionsAdapter_MembersInjector;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.AdBlock_Factory;
import acr.browser.lightning.utils.ProxyUtils;
import acr.browser.lightning.utils.ProxyUtils_Factory;
import acr.browser.lightning.utils.ProxyUtils_MembersInjector;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.LightningView_MembersInjector;
import acr.browser.lightning.view.LightningWebClient;
import acr.browser.lightning.view.LightningWebClient_MembersInjector;
import i.m80;
import i.rz1;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import idm.internet.download.manager.userscript.activities.UserScriptPermissionActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class DaggerAppComponent {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class AppComponentImpl implements AppComponent {
        rz1 adBlockProvider;
        private final AppComponentImpl appComponentImpl = this;
        private final AppModule appModule;
        rz1 bookmarkManagerProvider;
        rz1 historyDatabaseProvider;
        rz1 provideBusProvider;
        rz1 provideContextProvider;
        rz1 proxyUtilsProvider;

        public AppComponentImpl(AppModule appModule) {
            this.appModule = appModule;
            initialize(appModule);
        }

        private void initialize(AppModule appModule) {
            AppModule_ProvideContextFactory create = AppModule_ProvideContextFactory.create(appModule);
            this.provideContextProvider = create;
            this.bookmarkManagerProvider = m80.m7194(BookmarkManager_Factory.create(create));
            this.historyDatabaseProvider = m80.m7194(HistoryDatabase_Factory.create(this.provideContextProvider));
            AppModule_ProvideBusFactory create2 = AppModule_ProvideBusFactory.create(appModule);
            this.provideBusProvider = create2;
            this.proxyUtilsProvider = m80.m7194(ProxyUtils_Factory.create(create2));
            this.adBlockProvider = m80.m7194(AdBlock_Factory.create(this.provideContextProvider));
        }

        private ActivityLifecycleListener injectActivityLifecycleListener(ActivityLifecycleListener activityLifecycleListener) {
            ActivityLifecycleListener_MembersInjector.injectMHistoryDatabase(activityLifecycleListener, (HistoryDatabase) this.historyDatabaseProvider.get());
            return activityLifecycleListener;
        }

        private AdblockerSourceManagementActivity injectAdblockerSourceManagementActivity(AdblockerSourceManagementActivity adblockerSourceManagementActivity) {
            AdblockerSourceManagementActivity_MembersInjector.injectMAdBlock(adblockerSourceManagementActivity, (AdBlock) this.adBlockProvider.get());
            return adblockerSourceManagementActivity;
        }

        private BookmarkSettingsFragment injectBookmarkSettingsFragment(BookmarkSettingsFragment bookmarkSettingsFragment) {
            BookmarkSettingsFragment_MembersInjector.injectMBookmarkManager(bookmarkSettingsFragment, (BookmarkManager) this.bookmarkManagerProvider.get());
            BookmarkSettingsFragment_MembersInjector.injectMEventBus(bookmarkSettingsFragment, AppModule_ProvideBusFactory.provideBus(this.appModule));
            return bookmarkSettingsFragment;
        }

        private BookmarksFragment injectBookmarksFragment(BookmarksFragment bookmarksFragment) {
            BookmarksFragment_MembersInjector.injectMBookmarkManager(bookmarksFragment, (BookmarkManager) this.bookmarkManagerProvider.get());
            BookmarksFragment_MembersInjector.injectMEventBus(bookmarksFragment, AppModule_ProvideBusFactory.provideBus(this.appModule));
            BookmarksFragment_MembersInjector.injectMBookmarksDialogBuilder(bookmarksFragment, lightningDialogBuilder());
            return bookmarksFragment;
        }

        private BrowserActivity injectBrowserActivity(BrowserActivity browserActivity) {
            BrowserActivity_MembersInjector.injectMBookmarkManager(browserActivity, (BookmarkManager) this.bookmarkManagerProvider.get());
            BrowserActivity_MembersInjector.injectMEventBus(browserActivity, AppModule_ProvideBusFactory.provideBus(this.appModule));
            BrowserActivity_MembersInjector.injectMBookmarksDialogBuilder(browserActivity, lightningDialogBuilder());
            BrowserActivity_MembersInjector.injectMHistoryDatabase(browserActivity, (HistoryDatabase) this.historyDatabaseProvider.get());
            BrowserActivity_MembersInjector.injectMAdBlock(browserActivity, (AdBlock) this.adBlockProvider.get());
            BrowserActivity_MembersInjector.injectMApp(browserActivity, AppModule_ProvideApplicationFactory.provideApplication(this.appModule));
            BrowserActivity_MembersInjector.injectMProxyUtils(browserActivity, (ProxyUtils) this.proxyUtilsProvider.get());
            return browserActivity;
        }

        private BrowserHistoryActivity injectBrowserHistoryActivity(BrowserHistoryActivity browserHistoryActivity) {
            BrowserHistoryActivity_MembersInjector.injectMEventBus(browserHistoryActivity, AppModule_ProvideBusFactory.provideBus(this.appModule));
            BrowserHistoryActivity_MembersInjector.injectMHistoryDatabase(browserHistoryActivity, (HistoryDatabase) this.historyDatabaseProvider.get());
            return browserHistoryActivity;
        }

        private BrowserPresenter injectBrowserPresenter(BrowserPresenter browserPresenter) {
            BrowserPresenter_MembersInjector.injectMEventBus(browserPresenter, AppModule_ProvideBusFactory.provideBus(this.appModule));
            return browserPresenter;
        }

        private LightningDialogBuilder injectLightningDialogBuilder(LightningDialogBuilder lightningDialogBuilder) {
            LightningDialogBuilder_MembersInjector.injectMBookmarkManager(lightningDialogBuilder, (BookmarkManager) this.bookmarkManagerProvider.get());
            LightningDialogBuilder_MembersInjector.injectMHistoryDatabase(lightningDialogBuilder, (HistoryDatabase) this.historyDatabaseProvider.get());
            LightningDialogBuilder_MembersInjector.injectMEventBus(lightningDialogBuilder, AppModule_ProvideBusFactory.provideBus(this.appModule));
            return lightningDialogBuilder;
        }

        private LightningView injectLightningView(LightningView lightningView) {
            LightningView_MembersInjector.injectMEventBus(lightningView, AppModule_ProvideBusFactory.provideBus(this.appModule));
            LightningView_MembersInjector.injectMHistoryDatabase(lightningView, (HistoryDatabase) this.historyDatabaseProvider.get());
            LightningView_MembersInjector.injectMBookmarksDialogBuilder(lightningView, lightningDialogBuilder());
            LightningView_MembersInjector.injectMProxyUtils(lightningView, (ProxyUtils) this.proxyUtilsProvider.get());
            LightningView_MembersInjector.injectMBookmarkManager(lightningView, (BookmarkManager) this.bookmarkManagerProvider.get());
            LightningView_MembersInjector.injectMAdBlock(lightningView, (AdBlock) this.adBlockProvider.get());
            return lightningView;
        }

        private LightningWebClient injectLightningWebClient(LightningWebClient lightningWebClient) {
            LightningWebClient_MembersInjector.injectMProxyUtils(lightningWebClient, (ProxyUtils) this.proxyUtilsProvider.get());
            LightningWebClient_MembersInjector.injectMAdBlock(lightningWebClient, (AdBlock) this.adBlockProvider.get());
            return lightningWebClient;
        }

        private MainActivity injectMainActivity(MainActivity mainActivity) {
            mainActivity.f17918 = (HistoryDatabase) this.historyDatabaseProvider.get();
            mainActivity.f17919 = (ProxyUtils) this.proxyUtilsProvider.get();
            return mainActivity;
        }

        private PageResourceListActivity injectPageResourceListActivity(PageResourceListActivity pageResourceListActivity) {
            PageResourceListActivity_MembersInjector.injectMEventBus(pageResourceListActivity, AppModule_ProvideBusFactory.provideBus(this.appModule));
            PageResourceListActivity_MembersInjector.injectMAdBlock(pageResourceListActivity, (AdBlock) this.adBlockProvider.get());
            return pageResourceListActivity;
        }

        private PopupBottomSheet injectPopupBottomSheet(PopupBottomSheet popupBottomSheet) {
            PopupBottomSheet_MembersInjector.injectMAdBlock(popupBottomSheet, (AdBlock) this.adBlockProvider.get());
            PopupBottomSheet_MembersInjector.injectMEventBus(popupBottomSheet, AppModule_ProvideBusFactory.provideBus(this.appModule));
            return popupBottomSheet;
        }

        private PrivacySettingsFragment injectPrivacySettingsFragment(PrivacySettingsFragment privacySettingsFragment) {
            PrivacySettingsFragment_MembersInjector.injectMHistoryDatabase(privacySettingsFragment, (HistoryDatabase) this.historyDatabaseProvider.get());
            return privacySettingsFragment;
        }

        private IDMSettingsActivity.ProxyPreferenceFragment injectProxyPreferenceFragment(IDMSettingsActivity.ProxyPreferenceFragment proxyPreferenceFragment) {
            proxyPreferenceFragment.f17862 = (ProxyUtils) this.proxyUtilsProvider.get();
            return proxyPreferenceFragment;
        }

        private ProxyUtils injectProxyUtils(ProxyUtils proxyUtils) {
            ProxyUtils_MembersInjector.injectMBus(proxyUtils, AppModule_ProvideBusFactory.provideBus(this.appModule));
            return proxyUtils;
        }

        private ShortcutMenuStripSettingsActivity injectShortcutMenuStripSettingsActivity(ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity) {
            ShortcutMenuStripSettingsActivity_MembersInjector.injectMBookmarkManager(shortcutMenuStripSettingsActivity, (BookmarkManager) this.bookmarkManagerProvider.get());
            return shortcutMenuStripSettingsActivity;
        }

        private SuggestionsAdapter injectSuggestionsAdapter(SuggestionsAdapter suggestionsAdapter) {
            SuggestionsAdapter_MembersInjector.injectMDatabaseHandler(suggestionsAdapter, (HistoryDatabase) this.historyDatabaseProvider.get());
            SuggestionsAdapter_MembersInjector.injectMBookmarkManager(suggestionsAdapter, (BookmarkManager) this.bookmarkManagerProvider.get());
            return suggestionsAdapter;
        }

        private TabsFragment injectTabsFragment(TabsFragment tabsFragment) {
            TabsFragment_MembersInjector.injectMBus(tabsFragment, AppModule_ProvideBusFactory.provideBus(this.appModule));
            return tabsFragment;
        }

        private TabsManager injectTabsManager(TabsManager tabsManager) {
            TabsManager_MembersInjector.injectMBookmarkManager(tabsManager, (BookmarkManager) this.bookmarkManagerProvider.get());
            TabsManager_MembersInjector.injectMHistoryManager(tabsManager, (HistoryDatabase) this.historyDatabaseProvider.get());
            TabsManager_MembersInjector.injectMEventBus(tabsManager, AppModule_ProvideBusFactory.provideBus(this.appModule));
            TabsManager_MembersInjector.injectMApp(tabsManager, AppModule_ProvideApplicationFactory.provideApplication(this.appModule));
            return tabsManager;
        }

        private UserScriptListActivity injectUserScriptListActivity(UserScriptListActivity userScriptListActivity) {
            userScriptListActivity.f18281 = (AdBlock) this.adBlockProvider.get();
            return userScriptListActivity;
        }

        private UserScriptPermissionActivity injectUserScriptPermissionActivity(UserScriptPermissionActivity userScriptPermissionActivity) {
            userScriptPermissionActivity.f18317 = (AdBlock) this.adBlockProvider.get();
            return userScriptPermissionActivity;
        }

        @Override // acr.browser.lightning.app.AppComponent
        public BookmarkManager bookmarkManager() {
            return (BookmarkManager) this.bookmarkManagerProvider.get();
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(AdblockerSourceManagementActivity adblockerSourceManagementActivity) {
            injectAdblockerSourceManagementActivity(adblockerSourceManagementActivity);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(BrowserActivity browserActivity) {
            injectBrowserActivity(browserActivity);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(BrowserHistoryActivity browserHistoryActivity) {
            injectBrowserHistoryActivity(browserHistoryActivity);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(GrabberActivity grabberActivity) {
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(PageResourceListActivity pageResourceListActivity) {
            injectPageResourceListActivity(pageResourceListActivity);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(ReadingActivity readingActivity) {
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity) {
            injectShortcutMenuStripSettingsActivity(shortcutMenuStripSettingsActivity);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(TabsManager tabsManager) {
            injectTabsManager(tabsManager);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(ThemableBrowserActivity themableBrowserActivity) {
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(ThemableSettingsActivity themableSettingsActivity) {
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(ActivityLifecycleListener activityLifecycleListener) {
            injectActivityLifecycleListener(activityLifecycleListener);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(PopupBottomSheet popupBottomSheet) {
            injectPopupBottomSheet(popupBottomSheet);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(BrowserPresenter browserPresenter) {
            injectBrowserPresenter(browserPresenter);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(StartPage2 startPage2) {
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(StartPage startPage) {
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(LightningDialogBuilder lightningDialogBuilder) {
            injectLightningDialogBuilder(lightningDialogBuilder);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(LightningDownloadListener lightningDownloadListener) {
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(BookmarkSettingsFragment bookmarkSettingsFragment) {
            injectBookmarkSettingsFragment(bookmarkSettingsFragment);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(BookmarksFragment bookmarksFragment) {
            injectBookmarksFragment(bookmarksFragment);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(LightningPreferenceFragment lightningPreferenceFragment) {
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(PrivacySettingsFragment privacySettingsFragment) {
            injectPrivacySettingsFragment(privacySettingsFragment);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(TabsFragment tabsFragment) {
            injectTabsFragment(tabsFragment);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(WebsitePermissionsFragment websitePermissionsFragment) {
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(SuggestionsAdapter suggestionsAdapter) {
            injectSuggestionsAdapter(suggestionsAdapter);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(AdBlock adBlock) {
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(ProxyUtils proxyUtils) {
            injectProxyUtils(proxyUtils);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(LightningView lightningView) {
            injectLightningView(lightningView);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(LightningWebClient lightningWebClient) {
            injectLightningWebClient(lightningWebClient);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(IDMSettingsActivity.ProxyPreferenceFragment proxyPreferenceFragment) {
            injectProxyPreferenceFragment(proxyPreferenceFragment);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(MainActivity mainActivity) {
            injectMainActivity(mainActivity);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(UserScriptListActivity userScriptListActivity) {
            injectUserScriptListActivity(userScriptListActivity);
        }

        @Override // acr.browser.lightning.app.AppComponent
        public void inject(UserScriptPermissionActivity userScriptPermissionActivity) {
            injectUserScriptPermissionActivity(userScriptPermissionActivity);
        }

        public LightningDialogBuilder lightningDialogBuilder() {
            return injectLightningDialogBuilder(LightningDialogBuilder_Factory.newInstance());
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Builder {
        private AppModule appModule;

        private Builder() {
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }

        public Builder appModule(AppModule appModule) {
            appModule.getClass();
            this.appModule = appModule;
            return this;
        }

        public AppComponent build() {
            AppModule appModule = this.appModule;
            if (appModule != null) {
                return new AppComponentImpl(appModule);
            }
            throw new IllegalStateException(AppModule.class.getCanonicalName() + " must be set");
        }
    }

    private DaggerAppComponent() {
    }

    public static Builder builder() {
        return new Builder(0);
    }
}
