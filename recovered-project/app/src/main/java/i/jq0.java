package i;

import android.webkit.ServiceWorkerClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class jq0 extends ServiceWorkerClient {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final pd2 f7951;

    public jq0(pd2 pd2Var) {
        this.f7951 = pd2Var;
    }

    @Override // android.webkit.ServiceWorkerClient
    public final WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        return this.f7951.shouldInterceptRequest(webResourceRequest);
    }
}
