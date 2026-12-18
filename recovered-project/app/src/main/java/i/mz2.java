package i;

import android.view.View;
import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class mz2 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9944;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ sz2 f9945;

    public /* synthetic */ mz2(sz2 sz2Var, int i2) {
        this.f9944 = i2;
        this.f9945 = sz2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f9944;
        sz2 sz2Var = this.f9945;
        if (i2 == 0) {
            fd1 fd1Var = sz2Var.f13689;
            if (fd1Var != null) {
                UserScriptListActivity userScriptListActivity = (UserScriptListActivity) fd1Var.f5531;
                sz2 sz2Var2 = (sz2) fd1Var.f5530;
                int i3 = UserScriptListActivity.f18279;
                try {
                    rz0.m9028(userScriptListActivity, new x12(10, userScriptListActivity, sz2Var2), false, new String[]{"1dmus"});
                    return;
                } catch (Throwable th) {
                    d43.m4243(userScriptListActivity, th);
                    return;
                }
            }
            return;
        }
        if (i2 == 1) {
            fd1 fd1Var2 = sz2Var.f13689;
            if (fd1Var2 != null) {
                UserScriptListActivity userScriptListActivity2 = (UserScriptListActivity) fd1Var2.f5531;
                int i4 = UserScriptListActivity.f18279;
                ce ceVar = new ce(userScriptListActivity2, 11);
                Set set = idm.internet.download.manager.a.f18045;
                String m4667 = d43.m4667(d43.f4112, null);
                new ei1(userScriptListActivity2).autoDismiss(false).title(R.string.install_from_url).canceledOnTouchOutside(false).input((CharSequence) userScriptListActivity2.getString(R.string.enter_script_url), (CharSequence) (d43.m4277(m4667) ? m4667 : null), false, (hi1) new mw(20)).positiveText(R.string.install).negativeText(R.string.action_cancel).onNegative(new mw(15)).onPositive(new s4(14, userScriptListActivity2, ceVar)).show();
                return;
            }
            return;
        }
        if (i2 == 2) {
            fd1 fd1Var3 = sz2Var.f13689;
            if (fd1Var3 != null) {
                UserScriptListActivity userScriptListActivity3 = (UserScriptListActivity) fd1Var3.f5531;
                int i5 = UserScriptListActivity.f18279;
                new c03(userScriptListActivity3, userScriptListActivity3).execute();
                return;
            }
            return;
        }
        if (i2 == 3) {
            sz2Var.m9219(new oz2(3, R.string.userscript_sources), true);
        } else if (i2 != 4) {
            sz2Var.m9213();
        } else {
            sz2Var.dismiss();
        }
    }
}
