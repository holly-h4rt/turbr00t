package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.view.LightningView;
import android.webkit.ValueCallback;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class lj implements ValueCallback {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Object f9001;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f9002;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f9003;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f9004;

    public /* synthetic */ lj(Object obj, Object obj2, Object obj3, int i2) {
        this.f9003 = i2;
        this.f9002 = obj;
        this.f9004 = obj2;
        this.f9001 = obj3;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i2 = this.f9003;
        Object obj2 = this.f9001;
        Object obj3 = this.f9004;
        Object obj4 = this.f9002;
        if (i2 == 0) {
            ((BrowserActivity) obj4).lambda$runHideElementPickerDomMethod$95((LightningView) obj3, (String) obj2, (String) obj);
        } else if (i2 != 1) {
            ((VideoPlayerOverlay) obj4).lambda$triggerDownload$69((LightningView) obj3, (String) obj2, (String) obj);
        } else {
            ((lz2) obj4).m7115((az2) obj3, (r41) obj2, (String) obj);
        }
    }
}
