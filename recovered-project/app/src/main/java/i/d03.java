package i;

import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d03 extends jr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ UserScript f3961;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ int f3962;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ UserScriptListActivity f3963;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d03(UserScriptListActivity userScriptListActivity, UserScriptListActivity userScriptListActivity2, UserScript userScript, int i2) {
        super(userScriptListActivity2);
        this.f3963 = userScriptListActivity;
        this.f3961 = userScript;
        this.f3962 = i2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        AtomicReference atomicReference = this.f7957;
        UserScriptListActivity userScriptListActivity = this.f3963;
        UserScript userScript = this.f3961;
        UserScript m3613 = b23.m3613(userScriptListActivity, userScript, this, atomicReference);
        return m3613 != null ? m3613 : userScript;
    }

    @Override // i.jr0
    public final void onSuccess2(Object obj) {
        UserScript userScript = (UserScript) obj;
        UserScriptListActivity userScriptListActivity = this.f3963;
        UserScript userScript2 = this.f3961;
        if (userScript == userScript2 || ((userScript2.getSourceContentHash() != null && userScript2.getSourceContentHash().equals(userScript.getSourceContentHash())) || (userScript2.getScriptHash() != null && userScript2.getScriptHash().equals(userScript.getScriptHash())))) {
            d43.m4244(userScriptListActivity, userScriptListActivity.getString(R.string.script_is_up_to_date), 1);
            return;
        }
        userScript2.copyFieldsOnUpdate(userScript);
        int i2 = UserScriptListActivity.f18279;
        userScriptListActivity.m10986(this.f3962, userScript);
    }
}
