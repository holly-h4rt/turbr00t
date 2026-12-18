package acr.browser.lightning.view;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.activity.TabsManager;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.browser.BrowserPresenter;
import acr.browser.lightning.bus.BrowserEvents;
import acr.browser.lightning.constant.BookmarkPage;
import acr.browser.lightning.constant.StartPageHelper;
import acr.browser.lightning.controller.UIController;
import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.database.passwords.PasswordAutofillManager;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.PageTranslator;
import acr.browser.lightning.utils.ProxyUtils;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.print.PrintAttributes;
import android.print.PrintManager;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.core.content.ContextCompat;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.SnifferFilterInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.google.firebase.messaging.Constants;
import com.turbr00t.idm.R;
import i.a52;
import i.a90;
import i.ai;
import i.ay2;
import i.bk0;
import i.by2;
import i.c01;
import i.c4;
import i.cy2;
import i.d43;
import i.da3;
import i.df2;
import i.dz2;
import i.e10;
import i.ed1;
import i.f23;
import i.f30;
import i.fu;
import i.ga3;
import i.hr1;
import i.ir1;
import i.jk;
import i.k13;
import i.le1;
import i.lz2;
import i.ns1;
import i.ol;
import i.ox0;
import i.p7;
import i.q01;
import i.r01;
import i.rz0;
import i.u02;
import i.uj2;
import i.ur0;
import i.va3;
import i.vs1;
import i.xn;
import i.ym0;
import i.z1;
import i.z81;
import i.z93;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.function.BiFunction;
import java.util.function.BooleanSupplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.inject.Inject;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LightningView {
    public static final String DISABLE_NEW_WINDOW = "disable_new_window";
    public static final String DISABLE_NEW_WINDOW_ALLOW_1DM = "disable_new_window_allow_1dm";
    public static final String HEADER_DNT = "DNT";
    public static final String HEADER_REFERER = "Referer";
    public static final String HEADER_SAVEDATA = "Save-Data";
    public static final String HEADER_SEC_CH_UA = "sec-ch-ua";
    public static final String HEADER_SEC_CH_UA_MOBILE = "sec-ch-ua-mobile";
    public static final String HEADER_SEC_CH_UA_PLATFORM = "sec-ch-ua-platform";
    public static final String HEADER_WAP_PROFILE = "X-Wap-Profile";
    private static final int MAX_XHR_MARKS = 1024;
    private static final long PULL_REFRESH_SCROLL_STATE_TTL_MS = 2500;
    private static final String TAG = "LightningView";
    private static String sDefaultUserAgent;
    private static float sMaxFling;
    private ai cosmeticResponse;
    private ai cosmeticResponseLast;
    private boolean isForegroundTab;
    private JSInterface jsInterface;
    private final Activity mActivity;

    @Inject
    AdBlock mAdBlock;

    @Inject
    BookmarkManager mBookmarkManager;

    @Inject
    LightningDialogBuilder mBookmarksDialogBuilder;
    private final BrowserPresenter mBrowserPresenter;
    private final boolean mDocumentStartScriptSupported;
    private DownloadInfo mDownloadInfo;
    private IDMDownloadListener mDownloadListener;

    @Inject
    ol mEventBus;
    private final GestureDetector mGestureDetector;

    @Inject
    HistoryDatabase mHistoryDatabase;
    private final int mId;
    private final boolean mIsIncognitoTab;
    private Bundle mLazyLoadBundle;
    private LightningChromeClient mLightningChromeClient;
    private LightningWebClient mLightningWebClient;
    private ElementHitPoint mLoggedHitPoint;
    private HideElementLongPressAction mLongPressAction;
    private boolean mLongPressScriptInstalled;
    private int mOrderId;
    private volatile boolean mPageCanScrollUpForPullRefresh;
    private volatile long mPageLoadedTime;
    private volatile String mPageLoadedTimeUrl;
    private PasswordAutofillManager mPasswordAutofillManager;

    @Inject
    ProxyUtils mProxyUtils;
    private volatile long mPullRefreshScrollStateTime;
    private volatile String mPullRefreshScrollStateUrl;
    private ServiceWorkerDownloadBridge mServiceWorkerDownloads;
    private boolean mStaticDocumentStartScriptsInstalled;
    private Object mTag;
    private List<ThreadInfo> mThreadInfoList;
    private final LightningViewTitle mTitle;
    private final UIController mUIController;
    private String mUserAgent;
    private final r01 mUserscriptUIMethods;
    private EWebView mWebView;
    private String newTabReferer;
    private volatile String newTabUrl;
    private SnifferFilterInfo snifferFilterInfo;
    private int translationPageGeneration;
    private boolean translationRequested;
    private boolean translationSourceDetected;
    private String translationSourceLanguage;
    private String translationTargetLanguage;
    private lz2 userScriptAPI;
    private volatile Runnable userscriptMenuChangeListener;
    private static final Pattern CHROMIUM_FULL_VERSION_PATTERN = Pattern.compile("\\b(?:Chrome|Chromium|CriOS)/(\\d+(?:\\.\\d+){0,3})");
    private static final Pattern CHROMIUM_MAJOR_VERSION_PATTERN = Pattern.compile("\\b(?:Chrome|Chromium|CriOS)/(\\d+)");
    private static final Pattern WINDOWS_NT_VERSION_PATTERN = Pattern.compile("\\bWindows NT\\s+([0-9.]+)");
    private static final Pattern ANDROID_VERSION_PATTERN = Pattern.compile("\\bAndroid\\s+([^;\\)]+)");
    private static final Pattern ANDROID_MODEL_PATTERN = Pattern.compile("\\bAndroid\\s+[^;\\)]+;\\s*([^;\\)]*?)(?:\\s+Build/[^;\\)]*)?[;\\)]");
    private static final Pattern MAC_OS_VERSION_PATTERN = Pattern.compile("\\b(?:Mac OS X|CPU (?:iPhone )?OS)\\s+([0-9_]+)");
    private static final String[] GREASE_USER_AGENT_BRAND_CHARS = {" ", "(", ":", "-", ".", "/", ")", ";", "=", "?", "_"};
    private static final String[] GREASE_USER_AGENT_VERSIONS = {HomeTabInfo.MISSING_FILES_FRAG_POS, "99", "24"};
    private static final int[][] BRAND_VERSION_ORDERS = {new int[]{0, 1, 2}, new int[]{0, 2, 1}, new int[]{1, 0, 2}, new int[]{1, 2, 0}, new int[]{2, 0, 1}, new int[]{2, 1, 0}};
    private static final Map<String, String> chromiumMajorVersionCache = new ConcurrentHashMap();
    private static final Map<String, String> chromiumFullVersionCache = new ConcurrentHashMap();
    private static final int API = Build.VERSION.SDK_INT;
    private static final int SCROLL_UP_THRESHOLD = Utils.dpToPx(10.0f);
    private static final float[] sNegativeColorArray = {-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    private static final float[] sIncreaseContrastColorArray = {2.0f, 0.0f, 0.0f, 0.0f, -160.0f, 0.0f, 2.0f, 0.0f, 0.0f, -160.0f, 0.0f, 0.0f, 2.0f, 0.0f, -160.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    private final Paint mPaint = new Paint();
    private volatile HideElementLongPressCapture mLongPressCapture = new HideElementLongPressCapture();
    private long mTouchDownTime = Long.MIN_VALUE;
    private long mHandledLongPressDownTime = Long.MIN_VALUE;
    private boolean mCanTriggerLongPress = true;
    private boolean mInvertPage = false;
    private boolean mToggleDesktop = false;
    private final WebViewHandler mWebViewHandler = new WebViewHandler(this);
    private final Map<String, String> mRequestHeaders = new df2(0);
    private volatile boolean mRefreshing = false;
    private volatile boolean ignoreHeader = false;
    private volatile boolean closeParentTab = false;
    private final Handler mGetUrlHandler = new Handler(Looper.getMainLooper());
    private final AtomicBoolean threadsLoading = new AtomicBoolean(false);
    private int openerTabId = -1;
    private final Map<String, Message> onCreateWindowMessageMap = new ConcurrentHashMap();
    private final Map<String, Message> consumedOnCreateWindowMessageMap = new ConcurrentHashMap();
    private final fu resourceList = new fu();
    private final List<ai> resourceListLast = new ArrayList();
    private final Map<Integer, Integer> xhrCache = new ConcurrentHashMap();
    private final DocumentResourceHints resourceTypeHints = new DocumentResourceHints();
    private final HitResult mouseDownHitResult = new HitResult();
    private final HitResult clickHitResult = new HitResult();
    private final Object cosmeticResponseLock = new Object();
    private final String mCosmeticFilterRunnerFlag = "__idmCosmeticFilterRunner".concat(rz0.m8994(16));
    private final AtomicInteger blockedResourceCount = new AtomicInteger(0);
    private final Map<String, f23> userscriptMenuItems = new LinkedHashMap();

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningView$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends ns1 {
        final /* synthetic */ WebSettings val$settings;

        public AnonymousClass1(WebSettings webSettings) {
            this.val$settings = webSettings;
        }

        @Override // i.ns1
        public void onComplete() {
        }

        @Override // i.ns1
        public void onNext(File file) {
            this.val$settings.setGeolocationDatabasePath(file.getPath());
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningView$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends ns1 {
        final /* synthetic */ WebSettings val$settings;

        public AnonymousClass2(WebSettings webSettings) {
            r2 = webSettings;
        }

        @Override // i.ns1
        public void onComplete() {
        }

        @Override // i.ns1
        public void onNext(File file) {
            if (LightningView.API < 19) {
                r2.setDatabasePath(file.getPath());
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningView$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 implements z1 {
        final /* synthetic */ String val$subFolder;

        public AnonymousClass3(String str) {
            r2 = str;
        }

        @Override // i.z1
        public void onSubscribe(uj2 uj2Var) {
            hr1 hr1Var = (hr1) uj2Var;
            hr1Var.m5924(BrowserApp.get(LightningView.this.mActivity).getDir(r2, 0));
            hr1Var.m5923();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class CustomGestureListener extends GestureDetector.SimpleOnGestureListener {
        private CustomGestureListener() {
        }

        public /* synthetic */ CustomGestureListener(LightningView lightningView, int i2) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            LightningView.this.mCanTriggerLongPress = false;
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            int i2 = (int) ((100.0f * f2) / LightningView.sMaxFling);
            if (i2 < -10) {
                LightningView.this.mUIController.hideActionBar();
            } else if (i2 > 15) {
                LightningView.this.mUIController.showActionBar(false);
            }
            return super.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (LightningView.this.mCanTriggerLongPress) {
                LightningView.this.beginPageLongPress(motionEvent);
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
            LightningView.this.mCanTriggerLongPress = true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class HideElementLongPressAction implements Runnable {
        private boolean claimed;
        private ElementHitPoint contextPoint;
        private final long deadlineUptime;
        private boolean dismissed;
        private final int documentGeneration;
        private Dialog hideElementMenu;
        private boolean menuRequested;
        private final Runnable nativeFallback;
        private ElementHitPoint nativePoint;
        private final String pageUrl;
        private ElementHitPoint selectedPoint;
        private final String token;
        private final long touchDownTime;
        private boolean useCapturedTarget;
        private boolean used;
        private final EWebView webView;
        private boolean webViewMenuShown;

        private HideElementLongPressAction(EWebView eWebView, String str, int i2) {
            this.deadlineUptime = SystemClock.uptimeMillis() + 250;
            this.token = UUID.randomUUID().toString();
            this.nativeFallback = new ym0(this, 7);
            this.webView = eWebView;
            this.pageUrl = str;
            this.documentGeneration = i2;
            this.touchDownTime = LightningView.this.mTouchDownTime;
        }

        public /* synthetic */ HideElementLongPressAction(LightningView lightningView, EWebView eWebView, String str, int i2, int i3) {
            this(eWebView, str, i2);
        }

        public void captureNativePoint(MotionEvent motionEvent) {
            if (this.menuRequested || motionEvent == null || motionEvent.getDownTime() != this.touchDownTime) {
                return;
            }
            this.nativePoint = ElementHitPoint.fromView(motionEvent.getX(), motionEvent.getY(), this.webView.getWidth(), this.webView.getHeight(), this.touchDownTime, SystemClock.uptimeMillis());
        }

        private void execute(boolean z) {
            if (this.used) {
                return;
            }
            if (isCurrent()) {
                LightningView lightningView = LightningView.this;
                this.used = z ? ((BrowserActivity) lightningView.mActivity).blockElementFromLongPress(LightningView.this, this.pageUrl, this.documentGeneration, this.token, this.useCapturedTarget, this.selectedPoint) : ((BrowserActivity) lightningView.mActivity).startElementPickerFromLongPress(LightningView.this, this.pageUrl, this.documentGeneration, this.token, this.useCapturedTarget, this.selectedPoint);
            }
            dismiss();
        }

        public boolean isCurrent() {
            return !this.dismissed && LightningView.this.isForegroundTab && this.touchDownTime == LightningView.this.mTouchDownTime && LightningView.this.mLongPressAction == this && LightningView.this.mWebView == this.webView && LightningView.this.userScriptAPI != null && !LightningView.this.userScriptAPI.f9250 && this.documentGeneration == LightningView.this.userScriptAPI.getDocumentGeneration() && TextUtils.equals(this.pageUrl, LightningView.this.getUrl()) && !LightningView.this.mActivity.isFinishing() && !LightningView.this.mActivity.isDestroyed();
        }

        public void onWebViewMenuShown() {
            this.webViewMenuShown = true;
            Dialog dialog = this.hideElementMenu;
            this.hideElementMenu = null;
            if (dialog == null || !dialog.isShowing()) {
                return;
            }
            dialog.dismiss();
        }

        public void requestMenu() {
            if (this.menuRequested || this.used) {
                return;
            }
            if (!isCurrent()) {
                dismiss();
                return;
            }
            ElementHitPoint elementHitPoint = this.contextPoint;
            this.selectedPoint = elementHitPoint;
            if (elementHitPoint == null && LightningView.this.mLoggedHitPoint != null && LightningView.this.mLongPressCapture.isCurrentDocument(LightningView.this.mLoggedHitPoint) && LightningView.this.mLoggedHitPoint.isForPress(this.touchDownTime, SystemClock.uptimeMillis())) {
                this.selectedPoint = LightningView.this.mLoggedHitPoint;
            }
            if (this.selectedPoint == null) {
                this.selectedPoint = this.nativePoint;
            }
            this.menuRequested = true;
            LightningView.this.mWebViewHandler.removeCallbacks(this.nativeFallback);
            LightningView.this.mLongPressCapture.clear(this.token);
            LightningView.this.requestLongPressMenu(this);
        }

        public void block() {
            execute(true);
        }

        public void dismiss() {
            if (this.dismissed) {
                return;
            }
            this.dismissed = true;
            LightningView.this.mWebViewHandler.removeCallbacks(this.nativeFallback);
            LightningView.this.mLongPressCapture.clear(this.token);
            if (!this.used && LightningView.this.mLongPressScriptInstalled && LightningView.this.mWebView == this.webView && LightningView.this.userScriptAPI != null && !LightningView.this.userScriptAPI.f9250 && this.documentGeneration == LightningView.this.userScriptAPI.getDocumentGeneration()) {
                this.webView.evaluateJavascript("window.__idm_lpc&&window.__idm_lpc.clear(" + JSONObject.quote(this.token) + ");", null);
            }
            if (LightningView.this.mLongPressAction == this) {
                LightningView.this.mLongPressAction = null;
            }
            this.hideElementMenu = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            execute(false);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class TouchListener implements View.OnTouchListener {
        int mAction;
        float mLocation;
        float mY;

        private TouchListener() {
        }

        public /* synthetic */ TouchListener(LightningView lightningView, int i2) {
            this();
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            float f;
            if (view != null) {
                if (!view.hasFocus()) {
                    view.requestFocus();
                }
                this.mAction = motionEvent.getAction();
                float y = motionEvent.getY();
                this.mY = y;
                int i2 = this.mAction;
                if (i2 == 0) {
                    LightningView.this.mTouchDownTime = motionEvent.getDownTime();
                    f = this.mY;
                } else {
                    if (i2 == 1) {
                        float f2 = y - this.mLocation;
                        if (f2 > LightningView.SCROLL_UP_THRESHOLD && view.getScrollY() < LightningView.SCROLL_UP_THRESHOLD) {
                            LightningView.this.mUIController.showActionBar(false);
                        } else if (f2 < (-LightningView.SCROLL_UP_THRESHOLD)) {
                            LightningView.this.mUIController.hideActionBar();
                        }
                        f = 0.0f;
                    }
                    LightningView.this.mGestureDetector.onTouchEvent(motionEvent);
                }
                this.mLocation = f;
                LightningView.this.mGestureDetector.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class WebViewHandler extends Handler {
        private final WeakReference<LightningView> mReference;

        public WebViewHandler(LightningView lightningView) {
            this.mReference = new WeakReference<>(lightningView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z;
            boolean z2;
            String str;
            String str2;
            String str3;
            super.handleMessage(message);
            String string = message.getData().getString("url");
            String string2 = message.getData().getString("src");
            String string3 = message.getData().getString(BookmarksWriter.TITLE);
            LightningView lightningView = this.mReference.get();
            if (lightningView != null) {
                Object obj = message.obj;
                HideElementLongPressAction hideElementLongPressAction = obj instanceof HideElementLongPressAction ? (HideElementLongPressAction) obj : null;
                if (hideElementLongPressAction != null && !hideElementLongPressAction.isCurrent()) {
                    hideElementLongPressAction.dismiss();
                    return;
                }
                boolean z3 = true;
                if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2) && TextUtils.isEmpty(string3)) {
                    str = lightningView.mouseDownHitResult.getUrl();
                    String src = lightningView.mouseDownHitResult.getSrc();
                    str2 = src;
                    str3 = lightningView.mouseDownHitResult.getTitle();
                    z2 = !TextUtils.isEmpty(src);
                } else {
                    if (!TextUtils.isEmpty(string2) || TextUtils.isEmpty(lightningView.mouseDownHitResult.getSrc())) {
                        z = false;
                    } else {
                        string2 = lightningView.mouseDownHitResult.getSrc();
                        z = !TextUtils.isEmpty(string2);
                    }
                    if (!TextUtils.isEmpty(string) || TextUtils.isEmpty(lightningView.mouseDownHitResult.getUrl())) {
                        z3 = z;
                    } else {
                        string = lightningView.mouseDownHitResult.getUrl();
                        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                            z3 = false;
                        }
                    }
                    if (TextUtils.isEmpty(string3) && !TextUtils.isEmpty(lightningView.mouseDownHitResult.getTitle())) {
                        string3 = lightningView.mouseDownHitResult.getTitle();
                    }
                    z2 = z3;
                    str = string;
                    str2 = string2;
                    str3 = string3;
                }
                lightningView.resetHitResult(false);
                lightningView.longClickPage(str, str2, str3, z2, lightningView.mUIController.getUseDarkTheme(), hideElementLongPressAction);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [i.df2, java.util.Map<java.lang.String, java.lang.String>] */
    public LightningView(int i2, int i3, Activity activity, String str, boolean z, WClient wClient, DownloadInfo downloadInfo, BrowserPresenter browserPresenter, Bundle bundle, Boolean bool) {
        ExecutorService executorService;
        ExecutorService executorService2;
        BrowserApp.getAppComponent().inject(this);
        this.mActivity = activity;
        this.mIsIncognitoTab = z;
        this.mId = i2;
        this.mOrderId = i3 > 0 ? i3 : i2;
        this.mDownloadInfo = downloadInfo;
        this.mLazyLoadBundle = bundle;
        this.mBrowserPresenter = browserPresenter;
        boolean m9014 = rz0.m9014("DOCUMENT_START_SCRIPT");
        this.mDocumentStartScriptSupported = m9014;
        UIController uIController = (UIController) activity;
        this.mUIController = uIController;
        this.mUserscriptUIMethods = (r01) activity;
        this.mPasswordAutofillManager = new PasswordAutofillManager(this);
        EWebView eWebView = new EWebView(activity, m9014);
        LightningWebClient wClient2 = new LightningWebClient(activity, this).setWClient(wClient);
        LightningChromeClient wClient3 = new LightningChromeClient(activity, this, this.mAdBlock).setWClient(wClient);
        IDMDownloadListener iDMDownloadListener = new IDMDownloadListener(wClient, this);
        if (activity instanceof BrowserActivity) {
            BrowserActivity browserActivity = (BrowserActivity) activity;
            executorService2 = browserActivity.getExecutorService();
            executorService = browserActivity.getM3u8ExecutorService();
        } else {
            executorService = null;
            executorService2 = null;
        }
        initWebView(eWebView, z, wClient2, wClient3, iDMDownloadListener, new JSInterface(wClient, this, executorService2, executorService), new lz2(activity.getApplicationContext(), eWebView, this), null);
        this.mTitle = new LightningViewTitle(activity, bundle != null ? bundle.getString(TabsManager.TITLE_KEY) : null);
        if (bool != null) {
            uIController.setDesktopMode(this, bool.booleanValue());
        }
        sMaxFling = ViewConfiguration.get(activity).getScaledMaximumFlingVelocity();
        this.mGestureDetector = new GestureDetector(activity, new CustomGestureListener(this, 0));
        this.mAdBlock.registerPageState(i2);
        if (this.mLazyLoadBundle == null) {
            if (str == null) {
                loadHomepage();
                return;
            }
            String trim = str.trim();
            if (trim.isEmpty()) {
                return;
            }
            loadUrl(trim);
        }
    }

    private void applyUserAgentMetadata(WebSettings webSettings, String str, String str2) {
        cy2 buildUserAgentMetadata;
        try {
            if (!rz0.m9014("USER_AGENT_METADATA") || (buildUserAgentMetadata = buildUserAgentMetadata(str2, isDesktopUserAgent(str, str2), d43.m4567(this.mActivity).f11012)) == null) {
                return;
            }
            if (!ga3.f6047.mo5105()) {
                throw ga3.m5497();
            }
            z93.m10344(webSettings).mo3396(buildUserAgentMetadata);
        } catch (Throwable unused) {
        }
    }

    private HideElementLongPressAction beginPageLongPress() {
        return beginPageLongPress(null);
    }

    public HideElementLongPressAction beginPageLongPress(MotionEvent motionEvent) {
        long j = this.mHandledLongPressDownTime;
        long j2 = this.mTouchDownTime;
        if (j == j2) {
            HideElementLongPressAction hideElementLongPressAction = this.mLongPressAction;
            if (hideElementLongPressAction != null) {
                hideElementLongPressAction.captureNativePoint(motionEvent);
            }
        } else {
            this.mHandledLongPressDownTime = j2;
            HideElementLongPressAction hideElementLongPressAction2 = this.mLongPressAction;
            if (hideElementLongPressAction2 != null) {
                hideElementLongPressAction2.dismiss();
            }
            HideElementLongPressAction createHideElementLongPressAction = createHideElementLongPressAction();
            this.mLongPressAction = createHideElementLongPressAction;
            if (createHideElementLongPressAction == null) {
                requestLongPressMenu(null);
            } else {
                createHideElementLongPressAction.captureNativePoint(motionEvent);
                if (isLongPressCaptureReady()) {
                    this.mWebViewHandler.postAtTime(this.mLongPressAction.nativeFallback, this.mLongPressAction.deadlineUptime);
                } else {
                    this.mLongPressAction.requestMenu();
                }
            }
        }
        return this.mLongPressAction;
    }

    private static by2 buildBrandVersion(String str, String str2, String str3) {
        String str4;
        if (str.trim().isEmpty()) {
            str4 = "Brand should not be blank.";
        } else if (str2.trim().isEmpty()) {
            str4 = "MajorVersion should not be blank.";
        } else {
            if (!str3.trim().isEmpty()) {
                if (!str.trim().isEmpty() && !str2.trim().isEmpty() && !str3.trim().isEmpty()) {
                    return new by2(str, str2, str3);
                }
                jk.m6318("Brand name, major version and full version should not be null or blank.");
                return null;
            }
            str4 = "FullVersion should not be blank.";
        }
        jk.m6316(str4);
        return null;
    }

    private static List<by2> buildChromeBrandVersions(String str, String str2) {
        int brandVersionSeed = getBrandVersionSeed(str);
        String greasedUserAgentVersion = getGreasedUserAgentVersion(brandVersionSeed);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(buildBrandVersion(getGreasedUserAgentBrand(brandVersionSeed), greasedUserAgentVersion, vs1.m9737(greasedUserAgentVersion, ".0.0.0")));
        arrayList.add(buildBrandVersion("Chromium", str, str2));
        arrayList.add(buildBrandVersion("Google Chrome", str, str2));
        return shuffleBrandVersions(arrayList, brandVersionSeed);
    }

    public static cy2 buildUserAgentMetadata(String str, boolean z, String str2) {
        String str3;
        String str4;
        try {
            String chromiumFullVersion = getChromiumFullVersion(str, str2);
            String majorVersionFromFullVersion = getMajorVersionFromFullVersion(chromiumFullVersion);
            ArrayList arrayList = new ArrayList();
            List<by2> buildChromeBrandVersions = buildChromeBrandVersions(majorVersionFromFullVersion, chromiumFullVersion);
            if (chromiumFullVersion == null) {
                str3 = null;
            } else {
                if (chromiumFullVersion.trim().isEmpty()) {
                    throw new IllegalArgumentException("Full version should not be blank.");
                }
                str3 = chromiumFullVersion;
            }
            String clientHintPlatformValue = getClientHintPlatformValue(str);
            if (clientHintPlatformValue == null) {
                str4 = null;
            } else {
                if (clientHintPlatformValue.trim().isEmpty()) {
                    throw new IllegalArgumentException("Platform should not be blank.");
                }
                str4 = clientHintPlatformValue;
            }
            boolean z2 = !z;
            boolean isWow64UserAgent = isWow64UserAgent(str);
            String userAgentMetadataPlatformVersion = getUserAgentMetadataPlatformVersion(str);
            String str5 = userAgentMetadataPlatformVersion != null ? userAgentMetadataPlatformVersion : null;
            String userAgentMetadataArchitecture = getUserAgentMetadataArchitecture(str, z);
            String str6 = userAgentMetadataArchitecture != null ? userAgentMetadataArchitecture : null;
            String userAgentMetadataModel = getUserAgentMetadataModel(str, z);
            String str7 = userAgentMetadataModel != null ? userAgentMetadataModel : null;
            int userAgentMetadataBitness = getUserAgentMetadataBitness(str);
            if (userAgentMetadataBitness == 0) {
                userAgentMetadataBitness = 0;
            }
            return new cy2(buildChromeBrandVersions, str3, str4, str5, str6, str7, z2, userAgentMetadataBitness, isWow64UserAgent, arrayList);
        } catch (Throwable unused) {
            return null;
        }
    }

    private boolean canHideElementsOn(String str) {
        lz2 lz2Var;
        return (!(this.mActivity instanceof BrowserActivity) || this.mWebView == null || (lz2Var = this.userScriptAPI) == null || lz2Var.f9250 || TextUtils.isEmpty(str) || ay2.m3571(str)) ? false : true;
    }

    private HideElementLongPressAction createHideElementLongPressAction() {
        String url = getUrl();
        if (canHideElementsOn(url)) {
            return new HideElementLongPressAction(this, this.mWebView, url, this.userScriptAPI.getDocumentGeneration(), 0);
        }
        return null;
    }

    private static String formatChromeBrandVersions(List<by2> list, boolean z) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            by2 by2Var = list.get(i2);
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append('\"');
            sb.append(by2Var.f3495);
            sb.append("\";v=\"");
            sb.append(z ? by2Var.f3496 : by2Var.f3494);
            sb.append('\"');
        }
        return sb.toString();
    }

    private static int getBrandVersionSeed(String str) {
        return Integer.parseInt(str);
    }

    public static String getChromeClientHintMobile(boolean z) {
        return z ? "?0" : "?1";
    }

    public static String getChromeClientHintPlatform(String str) {
        return "\"" + getClientHintPlatformValue(str) + "\"";
    }

    public static String getChromeClientHintUa(String str, String str2) {
        String chromiumFullVersion = getChromiumFullVersion(str, str2);
        return formatChromeBrandVersions(buildChromeBrandVersions(getMajorVersionFromFullVersion(chromiumFullVersion), chromiumFullVersion), false);
    }

    public static String getChromiumFullVersion(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return vs1.m9737(str2, ".0.0.0");
        }
        String m5296 = f30.m5296(str2, "\n", str);
        Map<String, String> map = chromiumFullVersionCache;
        String str3 = map.get(m5296);
        if (str3 != null) {
            return str3;
        }
        String m9737 = vs1.m9737(str2, ".0.0.0");
        Matcher matcher = CHROMIUM_FULL_VERSION_PATTERN.matcher(str);
        String normalizeDottedVersion = (!matcher.find() || matcher.groupCount() <= 0 || matcher.group(1) == null || matcher.group(1).isEmpty()) ? m9737 : normalizeDottedVersion(matcher.group(1), 4);
        map.put(m5296, normalizeDottedVersion);
        return normalizeDottedVersion;
    }

    public static String getChromiumMajorVersion(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return str2;
        }
        String m5296 = f30.m5296(str2, "\n", str);
        Map<String, String> map = chromiumMajorVersionCache;
        String str3 = map.get(m5296);
        if (str3 != null) {
            return str3;
        }
        Matcher matcher = CHROMIUM_MAJOR_VERSION_PATTERN.matcher(str);
        if (matcher.find() && matcher.groupCount() > 0 && matcher.group(1) != null && !matcher.group(1).isEmpty()) {
            str2 = matcher.group(1);
        }
        map.put(m5296, str2);
        return str2;
    }

    public static String getClientHintPlatformValue(String str) {
        return (str == null || str.isEmpty()) ? "Android" : str.contains("Windows NT") ? "Windows" : (str.contains("Macintosh") || str.contains("Mac OS X")) ? "macOS" : !str.contains("Android") ? (str.contains("iPhone") || str.contains("iPad") || str.contains("iPod")) ? "iOS" : (str.contains("Linux") || str.contains("X11")) ? "Linux" : "Android" : "Android";
    }

    private static String getGreasedUserAgentBrand(int i2) {
        String[] strArr = GREASE_USER_AGENT_BRAND_CHARS;
        int length = strArr.length;
        int floorMod = Math.floorMod(i2, length);
        int floorMod2 = Math.floorMod(i2 + 1, length);
        StringBuilder sb = new StringBuilder("Not");
        sb.append(strArr[floorMod]);
        sb.append("A");
        return vs1.m9757(sb, strArr[floorMod2], "Brand");
    }

    private static String getGreasedUserAgentVersion(int i2) {
        String[] strArr = GREASE_USER_AGENT_VERSIONS;
        return strArr[Math.floorMod(i2, strArr.length)];
    }

    private static String getMajorVersionFromFullVersion(String str) {
        int indexOf = str.indexOf(46);
        return indexOf > 0 ? str.substring(0, indexOf) : str;
    }

    private ir1 getPathObservable(String str) {
        return new ir1(new z1() { // from class: acr.browser.lightning.view.LightningView.3
            final /* synthetic */ String val$subFolder;

            public AnonymousClass3(String str2) {
                r2 = str2;
            }

            @Override // i.z1
            public void onSubscribe(uj2 uj2Var) {
                hr1 hr1Var = (hr1) uj2Var;
                hr1Var.m5924(BrowserApp.get(LightningView.this.mActivity).getDir(r2, 0));
                hr1Var.m5923();
            }
        });
    }

    private static String getUserAgentMetadataArchitecture(String str, boolean z) {
        if (str == null || str.isEmpty()) {
            if (!z) {
                return null;
            }
        } else {
            if (str.contains("arm64") || str.contains("aarch64")) {
                return "arm";
            }
            if (!str.contains("Win64") && !str.contains("WOW64") && !str.contains("x64") && !str.contains("x86_64") && !str.contains("Intel") && !z) {
                return null;
            }
        }
        return "x86";
    }

    private static int getUserAgentMetadataBitness(String str) {
        return (str == null || !(str.contains("Win64") || str.contains("x64") || str.contains("x86_64") || str.contains("arm64") || str.contains("aarch64"))) ? 0 : 64;
    }

    private static String getUserAgentMetadataModel(String str, boolean z) {
        if (z) {
            return "";
        }
        if (str != null && !str.isEmpty() && str.contains("Android")) {
            Matcher matcher = ANDROID_MODEL_PATTERN.matcher(str);
            if (matcher.find()) {
                return matcher.group(1).trim();
            }
        }
        return null;
    }

    private static String getUserAgentMetadataPlatformVersion(String str) {
        String replace;
        if (str == null || str.isEmpty()) {
            return null;
        }
        Matcher matcher = WINDOWS_NT_VERSION_PATTERN.matcher(str);
        if (matcher.find()) {
            replace = matcher.group(1);
        } else {
            Matcher matcher2 = ANDROID_VERSION_PATTERN.matcher(str);
            if (matcher2.find()) {
                return matcher2.group(1);
            }
            Matcher matcher3 = MAC_OS_VERSION_PATTERN.matcher(str);
            if (!matcher3.find()) {
                return null;
            }
            replace = matcher3.group(1).replace('_', '.');
        }
        return normalizeDottedVersion(replace, 3);
    }

    private static int getXHRHashCode(String str, String str2) {
        return TextUtils.concat(d43.m4519(str, "/"), ">", str2, ">").toString().hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01cb A[Catch: all -> 0x01fb, TRY_LEAVE, TryCatch #6 {all -> 0x01fb, blocks: (B:64:0x01c7, B:66:0x01cb, B:69:0x01db, B:70:0x01e4, B:72:0x01f2), top: B:63:0x01c7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void initWebView(EWebView eWebView, boolean z, LightningWebClient lightningWebClient, LightningChromeClient lightningChromeClient, IDMDownloadListener iDMDownloadListener, JSInterface jSInterface, lz2 lz2Var, String str) {
        ed1 ed1Var;
        boolean z2;
        Set set;
        ServiceWorkerDownloadBridge serviceWorkerDownloadBridge = this.mServiceWorkerDownloads;
        if (serviceWorkerDownloadBridge != null) {
            serviceWorkerDownloadBridge.destroy();
        }
        this.mServiceWorkerDownloads = ServiceWorkerDownloadBridge.install(eWebView);
        ed1 ed1Var2 = null;
        this.mWebView = null;
        this.mWebView = eWebView.setIncognito(z);
        this.mLongPressCapture.reset();
        this.mLongPressCapture = new HideElementLongPressCapture();
        this.mLongPressAction = null;
        this.mHandledLongPressDownTime = Long.MIN_VALUE;
        if (TextUtils.isEmpty(sDefaultUserAgent)) {
            sDefaultUserAgent = this.mWebView.getSettings().getUserAgentString();
        }
        setWebViewUserAgentString(this.mWebView.getSettings(), str, d43.m4524(this.mActivity, sDefaultUserAgent), false);
        this.mLightningWebClient = lightningWebClient;
        this.mLightningChromeClient = lightningChromeClient;
        this.mDownloadListener = iDMDownloadListener;
        this.jsInterface = jSInterface;
        this.userScriptAPI = lz2Var;
        this.mWebView.setLightningView(this, this.mProxyUtils);
        this.mWebView.setId(View.generateViewId());
        this.mWebView.setDrawingCacheBackgroundColor(-1);
        this.mWebView.setFocusableInTouchMode(true);
        this.mWebView.setFocusable(true);
        this.mWebView.setDrawingCacheEnabled(false);
        this.mWebView.setWillNotCacheDrawing(true);
        EWebView eWebView2 = this.mWebView;
        Activity activity = this.mActivity;
        eWebView2.setBackgroundColor(ContextCompat.getColor(activity, rz0.m9013(activity) ? R.color.background_dark : R.color.background));
        this.mWebView.setScrollbarFadingEnabled(true);
        this.mWebView.setSaveEnabled(true);
        this.mWebView.setNetworkAvailable(true);
        this.mWebView.setWebViewClient(this.mLightningWebClient);
        this.mWebView.setWebChromeClient(lightningChromeClient);
        this.mWebView.setDownloadListener(iDMDownloadListener);
        eWebView.setOnLongClickListener(new c4(this, 7));
        this.mWebView.setOnTouchListener(new TouchListener(this, 0));
        this.mWebView.addJavascriptInterface(jSInterface, "JSInterface");
        this.mWebView.addJavascriptInterface(lz2Var, "UserScriptAPI");
        PasswordAutofillManager passwordAutofillManager = this.mPasswordAutofillManager;
        if (passwordAutofillManager != null) {
            passwordAutofillManager.attach(this.mWebView);
        }
        installLongPressCaptureScript(this.mWebView);
        EWebView eWebView3 = this.mWebView;
        lz2Var.m7144();
        lz2Var.f9245 = eWebView3;
        if (!lz2Var.f9250 && rz0.m9014("DOCUMENT_START_SCRIPT") && rz0.m9014("WEB_MESSAGE_LISTENER")) {
            boolean isFrameAndWorldInjectionSupported = WebKitFlavorCompat.isFrameAndWorldInjectionSupported();
            String str2 = "USRP_" + UUID.randomUUID();
            StringBuilder sb = new StringBuilder("__idmUserscriptFrameBridge_");
            String str3 = "";
            sb.append(UUID.randomUUID().toString().replace("-", ""));
            String sb2 = sb.toString();
            String m8955 = rz0.m8955(lz2Var.f9252, "userscript/document_start_runner.js");
            if (!TextUtils.isEmpty(m8955) && m8955.contains("USERSCRIPT_PIPELINE_CAPABILITY") && m8955.contains("USERSCRIPT_PIPELINE_MESSAGE_OBJECT")) {
                str3 = m8955.replace("USERSCRIPT_PIPELINE_CAPABILITY", str2).replace("USERSCRIPT_PIPELINE_MESSAGE_OBJECT", sb2);
            }
            Context context = lz2Var.f9252;
            String str4 = lz2Var.f9251;
            String m89552 = rz0.m8955(context, "userscript/polyfills.js");
            String replace = m89552 == null ? null : m89552.replace("INTERNAL_WEB_RESOURCE_RELAY_SCRIPT_ID", str4);
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(replace)) {
                try {
                    set = lz2.f9219;
                    da3.m4804(eWebView3, sb2, set, new le1(lz2Var, 21));
                    try {
                        ed1Var = da3.m4805(eWebView3, str3, set);
                    } catch (RuntimeException unused) {
                        z2 = true;
                        ed1Var = null;
                    }
                } catch (RuntimeException unused2) {
                    ed1Var = null;
                    z2 = false;
                }
                try {
                    ed1Var2 = da3.m4805(eWebView3, replace, set);
                    lz2Var.f9234 = str2;
                    lz2Var.f9235 = sb2;
                    lz2Var.f9242 = ed1Var;
                    lz2Var.f9241 = ed1Var2;
                    lz2Var.f9269 = isFrameAndWorldInjectionSupported;
                    lz2Var.f9236 = true;
                } catch (RuntimeException unused3) {
                    z2 = true;
                    lz2Var.f9236 = false;
                    lz2Var.f9269 = false;
                    if (ed1Var2 != null) {
                        try {
                            ((ScriptHandlerBoundaryInterface) ed1Var2.f4996).remove();
                        } catch (RuntimeException unused4) {
                        }
                    }
                    if (ed1Var != null) {
                        try {
                            ((ScriptHandlerBoundaryInterface) ed1Var.f4996).remove();
                        } catch (RuntimeException unused5) {
                        }
                    }
                    if (z2) {
                        try {
                            da3.m4803(eWebView3, sb2);
                        } catch (RuntimeException unused6) {
                        }
                    }
                    installStaticDocumentStartScripts(this.mWebView);
                    if (this.mDocumentStartScriptSupported) {
                    }
                    initializeSettings();
                    initializePreferences(this.mActivity, true, str);
                }
            }
        }
        installStaticDocumentStartScripts(this.mWebView);
        try {
            if (this.mDocumentStartScriptSupported) {
                String m89553 = rz0.m8955(this.mActivity, "idm_video_player.js");
                if (!TextUtils.isEmpty(m89553)) {
                    da3.m4805(this.mWebView, m89553, Collections.singleton("*"));
                }
                String m89554 = rz0.m8955(this.mActivity, "idm_iframe_agent.js");
                if (!TextUtils.isEmpty(m89554)) {
                    da3.m4805(this.mWebView, m89554, Collections.singleton("*"));
                }
            }
        } catch (Throwable unused7) {
        }
        initializeSettings();
        initializePreferences(this.mActivity, true, str);
    }

    private void initializeSettings() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            WebSettings settings = eWebView.getSettings();
            int i2 = API;
            if (i2 < 17) {
                settings.setEnableSmoothTransition(true);
            }
            if (i2 > 16) {
                settings.setMediaPlaybackRequiresUserGesture(true);
            }
            setMixedContentMode(settings, 1);
            if (this.mIsIncognitoTab) {
                settings.setDomStorageEnabled(!d43.m4567(this.mActivity).f11218);
                settings.setDatabaseEnabled(false);
                settings.setCacheMode(2);
            } else {
                settings.setDomStorageEnabled(true);
                settings.setCacheMode(-1);
                settings.setDatabaseEnabled(true);
            }
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setAllowContentAccess(true);
            settings.setAllowFileAccess(true);
            if (i2 >= 16) {
                settings.setAllowFileAccessFromFileURLs(false);
                settings.setAllowUniversalAccessFromFileURLs(false);
            }
            ir1 pathObservable = getPathObservable("databases");
            pathObservable.f7405 = e10.m5018();
            pathObservable.f7407 = e10.m5045();
            pathObservable.m6151(new ns1() { // from class: acr.browser.lightning.view.LightningView.2
                final /* synthetic */ WebSettings val$settings;

                public AnonymousClass2(WebSettings settings2) {
                    r2 = settings2;
                }

                @Override // i.ns1
                public void onComplete() {
                }

                @Override // i.ns1
                public void onNext(File file) {
                    if (LightningView.API < 19) {
                        r2.setDatabasePath(file.getPath());
                    }
                }
            });
        }
    }

    private void injectAjaxOverrideScript(WebView webView) {
        rz0.m8940(webView, LightningDocumentStartJavaScript.AJAX_OVERRIDE, null);
    }

    private void injectBlobInterceptScript(WebView webView) {
        rz0.m8940(webView, LightningDocumentStartJavaScript.BLOB_INTERCEPT_FALLBACK, null);
    }

    private void injectPopupOverrideScript(WebView webView) {
        rz0.m8940(webView, LightningDocumentStartJavaScript.POPUP_OVERRIDE, null);
    }

    private void injectWebSocketOverrideScript(WebView webView) {
        rz0.m8940(webView, LightningDocumentStartJavaScript.WEB_SOCKET_OVERRIDE, null);
    }

    private void installLongPressCaptureScript(WebView webView) {
        this.mLongPressScriptInstalled = false;
        if (this.mDocumentStartScriptSupported) {
            try {
                da3.m4805(webView, rz0.m8955(this.mActivity, "element_long_press.js").replace("__IDM_LONG_PRESS_NONCE__", JSONObject.quote(this.mLongPressCapture.nonce)), Collections.singleton("*"));
                this.mLongPressScriptInstalled = true;
            } catch (Exception unused) {
            }
        }
    }

    private void installStaticDocumentStartScripts(WebView webView) {
        this.mStaticDocumentStartScriptsInstalled = false;
        if (this.mDocumentStartScriptSupported) {
            try {
                da3.m4805(webView, LightningDocumentStartJavaScript.getCombined(true, true, true, true, true, true, true), Collections.singleton("*"));
                this.mStaticDocumentStartScriptsInstalled = true;
            } catch (Exception unused) {
            }
        }
    }

    private boolean isDesktopUserAgent(String str, String str2) {
        int m7906;
        if (isDesktopMode(str, true) || (m7906 = d43.m4567(this.mActivity).m7906(str)) == 2) {
            return true;
        }
        if (m7906 == 4) {
            return isDesktopUserAgentString(str2);
        }
        return false;
    }

    private static boolean isDesktopUserAgentString(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return str.contains("Windows NT") || str.contains("Macintosh") || str.contains("X11") || (str.contains("Linux") && !str.contains("Android"));
    }

    private boolean isLongPressCaptureReady() {
        lz2 lz2Var;
        return this.mLongPressScriptInstalled && (lz2Var = this.userScriptAPI) != null && !lz2Var.f9250 && this.mLongPressCapture.isReady(this.userScriptAPI.getDocumentGeneration());
    }

    private static boolean isWow64UserAgent(String str) {
        return str != null && str.contains("WOW64");
    }

    public static boolean lambda$awaitResourceTypeHint$5(lz2 lz2Var, int i2) {
        return (lz2Var == null || lz2Var.f9250 || lz2Var.getDocumentGeneration() != i2) ? false : true;
    }

    public /* synthetic */ void lambda$getOriginalUrl$4(StringBuilder sb, CountDownLatch countDownLatch) {
        sb.setLength(0);
        EWebView eWebView = this.mWebView;
        if (eWebView != null && eWebView.getOriginalUrl() != null) {
            sb.append(this.mWebView.getOriginalUrl());
        }
        countDownLatch.countDown();
    }

    public /* synthetic */ void lambda$getUrl$3(StringBuilder sb, CountDownLatch countDownLatch) {
        sb.setLength(0);
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            sb.append(d43.m4429(eWebView.getUrl()));
        }
        countDownLatch.countDown();
    }

    public /* synthetic */ boolean lambda$initWebView$0(View view) {
        HideElementLongPressAction beginPageLongPress;
        try {
            WebView.HitTestResult hitTestResult = ((WebView) view).getHitTestResult();
            boolean z = hitTestResult.getType() == 7 || hitTestResult.getType() == 8 || hitTestResult.getType() == 5;
            if (this.mCanTriggerLongPress && isLongPressCaptureReady() && (beginPageLongPress = beginPageLongPress()) != null && !beginPageLongPress.menuRequested && beginPageLongPress.isCurrent()) {
                if (this.mLongPressCapture.arm(beginPageLongPress.token, beginPageLongPress.documentGeneration, !z, beginPageLongPress.touchDownTime, beginPageLongPress.deadlineUptime)) {
                    return false;
                }
            }
            return z;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static /* synthetic */ Integer lambda$isXHRConsumeAndGet$6(boolean[] zArr, Integer num, Integer num2) {
        zArr[0] = true;
        if (num2.intValue() > 1) {
            return Integer.valueOf(num2.intValue() - 1);
        }
        return null;
    }

    public void lambda$setupJavascriptListeners$2(WebView webView, lz2 lz2Var) {
        if (webView != this.mWebView || lz2Var != this.userScriptAPI || lz2Var.f9250 || this.mStaticDocumentStartScriptsInstalled) {
            return;
        }
        injectAjaxOverrideScript(webView);
    }

    public static /* synthetic */ boolean lambda$unregisterUserscriptMenuItemsForFrame$7(String str, f23 f23Var) {
        return f23Var.f5352.startsWith(str);
    }

    public void lambda$verifyLongPressCapture$1(WebView webView, HideElementLongPressCapture hideElementLongPressCapture, int i2, String str, String str2) {
        lz2 lz2Var;
        if (webView != this.mWebView || hideElementLongPressCapture != this.mLongPressCapture || (lz2Var = this.userScriptAPI) == null || lz2Var.f9250 || i2 != this.userScriptAPI.getDocumentGeneration() || !TextUtils.equals(str, getUrl()) || str2 == null || "null".equals(str2)) {
            return;
        }
        try {
            String optString = new JSONObject(str2).optString("documentId", "");
            if (optString.isEmpty() || optString.length() > 128) {
                return;
            }
            hideElementLongPressCapture.ready(i2, optString);
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0185, code lost:
    
        if (r10.hideElementMenu != null) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0191, code lost:
    
        if (r10 != null) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x01a8, code lost:
    
        r10.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x01a6, code lost:
    
        if (r10 != null) goto L201;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean longClickPage(String str, String str2, String str3, boolean z, boolean z2, HideElementLongPressAction hideElementLongPressAction) {
        HideElementLongPressAction hideElementLongPressAction2;
        Throwable th;
        boolean z3;
        String extra;
        LightningDialogBuilder lightningDialogBuilder;
        Activity activity;
        boolean isIncognito;
        String userAgent;
        LightningDialogBuilder lightningDialogBuilder2;
        c01 loadingOverlaySubject;
        boolean isIncognito2;
        String userAgent2;
        EWebView eWebView = this.mWebView;
        boolean z4 = false;
        if (eWebView != null) {
            try {
                WebView.HitTestResult hitTestResult = eWebView.getHitTestResult();
                String url = this.mWebView.getUrl();
                if (url != null) {
                    try {
                        if (ay2.m3571(url)) {
                            if (url.endsWith(BookmarkPage.FILENAME)) {
                                if (str == null) {
                                    if (hitTestResult != null && hitTestResult.getExtra() != null) {
                                        str = hitTestResult.getExtra();
                                    }
                                }
                                this.mBookmarksDialogBuilder.showLongPressedDialogForBookmarkUrl(this.mActivity, str);
                                hideElementLongPressAction2 = hideElementLongPressAction;
                                z4 = true;
                                if (!z4) {
                                }
                            }
                            hideElementLongPressAction2 = hideElementLongPressAction;
                            if (!z4) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        hideElementLongPressAction2 = hideElementLongPressAction;
                        try {
                            th.printStackTrace();
                            d43.m4315(this.mActivity, th.getMessage(), 1);
                            if (!z4) {
                            }
                            return z4;
                        } finally {
                        }
                    }
                }
                if (str != null) {
                    if (hitTestResult != null) {
                        if ((z || hitTestResult.getType() == 0) && !TextUtils.isEmpty(str2)) {
                            lightningDialogBuilder2 = this.mBookmarksDialogBuilder;
                            loadingOverlaySubject = this.mUIController.getLoadingOverlaySubject();
                            isIncognito2 = isIncognito();
                            if (str.toLowerCase(Locale.ROOT).startsWith("javascript:")) {
                                str = str2;
                            }
                            userAgent2 = getUserAgent();
                        } else if (hitTestResult.getType() == 8) {
                            str2 = hitTestResult.getExtra();
                            boolean m4749 = d43.m4749(str2);
                            lightningDialogBuilder = this.mBookmarksDialogBuilder;
                            if (!m4749) {
                                c01 loadingOverlaySubject2 = this.mUIController.getLoadingOverlaySubject();
                                isIncognito2 = isIncognito();
                                userAgent2 = getUserAgent();
                                loadingOverlaySubject = loadingOverlaySubject2;
                                lightningDialogBuilder2 = lightningDialogBuilder;
                            }
                        } else {
                            int type = hitTestResult.getType();
                            LightningDialogBuilder lightningDialogBuilder3 = this.mBookmarksDialogBuilder;
                            if (type == 5) {
                                lightningDialogBuilder3.showLongPressImageDialog(this.mUIController.getLoadingOverlaySubject(), isIncognito(), this, str, getUserAgent(), url, null, str3, z2, hideElementLongPressAction);
                                hideElementLongPressAction2 = hideElementLongPressAction;
                                z3 = true;
                            } else {
                                lightningDialogBuilder = lightningDialogBuilder3;
                            }
                        }
                        lightningDialogBuilder2.showLongPressImageDialog(loadingOverlaySubject, isIncognito2, this, str, userAgent2, url, str2, str3, z2, hideElementLongPressAction);
                        hideElementLongPressAction2 = hideElementLongPressAction;
                        z3 = true;
                    } else {
                        lightningDialogBuilder = this.mBookmarksDialogBuilder;
                    }
                    activity = this.mActivity;
                    isIncognito = isIncognito();
                    userAgent = getUserAgent();
                    extra = str;
                    lightningDialogBuilder.showLongPressLinkDialog(activity, isIncognito, this, extra, userAgent, url, str3, z2, hideElementLongPressAction);
                    hideElementLongPressAction2 = hideElementLongPressAction;
                    z3 = true;
                } else {
                    if (hitTestResult != null) {
                        if ((z || hitTestResult.getType() == 0) && !TextUtils.isEmpty(str2)) {
                            this.mBookmarksDialogBuilder.showLongPressImageDialog(this.mUIController.getLoadingOverlaySubject(), isIncognito(), this, str2, getUserAgent(), url, null, str3, z2, hideElementLongPressAction);
                            hideElementLongPressAction2 = hideElementLongPressAction;
                            z3 = true;
                        } else {
                            extra = hitTestResult.getExtra();
                            if (!TextUtils.isEmpty(extra)) {
                                if (hitTestResult.getType() == 8 || hitTestResult.getType() == 5) {
                                    hideElementLongPressAction2 = hideElementLongPressAction;
                                    try {
                                        this.mBookmarksDialogBuilder.showLongPressImageDialog(this.mUIController.getLoadingOverlaySubject(), isIncognito(), this, extra, getUserAgent(), url, null, str3, z2, hideElementLongPressAction2);
                                        z3 = true;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        th = th;
                                        th.printStackTrace();
                                        d43.m4315(this.mActivity, th.getMessage(), 1);
                                        if (!z4) {
                                        }
                                        return z4;
                                    }
                                } else {
                                    lightningDialogBuilder = this.mBookmarksDialogBuilder;
                                    activity = this.mActivity;
                                    isIncognito = isIncognito();
                                    userAgent = getUserAgent();
                                    lightningDialogBuilder.showLongPressLinkDialog(activity, isIncognito, this, extra, userAgent, url, str3, z2, hideElementLongPressAction);
                                    hideElementLongPressAction2 = hideElementLongPressAction;
                                    z3 = true;
                                }
                            }
                        }
                    }
                    hideElementLongPressAction2 = hideElementLongPressAction;
                    z3 = false;
                }
                if (!z3 && hideElementLongPressAction2 != null) {
                    try {
                        if (hideElementLongPressAction2.claimed && !hideElementLongPressAction2.webViewMenuShown) {
                            hideElementLongPressAction2.hideElementMenu = this.mBookmarksDialogBuilder.showLongPressHideElementDialog(this.mActivity, hideElementLongPressAction2.pageUrl, z2, hideElementLongPressAction2);
                        }
                    } catch (Throwable th4) {
                        z4 = z3;
                        th = th4;
                        th.printStackTrace();
                        d43.m4315(this.mActivity, th.getMessage(), 1);
                        if (!z4) {
                        }
                        return z4;
                    }
                }
                z4 = z3;
                if (!z4) {
                }
            } catch (Throwable th5) {
                th = th5;
                hideElementLongPressAction2 = hideElementLongPressAction;
            }
        }
        return z4;
    }

    private static String normalizeDottedVersion(String str, int i2) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        for (int length = str.split("\\.").length; length < i2; length++) {
            str = str.concat(".0");
        }
        return str;
    }

    private static String normalizePullRefreshStateUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int indexOf = str.indexOf(35);
        return indexOf >= 0 ? str.substring(0, indexOf) : str;
    }

    private void notifyUserscriptMenuChanged() {
        Runnable runnable = this.userscriptMenuChangeListener;
        if (runnable != null) {
            p7.m8078().m8117(runnable);
        }
    }

    public void requestLongPressMenu(HideElementLongPressAction hideElementLongPressAction) {
        if (this.mWebView != null) {
            Message obtainMessage = this.mWebViewHandler.obtainMessage();
            obtainMessage.obj = hideElementLongPressAction;
            this.mWebView.requestFocusNodeHref(obtainMessage);
        }
    }

    private void resetLongPressCapture() {
        this.mLongPressCapture.reset();
        this.mLoggedHitPoint = null;
        HideElementLongPressAction hideElementLongPressAction = this.mLongPressAction;
        if (hideElementLongPressAction != null) {
            this.mWebViewHandler.removeCallbacks(hideElementLongPressAction.nativeFallback);
        }
        this.mLongPressAction = null;
        this.mHandledLongPressDownTime = Long.MIN_VALUE;
    }

    private void setColorMode(int i2) {
        ColorMatrixColorFilter colorMatrixColorFilter;
        boolean z = false;
        this.mInvertPage = false;
        if (i2 != 0) {
            z = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(0.0f);
                    this.mPaint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                } else if (i2 == 3) {
                    ColorMatrix colorMatrix2 = new ColorMatrix();
                    colorMatrix2.set(sNegativeColorArray);
                    ColorMatrix colorMatrix3 = new ColorMatrix();
                    colorMatrix3.setSaturation(0.0f);
                    ColorMatrix colorMatrix4 = new ColorMatrix();
                    colorMatrix4.setConcat(colorMatrix2, colorMatrix3);
                    colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix4);
                } else {
                    if (i2 != 4) {
                        return;
                    }
                    this.mPaint.setColorFilter(new ColorMatrixColorFilter(sIncreaseContrastColorArray));
                }
                setHardwareRendering();
                return;
            }
            colorMatrixColorFilter = new ColorMatrixColorFilter(sNegativeColorArray);
            this.mPaint.setColorFilter(colorMatrixColorFilter);
            setHardwareRendering();
        } else {
            this.mPaint.setColorFilter(null);
            setNormalRendering();
        }
        this.mInvertPage = z;
    }

    private void setHardwareRendering() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.setLayerType(2, this.mPaint);
        }
    }

    private void setNormalRendering() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.setLayerType(0, null);
        }
    }

    private void setUserAgent(Context context, int i2) {
        String url;
        String m4524;
        String url2;
        String m4525;
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            WebSettings settings = eWebView.getSettings();
            if (i2 != 1) {
                if (i2 == 2) {
                    url2 = getUrl();
                    m4525 = d43.m4525(context);
                } else if (i2 == 3) {
                    url2 = getUrl();
                    m4525 = d43.m4573(context);
                } else {
                    if (i2 != 4) {
                        return;
                    }
                    url = getUrl();
                    m4524 = d43.m4429(d43.m4567(this.mActivity).m7936(getUrl(), d43.m4524(this.mActivity, sDefaultUserAgent), true));
                }
                setWebViewUserAgentString(settings, url2, m4525, true);
                return;
            }
            url = getUrl();
            m4524 = d43.m4524(this.mActivity, sDefaultUserAgent);
            setWebViewUserAgentString(settings, url, m4524, true);
        }
    }

    private static List<by2> shuffleBrandVersions(List<by2> list, int i2) {
        int[][] iArr = BRAND_VERSION_ORDERS;
        int[] iArr2 = iArr[Math.floorMod(i2, iArr.length)];
        ArrayList arrayList = new ArrayList(list);
        for (int i3 = 0; i3 < iArr2.length; i3++) {
            arrayList.set(iArr2[i3], list.get(i3));
        }
        return arrayList;
    }

    public static void syncChromeClientHintHeaders(Map<String, String> map, String str, boolean z, String str2) {
        try {
            if (map.containsKey(RequestedWithHeaderPolicy.HEADER_REQUESTED_WITH)) {
                String chromeClientHintUa = getChromeClientHintUa(str, str2);
                String chromeClientHintMobile = getChromeClientHintMobile(z);
                String chromeClientHintPlatform = getChromeClientHintPlatform(str);
                map.put(HEADER_SEC_CH_UA, chromeClientHintUa);
                map.put(HEADER_SEC_CH_UA_MOBILE, chromeClientHintMobile);
                map.put(HEADER_SEC_CH_UA_PLATFORM, chromeClientHintPlatform);
            } else {
                map.remove(HEADER_SEC_CH_UA);
                map.remove(HEADER_SEC_CH_UA_MOBILE);
                map.remove(HEADER_SEC_CH_UA_PLATFORM);
            }
        } catch (Throwable unused) {
            map.remove(HEADER_SEC_CH_UA);
            map.remove(HEADER_SEC_CH_UA_MOBILE);
            map.remove(HEADER_SEC_CH_UA_PLATFORM);
        }
    }

    private void verifyLongPressCapture(final WebView webView, final String str) {
        lz2 lz2Var;
        if (!this.mLongPressScriptInstalled || webView != this.mWebView || (lz2Var = this.userScriptAPI) == null || lz2Var.f9250 || ay2.m3571(str)) {
            return;
        }
        final HideElementLongPressCapture hideElementLongPressCapture = this.mLongPressCapture;
        final int documentGeneration = this.userScriptAPI.getDocumentGeneration();
        webView.evaluateJavascript("(function(){var c=window.__idm_lpc;return c?{documentId:c.documentId}:null;})()", new ValueCallback() { // from class: acr.browser.lightning.view.c0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                LightningView.this.lambda$verifyLongPressCapture$1(webView, hideElementLongPressCapture, documentGeneration, str, (String) obj);
            }
        });
    }

    /* renamed from: ۦۖۢ */
    public static /* synthetic */ void m1969(LightningView lightningView, WebView webView, lz2 lz2Var) {
        lightningView.lambda$setupJavascriptListeners$2(webView, lz2Var);
    }

    public void addCosmeticResourceIfNotAdded(String str, String str2, String str3) {
        synchronized (this.cosmeticResponseLock) {
            if (this.cosmeticResponse == null) {
                ai aiVar = new ai(this.mId, str, TextUtils.concat(d43.m4429(str2), "\n", d43.m4429(str3)).toString().trim());
                this.cosmeticResponse = aiVar;
                this.resourceList.m5447(aiVar);
            }
        }
    }

    public void addResource(ai aiVar) {
        try {
            a52 a52Var = aiVar.f2731;
            bk0 bk0Var = bk0.COSMETIC;
            if (a52Var != null || aiVar.f2732 == bk0Var) {
                this.resourceList.m5447(aiVar);
                if (aiVar.f2732 == bk0Var || !aiVar.f2738) {
                    return;
                }
                this.blockedResourceCount.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public boolean addResourceTypeHints(int i2, String[] strArr, boolean z) {
        lz2 lz2Var = this.userScriptAPI;
        return lz2Var != null && !lz2Var.f9250 && i2 == lz2Var.getDocumentGeneration() && this.resourceTypeHints.add(i2, strArr, z);
    }

    public void addXHR2Cache(String str, String str2) {
        try {
            if (this.xhrCache.size() >= 1024) {
                this.xhrCache.clear();
            }
            this.xhrCache.merge(Integer.valueOf(getXHRHashCode(str, str2)), 1, new a90(2));
        } catch (Throwable unused) {
        }
    }

    public u02 awaitResourceTypeHint(final lz2 lz2Var, final int i2, String str) {
        return this.resourceTypeHints.await(i2, str, new BooleanSupplier() { // from class: i.a91
            @Override // java.util.function.BooleanSupplier
            public final boolean getAsBoolean() {
                boolean lambda$awaitResourceTypeHint$5;
                lambda$awaitResourceTypeHint$5 = LightningView.lambda$awaitResourceTypeHint$5(lz2.this, i2);
                return lambda$awaitResourceTypeHint$5;
            }
        });
    }

    public boolean canGoBack() {
        LightningWebClient lightningWebClient;
        EWebView eWebView = this.mWebView;
        return eWebView != null && eWebView.canGoBack() && ((lightningWebClient = this.mLightningWebClient) == null || lightningWebClient.getHistoryNavigationOffset(this.mWebView, -1) != 0);
    }

    public boolean canGoForward() {
        LightningWebClient lightningWebClient;
        EWebView eWebView = this.mWebView;
        return eWebView != null && eWebView.canGoForward() && ((lightningWebClient = this.mLightningWebClient) == null || lightningWebClient.getHistoryNavigationOffset(this.mWebView, 1) != 0);
    }

    public boolean canHideElements() {
        return canHideElementsOn(getThreadSafeUrl());
    }

    public boolean canScrollUpForPullRefresh() {
        EWebView eWebView = this.mWebView;
        if (eWebView == null) {
            return false;
        }
        boolean canScrollUp = eWebView.canScrollUp();
        if (!this.mDocumentStartScriptSupported) {
            return canScrollUp;
        }
        if (!canScrollUp) {
            if (!this.mPageCanScrollUpForPullRefresh) {
                return false;
            }
            long j = this.mPullRefreshScrollStateTime;
            if (j <= 0 || SystemClock.elapsedRealtime() - j > PULL_REFRESH_SCROLL_STATE_TTL_MS) {
                return false;
            }
            String str = this.mPullRefreshScrollStateUrl;
            String normalizePullRefreshStateUrl = normalizePullRefreshStateUrl(getUrl());
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(normalizePullRefreshStateUrl) || !TextUtils.equals(str, normalizePullRefreshStateUrl)) {
                return false;
            }
        }
        return true;
    }

    public String claimHideElementLongPress(String str, String str2, boolean z, boolean z2, ElementHitPoint elementHitPoint) {
        return this.mLongPressCapture.claim(str, str2, z, z2, elementHitPoint, SystemClock.uptimeMillis());
    }

    public synchronized void clearFindMatches() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.clearMatches();
        }
    }

    public void clearResourceList(boolean z) {
        this.resourceTypeHints.clear();
        try {
            this.xhrCache.clear();
        } catch (Throwable unused) {
        }
        if (z) {
            try {
                synchronized (this.cosmeticResponseLock) {
                    fu fuVar = this.resourceList;
                    List<ai> list = this.resourceListLast;
                    Objects.requireNonNull(list);
                    Lock readLock = fuVar.f5775.readLock();
                    try {
                        readLock.lock();
                        Iterator it = fuVar.f5776.iterator();
                        while (it.hasNext()) {
                            list.add((ai) it.next());
                        }
                        readLock.unlock();
                        this.resourceList.m5446();
                        this.blockedResourceCount.set(0);
                        this.cosmeticResponseLast = this.cosmeticResponse;
                        this.cosmeticResponse = null;
                    } catch (Throwable th) {
                        readLock.unlock();
                        throw th;
                    }
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public void clearResourceListLast() {
        try {
            synchronized (this.cosmeticResponseLock) {
                this.resourceListLast.clear();
                this.cosmeticResponseLast = null;
            }
        } catch (Throwable unused) {
        }
    }

    public void clearUserscriptMenuChangeListener(Runnable runnable) {
        if (this.userscriptMenuChangeListener == runnable) {
            this.userscriptMenuChangeListener = null;
        }
    }

    public Message consumeOnCreateWindowMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Message remove = this.onCreateWindowMessageMap.remove(str);
        if (remove != null) {
            this.consumedOnCreateWindowMessageMap.put(str, remove);
        }
        return remove;
    }

    public boolean consumeTranslationRequested() {
        boolean z = this.translationRequested;
        this.translationRequested = false;
        return z;
    }

    public void deleteTab() {
        this.mUIController.tabCloseClicked(this);
    }

    public boolean destroyRendererWebView(WebView webView) {
        boolean z = this.mWebView == webView;
        if (z) {
            resetLongPressCapture();
            resetTranslationState();
            this.mUIController.onTranslationPageChanged(this);
            PasswordAutofillManager passwordAutofillManager = this.mPasswordAutofillManager;
            if (passwordAutofillManager != null) {
                passwordAutofillManager.onRenderProcessGone();
            }
            lz2 lz2Var = this.userScriptAPI;
            if (lz2Var != null && !lz2Var.f9250) {
                lz2 lz2Var2 = this.userScriptAPI;
                if (lz2Var2.f9245 == this.mWebView) {
                    rz0.m8947(lz2Var2);
                    k13.m6389(lz2Var2.f9252).m6418(lz2Var2);
                    lz2Var2.f9236 = false;
                    lz2Var2.f9269 = false;
                    lz2Var2.f9245 = null;
                    lz2Var2.f9260.incrementAndGet();
                    lz2Var2.m7093();
                    lz2Var2.f9237.clear();
                    synchronized (lz2Var2.f9238) {
                        lz2Var2.f9270 = 0;
                        lz2Var2.f9264 = null;
                        lz2Var2.f9262 = null;
                        lz2Var2.f9263 = null;
                        lz2Var2.f9267 = null;
                    }
                    lz2Var2.f9242 = null;
                    lz2Var2.f9241 = null;
                    lz2Var2.f9235 = null;
                    lz2Var2.f9234 = null;
                    lz2Var2.m7091();
                }
            }
            synchronized (this.userscriptMenuItems) {
                this.userscriptMenuItems.clear();
            }
            notifyUserscriptMenuChanged();
            this.mWebView = null;
        }
        this.mUIController.onRendererWebViewGone(webView);
        ViewParent parent = webView.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(webView);
        }
        webView.destroy();
        if (webView instanceof EWebView) {
            ((EWebView) webView).destroy2();
        }
        return z;
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.evaluateJavascript(str, valueCallback);
        } else if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
    }

    public synchronized void find(String str, WebViewTextFindListener webViewTextFindListener) {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.findInPage(str, webViewTextFindListener);
        }
    }

    public synchronized void findNext(WebViewTextFindListener webViewTextFindListener) {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.findNext(true, webViewTextFindListener);
        }
    }

    public synchronized void findPrevious(WebViewTextFindListener webViewTextFindListener) {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.findNext(false, webViewTextFindListener);
        }
    }

    public synchronized void freeMemory() {
    }

    public AdBlock getAdblock() {
        return this.mAdBlock;
    }

    public Map<String, String> getAdditionalHeaders(String str) {
        if (this.mLightningWebClient == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.mLightningWebClient.getAdditionalHeaders(str);
    }

    public ai getAjaxResponse(String str, String str2, String str3, boolean z) {
        try {
            return this.mAdBlock.getAjaxResponse(true, getId(), str, str2, z, str3);
        } catch (Throwable unused) {
            ai aiVar = new ai(0);
            aiVar.f2731 = null;
            return aiVar;
        }
    }

    public Activity getAppActivity() {
        return this.mActivity;
    }

    public int getBlockedResourceCount() {
        return this.blockedResourceCount.get();
    }

    public BrowserPresenter getBrowserPresenter() {
        return this.mBrowserPresenter;
    }

    public SslCertificate getCertificate() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            return eWebView.getCertificate();
        }
        return null;
    }

    public HitResult getClickHitResult() {
        return this.clickHitResult;
    }

    public String getCosmeticFilterRunnerFlag() {
        return this.mCosmeticFilterRunnerFlag;
    }

    public String getCurrentOrPreviousUrl() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            return eWebView.getCurrentOrPreviousUrl();
        }
        return null;
    }

    public String getCurrentUrl() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            return eWebView.getCurrentUrl();
        }
        return null;
    }

    public String getCurrentUrlForReferer() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            return eWebView.getCurrentUrlForReferer();
        }
        return null;
    }

    public String getDefaultUserAgent() {
        return d43.m4524(this.mActivity, sDefaultUserAgent);
    }

    public DownloadInfo getDownloadInfo() {
        return this.mDownloadInfo;
    }

    public IDMDownloadListener getDownloadListener() {
        return this.mDownloadListener;
    }

    public Bitmap getFavicon() {
        return this.mTitle.getFavicon(this.mUIController.getUseDarkTheme(), getUrlForDisplayOnly());
    }

    public List<WebHistoryItem> getHistoryStack(boolean z) {
        ArrayList arrayList = new ArrayList();
        EWebView eWebView = this.mWebView;
        try {
            if (!z) {
                WebBackForwardList copyBackForwardList = eWebView.copyBackForwardList();
                int currentIndex = copyBackForwardList.getCurrentIndex();
                while (true) {
                    currentIndex++;
                    if (currentIndex >= copyBackForwardList.getSize()) {
                        break;
                    }
                    arrayList.add(copyBackForwardList.getItemAtIndex(currentIndex));
                }
            } else {
                WebBackForwardList copyBackForwardList2 = eWebView.copyBackForwardList();
                int currentIndex2 = copyBackForwardList2.getCurrentIndex();
                while (true) {
                    currentIndex2--;
                    if (currentIndex2 < 0) {
                        break;
                    }
                    arrayList.add(copyBackForwardList2.getItemAtIndex(currentIndex2));
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public List<EWebHistoryItem> getHistoryStack(boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        try {
            WebBackForwardList copyBackForwardList = this.mWebView.copyBackForwardList();
            if (z) {
                int size = copyBackForwardList.getSize() - 1;
                while (size >= 0) {
                    arrayList.add(new EWebHistoryItem(copyBackForwardList.getItemAtIndex(size), size == copyBackForwardList.getCurrentIndex()));
                    size--;
                }
            } else if (z2) {
                for (int currentIndex = copyBackForwardList.getCurrentIndex() - 1; currentIndex >= 0; currentIndex--) {
                    arrayList.add(new EWebHistoryItem(copyBackForwardList.getItemAtIndex(currentIndex), false));
                }
            } else {
                for (int currentIndex2 = copyBackForwardList.getCurrentIndex() + 1; currentIndex2 < copyBackForwardList.getSize(); currentIndex2++) {
                    arrayList.add(new EWebHistoryItem(copyBackForwardList.getItemAtIndex(currentIndex2), false));
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public int getId() {
        return this.mId;
    }

    public boolean getInvertePage() {
        return this.mInvertPage;
    }

    public JSInterface getJsInterface() {
        return this.jsInterface;
    }

    public Bundle getLazyLoadBundle() {
        return this.mLazyLoadBundle;
    }

    public LightningWebClient getLightningWebClient() {
        return this.mLightningWebClient;
    }

    public String getNewTabReferer() {
        return this.newTabReferer;
    }

    public String getNewTabUrl() {
        return this.newTabUrl;
    }

    public int getOpenerTabId() {
        return this.openerTabId;
    }

    public int getOrderId() {
        return this.mOrderId;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:13:0x003e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    public java.lang.String getOriginalUrl() {
        /*
            r5 = this;
            acr.browser.lightning.view.EWebView r0 = r5.mWebView     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L3e
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L3e
            android.os.Handler r1 = r5.mGetUrlHandler     // Catch: java.lang.Throwable -> L3e
            android.os.Looper r1 = r1.getLooper()     // Catch: java.lang.Throwable -> L3e
            java.lang.Thread r1 = r1.getThread()     // Catch: java.lang.Throwable -> L3e
            if (r0 != r1) goto L1d
            acr.browser.lightning.view.EWebView r5 = r5.mWebView     // Catch: java.lang.Throwable -> L3e
            java.lang.String r5 = r5.getOriginalUrl()     // Catch: java.lang.Throwable -> L3e
            if (r5 != 0) goto L40
            goto L3e
        L1d:
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch     // Catch: java.lang.Throwable -> L3e
            r1 = 1
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L3e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3e
            r2.<init>()     // Catch: java.lang.Throwable -> L3e
            android.os.Handler r3 = r5.mGetUrlHandler     // Catch: java.lang.Throwable -> L3e
            i.b91 r4 = new i.b91     // Catch: java.lang.Throwable -> L3e
            r4.<init>(r5, r2, r0, r1)     // Catch: java.lang.Throwable -> L3e
            r3.post(r4)     // Catch: java.lang.Throwable -> L3e
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L3e
            r3 = 100
            r0.await(r3, r5)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Throwable -> L3e
            goto L40
        L3e:
            java.lang.String r5 = ""
        L40:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: acr.browser.lightning.view.LightningView.getOriginalUrl():java.lang.String");
    }

    public long getPageLoadedTime() {
        return this.mPageLoadedTime;
    }

    public PasswordAutofillManager getPasswordAutofillManager() {
        return this.mPasswordAutofillManager;
    }

    public int getProgress() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            return eWebView.getProgress();
        }
        return 100;
    }

    public String getReferer(String str) {
        LightningWebClient lightningWebClient = this.mLightningWebClient;
        if (lightningWebClient != null && lightningWebClient.isRefererSuppressed(str)) {
            return "";
        }
        LightningWebClient lightningWebClient2 = this.mLightningWebClient;
        String str2 = null;
        String refererFromCache = lightningWebClient2 != null ? lightningWebClient2.getRefererFromCache(str) : null;
        if (!d43.m4750(str)) {
            return d43.m4429(refererFromCache, getCurrentUrlForReferer());
        }
        if (TextUtils.isEmpty(refererFromCache) || d43.m4273(refererFromCache, str, "about:blank") || d43.m4755(refererFromCache)) {
            refererFromCache = getNewTabReferer();
            if (!d43.m4750(refererFromCache) || d43.m4755(refererFromCache)) {
                refererFromCache = getOriginalUrl();
                if (!d43.m4750(refererFromCache) || d43.m4755(refererFromCache)) {
                    String currentUrlForReferer = getCurrentUrlForReferer();
                    if (d43.m4750(currentUrlForReferer) && !d43.m4755(currentUrlForReferer)) {
                        return currentUrlForReferer;
                    }
                    ur0 m9531 = ur0.m9531(str);
                    if (m9531 != null && m9531.f14828 != va3.GOOGLE_DRIVE_FOLDER) {
                        str2 = m9531.m9534();
                    }
                    return d43.m4429(str2, currentUrlForReferer);
                }
            }
        }
        return refererFromCache;
    }

    public Map<String, String> getRequestHeaders() {
        return this.mRequestHeaders;
    }

    public fu getResourceList() {
        return this.resourceList;
    }

    public u02 getResourceTypeHint(String str) {
        lz2 lz2Var = this.userScriptAPI;
        if (lz2Var == null || lz2Var.f9250) {
            return null;
        }
        return this.resourceTypeHints.get(lz2Var.getDocumentGeneration(), str);
    }

    public ServiceWorkerDownloadBridge getServiceWorkerDownloads() {
        return this.mServiceWorkerDownloads;
    }

    public SnifferFilterInfo getSnifferFilterInfo() {
        return this.snifferFilterInfo;
    }

    public SslState getSslState() {
        LightningWebClient lightningWebClient = this.mLightningWebClient;
        if (lightningWebClient != null) {
            return lightningWebClient.getSslState();
        }
        return null;
    }

    public Object getTag() {
        return this.mTag;
    }

    public List<ThreadInfo> getThreadInfoList() {
        return this.mThreadInfoList;
    }

    public String getThreadSafeUrl() {
        return p7.m8078().m8103() ? getUrl() : getCurrentUrl();
    }

    public String getTitle() {
        return this.mTitle.getTitle();
    }

    public LightningViewTitle getTitleInfo() {
        return this.mTitle;
    }

    public int getTranslationPageGeneration() {
        return this.translationPageGeneration;
    }

    public String getTranslationSourceLanguage() {
        return this.translationSourceLanguage;
    }

    public String getTranslationTargetLanguage() {
        return this.translationTargetLanguage;
    }

    public UIController getUIController() {
        return this.mUIController;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:13:0x003f
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    public java.lang.String getUrl() {
        /*
            r5 = this;
            acr.browser.lightning.view.EWebView r0 = r5.mWebView     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L3f
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L3f
            android.os.Handler r1 = r5.mGetUrlHandler     // Catch: java.lang.Throwable -> L3f
            android.os.Looper r1 = r1.getLooper()     // Catch: java.lang.Throwable -> L3f
            java.lang.Thread r1 = r1.getThread()     // Catch: java.lang.Throwable -> L3f
            if (r0 != r1) goto L1d
            acr.browser.lightning.view.EWebView r5 = r5.mWebView     // Catch: java.lang.Throwable -> L3f
            java.lang.String r5 = r5.getUrl()     // Catch: java.lang.Throwable -> L3f
            if (r5 != 0) goto L41
            goto L3f
        L1d:
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch     // Catch: java.lang.Throwable -> L3f
            r1 = 1
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L3f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3f
            r1.<init>()     // Catch: java.lang.Throwable -> L3f
            android.os.Handler r2 = r5.mGetUrlHandler     // Catch: java.lang.Throwable -> L3f
            i.b91 r3 = new i.b91     // Catch: java.lang.Throwable -> L3f
            r4 = 0
            r3.<init>(r5, r1, r0, r4)     // Catch: java.lang.Throwable -> L3f
            r2.post(r3)     // Catch: java.lang.Throwable -> L3f
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L3f
            r2 = 100
            r0.await(r2, r5)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Throwable -> L3f
            goto L41
        L3f:
            java.lang.String r5 = ""
        L41:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: acr.browser.lightning.view.LightningView.getUrl():java.lang.String");
    }

    public String getUrlForDisplayOnly() {
        Bundle bundle = this.mLazyLoadBundle;
        return d43.m4429(bundle != null ? bundle.getString(TabsManager.URL_KEY) : null, getThreadSafeUrl());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public String getUserAgent() {
        try {
            this = (this.mWebView == null || !p7.m8078().m8103()) ? this.mUserAgent : this.mWebView.getSettings().getUserAgentString();
            return this;
        } catch (Throwable unused) {
            return this.mUserAgent;
        }
    }

    public String getUserAgentString() {
        return this.mUserAgent;
    }

    public lz2 getUserScriptAPI() {
        return this.userScriptAPI;
    }

    public Map<String, f23> getUserscriptMenuItems() {
        LinkedHashMap linkedHashMap;
        synchronized (this.userscriptMenuItems) {
            linkedHashMap = new LinkedHashMap(this.userscriptMenuItems);
        }
        return linkedHashMap;
    }

    public r01 getUserscriptUIMethods() {
        return this.mUserscriptUIMethods;
    }

    public ai getWebSocketResponse(String str, String str2, boolean z) {
        try {
            return this.mAdBlock.getWebSocketResponse(true, getId(), str, str2, z);
        } catch (Throwable unused) {
            ai aiVar = new ai(0);
            aiVar.f2731 = null;
            return aiVar;
        }
    }

    public EWebView getWebView() {
        return this.mWebView;
    }

    public String getWebViewUserAgent() {
        return sDefaultUserAgent;
    }

    public synchronized void goBack() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            if (eWebView.canGoBack()) {
                LightningWebClient lightningWebClient = this.mLightningWebClient;
                int historyNavigationOffset = lightningWebClient != null ? lightningWebClient.getHistoryNavigationOffset(this.mWebView, -1) : -1;
                if (historyNavigationOffset != 0) {
                    LightningWebClient lightningWebClient2 = this.mLightningWebClient;
                    if (lightningWebClient2 != null) {
                        lightningWebClient2.setBackPressed(this.mWebView, true);
                    }
                    clearResourceList(true);
                    this.mWebView.goBackOrForward(historyNavigationOffset);
                }
            } else {
                this.mWebView.goBack();
            }
        }
    }

    public synchronized void goForward() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            if (eWebView.canGoForward()) {
                LightningWebClient lightningWebClient = this.mLightningWebClient;
                int historyNavigationOffset = lightningWebClient != null ? lightningWebClient.getHistoryNavigationOffset(this.mWebView, 1) : 1;
                if (historyNavigationOffset != 0) {
                    LightningWebClient lightningWebClient2 = this.mLightningWebClient;
                    if (lightningWebClient2 != null) {
                        lightningWebClient2.setForwardPressed(this.mWebView, true);
                    }
                    clearResourceList(true);
                    this.mWebView.goBackOrForward(historyNavigationOffset);
                }
            } else {
                this.mWebView.goForward();
            }
        }
    }

    public boolean hasCloudFlareError(String str) {
        try {
            return this.mLightningWebClient.hasCloudFlareError(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean hasFavicon() {
        return this.mTitle.hasFavicon(getUrlForDisplayOnly());
    }

    public boolean hideSelectedElement(Runnable runnable) {
        return canHideElements() && ((BrowserActivity) this.mActivity).startElementPickerFromSelection(this, runnable);
    }

    public synchronized void initializePreferences(Context context, boolean z, String str) {
        int m7912;
        WebSettings.PluginState pluginState;
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            WebSettings settings = eWebView.getSettings();
            String url = getUrl();
            boolean z2 = false;
            rz0.m9085(this.mWebView, TextUtils.isEmpty(str) ? url : str, false, true);
            this.mWebView.setSystemAutofillEnabled(d43.m4567(this.mActivity).f11203);
            boolean z3 = d43.m4567(this.mActivity).f11263;
            Map<String, String> map = this.mRequestHeaders;
            if (z3) {
                map.put(HEADER_DNT, HomeTabInfo.ALL_FRAG_POS);
            } else {
                map.remove(HEADER_DNT);
            }
            boolean z4 = d43.m4567(this.mActivity).f11262;
            Map<String, String> map2 = this.mRequestHeaders;
            if (z4) {
                map2.put(HEADER_SAVEDATA, HomeTabInfo.ALL_FRAG_POS);
            } else {
                map2.remove(HEADER_SAVEDATA);
            }
            RequestedWithHeaderPolicy.applyGlobal(this.mRequestHeaders, d43.m4567(this.mActivity));
            RequestedWithHeaderPolicy.synchronize(this.mWebView, this.mRequestHeaders);
            settings.setDefaultTextEncodingName(d43.m4429(d43.m4567(this.mActivity).f11242, "UTF-8"));
            setColorMode(d43.m4567(this.mActivity).f11225);
            settings.setGeolocationEnabled(true);
            int i2 = API;
            if (i2 < 19) {
                int i3 = d43.m4567(this.mActivity).f11186;
                if (i3 == 0) {
                    pluginState = WebSettings.PluginState.OFF;
                } else if (i3 == 1) {
                    pluginState = WebSettings.PluginState.ON_DEMAND;
                } else if (i3 == 2) {
                    pluginState = WebSettings.PluginState.ON;
                }
                settings.setPluginState(pluginState);
            }
            if (z) {
                setUserAgent(context, d43.m4567(this.mActivity).f11227);
            }
            syncChromeClientHintHeaders(this.mRequestHeaders, url, getUserAgent());
            settings.setSaveFormData(d43.m4567(this.mActivity).f11205 && !this.mIsIncognitoTab);
            if (!ay2.m3571(str) || (!z && ay2.m3571(url))) {
                settings.setJavaScriptEnabled(true);
            } else {
                if (d43.m4567(this.mActivity).m7890(url, !z) && !d43.m4567(this.mActivity).m7927(d43.m4567(this.mActivity).f11258)) {
                    z2 = true;
                }
                settings.setJavaScriptEnabled(z2);
            }
            if (d43.m4567(this.mActivity).f11228) {
                settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
                if (i2 >= 19) {
                    try {
                        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING);
                    } catch (Exception unused) {
                    }
                }
            } else {
                settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
            }
            boolean isEmpty = TextUtils.isEmpty(str);
            Activity activity = this.mActivity;
            settings.setLoadsImagesAutomatically(!(!isEmpty ? d43.m4567(activity).m7840(str, true) : z ? d43.m4567(activity).f11218 : d43.m4567(activity).m7840(url, true)));
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setSupportMultipleWindows(d43.m4567(this.mActivity).f11136);
            settings.setUseWideViewPort(d43.m4567(this.mActivity).f11226);
            settings.setLoadWithOverviewMode(d43.m4567(this.mActivity).f11201);
            ox0 m4567 = d43.m4567(this.mActivity);
            if (TextUtils.isEmpty(str)) {
                str = url;
            }
            m4567.getClass();
            WebsiteSettingsInfo m4679 = d43.m4679(str, true);
            if (m4679 == null || (m7912 = m4679.getTextZoom()) < -1) {
                m7912 = m4567.m7912();
            }
            setTextZoom(m7912);
            CookieManager.getInstance().setAcceptThirdPartyCookies(this.mWebView, !d43.m4567(this.mActivity).f11223);
        }
    }

    public boolean isAd(int i2, String str, String str2, boolean z, Map<String, String> map, Boolean bool, Boolean bool2, Boolean bool3) {
        ai networkResponse;
        try {
            AdBlock adBlock = this.mAdBlock;
            if (adBlock != null && (networkResponse = adBlock.getNetworkResponse(false, i2, str, str2, z, map, bool, bool2, bool3)) != null) {
                if (networkResponse.f2738) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public boolean isBackPressed() {
        LightningWebClient lightningWebClient = this.mLightningWebClient;
        return lightningWebClient != null && lightningWebClient.isBackPressed();
    }

    public boolean isCloseParentTab() {
        return this.closeParentTab;
    }

    public boolean isCurrentLoggedHit(ElementHitPoint elementHitPoint) {
        HideElementLongPressAction hideElementLongPressAction;
        return elementHitPoint != null && (!elementHitPoint.mainFrame || this.mLongPressCapture.isCurrentDocument(elementHitPoint)) && (((hideElementLongPressAction = this.mLongPressAction) == null || hideElementLongPressAction.touchDownTime != this.mTouchDownTime || (!this.mLongPressAction.menuRequested && this.mLongPressAction.isCurrent())) && elementHitPoint.isForPress(this.mTouchDownTime, SystemClock.uptimeMillis()));
    }

    public boolean isCurrentLongPressToken(String str) {
        HideElementLongPressAction hideElementLongPressAction = this.mLongPressAction;
        return hideElementLongPressAction != null && hideElementLongPressAction.token.equals(str) && this.mLongPressAction.isCurrent() && !this.mLongPressAction.menuRequested && SystemClock.uptimeMillis() < this.mLongPressAction.deadlineUptime;
    }

    public boolean isCurrentTab() {
        UIController uIController = this.mUIController;
        return uIController != null && uIController.isCurrentTab(this.mId);
    }

    public boolean isDesktopMode(String str, boolean z) {
        return this.mUIController.isDesktopMode(this, str, z);
    }

    public boolean isDocumentStartScriptSupported() {
        return this.mDocumentStartScriptSupported;
    }

    public boolean isDocumentStartUserscriptPipelineInstalled() {
        lz2 lz2Var = this.userScriptAPI;
        return lz2Var != null && lz2Var.f9236;
    }

    public boolean isForegroundTab() {
        return this.isForegroundTab;
    }

    public boolean isForwardPressed() {
        LightningWebClient lightningWebClient = this.mLightningWebClient;
        return lightningWebClient != null && lightningWebClient.isForwardPressed();
    }

    public boolean isIgnoreHeader() {
        return this.ignoreHeader;
    }

    public boolean isIncognito() {
        return this.mIsIncognitoTab;
    }

    public boolean isLazyLoad() {
        return this.mLazyLoadBundle != null;
    }

    public boolean isRefreshing() {
        return this.mRefreshing;
    }

    public boolean isReloaded() {
        LightningWebClient lightningWebClient = this.mLightningWebClient;
        return lightningWebClient != null && lightningWebClient.isReloaded();
    }

    public boolean isShown() {
        EWebView eWebView = this.mWebView;
        return eWebView != null && eWebView.isShown();
    }

    public boolean isStaticDocumentStartScriptsInstalled() {
        return this.mStaticDocumentStartScriptsInstalled;
    }

    public boolean isThreadsLoading() {
        return this.threadsLoading.get();
    }

    public boolean isTranslationSourceDetected() {
        return this.translationSourceDetected;
    }

    public boolean isUserscriptInjectedMenuSupported() {
        return this.mUIController.isUserscriptInjectedMenuSupported();
    }

    public boolean isXHRConsumeAndGet(String str, String str2) {
        try {
            final boolean[] zArr = new boolean[1];
            this.xhrCache.computeIfPresent(Integer.valueOf(getXHRHashCode(str, str2)), new BiFunction() { // from class: i.c91
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    Integer lambda$isXHRConsumeAndGet$6;
                    lambda$isXHRConsumeAndGet$6 = LightningView.lambda$isXHRConsumeAndGet$6(zArr, (Integer) obj, (Integer) obj2);
                    return lambda$isXHRConsumeAndGet$6;
                }
            });
            return zArr[0];
        } catch (Throwable unused) {
            return false;
        }
    }

    public void lazyLoadedUrl() {
        this.mLazyLoadBundle = null;
    }

    public void loadBookmarkpage(boolean z, Boolean bool) {
        if (this.mWebView != null) {
            new BookmarkPage(this, this.mActivity, this.mBookmarkManager, z, bool).execute();
        }
    }

    public void loadHomepage() {
        if (this.mWebView != null) {
            loadUrl(d43.m4567(this.mActivity).m7895());
        }
    }

    public void loadStartpage(boolean z) {
        StartPageHelper.execute(this, BrowserApp.get(this.mActivity), z);
    }

    public synchronized void loadUrl(String str) {
        if (this.mWebView != null) {
            String m3566 = ay2.m3566(this.mActivity, str);
            if (m3566 != null) {
                str = m3566;
            }
            int hashCode = str.hashCode();
            if (hashCode == -1145275824) {
                if (str.equals("about:bookmarks")) {
                    loadBookmarkpage(false, null);
                }
                this.mWebView.loadUrl(d43.m4303(str));
            } else if (hashCode != 1396069548) {
                if (hashCode == 1754171579 && str.equals("about:home#settings-search")) {
                    loadStartpage(false);
                    idm.internet.download.manager.a.m10891(this.mActivity);
                }
                this.mWebView.loadUrl(d43.m4303(str));
            } else {
                if (str.equals("about:home")) {
                    loadStartpage(false);
                }
                this.mWebView.loadUrl(d43.m4303(str));
            }
        }
    }

    public void markPageLoadedTime(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mPageLoadedTime <= 0 || !TextUtils.equals(this.mPageLoadedTimeUrl, str)) {
            this.mPageLoadedTime = System.currentTimeMillis();
            this.mPageLoadedTimeUrl = str;
        }
    }

    public synchronized void onDestroy() {
        PageTranslator.cancel(this);
        resetLongPressCapture();
        AdBlock adBlock = this.mAdBlock;
        if (adBlock != null) {
            adBlock.clearPageState(this.mId);
        }
        this.mLazyLoadBundle = null;
        this.mPageLoadedTime = 0L;
        this.mPageLoadedTimeUrl = null;
        resetPullRefreshScrollState();
        this.mDownloadInfo = null;
        this.mThreadInfoList = null;
        try {
            JSInterface jSInterface = this.jsInterface;
            if (jSInterface != null && !jSInterface.isDestroyed()) {
                this.jsInterface.destroy();
            }
            this.jsInterface = null;
        } catch (Throwable unused) {
        }
        PasswordAutofillManager passwordAutofillManager = this.mPasswordAutofillManager;
        if (passwordAutofillManager != null && !passwordAutofillManager.isDestroyed()) {
            this.mPasswordAutofillManager.destroy();
        }
        try {
            lz2 lz2Var = this.userScriptAPI;
            if (lz2Var != null && !lz2Var.f9250) {
                this.userScriptAPI.m7102();
            }
            this.userScriptAPI = null;
        } catch (Throwable unused2) {
        }
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            ViewGroup viewGroup = (ViewGroup) eWebView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.mWebView);
            }
            ServiceWorkerDownloadBridge serviceWorkerDownloadBridge = this.mServiceWorkerDownloads;
            if (serviceWorkerDownloadBridge != null) {
                serviceWorkerDownloadBridge.destroy();
                this.mServiceWorkerDownloads = null;
            }
            this.mWebView.stopLoading();
            this.mWebView.onPause();
            this.mWebView.clearHistory();
            this.mWebView.setVisibility(8);
            this.mWebView.removeAllViews();
            this.mWebView.destroyDrawingCache();
            this.mWebView.destroy();
            this.mWebView.destroy2();
            this.mWebView = null;
        }
        try {
            LightningWebClient lightningWebClient = this.mLightningWebClient;
            if (lightningWebClient != null) {
                lightningWebClient.destroy();
                this.mLightningWebClient = null;
            }
        } catch (Throwable unused3) {
        }
        try {
            LightningChromeClient lightningChromeClient = this.mLightningChromeClient;
            if (lightningChromeClient != null) {
                lightningChromeClient.destroy();
                this.mLightningChromeClient = null;
            }
        } catch (Throwable unused4) {
        }
        this.mDownloadListener = null;
        try {
            this.onCreateWindowMessageMap.clear();
            this.consumedOnCreateWindowMessageMap.clear();
        } catch (Throwable unused5) {
        }
        clearResourceList(true);
    }

    public void onLongPressMetadataCaptured(String str, ElementHitPoint elementHitPoint) {
        HideElementLongPressAction hideElementLongPressAction = this.mLongPressAction;
        if (hideElementLongPressAction == null || !hideElementLongPressAction.token.equals(str)) {
            return;
        }
        if (!hideElementLongPressAction.isCurrent()) {
            hideElementLongPressAction.dismiss();
            return;
        }
        if (hideElementLongPressAction.menuRequested) {
            return;
        }
        if (SystemClock.uptimeMillis() < hideElementLongPressAction.deadlineUptime) {
            if (elementHitPoint == null || !elementHitPoint.mainFrame) {
                elementHitPoint = null;
            }
            hideElementLongPressAction.contextPoint = elementHitPoint;
            hideElementLongPressAction.useCapturedTarget = hideElementLongPressAction.contextPoint != null;
            hideElementLongPressAction.claimed = true;
        }
        hideElementLongPressAction.requestMenu();
    }

    public void onManualNavigationForPasswordManager(String str) {
        PasswordAutofillManager passwordAutofillManager = this.mPasswordAutofillManager;
        if (passwordAutofillManager != null) {
            passwordAutofillManager.onManualNavigation(str);
        }
    }

    public void onPageFinished(WebView webView, String str) {
        verifyLongPressCapture(webView, str);
        if (webView instanceof EWebView) {
            ((EWebView) webView).onPageFinished(str);
        }
        PasswordAutofillManager passwordAutofillManager = this.mPasswordAutofillManager;
        if (passwordAutofillManager != null) {
            passwordAutofillManager.onPageFinished(webView, str);
        }
    }

    public void onPageStartedGreedy(WebView webView, String str, boolean z) {
        PasswordAutofillManager passwordAutofillManager;
        if (webView == this.mWebView) {
            resetLongPressCapture();
        }
        if (z || (passwordAutofillManager = this.mPasswordAutofillManager) == null) {
            return;
        }
        passwordAutofillManager.onPageStarted(webView, str);
    }

    public void onPageStartedNormal(String str) {
        LightningChromeClient lightningChromeClient = this.mLightningChromeClient;
        if (lightningChromeClient != null) {
            lightningChromeClient.onPageStartedForDrmPermissions();
        }
        lz2 lz2Var = this.userScriptAPI;
        if (lz2Var != null && !lz2Var.f9250) {
            synchronized (lz2Var.f9238) {
                if (!lz2Var.f9236 || lz2Var.f9270 != 1 || !Objects.equals(lz2Var.f9264, str)) {
                    lz2Var.m7098(str);
                    if (lz2Var.f9236) {
                        lz2Var.f9270 = 2;
                        lz2Var.f9264 = str;
                    }
                }
                lz2Var.f9270 = 0;
                lz2Var.f9264 = null;
            }
        }
        synchronized (this.userscriptMenuItems) {
            this.userscriptMenuItems.clear();
        }
        notifyUserscriptMenuChanged();
    }

    public synchronized void onPause() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.onPause();
            this.mWebView.getId();
        }
    }

    public synchronized void onResume() {
        if (this.mWebView != null) {
            this.mAdBlock.registerPageState(this.mId);
            this.mWebView.onResume();
            this.mWebView.getId();
        }
    }

    public void onVisitedHistoryChangedForPasswordManager(WebView webView, String str) {
        PasswordAutofillManager passwordAutofillManager = this.mPasswordAutofillManager;
        if (passwordAutofillManager != null) {
            passwordAutofillManager.onVisitedHistoryChanged(webView, str);
        }
    }

    public void onWebViewMenuShown() {
        HideElementLongPressAction hideElementLongPressAction = this.mLongPressAction;
        if (hideElementLongPressAction == null || hideElementLongPressAction.touchDownTime != this.mTouchDownTime) {
            return;
        }
        hideElementLongPressAction.onWebViewMenuShown();
    }

    public void openNewTab(String str, boolean z) {
        this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(str, BrowserEvents.OpenUrlInNewTab.Location.NEW_TAB).setCloseDrawer(z).setCallerTabId(getId()));
    }

    public synchronized void pauseTimers() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.pauseTimers();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b7, code lost:
    
        if (r0.equals(acr.browser.lightning.view.BookmarksWriter.FOLDER) == false) goto L141;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void prepareDocumentStartScripts(String str) {
        dz2 m7107;
        StringPair peekCosmeticFiltersInfo;
        lz2 lz2Var = this.userScriptAPI;
        if (lz2Var == null || lz2Var.f9250) {
            return;
        }
        lz2 lz2Var2 = this.userScriptAPI;
        lz2Var2.getClass();
        if (TextUtils.isEmpty(str) || d43.m4237(str)) {
            return;
        }
        String threadSafeUrl = lz2Var2.f9254.getThreadSafeUrl();
        char c = 0;
        if (!Objects.equals(threadSafeUrl, str)) {
            String str2 = null;
            if (threadSafeUrl == null) {
                threadSafeUrl = null;
            } else {
                int indexOf = threadSafeUrl.indexOf(35);
                if (indexOf >= 0) {
                    threadSafeUrl = threadSafeUrl.substring(0, indexOf);
                }
            }
            if (str != null) {
                int indexOf2 = str.indexOf(35);
                str2 = indexOf2 >= 0 ? str.substring(0, indexOf2) : str;
            }
            if (Objects.equals(threadSafeUrl, str2)) {
                return;
            }
        }
        String scheme = Uri.parse(str).getScheme();
        if (!TextUtils.isEmpty(scheme)) {
            String lowerCase = scheme.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -1268966290:
                    break;
                case 98494:
                    if (lowerCase.equals("cid")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 3076010:
                    if (lowerCase.equals(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3143036:
                    if (lowerCase.equals("file")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3213448:
                    if (lowerCase.equals("http")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 92611469:
                    if (lowerCase.equals("about")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 99617003:
                    if (lowerCase.equals("https")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 951530617:
                    if (lowerCase.equals("content")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    break;
                default:
                    return;
            }
        }
        synchronized (lz2Var2.f9238) {
            dz2 dz2Var = lz2Var2.f9263;
            if (dz2Var != null && Objects.equals(dz2Var.f4759, str)) {
                dz2 dz2Var2 = lz2Var2.f9263;
                if (!dz2Var2.f4747) {
                    LightningView lightningView = lz2Var2.f9254;
                    if (!dz2Var2.f4753 && lightningView.getLightningWebClient() != null && (peekCosmeticFiltersInfo = lightningView.getLightningWebClient().peekCosmeticFiltersInfo(dz2Var2.f4759)) != null) {
                        dz2Var2.m4984(peekCosmeticFiltersInfo);
                    }
                    m7107 = lz2Var2.f9263;
                }
            }
            rz0.m8947(lz2Var2);
            k13.m6389(lz2Var2.f9252).m6418(lz2Var2);
            lz2Var2.m7093();
            m7107 = lz2Var2.m7107(str);
            lz2Var2.f9263 = m7107;
        }
        lz2Var2.m7138(m7107);
    }

    public void printPage() {
        try {
            int i2 = API;
            Activity activity = this.mActivity;
            if (i2 < 21) {
                d43.m4315(activity, activity.getString(R.string.x_not_supported, activity.getString(R.string.print_page)), 1);
                return;
            }
            Context originalContext = activity instanceof MyAppCompatActivity ? ((MyAppCompatActivity) activity).getOriginalContext() : null;
            if (originalContext == null) {
                originalContext = this.mActivity;
            }
            PrintManager printManager = (PrintManager) originalContext.getSystemService("print");
            String str = "Document_" + System.currentTimeMillis();
            if (printManager.print(str, this.mWebView.createPrintDocumentAdapter(str), new PrintAttributes.Builder().build()).isFailed()) {
                Activity activity2 = this.mActivity;
                d43.m4315(activity2, activity2.getString(R.string.some_error_occurred_try_again), 1);
            }
        } catch (Throwable th) {
            d43.m4315(this.mActivity, th.getMessage(), 1);
        }
    }

    public void recordLoggedHitPoint(ElementHitPoint elementHitPoint) {
        if (elementHitPoint != null && elementHitPoint.mainFrame && isCurrentLoggedHit(elementHitPoint)) {
            this.mLoggedHitPoint = elementHitPoint;
        }
    }

    public void registerUserscriptMenuItem(String str, String str2, String str3, String str4, String str5, boolean z, q01 q01Var) {
        synchronized (this.userscriptMenuItems) {
            this.userscriptMenuItems.put(str + "~" + str2, new f23(str, str2, str3, str4, str5, z, q01Var));
        }
        notifyUserscriptMenuChanged();
    }

    public void reinitWebViewOnCrash(EWebView eWebView, String str) {
        initWebView(eWebView, this.mIsIncognitoTab, this.mLightningWebClient, this.mLightningChromeClient, this.mDownloadListener, this.jsInterface, this.userScriptAPI, str);
        this.mUIController.showTabIfCurrent(this.mId);
    }

    public synchronized void reload() {
        if (this.mWebView != null) {
            LightningWebClient lightningWebClient = this.mLightningWebClient;
            if (lightningWebClient != null) {
                lightningWebClient.setReloaded(true);
            }
            this.mWebView.reload();
        }
    }

    public void requestFocus() {
        EWebView eWebView = this.mWebView;
        if (eWebView == null || eWebView.hasFocus()) {
            return;
        }
        this.mWebView.requestFocus();
    }

    public void resetHitResult() {
        resetHitResult(true);
        resetHitResult(false);
    }

    public void resetHitResult(boolean z) {
        setHitResult(null, null, null, z);
    }

    public void resetPullRefreshScrollState() {
        this.mPageCanScrollUpForPullRefresh = false;
        this.mPullRefreshScrollStateTime = 0L;
        this.mPullRefreshScrollStateUrl = null;
    }

    public void resetTranslationState() {
        PageTranslator.cancel(this);
        this.translationRequested = false;
        this.translationSourceLanguage = null;
        this.translationSourceDetected = false;
        this.translationPageGeneration++;
    }

    public void restoreResourceListFromLastAfterDownloadConfirm(ai aiVar) {
        try {
            synchronized (this.cosmeticResponseLock) {
                this.resourceList.m5446();
                this.blockedResourceCount.set(0);
                for (ai aiVar2 : this.resourceListLast) {
                    this.resourceList.m5447(aiVar2);
                    if (aiVar2.f2732 != bk0.COSMETIC && aiVar2.f2738) {
                        this.blockedResourceCount.incrementAndGet();
                    }
                }
                this.resourceListLast.clear();
                this.cosmeticResponse = this.cosmeticResponseLast;
            }
            addResource(aiVar);
        } catch (Throwable unused) {
        }
    }

    public synchronized void resumeTimers() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.resumeTimers();
        }
    }

    public void savePage(String str, ValueCallback<String> valueCallback) {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.saveWebArchive(str, false, valueCallback);
        }
    }

    public void setBlockImagesEnabled(boolean z) {
        if (this.mWebView != null) {
            boolean m3571 = ay2.m3571(getUrl());
            WebSettings settings = this.mWebView.getSettings();
            if (m3571) {
                settings.setLoadsImagesAutomatically(true);
            } else {
                settings.setLoadsImagesAutomatically(!z);
            }
        }
    }

    public void setCloseParentTab(boolean z) {
        this.closeParentTab = z;
    }

    public void setCurrentUrl(String str, boolean z) {
        resetPullRefreshScrollState();
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.setCurrentUrl(str, z);
        }
    }

    public void setDownloadInfo(DownloadInfo downloadInfo) {
        this.mDownloadInfo = downloadInfo;
    }

    public void setForegroundTab(boolean z, boolean z2) {
        HideElementLongPressAction hideElementLongPressAction;
        this.isForegroundTab = z;
        if (!z && (hideElementLongPressAction = this.mLongPressAction) != null) {
            hideElementLongPressAction.dismiss();
        }
        this.mUIController.tabChanged(this, z2);
    }

    public void setHitResult(String str, String str2, String str3, boolean z) {
        HitResult hitResult;
        if (z) {
            this.clickHitResult.setUrl(str);
            this.clickHitResult.setSrc(str2);
            hitResult = this.clickHitResult;
        } else {
            this.mouseDownHitResult.setUrl(str);
            this.mouseDownHitResult.setSrc(str2);
            hitResult = this.mouseDownHitResult;
        }
        hitResult.setTitle(str3);
    }

    public void setIgnoreHeader(boolean z) {
        this.ignoreHeader = z;
    }

    public void setJavaScriptEnabled(boolean z) {
        if (this.mWebView != null) {
            boolean m3571 = ay2.m3571(getUrl());
            EWebView eWebView = this.mWebView;
            if (m3571) {
                eWebView.getSettings().setJavaScriptEnabled(true);
            } else {
                eWebView.getSettings().setJavaScriptEnabled(z && !d43.m4567(this.mActivity).m7927(d43.m4567(this.mActivity).f11258));
            }
        }
    }

    public void setLazyLoadBundleOnRecovery(String str, String str2) {
        Bundle bundle = new Bundle();
        this.mLazyLoadBundle = bundle;
        bundle.putString(TabsManager.URL_KEY, str);
        this.mLazyLoadBundle.putString(TabsManager.TITLE_KEY, d43.m4429(str2, str));
        this.mPageLoadedTime = 0L;
        this.mPageLoadedTimeUrl = null;
        resetPullRefreshScrollState();
    }

    public void setMixedContentMode(WebSettings webSettings, int i2) {
        webSettings.setMixedContentMode(i2);
    }

    public void setNewTabReferer(String str) {
        this.newTabReferer = str;
    }

    public void setNewTabUrl(String str) {
        this.newTabUrl = str;
    }

    public void setOnCreateWindowMessage(String str, Message message) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Map<String, Message> map = this.onCreateWindowMessageMap;
        if (message != null) {
            map.put(str, message);
            return;
        }
        Message remove = map.remove(str);
        Map<String, Message> map2 = this.consumedOnCreateWindowMessageMap;
        if (remove == null) {
            map2.remove(str);
        } else {
            map2.remove(str);
        }
    }

    public void setOpenerTabId(int i2) {
        this.openerTabId = i2;
    }

    public void setOrderId(int i2) {
        this.mOrderId = i2;
    }

    public LightningView setRefreshing(boolean z) {
        this.mRefreshing = z;
        return this;
    }

    public void setSafeBrowsingEnabled(boolean z) {
        try {
            EWebView eWebView = this.mWebView;
            if (eWebView != null) {
                eWebView.setSafeBrowsingEnabled(z);
            }
        } catch (Throwable unused) {
        }
    }

    public void setSnifferFilterInfo(SnifferFilterInfo snifferFilterInfo) {
        this.snifferFilterInfo = snifferFilterInfo;
    }

    public void setSoftwareRendering() {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.setLayerType(1, null);
        }
    }

    public void setTag(Object obj) {
        this.mTag = obj;
    }

    public void setTextZoom(int i2) {
        if (this.mWebView != null) {
            int min = i2 > 0 ? Math.min(i2, 999) : 100;
            if (this.mWebView.getSettings().getTextZoom() != min) {
                this.mWebView.getSettings().setTextZoom(min);
            }
        }
    }

    public void setThreadInfoList(List<ThreadInfo> list) {
        this.mThreadInfoList = list;
    }

    public void setThreadsLoading(boolean z) {
        this.threadsLoading.set(z);
    }

    public void setTranslationRequested(boolean z) {
        this.translationRequested = z;
    }

    public void setTranslationSourceLanguage(String str) {
        this.translationSourceLanguage = str;
        this.translationSourceDetected = true;
    }

    public void setTranslationTargetLanguage(String str) {
        this.translationTargetLanguage = str;
    }

    public void setUserscriptMenuChangeListener(Runnable runnable) {
        this.userscriptMenuChangeListener = runnable;
    }

    public void setViewPortMetaData(WebView webView, String str) {
        if (this.mStaticDocumentStartScriptsInstalled) {
            return;
        }
        rz0.m8940(webView, LightningDocumentStartJavaScript.VIEWPORT_OVERRIDE, null);
    }

    public void setVisibility(int i2) {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.setVisibility(i2);
        }
    }

    public void setWebViewUserAgentString(WebSettings webSettings, String str, String str2, boolean z) {
        try {
            webSettings.setUserAgentString(str2);
            if (z) {
                this.mUserAgent = str2;
            }
            applyUserAgentMetadata(webSettings, str, str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setupJavascriptListeners(WebView webView, String str) {
        boolean z;
        if (!isDocumentStartUserscriptPipelineInstalled()) {
            final lz2 lz2Var = this.userScriptAPI;
            if (webView != this.mWebView || lz2Var == null || lz2Var.f9250) {
                return;
            }
            final z81 z81Var = new z81(this, webView, lz2Var, 0);
            synchronized (lz2Var.f9238) {
                if (!lz2Var.f9250 && lz2Var.f9245 != null) {
                    dz2 dz2Var = lz2Var.f9263;
                    if (dz2Var == null) {
                        dz2Var = lz2Var.f9267;
                    }
                    final dz2 dz2Var2 = dz2Var;
                    final EWebView eWebView = lz2Var.f9245;
                    final int i2 = lz2Var.f9260.get();
                    final boolean z2 = true;
                    if (dz2Var2 == null || !Objects.equals(dz2Var2.f4759, str)) {
                        z = 1;
                        z2 = false;
                    } else {
                        z = 1;
                    }
                    final boolean z3 = (dz2Var2 == null || lz2Var.f9263 != dz2Var2) ? false : z;
                    if (z2) {
                        dz2Var2.f4747 = z;
                        dz2Var2.f4755 |= z;
                    }
                    StringBuilder sb = new StringBuilder();
                    Context context = lz2Var.f9252;
                    String str2 = lz2Var.f9251;
                    String m8955 = rz0.m8955(context, "userscript/polyfills.js");
                    rz0.m8934(eWebView, vs1.m9757(sb, m8955 == null ? null : m8955.replace("INTERNAL_WEB_RESOURCE_RELAY_SCRIPT_ID", str2), "\nwindow.__idmUserScriptFrameSessionId;"), new ValueCallback() { // from class: i.hy2
                        /* JADX WARN: Code restructure failed: missing block: B:62:0x003a, code lost:
                        
                            if (r0.f9267 == null) goto L20;
                         */
                        @Override // android.webkit.ValueCallback
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void onReceiveValue(Object obj) {
                            Object nextValue;
                            lz2 lz2Var2 = lz2.this;
                            EWebView eWebView2 = eWebView;
                            dz2 dz2Var3 = dz2Var2;
                            boolean z4 = z2;
                            int i3 = i2;
                            z81 z81Var2 = z81Var;
                            boolean z5 = z3;
                            String str3 = (String) obj;
                            synchronized (lz2Var2.f9238) {
                                if (!lz2Var2.f9250 && lz2Var2.f9245 == eWebView2 && lz2Var2.f9254.getWebView() == eWebView2 && lz2Var2.f9254.getUserScriptAPI() == lz2Var2) {
                                    if (dz2Var3 != null) {
                                        if (!lz2Var2.m7126(dz2Var3)) {
                                        }
                                        if (z4 || i3 == lz2Var2.f9260.get()) {
                                            z81Var2.run();
                                            if (!z4 || z5) {
                                                return;
                                            }
                                            if (str3 == null) {
                                                nextValue = null;
                                            } else {
                                                try {
                                                    nextValue = new JSONTokener(str3).nextValue();
                                                } catch (JSONException unused) {
                                                    return;
                                                }
                                            }
                                            if (!(nextValue instanceof String) || ((String) nextValue).isEmpty()) {
                                                return;
                                            }
                                            String str4 = (String) nextValue;
                                            synchronized (lz2Var2.f9238) {
                                                if (lz2Var2.f9245 == eWebView2 && lz2Var2.m7126(dz2Var3)) {
                                                    if (lz2Var2.m7137(dz2Var3, i3, str4)) {
                                                        lz2Var2.m7109(dz2Var3, false);
                                                    }
                                                }
                                            }
                                        }
                                    } else if (lz2Var2.f9263 == null) {
                                    }
                                }
                            }
                        }
                    });
                }
            }
        } else if (!this.mStaticDocumentStartScriptsInstalled) {
            injectAjaxOverrideScript(webView);
        }
        if (!this.mDocumentStartScriptSupported) {
            injectBlobInterceptScript(webView);
        }
        if (this.mStaticDocumentStartScriptsInstalled) {
            return;
        }
        injectPopupOverrideScript(webView);
        injectWebSocketOverrideScript(webView);
        rz0.m8940(webView, LightningDocumentStartJavaScript.RESOURCE_TYPE_HINTS, null);
    }

    public synchronized void stopLoading() {
        try {
            EWebView eWebView = this.mWebView;
            if (eWebView != null) {
                eWebView.stopLoading();
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized void superLoadUrl(String str) {
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            eWebView.superLoadUrl(str);
        }
    }

    public void syncChromeClientHintHeaders(Map<String, String> map, String str, String str2) {
        syncChromeClientHintHeaders(map, str2, isDesktopUserAgent(str, str2), d43.m4567(this.mActivity).f11012);
    }

    public Boolean toggleDesktopUA(Context context) {
        EWebView eWebView = this.mWebView;
        if (eWebView == null) {
            return null;
        }
        if (this.mToggleDesktop) {
            setUserAgent(context, d43.m4567(this.mActivity).m7906(getUrl()));
        } else {
            setWebViewUserAgentString(eWebView.getSettings(), getUrl(), d43.m4525(context), true);
        }
        boolean z = !this.mToggleDesktop;
        this.mToggleDesktop = z;
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void toggleDesktopUA(Context context, String str, boolean z) {
        boolean z2;
        WebsiteSettingsInfo m4679;
        EWebView eWebView = this.mWebView;
        if (eWebView != null) {
            boolean z3 = true;
            if (z) {
                setWebViewUserAgentString(eWebView.getSettings(), str, d43.m4525(context), true);
                this.mWebView.getSettings().setUseWideViewPort(true);
                this.mWebView.getSettings().setLoadWithOverviewMode(true);
                return;
            }
            setUserAgent(context, d43.m4567(this.mActivity).m7906(getUrl()));
            WebSettings settings = this.mWebView.getSettings();
            ox0 m4567 = d43.m4567(this.mActivity);
            m4567.getClass();
            WebsiteSettingsInfo m46792 = d43.m4679(str, true);
            if (m46792 != null) {
                if (m46792.getUseWideViewportEnabled() == 1) {
                    z2 = true;
                } else if (m46792.getUseWideViewportEnabled() == 0) {
                    z2 = false;
                }
                settings.setUseWideViewPort(z2);
                WebSettings settings2 = this.mWebView.getSettings();
                ox0 m45672 = d43.m4567(this.mActivity);
                m45672.getClass();
                m4679 = d43.m4679(str, true);
                if (m4679 != null) {
                    if (m4679.getOverviewModeEnabled() != 1) {
                        if (m4679.getOverviewModeEnabled() == 0) {
                            z3 = false;
                        }
                    }
                    settings2.setLoadWithOverviewMode(z3);
                }
                z3 = m45672.f11201;
                settings2.setLoadWithOverviewMode(z3);
            }
            z2 = m4567.f11226;
            settings.setUseWideViewPort(z2);
            WebSettings settings22 = this.mWebView.getSettings();
            ox0 m456722 = d43.m4567(this.mActivity);
            m456722.getClass();
            m4679 = d43.m4679(str, true);
            if (m4679 != null) {
            }
            z3 = m456722.f11201;
            settings22.setLoadWithOverviewMode(z3);
        }
    }

    public void unregisterUserscriptMenuItem(String str, String str2) {
        synchronized (this.userscriptMenuItems) {
            this.userscriptMenuItems.remove(str + "~" + str2);
        }
        notifyUserscriptMenuChanged();
    }

    public void unregisterUserscriptMenuItemsForFrame(String str) {
        String m9737 = vs1.m9737(str, "~");
        synchronized (this.userscriptMenuItems) {
            this.userscriptMenuItems.values().removeIf(new xn(m9737, 1));
        }
        notifyUserscriptMenuChanged();
    }

    public void updatePullRefreshScrollState(String str, boolean z) {
        this.mPageCanScrollUpForPullRefresh = z;
        this.mPullRefreshScrollStateUrl = normalizePullRefreshStateUrl(str);
        this.mPullRefreshScrollStateTime = SystemClock.elapsedRealtime();
    }
}
