package acr.browser.lightning.view;

import acr.browser.lightning.constant.StartPageClipboardImageProvider;
import acr.browser.lightning.constant.StartPageHelper;
import acr.browser.lightning.utils.ProxyUtils;
import acr.browser.lightning.utils.Utils;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.webkit.WebBackForwardList;
import android.webkit.WebSettings;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.dropbox.core.util.IOUtil;
import com.turbr00t.idm.R;
import i.ay2;
import i.d43;
import i.ee;
import i.ga3;
import i.j3;
import i.ja0;
import i.k13;
import i.k23;
import i.ke0;
import i.l50;
import i.l7;
import i.le0;
import i.m23;
import i.n1;
import i.p7;
import i.pe2;
import i.qe3;
import i.rz0;
import i.yw1;
import i.z93;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class EWebView extends ThemedWebView implements ScaleGestureDetector.OnScaleGestureListener {
    private static final int MAX_START_PAGE_CLIPBOARD_IMAGE_BYTES = 12582912;
    private static final long START_PAGE_CLIPBOARD_IMAGE_TTL_MS = 300000;
    public static final int START_PAGE_PASTE_ALLOW_WEBVIEW = 0;
    public static final int START_PAGE_PASTE_CONSUMED_IMAGE = 1;
    public static final int START_PAGE_PASTE_CONSUMED_UNSUPPORTED = 2;
    private static final AtomicInteger sBackgroundPlaybackViewCount = new AtomicInteger();
    private static final Set<EWebView> sDeferredTimerPauseRequests = new HashSet();
    private static boolean sPauseTimersRequested;
    private final AtomicInteger currentFindPositionPreJB;
    private volatile String currentUrl;
    private String currentUrlForReferer;
    private boolean incognito;
    private float lastY;
    private Api23SuperCaller mApi23SuperCaller;
    private Api26SuperCaller mApi26SuperCaller;
    private volatile boolean mBackgroundPlaybackActive;
    private int mDeferredViewVisibility;
    private View mDeferredVisibilityChangedView;
    private int mDeferredWindowVisibility;
    private LightningView mLightningView;
    private boolean mPauseRequested;
    private volatile boolean mPinching;
    private boolean mPlaybackDestroyed;
    private boolean mPointerMoved;
    private ProxyUtils mProxyUtils;
    private ScaleGestureDetector mScaleDetector;
    private volatile boolean mServedStartPageClipboardImageClearAfterPageFinished;
    private volatile Uri mServedStartPageClipboardImageUri;
    private final AtomicInteger mStartPageClipboardGeneration;
    private volatile StartPageClipboardImage mStartPageClipboardImage;
    private volatile boolean mSystemAutofillEnabled;
    private float mTouchSlop;
    private boolean mUseLegacySwipeRefreshScrollPatch;
    private final AtomicReference<yw1> popupInfo;
    private String previousUrl;
    private boolean programmaticScrollChange;
    private final Map<String, Integer> scrollPositions;
    private boolean scrollYIsAlwaysZero;
    private final AtomicInteger totalFindCountPreJB;
    private boolean youtube;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class Api23SuperCaller {
        private Api23SuperCaller() {
        }

        public /* synthetic */ Api23SuperCaller(EWebView eWebView, int i2) {
            this();
        }

        public ActionMode startActionMode(ActionMode.Callback callback, int i2) {
            return EWebView.super.startActionMode(callback, i2);
        }

        public ActionMode.Callback wrapStartPageActionModeCallback2(ActionMode.Callback callback) {
            return new StartPageActionModeCallback2(EWebView.this, callback, 0);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Api26Impl {
        private Api26Impl() {
        }

        public static void cancelSystemAutofill(EWebView eWebView) {
            AutofillManager m6677 = l50.m6677(eWebView.getContext().getSystemService(l50.m6671()));
            if (m6677 != null) {
                m6677.cancel();
            }
        }

        public static void setSystemAutofillEnabled(EWebView eWebView, boolean z) {
            eWebView.setImportantForAutofill(z ? 0 : 8);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class Api26SuperCaller {
        private Api26SuperCaller() {
        }

        public /* synthetic */ Api26SuperCaller(EWebView eWebView, int i2) {
            this();
        }

        public void autofill(SparseArray<AutofillValue> sparseArray) {
            EWebView.super.autofill(sparseArray);
        }

        public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i2) {
            EWebView.super.onProvideAutofillVirtualStructure(viewStructure, i2);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class StartPageActionModeCallback implements ActionMode.Callback, StartPageActionModeWrapper {
        private final m23 mUserscriptEntries;
        private final ActionMode.Callback mWrapped;

        /* JADX WARN: Type inference failed for: r2v1, types: [i.m23, java.lang.Object] */
        private StartPageActionModeCallback(ActionMode.Callback callback) {
            ?? obj = new Object();
            obj.f9335 = new ArrayList();
            this.mUserscriptEntries = obj;
            this.mWrapped = callback;
        }

        public /* synthetic */ StartPageActionModeCallback(EWebView eWebView, ActionMode.Callback callback, int i2) {
            this(callback);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            int itemId;
            if (menuItem != null && menuItem.getItemId() == R.id.hide_element_selection_action) {
                EWebView.this.hideSelectedElement(actionMode);
                return true;
            }
            m23 m23Var = this.mUserscriptEntries;
            m23Var.getClass();
            k23 k23Var = (menuItem == null || menuItem.getGroupId() != R.id.userscript_injected_menu_action || (itemId = menuItem.getItemId() - 1) < 0 || itemId >= m23Var.f9335.size()) ? null : (k23) m23Var.f9335.get(itemId);
            if (k23Var != null) {
                LightningView lightningView = EWebView.this.mLightningView;
                if (lightningView == null) {
                    return true;
                }
                k23Var.m6464(lightningView);
                return true;
            }
            int itemId2 = menuItem == null ? 0 : menuItem.getItemId();
            if ((itemId2 != 16908322 && itemId2 != 16908337) || EWebView.this.handleStartPageClipboardPaste(true) == 0) {
                return this.mWrapped.onActionItemClicked(actionMode, menuItem);
            }
            actionMode.finish();
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            boolean onCreateActionMode = this.mWrapped.onCreateActionMode(actionMode, menu);
            if (onCreateActionMode && menu != null) {
                EWebView.syncHideElementMenuItem(menu, EWebView.this.canHideElements());
                EWebView.this.syncUserscriptMenuItems(menu, this.mUserscriptEntries);
            }
            LightningView lightningView = EWebView.this.mLightningView;
            if (onCreateActionMode && lightningView != null) {
                lightningView.onWebViewMenuShown();
            }
            return onCreateActionMode;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.mWrapped.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            boolean onPrepareActionMode = this.mWrapped.onPrepareActionMode(actionMode, menu);
            if (menu != null) {
                return EWebView.this.syncUserscriptMenuItems(menu, this.mUserscriptEntries) || EWebView.syncHideElementMenuItem(menu, EWebView.this.canHideElements()) || onPrepareActionMode;
            }
            return onPrepareActionMode;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class StartPageActionModeCallback2 extends ActionMode.Callback2 implements StartPageActionModeWrapper {
        private final StartPageActionModeCallback mDelegate;

        private StartPageActionModeCallback2(ActionMode.Callback callback) {
            this.mDelegate = new StartPageActionModeCallback(EWebView.this, callback, 0);
        }

        public /* synthetic */ StartPageActionModeCallback2(EWebView eWebView, ActionMode.Callback callback, int i2) {
            this(callback);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.mDelegate.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.mDelegate.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.mDelegate.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback2
        public void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
            if (this.mDelegate.mWrapped instanceof ActionMode.Callback2) {
                ((ActionMode.Callback2) this.mDelegate.mWrapped).onGetContentRect(actionMode, view, rect);
            } else {
                super.onGetContentRect(actionMode, view, rect);
            }
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return this.mDelegate.onPrepareActionMode(actionMode, menu);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface StartPageActionModeWrapper {
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class StartPageClipboardImage {
        public final File file;
        public final String fileName;
        public final String mimeType;

        public StartPageClipboardImage(String str, String str2, File file) {
            this.mimeType = str;
            this.fileName = str2;
            this.file = file;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class StartPageInputConnection extends InputConnectionWrapper {
        private StartPageInputConnection(InputConnection inputConnection) {
            super(inputConnection, false);
        }

        public /* synthetic */ StartPageInputConnection(EWebView eWebView, InputConnection inputConnection, int i2) {
            this(inputConnection);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performContextMenuAction(int i2) {
            if ((i2 == 16908322 || i2 == 16908337) && EWebView.this.handleStartPageClipboardPaste(true) != 0) {
                return true;
            }
            return super.performContextMenuAction(i2);
        }
    }

    public EWebView(Context context) {
        super(context);
        this.mDeferredWindowVisibility = -1;
        this.scrollPositions = new ConcurrentHashMap();
        this.mPinching = false;
        this.popupInfo = new AtomicReference<>();
        this.mSystemAutofillEnabled = true;
        this.scrollYIsAlwaysZero = true;
        this.programmaticScrollChange = false;
        this.mPointerMoved = false;
        this.lastY = 0.0f;
        this.mStartPageClipboardGeneration = new AtomicInteger(0);
        this.youtube = false;
        this.currentFindPositionPreJB = new AtomicInteger(-1);
        this.totalFindCountPreJB = new AtomicInteger(0);
        init(context);
    }

    public EWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDeferredWindowVisibility = -1;
        this.scrollPositions = new ConcurrentHashMap();
        this.mPinching = false;
        this.popupInfo = new AtomicReference<>();
        this.mSystemAutofillEnabled = true;
        this.scrollYIsAlwaysZero = true;
        this.programmaticScrollChange = false;
        this.mPointerMoved = false;
        this.lastY = 0.0f;
        this.mStartPageClipboardGeneration = new AtomicInteger(0);
        this.youtube = false;
        this.currentFindPositionPreJB = new AtomicInteger(-1);
        this.totalFindCountPreJB = new AtomicInteger(0);
        init(context);
    }

    public EWebView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mDeferredWindowVisibility = -1;
        this.scrollPositions = new ConcurrentHashMap();
        this.mPinching = false;
        this.popupInfo = new AtomicReference<>();
        this.mSystemAutofillEnabled = true;
        this.scrollYIsAlwaysZero = true;
        this.programmaticScrollChange = false;
        this.mPointerMoved = false;
        this.lastY = 0.0f;
        this.mStartPageClipboardGeneration = new AtomicInteger(0);
        this.youtube = false;
        this.currentFindPositionPreJB = new AtomicInteger(-1);
        this.totalFindCountPreJB = new AtomicInteger(0);
        init(context);
    }

    public EWebView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.mDeferredWindowVisibility = -1;
        this.scrollPositions = new ConcurrentHashMap();
        this.mPinching = false;
        this.popupInfo = new AtomicReference<>();
        this.mSystemAutofillEnabled = true;
        this.scrollYIsAlwaysZero = true;
        this.programmaticScrollChange = false;
        this.mPointerMoved = false;
        this.lastY = 0.0f;
        this.mStartPageClipboardGeneration = new AtomicInteger(0);
        this.youtube = false;
        this.currentFindPositionPreJB = new AtomicInteger(-1);
        this.totalFindCountPreJB = new AtomicInteger(0);
        init(context);
    }

    public EWebView(Context context, AttributeSet attributeSet, int i2, boolean z) {
        super(context, attributeSet, i2, z);
        this.mDeferredWindowVisibility = -1;
        this.scrollPositions = new ConcurrentHashMap();
        this.mPinching = false;
        this.popupInfo = new AtomicReference<>();
        this.mSystemAutofillEnabled = true;
        this.scrollYIsAlwaysZero = true;
        this.programmaticScrollChange = false;
        this.mPointerMoved = false;
        this.lastY = 0.0f;
        this.mStartPageClipboardGeneration = new AtomicInteger(0);
        this.youtube = false;
        this.currentFindPositionPreJB = new AtomicInteger(-1);
        this.totalFindCountPreJB = new AtomicInteger(0);
        init(context);
    }

    public EWebView(Context context, boolean z) {
        super(context);
        this.mDeferredWindowVisibility = -1;
        this.scrollPositions = new ConcurrentHashMap();
        this.mPinching = false;
        this.popupInfo = new AtomicReference<>();
        this.mSystemAutofillEnabled = true;
        this.scrollYIsAlwaysZero = true;
        this.programmaticScrollChange = false;
        this.mPointerMoved = false;
        this.lastY = 0.0f;
        this.mStartPageClipboardGeneration = new AtomicInteger(0);
        this.youtube = false;
        this.currentFindPositionPreJB = new AtomicInteger(-1);
        this.totalFindCountPreJB = new AtomicInteger(0);
        init(context, z);
    }

    private boolean acceptsStartPageClipboardImage(String[] strArr, String str) {
        if (strArr == null || (strArr.length) == 0) {
            return true;
        }
        for (String str2 : strArr) {
            if (!TextUtils.isEmpty(str2) && ("image/*".equalsIgnoreCase(str2) || str.equalsIgnoreCase(str2))) {
                return true;
            }
        }
        return false;
    }

    public boolean canHideElements() {
        LightningView lightningView = this.mLightningView;
        return lightningView != null && lightningView.canHideElements();
    }

    public static void cleanupStartPageClipboardImageAsync(StartPageClipboardImage startPageClipboardImage) {
        File file;
        if (startPageClipboardImage == null || (file = startPageClipboardImage.file) == null) {
            return;
        }
        p7.m8078().m8121(new n1(file, 24));
    }

    private void cleanupStartPageClipboardImageUriAsync(Uri uri) {
        if (uri != null) {
            p7.m8078().m8121(new n1(uri, 23));
        }
    }

    private void clearPlaybackForDestruction() {
        this.mPlaybackDestroyed = true;
        if (this.mBackgroundPlaybackActive) {
            this.mBackgroundPlaybackActive = false;
            sBackgroundPlaybackViewCount.decrementAndGet();
        }
        this.mDeferredWindowVisibility = -1;
        this.mDeferredVisibilityChangedView = null;
        this.mPauseRequested = false;
        Set<EWebView> set = sDeferredTimerPauseRequests;
        set.remove(this);
        if (isAnyBackgroundPlaybackActive() || set.isEmpty()) {
            return;
        }
        set.iterator().next().pauseTimersIfRequested();
    }

    /* renamed from: clearServedStartPageClipboardImageUri */
    public void lambda$consumeStartPagePastedImageUriForFileChooser$3(Uri uri) {
        if (uri.equals(this.mServedStartPageClipboardImageUri)) {
            this.mServedStartPageClipboardImageUri = null;
            this.mServedStartPageClipboardImageClearAfterPageFinished = false;
        }
        cleanupStartPageClipboardImageUriAsync(uri);
    }

    private void clearStartPagePastedImageOnNavigation(String str) {
        if (this.mStartPageClipboardImage == null && this.mServedStartPageClipboardImageUri == null) {
            this.mStartPageClipboardGeneration.incrementAndGet();
            return;
        }
        if (this.mServedStartPageClipboardImageUri == null || !StartPageHelper.isReverseImageUploadNavigationUrl(str)) {
            clearStartPagePastedImage();
            return;
        }
        this.mStartPageClipboardGeneration.incrementAndGet();
        StartPageClipboardImage startPageClipboardImage = this.mStartPageClipboardImage;
        this.mStartPageClipboardImage = null;
        this.mServedStartPageClipboardImageClearAfterPageFinished = true;
        cleanupStartPageClipboardImageAsync(startPageClipboardImage);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0025, code lost:
    
        if (r3 != null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0042, code lost:
    
        r10 = "pasted-image." + getStartPageClipboardImageExtension(r12);
        r4.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0062, code lost:
    
        if (r3.length() > 0) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0074, code lost:
    
        r5 = new acr.browser.lightning.view.EWebView.StartPageClipboardImage(r12, r10, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
    
        i.d43.m4387(r2);
        i.d43.m4387(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007f, code lost:
    
        r11.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.io.OutputStream, java.io.Closeable, java.io.FileOutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private StartPageClipboardImage copyImageClipToStartPageStorage(Uri uri, String str) {
        AssetFileDescriptor assetFileDescriptor;
        FileInputStream fileInputStream;
        boolean z;
        ?? r1;
        FileInputStream fileInputStream2;
        File file;
        ?? r4;
        StartPageClipboardImage startPageClipboardImage;
        FileInputStream fileInputStream3 = null;
        boolean z2 = false;
        try {
            assetFileDescriptor = getContext().getContentResolver().openTypedAssetFileDescriptor(uri, "image/*", null);
            if (assetFileDescriptor == null) {
                HashMap hashMap = d43.O;
                if (assetFileDescriptor == null) {
                    return null;
                }
            } else {
                try {
                    fileInputStream2 = assetFileDescriptor.createInputStream();
                    try {
                        file = createStartPageClipboardCacheFile(str);
                        if (file == null) {
                            d43.m4387(fileInputStream2);
                        } else {
                            try {
                                r4 = new FileOutputStream(file);
                                try {
                                    try {
                                        byte[] bArr = new byte[IOUtil.DEFAULT_COPY_BUFFER_SIZE];
                                        int i2 = 0;
                                        while (true) {
                                            int read = fileInputStream2.read(bArr);
                                            if (read == -1) {
                                                break;
                                            }
                                            i2 += read;
                                            if (i2 > MAX_START_PAGE_CLIPBOARD_IMAGE_BYTES) {
                                                break;
                                            }
                                            r4.write(bArr, 0, read);
                                        }
                                        d43.m4387(fileInputStream2);
                                        d43.m4387(r4);
                                    } catch (FileNotFoundException | SecurityException unused) {
                                        d43.m4387(fileInputStream2);
                                        d43.m4387(r4);
                                        if (file != null && !z2) {
                                            d43.m4406(file.getAbsolutePath());
                                        }
                                        if (assetFileDescriptor == null) {
                                            return null;
                                        }
                                        assetFileDescriptor.close();
                                        return null;
                                    }
                                } catch (IOException unused2) {
                                    d43.m4387(fileInputStream2);
                                    d43.m4387(r4);
                                    if (file != null && !z2) {
                                        d43.m4406(file.getAbsolutePath());
                                    }
                                    if (assetFileDescriptor == null) {
                                        return null;
                                    }
                                    assetFileDescriptor.close();
                                    return null;
                                } catch (Throwable th) {
                                    th = th;
                                    fileInputStream3 = r4;
                                    fileInputStream = fileInputStream3;
                                    fileInputStream3 = file;
                                    boolean z3 = z2;
                                    r1 = fileInputStream3;
                                    fileInputStream3 = fileInputStream2;
                                    z = z3;
                                    d43.m4387(fileInputStream3);
                                    d43.m4387(fileInputStream);
                                    if (r1 != 0 && !z) {
                                        d43.m4406(r1.getAbsolutePath());
                                    }
                                    if (assetFileDescriptor != null) {
                                        try {
                                            assetFileDescriptor.close();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (FileNotFoundException | SecurityException unused4) {
                                r4 = 0;
                            } catch (IOException unused5) {
                                r4 = 0;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        d43.m4406(file.getAbsolutePath());
                    } catch (FileNotFoundException | SecurityException unused6) {
                        file = null;
                        r4 = 0;
                        d43.m4387(fileInputStream2);
                        d43.m4387(r4);
                        if (file != null) {
                            d43.m4406(file.getAbsolutePath());
                        }
                        if (assetFileDescriptor == null) {
                        }
                        assetFileDescriptor.close();
                        return null;
                    } catch (IOException unused7) {
                        file = null;
                        r4 = 0;
                        d43.m4387(fileInputStream2);
                        d43.m4387(r4);
                        if (file != null) {
                            d43.m4406(file.getAbsolutePath());
                        }
                        if (assetFileDescriptor == null) {
                        }
                        assetFileDescriptor.close();
                        return null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream = null;
                    }
                } catch (FileNotFoundException | SecurityException unused8) {
                    fileInputStream2 = null;
                    file = null;
                    r4 = 0;
                    d43.m4387(fileInputStream2);
                    d43.m4387(r4);
                    if (file != null) {
                    }
                    if (assetFileDescriptor == null) {
                    }
                    assetFileDescriptor.close();
                    return null;
                } catch (IOException unused9) {
                    fileInputStream2 = null;
                    file = null;
                    r4 = 0;
                    d43.m4387(fileInputStream2);
                    d43.m4387(r4);
                    if (file != null) {
                    }
                    if (assetFileDescriptor == null) {
                    }
                    assetFileDescriptor.close();
                    return null;
                } catch (Throwable th4) {
                    th = th4;
                    fileInputStream = null;
                    z = false;
                    r1 = 0;
                    d43.m4387(fileInputStream3);
                    d43.m4387(fileInputStream);
                    if (r1 != 0) {
                        d43.m4406(r1.getAbsolutePath());
                    }
                    if (assetFileDescriptor != null) {
                    }
                    throw th;
                }
            }
        } catch (FileNotFoundException | SecurityException unused10) {
            assetFileDescriptor = null;
        } catch (IOException unused11) {
            assetFileDescriptor = null;
        } catch (Throwable th5) {
            th = th5;
            assetFileDescriptor = null;
        }
        try {
            assetFileDescriptor.close();
            return null;
        } catch (IOException unused12) {
            return null;
        }
        return startPageClipboardImage;
    }

    private File createStartPageClipboardCacheFile(String str) {
        return StartPageClipboardImageProvider.createCacheFile(getContext(), "pasted-image-" + System.currentTimeMillis() + "-" + Long.toHexString(System.nanoTime()) + "." + getStartPageClipboardImageExtension(str));
    }

    /* renamed from: finishStartPageClipboardImage */
    public void lambda$stageStartPageClipboardImage$1(int i2, StartPageClipboardImage startPageClipboardImage) {
        if (i2 != this.mStartPageClipboardGeneration.get() || !ay2.m3568(this.currentUrl)) {
            cleanupStartPageClipboardImageAsync(startPageClipboardImage);
        } else if (startPageClipboardImage == null) {
            injectStartPageClipboardImageCleared();
        } else {
            setStartPageClipboardImage(startPageClipboardImage);
            injectStartPageClipboardImage();
        }
    }

    private Api23SuperCaller getApi23SuperCaller() {
        Api23SuperCaller api23SuperCaller = this.mApi23SuperCaller;
        if (api23SuperCaller != null) {
            return api23SuperCaller;
        }
        Api23SuperCaller api23SuperCaller2 = new Api23SuperCaller(this, 0);
        this.mApi23SuperCaller = api23SuperCaller2;
        return api23SuperCaller2;
    }

    private Api26SuperCaller getApi26SuperCaller() {
        Api26SuperCaller api26SuperCaller = this.mApi26SuperCaller;
        if (api26SuperCaller != null) {
            return api26SuperCaller;
        }
        Api26SuperCaller api26SuperCaller2 = new Api26SuperCaller(this, 0);
        this.mApi26SuperCaller = api26SuperCaller2;
        return api26SuperCaller2;
    }

    private String getHistoryUrlAtOffset(int i2) {
        try {
            WebBackForwardList copyBackForwardList = copyBackForwardList();
            return copyBackForwardList.getItemAtIndex(copyBackForwardList.getCurrentIndex() + i2).getUrl();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    private String getStartPageClipboardImageExtension(String str) {
        return ("image/jpeg".equalsIgnoreCase(str) || "image/jpg".equalsIgnoreCase(str)) ? "jpg" : "image/webp".equalsIgnoreCase(str) ? "webp" : "image/gif".equalsIgnoreCase(str) ? "gif" : "image/bmp".equalsIgnoreCase(str) ? "bmp" : "image/avif".equalsIgnoreCase(str) ? "avif" : "image/heic".equalsIgnoreCase(str) ? "heic" : "image/heif".equalsIgnoreCase(str) ? "heif" : "image/jxl".equalsIgnoreCase(str) ? "jxl" : "png";
    }

    private String getStartPageClipboardImageMimeType(ClipDescription clipDescription) {
        String[] filterMimeTypes = clipDescription.filterMimeTypes("image/*");
        return (filterMimeTypes == null || filterMimeTypes.length <= 0 || TextUtils.isEmpty(filterMimeTypes[0])) ? "image/png" : filterMimeTypes[0];
    }

    private Uri[] getStartPageClipboardImageUris(ClipData clipData) {
        int itemCount = clipData.getItemCount();
        Uri[] uriArr = new Uri[itemCount];
        int i2 = 0;
        for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
            ClipData.Item itemAt = clipData.getItemAt(i3);
            Uri uri = itemAt == null ? null : itemAt.getUri();
            if (uri != null) {
                uriArr[i2] = uri;
                i2++;
            }
        }
        if (i2 == itemCount) {
            return uriArr;
        }
        Uri[] uriArr2 = new Uri[i2];
        System.arraycopy(uriArr, 0, uriArr2, 0, i2);
        return uriArr2;
    }

    public int handleStartPageClipboardPaste(boolean z) {
        ClipboardManager clipboardManager;
        ClipDescription primaryClipDescription;
        if (!ay2.m3568(this.currentUrl) || (clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard")) == null || !clipboardManager.hasPrimaryClip() || (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) == null) {
            return 0;
        }
        if (!primaryClipDescription.hasMimeType("image/*")) {
            return !primaryClipDescription.hasMimeType("text/*") ? 2 : 0;
        }
        if (z) {
            stageStartPageClipboardImage(clipboardManager, primaryClipDescription);
        } else {
            clearStartPagePastedImage();
            injectStartPageClipboardImageCleared();
        }
        return 1;
    }

    private static int hideElementMenuOrder(Menu menu) {
        MenuItem menuItem = null;
        for (int i2 = 0; i2 < menu.size() && menuItem == null; i2++) {
            MenuItem item = menu.getItem(i2);
            if (item.getItemId() != R.id.hide_element_selection_action && Character.toLowerCase(item.getAlphabeticShortcut()) == 'c') {
                menuItem = item;
            }
        }
        if (menuItem == null) {
            return -1;
        }
        int order = menuItem.getOrder();
        for (int i3 = 0; i3 < menu.size(); i3++) {
            MenuItem item2 = menu.getItem(i3);
            if (item2 != menuItem && item2.getItemId() != R.id.hide_element_selection_action && (item2.getOrder() == order || item2.getOrder() == order + 1)) {
                return Math.max(0, order - 1);
            }
        }
        return order + 1;
    }

    public void hideSelectedElement(ActionMode actionMode) {
        ja0 ja0Var = new ja0(1, new boolean[]{false}, actionMode);
        LightningView lightningView = this.mLightningView;
        if (lightningView == null || !lightningView.hideSelectedElement(ja0Var)) {
            ja0Var.run();
        }
    }

    private void init(Context context) {
        init(context, rz0.m9014("DOCUMENT_START_SCRIPT"));
    }

    private void init(Context context, boolean z) {
        this.mScaleDetector = new ScaleGestureDetector(context, this);
        this.mUseLegacySwipeRefreshScrollPatch = !z;
        if (!z) {
            this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        }
        if (d43.m4567(context).f11389) {
            return;
        }
        setSafeBrowsingEnabled(false);
    }

    private void injectStartPageClipboardImage() {
        post(new le0(this, this.mStartPageClipboardGeneration.get(), 1));
    }

    private void injectStartPageClipboardImageCleared() {
        post(new le0(this, this.mStartPageClipboardGeneration.get(), 0));
    }

    public static boolean isAnyBackgroundPlaybackActive() {
        return sBackgroundPlaybackViewCount.get() != 0;
    }

    public static /* synthetic */ void lambda$cleanupStartPageClipboardImageAsync$4(File file) {
        d43.m4406(file.getAbsolutePath());
    }

    public static /* synthetic */ void lambda$hideSelectedElement$0(boolean[] zArr, ActionMode actionMode) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        actionMode.finish();
    }

    public /* synthetic */ void lambda$injectStartPageClipboardImage$6(int i2, String str) {
        if (i2 == this.mStartPageClipboardGeneration.get() && ay2.m3568(this.currentUrl)) {
            evaluateJavascript(str, null);
        }
    }

    public /* synthetic */ void lambda$injectStartPageClipboardImageCleared$7(int i2, String str) {
        if (i2 == this.mStartPageClipboardGeneration.get() && ay2.m3568(this.currentUrl)) {
            evaluateJavascript(str, null);
        }
    }

    public /* synthetic */ void lambda$stageStartPageClipboardImage$2(Uri[] uriArr, String str, int i2) {
        StartPageClipboardImage startPageClipboardImage = null;
        for (Uri uri : uriArr) {
            startPageClipboardImage = copyImageClipToStartPageStorage(uri, str);
            if (startPageClipboardImage != null) {
                break;
            }
        }
        p7.m8078().m8117(new j3(this, i2, startPageClipboardImage, 8));
    }

    private void notifyPasswordManagerManualNavigation(String str) {
        if (this.mLightningView == null || d43.m4237(str)) {
            return;
        }
        this.mLightningView.onManualNavigationForPasswordManager(str);
    }

    private void pauseTimersIfRequested() {
        if (!sPauseTimersRequested || isAnyBackgroundPlaybackActive() || rz0.f13230.get() || !d43.m4567(getContext()).f10965) {
            return;
        }
        super.pauseTimers();
        sDeferredTimerPauseRequests.clear();
    }

    private void prepareDocumentStartScriptsForNavigation(String str) {
        LightningView lightningView = this.mLightningView;
        if (lightningView != null) {
            lightningView.prepareDocumentStartScripts(str);
        }
    }

    private void resetLegacySwipeRefreshAttributes() {
        if (this.mUseLegacySwipeRefreshScrollPatch) {
            this.programmaticScrollChange = false;
            this.mPointerMoved = false;
            this.scrollYIsAlwaysZero = true;
            this.youtube = false;
        }
    }

    private int resetStartPagePastedImageForNewStage() {
        int incrementAndGet = this.mStartPageClipboardGeneration.incrementAndGet();
        StartPageClipboardImage startPageClipboardImage = this.mStartPageClipboardImage;
        Uri uri = this.mServedStartPageClipboardImageUri;
        this.mStartPageClipboardImage = null;
        this.mServedStartPageClipboardImageUri = null;
        this.mServedStartPageClipboardImageClearAfterPageFinished = false;
        cleanupStartPageClipboardImageAsync(startPageClipboardImage);
        cleanupStartPageClipboardImageUriAsync(uri);
        return incrementAndGet;
    }

    private void setProxy() {
        try {
            ProxyUtils proxyUtils = this.mProxyUtils;
            if (proxyUtils != null) {
                proxyUtils.updateProxySettings(this.mLightningView.getAppActivity(), false);
            }
        } catch (Throwable unused) {
        }
    }

    private void setStartPageClipboardImage(StartPageClipboardImage startPageClipboardImage) {
        StartPageClipboardImage startPageClipboardImage2 = this.mStartPageClipboardImage;
        this.mStartPageClipboardImage = startPageClipboardImage;
        Uri uri = this.mServedStartPageClipboardImageUri;
        this.mServedStartPageClipboardImageUri = null;
        this.mServedStartPageClipboardImageClearAfterPageFinished = false;
        cleanupStartPageClipboardImageAsync(startPageClipboardImage2);
        cleanupStartPageClipboardImageUriAsync(uri);
    }

    private void stageStartPageClipboardImage(ClipboardManager clipboardManager, ClipDescription clipDescription) {
        int resetStartPagePastedImageForNewStage = resetStartPagePastedImageForNewStage();
        injectStartPageClipboardImageCleared();
        try {
            ClipData primaryClip = clipboardManager.getPrimaryClip();
            if (primaryClip != null) {
                String startPageClipboardImageMimeType = getStartPageClipboardImageMimeType(clipDescription);
                if (TextUtils.isEmpty(startPageClipboardImageMimeType)) {
                    return;
                }
                Uri[] startPageClipboardImageUris = getStartPageClipboardImageUris(primaryClip);
                if (startPageClipboardImageUris.length != 0) {
                    p7.m8078().m8121(new ee(this, startPageClipboardImageUris, startPageClipboardImageMimeType, resetStartPagePastedImageForNewStage, 1));
                }
            }
        } catch (RuntimeException unused) {
        }
    }

    public static boolean syncHideElementMenuItem(Menu menu, boolean z) {
        MenuItem findItem = menu.findItem(R.id.hide_element_selection_action);
        int hideElementMenuOrder = z ? hideElementMenuOrder(menu) : -1;
        if (findItem != null) {
            if (findItem.getOrder() == hideElementMenuOrder) {
                return false;
            }
            menu.removeItem(R.id.hide_element_selection_action);
        }
        if (hideElementMenuOrder >= 0) {
            menu.add(0, R.id.hide_element_selection_action, hideElementMenuOrder, R.string.hide_element_selection_action).setShowAsAction(2);
        }
        return findItem != null || hideElementMenuOrder >= 0;
    }

    public boolean syncUserscriptMenuItems(Menu menu, m23 m23Var) {
        List list;
        LightningView lightningView = this.mLightningView;
        if (lightningView == null) {
            list = Collections.EMPTY_LIST;
        } else {
            List m6419 = k13.m6389(getContext()).m6419(lightningView.getUrl(), lightningView.isIncognito());
            ArrayList arrayList = new ArrayList();
            Iterator it = qe3.m8495(Collections.EMPTY_LIST, m6419, "").iterator();
            while (it.hasNext()) {
                k23 k23Var = (k23) it.next();
                if (k23Var.f8141 != 1) {
                    arrayList.add(k23Var);
                }
            }
            list = arrayList;
        }
        m23Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        for (int i3 = 0; i3 < menu.size(); i3++) {
            MenuItem item = menu.getItem(i3);
            if (item.getGroupId() == R.id.userscript_injected_menu_action) {
                arrayList2.add(String.valueOf(item.getTitle()));
                arrayList3.add(Integer.valueOf(item.getItemId()));
            }
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CharSequence charSequence = ((k23) it2.next()).f8140;
            if (charSequence == null) {
                charSequence = "";
            }
            arrayList4.add(String.valueOf(charSequence));
        }
        m23Var.f9335 = new ArrayList(list);
        if (arrayList4.equals(arrayList2)) {
            return false;
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            menu.removeItem(((Integer) it3.next()).intValue());
        }
        while (i2 < list.size()) {
            int i4 = i2 + 1;
            CharSequence charSequence2 = ((k23) list.get(i2)).f8140;
            if (charSequence2 == null) {
                charSequence2 = "";
            }
            menu.add(R.id.userscript_injected_menu_action, i4, 99, charSequence2).setShowAsAction(1);
            i2 = i4;
        }
        return true;
    }

    private void updateLegacySwipeRefreshNavigation(String str) {
        if (this.mUseLegacySwipeRefreshScrollPatch) {
            resetLegacySwipeRefreshAttributes();
            this.youtube = d43.m4286(str);
        }
    }

    private ActionMode.Callback wrapStartPageActionModeCallback(ActionMode.Callback callback) {
        return (callback == null || (callback instanceof StartPageActionModeWrapper)) ? callback : getApi23SuperCaller().wrapStartPageActionModeCallback2(callback);
    }

    @Override // android.webkit.WebView, android.view.View
    public void autofill(SparseArray<AutofillValue> sparseArray) {
        if (this.mSystemAutofillEnabled) {
            getApi26SuperCaller().autofill(sparseArray);
        }
    }

    public boolean canScrollUp() {
        return this.mPinching || canScrollVertically(-1) || getScrollY() > 0;
    }

    @Override // android.webkit.WebView
    public synchronized void clearMatches() {
        super.clearMatches();
    }

    public void clearPopupInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        while (true) {
            yw1 yw1Var = this.popupInfo.get();
            if (yw1Var == null || !TextUtils.equals(str, yw1Var.f17001)) {
                return;
            }
            AtomicReference<yw1> atomicReference = this.popupInfo;
            while (!atomicReference.compareAndSet(yw1Var, null)) {
                if (atomicReference.get() != yw1Var) {
                    break;
                }
            }
            return;
        }
    }

    public void clearStartPagePastedImage() {
        resetStartPagePastedImageForNewStage();
    }

    public Uri consumeStartPagePastedImageUriForFileChooser(String[] strArr) {
        StartPageClipboardImage startPageClipboardImage = this.mStartPageClipboardImage;
        if (startPageClipboardImage == null || !ay2.m3568(this.currentUrl) || !acceptsStartPageClipboardImage(strArr, startPageClipboardImage.mimeType)) {
            return null;
        }
        this.mStartPageClipboardImage = null;
        Uri stageImage = StartPageClipboardImageProvider.stageImage(getContext(), startPageClipboardImage.fileName, startPageClipboardImage.mimeType, startPageClipboardImage.file);
        this.mServedStartPageClipboardImageUri = stageImage;
        this.mServedStartPageClipboardImageClearAfterPageFinished = false;
        postDelayed(new ja0(2, this, stageImage), 300000L);
        return stageImage;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        clearPlaybackForDestruction();
        rz0.m8947(this);
        clearStartPagePastedImage();
        super.destroy();
    }

    public void destroy2() {
        clearPlaybackForDestruction();
        rz0.m8947(this);
        resetLegacySwipeRefreshAttributes();
        this.popupInfo.set(null);
        try {
            this.scrollPositions.clear();
        } catch (Throwable unused) {
        }
        this.mLightningView = null;
    }

    public void findInPage(String str, WebViewTextFindListener webViewTextFindListener) {
        Objects.requireNonNull(webViewTextFindListener);
        setFindListener(new ke0(webViewTextFindListener));
        findAllAsync(str);
    }

    public void findNext(boolean z, WebViewTextFindListener webViewTextFindListener) {
        super.findNext(z);
    }

    public String getCurrentOrPreviousUrl() {
        return (TextUtils.isEmpty(this.currentUrl) || "about:blank".equals(this.currentUrl)) ? d43.m4429(this.previousUrl) : d43.m4429(this.currentUrl);
    }

    public String getCurrentUrl() {
        return this.currentUrl;
    }

    public String getCurrentUrlForReferer() {
        return this.currentUrlForReferer;
    }

    public String getNextUrl() {
        return getHistoryUrlAtOffset(1);
    }

    public yw1 getPopupInfo() {
        return this.popupInfo.get();
    }

    public String getPreviousUrl() {
        return getHistoryUrlAtOffset(-1);
    }

    public Integer getScrollPosition(Set<String> set) {
        try {
            Iterator<String> it = set.iterator();
            if (it.hasNext()) {
                return this.scrollPositions.get(it.next());
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public Map<String, Integer> getScrollPositions() {
        return this.scrollPositions;
    }

    @Override // android.webkit.WebView
    public String getUrl() {
        return d43.m4429(super.getUrl(), this.currentUrl);
    }

    public String getUrlSuper() {
        return super.getUrl();
    }

    @Override // android.webkit.WebView
    public void goBack() {
        goBackOrForward(-1);
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(int i2) {
        if (i2 != 0) {
            if (canGoBackOrForward(i2)) {
                notifyPasswordManagerManualNavigation(d43.m4429(getUrl(), this.currentUrl));
                prepareDocumentStartScriptsForNavigation(getHistoryUrlAtOffset(i2));
            }
            super.goBackOrForward(i2);
        }
    }

    @Override // android.webkit.WebView
    public void goForward() {
        goBackOrForward(1);
    }

    public boolean isBackgroundPlaybackActive() {
        return this.mBackgroundPlaybackActive;
    }

    public boolean isPinching() {
        return this.mPinching;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (!d43.m4237(str)) {
            notifyPasswordManagerManualNavigation(str);
            prepareDocumentStartScriptsForNavigation(str);
            setProxy();
            updateLegacySwipeRefreshNavigation(str);
            removeScrollPosition();
            this.previousUrl = this.currentUrl;
            this.currentUrl = str;
            clearStartPagePastedImageOnNavigation(str);
            this.currentUrlForReferer = str;
            setProperUserAgentAndOtherSettings(str);
            if (Utils.doesSupportHeaders()) {
                try {
                    HashMap hashMap = new HashMap(this.mLightningView.getRequestHeaders());
                    RequestedWithHeaderPolicy.applyForNavigation(hashMap, str, d43.m4567(this.mLightningView.getAppActivity()));
                    this.mLightningView.syncChromeClientHintHeaders(hashMap, str, getSettings().getUserAgentString());
                    if (d43.m4567(this.mLightningView.getAppActivity()).m7898(str)) {
                        hashMap.put(LightningView.HEADER_DNT, HomeTabInfo.ALL_FRAG_POS);
                    } else {
                        hashMap.remove(LightningView.HEADER_DNT);
                    }
                    if (d43.m4567(this.mLightningView.getAppActivity()).m7918(str)) {
                        hashMap.put(LightningView.HEADER_SAVEDATA, HomeTabInfo.ALL_FRAG_POS);
                    } else {
                        hashMap.remove(LightningView.HEADER_SAVEDATA);
                    }
                    super.loadUrl(str, hashMap);
                    return;
                } catch (Throwable unused) {
                }
            }
        }
        super.loadUrl(str);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (!d43.m4237(str)) {
            notifyPasswordManagerManualNavigation(str);
            prepareDocumentStartScriptsForNavigation(str);
            setProxy();
            updateLegacySwipeRefreshNavigation(str);
            removeScrollPosition();
            this.previousUrl = this.currentUrl;
            this.currentUrl = str;
            clearStartPagePastedImageOnNavigation(str);
            this.currentUrlForReferer = str;
            setProperUserAgentAndOtherSettings(str);
        }
        super.loadUrl(str, map);
    }

    public void loadUrlButKeepScrollPosition(String str, Map<String, String> map) {
        if (!d43.m4237(str)) {
            prepareDocumentStartScriptsForNavigation(str);
            setProxy();
            updateLegacySwipeRefreshNavigation(str);
            this.previousUrl = this.currentUrl;
            this.currentUrl = str;
            clearStartPagePastedImageOnNavigation(str);
            this.currentUrlForReferer = str;
            setProperUserAgentAndOtherSettings(str);
        }
        super.loadUrl(str, map);
    }

    @Override // android.webkit.WebView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (this.incognito) {
            editorInfo.imeOptions |= 16777216;
        }
        if (onCreateInputConnection == null) {
            return null;
        }
        return new StartPageInputConnection(this, onCreateInputConnection, 0);
    }

    public void onPageFinished(String str) {
        Uri uri = this.mServedStartPageClipboardImageUri;
        if (uri == null || !this.mServedStartPageClipboardImageClearAfterPageFinished) {
            return;
        }
        lambda$consumeStartPagePastedImageUriForFileChooser$3(uri);
    }

    public void onPageNavigationStarted(String str) {
        rz0.m8947(this);
        clearStartPagePastedImageOnNavigation(str);
    }

    @Override // android.webkit.WebView
    public void onPause() {
        this.mPauseRequested = true;
        if (this.mBackgroundPlaybackActive) {
            return;
        }
        super.onPause();
    }

    @Override // android.webkit.WebView, android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i2) {
        if (this.mSystemAutofillEnabled) {
            getApi26SuperCaller().onProvideAutofillVirtualStructure(viewStructure, i2);
        }
    }

    @Override // android.webkit.WebView
    public void onResume() {
        this.mPauseRequested = false;
        super.onResume();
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
    
        if (r0 != 3) goto L64;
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

    @Override // android.webkit.WebView, android.view.View
    public void onVisibilityChanged(View view, int i2) {
        if (!this.mBackgroundPlaybackActive || i2 == 0) {
            this.mDeferredVisibilityChangedView = null;
            super.onVisibilityChanged(view, i2);
        } else {
            this.mDeferredVisibilityChangedView = view;
            this.mDeferredViewVisibility = i2;
        }
    }

    @Override // acr.browser.lightning.view.ThemedWebView, android.webkit.WebView, android.view.View
    public void onWindowVisibilityChanged(int i2) {
        if (i2 != 0) {
            deliverHeldWindowFocusLoss();
        }
        if (this.mBackgroundPlaybackActive && i2 != 0) {
            this.mDeferredWindowVisibility = i2;
        } else {
            this.mDeferredWindowVisibility = -1;
            super.onWindowVisibilityChanged(i2);
        }
    }

    @Override // android.webkit.WebView
    public void pauseTimers() {
        if (d43.m4567(getContext()).f10965) {
            sPauseTimersRequested = true;
            if (isAnyBackgroundPlaybackActive()) {
                sDeferredTimerPauseRequests.add(this);
            } else {
                super.pauseTimers();
                sDeferredTimerPauseRequests.clear();
            }
        }
    }

    @Override // android.webkit.WebView
    public void postUrl(String str, byte[] bArr) {
        if (!d43.m4237(str)) {
            notifyPasswordManagerManualNavigation(str);
            prepareDocumentStartScriptsForNavigation(str);
            setProxy();
            updateLegacySwipeRefreshNavigation(str);
            removeScrollPosition();
            this.previousUrl = this.currentUrl;
            this.currentUrl = str;
            clearStartPagePastedImageOnNavigation(str);
            this.currentUrlForReferer = str;
            setProperUserAgentAndOtherSettings(str);
        }
        super.postUrl(str, bArr);
    }

    @Override // android.webkit.WebView
    public void reload() {
        String str;
        resetLegacySwipeRefreshAttributes();
        clearStartPagePastedImage();
        if (p7.m8078().m8103()) {
            String m4429 = d43.m4429(getUrl(), this.currentUrl);
            notifyPasswordManagerManualNavigation(m4429);
            prepareDocumentStartScriptsForNavigation(m4429);
            str = getUrl();
        } else {
            String str2 = this.currentUrl;
            notifyPasswordManagerManualNavigation(str2);
            prepareDocumentStartScriptsForNavigation(str2);
            str = this.currentUrl;
        }
        setProperUserAgentAndOtherSettings(str);
        super.reload();
    }

    public void removeScrollPosition() {
        try {
            String originalUrl = super.getOriginalUrl();
            String url = super.getUrl();
            HashSet hashSet = new HashSet(3);
            if (!TextUtils.isEmpty(this.currentUrl)) {
                hashSet.add(this.currentUrl);
            }
            if (!TextUtils.isEmpty(originalUrl)) {
                hashSet.add(originalUrl);
            }
            if (!TextUtils.isEmpty(url)) {
                hashSet.add(url);
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                this.scrollPositions.remove((String) it.next());
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.webkit.WebView
    public void resumeTimers() {
        sPauseTimersRequested = false;
        sDeferredTimerPauseRequests.clear();
        super.resumeTimers();
    }

    public void saveScrollPosition() {
        try {
            int scrollY = getScrollY();
            if (!TextUtils.isEmpty(this.currentUrl) && !d43.m4237(this.currentUrl)) {
                this.scrollPositions.put(this.currentUrl, Integer.valueOf(scrollY));
            }
            String originalUrl = super.getOriginalUrl();
            if (!TextUtils.isEmpty(originalUrl) && !d43.m4237(originalUrl)) {
                this.scrollPositions.put(originalUrl, Integer.valueOf(scrollY));
            }
            String url = super.getUrl();
            if (TextUtils.isEmpty(url) || d43.m4237(url)) {
                return;
            }
            this.scrollPositions.put(url, Integer.valueOf(scrollY));
        } catch (Throwable unused) {
        }
    }

    public void setBackgroundPlaybackActive(boolean z) {
        if (this.mPlaybackDestroyed || this.mBackgroundPlaybackActive == z) {
            return;
        }
        this.mBackgroundPlaybackActive = z;
        AtomicInteger atomicInteger = sBackgroundPlaybackViewCount;
        if (z) {
            atomicInteger.incrementAndGet();
            if (this.mPauseRequested) {
                super.onResume();
            }
            if (sPauseTimersRequested) {
                super.resumeTimers();
                return;
            }
            return;
        }
        atomicInteger.decrementAndGet();
        int i2 = this.mDeferredWindowVisibility;
        View view = this.mDeferredVisibilityChangedView;
        int i3 = this.mDeferredViewVisibility;
        this.mDeferredWindowVisibility = -1;
        this.mDeferredVisibilityChangedView = null;
        if (i2 != -1) {
            super.onWindowVisibilityChanged(i2);
        }
        if (view != null) {
            super.onVisibilityChanged(view, i3);
        }
        if (this.mPauseRequested) {
            super.onPause();
        }
        pauseTimersIfRequested();
    }

    public void setCurrentUrl(String str, boolean z) {
        if (d43.m4237(str)) {
            return;
        }
        updateLegacySwipeRefreshNavigation(str);
        boolean equals = TextUtils.equals(this.currentUrl, str);
        this.previousUrl = this.currentUrl;
        this.currentUrl = str;
        if (!equals) {
            this.popupInfo.set(null);
            clearStartPagePastedImageOnNavigation(str);
        }
        if (z) {
            this.currentUrlForReferer = str;
        }
    }

    public EWebView setIncognito(boolean z) {
        this.incognito = z;
        return this;
    }

    public void setLightningView(LightningView lightningView, ProxyUtils proxyUtils) {
        this.mLightningView = lightningView;
        this.mProxyUtils = proxyUtils;
    }

    public void setPopupInfo(yw1 yw1Var) {
        this.popupInfo.set(yw1Var);
    }

    public void setProperUserAgentAndOtherSettings(String str) {
        LightningView lightningView = this.mLightningView;
        lightningView.isIncognito();
        rz0.m9076(lightningView, str, true);
    }

    public void setSafeBrowsingEnabled(boolean z) {
        try {
            if (rz0.m9014("SAFE_BROWSING_ENABLE")) {
                WebSettings settings = getSettings();
                l7 l7Var = ga3.f6059;
                if (l7Var.mo5106()) {
                    pe2.m8208(settings, z);
                } else {
                    if (!l7Var.mo5105()) {
                        throw ga3.m5497();
                    }
                    z93.m10344(settings).mo3394(z);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public EWebView setScrollPositions(Map<String, Integer> map) {
        this.scrollPositions.clear();
        this.scrollPositions.putAll(map);
        return this;
    }

    public void setSystemAutofillEnabled(boolean z) {
        this.mSystemAutofillEnabled = z;
        Api26Impl.setSystemAutofillEnabled(this, z);
        if (z) {
            return;
        }
        Api26Impl.cancelSystemAutofill(this);
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(wrapStartPageActionModeCallback(callback));
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i2) {
        return getApi23SuperCaller().startActionMode(wrapStartPageActionModeCallback(callback), i2);
    }

    public void superLoadUrl(String str) {
        super.loadUrl(str);
    }

    public yw1 takePopupInfo() {
        return this.popupInfo.getAndSet(null);
    }
}
