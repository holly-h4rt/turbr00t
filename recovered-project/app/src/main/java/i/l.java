package i;

import android.app.Activity;
import com.google.android.material.bottomsheet.BottomSheetDialog;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l extends BottomSheetDialog {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ r f8719;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r rVar, Activity activity, int i2) {
        super(activity, i2);
        this.f8719 = rVar;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        BottomSheetDialog bottomSheetDialog;
        r rVar = this.f8719;
        bottomSheetDialog = rVar.activeDialog;
        if (bottomSheetDialog != this || isShowing()) {
            super.cancel();
        } else {
            rVar.dismissRequested = true;
            rVar.onCancel(this);
        }
    }

    @Override // i.p8, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        BottomSheetDialog bottomSheetDialog;
        r rVar = this.f8719;
        bottomSheetDialog = rVar.activeDialog;
        if (bottomSheetDialog != this || isShowing()) {
            super.dismiss();
        } else {
            rVar.dismissRequested = true;
        }
    }

    @Override // i.ut, android.app.Dialog
    public final void onBackPressed() {
        q qVar;
        r rVar = this.f8719;
        if (rVar.isDisableBackPress()) {
            return;
        }
        qVar = rVar.activeSheetContext;
        if (qVar == null || !rVar.onSheetBackPressed(qVar)) {
            super.onBackPressed();
        }
    }
}
