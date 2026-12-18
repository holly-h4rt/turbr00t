package acr.browser.lightning.view;

import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.ProxyUtils;
import i.ol;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class LightningView_MembersInjector implements pk1 {
    private final rz1 mAdBlockProvider;
    private final rz1 mBookmarkManagerProvider;
    private final rz1 mBookmarksDialogBuilderProvider;
    private final rz1 mEventBusProvider;
    private final rz1 mHistoryDatabaseProvider;
    private final rz1 mProxyUtilsProvider;

    private LightningView_MembersInjector(rz1 rz1Var, rz1 rz1Var2, rz1 rz1Var3, rz1 rz1Var4, rz1 rz1Var5, rz1 rz1Var6) {
        this.mEventBusProvider = rz1Var;
        this.mHistoryDatabaseProvider = rz1Var2;
        this.mBookmarksDialogBuilderProvider = rz1Var3;
        this.mProxyUtilsProvider = rz1Var4;
        this.mBookmarkManagerProvider = rz1Var5;
        this.mAdBlockProvider = rz1Var6;
    }

    public static pk1 create(rz1 rz1Var, rz1 rz1Var2, rz1 rz1Var3, rz1 rz1Var4, rz1 rz1Var5, rz1 rz1Var6) {
        return new LightningView_MembersInjector(rz1Var, rz1Var2, rz1Var3, rz1Var4, rz1Var5, rz1Var6);
    }

    public static void injectMAdBlock(LightningView lightningView, AdBlock adBlock) {
        lightningView.mAdBlock = adBlock;
    }

    public static void injectMBookmarkManager(LightningView lightningView, BookmarkManager bookmarkManager) {
        lightningView.mBookmarkManager = bookmarkManager;
    }

    public static void injectMBookmarksDialogBuilder(LightningView lightningView, LightningDialogBuilder lightningDialogBuilder) {
        lightningView.mBookmarksDialogBuilder = lightningDialogBuilder;
    }

    public static void injectMEventBus(LightningView lightningView, ol olVar) {
        lightningView.mEventBus = olVar;
    }

    public static void injectMHistoryDatabase(LightningView lightningView, HistoryDatabase historyDatabase) {
        lightningView.mHistoryDatabase = historyDatabase;
    }

    public static void injectMProxyUtils(LightningView lightningView, ProxyUtils proxyUtils) {
        lightningView.mProxyUtils = proxyUtils;
    }

    public void injectMembers(LightningView lightningView) {
        injectMEventBus(lightningView, (ol) this.mEventBusProvider.get());
        injectMHistoryDatabase(lightningView, (HistoryDatabase) this.mHistoryDatabaseProvider.get());
        injectMBookmarksDialogBuilder(lightningView, (LightningDialogBuilder) this.mBookmarksDialogBuilderProvider.get());
        injectMProxyUtils(lightningView, (ProxyUtils) this.mProxyUtilsProvider.get());
        injectMBookmarkManager(lightningView, (BookmarkManager) this.mBookmarkManagerProvider.get());
        injectMAdBlock(lightningView, (AdBlock) this.mAdBlockProvider.get());
    }
}
