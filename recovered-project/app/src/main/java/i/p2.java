package i;

import acr.browser.lightning.app.ActivityLifecycleListener;
import android.app.Activity;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class p2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11473;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Activity f11474;

    public /* synthetic */ p2(Activity activity, int i2) {
        this.f11473 = i2;
        this.f11474 = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f11473;
        Activity activity = this.f11474;
        if (i2 != 0) {
            if (i2 != 1) {
                idm.internet.download.manager.a.f18048.remove(activity);
                return;
            } else {
                ActivityLifecycleListener.m1180(activity);
                return;
            }
        }
        if (activity.isFinishing()) {
            return;
        }
        Method method = s2.f13271;
        activity.recreate();
    }
}
