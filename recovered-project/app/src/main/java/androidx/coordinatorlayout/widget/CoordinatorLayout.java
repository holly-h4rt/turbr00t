package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.content.ContextCompat;
import androidx.customview.view.AbsSavedState;
import com.turbr00t.idm.R;
import i.ab2;
import i.ac3;
import i.ao1;
import i.ap1;
import i.bp1;
import i.df2;
import i.gx;
import i.h70;
import i.i6;
import i.i63;
import i.jk;
import i.mz;
import i.n02;
import i.o63;
import i.sw1;
import i.tr1;
import i.u53;
import i.uw1;
import i.x53;
import i.z53;
import i.zo1;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements zo1, ap1 {
    static final Class<?>[] CONSTRUCTOR_PARAMS;
    static final int EVENT_NESTED_SCROLL = 1;
    static final int EVENT_PRE_DRAW = 0;
    static final int EVENT_VIEW_REMOVED = 2;
    static final String TAG = "CoordinatorLayout";
    static final Comparator<View> TOP_SORTED_CHILDREN_COMPARATOR;
    private static final int TYPE_ON_INTERCEPT = 0;
    private static final int TYPE_ON_TOUCH = 1;
    static final String WIDGET_PACKAGE_NAME;
    static final ThreadLocal<Map<String, Constructor<Behavior>>> sConstructors;
    private static final sw1 sRectPool;
    private tr1 mApplyWindowInsetsListener;
    private final int[] mBehaviorConsumed;
    private View mBehaviorTouchView;
    private final h70 mChildDag;
    private final List<View> mDependencySortedChildren;
    private boolean mDisallowInterceptReset;
    private boolean mDrawStatusBarBackground;
    private boolean mIsAttachedToWindow;
    private int[] mKeylines;
    private ac3 mLastInsets;
    private boolean mNeedsPreDrawListener;
    private final bp1 mNestedScrollingParentHelper;
    private View mNestedScrollingTarget;
    private final int[] mNestedScrollingV2ConsumedCompat;
    ViewGroup.OnHierarchyChangeListener mOnHierarchyChangeListener;
    private gx mOnPreDrawListener;
    private Paint mScrimPaint;
    private Drawable mStatusBarBackground;
    private final List<View> mTempDependenciesList;
    private final List<View> mTempList1;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static abstract class Behavior<V extends View> {
        public Behavior(Context context, AttributeSet attributeSet) {
        }

        public static Object getTag(View view) {
            return ((d) view.getLayoutParams()).f999;
        }

        public static void setTag(View view, Object obj) {
            ((d) view.getLayoutParams()).f999 = obj;
        }

        public boolean blocksInteractionBelow(CoordinatorLayout coordinatorLayout, V v) {
            return getScrimOpacity(coordinatorLayout, v) > 0.0f;
        }

        public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout, V v, Rect rect) {
            return false;
        }

        public int getScrimColor(CoordinatorLayout coordinatorLayout, V v) {
            return -16777216;
        }

        public float getScrimOpacity(CoordinatorLayout coordinatorLayout, V v) {
            return 0.0f;
        }

        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        public ac3 onApplyWindowInsets(CoordinatorLayout coordinatorLayout, V v, ac3 ac3Var) {
            return ac3Var;
        }

        public void onAttachedToLayoutParams(d dVar) {
        }

        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        public void onDetachedFromLayoutParams() {
        }

        public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i2) {
            return false;
        }

        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, V v, int i2, int i3, int i4, int i5) {
            return false;
        }

        public boolean onNestedFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2, boolean z) {
            return false;
        }

        public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
            return false;
        }

        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i2, int i3, int[] iArr) {
        }

        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i2, int i3, int[] iArr, int i4) {
            if (i4 == 0) {
                onNestedPreScroll(coordinatorLayout, v, view, i2, i3, iArr);
            }
        }

        public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i2, int i3, int i4, int i5) {
        }

        public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i2, int i3, int i4, int i5, int i6) {
            if (i6 == 0) {
                onNestedScroll(coordinatorLayout, v, view, i2, i3, i4, i5);
            }
        }

        public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
            iArr[0] = iArr[0] + i4;
            iArr[1] = iArr[1] + i5;
            onNestedScroll(coordinatorLayout, v, view, i2, i3, i4, i5, i6);
        }

        public void onNestedScrollAccepted(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i2) {
        }

        public void onNestedScrollAccepted(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i2, int i3) {
            if (i3 == 0) {
                onNestedScrollAccepted(coordinatorLayout, v, view, view2, i2);
            }
        }

        public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout, V v, Rect rect, boolean z) {
            return false;
        }

        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        }

        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i2) {
            return false;
        }

        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i2, int i3) {
            if (i3 == 0) {
                return onStartNestedScroll(coordinatorLayout, v, view, view2, i2);
            }
            return false;
        }

        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i2) {
            if (i2 == 0) {
                onStopNestedScroll(coordinatorLayout, v, view);
            }
        }

        public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public SparseArray f996;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f996 = new SparseArray(readInt);
            for (int i2 = 0; i2 < readInt; i2++) {
                this.f996.append(iArr[i2], readParcelableArray[i2]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            SparseArray sparseArray = this.f996;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i3 = 0; i3 < size; i3++) {
                iArr[i3] = this.f996.keyAt(i3);
                parcelableArr[i3] = (Parcelable) this.f996.valueAt(i3);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i2);
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        WIDGET_PACKAGE_NAME = r0 != null ? r0.getName() : null;
        TOP_SORTED_CHILDREN_COMPARATOR = new i6(3);
        CONSTRUCTOR_PARAMS = new Class[]{Context.class, AttributeSet.class};
        sConstructors = new ThreadLocal<>();
        sRectPool = new uw1(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [i.bp1, java.lang.Object] */
    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        TypedArray obtainStyledAttributes;
        int i3;
        int i4;
        this.mDependencySortedChildren = new ArrayList();
        this.mChildDag = new h70();
        this.mTempList1 = new ArrayList();
        this.mTempDependenciesList = new ArrayList();
        this.mBehaviorConsumed = new int[2];
        this.mNestedScrollingV2ConsumedCompat = new int[2];
        this.mNestedScrollingParentHelper = new Object();
        int[] iArr = n02.f9959;
        if (i2 == 0) {
            obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, R.style.Widget_Support_CoordinatorLayout);
            i4 = 2132018763;
            i3 = 0;
        } else {
            obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i2, 0);
            i3 = i2;
            i4 = 0;
        }
        TypedArray typedArray = obtainStyledAttributes;
        saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i3, i4);
        int resourceId = typedArray.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.mKeylines = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = this.mKeylines.length;
            for (int i5 = 0; i5 < length; i5++) {
                this.mKeylines[i5] = (int) (r11[i5] * f);
            }
        }
        this.mStatusBarBackground = typedArray.getDrawable(1);
        typedArray.recycle();
        m2233();
        super.setOnHierarchyChangeListener(new c(this));
        u53 u53Var = i63.f7043;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Behavior parseBehavior(Context context, AttributeSet attributeSet, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith(".")) {
                str = context.getPackageName() + str;
            } else if (str.indexOf(46) < 0) {
                String str2 = WIDGET_PACKAGE_NAME;
                if (!TextUtils.isEmpty(str2)) {
                    str = str2 + '.' + str;
                }
            }
            try {
                ThreadLocal<Map<String, Constructor<Behavior>>> threadLocal = sConstructors;
                Map<String, Constructor<Behavior>> map = threadLocal.get();
                if (map == null) {
                    map = new HashMap<>();
                    threadLocal.set(map);
                }
                Constructor<Behavior> constructor = map.get(str);
                if (constructor == null) {
                    constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(CONSTRUCTOR_PARAMS);
                    constructor.setAccessible(true);
                    map.put(str, constructor);
                }
                return constructor.newInstance(context, attributeSet);
            } catch (Exception e) {
                jk.m6320("Could not inflate Behavior subclass ".concat(str), e);
            }
        }
        return null;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static void m2226(int i2, View view) {
        d dVar = (d) view.getLayoutParams();
        int i3 = dVar.f1010;
        if (i3 != i2) {
            u53 u53Var = i63.f7043;
            view.offsetTopAndBottom(i2 - i3);
            dVar.f1010 = i2;
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m2227(int i2, View view) {
        d dVar = (d) view.getLayoutParams();
        int i3 = dVar.f1009;
        if (i3 != i2) {
            u53 u53Var = i63.f7043;
            view.offsetLeftAndRight(i2 - i3);
            dVar.f1009 = i2;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static Rect m2228() {
        Rect rect = (Rect) sRectPool.mo9196();
        return rect == null ? new Rect() : rect;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m2229(int i2, Rect rect, Rect rect2, d dVar, int i3, int i4) {
        int i5 = dVar.f1015;
        if (i5 == 0) {
            i5 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i5, i2);
        int i6 = dVar.f1008;
        if ((i6 & 7) == 0) {
            i6 |= 8388611;
        }
        if ((i6 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
            i6 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i6, i2);
        int i7 = absoluteGravity & 7;
        int i8 = absoluteGravity & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int i9 = absoluteGravity2 & 7;
        int i10 = absoluteGravity2 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int width = i9 != 1 ? i9 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i10 != 16 ? i10 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i7 == 1) {
            width -= i3 / 2;
        } else if (i7 != 5) {
            width -= i3;
        }
        if (i8 == 16) {
            height -= i4 / 2;
        } else if (i8 != 80) {
            height -= i4;
        }
        rect2.set(width, height, i3 + width, i4 + height);
    }

    public void addPreDrawListener() {
        if (this.mIsAttachedToWindow) {
            if (this.mOnPreDrawListener == null) {
                this.mOnPreDrawListener = new gx(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        }
        this.mNeedsPreDrawListener = true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof d) && super.checkLayoutParams(layoutParams);
    }

    public void dispatchDependentViewsChanged(View view) {
        List list = (List) this.mChildDag.f6499.get(view);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            View view2 = (View) list.get(i2);
            Behavior behavior = ((d) view2.getLayoutParams()).f1014;
            if (behavior != null) {
                behavior.onDependentViewChanged(this, view2, view);
            }
        }
    }

    public boolean doViewsOverlap(View view, View view2) {
        boolean z = false;
        if (view.getVisibility() == 0 && view2.getVisibility() == 0) {
            Rect m2228 = m2228();
            getChildRect(view, view.getParent() != this, m2228);
            Rect m22282 = m2228();
            getChildRect(view2, view2.getParent() != this, m22282);
            try {
                if (m2228.left <= m22282.right && m2228.top <= m22282.bottom && m2228.right >= m22282.left) {
                    if (m2228.bottom >= m22282.top) {
                        z = true;
                    }
                }
            } finally {
                m2228.setEmpty();
                sw1 sw1Var = sRectPool;
                sw1Var.mo9197(m2228);
                m22282.setEmpty();
                sw1Var.mo9197(m22282);
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        Canvas canvas2;
        d dVar = (d) view.getLayoutParams();
        Behavior behavior = dVar.f1014;
        if (behavior != null) {
            float scrimOpacity = behavior.getScrimOpacity(this, view);
            if (scrimOpacity > 0.0f) {
                Paint paint = this.mScrimPaint;
                if (paint == null) {
                    paint = new Paint();
                    this.mScrimPaint = paint;
                }
                paint.setColor(dVar.f1014.getScrimColor(this, view));
                Paint paint2 = this.mScrimPaint;
                int round = Math.round(scrimOpacity * 255.0f);
                if (round < 0) {
                    round = 0;
                } else if (round > 255) {
                    round = 255;
                }
                paint2.setAlpha(round);
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas2 = canvas;
                    canvas2.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.mScrimPaint);
                canvas2.restoreToCount(save);
                return super.drawChild(canvas2, view, j);
            }
        }
        canvas2 = canvas;
        return super.drawChild(canvas2, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.mStatusBarBackground;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public void ensurePreDrawListener() {
        int childCount = getChildCount();
        boolean z = false;
        int i2 = 0;
        loop0: while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            df2 df2Var = this.mChildDag.f6499;
            int i3 = df2Var.f4431;
            for (int i4 = 0; i4 < i3; i4++) {
                ArrayList arrayList = (ArrayList) df2Var.m4825(i4);
                if (arrayList != null && arrayList.contains(childAt)) {
                    z = true;
                    break loop0;
                }
            }
            i2++;
        }
        if (z != this.mNeedsPreDrawListener) {
            if (z) {
                addPreDrawListener();
            } else {
                removePreDrawListener();
            }
        }
    }

    @Override // android.view.ViewGroup
    public d generateDefaultLayoutParams() {
        return new d();
    }

    @Override // android.view.ViewGroup
    public d generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public d generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof d ? new d((d) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new d((ViewGroup.MarginLayoutParams) layoutParams) : new d(layoutParams);
    }

    public void getChildRect(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            getDescendantRect(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public List<View> getDependencies(View view) {
        df2 df2Var = this.mChildDag.f6499;
        int i2 = df2Var.f4431;
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < i2; i3++) {
            ArrayList arrayList2 = (ArrayList) df2Var.m4825(i3);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(df2Var.m4823(i3));
            }
        }
        this.mTempDependenciesList.clear();
        if (arrayList != null) {
            this.mTempDependenciesList.addAll(arrayList);
        }
        return this.mTempDependenciesList;
    }

    public final List<View> getDependencySortedChildren() {
        m2231();
        return Collections.unmodifiableList(this.mDependencySortedChildren);
    }

    public List<View> getDependents(View view) {
        List list = (List) this.mChildDag.f6499.get(view);
        this.mTempDependenciesList.clear();
        if (list != null) {
            this.mTempDependenciesList.addAll(list);
        }
        return this.mTempDependenciesList;
    }

    public void getDescendantRect(View view, Rect rect) {
        ThreadLocal threadLocal = o63.f10590;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = o63.f10591;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        o63.m7631(this, view, matrix);
        ThreadLocal threadLocal3 = o63.f10590;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public void getDesiredAnchoredChildRect(View view, int i2, Rect rect, Rect rect2) {
        d dVar = (d) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m2229(i2, rect, rect2, dVar, measuredWidth, measuredHeight);
        m2235(dVar, rect2, measuredWidth, measuredHeight);
    }

    public void getLastChildRect(View view, Rect rect) {
        rect.set(((d) view.getLayoutParams()).f998);
    }

    public final ac3 getLastWindowInsets() {
        return this.mLastInsets;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        bp1 bp1Var = this.mNestedScrollingParentHelper;
        return bp1Var.f3348 | bp1Var.f3349;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d getResolvedLayoutParams(View view) {
        d dVar = (d) view.getLayoutParams();
        if (!dVar.f1013) {
            if (view instanceof a) {
                dVar.m2236(((a) view).getBehavior());
            } else {
                b bVar = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    bVar = (b) cls.getAnnotation(b.class);
                    if (bVar != null) {
                        break;
                    }
                }
                if (bVar != null) {
                    try {
                        dVar.m2236((Behavior) bVar.value().getDeclaredConstructor(null).newInstance(null));
                    } catch (Exception unused) {
                        bVar.value().getClass();
                    }
                }
            }
            dVar.f1013 = true;
        }
        return dVar;
    }

    public Drawable getStatusBarBackground() {
        return this.mStatusBarBackground;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public boolean isPointInChildBounds(View view, int i2, int i3) {
        Rect m2228 = m2228();
        getDescendantRect(view, m2228);
        try {
            return m2228.contains(i2, i3);
        } finally {
            m2228.setEmpty();
            sRectPool.mo9197(m2228);
        }
    }

    public void offsetChildToAnchor(View view, int i2) {
        Behavior behavior;
        d dVar = (d) view.getLayoutParams();
        if (dVar.f1002 != null) {
            Rect m2228 = m2228();
            Rect m22282 = m2228();
            Rect m22283 = m2228();
            getDescendantRect(dVar.f1002, m2228);
            getChildRect(view, false, m22282);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m2229(i2, m2228, m22283, dVar, measuredWidth, measuredHeight);
            boolean z = (m22283.left == m22282.left && m22283.top == m22282.top) ? false : true;
            m2235(dVar, m22283, measuredWidth, measuredHeight);
            int i3 = m22283.left - m22282.left;
            int i4 = m22283.top - m22282.top;
            if (i3 != 0) {
                u53 u53Var = i63.f7043;
                view.offsetLeftAndRight(i3);
            }
            if (i4 != 0) {
                u53 u53Var2 = i63.f7043;
                view.offsetTopAndBottom(i4);
            }
            if (z && (behavior = dVar.f1014) != null) {
                behavior.onDependentViewChanged(this, view, dVar.f1002);
            }
            m2228.setEmpty();
            sw1 sw1Var = sRectPool;
            sw1Var.mo9197(m2228);
            m22282.setEmpty();
            sw1Var.mo9197(m22282);
            m22283.setEmpty();
            sw1Var.mo9197(m22283);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2234(false);
        if (this.mNeedsPreDrawListener) {
            if (this.mOnPreDrawListener == null) {
                this.mOnPreDrawListener = new gx(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        }
        if (this.mLastInsets == null) {
            u53 u53Var = i63.f7043;
            if (getFitsSystemWindows()) {
                x53.m9886(this);
            }
        }
        this.mIsAttachedToWindow = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onChildViewsChanged(int i2) {
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        int width;
        int i5;
        int i6;
        int i7;
        int height;
        int i8;
        int i9;
        int i10;
        u53 u53Var = i63.f7043;
        int layoutDirection = getLayoutDirection();
        int size = this.mDependencySortedChildren.size();
        Rect m2228 = m2228();
        Rect m22282 = m2228();
        Rect m22283 = m2228();
        for (int i11 = 0; i11 < size; i11 = i3 + 1) {
            View view = this.mDependencySortedChildren.get(i11);
            d dVar = (d) view.getLayoutParams();
            if (i2 == 0 && view.getVisibility() == 8) {
                i3 = i11;
            } else {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (dVar.f1003 == this.mDependencySortedChildren.get(i12)) {
                        offsetChildToAnchor(view, layoutDirection);
                    }
                }
                getChildRect(view, true, m22282);
                if (dVar.f1011 != 0 && !m22282.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(dVar.f1011, layoutDirection);
                    int i13 = absoluteGravity & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                    if (i13 == 48) {
                        m2228.top = Math.max(m2228.top, m22282.bottom);
                    } else if (i13 == 80) {
                        m2228.bottom = Math.max(m2228.bottom, getHeight() - m22282.top);
                    }
                    int i14 = absoluteGravity & 7;
                    if (i14 == 3) {
                        m2228.left = Math.max(m2228.left, m22282.right);
                    } else if (i14 == 5) {
                        m2228.right = Math.max(m2228.right, getWidth() - m22282.left);
                    }
                }
                if (dVar.f1012 != 0 && view.getVisibility() == 0) {
                    u53 u53Var2 = i63.f7043;
                    if (view.isLaidOut() && view.getWidth() > 0 && view.getHeight() > 0) {
                        d dVar2 = (d) view.getLayoutParams();
                        Behavior behavior = dVar2.f1014;
                        Rect m22284 = m2228();
                        Rect m22285 = m2228();
                        i3 = i11;
                        m22285.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                        if (behavior == null || !behavior.getInsetDodgeRect(this, view, m22284)) {
                            m22284.set(m22285);
                        } else if (!m22285.contains(m22284)) {
                            throw new IllegalArgumentException(ab2.AnonymousClass0.m("Rect should be within the child's bounds. Rect:", m22284.toShortString(), " | Bounds:", m22285.toShortString()));
                        }
                        m22285.setEmpty();
                        sw1 sw1Var = sRectPool;
                        sw1Var.mo9197(m22285);
                        if (!m22284.isEmpty()) {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(dVar2.f1012, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i9 = (m22284.top - ((ViewGroup.MarginLayoutParams) dVar2).topMargin) - dVar2.f1010) >= (i10 = m2228.top)) {
                                z2 = false;
                            } else {
                                m2226(i10 - i9, view);
                                z2 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - m22284.bottom) - ((ViewGroup.MarginLayoutParams) dVar2).bottomMargin) + dVar2.f1010) < (i8 = m2228.bottom)) {
                                m2226(height - i8, view);
                                z2 = true;
                            }
                            if (!z2) {
                                m2226(0, view);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i6 = (m22284.left - ((ViewGroup.MarginLayoutParams) dVar2).leftMargin) - dVar2.f1009) >= (i7 = m2228.left)) {
                                z3 = false;
                            } else {
                                m2227(i7 - i6, view);
                                z3 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - m22284.right) - ((ViewGroup.MarginLayoutParams) dVar2).rightMargin) + dVar2.f1009) < (i5 = m2228.right)) {
                                m2227(width - i5, view);
                                z3 = true;
                            }
                            if (!z3) {
                                m2227(0, view);
                            }
                        }
                        m22284.setEmpty();
                        sw1Var.mo9197(m22284);
                        if (i2 != 2) {
                            getLastChildRect(view, m22283);
                            if (!m22283.equals(m22282)) {
                                recordLastChildRect(view, m22282);
                            }
                        }
                        for (i4 = i3 + 1; i4 < size; i4++) {
                            View view2 = this.mDependencySortedChildren.get(i4);
                            d dVar3 = (d) view2.getLayoutParams();
                            Behavior behavior2 = dVar3.f1014;
                            if (behavior2 != null && behavior2.layoutDependsOn(this, view2, view)) {
                                if (i2 == 0 && dVar3.f1004) {
                                    dVar3.f1004 = false;
                                } else {
                                    if (i2 != 2) {
                                        z = behavior2.onDependentViewChanged(this, view2, view);
                                    } else {
                                        behavior2.onDependentViewRemoved(this, view2, view);
                                        z = true;
                                    }
                                    if (i2 == 1) {
                                        dVar3.f1004 = z;
                                    }
                                }
                            }
                        }
                    }
                }
                i3 = i11;
                if (i2 != 2) {
                }
                while (i4 < size) {
                }
            }
        }
        m2228.setEmpty();
        sw1 sw1Var2 = sRectPool;
        sw1Var2.mo9197(m2228);
        m22282.setEmpty();
        sw1Var2.mo9197(m22282);
        m22283.setEmpty();
        sw1Var2.mo9197(m22283);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2234(false);
        if (this.mNeedsPreDrawListener && this.mOnPreDrawListener != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        }
        View view = this.mNestedScrollingTarget;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.mIsAttachedToWindow = false;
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

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m2234(true);
        }
        boolean m2230 = m2230(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            m2234(true);
        }
        return m2230;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        Behavior behavior;
        u53 u53Var = i63.f7043;
        int layoutDirection = getLayoutDirection();
        int size = this.mDependencySortedChildren.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = this.mDependencySortedChildren.get(i6);
            if (view.getVisibility() != 8 && ((behavior = ((d) view.getLayoutParams()).f1014) == null || !behavior.onLayoutChild(this, view, layoutDirection))) {
                onLayoutChild(view, layoutDirection);
            }
        }
    }

    public void onLayoutChild(View view, int i2) {
        Rect m2228;
        Rect m22282;
        sw1 sw1Var;
        d dVar = (d) view.getLayoutParams();
        View view2 = dVar.f1002;
        if (view2 != null) {
            m2228 = m2228();
            m22282 = m2228();
            try {
                getDescendantRect(view2, m2228);
                getDesiredAnchoredChildRect(view, i2, m2228, m22282);
                view.layout(m22282.left, m22282.top, m22282.right, m22282.bottom);
                return;
            } finally {
                m2228.setEmpty();
                sw1Var = sRectPool;
                sw1Var.mo9197(m2228);
                m22282.setEmpty();
                sw1Var.mo9197(m22282);
            }
        }
        if (dVar.f1007 != -1) {
            jk.m6318("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
            return;
        }
        int i3 = dVar.f1006;
        if (i3 < 0) {
            d dVar2 = (d) view.getLayoutParams();
            m2228 = m2228();
            m2228.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar2).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar2).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) dVar2).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) dVar2).bottomMargin);
            if (this.mLastInsets != null) {
                u53 u53Var = i63.f7043;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    m2228.left = this.mLastInsets.m3446() + m2228.left;
                    m2228.top = this.mLastInsets.m3444() + m2228.top;
                    m2228.right -= this.mLastInsets.m3448();
                    m2228.bottom -= this.mLastInsets.m3447();
                }
            }
            m22282 = m2228();
            int i4 = dVar2.f1015;
            if ((i4 & 7) == 0) {
                i4 |= 8388611;
            }
            if ((i4 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
                i4 |= 48;
            }
            Gravity.apply(i4, view.getMeasuredWidth(), view.getMeasuredHeight(), m2228, m22282, i2);
            view.layout(m22282.left, m22282.top, m22282.right, m22282.bottom);
            return;
        }
        d dVar3 = (d) view.getLayoutParams();
        int i5 = dVar3.f1015;
        if (i5 == 0) {
            i5 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i5, i2);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 == 1) {
            i3 = width - i3;
        }
        int m2232 = m2232(i3) - measuredWidth;
        if (i6 == 1) {
            m2232 += measuredWidth / 2;
        } else if (i6 == 5) {
            m2232 += measuredWidth;
        }
        int i8 = i7 != 16 ? i7 != 80 ? 0 : measuredHeight : measuredHeight / 2;
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar3).leftMargin, Math.min(m2232, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) dVar3).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar3).topMargin, Math.min(i8, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) dVar3).bottomMargin));
        view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00aa, code lost:
    
        if (r11 != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b1, code lost:
    
        r1 = r1 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00af, code lost:
    
        if (r11 != false) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Behavior behavior;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        View view;
        int i16;
        int i17;
        int i18;
        int i19;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.m2231();
        coordinatorLayout.ensurePreDrawListener();
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        u53 u53Var = i63.f7043;
        int layoutDirection = coordinatorLayout.getLayoutDirection();
        boolean z = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int i20 = paddingLeft + paddingRight;
        int i21 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z2 = coordinatorLayout.mLastInsets != null && coordinatorLayout.getFitsSystemWindows();
        int size3 = coordinatorLayout.mDependencySortedChildren.size();
        int i22 = 0;
        int i23 = 0;
        while (i22 < size3) {
            View view2 = coordinatorLayout.mDependencySortedChildren.get(i22);
            int i24 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                i11 = size3;
                i12 = i22;
                i16 = paddingRight;
                i18 = layoutDirection;
                suggestedMinimumWidth = i24;
                i9 = paddingLeft;
            } else {
                d dVar = (d) view2.getLayoutParams();
                int i25 = dVar.f1006;
                if (i25 < 0 || mode == 0) {
                    i4 = suggestedMinimumHeight;
                } else {
                    int m2232 = coordinatorLayout.m2232(i25);
                    int i26 = dVar.f1015;
                    if (i26 == 0) {
                        i26 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i26, layoutDirection) & 7;
                    i4 = suggestedMinimumHeight;
                    if (absoluteGravity != 3 || z) {
                        if (absoluteGravity == 5) {
                            if (!z) {
                            }
                        }
                        if (absoluteGravity == 3) {
                        }
                    }
                    int i27 = (size - paddingRight) - m2232;
                    i5 = Math.max(0, i27);
                    if (z2 || view2.getFitsSystemWindows()) {
                        i6 = i5;
                        i7 = i2;
                        i8 = i3;
                    } else {
                        i6 = i5;
                        int m3448 = coordinatorLayout.mLastInsets.m3448() + coordinatorLayout.mLastInsets.m3446();
                        int m3447 = coordinatorLayout.mLastInsets.m3447() + coordinatorLayout.mLastInsets.m3444();
                        i7 = View.MeasureSpec.makeMeasureSpec(size - m3448, mode);
                        i8 = View.MeasureSpec.makeMeasureSpec(size2 - m3447, mode2);
                    }
                    behavior = dVar.f1014;
                    if (behavior == null) {
                        i11 = size3;
                        int i28 = i7;
                        view = view2;
                        i9 = paddingLeft;
                        i10 = i24;
                        i12 = i22;
                        int i29 = i6;
                        i16 = paddingRight;
                        i17 = i4;
                        i18 = layoutDirection;
                        i19 = i23;
                        int i30 = i8;
                        boolean onMeasureChild = behavior.onMeasureChild(this, view, i28, i29, i30, 0);
                        i15 = i28;
                        i13 = i29;
                        i14 = i30;
                        if (onMeasureChild) {
                            coordinatorLayout = this;
                            suggestedMinimumWidth = Math.max(i10, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                            int max = Math.max(i17, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                            i23 = View.combineMeasuredStates(i19, view.getMeasuredState());
                            suggestedMinimumHeight = max;
                        }
                    } else {
                        i9 = paddingLeft;
                        i10 = i24;
                        i11 = size3;
                        i12 = i22;
                        i13 = i6;
                        i14 = i8;
                        i15 = i7;
                        view = view2;
                        i16 = paddingRight;
                        i17 = i4;
                        i18 = layoutDirection;
                        i19 = i23;
                    }
                    View view3 = view;
                    coordinatorLayout = this;
                    coordinatorLayout.onMeasureChild(view3, i15, i13, i14, 0);
                    view = view3;
                    suggestedMinimumWidth = Math.max(i10, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                    int max2 = Math.max(i17, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                    i23 = View.combineMeasuredStates(i19, view.getMeasuredState());
                    suggestedMinimumHeight = max2;
                }
                i5 = 0;
                if (z2) {
                }
                i6 = i5;
                i7 = i2;
                i8 = i3;
                behavior = dVar.f1014;
                if (behavior == null) {
                }
                View view32 = view;
                coordinatorLayout = this;
                coordinatorLayout.onMeasureChild(view32, i15, i13, i14, 0);
                view = view32;
                suggestedMinimumWidth = Math.max(i10, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                int max22 = Math.max(i17, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                i23 = View.combineMeasuredStates(i19, view.getMeasuredState());
                suggestedMinimumHeight = max22;
            }
            i22 = i12 + 1;
            paddingLeft = i9;
            paddingRight = i16;
            layoutDirection = i18;
            size3 = i11;
        }
        int i31 = i23;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i2, i31 & (-16777216)), View.resolveSizeAndState(suggestedMinimumHeight, i3, i31 << 16));
    }

    public void onMeasureChild(View view, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        CoordinatorLayout coordinatorLayout;
        View view2;
        float f3;
        float f4;
        boolean z2;
        Behavior behavior;
        int childCount = getChildCount();
        int i2 = 0;
        boolean z3 = false;
        while (i2 < childCount) {
            View childAt = this.getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.m2237(0) && (behavior = dVar.f1014) != null) {
                    coordinatorLayout = this;
                    view2 = view;
                    f3 = f;
                    f4 = f2;
                    z2 = z;
                    z3 |= behavior.onNestedFling(coordinatorLayout, childAt, view2, f3, f4, z2);
                    i2++;
                    this = coordinatorLayout;
                    view = view2;
                    f = f3;
                    f2 = f4;
                    z = z2;
                }
            }
            coordinatorLayout = this;
            view2 = view;
            f3 = f;
            f4 = f2;
            z2 = z;
            i2++;
            this = coordinatorLayout;
            view = view2;
            f = f3;
            f2 = f4;
            z = z2;
        }
        CoordinatorLayout coordinatorLayout2 = this;
        if (z3) {
            coordinatorLayout2.onChildViewsChanged(1);
        }
        return z3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        CoordinatorLayout coordinatorLayout;
        View view2;
        float f3;
        float f4;
        Behavior behavior;
        int childCount = getChildCount();
        int i2 = 0;
        boolean z = false;
        while (i2 < childCount) {
            View childAt = this.getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.m2237(0) && (behavior = dVar.f1014) != null) {
                    coordinatorLayout = this;
                    view2 = view;
                    f3 = f;
                    f4 = f2;
                    z |= behavior.onNestedPreFling(coordinatorLayout, childAt, view2, f3, f4);
                    i2++;
                    this = coordinatorLayout;
                    view = view2;
                    f = f3;
                    f2 = f4;
                }
            }
            coordinatorLayout = this;
            view2 = view;
            f3 = f;
            f4 = f2;
            i2++;
            this = coordinatorLayout;
            view = view2;
            f = f3;
            f2 = f4;
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        onNestedPreScroll(view, i2, i3, iArr, 0);
    }

    @Override // i.zo1
    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr, int i4) {
        Behavior behavior;
        int childCount = getChildCount();
        boolean z = false;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.m2237(i4) && (behavior = dVar.f1014) != null) {
                    int[] iArr2 = this.mBehaviorConsumed;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    behavior.onNestedPreScroll(this, childAt, view, i2, i3, iArr2, i4);
                    int[] iArr3 = this.mBehaviorConsumed;
                    i5 = i2 > 0 ? Math.max(i5, iArr3[0]) : Math.min(i5, iArr3[0]);
                    int[] iArr4 = this.mBehaviorConsumed;
                    i6 = i3 > 0 ? Math.max(i6, iArr4[1]) : Math.min(i6, iArr4[1]);
                    z = true;
                }
            }
        }
        iArr[0] = i5;
        iArr[1] = i6;
        if (z) {
            onChildViewsChanged(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        onNestedScroll(view, i2, i3, i4, i5, 0);
    }

    @Override // i.zo1
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6) {
        onNestedScroll(view, i2, i3, i4, i5, 0, this.mNestedScrollingV2ConsumedCompat);
    }

    @Override // i.ap1
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        Behavior behavior;
        int childCount = getChildCount();
        boolean z = false;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.m2237(i6) && (behavior = dVar.f1014) != null) {
                    int[] iArr2 = this.mBehaviorConsumed;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    behavior.onNestedScroll(this, childAt, view, i2, i3, i4, i5, i6, iArr2);
                    int[] iArr3 = this.mBehaviorConsumed;
                    i7 = i4 > 0 ? Math.max(i7, iArr3[0]) : Math.min(i7, iArr3[0]);
                    int[] iArr4 = this.mBehaviorConsumed;
                    i8 = i5 > 0 ? Math.max(i8, iArr4[1]) : Math.min(i8, iArr4[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + i7;
        iArr[1] = iArr[1] + i8;
        if (z) {
            onChildViewsChanged(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i2) {
        onNestedScrollAccepted(view, view2, i2, 0);
    }

    @Override // i.zo1
    public void onNestedScrollAccepted(View view, View view2, int i2, int i3) {
        CoordinatorLayout coordinatorLayout;
        View view3;
        View view4;
        int i4;
        int i5;
        Behavior behavior;
        bp1 bp1Var = this.mNestedScrollingParentHelper;
        if (i3 == 1) {
            bp1Var.f3348 = i2;
        } else {
            bp1Var.f3349 = i2;
        }
        this.mNestedScrollingTarget = view2;
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            d dVar = (d) childAt.getLayoutParams();
            if (!dVar.m2237(i3) || (behavior = dVar.f1014) == null) {
                coordinatorLayout = this;
                view3 = view;
                view4 = view2;
                i4 = i2;
                i5 = i3;
            } else {
                coordinatorLayout = this;
                view3 = view;
                view4 = view2;
                i4 = i2;
                i5 = i3;
                behavior.onNestedScrollAccepted(coordinatorLayout, childAt, view3, view4, i4, i5);
            }
            i6++;
            this = coordinatorLayout;
            view = view3;
            view2 = view4;
            i2 = i4;
            i3 = i5;
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        SparseArray sparseArray = savedState.f996;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            Behavior behavior = getResolvedLayoutParams(childAt).f1014;
            if (id != -1 && behavior != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                behavior.onRestoreInstanceState(this, childAt, parcelable2);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Parcelable, androidx.customview.view.AbsSavedState, androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState] */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState;
        ?? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            Behavior behavior = ((d) childAt.getLayoutParams()).f1014;
            if (id != -1 && behavior != null && (onSaveInstanceState = behavior.onSaveInstanceState(this, childAt)) != null) {
                sparseArray.append(id, onSaveInstanceState);
            }
        }
        absSavedState.f996 = sparseArray;
        return absSavedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i2) {
        return onStartNestedScroll(view, view2, i2, 0);
    }

    @Override // i.zo1
    public boolean onStartNestedScroll(View view, View view2, int i2, int i3) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                Behavior behavior = dVar.f1014;
                if (behavior != null) {
                    boolean onStartNestedScroll = behavior.onStartNestedScroll(this, childAt, view, view2, i2, i3);
                    z |= onStartNestedScroll;
                    if (i3 == 0) {
                        dVar.f1001 = onStartNestedScroll;
                    } else if (i3 == 1) {
                        dVar.f1005 = onStartNestedScroll;
                    }
                } else if (i3 == 0) {
                    dVar.f1001 = false;
                } else if (i3 == 1) {
                    dVar.f1005 = false;
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // i.zo1
    public void onStopNestedScroll(View view, int i2) {
        bp1 bp1Var = this.mNestedScrollingParentHelper;
        if (i2 == 1) {
            bp1Var.f3348 = 0;
        } else {
            bp1Var.f3349 = 0;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            d dVar = (d) childAt.getLayoutParams();
            if (dVar.m2237(i2)) {
                Behavior behavior = dVar.f1014;
                if (behavior != null) {
                    behavior.onStopNestedScroll(this, childAt, view, i2);
                }
                if (i2 == 0) {
                    dVar.f1001 = false;
                } else if (i2 == 1) {
                    dVar.f1005 = false;
                }
                dVar.f1004 = false;
            }
        }
        this.mNestedScrollingTarget = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r1 != false) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean onTouchEvent;
        MotionEvent motionEvent2;
        int actionMasked = motionEvent.getActionMasked();
        if (this.mBehaviorTouchView == null) {
            z = m2230(motionEvent, 1);
        } else {
            z = false;
        }
        Behavior behavior = ((d) this.mBehaviorTouchView.getLayoutParams()).f1014;
        if (behavior != null) {
            onTouchEvent = behavior.onTouchEvent(this, this.mBehaviorTouchView, motionEvent);
            motionEvent2 = null;
            if (this.mBehaviorTouchView != null) {
                onTouchEvent |= super.onTouchEvent(motionEvent);
            } else if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEvent2);
            }
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                m2234(false);
            }
            return onTouchEvent;
        }
        onTouchEvent = false;
        motionEvent2 = null;
        if (this.mBehaviorTouchView != null) {
        }
        if (motionEvent2 != null) {
        }
        if (actionMasked != 1) {
        }
        m2234(false);
        return onTouchEvent;
    }

    public void recordLastChildRect(View view, Rect rect) {
        ((d) view.getLayoutParams()).f998.set(rect);
    }

    public void removePreDrawListener() {
        if (this.mIsAttachedToWindow && this.mOnPreDrawListener != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        }
        this.mNeedsPreDrawListener = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        Behavior behavior = ((d) view.getLayoutParams()).f1014;
        if (behavior == null || !behavior.onRequestChildRectangleOnScreen(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || this.mDisallowInterceptReset) {
            return;
        }
        m2234(false);
        this.mDisallowInterceptReset = true;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        m2233();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.mOnHierarchyChangeListener = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.mStatusBarBackground;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.mStatusBarBackground = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.mStatusBarBackground.setState(getDrawableState());
                }
                Drawable drawable3 = this.mStatusBarBackground;
                u53 u53Var = i63.f7043;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.mStatusBarBackground.setVisible(getVisibility() == 0, false);
                this.mStatusBarBackground.setCallback(this);
            }
            u53 u53Var2 = i63.f7043;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i2) {
        setStatusBarBackground(new ColorDrawable(i2));
    }

    public void setStatusBarBackgroundResource(int i2) {
        setStatusBarBackground(i2 != 0 ? ContextCompat.getDrawable(getContext(), i2) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        boolean z = i2 == 0;
        Drawable drawable = this.mStatusBarBackground;
        if (drawable == null || drawable.isVisible() == z) {
            return;
        }
        this.mStatusBarBackground.setVisible(z, false);
    }

    public final ac3 setWindowInsets(ac3 ac3Var) {
        Behavior behavior;
        if (!Objects.equals(this.mLastInsets, ac3Var)) {
            this.mLastInsets = ac3Var;
            boolean z = ac3Var != null && ac3Var.m3444() > 0;
            this.mDrawStatusBarBackground = z;
            setWillNotDraw(!z && getBackground() == null);
            if (!ac3Var.f2670.mo9122()) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    u53 u53Var = i63.f7043;
                    if (childAt.getFitsSystemWindows() && (behavior = ((d) childAt.getLayoutParams()).f1014) != null) {
                        ac3Var = behavior.onApplyWindowInsets(this, childAt, ac3Var);
                        if (ac3Var.f2670.mo9122()) {
                            break;
                        }
                    }
                }
            }
            requestLayout();
        }
        return ac3Var;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mStatusBarBackground;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m2230(MotionEvent motionEvent, int i2) {
        boolean blocksInteractionBelow;
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.mTempList1;
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i3) : i3));
        }
        Comparator<View> comparator = TOP_SORTED_CHILDREN_COMPARATOR;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z = false;
        boolean z2 = false;
        for (int i4 = 0; i4 < size; i4++) {
            View view = list.get(i4);
            d dVar = (d) view.getLayoutParams();
            Behavior behavior = dVar.f1014;
            if (!(z || z2) || actionMasked == 0) {
                if (!z && behavior != null) {
                    if (i2 == 0) {
                        z = behavior.onInterceptTouchEvent(this, view, motionEvent);
                    } else if (i2 == 1) {
                        z = behavior.onTouchEvent(this, view, motionEvent);
                    }
                    if (z) {
                        this.mBehaviorTouchView = view;
                    }
                }
                Behavior behavior2 = dVar.f1014;
                if (behavior2 == null) {
                    dVar.f1000 = false;
                }
                boolean z3 = dVar.f1000;
                if (z3) {
                    blocksInteractionBelow = true;
                } else {
                    blocksInteractionBelow = (behavior2 != null ? behavior2.blocksInteractionBelow(this, view) : false) | z3;
                    dVar.f1000 = blocksInteractionBelow;
                }
                boolean z4 = blocksInteractionBelow && !z3;
                if (blocksInteractionBelow && !z4) {
                    break;
                }
                z2 = z4;
            } else if (behavior != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i2 == 0) {
                    behavior.onInterceptTouchEvent(this, view, motionEvent2);
                } else if (i2 == 1) {
                    behavior.onTouchEvent(this, view, motionEvent2);
                }
            }
        }
        list.clear();
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e7, code lost:
    
        if ((android.view.Gravity.getAbsoluteGravity(r4.f1012, r8) & r9) == r9) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2  */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2231() {
        df2 df2Var;
        int i2;
        View findViewById;
        String str;
        this.mDependencySortedChildren.clear();
        h70 h70Var = this.mChildDag;
        df2 df2Var2 = h70Var.f6499;
        int i3 = df2Var2.f4431;
        for (int i4 = 0; i4 < i3; i4++) {
            ArrayList arrayList = (ArrayList) df2Var2.m4825(i4);
            if (arrayList != null) {
                arrayList.clear();
                h70Var.f6500.mo9197(arrayList);
            }
        }
        df2Var2.clear();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            d resolvedLayoutParams = getResolvedLayoutParams(childAt);
            int i6 = resolvedLayoutParams.f1007;
            if (i6 != -1) {
                View view = resolvedLayoutParams.f1002;
                if (view != null && view.getId() == i6) {
                    findViewById = resolvedLayoutParams.f1002;
                    for (ViewParent parent = findViewById.getParent(); parent != this; parent = parent.getParent()) {
                        if (parent == null || parent == childAt) {
                            resolvedLayoutParams.f1003 = null;
                            resolvedLayoutParams.f1002 = null;
                        } else {
                            if (parent instanceof View) {
                                findViewById = parent;
                            }
                        }
                    }
                    resolvedLayoutParams.f1003 = findViewById;
                    df2Var = this.mChildDag.f6499;
                    if (!df2Var.containsKey(childAt)) {
                        df2Var.put(childAt, null);
                    }
                    for (i2 = 0; i2 < childCount; i2++) {
                        if (i2 != i5) {
                            View childAt2 = getChildAt(i2);
                            if (childAt2 != resolvedLayoutParams.f1003) {
                                u53 u53Var = i63.f7043;
                                int layoutDirection = getLayoutDirection();
                                int absoluteGravity = Gravity.getAbsoluteGravity(((d) childAt2.getLayoutParams()).f1011, layoutDirection);
                                if (absoluteGravity != 0) {
                                }
                                Behavior behavior = resolvedLayoutParams.f1014;
                                if (behavior == null) {
                                    continue;
                                } else if (!behavior.layoutDependsOn(this, childAt, childAt2)) {
                                    continue;
                                }
                            }
                            if (!this.mChildDag.f6499.containsKey(childAt2)) {
                                df2 df2Var3 = this.mChildDag.f6499;
                                if (!df2Var3.containsKey(childAt2)) {
                                    df2Var3.put(childAt2, null);
                                }
                            }
                            h70 h70Var2 = this.mChildDag;
                            df2 df2Var4 = h70Var2.f6499;
                            if (!df2Var4.containsKey(childAt2) || !df2Var4.containsKey(childAt)) {
                                jk.m6316("All nodes must be present in the graph before being added as an edge");
                                return;
                            }
                            ArrayList arrayList2 = (ArrayList) df2Var4.get(childAt2);
                            if (arrayList2 == null) {
                                ArrayList arrayList3 = (ArrayList) h70Var2.f6500.mo9196();
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList2 = arrayList3;
                                df2Var4.put(childAt2, arrayList2);
                            }
                            arrayList2.add(childAt);
                        }
                    }
                }
                findViewById = findViewById(i6);
                resolvedLayoutParams.f1002 = findViewById;
                if (findViewById != null) {
                    if (findViewById != this) {
                        for (ViewParent parent2 = findViewById.getParent(); parent2 != this && parent2 != null; parent2 = parent2.getParent()) {
                            if (parent2 != childAt) {
                                if (parent2 instanceof View) {
                                    findViewById = parent2;
                                }
                            } else if (!isInEditMode()) {
                                str = "Anchor must not be a descendant of the anchored view";
                                jk.m6318(str);
                                return;
                            }
                        }
                        resolvedLayoutParams.f1003 = findViewById;
                    } else if (!isInEditMode()) {
                        str = "View can not be anchored to the the parent CoordinatorLayout";
                        jk.m6318(str);
                        return;
                    }
                    df2Var = this.mChildDag.f6499;
                    if (!df2Var.containsKey(childAt)) {
                    }
                    while (i2 < childCount) {
                    }
                } else if (!isInEditMode()) {
                    ao1.m3526("Could not find CoordinatorLayout descendant view with id ", getResources().getResourceName(i6), " to anchor view ", childAt);
                    return;
                }
            }
            resolvedLayoutParams.f1003 = null;
            resolvedLayoutParams.f1002 = null;
            df2Var = this.mChildDag.f6499;
            if (!df2Var.containsKey(childAt)) {
            }
            while (i2 < childCount) {
            }
        }
        List<View> list = this.mDependencySortedChildren;
        h70 h70Var3 = this.mChildDag;
        ArrayList arrayList4 = h70Var3.f6501;
        arrayList4.clear();
        HashSet hashSet = h70Var3.f6498;
        hashSet.clear();
        df2 df2Var5 = h70Var3.f6499;
        int i7 = df2Var5.f4431;
        for (int i8 = 0; i8 < i7; i8++) {
            h70Var3.m5737(df2Var5.m4823(i8), arrayList4, hashSet);
        }
        list.addAll(arrayList4);
        Collections.reverse(this.mDependencySortedChildren);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m2232(int i2) {
        int[] iArr = this.mKeylines;
        if (iArr != null && i2 >= 0 && i2 < iArr.length) {
            return iArr[i2];
        }
        toString();
        return 0;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m2233() {
        u53 u53Var = i63.f7043;
        if (!getFitsSystemWindows()) {
            z53.m10315(this, null);
            return;
        }
        tr1 tr1Var = this.mApplyWindowInsetsListener;
        if (tr1Var == null) {
            tr1Var = new mz(this, 13);
            this.mApplyWindowInsetsListener = tr1Var;
        }
        z53.m10315(this, tr1Var);
        setSystemUiVisibility(1280);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m2234(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            Behavior behavior = ((d) childAt.getLayoutParams()).f1014;
            if (behavior != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    behavior.onInterceptTouchEvent(this, childAt, obtain);
                } else {
                    behavior.onTouchEvent(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            ((d) getChildAt(i3).getLayoutParams()).f1000 = false;
        }
        this.mBehaviorTouchView = null;
        this.mDisallowInterceptReset = false;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2235(d dVar, Rect rect, int i2, int i3) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i2) - ((ViewGroup.MarginLayoutParams) dVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i3) - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin));
        rect.set(max, max2, i2 + max, i3 + max2);
    }
}
