package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import acr.browser.lightning.view.IDMDownloadListener;
import android.content.Intent;
import android.text.TextUtils;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class oi implements y2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10734;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f10735;

    public /* synthetic */ oi(MaterialEditText materialEditText, int i2) {
        this.f10734 = i2;
        this.f10735 = materialEditText;
    }

    @Override // i.y2
    public final boolean onActivityResult(int i2, int i3, Intent intent) {
        boolean lambda$showMultiLinkDialog$39;
        boolean lambda$showAddDialog$197;
        boolean lambda$showAddDialog$21;
        boolean lambda$showLongPressImageDialog$18;
        boolean lambda$showDialog$7;
        int i4 = this.f10734;
        MaterialEditText materialEditText = this.f10735;
        if (i4 == 0) {
            lambda$showMultiLinkDialog$39 = BrowserActivity.lambda$showMultiLinkDialog$39(materialEditText, i2, i3, intent);
            return lambda$showMultiLinkDialog$39;
        }
        if (i4 == 1) {
            lambda$showAddDialog$197 = BrowserActivity.lambda$showAddDialog$197(materialEditText, i2, i3, intent);
            return lambda$showAddDialog$197;
        }
        if (i4 == 2) {
            lambda$showAddDialog$21 = IDMDownloadListener.lambda$showAddDialog$21(materialEditText, i2, i3, intent);
            return lambda$showAddDialog$21;
        }
        if (i4 != 3) {
            if (i4 != 4) {
                lambda$showDialog$7 = MultiPostSocialMediaDownloadDialog.lambda$showDialog$7(materialEditText, i2, i3, intent);
                return lambda$showDialog$7;
            }
            lambda$showLongPressImageDialog$18 = LightningDialogBuilder.lambda$showLongPressImageDialog$18(materialEditText, i2, i3, intent);
            return lambda$showLongPressImageDialog$18;
        }
        if (i2 != 123) {
            return false;
        }
        if (i3 != -1) {
            return true;
        }
        String stringExtra = intent.getStringExtra("result");
        if (TextUtils.isEmpty(stringExtra)) {
            return true;
        }
        materialEditText.setEnabled(true);
        materialEditText.setText(stringExtra);
        materialEditText.setSelection(materialEditText.length());
        t80.m9252().m9257().m7348(stringExtra);
        return true;
    }
}
