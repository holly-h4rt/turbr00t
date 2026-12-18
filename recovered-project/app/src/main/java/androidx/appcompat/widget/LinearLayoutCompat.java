package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.LinearLayout;
import i.i63;
import i.jw0;
import i.t02;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.Set;
import java.util.function.IntFunction;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.appcompat.widget.LinearLayoutCompat";
    public static final int HORIZONTAL = 0;
    private static final int INDEX_BOTTOM = 2;
    private static final int INDEX_CENTER_VERTICAL = 0;
    private static final int INDEX_FILL = 3;
    private static final int INDEX_TOP = 1;
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    public static final int VERTICAL = 1;
    private static final int VERTICAL_GRAVITY_COUNT = 4;
    private boolean mBaselineAligned;
    private int mBaselineAlignedChildIndex;
    private int mBaselineChildTop;
    private Drawable mDivider;
    private int mDividerHeight;
    private int mDividerPadding;
    private int mDividerWidth;
    private int mGravity;
    private int[] mMaxAscent;
    private int[] mMaxDescent;
    private int mOrientation;
    private int mShowDividers;
    private int mTotalLength;
    private boolean mUseLargestChild;
    private float mWeightSum;

    /* compiled from: RBMods */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface DividerMode {
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion {
        private int mBaselineAlignedChildIndexId;
        private int mBaselineAlignedId;
        private int mDividerId;
        private int mDividerPaddingId;
        private int mGravityId;
        private int mMeasureWithLargestChildId;
        private int mOrientationId;
        private boolean mPropertiesMapped = false;
        private int mShowDividersId;
        private int mWeightSumId;

        public void mapProperties(PropertyMapper propertyMapper) {
            this.mBaselineAlignedId = propertyMapper.mapBoolean("baselineAligned", R.attr.baselineAligned);
            this.mBaselineAlignedChildIndexId = propertyMapper.mapInt("baselineAlignedChildIndex", R.attr.baselineAlignedChildIndex);
            this.mGravityId = propertyMapper.mapGravity("gravity", R.attr.gravity);
            this.mOrientationId = propertyMapper.mapIntEnum("orientation", R.attr.orientation, new IntFunction<String>() { // from class: androidx.appcompat.widget.LinearLayoutCompat.InspectionCompanion.1
                @Override // java.util.function.IntFunction
                public String apply(int i2) {
                    return i2 != 0 ? i2 != 1 ? String.valueOf(i2) : "vertical" : "horizontal";
                }
            });
            this.mWeightSumId = propertyMapper.mapFloat("weightSum", R.attr.weightSum);
            this.mDividerId = propertyMapper.mapObject("divider", com.turbr00t.idm.R.attr.divider);
            this.mDividerPaddingId = propertyMapper.mapInt("dividerPadding", com.turbr00t.idm.R.attr.dividerPadding);
            this.mMeasureWithLargestChildId = propertyMapper.mapBoolean("measureWithLargestChild", com.turbr00t.idm.R.attr.measureWithLargestChild);
            this.mShowDividersId = propertyMapper.mapIntFlag("showDividers", com.turbr00t.idm.R.attr.showDividers, new IntFunction<Set<String>>() { // from class: androidx.appcompat.widget.LinearLayoutCompat.InspectionCompanion.2
                @Override // java.util.function.IntFunction
                public Set<String> apply(int i2) {
                    HashSet hashSet = new HashSet();
                    if (i2 == 0) {
                        hashSet.add("none");
                    }
                    if (i2 == 1) {
                        hashSet.add("beginning");
                    }
                    if (i2 == 2) {
                        hashSet.add("middle");
                    }
                    if (i2 == 4) {
                        hashSet.add("end");
                    }
                    return hashSet;
                }
            });
            this.mPropertiesMapped = true;
        }

        public void readProperties(LinearLayoutCompat linearLayoutCompat, PropertyReader propertyReader) {
            if (!this.mPropertiesMapped) {
                throw new InspectionCompanion.UninitializedPropertyMapException();
            }
            propertyReader.readBoolean(this.mBaselineAlignedId, linearLayoutCompat.isBaselineAligned());
            propertyReader.readInt(this.mBaselineAlignedChildIndexId, linearLayoutCompat.getBaselineAlignedChildIndex());
            propertyReader.readGravity(this.mGravityId, linearLayoutCompat.getGravity());
            propertyReader.readIntEnum(this.mOrientationId, linearLayoutCompat.getOrientation());
            propertyReader.readFloat(this.mWeightSumId, linearLayoutCompat.getWeightSum());
            propertyReader.readObject(this.mDividerId, linearLayoutCompat.getDividerDrawable());
            propertyReader.readInt(this.mDividerPaddingId, linearLayoutCompat.getDividerPadding());
            propertyReader.readBoolean(this.mMeasureWithLargestChildId, linearLayoutCompat.isMeasureWithLargestChildEnabled());
            propertyReader.readIntFlag(this.mShowDividersId, linearLayoutCompat.getShowDividers());
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class LayoutParams extends LinearLayout.LayoutParams {
        public LayoutParams(int i2, int i3) {
            super(i2, i3);
        }

        public LayoutParams(int i2, int i3, float f) {
            super(i2, i3, f);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    /* compiled from: RBMods */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface OrientationMode {
    }

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mBaselineAligned = true;
        this.mBaselineAlignedChildIndex = -1;
        this.mBaselineChildTop = 0;
        this.mGravity = 8388659;
        int[] iArr = t02.f13743;
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, iArr, i2, 0);
        i63.m6026(this, context, iArr, attributeSet, obtainStyledAttributes.getWrappedTypeArray(), i2);
        int i3 = obtainStyledAttributes.getInt(1, -1);
        if (i3 >= 0) {
            setOrientation(i3);
        }
        int i4 = obtainStyledAttributes.getInt(0, -1);
        if (i4 >= 0) {
            setGravity(i4);
        }
        boolean z = obtainStyledAttributes.getBoolean(2, true);
        if (!z) {
            setBaselineAligned(z);
        }
        this.mWeightSum = obtainStyledAttributes.getFloat(4, -1.0f);
        this.mBaselineAlignedChildIndex = obtainStyledAttributes.getInt(3, -1);
        this.mUseLargestChild = obtainStyledAttributes.getBoolean(7, false);
        setDividerDrawable(obtainStyledAttributes.getDrawable(5));
        this.mShowDividers = obtainStyledAttributes.getInt(8, 0);
        this.mDividerPadding = obtainStyledAttributes.getDimensionPixelSize(6, 0);
        obtainStyledAttributes.recycle();
    }

    private void forceUniformHeight(int i2, int i3) {
        LinearLayoutCompat linearLayoutCompat;
        int i4;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i5 = 0;
        while (i5 < i2) {
            View virtualChildAt = this.getVirtualChildAt(i5);
            if (virtualChildAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).height == -1) {
                    int i6 = ((LinearLayout.LayoutParams) layoutParams).width;
                    ((LinearLayout.LayoutParams) layoutParams).width = virtualChildAt.getMeasuredWidth();
                    linearLayoutCompat = this;
                    i4 = i3;
                    linearLayoutCompat.measureChildWithMargins(virtualChildAt, i4, 0, makeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) layoutParams).width = i6;
                    i5++;
                    this = linearLayoutCompat;
                    i3 = i4;
                }
            }
            linearLayoutCompat = this;
            i4 = i3;
            i5++;
            this = linearLayoutCompat;
            i3 = i4;
        }
    }

    private void forceUniformWidth(int i2, int i3) {
        LinearLayoutCompat linearLayoutCompat;
        int i4;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i5 = 0;
        while (i5 < i2) {
            View virtualChildAt = this.getVirtualChildAt(i5);
            if (virtualChildAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).width == -1) {
                    int i6 = ((LinearLayout.LayoutParams) layoutParams).height;
                    ((LinearLayout.LayoutParams) layoutParams).height = virtualChildAt.getMeasuredHeight();
                    linearLayoutCompat = this;
                    i4 = i3;
                    linearLayoutCompat.measureChildWithMargins(virtualChildAt, makeMeasureSpec, 0, i4, 0);
                    ((LinearLayout.LayoutParams) layoutParams).height = i6;
                    i5++;
                    this = linearLayoutCompat;
                    i3 = i4;
                }
            }
            linearLayoutCompat = this;
            i4 = i3;
            i5++;
            this = linearLayoutCompat;
            i3 = i4;
        }
    }

    private void setChildFrame(View view, int i2, int i3, int i4, int i5) {
        view.layout(i2, i3, i4 + i2, i5 + i3);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void drawDividersHorizontal(Canvas canvas) {
        int right;
        int left;
        int i2;
        int virtualChildCount = getVirtualChildCount();
        boolean isLayoutRtl = ViewUtils.isLayoutRtl(this);
        for (int i3 = 0; i3 < virtualChildCount; i3++) {
            View virtualChildAt = getVirtualChildAt(i3);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && hasDividerBeforeChildAt(i3)) {
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                drawVerticalDivider(canvas, isLayoutRtl ? virtualChildAt.getRight() + ((LinearLayout.LayoutParams) layoutParams).rightMargin : (virtualChildAt.getLeft() - ((LinearLayout.LayoutParams) layoutParams).leftMargin) - this.mDividerWidth);
            }
        }
        if (hasDividerBeforeChildAt(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            if (virtualChildAt2 != null) {
                LayoutParams layoutParams2 = (LayoutParams) virtualChildAt2.getLayoutParams();
                if (isLayoutRtl) {
                    left = virtualChildAt2.getLeft();
                    i2 = ((LinearLayout.LayoutParams) layoutParams2).leftMargin;
                    right = (left - i2) - this.mDividerWidth;
                } else {
                    right = virtualChildAt2.getRight() + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                }
            } else if (isLayoutRtl) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                i2 = getPaddingRight();
                right = (left - i2) - this.mDividerWidth;
            }
            drawVerticalDivider(canvas, right);
        }
    }

    public void drawDividersVertical(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i2 = 0; i2 < virtualChildCount; i2++) {
            View virtualChildAt = getVirtualChildAt(i2);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && hasDividerBeforeChildAt(i2)) {
                drawHorizontalDivider(canvas, (virtualChildAt.getTop() - ((LinearLayout.LayoutParams) ((LayoutParams) virtualChildAt.getLayoutParams())).topMargin) - this.mDividerHeight);
            }
        }
        if (hasDividerBeforeChildAt(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            drawHorizontalDivider(canvas, virtualChildAt2 == null ? (getHeight() - getPaddingBottom()) - this.mDividerHeight : virtualChildAt2.getBottom() + ((LinearLayout.LayoutParams) ((LayoutParams) virtualChildAt2.getLayoutParams())).bottomMargin);
        }
    }

    public void drawHorizontalDivider(Canvas canvas, int i2) {
        this.mDivider.setBounds(getPaddingLeft() + this.mDividerPadding, i2, (getWidth() - getPaddingRight()) - this.mDividerPadding, this.mDividerHeight + i2);
        this.mDivider.draw(canvas);
    }

    public void drawVerticalDivider(Canvas canvas, int i2) {
        this.mDivider.setBounds(i2, getPaddingTop() + this.mDividerPadding, this.mDividerWidth + i2, (getHeight() - getPaddingBottom()) - this.mDividerPadding);
        this.mDivider.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        int i2 = this.mOrientation;
        if (i2 == 0) {
            return new LayoutParams(-2, -2);
        }
        if (i2 == 1) {
            return new LayoutParams(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // android.view.View
    public int getBaseline() {
        String str;
        int i2;
        if (this.mBaselineAlignedChildIndex < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i3 = this.mBaselineAlignedChildIndex;
        if (childCount > i3) {
            View childAt = getChildAt(i3);
            int baseline = childAt.getBaseline();
            if (baseline != -1) {
                int i4 = this.mBaselineChildTop;
                if (this.mOrientation == 1 && (i2 = this.mGravity & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) != 48) {
                    if (i2 == 16) {
                        i4 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.mTotalLength) / 2;
                    } else if (i2 == 80) {
                        i4 = ((getBottom() - getTop()) - getPaddingBottom()) - this.mTotalLength;
                    }
                }
                return i4 + ((LinearLayout.LayoutParams) ((LayoutParams) childAt.getLayoutParams())).topMargin + baseline;
            }
            if (this.mBaselineAlignedChildIndex == 0) {
                return -1;
            }
            str = "mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.";
        } else {
            str = "mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.";
        }
        jw0.m6363(str);
        return 0;
    }

    public int getBaselineAlignedChildIndex() {
        return this.mBaselineAlignedChildIndex;
    }

    public int getChildrenSkipCount(View view, int i2) {
        return 0;
    }

    public Drawable getDividerDrawable() {
        return this.mDivider;
    }

    public int getDividerPadding() {
        return this.mDividerPadding;
    }

    public int getDividerWidth() {
        return this.mDividerWidth;
    }

    public int getGravity() {
        return this.mGravity;
    }

    public int getLocationOffset(View view) {
        return 0;
    }

    public int getNextLocationOffset(View view) {
        return 0;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getShowDividers() {
        return this.mShowDividers;
    }

    public View getVirtualChildAt(int i2) {
        return getChildAt(i2);
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.mWeightSum;
    }

    public boolean hasDividerBeforeChildAt(int i2) {
        if (i2 != 0) {
            int childCount = getChildCount();
            int i3 = this.mShowDividers;
            if (i2 != childCount) {
                if ((i3 & 2) == 0) {
                    return false;
                }
                for (int i4 = i2 - 1; i4 >= 0; i4--) {
                    if (getChildAt(i4).getVisibility() == 8) {
                    }
                }
                return false;
            }
            if ((i3 & 4) == 0) {
                return false;
            }
        } else if ((this.mShowDividers & 1) == 0) {
            return false;
        }
        return true;
    }

    public boolean isBaselineAligned() {
        return this.mBaselineAligned;
    }

    public boolean isMeasureWithLargestChildEnabled() {
        return this.mUseLargestChild;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void layoutHorizontal(int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        char c;
        boolean z;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean isLayoutRtl = ViewUtils.isLayoutRtl(this);
        int paddingTop = getPaddingTop();
        int i16 = i5 - i3;
        int paddingBottom = i16 - getPaddingBottom();
        int paddingBottom2 = (i16 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i17 = this.mGravity;
        int i18 = i17 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        boolean z2 = this.mBaselineAligned;
        int[] iArr = this.mMaxAscent;
        int[] iArr2 = this.mMaxDescent;
        int absoluteGravity = Gravity.getAbsoluteGravity(8388615 & i17, getLayoutDirection());
        char c2 = 2;
        boolean z3 = true;
        int paddingLeft = absoluteGravity != 1 ? absoluteGravity != 5 ? getPaddingLeft() : ((getPaddingLeft() + i4) - i2) - this.mTotalLength : getPaddingLeft() + (((i4 - i2) - this.mTotalLength) / 2);
        if (isLayoutRtl) {
            i6 = virtualChildCount - 1;
            i7 = -1;
        } else {
            i6 = 0;
            i7 = 1;
        }
        int i19 = 0;
        while (i19 < virtualChildCount) {
            int i20 = (i7 * i19) + i6;
            int i21 = i19;
            View virtualChildAt = getVirtualChildAt(i20);
            if (virtualChildAt == null) {
                paddingLeft = measureNullChild(i20) + paddingLeft;
                i9 = i21;
                i8 = paddingTop;
                c = c2;
                z = z3;
            } else {
                c = c2;
                z = z3;
                if (virtualChildAt.getVisibility() != 8) {
                    int measuredWidth = virtualChildAt.getMeasuredWidth();
                    int measuredHeight = virtualChildAt.getMeasuredHeight();
                    LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                    int i22 = paddingLeft;
                    if (z2) {
                        i10 = measuredHeight;
                        if (((LinearLayout.LayoutParams) layoutParams).height != -1) {
                            i11 = virtualChildAt.getBaseline();
                            i12 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                            if (i12 < 0) {
                                i12 = i18;
                            }
                            i13 = i12 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                            i8 = paddingTop;
                            if (i13 == 16) {
                                if (i13 == 48) {
                                    i14 = i8 + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                                    if (i11 != -1) {
                                        i14 = (iArr[z ? 1 : 0] - i11) + i14;
                                    }
                                } else if (i13 != 80) {
                                    i14 = i8;
                                } else {
                                    i14 = (paddingBottom - i10) - ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                                    if (i11 != -1) {
                                        i15 = iArr2[c] - (virtualChildAt.getMeasuredHeight() - i11);
                                    }
                                }
                                int i23 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + (hasDividerBeforeChildAt(i20) ? i22 + this.mDividerWidth : i22);
                                setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + i23, i14, measuredWidth, i10);
                                int nextLocationOffset = getNextLocationOffset(virtualChildAt) + ((LinearLayout.LayoutParams) layoutParams).rightMargin + measuredWidth + i23;
                                i9 = getChildrenSkipCount(virtualChildAt, i20) + i21;
                                paddingLeft = nextLocationOffset;
                            } else {
                                i14 = ((paddingBottom2 - i10) / 2) + i8 + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                                i15 = ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                            }
                            i14 -= i15;
                            int i232 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + (hasDividerBeforeChildAt(i20) ? i22 + this.mDividerWidth : i22);
                            setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + i232, i14, measuredWidth, i10);
                            int nextLocationOffset2 = getNextLocationOffset(virtualChildAt) + ((LinearLayout.LayoutParams) layoutParams).rightMargin + measuredWidth + i232;
                            i9 = getChildrenSkipCount(virtualChildAt, i20) + i21;
                            paddingLeft = nextLocationOffset2;
                        }
                    } else {
                        i10 = measuredHeight;
                    }
                    i11 = -1;
                    i12 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                    if (i12 < 0) {
                    }
                    i13 = i12 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                    i8 = paddingTop;
                    if (i13 == 16) {
                    }
                    i14 -= i15;
                    int i2322 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + (hasDividerBeforeChildAt(i20) ? i22 + this.mDividerWidth : i22);
                    setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + i2322, i14, measuredWidth, i10);
                    int nextLocationOffset22 = getNextLocationOffset(virtualChildAt) + ((LinearLayout.LayoutParams) layoutParams).rightMargin + measuredWidth + i2322;
                    i9 = getChildrenSkipCount(virtualChildAt, i20) + i21;
                    paddingLeft = nextLocationOffset22;
                } else {
                    i8 = paddingTop;
                    i9 = i21;
                }
            }
            i19 = i9 + 1;
            c2 = c;
            z3 = z;
            paddingTop = i8;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void layoutVertical(int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        LinearLayoutCompat linearLayoutCompat;
        int paddingLeft = getPaddingLeft();
        int i8 = i4 - i2;
        int paddingRight = i8 - getPaddingRight();
        int paddingRight2 = (i8 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i9 = this.mGravity;
        int i10 = i9 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int i11 = i9 & 8388615;
        int paddingTop = i10 != 16 ? i10 != 80 ? getPaddingTop() : ((getPaddingTop() + i5) - i3) - this.mTotalLength : (((i5 - i3) - this.mTotalLength) / 2) + getPaddingTop();
        int i12 = 0;
        while (i12 < virtualChildCount) {
            View virtualChildAt = this.getVirtualChildAt(i12);
            if (virtualChildAt == null) {
                paddingTop += this.measureNullChild(i12);
            } else if (virtualChildAt.getVisibility() != 8) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight = virtualChildAt.getMeasuredHeight();
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                int i13 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                if (i13 < 0) {
                    i13 = i11;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i13, this.getLayoutDirection()) & 7;
                if (absoluteGravity == 1) {
                    i6 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                } else if (absoluteGravity != 5) {
                    i7 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + paddingLeft;
                    int i14 = i7;
                    if (this.hasDividerBeforeChildAt(i12)) {
                        paddingTop += this.mDividerHeight;
                    }
                    int i15 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    linearLayoutCompat = this;
                    linearLayoutCompat.setChildFrame(virtualChildAt, i14, this.getLocationOffset(virtualChildAt) + i15, measuredWidth, measuredHeight);
                    int nextLocationOffset = linearLayoutCompat.getNextLocationOffset(virtualChildAt) + measuredHeight + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + i15;
                    i12 += linearLayoutCompat.getChildrenSkipCount(virtualChildAt, i12);
                    paddingTop = nextLocationOffset;
                    i12++;
                    this = linearLayoutCompat;
                } else {
                    i6 = paddingRight - measuredWidth;
                }
                i7 = i6 - ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                int i142 = i7;
                if (this.hasDividerBeforeChildAt(i12)) {
                }
                int i152 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                linearLayoutCompat = this;
                linearLayoutCompat.setChildFrame(virtualChildAt, i142, this.getLocationOffset(virtualChildAt) + i152, measuredWidth, measuredHeight);
                int nextLocationOffset2 = linearLayoutCompat.getNextLocationOffset(virtualChildAt) + measuredHeight + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + i152;
                i12 += linearLayoutCompat.getChildrenSkipCount(virtualChildAt, i12);
                paddingTop = nextLocationOffset2;
                i12++;
                this = linearLayoutCompat;
            }
            linearLayoutCompat = this;
            i12++;
            this = linearLayoutCompat;
        }
    }

    public void measureChildBeforeLayout(View view, int i2, int i3, int i4, int i5, int i6) {
        measureChildWithMargins(view, i3, i4, i5, i6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x0384, code lost:
    
        if (r15 > 0) goto L162;
     */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0406  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void measureHorizontal(int i2, int i3) {
        int[] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z;
        int baseline;
        int i11;
        int i12;
        int childrenSkipCount;
        int i13;
        int i14;
        int i15;
        int[] iArr2;
        int i16;
        int i17;
        boolean z2;
        int i18;
        int[] iArr3;
        int i19;
        int i20;
        int i21;
        boolean z3;
        boolean z4;
        int baseline2;
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int[] iArr4 = this.mMaxAscent;
        if (iArr4 == null || (iArr = this.mMaxDescent) == null) {
            iArr4 = new int[4];
            this.mMaxAscent = iArr4;
            iArr = new int[4];
            this.mMaxDescent = iArr;
        }
        int[] iArr5 = iArr4;
        int[] iArr6 = iArr;
        iArr5[3] = -1;
        iArr5[2] = -1;
        iArr5[1] = -1;
        iArr5[0] = -1;
        iArr6[3] = -1;
        iArr6[2] = -1;
        iArr6[1] = -1;
        iArr6[0] = -1;
        boolean z5 = this.mBaselineAligned;
        boolean z6 = this.mUseLargestChild;
        int i22 = 1073741824;
        boolean z7 = mode == 1073741824;
        boolean z8 = z6;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = true;
        float f = 0.0f;
        int i27 = 0;
        int i28 = 0;
        while (true) {
            i4 = i25;
            if (i23 >= virtualChildCount) {
                break;
            }
            boolean z12 = z5;
            View virtualChildAt = getVirtualChildAt(i23);
            if (virtualChildAt == null) {
                this.mTotalLength = measureNullChild(i23) + this.mTotalLength;
            } else if (virtualChildAt.getVisibility() == 8) {
                i23 += getChildrenSkipCount(virtualChildAt, i23);
            } else {
                if (hasDividerBeforeChildAt(i23)) {
                    this.mTotalLength += this.mDividerWidth;
                }
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                float f2 = ((LinearLayout.LayoutParams) layoutParams).weight;
                f += f2;
                if (mode == i22 && ((LinearLayout.LayoutParams) layoutParams).width == 0 && f2 > 0.0f) {
                    int i29 = this.mTotalLength;
                    int i30 = ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                    int i31 = i23;
                    int i32 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    if (z7) {
                        this.mTotalLength = i30 + i32 + i29;
                    } else {
                        this.mTotalLength = Math.max(i29, i30 + i29 + i32);
                    }
                    if (z12) {
                        virtualChildAt.measure(0, 0);
                    } else {
                        z9 = true;
                    }
                    iArr2 = iArr6;
                    i16 = i4;
                    i17 = i24;
                    z2 = z8;
                    i18 = mode;
                    iArr3 = iArr5;
                    i20 = i31;
                    i19 = 1073741824;
                    i21 = virtualChildCount;
                } else {
                    int i33 = i23;
                    if (((LinearLayout.LayoutParams) layoutParams).width != 0 || f2 <= 0.0f) {
                        i13 = Integer.MIN_VALUE;
                    } else {
                        ((LinearLayout.LayoutParams) layoutParams).width = -2;
                        i13 = 0;
                    }
                    if (f == 0.0f) {
                        int i34 = i24;
                        i15 = this.mTotalLength;
                        i14 = i34;
                    } else {
                        i14 = i24;
                        i15 = 0;
                    }
                    iArr2 = iArr6;
                    i16 = i4;
                    i17 = i14;
                    z2 = z8;
                    i18 = mode;
                    iArr3 = iArr5;
                    i19 = 1073741824;
                    int i35 = i13;
                    i20 = i33;
                    i21 = virtualChildCount;
                    measureChildBeforeLayout(virtualChildAt, i20, i2, i15, i3, 0);
                    if (i35 != Integer.MIN_VALUE) {
                        ((LinearLayout.LayoutParams) layoutParams).width = i35;
                    }
                    int measuredWidth = virtualChildAt.getMeasuredWidth();
                    int i36 = this.mTotalLength;
                    int i37 = ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                    int i38 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    if (z7) {
                        this.mTotalLength = getNextLocationOffset(virtualChildAt) + i37 + measuredWidth + i38 + i36;
                    } else {
                        this.mTotalLength = Math.max(i36, getNextLocationOffset(virtualChildAt) + i36 + measuredWidth + i37 + i38);
                    }
                    if (z2) {
                        i26 = Math.max(measuredWidth, i26);
                    }
                }
                if (mode2 == i19 || ((LinearLayout.LayoutParams) layoutParams).height != -1) {
                    z3 = false;
                } else {
                    z3 = true;
                    z10 = true;
                }
                int i39 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                int measuredHeight = virtualChildAt.getMeasuredHeight() + i39;
                int combineMeasuredStates = View.combineMeasuredStates(i16, virtualChildAt.getMeasuredState());
                if (!z12 || (baseline2 = virtualChildAt.getBaseline()) == -1) {
                    z4 = z3;
                } else {
                    int i40 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                    if (i40 < 0) {
                        i40 = this.mGravity;
                    }
                    int i41 = (((i40 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) >> 4) & 6) >> 1;
                    z4 = z3;
                    iArr3[i41] = Math.max(iArr3[i41], baseline2);
                    iArr2[i41] = Math.max(iArr2[i41], measuredHeight - baseline2);
                }
                i27 = Math.max(i27, measuredHeight);
                z11 = z11 && ((LinearLayout.LayoutParams) layoutParams).height == -1;
                if (((LinearLayout.LayoutParams) layoutParams).weight > 0.0f) {
                    if (!z4) {
                        i39 = measuredHeight;
                    }
                    i28 = Math.max(i28, i39);
                    i24 = i17;
                } else {
                    if (!z4) {
                        i39 = measuredHeight;
                    }
                    i24 = Math.max(i17, i39);
                }
                i23 = i20 + getChildrenSkipCount(virtualChildAt, i20);
                i25 = combineMeasuredStates;
                i23++;
                iArr6 = iArr2;
                z8 = z2;
                z5 = z12;
                mode = i18;
                virtualChildCount = i21;
                iArr5 = iArr3;
                i22 = 1073741824;
            }
            z2 = z8;
            i21 = virtualChildCount;
            i18 = mode;
            iArr3 = iArr5;
            i25 = i4;
            iArr2 = iArr6;
            i23++;
            iArr6 = iArr2;
            z8 = z2;
            z5 = z12;
            mode = i18;
            virtualChildCount = i21;
            iArr5 = iArr3;
            i22 = 1073741824;
        }
        int[] iArr7 = iArr6;
        int i42 = i4;
        boolean z13 = z5;
        int i43 = i24;
        boolean z14 = z8;
        int i44 = virtualChildCount;
        int i45 = mode;
        int[] iArr8 = iArr5;
        if (this.mTotalLength > 0) {
            i5 = i44;
            if (hasDividerBeforeChildAt(i5)) {
                this.mTotalLength += this.mDividerWidth;
            }
        } else {
            i5 = i44;
        }
        int i46 = iArr8[1];
        if (i46 != -1 || iArr8[0] != -1 || iArr8[2] != -1 || iArr8[3] != -1) {
            i27 = Math.max(i27, Math.max(iArr7[3], Math.max(iArr7[0], Math.max(iArr7[1], iArr7[2]))) + Math.max(iArr8[3], Math.max(iArr8[0], Math.max(i46, iArr8[2]))));
        }
        int i47 = i45;
        if (z14 && (i47 == Integer.MIN_VALUE || i47 == 0)) {
            this.mTotalLength = 0;
            int i48 = 0;
            while (i48 < i5) {
                View virtualChildAt2 = getVirtualChildAt(i48);
                if (virtualChildAt2 == null) {
                    this.mTotalLength = measureNullChild(i48) + this.mTotalLength;
                } else if (virtualChildAt2.getVisibility() == 8) {
                    childrenSkipCount = i48 + getChildrenSkipCount(virtualChildAt2, i48);
                    i48 = childrenSkipCount + 1;
                } else {
                    LayoutParams layoutParams2 = (LayoutParams) virtualChildAt2.getLayoutParams();
                    int i49 = this.mTotalLength;
                    if (z7) {
                        this.mTotalLength = getNextLocationOffset(virtualChildAt2) + ((LinearLayout.LayoutParams) layoutParams2).leftMargin + i26 + ((LinearLayout.LayoutParams) layoutParams2).rightMargin + i49;
                    } else {
                        i12 = i48;
                        this.mTotalLength = Math.max(i49, getNextLocationOffset(virtualChildAt2) + i49 + i26 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin);
                        childrenSkipCount = i12;
                        i48 = childrenSkipCount + 1;
                    }
                }
                i12 = i48;
                childrenSkipCount = i12;
                i48 = childrenSkipCount + 1;
            }
        }
        int paddingRight = getPaddingRight() + getPaddingLeft() + this.mTotalLength;
        this.mTotalLength = paddingRight;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i2, 0);
        int i50 = (16777215 & resolveSizeAndState) - this.mTotalLength;
        if (z9 || (i50 != 0 && f > 0.0f)) {
            float f3 = this.mWeightSum;
            if (f3 > 0.0f) {
                f = f3;
            }
            iArr8[3] = -1;
            iArr8[2] = -1;
            iArr8[1] = -1;
            iArr8[0] = -1;
            iArr7[3] = -1;
            iArr7[2] = -1;
            iArr7[1] = -1;
            iArr7[0] = -1;
            this.mTotalLength = 0;
            int i51 = -1;
            int i52 = 0;
            while (i52 < i5) {
                View virtualChildAt3 = getVirtualChildAt(i52);
                if (virtualChildAt3 == null || virtualChildAt3.getVisibility() == 8) {
                    i8 = i47;
                    i9 = resolveSizeAndState;
                } else {
                    LayoutParams layoutParams3 = (LayoutParams) virtualChildAt3.getLayoutParams();
                    float f4 = ((LinearLayout.LayoutParams) layoutParams3).weight;
                    if (f4 > 0.0f) {
                        int i53 = (int) ((i50 * f4) / f);
                        f -= f4;
                        i50 -= i53;
                        i9 = resolveSizeAndState;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin, ((LinearLayout.LayoutParams) layoutParams3).height);
                        if (((LinearLayout.LayoutParams) layoutParams3).width != 0 || i47 != 1073741824) {
                            int measuredWidth2 = virtualChildAt3.getMeasuredWidth() + i53;
                            if (measuredWidth2 >= 0) {
                                i53 = measuredWidth2;
                                virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(i53, 1073741824), childMeasureSpec);
                                i42 = View.combineMeasuredStates(i42, virtualChildAt3.getMeasuredState() & (-16777216));
                            }
                            i53 = 0;
                            virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(i53, 1073741824), childMeasureSpec);
                            i42 = View.combineMeasuredStates(i42, virtualChildAt3.getMeasuredState() & (-16777216));
                        }
                    } else {
                        i9 = resolveSizeAndState;
                    }
                    int i54 = this.mTotalLength;
                    int measuredWidth3 = virtualChildAt3.getMeasuredWidth();
                    int i55 = ((LinearLayout.LayoutParams) layoutParams3).leftMargin;
                    i8 = i47;
                    int i56 = ((LinearLayout.LayoutParams) layoutParams3).rightMargin;
                    this.mTotalLength = z7 ? getNextLocationOffset(virtualChildAt3) + measuredWidth3 + i55 + i56 + i54 : Math.max(i54, getNextLocationOffset(virtualChildAt3) + measuredWidth3 + i54 + i55 + i56);
                    boolean z15 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) layoutParams3).height == -1;
                    int i57 = ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin;
                    int measuredHeight2 = virtualChildAt3.getMeasuredHeight() + i57;
                    i51 = Math.max(i51, measuredHeight2);
                    if (!z15) {
                        i57 = measuredHeight2;
                    }
                    int max = Math.max(i43, i57);
                    if (z11) {
                        i10 = -1;
                        if (((LinearLayout.LayoutParams) layoutParams3).height == -1) {
                            z = true;
                            if (z13 && (baseline = virtualChildAt3.getBaseline()) != i10) {
                                i11 = ((LinearLayout.LayoutParams) layoutParams3).gravity;
                                if (i11 < 0) {
                                    i11 = this.mGravity;
                                }
                                int i58 = (((i11 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) >> 4) & 6) >> 1;
                                iArr8[i58] = Math.max(iArr8[i58], baseline);
                                iArr7[i58] = Math.max(iArr7[i58], measuredHeight2 - baseline);
                            }
                            i43 = max;
                            z11 = z;
                        }
                    } else {
                        i10 = -1;
                    }
                    z = false;
                    if (z13) {
                        i11 = ((LinearLayout.LayoutParams) layoutParams3).gravity;
                        if (i11 < 0) {
                        }
                        int i582 = (((i11 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) >> 4) & 6) >> 1;
                        iArr8[i582] = Math.max(iArr8[i582], baseline);
                        iArr7[i582] = Math.max(iArr7[i582], measuredHeight2 - baseline);
                    }
                    i43 = max;
                    z11 = z;
                }
                i52++;
                resolveSizeAndState = i9;
                i47 = i8;
            }
            i6 = resolveSizeAndState;
            i7 = -16777216;
            this.mTotalLength = getPaddingRight() + getPaddingLeft() + this.mTotalLength;
            int i59 = iArr8[1];
            i27 = (i59 == -1 && iArr8[0] == -1 && iArr8[2] == -1 && iArr8[3] == -1) ? i51 : Math.max(i51, Math.max(iArr7[3], Math.max(iArr7[0], Math.max(iArr7[1], iArr7[2]))) + Math.max(iArr8[3], Math.max(iArr8[0], Math.max(i59, iArr8[2]))));
        } else {
            int max2 = Math.max(i43, i28);
            if (z14 && i47 != 1073741824) {
                for (int i60 = 0; i60 < i5; i60++) {
                    View virtualChildAt4 = getVirtualChildAt(i60);
                    if (virtualChildAt4 != null && virtualChildAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((LayoutParams) virtualChildAt4.getLayoutParams())).weight > 0.0f) {
                        virtualChildAt4.measure(View.MeasureSpec.makeMeasureSpec(i26, 1073741824), View.MeasureSpec.makeMeasureSpec(virtualChildAt4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i6 = resolveSizeAndState;
            i43 = max2;
            i7 = -16777216;
        }
        int i61 = i42;
        if (z11 || mode2 == 1073741824) {
            i43 = i27;
        }
        setMeasuredDimension(i6 | (i61 & i7), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + i43, getSuggestedMinimumHeight()), i3, i61 << 16));
        if (z10) {
            forceUniformHeight(i5, i2);
        }
    }

    public int measureNullChild(int i2) {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:148:0x029e, code lost:
    
        if (r21 > 0) goto L131;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void measureVertical(int i2, int i3) {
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
        int i14;
        int i15;
        View view;
        boolean z;
        int i16;
        int i17;
        boolean z2;
        int i18;
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int i19 = this.mBaselineAlignedChildIndex;
        boolean z3 = this.mUseLargestChild;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        boolean z4 = false;
        boolean z5 = false;
        float f = 0.0f;
        boolean z6 = true;
        while (true) {
            int i26 = 8;
            float f2 = f;
            if (i20 >= virtualChildCount) {
                int i27 = i21;
                int i28 = virtualChildCount;
                int i29 = mode2;
                boolean z7 = z3;
                int i30 = i22;
                int i31 = i23;
                int i32 = i24;
                if (this.mTotalLength > 0) {
                    i4 = i28;
                    if (hasDividerBeforeChildAt(i4)) {
                        this.mTotalLength += this.mDividerHeight;
                    }
                } else {
                    i4 = i28;
                }
                int i33 = i29;
                if (z7 && (i33 == Integer.MIN_VALUE || i33 == 0)) {
                    this.mTotalLength = 0;
                    int i34 = 0;
                    while (i34 < i4) {
                        View virtualChildAt = getVirtualChildAt(i34);
                        if (virtualChildAt == null) {
                            this.mTotalLength = measureNullChild(i34) + this.mTotalLength;
                        } else if (virtualChildAt.getVisibility() == i26) {
                            i34 += getChildrenSkipCount(virtualChildAt, i34);
                        } else {
                            LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                            int i35 = this.mTotalLength;
                            this.mTotalLength = Math.max(i35, getNextLocationOffset(virtualChildAt) + i35 + i32 + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin);
                        }
                        i34++;
                        i26 = 8;
                    }
                }
                int paddingBottom = getPaddingBottom() + getPaddingTop() + this.mTotalLength;
                this.mTotalLength = paddingBottom;
                int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i3, 0);
                int i36 = (16777215 & resolveSizeAndState) - this.mTotalLength;
                if (z4 || (i36 != 0 && f2 > 0.0f)) {
                    float f3 = this.mWeightSum;
                    if (f3 <= 0.0f) {
                        f3 = f2;
                    }
                    this.mTotalLength = 0;
                    float f4 = f3;
                    int i37 = i36;
                    int i38 = 0;
                    while (i38 < i4) {
                        View virtualChildAt2 = getVirtualChildAt(i38);
                        if (virtualChildAt2.getVisibility() == 8) {
                            i6 = i33;
                            i7 = i38;
                        } else {
                            LayoutParams layoutParams2 = (LayoutParams) virtualChildAt2.getLayoutParams();
                            float f5 = ((LinearLayout.LayoutParams) layoutParams2).weight;
                            if (f5 > 0.0f) {
                                i7 = i38;
                                int i39 = (int) ((i37 * f5) / f4);
                                f4 -= f5;
                                i37 -= i39;
                                int i40 = i39;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin, ((LinearLayout.LayoutParams) layoutParams2).width);
                                if (((LinearLayout.LayoutParams) layoutParams2).height != 0 || i33 != 1073741824) {
                                    int measuredHeight = virtualChildAt2.getMeasuredHeight() + i40;
                                    if (measuredHeight >= 0) {
                                        i40 = measuredHeight;
                                        i9 = i40;
                                    }
                                    i9 = 0;
                                }
                                i6 = i33;
                                virtualChildAt2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                                i27 = View.combineMeasuredStates(i27, virtualChildAt2.getMeasuredState() & (-256));
                            } else {
                                i6 = i33;
                                i7 = i38;
                            }
                            int i41 = ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                            int measuredWidth = virtualChildAt2.getMeasuredWidth() + i41;
                            int max = Math.max(i25, measuredWidth);
                            if (mode != 1073741824) {
                                i8 = -1;
                                if (((LinearLayout.LayoutParams) layoutParams2).width == -1) {
                                    measuredWidth = i41;
                                }
                            } else {
                                i8 = -1;
                            }
                            int max2 = Math.max(i30, measuredWidth);
                            boolean z8 = z6 && ((LinearLayout.LayoutParams) layoutParams2).width == i8;
                            int i42 = this.mTotalLength;
                            this.mTotalLength = Math.max(i42, getNextLocationOffset(virtualChildAt2) + virtualChildAt2.getMeasuredHeight() + i42 + ((LinearLayout.LayoutParams) layoutParams2).topMargin + ((LinearLayout.LayoutParams) layoutParams2).bottomMargin);
                            i25 = max;
                            z6 = z8;
                            i30 = max2;
                        }
                        i38 = i7 + 1;
                        i33 = i6;
                    }
                    this.mTotalLength = getPaddingBottom() + getPaddingTop() + this.mTotalLength;
                    i5 = i30;
                } else {
                    i5 = Math.max(i30, i31);
                    if (z7 && i33 != 1073741824) {
                        for (int i43 = 0; i43 < i4; i43++) {
                            View virtualChildAt3 = getVirtualChildAt(i43);
                            if (virtualChildAt3 != null && virtualChildAt3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((LayoutParams) virtualChildAt3.getLayoutParams())).weight > 0.0f) {
                                virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(virtualChildAt3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i32, 1073741824));
                            }
                        }
                    }
                }
                if (z6 || mode == 1073741824) {
                    i5 = i25;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + i5, getSuggestedMinimumWidth()), i2, i27), resolveSizeAndState);
                if (z5) {
                    forceUniformWidth(i4, i3);
                    return;
                }
                return;
            }
            View virtualChildAt4 = getVirtualChildAt(i20);
            if (virtualChildAt4 == null) {
                this.mTotalLength = measureNullChild(i20) + this.mTotalLength;
            } else if (virtualChildAt4.getVisibility() == 8) {
                i20 += getChildrenSkipCount(virtualChildAt4, i20);
            } else {
                if (hasDividerBeforeChildAt(i20)) {
                    this.mTotalLength += this.mDividerHeight;
                }
                LayoutParams layoutParams3 = (LayoutParams) virtualChildAt4.getLayoutParams();
                float f6 = ((LinearLayout.LayoutParams) layoutParams3).weight;
                f2 += f6;
                if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) layoutParams3).height == 0 && f6 > 0.0f) {
                    int i44 = this.mTotalLength;
                    this.mTotalLength = Math.max(i44, ((LinearLayout.LayoutParams) layoutParams3).topMargin + i44 + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin);
                    i17 = i21;
                    i13 = virtualChildCount;
                    i14 = mode2;
                    z4 = true;
                    view = virtualChildAt4;
                    i15 = i23;
                    z = z3;
                    i16 = i22;
                } else {
                    if (((LinearLayout.LayoutParams) layoutParams3).height != 0 || f6 <= 0.0f) {
                        i10 = Integer.MIN_VALUE;
                    } else {
                        ((LinearLayout.LayoutParams) layoutParams3).height = -2;
                        i10 = 0;
                    }
                    if (f2 == 0.0f) {
                        int i45 = i24;
                        i12 = this.mTotalLength;
                        i11 = i45;
                    } else {
                        i11 = i24;
                        i12 = 0;
                    }
                    i13 = virtualChildCount;
                    i14 = mode2;
                    int i46 = i11;
                    i15 = i23;
                    view = virtualChildAt4;
                    z = z3;
                    i16 = i22;
                    i17 = i21;
                    measureChildBeforeLayout(view, i20, i2, 0, i3, i12);
                    if (i10 != Integer.MIN_VALUE) {
                        ((LinearLayout.LayoutParams) layoutParams3).height = i10;
                    }
                    int measuredHeight2 = view.getMeasuredHeight();
                    int i47 = this.mTotalLength;
                    this.mTotalLength = Math.max(i47, getNextLocationOffset(view) + i47 + measuredHeight2 + ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin);
                    i24 = z ? Math.max(measuredHeight2, i46) : i46;
                }
                if (i19 >= 0 && i19 == i20 + 1) {
                    this.mBaselineChildTop = this.mTotalLength;
                }
                if (i20 < i19 && ((LinearLayout.LayoutParams) layoutParams3).weight > 0.0f) {
                    jw0.m6363("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    return;
                }
                if (mode == 1073741824 || ((LinearLayout.LayoutParams) layoutParams3).width != -1) {
                    z2 = false;
                } else {
                    z2 = true;
                    z5 = true;
                }
                int i48 = ((LinearLayout.LayoutParams) layoutParams3).leftMargin + ((LinearLayout.LayoutParams) layoutParams3).rightMargin;
                int measuredWidth2 = view.getMeasuredWidth() + i48;
                i25 = Math.max(i25, measuredWidth2);
                boolean z9 = z2;
                int combineMeasuredStates = View.combineMeasuredStates(i17, view.getMeasuredState());
                if (z6) {
                    i18 = combineMeasuredStates;
                    if (((LinearLayout.LayoutParams) layoutParams3).width == -1) {
                        z6 = true;
                        if (((LinearLayout.LayoutParams) layoutParams3).weight <= 0.0f) {
                            if (!z9) {
                                i48 = measuredWidth2;
                            }
                            i15 = Math.max(i15, i48);
                            i22 = i16;
                        } else {
                            if (!z9) {
                                i48 = measuredWidth2;
                            }
                            i22 = Math.max(i16, i48);
                        }
                        i20 += getChildrenSkipCount(view, i20);
                        f = f2;
                        i20++;
                        i23 = i15;
                        i21 = i18;
                        z3 = z;
                        mode2 = i14;
                        virtualChildCount = i13;
                    }
                } else {
                    i18 = combineMeasuredStates;
                }
                z6 = false;
                if (((LinearLayout.LayoutParams) layoutParams3).weight <= 0.0f) {
                }
                i20 += getChildrenSkipCount(view, i20);
                f = f2;
                i20++;
                i23 = i15;
                i21 = i18;
                z3 = z;
                mode2 = i14;
                virtualChildCount = i13;
            }
            i18 = i21;
            i13 = virtualChildCount;
            i14 = mode2;
            z = z3;
            i15 = i23;
            f = f2;
            i20++;
            i23 = i15;
            i21 = i18;
            z3 = z;
            mode2 = i14;
            virtualChildCount = i13;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mDivider != null) {
            if (this.mOrientation == 1) {
                drawDividersVertical(canvas);
            } else {
                drawDividersHorizontal(canvas);
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (this.mOrientation == 1) {
            layoutVertical(i2, i3, i4, i5);
        } else {
            layoutHorizontal(i2, i3, i4, i5);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        if (this.mOrientation == 1) {
            measureVertical(i2, i3);
        } else {
            measureHorizontal(i2, i3);
        }
    }

    public void setBaselineAligned(boolean z) {
        this.mBaselineAligned = z;
    }

    public void setBaselineAlignedChildIndex(int i2) {
        if (i2 >= 0 && i2 < getChildCount()) {
            this.mBaselineAlignedChildIndex = i2;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable != this.mDivider) {
            this.mDivider = drawable;
            boolean z = false;
            if (drawable != null) {
                this.mDividerWidth = drawable.getIntrinsicWidth();
                this.mDividerHeight = drawable.getIntrinsicHeight();
            } else {
                this.mDividerWidth = 0;
                this.mDividerHeight = 0;
                z = true;
            }
            setWillNotDraw(z);
            requestLayout();
        }
    }

    public void setDividerPadding(int i2) {
        this.mDividerPadding = i2;
    }

    public void setGravity(int i2) {
        if (this.mGravity != i2) {
            if ((8388615 & i2) == 0) {
                i2 |= 8388611;
            }
            if ((i2 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
                i2 |= 48;
            }
            this.mGravity = i2;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i2) {
        int i3 = i2 & 8388615;
        int i4 = this.mGravity;
        if ((8388615 & i4) != i3) {
            this.mGravity = i3 | (i4 & (-8388616));
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.mUseLargestChild = z;
    }

    public void setOrientation(int i2) {
        if (this.mOrientation != i2) {
            this.mOrientation = i2;
            requestLayout();
        }
    }

    public void setShowDividers(int i2) {
        if (i2 != this.mShowDividers) {
            requestLayout();
        }
        this.mShowDividers = i2;
    }

    public void setVerticalGravity(int i2) {
        int i3 = i2 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int i4 = this.mGravity;
        if ((i4 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) != i3) {
            this.mGravity = i3 | (i4 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.mWeightSum = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
