package acr.browser.lightning.app;

import acr.browser.lightning.database.HistoryDatabase;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ActivityLifecycleListener_MembersInjector implements pk1 {
    private final rz1 mHistoryDatabaseProvider;

    private ActivityLifecycleListener_MembersInjector(rz1 rz1Var) {
        this.mHistoryDatabaseProvider = rz1Var;
    }

    public static pk1 create(rz1 rz1Var) {
        return new ActivityLifecycleListener_MembersInjector(rz1Var);
    }

    public static void injectMHistoryDatabase(ActivityLifecycleListener activityLifecycleListener, HistoryDatabase historyDatabase) {
        activityLifecycleListener.mHistoryDatabase = historyDatabase;
    }

    public void injectMembers(ActivityLifecycleListener activityLifecycleListener) {
        injectMHistoryDatabase(activityLifecycleListener, (HistoryDatabase) this.mHistoryDatabaseProvider.get());
    }
}
