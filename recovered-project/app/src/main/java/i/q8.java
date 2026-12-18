package i;

import android.app.Dialog;
import android.os.Bundle;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class q8 extends androidx.fragment.app.g {
    @Override // androidx.fragment.app.g
    public Dialog onCreateDialog(Bundle bundle) {
        return new p8(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.g
    public void setupDialog(Dialog dialog, int i2) {
        if (!(dialog instanceof p8)) {
            super.setupDialog(dialog, i2);
            return;
        }
        p8 p8Var = (p8) dialog;
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        p8Var.supportRequestWindowFeature(1);
    }
}
