package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.utils.PageTranslator;
import acr.browser.lightning.view.LightningWebClient;
import android.webkit.ValueCallback;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class h91 implements ValueCallback {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f6522;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f6523;

    public /* synthetic */ h91(Object obj, int i2) {
        this.f6523 = i2;
        this.f6522 = obj;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i2 = this.f6523;
        Object obj2 = this.f6522;
        if (i2 == 0) {
            ((LightningWebClient) obj2).lambda$onScaleChanged$8((String) obj);
            return;
        }
        if (i2 == 1) {
            PageTranslator.lambda$getPageTranslationStatus$2((PageTranslator.TranslationStatusCallback) obj2, (String) obj);
        } else if (i2 != 2) {
            ((VideoPlayerOverlay) obj2).lambda$toggleLoop$34((String) obj);
        } else {
            ((z13) obj2).m10287((String) obj);
        }
    }
}
