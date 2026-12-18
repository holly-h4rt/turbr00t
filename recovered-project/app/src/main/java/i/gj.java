package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.IDMMenuWindow;
import acr.browser.lightning.view.LightningView;
import android.view.View;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class gj implements ii1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6199;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ List f6200;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ IDMMenuWindow f6201;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ LightningView f6202;

    public /* synthetic */ gj(List list, LightningView lightningView, IDMMenuWindow iDMMenuWindow, int i2) {
        this.f6199 = i2;
        this.f6200 = list;
        this.f6202 = lightningView;
        this.f6201 = iDMMenuWindow;
    }

    @Override // i.ii1
    /* renamed from: ۦۖ۬ */
    public final void mo5475(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        int i3 = this.f6199;
        LightningView lightningView = this.f6202;
        IDMMenuWindow iDMMenuWindow = this.f6201;
        List list = this.f6200;
        if (i3 != 0) {
            BrowserActivity.lambda$showUrlForwardStack$32(list, lightningView, iDMMenuWindow, mi1Var, view, i2, charSequence);
        } else {
            BrowserActivity.lambda$showUrlBackStack$33(list, lightningView, iDMMenuWindow, mi1Var, view, i2, charSequence);
        }
    }
}
