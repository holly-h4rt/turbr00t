package i;

import android.content.Context;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z13 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public WebView f17090;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f17091;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final CountDownLatch f17092;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f17093;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public volatile boolean f17094;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f17095;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f17096;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final AtomicReference f17097;

    public z13(Context context, String str, AtomicReference atomicReference, CountDownLatch countDownLatch) {
        this.f17096 = context;
        this.f17095 = str;
        this.f17097 = atomicReference;
        this.f17092 = countDownLatch;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10286() {
        if (this.f17093) {
            return;
        }
        this.f17093 = true;
        WebView webView = this.f17090;
        this.f17090 = null;
        if (webView != null) {
            try {
                webView.stopLoading();
                webView.setWebViewClient(new WebViewClient());
            } catch (Throwable unused) {
            }
            try {
                webView.destroy();
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10287(String str) {
        if (!this.f17093) {
            this.f17097.set(str);
        }
        this.f17092.countDown();
        m10286();
    }
}
