package i;

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o30 implements DialogInterface.OnDismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ androidx.fragment.app.g f10520;

    public o30(androidx.fragment.app.g gVar) {
        this.f10520 = gVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Dialog dialog;
        Dialog dialog2;
        androidx.fragment.app.g gVar = this.f10520;
        dialog = gVar.mDialog;
        if (dialog != null) {
            dialog2 = gVar.mDialog;
            gVar.onDismiss(dialog2);
        }
    }
}
