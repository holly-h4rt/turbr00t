package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import acr.browser.lightning.dialog.ReorderableSelectableMenuDialog;
import acr.browser.lightning.fragment.GeneralSettingsFragment;
import android.content.DialogInterface;
import androidx.biometric.internal.ui.FingerprintDialogActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class gk0 implements DialogInterface.OnCancelListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6209;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f6210;

    public /* synthetic */ gk0(Object obj, int i2) {
        this.f6209 = i2;
        this.f6210 = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i2 = this.f6209;
        Object obj = this.f6210;
        switch (i2) {
            case 0:
                int i3 = FingerprintDialogActivity.f623;
                zh2 zh2Var = ((FingerprintDialogActivity) obj).m2125().f11724;
                Boolean bool = Boolean.TRUE;
                zh2Var.getClass();
                zh2Var.m10366(null, bool);
                return;
            case 1:
                ((GeneralSettingsFragment) obj).lambda$getFlashChoice$4(dialogInterface);
                return;
            case 2:
                p80 p80Var = ((fc1) obj).f5508;
                if (p80Var != null) {
                    p80Var.onCancel();
                    return;
                }
                return;
            case 3:
                ((kg1) obj).f8425.set(true);
                return;
            case 4:
                ((nk1) ((fc0) obj).f5495).onFinish(false);
                return;
            case 5:
                ((MultiPostSocialMediaDownloadDialog) obj).lambda$showDialog$9(dialogInterface);
                return;
            case 6:
                ReorderableSelectableDialog.m1525((ReorderableSelectableDialog) obj, dialogInterface);
                return;
            case 7:
                ((ReorderableSelectableMenuDialog) obj).lambda$show$4(dialogInterface);
                return;
            default:
                ((VideoPlayerOverlay) obj).lambda$loadSubtitleFromUri$37(dialogInterface);
                return;
        }
    }
}
