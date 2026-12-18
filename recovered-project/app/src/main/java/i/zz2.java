package i;

import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.Collections;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class zz2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17530 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ UserScriptListActivity f17531;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ UserScript f17532;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f17533;

    public /* synthetic */ zz2(UserScriptListActivity userScriptListActivity, int i2, UserScript userScript) {
        this.f17531 = userScriptListActivity;
        this.f17533 = i2;
        this.f17532 = userScript;
    }

    public /* synthetic */ zz2(UserScriptListActivity userScriptListActivity, UserScript userScript, int i2) {
        this.f17531 = userScriptListActivity;
        this.f17532 = userScript;
        this.f17533 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f17530;
        UserScript userScript = this.f17532;
        int i3 = this.f17533;
        UserScriptListActivity userScriptListActivity = this.f17531;
        if (i2 == 0) {
            int i4 = UserScriptListActivity.f18279;
            try {
                if (!k13.m6389(userScriptListActivity.getApplicationContext()).m6459(Collections.singletonList(userScript))) {
                    throw new Exception(userScriptListActivity.getString(R.string.userscripts_save_failed));
                }
                p7.m8078().m8117(new zz2(userScriptListActivity, i3, userScript));
                return;
            } catch (Exception e) {
                d43.m4243(userScriptListActivity, e);
                return;
            }
        }
        int i5 = UserScriptListActivity.f18279;
        if (userScriptListActivity.isFinishing() || userScriptListActivity.isDestroyed()) {
            return;
        }
        userScriptListActivity.refreshData();
        d43.m4244(userScriptListActivity, userScriptListActivity.getActivity2().getString(i3 < 0 ? R.string.userscript_x_installed : R.string.userscript_x_updated, userScript.getName()), 1);
    }
}
