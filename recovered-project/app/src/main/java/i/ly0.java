package i;

import acr.browser.lightning.database.passwords.PasswordDatabase;
import acr.browser.lightning.database.passwords.PasswordEntry;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class ly0 implements nz0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9194;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PasswordEntry f9195;

    public /* synthetic */ ly0(int i2, PasswordEntry passwordEntry) {
        this.f9194 = i2;
        this.f9195 = passwordEntry;
    }

    @Override // i.nz0
    /* renamed from: ۦۖ۠ */
    public final Object mo6371(PasswordDatabase passwordDatabase) {
        int i2 = this.f9194;
        PasswordEntry passwordEntry = this.f9195;
        return i2 != 0 ? Long.valueOf(passwordDatabase.insertPassword(passwordEntry)) : Integer.valueOf(passwordDatabase.updatePassword(passwordEntry));
    }
}
