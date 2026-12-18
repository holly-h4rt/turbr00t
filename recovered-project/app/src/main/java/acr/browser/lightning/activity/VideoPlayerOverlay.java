package acr.browser.lightning.activity;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.utils.RemoteFile;
import acr.browser.lightning.view.LightningView;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.media.audiofx.Equalizer;
import android.media.audiofx.LoudnessEnhancer;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.DisplayCutout;
import android.view.GestureDetector;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.media3.ui.SubtitleView;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.Pair;
import com.dropbox.core.http.HttpRequestor;
import com.google.android.material.navigation.NavigationBarView;
import com.google.firebase.installations.Utils;
import com.turbr00t.idm.R;
import i.ab2;
import i.ay1;
import i.bd3;
import i.bj0;
import i.bt1;
import i.c4;
import i.c53;
import i.cj0;
import i.ck2;
import i.d43;
import i.d53;
import i.dj0;
import i.du1;
import i.ei1;
import i.ej0;
import i.f30;
import i.f53;
import i.f60;
import i.fj0;
import i.g53;
import i.gk0;
import i.gx0;
import i.h53;
import i.h91;
import i.hi1;
import i.i53;
import i.j21;
import i.j53;
import i.jk;
import i.l53;
import i.lj;
import i.lx0;
import i.m30;
import i.m31;
import i.m53;
import i.mi1;
import i.nr2;
import i.o93;
import i.ox0;
import i.p7;
import i.qy;
import i.rj;
import i.ry;
import i.rz0;
import i.sy0;
import i.vk0;
import i.vs1;
import i.vw0;
import i.wj2;
import i.wn;
import i.x12;
import i.xd;
import i.xj2;
import i.zj2;
import i.zw1;
import idm.internet.download.manager.FolderPicker;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class VideoPlayerOverlay extends FrameLayout {
    private static final int BOTTOM_SEEKBAR_BACKGROUND_COLOR = 1728053247;
    private static final int BOTTOM_SEEKBAR_BUFFERED_ALPHA = 153;
    private static final int BOTTOM_SEEKBAR_PROGRESS_COLOR = -1;
    private static final int BOTTOM_SEEKBAR_THUMB_COLOR = -1;
    private static final int FLOATING_TOOLBAR_GRAVITY = 51;
    private static final int LIVE_EDGE_TOLERANCE_MS = 1000;
    private static final long LOCKED_BACK_EXIT_WINDOW_MS = 3000;
    static final long LONG_PRESS_SEEK_SPEEDUP_MS = 2000;
    static final long LONG_PRESS_SEEK_TICK_MS = 250;
    private static final int MAX_SUBTITLE_FILE_SIZE = 10485760;
    private static final String MEDIA_TIME_UNAVAILABLE = "--:--";
    public static final String PERSIST_BRIGHTNESS = "brightness";
    public static final String PERSIST_EQUALIZER = "equalizer";
    public static final String PERSIST_ROTATION = "rotation";
    public static final String PERSIST_SCALE = "scale";
    public static final String PERSIST_VISUAL_BOOST = "visual_boost";
    public static final String PERSIST_VOLUME = "volume";
    private static final int SUBTITLE_DELAY_STEP_MS = 500;
    private static final String TAG = "VideoPlayerOverlay";
    private static final int TOOLBAR_LABEL_MAX_EMS = 8;
    private static final String TOOLBAR_POSITION_EDGE = "position";
    private static final String TOOLBAR_POSITION_LANDSCAPE = "landscape";
    private static final String TOOLBAR_POSITION_PORTRAIT = "portrait";
    private static final String TOOLBAR_POSITION_VERSION = "version";
    private static final int TOOLBAR_POSITION_VERSION_CURRENT = 2;
    private static final String TOOLBAR_POSITION_X = "x";
    private static final String TOOLBAR_POSITION_Y = "y";
    private final Map<String, ImageView> btnByKeys;
    private TextView mActionFeedback;
    private final Activity mActivity;
    private int mAspectIndex;
    private PopupWindow mAspectPopup;
    private AudioManager mAudioManager;
    private final Runnable mAutoHideRunnable;
    private boolean mAwaitingFreshDown;
    private LinearLayout mBottomBar;
    private boolean mBottomControlsExpanded;
    private TextView mBottomDurationText;
    private ImageView mBottomPlayPauseButton;
    private TextView mBottomPositionText;
    private SeekBar mBottomSeekBar;
    private long mBottomSeekBarSpanMs;
    private long mBottomSeekBarStartMs;
    private boolean mBottomSeekTracking;
    private LinearLayout mBottomTimeRow;
    private float mBrightnessBeforePip;
    private int mBrightnessMax;
    private ImageView mBtnBack;
    private ImageView mBtnBgPlay;
    private ImageView mBtnCollapseExpand;
    private ImageView mBtnDownload;
    private ImageView mBtnDrag;
    private ImageView mBtnEqualizer;
    private ImageView mBtnInfo;
    private ImageView mBtnLock;
    private ImageView mBtnLoop;
    private ImageView mBtnMinimize;
    private ImageView mBtnMute;
    private ImageView mBtnPersistSettings;
    private ImageView mBtnPip;
    private ImageView mBtnProgressDurationSeekbar;
    private ImageView mBtnReportIssue;
    private ImageView mBtnResetToolbar;
    private ImageView mBtnRotate;
    private ImageView mBtnScale;
    private ImageView mBtnSpeed;
    private ImageView mBtnSubtitle;
    private ImageView mBtnVisualBoost;
    private long mBufferedEndMs;
    private boolean mBuffering;
    private ProgressBar mBufferingSpinner;
    private Callback mCallback;
    private boolean mControlsVisible;
    private float mCurrentSpeed;
    private mi1 mCustomSpeedDialog;
    private short[] mEqCustomLevels;
    private boolean mEqEnabled;
    private int mEqLoudnessGain;
    private int mEqPresetIndex;
    private boolean mEqualizerInitializing;
    private Runnable mEqualizerOnReady;
    private PopupWindow mEqualizerPopup;
    private final List<Pair<Equalizer, LoudnessEnhancer>> mEqualizers;
    private View mExpandButton;
    private boolean mForwardSingleTapToUnderlying;
    private boolean mForwardingContainerTouch;
    private GestureDetector mGestureDetector;
    private ImageView mGestureIcon;
    private FrameLayout mGestureIndicator;
    private TextView mGestureText;
    private final Handler mHandler;
    private boolean mHasActiveVideo;
    private final Runnable mHideActionFeedbackRunnable;
    private final Runnable mHideCenterTextRunnable;
    private final Runnable mHideGestureRunnable;
    private final Runnable mHideLockRunnable;
    private float mHighestAppliedBrightness;
    private boolean mHorizontalScrolling;
    private boolean mInPictureInPictureMode;
    private final LayoutInflater mInflater;
    private boolean mIsLive;
    private boolean mIsLooping;
    private boolean mIsMuted;
    private mi1 mJumpToTimeDialog;
    private final ToolbarOrientationState mLandscapeToolbarPosition;
    private long mLastDurationMs;
    private boolean mLastEnded;
    private long mLastHandledDoubleTapMs;
    private float mLastHandledDoubleTapX;
    private float mLastHandledDoubleTapY;
    private int mLastHandledDoubleTapZone;
    private boolean mLastPlaying;
    private long mLastPositionMs;
    private WindowInsets mLastWindowInsets;
    private boolean mLeftSide;
    private final List<LoadedSubtitle> mLoadedSubtitles;
    private View mLockButton;
    private boolean mLocked;
    private long mLockedBackPressedAtMs;
    private GestureDetector mLockedGestureDetector;
    private boolean mLockedTapHandled;
    private int mLongPressSeekDirection;
    private long mLongPressSeekOriginMs;
    private final Runnable mLongPressSeekRunnable;
    private long mLongPressSeekStartUptimeMs;
    private long mLongPressSeekTargetMs;
    private boolean mLongPressSeeking;
    private float mLowestAppliedBrightness;
    private int mMaxVolume;
    private boolean mOverlayChromeTouchActive;
    private boolean mOverlayGestureConsumed;
    private String mOverlayPlayerActionsCacheKey;
    private String mOverlayToolbarLayoutSettingsCacheKey;
    private float mPanStartX;
    private float mPanStartY;
    private float mPanX;
    private float mPanY;
    private boolean mPanning;
    private int mPendingPersistedAspectIndex;
    private boolean mPendingPersistedToolbarPositionClamp;
    private int mPendingPersistedVisualBoostIndex;
    private PendingSubtitleTrack mPendingSubtitleTrack;
    private float mPinchScale;
    private boolean mPinching;
    private int mPlaybackErrorCode;
    private View mPlaybackStatus;
    private TextView mPlaybackStatusText;
    private final ToolbarOrientationState mPortraitToolbarPosition;
    private int mPrePipAspectIndex;
    private boolean mProgressDurationSeekbarEnabled;
    private boolean mProgressDurationSeekbarVisibleForZoom;
    private boolean mProgressUpdaterRunning;
    private boolean mReleased;
    private float mRequestedSpeed;
    private boolean mResettingSubtitleRenderer;
    private final float mSavedBrightness;
    private float mSavedVolume;
    private ScaleGestureDetector mScaleGestureDetector;
    private int mScaleMode;
    private float mScrollStartX;
    private float mScrollStartY;
    private int mSeekGestureRangeMs;
    private long mSeekGestureStartMs;
    private FrameLayout mSeekPreview;
    private TextView mSeekPreviewText;
    private long mSeekWindowEndMs;
    private long mSeekWindowStartMs;
    private LoadedSubtitle mSelectedSubtitle;
    private boolean mShowProgressDurationSeekbarOnZoom;
    private boolean mShowRemainingTime;
    private PopupWindow mSpeedPopup;
    private float mStartBrightness;
    private int mStartVolume;
    private float mSubtitleBottomPaddingFraction;
    private mi1 mSubtitleDelayDialog;
    private CancellationSignal mSubtitleLoadCancellation;
    private long mSubtitleLoadGeneration;
    private Future<?> mSubtitleLoadTask;
    private mi1 mSubtitleLoadingDialog;
    private PopupWindow mSubtitlePopup;
    private boolean mSubtitleRendererHasBitmap;
    private SubtitleView mSubtitleView;
    private boolean mSuppressNextConfirmedTap;
    private boolean mSvgInjected;
    private TextView mTitleText;
    private boolean mToolbarCollapsed;
    private float mToolbarCustomOffsetRatio;
    private boolean mToolbarCustomPosition;
    private ToolbarMovementBounds mToolbarDragBounds;
    private int mToolbarDragDoubleTapSlop;
    private boolean mToolbarDragEnabled;
    private boolean mToolbarDragHandleTouchActive;
    private int mToolbarDragHeight;
    private float mToolbarDragLastTapPointerX;
    private float mToolbarDragLastTapPointerY;
    private long mToolbarDragLastTapUpMs;
    private final float[] mToolbarDragPointerInParent;
    private float mToolbarDragStartPointerX;
    private float mToolbarDragStartPointerY;
    private int mToolbarDragStartPosition;
    private int mToolbarDragTouchSlop;
    private int mToolbarDragWidth;
    private boolean mToolbarDragging;
    private boolean mToolbarFloatingLayoutNeedsReflow;
    private int mToolbarIconColor;
    private boolean mToolbarIconLabelsEnabled;
    private ViewTreeObserver.OnPreDrawListener mToolbarPositionClampPreDrawListener;
    private int mToolbarPositionOrientation;
    private boolean mToolbarPositionStateInitialized;
    private boolean mToolbarSingleLineScrollEnabled;
    private ViewTreeObserver.OnPreDrawListener mToolbarViewportPreDrawListener;
    private boolean mToolbarViewportUpdateDroppedOnDetach;
    private LinearLayout mTopBar;
    private final List<View> mTopBarIcons;
    private final UISettings mUiSettings;
    private boolean mUnderlyingGestureOwnsTouch;
    private boolean mUnderlyingTouchCanceled;
    private boolean mUnderlyingTouchOpen;
    private boolean mVerticalScrolling;
    private String mVideoContentType;
    private mi1 mVideoDetailsDialog;
    private String mVideoTitle;
    private String mVideoUrl;
    private int mVisualBoostIndex;
    private PopupWindow mVisualBoostPopup;
    private boolean mWasFullscreen;
    private boolean mZoomGestureOwnsTouch;
    private static final float[] PLAYBACK_SPEEDS = {0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 1.75f, 2.0f, 3.0f, 4.0f, 5.0f};
    private static final String[] ASPECT_MODE_KEYS = {"original", "fit", "fill", "stretch", "16_9", "4_3", "18_9", "19_5_9", "20_9", "21_9"};
    private static final String[] ASPECT_MODE_LEGACY_VALUES = {"Original", "Fit", "Fill", "Stretch", "16:9", "4:3", "18:9", "19.5:9", "20:9", "21:9"};
    private static final int[] ASPECT_MODE_LABEL_RES_IDS = {R.string.overlay_aspect_original, R.string.fit, R.string.fill, R.string.overlay_aspect_stretch, R.string.overlay_aspect_16_9, R.string.overlay_aspect_4_3, R.string.overlay_aspect_18_9, R.string.overlay_aspect_19_5_9, R.string.overlay_aspect_20_9, R.string.overlay_aspect_21_9};
    private static final String[][] ASPECT_MODES = {new String[]{"none", "none", null, null}, new String[]{"contain", "none", null, null}, new String[]{"cover", "none", null, null}, new String[]{"fill", "none", null, "100%:100%"}, new String[]{"contain", "none", null, "ar:16:9"}, new String[]{"contain", "none", null, "ar:4:3"}, new String[]{"contain", "none", null, "ar:18:9"}, new String[]{"contain", "none", null, "ar:19.5:9"}, new String[]{"contain", "none", null, "ar:20:9"}, new String[]{"contain", "none", null, "ar:21:9"}};
    private static final String[] VISUAL_BOOST_KEYS = {"off", "clear", "iphone_natural", "ultra_clear", "hdr", "warm_glow", "arctic_blue", "cinematic", "samsung_vivid"};
    private static final int[] VISUAL_BOOST_LABEL_RES_IDS = {R.string.off, R.string.clear, R.string.overlay_visual_boost_iphone_natural, R.string.overlay_visual_boost_ultra_clear, R.string.overlay_visual_boost_hdr, R.string.overlay_visual_boost_warm_glow, R.string.overlay_visual_boost_arctic_blue, R.string.overlay_visual_boost_cinematic, R.string.overlay_visual_boost_samsung_vivid};
    private static final String[] VISUAL_BOOST_FILTERS = {"none", "url(#vf-clear)", "url(#vf-iphone-natural)", "url(#vf-ultra-clear)", "url(#vf-hdr)", "url(#vf-warm-glow)", "url(#vf-arctic-blue)", "url(#vf-cinematic)", "url(#vf-samsung-vivid)"};

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.VideoPlayerOverlay$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements SeekBar.OnSeekBarChangeListener {
        public AnonymousClass1() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            String formatTime;
            if (!z || VideoPlayerOverlay.this.mBottomPositionText == null) {
                return;
            }
            long seekBarPositionMs = VideoPlayerOverlay.this.getSeekBarPositionMs(i2);
            TextView textView = VideoPlayerOverlay.this.mBottomPositionText;
            if (VideoPlayerOverlay.this.mIsLive) {
                formatTime = "-" + VideoPlayerOverlay.formatTime(Math.max(0L, VideoPlayerOverlay.this.mSeekWindowEndMs - seekBarPositionMs));
            } else {
                formatTime = VideoPlayerOverlay.formatTime(Math.max(0L, seekBarPositionMs));
            }
            textView.setText(formatTime);
            if (VideoPlayerOverlay.this.mBottomSeekTracking) {
                VideoPlayerOverlay.this.updateBottomMediaControlsUi();
            }
            if (VideoPlayerOverlay.this.mBottomSeekTracking || VideoPlayerOverlay.this.mLocked || !VideoPlayerOverlay.this.mHasActiveVideo || !VideoPlayerOverlay.this.canSeek()) {
                return;
            }
            VideoPlayerOverlay videoPlayerOverlay = VideoPlayerOverlay.this;
            videoPlayerOverlay.seekTo(videoPlayerOverlay.getSeekBarPositionMs(i2));
            VideoPlayerOverlay.this.restartAutoHide();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            VideoPlayerOverlay.this.mBottomSeekTracking = true;
            VideoPlayerOverlay.this.removeAutoHide();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            boolean z = VideoPlayerOverlay.this.mBottomSeekTracking && !VideoPlayerOverlay.this.mLocked && VideoPlayerOverlay.this.mHasActiveVideo && VideoPlayerOverlay.this.canSeek();
            long seekBarPositionMs = VideoPlayerOverlay.this.getSeekBarPositionMs(seekBar.getProgress());
            VideoPlayerOverlay.this.mBottomSeekTracking = false;
            if (z) {
                VideoPlayerOverlay.this.seekTo(seekBarPositionMs);
            }
            VideoPlayerOverlay.this.restartAutoHide();
            VideoPlayerOverlay.this.updateBottomMediaControlsUi();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.VideoPlayerOverlay$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ TextView val$loudValue;

        public AnonymousClass2(TextView textView) {
            r2 = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            if (z) {
                VideoPlayerOverlay.this.applyLoudnessGain(i2);
                r2.setText(String.format(Locale.US, VideoPlayerOverlay.this.mActivity.getString(R.string.overlay_equalizer_loudness_db), Double.valueOf(i2 / 100.0d)));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            VideoPlayerOverlay.this.persistEqSettings();
            VideoPlayerOverlay.this.restartAutoHide();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.VideoPlayerOverlay$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ short val$band;
        final /* synthetic */ SeekBar[] val$bandSliders;
        final /* synthetic */ TextView[] val$chipViews;
        final /* synthetic */ TextView val$levelText;
        final /* synthetic */ short val$minLevel;
        final /* synthetic */ short val$numBands;

        public AnonymousClass3(short s, short s2, TextView textView, TextView[] textViewArr, short s3, SeekBar[] seekBarArr) {
            r2 = s;
            r3 = s2;
            r4 = textView;
            r5 = textViewArr;
            r6 = s3;
            r7 = seekBarArr;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            if (z) {
                short s = (short) (i2 + r2);
                try {
                    Iterator it = VideoPlayerOverlay.this.mEqualizers.iterator();
                    while (it.hasNext()) {
                        ((Equalizer) ((Pair) it.next()).getKey()).setBandLevel(r3, s);
                    }
                } catch (Throwable unused) {
                }
                r4.setText(String.format(Locale.US, VideoPlayerOverlay.this.mActivity.getString(R.string.overlay_equalizer_band_level_db), Double.valueOf(s / 100.0d)));
                if (VideoPlayerOverlay.this.mEqPresetIndex >= 0) {
                    VideoPlayerOverlay.this.mEqPresetIndex = -1;
                    int i3 = 0;
                    while (true) {
                        TextView[] textViewArr = r5;
                        if (i3 >= textViewArr.length) {
                            break;
                        }
                        VideoPlayerOverlay.this.applyEqualizerChipState(textViewArr[i3], i3 == 0);
                        i3++;
                    }
                }
                if (VideoPlayerOverlay.this.mEqCustomLevels == null || VideoPlayerOverlay.this.mEqCustomLevels.length != r6) {
                    VideoPlayerOverlay.this.mEqCustomLevels = new short[r6];
                }
                for (short s2 = 0; s2 < r6; s2 = (short) (s2 + 1)) {
                    VideoPlayerOverlay.this.mEqCustomLevels[s2] = (short) (r7[s2].getProgress() + r2);
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            VideoPlayerOverlay.this.persistEqSettings();
            VideoPlayerOverlay.this.restartAutoHide();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.VideoPlayerOverlay$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View val$anchor;

        public AnonymousClass4(View view) {
            r2 = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ViewTreeObserver viewTreeObserver = r2.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            if (VideoPlayerOverlay.this.mToolbarViewportPreDrawListener == this) {
                VideoPlayerOverlay.this.mToolbarViewportPreDrawListener = null;
            }
            VideoPlayerOverlay.this.handleToolbarViewportChanged();
            return false;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.VideoPlayerOverlay$5 */
    /* loaded from: classes.dex */
    public class AnonymousClass5 implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View val$topBar;

        public AnonymousClass5(View view) {
            r2 = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ViewTreeObserver viewTreeObserver = r2.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            if (VideoPlayerOverlay.this.mToolbarPositionClampPreDrawListener == this) {
                VideoPlayerOverlay.this.mToolbarPositionClampPreDrawListener = null;
            }
            return !VideoPlayerOverlay.this.clampPendingPersistedToolbarPositionNow();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.VideoPlayerOverlay$6 */
    /* loaded from: classes.dex */
    public class AnonymousClass6 extends AnimatorListenerAdapter {
        private boolean cancelled;
        final /* synthetic */ View val$bar;
        final /* synthetic */ boolean val$visible;

        public AnonymousClass6(boolean z, View view) {
            r2 = z;
            r3 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.cancelled = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.cancelled || r2) {
                return;
            }
            r3.setVisibility(8);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface Callback {
        boolean dispatchForwardedTouchEvent(MotionEvent motionEvent);

        void evaluateJavascript(String str, ValueCallback<String> valueCallback);

        LightningView getLightningView();

        RemoteFile getProbableUrlForObjectUrl(LightningView lightningView, String str);

        void minimizeApp();

        void onMediaNext(LightningView lightningView);

        void onMediaPause(LightningView lightningView);

        void onMediaPlay(LightningView lightningView);

        void onMediaPrevious(LightningView lightningView);

        void onOverlayBackPressed();

        boolean onOverlayBackgroundPlayRequested(LightningView lightningView, boolean z);

        boolean onOverlayPipRequested(LightningView lightningView);

        void onOverlayRotationRequested();

        String resolveMediaUrl(LightningView lightningView, String str);

        void setUnderlyingFullscreenContentAccessible(boolean z);

        boolean shouldSkipInitialPortraitRotation();

        boolean showCapturedDownloadList(LightningView lightningView);

        boolean triggerCapturedDownload(LightningView lightningView, RemoteFile remoteFile);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class LoadedSubtitle {
        final String cacheKey;
        long delayMs;
        final String mimeType;
        final String name;
        final dj0 track;
        final Uri uri;

        public LoadedSubtitle(String str, Uri uri, String str2, String str3, dj0 dj0Var) {
            this.cacheKey = str;
            this.uri = uri;
            this.name = str2;
            this.mimeType = str3;
            this.track = dj0Var;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class LockedGestureListener extends GestureDetector.SimpleOnGestureListener {
        private float mSecondTapDownX;
        private float mSecondTapDownY;

        private LockedGestureListener() {
        }

        public /* synthetic */ LockedGestureListener(VideoPlayerOverlay videoPlayerOverlay, int i2) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.mSecondTapDownX = motionEvent.getX();
                this.mSecondTapDownY = motionEvent.getY();
            } else if (actionMasked == 1 && VideoPlayerOverlay.this.mLocked && !VideoPlayerOverlay.this.mReleased) {
                float scaledTouchSlop = ViewConfiguration.get(VideoPlayerOverlay.this.mActivity).getScaledTouchSlop();
                if (Math.abs(motionEvent.getX() - this.mSecondTapDownX) <= scaledTouchSlop && Math.abs(motionEvent.getY() - this.mSecondTapDownY) <= scaledTouchSlop) {
                    VideoPlayerOverlay.this.mLockedTapHandled = true;
                    VideoPlayerOverlay.this.toggleLock();
                }
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (!VideoPlayerOverlay.this.mLocked || VideoPlayerOverlay.this.mReleased) {
                return true;
            }
            VideoPlayerOverlay.this.toggleControls();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            VideoPlayerOverlay.this.mLockedTapHandled = true;
            return true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class OverlayGestureListener extends GestureDetector.SimpleOnGestureListener {
        private OverlayGestureListener() {
        }

        public /* synthetic */ OverlayGestureListener(VideoPlayerOverlay videoPlayerOverlay, int i2) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            VideoPlayerOverlay videoPlayerOverlay;
            String string;
            VideoPlayerOverlay videoPlayerOverlay2;
            long j;
            long clampSeekPositionMs;
            VideoPlayerOverlay.this.mSuppressNextConfirmedTap = false;
            VideoPlayerOverlay.this.mForwardSingleTapToUnderlying = false;
            VideoPlayerOverlay.this.mOverlayGestureConsumed = true;
            int compare = Float.compare(VideoPlayerOverlay.this.mPinchScale, 1.0f);
            VideoPlayerOverlay videoPlayerOverlay3 = VideoPlayerOverlay.this;
            if (compare == 0) {
                if (!videoPlayerOverlay3.mHasActiveVideo) {
                    return false;
                }
                int i2 = motionEvent.getX() >= ((float) VideoPlayerOverlay.this.getWidth()) / 3.0f ? motionEvent.getX() > (((float) VideoPlayerOverlay.this.getWidth()) * 2.0f) / 3.0f ? 2 : 1 : 0;
                if (i2 == 1 || !VideoPlayerOverlay.this.mIsLive || VideoPlayerOverlay.this.canSeek()) {
                    long eventTime = motionEvent.getEventTime() > 0 ? motionEvent.getEventTime() : System.currentTimeMillis();
                    if (i2 != VideoPlayerOverlay.this.mLastHandledDoubleTapZone || eventTime - VideoPlayerOverlay.this.mLastHandledDoubleTapMs < 0 || eventTime - VideoPlayerOverlay.this.mLastHandledDoubleTapMs >= 260 || Math.abs(motionEvent.getX() - VideoPlayerOverlay.this.mLastHandledDoubleTapX) >= VideoPlayerOverlay.this.dp(64) || Math.abs(motionEvent.getY() - VideoPlayerOverlay.this.mLastHandledDoubleTapY) >= VideoPlayerOverlay.this.dp(64)) {
                        VideoPlayerOverlay.this.mLastHandledDoubleTapZone = i2;
                        VideoPlayerOverlay.this.mLastHandledDoubleTapMs = eventTime;
                        VideoPlayerOverlay.this.mLastHandledDoubleTapX = motionEvent.getX();
                        VideoPlayerOverlay.this.mLastHandledDoubleTapY = motionEvent.getY();
                        VideoPlayerOverlay videoPlayerOverlay4 = VideoPlayerOverlay.this;
                        if (i2 == 0) {
                            int i3 = d43.m4567(videoPlayerOverlay4.mActivity).f10946;
                            VideoPlayerOverlay.this.seekRelative((-i3) * VideoPlayerOverlay.LIVE_EDGE_TOLERANCE_MS);
                            videoPlayerOverlay2 = VideoPlayerOverlay.this;
                            j = videoPlayerOverlay2.mLastPositionMs;
                            VideoPlayerOverlay videoPlayerOverlay5 = VideoPlayerOverlay.this;
                            clampSeekPositionMs = videoPlayerOverlay5.clampSeekPositionMs(videoPlayerOverlay5.mLastPositionMs - (i3 * 1000));
                        } else if (i2 == 2) {
                            int i4 = d43.m4567(videoPlayerOverlay4.mActivity).f10946;
                            VideoPlayerOverlay.this.seekRelative(i4 * VideoPlayerOverlay.LIVE_EDGE_TOLERANCE_MS);
                            videoPlayerOverlay2 = VideoPlayerOverlay.this;
                            j = videoPlayerOverlay2.mLastPositionMs;
                            VideoPlayerOverlay videoPlayerOverlay6 = VideoPlayerOverlay.this;
                            clampSeekPositionMs = videoPlayerOverlay6.clampSeekPositionMs((i4 * 1000) + videoPlayerOverlay6.mLastPositionMs);
                        } else {
                            videoPlayerOverlay4.togglePlayPause();
                            videoPlayerOverlay = VideoPlayerOverlay.this;
                            string = videoPlayerOverlay.mActivity.getString(R.string.overlay_play_pause);
                        }
                        videoPlayerOverlay2.showSeekFeedback(j, clampSeekPositionMs);
                        VideoPlayerOverlay.this.restartAutoHide();
                    }
                } else {
                    VideoPlayerOverlay videoPlayerOverlay7 = VideoPlayerOverlay.this;
                    videoPlayerOverlay7.showCenterText(videoPlayerOverlay7.mActivity.getString(R.string.overlay_live_not_seekable));
                }
                return true;
            }
            videoPlayerOverlay3.resetPinchZoom();
            videoPlayerOverlay = VideoPlayerOverlay.this;
            Activity activity = videoPlayerOverlay.mActivity;
            VideoPlayerOverlay videoPlayerOverlay8 = VideoPlayerOverlay.this;
            string = activity.getString(R.string.zoom_reset_x, videoPlayerOverlay8.getAspectModeLabel(videoPlayerOverlay8.mAspectIndex));
            videoPlayerOverlay.showCenterText(string);
            VideoPlayerOverlay.this.restartAutoHide();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            VideoPlayerOverlay.this.startLongPressSeek(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            boolean z = VideoPlayerOverlay.this.mSuppressNextConfirmedTap;
            VideoPlayerOverlay videoPlayerOverlay = VideoPlayerOverlay.this;
            if (z) {
                videoPlayerOverlay.mSuppressNextConfirmedTap = false;
                return true;
            }
            if (!videoPlayerOverlay.isOverlayGestureRegion(motionEvent.getY())) {
                return false;
            }
            VideoPlayerOverlay.this.toggleControls();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (!VideoPlayerOverlay.this.isOverlayGestureRegion(motionEvent.getY())) {
                return false;
            }
            VideoPlayerOverlay.this.mForwardSingleTapToUnderlying = true;
            VideoPlayerOverlay.this.mOverlayGestureConsumed = true;
            return true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PendingSubtitleTrack {
        private boolean canceled;
        private dj0 track;

        private PendingSubtitleTrack() {
        }

        public /* synthetic */ PendingSubtitleTrack(int i2) {
            this();
        }

        public void cancel() {
            dj0 dj0Var;
            synchronized (this) {
                this.canceled = true;
                dj0Var = this.track;
                this.track = null;
            }
            if (dj0Var != null) {
                dj0Var.close();
            }
        }

        public synchronized boolean offer(dj0 dj0Var) {
            if (this.canceled) {
                return false;
            }
            this.track = dj0Var;
            return true;
        }

        public synchronized boolean take(dj0 dj0Var) {
            if (this.track != dj0Var) {
                return false;
            }
            this.track = null;
            return true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class PinchZoomListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private PinchZoomListener() {
        }

        public /* synthetic */ PinchZoomListener(VideoPlayerOverlay videoPlayerOverlay, int i2) {
            this();
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            boolean isZoomedOrPanned = VideoPlayerOverlay.this.isZoomedOrPanned();
            float f = VideoPlayerOverlay.this.mPinchScale;
            VideoPlayerOverlay videoPlayerOverlay = VideoPlayerOverlay.this;
            videoPlayerOverlay.mPinchScale = scaleGestureDetector.getScaleFactor() * videoPlayerOverlay.mPinchScale;
            VideoPlayerOverlay videoPlayerOverlay2 = VideoPlayerOverlay.this;
            videoPlayerOverlay2.mPinchScale = Math.max(0.25f, Math.min(videoPlayerOverlay2.mPinchScale, 6.0f));
            float f2 = VideoPlayerOverlay.this.mPinchScale / f;
            if (VideoPlayerOverlay.this.getVideoContentView() != null) {
                float width = r1.getWidth() / 2.0f;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                VideoPlayerOverlay videoPlayerOverlay3 = VideoPlayerOverlay.this;
                float f3 = focusX - width;
                float f4 = 1.0f - f2;
                videoPlayerOverlay3.mPanX = (f3 * f4) + (videoPlayerOverlay3.mPanX * f2);
                VideoPlayerOverlay videoPlayerOverlay4 = VideoPlayerOverlay.this;
                videoPlayerOverlay4.mPanY = ((focusY - (r1.getHeight() / 2.0f)) * f4) + (videoPlayerOverlay4.mPanY * f2);
            }
            VideoPlayerOverlay videoPlayerOverlay5 = VideoPlayerOverlay.this;
            videoPlayerOverlay5.applyPinchScale(videoPlayerOverlay5.mPinchScale, isZoomedOrPanned);
            int round = Math.round(VideoPlayerOverlay.this.mPinchScale * 100.0f);
            VideoPlayerOverlay.this.showCenterText(round + "%");
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            VideoPlayerOverlay.this.mPinching = true;
            VideoPlayerOverlay.this.removeAutoHide();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            VideoPlayerOverlay.this.mPinching = false;
            VideoPlayerOverlay.this.restartAutoHide();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ToolbarMovementBounds {
        final int availableHeight;
        final int availableWidth;
        final int maxLeft;
        final int maxTop;
        final int minLeft;
        final int minTop;

        public ToolbarMovementBounds(int i2, int i3, int i4, int i5, int i6, int i7) {
            this.minLeft = i2;
            this.minTop = i3;
            this.maxLeft = i4;
            this.maxTop = i5;
            this.availableWidth = i6;
            this.availableHeight = i7;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ToolbarOrientationState {
        boolean custom;
        float offset;
        int position;

        private ToolbarOrientationState() {
            this.position = 0;
        }

        public /* synthetic */ ToolbarOrientationState(int i2) {
            this();
        }

        public void clearCustomPosition() {
            this.custom = false;
            this.offset = 0.0f;
        }

        public void copyCustomPositionFrom(ToolbarOrientationState toolbarOrientationState) {
            if (toolbarOrientationState.custom) {
                setCustomPosition(toolbarOrientationState.offset);
            } else {
                clearCustomPosition();
            }
        }

        public void setCustomPosition(float f) {
            this.custom = true;
            this.offset = Math.max(0.0f, Math.min(1.0f, f));
        }

        public void setPosition(int i2) {
            this.position = ox0.m7831(i2);
        }
    }

    public VideoPlayerOverlay(Activity activity) {
        super(activity);
        this.btnByKeys = new HashMap();
        this.mControlsVisible = true;
        this.mLocked = false;
        this.mIsMuted = false;
        this.mIsLooping = false;
        this.mCurrentSpeed = 1.0f;
        this.mRequestedSpeed = Float.NaN;
        this.mScaleMode = 0;
        this.mAspectIndex = 0;
        this.mVisualBoostIndex = 0;
        this.mPendingPersistedAspectIndex = -1;
        this.mPendingPersistedVisualBoostIndex = -1;
        this.mSavedVolume = -1.0f;
        this.mBrightnessBeforePip = Float.NaN;
        this.mVideoUrl = "";
        this.mVideoTitle = "";
        this.mVideoContentType = "";
        this.mProgressUpdaterRunning = false;
        this.mWasFullscreen = false;
        this.mPrePipAspectIndex = 0;
        this.mInPictureInPictureMode = false;
        this.mReleased = false;
        this.mUnderlyingTouchCanceled = false;
        this.mUnderlyingGestureOwnsTouch = false;
        this.mUnderlyingTouchOpen = false;
        this.mAwaitingFreshDown = false;
        this.mOverlayGestureConsumed = false;
        this.mForwardSingleTapToUnderlying = false;
        this.mZoomGestureOwnsTouch = false;
        this.mOverlayChromeTouchActive = false;
        this.mSuppressNextConfirmedTap = false;
        this.mHasActiveVideo = true;
        this.mToolbarCollapsed = false;
        this.mToolbarDragEnabled = true;
        this.mToolbarSingleLineScrollEnabled = true;
        this.mToolbarIconLabelsEnabled = true;
        this.mToolbarIconColor = -1;
        this.mToolbarDragging = false;
        this.mToolbarDragHandleTouchActive = false;
        this.mToolbarViewportUpdateDroppedOnDetach = false;
        this.mProgressDurationSeekbarEnabled = false;
        this.mShowProgressDurationSeekbarOnZoom = true;
        this.mProgressDurationSeekbarVisibleForZoom = false;
        this.mToolbarCustomPosition = false;
        this.mToolbarFloatingLayoutNeedsReflow = true;
        this.mToolbarPositionStateInitialized = false;
        this.mLockedBackPressedAtMs = 0L;
        this.mToolbarCustomOffsetRatio = 0.0f;
        this.mToolbarPositionOrientation = 0;
        this.mPendingPersistedToolbarPositionClamp = false;
        this.mToolbarDragPointerInParent = new float[2];
        this.mPortraitToolbarPosition = new ToolbarOrientationState(0);
        this.mLandscapeToolbarPosition = new ToolbarOrientationState(0);
        this.mPinchScale = 1.0f;
        this.mPanX = 0.0f;
        this.mPanY = 0.0f;
        this.mPanning = false;
        this.mPinching = false;
        this.mVerticalScrolling = false;
        this.mHorizontalScrolling = false;
        this.mLeftSide = false;
        this.mLastHandledDoubleTapMs = 0L;
        this.mLastHandledDoubleTapZone = -1;
        this.mLastHandledDoubleTapX = 0.0f;
        this.mLastHandledDoubleTapY = 0.0f;
        this.mLongPressSeeking = false;
        this.mLongPressSeekDirection = 0;
        this.mLongPressSeekRunnable = new d53(this, 17);
        this.mLowestAppliedBrightness = Float.NaN;
        this.mHighestAppliedBrightness = Float.NaN;
        this.mTopBarIcons = new ArrayList();
        this.mSubtitleBottomPaddingFraction = Float.NaN;
        this.mLoadedSubtitles = new ArrayList();
        this.mSubtitleLoadGeneration = 0L;
        this.mEqualizers = new ArrayList();
        this.mEqPresetIndex = -1;
        this.mEqEnabled = false;
        this.mEqLoudnessGain = 0;
        this.mBottomSeekTracking = false;
        this.mBottomControlsExpanded = false;
        this.mLastPositionMs = 0L;
        this.mLastDurationMs = 0L;
        this.mLastPlaying = false;
        this.mBottomSeekBarSpanMs = 1L;
        this.mSeekGestureRangeMs = 120000;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mAutoHideRunnable = new d53(this, 0);
        this.mHideLockRunnable = new d53(this, 1);
        this.mSvgInjected = false;
        this.mHideCenterTextRunnable = new d53(this, 2);
        this.mHideActionFeedbackRunnable = new d53(this, 3);
        this.mHideGestureRunnable = new d53(this, 4);
        this.mActivity = activity;
        this.mInflater = LayoutInflater.from(activity);
        AudioManager audioManager = (AudioManager) activity.getSystemService("audio");
        this.mAudioManager = audioManager;
        this.mMaxVolume = audioManager.getStreamMaxVolume(3);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(activity);
        this.mToolbarDragTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mToolbarDragDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
        this.mSavedBrightness = activity.getWindow().getAttributes().screenBrightness;
        this.mUiSettings = UISettings.getInstance(activity.getApplicationContext());
        init();
    }

    private void addEndPackedToolbarRows(List<View> list, List<View> list2, int i2, int i3, boolean z) {
        View inflate;
        LinearLayout.LayoutParams layoutParams;
        int toolbarActionItemWidth = getToolbarActionItemWidth();
        int toolbarItemsWidth = getToolbarItemsWidth(list);
        int firstRowActionCapacity = getFirstRowActionCapacity(i3, toolbarItemsWidth, list.size(), i2);
        LinearLayout makeIconRow = makeIconRow(true);
        Iterator<View> it = list.iterator();
        while (it.hasNext()) {
            addToolbarItem(makeIconRow, it.next());
        }
        int min = Math.min(list2.size(), firstRowActionCapacity);
        boolean z2 = min == list2.size();
        if (z && z2 && this.mHasActiveVideo && (i3 - toolbarItemsWidth) - (toolbarActionItemWidth * min) > dp(60)) {
            this.mTitleText.setVisibility(0);
            inflate = this.mTitleText;
            layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        } else {
            this.mTitleText.setVisibility(8);
            inflate = this.mInflater.inflate(R.layout.video_overlay_toolbar_spacer, (ViewGroup) makeIconRow, false);
            layoutParams = new LinearLayout.LayoutParams(0, 0, 1.0f);
        }
        makeIconRow.addView(inflate, layoutParams);
        int i4 = 0;
        while (i4 < min) {
            addToolbarItem(makeIconRow, list2.get(i4));
            i4++;
        }
        addTopBarRow(makeIconRow, true);
        int laterRowActionCapacity = getLaterRowActionCapacity(firstRowActionCapacity, i2);
        while (i4 < list2.size()) {
            LinearLayout makeIconRow2 = makeIconRow(true);
            makeIconRow2.addView(this.mInflater.inflate(R.layout.video_overlay_toolbar_spacer, (ViewGroup) makeIconRow2, false), new LinearLayout.LayoutParams(0, 0, 1.0f));
            int min2 = Math.min(list2.size(), i4 + laterRowActionCapacity);
            while (i4 < min2) {
                addToolbarItem(makeIconRow2, list2.get(i4));
                i4++;
            }
            addTopBarRow(makeIconRow2, true);
        }
    }

    private void addScrollableSingleColumnToolbar(List<View> list, List<View> list2, List<View> list3) {
        LinearLayout makeIconColumn = makeIconColumn();
        Iterator<View> it = list.iterator();
        while (it.hasNext()) {
            addToolbarItem(makeIconColumn, it.next());
        }
        ScrollView scrollView = new ScrollView(this.mActivity);
        scrollView.setId(R.id.video_overlay_toolbar_scroll);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setFillViewport(false);
        scrollView.setOverScrollMode(1);
        scrollView.setClipToPadding(false);
        LinearLayout makeIconColumn2 = makeIconColumn();
        makeIconColumn2.setId(R.id.video_overlay_toolbar_scroll_content);
        Iterator<View> it2 = list2.iterator();
        while (it2.hasNext()) {
            addToolbarItem(makeIconColumn2, it2.next());
        }
        scrollView.addView(makeIconColumn2, new FrameLayout.LayoutParams(-2, -2));
        makeIconColumn.addView(scrollView, new LinearLayout.LayoutParams(-2, 0, 1.0f));
        Iterator<View> it3 = list3.iterator();
        while (it3.hasNext()) {
            addToolbarItem(makeIconColumn, it3.next());
        }
        this.mTopBar.addView(makeIconColumn, new LinearLayout.LayoutParams(-2, -1));
    }

    private void addScrollableSingleLineToolbar(List<View> list, List<View> list2, List<View> list3, int i2) {
        int toolbarItemsWidth = getToolbarItemsWidth(list) + getToolbarItemsWidth(list2) + getToolbarItemsWidth(list3);
        if (toolbarItemsWidth <= i2) {
            addSingleLineToolbarRow(list, list2, list3, i2 - toolbarItemsWidth);
            return;
        }
        this.mTitleText.setVisibility(8);
        LinearLayout makeIconRow = makeIconRow(true);
        Iterator<View> it = list.iterator();
        while (it.hasNext()) {
            addToolbarItem(makeIconRow, it.next());
        }
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this.mActivity);
        horizontalScrollView.setId(R.id.video_overlay_toolbar_scroll);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setFillViewport(false);
        horizontalScrollView.setOverScrollMode(1);
        horizontalScrollView.setClipToPadding(false);
        LinearLayout makeIconRow2 = makeIconRow(true);
        makeIconRow2.setId(R.id.video_overlay_toolbar_scroll_content);
        Iterator<View> it2 = list2.iterator();
        while (it2.hasNext()) {
            addToolbarItem(makeIconRow2, it2.next());
        }
        horizontalScrollView.addView(makeIconRow2, new FrameLayout.LayoutParams(-2, -2));
        makeIconRow.addView(horizontalScrollView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        Iterator<View> it3 = list3.iterator();
        while (it3.hasNext()) {
            addToolbarItem(makeIconRow, it3.next());
        }
        addTopBarRow(makeIconRow, true);
    }

    private void addSingleLineToolbarRow(List<View> list, List<View> list2, List<View> list3, int i2) {
        View inflate;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout makeIconRow = makeIconRow(true);
        Iterator<View> it = list.iterator();
        while (it.hasNext()) {
            addToolbarItem(makeIconRow, it.next());
        }
        if (!this.mHasActiveVideo || i2 <= dp(60)) {
            this.mTitleText.setVisibility(8);
            inflate = this.mInflater.inflate(R.layout.video_overlay_toolbar_spacer, (ViewGroup) makeIconRow, false);
            layoutParams = new LinearLayout.LayoutParams(0, 0, 1.0f);
        } else {
            this.mTitleText.setVisibility(0);
            inflate = this.mTitleText;
            layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        }
        makeIconRow.addView(inflate, layoutParams);
        Iterator<View> it2 = list2.iterator();
        while (it2.hasNext()) {
            addToolbarItem(makeIconRow, it2.next());
        }
        Iterator<View> it3 = list3.iterator();
        while (it3.hasNext()) {
            addToolbarItem(makeIconRow, it3.next());
        }
        addTopBarRow(makeIconRow, true);
    }

    private void addToolbarItem(LinearLayout linearLayout, View view) {
        linearLayout.addView(makeToolbarItem(view), toolbarItemLp(view));
    }

    private void addTopBarRow(LinearLayout linearLayout, boolean z) {
        this.mTopBar.addView(linearLayout, new LinearLayout.LayoutParams((-2) >> (z ? 1 : 0), -2));
    }

    private void animateBar(View view, float f, int i2, boolean z) {
        view.animate().alpha(f).setDuration(i2).setListener(new AnimatorListenerAdapter() { // from class: acr.browser.lightning.activity.VideoPlayerOverlay.6
            private boolean cancelled;
            final /* synthetic */ View val$bar;
            final /* synthetic */ boolean val$visible;

            public AnonymousClass6(boolean z2, View view2) {
                r2 = z2;
                r3 = view2;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.cancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (this.cancelled || r2) {
                    return;
                }
                r3.setVisibility(8);
            }
        }).start();
    }

    private void applyAspectRatio(int i2) {
        if (this.mCallback == null || i2 < 0) {
            return;
        }
        String[][] strArr = ASPECT_MODES;
        if (i2 < strArr.length) {
            String[] strArr2 = strArr[i2];
            this.mCallback.evaluateJavascript(buildAspectJS(strArr2[0], strArr2[1], strArr2[2], strArr2[3]), null);
        }
    }

    private ry applyBitmapSubtitleBottomPadding(ry ryVar, float f) {
        Bitmap bitmap = ryVar.f13149;
        int i2 = ryVar.f13141;
        float f2 = ryVar.f13142;
        if (bitmap == null || f2 == -3.4028235E38f || ryVar.f13140 != 0) {
            return ryVar;
        }
        float f3 = ryVar.f13144;
        if (f3 == -3.4028235E38f) {
            return ryVar;
        }
        float max = Math.max(0.0f, f3);
        if (max <= 0.0f) {
            return ryVar;
        }
        float bitmapCueTopFraction = bitmapCueTopFraction(f2, i2, max);
        float max2 = Math.max(0.0f, 1.0f - f);
        if (bitmapCueTopFraction + max <= max2 + 1.0E-4f) {
            return ryVar;
        }
        float bitmapCueLineFraction = bitmapCueLineFraction(clamp(max2 - max, 0.0f, Math.max(0.0f, 1.0f - max)), i2, max);
        if (Math.abs(bitmapCueLineFraction - f2) <= 1.0E-4f) {
            return ryVar;
        }
        qy m8930 = ryVar.m8930();
        m8930.f12586 = bitmapCueLineFraction;
        m8930.f12584 = 0;
        return m8930.m8742();
    }

    private boolean applyBottomBarMargins(j21 j21Var) {
        LinearLayout linearLayout = this.mBottomBar;
        if (linearLayout == null || !(linearLayout.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return false;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mBottomBar.getLayoutParams();
        int dp = this.mBottomControlsExpanded ? dp(8) : 0;
        int i2 = j21Var.f7524;
        int i3 = j21Var.f7525;
        int max = Math.max(i2, dp);
        int max2 = Math.max(i3, dp);
        int i4 = j21Var.f7522;
        if (!this.mToolbarCustomPosition && !this.mToolbarCollapsed && this.mTopBar != null) {
            int dp2 = dp(4);
            int effectiveToolbarPosition = getEffectiveToolbarPosition();
            if (effectiveToolbarPosition == 1) {
                max = this.mTopBar.getMeasuredWidth() + j21Var.f7524 + dp2;
            } else if (effectiveToolbarPosition == 2) {
                max2 = this.mTopBar.getMeasuredWidth() + i3 + dp2;
            } else if (effectiveToolbarPosition == 3) {
                i4 += this.mTopBar.getMeasuredHeight() + dp2;
            }
        }
        if (layoutParams.leftMargin == max && layoutParams.topMargin == 0 && layoutParams.rightMargin == max2 && layoutParams.bottomMargin == i4) {
            return false;
        }
        layoutParams.leftMargin = max;
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = max2;
        layoutParams.bottomMargin = i4;
        return true;
    }

    private void applyEqEnabled(boolean z) {
        this.mEqEnabled = z;
        for (Pair<Equalizer, LoudnessEnhancer> pair : this.mEqualizers) {
            try {
                pair.getKey().setEnabled(z);
            } catch (Throwable unused) {
            }
            try {
                LoudnessEnhancer value = pair.getValue();
                if (value != null) {
                    value.setEnabled(z && this.mEqLoudnessGain > 0);
                }
            } catch (Throwable unused2) {
            }
        }
        persistEqSettings();
        updateToolbarIconLabel(this.mBtnEqualizer);
    }

    public void applyEqualizerChipState(TextView textView, boolean z) {
        int overlayAccentColor = z ? getOverlayAccentColor() : getOverlayNeutralChipColor();
        textView.setBackground(makeRoundedBackground(overlayAccentColor, 16));
        textView.setTextColor(getReadableTextColorForBackground(overlayAccentColor));
    }

    private void applyEqualizerToggleState(TextView textView) {
        int m4485 = this.mEqEnabled ? d43.m4485(this.mActivity) : getOverlayNeutralChipColor();
        textView.setText(this.mActivity.getString(this.mEqEnabled ? R.string.overlay_eq_on : R.string.off));
        textView.setBackground(makeRoundedBackground(m4485, 16));
        textView.setTextColor(getReadableTextColorForBackground(m4485));
    }

    private Boolean applyLoopJavascriptResult(String str) {
        String decodeJavascriptString = decodeJavascriptString(str);
        if (!decodeJavascriptString.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(decodeJavascriptString);
                if (!jSONObject.isNull("loop")) {
                    this.mIsLooping = jSONObject.optBoolean("loop", this.mIsLooping);
                    updateLoopToggleUi();
                    return Boolean.valueOf(this.mIsLooping);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void applyLoudnessGain(int i2) {
        this.mEqLoudnessGain = i2;
        Iterator<Pair<Equalizer, LoudnessEnhancer>> it = this.mEqualizers.iterator();
        while (it.hasNext()) {
            LoudnessEnhancer value = it.next().getValue();
            if (value != null) {
                try {
                    value.setTargetGain(i2);
                    value.setEnabled(this.mEqEnabled && i2 > 0);
                } catch (Throwable unused) {
                }
            }
        }
    }

    private void applyOverlayButtonInsets(View view, j21 j21Var) {
        if (view == null || !(view.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = getOverlayButtonTopMargin(view, j21Var);
        int i2 = 0;
        if (this.mToolbarCustomPosition && isToolbarSidePosition()) {
            layoutParams.gravity = 51;
            layoutParams.leftMargin = getOverlayButtonLeftMargin(view);
        } else {
            if (!isToolbarSidePosition()) {
                j21 backAnchorMargins = getBackAnchorMargins(j21Var);
                layoutParams.gravity = 8388659;
                layoutParams.leftMargin = backAnchorMargins.f7524;
                layoutParams.rightMargin = backAnchorMargins.f7525;
                view.setLayoutParams(layoutParams);
            }
            boolean z = getEffectiveToolbarPosition() == 2;
            layoutParams.gravity = (z ? 5 : 3) | 48;
            layoutParams.leftMargin = z ? 0 : j21Var.f7524 + dp(4);
            if (z) {
                i2 = j21Var.f7525 + dp(4);
            }
        }
        layoutParams.rightMargin = i2;
        view.setLayoutParams(layoutParams);
    }

    private void applyOverlayHudTheme() {
        int overlayHudBackgroundColor = getOverlayHudBackgroundColor(false);
        int overlayHudBackgroundColor2 = getOverlayHudBackgroundColor(true);
        LinearLayout linearLayout = this.mTopBar;
        if (linearLayout != null) {
            linearLayout.setBackgroundColor(overlayHudBackgroundColor);
        }
        LinearLayout linearLayout2 = this.mBottomBar;
        if (linearLayout2 != null) {
            linearLayout2.setBackgroundColor(overlayHudBackgroundColor);
        }
        TextView textView = this.mActionFeedback;
        if (textView != null) {
            textView.setBackground(makeRoundedBackground(overlayHudBackgroundColor2, 4));
        }
        TextView textView2 = this.mSeekPreviewText;
        if (textView2 != null) {
            textView2.setBackground(makeRoundedBackground(overlayHudBackgroundColor2, 4));
        }
        View view = this.mLockButton;
        if (view != null) {
            view.setBackground(makeRoundedBackground(overlayHudBackgroundColor, 0));
        }
        View view2 = this.mExpandButton;
        if (view2 != null) {
            view2.setBackground(makeRoundedBackground(overlayHudBackgroundColor, 0));
        }
        FrameLayout frameLayout = this.mGestureIndicator;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            this.mGestureIndicator.getChildAt(0).setBackground(makeRoundedBackground(overlayHudBackgroundColor2, 4));
        }
        SeekBar seekBar = this.mBottomSeekBar;
        if (seekBar != null) {
            tintBottomSeekBar(seekBar);
        }
        View view3 = this.mPlaybackStatus;
        if (view3 != null) {
            view3.setBackground(makeRoundedBackground(overlayHudBackgroundColor2, 4));
        }
        int overlayHudTextColor = getOverlayHudTextColor();
        TextView[] textViewArr = {this.mTitleText, this.mActionFeedback, this.mSeekPreviewText, this.mGestureText, this.mBottomPositionText, this.mBottomDurationText, this.mPlaybackStatusText};
        for (int i2 = 0; i2 < 7; i2++) {
            TextView textView3 = textViewArr[i2];
            if (textView3 != null) {
                textView3.setTextColor(overlayHudTextColor);
            }
        }
        Integer m7861 = d43.m4567(this.mActivity).m7861(null);
        int intValue = m7861 != null ? m7861.intValue() : getReadableTextColorForBackground(overlayHudBackgroundColor);
        this.mToolbarIconColor = intValue;
        View[] viewArr = {this.mBtnBack, this.mBtnCollapseExpand, this.mBtnPersistSettings, this.mBtnMute, this.mBtnSpeed, this.mBtnLoop, this.mBtnScale, this.mBtnRotate, this.mBtnPip, this.mBtnMinimize, this.mBtnBgPlay, this.mBtnInfo, this.mBtnDownload, this.mBtnSubtitle, this.mBtnEqualizer, this.mBtnVisualBoost, this.mBtnProgressDurationSeekbar, this.mBtnReportIssue, this.mBtnDrag, this.mBtnResetToolbar, this.mBtnLock, this.mBottomPlayPauseButton, this.mLockButton, this.mExpandButton, this.mGestureIcon};
        for (int i3 = 0; i3 < 25; i3++) {
            View view4 = viewArr[i3];
            if (view4 instanceof ImageView) {
                ((ImageView) view4).setColorFilter(intValue);
            }
            TextView toolbarIconLabel = getToolbarIconLabel(view4);
            if (toolbarIconLabel != null && toolbarIconLabel.getCurrentTextColor() != intValue) {
                toolbarIconLabel.setTextColor(intValue);
            }
        }
        ProgressBar progressBar = this.mBufferingSpinner;
        if (progressBar != null) {
            progressBar.setIndeterminateTintList(ColorStateList.valueOf(intValue));
        }
    }

    private void applyOverlayPopupTextColors(TextView textView, boolean z) {
        if (textView != null) {
            textView.setTextColor(z ? getOverlayPopupSecondaryTextColor() : getOverlayPopupPrimaryTextColor());
        }
    }

    private boolean applyPendingPersistedOverlayJsValues(String str) {
        int i2 = this.mPendingPersistedAspectIndex;
        int i3 = this.mPendingPersistedVisualBoostIndex;
        if (i2 <= 0 && i3 <= 0) {
            return false;
        }
        this.mPendingPersistedAspectIndex = -1;
        this.mPendingPersistedVisualBoostIndex = -1;
        return lambda$schedulePersistedOverlayJsApply$79(i2, i3);
    }

    /* renamed from: applyPersistedOverlayJsValues */
    public boolean lambda$schedulePersistedOverlayJsApply$79(int i2, int i3) {
        if (this.mReleased || this.mCallback == null) {
            return false;
        }
        if (i2 > 0 && this.mAspectIndex == i2) {
            applyAspectRatio(i2);
        }
        if (i3 <= 0 || this.mVisualBoostIndex != i3) {
            return false;
        }
        applyVisualBoost(i3, false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7 A[Catch: NumberFormatException -> 0x00c2, TryCatch #1 {NumberFormatException -> 0x00c2, blocks: (B:31:0x00a1, B:33:0x00a7, B:36:0x00b9, B:38:0x00ac), top: B:30:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9 A[Catch: NumberFormatException -> 0x00c2, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x00c2, blocks: (B:31:0x00a1, B:33:0x00a7, B:36:0x00b9, B:38:0x00ac), top: B:30:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ac A[Catch: NumberFormatException -> 0x00c2, TryCatch #1 {NumberFormatException -> 0x00c2, blocks: (B:31:0x00a1, B:33:0x00a7, B:36:0x00b9, B:38:0x00ac), top: B:30:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void applyPersistedOverlayValues() {
        boolean z;
        boolean z2;
        int i2;
        int i3;
        int findVisualBoostIndex;
        String volume;
        String brightness;
        float parseFloat;
        int findAspectModeIndex;
        String rotation;
        Callback callback;
        Set<String> overlayPersistSet = this.mUiSettings.getOverlayPersistSet();
        if (overlayPersistSet.isEmpty()) {
            return;
        }
        boolean z3 = false;
        if (overlayPersistSet.contains("rotation") && (rotation = this.mUiSettings.getRotation()) != null) {
            z = this.mActivity.getResources().getConfiguration().orientation == 2;
            boolean equals = TOOLBAR_POSITION_LANDSCAPE.equals(rotation);
            if (TOOLBAR_POSITION_PORTRAIT.equals(rotation)) {
                if (!z || (callback = this.mCallback) == null || !callback.shouldSkipInitialPortraitRotation()) {
                    d53 d53Var = new d53(this, 14);
                    if (z) {
                        runWithOverlayRotationGuard(d53Var);
                    } else {
                        d53Var.run();
                    }
                }
            } else if (equals) {
                d53 d53Var2 = new d53(this, 15);
                if (z) {
                    d53Var2.run();
                } else {
                    runWithOverlayRotationGuard(d53Var2);
                }
                z = !z;
            }
            if (overlayPersistSet.contains("scale") || (findAspectModeIndex = findAspectModeIndex(this.mUiSettings.getScale())) < 0) {
                z2 = false;
            } else {
                this.mAspectIndex = findAspectModeIndex;
                updateToolbarIconLabel(this.mBtnScale);
                z2 = true;
            }
            if (overlayPersistSet.contains("brightness") && (brightness = this.mUiSettings.getBrightness()) != null) {
                try {
                    parseFloat = brightness.indexOf(46) < 0 ? Float.parseFloat(brightness) : Integer.parseInt(brightness) / 255.0f;
                    if (parseFloat >= 0.0f) {
                        setBrightness(Math.min(parseFloat, 1.0f));
                    }
                } catch (NumberFormatException unused) {
                }
            }
            if (overlayPersistSet.contains("volume") && (volume = this.mUiSettings.getVolume()) != null) {
                try {
                    this.mAudioManager.setStreamVolume(3, Math.min(Integer.parseInt(volume), this.mMaxVolume), 0);
                    this.mIsMuted = this.mAudioManager.getStreamVolume(3) != 0;
                    updateMuteToggleUi();
                } catch (NumberFormatException unused2) {
                }
            }
            if (overlayPersistSet.contains("visual_boost") && (findVisualBoostIndex = findVisualBoostIndex(this.mUiSettings.getVisualBoost())) >= 0) {
                this.mVisualBoostIndex = findVisualBoostIndex;
                updateToolbarIconLabel(this.mBtnVisualBoost);
                z3 = true;
            }
            if (overlayPersistSet.contains("equalizer")) {
                ensureEqualizer(true, null);
            }
            i2 = -1;
            if (z2 || (r1 = this.mAspectIndex) == 0) {
                int i4 = -1;
            }
            if (z3 && (i3 = this.mVisualBoostIndex) != 0) {
                i2 = i3;
            }
            schedulePersistedOverlayJsApply(i4, i2, z);
        }
        z = false;
        if (overlayPersistSet.contains("scale")) {
        }
        z2 = false;
        if (overlayPersistSet.contains("brightness")) {
            if (brightness.indexOf(46) < 0) {
            }
            if (parseFloat >= 0.0f) {
            }
        }
        if (overlayPersistSet.contains("volume")) {
            this.mAudioManager.setStreamVolume(3, Math.min(Integer.parseInt(volume), this.mMaxVolume), 0);
            this.mIsMuted = this.mAudioManager.getStreamVolume(3) != 0;
            updateMuteToggleUi();
        }
        if (overlayPersistSet.contains("visual_boost")) {
            this.mVisualBoostIndex = findVisualBoostIndex;
            updateToolbarIconLabel(this.mBtnVisualBoost);
            z3 = true;
        }
        if (overlayPersistSet.contains("equalizer")) {
        }
        i2 = -1;
        if (z2) {
        }
        int i42 = -1;
        if (z3) {
            i2 = i3;
        }
        schedulePersistedOverlayJsApply(i42, i2, z);
    }

    private void applyPinchScale(float f) {
        applyPinchScale(f, isZoomedOrPanned());
    }

    public void applyPinchScale(float f, boolean z) {
        View videoContentView = getVideoContentView();
        if (videoContentView != null) {
            videoContentView.animate().scaleX(f).scaleY(f).translationX(this.mPanX).translationY(this.mPanY).setDuration(0L).start();
        }
        syncProgressDurationSeekbarForZoomTransition(z);
        if (z != isZoomedOrPanned() || this.mReleased) {
            updateBottomMediaControlsUi();
        }
    }

    private List<ry> applySubtitleDisplayPositionSettings(List<ry> list) {
        if (list.isEmpty()) {
            return list;
        }
        float f = this.mSubtitleBottomPaddingFraction;
        if (f <= 0.0f) {
            return list;
        }
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < list.size(); i2++) {
            ry ryVar = list.get(i2);
            ry applyBitmapSubtitleBottomPadding = applyBitmapSubtitleBottomPadding(ryVar, f);
            if (applyBitmapSubtitleBottomPadding != ryVar) {
                if (arrayList == null) {
                    arrayList = new ArrayList(list);
                }
                arrayList.set(i2, applyBitmapSubtitleBottomPadding);
            }
        }
        return arrayList != null ? arrayList : list;
    }

    private void applySubtitleDisplaySettings() {
        if (this.mSubtitleView != null) {
            ox0 m4567 = d43.m4567(this.mActivity);
            this.mSubtitleView.setApplyEmbeddedStyles(false);
            this.mSubtitleView.setApplyEmbeddedFontSizes(false);
            this.mSubtitleView.setStyle(new wn(m4567.f10960, m4567.f10967, 0, 0, -1, null));
            int i2 = m4567.f10974;
            SubtitleView subtitleView = this.mSubtitleView;
            if (i2 == 100) {
                subtitleView.m2384();
            } else {
                subtitleView.setFractionalTextSize((i2 * 0.0533f) / 100.0f);
            }
            int dp = dp(m4567.f10989);
            int dp2 = dp(m4567.f10993);
            this.mSubtitleView.setPadding(dp, dp2, dp, dp2);
            updateSubtitleBottomPadding();
        }
    }

    private void applyToolbarFloatingPosition(int i2, int i3) {
        int estimateFloatingToolbarWidth;
        int floatingToolbarLayoutHeight;
        ToolbarMovementBounds toolbarMovementBounds;
        LinearLayout linearLayout = this.mTopBar;
        if (linearLayout == null || !(linearLayout.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        if (!this.mToolbarDragging || (estimateFloatingToolbarWidth = this.mToolbarDragWidth) <= 0) {
            estimateFloatingToolbarWidth = estimateFloatingToolbarWidth();
        }
        if (!this.mToolbarDragging || (floatingToolbarLayoutHeight = this.mToolbarDragHeight) <= 0) {
            floatingToolbarLayoutHeight = getFloatingToolbarLayoutHeight();
        }
        int toolbarMeasuredHeight = floatingToolbarLayoutHeight > 0 ? floatingToolbarLayoutHeight : getToolbarMeasuredHeight();
        if (!this.mToolbarDragging || (toolbarMovementBounds = this.mToolbarDragBounds) == null) {
            toolbarMovementBounds = getToolbarMovementBounds(estimateFloatingToolbarWidth, toolbarMeasuredHeight);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mTopBar.getLayoutParams();
        layoutParams.width = estimateFloatingToolbarWidth;
        layoutParams.height = floatingToolbarLayoutHeight;
        layoutParams.gravity = 51;
        layoutParams.leftMargin = isToolbarSidePosition() ? clamp(i2, toolbarMovementBounds.minLeft, toolbarMovementBounds.maxLeft) : 0;
        layoutParams.topMargin = isToolbarSidePosition() ? getToolbarLockedVerticalPosition(toolbarMovementBounds) : clamp(i3, toolbarMovementBounds.minTop, toolbarMovementBounds.maxTop);
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = 0;
        j21 safeInsets = getSafeInsets();
        updateToolbarPadding(safeInsets);
        this.mTopBar.setLayoutParams(layoutParams);
        applyOverlayButtonInsets(this.mLockButton, safeInsets);
        applyOverlayButtonInsets(this.mExpandButton, safeInsets);
        updateBottomBarMargins(safeInsets);
        TextView textView = this.mActionFeedback;
        if (textView == null || textView.getVisibility() != 0) {
            return;
        }
        updateActionFeedbackPosition();
    }

    private void applyToolbarPositionForCurrentOrientation() {
        int toolbarPositionOrientation = getToolbarPositionOrientation();
        this.mToolbarPositionOrientation = toolbarPositionOrientation;
        if (this.mToolbarDragEnabled) {
            ToolbarOrientationState toolbarOrientationState = getToolbarOrientationState(toolbarPositionOrientation);
            if (toolbarOrientationState.custom) {
                this.mToolbarCustomOffsetRatio = toolbarOrientationState.offset;
                this.mToolbarCustomPosition = true;
                this.mToolbarFloatingLayoutNeedsReflow = true;
                this.mPendingPersistedToolbarPositionClamp = true;
                return;
            }
        }
        this.mToolbarCustomPosition = false;
        this.mToolbarCustomOffsetRatio = 0.0f;
        this.mPendingPersistedToolbarPositionClamp = false;
        clearToolbarPositionClampPreDrawListener();
    }

    private void applyToolbarPositionForCurrentParentIfNeeded() {
        if (this.mToolbarDragging || getToolbarPositionOrientation() == this.mToolbarPositionOrientation) {
            return;
        }
        applyToolbarPositionForCurrentOrientation();
        this.mToolbarFloatingLayoutNeedsReflow = true;
        applyToolbarPositionLayout();
    }

    private void applyToolbarPositionLayout() {
        int i2;
        if (this.mTopBar != null) {
            if (this.mToolbarCustomPosition) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(estimateFloatingToolbarWidth(), (-2) >> (isToolbarSidePosition() ? 1 : 0));
                layoutParams.gravity = 51;
                this.mTopBar.setLayoutParams(layoutParams);
            } else {
                int effectiveToolbarPosition = getEffectiveToolbarPosition();
                int i3 = (effectiveToolbarPosition == 1 || effectiveToolbarPosition == 2) ? 1 : 0;
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((-1) << i3, (-2) >> i3);
                if (effectiveToolbarPosition != 1) {
                    if (effectiveToolbarPosition != 2) {
                        i2 = effectiveToolbarPosition == 3 ? 83 : 53;
                    }
                    layoutParams2.gravity = i2;
                    this.mTopBar.setLayoutParams(layoutParams2);
                }
                layoutParams2.gravity = 51;
                this.mTopBar.setLayoutParams(layoutParams2);
            }
            updateInsetsLayout();
        }
    }

    private void applyVisualBoost(final int i2, final boolean z) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.evaluateJavascript(buildVisualBoostJs(VISUAL_BOOST_FILTERS[i2]), new ValueCallback() { // from class: i.n53
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    VideoPlayerOverlay.this.lambda$applyVisualBoost$88(z, i2, (String) obj);
                }
            });
        }
    }

    private boolean areControlsActuallyVisible() {
        LinearLayout linearLayout;
        if (this.mToolbarCollapsed) {
            View view = this.mExpandButton;
            if (view == null || view.getVisibility() != 0) {
                return false;
            }
        } else {
            LinearLayout linearLayout2 = this.mTopBar;
            if (linearLayout2 == null || linearLayout2.getVisibility() != 0 || this.mTopBar.getAlpha() <= 0.05f) {
                return false;
            }
            if (this.mHasActiveVideo && shouldShowBottomMediaControls() && ((linearLayout = this.mBottomBar) == null || linearLayout.getVisibility() != 0 || this.mBottomBar.getAlpha() <= 0.05f)) {
                return false;
            }
        }
        return true;
    }

    private void bindLongPressLabel(View view, String str) {
        if (view != null) {
            view.setOnLongClickListener(new rj(2, this, str));
        }
    }

    private static float bitmapCueLineFraction(float f, int i2, float f2) {
        return i2 == 2 ? f + f2 : i2 == 1 ? f + (f2 / 2.0f) : f;
    }

    private static float bitmapCueTopFraction(float f, int i2, float f2) {
        if (i2 != 2) {
            if (i2 != 1) {
                return f;
            }
            f2 /= 2.0f;
        }
        return f - f2;
    }

    private void bringOverlayToFrontForControls() {
        animate().cancel();
        setVisibility(0);
        setClickable(true);
        setFocusable(true);
        bringToFrontIfNeeded(this);
        setElevation(10001.0f);
        setTranslationZ(10001.0f);
        invalidate();
    }

    private static void bringToFrontIfNeeded(View view) {
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            if (((ViewGroup) parent).getChildAt(r0.getChildCount() - 1) != view) {
                view.bringToFront();
            }
        }
    }

    private String buildAspectJS(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = rz0.O;
        StringBuilder m10437 = zw1.m10437("(function(){return window._idmSetAspectRatio('", str, "','", str2, "',");
        m10437.append(str3 != null ? f30.m5288("'", str3, "'") : "null");
        m10437.append(",");
        return vs1.m9757(m10437, str4 != null ? f30.m5288("'", str4, "'") : "null", ")})()");
    }

    private String buildLoopJavascript(boolean z) {
        StringBuilder sb = new StringBuilder("(function(){ function query(){try{var qs=window._idmQueryVideoState;if(typeof qs==='function')return qs();}catch(e){return {error:String((e&&e.message)||e)};}return null;} function pick(state){var videos=state&&state.videos;if(!videos||!videos.length)return null;var video=videos[0];for(var i=0;i<videos.length;i++){if(videos[i]&&videos[i].commandTarget)return videos[i];}for(var j=0;j<videos.length;j++){if(videos[j]&&videos[j].fs){video=videos[j];break;}}return video;} var beforeState=query();var beforeVideo=pick(beforeState); if(!beforeVideo)return JSON.stringify({result:'missing-video',desired:null,beforeLoop:null,loop:null,reportedLoop:null,error:'missing-video'}); var beforeLoop=!!beforeVideo.loop; var desired=");
        sb.append(z ? "!beforeLoop" : "null");
        sb.append("; var result=");
        sb.append(z ? "null" : "'snapshot'");
        sb.append(";");
        return vs1.m9757(sb, z ? " try{var fn=window._idmVideoCommand;if(typeof fn==='function') result=fn('loop',{v:desired,overlay:true});else result='missing-command';}catch(e){result='error:'+((e&&e.message)||e);}" : "", " var state=query();var video=pick(state);var reportedLoop=video?!!video.loop:null; var effectiveLoop=reportedLoop; return JSON.stringify({result:result,desired:desired,beforeLoop:beforeLoop,loop:effectiveLoop,reportedLoop:reportedLoop,playing:video?!!video.playing:null,provider:video?(video.provider||''):'',type:video?(video.type||''):'',frameId:video?(video.frameId||''):'',eid:video?(video.eid||''):''});})()");
    }

    private String buildLoopSnapshotJavascript() {
        return buildLoopJavascript(false);
    }

    private String buildLoopToggleJavascript() {
        return buildLoopJavascript(true);
    }

    private String buildVideoDetailsContent(String str, String str2, String str3, long j, int i2, int i3) {
        String string = this.mActivity.getString(R.string.overlay_value_unavailable);
        StringBuilder sb = new StringBuilder();
        sb.append(this.mActivity.getString(R.string.hint_title));
        sb.append(":\n");
        if (TextUtils.isEmpty(str)) {
            str = string;
        }
        sb.append(str);
        sb.append("\n\n");
        sb.append(this.mActivity.getString(R.string.hint_url));
        sb.append(":\n");
        if (TextUtils.isEmpty(str2)) {
            str2 = string;
        }
        sb.append(str2);
        sb.append("\n\n");
        sb.append(this.mActivity.getString(R.string.referer));
        sb.append(":\n");
        if (TextUtils.isEmpty(str3)) {
            str3 = string;
        }
        sb.append(str3);
        if (this.mHasActiveVideo) {
            if (this.mIsLive) {
                string = this.mActivity.getString(R.string.overlay_live);
            } else if (j > 0) {
                string = formatTime(j);
            }
            sb.append("\n\n");
            sb.append(this.mActivity.getString(R.string.overlay_duration));
            sb.append(": ");
            sb.append(string);
            if (i2 > 0 && i3 > 0) {
                sb.append("\n\n");
                sb.append(this.mActivity.getString(R.string.overlay_resolution));
                sb.append(": ");
                sb.append(i2);
                sb.append(TOOLBAR_POSITION_X);
                sb.append(i3);
            }
        }
        return sb.toString();
    }

    private String buildVisualBoostJs(String str) {
        LinkedHashMap linkedHashMap = rz0.O;
        return f30.m5288("(function(){return window._idmSetVisualBoost('", str, "')})()");
    }

    public boolean canSeek() {
        return this.mHasActiveVideo && (!this.mIsLive ? this.mLastDurationMs <= 0 : this.mSeekWindowEndMs <= this.mSeekWindowStartMs);
    }

    private void cancelSubtitleLoad() {
        this.mSubtitleLoadGeneration++;
        PendingSubtitleTrack pendingSubtitleTrack = this.mPendingSubtitleTrack;
        if (pendingSubtitleTrack != null) {
            pendingSubtitleTrack.cancel();
        }
        Future<?> future = this.mSubtitleLoadTask;
        if (future != null) {
            future.cancel(true);
        }
        CancellationSignal cancellationSignal = this.mSubtitleLoadCancellation;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        finishSubtitleLoad();
        if (this.mReleased) {
            return;
        }
        restartAutoHide();
    }

    private void cancelTouchesForPip() {
        MotionEvent obtainCancelEvent;
        if (this.mOverlayChromeTouchActive) {
            this.mOverlayChromeTouchActive = false;
            obtainCancelEvent = obtainCancelEvent();
            try {
                super.dispatchTouchEvent(obtainCancelEvent);
            } finally {
                obtainCancelEvent.recycle();
            }
        }
        if (this.mUnderlyingTouchOpen) {
            obtainCancelEvent = obtainCancelEvent();
            dispatchForwardedTouchToUnderlying(obtainCancelEvent);
        }
    }

    private void cancelUnderlyingTouchForOverlayGesture(MotionEvent motionEvent, String str) {
        if (this.mUnderlyingTouchCanceled) {
            return;
        }
        this.mUnderlyingTouchCanceled = true;
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        try {
            obtain.setAction(3);
            dispatchForwardedTouchToUnderlying(obtain);
        } finally {
            obtain.recycle();
        }
    }

    private static float clamp(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    private int clamp(int i2, int i3, int i4) {
        return Math.min(Math.max(i2, i3), i4);
    }

    private void clampPendingPersistedToolbarPosition() {
        clampPendingPersistedToolbarPositionNow();
    }

    public boolean clampPendingPersistedToolbarPositionNow() {
        if (!this.mPendingPersistedToolbarPositionClamp) {
            clearToolbarPositionClampPreDrawListener();
            return false;
        }
        if (this.mToolbarDragHandleTouchActive && !this.mToolbarDragging) {
            return false;
        }
        if (this.mToolbarDragging || !this.mToolbarCustomPosition) {
            clearPendingToolbarPositionClamp();
            return false;
        }
        if (this.mTopBar == null || getToolbarParentWidth() <= 0 || getToolbarParentHeight() <= 0) {
            return false;
        }
        int width = this.mTopBar.getWidth();
        int height = this.mTopBar.getHeight();
        if (width <= 0 || height <= 0 || !(this.mTopBar.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return false;
        }
        ToolbarMovementBounds toolbarMovementBounds = getToolbarMovementBounds(width, height);
        int toolbarCustomLeft = getToolbarCustomLeft(toolbarMovementBounds);
        int toolbarCustomTop = getToolbarCustomTop(toolbarMovementBounds);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mTopBar.getLayoutParams();
        boolean z = (layoutParams.leftMargin == toolbarCustomLeft && layoutParams.topMargin == toolbarCustomTop && layoutParams.width == estimateFloatingToolbarWidth() && layoutParams.height == getFloatingToolbarLayoutHeight() && layoutParams.gravity == 51) ? false : true;
        if (z) {
            applyToolbarFloatingPosition(toolbarCustomLeft, toolbarCustomTop);
        }
        this.mPendingPersistedToolbarPositionClamp = false;
        clearToolbarPositionClampPreDrawListener();
        return z;
    }

    public long clampSeekPositionMs(long j) {
        long j2;
        boolean z = this.mIsLive;
        long j3 = z ? this.mSeekWindowStartMs : 0L;
        if (z) {
            j2 = this.mSeekWindowEndMs;
        } else {
            long j4 = this.mLastDurationMs;
            j2 = j4 > 0 ? j4 : Long.MAX_VALUE;
        }
        return Math.max(j3, Math.min(j2, j));
    }

    private void clearPendingToolbarPositionClamp() {
        this.mPendingPersistedToolbarPositionClamp = false;
        clearToolbarPositionClampPreDrawListener();
    }

    private void clearProgressDurationSeekbarZoomOverride() {
        if (this.mProgressDurationSeekbarVisibleForZoom) {
            this.mProgressDurationSeekbarVisibleForZoom = false;
            updateProgressDurationSeekbarToggleUi();
        }
    }

    private void clearSubtitleState() {
        this.mSelectedSubtitle = null;
        SubtitleView subtitleView = this.mSubtitleView;
        this.mSubtitleView = null;
        this.mSubtitleRendererHasBitmap = false;
        try {
            cancelSubtitleLoad();
            PopupWindow popupWindow = this.mSubtitlePopup;
            if (popupWindow != null) {
                popupWindow.dismiss();
                this.mSubtitlePopup = null;
            }
            if (subtitleView != null) {
                try {
                    removeView(subtitleView);
                } catch (Throwable th) {
                    th = th;
                    for (LoadedSubtitle loadedSubtitle : this.mLoadedSubtitles) {
                        ej0.m5152(loadedSubtitle.cacheKey);
                        loadedSubtitle.track.close();
                    }
                    this.mLoadedSubtitles.clear();
                    throw th;
                }
            }
            for (LoadedSubtitle loadedSubtitle2 : this.mLoadedSubtitles) {
                ej0.m5152(loadedSubtitle2.cacheKey);
                loadedSubtitle2.track.close();
            }
            this.mLoadedSubtitles.clear();
        } catch (Throwable th2) {
            th = th2;
            if (subtitleView != null) {
                try {
                    removeView(subtitleView);
                } catch (Throwable th3) {
                    th = th3;
                    for (LoadedSubtitle loadedSubtitle3 : this.mLoadedSubtitles) {
                        ej0.m5152(loadedSubtitle3.cacheKey);
                        loadedSubtitle3.track.close();
                    }
                    this.mLoadedSubtitles.clear();
                    throw th;
                }
            }
            for (LoadedSubtitle loadedSubtitle4 : this.mLoadedSubtitles) {
                ej0.m5152(loadedSubtitle4.cacheKey);
                loadedSubtitle4.track.close();
            }
        }
    }

    private void clearToolbarCustomPositions() {
        this.mPortraitToolbarPosition.clearCustomPosition();
        this.mLandscapeToolbarPosition.clearCustomPosition();
    }

    private void clearToolbarDragState() {
        this.mToolbarDragging = false;
        this.mToolbarDragHandleTouchActive = false;
        this.mToolbarDragWidth = 0;
        this.mToolbarDragHeight = 0;
        this.mToolbarDragBounds = null;
    }

    private void clearToolbarPositionClampPreDrawListener() {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.mToolbarPositionClampPreDrawListener;
        if (onPreDrawListener != null) {
            removeWindowPreDrawListener(onPreDrawListener);
        }
        this.mToolbarPositionClampPreDrawListener = null;
    }

    private void clearToolbarViewportPreDrawListener() {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.mToolbarViewportPreDrawListener;
        if (onPreDrawListener != null) {
            removeWindowPreDrawListener(onPreDrawListener);
        }
        this.mToolbarViewportPreDrawListener = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (r0 == 3) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean consumeLockedNonChromeTouch(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        this.mLockedTapHandled = false;
        this.mLockedGestureDetector.onTouchEvent(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                if (!this.mLockedTapHandled) {
                    toggleControls();
                }
            }
        }
        resetForwardedGestureState();
        this.mPinching = false;
        return true;
    }

    public void continueLongPressSeek() {
        if (this.mLongPressSeeking) {
            if (this.mReleased || this.mLocked || this.mInPictureInPictureMode || !this.mHasActiveVideo || ((this.mIsLive && !canSeek()) || !hasWindowFocus())) {
                stopLongPressSeek();
                return;
            }
            long clampSeekPositionMs = clampSeekPositionMs((this.mLongPressSeekDirection * getLongPressSeekStepMs(SystemClock.uptimeMillis() - this.mLongPressSeekStartUptimeMs, d43.m4567(this.mActivity).f10946)) + this.mLongPressSeekTargetMs);
            if (clampSeekPositionMs != this.mLongPressSeekTargetMs) {
                this.mLongPressSeekTargetMs = clampSeekPositionMs;
                seekTo(clampSeekPositionMs);
            }
            showSeekFeedback(this.mLongPressSeekOriginMs, clampSeekPositionMs);
            if (clampSeekPositionMs(this.mLongPressSeekDirection + clampSeekPositionMs) != clampSeekPositionMs) {
                this.mHandler.postDelayed(this.mLongPressSeekRunnable, LONG_PRESS_SEEK_TICK_MS);
            }
        }
    }

    private String decodeJavascriptString(String str) {
        if (str == null) {
            return "";
        }
        String trim = str.trim();
        if (trim.startsWith("\"") && trim.endsWith("\"") && trim.length() >= 2) {
            trim = trim.substring(1, trim.length() - 1).replace("\\\"", "\"").replace("\\\\", "\\");
        }
        return !"null".equalsIgnoreCase(trim) ? trim : "";
    }

    private void detachFromParent(View view) {
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) view.getParent()).removeView(view);
    }

    private void dismissOverlayPopups() {
        this.mEqualizerOnReady = null;
        mi1 mi1Var = this.mSubtitleDelayDialog;
        if (mi1Var != null) {
            mi1Var.dismiss();
            this.mSubtitleDelayDialog = null;
        }
        mi1 mi1Var2 = this.mJumpToTimeDialog;
        if (mi1Var2 != null) {
            mi1Var2.dismiss();
            this.mJumpToTimeDialog = null;
        }
        if (this.mSubtitleLoadingDialog != null) {
            cancelSubtitleLoad();
        }
        mi1 mi1Var3 = this.mCustomSpeedDialog;
        if (mi1Var3 != null) {
            mi1Var3.dismiss();
            this.mCustomSpeedDialog = null;
        }
        PopupWindow popupWindow = this.mEqualizerPopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
            this.mEqualizerPopup = null;
        }
        mi1 mi1Var4 = this.mVideoDetailsDialog;
        if (mi1Var4 != null) {
            mi1Var4.dismiss();
            this.mVideoDetailsDialog = null;
        }
        PopupWindow popupWindow2 = this.mSpeedPopup;
        if (popupWindow2 != null) {
            popupWindow2.dismiss();
            this.mSpeedPopup = null;
        }
        PopupWindow popupWindow3 = this.mAspectPopup;
        if (popupWindow3 != null) {
            popupWindow3.dismiss();
            this.mAspectPopup = null;
        }
        PopupWindow popupWindow4 = this.mVisualBoostPopup;
        if (popupWindow4 != null) {
            popupWindow4.dismiss();
            this.mVisualBoostPopup = null;
        }
        PopupWindow popupWindow5 = this.mSubtitlePopup;
        if (popupWindow5 != null) {
            popupWindow5.dismiss();
            this.mSubtitlePopup = null;
        }
    }

    private boolean dispatchForwardedTouchToUnderlying(MotionEvent motionEvent) {
        Callback callback = this.mCallback;
        if (callback == null) {
            return false;
        }
        boolean dispatchForwardedTouchEvent = callback.dispatchForwardedTouchEvent(motionEvent);
        noteUnderlyingTouch(motionEvent.getActionMasked());
        return dispatchForwardedTouchEvent;
    }

    public int dp(int i2) {
        return (int) TypedValue.applyDimension(1, i2, this.mActivity.getResources().getDisplayMetrics());
    }

    private void ensureEqualizer(boolean z, Runnable runnable) {
        if (this.mReleased) {
            return;
        }
        if (!this.mEqualizers.isEmpty()) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (runnable != null) {
            this.mEqualizerOnReady = runnable;
        }
        if (this.mEqualizerInitializing) {
            return;
        }
        if (this.mUiSettings.shouldPersist("equalizer")) {
            this.mEqEnabled = this.mUiSettings.isEqEnabled();
            this.mEqLoudnessGain = this.mUiSettings.getEqLoudnessGain();
            this.mEqPresetIndex = this.mUiSettings.getEqPresetIndex();
            int[] eqCustomLevels = this.mUiSettings.getEqCustomLevels();
            if (eqCustomLevels != null) {
                int length = eqCustomLevels.length;
                this.mEqCustomLevels = new short[length];
                for (int i2 = 0; i2 < length; i2++) {
                    this.mEqCustomLevels[i2] = (short) eqCustomLevels[i2];
                }
            }
        }
        if (!z || this.mEqEnabled) {
            this.mEqualizerInitializing = true;
            p7.m8078().m8122(new d53(this, 18));
        }
    }

    private int estimateFloatingToolbarHeight() {
        int dp;
        int toolbarActionItemHeight = getToolbarActionItemHeight();
        if (isToolbarSidePosition()) {
            dp = getToolbarAvailableHeight();
        } else {
            if (!this.mToolbarSingleLineScrollEnabled) {
                int floatingToolbarIconCount = getFloatingToolbarIconCount();
                int floatingToolbarIconsPerRow = getFloatingToolbarIconsPerRow(floatingToolbarIconCount);
                ImageView imageView = this.mBtnBack;
                int i2 = (imageView == null || imageView.getVisibility() == 8) ? 0 : 1;
                j21 horizontalToolbarPadding = getHorizontalToolbarPadding(getSafeInsets());
                int toolbarLayoutWidth = (getToolbarLayoutWidth() - horizontalToolbarPadding.f7524) - horizontalToolbarPadding.f7525;
                return Math.max(toolbarActionItemHeight, ((Math.max(0, floatingToolbarIconCount - i2) > getFirstRowActionCapacity(toolbarLayoutWidth, i2 != 0 ? getToolbarItemWidth(this.mBtnBack) : 0, i2, floatingToolbarIconsPerRow) ? 1 + ((int) Math.ceil((r1 - r4) / getLaterRowActionCapacity(r4, floatingToolbarIconsPerRow))) : 1) * toolbarActionItemHeight) + dp(16));
            }
            dp = dp(16) + toolbarActionItemHeight;
        }
        return Math.max(toolbarActionItemHeight, dp);
    }

    private int estimateFloatingToolbarWidth() {
        int dp = dp(40);
        if (isToolbarSidePosition()) {
            return Math.max(dp, ((this.mToolbarSingleLineScrollEnabled ? 1 : Math.max(1, (int) Math.ceil(getSideToolbarItemCount() / getSideToolbarIconsPerColumn()))) * getToolbarActionItemWidth()) + dp(8));
        }
        return Math.max(dp, getToolbarLayoutWidth());
    }

    private int findAspectModeIndex(String str) {
        if (str == null) {
            return -1;
        }
        for (int i2 = 0; i2 < ASPECT_MODES.length; i2++) {
            if (ASPECT_MODE_KEYS[i2].equals(str) || ASPECT_MODE_LEGACY_VALUES[i2].equals(str) || getAspectModeLabel(i2).equals(str)) {
                return i2;
            }
        }
        return -1;
    }

    private LoadedSubtitle findLoadedSubtitleByUri(Uri uri) {
        for (LoadedSubtitle loadedSubtitle : this.mLoadedSubtitles) {
            if (loadedSubtitle.uri.equals(uri)) {
                return loadedSubtitle;
            }
        }
        return null;
    }

    private int findVisualBoostIndex(String str) {
        if (str == null) {
            return -1;
        }
        for (int i2 = 0; i2 < VISUAL_BOOST_FILTERS.length; i2++) {
            if (VISUAL_BOOST_KEYS[i2].equals(str) || getVisualBoostLabel(i2).equals(str)) {
                return i2;
            }
        }
        return -1;
    }

    private void finishAdditiveVerticalGesture() {
        persistVerticalGestureValue();
        resetForwardedGestureState();
        restartAutoHide();
    }

    /* renamed from: finishEqualizerInitialization */
    public void lambda$ensureEqualizer$75(List<Pair<Equalizer, LoudnessEnhancer>> list) {
        this.mEqualizerInitializing = false;
        if (this.mReleased) {
            releaseEqualizers(list);
            return;
        }
        this.mEqualizers.addAll(list);
        try {
            for (Pair<Equalizer, LoudnessEnhancer> pair : this.mEqualizers) {
                Equalizer key = pair.getKey();
                int i2 = this.mEqPresetIndex;
                if (i2 < 0 || i2 >= key.getNumberOfPresets()) {
                    this.mEqPresetIndex = -1;
                    short s = 0;
                    while (s < key.getNumberOfBands()) {
                        short[] sArr = this.mEqCustomLevels;
                        key.setBandLevel(s, (sArr == null || s >= sArr.length) ? (short) 0 : sArr[s]);
                        s = (short) (s + 1);
                    }
                } else {
                    key.usePreset((short) this.mEqPresetIndex);
                }
                key.setEnabled(this.mEqEnabled);
                LoudnessEnhancer value = pair.getValue();
                if (value != null) {
                    value.setTargetGain(this.mEqLoudnessGain);
                    value.setEnabled(this.mEqEnabled && this.mEqLoudnessGain > 0);
                }
            }
        } catch (RuntimeException unused) {
            releaseEqualizers(this.mEqualizers);
            this.mEqualizers.clear();
        }
        Runnable runnable = this.mEqualizerOnReady;
        this.mEqualizerOnReady = null;
        if (runnable != null) {
            runnable.run();
        }
    }

    private void finishSubtitleLoad() {
        PendingSubtitleTrack pendingSubtitleTrack = this.mPendingSubtitleTrack;
        if (pendingSubtitleTrack != null) {
            pendingSubtitleTrack.cancel();
        }
        this.mSubtitleLoadTask = null;
        this.mSubtitleLoadCancellation = null;
        this.mPendingSubtitleTrack = null;
        mi1 mi1Var = this.mSubtitleLoadingDialog;
        if (mi1Var != null) {
            mi1Var.dismiss();
            this.mSubtitleLoadingDialog = null;
        }
    }

    private String formatSubtitleDelay(long j) {
        return this.mActivity.getString(R.string.overlay_subtitle_delay, String.format(Locale.getDefault(), "%+.3f", Double.valueOf(j / 1000.0d)));
    }

    public static String formatTime(long j) {
        if (j < 0) {
            j = 0;
        }
        long j2 = j / 1000;
        long j3 = j2 / Utils.AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS;
        long j4 = (j2 % Utils.AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS) / 60;
        long j5 = j2 % 60;
        return j3 > 0 ? String.format(Locale.ROOT, "%d:%02d:%02d", Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5)) : String.format(Locale.ROOT, "%02d:%02d", Long.valueOf(j4), Long.valueOf(j5));
    }

    private Rect getActionFeedbackAnchorRect(int i2, int i3, int i4, int i5) {
        View view;
        View view2 = isFeedbackAnchorVisible(this.mTopBar) ? this.mTopBar : isFeedbackAnchorVisible(this.mLockButton) ? this.mLockButton : isFeedbackAnchorVisible(this.mExpandButton) ? this.mExpandButton : null;
        if (view2 == null && this.mLocked && (view = this.mLockButton) != null) {
            return getHiddenOverlayButtonAnchorRect(view, i2, i3, i4, i5);
        }
        if (view2 != null) {
            return new Rect(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
        }
        int max = (Math.max(0, i4 - i2) / 2) + i2;
        int max2 = (Math.max(0, i5 - i3) / 2) + i3;
        return new Rect(max, max2, max, max2);
    }

    public String getAspectModeLabel(int i2) {
        return this.mActivity.getString(ASPECT_MODE_LABEL_RES_IDS[i2]);
    }

    private long getAutoHideDelayMs() {
        long j = d43.m4567(this.mActivity).f10945 * 1000;
        return ((AccessibilityManager) this.mActivity.getSystemService("accessibility")) != null ? Math.max(j, r4.getRecommendedTimeoutMillis((int) Math.min(2147483647L, j), 7)) : j;
    }

    private j21 getBackAnchorMargins(j21 j21Var) {
        j21 horizontalToolbarPadding = getHorizontalToolbarPadding(j21Var);
        j21 toolbarSafeInsets = getToolbarSafeInsets(j21Var);
        return j21.m6189(Math.max(horizontalToolbarPadding.f7524, toolbarSafeInsets.f7524), 0, Math.max(horizontalToolbarPadding.f7525, toolbarSafeInsets.f7525), 0);
    }

    private int getBottomSeekBarProgressColor() {
        if (hasCustomOverlayHudPalette()) {
            return getOverlayAccentColor();
        }
        return -1;
    }

    private int getBottomSeekBarTrackColor() {
        if (!hasCustomOverlayHudPalette() || d43.m4712(getOverlayHudBackgroundColor(false), false)) {
            return BOTTOM_SEEKBAR_BACKGROUND_COLOR;
        }
        return 1711276032;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x002a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int getBrightnessScale(int i2) {
        Object invoke;
        int i3 = this.mBrightnessMax;
        if (i3 <= 0) {
            try {
                invoke = PowerManager.class.getMethod("getMaximumScreenBrightnessSetting", null).invoke((PowerManager) this.mActivity.getSystemService("power"), null);
            } catch (Throwable unused) {
            }
            if (invoke instanceof Integer) {
                i3 = ((Integer) invoke).intValue();
                if (i3 <= 0) {
                    try {
                        Resources resources = this.mActivity.getResources();
                        int identifier = resources.getIdentifier("config_screenBrightnessSettingMaximum", "integer", "android");
                        if (identifier != 0) {
                            i3 = resources.getInteger(identifier);
                        }
                    } catch (Exception unused2) {
                    }
                }
                if (i3 <= 0) {
                    i3 = 255;
                }
                this.mBrightnessMax = i3;
            }
            i3 = 0;
            if (i3 <= 0) {
            }
            if (i3 <= 0) {
            }
            this.mBrightnessMax = i3;
        }
        if (i2 > i3) {
            String[] strArr = {"sys.oplus.multibrightness", "sys.oppo.multibrightness"};
            int i4 = 0;
            for (int i5 = 0; i5 < 2; i5++) {
                try {
                    Object invoke2 = Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, strArr[i5], 0);
                    if (invoke2 instanceof Integer) {
                        i4 = Math.max(i4, ((Integer) invoke2).intValue());
                    }
                } catch (Exception unused3) {
                }
            }
            i3 = i4 >= i2 ? i4 : (int) ((1 << (64 - Long.numberOfLeadingZeros(i2))) - 1);
            this.mBrightnessMax = i3;
        }
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        if (r2 != (-2.0f)) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float[] getBrightnessSettingRange() {
        float f;
        float f2;
        Resources resources = this.mActivity.getResources();
        try {
            f = getFrameworkFloat(resources, "config_screenBrightnessSettingMinimumFloat");
            f2 = getFrameworkFloat(resources, "config_screenBrightnessSettingMaximumFloat");
            float frameworkFloat = getFrameworkFloat(resources, "config_screenBrightnessSettingDefaultFloat");
            if (f != -2.0f) {
                if (f2 != -2.0f) {
                }
            }
        } catch (Exception unused) {
        }
        f = Float.NaN;
        f2 = Float.NaN;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            f = getIntegerBrightnessSetting(resources, "config_screenBrightnessSettingMinimum", 10);
            f2 = getIntegerBrightnessSetting(resources, "config_screenBrightnessSettingMaximum", 255);
        }
        float max = Math.max(0.0f, Math.min(1.0f, f));
        return new float[]{max, Math.max(max, Math.min(1.0f, f2))};
    }

    private float getCurrentBrightness() {
        float f = this.mActivity.getWindow().getAttributes().screenBrightness;
        return f >= 0.0f ? Math.min(f, 1.0f) : getPhoneBrightness();
    }

    private int getCurrentToolbarCustomLeftMargin() {
        LinearLayout linearLayout = this.mTopBar;
        if (linearLayout != null && (linearLayout.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return ((FrameLayout.LayoutParams) this.mTopBar.getLayoutParams()).leftMargin;
        }
        return getToolbarCustomLeft(getToolbarMovementBounds(estimateFloatingToolbarWidth(), Math.max(dp(40), getFloatingToolbarPlacementHeight())));
    }

    private int getCurrentToolbarCustomTopMargin() {
        LinearLayout linearLayout = this.mTopBar;
        if (linearLayout != null && (linearLayout.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return ((FrameLayout.LayoutParams) this.mTopBar.getLayoutParams()).topMargin;
        }
        return getToolbarCustomTop(getToolbarMovementBounds(estimateFloatingToolbarWidth(), Math.max(dp(40), getFloatingToolbarPlacementHeight())));
    }

    private int getEffectiveToolbarPosition() {
        return getToolbarOrientationState(this.mToolbarPositionOrientation).position;
    }

    private Integer getExactJsonInteger(JSONObject jSONObject, String str) {
        Object opt = jSONObject.opt(str);
        if (!(opt instanceof Number)) {
            return null;
        }
        double doubleValue = ((Number) opt).doubleValue();
        if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue) || doubleValue != Math.rint(doubleValue) || doubleValue < -2.147483648E9d || doubleValue > 2.147483647E9d) {
            return null;
        }
        return Integer.valueOf((int) doubleValue);
    }

    private int getFirstRowActionCapacity(int i2, int i3, int i4, int i5) {
        int max = Math.max(0, (i2 - i3) / getToolbarActionItemWidth());
        return max <= 0 ? Math.max(0, Math.max(1, i5) - i4) : max;
    }

    private int getFloatingToolbarIconCount() {
        ImageView imageView = this.mBtnBack;
        int i2 = (imageView == null || imageView.getVisibility() == 8) ? 0 : 1;
        Iterator<View> it = getVisibleTopBarIcons().iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                i2++;
            }
        }
        ImageView imageView2 = this.mBtnResetToolbar;
        if (imageView2 != null && imageView2.getVisibility() != 8) {
            i2++;
        }
        return Math.max(1, i2);
    }

    private int getFloatingToolbarIconsPerRow(int i2) {
        int max = Math.max(1, i2);
        int toolbarActionItemWidth = getToolbarActionItemWidth();
        int toolbarActionItemHeight = getToolbarActionItemHeight();
        j21 horizontalToolbarPadding = getHorizontalToolbarPadding(getSafeInsets());
        int max2 = Math.max(toolbarActionItemWidth, (getToolbarLayoutWidth() - horizontalToolbarPadding.f7524) - horizontalToolbarPadding.f7525);
        int max3 = Math.max(toolbarActionItemHeight, getToolbarAvailableHeight() - dp(16));
        int max4 = Math.max(1, max2 / toolbarActionItemWidth);
        return Math.max(1, Math.min(max, Math.min(max4, Math.max(Math.max(1, (int) Math.ceil(max / Math.max(1, max3 / toolbarActionItemHeight))), Math.min(max, max4)))));
    }

    private int getFloatingToolbarLayoutHeight() {
        if (!isToolbarSidePosition()) {
            return -2;
        }
        int toolbarAvailableHeight = getToolbarAvailableHeight();
        if (toolbarAvailableHeight <= 0) {
            return -1;
        }
        return toolbarAvailableHeight;
    }

    private int getFloatingToolbarPlacementHeight() {
        LinearLayout linearLayout = this.mTopBar;
        if (linearLayout != null) {
            if (linearLayout.isLayoutRequested() && !isToolbarSidePosition() && getToolbarParentHeight() > 0) {
                this.mTopBar.measure(View.MeasureSpec.makeMeasureSpec(estimateFloatingToolbarWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getToolbarParentHeight(), Integer.MIN_VALUE));
                if (this.mTopBar.getMeasuredHeight() > 0) {
                    return this.mTopBar.getMeasuredHeight();
                }
            }
            int height = this.mTopBar.getHeight();
            if (height > 0) {
                return height;
            }
        }
        return estimateFloatingToolbarHeight();
    }

    private static float getFrameworkFloat(Resources resources, String str) {
        int identifier = resources.getIdentifier(str, "dimen", "android");
        if (identifier != 0) {
            return resources.getFloat(identifier);
        }
        throw new Resources.NotFoundException(str);
    }

    private long getGestureSeekPositionMs(float f) {
        return clampSeekPositionMs(this.mSeekGestureStartMs + ((int) ((f / Math.max(1, getWidth())) * this.mSeekGestureRangeMs)));
    }

    private Rect getHiddenOverlayButtonAnchorRect(View view, int i2, int i3, int i4, int i5) {
        int overlayButtonDimension = getOverlayButtonDimension(view, true);
        int overlayButtonDimension2 = getOverlayButtonDimension(view, false);
        int left = view.getLeft();
        int top = view.getTop();
        if (view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            left = (Gravity.getAbsoluteGravity(layoutParams.gravity, getLayoutDirection()) & 7) == 5 ? (getToolbarParentWidth() - layoutParams.rightMargin) - overlayButtonDimension : layoutParams.leftMargin;
            top = layoutParams.topMargin;
        }
        int clamp = clamp(left, i2, Math.max(i2, i4 - overlayButtonDimension));
        int clamp2 = clamp(top, i3, Math.max(i3, i5 - overlayButtonDimension2));
        return new Rect(clamp, clamp2, overlayButtonDimension + clamp, overlayButtonDimension2 + clamp2);
    }

    private j21 getHorizontalToolbarPadding(j21 j21Var) {
        j21 toolbarSafeInsets = getToolbarSafeInsets(j21Var);
        if (!usesLandscapeToolbarEdges()) {
            return j21.m6189(toolbarSafeInsets.f7524 + dp(4), 0, toolbarSafeInsets.f7525 + dp(4), 0);
        }
        ImageView imageView = this.mBtnBack;
        int paddingLeft = imageView != null ? imageView.getPaddingLeft() : 0;
        j21 systemBarSideInsets = getSystemBarSideInsets();
        return j21.m6189(Math.max(systemBarSideInsets.f7524, toolbarSafeInsets.f7524 - paddingLeft), 0, Math.max(systemBarSideInsets.f7525, toolbarSafeInsets.f7525 - paddingLeft), 0);
    }

    private static float getIntegerBrightnessSetting(Resources resources, String str, int i2) {
        try {
            int identifier = resources.getIdentifier(str, "integer", "android");
            if (identifier != 0) {
                i2 = resources.getInteger(identifier);
            }
        } catch (Exception unused) {
        }
        return (i2 - 1) / 254.0f;
    }

    private static int getLaterRowActionCapacity(int i2, int i3) {
        return Math.max(1, Math.min(i2, Math.max(1, i3)));
    }

    public static long getLongPressSeekStepMs(long j, int i2) {
        long j2;
        long j3 = i2;
        long j4 = 1000 * j3;
        if (j >= 4000) {
            j2 = 9000;
        } else {
            if (j < LONG_PRESS_SEEK_SPEEDUP_MS) {
                return j4;
            }
            j2 = LOCKED_BACK_EXIT_WINDOW_MS;
        }
        return j3 * j2;
    }

    private int getOverlayAccentColor() {
        Integer num = null;
        Integer m7844 = d43.m4567(this.mActivity).m7844(null);
        if (m7844 != null) {
            return m7844.intValue() | (-16777216);
        }
        Resources.Theme theme = this.mActivity.getTheme();
        LinkedHashMap linkedHashMap = rz0.O;
        try {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(R.attr.colorAccent, typedValue, true);
            num = Integer.valueOf(typedValue.data);
        } catch (Throwable unused) {
        }
        return num != null ? num.intValue() : ContextCompat.getColor(this.mActivity, R.color.accent);
    }

    private int getOverlayButtonDimension(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i2 = layoutParams != null ? z ? layoutParams.width : layoutParams.height : 0;
        if (i2 > 0) {
            return i2;
        }
        int width = z ? view.getWidth() : view.getHeight();
        if (width <= 0) {
            width = z ? view.getMeasuredWidth() : view.getMeasuredHeight();
        }
        return Math.max(width, dp(48));
    }

    private int getOverlayButtonLeftMargin(View view) {
        int currentToolbarCustomLeftMargin = getCurrentToolbarCustomLeftMargin() + dp(4);
        ToolbarMovementBounds toolbarMovementBounds = getToolbarMovementBounds(getOverlayButtonDimension(view, true), getOverlayButtonDimension(view, false));
        return clamp(currentToolbarCustomLeftMargin, toolbarMovementBounds.minLeft, toolbarMovementBounds.maxLeft);
    }

    private int getOverlayButtonTopMargin(View view, j21 j21Var) {
        if (!this.mToolbarCustomPosition || isToolbarSidePosition()) {
            return dp(8) + j21Var.f7523;
        }
        int currentToolbarCustomTopMargin = getCurrentToolbarCustomTopMargin();
        ToolbarMovementBounds toolbarMovementBounds = getToolbarMovementBounds(getOverlayButtonDimension(view, true), getOverlayButtonDimension(view, false));
        return clamp(currentToolbarCustomTopMargin, toolbarMovementBounds.minTop, toolbarMovementBounds.maxTop);
    }

    private int getOverlayHudBackgroundColor(boolean z) {
        ox0 m4567 = d43.m4567(this.mActivity);
        Integer m7860 = m4567.m7860(null);
        if (m7860 != null) {
            return withAlpha(m7860.intValue(), z ? 242 : 230);
        }
        Integer m7861 = m4567.m7861(m4567.m7854(null));
        if (m7861 != null) {
            if (d43.m4712(m7861.intValue() | (-16777216), false)) {
                return z ? -218103809 : -419430401;
            }
            if (z) {
                return -872415232;
            }
        } else if (!z) {
            return -2013265920;
        }
        return -1442840576;
    }

    private int getOverlayHudTextColor() {
        Integer m7854 = d43.m4567(this.mActivity).m7854(null);
        return m7854 != null ? m7854.intValue() : getReadableTextColorForBackground(getOverlayHudBackgroundColor(false));
    }

    private int getOverlayNeutralChipColor() {
        return d43.m4712(getOverlayPopupBackgroundColor(), false) ? -12434878 : -2039584;
    }

    private String getOverlayPlayerActionsCacheKey(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        for (String str : set) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(str);
        }
        return sb.toString();
    }

    private GradientDrawable getOverlayPopupBackground() {
        return makeRoundedBackground(getOverlayPopupBackgroundColor(), 8);
    }

    private int getOverlayPopupBackgroundColor() {
        Integer m7860 = d43.m4567(this.mActivity).m7860(null);
        if (m7860 != null) {
            return m7860.intValue() | (-16777216);
        }
        return Color.parseColor(d43.m4716(this.mActivity) ? "#ff303030" : "#ffffffff");
    }

    private LinearLayout getOverlayPopupList(ScrollView scrollView) {
        LinearLayout linearLayout = (LinearLayout) scrollView.findViewById(R.id.video_overlay_popup_list);
        if (linearLayout != null) {
            return linearLayout;
        }
        jk.m6318("video_overlay_popup_list is missing from video_overlay_popup");
        return null;
    }

    private int getOverlayPopupPrimaryTextColor() {
        Integer m7854 = d43.m4567(this.mActivity).m7854(null);
        return m7854 != null ? m7854.intValue() : d43.m4712(getOverlayPopupBackgroundColor(), false) ? -1 : -16777216;
    }

    private int getOverlayPopupSecondaryTextColor() {
        int overlayPopupPrimaryTextColor = getOverlayPopupPrimaryTextColor();
        return Color.argb(Math.max(BOTTOM_SEEKBAR_BUFFERED_ALPHA, (int) (Color.alpha(overlayPopupPrimaryTextColor) * 0.72f)), Color.red(overlayPopupPrimaryTextColor), Color.green(overlayPopupPrimaryTextColor), Color.blue(overlayPopupPrimaryTextColor));
    }

    private String getOverlayToolbarLayoutSettingsCacheKey() {
        return this.mPortraitToolbarPosition.position + "\n" + this.mLandscapeToolbarPosition.position + "\n" + this.mToolbarSingleLineScrollEnabled + "\n" + this.mToolbarIconLabelsEnabled;
    }

    private WindowInsets getOverlayWindowInsets() {
        WindowInsets windowInsets = this.mLastWindowInsets;
        if (windowInsets != null) {
            return windowInsets;
        }
        View decorView = this.mActivity.getWindow() != null ? this.mActivity.getWindow().getDecorView() : null;
        return decorView != null ? decorView.getRootWindowInsets() : getRootWindowInsets();
    }

    private String getPairedLongPressLabel(int i2, int i3) {
        Activity activity = this.mActivity;
        return activity.getString(R.string.overlay_action_pair, activity.getString(i2), this.mActivity.getString(i3));
    }

    private float getPhoneBrightness() {
        try {
            return Math.max(0.0f, Math.min(1.0f, Settings.System.getInt(this.mActivity.getContentResolver(), "screen_brightness") / getBrightnessScale(r0)));
        } catch (Throwable unused) {
            return 0.5f;
        }
    }

    private int getReadableTextColorForBackground(int i2) {
        return d43.m4712(i2, false) ? -1 : -16777216;
    }

    private j21 getSafeInsets() {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        WindowInsets overlayWindowInsets = getOverlayWindowInsets();
        if (overlayWindowInsets == null) {
            return j21.f7521;
        }
        if (Build.VERSION.SDK_INT < 30) {
            int systemWindowInsetLeft = overlayWindowInsets.getSystemWindowInsetLeft();
            int systemWindowInsetTop = overlayWindowInsets.getSystemWindowInsetTop();
            int systemWindowInsetRight = overlayWindowInsets.getSystemWindowInsetRight();
            int systemWindowInsetBottom = overlayWindowInsets.getSystemWindowInsetBottom();
            Insets tappableElementInsets = overlayWindowInsets.getTappableElementInsets();
            Insets mandatorySystemGestureInsets = overlayWindowInsets.getMandatorySystemGestureInsets();
            i2 = tappableElementInsets.bottom;
            i3 = mandatorySystemGestureInsets.bottom;
            return j21.m6189(systemWindowInsetLeft, systemWindowInsetTop, systemWindowInsetRight, Math.max(systemWindowInsetBottom, Math.max(i2, i3)));
        }
        Insets insets = overlayWindowInsets.getInsets(WindowInsets.Type.systemBars());
        Insets insets2 = overlayWindowInsets.getInsets(WindowInsets.Type.displayCutout());
        Insets insets3 = overlayWindowInsets.getInsets(WindowInsets.Type.tappableElement());
        Insets insets4 = overlayWindowInsets.getInsets(WindowInsets.Type.mandatorySystemGestures());
        i4 = insets.left;
        i5 = insets2.left;
        int max = Math.max(i4, i5);
        i6 = insets.top;
        i7 = insets2.top;
        int max2 = Math.max(i6, i7);
        i8 = insets.right;
        i9 = insets2.right;
        int max3 = Math.max(i8, i9);
        i10 = insets.bottom;
        i11 = insets2.bottom;
        int max4 = Math.max(i10, i11);
        i12 = insets3.bottom;
        i13 = insets4.bottom;
        return j21.m6189(max, max2, max3, Math.max(max4, Math.max(i12, i13)));
    }

    public long getSeekBarPositionMs(int i2) {
        long round;
        long j = this.mBottomSeekBarSpanMs;
        if (j <= 2147483647L) {
            round = i2;
        } else {
            round = Math.round((j / this.mBottomSeekBar.getMax()) * i2);
        }
        return this.mBottomSeekBarStartMs + round;
    }

    private int getSideToolbarIconsPerColumn() {
        int toolbarActionItemHeight = getToolbarActionItemHeight();
        return Math.max(1, Math.max(toolbarActionItemHeight, getToolbarAvailableHeight() - dp(16)) / toolbarActionItemHeight);
    }

    private int getSideToolbarItemCount() {
        ImageView imageView = this.mBtnBack;
        int size = getVisibleTopBarIcons().size() + ((imageView == null || imageView.getVisibility() == 8) ? 0 : 1);
        ImageView imageView2 = this.mBtnResetToolbar;
        if (imageView2 != null && imageView2.getVisibility() != 8) {
            size++;
        }
        return Math.max(1, size);
    }

    private j21 getSystemBarSideInsets() {
        int i2;
        int i3;
        WindowInsets overlayWindowInsets = getOverlayWindowInsets();
        if (overlayWindowInsets == null) {
            return j21.f7521;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insets = overlayWindowInsets.getInsets(WindowInsets.Type.systemBars());
            i2 = insets.left;
            i3 = insets.right;
            return j21.m6189(i2, 0, i3, 0);
        }
        int systemWindowInsetLeft = overlayWindowInsets.getSystemWindowInsetLeft();
        int systemWindowInsetRight = overlayWindowInsets.getSystemWindowInsetRight();
        DisplayCutout displayCutout = overlayWindowInsets.getDisplayCutout();
        if (displayCutout != null) {
            if (systemWindowInsetLeft <= displayCutout.getSafeInsetLeft()) {
                systemWindowInsetLeft = 0;
            }
            if (systemWindowInsetRight <= displayCutout.getSafeInsetRight()) {
                systemWindowInsetRight = 0;
            }
        }
        return j21.m6189(systemWindowInsetLeft, 0, systemWindowInsetRight, 0);
    }

    private int getToolbarActionItemHeight() {
        return dp(this.mToolbarIconLabelsEnabled ? 54 : 40);
    }

    private int getToolbarActionItemWidth() {
        return dp(this.mToolbarIconLabelsEnabled ? 56 : 40);
    }

    private int getToolbarAvailableHeight() {
        return getToolbarMovementBounds(0, 0).availableHeight;
    }

    private int getToolbarAvailableWidth() {
        return getToolbarMovementBounds(0, 0).availableWidth;
    }

    private int getToolbarCustomLeft(ToolbarMovementBounds toolbarMovementBounds) {
        if (isToolbarSidePosition()) {
            return valueFromRatio(this.mToolbarCustomOffsetRatio, toolbarMovementBounds.minLeft, toolbarMovementBounds.maxLeft);
        }
        return 0;
    }

    private int getToolbarCustomTop(ToolbarMovementBounds toolbarMovementBounds) {
        return isToolbarSidePosition() ? getToolbarLockedVerticalPosition(toolbarMovementBounds) : valueFromRatio(this.mToolbarCustomOffsetRatio, toolbarMovementBounds.minTop, toolbarMovementBounds.maxTop);
    }

    private boolean getToolbarDragPointerInParent(View view, MotionEvent motionEvent, float[] fArr) {
        LinearLayout linearLayout = this.mTopBar;
        if (linearLayout == null || !(linearLayout.getParent() instanceof ViewGroup)) {
            return false;
        }
        ((ViewGroup) this.mTopBar.getParent()).offsetDescendantRectToMyCoords(view, new Rect(Math.round(motionEvent.getX()), Math.round(motionEvent.getY()), Math.round(motionEvent.getX()), Math.round(motionEvent.getY())));
        fArr[0] = r0.left;
        fArr[1] = r0.top;
        return true;
    }

    private int getToolbarDragStartHeight() {
        return (isToolbarSidePosition() || this.mToolbarCustomPosition) ? getToolbarMeasuredHeight() : getFloatingToolbarPlacementHeight();
    }

    private int getToolbarDragStartWidth() {
        return estimateFloatingToolbarWidth();
    }

    private TextView getToolbarIconLabel(View view) {
        if (view == null) {
            return null;
        }
        Object tag = view.getTag(R.id.video_overlay_toolbar_icon_label);
        if (tag instanceof TextView) {
            return (TextView) tag;
        }
        return null;
    }

    private int getToolbarItemHeight(View view) {
        if (shouldShowToolbarIconLabel(view)) {
            return -2;
        }
        return dp(40);
    }

    private int getToolbarItemWidth(View view) {
        return dp(shouldShowToolbarIconLabel(view) ? 56 : 40);
    }

    private int getToolbarItemsWidth(List<View> list) {
        Iterator<View> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += getToolbarItemWidth(it.next());
        }
        return i2;
    }

    private int getToolbarLayoutWidth() {
        int toolbarParentWidth = getToolbarParentWidth();
        return toolbarParentWidth <= 0 ? getToolbarAvailableWidth() : toolbarParentWidth;
    }

    private int getToolbarLockedHorizontalPosition(ToolbarMovementBounds toolbarMovementBounds) {
        int effectiveToolbarPosition = getEffectiveToolbarPosition();
        if (effectiveToolbarPosition == 1) {
            return toolbarMovementBounds.minLeft;
        }
        if (effectiveToolbarPosition != 2) {
            return 0;
        }
        return toolbarMovementBounds.maxLeft;
    }

    private int getToolbarLockedVerticalPosition(ToolbarMovementBounds toolbarMovementBounds) {
        return toolbarMovementBounds.minTop;
    }

    private int getToolbarMeasuredHeight() {
        int i2;
        if (this.mToolbarDragging && (i2 = this.mToolbarDragHeight) > 0) {
            return i2;
        }
        int height = this.mTopBar.getHeight();
        if (height <= 0) {
            height = this.mTopBar.getMeasuredHeight();
        }
        return Math.max(height, dp(40));
    }

    private int getToolbarMeasuredWidth() {
        int i2;
        if (this.mToolbarDragging && (i2 = this.mToolbarDragWidth) > 0) {
            return i2;
        }
        int width = this.mTopBar.getWidth();
        if (width <= 0) {
            width = this.mTopBar.getMeasuredWidth();
        }
        return Math.max(width, dp(40));
    }

    private ToolbarMovementBounds getToolbarMovementBounds(int i2, int i3) {
        j21 safeInsets = getSafeInsets();
        int toolbarParentWidth = getToolbarParentWidth();
        int toolbarParentHeight = getToolbarParentHeight();
        int max = Math.max(0, safeInsets.f7524);
        int max2 = Math.max(0, safeInsets.f7523);
        int max3 = Math.max(max, toolbarParentWidth - Math.max(0, safeInsets.f7525));
        int max4 = Math.max(max2, toolbarParentHeight - Math.max(0, safeInsets.f7522));
        int max5 = Math.max(0, max3 - max);
        int max6 = Math.max(0, max4 - max2);
        return new ToolbarMovementBounds(max, max2, Math.max(max, max3 - Math.max(0, Math.min(i2, max5))), Math.max(max2, max4 - Math.max(0, Math.min(i3, max6))), max5, max6);
    }

    private ToolbarOrientationState getToolbarOrientationState(int i2) {
        return i2 == 2 ? this.mLandscapeToolbarPosition : this.mPortraitToolbarPosition;
    }

    private int getToolbarParentHeight() {
        int height;
        LinearLayout linearLayout = this.mTopBar;
        return (linearLayout == null || !(linearLayout.getParent() instanceof View) || (height = ((View) this.mTopBar.getParent()).getHeight()) <= 0) ? Math.max(0, getHeight()) : height;
    }

    private int getToolbarParentWidth() {
        int width;
        LinearLayout linearLayout = this.mTopBar;
        return (linearLayout == null || !(linearLayout.getParent() instanceof View) || (width = ((View) this.mTopBar.getParent()).getWidth()) <= 0) ? Math.max(0, getWidth()) : width;
    }

    private int getToolbarPositionOrientation() {
        int toolbarParentWidth = getToolbarParentWidth();
        int toolbarParentHeight = getToolbarParentHeight();
        if (toolbarParentWidth <= 0 || toolbarParentHeight <= 0 || toolbarParentWidth == toolbarParentHeight) {
            if (this.mActivity.getResources().getConfiguration().orientation != 2) {
                return 1;
            }
        } else if (toolbarParentWidth <= toolbarParentHeight) {
            return 1;
        }
        return 2;
    }

    private j21 getToolbarSafeInsets(j21 j21Var) {
        if (!usesLandscapeToolbarEdges()) {
            return j21Var;
        }
        int dp = dp(16);
        return j21.m6189(Math.max(j21Var.f7524, dp), j21Var.f7523, Math.max(j21Var.f7525, dp), j21Var.f7522);
    }

    private String getToolbarShortLabel(View view) {
        Activity activity;
        int i2;
        Activity activity2;
        int i3;
        int id = view.getId();
        if (id != R.id.video_overlay_btn_settings) {
            if (id == R.id.video_overlay_btn_mute) {
                activity = this.mActivity;
                i2 = this.mIsMuted ? R.string.overlay_unmute : R.string.overlay_toolbar_label_mute;
            } else {
                if (id == R.id.video_overlay_btn_speed) {
                    return getToolbarSpeedLabel();
                }
                if (id == R.id.video_overlay_btn_loop) {
                    activity = this.mActivity;
                    i2 = this.mIsLooping ? R.string.overlay_loop_on : R.string.overlay_loop_off;
                } else {
                    if (id == R.id.video_overlay_btn_aspect_ratio) {
                        return getAspectModeLabel(this.mAspectIndex);
                    }
                    if (id == R.id.video_overlay_btn_progress_duration_seekbar) {
                        activity = this.mActivity;
                        i2 = isProgressDurationSeekbarEffectivelyEnabled() ? R.string.overlay_toolbar_label_controls_on : R.string.overlay_toolbar_label_controls_off;
                    } else if (id == R.id.video_overlay_btn_rotate) {
                        activity2 = this.mActivity;
                        i3 = R.string.overlay_toolbar_label_rotate;
                    } else if (id == R.id.video_overlay_btn_pip) {
                        activity2 = this.mActivity;
                        i3 = R.string.overlay_toolbar_label_pip;
                    } else if (id == R.id.video_overlay_btn_background_play) {
                        activity2 = this.mActivity;
                        i3 = R.string.overlay_toolbar_label_bgplay;
                    } else if (id == R.id.video_overlay_btn_minimize) {
                        activity2 = this.mActivity;
                        i3 = R.string.overlay_toolbar_label_minimize;
                    } else if (id == R.id.video_overlay_btn_info) {
                        activity2 = this.mActivity;
                        i3 = R.string.overlay_toolbar_label_info;
                    } else if (id == R.id.video_overlay_btn_download) {
                        activity2 = this.mActivity;
                        i3 = R.string.overlay_toolbar_label_download;
                    } else {
                        if (id == R.id.video_overlay_btn_subtitles) {
                            return getToolbarSubtitleLabel();
                        }
                        if (id == R.id.video_overlay_btn_equalizer) {
                            activity = this.mActivity;
                            i2 = this.mEqEnabled ? R.string.overlay_toolbar_label_equalizer_on : R.string.overlay_toolbar_label_equalizer_off;
                        } else {
                            if (id == R.id.video_overlay_btn_visual_boost) {
                                return getToolbarVisualBoostLabel();
                            }
                            if (id == R.id.video_overlay_btn_report_issue) {
                                activity2 = this.mActivity;
                                i3 = R.string.overlay_toolbar_label_report;
                            } else if (id == R.id.video_overlay_btn_collapse_expand) {
                                activity2 = this.mActivity;
                                i3 = R.string.overlay_toolbar_label_collapse;
                            } else if (id == R.id.video_overlay_btn_drag) {
                                activity2 = this.mActivity;
                                i3 = R.string.overlay_toolbar_label_drag;
                            } else if (id == R.id.video_overlay_btn_reset_toolbar) {
                                activity2 = this.mActivity;
                                i3 = R.string.overlay_toolbar_label_reset;
                            } else {
                                if (id != R.id.video_overlay_btn_lock) {
                                    CharSequence contentDescription = view.getContentDescription();
                                    return contentDescription != null ? contentDescription.toString() : "";
                                }
                                activity = this.mActivity;
                                i2 = this.mLocked ? R.string.overlay_unlock : R.string.overlay_toolbar_label_lock;
                            }
                        }
                    }
                }
            }
            return activity.getString(i2);
        }
        activity2 = this.mActivity;
        i3 = R.string.overlay_toolbar_label_settings;
        return activity2.getString(i3);
    }

    private String getToolbarSpeedLabel() {
        float f = this.mCurrentSpeed;
        int i2 = (int) f;
        if (f == i2) {
            return i2 + TOOLBAR_POSITION_X;
        }
        String valueOf = String.valueOf(f);
        while (valueOf.endsWith("0") && valueOf.contains(".")) {
            valueOf = f30.m5277(1, 0, valueOf);
        }
        if (valueOf.endsWith(".")) {
            valueOf = f30.m5277(1, 0, valueOf);
        }
        return valueOf.concat(TOOLBAR_POSITION_X);
    }

    private String getToolbarSubtitleLabel() {
        return this.mActivity.getString(this.mLoadedSubtitles.isEmpty() ? R.string.overlay_toolbar_label_subtitles : this.mSelectedSubtitle != null ? R.string.overlay_toolbar_label_subtitles_on : R.string.overlay_toolbar_label_subtitles_off);
    }

    private String getToolbarVisualBoostLabel() {
        int i2;
        int i3 = this.mVisualBoostIndex;
        Activity activity = this.mActivity;
        switch (i3) {
            case 0:
                i2 = R.string.overlay_toolbar_label_boost_off;
                break;
            case 1:
                i2 = R.string.clear;
                break;
            case 2:
                i2 = R.string.overlay_toolbar_label_boost_natural;
                break;
            case 3:
                i2 = R.string.overlay_toolbar_label_boost_ultra;
                break;
            case 4:
                i2 = R.string.overlay_visual_boost_hdr;
                break;
            case 5:
                i2 = R.string.overlay_toolbar_label_boost_warm;
                break;
            case 6:
                i2 = R.string.overlay_toolbar_label_boost_arctic;
                break;
            case 7:
                i2 = R.string.overlay_toolbar_label_boost_cinema;
                break;
            case 8:
                i2 = R.string.overlay_toolbar_label_boost_vivid;
                break;
            default:
                i2 = R.string.overlay_toolbar_label_boost;
                break;
        }
        return activity.getString(i2);
    }

    public View getVideoContentView() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return null;
        }
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt != this) {
                return childAt;
            }
        }
        return null;
    }

    private List<View> getVisibleTopBarIcons() {
        ArrayList arrayList = new ArrayList();
        for (View view : this.mTopBarIcons) {
            if (view != null && view.getVisibility() != 8) {
                arrayList.add(view);
            }
        }
        return arrayList;
    }

    private String getVisualBoostLabel(int i2) {
        return this.mActivity.getString(VISUAL_BOOST_LABEL_RES_IDS[i2]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x011b, code lost:
    
        if (r10 == false) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x015e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x015b, code lost:
    
        if (r10 == false) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0284, code lost:
    
        if (r0 != 3) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a2, code lost:
    
        if (r0 == 3) goto L254;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean handleAdditiveTouchEvent(MotionEvent motionEvent, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            resetForwardedGestureState();
            this.mPinching = false;
            this.mPanning = false;
            this.mScrollStartX = motionEvent.getX();
            this.mScrollStartY = motionEvent.getY();
            this.mPanStartX = motionEvent.getX();
            this.mPanStartY = motionEvent.getY();
            this.mScaleGestureDetector.onTouchEvent(motionEvent);
            this.mGestureDetector.onTouchEvent(motionEvent);
            if (this.mOverlayGestureConsumed && !this.mForwardSingleTapToUnderlying) {
                cancelUnderlyingTouchForOverlayGesture(motionEvent, "tap");
            } else {
                if (!isZoomedOrPanned()) {
                    if (!z) {
                        return z;
                    }
                    dispatchForwardedTouchToUnderlying(motionEvent);
                    return z;
                }
                this.mZoomGestureOwnsTouch = true;
                setControlsVisible(true);
                removeAutoHide();
            }
            return true;
        }
        boolean z2 = this.mOverlayGestureConsumed;
        if (!this.mUnderlyingGestureOwnsTouch) {
            if (!this.mVerticalScrolling && !this.mHorizontalScrolling && !this.mPanning && !this.mLongPressSeeking) {
                boolean z3 = this.mPinching;
                this.mScaleGestureDetector.onTouchEvent(motionEvent);
                if (!z3 && this.mPinching) {
                    startAdditivePinchGesture(motionEvent);
                }
                this.mGestureDetector.onTouchEvent(motionEvent);
                if (!z2 && this.mOverlayGestureConsumed && !this.mForwardSingleTapToUnderlying) {
                    cancelUnderlyingTouchForOverlayGesture(motionEvent, "tap");
                }
            }
            if (this.mZoomGestureOwnsTouch && !this.mPanning) {
                if (actionMasked == 1) {
                    if (isOverlayGestureRegion(motionEvent.getY())) {
                        this.mSuppressNextConfirmedTap = true;
                        resetForwardedGestureState();
                        this.mPinching = false;
                        restartAutoHide();
                        return true;
                    }
                }
                if (actionMasked == 3) {
                    this.mSuppressNextConfirmedTap = false;
                }
                resetForwardedGestureState();
                this.mPinching = false;
                restartAutoHide();
                return true;
            }
            if (this.mPinching || (this.mUnderlyingTouchCanceled && motionEvent.getPointerCount() > 1)) {
                if (actionMasked != 1) {
                }
                resetForwardedGestureState();
                this.mPinching = false;
                restartAutoHide();
            } else {
                if (!this.mOverlayGestureConsumed) {
                    boolean z4 = this.mUnderlyingTouchCanceled;
                    if (!z4 || this.mVerticalScrolling || this.mHorizontalScrolling || this.mPanning) {
                        if (actionMasked == 1) {
                            if (!this.mPanning) {
                                if (this.mHorizontalScrolling) {
                                    seekTo(getGestureSeekPositionMs(motionEvent.getX() - this.mScrollStartX));
                                } else if (this.mVerticalScrolling) {
                                    finishAdditiveVerticalGesture();
                                } else if (z) {
                                    dispatchForwardedTouchToUnderlying(motionEvent);
                                }
                            }
                            resetForwardedGestureState();
                            restartAutoHide();
                        } else if (actionMasked == 2) {
                            if (!this.mVerticalScrolling && !this.mHorizontalScrolling && !z4 && motionEvent.getPointerCount() == 1) {
                                if (isZoomedOrPanned()) {
                                    float x = motionEvent.getX() - this.mPanStartX;
                                    float y = motionEvent.getY() - this.mPanStartY;
                                    if (Math.abs(x) > dp(8) || Math.abs(y) > dp(8)) {
                                        startAdditivePanGesture(motionEvent);
                                    }
                                } else {
                                    float abs = Math.abs(motionEvent.getX() - this.mScrollStartX);
                                    float abs2 = Math.abs(motionEvent.getY() - this.mScrollStartY);
                                    if (abs2 > dp(20) && abs2 > abs) {
                                        startAdditiveVerticalGesture(motionEvent);
                                    } else if (abs > dp(30) && abs > abs2) {
                                        if (!this.mHasActiveVideo || ((this.mIsLive && !canSeek()) || !isHorizontalSeekRegion(this.mScrollStartY))) {
                                            this.mUnderlyingGestureOwnsTouch = true;
                                        } else {
                                            startAdditiveHorizontalSeekGesture(motionEvent);
                                        }
                                    }
                                }
                            }
                            if (this.mPanning) {
                                float x2 = motionEvent.getX() - this.mPanStartX;
                                float y2 = motionEvent.getY() - this.mPanStartY;
                                this.mPanX += x2;
                                this.mPanY += y2;
                                applyPinchScale(this.mPinchScale);
                                this.mPanStartX = motionEvent.getX();
                                this.mPanStartY = motionEvent.getY();
                            } else if (this.mVerticalScrolling) {
                                float y3 = this.mScrollStartY - motionEvent.getY();
                                if (this.mLeftSide) {
                                    handleBrightnessGesture(y3);
                                } else {
                                    handleVolumeGesture(y3);
                                }
                            } else if (this.mHorizontalScrolling) {
                                handleSeekGesture(motionEvent.getX() - this.mScrollStartX);
                            } else if (this.mUnderlyingGestureOwnsTouch) {
                                if (!z) {
                                    return z;
                                }
                                dispatchForwardedTouchToUnderlying(motionEvent);
                                return z;
                            }
                        } else if (actionMasked != 3) {
                            if (z && !this.mVerticalScrolling && !this.mHorizontalScrolling && !z4) {
                                dispatchForwardedTouchToUnderlying(motionEvent);
                            }
                            if (!this.mVerticalScrolling) {
                                if (!this.mHorizontalScrolling) {
                                    if (!this.mUnderlyingTouchCanceled) {
                                    }
                                }
                            }
                        } else {
                            boolean z5 = this.mPanning || this.mHorizontalScrolling || this.mVerticalScrolling || this.mPinching;
                            boolean z6 = z4 || z5;
                            if (z && !z4) {
                                dispatchForwardedTouchToUnderlying(motionEvent);
                            }
                            if (this.mVerticalScrolling && !this.mReleased && !this.mInPictureInPictureMode) {
                                persistVerticalGestureValue();
                            }
                            resetForwardedGestureState();
                            this.mPinching = false;
                            if (z5) {
                                restartAutoHide();
                            }
                            if (!z6) {
                            }
                        }
                    }
                } else if (this.mForwardSingleTapToUnderlying) {
                    if (z) {
                        dispatchForwardedTouchToUnderlying(motionEvent);
                    }
                    if (actionMasked != 1 && actionMasked != 3) {
                        return z;
                    }
                    resetForwardedGestureState();
                    this.mPinching = false;
                    return z;
                }
                if (actionMasked == 1 || actionMasked == 3) {
                    resetForwardedGestureState();
                    this.mPinching = false;
                }
            }
            return true;
        }
        if (z) {
            dispatchForwardedTouchToUnderlying(motionEvent);
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return z;
        }
        resetForwardedGestureState();
        return z;
    }

    private void handleBrightnessGesture(float f) {
        float height = getHeight() * 0.6f;
        if (height > 0.0f) {
            float max = Math.max(0.0f, Math.min(1.0f, (f / height) + this.mStartBrightness));
            setBrightness(max);
            showCenterText(this.mActivity.getString(R.string.overlay_brightness_x, Integer.valueOf((int) (max * 100.0f))));
        }
    }

    private void handleSeekGesture(float f) {
        showSeekFeedback(this.mSeekGestureStartMs, getGestureSeekPositionMs(f));
    }

    private void handleToolbarDragTap(View view, MotionEvent motionEvent) {
        if (getToolbarDragPointerInParent(view, motionEvent, this.mToolbarDragPointerInParent)) {
            long eventTime = motionEvent.getEventTime();
            float[] fArr = this.mToolbarDragPointerInParent;
            float f = fArr[0];
            float f2 = fArr[1];
            long j = this.mToolbarDragLastTapUpMs;
            if (j > 0 && eventTime - j <= ViewConfiguration.getDoubleTapTimeout()) {
                if (Math.hypot(f - this.mToolbarDragLastTapPointerX, f2 - this.mToolbarDragLastTapPointerY) <= this.mToolbarDragDoubleTapSlop) {
                    resetToolbarPosition();
                    return;
                }
            }
            this.mToolbarDragLastTapUpMs = eventTime;
            this.mToolbarDragLastTapPointerX = f;
            this.mToolbarDragLastTapPointerY = f2;
            showActionFeedback(this.mActivity.getString(R.string.overlay_drag_toolbar));
        }
    }

    public void handleToolbarViewportChanged() {
        if (this.mToolbarDragging) {
            this.mToolbarDragging = false;
            this.mToolbarDragWidth = 0;
            this.mToolbarDragHeight = 0;
            this.mToolbarDragBounds = null;
        }
        this.mToolbarFloatingLayoutNeedsReflow = true;
        applyToolbarPositionForCurrentOrientation();
        updateToolbarDragButtonVisibility();
        applyToolbarPositionLayout();
        reflowTopBar();
    }

    private void handleVolumeGesture(float f) {
        int i2 = this.mMaxVolume;
        this.mAudioManager.setStreamVolume(3, Math.max(0, Math.min(i2, this.mStartVolume + ((int) ((f / (getHeight() * 0.6f)) * i2)))), 0);
        int streamVolume = this.mAudioManager.getStreamVolume(3);
        int i3 = this.mMaxVolume;
        showCenterText(this.mActivity.getString(R.string.overlay_volume_x, Integer.valueOf(i3 > 0 ? (int) ((streamVolume * 100.0f) / i3) : 0)));
        refreshMuteState();
    }

    private boolean hasCustomOverlayHudPalette() {
        ox0 m4567 = d43.m4567(this.mActivity);
        return (m4567.m7860(null) == null && m4567.m7854(null) == null && m4567.m7861(null) == null && m4567.m7844(null) == null) ? false : true;
    }

    private void hideActionFeedback() {
        this.mHandler.removeCallbacks(this.mHideActionFeedbackRunnable);
        TextView textView = this.mActionFeedback;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void hideCenterText() {
        this.mHandler.removeCallbacks(this.mHideCenterTextRunnable);
        hideCenterTextNow();
    }

    public void hideCenterTextNow() {
        this.mSeekPreview.setContentDescription(null);
        this.mSeekPreviewText.setContentDescription(null);
        this.mSeekPreviewText.setFocusable(false);
        this.mSeekPreviewText.clearFocus();
        this.mSeekPreviewText.setText("");
        this.mSeekPreviewText.setImportantForAccessibility(2);
        this.mSeekPreviewText.setVisibility(8);
        this.mSeekPreview.setVisibility(8);
    }

    private void hideOverlayUiForPip() {
        updatePlaybackStatus();
        removeAutoHide();
        dismissOverlayPopups();
        this.mHandler.removeCallbacks(this.mHideActionFeedbackRunnable);
        this.mHandler.removeCallbacks(this.mHideGestureRunnable);
        this.mHandler.removeCallbacks(this.mHideCenterTextRunnable);
        TextView textView = this.mActionFeedback;
        if (textView != null) {
            textView.setVisibility(8);
        }
        FrameLayout frameLayout = this.mGestureIndicator;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        View view = this.mExpandButton;
        if (view != null) {
            view.setVisibility(8);
        }
        resetForwardedGestureState();
        this.mPinching = false;
    }

    private void hideSubtitleLoadingFeedback() {
        TextView textView = this.mActionFeedback;
        if (textView == null || !TextUtils.equals(textView.getText(), this.mActivity.getString(R.string.loading))) {
            return;
        }
        this.mHandler.removeCallbacks(this.mHideActionFeedbackRunnable);
        this.mActionFeedback.setVisibility(8);
    }

    private LinearLayout.LayoutParams iconLp() {
        return new LinearLayout.LayoutParams(dp(40), dp(40));
    }

    private ScrollView inflateOverlayPopupScroll() {
        ScrollView scrollView = (ScrollView) this.mInflater.inflate(R.layout.video_overlay_popup, (ViewGroup) null, false);
        scrollView.setBackgroundDrawable(getOverlayPopupBackground());
        return scrollView;
    }

    private void init() {
        setBackgroundColor(0);
        setClickable(true);
        setFocusable(true);
        setImportantForAccessibility(1);
        FrameLayout frameLayout = (FrameLayout) this.mInflater.inflate(R.layout.video_overlay_gesture_indicator, (ViewGroup) this, false);
        this.mGestureIndicator = frameLayout;
        this.mGestureIcon = (ImageView) frameLayout.findViewById(R.id.video_overlay_gesture_indicator_icon);
        this.mGestureText = (TextView) this.mGestureIndicator.findViewById(R.id.video_overlay_gesture_indicator_text);
        addView(this.mGestureIndicator);
        FrameLayout frameLayout2 = (FrameLayout) this.mInflater.inflate(R.layout.video_overlay_seek_preview, (ViewGroup) this, false);
        this.mSeekPreview = frameLayout2;
        this.mSeekPreviewText = (TextView) frameLayout2.findViewById(R.id.video_overlay_seek_preview_text);
        addView(this.mSeekPreview);
        this.mSubtitleView = (SubtitleView) this.mInflater.inflate(R.layout.video_overlay_subtitle_view, (ViewGroup) this, false);
        applySubtitleDisplaySettings();
        addView(this.mSubtitleView);
        View inflate = this.mInflater.inflate(R.layout.video_overlay_playback_status, (ViewGroup) this, false);
        this.mPlaybackStatus = inflate;
        this.mBufferingSpinner = (ProgressBar) inflate.findViewById(R.id.video_overlay_buffering_spinner);
        this.mPlaybackStatusText = (TextView) this.mPlaybackStatus.findViewById(R.id.video_overlay_playback_status_text);
        addView(this.mPlaybackStatus);
        this.mTopBar = (LinearLayout) this.mInflater.inflate(R.layout.video_overlay_top_bar, (ViewGroup) this, false);
        ImageView makeIcon = makeIcon(R.drawable.ic_overlay_back, this.mActivity.getString(R.string.overlay_exit_fullscreen));
        this.mBtnBack = makeIcon;
        makeIcon.setId(R.id.video_overlay_btn_exit_fullscreen);
        ab2.AnonymousClass0.m(this, 4, this.mBtnBack);
        ImageView makeIcon2 = makeIcon(R.drawable.ic_action_collapse, this.mActivity.getString(R.string.overlay_collapse_toolbar));
        this.mBtnCollapseExpand = makeIcon2;
        makeIcon2.setId(R.id.video_overlay_btn_collapse_expand);
        ab2.AnonymousClass0.m(this, 14, this.mBtnCollapseExpand);
        this.mTitleText = (TextView) this.mInflater.inflate(R.layout.video_overlay_toolbar_title, (ViewGroup) this.mTopBar, false);
        ImageView makeIcon3 = makeIcon(R.drawable.ic_overlay_media_settings, this.mActivity.getString(R.string.settings_media));
        this.mBtnPersistSettings = makeIcon3;
        makeIcon3.setId(R.id.video_overlay_btn_settings);
        ab2.AnonymousClass0.m(this, 20, this.mBtnPersistSettings);
        boolean z = this.mAudioManager.getStreamVolume(3) == 0;
        this.mIsMuted = z;
        ImageView makeIcon4 = makeIcon(z ? R.drawable.ic_overlay_volume_off : R.drawable.ic_overlay_volume_on, this.mActivity.getString(z ? R.string.overlay_unmute : R.string.overlay_mute));
        this.mBtnMute = makeIcon4;
        makeIcon4.setId(R.id.video_overlay_btn_mute);
        ab2.AnonymousClass0.m(this, 21, this.mBtnMute);
        ImageView makeIcon5 = makeIcon(R.drawable.ic_overlay_speed, this.mActivity.getString(R.string.speed));
        this.mBtnSpeed = makeIcon5;
        makeIcon5.setId(R.id.video_overlay_btn_speed);
        ab2.AnonymousClass0.m(this, 22, this.mBtnSpeed);
        ImageView makeIcon6 = makeIcon(R.drawable.ic_overlay_loop, this.mActivity.getString(R.string.overlay_loop));
        this.mBtnLoop = makeIcon6;
        makeIcon6.setId(R.id.video_overlay_btn_loop);
        ab2.AnonymousClass0.m(this, 23, this.mBtnLoop);
        ImageView makeIcon7 = makeIcon(R.drawable.ic_overlay_aspect_ratio, this.mActivity.getString(R.string.overlay_aspect_ratio));
        this.mBtnScale = makeIcon7;
        makeIcon7.setId(R.id.video_overlay_btn_aspect_ratio);
        ab2.AnonymousClass0.m(this, 24, this.mBtnScale);
        ImageView makeIcon8 = makeIcon(R.drawable.ic_overlay_rotate, this.mActivity.getString(R.string.overlay_rotate));
        this.mBtnRotate = makeIcon8;
        makeIcon8.setId(R.id.video_overlay_btn_rotate);
        ab2.AnonymousClass0.m(this, 25, this.mBtnRotate);
        ImageView makeIcon9 = makeIcon(R.drawable.ic_overlay_pip, this.mActivity.getString(R.string.overlay_pip));
        this.mBtnPip = makeIcon9;
        makeIcon9.setId(R.id.video_overlay_btn_pip);
        ab2.AnonymousClass0.m(this, 26, this.mBtnPip);
        ImageView makeIcon10 = makeIcon(R.drawable.ic_overlay_minimize, this.mActivity.getString(R.string.overlay_minimize));
        this.mBtnMinimize = makeIcon10;
        makeIcon10.setId(R.id.video_overlay_btn_minimize);
        ab2.AnonymousClass0.m(this, 27, this.mBtnMinimize);
        ImageView makeIcon11 = makeIcon(R.drawable.ic_overlay_background_play, this.mActivity.getString(R.string.action_background_play));
        this.mBtnBgPlay = makeIcon11;
        makeIcon11.setId(R.id.video_overlay_btn_background_play);
        ab2.AnonymousClass0.m(this, 5, this.mBtnBgPlay);
        ImageView makeIcon12 = makeIcon(R.drawable.ic_overlay_info, this.mActivity.getString(R.string.overlay_video_info));
        this.mBtnInfo = makeIcon12;
        makeIcon12.setId(R.id.video_overlay_btn_info);
        ab2.AnonymousClass0.m(this, 6, this.mBtnInfo);
        ImageView makeIcon13 = makeIcon(R.drawable.ic_overlay_download, this.mActivity.getString(R.string.action_download));
        this.mBtnDownload = makeIcon13;
        makeIcon13.setId(R.id.video_overlay_btn_download);
        ab2.AnonymousClass0.m(this, 7, this.mBtnDownload);
        ImageView makeIcon14 = makeIcon(R.drawable.ic_action_subtitle_dark, this.mActivity.getString(R.string.subtitles));
        this.mBtnSubtitle = makeIcon14;
        makeIcon14.setId(R.id.video_overlay_btn_subtitles);
        ab2.AnonymousClass0.m(this, 8, this.mBtnSubtitle);
        ImageView makeIcon15 = makeIcon(R.drawable.ic_overlay_equalizer, this.mActivity.getString(R.string.overlay_equalizer));
        this.mBtnEqualizer = makeIcon15;
        makeIcon15.setId(R.id.video_overlay_btn_equalizer);
        ab2.AnonymousClass0.m(this, 9, this.mBtnEqualizer);
        ImageView makeIcon16 = makeIcon(R.drawable.ic_overlay_visual_boost, this.mActivity.getString(R.string.overlay_visual_boost));
        this.mBtnVisualBoost = makeIcon16;
        makeIcon16.setId(R.id.video_overlay_btn_visual_boost);
        ab2.AnonymousClass0.m(this, 10, this.mBtnVisualBoost);
        ImageView makeIcon17 = makeIcon(R.drawable.ic_overlay_web_controls, this.mActivity.getString(R.string.overlay_progress_duration_seekbar));
        this.mBtnProgressDurationSeekbar = makeIcon17;
        makeIcon17.setId(R.id.video_overlay_btn_progress_duration_seekbar);
        ab2.AnonymousClass0.m(this, 11, this.mBtnProgressDurationSeekbar);
        ImageView makeIcon18 = makeIcon(R.drawable.ic_overlay_report_issue, this.mActivity.getString(R.string.overlay_report_issue));
        this.mBtnReportIssue = makeIcon18;
        makeIcon18.setId(R.id.video_overlay_btn_report_issue);
        ab2.AnonymousClass0.m(this, 12, this.mBtnReportIssue);
        ImageView makeIcon19 = makeIcon(R.drawable.ic_overlay_drag, this.mActivity.getString(R.string.overlay_drag_toolbar));
        this.mBtnDrag = makeIcon19;
        makeIcon19.setId(R.id.video_overlay_btn_drag);
        this.mBtnDrag.setOnTouchListener(new ay1(this, 2));
        ab2.AnonymousClass0.m(this, 13, this.mBtnDrag);
        ImageView makeIcon20 = makeIcon(R.drawable.ic_action_refresh, this.mActivity.getString(R.string.overlay_reset_toolbar_position));
        this.mBtnResetToolbar = makeIcon20;
        makeIcon20.setId(R.id.video_overlay_btn_reset_toolbar);
        ab2.AnonymousClass0.m(this, 15, this.mBtnResetToolbar);
        ImageView makeIcon21 = makeIcon(R.drawable.ic_overlay_lock, this.mActivity.getString(R.string.overlay_lock));
        this.mBtnLock = makeIcon21;
        makeIcon21.setId(R.id.video_overlay_btn_lock);
        ab2.AnonymousClass0.m(this, 16, this.mBtnLock);
        refreshOverlayActions(false);
        updateMuteToggleUi();
        updateLoopToggleUi();
        updateProgressDurationSeekbarToggleUi();
        setupLongPressLabels();
        addView(this.mTopBar);
        TextView textView = (TextView) this.mInflater.inflate(R.layout.video_overlay_action_feedback, (ViewGroup) this, false);
        this.mActionFeedback = textView;
        addView(textView);
        LinearLayout linearLayout = (LinearLayout) this.mInflater.inflate(R.layout.video_overlay_bottom_controls, (ViewGroup) this, false);
        this.mBottomBar = linearLayout;
        this.mBottomPlayPauseButton = (ImageView) linearLayout.findViewById(R.id.video_overlay_btn_play_pause);
        this.mBottomSeekBar = (SeekBar) this.mBottomBar.findViewById(R.id.video_overlay_seekbar);
        this.mBottomPositionText = (TextView) this.mBottomBar.findViewById(R.id.video_overlay_position_text);
        this.mBottomDurationText = (TextView) this.mBottomBar.findViewById(R.id.video_overlay_duration_text);
        this.mBottomPositionText.setOnClickListener(new g53(this, 17));
        this.mBottomDurationText.setOnClickListener(new g53(this, 18));
        this.mBottomTimeRow = (LinearLayout) this.mBottomBar.findViewById(R.id.video_overlay_bottom_time_row);
        ab2.AnonymousClass0.m(this, 19, this.mBottomPlayPauseButton);
        this.mBottomPositionText.setText(formatTime(0L));
        this.mBottomSeekBar.setMax(1);
        this.mBottomSeekBar.setProgress(0);
        tintBottomSeekBar(this.mBottomSeekBar);
        this.mBottomSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: acr.browser.lightning.activity.VideoPlayerOverlay.1
            public AnonymousClass1() {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i2, boolean z2) {
                String formatTime;
                if (!z2 || VideoPlayerOverlay.this.mBottomPositionText == null) {
                    return;
                }
                long seekBarPositionMs = VideoPlayerOverlay.this.getSeekBarPositionMs(i2);
                TextView textView2 = VideoPlayerOverlay.this.mBottomPositionText;
                if (VideoPlayerOverlay.this.mIsLive) {
                    formatTime = "-" + VideoPlayerOverlay.formatTime(Math.max(0L, VideoPlayerOverlay.this.mSeekWindowEndMs - seekBarPositionMs));
                } else {
                    formatTime = VideoPlayerOverlay.formatTime(Math.max(0L, seekBarPositionMs));
                }
                textView2.setText(formatTime);
                if (VideoPlayerOverlay.this.mBottomSeekTracking) {
                    VideoPlayerOverlay.this.updateBottomMediaControlsUi();
                }
                if (VideoPlayerOverlay.this.mBottomSeekTracking || VideoPlayerOverlay.this.mLocked || !VideoPlayerOverlay.this.mHasActiveVideo || !VideoPlayerOverlay.this.canSeek()) {
                    return;
                }
                VideoPlayerOverlay videoPlayerOverlay = VideoPlayerOverlay.this;
                videoPlayerOverlay.seekTo(videoPlayerOverlay.getSeekBarPositionMs(i2));
                VideoPlayerOverlay.this.restartAutoHide();
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                VideoPlayerOverlay.this.mBottomSeekTracking = true;
                VideoPlayerOverlay.this.removeAutoHide();
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                boolean z2 = VideoPlayerOverlay.this.mBottomSeekTracking && !VideoPlayerOverlay.this.mLocked && VideoPlayerOverlay.this.mHasActiveVideo && VideoPlayerOverlay.this.canSeek();
                long seekBarPositionMs = VideoPlayerOverlay.this.getSeekBarPositionMs(seekBar.getProgress());
                VideoPlayerOverlay.this.mBottomSeekTracking = false;
                if (z2) {
                    VideoPlayerOverlay.this.seekTo(seekBarPositionMs);
                }
                VideoPlayerOverlay.this.restartAutoHide();
                VideoPlayerOverlay.this.updateBottomMediaControlsUi();
            }
        });
        this.mBottomDurationText.setText(MEDIA_TIME_UNAVAILABLE);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        addView(this.mBottomBar, layoutParams);
        this.mBottomBar.addOnLayoutChangeListener(new m53(this, 1));
        this.mTopBar.addOnLayoutChangeListener(new m53(this, 2));
        this.mSubtitleView.addOnLayoutChangeListener(new m53(this, 3));
        View makeToolbarExpandIndicator = makeToolbarExpandIndicator();
        this.mExpandButton = makeToolbarExpandIndicator;
        makeToolbarExpandIndicator.setId(R.id.video_overlay_btn_expand_toolbar);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(dp(48), dp(48));
        layoutParams2.gravity = 8388659;
        layoutParams2.leftMargin = dp(16);
        this.mExpandButton.setVisibility(8);
        addView(this.mExpandButton, layoutParams2);
        View makeLockIndicator = makeLockIndicator();
        this.mLockButton = makeLockIndicator;
        makeLockIndicator.setId(R.id.video_overlay_btn_unlock);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(dp(48), dp(48));
        layoutParams3.gravity = 8388659;
        layoutParams3.leftMargin = dp(16);
        this.mLockButton.setVisibility(8);
        addView(this.mLockButton, layoutParams3);
        applyOverlayHudTheme();
        this.mGestureDetector = new GestureDetector(this.mActivity, new OverlayGestureListener(this, 0));
        this.mLockedGestureDetector = new GestureDetector(this.mActivity, new LockedGestureListener(this, 0));
        this.mScaleGestureDetector = new ScaleGestureDetector(this.mActivity, new PinchZoomListener(this, 0));
        setupTouchListener();
        restartAutoHide();
        startProgressUpdater();
        post(new d53(this, 10));
        post(new d53(this, 7));
    }

    private boolean isAtLiveEdge() {
        return this.mIsLive && canSeek() && this.mSeekWindowEndMs - this.mLastPositionMs <= 1000;
    }

    private boolean isCollapsedToolbarExpandButtonHit(MotionEvent motionEvent) {
        return isVisibleViewHit(this.mExpandButton, motionEvent);
    }

    private boolean isFeedbackAnchorVisible(View view) {
        return view != null && view.getVisibility() == 0 && view.getAlpha() > 0.05f && view.getWidth() > 0 && view.getHeight() > 0;
    }

    private boolean isHorizontalSeekRegion(float f) {
        return isTopGestureRegion(f);
    }

    private boolean isLongPressSeekEnabledForPage() {
        Callback callback = this.mCallback;
        LightningView lightningView = callback != null ? callback.getLightningView() : null;
        ox0 m4567 = d43.m4567(this.mActivity);
        String threadSafeUrl = lightningView != null ? lightningView.getThreadSafeUrl() : null;
        m4567.getClass();
        WebsiteSettingsInfo m4679 = d43.m4679(threadSafeUrl, true);
        if (m4679 != null) {
            int overlayLongPressSeek = m4679.getOverlayLongPressSeek();
            if (overlayLongPressSeek == 1) {
                return true;
            }
            if (overlayLongPressSeek == 0) {
                return false;
            }
        }
        return m4567.f11138;
    }

    private boolean isLoopJavascriptResultConfirmed(String str) {
        String decodeJavascriptString = decodeJavascriptString(str);
        if (!decodeJavascriptString.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(decodeJavascriptString);
                if (!jSONObject.isNull("desired") && !jSONObject.isNull("reportedLoop")) {
                    if (jSONObject.optBoolean("desired") == jSONObject.optBoolean("reportedLoop")) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public boolean isOverlayGestureRegion(float f) {
        return isTopGestureRegion(f);
    }

    private boolean isPointInsideView(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (rawX < iArr[0] || rawX > view.getWidth() + r2) {
            return false;
        }
        int i2 = iArr[1];
        return rawY >= ((float) i2) && rawY <= ((float) (view.getHeight() + i2));
    }

    private boolean isProgressDurationSeekbarEffectivelyEnabled() {
        return this.mShowProgressDurationSeekbarOnZoom && (this.mProgressDurationSeekbarEnabled || (this.mProgressDurationSeekbarVisibleForZoom && isZoomedOrPanned()));
    }

    private boolean isToolbarDragHandleTouchActive() {
        return this.mToolbarDragHandleTouchActive || this.mToolbarDragging;
    }

    private boolean isToolbarSidePosition() {
        return isToolbarSidePosition(getEffectiveToolbarPosition());
    }

    private static boolean isToolbarSidePosition(int i2) {
        return i2 == 1 || i2 == 2;
    }

    private boolean isToolbarSingleLineScrollable() {
        return this.mToolbarSingleLineScrollEnabled;
    }

    private boolean isTopGestureRegion(float f) {
        int height = getHeight();
        return height > 0 && f >= 0.0f && f <= ((float) (height * d43.m4567(this.mActivity).f10953)) / 100.0f;
    }

    private boolean isTouchTailAfterPip(MotionEvent motionEvent) {
        if (!this.mAwaitingFreshDown) {
            return false;
        }
        if (motionEvent.getActionMasked() != 0) {
            return true;
        }
        this.mAwaitingFreshDown = false;
        return false;
    }

    private boolean isValidToolbarPosition(int i2) {
        return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
    }

    private boolean isVisibleAnimatedViewHit(View view, MotionEvent motionEvent) {
        return isVisibleViewHit(view, motionEvent) && view.getAlpha() > 0.05f;
    }

    private boolean isVisibleOverlayChromeTouch(MotionEvent motionEvent) {
        return isVisibleAnimatedViewHit(this.mTopBar, motionEvent) || isVisibleAnimatedViewHit(this.mBottomBar, motionEvent) || isVisibleViewHit(this.mLockButton, motionEvent) || isCollapsedToolbarExpandButtonHit(motionEvent);
    }

    private boolean isVisibleToolbarTouch(MotionEvent motionEvent) {
        return isVisibleAnimatedViewHit(this.mTopBar, motionEvent) || isCollapsedToolbarExpandButtonHit(motionEvent);
    }

    private boolean isVisibleViewHit(View view, MotionEvent motionEvent) {
        return view != null && view.getVisibility() == 0 && isPointInsideView(view, motionEvent);
    }

    public boolean isZoomedOrPanned() {
        return (this.mPinchScale == 1.0f && this.mPanX == 0.0f && this.mPanY == 0.0f) ? false : true;
    }

    public /* synthetic */ void lambda$applyPersistedOverlayValues$77() {
        this.mActivity.setRequestedOrientation(7);
    }

    public /* synthetic */ void lambda$applyPersistedOverlayValues$78() {
        this.mActivity.setRequestedOrientation(6);
    }

    public /* synthetic */ void lambda$applyVisualBoost$88(boolean z, int i2, String str) {
        String string;
        if (this.mReleased) {
            return;
        }
        String decodeJavascriptString = decodeJavascriptString(str);
        if (decodeJavascriptString.startsWith("ok")) {
            this.mVisualBoostIndex = i2;
            updateToolbarIconLabel(this.mBtnVisualBoost);
            if (!z) {
                return;
            }
            if (this.mUiSettings.shouldPersist("visual_boost")) {
                this.mUiSettings.setVisualBoost(VISUAL_BOOST_KEYS[i2]);
            }
            string = this.mActivity.getString(R.string.overlay_visual_boost_x, getVisualBoostLabel(i2));
        } else {
            if ("unsupported-fullscreen".equals(decodeJavascriptString)) {
                this.mVisualBoostIndex = 0;
                updateToolbarIconLabel(this.mBtnVisualBoost);
            }
            if (!z) {
                return;
            } else {
                string = this.mActivity.getString("no-video".equals(decodeJavascriptString) ? R.string.no_video_found : R.string.overlay_visual_boost_unavailable);
            }
        }
        showActionFeedback(string);
    }

    public /* synthetic */ boolean lambda$bindLongPressLabel$89(String str, View view) {
        showActionFeedback(str);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    public void lambda$ensureEqualizer$76() {
        Object obj;
        int m8982;
        Equalizer equalizer;
        AudioManager audioManager = this.mAudioManager;
        Integer num = rz0.f13246;
        if (num == null || num.intValue() <= 0) {
            obj = Collections.EMPTY_LIST;
        } else {
            obj = new ArrayList();
            if (audioManager == null) {
                try {
                    audioManager = (AudioManager) d43.f4112.getSystemService("audio");
                } catch (Throwable unused) {
                }
            }
            if (audioManager != null && (m8982 = rz0.m8982(audioManager)) > 0) {
                for (int intValue = rz0.f13246.intValue(); intValue < m8982; intValue += 8) {
                    if (!rz0.f13236.contains(Integer.valueOf(intValue)) && intValue > 0 && (intValue & 7) == 1) {
                        LoudnessEnhancer loudnessEnhancer = null;
                        try {
                            rz0.f13233.getClass();
                            equalizer = new Equalizer(0, intValue);
                            try {
                                LoudnessEnhancer loudnessEnhancer2 = new LoudnessEnhancer(intValue);
                                try {
                                    obj.add(new Pair(equalizer, loudnessEnhancer2));
                                } catch (Throwable th) {
                                    th = th;
                                    loudnessEnhancer = loudnessEnhancer2;
                                    if (loudnessEnhancer != null) {
                                        try {
                                            loudnessEnhancer.release();
                                        } catch (RuntimeException unused2) {
                                        }
                                    }
                                    if (equalizer == null) {
                                        throw th;
                                    }
                                    try {
                                        equalizer.release();
                                        throw th;
                                    } catch (RuntimeException unused3) {
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            equalizer = null;
                        }
                    }
                }
            }
        }
        p7.m8078().m8117(new bt1(24, this, obj));
    }

    public /* synthetic */ void lambda$init$10(View view) {
        rotateScreen();
    }

    public void lambda$init$11(View view) {
        Callback callback = this.mCallback;
        if (callback != null) {
            LightningView lightningView = callback.getLightningView();
            boolean m4286 = d43.m4286(lightningView != null ? lightningView.getThreadSafeUrl() : null);
            Activity activity = this.mActivity;
            if (m4286) {
                d43.m4315(activity, activity.getString(R.string.youtube_request_not_allowed), 1);
            } else {
                showActionFeedback(activity.getString(R.string.overlay_picture_in_picture));
                this.mCallback.onOverlayPipRequested(lightningView);
            }
        }
    }

    public void lambda$init$12(View view) {
        int i2;
        if (this.mCallback != null) {
            showActionFeedback(this.mActivity.getString(R.string.overlay_minimize));
            LightningView lightningView = this.mCallback.getLightningView();
            if (!d43.m4286(lightningView != null ? lightningView.getThreadSafeUrl() : null)) {
                ox0 m4567 = d43.m4567(this.mActivity);
                String threadSafeUrl = lightningView != null ? lightningView.getThreadSafeUrl() : null;
                m4567.getClass();
                WebsiteSettingsInfo m4679 = d43.m4679(threadSafeUrl, true);
                if (m4679 == null || (i2 = m4679.getMediaPlaybackOnMinimize()) == -1) {
                    i2 = m4567.f10941;
                }
                if (i2 != 3) {
                    if ((i2 == 1 || i2 == 2) && this.mCallback.onOverlayPipRequested(lightningView)) {
                        return;
                    }
                } else if (this.mCallback.onOverlayBackgroundPlayRequested(lightningView, false)) {
                    return;
                }
            }
            this.mCallback.minimizeApp();
        }
    }

    public void lambda$init$13(View view) {
        Callback callback = this.mCallback;
        if (callback != null) {
            LightningView lightningView = callback.getLightningView();
            boolean m4286 = d43.m4286(lightningView != null ? lightningView.getThreadSafeUrl() : null);
            Activity activity = this.mActivity;
            if (m4286) {
                d43.m4315(activity, activity.getString(R.string.youtube_request_not_allowed), 1);
            } else {
                showActionFeedback(activity.getString(R.string.action_background_play));
                this.mCallback.onOverlayBackgroundPlayRequested(lightningView, true);
            }
        }
    }

    public /* synthetic */ void lambda$init$14(View view) {
        showVideoDetailsDialog();
    }

    public /* synthetic */ void lambda$init$15(View view) {
        triggerDownload();
    }

    public /* synthetic */ void lambda$init$16(View view) {
        onSubtitleButtonClicked();
    }

    public /* synthetic */ void lambda$init$17(View view) {
        openEqualizer();
    }

    public /* synthetic */ void lambda$init$18(View view) {
        showVisualBoostSelector();
    }

    public /* synthetic */ void lambda$init$19(View view) {
        toggleProgressDurationSeekbarControls();
    }

    public /* synthetic */ void lambda$init$2(View view) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onOverlayBackPressed();
        }
    }

    public /* synthetic */ void lambda$init$20(View view) {
        showReportIssueDialog();
    }

    public /* synthetic */ void lambda$init$21(View view) {
        showActionFeedback(this.mActivity.getString(R.string.overlay_drag_toolbar));
    }

    public /* synthetic */ void lambda$init$22(View view) {
        resetToolbarPosition();
    }

    public /* synthetic */ void lambda$init$23(View view) {
        toggleLock();
    }

    public /* synthetic */ void lambda$init$24(View view) {
        showJumpToTimeDialog();
    }

    public /* synthetic */ void lambda$init$25(View view) {
        if (this.mLocked || !canSeek()) {
            return;
        }
        if (this.mIsLive) {
            Callback callback = this.mCallback;
            if (callback != null) {
                callback.evaluateJavascript("(function(){return window._idmVideoCommand('seek',{live:true});})()", null);
            }
        } else {
            this.mShowRemainingTime = !this.mShowRemainingTime;
            updateBottomMediaControlsUi();
        }
        restartAutoHide();
    }

    public /* synthetic */ void lambda$init$26(View view) {
        togglePlayPause();
    }

    public /* synthetic */ void lambda$init$27(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        updateSubtitleBottomPadding();
    }

    public /* synthetic */ void lambda$init$28(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        updateToolbarPadding(getSafeInsets());
        updateSubtitleBottomPadding();
    }

    public /* synthetic */ void lambda$init$29(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        updateSubtitleBottomPadding();
    }

    public /* synthetic */ void lambda$init$3(View view) {
        setToolbarCollapsed(true);
    }

    public /* synthetic */ boolean lambda$init$4(int i2, int i3, Intent intent) {
        ((vw0) this.mActivity).setActivityResultListener(null);
        if (i2 != 163) {
            return false;
        }
        if (this.mReleased) {
            return true;
        }
        refreshToolbarAfterMediaSettingsReturn();
        return true;
    }

    public /* synthetic */ void lambda$init$5(View view) {
        restartAutoHide();
        Intent intent = new Intent(this.mActivity, (Class<?>) SettingsActivity.class);
        intent.putExtra(":android:show_fragment", SettingsActivity.TAB_MEDIA_FRAGMENT_NAME);
        Activity activity = this.mActivity;
        if (!(activity instanceof vw0)) {
            activity.startActivity(intent);
            return;
        }
        this.mOverlayPlayerActionsCacheKey = getOverlayPlayerActionsCacheKey(d43.m4567(activity).m7916());
        ((vw0) this.mActivity).setActivityResultListener(new j53(this, 4));
        this.mActivity.startActivityForResult(intent, 163);
    }

    public /* synthetic */ void lambda$init$6(View view) {
        toggleMute();
    }

    public /* synthetic */ void lambda$init$7(View view) {
        showSpeedSelector();
    }

    public /* synthetic */ void lambda$init$8(View view) {
        toggleLoop();
    }

    public /* synthetic */ void lambda$init$9(View view) {
        showAspectRatioSelector();
    }

    public /* synthetic */ void lambda$loadSubtitleFromUri$36(mi1 mi1Var, m30 m30Var) {
        cancelSubtitleLoad();
    }

    public /* synthetic */ void lambda$loadSubtitleFromUri$37(DialogInterface dialogInterface) {
        cancelSubtitleLoad();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void lambda$loadSubtitleFromUri$38(PendingSubtitleTrack pendingSubtitleTrack, dj0 dj0Var, long j, String str, LoadedSubtitle loadedSubtitle, String str2) {
        Throwable th;
        boolean z;
        String message;
        if (pendingSubtitleTrack.take(dj0Var)) {
            boolean z2 = true;
            try {
            } catch (OutOfMemoryError | RuntimeException e) {
                e = e;
                z = false;
            } catch (Throwable th2) {
                th = th2;
                z2 = false;
            }
            if (this.mReleased || j != this.mSubtitleLoadGeneration) {
                this.mLoadedSubtitles.remove(loadedSubtitle);
                ej0.m5152(str);
                dj0Var.close();
                return;
            }
            ej0.m5155(str, dj0Var);
            this.mLoadedSubtitles.add(loadedSubtitle);
            setSelectedSubtitle(loadedSubtitle);
            try {
                finishSubtitleLoad();
                showActionFeedback(this.mActivity.getString(R.string.overlay_subtitle_loaded, str2));
                restartAutoHide();
                message = null;
                z2 = false;
            } catch (OutOfMemoryError | RuntimeException e2) {
                e = e2;
                z = true;
                try {
                    r0 = (e instanceof OutOfMemoryError) || (e instanceof wj2);
                    message = e.getMessage();
                    if (!z) {
                        this.mLoadedSubtitles.remove(loadedSubtitle);
                        ej0.m5152(str);
                        dj0Var.close();
                    }
                    if (z2) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z2 = z;
                    if (!z2) {
                        this.mLoadedSubtitles.remove(loadedSubtitle);
                        ej0.m5152(str);
                        dj0Var.close();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                if (!z2) {
                }
                throw th;
            }
            if (z2) {
                return;
            }
            lambda$loadSubtitleFromUri$39(j, message, r0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$loadSubtitleFromUri$40(CancellationSignal cancellationSignal, Uri uri, final PendingSubtitleTrack pendingSubtitleTrack, final long j) {
        xj2 xj2Var;
        boolean z;
        dj0 dj0Var;
        boolean z2;
        final boolean z3;
        byte[] readAllBytes;
        String m4429;
        zj2 m3767;
        final dj0 dj0Var2;
        Handler handler;
        boolean z4 = true;
        dj0 dj0Var3 = null;
        String message = null;
        r10 = null;
        dj0Var3 = null;
        dj0 dj0Var4 = null;
        try {
            cancellationSignal.throwIfCanceled();
            xj2Var = new xj2(xj2.f16304);
            try {
                try {
                    ContentResolver contentResolver = this.mActivity.getContentResolver();
                    readAllBytes = readAllBytes(uri, cancellationSignal);
                    cancellationSignal.throwIfCanceled();
                    m4429 = d43.m4429(fj0.m5396(uri, contentResolver, readAllBytes), fj0.m5397(contentResolver.getType(uri)));
                    m3767 = bd3.m3767(m4429);
                } catch (Exception | OutOfMemoryError e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception | OutOfMemoryError e2) {
            e = e2;
            xj2Var = null;
        } catch (Throwable th2) {
            th = th2;
            xj2Var = null;
        }
        if (m3767 == null || TextUtils.isEmpty(m4429)) {
            throw new IOException(this.mActivity.getString(R.string.overlay_subtitle_unsupported));
        }
        cancellationSignal.throwIfCanceled();
        if (m3767 instanceof o93) {
            byte[] readVobSubCompanionData = readVobSubCompanionData(uri, cancellationSignal);
            if (readVobSubCompanionData == null) {
                throw new IOException(this.mActivity.getString(R.string.overlay_subtitle_vobsub_requires_pair));
            }
            ((o93) m3767).f10628 = readVobSubCompanionData;
        }
        m3767.mo3978();
        m3767.mo5943(xj2Var);
        cancellationSignal.throwIfCanceled();
        List mo3977 = m3767.mo3977(readAllBytes);
        cancellationSignal.throwIfCanceled();
        if (mo3977.isEmpty()) {
            throw new IOException(this.mActivity.getString(R.string.overlay_subtitle_unsupported));
        }
        final String resolveSubtitleDisplayName = resolveSubtitleDisplayName(uri);
        final String str = "overlay-subtitle-" + UUID.randomUUID();
        dj0 m5153 = ej0.m5153(mo3977, xj2Var);
        try {
            dj0Var2 = m5153;
            try {
                final LoadedSubtitle loadedSubtitle = new LoadedSubtitle(str, uri, resolveSubtitleDisplayName, m4429, dj0Var2);
                z2 = pendingSubtitleTrack.offer(dj0Var2);
                if (z2) {
                    try {
                        try {
                            handler = this.mHandler;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception | OutOfMemoryError e3) {
                        e = e3;
                    }
                    try {
                        Runnable runnable = new Runnable() { // from class: acr.browser.lightning.activity.g1
                            @Override // java.lang.Runnable
                            public final void run() {
                                VideoPlayerOverlay.this.lambda$loadSubtitleFromUri$38(pendingSubtitleTrack, dj0Var2, j, str, loadedSubtitle, resolveSubtitleDisplayName);
                            }
                        };
                        dj0Var2 = dj0Var2;
                        if (!handler.post(runnable)) {
                            pendingSubtitleTrack.cancel();
                        }
                    } catch (Exception | OutOfMemoryError e4) {
                        e = e4;
                        dj0Var2 = dj0Var2;
                        dj0Var = dj0Var2;
                        try {
                            if (e instanceof OutOfMemoryError) {
                            }
                            message = e.getMessage();
                            pendingSubtitleTrack.cancel();
                            if (!z2) {
                            }
                            z3 = r11;
                            final String str2 = message;
                            if (z4) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            dj0Var3 = dj0Var;
                            z = z2;
                            r11 = z4;
                            if (r11) {
                                pendingSubtitleTrack.cancel();
                            }
                            if (!z) {
                                if (dj0Var3 != null) {
                                    dj0Var3.close();
                                } else if (xj2Var != null) {
                                    xj2Var.close();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        dj0Var2 = dj0Var2;
                        dj0Var = dj0Var2;
                        z4 = false;
                        dj0Var3 = dj0Var;
                        z = z2;
                        r11 = z4;
                        if (r11) {
                        }
                        if (!z) {
                        }
                        throw th;
                    }
                }
                if (!z2) {
                    dj0Var2.close();
                }
                z3 = false;
                z4 = false;
            } catch (Exception | OutOfMemoryError e5) {
                e = e5;
                dj0Var4 = dj0Var2;
                dj0Var = dj0Var4;
                z2 = false;
                r11 = !(e instanceof OutOfMemoryError) || (e instanceof wj2);
                message = e.getMessage();
                pendingSubtitleTrack.cancel();
                if (!z2) {
                    if (dj0Var != null) {
                        dj0Var.close();
                    } else if (xj2Var != null) {
                        xj2Var.close();
                    }
                }
                z3 = r11;
                final String str22 = message;
                if (z4) {
                }
            } catch (Throwable th6) {
                th = th6;
                dj0Var3 = dj0Var2;
                z = false;
                if (r11) {
                }
                if (!z) {
                }
                throw th;
            }
        } catch (Exception | OutOfMemoryError e6) {
            e = e6;
            dj0Var2 = m5153;
        } catch (Throwable th7) {
            th = th7;
            dj0Var2 = m5153;
        }
        final String str222 = message;
        if (z4) {
            this.mHandler.post(new Runnable() { // from class: i.e53
                @Override // java.lang.Runnable
                public final void run() {
                    VideoPlayerOverlay.this.lambda$loadSubtitleFromUri$39(j, str222, z3);
                }
            });
        }
    }

    public /* synthetic */ void lambda$makeLockIndicator$101(View view) {
        toggleLock();
    }

    public /* synthetic */ void lambda$makeToolbarExpandIndicator$102(View view) {
        setToolbarCollapsed(false);
    }

    public /* synthetic */ void lambda$new$0() {
        setControlsVisible(false);
    }

    public /* synthetic */ void lambda$new$1() {
        if (this.mLocked) {
            this.mLockButton.setVisibility(8);
        }
    }

    public /* synthetic */ void lambda$new$97() {
        this.mActionFeedback.setVisibility(8);
    }

    public /* synthetic */ void lambda$new$98() {
        this.mGestureIndicator.setVisibility(8);
    }

    public /* synthetic */ void lambda$onHostConfigurationChanged$30() {
        notifyAspectViewportChanged("host-configuration");
        if (applyPendingPersistedOverlayJsValues("host-configuration")) {
            return;
        }
        applyVisualBoost(this.mVisualBoostIndex, false);
    }

    public /* synthetic */ void lambda$openEqualizer$80(TextView textView, View view) {
        boolean z = !this.mEqEnabled;
        this.mEqEnabled = z;
        applyEqEnabled(z);
        applyEqualizerToggleState(textView);
        restartAutoHide();
    }

    public /* synthetic */ void lambda$openEqualizer$81(int i2, short s, Equalizer equalizer, SeekBar[] seekBarArr, short s2, TextView[] textViewArr, TextView[] textViewArr2, View view) {
        this.mEqPresetIndex = i2;
        if (i2 >= 0) {
            try {
                Iterator<Pair<Equalizer, LoudnessEnhancer>> it = this.mEqualizers.iterator();
                while (it.hasNext()) {
                    it.next().getKey().usePreset((short) i2);
                }
            } catch (Throwable unused) {
            }
            for (short s3 = 0; s3 < s; s3 = (short) (s3 + 1)) {
                short bandLevel = equalizer.getBandLevel(s3);
                seekBarArr[s3].setProgress(bandLevel - s2);
                textViewArr[s3].setText(String.format(Locale.US, this.mActivity.getString(R.string.overlay_equalizer_band_level_db), Double.valueOf(bandLevel / 100.0d)));
            }
        } else {
            short[] sArr = this.mEqCustomLevels;
            if (sArr == null || sArr.length != s) {
                this.mEqCustomLevels = new short[s];
            }
            for (short s4 = 0; s4 < s; s4 = (short) (s4 + 1)) {
                this.mEqCustomLevels[s4] = (short) (seekBarArr[s4].getProgress() + s2);
                Iterator<Pair<Equalizer, LoudnessEnhancer>> it2 = this.mEqualizers.iterator();
                while (it2.hasNext()) {
                    it2.next().getKey().setBandLevel(s4, this.mEqCustomLevels[s4]);
                }
            }
        }
        for (int i3 = 0; i3 < textViewArr2.length; i3++) {
            applyEqualizerChipState(textViewArr2[i3], i3 + (-1) == this.mEqPresetIndex);
        }
        persistEqSettings();
        restartAutoHide();
    }

    public /* synthetic */ void lambda$openEqualizer$82(short s, SeekBar[] seekBarArr, short s2, TextView[] textViewArr, SeekBar seekBar, TextView textView, TextView[] textViewArr2, View view) {
        Double valueOf = Double.valueOf(0.0d);
        this.mEqPresetIndex = -1;
        short[] sArr = this.mEqCustomLevels;
        if (sArr == null || sArr.length != s) {
            this.mEqCustomLevels = new short[s];
        }
        for (short s3 = 0; s3 < s; s3 = (short) (s3 + 1)) {
            this.mEqCustomLevels[s3] = 0;
            try {
                Iterator<Pair<Equalizer, LoudnessEnhancer>> it = this.mEqualizers.iterator();
                while (it.hasNext()) {
                    it.next().getKey().setBandLevel(s3, (short) 0);
                }
            } catch (Throwable unused) {
            }
            seekBarArr[s3].setProgress(-s2);
            textViewArr[s3].setText(String.format(Locale.US, this.mActivity.getString(R.string.overlay_equalizer_band_level_db), valueOf));
        }
        applyLoudnessGain(0);
        seekBar.setProgress(0);
        textView.setText(String.format(Locale.US, this.mActivity.getString(R.string.overlay_equalizer_loudness_db), valueOf));
        int i2 = 0;
        while (i2 < textViewArr2.length) {
            applyEqualizerChipState(textViewArr2[i2], i2 == 0);
            i2++;
        }
        persistEqSettings();
        showActionFeedback(this.mActivity.getString(R.string.overlay_eq_reset));
        restartAutoHide();
    }

    public /* synthetic */ void lambda$openEqualizer$83() {
        this.mEqualizerPopup = null;
        restoreControlsAfterPopupSelection();
    }

    public /* synthetic */ void lambda$openEqualizer$84() {
        SeekBar[] seekBarArr;
        TextView[] textViewArr;
        SeekBar seekBar;
        TextView textView;
        String str;
        VideoPlayerOverlay videoPlayerOverlay = this;
        if (videoPlayerOverlay.mReleased || videoPlayerOverlay.mLocked || videoPlayerOverlay.mInPictureInPictureMode) {
            return;
        }
        try {
            if (videoPlayerOverlay.mEqualizers.isEmpty()) {
                videoPlayerOverlay.showActionFeedback(videoPlayerOverlay.mActivity.getString(R.string.overlay_no_equalizer));
            } else {
                Equalizer key = videoPlayerOverlay.mEqualizers.get(0).getKey();
                int numberOfBands = key.getNumberOfBands();
                final short s = key.getBandLevelRange()[0];
                short s2 = key.getBandLevelRange()[1];
                short numberOfPresets = key.getNumberOfPresets();
                ScrollView scrollView = (ScrollView) videoPlayerOverlay.mInflater.inflate(R.layout.video_overlay_equalizer_popup, (ViewGroup) null, false);
                scrollView.setBackgroundDrawable(videoPlayerOverlay.getOverlayPopupBackground());
                TextView textView2 = (TextView) scrollView.findViewById(R.id.video_overlay_equalizer_title);
                TextView textView3 = (TextView) scrollView.findViewById(R.id.video_overlay_equalizer_toggle);
                LinearLayout linearLayout = (LinearLayout) scrollView.findViewById(R.id.video_overlay_equalizer_chip_list);
                SeekBar seekBar2 = (SeekBar) scrollView.findViewById(R.id.video_overlay_equalizer_loudness_seekbar);
                TextView textView4 = (TextView) scrollView.findViewById(R.id.video_overlay_equalizer_loudness_label);
                TextView textView5 = (TextView) scrollView.findViewById(R.id.video_overlay_equalizer_loudness_value);
                LinearLayout linearLayout2 = (LinearLayout) scrollView.findViewById(R.id.video_overlay_equalizer_band_list);
                TextView textView6 = (TextView) scrollView.findViewById(R.id.video_overlay_equalizer_reset);
                videoPlayerOverlay.applyOverlayPopupTextColors(textView2, false);
                videoPlayerOverlay.applyOverlayPopupTextColors(textView4, true);
                videoPlayerOverlay.applyOverlayPopupTextColors(textView5, true);
                textView6.setTextColor(videoPlayerOverlay.getOverlayAccentColor());
                videoPlayerOverlay.applyEqualizerToggleState(textView3);
                textView3.setOnClickListener(new ck2(4, videoPlayerOverlay, textView3));
                int i2 = numberOfPresets + 1;
                String[] strArr = new String[i2];
                boolean z = false;
                strArr[0] = videoPlayerOverlay.mActivity.getString(R.string.agent_custom);
                short s3 = 0;
                while (s3 < numberOfPresets) {
                    int i3 = s3 + 1;
                    strArr[i3] = key.getPresetName(s3);
                    s3 = (short) i3;
                }
                LinearLayout linearLayout3 = linearLayout2;
                final TextView[] textViewArr2 = new TextView[i2];
                final SeekBar[] seekBarArr2 = new SeekBar[numberOfBands];
                final TextView[] textViewArr3 = new TextView[numberOfBands];
                int i4 = 0;
                while (i4 < i2) {
                    int i5 = i2;
                    int i6 = numberOfBands;
                    final int i7 = i4 - 1;
                    LinearLayout linearLayout4 = linearLayout3;
                    final Equalizer equalizer = key;
                    TextView textView7 = (TextView) videoPlayerOverlay.mInflater.inflate(R.layout.video_overlay_equalizer_chip, linearLayout, z);
                    textView7.setText(strArr[i4]);
                    videoPlayerOverlay.applyEqualizerChipState(textView7, i7 == videoPlayerOverlay.mEqPresetIndex);
                    textViewArr2[i4] = textView7;
                    final short s4 = i6 == true ? (short) 1 : (short) 0;
                    textView7.setOnClickListener(new View.OnClickListener() { // from class: i.p53
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            VideoPlayerOverlay.this.lambda$openEqualizer$81(i7, s4, equalizer, seekBarArr2, s, textViewArr3, textViewArr2, view);
                        }
                    });
                    linearLayout.addView(textView7);
                    i4++;
                    linearLayout3 = linearLayout4;
                    s = s;
                    numberOfBands = i6 == true ? 1 : 0;
                    key = equalizer;
                    s2 = s2;
                    i2 = i5;
                    z = false;
                    textViewArr2 = textViewArr2;
                    seekBarArr2 = seekBarArr2;
                    textViewArr3 = textViewArr3;
                }
                LinearLayout linearLayout5 = linearLayout3;
                int i8 = numberOfBands;
                short s5 = s;
                final TextView[] textViewArr4 = textViewArr3;
                short s6 = s2;
                SeekBar[] seekBarArr3 = seekBarArr2;
                TextView[] textViewArr5 = textViewArr2;
                Equalizer equalizer2 = key;
                seekBar2.setMax(3000);
                seekBar2.setProgress(videoPlayerOverlay.mEqLoudnessGain);
                TextView[] textViewArr6 = textViewArr5;
                textView5.setText(String.format(Locale.US, videoPlayerOverlay.mActivity.getString(R.string.overlay_equalizer_loudness_db), Double.valueOf(videoPlayerOverlay.mEqLoudnessGain / 100.0d)));
                seekBar2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: acr.browser.lightning.activity.VideoPlayerOverlay.2
                    final /* synthetic */ TextView val$loudValue;

                    public AnonymousClass2(TextView textView52) {
                        r2 = textView52;
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar3, int i22, boolean z2) {
                        if (z2) {
                            VideoPlayerOverlay.this.applyLoudnessGain(i22);
                            r2.setText(String.format(Locale.US, VideoPlayerOverlay.this.mActivity.getString(R.string.overlay_equalizer_loudness_db), Double.valueOf(i22 / 100.0d)));
                        }
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar3) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar3) {
                        VideoPlayerOverlay.this.persistEqSettings();
                        VideoPlayerOverlay.this.restartAutoHide();
                    }
                });
                short s7 = 0;
                while (s7 < i8) {
                    try {
                        LinearLayout linearLayout6 = (LinearLayout) videoPlayerOverlay.mInflater.inflate(R.layout.video_overlay_equalizer_band_row, (ViewGroup) linearLayout5, false);
                        TextView textView8 = (TextView) linearLayout6.findViewById(R.id.video_overlay_equalizer_band_label);
                        SeekBar seekBar3 = (SeekBar) linearLayout6.findViewById(R.id.video_overlay_equalizer_band_seekbar);
                        TextView textView9 = (TextView) linearLayout6.findViewById(R.id.video_overlay_equalizer_band_value);
                        short s8 = s5;
                        videoPlayerOverlay.applyOverlayPopupTextColors(textView8, true);
                        videoPlayerOverlay.applyOverlayPopupTextColors(textView9, true);
                        int i9 = i8;
                        int centerFreq = equalizer2.getCenterFreq(s7) / LIVE_EDGE_TOLERANCE_MS;
                        if (centerFreq >= LIVE_EDGE_TOLERANCE_MS) {
                            seekBarArr = seekBarArr3;
                            textViewArr = textViewArr6;
                            seekBar = seekBar2;
                            textView = textView52;
                            str = String.format(Locale.US, videoPlayerOverlay.mActivity.getString(R.string.overlay_equalizer_frequency_khz), Double.valueOf(centerFreq / 1000.0d));
                        } else {
                            seekBarArr = seekBarArr3;
                            textViewArr = textViewArr6;
                            seekBar = seekBar2;
                            textView = textView52;
                            str = centerFreq + "";
                        }
                        textView8.setText(str);
                        seekBar3.setMax(s6 - s8);
                        short bandLevel = equalizer2.getBandLevel(s7);
                        seekBar3.setProgress(bandLevel - s8);
                        seekBarArr[s7] = seekBar3;
                        textView9.setText(String.format(Locale.US, videoPlayerOverlay.mActivity.getString(R.string.overlay_equalizer_band_level_db), Double.valueOf(bandLevel / 100.0d)));
                        textViewArr4[s7] = textView9;
                        short s9 = s7;
                        s5 = s8;
                        seekBarArr3 = seekBarArr;
                        TextView[] textViewArr7 = textViewArr;
                        AnonymousClass3 anonymousClass3 = new SeekBar.OnSeekBarChangeListener() { // from class: acr.browser.lightning.activity.VideoPlayerOverlay.3
                            final /* synthetic */ short val$band;
                            final /* synthetic */ SeekBar[] val$bandSliders;
                            final /* synthetic */ TextView[] val$chipViews;
                            final /* synthetic */ TextView val$levelText;
                            final /* synthetic */ short val$minLevel;
                            final /* synthetic */ short val$numBands;

                            public AnonymousClass3(short s52, short s92, TextView textView92, TextView[] textViewArr72, short s32, SeekBar[] seekBarArr32) {
                                r2 = s52;
                                r3 = s92;
                                r4 = textView92;
                                r5 = textViewArr72;
                                r6 = s32;
                                r7 = seekBarArr32;
                            }

                            @Override // android.widget.SeekBar.OnSeekBarChangeListener
                            public void onProgressChanged(SeekBar seekBar4, int i22, boolean z2) {
                                if (z2) {
                                    short s10 = (short) (i22 + r2);
                                    try {
                                        Iterator it = VideoPlayerOverlay.this.mEqualizers.iterator();
                                        while (it.hasNext()) {
                                            ((Equalizer) ((Pair) it.next()).getKey()).setBandLevel(r3, s10);
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    r4.setText(String.format(Locale.US, VideoPlayerOverlay.this.mActivity.getString(R.string.overlay_equalizer_band_level_db), Double.valueOf(s10 / 100.0d)));
                                    if (VideoPlayerOverlay.this.mEqPresetIndex >= 0) {
                                        VideoPlayerOverlay.this.mEqPresetIndex = -1;
                                        int i32 = 0;
                                        while (true) {
                                            TextView[] textViewArr8 = r5;
                                            if (i32 >= textViewArr8.length) {
                                                break;
                                            }
                                            VideoPlayerOverlay.this.applyEqualizerChipState(textViewArr8[i32], i32 == 0);
                                            i32++;
                                        }
                                    }
                                    if (VideoPlayerOverlay.this.mEqCustomLevels == null || VideoPlayerOverlay.this.mEqCustomLevels.length != r6) {
                                        VideoPlayerOverlay.this.mEqCustomLevels = new short[r6];
                                    }
                                    for (short s22 = 0; s22 < r6; s22 = (short) (s22 + 1)) {
                                        VideoPlayerOverlay.this.mEqCustomLevels[s22] = (short) (r7[s22].getProgress() + r2);
                                    }
                                }
                            }

                            @Override // android.widget.SeekBar.OnSeekBarChangeListener
                            public void onStartTrackingTouch(SeekBar seekBar4) {
                            }

                            @Override // android.widget.SeekBar.OnSeekBarChangeListener
                            public void onStopTrackingTouch(SeekBar seekBar4) {
                                VideoPlayerOverlay.this.persistEqSettings();
                                VideoPlayerOverlay.this.restartAutoHide();
                            }
                        };
                        i8 = i9 == true ? 1 : 0;
                        seekBar3.setOnSeekBarChangeListener(anonymousClass3);
                        linearLayout5.addView(linearLayout6);
                        s7 = (short) (s92 + 1);
                        videoPlayerOverlay = this;
                        seekBar2 = seekBar;
                        textView52 = textView;
                        textViewArr6 = textViewArr72;
                    } catch (Throwable th) {
                        th = th;
                        videoPlayerOverlay = this;
                        d43.m4243(videoPlayerOverlay.mActivity, th);
                        return;
                    }
                }
                final TextView[] textViewArr8 = textViewArr6;
                final SeekBar seekBar4 = seekBar2;
                final TextView textView10 = textView52;
                videoPlayerOverlay = this;
                final short s10 = s52;
                int i10 = i8;
                final SeekBar[] seekBarArr4 = seekBarArr32;
                final short s11 = i10 == true ? (short) 1 : (short) 0;
                textView6.setOnClickListener(new View.OnClickListener() { // from class: i.q53
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoPlayerOverlay.this.lambda$openEqualizer$82(s11, seekBarArr4, s10, textViewArr4, seekBar4, textView10, textViewArr8, view);
                    }
                });
                int dp = videoPlayerOverlay.dp(320);
                scrollView.measure(View.MeasureSpec.makeMeasureSpec(dp, 1073741824), 0);
                PopupWindow popupWindow = new PopupWindow((View) scrollView, dp, Math.min(scrollView.getMeasuredHeight(), videoPlayerOverlay.getHeight() - videoPlayerOverlay.dp(80)), true);
                videoPlayerOverlay.mEqualizerPopup = popupWindow;
                popupWindow.setBackgroundDrawable(videoPlayerOverlay.getOverlayPopupBackground());
                videoPlayerOverlay.mEqualizerPopup.setElevation(videoPlayerOverlay.dp(8));
                videoPlayerOverlay.mEqualizerPopup.setOnDismissListener(new h53(videoPlayerOverlay, 4));
                videoPlayerOverlay.mEqualizerPopup.showAsDropDown(videoPlayerOverlay.mBtnEqualizer, -videoPlayerOverlay.dp(140), 0);
            }
            videoPlayerOverlay.restartAutoHide();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public /* synthetic */ boolean lambda$openSubtitlePicker$35(vw0 vw0Var, int i2, int i3, Intent intent) {
        if (i2 != 167) {
            return false;
        }
        vw0Var.setActivityResultListener(null);
        if (!this.mReleased && !this.mLocked && !this.mInPictureInPictureMode && this.mHasActiveVideo) {
            restartAutoHide();
            if (i3 != -1 || intent == null || intent.getData() == null) {
                showActionFeedback(this.mActivity.getString(R.string.no_file_selected));
            } else {
                loadSubtitleFromUri(intent.getData());
            }
        }
        return true;
    }

    public /* synthetic */ void lambda$prepareSubtitleRenderer$56(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        updateSubtitleBottomPadding();
    }

    public static /* synthetic */ void lambda$readAllBytes$41(InputStream inputStream) {
        try {
            inputStream.close();
        } catch (IOException unused) {
        }
    }

    private /* synthetic */ void lambda$restoreControlsAfterPopupSelection$31() {
        if (this.mReleased || this.mLocked || this.mInPictureInPictureMode) {
            return;
        }
        bringOverlayToFrontForControls();
        setControlsVisible(true);
    }

    public /* synthetic */ void lambda$rotateScreen$90() {
        int i2;
        resetPinchZoom();
        prepareAspectViewportChange("overlay-rotate");
        int i3 = this.mActivity.getResources().getConfiguration().orientation;
        Activity activity = this.mActivity;
        if (i3 == 2) {
            activity.setRequestedOrientation(7);
            if (this.mUiSettings.shouldPersist("rotation")) {
                this.mUiSettings.setRotation(TOOLBAR_POSITION_PORTRAIT);
            }
            i2 = R.string.overlay_portrait;
        } else {
            activity.setRequestedOrientation(6);
            if (this.mUiSettings.shouldPersist("rotation")) {
                this.mUiSettings.setRotation(TOOLBAR_POSITION_LANDSCAPE);
            }
            i2 = R.string.overlay_landscape;
        }
        showActionFeedback(this.mActivity.getString(i2));
        restartAutoHide();
    }

    public static /* synthetic */ boolean lambda$setupTouchListener$95(View view, MotionEvent motionEvent) {
        return false;
    }

    public /* synthetic */ void lambda$showAspectRatioSelector$65(int i2, View view) {
        this.mAspectIndex = i2;
        if (this.mPinchScale != 1.0f || this.mPanX != 0.0f || this.mPanY != 0.0f) {
            resetPinchZoom();
        }
        applyAspectRatio(i2);
        updateToolbarIconLabel(this.mBtnScale);
        if (this.mUiSettings.shouldPersist("scale")) {
            this.mUiSettings.setScale(ASPECT_MODE_KEYS[i2]);
        }
        showActionFeedback(this.mActivity.getString(R.string.overlay_aspect_ratio_x, getAspectModeLabel(i2)));
        PopupWindow popupWindow = this.mAspectPopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.mAspectPopup = null;
        restoreControlsAfterPopupSelection();
    }

    public /* synthetic */ void lambda$showAspectRatioSelector$66() {
        this.mAspectPopup = null;
        restoreControlsAfterPopupSelection();
    }

    public static /* synthetic */ void lambda$showAspectRatioSelector$67(View view, ScrollView scrollView) {
        scrollView.scrollTo(0, Math.max(0, view.getTop() - (scrollView.getHeight() / 3)));
    }

    public static /* synthetic */ void lambda$showCustomSpeedDialog$57(mi1 mi1Var, CharSequence charSequence) {
    }

    public void lambda$showCustomSpeedDialog$58(mi1 mi1Var, m30 m30Var) {
        try {
            float parseFloat = Float.parseFloat(mi1Var.f9660.getText().toString().trim().replace(',', '.'));
            if (!Float.isNaN(parseFloat)) {
                float[] fArr = PLAYBACK_SPEEDS;
                if (parseFloat >= fArr[0] && parseFloat <= fArr[fArr.length - 1]) {
                    setPlaybackSpeed(parseFloat);
                    mi1Var.dismiss();
                    return;
                }
            }
        } catch (NumberFormatException unused) {
        }
        mi1Var.f9660.setError(this.mActivity.getString(R.string.overlay_custom_speed_hint));
    }

    public /* synthetic */ void lambda$showCustomSpeedDialog$60(DialogInterface dialogInterface) {
        this.mCustomSpeedDialog = null;
        restoreControlsAfterPopupSelection();
    }

    public static /* synthetic */ void lambda$showJumpToTimeDialog$91(mi1 mi1Var, CharSequence charSequence) {
    }

    public void lambda$showJumpToTimeDialog$92(mi1 mi1Var, m30 m30Var) {
        long parseSeekTimeMs = parseSeekTimeMs(mi1Var.f9660.getText().toString().trim());
        if (parseSeekTimeMs < 0 || parseSeekTimeMs > this.mLastDurationMs || this.mIsLive || !canSeek()) {
            mi1Var.f9660.setError(this.mActivity.getString(R.string.overlay_jump_to_time_error, formatTime(0L), formatTime(this.mLastDurationMs)));
        } else {
            seekTo(parseSeekTimeMs);
            mi1Var.dismiss();
        }
    }

    public /* synthetic */ void lambda$showJumpToTimeDialog$94(DialogInterface dialogInterface) {
        this.mJumpToTimeDialog = null;
        restoreControlsAfterPopupSelection();
    }

    public /* synthetic */ void lambda$showSpeedSelector$61(int i2, View view) {
        setPlaybackSpeed(PLAYBACK_SPEEDS[i2]);
        PopupWindow popupWindow = this.mSpeedPopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.mSpeedPopup = null;
        restoreControlsAfterPopupSelection();
    }

    public /* synthetic */ void lambda$showSpeedSelector$62(View view) {
        PopupWindow popupWindow = this.mSpeedPopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        showCustomSpeedDialog();
    }

    public /* synthetic */ void lambda$showSpeedSelector$63() {
        this.mSpeedPopup = null;
        restoreControlsAfterPopupSelection();
    }

    public static /* synthetic */ void lambda$showSpeedSelector$64(View view, ScrollView scrollView) {
        scrollView.scrollTo(0, Math.max(0, view.getTop() - (scrollView.getHeight() / 3)));
    }

    public static /* synthetic */ void lambda$showSubtitleDelayDialog$52(mi1 mi1Var, CharSequence charSequence) {
    }

    public void lambda$showSubtitleDelayDialog$53(LoadedSubtitle loadedSubtitle, mi1 mi1Var, m30 m30Var) {
        if (!this.mReleased && this.mSelectedSubtitle == loadedSubtitle) {
            try {
                long parseInt = Integer.parseInt(mi1Var.f9660.getText().toString().trim());
                setSubtitleDelay(loadedSubtitle, parseInt);
                showActionFeedback(formatSubtitleDelay(parseInt));
            } catch (NumberFormatException unused) {
                mi1Var.f9660.setError(this.mActivity.getString(R.string.overlay_subtitle_delay_invalid));
                return;
            }
        }
        mi1Var.dismiss();
    }

    public /* synthetic */ void lambda$showSubtitleDelayDialog$55(DialogInterface dialogInterface) {
        this.mSubtitleDelayDialog = null;
        restoreControlsAfterPopupSelection();
    }

    public /* synthetic */ void lambda$showSubtitleSelector$42(View view) {
        PopupWindow popupWindow = this.mSubtitlePopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.mSubtitlePopup = null;
        openSubtitlePicker();
    }

    public /* synthetic */ void lambda$showSubtitleSelector$43(View view) {
        if (trySetSelectedSubtitle(null)) {
            Activity activity = this.mActivity;
            showActionFeedback(activity.getString(R.string.overlay_x_off, activity.getString(R.string.subtitles)));
            PopupWindow popupWindow = this.mSubtitlePopup;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            this.mSubtitlePopup = null;
            restoreControlsAfterPopupSelection();
        }
    }

    public /* synthetic */ void lambda$showSubtitleSelector$44(LoadedSubtitle loadedSubtitle, View view) {
        showSubtitleDelayDialog(loadedSubtitle);
    }

    public /* synthetic */ void lambda$showSubtitleSelector$45(LoadedSubtitle loadedSubtitle, TextView textView, View view) {
        setSubtitleDelay(loadedSubtitle, loadedSubtitle.delayMs - 500);
        textView.setText(this.mActivity.getString(R.string.overlay_subtitle_delay_value_edit, formatSubtitleDelay(loadedSubtitle.delayMs)));
    }

    public /* synthetic */ void lambda$showSubtitleSelector$46(LoadedSubtitle loadedSubtitle, TextView textView, View view) {
        setSubtitleDelay(loadedSubtitle, loadedSubtitle.delayMs + 500);
        textView.setText(this.mActivity.getString(R.string.overlay_subtitle_delay_value_edit, formatSubtitleDelay(loadedSubtitle.delayMs)));
    }

    public /* synthetic */ void lambda$showSubtitleSelector$47(LoadedSubtitle loadedSubtitle, TextView textView, View view) {
        setSubtitleDelay(loadedSubtitle, 0L);
        textView.setText(this.mActivity.getString(R.string.overlay_subtitle_delay_value_edit, formatSubtitleDelay(loadedSubtitle.delayMs)));
    }

    public /* synthetic */ void lambda$showSubtitleSelector$48(LoadedSubtitle loadedSubtitle, View view) {
        if (trySetSelectedSubtitle(loadedSubtitle)) {
            showActionFeedback(this.mActivity.getString(R.string.overlay_subtitle_selected, loadedSubtitle.name));
            PopupWindow popupWindow = this.mSubtitlePopup;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            this.mSubtitlePopup = null;
            restoreControlsAfterPopupSelection();
        }
    }

    public /* synthetic */ void lambda$showSubtitleSelector$49(LoadedSubtitle loadedSubtitle, LinearLayout linearLayout, LinearLayout linearLayout2, View view) {
        PopupWindow popupWindow;
        boolean z = loadedSubtitle == this.mSelectedSubtitle;
        removeLoadedSubtitle(loadedSubtitle);
        linearLayout.removeView(linearLayout2);
        if ((z || this.mLoadedSubtitles.isEmpty()) && (popupWindow = this.mSubtitlePopup) != null) {
            popupWindow.dismiss();
        }
    }

    public /* synthetic */ void lambda$showSubtitleSelector$50() {
        this.mSubtitlePopup = null;
        restoreControlsAfterPopupSelection();
    }

    public static /* synthetic */ void lambda$showSubtitleSelector$51(View view, ScrollView scrollView) {
        scrollView.scrollTo(0, Math.max(0, view.getTop() - (scrollView.getHeight() / 3)));
    }

    public void lambda$showVideoDetailsDialog$72(mi1 mi1Var, m30 m30Var) {
        if (d43.m4371(this.mActivity, mi1Var.f9659.getText().toString(), false)) {
            Activity activity = this.mActivity;
            d43.m4244(activity, activity.getString(R.string.x_copied_to_clipboard, activity.getString(R.string.overlay_video_info)), 1);
        }
    }

    public /* synthetic */ void lambda$showVideoDetailsDialog$73(DialogInterface dialogInterface) {
        if (this.mVideoDetailsDialog == dialogInterface) {
            this.mVideoDetailsDialog = null;
        }
        restoreControlsAfterPopupSelection();
    }

    public /* synthetic */ void lambda$showVideoDetailsDialog$74(mi1 mi1Var, LightningView lightningView, String str, String str2, String str3) {
        int i2;
        int i3;
        int i4;
        if (this.mReleased || this.mLocked || this.mInPictureInPictureMode || this.mVideoDetailsDialog != mi1Var) {
            return;
        }
        String resolveMediaUrl = resolveMediaUrl(lightningView, this.mVideoUrl);
        long j = this.mLastDurationMs;
        String decodeJavascriptString = decodeJavascriptString(str3);
        int i5 = 0;
        if (decodeJavascriptString.isEmpty()) {
            i4 = 0;
            i3 = 0;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(decodeJavascriptString);
                String optString = jSONObject.optString("u", "");
                if (!optString.isEmpty()) {
                    resolveMediaUrl = resolveMediaUrl(lightningView, optString);
                }
                long mediaTimeMs = toMediaTimeMs(jSONObject.optDouble("d", 0.0d));
                if (mediaTimeMs > 0) {
                    j = mediaTimeMs;
                }
                int optInt = jSONObject.optInt("w", 0);
                try {
                    i5 = jSONObject.optInt("h", 0);
                } catch (JSONException unused) {
                }
                int i6 = i5;
                i5 = optInt;
                i2 = i6;
            } catch (JSONException unused2) {
                i2 = 0;
            }
            i3 = i2;
            i4 = i5;
        }
        mi1Var.m7285(buildVideoDetailsContent(str, resolveMediaUrl, str2, j, i4, i3));
    }

    public /* synthetic */ void lambda$showVisualBoostSelector$85(int i2, View view) {
        applyVisualBoost(i2, true);
        PopupWindow popupWindow = this.mVisualBoostPopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.mVisualBoostPopup = null;
        restoreControlsAfterPopupSelection();
    }

    public /* synthetic */ void lambda$showVisualBoostSelector$86() {
        this.mVisualBoostPopup = null;
        restoreControlsAfterPopupSelection();
    }

    public static /* synthetic */ void lambda$showVisualBoostSelector$87(View view, ScrollView scrollView) {
        scrollView.scrollTo(0, Math.max(0, view.getTop() - (scrollView.getHeight() / 3)));
    }

    public /* synthetic */ void lambda$toggleLoop$32(boolean[] zArr, String str) {
        Boolean applyLoopJavascriptResult = applyLoopJavascriptResult(str);
        if (zArr[0] || applyLoopJavascriptResult == null) {
            return;
        }
        showActionFeedback(this.mActivity.getString(applyLoopJavascriptResult.booleanValue() ? R.string.overlay_loop_on : R.string.overlay_loop_off));
    }

    public /* synthetic */ void lambda$toggleLoop$33(boolean[] zArr) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.evaluateJavascript(buildLoopSnapshotJavascript(), new sy0(2, this, zArr));
        }
    }

    public /* synthetic */ void lambda$toggleLoop$34(String str) {
        Boolean applyLoopJavascriptResult = applyLoopJavascriptResult(str);
        boolean[] zArr = {false};
        if (applyLoopJavascriptResult != null && isLoopJavascriptResultConfirmed(str)) {
            showActionFeedback(this.mActivity.getString(applyLoopJavascriptResult.booleanValue() ? R.string.overlay_loop_on : R.string.overlay_loop_off));
            zArr[0] = true;
        }
        restartAutoHide();
        postDelayed(new bt1(23, this, zArr), 350L);
    }

    public /* synthetic */ void lambda$triggerDownload$68() {
        new ei1(this.mActivity).title(R.string.title_error).content(R.string.no_file_to_download).positiveText(R.string.action_ok).show();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (r4.isEmpty() == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void lambda$triggerDownload$69(LightningView lightningView, String str, String str2) {
        String str3;
        if (str2 != null) {
            str3 = d43.m4251(str2, "\"").trim();
            if (!str3.equals("null")) {
            }
        }
        str3 = "";
        if (str3.isEmpty()) {
            p7.m8078().m8117(new d53(this, 11));
        } else {
            this.mVideoUrl = str3;
            triggerDownloadForUrl(lightningView, str, str3);
        }
    }

    public /* synthetic */ void lambda$triggerDownloadForUrl$70() {
        new ei1(this.mActivity).title(R.string.title_error).content(R.string.no_file_to_download).positiveText(R.string.action_ok).show();
    }

    public /* synthetic */ void lambda$triggerDownloadForUrl$71(LightningView lightningView, String str, String str2) {
        lightningView.getDownloadListener().onDownloadStartOverlayVideoPlayer(str, str2, lightningView.getUserAgentString(), this.mVideoContentType);
    }

    public /* synthetic */ void lambda$updateActionFeedbackPosition$96() {
        if (this.mActionFeedback.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            this.mActionFeedback.setRotation(0.0f);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mActionFeedback.getLayoutParams();
            layoutParams.leftMargin = 0;
            layoutParams.topMargin = 0;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = 0;
            int dp = dp(4);
            ToolbarMovementBounds toolbarMovementBounds = getToolbarMovementBounds(0, 0);
            int i2 = toolbarMovementBounds.minLeft;
            int i3 = toolbarMovementBounds.minTop;
            int max = Math.max(i2, toolbarMovementBounds.availableWidth + i2);
            int max2 = Math.max(i3, toolbarMovementBounds.minTop + toolbarMovementBounds.availableHeight);
            int max3 = Math.max(1, max - i2);
            int max4 = Math.max(1, max2 - i3);
            this.mActionFeedback.setMaxWidth(max3);
            this.mActionFeedback.measure(View.MeasureSpec.makeMeasureSpec(max3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(max4, Integer.MIN_VALUE));
            int max5 = Math.max(1, Math.min(max3, this.mActionFeedback.getMeasuredWidth()));
            int max6 = Math.max(1, Math.min(max4, this.mActionFeedback.getMeasuredHeight()));
            Rect actionFeedbackAnchorRect = getActionFeedbackAnchorRect(i2, i3, max, max2);
            int clamp = clamp(actionFeedbackAnchorRect.centerX() - (max5 / 2), i2, Math.max(i2, max - max5));
            int clamp2 = clamp(actionFeedbackAnchorRect.centerY() - (max6 / 2), i3, Math.max(i3, max2 - max6));
            int effectiveToolbarPosition = getEffectiveToolbarPosition();
            if (isToolbarSidePosition(effectiveToolbarPosition)) {
                int i4 = actionFeedbackAnchorRect.right + dp;
                int i5 = (actionFeedbackAnchorRect.left - dp) - max5;
                if (effectiveToolbarPosition != 1) {
                    i5 = i4;
                    i4 = i5;
                }
                if (i4 >= i2 && i4 + max5 <= max) {
                    clamp = i4;
                } else if (i5 < i2 || max5 + i5 > max) {
                    int i6 = actionFeedbackAnchorRect.bottom + dp;
                    if (i6 + max6 <= max2) {
                        clamp2 = i6;
                    } else {
                        int i7 = (actionFeedbackAnchorRect.top - dp) - max6;
                        if (i7 >= i3) {
                            clamp2 = i7;
                        }
                    }
                } else {
                    clamp = i5;
                }
            } else {
                int i8 = actionFeedbackAnchorRect.bottom + dp;
                int i9 = (actionFeedbackAnchorRect.top - dp) - max6;
                if (effectiveToolbarPosition == 3) {
                    i9 = i8;
                    i8 = i9;
                }
                if (i8 >= i3 && i8 + max6 <= max2) {
                    clamp2 = i8;
                } else if (i9 < i3 || max6 + i9 > max2) {
                    int i10 = actionFeedbackAnchorRect.right + dp;
                    int i11 = (actionFeedbackAnchorRect.left - dp) - max5;
                    if (max5 + i10 <= max) {
                        clamp = i10;
                    } else if (i11 >= i2) {
                        clamp = i11;
                    }
                } else {
                    clamp2 = i9;
                }
            }
            layoutParams.gravity = 51;
            layoutParams.leftMargin = clamp;
            layoutParams.topMargin = clamp2;
            this.mActionFeedback.setLayoutParams(layoutParams);
        }
    }

    private void loadPersistedToolbarPosition() {
        JSONObject jSONObject;
        Integer exactJsonInteger;
        clearToolbarCustomPositions();
        this.mToolbarPositionOrientation = getToolbarPositionOrientation();
        applyToolbarPositionForCurrentOrientation();
        String toolbarPosition = this.mUiSettings.shouldPersist(UISettings.PERSIST_TOOLBAR_POSITION) ? this.mUiSettings.getToolbarPosition() : null;
        if (TextUtils.isEmpty(toolbarPosition)) {
            return;
        }
        try {
            jSONObject = new JSONObject(toolbarPosition);
            exactJsonInteger = getExactJsonInteger(jSONObject, TOOLBAR_POSITION_VERSION);
        } catch (JSONException unused) {
        }
        if (exactJsonInteger == null || exactJsonInteger.intValue() != 2) {
            return;
        }
        ToolbarOrientationState readToolbarPositionObject = readToolbarPositionObject(jSONObject.optJSONObject(TOOLBAR_POSITION_PORTRAIT));
        ToolbarOrientationState readToolbarPositionObject2 = readToolbarPositionObject(jSONObject.optJSONObject(TOOLBAR_POSITION_LANDSCAPE));
        if (readToolbarPositionObject == null || readToolbarPositionObject2 == null) {
            return;
        }
        int i2 = readToolbarPositionObject.position;
        ToolbarOrientationState toolbarOrientationState = this.mPortraitToolbarPosition;
        if (i2 == toolbarOrientationState.position && readToolbarPositionObject2.position == this.mLandscapeToolbarPosition.position) {
            toolbarOrientationState.copyCustomPositionFrom(readToolbarPositionObject);
            this.mLandscapeToolbarPosition.copyCustomPositionFrom(readToolbarPositionObject2);
            applyToolbarPositionForCurrentOrientation();
        }
    }

    private void loadSubtitleFromUri(Uri uri) {
        if (this.mReleased || this.mLocked || this.mInPictureInPictureMode || !this.mHasActiveVideo) {
            return;
        }
        LoadedSubtitle findLoadedSubtitleByUri = findLoadedSubtitleByUri(uri);
        if (findLoadedSubtitleByUri != null) {
            hideSubtitleLoadingFeedback();
            Activity activity = this.mActivity;
            d43.m4315(activity, activity.getString(R.string.overlay_subtitle_already_loaded, findLoadedSubtitleByUri.name), 1);
            restartAutoHide();
            return;
        }
        cancelSubtitleLoad();
        long j = this.mSubtitleLoadGeneration;
        CancellationSignal cancellationSignal = new CancellationSignal();
        this.mSubtitleLoadCancellation = cancellationSignal;
        PendingSubtitleTrack pendingSubtitleTrack = new PendingSubtitleTrack(0);
        this.mPendingSubtitleTrack = pendingSubtitleTrack;
        removeAutoHide();
        this.mSubtitleLoadingDialog = new ei1(this.mActivity).title(R.string.subtitles).content(R.string.overlay_subtitle_loading).progress(true, 0).negativeText(R.string.action_cancel).onNegative(new j53(this, 0)).cancelListener(new gk0(this, 8)).show();
        this.mSubtitleLoadTask = p7.m8078().m8100().submit(new m0(this, cancellationSignal, uri, pendingSubtitleTrack, j));
    }

    private ImageView makeIcon(int i2, String str) {
        ImageView imageView = (ImageView) this.mInflater.inflate(R.layout.video_overlay_toolbar_icon, (ViewGroup) null, false);
        imageView.setImageResource(i2);
        imageView.setContentDescription(str);
        return imageView;
    }

    private LinearLayout makeIconColumn() {
        return (LinearLayout) this.mInflater.inflate(R.layout.video_overlay_toolbar_column, (ViewGroup) this.mTopBar, false);
    }

    private LinearLayout makeIconRow(boolean z) {
        return makeIconRow(z, false);
    }

    private LinearLayout makeIconRow(boolean z, boolean z2) {
        LinearLayout linearLayout = (LinearLayout) this.mInflater.inflate(R.layout.video_overlay_toolbar_row, (ViewGroup) this.mTopBar, false);
        linearLayout.setGravity((z || z2) ? NavigationBarView.ITEM_GRAVITY_START_CENTER : 17);
        return linearLayout;
    }

    private View makeLockIndicator() {
        ImageView imageView = (ImageView) this.mInflater.inflate(R.layout.video_overlay_lock_button, (ViewGroup) this, false);
        imageView.setImageResource(R.drawable.ic_overlay_lock_open);
        imageView.setContentDescription(this.mActivity.getString(R.string.overlay_unlock));
        imageView.setOnClickListener(new g53(this, 1));
        return imageView;
    }

    private GradientDrawable makeRoundedBackground(int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(dp(i3));
        return gradientDrawable;
    }

    private LinearLayout makeSelectorOptionRow(ViewGroup viewGroup, String str, boolean z) {
        LinearLayout linearLayout = (LinearLayout) this.mInflater.inflate(R.layout.video_overlay_selector_popup_row, viewGroup, false);
        linearLayout.setContentDescription(str);
        TextView textView = (TextView) linearLayout.findViewById(R.id.video_overlay_selector_row_text);
        textView.setText(str);
        applyOverlayPopupTextColors(textView, false);
        TextView textView2 = (TextView) linearLayout.findViewById(R.id.video_overlay_selector_row_check);
        textView2.setText("✓");
        textView2.setTextColor(getOverlayAccentColor());
        textView2.setVisibility(z ? 0 : 8);
        return linearLayout;
    }

    private LinearLayout makeSubtitleOptionRow(ViewGroup viewGroup, String str, boolean z) {
        LinearLayout linearLayout = (LinearLayout) this.mInflater.inflate(R.layout.video_overlay_subtitle_popup_row, viewGroup, false);
        linearLayout.setContentDescription(str);
        TextView textView = (TextView) linearLayout.findViewById(R.id.video_overlay_subtitle_row_check);
        textView.setText(z ? "✓" : "");
        textView.setTextColor(getOverlayAccentColor());
        TextView textView2 = (TextView) linearLayout.findViewById(R.id.video_overlay_subtitle_row_text);
        textView2.setText(str);
        applyOverlayPopupTextColors(textView2, false);
        return linearLayout;
    }

    private View makeToolbarExpandIndicator() {
        ImageView imageView = (ImageView) this.mInflater.inflate(R.layout.video_overlay_lock_button, (ViewGroup) this, false);
        imageView.setImageResource(R.drawable.ic_action_expand);
        imageView.setContentDescription(this.mActivity.getString(R.string.overlay_expand_toolbar));
        imageView.setOnClickListener(new g53(this, 28));
        return imageView;
    }

    private View makeToolbarItem(View view) {
        LinearLayout linearLayout;
        if (!shouldShowToolbarIconLabel(view)) {
            view.setTag(R.id.video_overlay_toolbar_icon_label, null);
            return view;
        }
        TextView toolbarIconLabel = getToolbarIconLabel(view);
        ViewParent parent = toolbarIconLabel != null ? toolbarIconLabel.getParent() : null;
        if (parent instanceof LinearLayout) {
            linearLayout = (LinearLayout) parent;
            detachFromParent(linearLayout);
        } else {
            linearLayout = (LinearLayout) this.mInflater.inflate(R.layout.video_overlay_toolbar_item, (ViewGroup) this.mTopBar, false);
            linearLayout.setOnClickListener(new nr2(view, 8));
            linearLayout.setOnLongClickListener(new c4(view, 15));
            linearLayout.setFocusable(false);
            linearLayout.setImportantForAccessibility(2);
        }
        linearLayout.setContentDescription(view.getContentDescription());
        detachFromParent(view);
        linearLayout.addView(view, 0, iconLp());
        TextView textView = (TextView) linearLayout.findViewById(R.id.video_overlay_toolbar_icon_label);
        textView.setText(getToolbarShortLabel(view));
        int currentTextColor = textView.getCurrentTextColor();
        int i2 = this.mToolbarIconColor;
        if (currentTextColor != i2) {
            textView.setTextColor(i2);
        }
        textView.setMaxEms(8);
        view.setTag(R.id.video_overlay_toolbar_icon_label, textView);
        return linearLayout;
    }

    private void normalizeToolbarCustomPositionFromCurrentLayout() {
        int clamp;
        int i2;
        int i3;
        LinearLayout linearLayout = this.mTopBar;
        if (linearLayout == null || !(linearLayout.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        int estimateFloatingToolbarWidth = estimateFloatingToolbarWidth();
        int floatingToolbarPlacementHeight = getFloatingToolbarPlacementHeight();
        if (estimateFloatingToolbarWidth <= 0 || floatingToolbarPlacementHeight <= 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mTopBar.getLayoutParams();
        ToolbarMovementBounds toolbarMovementBounds = getToolbarMovementBounds(estimateFloatingToolbarWidth, floatingToolbarPlacementHeight);
        if (isToolbarSidePosition()) {
            clamp = clamp(layoutParams.leftMargin, toolbarMovementBounds.minLeft, toolbarMovementBounds.maxLeft);
            i2 = toolbarMovementBounds.minLeft;
            i3 = toolbarMovementBounds.maxLeft;
        } else {
            clamp = clamp(layoutParams.topMargin, toolbarMovementBounds.minTop, toolbarMovementBounds.maxTop);
            i2 = toolbarMovementBounds.minTop;
            i3 = toolbarMovementBounds.maxTop;
        }
        this.mToolbarCustomOffsetRatio = ratioFromValue(clamp, i2, i3);
    }

    private void noteUnderlyingTouch(int i2) {
        if (i2 == 0) {
            this.mUnderlyingTouchOpen = true;
        } else if (i2 == 1 || i2 == 3) {
            this.mUnderlyingTouchOpen = false;
        }
    }

    private void notifyAspectViewportChanged(String str) {
        if (this.mCallback == null || this.mReleased || this.mAspectIndex == 0) {
            return;
        }
        this.mCallback.evaluateJavascript(f30.m5288("(function(){return window._idmNotifyAspectViewportChanged ? window._idmNotifyAspectViewportChanged('", str, "') : 'n/a';})()"), null);
    }

    private static MotionEvent obtainCancelEvent() {
        long uptimeMillis = SystemClock.uptimeMillis();
        return MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
    }

    private void onSubtitleButtonClicked() {
        if (this.mLocked || !this.mHasActiveVideo) {
            return;
        }
        if (this.mLoadedSubtitles.isEmpty()) {
            openSubtitlePicker();
        } else {
            showSubtitleSelector();
        }
    }

    public boolean onToolbarDragHandleTouch(View view, MotionEvent motionEvent) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i2 = 0;
        if (!this.mToolbarDragEnabled || this.mToolbarCollapsed || this.mLocked) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                ViewParent parent = view.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
                if (this.mToolbarDragging) {
                    if (getToolbarDragPointerInParent(view, motionEvent, this.mToolbarDragPointerInParent)) {
                        boolean isToolbarSidePosition = isToolbarSidePosition();
                        float[] fArr = this.mToolbarDragPointerInParent;
                        if (isToolbarSidePosition) {
                            f = fArr[0];
                            f2 = this.mToolbarDragStartPointerX;
                        } else {
                            f = fArr[1];
                            f2 = this.mToolbarDragStartPointerY;
                        }
                        updateToolbarCustomPositionFromDrag(Math.round(f - f2) + this.mToolbarDragStartPosition);
                    }
                    persistToolbarPositionIfNeeded();
                    this.mToolbarDragLastTapUpMs = 0L;
                    clearToolbarDragState();
                    updateToolbarDragButtonVisibility();
                    restartAutoHide();
                } else {
                    handleToolbarDragTap(view, motionEvent);
                    clearToolbarDragState();
                    resumePendingToolbarPositionClampAfterToolbarTouch();
                    restartAutoHide();
                }
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    ViewParent parent2 = view.getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(false);
                    }
                    if (this.mToolbarDragging) {
                        applyToolbarPositionForCurrentOrientation();
                        clearToolbarDragState();
                        updateToolbarDragButtonVisibility();
                        applyToolbarPositionLayout();
                        restartAutoHide();
                    }
                    clearToolbarDragState();
                    resumePendingToolbarPositionClampAfterToolbarTouch();
                    restartAutoHide();
                }
            } else if (getToolbarDragPointerInParent(view, motionEvent, this.mToolbarDragPointerInParent)) {
                boolean isToolbarSidePosition2 = isToolbarSidePosition();
                float[] fArr2 = this.mToolbarDragPointerInParent;
                if (isToolbarSidePosition2) {
                    f3 = fArr2[0];
                    f4 = this.mToolbarDragStartPointerX;
                } else {
                    f3 = fArr2[1];
                    f4 = this.mToolbarDragStartPointerY;
                }
                float f7 = f3 - f4;
                if (!this.mToolbarDragging) {
                    if (Math.abs(f7) >= this.mToolbarDragTouchSlop && motionEvent.getEventTime() - motionEvent.getDownTime() >= ViewConfiguration.getTapTimeout()) {
                        if (isToolbarSidePosition2) {
                            f5 = this.mToolbarDragStartPointerX + (f7 > 0.0f ? this.mToolbarDragTouchSlop : -r0);
                            this.mToolbarDragStartPointerX = f5;
                            f6 = this.mToolbarDragPointerInParent[0];
                        } else {
                            f5 = this.mToolbarDragStartPointerY + (f7 > 0.0f ? this.mToolbarDragTouchSlop : -r0);
                            this.mToolbarDragStartPointerY = f5;
                            f6 = this.mToolbarDragPointerInParent[1];
                        }
                        f7 = f6 - f5;
                        clearPendingToolbarPositionClamp();
                    }
                }
                this.mToolbarDragging = true;
                updateToolbarCustomPositionFromDrag(Math.round(f7) + this.mToolbarDragStartPosition);
            }
        } else {
            if (!getToolbarDragPointerInParent(view, motionEvent, this.mToolbarDragPointerInParent)) {
                return false;
            }
            this.mToolbarDragging = false;
            this.mToolbarDragHandleTouchActive = true;
            float[] fArr3 = this.mToolbarDragPointerInParent;
            this.mToolbarDragStartPointerX = fArr3[0];
            this.mToolbarDragStartPointerY = fArr3[1];
            if (this.mTopBar != null) {
                boolean isToolbarSidePosition3 = isToolbarSidePosition();
                LinearLayout linearLayout = this.mTopBar;
                i2 = isToolbarSidePosition3 ? linearLayout.getLeft() : linearLayout.getTop();
            }
            this.mToolbarDragStartPosition = i2;
            this.mToolbarDragWidth = getToolbarDragStartWidth();
            int toolbarDragStartHeight = getToolbarDragStartHeight();
            this.mToolbarDragHeight = toolbarDragStartHeight;
            this.mToolbarDragBounds = getToolbarMovementBounds(this.mToolbarDragWidth, toolbarDragStartHeight);
            removeAutoHide();
            ViewParent parent3 = view.getParent();
            if (parent3 != null) {
                parent3.requestDisallowInterceptTouchEvent(true);
            }
        }
        return true;
    }

    private void openEqualizer() {
        PopupWindow popupWindow = this.mEqualizerPopup;
        if (popupWindow == null || !popupWindow.isShowing()) {
            ensureEqualizer(false, new d53(this, 13));
        } else {
            this.mEqualizerPopup.dismiss();
            this.mEqualizerPopup = null;
        }
    }

    private void openSubtitlePicker() {
        if (this.mLocked || !this.mHasActiveVideo) {
            return;
        }
        PopupWindow popupWindow = this.mSubtitlePopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
            this.mSubtitlePopup = null;
        }
        Activity activity = this.mActivity;
        if (!(activity instanceof vw0)) {
            d43.m4315(activity, activity.getString(R.string.some_error_occurred), 1);
            return;
        }
        removeAutoHide();
        vw0 vw0Var = (vw0) this.mActivity;
        vw0Var.setActivityResultListener(new x12(11, this, vw0Var));
        if (rz0.m9038(167, this.mActivity, "*/*")) {
            return;
        }
        vw0Var.setActivityResultListener(null);
        restartAutoHide();
    }

    public static long parseSeekTimeMs(String str) {
        String[] split = str.split(":", -1);
        int length = split.length;
        if (length >= 2 && length <= 3) {
            long j = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (split[i2].matches("[0-9]+")) {
                    try {
                        int parseInt = Integer.parseInt(split[i2]);
                        if (i2 <= 0 || parseInt < 60) {
                            j = (j * 60) + parseInt;
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
            return j * 1000;
        }
        return -1L;
    }

    public void persistEqSettings() {
        if (this.mUiSettings.shouldPersist("equalizer")) {
            UISettings uISettings = this.mUiSettings;
            boolean z = this.mEqEnabled;
            int i2 = this.mEqLoudnessGain;
            int i3 = this.mEqPresetIndex;
            uISettings.persistEqSettings(z, i2, i3, i3 == -1 ? this.mEqCustomLevels : null);
        }
    }

    private void persistToolbarPositionIfNeeded() {
        if (this.mToolbarCustomPosition) {
            normalizeToolbarCustomPositionFromCurrentLayout();
            saveCurrentToolbarPositionToMemory();
            if (this.mUiSettings.shouldPersist(UISettings.PERSIST_TOOLBAR_POSITION)) {
                writeToolbarPositionsToSettings();
            }
        }
    }

    private void persistVerticalGestureValue() {
        boolean z = this.mLeftSide;
        UISettings uISettings = this.mUiSettings;
        if (z) {
            if (uISettings.shouldPersist("brightness")) {
                this.mUiSettings.setBrightness(String.valueOf(getCurrentBrightness()));
            }
        } else if (uISettings.shouldPersist("volume")) {
            this.mUiSettings.setVolume(String.valueOf(this.mAudioManager.getStreamVolume(3)));
        }
    }

    private void prepareAspectViewportChange(String str) {
        if (this.mCallback == null || this.mReleased || this.mAspectIndex == 0) {
            return;
        }
        this.mCallback.evaluateJavascript(f30.m5288("(function(){return window._idmPrepareAspectViewportChange ? window._idmPrepareAspectViewportChange('", str, "') : 'n/a';})()"), null);
    }

    private void prepareSubtitleRenderer() {
        if (this.mReleased) {
            this.mSubtitleView = null;
            this.mSubtitleRendererHasBitmap = false;
            return;
        }
        SubtitleView subtitleView = (SubtitleView) this.mInflater.inflate(R.layout.video_overlay_subtitle_view, (ViewGroup) this, false);
        this.mResettingSubtitleRenderer = true;
        try {
            this.mSubtitleView = subtitleView;
            this.mSubtitleBottomPaddingFraction = Float.NaN;
            applySubtitleDisplaySettings();
            subtitleView.addOnLayoutChangeListener(new m53(this, 0));
            this.mSubtitleRendererHasBitmap = false;
        } finally {
            this.mResettingSubtitleRenderer = false;
        }
    }

    private void putToolbarPositionObject(JSONObject jSONObject, String str, ToolbarOrientationState toolbarOrientationState) {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(TOOLBAR_POSITION_EDGE, toolbarOrientationState.position);
        if (toolbarOrientationState.custom) {
            jSONObject2.put(isToolbarSidePosition(toolbarOrientationState.position) ? TOOLBAR_POSITION_X : TOOLBAR_POSITION_Y, toolbarOrientationState.offset);
        }
        jSONObject.put(str, jSONObject2);
    }

    private float ratioFromValue(int i2, int i3, int i4) {
        if (i4 > i3) {
            return Math.max(0.0f, Math.min(1.0f, (i2 - i3) / (i4 - i3)));
        }
        return 0.0f;
    }

    private byte[] readAllBytes(Uri uri, CancellationSignal cancellationSignal) {
        AssetFileDescriptor openAssetFileDescriptor = this.mActivity.getContentResolver().openAssetFileDescriptor(uri, "r", cancellationSignal);
        if (openAssetFileDescriptor == null) {
            vk0.m9708(this.mActivity.getString(R.string.overlay_subtitle_load_failed));
            return null;
        }
        try {
            byte[] readAllBytes = readAllBytes(openAssetFileDescriptor.createInputStream(), openAssetFileDescriptor.getLength(), cancellationSignal);
            openAssetFileDescriptor.close();
            return readAllBytes;
        } catch (Throwable th) {
            try {
                openAssetFileDescriptor.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static byte[] readAllBytes(final InputStream inputStream, long j, CancellationSignal cancellationSignal) {
        try {
            try {
                cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: i.k53
                    @Override // android.os.CancellationSignal.OnCancelListener
                    public final void onCancel() {
                        VideoPlayerOverlay.lambda$readAllBytes$41(inputStream);
                    }
                });
                cancellationSignal.throwIfCanceled();
                FolderPicker.m10721(d43.f4112, j, 10485760L);
                byte[] bArr = new byte[j > 0 ? (int) j : 8192];
                int i2 = 0;
                while (true) {
                    cancellationSignal.throwIfCanceled();
                    if (i2 == bArr.length) {
                        int read = inputStream.read();
                        if (read == -1) {
                            inputStream.close();
                            return bArr;
                        }
                        FolderPicker.m10721(d43.f4112, i2 + 1, 10485760L);
                        bArr = Arrays.copyOf(bArr, (int) Math.min(10485760L, bArr.length << 1));
                        bArr[i2] = (byte) read;
                        i2++;
                    }
                    int read2 = inputStream.read(bArr, i2, Math.min(8192, bArr.length - i2));
                    if (read2 == -1) {
                        byte[] copyOf = Arrays.copyOf(bArr, i2);
                        inputStream.close();
                        return copyOf;
                    }
                    i2 += read2;
                }
            } finally {
            }
        } finally {
            cancellationSignal.setOnCancelListener(null);
        }
    }

    private ToolbarOrientationState readToolbarPositionObject(JSONObject jSONObject) {
        Integer exactJsonInteger;
        if (jSONObject != null && (exactJsonInteger = getExactJsonInteger(jSONObject, TOOLBAR_POSITION_EDGE)) != null && isValidToolbarPosition(exactJsonInteger.intValue())) {
            ToolbarOrientationState toolbarOrientationState = new ToolbarOrientationState(0);
            toolbarOrientationState.setPosition(exactJsonInteger.intValue());
            boolean isToolbarSidePosition = isToolbarSidePosition(exactJsonInteger.intValue());
            String str = TOOLBAR_POSITION_Y;
            String str2 = TOOLBAR_POSITION_X;
            if (!isToolbarSidePosition) {
                str2 = TOOLBAR_POSITION_Y;
                str = TOOLBAR_POSITION_X;
            }
            if (!jSONObject.has(str)) {
                if (!jSONObject.has(str2)) {
                    return toolbarOrientationState;
                }
                Object opt = jSONObject.opt(str2);
                if (opt instanceof Number) {
                    double doubleValue = ((Number) opt).doubleValue();
                    if (!Double.isNaN(doubleValue) && !Double.isInfinite(doubleValue) && doubleValue >= 0.0d && doubleValue <= 1.0d) {
                        toolbarOrientationState.setCustomPosition((float) doubleValue);
                        return toolbarOrientationState;
                    }
                }
            }
        }
        return null;
    }

    private byte[] readVobSubCompanionData(Uri uri, CancellationSignal cancellationSignal) {
        int lastIndexOf;
        String m6954 = lx0.m6954(this.mActivity, uri, true);
        if (!TextUtils.isEmpty(m6954) && m6954.startsWith("/")) {
            File file = new lx0(m6954).f9191;
            String parent = file.getParent();
            String name = file.getName();
            if (!TextUtils.isEmpty(parent) && !TextUtils.isEmpty(name) && (lastIndexOf = name.lastIndexOf(46)) >= 0) {
                lx0 lx0Var = new lx0(parent, name.substring(0, lastIndexOf).concat(".sub"));
                if (lx0Var.m7024()) {
                    FileInputStream m7012 = lx0Var.m7012();
                    if (m7012 != null) {
                        try {
                            byte[] readAllBytes = readAllBytes(m7012, lx0Var.m7021(false), cancellationSignal);
                            m7012.close();
                            return readAllBytes;
                        } catch (Throwable th) {
                            try {
                                m7012.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (m7012 != null) {
                        m7012.close();
                    }
                }
            }
        }
        return null;
    }

    public void reflowTopBar() {
        int toolbarLayoutWidth;
        int paddingRight;
        Runnable d53Var;
        if (this.mTopBar != null) {
            applyToolbarPositionForCurrentParentIfNeeded();
            updateToolbarDragButtonVisibility();
            if (this.mToolbarCollapsed) {
                this.mTopBar.animate().cancel();
                this.mTopBar.setVisibility(8);
                this.mExpandButton.setVisibility((!this.mControlsVisible || this.mLocked || this.mReleased || this.mInPictureInPictureMode) ? 8 : 0);
                d53Var = new d53(this, 10);
            } else {
                this.mExpandButton.setVisibility(8);
                boolean z = this.mToolbarCustomPosition;
                boolean isToolbarSidePosition = isToolbarSidePosition();
                if (isToolbarSidePosition) {
                    toolbarLayoutWidth = getToolbarAvailableHeight() - this.mTopBar.getPaddingTop();
                    paddingRight = this.mTopBar.getPaddingBottom();
                } else {
                    toolbarLayoutWidth = getToolbarLayoutWidth() - this.mTopBar.getPaddingLeft();
                    paddingRight = this.mTopBar.getPaddingRight();
                }
                int i2 = toolbarLayoutWidth - paddingRight;
                if (i2 <= 0) {
                    return;
                }
                int toolbarActionItemWidth = getToolbarActionItemWidth();
                int toolbarActionItemHeight = getToolbarActionItemHeight();
                List<View> visibleTopBarIcons = getVisibleTopBarIcons();
                ArrayList arrayList = new ArrayList();
                if (this.mBtnBack.getVisibility() != 8) {
                    arrayList.add(this.mBtnBack);
                }
                ArrayList arrayList2 = new ArrayList();
                if (visibleTopBarIcons.remove(this.mBtnLock)) {
                    arrayList2.add(this.mBtnLock);
                }
                if (this.mBtnResetToolbar.getVisibility() != 8) {
                    int indexOf = visibleTopBarIcons.indexOf(this.mBtnCollapseExpand);
                    if (indexOf < 0) {
                        indexOf = visibleTopBarIcons.size();
                    }
                    visibleTopBarIcons.add(indexOf, this.mBtnResetToolbar);
                }
                detachFromParent(this.mBtnBack);
                detachFromParent(this.mBtnCollapseExpand);
                detachFromParent(this.mTitleText);
                Iterator<View> it = this.mTopBarIcons.iterator();
                while (it.hasNext()) {
                    detachFromParent(it.next());
                }
                detachFromParent(this.mBtnDrag);
                detachFromParent(this.mBtnResetToolbar);
                detachFromParent(this.mBtnLock);
                this.mTopBar.removeAllViews();
                this.mTopBar.setOrientation(!isToolbarSidePosition ? 1 : 0);
                boolean z2 = this.mToolbarSingleLineScrollEnabled;
                int size = arrayList2.size() + arrayList.size();
                int size2 = visibleTopBarIcons.size();
                int i3 = size + size2;
                if (z && !isToolbarSidePosition) {
                    this.mTitleText.setVisibility(8);
                    if (z2) {
                        addScrollableSingleLineToolbar(arrayList, visibleTopBarIcons, arrayList2, i2);
                        if (!this.mToolbarDragging) {
                            this.mToolbarFloatingLayoutNeedsReflow = false;
                            this.mPendingPersistedToolbarPositionClamp = true;
                            updateInsetsLayout();
                        }
                        d53Var = new d53(this, 16);
                    } else {
                        int floatingToolbarIconsPerRow = getFloatingToolbarIconsPerRow(i3);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.addAll(visibleTopBarIcons);
                        arrayList3.addAll(arrayList2);
                        addEndPackedToolbarRows(arrayList, arrayList3, floatingToolbarIconsPerRow, i2, true);
                        if (!this.mToolbarDragging) {
                            this.mToolbarFloatingLayoutNeedsReflow = false;
                            this.mPendingPersistedToolbarPositionClamp = true;
                            updateInsetsLayout();
                        }
                        d53Var = new d53(this, 16);
                    }
                } else if (isToolbarSidePosition) {
                    this.mTitleText.setVisibility(8);
                    if (z2) {
                        addScrollableSingleColumnToolbar(arrayList, visibleTopBarIcons, arrayList2);
                        if (!z || this.mToolbarDragging) {
                            d53Var = new d53(this, 10);
                        } else {
                            this.mToolbarFloatingLayoutNeedsReflow = false;
                            this.mPendingPersistedToolbarPositionClamp = true;
                            d53Var = new d53(this, 16);
                        }
                    } else {
                        int max = Math.max(1, i2 / toolbarActionItemHeight);
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.addAll(arrayList);
                        arrayList4.addAll(visibleTopBarIcons);
                        arrayList4.addAll(arrayList2);
                        int i4 = 0;
                        while (i4 < arrayList4.size()) {
                            LinearLayout makeIconColumn = makeIconColumn();
                            int i5 = i4 + max;
                            int min = Math.min(i5, arrayList4.size());
                            while (i4 < min) {
                                addToolbarItem(makeIconColumn, (View) arrayList4.get(i4));
                                i4++;
                            }
                            this.mTopBar.addView(makeIconColumn);
                            i4 = i5;
                        }
                        if (z) {
                            if (!this.mToolbarDragging) {
                                this.mToolbarFloatingLayoutNeedsReflow = false;
                                this.mPendingPersistedToolbarPositionClamp = true;
                            }
                            d53Var = new d53(this, 16);
                        } else {
                            d53Var = new d53(this, 10);
                        }
                    }
                } else if (z2) {
                    addScrollableSingleLineToolbar(arrayList, visibleTopBarIcons, arrayList2, i2);
                    d53Var = new d53(this, 10);
                } else {
                    int size3 = ((arrayList2.size() + size2) * toolbarActionItemWidth) + getToolbarItemsWidth(arrayList);
                    if (size3 <= i2) {
                        addSingleLineToolbarRow(arrayList, visibleTopBarIcons, arrayList2, i2 - size3);
                    } else {
                        this.mTitleText.setVisibility(8);
                        int max2 = Math.max(1, i2 / toolbarActionItemWidth);
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.addAll(visibleTopBarIcons);
                        arrayList5.addAll(arrayList2);
                        addEndPackedToolbarRows(arrayList, arrayList5, max2, i2, true);
                    }
                    d53Var = new d53(this, 10);
                }
            }
            post(d53Var);
        }
    }

    private void refreshMuteState() {
        boolean z = this.mAudioManager.getStreamVolume(3) == 0;
        if (z != this.mIsMuted) {
            this.mIsMuted = z;
            updateMuteToggleUi();
        }
    }

    private void refreshOverlayActions(Set<String> set, String str, boolean z) {
        this.mToolbarFloatingLayoutNeedsReflow = true;
        this.mTopBarIcons.clear();
        if (this.btnByKeys.isEmpty()) {
            this.btnByKeys.put("overlay_persist_settings", this.mBtnPersistSettings);
            this.btnByKeys.put("overlay_btn_mute", this.mBtnMute);
            this.btnByKeys.put("overlay_btn_speed", this.mBtnSpeed);
            this.btnByKeys.put("overlay_btn_loop", this.mBtnLoop);
            this.btnByKeys.put("overlay_btn_scale", this.mBtnScale);
            this.btnByKeys.put("overlay_btn_rotate", this.mBtnRotate);
            this.btnByKeys.put("overlay_btn_pip", this.mBtnPip);
            this.btnByKeys.put("overlay_btn_bgplay", this.mBtnBgPlay);
            this.btnByKeys.put("overlay_btn_minimize", this.mBtnMinimize);
            this.btnByKeys.put("overlay_btn_info", this.mBtnInfo);
            this.btnByKeys.put("overlay_btn_download", this.mBtnDownload);
            this.btnByKeys.put("overlay_btn_subtitle", this.mBtnSubtitle);
            this.btnByKeys.put("overlay_btn_equalizer", this.mBtnEqualizer);
            this.btnByKeys.put("overlay_btn_visual_boost", this.mBtnVisualBoost);
            this.btnByKeys.put("overlay_btn_progress_duration_seekbar", this.mBtnProgressDurationSeekbar);
            this.btnByKeys.put("overlay_btn_report_issue", this.mBtnReportIssue);
            this.btnByKeys.put("overlay_btn_collapse", this.mBtnCollapseExpand);
            this.btnByKeys.put("overlay_btn_drag", this.mBtnDrag);
            this.btnByKeys.put("overlay_btn_lock", this.mBtnLock);
        }
        boolean z2 = this.mToolbarDragEnabled;
        boolean contains = set.contains("overlay_btn_drag");
        this.mToolbarDragEnabled = contains;
        if (z2 != contains) {
            applyToolbarPositionForCurrentOrientation();
        }
        boolean contains2 = set.contains("overlay_btn_progress_duration_seekbar");
        if (this.mShowProgressDurationSeekbarOnZoom != contains2) {
            this.mShowProgressDurationSeekbarOnZoom = contains2;
            if (!contains2) {
                this.mProgressDurationSeekbarEnabled = false;
            }
            clearProgressDurationSeekbarZoomOverride();
        }
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            ImageView imageView = this.btnByKeys.get(it.next());
            if (imageView != null) {
                this.mTopBarIcons.add(imageView);
            }
        }
        this.mOverlayPlayerActionsCacheKey = str;
        updateToolbarDragButtonVisibility();
        updateProgressDurationSeekbarToggleUi();
        updateBottomMediaControlsUi();
        if (z) {
            requestToolbarActionRelayout();
        }
    }

    private void refreshOverlayActions(boolean z) {
        Set m7916 = d43.m4567(this.mActivity).m7916();
        refreshOverlayActions(m7916, getOverlayPlayerActionsCacheKey(m7916), z);
    }

    private boolean refreshOverlayActionsIfChanged() {
        Set m7916 = d43.m4567(this.mActivity).m7916();
        String overlayPlayerActionsCacheKey = getOverlayPlayerActionsCacheKey(m7916);
        if (TextUtils.equals(overlayPlayerActionsCacheKey, this.mOverlayPlayerActionsCacheKey)) {
            return false;
        }
        refreshOverlayActions(m7916, overlayPlayerActionsCacheKey, true);
        return true;
    }

    private void refreshSubtitleCueDisplayForCurrentSettings() {
        LoadedSubtitle loadedSubtitle = this.mSelectedSubtitle;
        if (loadedSubtitle != null) {
            loadedSubtitle.track.m4847();
            updateSubtitleCueForPosition(this.mLastPositionMs);
        }
    }

    private void refreshToolbarAfterMediaSettingsReturn() {
        String str = this.mOverlayToolbarLayoutSettingsCacheKey;
        refreshToolbarSettingsFromPreferences(false);
        applyOverlayHudTheme();
        boolean equals = TextUtils.equals(str, this.mOverlayToolbarLayoutSettingsCacheKey);
        if (refreshOverlayActionsIfChanged() && equals) {
            return;
        }
        requestToolbarActionRelayout();
    }

    private void refreshToolbarSettingsFromPreferences() {
        refreshToolbarSettingsFromPreferences(true);
    }

    private void refreshToolbarSettingsFromPreferences(boolean z) {
        int i2;
        int i3;
        LightningView lightningView;
        Callback callback = this.mCallback;
        String threadSafeUrl = (callback == null || (lightningView = callback.getLightningView()) == null) ? null : lightningView.getThreadSafeUrl();
        ox0 m4567 = d43.m4567(this.mActivity);
        m4567.getClass();
        WebsiteSettingsInfo m4679 = d43.m4679(threadSafeUrl, true);
        if (m4679 == null || (i2 = m4679.getOverlayToolbarPosition()) == -1) {
            i2 = m4567.f10994;
        }
        WebsiteSettingsInfo m46792 = d43.m4679(threadSafeUrl, true);
        if (m46792 == null || (i3 = m46792.getOverlayToolbarPosition()) == -1) {
            i3 = m4567.f10996;
        }
        boolean z2 = this.mToolbarPositionStateInitialized && !(this.mPortraitToolbarPosition.position == i2 && this.mLandscapeToolbarPosition.position == i3);
        this.mPortraitToolbarPosition.setPosition(i2);
        this.mLandscapeToolbarPosition.setPosition(i3);
        this.mToolbarSingleLineScrollEnabled = m4567.f11021;
        this.mToolbarIconLabelsEnabled = m4567.f11097;
        this.mOverlayToolbarLayoutSettingsCacheKey = getOverlayToolbarLayoutSettingsCacheKey();
        applySubtitleDisplaySettings();
        refreshSubtitleCueDisplayForCurrentSettings();
        updateProgressDurationSeekbarToggleUi();
        updatePlaybackStatus();
        if (this.mToolbarPositionStateInitialized) {
            if (z2) {
                clearToolbarCustomPositions();
            }
            applyToolbarPositionForCurrentOrientation();
        } else {
            this.mToolbarPositionStateInitialized = true;
            loadPersistedToolbarPosition();
        }
        updateToolbarDragButtonVisibility();
        updateBottomMediaControlsUi();
        applyToolbarPositionLayout();
        if (z) {
            post(new d53(this, 7));
        }
    }

    private static void releaseEqualizers(List<Pair<Equalizer, LoudnessEnhancer>> list) {
        for (Pair<Equalizer, LoudnessEnhancer> pair : list) {
            try {
                pair.getKey().setEnabled(false);
            } catch (IllegalStateException unused) {
            } catch (Throwable th) {
                pair.getKey().release();
                throw th;
            }
            pair.getKey().release();
            if (pair.getValue() != null) {
                try {
                    pair.getValue().setEnabled(false);
                } catch (IllegalStateException unused2) {
                } catch (Throwable th2) {
                    pair.getValue().release();
                    throw th2;
                }
                pair.getValue().release();
            }
        }
    }

    public void removeAutoHide() {
        this.mHandler.removeCallbacks(this.mAutoHideRunnable);
    }

    private void removeLoadedSubtitle(LoadedSubtitle loadedSubtitle) {
        if (this.mLoadedSubtitles.contains(loadedSubtitle)) {
            if (loadedSubtitle != this.mSelectedSubtitle || trySetSelectedSubtitle(null)) {
                this.mLoadedSubtitles.remove(loadedSubtitle);
                ej0.m5152(loadedSubtitle.cacheKey);
                loadedSubtitle.track.close();
                updateToolbarIconLabel(this.mBtnSubtitle);
                showActionFeedback(this.mActivity.getString(R.string.overlay_subtitle_removed));
            }
        }
    }

    private void removeWindowPreDrawListener(ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        }
        LinearLayout linearLayout = this.mTopBar;
        ViewTreeObserver viewTreeObserver2 = linearLayout != null ? linearLayout.getViewTreeObserver() : null;
        if (viewTreeObserver2 == null || viewTreeObserver2 == viewTreeObserver || !viewTreeObserver2.isAlive()) {
            return;
        }
        viewTreeObserver2.removeOnPreDrawListener(onPreDrawListener);
    }

    private void requestToolbarActionRelayout() {
        this.mToolbarFloatingLayoutNeedsReflow = true;
        applyToolbarPositionLayout();
        reflowTopBar();
        scheduleToolbarViewportUpdateAfterLayout();
    }

    private void resetForwardedGestureState() {
        this.mVerticalScrolling = false;
        this.mHorizontalScrolling = false;
        this.mUnderlyingTouchCanceled = false;
        this.mUnderlyingGestureOwnsTouch = false;
        this.mOverlayGestureConsumed = false;
        this.mForwardSingleTapToUnderlying = false;
        this.mZoomGestureOwnsTouch = false;
        this.mPanning = false;
        stopLongPressSeek();
    }

    public void resetPinchZoom() {
        boolean isZoomedOrPanned = isZoomedOrPanned();
        this.mPinchScale = 1.0f;
        this.mPanX = 0.0f;
        this.mPanY = 0.0f;
        this.mPanning = false;
        applyPinchScale(1.0f, isZoomedOrPanned);
    }

    private void resetToolbarHideRunnersForTouch(MotionEvent motionEvent) {
        if (this.mReleased || this.mInPictureInPictureMode || motionEvent.getActionMasked() != 0 || !isVisibleToolbarTouch(motionEvent)) {
            return;
        }
        restartAutoHide();
    }

    private void resetToolbarPosition() {
        boolean z = this.mToolbarCustomPosition;
        boolean isToolbarSingleLineScrollable = isToolbarSingleLineScrollable();
        getToolbarOrientationState(getToolbarPositionOrientation()).clearCustomPosition();
        applyToolbarPositionForCurrentOrientation();
        boolean shouldRelayoutToolbarRowsAfterPositionReset = shouldRelayoutToolbarRowsAfterPositionReset(z, isToolbarSingleLineScrollable);
        if (this.mUiSettings.shouldPersist(UISettings.PERSIST_TOOLBAR_POSITION)) {
            writeToolbarPositionsToSettings();
        }
        this.mToolbarDragLastTapUpMs = 0L;
        updateToolbarDragButtonVisibility();
        applyToolbarPositionLayout();
        if (shouldRelayoutToolbarRowsAfterPositionReset) {
            post(new d53(this, 7));
        }
        showActionFeedback(this.mActivity.getString(R.string.overlay_reset_toolbar_position));
        restartAutoHide();
    }

    private void resolveAppliedBrightnessRange() {
        float f;
        if (Float.isNaN(this.mLowestAppliedBrightness)) {
            int i2 = Build.VERSION.SDK_INT;
            float f2 = 1.0f;
            if (i2 > 30) {
                f = 0.0f;
            } else if (i2 >= 30) {
                float[] brightnessSettingRange = getBrightnessSettingRange();
                float f3 = brightnessSettingRange[0];
                f2 = brightnessSettingRange[1];
                f = f3;
            } else {
                f = 0.003921569f;
            }
            this.mHighestAppliedBrightness = f2;
            this.mLowestAppliedBrightness = f;
        }
    }

    private String resolveMediaUrl(LightningView lightningView, String str) {
        String resolveMediaUrl;
        if (str == null || str.isEmpty()) {
            return "";
        }
        Callback callback = this.mCallback;
        return (callback == null || (resolveMediaUrl = callback.resolveMediaUrl(lightningView, str)) == null || resolveMediaUrl.isEmpty()) ? str : resolveMediaUrl;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:1|(17:25|26|27|28|29|(3:33|34|(2:38|(2:40|41)))|(1:32)|4|5|(2:7|8)|10|(3:12|(1:14)|15)|20|(3:22|18|19)|17|18|19)|3|4|5|(0)|10|(0)|20|(0)|17|18|19|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x008c, code lost:
    
        if (android.text.TextUtils.isEmpty(r8) != false) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String resolveSubtitleDisplayName(Uri uri) {
        Uri uri2;
        int columnIndex;
        String path;
        String string;
        String name;
        if ("content".equals(uri.getScheme())) {
            try {
                uri2 = uri;
                try {
                    Cursor query = this.mActivity.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                    if (query != null) {
                        try {
                            if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_display_name")) >= 0) {
                                String string2 = query.getString(columnIndex);
                                if (!TextUtils.isEmpty(string2)) {
                                    query.close();
                                    return string2;
                                }
                            }
                        } finally {
                        }
                    }
                    if (query != null) {
                        query.close();
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
            name = new lx0(uri2.toString()).f9191.getName();
            if (!TextUtils.isEmpty(name)) {
                return name;
            }
            path = uri2.getPath();
            if (!TextUtils.isEmpty(path)) {
                int max = Math.max(path.lastIndexOf(47), path.lastIndexOf(92));
                if (max >= 0) {
                    path = path.substring(max + 1);
                }
            }
            path = uri2.getLastPathSegment();
            if (TextUtils.isEmpty(path)) {
                string = this.mActivity.getString(R.string.subtitle);
                return string;
            }
            string = Uri.decode(path);
            return string;
        }
        uri2 = uri;
        name = new lx0(uri2.toString()).f9191.getName();
        if (!TextUtils.isEmpty(name)) {
        }
        path = uri2.getPath();
        if (!TextUtils.isEmpty(path)) {
        }
        path = uri2.getLastPathSegment();
        if (TextUtils.isEmpty(path)) {
        }
        string = Uri.decode(path);
        return string;
    }

    public void restartAutoHide() {
        removeAutoHide();
        if (this.mReleased || this.mLocked || this.mInPictureInPictureMode || !this.mLastPlaying || this.mBuffering || this.mPlaybackErrorCode != 0 || this.mOverlayChromeTouchActive || this.mBottomSeekTracking || this.mPinching || this.mPanning || this.mHorizontalScrolling || this.mVerticalScrolling || this.mLongPressSeeking || this.mToolbarDragging || this.mToolbarDragHandleTouchActive || this.mSpeedPopup != null || this.mAspectPopup != null || this.mSubtitlePopup != null || this.mVideoDetailsDialog != null || this.mVisualBoostPopup != null || this.mEqualizerPopup != null || this.mJumpToTimeDialog != null || this.mCustomSpeedDialog != null || this.mSubtitleDelayDialog != null || this.mSubtitleLoadingDialog != null) {
            return;
        }
        this.mHandler.postDelayed(this.mAutoHideRunnable, getAutoHideDelayMs());
    }

    private void restoreControlsAfterPopupSelection() {
        lambda$restoreControlsAfterPopupSelection$31();
        restartAutoHide();
    }

    private void restoreVisibleControlsIfNeeded() {
        if (this.mReleased || this.mLocked || !this.mControlsVisible || areControlsActuallyVisible()) {
            return;
        }
        setControlsVisible(true);
    }

    private void resumePendingToolbarPositionClampAfterToolbarTouch() {
        if (!this.mPendingPersistedToolbarPositionClamp || this.mToolbarDragging) {
            return;
        }
        post(new d53(this, 16));
    }

    private void rotateScreen() {
        runWithOverlayRotationGuard(new d53(this, 8));
    }

    private void runWithOverlayRotationGuard(Runnable runnable) {
        Callback callback = this.mCallback;
        if (callback != null && !this.mReleased) {
            callback.onOverlayRotationRequested();
        }
        runnable.run();
    }

    private void saveCurrentToolbarPositionToMemory() {
        if (this.mToolbarCustomPosition) {
            getToolbarOrientationState(getToolbarPositionOrientation()).setCustomPosition(this.mToolbarCustomOffsetRatio);
        } else {
            getToolbarOrientationState(getToolbarPositionOrientation()).clearCustomPosition();
        }
    }

    private void scheduleLockButtonHide() {
        this.mHandler.removeCallbacks(this.mHideLockRunnable);
        this.mHandler.postDelayed(this.mHideLockRunnable, LOCKED_BACK_EXIT_WINDOW_MS);
    }

    private void schedulePersistedOverlayJsApply(final int i2, final int i3, boolean z) {
        if (i2 > 0 || i3 > 0) {
            if (!z) {
                this.mHandler.post(new Runnable() { // from class: i.o53
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoPlayerOverlay.this.lambda$schedulePersistedOverlayJsApply$79(i2, i3);
                    }
                });
            } else {
                this.mPendingPersistedAspectIndex = i2;
                this.mPendingPersistedVisualBoostIndex = i3;
            }
        }
    }

    private void scheduleToolbarPositionClampAfterLayout() {
        LinearLayout linearLayout;
        if (!this.mPendingPersistedToolbarPositionClamp || isToolbarDragHandleTouchActive() || !this.mToolbarCustomPosition || (linearLayout = this.mTopBar) == null) {
            return;
        }
        if (linearLayout.isLaidOut() && !this.mTopBar.isLayoutRequested()) {
            clampPendingPersistedToolbarPosition();
        } else if (this.mToolbarPositionClampPreDrawListener == null) {
            this.mToolbarPositionClampPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: acr.browser.lightning.activity.VideoPlayerOverlay.5
                final /* synthetic */ View val$topBar;

                public AnonymousClass5(View view) {
                    r2 = view;
                }

                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserver = r2.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(this);
                    }
                    if (VideoPlayerOverlay.this.mToolbarPositionClampPreDrawListener == this) {
                        VideoPlayerOverlay.this.mToolbarPositionClampPreDrawListener = null;
                    }
                    return !VideoPlayerOverlay.this.clampPendingPersistedToolbarPositionNow();
                }
            };
            this.mTopBar.getViewTreeObserver().addOnPreDrawListener(this.mToolbarPositionClampPreDrawListener);
        }
    }

    private void scheduleToolbarViewportUpdateAfterLayout() {
        if (this.mReleased || this.mToolbarViewportPreDrawListener != null) {
            return;
        }
        this.mToolbarViewportPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: acr.browser.lightning.activity.VideoPlayerOverlay.4
            final /* synthetic */ View val$anchor;

            public AnonymousClass4(View this) {
                r2 = this;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                ViewTreeObserver viewTreeObserver = r2.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                if (VideoPlayerOverlay.this.mToolbarViewportPreDrawListener == this) {
                    VideoPlayerOverlay.this.mToolbarViewportPreDrawListener = null;
                }
                VideoPlayerOverlay.this.handleToolbarViewportChanged();
                return false;
            }
        };
        getViewTreeObserver().addOnPreDrawListener(this.mToolbarViewportPreDrawListener);
    }

    public void seekRelative(int i2) {
        Callback callback;
        if (!this.mHasActiveVideo || this.mReleased || this.mLocked) {
            return;
        }
        if ((!this.mIsLive || canSeek()) && (callback = this.mCallback) != null) {
            callback.evaluateJavascript("(function(){return window._idmVideoCommand('seekRel',{dt:" + (i2 / 1000.0f) + "});})()", null);
        }
    }

    public void seekTo(long j) {
        if (!this.mHasActiveVideo || this.mReleased || this.mLocked) {
            return;
        }
        if (!this.mIsLive || canSeek()) {
            long clampSeekPositionMs = clampSeekPositionMs(j);
            Callback callback = this.mCallback;
            if (callback != null) {
                callback.evaluateJavascript("(function(){return window._idmVideoCommand('seek',{t:" + (clampSeekPositionMs / 1000.0d) + "});})()", null);
            }
        }
    }

    private void setBrightness(float f) {
        try {
            resolveAppliedBrightnessRange();
            setWindowBrightness(Math.max(this.mLowestAppliedBrightness, Math.min(f, this.mHighestAppliedBrightness)));
        } catch (Throwable unused) {
        }
    }

    private void setControlsVisible(boolean z) {
        View view;
        boolean z2 = (!z || this.mLocked || this.mReleased || this.mInPictureInPictureMode) ? false : true;
        this.mControlsVisible = z2;
        float f = z2 ? 1.0f : 0.0f;
        this.mTopBar.animate().cancel();
        this.mBottomBar.animate().cancel();
        if (z2) {
            refreshMuteState();
            bringOverlayToFrontForControls();
            if (this.mToolbarCollapsed) {
                this.mTopBar.setVisibility(8);
                applyOverlayButtonInsets(this.mExpandButton, getSafeInsets());
                view = this.mExpandButton;
            } else {
                this.mExpandButton.setVisibility(8);
                view = this.mTopBar;
            }
            view.setVisibility(0);
            if (shouldShowBottomMediaControls()) {
                this.mBottomBar.setVisibility(0);
            }
        }
        if (this.mToolbarCollapsed) {
            this.mTopBar.animate().cancel();
            this.mTopBar.setVisibility(8);
            applyOverlayButtonInsets(this.mExpandButton, getSafeInsets());
            this.mExpandButton.setVisibility(z2 ? 0 : 8);
        } else {
            this.mExpandButton.setVisibility(8);
            animateBar(this.mTopBar, f, m31.DEFAULT_SWIPE_ANIMATION_DURATION, z2);
        }
        boolean shouldShowBottomMediaControls = shouldShowBottomMediaControls();
        LinearLayout linearLayout = this.mBottomBar;
        if (shouldShowBottomMediaControls) {
            animateBar(linearLayout, f, m31.DEFAULT_SWIPE_ANIMATION_DURATION, z2);
        } else {
            linearLayout.animate().cancel();
            this.mBottomBar.setAlpha(0.0f);
            this.mBottomBar.setVisibility(8);
        }
        updateSubtitleBottomPadding();
        updatePlaybackStatus();
    }

    private void setPlaybackSpeed(float f) {
        Callback callback;
        if (this.mReleased || this.mLocked || !this.mHasActiveVideo || (callback = this.mCallback) == null) {
            return;
        }
        this.mRequestedSpeed = f;
        callback.evaluateJavascript("(function(){return window._idmVideoCommand('speed',{r:" + f + ",overlay:true});})()", null);
    }

    private void setSelectedSubtitle(LoadedSubtitle loadedSubtitle) {
        LoadedSubtitle loadedSubtitle2 = this.mSelectedSubtitle;
        SubtitleView subtitleView = this.mSubtitleView;
        float f = this.mSubtitleBottomPaddingFraction;
        boolean z = this.mSubtitleRendererHasBitmap;
        if (loadedSubtitle2 != loadedSubtitle && subtitleView != null && (z || loadedSubtitle != null)) {
            try {
                prepareSubtitleRenderer();
            } catch (Throwable th) {
                View view = this.mSubtitleView;
                this.mSelectedSubtitle = loadedSubtitle2;
                this.mSubtitleView = subtitleView;
                this.mSubtitleBottomPaddingFraction = f;
                this.mSubtitleRendererHasBitmap = z;
                if (view != null && view != subtitleView) {
                    removeView(view);
                }
                throw th;
            }
        }
        this.mSelectedSubtitle = loadedSubtitle;
        if (loadedSubtitle == null) {
            setSubtitleViewCues(Collections.EMPTY_LIST);
        } else {
            loadedSubtitle.track.m4847();
            updateSubtitleCueForPosition(this.mLastPositionMs);
        }
        updateToolbarIconLabel(this.mBtnSubtitle);
        View view2 = this.mSubtitleView;
        if (view2 != subtitleView) {
            if (view2 != null) {
                addView(view2, indexOfChild(subtitleView), subtitleView.getLayoutParams());
            }
            removeView(subtitleView);
        }
    }

    private void setSubtitleDelay(LoadedSubtitle loadedSubtitle, long j) {
        loadedSubtitle.delayMs = j;
        loadedSubtitle.track.m4847();
        updateSubtitleCueForPosition(this.mLastPositionMs);
    }

    private void setSubtitleViewCues(List<ry> list) {
        if (this.mSubtitleView != null) {
            List<ry> applySubtitleDisplayPositionSettings = applySubtitleDisplayPositionSettings(list);
            Iterator<ry> it = applySubtitleDisplayPositionSettings.iterator();
            while (it.hasNext()) {
                if (it.next().f13149 != null) {
                    this.mSubtitleRendererHasBitmap = true;
                }
            }
            this.mSubtitleView.setCues(applySubtitleDisplayPositionSettings);
            this.mSubtitleView.setVisibility(applySubtitleDisplayPositionSettings.isEmpty() ? 8 : 0);
        }
    }

    private void setToolbarCollapsed(boolean z) {
        if (this.mToolbarCollapsed != z) {
            this.mToolbarCollapsed = z;
            updateToolbarDragButtonVisibility();
            updateBottomBarMargins(getSafeInsets());
            int i2 = 8;
            if (z) {
                this.mTopBar.animate().cancel();
                this.mTopBar.setVisibility(8);
                applyOverlayButtonInsets(this.mExpandButton, getSafeInsets());
                View view = this.mExpandButton;
                if (this.mControlsVisible && !this.mLocked && !this.mReleased && !this.mInPictureInPictureMode) {
                    i2 = 0;
                }
                view.setVisibility(i2);
            } else {
                this.mExpandButton.setVisibility(8);
                reflowTopBar();
                setControlsVisible(true);
            }
            showActionFeedback(this.mActivity.getString(z ? R.string.overlay_collapse_toolbar : R.string.overlay_expand_toolbar));
            restartAutoHide();
        }
    }

    private void setWindowBrightness(float f) {
        Window window = this.mActivity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = f;
        window.setAttributes(attributes);
    }

    private void setupLongPressLabels() {
        bindLongPressLabel(this.mBtnBack, this.mActivity.getString(R.string.overlay_exit_fullscreen));
        bindLongPressLabel(this.mBtnCollapseExpand, this.mActivity.getString(R.string.overlay_collapse_toolbar));
        bindLongPressLabel(this.mBtnPersistSettings, this.mActivity.getString(R.string.overlay_player_persist_settings));
        bindLongPressLabel(this.mBtnMute, getPairedLongPressLabel(R.string.overlay_mute, R.string.overlay_unmute));
        bindLongPressLabel(this.mBtnSpeed, this.mActivity.getString(R.string.speed));
        bindLongPressLabel(this.mBtnLoop, getPairedLongPressLabel(R.string.overlay_loop_on, R.string.overlay_loop_off));
        bindLongPressLabel(this.mBtnScale, this.mActivity.getString(R.string.overlay_aspect_ratio));
        bindLongPressLabel(this.mBtnRotate, this.mActivity.getString(R.string.overlay_rotate));
        bindLongPressLabel(this.mBtnPip, this.mActivity.getString(R.string.overlay_picture_in_picture));
        bindLongPressLabel(this.mBtnInfo, this.mActivity.getString(R.string.overlay_video_info));
        bindLongPressLabel(this.mBtnDownload, this.mActivity.getString(R.string.action_download));
        bindLongPressLabel(this.mBtnSubtitle, this.mActivity.getString(R.string.subtitles));
        bindLongPressLabel(this.mBtnEqualizer, this.mActivity.getString(R.string.overlay_equalizer));
        bindLongPressLabel(this.mBtnVisualBoost, this.mActivity.getString(R.string.overlay_visual_boost));
        bindLongPressLabel(this.mBtnProgressDurationSeekbar, this.mActivity.getString(R.string.overlay_progress_duration_seekbar));
        bindLongPressLabel(this.mBtnReportIssue, this.mActivity.getString(R.string.overlay_report_issue));
        bindLongPressLabel(this.mBtnDrag, this.mActivity.getString(R.string.overlay_drag_toolbar));
        bindLongPressLabel(this.mBtnResetToolbar, this.mActivity.getString(R.string.overlay_reset_toolbar_position));
        bindLongPressLabel(this.mBtnLock, this.mActivity.getString(R.string.overlay_lock));
    }

    private void setupTouchListener() {
        setOnTouchListener(new du1(3));
    }

    private boolean shouldRelayoutToolbarRowsAfterPositionReset(boolean z, boolean z2) {
        if (z) {
            return (z2 && isToolbarSingleLineScrollable()) ? false : true;
        }
        return false;
    }

    private boolean shouldShowBottomMediaControls() {
        return isProgressDurationSeekbarEffectivelyEnabled() && this.mHasActiveVideo;
    }

    private boolean shouldShowToolbarIconLabel(View view) {
        return (!this.mToolbarIconLabelsEnabled || view == null || view == this.mBtnBack) ? false : true;
    }

    private void showActionFeedback(String str) {
        if (this.mReleased || this.mInPictureInPictureMode) {
            return;
        }
        hideCenterText();
        this.mActionFeedback.setText(str);
        this.mActionFeedback.setContentDescription(str);
        this.mActionFeedback.setVisibility(0);
        updateActionFeedbackPosition();
        this.mHandler.removeCallbacks(this.mHideActionFeedbackRunnable);
        this.mHandler.postDelayed(this.mHideActionFeedbackRunnable, LOCKED_BACK_EXIT_WINDOW_MS);
    }

    private void showAspectRatioSelector() {
        if (this.mLocked || !this.mHasActiveVideo) {
            return;
        }
        PopupWindow popupWindow = this.mAspectPopup;
        LinearLayout linearLayout = null;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.mAspectPopup.dismiss();
            this.mAspectPopup = null;
            return;
        }
        hideCenterText();
        ScrollView inflateOverlayPopupScroll = inflateOverlayPopupScroll();
        LinearLayout overlayPopupList = getOverlayPopupList(inflateOverlayPopupScroll);
        int i2 = 0;
        while (i2 < ASPECT_MODES.length) {
            LinearLayout makeSelectorOptionRow = makeSelectorOptionRow(overlayPopupList, getAspectModeLabel(i2), i2 == this.mAspectIndex);
            if (i2 == this.mAspectIndex) {
                linearLayout = makeSelectorOptionRow;
            }
            makeSelectorOptionRow.setOnClickListener(new f53(this, i2, 1));
            overlayPopupList.addView(makeSelectorOptionRow);
            i2++;
        }
        int dp = dp(180);
        inflateOverlayPopupScroll.measure(View.MeasureSpec.makeMeasureSpec(dp, 1073741824), 0);
        PopupWindow popupWindow2 = new PopupWindow((View) inflateOverlayPopupScroll, dp, Math.min(inflateOverlayPopupScroll.getMeasuredHeight(), getHeight() - dp(100)), true);
        this.mAspectPopup = popupWindow2;
        popupWindow2.setBackgroundDrawable(getOverlayPopupBackground());
        this.mAspectPopup.setElevation(dp(8));
        this.mAspectPopup.setOnDismissListener(new h53(this, 1));
        this.mAspectPopup.showAsDropDown(this.mBtnScale, -dp(60), 0);
        if (linearLayout != null) {
            inflateOverlayPopupScroll.post(new i53(linearLayout, inflateOverlayPopupScroll, 1));
        }
        restartAutoHide();
    }

    public void showCenterText(String str) {
        animate().cancel();
        setVisibility(0);
        bringToFrontIfNeeded(this);
        setElevation(10001.0f);
        setTranslationZ(10001.0f);
        this.mSeekPreview.setElevation(10003.0f);
        this.mSeekPreview.setTranslationZ(10003.0f);
        this.mSeekPreviewText.setText(str);
        this.mSeekPreviewText.setContentDescription(str);
        this.mSeekPreviewText.setImportantForAccessibility(1);
        this.mSeekPreviewText.setFocusable(true);
        this.mSeekPreview.setContentDescription(str);
        this.mSeekPreviewText.setVisibility(0);
        this.mSeekPreview.setVisibility(0);
        bringToFrontIfNeeded(this.mSeekPreview);
        bringToFrontIfNeeded(this.mSeekPreviewText);
        this.mSeekPreview.invalidate();
        invalidate();
        this.mSeekPreview.sendAccessibilityEvent(2048);
        this.mSeekPreviewText.sendAccessibilityEvent(2048);
        this.mHandler.removeCallbacks(this.mHideCenterTextRunnable);
        this.mHandler.postDelayed(this.mHideCenterTextRunnable, 800L);
    }

    private void showCustomSpeedDialog() {
        if (this.mReleased || this.mLocked || this.mInPictureInPictureMode) {
            return;
        }
        removeAutoHide();
        this.mCustomSpeedDialog = new ei1(this.mActivity).title(R.string.overlay_custom_speed).content(R.string.overlay_custom_speed_hint).inputType(FragmentTransaction.TRANSIT_FRAGMENT_CLOSE).input((CharSequence) this.mActivity.getString(R.string.overlay_custom_speed_hint), (CharSequence) String.valueOf(this.mCurrentSpeed), false, (hi1) new c53(4)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).autoDismiss(false).onPositive(new j53(this, 3)).onNegative(new c53(5)).dismissListener(new l53(this, 2)).show();
    }

    private void showJumpToTimeDialog() {
        if (this.mReleased || this.mLocked || this.mInPictureInPictureMode || this.mIsLive || !canSeek() || this.mJumpToTimeDialog != null) {
            return;
        }
        removeAutoHide();
        this.mJumpToTimeDialog = new ei1(this.mActivity).title(R.string.overlay_jump_to_time).content(R.string.overlay_jump_to_time_hint).inputType(36).input((CharSequence) this.mActivity.getString(R.string.overlay_jump_to_time_hint), (CharSequence) formatTime(this.mLastPositionMs), false, (hi1) new c53(2)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).autoDismiss(false).onPositive(new j53(this, 2)).onNegative(new c53(3)).dismissListener(new l53(this, 1)).show();
    }

    private void showProgressDurationSeekbarForNewZoom() {
        if (!this.mProgressDurationSeekbarEnabled) {
            if (!this.mShowProgressDurationSeekbarOnZoom) {
                return;
            }
            this.mProgressDurationSeekbarVisibleForZoom = true;
            updateProgressDurationSeekbarToggleUi();
        }
        if (!isProgressDurationSeekbarEffectivelyEnabled() || this.mReleased || this.mLocked || this.mInPictureInPictureMode) {
            return;
        }
        setControlsVisible(true);
    }

    private void showReportIssueDialog() {
        Callback callback = this.mCallback;
        LightningView lightningView = callback != null ? callback.getLightningView() : null;
        String m4429 = d43.m4429(lightningView != null ? lightningView.getThreadSafeUrl() : "");
        String resolveMediaUrl = TextUtils.isEmpty(this.mVideoUrl) ? "" : resolveMediaUrl(lightningView, this.mVideoUrl);
        removeAutoHide();
        Activity activity = this.mActivity;
        String string = activity.getString(R.string.feedback_category_overlay_player_bug_report_code);
        d53 d53Var = new d53(this, 12);
        Set set = idm.internet.download.manager.a.f18045;
        new f60(activity, this, m4429, resolveMediaUrl, string, d53Var).execute();
    }

    public void showSeekFeedback(long j, long j2) {
        long j3 = j2 - j;
        showCenterText(this.mActivity.getString(R.string.overlay_seek_destination, formatTime(j2), (j3 >= 0 ? "+" : "-") + formatTime(Math.abs(j3))));
    }

    private void showSpeedSelector() {
        if (this.mLocked || !this.mHasActiveVideo) {
            return;
        }
        PopupWindow popupWindow = this.mSpeedPopup;
        LinearLayout linearLayout = null;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.mSpeedPopup.dismiss();
            this.mSpeedPopup = null;
            return;
        }
        hideCenterText();
        ScrollView inflateOverlayPopupScroll = inflateOverlayPopupScroll();
        LinearLayout overlayPopupList = getOverlayPopupList(inflateOverlayPopupScroll);
        int i2 = 0;
        while (true) {
            float[] fArr = PLAYBACK_SPEEDS;
            if (i2 >= fArr.length) {
                break;
            }
            float f = fArr[i2];
            LinearLayout makeSelectorOptionRow = makeSelectorOptionRow(overlayPopupList, f == 1.0f ? this.mActivity.getString(R.string.normal) : String.valueOf(f), Float.compare(f, this.mCurrentSpeed) == 0);
            if (Float.compare(f, this.mCurrentSpeed) == 0) {
                linearLayout = makeSelectorOptionRow;
            }
            makeSelectorOptionRow.setOnClickListener(new f53(this, i2, 0));
            overlayPopupList.addView(makeSelectorOptionRow);
            i2++;
        }
        LinearLayout makeSelectorOptionRow2 = makeSelectorOptionRow(overlayPopupList, this.mActivity.getString(R.string.overlay_custom_speed), linearLayout == null);
        makeSelectorOptionRow2.setOnClickListener(new g53(this, 0));
        overlayPopupList.addView(makeSelectorOptionRow2);
        int dp = dp(180);
        inflateOverlayPopupScroll.measure(View.MeasureSpec.makeMeasureSpec(dp, 1073741824), 0);
        PopupWindow popupWindow2 = new PopupWindow((View) inflateOverlayPopupScroll, dp, Math.min(inflateOverlayPopupScroll.getMeasuredHeight(), getHeight() - dp(100)), true);
        this.mSpeedPopup = popupWindow2;
        popupWindow2.setBackgroundDrawable(getOverlayPopupBackground());
        this.mSpeedPopup.setElevation(dp(8));
        this.mSpeedPopup.setOnDismissListener(new h53(this, 0));
        this.mSpeedPopup.showAsDropDown(this.mBtnSpeed, -dp(60), 0);
        if (linearLayout != null) {
            inflateOverlayPopupScroll.post(new i53(linearLayout, inflateOverlayPopupScroll, 0));
        }
        restartAutoHide();
    }

    private void showSubtitleDelayDialog(LoadedSubtitle loadedSubtitle) {
        if (this.mReleased || this.mLocked || this.mInPictureInPictureMode || this.mSelectedSubtitle != loadedSubtitle || this.mSubtitleDelayDialog != null) {
            return;
        }
        PopupWindow popupWindow = this.mSubtitlePopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        removeAutoHide();
        this.mSubtitleDelayDialog = new ei1(this.mActivity).title(R.string.overlay_subtitle_delay_edit).content(R.string.overlay_subtitle_delay_hint).inputType(4098).input((CharSequence) this.mActivity.getString(R.string.overlay_subtitle_delay_hint), (CharSequence) Long.toString(loadedSubtitle.delayMs), false, (hi1) new c53(6)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).autoDismiss(false).onPositive(new h(2, this, loadedSubtitle)).onNegative(new c53(7)).dismissListener(new l53(this, 3)).show();
    }

    private void showSubtitleFailureToast(String str, boolean z) {
        int i2;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                i2 = R.string.overlay_subtitle_load_failed;
            }
            d43.m4315(this.mActivity, str, 1);
        }
        i2 = R.string.overlay_subtitle_memory_limit;
        str = this.mActivity.getString(i2);
        d43.m4315(this.mActivity, str, 1);
    }

    /* renamed from: showSubtitleLoadFailure */
    public void lambda$loadSubtitleFromUri$39(long j, String str, boolean z) {
        if (this.mReleased || j != this.mSubtitleLoadGeneration) {
            return;
        }
        finishSubtitleLoad();
        hideSubtitleLoadingFeedback();
        showSubtitleFailureToast(str, z);
        restartAutoHide();
    }

    private void showSubtitleSelector() {
        if (this.mLocked || !this.mHasActiveVideo) {
            return;
        }
        if (this.mLoadedSubtitles.isEmpty()) {
            openSubtitlePicker();
            return;
        }
        PopupWindow popupWindow = this.mSubtitlePopup;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.mSubtitlePopup.dismiss();
            this.mSubtitlePopup = null;
            return;
        }
        hideCenterText();
        hideActionFeedback();
        ScrollView inflateOverlayPopupScroll = inflateOverlayPopupScroll();
        final LinearLayout overlayPopupList = getOverlayPopupList(inflateOverlayPopupScroll);
        final int i2 = 0;
        View makeSubtitleOptionRow = makeSubtitleOptionRow(overlayPopupList, this.mActivity.getString(R.string.overlay_load_subtitle), false);
        final int i3 = 2;
        makeSubtitleOptionRow.setOnClickListener(new g53(this, 2));
        overlayPopupList.addView(makeSubtitleOptionRow);
        final int i4 = 1;
        boolean z = this.mSelectedSubtitle == null;
        LinearLayout makeSubtitleOptionRow2 = makeSubtitleOptionRow(overlayPopupList, this.mActivity.getString(R.string.off), z);
        LinearLayout linearLayout = z ? makeSubtitleOptionRow2 : null;
        makeSubtitleOptionRow2.setOnClickListener(new g53(this, 3));
        overlayPopupList.addView(makeSubtitleOptionRow2);
        final LoadedSubtitle loadedSubtitle = this.mSelectedSubtitle;
        if (loadedSubtitle != null) {
            View inflate = this.mInflater.inflate(R.layout.video_overlay_subtitle_timing, (ViewGroup) overlayPopupList, false);
            final TextView textView = (TextView) inflate.findViewById(R.id.video_overlay_subtitle_delay);
            textView.setText(this.mActivity.getString(R.string.overlay_subtitle_delay_value_edit, formatSubtitleDelay(loadedSubtitle.delayMs)));
            textView.setContentDescription(this.mActivity.getString(R.string.overlay_subtitle_delay_edit));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.h1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ VideoPlayerOverlay f82;

                {
                    this.f82 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i2;
                    VideoPlayerOverlay.LoadedSubtitle loadedSubtitle2 = loadedSubtitle;
                    VideoPlayerOverlay videoPlayerOverlay = this.f82;
                    if (i5 != 0) {
                        videoPlayerOverlay.lambda$showSubtitleSelector$48(loadedSubtitle2, view);
                    } else {
                        videoPlayerOverlay.lambda$showSubtitleSelector$44(loadedSubtitle2, view);
                    }
                }
            });
            inflate.findViewById(R.id.video_overlay_subtitle_earlier).setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.i1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ VideoPlayerOverlay f90;

                {
                    this.f90 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i2;
                    TextView textView2 = textView;
                    VideoPlayerOverlay.LoadedSubtitle loadedSubtitle2 = loadedSubtitle;
                    VideoPlayerOverlay videoPlayerOverlay = this.f90;
                    if (i5 == 0) {
                        videoPlayerOverlay.lambda$showSubtitleSelector$45(loadedSubtitle2, textView2, view);
                    } else if (i5 != 1) {
                        videoPlayerOverlay.lambda$showSubtitleSelector$47(loadedSubtitle2, textView2, view);
                    } else {
                        videoPlayerOverlay.lambda$showSubtitleSelector$46(loadedSubtitle2, textView2, view);
                    }
                }
            });
            inflate.findViewById(R.id.video_overlay_subtitle_later).setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.i1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ VideoPlayerOverlay f90;

                {
                    this.f90 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i4;
                    TextView textView2 = textView;
                    VideoPlayerOverlay.LoadedSubtitle loadedSubtitle2 = loadedSubtitle;
                    VideoPlayerOverlay videoPlayerOverlay = this.f90;
                    if (i5 == 0) {
                        videoPlayerOverlay.lambda$showSubtitleSelector$45(loadedSubtitle2, textView2, view);
                    } else if (i5 != 1) {
                        videoPlayerOverlay.lambda$showSubtitleSelector$47(loadedSubtitle2, textView2, view);
                    } else {
                        videoPlayerOverlay.lambda$showSubtitleSelector$46(loadedSubtitle2, textView2, view);
                    }
                }
            });
            inflate.findViewById(R.id.video_overlay_subtitle_delay_reset).setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.i1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ VideoPlayerOverlay f90;

                {
                    this.f90 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i3;
                    TextView textView2 = textView;
                    VideoPlayerOverlay.LoadedSubtitle loadedSubtitle2 = loadedSubtitle;
                    VideoPlayerOverlay videoPlayerOverlay = this.f90;
                    if (i5 == 0) {
                        videoPlayerOverlay.lambda$showSubtitleSelector$45(loadedSubtitle2, textView2, view);
                    } else if (i5 != 1) {
                        videoPlayerOverlay.lambda$showSubtitleSelector$47(loadedSubtitle2, textView2, view);
                    } else {
                        videoPlayerOverlay.lambda$showSubtitleSelector$46(loadedSubtitle2, textView2, view);
                    }
                }
            });
            overlayPopupList.addView(inflate);
        }
        Iterator it = new ArrayList(this.mLoadedSubtitles).iterator();
        while (it.hasNext()) {
            final LoadedSubtitle loadedSubtitle2 = (LoadedSubtitle) it.next();
            boolean z2 = loadedSubtitle2 == this.mSelectedSubtitle;
            final LinearLayout makeSubtitleOptionRow3 = makeSubtitleOptionRow(overlayPopupList, loadedSubtitle2.name, z2);
            if (z2) {
                linearLayout = makeSubtitleOptionRow3;
            }
            makeSubtitleOptionRow3.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.h1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ VideoPlayerOverlay f82;

                {
                    this.f82 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i4;
                    VideoPlayerOverlay.LoadedSubtitle loadedSubtitle22 = loadedSubtitle2;
                    VideoPlayerOverlay videoPlayerOverlay = this.f82;
                    if (i5 != 0) {
                        videoPlayerOverlay.lambda$showSubtitleSelector$48(loadedSubtitle22, view);
                    } else {
                        videoPlayerOverlay.lambda$showSubtitleSelector$44(loadedSubtitle22, view);
                    }
                }
            });
            ImageView imageView = (ImageView) makeSubtitleOptionRow3.findViewById(R.id.video_overlay_subtitle_row_delete);
            imageView.setVisibility(0);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: acr.browser.lightning.activity.j1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPlayerOverlay.this.lambda$showSubtitleSelector$49(loadedSubtitle2, overlayPopupList, makeSubtitleOptionRow3, view);
                }
            });
            overlayPopupList.addView(makeSubtitleOptionRow3);
        }
        int dp = dp(280);
        inflateOverlayPopupScroll.measure(View.MeasureSpec.makeMeasureSpec(dp, 1073741824), 0);
        PopupWindow popupWindow2 = new PopupWindow((View) inflateOverlayPopupScroll, dp, Math.min(inflateOverlayPopupScroll.getMeasuredHeight(), getHeight() - dp(100)), true);
        this.mSubtitlePopup = popupWindow2;
        popupWindow2.setBackgroundDrawable(getOverlayPopupBackground());
        this.mSubtitlePopup.setElevation(dp(8));
        this.mSubtitlePopup.setOnDismissListener(new h53(this, 2));
        this.mSubtitlePopup.showAsDropDown(this.mBtnSubtitle, -dp(100), 0);
        if (linearLayout != null) {
            inflateOverlayPopupScroll.post(new i53(linearLayout, inflateOverlayPopupScroll, 2));
        }
        restartAutoHide();
    }

    private void showVideoDetailsDialog() {
        if (this.mReleased || this.mLocked || this.mInPictureInPictureMode || this.mVideoDetailsDialog != null) {
            return;
        }
        Callback callback = this.mCallback;
        LightningView lightningView = callback != null ? callback.getLightningView() : null;
        if (lightningView == null || this.mCallback == null) {
            return;
        }
        String title = this.mVideoTitle.isEmpty() ? lightningView.getTitle() : this.mVideoTitle;
        String threadSafeUrl = lightningView.getThreadSafeUrl();
        mi1 build = new ei1(this.mActivity).title(R.string.overlay_video_details).content(buildVideoDetailsContent(title, resolveMediaUrl(lightningView, this.mVideoUrl), threadSafeUrl, this.mLastDurationMs, 0, 0)).positiveText(R.string.close).neutralText(R.string.copy).onNeutral(new j53(this, 1)).dismissListener(new l53(this, 0)).build();
        this.mVideoDetailsDialog = build;
        removeAutoHide();
        build.show();
        if (this.mHasActiveVideo) {
            this.mCallback.evaluateJavascript("(function(){return window._idmGetVideoDetails()})()", new gx0(this, build, lightningView, title, threadSafeUrl, 1));
        }
    }

    private void showVisualBoostSelector() {
        if (this.mLocked) {
            return;
        }
        PopupWindow popupWindow = this.mVisualBoostPopup;
        LinearLayout linearLayout = null;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.mVisualBoostPopup.dismiss();
            this.mVisualBoostPopup = null;
            return;
        }
        hideCenterText();
        ScrollView inflateOverlayPopupScroll = inflateOverlayPopupScroll();
        LinearLayout overlayPopupList = getOverlayPopupList(inflateOverlayPopupScroll);
        int i2 = 0;
        while (true) {
            if (i2 >= VISUAL_BOOST_FILTERS.length) {
                break;
            }
            LinearLayout makeSelectorOptionRow = makeSelectorOptionRow(overlayPopupList, getVisualBoostLabel(i2), i2 == this.mVisualBoostIndex);
            if (i2 == this.mVisualBoostIndex) {
                linearLayout = makeSelectorOptionRow;
            }
            makeSelectorOptionRow.setOnClickListener(new f53(this, i2, 2));
            overlayPopupList.addView(makeSelectorOptionRow);
            i2++;
        }
        int dp = dp(m31.DEFAULT_DRAG_ANIMATION_DURATION);
        inflateOverlayPopupScroll.measure(View.MeasureSpec.makeMeasureSpec(dp, 1073741824), 0);
        PopupWindow popupWindow2 = new PopupWindow((View) inflateOverlayPopupScroll, dp, Math.min(inflateOverlayPopupScroll.getMeasuredHeight(), getHeight() - dp(100)), true);
        this.mVisualBoostPopup = popupWindow2;
        popupWindow2.setBackgroundDrawable(getOverlayPopupBackground());
        this.mVisualBoostPopup.setElevation(dp(8));
        this.mVisualBoostPopup.setOnDismissListener(new h53(this, 3));
        this.mVisualBoostPopup.showAsDropDown(this.mBtnVisualBoost, -dp(80), 0);
        if (linearLayout != null) {
            inflateOverlayPopupScroll.post(new i53(linearLayout, inflateOverlayPopupScroll, 3));
        }
        restartAutoHide();
    }

    private void startAdditiveHorizontalSeekGesture(MotionEvent motionEvent) {
        this.mHorizontalScrolling = true;
        this.mScrollStartX = motionEvent.getX();
        this.mSeekGestureStartMs = this.mLastPositionMs;
        long j = this.mIsLive ? this.mSeekWindowEndMs - this.mSeekWindowStartMs : this.mLastDurationMs;
        this.mSeekGestureRangeMs = j > 0 ? (int) Math.min(HttpRequestor.DEFAULT_READ_TIMEOUT_MILLIS, j) : 120000;
        removeAutoHide();
        cancelUnderlyingTouchForOverlayGesture(motionEvent, "seek");
    }

    private void startAdditivePanGesture(MotionEvent motionEvent) {
        this.mPanning = true;
        removeAutoHide();
        if (this.mZoomGestureOwnsTouch) {
            this.mUnderlyingTouchCanceled = true;
        } else {
            cancelUnderlyingTouchForOverlayGesture(motionEvent, "pan");
        }
    }

    private void startAdditivePinchGesture(MotionEvent motionEvent) {
        removeAutoHide();
        cancelUnderlyingTouchForOverlayGesture(motionEvent, "pinch");
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [int, boolean] */
    private void startAdditiveVerticalGesture(MotionEvent motionEvent) {
        this.mVerticalScrolling = true;
        int i2 = (this.mScrollStartX > (getWidth() / 2.0f) ? 1 : (this.mScrollStartX == (getWidth() / 2.0f) ? 0 : -1));
        this.mLeftSide = i2 >>> 31;
        if (i2 < 0) {
            this.mStartBrightness = getCurrentBrightness();
        } else {
            this.mStartVolume = this.mAudioManager.getStreamVolume(3);
        }
        this.mScrollStartY = motionEvent.getY();
        removeAutoHide();
        cancelUnderlyingTouchForOverlayGesture(motionEvent, this.mLeftSide ? "brightness" : "volume");
    }

    public void startLongPressSeek(MotionEvent motionEvent) {
        if (this.mReleased || this.mLocked || this.mInPictureInPictureMode || !this.mHasActiveVideo || this.mLongPressSeeking || this.mPinching || this.mPanning || this.mVerticalScrolling || this.mHorizontalScrolling || this.mUnderlyingGestureOwnsTouch || isZoomedOrPanned() || !isLongPressSeekEnabledForPage()) {
            return;
        }
        int i2 = motionEvent.getX() < ((float) getWidth()) / 3.0f ? -1 : motionEvent.getX() > (((float) getWidth()) * 2.0f) / 3.0f ? 1 : 0;
        if (i2 != 0) {
            this.mSuppressNextConfirmedTap = false;
            this.mForwardSingleTapToUnderlying = false;
            this.mOverlayGestureConsumed = true;
            cancelUnderlyingTouchForOverlayGesture(motionEvent, "long-press seek");
            if (this.mIsLive && !canSeek()) {
                showCenterText(this.mActivity.getString(R.string.overlay_live_not_seekable));
                return;
            }
            performHapticFeedback(0);
            removeAutoHide();
            this.mLongPressSeeking = true;
            this.mLongPressSeekDirection = i2;
            long j = this.mLastPositionMs;
            this.mLongPressSeekOriginMs = j;
            this.mLongPressSeekTargetMs = j;
            this.mLongPressSeekStartUptimeMs = SystemClock.uptimeMillis();
            continueLongPressSeek();
        }
    }

    private void startProgressUpdater() {
        this.mProgressUpdaterRunning = true;
    }

    private void stopLongPressSeek() {
        if (this.mLongPressSeeking) {
            this.mLongPressSeeking = false;
            this.mHandler.removeCallbacks(this.mLongPressSeekRunnable);
            restartAutoHide();
        }
    }

    private void stopProgressUpdater() {
        this.mProgressUpdaterRunning = false;
    }

    private void syncProgressDurationSeekbarForZoomTransition(boolean z) {
        boolean isZoomedOrPanned = isZoomedOrPanned();
        if (z) {
            if (isZoomedOrPanned) {
                return;
            }
            clearProgressDurationSeekbarZoomOverride();
        } else if (isZoomedOrPanned) {
            showProgressDurationSeekbarForNewZoom();
        }
    }

    private void tintBottomSeekBar(SeekBar seekBar) {
        int bottomSeekBarProgressColor = getBottomSeekBarProgressColor();
        int bottomSeekBarTrackColor = getBottomSeekBarTrackColor();
        int withAlpha = withAlpha(bottomSeekBarTrackColor, BOTTOM_SEEKBAR_BUFFERED_ALPHA);
        seekBar.setProgressTintList(ColorStateList.valueOf(bottomSeekBarProgressColor));
        seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(bottomSeekBarTrackColor));
        seekBar.setSecondaryProgressTintList(ColorStateList.valueOf(withAlpha));
        seekBar.setThumbTintList(ColorStateList.valueOf(bottomSeekBarProgressColor));
        seekBar.setSplitTrack(false);
    }

    private static long toMediaTimeMs(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d) || d <= 0.0d) {
            return 0L;
        }
        return (long) (d * 1000.0d);
    }

    private int toSeekBarProgress(long j) {
        long max = Math.max(0L, Math.min(this.mBottomSeekBarSpanMs, j - this.mBottomSeekBarStartMs));
        if (this.mBottomSeekBarSpanMs <= 2147483647L) {
            return (int) max;
        }
        return (int) Math.round((this.mBottomSeekBar.getMax() / this.mBottomSeekBarSpanMs) * max);
    }

    public void toggleControls() {
        if (!this.mLocked) {
            if (!this.mControlsVisible || areControlsActuallyVisible()) {
                setControlsVisible(!this.mControlsVisible);
                if (!this.mControlsVisible) {
                    return;
                }
            } else {
                setControlsVisible(true);
            }
            restartAutoHide();
            return;
        }
        int visibility = this.mLockButton.getVisibility();
        View view = this.mLockButton;
        if (visibility == 0) {
            view.setVisibility(8);
            return;
        }
        applyOverlayButtonInsets(view, getSafeInsets());
        this.mLockButton.setVisibility(0);
        scheduleLockButtonHide();
    }

    public void toggleLock() {
        this.mLocked = !this.mLocked;
        this.mLockedBackPressedAtMs = 0L;
        updateToolbarIconLabel(this.mBtnLock);
        if (this.mLocked) {
            removeAutoHide();
            dismissOverlayPopups();
            resetForwardedGestureState();
            this.mPinching = false;
            this.mControlsVisible = false;
            this.mTopBar.animate().cancel();
            this.mTopBar.setVisibility(8);
            this.mExpandButton.setVisibility(8);
            applyOverlayButtonInsets(this.mLockButton, getSafeInsets());
            this.mLockButton.setVisibility(0);
            showActionFeedback(this.mActivity.getString(R.string.overlay_player_locked));
            scheduleLockButtonHide();
        } else {
            this.mHandler.removeCallbacks(this.mHideLockRunnable);
            this.mLockButton.setVisibility(8);
            resetForwardedGestureState();
            this.mPinching = false;
            setControlsVisible(true);
            showActionFeedback(this.mActivity.getString(R.string.overlay_player_unlocked));
            restartAutoHide();
        }
        updateBottomMediaControlsUi();
    }

    private void toggleLoop() {
        Callback callback;
        if (this.mLocked || !this.mHasActiveVideo || (callback = this.mCallback) == null) {
            return;
        }
        callback.evaluateJavascript(buildLoopToggleJavascript(), new h91(this, 3));
    }

    private void toggleMute() {
        if (this.mLocked) {
            return;
        }
        int streamVolume = this.mAudioManager.getStreamVolume(3);
        if (streamVolume > 0) {
            this.mSavedVolume = streamVolume;
            this.mAudioManager.setStreamVolume(3, 0, 0);
        } else {
            float f = this.mSavedVolume;
            AudioManager audioManager = this.mAudioManager;
            if (f > 0.0f) {
                audioManager.setStreamVolume(3, (int) f, 0);
            } else {
                audioManager.adjustStreamVolume(3, 1, 0);
            }
        }
        this.mIsMuted = this.mAudioManager.getStreamVolume(3) == 0;
        updateMuteToggleUi();
        showActionFeedback(this.mActivity.getString(this.mIsMuted ? R.string.overlay_muted : R.string.overlay_unmuted));
        restartAutoHide();
    }

    public void togglePlayPause() {
        if (this.mLocked || !this.mHasActiveVideo) {
            return;
        }
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.evaluateJavascript("(function(){ var handled = false; var result = null; var fn = window._idmVideoCommand; if (typeof fn === 'function') {   result = fn('togglePlay', {});   if (result !== null && typeof result !== 'undefined') handled = true; } if (!handled) {   var legacy = window._idmControlMedia;   if (typeof legacy === 'function') legacy('togglePlay');   result = 'legacy-toggle'; } return result;})()", null);
        }
        restartAutoHide();
    }

    private void toggleProgressDurationSeekbarControls() {
        boolean z = !isProgressDurationSeekbarEffectivelyEnabled();
        this.mProgressDurationSeekbarVisibleForZoom = false;
        this.mProgressDurationSeekbarEnabled = z;
        updateProgressDurationSeekbarToggleUi();
        updateBottomMediaControlsUi();
        Activity activity = this.mActivity;
        showActionFeedback(activity.getString(this.mProgressDurationSeekbarEnabled ? R.string.overlay_x_on : R.string.overlay_x_off, activity.getString(R.string.overlay_progress_duration_seekbar)));
        restartAutoHide();
    }

    private LinearLayout.LayoutParams toolbarItemLp(View view) {
        return new LinearLayout.LayoutParams(getToolbarItemWidth(view), getToolbarItemHeight(view));
    }

    private void triggerDownload() {
        if (this.mHasActiveVideo) {
            Callback callback = this.mCallback;
            LightningView lightningView = callback != null ? callback.getLightningView() : null;
            if (lightningView == null || this.mCallback == null) {
                return;
            }
            String title = this.mVideoTitle.isEmpty() ? lightningView.getTitle() : this.mVideoTitle;
            if (this.mVideoUrl.isEmpty()) {
                this.mCallback.evaluateJavascript("(function(){return window._idmGetVideoUrl()})()", new lj(this, lightningView, title, 2));
            } else {
                triggerDownloadForUrl(lightningView, title, this.mVideoUrl);
            }
            restartAutoHide();
        }
    }

    private void triggerDownloadForUrl(LightningView lightningView, String str, String str2) {
        Callback callback;
        if (d43.m4286(lightningView.getThreadSafeUrl())) {
            new ei1(this.mActivity).title(R.string.youtube_request).content(R.string.youtube_request_desc).positiveText(R.string.action_ok).show();
            return;
        }
        if (TextUtils.isEmpty(str2) || (callback = this.mCallback) == null) {
            return;
        }
        RemoteFile probableUrlForObjectUrl = callback.getProbableUrlForObjectUrl(lightningView, str2);
        if ((probableUrlForObjectUrl == null || !this.mCallback.triggerCapturedDownload(lightningView, probableUrlForObjectUrl)) && !this.mCallback.showCapturedDownloadList(lightningView)) {
            if (d43.m4238("blob:", str2)) {
                p7.m8078().m8117(new d53(this, 9));
            } else {
                p7.m8078().m8117(new xd(this, lightningView, str2, str, 28));
            }
        }
    }

    private boolean trySetSelectedSubtitle(LoadedSubtitle loadedSubtitle) {
        boolean z = true;
        try {
            setSelectedSubtitle(loadedSubtitle);
            return true;
        } catch (OutOfMemoryError | RuntimeException e) {
            String message = e.getMessage();
            if (!(e instanceof OutOfMemoryError) && !(e instanceof wj2)) {
                z = false;
            }
            showSubtitleFailureToast(message, z);
            return false;
        }
    }

    private void updateActionFeedbackPosition() {
        TextView textView = this.mActionFeedback;
        if (textView == null || this.mTopBar == null) {
            return;
        }
        textView.post(new d53(this, 6));
    }

    private void updateBottomBarLayout(boolean z) {
        if (this.mBottomControlsExpanded != z) {
            this.mBottomControlsExpanded = z;
            ViewGroup.LayoutParams layoutParams = this.mBottomBar.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.width = (-2) >> (z ? 1 : 0);
                layoutParams2.gravity = (z ? 3 : 1) | 80;
                this.mBottomBar.setLayoutParams(layoutParams2);
            }
            updateBottomBarMargins(getSafeInsets());
        }
    }

    private void updateBottomBarMargins(j21 j21Var) {
        if (applyBottomBarMargins(j21Var)) {
            LinearLayout linearLayout = this.mBottomBar;
            linearLayout.setLayoutParams(linearLayout.getLayoutParams());
        }
    }

    public void updateBottomMediaControlsUi() {
        String str;
        TextView textView;
        String string;
        SeekBar seekBar;
        if (this.mBottomBar != null) {
            boolean shouldShowBottomMediaControls = shouldShowBottomMediaControls();
            updateBottomBarLayout(shouldShowBottomMediaControls);
            if (this.mControlsVisible && shouldShowBottomMediaControls) {
                this.mBottomBar.setVisibility(0);
                if (this.mBottomBar.getAlpha() <= 0.05f) {
                    this.mBottomBar.setAlpha(1.0f);
                }
            } else {
                this.mBottomBar.animate().cancel();
                this.mBottomBar.setAlpha(0.0f);
                this.mBottomBar.setVisibility(8);
            }
            ImageView imageView = this.mBottomPlayPauseButton;
            if (imageView != null) {
                imageView.setVisibility(shouldShowBottomMediaControls ? 0 : 8);
                this.mBottomPlayPauseButton.setImageResource(this.mLastEnded ? R.drawable.ic_action_refresh : this.mLastPlaying ? R.drawable.ic_overlay_pause : R.drawable.ic_overlay_play);
                this.mBottomPlayPauseButton.setContentDescription(this.mActivity.getString(this.mLastEnded ? R.string.overlay_replay : this.mLastPlaying ? R.string.pause : R.string.play));
                this.mBottomPlayPauseButton.setEnabled(!this.mLocked && this.mHasActiveVideo);
            }
            if (this.mBottomSeekBar != null) {
                if (!this.mBottomSeekTracking) {
                    boolean z = this.mIsLive;
                    long j = z ? this.mSeekWindowStartMs : 0L;
                    this.mBottomSeekBarStartMs = j;
                    long max = Math.max(1L, (z ? this.mSeekWindowEndMs : this.mLastDurationMs) - j);
                    this.mBottomSeekBarSpanMs = max;
                    this.mBottomSeekBar.setMax((int) Math.min(2147483647L, max));
                    this.mBottomSeekBar.setProgress(toSeekBarProgress(this.mLastPositionMs));
                }
                this.mBottomSeekBar.setSecondaryProgress(this.mBottomSeekTracking ? 0 : toSeekBarProgress(this.mBufferedEndMs));
                boolean z2 = shouldShowBottomMediaControls && !this.mLocked && canSeek();
                this.mBottomSeekBar.setEnabled(z2);
                this.mBottomSeekBar.setAlpha(z2 ? 1.0f : 0.45f);
                this.mBottomSeekBar.setVisibility(shouldShowBottomMediaControls ? 0 : 8);
            }
            LinearLayout linearLayout = this.mBottomTimeRow;
            if (linearLayout != null) {
                linearLayout.setVisibility(shouldShowBottomMediaControls ? 0 : 8);
            }
            long seekBarPositionMs = (!this.mBottomSeekTracking || (seekBar = this.mBottomSeekBar) == null) ? this.mLastPositionMs : getSeekBarPositionMs(seekBar.getProgress());
            if (this.mBottomPositionText != null) {
                String formatTime = formatTime(Math.max(0L, seekBarPositionMs));
                if (this.mIsLive && canSeek()) {
                    String formatTime2 = formatTime(Math.max(0L, this.mSeekWindowEndMs - seekBarPositionMs));
                    this.mBottomPositionText.setText("-" + formatTime2);
                    textView = this.mBottomPositionText;
                    string = this.mActivity.getString(R.string.overlay_behind_live, formatTime2);
                } else {
                    this.mBottomPositionText.setText(formatTime);
                    textView = this.mBottomPositionText;
                    string = this.mActivity.getString(R.string.overlay_elapsed_time, formatTime);
                }
                textView.setContentDescription(string);
                this.mBottomPositionText.setEnabled((this.mLocked || this.mIsLive || !canSeek()) ? false : true);
                this.mBottomPositionText.setVisibility(shouldShowBottomMediaControls ? 0 : 8);
            }
            TextView textView2 = this.mBottomDurationText;
            if (textView2 != null) {
                if (this.mIsLive) {
                    textView2.setText((!canSeek() || isAtLiveEdge()) ? R.string.overlay_live : R.string.overlay_go_live);
                    TextView textView3 = this.mBottomDurationText;
                    textView3.setContentDescription(textView3.getText());
                } else {
                    long j2 = this.mLastDurationMs;
                    if (j2 > 0) {
                        if (this.mShowRemainingTime) {
                            j2 = Math.max(0L, j2 - seekBarPositionMs);
                        }
                        str = formatTime(j2);
                    } else {
                        str = MEDIA_TIME_UNAVAILABLE;
                    }
                    this.mBottomDurationText.setText((!this.mShowRemainingTime || this.mLastDurationMs <= 0) ? str : f30.m5292("-", str));
                    this.mBottomDurationText.setContentDescription(this.mActivity.getString(this.mShowRemainingTime ? R.string.overlay_remaining_time : R.string.overlay_total_time, str));
                }
                this.mBottomDurationText.setEnabled((this.mLocked || !canSeek() || isAtLiveEdge()) ? false : true);
                this.mBottomDurationText.setVisibility(shouldShowBottomMediaControls ? 0 : 8);
            }
            updateSubtitleBottomPadding();
        }
    }

    public void updateInsetsLayout() {
        int i2;
        j21 safeInsets = getSafeInsets();
        LinearLayout linearLayout = this.mTopBar;
        if (linearLayout != null && (linearLayout.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            updateToolbarPadding(safeInsets);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mTopBar.getLayoutParams();
            layoutParams.leftMargin = 0;
            layoutParams.topMargin = 0;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = 0;
            if (this.mToolbarCustomPosition) {
                boolean z = this.mToolbarDragging && this.mToolbarDragWidth > 0 && this.mToolbarDragHeight > 0;
                layoutParams.width = z ? this.mToolbarDragWidth : estimateFloatingToolbarWidth();
                int floatingToolbarLayoutHeight = z ? this.mToolbarDragHeight : getFloatingToolbarLayoutHeight();
                layoutParams.height = floatingToolbarLayoutHeight;
                layoutParams.gravity = 51;
                int i3 = layoutParams.width;
                if (floatingToolbarLayoutHeight <= 0) {
                    floatingToolbarLayoutHeight = getFloatingToolbarPlacementHeight();
                }
                ToolbarMovementBounds toolbarMovementBounds = getToolbarMovementBounds(i3, floatingToolbarLayoutHeight);
                layoutParams.leftMargin = getToolbarCustomLeft(toolbarMovementBounds);
                i2 = getToolbarCustomTop(toolbarMovementBounds);
            } else {
                int effectiveToolbarPosition = getEffectiveToolbarPosition();
                if (effectiveToolbarPosition == 1) {
                    layoutParams.leftMargin = safeInsets.f7524;
                } else if (effectiveToolbarPosition != 2) {
                    if (effectiveToolbarPosition != 3) {
                        i2 = safeInsets.f7523;
                    }
                    layoutParams.bottomMargin = safeInsets.f7522;
                    this.mTopBar.setLayoutParams(layoutParams);
                } else {
                    layoutParams.rightMargin = safeInsets.f7525;
                }
                layoutParams.topMargin = safeInsets.f7523;
                layoutParams.bottomMargin = safeInsets.f7522;
                this.mTopBar.setLayoutParams(layoutParams);
            }
            layoutParams.topMargin = i2;
            this.mTopBar.setLayoutParams(layoutParams);
        }
        if (this.mBottomBar != null) {
            updateBottomBarMargins(safeInsets);
            this.mBottomBar.setPadding(dp(12), dp(6), dp(12), dp(6));
        }
        applyOverlayButtonInsets(this.mLockButton, safeInsets);
        applyOverlayButtonInsets(this.mExpandButton, safeInsets);
        FrameLayout frameLayout = this.mGestureIndicator;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = this.mGestureIndicator.getChildAt(0);
            if (childAt.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                j21 backAnchorMargins = getBackAnchorMargins(safeInsets);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams2.topMargin = safeInsets.f7523 + dp(8);
                layoutParams2.leftMargin = backAnchorMargins.f7524;
                layoutParams2.rightMargin = backAnchorMargins.f7525;
                childAt.setLayoutParams(layoutParams2);
            }
        }
        TextView textView = this.mActionFeedback;
        if (textView == null || textView.getVisibility() != 0) {
            return;
        }
        updateActionFeedbackPosition();
    }

    private void updateLoopToggleUi() {
        ImageView imageView = this.mBtnLoop;
        if (imageView != null) {
            imageView.setImageResource(this.mIsLooping ? R.drawable.ic_overlay_loop : R.drawable.ic_overlay_loop_off);
            ImageView imageView2 = this.mBtnLoop;
            boolean z = this.mIsLooping;
            Activity activity = this.mActivity;
            imageView2.setContentDescription(z ? activity.getString(R.string.overlay_x_on, activity.getString(R.string.overlay_loop)) : activity.getString(R.string.overlay_x_off, activity.getString(R.string.overlay_loop)));
            updateToolbarIconLabel(this.mBtnLoop);
        }
    }

    private void updateMuteToggleUi() {
        ImageView imageView = this.mBtnMute;
        if (imageView != null) {
            imageView.setImageResource(this.mIsMuted ? R.drawable.ic_overlay_volume_off : R.drawable.ic_overlay_volume_on);
            this.mBtnMute.setContentDescription(this.mActivity.getString(this.mIsMuted ? R.string.overlay_unmute : R.string.overlay_mute));
            updateToolbarIconLabel(this.mBtnMute);
        }
    }

    private void updatePlaybackSpeedUi() {
        int length;
        ImageView imageView = this.mBtnSpeed;
        if (imageView != null) {
            imageView.setContentDescription(this.mActivity.getString(R.string.overlay_speed_x, String.valueOf(this.mCurrentSpeed)));
        }
        updateToolbarIconLabel(this.mBtnSpeed);
        PopupWindow popupWindow = this.mSpeedPopup;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        LinearLayout overlayPopupList = getOverlayPopupList((ScrollView) this.mSpeedPopup.getContentView());
        int i2 = 0;
        boolean z = false;
        while (true) {
            float[] fArr = PLAYBACK_SPEEDS;
            length = fArr.length;
            int i3 = 8;
            if (i2 >= length) {
                break;
            }
            boolean z2 = Float.compare(fArr[i2], this.mCurrentSpeed) == 0;
            z |= z2;
            View findViewById = overlayPopupList.getChildAt(i2).findViewById(R.id.video_overlay_selector_row_check);
            if (z2) {
                i3 = 0;
            }
            findViewById.setVisibility(i3);
            i2++;
        }
        overlayPopupList.getChildAt(length).findViewById(R.id.video_overlay_selector_row_check).setVisibility(z ? 8 : 0);
    }

    private void updatePlaybackStatus() {
        if (this.mPlaybackStatus != null) {
            boolean z = this.mBuffering && d43.m4567(this.mActivity).f11119;
            int i2 = this.mPlaybackErrorCode;
            int i3 = i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? z ? R.string.overlay_buffering : 0 : R.string.overlay_playback_unsupported : R.string.overlay_playback_decode_error : R.string.overlay_playback_network_error : R.string.overlay_playback_aborted;
            boolean z2 = (i3 == 0 || !this.mHasActiveVideo || this.mReleased || this.mInPictureInPictureMode) ? false : true;
            this.mPlaybackStatus.setVisibility(z2 ? 0 : 8);
            this.mBufferingSpinner.setVisibility((z && this.mPlaybackErrorCode == 0) ? 0 : 8);
            if (z2) {
                this.mPlaybackStatusText.setText(i3);
            }
        }
    }

    private void updateProgressDurationSeekbarToggleUi() {
        if (this.mBtnProgressDurationSeekbar != null) {
            boolean isProgressDurationSeekbarEffectivelyEnabled = isProgressDurationSeekbarEffectivelyEnabled();
            this.mBtnProgressDurationSeekbar.setImageResource(isProgressDurationSeekbarEffectivelyEnabled ? R.drawable.ic_overlay_web_controls : R.drawable.ic_overlay_web_controls_off);
            ImageView imageView = this.mBtnProgressDurationSeekbar;
            Activity activity = this.mActivity;
            imageView.setContentDescription(activity.getString(isProgressDurationSeekbarEffectivelyEnabled ? R.string.overlay_x_on : R.string.overlay_x_off, activity.getString(R.string.overlay_progress_duration_seekbar)));
            updateToolbarIconLabel(this.mBtnProgressDurationSeekbar);
        }
    }

    private void updateSubtitleBottomPadding() {
        if (this.mSubtitleView == null || this.mReleased) {
            return;
        }
        float f = d43.m4567(this.mActivity).f10981 / 100.0f;
        int height = (this.mSubtitleView.getHeight() - this.mSubtitleView.getPaddingTop()) - this.mSubtitleView.getPaddingBottom();
        if (this.mControlsVisible && !this.mLocked && !this.mInPictureInPictureMode && height > 0) {
            int bottom = this.mSubtitleView.getBottom() - this.mSubtitleView.getPaddingBottom();
            LinearLayout linearLayout = this.mBottomBar;
            int min = (linearLayout == null || linearLayout.getVisibility() != 0 || this.mBottomBar.getHeight() <= 0) ? bottom : Math.min(bottom, this.mBottomBar.getTop() - dp(4));
            LinearLayout linearLayout2 = this.mTopBar;
            if (linearLayout2 != null && linearLayout2.getVisibility() == 0 && this.mTopBar.getHeight() > 0 && !this.mToolbarCustomPosition && getEffectiveToolbarPosition() == 3) {
                min = Math.min(min, this.mTopBar.getTop() - dp(4));
            }
            f = Math.max(f, clamp((bottom - min) / height, 0.0f, 1.0f));
        }
        if (Float.compare(f, this.mSubtitleBottomPaddingFraction) != 0) {
            this.mSubtitleBottomPaddingFraction = f;
            this.mSubtitleView.setBottomPaddingFraction(f);
            if (this.mResettingSubtitleRenderer) {
                return;
            }
            refreshSubtitleCueDisplayForCurrentSettings();
        }
    }

    private void updateSubtitleCueForPosition(long j) {
        List<ry> list;
        cj0 m5154;
        List list2;
        LoadedSubtitle loadedSubtitle = this.mSelectedSubtitle;
        if (loadedSubtitle != null) {
            dj0 dj0Var = loadedSubtitle.track;
            long j2 = j - loadedSubtitle.delayMs;
            dj0Var.getClass();
            synchronized (ej0.class) {
                bj0 bj0Var = dj0Var.f4494;
                if (bj0Var == null) {
                    throw new IllegalStateException("Subtitle track is closed");
                }
                m5154 = ej0.m5154(bj0Var, j2);
            }
            if (m5154 == null) {
                return;
            }
            if (m5154 != ej0.f5060 && (list2 = m5154.f3745) != null && !list2.isEmpty()) {
                list = m5154.f3745;
                setSubtitleViewCues(list);
            }
        }
        list = Collections.EMPTY_LIST;
        setSubtitleViewCues(list);
    }

    private void updateToolbarCustomPositionFromDrag(int i2) {
        ToolbarMovementBounds toolbarMovementBounds;
        float ratioFromValue;
        int i3;
        int i4;
        if (this.mTopBar == null || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        int toolbarMeasuredWidth = getToolbarMeasuredWidth();
        int toolbarMeasuredHeight = getToolbarMeasuredHeight();
        if (!this.mToolbarDragging || (toolbarMovementBounds = this.mToolbarDragBounds) == null) {
            toolbarMovementBounds = getToolbarMovementBounds(toolbarMeasuredWidth, toolbarMeasuredHeight);
        }
        if (isToolbarSidePosition()) {
            i4 = clamp(i2, toolbarMovementBounds.minLeft, toolbarMovementBounds.maxLeft);
            i3 = getToolbarLockedVerticalPosition(toolbarMovementBounds);
            ratioFromValue = ratioFromValue(i4, toolbarMovementBounds.minLeft, toolbarMovementBounds.maxLeft);
        } else {
            int toolbarLockedHorizontalPosition = getToolbarLockedHorizontalPosition(toolbarMovementBounds);
            int clamp = clamp(i2, toolbarMovementBounds.minTop, toolbarMovementBounds.maxTop);
            ratioFromValue = ratioFromValue(clamp, toolbarMovementBounds.minTop, toolbarMovementBounds.maxTop);
            i3 = clamp;
            i4 = toolbarLockedHorizontalPosition;
        }
        this.mToolbarCustomOffsetRatio = ratioFromValue;
        this.mToolbarCustomPosition = true;
        if (!this.mToolbarDragging) {
            saveCurrentToolbarPositionToMemory();
        }
        if (this.mToolbarDragging) {
            applyToolbarFloatingPosition(i4, i3);
            return;
        }
        updateToolbarDragButtonVisibility();
        applyToolbarPositionLayout();
        reflowTopBar();
    }

    private void updateToolbarDragButtonVisibility() {
        ImageView imageView = this.mBtnDrag;
        if (imageView != null) {
            imageView.setVisibility((!this.mToolbarDragEnabled || this.mToolbarCollapsed) ? 8 : 0);
        }
        ImageView imageView2 = this.mBtnResetToolbar;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
    }

    private void updateToolbarIconLabel(View view) {
        TextView toolbarIconLabel = getToolbarIconLabel(view);
        if (toolbarIconLabel != null) {
            toolbarIconLabel.setText(getToolbarShortLabel(view));
            Object parent = view.getParent();
            if (parent instanceof View) {
                ((View) parent).setContentDescription(view.getContentDescription());
            }
        }
    }

    public void updateToolbarInsetsAndClampPersistedPosition() {
        if (!this.mPendingPersistedToolbarPositionClamp || isToolbarDragHandleTouchActive()) {
            return;
        }
        updateInsetsLayout();
        scheduleToolbarPositionClampAfterLayout();
    }

    private void updateToolbarPadding(j21 j21Var) {
        if (this.mReleased || this.mTopBar == null) {
            return;
        }
        j21 horizontalToolbarPadding = getHorizontalToolbarPadding(j21Var);
        int dp = isToolbarSidePosition() ? dp(4) : horizontalToolbarPadding.f7524;
        int dp2 = isToolbarSidePosition() ? dp(4) : horizontalToolbarPadding.f7525;
        if (this.mTopBar.getPaddingLeft() == dp && this.mTopBar.getPaddingRight() == dp2) {
            return;
        }
        this.mTopBar.setPadding(dp, dp(8), dp2, dp(8));
        if (this.mToolbarDragging) {
            return;
        }
        scheduleToolbarViewportUpdateAfterLayout();
    }

    private void updateUnderlyingFullscreenContentAccessibility() {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.setUnderlyingFullscreenContentAccessible(true);
        }
    }

    private void updateVideoDependentUi() {
        if (this.mTopBar != null) {
            int i2 = this.mHasActiveVideo ? 0 : 8;
            View[] viewArr = {this.mBtnSpeed, this.mBtnLoop, this.mBtnScale, this.mBtnDownload, this.mBtnSubtitle, this.mBtnVisualBoost, this.mBtnProgressDurationSeekbar};
            for (int i3 = 0; i3 < 7; i3++) {
                View view = viewArr[i3];
                if (view != null) {
                    view.setVisibility(i2);
                }
            }
            View[] viewArr2 = {this.mBtnPersistSettings, this.mBtnMute, this.mBtnRotate, this.mBtnEqualizer, this.mBtnLock, this.mBtnPip, this.mBtnMinimize, this.mBtnBgPlay, this.mBtnInfo, this.mBtnBack, this.mBtnCollapseExpand, this.mBtnReportIssue};
            for (int i4 = 0; i4 < 12; i4++) {
                View view2 = viewArr2[i4];
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
            updateToolbarDragButtonVisibility();
            updateProgressDurationSeekbarToggleUi();
            if (!this.mHasActiveVideo) {
                setSubtitleViewCues(Collections.EMPTY_LIST);
            }
            if (!this.mHasActiveVideo) {
                this.mTitleText.setVisibility(8);
                this.mTopBar.setAlpha(1.0f);
                this.mTopBar.setVisibility((this.mLocked || this.mInPictureInPictureMode) ? 8 : 0);
                this.mBottomBar.setAlpha(0.0f);
                this.mBottomBar.setVisibility(8);
            } else if (this.mControlsVisible && shouldShowBottomMediaControls()) {
                this.mBottomBar.setAlpha(1.0f);
                this.mBottomBar.setVisibility(0);
            }
            updateBottomMediaControlsUi();
            post(new d53(this, 7));
        }
    }

    private boolean usesLandscapeToolbarEdges() {
        return !isToolbarSidePosition() && getToolbarPositionOrientation() == 2;
    }

    private int valueFromRatio(float f, int i2, int i3) {
        if (i3 <= i2) {
            return i2;
        }
        return Math.round((Math.max(0.0f, Math.min(1.0f, f)) * (i3 - i2)) + i2);
    }

    private int withAlpha(int i2, int i3) {
        return Color.argb(i3, Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    private void writeToolbarPositionsToSettings() {
        if (!this.mPortraitToolbarPosition.custom && !this.mLandscapeToolbarPosition.custom) {
            this.mUiSettings.setToolbarPosition(null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TOOLBAR_POSITION_VERSION, 2);
            putToolbarPositionObject(jSONObject, TOOLBAR_POSITION_PORTRAIT, this.mPortraitToolbarPosition);
            putToolbarPositionObject(jSONObject, TOOLBAR_POSITION_LANDSCAPE, this.mLandscapeToolbarPosition);
            this.mUiSettings.setToolbarPosition(jSONObject.toString());
        } catch (JSONException unused) {
        }
    }

    public void applyWindowInsets(WindowInsets windowInsets) {
        this.mLastWindowInsets = windowInsets;
        updateInsetsLayout();
        scheduleToolbarPositionClampAfterLayout();
    }

    public boolean consumeLockedBackPress() {
        if (!this.mLocked) {
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.mLockedBackPressedAtMs;
        if (j > 0 && elapsedRealtime - j <= LOCKED_BACK_EXIT_WINDOW_MS) {
            this.mLockedBackPressedAtMs = 0L;
            return false;
        }
        this.mLockedBackPressedAtMs = elapsedRealtime;
        showActionFeedback(this.mActivity.getString(R.string.overlay_press_back_again_to_exit_player));
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mForwardingContainerTouch) {
            return false;
        }
        if (this.mInPictureInPictureMode || isTouchTailAfterPip(motionEvent)) {
            return true;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            resetToolbarHideRunnersForTouch(motionEvent);
            boolean isVisibleOverlayChromeTouch = isVisibleOverlayChromeTouch(motionEvent);
            this.mOverlayChromeTouchActive = isVisibleOverlayChromeTouch;
            if (isVisibleOverlayChromeTouch) {
                removeAutoHide();
            }
        }
        if (!this.mOverlayChromeTouchActive) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.mOverlayChromeTouchActive = false;
            }
            return this.mLocked ? consumeLockedNonChromeTouch(motionEvent) : handleAdditiveTouchEvent(motionEvent, true);
        }
        if (actionMasked == 3) {
            this.mBottomSeekTracking = false;
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } finally {
            if (actionMasked == 1 || actionMasked == 3) {
                this.mOverlayChromeTouchActive = false;
                restartAutoHide();
            }
        }
    }

    public boolean isOverlayChromeTouch(MotionEvent motionEvent) {
        if (this.mInPictureInPictureMode) {
            return false;
        }
        return motionEvent.getActionMasked() != 0 ? this.mOverlayChromeTouchActive : isVisibleOverlayChromeTouch(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        requestApplyInsets();
        post(new d53(this, 10));
        if (!this.mReleased && this.mToolbarViewportUpdateDroppedOnDetach) {
            scheduleToolbarViewportUpdateAfterLayout();
        }
        this.mToolbarViewportUpdateDroppedOnDetach = false;
        if (this.mReleased) {
            return;
        }
        scheduleToolbarPositionClampAfterLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.mToolbarViewportUpdateDroppedOnDetach = this.mToolbarViewportPreDrawListener != null;
        clearToolbarViewportPreDrawListener();
        clearToolbarPositionClampPreDrawListener();
        super.onDetachedFromWindow();
    }

    public void onEnterPip() {
        this.mInPictureInPictureMode = true;
        this.mBottomSeekTracking = false;
        this.mWasFullscreen = true;
        cancelTouchesForPip();
        this.mAwaitingFreshDown = true;
        if (Float.isNaN(this.mBrightnessBeforePip)) {
            this.mBrightnessBeforePip = this.mActivity.getWindow().getAttributes().screenBrightness;
            setWindowBrightness(this.mSavedBrightness);
        }
        this.mPrePipAspectIndex = this.mAspectIndex;
        resetPinchZoom();
        stopProgressUpdater();
        hideOverlayUiForPip();
        setControlsVisible(false);
        setClickable(false);
        setFocusable(false);
        setVisibility(8);
    }

    public void onExitPip() {
        this.mInPictureInPictureMode = false;
        if (!this.mReleased && !Float.isNaN(this.mBrightnessBeforePip)) {
            setWindowBrightness(this.mBrightnessBeforePip);
            this.mBrightnessBeforePip = Float.NaN;
        }
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        int i2 = this.mPrePipAspectIndex;
        if (i2 >= 0 && i2 < ASPECT_MODES.length) {
            this.mAspectIndex = i2;
            applyAspectRatio(i2);
            updateToolbarIconLabel(this.mBtnScale);
        }
        this.mPrePipAspectIndex = 0;
        setControlsVisible(true ^ this.mLocked);
        if (this.mLocked) {
            applyOverlayButtonInsets(this.mLockButton, getSafeInsets());
            this.mLockButton.setVisibility(0);
            scheduleLockButtonHide();
        }
        startProgressUpdater();
        if (!this.mLocked) {
            restartAutoHide();
        }
        onHostConfigurationChanged();
    }

    public boolean onForwardingContainerTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.mOverlayChromeTouchActive = false;
        }
        if (this.mInPictureInPictureMode || isTouchTailAfterPip(motionEvent)) {
            return true;
        }
        if (this.mLocked) {
            return consumeLockedNonChromeTouch(motionEvent);
        }
        boolean handleAdditiveTouchEvent = handleAdditiveTouchEvent(motionEvent, false);
        if (handleAdditiveTouchEvent) {
            return handleAdditiveTouchEvent;
        }
        noteUnderlyingTouch(motionEvent.getActionMasked());
        return handleAdditiveTouchEvent;
    }

    public void onFullscreenContainerAttached() {
        updateUnderlyingFullscreenContentAccessibility();
    }

    public void onHostConfigurationChanged() {
        requestLayout();
        scheduleToolbarViewportUpdateAfterLayout();
        TextView textView = this.mActionFeedback;
        if (textView != null && textView.getVisibility() == 0) {
            updateActionFeedbackPosition();
        }
        post(new d53(this, 5));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (!applyBottomBarMargins(getSafeInsets()) || this.mBottomBar.getVisibility() == 8) {
            return;
        }
        measureChildWithMargins(this.mBottomBar, View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), 0, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824), 0);
    }

    public void onProgressUpdate(double d, double d2, boolean z, boolean z2, String str, String str2, String str3, Boolean bool, double d3, boolean z3, int i2, boolean z4, double d4, double d5, double d6) {
        if (this.mReleased || !this.mProgressUpdaterRunning) {
            return;
        }
        if (!this.mHasActiveVideo) {
            setHasActiveVideo(true);
        }
        long mediaTimeMs = z4 ? 0L : toMediaTimeMs(d2);
        long mediaTimeMs2 = toMediaTimeMs(d);
        if (str != null && !str.isEmpty() && !str.equals(this.mVideoUrl)) {
            this.mVideoUrl = str;
            if (str3 != null && !str3.isEmpty()) {
                this.mVideoContentType = str3;
            }
        }
        if (this.mVideoContentType.isEmpty() && str3 != null && !str3.isEmpty()) {
            this.mVideoContentType = str3;
        }
        if (str2 != null && !str2.isEmpty() && !str2.equals(this.mVideoTitle)) {
            setTitle(str2);
        }
        if (bool != null && this.mIsLooping != bool.booleanValue()) {
            this.mIsLooping = bool.booleanValue();
            updateLoopToggleUi();
        }
        if (d3 >= 0.0d && d3 <= 3.4028234663852886E38d) {
            float f = (float) d3;
            if (Float.compare(this.mCurrentSpeed, f) != 0) {
                this.mCurrentSpeed = f;
                updatePlaybackSpeedUi();
            }
        }
        if (!Float.isNaN(this.mRequestedSpeed) && Float.compare(this.mRequestedSpeed, (float) d3) == 0) {
            showActionFeedback(this.mActivity.getString(R.string.overlay_speed_x, String.valueOf(this.mRequestedSpeed)));
            this.mRequestedSpeed = Float.NaN;
        }
        LinearLayout linearLayout = this.mTopBar;
        if (linearLayout != null && linearLayout.getVisibility() == 0 && this.mTopBar.getAlpha() > 0.0f) {
            refreshMuteState();
        }
        boolean z5 = this.mLastPlaying;
        boolean z6 = this.mLastEnded;
        int i3 = 0;
        boolean z7 = (this.mBuffering == z3 && this.mPlaybackErrorCode == i2) ? false : true;
        if (mediaTimeMs > 0) {
            mediaTimeMs2 = Math.min(mediaTimeMs2, mediaTimeMs);
        }
        this.mLastPositionMs = mediaTimeMs2;
        this.mLastDurationMs = mediaTimeMs;
        this.mBufferedEndMs = toMediaTimeMs(d6);
        boolean z8 = z && !z2;
        this.mLastPlaying = z8;
        this.mLastEnded = z2;
        this.mBuffering = z3 && z8;
        if (i2 >= 1 && i2 <= 4) {
            i3 = i2;
        }
        this.mPlaybackErrorCode = i3;
        this.mIsLive = z4;
        this.mSeekWindowStartMs = 0L;
        this.mSeekWindowEndMs = 0L;
        if (z4 && d4 >= 0.0d && d5 > d4 && !Double.isInfinite(d5)) {
            this.mSeekWindowStartMs = toMediaTimeMs(d4);
            this.mSeekWindowEndMs = toMediaTimeMs(d5);
        }
        if (!this.mLastPlaying || this.mBuffering || this.mPlaybackErrorCode != 0) {
            removeAutoHide();
        } else if (!z5 || z7) {
            restartAutoHide();
        }
        if ((z5 && !this.mLastPlaying) || ((!z6 && z2) || (z7 && this.mPlaybackErrorCode != 0))) {
            setControlsVisible(true);
        }
        updateBottomMediaControlsUi();
        updatePlaybackStatus();
        updateSubtitleCueForPosition(this.mLastPositionMs);
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        scheduleToolbarViewportUpdateAfterLayout();
        if (this.mCallback == null || this.mReleased) {
            return;
        }
        notifyAspectViewportChanged("size-changed");
        applyPendingPersistedOverlayJsValues("size-changed");
    }

    public void refreshOverlayActions() {
        refreshOverlayActions(true);
    }

    public void release() {
        release(false);
    }

    public void release(boolean z) {
        if (this.mReleased) {
            return;
        }
        this.mReleased = true;
        this.mBottomSeekTracking = false;
        this.mRequestedSpeed = Float.NaN;
        updatePlaybackStatus();
        this.mEqualizerOnReady = null;
        dismissOverlayPopups();
        releaseEqualizers(this.mEqualizers);
        this.mEqualizers.clear();
        clearSubtitleState();
        this.mLockedBackPressedAtMs = 0L;
        this.mProgressUpdaterRunning = false;
        clearToolbarDragState();
        this.mHandler.removeCallbacksAndMessages(null);
        clearToolbarViewportPreDrawListener();
        clearToolbarPositionClampPreDrawListener();
        this.mTopBar.animate().cancel();
        this.mBottomBar.animate().cancel();
        setWindowBrightness(this.mSavedBrightness);
        this.mVisualBoostIndex = 0;
        this.mPendingPersistedAspectIndex = -1;
        this.mPendingPersistedVisualBoostIndex = -1;
        this.mSvgInjected = false;
        this.mProgressDurationSeekbarEnabled = false;
        resetPinchZoom();
        clearProgressDurationSeekbarZoomOverride();
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.evaluateJavascript(z ? "(function(){return window._idmCleanupStyles ? window._idmCleanupStyles(true) : 'n/a'})()" : "(function(){return window._idmCleanupStyles ? window._idmCleanupStyles() : 'n/a'})()", null);
        }
        this.mAspectIndex = 0;
        if (this.mCallback != null) {
            updateUnderlyingFullscreenContentAccessibility();
        }
        this.mCallback = null;
    }

    public void setCallback(Callback callback) {
        this.mCallback = callback;
        if (callback != null) {
            applyPersistedOverlayValues();
            refreshToolbarSettingsFromPreferences();
        } else {
            setHasActiveVideo(false);
        }
        updateUnderlyingFullscreenContentAccessibility();
    }

    public boolean setForwardingContainerTouch(boolean z) {
        boolean z2 = this.mForwardingContainerTouch;
        this.mForwardingContainerTouch = z;
        return z2;
    }

    public void setHasActiveVideo(boolean z) {
        this.mHasActiveVideo = z;
        if (!z) {
            this.mVideoUrl = "";
            this.mVideoContentType = "";
            setTitle(null);
            this.mLastDurationMs = 0L;
            this.mLastPositionMs = 0L;
            this.mLastPlaying = false;
            this.mBottomSeekTracking = false;
            this.mRequestedSpeed = Float.NaN;
            dismissOverlayPopups();
            this.mBuffering = false;
            this.mPlaybackErrorCode = 0;
            this.mLastEnded = false;
            this.mIsLive = false;
            this.mSeekWindowStartMs = 0L;
            this.mSeekWindowEndMs = 0L;
            this.mBufferedEndMs = 0L;
            updatePlaybackStatus();
            removeAutoHide();
            this.mHandler.removeCallbacks(this.mHideGestureRunnable);
            this.mHandler.removeCallbacks(this.mHideCenterTextRunnable);
            this.mGestureIndicator.setVisibility(8);
            this.mSeekPreview.setVisibility(8);
            this.mSeekPreview.setContentDescription(null);
            this.mSeekPreviewText.setContentDescription(null);
            this.mSeekPreviewText.setFocusable(false);
            this.mSeekPreviewText.clearFocus();
            this.mSeekPreviewText.setText("");
            this.mSeekPreviewText.setVisibility(8);
            this.mActionFeedback.setVisibility(8);
            View view = this.mLockButton;
            if (view != null) {
                view.setVisibility(8);
            }
        } else if (this.mCallback != null) {
            updateUnderlyingFullscreenContentAccessibility();
            if (!this.mLocked && this.mControlsVisible) {
                restartAutoHide();
            }
        }
        updateVideoDependentUi();
    }

    public void setTitle(String str) {
        if (str == null) {
            str = "";
        }
        this.mVideoTitle = str;
        TextView textView = this.mTitleText;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public boolean wasFullscreenBeforePip() {
        return this.mWasFullscreen;
    }
}
