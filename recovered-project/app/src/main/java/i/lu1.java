package i;

import acr.browser.lightning.database.passwords.PasswordDatabase;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class lu1 implements DatabaseErrorHandler {
    @Override // android.database.DatabaseErrorHandler
    public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
        PasswordDatabase.lambda$static$0(sQLiteDatabase);
    }
}
