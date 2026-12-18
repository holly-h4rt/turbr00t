package acr.browser.lightning.app;

import acr.browser.lightning.activity.IncognitoActivity;
import acr.browser.lightning.activity.MainActivity;
import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.bus.AppEvent;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.utils.MemoryLeakUtils;
import acr.browser.lightning.utils.WebUtils;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import i.c81;
import i.d43;
import i.e5;
import i.i81;
import i.k81;
import i.kr2;
import i.p2;
import i.p7;
import i.rz0;
import idm.internet.download.manager.DownloadService;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ActivityLifecycleListener implements Application.ActivityLifecycleCallbacks, i81, ViewTreeObserver.OnWindowFocusChangeListener {
    private static final String TAG = "ActivityLifecycle";
    private final AtomicBoolean appCreated = new AtomicBoolean(false);
    private final AtomicBoolean hasIncognitoBrowser = new AtomicBoolean(false);
    private final AtomicBoolean hasNormalBrowser = new AtomicBoolean(false);

    @Inject
    protected HistoryDatabase mHistoryDatabase;

    public ActivityLifecycleListener() {
        BrowserApp.getAppComponent().inject(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean;
        int i2;
        rz0.f13208++;
        rz0.f13200.put(activity, Boolean.TRUE);
        if (!(activity instanceof IncognitoActivity)) {
            if (activity instanceof MainActivity) {
                atomicBoolean = this.hasNormalBrowser;
            }
            if (this.appCreated.get()) {
                this.appCreated.set(true);
                try {
                    AtomicInteger atomicInteger = rz0.f13249;
                    if (atomicInteger.get() < 1) {
                        atomicInteger.set(PreferenceManager.getDefaultSharedPreferences(d43.f4112).getInt("key_app_possibly_killed_flag", 1));
                        if (atomicInteger.get() < 1) {
                            atomicInteger.set(1);
                        }
                    }
                    i2 = atomicInteger.get();
                } catch (Throwable unused) {
                    i2 = 1;
                }
                if (i2 == 3 || i2 == 2) {
                    rz0.m9048(false, false);
                    HistoryDatabase historyDatabase = this.mHistoryDatabase;
                    boolean z = i2 == 3;
                    try {
                        if (d43.m4567(activity).f11212) {
                            WebUtils.clearCache(new WebView(activity));
                        }
                        if (d43.m4567(activity).f11230 && historyDatabase != null) {
                            WebUtils.clearHistory(activity, historyDatabase);
                        }
                        if (d43.m4567(activity).f11222) {
                            WebUtils.clearCookies(activity);
                        }
                        if (d43.m4567(activity).f11241 || z) {
                            WebUtils.clearWebStorage();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                p7.m8078().m8122(new p2(activity, 1));
                return;
            }
            return;
        }
        atomicBoolean = this.hasIncognitoBrowser;
        atomicBoolean.set(true);
        if (this.appCreated.get()) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        AtomicBoolean atomicBoolean;
        rz0.f13200.remove(activity);
        int i2 = rz0.f13208;
        if (i2 > 0) {
            i2--;
            rz0.f13208 = i2;
        }
        if (i2 == 0 && rz0.f13201.get()) {
            rz0.f13209.post(new e5(9));
        }
        rz0.m9025(activity, activity.getClass().getName());
        try {
            if (!(activity instanceof IncognitoActivity)) {
                if (activity instanceof MainActivity) {
                    atomicBoolean = this.hasNormalBrowser;
                }
                MemoryLeakUtils.clearNextServedView(activity, BrowserApp.get(activity));
                return;
            }
            atomicBoolean = this.hasIncognitoBrowser;
            MemoryLeakUtils.clearNextServedView(activity, BrowserApp.get(activity));
            return;
        } catch (Throwable unused) {
            return;
        }
        atomicBoolean.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        String name = activity.getClass().getName();
        try {
            HashSet hashSet = rz0.f13205;
            synchronized (hashSet) {
                hashSet.add(name);
            }
            if (d43.m4567(activity).m7979(activity)) {
                kr2 kr2Var = DownloadService.f17625;
                Intent intent = new Intent();
                intent.setAction("com.turbr00t.idm:ACTION_APP_RESUMED_OVERLAY_UPDATE");
                activity.sendBroadcast(intent);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        activity.getWindow().getDecorView().getViewTreeObserver().addOnWindowFocusChangeListener(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getWindow().getDecorView().getViewTreeObserver().removeOnWindowFocusChangeListener(this);
        rz0.m9025(activity, activity.getClass().getName());
    }

    @Override // i.i81
    public void onStateChanged(k81 k81Var, c81 c81Var) {
        int m8982;
        if (this.appCreated.get()) {
            if (this.hasNormalBrowser.get() || this.hasIncognitoBrowser.get()) {
                rz0.m9048(c81Var == c81.ON_STOP, this.hasIncognitoBrowser.get());
            } else {
                rz0.m9048(false, false);
            }
        }
        if (c81Var != c81.ON_START) {
            if (c81Var == c81.ON_STOP) {
                rz0.f13230.set(false);
                try {
                    BrowserApp.getBus(d43.f4112).m7683(new AppEvent.Minimized());
                } catch (Throwable unused) {
                }
                rz0.f13238 = Integer.valueOf(rz0.m8982(null));
                return;
            }
            return;
        }
        rz0.f13230.set(true);
        try {
            BrowserApp.getBus(d43.f4112).m7683(new AppEvent.Maximized());
        } catch (Throwable unused2) {
        }
        Integer num = rz0.f13238;
        rz0.f13238 = null;
        if (num == null || num.intValue() <= 0 || (m8982 = rz0.m8982(null)) <= 0) {
            return;
        }
        for (int intValue = num.intValue(); intValue < m8982; intValue += 8) {
            if (intValue > 0 && (intValue & 7) == 1) {
                rz0.f13236.add(Integer.valueOf(intValue));
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public void onWindowFocusChanged(boolean z) {
        if (z) {
            PasswordManagerActivity.clearExpiredPasswordClipboard(d43.f4112);
        }
    }
}
