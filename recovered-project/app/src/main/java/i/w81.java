package i;

import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import android.app.Activity;
import android.content.DialogInterface;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class w81 implements DialogInterface.OnShowListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15602;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Activity f15603;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f15604;

    public /* synthetic */ w81(Activity activity, MaterialEditText materialEditText, int i2) {
        this.f15602 = i2;
        this.f15603 = activity;
        this.f15604 = materialEditText;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i2 = this.f15602;
        MaterialEditText materialEditText = this.f15604;
        Activity activity = this.f15603;
        if (i2 != 0) {
            MultiPostSocialMediaDownloadDialog.lambda$showDialog$8(activity, materialEditText, dialogInterface);
        } else {
            LightningDialogBuilder.lambda$showLongPressImageDialog$19(activity, materialEditText, dialogInterface);
        }
    }
}
