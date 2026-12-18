package i;

import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.LightningWebClient;
import acr.browser.lightning.view.PinchWebview;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.turbr00t.idm.R;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class h50 extends WebViewClient {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ String f6461;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f6462;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f6463;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final /* synthetic */ MaterialProgressBar f6464;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final /* synthetic */ SwipeRefreshLayout f6465;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ boolean f6466;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ PinchWebview f6467;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ AdBlock f6468;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public String f6469;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ String f6470;

    public h50(AdBlock adBlock, String str, AtomicBoolean atomicBoolean, String str2, AtomicReference atomicReference, boolean z, PinchWebview pinchWebview, MaterialProgressBar materialProgressBar, SwipeRefreshLayout swipeRefreshLayout) {
        this.f6468 = adBlock;
        this.f6470 = str;
        this.f6463 = atomicBoolean;
        this.f6461 = str2;
        this.f6462 = atomicReference;
        this.f6466 = z;
        this.f6467 = pinchWebview;
        this.f6464 = materialProgressBar;
        this.f6465 = swipeRefreshLayout;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m5719(Context context, ai aiVar) {
        aiVar.m3486(context);
        StringBuilder sb = new StringBuilder("<!DOCTYPE html><html><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no\"><body style='margin: 10px 10px 10px 15px;'><head><style type=\"text/css\">.btn_whitelist { border: none; border-radius: 2px; padding: 6px 18px 6px 0px; cursor: pointer; color: white; background-color: #2196f3; box-shadow: 0 0 4px #999; outline: none; text-decoration: none; background-position: center; transition: background 0.8s;} .btn_whitelist .click { height: 16px; width: 16px; margin: 0px 10px 0px 10px; background-size: cover; display: inline-block; vertical-align: text-top; background-image: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABgAAAAYCAYAAADgdz34AAAB5klEQVRIS+3VS4iPYRTH8c8Ryp2UrCgLkoUNKxKKpVsI2TGjlMLCig0Ll3JLVi5l4RIjt4WysFEWZCMUGzWJpIaIcuvRMz1T/6Z53/lfts7mfXt6zvk+z/k955xQYSmlkViMbZiLPtzC1Yj4UuU3eD1qAEuwBpfwAlOxAbOxPyK+NQOpA1zAWTzH+vJ9jQN4HBEPOgXkdGzEDpzBfWzFPMyIiMudAnKQ3pTScezFU6wuWoyNiM8dAQacBwMi4kMzgQf2VGrwH9BKik5gTxE5F90RvMQhTMcovImIP0Np04wGjYArOIl3WFcq+y+WYiZmoScivrZ7gx4cxUd04S4S5pc6mYItEXFnSEBKaRwWYDSeRURfSqnxBjdLij5hF66VQMvxsPx3RcT5KsBC5BYwCddL7vdhN96XnrQSv/CkNMMcKxdh9s3WHRHnqgDTyqmW4TdOFyFzi8iW0zGcbrWA7NxdhBzTSsU27K0G9B8xpfz07hUt2mHUAwpkUx4s7USv1aCh/+RUPcKiNiDVr6gxWEppBW6UF9UKZ3tE5GHVb3UTbSLyxjzNWrFVEZE1rAcULdbiIiY3SejNbSMi3jYLGI/D2IkRw0B+4CBORcTPpgDlFhOwuVTznCFAuYu+wjHcjojvjQf5B+NrthllYmJpAAAAAElFTkSuQmCC');}</style></head><br /><div style='word-wrap: break-word;'>");
        String m4429 = d43.m4429(aiVar.f2731.f2536);
        sb.append(context.getString(R.string.url_x_blocked_by_adblocker, TextUtils.concat("<b>", TextUtils.htmlEncode(m4429), "</b>").toString(), TextUtils.concat("<br /><div style='text-align: center; margin-top:10px;'><b>", TextUtils.htmlEncode(d43.m4429(aiVar.f2732 == bk0.HOSTS ? aiVar.f2731.f2532 : aiVar.m3487())), "</b></div>").toString()));
        sb.append("</div><br /><a class='btn_whitelist' href='");
        sb.append(TextUtils.htmlEncode("adblockwebsitewhitelist:" + m4429));
        sb.append("'><i class='click'></i>");
        sb.append(context.getString(R.string.disable_adblocker_reload));
        sb.append("</a></body></html>");
        return sb.toString();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        try {
            this.f6464.setVisibility(8);
        } catch (Exception unused) {
        }
        try {
            this.f6465.setRefreshing(false);
        } catch (Throwable unused2) {
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        rz0.m8947(webView);
        this.f6469 = str;
        this.f6462.set(null);
        super.onPageStarted(webView, str, bitmap);
        if (!this.f6466) {
            rz0.m8940(webView, "(function(){try {if(document) {if(document.querySelector('img, audio, video') !== null && document.querySelector('div') === null) {var body = document.querySelector('body');body.style.backgroundColor = '#00000000';}}} catch(err13){} })();", null);
        }
        PinchWebview pinchWebview = this.f6467;
        pinchWebview.postDelayed(new g50(pinchWebview, 0), 50L);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        WebResourceResponse m3482 = ai.m3482(webResourceRequest.getUrl().toString());
        if (m3482 != null) {
            return m3482;
        }
        if (this.f6463.get()) {
            return m5722(webView, webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse m3482 = ai.m3482(str);
        if (m3482 != null) {
            return m3482;
        }
        if (this.f6463.get()) {
            return m5722(webView, str, null);
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return m5720(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return m5720(webView, str);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m5720(WebView webView, String str) {
        boolean startsWith = str.startsWith("adblockwebsitewhitelist:");
        AtomicBoolean atomicBoolean = this.f6463;
        if (startsWith) {
            atomicBoolean.set(false);
            String substring = str.substring(24);
            String str2 = this.f6461;
            if (TextUtils.isEmpty(str2)) {
                webView.loadUrl(substring);
            } else {
                HashMap hashMap = new HashMap(1);
                hashMap.put(LightningView.HEADER_REFERER, str2);
                webView.loadUrl(substring, hashMap);
            }
        } else {
            if (!atomicBoolean.get()) {
                return false;
            }
            try {
                ai loadUrlResponse = this.f6468.getLoadUrlResponse(true, 0, webView.getUrl(), str, true);
                if (loadUrlResponse == null) {
                    return false;
                }
                if (!loadUrlResponse.f2738) {
                    return false;
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5721(WebView webView, a52 a52Var, WebResourceResponse webResourceResponse) {
        u02 u02Var;
        try {
            if (this.f6468.isCosmeticFilterEnabled(a52Var.f2529)) {
                u02 u02Var2 = a52Var.f2541;
                if (u02Var2 == u02.image || u02Var2 == u02.media || a52Var.m3333() || (u02Var = a52Var.f2541) == u02.object || u02Var == u02.other) {
                    String m4998 = e.m4998(a52Var.f2536);
                    if (m4998.startsWith("/")) {
                        m4998 = m4998.substring(1);
                    }
                    rz0.m8940(webView, LightningWebClient.buildBlockedResourceHidingScript(m4998, a52Var.m3333()), null);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final WebResourceResponse m5722(WebView webView, String str, Map map) {
        try {
            String m4429 = d43.m4429(this.f6469, this.f6470);
            boolean m4204 = d43.m4204(m4429, str);
            AdBlock adBlock = this.f6468;
            ai networkResponse = adBlock.getNetworkResponse(true, 0, m4429, str, false, adBlock.isBlockAd(m4429), map, m4204 ? Boolean.TRUE : null, null, null);
            if (networkResponse == null || !networkResponse.f2738) {
                return null;
            }
            if (networkResponse.m3484()) {
                return networkResponse.m3488();
            }
            if (m4204) {
                return new WebResourceResponse("text/html", "utf-8", new ByteArrayInputStream(m5719(webView.getContext(), networkResponse).getBytes()));
            }
            a52 a52Var = networkResponse.f2731;
            WebResourceResponse corsWebResourceResponse = Utils.getCorsWebResourceResponse(new WebResourceResponse("text/plain", "utf-8", new ByteArrayInputStream(new byte[0])), false);
            m5721(webView, a52Var, corsWebResourceResponse);
            return corsWebResourceResponse;
        } catch (Throwable unused) {
            return null;
        }
    }
}
