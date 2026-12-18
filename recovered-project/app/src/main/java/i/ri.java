package i;

import acr.browser.lightning.activity.BrowserActivity;
import android.webkit.ValueCallback;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class ri implements ValueCallback {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Runnable f12931;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f12932;

    public /* synthetic */ ri(Runnable runnable, int i2) {
        this.f12932 = i2;
        this.f12931 = runnable;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i2 = this.f12932;
        Runnable runnable = this.f12931;
        String str = (String) obj;
        if (i2 != 0) {
            BrowserActivity.lambda$handleElementPickerBackPress$115(runnable, str);
        } else {
            BrowserActivity.lambda$onBackPressed$165(runnable, str);
        }
    }
}
