package acr.browser.lightning.search;

import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.database.HistoryDatabase;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class SuggestionsAdapter_MembersInjector implements pk1 {
    private final rz1 mBookmarkManagerProvider;
    private final rz1 mDatabaseHandlerProvider;

    private SuggestionsAdapter_MembersInjector(rz1 rz1Var, rz1 rz1Var2) {
        this.mDatabaseHandlerProvider = rz1Var;
        this.mBookmarkManagerProvider = rz1Var2;
    }

    public static pk1 create(rz1 rz1Var, rz1 rz1Var2) {
        return new SuggestionsAdapter_MembersInjector(rz1Var, rz1Var2);
    }

    public static void injectMBookmarkManager(SuggestionsAdapter suggestionsAdapter, BookmarkManager bookmarkManager) {
        suggestionsAdapter.mBookmarkManager = bookmarkManager;
    }

    public static void injectMDatabaseHandler(SuggestionsAdapter suggestionsAdapter, HistoryDatabase historyDatabase) {
        suggestionsAdapter.mDatabaseHandler = historyDatabase;
    }

    public void injectMembers(SuggestionsAdapter suggestionsAdapter) {
        injectMDatabaseHandler(suggestionsAdapter, (HistoryDatabase) this.mDatabaseHandlerProvider.get());
        injectMBookmarkManager(suggestionsAdapter, (BookmarkManager) this.mBookmarkManagerProvider.get());
    }
}
