package i;

import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.core.Pair;
import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.UserScript;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class vy0 implements n9 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Activity f15485;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15486;

    public /* synthetic */ vy0(Activity activity, int i2) {
        this.f15486 = i2;
        this.f15485 = activity;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f15486;
        Activity activity = this.f15485;
        if (i2 != 0) {
            PreviewBottomSheet.lambda$shouldOverrideLoading$29(activity, (UserScript) obj);
            return;
        }
        Pair pair = (Pair) obj;
        String m4251 = pair != null ? d43.m4251((String) pair.getValue(), "\"") : null;
        if (TextUtils.isEmpty(m4251)) {
            he0.m5796(((mi1) pair.getKey()).f9645, activity.getString(R.string.token_not_found_login_and_try_again), 5000).show();
        } else {
            d43.m4567(activity).m7966(m4251);
            ((DialogInterface) pair.getKey()).dismiss();
        }
    }
}
