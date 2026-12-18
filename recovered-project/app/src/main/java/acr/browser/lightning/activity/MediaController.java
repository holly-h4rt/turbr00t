package acr.browser.lightning.activity;

import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.utils.RemoteFile;
import acr.browser.lightning.view.BookmarksWriter;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.LightningView;
import android.R;
import android.app.Activity;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.graphics.drawable.Icon;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.util.Rational;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.google.android.gms.common.internal.ImagesContract;
import i.d43;
import i.dj1;
import i.f30;
import i.fj1;
import i.i91;
import i.j3;
import i.k3;
import i.ox0;
import i.rz0;
import i.se;
import i.sy0;
import i.t8;
import i.vs1;
import i.xd;
import i.z81;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntUnaryOperator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MediaController implements VideoPlayerOverlay.Callback {
    static final String ACTION_MEDIA_CLOSE = "acr.browser.lightning.action.MEDIA_CLOSE";
    static final String ACTION_MEDIA_NEXT = "acr.browser.lightning.action.MEDIA_NEXT";
    static final String ACTION_MEDIA_PAUSE = "acr.browser.lightning.action.MEDIA_PAUSE";
    static final String ACTION_MEDIA_PLAY = "acr.browser.lightning.action.MEDIA_PLAY";
    static final String ACTION_MEDIA_PREVIOUS = "acr.browser.lightning.action.MEDIA_PREVIOUS";
    static final String ACTION_MEDIA_STOP = "acr.browser.lightning.action.MEDIA_STOP";
    private static final long INITIAL_PORTRAIT_ROTATION_SKIP_WINDOW_MS = 2500;
    private static final double MAX_PIP_ASPECT_RATIO = 2.39d;
    private static final String MEDIA_JS_INITIALIZED_CHECK = "(function(){return window._idmMediaStateDetectionInitialized===true;})()";
    private static final double MIN_PIP_ASPECT_RATIO = 0.41841004184100417d;
    private static final int NO_PIP_REQUESTED_ORIENTATION = Integer.MIN_VALUE;
    private static final long OVERLAY_FULLSCREEN_EXIT_GUARD_SETTLE_DELAY_MS = 500;
    private static final long OVERLAY_FULLSCREEN_EXIT_GUARD_TRANSITION_TIMEOUT_MS = 2500;
    private static final long PIP_ACTIVATION_READY_POLL_MS = 20;
    private static final long PIP_ACTIVATION_READY_TIMEOUT_MS = 500;
    private static final long PIP_FULLSCREEN_REQUEST_DELAY_MS = 120;
    private static final long PIP_IFRAME_ACTIVATION_STABLE_MS = 120;
    private static final long PROGRESS_WATCHDOG_INTERVAL_MS = 5000;
    private static final String TAG = "MediaController";
    private int mAsyncMediaGeneration;
    private boolean mBackgroundPlaybackServiceActive;
    private EWebView mBackgroundPlaybackWebView;
    private LightningView mDeferredOverlayPlaybackTab;
    private EWebView mDeferredOverlayPlaybackWebView;
    private boolean mEnteringPipMode;
    private final Host mHost;
    private boolean mHostWindowModeExcludesRefresh;
    private boolean mIsInPipMode;
    private long mLastNonFullscreenLandscapeConfigAt;
    private BroadcastReceiver mMediaActionReceiver;
    private MediaRequest mMediaRequest;
    private MediaSession mMediaSession;
    private boolean mMinimizeAfterManualPipEntry;
    private boolean mNeedsPipUiRestore;
    private int mOverlayMediaRetryCount;
    private VideoPlayerOverlay mOverlayMediaRetryOwner;
    private View mOverlaySetupContainer;
    private View.OnLayoutChangeListener mOverlaySetupListener;
    private boolean mPendingPipMode;
    private LightningView mPipTab;
    private View mPipTransitionOverlay;
    private boolean mProgressListenerMeasures;
    private volatile LightningView mProgressListenerTab;
    private long mPublishedMediaDurationMs;
    private boolean mReleased;
    private boolean mResumeBackgroundPlaybackAfterFullscreenExit;
    private VideoPlayerOverlay mVideoPlayerOverlay;
    private static final View.AccessibilityDelegate ACCESSIBILITY_SHIELD_DELEGATE = new View.AccessibilityDelegate() { // from class: acr.browser.lightning.activity.MediaController.1
        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            if (accessibilityNodeInfo != null) {
                accessibilityNodeInfo.setVisibleToUser(false);
                accessibilityNodeInfo.setEnabled(false);
                accessibilityNodeInfo.setFocusable(false);
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.setScrollable(false);
            }
        }
    };
    private static final AtomicInteger progressListenerToken = new AtomicInteger(1);
    private static final long OVERLAY_SETUP_DEADLINE_MS = 1000;
    private static final long[] OVERLAY_MEDIA_RETRY_DELAYS_MS = {250, 500, OVERLAY_SETUP_DEADLINE_MS, 1500, 2000};
    private final SparseArray<TabMediaState> mTabMediaStates = new SparseArray<>();
    private volatile TabMediaState mActive = TabMediaState.EMPTY;
    private PipRestore mPipRestore = PipRestore.NONE;
    private int mRequestedOrientationBeforePip = Integer.MIN_VALUE;
    private final VideoRefreshRateRequest mVideoRefreshRate = new VideoRefreshRateRequest();
    private final AtomicBoolean mOverlayRotationRequested = new AtomicBoolean(false);
    private final AtomicInteger mOverlayRotationRequestSeq = new AtomicInteger();
    private final AtomicInteger mOverlayRotationTransitionObservedSeq = new AtomicInteger();
    private final Map<View, AccessibilityShieldState> mAccessibilityShieldStates = new IdentityHashMap();
    private final Runnable mRemovePipTransitionOverlay = new fj1(this, 1);
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Runnable mProgressWatchdog = new fj1(this, 2);
    private final Object mOverlayMediaRetryToken = new Object();
    private final Object mOverlaySetupToken = new Object();

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.MediaController$1 */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            if (accessibilityNodeInfo != null) {
                accessibilityNodeInfo.setVisibleToUser(false);
                accessibilityNodeInfo.setEnabled(false);
                accessibilityNodeInfo.setFocusable(false);
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.setScrollable(false);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.MediaController$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends BroadcastReceiver {
        public AnonymousClass2() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action != null) {
                LightningView currentTab = MediaController.this.mHost.getCurrentTab();
                char c = 65535;
                switch (action.hashCode()) {
                    case -1378562259:
                        if (action.equals(MediaController.ACTION_MEDIA_CLOSE)) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1366878421:
                        if (action.equals(MediaController.ACTION_MEDIA_PAUSE)) {
                            c = 1;
                            break;
                        }
                        break;
                    case 510040830:
                        if (action.equals(MediaController.ACTION_MEDIA_NEXT)) {
                            c = 2;
                            break;
                        }
                        break;
                    case 510106431:
                        if (action.equals(MediaController.ACTION_MEDIA_PLAY)) {
                            c = 3;
                            break;
                        }
                        break;
                    case 510203917:
                        if (action.equals(MediaController.ACTION_MEDIA_STOP)) {
                            c = 4;
                            break;
                        }
                        break;
                    case 1657456002:
                        if (action.equals(MediaController.ACTION_MEDIA_PREVIOUS)) {
                            c = 5;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                    case 4:
                        MediaController.this.handleMediaClose(currentTab);
                        return;
                    case 1:
                        MediaController.this.handleMediaPause(currentTab);
                        return;
                    case 2:
                        MediaController.this.handleMediaNext(currentTab);
                        return;
                    case 3:
                        MediaController.this.handleMediaPlay(currentTab);
                        return;
                    case 5:
                        MediaController.this.handleMediaPrevious(currentTab);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.MediaController$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends MediaSession.Callback {
        public AnonymousClass3() {
        }

        private LightningView ct() {
            return MediaController.this.mHost.getCurrentTab();
        }

        @Override // android.media.session.MediaSession.Callback
        public void onCustomAction(String str, Bundle bundle) {
            if (MediaController.ACTION_MEDIA_CLOSE.equals(str)) {
                MediaController.this.handleMediaClose(ct());
            }
        }

        @Override // android.media.session.MediaSession.Callback
        public boolean onMediaButtonEvent(Intent intent) {
            KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
            if (keyEvent == null || !MediaController.this.handleMediaTransportKey(ct(), keyEvent.getKeyCode(), keyEvent)) {
                return super.onMediaButtonEvent(intent);
            }
            return true;
        }

        @Override // android.media.session.MediaSession.Callback
        public void onPause() {
            MediaController.this.handleMediaPause(ct());
        }

        @Override // android.media.session.MediaSession.Callback
        public void onPlay() {
            MediaController.this.handleMediaPlay(ct());
        }

        @Override // android.media.session.MediaSession.Callback
        public void onSeekTo(long j) {
            MediaController.this.handleMediaSeekTo(ct(), j);
        }

        @Override // android.media.session.MediaSession.Callback
        public void onSkipToNext() {
            MediaController.this.handleMediaNext(ct());
        }

        @Override // android.media.session.MediaSession.Callback
        public void onSkipToPrevious() {
            MediaController.this.handleMediaPrevious(ct());
        }

        @Override // android.media.session.MediaSession.Callback
        public void onStop() {
            MediaController.this.handleMediaClose(ct());
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class AccessibilityShieldState {
        final View.AccessibilityDelegate accessibilityDelegate;
        final boolean enabled;
        final boolean focusable;
        final boolean focusableInTouchMode;
        final int importantForAccessibility;

        public AccessibilityShieldState(View view) {
            this.importantForAccessibility = view.getImportantForAccessibility();
            this.enabled = view.isEnabled();
            this.focusable = view.isFocusable();
            this.focusableInTouchMode = view.isFocusableInTouchMode();
            this.accessibilityDelegate = MediaController.getAccessibilityDelegateCompat(view);
        }

        public void restore(View view) {
            view.setAccessibilityDelegate(this.accessibilityDelegate);
            view.setImportantForAccessibility(this.importantForAccessibility);
            view.setEnabled(this.enabled);
            view.setFocusable(this.focusable);
            view.setFocusableInTouchMode(this.focusableInTouchMode);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ActivationTap {
        final boolean ready;
        final String target;
        final float x;
        final float y;

        public ActivationTap(float f, float f2, String str, boolean z) {
            this.x = f;
            this.y = f2;
            this.target = str;
            this.ready = z;
        }

        public boolean awaitingActivationStripReady() {
            return ("iframe-strip".equals(this.target) || ImagesContract.LOCAL.equals(this.target)) && !this.ready;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class BackgroundPlayResult {
        boolean audio;
        boolean eligible;
        int mediaCount;
        boolean playing;
        int playingMediaCount;

        private BackgroundPlayResult() {
        }

        public /* synthetic */ BackgroundPlayResult(int i2) {
            this();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface Host {
        Activity getActivity2();

        LightningView getCurrentTab();

        View getCustomView();

        RemoteFile getProbableUrlForObjectUrl(LightningView lightningView, String str);

        TabsManager getTabsManager();

        Window getWindow();

        boolean isActivityFinishing();

        boolean isInPictureInPictureMode();

        void minimizeApp();

        void onHideCustomView();

        void requestUiRestoreAfterPip(String str);

        void setDrawerLocked(boolean z);

        void setFullscreen(boolean z, boolean z2);

        boolean showCapturedDownloadList(LightningView lightningView);

        boolean triggerCapturedDownload(LightningView lightningView, RemoteFile remoteFile);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class MediaRequest {
        WebSettings relaxedGestureSettings;
        final LightningView tab;
        final EWebView webView;

        public MediaRequest(LightningView lightningView, EWebView eWebView) {
            this.tab = lightningView;
            this.webView = eWebView;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PipAspectResult {
        final Rational aspectRatio;
        final boolean custom;

        public PipAspectResult(Rational rational, boolean z) {
            this.aspectRatio = rational;
            this.custom = z;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PipPrimeResult {
        boolean audio;
        int count;
        int height;
        int playingCount;
        boolean primed;
        int width;

        private PipPrimeResult() {
        }

        public /* synthetic */ PipPrimeResult(int i2) {
            this();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum PipRestore {
        NONE,
        PENDING,
        RESTORING
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class TabMediaState {
        static TabMediaState EMPTY = new TabMediaState();
        boolean isAudio;
        boolean isMediaPlaying;
        long lastMediaDurationMs;
        int lastMediaHeight;
        long lastMediaPositionMs;
        int lastMediaWidth;
        long lastUpdated;
        boolean mediaDetected;
        int progressListenerToken;
        float lastMediaPlaybackRate = 1.0f;
        String lastMediaTitle = "";
        String lastMediaUrl = "";
    }

    public MediaController(Host host) {
        this.mHost = host;
        startProgressWatchdog();
    }

    private void addPipTransitionOverlay() {
        try {
            Activity activity2 = this.mHost.getActivity2();
            if (activity2 == null || activity2.isFinishing()) {
                return;
            }
            removePipTransitionOverlay();
            View view = new View(activity2);
            view.setBackgroundColor(-16777216);
            ((FrameLayout) activity2.getWindow().getDecorView()).addView(view, new FrameLayout.LayoutParams(-1, -1));
            this.mPipTransitionOverlay = view;
            this.mHandler.postDelayed(this.mRemovePipTransitionOverlay, 2000L);
        } catch (Exception unused) {
        }
    }

    private void applyAccessibilityAncestorShield(View view, boolean z) {
        if (z) {
            restoreAccessibilityShieldStateIfNeeded(view);
            return;
        }
        if (!this.mAccessibilityShieldStates.containsKey(view)) {
            this.mAccessibilityShieldStates.put(view, new AccessibilityShieldState(view));
        }
        view.setImportantForAccessibility(2);
        notifyAccessibilitySubtreeChanged(view);
    }

    private void applyAccessibilityShield(View view, boolean z, int i2) {
        if (z) {
            restoreAccessibilityShieldStateIfNeeded(view);
            return;
        }
        if (!this.mAccessibilityShieldStates.containsKey(view)) {
            this.mAccessibilityShieldStates.put(view, new AccessibilityShieldState(view));
        }
        clearViewFocusForShield(view);
        view.setAccessibilityDelegate(ACCESSIBILITY_SHIELD_DELEGATE);
        view.setImportantForAccessibility(i2);
        view.setFocusable(false);
        view.setFocusableInTouchMode(false);
        if (view instanceof WebView) {
            view.setEnabled(false);
        }
    }

    private void armOverlayFullscreenExitGuard(String str) {
        if (this.mHost.getCustomView() != null) {
            this.mOverlayRotationRequestSeq.incrementAndGet();
            this.mOverlayRotationRequested.set(true);
            scheduleOverlayRotationRequestedClear("transition-timeout-" + str, true, getOverlayFullscreenExitGuardTransitionTimeoutMs(str));
        }
    }

    private void attachProgressListener(final LightningView lightningView) {
        final EWebView webView;
        if (this.mReleased || lightningView == null || (webView = lightningView.getWebView()) == null || !isCurrentMediaOwner(lightningView, webView) || this.mProgressListenerTab == lightningView) {
            return;
        }
        if (this.mProgressListenerTab != null) {
            removeProgressListener(this.mProgressListenerTab);
        }
        try {
            final int incrementAndGet = progressListenerToken.incrementAndGet();
            final TabMediaState orCreateTabState = getOrCreateTabState(lightningView.getId());
            orCreateTabState.progressListenerToken = incrementAndGet;
            this.mProgressListenerTab = lightningView;
            orCreateTabState.mediaDetected = false;
            orCreateTabState.lastUpdated = 0L;
            boolean shouldMeasureFrameRate = shouldMeasureFrameRate(lightningView);
            this.mProgressListenerMeasures = shouldMeasureFrameRate;
            LinkedHashMap linkedHashMap = rz0.O;
            webView.evaluateJavascript("(function(){return window._idmAttachProgressListener(" + incrementAndGet + "," + shouldMeasureFrameRate + ")})()", new ValueCallback() { // from class: acr.browser.lightning.activity.k0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    MediaController.this.lambda$attachProgressListener$18(lightningView, webView, orCreateTabState, incrementAndGet, (String) obj);
                }
            });
        } catch (Exception unused) {
        }
    }

    private MediaRequest beginMediaRequest(LightningView lightningView) {
        cancelMediaRequest();
        EWebView webView = lightningView != null ? lightningView.getWebView() : null;
        if (webView == null || !isCurrentMediaOwner(lightningView, webView) || this.mHost.isActivityFinishing()) {
            return null;
        }
        MediaRequest mediaRequest = new MediaRequest(lightningView, webView);
        this.mMediaRequest = mediaRequest;
        return mediaRequest;
    }

    private String buildInjectedBooleanMediaCallJs(String str) {
        return wrapMediaCallJs(f30.m5288(" var fn = ", str, "; if (typeof fn !== 'function') return false; return fn();"));
    }

    private String buildInjectedExitPipPresentationJs() {
        return buildInjectedBooleanMediaCallJs("window._idmExitPipPresentation");
    }

    private String buildInjectedHidePipActivationStripJs(String str) {
        return wrapMediaCallJs(vs1.m9757(new StringBuilder(" var fn = window._idmHidePipActivationStrip; if (typeof fn !== 'function') return false; fn("), quoteForJavascript(str), "); return true;"));
    }

    private String buildInjectedMediaControlJs(String str) {
        return buildInjectedMediaControlJs(str, "{}");
    }

    private String buildInjectedMediaControlJs(String str, String str2) {
        return wrapMediaCallJs(" var fn = window._idmControlMedia; if (typeof fn !== 'function') return 0; return fn(" + quoteForJavascript(str) + "," + str2 + ");");
    }

    private String buildInjectedPipActivationReadyStateJs() {
        return wrapMediaCallJs(" var fn = window._idmPipActivationReadyState; if (typeof fn !== 'function') return '{}'; return JSON.stringify(fn());");
    }

    private String buildInjectedPipResizeEventGateJs(boolean z, String str) {
        StringBuilder sb = new StringBuilder(" var active=");
        sb.append(z ? "true" : "false");
        sb.append("; var reason=");
        return wrapMediaCallJs(vs1.m9757(sb, quoteForJavascript(str), "; var ok=false; if (typeof window._idmSetPipResizeEventGateActive==='function') ok=window._idmSetPipResizeEventGateActive(active, reason)!==false; if (typeof window._idmPostToAllIframes==='function') window._idmPostToAllIframes({_idm:'pipResizeGate',active:active,reason:reason}); return ok;"));
    }

    private String buildInjectedQueryAndPrimeForPipJs() {
        return wrapMediaCallJs(" var fn = window._idmQueryAndPrimeForPip; if (typeof fn !== 'function') return JSON.stringify({count:0,playingCount:0,primed:false,audio:false,w:0,h:0}); return fn();");
    }

    private String buildInjectedQueryAndPrimeForPipJs(boolean z) {
        return !z ? buildInjectedQueryAndPrimeForPipJs() : wrapMediaCallJs(" var fn = window._idmQueryAndPrimeForPip; if (typeof fn !== 'function') return JSON.stringify({count:0,playingCount:0,primed:false,audio:false,w:0,h:0}); return fn('manual');");
    }

    private String buildInjectedQueryBackgroundPlayStateJs(boolean z) {
        return wrapMediaCallJs(f30.m5288(" var fn = window._idmQueryBackgroundPlayState; if (typeof fn !== 'function') return JSON.stringify({eligible:false,count:0,playingCount:0,mediaCount:0,playingMediaCount:0,audio:false,playing:false}); return fn(", z ? "'manual'" : "''", ");"));
    }

    private String buildInjectedRequestForceVideoFullscreenJs() {
        return wrapMediaCallJs(" var requestFn = window._idmRequestVideoFullscreen; var hideFn = window._idmHidePipActivationStrip; if (typeof requestFn !== 'function') return false; if (typeof hideFn === 'function') hideFn('before-fullscreen-request'); return requestFn('manual');");
    }

    private String buildInjectedRequestPipFullscreenJs() {
        return wrapMediaCallJs(" var requestFn = window._idmRequestPipFullscreen; var hideFn = window._idmHidePipActivationStrip; if (typeof requestFn !== 'function') return false; if (typeof hideFn === 'function') hideFn('before-fullscreen-request'); return requestFn();");
    }

    private String buildInjectedRequestPipFullscreenJs(boolean z) {
        return !z ? buildInjectedRequestPipFullscreenJs() : wrapMediaCallJs(" var requestFn = window._idmRequestPipFullscreen; var hideFn = window._idmHidePipActivationStrip; if (typeof requestFn !== 'function') return false; if (typeof hideFn === 'function') hideFn('before-fullscreen-request'); return requestFn('manual');");
    }

    private long buildMediaPlaybackActions() {
        return 823L;
    }

    private void buildOverlayAfterMediaJs(Activity activity, View view, LightningView lightningView, EWebView eWebView, View view2) {
        ensureMediaJsInitialized(lightningView, new dj1(this, eWebView, lightningView, activity, view2, view));
    }

    private PictureInPictureParams.Builder buildPipParams() {
        RemoteAction remoteAction;
        Activity activity2 = this.mHost.getActivity2();
        LightningView currentPipTab = getCurrentPipTab();
        PipAspectResult resolvePipAspectResult = resolvePipAspectResult(currentPipTab);
        PictureInPictureParams.Builder aspectRatio = new PictureInPictureParams.Builder().setAspectRatio(resolvePipAspectResult.aspectRatio);
        try {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = d43.O;
            String packageName = activity2.getPackageName();
            arrayList.add(new RemoteAction(Icon.createWithResource(activity2, R.drawable.ic_media_previous), activity2.getString(com.turbr00t.idm.R.string.previous), activity2.getString(com.turbr00t.idm.R.string.previous), PendingIntent.getBroadcast(activity2, 1, new Intent(ACTION_MEDIA_PREVIOUS).setPackage(packageName), 201326592)));
            if (this.mActive.isMediaPlaying) {
                remoteAction = new RemoteAction(Icon.createWithResource(activity2, R.drawable.ic_media_pause), activity2.getString(com.turbr00t.idm.R.string.pause), activity2.getString(com.turbr00t.idm.R.string.pause), PendingIntent.getBroadcast(activity2, 2, new Intent(ACTION_MEDIA_PAUSE).setPackage(packageName), 201326592));
            } else {
                remoteAction = new RemoteAction(Icon.createWithResource(activity2, R.drawable.ic_media_play), activity2.getString(com.turbr00t.idm.R.string.play), activity2.getString(com.turbr00t.idm.R.string.play), PendingIntent.getBroadcast(activity2, 2, new Intent(ACTION_MEDIA_PLAY).setPackage(packageName), 201326592));
            }
            arrayList.add(remoteAction);
            arrayList.add(new RemoteAction(Icon.createWithResource(activity2, R.drawable.ic_media_next), activity2.getString(com.turbr00t.idm.R.string.next), activity2.getString(com.turbr00t.idm.R.string.next), PendingIntent.getBroadcast(activity2, 3, new Intent(ACTION_MEDIA_NEXT).setPackage(packageName), 201326592)));
            aspectRatio.setActions(arrayList);
        } catch (Exception unused) {
        }
        try {
            View customView = this.mHost.getCustomView();
            if (customView != null) {
                Rect rect = new Rect();
                customView.getGlobalVisibleRect(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    if (resolvePipAspectResult.custom) {
                        rect = fitSourceRectToAspect(rect, resolvePipAspectResult.aspectRatio);
                    }
                    aspectRatio.setSourceRectHint(rect);
                }
            } else if (currentPipTab != null && currentPipTab.getWebView() != null) {
                Rect rect2 = new Rect();
                currentPipTab.getWebView().getGlobalVisibleRect(rect2);
                if (rect2.width() > 0 && rect2.height() > 0) {
                    if (resolvePipAspectResult.custom) {
                        rect2 = fitSourceRectToAspect(rect2, resolvePipAspectResult.aspectRatio);
                    }
                    aspectRatio.setSourceRectHint(rect2);
                }
            }
        } catch (Exception unused2) {
        }
        if (Build.VERSION.SDK_INT >= 31) {
            aspectRatio.setSeamlessResizeEnabled(true);
        }
        return aspectRatio;
    }

    private PendingIntent buildPlaybackSessionActivityPendingIntent() {
        Activity activity2 = this.mHost.getActivity2();
        try {
            Intent intent = new Intent(activity2, activity2.getClass());
            intent.setAction("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.addFlags(805437440);
            intent.putExtra("reordered", true);
            HashMap hashMap = d43.O;
            return PendingIntent.getActivity(activity2, 0, intent, 201326592);
        } catch (Throwable unused) {
            return null;
        }
    }

    private void cancelMediaRequest() {
        MediaRequest mediaRequest = this.mMediaRequest;
        if (mediaRequest != null) {
            finishMediaRequest(mediaRequest);
            if (this.mPendingPipMode) {
                resetPipPendingState();
            }
        }
    }

    private void cancelPendingOverlaySetup() {
        View.OnLayoutChangeListener onLayoutChangeListener;
        this.mHandler.removeCallbacksAndMessages(this.mOverlaySetupToken);
        View view = this.mOverlaySetupContainer;
        if (view != null && (onLayoutChangeListener = this.mOverlaySetupListener) != null) {
            view.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        this.mOverlaySetupContainer = null;
        this.mOverlaySetupListener = null;
    }

    public void checkProgressAlive() {
        if (this.mActive.mediaDetected && SystemClock.elapsedRealtime() - this.mActive.lastUpdated >= PROGRESS_WATCHDOG_INTERVAL_MS) {
            removeProgressListener(this.mProgressListenerTab);
            this.mProgressListenerTab = null;
            attachProgressListener(this.mHost.getCurrentTab());
        }
        this.mHandler.postDelayed(this.mProgressWatchdog, PROGRESS_WATCHDOG_INTERVAL_MS);
    }

    private static boolean clearCachedMediaDimensions(TabMediaState tabMediaState) {
        if (tabMediaState.lastMediaWidth == 0 && tabMediaState.lastMediaHeight == 0) {
            return false;
        }
        tabMediaState.lastMediaWidth = 0;
        tabMediaState.lastMediaHeight = 0;
        return true;
    }

    private void clearDeferredOverlayPlaybackOwner() {
        this.mDeferredOverlayPlaybackTab = null;
        this.mDeferredOverlayPlaybackWebView = null;
    }

    /* renamed from: clearOverlayRotationRequested */
    public void lambda$scheduleOverlayRotationRequestedClear$16(int i2, String str, boolean z) {
        if (this.mOverlayRotationRequestSeq.get() == i2) {
            if (!z || this.mOverlayRotationTransitionObservedSeq.get() < i2) {
                this.mOverlayRotationRequested.set(false);
            }
        }
    }

    private void clearOverlayRotationRequested(String str) {
        this.mOverlayRotationRequested.set(false);
    }

    private void clearViewFocusForShield(View view) {
        try {
            view.clearFocus();
        } catch (Throwable unused) {
        }
        try {
            view.performAccessibilityAction(128, null);
        } catch (Throwable unused2) {
        }
        try {
            view.performAccessibilityAction(2, null);
        } catch (Throwable unused3) {
        }
    }

    /* renamed from: confirmIframeActivationReadyAndRequest */
    public void lambda$waitForPipActivationReadyAndRequest$27(MediaRequest mediaRequest, String str, long j, String str2) {
        evaluateMediaRequest(mediaRequest, buildInjectedPipActivationReadyStateJs(), new l0(1, j, mediaRequest, this, str, str2));
    }

    private boolean containsOverlay(View view) {
        if (view == this.mVideoPlayerOverlay) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt != null && containsOverlay(childAt)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void createMissingOverlayAfterPipExit() {
        View customView = this.mHost.getCustomView();
        LightningView currentTab = this.mHost.getCurrentTab();
        if (this.mVideoPlayerOverlay == null && customView != null && (customView.getParent() instanceof View) && this.mPipRestore == PipRestore.NONE && currentTab != null) {
            if ((this.mPipTab == null || isPipTab(currentTab)) && !this.mHost.isActivityFinishing() && d43.m4567(this.mHost.getActivity2().getApplicationContext()).m7952(currentTab.getThreadSafeUrl())) {
                createOverlay(this.mHost.getActivity2(), (View) customView.getParent());
            }
        }
    }

    private boolean dispatchForwardedTouchToTarget(View view, MotionEvent motionEvent, String str) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        try {
            view.getLocationOnScreen(new int[2]);
            obtain.setLocation(motionEvent.getRawX() - r5[0], motionEvent.getRawY() - r5[1]);
            return view.dispatchTouchEvent(obtain);
        } finally {
            obtain.recycle();
        }
    }

    private void dispatchPipActivationTapAndFullscreenRequest(MediaRequest mediaRequest, String str, ActivationTap activationTap, String str2) {
        if (isCurrentMediaRequest(mediaRequest)) {
            dispatchSyntheticPageTap(mediaRequest.webView, activationTap.x, activationTap.y);
            postMediaRequest(mediaRequest, new p0(this, mediaRequest, str2, str, 0), 120L);
        }
    }

    private void dispatchPipActivationTapAndRequest(MediaRequest mediaRequest, String str, String str2) {
        postMediaRequest(mediaRequest, new v(this, str, mediaRequest, 5), PROGRESS_WATCHDOG_INTERVAL_MS);
        lambda$waitForPipActivationReadyAndRequest$26(mediaRequest, str, SystemClock.uptimeMillis() + 500, str2);
    }

    private void dispatchSyntheticPageTap(WebView webView, float f, float f2) {
        MotionEvent motionEvent;
        MotionEvent obtain;
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEvent2 = null;
        try {
            webView.requestFocus();
            obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, f, f2, 0);
        } catch (Throwable unused) {
            motionEvent = null;
        }
        try {
            motionEvent2 = MotionEvent.obtain(uptimeMillis, 16 + uptimeMillis, 1, f, f2, 0);
            obtain.setSource(4098);
            motionEvent2.setSource(4098);
            webView.dispatchTouchEvent(obtain);
            webView.dispatchTouchEvent(motionEvent2);
            obtain.recycle();
            motionEvent2.recycle();
        } catch (Throwable unused2) {
            motionEvent = motionEvent2;
            motionEvent2 = obtain;
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        }
    }

    private boolean enterBackgroundPlayMode(LightningView lightningView, boolean z, final boolean z2) {
        Activity activity2;
        Activity activity22;
        int i2;
        if (this.mIsInPipMode || this.mEnteringPipMode) {
            return false;
        }
        if (!d43.m4286(lightningView != null ? lightningView.getThreadSafeUrl() : null)) {
            final MediaRequest beginMediaRequest = beginMediaRequest(lightningView);
            if (beginMediaRequest != null) {
                ensureMediaJsInitialized(lightningView, new Runnable() { // from class: acr.browser.lightning.activity.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaController.this.lambda$enterBackgroundPlayMode$8(beginMediaRequest, z2);
                    }
                });
                return true;
            }
            if (!z || this.mReleased || this.mHost.isActivityFinishing()) {
                return false;
            }
            activity2 = this.mHost.getActivity2();
            activity22 = this.mHost.getActivity2();
            i2 = com.turbr00t.idm.R.string.no_active_media;
        } else {
            if (!z) {
                return false;
            }
            activity2 = this.mHost.getActivity2();
            activity22 = this.mHost.getActivity2();
            i2 = com.turbr00t.idm.R.string.youtube_request_not_allowed;
        }
        d43.m4315(activity2, activity22.getString(i2), 1);
        return false;
    }

    private void enterPendingPipMode(LightningView lightningView, String str) {
        if (!this.mPendingPipMode || this.mIsInPipMode) {
            return;
        }
        this.mPendingPipMode = false;
        enterPipModeNow(lightningView, str, true);
    }

    private void enterPipModeNow(final LightningView lightningView, final String str, boolean z) {
        String str2;
        if (this.mReleased || this.mIsInPipMode) {
            return;
        }
        boolean z2 = this.mHost.getCustomView() != null && this.mPipRestore == PipRestore.PENDING;
        if (d43.m4286(lightningView != null ? lightningView.getThreadSafeUrl() : null)) {
            resetPipPendingState();
            removePipTransitionOverlay();
            if (!z2) {
                return;
            } else {
                str2 = "youtube-";
            }
        } else {
            cancelMediaRequest();
            try {
                View customView = this.mHost.getCustomView();
                if (customView != null && this.mPipRestore != PipRestore.PENDING) {
                    this.mRequestedOrientationBeforePip = this.mHost.getActivity2().getRequestedOrientation();
                }
                this.mEnteringPipMode = true;
                this.mMinimizeAfterManualPipEntry = z;
                armOverlayFullscreenExitGuard("pip-" + str);
                setBackgroundPlaybackWebView(lightningView != null ? lightningView.getWebView() : null);
                setPipResizeEventGate(lightningView, true, "enter-" + str);
                this.mPipTab = lightningView;
                if (this.mHost.getActivity2().enterPictureInPictureMode(buildPipParams().build())) {
                    if (z || lightningView == null || customView != null || lightningView.getWebView() == null) {
                        return;
                    }
                    this.mPipRestore = PipRestore.PENDING;
                    addPipTransitionOverlay();
                    final MediaRequest beginMediaRequest = beginMediaRequest(lightningView);
                    if (beginMediaRequest != null) {
                        evaluateMediaRequest(beginMediaRequest, buildInjectedQueryAndPrimeForPipJs(), new ValueCallback() { // from class: acr.browser.lightning.activity.n0
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(Object obj) {
                                this.lambda$enterPipModeNow$12(str, beginMediaRequest, lightningView, (String) obj);
                            }
                        });
                        return;
                    }
                    return;
                }
                this.mEnteringPipMode = false;
                setBackgroundPlaybackWebView(null);
                setPipResizeEventGate(lightningView, false, "enter-refused-" + str);
                resetPipPendingState();
                removePipTransitionOverlay();
                if (z2) {
                    leaveFailedPipFullscreen(lightningView, "enter-refused-" + str);
                    return;
                }
                return;
            } catch (Exception unused) {
                this.mEnteringPipMode = false;
                setBackgroundPlaybackWebView(null);
                resetPipPendingState();
                removePipTransitionOverlay();
                str2 = "enter-error-";
                setPipResizeEventGate(lightningView, false, f30.m5292("enter-error-", str));
                if (!z2) {
                    return;
                }
            }
        }
        leaveFailedPipFullscreen(lightningView, f30.m5292(str2, str));
    }

    private void evaluateFullMediaJs(EWebView eWebView, String str, Runnable runnable) {
        try {
            eWebView.evaluateJavascript(str, new sy0(1, this, runnable));
        } catch (Exception unused) {
            runnable.run();
        }
    }

    private void evaluateMediaControl(LightningView lightningView, String str) {
        evaluateMediaControl(lightningView, str, null);
    }

    private void evaluateMediaControl(LightningView lightningView, String str, ValueCallback<String> valueCallback) {
        if (lightningView != null) {
            try {
                if (lightningView.getWebView() != null) {
                    lightningView.getWebView().evaluateJavascript(str, valueCallback);
                }
            } catch (Exception unused) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(null);
                    return;
                }
                return;
            }
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
    }

    private void evaluateMediaRequest(MediaRequest mediaRequest, String str, ValueCallback<String> valueCallback) {
        if (isCurrentMediaRequest(mediaRequest)) {
            evaluateMediaControl(mediaRequest.tab, str, new d(this, mediaRequest, valueCallback, 2));
        }
    }

    private View findForwardedTouchTarget(View view, float f, float f2) {
        View findForwardedTouchTarget;
        if (!isRawPointInsideView(view, f, f2)) {
            return null;
        }
        if (!(view instanceof ViewGroup)) {
            return view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt != null && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.01f && (findForwardedTouchTarget = findForwardedTouchTarget(childAt, f, f2)) != null) {
                return findForwardedTouchTarget;
            }
        }
        return view;
    }

    private void finishMediaRequest(MediaRequest mediaRequest) {
        if (mediaRequest == null || this.mMediaRequest != mediaRequest) {
            return;
        }
        this.mMediaRequest = null;
        this.mHandler.removeCallbacksAndMessages(mediaRequest);
        restoreMediaGestureSetting(mediaRequest);
    }

    private static Rect fitSourceRectToAspect(Rect rect, Rational rational) {
        if (rect.width() <= 0 || rect.height() <= 0 || rational.getNumerator() <= 0 || rational.getDenominator() <= 0) {
            return rect;
        }
        double numerator = rational.getNumerator() / rational.getDenominator();
        double width = rect.width() / rect.height();
        Rect rect2 = new Rect(rect);
        if (width > numerator) {
            int max = Math.max(1, (int) Math.round(rect.height() * numerator));
            int max2 = rect.left + Math.max(0, (rect.width() - max) / 2);
            rect2.left = max2;
            rect2.right = max2 + max;
        } else if (width < numerator) {
            int max3 = Math.max(1, (int) Math.round(rect.width() / numerator));
            int max4 = rect.top + Math.max(0, (rect.height() - max3) / 2);
            rect2.top = max4;
            rect2.bottom = max4 + max3;
        }
        return rect2;
    }

    public static View.AccessibilityDelegate getAccessibilityDelegateCompat(View view) {
        return view.getAccessibilityDelegate();
    }

    private LightningView getCurrentPipTab() {
        LightningView lightningView = this.mPipTab;
        return lightningView == null ? this.mHost.getCurrentTab() : lightningView;
    }

    private TabMediaState getMediaStateForDimensionUpdate(LightningView lightningView) {
        if (lightningView == null) {
            return this.mActive;
        }
        TabMediaState orCreateTabState = getOrCreateTabState(lightningView.getId());
        LightningView currentTab = this.mHost.getCurrentTab();
        if (currentTab != null && currentTab.getId() == lightningView.getId()) {
            this.mActive = orCreateTabState;
        }
        return orCreateTabState;
    }

    private TabMediaState getOrCreateTabState(int i2) {
        TabMediaState tabMediaState = this.mTabMediaStates.get(i2);
        if (tabMediaState != null) {
            return tabMediaState;
        }
        TabMediaState tabMediaState2 = new TabMediaState();
        this.mTabMediaStates.put(i2, tabMediaState2);
        return tabMediaState2;
    }

    private static int getOrientationClass(int i2) {
        if (i2 != 0) {
            if (i2 == 1) {
                return 1;
            }
            if (i2 != 11) {
                if (i2 == 12) {
                    return 1;
                }
                switch (i2) {
                    case 6:
                    case 8:
                        break;
                    case 7:
                    case 9:
                        return 1;
                    default:
                        return 0;
                }
            }
        }
        return 2;
    }

    private long getOverlayFullscreenExitGuardTransitionTimeoutMs(String str) {
        return "overlay-rotation".equals(str) ? 500L : 2500L;
    }

    private TabMediaState getPageStartedMediaState(LightningView lightningView) {
        LightningView currentTab = this.mHost.getCurrentTab();
        return (currentTab == null || currentTab.getId() != lightningView.getId()) ? this.mTabMediaStates.get(lightningView.getId()) : this.mActive;
    }

    private TabMediaState getPipMediaState(LightningView lightningView) {
        if (lightningView != null) {
            TabMediaState tabMediaState = this.mTabMediaStates.get(lightningView.getId());
            if (tabMediaState != null) {
                return tabMediaState;
            }
            LightningView currentTab = this.mHost.getCurrentTab();
            if (currentTab == null || currentTab.getId() != lightningView.getId()) {
                return null;
            }
        }
        return this.mActive;
    }

    private String getPipPageUrl(LightningView lightningView) {
        if (lightningView != null) {
            return lightningView.getThreadSafeUrl();
        }
        return null;
    }

    public void handleMediaClose(LightningView lightningView) {
        evaluateMediaControl(lightningView, buildInjectedMediaControlJs("pause"));
        this.mActive.isMediaPlaying = false;
        stopBackgroundPlaybackService();
        updateMediaState(true);
        releaseMediaSession();
    }

    public void handleMediaNext(LightningView lightningView) {
        handleMediaSkip(lightningView, "next");
    }

    public void handleMediaPause(LightningView lightningView) {
        evaluateMediaControl(lightningView, buildInjectedMediaControlJs("pause"));
    }

    public void handleMediaPlay(LightningView lightningView) {
        evaluateMediaControl(lightningView, buildInjectedMediaControlJs("play"));
    }

    public void handleMediaPrevious(LightningView lightningView) {
        handleMediaSkip(lightningView, "previous");
    }

    public void handleMediaSeekTo(LightningView lightningView, final long j) {
        evaluateMediaControl(lightningView, buildInjectedMediaControlJs("seek", "{t:" + (j / 1000.0d) + "}"), new ValueCallback() { // from class: i.hj1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MediaController.this.lambda$handleMediaSeekTo$17(j, (String) obj);
            }
        });
    }

    private void handleMediaSkip(LightningView lightningView, String str) {
        evaluateMediaControl(lightningView, buildInjectedMediaControlJs(str));
    }

    private void hidePipActivationStrip(LightningView lightningView, String str) {
        if (lightningView != null) {
            evaluateMediaControl(lightningView, buildInjectedHidePipActivationStripJs(str));
        }
    }

    private void initMediaSession() {
        if (this.mMediaSession == null) {
            Activity activity2 = this.mHost.getActivity2();
            try {
                MediaSession mediaSession = new MediaSession(activity2, "BrowserMediaSession");
                this.mMediaSession = mediaSession;
                mediaSession.setActive(true);
                this.mMediaSession.setFlags(3);
                PendingIntent buildPlaybackSessionActivityPendingIntent = buildPlaybackSessionActivityPendingIntent();
                if (buildPlaybackSessionActivityPendingIntent != null) {
                    this.mMediaSession.setSessionActivity(buildPlaybackSessionActivityPendingIntent);
                }
                LightningView currentTab = this.mHost.getCurrentTab();
                String title = !this.mActive.lastMediaTitle.isEmpty() ? this.mActive.lastMediaTitle : currentTab != null ? currentTab.getTitle() : activity2.getString(com.turbr00t.idm.R.string.app_name);
                String threadSafeUrl = !this.mActive.lastMediaUrl.isEmpty() ? this.mActive.lastMediaUrl : currentTab != null ? currentTab.getThreadSafeUrl() : "";
                MediaMetadata.Builder putString = new MediaMetadata.Builder().putString(MediaMetadataCompat.METADATA_KEY_TITLE, title).putString(MediaMetadataCompat.METADATA_KEY_DISPLAY_TITLE, title).putString(MediaMetadataCompat.METADATA_KEY_ARTIST, threadSafeUrl).putString(MediaMetadataCompat.METADATA_KEY_DISPLAY_SUBTITLE, threadSafeUrl);
                if (this.mActive.lastMediaDurationMs > 0) {
                    putString.putLong(MediaMetadataCompat.METADATA_KEY_DURATION, this.mActive.lastMediaDurationMs);
                }
                this.mMediaSession.setMetadata(putString.build());
                this.mPublishedMediaDurationMs = Math.max(0L, this.mActive.lastMediaDurationMs);
                this.mMediaSession.setPlaybackState(new PlaybackState.Builder().setState(3, this.mActive.lastMediaPositionMs > 0 ? this.mActive.lastMediaPositionMs : -1L, this.mActive.lastMediaPlaybackRate).setActions(buildMediaPlaybackActions()).addCustomAction(ACTION_MEDIA_CLOSE, activity2.getString(com.turbr00t.idm.R.string.close), com.turbr00t.idm.R.drawable.ic_action_ic_close).build());
                this.mMediaSession.setCallback(new MediaSession.Callback() { // from class: acr.browser.lightning.activity.MediaController.3
                    public AnonymousClass3() {
                    }

                    private LightningView ct() {
                        return MediaController.this.mHost.getCurrentTab();
                    }

                    @Override // android.media.session.MediaSession.Callback
                    public void onCustomAction(String str, Bundle bundle) {
                        if (MediaController.ACTION_MEDIA_CLOSE.equals(str)) {
                            MediaController.this.handleMediaClose(ct());
                        }
                    }

                    @Override // android.media.session.MediaSession.Callback
                    public boolean onMediaButtonEvent(Intent intent) {
                        KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                        if (keyEvent == null || !MediaController.this.handleMediaTransportKey(ct(), keyEvent.getKeyCode(), keyEvent)) {
                            return super.onMediaButtonEvent(intent);
                        }
                        return true;
                    }

                    @Override // android.media.session.MediaSession.Callback
                    public void onPause() {
                        MediaController.this.handleMediaPause(ct());
                    }

                    @Override // android.media.session.MediaSession.Callback
                    public void onPlay() {
                        MediaController.this.handleMediaPlay(ct());
                    }

                    @Override // android.media.session.MediaSession.Callback
                    public void onSeekTo(long j) {
                        MediaController.this.handleMediaSeekTo(ct(), j);
                    }

                    @Override // android.media.session.MediaSession.Callback
                    public void onSkipToNext() {
                        MediaController.this.handleMediaNext(ct());
                    }

                    @Override // android.media.session.MediaSession.Callback
                    public void onSkipToPrevious() {
                        MediaController.this.handleMediaPrevious(ct());
                    }

                    @Override // android.media.session.MediaSession.Callback
                    public void onStop() {
                        MediaController.this.handleMediaClose(ct());
                    }
                });
            } catch (Exception unused) {
            }
        }
    }

    private void invalidateAsyncMediaCallbacks() {
        this.mAsyncMediaGeneration++;
        cancelMediaRequest();
        cancelPendingOverlaySetup();
    }

    private static boolean isAllowedPipAspectRatio(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            return false;
        }
        double d = i2 / i3;
        return d >= MIN_PIP_ASPECT_RATIO && d <= MAX_PIP_ASPECT_RATIO;
    }

    private boolean isCurrentMediaOwner(LightningView lightningView, EWebView eWebView) {
        return isLiveMediaTab(lightningView, eWebView) && this.mHost.getCurrentTab() == lightningView;
    }

    private boolean isCurrentMediaRequest(MediaRequest mediaRequest) {
        if (this.mMediaRequest != mediaRequest) {
            return false;
        }
        if (isCurrentMediaOwner(mediaRequest.tab, mediaRequest.webView) && !this.mHost.isActivityFinishing()) {
            return true;
        }
        cancelMediaRequest();
        return false;
    }

    private boolean isJavascriptTrue(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String trim = str.trim();
        if (trim.startsWith("\"") && trim.endsWith("\"") && trim.length() >= 2) {
            trim = f30.m5277(1, 1, trim);
        }
        return "true".equalsIgnoreCase(trim);
    }

    private boolean isLiveMediaTab(LightningView lightningView, EWebView eWebView) {
        return (this.mReleased || lightningView == null || lightningView.getWebView() != eWebView) ? false : true;
    }

    private static boolean isOverlayContainerSettled(View view, int i2) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return false;
        }
        if (i2 == 2) {
            if (width < height) {
                return false;
            }
        } else if (i2 == 1 && height < width) {
            return false;
        }
        return true;
    }

    private boolean isPipTab(LightningView lightningView) {
        LightningView lightningView2 = this.mPipTab;
        return lightningView2 != null && lightningView2.getId() == lightningView.getId();
    }

    private boolean isRawPointInsideView(View view, float f, float f2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        if (f < iArr[0] || f >= view.getWidth() + r1) {
            return false;
        }
        int i2 = iArr[1];
        return f2 >= ((float) i2) && f2 < ((float) (view.getHeight() + i2));
    }

    private static boolean isRendererSubtreeView(View view, WebView webView) {
        while (view != webView) {
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                return false;
            }
            view = (View) parent;
        }
        return true;
    }

    public /* synthetic */ void lambda$attachProgressListener$18(LightningView lightningView, EWebView eWebView, TabMediaState tabMediaState, int i2, String str) {
        if (isLiveMediaTab(lightningView, eWebView) && this.mProgressListenerTab == lightningView && tabMediaState.progressListenerToken == i2) {
            String unquoteJavascriptString = unquoteJavascriptString(str);
            if (d43.m4273(unquoteJavascriptString, "iframe", "attached")) {
                return;
            }
            boolean z = "no-video".equals(unquoteJavascriptString) && this.mVideoPlayerOverlay != null;
            if (z) {
                this.mVideoPlayerOverlay.setHasActiveVideo(false);
            }
            tabMediaState.isMediaPlaying = false;
            tabMediaState.isAudio = false;
            removeProgressListener(lightningView);
            if (z) {
                scheduleOverlayMediaRetry(lightningView, eWebView);
            }
        }
    }

    public /* synthetic */ void lambda$buildOverlayAfterMediaJs$5(EWebView eWebView, LightningView lightningView, Activity activity, View view, View view2) {
        if (!isPipRequested() && eWebView != null && isCurrentMediaOwner(lightningView, eWebView) && this.mHost.getActivity2() == activity && !this.mHost.isActivityFinishing() && view != null && this.mHost.getCustomView() == view && view.getParent() == view2 && view2.isAttachedToWindow() && this.mVideoPlayerOverlay == null) {
            VideoPlayerOverlay videoPlayerOverlay = new VideoPlayerOverlay(activity);
            this.mVideoPlayerOverlay = videoPlayerOverlay;
            videoPlayerOverlay.setCallback(this);
            if (this.mDeferredOverlayPlaybackTab == lightningView && this.mDeferredOverlayPlaybackWebView == eWebView) {
                clearDeferredOverlayPlaybackOwner();
            } else {
                restoreDeferredOverlayPlayback();
            }
            if (lightningView != null) {
                this.mVideoPlayerOverlay.setTitle(lightningView.getTitle());
            }
            if (view2 instanceof FrameLayout) {
                ((FrameLayout) view2).addView(this.mVideoPlayerOverlay, new FrameLayout.LayoutParams(-1, -1));
                view2.bringToFront();
                this.mVideoPlayerOverlay.bringToFront();
                view2.setElevation(10000.0f);
                view2.setTranslationZ(10000.0f);
                this.mVideoPlayerOverlay.setElevation(10001.0f);
                this.mVideoPlayerOverlay.setTranslationZ(10001.0f);
                this.mVideoPlayerOverlay.onFullscreenContainerAttached();
            }
            attachProgressListener(lightningView);
        }
    }

    public void lambda$confirmIframeActivationReadyAndRequest$30(MediaRequest mediaRequest, long j, String str, String str2, String str3) {
        ActivationTap parseActivationTap = parseActivationTap(str3, mediaRequest.webView);
        if (parseActivationTap.awaitingActivationStripReady() && SystemClock.uptimeMillis() < j) {
            postMediaRequest(mediaRequest, new m0(2, j, mediaRequest, this, str, str2), PIP_ACTIVATION_READY_POLL_MS);
            return;
        }
        if (!parseActivationTap.awaitingActivationStripReady() && "iframe-strip".equals(parseActivationTap.target)) {
            dispatchPipActivationTapAndFullscreenRequest(mediaRequest, str, parseActivationTap, str2);
            return;
        }
        hidePipActivationStrip(mediaRequest.tab, TextUtils.isEmpty(parseActivationTap.target) ? "activation-strip-not-ready" : vs1.m9757(new StringBuilder(), parseActivationTap.target, "-not-ready"));
        finishMediaRequest(mediaRequest);
        if ("queryPageForPipCandidateVideo".equals(str)) {
            resetPipPendingState();
            d43.m4315(this.mHost.getActivity2(), this.mHost.getActivity2().getString(com.turbr00t.idm.R.string.unable_to_request_pip), 1);
        }
    }

    public /* synthetic */ void lambda$createOverlay$2(Activity activity, View view, LightningView lightningView, EWebView eWebView, View view2) {
        cancelPendingOverlaySetup();
        buildOverlayAfterMediaJs(activity, view, lightningView, eWebView, view2);
    }

    public static /* synthetic */ void lambda$createOverlay$3(View view, int i2, Runnable runnable) {
        if (view.isLayoutRequested() || !isOverlayContainerSettled(view, i2)) {
            return;
        }
        runnable.run();
    }

    public /* synthetic */ void lambda$createOverlay$4(int i2, Runnable runnable, View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if (isOverlayContainerSettled(view, i2)) {
            this.mHandler.postAtTime(runnable, this.mOverlaySetupToken, SystemClock.uptimeMillis());
        }
    }

    public void lambda$dispatchPipActivationTapAndFullscreenRequest$31(MediaRequest mediaRequest, String str, String str2) {
        restoreMediaGestureSetting(mediaRequest);
        if (!isJavascriptTrue(str2) && "queryPageForPipCandidateVideo".equals(str)) {
            resetPipPendingState();
            d43.m4315(this.mHost.getActivity2(), this.mHost.getActivity2().getString(com.turbr00t.idm.R.string.unable_to_request_pip), 1);
        }
        if (this.mPendingPipMode) {
            return;
        }
        finishMediaRequest(mediaRequest);
    }

    public /* synthetic */ void lambda$dispatchPipActivationTapAndFullscreenRequest$32(MediaRequest mediaRequest, String str, String str2) {
        evaluateMediaRequest(mediaRequest, str, new d(this, mediaRequest, str2, 3));
    }

    public /* synthetic */ void lambda$dispatchPipActivationTapAndRequest$25(String str, MediaRequest mediaRequest) {
        if (!this.mPendingPipMode || this.mIsInPipMode || this.mEnteringPipMode) {
            finishMediaRequest(mediaRequest);
        } else {
            resetPipPendingState();
        }
    }

    public /* synthetic */ void lambda$ensureMediaJsInitialized$22(int i2, LightningView lightningView, EWebView eWebView, Runnable runnable) {
        if (this.mReleased || i2 != this.mAsyncMediaGeneration) {
            return;
        }
        if (lightningView == null || isLiveMediaTab(lightningView, eWebView)) {
            runnable.run();
        }
    }

    public /* synthetic */ void lambda$ensureMediaJsInitialized$23(Runnable runnable, int i2, LightningView lightningView, EWebView eWebView, String str, String str2) {
        try {
            if ("true".equals(str2)) {
                runnable.run();
            } else if (!this.mReleased && i2 == this.mAsyncMediaGeneration && isLiveMediaTab(lightningView, eWebView)) {
                evaluateFullMediaJs(eWebView, str, runnable);
            }
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ void lambda$enterPipMode$7(MediaRequest mediaRequest, LightningView lightningView) {
        if (isCurrentMediaRequest(mediaRequest)) {
            attachProgressListener(lightningView);
            if (this.mHost.getCustomView() == null) {
                queryPageForPipCandidateVideo(mediaRequest, true);
            } else {
                resetPipPendingState();
                enterPipModeNow(lightningView, "fullscreen", true);
            }
        }
    }

    public /* synthetic */ void lambda$enterPipModeNow$12(String str, MediaRequest mediaRequest, LightningView lightningView, String str2) {
        PipPrimeResult parseQueryAndPrimeForPipResult;
        try {
            parseQueryAndPrimeForPipResult = parseQueryAndPrimeForPipResult(str2);
            if (updateCachedMediaDimensions(lightningView, parseQueryAndPrimeForPipResult.width, parseQueryAndPrimeForPipResult.height) && this.mIsInPipMode) {
                updatePipParams();
            }
        } catch (JSONException unused) {
        }
        if (parseQueryAndPrimeForPipResult.audio) {
            finishMediaRequest(mediaRequest);
            this.mPipRestore = PipRestore.NONE;
            removePipTransitionOverlay();
            hidePipActivationStrip(lightningView, "pip-audio-candidate");
            return;
        }
        if (parseQueryAndPrimeForPipResult.primed) {
            if (relaxMediaGestureSetting(mediaRequest)) {
                dispatchPipActivationTapAndRequest(mediaRequest, "enterPipModeNow", buildInjectedRequestPipFullscreenJs());
                return;
            }
            return;
        }
        finishMediaRequest(mediaRequest);
    }

    public /* synthetic */ void lambda$evaluateFullMediaJs$24(Runnable runnable, String str) {
        try {
            if ("true".equals(str)) {
                runnable.run();
            } else {
                this.mHandler.postDelayed(runnable, 500L);
            }
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ void lambda$evaluateMediaRequest$0(MediaRequest mediaRequest, ValueCallback valueCallback, String str) {
        if (isCurrentMediaRequest(mediaRequest)) {
            valueCallback.onReceiveValue(str);
        }
    }

    public /* synthetic */ void lambda$handleMediaSeekTo$17(long j, String str) {
        if (parseJavascriptInt(str) > 0) {
            this.mActive.lastMediaPositionMs = j;
        }
    }

    public /* synthetic */ void lambda$leaveFailedPipFullscreen$13(int i2, LightningView lightningView) {
        if (this.mReleased || i2 != this.mAsyncMediaGeneration || this.mIsInPipMode || this.mEnteringPipMode) {
            return;
        }
        evaluateMediaControl(lightningView, buildInjectedBooleanMediaCallJs("window._idmLeaveFailedPipFullscreen"));
    }

    public static /* synthetic */ int lambda$markOverlayFullscreenExitGuardTransitionObserved$15(int i2, int i3) {
        return Math.max(i3, i2);
    }

    public /* synthetic */ void lambda$onCurrentTabChanged$20(LightningView lightningView, EWebView eWebView, boolean z) {
        if (isCurrentMediaOwner(lightningView, eWebView)) {
            if (isMediaMonitoringEnabled(lightningView) || z) {
                attachProgressListener(lightningView);
            }
        }
    }

    public /* synthetic */ void lambda$onPageFinished$21(LightningView lightningView, EWebView eWebView) {
        if (isCurrentMediaOwner(lightningView, eWebView) && isMediaMonitoringEnabled(lightningView)) {
            attachProgressListener(lightningView);
        }
    }

    public /* synthetic */ void lambda$onPictureInPictureModeChanged$14() {
        restoreUiAfterPipExit("onPictureInPictureModeChanged");
    }

    public /* synthetic */ void lambda$onShowCustomViewComplete$6(LightningView lightningView, EWebView eWebView, View view) {
        if (isCurrentMediaOwner(lightningView, eWebView) && this.mHost.getCustomView() == view && shouldMeasureFrameRate(lightningView)) {
            attachProgressListener(lightningView);
        }
    }

    public /* synthetic */ void lambda$postMediaRequest$1(MediaRequest mediaRequest, Runnable runnable) {
        if (isCurrentMediaRequest(mediaRequest)) {
            runnable.run();
        }
    }

    public void lambda$primeAndRequestVideoFullscreenFromShortcut$10(MediaRequest mediaRequest, LightningView lightningView, String str) {
        PipPrimeResult pipPrimeResult;
        Activity activity2;
        try {
            pipPrimeResult = parseQueryAndPrimeForPipResult(str);
        } catch (JSONException unused) {
            pipPrimeResult = new PipPrimeResult(0);
        }
        boolean z = pipPrimeResult.audio;
        int i2 = com.turbr00t.idm.R.string.pip_active_video_required;
        if (z) {
            finishMediaRequest(mediaRequest);
            hidePipActivationStrip(lightningView, "force-video-fullscreen-audio-candidate");
            activity2 = this.mHost.getActivity2();
        } else {
            if (pipPrimeResult.primed) {
                dispatchPipActivationTapAndRequest(mediaRequest, "forceVideoFullscreenFromShortcut", buildInjectedRequestForceVideoFullscreenJs());
                return;
            }
            finishMediaRequest(mediaRequest);
            activity2 = this.mHost.getActivity2();
            if (pipPrimeResult.count <= 0) {
                i2 = com.turbr00t.idm.R.string.no_video_found;
            }
        }
        d43.m4315(activity2, activity2.getString(i2), 1);
    }

    public void lambda$queryPageForBackgroundPlayCandidate$11(MediaRequest mediaRequest, boolean z, String str) {
        BackgroundPlayResult backgroundPlayResult;
        String str2;
        try {
            backgroundPlayResult = parseBackgroundPlayResult(str);
        } catch (JSONException unused) {
            backgroundPlayResult = new BackgroundPlayResult(0);
        }
        if (backgroundPlayResult.eligible) {
            this.mActive.isMediaPlaying = backgroundPlayResult.playing;
            this.mActive.isAudio = backgroundPlayResult.audio;
            initMediaSession();
            updatePlaybackState(backgroundPlayResult.playing);
            startBackgroundPlaybackService();
            finishMediaRequest(mediaRequest);
            if (!this.mBackgroundPlaybackServiceActive && !z) {
                return;
            } else {
                str2 = "background-play";
            }
        } else {
            finishMediaRequest(mediaRequest);
            if (!z) {
                d43.m4315(this.mHost.getActivity2(), this.mHost.getActivity2().getString(com.turbr00t.idm.R.string.no_active_media), 1);
                return;
            }
            str2 = "background-play-unavailable";
        }
        minimizeAppWithFullscreenExitGuard(str2);
    }

    public void lambda$queryPageForPipCandidateVideo$33(LightningView lightningView, MediaRequest mediaRequest, boolean z, String str) {
        PipPrimeResult pipPrimeResult;
        Activity activity2;
        try {
            pipPrimeResult = parseQueryAndPrimeForPipResult(str);
        } catch (JSONException unused) {
            pipPrimeResult = new PipPrimeResult(0);
        }
        updateCachedMediaDimensions(lightningView, pipPrimeResult.width, pipPrimeResult.height);
        boolean z2 = pipPrimeResult.audio;
        int i2 = com.turbr00t.idm.R.string.pip_active_video_required;
        if (z2) {
            hidePipActivationStrip(lightningView, "pip-audio-candidate");
            resetPipPendingState();
            activity2 = this.mHost.getActivity2();
        } else if (pipPrimeResult.primed) {
            if (relaxMediaGestureSetting(mediaRequest)) {
                dispatchPipActivationTapAndRequest(mediaRequest, "queryPageForPipCandidateVideo", buildInjectedRequestPipFullscreenJs(z));
                return;
            }
            return;
        } else {
            resetPipPendingState();
            activity2 = this.mHost.getActivity2();
            if (pipPrimeResult.count <= 0) {
                i2 = com.turbr00t.idm.R.string.no_video_found;
            }
        }
        d43.m4315(activity2, activity2.getString(i2), 1);
    }

    public /* synthetic */ void lambda$scheduleOverlayMediaRetry$19(int i2, VideoPlayerOverlay videoPlayerOverlay, LightningView lightningView, EWebView eWebView) {
        if (i2 == this.mAsyncMediaGeneration && this.mVideoPlayerOverlay == videoPlayerOverlay && this.mProgressListenerTab == null && isCurrentMediaOwner(lightningView, eWebView) && !this.mHost.isActivityFinishing()) {
            attachProgressListener(lightningView);
        }
    }

    public void lambda$waitForPipActivationReadyAndRequest$28(MediaRequest mediaRequest, long j, String str, String str2, String str3) {
        MediaRequest mediaRequest2;
        MediaController mediaController;
        long j2;
        m0 m0Var;
        ActivationTap parseActivationTap = parseActivationTap(str3, mediaRequest.webView);
        if (!parseActivationTap.awaitingActivationStripReady() || SystemClock.uptimeMillis() >= j) {
            boolean awaitingActivationStripReady = parseActivationTap.awaitingActivationStripReady();
            String str4 = parseActivationTap.target;
            if (awaitingActivationStripReady) {
                hidePipActivationStrip(mediaRequest.tab, TextUtils.isEmpty(str4) ? "activation-strip-not-ready" : vs1.m9757(new StringBuilder(), parseActivationTap.target, "-not-ready"));
                finishMediaRequest(mediaRequest);
                if ("queryPageForPipCandidateVideo".equals(str)) {
                    resetPipPendingState();
                    d43.m4315(this.mHost.getActivity2(), this.mHost.getActivity2().getString(com.turbr00t.idm.R.string.unable_to_request_pip), 1);
                    return;
                }
                return;
            }
            if (!"iframe-strip".equals(str4)) {
                dispatchPipActivationTapAndFullscreenRequest(mediaRequest, str, parseActivationTap, str2);
                return;
            }
            m0 m0Var2 = new m0(1, j, mediaRequest, this, str, str2);
            mediaRequest2 = mediaRequest;
            mediaController = this;
            j2 = 120;
            m0Var = m0Var2;
        } else {
            mediaController = this;
            mediaRequest2 = mediaRequest;
            m0Var = new m0(0, j, mediaRequest2, mediaController, str, str2);
            j2 = PIP_ACTIVATION_READY_POLL_MS;
        }
        mediaController.postMediaRequest(mediaRequest2, m0Var, j2);
    }

    private void leaveFailedPipFullscreen(LightningView lightningView, String str) {
        clearOverlayRotationRequested(str);
        this.mHandler.post(new j3(this, this.mAsyncMediaGeneration, lightningView, 10));
        d43.m4315(this.mHost.getActivity2(), this.mHost.getActivity2().getString(com.turbr00t.idm.R.string.unable_to_request_pip), 1);
    }

    private void markOverlayFullscreenExitGuardTransitionObserved(String str) {
        if (this.mOverlayRotationRequested.get()) {
            final int i2 = this.mOverlayRotationRequestSeq.get();
            this.mOverlayRotationTransitionObservedSeq.updateAndGet(new IntUnaryOperator() { // from class: i.ij1
                @Override // java.util.function.IntUnaryOperator
                public final int applyAsInt(int i3) {
                    int lambda$markOverlayFullscreenExitGuardTransitionObserved$15;
                    lambda$markOverlayFullscreenExitGuardTransitionObserved$15 = MediaController.lambda$markOverlayFullscreenExitGuardTransitionObserved$15(i2, i3);
                    return lambda$markOverlayFullscreenExitGuardTransitionObserved$15;
                }
            });
            scheduleOverlayRotationRequestedClear(str, false, 500L);
        }
    }

    private void maybeExitForcedPipFullscreen(LightningView lightningView, String str) {
        String str2;
        if (this.mIsInPipMode || this.mPipRestore != PipRestore.PENDING) {
            return;
        }
        if (this.mHost.getCustomView() == null) {
            this.mPipRestore = PipRestore.NONE;
            str2 = "-no-custom-view";
        } else {
            this.mPipRestore = PipRestore.RESTORING;
            str2 = "-exit-forced-fs";
        }
        restorePagePipPresentation(lightningView, vs1.m9737(str, str2));
    }

    private void minimizeAppWithFullscreenExitGuard(String str) {
        armOverlayFullscreenExitGuard(str);
        this.mHost.minimizeApp();
    }

    private void notifyAccessibilitySubtreeChanged(View view) {
        if (view != null) {
            try {
                view.invalidate();
            } catch (Throwable unused) {
            }
            try {
                view.sendAccessibilityEvent(2048);
            } catch (Throwable unused2) {
            }
            try {
                ViewParent parent = view.getParent();
                if (parent != null) {
                    parent.notifySubtreeAccessibilityStateChanged(view, view, 1);
                }
            } catch (Throwable unused3) {
            }
        }
    }

    private void notifyOverlayAccessibilityPreserved(View view) {
        notifyAccessibilitySubtreeChanged(view);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt != null) {
                    notifyAccessibilitySubtreeChanged(childAt);
                    if (childAt instanceof ViewGroup) {
                        notifyOverlayAccessibilityPreserved(childAt);
                    }
                }
            }
        }
    }

    private ActivationTap parseActivationTap(String str, WebView webView) {
        String unquoteJavascriptString = unquoteJavascriptString(str);
        if (!TextUtils.isEmpty(unquoteJavascriptString)) {
            try {
                JSONObject jSONObject = new JSONObject(unquoteJavascriptString);
                String optString = jSONObject.optString("target");
                boolean optBoolean = jSONObject.optBoolean("ready", false);
                if ("iframe-media".equals(optString) || "iframe-strip".equals(optString)) {
                    float optDouble = (float) jSONObject.optDouble("tapX", 0.0d);
                    float optDouble2 = (float) jSONObject.optDouble("tapY", 0.0d);
                    int optInt = jSONObject.optInt("viewportWidth", 0);
                    int optInt2 = jSONObject.optInt("viewportHeight", 0);
                    int width = webView.getWidth();
                    int height = webView.getHeight();
                    if (optInt > 0 && width > 0) {
                        optDouble = (optDouble * width) / optInt;
                    }
                    if (optInt2 > 0 && height > 0) {
                        optDouble2 = (optDouble2 * height) / optInt2;
                    }
                    if (width > 1) {
                        optDouble = Math.max(0.0f, Math.min(width - 1.0f, optDouble));
                    }
                    if (height > 1) {
                        optDouble2 = Math.max(0.0f, Math.min(height - 1.0f, optDouble2));
                    }
                    return new ActivationTap(optDouble, optDouble2, optString, optBoolean);
                }
                if (ImagesContract.LOCAL.equals(optString)) {
                    return new ActivationTap(0.0f, 0.0f, optString, optBoolean);
                }
            } catch (JSONException unused) {
            }
        }
        return new ActivationTap(0.0f, 0.0f, "", true);
    }

    private BackgroundPlayResult parseBackgroundPlayResult(String str) {
        String trim = unquoteJavascriptString(str).trim();
        if (TextUtils.isEmpty(trim)) {
            trim = "{}";
        }
        JSONObject jSONObject = new JSONObject(trim);
        BackgroundPlayResult backgroundPlayResult = new BackgroundPlayResult(0);
        backgroundPlayResult.eligible = jSONObject.optBoolean("eligible", false);
        backgroundPlayResult.mediaCount = jSONObject.optInt("mediaCount", 0);
        backgroundPlayResult.playingMediaCount = jSONObject.optInt("playingMediaCount", 0);
        backgroundPlayResult.audio = jSONObject.optBoolean("audio", false);
        backgroundPlayResult.playing = jSONObject.optBoolean("playing", false);
        return backgroundPlayResult;
    }

    private int parseJavascriptInt(String str) {
        if (!TextUtils.isEmpty(str)) {
            String trim = str.trim();
            if (trim.startsWith("\"") && trim.endsWith("\"") && trim.length() >= 2) {
                trim = f30.m5277(1, 1, trim);
            }
            try {
                return Integer.parseInt(trim);
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    private PipPrimeResult parseQueryAndPrimeForPipResult(String str) {
        String trim = unquoteJavascriptString(str).trim();
        if (TextUtils.isEmpty(trim)) {
            trim = "{}";
        }
        JSONObject jSONObject = new JSONObject(trim);
        PipPrimeResult pipPrimeResult = new PipPrimeResult(0);
        pipPrimeResult.count = jSONObject.optInt("count", 0);
        pipPrimeResult.playingCount = jSONObject.optInt("playingCount", 0);
        pipPrimeResult.primed = jSONObject.optBoolean("primed", false);
        pipPrimeResult.audio = jSONObject.optBoolean("audio", false);
        pipPrimeResult.width = jSONObject.optInt("w", 0);
        pipPrimeResult.height = jSONObject.optInt("h", 0);
        return pipPrimeResult;
    }

    private void pauseMediaLeftWithoutBackgroundService(LightningView lightningView) {
        if (lightningView != null) {
            handleMediaPause(lightningView);
        }
    }

    private void postMediaRequest(MediaRequest mediaRequest, Runnable runnable, long j) {
        if (isCurrentMediaRequest(mediaRequest)) {
            this.mHandler.postAtTime(new v(this, mediaRequest, runnable, 4), mediaRequest, SystemClock.uptimeMillis() + j);
        }
    }

    /* renamed from: primeAndRequestVideoFullscreenFromShortcut */
    public void lambda$forceVideoFullscreenFromShortcut$9(MediaRequest mediaRequest) {
        evaluateMediaRequest(mediaRequest, buildInjectedQueryAndPrimeForPipJs(true), new d(this, mediaRequest, mediaRequest.tab));
    }

    /* renamed from: queryPageForBackgroundPlayCandidate */
    public void lambda$enterBackgroundPlayMode$8(final MediaRequest mediaRequest, final boolean z) {
        evaluateMediaRequest(mediaRequest, buildInjectedQueryBackgroundPlayStateJs(true), new ValueCallback() { // from class: acr.browser.lightning.activity.r0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MediaController.this.lambda$queryPageForBackgroundPlayCandidate$11(mediaRequest, z, (String) obj);
            }
        });
    }

    private void queryPageForPipCandidateVideo(final MediaRequest mediaRequest, final boolean z) {
        if (isCurrentMediaRequest(mediaRequest)) {
            final LightningView lightningView = mediaRequest.tab;
            this.mPendingPipMode = true;
            this.mPipRestore = PipRestore.PENDING;
            evaluateMediaRequest(mediaRequest, buildInjectedQueryAndPrimeForPipJs(z), new ValueCallback() { // from class: acr.browser.lightning.activity.o0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    MediaController.this.lambda$queryPageForPipCandidateVideo$33(lightningView, mediaRequest, z, (String) obj);
                }
            });
        }
    }

    private String quoteForJavascript(String str) {
        if (str == null) {
            return "''";
        }
        return "'" + str.replace("\\", "\\\\").replace("'", "\\'").replace("\n", "\\n").replace("\r", "\\r") + "'";
    }

    private void refreshBackgroundPlaybackNotificationIfNeeded(LightningView lightningView) {
        if (!this.mBackgroundPlaybackServiceActive || this.mIsInPipMode || this.mEnteringPipMode) {
            return;
        }
        if (d43.m4286(lightningView != null ? lightningView.getThreadSafeUrl() : null)) {
            return;
        }
        startBackgroundPlaybackService();
    }

    private void refreshHostWindowMode() {
        try {
            this.mHostWindowModeExcludesRefresh = this.mHost.getActivity2().isInMultiWindowMode() || this.mHost.isInPictureInPictureMode();
        } catch (Throwable unused) {
            this.mHostWindowModeExcludesRefresh = true;
        }
    }

    private void registerMediaActionReceiver() {
        if (this.mMediaActionReceiver == null) {
            this.mMediaActionReceiver = new BroadcastReceiver() { // from class: acr.browser.lightning.activity.MediaController.2
                public AnonymousClass2() {
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    String action = intent.getAction();
                    if (action != null) {
                        LightningView currentTab = MediaController.this.mHost.getCurrentTab();
                        char c = 65535;
                        switch (action.hashCode()) {
                            case -1378562259:
                                if (action.equals(MediaController.ACTION_MEDIA_CLOSE)) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case -1366878421:
                                if (action.equals(MediaController.ACTION_MEDIA_PAUSE)) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case 510040830:
                                if (action.equals(MediaController.ACTION_MEDIA_NEXT)) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case 510106431:
                                if (action.equals(MediaController.ACTION_MEDIA_PLAY)) {
                                    c = 3;
                                    break;
                                }
                                break;
                            case 510203917:
                                if (action.equals(MediaController.ACTION_MEDIA_STOP)) {
                                    c = 4;
                                    break;
                                }
                                break;
                            case 1657456002:
                                if (action.equals(MediaController.ACTION_MEDIA_PREVIOUS)) {
                                    c = 5;
                                    break;
                                }
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 4:
                                MediaController.this.handleMediaClose(currentTab);
                                return;
                            case 1:
                                MediaController.this.handleMediaPause(currentTab);
                                return;
                            case 2:
                                MediaController.this.handleMediaNext(currentTab);
                                return;
                            case 3:
                                MediaController.this.handleMediaPlay(currentTab);
                                return;
                            case 5:
                                MediaController.this.handleMediaPrevious(currentTab);
                                return;
                            default:
                                return;
                        }
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(ACTION_MEDIA_PREVIOUS);
            intentFilter.addAction(ACTION_MEDIA_PLAY);
            intentFilter.addAction(ACTION_MEDIA_PAUSE);
            intentFilter.addAction(ACTION_MEDIA_NEXT);
            intentFilter.addAction(ACTION_MEDIA_STOP);
            intentFilter.addAction(ACTION_MEDIA_CLOSE);
            ContextCompat.registerReceiver(this.mHost.getActivity2(), this.mMediaActionReceiver, intentFilter, 4);
        }
    }

    private boolean relaxMediaGestureSetting(MediaRequest mediaRequest) {
        if (!isCurrentMediaRequest(mediaRequest)) {
            return false;
        }
        try {
            WebSettings settings = mediaRequest.webView.getSettings();
            if (settings.getMediaPlaybackRequiresUserGesture()) {
                mediaRequest.relaxedGestureSettings = settings;
                settings.setMediaPlaybackRequiresUserGesture(false);
            }
            return true;
        } catch (RuntimeException unused) {
            cancelMediaRequest();
            return false;
        }
    }

    private void releaseMediaSession() {
        MediaSession mediaSession = this.mMediaSession;
        if (mediaSession != null) {
            try {
                mediaSession.setActive(false);
                this.mMediaSession.release();
            } catch (Exception unused) {
            }
            this.mMediaSession = null;
            this.mPublishedMediaDurationMs = 0L;
        }
    }

    private void releaseVideoPlayerOverlay() {
        VideoPlayerOverlay videoPlayerOverlay = this.mVideoPlayerOverlay;
        this.mVideoPlayerOverlay = null;
        this.mHandler.removeCallbacksAndMessages(this.mOverlayMediaRetryToken);
        this.mOverlayMediaRetryOwner = null;
        boolean z = !this.mReleased && (this.mIsInPipMode || this.mEnteringPipMode || this.mPendingPipMode || this.mBackgroundPlaybackServiceActive);
        if (videoPlayerOverlay == null || !z) {
            if (!z) {
                restoreDeferredOverlayPlayback();
            }
            if (videoPlayerOverlay != null) {
                videoPlayerOverlay.release();
                return;
            }
            return;
        }
        LightningView currentTab = this.mProgressListenerTab != null ? this.mProgressListenerTab : this.mHost.getCurrentTab();
        EWebView webView = currentTab != null ? currentTab.getWebView() : null;
        if (this.mDeferredOverlayPlaybackTab != currentTab || this.mDeferredOverlayPlaybackWebView != webView) {
            restoreDeferredOverlayPlayback();
        }
        this.mDeferredOverlayPlaybackTab = currentTab;
        this.mDeferredOverlayPlaybackWebView = webView;
        videoPlayerOverlay.release(true);
    }

    public void removePipTransitionOverlay() {
        this.mHandler.removeCallbacks(this.mRemovePipTransitionOverlay);
        View view = this.mPipTransitionOverlay;
        if (view != null) {
            this.mPipTransitionOverlay = null;
            try {
                if (view.getParent() instanceof FrameLayout) {
                    ((FrameLayout) view.getParent()).removeView(view);
                }
            } catch (Exception unused) {
            }
        }
    }

    private void removeProgressListener(LightningView lightningView) {
        if (lightningView != null) {
            EWebView webView = lightningView.getWebView();
            if (webView != null) {
                try {
                    LinkedHashMap linkedHashMap = rz0.O;
                    webView.evaluateJavascript("(function(){return typeof window._idmRemoveProgressListener==='function' ? window._idmRemoveProgressListener() : 'missing'})()", null);
                } catch (Exception unused) {
                }
            }
            if (this.mProgressListenerTab == lightningView) {
                this.mProgressListenerTab = null;
            }
        }
    }

    private void resetPipPendingState() {
        finishMediaRequest(this.mMediaRequest);
        this.mPendingPipMode = false;
        this.mMinimizeAfterManualPipEntry = false;
        this.mPipRestore = PipRestore.NONE;
        this.mPipTab = null;
        this.mRequestedOrientationBeforePip = Integer.MIN_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private PipAspectResult resolvePipAspectResult(LightningView lightningView) {
        boolean z;
        Rational rational = new Rational(16, 9);
        String pipPageUrl = getPipPageUrl(lightningView);
        TabMediaState pipMediaState = getPipMediaState(lightningView);
        if (pipMediaState == null) {
            return new PipAspectResult(rational, false);
        }
        int i2 = pipMediaState.lastMediaWidth;
        int i3 = pipMediaState.lastMediaHeight;
        if (i2 > 0 && i3 > 0 && isAllowedPipAspectRatio(i2, i3)) {
            ox0 m4567 = d43.m4567(this.mHost.getActivity2());
            m4567.getClass();
            WebsiteSettingsInfo m4679 = d43.m4679(pipPageUrl, true);
            if (m4679 != null) {
                if (m4679.getMaintainPipAspectRatio() == 1) {
                    z = true;
                } else if (m4679.getMaintainPipAspectRatio() == 0) {
                    z = false;
                }
                if (z) {
                    return new PipAspectResult(new Rational(i2, i3), true);
                }
            }
            z = m4567.f11216;
            if (z) {
            }
        }
        return new PipAspectResult(rational, false);
    }

    private void restoreAccessibilityShieldStateIfNeeded(View view) {
        AccessibilityShieldState remove = this.mAccessibilityShieldStates.remove(view);
        if (remove != null) {
            remove.restore(view);
        }
    }

    private void restoreAllAccessibilityShieldStates() {
        if (this.mAccessibilityShieldStates.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.mAccessibilityShieldStates.entrySet());
        this.mAccessibilityShieldStates.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            try {
                ((AccessibilityShieldState) entry.getValue()).restore((View) entry.getKey());
                notifyAccessibilitySubtreeChanged((View) entry.getKey());
            } catch (Throwable unused) {
            }
        }
    }

    private void restoreDeferredOverlayPlayback() {
        LightningView lightningView = this.mDeferredOverlayPlaybackTab;
        EWebView eWebView = this.mDeferredOverlayPlaybackWebView;
        clearDeferredOverlayPlaybackOwner();
        if (lightningView == null || eWebView == null || lightningView.getWebView() != eWebView) {
            return;
        }
        evaluateMediaControl(lightningView, "(function(){return window._idmCleanupStyles ? window._idmCleanupStyles() : 'n/a'})()");
    }

    private void restoreDeferredOverlayPlaybackIfUnused() {
        if (isPipRequested() || this.mBackgroundPlaybackServiceActive || this.mVideoPlayerOverlay != null || this.mHost.getCustomView() != null) {
            return;
        }
        restoreDeferredOverlayPlayback();
    }

    private void restoreMediaGestureSetting(MediaRequest mediaRequest) {
        WebSettings webSettings = mediaRequest.relaxedGestureSettings;
        mediaRequest.relaxedGestureSettings = null;
        if (webSettings != null) {
            try {
                webSettings.setMediaPlaybackRequiresUserGesture(true);
            } catch (RuntimeException unused) {
            }
        }
    }

    private void restorePagePipPresentation(LightningView lightningView, String str) {
        evaluateMediaControl(lightningView, buildInjectedExitPipPresentationJs());
    }

    private void restoreUiAfterPipExit(String str) {
        if (this.mIsInPipMode || this.mEnteringPipMode || !this.mNeedsPipUiRestore) {
            return;
        }
        this.mNeedsPipUiRestore = false;
        LightningView lightningView = this.mPipTab;
        if (lightningView == null) {
            lightningView = this.mHost.getCurrentTab();
        }
        maybeExitForcedPipFullscreen(lightningView, str);
        if (this.mPipRestore == PipRestore.NONE) {
            this.mPipTab = null;
        }
        restoreDeferredOverlayPlaybackIfUnused();
        this.mHost.requestUiRestoreAfterPip(str);
    }

    private void scheduleOverlayMediaRetry(LightningView lightningView, EWebView eWebView) {
        VideoPlayerOverlay videoPlayerOverlay = this.mVideoPlayerOverlay;
        if (videoPlayerOverlay != null) {
            if (this.mOverlayMediaRetryOwner != videoPlayerOverlay) {
                this.mOverlayMediaRetryOwner = videoPlayerOverlay;
                this.mOverlayMediaRetryCount = 0;
            }
            int i2 = this.mOverlayMediaRetryCount;
            long[] jArr = OVERLAY_MEDIA_RETRY_DELAYS_MS;
            if (i2 < jArr.length) {
                int i3 = this.mAsyncMediaGeneration;
                this.mOverlayMediaRetryCount = i2 + 1;
                this.mHandler.postAtTime(new se(this, i3, videoPlayerOverlay, lightningView, eWebView, 3), this.mOverlayMediaRetryToken, SystemClock.uptimeMillis() + jArr[i2]);
            }
        }
    }

    private void scheduleOverlayRotationRequestedClear(String str, boolean z, long j) {
        if (this.mOverlayRotationRequested.get()) {
            this.mHandler.postDelayed(new k3(this, this.mOverlayRotationRequestSeq.get(), str, z), j);
        }
    }

    private void setAccessibilityShield(View view, boolean z) {
        setAccessibilityShieldRecursive(view, z);
    }

    private void setAccessibilityShieldExceptOverlay(View view, boolean z) {
        if (view == this.mVideoPlayerOverlay) {
            notifyOverlayAccessibilityPreserved(view);
            return;
        }
        if (!containsOverlay(view)) {
            setAccessibilityShield(view, z);
            return;
        }
        restoreAccessibilityShieldStateIfNeeded(view);
        notifyAccessibilitySubtreeChanged(view);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt != null) {
                    setAccessibilityShieldExceptOverlay(childAt, z);
                }
            }
        }
    }

    private void setAccessibilityShieldRecursive(View view, boolean z) {
        if (view == this.mVideoPlayerOverlay) {
            notifyOverlayAccessibilityPreserved(view);
            return;
        }
        applyAccessibilityShield(view, z, 4);
        notifyAccessibilitySubtreeChanged(view);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt != null && childAt != this.mVideoPlayerOverlay) {
                    setAccessibilityShieldRecursive(childAt, z);
                }
            }
        }
    }

    private void setBackgroundPlaybackWebView(EWebView eWebView) {
        if (this.mReleased) {
            eWebView = null;
        }
        EWebView eWebView2 = this.mBackgroundPlaybackWebView;
        if (eWebView2 != eWebView) {
            this.mBackgroundPlaybackWebView = eWebView;
            if (eWebView != null) {
                eWebView.setBackgroundPlaybackActive(true);
            }
            if (eWebView2 != null) {
                eWebView2.setBackgroundPlaybackActive(false);
            }
            View customView = this.mHost.getCustomView();
            if (customView == null || !(customView.getParent() instanceof View)) {
                return;
            }
            View view = (View) customView.getParent();
            view.dispatchWindowVisibilityChanged(view.getWindowVisibility());
        }
    }

    private void setImportantForAccessibilityRecursive(View view, int i2) {
        view.setImportantForAccessibility(i2);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt != null && childAt != this.mVideoPlayerOverlay) {
                    setImportantForAccessibilityRecursive(childAt, i2);
                }
            }
        }
    }

    private void setPipResizeEventGate(LightningView lightningView, boolean z, String str) {
        if (lightningView != null) {
            evaluateMediaControl(lightningView, buildInjectedPipResizeEventGateJs(z, str), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004d A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #0 {all -> 0x005c, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000d, B:9:0x0011, B:11:0x0015, B:13:0x001d, B:15:0x0021, B:17:0x003d, B:21:0x004d, B:31:0x0049), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean shouldMeasureFrameRate(LightningView lightningView) {
        boolean z;
        try {
            if (this.mReleased || this.mHost.getCustomView() == null || this.mIsInPipMode || this.mEnteringPipMode || this.mHost.isActivityFinishing() || this.mHostWindowModeExcludesRefresh) {
                return false;
            }
            ox0 m4567 = d43.m4567(this.mHost.getActivity2().getApplicationContext());
            String threadSafeUrl = lightningView.getThreadSafeUrl();
            m4567.getClass();
            WebsiteSettingsInfo m4679 = d43.m4679(threadSafeUrl, true);
            if (m4679 != null) {
                int matchVideoRefreshRate = m4679.getMatchVideoRefreshRate();
                if (matchVideoRefreshRate == 1) {
                    z = true;
                } else if (matchVideoRefreshRate == 0) {
                    z = false;
                }
                if (z) {
                    return false;
                }
                return this.mVideoRefreshRate.canRequest(this.mHost.getWindow());
            }
            z = m4567.f10943;
            if (z) {
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    private void startBackgroundPlaybackForContinuedMedia() {
        initMediaSession();
        updatePlaybackState(true);
        startBackgroundPlaybackService();
    }

    private void startProgressWatchdog() {
        this.mHandler.removeCallbacks(this.mProgressWatchdog);
        this.mHandler.postDelayed(this.mProgressWatchdog, PROGRESS_WATCHDOG_INTERVAL_MS);
    }

    private void stopProgressWatchdog() {
        this.mHandler.removeCallbacks(this.mProgressWatchdog);
    }

    private void syncMediaActionReceiverRegistration() {
        if (this.mIsInPipMode || this.mBackgroundPlaybackServiceActive) {
            registerMediaActionReceiver();
        } else {
            unregisterMediaActionReceiver();
        }
    }

    private String unquoteJavascriptString(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String trim = str.trim();
        return (trim.startsWith("\"") && trim.endsWith("\"") && trim.length() >= 2) ? trim.substring(1, trim.length() - 1).replace("\\\"", "\"").replace("\\\\", "\\") : trim;
    }

    private void unregisterMediaActionReceiver() {
        if (this.mMediaActionReceiver != null) {
            try {
                this.mHost.getActivity2().unregisterReceiver(this.mMediaActionReceiver);
            } catch (Exception unused) {
            }
            this.mMediaActionReceiver = null;
        }
    }

    private boolean updateCachedMediaDimensions(LightningView lightningView, int i2, int i3) {
        TabMediaState mediaStateForDimensionUpdate = getMediaStateForDimensionUpdate(lightningView);
        if (i2 <= 0 || i3 <= 0) {
            return clearCachedMediaDimensions(mediaStateForDimensionUpdate);
        }
        if (mediaStateForDimensionUpdate.lastMediaWidth == i2 && mediaStateForDimensionUpdate.lastMediaHeight == i3) {
            return false;
        }
        mediaStateForDimensionUpdate.lastMediaWidth = i2;
        mediaStateForDimensionUpdate.lastMediaHeight = i3;
        return true;
    }

    private void updateMediaSessionMetadata(String str, String str2, long j) {
        if (this.mMediaSession != null) {
            Activity activity2 = this.mHost.getActivity2();
            try {
                MediaMetadata.Builder putString = new MediaMetadata.Builder().putString(MediaMetadataCompat.METADATA_KEY_TITLE, str != null ? str : activity2.getString(com.turbr00t.idm.R.string.app_name));
                if (str == null) {
                    str = activity2.getString(com.turbr00t.idm.R.string.app_name);
                }
                MediaMetadata.Builder putString2 = putString.putString(MediaMetadataCompat.METADATA_KEY_DISPLAY_TITLE, str).putString(MediaMetadataCompat.METADATA_KEY_ARTIST, str2 != null ? str2 : "");
                if (str2 == null) {
                    str2 = "";
                }
                MediaMetadata.Builder putString3 = putString2.putString(MediaMetadataCompat.METADATA_KEY_DISPLAY_SUBTITLE, str2);
                if (j > 0) {
                    putString3.putLong(MediaMetadataCompat.METADATA_KEY_DURATION, j);
                }
                this.mMediaSession.setMetadata(putString3.build());
                this.mPublishedMediaDurationMs = Math.max(0L, j);
            } catch (Exception unused) {
            }
        }
    }

    private void updateMediaState(boolean z) {
        boolean z2 = !z;
        this.mActive.isMediaPlaying = z2;
        updatePlaybackState(z2);
        updatePipParams();
    }

    private void updatePlaybackState(boolean z) {
        updatePlaybackStateWithPosition(z, false, this.mActive.lastMediaPositionMs);
    }

    private void updatePlaybackStateWithPosition(boolean z, boolean z2, long j) {
        float f;
        if (this.mMediaSession != null) {
            if (j <= 0) {
                j = -1;
            }
            if (z) {
                try {
                    f = this.mActive.lastMediaPlaybackRate;
                } catch (Exception unused) {
                    return;
                }
            } else {
                f = 0.0f;
            }
            this.mMediaSession.setPlaybackState(new PlaybackState.Builder().setState(z2 ? 1 : z ? 3 : 2, j, f).setActions(buildMediaPlaybackActions()).addCustomAction(ACTION_MEDIA_CLOSE, this.mHost.getActivity2().getString(com.turbr00t.idm.R.string.close), com.turbr00t.idm.R.drawable.ic_action_ic_close).build());
        }
    }

    private void updateVideoRefreshRate(double d, double d2) {
        try {
            LightningView currentTab = this.mHost.getCurrentTab();
            boolean z = currentTab != null && shouldMeasureFrameRate(currentTab);
            if (currentTab != null && currentTab == this.mProgressListenerTab && z != this.mProgressListenerMeasures) {
                removeProgressListener(currentTab);
                attachProgressListener(currentTab);
                d = 0.0d;
            }
            double d3 = d;
            VideoRefreshRateRequest videoRefreshRateRequest = this.mVideoRefreshRate;
            if (!z) {
                videoRefreshRateRequest.clear();
                return;
            }
            Window window = this.mHost.getWindow();
            if (Double.isNaN(d2)) {
                d2 = 1.0d;
            }
            videoRefreshRateRequest.update(window, d3, d2);
        } catch (Throwable th) {
            this.mVideoRefreshRate.fail(th);
        }
    }

    /* renamed from: waitForPipActivationReadyAndRequest, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$waitForPipActivationReadyAndRequest$26(MediaRequest mediaRequest, String str, long j, String str2) {
        evaluateMediaRequest(mediaRequest, buildInjectedPipActivationReadyStateJs(), new l0(0, j, mediaRequest, this, str, str2));
    }

    private String wrapMediaCallJs(String str) {
        return f30.m5288("(function() {", str, "})();");
    }

    /* renamed from: ۦۗ۟ */
    public static /* synthetic */ void m633(MediaController mediaController, LightningView lightningView, EWebView eWebView) {
        mediaController.lambda$onPageFinished$21(lightningView, eWebView);
    }

    public boolean consumeLockedOverlayBackPress() {
        VideoPlayerOverlay videoPlayerOverlay = this.mVideoPlayerOverlay;
        return videoPlayerOverlay != null && videoPlayerOverlay.consumeLockedBackPress();
    }

    public void createOverlay(Activity activity, View view) {
        cancelPendingOverlaySetup();
        if (isPipRequested()) {
            return;
        }
        LightningView currentTab = this.mHost.getCurrentTab();
        EWebView webView = currentTab != null ? currentTab.getWebView() : null;
        View customView = this.mHost.getCustomView();
        final int orientationClass = (UISettings.getInstance(activity.getApplicationContext()).isRotationHandled(currentTab != null ? currentTab.getThreadSafeUrl() : null) || activity.isInMultiWindowMode()) ? 0 : getOrientationClass(activity.getRequestedOrientation());
        dj1 dj1Var = new dj1(this, activity, view, currentTab, webView, customView);
        final j3 j3Var = new j3(view, orientationClass, dj1Var, 9);
        this.mOverlaySetupContainer = view;
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: i.gj1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                MediaController.this.lambda$createOverlay$4(orientationClass, j3Var, view2, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        };
        this.mOverlaySetupListener = onLayoutChangeListener;
        view.addOnLayoutChangeListener(onLayoutChangeListener);
        if (!view.isLayoutRequested() && isOverlayContainerSettled(view, orientationClass)) {
            this.mHandler.postAtTime(j3Var, this.mOverlaySetupToken, SystemClock.uptimeMillis());
        }
        this.mHandler.postAtTime(dj1Var, this.mOverlaySetupToken, SystemClock.uptimeMillis() + OVERLAY_SETUP_DEADLINE_MS);
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public boolean dispatchForwardedTouchEvent(MotionEvent motionEvent) {
        View findForwardedTouchTarget;
        View customView = this.mHost.getCustomView();
        if (customView == null || customView.getVisibility() != 0) {
            return false;
        }
        return dispatchForwardedTouchToTarget(customView, motionEvent, "targetRoot") || !((findForwardedTouchTarget = findForwardedTouchTarget(customView, motionEvent.getRawX(), motionEvent.getRawY())) == null || findForwardedTouchTarget == customView || !dispatchForwardedTouchToTarget(findForwardedTouchTarget, motionEvent, "target"));
    }

    public void ensureMediaJsInitialized(final LightningView lightningView, Runnable runnable) {
        if (this.mReleased) {
            return;
        }
        final int i2 = this.mAsyncMediaGeneration;
        final EWebView webView = lightningView != null ? lightningView.getWebView() : null;
        final se seVar = new se(this, i2, lightningView, webView, runnable, 2);
        if (webView != null) {
            try {
                final String m8955 = rz0.m8955(this.mHost.getActivity2(), "idm_video_player.js");
                if (m8955 != null && !m8955.isEmpty()) {
                    try {
                        ValueCallback<String> valueCallback = new ValueCallback() { // from class: i.ej1
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(Object obj) {
                                MediaController.this.lambda$ensureMediaJsInitialized$23(seVar, i2, lightningView, webView, m8955, (String) obj);
                            }
                        };
                        seVar = seVar;
                        webView.evaluateJavascript(MEDIA_JS_INITIALIZED_CHECK, valueCallback);
                        return;
                    } catch (Exception unused) {
                        seVar = seVar;
                    }
                }
            } catch (Exception unused2) {
            }
        }
        seVar.run();
    }

    public boolean enterBackgroundPlayMode(LightningView lightningView, boolean z) {
        return enterBackgroundPlayMode(lightningView, z, false);
    }

    public void enterPipMode(LightningView lightningView) {
        if (d43.m4286(lightningView != null ? lightningView.getThreadSafeUrl() : null)) {
            d43.m4315(this.mHost.getActivity2(), this.mHost.getActivity2().getString(com.turbr00t.idm.R.string.youtube_request_not_allowed), 1);
            return;
        }
        stopBackgroundPlaybackService();
        MediaRequest beginMediaRequest = beginMediaRequest(lightningView);
        if (beginMediaRequest != null) {
            ensureMediaJsInitialized(lightningView, new v(this, beginMediaRequest, lightningView, 3));
        }
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        try {
            LightningView currentTab = this.mHost.getCurrentTab();
            if (currentTab != null && currentTab.getWebView() != null) {
                currentTab.getWebView().evaluateJavascript(str, valueCallback);
            } else if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
        } catch (Exception unused) {
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
        }
    }

    public void forceVideoFullscreenFromShortcut(LightningView lightningView) {
        MediaRequest beginMediaRequest = beginMediaRequest(lightningView);
        if (beginMediaRequest != null) {
            ensureMediaJsInitialized(lightningView, new t(3, this, beginMediaRequest));
        }
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public LightningView getLightningView() {
        return this.mHost.getCurrentTab();
    }

    public VideoPlayerOverlay getOverlay() {
        return this.mVideoPlayerOverlay;
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public RemoteFile getProbableUrlForObjectUrl(LightningView lightningView, String str) {
        if (lightningView == null) {
            lightningView = this.mHost.getCurrentTab();
        }
        if (lightningView != null) {
            return this.mHost.getProbableUrlForObjectUrl(lightningView, str);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0032, code lost:
    
        if (r3.mActive.isMediaPlaying != false) goto L48;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x001e. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMediaTransportKey(LightningView lightningView, int i2, KeyEvent keyEvent) {
        if (!isMediaTransportKey(i2)) {
            return false;
        }
        if (keyEvent == null || (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() <= 0)) {
            if (i2 != 126) {
                if (i2 != 127) {
                    switch (i2) {
                        case 85:
                            break;
                        case 86:
                            handleMediaClose(lightningView);
                            break;
                        case 87:
                            handleMediaNext(lightningView);
                            break;
                        case 88:
                            handleMediaPrevious(lightningView);
                            break;
                        default:
                            return false;
                    }
                }
                handleMediaPause(lightningView);
            }
            handleMediaPlay(lightningView);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040 A[Catch: Exception -> 0x004d, TRY_LEAVE, TryCatch #0 {Exception -> 0x004d, blocks: (B:3:0x0001, B:5:0x0011, B:6:0x0017, B:8:0x0021, B:10:0x002a, B:12:0x0030, B:16:0x0040, B:25:0x003c, B:26:0x0028), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isMediaMonitoringEnabled(LightningView lightningView) {
        int i2;
        boolean z;
        try {
            ox0 m4567 = d43.m4567(this.mHost.getActivity2().getApplicationContext());
            String threadSafeUrl = lightningView != null ? lightningView.getThreadSafeUrl() : null;
            m4567.getClass();
            WebsiteSettingsInfo m4679 = d43.m4679(threadSafeUrl, true);
            if (m4679 == null || (i2 = m4679.getMediaPlaybackOnMinimize()) == -1) {
                i2 = m4567.f10941;
            }
            WebsiteSettingsInfo m46792 = d43.m4679(threadSafeUrl, true);
            if (m46792 != null) {
                int mediaPlaybackOnScreenLock = m46792.getMediaPlaybackOnScreenLock();
                if (mediaPlaybackOnScreenLock == 1) {
                    z = true;
                } else if (mediaPlaybackOnScreenLock == 0) {
                    z = false;
                }
                if (!z) {
                    if (!d43.m4272(i2, 1, 2, 3)) {
                        return false;
                    }
                }
                return true;
            }
            z = m4567.f10942;
            if (!z) {
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean isMediaTransportKey(int i2) {
        return i2 == 126 || i2 == 127 || i2 == 85 || i2 == 87 || i2 == 88 || i2 == 86;
    }

    public boolean isOverlayRotationRequested() {
        return this.mOverlayRotationRequested.get();
    }

    public boolean isPipRequested() {
        return this.mIsInPipMode || this.mEnteringPipMode || this.mPipRestore != PipRestore.NONE || this.mPendingPipMode;
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public void minimizeApp() {
        minimizeAppWithFullscreenExitGuard("overlay-minimize");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0087 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:3:0x0001, B:5:0x0006, B:7:0x000a, B:9:0x000e, B:11:0x0012, B:13:0x001a, B:15:0x0022, B:17:0x0028, B:19:0x002c, B:21:0x0034, B:23:0x004a, B:26:0x0052, B:28:0x005c, B:30:0x0077, B:34:0x0087, B:39:0x0083, B:40:0x0093, B:50:0x0097), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onActivityPause() {
        boolean z;
        try {
            if (this.mIsInPipMode || this.mEnteringPipMode) {
                stopBackgroundPlaybackService();
            } else if (!this.mBackgroundPlaybackServiceActive) {
                if (this.mReleased || !rz0.f13230.get() || this.mHost.isActivityFinishing() || !this.mActive.isMediaPlaying || this.mPendingPipMode || this.mHost.isInPictureInPictureMode()) {
                    return false;
                }
                LightningView currentTab = this.mHost.getCurrentTab();
                PowerManager powerManager = (PowerManager) this.mHost.getActivity2().getSystemService("power");
                if (powerManager != null && !powerManager.isInteractive() && currentTab != null && !d43.m4286(currentTab.getThreadSafeUrl())) {
                    ox0 m4567 = d43.m4567(this.mHost.getActivity2().getApplicationContext());
                    String threadSafeUrl = currentTab.getThreadSafeUrl();
                    m4567.getClass();
                    WebsiteSettingsInfo m4679 = d43.m4679(threadSafeUrl, true);
                    if (m4679 != null) {
                        int mediaPlaybackOnScreenLock = m4679.getMediaPlaybackOnScreenLock();
                        if (mediaPlaybackOnScreenLock == 1) {
                            z = true;
                        } else if (mediaPlaybackOnScreenLock == 0) {
                            z = false;
                        }
                        if (z) {
                            initMediaSession();
                            updatePlaybackState(true);
                            startBackgroundPlaybackService();
                            return this.mBackgroundPlaybackServiceActive;
                        }
                    }
                    z = m4567.f10942;
                    if (z) {
                    }
                }
                pauseMediaLeftWithoutBackgroundService(currentTab);
                return false;
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public void onActivityResume() {
        this.mEnteringPipMode = false;
        stopBackgroundPlaybackService();
        releaseMediaSession();
        if (this.mIsInPipMode) {
            return;
        }
        LightningView lightningView = this.mPipTab;
        if (lightningView == null) {
            lightningView = this.mHost.getCurrentTab();
        }
        setPipResizeEventGate(lightningView, false, "activity-resume");
        restoreUiAfterPipExit("onResume");
    }

    public void onConfigurationChanged() {
        if (this.mHost.getCustomView() == null && this.mHost.getActivity2().getResources().getConfiguration().orientation == 2) {
            this.mLastNonFullscreenLandscapeConfigAt = SystemClock.uptimeMillis();
        }
        VideoPlayerOverlay videoPlayerOverlay = this.mVideoPlayerOverlay;
        if (videoPlayerOverlay != null) {
            videoPlayerOverlay.onHostConfigurationChanged();
            markOverlayFullscreenExitGuardTransitionObserved("configuration-settled");
        }
    }

    public void onCurrentTabChanged(LightningView lightningView, LightningView lightningView2) {
        if (lightningView != lightningView2) {
            restoreDeferredOverlayPlayback();
            invalidateAsyncMediaCallbacks();
            if (this.mBackgroundPlaybackServiceActive && !this.mIsInPipMode && !this.mEnteringPipMode) {
                setBackgroundPlaybackWebView(lightningView2 != null ? lightningView2.getWebView() : null);
            }
            if (lightningView2 != null) {
                this.mActive = getOrCreateTabState(lightningView2.getId());
            }
            boolean z = this.mProgressListenerTab != null && this.mProgressListenerTab == lightningView2;
            if (this.mProgressListenerTab != null && this.mProgressListenerTab == lightningView) {
                removeProgressListener(lightningView);
            }
            if (lightningView2 == null || lightningView2.getPageLoadedTime() <= 0) {
                return;
            }
            if (isMediaMonitoringEnabled(lightningView2) || z) {
                ensureMediaJsInitialized(lightningView2, new i91(this, lightningView2, lightningView2.getWebView(), z));
            }
        }
    }

    public boolean onHideCustomViewMedia() {
        invalidateAsyncMediaCallbacks();
        restoreAllAccessibilityShieldStates();
        clearOverlayRotationRequested("hide-custom-view");
        releaseVideoPlayerOverlay();
        this.mVideoRefreshRate.clear();
        LightningView lightningView = this.mProgressListenerTab;
        if (lightningView != null && !isPipRequested() && !this.mBackgroundPlaybackServiceActive && !isMediaMonitoringEnabled(lightningView)) {
            removeProgressListener(lightningView);
        }
        boolean z = this.mPipRestore == PipRestore.RESTORING;
        resetPipPendingState();
        updatePipParams();
        if (z) {
            return true;
        }
        if (this.mBackgroundPlaybackServiceActive) {
            boolean z2 = this.mResumeBackgroundPlaybackAfterFullscreenExit;
            this.mResumeBackgroundPlaybackAfterFullscreenExit = false;
            if (z2) {
                handleMediaPlay(this.mHost.getCurrentTab());
            }
        } else {
            releaseMediaSession();
            stopBackgroundPlaybackService();
        }
        return false;
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public void onMediaNext(LightningView lightningView) {
        handleMediaNext(lightningView);
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public void onMediaPause(LightningView lightningView) {
        handleMediaPause(lightningView);
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public void onMediaPlay(LightningView lightningView) {
        handleMediaPlay(lightningView);
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public void onMediaPrevious(LightningView lightningView) {
        handleMediaPrevious(lightningView);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMediaProgressFromJs(int i2, double d, double d2, boolean z, boolean z2, String str, String str2, String str3, Boolean bool, double d3, int i3, int i4, boolean z3, int i5, boolean z4, double d4, double d5, double d6, double d7) {
        boolean z5;
        String str4;
        String str5;
        double d8;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        if (i2 == this.mActive.progressListenerToken) {
            this.mActive.mediaDetected = true;
            this.mActive.lastUpdated = SystemClock.elapsedRealtime();
            VideoPlayerOverlay videoPlayerOverlay = this.mVideoPlayerOverlay;
            if (videoPlayerOverlay != null) {
                z5 = z2;
                str4 = str;
                str5 = str2;
                d8 = d3;
                z6 = true;
                videoPlayerOverlay.onProgressUpdate(d, d2, z, z5, str4, str5, str3, bool, d8, z3, i5, z4, d4, d5, d6);
            } else {
                z5 = z2;
                str4 = str;
                str5 = str2;
                d8 = d3;
                z6 = true;
            }
            long j = (long) (d * 1000.0d);
            long j2 = (long) (1000.0d * d2);
            if (j2 > 0) {
                long j3 = this.mPublishedMediaDurationMs;
                if (j3 <= 0 || Math.abs(j2 - j3) >= OVERLAY_SETUP_DEADLINE_MS) {
                    z7 = z6;
                    this.mActive.lastMediaPositionMs = j;
                    this.mActive.lastMediaDurationMs = j2;
                    if (d8 >= -3.4028234663852886E38d && d8 <= 3.4028234663852886E38d) {
                        this.mActive.lastMediaPlaybackRate = (float) d8;
                    }
                    boolean updateCachedMediaDimensions = updateCachedMediaDimensions(null, i3, i4);
                    boolean z10 = (z || z5) ? false : z6;
                    z8 = z10 == this.mActive.isMediaPlaying ? z6 : false;
                    updatePlaybackStateWithPosition(z10, z5, j);
                    z9 = (str5 != null || str5.equals(this.mActive.lastMediaTitle)) ? false : z6;
                    if (str4 != null || str4.equals(this.mActive.lastMediaUrl)) {
                        z6 = false;
                    }
                    LightningView currentPipTab = getCurrentPipTab();
                    if (!z9 || z6 || z7) {
                        if (str5 != null) {
                            this.mActive.lastMediaTitle = str5;
                        }
                        if (str4 != null) {
                            this.mActive.lastMediaUrl = str4;
                        }
                        updateMediaSessionMetadata(this.mActive.lastMediaTitle, this.mActive.lastMediaUrl, j2);
                    }
                    this.mActive.isMediaPlaying = z10;
                    if (!z9 || z6 || z8) {
                        refreshBackgroundPlaybackNotificationIfNeeded(currentPipTab);
                    }
                    if ((!z8 || updateCachedMediaDimensions) && this.mIsInPipMode) {
                        updatePipParams();
                    }
                    updateVideoRefreshRate(d7, d8);
                }
            }
            z7 = false;
            this.mActive.lastMediaPositionMs = j;
            this.mActive.lastMediaDurationMs = j2;
            if (d8 >= -3.4028234663852886E38d) {
                this.mActive.lastMediaPlaybackRate = (float) d8;
            }
            boolean updateCachedMediaDimensions2 = updateCachedMediaDimensions(null, i3, i4);
            if (z) {
            }
            if (z10 == this.mActive.isMediaPlaying) {
            }
            updatePlaybackStateWithPosition(z10, z5, j);
            if (str5 != null) {
            }
            if (str4 != null) {
            }
            z6 = false;
            LightningView currentPipTab2 = getCurrentPipTab();
            if (!z9) {
            }
            if (str5 != null) {
            }
            if (str4 != null) {
            }
            updateMediaSessionMetadata(this.mActive.lastMediaTitle, this.mActive.lastMediaUrl, j2);
            this.mActive.isMediaPlaying = z10;
            if (!z9) {
            }
            refreshBackgroundPlaybackNotificationIfNeeded(currentPipTab2);
            if (!z8) {
            }
            updatePipParams();
            updateVideoRefreshRate(d7, d8);
        }
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public void onOverlayBackPressed() {
        if (consumeLockedOverlayBackPress()) {
            return;
        }
        this.mHost.onHideCustomView();
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public boolean onOverlayBackgroundPlayRequested(LightningView lightningView, boolean z) {
        return enterBackgroundPlayMode(lightningView, z, !z);
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public boolean onOverlayPipRequested(LightningView lightningView) {
        resetPipPendingState();
        enterPipModeNow(lightningView, "overlay", true);
        return this.mIsInPipMode || this.mEnteringPipMode;
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public void onOverlayRotationRequested() {
        armOverlayFullscreenExitGuard("overlay-rotation");
    }

    public void onPageFinished(LightningView lightningView, String str) {
        if (lightningView != null && lightningView == this.mHost.getCurrentTab() && isMediaMonitoringEnabled(lightningView)) {
            ensureMediaJsInitialized(lightningView, new z81(this, lightningView, lightningView.getWebView()));
        }
    }

    public void onPageStarted(LightningView lightningView) {
        if (lightningView != null) {
            if (lightningView == getCurrentPipTab() && (this.mIsInPipMode || this.mEnteringPipMode || this.mBackgroundPlaybackServiceActive)) {
                setBackgroundPlaybackWebView(lightningView.getWebView());
            }
            if (lightningView == this.mHost.getCurrentTab()) {
                invalidateAsyncMediaCallbacks();
            }
            TabMediaState pageStartedMediaState = getPageStartedMediaState(lightningView);
            if (pageStartedMediaState != null) {
                pageStartedMediaState.lastMediaPlaybackRate = 1.0f;
            }
            boolean z = pageStartedMediaState != null && clearCachedMediaDimensions(pageStartedMediaState);
            if (lightningView == this.mHost.getCurrentTab()) {
                this.mActive.isMediaPlaying = false;
                this.mActive.isAudio = false;
                this.mActive.mediaDetected = false;
                this.mActive.lastUpdated = 0L;
                removeProgressListener(lightningView);
                removeProgressListener(this.mProgressListenerTab);
                if (this.mBackgroundPlaybackServiceActive) {
                    this.mActive.lastMediaTitle = "";
                    this.mActive.lastMediaUrl = "";
                }
                if (!z || !this.mIsInPipMode) {
                    return;
                }
            } else if (!z || !this.mIsInPipMode || !isPipTab(lightningView)) {
                return;
            }
            updatePipParams();
        }
    }

    public void onPictureInPictureModeChanged(boolean z) {
        boolean z2 = this.mIsInPipMode;
        boolean z3 = z && this.mMinimizeAfterManualPipEntry;
        this.mMinimizeAfterManualPipEntry = false;
        this.mEnteringPipMode = false;
        this.mIsInPipMode = z;
        if (z) {
            this.mPendingPipMode = false;
            this.mNeedsPipUiRestore = true;
            markOverlayFullscreenExitGuardTransitionObserved("pip-mode-settled");
            this.mHost.setDrawerLocked(true);
            stopBackgroundPlaybackService();
            this.mVideoRefreshRate.clear();
            VideoPlayerOverlay videoPlayerOverlay = this.mVideoPlayerOverlay;
            if (videoPlayerOverlay != null) {
                videoPlayerOverlay.onEnterPip();
            }
            if (z3) {
                this.mHost.minimizeApp();
            }
        } else {
            if (z2) {
                cancelMediaRequest();
            }
            removePipTransitionOverlay();
            this.mHost.setDrawerLocked(false);
            LightningView lightningView = this.mPipTab;
            if (lightningView == null) {
                lightningView = this.mHost.getCurrentTab();
            }
            setPipResizeEventGate(lightningView, false, "pip-exit");
            if (!this.mBackgroundPlaybackServiceActive) {
                setBackgroundPlaybackWebView(null);
            }
            syncMediaActionReceiverRegistration();
            VideoPlayerOverlay videoPlayerOverlay2 = this.mVideoPlayerOverlay;
            if (videoPlayerOverlay2 != null) {
                if (videoPlayerOverlay2.wasFullscreenBeforePip() && this.mHost.getCustomView() != null && this.mPipRestore != PipRestore.PENDING) {
                    this.mHost.setFullscreen(true, true);
                }
                this.mVideoPlayerOverlay.onExitPip();
            }
            if (this.mPipRestore != PipRestore.PENDING && this.mRequestedOrientationBeforePip != Integer.MIN_VALUE && this.mHost.getCustomView() != null) {
                this.mHost.getActivity2().setRequestedOrientation(this.mRequestedOrientationBeforePip);
            }
            this.mRequestedOrientationBeforePip = Integer.MIN_VALUE;
            if (z2 && !this.mHost.isActivityFinishing()) {
                this.mHandler.post(new fj1(this, 0));
            }
            if (z2) {
                createMissingOverlayAfterPipExit();
            }
        }
        restoreDeferredOverlayPlaybackIfUnused();
        onWindowModeChanged();
    }

    public void onRendererWebViewGone(WebView webView) {
        MediaRequest mediaRequest = this.mMediaRequest;
        if (mediaRequest != null && mediaRequest.webView == webView) {
            cancelMediaRequest();
        }
        if (this.mBackgroundPlaybackWebView == webView) {
            this.mBackgroundPlaybackWebView = null;
        }
        if (this.mDeferredOverlayPlaybackWebView == webView) {
            clearDeferredOverlayPlaybackOwner();
        }
        Iterator<View> it = this.mAccessibilityShieldStates.keySet().iterator();
        while (it.hasNext()) {
            if (isRendererSubtreeView(it.next(), webView)) {
                it.remove();
            }
        }
    }

    public void onShowCustomViewComplete(boolean z) {
        removePipTransitionOverlay();
        updatePipParams();
        if (this.mPendingPipMode && !this.mIsInPipMode) {
            enterPendingPipMode(this.mHost.getCurrentTab(), "onShowCustomView");
        }
        refreshHostWindowMode();
        updateVideoRefreshRate(0.0d, 1.0d);
        LightningView currentTab = this.mHost.getCurrentTab();
        if (z || currentTab == null || this.mProgressListenerTab == currentTab || !shouldMeasureFrameRate(currentTab)) {
            return;
        }
        ensureMediaJsInitialized(currentTab, new xd(this, currentTab, currentTab.getWebView(), this.mHost.getCustomView(), 23));
    }

    public void onTabRemoved(LightningView lightningView) {
        if (this.mDeferredOverlayPlaybackTab == lightningView) {
            restoreDeferredOverlayPlayback();
        }
        MediaRequest mediaRequest = this.mMediaRequest;
        if (mediaRequest != null && mediaRequest.tab == lightningView) {
            cancelMediaRequest();
        }
        EWebView eWebView = this.mBackgroundPlaybackWebView;
        if (eWebView != null && eWebView == lightningView.getWebView()) {
            setBackgroundPlaybackWebView(null);
        }
        if (lightningView == this.mHost.getCurrentTab() || lightningView == this.mProgressListenerTab || lightningView == this.mPipTab) {
            invalidateAsyncMediaCallbacks();
        }
        removeProgressListener(lightningView);
        if (this.mPipTab == lightningView) {
            resetPipPendingState();
        }
        this.mTabMediaStates.remove(lightningView.getId());
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007a, code lost:
    
        if (3 == r1) goto L87;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onUserLeaveHint() {
        int i2;
        String str;
        if (this.mIsInPipMode || this.mEnteringPipMode || this.mPendingPipMode || this.mBackgroundPlaybackServiceActive || this.mHost.isInPictureInPictureMode()) {
            return;
        }
        LightningView currentTab = this.mHost.getCurrentTab();
        if (!this.mActive.isMediaPlaying || currentTab == null) {
            return;
        }
        String threadSafeUrl = currentTab.getThreadSafeUrl();
        if (d43.m4286(threadSafeUrl)) {
            return;
        }
        ox0 m4567 = d43.m4567(this.mHost.getActivity2().getApplicationContext());
        m4567.getClass();
        WebsiteSettingsInfo m4679 = d43.m4679(threadSafeUrl, true);
        if (m4679 == null || (i2 = m4679.getMediaPlaybackOnMinimize()) == -1) {
            i2 = m4567.f10941;
        }
        if (this.mHost.getCustomView() != null) {
            armOverlayFullscreenExitGuard("user-leave-hint");
        }
        if (1 == i2) {
            if (!this.mActive.isAudio) {
                str = "onUserLeaveHint";
                enterPipModeNow(currentTab, str, false);
                return;
            }
            startBackgroundPlaybackForContinuedMedia();
            return;
        }
        if (2 == i2) {
            if (!this.mActive.isAudio) {
                str = "onUserLeaveHint-pipvbga";
                enterPipModeNow(currentTab, str, false);
                return;
            }
        }
        initMediaSession();
        updatePlaybackState(true);
        startBackgroundPlaybackService();
    }

    public void onWindowModeChanged() {
        refreshHostWindowMode();
        updateVideoRefreshRate(0.0d, 1.0d);
    }

    public void release() {
        if (this.mReleased) {
            return;
        }
        this.mReleased = true;
        setBackgroundPlaybackWebView(null);
        this.mMinimizeAfterManualPipEntry = false;
        invalidateAsyncMediaCallbacks();
        this.mHandler.removeCallbacksAndMessages(null);
        restoreAllAccessibilityShieldStates();
        clearOverlayRotationRequested("release");
        stopProgressWatchdog();
        removeProgressListener(this.mProgressListenerTab);
        releaseVideoPlayerOverlay();
        this.mVideoRefreshRate.clear();
        releaseMediaSession();
        stopBackgroundPlaybackService();
        unregisterMediaActionReceiver();
        removePipTransitionOverlay();
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public String resolveMediaUrl(LightningView lightningView, String str) {
        if (TextUtils.isEmpty(str) || !d43.m4238("blob:", str)) {
            return str;
        }
        if (lightningView == null) {
            lightningView = this.mHost.getCurrentTab();
        }
        if (lightningView == null) {
            return str;
        }
        RemoteFile probableUrlForObjectUrl = this.mHost.getProbableUrlForObjectUrl(lightningView, str);
        String url = probableUrlForObjectUrl != null ? probableUrlForObjectUrl.getUrl(false) : null;
        return !TextUtils.isEmpty(url) ? url : str;
    }

    public void setMediaPlaying(LightningView lightningView, boolean z, boolean z2) {
        TabMediaState orCreateTabState = getOrCreateTabState(lightningView.getId());
        orCreateTabState.isMediaPlaying = z;
        orCreateTabState.isAudio = z2;
        if (this.mHost.getCurrentTab() == lightningView) {
            this.mActive = orCreateTabState;
            updatePlaybackState(z);
            updatePipParams();
            refreshBackgroundPlaybackNotificationIfNeeded(lightningView);
            if (z && this.mProgressListenerTab == null) {
                if (this.mVideoPlayerOverlay != null || this.mIsInPipMode || this.mBackgroundPlaybackServiceActive) {
                    attachProgressListener(lightningView);
                }
            }
        }
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public void setUnderlyingFullscreenContentAccessible(boolean z) {
        VideoPlayerOverlay videoPlayerOverlay;
        View customView = this.mHost.getCustomView();
        if (customView == null) {
            if (z) {
                restoreAllAccessibilityShieldStates();
                return;
            }
            return;
        }
        if (customView.getVisibility() != 0) {
            customView.setVisibility(0);
        }
        if (z) {
            restoreAllAccessibilityShieldStates();
            notifyAccessibilitySubtreeChanged(customView);
            notifyAccessibilitySubtreeChanged(customView.getRootView());
            notifyAccessibilitySubtreeChanged(customView.getParent() instanceof View ? (View) customView.getParent() : null);
            return;
        }
        View view = customView.getParent() instanceof View ? (View) customView.getParent() : null;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt != null) {
                    setAccessibilityShieldExceptOverlay(childAt, z);
                }
            }
        } else {
            setAccessibilityShieldExceptOverlay(customView, z);
        }
        LightningView currentTab = this.mHost.getCurrentTab();
        if (currentTab != null && currentTab.getWebView() != null) {
            setAccessibilityShield(currentTab.getWebView(), z);
        }
        if (z || (videoPlayerOverlay = this.mVideoPlayerOverlay) == null) {
            return;
        }
        notifyOverlayAccessibilityPreserved(videoPlayerOverlay);
        this.mVideoPlayerOverlay.requestFocus();
        this.mVideoPlayerOverlay.sendAccessibilityEvent(32);
        notifyAccessibilitySubtreeChanged(customView);
        if (view != null) {
            notifyAccessibilitySubtreeChanged(view);
        }
        notifyAccessibilitySubtreeChanged(customView.getRootView());
    }

    public boolean shouldSkipConfigChange() {
        return this.mIsInPipMode || this.mEnteringPipMode;
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public boolean shouldSkipInitialPortraitRotation() {
        if (this.mLastNonFullscreenLandscapeConfigAt <= 0) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis() - this.mLastNonFullscreenLandscapeConfigAt;
        if (uptimeMillis < 0 || uptimeMillis > 2500) {
            this.mLastNonFullscreenLandscapeConfigAt = 0L;
            return false;
        }
        this.mLastNonFullscreenLandscapeConfigAt = 0L;
        return true;
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public boolean showCapturedDownloadList(LightningView lightningView) {
        return this.mHost.showCapturedDownloadList(lightningView);
    }

    public void startBackgroundPlaybackService() {
        boolean z;
        EWebView webView;
        if (this.mReleased || this.mIsInPipMode || this.mEnteringPipMode) {
            return;
        }
        Activity activity2 = this.mHost.getActivity2();
        boolean z2 = this.mBackgroundPlaybackServiceActive;
        LightningView currentTab = this.mHost.getCurrentTab();
        if (!z2) {
            if (d43.m4286(currentTab != null ? currentTab.getThreadSafeUrl() : null)) {
                releaseMediaSession();
                return;
            }
        }
        boolean z3 = true;
        if (!z2) {
            this.mResumeBackgroundPlaybackAfterFullscreenExit = this.mActive.isMediaPlaying && this.mHost.getCustomView() != null;
        }
        try {
            Intent intent = new Intent(activity2, (Class<?>) MediaPlaybackService.class);
            intent.setAction(this.mActive.isMediaPlaying ? MediaPlaybackService.ACTION_START_PLAYING : MediaPlaybackService.ACTION_START_PAUSED);
            intent.putExtra("app_icon", t8.m9241(activity2));
            MediaSession mediaSession = this.mMediaSession;
            if (mediaSession != null) {
                intent.putExtra("media_session_token", mediaSession.getSessionToken());
            }
            webView = currentTab != null ? currentTab.getWebView() : null;
            String title = !this.mActive.lastMediaTitle.isEmpty() ? this.mActive.lastMediaTitle : currentTab != null ? currentTab.getTitle() : activity2.getString(com.turbr00t.idm.R.string.app_name);
            String threadSafeUrl = !this.mActive.lastMediaUrl.isEmpty() ? this.mActive.lastMediaUrl : currentTab != null ? currentTab.getThreadSafeUrl() : "";
            intent.putExtra(BookmarksWriter.TITLE, title);
            intent.putExtra("url", threadSafeUrl);
            intent.putExtra(MediaPlaybackService.EXTRA_LAUNCH_ACTIVITY_CLASS_NAME, activity2.getClass().getName());
            if (z2) {
                activity2.startService(intent);
            } else {
                ContextCompat.startForegroundService(activity2, intent);
            }
        } catch (RuntimeException unused) {
            z = false;
        }
        try {
            this.mBackgroundPlaybackServiceActive = true;
            setBackgroundPlaybackWebView(webView);
            syncMediaActionReceiverRegistration();
            if (z2 || this.mProgressListenerTab == currentTab) {
                return;
            }
            attachProgressListener(currentTab);
        } catch (RuntimeException unused2) {
            z = true;
            if (!z2 && !z) {
                z3 = false;
            }
            this.mBackgroundPlaybackServiceActive = z3;
            if (!z3) {
                this.mResumeBackgroundPlaybackAfterFullscreenExit = false;
                setBackgroundPlaybackWebView(null);
                releaseMediaSession();
            }
            syncMediaActionReceiverRegistration();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r8.mEnteringPipMode == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0060, code lost:
    
        setBackgroundPlaybackWebView(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
    
        if (r8.mEnteringPipMode == false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void stopBackgroundPlaybackService() {
        Activity activity2 = this.mHost.getActivity2();
        try {
            if (this.mBackgroundPlaybackServiceActive) {
                activity2.startService(new Intent(activity2, (Class<?>) MediaPlaybackService.class).setAction(MediaPlaybackService.ACTION_STOP));
            }
            this.mBackgroundPlaybackServiceActive = false;
            this.mResumeBackgroundPlaybackAfterFullscreenExit = false;
            if (!this.mIsInPipMode) {
            }
        } catch (Exception unused) {
            this.mBackgroundPlaybackServiceActive = false;
            this.mResumeBackgroundPlaybackAfterFullscreenExit = false;
            if (!this.mIsInPipMode) {
            }
        } catch (Throwable th) {
            this.mBackgroundPlaybackServiceActive = false;
            this.mResumeBackgroundPlaybackAfterFullscreenExit = false;
            if (!this.mIsInPipMode && !this.mEnteringPipMode) {
                setBackgroundPlaybackWebView(null);
            }
            this.mActive.lastMediaPositionMs = 0L;
            this.mActive.lastMediaDurationMs = 0L;
            this.mActive.lastMediaTitle = "";
            this.mActive.lastMediaUrl = "";
            syncMediaActionReceiverRegistration();
            restoreDeferredOverlayPlaybackIfUnused();
            throw th;
        }
        this.mActive.lastMediaPositionMs = 0L;
        this.mActive.lastMediaDurationMs = 0L;
        this.mActive.lastMediaTitle = "";
        this.mActive.lastMediaUrl = "";
        syncMediaActionReceiverRegistration();
        restoreDeferredOverlayPlaybackIfUnused();
    }

    @Override // acr.browser.lightning.activity.VideoPlayerOverlay.Callback
    public boolean triggerCapturedDownload(LightningView lightningView, RemoteFile remoteFile) {
        return this.mHost.triggerCapturedDownload(lightningView, remoteFile);
    }

    public void updatePipParams() {
        try {
            this.mHost.getActivity2().setPictureInPictureParams(buildPipParams().build());
        } catch (Exception unused) {
        }
    }
}
