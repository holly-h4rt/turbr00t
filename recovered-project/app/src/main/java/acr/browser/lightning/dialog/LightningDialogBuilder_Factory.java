package acr.browser.lightning.dialog;

import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.database.HistoryDatabase;
import i.ol;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class LightningDialogBuilder_Factory implements rz1 {
    private final rz1 mBookmarkManagerProvider;
    private final rz1 mEventBusProvider;
    private final rz1 mHistoryDatabaseProvider;

    private LightningDialogBuilder_Factory(rz1 rz1Var, rz1 rz1Var2, rz1 rz1Var3) {
        this.mBookmarkManagerProvider = rz1Var;
        this.mHistoryDatabaseProvider = rz1Var2;
        this.mEventBusProvider = rz1Var3;
    }

    public static LightningDialogBuilder_Factory create(rz1 rz1Var, rz1 rz1Var2, rz1 rz1Var3) {
        return new LightningDialogBuilder_Factory(rz1Var, rz1Var2, rz1Var3);
    }

    public static LightningDialogBuilder newInstance() {
        return new LightningDialogBuilder();
    }

    @Override // javax.inject.Provider
    public LightningDialogBuilder get() {
        LightningDialogBuilder newInstance = newInstance();
        LightningDialogBuilder_MembersInjector.injectMBookmarkManager(newInstance, (BookmarkManager) this.mBookmarkManagerProvider.get());
        LightningDialogBuilder_MembersInjector.injectMHistoryDatabase(newInstance, (HistoryDatabase) this.mHistoryDatabaseProvider.get());
        LightningDialogBuilder_MembersInjector.injectMEventBus(newInstance, (ol) this.mEventBusProvider.get());
        return newInstance;
    }
}
