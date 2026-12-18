package i;

import android.app.Activity;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c03 extends jr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ UserScriptListActivity f3523;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c03(UserScriptListActivity userScriptListActivity, Activity activity) {
        super(activity);
        this.f3523 = userScriptListActivity;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        UserScriptListActivity userScriptListActivity = this.f3523;
        String str = null;
        String m4667 = d43.m4667(userScriptListActivity.getApplicationContext(), null);
        boolean m4277 = d43.m4277(m4667);
        AtomicReference atomicReference = this.f7957;
        if (m4277) {
            String m4687 = d43.m4687(m4667.trim(), false, false);
            if (d43.m4536(m4687, null, null, null).toLowerCase(Locale.ROOT).endsWith(".user.js")) {
                m4667 = p13.m8044(atomicReference, m4687);
                str = m4687;
            }
        }
        return p13.m8034(userScriptListActivity, m4667, str, this, atomicReference, null, k13.m6389(userScriptListActivity).m6425());
    }

    @Override // i.jr0
    public final void onSuccess2(Object obj) {
        int i2 = UserScriptListActivity.f18279;
        this.f3523.m10986(-1, (UserScript) obj);
    }
}
