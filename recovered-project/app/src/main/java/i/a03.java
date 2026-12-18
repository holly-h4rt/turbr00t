package i;

import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a03 extends bb1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2466;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f2467;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ UserScriptListActivity f2468;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a03(UserScriptListActivity userScriptListActivity, UserScriptListActivity userScriptListActivity2, ArrayList arrayList, int i2) {
        super(userScriptListActivity2);
        this.f2466 = i2;
        this.f2468 = userScriptListActivity;
        this.f2467 = arrayList;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f2466;
        ArrayList arrayList = this.f2467;
        UserScriptListActivity userScriptListActivity = this.f2468;
        if (i2 != 0) {
            if (!k13.m6389(userScriptListActivity.getApplicationContext()).m6454(arrayList, false)) {
                throw new Exception(userScriptListActivity.getString(R.string.userscripts_save_failed));
            }
        } else if (!k13.m6389(userScriptListActivity.getApplicationContext()).m6454(arrayList, true)) {
            throw new Exception(userScriptListActivity.getString(R.string.userscripts_save_failed));
        }
        return null;
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        this.f2468.refreshData();
    }
}
