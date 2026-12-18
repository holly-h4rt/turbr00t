package i;

import acr.browser.lightning.view.DismissListener;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import idm.internet.download.manager.IDMSettingsActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k60 extends DismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8221;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f8222;

    public /* synthetic */ k60(Object obj, int i2) {
        this.f8221 = i2;
        this.f8222 = obj;
    }

    @Override // acr.browser.lightning.view.DismissListener
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        vw0 vw0Var;
        ComponentCallbacks2 componentCallbacks2;
        int i2 = this.f8221;
        Object obj = this.f8222;
        switch (i2) {
            case 0:
                vw0Var = (IDMSettingsActivity) obj;
                vw0Var.setActivityResultListener(null);
            case 1:
                componentCallbacks2 = (Activity) obj;
                break;
            case 2:
                ((mb0) obj).run();
                return;
            case 3:
                ((ry0) obj).run();
                return;
            case 4:
                vw0Var = ((r11) obj).f12654;
                vw0Var.setActivityResultListener(null);
            case 5:
                fc1 fc1Var = (fc1) obj;
                p80 p80Var = fc1Var.f5508;
                if (p80Var != null) {
                    p80Var.onDismiss();
                }
                fc1Var.f5509.f16181 = null;
                fc1Var.f5501.clear();
                fc1Var.f5508 = null;
                fc1Var.f5518 = null;
                return;
            case 6:
                ((zd1) obj).run();
                return;
            case 7:
                ((mi1) obj).dismiss();
                return;
            case 8:
                componentCallbacks2 = (Activity) ((fc0) obj).f5499;
                if (!(componentCallbacks2 instanceof vw0)) {
                    return;
                }
                break;
            default:
                ((b71) obj).m3688();
                return;
        }
        vw0Var = (vw0) componentCallbacks2;
        vw0Var.setActivityResultListener(null);
    }
}
