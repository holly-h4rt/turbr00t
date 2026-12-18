package acr.browser.lightning.fragment;

import acr.browser.lightning.database.HistoryDatabase;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PrivacySettingsFragment_MembersInjector implements pk1 {
    private final rz1 mHistoryDatabaseProvider;

    private PrivacySettingsFragment_MembersInjector(rz1 rz1Var) {
        this.mHistoryDatabaseProvider = rz1Var;
    }

    public static pk1 create(rz1 rz1Var) {
        return new PrivacySettingsFragment_MembersInjector(rz1Var);
    }

    public static void injectMHistoryDatabase(PrivacySettingsFragment privacySettingsFragment, HistoryDatabase historyDatabase) {
        privacySettingsFragment.mHistoryDatabase = historyDatabase;
    }

    public void injectMembers(PrivacySettingsFragment privacySettingsFragment) {
        injectMHistoryDatabase(privacySettingsFragment, (HistoryDatabase) this.mHistoryDatabaseProvider.get());
    }
}
