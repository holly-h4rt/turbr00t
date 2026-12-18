package i;

import android.text.Editable;
import android.text.TextWatcher;
import com.rengwuxian.materialedittext.MaterialEditText;
import idm.internet.download.manager.backup.BackupRestoreActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pe implements TextWatcher {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f11656;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f11657;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ BackupRestoreActivity f11658;

    public pe(BackupRestoreActivity backupRestoreActivity, MaterialEditText materialEditText, int i2) {
        this.f11658 = backupRestoreActivity;
        this.f11656 = materialEditText;
        this.f11657 = i2;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i2 = BackupRestoreActivity.f18095;
        BackupRestoreActivity backupRestoreActivity = this.f11658;
        backupRestoreActivity.m10956();
        backupRestoreActivity.m10951(this.f11656, this.f11657);
        backupRestoreActivity.m10950();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
