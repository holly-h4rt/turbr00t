package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.fragment.app.FragmentTransaction;
import i.ap1;
import i.bd3;
import i.bp1;
import i.ed1;
import i.hc2;
import i.i63;
import i.ji;
import i.jk;
import i.ly;
import i.m31;
import i.pe0;
import i.u53;
import i.vo1;
import i.vs1;
import i.wo1;
import i.x60;
import i.xo1;
import i.y0;
import i.yo1;
import i.z53;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements ap1, xo1 {

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static final float f1046 = 2.3582017f;
    public final int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final EdgeEffect f1048;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final EdgeEffect f1049;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public hc2 f1050;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final float f1051;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public long f1052;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final OverScroller f1053;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Rect f1054;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final yo1 f1055;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public SavedState f1056;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final bp1 f1057;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final int[] f1058;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final int[] f1059;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final int f1060;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f1061;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public int f1062;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public int f1063;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public View f1064;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public boolean f1065;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f1066;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f1067;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final int f1068;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public VelocityTracker f1069;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public boolean f1070;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f1071;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f1072;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final x60 f1073;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public wo1 f1074;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public float f1075;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static final vo1 f1045 = new y0();

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static final int[] f1047 = {R.attr.fillViewport};

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f1076;

        public final String toString() {
            StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" scrollPosition=");
            return vs1.m9731(sb, this.f1076, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f1076);
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.turbr00t.idm.R.attr.nestedScrollViewStyle);
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [i.bp1, java.lang.Object] */
    public NestedScrollView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f1054 = new Rect();
        this.f1072 = true;
        this.f1066 = false;
        this.f1064 = null;
        this.f1065 = false;
        this.f1067 = true;
        this.f1061 = -1;
        this.f1058 = new int[2];
        this.f1059 = new int[2];
        this.f1073 = new x60(getContext(), new ed1(this, 7));
        int i3 = Build.VERSION.SDK_INT;
        this.f1048 = i3 >= 31 ? pe0.m8180(context, attributeSet) : new EdgeEffect(context);
        this.f1049 = i3 >= 31 ? pe0.m8180(context, attributeSet) : new EdgeEffect(context);
        this.f1051 = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f1053 = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.O = viewConfiguration.getScaledTouchSlop();
        this.f1068 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1060 = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1047, i2, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f1057 = new Object();
        this.f1055 = new yo1(this);
        setNestedScrollingEnabled(true);
        i63.m6030(this, f1045);
    }

    private hc2 getScrollFeedbackProvider() {
        hc2 hc2Var = this.f1050;
        if (hc2Var != null) {
            return hc2Var;
        }
        hc2 hc2Var2 = new hc2(this);
        this.f1050 = hc2Var2;
        return hc2Var2;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static boolean m2254(View view, NestedScrollView nestedScrollView) {
        if (view != nestedScrollView) {
            Object parent = view.getParent();
            if (!(parent instanceof ViewGroup) || !m2254((View) parent, nestedScrollView)) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
        } else {
            jk.m6318("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2) {
        if (getChildCount() <= 0) {
            super.addView(view, i2);
        } else {
            jk.m6318("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i2, layoutParams);
        } else {
            jk.m6318("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
        } else {
            jk.m6318("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void computeScroll() {
        int round;
        int i2;
        int i3;
        OverScroller overScroller = this.f1053;
        if (overScroller.isFinished()) {
            return;
        }
        overScroller.computeScrollOffset();
        int currY = overScroller.getCurrY();
        int i4 = currY - this.f1063;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f1048;
        EdgeEffect edgeEffect2 = this.f1049;
        if (i4 <= 0 || bd3.O(edgeEffect) == 0.0f) {
            if (i4 < 0 && bd3.O(edgeEffect2) != 0.0f) {
                float f = height;
                round = Math.round(bd3.m3778(edgeEffect2, (i4 * 4.0f) / f, 0.5f) * (f / 4.0f));
                if (round != i4) {
                    edgeEffect2.finish();
                }
            }
            this.f1063 = currY;
            int[] iArr = this.f1059;
            iArr[1] = 0;
            m2272(0, i4, iArr, null, 1);
            i2 = i4 - iArr[1];
            int scrollRange = getScrollRange();
            if (Build.VERSION.SDK_INT >= 35) {
                ly.m7047(this, Math.abs(overScroller.getCurrVelocity()));
            }
            if (i2 == 0) {
                int scrollY = getScrollY();
                m2260(i2, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i5 = i2 - scrollY2;
                iArr[1] = 0;
                i3 = 1;
                this.f1055.m10166(0, scrollY2, 0, i5, this.f1058, 1, iArr);
                i2 = i5 - iArr[1];
            } else {
                i3 = 1;
            }
            if (i2 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == i3 && scrollRange > 0)) {
                    if (i2 < 0) {
                        if (edgeEffect.isFinished()) {
                            edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                        }
                    } else if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                }
                overScroller.abortAnimation();
                m2257(i3);
            }
            if (overScroller.isFinished()) {
                postInvalidateOnAnimation();
                return;
            } else {
                m2257(i3);
                return;
            }
        }
        round = Math.round(bd3.m3778(edgeEffect, ((-i4) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (round != i4) {
            edgeEffect.finish();
        }
        i4 -= round;
        this.f1063 = currY;
        int[] iArr2 = this.f1059;
        iArr2[1] = 0;
        m2272(0, i4, iArr2, null, 1);
        i2 = i4 - iArr2[1];
        int scrollRange2 = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
        }
        if (i2 == 0) {
        }
        if (i2 != 0) {
        }
        if (overScroller.isFinished()) {
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? (scrollY - max) + bottom : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m2266(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f1055.m10170(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.f1055.m10169(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return this.f1055.m10171(i2, i3, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return this.f1055.m10166(i2, i3, i4, i5, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i2;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f1048;
        int i3 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                i2 = getPaddingLeft();
            } else {
                i2 = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate(i2, min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.f1049;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int save2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int max = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            i3 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            max -= getPaddingBottom();
        }
        canvas.translate(i3 - width2, max);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        bp1 bp1Var = this.f1057;
        return bp1Var.f3348 | bp1Var.f3349;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        float f = this.f1075;
        if (f != 0.0f) {
            return f;
        }
        TypedValue typedValue = new TypedValue();
        Context context = getContext();
        if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            jk.m6318("Expected theme to define listPreferredItemHeight.");
            return 0.0f;
        }
        float dimension = typedValue.getDimension(context.getResources().getDisplayMetrics());
        this.f1075 = dimension;
        return dimension;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f1055.m10165(0);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f1055.f16912;
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft(), layoutParams.width), 0);
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1066 = false;
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i2;
        int i3;
        float f;
        if (motionEvent.getAction() != 8 || this.f1065) {
            return false;
        }
        if (ji.m6289(motionEvent, 2)) {
            f = motionEvent.getAxisValue(9);
            i2 = 9;
            i3 = (int) motionEvent.getX();
        } else if (ji.m6289(motionEvent, 4194304)) {
            float axisValue = motionEvent.getAxisValue(26);
            i3 = getWidth() / 2;
            i2 = 26;
            f = axisValue;
        } else {
            i2 = 0;
            i3 = 0;
            f = 0.0f;
        }
        if (f == 0.0f) {
            return false;
        }
        m2259(-((int) (getVerticalScrollFactorCompat() * f)), i2, motionEvent, i3, 1, ji.m6289(motionEvent, FragmentTransaction.TRANSIT_FRAGMENT_CLOSE));
        if (i2 != 0) {
            this.f1073.m9887(motionEvent, i2);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int findPointerIndex;
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2 && this.f1065) {
            return true;
        }
        int i2 = action & 255;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    int i3 = this.f1061;
                    if (i3 != -1 && (findPointerIndex = motionEvent.findPointerIndex(i3)) != -1) {
                        int y = (int) motionEvent.getY(findPointerIndex);
                        if (Math.abs(y - this.f1071) > this.O && (getNestedScrollAxes() & 2) == 0) {
                            this.f1065 = true;
                            this.f1071 = y;
                            VelocityTracker velocityTracker = this.f1069;
                            if (velocityTracker == null) {
                                velocityTracker = VelocityTracker.obtain();
                                this.f1069 = velocityTracker;
                            }
                            velocityTracker.addMovement(motionEvent);
                            this.f1062 = 0;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                } else if (i2 != 3) {
                    if (i2 == 6) {
                        m2268(motionEvent);
                    }
                }
            }
            this.f1065 = false;
            this.f1061 = -1;
            VelocityTracker velocityTracker2 = this.f1069;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f1069 = null;
            }
            if (this.f1053.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m2257(0);
        } else {
            int y2 = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            int childCount = getChildCount();
            OverScroller overScroller = this.f1053;
            if (childCount > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y2 >= childAt.getTop() - scrollY && y2 < childAt.getBottom() - scrollY && x >= childAt.getLeft() && x < childAt.getRight()) {
                    this.f1071 = y2;
                    this.f1061 = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f1069;
                    if (velocityTracker3 == null) {
                        this.f1069 = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f1069.addMovement(motionEvent);
                    overScroller.computeScrollOffset();
                    if (!m2256(motionEvent) && overScroller.isFinished()) {
                        z = false;
                    }
                    this.f1065 = z;
                    m2255(2, 0);
                }
            }
            if (!m2256(motionEvent) && overScroller.isFinished()) {
                z = false;
            }
            this.f1065 = z;
            VelocityTracker velocityTracker4 = this.f1069;
            if (velocityTracker4 != null) {
                velocityTracker4.recycle();
                this.f1069 = null;
            }
        }
        return this.f1065;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        super.onLayout(z, i2, i3, i4, i5);
        int i7 = 0;
        this.f1072 = false;
        View view = this.f1064;
        if (view != null && m2254(view, this)) {
            View view2 = this.f1064;
            Rect rect = this.f1054;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int m2270 = m2270(rect);
            if (m2270 != 0) {
                scrollBy(0, m2270);
            }
        }
        this.f1064 = null;
        if (!this.f1066) {
            if (this.f1056 != null) {
                scrollTo(getScrollX(), this.f1056.f1076);
                this.f1056 = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i6 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i6 = 0;
            }
            int paddingTop = ((i5 - i3) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i6 && scrollY >= 0) {
                i7 = paddingTop + scrollY > i6 ? i6 - paddingTop : scrollY;
            }
            if (i7 != scrollY) {
                scrollTo(getScrollX(), i7);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f1066 = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (!this.f1070 || View.MeasureSpec.getMode(i3) == 0 || getChildCount() <= 0) {
            return;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int measuredHeight = childAt.getMeasuredHeight();
        int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
        if (measuredHeight < measuredHeight2) {
            childAt.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        m2264((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.f1055.m10169(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        m2272(i2, i3, iArr, null, 0);
    }

    @Override // i.zo1
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr, int i4) {
        m2272(i2, i3, iArr, null, i4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        m2267(i5, 0, null);
    }

    @Override // i.zo1
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6) {
        m2267(i5, i6, null);
    }

    @Override // i.ap1
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        m2267(i5, i6, iArr);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        onNestedScrollAccepted(view, view2, i2, 0);
    }

    @Override // i.zo1
    public final void onNestedScrollAccepted(View view, View view2, int i2, int i3) {
        bp1 bp1Var = this.f1057;
        if (i3 == 1) {
            bp1Var.f3348 = i2;
        } else {
            bp1Var.f3349 = i2;
        }
        m2255(2, i3);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i2, int i3, boolean z, boolean z2) {
        super.scrollTo(i2, i3);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (i2 == 2) {
            i2 = 130;
        } else if (i2 == 1) {
            i2 = 33;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        View findNextFocus = rect == null ? focusFinder.findNextFocus(this, null, i2) : focusFinder.findNextFocusFromRect(this, rect, i2);
        if (findNextFocus == null || !m2269(findNextFocus, 0, getHeight())) {
            return false;
        }
        return findNextFocus.requestFocus(i2, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f1056 = savedState;
        requestLayout();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, androidx.core.widget.NestedScrollView$SavedState, android.os.Parcelable] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f1076 = getScrollY();
        return baseSavedState;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        View findFocus = findFocus();
        if (findFocus == null || this == findFocus || !m2269(findFocus, 0, i5)) {
            return;
        }
        Rect rect = this.f1054;
        findFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(findFocus, rect);
        int m2270 = m2270(rect);
        if (m2270 != 0) {
            if (this.f1067) {
                m2262(0, m2270, false);
            } else {
                scrollBy(0, m2270);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        return onStartNestedScroll(view, view2, i2, 0);
    }

    @Override // i.zo1
    public final boolean onStartNestedScroll(View view, View view2, int i2, int i3) {
        return (i2 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // i.zo1
    public final void onStopNestedScroll(View view, int i2) {
        bp1 bp1Var = this.f1057;
        if (i2 == 1) {
            bp1Var.f3348 = 0;
        } else {
            bp1Var.f3349 = 0;
        }
        m2257(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
    
        if (r1 != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x01a6, code lost:
    
        m2257(0);
        r6.onRelease();
        r9.onRelease();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x01a0, code lost:
    
        r1.recycle();
        r18.f1069 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x019e, code lost:
    
        if (r1 != null) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0116  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        VelocityTracker velocityTracker;
        int i2;
        float m3778;
        int round;
        if (this.f1069 == null) {
            this.f1069 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1062 = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        float f = 0.0f;
        obtain.offsetLocation(0.0f, this.f1062);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f1048;
            EdgeEffect edgeEffect2 = this.f1049;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker2 = this.f1069;
                velocityTracker2.computeCurrentVelocity(1000, this.f1060);
                int yVelocity = (int) velocityTracker2.getYVelocity(this.f1061);
                if (Math.abs(yVelocity) >= this.f1068) {
                    if (bd3.O(edgeEffect) == 0.0f) {
                        i2 = -yVelocity;
                        if (bd3.O(edgeEffect2) != 0.0f) {
                            if (m2263(edgeEffect2, i2)) {
                                edgeEffect2.onAbsorb(i2);
                            }
                            m2264(i2);
                        } else {
                            float f2 = i2;
                            if (!this.f1055.m10169(0.0f, f2)) {
                                dispatchNestedFling(0.0f, f2, true);
                                m2264(i2);
                            }
                        }
                    } else if (m2263(edgeEffect, yVelocity)) {
                        edgeEffect.onAbsorb(yVelocity);
                    } else {
                        i2 = -yVelocity;
                        m2264(i2);
                    }
                } else if (this.f1053.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f1061 = -1;
                this.f1065 = false;
                velocityTracker = this.f1069;
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f1061);
                if (findPointerIndex != -1) {
                    int y = (int) motionEvent.getY(findPointerIndex);
                    int i3 = this.f1071 - y;
                    float x = motionEvent.getX(findPointerIndex) / getWidth();
                    float height = i3 / getHeight();
                    if (bd3.O(edgeEffect) != 0.0f) {
                        m3778 = -bd3.m3778(edgeEffect, -height, x);
                        if (bd3.O(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                    } else {
                        if (bd3.O(edgeEffect2) != 0.0f) {
                            m3778 = bd3.m3778(edgeEffect2, height, 1.0f - x);
                            if (bd3.O(edgeEffect2) == 0.0f) {
                                edgeEffect2.onRelease();
                            }
                        }
                        round = Math.round(f * getHeight());
                        if (round != 0) {
                            invalidate();
                        }
                        int i4 = i3 - round;
                        if (!this.f1065) {
                            int abs = Math.abs(i4);
                            int i5 = this.O;
                            if (abs > i5) {
                                ViewParent parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                                this.f1065 = true;
                                i4 = i4 > 0 ? i4 - i5 : i4 + i5;
                            }
                        }
                        if (this.f1065) {
                            int m2259 = m2259(i4, 1, motionEvent, (int) motionEvent.getX(findPointerIndex), 0, false);
                            this.f1071 = y - m2259;
                            this.f1062 += m2259;
                        }
                    }
                    f = m3778;
                    round = Math.round(f * getHeight());
                    if (round != 0) {
                    }
                    int i42 = i3 - round;
                    if (!this.f1065) {
                    }
                    if (this.f1065) {
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f1065 && getChildCount() > 0) {
                    if (this.f1053.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        postInvalidateOnAnimation();
                    }
                }
                this.f1061 = -1;
                this.f1065 = false;
                velocityTracker = this.f1069;
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f1071 = (int) motionEvent.getY(actionIndex);
                this.f1061 = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m2268(motionEvent);
                this.f1071 = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f1061));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f1065 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            OverScroller overScroller = this.f1053;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                m2257(1);
            }
            int y2 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f1071 = y2;
            this.f1061 = pointerId;
            m2255(2, 0);
        }
        VelocityTracker velocityTracker3 = this.f1069;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f1072) {
            this.f1064 = view2;
        } else {
            Rect rect = this.f1054;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int m2270 = m2270(rect);
            if (m2270 != 0) {
                scrollBy(0, m2270);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int m2270 = m2270(rect);
        boolean z2 = m2270 != 0;
        if (z2) {
            if (z) {
                scrollBy(0, m2270);
            } else {
                m2262(0, m2270, false);
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.f1069) != null) {
            velocityTracker.recycle();
            this.f1069 = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f1072 = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public final void scrollTo(int i2, int i3) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i2 < 0) {
                i2 = 0;
            } else if (width + i2 > width2) {
                i2 = width2 - width;
            }
            if (height >= height2 || i3 < 0) {
                i3 = 0;
            } else if (height + i3 > height2) {
                i3 = height2 - height;
            }
            if (i2 == getScrollX() && i3 == getScrollY()) {
                return;
            }
            super.scrollTo(i2, i3);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.f1070) {
            this.f1070 = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        yo1 yo1Var = this.f1055;
        if (yo1Var.f16912) {
            ViewGroup viewGroup = yo1Var.f16915;
            u53 u53Var = i63.f7043;
            z53.m10319(viewGroup);
        }
        yo1Var.f16912 = z;
    }

    public void setOnScrollChangeListener(wo1 wo1Var) {
        this.f1074 = wo1Var;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.f1067 = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i2) {
        return this.f1055.m10167(i2, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        m2257(0);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final boolean m2255(int i2, int i3) {
        return this.f1055.m10167(2, i3);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean m2256(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.f1048;
        if (bd3.O(edgeEffect) != 0.0f) {
            bd3.m3778(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z = true;
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.f1049;
        if (bd3.O(edgeEffect2) == 0.0f) {
            return z;
        }
        bd3.m3778(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m2257(int i2) {
        this.f1055.m10168(i2);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean m2258(int i2, int i3, int i4) {
        boolean z;
        int height = getHeight();
        int scrollY = getScrollY();
        int i5 = height + scrollY;
        boolean z2 = i2 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z3 = false;
        for (int i6 = 0; i6 < size; i6++) {
            View view2 = focusables.get(i6);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i3 < bottom && top < i4) {
                boolean z4 = i3 < top && bottom < i4;
                if (view == null) {
                    view = view2;
                    z3 = z4;
                } else {
                    boolean z5 = !z2 ? bottom <= view.getBottom() : top >= view.getTop();
                    if (!z3) {
                        if (z4) {
                            z3 = true;
                        } else if (!z5) {
                        }
                        view = view2;
                    } else if (z4) {
                        if (!z5) {
                        }
                        view = view2;
                    }
                }
            }
        }
        View view3 = view == null ? this : view;
        if (i3 < scrollY || i4 > i5) {
            m2259(z2 ? i3 - scrollY : i4 - i5, -1, null, 0, 1, true);
            z = true;
        } else {
            z = false;
        }
        if (view3 != findFocus()) {
            view3.requestFocus(i2);
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0126  */
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m2259(int i2, int i3, MotionEvent motionEvent, int i4, int i5, boolean z) {
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        VelocityTracker velocityTracker;
        if (i5 == 1) {
            m2255(2, i5);
        }
        boolean m10171 = this.f1055.m10171(0, i2, this.f1059, this.f1058, i5);
        int[] iArr = this.f1058;
        int[] iArr2 = this.f1059;
        if (m10171) {
            i6 = i2 - iArr2[1];
            i7 = iArr[1];
        } else {
            i6 = i2;
            i7 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z4 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z;
        boolean z5 = m2260(i6, 0, scrollY, scrollRange) && !this.f1055.m10165(i5);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().f6587.onScrollProgress(motionEvent.getDeviceId(), motionEvent.getSource(), i3, scrollY2);
        }
        iArr2[1] = 0;
        this.f1055.m10166(0, scrollY2, 0, i6 - scrollY2, this.f1058, i5, iArr2);
        int i8 = i7 + iArr[1];
        int i9 = i6 - iArr2[1];
        int i10 = scrollY + i9;
        EdgeEffect edgeEffect = this.f1049;
        EdgeEffect edgeEffect2 = this.f1048;
        if (i10 < 0) {
            if (z4) {
                bd3.m3778(edgeEffect2, (-i9) / getHeight(), i4 / getWidth());
                if (motionEvent != null) {
                    getScrollFeedbackProvider().f6587.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i3, true);
                }
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i10 > scrollRange && z4) {
            bd3.m3778(edgeEffect, i9 / getHeight(), 1.0f - (i4 / getWidth()));
            if (motionEvent != null) {
                z2 = false;
                getScrollFeedbackProvider().f6587.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i3, false);
            } else {
                z2 = false;
            }
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
            if (edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
                postInvalidateOnAnimation();
                z3 = z2;
            } else {
                z3 = z5;
            }
            if (z3 && i5 == 0 && (velocityTracker = this.f1069) != null) {
                velocityTracker.clear();
            }
            if (i5 == 1) {
                m2257(i5);
                edgeEffect2.onRelease();
                edgeEffect.onRelease();
            }
            return i8;
        }
        z2 = false;
        if (edgeEffect2.isFinished()) {
        }
        postInvalidateOnAnimation();
        z3 = z2;
        if (z3) {
            velocityTracker.clear();
        }
        if (i5 == 1) {
        }
        return i8;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final boolean m2260(int i2, int i3, int i4, int i5) {
        boolean z;
        int i6;
        boolean z2;
        int i7;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i8 = i4 + i2;
        if (i3 > 0 || i3 < 0) {
            z = true;
            i6 = 0;
        } else {
            i6 = i3;
            z = false;
        }
        if (i8 <= i5) {
            if (i8 >= 0) {
                i7 = i8;
                z2 = false;
                if (z2 && !this.f1055.m10165(1)) {
                    this.f1053.springBack(i6, i7, 0, 0, 0, getScrollRange());
                }
                super.scrollTo(i6, i7);
                return z || z2;
            }
            i5 = 0;
        }
        z2 = true;
        i7 = i5;
        if (z2) {
            this.f1053.springBack(i6, i7, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i6, i7);
        if (z) {
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r0 < 0) goto L15;
     */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2261(int i2) {
        int i3 = 0;
        boolean z = i2 == 130;
        int height = getHeight();
        Rect rect = this.f1054;
        if (z) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    i3 = paddingBottom - height;
                    rect.top = i3;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
        }
        int i4 = rect.top;
        int i5 = height + i4;
        rect.bottom = i5;
        m2258(i2, i4, i5);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m2262(int i2, int i3, boolean z) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.f1052 > 250) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int scrollY = getScrollY();
                int max = Math.max(0, Math.min(i3 + scrollY, Math.max(0, height - height2))) - scrollY;
                this.f1053.startScroll(getScrollX(), scrollY, 0, max, m31.DEFAULT_SWIPE_ANIMATION_DURATION);
                if (z) {
                    m2255(2, 1);
                } else {
                    m2257(1);
                }
                this.f1063 = getScrollY();
                postInvalidateOnAnimation();
            } else {
                OverScroller overScroller = this.f1053;
                if (!overScroller.isFinished()) {
                    overScroller.abortAnimation();
                    m2257(1);
                }
                scrollBy(i2, i3);
            }
            this.f1052 = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean m2263(EdgeEffect edgeEffect, int i2) {
        if (i2 > 0) {
            return true;
        }
        float O = bd3.O(edgeEffect) * getHeight();
        float abs = Math.abs(-i2) * 0.35f;
        float f = this.f1051 * 0.015f;
        double log = Math.log(abs / f);
        double d = f1046;
        return ((float) (Math.exp((d / (d - 1.0d)) * log) * ((double) f))) < O;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2264(int i2) {
        if (getChildCount() > 0) {
            this.f1053.fling(getScrollX(), getScrollY(), 0, i2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m2255(2, 1);
            this.f1063 = getScrollY();
            postInvalidateOnAnimation();
            if (Build.VERSION.SDK_INT >= 35) {
                ly.m7047(this, Math.abs(this.f1053.getCurrVelocity()));
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean m2265(int i2) {
        int childCount;
        boolean z = i2 == 130;
        int height = getHeight();
        Rect rect = this.f1054;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return m2258(i2, rect.top, rect.bottom);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m2266(KeyEvent keyEvent) {
        this.f1054.setEmpty();
        int i2 = 130;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 19) {
                    if (keyCode != 20) {
                        if (keyCode != 62) {
                            if (keyCode != 92) {
                                if (keyCode != 93) {
                                    if (keyCode == 122) {
                                        m2261(33);
                                        return false;
                                    }
                                    if (keyCode != 123) {
                                        return false;
                                    }
                                }
                            }
                        } else if (keyEvent.isShiftPressed()) {
                            i2 = 33;
                        }
                        m2261(i2);
                        return false;
                    }
                    if (!keyEvent.isAltPressed()) {
                        return m2271(130);
                    }
                    return m2265(130);
                }
                if (!keyEvent.isAltPressed()) {
                    return m2271(33);
                }
                return m2265(33);
            }
        }
        if (!isFocused() || keyEvent.getKeyCode() == 4) {
            return false;
        }
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
        return (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(130)) ? false : true;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m2267(int i2, int i3, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i2);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f1055.m10166(0, scrollY2, 0, i2 - scrollY2, null, i3, iArr);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m2268(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1061) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.f1071 = (int) motionEvent.getY(i2);
            this.f1061 = motionEvent.getPointerId(i2);
            VelocityTracker velocityTracker = this.f1069;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean m2269(View view, int i2, int i3) {
        Rect rect = this.f1054;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i2 >= getScrollY() && rect.top - i2 <= getScrollY() + i3;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m2270(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i2 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i3 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i2 - verticalFadingEdgeLength : i2;
        int i4 = rect.bottom;
        if (i4 > i3 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i3, (childAt.getBottom() + layoutParams.bottomMargin) - i2);
        }
        if (rect.top >= scrollY || i4 >= i3) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i3 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m2271(int i2) {
        NestedScrollView nestedScrollView;
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i2);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !m2269(findNextFocus, maxScrollAmount, getHeight())) {
            nestedScrollView = this;
            if (i2 == 33 && nestedScrollView.getScrollY() < maxScrollAmount) {
                maxScrollAmount = nestedScrollView.getScrollY();
            } else if (i2 == 130 && nestedScrollView.getChildCount() > 0) {
                View childAt = nestedScrollView.getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((nestedScrollView.getHeight() + nestedScrollView.getScrollY()) - nestedScrollView.getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i2 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            nestedScrollView.m2259(maxScrollAmount, -1, null, 0, 1, true);
        } else {
            Rect rect = this.f1054;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            nestedScrollView = this;
            nestedScrollView.m2259(m2270(rect), -1, null, 0, 1, true);
            findNextFocus.requestFocus(i2);
        }
        if (findFocus != null && findFocus.isFocused() && !nestedScrollView.m2269(findFocus, 0, nestedScrollView.getHeight())) {
            int descendantFocusability = nestedScrollView.getDescendantFocusability();
            nestedScrollView.setDescendantFocusability(131072);
            nestedScrollView.requestFocus();
            nestedScrollView.setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m2272(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return this.f1055.m10171(i2, i3, iArr, null, i4);
    }
}
