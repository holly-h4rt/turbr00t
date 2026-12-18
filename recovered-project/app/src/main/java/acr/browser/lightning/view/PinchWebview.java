package acr.browser.lightning.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import i.d43;
import i.ke0;
import i.rz0;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PinchWebview extends ThemedWebView implements ScaleGestureDetector.OnScaleGestureListener {
    private final AtomicInteger currentFindPositionPreJB;
    private boolean incognito;
    private float lastY;
    private volatile boolean mPinching;
    private boolean mPointerMoved;
    private ScaleGestureDetector mScaleDetector;
    private float mTouchSlop;
    private boolean mUseLegacySwipeRefreshScrollPatch;
    private boolean programmaticScrollChange;
    private boolean scrollYIsAlwaysZero;
    private final AtomicInteger totalFindCountPreJB;
    private boolean youtube;

    public PinchWebview(Context context) {
        super(context);
        this.mPinching = false;
        this.currentFindPositionPreJB = new AtomicInteger(-1);
        this.totalFindCountPreJB = new AtomicInteger(0);
        this.scrollYIsAlwaysZero = true;
        this.programmaticScrollChange = false;
        this.mPointerMoved = false;
        this.lastY = 0.0f;
        this.youtube = false;
        init(context);
    }

    public PinchWebview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPinching = false;
        this.currentFindPositionPreJB = new AtomicInteger(-1);
        this.totalFindCountPreJB = new AtomicInteger(0);
        this.scrollYIsAlwaysZero = true;
        this.programmaticScrollChange = false;
        this.mPointerMoved = false;
        this.lastY = 0.0f;
        this.youtube = false;
        init(context);
    }

    public PinchWebview(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mPinching = false;
        this.currentFindPositionPreJB = new AtomicInteger(-1);
        this.totalFindCountPreJB = new AtomicInteger(0);
        this.scrollYIsAlwaysZero = true;
        this.programmaticScrollChange = false;
        this.mPointerMoved = false;
        this.lastY = 0.0f;
        this.youtube = false;
        init(context);
    }

    public PinchWebview(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.mPinching = false;
        this.currentFindPositionPreJB = new AtomicInteger(-1);
        this.totalFindCountPreJB = new AtomicInteger(0);
        this.scrollYIsAlwaysZero = true;
        this.programmaticScrollChange = false;
        this.mPointerMoved = false;
        this.lastY = 0.0f;
        this.youtube = false;
        init(context);
    }

    public PinchWebview(Context context, AttributeSet attributeSet, int i2, boolean z) {
        super(context, attributeSet, i2, z);
        this.mPinching = false;
        this.currentFindPositionPreJB = new AtomicInteger(-1);
        this.totalFindCountPreJB = new AtomicInteger(0);
        this.scrollYIsAlwaysZero = true;
        this.programmaticScrollChange = false;
        this.mPointerMoved = false;
        this.lastY = 0.0f;
        this.youtube = false;
        init(context);
    }

    private void init(Context context) {
        this.mScaleDetector = new ScaleGestureDetector(context, this);
        boolean m9014 = rz0.m9014("DOCUMENT_START_SCRIPT");
        this.mUseLegacySwipeRefreshScrollPatch = !m9014;
        if (m9014) {
            return;
        }
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private void resetLegacySwipeRefreshAttributes() {
        if (this.mUseLegacySwipeRefreshScrollPatch) {
            this.programmaticScrollChange = false;
            this.mPointerMoved = false;
            this.scrollYIsAlwaysZero = true;
            this.youtube = false;
        }
    }

    private void updateLegacySwipeRefreshNavigation(String str) {
        if (this.mUseLegacySwipeRefreshScrollPatch) {
            resetLegacySwipeRefreshAttributes();
            this.youtube = d43.m4286(str);
        }
    }

    public boolean canScrollUp() {
        return this.mPinching || canScrollVertically(-1) || getScrollY() > 0;
    }

    @Override // android.webkit.WebView
    public synchronized void clearMatches() {
        super.clearMatches();
    }

    public void destroy2() {
        resetLegacySwipeRefreshAttributes();
    }

    public void findInPage(String str, WebViewTextFindListener webViewTextFindListener) {
        Objects.requireNonNull(webViewTextFindListener);
        setFindListener(new ke0(webViewTextFindListener));
        findAllAsync(str);
    }

    public void findNext(boolean z, WebViewTextFindListener webViewTextFindListener) {
        super.findNext(z);
    }

    public boolean isPinching() {
        return this.mPinching;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (!d43.m4237(str)) {
            updateLegacySwipeRefreshNavigation(str);
        }
        super.loadUrl(str);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (!d43.m4237(str)) {
            updateLegacySwipeRefreshNavigation(str);
        }
        super.loadUrl(str, map);
    }

    @Override // android.webkit.WebView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (this.incognito) {
            editorInfo.imeOptions |= 16777216;
        }
        return onCreateInputConnection;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.mPinching = true;
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        if (!this.mUseLegacySwipeRefreshScrollPatch || this.programmaticScrollChange || this.youtube) {
            return;
        }
        if (i5 == 1 && i3 == 0) {
            return;
        }
        this.scrollYIsAlwaysZero = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
    
        if (r0 != 3) goto L31;
     */
    @Override // android.webkit.WebView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ScaleGestureDetector scaleGestureDetector = this.mScaleDetector;
        if (scaleGestureDetector != null) {
            scaleGestureDetector.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (this.mUseLegacySwipeRefreshScrollPatch && !this.mPointerMoved) {
                        this.mPointerMoved = this.lastY - motionEvent.getY() > this.mTouchSlop;
                    }
                }
            }
            this.mPinching = false;
        } else if (this.mUseLegacySwipeRefreshScrollPatch) {
            this.lastY = motionEvent.getY();
            if (this.mPointerMoved && this.scrollYIsAlwaysZero && getScrollY() <= 0) {
                this.programmaticScrollChange = true;
                scrollTo(0, 1);
                this.programmaticScrollChange = false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView
    public void postUrl(String str, byte[] bArr) {
        if (!d43.m4237(str)) {
            updateLegacySwipeRefreshNavigation(str);
        }
        super.postUrl(str, bArr);
    }

    @Override // android.webkit.WebView
    public void reload() {
        resetLegacySwipeRefreshAttributes();
        super.reload();
    }

    public PinchWebview setIncognito(boolean z) {
        this.incognito = z;
        return this;
    }

    public void setYoutube(boolean z) {
        if (this.mUseLegacySwipeRefreshScrollPatch) {
            resetLegacySwipeRefreshAttributes();
            this.youtube = z;
        }
    }
}
