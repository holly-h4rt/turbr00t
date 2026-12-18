package acr.browser.lightning.fragment;

import acr.browser.lightning.database.BookmarkManager;
import i.ol;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class BookmarkSettingsFragment_MembersInjector implements pk1 {
    private final rz1 mBookmarkManagerProvider;
    private final rz1 mEventBusProvider;

    private BookmarkSettingsFragment_MembersInjector(rz1 rz1Var, rz1 rz1Var2) {
        this.mBookmarkManagerProvider = rz1Var;
        this.mEventBusProvider = rz1Var2;
    }

    public static pk1 create(rz1 rz1Var, rz1 rz1Var2) {
        return new BookmarkSettingsFragment_MembersInjector(rz1Var, rz1Var2);
    }

    public static void injectMBookmarkManager(BookmarkSettingsFragment bookmarkSettingsFragment, BookmarkManager bookmarkManager) {
        bookmarkSettingsFragment.mBookmarkManager = bookmarkManager;
    }

    public static void injectMEventBus(BookmarkSettingsFragment bookmarkSettingsFragment, ol olVar) {
        bookmarkSettingsFragment.mEventBus = olVar;
    }

    public void injectMembers(BookmarkSettingsFragment bookmarkSettingsFragment) {
        injectMBookmarkManager(bookmarkSettingsFragment, (BookmarkManager) this.mBookmarkManagerProvider.get());
        injectMEventBus(bookmarkSettingsFragment, (ol) this.mEventBusProvider.get());
    }
}
