package acr.browser.lightning.activity;

import acr.browser.lightning.database.BookmarkManager;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ShortcutMenuStripSettingsActivity_MembersInjector implements pk1 {
    private final rz1 mBookmarkManagerProvider;

    private ShortcutMenuStripSettingsActivity_MembersInjector(rz1 rz1Var) {
        this.mBookmarkManagerProvider = rz1Var;
    }

    public static pk1 create(rz1 rz1Var) {
        return new ShortcutMenuStripSettingsActivity_MembersInjector(rz1Var);
    }

    public static void injectMBookmarkManager(ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity, BookmarkManager bookmarkManager) {
        shortcutMenuStripSettingsActivity.mBookmarkManager = bookmarkManager;
    }

    public void injectMembers(ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity) {
        injectMBookmarkManager(shortcutMenuStripSettingsActivity, (BookmarkManager) this.mBookmarkManagerProvider.get());
    }
}
