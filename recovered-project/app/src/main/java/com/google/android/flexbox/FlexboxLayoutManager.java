package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.s;
import com.google.android.flexbox.FlexboxHelper;
import i.ao1;
import i.f30;
import i.h32;
import i.jw0;
import i.q32;
import i.r32;
import i.ws1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FlexboxLayoutManager extends r implements FlexContainer, q32 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DEBUG = false;
    private static final String TAG = "FlexboxLayoutManager";
    private static final Rect TEMP_RECT = new Rect();
    private int mAlignItems;
    private AnchorInfo mAnchorInfo;
    private final Context mContext;
    private int mDirtyPosition;
    private int mFlexDirection;
    private List<FlexLine> mFlexLines;
    private FlexboxHelper.FlexLinesResult mFlexLinesResult;
    private int mFlexWrap;
    private final FlexboxHelper mFlexboxHelper;
    private boolean mFromBottomToTop;
    private boolean mIsRtl;
    private int mJustifyContent;
    private int mLastHeight;
    private int mLastWidth;
    private LayoutState mLayoutState;
    private int mMaxLine;
    private ws1 mOrientationHelper;
    private View mParent;
    private SavedState mPendingSavedState;
    private int mPendingScrollPosition;
    private int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private s mRecycler;
    private r32 mState;
    private ws1 mSubOrientationHelper;
    private SparseArray<View> mViewCache;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public class AnchorInfo {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private boolean mAssignedFromSavedState;
        private int mCoordinate;
        private int mFlexLinePosition;
        private boolean mLayoutFromEnd;
        private int mPerpendicularCoordinate;
        private int mPosition;
        private boolean mValid;

        private AnchorInfo() {
            this.mPerpendicularCoordinate = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void assignCoordinateFromPadding() {
            FlexboxLayoutManager flexboxLayoutManager;
            int mo2504;
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal() || !FlexboxLayoutManager.this.mIsRtl) {
                boolean z = this.mLayoutFromEnd;
                flexboxLayoutManager = FlexboxLayoutManager.this;
                if (!z) {
                    mo2504 = flexboxLayoutManager.mOrientationHelper.mo2504();
                }
                mo2504 = flexboxLayoutManager.mOrientationHelper.mo2513();
            } else {
                boolean z2 = this.mLayoutFromEnd;
                flexboxLayoutManager = FlexboxLayoutManager.this;
                if (!z2) {
                    mo2504 = flexboxLayoutManager.getWidth() - FlexboxLayoutManager.this.mOrientationHelper.mo2504();
                }
                mo2504 = flexboxLayoutManager.mOrientationHelper.mo2513();
            }
            this.mCoordinate = mo2504;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void assignFromView(View view) {
            int mo2508;
            int mo2515;
            int i2 = FlexboxLayoutManager.this.mFlexWrap;
            FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
            ws1 ws1Var = i2 == 0 ? flexboxLayoutManager.mSubOrientationHelper : flexboxLayoutManager.mOrientationHelper;
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal() || !FlexboxLayoutManager.this.mIsRtl) {
                if (this.mLayoutFromEnd) {
                    mo2515 = ws1Var.mo2515(view);
                    mo2508 = ws1Var.m9838() + mo2515;
                } else {
                    mo2508 = ws1Var.mo2508(view);
                }
            } else if (this.mLayoutFromEnd) {
                mo2515 = ws1Var.mo2508(view);
                mo2508 = ws1Var.m9838() + mo2515;
            } else {
                mo2508 = ws1Var.mo2515(view);
            }
            this.mCoordinate = mo2508;
            this.mPosition = FlexboxLayoutManager.this.getPosition(view);
            this.mAssignedFromSavedState = false;
            int[] iArr = FlexboxLayoutManager.this.mFlexboxHelper.mIndexToFlexLine;
            int i3 = this.mPosition;
            if (i3 == -1) {
                i3 = 0;
            }
            int i4 = iArr[i3];
            this.mFlexLinePosition = i4 != -1 ? i4 : 0;
            if (FlexboxLayoutManager.this.mFlexLines.size() > this.mFlexLinePosition) {
                this.mPosition = ((FlexLine) FlexboxLayoutManager.this.mFlexLines.get(this.mFlexLinePosition)).mFirstIndex;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:10:0x0046, code lost:
        
            r0 = true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void reset() {
            this.mPosition = -1;
            this.mFlexLinePosition = -1;
            this.mCoordinate = Integer.MIN_VALUE;
            boolean z = false;
            this.mValid = false;
            this.mAssignedFromSavedState = false;
            boolean isMainAxisDirectionHorizontal = FlexboxLayoutManager.this.isMainAxisDirectionHorizontal();
            FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
            if (isMainAxisDirectionHorizontal) {
                int i2 = flexboxLayoutManager.mFlexWrap;
                FlexboxLayoutManager flexboxLayoutManager2 = FlexboxLayoutManager.this;
                if (i2 != 0) {
                }
            } else {
                int i3 = flexboxLayoutManager.mFlexWrap;
                FlexboxLayoutManager flexboxLayoutManager3 = FlexboxLayoutManager.this;
                if (i3 != 0) {
                }
            }
            this.mLayoutFromEnd = z;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.mPosition + ", mFlexLinePosition=" + this.mFlexLinePosition + ", mCoordinate=" + this.mCoordinate + ", mPerpendicularCoordinate=" + this.mPerpendicularCoordinate + ", mLayoutFromEnd=" + this.mLayoutFromEnd + ", mValid=" + this.mValid + ", mAssignedFromSavedState=" + this.mAssignedFromSavedState + '}';
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() { // from class: com.google.android.flexbox.FlexboxLayoutManager.LayoutParams.1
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
        private boolean mWrapBefore;

        public LayoutParams(int i2, int i3) {
            super(i2, i3);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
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
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((RecyclerView.LayoutParams) layoutParams);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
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
            return 1;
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
            throw new UnsupportedOperationException("Setting the order in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to reorder using the attribute.");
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

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class LayoutState {
        private static final int ITEM_DIRECTION_TAIL = 1;
        private static final int LAYOUT_END = 1;
        private static final int LAYOUT_START = -1;
        private static final int SCROLLING_OFFSET_NaN = Integer.MIN_VALUE;
        private int mAvailable;
        private int mFlexLinePosition;
        private boolean mInfinite;
        private int mItemDirection;
        private int mLastScrollDelta;
        private int mLayoutDirection;
        private int mOffset;
        private int mPosition;
        private int mScrollingOffset;
        private boolean mShouldRecycle;

        private LayoutState() {
            this.mItemDirection = 1;
            this.mLayoutDirection = 1;
        }

        public static /* synthetic */ int access$1508(LayoutState layoutState) {
            int i2 = layoutState.mFlexLinePosition;
            layoutState.mFlexLinePosition = i2 + 1;
            return i2;
        }

        public static /* synthetic */ int access$1510(LayoutState layoutState) {
            int i2 = layoutState.mFlexLinePosition;
            layoutState.mFlexLinePosition = i2 - 1;
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean hasMore(r32 r32Var, List<FlexLine> list) {
            int i2;
            int i3 = this.mPosition;
            return i3 >= 0 && i3 < r32Var.m8759() && (i2 = this.mFlexLinePosition) >= 0 && i2 < list.size();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("LayoutState{mAvailable=");
            sb.append(this.mAvailable);
            sb.append(", mFlexLinePosition=");
            sb.append(this.mFlexLinePosition);
            sb.append(", mPosition=");
            sb.append(this.mPosition);
            sb.append(", mOffset=");
            sb.append(this.mOffset);
            sb.append(", mScrollingOffset=");
            sb.append(this.mScrollingOffset);
            sb.append(", mLastScrollDelta=");
            sb.append(this.mLastScrollDelta);
            sb.append(", mItemDirection=");
            sb.append(this.mItemDirection);
            sb.append(", mLayoutDirection=");
            return f30.m5297(sb, this.mLayoutDirection, '}');
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.flexbox.FlexboxLayoutManager.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i2) {
                return new SavedState[i2];
            }
        };
        private int mAnchorOffset;
        private int mAnchorPosition;

        public SavedState() {
        }

        private SavedState(Parcel parcel) {
            this.mAnchorPosition = parcel.readInt();
            this.mAnchorOffset = parcel.readInt();
        }

        private SavedState(SavedState savedState) {
            this.mAnchorPosition = savedState.mAnchorPosition;
            this.mAnchorOffset = savedState.mAnchorOffset;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean hasValidAnchor(int i2) {
            int i3 = this.mAnchorPosition;
            return i3 >= 0 && i3 < i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void invalidateAnchor() {
            this.mAnchorPosition = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SavedState{mAnchorPosition=");
            sb.append(this.mAnchorPosition);
            sb.append(", mAnchorOffset=");
            return f30.m5297(sb, this.mAnchorOffset, '}');
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.mAnchorPosition);
            parcel.writeInt(this.mAnchorOffset);
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    public FlexboxLayoutManager(Context context, int i2) {
        this(context, i2, 1);
    }

    public FlexboxLayoutManager(Context context, int i2, int i3) {
        this.mMaxLine = -1;
        this.mFlexLines = new ArrayList();
        this.mFlexboxHelper = new FlexboxHelper(this);
        this.mAnchorInfo = new AnchorInfo();
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mLastWidth = Integer.MIN_VALUE;
        this.mLastHeight = Integer.MIN_VALUE;
        this.mViewCache = new SparseArray<>();
        this.mDirtyPosition = -1;
        this.mFlexLinesResult = new FlexboxHelper.FlexLinesResult();
        setFlexDirection(i2);
        setFlexWrap(i3);
        setAlignItems(4);
        setAutoMeasureEnabled(true);
        this.mContext = context;
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        int i4;
        this.mMaxLine = -1;
        this.mFlexLines = new ArrayList();
        this.mFlexboxHelper = new FlexboxHelper(this);
        this.mAnchorInfo = new AnchorInfo();
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mLastWidth = Integer.MIN_VALUE;
        this.mLastHeight = Integer.MIN_VALUE;
        this.mViewCache = new SparseArray<>();
        this.mDirtyPosition = -1;
        this.mFlexLinesResult = new FlexboxHelper.FlexLinesResult();
        h32 properties = r.getProperties(context, attributeSet, i2, i3);
        int i5 = properties.f6448;
        if (i5 != 0) {
            if (i5 == 1) {
                i4 = properties.f6449 ? 3 : 2;
                setFlexDirection(i4);
            }
        } else if (properties.f6449) {
            setFlexDirection(1);
        } else {
            i4 = 0;
            setFlexDirection(i4);
        }
        setFlexWrap(1);
        setAlignItems(4);
        setAutoMeasureEnabled(true);
        this.mContext = context;
    }

    private boolean canViewBeRecycledFromEnd(View view, int i2) {
        return isMainAxisDirectionHorizontal() || !this.mIsRtl ? this.mOrientationHelper.mo2508(view) >= this.mOrientationHelper.mo2509() - i2 : this.mOrientationHelper.mo2515(view) <= i2;
    }

    private boolean canViewBeRecycledFromStart(View view, int i2) {
        return isMainAxisDirectionHorizontal() || !this.mIsRtl ? this.mOrientationHelper.mo2515(view) <= i2 : this.mOrientationHelper.mo2509() - this.mOrientationHelper.mo2508(view) <= i2;
    }

    private void clearFlexLines() {
        this.mFlexLines.clear();
        this.mAnchorInfo.reset();
        this.mAnchorInfo.mPerpendicularCoordinate = 0;
    }

    private int computeScrollExtent(r32 r32Var) {
        if (getChildCount() != 0) {
            int m8759 = r32Var.m8759();
            ensureOrientationHelper();
            View findFirstReferenceChild = findFirstReferenceChild(m8759);
            View findLastReferenceChild = findLastReferenceChild(m8759);
            if (r32Var.m8759() != 0 && findFirstReferenceChild != null && findLastReferenceChild != null) {
                return Math.min(this.mOrientationHelper.mo2505(), this.mOrientationHelper.mo2515(findLastReferenceChild) - this.mOrientationHelper.mo2508(findFirstReferenceChild));
            }
        }
        return 0;
    }

    private int computeScrollOffset(r32 r32Var) {
        if (getChildCount() != 0) {
            int m8759 = r32Var.m8759();
            View findFirstReferenceChild = findFirstReferenceChild(m8759);
            View findLastReferenceChild = findLastReferenceChild(m8759);
            if (r32Var.m8759() != 0 && findFirstReferenceChild != null && findLastReferenceChild != null) {
                int position = getPosition(findFirstReferenceChild);
                int position2 = getPosition(findLastReferenceChild);
                int abs = Math.abs(this.mOrientationHelper.mo2515(findLastReferenceChild) - this.mOrientationHelper.mo2508(findFirstReferenceChild));
                int i2 = this.mFlexboxHelper.mIndexToFlexLine[position];
                if (i2 != 0 && i2 != -1) {
                    return Math.round((i2 * (abs / ((r3[position2] - i2) + 1))) + (this.mOrientationHelper.mo2504() - this.mOrientationHelper.mo2508(findFirstReferenceChild)));
                }
            }
        }
        return 0;
    }

    private int computeScrollRange(r32 r32Var) {
        if (getChildCount() != 0) {
            int m8759 = r32Var.m8759();
            View findFirstReferenceChild = findFirstReferenceChild(m8759);
            View findLastReferenceChild = findLastReferenceChild(m8759);
            if (r32Var.m8759() != 0 && findFirstReferenceChild != null && findLastReferenceChild != null) {
                int findFirstVisibleItemPosition = findFirstVisibleItemPosition();
                return (int) ((Math.abs(this.mOrientationHelper.mo2515(findLastReferenceChild) - this.mOrientationHelper.mo2508(findFirstReferenceChild)) / ((findLastVisibleItemPosition() - findFirstVisibleItemPosition) + 1)) * r32Var.m8759());
            }
        }
        return 0;
    }

    private void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = new LayoutState();
        }
    }

    private void ensureOrientationHelper() {
        ws1 ws1Var;
        if (this.mOrientationHelper == null) {
            boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
            int i2 = this.mFlexWrap;
            if (isMainAxisDirectionHorizontal) {
                if (i2 == 0) {
                    this.mOrientationHelper = new ws1(this);
                    ws1Var = new ws1(this);
                } else {
                    this.mOrientationHelper = new ws1(this);
                    ws1Var = new ws1(this);
                }
            } else if (i2 == 0) {
                this.mOrientationHelper = new ws1(this);
                ws1Var = new ws1(this);
            } else {
                this.mOrientationHelper = new ws1(this);
                ws1Var = new ws1(this);
            }
            this.mSubOrientationHelper = ws1Var;
        }
    }

    private int fill(s sVar, r32 r32Var, LayoutState layoutState) {
        if (layoutState.mScrollingOffset != Integer.MIN_VALUE) {
            if (layoutState.mAvailable < 0) {
                layoutState.mScrollingOffset += layoutState.mAvailable;
            }
            recycleByLayoutState(sVar, layoutState);
        }
        int i2 = layoutState.mAvailable;
        int i3 = layoutState.mAvailable;
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int i4 = 0;
        while (true) {
            if ((i3 > 0 || this.mLayoutState.mInfinite) && layoutState.hasMore(r32Var, this.mFlexLines)) {
                FlexLine flexLine = this.mFlexLines.get(layoutState.mFlexLinePosition);
                layoutState.mPosition = flexLine.mFirstIndex;
                i4 += layoutFlexLine(flexLine, layoutState);
                if (isMainAxisDirectionHorizontal || !this.mIsRtl) {
                    layoutState.mOffset = (flexLine.getCrossSize() * layoutState.mLayoutDirection) + layoutState.mOffset;
                } else {
                    layoutState.mOffset -= flexLine.getCrossSize() * layoutState.mLayoutDirection;
                }
                i3 -= flexLine.getCrossSize();
            }
        }
        layoutState.mAvailable -= i4;
        if (layoutState.mScrollingOffset != Integer.MIN_VALUE) {
            layoutState.mScrollingOffset += i4;
            if (layoutState.mAvailable < 0) {
                layoutState.mScrollingOffset += layoutState.mAvailable;
            }
            recycleByLayoutState(sVar, layoutState);
        }
        return i2 - layoutState.mAvailable;
    }

    private View findFirstReferenceChild(int i2) {
        View findReferenceChild = findReferenceChild(0, getChildCount(), i2);
        if (findReferenceChild == null) {
            return null;
        }
        int i3 = this.mFlexboxHelper.mIndexToFlexLine[getPosition(findReferenceChild)];
        if (i3 != -1) {
            return findFirstReferenceViewInLine(findReferenceChild, this.mFlexLines.get(i3));
        }
        return null;
    }

    private View findFirstReferenceViewInLine(View view, FlexLine flexLine) {
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int i2 = flexLine.mItemCount;
        for (int i3 = 1; i3 < i2; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.mIsRtl || isMainAxisDirectionHorizontal) {
                    if (this.mOrientationHelper.mo2508(view) <= this.mOrientationHelper.mo2508(childAt)) {
                    }
                    view = childAt;
                } else {
                    if (this.mOrientationHelper.mo2515(view) >= this.mOrientationHelper.mo2515(childAt)) {
                    }
                    view = childAt;
                }
            }
        }
        return view;
    }

    private View findLastReferenceChild(int i2) {
        View findReferenceChild = findReferenceChild(getChildCount() - 1, -1, i2);
        if (findReferenceChild == null) {
            return null;
        }
        return findLastReferenceViewInLine(findReferenceChild, this.mFlexLines.get(this.mFlexboxHelper.mIndexToFlexLine[getPosition(findReferenceChild)]));
    }

    private View findLastReferenceViewInLine(View view, FlexLine flexLine) {
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int childCount = (getChildCount() - flexLine.mItemCount) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.mIsRtl || isMainAxisDirectionHorizontal) {
                    if (this.mOrientationHelper.mo2515(view) >= this.mOrientationHelper.mo2515(childAt)) {
                    }
                    view = childAt;
                } else {
                    if (this.mOrientationHelper.mo2508(view) <= this.mOrientationHelper.mo2508(childAt)) {
                    }
                    view = childAt;
                }
            }
        }
        return view;
    }

    private View findOneVisibleChild(int i2, int i3, boolean z) {
        int i4 = i3 > i2 ? 1 : -1;
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (isViewVisible(childAt, z)) {
                return childAt;
            }
            i2 += i4;
        }
        return null;
    }

    private View findReferenceChild(int i2, int i3, int i4) {
        ensureOrientationHelper();
        ensureLayoutState();
        int mo2504 = this.mOrientationHelper.mo2504();
        int mo2513 = this.mOrientationHelper.mo2513();
        int i5 = i3 > i2 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            int position = getPosition(childAt);
            if (position >= 0 && position < i4) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.mo2508(childAt) >= mo2504 && this.mOrientationHelper.mo2515(childAt) <= mo2513) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i2 += i5;
        }
        return view == null ? view2 : view;
    }

    private int fixLayoutEndGap(int i2, s sVar, r32 r32Var, boolean z) {
        int i3;
        int mo2513;
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            int mo25132 = this.mOrientationHelper.mo2513() - i2;
            if (mo25132 <= 0) {
                return 0;
            }
            i3 = -handleScrollingMainOrientation(-mo25132, sVar, r32Var);
        } else {
            int mo2504 = i2 - this.mOrientationHelper.mo2504();
            if (mo2504 <= 0) {
                return 0;
            }
            i3 = handleScrollingMainOrientation(mo2504, sVar, r32Var);
        }
        int i4 = i3;
        int i5 = i2 + i4;
        if (!z || (mo2513 = this.mOrientationHelper.mo2513() - i5) <= 0) {
            return i4;
        }
        this.mOrientationHelper.mo2506(mo2513);
        return i4 + mo2513;
    }

    private int fixLayoutStartGap(int i2, s sVar, r32 r32Var, boolean z) {
        int i3;
        int mo2504;
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            int mo25042 = i2 - this.mOrientationHelper.mo2504();
            if (mo25042 <= 0) {
                return 0;
            }
            i3 = -handleScrollingMainOrientation(mo25042, sVar, r32Var);
        } else {
            int mo2513 = this.mOrientationHelper.mo2513() - i2;
            if (mo2513 <= 0) {
                return 0;
            }
            i3 = handleScrollingMainOrientation(-mo2513, sVar, r32Var);
        }
        int i4 = i3;
        int i5 = i2 + i4;
        if (!z || (mo2504 = i5 - this.mOrientationHelper.mo2504()) <= 0) {
            return i4;
        }
        this.mOrientationHelper.mo2506(-mo2504);
        return i4 - mo2504;
    }

    private int getChildBottom(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    private View getChildClosestToStart() {
        return getChildAt(0);
    }

    private int getChildLeft(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    private int getChildRight(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }

    private int getChildTop(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    private int handleScrollingMainOrientation(int i2, s sVar, r32 r32Var) {
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        ensureOrientationHelper();
        int i3 = 1;
        this.mLayoutState.mShouldRecycle = true;
        boolean z = !isMainAxisDirectionHorizontal() && this.mIsRtl;
        if (!z ? i2 <= 0 : i2 >= 0) {
            i3 = -1;
        }
        int abs = Math.abs(i2);
        updateLayoutState(i3, abs);
        int fill = this.mLayoutState.mScrollingOffset + fill(sVar, r32Var, this.mLayoutState);
        if (fill < 0) {
            return 0;
        }
        if (z) {
            if (abs > fill) {
                i2 = (-i3) * fill;
            }
        } else if (abs > fill) {
            i2 = i3 * fill;
        }
        this.mOrientationHelper.mo2506(-i2);
        this.mLayoutState.mLastScrollDelta = i2;
        return i2;
    }

    private int handleScrollingSubOrientation(int i2) {
        int height;
        int height2;
        int i3;
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        ensureOrientationHelper();
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        View view = this.mParent;
        if (isMainAxisDirectionHorizontal) {
            height = view.getWidth();
            height2 = getWidth();
        } else {
            height = view.getHeight();
            height2 = getHeight();
        }
        int layoutDirection = getLayoutDirection();
        AnchorInfo anchorInfo = this.mAnchorInfo;
        if (layoutDirection == 1) {
            int abs = Math.abs(i2);
            if (i2 < 0) {
                i3 = Math.min((height2 + anchorInfo.mPerpendicularCoordinate) - height, abs);
                return -i3;
            }
            if (anchorInfo.mPerpendicularCoordinate + i2 <= 0) {
                return i2;
            }
        } else {
            if (i2 > 0) {
                return Math.min((height2 - anchorInfo.mPerpendicularCoordinate) - height, i2);
            }
            if (anchorInfo.mPerpendicularCoordinate + i2 >= 0) {
                return i2;
            }
        }
        i3 = this.mAnchorInfo.mPerpendicularCoordinate;
        return -i3;
    }

    private static boolean isMeasurementUpToDate(int i2, int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (i4 > 0 && i2 != i4) {
            return false;
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0 && (mode != 1073741824 || size != i2)) {
                return false;
            }
        } else if (size < i2) {
            return false;
        }
        return true;
    }

    private boolean isViewVisible(View view, boolean z) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int childLeft = getChildLeft(view);
        int childTop = getChildTop(view);
        int childRight = getChildRight(view);
        int childBottom = getChildBottom(view);
        boolean z2 = paddingLeft <= childLeft && width >= childRight;
        boolean z3 = childLeft >= width || childRight >= paddingLeft;
        boolean z4 = paddingTop <= childTop && height >= childBottom;
        boolean z5 = childTop >= height || childBottom >= paddingTop;
        if (z) {
            if (z2 && z4) {
                return true;
            }
        } else if (z3 && z5) {
            return true;
        }
        return false;
    }

    private int layoutFlexLine(FlexLine flexLine, LayoutState layoutState) {
        return isMainAxisDirectionHorizontal() ? layoutFlexLineMainAxisHorizontal(flexLine, layoutState) : layoutFlexLineMainAxisVertical(flexLine, layoutState);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int layoutFlexLineMainAxisHorizontal(FlexLine flexLine, LayoutState layoutState) {
        float f;
        float f2;
        float f3;
        int itemCount;
        int i2;
        int round;
        int round2;
        FlexLine flexLine2 = flexLine;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int width = getWidth();
        int i3 = layoutState.mOffset;
        if (layoutState.mLayoutDirection == -1) {
            i3 -= flexLine2.mCrossSize;
        }
        int i4 = i3;
        int i5 = layoutState.mPosition;
        int i6 = this.mJustifyContent;
        int i7 = 0;
        if (i6 == 0) {
            f = paddingLeft;
            f2 = width - paddingRight;
        } else if (i6 == 1) {
            int i8 = flexLine2.mMainSize;
            float f4 = (width - i8) + paddingRight;
            f2 = i8 - paddingLeft;
            f = f4;
        } else {
            if (i6 != 2) {
                if (i6 == 3) {
                    f = paddingLeft;
                    f3 = (width - flexLine2.mMainSize) / (flexLine2.mItemCount != 1 ? r5 - 1 : 1.0f);
                    f2 = width - paddingRight;
                } else if (i6 == 4) {
                    int i9 = flexLine2.mItemCount;
                    f3 = i9 != 0 ? (width - flexLine2.mMainSize) / i9 : 0.0f;
                    float f5 = f3 / 2.0f;
                    f = paddingLeft + f5;
                    f2 = (width - paddingRight) - f5;
                } else {
                    if (i6 != 5) {
                        ao1.m3533(i6, "Invalid justifyContent is set: ");
                        return 0;
                    }
                    f3 = flexLine2.mItemCount != 0 ? (width - flexLine2.mMainSize) / (r5 + 1) : 0.0f;
                    f = paddingLeft + f3;
                    f2 = (width - paddingRight) - f3;
                }
                float f6 = f - this.mAnchorInfo.mPerpendicularCoordinate;
                float f7 = f2 - this.mAnchorInfo.mPerpendicularCoordinate;
                float max = Math.max(f3, 0.0f);
                itemCount = flexLine2.getItemCount();
                i2 = i5;
                while (i2 < i5 + itemCount) {
                    float f8 = f7;
                    View flexItemAt = getFlexItemAt(i2);
                    if (flexItemAt == null) {
                        f7 = f8;
                    } else {
                        int i10 = layoutState.mLayoutDirection;
                        calculateItemDecorationsForChild(flexItemAt, TEMP_RECT);
                        if (i10 == 1) {
                            addView(flexItemAt);
                        } else {
                            addView(flexItemAt, i7);
                            i7++;
                        }
                        int i11 = i7;
                        FlexboxHelper flexboxHelper = this.mFlexboxHelper;
                        long j = flexboxHelper.mMeasureSpecCache[i2];
                        int extractLowerInt = flexboxHelper.extractLowerInt(j);
                        int extractHigherInt = this.mFlexboxHelper.extractHigherInt(j);
                        if (shouldMeasureChild(flexItemAt, extractLowerInt, extractHigherInt, (LayoutParams) flexItemAt.getLayoutParams())) {
                            flexItemAt.measure(extractLowerInt, extractHigherInt);
                        }
                        float leftDecorationWidth = f6 + getLeftDecorationWidth(flexItemAt) + ((ViewGroup.MarginLayoutParams) r15).leftMargin;
                        float rightDecorationWidth = f8 - (getRightDecorationWidth(flexItemAt) + ((ViewGroup.MarginLayoutParams) r15).rightMargin);
                        int topDecorationHeight = getTopDecorationHeight(flexItemAt) + i4;
                        boolean z = this.mIsRtl;
                        FlexboxHelper flexboxHelper2 = this.mFlexboxHelper;
                        if (z) {
                            round = Math.round(rightDecorationWidth) - flexItemAt.getMeasuredWidth();
                            round2 = Math.round(rightDecorationWidth);
                        } else {
                            round = Math.round(leftDecorationWidth);
                            round2 = Math.round(leftDecorationWidth) + flexItemAt.getMeasuredWidth();
                        }
                        flexboxHelper2.layoutSingleChildHorizontal(flexItemAt, flexLine2, round, topDecorationHeight, round2, flexItemAt.getMeasuredHeight() + topDecorationHeight);
                        f6 = getRightDecorationWidth(flexItemAt) + flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r15).rightMargin + max + leftDecorationWidth;
                        i7 = i11;
                        f7 = rightDecorationWidth - ((getLeftDecorationWidth(flexItemAt) + (flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r15).leftMargin)) + max);
                    }
                    i2++;
                    flexLine2 = flexLine;
                }
                layoutState.mFlexLinePosition += this.mLayoutState.mLayoutDirection;
                return flexLine.getCrossSize();
            }
            float f9 = (width - flexLine2.mMainSize) / 2.0f;
            f = paddingLeft + f9;
            f2 = (width - paddingRight) - f9;
        }
        f3 = 0.0f;
        float f62 = f - this.mAnchorInfo.mPerpendicularCoordinate;
        float f72 = f2 - this.mAnchorInfo.mPerpendicularCoordinate;
        float max2 = Math.max(f3, 0.0f);
        itemCount = flexLine2.getItemCount();
        i2 = i5;
        while (i2 < i5 + itemCount) {
        }
        layoutState.mFlexLinePosition += this.mLayoutState.mLayoutDirection;
        return flexLine.getCrossSize();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int layoutFlexLineMainAxisVertical(FlexLine flexLine, LayoutState layoutState) {
        float f;
        float f2;
        float f3;
        int itemCount;
        int i2;
        int round;
        int i3;
        int measuredWidth;
        int i4;
        int i5;
        int round2;
        int measuredHeight;
        FlexLine flexLine2 = flexLine;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i6 = layoutState.mOffset;
        int i7 = layoutState.mOffset;
        if (layoutState.mLayoutDirection == -1) {
            int i8 = flexLine2.mCrossSize;
            i6 -= i8;
            i7 += i8;
        }
        int i9 = i6;
        int i10 = i7;
        int i11 = layoutState.mPosition;
        int i12 = this.mJustifyContent;
        int i13 = 0;
        if (i12 == 0) {
            f = paddingTop;
            f2 = height - paddingBottom;
        } else if (i12 == 1) {
            int i14 = flexLine2.mMainSize;
            float f4 = (height - i14) + paddingBottom;
            f2 = i14 - paddingTop;
            f = f4;
        } else {
            if (i12 != 2) {
                if (i12 == 3) {
                    f = paddingTop;
                    f3 = (height - flexLine2.mMainSize) / (flexLine2.mItemCount != 1 ? r5 - 1 : 1.0f);
                    f2 = height - paddingBottom;
                } else if (i12 == 4) {
                    int i15 = flexLine2.mItemCount;
                    f3 = i15 != 0 ? (height - flexLine2.mMainSize) / i15 : 0.0f;
                    float f5 = f3 / 2.0f;
                    f = paddingTop + f5;
                    f2 = (height - paddingBottom) - f5;
                } else {
                    if (i12 != 5) {
                        ao1.m3533(i12, "Invalid justifyContent is set: ");
                        return 0;
                    }
                    f3 = flexLine2.mItemCount != 0 ? (height - flexLine2.mMainSize) / (r5 + 1) : 0.0f;
                    f = paddingTop + f3;
                    f2 = (height - paddingBottom) - f3;
                }
                float f6 = f - this.mAnchorInfo.mPerpendicularCoordinate;
                float f7 = f2 - this.mAnchorInfo.mPerpendicularCoordinate;
                float max = Math.max(f3, 0.0f);
                itemCount = flexLine2.getItemCount();
                i2 = i11;
                while (i2 < i11 + itemCount) {
                    float f8 = f7;
                    View flexItemAt = getFlexItemAt(i2);
                    if (flexItemAt == null) {
                        f7 = f8;
                    } else {
                        FlexboxHelper flexboxHelper = this.mFlexboxHelper;
                        long j = flexboxHelper.mMeasureSpecCache[i2];
                        int extractLowerInt = flexboxHelper.extractLowerInt(j);
                        int extractHigherInt = this.mFlexboxHelper.extractHigherInt(j);
                        if (shouldMeasureChild(flexItemAt, extractLowerInt, extractHigherInt, (LayoutParams) flexItemAt.getLayoutParams())) {
                            flexItemAt.measure(extractLowerInt, extractHigherInt);
                        }
                        float topDecorationHeight = f6 + getTopDecorationHeight(flexItemAt) + ((ViewGroup.MarginLayoutParams) r12).topMargin;
                        float bottomDecorationHeight = f8 - (getBottomDecorationHeight(flexItemAt) + ((ViewGroup.MarginLayoutParams) r12).rightMargin);
                        int i16 = layoutState.mLayoutDirection;
                        calculateItemDecorationsForChild(flexItemAt, TEMP_RECT);
                        if (i16 == 1) {
                            addView(flexItemAt);
                        } else {
                            addView(flexItemAt, i13);
                            i13++;
                        }
                        int i17 = i13;
                        int leftDecorationWidth = getLeftDecorationWidth(flexItemAt) + i9;
                        int rightDecorationWidth = i10 - getRightDecorationWidth(flexItemAt);
                        boolean z = this.mIsRtl;
                        boolean z2 = this.mFromBottomToTop;
                        FlexboxHelper flexboxHelper2 = this.mFlexboxHelper;
                        if (z) {
                            if (z2) {
                                i3 = rightDecorationWidth - flexItemAt.getMeasuredWidth();
                                round = Math.round(bottomDecorationHeight) - flexItemAt.getMeasuredHeight();
                                measuredHeight = Math.round(bottomDecorationHeight);
                                int i18 = i3;
                                measuredWidth = rightDecorationWidth;
                                i5 = i18;
                                i4 = round;
                                round2 = measuredHeight;
                                flexboxHelper2.layoutSingleChildVertical(flexItemAt, flexLine2, z, i5, i4, measuredWidth, round2);
                                f6 = getBottomDecorationHeight(flexItemAt) + flexItemAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r12).topMargin + max + topDecorationHeight;
                                i13 = i17;
                                f7 = bottomDecorationHeight - ((getTopDecorationHeight(flexItemAt) + (flexItemAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r12).bottomMargin)) + max);
                            } else {
                                i3 = rightDecorationWidth - flexItemAt.getMeasuredWidth();
                                round = Math.round(topDecorationHeight);
                            }
                        } else if (z2) {
                            int round3 = Math.round(bottomDecorationHeight) - flexItemAt.getMeasuredHeight();
                            measuredWidth = flexItemAt.getMeasuredWidth() + leftDecorationWidth;
                            i4 = round3;
                            i5 = leftDecorationWidth;
                            round2 = Math.round(bottomDecorationHeight);
                            flexboxHelper2.layoutSingleChildVertical(flexItemAt, flexLine2, z, i5, i4, measuredWidth, round2);
                            f6 = getBottomDecorationHeight(flexItemAt) + flexItemAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r12).topMargin + max + topDecorationHeight;
                            i13 = i17;
                            f7 = bottomDecorationHeight - ((getTopDecorationHeight(flexItemAt) + (flexItemAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r12).bottomMargin)) + max);
                        } else {
                            round = Math.round(topDecorationHeight);
                            rightDecorationWidth = flexItemAt.getMeasuredWidth() + leftDecorationWidth;
                            i3 = leftDecorationWidth;
                        }
                        measuredHeight = flexItemAt.getMeasuredHeight() + Math.round(topDecorationHeight);
                        int i182 = i3;
                        measuredWidth = rightDecorationWidth;
                        i5 = i182;
                        i4 = round;
                        round2 = measuredHeight;
                        flexboxHelper2.layoutSingleChildVertical(flexItemAt, flexLine2, z, i5, i4, measuredWidth, round2);
                        f6 = getBottomDecorationHeight(flexItemAt) + flexItemAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r12).topMargin + max + topDecorationHeight;
                        i13 = i17;
                        f7 = bottomDecorationHeight - ((getTopDecorationHeight(flexItemAt) + (flexItemAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r12).bottomMargin)) + max);
                    }
                    i2++;
                    flexLine2 = flexLine;
                }
                layoutState.mFlexLinePosition += this.mLayoutState.mLayoutDirection;
                return flexLine.getCrossSize();
            }
            float f9 = (height - flexLine2.mMainSize) / 2.0f;
            f = paddingTop + f9;
            f2 = (height - paddingBottom) - f9;
        }
        f3 = 0.0f;
        float f62 = f - this.mAnchorInfo.mPerpendicularCoordinate;
        float f72 = f2 - this.mAnchorInfo.mPerpendicularCoordinate;
        float max2 = Math.max(f3, 0.0f);
        itemCount = flexLine2.getItemCount();
        i2 = i11;
        while (i2 < i11 + itemCount) {
        }
        layoutState.mFlexLinePosition += this.mLayoutState.mLayoutDirection;
        return flexLine.getCrossSize();
    }

    private void recycleByLayoutState(s sVar, LayoutState layoutState) {
        if (layoutState.mShouldRecycle) {
            if (layoutState.mLayoutDirection == -1) {
                recycleFlexLinesFromEnd(sVar, layoutState);
            } else {
                recycleFlexLinesFromStart(sVar, layoutState);
            }
        }
    }

    private void recycleChildren(s sVar, int i2, int i3) {
        while (i3 >= i2) {
            removeAndRecycleViewAt(i3, sVar);
            i3--;
        }
    }

    private void recycleFlexLinesFromEnd(s sVar, LayoutState layoutState) {
        if (layoutState.mScrollingOffset >= 0) {
            this.mOrientationHelper.mo2509();
            int unused = layoutState.mScrollingOffset;
            int childCount = getChildCount();
            if (childCount != 0) {
                int i2 = childCount - 1;
                int i3 = this.mFlexboxHelper.mIndexToFlexLine[getPosition(getChildAt(i2))];
                if (i3 != -1) {
                    FlexLine flexLine = this.mFlexLines.get(i3);
                    int i4 = i2;
                    while (true) {
                        if (i4 < 0) {
                            break;
                        }
                        View childAt = getChildAt(i4);
                        if (!canViewBeRecycledFromEnd(childAt, layoutState.mScrollingOffset)) {
                            break;
                        }
                        if (flexLine.mFirstIndex == getPosition(childAt)) {
                            if (i3 <= 0) {
                                childCount = i4;
                                break;
                            } else {
                                i3 += layoutState.mLayoutDirection;
                                flexLine = this.mFlexLines.get(i3);
                                childCount = i4;
                            }
                        }
                        i4--;
                    }
                    recycleChildren(sVar, childCount, i2);
                }
            }
        }
    }

    private void recycleFlexLinesFromStart(s sVar, LayoutState layoutState) {
        int childCount;
        if (layoutState.mScrollingOffset < 0 || (childCount = getChildCount()) == 0) {
            return;
        }
        int i2 = this.mFlexboxHelper.mIndexToFlexLine[getPosition(getChildAt(0))];
        if (i2 != -1) {
            FlexLine flexLine = this.mFlexLines.get(i2);
            int i3 = 0;
            int i4 = -1;
            while (i3 < childCount) {
                View childAt = getChildAt(i3);
                if (!canViewBeRecycledFromStart(childAt, layoutState.mScrollingOffset)) {
                    break;
                }
                if (flexLine.mLastIndex == getPosition(childAt)) {
                    if (i2 >= this.mFlexLines.size() - 1) {
                        break;
                    }
                    i2 += layoutState.mLayoutDirection;
                    flexLine = this.mFlexLines.get(i2);
                    i4 = i3;
                }
                i3++;
            }
            i3 = i4;
            recycleChildren(sVar, 0, i3);
        }
    }

    private void resolveInfiniteAmount() {
        int heightMode = isMainAxisDirectionHorizontal() ? getHeightMode() : getWidthMode();
        this.mLayoutState.mInfinite = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        if (r6.mFlexWrap == 2) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004a, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        if (r6.mFlexWrap == 2) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void resolveLayoutDirection() {
        int layoutDirection = getLayoutDirection();
        int i2 = this.mFlexDirection;
        if (i2 == 0) {
            this.mIsRtl = layoutDirection == 1;
        } else if (i2 == 1) {
            this.mIsRtl = layoutDirection != 1;
        } else if (i2 == 2) {
            boolean z = layoutDirection == 1;
            this.mIsRtl = z;
            if (this.mFlexWrap == 2) {
                this.mIsRtl = !z;
            }
        } else {
            if (i2 == 3) {
                r3 = layoutDirection == 1;
                this.mIsRtl = r3;
                if (this.mFlexWrap == 2) {
                    this.mIsRtl = !r3;
                }
                this.mFromBottomToTop = true;
                return;
            }
            this.mIsRtl = false;
        }
        this.mFromBottomToTop = r3;
    }

    private boolean shouldMeasureChild(View view, int i2, int i3, RecyclerView.LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getHeight(), i3, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    private boolean updateAnchorFromChildren(r32 r32Var, AnchorInfo anchorInfo) {
        if (getChildCount() != 0) {
            View findLastReferenceChild = anchorInfo.mLayoutFromEnd ? findLastReferenceChild(r32Var.m8759()) : findFirstReferenceChild(r32Var.m8759());
            if (findLastReferenceChild != null) {
                anchorInfo.assignFromView(findLastReferenceChild);
                if (!r32Var.f12701 && supportsPredictiveItemAnimations() && (this.mOrientationHelper.mo2508(findLastReferenceChild) >= this.mOrientationHelper.mo2513() || this.mOrientationHelper.mo2515(findLastReferenceChild) < this.mOrientationHelper.mo2504())) {
                    boolean z = anchorInfo.mLayoutFromEnd;
                    ws1 ws1Var = this.mOrientationHelper;
                    anchorInfo.mCoordinate = z ? ws1Var.mo2513() : ws1Var.mo2504();
                }
                return true;
            }
        }
        return false;
    }

    private boolean updateAnchorFromPendingState(r32 r32Var, AnchorInfo anchorInfo, SavedState savedState) {
        int i2;
        if (r32Var.f12701 || (i2 = this.mPendingScrollPosition) == -1) {
            return false;
        }
        if (i2 < 0 || i2 >= r32Var.m8759()) {
            this.mPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
            return false;
        }
        anchorInfo.mPosition = this.mPendingScrollPosition;
        anchorInfo.mFlexLinePosition = this.mFlexboxHelper.mIndexToFlexLine[anchorInfo.mPosition];
        SavedState savedState2 = this.mPendingSavedState;
        if (savedState2 != null && savedState2.hasValidAnchor(r32Var.m8759())) {
            anchorInfo.mCoordinate = this.mOrientationHelper.mo2504() + savedState.mAnchorOffset;
            anchorInfo.mAssignedFromSavedState = true;
            anchorInfo.mFlexLinePosition = -1;
        } else if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
            View findViewByPosition = findViewByPosition(this.mPendingScrollPosition);
            if (findViewByPosition != null) {
                if (this.mOrientationHelper.mo2516(findViewByPosition) <= this.mOrientationHelper.mo2505()) {
                    int mo2508 = this.mOrientationHelper.mo2508(findViewByPosition) - this.mOrientationHelper.mo2504();
                    ws1 ws1Var = this.mOrientationHelper;
                    if (mo2508 < 0) {
                        anchorInfo.mCoordinate = ws1Var.mo2504();
                        anchorInfo.mLayoutFromEnd = false;
                    } else if (ws1Var.mo2513() - this.mOrientationHelper.mo2515(findViewByPosition) < 0) {
                        anchorInfo.mCoordinate = this.mOrientationHelper.mo2513();
                        anchorInfo.mLayoutFromEnd = true;
                    } else {
                        boolean z = anchorInfo.mLayoutFromEnd;
                        ws1 ws1Var2 = this.mOrientationHelper;
                        anchorInfo.mCoordinate = z ? this.mOrientationHelper.m9838() + ws1Var2.mo2515(findViewByPosition) : ws1Var2.mo2508(findViewByPosition);
                    }
                }
            } else if (getChildCount() > 0) {
                anchorInfo.mLayoutFromEnd = this.mPendingScrollPosition < getPosition(getChildAt(0));
            }
            anchorInfo.assignCoordinateFromPadding();
        } else {
            anchorInfo.mCoordinate = (isMainAxisDirectionHorizontal() || !this.mIsRtl) ? this.mOrientationHelper.mo2504() + this.mPendingScrollPositionOffset : this.mPendingScrollPositionOffset - this.mOrientationHelper.mo2514();
        }
        return true;
    }

    private void updateAnchorInfoForLayout(r32 r32Var, AnchorInfo anchorInfo) {
        if (updateAnchorFromPendingState(r32Var, anchorInfo, this.mPendingSavedState) || updateAnchorFromChildren(r32Var, anchorInfo)) {
            return;
        }
        anchorInfo.assignCoordinateFromPadding();
        anchorInfo.mPosition = 0;
        anchorInfo.mFlexLinePosition = 0;
    }

    private void updateDirtyPosition(int i2) {
        if (i2 < findLastVisibleItemPosition()) {
            int childCount = getChildCount();
            this.mFlexboxHelper.ensureMeasureSpecCache(childCount);
            this.mFlexboxHelper.ensureMeasuredSizeCache(childCount);
            this.mFlexboxHelper.ensureIndexToFlexLine(childCount);
            if (i2 < this.mFlexboxHelper.mIndexToFlexLine.length) {
                this.mDirtyPosition = i2;
                View childClosestToStart = getChildClosestToStart();
                if (childClosestToStart != null) {
                    this.mPendingScrollPosition = getPosition(childClosestToStart);
                    if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
                        this.mPendingScrollPositionOffset = this.mOrientationHelper.mo2508(childClosestToStart) - this.mOrientationHelper.mo2504();
                    } else {
                        this.mPendingScrollPositionOffset = this.mOrientationHelper.mo2514() + this.mOrientationHelper.mo2515(childClosestToStart);
                    }
                }
            }
        }
    }

    private void updateFlexLines(int i2) {
        int i3;
        int i4;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z = false;
        if (isMainAxisDirectionHorizontal()) {
            int i5 = this.mLastWidth;
            if (i5 != Integer.MIN_VALUE && i5 != width) {
                z = true;
            }
            if (this.mLayoutState.mInfinite) {
                i3 = this.mContext.getResources().getDisplayMetrics().heightPixels;
            }
            i3 = this.mLayoutState.mAvailable;
        } else {
            int i6 = this.mLastHeight;
            if (i6 != Integer.MIN_VALUE && i6 != height) {
                z = true;
            }
            if (this.mLayoutState.mInfinite) {
                i3 = this.mContext.getResources().getDisplayMetrics().widthPixels;
            }
            i3 = this.mLayoutState.mAvailable;
        }
        this.mLastWidth = width;
        this.mLastHeight = height;
        int i7 = this.mDirtyPosition;
        if (i7 == -1 && (this.mPendingScrollPosition != -1 || z)) {
            if (this.mAnchorInfo.mLayoutFromEnd) {
                return;
            }
            this.mFlexLines.clear();
            this.mFlexLinesResult.reset();
            boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
            FlexboxHelper flexboxHelper = this.mFlexboxHelper;
            FlexboxHelper.FlexLinesResult flexLinesResult = this.mFlexLinesResult;
            int i8 = this.mAnchorInfo.mPosition;
            List<FlexLine> list = this.mFlexLines;
            if (isMainAxisDirectionHorizontal) {
                flexboxHelper.calculateHorizontalFlexLinesToIndex(flexLinesResult, makeMeasureSpec, makeMeasureSpec2, i3, i8, list);
            } else {
                flexboxHelper.calculateVerticalFlexLinesToIndex(flexLinesResult, makeMeasureSpec, makeMeasureSpec2, i3, i8, list);
            }
            this.mFlexLines = this.mFlexLinesResult.mFlexLines;
            this.mFlexboxHelper.determineMainSize(makeMeasureSpec, makeMeasureSpec2);
            this.mFlexboxHelper.stretchViews();
            AnchorInfo anchorInfo = this.mAnchorInfo;
            anchorInfo.mFlexLinePosition = this.mFlexboxHelper.mIndexToFlexLine[anchorInfo.mPosition];
            this.mLayoutState.mFlexLinePosition = this.mAnchorInfo.mFlexLinePosition;
            return;
        }
        AnchorInfo anchorInfo2 = this.mAnchorInfo;
        int min = i7 != -1 ? Math.min(i7, anchorInfo2.mPosition) : anchorInfo2.mPosition;
        this.mFlexLinesResult.reset();
        boolean isMainAxisDirectionHorizontal2 = isMainAxisDirectionHorizontal();
        List<FlexLine> list2 = this.mFlexLines;
        if (isMainAxisDirectionHorizontal2) {
            int size = list2.size();
            FlexboxHelper flexboxHelper2 = this.mFlexboxHelper;
            if (size > 0) {
                flexboxHelper2.clearFlexLines(this.mFlexLines, min);
                this.mFlexboxHelper.calculateFlexLines(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, i3, min, this.mAnchorInfo.mPosition, this.mFlexLines);
                i4 = min;
                this.mFlexLines = this.mFlexLinesResult.mFlexLines;
                this.mFlexboxHelper.determineMainSize(makeMeasureSpec, makeMeasureSpec2, i4);
                this.mFlexboxHelper.stretchViews(i4);
            }
            i4 = min;
            flexboxHelper2.ensureIndexToFlexLine(i2);
            this.mFlexboxHelper.calculateHorizontalFlexLines(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, i3, 0, this.mFlexLines);
            this.mFlexLines = this.mFlexLinesResult.mFlexLines;
            this.mFlexboxHelper.determineMainSize(makeMeasureSpec, makeMeasureSpec2, i4);
            this.mFlexboxHelper.stretchViews(i4);
        }
        i4 = min;
        int size2 = list2.size();
        FlexboxHelper flexboxHelper3 = this.mFlexboxHelper;
        if (size2 <= 0) {
            flexboxHelper3.ensureIndexToFlexLine(i2);
            this.mFlexboxHelper.calculateVerticalFlexLines(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, i3, 0, this.mFlexLines);
            this.mFlexLines = this.mFlexLinesResult.mFlexLines;
            this.mFlexboxHelper.determineMainSize(makeMeasureSpec, makeMeasureSpec2, i4);
            this.mFlexboxHelper.stretchViews(i4);
        }
        flexboxHelper3.clearFlexLines(this.mFlexLines, i4);
        min = i4;
        this.mFlexboxHelper.calculateFlexLines(this.mFlexLinesResult, makeMeasureSpec2, makeMeasureSpec, i3, min, this.mAnchorInfo.mPosition, this.mFlexLines);
        makeMeasureSpec2 = makeMeasureSpec2;
        makeMeasureSpec = makeMeasureSpec;
        i4 = min;
        this.mFlexLines = this.mFlexLinesResult.mFlexLines;
        this.mFlexboxHelper.determineMainSize(makeMeasureSpec, makeMeasureSpec2, i4);
        this.mFlexboxHelper.stretchViews(i4);
    }

    private void updateLayoutState(int i2, int i3) {
        this.mLayoutState.mLayoutDirection = i2;
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        boolean z = !isMainAxisDirectionHorizontal && this.mIsRtl;
        if (i2 == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            this.mLayoutState.mOffset = this.mOrientationHelper.mo2515(childAt);
            int position = getPosition(childAt);
            View findLastReferenceViewInLine = findLastReferenceViewInLine(childAt, this.mFlexLines.get(this.mFlexboxHelper.mIndexToFlexLine[position]));
            this.mLayoutState.mItemDirection = 1;
            LayoutState layoutState = this.mLayoutState;
            layoutState.mPosition = position + layoutState.mItemDirection;
            int length = this.mFlexboxHelper.mIndexToFlexLine.length;
            int i4 = this.mLayoutState.mPosition;
            LayoutState layoutState2 = this.mLayoutState;
            if (length <= i4) {
                layoutState2.mFlexLinePosition = -1;
            } else {
                layoutState2.mFlexLinePosition = this.mFlexboxHelper.mIndexToFlexLine[layoutState2.mPosition];
            }
            LayoutState layoutState3 = this.mLayoutState;
            ws1 ws1Var = this.mOrientationHelper;
            if (z) {
                layoutState3.mOffset = ws1Var.mo2508(findLastReferenceViewInLine);
                this.mLayoutState.mScrollingOffset = this.mOrientationHelper.mo2504() + (-this.mOrientationHelper.mo2508(findLastReferenceViewInLine));
                LayoutState layoutState4 = this.mLayoutState;
                layoutState4.mScrollingOffset = layoutState4.mScrollingOffset >= 0 ? this.mLayoutState.mScrollingOffset : 0;
            } else {
                layoutState3.mOffset = ws1Var.mo2515(findLastReferenceViewInLine);
                this.mLayoutState.mScrollingOffset = this.mOrientationHelper.mo2515(findLastReferenceViewInLine) - this.mOrientationHelper.mo2513();
            }
            if ((this.mLayoutState.mFlexLinePosition == -1 || this.mLayoutState.mFlexLinePosition > this.mFlexLines.size() - 1) && this.mLayoutState.mPosition <= getFlexItemCount()) {
                int i5 = i3 - this.mLayoutState.mScrollingOffset;
                this.mFlexLinesResult.reset();
                if (i5 > 0) {
                    FlexboxHelper flexboxHelper = this.mFlexboxHelper;
                    FlexboxHelper.FlexLinesResult flexLinesResult = this.mFlexLinesResult;
                    int i6 = this.mLayoutState.mPosition;
                    List<FlexLine> list = this.mFlexLines;
                    if (isMainAxisDirectionHorizontal) {
                        flexboxHelper.calculateHorizontalFlexLines(flexLinesResult, makeMeasureSpec, makeMeasureSpec2, i5, i6, list);
                    } else {
                        flexboxHelper.calculateVerticalFlexLines(flexLinesResult, makeMeasureSpec, makeMeasureSpec2, i5, i6, list);
                    }
                    this.mFlexboxHelper.determineMainSize(makeMeasureSpec, makeMeasureSpec2, this.mLayoutState.mPosition);
                    this.mFlexboxHelper.stretchViews(this.mLayoutState.mPosition);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            this.mLayoutState.mOffset = this.mOrientationHelper.mo2508(childAt2);
            int position2 = getPosition(childAt2);
            View findFirstReferenceViewInLine = findFirstReferenceViewInLine(childAt2, this.mFlexLines.get(this.mFlexboxHelper.mIndexToFlexLine[position2]));
            this.mLayoutState.mItemDirection = 1;
            int i7 = this.mFlexboxHelper.mIndexToFlexLine[position2];
            if (i7 == -1) {
                i7 = 0;
            }
            if (i7 > 0) {
                this.mLayoutState.mPosition = position2 - this.mFlexLines.get(i7 - 1).getItemCount();
            } else {
                this.mLayoutState.mPosition = -1;
            }
            this.mLayoutState.mFlexLinePosition = i7 > 0 ? i7 - 1 : 0;
            LayoutState layoutState5 = this.mLayoutState;
            ws1 ws1Var2 = this.mOrientationHelper;
            if (z) {
                layoutState5.mOffset = ws1Var2.mo2515(findFirstReferenceViewInLine);
                this.mLayoutState.mScrollingOffset = this.mOrientationHelper.mo2515(findFirstReferenceViewInLine) - this.mOrientationHelper.mo2513();
                LayoutState layoutState6 = this.mLayoutState;
                layoutState6.mScrollingOffset = layoutState6.mScrollingOffset >= 0 ? this.mLayoutState.mScrollingOffset : 0;
            } else {
                layoutState5.mOffset = ws1Var2.mo2508(findFirstReferenceViewInLine);
                this.mLayoutState.mScrollingOffset = this.mOrientationHelper.mo2504() + (-this.mOrientationHelper.mo2508(findFirstReferenceViewInLine));
            }
        }
        LayoutState layoutState7 = this.mLayoutState;
        layoutState7.mAvailable = i3 - layoutState7.mScrollingOffset;
    }

    private void updateLayoutStateToFillEnd(AnchorInfo anchorInfo, boolean z, boolean z2) {
        LayoutState layoutState;
        int mo2513;
        int i2;
        if (z2) {
            resolveInfiniteAmount();
        } else {
            this.mLayoutState.mInfinite = false;
        }
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            layoutState = this.mLayoutState;
            mo2513 = this.mOrientationHelper.mo2513();
            i2 = anchorInfo.mCoordinate;
        } else {
            layoutState = this.mLayoutState;
            mo2513 = anchorInfo.mCoordinate;
            i2 = getPaddingRight();
        }
        layoutState.mAvailable = mo2513 - i2;
        this.mLayoutState.mPosition = anchorInfo.mPosition;
        this.mLayoutState.mItemDirection = 1;
        this.mLayoutState.mLayoutDirection = 1;
        this.mLayoutState.mOffset = anchorInfo.mCoordinate;
        this.mLayoutState.mScrollingOffset = Integer.MIN_VALUE;
        this.mLayoutState.mFlexLinePosition = anchorInfo.mFlexLinePosition;
        if (!z || this.mFlexLines.size() <= 1 || anchorInfo.mFlexLinePosition < 0 || anchorInfo.mFlexLinePosition >= this.mFlexLines.size() - 1) {
            return;
        }
        FlexLine flexLine = this.mFlexLines.get(anchorInfo.mFlexLinePosition);
        LayoutState.access$1508(this.mLayoutState);
        LayoutState layoutState2 = this.mLayoutState;
        layoutState2.mPosition = flexLine.getItemCount() + layoutState2.mPosition;
    }

    private void updateLayoutStateToFillStart(AnchorInfo anchorInfo, boolean z, boolean z2) {
        LayoutState layoutState;
        int i2;
        if (z2) {
            resolveInfiniteAmount();
        } else {
            this.mLayoutState.mInfinite = false;
        }
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            layoutState = this.mLayoutState;
            i2 = anchorInfo.mCoordinate;
        } else {
            layoutState = this.mLayoutState;
            i2 = this.mParent.getWidth() - anchorInfo.mCoordinate;
        }
        layoutState.mAvailable = i2 - this.mOrientationHelper.mo2504();
        this.mLayoutState.mPosition = anchorInfo.mPosition;
        this.mLayoutState.mItemDirection = 1;
        this.mLayoutState.mLayoutDirection = -1;
        this.mLayoutState.mOffset = anchorInfo.mCoordinate;
        this.mLayoutState.mScrollingOffset = Integer.MIN_VALUE;
        this.mLayoutState.mFlexLinePosition = anchorInfo.mFlexLinePosition;
        if (!z || anchorInfo.mFlexLinePosition <= 0 || this.mFlexLines.size() <= anchorInfo.mFlexLinePosition) {
            return;
        }
        FlexLine flexLine = this.mFlexLines.get(anchorInfo.mFlexLinePosition);
        LayoutState.access$1510(this.mLayoutState);
        this.mLayoutState.mPosition -= flexLine.getItemCount();
    }

    @Override // androidx.recyclerview.widget.r
    public boolean canScrollHorizontally() {
        if (this.mFlexWrap == 0) {
            return isMainAxisDirectionHorizontal();
        }
        if (isMainAxisDirectionHorizontal()) {
            int width = getWidth();
            View view = this.mParent;
            if (width <= (view != null ? view.getWidth() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.r
    public boolean canScrollVertically() {
        if (this.mFlexWrap == 0) {
            return true ^ isMainAxisDirectionHorizontal();
        }
        if (isMainAxisDirectionHorizontal()) {
            return true;
        }
        int height = getHeight();
        View view = this.mParent;
        return height > (view != null ? view.getHeight() : 0);
    }

    @Override // androidx.recyclerview.widget.r
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.r
    public int computeHorizontalScrollExtent(r32 r32Var) {
        return computeScrollExtent(r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public int computeHorizontalScrollOffset(r32 r32Var) {
        return computeScrollOffset(r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public int computeHorizontalScrollRange(r32 r32Var) {
        return computeScrollRange(r32Var);
    }

    @Override // i.q32
    public PointF computeScrollVectorForPosition(int i2) {
        if (getChildCount() == 0) {
            return null;
        }
        int i3 = i2 < getPosition(getChildAt(0)) ? -1 : 1;
        return isMainAxisDirectionHorizontal() ? new PointF(0.0f, i3) : new PointF(i3, 0.0f);
    }

    @Override // androidx.recyclerview.widget.r
    public int computeVerticalScrollExtent(r32 r32Var) {
        return computeScrollExtent(r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public int computeVerticalScrollOffset(r32 r32Var) {
        return computeScrollOffset(r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public int computeVerticalScrollRange(r32 r32Var) {
        return computeScrollRange(r32Var);
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findFirstVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true);
        if (findOneVisibleChild != null) {
            return getPosition(findOneVisibleChild);
        }
        return -1;
    }

    public int findLastVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false);
        if (findOneVisibleChild != null) {
            return getPosition(findOneVisibleChild);
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.r
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.r
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignItems() {
        return this.mAlignItems;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getChildHeightMeasureSpec(int i2, int i3, int i4) {
        return r.getChildMeasureSpec(getHeight(), getHeightMode(), i3, i4, canScrollVertically());
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getChildWidthMeasureSpec(int i2, int i3, int i4) {
        return r.getChildMeasureSpec(getWidth(), getWidthMode(), i3, i4, canScrollHorizontally());
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getDecorationLengthCrossAxis(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (isMainAxisDirectionHorizontal()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return rightDecorationWidth + leftDecorationWidth;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getDecorationLengthMainAxis(View view, int i2, int i3) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (isMainAxisDirectionHorizontal()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return bottomDecorationHeight + topDecorationHeight;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexDirection() {
        return this.mFlexDirection;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public View getFlexItemAt(int i2) {
        View view = this.mViewCache.get(i2);
        return view == null ? this.mRecycler.m2535(i2) : view;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexItemCount() {
        return this.mState.m8759();
    }

    @Override // com.google.android.flexbox.FlexContainer
    public List<FlexLine> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.mFlexLines.size());
        int size = this.mFlexLines.size();
        for (int i2 = 0; i2 < size; i2++) {
            FlexLine flexLine = this.mFlexLines.get(i2);
            if (flexLine.getItemCount() != 0) {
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
        if (this.mFlexLines.size() == 0) {
            return 0;
        }
        int size = this.mFlexLines.size();
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            i2 = Math.max(i2, this.mFlexLines.get(i3).mMainSize);
        }
        return i2;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getMaxLine() {
        return this.mMaxLine;
    }

    public int getPositionToFlexLineIndex(int i2) {
        return this.mFlexboxHelper.mIndexToFlexLine[i2];
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public View getReorderedFlexItemAt(int i2) {
        return getFlexItemAt(i2);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getSumOfCrossSize() {
        int size = this.mFlexLines.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += this.mFlexLines.get(i3).mCrossSize;
        }
        return i2;
    }

    public boolean isLayoutRtl() {
        return this.mIsRtl;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public boolean isMainAxisDirectionHorizontal() {
        int i2 = this.mFlexDirection;
        return i2 == 0 || i2 == 1;
    }

    @Override // androidx.recyclerview.widget.r
    public void onAdapterChanged(m mVar, m mVar2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.r
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.mParent = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.r
    public void onDetachedFromWindow(RecyclerView recyclerView, s sVar) {
        onDetachedFromWindow(recyclerView);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(sVar);
            sVar.m2541();
        }
    }

    @Override // androidx.recyclerview.widget.r
    public void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        super.onItemsAdded(recyclerView, i2, i3);
        updateDirtyPosition(i2);
    }

    @Override // androidx.recyclerview.widget.r
    public void onItemsMoved(RecyclerView recyclerView, int i2, int i3, int i4) {
        super.onItemsMoved(recyclerView, i2, i3, i4);
        updateDirtyPosition(Math.min(i2, i3));
    }

    @Override // androidx.recyclerview.widget.r
    public void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        super.onItemsRemoved(recyclerView, i2, i3);
        updateDirtyPosition(i2);
    }

    @Override // androidx.recyclerview.widget.r
    public void onItemsUpdated(RecyclerView recyclerView, int i2, int i3) {
        super.onItemsUpdated(recyclerView, i2, i3);
        updateDirtyPosition(i2);
    }

    @Override // androidx.recyclerview.widget.r
    public void onItemsUpdated(RecyclerView recyclerView, int i2, int i3, Object obj) {
        super.onItemsUpdated(recyclerView, i2, i3, obj);
        updateDirtyPosition(i2);
    }

    @Override // androidx.recyclerview.widget.r
    public void onLayoutChildren(s sVar, r32 r32Var) {
        int i2;
        int i3;
        this.mRecycler = sVar;
        this.mState = r32Var;
        int m8759 = r32Var.m8759();
        if (m8759 == 0 && r32Var.f12701) {
            return;
        }
        resolveLayoutDirection();
        ensureOrientationHelper();
        ensureLayoutState();
        this.mFlexboxHelper.ensureMeasureSpecCache(m8759);
        this.mFlexboxHelper.ensureMeasuredSizeCache(m8759);
        this.mFlexboxHelper.ensureIndexToFlexLine(m8759);
        this.mLayoutState.mShouldRecycle = false;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.hasValidAnchor(m8759)) {
            this.mPendingScrollPosition = this.mPendingSavedState.mAnchorPosition;
        }
        if (!this.mAnchorInfo.mValid || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            this.mAnchorInfo.reset();
            updateAnchorInfoForLayout(r32Var, this.mAnchorInfo);
            this.mAnchorInfo.mValid = true;
        }
        detachAndScrapAttachedViews(sVar);
        boolean z = this.mAnchorInfo.mLayoutFromEnd;
        AnchorInfo anchorInfo = this.mAnchorInfo;
        if (z) {
            updateLayoutStateToFillStart(anchorInfo, false, true);
        } else {
            updateLayoutStateToFillEnd(anchorInfo, false, true);
        }
        updateFlexLines(m8759);
        boolean z2 = this.mAnchorInfo.mLayoutFromEnd;
        fill(sVar, r32Var, this.mLayoutState);
        LayoutState layoutState = this.mLayoutState;
        if (z2) {
            i3 = layoutState.mOffset;
            updateLayoutStateToFillEnd(this.mAnchorInfo, true, false);
            fill(sVar, r32Var, this.mLayoutState);
            i2 = this.mLayoutState.mOffset;
        } else {
            i2 = layoutState.mOffset;
            updateLayoutStateToFillStart(this.mAnchorInfo, true, false);
            fill(sVar, r32Var, this.mLayoutState);
            i3 = this.mLayoutState.mOffset;
        }
        if (getChildCount() > 0) {
            if (this.mAnchorInfo.mLayoutFromEnd) {
                fixLayoutStartGap(i3 + fixLayoutEndGap(i2, sVar, r32Var, true), sVar, r32Var, false);
            } else {
                fixLayoutEndGap(i2 + fixLayoutStartGap(i3, sVar, r32Var, true), sVar, r32Var, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.r
    public void onLayoutCompleted(r32 r32Var) {
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mDirtyPosition = -1;
        this.mAnchorInfo.reset();
        this.mViewCache.clear();
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void onNewFlexItemAdded(View view, int i2, int i3, FlexLine flexLine) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        calculateItemDecorationsForChild(view, TEMP_RECT);
        if (isMainAxisDirectionHorizontal()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        int i4 = bottomDecorationHeight + topDecorationHeight;
        flexLine.mMainSize += i4;
        flexLine.mDividerLengthInMainSize += i4;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void onNewFlexLineAdded(FlexLine flexLine) {
    }

    @Override // androidx.recyclerview.widget.r
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.mPendingSavedState = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.r
    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) {
            return new SavedState(this.mPendingSavedState);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() <= 0) {
            savedState.invalidateAnchor();
            return savedState;
        }
        View childClosestToStart = getChildClosestToStart();
        savedState.mAnchorPosition = getPosition(childClosestToStart);
        savedState.mAnchorOffset = this.mOrientationHelper.mo2508(childClosestToStart) - this.mOrientationHelper.mo2504();
        return savedState;
    }

    @Override // androidx.recyclerview.widget.r
    public int scrollHorizontallyBy(int i2, s sVar, r32 r32Var) {
        if (!isMainAxisDirectionHorizontal() || (this.mFlexWrap == 0 && isMainAxisDirectionHorizontal())) {
            int handleScrollingMainOrientation = handleScrollingMainOrientation(i2, sVar, r32Var);
            this.mViewCache.clear();
            return handleScrollingMainOrientation;
        }
        int handleScrollingSubOrientation = handleScrollingSubOrientation(i2);
        this.mAnchorInfo.mPerpendicularCoordinate += handleScrollingSubOrientation;
        this.mSubOrientationHelper.mo2506(-handleScrollingSubOrientation);
        return handleScrollingSubOrientation;
    }

    @Override // androidx.recyclerview.widget.r
    public void scrollToPosition(int i2) {
        this.mPendingScrollPosition = i2;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.invalidateAnchor();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.r
    public int scrollVerticallyBy(int i2, s sVar, r32 r32Var) {
        if (isMainAxisDirectionHorizontal() || (this.mFlexWrap == 0 && !isMainAxisDirectionHorizontal())) {
            int handleScrollingMainOrientation = handleScrollingMainOrientation(i2, sVar, r32Var);
            this.mViewCache.clear();
            return handleScrollingMainOrientation;
        }
        int handleScrollingSubOrientation = handleScrollingSubOrientation(i2);
        this.mAnchorInfo.mPerpendicularCoordinate += handleScrollingSubOrientation;
        this.mSubOrientationHelper.mo2506(-handleScrollingSubOrientation);
        return handleScrollingSubOrientation;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setAlignContent(int i2) {
        throw new UnsupportedOperationException("Setting the alignContent in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to use this attribute.");
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setAlignItems(int i2) {
        int i3 = this.mAlignItems;
        if (i3 != i2) {
            if (i3 == 4 || i2 == 4) {
                removeAllViews();
                clearFlexLines();
            }
            this.mAlignItems = i2;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexDirection(int i2) {
        if (this.mFlexDirection != i2) {
            removeAllViews();
            this.mFlexDirection = i2;
            this.mOrientationHelper = null;
            this.mSubOrientationHelper = null;
            clearFlexLines();
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexLines(List<FlexLine> list) {
        this.mFlexLines = list;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexWrap(int i2) {
        if (i2 == 2) {
            jw0.m6358("wrap_reverse is not supported in FlexboxLayoutManager");
            return;
        }
        int i3 = this.mFlexWrap;
        if (i3 != i2) {
            if (i3 == 0 || i2 == 0) {
                removeAllViews();
                clearFlexLines();
            }
            this.mFlexWrap = i2;
            this.mOrientationHelper = null;
            this.mSubOrientationHelper = null;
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

    public void setRecycleChildrenOnDetach(boolean z) {
        this.mRecycleChildrenOnDetach = z;
    }

    @Override // androidx.recyclerview.widget.r
    public void smoothScrollToPosition(RecyclerView recyclerView, r32 r32Var, int i2) {
        h hVar = new h(recyclerView.getContext());
        hVar.setTargetPosition(i2);
        startSmoothScroll(hVar);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void updateViewCache(int i2, View view) {
        this.mViewCache.put(i2, view);
    }
}
