package acr.browser.lightning.database;

import android.content.Context;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class HistoryDatabase_Factory implements rz1 {
    private final rz1 contextProvider;

    private HistoryDatabase_Factory(rz1 rz1Var) {
        this.contextProvider = rz1Var;
    }

    public static HistoryDatabase_Factory create(rz1 rz1Var) {
        return new HistoryDatabase_Factory(rz1Var);
    }

    public static HistoryDatabase newInstance(Context context) {
        return new HistoryDatabase(context);
    }

    @Override // javax.inject.Provider
    public HistoryDatabase get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
