package acr.browser.lightning.activity;

import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.database.HistoryDatabase;
import android.app.Application;
import i.ol;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class TabsManager_MembersInjector implements pk1 {
    private final rz1 mAppProvider;
    private final rz1 mBookmarkManagerProvider;
    private final rz1 mEventBusProvider;
    private final rz1 mHistoryManagerProvider;

    private TabsManager_MembersInjector(rz1 rz1Var, rz1 rz1Var2, rz1 rz1Var3, rz1 rz1Var4) {
        this.mBookmarkManagerProvider = rz1Var;
        this.mHistoryManagerProvider = rz1Var2;
        this.mEventBusProvider = rz1Var3;
        this.mAppProvider = rz1Var4;
    }

    public static pk1 create(rz1 rz1Var, rz1 rz1Var2, rz1 rz1Var3, rz1 rz1Var4) {
        return new TabsManager_MembersInjector(rz1Var, rz1Var2, rz1Var3, rz1Var4);
    }

    public static void injectMApp(TabsManager tabsManager, Application application) {
        tabsManager.mApp = application;
    }

    public static void injectMBookmarkManager(TabsManager tabsManager, BookmarkManager bookmarkManager) {
        tabsManager.mBookmarkManager = bookmarkManager;
    }

    public static void injectMEventBus(TabsManager tabsManager, ol olVar) {
        tabsManager.mEventBus = olVar;
    }

    public static void injectMHistoryManager(TabsManager tabsManager, HistoryDatabase historyDatabase) {
        tabsManager.mHistoryManager = historyDatabase;
    }

    public void injectMembers(TabsManager tabsManager) {
        injectMBookmarkManager(tabsManager, (BookmarkManager) this.mBookmarkManagerProvider.get());
        injectMHistoryManager(tabsManager, (HistoryDatabase) this.mHistoryManagerProvider.get());
        injectMEventBus(tabsManager, (ol) this.mEventBusProvider.get());
        injectMApp(tabsManager, (Application) this.mAppProvider.get());
    }
}
