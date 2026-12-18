package i;

import acr.browser.lightning.view.ESearchView;
import androidx.appcompat.widget.SearchView;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i03 implements SearchView.OnQueryTextListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ UserScriptLogActivity f6952;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ESearchView f6953;

    public i03(UserScriptLogActivity userScriptLogActivity, ESearchView eSearchView) {
        this.f6952 = userScriptLogActivity;
        this.f6953 = eSearchView;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextChange(String str) {
        if (!this.f6953.isProgrammaticCollapse()) {
            UserScriptLogActivity userScriptLogActivity = this.f6952;
            if (!d43.m4681(str, userScriptLogActivity.f18293)) {
                userScriptLogActivity.f18293 = str;
                userScriptLogActivity.f18300.m6662();
            }
        }
        return true;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextSubmit(String str) {
        if (!this.f6953.isProgrammaticCollapse()) {
            UserScriptLogActivity userScriptLogActivity = this.f6952;
            if (!d43.m4681(str, userScriptLogActivity.f18293)) {
                userScriptLogActivity.f18293 = str;
                userScriptLogActivity.f18300.m6662();
            }
        }
        return true;
    }
}
