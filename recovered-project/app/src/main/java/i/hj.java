package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.LightningView;
import android.webkit.ValueCallback;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class hj implements ValueCallback {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ Object f6664;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ String f6665;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f6666;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f6667;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ LightningView f6668;

    public /* synthetic */ hj(BrowserActivity browserActivity, LightningView lightningView, String str, Object obj, int i2) {
        this.f6667 = i2;
        this.f6666 = browserActivity;
        this.f6668 = lightningView;
        this.f6665 = str;
        this.f6664 = obj;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i2 = this.f6667;
        Object obj2 = this.f6664;
        String str = this.f6665;
        LightningView lightningView = this.f6668;
        BrowserActivity browserActivity = this.f6666;
        if (i2 != 0) {
            browserActivity.lambda$blockHideElementSelectedFilter$98(lightningView, str, (String) obj2, (String) obj);
        } else {
            browserActivity.lambda$withHideElementPickerState$96(lightningView, str, (n9) obj2, (String) obj);
        }
    }
}
