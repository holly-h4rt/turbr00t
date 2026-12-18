package idm.internet.download.manager;

import acr.browser.lightning.view.DismissListener;
import android.content.DialogInterface;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n extends DismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ z f18217;

    public n(z zVar) {
        this.f18217 = zVar;
    }

    @Override // acr.browser.lightning.view.DismissListener
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        this.f18217.f18363.m10806(false, true);
    }
}
