package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.IDMDownloadListener;
import acr.browser.lightning.view.LightningView;
import android.webkit.ValueCallback;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class gx0 implements ValueCallback {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ Object f6373;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ Object f6374;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Object f6375;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f6376;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f6377;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f6378;

    public /* synthetic */ gx0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.f6377 = i2;
        this.f6376 = obj;
        this.f6378 = obj2;
        this.f6375 = obj3;
        this.f6373 = obj4;
        this.f6374 = obj5;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i2 = this.f6377;
        Object obj2 = this.f6374;
        Object obj3 = this.f6373;
        Object obj4 = this.f6375;
        Object obj5 = this.f6378;
        Object obj6 = this.f6376;
        if (i2 != 0) {
            ((VideoPlayerOverlay) obj6).lambda$showVideoDetailsDialog$74((mi1) obj5, (LightningView) obj4, (String) obj3, (String) obj2, (String) obj);
        } else {
            ((IDMDownloadListener) obj6).lambda$evaluateBlobMetadata$2((AtomicBoolean) obj5, (EWebView) obj4, (xd) obj3, (n9) obj2, (String) obj);
        }
    }
}
