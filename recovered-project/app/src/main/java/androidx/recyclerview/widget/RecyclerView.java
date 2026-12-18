package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.customview.view.AbsSavedState;
import androidx.fragment.app.FragmentTransaction;
import i.ao1;
import i.b32;
import i.bd3;
import i.c32;
import i.c63;
import i.df2;
import i.e32;
import i.f32;
import i.ff2;
import i.fq;
import i.i32;
import i.i63;
import i.j32;
import i.ji;
import i.jk;
import i.k32;
import i.l31;
import i.l32;
import i.lt2;
import i.mr;
import i.mw;
import i.n32;
import i.o32;
import i.p3;
import i.p63;
import i.pe2;
import i.q63;
import i.qk0;
import i.r32;
import i.r63;
import i.rw1;
import i.s02;
import i.s32;
import i.t32;
import i.ti0;
import i.u53;
import i.v32;
import i.vk0;
import i.vs1;
import i.w22;
import i.x60;
import i.xo1;
import i.y60;
import i.yo1;
import i.z53;
import i.zw1;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements xo1 {
    static final int DEFAULT_ORIENTATION = 1;
    static final boolean DISPATCH_TEMP_DETACH = false;
    private static final float FLING_DESTRETCH_FACTOR = 4.0f;
    static final long FOREVER_NS = Long.MAX_VALUE;
    public static final int HORIZONTAL = 0;
    private static final float INFLEXION = 0.35f;
    private static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    private static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    static final String LOW_RES_ROTARY_ENCODER_FEATURE = "android.hardware.rotaryencoder.lowres";
    static final int MAX_SCROLL_DURATION = 2000;
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    private static final float SCROLL_FRICTION = 0.015f;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    private static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
    static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    static boolean sDebugAssertionsEnabled;
    static final s32 sDefaultEdgeEffectFactory;
    static final Interpolator sQuinticInterpolator;
    static boolean sVerboseLoggingEnabled;
    v32 mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    m mAdapter;
    a mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private b32 mChildDrawingOrderCallback;
    b mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    x60 mDifferentialMotionFlingController;
    private final y60 mDifferentialMotionFlingTarget;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private c32 mEdgeEffectFactory;
    boolean mEnableFastScroller;
    boolean mFirstLayoutComplete;
    d mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private k32 mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    n mItemAnimator;
    private e32 mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<o> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastAutoMeasureNonExactMeasuredHeight;
    private int mLastAutoMeasureNonExactMeasuredWidth;
    private boolean mLastAutoMeasureSkippedDueToExact;
    private int mLastTouchX;
    private int mLastTouchY;
    r mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    boolean mLowResRotaryEncoderFeature;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final t mObserver;
    private List<i32> mOnChildAttachStateListeners;
    private j32 mOnFlingListener;
    private final ArrayList<k32> mOnItemTouchListeners;
    final List<y> mPendingAccessibilityImportanceChange;
    SavedState mPendingSavedState;
    private final float mPhysicalCoef;
    boolean mPostedAnimatorRunner;
    c mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final s mRecycler;
    o32 mRecyclerListener;
    final List<o32> mRecyclerListeners;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    float mScaledHorizontalScrollFactor;
    float mScaledVerticalScrollFactor;
    private l32 mScrollListener;
    private List<l32> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private yo1 mScrollingChildHelper;
    final r32 mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final x mViewFlinger;
    private final q63 mViewInfoProcessCallback;
    final r63 mViewInfoStore;
    private static final int[] NESTED_SCROLLING_ATTRS = {R.attr.nestedScrollingEnabled};
    private static final float DECELERATION_RATE = 2.3582017f;
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = true;
    static final boolean ALLOW_THREAD_GAP_WORK = true;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        final Rect mDecorInsets;
        boolean mInsetsDirty;
        boolean mPendingInvalidate;
        y mViewHolder;

        public LayoutParams(int i2, int i3) {
            super(i2, i3);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public int getAbsoluteAdapterPosition() {
            return this.mViewHolder.getAbsoluteAdapterPosition();
        }

        public int getBindingAdapterPosition() {
            return this.mViewHolder.getBindingAdapterPosition();
        }

        public int getViewAdapterPosition() {
            return this.mViewHolder.getBindingAdapterPosition();
        }

        public int getViewLayoutPosition() {
            return this.mViewHolder.getLayoutPosition();
        }

        public int getViewPosition() {
            return this.mViewHolder.getPosition();
        }

        public boolean isItemChanged() {
            return this.mViewHolder.isUpdated();
        }

        public boolean isItemRemoved() {
            return this.mViewHolder.isRemoved();
        }

        public boolean isViewInvalid() {
            return this.mViewHolder.isInvalid();
        }

        public boolean viewNeedsUpdate() {
            return this.mViewHolder.needsUpdate();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۦۖۘ */
        public Parcelable f1420;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1420 = parcel.readParcelable(classLoader == null ? r.class.getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeParcelable(this.f1420, 0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [i.s32, java.lang.Object] */
    static {
        Class cls = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, cls, cls};
        sQuinticInterpolator = new l31(2);
        sDefaultEdgeEffectFactory = new Object();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.turbr00t.idm.R.attr.recyclerViewStyle);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:25)(9:59|(1:61)|27|28|(1:30)(1:46)|31|32|33|34)|27|28|(0)(0)|31|32|33|34) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0295, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0297, code lost:
    
        r11 = r5.getConstructor(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x029b, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x02a9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x02aa, code lost:
    
        r0.initCause(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x02ca, code lost:
    
        throw new java.lang.IllegalStateException(r18.getPositionDescription() + ": Error creating LayoutManager " + r3, r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0265 A[Catch: ClassCastException -> 0x02cb, IllegalAccessException -> 0x02d6, InstantiationException | InvocationTargetException -> 0x02e1, ClassNotFoundException -> 0x02ec, TryCatch #4 {InstantiationException | InvocationTargetException -> 0x02e1, blocks: (B:28:0x025f, B:30:0x0265, B:31:0x0272, B:33:0x027c, B:33:0x027c, B:34:0x029c, B:34:0x029c, B:39:0x0297, B:39:0x0297, B:43:0x02aa, B:43:0x02aa, B:44:0x02ca, B:44:0x02ca, B:46:0x026e), top: B:27:0x025f }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x026e A[Catch: ClassCastException -> 0x02cb, IllegalAccessException -> 0x02d6, InstantiationException | InvocationTargetException -> 0x02e1, ClassNotFoundException -> 0x02ec, TryCatch #4 {InstantiationException | InvocationTargetException -> 0x02e1, blocks: (B:28:0x025f, B:30:0x0265, B:31:0x0272, B:33:0x027c, B:33:0x027c, B:34:0x029c, B:34:0x029c, B:39:0x0297, B:39:0x0297, B:43:0x02aa, B:43:0x02aa, B:44:0x02ca, B:44:0x02ca, B:46:0x026e), top: B:27:0x025f }] */
    /* JADX WARN: Type inference failed for: r0v11, types: [i.ff2, i.z10, androidx.recyclerview.widget.n] */
    /* JADX WARN: Type inference failed for: r3v16, types: [i.r32, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        StringBuilder sb;
        this.mObserver = new t(this);
        this.mRecycler = new s(this);
        this.mViewInfoStore = new r63();
        this.mUpdateChildViewsRunnable = new k(this, 0);
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mRecyclerListeners = new ArrayList();
        this.mItemDecorations = new ArrayList<>();
        this.mOnItemTouchListeners = new ArrayList<>();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = sDefaultEdgeEffectFactory;
        ?? ff2Var = new ff2();
        ff2Var.f17082 = new ArrayList();
        ff2Var.f17081 = new ArrayList();
        ff2Var.f17083 = new ArrayList();
        ff2Var.f17076 = new ArrayList();
        ff2Var.f17074 = new ArrayList();
        ff2Var.f17075 = new ArrayList();
        ff2Var.f17079 = new ArrayList();
        ff2Var.f17080 = new ArrayList();
        ff2Var.f17077 = new ArrayList();
        ff2Var.f17078 = new ArrayList();
        ff2Var.f17073 = new ArrayList();
        this.mItemAnimator = ff2Var;
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new x(this);
        this.mPrefetchRegistry = ALLOW_THREAD_GAP_WORK ? new Object() : null;
        ?? obj = new Object();
        obj.f12704 = -1;
        obj.f12703 = 0;
        obj.f12705 = 0;
        obj.f12698 = 1;
        obj.f12696 = 0;
        obj.f12697 = false;
        obj.f12701 = false;
        obj.f12702 = false;
        obj.f12699 = false;
        obj.f12700 = false;
        obj.f12694 = false;
        this.mState = obj;
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new w22(this);
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new k(this, 1);
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mViewInfoProcessCallback = new w22(this);
        l lVar = new l(this);
        this.mDifferentialMotionFlingTarget = lVar;
        this.mDifferentialMotionFlingController = new x60(getContext(), lVar);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = pe2.m8192(viewConfiguration);
        this.mScaledVerticalScrollFactor = pe2.m8196(viewConfiguration);
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mPhysicalCoef = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.mItemAnimator.setListener(this.mItemAnimatorListener);
        initAdapterManager();
        this.mChildHelper = new b(new w22(this));
        u53 u53Var = i63.f7043;
        if (c63.m3930(this) == 0) {
            c63.m3929(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new v32(this));
        int[] iArr = s02.f13259;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i2, 0);
        i63.m6026(this, context, iArr, attributeSet, obtainStyledAttributes, i2);
        String string = obtainStyledAttributes.getString(8);
        if (obtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.mClipToPadding = obtainStyledAttributes.getBoolean(1, true);
        boolean z = obtainStyledAttributes.getBoolean(3, false);
        this.mEnableFastScroller = z;
        if (z) {
            initFastScroller((StateListDrawable) obtainStyledAttributes.getDrawable(6), obtainStyledAttributes.getDrawable(7), (StateListDrawable) obtainStyledAttributes.getDrawable(4), obtainStyledAttributes.getDrawable(5));
        }
        obtainStyledAttributes.recycle();
        this.mLowResRotaryEncoderFeature = context.getPackageManager().hasSystemFeature(LOW_RES_ROTARY_ENCODER_FEATURE);
        if (string != null) {
            String trim = string.trim();
            if (!trim.isEmpty()) {
                try {
                    try {
                        if (trim.charAt(0) == '.') {
                            sb = new StringBuilder();
                            sb.append(context.getPackageName());
                        } else {
                            if (!trim.contains(".")) {
                                sb = new StringBuilder();
                                sb.append(RecyclerView.class.getPackage().getName());
                                sb.append('.');
                            }
                            Class<? extends U> asSubclass = Class.forName(trim, false, !isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(r.class);
                            Constructor constructor = asSubclass.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                            Object[] objArr = {context, attributeSet, Integer.valueOf(i2), 0};
                            constructor.setAccessible(true);
                            setLayoutManager((r) constructor.newInstance(objArr));
                        }
                        Class<? extends U> asSubclass2 = Class.forName(trim, false, !isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(r.class);
                        Constructor constructor2 = asSubclass2.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                        Object[] objArr2 = {context, attributeSet, Integer.valueOf(i2), 0};
                        constructor2.setAccessible(true);
                        setLayoutManager((r) constructor2.newInstance(objArr2));
                    } catch (InstantiationException | InvocationTargetException e) {
                        ao1.m3530(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", trim, e);
                        throw null;
                    }
                } catch (ClassCastException e2) {
                    ao1.m3530(attributeSet.getPositionDescription(), ": Class is not a LayoutManager ", trim, e2);
                    throw null;
                } catch (ClassNotFoundException e3) {
                    ao1.m3530(attributeSet.getPositionDescription(), ": Unable to find LayoutManager ", trim, e3);
                    throw null;
                } catch (IllegalAccessException e4) {
                    ao1.m3530(attributeSet.getPositionDescription(), ": Cannot access non-public constructor ", trim, e4);
                    throw null;
                }
                sb.append(trim);
                trim = sb.toString();
            }
        }
        int[] iArr2 = NESTED_SCROLLING_ATTRS;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i2, 0);
        i63.m6026(this, context, iArr2, attributeSet, obtainStyledAttributes2, i2);
        boolean z2 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z2);
        setTag(com.turbr00t.idm.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    public static void clearNestedRecyclerViewIfNotNested(y yVar) {
        WeakReference<RecyclerView> weakReference = yVar.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == yVar.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            yVar.mNestedRecyclerView = null;
        }
    }

    public static RecyclerView findNestedRecyclerView(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView findNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i2));
            if (findNestedRecyclerView != null) {
                return findNestedRecyclerView;
            }
        }
        return null;
    }

    public static y getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).mViewHolder;
    }

    public static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.mDecorInsets;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
    }

    private yo1 getScrollingChildHelper() {
        yo1 yo1Var = this.mScrollingChildHelper;
        if (yo1Var != null) {
            return yo1Var;
        }
        yo1 yo1Var2 = new yo1(this);
        this.mScrollingChildHelper = yo1Var2;
        return yo1Var2;
    }

    public static void setDebugAssertionsEnabled(boolean z) {
        sDebugAssertionsEnabled = z;
    }

    public static void setVerboseLoggingEnabled(boolean z) {
        sVerboseLoggingEnabled = z;
    }

    /* renamed from: ۦۖۨ */
    public static int m2415(int i2, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i3) {
        if (i2 > 0 && edgeEffect != null && bd3.O(edgeEffect) != 0.0f) {
            int round = Math.round(bd3.m3778(edgeEffect, ((-i2) * FLING_DESTRETCH_FACTOR) / i3, 0.5f) * ((-i3) / FLING_DESTRETCH_FACTOR));
            if (round != i2) {
                edgeEffect.finish();
            }
            return i2 - round;
        }
        if (i2 >= 0 || edgeEffect2 == null || bd3.O(edgeEffect2) == 0.0f) {
            return i2;
        }
        float f = i3;
        int round2 = Math.round(bd3.m3778(edgeEffect2, (i2 * FLING_DESTRETCH_FACTOR) / f, 0.5f) * (f / FLING_DESTRETCH_FACTOR));
        if (round2 != i2) {
            edgeEffect2.finish();
        }
        return i2 - round2;
    }

    public void absorbGlows(int i2, int i3) {
        if (i2 < 0) {
            ensureLeftGlow();
            if (this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            ensureRightGlow();
            if (this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(i2);
            }
        }
        if (i3 < 0) {
            ensureTopGlow();
            if (this.mTopGlow.isFinished()) {
                this.mTopGlow.onAbsorb(-i3);
            }
        } else if (i3 > 0) {
            ensureBottomGlow();
            if (this.mBottomGlow.isFinished()) {
                this.mBottomGlow.onAbsorb(i3);
            }
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        r rVar = this.mLayout;
        if (rVar == null || !rVar.onAddFocusables(this, arrayList, i2, i3)) {
            super.addFocusables(arrayList, i2, i3);
        }
    }

    public void addItemDecoration(o oVar) {
        addItemDecoration(oVar, -1);
    }

    public void addItemDecoration(o oVar, int i2) {
        r rVar = this.mLayout;
        if (rVar != null) {
            rVar.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        ArrayList<o> arrayList = this.mItemDecorations;
        if (i2 < 0) {
            arrayList.add(oVar);
        } else {
            arrayList.add(i2, oVar);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void addOnChildAttachStateChangeListener(i32 i32Var) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(i32Var);
    }

    public void addOnItemTouchListener(k32 k32Var) {
        this.mOnItemTouchListeners.add(k32Var);
    }

    public void addOnScrollListener(l32 l32Var) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(l32Var);
    }

    public void addRecyclerListener(o32 o32Var) {
        lt2.m6872(o32Var != null, "'listener' arg cannot be null.");
        this.mRecyclerListeners.add(o32Var);
    }

    public void animateAppearance(y yVar, f32 f32Var, f32 f32Var2) {
        yVar.setIsRecyclable(false);
        if (this.mItemAnimator.animateAppearance(yVar, f32Var, f32Var2)) {
            postAnimationRunner();
        }
    }

    public void animateDisappearance(y yVar, f32 f32Var, f32 f32Var2) {
        m2430(yVar);
        yVar.setIsRecyclable(false);
        if (this.mItemAnimator.animateDisappearance(yVar, f32Var, f32Var2)) {
            postAnimationRunner();
        }
    }

    public void assertInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            return;
        }
        jk.m6318(vs1.m9736(this, str == null ? new StringBuilder("Cannot call this method unless RecyclerView is computing a layout or scrolling") : zw1.m10436(str)));
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (!isComputingLayout()) {
            if (this.mDispatchScrollCounter > 0) {
                new IllegalStateException(vs1.m9736(this, new StringBuilder("")));
            }
        } else if (str == null) {
            jk.m6318(vs1.m9736(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        } else {
            jk.m6318(str);
        }
    }

    public boolean canReuseUpdatedViewHolder(y yVar) {
        n nVar = this.mItemAnimator;
        return nVar == null || nVar.canReuseUpdatedViewHolder(yVar, yVar.getUnmodifiedPayloads());
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && this.mLayout.checkLayoutParams((LayoutParams) layoutParams);
    }

    public void clearOldPositions() {
        int m2481 = this.mChildHelper.m2481();
        for (int i2 = 0; i2 < m2481; i2++) {
            y childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m2480(i2));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
        s sVar = this.mRecycler;
        ArrayList arrayList = sVar.f1514;
        ArrayList arrayList2 = sVar.f1515;
        int size = arrayList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((y) arrayList2.get(i3)).clearOldPosition();
        }
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((y) arrayList.get(i4)).clearOldPosition();
        }
        ArrayList arrayList3 = sVar.f1513;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((y) sVar.f1513.get(i5)).clearOldPosition();
            }
        }
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<i32> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void clearOnScrollListeners() {
        List<l32> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        r rVar = this.mLayout;
        if (rVar == null || !rVar.canScrollHorizontally()) {
            return 0;
        }
        return this.mLayout.computeHorizontalScrollExtent(this.mState);
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        r rVar = this.mLayout;
        if (rVar == null || !rVar.canScrollHorizontally()) {
            return 0;
        }
        return this.mLayout.computeHorizontalScrollOffset(this.mState);
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        r rVar = this.mLayout;
        if (rVar == null || !rVar.canScrollHorizontally()) {
            return 0;
        }
        return this.mLayout.computeHorizontalScrollRange(this.mState);
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        r rVar = this.mLayout;
        if (rVar == null || !rVar.canScrollVertically()) {
            return 0;
        }
        return this.mLayout.computeVerticalScrollExtent(this.mState);
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        r rVar = this.mLayout;
        if (rVar == null || !rVar.canScrollVertically()) {
            return 0;
        }
        return this.mLayout.computeVerticalScrollOffset(this.mState);
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        r rVar = this.mLayout;
        if (rVar == null || !rVar.canScrollVertically()) {
            return 0;
        }
        return this.mLayout.computeVerticalScrollRange(this.mState);
    }

    public void considerReleasingGlowsOnScroll(int i2, int i3) {
        boolean z;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            z = false;
        } else {
            this.mLeftGlow.onRelease();
            z = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.mRightGlow.onRelease();
            z |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.mTopGlow.onRelease();
            z |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.mBottomGlow.onRelease();
            z |= this.mBottomGlow.isFinished();
        }
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    public int consumeFlingInHorizontalStretch(int i2) {
        return m2415(i2, this.mLeftGlow, this.mRightGlow, getWidth());
    }

    public int consumeFlingInVerticalStretch(int i2) {
        return m2415(i2, this.mTopGlow, this.mBottomGlow, getHeight());
    }

    public void consumePendingUpdateOperations() {
        if (this.mFirstLayoutComplete && !this.mDataSetHasChangedAfterLayout) {
            if (!this.mAdapterHelper.m2464()) {
                return;
            }
            a aVar = this.mAdapterHelper;
            int i2 = aVar.f1458;
            if ((i2 & 4) != 0 && (i2 & 11) == 0) {
                Trace.beginSection(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
                startInterceptRequestLayout();
                onEnterLayoutOrScroll();
                this.mAdapterHelper.m2463();
                if (!this.mLayoutWasDefered) {
                    int m2475 = this.mChildHelper.m2475();
                    int i3 = 0;
                    while (true) {
                        if (i3 < m2475) {
                            y childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m2477(i3));
                            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.isUpdated()) {
                                dispatchLayout();
                                break;
                            }
                            i3++;
                        } else {
                            this.mAdapterHelper.m2466();
                            break;
                        }
                    }
                }
                stopInterceptRequestLayout(true);
                onExitLayoutOrScroll();
                Trace.endSection();
            }
            if (!aVar.m2464()) {
                return;
            }
        }
        Trace.beginSection(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
        dispatchLayout();
        Trace.endSection();
    }

    public void defaultOnMeasure(int i2, int i3) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        u53 u53Var = i63.f7043;
        setMeasuredDimension(r.chooseSize(i2, paddingRight, getMinimumWidth()), r.chooseSize(i3, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public void dispatchChildAttached(View view) {
        y childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        m mVar = this.mAdapter;
        if (mVar != null && childViewHolderInt != null) {
            mVar.onViewAttachedToWindow(childViewHolderInt);
        }
        List<i32> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).mo5983(view);
            }
        }
    }

    public void dispatchChildDetached(View view) {
        y childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        m mVar = this.mAdapter;
        if (mVar != null && childViewHolderInt != null) {
            mVar.onViewDetachedFromWindow(childViewHolderInt);
        }
        List<i32> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).mo5984(view);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        r layoutManager = getLayoutManager();
        int i2 = 0;
        if (layoutManager != null) {
            if (layoutManager.canScrollVertically()) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 92 || keyCode == 93) {
                    int measuredHeight = getMeasuredHeight();
                    if (keyCode == 93) {
                        smoothScrollBy(0, measuredHeight, null, Integer.MIN_VALUE);
                        return true;
                    }
                    smoothScrollBy(0, -measuredHeight, null, Integer.MIN_VALUE);
                    return true;
                }
                if (keyCode == 122 || keyCode == 123) {
                    boolean isLayoutReversed = layoutManager.isLayoutReversed();
                    i2 = keyCode != 122 ? getAdapter().getItemCount() : getAdapter().getItemCount();
                }
            } else if (layoutManager.canScrollHorizontally()) {
                int keyCode2 = keyEvent.getKeyCode();
                if (keyCode2 == 92 || keyCode2 == 93) {
                    int measuredWidth = getMeasuredWidth();
                    if (keyCode2 == 93) {
                        smoothScrollBy(measuredWidth, 0, null, Integer.MIN_VALUE);
                        return true;
                    }
                    smoothScrollBy(-measuredWidth, 0, null, Integer.MIN_VALUE);
                    return true;
                }
                if (keyCode2 == 122 || keyCode2 == 123) {
                    boolean isLayoutReversed2 = layoutManager.isLayoutReversed();
                    if (keyCode2 != 122) {
                    }
                }
            }
            smoothScrollToPosition(i2);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x02ca, code lost:
    
        if (r14.mChildHelper.f1469.contains(getFocusedChild()) != false) goto L347;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dispatchLayout() {
        r32 r32Var;
        View view;
        ArrayList arrayList;
        r rVar;
        int i2;
        int[] iArr;
        y findViewHolderForItemId;
        View findViewById;
        if (this.mAdapter == null || this.mLayout == null) {
            return;
        }
        this.mState.f12699 = false;
        boolean z = this.mLastAutoMeasureSkippedDueToExact && !(this.mLastAutoMeasureNonExactMeasuredWidth == getWidth() && this.mLastAutoMeasureNonExactMeasuredHeight == getHeight());
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mLastAutoMeasureSkippedDueToExact = false;
        if (this.mState.f12698 == 1) {
            m2431();
        } else {
            a aVar = this.mAdapterHelper;
            if ((aVar.f1462.isEmpty() || aVar.f1460.isEmpty()) && !z && this.mLayout.getWidth() == getWidth() && this.mLayout.getHeight() == getHeight()) {
                this.mLayout.setExactMeasureSpecsFrom(this);
                this.mState.m8760(4);
                startInterceptRequestLayout();
                onEnterLayoutOrScroll();
                r32Var = this.mState;
                r32Var.f12698 = 1;
                view = null;
                if (r32Var.f12700) {
                    for (int m2475 = this.mChildHelper.m2475() - 1; m2475 >= 0; m2475--) {
                        y childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m2477(m2475));
                        if (!childViewHolderInt.shouldIgnore()) {
                            long changedHolderKey = getChangedHolderKey(childViewHolderInt);
                            f32 recordPostLayoutInformation = this.mItemAnimator.recordPostLayoutInformation(this.mState, childViewHolderInt);
                            y yVar = (y) this.mViewInfoStore.f12772.m8798(changedHolderKey);
                            if (yVar != null && !yVar.shouldIgnore()) {
                                p63 p63Var = (p63) this.mViewInfoStore.f12773.get(yVar);
                                boolean z2 = (p63Var == null || (p63Var.f11541 & 1) == 0) ? false : true;
                                p63 p63Var2 = (p63) this.mViewInfoStore.f12773.get(childViewHolderInt);
                                boolean z3 = (p63Var2 == null || (p63Var2.f11541 & 1) == 0) ? false : true;
                                if (!z2 || yVar != childViewHolderInt) {
                                    f32 m8765 = this.mViewInfoStore.m8765(yVar, 4);
                                    this.mViewInfoStore.m8766(childViewHolderInt, recordPostLayoutInformation);
                                    f32 m87652 = this.mViewInfoStore.m8765(childViewHolderInt, 8);
                                    if (m8765 == null) {
                                        int m24752 = this.mChildHelper.m2475();
                                        for (int i3 = 0; i3 < m24752; i3++) {
                                            y childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.m2477(i3));
                                            if (childViewHolderInt2 != childViewHolderInt && getChangedHolderKey(childViewHolderInt2) == changedHolderKey) {
                                                m mVar = this.mAdapter;
                                                StringBuilder sb = (mVar == null || !mVar.hasStableIds()) ? new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:") : new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                                sb.append(childViewHolderInt2);
                                                sb.append(" \n View Holder 2:");
                                                sb.append(childViewHolderInt);
                                                jk.m6318(vs1.m9736(this, sb));
                                                return;
                                            }
                                        }
                                        yVar.toString();
                                        childViewHolderInt.toString();
                                        exceptionLabel();
                                    } else {
                                        yVar.setIsRecyclable(false);
                                        if (z2) {
                                            m2430(yVar);
                                        }
                                        if (yVar != childViewHolderInt) {
                                            if (z3) {
                                                m2430(childViewHolderInt);
                                            }
                                            yVar.mShadowedHolder = childViewHolderInt;
                                            m2430(yVar);
                                            this.mRecycler.m2534(yVar);
                                            childViewHolderInt.setIsRecyclable(false);
                                            childViewHolderInt.mShadowingHolder = yVar;
                                        }
                                        if (this.mItemAnimator.animateChange(yVar, childViewHolderInt, m8765, m87652)) {
                                            postAnimationRunner();
                                        }
                                    }
                                }
                            }
                            this.mViewInfoStore.m8766(childViewHolderInt, recordPostLayoutInformation);
                        }
                    }
                    r63 r63Var = this.mViewInfoStore;
                    q63 q63Var = this.mViewInfoProcessCallback;
                    df2 df2Var = r63Var.f12773;
                    for (int i4 = df2Var.f4431 - 1; i4 >= 0; i4--) {
                        y yVar2 = (y) df2Var.m4823(i4);
                        p63 p63Var3 = (p63) df2Var.m4826(i4);
                        int i5 = p63Var3.f11541;
                        if ((i5 & 3) != 3) {
                            if ((i5 & 1) != 0) {
                                f32 f32Var = p63Var3.f11540;
                                if (f32Var != null) {
                                    f32 f32Var2 = p63Var3.f11542;
                                    RecyclerView recyclerView = ((w22) q63Var).f15532;
                                    recyclerView.mRecycler.m2534(yVar2);
                                    recyclerView.animateDisappearance(yVar2, f32Var, f32Var2);
                                }
                            } else {
                                if ((i5 & 14) != 14) {
                                    if ((i5 & 12) == 12) {
                                        f32 f32Var3 = p63Var3.f11540;
                                        f32 f32Var4 = p63Var3.f11542;
                                        w22 w22Var = (w22) q63Var;
                                        w22Var.getClass();
                                        yVar2.setIsRecyclable(false);
                                        RecyclerView recyclerView2 = w22Var.f15532;
                                        boolean z4 = recyclerView2.mDataSetHasChangedAfterLayout;
                                        n nVar = recyclerView2.mItemAnimator;
                                        if (z4) {
                                            if (!nVar.animateChange(yVar2, yVar2, f32Var3, f32Var4)) {
                                            }
                                            recyclerView2.postAnimationRunner();
                                        } else {
                                            if (!nVar.animatePersistence(yVar2, f32Var3, f32Var4)) {
                                            }
                                            recyclerView2.postAnimationRunner();
                                        }
                                    } else if ((i5 & 4) != 0) {
                                        f32 f32Var5 = p63Var3.f11540;
                                        RecyclerView recyclerView3 = ((w22) q63Var).f15532;
                                        recyclerView3.mRecycler.m2534(yVar2);
                                        recyclerView3.animateDisappearance(yVar2, f32Var5, null);
                                    } else if ((i5 & 8) == 0) {
                                    }
                                }
                                ((w22) q63Var).f15532.animateAppearance(yVar2, p63Var3.f11540, p63Var3.f11542);
                            }
                            p63Var3.f11541 = 0;
                            p63Var3.f11540 = null;
                            p63Var3.f11542 = null;
                            p63.f11539.mo9197(p63Var3);
                        }
                        RecyclerView recyclerView4 = ((w22) q63Var).f15532;
                        recyclerView4.mLayout.removeAndRecycleView(yVar2.itemView, recyclerView4.mRecycler);
                        p63Var3.f11541 = 0;
                        p63Var3.f11540 = null;
                        p63Var3.f11542 = null;
                        p63.f11539.mo9197(p63Var3);
                    }
                }
                this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
                r32 r32Var2 = this.mState;
                r32Var2.f12703 = r32Var2.f12696;
                this.mDataSetHasChangedAfterLayout = false;
                this.mDispatchItemsChangedEvent = false;
                r32Var2.f12700 = false;
                r32Var2.f12694 = false;
                this.mLayout.mRequestedSimpleAnimations = false;
                arrayList = this.mRecycler.f1513;
                if (arrayList != null) {
                    arrayList.clear();
                }
                rVar = this.mLayout;
                if (rVar.mPrefetchMaxObservedInInitialPrefetch) {
                    rVar.mPrefetchMaxCountObserved = 0;
                    rVar.mPrefetchMaxObservedInInitialPrefetch = false;
                    this.mRecycler.m2533();
                }
                this.mLayout.onLayoutCompleted(this.mState);
                onExitLayoutOrScroll();
                stopInterceptRequestLayout(false);
                r63 r63Var2 = this.mViewInfoStore;
                r63Var2.f12773.clear();
                r63Var2.f12772.m8802();
                int[] iArr2 = this.mMinMaxLayoutPositions;
                i2 = iArr2[0];
                int i6 = iArr2[1];
                m2424(iArr2);
                iArr = this.mMinMaxLayoutPositions;
                if (iArr[0] == i2 || iArr[1] != i6) {
                    dispatchOnScrolled(0, 0);
                }
                if (this.mPreserveFocusAfterLayout && this.mAdapter != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
                    if (!isFocused()) {
                    }
                    findViewHolderForItemId = (this.mState.f12692 == -1 && this.mAdapter.hasStableIds()) ? findViewHolderForItemId(this.mState.f12692) : null;
                    if (findViewHolderForItemId != null) {
                        if (!this.mChildHelper.f1469.contains(findViewHolderForItemId.itemView) && findViewHolderForItemId.itemView.hasFocusable()) {
                            view = findViewHolderForItemId.itemView;
                            if (view != null) {
                                int i7 = this.mState.f12693;
                                if (i7 != -1 && (findViewById = view.findViewById(i7)) != null && findViewById.isFocusable()) {
                                    view = findViewById;
                                }
                                view.requestFocus();
                            }
                        }
                    }
                    if (this.mChildHelper.m2475() > 0) {
                        r32 r32Var3 = this.mState;
                        int i8 = r32Var3.f12695;
                        int i9 = i8 != -1 ? i8 : 0;
                        int m8759 = r32Var3.m8759();
                        for (int i10 = i9; i10 < m8759; i10++) {
                            y findViewHolderForAdapterPosition = findViewHolderForAdapterPosition(i10);
                            if (findViewHolderForAdapterPosition == null) {
                                break;
                            }
                            if (findViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                view = findViewHolderForAdapterPosition.itemView;
                                break;
                            }
                        }
                        int min = Math.min(m8759, i9) - 1;
                        while (true) {
                            if (min < 0) {
                                break;
                            }
                            y findViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(min);
                            if (findViewHolderForAdapterPosition2 == null) {
                                break;
                            }
                            if (findViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                view = findViewHolderForAdapterPosition2.itemView;
                                break;
                            }
                            min--;
                        }
                    }
                    if (view != null) {
                    }
                }
                r32 r32Var4 = this.mState;
                r32Var4.f12692 = -1L;
                r32Var4.f12695 = -1;
                r32Var4.f12693 = -1;
            }
        }
        this.mLayout.setExactMeasureSpecsFrom(this);
        m2425();
        this.mState.m8760(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        r32Var = this.mState;
        r32Var.f12698 = 1;
        view = null;
        if (r32Var.f12700) {
        }
        this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        r32 r32Var22 = this.mState;
        r32Var22.f12703 = r32Var22.f12696;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        r32Var22.f12700 = false;
        r32Var22.f12694 = false;
        this.mLayout.mRequestedSimpleAnimations = false;
        arrayList = this.mRecycler.f1513;
        if (arrayList != null) {
        }
        rVar = this.mLayout;
        if (rVar.mPrefetchMaxObservedInInitialPrefetch) {
        }
        this.mLayout.onLayoutCompleted(this.mState);
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        r63 r63Var22 = this.mViewInfoStore;
        r63Var22.f12773.clear();
        r63Var22.f12772.m8802();
        int[] iArr22 = this.mMinMaxLayoutPositions;
        i2 = iArr22[0];
        int i62 = iArr22[1];
        m2424(iArr22);
        iArr = this.mMinMaxLayoutPositions;
        if (iArr[0] == i2) {
        }
        dispatchOnScrolled(0, 0);
        if (this.mPreserveFocusAfterLayout) {
            if (!isFocused()) {
            }
            if (this.mState.f12692 == -1) {
            }
            if (findViewHolderForItemId != null) {
            }
            if (this.mChildHelper.m2475() > 0) {
            }
            if (view != null) {
            }
        }
        r32 r32Var42 = this.mState;
        r32Var42.f12692 = -1L;
        r32Var42.f12695 = -1;
        r32Var42.f12693 = -1;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().m10170(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().m10169(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m10171(i2, i3, iArr, iArr2, 0);
    }

    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().m10171(i2, i3, iArr, iArr2, i4);
    }

    public final void dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        getScrollingChildHelper().m10166(i2, i3, i4, i5, iArr, i6, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().m10166(i2, i3, i4, i5, iArr, 0, null);
    }

    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr, int i6) {
        return getScrollingChildHelper().m10166(i2, i3, i4, i5, iArr, i6, null);
    }

    public void dispatchOnScrollStateChanged(int i2) {
        r rVar = this.mLayout;
        if (rVar != null) {
            rVar.onScrollStateChanged(i2);
        }
        onScrollStateChanged(i2);
        l32 l32Var = this.mScrollListener;
        if (l32Var != null) {
            l32Var.onScrollStateChanged(this, i2);
        }
        List<l32> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrollStateChanged(this, i2);
            }
        }
    }

    public void dispatchOnScrolled(int i2, int i3) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i2, scrollY - i3);
        onScrolled(i2, i3);
        l32 l32Var = this.mScrollListener;
        if (l32Var != null) {
            l32Var.onScrolled(this, i2, i3);
        }
        List<l32> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrolled(this, i2, i3);
            }
        }
        this.mDispatchScrollCounter--;
    }

    public void dispatchPendingImportantForAccessibilityChanges() {
        int i2;
        int size = this.mPendingAccessibilityImportanceChange.size() - 1;
        while (true) {
            List<y> list = this.mPendingAccessibilityImportanceChange;
            if (size < 0) {
                list.clear();
                return;
            }
            y yVar = list.get(size);
            if (yVar.itemView.getParent() == this && !yVar.shouldIgnore() && (i2 = yVar.mPendingAccessibilityState) != -1) {
                yVar.itemView.setImportantForAccessibility(i2);
                yVar.mPendingAccessibilityState = -1;
            }
            size--;
        }
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        super.draw(canvas);
        int size = this.mItemDecorations.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            this.mItemDecorations.get(i2).onDrawOver(canvas, this, this.mState);
        }
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.mClipToPadding ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.mLeftGlow;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.mClipToPadding) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.mTopGlow;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.mRightGlow;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.mClipToPadding ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.mRightGlow;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.mBottomGlow;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.mClipToPadding) {
                f = getPaddingRight() + (-getWidth());
                f2 = getPaddingBottom() + (-getHeight());
            } else {
                f = -getWidth();
                f2 = -getHeight();
            }
            canvas.translate(f, f2);
            EdgeEffect edgeEffect8 = this.mBottomGlow;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(save4);
        }
        if ((z || this.mItemAnimator == null || this.mItemDecorations.size() <= 0 || !this.mItemAnimator.isRunning()) ? z : true) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public void ensureBottomGlow() {
        if (this.mBottomGlow == null) {
            ((s32) this.mEdgeEffectFactory).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.mBottomGlow = edgeEffect;
            if (this.mClipToPadding) {
                edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public void ensureLeftGlow() {
        if (this.mLeftGlow == null) {
            ((s32) this.mEdgeEffectFactory).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.mLeftGlow = edgeEffect;
            if (this.mClipToPadding) {
                edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    public void ensureRightGlow() {
        if (this.mRightGlow == null) {
            ((s32) this.mEdgeEffectFactory).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.mRightGlow = edgeEffect;
            if (this.mClipToPadding) {
                edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    public void ensureTopGlow() {
        if (this.mTopGlow == null) {
            ((s32) this.mEdgeEffectFactory).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.mTopGlow = edgeEffect;
            if (this.mClipToPadding) {
                edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    public final void fillRemainingScrollValues(r32 r32Var) {
        if (getScrollState() != 2) {
            r32Var.getClass();
            return;
        }
        OverScroller overScroller = this.mViewFlinger.f1530;
        overScroller.getFinalX();
        overScroller.getCurrX();
        r32Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public View findChildViewUnder(float f, float f2) {
        for (int m2475 = this.mChildHelper.m2475() - 1; m2475 >= 0; m2475--) {
            View m2477 = this.mChildHelper.m2477(m2475);
            float translationX = m2477.getTranslationX();
            float translationY = m2477.getTranslationY();
            if (f >= m2477.getLeft() + translationX && f <= m2477.getRight() + translationX && f2 >= m2477.getTop() + translationY && f2 <= m2477.getBottom() + translationY) {
                return m2477;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View findContainingItemView(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        return view;
    }

    public y findContainingViewHolder(View view) {
        View findContainingItemView = findContainingItemView(view);
        if (findContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(findContainingItemView);
    }

    public y findViewHolderForAdapterPosition(int i2) {
        y yVar = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int m2481 = this.mChildHelper.m2481();
        for (int i3 = 0; i3 < m2481; i3++) {
            y childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m2480(i3));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionInRecyclerView(childViewHolderInt) == i2) {
                b bVar = this.mChildHelper;
                if (!bVar.f1469.contains(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                yVar = childViewHolderInt;
            }
        }
        return yVar;
    }

    public y findViewHolderForItemId(long j) {
        m mVar = this.mAdapter;
        y yVar = null;
        if (mVar == null || !mVar.hasStableIds()) {
            return null;
        }
        int m2481 = this.mChildHelper.m2481();
        for (int i2 = 0; i2 < m2481; i2++) {
            y childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m2480(i2));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.getItemId() == j) {
                b bVar = this.mChildHelper;
                if (!bVar.f1469.contains(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                yVar = childViewHolderInt;
            }
        }
        return yVar;
    }

    public y findViewHolderForLayoutPosition(int i2) {
        return findViewHolderForPosition(i2, false);
    }

    public y findViewHolderForPosition(int i2) {
        return findViewHolderForPosition(i2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y findViewHolderForPosition(int i2, boolean z) {
        b bVar;
        int m2481 = this.mChildHelper.m2481();
        y yVar = null;
        for (int i3 = 0; i3 < m2481; i3++) {
            y childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m2480(i3));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved()) {
                if (z) {
                    if (childViewHolderInt.mPosition != i2) {
                        continue;
                    }
                    bVar = this.mChildHelper;
                    if (bVar.f1469.contains(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    yVar = childViewHolderInt;
                } else {
                    if (childViewHolderInt.getLayoutPosition() != i2) {
                        continue;
                    }
                    bVar = this.mChildHelper;
                    if (bVar.f1469.contains(childViewHolderInt.itemView)) {
                    }
                }
            }
        }
        return yVar;
    }

    public boolean fling(int i2, int i3) {
        return m2428(i2, i3, this.mMinFlingVelocity, this.mMaxFlingVelocity);
    }

    public boolean flingNoThresholdCheck(int i2, int i3) {
        return m2428(i2, i3, 0, Integer.MAX_VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bd  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View focusSearch(View view, int i2) {
        View view2;
        int i3;
        int i4;
        int i5;
        char c;
        boolean z;
        View onInterceptFocusSearch = this.mLayout.onInterceptFocusSearch(view, i2);
        if (onInterceptFocusSearch != null) {
            return onInterceptFocusSearch;
        }
        boolean z2 = (this.mAdapter == null || this.mLayout == null || isComputingLayout() || this.mLayoutSuppressed) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z2 && (i2 == 2 || i2 == 1)) {
            if (this.mLayout.canScrollVertically()) {
                if (focusFinder.findNextFocus(this, view, i2 == 2 ? 130 : 33) == null) {
                    z = true;
                    if (!z && this.mLayout.canScrollHorizontally()) {
                        z = focusFinder.findNextFocus(this, view, !((this.mLayout.getLayoutDirection() != 1) ^ (i2 != 2)) ? 66 : 17) != null;
                    }
                    if (z) {
                        consumePendingUpdateOperations();
                        if (findContainingItemView(view) != null) {
                            startInterceptRequestLayout();
                            this.mLayout.onFocusSearchFailed(view, i2, this.mRecycler, this.mState);
                            stopInterceptRequestLayout(false);
                        }
                        return null;
                    }
                    view2 = focusFinder.findNextFocus(this, view, i2);
                    if (view2 != null) {
                    }
                    return super.focusSearch(view, i2);
                }
            }
            z = false;
            if (!z) {
                if (focusFinder.findNextFocus(this, view, !((this.mLayout.getLayoutDirection() != 1) ^ (i2 != 2)) ? 66 : 17) != null) {
                }
            }
            if (z) {
            }
            view2 = focusFinder.findNextFocus(this, view, i2);
            if (view2 != null) {
            }
            return super.focusSearch(view, i2);
        }
        View findNextFocus = focusFinder.findNextFocus(this, view, i2);
        if (findNextFocus == null && z2) {
            consumePendingUpdateOperations();
            if (findContainingItemView(view) != null) {
                startInterceptRequestLayout();
                view2 = this.mLayout.onFocusSearchFailed(view, i2, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            }
            return null;
        }
        view2 = findNextFocus;
        if (view2 != null) {
            if (view2.hasFocusable()) {
                if (view2 != this && view2 != view && findContainingItemView(view2) != null) {
                    if (view == null || findContainingItemView(view) == null) {
                        return view2;
                    }
                    this.mTempRect.set(0, 0, view.getWidth(), view.getHeight());
                    this.mTempRect2.set(0, 0, view2.getWidth(), view2.getHeight());
                    offsetDescendantRectToMyCoords(view, this.mTempRect);
                    offsetDescendantRectToMyCoords(view2, this.mTempRect2);
                    int i6 = this.mLayout.getLayoutDirection() == 1 ? -1 : 1;
                    Rect rect = this.mTempRect;
                    int i7 = rect.left;
                    Rect rect2 = this.mTempRect2;
                    int i8 = rect2.left;
                    if ((i7 < i8 || (i3 = rect.right) <= i8) && (i3 = rect.right) < rect2.right) {
                        i4 = 1;
                    } else {
                        int i9 = rect2.right;
                        i4 = ((i3 > i9 || i7 >= i9) && i7 > i8) ? -1 : 0;
                    }
                    int i10 = rect.top;
                    int i11 = rect2.top;
                    if ((i10 < i11 || (i5 = rect.bottom) <= i11) && (i5 = rect.bottom) < rect2.bottom) {
                        c = 1;
                    } else {
                        int i12 = rect2.bottom;
                        c = ((i5 > i12 || i10 >= i12) && i10 > i11) ? (char) 65535 : (char) 0;
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 17) {
                                if (i2 != 33) {
                                    if (i2 != 66) {
                                        if (i2 != 130) {
                                            StringBuilder sb = new StringBuilder("Invalid direction: ");
                                            sb.append(i2);
                                            jk.m6316(vs1.m9736(this, sb));
                                            return null;
                                        }
                                        if (c > 0) {
                                            return view2;
                                        }
                                    } else if (i4 > 0) {
                                        return view2;
                                    }
                                } else if (c < 0) {
                                    return view2;
                                }
                            } else if (i4 < 0) {
                                return view2;
                            }
                        } else {
                            if (c > 0) {
                                return view2;
                            }
                            if (c == 0 && i4 * i6 > 0) {
                                return view2;
                            }
                        }
                    } else {
                        if (c < 0) {
                            return view2;
                        }
                        if (c == 0 && i4 * i6 < 0) {
                            return view2;
                        }
                    }
                }
            } else if (getFocusedChild() != null) {
                m2418(view2, null);
                return view;
            }
        }
        return super.focusSearch(view, i2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        r rVar = this.mLayout;
        if (rVar != null) {
            return rVar.generateDefaultLayoutParams();
        }
        jk.m6318(vs1.m9736(this, new StringBuilder("RecyclerView has no LayoutManager")));
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        r rVar = this.mLayout;
        if (rVar != null) {
            return rVar.generateLayoutParams(getContext(), attributeSet);
        }
        jk.m6318(vs1.m9736(this, new StringBuilder("RecyclerView has no LayoutManager")));
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        r rVar = this.mLayout;
        if (rVar != null) {
            return rVar.generateLayoutParams(layoutParams);
        }
        jk.m6318(vs1.m9736(this, new StringBuilder("RecyclerView has no LayoutManager")));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public m getAdapter() {
        return this.mAdapter;
    }

    public int getAdapterPositionInRecyclerView(y yVar) {
        if (!yVar.hasAnyOfTheFlags(524) && yVar.isBound()) {
            a aVar = this.mAdapterHelper;
            int i2 = yVar.mPosition;
            ArrayList arrayList = aVar.f1460;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                p3 p3Var = (p3) arrayList.get(i3);
                int i4 = p3Var.f11486;
                if (i4 != 1) {
                    if (i4 == 2) {
                        int i5 = p3Var.f11485;
                        if (i5 <= i2) {
                            int i6 = p3Var.f11484;
                            if (i5 + i6 <= i2) {
                                i2 -= i6;
                            }
                        } else {
                            continue;
                        }
                    } else if (i4 == 8) {
                        int i7 = p3Var.f11485;
                        if (i7 == i2) {
                            i2 = p3Var.f11484;
                        } else {
                            if (i7 < i2) {
                                i2--;
                            }
                            if (p3Var.f11484 <= i2) {
                                i2++;
                            }
                        }
                    }
                } else if (p3Var.f11485 <= i2) {
                    i2 += p3Var.f11484;
                }
            }
            return i2;
        }
        return -1;
    }

    @Override // android.view.View
    public int getBaseline() {
        r rVar = this.mLayout;
        return rVar != null ? rVar.getBaseline() : super.getBaseline();
    }

    public long getChangedHolderKey(y yVar) {
        return this.mAdapter.hasStableIds() ? yVar.getItemId() : yVar.mPosition;
    }

    public int getChildAdapterPosition(View view) {
        y childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        return super.getChildDrawingOrder(i2, i3);
    }

    public long getChildItemId(View view) {
        y childViewHolderInt;
        m mVar = this.mAdapter;
        if (mVar == null || !mVar.hasStableIds() || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1L;
        }
        return childViewHolderInt.getItemId();
    }

    public int getChildLayoutPosition(View view) {
        y childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getLayoutPosition();
        }
        return -1;
    }

    public int getChildPosition(View view) {
        return getChildAdapterPosition(view);
    }

    public y getChildViewHolder(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        mw.m7328("View ", view, " is not a direct child of ", this);
        return null;
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public v32 getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public c32 getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    public n getItemAnimator() {
        return this.mItemAnimator;
    }

    public Rect getItemDecorInsetsForChild(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.mInsetsDirty || (this.mState.f12701 && (layoutParams.isItemChanged() || layoutParams.isViewInvalid()))) {
            return layoutParams.mDecorInsets;
        }
        Rect rect = layoutParams.mDecorInsets;
        rect.set(0, 0, 0, 0);
        int size = this.mItemDecorations.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.mTempRect.set(0, 0, 0, 0);
            this.mItemDecorations.get(i2).getItemOffsets(this.mTempRect, view, this, this.mState);
            int i3 = rect.left;
            Rect rect2 = this.mTempRect;
            rect.left = i3 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        layoutParams.mInsetsDirty = false;
        return rect;
    }

    public o getItemDecorationAt(int i2) {
        int itemDecorationCount = getItemDecorationCount();
        if (i2 >= 0 && i2 < itemDecorationCount) {
            return this.mItemDecorations.get(i2);
        }
        throw new IndexOutOfBoundsException(i2 + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public r getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK) {
            return System.nanoTime();
        }
        return 0L;
    }

    public j32 getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public n32 getRecycledViewPool() {
        return this.mRecycler.m2536();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m10165(0);
    }

    public boolean hasNestedScrollingParent(int i2) {
        return getScrollingChildHelper().m10165(i2);
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.m2464();
    }

    public void initAdapterManager() {
        this.mAdapterHelper = new a(new l(this));
    }

    public void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            jk.m6316(vs1.m9736(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
        } else {
            Resources resources = getContext().getResources();
            new ti0(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.turbr00t.idm.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.turbr00t.idm.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.turbr00t.idm.R.dimen.fastscroll_margin));
        }
    }

    public void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() != 0) {
            r rVar = this.mLayout;
            if (rVar != null) {
                rVar.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
            }
            markItemDecorInsetsDirty();
            requestLayout();
        }
    }

    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean isAnimating() {
        n nVar = this.mItemAnimator;
        return nVar != null && nVar.isRunning();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        return this.mLayoutOrScrollCounter > 0;
    }

    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f16912;
    }

    public void jumpToPositionForSmoothScroller(int i2) {
        if (this.mLayout != null) {
            setScrollState(2);
            this.mLayout.scrollToPosition(i2);
            awakenScrollBars();
        }
    }

    public void markItemDecorInsetsDirty() {
        int m2481 = this.mChildHelper.m2481();
        for (int i2 = 0; i2 < m2481; i2++) {
            ((LayoutParams) this.mChildHelper.m2480(i2).getLayoutParams()).mInsetsDirty = true;
        }
        ArrayList arrayList = this.mRecycler.f1515;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            LayoutParams layoutParams = (LayoutParams) ((y) arrayList.get(i3)).itemView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.mInsetsDirty = true;
            }
        }
    }

    public void markKnownViewsInvalid() {
        int m2481 = this.mChildHelper.m2481();
        for (int i2 = 0; i2 < m2481; i2++) {
            y childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m2480(i2));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        s sVar = this.mRecycler;
        ArrayList arrayList = sVar.f1515;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            y yVar = (y) arrayList.get(i3);
            if (yVar != null) {
                yVar.addFlags(6);
                yVar.addChangePayload(null);
            }
        }
        m mVar = sVar.f1512.mAdapter;
        if (mVar == null || !mVar.hasStableIds()) {
            sVar.m2537();
        }
    }

    public void nestedScrollBy(int i2, int i3) {
        m2429(i2, i3, null);
    }

    public void offsetChildrenHorizontal(int i2) {
        int m2475 = this.mChildHelper.m2475();
        for (int i3 = 0; i3 < m2475; i3++) {
            this.mChildHelper.m2477(i3).offsetLeftAndRight(i2);
        }
    }

    public void offsetChildrenVertical(int i2) {
        int m2475 = this.mChildHelper.m2475();
        for (int i3 = 0; i3 < m2475; i3++) {
            this.mChildHelper.m2477(i3).offsetTopAndBottom(i2);
        }
    }

    public void offsetPositionRecordsForInsert(int i2, int i3) {
        int m2481 = this.mChildHelper.m2481();
        for (int i4 = 0; i4 < m2481; i4++) {
            y childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m2480(i4));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i2) {
                if (sVerboseLoggingEnabled) {
                    childViewHolderInt.toString();
                }
                childViewHolderInt.offsetPosition(i3, false);
                this.mState.f12697 = true;
            }
        }
        ArrayList arrayList = this.mRecycler.f1515;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            y yVar = (y) arrayList.get(i5);
            if (yVar != null && yVar.mPosition >= i2) {
                if (sVerboseLoggingEnabled) {
                    yVar.toString();
                }
                yVar.offsetPosition(i3, false);
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForMove(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int m2481 = this.mChildHelper.m2481();
        int i11 = -1;
        if (i2 < i3) {
            i5 = i2;
            i4 = i3;
            i6 = -1;
        } else {
            i4 = i2;
            i5 = i3;
            i6 = 1;
        }
        for (int i12 = 0; i12 < m2481; i12++) {
            y childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m2480(i12));
            if (childViewHolderInt != null && (i10 = childViewHolderInt.mPosition) >= i5 && i10 <= i4) {
                if (sVerboseLoggingEnabled) {
                    childViewHolderInt.toString();
                }
                if (childViewHolderInt.mPosition == i2) {
                    childViewHolderInt.offsetPosition(i3 - i2, false);
                } else {
                    childViewHolderInt.offsetPosition(i6, false);
                }
                this.mState.f12697 = true;
            }
        }
        ArrayList arrayList = this.mRecycler.f1515;
        if (i2 < i3) {
            i8 = i2;
            i7 = i3;
        } else {
            i7 = i2;
            i11 = 1;
            i8 = i3;
        }
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            y yVar = (y) arrayList.get(i13);
            if (yVar != null && (i9 = yVar.mPosition) >= i8 && i9 <= i7) {
                if (i9 == i2) {
                    yVar.offsetPosition(i3 - i2, false);
                } else {
                    yVar.offsetPosition(i11, false);
                }
                if (sVerboseLoggingEnabled) {
                    yVar.toString();
                }
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForRemove(int i2, int i3, boolean z) {
        int i4 = i2 + i3;
        int m2481 = this.mChildHelper.m2481();
        for (int i5 = 0; i5 < m2481; i5++) {
            y childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m2480(i5));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                int i6 = childViewHolderInt.mPosition;
                if (i6 >= i4) {
                    if (sVerboseLoggingEnabled) {
                        childViewHolderInt.toString();
                    }
                    childViewHolderInt.offsetPosition(-i3, z);
                } else if (i6 >= i2) {
                    if (sVerboseLoggingEnabled) {
                        childViewHolderInt.toString();
                    }
                    childViewHolderInt.flagRemovedAndOffsetPosition(i2 - 1, -i3, z);
                }
                this.mState.f12697 = true;
            }
        }
        s sVar = this.mRecycler;
        ArrayList arrayList = sVar.f1515;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            y yVar = (y) arrayList.get(size);
            if (yVar != null) {
                int i7 = yVar.mPosition;
                if (i7 >= i4) {
                    if (sVerboseLoggingEnabled) {
                        yVar.toString();
                    }
                    yVar.offsetPosition(-i3, z);
                } else if (i7 >= i2) {
                    yVar.addFlags(8);
                    sVar.m2538(size);
                }
            }
        }
        requestLayout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        if (r1 < 30.0f) goto L49;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttachedToWindow() {
        float f;
        super.onAttachedToWindow();
        this.mLayoutOrScrollCounter = 0;
        this.mIsAttached = true;
        this.mFirstLayoutComplete = this.mFirstLayoutComplete && !isLayoutRequested();
        this.mRecycler.m2539();
        r rVar = this.mLayout;
        if (rVar != null) {
            rVar.dispatchAttachedToWindow(this);
        }
        this.mPostedAnimatorRunner = false;
        if (ALLOW_THREAD_GAP_WORK) {
            ThreadLocal threadLocal = d.f1480;
            d dVar = (d) threadLocal.get();
            this.mGapWorker = dVar;
            if (dVar == null) {
                this.mGapWorker = new d();
                u53 u53Var = i63.f7043;
                Display display = getDisplay();
                if (!isInEditMode() && display != null) {
                    f = display.getRefreshRate();
                }
                f = 60.0f;
                d dVar2 = this.mGapWorker;
                dVar2.f1485 = 1.0E9f / f;
                threadLocal.set(dVar2);
            }
            ArrayList arrayList = this.mGapWorker.f1482;
            if (sDebugAssertionsEnabled && arrayList.contains(this)) {
                jk.m6318("RecyclerView already present in worker list!");
            } else {
                arrayList.add(this);
            }
        }
    }

    public void onChildAttachedToWindow(View view) {
    }

    public void onChildDetachedFromWindow(View view) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        d dVar;
        super.onDetachedFromWindow();
        n nVar = this.mItemAnimator;
        if (nVar != null) {
            nVar.endAnimations();
        }
        stopScroll();
        int i2 = 0;
        this.mIsAttached = false;
        r rVar = this.mLayout;
        if (rVar != null) {
            rVar.dispatchDetachedFromWindow(this, this.mRecycler);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.getClass();
        do {
        } while (p63.f11539.mo9196() != null);
        s sVar = this.mRecycler;
        ArrayList arrayList = sVar.f1515;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            qk0.m8559(((y) arrayList.get(i3)).itemView);
        }
        sVar.m2540(sVar.f1512.mAdapter, false);
        while (i2 < getChildCount()) {
            int i4 = i2 + 1;
            View childAt = getChildAt(i2);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            rw1 rw1Var = (rw1) childAt.getTag(com.turbr00t.idm.R.id.pooling_container_listener_holder_tag);
            if (rw1Var == null) {
                rw1Var = new rw1();
                childAt.setTag(com.turbr00t.idm.R.id.pooling_container_listener_holder_tag, rw1Var);
            }
            ArrayList arrayList2 = rw1Var.f13121;
            int m7320 = mr.m7320(arrayList2);
            if (-1 < m7320) {
                arrayList2.get(m7320).getClass();
                mw.m7332();
                return;
            }
            i2 = i4;
        }
        if (!ALLOW_THREAD_GAP_WORK || (dVar = this.mGapWorker) == null) {
            return;
        }
        boolean remove = dVar.f1482.remove(this);
        if (!sDebugAssertionsEnabled || remove) {
            this.mGapWorker = null;
        } else {
            jk.m6318("RecyclerView removal failed!");
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.mItemDecorations.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.mItemDecorations.get(i2).onDraw(canvas, this, this.mState);
        }
    }

    public void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    public void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    public void onExitLayoutOrScroll(boolean z) {
        int i2 = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = i2;
        if (i2 < 1) {
            if (sDebugAssertionsEnabled && i2 < 0) {
                jk.m6318(vs1.m9736(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
                return;
            }
            this.mLayoutOrScrollCounter = 0;
            if (z) {
                int i3 = this.mEatenAccessibilityChangeFlags;
                this.mEatenAccessibilityChangeFlags = 0;
                if (i3 != 0 && isAccessibilityEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    obtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(obtain);
                }
                dispatchPendingImportantForAccessibilityChanges();
            }
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i2;
        boolean z;
        float f;
        RecyclerView recyclerView;
        if (this.mLayout != null && !this.mLayoutSuppressed && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                float f2 = this.mLayout.canScrollVertically() ? -motionEvent.getAxisValue(9) : 0.0f;
                z = false;
                f = this.mLayout.canScrollHorizontally() ? motionEvent.getAxisValue(10) : 0.0f;
                r2 = f2;
                i2 = 0;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                i2 = 26;
                f = motionEvent.getAxisValue(26);
                if (this.mLayout.canScrollVertically()) {
                    float f3 = -f;
                    f = 0.0f;
                    r2 = f3;
                } else if (!this.mLayout.canScrollHorizontally()) {
                    f = 0.0f;
                }
                z = this.mLowResRotaryEncoderFeature;
            } else {
                i2 = 0;
                z = false;
                f = 0.0f;
            }
            int i3 = (int) (r2 * this.mScaledVerticalScrollFactor);
            int i4 = (int) (f * this.mScaledHorizontalScrollFactor);
            if (z) {
                OverScroller overScroller = this.mViewFlinger.f1530;
                recyclerView = this;
                recyclerView.smoothScrollBy((overScroller.getFinalX() - overScroller.getCurrX()) + i4, (overScroller.getFinalY() - overScroller.getCurrY()) + i3, null, Integer.MIN_VALUE, true);
            } else {
                recyclerView = this;
                recyclerView.m2429(i4, i3, motionEvent);
            }
            if (i2 != 0 && !z) {
                recyclerView.mDifferentialMotionFlingController.m9887(motionEvent, i2);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (this.mLayoutSuppressed) {
            return false;
        }
        this.mInterceptingOnItemTouchListener = null;
        if (m2423(motionEvent)) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
            stopNestedScroll(0);
            m2419();
            setScrollState(0);
        } else {
            r rVar = this.mLayout;
            if (rVar == null) {
                return false;
            }
            boolean canScrollHorizontally = rVar.canScrollHorizontally();
            boolean canScrollVertically = this.mLayout.canScrollVertically();
            VelocityTracker velocityTracker2 = this.mVelocityTracker;
            if (velocityTracker2 == null) {
                velocityTracker2 = VelocityTracker.obtain();
                this.mVelocityTracker = velocityTracker2;
            }
            velocityTracker2.addMovement(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            int actionIndex = motionEvent.getActionIndex();
            if (actionMasked == 0) {
                if (this.mIgnoreMotionEventTillDown) {
                    this.mIgnoreMotionEventTillDown = false;
                }
                this.mScrollPointerId = motionEvent.getPointerId(0);
                int x = (int) (motionEvent.getX() + 0.5f);
                this.mLastTouchX = x;
                this.mInitialTouchX = x;
                int y = (int) (motionEvent.getY() + 0.5f);
                this.mLastTouchY = y;
                this.mInitialTouchY = y;
                EdgeEffect edgeEffect = this.mLeftGlow;
                if (edgeEffect == null || bd3.O(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                    z = false;
                } else {
                    bd3.m3778(this.mLeftGlow, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                    z = true;
                }
                EdgeEffect edgeEffect2 = this.mRightGlow;
                if (edgeEffect2 != null && bd3.O(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
                    bd3.m3778(this.mRightGlow, 0.0f, motionEvent.getY() / getHeight());
                    z = true;
                }
                EdgeEffect edgeEffect3 = this.mTopGlow;
                if (edgeEffect3 != null && bd3.O(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
                    bd3.m3778(this.mTopGlow, 0.0f, motionEvent.getX() / getWidth());
                    z = true;
                }
                EdgeEffect edgeEffect4 = this.mBottomGlow;
                if (edgeEffect4 != null && bd3.O(edgeEffect4) != 0.0f && !canScrollVertically(1)) {
                    bd3.m3778(this.mBottomGlow, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                    z = true;
                }
                if (z || this.mScrollState == 2) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    setScrollState(1);
                    stopNestedScroll(1);
                }
                int[] iArr = this.mNestedOffsets;
                iArr[1] = 0;
                iArr[0] = 0;
                m2416(0);
            } else if (actionMasked == 1) {
                this.mVelocityTracker.clear();
                stopNestedScroll(0);
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                if (findPointerIndex < 0) {
                    return false;
                }
                int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                if (this.mScrollState != 1) {
                    int i2 = x2 - this.mInitialTouchX;
                    int i3 = y2 - this.mInitialTouchY;
                    if (!canScrollHorizontally || Math.abs(i2) <= this.mTouchSlop) {
                        z2 = false;
                    } else {
                        this.mLastTouchX = x2;
                        z2 = true;
                    }
                    if (canScrollVertically && Math.abs(i3) > this.mTouchSlop) {
                        this.mLastTouchY = y2;
                        z2 = true;
                    }
                    if (z2) {
                        setScrollState(1);
                    }
                }
            } else if (actionMasked == 3) {
                VelocityTracker velocityTracker3 = this.mVelocityTracker;
                if (velocityTracker3 != null) {
                    velocityTracker3.clear();
                }
                stopNestedScroll(0);
                m2419();
                setScrollState(0);
            } else if (actionMasked == 5) {
                this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
                int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.mLastTouchX = x3;
                this.mInitialTouchX = x3;
                int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.mLastTouchY = y3;
                this.mInitialTouchY = y3;
            } else if (actionMasked == 6) {
                m2426(motionEvent);
            }
            if (this.mScrollState != 1) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        Trace.beginSection(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        Trace.endSection();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        r rVar = this.mLayout;
        if (rVar == null) {
            defaultOnMeasure(i2, i3);
            return;
        }
        boolean z = false;
        if (rVar.isAutoMeasureEnabled()) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.mLayout.onMeasure(this.mRecycler, this.mState, i2, i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.mLastAutoMeasureSkippedDueToExact = z;
            if (z || this.mAdapter == null) {
                return;
            }
            if (this.mState.f12698 == 1) {
                m2431();
            }
            this.mLayout.setMeasureSpecs(i2, i3);
            this.mState.f12699 = true;
            m2425();
            this.mLayout.setMeasuredDimensionFromChildren(i2, i3);
            if (this.mLayout.shouldMeasureTwice()) {
                this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.mState.f12699 = true;
                m2425();
                this.mLayout.setMeasuredDimensionFromChildren(i2, i3);
            }
            this.mLastAutoMeasureNonExactMeasuredWidth = getMeasuredWidth();
            this.mLastAutoMeasureNonExactMeasuredHeight = getMeasuredHeight();
            return;
        }
        if (this.mHasFixedSize) {
            this.mLayout.onMeasure(this.mRecycler, this.mState, i2, i3);
            return;
        }
        if (this.mAdapterUpdateDuringMeasure) {
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            m2427();
            onExitLayoutOrScroll();
            r32 r32Var = this.mState;
            if (r32Var.f12694) {
                r32Var.f12701 = true;
            } else {
                this.mAdapterHelper.m2468();
                this.mState.f12701 = false;
            }
            this.mAdapterUpdateDuringMeasure = false;
            stopInterceptRequestLayout(false);
        } else if (this.mState.f12694) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        m mVar = this.mAdapter;
        r32 r32Var2 = this.mState;
        if (mVar != null) {
            r32Var2.f12696 = mVar.getItemCount();
        } else {
            r32Var2.f12696 = 0;
        }
        startInterceptRequestLayout();
        this.mLayout.onMeasure(this.mRecycler, this.mState, i2, i3);
        stopInterceptRequestLayout(false);
        this.mState.f12701 = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.mPendingSavedState = savedState;
        super.onRestoreInstanceState(savedState.getSuperState());
        requestLayout();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Parcelable, androidx.recyclerview.widget.RecyclerView$SavedState, androidx.customview.view.AbsSavedState] */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState;
        ?? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            onSaveInstanceState = savedState.f1420;
        } else {
            r rVar = this.mLayout;
            onSaveInstanceState = rVar != null ? rVar.onSaveInstanceState() : null;
        }
        absSavedState.f1420 = onSaveInstanceState;
        return absSavedState;
    }

    public void onScrollStateChanged(int i2) {
    }

    public void onScrolled(int i2, int i3) {
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        invalidateGlows();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (this.mLayoutSuppressed || this.mIgnoreMotionEventTillDown) {
            return false;
        }
        k32 k32Var = this.mInterceptingOnItemTouchListener;
        if (k32Var == null) {
            z = motionEvent.getAction() == 0 ? false : m2423(motionEvent);
        } else {
            k32Var.onTouchEvent(this, motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.mInterceptingOnItemTouchListener = null;
            }
            z = true;
        }
        if (z) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
            stopNestedScroll(0);
            m2419();
            setScrollState(0);
        } else {
            r rVar = this.mLayout;
            if (rVar == null) {
                return false;
            }
            boolean canScrollHorizontally = rVar.canScrollHorizontally();
            boolean canScrollVertically = this.mLayout.canScrollVertically();
            if (this.mVelocityTracker == null) {
                this.mVelocityTracker = VelocityTracker.obtain();
            }
            int actionMasked = motionEvent.getActionMasked();
            int actionIndex = motionEvent.getActionIndex();
            if (actionMasked == 0) {
                int[] iArr = this.mNestedOffsets;
                iArr[1] = 0;
                iArr[0] = 0;
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            int[] iArr2 = this.mNestedOffsets;
            obtain.offsetLocation(iArr2[0], iArr2[1]);
            if (actionMasked == 0) {
                this.mScrollPointerId = motionEvent.getPointerId(0);
                int x = (int) (motionEvent.getX() + 0.5f);
                this.mLastTouchX = x;
                this.mInitialTouchX = x;
                int y = (int) (motionEvent.getY() + 0.5f);
                this.mLastTouchY = y;
                this.mInitialTouchY = y;
                m2416(0);
            } else if (actionMasked == 1) {
                this.mVelocityTracker.addMovement(obtain);
                this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
                float f = canScrollHorizontally ? -this.mVelocityTracker.getXVelocity(this.mScrollPointerId) : 0.0f;
                float f2 = canScrollVertically ? -this.mVelocityTracker.getYVelocity(this.mScrollPointerId) : 0.0f;
                if ((f == 0.0f && f2 == 0.0f) || !fling((int) f, (int) f2)) {
                    setScrollState(0);
                }
                VelocityTracker velocityTracker2 = this.mVelocityTracker;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
                stopNestedScroll(0);
                m2419();
                obtain.recycle();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                if (findPointerIndex < 0) {
                    return false;
                }
                int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                int i2 = this.mLastTouchX - x2;
                int i3 = this.mLastTouchY - y2;
                if (this.mScrollState != 1) {
                    if (canScrollHorizontally) {
                        int i4 = this.mTouchSlop;
                        i2 = i2 > 0 ? Math.max(0, i2 - i4) : Math.min(0, i2 + i4);
                        if (i2 != 0) {
                            z2 = true;
                            if (canScrollVertically) {
                                int i5 = this.mTouchSlop;
                                i3 = i3 > 0 ? Math.max(0, i3 - i5) : Math.min(0, i3 + i5);
                                if (i3 != 0) {
                                    z2 = true;
                                }
                            }
                            if (z2) {
                                setScrollState(1);
                            }
                        }
                    }
                    z2 = false;
                    if (canScrollVertically) {
                    }
                    if (z2) {
                    }
                }
                if (this.mScrollState == 1) {
                    int[] iArr3 = this.mReusableIntPair;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    int m2420 = i2 - m2420(motionEvent.getY(), i2);
                    int m2417 = i3 - m2417(motionEvent.getX(), i3);
                    if (dispatchNestedPreScroll(canScrollHorizontally ? m2420 : 0, canScrollVertically ? m2417 : 0, this.mReusableIntPair, this.mScrollOffset, 0)) {
                        int[] iArr4 = this.mReusableIntPair;
                        m2420 -= iArr4[0];
                        m2417 -= iArr4[1];
                        int[] iArr5 = this.mNestedOffsets;
                        int i6 = iArr5[0];
                        int[] iArr6 = this.mScrollOffset;
                        iArr5[0] = i6 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.mScrollOffset;
                    this.mLastTouchX = x2 - iArr7[0];
                    this.mLastTouchY = y2 - iArr7[1];
                    if (scrollByInternal(canScrollHorizontally ? m2420 : 0, canScrollVertically ? m2417 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    d dVar = this.mGapWorker;
                    if (dVar != null && (m2420 != 0 || m2417 != 0)) {
                        dVar.m2497(this, m2420, m2417);
                    }
                }
            } else if (actionMasked == 3) {
                VelocityTracker velocityTracker3 = this.mVelocityTracker;
                if (velocityTracker3 != null) {
                    velocityTracker3.clear();
                }
                stopNestedScroll(0);
                m2419();
                setScrollState(0);
            } else if (actionMasked == 5) {
                this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
                int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.mLastTouchX = x3;
                this.mInitialTouchX = x3;
                int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.mLastTouchY = y3;
                this.mInitialTouchY = y3;
            } else if (actionMasked == 6) {
                m2426(motionEvent);
            }
            this.mVelocityTracker.addMovement(obtain);
            obtain.recycle();
        }
        return true;
    }

    public void postAnimationRunner() {
        if (this.mPostedAnimatorRunner || !this.mIsAttached) {
            return;
        }
        Runnable runnable = this.mItemAnimatorRunner;
        u53 u53Var = i63.f7043;
        postOnAnimation(runnable);
        this.mPostedAnimatorRunner = true;
    }

    public void processDataSetCompletelyChanged(boolean z) {
        this.mDispatchItemsChangedEvent = z | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    public void recordAnimationInfoIfBouncedHiddenView(y yVar, f32 f32Var) {
        yVar.setFlags(0, 8192);
        if (this.mState.f12702 && yVar.isUpdated() && !yVar.isRemoved() && !yVar.shouldIgnore()) {
            this.mViewInfoStore.f12772.m8800(getChangedHolderKey(yVar), yVar);
        }
        df2 df2Var = this.mViewInfoStore.f12773;
        p63 p63Var = (p63) df2Var.get(yVar);
        if (p63Var == null) {
            p63Var = p63.m8074();
            df2Var.put(yVar, p63Var);
        }
        p63Var.f11540 = f32Var;
        p63Var.f11541 |= 4;
    }

    public void removeAndRecycleViews() {
        n nVar = this.mItemAnimator;
        if (nVar != null) {
            nVar.endAnimations();
        }
        r rVar = this.mLayout;
        if (rVar != null) {
            rVar.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        }
        this.mRecycler.m2541();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean removeAnimatingView(View view) {
        String str;
        startInterceptRequestLayout();
        b bVar = this.mChildHelper;
        fq fqVar = bVar.f1467;
        w22 w22Var = bVar.f1468;
        int i2 = bVar.f1466;
        boolean z = false;
        z = false;
        z = false;
        if (i2 == 1) {
            if (bVar.f1465 != view) {
                str = "Cannot call removeViewIfHidden within removeView(At) for a different view";
                jk.m6318(str);
            }
            if (z) {
                y childViewHolderInt = getChildViewHolderInt(view);
                this.mRecycler.m2534(childViewHolderInt);
                this.mRecycler.m2532(childViewHolderInt);
                if (sVerboseLoggingEnabled) {
                    Objects.toString(view);
                    toString();
                }
            }
            stopInterceptRequestLayout(!z);
        } else if (i2 != 2) {
            try {
                bVar.f1466 = 2;
                int indexOfChild = w22Var.f15532.indexOfChild(view);
                if (indexOfChild == -1) {
                    bVar.m2474(view);
                } else if (fqVar.m5421(indexOfChild)) {
                    fqVar.m5417(indexOfChild);
                    bVar.m2474(view);
                    w22Var.m9769(indexOfChild);
                } else {
                    if (z) {
                    }
                    stopInterceptRequestLayout(!z);
                }
                bVar.f1466 = 0;
                z = true;
                if (z) {
                }
                stopInterceptRequestLayout(!z);
            } finally {
                bVar.f1466 = 0;
            }
        } else {
            str = "Cannot call removeViewIfHidden within removeViewIfHidden";
            jk.m6318(str);
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z) {
        String m9736;
        y childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt == null) {
            if (sDebugAssertionsEnabled) {
                StringBuilder sb = new StringBuilder("No ViewHolder found for child: ");
                sb.append(view);
                m9736 = vs1.m9736(this, sb);
                jk.m6316(m9736);
                return;
            }
            view.clearAnimation();
            dispatchChildDetached(view);
            super.removeDetachedView(view, z);
        }
        if (childViewHolderInt.isTmpDetached()) {
            childViewHolderInt.clearTmpDetachFlag();
        } else if (!childViewHolderInt.shouldIgnore()) {
            StringBuilder sb2 = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
            sb2.append(childViewHolderInt);
            m9736 = vs1.m9736(this, sb2);
            jk.m6316(m9736);
            return;
        }
        view.clearAnimation();
        dispatchChildDetached(view);
        super.removeDetachedView(view, z);
    }

    public void removeItemDecoration(o oVar) {
        r rVar = this.mLayout;
        if (rVar != null) {
            rVar.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(oVar);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void removeItemDecorationAt(int i2) {
        int itemDecorationCount = getItemDecorationCount();
        if (i2 >= 0 && i2 < itemDecorationCount) {
            removeItemDecoration(getItemDecorationAt(i2));
            return;
        }
        throw new IndexOutOfBoundsException(i2 + " is an invalid index for size " + itemDecorationCount);
    }

    public void removeOnChildAttachStateChangeListener(i32 i32Var) {
        List<i32> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.remove(i32Var);
        }
    }

    public void removeOnItemTouchListener(k32 k32Var) {
        this.mOnItemTouchListeners.remove(k32Var);
        if (this.mInterceptingOnItemTouchListener == k32Var) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    public void removeOnScrollListener(l32 l32Var) {
        List<l32> list = this.mScrollListeners;
        if (list != null) {
            list.remove(l32Var);
        }
    }

    public void removeRecyclerListener(o32 o32Var) {
        this.mRecyclerListeners.remove(o32Var);
    }

    public void repositionShadowingViews() {
        y yVar;
        int m2475 = this.mChildHelper.m2475();
        for (int i2 = 0; i2 < m2475; i2++) {
            View m2477 = this.mChildHelper.m2477(i2);
            y childViewHolder = getChildViewHolder(m2477);
            if (childViewHolder != null && (yVar = childViewHolder.mShadowingHolder) != null) {
                View view = yVar.itemView;
                int left = m2477.getLeft();
                int top = m2477.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.mLayout.onRequestChildFocus(this, this.mState, view, view2) && view2 != null) {
            m2418(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.mLayout.requestChildRectangleOnScreen(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.mOnItemTouchListeners.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.mOnItemTouchListeners.get(i2).onRequestDisallowInterceptTouchEvent(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth != 0 || this.mLayoutSuppressed) {
            this.mLayoutWasDefered = true;
        } else {
            super.requestLayout();
        }
    }

    public void saveOldPositions() {
        int m2481 = this.mChildHelper.m2481();
        for (int i2 = 0; i2 < m2481; i2++) {
            y childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m2480(i2));
            if (sDebugAssertionsEnabled && childViewHolderInt.mPosition == -1 && !childViewHolderInt.isRemoved()) {
                jk.m6318(vs1.m9736(this, new StringBuilder("view holder cannot have position -1 unless it is removed")));
                return;
            } else {
                if (!childViewHolderInt.shouldIgnore()) {
                    childViewHolderInt.saveOldPosition();
                }
            }
        }
    }

    @Override // android.view.View
    public void scrollBy(int i2, int i3) {
        r rVar = this.mLayout;
        if (rVar == null || this.mLayoutSuppressed) {
            return;
        }
        boolean canScrollHorizontally = rVar.canScrollHorizontally();
        boolean canScrollVertically = this.mLayout.canScrollVertically();
        if (canScrollHorizontally || canScrollVertically) {
            if (!canScrollHorizontally) {
                i2 = 0;
            }
            if (!canScrollVertically) {
                i3 = 0;
            }
            scrollByInternal(i2, i3, null, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean scrollByInternal(int i2, int i3, MotionEvent motionEvent, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z;
        consumePendingUpdateOperations();
        if (this.mAdapter != null) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            scrollStep(i2, i3, iArr);
            int[] iArr2 = this.mReusableIntPair;
            int i9 = iArr2[0];
            int i10 = iArr2[1];
            i7 = i2 - i9;
            i8 = i3 - i10;
            i6 = i10;
            i5 = i9;
        } else {
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i5, i6, i7, i8, this.mScrollOffset, i4, iArr3);
        int[] iArr4 = this.mReusableIntPair;
        int i11 = iArr4[0];
        int i12 = i7 - i11;
        int i13 = iArr4[1];
        int i14 = i8 - i13;
        boolean z2 = (i11 == 0 && i13 == 0) ? false : true;
        int i15 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        int i16 = iArr5[0];
        this.mLastTouchX = i15 - i16;
        int i17 = this.mLastTouchY;
        int i18 = iArr5[1];
        this.mLastTouchY = i17 - i18;
        int[] iArr6 = this.mNestedOffsets;
        iArr6[0] = iArr6[0] + i16;
        iArr6[1] = iArr6[1] + i18;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !ji.m6289(motionEvent, FragmentTransaction.TRANSIT_FRAGMENT_CLOSE)) {
                float x = motionEvent.getX();
                float f = i12;
                float y = motionEvent.getY();
                float f2 = i14;
                if (f < 0.0f) {
                    ensureLeftGlow();
                    bd3.m3778(this.mLeftGlow, (-f) / getWidth(), 1.0f - (y / getHeight()));
                } else if (f > 0.0f) {
                    ensureRightGlow();
                    bd3.m3778(this.mRightGlow, f / getWidth(), y / getHeight());
                } else {
                    z = false;
                    if (f2 >= 0.0f) {
                        ensureTopGlow();
                        bd3.m3778(this.mTopGlow, (-f2) / getHeight(), x / getWidth());
                    } else {
                        if (f2 > 0.0f) {
                            ensureBottomGlow();
                            bd3.m3778(this.mBottomGlow, f2 / getHeight(), 1.0f - (x / getWidth()));
                        }
                        if (!z || f != 0.0f || f2 != 0.0f) {
                            postInvalidateOnAnimation();
                        }
                        if (Build.VERSION.SDK_INT >= 31 && ji.m6289(motionEvent, 4194304)) {
                            m2419();
                        }
                    }
                    z = true;
                    if (!z) {
                    }
                    postInvalidateOnAnimation();
                    if (Build.VERSION.SDK_INT >= 31) {
                        m2419();
                    }
                }
                z = true;
                if (f2 >= 0.0f) {
                }
                z = true;
                if (!z) {
                }
                postInvalidateOnAnimation();
                if (Build.VERSION.SDK_INT >= 31) {
                }
            }
            considerReleasingGlowsOnScroll(i2, i3);
        }
        if (i5 != 0 || i6 != 0) {
            dispatchOnScrolled(i5, i6);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z2 && i5 == 0 && i6 == 0) ? false : true;
    }

    public void scrollStep(int i2, int i3, int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        Trace.beginSection(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        int scrollHorizontallyBy = i2 != 0 ? this.mLayout.scrollHorizontallyBy(i2, this.mRecycler, this.mState) : 0;
        int scrollVerticallyBy = i3 != 0 ? this.mLayout.scrollVerticallyBy(i3, this.mRecycler, this.mState) : 0;
        Trace.endSection();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = scrollHorizontallyBy;
            iArr[1] = scrollVerticallyBy;
        }
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
    }

    public void scrollToPosition(int i2) {
        if (this.mLayoutSuppressed) {
            return;
        }
        stopScroll();
        r rVar = this.mLayout;
        if (rVar != null) {
            rVar.scrollToPosition(i2);
            awakenScrollBars();
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (shouldDeferAccessibilityEvent(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(v32 v32Var) {
        this.mAccessibilityDelegate = v32Var;
        i63.m6030(this, v32Var);
    }

    public void setAdapter(m mVar) {
        setLayoutFrozen(false);
        m2422(mVar, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(b32 b32Var) {
        if (b32Var != null) {
            setChildrenDrawingOrderEnabled(false);
        }
    }

    public boolean setChildImportantForAccessibilityInternal(y yVar, int i2) {
        if (!isComputingLayout()) {
            yVar.itemView.setImportantForAccessibility(i2);
            return true;
        }
        yVar.mPendingAccessibilityState = i2;
        this.mPendingAccessibilityImportanceChange.add(yVar);
        return false;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.mClipToPadding) {
            invalidateGlows();
        }
        this.mClipToPadding = z;
        super.setClipToPadding(z);
        if (this.mFirstLayoutComplete) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(c32 c32Var) {
        c32Var.getClass();
        this.mEdgeEffectFactory = c32Var;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean z) {
        this.mHasFixedSize = z;
    }

    public void setItemAnimator(n nVar) {
        n nVar2 = this.mItemAnimator;
        if (nVar2 != null) {
            nVar2.endAnimations();
            this.mItemAnimator.setListener(null);
        }
        this.mItemAnimator = nVar;
        if (nVar != null) {
            nVar.setListener(this.mItemAnimatorListener);
        }
    }

    public void setItemViewCacheSize(int i2) {
        s sVar = this.mRecycler;
        sVar.f1508 = i2;
        sVar.m2533();
    }

    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(r rVar) {
        RecyclerView recyclerView;
        if (rVar != this.mLayout) {
            stopScroll();
            if (this.mLayout != null) {
                n nVar = this.mItemAnimator;
                if (nVar != null) {
                    nVar.endAnimations();
                }
                this.mLayout.removeAndRecycleAllViews(this.mRecycler);
                this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
                this.mRecycler.m2541();
                if (this.mIsAttached) {
                    this.mLayout.dispatchDetachedFromWindow(this, this.mRecycler);
                }
                this.mLayout.setRecyclerView(null);
                this.mLayout = null;
            } else {
                this.mRecycler.m2541();
            }
            b bVar = this.mChildHelper;
            bVar.f1467.m5418();
            ArrayList arrayList = bVar.f1469;
            int size = arrayList.size();
            while (true) {
                size--;
                recyclerView = bVar.f1468.f15532;
                if (size < 0) {
                    break;
                }
                y childViewHolderInt = getChildViewHolderInt((View) arrayList.get(size));
                if (childViewHolderInt != null) {
                    childViewHolderInt.onLeftHiddenState(recyclerView);
                }
                arrayList.remove(size);
            }
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                recyclerView.dispatchChildDetached(childAt);
                childAt.clearAnimation();
            }
            recyclerView.removeAllViews();
            this.mLayout = rVar;
            if (rVar != null) {
                if (rVar.mRecyclerView != null) {
                    StringBuilder sb = new StringBuilder("LayoutManager ");
                    sb.append(rVar);
                    sb.append(" is already attached to a RecyclerView:");
                    jk.m6316(vs1.m9736(rVar.mRecyclerView, sb));
                    return;
                }
                rVar.setRecyclerView(this);
                if (this.mIsAttached) {
                    this.mLayout.dispatchAttachedToWindow(this);
                }
            }
            this.mRecycler.m2533();
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            jk.m6316("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        yo1 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f16912) {
            ViewGroup viewGroup = scrollingChildHelper.f16915;
            u53 u53Var = i63.f7043;
            z53.m10319(viewGroup);
        }
        scrollingChildHelper.f16912 = z;
    }

    public void setOnFlingListener(j32 j32Var) {
        this.mOnFlingListener = j32Var;
    }

    public void setOnScrollListener(l32 l32Var) {
        this.mScrollListener = l32Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.mPreserveFocusAfterLayout = z;
    }

    public void setRecycledViewPool(n32 n32Var) {
        s sVar = this.mRecycler;
        RecyclerView recyclerView = sVar.f1512;
        sVar.m2540(recyclerView.mAdapter, false);
        if (sVar.f1511 != null) {
            r1.f9978--;
        }
        sVar.f1511 = n32Var;
        if (n32Var != null && recyclerView.getAdapter() != null) {
            sVar.f1511.f9978++;
        }
        sVar.m2539();
    }

    public void setRecyclerListener(o32 o32Var) {
    }

    public void setScrollState(int i2) {
        if (i2 != this.mScrollState) {
            if (sVerboseLoggingEnabled) {
                new Exception();
            }
            this.mScrollState = i2;
            if (i2 != 2) {
                x xVar = this.mViewFlinger;
                xVar.f1526.removeCallbacks(xVar);
                xVar.f1530.abortAnimation();
                r rVar = this.mLayout;
                if (rVar != null) {
                    rVar.stopSmoothScroller();
                }
            }
            dispatchOnScrollStateChanged(i2);
        }
    }

    public void setScrollingTouchSlop(int i2) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.mTouchSlop = i2 != 1 ? viewConfiguration.getScaledTouchSlop() : viewConfiguration.getScaledPagingTouchSlop();
    }

    public void setViewCacheExtension(t32 t32Var) {
        this.mRecycler.getClass();
    }

    public boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (!isComputingLayout()) {
            return false;
        }
        int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
        this.mEatenAccessibilityChangeFlags |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        return true;
    }

    public void smoothScrollBy(int i2, int i3) {
        smoothScrollBy(i2, i3, null);
    }

    public void smoothScrollBy(int i2, int i3, Interpolator interpolator) {
        smoothScrollBy(i2, i3, interpolator, Integer.MIN_VALUE);
    }

    public void smoothScrollBy(int i2, int i3, Interpolator interpolator, int i4) {
        smoothScrollBy(i2, i3, interpolator, i4, false);
    }

    public void smoothScrollBy(int i2, int i3, Interpolator interpolator, int i4, boolean z) {
        r rVar = this.mLayout;
        if (rVar == null || this.mLayoutSuppressed) {
            return;
        }
        if (!rVar.canScrollHorizontally()) {
            i2 = 0;
        }
        if (!this.mLayout.canScrollVertically()) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        if (i4 != Integer.MIN_VALUE && i4 <= 0) {
            scrollBy(i2, i3);
            return;
        }
        if (z) {
            int i5 = i2 != 0 ? 1 : 0;
            if (i3 != 0) {
                i5 |= 2;
            }
            startNestedScroll(i5, 1);
        }
        this.mViewFlinger.m2549(i2, i3, interpolator, i4);
    }

    public void smoothScrollToPosition(int i2) {
        r rVar;
        if (this.mLayoutSuppressed || (rVar = this.mLayout) == null) {
            return;
        }
        rVar.smoothScrollToPosition(this, this.mState, i2);
    }

    public void startInterceptRequestLayout() {
        int i2 = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = i2;
        if (i2 != 1 || this.mLayoutSuppressed) {
            return;
        }
        this.mLayoutWasDefered = false;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().m10167(i2, 0);
    }

    public boolean startNestedScroll(int i2, int i3) {
        return getScrollingChildHelper().m10167(i2, i3);
    }

    public void stopInterceptRequestLayout(boolean z) {
        int i2 = this.mInterceptRequestLayoutDepth;
        if (i2 < 1) {
            if (sDebugAssertionsEnabled) {
                jk.m6318(vs1.m9736(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
                return;
            } else {
                this.mInterceptRequestLayoutDepth = 1;
                i2 = 1;
            }
        }
        if (!z && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if (i2 == 1) {
            if (z && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().m10168(0);
    }

    public void stopNestedScroll(int i2) {
        getScrollingChildHelper().m10168(i2);
    }

    public void stopScroll() {
        setScrollState(0);
        x xVar = this.mViewFlinger;
        xVar.f1526.removeCallbacks(xVar);
        xVar.f1530.abortAnimation();
        r rVar = this.mLayout;
        if (rVar != null) {
            rVar.stopSmoothScroller();
        }
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.mLayoutSuppressed) {
            assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.mLayoutSuppressed = true;
                this.mIgnoreMotionEventTillDown = true;
                stopScroll();
                return;
            }
            this.mLayoutSuppressed = false;
            if (this.mLayoutWasDefered && this.mLayout != null && this.mAdapter != null) {
                requestLayout();
            }
            this.mLayoutWasDefered = false;
        }
    }

    public void swapAdapter(m mVar, boolean z) {
        setLayoutFrozen(false);
        m2422(mVar, true, z);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void viewRangeUpdate(int i2, int i3, Object obj) {
        int i4;
        int i5;
        int m2481 = this.mChildHelper.m2481();
        int i6 = i3 + i2;
        for (int i7 = 0; i7 < m2481; i7++) {
            View m2480 = this.mChildHelper.m2480(i7);
            y childViewHolderInt = getChildViewHolderInt(m2480);
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && (i5 = childViewHolderInt.mPosition) >= i2 && i5 < i6) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                ((LayoutParams) m2480.getLayoutParams()).mInsetsDirty = true;
            }
        }
        s sVar = this.mRecycler;
        ArrayList arrayList = sVar.f1515;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            y yVar = (y) arrayList.get(size);
            if (yVar != null && (i4 = yVar.mPosition) >= i2 && i4 < i6) {
                yVar.addFlags(2);
                sVar.m2538(size);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۥۡ۬ۗ */
    public final void m2416(int i2) {
        boolean canScrollHorizontally = this.mLayout.canScrollHorizontally();
        int i3 = canScrollHorizontally;
        if (this.mLayout.canScrollVertically()) {
            i3 = (canScrollHorizontally ? 1 : 0) | 2;
        }
        startNestedScroll(i3, i2);
    }

    /* renamed from: ۦۖۘ */
    public final int m2417(float f, int i2) {
        EdgeEffect edgeEffect;
        float m3778;
        EdgeEffect edgeEffect2;
        float width = f / getWidth();
        float height = i2 / getHeight();
        EdgeEffect edgeEffect3 = this.mTopGlow;
        float f2 = 0.0f;
        if (edgeEffect3 == null || bd3.O(edgeEffect3) == 0.0f) {
            EdgeEffect edgeEffect4 = this.mBottomGlow;
            if (edgeEffect4 != null && bd3.O(edgeEffect4) != 0.0f) {
                boolean canScrollVertically = canScrollVertically(1);
                edgeEffect = this.mBottomGlow;
                if (!canScrollVertically) {
                    m3778 = bd3.m3778(edgeEffect, height, 1.0f - width);
                    if (bd3.O(this.mBottomGlow) == 0.0f) {
                        edgeEffect2 = this.mBottomGlow;
                        edgeEffect2.onRelease();
                    }
                    f2 = m3778;
                }
                edgeEffect.onRelease();
            }
            return Math.round(f2 * getHeight());
        }
        boolean canScrollVertically2 = canScrollVertically(-1);
        edgeEffect = this.mTopGlow;
        if (!canScrollVertically2) {
            m3778 = -bd3.m3778(edgeEffect, -height, width);
            if (bd3.O(this.mTopGlow) == 0.0f) {
                edgeEffect2 = this.mTopGlow;
                edgeEffect2.onRelease();
            }
            f2 = m3778;
        }
        edgeEffect.onRelease();
        invalidate();
        return Math.round(f2 * getHeight());
    }

    /* renamed from: ۦۖۙ */
    public final void m2418(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.mInsetsDirty) {
                Rect rect = layoutParams2.mDecorInsets;
                Rect rect2 = this.mTempRect;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            offsetRectIntoDescendantCoords(view, this.mTempRect);
        }
        this.mLayout.requestChildRectangleOnScreen(this, view, this.mTempRect, !this.mFirstLayoutComplete, view2 == null);
    }

    /* renamed from: ۦۖۚ */
    public final void m2419() {
        boolean z;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.mLeftGlow.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.mTopGlow;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mRightGlow;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.mBottomGlow.isFinished();
        }
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    /* renamed from: ۦۖۛ */
    public final int m2420(float f, int i2) {
        EdgeEffect edgeEffect;
        float m3778;
        EdgeEffect edgeEffect2;
        float height = f / getHeight();
        float width = i2 / getWidth();
        EdgeEffect edgeEffect3 = this.mLeftGlow;
        float f2 = 0.0f;
        if (edgeEffect3 == null || bd3.O(edgeEffect3) == 0.0f) {
            EdgeEffect edgeEffect4 = this.mRightGlow;
            if (edgeEffect4 != null && bd3.O(edgeEffect4) != 0.0f) {
                boolean canScrollHorizontally = canScrollHorizontally(1);
                edgeEffect = this.mRightGlow;
                if (!canScrollHorizontally) {
                    m3778 = bd3.m3778(edgeEffect, width, height);
                    if (bd3.O(this.mRightGlow) == 0.0f) {
                        edgeEffect2 = this.mRightGlow;
                        edgeEffect2.onRelease();
                    }
                    f2 = m3778;
                }
                edgeEffect.onRelease();
            }
            return Math.round(f2 * getWidth());
        }
        boolean canScrollHorizontally2 = canScrollHorizontally(-1);
        edgeEffect = this.mLeftGlow;
        if (!canScrollHorizontally2) {
            m3778 = -bd3.m3778(edgeEffect, -width, 1.0f - height);
            if (bd3.O(this.mLeftGlow) == 0.0f) {
                edgeEffect2 = this.mLeftGlow;
                edgeEffect2.onRelease();
            }
            f2 = m3778;
        }
        edgeEffect.onRelease();
        invalidate();
        return Math.round(f2 * getWidth());
    }

    /* renamed from: ۦۖۜ */
    public final boolean m2421(EdgeEffect edgeEffect, int i2, int i3) {
        if (i2 > 0) {
            return true;
        }
        float O = bd3.O(edgeEffect) * i3;
        double log = Math.log((Math.abs(-i2) * INFLEXION) / (this.mPhysicalCoef * SCROLL_FRICTION));
        double d = DECELERATION_RATE;
        return ((float) (Math.exp((d / (d - 1.0d)) * log) * ((double) (this.mPhysicalCoef * SCROLL_FRICTION)))) < O;
    }

    /* renamed from: ۦۖ۟ */
    public final void m2422(m mVar, boolean z, boolean z2) {
        m mVar2 = this.mAdapter;
        if (mVar2 != null) {
            mVar2.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if (!z || z2) {
            removeAndRecycleViews();
        }
        a aVar = this.mAdapterHelper;
        aVar.m2457(aVar.f1460);
        aVar.m2457(aVar.f1462);
        aVar.f1458 = 0;
        m mVar3 = this.mAdapter;
        this.mAdapter = mVar;
        if (mVar != null) {
            mVar.registerAdapterDataObserver(this.mObserver);
            mVar.onAttachedToRecyclerView(this);
        }
        r rVar = this.mLayout;
        if (rVar != null) {
            rVar.onAdapterChanged(mVar3, this.mAdapter);
        }
        s sVar = this.mRecycler;
        m mVar4 = this.mAdapter;
        sVar.m2541();
        sVar.m2540(mVar3, true);
        n32 m2536 = sVar.m2536();
        if (mVar3 != null) {
            m2536.f9978--;
        }
        if (!z && m2536.f9978 == 0) {
            m2536.m7459();
        }
        if (mVar4 != null) {
            m2536.f9978++;
        } else {
            m2536.getClass();
        }
        sVar.m2539();
        this.mState.f12697 = true;
    }

    /* renamed from: ۦۖ۠ */
    public final boolean m2423(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.mOnItemTouchListeners.size();
        for (int i2 = 0; i2 < size; i2++) {
            k32 k32Var = this.mOnItemTouchListeners.get(i2);
            if (k32Var.onInterceptTouchEvent(this, motionEvent) && action != 3) {
                this.mInterceptingOnItemTouchListener = k32Var;
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۖۡ */
    public final void m2424(int[] iArr) {
        int m2475 = this.mChildHelper.m2475();
        if (m2475 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < m2475; i4++) {
            y childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m2477(i4));
            if (!childViewHolderInt.shouldIgnore()) {
                int layoutPosition = childViewHolderInt.getLayoutPosition();
                if (layoutPosition < i2) {
                    i2 = layoutPosition;
                }
                if (layoutPosition > i3) {
                    i3 = layoutPosition;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    /* renamed from: ۦۖۢ */
    public final void m2425() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.m8760(6);
        this.mAdapterHelper.m2468();
        this.mState.f12696 = this.mAdapter.getItemCount();
        this.mState.f12705 = 0;
        if (this.mPendingSavedState != null && this.mAdapter.canRestoreState()) {
            Parcelable parcelable = this.mPendingSavedState.f1420;
            if (parcelable != null) {
                this.mLayout.onRestoreInstanceState(parcelable);
            }
            this.mPendingSavedState = null;
        }
        r32 r32Var = this.mState;
        r32Var.f12701 = false;
        this.mLayout.onLayoutChildren(this.mRecycler, r32Var);
        r32 r32Var2 = this.mState;
        r32Var2.f12697 = false;
        r32Var2.f12700 = r32Var2.f12700 && this.mItemAnimator != null;
        r32Var2.f12698 = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    /* renamed from: ۦۖۤ */
    public final void m2426(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i2);
            int x = (int) (motionEvent.getX(i2) + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y = (int) (motionEvent.getY(i2) + 0.5f);
            this.mLastTouchY = y;
            this.mInitialTouchY = y;
        }
    }

    /* renamed from: ۦۖۥ */
    public final void m2427() {
        boolean z;
        boolean z2 = false;
        if (this.mDataSetHasChangedAfterLayout) {
            a aVar = this.mAdapterHelper;
            aVar.m2457(aVar.f1460);
            aVar.m2457(aVar.f1462);
            aVar.f1458 = 0;
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.onItemsChanged(this);
            }
        }
        boolean z3 = this.mItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations();
        a aVar2 = this.mAdapterHelper;
        if (z3) {
            aVar2.m2463();
        } else {
            aVar2.m2468();
        }
        boolean z4 = this.mItemsAddedOrRemoved || this.mItemsChanged;
        this.mState.f12700 = this.mFirstLayoutComplete && this.mItemAnimator != null && ((z = this.mDataSetHasChangedAfterLayout) || z4 || this.mLayout.mRequestedSimpleAnimations) && (!z || this.mAdapter.hasStableIds());
        r32 r32Var = this.mState;
        if (r32Var.f12700 && z4 && !this.mDataSetHasChangedAfterLayout && this.mItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations()) {
            z2 = true;
        }
        r32Var.f12694 = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖۦ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m2428(int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        float f;
        float f2;
        r rVar = this.mLayout;
        if (rVar == null || this.mLayoutSuppressed) {
            return false;
        }
        boolean canScrollHorizontally = rVar.canScrollHorizontally();
        boolean canScrollVertically = this.mLayout.canScrollVertically();
        if (!canScrollHorizontally || Math.abs(i2) < i4) {
            i2 = 0;
        }
        if (!canScrollVertically || Math.abs(i3) < i4) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return false;
        }
        if (i2 != 0) {
            EdgeEffect edgeEffect = this.mLeftGlow;
            if (edgeEffect == null || bd3.O(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.mRightGlow;
                if (edgeEffect2 != null && bd3.O(edgeEffect2) != 0.0f) {
                    if (m2421(this.mRightGlow, i2, getWidth())) {
                        this.mRightGlow.onAbsorb(i2);
                        i2 = 0;
                    }
                    i6 = 0;
                }
            } else {
                int i8 = -i2;
                if (m2421(this.mLeftGlow, i8, getWidth())) {
                    this.mLeftGlow.onAbsorb(i8);
                    i2 = 0;
                }
                i6 = 0;
            }
            if (i3 != 0) {
                EdgeEffect edgeEffect3 = this.mTopGlow;
                if (edgeEffect3 == null || bd3.O(edgeEffect3) == 0.0f) {
                    EdgeEffect edgeEffect4 = this.mBottomGlow;
                    if (edgeEffect4 != null && bd3.O(edgeEffect4) != 0.0f) {
                        if (m2421(this.mBottomGlow, i3, getHeight())) {
                            this.mBottomGlow.onAbsorb(i3);
                            i3 = 0;
                        }
                        i7 = 0;
                    }
                } else {
                    int i9 = -i3;
                    if (m2421(this.mTopGlow, i9, getHeight())) {
                        this.mTopGlow.onAbsorb(i9);
                        i3 = 0;
                    }
                    i7 = 0;
                }
                if (i2 == 0 || i3 != 0) {
                    int i10 = -i5;
                    i2 = Math.max(i10, Math.min(i2, i5));
                    i3 = Math.max(i10, Math.min(i3, i5));
                    m2416(1);
                    this.mViewFlinger.m2548(i2, i3);
                }
                if (i6 == 0 || i7 != 0) {
                    f = i6;
                    f2 = i7;
                    if (dispatchNestedPreFling(f, f2)) {
                        return false;
                    }
                    boolean z = canScrollHorizontally || canScrollVertically;
                    dispatchNestedFling(f, f2, z);
                    j32 j32Var = this.mOnFlingListener;
                    if (j32Var == null || !j32Var.onFling(i6, i7)) {
                        if (!z) {
                            return false;
                        }
                        m2416(1);
                        int i11 = -i5;
                        this.mViewFlinger.m2548(Math.max(i11, Math.min(i6, i5)), Math.max(i11, Math.min(i7, i5)));
                    }
                } else if (i2 == 0 && i3 == 0) {
                    return false;
                }
                return true;
            }
            i7 = i3;
            i3 = 0;
            if (i2 == 0) {
            }
            int i102 = -i5;
            i2 = Math.max(i102, Math.min(i2, i5));
            i3 = Math.max(i102, Math.min(i3, i5));
            m2416(1);
            this.mViewFlinger.m2548(i2, i3);
            if (i6 == 0) {
            }
            f = i6;
            f2 = i7;
            if (dispatchNestedPreFling(f, f2)) {
            }
        }
        i6 = i2;
        i2 = 0;
        if (i3 != 0) {
        }
        i7 = i3;
        i3 = 0;
        if (i2 == 0) {
        }
        int i1022 = -i5;
        i2 = Math.max(i1022, Math.min(i2, i5));
        i3 = Math.max(i1022, Math.min(i3, i5));
        m2416(1);
        this.mViewFlinger.m2548(i2, i3);
        if (i6 == 0) {
        }
        f = i6;
        f2 = i7;
        if (dispatchNestedPreFling(f, f2)) {
        }
    }

    /* renamed from: ۦۖۧ */
    public final void m2429(int i2, int i3, MotionEvent motionEvent) {
        float y;
        float x;
        r rVar = this.mLayout;
        if (rVar == null || this.mLayoutSuppressed) {
            return;
        }
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean canScrollHorizontally = rVar.canScrollHorizontally();
        boolean canScrollVertically = this.mLayout.canScrollVertically();
        int i4 = canScrollVertically ? (canScrollHorizontally ? 1 : 0) | 2 : canScrollHorizontally ? 1 : 0;
        if (motionEvent == null) {
            y = getHeight() / 2.0f;
            x = getWidth() / 2.0f;
        } else {
            y = motionEvent.getY();
            x = motionEvent.getX();
        }
        int m2420 = i2 - m2420(y, i2);
        int m2417 = i3 - m2417(x, i3);
        startNestedScroll(i4, 1);
        if (dispatchNestedPreScroll(canScrollHorizontally ? m2420 : 0, canScrollVertically ? m2417 : 0, this.mReusableIntPair, this.mScrollOffset, 1)) {
            int[] iArr2 = this.mReusableIntPair;
            m2420 -= iArr2[0];
            m2417 -= iArr2[1];
        }
        scrollByInternal(canScrollHorizontally ? m2420 : 0, canScrollVertically ? m2417 : 0, motionEvent, 1);
        d dVar = this.mGapWorker;
        if (dVar != null && (m2420 != 0 || m2417 != 0)) {
            dVar.m2497(this, m2420, m2417);
        }
        stopNestedScroll(1);
    }

    /* renamed from: ۦۖ۫ */
    public final void m2430(y yVar) {
        View view = yVar.itemView;
        boolean z = view.getParent() == this;
        this.mRecycler.m2534(getChildViewHolder(view));
        boolean isTmpDetached = yVar.isTmpDetached();
        b bVar = this.mChildHelper;
        if (isTmpDetached) {
            bVar.m2482(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            bVar.m2483(view, -1, true);
            return;
        }
        int indexOfChild = bVar.f1468.f15532.indexOfChild(view);
        if (indexOfChild < 0) {
            vk0.m9707(view, "view is not a child, cannot hide ");
        } else {
            bVar.f1467.m5419(indexOfChild);
            bVar.m2478(view);
        }
    }

    /* renamed from: ۦۖ۬ */
    public final void m2431() {
        p63 p63Var;
        this.mState.m8760(1);
        fillRemainingScrollValues(this.mState);
        this.mState.f12699 = false;
        startInterceptRequestLayout();
        r63 r63Var = this.mViewInfoStore;
        r63Var.f12773.clear();
        r63Var.f12772.m8802();
        onEnterLayoutOrScroll();
        m2427();
        View focusedChild = (this.mPreserveFocusAfterLayout && hasFocus() && this.mAdapter != null) ? getFocusedChild() : null;
        y findContainingViewHolder = focusedChild != null ? findContainingViewHolder(focusedChild) : null;
        r32 r32Var = this.mState;
        if (findContainingViewHolder == null) {
            r32Var.f12692 = -1L;
            r32Var.f12695 = -1;
            r32Var.f12693 = -1;
        } else {
            r32Var.f12692 = this.mAdapter.hasStableIds() ? findContainingViewHolder.getItemId() : -1L;
            this.mState.f12695 = this.mDataSetHasChangedAfterLayout ? -1 : findContainingViewHolder.isRemoved() ? findContainingViewHolder.mOldPosition : findContainingViewHolder.getAbsoluteAdapterPosition();
            r32 r32Var2 = this.mState;
            View view = findContainingViewHolder.itemView;
            int id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    id = view.getId();
                }
            }
            r32Var2.f12693 = id;
        }
        r32 r32Var3 = this.mState;
        r32Var3.f12702 = r32Var3.f12700 && this.mItemsChanged;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        r32Var3.f12701 = r32Var3.f12694;
        r32Var3.f12696 = this.mAdapter.getItemCount();
        m2424(this.mMinMaxLayoutPositions);
        if (this.mState.f12700) {
            int m2475 = this.mChildHelper.m2475();
            for (int i2 = 0; i2 < m2475; i2++) {
                y childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m2477(i2));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.hasStableIds())) {
                    f32 recordPreLayoutInformation = this.mItemAnimator.recordPreLayoutInformation(this.mState, childViewHolderInt, n.buildAdapterChangeFlagsForAnimations(childViewHolderInt), childViewHolderInt.getUnmodifiedPayloads());
                    df2 df2Var = this.mViewInfoStore.f12773;
                    p63 p63Var2 = (p63) df2Var.get(childViewHolderInt);
                    if (p63Var2 == null) {
                        p63Var2 = p63.m8074();
                        df2Var.put(childViewHolderInt, p63Var2);
                    }
                    p63Var2.f11540 = recordPreLayoutInformation;
                    p63Var2.f11541 |= 4;
                    if (this.mState.f12702 && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        this.mViewInfoStore.f12772.m8800(getChangedHolderKey(childViewHolderInt), childViewHolderInt);
                    }
                }
            }
        }
        if (this.mState.f12694) {
            saveOldPositions();
            r32 r32Var4 = this.mState;
            boolean z = r32Var4.f12697;
            r32Var4.f12697 = false;
            this.mLayout.onLayoutChildren(this.mRecycler, r32Var4);
            this.mState.f12697 = z;
            for (int i3 = 0; i3 < this.mChildHelper.m2475(); i3++) {
                y childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.m2477(i3));
                if (!childViewHolderInt2.shouldIgnore() && ((p63Var = (p63) this.mViewInfoStore.f12773.get(childViewHolderInt2)) == null || (p63Var.f11541 & 4) == 0)) {
                    int buildAdapterChangeFlagsForAnimations = n.buildAdapterChangeFlagsForAnimations(childViewHolderInt2);
                    boolean hasAnyOfTheFlags = childViewHolderInt2.hasAnyOfTheFlags(8192);
                    if (!hasAnyOfTheFlags) {
                        buildAdapterChangeFlagsForAnimations |= 4096;
                    }
                    f32 recordPreLayoutInformation2 = this.mItemAnimator.recordPreLayoutInformation(this.mState, childViewHolderInt2, buildAdapterChangeFlagsForAnimations, childViewHolderInt2.getUnmodifiedPayloads());
                    if (hasAnyOfTheFlags) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, recordPreLayoutInformation2);
                    } else {
                        df2 df2Var2 = this.mViewInfoStore.f12773;
                        p63 p63Var3 = (p63) df2Var2.get(childViewHolderInt2);
                        if (p63Var3 == null) {
                            p63Var3 = p63.m8074();
                            df2Var2.put(childViewHolderInt2, p63Var3);
                        }
                        p63Var3.f11541 |= 2;
                        p63Var3.f11540 = recordPreLayoutInformation2;
                    }
                }
            }
        }
        clearOldPositions();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.f12698 = 2;
    }
}
