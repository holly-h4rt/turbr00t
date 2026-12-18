package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.LightningView;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class kj implements ii1, PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8445;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ LightningView f8446;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ List f8447;

    public /* synthetic */ kj(LightningView lightningView, List list, int i2) {
        this.f8445 = i2;
        this.f8446 = lightningView;
        this.f8447 = list;
    }

    public /* synthetic */ kj(List list, LightningView lightningView) {
        this.f8445 = 0;
        this.f8447 = list;
        this.f8446 = lightningView;
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean lambda$onForwardButtonLongPressed$161;
        boolean lambda$onBackButtonLongPressed$159;
        int i2 = this.f8445;
        List list = this.f8447;
        LightningView lightningView = this.f8446;
        if (i2 != 1) {
            lambda$onBackButtonLongPressed$159 = BrowserActivity.lambda$onBackButtonLongPressed$159(lightningView, list, menuItem);
            return lambda$onBackButtonLongPressed$159;
        }
        lambda$onForwardButtonLongPressed$161 = BrowserActivity.lambda$onForwardButtonLongPressed$161(lightningView, list, menuItem);
        return lambda$onForwardButtonLongPressed$161;
    }

    @Override // i.ii1
    /* renamed from: ۦۖ۬ */
    public void mo5475(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        BrowserActivity.lambda$showUrlStack$31(this.f8447, this.f8446, mi1Var, view, i2, charSequence);
    }
}
