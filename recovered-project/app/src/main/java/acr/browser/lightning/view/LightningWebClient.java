package acr.browser.lightning.view;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.MainActivity;
import acr.browser.lightning.activity.SettingsActivity;
import acr.browser.lightning.activity.WebSiteSettingsActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.browser.BrowserPresenter;
import acr.browser.lightning.controller.UIController;
import acr.browser.lightning.database.passwords.PasswordAutofillManager;
import acr.browser.lightning.dialog.AdblockerHelper;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.PageTranslator;
import acr.browser.lightning.utils.Preconditions;
import acr.browser.lightning.utils.ProxyUtils;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.utils.WebClientFilterInfo;
import acr.browser.lightning.view.LightningWebClient;
import acr.browser.lightning.view.SslState;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.MailTo;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.util.Base64;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.content.ContextCompat;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.DataUsageInfo;
import com.aspsine.multithreaddownload.core.Pair;
import com.aspsine.multithreaddownload.util.Credential;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.frostwire.jlibtorrent.swig.add_torrent_params;
import com.frostwire.jlibtorrent.swig.error_code;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.a52;
import i.ai;
import i.ak0;
import i.ay2;
import i.bb1;
import i.bd3;
import i.bk0;
import i.c01;
import i.c43;
import i.ce;
import i.cz;
import i.d43;
import i.d91;
import i.dz2;
import i.e10;
import i.e5;
import i.e91;
import i.ei1;
import i.ez2;
import i.f30;
import i.fd1;
import i.fu;
import i.g91;
import i.ga3;
import i.gz2;
import i.h91;
import i.hk;
import i.hu0;
import i.i91;
import i.j01;
import i.j91;
import i.ja0;
import i.jk;
import i.jw0;
import i.k13;
import i.k91;
import i.ko;
import i.kr0;
import i.l91;
import i.lz2;
import i.m1;
import i.m30;
import i.mi1;
import i.mz;
import i.n9;
import i.om2;
import i.ox0;
import i.p7;
import i.r4;
import i.rz0;
import i.se;
import i.sr1;
import i.t50;
import i.t80;
import i.ti;
import i.u02;
import i.vs1;
import i.w52;
import i.wj;
import i.z42;
import i.z80;
import i.z81;
import i.zw1;
import idm.internet.download.manager.AppSettingInfo;
import idm.internet.download.manager.CustomThemePreviewActivity;
import idm.internet.download.manager.userscript.UserScript;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.inject.Inject;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LightningWebClient extends WebViewClient {
    private static final String AD_MAIN_RESPONSE_PART1 = "<!DOCTYPE html><html><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\"><style>*{box-sizing:border-box}html,body{min-height:100%}html{-webkit-text-size-adjust:100%}body{min-height:100vh;margin:0;padding:20px 20px 32px;background:#f7f9fb;color:#191c1e;font:15px/1.45 sans-serif}.ad-block-page{width:100%;max-width:560px;margin:0 auto;word-wrap:break-word;overflow-wrap:break-word}.ad-block-card{width:calc(100% - 20px);margin:0 10px;padding:16px;background:#fff;border:1px solid #c6c6cd;border-radius:12px;box-shadow:0 4px 20px rgba(15,23,42,.05)}.message{margin:0;color:#45464d;font-size:14px;line-height:20px}.message b{color:#191c1e;font-weight:600}.filter-block{margin-top:16px;padding:12px;border:1px solid #c6c6cd;border-radius:8px;background:#f2f4f6;color:#45464d;font:500 13px/1.4 monospace;text-align:start}.filter-block code{font:inherit;color:inherit}.btn_whitelist{display:flex;align-items:center;justify-content:space-between;width:calc(100% - 20px);min-height:52px;margin:16px 10px 0;padding:14px 16px;border:1px solid #c6c6cd;border-left:2px solid #191c1e;border-radius:8px;background:#fff;color:#191c1e;box-shadow:0 3px 10px rgba(15,23,42,.05);font-size:15px;font-weight:600;line-height:20px;text-decoration:none}.btn_whitelist:after{content:'\\203a';width:18px;flex:0 0 18px;color:#191c1e;text-align:center;font-size:24px;font-weight:400;line-height:18px}.btn_whitelist:active{background:#eef1f3}@media(max-height:620px){body{padding:15px 6px 6px}.ad-block-card{padding:12px;border-radius:10px}.message{font-size:13px;line-height:1.38}.filter-block{margin-top:8px;padding:7px 9px;border-radius:7px;font-size:12px;line-height:1.35}.btn_whitelist{width:calc(100% - 20px);min-height:48px;margin:6px 10px 0;padding:8px 10px;border-radius:8px;box-shadow:none;font-size:14px;line-height:18px}.ad-block-card+.btn_whitelist{margin-top:12px}.btn_whitelist:after{width:14px;flex-basis:14px;font-size:21px;line-height:16px}}</style></head><body><main class=\"ad-block-page\" dir=\"auto\"><section class=\"ad-block-card\">";
    private static final String AD_MAIN_RESPONSE_PART2 = "</main></body></html>";
    private static final int CHROMIUM_ERR_CONNECTION_RESET = -101;
    private static final float CRASH_DIALOG_CONTENT_TEXT_SIZE_SP = 14.0f;
    private static final float CRASH_DIALOG_COPY_ICON_SIZE_DP = 18.0f;
    private static final int CRASH_DIALOG_URL_MAX_LENGTH = 100;
    private static final int MAX_RENDERER_RECOVERY_RETRIES = 3;
    private static final String NO_REFERER_SENTINEL = "\u0000";
    private static final String TELEGRAM_ERROR_MESSAGE_ID = "idm_telegram_message";
    private static final String VPN_ERROR_MESSAGE_ID = "idm_vpn_message";
    private StringPair cosmeticFiltersInfo;
    private long cosmeticFiltersInfoGeneration;
    private String cosmeticFiltersInfoPendingUrl;
    private String cosmeticFiltersInfoUrl;
    private final Activity mActivity;

    @Inject
    AdBlock mAdBlock;
    private final LightningView mLightningView;

    @Inject
    ProxyUtils mProxyUtils;
    private final UIController mUIController;
    private WClient mWClient;
    private String mWebViewUrl;
    private int observedHistorySize;
    private volatile String pageAcceptLanguage;
    private UrlSkipHistoryMarker pendingUrlSkipHistoryMarker;
    private SslState sslState;
    private int translatePromptGeneration;
    private volatile String urlSkipPage;
    private String urlWithSslError;
    private static final AtomicBoolean isCrashDialogShowing = new AtomicBoolean(false);
    private static final Set<String> cloudflareErrorDomain = new ConcurrentSkipListSet();
    private static final String CSS_INJECT_TAG_NAME = rz0.m8994(10);
    private static final Pattern GOOGLE_DOMAIN = Pattern.compile("(?:^|\\.)google\\.(?:com?\\.)?[a-z]{2,3}$");
    private volatile boolean usedSavedCredentials = false;
    private volatile boolean usedSavedCredentialsProxy = false;
    private final ConcurrentHashMap<String, StringPair> referers = new ConcurrentHashMap<>();
    private final LruCache<String, String> refererCache = new LruCache<>(1000);
    private final List<UrlSkipHistoryMarker> urlSkipHistoryMarkers = new ArrayList();
    private int observedHistoryCurrentIndex = -1;
    private final AtomicReference<BlockedPageControls> blockedPageControls = new AtomicReference<>();
    private final Map<String, Long> magnetDownloadCache = new HashMap();
    private final ConcurrentHashMap<String, Map<String, String>> urlHeadersCache = new ConcurrentHashMap<>();
    private boolean backPressed = false;
    private boolean forwardPressed = false;
    private int translateDecisionGeneration = -1;
    private boolean reloaded = false;
    private final Map<String, Boolean> javascriptOneShotData = new ConcurrentHashMap();
    private final Object cosmeticFilterLock = new Object();
    private long cosmeticFiltersInfoEngineVersion = -1;
    private final ExecutorService cosmeticFilterExecutor = Executors.newSingleThreadExecutor();
    private final AtomicLong tempDisableCaptureMediaForNonGetRequestsTime = new AtomicLong(0);
    private final fu sslErrorHandlerCache = new fu();
    private final AtomicReference<Runnable> onPageStartCallback = new AtomicReference<>();
    private final AtomicBoolean pageInLoading = new AtomicBoolean(false);
    private final RendererRecoveryRetryTracker rendererRecoveryRetryTracker = new RendererRecoveryRetryTracker();
    public String lastPageStarted = null;
    private final AtomicBoolean mIsRunning = new AtomicBoolean(false);
    private float mZoomScale = 0.0f;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningWebClient$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends bb1 {
        final /* synthetic */ String val$blockedDomain;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c01 c01Var, String str) {
            super(c01Var);
            r3 = str;
        }

        @Override // i.xg0
        public Void doInBackground() {
            LightningWebClient lightningWebClient = LightningWebClient.this;
            lightningWebClient.mAdBlock.addWhiteList(lightningWebClient.mActivity, r3);
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r1) {
            LightningWebClient.this.mLightningView.reload();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningWebClient$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends kr0 {
        final /* synthetic */ String val$cUrl;
        final /* synthetic */ Map val$headers;
        final /* synthetic */ PasswordAutofillManager.MainFrameNavigationRequest val$navigationRequest;
        final /* synthetic */ String val$pageUrl;
        final /* synthetic */ StringBuilder val$postData;
        final /* synthetic */ StringBuilder val$relUrl;
        final /* synthetic */ boolean val$replaceUrlSkipHistoryEntry;
        final /* synthetic */ WebView val$view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Activity activity, String str, StringBuilder sb, String str2, Map map, WebView webView, StringBuilder sb2, PasswordAutofillManager.MainFrameNavigationRequest mainFrameNavigationRequest, boolean z) {
            super(activity);
            r3 = str;
            r4 = sb;
            r5 = str2;
            r6 = map;
            r7 = webView;
            r8 = sb2;
            r9 = mainFrameNavigationRequest;
            r10 = z;
        }

        @Override // i.xg0
        public Void doInBackground() {
            try {
                d43.m4387(d43.m4609(null, r3, r4.toString(), d43.m4567(LightningWebClient.this.mLightningView.getAppActivity()).f11258, d43.m4480(r3), LightningWebClient.this.mLightningView.getUserAgentString(), r5, d43.f4076, r6));
                return null;
            } catch (Throwable unused) {
                HashMap hashMap = d43.O;
                return null;
            }
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r7) {
            super.onPostExecute(r7);
            LightningWebClient.this.handleRequestedWithAndLoadUrl(r7, r8.toString(), r6, r9, r10);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningWebClient$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends bb1 {
        final /* synthetic */ Runnable val$runnable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(c01 c01Var, boolean z, boolean z2, Runnable runnable) {
            super(c01Var, z, z2);
            r5 = runnable;
        }

        @Override // i.xg0
        public Void doInBackground() {
            p7 m8078 = p7.m8078();
            Context context = d43.f4112;
            int id = LightningWebClient.this.mLightningView.getId();
            fd1 fd1Var = (fd1) m8078.f11549;
            fd1Var.getClass();
            try {
                ((ConcurrentHashMap) fd1Var.f5531).remove(Integer.valueOf(id));
                om2 om2Var = (om2) mz.m7342(context).f9939;
                om2Var.getClass();
                try {
                    ((cz) om2Var.f10826).getWritableDatabase().execSQL("delete from browser_tab_urls where tab_id = ?", new Object[]{Integer.valueOf(id)});
                    return null;
                } catch (Throwable unused) {
                    return null;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            super.onError2(th);
            r5.run();
        }

        @Override // i.bb1
        public void onSuccess2(Void r1) {
            r5.run();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningWebClient$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 extends ClickableSpan {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$currentUrl;

        public AnonymousClass4(Activity activity, String str) {
            r2 = activity;
            r3 = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            boolean m4371 = d43.m4371(r2, r3, false);
            Activity activity = r2;
            if (m4371) {
                d43.m4244(activity, activity.getString(R.string.message_link_copied), 1);
            } else {
                d43.m4315(activity, activity.getString(R.string.unable_to_copy_text), 1);
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class BlockedPageControls {
        final String blockedUrl;
        final String nonce;

        public BlockedPageControls(String str, String str2) {
            this.blockedUrl = str;
            this.nonce = str2;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class RendererRecoveryRetryTracker {
        private int retryCount;
        private String retryUrl;

        public boolean tryAcquire(String str) {
            if (!TextUtils.equals(this.retryUrl, str)) {
                this.retryUrl = str;
                this.retryCount = 0;
            }
            int i2 = this.retryCount;
            if (i2 >= 3) {
                return false;
            }
            this.retryCount = i2 + 1;
            return true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class UrlSkipHistoryMarker {
        boolean active = true;
        final int sourceIndex;
        final String sourceUrl;
        String targetUrl;

        public UrlSkipHistoryMarker(int i2, String str, String str2) {
            this.sourceIndex = i2;
            this.sourceUrl = str;
            this.targetUrl = str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LightningWebClient(Activity activity, LightningView lightningView) {
        BrowserApp.getAppComponent().inject(this);
        Preconditions.checkNonNull(activity);
        Preconditions.checkNonNull(lightningView);
        this.mActivity = activity;
        this.mUIController = (UIController) activity;
        this.mLightningView = lightningView;
    }

    private void acceptPasswordManagerNavigation(WebView webView, String str, PasswordAutofillManager.MainFrameNavigationRequest mainFrameNavigationRequest) {
        PasswordAutofillManager passwordAutofillManager;
        if (mainFrameNavigationRequest == null || (passwordAutofillManager = this.mLightningView.getPasswordAutofillManager()) == null) {
            return;
        }
        passwordAutofillManager.acceptMainFrameNavigationRequest(mainFrameNavigationRequest, webView, str);
    }

    private static void addCloudFlareErrorDomain(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            cloudflareErrorDomain.add(d43.m4508(str));
        } catch (Throwable unused) {
        }
    }

    private void addReferer2Cache(String str, String str2) {
        try {
            boolean m4273 = d43.m4273(str, str2);
            LruCache<String, String> lruCache = this.refererCache;
            if (!m4273) {
                lruCache.put(str, d43.m4429(str2));
            } else if (TextUtils.isEmpty(lruCache.get(str))) {
                this.refererCache.put(str, d43.m4429(str2));
            }
        } catch (Throwable unused) {
        }
    }

    private boolean allowWebViewNavigation(WebView webView, String str, boolean z, PasswordAutofillManager.MainFrameNavigationRequest mainFrameNavigationRequest) {
        if (!z || webView != this.mLightningView.getWebView()) {
            return false;
        }
        acceptPasswordManagerNavigation(webView, str, mainFrameNavigationRequest);
        this.mLightningView.prepareDocumentStartScripts(str);
        return false;
    }

    private boolean appendBrowserErrorMessage(WebView webView, String str, String str2, String str3, String str4) {
        String str5;
        if (webView == null || !webView.getSettings().getJavaScriptEnabled() || TextUtils.isEmpty(str2)) {
            return false;
        }
        String quote = JSONObject.quote(str);
        String quote2 = JSONObject.quote(str2);
        String str6 = "";
        if (TextUtils.isEmpty(str3)) {
            str5 = "";
        } else {
            str5 = "var oldMessage=document.getElementById(" + JSONObject.quote(str3) + ");if(oldMessage&&oldMessage.parentNode)oldMessage.parentNode.removeChild(oldMessage);";
        }
        if (!TextUtils.isEmpty(str4)) {
            str6 = "if(document.getElementById(" + JSONObject.quote(str4) + "))return;";
        }
        rz0.m8940(webView, vs1.m9730("(function(){var body=document.getElementsByTagName('body')[0];if(!body)return;", str6, str5, vs1.m9757(zw1.m10437("if(!document.getElementById(", quote, ")){var mainMessage=document.getElementById('main-message');if(mainMessage&&mainMessage.parentNode)mainMessage.insertAdjacentHTML('afterend',", quote2, ");else body.insertAdjacentHTML('beforeend',"), quote2, ");}"), "})();"), null);
        return true;
    }

    private static void appendSuffixSelector(StringBuilder sb, String str, String str2, String str3) {
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(str);
        sb.append('[');
        sb.append(str2);
        sb.append("$=\"");
        sb.append(str3);
        sb.append("\"]");
    }

    private void applyCosmeticFilters(final WebView webView, final String str) {
        final lz2 userScriptAPI;
        if (TextUtils.isEmpty(str) || ay2.m3571(str) || this.mLightningView.getWebView() != webView || (userScriptAPI = this.mLightningView.getUserScriptAPI()) == null) {
            return;
        }
        if (rz0.f13226) {
            applyCosmeticFiltersFromSnapshot(webView, str, userScriptAPI);
        } else {
            final int documentGeneration = userScriptAPI.getDocumentGeneration();
            p7.m8078().m8117(new ja0(13, userScriptAPI, new n9() { // from class: i.f91
                @Override // i.n9
                /* renamed from: ۦۖ۫ */
                public final void mo1159(Object obj) {
                    this.lambda$applyCosmeticFilters$36(userScriptAPI, documentGeneration, webView, str, (Boolean) obj);
                }
            }));
        }
    }

    private void applyCosmeticFiltersFromSnapshot(WebView webView, String str, lz2 lz2Var) {
        int i2;
        dz2 dz2Var;
        synchronized (lz2Var.f9238) {
            i2 = lz2Var.f9260.get();
            if (lz2Var.f9250 || TextUtils.isEmpty(str) || lz2Var.f9268 == i2 || !Objects.equals(lz2Var.f9262, str) || (dz2Var = lz2Var.f9267) == null || !Objects.equals(dz2Var.f4759, str)) {
                i2 = -1;
            } else {
                lz2Var.f9268 = i2;
            }
        }
        int i3 = i2;
        if (i3 >= 0) {
            try {
                this.cosmeticFilterExecutor.execute(new se(i3, this, webView, lz2Var, str));
            } catch (Exception unused) {
                lz2Var.m7135(i3);
            }
        }
    }

    public static String buildBlockedResourceHidingScript(String str, boolean z) {
        String escapeCssStringValue = escapeCssStringValue(str);
        StringBuilder sb = new StringBuilder((escapeCssStringValue.length() * 9) + 192);
        appendSuffixSelector(sb, "img", "src", escapeCssStringValue);
        appendSuffixSelector(sb, "img", "srcset", escapeCssStringValue);
        if (z) {
            appendSuffixSelector(sb, "iframe", "src", escapeCssStringValue);
            appendSuffixSelector(sb, "frame", "src", escapeCssStringValue);
        }
        appendSuffixSelector(sb, "picture > source", "src", escapeCssStringValue);
        appendSuffixSelector(sb, "picture > source", "srcset", escapeCssStringValue);
        appendSuffixSelector(sb, "video > source", "src", escapeCssStringValue);
        appendSuffixSelector(sb, "video > source", "srcset", escapeCssStringValue);
        appendSuffixSelector(sb, "audio > source", "src", escapeCssStringValue);
        appendSuffixSelector(sb, "audio > source", "srcset", escapeCssStringValue);
        String sb2 = sb.toString();
        int length = sb2.length();
        StringBuilder sb3 = new StringBuilder(length + (length >> 3) + 16);
        sb3.append('\"');
        rz0.m8944(sb3, 0, sb2);
        sb3.append('\"');
        return f30.m5288("(function(){var selector=", sb3.toString(), ";var hide=function(){if(!document)return;var nodes=document.querySelectorAll(selector);for(var i=0;i<nodes.length;i++){var el=nodes[i];if(el.localName==='frame')el.style.setProperty('visibility','hidden','important');else el.style.setProperty('display','none','important');}};hide();setTimeout(hide,200);})();");
    }

    private void cacheCosmeticFiltersInfo(String str) {
        resolveCosmeticFiltersInfoAsync(str, new wj(2));
    }

    public static Map<String, String> copyHeadersWithMozAcceptLanguage(Map<String, String> map, String str) {
        return copyHeadersWithMozAcceptLanguage(map, null, str);
    }

    public static Map<String, String> copyHeadersWithMozAcceptLanguage(Map<String, String> map, Map<String, String> map2, String str) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        if (map != null) {
            treeMap.putAll(map);
        }
        if (map2 != null) {
            treeMap.putAll(map2);
        }
        if (TextUtils.isEmpty(str)) {
            str = d43.m4688();
        }
        if (!TextUtils.isEmpty(str) && !treeMap.containsKey("moz-Accept-Language")) {
            treeMap.put("moz-Accept-Language", str);
        }
        return treeMap;
    }

    private static List<String> copyHistoryUrls(WebBackForwardList webBackForwardList) {
        ArrayList arrayList = new ArrayList(webBackForwardList.getSize());
        for (int i2 = 0; i2 < webBackForwardList.getSize(); i2++) {
            WebHistoryItem itemAtIndex = webBackForwardList.getItemAtIndex(i2);
            arrayList.add(itemAtIndex != null ? itemAtIndex.getUrl() : null);
        }
        return arrayList;
    }

    public static void discardUrlSkipMarkersAfterIndex(List<UrlSkipHistoryMarker> list, int i2) {
        Iterator<UrlSkipHistoryMarker> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().sourceIndex > i2) {
                it.remove();
            }
        }
    }

    public static String escapeCssStringValue(String str) {
        String str2;
        StringBuilder sb = new StringBuilder(str.length() + 16);
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt != '\n') {
                if (charAt == '\"') {
                    str2 = "\\\"";
                } else if (charAt == '\\') {
                    str2 = "\\\\";
                } else if (charAt != '\f' && charAt != '\r') {
                    if (charAt == 8232) {
                        str2 = "\\2028 ";
                    } else if (charAt != 8233) {
                        if (charAt < ' ' || charAt == 127) {
                            sb.append('\\');
                            sb.append(Integer.toHexString(charAt));
                            sb.append(' ');
                        } else {
                            sb.append(charAt);
                        }
                    } else {
                        str2 = "\\2029 ";
                    }
                }
                sb.append(str2);
            }
            str2 = "\\a ";
            sb.append(str2);
        }
        return sb.toString();
    }

    private void finishPendingUrlSkipHistoryMarker(WebView webView, String str) {
        if (this.urlSkipHistoryMarkers.isEmpty() && this.pendingUrlSkipHistoryMarker == null) {
            return;
        }
        UrlSkipHistoryMarker urlSkipHistoryMarker = this.pendingUrlSkipHistoryMarker;
        if (urlSkipHistoryMarker != null && !TextUtils.isEmpty(str) && !TextUtils.equals(urlSkipHistoryMarker.sourceUrl, str)) {
            urlSkipHistoryMarker.targetUrl = str;
            urlSkipHistoryMarker.active = false;
            this.pendingUrlSkipHistoryMarker = null;
        }
        try {
            WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
            pruneUrlSkipHistoryMarkers(this.urlSkipHistoryMarkers, copyHistoryUrls(copyBackForwardList));
            UrlSkipHistoryMarker urlSkipHistoryMarker2 = this.pendingUrlSkipHistoryMarker;
            if (urlSkipHistoryMarker2 != null && !this.urlSkipHistoryMarkers.contains(urlSkipHistoryMarker2)) {
                this.pendingUrlSkipHistoryMarker = null;
            }
            observeHistory(copyBackForwardList);
        } catch (RuntimeException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00d5, code lost:
    
        if (r4.startsWith("^$") != false) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String getAdBlockMainResponse(Context context, ai aiVar) {
        int m4042;
        String m3487;
        a52 a52Var;
        String m34872;
        aiVar.m3486(context);
        BlockedPageControls blockedPageControls = new BlockedPageControls(aiVar.f2731.f2536, UUID.randomUUID().toString());
        this.blockedPageControls.set(blockedPageControls);
        String m9757 = vs1.m9757(new StringBuilder(), blockedPageControls.nonce, ":");
        bk0 bk0Var = aiVar.f2732;
        bk0 bk0Var2 = bk0.HOSTS;
        if (bk0Var == bk0Var2) {
            m4042 = d43.m4432(aiVar.f2731.f2532);
            a52Var = aiVar.f2731;
            m3487 = a52Var.f2532;
        } else {
            m4042 = aiVar.f2739.m4042();
            m3487 = aiVar.m3487();
            a52Var = aiVar.f2731;
        }
        a52 a52Var2 = a52Var;
        int i2 = m4042;
        String m3336 = a52Var2.m3336();
        String m3335 = aiVar.f2731.m3335(context);
        a52 a52Var3 = aiVar.f2731;
        String base64String = new WebClientFilterInfo(i2, m3487, m3336, m3335, a52Var3.f2529, a52Var3.f2536).toBase64String();
        StringBuilder sb = new StringBuilder("<!DOCTYPE html><html><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\"><style>*{box-sizing:border-box}html,body{min-height:100%}html{-webkit-text-size-adjust:100%}body{min-height:100vh;margin:0;padding:20px 20px 32px;background:#f7f9fb;color:#191c1e;font:15px/1.45 sans-serif}.ad-block-page{width:100%;max-width:560px;margin:0 auto;word-wrap:break-word;overflow-wrap:break-word}.ad-block-card{width:calc(100% - 20px);margin:0 10px;padding:16px;background:#fff;border:1px solid #c6c6cd;border-radius:12px;box-shadow:0 4px 20px rgba(15,23,42,.05)}.message{margin:0;color:#45464d;font-size:14px;line-height:20px}.message b{color:#191c1e;font-weight:600}.filter-block{margin-top:16px;padding:12px;border:1px solid #c6c6cd;border-radius:8px;background:#f2f4f6;color:#45464d;font:500 13px/1.4 monospace;text-align:start}.filter-block code{font:inherit;color:inherit}.btn_whitelist{display:flex;align-items:center;justify-content:space-between;width:calc(100% - 20px);min-height:52px;margin:16px 10px 0;padding:14px 16px;border:1px solid #c6c6cd;border-left:2px solid #191c1e;border-radius:8px;background:#fff;color:#191c1e;box-shadow:0 3px 10px rgba(15,23,42,.05);font-size:15px;font-weight:600;line-height:20px;text-decoration:none}.btn_whitelist:after{content:'\\203a';width:18px;flex:0 0 18px;color:#191c1e;text-align:center;font-size:24px;font-weight:400;line-height:18px}.btn_whitelist:active{background:#eef1f3}@media(max-height:620px){body{padding:15px 6px 6px}.ad-block-card{padding:12px;border-radius:10px}.message{font-size:13px;line-height:1.38}.filter-block{margin-top:8px;padding:7px 9px;border-radius:7px;font-size:12px;line-height:1.35}.btn_whitelist{width:calc(100% - 20px);min-height:48px;margin:6px 10px 0;padding:8px 10px;border-radius:8px;box-shadow:none;font-size:14px;line-height:18px}.ad-block-card+.btn_whitelist{margin-top:12px}.btn_whitelist:after{width:14px;flex-basis:14px;font-size:21px;line-height:16px}}</style></head><body><main class=\"ad-block-page\" dir=\"auto\"><section class=\"ad-block-card\"><div class='message'>");
        sb.append(context.getString(R.string.url_x_blocked_by_adblocker, getBoldString(TextUtils.htmlEncode(d43.m4429(aiVar.f2731.f2536))), getFilterLine(TextUtils.htmlEncode(d43.m4429(aiVar.f2732 == bk0Var2 ? aiVar.f2731.f2532 : aiVar.m3487())))));
        sb.append("</div></section>");
        try {
            m34872 = aiVar.m3487();
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(m34872)) {
            if (!"|^".equals(m34872) && !"||^".equals(m34872)) {
            }
            vs1.m9756(sb, "<a class='btn_whitelist' href='adblockresetfilters:", m9757, "'>");
            sb.append(context.getString(R.string.fix_adblocker_issue));
            sb.append("</a>");
            sb.append(AD_MAIN_RESPONSE_PART2);
            return sb.toString();
        }
        zw1.m10434(sb, "<a class='btn_whitelist' href='adblockdisableblockfilter:", m9757, base64String, "'>");
        sb.append(context.getString(R.string.disable_blocking_filter));
        sb.append("</a><a class='btn_whitelist' href='adblockcreateallowfilter:");
        sb.append(m9757);
        sb.append(base64String);
        sb.append("'>");
        sb.append(context.getString(R.string.allow_url_using_filter));
        sb.append("</a><a class='btn_whitelist' href='adblockwebsitewhitelist:");
        sb.append(m9757);
        sb.append(aiVar.f2731.f2532);
        sb.append("'>");
        sb.append(context.getString(R.string.disable_adblocker_website));
        vs1.m9756(sb, "</a><a class='btn_whitelist' href='adblocksettings:open", m9757, "'>");
        sb.append(context.getString(R.string.manage_adblock_hosts_and_filters));
        sb.append("</a><a class='btn_whitelist' href='adblockresetfilters:");
        sb.append(m9757);
        f30.m5289(sb, "'>", context, R.string.fix_adblocker_issue, "</a>");
        sb.append(AD_MAIN_RESPONSE_PART2);
        return sb.toString();
    }

    private String getAdBlockMainResponseBlockWebsite(Context context, String str) {
        this.blockedPageControls.set(null);
        return "<!DOCTYPE html><html><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\"><style>*{box-sizing:border-box}html,body{min-height:100%}html{-webkit-text-size-adjust:100%}body{min-height:100vh;margin:0;padding:20px 20px 32px;background:#f7f9fb;color:#191c1e;font:15px/1.45 sans-serif}.ad-block-page{width:100%;max-width:560px;margin:0 auto;word-wrap:break-word;overflow-wrap:break-word}.ad-block-card{width:calc(100% - 20px);margin:0 10px;padding:16px;background:#fff;border:1px solid #c6c6cd;border-radius:12px;box-shadow:0 4px 20px rgba(15,23,42,.05)}.message{margin:0;color:#45464d;font-size:14px;line-height:20px}.message b{color:#191c1e;font-weight:600}.filter-block{margin-top:16px;padding:12px;border:1px solid #c6c6cd;border-radius:8px;background:#f2f4f6;color:#45464d;font:500 13px/1.4 monospace;text-align:start}.filter-block code{font:inherit;color:inherit}.btn_whitelist{display:flex;align-items:center;justify-content:space-between;width:calc(100% - 20px);min-height:52px;margin:16px 10px 0;padding:14px 16px;border:1px solid #c6c6cd;border-left:2px solid #191c1e;border-radius:8px;background:#fff;color:#191c1e;box-shadow:0 3px 10px rgba(15,23,42,.05);font-size:15px;font-weight:600;line-height:20px;text-decoration:none}.btn_whitelist:after{content:'\\203a';width:18px;flex:0 0 18px;color:#191c1e;text-align:center;font-size:24px;font-weight:400;line-height:18px}.btn_whitelist:active{background:#eef1f3}@media(max-height:620px){body{padding:15px 6px 6px}.ad-block-card{padding:12px;border-radius:10px}.message{font-size:13px;line-height:1.38}.filter-block{margin-top:8px;padding:7px 9px;border-radius:7px;font-size:12px;line-height:1.35}.btn_whitelist{width:calc(100% - 20px);min-height:48px;margin:6px 10px 0;padding:8px 10px;border-radius:8px;box-shadow:none;font-size:14px;line-height:18px}.ad-block-card+.btn_whitelist{margin-top:12px}.btn_whitelist:after{width:14px;flex-basis:14px;font-size:21px;line-height:16px}}</style></head><body><main class=\"ad-block-page\" dir=\"auto\"><section class=\"ad-block-card\"><div class='message'>" + context.getString(R.string.action_x_blocked_due_to_site_settings, getBoldString(context.getString(R.string.open_url))) + "</div></section><a class='btn_whitelist' href='sitesettings:" + d43.m4508(str) + "~50'>" + context.getString(R.string.site_settings) + "</a></main></body></html>";
    }

    private String getBlockedPageControlPayload(String str, String str2, boolean z, String str3, boolean z2) {
        BlockedPageControls blockedPageControls = this.blockedPageControls.get();
        if (blockedPageControls == null) {
            return null;
        }
        String m9757 = vs1.m9757(zw1.m10436(str2), blockedPageControls.nonce, ":");
        if (str.startsWith(m9757) && isBlockedPageControlAllowed(blockedPageControls, z, str3, z2, Build.VERSION.SDK_INT)) {
            return str.substring(m9757.length());
        }
        return null;
    }

    private String getBoldString(String str) {
        return TextUtils.concat("<b>", str, "</b>").toString();
    }

    private CharSequence getCrashDialogContent(String str) {
        Activity appActivity = this.mLightningView.getAppActivity();
        CharSequence crashDialogUrlContent = getCrashDialogUrlContent(appActivity, str);
        CharSequence m8998 = rz0.m8998(appActivity, false);
        Spanned fromHtml = Html.fromHtml(d43.m4429(d43.m4680(appActivity, true), "-"));
        return TextUtils.concat(appActivity.getString(R.string.browser_crashed_will_be_closed), ". ", d43.m4451(appActivity, this.mLightningView.isIncognito() ? R.string.click_remove_saved_tabs_incognito : R.string.click_remove_saved_tabs, appActivity.getString(R.string.remove_saved_tabs)), "\n\n", crashDialogUrlContent, "\n\n", fromHtml, TextUtils.isEmpty(m8998) ? "" : TextUtils.concat("\n\n", m8998));
    }

    private CharSequence getCrashDialogUrlContent(Activity activity, String str) {
        int i2;
        Drawable drawable;
        String m4429 = d43.m4429(str, "-");
        if (m4429.length() > 100) {
            m4429 = m4429.substring(0, 100).concat("…");
        }
        if (TextUtils.isEmpty(str)) {
            return m4429;
        }
        try {
            TypedValue typedValue = new TypedValue();
            if (!activity.getTheme().resolveAttribute(R.attr.copyIcon, typedValue, true) || (i2 = typedValue.resourceId) == 0 || (drawable = ContextCompat.getDrawable(activity, i2)) == null) {
                return m4429;
            }
            Drawable mutate = drawable.mutate();
            int round = Math.round(TypedValue.applyDimension(1, 18.0f, activity.getResources().getDisplayMetrics()));
            mutate.setBounds(0, 0, round, round);
            String string = activity.getString(R.string.dialog_copy_link);
            SpannableStringBuilder append = new SpannableStringBuilder(m4429).append((char) 160);
            int length = append.length();
            append.append((CharSequence) string);
            int length2 = append.length();
            append.setSpan(new ImageSpan(mutate, string, 1), length, length2, 33);
            append.setSpan(new ClickableSpan() { // from class: acr.browser.lightning.view.LightningWebClient.4
                final /* synthetic */ Activity val$activity;
                final /* synthetic */ String val$currentUrl;

                public AnonymousClass4(Activity activity2, String str2) {
                    r2 = activity2;
                    r3 = str2;
                }

                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    boolean m4371 = d43.m4371(r2, r3, false);
                    Activity activity2 = r2;
                    if (m4371) {
                        d43.m4244(activity2, activity2.getString(R.string.message_link_copied), 1);
                    } else {
                        d43.m4315(activity2, activity2.getString(R.string.unable_to_copy_text), 1);
                    }
                }
            }, length, length2, 33);
            return append;
        } catch (Exception unused) {
            return m4429;
        }
    }

    private String getFilterLine(String str) {
        return TextUtils.concat("<div class='filter-block'><code>", str, "</code></div>").toString();
    }

    private static String getHeaderIgnoreCase(Map<String, String> map, String str) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null && str.equalsIgnoreCase(entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }

    private String getTelegramMessage(Context context) {
        return "<a id=\"idm_telegram_message\" style=\"color:#09699b; margin: 15px;\" href=\"idmtelegram:opentroubleshoot\">" + TextUtils.htmlEncode(context.getString(R.string.troubleshoot_the_issue)) + "</a>";
    }

    public static WebResourceResponse getUrlSkipResponse(String str) {
        char c;
        StringBuilder sb = new StringBuilder((str.length() << 3) + Barcode.QR_CODE);
        sb.append("<!DOCTYPE html><html><head><meta charset=\"utf-8\"><meta name=\"referrer\" content=\"no-referrer\"><noscript><meta http-equiv=\"refresh\" content=\"0;url=");
        int i2 = 0;
        while (i2 < str.length()) {
            int codePointAt = str.codePointAt(i2);
            if (isAsciiLetterOrDigit(codePointAt)) {
                c = (char) codePointAt;
            } else {
                sb.append("&#");
                sb.append(codePointAt);
                c = ';';
            }
            sb.append(c);
            i2 += Character.charCount(codePointAt);
        }
        sb.append("\"></noscript></head><body><script>location.replace(\"");
        for (int i3 = 0; i3 < str.length(); i3++) {
            char charAt = str.charAt(i3);
            if (isAsciiLetterOrDigit(charAt)) {
                sb.append(charAt);
            } else {
                String hexString = Integer.toHexString(charAt);
                sb.append("\\u");
                for (int length = hexString.length(); length < 4; length++) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
        }
        sb.append("\")</script></body></html>");
        return new WebResourceResponse("text/html", "utf-8", new ByteArrayInputStream(sb.toString().getBytes(StandardCharsets.UTF_8)));
    }

    private String getVpnMessage(Context context, String str) {
        return "<a id=\"idm_vpn_message\" style=\"color:#09699b; margin: 15px; display: block;\" href=\"idmvpn:open\">" + context.getString(R.string.vpn_browser_error_offer_x, TextUtils.htmlEncode(str)) + "</a>";
    }

    public boolean handleRequestedWithAndLoadUrl(WebView webView, String str, Map<String, String> map, PasswordAutofillManager.MainFrameNavigationRequest mainFrameNavigationRequest, boolean z) {
        if (map != null) {
            RequestedWithHeaderPolicy.applyForNavigation(map, str, d43.m4567(this.mLightningView.getAppActivity()));
            this.mLightningView.syncChromeClientHintHeaders(map, str, webView.getSettings().getUserAgentString());
            if (d43.m4567(this.mLightningView.getAppActivity()).m7898(str)) {
                map.put(LightningView.HEADER_DNT, HomeTabInfo.ALL_FRAG_POS);
            } else {
                map.remove(LightningView.HEADER_DNT);
            }
            if (d43.m4567(this.mLightningView.getAppActivity()).m7918(str)) {
                map.put(LightningView.HEADER_SAVEDATA, HomeTabInfo.ALL_FRAG_POS);
            } else {
                map.remove(LightningView.HEADER_SAVEDATA);
            }
        }
        acceptPasswordManagerNavigation(webView, str, mainFrameNavigationRequest);
        UrlSkipHistoryMarker recordUrlSkipHistoryMarker = z ? recordUrlSkipHistoryMarker(webView, str) : null;
        try {
            boolean loadUrl = loadUrl(webView, str, map);
            if (!loadUrl && recordUrlSkipHistoryMarker != null) {
            }
            return loadUrl;
        } finally {
            if (recordUrlSkipHistoryMarker != null) {
                removeUrlSkipHistoryMarker(recordUrlSkipHistoryMarker);
            }
        }
    }

    private void injectNetworkErrorMessage(WebView webView, String str) {
        if (injectVpnMessage(webView)) {
            return;
        }
        injectTelegramMessage(webView, str);
    }

    private void injectPopupOverrideScript(WebView webView) {
        rz0.m8940(webView, LightningDocumentStartJavaScript.POPUP_OVERRIDE, null);
    }

    private void injectTelegramMessage(WebView webView, String str) {
        if (webView == null || !webView.getSettings().getJavaScriptEnabled() || TextUtils.isEmpty(d43.m4567(webView.getContext()).f11199)) {
            return;
        }
        try {
            if ("t.me".equals(d43.m4508(str))) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                isMailOrIntent("", webView, intent);
            }
        } catch (Throwable unused) {
        }
        appendBrowserErrorMessage(webView, TELEGRAM_ERROR_MESSAGE_ID, getTelegramMessage(webView.getContext()), null, VPN_ERROR_MESSAGE_ID);
    }

    private boolean injectVpnMessage(WebView webView) {
        if (webView == null || !webView.getSettings().getJavaScriptEnabled()) {
            return false;
        }
        String str = d43.m4567(webView.getContext()).f10969;
        if (TextUtils.isEmpty(str) || d43.f4107) {
            return false;
        }
        return appendBrowserErrorMessage(webView, VPN_ERROR_MESSAGE_ID, getVpnMessage(webView.getContext(), str), TELEGRAM_ERROR_MESSAGE_ID, null);
    }

    private boolean isActivityDestroyed() {
        try {
            Activity activity = this.mActivity;
            if (!(activity instanceof BrowserActivity) || !((BrowserActivity) activity).isFinished()) {
                return this.mActivity.isDestroyed();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return true;
    }

    private static boolean isAsciiLetterOrDigit(int i2) {
        return (i2 >= 97 && i2 <= 122) || (i2 >= 65 && i2 <= 90) || (i2 >= 48 && i2 <= 57);
    }

    public static boolean isAuthenticatedUrlSkipHistorySource(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !d43.m4204(str, str2)) ? false : true;
    }

    public static boolean isBingImageSearchContinuation(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri parse = Uri.parse(str);
        if ("https".equalsIgnoreCase(parse.getScheme()) && "www.bing.com".equalsIgnoreCase(parse.getHost())) {
            return ("/images/search".equals(parse.getPath()) && !TextUtils.isEmpty(parse.getQueryParameter("insightsToken"))) || ("/search".equals(parse.getPath()) && "SBICAM".equals(parse.getQueryParameter("FORM")) && !TextUtils.isEmpty(parse.getQueryParameter("bcid")));
        }
        return false;
    }

    public static boolean isBlockedPageControlAllowed(BlockedPageControls blockedPageControls, boolean z, String str, boolean z2, int i2) {
        return z && d43.m4204(blockedPageControls.blockedUrl, str) && (i2 < 24 || z2);
    }

    private static boolean isCloudFlareServerError(WebResourceResponse webResourceResponse) {
        Map<String, String> responseHeaders;
        try {
            responseHeaders = webResourceResponse.getResponseHeaders();
        } catch (Throwable unused) {
        }
        if ("challenge".equalsIgnoreCase(getHeaderIgnoreCase(responseHeaders, "cf-mitigated")) || !TextUtils.isEmpty(getHeaderIgnoreCase(responseHeaders, "cf-error-type")) || !TextUtils.isEmpty(getHeaderIgnoreCase(responseHeaders, "cf-error-origin"))) {
            return true;
        }
        String headerIgnoreCase = getHeaderIgnoreCase(responseHeaders, "server");
        if (!TextUtils.isEmpty(headerIgnoreCase)) {
            if (headerIgnoreCase.toLowerCase(Locale.ROOT).contains("cloudflare")) {
                return true;
            }
        }
        return false;
    }

    private boolean isCosmeticFiltersInfoCachedLocked(String str, long j) {
        return this.cosmeticFiltersInfo != null && j >= 0 && this.cosmeticFiltersInfoEngineVersion == j && TextUtils.equals(this.cosmeticFiltersInfoUrl, str);
    }

    public static boolean isGoogleDomain(String str) {
        String m4516 = d43.m4516(str);
        return !TextUtils.isEmpty(m4516) && GOOGLE_DOMAIN.matcher(m4516).find();
    }

    private boolean isMailOrIntent(String str, WebView webView) {
        return isMailOrIntent(str, webView, null);
    }

    private boolean isMailOrIntent(String str, WebView webView, Intent intent) {
        Runnable ja0Var;
        if (intent != null) {
            openExternalAppSnackBar(webView, new ja0(22, this, intent));
            return true;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (lowerCase.startsWith("mailto:")) {
            ja0Var = new d91(this, str, webView);
        } else {
            if (!lowerCase.startsWith("intent:")) {
                if (!lowerCase.startsWith("http://") && !lowerCase.startsWith("cid:") && !lowerCase.startsWith("https://") && !lowerCase.startsWith("file://") && !lowerCase.startsWith("folder://") && !lowerCase.startsWith("about:") && !d43.m4277(str)) {
                    try {
                        Uri parse = Uri.parse(str);
                        if (parse != null) {
                            openExternalAppSnackBar(webView, new ja0(20, this, parse));
                            return true;
                        }
                    } catch (Throwable th) {
                        d43.m4429(th.getMessage(), th.getClass().getName());
                    }
                }
                return false;
            }
            ja0Var = new ja0(23, this, str);
        }
        openExternalAppSnackBar(webView, ja0Var);
        return true;
    }

    private boolean isMailOrIntentNoAction(String str, WebView webView) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return lowerCase.startsWith("mailto:") || lowerCase.startsWith("intent:") || !(lowerCase.startsWith("http://") || lowerCase.startsWith("cid:") || lowerCase.startsWith("https://") || lowerCase.startsWith("file://") || lowerCase.startsWith("folder://") || lowerCase.startsWith("about:") || d43.m4277(str));
    }

    private static boolean isNetworkConnectionError(int i2) {
        return i2 == -6 || i2 == -2 || i2 == -8 || i2 == -7 || i2 == CHROMIUM_ERR_CONNECTION_RESET;
    }

    public static boolean isPlatformHtmlSubDocumentRequest(WebResourceRequest webResourceRequest, boolean z, Boolean bool) {
        if (z || d43.m4706(bool) || webResourceRequest.isForMainFrame()) {
            return false;
        }
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        String headerIgnoreCase = getHeaderIgnoreCase(requestHeaders, "Sec-Fetch-Dest");
        if (TextUtils.isEmpty(headerIgnoreCase)) {
            if (!"navigate".equalsIgnoreCase(getHeaderIgnoreCase(requestHeaders, "Sec-Fetch-Mode")) && !HomeTabInfo.ALL_FRAG_POS.equals(getHeaderIgnoreCase(requestHeaders, "Upgrade-Insecure-Requests"))) {
                String headerIgnoreCase2 = getHeaderIgnoreCase(requestHeaders, "Accept");
                if (TextUtils.isEmpty(headerIgnoreCase2)) {
                    return false;
                }
                String lowerCase = headerIgnoreCase2.toLowerCase(Locale.ROOT);
                if (!lowerCase.contains("text/html") && !lowerCase.contains("application/xhtml+xml")) {
                    return false;
                }
            }
        } else if (!"iframe".equalsIgnoreCase(headerIgnoreCase) && !"frame".equalsIgnoreCase(headerIgnoreCase)) {
            return false;
        }
        return true;
    }

    private boolean isRequestMethodNullOrEmptyOrGet(String str) {
        try {
            StringPair stringPair = this.referers.get(str);
            if (stringPair != null && !TextUtils.isEmpty(stringPair.getVal())) {
                if (!"GET".equalsIgnoreCase(stringPair.getVal())) {
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    public static boolean isServerRedirectRequest(WebResourceRequest webResourceRequest) {
        if (bd3.m3759("WEB_RESOURCE_REQUEST_IS_REDIRECT")) {
            try {
                ga3.f6060.getClass();
                return webResourceRequest.isRedirect();
            } catch (UnsupportedOperationException unused) {
            }
        }
        return false;
    }

    public void lambda$applyCosmeticFilters$36(lz2 lz2Var, int i2, WebView webView, String str, Boolean bool) {
        if (!lz2Var.f9250 && lz2Var.getDocumentGeneration() == i2 && this.mLightningView.getWebView() == webView) {
            applyCosmeticFiltersFromSnapshot(webView, str, lz2Var);
        }
    }

    public void lambda$applyCosmeticFiltersFromSnapshot$37(WebView webView, lz2 lz2Var, String str, int i2, ez2 ez2Var, String str2) {
        boolean m7108;
        if (this.mLightningView.getWebView() == webView) {
            synchronized (lz2Var.f9238) {
                m7108 = lz2Var.m7108(i2, str);
            }
            if (m7108) {
                if (!TextUtils.isEmpty(ez2Var.f5286) || !TextUtils.isEmpty(ez2Var.f5288)) {
                    this.mLightningView.addCosmeticResourceIfNotAdded(str, ez2Var.f5286, ez2Var.f5288);
                }
                rz0.m8940(webView, lz2.m7071(str2, ez2Var.f5285), null);
                return;
            }
        }
        lz2Var.m7135(i2);
    }

    public void lambda$applyCosmeticFiltersFromSnapshot$38(lz2 lz2Var, String str, int i2, WebView webView, ez2 ez2Var) {
        g91 g91Var = new g91(i2, this, webView, ez2Var, lz2Var, str);
        synchronized (lz2Var.f9238) {
            if (!lz2Var.m7108(i2, str)) {
                lz2Var.m7135(i2);
                return;
            }
            dz2 dz2Var = lz2Var.f9267;
            String str2 = dz2Var.f4745;
            if (str2 == null) {
                dz2Var.f4746 = g91Var;
            } else {
                g91Var.mo1159(str2);
            }
        }
    }

    public void lambda$applyCosmeticFiltersFromSnapshot$39(lz2 lz2Var, String str, int i2, WebView webView) {
        ez2 ez2Var;
        dz2 dz2Var;
        boolean z;
        synchronized (lz2Var.f9238) {
            ez2Var = null;
            if (lz2Var.m7108(i2, str) && (dz2Var = lz2Var.f9267) != null) {
                synchronized (dz2Var) {
                    z = dz2Var.f4753;
                }
                StringPair cosmeticFiltersInfo = (z || lz2Var.f9254.getLightningWebClient() == null) ? null : lz2Var.f9254.getLightningWebClient().getCosmeticFiltersInfo(dz2Var.f4759);
                synchronized (lz2Var.f9238) {
                    if (lz2Var.m7108(i2, str) && lz2Var.f9267 == dz2Var) {
                        if (cosmeticFiltersInfo != null) {
                            dz2Var.m4984(cosmeticFiltersInfo);
                        }
                        String cosmeticFilterRunnerFlag = lz2Var.f9254.getCosmeticFilterRunnerFlag();
                        synchronized (dz2Var) {
                            if (dz2Var.f4756 && rz0.f13226) {
                                dz2Var.f4752 = rz0.m8971(d43.m4508(dz2Var.f4759));
                                dz2Var.f4756 = false;
                                dz2Var.f4744 = null;
                            }
                            boolean z2 = dz2Var.f4753;
                            String str2 = dz2Var.f4758;
                            String str3 = dz2Var.f4760;
                            String str4 = dz2Var.f4752;
                            List list = Collections.EMPTY_LIST;
                            ez2Var = new ez2(str2, str3, lz2.m7058(cosmeticFilterRunnerFlag, str2, str3, z2, str4, list, list, true), z2);
                        }
                    }
                }
            }
        }
        ez2 ez2Var2 = ez2Var;
        if (ez2Var2 != null && ez2Var2.f5287) {
            hk hkVar = new hk(i2, this, webView, ez2Var2, lz2Var, str);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                hkVar.run();
                return;
            } else if (webView.post(hkVar)) {
                return;
            }
        }
        lz2Var.m7135(i2);
    }

    public /* synthetic */ void lambda$applyTranslationSettings$5(WebView webView, ox0 ox0Var, boolean z, String str) {
        if (this.mLightningView.getWebView() == webView) {
            if (!z) {
                runPageTranslationDecision(webView, webView.getUrl());
                return;
            }
            String targetLanguage = PageTranslator.getTargetLanguage(this.mLightningView, ox0Var);
            if (str == null || !PageTranslator.isSameLang(str, targetLanguage)) {
                UIController uIController = this.mLightningView.getUIController();
                LightningView lightningView = this.mLightningView;
                uIController.onTranslationRequested(lightningView, lightningView.getTranslationSourceLanguage(), true);
                PageTranslator.translatePage(this.mLightningView, targetLanguage);
            }
        }
    }

    public static /* synthetic */ void lambda$cacheCosmeticFiltersInfo$0(StringPair stringPair) {
    }

    public void lambda$isMailOrIntent$24(Intent intent) {
        rz0.m9030((c01) this.mActivity, intent, false, null);
    }

    public /* synthetic */ void lambda$isMailOrIntent$26(String str, WebView webView) {
        MailTo parse = MailTo.parse(str);
        rz0.m9030((c01) this.mActivity, Utils.newEmailIntent(parse.getTo(), parse.getSubject(), parse.getBody(), parse.getCc()), false, new t50(webView, 2));
    }

    public void lambda$isMailOrIntent$27(String str) {
        try {
            rz0.m9030((c01) this.mActivity, Intent.parseUri(str, 1), false, null);
        } catch (Throwable th) {
            d43.m4243(this.mActivity, th);
        }
    }

    public void lambda$isMailOrIntent$28(Uri uri) {
        rz0.m9030((c01) this.mActivity, new Intent("android.intent.action.VIEW").setDataAndType(uri, null), false, null);
    }

    public /* synthetic */ void lambda$onFormResubmission$17(Message message, mi1 mi1Var, m30 m30Var) {
        this.mLightningView.getUIController().setRefreshing(this.mLightningView, false);
        message.sendToTarget();
    }

    public static /* synthetic */ void lambda$onReceivedHttpAuthRequest$6(MaterialEditText materialEditText, MaterialEditText materialEditText2, CheckBox checkBox, String str, CheckBox checkBox2, HttpAuthHandler httpAuthHandler, mi1 mi1Var, m30 m30Var) {
        String obj = materialEditText.getText().toString();
        String obj2 = materialEditText2.getText().toString();
        if (checkBox.isChecked()) {
            t80.m9252().m9257().m7437(0L, str, obj, obj2, checkBox2.isChecked());
        }
        httpAuthHandler.proceed(obj.trim(), obj2.trim());
    }

    public void lambda$onReceivedSslError$10(mi1 mi1Var, View view) {
        Bundle bundle = new Bundle();
        AppSettingInfo appSettingInfo = new AppSettingInfo();
        appSettingInfo.f17542 = 3;
        bundle.putParcelable("ext_app_setting", appSettingInfo);
        this.mActivity.startActivityForResult(new Intent(this.mActivity, (Class<?>) SettingsActivity.class).putExtra(":android:show_fragment", SettingsActivity.TAB_PRIVACY_FRAGMENT_NAME).putExtra(":android:show_fragment_args", bundle), 148);
    }

    public static /* synthetic */ boolean lambda$onReceivedSslError$11(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return true;
    }

    private static /* synthetic */ void lambda$onReceivedSslError$12(mi1 mi1Var, Pair pair) {
        if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
            d43.m4309(2, (String) pair.getKey());
        }
        ((SslErrorHandler) pair.getValue()).proceed();
    }

    public void lambda$onReceivedSslError$13(mi1 mi1Var, m30 m30Var) {
        fu fuVar = this.sslErrorHandlerCache;
        Lock readLock = fuVar.f5775.readLock();
        try {
            readLock.lock();
            Iterator it = fuVar.f5776.iterator();
            while (it.hasNext()) {
                lambda$onReceivedSslError$12(mi1Var, (Pair) it.next());
            }
            readLock.unlock();
            this.sslErrorHandlerCache.m5446();
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    private static /* synthetic */ void lambda$onReceivedSslError$14(mi1 mi1Var, Pair pair) {
        if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
            d43.m4309(1, (String) pair.getKey());
        }
        ((SslErrorHandler) pair.getValue()).cancel();
    }

    public void lambda$onReceivedSslError$15(mi1 mi1Var, m30 m30Var) {
        fu fuVar = this.sslErrorHandlerCache;
        Lock readLock = fuVar.f5775.readLock();
        try {
            readLock.lock();
            Iterator it = fuVar.f5776.iterator();
            while (it.hasNext()) {
                lambda$onReceivedSslError$14(mi1Var, (Pair) it.next());
            }
            readLock.unlock();
            this.sslErrorHandlerCache.m5446();
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    public /* synthetic */ void lambda$onRenderProcessGone$29(mi1 mi1Var, m30 m30Var) {
        MainActivity.deleteSavedTabs = true;
        BrowserPresenter browserPresenter = this.mLightningView.getBrowserPresenter();
        mi1Var.dismiss();
        browserPresenter.closeBrowser(false, !MainActivity.deleteSavedTabs);
        browserPresenter.closeOtherBrowser();
    }

    public /* synthetic */ void lambda$onRenderProcessGone$30(mi1 mi1Var, boolean z, BrowserPresenter browserPresenter) {
        mi1Var.dismiss();
        if (z) {
            browserPresenter.deleteTab(this.mLightningView);
        }
        browserPresenter.closeBrowser(false, !MainActivity.deleteSavedTabs);
        browserPresenter.closeOtherBrowser();
    }

    public /* synthetic */ void lambda$onRenderProcessGone$31(mi1 mi1Var, m30 m30Var) {
        BrowserPresenter browserPresenter = this.mLightningView.getBrowserPresenter();
        boolean z = mi1Var.m7287() != null && mi1Var.m7287().length > 0;
        i91 i91Var = new i91(this, mi1Var, z, browserPresenter);
        if (z) {
            new bb1(mi1Var, false, false) { // from class: acr.browser.lightning.view.LightningWebClient.3
                final /* synthetic */ Runnable val$runnable;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(c01 mi1Var2, boolean z2, boolean z22, Runnable i91Var2) {
                    super(mi1Var2, z2, z22);
                    r5 = i91Var2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    p7 m8078 = p7.m8078();
                    Context context = d43.f4112;
                    int id = LightningWebClient.this.mLightningView.getId();
                    fd1 fd1Var = (fd1) m8078.f11549;
                    fd1Var.getClass();
                    try {
                        ((ConcurrentHashMap) fd1Var.f5531).remove(Integer.valueOf(id));
                        om2 om2Var = (om2) mz.m7342(context).f9939;
                        om2Var.getClass();
                        try {
                            ((cz) om2Var.f10826).getWritableDatabase().execSQL("delete from browser_tab_urls where tab_id = ?", new Object[]{Integer.valueOf(id)});
                            return null;
                        } catch (Throwable unused) {
                            return null;
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return null;
                    }
                }

                @Override // i.bb1
                public void onError2(Throwable th) {
                    super.onError2(th);
                    r5.run();
                }

                @Override // i.bb1
                public void onSuccess2(Void r1) {
                    r5.run();
                }
            }.execute();
        } else {
            i91Var2.run();
        }
    }

    public static /* synthetic */ void lambda$onRenderProcessGone$32(DialogInterface dialogInterface) {
        isCrashDialogShowing.set(false);
    }

    public static /* synthetic */ boolean lambda$onRenderProcessGone$33(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return true;
    }

    public /* synthetic */ void lambda$onScaleChanged$8(String str) {
        this.mIsRunning.set(false);
    }

    public /* synthetic */ void lambda$onScaleChanged$9(float f, WebView webView) {
        this.mZoomScale = f;
        webView.evaluateJavascript("javascript:document.getElementsByTagName('body')[0].style.width=window.innerWidth+'px';", new h91(this, 0));
    }

    public static /* synthetic */ void lambda$openExternalAppSnackBar$34() {
    }

    public /* synthetic */ void lambda$resolveCosmeticFiltersInfoAsync$1(n9 n9Var, String str) {
        n9Var.mo1159(getCosmeticFiltersInfo(str));
    }

    public /* synthetic */ void lambda$runPageTranslationDecision$4(int i2, String str, ox0 ox0Var, int i3, String str2) {
        LinkedHashSet m7907;
        if (str2 != null) {
            try {
                if (i2 == this.translatePromptGeneration) {
                    String normalizeLanguageTag = PageTranslator.normalizeLanguageTag(str2.replace("\"", "").trim());
                    this.mLightningView.setTranslationSourceLanguage(normalizeLanguageTag);
                    if (!TextUtils.isEmpty(normalizeLanguageTag) && !PageTranslator.isSameLang(normalizeLanguageTag, str) && ((m7907 = ox0Var.m7907()) == null || !((ko) m7907).contains(normalizeLanguageTag))) {
                        LightningView lightningView = this.mLightningView;
                        if (i3 == 3) {
                            lightningView.getUIController().onTranslationRequested(this.mLightningView, normalizeLanguageTag, true);
                            PageTranslator.translatePage(this.mLightningView, str);
                        } else {
                            lightningView.getUIController().onTranslationOffer(this.mLightningView, normalizeLanguageTag);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public /* synthetic */ u02 lambda$shouldInterceptRequest$2(lz2 lz2Var, int i2, String str) {
        return this.mLightningView.awaitResourceTypeHint(lz2Var, i2, str);
    }

    public /* synthetic */ u02 lambda$shouldInterceptRequest$3(lz2 lz2Var, int i2, String str) {
        return this.mLightningView.awaitResourceTypeHint(lz2Var, i2, str);
    }

    public static /* synthetic */ void lambda$shouldOverrideLoading$18() {
    }

    public void lambda$shouldOverrideLoading$19(UserScript userScript) {
        try {
            if (!k13.m6389(d43.f4112).m6459(Collections.singletonList(userScript))) {
                throw new Exception(this.mActivity.getString(R.string.userscripts_save_failed));
            }
            Activity activity = this.mActivity;
            d43.m4244(activity, activity.getString(R.string.userscript_x_installed, userScript.getName()), 1);
        } catch (Exception e) {
            d43.m4243(this.mActivity, e);
        }
    }

    public /* synthetic */ void lambda$shouldOverrideLoading$20(UserScript userScript) {
        p7.m8078().m8122(new ja0(21, this, userScript));
    }

    public static /* synthetic */ void lambda$shouldOverrideLoading$21() {
    }

    public /* synthetic */ Boolean lambda$shouldOverrideLoading$22(WebView webView, String str) {
        setUserAgentAndWebViewSettingsBasedOnSiteSettings(webView, str);
        return Boolean.TRUE;
    }

    public /* synthetic */ void lambda$shouldOverrideLoading$23(WebView webView, String str) {
        p7.m8078().m8120(new m1(this, webView, str, 28));
    }

    private void loadResource(WebView webView, String str, String str2, boolean z) {
        try {
            String url = webView.getUrl();
            String str3 = null;
            if (d43.m4567(this.mLightningView.getAppActivity()).m7845(url, true, null)) {
                if (!isRequestMethodNullOrEmptyOrGet(str)) {
                    if (isTempDisableCaptureMediaForNonGetRequests()) {
                        return;
                    }
                    if (d43.m4567(this.mActivity).f11306) {
                        String m4536 = d43.m4536(str, "", "", "");
                        int lastIndexOf = m4536 == null ? -1 : m4536.lastIndexOf(46);
                        if (lastIndexOf == -1) {
                            return;
                        }
                        String lowerCase = m4536.substring(lastIndexOf + 1).trim().toLowerCase(Locale.ROOT);
                        if (!d43.f4067.contains(lowerCase) && !d43.f4068.contains(lowerCase)) {
                            return;
                        }
                    }
                }
                if ((!z && (d43.m4204(url, str) || d43.m4204(webView.getOriginalUrl(), str))) || ay2.m3571(url) || d43.m4213(url, null)) {
                    return;
                }
                String m4508 = d43.m4508(url);
                String m45082 = d43.m4508(str);
                if (d43.m4490(null, url, str) || d43.m4230(str) || d43.m4689(str) || m45082.equals("localhost") || m45082.startsWith("localhost:") || PageTranslator.isTranslateApiHost(m45082) || this.mWClient == null) {
                    return;
                }
                if (this.mLightningView.getJsInterface() != null && !this.mLightningView.getJsInterface().isDestroyed()) {
                    if (str.contains("dailymotion.com/player/metadata/")) {
                        this.mLightningView.getJsInterface().getVideosFromUrl(str, url);
                    } else if (!d43.m4745(m4508) && d43.m4273(m45082, "player.vimeo.com")) {
                        this.mLightningView.getJsInterface().getVideos(str, url, this.mLightningView.getTitle(), null);
                    }
                }
                Map<String, String> additionalHeaders = getAdditionalHeaders(str);
                if (TextUtils.isEmpty(str2)) {
                    StringPair stringPair = this.referers.get(str);
                    if (stringPair != null && !TextUtils.isEmpty(stringPair.getKey())) {
                        url = stringPair.getKey();
                    }
                } else {
                    url = str2;
                }
                String str4 = (d43.m4273(url, "about:blank") || ay2.m3569(url)) ? null : url;
                this.mWClient.onLoadResource(webView, this.mLightningView.getId(), getWebViewUrl(true), str, str4, null, -1, additionalHeaders);
                int indexOf = str.indexOf("?subtitle=http");
                if (indexOf == -1 && (indexOf = str.indexOf("&subtitle=http")) == -1) {
                    int indexOf2 = str.indexOf("?url=http");
                    if (indexOf2 == -1) {
                        indexOf2 = str.indexOf("&url=http");
                    }
                    if (indexOf2 != -1) {
                        str3 = str.substring(indexOf2 + 5);
                    }
                } else {
                    str3 = str.substring(indexOf + 10);
                }
                Matcher matcher = d43.f4192.matcher(d43.m4429(str3, str));
                if (matcher.find()) {
                    str3 = matcher.replaceFirst("(format=m3u8-aapl-v4)");
                }
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                try {
                    str3 = URLDecoder.decode(str3);
                } catch (Throwable unused) {
                }
                String str5 = str3;
                this.mWClient.onLoadResource(webView, this.mLightningView.getId(), getWebViewUrl(true), str5, str4, null, -1, getAdditionalHeaders(str5));
            }
        } catch (Throwable unused2) {
        }
    }

    private WebResourceResponse notifyAndReturnBlockingResponse(WebView webView, a52 a52Var, WebResourceResponse webResourceResponse) {
        u02 u02Var;
        u02 u02Var2;
        try {
            if (this.mAdBlock.isCosmeticFilterEnabled(a52Var.f2529) && ((u02Var = a52Var.f2541) == u02.xhr || u02Var == u02.image || u02Var == u02.media || a52Var.m3333() || (u02Var2 = a52Var.f2541) == u02.object || u02Var2 == u02.other)) {
                String m4998 = i.e.m4998(a52Var.f2536);
                if (m4998.startsWith("/")) {
                    m4998 = m4998.substring(1);
                }
                String buildBlockedResourceHidingScript = buildBlockedResourceHidingScript(m4998, a52Var.m3333());
                rz0.m8940(webView, buildBlockedResourceHidingScript, null);
                LightningView lightningView = this.mLightningView;
                lightningView.addResource(new ai(lightningView.getId(), a52Var.f2529, buildBlockedResourceHidingScript));
            }
        } catch (Throwable unused) {
        }
        return webResourceResponse;
    }

    private void observeHistory(WebBackForwardList webBackForwardList) {
        this.observedHistoryCurrentIndex = webBackForwardList.getCurrentIndex();
        this.observedHistorySize = webBackForwardList.getSize();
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
                } else if (i2 != 0) {
                    openSnackBar(context.getString(R.string.website_trying_open_app), context.getString(R.string.action_allow), runnable, 5000);
                } else if (d43.m4567(this.mActivity).m7946(4)) {
                    openSnackBar(d43.m4451(context, atomicBoolean.get() ? R.string.action_x_blocked_due_to_site_settings : R.string.action_x_blocked_due_to_settings, context.getString(R.string.allow_website_open_external_app)), context.getString(R.string.close), new e5(14), 4000);
                }
            } catch (IllegalArgumentException unused) {
                if (isActivityDestroyed()) {
                    return;
                }
                new ei1(this.mActivity).canceledOnTouchOutside(false).content(R.string.website_trying_open_app).positiveText(R.string.action_allow).negativeText(R.string.action_block).onPositive(new r4(runnable, 3)).show();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void openSnackBar(CharSequence charSequence, CharSequence charSequence2, Runnable runnable, int i2) {
        this.mLightningView.getUIController().showSnackView(charSequence, charSequence2, runnable, false, i2);
    }

    private String processLocalhost(String str, AtomicBoolean atomicBoolean) {
        try {
            Uri parse = Uri.parse(str);
            String lowerCase = parse.getHost().toLowerCase(Locale.ROOT);
            if (!lowerCase.equals("localhost") && !lowerCase.startsWith("localhost:")) {
                return str;
            }
            String queryParameter = parse.getQueryParameter("url");
            if (TextUtils.isEmpty(queryParameter)) {
                return str;
            }
            String str2 = new String(Base64.decode(queryParameter, 0));
            atomicBoolean.set(true);
            return str2;
        } catch (Throwable unused) {
            return str;
        }
    }

    private void processPageStartCallback() {
        try {
            if (this.onPageStartCallback.get() != null) {
                synchronized (this.onPageStartCallback) {
                    Runnable andSet = this.onPageStartCallback.getAndSet(null);
                    if (andSet != null) {
                        andSet.run();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void pruneUrlSkipHistoryMarkers(List<UrlSkipHistoryMarker> list, List<String> list2) {
        Iterator<UrlSkipHistoryMarker> it = list.iterator();
        while (it.hasNext()) {
            UrlSkipHistoryMarker next = it.next();
            if (!next.active) {
                int i2 = next.sourceIndex;
                int i3 = i2 + 1;
                if (i2 < 0 || i2 >= list2.size() || !TextUtils.equals(next.sourceUrl, list2.get(next.sourceIndex)) || i3 >= list2.size() || !TextUtils.equals(next.targetUrl, list2.get(i3))) {
                    it.remove();
                }
            }
        }
    }

    private UrlSkipHistoryMarker recordUrlSkipHistoryMarker(WebView webView, String str) {
        try {
            WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
            int currentIndex = copyBackForwardList.getCurrentIndex();
            WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(currentIndex);
            String url = itemAtIndex != null ? itemAtIndex.getUrl() : null;
            if (!isAuthenticatedUrlSkipHistorySource(url, this.urlSkipPage)) {
                return null;
            }
            UrlSkipHistoryMarker urlSkipHistoryMarker = this.pendingUrlSkipHistoryMarker;
            if (urlSkipHistoryMarker != null) {
                urlSkipHistoryMarker.targetUrl = url;
                urlSkipHistoryMarker.active = false;
            }
            Iterator<UrlSkipHistoryMarker> it = this.urlSkipHistoryMarkers.iterator();
            while (it.hasNext()) {
                if (it.next().sourceIndex == currentIndex) {
                    it.remove();
                }
            }
            UrlSkipHistoryMarker urlSkipHistoryMarker2 = new UrlSkipHistoryMarker(currentIndex, url, str);
            this.urlSkipHistoryMarkers.add(urlSkipHistoryMarker2);
            this.pendingUrlSkipHistoryMarker = urlSkipHistoryMarker2;
            observeHistory(copyBackForwardList);
            return urlSkipHistoryMarker2;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    private void removeUrlSkipHistoryMarker(UrlSkipHistoryMarker urlSkipHistoryMarker) {
        this.urlSkipHistoryMarkers.remove(urlSkipHistoryMarker);
        if (this.pendingUrlSkipHistoryMarker == urlSkipHistoryMarker) {
            this.pendingUrlSkipHistoryMarker = null;
        }
    }

    public static int resolveUrlSkipHistoryOffset(List<UrlSkipHistoryMarker> list, List<String> list2, int i2, int i3) {
        int i4;
        if (i3 != -1 && i3 != 1) {
            jk.m6316("History direction must be -1 or 1");
            return 0;
        }
        pruneUrlSkipHistoryMarkers(list, list2);
        int size = list2.size();
        UrlSkipHistoryMarker[] urlSkipHistoryMarkerArr = new UrlSkipHistoryMarker[size];
        for (UrlSkipHistoryMarker urlSkipHistoryMarker : list) {
            int i5 = urlSkipHistoryMarker.sourceIndex;
            int i6 = i5 + 1;
            if (i5 >= 0 && i6 < list2.size() && TextUtils.equals(urlSkipHistoryMarker.sourceUrl, list2.get(urlSkipHistoryMarker.sourceIndex)) && TextUtils.equals(urlSkipHistoryMarker.targetUrl, list2.get(i6))) {
                urlSkipHistoryMarkerArr[urlSkipHistoryMarker.sourceIndex] = urlSkipHistoryMarker;
            }
        }
        if (i3 < 0) {
            int i7 = i2;
            while (i7 > 0) {
                UrlSkipHistoryMarker urlSkipHistoryMarker2 = urlSkipHistoryMarkerArr[i7 - 1];
                if (urlSkipHistoryMarker2 == null) {
                    break;
                }
                i7 = urlSkipHistoryMarker2.sourceIndex;
            }
            if (i7 == i2) {
                return -1;
            }
            i4 = i7 - 1;
            if (i4 < 0) {
                return 0;
            }
        } else {
            int i8 = i2 + 1;
            if (i8 >= size || urlSkipHistoryMarkerArr[i8] == null) {
                return 1;
            }
            i4 = i2 + 2;
            while (i4 < size && urlSkipHistoryMarkerArr[i4] != null) {
                i4++;
            }
        }
        return i4 - i2;
    }

    private void runPageTranslationDecision(WebView webView, String str) {
        int i2;
        try {
            if (ay2.m3571(str)) {
                return;
            }
            final ox0 m4567 = d43.m4567(this.mLightningView.getAppActivity());
            if (m4567.f10928) {
                final String targetLanguage = PageTranslator.getTargetLanguage(this.mLightningView, m4567);
                WebsiteSettingsInfo m4679 = d43.m4679(str, true);
                if (m4679 == null || (i2 = m4679.getPageTranslation()) == -1) {
                    i2 = m4567.f10939;
                }
                final int i3 = i2;
                if (i3 == 4) {
                    PageTranslator.translatePage(this.mLightningView, targetLanguage);
                } else if (i3 == 2 || i3 == 3) {
                    final int i4 = this.translatePromptGeneration;
                    rz0.m8934(webView, PageTranslator.getDetectLanguageJS(), new ValueCallback() { // from class: i.n91
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            LightningWebClient.this.lambda$runPageTranslationDecision$4(i4, targetLanguage, m4567, i3, (String) obj);
                        }
                    });
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void runPageTranslationDecisionOnce(WebView webView, String str) {
        int i2 = this.translateDecisionGeneration;
        int i3 = this.translatePromptGeneration;
        if (i2 != i3) {
            this.translateDecisionGeneration = i3;
            runPageTranslationDecision(webView, str);
        }
    }

    private void saveScrollPosition(WebView webView) {
        try {
            if (webView instanceof EWebView) {
                ((EWebView) webView).saveScrollPosition();
            }
        } catch (Throwable unused) {
        }
    }

    private void setWebViewSettingsOnBackOrForwardPress(WebView webView, String str) {
        try {
            StringBuilder sb = new StringBuilder();
            d43.m4490(sb, str);
            String sb2 = sb.toString();
            if (sb2.equals(DataUsageInfo.MOBILE)) {
                setMobileUserAgentAndWebViewSettingsBasedOnSiteSettings(webView, str);
            } else if (sb2.equals(DataUsageInfo.DAY)) {
                setDesktopUserAgentAndWebViewSettingsBasedOnSiteSettings(webView, str);
            } else {
                setUserAgentAndWebViewSettingsBasedOnSiteSettings(webView, str);
            }
        } catch (Throwable unused) {
        }
    }

    private boolean shouldCaptureVideo(String str) {
        if (d43.m4749(str)) {
            return false;
        }
        return str.contains("dailymotion.com/video") || str.contains("metacafe.com/watch") || str.contains("supergoku.com") || str.contains("vevo.com/watch") || str.contains("dailymotion.com/player/metadata/");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:20|21|22|23|24|25|(2:27|(6:29|30|(2:32|33)|35|36|37))|40|41|(2:43|(1:45))(2:48|(1:(1:51))(4:52|(2:54|(1:(1:57)))(1:426)|58|(1:60)(2:61|(6:63|(1:65)(2:71|(1:73)(2:74|(1:76)))|66|(1:68)|69|70)(2:77|(1:79)(4:80|81|(1:83)(3:85|86|(1:88)(2:89|(1:91)(2:92|(1:94)(2:95|(1:97)(3:98|99|(4:101|102|103|(2:105|(1:107)))(2:108|(3:110|(1:112)(1:115)|(1:114))(2:116|(3:118|(1:120)(1:123)|(1:122))(2:124|(2:126|(1:128))(3:129|130|(6:132|133|134|135|136|(1:138))(6:344|345|(6:347|348|349|350|(5:356|357|(2:360|358)|361|362)|352)(2:366|(6:378|379|(1:381)(6:412|413|414|415|(1:417)|418)|382|(1:384)(1:411)|(2:392|(27:408|(1:410)|142|(3:330|331|(6:333|334|(1:336)(1:342)|337|338|(1:340)(1:341)))|144|(2:146|(20:148|(1:150)(1:325)|151|(1:324)(1:156)|157|158|159|160|(4:163|(4:165|166|167|168)(1:229)|169|161)|230|231|(20:233|(3:234|235|(3:237|(1:245)(4:239|(1:241)|242|243)|244)(1:246))|247|(1:249)|250|(1:252)|253|254|255|(3:275|276|(12:278|279|(4:281|282|283|284)|287|288|289|(1:291)(5:313|314|315|316|317)|292|293|(1:295)(2:309|310)|296|(9:298|299|300|301|302|303|35|36|37)(10:308|258|(11:261|262|263|264|265|173|(1:175)|176|(6:178|(1:180)|181|(1:183)|184|(1:186)(2:189|190))(2:191|(1:193)(2:196|(2:198|(4:200|(1:202)|36|37))(4:206|(6:212|(1:228)(1:217)|218|(4:(2:221|(1:223))|(1:226)|204|205)|36|37)|210|211)))|187|188)|260|173|(0)|176|(0)(0)|187|188)))|257|258|(0)|260|173|(0)|176|(0)(0)|187|188)|171|172|173|(0)|176|(0)(0)|187|188)(2:326|(1:328)))|329|(0)(0)|151|(0)|324|157|158|159|160|(1:161)|230|231|(0)|171|172|173|(0)|176|(0)(0)|187|188)(3:396|397|(2:403|(1:405))))))|47|36|37))))))))))|84)))))|46|47|36|37) */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x070f, code lost:
    
        if (isMailOrIntent(r0, r35) != false) goto L820;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x072e, code lost:
    
        setUserAgentAndWebViewSettingsBasedOnSiteSettings(r35, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x072c, code lost:
    
        if (r34.mLightningView.isIncognito() != false) goto L805;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x076e, code lost:
    
        if (acr.browser.lightning.utils.Utils.doesSupportHeaders() != false) goto L829;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0776, code lost:
    
        if (acr.browser.lightning.utils.Utils.doesSupportHeaders() != false) goto L829;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x0442, code lost:
    
        r12 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0443, code lost:
    
        r5 = r14;
        r2 = r15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0506 A[Catch: all -> 0x0688, TryCatch #20 {all -> 0x0688, blocks: (B:160:0x04f5, B:161:0x0500, B:163:0x0506, B:165:0x0516), top: B:159:0x04f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0531 A[Catch: all -> 0x0684, TryCatch #17 {all -> 0x0684, blocks: (B:167:0x051a, B:231:0x0523, B:233:0x0531, B:234:0x053a, B:237:0x0542, B:239:0x0552, B:241:0x0558, B:242:0x055b, B:247:0x056f, B:249:0x0583, B:250:0x0587, B:253:0x058f, B:284:0x05b1, B:291:0x05c6), top: B:166:0x051a }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0647 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x046e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v107, types: [acr.browser.lightning.utils.WebClientFilterInfo] */
    /* JADX WARN: Type inference failed for: r0v109 */
    /* JADX WARN: Type inference failed for: r0v112, types: [acr.browser.lightning.utils.WebClientFilterInfo] */
    /* JADX WARN: Type inference failed for: r0v114 */
    /* JADX WARN: Type inference failed for: r0v140 */
    /* JADX WARN: Type inference failed for: r0v141 */
    /* JADX WARN: Type inference failed for: r0v70, types: [acr.browser.lightning.view.WClient] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v35, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v55 */
    /* JADX WARN: Type inference failed for: r13v56 */
    /* JADX WARN: Type inference failed for: r13v66 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r18v1, types: [acr.browser.lightning.view.IDMDownloadListener] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v58, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r34v0, types: [acr.browser.lightning.view.LightningWebClient, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r37v0, types: [java.util.Map<java.lang.String, java.lang.String>, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Map, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean shouldOverrideLoading(WebView webView, String str, Map<String, String> map, boolean z, PasswordAutofillManager.MainFrameNavigationRequest mainFrameNavigationRequest, boolean z2) {
        ?? r13;
        ?? r12;
        String str2;
        ?? r5;
        String str3;
        ?? r2;
        ?? hashMap;
        boolean z3;
        boolean z4;
        ?? r4;
        boolean z5;
        String str4;
        boolean isIgnoreHeader;
        HashMap hashMap2;
        Iterator it;
        String str5;
        boolean z6;
        String sb;
        String substring;
        String m4426;
        String m3566;
        String str6;
        String str7;
        boolean z7;
        String str8;
        Activity activity;
        String replaceFirst;
        ai loadUrlResponse;
        String url = webView.getUrl();
        try {
            saveScrollPosition(webView);
            try {
                m4426 = d43.m4426(str);
                try {
                    m3566 = ay2.m3566(this.mLightningView.getAppActivity(), m4426);
                } catch (Throwable unused) {
                    r12 = z;
                    str2 = "";
                    r5 = url;
                    r2 = m4426;
                    r13 = 1;
                    str3 = null;
                }
            } catch (Throwable unused2) {
                r13 = 1;
                r12 = z;
                str2 = "";
                r5 = url;
                str3 = null;
                r2 = str;
                String m4452 = d43.m4452(r2, "idmoldmethod");
                hashMap = new HashMap(this.mLightningView.getRequestHeaders());
                if (map != 0) {
                }
                if (!TextUtils.isEmpty(r5)) {
                }
                z3 = false;
                addReferer2Cache(m4452, !z3 ? "\u0000" : (String) hashMap.get(LightningView.HEADER_REFERER));
                if (z3) {
                }
                try {
                    ArrayList m4693 = d43.m4693(r2);
                    try {
                        hashMap2 = new HashMap(m4693.size());
                        it = m4693.iterator();
                        r13 = r13;
                        while (it.hasNext()) {
                        }
                        if (d43.m4431((String) hashMap2.get("idmoldmethod"), "post")) {
                        }
                        r4 = hashMap;
                        hashMap = z4 ? 1 : 0;
                        z5 = true;
                    } catch (Throwable unused3) {
                        r4 = hashMap;
                        z5 = r13;
                        hashMap = z4 ? 1 : 0;
                    }
                    str4 = null;
                    z4 = false;
                } catch (Throwable unused4) {
                    r4 = hashMap;
                    z5 = r13 == true ? 1 : 0;
                    hashMap = z4 ? 1 : 0;
                    z4 = false;
                    str4 = str3;
                }
                String m4303 = d43.m4303(m4452);
                if (this.mLightningView.isCloseParentTab()) {
                }
                isIgnoreHeader = this.mLightningView.isIgnoreHeader();
                LightningView lightningView = this.mLightningView;
                if (isIgnoreHeader) {
                }
                this.mLightningView.setCurrentUrl(str4, z4);
                return allowWebViewNavigation(webView, m4303, r12, mainFrameNavigationRequest);
            }
        } catch (Throwable unused5) {
            r13 = 1;
        }
        if (m3566 != null) {
            if (!z) {
                return allowWebViewNavigation(webView, m4426, false, mainFrameNavigationRequest);
            }
            this.mLightningView.loadUrl(m3566);
            return true;
        }
        String lowerCase = m4426.toLowerCase(Locale.ROOT);
        if (lowerCase.startsWith("javascript:")) {
            return allowWebViewNavigation(webView, m4426, z, mainFrameNavigationRequest);
        }
        try {
            str2 = "";
            str6 = lowerCase;
            str3 = null;
            try {
                loadUrlResponse = this.mAdBlock.getLoadUrlResponse(true, this.mLightningView.getId(), url, m4426, this.mAdBlock.isBlockAd(url));
            } catch (Throwable unused6) {
            }
        } catch (Throwable unused7) {
            str2 = "";
            str6 = lowerCase;
            str3 = null;
        }
        if (loadUrlResponse != null) {
            this.mLightningView.addResource(loadUrlResponse);
            if (loadUrlResponse.f2738) {
                try {
                    if (d43.m4567(this.mActivity).m7946(3)) {
                        Activity activity2 = this.mActivity;
                        openSnackBar(activity2.getString(R.string.x_is_blocked_by_adblocker, activity2.getString(R.string.load_url)), this.mActivity.getString(R.string.dismiss), new e5(12), 3000);
                        return true;
                    }
                } catch (Throwable unused8) {
                }
                z5 = true;
                return z5;
            }
        }
        if (d43.m4635(m4426)) {
            this.mActivity.startActivity(new Intent(this.mActivity, (Class<?>) CustomThemePreviewActivity.class).setData(Uri.parse(m4426)));
            if (this.mLightningView.isIgnoreHeader()) {
                this.mUIController.onCloseWindow(this.mLightningView);
            }
        } else {
            ak0 m3516 = ak0.m3516(m4426, url);
            if (m3516 == null) {
                String m4508 = d43.m4508(str6);
                StringBuilder sb2 = new StringBuilder();
                if (d43.m4402(str6)) {
                    str7 = str6;
                    if (str7.endsWith(".user.js")) {
                        if (z) {
                            idm.internet.download.manager.a.m10878(this.mActivity, webView, m4426, z2, new ce(this, 7));
                        }
                    }
                } else {
                    str7 = str6;
                }
                if (str7.startsWith("js://")) {
                    webView.loadUrl(new String(Base64.decode(m4426.substring(5), 2)));
                } else {
                    if (d43.m4490(sb2, m4426)) {
                        String sb3 = sb2.toString();
                        if (sb3.equals(DataUsageInfo.MOBILE)) {
                            setMobileUserAgentAndWebViewSettingsBasedOnSiteSettings(webView, m4426);
                        } else if (sb3.equals(DataUsageInfo.DAY)) {
                            setDesktopUserAgentAndWebViewSettingsBasedOnSiteSettings(webView, m4426);
                        } else if (sb3.equals("A")) {
                            setUserAgentAndWebViewSettingsBasedOnSiteSettings(webView, m4426);
                        }
                        this.mLightningView.setCurrentUrl(str3, false);
                        resetCosmeticFiltersInfo();
                        WClient wClient = this.mWClient;
                        if (wClient != null) {
                            wClient.onPageLoadStart(webView, m4426, this.mLightningView.getId(), false);
                        }
                        return allowWebViewNavigation(webView, m4426, z, mainFrameNavigationRequest);
                    }
                    if (str7.equalsIgnoreCase("idmvpn:open")) {
                        d43.m4344(webView.getContext());
                    } else {
                        r13 = "https";
                        if (str7.startsWith("firsts")) {
                            activity = this.mActivity;
                            replaceFirst = m4426.replaceFirst("firsts", "https");
                        } else {
                            r5 = str7.startsWith("first");
                            if (r5 != 0) {
                                activity = this.mActivity;
                                replaceFirst = m4426.replaceFirst("first", "http");
                            } else if (str7.startsWith("seconds")) {
                                activity = this.mActivity;
                                replaceFirst = m4426.replaceFirst("seconds", "https");
                            } else {
                                r2 = str7.startsWith("second");
                                if (r2 != 0) {
                                    rz0.m9009(this.mActivity, m4426.replaceFirst("second", "http"));
                                } else if (str7.equalsIgnoreCase("idmtelegram:opentroubleshoot")) {
                                    Context context = webView.getContext();
                                    d43.m4311(context, d43.m4567(context).f11199);
                                } else {
                                    try {
                                    } catch (Throwable unused9) {
                                        r12 = z;
                                    }
                                    if (m4426.startsWith("adblockwebsitewhitelist:")) {
                                        String blockedPageControlPayload = getBlockedPageControlPayload(m4426, "adblockwebsitewhitelist:", z, url, z2);
                                        if (blockedPageControlPayload != null) {
                                            ComponentCallbacks2 componentCallbacks2 = this.mActivity;
                                            if (componentCallbacks2 instanceof c01) {
                                                new bb1((c01) componentCallbacks2) { // from class: acr.browser.lightning.view.LightningWebClient.1
                                                    final /* synthetic */ String val$blockedDomain;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    public AnonymousClass1(c01 c01Var, String blockedPageControlPayload2) {
                                                        super(c01Var);
                                                        r3 = blockedPageControlPayload2;
                                                    }

                                                    @Override // i.xg0
                                                    public Void doInBackground() {
                                                        LightningWebClient lightningWebClient = LightningWebClient.this;
                                                        lightningWebClient.mAdBlock.addWhiteList(lightningWebClient.mActivity, r3);
                                                        return null;
                                                    }

                                                    @Override // i.bb1
                                                    public void onSuccess2(Void r1) {
                                                        LightningWebClient.this.mLightningView.reload();
                                                    }
                                                }.execute();
                                            }
                                        }
                                    } else {
                                        r5 = url;
                                        r2 = m4426;
                                        r12 = 23;
                                        if (r2.startsWith("adblockdisableblockfilter:")) {
                                            String blockedPageControlPayload2 = getBlockedPageControlPayload(r2, "adblockdisableblockfilter:", z, r5, z2);
                                            ?? parseFromBase64String = blockedPageControlPayload2 == null ? str3 : WebClientFilterInfo.parseFromBase64String(blockedPageControlPayload2);
                                            if (parseFromBase64String != 0) {
                                                c01 loadingOverlaySubject = this.mUIController.getLoadingOverlaySubject();
                                                AdBlock adBlock = this.mAdBlock;
                                                int id = parseFromBase64String.getId();
                                                String filter = parseFromBase64String.getFilter();
                                                LightningView lightningView2 = this.mLightningView;
                                                Objects.requireNonNull(lightningView2);
                                                AdblockerHelper.disableMatchingFilter(loadingOverlaySubject, adBlock, id, filter, new z80(lightningView2, 23));
                                            }
                                        } else if (r2.startsWith("adblockcreateallowfilter:")) {
                                            String blockedPageControlPayload3 = getBlockedPageControlPayload(r2, "adblockcreateallowfilter:", z, r5, z2);
                                            ?? parseFromBase64String2 = blockedPageControlPayload3 == null ? str3 : WebClientFilterInfo.parseFromBase64String(blockedPageControlPayload3);
                                            if (parseFromBase64String2 != 0) {
                                                Activity activity3 = this.mActivity;
                                                AdBlock adBlock2 = this.mAdBlock;
                                                String resourceType = parseFromBase64String2.getResourceType();
                                                String resourceTypeForDisplay = parseFromBase64String2.getResourceTypeForDisplay();
                                                String sourceUrl = parseFromBase64String2.getSourceUrl();
                                                String resourceUrl = parseFromBase64String2.getResourceUrl();
                                                LightningView lightningView3 = this.mLightningView;
                                                Objects.requireNonNull(lightningView3);
                                                AdblockerHelper.showFilterConfiguration(activity3, adBlock2, resourceType, resourceTypeForDisplay, sourceUrl, resourceUrl, true, new z80(lightningView3, 23));
                                            }
                                        } else if (!r2.startsWith("adblocksettings:open")) {
                                            if (!r2.startsWith("adblockresetfilters:")) {
                                                r12 = z;
                                                if (r2.startsWith("sitesettings:")) {
                                                    try {
                                                        String[] split = r2.substring(13).split("~");
                                                        Intent putExtra = new Intent(this.mActivity, (Class<?>) WebSiteSettingsActivity.class).putExtra("extra_domain", split[0]);
                                                        z7 = true;
                                                        z7 = true;
                                                        if (split.length > 1) {
                                                            try {
                                                                String[] split2 = split[1].split(",");
                                                                int[] iArr = new int[split2.length];
                                                                for (int i2 = 0; i2 < split2.length; i2++) {
                                                                    iArr[i2] = Integer.parseInt(split2[i2]);
                                                                }
                                                                putExtra.putExtra("ext_highlight_keys", iArr);
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                d43.m4243(this.mActivity, th);
                                                                z5 = z7;
                                                                return z5;
                                                            }
                                                        }
                                                        this.mActivity.startActivity(putExtra);
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        z7 = true;
                                                    }
                                                } else {
                                                    z7 = true;
                                                    z7 = true;
                                                    z7 = true;
                                                    z7 = true;
                                                    z7 = true;
                                                    z7 = true;
                                                    r13 = 1;
                                                    r13 = 1;
                                                    z7 = true;
                                                    z7 = true;
                                                    z7 = true;
                                                    z7 = true;
                                                    z7 = true;
                                                    z7 = true;
                                                    z7 = true;
                                                    z7 = true;
                                                    z7 = true;
                                                    if (!str7.startsWith("data:text") && !str7.startsWith("naversearchapp://") && !str7.startsWith("degoo://") && !str7.startsWith("bilibili://") && !str7.startsWith("youku://play") && !str7.startsWith("lazada://")) {
                                                        try {
                                                            if (d43.m4749(str7)) {
                                                                str8 = str2;
                                                            } else {
                                                                str8 = str7.trim().toLowerCase(Locale.ROOT);
                                                                try {
                                                                    int indexOf = str8.indexOf(47, 8);
                                                                    if (indexOf != -1) {
                                                                        str8 = str8.substring(0, indexOf);
                                                                    }
                                                                    str8 = Uri.parse(str8).getScheme();
                                                                } catch (Exception unused10) {
                                                                }
                                                            }
                                                        } catch (Exception unused11) {
                                                            str8 = str7;
                                                        }
                                                        if (!(TextUtils.isEmpty(str8) ? false : d43.f4166.contains(str8)) && !str7.startsWith("blob:") && !str7.startsWith("cid:") && !m4508.equals("ads.trafficjunky.net")) {
                                                            if (!d43.f4106.get() || !str7.startsWith("magnet:?")) {
                                                                resetCosmeticFiltersInfo();
                                                                ?? r0 = this.mWClient;
                                                                if (r0 != 0) {
                                                                    r0.onPageLoadStart(webView, r2, this.mLightningView.getId(), false);
                                                                }
                                                                String m44522 = d43.m4452(r2, "idmoldmethod");
                                                                hashMap = new HashMap(this.mLightningView.getRequestHeaders());
                                                                if (map != 0) {
                                                                    try {
                                                                        if (map.size() > 0) {
                                                                            map.putAll(hashMap);
                                                                            hashMap.clear();
                                                                            hashMap.putAll(map);
                                                                            if (d43.m4567(this.mLightningView.getAppActivity()).m7898(m44522)) {
                                                                                hashMap.put(LightningView.HEADER_DNT, HomeTabInfo.ALL_FRAG_POS);
                                                                            } else {
                                                                                hashMap.remove(LightningView.HEADER_DNT);
                                                                            }
                                                                            if (d43.m4567(this.mLightningView.getAppActivity()).m7918(m44522)) {
                                                                                hashMap.put(LightningView.HEADER_SAVEDATA, HomeTabInfo.ALL_FRAG_POS);
                                                                            } else {
                                                                                hashMap.remove(LightningView.HEADER_SAVEDATA);
                                                                            }
                                                                        }
                                                                    } catch (Throwable unused12) {
                                                                    }
                                                                }
                                                                if (!TextUtils.isEmpty(r5)) {
                                                                    if (d43.m4204(r5, this.urlSkipPage)) {
                                                                        hashMap.remove(LightningView.HEADER_REFERER);
                                                                        z3 = r13 == true ? 1 : 0;
                                                                        addReferer2Cache(m44522, !z3 ? "\u0000" : (String) hashMap.get(LightningView.HEADER_REFERER));
                                                                        z4 = (z3 || r12 == 0 || webView != this.mLightningView.getWebView()) ? false : r13 == true ? 1 : 0;
                                                                        ArrayList m46932 = d43.m4693(r2);
                                                                        hashMap2 = new HashMap(m46932.size());
                                                                        it = m46932.iterator();
                                                                        r13 = r13;
                                                                        while (it.hasNext()) {
                                                                            StringPair stringPair = (StringPair) it.next();
                                                                            if (!hashMap2.containsKey(stringPair.getKey())) {
                                                                                try {
                                                                                    hashMap2.put(stringPair.getKey(), stringPair.getVal());
                                                                                } catch (Throwable unused13) {
                                                                                }
                                                                            }
                                                                            r13 = 1;
                                                                        }
                                                                        if (d43.m4431((String) hashMap2.get("idmoldmethod"), "post")) {
                                                                            r4 = new StringBuilder();
                                                                            Iterator it2 = m46932.iterator();
                                                                            while (true) {
                                                                                str4 = "&";
                                                                                if (!it2.hasNext()) {
                                                                                    break;
                                                                                }
                                                                                StringPair stringPair2 = (StringPair) it2.next();
                                                                                if (!stringPair2.getKey().equals("idmoldmethod")) {
                                                                                    if (r4.length() > 0) {
                                                                                        r4.append("&");
                                                                                    }
                                                                                    r4.append(stringPair2.getKey());
                                                                                    r4.append("=");
                                                                                    r4.append(stringPair2.getVal());
                                                                                }
                                                                            }
                                                                            String m7603 = d43.m4566(this.mLightningView.getAppActivity()).m7603("kissanime_captcha_pe", str2);
                                                                            if (m7603 != null) {
                                                                                m7603 = m7603.trim();
                                                                            }
                                                                            if (d43.m4749(m7603)) {
                                                                                m7603 = "reUrl";
                                                                            }
                                                                            if (!TextUtils.isEmpty(m7603)) {
                                                                                try {
                                                                                    str5 = (String) hashMap2.get(m7603);
                                                                                } catch (Throwable unused14) {
                                                                                    r4 = hashMap;
                                                                                    hashMap = z4 ? 1 : 0;
                                                                                    str4 = null;
                                                                                    z4 = false;
                                                                                }
                                                                                if (!TextUtils.isEmpty(str5)) {
                                                                                    int indexOf2 = str5.indexOf(m7603);
                                                                                    if (indexOf2 != -1) {
                                                                                        try {
                                                                                            str5 = d43.m4519(str5.substring(0, indexOf2), "&");
                                                                                        } catch (Throwable unused15) {
                                                                                            r4 = hashMap;
                                                                                            hashMap = z4 ? 1 : 0;
                                                                                            z5 = true;
                                                                                            str4 = null;
                                                                                            z4 = false;
                                                                                        }
                                                                                    }
                                                                                    int indexOf3 = str5.indexOf(63);
                                                                                    if (indexOf3 == -1) {
                                                                                        sb = URLDecoder.decode(str5);
                                                                                    } else {
                                                                                        StringBuilder sb4 = new StringBuilder();
                                                                                        z6 = false;
                                                                                        try {
                                                                                            sb4.append(URLDecoder.decode(str5.substring(0, indexOf3)));
                                                                                            sb4.append(str5.substring(indexOf3));
                                                                                            sb = sb4.toString();
                                                                                        } catch (Throwable unused16) {
                                                                                            r4 = hashMap;
                                                                                            hashMap = z4 ? 1 : 0;
                                                                                            z4 = z6;
                                                                                            str4 = null;
                                                                                        }
                                                                                    }
                                                                                    int indexOf4 = m44522.indexOf(63);
                                                                                    if (indexOf4 == -1) {
                                                                                        substring = m44522;
                                                                                        z6 = false;
                                                                                    } else {
                                                                                        z6 = false;
                                                                                        substring = m44522.substring(0, indexOf4);
                                                                                    }
                                                                                    StringBuilder sb5 = new StringBuilder(e10.m5035(substring, sb));
                                                                                    if (!d43.m4747(sb5)) {
                                                                                        Activity appActivity = this.mLightningView.getAppActivity();
                                                                                        boolean z8 = z4 ? 1 : 0;
                                                                                        z4 = z6;
                                                                                        str4 = null;
                                                                                        try {
                                                                                            new kr0(appActivity) { // from class: acr.browser.lightning.view.LightningWebClient.2
                                                                                                final /* synthetic */ String val$cUrl;
                                                                                                final /* synthetic */ Map val$headers;
                                                                                                final /* synthetic */ PasswordAutofillManager.MainFrameNavigationRequest val$navigationRequest;
                                                                                                final /* synthetic */ String val$pageUrl;
                                                                                                final /* synthetic */ StringBuilder val$postData;
                                                                                                final /* synthetic */ StringBuilder val$relUrl;
                                                                                                final /* synthetic */ boolean val$replaceUrlSkipHistoryEntry;
                                                                                                final /* synthetic */ WebView val$view;

                                                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                                                public AnonymousClass2(Activity appActivity2, String m445222, StringBuilder r42, String r52, Map hashMap3, WebView webView2, StringBuilder sb52, PasswordAutofillManager.MainFrameNavigationRequest mainFrameNavigationRequest2, boolean z82) {
                                                                                                    super(appActivity2);
                                                                                                    r3 = m445222;
                                                                                                    r4 = r42;
                                                                                                    r5 = r52;
                                                                                                    r6 = hashMap3;
                                                                                                    r7 = webView2;
                                                                                                    r8 = sb52;
                                                                                                    r9 = mainFrameNavigationRequest2;
                                                                                                    r10 = z82;
                                                                                                }

                                                                                                @Override // i.xg0
                                                                                                public Void doInBackground() {
                                                                                                    try {
                                                                                                        d43.m4387(d43.m4609(null, r3, r4.toString(), d43.m4567(LightningWebClient.this.mLightningView.getAppActivity()).f11258, d43.m4480(r3), LightningWebClient.this.mLightningView.getUserAgentString(), r5, d43.f4076, r6));
                                                                                                        return null;
                                                                                                    } catch (Throwable unused17) {
                                                                                                        HashMap hashMap3 = d43.O;
                                                                                                        return null;
                                                                                                    }
                                                                                                }

                                                                                                @Override // i.kr0, i.xg0
                                                                                                public void onPostExecute(Void r7) {
                                                                                                    super.onPostExecute(r7);
                                                                                                    LightningWebClient.this.handleRequestedWithAndLoadUrl(r7, r8.toString(), r6, r9, r10);
                                                                                                }
                                                                                            }.execute();
                                                                                            z5 = true;
                                                                                        } catch (Throwable unused17) {
                                                                                            r42 = hashMap3;
                                                                                            hashMap3 = z82;
                                                                                        }
                                                                                        return z5;
                                                                                    }
                                                                                    r42 = hashMap3;
                                                                                    hashMap3 = z4 ? 1 : 0;
                                                                                    z4 = z6;
                                                                                    str4 = null;
                                                                                    if (d43.m4434(m445222, "login")) {
                                                                                        try {
                                                                                            Context context2 = webView2.getContext();
                                                                                            z5 = true;
                                                                                            try {
                                                                                                CharSequence[] charSequenceArr = new CharSequence[1];
                                                                                                charSequenceArr[z4 ? 1 : 0] = webView2.getContext().getString(R.string.login_external_browser);
                                                                                                openSnackBar(d43.m4451(context2, R.string.please_use_x_option_from_menu_item, charSequenceArr), webView2.getContext().getString(R.string.dismiss), new e5(13), 6000);
                                                                                                String m43032 = d43.m4303(m445222);
                                                                                                if (this.mLightningView.isCloseParentTab()) {
                                                                                                    this.mLightningView.setCloseParentTab(z4);
                                                                                                    this.mUIController.onCloseWindow(this.mLightningView.getOpenerTabId());
                                                                                                    this.mLightningView.setOpenerTabId(-1);
                                                                                                }
                                                                                                isIgnoreHeader = this.mLightningView.isIgnoreHeader();
                                                                                                LightningView lightningView4 = this.mLightningView;
                                                                                                if (isIgnoreHeader) {
                                                                                                    lightningView4.setNewTabUrl(m43032);
                                                                                                    String newTabReferer = this.mLightningView.getNewTabReferer();
                                                                                                    this.mLightningView.setIgnoreHeader(z4);
                                                                                                    if (!d43.m4750(newTabReferer)) {
                                                                                                        this.mLightningView.setNewTabReferer(str4);
                                                                                                    }
                                                                                                    if (!TextUtils.isEmpty(newTabReferer)) {
                                                                                                        r42.put(LightningView.HEADER_REFERER, newTabReferer);
                                                                                                        addReferer2Cache(m445222, (String) r42.get(LightningView.HEADER_REFERER));
                                                                                                    }
                                                                                                    boolean isMailOrIntent = isMailOrIntent(m445222, webView2);
                                                                                                    if (isMailOrIntent) {
                                                                                                        return isMailOrIntent;
                                                                                                    }
                                                                                                    this.onPageStartCallback.set(new d91((LightningWebClient) this, webView2, m43032));
                                                                                                } else if (TextUtils.isEmpty(lightningView4.getNewTabUrl())) {
                                                                                                    if (!r42.isEmpty()) {
                                                                                                        if (!m43032.startsWith("about:") || !Utils.doesSupportHeaders()) {
                                                                                                            boolean z9 = (isGoogleDomain(m43032) || (r12 != 0 && isBingImageSearchContinuation(m43032))) ? z4 : z5;
                                                                                                            if (!isMailOrIntent(m43032, webView2)) {
                                                                                                                if (z9) {
                                                                                                                    if (this.mLightningView.isIncognito()) {
                                                                                                                    }
                                                                                                                }
                                                                                                                if (z9) {
                                                                                                                }
                                                                                                                setUserAgentAndWebViewSettingsBasedOnSiteSettings(webView2, m43032);
                                                                                                                this.mLightningView.setCurrentUrl(str4, z4);
                                                                                                                return allowWebViewNavigation(webView2, m43032, r12, mainFrameNavigationRequest2);
                                                                                                            }
                                                                                                            return z5;
                                                                                                        }
                                                                                                        return handleRequestedWithAndLoadUrl(webView2, m43032, r42, mainFrameNavigationRequest2, hashMap3);
                                                                                                    }
                                                                                                    if (!m43032.startsWith("about:")) {
                                                                                                        if (!isMailOrIntent(m43032, webView2)) {
                                                                                                        }
                                                                                                        return z5;
                                                                                                    }
                                                                                                }
                                                                                                this.mLightningView.setCurrentUrl(str4, z4);
                                                                                                return allowWebViewNavigation(webView2, m43032, r12, mainFrameNavigationRequest2);
                                                                                            } catch (Throwable th3) {
                                                                                                th = th3;
                                                                                                try {
                                                                                                    th.printStackTrace();
                                                                                                } catch (Throwable unused18) {
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th4) {
                                                                                            th = th4;
                                                                                            z5 = true;
                                                                                        }
                                                                                    }
                                                                                    z5 = true;
                                                                                    String m430322 = d43.m4303(m445222);
                                                                                    if (this.mLightningView.isCloseParentTab()) {
                                                                                    }
                                                                                    isIgnoreHeader = this.mLightningView.isIgnoreHeader();
                                                                                    LightningView lightningView42 = this.mLightningView;
                                                                                    if (isIgnoreHeader) {
                                                                                    }
                                                                                    this.mLightningView.setCurrentUrl(str4, z4);
                                                                                    return allowWebViewNavigation(webView2, m430322, r12, mainFrameNavigationRequest2);
                                                                                }
                                                                            }
                                                                            r42 = hashMap3;
                                                                            hashMap3 = z4 ? 1 : 0;
                                                                            str4 = null;
                                                                            z4 = false;
                                                                            m445222 = d43.m4452(d43.m4452(m445222, "username"), "password");
                                                                            if (d43.m4434(m445222, "login")) {
                                                                            }
                                                                            z5 = true;
                                                                            String m4303222 = d43.m4303(m445222);
                                                                            if (this.mLightningView.isCloseParentTab()) {
                                                                            }
                                                                            isIgnoreHeader = this.mLightningView.isIgnoreHeader();
                                                                            LightningView lightningView422 = this.mLightningView;
                                                                            if (isIgnoreHeader) {
                                                                            }
                                                                            this.mLightningView.setCurrentUrl(str4, z4);
                                                                            return allowWebViewNavigation(webView2, m4303222, r12, mainFrameNavigationRequest2);
                                                                        }
                                                                        r42 = hashMap3;
                                                                        hashMap3 = z4 ? 1 : 0;
                                                                        z5 = true;
                                                                        str4 = null;
                                                                        z4 = false;
                                                                        String m43032222 = d43.m4303(m445222);
                                                                        if (this.mLightningView.isCloseParentTab()) {
                                                                        }
                                                                        isIgnoreHeader = this.mLightningView.isIgnoreHeader();
                                                                        LightningView lightningView4222 = this.mLightningView;
                                                                        if (isIgnoreHeader) {
                                                                        }
                                                                        this.mLightningView.setCurrentUrl(str4, z4);
                                                                        return allowWebViewNavigation(webView2, m43032222, r12, mainFrameNavigationRequest2);
                                                                    }
                                                                    if (!hashMap3.containsKey(LightningView.HEADER_REFERER)) {
                                                                        hashMap3.put(LightningView.HEADER_REFERER, r52);
                                                                    }
                                                                }
                                                                z3 = false;
                                                                addReferer2Cache(m445222, !z3 ? "\u0000" : (String) hashMap3.get(LightningView.HEADER_REFERER));
                                                                if (z3) {
                                                                }
                                                                ArrayList m469322 = d43.m4693(r2);
                                                                hashMap2 = new HashMap(m469322.size());
                                                                it = m469322.iterator();
                                                                r13 = r13;
                                                                while (it.hasNext()) {
                                                                }
                                                                if (d43.m4431((String) hashMap2.get("idmoldmethod"), "post")) {
                                                                }
                                                                r42 = hashMap3;
                                                                hashMap3 = z4 ? 1 : 0;
                                                                z5 = true;
                                                                str4 = null;
                                                                z4 = false;
                                                                String m430322222 = d43.m4303(m445222);
                                                                if (this.mLightningView.isCloseParentTab()) {
                                                                }
                                                                isIgnoreHeader = this.mLightningView.isIgnoreHeader();
                                                                LightningView lightningView42222 = this.mLightningView;
                                                                if (isIgnoreHeader) {
                                                                }
                                                                this.mLightningView.setCurrentUrl(str4, z4);
                                                                return allowWebViewNavigation(webView2, m430322222, r12, mainFrameNavigationRequest2);
                                                            }
                                                            try {
                                                                long currentTimeMillis = System.currentTimeMillis();
                                                                Long l = this.magnetDownloadCache.get(r2);
                                                                if ((l == null || currentTimeMillis - l.longValue() >= 2000) && this.mLightningView.getDownloadListener() != null) {
                                                                    error_code error_codeVar = new error_code();
                                                                    add_torrent_params.parse_magnet_uri(r2, error_codeVar);
                                                                    if (error_codeVar.value() == 0) {
                                                                        this.magnetDownloadCache.put(r2, Long.valueOf(currentTimeMillis));
                                                                        this.mLightningView.getDownloadListener().onMagnetDownloadStart(r2, null, "", "", "application/x-bittorrent", 0L);
                                                                    }
                                                                }
                                                            } catch (Throwable unused19) {
                                                            }
                                                        }
                                                    }
                                                }
                                                z5 = z7;
                                                return z5;
                                            }
                                            try {
                                                if (getBlockedPageControlPayload(r2, "adblockresetfilters:", z, r52, z2) != null) {
                                                    Context context3 = webView2.getContext();
                                                    d43.m4311(context3, d43.m4567(context3).f11200);
                                                }
                                            } catch (Throwable unused20) {
                                                r12 = z;
                                                r13 = 1;
                                                String m445222 = d43.m4452(r2, "idmoldmethod");
                                                hashMap3 = new HashMap(this.mLightningView.getRequestHeaders());
                                                if (map != 0) {
                                                }
                                                if (!TextUtils.isEmpty(r52)) {
                                                }
                                                z3 = false;
                                                addReferer2Cache(m445222, !z3 ? "\u0000" : (String) hashMap3.get(LightningView.HEADER_REFERER));
                                                if (z3) {
                                                }
                                                ArrayList m4693222 = d43.m4693(r2);
                                                hashMap2 = new HashMap(m4693222.size());
                                                it = m4693222.iterator();
                                                r13 = r13;
                                                while (it.hasNext()) {
                                                }
                                                if (d43.m4431((String) hashMap2.get("idmoldmethod"), "post")) {
                                                }
                                                r42 = hashMap3;
                                                hashMap3 = z4 ? 1 : 0;
                                                z5 = true;
                                                str4 = null;
                                                z4 = false;
                                                String m4303222222 = d43.m4303(m445222);
                                                if (this.mLightningView.isCloseParentTab()) {
                                                }
                                                isIgnoreHeader = this.mLightningView.isIgnoreHeader();
                                                LightningView lightningView422222 = this.mLightningView;
                                                if (isIgnoreHeader) {
                                                }
                                                this.mLightningView.setCurrentUrl(str4, z4);
                                                return allowWebViewNavigation(webView2, m4303222222, r12, mainFrameNavigationRequest2);
                                            }
                                        } else if (getBlockedPageControlPayload(r2, "adblocksettings:open", z, r52, z2) != null) {
                                            this.mActivity.startActivity(new Intent(this.mActivity, (Class<?>) AdblockerSourceManagementActivity.class));
                                        }
                                    }
                                }
                            }
                        }
                        rz0.m9009(activity, replaceFirst);
                    }
                }
            } else if (z) {
                idm.internet.download.manager.a.m10858(this.mActivity, webView2, m3516, z2);
            }
        }
        z7 = true;
        z5 = z7;
        return z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private WebResourceResponse shouldRelayWebResource(WebView webView, WebResourceRequest webResourceRequest, String str, String str2) {
        String str3;
        Throwable th;
        w52 w52Var;
        z42 z42Var;
        sr1 m7077;
        lz2 userScriptAPI = this.mLightningView.getUserScriptAPI();
        w52 w52Var2 = null;
        if (userScriptAPI == null) {
            return null;
        }
        Context context = userScriptAPI.f9252;
        LightningView lightningView = userScriptAPI.f9254;
        String uri = webResourceRequest.getUrl().toString();
        String method = webResourceRequest.getMethod();
        if (!TextUtils.isEmpty(method)) {
            String trim = method.trim();
            if (!TextUtils.isEmpty(trim)) {
                str3 = trim.toUpperCase(Locale.ROOT);
                if (str3 != null) {
                    return null;
                }
                if (!"GET".equals(str3) && !"HEAD".equals(str3)) {
                    return null;
                }
                if (webResourceRequest.isForMainFrame()) {
                    str = uri;
                }
                if (!d43.m4307(str, uri)) {
                    return null;
                }
                try {
                    z42Var = new z42();
                    z42Var.m10301(uri);
                    z42Var.m10310(str3, null);
                    z42Var.f17132 = true;
                    z42Var.f17133 = true;
                    z42Var.f17136 = 30000;
                    lz2.m7049(webResourceRequest.getRequestHeaders(), z42Var, lightningView.getUserAgentString());
                    ox0 m4567 = d43.m4567(context);
                    m7077 = lz2.m7077(context, lightningView.isIncognito(), lz2.m7086(lightningView.isIncognito() ? m4567.f11210 : m4567.f11213), m4567.f11258);
                } catch (IOException | IllegalArgumentException | IllegalStateException | SecurityException unused) {
                    w52Var = null;
                } catch (Throwable th2) {
                    th = th2;
                    d43.m4387(w52Var2);
                    throw th;
                }
                if (m7077 == null) {
                    return null;
                }
                w52Var = m7077.mo8060(z42Var.m10313()).execute();
                try {
                    try {
                        int mo8313 = w52Var.mo8313();
                        if (mo8313 < 300 || mo8313 > 399) {
                            String contentType = w52Var.getContentType();
                            return new WebResourceResponse(lz2.m7074(uri, contentType), lz2.m7073(contentType), mo8313, lz2.m7072(w52Var), lz2.m7076(w52Var), new gz2(w52Var.mo8306(), w52Var));
                        }
                    } catch (IOException | IllegalArgumentException | IllegalStateException | SecurityException unused2) {
                        d43.m4508(uri);
                        d43.m4387(w52Var);
                        return null;
                    }
                    d43.m4387(w52Var);
                    return null;
                } catch (Throwable th3) {
                    w52Var2 = w52Var;
                    th = th3;
                    d43.m4387(w52Var2);
                    throw th;
                }
            }
        }
        str3 = null;
        if (str3 != null) {
        }
    }

    private void updateUrlSkipHistoryOnPageStarted(WebView webView, String str) {
        int i2;
        if (this.urlSkipHistoryMarkers.isEmpty() && this.pendingUrlSkipHistoryMarker == null) {
            return;
        }
        try {
            WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
            if (!this.backPressed && !this.forwardPressed && (i2 = this.observedHistoryCurrentIndex) >= 0 && i2 < this.observedHistorySize - 1) {
                discardUrlSkipMarkersAfterIndex(this.urlSkipHistoryMarkers, i2);
                UrlSkipHistoryMarker urlSkipHistoryMarker = this.pendingUrlSkipHistoryMarker;
                if (urlSkipHistoryMarker != null && urlSkipHistoryMarker.sourceIndex > this.observedHistoryCurrentIndex) {
                    this.pendingUrlSkipHistoryMarker = null;
                }
            }
            if (this.pendingUrlSkipHistoryMarker != null && !TextUtils.isEmpty(str) && !TextUtils.equals(this.pendingUrlSkipHistoryMarker.sourceUrl, str)) {
                this.pendingUrlSkipHistoryMarker.targetUrl = str;
            }
            observeHistory(copyBackForwardList);
        } catch (RuntimeException unused) {
        }
    }

    /* renamed from: ۥۡ۬ۗ */
    public static /* synthetic */ void m2008() {
        lambda$openExternalAppSnackBar$34();
    }

    /* renamed from: ۦۖۚ */
    public static /* synthetic */ void m2013() {
        lambda$shouldOverrideLoading$18();
    }

    /* renamed from: ۦۗۘ */
    public static /* synthetic */ void m2029(LightningWebClient lightningWebClient, n9 n9Var, String str) {
        lightningWebClient.lambda$resolveCosmeticFiltersInfoAsync$1(n9Var, str);
    }

    /* renamed from: ۦۗۨ */
    public static /* synthetic */ void m2042() {
        lambda$shouldOverrideLoading$21();
    }

    public void applyInitialCosmeticFilters(String str) {
        EWebView webView = this.mLightningView.getWebView();
        if (webView != null) {
            applyCosmeticFilters(webView, str);
        }
    }

    public void applyTranslationSettings(WebView webView) {
        ox0 m4567 = d43.m4567(this.mLightningView.getAppActivity());
        this.mLightningView.setTranslationTargetLanguage(null);
        if (!m4567.f10928) {
            PageTranslator.stop(this.mLightningView);
        } else {
            if (ay2.m3571(webView.getUrl())) {
                return;
            }
            PageTranslator.getPageTranslationStatus(webView, new m1(this, webView, m4567, 29));
        }
    }

    public void destroy() {
        resetCosmeticFiltersInfo();
        this.pageAcceptLanguage = null;
        this.urlSkipPage = null;
        this.urlSkipHistoryMarkers.clear();
        this.pendingUrlSkipHistoryMarker = null;
        this.observedHistoryCurrentIndex = -1;
        this.observedHistorySize = 0;
        this.blockedPageControls.set(null);
        try {
            this.cosmeticFilterExecutor.shutdown();
        } catch (Throwable unused) {
        }
        try {
            this.magnetDownloadCache.clear();
            this.referers.clear();
            this.refererCache.evictAll();
        } catch (Throwable unused2) {
        }
        try {
            this.mLightningView.getUIController().hideSnackView();
        } catch (Throwable unused3) {
        }
        try {
            this.javascriptOneShotData.clear();
        } catch (Throwable unused4) {
        }
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        if (this.mLightningView.getWebView() == webView) {
            super.doUpdateVisitedHistory(webView, str, z);
            if (z || webView == null) {
                return;
            }
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                this.mLightningView.onVisitedHistoryChangedForPasswordManager(webView, str);
                String replace = str.replace("\\", "\\\\").replace("'", "\\'");
                rz0.m8940(webView, ("if(typeof window._triggerUrlChange==='function'){window._triggerUrlChange('" + replace + "');}") + "if(typeof window._idmNotifySpaPageUrlChanged==='function'){window._idmNotifySpaPageUrlChanged('" + replace + "');}", null);
            } catch (Throwable unused) {
            }
        }
    }

    public Map<String, String> getAdditionalHeaders(String str) {
        return copyHeadersWithMozAcceptLanguage(this.urlHeadersCache.get(str), this.pageAcceptLanguage);
    }

    public Map<String, String> getAdditionalHeaders(String str, Map<String, String> map) {
        return copyHeadersWithMozAcceptLanguage(this.urlHeadersCache.get(str), map, this.pageAcceptLanguage);
    }

    public StringPair getCosmeticFiltersInfo(String str) {
        StringPair stringPair;
        try {
            long completedCosmeticEngineLoadVersion = this.mAdBlock.getCompletedCosmeticEngineLoadVersion();
            synchronized (this.cosmeticFilterLock) {
                if (isCosmeticFiltersInfoCachedLocked(str, completedCosmeticEngineLoadVersion)) {
                    stringPair = this.cosmeticFiltersInfo;
                    synchronized (this.cosmeticFilterLock) {
                        if (-1 == this.cosmeticFiltersInfoGeneration && TextUtils.equals(this.cosmeticFiltersInfoPendingUrl, str)) {
                            this.cosmeticFiltersInfoPendingUrl = null;
                        }
                    }
                } else {
                    if (completedCosmeticEngineLoadVersion < 0) {
                        synchronized (this.cosmeticFilterLock) {
                            if (-1 == this.cosmeticFiltersInfoGeneration && TextUtils.equals(this.cosmeticFiltersInfoPendingUrl, str)) {
                                this.cosmeticFiltersInfoPendingUrl = null;
                            }
                        }
                        return null;
                    }
                    long j = this.cosmeticFiltersInfoGeneration;
                    this.cosmeticFiltersInfoPendingUrl = str;
                    StringPair m8981 = rz0.m8981(this.mAdBlock, str, this.mLightningView.getId(), CSS_INJECT_TAG_NAME);
                    boolean isCosmeticEngineLoadVersionCurrent = this.mAdBlock.isCosmeticEngineLoadVersionCurrent(completedCosmeticEngineLoadVersion);
                    Object obj = this.cosmeticFilterLock;
                    if (!isCosmeticEngineLoadVersionCurrent) {
                        synchronized (obj) {
                            if (j == this.cosmeticFiltersInfoGeneration && TextUtils.equals(this.cosmeticFiltersInfoPendingUrl, str)) {
                                this.cosmeticFiltersInfoPendingUrl = null;
                            }
                        }
                        return null;
                    }
                    synchronized (obj) {
                        if (j == this.cosmeticFiltersInfoGeneration) {
                            this.cosmeticFiltersInfo = m8981;
                            this.cosmeticFiltersInfoUrl = m8981 != null ? str : null;
                            this.cosmeticFiltersInfoEngineVersion = completedCosmeticEngineLoadVersion;
                            synchronized (this.cosmeticFilterLock) {
                                if (j == this.cosmeticFiltersInfoGeneration && TextUtils.equals(this.cosmeticFiltersInfoPendingUrl, str)) {
                                    this.cosmeticFiltersInfoPendingUrl = null;
                                }
                            }
                            return m8981;
                        }
                        stringPair = isCosmeticFiltersInfoCachedLocked(str, completedCosmeticEngineLoadVersion) ? this.cosmeticFiltersInfo : null;
                        synchronized (this.cosmeticFilterLock) {
                            if (j == this.cosmeticFiltersInfoGeneration && TextUtils.equals(this.cosmeticFiltersInfoPendingUrl, str)) {
                                this.cosmeticFiltersInfoPendingUrl = null;
                            }
                        }
                    }
                }
                return stringPair;
            }
        } catch (Exception unused) {
            synchronized (this.cosmeticFilterLock) {
                if (-1 == this.cosmeticFiltersInfoGeneration && TextUtils.equals(this.cosmeticFiltersInfoPendingUrl, str)) {
                    this.cosmeticFiltersInfoPendingUrl = null;
                }
                return null;
            }
        } catch (Throwable th) {
            synchronized (this.cosmeticFilterLock) {
                if (-1 == this.cosmeticFiltersInfoGeneration && TextUtils.equals(this.cosmeticFiltersInfoPendingUrl, str)) {
                    this.cosmeticFiltersInfoPendingUrl = null;
                }
                throw th;
            }
        }
    }

    public int getHistoryNavigationOffset(WebView webView, int i2) {
        if (this.urlSkipHistoryMarkers.isEmpty()) {
            return i2;
        }
        try {
            WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
            observeHistory(copyBackForwardList);
            int resolveUrlSkipHistoryOffset = resolveUrlSkipHistoryOffset(this.urlSkipHistoryMarkers, copyHistoryUrls(copyBackForwardList), copyBackForwardList.getCurrentIndex(), i2);
            if (resolveUrlSkipHistoryOffset != 0) {
                if (!webView.canGoBackOrForward(resolveUrlSkipHistoryOffset)) {
                    return i2;
                }
            }
            return resolveUrlSkipHistoryOffset;
        } catch (RuntimeException unused) {
            return i2;
        }
    }

    public boolean getJavascriptBooleanData(String str) {
        Boolean bool;
        try {
            if (!TextUtils.isEmpty(str) && (bool = this.javascriptOneShotData.get(str)) != null) {
                if (bool.booleanValue()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public String getRefererFromCache(String str) {
        String str2;
        try {
            str2 = this.refererCache.get(str);
        } catch (Throwable unused) {
        }
        if ("\u0000".equals(str2)) {
            return null;
        }
        return str2;
    }

    public SslState getSslState() {
        return rz0.m8952(getWebViewUrl(false), this.sslState);
    }

    public WClient getWClient() {
        return this.mWClient;
    }

    public String getWebViewUrl(boolean z) {
        if (!TextUtils.isEmpty(this.mWebViewUrl)) {
            return this.mWebViewUrl;
        }
        LightningView lightningView = this.mLightningView;
        boolean isEmpty = TextUtils.isEmpty(z ? lightningView.getCurrentUrlForReferer() : lightningView.getCurrentUrl());
        LightningView lightningView2 = this.mLightningView;
        return isEmpty ? lightningView2.getUrl() : z ? lightningView2.getCurrentUrlForReferer() : lightningView2.getCurrentUrl();
    }

    public boolean hasCloudFlareError(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return cloudflareErrorDomain.contains(d43.m4508(str));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public boolean isBackPressed() {
        return this.backPressed;
    }

    public boolean isForwardPressed() {
        return this.forwardPressed;
    }

    public boolean isRefererSuppressed(String str) {
        try {
            return "\u0000".equals(this.refererCache.get(str));
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean isReloaded() {
        return this.reloaded;
    }

    public boolean isTempDisableCaptureMediaForNonGetRequests() {
        if (this.tempDisableCaptureMediaForNonGetRequestsTime.get() <= 0) {
            return false;
        }
        if (System.currentTimeMillis() - this.tempDisableCaptureMediaForNonGetRequestsTime.get() < 22000) {
            return true;
        }
        this.tempDisableCaptureMediaForNonGetRequestsTime.set(0L);
        return false;
    }

    public boolean loadUrl(WebView webView, String str, Map<String, String> map) {
        if ((this.backPressed || this.forwardPressed) && !ay2.m3571(str)) {
            setUserAgentAndWebViewSettingsBasedOnSiteSettings(webView, str);
            return false;
        }
        if (webView instanceof EWebView) {
            ((EWebView) webView).loadUrlButKeepScrollPosition(str, map);
        } else {
            setUserAgentAndWebViewSettingsBasedOnSiteSettings(webView, str);
            webView.loadUrl(str, map);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(this.mActivity.getString(R.string.title_form_resubmission));
        ei1Var.content(this.mActivity.getString(R.string.message_form_resubmission)).cancelable(false).positiveText(this.mActivity.getString(R.string.action_yes)).negativeText(this.mActivity.getString(R.string.action_no)).onPositive(new l91(message2, 0)).onNegative(new hu0(8, this, message));
        ei1Var.show();
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        loadResource(webView, str, null, false);
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        if (this.mLightningView.getWebView() == webView) {
            applyCosmeticFilters(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        LightningViewTitle titleInfo;
        String string;
        if (this.mLightningView.getWebView() == webView) {
            finishPendingUrlSkipHistoryMarker(webView, str);
            applyCosmeticFilters(webView, str);
            this.pageInLoading.set(false);
            resetBackForwardReloadFlag();
            if (!"about:blank".equals(str)) {
                this.mLightningView.setNewTabUrl(null);
            }
            String url = webView.getUrl();
            String m4508 = d43.m4508(url);
            if (!this.mLightningView.isDocumentStartUserscriptPipelineInstalled()) {
                try {
                    lz2 userScriptAPI = this.mLightningView.getUserScriptAPI();
                    if (userScriptAPI != null) {
                        synchronized (userScriptAPI.f9238) {
                            dz2 dz2Var = userScriptAPI.f9263;
                            if (dz2Var == null) {
                                dz2Var = userScriptAPI.f9267;
                            }
                            if (dz2Var != null && dz2Var.f4747) {
                                userScriptAPI.m7109(dz2Var, true);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            try {
                this.mWebViewUrl = null;
                this.usedSavedCredentials = false;
                this.usedSavedCredentialsProxy = false;
                if (!this.mLightningView.isStaticDocumentStartScriptsInstalled()) {
                    rz0.m8940(webView, LightningDocumentStartJavaScript.TEXT_SELECTION_OVERRIDE, null);
                }
                if (m4508 == null || (!m4508.equals("drive.google.com") && !m4508.endsWith(".drive.google.com"))) {
                    String m4492 = d43.m4492();
                    if (!TextUtils.isEmpty(m4492)) {
                        rz0.m8940(webView, m4492, null);
                    }
                }
                if (m4508.equals("kissanime.ru")) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("(function() {\t\t\t\t\t\n\tvar forms = document.getElementsByTagName('form');\n\tfor(var i = 0; i < forms.length; i++) {\n\t\tvar form = forms[i];\n\t\tif(form.getAttribute('");
                    String m7603 = d43.m4566(this.mLightningView.getAppActivity()).m7603("kissanime_challenge_form_key", "");
                    if (m7603 != null) {
                        m7603 = m7603.trim();
                    }
                    if (d43.m4749(m7603)) {
                        m7603 = "id";
                    }
                    sb.append(m7603);
                    sb.append("').toLowerCase() !== \"");
                    String m76032 = d43.m4566(this.mLightningView.getAppActivity()).m7603("kissanime_challenge_form_key_value", "");
                    if (m76032 != null) {
                        m76032 = m76032.trim().toLowerCase(Locale.ROOT);
                    }
                    if (d43.m4749(m76032)) {
                        m76032 = "challenge-form";
                    }
                    sb.append(m76032);
                    sb.append("\" && form.querySelector('input[name=idmoldmethod]') === null) {\n\t\t\tvar input = document.createElement(\"input\");\n\t\t\tinput.setAttribute(\"type\", \"hidden\");\n\t\t\tinput.setAttribute(\"name\", \"idmoldmethod\");\n\t\t\tinput.setAttribute(\"value\", form.getAttribute('method'));\n\t\t\tform.appendChild(input);\n\t\t\tform.setAttribute('method','get');\n\t\t}\n\t}\n})();");
                    rz0.m8940(webView, sb.toString(), null);
                }
            } catch (Throwable unused2) {
            }
            if (!this.mLightningView.isStaticDocumentStartScriptsInstalled()) {
                injectPopupOverrideScript(webView);
                rz0.m8940(webView, LightningDocumentStartJavaScript.RESOURCE_TYPE_HINTS, null);
            }
            try {
                if (!d43.m4567(this.mLightningView.getAppActivity()).m7845(url, true, null) || ay2.m3571(url) || d43.m4490(null, url) || d43.m4213(url, null) || d43.m4742(url)) {
                    setTempDisableCaptureMediaForNonGetRequests(false);
                } else {
                    rz0.m8940(webView, "(function() { window.JSInterface.getVideos('" + url + "', window.location.href, document.title, document.documentElement.outerHTML); })();", null);
                }
            } catch (Exception unused3) {
            }
            try {
                if (webView.getTitle() == null || webView.getTitle().isEmpty()) {
                    titleInfo = this.mLightningView.getTitleInfo();
                    string = this.mActivity.getString(R.string.untitled);
                } else {
                    titleInfo = this.mLightningView.getTitleInfo();
                    string = webView.getTitle();
                }
                titleInfo.setTitle(string);
                if (webView.isShown()) {
                    if (!isMailOrIntentNoAction(url, webView)) {
                        this.mUIController.updateUrl(url, true);
                    }
                    this.mUIController.setNavigationButtonState(this.mLightningView);
                    webView.postInvalidate();
                }
                if (this.mLightningView.getInvertePage()) {
                    webView.evaluateJavascript("javascript:(function(){var e='img {-webkit-filter: invert(100%);'+'-moz-filter: invert(100%);'+'-o-filter: invert(100%);'+'-ms-filter: invert(100%); }',t=document.getElementsByTagName('head')[0],n=document.createElement('style');if(!window.counter){window.counter=1}else{window.counter++;if(window.counter%2==0){var e='html {-webkit-filter: invert(0%); -moz-filter: invert(0%); -o-filter: invert(0%); -ms-filter: invert(0%); }'}}n.type='text/css';if(n.styleSheet){n.styleSheet.cssText=e}else{n.appendChild(document.createTextNode(e))}t.appendChild(n)})();", null);
                }
            } catch (Exception unused4) {
            }
            this.mLightningView.setRefreshing(false);
            if (!this.mLightningView.isIncognito() && !TextUtils.isEmpty(url)) {
                ((fd1) p7.m8078().f11549).m5366(webView.getContext(), this.mLightningView.getId(), url, this.mLightningView.getTitle(), this.mLightningView.isDesktopMode(null, false), this.mLightningView.getOrderId());
            }
            this.mLightningView.markPageLoadedTime(url);
            this.mUIController.tabChanged(this.mLightningView, false);
            runPageTranslationDecisionOnce(webView, url);
            try {
                this.mLightningView.onPageFinished(webView, str);
            } catch (Exception unused5) {
            }
            try {
                this.mUIController.onPageFinished(this.mLightningView, "DOC");
            } catch (Throwable unused6) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0127 A[Catch: all -> 0x0130, TRY_LEAVE, TryCatch #0 {all -> 0x0130, blocks: (B:64:0x0123, B:66:0x0127), top: B:63:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0162  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        String str2;
        WClient wClient;
        String m4426;
        if (this.mLightningView.getWebView() == webView) {
            this.pageInLoading.set(true);
            this.translatePromptGeneration++;
            this.mLightningView.resetTranslationState();
            this.mUIController.onTranslationPageChanged(this.mLightningView);
            updateUrlSkipHistoryOnPageStarted(webView, str);
            this.mLightningView.onPageStartedGreedy(webView, str, false);
            if (this.urlSkipPage != null && !d43.m4204(this.urlSkipPage, str)) {
                this.urlSkipPage = null;
            }
            BlockedPageControls blockedPageControls = this.blockedPageControls.get();
            if (blockedPageControls != null && !d43.m4204(blockedPageControls.blockedUrl, str)) {
                AtomicReference<BlockedPageControls> atomicReference = this.blockedPageControls;
                while (!atomicReference.compareAndSet(blockedPageControls, null) && atomicReference.get() == blockedPageControls) {
                }
            }
            try {
                rz0.m8940(webView, "if(typeof window._idmCancelSpaPageFinished==='function'){window._idmCancelSpaPageFinished();}", null);
                processPageStartCallback();
                resetCosmeticFiltersInfoForStartedUrl(str);
                this.mLightningView.onPageStartedNormal(str);
                this.mLightningView.clearResourceListLast();
                this.mLightningView.resetHitResult();
                if (this.backPressed || this.forwardPressed) {
                    setWebViewSettingsOnBackOrForwardPress(webView, str);
                }
                if (!d43.m4273(this.urlWithSslError, str)) {
                    this.sslState = URLUtil.isHttpsUrl(str) ? new SslState(SslState.Type.VALID) : new SslState(SslState.Type.NONE);
                }
                this.mUIController.updateSSlState(this.mLightningView);
                m4426 = d43.m4426(str);
            } catch (Exception unused) {
            }
            try {
                if (webView instanceof EWebView) {
                    ((EWebView) webView).onPageNavigationStarted(m4426);
                }
                this.mLightningView.setCurrentUrl(m4426, true);
                this.mWebViewUrl = m4426;
                try {
                    this.magnetDownloadCache.clear();
                } catch (Exception unused2) {
                }
                try {
                    this.referers.clear();
                } catch (Exception unused3) {
                }
                try {
                    this.urlHeadersCache.clear();
                } catch (Throwable unused4) {
                }
                try {
                    this.javascriptOneShotData.clear();
                } catch (Throwable unused5) {
                }
            } catch (Exception unused6) {
                str = m4426;
                str2 = str;
                this.lastPageStarted = str2;
                try {
                    this.mLightningView.getJsInterface().pageStarted();
                } catch (Throwable unused7) {
                }
                try {
                    wClient = this.mWClient;
                    if (wClient != null) {
                    }
                } catch (Throwable unused8) {
                }
                this.mUIController.onPageStarted(this.mLightningView, false);
                this.mLightningView.setupJavascriptListeners(webView, str2);
                this.mLightningView.getTitleInfo().setFavicon(null);
                if (!this.mLightningView.isShown()) {
                }
                this.mUIController.updateUrl(str2, false);
                if (!this.mLightningView.isIncognito()) {
                }
                this.mUIController.tabChanged(this.mLightningView, false);
            }
            if (d43.f4106.get() && m4426.toLowerCase(Locale.ROOT).startsWith("magnet:?")) {
                if (this.mLightningView.getDownloadListener() != null) {
                    error_code error_codeVar = new error_code();
                    add_torrent_params.parse_magnet_uri(m4426, error_codeVar);
                    if (error_codeVar.value() == 0) {
                        this.mLightningView.getDownloadListener().onMagnetDownloadStart(m4426, null, "", "", "application/x-bittorrent", 0L);
                    }
                }
                this.mLightningView.stopLoading();
                return;
            }
            str2 = m4426;
            this.lastPageStarted = str2;
            this.mLightningView.getJsInterface().pageStarted();
            wClient = this.mWClient;
            if (wClient != null) {
                wClient.onPageLoadStart(webView, str2, this.mLightningView.getId(), false);
            }
            this.mUIController.onPageStarted(this.mLightningView, false);
            this.mLightningView.setupJavascriptListeners(webView, str2);
            this.mLightningView.getTitleInfo().setFavicon(null);
            if (!this.mLightningView.isShown() || this.mLightningView.isCurrentTab()) {
                this.mUIController.updateUrl(str2, false);
            }
            if (!this.mLightningView.isIncognito()) {
                ((fd1) p7.m8078().f11549).m5366(webView.getContext(), this.mLightningView.getId(), str2, this.mLightningView.getTitle(), this.mLightningView.isDesktopMode(null, false), this.mLightningView.getOrderId());
            }
            this.mUIController.tabChanged(this.mLightningView, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i2, String str, String str2) {
        try {
            if (isNetworkConnectionError(i2) && str2 != null && str2.equals(webView.getUrl())) {
                injectNetworkErrorMessage(webView, str2);
            }
        } catch (Throwable unused) {
        }
        super.onReceivedError(webView, i2, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (webResourceError != null) {
            try {
                if (webResourceRequest.getUrl() == null || !isNetworkConnectionError(webResourceError.getErrorCode())) {
                    return;
                }
                String uri = webResourceRequest.getUrl().toString();
                if (uri.equals(webView.getUrl())) {
                    injectNetworkErrorMessage(webView, uri);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(3:2|3|4)|(11:6|(2:14|(2:18|19))|42|22|23|24|(2:32|33)|35|(1:37)(1:40)|38|39)(11:43|(2:45|(2:47|(1:49)))|42|22|23|24|(5:26|28|30|32|33)|35|(0)(0)|38|39)|21|22|23|24|(0)|35|(0)(0)|38|39) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0060, code lost:
    
        if (r1.f7483.equals(r11) != false) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071 A[Catch: Exception -> 0x0099, TryCatch #0 {Exception -> 0x0099, blocks: (B:24:0x006d, B:26:0x0071, B:28:0x0077, B:30:0x0081, B:32:0x008b), top: B:23:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f5  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        boolean z;
        Credential m4478;
        boolean z2;
        LightningView lightningView;
        j01 m4596;
        try {
            z2 = this.usedSavedCredentialsProxy;
            lightningView = this.mLightningView;
        } catch (Exception unused) {
        }
        if (z2) {
            if (d43.m4567(lightningView.getAppActivity()).f11258) {
                j01 m45962 = d43.m4596();
                if (m45962 != null) {
                    if (m45962.m6181()) {
                    }
                }
            }
            z = false;
            String m4508 = d43.m4508(webView.getUrl());
            if (!this.usedSavedCredentials) {
                this.usedSavedCredentials = true;
                httpAuthHandler.proceed(m4478.getUsername(), m4478.getPassword());
                return;
            }
            ei1 ei1Var = new ei1(this.mActivity);
            View inflate = this.mActivity.getLayoutInflater().inflate(R.layout.dialog_auth, (ViewGroup) null);
            MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.username);
            MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.password);
            CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.savepassword);
            CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.use4Subdomain);
            materialEditText.setSingleLine();
            materialEditText2.setInputType(128);
            materialEditText2.setSingleLine();
            materialEditText2.setTransformationMethod(new PasswordTransformationMethod());
            Activity activity = this.mActivity;
            ei1Var.title(z ? activity.getString(R.string.login_proxy_server) : activity.getString(R.string.sign_into_x, m4508));
            ei1Var.customView(inflate, false);
            ei1Var.cancelable(false).positiveText(this.mActivity.getString(R.string.title_sign_in)).negativeText(this.mActivity.getString(R.string.action_cancel)).onPositive(new ti(materialEditText, materialEditText2, checkBox, m4508, checkBox2, httpAuthHandler)).onNegative(new z80(httpAuthHandler, 24));
            ei1Var.show();
        }
        if (d43.m4567(lightningView.getAppActivity()).f11258 && (m4596 = d43.m4596()) != null && m4596.m6181() && m4596.f7483.equals(str)) {
            if (!d43.m4749(m4596.f7480) && !d43.m4749(m4596.f7481)) {
                this.usedSavedCredentialsProxy = true;
                httpAuthHandler.proceed(m4596.f7480, m4596.f7481);
                return;
            }
        }
        z = false;
        String m45082 = d43.m4508(webView.getUrl());
        if (!this.usedSavedCredentials && (m4478 = d43.m4478(m45082)) != null && !d43.m4749(m4478.getUsername()) && !d43.m4749(m4478.getPassword())) {
            this.usedSavedCredentials = true;
            httpAuthHandler.proceed(m4478.getUsername(), m4478.getPassword());
            return;
        }
        ei1 ei1Var2 = new ei1(this.mActivity);
        View inflate2 = this.mActivity.getLayoutInflater().inflate(R.layout.dialog_auth, (ViewGroup) null);
        MaterialEditText materialEditText3 = (MaterialEditText) inflate2.findViewById(R.id.username);
        MaterialEditText materialEditText22 = (MaterialEditText) inflate2.findViewById(R.id.password);
        CheckBox checkBox3 = (CheckBox) inflate2.findViewById(R.id.savepassword);
        CheckBox checkBox22 = (CheckBox) inflate2.findViewById(R.id.use4Subdomain);
        materialEditText3.setSingleLine();
        materialEditText22.setInputType(128);
        materialEditText22.setSingleLine();
        materialEditText22.setTransformationMethod(new PasswordTransformationMethod());
        Activity activity2 = this.mActivity;
        ei1Var2.title(z ? activity2.getString(R.string.login_proxy_server) : activity2.getString(R.string.sign_into_x, m45082));
        ei1Var2.customView(inflate2, false);
        ei1Var2.cancelable(false).positiveText(this.mActivity.getString(R.string.title_sign_in)).negativeText(this.mActivity.getString(R.string.action_cancel)).onPositive(new ti(materialEditText3, materialEditText22, checkBox3, m45082, checkBox22, httpAuthHandler)).onNegative(new z80(httpAuthHandler, 24));
        ei1Var2.show();
        z = true;
        String m450822 = d43.m4508(webView.getUrl());
        if (!this.usedSavedCredentials) {
        }
        ei1 ei1Var22 = new ei1(this.mActivity);
        View inflate22 = this.mActivity.getLayoutInflater().inflate(R.layout.dialog_auth, (ViewGroup) null);
        MaterialEditText materialEditText32 = (MaterialEditText) inflate22.findViewById(R.id.username);
        MaterialEditText materialEditText222 = (MaterialEditText) inflate22.findViewById(R.id.password);
        CheckBox checkBox32 = (CheckBox) inflate22.findViewById(R.id.savepassword);
        CheckBox checkBox222 = (CheckBox) inflate22.findViewById(R.id.use4Subdomain);
        materialEditText32.setSingleLine();
        materialEditText222.setInputType(128);
        materialEditText222.setSingleLine();
        materialEditText222.setTransformationMethod(new PasswordTransformationMethod());
        Activity activity22 = this.mActivity;
        ei1Var22.title(z ? activity22.getString(R.string.login_proxy_server) : activity22.getString(R.string.sign_into_x, m450822));
        ei1Var22.customView(inflate22, false);
        ei1Var22.cancelable(false).positiveText(this.mActivity.getString(R.string.title_sign_in)).negativeText(this.mActivity.getString(R.string.action_cancel)).onPositive(new ti(materialEditText32, materialEditText222, checkBox32, m450822, checkBox222, httpAuthHandler)).onNegative(new z80(httpAuthHandler, 24));
        ei1Var22.show();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        try {
            if ("GET".equalsIgnoreCase(webResourceRequest.getMethod())) {
                String url = webView.getUrl();
                String uri = webResourceRequest.getUrl().toString();
                int statusCode = webResourceResponse.getStatusCode();
                boolean isCloudFlareServerError = isCloudFlareServerError(webResourceResponse);
                boolean isForMainFrame = webResourceRequest.isForMainFrame();
                if (isCloudFlareServerError && (this.pageInLoading.get() || isForMainFrame)) {
                    addCloudFlareErrorDomain(url);
                    addCloudFlareErrorDomain(uri);
                }
                if (statusCode >= 400 && statusCode < 600 && isForMainFrame && !isCloudFlareServerError) {
                    loadResource(webView, uri, uri, true);
                    return;
                } else if (statusCode == 403 && isForMainFrame) {
                    injectTelegramMessage(webView, uri);
                }
            }
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        boolean z;
        Integer num;
        if (this.mLightningView.getWebView() == webView) {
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
            this.mUIController.updateSSlState(this.mLightningView);
            ox0 m4567 = d43.m4567(webView.getContext());
            String str = this.urlWithSslError;
            m4567.getClass();
            WebsiteSettingsInfo m4679 = d43.m4679(str, true);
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
                        if (intValue != 1) {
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
                                sb.append(this.mActivity.getString(num2.intValue()));
                                sb.append('\n');
                            }
                            ei1 title = new ei1(this.mActivity).title(this.mActivity.getString(R.string.title_warning));
                            title.titleRightIcon(d43.m4716(this.mActivity) ? R.drawable.ic_action_settings_small_dark : R.drawable.ic_action_settings_small_light, new j91(this, 0));
                            title.content(this.mActivity.getString(R.string.message_insecure_connection, sb.toString())).cancelable(false).positiveText(this.mActivity.getString(R.string.action_yes)).negativeText(this.mActivity.getString(R.string.action_no)).items(this.mActivity.getString(R.string.remember_my_choice_for_this_website)).itemsCallbackMultiChoice(new Integer[]{0}, new jw0(27)).onPositive(new j91(this, 1)).onNegative(new j91(this, 2));
                            title.show();
                            return;
                        }
                    }
                }
                sslErrorHandler.proceed();
                return;
            }
            z = m4567.f11266;
            if (!z) {
            }
            sslErrorHandler.proceed();
            return;
        }
        sslErrorHandler.cancel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object, android.content.DialogInterface$OnDismissListener] */
    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        EWebView webView2 = this.mLightningView.getWebView();
        if (webView2 == null) {
            return false;
        }
        if (webView2 != webView) {
            this.mLightningView.destroyRendererWebView(webView);
        } else {
            String currentOrPreviousUrl = webView2.getCurrentOrPreviousUrl();
            if (TextUtils.isEmpty(currentOrPreviousUrl) || "about:blank".equals(currentOrPreviousUrl)) {
                currentOrPreviousUrl = d43.m4429(this.mWebViewUrl);
            }
            boolean isLazyLoad = this.mLightningView.isLazyLoad();
            String title = this.mLightningView.getTitle();
            HashMap hashMap = new HashMap(webView2.getScrollPositions());
            this.mLightningView.destroyRendererWebView(webView);
            if (!renderProcessGoneDetail.didCrash()) {
                if (TextUtils.isEmpty(currentOrPreviousUrl) || "about:blank".equals(currentOrPreviousUrl)) {
                    currentOrPreviousUrl = (String) ((ConcurrentHashMap) ((fd1) p7.m8078().f11549).f5531).get(Integer.valueOf(this.mLightningView.getId()));
                }
                if (!isLazyLoad && TextUtils.isEmpty(currentOrPreviousUrl)) {
                    try {
                        if (this.mLightningView.isIncognito()) {
                            this.mLightningView.getId();
                        } else {
                            this.mLightningView.getId();
                        }
                    } catch (Throwable unused) {
                    }
                    this.mLightningView.deleteTab();
                } else if (this.rendererRecoveryRetryTracker.tryAcquire(currentOrPreviousUrl)) {
                    if (!isLazyLoad) {
                        this.mLightningView.setLazyLoadBundleOnRecovery(currentOrPreviousUrl, title);
                    }
                    this.mLightningView.reinitWebViewOnCrash(new EWebView(this.mLightningView.getAppActivity(), this.mLightningView.isDocumentStartScriptSupported()).setScrollPositions(hashMap), currentOrPreviousUrl);
                    try {
                        if (this.mLightningView.isIncognito()) {
                            this.mLightningView.getId();
                            "Killed but recovered".concat(isLazyLoad ? " (Lazy)" : "");
                        } else {
                            this.mLightningView.getId();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            try {
                if (this.mLightningView.isIncognito()) {
                    this.mLightningView.getId();
                } else {
                    this.mLightningView.getId();
                }
            } catch (Throwable unused3) {
            }
            if (isCrashDialogShowing.compareAndSet(false, true)) {
                try {
                    ei1 dismissListener = new ei1(this.mLightningView.getAppActivity()).title(R.string.title_error).autoDismiss(false).cancelable(false).content(getCrashDialogContent(currentOrPreviousUrl)).positiveText(R.string.action_ok).neutralText(R.string.remove_saved_tabs).onNeutral(new j91(this, 3)).onPositive(new j91(this, 4)).dismissListener(new Object());
                    if (!this.mLightningView.isIncognito()) {
                        dismissListener.items(this.mActivity.getString(R.string.remove_crashed_tab_from_saved_tabs)).itemsCallbackMultiChoice(null, new jw0(28));
                    }
                    dismissListener.show().f9659.setTextSize(2, 14.0f);
                } catch (Exception unused4) {
                    isCrashDialogShowing.set(false);
                }
            }
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f2) {
        if (!webView.isShown() || !d43.m4567(this.mLightningView.getAppActivity()).f11228 || this.mIsRunning.get() || Math.abs(100.0f - ((100.0f / this.mZoomScale) * f2)) <= 2.5f || this.mIsRunning.get()) {
            return;
        }
        this.mIsRunning.set(webView.postDelayed(new k91(this, f2, webView), 100L));
    }

    public StringPair peekCosmeticFiltersInfo(String str) {
        StringPair stringPair;
        long completedCosmeticEngineLoadVersion = this.mAdBlock.getCompletedCosmeticEngineLoadVersion();
        synchronized (this.cosmeticFilterLock) {
            stringPair = isCosmeticFiltersInfoCachedLocked(str, completedCosmeticEngineLoadVersion) ? this.cosmeticFiltersInfo : null;
        }
        return stringPair;
    }

    public void resetBackForwardReloadFlag() {
        this.reloaded = false;
        this.backPressed = false;
        this.forwardPressed = false;
    }

    public void resetCosmeticFiltersInfo() {
        synchronized (this.cosmeticFilterLock) {
            this.cosmeticFiltersInfoGeneration++;
            this.cosmeticFiltersInfo = null;
            this.cosmeticFiltersInfoUrl = null;
            this.cosmeticFiltersInfoPendingUrl = null;
        }
    }

    public void resetCosmeticFiltersInfoForStartedUrl(String str) {
        long completedCosmeticEngineLoadVersion = this.mAdBlock.getCompletedCosmeticEngineLoadVersion();
        synchronized (this.cosmeticFilterLock) {
            if (!isCosmeticFiltersInfoCachedLocked(str, completedCosmeticEngineLoadVersion) && (str == null || !str.equals(this.cosmeticFiltersInfoPendingUrl))) {
                this.cosmeticFiltersInfoGeneration++;
                this.cosmeticFiltersInfo = null;
                this.cosmeticFiltersInfoUrl = null;
                this.cosmeticFiltersInfoPendingUrl = null;
            }
        }
    }

    public void resolveCosmeticFiltersInfoAsync(String str, n9 n9Var) {
        try {
            this.cosmeticFilterExecutor.execute(new z81(this, n9Var, str, 1));
        } catch (RuntimeException unused) {
            n9Var.mo1159(null);
        }
    }

    public void retryInitialCosmeticFilters() {
        EWebView webView = this.mLightningView.getWebView();
        if (webView != null) {
            applyCosmeticFilters(webView, webView.getUrl());
        }
    }

    public void setBackPressed(EWebView eWebView, boolean z) {
        this.backPressed = z;
        try {
            String previousUrl = eWebView.getPreviousUrl();
            if (TextUtils.isEmpty(previousUrl)) {
                return;
            }
            setWebViewSettingsOnBackOrForwardPress(eWebView, previousUrl);
        } catch (Throwable unused) {
        }
    }

    public void setDesktopUserAgentAndWebViewSettingsBasedOnSiteSettings(WebView webView, String str) {
        String userAgentString = webView.getSettings().getUserAgentString();
        String m4525 = d43.m4525(this.mLightningView.getAppActivity());
        if (m4525 != null && (userAgentString == null || !userAgentString.equals(m4525))) {
            this.mLightningView.setWebViewUserAgentString(webView.getSettings(), str, m4525, false);
        }
        LightningView lightningView = this.mLightningView;
        lightningView.isIncognito();
        rz0.m9076(lightningView, str, false);
    }

    public void setForwardPressed(EWebView eWebView, boolean z) {
        this.forwardPressed = z;
        try {
            String nextUrl = eWebView.getNextUrl();
            if (TextUtils.isEmpty(nextUrl)) {
                return;
            }
            setWebViewSettingsOnBackOrForwardPress(eWebView, nextUrl);
        } catch (Throwable unused) {
        }
    }

    public void setJavascriptBooleanData(String str, boolean z) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.javascriptOneShotData.put(str, Boolean.valueOf(z));
        } catch (Throwable unused) {
        }
    }

    public void setMobileUserAgentAndWebViewSettingsBasedOnSiteSettings(WebView webView, String str) {
        String userAgentString = webView.getSettings().getUserAgentString();
        String m4573 = d43.m4573(this.mLightningView.getAppActivity());
        String defaultUserAgent = this.mLightningView.getDefaultUserAgent();
        if (m4573 != null && (userAgentString == null || (!userAgentString.equals(defaultUserAgent) && !userAgentString.equals(m4573)))) {
            this.mLightningView.setWebViewUserAgentString(webView.getSettings(), str, m4573, false);
        }
        LightningView lightningView = this.mLightningView;
        lightningView.isIncognito();
        rz0.m9076(lightningView, str, false);
    }

    public void setPageAcceptLanguage(String str) {
        String str2;
        HashMap hashMap = d43.O;
        if (!TextUtils.isEmpty(str) && str.length() <= 1024) {
            c43 c43Var = new c43();
            int i2 = 0;
            loop0: while (i2 <= str.length()) {
                int indexOf = str.indexOf(44, i2);
                if (indexOf < 0) {
                    indexOf = str.length();
                }
                while (i2 < indexOf && Character.isWhitespace(str.charAt(i2))) {
                    i2++;
                }
                int i3 = indexOf;
                while (i3 > i2) {
                    int i4 = i3 - 1;
                    if (!Character.isWhitespace(str.charAt(i4))) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                String substring = str.substring(i2, i3);
                if (!TextUtils.isEmpty(substring)) {
                    for (int i5 = 0; i5 < substring.length(); i5++) {
                        char charAt = substring.charAt(i5);
                        if ((charAt >= 'a' && charAt <= 'z') || ((charAt >= 'A' && charAt <= 'Z') || ((charAt >= '0' && charAt <= '9') || charAt == '-' || charAt == '*'))) {
                        }
                    }
                    c43Var.m3913(substring);
                    if (indexOf == str.length()) {
                        break;
                    } else {
                        i2 = indexOf + 1;
                    }
                }
            }
            String str3 = (String) c43Var.f3557;
            if (str3 != null) {
                c43Var.m3912(str3);
                c43Var.f3557 = null;
            }
            str2 = ((StringBuilder) c43Var.f3555).toString();
            this.pageAcceptLanguage = str2;
        }
        str2 = "";
        this.pageAcceptLanguage = str2;
    }

    public void setReloaded(boolean z) {
        this.reloaded = z;
    }

    public void setTempDisableCaptureMediaForNonGetRequests(boolean z) {
        this.tempDisableCaptureMediaForNonGetRequestsTime.set(z ? System.currentTimeMillis() : 0L);
    }

    public void setUserAgentAndWebViewSettingsBasedOnSiteSettings(WebView webView, String str) {
        LightningView lightningView = this.mLightningView;
        lightningView.isIncognito();
        rz0.m9076(lightningView, str, true);
    }

    public LightningWebClient setWClient(WClient wClient) {
        this.mWClient = wClient;
        return this;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        AtomicBoolean atomicBoolean;
        Boolean bool;
        AtomicBoolean atomicBoolean2;
        u02 u02Var;
        Boolean bool2;
        WebResourceResponse interceptProbe = ServiceWorkerDownloadBridge.interceptProbe(webResourceRequest);
        if (interceptProbe != null) {
            return interceptProbe;
        }
        processPageStartCallback();
        boolean isForMainFrame = webResourceRequest.isForMainFrame();
        String uri = webResourceRequest.getUrl().toString();
        WebResourceResponse m3482 = ai.m3482(uri);
        if (m3482 != null) {
            return m3482;
        }
        String webViewUrl = getWebViewUrl(false);
        e91 e91Var = null;
        if (ay2.m3571(webViewUrl)) {
            return null;
        }
        AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
        String processLocalhost = processLocalhost(uri, atomicBoolean3);
        WebResourceResponse m34822 = ai.m3482(processLocalhost);
        if (m34822 != null) {
            return m34822;
        }
        boolean z = isForMainFrame && d43.m4204(webViewUrl, processLocalhost);
        if (z) {
            this.mLightningView.clearResourceList(true);
            d43.m4567(webView.getContext()).getClass();
            WebsiteSettingsInfo m4679 = d43.m4679(webViewUrl, true);
            if (m4679 != null && m4679.getBlockWebsite() == 1) {
                return new WebResourceResponse("text/html", "utf-8", new ByteArrayInputStream(getAdBlockMainResponseBlockWebsite(webView.getContext(), webViewUrl).getBytes()));
            }
        }
        Boolean bool3 = this.mLightningView.isXHRConsumeAndGet(processLocalhost, webResourceRequest.getMethod()) ? Boolean.TRUE : null;
        if (atomicBoolean3.get()) {
            bool3 = Boolean.TRUE;
        }
        boolean isBlockAd = this.mAdBlock.isBlockAd(webViewUrl);
        Boolean bool4 = isPlatformHtmlSubDocumentRequest(webResourceRequest, z, bool3) ? Boolean.TRUE : null;
        lz2 userScriptAPI = this.mLightningView.getUserScriptAPI();
        int documentGeneration = userScriptAPI == null ? -1 : userScriptAPI.getDocumentGeneration();
        AdBlock adBlock = this.mAdBlock;
        int id = this.mLightningView.getId();
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        if (z) {
            atomicBoolean = atomicBoolean3;
            bool = Boolean.TRUE;
        } else {
            atomicBoolean = atomicBoolean3;
            bool = null;
        }
        String method = webResourceRequest.getMethod();
        if (isBlockAd) {
            atomicBoolean2 = atomicBoolean;
            u02Var = this.mLightningView.getResourceTypeHint(processLocalhost);
        } else {
            atomicBoolean2 = atomicBoolean;
            u02Var = null;
        }
        if (!isBlockAd || documentGeneration < 0) {
            bool2 = bool3;
        } else {
            Boolean bool5 = bool3;
            e91 e91Var2 = new e91(this, userScriptAPI, documentGeneration, processLocalhost, 1);
            bool2 = bool5;
            processLocalhost = processLocalhost;
            e91Var = e91Var2;
        }
        boolean z2 = true;
        boolean z3 = z;
        ai networkResponse = adBlock.getNetworkResponse(true, id, webViewUrl, processLocalhost, false, isBlockAd, requestHeaders, bool, bool4, bool2, method, u02Var, e91Var);
        if (z3 && isBlockAd) {
            AdBlock adBlock2 = this.mAdBlock;
            int id2 = this.mLightningView.getId();
            if (networkResponse == null || !networkResponse.f2738) {
                z2 = false;
            }
            String urlSkipTarget = adBlock2.getUrlSkipTarget(id2, processLocalhost, z2);
            if (urlSkipTarget != null) {
                this.urlSkipPage = processLocalhost;
                return getUrlSkipResponse(urlSkipTarget);
            }
        }
        if (networkResponse != null) {
            if (!atomicBoolean2.get()) {
                this.mLightningView.addResource(networkResponse);
            }
            if (networkResponse.f2738) {
                if (networkResponse.m3484()) {
                    return networkResponse.m3488();
                }
                if (z3) {
                    return new WebResourceResponse("text/html", "utf-8", new ByteArrayInputStream(getAdBlockMainResponse(webView.getContext(), networkResponse).getBytes()));
                }
                return notifyAndReturnBlockingResponse(webView, networkResponse.f2731, d43.m4706(bool4) ? ai.m3481("noopframe") : Utils.getCorsWebResourceResponse(new WebResourceResponse("text/plain", "utf-8", new ByteArrayInputStream(new byte[0])), false));
            }
        }
        if (z3 && isBlockAd) {
            cacheCosmeticFiltersInfo(webViewUrl);
        }
        try {
            String str = webResourceRequest.getRequestHeaders().get(LightningView.HEADER_REFERER);
            if (!d43.m4749(str)) {
                this.referers.put(processLocalhost, new StringPair(str, webResourceRequest.getMethod()));
            }
        } catch (Throwable unused) {
        }
        try {
            if ("GET".equalsIgnoreCase(webResourceRequest.getMethod())) {
                Map<String, String> requestHeaders2 = webResourceRequest.getRequestHeaders();
                if (requestHeaders2 == null || requestHeaders2.size() == 0) {
                    this.urlHeadersCache.remove(processLocalhost);
                } else {
                    this.urlHeadersCache.put(processLocalhost, requestHeaders2);
                }
            }
        } catch (Throwable unused2) {
        }
        return shouldRelayWebResource(webView, webResourceRequest, webViewUrl, processLocalhost);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        processPageStartCallback();
        WebResourceResponse m3482 = ai.m3482(str);
        if (m3482 != null) {
            return m3482;
        }
        String webViewUrl = getWebViewUrl(false);
        if (!ay2.m3571(webViewUrl)) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            String processLocalhost = processLocalhost(str, atomicBoolean);
            WebResourceResponse m34822 = ai.m3482(processLocalhost);
            if (m34822 != null) {
                return m34822;
            }
            boolean m4204 = d43.m4204(webViewUrl, processLocalhost);
            if (m4204) {
                this.mLightningView.clearResourceList(true);
                d43.m4567(webView.getContext()).getClass();
                WebsiteSettingsInfo m4679 = d43.m4679(webViewUrl, true);
                if (m4679 != null && m4679.getBlockWebsite() == 1) {
                    return new WebResourceResponse("text/html", "utf-8", new ByteArrayInputStream(getAdBlockMainResponseBlockWebsite(webView.getContext(), webViewUrl).getBytes()));
                }
            }
            Boolean bool = this.mLightningView.isXHRConsumeAndGet(processLocalhost, "") ? Boolean.TRUE : null;
            if (atomicBoolean.get()) {
                bool = Boolean.TRUE;
            }
            Boolean bool2 = bool;
            boolean isBlockAd = this.mAdBlock.isBlockAd(webViewUrl);
            lz2 userScriptAPI = this.mLightningView.getUserScriptAPI();
            int documentGeneration = userScriptAPI == null ? -1 : userScriptAPI.getDocumentGeneration();
            ai networkResponse = this.mAdBlock.getNetworkResponse(true, this.mLightningView.getId(), webViewUrl, processLocalhost, false, isBlockAd, null, m4204 ? Boolean.TRUE : null, null, bool2, null, isBlockAd ? this.mLightningView.getResourceTypeHint(processLocalhost) : null, (!isBlockAd || documentGeneration < 0) ? null : new e91(this, userScriptAPI, documentGeneration, processLocalhost, 0));
            if (networkResponse != null) {
                if (!atomicBoolean.get()) {
                    this.mLightningView.addResource(networkResponse);
                }
                if (networkResponse.f2738) {
                    return networkResponse.m3484() ? networkResponse.m3488() : m4204 ? new WebResourceResponse("text/html", "utf-8", new ByteArrayInputStream(getAdBlockMainResponse(webView.getContext(), networkResponse).getBytes())) : notifyAndReturnBlockingResponse(webView, networkResponse.f2731, Utils.getCorsWebResourceResponse(new WebResourceResponse("text/plain", "utf-8", new ByteArrayInputStream(new byte[0])), false));
                }
            }
            if (m4204 && isBlockAd) {
                cacheCosmeticFiltersInfo(webViewUrl);
            }
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        PasswordAutofillManager passwordAutofillManager;
        boolean isForMainFrame = webResourceRequest.isForMainFrame();
        return shouldOverrideLoading(webView, webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders(), isForMainFrame, (isForMainFrame && webView == this.mLightningView.getWebView() && (passwordAutofillManager = this.mLightningView.getPasswordAutofillManager()) != null) ? passwordAutofillManager.createMainFrameNavigationRequest(webView, webResourceRequest.getUrl().toString(), isServerRedirectRequest(webResourceRequest)) : null, webResourceRequest.hasGesture());
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return shouldOverrideLoading(webView, str, null, true, null, true);
    }
}
