package acr.browser.lightning.activity;

import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.ProxyUtils;
import android.app.Application;
import i.ol;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class BrowserActivity_MembersInjector implements pk1 {
    private final rz1 mAdBlockProvider;
    private final rz1 mAppProvider;
    private final rz1 mBookmarkManagerProvider;
    private final rz1 mBookmarksDialogBuilderProvider;
    private final rz1 mEventBusProvider;
    private final rz1 mHistoryDatabaseProvider;
    private final rz1 mProxyUtilsProvider;

    private BrowserActivity_MembersInjector(rz1 rz1Var, rz1 rz1Var2, rz1 rz1Var3, rz1 rz1Var4, rz1 rz1Var5, rz1 rz1Var6, rz1 rz1Var7) {
        this.mBookmarkManagerProvider = rz1Var;
        this.mEventBusProvider = rz1Var2;
        this.mBookmarksDialogBuilderProvider = rz1Var3;
        this.mHistoryDatabaseProvider = rz1Var4;
        this.mAdBlockProvider = rz1Var5;
        this.mAppProvider = rz1Var6;
        this.mProxyUtilsProvider = rz1Var7;
    }

    public static pk1 create(rz1 rz1Var, rz1 rz1Var2, rz1 rz1Var3, rz1 rz1Var4, rz1 rz1Var5, rz1 rz1Var6, rz1 rz1Var7) {
        return new BrowserActivity_MembersInjector(rz1Var, rz1Var2, rz1Var3, rz1Var4, rz1Var5, rz1Var6, rz1Var7);
    }

    public static void injectMAdBlock(BrowserActivity browserActivity, AdBlock adBlock) {
        browserActivity.mAdBlock = adBlock;
    }

    public static void injectMApp(BrowserActivity browserActivity, Application application) {
        browserActivity.mApp = application;
    }

    public static void injectMBookmarkManager(BrowserActivity browserActivity, BookmarkManager bookmarkManager) {
        browserActivity.mBookmarkManager = bookmarkManager;
    }

    public static void injectMBookmarksDialogBuilder(BrowserActivity browserActivity, LightningDialogBuilder lightningDialogBuilder) {
        browserActivity.mBookmarksDialogBuilder = lightningDialogBuilder;
    }

    public static void injectMEventBus(BrowserActivity browserActivity, ol olVar) {
        browserActivity.mEventBus = olVar;
    }

    public static void injectMHistoryDatabase(BrowserActivity browserActivity, HistoryDatabase historyDatabase) {
        browserActivity.mHistoryDatabase = historyDatabase;
    }

    public static void injectMProxyUtils(BrowserActivity browserActivity, ProxyUtils proxyUtils) {
        browserActivity.mProxyUtils = proxyUtils;
    }

    public void injectMembers(BrowserActivity browserActivity) {
        injectMBookmarkManager(browserActivity, (BookmarkManager) this.mBookmarkManagerProvider.get());
        injectMEventBus(browserActivity, (ol) this.mEventBusProvider.get());
        injectMBookmarksDialogBuilder(browserActivity, (LightningDialogBuilder) this.mBookmarksDialogBuilderProvider.get());
        injectMHistoryDatabase(browserActivity, (HistoryDatabase) this.mHistoryDatabaseProvider.get());
        injectMAdBlock(browserActivity, (AdBlock) this.mAdBlockProvider.get());
        injectMApp(browserActivity, (Application) this.mAppProvider.get());
        injectMProxyUtils(browserActivity, (ProxyUtils) this.mProxyUtilsProvider.get());
    }
}
