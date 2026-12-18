package acr.browser.lightning.fragment;

import acr.browser.lightning.database.BookmarkManager;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class AccessibilitySettingsFragment_MembersInjector implements pk1 {
    private final rz1 mBookmarkManagerProvider;

    private AccessibilitySettingsFragment_MembersInjector(rz1 rz1Var) {
        this.mBookmarkManagerProvider = rz1Var;
    }

    public static pk1 create(rz1 rz1Var) {
        return new AccessibilitySettingsFragment_MembersInjector(rz1Var);
    }

    public static void injectMBookmarkManager(AccessibilitySettingsFragment accessibilitySettingsFragment, BookmarkManager bookmarkManager) {
        accessibilitySettingsFragment.mBookmarkManager = bookmarkManager;
    }

    public void injectMembers(AccessibilitySettingsFragment accessibilitySettingsFragment) {
        injectMBookmarkManager(accessibilitySettingsFragment, (BookmarkManager) this.mBookmarkManagerProvider.get());
    }
}
