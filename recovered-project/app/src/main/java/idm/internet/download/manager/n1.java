package idm.internet.download.manager;

import acr.browser.lightning.view.DismissListener;
import android.content.DialogInterface;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n1 extends DismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18220;

    public n1(MainActivity.a aVar) {
        this.f18220 = aVar;
    }

    @Override // acr.browser.lightning.view.DismissListener
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        this.f18220.m10806(false, true);
    }
}
