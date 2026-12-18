package idm.internet.download.manager;

import acr.browser.lightning.view.DismissListener;
import android.content.DialogInterface;
import idm.internet.download.manager.MainActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u0 extends DismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f18275;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18276;

    public u0(MainActivity.a aVar, AtomicBoolean atomicBoolean) {
        this.f18276 = aVar;
        this.f18275 = atomicBoolean;
    }

    @Override // acr.browser.lightning.view.DismissListener
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        if (this.f18275.get()) {
            return;
        }
        this.f18276.m10806(false, true);
    }
}
