package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.IDMMenuItem;
import acr.browser.lightning.view.LightningView;
import android.view.View;
import carbon.widget.CheckBox;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f131;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f132;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f133;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f134;

    public /* synthetic */ l(Object obj, Object obj2, Object obj3, int i2) {
        this.f131 = i2;
        this.f132 = obj;
        this.f134 = obj2;
        this.f133 = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f131;
        Object obj = this.f133;
        Object obj2 = this.f134;
        Object obj3 = this.f132;
        if (i2 != 0) {
            ((BrowserActivity.AnonymousClass25) obj3).lambda$getHeaderView$0((BrowserActivity.LinkAdapter) obj2, (CheckBox) obj, view);
        } else {
            ((BrowserActivity.AnonymousClass15) obj3).lambda$setHeaderListeners$0((LightningView) obj2, (IDMMenuItem) obj, view);
        }
    }
}
