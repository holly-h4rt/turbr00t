package acr.browser.lightning.dialog;

import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.database.HistoryDatabase;
import i.ol;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class LightningDialogBuilder_MembersInjector implements pk1 {
    private final rz1 mBookmarkManagerProvider;
    private final rz1 mEventBusProvider;
    private final rz1 mHistoryDatabaseProvider;

    private LightningDialogBuilder_MembersInjector(rz1 rz1Var, rz1 rz1Var2, rz1 rz1Var3) {
        this.mBookmarkManagerProvider = rz1Var;
        this.mHistoryDatabaseProvider = rz1Var2;
        this.mEventBusProvider = rz1Var3;
    }

    public static pk1 create(rz1 rz1Var, rz1 rz1Var2, rz1 rz1Var3) {
        return new LightningDialogBuilder_MembersInjector(rz1Var, rz1Var2, rz1Var3);
    }

    public static void injectMBookmarkManager(LightningDialogBuilder lightningDialogBuilder, BookmarkManager bookmarkManager) {
        lightningDialogBuilder.mBookmarkManager = bookmarkManager;
    }

    public static void injectMEventBus(LightningDialogBuilder lightningDialogBuilder, ol olVar) {
        lightningDialogBuilder.mEventBus = olVar;
    }

    public static void injectMHistoryDatabase(LightningDialogBuilder lightningDialogBuilder, HistoryDatabase historyDatabase) {
        lightningDialogBuilder.mHistoryDatabase = historyDatabase;
    }

    public void injectMembers(LightningDialogBuilder lightningDialogBuilder) {
        injectMBookmarkManager(lightningDialogBuilder, (BookmarkManager) this.mBookmarkManagerProvider.get());
        injectMHistoryDatabase(lightningDialogBuilder, (HistoryDatabase) this.mHistoryDatabaseProvider.get());
        injectMEventBus(lightningDialogBuilder, (ol) this.mEventBusProvider.get());
    }
}
