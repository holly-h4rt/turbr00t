package acr.browser.lightning.database;

import android.content.Context;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class BookmarkManager_Factory implements rz1 {
    private final rz1 contextProvider;

    private BookmarkManager_Factory(rz1 rz1Var) {
        this.contextProvider = rz1Var;
    }

    public static BookmarkManager_Factory create(rz1 rz1Var) {
        return new BookmarkManager_Factory(rz1Var);
    }

    public static BookmarkManager newInstance(Context context) {
        return new BookmarkManager(context);
    }

    @Override // javax.inject.Provider
    public BookmarkManager get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
