package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.dialog.IActionableDialogStringResProvider;
import android.content.Context;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y50 implements IActionableDialogStringResProvider {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ MyAppCompatActivity f16563;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f16564;

    public /* synthetic */ y50(MyAppCompatActivity myAppCompatActivity, int i2) {
        this.f16564 = i2;
        this.f16563 = myAppCompatActivity;
    }

    @Override // acr.browser.lightning.dialog.IActionableDialogStringResProvider
    public final CharSequence getActionText(Context context) {
        return this.f16563.getString(this.f16564 != 0 ? R.string.action_delete : R.string.action_import);
    }

    @Override // acr.browser.lightning.dialog.IActionableDialogStringResProvider
    public final CharSequence getConfirmationText(Context context, int i2) {
        int i3 = this.f16564;
        MyAppCompatActivity myAppCompatActivity = this.f16563;
        return i3 != 0 ? myAppCompatActivity.getString(R.string.delete_x_records, Integer.valueOf(i2)) : myAppCompatActivity.getString(R.string.import_x_records, Integer.valueOf(i2));
    }

    @Override // acr.browser.lightning.dialog.IActionableDialogStringResProvider
    public final CharSequence getNothingText(Context context) {
        int i2 = this.f16564;
        MyAppCompatActivity myAppCompatActivity = this.f16563;
        return i2 != 0 ? myAppCompatActivity.getString(R.string.nothing_to_delete) : myAppCompatActivity.getString(R.string.nothing_to_x, myAppCompatActivity.getString(R.string.action_import));
    }
}
