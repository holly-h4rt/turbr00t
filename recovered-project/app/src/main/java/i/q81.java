package i;

import acr.browser.lightning.view.LightningView;
import android.content.DialogInterface;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class q81 implements DialogInterface.OnDismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12084;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ LightningView.HideElementLongPressAction f12085;

    public /* synthetic */ q81(LightningView.HideElementLongPressAction hideElementLongPressAction, int i2) {
        this.f12084 = i2;
        this.f12085 = hideElementLongPressAction;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.f12084;
        LightningView.HideElementLongPressAction hideElementLongPressAction = this.f12085;
        if (i2 == 0) {
            hideElementLongPressAction.dismiss();
        } else if (i2 != 1) {
            hideElementLongPressAction.dismiss();
        } else {
            hideElementLongPressAction.dismiss();
        }
    }
}
