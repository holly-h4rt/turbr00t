package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.core.content.ContextCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.flexbox.FlexItem;
import i.a1;
import i.a63;
import i.ab2;
import i.ac3;
import i.i63;
import i.j21;
import i.jk;
import i.jw0;
import i.l50;
import i.l63;
import i.n1;
import i.p02;
import i.u53;
import i.uc0;
import i.vc0;
import i.wc0;
import i.y0;
import i.y1;
import i.z53;
import i.z80;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.drawerlayout.widget.DrawerLayout";
    private static final boolean ALLOW_EDGE_LOCK = false;
    private static final boolean CHILDREN_DISALLOW_INTERCEPT = true;
    private static final int DEFAULT_SCRIM_COLOR = -1728053248;
    public static final int LOCK_MODE_LOCKED_CLOSED = 1;
    public static final int LOCK_MODE_LOCKED_OPEN = 2;
    public static final int LOCK_MODE_UNDEFINED = 3;
    public static final int LOCK_MODE_UNLOCKED = 0;
    private static final int MIN_DRAWER_MARGIN = 64;
    private static final int MIN_FLING_VELOCITY = 400;
    private static final int PEEK_DELAY = 160;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "DrawerLayout";
    private static final float TOUCH_SLOP_SENSITIVITY = 1.0f;
    private final y1 mActionDismiss;
    private OnBackInvokedCallback mBackInvokedCallback;
    private OnBackInvokedDispatcher mBackInvokedDispatcher;
    private final vc0 mChildAccessibilityDelegate;
    private Rect mChildHitRect;
    private Matrix mChildInvertedMatrix;
    private boolean mChildrenCanceledTouch;
    private boolean mDrawStatusBarBackground;
    private float mDrawerElevation;
    private int mDrawerState;
    private boolean mFirstLayout;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private ac3 mLastInsets;
    private final c mLeftCallback;
    private final l63 mLeftDragger;
    private wc0 mListener;
    private List<wc0> mListeners;
    private int mLockModeEnd;
    private int mLockModeLeft;
    private int mLockModeRight;
    private int mLockModeStart;
    private final int mMinDrawerMargin;
    private final ArrayList<View> mNonDrawerViews;
    private final c mRightCallback;
    private final l63 mRightDragger;
    private int mScrimColor;
    private float mScrimOpacity;
    private final Paint mScrimPaint;
    private Drawable mShadowEnd;
    private Drawable mShadowLeft;
    private Drawable mShadowLeftResolved;
    private Drawable mShadowRight;
    private Drawable mShadowRightResolved;
    private Drawable mShadowStart;
    private Drawable mStatusBarBackground;
    private CharSequence mTitleLeft;
    private CharSequence mTitleRight;
    private static final int[] THEME_ATTRS = {R.attr.colorPrimaryDark};
    static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};
    static final boolean CAN_HIDE_DESCENDANTS = true;
    private static final boolean SET_DRAWER_SHADOW_FROM_ELEVATION = true;
    private static final boolean sEdgeSizeUsingSystemGestureInsets = true;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: ۦۖۢ, reason: contains not printable characters */
        public int f1077;

        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        public float f1078;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public int f1079;

        /* renamed from: ۦۖ۬, reason: contains not printable characters */
        public boolean f1080;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1079 = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.LAYOUT_ATTRS);
            this.f1079 = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
        public int f1081;

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f1082;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public int f1083;

        /* renamed from: ۦۖۜ, reason: contains not printable characters */
        public int f1084;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public int f1085;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1082 = 0;
            this.f1082 = parcel.readInt();
            this.f1083 = parcel.readInt();
            this.f1085 = parcel.readInt();
            this.f1084 = parcel.readInt();
            this.f1081 = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f1082);
            parcel.writeInt(this.f1083);
            parcel.writeInt(this.f1085);
            parcel.writeInt(this.f1084);
            parcel.writeInt(this.f1081);
        }
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.turbr00t.idm.R.attr.drawerLayoutStyle);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.vc0, i.y0] */
    public DrawerLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mChildAccessibilityDelegate = new y0();
        this.mScrimColor = DEFAULT_SCRIM_COLOR;
        this.mScrimPaint = new Paint();
        this.mFirstLayout = true;
        this.mLockModeLeft = 3;
        this.mLockModeRight = 3;
        this.mLockModeStart = 3;
        this.mLockModeEnd = 3;
        this.mShadowStart = null;
        this.mShadowEnd = null;
        this.mShadowLeft = null;
        this.mShadowRight = null;
        this.mActionDismiss = new z80(this, 7);
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.mMinDrawerMargin = (int) ((64.0f * f) + 0.5f);
        float f2 = f * 400.0f;
        c cVar = new c(this, 3);
        this.mLeftCallback = cVar;
        c cVar2 = new c(this, 5);
        this.mRightCallback = cVar2;
        l63 m6686 = l63.m6686(this, 1.0f, cVar);
        this.mLeftDragger = m6686;
        m6686.f8823 = 1;
        m6686.f8827 = f2;
        cVar.f1089 = m6686;
        l63 m66862 = l63.m6686(this, 1.0f, cVar2);
        this.mRightDragger = m66862;
        m66862.f8823 = 2;
        m66862.f8827 = f2;
        cVar2.f1089 = m66862;
        setFocusableInTouchMode(true);
        u53 u53Var = i63.f7043;
        setImportantForAccessibility(1);
        i63.m6030(this, new a(this));
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            z53.m10315(this, new l50(14));
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(THEME_ATTRS);
            try {
                this.mStatusBarBackground = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, p02.f11437, i2, 0);
        try {
            this.mDrawerElevation = obtainStyledAttributes2.hasValue(0) ? obtainStyledAttributes2.getDimension(0, 0.0f) : getResources().getDimension(com.turbr00t.idm.R.dimen.def_drawer_elevation);
            obtainStyledAttributes2.recycle();
            this.mNonDrawerViews = new ArrayList<>();
        } catch (Throwable th) {
            obtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public static String gravityToString(int i2) {
        return (i2 & 3) == 3 ? "LEFT" : (i2 & 5) == 5 ? "RIGHT" : Integer.toHexString(i2);
    }

    public static boolean includeChildForAccessibility(View view) {
        u53 u53Var = i63.f7043;
        return (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) ? false : true;
    }

    public void addDrawerListener(wc0 wc0Var) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList();
        }
        this.mListeners.add(wc0Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        if (getDescendantFocusability() != 393216) {
            int childCount = getChildCount();
            boolean z = false;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (!isDrawerView(childAt)) {
                    this.mNonDrawerViews.add(childAt);
                } else if (isDrawerOpen(childAt)) {
                    childAt.addFocusables(arrayList, i2, i3);
                    z = true;
                }
            }
            if (!z) {
                int size = this.mNonDrawerViews.size();
                for (int i5 = 0; i5 < size; i5++) {
                    View view = this.mNonDrawerViews.get(i5);
                    if (view.getVisibility() == 0) {
                        view.addFocusables(arrayList, i2, i3);
                    }
                }
            }
            this.mNonDrawerViews.clear();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        int i3;
        super.addView(view, i2, layoutParams);
        if (findOpenDrawer() != null || isDrawerView(view)) {
            u53 u53Var = i63.f7043;
            i3 = 4;
        } else {
            u53 u53Var2 = i63.f7043;
            i3 = 1;
        }
        view.setImportantForAccessibility(i3);
        if (CAN_HIDE_DESCENDANTS) {
            return;
        }
        i63.m6030(view, this.mChildAccessibilityDelegate);
    }

    public void cancelChildViewTouch() {
        if (this.mChildrenCanceledTouch) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            getChildAt(i2).dispatchTouchEvent(obtain);
        }
        obtain.recycle();
        this.mChildrenCanceledTouch = true;
    }

    public boolean checkDrawerViewAbsoluteGravity(View view, int i2) {
        return (getDrawerViewAbsoluteGravity(view) & i2) == i2;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    public void close() {
        closeDrawer(8388611);
    }

    public void closeDrawer(int i2) {
        closeDrawer(i2, true);
    }

    public void closeDrawer(int i2, boolean z) {
        View findDrawerWithGravity = findDrawerWithGravity(i2);
        if (findDrawerWithGravity != null) {
            closeDrawer(findDrawerWithGravity, z);
        } else {
            ab2.m3406(gravityToString(i2), "No drawer view found with gravity ");
        }
    }

    public void closeDrawer(View view) {
        closeDrawer(view, true);
    }

    public void closeDrawer(View view, boolean z) {
        l63 l63Var;
        int width;
        if (!isDrawerView(view)) {
            jw0.m6366(view, "View ", " is not a sliding drawer");
            return;
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.mFirstLayout) {
            layoutParams.f1078 = 0.0f;
            layoutParams.f1077 = 0;
        } else if (z) {
            layoutParams.f1077 |= 4;
            if (checkDrawerViewAbsoluteGravity(view, 3)) {
                l63Var = this.mLeftDragger;
                width = -view.getWidth();
            } else {
                l63Var = this.mRightDragger;
                width = getWidth();
            }
            l63Var.m6706(view, width, view.getTop());
        } else {
            moveDrawerToOffset(view, 0.0f);
            updateDrawerState(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    public void closeDrawers() {
        closeDrawers(false);
    }

    public void closeDrawers(boolean z) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (isDrawerView(childAt) && (!z || layoutParams.f1080)) {
                z2 |= checkDrawerViewAbsoluteGravity(childAt, 3) ? this.mLeftDragger.m6706(childAt, -childAt.getWidth(), childAt.getTop()) : this.mRightDragger.m6706(childAt, getWidth(), childAt.getTop());
                layoutParams.f1080 = false;
            }
        }
        c cVar = this.mLeftCallback;
        cVar.f1088.removeCallbacks(cVar.f1091);
        c cVar2 = this.mRightCallback;
        cVar2.f1088.removeCallbacks(cVar2.f1091);
        if (z2) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i2 = 0; i2 < childCount; i2++) {
            f = Math.max(f, ((LayoutParams) getChildAt(i2).getLayoutParams()).f1078);
        }
        this.mScrimOpacity = f;
        boolean m6700 = this.mLeftDragger.m6700();
        boolean m67002 = this.mRightDragger.m6700();
        if (m6700 || m67002) {
            u53 u53Var = i63.f7043;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean dispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.mScrimOpacity <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount != 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                Rect rect = this.mChildHitRect;
                if (rect == null) {
                    rect = new Rect();
                    this.mChildHitRect = rect;
                }
                childAt.getHitRect(rect);
                if (this.mChildHitRect.contains((int) x, (int) y) && !isContentView(childAt)) {
                    if (childAt.getMatrix().isIdentity()) {
                        float scrollX = getScrollX() - childAt.getLeft();
                        float scrollY = getScrollY() - childAt.getTop();
                        motionEvent.offsetLocation(scrollX, scrollY);
                        dispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                        motionEvent.offsetLocation(-scrollX, -scrollY);
                    } else {
                        float scrollX2 = getScrollX() - childAt.getLeft();
                        float scrollY2 = getScrollY() - childAt.getTop();
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        obtain.offsetLocation(scrollX2, scrollY2);
                        Matrix matrix = childAt.getMatrix();
                        if (!matrix.isIdentity()) {
                            Matrix matrix2 = this.mChildInvertedMatrix;
                            if (matrix2 == null) {
                                matrix2 = new Matrix();
                                this.mChildInvertedMatrix = matrix2;
                            }
                            matrix.invert(matrix2);
                            obtain.transform(this.mChildInvertedMatrix);
                        }
                        dispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(obtain);
                        obtain.recycle();
                    }
                    if (dispatchGenericMotionEvent) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void dispatchOnDrawerClosed(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f1077 & 1) == 1) {
            layoutParams.f1077 = 0;
            List<wc0> list = this.mListeners;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.mListeners.get(size).onDrawerClosed(view);
                }
            }
            m2276(view, false);
            m2274(view);
            updateBackInvokedCallbackState();
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    public void dispatchOnDrawerOpened(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f1077 & 1) == 0) {
            layoutParams.f1077 = 1;
            List<wc0> list = this.mListeners;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.mListeners.get(size).onDrawerOpened(view);
                }
            }
            m2276(view, true);
            m2274(view);
            updateBackInvokedCallbackState();
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    public void dispatchOnDrawerSlide(View view, float f) {
        List<wc0> list = this.mListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mListeners.get(size).onDrawerSlide(view, f);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        Drawable drawable;
        Drawable background;
        int height = getHeight();
        boolean isContentView = isContentView(view);
        int width = getWidth();
        int save = canvas.save();
        int i2 = 0;
        if (isContentView) {
            int childCount = getChildCount();
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && isDrawerView(childAt) && childAt.getHeight() >= height) {
                    if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i3) {
                            i3 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i3, 0, width, getHeight());
            i2 = i3;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        float f = this.mScrimOpacity;
        if (f > 0.0f && isContentView) {
            this.mScrimPaint.setColor((this.mScrimColor & FlexItem.MAX_SIZE) | (((int) ((((-16777216) & r1) >>> 24) * f)) << 24));
            canvas.drawRect(i2, 0.0f, width, getHeight(), this.mScrimPaint);
            return drawChild;
        }
        if (this.mShadowLeftResolved == null || !checkDrawerViewAbsoluteGravity(view, 3)) {
            if (this.mShadowRightResolved != null && checkDrawerViewAbsoluteGravity(view, 5)) {
                int intrinsicWidth = this.mShadowRightResolved.getIntrinsicWidth();
                int left2 = view.getLeft();
                float max = Math.max(0.0f, Math.min((getWidth() - left2) / this.mRightDragger.f8831, 1.0f));
                this.mShadowRightResolved.setBounds(left2 - intrinsicWidth, view.getTop(), left2, view.getBottom());
                this.mShadowRightResolved.setAlpha((int) (max * 255.0f));
                drawable = this.mShadowRightResolved;
            }
            return drawChild;
        }
        int intrinsicWidth2 = this.mShadowLeftResolved.getIntrinsicWidth();
        int right2 = view.getRight();
        float max2 = Math.max(0.0f, Math.min(right2 / this.mLeftDragger.f8831, 1.0f));
        this.mShadowLeftResolved.setBounds(right2, view.getTop(), intrinsicWidth2 + right2, view.getBottom());
        this.mShadowLeftResolved.setAlpha((int) (max2 * 255.0f));
        drawable = this.mShadowLeftResolved;
        drawable.draw(canvas);
        return drawChild;
    }

    public View findDrawerWithGravity(int i2) {
        u53 u53Var = i63.f7043;
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if ((getDrawerViewAbsoluteGravity(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    public View findOpenDrawer() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((((LayoutParams) childAt.getLayoutParams()).f1077 & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public View findVisibleDrawer() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (isDrawerView(childAt) && isDrawerVisible(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, androidx.drawerlayout.widget.DrawerLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.f1079 = 0;
        return marginLayoutParams;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, androidx.drawerlayout.widget.DrawerLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LayoutParams)) {
            LayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new ViewGroup.MarginLayoutParams(layoutParams);
            marginLayoutParams.f1079 = 0;
            return marginLayoutParams;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        ?? marginLayoutParams2 = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams2);
        marginLayoutParams2.f1079 = 0;
        marginLayoutParams2.f1079 = layoutParams2.f1079;
        return marginLayoutParams2;
    }

    public float getDrawerElevation() {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
            return this.mDrawerElevation;
        }
        return 0.0f;
    }

    public int getDrawerLockMode(int i2) {
        u53 u53Var = i63.f7043;
        int layoutDirection = getLayoutDirection();
        if (i2 == 3) {
            int i3 = this.mLockModeLeft;
            if (i3 != 3) {
                return i3;
            }
            int i4 = layoutDirection == 0 ? this.mLockModeStart : this.mLockModeEnd;
            if (i4 != 3) {
                return i4;
            }
        } else if (i2 == 5) {
            int i5 = this.mLockModeRight;
            if (i5 != 3) {
                return i5;
            }
            int i6 = layoutDirection == 0 ? this.mLockModeEnd : this.mLockModeStart;
            if (i6 != 3) {
                return i6;
            }
        } else if (i2 == 8388611) {
            int i7 = this.mLockModeStart;
            if (i7 != 3) {
                return i7;
            }
            int i8 = layoutDirection == 0 ? this.mLockModeLeft : this.mLockModeRight;
            if (i8 != 3) {
                return i8;
            }
        } else if (i2 == 8388613) {
            int i9 = this.mLockModeEnd;
            if (i9 != 3) {
                return i9;
            }
            int i10 = layoutDirection == 0 ? this.mLockModeRight : this.mLockModeLeft;
            if (i10 != 3) {
                return i10;
            }
        }
        return 0;
    }

    public int getDrawerLockMode(View view) {
        if (isDrawerView(view)) {
            return getDrawerLockMode(((LayoutParams) view.getLayoutParams()).f1079);
        }
        jw0.m6366(view, "View ", " is not a drawer");
        return 0;
    }

    public CharSequence getDrawerTitle(int i2) {
        u53 u53Var = i63.f7043;
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        if (absoluteGravity == 3) {
            return this.mTitleLeft;
        }
        if (absoluteGravity == 5) {
            return this.mTitleRight;
        }
        return null;
    }

    public int getDrawerViewAbsoluteGravity(View view) {
        int i2 = ((LayoutParams) view.getLayoutParams()).f1079;
        u53 u53Var = i63.f7043;
        return Gravity.getAbsoluteGravity(i2, getLayoutDirection());
    }

    public float getDrawerViewOffset(View view) {
        return ((LayoutParams) view.getLayoutParams()).f1078;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.mStatusBarBackground;
    }

    public boolean isBackInvokedCallbackRegistered() {
        return this.mBackInvokedDispatcher != null;
    }

    public boolean isContentView(View view) {
        return ((LayoutParams) view.getLayoutParams()).f1079 == 0;
    }

    public boolean isDrawerOpen(int i2) {
        View findDrawerWithGravity = findDrawerWithGravity(i2);
        if (findDrawerWithGravity != null) {
            return isDrawerOpen(findDrawerWithGravity);
        }
        return false;
    }

    public boolean isDrawerOpen(View view) {
        if (isDrawerView(view)) {
            return (((LayoutParams) view.getLayoutParams()).f1077 & 1) == 1;
        }
        jw0.m6366(view, "View ", " is not a drawer");
        return false;
    }

    public boolean isDrawerView(View view) {
        int i2 = ((LayoutParams) view.getLayoutParams()).f1079;
        u53 u53Var = i63.f7043;
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public boolean isDrawerVisible(int i2) {
        View findDrawerWithGravity = findDrawerWithGravity(i2);
        if (findDrawerWithGravity != null) {
            return isDrawerVisible(findDrawerWithGravity);
        }
        return false;
    }

    public boolean isDrawerVisible(View view) {
        if (isDrawerView(view)) {
            return ((LayoutParams) view.getLayoutParams()).f1078 > 0.0f;
        }
        jw0.m6366(view, "View ", " is not a drawer");
        return false;
    }

    public boolean isOpen() {
        return isDrawerOpen(8388611);
    }

    public void moveDrawerToOffset(View view, float f) {
        float drawerViewOffset = getDrawerViewOffset(view);
        float width = view.getWidth();
        int i2 = ((int) (width * f)) - ((int) (drawerViewOffset * width));
        if (!checkDrawerViewAbsoluteGravity(view, 3)) {
            i2 = -i2;
        }
        view.offsetLeftAndRight(i2);
        setDrawerViewOffset(view, f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
        updateBackInvokedCallbackState();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mFirstLayout = true;
        updateBackInvokedCallbackState();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.mDrawStatusBarBackground || this.mStatusBarBackground == null) {
            return;
        }
        ac3 ac3Var = this.mLastInsets;
        int m3444 = ac3Var != null ? ac3Var.m3444() : 0;
        if (m3444 > 0) {
            this.mStatusBarBackground.setBounds(0, 0, getWidth(), m3444);
            this.mStatusBarBackground.draw(canvas);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r0 != 3) goto L29;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View m6698;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        int actionMasked = motionEvent.getActionMasked();
        boolean m6705 = this.mLeftDragger.m6705(motionEvent) | this.mRightDragger.m6705(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    l63 l63Var = this.mLeftDragger;
                    float[] fArr5 = l63Var.f8834;
                    if (fArr5 != null) {
                        int length = fArr5.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                break;
                            }
                            if ((l63Var.f8828 & (1 << i2)) != 0 && (fArr = l63Var.f8834) != null && (fArr2 = l63Var.f8832) != null && (fArr3 = l63Var.f8833) != null && (fArr4 = l63Var.f8837) != null) {
                                float f = fArr3[i2] - fArr[i2];
                                float f2 = fArr4[i2] - fArr2[i2];
                                float f3 = (f2 * f2) + (f * f);
                                int i3 = l63Var.f8839;
                                if (f3 > i3 * i3) {
                                    c cVar = this.mLeftCallback;
                                    cVar.f1088.removeCallbacks(cVar.f1091);
                                    c cVar2 = this.mRightCallback;
                                    cVar2.f1088.removeCallbacks(cVar2.f1091);
                                    break;
                                }
                            }
                            i2++;
                        }
                    }
                }
                z = false;
            }
            closeDrawers(true);
            this.mChildrenCanceledTouch = false;
            z = false;
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.mInitialMotionX = x;
            this.mInitialMotionY = y;
            z = this.mScrimOpacity > 0.0f && (m6698 = this.mLeftDragger.m6698((int) x, (int) y)) != null && isContentView(m6698);
            this.mChildrenCanceledTouch = false;
        }
        if (m6705 || z) {
            return true;
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            if (((LayoutParams) getChildAt(i4).getLayoutParams()).f1080) {
                return true;
            }
        }
        return this.mChildrenCanceledTouch;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 != 4 || findVisibleDrawer() == null) {
            return super.onKeyDown(i2, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            return super.onKeyUp(i2, keyEvent);
        }
        View findVisibleDrawer = findVisibleDrawer();
        if (findVisibleDrawer != null && getDrawerLockMode(findVisibleDrawer) == 0) {
            closeDrawers();
        }
        return findVisibleDrawer != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        float f;
        float f2;
        int i6;
        int measuredHeight;
        int i7;
        int i8;
        boolean z2 = true;
        this.mInLayout = true;
        int i9 = i4 - i2;
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (isContentView(childAt)) {
                    int i11 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i11, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i11, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                        float f3 = measuredWidth;
                        f = layoutParams.f1078;
                        i6 = (-measuredWidth) + ((int) (f * f3));
                        f2 = (measuredWidth + i6) / f3;
                    } else {
                        float f4 = measuredWidth;
                        f = layoutParams.f1078;
                        f2 = (i9 - r11) / f4;
                        i6 = i9 - ((int) (f * f4));
                    }
                    boolean z3 = f2 != f ? z2 : false;
                    int i12 = layoutParams.f1079 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                    if (i12 != 16) {
                        if (i12 != 80) {
                            measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                            i7 = measuredWidth + i6;
                            i8 = measuredHeight2 + measuredHeight;
                        } else {
                            int i13 = i5 - i3;
                            measuredHeight = (i13 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight();
                            i7 = measuredWidth + i6;
                            i8 = i13 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        }
                        childAt.layout(i6, measuredHeight, i7, i8);
                    } else {
                        int i14 = i5 - i3;
                        int i15 = (i14 - measuredHeight2) / 2;
                        int i16 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i15 < i16) {
                            i15 = i16;
                        } else {
                            int i17 = i15 + measuredHeight2;
                            int i18 = i14 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i17 > i18) {
                                i15 = i18 - measuredHeight2;
                            }
                        }
                        childAt.layout(i6, i15, measuredWidth + i6, measuredHeight2 + i15);
                    }
                    if (z3) {
                        setDrawerViewOffset(childAt, f2);
                    }
                    int i19 = layoutParams.f1078 > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i19) {
                        childAt.setVisibility(i19);
                    }
                }
            }
            i10++;
            z2 = true;
        }
        if (sEdgeSizeUsingSystemGestureInsets) {
            u53 u53Var = i63.f7043;
            ac3 m3341 = a63.m3341(this);
            if (m3341 != null) {
                j21 mo9468 = m3341.f2670.mo9468();
                l63 l63Var = this.mLeftDragger;
                l63Var.f8831 = Math.max(l63Var.f8830, mo9468.f7524);
                l63 l63Var2 = this.mRightDragger;
                l63Var2.f8831 = Math.max(l63Var2.f8830, mo9468.f7525);
            }
        }
        this.mInLayout = false;
        this.mFirstLayout = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i2, int i3) {
        boolean z;
        int childCount;
        int i4;
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                jk.m6316("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
                return;
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        if (this.mLastInsets != null) {
            u53 u53Var = i63.f7043;
            if (getFitsSystemWindows()) {
                z = true;
                u53 u53Var2 = i63.f7043;
                int layoutDirection = getLayoutDirection();
                childCount = getChildCount();
                boolean z2 = false;
                boolean z3 = false;
                for (i4 = 0; i4 < childCount; i4++) {
                    View childAt = getChildAt(i4);
                    if (childAt.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                        if (z) {
                            int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.f1079, layoutDirection);
                            boolean fitsSystemWindows = childAt.getFitsSystemWindows();
                            ac3 ac3Var = this.mLastInsets;
                            if (fitsSystemWindows) {
                                if (absoluteGravity == 3) {
                                    ac3Var = ac3Var.m3443(ac3Var.m3446(), ac3Var.m3444(), 0, ac3Var.m3447());
                                } else if (absoluteGravity == 5) {
                                    ac3Var = ac3Var.m3443(0, ac3Var.m3444(), ac3Var.m3448(), ac3Var.m3447());
                                }
                                i63.m6038(childAt, ac3Var);
                            } else {
                                if (absoluteGravity == 3) {
                                    ac3Var = ac3Var.m3443(ac3Var.m3446(), ac3Var.m3444(), 0, ac3Var.m3447());
                                } else if (absoluteGravity == 5) {
                                    ac3Var = ac3Var.m3443(0, ac3Var.m3444(), ac3Var.m3448(), ac3Var.m3447());
                                }
                                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = ac3Var.m3446();
                                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ac3Var.m3444();
                                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = ac3Var.m3448();
                                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = ac3Var.m3447();
                            }
                        }
                        if (isContentView(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, 1073741824));
                        } else {
                            if (!isDrawerView(childAt)) {
                                l50.m6672(i4, childAt, " at index ", " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY", "Child ");
                                return;
                            }
                            if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
                                float m10321 = z53.m10321(childAt);
                                float f = this.mDrawerElevation;
                                if (m10321 != f) {
                                    z53.m10318(childAt, f);
                                }
                            }
                            int drawerViewAbsoluteGravity = getDrawerViewAbsoluteGravity(childAt) & 7;
                            if (drawerViewAbsoluteGravity == 3) {
                                if (z3) {
                                    throw new IllegalStateException(ab2.AnonymousClass0.m("Child drawer has absolute gravity ", gravityToString(drawerViewAbsoluteGravity), " but this DrawerLayout already has a drawer view along that edge"));
                                }
                                z3 = true;
                                childAt.measure(ViewGroup.getChildMeasureSpec(i2, this.mMinDrawerMargin + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i3, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                            } else {
                                if (z2) {
                                    throw new IllegalStateException(ab2.AnonymousClass0.m("Child drawer has absolute gravity ", gravityToString(drawerViewAbsoluteGravity), " but this DrawerLayout already has a drawer view along that edge"));
                                }
                                z2 = true;
                                childAt.measure(ViewGroup.getChildMeasureSpec(i2, this.mMinDrawerMargin + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i3, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                            }
                        }
                    }
                }
            }
        }
        z = false;
        u53 u53Var22 = i63.f7043;
        int layoutDirection2 = getLayoutDirection();
        childCount = getChildCount();
        boolean z22 = false;
        boolean z32 = false;
        while (i4 < childCount) {
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View findDrawerWithGravity;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i2 = savedState.f1082;
        if (i2 != 0 && (findDrawerWithGravity = findDrawerWithGravity(i2)) != null) {
            openDrawer(findDrawerWithGravity);
        }
        int i3 = savedState.f1083;
        if (i3 != 3) {
            setDrawerLockMode(i3, 3);
        }
        int i4 = savedState.f1085;
        if (i4 != 3) {
            setDrawerLockMode(i4, 5);
        }
        int i5 = savedState.f1084;
        if (i5 != 3) {
            setDrawerLockMode(i5, 8388611);
        }
        int i6 = savedState.f1081;
        if (i6 != 3) {
            setDrawerLockMode(i6, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i2) {
        m2275();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.drawerlayout.widget.DrawerLayout$SavedState, android.os.Parcelable, androidx.customview.view.AbsSavedState] */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ?? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        absSavedState.f1082 = 0;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i2).getLayoutParams();
            int i3 = layoutParams.f1077;
            boolean z = i3 == 1;
            boolean z2 = i3 == 2;
            if (z || z2) {
                absSavedState.f1082 = layoutParams.f1079;
                break;
            }
        }
        absSavedState.f1083 = this.mLockModeLeft;
        absSavedState.f1085 = this.mLockModeRight;
        absSavedState.f1084 = this.mLockModeStart;
        absSavedState.f1081 = this.mLockModeEnd;
        return absSavedState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (getDrawerLockMode(r7) != 2) goto L19;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.mLeftDragger.m6690(motionEvent);
        this.mRightDragger.m6690(motionEvent);
        int action = motionEvent.getAction() & 255;
        boolean z = false;
        if (action != 0) {
            if (action == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                View m6698 = this.mLeftDragger.m6698((int) x, (int) y);
                if (m6698 != null && isContentView(m6698)) {
                    float f = x - this.mInitialMotionX;
                    float f2 = y - this.mInitialMotionY;
                    int i2 = this.mLeftDragger.f8839;
                    if ((f2 * f2) + (f * f) < i2 * i2) {
                        View findOpenDrawer = findOpenDrawer();
                        if (findOpenDrawer != null) {
                        }
                    }
                }
                z = true;
                closeDrawers(z);
            } else if (action == 3) {
                closeDrawers(true);
            }
            return true;
        }
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        this.mInitialMotionX = x2;
        this.mInitialMotionY = y2;
        this.mChildrenCanceledTouch = false;
        return true;
    }

    public void open() {
        openDrawer(8388611);
    }

    public void openDrawer(int i2) {
        openDrawer(i2, true);
    }

    public void openDrawer(int i2, boolean z) {
        View findDrawerWithGravity = findDrawerWithGravity(i2);
        if (findDrawerWithGravity != null) {
            openDrawer(findDrawerWithGravity, z);
        } else {
            ab2.m3406(gravityToString(i2), "No drawer view found with gravity ");
        }
    }

    public void openDrawer(View view) {
        openDrawer(view, true);
    }

    public void openDrawer(View view, boolean z) {
        if (!isDrawerView(view)) {
            jw0.m6366(view, "View ", " is not a sliding drawer");
            return;
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.mFirstLayout) {
            layoutParams.f1078 = 1.0f;
            layoutParams.f1077 = 1;
            m2276(view, true);
            m2274(view);
            updateBackInvokedCallbackState();
        } else if (z) {
            layoutParams.f1077 |= 2;
            if (checkDrawerViewAbsoluteGravity(view, 3)) {
                this.mLeftDragger.m6706(view, 0, view.getTop());
            } else {
                this.mRightDragger.m6706(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            moveDrawerToOffset(view, 1.0f);
            updateDrawerState(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void removeDrawerListener(wc0 wc0Var) {
        List<wc0> list = this.mListeners;
        if (list != null) {
            list.remove(wc0Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            closeDrawers(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInLayout) {
            return;
        }
        super.requestLayout();
    }

    public void setChildInsets(ac3 ac3Var, boolean z) {
        this.mLastInsets = ac3Var;
        this.mDrawStatusBarBackground = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    public void setDrawerElevation(float f) {
        this.mDrawerElevation = f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (isDrawerView(childAt)) {
                float f2 = this.mDrawerElevation;
                u53 u53Var = i63.f7043;
                z53.m10318(childAt, f2);
            }
        }
    }

    public void setDrawerListener(wc0 wc0Var) {
        wc0 wc0Var2 = this.mListener;
        if (wc0Var2 != null) {
            removeDrawerListener(wc0Var2);
        }
        if (wc0Var != null) {
            addDrawerListener(wc0Var);
        }
        this.mListener = wc0Var;
    }

    public void setDrawerLockMode(int i2) {
        setDrawerLockMode(i2, 3);
        setDrawerLockMode(i2, 5);
    }

    public void setDrawerLockMode(int i2, int i3) {
        View findDrawerWithGravity;
        u53 u53Var = i63.f7043;
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, getLayoutDirection());
        if (i3 == 3) {
            this.mLockModeLeft = i2;
        } else if (i3 == 5) {
            this.mLockModeRight = i2;
        } else if (i3 == 8388611) {
            this.mLockModeStart = i2;
        } else if (i3 == 8388613) {
            this.mLockModeEnd = i2;
        }
        if (i2 != 0) {
            (absoluteGravity == 3 ? this.mLeftDragger : this.mRightDragger).m6701();
        }
        if (i2 != 1) {
            if (i2 != 2 || (findDrawerWithGravity = findDrawerWithGravity(absoluteGravity)) == null) {
                return;
            }
            openDrawer(findDrawerWithGravity);
            return;
        }
        View findDrawerWithGravity2 = findDrawerWithGravity(absoluteGravity);
        if (findDrawerWithGravity2 != null) {
            closeDrawer(findDrawerWithGravity2);
        }
    }

    public void setDrawerLockMode(int i2, View view) {
        if (isDrawerView(view)) {
            setDrawerLockMode(i2, ((LayoutParams) view.getLayoutParams()).f1079);
        } else {
            jw0.m6366(view, "View ", " is not a drawer with appropriate layout_gravity");
        }
    }

    public void setDrawerShadow(int i2, int i3) {
        setDrawerShadow(ContextCompat.getDrawable(getContext(), i2), i3);
    }

    public void setDrawerShadow(Drawable drawable, int i2) {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
            return;
        }
        if ((i2 & 8388611) == 8388611) {
            this.mShadowStart = drawable;
        } else if ((i2 & 8388613) == 8388613) {
            this.mShadowEnd = drawable;
        } else if ((i2 & 3) == 3) {
            this.mShadowLeft = drawable;
        } else if ((i2 & 5) != 5) {
            return;
        } else {
            this.mShadowRight = drawable;
        }
        m2275();
        invalidate();
    }

    public void setDrawerTitle(int i2, CharSequence charSequence) {
        u53 u53Var = i63.f7043;
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        if (absoluteGravity == 3) {
            this.mTitleLeft = charSequence;
        } else if (absoluteGravity == 5) {
            this.mTitleRight = charSequence;
        }
    }

    public void setDrawerViewOffset(View view, float f) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f != layoutParams.f1078) {
            layoutParams.f1078 = f;
            dispatchOnDrawerSlide(view, f);
        }
    }

    public void setScrimColor(int i2) {
        this.mScrimColor = i2;
        invalidate();
    }

    public void setStatusBarBackground(int i2) {
        this.mStatusBarBackground = i2 != 0 ? ContextCompat.getDrawable(getContext(), i2) : null;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.mStatusBarBackground = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i2) {
        this.mStatusBarBackground = new ColorDrawable(i2);
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateBackInvokedCallbackState() {
        boolean z;
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        View findVisibleDrawer = findVisibleDrawer();
        OnBackInvokedDispatcher m9472 = uc0.m9472(this);
        if (findVisibleDrawer != null && m9472 != null && getDrawerLockMode(findVisibleDrawer) == 0) {
            u53 u53Var = i63.f7043;
            if (isAttachedToWindow()) {
                z = true;
                OnBackInvokedDispatcher onBackInvokedDispatcher = this.mBackInvokedDispatcher;
                if (z) {
                    if (onBackInvokedDispatcher != null) {
                        uc0.m9470(onBackInvokedDispatcher, this.mBackInvokedCallback);
                        this.mBackInvokedDispatcher = null;
                        return;
                    }
                    return;
                }
                if (onBackInvokedDispatcher == null) {
                    OnBackInvokedCallback onBackInvokedCallback = this.mBackInvokedCallback;
                    if (onBackInvokedCallback == null) {
                        onBackInvokedCallback = uc0.m9471(new n1(this, 21));
                        this.mBackInvokedCallback = onBackInvokedCallback;
                    }
                    uc0.m9473(m9472, onBackInvokedCallback);
                    this.mBackInvokedDispatcher = m9472;
                    return;
                }
                return;
            }
        }
        z = false;
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.mBackInvokedDispatcher;
        if (z) {
        }
    }

    public void updateDrawerState(int i2, View view) {
        int i3;
        int i4 = this.mLeftDragger.f8840;
        int i5 = this.mRightDragger.f8840;
        if (i4 == 1 || i5 == 1) {
            i3 = 1;
        } else {
            i3 = 2;
            if (i4 != 2 && i5 != 2) {
                i3 = 0;
            }
        }
        if (view != null && i2 == 0) {
            float f = ((LayoutParams) view.getLayoutParams()).f1078;
            if (f == 0.0f) {
                dispatchOnDrawerClosed(view);
            } else if (f == 1.0f) {
                dispatchOnDrawerOpened(view);
            }
        }
        if (i3 != this.mDrawerState) {
            this.mDrawerState = i3;
            List<wc0> list = this.mListeners;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.mListeners.get(size).onDrawerStateChanged(i3);
                }
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2274(View view) {
        a1 a1Var = a1.f2473;
        i63.m6028(a1Var.m3315(), view);
        i63.m6034(0, view);
        if (!isDrawerOpen(view) || getDrawerLockMode(view) == 2) {
            return;
        }
        i63.m6025(view, a1Var, null, this.mActionDismiss);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2275() {
        Drawable drawable;
        Drawable drawable2;
        if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
            return;
        }
        u53 u53Var = i63.f7043;
        int layoutDirection = getLayoutDirection();
        if (layoutDirection == 0) {
            Drawable drawable3 = this.mShadowStart;
            if (drawable3 != null) {
                if (drawable3.isAutoMirrored()) {
                    drawable3.setLayoutDirection(layoutDirection);
                }
                drawable = this.mShadowStart;
            }
            drawable = this.mShadowLeft;
        } else {
            Drawable drawable4 = this.mShadowEnd;
            if (drawable4 != null) {
                if (drawable4.isAutoMirrored()) {
                    drawable4.setLayoutDirection(layoutDirection);
                }
                drawable = this.mShadowEnd;
            }
            drawable = this.mShadowLeft;
        }
        this.mShadowLeftResolved = drawable;
        int layoutDirection2 = getLayoutDirection();
        if (layoutDirection2 == 0) {
            Drawable drawable5 = this.mShadowEnd;
            if (drawable5 != null) {
                if (drawable5.isAutoMirrored()) {
                    drawable5.setLayoutDirection(layoutDirection2);
                }
                drawable2 = this.mShadowEnd;
            }
            drawable2 = this.mShadowRight;
        } else {
            Drawable drawable6 = this.mShadowStart;
            if (drawable6 != null) {
                if (drawable6.isAutoMirrored()) {
                    drawable6.setLayoutDirection(layoutDirection2);
                }
                drawable2 = this.mShadowStart;
            }
            drawable2 = this.mShadowRight;
        }
        this.mShadowRightResolved = drawable2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2276(View view, boolean z) {
        int i2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (z ? childAt != view : isDrawerView(childAt)) {
                u53 u53Var = i63.f7043;
                i2 = 4;
            } else {
                u53 u53Var2 = i63.f7043;
                i2 = 1;
            }
            childAt.setImportantForAccessibility(i2);
        }
    }
}
