package i;

import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.LightningWebClient;
import android.R;
import android.app.Activity;
import android.view.View;
import android.webkit.WebView;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class se implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f13455;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f13456;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13457;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f13458;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f13459;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f13460;

    public /* synthetic */ se(int i2, LightningWebClient lightningWebClient, WebView webView, lz2 lz2Var, String str) {
        this.f13457 = 1;
        this.f13460 = lightningWebClient;
        this.f13459 = lz2Var;
        this.f13455 = str;
        this.f13458 = i2;
        this.f13456 = webView;
    }

    public /* synthetic */ se(MediaController mediaController, int i2, Object obj, Object obj2, Object obj3, int i3) {
        this.f13457 = i3;
        this.f13460 = mediaController;
        this.f13458 = i2;
        this.f13459 = obj;
        this.f13455 = obj2;
        this.f13456 = obj3;
    }

    public /* synthetic */ se(lz2 lz2Var, String str, String str2, String str3, int i2) {
        this.f13457 = 4;
        this.f13460 = lz2Var;
        this.f13459 = str;
        this.f13455 = str2;
        this.f13456 = str3;
        this.f13458 = i2;
    }

    public /* synthetic */ se(te teVar, mi1 mi1Var, int i2, ki2 ki2Var, cr crVar) {
        this.f13457 = 0;
        this.f13460 = teVar;
        this.f13459 = mi1Var;
        this.f13458 = i2;
        this.f13455 = ki2Var;
        this.f13456 = crVar;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [i.ef, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        Activity appActivity;
        View findViewById;
        int i2 = this.f13457;
        if (i2 == 0) {
            te teVar = (te) this.f13460;
            mi1 mi1Var = (mi1) this.f13459;
            int i3 = this.f13458;
            ki2 ki2Var = (ki2) this.f13455;
            cr crVar = (cr) this.f13456;
            mi1Var.dismiss();
            BackupRestoreActivity backupRestoreActivity = teVar.f14035;
            if (backupRestoreActivity.isFinishing()) {
                return;
            }
            ConcurrentHashMap concurrentHashMap = backupRestoreActivity.f18142;
            Integer valueOf = Integer.valueOf(i3);
            long currentTimeMillis = System.currentTimeMillis();
            ?? obj = new Object();
            obj.f5010 = currentTimeMillis;
            obj.f5009 = ki2Var;
            concurrentHashMap.put(valueOf, obj);
            backupRestoreActivity.m10953(crVar, ki2Var);
            return;
        }
        Object obj2 = this.f13460;
        if (i2 == 1) {
            ((LightningWebClient) obj2).lambda$applyCosmeticFiltersFromSnapshot$39((lz2) this.f13459, (String) this.f13455, this.f13458, (WebView) this.f13456);
            return;
        }
        if (i2 == 2) {
            ((MediaController) obj2).lambda$ensureMediaJsInitialized$22(this.f13458, (LightningView) this.f13459, (EWebView) this.f13455, (Runnable) this.f13456);
            return;
        }
        if (i2 == 3) {
            ((MediaController) obj2).lambda$scheduleOverlayMediaRetry$19(this.f13458, (VideoPlayerOverlay) this.f13459, (LightningView) this.f13455, (EWebView) this.f13456);
            return;
        }
        lz2 lz2Var = (lz2) obj2;
        String str = (String) this.f13459;
        String str2 = (String) this.f13455;
        String str3 = (String) this.f13456;
        int i4 = this.f13458;
        if (lz2Var.f9250 || i4 != lz2Var.f9260.get() || !lz2Var.f9254.isCurrentTab() || (appActivity = lz2Var.f9254.getAppActivity()) == null || appActivity.isFinishing() || (findViewById = appActivity.findViewById(R.id.content)) == null) {
            return;
        }
        he0.m5796(findViewById, appActivity.getString(com.turbr00t.idm.R.string.userscript_host_blocked_snackbar, str2, str3), 5000).setAction(com.turbr00t.idm.R.string.userscript_allow, new k4((Object) lz2Var, str, (Object) str3, 23)).show();
    }
}
