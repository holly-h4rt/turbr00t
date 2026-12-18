package acr.browser.lightning.bottomsheets;

import acr.browser.lightning.activity.SettingsActivity;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.MemoryLeakUtils;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.Barcode;
import acr.browser.lightning.view.IDMDownloadListener;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.LightningWebClient;
import acr.browser.lightning.view.PinchWebview;
import acr.browser.lightning.view.SearchActionView;
import acr.browser.lightning.view.SnackView;
import acr.browser.lightning.view.SslState;
import acr.browser.lightning.view.WebViewTextFindListener;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.MailTo;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.content.ContextCompat;
import com.anthonycr.progress.AnimatedProgressBar;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.Pair;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.frostwire.jlibtorrent.swig.add_torrent_params;
import com.frostwire.jlibtorrent.swig.error_code;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.MarginRelativeLayout;
import com.turbr00t.idm.R;
import i.a52;
import i.ai;
import i.ak0;
import i.ao1;
import i.ay1;
import i.ay2;
import i.b40;
import i.bk0;
import i.bt1;
import i.c4;
import i.d43;
import i.da3;
import i.e10;
import i.e5;
import i.ei1;
import i.fu;
import i.hu0;
import i.k13;
import i.k4;
import i.l91;
import i.li1;
import i.m30;
import i.ma1;
import i.mi1;
import i.n2;
import i.n9;
import i.ox0;
import i.p;
import i.p7;
import i.q;
import i.r;
import i.r4;
import i.r60;
import i.rj;
import i.rz0;
import i.t50;
import i.u02;
import i.vs1;
import i.vy0;
import i.xd;
import i.z81;
import i.zw1;
import idm.internet.download.manager.AppSettingInfo;
import idm.internet.download.manager.CustomThemePreviewActivity;
import idm.internet.download.manager.userscript.UserScript;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PreviewBottomSheet extends r implements WebViewTextFindListener, SearchActionView.Callback {
    private static final String PREVIEW_DOCUMENT_ID_PROPERTY = "__idmPreviewDocumentId";
    private AdBlock adBlock;
    private Map<String, String> additionalHeaders;
    private boolean allowLinkCopy;
    private boolean blockImages;
    private String cookies;
    private String cosmeticCssInjectTagName;
    private ExecutorService cosmeticFilterExecutor;
    private IDMDownloadListener downloadListener;
    private n9 downloadRunnable;
    private ImageView downloadView;
    private Boolean enableJavascript;
    private ViewGroup header;
    private Bitmap iconBmp;
    private boolean incognito;
    private String initUrl;
    private boolean isAudio;
    private ImageView mSslPadLock;
    private n9 openTabRunnable;
    private PinchWebview preview;
    private Activity previewOwnerActivity;
    private boolean previewOwnerDestroyed;
    private MarginRelativeLayout realView;
    private String referer;
    private u02 requestType;
    private SearchActionView searchActionView;
    private boolean secureUri;
    private SnackView snackView;
    private SslState sslState;
    private ETextView subtitleView;
    private String title;
    private String urlWithSslError;
    private boolean useProxy;
    private String userAgent;
    private String videoResolution;
    private final MemoryLeakUtils.LifecycleAdapter previewOwnerLifecycleCallback = new MemoryLeakUtils.LifecycleAdapter() { // from class: acr.browser.lightning.bottomsheets.PreviewBottomSheet.1
        public AnonymousClass1() {
        }

        @Override // acr.browser.lightning.utils.MemoryLeakUtils.LifecycleAdapter, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (activity == PreviewBottomSheet.this.previewOwnerActivity) {
                PreviewBottomSheet.this.previewOwnerDestroyed = true;
                PreviewBottomSheet.this.unregisterPreviewOwnerLifecycleCallback();
                PreviewBottomSheet.this.dismiss();
            }
        }
    };
    private final AtomicBoolean adblockerEnabled = new AtomicBoolean();
    private final AtomicInteger previewBridgeGeneration = new AtomicInteger();
    private final AtomicReference<PreviewDocumentIdentity> previewDocumentIdentity = new AtomicReference<>();
    private final String previewDocumentBootstrapScript = buildPreviewDocumentBootstrapScript();
    private final AtomicBoolean isRawLoad = new AtomicBoolean(true);
    private final AtomicBoolean googleLensAppAvailable = new AtomicBoolean(false);
    private int headerHeight = 0;
    private int headerMinimumHeight = 0;
    private final fu sslErrorHandlerCache = new fu();
    private final Map<String, Long> magnetDownloadCache = new HashMap();
    protected final Set<String> hideElementsTemp = new TreeSet();

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.bottomsheets.PreviewBottomSheet$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends MemoryLeakUtils.LifecycleAdapter {
        public AnonymousClass1() {
        }

        @Override // acr.browser.lightning.utils.MemoryLeakUtils.LifecycleAdapter, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (activity == PreviewBottomSheet.this.previewOwnerActivity) {
                PreviewBottomSheet.this.previewOwnerDestroyed = true;
                PreviewBottomSheet.this.unregisterPreviewOwnerLifecycleCallback();
                PreviewBottomSheet.this.dismiss();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.bottomsheets.PreviewBottomSheet$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends WebViewClient {
        private static final String AD_MAIN_RESPONSE_PART1 = "<!DOCTYPE html><html><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no\"><body style='margin: 10px 10px 10px 15px;'><head><style type=\"text/css\">.btn_whitelist { border: none; border-radius: 2px; padding: 6px 18px 6px 0px; cursor: pointer; color: white; background-color: #2196f3; box-shadow: 0 0 4px #999; outline: none; text-decoration: none; background-position: center; transition: background 0.8s;} .btn_whitelist .click { height: 16px; width: 16px; margin: 0px 10px 0px 10px; background-size: cover; display: inline-block; vertical-align: text-top; background-image: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABgAAAAYCAYAAADgdz34AAAB5klEQVRIS+3VS4iPYRTH8c8Ryp2UrCgLkoUNKxKKpVsI2TGjlMLCig0Ll3JLVi5l4RIjt4WysFEWZCMUGzWJpIaIcuvRMz1T/6Z53/lfts7mfXt6zvk+z/k955xQYSmlkViMbZiLPtzC1Yj4UuU3eD1qAEuwBpfwAlOxAbOxPyK+NQOpA1zAWTzH+vJ9jQN4HBEPOgXkdGzEDpzBfWzFPMyIiMudAnKQ3pTScezFU6wuWoyNiM8dAQacBwMi4kMzgQf2VGrwH9BKik5gTxE5F90RvMQhTMcovImIP0Np04wGjYArOIl3WFcq+y+WYiZmoScivrZ7gx4cxUd04S4S5pc6mYItEXFnSEBKaRwWYDSeRURfSqnxBjdLij5hF66VQMvxsPx3RcT5KsBC5BYwCddL7vdhN96XnrQSv/CkNMMcKxdh9s3WHRHnqgDTyqmW4TdOFyFzi8iW0zGcbrWA7NxdhBzTSsU27K0G9B8xpfz07hUt2mHUAwpkUx4s7USv1aCh/+RUPcKiNiDVr6gxWEppBW6UF9UKZ3tE5GHVb3UTbSLyxjzNWrFVEZE1rAcULdbiIiY3SejNbSMi3jYLGI/D2IkRw0B+4CBORcTPpgDlFhOwuVTznCFAuYu+wjHcjojvjQf5B+NrthllYmJpAAAAAElFTkSuQmCC');}</style></head>";
        private static final String AD_MAIN_RESPONSE_PART2 = "</body></html>";
        private String mWebViewUrl;
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ ImageView val$iconView;

        public AnonymousClass2(Activity activity, ImageView imageView) {
            this.val$activity = activity;
            this.val$iconView = imageView;
        }

        private String getAdBlockMainResponse(Context context, ai aiVar) {
            aiVar.m3486(context);
            StringBuilder sb = new StringBuilder("<!DOCTYPE html><html><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no\"><body style='margin: 10px 10px 10px 15px;'><head><style type=\"text/css\">.btn_whitelist { border: none; border-radius: 2px; padding: 6px 18px 6px 0px; cursor: pointer; color: white; background-color: #2196f3; box-shadow: 0 0 4px #999; outline: none; text-decoration: none; background-position: center; transition: background 0.8s;} .btn_whitelist .click { height: 16px; width: 16px; margin: 0px 10px 0px 10px; background-size: cover; display: inline-block; vertical-align: text-top; background-image: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABgAAAAYCAYAAADgdz34AAAB5klEQVRIS+3VS4iPYRTH8c8Ryp2UrCgLkoUNKxKKpVsI2TGjlMLCig0Ll3JLVi5l4RIjt4WysFEWZCMUGzWJpIaIcuvRMz1T/6Z53/lfts7mfXt6zvk+z/k955xQYSmlkViMbZiLPtzC1Yj4UuU3eD1qAEuwBpfwAlOxAbOxPyK+NQOpA1zAWTzH+vJ9jQN4HBEPOgXkdGzEDpzBfWzFPMyIiMudAnKQ3pTScezFU6wuWoyNiM8dAQacBwMi4kMzgQf2VGrwH9BKik5gTxE5F90RvMQhTMcovImIP0Np04wGjYArOIl3WFcq+y+WYiZmoScivrZ7gx4cxUd04S4S5pc6mYItEXFnSEBKaRwWYDSeRURfSqnxBjdLij5hF66VQMvxsPx3RcT5KsBC5BYwCddL7vdhN96XnrQSv/CkNMMcKxdh9s3WHRHnqgDTyqmW4TdOFyFzi8iW0zGcbrWA7NxdhBzTSsU27K0G9B8xpfz07hUt2mHUAwpkUx4s7USv1aCh/+RUPcKiNiDVr6gxWEppBW6UF9UKZ3tE5GHVb3UTbSLyxjzNWrFVEZE1rAcULdbiIiY3SejNbSMi3jYLGI/D2IkRw0B+4CBORcTPpgDlFhOwuVTznCFAuYu+wjHcjojvjQf5B+NrthllYmJpAAAAAElFTkSuQmCC');}</style></head><br /><div style='word-wrap: break-word;'>");
            String m4429 = d43.m4429(aiVar.f2731.f2536);
            sb.append(context.getString(R.string.url_x_blocked_by_adblocker, getBoldString(TextUtils.htmlEncode(m4429)), getBoldStringNewLine(TextUtils.htmlEncode(d43.m4429(aiVar.f2732 == bk0.HOSTS ? aiVar.f2731.f2532 : aiVar.m3487())))));
            sb.append("</div><br /><a class='btn_whitelist' href='");
            sb.append(TextUtils.htmlEncode("adblockwebsitewhitelist:" + m4429));
            sb.append("'><i class='click'></i>");
            sb.append(context.getString(R.string.disable_adblocker_reload));
            sb.append("</a></body></html>");
            return sb.toString();
        }

        private String getBoldString(String str) {
            return TextUtils.concat("<b>", str, "</b>").toString();
        }

        private String getBoldStringNewLine(String str) {
            return TextUtils.concat("<br /><div style='text-align: center; margin-top:10px;'><b>", str, "</b></div>").toString();
        }

        public static /* synthetic */ void lambda$shouldOverrideUrlLoadingCommon$0() {
        }

        private WebResourceResponse notifyAndReturnBlockingResponse(WebView webView, a52 a52Var, WebResourceResponse webResourceResponse) {
            u02 u02Var;
            u02 u02Var2;
            try {
                if (PreviewBottomSheet.this.adBlock.isCosmeticFilterEnabled(a52Var.f2529) && ((u02Var = a52Var.f2541) == u02.image || u02Var == u02.media || a52Var.m3333() || (u02Var2 = a52Var.f2541) == u02.object || u02Var2 == u02.other)) {
                    String m4998 = i.e.m4998(a52Var.f2536);
                    if (m4998.startsWith("/")) {
                        m4998 = m4998.substring(1);
                    }
                    rz0.m8940(webView, LightningWebClient.buildBlockedResourceHidingScript(m4998, a52Var.m3333()), null);
                }
            } catch (Throwable unused) {
            }
            return webResourceResponse;
        }

        private WebResourceResponse shouldInterceptRequestCommon(WebView webView, String str, Map<String, String> map) {
            try {
                String m4429 = d43.m4429(this.mWebViewUrl, PreviewBottomSheet.this.initUrl);
                boolean m4204 = d43.m4204(m4429, str);
                ai networkResponse = PreviewBottomSheet.this.adBlock.getNetworkResponse(true, 0, m4429, str, false, PreviewBottomSheet.this.adBlock.isBlockAd(m4429), map, m4204 ? Boolean.TRUE : null, null, null);
                if (networkResponse == null || !networkResponse.f2738) {
                    return null;
                }
                return networkResponse.m3484() ? networkResponse.m3488() : m4204 ? new WebResourceResponse("text/html", "utf-8", new ByteArrayInputStream(getAdBlockMainResponse(webView.getContext(), networkResponse).getBytes())) : notifyAndReturnBlockingResponse(webView, networkResponse.f2731, Utils.getCorsWebResourceResponse(new WebResourceResponse("text/plain", "utf-8", new ByteArrayInputStream(new byte[0])), false));
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // android.webkit.WebViewClient
        public void onFormResubmission(WebView webView, Message message, Message message2) {
            PreviewBottomSheet.this.onFormResubmission(webView, message, message2);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            rz0.m8940(PreviewBottomSheet.this.preview, "(function() {if (document.body.childElementCount == 1) {var video = document.querySelector('body > video');if (video !== null) {var source = video.querySelectorAll('source');try {if (source.length == 1 && source[0].getAttribute('type').startsWith('audio/')) {window.PreviewInterface.onAudioResolution(source[0].getAttribute('src'));return;}} catch (err134) {}if (video.videoWidth > 0) {window.PreviewInterface.onVideoResolution(source.length > 0 ? source[0].getAttribute('src') : '', video.videoWidth, video.videoHeight);} else {video.addEventListener('loadedmetadata', function() {var s = this.querySelectorAll('source');if (this.videoWidth > 0) {window.PreviewInterface.onVideoResolution(s.length > 0 ? s[0].getAttribute('src') : '', this.videoWidth, this.videoHeight);} else {try {if (s.length == 1 && s[0].getAttribute('type').startsWith('audio/')) {window.PreviewInterface.onAudioResolution(s[0].getAttribute('src'));}} catch (err134) {}}}, false);}} else {var audio = document.querySelector('body > audio');if (audio != null) {var source = audio.querySelectorAll('source');window.PreviewInterface.onAudioResolution(source.length > 0 ? source[0].getAttribute('src') : '');} else {var image = document.querySelector('body > img');if(image != null) {if(image.width > 0) {window.PreviewInterface.onImageResolution(image.src, image.width, image.height);} else {image.addEventListener('load', function() {if(this.width > 0) {window.PreviewInterface.onImageResolution(this.src, this.width, this.height);}}, false);}}}}}})();" + PreviewBottomSheet.this.previewDocumentBootstrapScript, null);
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            rz0.m8947(webView);
            String m4426 = d43.m4426(str);
            this.mWebViewUrl = m4426;
            if (bitmap != null) {
                this.val$iconView.setImageBitmap(bitmap);
            }
            if (!d43.m4273(PreviewBottomSheet.this.urlWithSslError, m4426)) {
                PreviewBottomSheet.this.sslState = URLUtil.isHttpsUrl(m4426) ? new SslState(SslState.Type.VALID) : new SslState(SslState.Type.NONE);
            }
            PreviewBottomSheet.this.updateSSlState(m4426);
            if (!PreviewBottomSheet.this.secureUri) {
                PreviewBottomSheet previewBottomSheet = PreviewBottomSheet.this;
                previewBottomSheet.setSubtitle(previewBottomSheet.getTextWithMaxLength(m4426));
            }
            PreviewBottomSheet.this.handleMagnetUrl(webView, m4426, false);
            super.onPageStarted(webView, m4426, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            PreviewBottomSheet.this.onReceivedSslError(webView, sslErrorHandler, sslError);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            WebResourceResponse m3482 = ai.m3482(webResourceRequest.getUrl().toString());
            if (m3482 != null) {
                return m3482;
            }
            if (PreviewBottomSheet.this.adblockerEnabled.get()) {
                return shouldInterceptRequestCommon(webView, webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
            }
            return null;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            WebResourceResponse m3482 = ai.m3482(str);
            if (m3482 != null) {
                return m3482;
            }
            if (PreviewBottomSheet.this.adblockerEnabled.get()) {
                return shouldInterceptRequestCommon(webView, str, null);
            }
            return null;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return shouldOverrideUrlLoadingCommon(webView, d43.m4426(webResourceRequest.getUrl().toString()), webResourceRequest.isForMainFrame(), webResourceRequest.hasGesture());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return shouldOverrideUrlLoadingCommon(webView, d43.m4426(str), true, true);
        }

        /* JADX WARN: Type inference failed for: r12v5, types: [acr.browser.lightning.bottomsheets.g, java.lang.Object] */
        public boolean shouldOverrideUrlLoadingCommon(WebView webView, String str, boolean z, boolean z2) {
            String str2;
            boolean startsWith = str.startsWith("adblockwebsitewhitelist:");
            PreviewBottomSheet previewBottomSheet = PreviewBottomSheet.this;
            if (startsWith) {
                previewBottomSheet.adblockerEnabled.set(false);
                String substring = str.substring(24);
                if (TextUtils.isEmpty(PreviewBottomSheet.this.referer)) {
                    webView.loadUrl(substring);
                    return true;
                }
                HashMap hashMap = new HashMap(1);
                hashMap.put(LightningView.HEADER_REFERER, PreviewBottomSheet.this.referer);
                webView.loadUrl(substring, hashMap);
                return true;
            }
            if (previewBottomSheet.adblockerEnabled.get()) {
                try {
                    str2 = str;
                    try {
                        ai loadUrlResponse = PreviewBottomSheet.this.adBlock.getLoadUrlResponse(true, 0, webView.getUrl(), str2, true);
                        if (loadUrlResponse != null) {
                            if (loadUrlResponse.f2738) {
                                try {
                                    if (!d43.m4567(this.val$activity).m7946(3)) {
                                        return true;
                                    }
                                    PreviewBottomSheet previewBottomSheet2 = PreviewBottomSheet.this;
                                    Activity activity = this.val$activity;
                                    previewBottomSheet2.openSnackBar(activity.getString(R.string.x_is_blocked_by_adblocker, activity.getString(R.string.load_url)), this.val$activity.getString(R.string.dismiss), new Object(), 3000);
                                    return true;
                                } catch (Throwable unused) {
                                    return true;
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                }
                return PreviewBottomSheet.this.shouldOverrideLoading(webView, str2, z, z2);
            }
            str2 = str;
            return PreviewBottomSheet.this.shouldOverrideLoading(webView, str2, z, z2);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.bottomsheets.PreviewBottomSheet$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends WebChromeClient {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ ImageView val$iconView;
        final /* synthetic */ AnimatedProgressBar val$pageProgressBar;
        final /* synthetic */ TextView val$titleView;
        final /* synthetic */ Drawable val$webDrawable;

        public AnonymousClass3(ImageView imageView, Drawable drawable, TextView textView, Activity activity, AnimatedProgressBar animatedProgressBar) {
            r2 = imageView;
            r3 = drawable;
            r4 = textView;
            r5 = activity;
            r6 = animatedProgressBar;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i2) {
            super.onProgressChanged(webView, i2);
            r6.setProgress(i2);
            try {
                String m4508 = d43.m4508(webView.getUrl());
                PreviewBottomSheet previewBottomSheet = PreviewBottomSheet.this;
                rz0.m8942(webView, m4508, previewBottomSheet.previewDocumentBootstrapScript, previewBottomSheet.hideElementsTemp);
            } catch (Throwable unused) {
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedIcon(WebView webView, Bitmap bitmap) {
            ImageView imageView = r2;
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
            } else {
                imageView.setImageDrawable(r3);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            TextView textView;
            CharSequence textWithMaxLength;
            int i2;
            if (!PreviewBottomSheet.this.isAudio) {
                if (!TextUtils.isEmpty(PreviewBottomSheet.this.videoResolution)) {
                    textView = r4;
                    textWithMaxLength = TextUtils.concat(r5.getString(R.string.video), " (", PreviewBottomSheet.this.videoResolution, ")");
                } else if (PreviewBottomSheet.this.secureUri && d43.m4402(str)) {
                    i2 = R.string.this_is_secure_url;
                } else {
                    textView = r4;
                    textWithMaxLength = PreviewBottomSheet.this.getTextWithMaxLength(d43.m4429(str, r5.getString(R.string.untitled)));
                }
                textView.setText(textWithMaxLength);
                return;
            }
            i2 = R.string.audio;
            r4.setText(i2);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.bottomsheets.PreviewBottomSheet$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 extends WebViewClient {
        final /* synthetic */ ImageView val$iconView;

        public AnonymousClass4(ImageView imageView) {
            r2 = imageView;
        }

        @Override // android.webkit.WebViewClient
        public void onFormResubmission(WebView webView, Message message, Message message2) {
            PreviewBottomSheet.this.onFormResubmission(webView, message, message2);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            rz0.m8940(PreviewBottomSheet.this.preview, "(function() {if (document.body.childElementCount == 1) {var video = document.querySelector('body > video');if (video !== null) {var source = video.querySelectorAll('source');try {if (source.length == 1 && source[0].getAttribute('type').startsWith('audio/')) {window.PreviewInterface.onAudioResolution(source[0].getAttribute('src'));return;}} catch (err134) {}if (video.videoWidth > 0) {window.PreviewInterface.onVideoResolution(source.length > 0 ? source[0].getAttribute('src') : '', video.videoWidth, video.videoHeight);} else {video.addEventListener('loadedmetadata', function() {var s = this.querySelectorAll('source');if (this.videoWidth > 0) {window.PreviewInterface.onVideoResolution(s.length > 0 ? s[0].getAttribute('src') : '', this.videoWidth, this.videoHeight);} else {try {if (s.length == 1 && s[0].getAttribute('type').startsWith('audio/')) {window.PreviewInterface.onAudioResolution(s[0].getAttribute('src'));}} catch (err134) {}}}, false);}} else {var audio = document.querySelector('body > audio');if (audio != null) {var source = audio.querySelectorAll('source');window.PreviewInterface.onAudioResolution(source.length > 0 ? source[0].getAttribute('src') : '');} else {var image = document.querySelector('body > img');if(image != null) {if(image.width > 0) {window.PreviewInterface.onImageResolution(image.src, image.width, image.height);} else {image.addEventListener('load', function() {if(this.width > 0) {window.PreviewInterface.onImageResolution(this.src, this.width, this.height);}}, false);}}}}}})();" + PreviewBottomSheet.this.previewDocumentBootstrapScript, null);
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            rz0.m8947(webView);
            String m4426 = d43.m4426(str);
            if (bitmap != null) {
                r2.setImageBitmap(bitmap);
            }
            if (!d43.m4273(PreviewBottomSheet.this.urlWithSslError, m4426)) {
                PreviewBottomSheet.this.sslState = URLUtil.isHttpsUrl(m4426) ? new SslState(SslState.Type.VALID) : new SslState(SslState.Type.NONE);
            }
            PreviewBottomSheet.this.updateSSlState(m4426);
            if (!PreviewBottomSheet.this.secureUri) {
                PreviewBottomSheet previewBottomSheet = PreviewBottomSheet.this;
                previewBottomSheet.setSubtitle(previewBottomSheet.getTextWithMaxLength(m4426));
            }
            PreviewBottomSheet.this.handleMagnetUrl(webView, m4426, false);
            super.onPageStarted(webView, m4426, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            PreviewBottomSheet.this.onReceivedSslError(webView, sslErrorHandler, sslError);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return PreviewBottomSheet.this.shouldOverrideLoading(webView, d43.m4426(webResourceRequest.getUrl().toString()), webResourceRequest.isForMainFrame(), webResourceRequest.hasGesture());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return PreviewBottomSheet.this.shouldOverrideLoading(webView, d43.m4426(str), true, true);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.bottomsheets.PreviewBottomSheet$5 */
    /* loaded from: classes.dex */
    public class AnonymousClass5 extends WebChromeClient {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ ImageView val$iconView;
        final /* synthetic */ AnimatedProgressBar val$pageProgressBar;
        final /* synthetic */ TextView val$titleView;
        final /* synthetic */ Drawable val$webDrawable;

        public AnonymousClass5(ImageView imageView, Drawable drawable, TextView textView, Activity activity, AnimatedProgressBar animatedProgressBar) {
            r2 = imageView;
            r3 = drawable;
            r4 = textView;
            r5 = activity;
            r6 = animatedProgressBar;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i2) {
            super.onProgressChanged(webView, i2);
            r6.setProgress(i2);
            try {
                rz0.m8942(webView, d43.m4508(webView.getUrl()), null, PreviewBottomSheet.this.hideElementsTemp);
            } catch (Throwable unused) {
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedIcon(WebView webView, Bitmap bitmap) {
            ImageView imageView = r2;
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
            } else {
                imageView.setImageDrawable(r3);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            TextView textView;
            CharSequence textWithMaxLength;
            int i2;
            if (!PreviewBottomSheet.this.isAudio) {
                if (!TextUtils.isEmpty(PreviewBottomSheet.this.videoResolution)) {
                    textView = r4;
                    textWithMaxLength = TextUtils.concat(r5.getString(R.string.video), " (", PreviewBottomSheet.this.videoResolution, ")");
                } else if (PreviewBottomSheet.this.secureUri && d43.m4402(str)) {
                    i2 = R.string.this_is_secure_url;
                } else {
                    textView = r4;
                    textWithMaxLength = PreviewBottomSheet.this.getTextWithMaxLength(d43.m4429(str, r5.getString(R.string.untitled)));
                }
                textView.setText(textWithMaxLength);
                return;
            }
            i2 = R.string.audio;
            r4.setText(i2);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.bottomsheets.PreviewBottomSheet$6 */
    /* loaded from: classes.dex */
    public class AnonymousClass6 {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ int val$bridgeGeneration;
        final /* synthetic */ TextView val$titleView;

        public AnonymousClass6(int i2, TextView textView, Activity activity) {
            this.val$bridgeGeneration = i2;
            this.val$titleView = textView;
            this.val$activity = activity;
        }

        public /* synthetic */ void lambda$onAudioResolution$1(TextView textView, Activity activity, String str) {
            textView.setText(activity.getString(R.string.audio));
            PreviewBottomSheet previewBottomSheet = PreviewBottomSheet.this;
            previewBottomSheet.enableDownloadOption(previewBottomSheet.preview, str, u02.media);
        }

        public /* synthetic */ void lambda$onImageResolution$2(TextView textView, Activity activity, int i2, int i3, String str) {
            textView.setText(TextUtils.concat(activity.getString(R.string.image), " (", String.valueOf(i2), "x", String.valueOf(i3), ")"));
            PreviewBottomSheet previewBottomSheet = PreviewBottomSheet.this;
            previewBottomSheet.enableDownloadOption(previewBottomSheet.preview, str, u02.image);
        }

        public /* synthetic */ void lambda$onVideoResolution$0(TextView textView, Activity activity, int i2, int i3, String str) {
            textView.setText(TextUtils.concat(activity.getString(R.string.video), " (", String.valueOf(i2), "x", String.valueOf(i3), ")"));
            PreviewBottomSheet previewBottomSheet = PreviewBottomSheet.this;
            previewBottomSheet.enableDownloadOption(previewBottomSheet.preview, str, u02.media);
        }

        @JavascriptInterface
        public boolean isCurrentPreviewDocument(String str) {
            return PreviewBottomSheet.this.isCurrentPreviewDocumentIdentity(this.val$bridgeGeneration, str);
        }

        @JavascriptInterface
        public void onAudioResolution(final String str) {
            PinchWebview pinchWebview = PreviewBottomSheet.this.preview;
            final TextView textView = this.val$titleView;
            final Activity activity = this.val$activity;
            pinchWebview.post(new Runnable() { // from class: acr.browser.lightning.bottomsheets.i
                @Override // java.lang.Runnable
                public final void run() {
                    PreviewBottomSheet.AnonymousClass6.this.lambda$onAudioResolution$1(textView, activity, str);
                }
            });
        }

        @JavascriptInterface
        public void onImageResolution(String str, int i2, int i3) {
            PreviewBottomSheet.this.preview.post(new h(this, this.val$titleView, this.val$activity, i2, i3, str, 0));
        }

        @JavascriptInterface
        public void onVideoResolution(String str, int i2, int i3) {
            PreviewBottomSheet.this.preview.post(new h(this, this.val$titleView, this.val$activity, i2, i3, str, 1));
        }

        @JavascriptInterface
        public boolean publishPreviewDocumentIdentity(String str, String str2) {
            return PreviewBottomSheet.this.publishPreviewDocument(this.val$bridgeGeneration, str, str2);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PreviewCosmeticPayload {
        private final String css;
        private final String documentId;
        private final String scriptlets;
        private final String url;

        public /* synthetic */ PreviewCosmeticPayload(int i2, String str, String str2, String str3, String str4) {
            this(str, str2, str3, str4);
        }

        private PreviewCosmeticPayload(String str, String str2, String str3, String str4) {
            this.documentId = str;
            this.url = str2;
            this.css = str3;
            this.scriptlets = str4;
        }

        public boolean belongsTo(PreviewDocumentIdentity previewDocumentIdentity) {
            return TextUtils.equals(this.documentId, previewDocumentIdentity.id) && TextUtils.equals(this.url, (CharSequence) previewDocumentIdentity.url.get());
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PreviewDocumentIdentity {
        private final AtomicReference<PreviewCosmeticPayload> cosmeticPayload;
        private final String id;
        private final AtomicReference<String> url;

        private PreviewDocumentIdentity(String str, String str2) {
            this.cosmeticPayload = new AtomicReference<>();
            this.id = str;
            this.url = new AtomicReference<>(str2);
        }

        public /* synthetic */ PreviewDocumentIdentity(String str, String str2, int i2) {
            this(str, str2);
        }
    }

    private String buildPreviewDocumentBootstrapScript() {
        String quote = JSONObject.quote(PREVIEW_DOCUMENT_ID_PROPERTY);
        return vs1.m9757(zw1.m10437("(function(){try{if(window!==window.top)return;var i=window[", quote, "];if(typeof i!=='string')i=(typeof crypto!=='undefined'&&typeof crypto.randomUUID==='function')?crypto.randomUUID():Date.now().toString(36)+'_'+Math.random().toString(36).slice(2);if(typeof window.PreviewInterface!=='undefined'&&window.PreviewInterface.publishPreviewDocumentIdentity(i,String(location.href))&&!Object.prototype.hasOwnProperty.call(window,", quote, "))Object.defineProperty(window,"), quote, ",{value:i,writable:false,configurable:false});if(window.external&&!window.external.Tampermonkey)window.external.Tampermonkey={isInstalled:function(n,s,c){if(typeof c==='function')c({installed:false});}};}catch(e){}})();");
    }

    private void cancelPendingSslErrors() {
        try {
            this.sslErrorHandlerCache.m5445(new ao1(20));
            this.sslErrorHandlerCache.m5446();
        } catch (Throwable unused) {
        }
    }

    private void deliverPreviewCosmeticPayload(WebView webView, PreviewDocumentIdentity previewDocumentIdentity, PreviewCosmeticPayload previewCosmeticPayload) {
        if (isCurrentPreviewDocumentIdentity(previewDocumentIdentity) && previewCosmeticPayload.belongsTo(previewDocumentIdentity)) {
            if (!TextUtils.isEmpty(previewCosmeticPayload.css)) {
                rz0.m8940(webView, guardPreviewDocumentSource(previewCosmeticPayload.documentId, previewCosmeticPayload.url, previewCosmeticPayload.css), null);
            }
            if (TextUtils.isEmpty(previewCosmeticPayload.scriptlets)) {
                return;
            }
            rz0.m8940(webView, guardPreviewDocumentSource(previewCosmeticPayload.documentId, previewCosmeticPayload.url, previewCosmeticPayload.scriptlets), null);
        }
    }

    private void destroyPreviewResources() {
        unregisterPreviewOwnerLifecycleCallback();
        this.previewBridgeGeneration.incrementAndGet();
        synchronized (this.previewDocumentIdentity) {
            this.previewDocumentIdentity.set(null);
        }
        cancelPendingSslErrors();
        try {
            SearchActionView searchActionView = this.searchActionView;
            if (searchActionView != null) {
                searchActionView.setCallback(null);
            }
        } catch (Throwable unused) {
        }
        try {
            PinchWebview pinchWebview = this.preview;
            if (pinchWebview != null) {
                rz0.m8947(pinchWebview);
                this.preview.setOnTouchListener(null);
                this.preview.setDownloadListener(null);
                this.preview.setWebChromeClient(null);
                this.preview.setWebViewClient(new WebViewClient());
                this.preview.removeJavascriptInterface("PreviewInterface");
                this.preview.stopLoading();
                this.preview.onPause();
                this.preview.clearHistory();
                this.preview.setVisibility(8);
                this.preview.removeAllViews();
                this.preview.destroyDrawingCache();
                this.preview.destroy();
                this.preview.destroy2();
            }
        } catch (Throwable unused2) {
        }
        this.preview = null;
        this.snackView = null;
        this.subtitleView = null;
        this.downloadView = null;
        this.searchActionView = null;
        this.header = null;
        this.mSslPadLock = null;
        this.realView = null;
        this.headerHeight = 0;
        this.headerMinimumHeight = 0;
        try {
            ExecutorService executorService = this.cosmeticFilterExecutor;
            if (executorService != null) {
                executorService.shutdownNow();
                this.cosmeticFilterExecutor = null;
            }
        } catch (Throwable unused3) {
        }
        try {
            this.magnetDownloadCache.clear();
        } catch (Exception unused4) {
        }
    }

    public void enableDownloadOption(WebView webView, String str, u02 u02Var) {
        if (this.downloadView != null) {
            if (u02Var == u02.image && this.googleLensAppAvailable.get()) {
                this.downloadView.setOnLongClickListener(new c4(this, 11));
            }
            if (this.downloadView.getVisibility() != 8 || d43.m4238("data:", str)) {
                return;
            }
            String m5035 = (TextUtils.isEmpty(str) || "null".equalsIgnoreCase(str) || "undefined".equalsIgnoreCase(str)) ? "" : e10.m5035(webView.getUrl(), str);
            this.downloadView.setVisibility(0);
            this.downloadView.setOnClickListener(new r60(25, this, m5035));
        }
    }

    public String getTextWithMaxLength(String str) {
        return (str == null || str.length() <= 256) ? str : str.substring(0, Barcode.QR_CODE);
    }

    private String guardPreviewDocumentSource(String str, String str2, String str3) {
        String quote = JSONObject.quote(PREVIEW_DOCUMENT_ID_PROPERTY);
        String quote2 = JSONObject.quote(str);
        String quote3 = JSONObject.quote(str2);
        StringBuilder m10437 = zw1.m10437("(function(){if(window[", quote, "]!==", quote2, "||typeof window.PreviewInterface==='undefined'||!window.PreviewInterface.isCurrentPreviewDocument(");
        zw1.m10434(m10437, quote2, "))return;var u=String(location.href);if(u!==", quote3, "){window.PreviewInterface.publishPreviewDocumentIdentity(");
        m10437.append(quote2);
        m10437.append(",u);return;}\n");
        HashMap hashMap = d43.O;
        if (str3 == null) {
            str3 = "";
        }
        return vs1.m9757(m10437, str3, "\n})();");
    }

    public boolean handleMagnetUrl(WebView webView, String str, boolean z) {
        try {
            if (d43.f4106.get() && str.toLowerCase(Locale.ROOT).startsWith("magnet:?") && this.downloadListener != null) {
                if (!z) {
                    try {
                        this.magnetDownloadCache.clear();
                    } catch (Exception unused) {
                    }
                }
                long currentTimeMillis = System.currentTimeMillis();
                Long l = z ? this.magnetDownloadCache.get(str) : null;
                if (l == null || currentTimeMillis - l.longValue() >= 2000) {
                    error_code error_codeVar = new error_code();
                    add_torrent_params.parse_magnet_uri(str, error_codeVar);
                    if (error_codeVar.value() == 0) {
                        this.magnetDownloadCache.put(str, Long.valueOf(currentTimeMillis));
                        this.downloadListener.onMagnetDownloadStart(str, null, "", "", "application/x-bittorrent", 0L);
                        if (webView != null) {
                            webView.stopLoading();
                        }
                        return true;
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        return false;
    }

    private void installVideoDocumentStartScripts(Context context) {
        try {
            if (rz0.m9014("DOCUMENT_START_SCRIPT")) {
                String m8955 = rz0.m8955(context, "idm_video_player.js");
                if (!TextUtils.isEmpty(m8955)) {
                    da3.m4805(this.preview, m8955, Collections.singleton("*"));
                }
                String m89552 = rz0.m8955(context, "idm_iframe_agent.js");
                if (!TextUtils.isEmpty(m89552)) {
                    da3.m4805(this.preview, m89552, Collections.singleton("*"));
                }
                da3.m4805(this.preview, this.previewDocumentBootstrapScript, Collections.singleton("*"));
            }
        } catch (Throwable unused) {
        }
    }

    public boolean isCurrentPreviewDocumentIdentity(int i2, String str) {
        PreviewDocumentIdentity previewDocumentIdentity = this.previewDocumentIdentity.get();
        return this.previewBridgeGeneration.get() == i2 && previewDocumentIdentity != null && TextUtils.equals(previewDocumentIdentity.id, str);
    }

    private boolean isCurrentPreviewDocumentIdentity(PreviewDocumentIdentity previewDocumentIdentity) {
        return this.previewDocumentIdentity.get() == previewDocumentIdentity;
    }

    private boolean isMailOrIntent(String str, WebView webView, Intent intent) {
        Activity sheetActivityOrNull = getSheetActivityOrNull();
        if (intent != null) {
            openExternalAppSnackBar(webView, new bt1(5, this, intent));
            return true;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (lowerCase.startsWith("mailto:")) {
            openExternalAppSnackBar(webView, new z81(this, webView, str));
            return true;
        }
        if (lowerCase.startsWith("intent:")) {
            openExternalAppSnackBar(webView, new xd(this, str, sheetActivityOrNull, webView, 26));
            return true;
        }
        if (!lowerCase.startsWith("http://") && !lowerCase.startsWith("cid:") && !lowerCase.startsWith("https://") && !lowerCase.startsWith("file://") && !lowerCase.startsWith("folder://") && !lowerCase.startsWith("about:") && !d43.m4277(str)) {
            try {
                Uri parse = Uri.parse(str);
                if (parse != null) {
                    openExternalAppSnackBar(webView, new bt1(6, this, parse));
                    return true;
                }
            } catch (Throwable th) {
                d43.m4429(th.getMessage(), th.getClass().getName());
            }
        }
        return false;
    }

    public static /* synthetic */ void lambda$cancelPendingSslErrors$25(Pair pair) {
        ((SslErrorHandler) pair.getValue()).cancel();
    }

    public /* synthetic */ boolean lambda$enableDownloadOption$35(View view) {
        rz0.m9075(getSheetActivity(), this.initUrl, this.userAgent, "com.google.android.googlequicksearchbox");
        return true;
    }

    public /* synthetic */ void lambda$enableDownloadOption$36(String str, View view) {
        rz0.m9024(getSheetActivity(), d43.m4429(str, this.initUrl), this.referer, this.userAgent, this.useProxy, this.title, this.secureUri);
        dismiss();
    }

    public void lambda$isMailOrIntent$30(Intent intent) {
        rz0.m9030(this, intent, false, null);
    }

    public /* synthetic */ void lambda$isMailOrIntent$32(String str, WebView webView) {
        MailTo parse = MailTo.parse(str);
        rz0.m9030(this, Utils.newEmailIntent(parse.getTo(), parse.getSubject(), parse.getBody(), parse.getCc()), false, new t50(webView, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.content.Context] */
    public void lambda$isMailOrIntent$33(String str, Activity activity, WebView webView) {
        try {
            rz0.m9030(this, Intent.parseUri(str, 1), false, null);
        } catch (Throwable th) {
            if (activity == 0) {
                activity = webView.getContext();
            }
            d43.m4243(activity, th);
        }
    }

    public void lambda$isMailOrIntent$34(Uri uri) {
        rz0.m9030(this, new Intent("android.intent.action.VIEW").setDataAndType(uri, null), false, null);
    }

    public /* synthetic */ boolean lambda$onCreateSheetView$0(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            view.getParent().requestDisallowInterceptTouchEvent(this.preview.canScrollUp());
        } else if (action == 1) {
            view.getParent().requestDisallowInterceptTouchEvent(false);
        }
        view.onTouchEvent(motionEvent);
        return true;
    }

    public /* synthetic */ void lambda$onCreateSheetView$1(View view) {
        this.searchActionView.show();
    }

    public /* synthetic */ void lambda$onCreateSheetView$11(View view) {
        this.preview.reload();
    }

    public /* synthetic */ void lambda$onCreateSheetView$12(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$onCreateSheetView$13(String str, String str2, String str3, String str4, long j) {
        String str5;
        IDMDownloadListener iDMDownloadListener = this.downloadListener;
        if (iDMDownloadListener != null) {
            str5 = str4;
            iDMDownloadListener.onDownloadStart(str, d43.m4429(d43.m4402(this.preview.getUrl()) ? this.preview.getUrl() : null, this.referer), str2, str3, str5, j, false, null);
        } else {
            str5 = str4;
        }
        if (this.isRawLoad.get()) {
            this.isRawLoad.set(false);
            int m4533 = d43.m4533(d43.m4536(str, str3, str5, null), str5);
            if (m4533 == 3 || m4533 == 4 || m4533 == 5 || !d43.m4273(this.initUrl, str)) {
                return;
            }
            this.preview.loadDataWithBaseURL(this.initUrl, "<!DOCTYPE html><html><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no\"><head></head><body style='margin: 10px 10px 10px 15px;'><p style='text-align: center; color: red;'>Unable to preview</p></body></html>", "text/html", "utf-8", null);
        }
    }

    public void lambda$onCreateSheetView$2(Activity activity, View view) {
        DownloadInfo dir = new DownloadInfo(true).setDir(d43.m4505(activity, d43.m4567(activity).m7897(), 7, false));
        dir.setWifiOnly(d43.m4561(activity, false).f11001).setUri(this.initUrl).setSecureUri(this.secureUri).setReferer(this.referer).setUserAgent(this.userAgent).setRetry(d43.m4561(activity, false).f11024).setMaxRetries(d43.m4561(activity, false).f11026).setProxy(this.useProxy).setThreadnum(d43.m4561(activity, false).f11066, true).setDefaultLimits(activity);
        this.downloadRunnable.mo1159(dir);
        dismiss();
    }

    public /* synthetic */ void lambda$onCreateSheetView$3(Activity activity, View view) {
        rz0.m9024(activity, this.initUrl, this.referer, this.userAgent, this.useProxy, this.title, this.secureUri);
        dismiss();
    }

    public /* synthetic */ boolean lambda$onCreateSheetView$4(Activity activity, View view) {
        rz0.m9075(activity, this.initUrl, this.userAgent, "com.google.android.googlequicksearchbox");
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
    
        if (i.d43.m4371(r4, r5, false) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (i.d43.m4371(r4, r3.initUrl, false) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0029, code lost:
    
        i.d43.m4315(r4, getString(com.turbr00t.idm.R.string.unable_to_copy_text), 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        i.d43.m4244(r4, getString(com.turbr00t.idm.R.string.message_link_copied), 1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean lambda$onCreateSheetView$5(Activity activity, String str, MenuItem menuItem) {
        if (menuItem.getItemId() != 1) {
            if (menuItem.getItemId() == 2) {
            }
        }
        return true;
    }

    public void lambda$onCreateSheetView$6(Activity activity, ImageView imageView) {
        String url = this.preview.getUrl();
        if (TextUtils.isEmpty(url) || d43.m4273(this.initUrl, url)) {
            if (d43.m4371(activity, this.initUrl, false)) {
                d43.m4244(activity, getString(R.string.message_link_copied), 1);
                return;
            } else {
                d43.m4315(activity, getString(R.string.unable_to_copy_text), 1);
                return;
            }
        }
        PopupMenu popupMenu = new PopupMenu(activity, imageView);
        popupMenu.getMenu().add(1, 1, 1, activity.getString(R.string.initial_url));
        popupMenu.getMenu().add(1, 2, 1, activity.getString(R.string.current_url));
        popupMenu.setOnMenuItemClickListener(new ma1(this, activity, url, 15));
        popupMenu.show();
    }

    public /* synthetic */ boolean lambda$onCreateSheetView$7(String str, MenuItem menuItem) {
        if (menuItem.getItemId() != 1) {
            if (menuItem.getItemId() == 2) {
                this.openTabRunnable.mo1159(new Pair(getDialog(), str));
            }
            return true;
        }
        this.openTabRunnable.mo1159(new Pair(getDialog(), this.initUrl));
        dismiss();
        return true;
    }

    public /* synthetic */ void lambda$onCreateSheetView$8(Activity activity, ImageView imageView, View view) {
        String url = this.preview.getUrl();
        if (TextUtils.isEmpty(url) || d43.m4273(this.initUrl, url)) {
            this.openTabRunnable.mo1159(new Pair(getDialog(), this.initUrl));
            dismiss();
            return;
        }
        PopupMenu popupMenu = new PopupMenu(activity, imageView);
        popupMenu.getMenu().add(1, 1, 1, activity.getString(R.string.initial_url));
        popupMenu.getMenu().add(1, 2, 1, activity.getString(R.string.current_url));
        popupMenu.setOnMenuItemClickListener(new hu0(29, this, url));
        popupMenu.show();
    }

    public static /* synthetic */ boolean lambda$onCreateSheetView$9(Runnable runnable, View view) {
        runnable.run();
        return true;
    }

    public static void lambda$onReceivedSslError$16(Activity activity, mi1 mi1Var, View view) {
        Bundle bundle = new Bundle();
        AppSettingInfo appSettingInfo = new AppSettingInfo();
        appSettingInfo.f17542 = 3;
        bundle.putParcelable("ext_app_setting", appSettingInfo);
        activity.startActivityForResult(new Intent(activity, (Class<?>) SettingsActivity.class).putExtra(":android:show_fragment", SettingsActivity.TAB_PRIVACY_FRAGMENT_NAME).putExtra(":android:show_fragment_args", bundle), 148);
    }

    public static /* synthetic */ boolean lambda$onReceivedSslError$17(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return true;
    }

    private static /* synthetic */ void lambda$onReceivedSslError$18(mi1 mi1Var, Pair pair) {
        if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
            d43.m4309(2, (String) pair.getKey());
        }
        ((SslErrorHandler) pair.getValue()).proceed();
    }

    public void lambda$onReceivedSslError$19(mi1 mi1Var, m30 m30Var) {
        fu fuVar = this.sslErrorHandlerCache;
        Lock readLock = fuVar.f5775.readLock();
        try {
            readLock.lock();
            Iterator it = fuVar.f5776.iterator();
            while (it.hasNext()) {
                lambda$onReceivedSslError$18(mi1Var, (Pair) it.next());
            }
            readLock.unlock();
            this.sslErrorHandlerCache.m5446();
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    private static /* synthetic */ void lambda$onReceivedSslError$20(mi1 mi1Var, Pair pair) {
        if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
            d43.m4309(1, (String) pair.getKey());
        }
        ((SslErrorHandler) pair.getValue()).cancel();
    }

    public void lambda$onReceivedSslError$21(mi1 mi1Var, m30 m30Var) {
        fu fuVar = this.sslErrorHandlerCache;
        Lock readLock = fuVar.f5775.readLock();
        try {
            readLock.lock();
            Iterator it = fuVar.f5776.iterator();
            while (it.hasNext()) {
                lambda$onReceivedSslError$20(mi1Var, (Pair) it.next());
            }
            readLock.unlock();
            this.sslErrorHandlerCache.m5446();
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    public static /* synthetic */ void lambda$openExternalAppSnackBar$26() {
    }

    public /* synthetic */ void lambda$publishPreviewDocument$14(PreviewDocumentIdentity previewDocumentIdentity) {
        PinchWebview pinchWebview = this.preview;
        if (pinchWebview == null || !isCurrentPreviewDocumentIdentity(previewDocumentIdentity)) {
            return;
        }
        schedulePreviewCosmeticFilters(pinchWebview);
    }

    public /* synthetic */ void lambda$schedulePreviewCosmeticFilters$15(PreviewDocumentIdentity previewDocumentIdentity, String str, String str2, WebView webView) {
        try {
            PreviewCosmeticPayload previewCosmeticPayload = (PreviewCosmeticPayload) previewDocumentIdentity.cosmeticPayload.get();
            if (previewCosmeticPayload == null || !previewCosmeticPayload.belongsTo(previewDocumentIdentity)) {
                StringPair m8981 = rz0.m8981(this.adBlock, str, 0, str2);
                if (m8981 == null || !isCurrentPreviewDocumentIdentity(previewDocumentIdentity) || !TextUtils.equals(str, (CharSequence) previewDocumentIdentity.url.get())) {
                    return;
                }
                previewCosmeticPayload = new PreviewCosmeticPayload(0, previewDocumentIdentity.id, str, m8981.getKey(), m8981.getVal());
                previewDocumentIdentity.cosmeticPayload.set(previewCosmeticPayload);
            }
            if (previewCosmeticPayload.belongsTo(previewDocumentIdentity) && isCurrentPreviewDocumentIdentity(previewDocumentIdentity)) {
                deliverPreviewCosmeticPayload(webView, previewDocumentIdentity, previewCosmeticPayload);
            }
        } catch (Throwable unused) {
        }
    }

    public static void lambda$shouldOverrideLoading$28(UserScript userScript, Activity activity) {
        try {
            if (!k13.m6389(d43.f4112).m6459(Collections.singletonList(userScript))) {
                throw new Exception(activity.getString(R.string.userscripts_save_failed));
            }
            d43.m4244(activity, activity.getString(R.string.userscript_x_installed, userScript.getName()), 1);
        } catch (Exception e) {
            d43.m4243(activity, e);
        }
    }

    public static /* synthetic */ void lambda$shouldOverrideLoading$29(Activity activity, UserScript userScript) {
        p7.m8078().m8122(new bt1(4, userScript, activity));
    }

    public /* synthetic */ void lambda$updateSSlState$24(String str) {
        int i2;
        SslState sslState;
        if (TextUtils.isEmpty(str) || "about:blank".equalsIgnoreCase(str) || ay2.m3569(str) || d43.m4238("data:", str) || (sslState = getSslState(str)) == null) {
            i2 = 8;
        } else {
            if (sslState.getType() == SslState.Type.VALID) {
                this.mSslPadLock.setImageResource(R.drawable.ic_ssl_valid);
            } else {
                this.mSslPadLock.setImageResource(sslState.getType() == SslState.Type.INVALID ? R.drawable.ic_ssl_invalid : R.drawable.ic_no_ssl);
            }
            i2 = 0;
        }
        this.mSslPadLock.setVisibility(i2);
    }

    private void loadInitialPreviewContent() {
        PinchWebview pinchWebview;
        String str;
        StringBuilder sb;
        try {
            boolean isEmpty = TextUtils.isEmpty(this.referer);
            u02 u02Var = this.requestType;
            if (isEmpty) {
                if (u02Var != u02.media) {
                    this.preview.loadUrl(this.initUrl);
                    return;
                }
                this.isRawLoad.set(false);
                boolean z = this.isAudio;
                pinchWebview = this.preview;
                str = this.initUrl;
                if (z) {
                    sb = new StringBuilder("<!DOCTYPE html><html><meta name='viewport' content='width=device-width, height=device-height'><head><style>body{margin: 0;height: 100%;} audio{position: absolute; top: 0; right: 0; bottom: 0; left: 0; margin: auto; max-width: 100%; max-height: 100%; user-select: none;}</style></head><body><audio controls width='100%' height='100%'><source src='");
                    sb.append(this.initUrl);
                    sb.append("'></audio></body></html>");
                } else {
                    sb = new StringBuilder("<!DOCTYPE html><html><meta name='viewport' content='width=device-width, height=device-height'><head><style>body{margin: 0;height: 100%;} video{position: absolute; top: 0; right: 0; bottom: 0; left: 0; margin: auto; max-width: 100%; max-height: 100%; user-select: none;}</style></head><body><video controls width='100%' height='100%'><source src='");
                    sb.append(this.initUrl);
                    sb.append("'></video></body></html>");
                }
            } else {
                if (u02Var != u02.media) {
                    HashMap hashMap = new HashMap(1);
                    hashMap.put(LightningView.HEADER_REFERER, this.referer);
                    this.preview.loadUrl(this.initUrl, hashMap);
                    return;
                }
                this.isRawLoad.set(false);
                boolean z2 = this.isAudio;
                pinchWebview = this.preview;
                str = this.referer;
                if (z2) {
                    sb = new StringBuilder("<!DOCTYPE html><html><meta name='viewport' content='width=device-width, height=device-height'><head><style>body{margin: 0;height: 100%;} audio{position: absolute; top: 0; right: 0; bottom: 0; left: 0; margin: auto; max-width: 100%; max-height: 100%; user-select: none;}</style></head><body><audio controls width='100%' height='100%'><source src='");
                    sb.append(this.initUrl);
                    sb.append("'></audio></body></html>");
                } else {
                    sb = new StringBuilder("<!DOCTYPE html><html><meta name='viewport' content='width=device-width, height=device-height'><head><style>body{margin: 0;height: 100%;} video{position: absolute; top: 0; right: 0; bottom: 0; left: 0; margin: auto; max-width: 100%; max-height: 100%; user-select: none;}</style></head><body><video controls width='100%' height='100%'><source src='");
                    sb.append(this.initUrl);
                    sb.append("'></video></body></html>");
                }
            }
            pinchWebview.loadDataWithBaseURL(str, sb.toString(), "text/html", "utf-8", null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static PreviewBottomSheet newInstance(Context context, String str, AdBlock adBlock) {
        PreviewBottomSheet previewBottomSheet = new PreviewBottomSheet();
        previewBottomSheet.initUrl = str;
        previewBottomSheet.enableJavascript = Boolean.TRUE;
        previewBottomSheet.useProxy = d43.m4567(context).f11258;
        previewBottomSheet.adBlock = adBlock;
        return previewBottomSheet;
    }

    public static PreviewBottomSheet newInstance(Context context, String str, AdBlock adBlock, Set<String> set) {
        PreviewBottomSheet previewBottomSheet = new PreviewBottomSheet();
        previewBottomSheet.initUrl = str;
        previewBottomSheet.enableJavascript = Boolean.TRUE;
        previewBottomSheet.useProxy = d43.m4567(context).f11258;
        previewBottomSheet.adBlock = adBlock;
        if (set != null) {
            previewBottomSheet.hideElementsTemp.addAll(set);
        }
        return previewBottomSheet;
    }

    public static PreviewBottomSheet newInstance(String str, Boolean bool, Bitmap bitmap, n9 n9Var, boolean z, boolean z2) {
        PreviewBottomSheet previewBottomSheet = new PreviewBottomSheet();
        previewBottomSheet.initUrl = str;
        previewBottomSheet.iconBmp = bitmap;
        previewBottomSheet.openTabRunnable = n9Var;
        previewBottomSheet.allowLinkCopy = z;
        previewBottomSheet.enableJavascript = bool;
        previewBottomSheet.useProxy = z2;
        return previewBottomSheet;
    }

    public static PreviewBottomSheet newInstance(boolean z, String str, String str2, String str3, String str4, String str5, Map<String, String> map, u02 u02Var, boolean z2, String str6, n9 n9Var, n9 n9Var2, boolean z3, IDMDownloadListener iDMDownloadListener, AdBlock adBlock, boolean z4, boolean z5, boolean z6) {
        PreviewBottomSheet previewBottomSheet = new PreviewBottomSheet();
        previewBottomSheet.incognito = z;
        previewBottomSheet.initUrl = str;
        previewBottomSheet.referer = str2;
        previewBottomSheet.cookies = str3;
        previewBottomSheet.userAgent = str4;
        previewBottomSheet.videoResolution = str5;
        previewBottomSheet.additionalHeaders = map;
        previewBottomSheet.requestType = u02Var;
        previewBottomSheet.isAudio = z2;
        previewBottomSheet.title = str6;
        previewBottomSheet.downloadRunnable = n9Var;
        previewBottomSheet.openTabRunnable = n9Var2;
        previewBottomSheet.allowLinkCopy = z3;
        previewBottomSheet.downloadListener = iDMDownloadListener;
        previewBottomSheet.adBlock = adBlock;
        previewBottomSheet.secureUri = z4;
        previewBottomSheet.useProxy = z5;
        previewBottomSheet.blockImages = z6;
        return previewBottomSheet;
    }

    private void openExternalAppSnackBar(WebView webView, Runnable runnable) {
        int i2;
        try {
            try {
                Context context = webView.getContext();
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                ox0 m4567 = d43.m4567(context);
                String originalUrl = webView.getOriginalUrl();
                m4567.getClass();
                WebsiteSettingsInfo m4679 = d43.m4679(originalUrl, true);
                if (m4679 == null || (i2 = m4679.getAllowOpenExternalApp()) == -1) {
                    i2 = m4567.f11289;
                } else {
                    atomicBoolean.set(true);
                }
                if (i2 == 1) {
                    runnable.run();
                } else if (i2 == 0) {
                    openSnackBar(d43.m4451(context, atomicBoolean.get() ? R.string.action_x_blocked_due_to_site_settings : R.string.action_x_blocked_due_to_settings, context.getString(R.string.allow_website_open_external_app)), context.getString(R.string.close), new e5(15), 6000);
                } else {
                    openSnackBar(context.getString(R.string.website_trying_open_app), context.getString(R.string.action_allow), runnable, 6000);
                }
            } catch (IllegalArgumentException unused) {
                if (isActivityDestroyed()) {
                    return;
                }
                new ei1(getSheetActivity()).canceledOnTouchOutside(false).content(R.string.website_trying_open_app).positiveText(R.string.action_allow).negativeText(R.string.action_block).onPositive(new r4(runnable, 4)).show();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void openSnackBar(CharSequence charSequence, CharSequence charSequence2, Runnable runnable, int i2) {
        SnackView snackView = this.snackView;
        if (snackView != null) {
            snackView.show(charSequence, charSequence2, runnable, i2);
        }
    }

    public boolean publishPreviewDocument(int i2, String str, String str2) {
        if (this.previewBridgeGeneration.get() != i2 || TextUtils.isEmpty(str) || str2 == null) {
            return false;
        }
        synchronized (this.previewDocumentIdentity) {
            if (this.previewBridgeGeneration.get() != i2) {
                return false;
            }
            final PreviewDocumentIdentity previewDocumentIdentity = this.previewDocumentIdentity.get();
            if (previewDocumentIdentity == null || !TextUtils.equals(previewDocumentIdentity.id, str)) {
                previewDocumentIdentity = new PreviewDocumentIdentity(str, str2, 0);
                this.previewDocumentIdentity.set(previewDocumentIdentity);
            } else if (!TextUtils.equals((String) previewDocumentIdentity.url.getAndSet(str2), str2)) {
                previewDocumentIdentity.cosmeticPayload.set(null);
            }
            p7.m8078().m8117(new Runnable() { // from class: acr.browser.lightning.bottomsheets.f
                @Override // java.lang.Runnable
                public final void run() {
                    PreviewBottomSheet.this.lambda$publishPreviewDocument$14(previewDocumentIdentity);
                }
            });
            return true;
        }
    }

    private void schedulePreviewCosmeticFilters(final WebView webView) {
        final PreviewDocumentIdentity previewDocumentIdentity;
        if (this.adblockerEnabled.get() && (previewDocumentIdentity = this.previewDocumentIdentity.get()) != null && isCurrentPreviewDocumentIdentity(previewDocumentIdentity)) {
            final String str = (String) previewDocumentIdentity.url.get();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PreviewCosmeticPayload previewCosmeticPayload = (PreviewCosmeticPayload) previewDocumentIdentity.cosmeticPayload.get();
            if (previewCosmeticPayload != null && previewCosmeticPayload.belongsTo(previewDocumentIdentity)) {
                deliverPreviewCosmeticPayload(webView, previewDocumentIdentity, previewCosmeticPayload);
                return;
            }
            ExecutorService executorService = this.cosmeticFilterExecutor;
            final String str2 = this.cosmeticCssInjectTagName;
            if (executorService == null || TextUtils.isEmpty(str2)) {
                return;
            }
            try {
                executorService.execute(new Runnable() { // from class: acr.browser.lightning.bottomsheets.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewBottomSheet.this.lambda$schedulePreviewCosmeticFilters$15(previewDocumentIdentity, str, str2, webView);
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public void setSubtitle(String str) {
        ETextView eTextView = this.subtitleView;
        if (eTextView != null) {
            if (ay2.m3569(str)) {
                str = null;
            }
            eTextView.setTextWithVisibility(str);
        }
    }

    private static boolean setVisibility(View view, int i2) {
        if (view == null || view.getVisibility() == i2) {
            return false;
        }
        view.setVisibility(i2);
        return true;
    }

    public boolean shouldOverrideLoading(WebView webView, String str, boolean z, boolean z2) {
        PinchWebview pinchWebview;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (!lowerCase.startsWith("javascript:")) {
            if (!d43.m4635(str)) {
                if (handleMagnetUrl(null, str, true)) {
                    return true;
                }
                ak0 m3516 = ak0.m3516(str, webView.getUrl());
                if (m3516 != null) {
                    Activity sheetActivityOrNull = z ? getSheetActivityOrNull() : null;
                    if (sheetActivityOrNull == null) {
                        return true;
                    }
                    idm.internet.download.manager.a.m10858(sheetActivityOrNull, webView, m3516, z2);
                    return true;
                }
                if (d43.m4402(str) && lowerCase.endsWith(".user.js")) {
                    if (!z) {
                        return true;
                    }
                    Activity sheetActivity = getSheetActivity();
                    idm.internet.download.manager.a.m10878(sheetActivity, webView, str, z2, new vy0(sheetActivity, 1));
                    return true;
                }
                boolean isMailOrIntent = isMailOrIntent(str, webView, null);
                if (!isMailOrIntent && !this.secureUri) {
                    setSubtitle(getTextWithMaxLength(str));
                }
                if (!isMailOrIntent || (pinchWebview = this.preview) == null) {
                    return isMailOrIntent;
                }
                pinchWebview.setYoutube(d43.m4286(str));
                return isMailOrIntent;
            }
            Activity sheetActivityOrNull2 = getSheetActivityOrNull();
            if (sheetActivityOrNull2 != null) {
                sheetActivityOrNull2.startActivity(new Intent(sheetActivityOrNull2, (Class<?>) CustomThemePreviewActivity.class).setData(Uri.parse(str)));
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r7 != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        r3 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r7 == false) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void toggleToolbarSearchLayout(boolean z) {
        int i2;
        if (this.headerHeight <= 0) {
            this.headerHeight = this.header.getHeight();
        }
        for (int i3 = 0; i3 < this.header.getChildCount(); i3++) {
            View childAt = this.header.getChildAt(i3);
            int id = childAt.getId();
            int i4 = this.headerMinimumHeight;
            if (id == R.id.search_actionview) {
                int i5 = this.headerHeight;
                if (i4 != i5 && i5 > 0) {
                    ViewGroup viewGroup = this.header;
                    this.headerMinimumHeight = i5;
                    viewGroup.setMinimumHeight(i5);
                }
            } else if (i4 != 0) {
                ViewGroup viewGroup2 = this.header;
                this.headerMinimumHeight = 0;
                viewGroup2.setMinimumHeight(0);
            }
            setVisibility(childAt, i2);
        }
    }

    public void unregisterPreviewOwnerLifecycleCallback() {
        Activity activity = this.previewOwnerActivity;
        this.previewOwnerActivity = null;
        if (activity != null) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this.previewOwnerLifecycleCallback);
        }
    }

    /* renamed from: ۦۗۦ */
    public static /* synthetic */ void m1232(PreviewBottomSheet previewBottomSheet, WebView webView, String str) {
        previewBottomSheet.lambda$isMailOrIntent$32(str, webView);
    }

    /* renamed from: ۦۘۥ */
    public static /* synthetic */ void m1249(PreviewBottomSheet previewBottomSheet, Activity activity, ImageView imageView) {
        previewBottomSheet.lambda$onCreateSheetView$6(activity, imageView);
    }

    @Override // i.r
    public void configureSheet(p pVar) {
        pVar.f11425 = true;
        pVar.f11428 = true;
    }

    @Override // i.r, i.c01
    public View getAnchorView() {
        MarginRelativeLayout marginRelativeLayout = this.realView;
        View sheetView = getSheetView();
        HashMap hashMap = d43.O;
        return marginRelativeLayout == null ? sheetView : marginRelativeLayout;
    }

    public SslState getSslState(String str) {
        return rz0.m8952(str, this.sslState);
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public boolean isToolbarBackgroundWhite() {
        return false;
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onCollapse(SearchActionView searchActionView) {
        toggleToolbarSearchLayout(false);
        PinchWebview pinchWebview = this.preview;
        if (pinchWebview != null) {
            pinchWebview.clearMatches();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(33:6|(1:8)(1:100)|9|(2:10|11)|(31:13|(1:15)(1:96)|16|(3:89|90|91)(3:18|19|(1:21)(1:22))|23|(1:25)(1:88)|26|(1:28)(1:87)|29|30|31|(2:33|(1:35)(1:84))(1:85)|36|(1:38)|39|(1:41)(1:83)|42|43|(1:45)(2:76|(1:81)(12:80|47|(1:51)|52|(10:54|(1:56)(1:74)|57|(2:59|(1:61))(1:(1:73))|62|(1:64)(1:71)|65|(1:67)(1:70)|68|69)|75|62|(0)(0)|65|(0)(0)|68|69))|46|47|(2:49|51)|52|(0)|75|62|(0)(0)|65|(0)(0)|68|69)|97|23|(0)(0)|26|(0)(0)|29|30|31|(0)(0)|36|(0)|39|(0)(0)|42|43|(0)(0)|46|47|(0)|52|(0)|75|62|(0)(0)|65|(0)(0)|68|69) */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0206 A[Catch: all -> 0x0262, TryCatch #1 {all -> 0x0262, blocks: (B:31:0x01fc, B:33:0x0206, B:36:0x021a, B:38:0x0221, B:39:0x0224, B:41:0x0254, B:42:0x025f, B:83:0x0257, B:85:0x0216), top: B:30:0x01fc }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0221 A[Catch: all -> 0x0262, TryCatch #1 {all -> 0x0262, blocks: (B:31:0x01fc, B:33:0x0206, B:36:0x021a, B:38:0x0221, B:39:0x0224, B:41:0x0254, B:42:0x025f, B:83:0x0257, B:85:0x0216), top: B:30:0x01fc }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0254 A[Catch: all -> 0x0262, TryCatch #1 {all -> 0x0262, blocks: (B:31:0x01fc, B:33:0x0206, B:36:0x021a, B:38:0x0221, B:39:0x0224, B:41:0x0254, B:42:0x025f, B:83:0x0257, B:85:0x0216), top: B:30:0x01fc }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0257 A[Catch: all -> 0x0262, TryCatch #1 {all -> 0x0262, blocks: (B:31:0x01fc, B:33:0x0206, B:36:0x021a, B:38:0x0221, B:39:0x0224, B:41:0x0254, B:42:0x025f, B:83:0x0257, B:85:0x0216), top: B:30:0x01fc }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0216 A[Catch: all -> 0x0262, TryCatch #1 {all -> 0x0262, blocks: (B:31:0x01fc, B:33:0x0206, B:36:0x021a, B:38:0x0221, B:39:0x0224, B:41:0x0254, B:42:0x025f, B:83:0x0257, B:85:0x0216), top: B:30:0x01fc }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017c  */
    @Override // i.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateSheetView(q qVar, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        boolean z;
        boolean z2;
        Bitmap bitmap;
        ImageView imageView;
        View.OnClickListener onClickListener;
        boolean z3;
        Activity activity;
        PinchWebview pinchWebview;
        WebChromeClient anonymousClass5;
        final Activity activity2 = qVar.f11924;
        int i2 = qVar.f11921.f9279;
        this.googleLensAppAvailable.set(d43.m4655(activity2, "com.google.android.googlequicksearchbox"));
        final int i3 = 1;
        if (TextUtils.isEmpty(this.initUrl)) {
            d43.m4315(activity2, activity2.getString(R.string.bottom_sheet_requires_preview_url, "PreviewBottomSheet"), 1);
            dismiss();
            return new View(qVar.f11923);
        }
        this.cosmeticFilterExecutor = Executors.newSingleThreadExecutor();
        this.cosmeticCssInjectTagName = rz0.m8994(10);
        final int i4 = 0;
        this.adblockerEnabled.set(this.adBlock != null);
        int incrementAndGet = this.previewBridgeGeneration.incrementAndGet();
        this.previewDocumentIdentity.set(null);
        MarginRelativeLayout marginRelativeLayout = (MarginRelativeLayout) layoutInflater.inflate(R.layout.bottomsheet_preview, viewGroup, false);
        this.realView = marginRelativeLayout;
        SnackView snackView = (SnackView) marginRelativeLayout.findViewById(R.id.snackview);
        this.snackView = snackView;
        snackView.addAdditionalView(this.realView.findViewById(R.id.snackview_bottom_margin));
        this.header = (ViewGroup) this.realView.findViewById(R.id.header);
        this.searchActionView = (SearchActionView) this.realView.findViewById(R.id.search_actionview);
        ImageView imageView2 = (ImageView) this.realView.findViewById(R.id.icon);
        TextView textView = (TextView) this.realView.findViewById(R.id.titleText);
        this.mSslPadLock = (ImageView) this.realView.findViewById(R.id.search_ssl_status);
        this.subtitleView = (ETextView) this.realView.findViewById(R.id.subtitle);
        ImageView imageView3 = (ImageView) this.realView.findViewById(R.id.open);
        View view = (ImageView) this.realView.findViewById(R.id.refresh);
        this.downloadView = (ImageView) this.realView.findViewById(R.id.download);
        View view2 = (ImageView) this.realView.findViewById(R.id.close);
        AnimatedProgressBar animatedProgressBar = (AnimatedProgressBar) this.realView.findViewById(R.id.progress_view);
        this.preview = (PinchWebview) this.realView.findViewById(R.id.preview);
        try {
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        if (rz0.m9014("FORCE_DARK")) {
            String queryParameter = d43.m4238("https://www.apps2sd.info/themes/", this.initUrl) ? Uri.parse(this.initUrl).getQueryParameter("dark") : null;
            if (HomeTabInfo.ALL_FRAG_POS.equals(queryParameter)) {
                try {
                    rz0.m9077(this.preview.getSettings(), false);
                    z2 = true;
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                    th.printStackTrace();
                    z2 = z;
                    this.preview.setBackgroundColor(ContextCompat.getColor(activity2, z2 ? R.color.background_dark : R.color.background));
                    this.preview.setOnTouchListener(new ay1(this, 0));
                    this.searchActionView.setCallback(this);
                    this.realView.findViewById(R.id.iconLL).setOnClickListener(new View.OnClickListener(this) { // from class: i.by1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ PreviewBottomSheet f3493;

                        {
                            this.f3493 = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            int i5 = i3;
                            PreviewBottomSheet previewBottomSheet = this.f3493;
                            if (i5 == 0) {
                                previewBottomSheet.lambda$onCreateSheetView$12(view3);
                            } else if (i5 != 1) {
                                previewBottomSheet.lambda$onCreateSheetView$11(view3);
                            } else {
                                previewBottomSheet.lambda$onCreateSheetView$1(view3);
                            }
                        }
                    });
                    Drawable mutate = ContextCompat.getDrawable(this.realView.getContext(), R.drawable.ic_action_web_dark).mutate();
                    applyStandardSheetChrome(this.header, null, textView, new View[]{imageView3, view, this.downloadView, view2}, null, null, new View[0]);
                    this.subtitleView.setTextColor(i2);
                    mutate.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
                    bitmap = this.iconBmp;
                    if (bitmap != null) {
                    }
                    this.preview.setIncognito(this.incognito);
                    WebSettings settings = this.preview.getSettings();
                    Boolean bool = this.enableJavascript;
                    settings.setJavaScriptEnabled(bool == null ? !d43.m4567(activity2).m7927(this.useProxy) : bool.booleanValue());
                    if (this.blockImages) {
                    }
                    settings.setDomStorageEnabled(true);
                    settings.setCacheMode(-1);
                    settings.setDatabaseEnabled(true);
                    settings.setSupportZoom(true);
                    settings.setBuiltInZoomControls(true);
                    settings.setDisplayZoomControls(false);
                    settings.setAllowContentAccess(true);
                    settings.setAllowFileAccess(true);
                    settings.setJavaScriptCanOpenWindowsAutomatically(true);
                    settings.setSupportMultipleWindows(false);
                    settings.setUseWideViewPort(true);
                    settings.setLoadWithOverviewMode(true);
                    settings.setMediaPlaybackRequiresUserGesture(false);
                    settings.setUserAgentString(!TextUtils.isEmpty(this.userAgent) ? this.userAgent : d43.m4524(activity2, d43.m4573(activity2)));
                    int i5 = 8;
                    if (this.downloadRunnable != null) {
                    }
                    imageView.setOnClickListener(onClickListener);
                    if (this.requestType == u02.image) {
                    }
                    if (!this.secureUri) {
                    }
                    imageView3.setVisibility(8);
                    final int i6 = 2;
                    view.setOnClickListener(new View.OnClickListener(this) { // from class: i.by1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ PreviewBottomSheet f3493;

                        {
                            this.f3493 = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            int i52 = i6;
                            PreviewBottomSheet previewBottomSheet = this.f3493;
                            if (i52 == 0) {
                                previewBottomSheet.lambda$onCreateSheetView$12(view3);
                            } else if (i52 != 1) {
                                previewBottomSheet.lambda$onCreateSheetView$11(view3);
                            } else {
                                previewBottomSheet.lambda$onCreateSheetView$1(view3);
                            }
                        }
                    });
                    view2.setOnClickListener(new View.OnClickListener(this) { // from class: i.by1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ PreviewBottomSheet f3493;

                        {
                            this.f3493 = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            int i52 = i4;
                            PreviewBottomSheet previewBottomSheet = this.f3493;
                            if (i52 == 0) {
                                previewBottomSheet.lambda$onCreateSheetView$12(view3);
                            } else if (i52 != 1) {
                                previewBottomSheet.lambda$onCreateSheetView$11(view3);
                            } else {
                                previewBottomSheet.lambda$onCreateSheetView$1(view3);
                            }
                        }
                    });
                    textView.setText(R.string.loading);
                    setSubtitle(this.secureUri ? getString(R.string.this_is_secure_url) : getTextWithMaxLength(this.initUrl));
                    this.preview.setDownloadListener(new DownloadListener() { // from class: i.cy1
                        @Override // android.webkit.DownloadListener
                        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                            PreviewBottomSheet.this.lambda$onCreateSheetView$13(str, str2, str3, str4, j);
                        }
                    });
                    z3 = this.adblockerEnabled.get();
                    PinchWebview pinchWebview2 = this.preview;
                    if (z3) {
                    }
                    pinchWebview.setWebChromeClient(anonymousClass5);
                    this.preview.addJavascriptInterface(new AnonymousClass6(incrementAndGet, textView, activity), "PreviewInterface");
                    installVideoDocumentStartScripts(activity);
                    return this.realView;
                }
            } else {
                boolean equals = "0".equals(queryParameter);
                PinchWebview pinchWebview3 = this.preview;
                if (equals) {
                    rz0.m9077(pinchWebview3.getSettings(), false);
                } else {
                    z2 = rz0.m9085(pinchWebview3, this.initUrl, true, true);
                }
            }
            this.preview.setBackgroundColor(ContextCompat.getColor(activity2, z2 ? R.color.background_dark : R.color.background));
            this.preview.setOnTouchListener(new ay1(this, 0));
            this.searchActionView.setCallback(this);
            this.realView.findViewById(R.id.iconLL).setOnClickListener(new View.OnClickListener(this) { // from class: i.by1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ PreviewBottomSheet f3493;

                {
                    this.f3493 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    int i52 = i3;
                    PreviewBottomSheet previewBottomSheet = this.f3493;
                    if (i52 == 0) {
                        previewBottomSheet.lambda$onCreateSheetView$12(view3);
                    } else if (i52 != 1) {
                        previewBottomSheet.lambda$onCreateSheetView$11(view3);
                    } else {
                        previewBottomSheet.lambda$onCreateSheetView$1(view3);
                    }
                }
            });
            Drawable mutate2 = ContextCompat.getDrawable(this.realView.getContext(), R.drawable.ic_action_web_dark).mutate();
            applyStandardSheetChrome(this.header, null, textView, new View[]{imageView3, view, this.downloadView, view2}, null, null, new View[0]);
            this.subtitleView.setTextColor(i2);
            mutate2.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
            bitmap = this.iconBmp;
            if (bitmap != null) {
                imageView2.setImageBitmap(bitmap);
            } else {
                imageView2.setImageDrawable(mutate2);
            }
            this.preview.setIncognito(this.incognito);
            WebSettings settings2 = this.preview.getSettings();
            Boolean bool2 = this.enableJavascript;
            settings2.setJavaScriptEnabled(bool2 == null ? !d43.m4567(activity2).m7927(this.useProxy) : bool2.booleanValue());
            if (this.blockImages) {
                settings2.setLoadsImagesAutomatically(false);
            }
            settings2.setDomStorageEnabled(true);
            settings2.setCacheMode(-1);
            settings2.setDatabaseEnabled(true);
            settings2.setSupportZoom(true);
            settings2.setBuiltInZoomControls(true);
            settings2.setDisplayZoomControls(false);
            settings2.setAllowContentAccess(true);
            settings2.setAllowFileAccess(true);
            settings2.setJavaScriptCanOpenWindowsAutomatically(true);
            settings2.setSupportMultipleWindows(false);
            settings2.setUseWideViewPort(true);
            settings2.setLoadWithOverviewMode(true);
            settings2.setMediaPlaybackRequiresUserGesture(false);
            settings2.setUserAgentString(!TextUtils.isEmpty(this.userAgent) ? this.userAgent : d43.m4524(activity2, d43.m4573(activity2)));
            int i52 = 8;
            if (this.downloadRunnable != null) {
                imageView = this.downloadView;
                onClickListener = new View.OnClickListener(this) { // from class: i.dy1

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ PreviewBottomSheet f4730;

                    {
                        this.f4730 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        int i7 = i4;
                        Activity activity3 = activity2;
                        PreviewBottomSheet previewBottomSheet = this.f4730;
                        if (i7 != 0) {
                            previewBottomSheet.lambda$onCreateSheetView$3(activity3, view3);
                        } else {
                            previewBottomSheet.lambda$onCreateSheetView$2(activity3, view3);
                        }
                    }
                };
            } else {
                u02 u02Var = this.requestType;
                if (u02Var != u02.media && u02Var != u02.image) {
                    this.downloadView.setVisibility(8);
                    if (this.requestType == u02.image && this.googleLensAppAvailable.get()) {
                        this.downloadView.setOnLongClickListener(new rj(1, this, activity2));
                    }
                    if (!this.secureUri) {
                        z81 z81Var = this.allowLinkCopy ? new z81(this, activity2, imageView3, i52) : null;
                        if (this.openTabRunnable != null) {
                            imageView3.setOnClickListener(new k4(this, activity2, imageView3, 21));
                            if (z81Var != null) {
                                imageView3.setOnLongClickListener(new c4(z81Var, 10));
                            }
                        } else if (z81Var != null) {
                            imageView3.setImageResource(R.drawable.ic_action_toolbar_copy_link);
                            imageView3.setOnClickListener(new n2(z81Var, 17));
                        }
                        final int i62 = 2;
                        view.setOnClickListener(new View.OnClickListener(this) { // from class: i.by1

                            /* renamed from: ۦۖۙ, reason: contains not printable characters */
                            public final /* synthetic */ PreviewBottomSheet f3493;

                            {
                                this.f3493 = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                int i522 = i62;
                                PreviewBottomSheet previewBottomSheet = this.f3493;
                                if (i522 == 0) {
                                    previewBottomSheet.lambda$onCreateSheetView$12(view3);
                                } else if (i522 != 1) {
                                    previewBottomSheet.lambda$onCreateSheetView$11(view3);
                                } else {
                                    previewBottomSheet.lambda$onCreateSheetView$1(view3);
                                }
                            }
                        });
                        view2.setOnClickListener(new View.OnClickListener(this) { // from class: i.by1

                            /* renamed from: ۦۖۙ, reason: contains not printable characters */
                            public final /* synthetic */ PreviewBottomSheet f3493;

                            {
                                this.f3493 = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                int i522 = i4;
                                PreviewBottomSheet previewBottomSheet = this.f3493;
                                if (i522 == 0) {
                                    previewBottomSheet.lambda$onCreateSheetView$12(view3);
                                } else if (i522 != 1) {
                                    previewBottomSheet.lambda$onCreateSheetView$11(view3);
                                } else {
                                    previewBottomSheet.lambda$onCreateSheetView$1(view3);
                                }
                            }
                        });
                        textView.setText(R.string.loading);
                        setSubtitle(this.secureUri ? getString(R.string.this_is_secure_url) : getTextWithMaxLength(this.initUrl));
                        this.preview.setDownloadListener(new DownloadListener() { // from class: i.cy1
                            @Override // android.webkit.DownloadListener
                            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                                PreviewBottomSheet.this.lambda$onCreateSheetView$13(str, str2, str3, str4, j);
                            }
                        });
                        z3 = this.adblockerEnabled.get();
                        PinchWebview pinchWebview22 = this.preview;
                        if (z3) {
                            pinchWebview22.setWebViewClient(new AnonymousClass2(activity2, imageView2));
                            pinchWebview = this.preview;
                            activity = activity2;
                            anonymousClass5 = new WebChromeClient() { // from class: acr.browser.lightning.bottomsheets.PreviewBottomSheet.3
                                final /* synthetic */ Activity val$activity;
                                final /* synthetic */ ImageView val$iconView;
                                final /* synthetic */ AnimatedProgressBar val$pageProgressBar;
                                final /* synthetic */ TextView val$titleView;
                                final /* synthetic */ Drawable val$webDrawable;

                                public AnonymousClass3(ImageView imageView22, Drawable mutate22, TextView textView2, Activity activity3, AnimatedProgressBar animatedProgressBar2) {
                                    r2 = imageView22;
                                    r3 = mutate22;
                                    r4 = textView2;
                                    r5 = activity3;
                                    r6 = animatedProgressBar2;
                                }

                                @Override // android.webkit.WebChromeClient
                                public void onProgressChanged(WebView webView, int i22) {
                                    super.onProgressChanged(webView, i22);
                                    r6.setProgress(i22);
                                    try {
                                        String m4508 = d43.m4508(webView.getUrl());
                                        PreviewBottomSheet previewBottomSheet = PreviewBottomSheet.this;
                                        rz0.m8942(webView, m4508, previewBottomSheet.previewDocumentBootstrapScript, previewBottomSheet.hideElementsTemp);
                                    } catch (Throwable unused) {
                                    }
                                }

                                @Override // android.webkit.WebChromeClient
                                public void onReceivedIcon(WebView webView, Bitmap bitmap2) {
                                    ImageView imageView4 = r2;
                                    if (bitmap2 != null) {
                                        imageView4.setImageBitmap(bitmap2);
                                    } else {
                                        imageView4.setImageDrawable(r3);
                                    }
                                }

                                @Override // android.webkit.WebChromeClient
                                public void onReceivedTitle(WebView webView, String str) {
                                    TextView textView2;
                                    CharSequence textWithMaxLength;
                                    int i22;
                                    if (!PreviewBottomSheet.this.isAudio) {
                                        if (!TextUtils.isEmpty(PreviewBottomSheet.this.videoResolution)) {
                                            textView2 = r4;
                                            textWithMaxLength = TextUtils.concat(r5.getString(R.string.video), " (", PreviewBottomSheet.this.videoResolution, ")");
                                        } else if (PreviewBottomSheet.this.secureUri && d43.m4402(str)) {
                                            i22 = R.string.this_is_secure_url;
                                        } else {
                                            textView2 = r4;
                                            textWithMaxLength = PreviewBottomSheet.this.getTextWithMaxLength(d43.m4429(str, r5.getString(R.string.untitled)));
                                        }
                                        textView2.setText(textWithMaxLength);
                                        return;
                                    }
                                    i22 = R.string.audio;
                                    r4.setText(i22);
                                }
                            };
                        } else {
                            activity3 = activity2;
                            pinchWebview22.setWebViewClient(new WebViewClient() { // from class: acr.browser.lightning.bottomsheets.PreviewBottomSheet.4
                                final /* synthetic */ ImageView val$iconView;

                                public AnonymousClass4(ImageView imageView22) {
                                    r2 = imageView22;
                                }

                                @Override // android.webkit.WebViewClient
                                public void onFormResubmission(WebView webView, Message message, Message message2) {
                                    PreviewBottomSheet.this.onFormResubmission(webView, message, message2);
                                }

                                @Override // android.webkit.WebViewClient
                                public void onPageFinished(WebView webView, String str) {
                                    rz0.m8940(PreviewBottomSheet.this.preview, "(function() {if (document.body.childElementCount == 1) {var video = document.querySelector('body > video');if (video !== null) {var source = video.querySelectorAll('source');try {if (source.length == 1 && source[0].getAttribute('type').startsWith('audio/')) {window.PreviewInterface.onAudioResolution(source[0].getAttribute('src'));return;}} catch (err134) {}if (video.videoWidth > 0) {window.PreviewInterface.onVideoResolution(source.length > 0 ? source[0].getAttribute('src') : '', video.videoWidth, video.videoHeight);} else {video.addEventListener('loadedmetadata', function() {var s = this.querySelectorAll('source');if (this.videoWidth > 0) {window.PreviewInterface.onVideoResolution(s.length > 0 ? s[0].getAttribute('src') : '', this.videoWidth, this.videoHeight);} else {try {if (s.length == 1 && s[0].getAttribute('type').startsWith('audio/')) {window.PreviewInterface.onAudioResolution(s[0].getAttribute('src'));}} catch (err134) {}}}, false);}} else {var audio = document.querySelector('body > audio');if (audio != null) {var source = audio.querySelectorAll('source');window.PreviewInterface.onAudioResolution(source.length > 0 ? source[0].getAttribute('src') : '');} else {var image = document.querySelector('body > img');if(image != null) {if(image.width > 0) {window.PreviewInterface.onImageResolution(image.src, image.width, image.height);} else {image.addEventListener('load', function() {if(this.width > 0) {window.PreviewInterface.onImageResolution(this.src, this.width, this.height);}}, false);}}}}}})();" + PreviewBottomSheet.this.previewDocumentBootstrapScript, null);
                                    super.onPageFinished(webView, str);
                                }

                                @Override // android.webkit.WebViewClient
                                public void onPageStarted(WebView webView, String str, Bitmap bitmap2) {
                                    rz0.m8947(webView);
                                    String m4426 = d43.m4426(str);
                                    if (bitmap2 != null) {
                                        r2.setImageBitmap(bitmap2);
                                    }
                                    if (!d43.m4273(PreviewBottomSheet.this.urlWithSslError, m4426)) {
                                        PreviewBottomSheet.this.sslState = URLUtil.isHttpsUrl(m4426) ? new SslState(SslState.Type.VALID) : new SslState(SslState.Type.NONE);
                                    }
                                    PreviewBottomSheet.this.updateSSlState(m4426);
                                    if (!PreviewBottomSheet.this.secureUri) {
                                        PreviewBottomSheet previewBottomSheet = PreviewBottomSheet.this;
                                        previewBottomSheet.setSubtitle(previewBottomSheet.getTextWithMaxLength(m4426));
                                    }
                                    PreviewBottomSheet.this.handleMagnetUrl(webView, m4426, false);
                                    super.onPageStarted(webView, m4426, bitmap2);
                                }

                                @Override // android.webkit.WebViewClient
                                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                                    PreviewBottomSheet.this.onReceivedSslError(webView, sslErrorHandler, sslError);
                                }

                                @Override // android.webkit.WebViewClient
                                public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                                    return PreviewBottomSheet.this.shouldOverrideLoading(webView, d43.m4426(webResourceRequest.getUrl().toString()), webResourceRequest.isForMainFrame(), webResourceRequest.hasGesture());
                                }

                                @Override // android.webkit.WebViewClient
                                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                                    return PreviewBottomSheet.this.shouldOverrideLoading(webView, d43.m4426(str), true, true);
                                }
                            });
                            pinchWebview = this.preview;
                            anonymousClass5 = new WebChromeClient() { // from class: acr.browser.lightning.bottomsheets.PreviewBottomSheet.5
                                final /* synthetic */ Activity val$activity;
                                final /* synthetic */ ImageView val$iconView;
                                final /* synthetic */ AnimatedProgressBar val$pageProgressBar;
                                final /* synthetic */ TextView val$titleView;
                                final /* synthetic */ Drawable val$webDrawable;

                                public AnonymousClass5(ImageView imageView22, Drawable mutate22, TextView textView2, Activity activity3, AnimatedProgressBar animatedProgressBar2) {
                                    r2 = imageView22;
                                    r3 = mutate22;
                                    r4 = textView2;
                                    r5 = activity3;
                                    r6 = animatedProgressBar2;
                                }

                                @Override // android.webkit.WebChromeClient
                                public void onProgressChanged(WebView webView, int i22) {
                                    super.onProgressChanged(webView, i22);
                                    r6.setProgress(i22);
                                    try {
                                        rz0.m8942(webView, d43.m4508(webView.getUrl()), null, PreviewBottomSheet.this.hideElementsTemp);
                                    } catch (Throwable unused) {
                                    }
                                }

                                @Override // android.webkit.WebChromeClient
                                public void onReceivedIcon(WebView webView, Bitmap bitmap2) {
                                    ImageView imageView4 = r2;
                                    if (bitmap2 != null) {
                                        imageView4.setImageBitmap(bitmap2);
                                    } else {
                                        imageView4.setImageDrawable(r3);
                                    }
                                }

                                @Override // android.webkit.WebChromeClient
                                public void onReceivedTitle(WebView webView, String str) {
                                    TextView textView2;
                                    CharSequence textWithMaxLength;
                                    int i22;
                                    if (!PreviewBottomSheet.this.isAudio) {
                                        if (!TextUtils.isEmpty(PreviewBottomSheet.this.videoResolution)) {
                                            textView2 = r4;
                                            textWithMaxLength = TextUtils.concat(r5.getString(R.string.video), " (", PreviewBottomSheet.this.videoResolution, ")");
                                        } else if (PreviewBottomSheet.this.secureUri && d43.m4402(str)) {
                                            i22 = R.string.this_is_secure_url;
                                        } else {
                                            textView2 = r4;
                                            textWithMaxLength = PreviewBottomSheet.this.getTextWithMaxLength(d43.m4429(str, r5.getString(R.string.untitled)));
                                        }
                                        textView2.setText(textWithMaxLength);
                                        return;
                                    }
                                    i22 = R.string.audio;
                                    r4.setText(i22);
                                }
                            };
                        }
                        pinchWebview.setWebChromeClient(anonymousClass5);
                        this.preview.addJavascriptInterface(new AnonymousClass6(incrementAndGet, textView2, activity3), "PreviewInterface");
                        installVideoDocumentStartScripts(activity3);
                        return this.realView;
                    }
                    imageView3.setVisibility(8);
                    final int i622 = 2;
                    view.setOnClickListener(new View.OnClickListener(this) { // from class: i.by1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ PreviewBottomSheet f3493;

                        {
                            this.f3493 = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            int i522 = i622;
                            PreviewBottomSheet previewBottomSheet = this.f3493;
                            if (i522 == 0) {
                                previewBottomSheet.lambda$onCreateSheetView$12(view3);
                            } else if (i522 != 1) {
                                previewBottomSheet.lambda$onCreateSheetView$11(view3);
                            } else {
                                previewBottomSheet.lambda$onCreateSheetView$1(view3);
                            }
                        }
                    });
                    view2.setOnClickListener(new View.OnClickListener(this) { // from class: i.by1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ PreviewBottomSheet f3493;

                        {
                            this.f3493 = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            int i522 = i4;
                            PreviewBottomSheet previewBottomSheet = this.f3493;
                            if (i522 == 0) {
                                previewBottomSheet.lambda$onCreateSheetView$12(view3);
                            } else if (i522 != 1) {
                                previewBottomSheet.lambda$onCreateSheetView$11(view3);
                            } else {
                                previewBottomSheet.lambda$onCreateSheetView$1(view3);
                            }
                        }
                    });
                    textView2.setText(R.string.loading);
                    setSubtitle(this.secureUri ? getString(R.string.this_is_secure_url) : getTextWithMaxLength(this.initUrl));
                    this.preview.setDownloadListener(new DownloadListener() { // from class: i.cy1
                        @Override // android.webkit.DownloadListener
                        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                            PreviewBottomSheet.this.lambda$onCreateSheetView$13(str, str2, str3, str4, j);
                        }
                    });
                    z3 = this.adblockerEnabled.get();
                    PinchWebview pinchWebview222 = this.preview;
                    if (z3) {
                    }
                    pinchWebview.setWebChromeClient(anonymousClass5);
                    this.preview.addJavascriptInterface(new AnonymousClass6(incrementAndGet, textView2, activity3), "PreviewInterface");
                    installVideoDocumentStartScripts(activity3);
                    return this.realView;
                }
                imageView = this.downloadView;
                onClickListener = new View.OnClickListener(this) { // from class: i.dy1

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ PreviewBottomSheet f4730;

                    {
                        this.f4730 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        int i7 = i3;
                        Activity activity3 = activity2;
                        PreviewBottomSheet previewBottomSheet = this.f4730;
                        if (i7 != 0) {
                            previewBottomSheet.lambda$onCreateSheetView$3(activity3, view3);
                        } else {
                            previewBottomSheet.lambda$onCreateSheetView$2(activity3, view3);
                        }
                    }
                };
            }
            imageView.setOnClickListener(onClickListener);
            if (this.requestType == u02.image) {
                this.downloadView.setOnLongClickListener(new rj(1, this, activity2));
            }
            if (!this.secureUri) {
            }
            imageView3.setVisibility(8);
            final int i6222 = 2;
            view.setOnClickListener(new View.OnClickListener(this) { // from class: i.by1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ PreviewBottomSheet f3493;

                {
                    this.f3493 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    int i522 = i6222;
                    PreviewBottomSheet previewBottomSheet = this.f3493;
                    if (i522 == 0) {
                        previewBottomSheet.lambda$onCreateSheetView$12(view3);
                    } else if (i522 != 1) {
                        previewBottomSheet.lambda$onCreateSheetView$11(view3);
                    } else {
                        previewBottomSheet.lambda$onCreateSheetView$1(view3);
                    }
                }
            });
            view2.setOnClickListener(new View.OnClickListener(this) { // from class: i.by1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ PreviewBottomSheet f3493;

                {
                    this.f3493 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    int i522 = i4;
                    PreviewBottomSheet previewBottomSheet = this.f3493;
                    if (i522 == 0) {
                        previewBottomSheet.lambda$onCreateSheetView$12(view3);
                    } else if (i522 != 1) {
                        previewBottomSheet.lambda$onCreateSheetView$11(view3);
                    } else {
                        previewBottomSheet.lambda$onCreateSheetView$1(view3);
                    }
                }
            });
            textView2.setText(R.string.loading);
            setSubtitle(this.secureUri ? getString(R.string.this_is_secure_url) : getTextWithMaxLength(this.initUrl));
            this.preview.setDownloadListener(new DownloadListener() { // from class: i.cy1
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    PreviewBottomSheet.this.lambda$onCreateSheetView$13(str, str2, str3, str4, j);
                }
            });
            z3 = this.adblockerEnabled.get();
            PinchWebview pinchWebview2222 = this.preview;
            if (z3) {
            }
            pinchWebview.setWebChromeClient(anonymousClass5);
            this.preview.addJavascriptInterface(new AnonymousClass6(incrementAndGet, textView2, activity3), "PreviewInterface");
            installVideoDocumentStartScripts(activity3);
            return this.realView;
        }
        z2 = false;
        this.preview.setBackgroundColor(ContextCompat.getColor(activity2, z2 ? R.color.background_dark : R.color.background));
        this.preview.setOnTouchListener(new ay1(this, 0));
        this.searchActionView.setCallback(this);
        this.realView.findViewById(R.id.iconLL).setOnClickListener(new View.OnClickListener(this) { // from class: i.by1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ PreviewBottomSheet f3493;

            {
                this.f3493 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i522 = i3;
                PreviewBottomSheet previewBottomSheet = this.f3493;
                if (i522 == 0) {
                    previewBottomSheet.lambda$onCreateSheetView$12(view3);
                } else if (i522 != 1) {
                    previewBottomSheet.lambda$onCreateSheetView$11(view3);
                } else {
                    previewBottomSheet.lambda$onCreateSheetView$1(view3);
                }
            }
        });
        Drawable mutate22 = ContextCompat.getDrawable(this.realView.getContext(), R.drawable.ic_action_web_dark).mutate();
        applyStandardSheetChrome(this.header, null, textView2, new View[]{imageView3, view, this.downloadView, view2}, null, null, new View[0]);
        this.subtitleView.setTextColor(i2);
        mutate22.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
        bitmap = this.iconBmp;
        if (bitmap != null) {
        }
        this.preview.setIncognito(this.incognito);
        WebSettings settings22 = this.preview.getSettings();
        Boolean bool22 = this.enableJavascript;
        settings22.setJavaScriptEnabled(bool22 == null ? !d43.m4567(activity2).m7927(this.useProxy) : bool22.booleanValue());
        if (this.blockImages) {
        }
        settings22.setDomStorageEnabled(true);
        settings22.setCacheMode(-1);
        settings22.setDatabaseEnabled(true);
        settings22.setSupportZoom(true);
        settings22.setBuiltInZoomControls(true);
        settings22.setDisplayZoomControls(false);
        settings22.setAllowContentAccess(true);
        settings22.setAllowFileAccess(true);
        settings22.setJavaScriptCanOpenWindowsAutomatically(true);
        settings22.setSupportMultipleWindows(false);
        settings22.setUseWideViewPort(true);
        settings22.setLoadWithOverviewMode(true);
        settings22.setMediaPlaybackRequiresUserGesture(false);
        settings22.setUserAgentString(!TextUtils.isEmpty(this.userAgent) ? this.userAgent : d43.m4524(activity2, d43.m4573(activity2)));
        int i522 = 8;
        if (this.downloadRunnable != null) {
        }
        imageView.setOnClickListener(onClickListener);
        if (this.requestType == u02.image) {
        }
        if (!this.secureUri) {
        }
        imageView3.setVisibility(8);
        final int i62222 = 2;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: i.by1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ PreviewBottomSheet f3493;

            {
                this.f3493 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i5222 = i62222;
                PreviewBottomSheet previewBottomSheet = this.f3493;
                if (i5222 == 0) {
                    previewBottomSheet.lambda$onCreateSheetView$12(view3);
                } else if (i5222 != 1) {
                    previewBottomSheet.lambda$onCreateSheetView$11(view3);
                } else {
                    previewBottomSheet.lambda$onCreateSheetView$1(view3);
                }
            }
        });
        view2.setOnClickListener(new View.OnClickListener(this) { // from class: i.by1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ PreviewBottomSheet f3493;

            {
                this.f3493 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i5222 = i4;
                PreviewBottomSheet previewBottomSheet = this.f3493;
                if (i5222 == 0) {
                    previewBottomSheet.lambda$onCreateSheetView$12(view3);
                } else if (i5222 != 1) {
                    previewBottomSheet.lambda$onCreateSheetView$11(view3);
                } else {
                    previewBottomSheet.lambda$onCreateSheetView$1(view3);
                }
            }
        });
        textView2.setText(R.string.loading);
        setSubtitle(this.secureUri ? getString(R.string.this_is_secure_url) : getTextWithMaxLength(this.initUrl));
        this.preview.setDownloadListener(new DownloadListener() { // from class: i.cy1
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                PreviewBottomSheet.this.lambda$onCreateSheetView$13(str, str2, str3, str4, j);
            }
        });
        z3 = this.adblockerEnabled.get();
        PinchWebview pinchWebview22222 = this.preview;
        if (z3) {
        }
        pinchWebview.setWebChromeClient(anonymousClass5);
        this.preview.addJavascriptInterface(new AnonymousClass6(incrementAndGet, textView2, activity3), "PreviewInterface");
        installVideoDocumentStartScripts(activity3);
        return this.realView;
    }

    @Override // i.r
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.previewOwnerDestroyed) {
            return;
        }
        super.onDismiss(dialogInterface);
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onExpand(SearchActionView searchActionView) {
        toggleToolbarSearchLayout(true);
        PinchWebview pinchWebview = this.preview;
        if (pinchWebview != null) {
            pinchWebview.clearMatches();
        }
    }

    @Override // acr.browser.lightning.view.WebViewTextFindListener
    public void onFindResultReceived(int i2, int i3, boolean z) {
        SearchActionView searchActionView = this.searchActionView;
        if (!z || searchActionView == null) {
            return;
        }
        searchActionView.enableNextPrevious(i3 > 1);
        searchActionView.setCounterText(i3 > 0 ? TextUtils.concat(String.valueOf(i2 + 1), "/", String.valueOf(i3)) : d43.m4384(ContextCompat.getColor(searchActionView.getContext(), R.color.failureColor), "0/0"));
    }

    public void onFormResubmission(WebView webView, Message message, Message message2) {
        ei1 ei1Var = new ei1(getSheetActivity());
        ei1Var.title(getString(R.string.title_form_resubmission));
        ei1Var.content(getString(R.string.message_form_resubmission)).cancelable(false).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new l91(message2, 1)).onNegative(new l91(message, 2));
        ei1Var.show();
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onNext(SearchActionView searchActionView, String str) {
        PinchWebview pinchWebview = this.preview;
        if (pinchWebview != null) {
            pinchWebview.findNext(true, this);
        }
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onPrevious(SearchActionView searchActionView, String str) {
        PinchWebview pinchWebview = this.preview;
        if (pinchWebview != null) {
            pinchWebview.findNext(false, this);
        }
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onQueryTextChange(SearchActionView searchActionView, String str) {
        if (!TextUtils.isEmpty(str)) {
            PinchWebview pinchWebview = this.preview;
            if (pinchWebview != null) {
                pinchWebview.findInPage(str, this);
                return;
            }
            return;
        }
        searchActionView.setCounterText(null);
        searchActionView.enableNextPrevious(false);
        PinchWebview pinchWebview2 = this.preview;
        if (pinchWebview2 != null) {
            pinchWebview2.clearMatches();
        }
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onQueryTextSubmit(SearchActionView searchActionView, String str) {
        PinchWebview pinchWebview = this.preview;
        if (pinchWebview != null) {
            pinchWebview.findNext(true, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        boolean z;
        Integer num;
        String url = sslError.getUrl();
        this.urlWithSslError = url;
        if (TextUtils.isEmpty(url)) {
            this.urlWithSslError = webView.getUrl();
        }
        SslState.Type type = SslState.Type.INVALID;
        this.sslState = new SslState(type, sslError);
        try {
            rz0.f13202.put(d43.m4615(this.urlWithSslError), new SslState(type, sslError));
        } catch (Throwable unused) {
        }
        updateSSlState(this.urlWithSslError);
        ox0 m4567 = d43.m4567(webView.getContext());
        String str = this.urlWithSslError;
        m4567.getClass();
        final int i2 = 1;
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        final int i3 = 0;
        if (m4679 != null) {
            if (m4679.getIgnoreSSLErrors() == 1) {
                z = true;
            } else if (m4679.getIgnoreSSLErrors() == 0) {
                z = false;
            }
            if (!z) {
                String m4508 = d43.m4508(this.urlWithSslError);
                int intValue = (TextUtils.isEmpty(m4508) || (num = (Integer) d43.f4169.get(m4508)) == null) ? 0 : num.intValue();
                if (intValue != 2) {
                    if (intValue == 1) {
                        sslErrorHandler.cancel();
                        return;
                    }
                    int m5448 = this.sslErrorHandlerCache.m5448();
                    fu fuVar = this.sslErrorHandlerCache;
                    if (m5448 != 0) {
                        fuVar.m5447(new Pair(m4508, sslErrorHandler));
                        return;
                    }
                    fuVar.m5447(new Pair(m4508, sslErrorHandler));
                    ArrayList m8965 = rz0.m8965(sslError);
                    StringBuilder sb = new StringBuilder();
                    Iterator it = m8965.iterator();
                    while (it.hasNext()) {
                        Integer num2 = (Integer) it.next();
                        sb.append(" - ");
                        sb.append(getString(num2.intValue()));
                        sb.append('\n');
                    }
                    String string = getString(R.string.message_insecure_connection, sb.toString());
                    Activity sheetActivity = getSheetActivity();
                    ei1 title = new ei1(sheetActivity).title(getString(R.string.title_warning));
                    title.titleRightIcon(d43.m4716(sheetActivity) ? R.drawable.ic_action_settings_small_dark : R.drawable.ic_action_settings_small_light, new b40(sheetActivity, 7));
                    title.content(string).cancelable(false).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).items(getString(R.string.remember_my_choice_for_this_website)).itemsCallbackMultiChoice(new Integer[]{0}, new ao1(19)).onPositive(new li1(this) { // from class: i.ey1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ PreviewBottomSheet f5266;

                        {
                            this.f5266 = this;
                        }

                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i4 = i3;
                            PreviewBottomSheet previewBottomSheet = this.f5266;
                            if (i4 != 0) {
                                previewBottomSheet.lambda$onReceivedSslError$21(mi1Var, m30Var);
                            } else {
                                previewBottomSheet.lambda$onReceivedSslError$19(mi1Var, m30Var);
                            }
                        }
                    }).onNegative(new li1(this) { // from class: i.ey1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ PreviewBottomSheet f5266;

                        {
                            this.f5266 = this;
                        }

                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i4 = i2;
                            PreviewBottomSheet previewBottomSheet = this.f5266;
                            if (i4 != 0) {
                                previewBottomSheet.lambda$onReceivedSslError$21(mi1Var, m30Var);
                            } else {
                                previewBottomSheet.lambda$onReceivedSslError$19(mi1Var, m30Var);
                            }
                        }
                    });
                    title.show();
                    return;
                }
            }
            sslErrorHandler.proceed();
        }
        z = m4567.f11266;
        if (!z) {
        }
        sslErrorHandler.proceed();
    }

    @Override // i.r
    public boolean onSheetBackPressed(q qVar) {
        SearchActionView searchActionView = this.searchActionView;
        if (searchActionView != null && searchActionView.getVisibility() == 0) {
            this.searchActionView.hide();
            return true;
        }
        PinchWebview pinchWebview = this.preview;
        if (pinchWebview == null || !pinchWebview.canGoBack()) {
            return false;
        }
        this.preview.goBack();
        return true;
    }

    @Override // i.r
    public void onSheetSetupFailed(q qVar, View view, Throwable th) {
        destroyPreviewResources();
    }

    @Override // i.r
    public void onSheetShown(q qVar, BottomSheetDialog bottomSheetDialog) {
        try {
            this.preview.resumeTimers();
        } catch (Throwable unused) {
        }
        loadInitialPreviewContent();
    }

    @Override // i.r
    public void onSheetViewCreated(q qVar, View view) {
        this.previewOwnerDestroyed = false;
        Activity activity = qVar.f11924;
        this.previewOwnerActivity = activity;
        activity.getApplication().registerActivityLifecycleCallbacks(this.previewOwnerLifecycleCallback);
    }

    @Override // i.r
    public void onSheetViewDestroyed(q qVar, View view) {
        destroyPreviewResources();
    }

    @Override // i.r
    public PreviewBottomSheet setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        super.setOnDismissListener(onDismissListener);
        return this;
    }

    public void updateSSlState(String str) {
        Activity sheetActivityOrNull;
        try {
            if (this.mSslPadLock == null || (sheetActivityOrNull = getSheetActivityOrNull()) == null) {
                return;
            }
            sheetActivityOrNull.runOnUiThread(new bt1(7, this, str));
        } catch (Throwable unused) {
        }
    }
}
