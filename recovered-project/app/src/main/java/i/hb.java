package i;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import idm.internet.download.manager.Downloader;
import java.util.function.Predicate;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hb implements Runnable, Application.ActivityLifecycleCallbacks {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final long f6545 = SystemClock.uptimeMillis();

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Activity f6546;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public xa f6547;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Application f6548;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f6549;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Predicate f6550;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f6551;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f6552;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f6553;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f6554;

    public hb(Downloader downloader, String str, String str2, y3 y3Var, xa xaVar) {
        Application application = downloader.getApplication();
        this.f6548 = application;
        this.f6546 = downloader;
        this.f6549 = str;
        this.f6551 = str2;
        this.f6550 = y3Var;
        this.f6547 = xaVar;
        application.registerActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (activity == this.f6546) {
            m5789();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (activity == this.f6546 && activity.isFinishing()) {
            m5789();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (activity == this.f6546) {
            this.f6552 = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (activity == this.f6546 && activity.isFinishing()) {
            m5789();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
    
        if (r4.f6550.test(r0) == false) goto L7;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str = this.f6549;
        String str2 = this.f6551;
        try {
            if (!d43.m4749(str)) {
            }
            str = str2;
            str2 = str;
        } catch (RuntimeException unused) {
        }
        p7.m8078().m8117(new z4(4, this, str2));
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5789() {
        this.f6546 = null;
        this.f6547 = null;
        this.f6548.unregisterActivityLifecycleCallbacks(this);
    }
}
