package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.bottomsheets.TranslationBottomSheet;
import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.search.SuggestionsAdapter;
import android.view.View;
import android.widget.TextView;
import com.rengwuxian.materialedittext.MaterialEditText;
import idm.internet.download.manager.userscript.activities.UserScriptPermissionActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ck2 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3770;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f3771;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f3772;

    public /* synthetic */ ck2(int i2, Object obj, Object obj2) {
        this.f3770 = i2;
        this.f3771 = obj;
        this.f3772 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f3770;
        Object obj = this.f3772;
        Object obj2 = this.f3771;
        if (i2 == 0) {
            ((SuggestionsAdapter) obj2).lambda$getView$1((BookMarkItem) obj, view);
            return;
        }
        if (i2 == 1) {
            ((TranslationBottomSheet) obj2).lambda$onSheetViewCreated$4((q) obj, view);
            return;
        }
        int i3 = 3;
        if (i2 != 2) {
            if (i2 != 3) {
                ((VideoPlayerOverlay) obj2).lambda$openEqualizer$80((TextView) obj, view);
                return;
            } else {
                UserScriptPermissionActivity.m10993(((w13) obj2).f15526, (MaterialEditText) obj);
                return;
            }
        }
        UserScriptPermissionActivity userScriptPermissionActivity = (UserScriptPermissionActivity) obj2;
        String str = (String) obj;
        userScriptPermissionActivity.f18315.remove(str);
        userScriptPermissionActivity.f18314.remove(str);
        userScriptPermissionActivity.f18309.remove(str);
        view.post(new ht2(userScriptPermissionActivity, i3));
    }
}
