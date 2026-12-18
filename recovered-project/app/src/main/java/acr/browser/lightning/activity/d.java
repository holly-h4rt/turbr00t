package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.view.LightningView;
import android.webkit.ValueCallback;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements ValueCallback {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Object f29;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f30;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f31;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f32;

    public /* synthetic */ d(MediaController mediaController, MediaController.MediaRequest mediaRequest, LightningView lightningView) {
        this.f31 = 1;
        this.f32 = mediaController;
        this.f29 = mediaRequest;
        this.f30 = lightningView;
    }

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, int i2) {
        this.f31 = i2;
        this.f32 = obj;
        this.f30 = obj2;
        this.f29 = obj3;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i2 = this.f31;
        Object obj2 = this.f29;
        Object obj3 = this.f30;
        Object obj4 = this.f32;
        if (i2 == 0) {
            ((BrowserActivity) obj4).lambda$prioritizeActiveMediaDownloadLink$59((LightningView) obj3, (BrowserActivity.LinkAdapter) obj2, (String) obj);
            return;
        }
        MediaController mediaController = (MediaController) obj4;
        if (i2 == 1) {
            mediaController.lambda$primeAndRequestVideoFullscreenFromShortcut$10((MediaController.MediaRequest) obj2, (LightningView) obj3, (String) obj);
            return;
        }
        MediaController.MediaRequest mediaRequest = (MediaController.MediaRequest) obj3;
        if (i2 != 2) {
            mediaController.lambda$dispatchPipActivationTapAndFullscreenRequest$31(mediaRequest, (String) obj2, (String) obj);
        } else {
            mediaController.lambda$evaluateMediaRequest$0(mediaRequest, (ValueCallback) obj2, (String) obj);
        }
    }
}
