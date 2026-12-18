package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.ListView;
import androidx.core.content.ContextCompat;
import i.ap1;
import i.bp1;
import i.i63;
import i.jq;
import i.oq;
import i.pq;
import i.u53;
import i.vk2;
import i.wk2;
import i.xk2;
import i.xo1;
import i.yk2;
import i.ym0;
import i.yo1;
import i.yz1;
import i.z53;
import i.zk2;
import i.zo1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class SwipeRefreshLayout extends ViewGroup implements ap1, zo1, xo1 {

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static final int[] f1561 = {R.attr.enabled};
    public float O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f1562;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f1563;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final bp1 f1564;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public View f1565;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public zk2 f1566;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f1567;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f1568;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final pq f1569;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final int f1570;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public int f1571;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final jq f1572;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f1573;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f1574;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final DecelerateInterpolator f1575;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public int f1576;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final int f1577;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final int[] f1578;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public boolean f1579;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final int[] f1580;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public float f1581;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f1582;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final int f1583;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f1584;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final yo1 f1585;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final int[] f1586;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final wk2 f1587;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final wk2 f1588;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final vk2 f1589;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public boolean f1590;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public xk2 f1591;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public xk2 f1592;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public yk2 f1593;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public boolean f1594;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public int f1595;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public wk2 f1596;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public wk2 f1597;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public final boolean f1598;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f1598 = parcel.readByte() != 0;
        }

        public SavedState(Parcelable parcelable, boolean z) {
            super(parcelable);
            this.f1598 = z;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeByte(this.f1598 ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [i.bp1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11, types: [android.widget.ImageView, android.view.View, i.jq] */
    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1568 = false;
        this.f1562 = -1.0f;
        this.f1586 = new int[2];
        this.f1580 = new int[2];
        this.f1578 = new int[2];
        this.f1574 = -1;
        this.f1573 = -1;
        this.f1589 = new vk2(0, this);
        this.f1587 = new wk2(this, 2);
        this.f1588 = new wk2(this, 3);
        this.f1567 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f1583 = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f1575 = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f1595 = (int) (displayMetrics.density * 40.0f);
        ?? imageView = new ImageView(getContext());
        float f = imageView.getContext().getResources().getDisplayMetrics().density;
        TypedArray obtainStyledAttributes = imageView.getContext().obtainStyledAttributes(yz1.f17053);
        imageView.f7950 = obtainStyledAttributes.getColor(0, -328966);
        obtainStyledAttributes.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        u53 u53Var = i63.f7043;
        z53.m10318(imageView, f * 4.0f);
        shapeDrawable.getPaint().setColor(imageView.f7950);
        imageView.setBackground(shapeDrawable);
        this.f1572 = imageView;
        pq pqVar = new pq(getContext());
        this.f1569 = pqVar;
        pqVar.m8236(1);
        imageView.setImageDrawable(pqVar);
        imageView.setVisibility(8);
        addView(imageView);
        setChildrenDrawingOrderEnabled(true);
        int i2 = (int) (displayMetrics.density * 64.0f);
        this.f1570 = i2;
        this.f1562 = i2;
        this.f1564 = new Object();
        this.f1585 = new yo1(this);
        setNestedScrollingEnabled(true);
        int i3 = -this.f1595;
        this.f1584 = i3;
        this.f1577 = i3;
        m2556(1.0f);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f1561);
        setEnabled(obtainStyledAttributes2.getBoolean(0, true));
        obtainStyledAttributes2.recycle();
    }

    private void setColorViewAlpha(int i2) {
        this.f1572.getBackground().setAlpha(i2);
        this.f1569.setAlpha(i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 285) {
            return super.dispatchKeyEvent(keyEvent);
        }
        m2561(true, true);
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f1585.m10170(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.f1585.m10169(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return this.f1585.m10171(i2, i3, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return this.f1585.m10166(i2, i3, i4, i5, iArr, 0, null);
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i2, int i3) {
        int i4 = this.f1573;
        return i4 >= 0 ? i3 == i2 + (-1) ? i4 : i3 >= i4 ? i3 + 1 : i3 : i3;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        bp1 bp1Var = this.f1564;
        return bp1Var.f3348 | bp1Var.f3349;
    }

    public int getProgressCircleDiameter() {
        return this.f1595;
    }

    public int getProgressViewEndOffset() {
        return this.f1570;
    }

    public int getProgressViewStartOffset() {
        return this.f1577;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f1585.m10165(0);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f1585.f16912;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2557();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int findPointerIndex;
        m2562();
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled() || m2563() || this.f1568 || this.f1579) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i2 = this.f1574;
                    if (i2 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i2)) < 0) {
                        return false;
                    }
                    m2559(motionEvent.getY(findPointerIndex));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex) == this.f1574) {
                            this.f1574 = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                        }
                    }
                }
            }
            this.f1582 = false;
            this.f1574 = -1;
        } else {
            setTargetOffsetTopAndBottom(this.f1577 - this.f1572.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f1574 = pointerId;
            this.f1582 = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.O = motionEvent.getY(findPointerIndex2);
        }
        return this.f1582;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() != 0) {
            if (this.f1565 == null) {
                m2562();
            }
            View view = this.f1565;
            if (view != null) {
                int paddingLeft = getPaddingLeft();
                int paddingTop = getPaddingTop();
                view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
                int measuredWidth2 = this.f1572.getMeasuredWidth();
                int measuredHeight2 = this.f1572.getMeasuredHeight();
                int i6 = measuredWidth / 2;
                int i7 = measuredWidth2 / 2;
                int i8 = this.f1584;
                this.f1572.layout(i6 - i7, i8, i6 + i7, measuredHeight2 + i8);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f1565 == null) {
            m2562();
        }
        View view = this.f1565;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
            this.f1572.measure(View.MeasureSpec.makeMeasureSpec(this.f1595, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f1595, 1073741824));
            this.f1573 = -1;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) == this.f1572) {
                    this.f1573 = i4;
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.f1585.m10170(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.f1585.m10169(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        if (i3 > 0) {
            float f = this.f1563;
            float f2 = 0.0f;
            if (f > 0.0f) {
                float f3 = i3;
                if (f3 > f) {
                    iArr[1] = (int) f;
                    this.f1563 = 0.0f;
                } else {
                    f2 = f - f3;
                    this.f1563 = f2;
                    iArr[1] = i3;
                }
                m2558(f2);
            }
        }
        int i4 = i2 - iArr[0];
        int i5 = i3 - iArr[1];
        int[] iArr2 = this.f1586;
        if (dispatchNestedPreScroll(i4, i5, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // i.zo1
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr, int i4) {
        if (i4 == 0) {
            onNestedPreScroll(view, i2, i3, iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        onNestedScroll(view, i2, i3, i4, i5, 0, this.f1578);
    }

    @Override // i.zo1
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6) {
        onNestedScroll(view, i2, i3, i4, i5, i6, this.f1578);
    }

    @Override // i.ap1
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (i6 == 0) {
            int i7 = iArr[1];
            if (i6 == 0) {
                this.f1585.m10166(i2, i3, i4, i5, this.f1580, i6, iArr);
            }
            int i8 = i5 - (iArr[1] - i7);
            if ((i8 == 0 ? this.f1580[1] + i5 : i8) >= 0 || m2563()) {
                return;
            }
            float abs = this.f1563 + Math.abs(r12);
            this.f1563 = abs;
            m2558(abs);
            iArr[1] = iArr[1] + i8;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        this.f1564.f3349 = i2;
        startNestedScroll(i2 & 2);
        this.f1563 = 0.0f;
        this.f1579 = true;
    }

    @Override // i.zo1
    public final void onNestedScrollAccepted(View view, View view2, int i2, int i3) {
        if (i3 == 0) {
            onNestedScrollAccepted(view, view2, i2);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setRefreshing(savedState.f1598);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.f1568);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        return (!isEnabled() || this.f1568 || (i2 & 2) == 0) ? false : true;
    }

    @Override // i.zo1
    public final boolean onStartNestedScroll(View view, View view2, int i2, int i3) {
        if (i3 == 0) {
            return onStartNestedScroll(view, view2, i2);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.f1564.f3349 = 0;
        this.f1579 = false;
        float f = this.f1563;
        if (f > 0.0f) {
            m2564(f);
            this.f1563 = 0.0f;
        } else {
            post(new ym0(this, 24));
        }
        stopNestedScroll();
    }

    @Override // i.zo1
    public final void onStopNestedScroll(View view, int i2) {
        if (i2 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int pointerId;
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled() || m2563() || this.f1568 || this.f1579) {
            return false;
        }
        if (actionMasked == 0) {
            this.f1574 = motionEvent.getPointerId(0);
            this.f1582 = false;
        } else {
            if (actionMasked == 1) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f1574);
                if (findPointerIndex < 0) {
                    return false;
                }
                if (this.f1582) {
                    float y = (motionEvent.getY(findPointerIndex) - this.f1581) * 0.5f;
                    this.f1582 = false;
                    m2564(y);
                }
                this.f1574 = -1;
                return false;
            }
            if (actionMasked == 2) {
                int findPointerIndex2 = motionEvent.findPointerIndex(this.f1574);
                if (findPointerIndex2 < 0) {
                    return false;
                }
                float y2 = motionEvent.getY(findPointerIndex2);
                m2559(y2);
                if (this.f1582) {
                    float f = (y2 - this.f1581) * 0.5f;
                    if (f <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    m2558(f);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        return false;
                    }
                    pointerId = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    int actionIndex2 = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex2) == this.f1574) {
                        pointerId = motionEvent.getPointerId(actionIndex2 == 0 ? 1 : 0);
                    }
                }
                this.f1574 = pointerId;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        View view;
        if (this.f1594 && (view = this.f1565) != null) {
            u53 u53Var = i63.f7043;
            if (!z53.m10324(view)) {
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void setAnimationProgress(float f) {
        this.f1572.setScaleX(f);
        this.f1572.setScaleY(f);
    }

    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        m2562();
        pq pqVar = this.f1569;
        oq oqVar = pqVar.f11785;
        oqVar.f10854 = iArr;
        oqVar.m7744(0);
        oqVar.m7744(0);
        pqVar.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = ContextCompat.getColor(context, iArr[i2]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i2) {
        this.f1562 = i2;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        m2557();
    }

    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z) {
        this.f1594 = z;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        yo1 yo1Var = this.f1585;
        if (yo1Var.f16912) {
            ViewGroup viewGroup = yo1Var.f16915;
            u53 u53Var = i63.f7043;
            z53.m10319(viewGroup);
        }
        yo1Var.f16912 = z;
    }

    public void setOnChildScrollUpCallback(yk2 yk2Var) {
        this.f1593 = yk2Var;
    }

    public void setOnRefreshListener(zk2 zk2Var) {
        this.f1566 = zk2Var;
    }

    public void setProgressBackgroundColor(int i2) {
        setProgressBackgroundColorSchemeResource(i2);
    }

    public void setProgressBackgroundColorSchemeColor(int i2) {
        this.f1572.setBackgroundColor(i2);
    }

    public void setProgressBackgroundColorSchemeResource(int i2) {
        setProgressBackgroundColorSchemeColor(ContextCompat.getColor(getContext(), i2));
    }

    public void setRefreshing(boolean z) {
        m2561(z, false);
    }

    public void setSize(int i2) {
        if (i2 == 0 || i2 == 1) {
            this.f1595 = (int) (getResources().getDisplayMetrics().density * (i2 == 0 ? 56.0f : 40.0f));
            this.f1572.setImageDrawable(null);
            this.f1569.m8236(i2);
            this.f1572.setImageDrawable(this.f1569);
        }
    }

    public void setSlingshotDistance(int i2) {
        this.f1571 = i2;
    }

    public void setTargetOffsetTopAndBottom(int i2) {
        jq jqVar = this.f1572;
        jqVar.bringToFront();
        u53 u53Var = i63.f7043;
        jqVar.offsetTopAndBottom(i2);
        this.f1584 = jqVar.getTop();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i2) {
        return this.f1585.m10167(i2, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.f1585.m10168(0);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2556(float f) {
        setTargetOffsetTopAndBottom((this.f1576 + ((int) ((this.f1577 - r0) * f))) - this.f1572.getTop());
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m2557() {
        this.f1572.clearAnimation();
        this.f1569.stop();
        this.f1572.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.f1577 - this.f1584);
        this.f1584 = this.f1572.getTop();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2558(float f) {
        xk2 xk2Var;
        xk2 xk2Var2;
        pq pqVar = this.f1569;
        oq oqVar = pqVar.f11785;
        if (!oqVar.f10846) {
            oqVar.f10846 = true;
        }
        pqVar.invalidateSelf();
        float min = Math.min(1.0f, Math.abs(f / this.f1562));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f) - this.f1562;
        int i2 = this.f1571;
        if (i2 <= 0) {
            i2 = this.f1570;
        }
        float f2 = i2;
        double max2 = Math.max(0.0f, Math.min(abs, f2 * 2.0f) / f2) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i3 = this.f1577 + ((int) ((f2 * min) + (f2 * pow * 2.0f)));
        jq jqVar = this.f1572;
        if (jqVar.getVisibility() != 0) {
            jqVar.setVisibility(0);
        }
        jqVar.setScaleX(1.0f);
        jqVar.setScaleY(1.0f);
        float f3 = this.f1562;
        oq oqVar2 = pqVar.f11785;
        if (f < f3) {
            if (oqVar2.f10861 > 76 && ((xk2Var2 = this.f1591) == null || !xk2Var2.hasStarted() || xk2Var2.hasEnded())) {
                xk2 xk2Var3 = new xk2(this, pqVar.f11785.f10861, 76);
                xk2Var3.setDuration(300L);
                jqVar.f7949 = null;
                jqVar.clearAnimation();
                jqVar.startAnimation(xk2Var3);
                this.f1591 = xk2Var3;
            }
        } else if (oqVar2.f10861 < 255 && ((xk2Var = this.f1592) == null || !xk2Var.hasStarted() || xk2Var.hasEnded())) {
            xk2 xk2Var4 = new xk2(this, pqVar.f11785.f10861, 255);
            xk2Var4.setDuration(300L);
            jqVar.f7949 = null;
            jqVar.clearAnimation();
            jqVar.startAnimation(xk2Var4);
            this.f1592 = xk2Var4;
        }
        float min2 = Math.min(0.8f, max * 0.8f);
        oq oqVar3 = pqVar.f11785;
        oqVar3.f10851 = 0.0f;
        oqVar3.f10852 = min2;
        pqVar.invalidateSelf();
        float min3 = Math.min(1.0f, max);
        oq oqVar4 = pqVar.f11785;
        if (min3 != oqVar4.f10849) {
            oqVar4.f10849 = min3;
        }
        pqVar.invalidateSelf();
        pqVar.f11785.f10856 = ((pow * 2.0f) + ((max * 0.4f) - 0.25f)) * 0.5f;
        pqVar.invalidateSelf();
        setTargetOffsetTopAndBottom(i3 - this.f1584);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m2559(float f) {
        float f2 = this.O;
        float f3 = f - f2;
        float f4 = this.f1567;
        if (f3 <= f4 || this.f1582) {
            return;
        }
        this.f1581 = f2 + f4;
        this.f1582 = true;
        this.f1569.setAlpha(76);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m2560(boolean z, boolean z2) {
        if (this.f1568 != z) {
            this.f1590 = z2;
            m2562();
            this.f1568 = z;
            jq jqVar = this.f1572;
            vk2 vk2Var = this.f1589;
            if (!z) {
                wk2 wk2Var = new wk2(this, 1);
                this.f1596 = wk2Var;
                wk2Var.setDuration(150L);
                jqVar.f7949 = vk2Var;
                jqVar.clearAnimation();
                jqVar.startAnimation(this.f1596);
                return;
            }
            this.f1576 = this.f1584;
            wk2 wk2Var2 = this.f1587;
            wk2Var2.reset();
            wk2Var2.setDuration(200L);
            wk2Var2.setInterpolator(this.f1575);
            if (vk2Var != null) {
                jqVar.f7949 = vk2Var;
            }
            jqVar.clearAnimation();
            jqVar.startAnimation(wk2Var2);
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m2561(boolean z, boolean z2) {
        int i2 = 0;
        if (!z || this.f1568 == z) {
            m2560(z, false);
            return;
        }
        this.f1568 = z;
        setTargetOffsetTopAndBottom((this.f1570 + this.f1577) - this.f1584);
        this.f1590 = z2;
        jq jqVar = this.f1572;
        jqVar.setVisibility(0);
        this.f1569.setAlpha(255);
        wk2 wk2Var = new wk2(this, i2);
        this.f1597 = wk2Var;
        wk2Var.setDuration(this.f1583);
        vk2 vk2Var = this.f1589;
        if (vk2Var != null) {
            jqVar.f7949 = vk2Var;
        }
        jqVar.clearAnimation();
        jqVar.startAnimation(this.f1597);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2562() {
        if (this.f1565 == null) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (!childAt.equals(this.f1572)) {
                    this.f1565 = childAt;
                    return;
                }
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m2563() {
        yk2 yk2Var = this.f1593;
        View view = this.f1565;
        return yk2Var != null ? yk2Var.mo3794(this, view) : view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2564(float f) {
        int i2 = 1;
        if (f > this.f1562) {
            m2560(true, true);
            return;
        }
        this.f1568 = false;
        pq pqVar = this.f1569;
        oq oqVar = pqVar.f11785;
        oqVar.f10851 = 0.0f;
        oqVar.f10852 = 0.0f;
        pqVar.invalidateSelf();
        vk2 vk2Var = new vk2(i2, this);
        this.f1576 = this.f1584;
        wk2 wk2Var = this.f1588;
        wk2Var.reset();
        wk2Var.setDuration(200L);
        wk2Var.setInterpolator(this.f1575);
        jq jqVar = this.f1572;
        jqVar.f7949 = vk2Var;
        jqVar.clearAnimation();
        jqVar.startAnimation(wk2Var);
        oq oqVar2 = pqVar.f11785;
        if (oqVar2.f10846) {
            oqVar2.f10846 = false;
        }
        pqVar.invalidateSelf();
    }
}
