package i;

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n30 implements DialogInterface.OnCancelListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ androidx.fragment.app.g f9975;

    public n30(androidx.fragment.app.g gVar) {
        this.f9975 = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Dialog dialog;
        Dialog dialog2;
        androidx.fragment.app.g gVar = this.f9975;
        dialog = gVar.mDialog;
        if (dialog != null) {
            dialog2 = gVar.mDialog;
            gVar.onCancel(dialog2);
        }
    }
}
