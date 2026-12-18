package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class tc1 implements n9 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ int f13965;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f13966;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ MyAppCompatActivity f13967;

    public /* synthetic */ tc1(MyAppCompatActivity myAppCompatActivity, int i2, int i3) {
        this.f13966 = i3;
        this.f13967 = myAppCompatActivity;
        this.f13965 = i2;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f13966;
        int i3 = this.f13965;
        MyAppCompatActivity myAppCompatActivity = this.f13967;
        if (i2 != 0) {
            int i4 = UserScriptListActivity.f18279;
            p7.m8078().m8122(new zz2((UserScriptListActivity) myAppCompatActivity, (UserScript) obj, i3));
        } else {
            int i5 = MainActivity.f17890;
            ng1 ng1Var = new ng1((MainActivity) myAppCompatActivity, ((Boolean) obj).booleanValue(), 0);
            ng1Var.f10240 = i3 == 151;
            ng1Var.execute();
        }
    }
}
