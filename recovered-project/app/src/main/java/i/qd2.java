package i;

import android.webkit.ServiceWorkerController;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class qd2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final fd1 f12262;

    static {
        fd1 fd1Var = new fd1(12, false);
        ga3.f6058.getClass();
        ServiceWorkerController serviceWorkerController = ServiceWorkerController.getInstance();
        fd1Var.f5530 = serviceWorkerController;
        fd1Var.f5531 = null;
        if (serviceWorkerController == null) {
            serviceWorkerController = ServiceWorkerController.getInstance();
            fd1Var.f5530 = serviceWorkerController;
        }
        serviceWorkerController.getServiceWorkerWebSettings();
        f12262 = fd1Var;
    }
}
