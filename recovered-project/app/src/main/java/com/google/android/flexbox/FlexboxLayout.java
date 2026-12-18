package com.google.android.flexbox;

import acr.browser.lightning.view.Barcode;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.flexbox.FlexboxHelper;
import i.ao1;
import i.f30;
import i.i63;
import i.jk;
import i.u53;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FlexboxLayout extends ViewGroup implements FlexContainer {
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    private int mAlignContent;
    private int mAlignItems;
    private Drawable mDividerDrawableHorizontal;
    private Drawable mDividerDrawableVertical;
    private int mDividerHorizontalHeight;
    private int mDividerVerticalWidth;
    private int mFlexDirection;
    private List<FlexLine> mFlexLines;
    private FlexboxHelper.FlexLinesResult mFlexLinesResult;
    private int mFlexWrap;
    private FlexboxHelper mFlexboxHelper;
    private int mJustifyContent;
    private int mMaxLine;
    private SparseIntArray mOrderCache;
    private int[] mReorderedIndices;
    private int mShowDividerHorizontal;
    private int mShowDividerVertical;

    /* compiled from: RBMods */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface DividerMode {
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() { // from class: com.google.android.flexbox.FlexboxLayout.LayoutParams.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayoutParams[] newArray(int i2) {
                return new LayoutParams[i2];
            }
        };
        private int mAlignSelf;
        private float mFlexBasisPercent;
        private float mFlexGrow;
        private float mFlexShrink;
        private int mMaxHeight;
        private int mMaxWidth;
        private int mMinHeight;
        private int mMinWidth;
        private int mOrder;
        private boolean mWrapBefore;

        public LayoutParams(int i2, int i3) {
            super(new ViewGroup.LayoutParams(i2, i3));
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMinWidth = -1;
            this.mMinHeight = -1;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMinWidth = -1;
            this.mMinHeight = -1;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FlexboxLayout_Layout);
            this.mOrder = obtainStyledAttributes.getInt(R.styleable.FlexboxLayout_Layout_layout_order, 1);
            this.mFlexGrow = obtainStyledAttributes.getFloat(R.styleable.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.mFlexShrink = obtainStyledAttributes.getFloat(R.styleable.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.mAlignSelf = obtainStyledAttributes.getInt(R.styleable.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.mFlexBasisPercent = obtainStyledAttributes.getFraction(R.styleable.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.mMinWidth = obtainStyledAttributes.getDimensionPixelSize(R.styleable.FlexboxLayout_Layout_layout_minWidth, -1);
            this.mMinHeight = obtainStyledAttributes.getDimensionPixelSize(R.styleable.FlexboxLayout_Layout_layout_minHeight, -1);
            this.mMaxWidth = obtainStyledAttributes.getDimensionPixelSize(R.styleable.FlexboxLayout_Layout_layout_maxWidth, FlexItem.MAX_SIZE);
            this.mMaxHeight = obtainStyledAttributes.getDimensionPixelSize(R.styleable.FlexboxLayout_Layout_layout_maxHeight, FlexItem.MAX_SIZE);
            this.mWrapBefore = obtainStyledAttributes.getBoolean(R.styleable.FlexboxLayout_Layout_layout_wrapBefore, false);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(Parcel parcel) {
            super(0, 0);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMinWidth = -1;
            this.mMinHeight = -1;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
            this.mOrder = parcel.readInt();
            this.mFlexGrow = parcel.readFloat();
            this.mFlexShrink = parcel.readFloat();
            this.mAlignSelf = parcel.readInt();
            this.mFlexBasisPercent = parcel.readFloat();
            this.mMinWidth = parcel.readInt();
            this.mMinHeight = parcel.readInt();
            this.mMaxWidth = parcel.readInt();
            this.mMaxHeight = parcel.readInt();
            this.mWrapBefore = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMinWidth = -1;
            this.mMinHeight = -1;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMinWidth = -1;
            this.mMinHeight = -1;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMinWidth = -1;
            this.mMinHeight = -1;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
            this.mOrder = layoutParams.mOrder;
            this.mFlexGrow = layoutParams.mFlexGrow;
            this.mFlexShrink = layoutParams.mFlexShrink;
            this.mAlignSelf = layoutParams.mAlignSelf;
            this.mFlexBasisPercent = layoutParams.mFlexBasisPercent;
            this.mMinWidth = layoutParams.mMinWidth;
            this.mMinHeight = layoutParams.mMinHeight;
            this.mMaxWidth = layoutParams.mMaxWidth;
            this.mMaxHeight = layoutParams.mMaxHeight;
            this.mWrapBefore = layoutParams.mWrapBefore;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getAlignSelf() {
            return this.mAlignSelf;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexBasisPercent() {
            return this.mFlexBasisPercent;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexGrow() {
            return this.mFlexGrow;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexShrink() {
            return this.mFlexShrink;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxHeight() {
            return this.mMaxHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxWidth() {
            return this.mMaxWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinHeight() {
            return this.mMinHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinWidth() {
            return this.mMinWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return this.mOrder;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean isWrapBefore() {
            return this.mWrapBefore;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setAlignSelf(int i2) {
            this.mAlignSelf = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexBasisPercent(float f) {
            this.mFlexBasisPercent = f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexGrow(float f) {
            this.mFlexGrow = f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexShrink(float f) {
            this.mFlexShrink = f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setHeight(int i2) {
            ((ViewGroup.MarginLayoutParams) this).height = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMaxHeight(int i2) {
            this.mMaxHeight = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMaxWidth(int i2) {
            this.mMaxWidth = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinHeight(int i2) {
            this.mMinHeight = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinWidth(int i2) {
            this.mMinWidth = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setOrder(int i2) {
            this.mOrder = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setWidth(int i2) {
            ((ViewGroup.MarginLayoutParams) this).width = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setWrapBefore(boolean z) {
            this.mWrapBefore = z;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.mOrder);
            parcel.writeFloat(this.mFlexGrow);
            parcel.writeFloat(this.mFlexShrink);
            parcel.writeInt(this.mAlignSelf);
            parcel.writeFloat(this.mFlexBasisPercent);
            parcel.writeInt(this.mMinWidth);
            parcel.writeInt(this.mMinHeight);
            parcel.writeInt(this.mMaxWidth);
            parcel.writeInt(this.mMaxHeight);
            parcel.writeByte(this.mWrapBefore ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }
    }

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mMaxLine = -1;
        this.mFlexboxHelper = new FlexboxHelper(this);
        this.mFlexLines = new ArrayList();
        this.mFlexLinesResult = new FlexboxHelper.FlexLinesResult();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FlexboxLayout, i2, 0);
        this.mFlexDirection = obtainStyledAttributes.getInt(R.styleable.FlexboxLayout_flexDirection, 0);
        this.mFlexWrap = obtainStyledAttributes.getInt(R.styleable.FlexboxLayout_flexWrap, 0);
        this.mJustifyContent = obtainStyledAttributes.getInt(R.styleable.FlexboxLayout_justifyContent, 0);
        this.mAlignItems = obtainStyledAttributes.getInt(R.styleable.FlexboxLayout_alignItems, 0);
        this.mAlignContent = obtainStyledAttributes.getInt(R.styleable.FlexboxLayout_alignContent, 0);
        this.mMaxLine = obtainStyledAttributes.getInt(R.styleable.FlexboxLayout_maxLine, -1);
        Drawable drawable = obtainStyledAttributes.getDrawable(R.styleable.FlexboxLayout_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(R.styleable.FlexboxLayout_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = obtainStyledAttributes.getDrawable(R.styleable.FlexboxLayout_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i3 = obtainStyledAttributes.getInt(R.styleable.FlexboxLayout_showDivider, 0);
        if (i3 != 0) {
            this.mShowDividerVertical = i3;
            this.mShowDividerHorizontal = i3;
        }
        int i4 = obtainStyledAttributes.getInt(R.styleable.FlexboxLayout_showDividerVertical, 0);
        if (i4 != 0) {
            this.mShowDividerVertical = i4;
        }
        int i5 = obtainStyledAttributes.getInt(R.styleable.FlexboxLayout_showDividerHorizontal, 0);
        if (i5 != 0) {
            this.mShowDividerHorizontal = i5;
        }
        obtainStyledAttributes.recycle();
    }

    private boolean allFlexLinesAreDummyBefore(int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.mFlexLines.get(i3).getItemCountNotGone() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean allViewsAreGoneBefore(int i2, int i3) {
        for (int i4 = 1; i4 <= i3; i4++) {
            View reorderedChildAt = getReorderedChildAt(i2 - i4);
            if (reorderedChildAt != null && reorderedChildAt.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private void drawDividersHorizontal(Canvas canvas, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.mFlexLines.size();
        for (int i2 = 0; i2 < size; i2++) {
            FlexLine flexLine = this.mFlexLines.get(i2);
            for (int i3 = 0; i3 < flexLine.mItemCount; i3++) {
                int i4 = flexLine.mFirstIndex + i3;
                View reorderedChildAt = getReorderedChildAt(i4);
                if (reorderedChildAt != null && reorderedChildAt.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                    if (hasDividerBeforeChildAtAlongMainAxis(i4, i3)) {
                        drawVerticalDivider(canvas, z ? reorderedChildAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (reorderedChildAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.mDividerVerticalWidth, flexLine.mTop, flexLine.mCrossSize);
                    }
                    if (i3 == flexLine.mItemCount - 1 && (this.mShowDividerVertical & 4) > 0) {
                        drawVerticalDivider(canvas, z ? (reorderedChildAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.mDividerVerticalWidth : reorderedChildAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, flexLine.mTop, flexLine.mCrossSize);
                    }
                }
            }
            if (hasDividerBeforeFlexLine(i2)) {
                drawHorizontalDivider(canvas, paddingLeft, z2 ? flexLine.mBottom : flexLine.mTop - this.mDividerHorizontalHeight, max);
            }
            if (hasEndDividerAfterFlexLine(i2) && (this.mShowDividerHorizontal & 4) > 0) {
                drawHorizontalDivider(canvas, paddingLeft, z2 ? flexLine.mTop - this.mDividerHorizontalHeight : flexLine.mBottom, max);
            }
        }
    }

    private void drawDividersVertical(Canvas canvas, boolean z, boolean z2) {
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.mFlexLines.size();
        for (int i2 = 0; i2 < size; i2++) {
            FlexLine flexLine = this.mFlexLines.get(i2);
            for (int i3 = 0; i3 < flexLine.mItemCount; i3++) {
                int i4 = flexLine.mFirstIndex + i3;
                View reorderedChildAt = getReorderedChildAt(i4);
                if (reorderedChildAt != null && reorderedChildAt.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                    if (hasDividerBeforeChildAtAlongMainAxis(i4, i3)) {
                        drawHorizontalDivider(canvas, flexLine.mLeft, z2 ? reorderedChildAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : (reorderedChildAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.mDividerHorizontalHeight, flexLine.mCrossSize);
                    }
                    if (i3 == flexLine.mItemCount - 1 && (this.mShowDividerHorizontal & 4) > 0) {
                        drawHorizontalDivider(canvas, flexLine.mLeft, z2 ? (reorderedChildAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.mDividerHorizontalHeight : reorderedChildAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, flexLine.mCrossSize);
                    }
                }
            }
            if (hasDividerBeforeFlexLine(i2)) {
                drawVerticalDivider(canvas, z ? flexLine.mRight : flexLine.mLeft - this.mDividerVerticalWidth, paddingTop, max);
            }
            if (hasEndDividerAfterFlexLine(i2) && (this.mShowDividerVertical & 4) > 0) {
                drawVerticalDivider(canvas, z ? flexLine.mLeft - this.mDividerVerticalWidth : flexLine.mRight, paddingTop, max);
            }
        }
    }

    private void drawHorizontalDivider(Canvas canvas, int i2, int i3, int i4) {
        Drawable drawable = this.mDividerDrawableHorizontal;
        if (drawable != null) {
            drawable.setBounds(i2, i3, i4 + i2, this.mDividerHorizontalHeight + i3);
            this.mDividerDrawableHorizontal.draw(canvas);
        }
    }

    private void drawVerticalDivider(Canvas canvas, int i2, int i3, int i4) {
        Drawable drawable = this.mDividerDrawableVertical;
        if (drawable != null) {
            drawable.setBounds(i2, i3, this.mDividerVerticalWidth + i2, i4 + i3);
            this.mDividerDrawableVertical.draw(canvas);
        }
    }

    private boolean hasDividerBeforeChildAtAlongMainAxis(int i2, int i3) {
        if (allViewsAreGoneBefore(i2, i3)) {
            if (isMainAxisDirectionHorizontal()) {
                if ((this.mShowDividerVertical & 1) == 0) {
                    return false;
                }
            } else if ((this.mShowDividerHorizontal & 1) == 0) {
                return false;
            }
        } else if (isMainAxisDirectionHorizontal()) {
            if ((this.mShowDividerVertical & 2) == 0) {
                return false;
            }
        } else if ((this.mShowDividerHorizontal & 2) == 0) {
            return false;
        }
        return true;
    }

    private boolean hasDividerBeforeFlexLine(int i2) {
        if (i2 < 0 || i2 >= this.mFlexLines.size()) {
            return false;
        }
        if (allFlexLinesAreDummyBefore(i2)) {
            if (isMainAxisDirectionHorizontal()) {
                if ((this.mShowDividerHorizontal & 1) == 0) {
                    return false;
                }
            } else if ((this.mShowDividerVertical & 1) == 0) {
                return false;
            }
        } else if (isMainAxisDirectionHorizontal()) {
            if ((this.mShowDividerHorizontal & 2) == 0) {
                return false;
            }
        } else if ((this.mShowDividerVertical & 2) == 0) {
            return false;
        }
        return true;
    }

    private boolean hasEndDividerAfterFlexLine(int i2) {
        if (i2 < 0 || i2 >= this.mFlexLines.size()) {
            return false;
        }
        for (int i3 = i2 + 1; i3 < this.mFlexLines.size(); i3++) {
            if (this.mFlexLines.get(i3).getItemCountNotGone() > 0) {
                return false;
            }
        }
        if (isMainAxisDirectionHorizontal()) {
            if ((this.mShowDividerHorizontal & 4) == 0) {
                return false;
            }
        } else if ((this.mShowDividerVertical & 4) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void layoutHorizontal(boolean z, int i2, int i3, int i4, int i5) {
        float f;
        float f2;
        float f3;
        int i6;
        char c;
        int i7;
        int i8;
        int i9;
        LayoutParams layoutParams;
        View view;
        int i10;
        int round;
        int measuredHeight;
        int measuredWidth;
        FlexboxLayout flexboxLayout = this;
        int paddingLeft = flexboxLayout.getPaddingLeft();
        int paddingRight = flexboxLayout.getPaddingRight();
        int i11 = i4 - i2;
        int paddingBottom = (i5 - i3) - flexboxLayout.getPaddingBottom();
        int paddingTop = flexboxLayout.getPaddingTop();
        int size = flexboxLayout.mFlexLines.size();
        int i12 = 0;
        while (i12 < size) {
            FlexLine flexLine = flexboxLayout.mFlexLines.get(i12);
            if (flexboxLayout.hasDividerBeforeFlexLine(i12)) {
                int i13 = flexboxLayout.mDividerHorizontalHeight;
                paddingBottom -= i13;
                paddingTop += i13;
            }
            int i14 = paddingBottom;
            int i15 = flexboxLayout.mJustifyContent;
            char c2 = 4;
            if (i15 == 0) {
                f = paddingLeft;
                f2 = i11 - paddingRight;
            } else if (i15 == 1) {
                int i16 = flexLine.mMainSize;
                f2 = i16 - paddingLeft;
                f = (i11 - i16) + paddingRight;
            } else if (i15 != 2) {
                if (i15 == 3) {
                    f = paddingLeft;
                    f3 = (i11 - flexLine.mMainSize) / (flexLine.getItemCountNotGone() != 1 ? r7 - 1 : 1.0f);
                    f2 = i11 - paddingRight;
                } else if (i15 == 4) {
                    int itemCountNotGone = flexLine.getItemCountNotGone();
                    f3 = itemCountNotGone != 0 ? (i11 - flexLine.mMainSize) / itemCountNotGone : 0.0f;
                    float f4 = f3 / 2.0f;
                    f = paddingLeft + f4;
                    f2 = (i11 - paddingRight) - f4;
                } else {
                    if (i15 != 5) {
                        ao1.m3533(i15, "Invalid justifyContent is set: ");
                        return;
                    }
                    f3 = flexLine.getItemCountNotGone() != 0 ? (i11 - flexLine.mMainSize) / (r3 + 1) : 0.0f;
                    f = paddingLeft + f3;
                    f2 = (i11 - paddingRight) - f3;
                }
                float max = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < flexLine.mItemCount) {
                    int i17 = flexLine.mFirstIndex + i6;
                    View reorderedChildAt = flexboxLayout.getReorderedChildAt(i17);
                    if (reorderedChildAt != null) {
                        char c3 = c2;
                        if (reorderedChildAt.getVisibility() != 8) {
                            LayoutParams layoutParams2 = (LayoutParams) reorderedChildAt.getLayoutParams();
                            float f5 = f + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                            float f6 = f2 - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                            if (flexboxLayout.hasDividerBeforeChildAtAlongMainAxis(i17, i6)) {
                                int i18 = flexboxLayout.mDividerVerticalWidth;
                                float f7 = i18;
                                f5 += f7;
                                f6 -= f7;
                                i9 = i18;
                            } else {
                                i9 = 0;
                            }
                            float f8 = f6;
                            int i19 = (i6 != flexLine.mItemCount + (-1) || (flexboxLayout.mShowDividerVertical & 4) <= 0) ? 0 : flexboxLayout.mDividerVerticalWidth;
                            int i20 = flexboxLayout.mFlexWrap;
                            FlexboxHelper flexboxHelper = flexboxLayout.mFlexboxHelper;
                            if (i20 == 2) {
                                if (z) {
                                    round = Math.round(f8) - reorderedChildAt.getMeasuredWidth();
                                    measuredHeight = i14 - reorderedChildAt.getMeasuredHeight();
                                    measuredWidth = Math.round(f8);
                                } else {
                                    round = Math.round(f5);
                                    measuredHeight = i14 - reorderedChildAt.getMeasuredHeight();
                                    measuredWidth = reorderedChildAt.getMeasuredWidth() + Math.round(f5);
                                }
                                int i21 = i6;
                                int i22 = round;
                                view = reorderedChildAt;
                                i7 = i21;
                                layoutParams = layoutParams2;
                                int i23 = measuredHeight;
                                c = c3;
                                flexboxHelper.layoutSingleChildHorizontal(view, flexLine, i22, i23, measuredWidth, i14);
                                i8 = i14;
                            } else {
                                c = c3;
                                layoutParams = layoutParams2;
                                i8 = i14;
                                view = reorderedChildAt;
                                i7 = i6;
                                if (z) {
                                    flexboxHelper.layoutSingleChildHorizontal(view, flexLine, Math.round(f8) - view.getMeasuredWidth(), paddingTop, Math.round(f8), view.getMeasuredHeight() + paddingTop);
                                } else {
                                    int i24 = paddingTop;
                                    flexboxHelper.layoutSingleChildHorizontal(view, flexLine, Math.round(f5), i24, view.getMeasuredWidth() + Math.round(f5), view.getMeasuredHeight() + i24);
                                    paddingTop = i24;
                                }
                            }
                            f = f5 + view.getMeasuredWidth() + max + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                            float measuredWidth2 = f8 - ((view.getMeasuredWidth() + max) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
                            if (z) {
                                i10 = i9;
                                i9 = i19;
                            } else {
                                i10 = i19;
                            }
                            FlexLine flexLine2 = flexLine;
                            flexLine2.updatePositionFromView(view, i9, 0, i10, 0);
                            flexLine = flexLine2;
                            f2 = measuredWidth2;
                            i6 = i7 + 1;
                            flexboxLayout = this;
                            c2 = c;
                            i14 = i8;
                        } else {
                            c = c3;
                        }
                    } else {
                        c = c2;
                    }
                    i7 = i6;
                    i8 = i14;
                    i6 = i7 + 1;
                    flexboxLayout = this;
                    c2 = c;
                    i14 = i8;
                }
                int i25 = flexLine.mCrossSize;
                paddingTop += i25;
                paddingBottom = i14 - i25;
                i12++;
                flexboxLayout = this;
            } else {
                float f9 = (i11 - flexLine.mMainSize) / 2.0f;
                f = paddingLeft + f9;
                f2 = (i11 - paddingRight) - f9;
            }
            f3 = 0.0f;
            float max2 = Math.max(f3, 0.0f);
            i6 = 0;
            while (i6 < flexLine.mItemCount) {
            }
            int i252 = flexLine.mCrossSize;
            paddingTop += i252;
            paddingBottom = i14 - i252;
            i12++;
            flexboxLayout = this;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void layoutVertical(boolean z, boolean z2, int i2, int i3, int i4, int i5) {
        float f;
        float f2;
        float f3;
        int i6;
        char c;
        int i7;
        int i8;
        int i9;
        View view;
        int i10;
        int i11;
        int round;
        int measuredHeight;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i12 = i5 - i3;
        int i13 = (i4 - i2) - paddingRight;
        int size = this.mFlexLines.size();
        for (int i14 = 0; i14 < size; i14++) {
            FlexLine flexLine = this.mFlexLines.get(i14);
            if (hasDividerBeforeFlexLine(i14)) {
                int i15 = this.mDividerVerticalWidth;
                paddingLeft += i15;
                i13 -= i15;
            }
            int i16 = i13;
            int i17 = this.mJustifyContent;
            char c2 = 4;
            if (i17 == 0) {
                f = paddingTop;
                f2 = i12 - paddingBottom;
            } else if (i17 == 1) {
                int i18 = flexLine.mMainSize;
                f2 = i18 - paddingTop;
                f = (i12 - i18) + paddingBottom;
            } else if (i17 != 2) {
                if (i17 == 3) {
                    f = paddingTop;
                    f3 = (i12 - flexLine.mMainSize) / (flexLine.getItemCountNotGone() != 1 ? r13 - 1 : 1.0f);
                    f2 = i12 - paddingBottom;
                } else if (i17 == 4) {
                    int itemCountNotGone = flexLine.getItemCountNotGone();
                    f3 = itemCountNotGone != 0 ? (i12 - flexLine.mMainSize) / itemCountNotGone : 0.0f;
                    float f4 = f3 / 2.0f;
                    f = paddingTop + f4;
                    f2 = (i12 - paddingBottom) - f4;
                } else {
                    if (i17 != 5) {
                        ao1.m3533(i17, "Invalid justifyContent is set: ");
                        return;
                    }
                    f3 = flexLine.getItemCountNotGone() != 0 ? (i12 - flexLine.mMainSize) / (r5 + 1) : 0.0f;
                    f = paddingTop + f3;
                    f2 = (i12 - paddingBottom) - f3;
                }
                float max = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < flexLine.mItemCount) {
                    int i19 = flexLine.mFirstIndex + i6;
                    View reorderedChildAt = getReorderedChildAt(i19);
                    if (reorderedChildAt != null) {
                        char c3 = c2;
                        if (reorderedChildAt.getVisibility() == 8) {
                            c = c3;
                        } else {
                            LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                            float f5 = f + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                            float f6 = f2 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (hasDividerBeforeChildAtAlongMainAxis(i19, i6)) {
                                int i20 = this.mDividerHorizontalHeight;
                                float f7 = i20;
                                f5 += f7;
                                f6 -= f7;
                                i9 = i20;
                            } else {
                                i9 = 0;
                            }
                            float f8 = f6;
                            int i21 = (i6 != flexLine.mItemCount + (-1) || (this.mShowDividerHorizontal & 4) <= 0) ? 0 : this.mDividerHorizontalHeight;
                            FlexboxHelper flexboxHelper = this.mFlexboxHelper;
                            if (z) {
                                int measuredWidth = i16 - reorderedChildAt.getMeasuredWidth();
                                if (z2) {
                                    round = Math.round(f8) - reorderedChildAt.getMeasuredHeight();
                                    measuredHeight = Math.round(f8);
                                } else {
                                    round = Math.round(f5);
                                    measuredHeight = reorderedChildAt.getMeasuredHeight() + Math.round(f5);
                                }
                                i8 = i6;
                                view = reorderedChildAt;
                                c = c3;
                                flexboxHelper.layoutSingleChildVertical(view, flexLine, true, measuredWidth, round, i16, measuredHeight);
                                i7 = i16;
                            } else {
                                c = c3;
                                i8 = i6;
                                view = reorderedChildAt;
                                i7 = i16;
                                if (z2) {
                                    flexboxHelper.layoutSingleChildVertical(view, flexLine, false, paddingLeft, Math.round(f8) - view.getMeasuredHeight(), view.getMeasuredWidth() + paddingLeft, Math.round(f8));
                                } else {
                                    int i22 = paddingLeft;
                                    flexboxHelper.layoutSingleChildVertical(view, flexLine, false, i22, Math.round(f5), view.getMeasuredWidth() + i22, view.getMeasuredHeight() + Math.round(f5));
                                    paddingLeft = i22;
                                }
                            }
                            f = f5 + view.getMeasuredHeight() + max + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            float measuredHeight2 = f8 - ((view.getMeasuredHeight() + max) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
                            if (z2) {
                                i11 = i9;
                                i10 = i21;
                            } else {
                                i10 = i9;
                                i11 = i21;
                            }
                            FlexLine flexLine2 = flexLine;
                            flexLine2.updatePositionFromView(view, 0, i10, 0, i11);
                            flexLine = flexLine2;
                            f2 = measuredHeight2;
                            i6 = i8 + 1;
                            c2 = c;
                            i16 = i7;
                        }
                    } else {
                        c = c2;
                    }
                    i8 = i6;
                    i7 = i16;
                    i6 = i8 + 1;
                    c2 = c;
                    i16 = i7;
                }
                int i23 = flexLine.mCrossSize;
                paddingLeft += i23;
                i13 = i16 - i23;
            } else {
                float f9 = (i12 - flexLine.mMainSize) / 2.0f;
                f = paddingTop + f9;
                f2 = (i12 - paddingBottom) - f9;
            }
            f3 = 0.0f;
            float max2 = Math.max(f3, 0.0f);
            i6 = 0;
            while (i6 < flexLine.mItemCount) {
            }
            int i232 = flexLine.mCrossSize;
            paddingLeft += i232;
            i13 = i16 - i232;
        }
    }

    private void measureHorizontal(int i2, int i3) {
        this.mFlexLines.clear();
        this.mFlexLinesResult.reset();
        this.mFlexboxHelper.calculateHorizontalFlexLines(this.mFlexLinesResult, i2, i3);
        this.mFlexLines = this.mFlexLinesResult.mFlexLines;
        this.mFlexboxHelper.determineMainSize(i2, i3);
        if (this.mAlignItems == 3) {
            for (FlexLine flexLine : this.mFlexLines) {
                int i4 = Integer.MIN_VALUE;
                for (int i5 = 0; i5 < flexLine.mItemCount; i5++) {
                    View reorderedChildAt = getReorderedChildAt(flexLine.mFirstIndex + i5);
                    if (reorderedChildAt != null && reorderedChildAt.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                        int i6 = this.mFlexWrap;
                        int i7 = flexLine.mMaxBaseline;
                        i4 = Math.max(i4, i6 != 2 ? reorderedChildAt.getMeasuredHeight() + Math.max(i7 - reorderedChildAt.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : reorderedChildAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max(reorderedChildAt.getBaseline() + (i7 - reorderedChildAt.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                    }
                }
                flexLine.mCrossSize = i4;
            }
        }
        this.mFlexboxHelper.determineCrossSize(i2, i3, getPaddingBottom() + getPaddingTop());
        this.mFlexboxHelper.stretchViews();
        setMeasuredDimensionForFlex(this.mFlexDirection, i2, i3, this.mFlexLinesResult.mChildState);
    }

    private void measureVertical(int i2, int i3) {
        this.mFlexLines.clear();
        this.mFlexLinesResult.reset();
        this.mFlexboxHelper.calculateVerticalFlexLines(this.mFlexLinesResult, i2, i3);
        this.mFlexLines = this.mFlexLinesResult.mFlexLines;
        this.mFlexboxHelper.determineMainSize(i2, i3);
        this.mFlexboxHelper.determineCrossSize(i2, i3, getPaddingRight() + getPaddingLeft());
        this.mFlexboxHelper.stretchViews();
        setMeasuredDimensionForFlex(this.mFlexDirection, i2, i3, this.mFlexLinesResult.mChildState);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
    
        if (r1 < r4) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0077, code lost:
    
        if (r3 < r8) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void setMeasuredDimensionForFlex(int i2, int i3, int i4, int i5) {
        int paddingBottom;
        int largestMainSize;
        String str;
        int i6;
        int i7;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        if (i2 == 0 || i2 == 1) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        } else {
            if (i2 != 2 && i2 != 3) {
                jk.m6316(f30.m5276(i2, "Invalid flex direction: "));
                return;
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size >= largestMainSize) {
                size = largestMainSize;
                i6 = View.resolveSizeAndState(size, i3, i5);
                if (mode2 == Integer.MIN_VALUE) {
                }
            }
            i5 = View.combineMeasuredStates(i5, 16777216);
            i6 = View.resolveSizeAndState(size, i3, i5);
            if (mode2 == Integer.MIN_VALUE) {
            }
        } else if (mode == 0) {
            i6 = View.resolveSizeAndState(largestMainSize, i3, i5);
            if (mode2 == Integer.MIN_VALUE) {
                if (size2 >= paddingBottom) {
                    size2 = paddingBottom;
                    i7 = View.resolveSizeAndState(size2, i4, i5);
                    setMeasuredDimension(i6, i7);
                    return;
                }
                i5 = View.combineMeasuredStates(i5, Barcode.QR_CODE);
                i7 = View.resolveSizeAndState(size2, i4, i5);
                setMeasuredDimension(i6, i7);
                return;
            }
            if (mode2 == 0) {
                i7 = View.resolveSizeAndState(paddingBottom, i4, i5);
                setMeasuredDimension(i6, i7);
                return;
            } else if (mode2 != 1073741824) {
                str = f30.m5276(mode2, "Unknown height mode is set: ");
            }
        } else if (mode != 1073741824) {
            str = f30.m5276(mode, "Unknown width mode is set: ");
        }
        jk.m6318(str);
    }

    private void setWillNotDrawFlag() {
        setWillNotDraw(this.mDividerDrawableHorizontal == null && this.mDividerDrawableVertical == null);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        SparseIntArray sparseIntArray = this.mOrderCache;
        if (sparseIntArray == null) {
            sparseIntArray = new SparseIntArray(getChildCount());
            this.mOrderCache = sparseIntArray;
        }
        this.mReorderedIndices = this.mFlexboxHelper.createReorderedIndices(view, i2, layoutParams, sparseIntArray);
        super.addView(view, i2, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignContent() {
        return this.mAlignContent;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignItems() {
        return this.mAlignItems;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getChildHeightMeasureSpec(int i2, int i3, int i4) {
        return ViewGroup.getChildMeasureSpec(i2, i3, i4);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getChildWidthMeasureSpec(int i2, int i3, int i4) {
        return ViewGroup.getChildMeasureSpec(i2, i3, i4);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getDecorationLengthCrossAxis(View view) {
        return 0;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getDecorationLengthMainAxis(View view, int i2, int i3) {
        int i4;
        int i5;
        if (isMainAxisDirectionHorizontal()) {
            i4 = hasDividerBeforeChildAtAlongMainAxis(i2, i3) ? this.mDividerVerticalWidth : 0;
            if ((this.mShowDividerVertical & 4) <= 0) {
                return i4;
            }
            i5 = this.mDividerVerticalWidth;
        } else {
            i4 = hasDividerBeforeChildAtAlongMainAxis(i2, i3) ? this.mDividerHorizontalHeight : 0;
            if ((this.mShowDividerHorizontal & 4) <= 0) {
                return i4;
            }
            i5 = this.mDividerHorizontalHeight;
        }
        return i4 + i5;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.mDividerDrawableHorizontal;
    }

    public Drawable getDividerDrawableVertical() {
        return this.mDividerDrawableVertical;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexDirection() {
        return this.mFlexDirection;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public View getFlexItemAt(int i2) {
        return getChildAt(i2);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexItemCount() {
        return getChildCount();
    }

    @Override // com.google.android.flexbox.FlexContainer
    public List<FlexLine> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.mFlexLines.size());
        for (FlexLine flexLine : this.mFlexLines) {
            if (flexLine.getItemCountNotGone() != 0) {
                arrayList.add(flexLine);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public List<FlexLine> getFlexLinesInternal() {
        return this.mFlexLines;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexWrap() {
        return this.mFlexWrap;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getJustifyContent() {
        return this.mJustifyContent;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getLargestMainSize() {
        Iterator<FlexLine> it = this.mFlexLines.iterator();
        int i2 = Integer.MIN_VALUE;
        while (it.hasNext()) {
            i2 = Math.max(i2, it.next().mMainSize);
        }
        return i2;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getMaxLine() {
        return this.mMaxLine;
    }

    public View getReorderedChildAt(int i2) {
        if (i2 >= 0) {
            int[] iArr = this.mReorderedIndices;
            if (i2 < iArr.length) {
                return getChildAt(iArr[i2]);
            }
        }
        return null;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public View getReorderedFlexItemAt(int i2) {
        return getReorderedChildAt(i2);
    }

    public int getShowDividerHorizontal() {
        return this.mShowDividerHorizontal;
    }

    public int getShowDividerVertical() {
        return this.mShowDividerVertical;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getSumOfCrossSize() {
        int size = this.mFlexLines.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            FlexLine flexLine = this.mFlexLines.get(i3);
            if (hasDividerBeforeFlexLine(i3)) {
                i2 += isMainAxisDirectionHorizontal() ? this.mDividerHorizontalHeight : this.mDividerVerticalWidth;
            }
            if (hasEndDividerAfterFlexLine(i3)) {
                i2 += isMainAxisDirectionHorizontal() ? this.mDividerHorizontalHeight : this.mDividerVerticalWidth;
            }
            i2 += flexLine.mCrossSize;
        }
        return i2;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public boolean isMainAxisDirectionHorizontal() {
        int i2 = this.mFlexDirection;
        return i2 == 0 || i2 == 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0045, code lost:
    
        if (r6.mFlexWrap == 2) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0051, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0052, code lost:
    
        drawDividersHorizontal(r7, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0055, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x004f, code lost:
    
        if (r6.mFlexWrap != 2) goto L39;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        boolean z;
        if (this.mDividerDrawableVertical == null && this.mDividerDrawableHorizontal == null) {
            return;
        }
        if (this.mShowDividerHorizontal == 0 && this.mShowDividerVertical == 0) {
            return;
        }
        u53 u53Var = i63.f7043;
        int layoutDirection = getLayoutDirection();
        int i2 = this.mFlexDirection;
        if (i2 == 0) {
            z = layoutDirection == 1;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    r2 = layoutDirection == 1;
                    if (this.mFlexWrap == 2) {
                        r2 = !r2;
                    }
                    drawDividersVertical(canvas, r2, false);
                    return;
                }
                if (i2 == 3) {
                    boolean z2 = layoutDirection == 1;
                    if (this.mFlexWrap == 2) {
                        z2 = !z2;
                    }
                    drawDividersVertical(canvas, z2, true);
                    return;
                }
                return;
            }
            z = layoutDirection != 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x003e, code lost:
    
        if (r10 != 1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004c, code lost:
    
        r8 = r6;
        r6 = r4;
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0048, code lost:
    
        r8 = r6;
        r6 = r4;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
    
        if (r10 == 1) goto L27;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        FlexboxLayout flexboxLayout;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2;
        boolean z3;
        u53 u53Var = i63.f7043;
        int layoutDirection = getLayoutDirection();
        int i12 = this.mFlexDirection;
        if (i12 == 0) {
            flexboxLayout = this;
            i6 = i2;
            i7 = i3;
            i8 = i4;
            i9 = i5;
        } else {
            if (i12 != 1) {
                if (i12 == 2) {
                    r2 = layoutDirection == 1;
                    if (this.mFlexWrap == 2) {
                        r2 = !r2;
                    }
                    boolean z4 = r2;
                    r2 = false;
                    z3 = z4;
                } else if (i12 != 3) {
                    ao1.m3533(i12, "Invalid flex direction is set: ");
                    return;
                } else {
                    z3 = layoutDirection == 1;
                    if (this.mFlexWrap == 2) {
                        z3 = !z3;
                    }
                }
                layoutVertical(z3, r2, i2, i3, i4, i5);
                return;
            }
            flexboxLayout = this;
            i6 = i2;
            i7 = i3;
            i8 = i4;
            i9 = i5;
        }
        flexboxLayout.layoutHorizontal(z2, i6, i11, i8, i10);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        SparseIntArray sparseIntArray = this.mOrderCache;
        if (sparseIntArray == null) {
            sparseIntArray = new SparseIntArray(getChildCount());
            this.mOrderCache = sparseIntArray;
        }
        if (this.mFlexboxHelper.isOrderChangedFromLastMeasurement(sparseIntArray)) {
            this.mReorderedIndices = this.mFlexboxHelper.createReorderedIndices(this.mOrderCache);
        }
        int i4 = this.mFlexDirection;
        if (i4 == 0 || i4 == 1) {
            measureHorizontal(i2, i3);
        } else if (i4 == 2 || i4 == 3) {
            measureVertical(i2, i3);
        } else {
            ao1.m3533(i4, "Invalid value for the flex direction is set: ");
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void onNewFlexItemAdded(View view, int i2, int i3, FlexLine flexLine) {
        int i4;
        int i5;
        if (hasDividerBeforeChildAtAlongMainAxis(i2, i3)) {
            if (isMainAxisDirectionHorizontal()) {
                i4 = flexLine.mMainSize;
                i5 = this.mDividerVerticalWidth;
            } else {
                i4 = flexLine.mMainSize;
                i5 = this.mDividerHorizontalHeight;
            }
            flexLine.mMainSize = i4 + i5;
            flexLine.mDividerLengthInMainSize += i5;
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void onNewFlexLineAdded(FlexLine flexLine) {
        int i2;
        int i3;
        if (isMainAxisDirectionHorizontal()) {
            if ((this.mShowDividerVertical & 4) <= 0) {
                return;
            }
            i2 = flexLine.mMainSize;
            i3 = this.mDividerVerticalWidth;
        } else {
            if ((this.mShowDividerHorizontal & 4) <= 0) {
                return;
            }
            i2 = flexLine.mMainSize;
            i3 = this.mDividerHorizontalHeight;
        }
        flexLine.mMainSize = i2 + i3;
        flexLine.mDividerLengthInMainSize += i3;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setAlignContent(int i2) {
        if (this.mAlignContent != i2) {
            this.mAlignContent = i2;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setAlignItems(int i2) {
        if (this.mAlignItems != i2) {
            this.mAlignItems = i2;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable != this.mDividerDrawableHorizontal) {
            this.mDividerDrawableHorizontal = drawable;
            this.mDividerHorizontalHeight = drawable != null ? drawable.getIntrinsicHeight() : 0;
            setWillNotDrawFlag();
            requestLayout();
        }
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable != this.mDividerDrawableVertical) {
            this.mDividerDrawableVertical = drawable;
            this.mDividerVerticalWidth = drawable != null ? drawable.getIntrinsicWidth() : 0;
            setWillNotDrawFlag();
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexDirection(int i2) {
        if (this.mFlexDirection != i2) {
            this.mFlexDirection = i2;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexLines(List<FlexLine> list) {
        this.mFlexLines = list;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexWrap(int i2) {
        if (this.mFlexWrap != i2) {
            this.mFlexWrap = i2;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setJustifyContent(int i2) {
        if (this.mJustifyContent != i2) {
            this.mJustifyContent = i2;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setMaxLine(int i2) {
        if (this.mMaxLine != i2) {
            this.mMaxLine = i2;
            requestLayout();
        }
    }

    public void setShowDivider(int i2) {
        setShowDividerVertical(i2);
        setShowDividerHorizontal(i2);
    }

    public void setShowDividerHorizontal(int i2) {
        if (i2 != this.mShowDividerHorizontal) {
            this.mShowDividerHorizontal = i2;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i2) {
        if (i2 != this.mShowDividerVertical) {
            this.mShowDividerVertical = i2;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void updateViewCache(int i2, View view) {
    }
}
