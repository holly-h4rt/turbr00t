package acr.browser.lightning.activity;

import acr.browser.lightning.database.HistoryDatabase;
import i.ol;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class BrowserHistoryActivity_MembersInjector implements pk1 {
    private final rz1 mEventBusProvider;
    private final rz1 mHistoryDatabaseProvider;

    private BrowserHistoryActivity_MembersInjector(rz1 rz1Var, rz1 rz1Var2) {
        this.mEventBusProvider = rz1Var;
        this.mHistoryDatabaseProvider = rz1Var2;
    }

    public static pk1 create(rz1 rz1Var, rz1 rz1Var2) {
        return new BrowserHistoryActivity_MembersInjector(rz1Var, rz1Var2);
    }

    public static void injectMEventBus(BrowserHistoryActivity browserHistoryActivity, ol olVar) {
        browserHistoryActivity.mEventBus = olVar;
    }

    public static void injectMHistoryDatabase(BrowserHistoryActivity browserHistoryActivity, HistoryDatabase historyDatabase) {
        browserHistoryActivity.mHistoryDatabase = historyDatabase;
    }

    public void injectMembers(BrowserHistoryActivity browserHistoryActivity) {
        injectMEventBus(browserHistoryActivity, (ol) this.mEventBusProvider.get());
        injectMHistoryDatabase(browserHistoryActivity, (HistoryDatabase) this.mHistoryDatabaseProvider.get());
    }
}
