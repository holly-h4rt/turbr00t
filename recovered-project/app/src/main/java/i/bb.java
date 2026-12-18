package i;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.rengwuxian.materialedittext.MaterialEditText;
import idm.internet.download.manager.backup.BackupRestoreActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bb implements TextWatcher {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3107;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TextView f3108;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f3109;

    public bb(MaterialEditText materialEditText, ur2 ur2Var) {
        this.f3107 = 2;
        this.f3108 = materialEditText;
        this.f3109 = ur2Var;
    }

    public /* synthetic */ bb(Object obj, TextView textView, int i2) {
        this.f3107 = i2;
        this.f3109 = obj;
        this.f3108 = textView;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    private final void m3721(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    private final void m3722(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m3723(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    private final void m3724(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    private final void m3725(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m3726(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m3727(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m3728(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ur2 ur2Var;
        int i2 = this.f3107;
        TextView textView = this.f3108;
        Object obj = this.f3109;
        if (i2 == 0) {
            ib ibVar = (ib) obj;
            rz0.m9079(ibVar.f7145, textView, editable);
            if (ibVar.f7131.isProgrammaticChange()) {
                return;
            }
            ibVar.f7139.set(true);
            return;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                wr2 wr2Var = (wr2) obj;
                if (wr2Var.f15885 == null || ((MaterialEditText) textView).isProgrammaticChange()) {
                    return;
                } else {
                    ur2Var = wr2Var.f15885;
                }
            } else if (((MaterialEditText) textView).isProgrammaticChange()) {
                return;
            } else {
                ur2Var = (ur2) obj;
            }
            ur2Var.m9544(editable.toString().trim());
            return;
        }
        BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) obj;
        int i3 = BackupRestoreActivity.f18095;
        backupRestoreActivity.m10956();
        MaterialEditText materialEditText = (MaterialEditText) textView;
        if (materialEditText == backupRestoreActivity.f18132 || materialEditText == backupRestoreActivity.f18136 || materialEditText == backupRestoreActivity.f18133 || materialEditText == backupRestoreActivity.f18131) {
            backupRestoreActivity.f18142.remove(3);
            backupRestoreActivity.m10955();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
