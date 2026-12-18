package i;

import android.app.Activity;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a60 extends WebViewClient {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ String f2549;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f2550;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Activity f2551;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final /* synthetic */ n9 f2552;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ boolean f2553;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f2554;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ WebView f2555;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ String f2556;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ mi1 f2557;

    public a60(String str, WebView webView, mi1 mi1Var, Activity activity, String str2, StringBuilder sb, boolean z, AtomicReference atomicReference, n9 n9Var) {
        this.f2556 = str;
        this.f2555 = webView;
        this.f2557 = mi1Var;
        this.f2551 = activity;
        this.f2549 = str2;
        this.f2550 = sb;
        this.f2553 = z;
        this.f2554 = atomicReference;
        this.f2552 = n9Var;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return m3339(webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return m3339(str);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m3339(String str) {
        if (!d43.m4508(str).equals(d43.m4508(this.f2556))) {
            return false;
        }
        this.f2555.setEnabled(false);
        new d9(this, this.f2557, str, 1).execute();
        return true;
    }
}
