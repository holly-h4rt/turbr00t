package acr.browser.lightning.view;

import acr.browser.lightning.view.ServiceWorkerDownloadBridge;
import carbon.widget.CheckBox;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements li1, ServiceWorkerDownloadBridge.Callback {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f498;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f499;

    public /* synthetic */ d(Object obj, int i2) {
        this.f498 = i2;
        this.f499 = obj;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f498;
        Object obj = this.f499;
        if (i2 == 0) {
            ((c) obj).run();
        } else if (i2 != 1) {
            ((c) obj).run();
        } else {
            ((CheckBox) obj).setChecked(false);
        }
    }

    @Override // acr.browser.lightning.view.ServiceWorkerDownloadBridge.Callback
    public void onResult(ServiceWorkerDownloadBridge.Prepared prepared) {
        ((ServiceWorkerDownloadBridge.DirectContext) this.f499).lambda$onScope$1(prepared);
    }
}
