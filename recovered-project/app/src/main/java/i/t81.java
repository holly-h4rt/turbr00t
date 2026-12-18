package i;

import acr.browser.lightning.dialog.LightningDialogBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ArrayAdapter;
import com.rengwuxian.materialedittext.MaterialAutoCompleteTextView;
import com.rengwuxian.materialedittext.MaterialEditText;
import idm.internet.download.manager.backup.BackupRestoreActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class t81 implements View.OnFocusChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13866;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f13867;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f13868;

    public /* synthetic */ t81(KeyEvent.Callback callback, Object obj, int i2) {
        this.f13866 = i2;
        this.f13867 = callback;
        this.f13868 = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i2 = this.f13866;
        Object obj = this.f13868;
        KeyEvent.Callback callback = this.f13867;
        if (i2 == 0) {
            LightningDialogBuilder.lambda$showEditBookmarkDialog$2((MaterialAutoCompleteTextView) callback, (ArrayAdapter) obj, view, z);
            return;
        }
        if (i2 == 1) {
            LightningDialogBuilder.lambda$showAddBookmarkDialog$8((MaterialAutoCompleteTextView) callback, (ArrayAdapter) obj, view, z);
            return;
        }
        BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) callback;
        MaterialEditText materialEditText = (MaterialEditText) obj;
        int i3 = BackupRestoreActivity.f18095;
        backupRestoreActivity.m10934(materialEditText, (materialEditText.getInputType() & 144) == 144);
    }
}
