package acr.browser.lightning.fragment;

import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import i.ol;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class BookmarksFragment_MembersInjector implements pk1 {
    private final rz1 mBookmarkManagerProvider;
    private final rz1 mBookmarksDialogBuilderProvider;
    private final rz1 mEventBusProvider;

    private BookmarksFragment_MembersInjector(rz1 rz1Var, rz1 rz1Var2, rz1 rz1Var3) {
        this.mBookmarkManagerProvider = rz1Var;
        this.mEventBusProvider = rz1Var2;
        this.mBookmarksDialogBuilderProvider = rz1Var3;
    }

    public static pk1 create(rz1 rz1Var, rz1 rz1Var2, rz1 rz1Var3) {
        return new BookmarksFragment_MembersInjector(rz1Var, rz1Var2, rz1Var3);
    }

    public static void injectMBookmarkManager(BookmarksFragment bookmarksFragment, BookmarkManager bookmarkManager) {
        bookmarksFragment.mBookmarkManager = bookmarkManager;
    }

    public static void injectMBookmarksDialogBuilder(BookmarksFragment bookmarksFragment, LightningDialogBuilder lightningDialogBuilder) {
        bookmarksFragment.mBookmarksDialogBuilder = lightningDialogBuilder;
    }

    public static void injectMEventBus(BookmarksFragment bookmarksFragment, ol olVar) {
        bookmarksFragment.mEventBus = olVar;
    }

    public void injectMembers(BookmarksFragment bookmarksFragment) {
        injectMBookmarkManager(bookmarksFragment, (BookmarkManager) this.mBookmarkManagerProvider.get());
        injectMEventBus(bookmarksFragment, (ol) this.mEventBusProvider.get());
        injectMBookmarksDialogBuilder(bookmarksFragment, (LightningDialogBuilder) this.mBookmarksDialogBuilderProvider.get());
    }
}
