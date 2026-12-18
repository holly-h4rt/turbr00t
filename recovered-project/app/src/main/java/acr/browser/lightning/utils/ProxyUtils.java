package acr.browser.lightning.utils;

import acr.browser.lightning.app.BrowserApp;
import android.app.Activity;
import i.b23;
import i.d43;
import i.j01;
import i.ol;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* compiled from: RBMods */
@Singleton
/* loaded from: classes.dex */
public class ProxyUtils {
    private final AtomicBoolean initiated = new AtomicBoolean(false);

    @Inject
    ol mBus;

    @Inject
    public ProxyUtils() {
        BrowserApp.getAppComponent().inject(this);
    }

    private void initializeProxy(Activity activity) {
        int i2 = 0;
        j01 j01Var = d43.m4561(activity.getApplicationContext(), false).f11073;
        String str = (j01Var == null || !j01Var.m6181()) ? null : j01Var.f7483;
        if (j01Var != null && j01Var.m6181()) {
            i2 = j01Var.f7485;
        }
        if (d43.m4749(str) || i2 <= 0) {
            return;
        }
        try {
            b23.m3655(activity.getApplicationContext(), str, i2, j01Var);
        } catch (Throwable unused) {
        }
    }

    public void resetInitialization() {
        this.initiated.set(false);
    }

    public void updateProxySettings(Activity activity, boolean z) {
        if (!this.initiated.get() || z) {
            this.initiated.set(true);
            if (d43.m4567(activity).f11258) {
                initializeProxy(activity);
                return;
            }
            try {
                b23.m3631(activity.getApplicationContext(), BrowserApp.class.getName());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
