package i;

import acr.browser.lightning.activity.BrowserActivity;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class pj implements View.OnLayoutChangeListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f11712;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f11713;

    public /* synthetic */ pj(BrowserActivity browserActivity, int i2) {
        this.f11713 = i2;
        this.f11712 = browserActivity;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.f11713;
        BrowserActivity browserActivity = this.f11712;
        if (i10 == 0) {
            browserActivity.lambda$new$0(view, i2, i3, i4, i5, i6, i7, i8, i9);
        } else if (i10 != 1) {
            browserActivity.lambda$onCreate$3(view, i2, i3, i4, i5, i6, i7, i8, i9);
        } else {
            browserActivity.lambda$showHideElementShadow$93(view, i2, i3, i4, i5, i6, i7, i8, i9);
        }
    }
}
