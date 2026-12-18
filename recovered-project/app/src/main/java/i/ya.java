package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.PinchWebview;
import android.content.DialogInterface;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class ya implements DialogInterface.OnShowListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16663;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f16664;

    public /* synthetic */ ya(Object obj, int i2) {
        this.f16663 = i2;
        this.f16664 = obj;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i2 = this.f16663;
        Object obj = this.f16664;
        try {
            if (i2 == 0) {
                ib ibVar = (ib) obj;
                ibVar.f7137.postDelayed(new n1(ibVar, 3), 10L);
            } else {
                if (i2 == 1) {
                    ((BrowserActivity) obj).lambda$openGrabber$134(dialogInterface);
                    return;
                }
                ((PinchWebview) obj).resumeTimers();
            }
        } catch (Throwable unused) {
        }
    }
}
