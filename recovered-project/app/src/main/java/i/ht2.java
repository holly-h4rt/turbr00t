package i;

import acr.browser.lightning.activity.WebSiteSettingsActivity;
import acr.browser.lightning.view.TranslateBarView;
import android.content.Context;
import android.content.Intent;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.WebsiteDownloadLimit;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import idm.internet.download.manager.userscript.activities.UserScriptPermissionActivity;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ht2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6844;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f6845;

    public /* synthetic */ ht2(Object obj, int i2) {
        this.f6844 = i2;
        this.f6845 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f6844;
        Object obj = this.f6845;
        switch (i2) {
            case 0:
                ((TranslateBarView) obj).dismiss();
                return;
            case 1:
                ox0 ox0Var = (ox0) obj;
                d43.m4566(d43.f4112).m7591("tr_en", ox0Var.f10928);
                d43.m4566(d43.f4112).m7590("tr_tl", ox0Var.f10935);
                d43.m4566(d43.f4112).m7594(ox0Var.f10939, "tr_mode");
                d43.m4566(d43.f4112).m7590("tr_never_langs", ox0Var.f10940);
                return;
            case 2:
                UserScriptLogActivity userScriptLogActivity = (UserScriptLogActivity) obj;
                userScriptLogActivity.f18288 = 0L;
                userScriptLogActivity.m10990();
                return;
            case 3:
                ConcurrentHashMap concurrentHashMap = UserScriptPermissionActivity.f18308;
                ((UserScriptPermissionActivity) obj).m10996();
                return;
            case 4:
                j23 j23Var = (j23) obj;
                if (j23Var.f7536 || j23Var.f7537) {
                    return;
                }
                j23Var.f7537 = true;
                if (j23Var.f7534.post(j23Var)) {
                    return;
                }
                j23Var.f7537 = false;
                return;
            case 5:
                WebSiteSettingsActivity.lambda$onDestroy$4((WebsiteSettingsInfo) obj);
                return;
            case 6:
                int i3 = WebsiteDownloadLimit.f18038;
                d43.m4685(true);
                Context applicationContext = ((WebsiteDownloadLimit) obj).getApplicationContext();
                kr2 kr2Var = DownloadService.f17625;
                if (rz0.m9012(applicationContext)) {
                    Intent intent = new Intent(applicationContext, (Class<?>) DownloadService.class);
                    intent.setAction("com.turbr00t.idm:action_refresh_website_limit");
                    rz0.m9082(applicationContext, intent);
                    return;
                }
                return;
            default:
                ((WorkInitializer) obj).lambda$ensureContextsScheduled$1();
                return;
        }
    }
}
