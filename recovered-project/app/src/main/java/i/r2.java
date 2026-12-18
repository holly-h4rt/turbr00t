package i;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r2 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Object f12672;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Activity f12673;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f12675;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f12674 = false;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f12670 = false;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f12671 = false;

    public r2(Activity activity) {
        this.f12673 = activity;
        this.f12675 = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f12673 == activity) {
            this.f12673 = null;
            this.f12670 = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f12670 || this.f12671 || this.f12674) {
            return;
        }
        Object obj = this.f12672;
        try {
            Object obj2 = s2.f13277.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f12675) {
                s2.f13274.postAtFrontOfQueue(new xq0(3, s2.f13275.get(activity), obj2));
                this.f12671 = true;
                this.f12672 = null;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f12673 == activity) {
            this.f12674 = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
