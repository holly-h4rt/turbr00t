package com.google.android.material.listitem;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.flexbox.FlexItem;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class ListItemRevealLayout extends ViewGroup implements RevealableListItem {
    private static final int UNSET = -1;
    private int intrinsicHeight;
    private int intrinsicWidth;
    private int minChildWidth;
    private int[] originalChildHeights;
    private int[] originalChildWidths;
    private int originalHeightMeasureSpec;
    private int originalWidthMeasureSpec;
    private int primaryActionSwipeMode;
    private int revealedWidth;
    private WeakReference<View> siblingSwipeableView;

    public ListItemRevealLayout(Context context) {
        this(context, null);
    }

    public ListItemRevealLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listItemRevealLayoutStyle);
    }

    public ListItemRevealLayout(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, R.style.Widget_Material3_ListItemRevealLayout);
    }

    public ListItemRevealLayout(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i2, i3), attributeSet, i2);
        this.intrinsicWidth = -1;
        this.intrinsicHeight = -1;
        this.revealedWidth = 0;
        this.originalWidthMeasureSpec = -1;
        this.originalHeightMeasureSpec = -1;
        Context context2 = getContext();
        setClipToPadding(false);
        TintTypedArray obtainTintedStyledAttributes = ThemeEnforcement.obtainTintedStyledAttributes(context2, attributeSet, R.styleable.ListItemRevealLayout, i2, i3, new int[0]);
        this.minChildWidth = obtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.ListItemRevealLayout_minChildWidth, getResources().getDimensionPixelSize(R.dimen.m3_list_reveal_min_child_width));
        this.primaryActionSwipeMode = obtainTintedStyledAttributes.getInt(R.styleable.ListItemRevealLayout_primaryActionSwipeMode, 0);
        obtainTintedStyledAttributes.recycle();
    }

    private int calculateFullRevealableWidth() {
        Object parent;
        WeakReference<View> weakReference = this.siblingSwipeableView;
        if (weakReference != null && weakReference.get() != null) {
            parent = this.siblingSwipeableView.get();
        } else {
            if (!(getParent() instanceof View)) {
                return this.intrinsicWidth;
            }
            parent = getParent();
        }
        return ((View) parent).getMeasuredWidth();
    }

    private Integer findFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (getChildAt(i2).getVisibility() != 8) {
                return Integer.valueOf(i2);
            }
        }
        return null;
    }

    private Integer findLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (getChildAt(childCount).getVisibility() != 8) {
                return Integer.valueOf(childCount);
            }
        }
        return null;
    }

    private View findSiblingSwipeableView() {
        if (!(getParent() instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof SwipeableListItem) {
                return childAt;
            }
        }
        return null;
    }

    private void measureByGrowingPrimarySwipeAction(int i2) {
        Integer findFirstVisibleChildIndex = ListItemUtils.isRightAligned(this) == (getLayoutDirection() == 1) ? findFirstVisibleChildIndex() : findLastVisibleChildIndex();
        if (findFirstVisibleChildIndex != null) {
            int paddingEnd = getPaddingEnd() + getPaddingStart();
            int i3 = this.revealedWidth;
            int i4 = this.intrinsicWidth;
            float max = Math.max(0.0f, Math.min(1.0f, (i3 - i4) / (i2 - i4)));
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getVisibility() != 8 && i5 != findFirstVisibleChildIndex.intValue()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(AnimationUtils.lerp(Math.max(this.originalChildWidths[i5], this.minChildWidth), this.minChildWidth, max), 1073741824), View.MeasureSpec.makeMeasureSpec(this.originalChildHeights[i5], 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                    int i6 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + this.minChildWidth + paddingEnd;
                    if (childAt instanceof MaterialButton) {
                        MaterialButton materialButton = (MaterialButton) childAt;
                        if (materialButton.getIcon() != null) {
                            materialButton.getIcon().setAlpha(AnimationUtils.lerp(255, 0, max));
                        }
                    }
                    paddingEnd = i6;
                }
            }
            View childAt2 = getChildAt(findFirstVisibleChildIndex.intValue());
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) childAt2.getLayoutParams();
            childAt2.measure(View.MeasureSpec.makeMeasureSpec(AnimationUtils.lerp(this.originalChildWidths[findFirstVisibleChildIndex.intValue()], ((i2 - paddingEnd) - marginLayoutParams2.rightMargin) - marginLayoutParams2.leftMargin, max) + Math.max(this.revealedWidth - i2, 0), 1073741824), View.MeasureSpec.makeMeasureSpec(this.originalChildHeights[findFirstVisibleChildIndex.intValue()], 1073741824));
            if (childAt2 instanceof MaterialButton) {
                MaterialButton materialButton2 = (MaterialButton) childAt2;
                if (materialButton2.getIcon() != null) {
                    materialButton2.getIcon().setAlpha(255);
                }
            }
        }
        setMeasuredDimension(this.revealedWidth, this.intrinsicHeight);
    }

    private void measureByPreservingSwipeActionRatios(int i2) {
        float f = this.intrinsicWidth;
        int lerp = (int) AnimationUtils.lerp(0.0f, 255.0f, f / 4.0f, f / 2.0f, this.revealedWidth);
        float f2 = this.revealedWidth / this.intrinsicWidth;
        int paddingLeft = (int) (getPaddingLeft() * f2);
        int paddingRight = (int) (getPaddingRight() * f2);
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                int max = Math.max(this.minChildWidth, (int) (this.originalChildWidths[i4] * f2));
                childAt.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), View.MeasureSpec.makeMeasureSpec(this.originalChildHeights[i4], 1073741824));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int i5 = max + ((int) (marginLayoutParams.leftMargin * f2)) + ((int) (marginLayoutParams.rightMargin * f2)) + i3;
                if (childAt instanceof MaterialButton) {
                    MaterialButton materialButton = (MaterialButton) childAt;
                    if (materialButton.getIcon() != null) {
                        materialButton.getIcon().setAlpha(lerp);
                    }
                }
                i3 = i5;
            }
        }
        setMeasuredDimension(Math.max(this.revealedWidth, i3 + paddingLeft + paddingRight), this.intrinsicHeight);
    }

    private void saveOriginalChildSizes(int i2) {
        this.originalChildWidths = new int[i2];
        this.originalChildHeights = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                this.originalChildWidths[i3] = childAt.getMeasuredWidth();
                this.originalChildHeights[i3] = childAt.getMeasuredHeight();
                if (((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).height == -1) {
                    this.originalChildHeights[i3] = this.intrinsicHeight;
                }
            }
        }
    }

    private boolean shouldRemeasureIntrinsicSizes(int i2, int i3, int i4) {
        int mode;
        if (i4 != -1) {
            return (i2 == i3 || (mode = View.MeasureSpec.getMode(i3)) == 0 || (mode == 1073741824 && View.MeasureSpec.getSize(i3) == i4)) ? false : true;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    @Override // com.google.android.material.listitem.RevealableListItem
    public int getIntrinsicWidth() {
        int i2 = this.intrinsicWidth;
        if (i2 == -1) {
            return 0;
        }
        return i2;
    }

    public int getMinChildWidth() {
        return this.minChildWidth;
    }

    @Override // com.google.android.material.listitem.RevealableListItem
    public int getPrimaryActionSwipeMode() {
        return this.primaryActionSwipeMode;
    }

    public void measureIntrinsicSize(int i2, int i3) {
        ListItemRevealLayout listItemRevealLayout;
        int i4;
        int i5;
        int childCount = getChildCount();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt.getVisibility() == 8) {
                listItemRevealLayout = this;
                i4 = i2;
                i5 = i3;
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                listItemRevealLayout = this;
                i4 = i2;
                i5 = i3;
                listItemRevealLayout.measureChildWithMargins(childAt, i4, i7, i5, 0);
                i7 += childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                i8 = Math.max(i8, childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                i9 = View.combineMeasuredStates(i9, childAt.getMeasuredState());
            }
            i6++;
            this = listItemRevealLayout;
            i2 = i4;
            i3 = i5;
        }
        ListItemRevealLayout listItemRevealLayout2 = this;
        int i10 = i2;
        int i11 = i3;
        int max = Math.max(listItemRevealLayout2.getPaddingRight() + listItemRevealLayout2.getPaddingLeft() + i7, listItemRevealLayout2.getSuggestedMinimumWidth());
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(listItemRevealLayout2.getPaddingBottom() + listItemRevealLayout2.getPaddingTop() + i8, listItemRevealLayout2.getSuggestedMinimumHeight()), i11, 0) & FlexItem.MAX_SIZE;
        listItemRevealLayout2.intrinsicWidth = View.resolveSizeAndState(max, i10, 0);
        listItemRevealLayout2.intrinsicHeight = View.resolveSizeAndState(resolveSizeAndState, i11, i9 << 16);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        int i7 = this.revealedWidth;
        int i8 = this.intrinsicWidth;
        float f = i7 >= i8 ? 1.0f : i7 / i8;
        int paddingLeft = (int) (getPaddingLeft() * f);
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        int i9 = 1;
        if (getLayoutDirection() == 1) {
            i6 = childCount - 1;
            i9 = -1;
        } else {
            i6 = 0;
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt((i9 * i10) + i6);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i11 = marginLayoutParams.topMargin + paddingTop;
                int i12 = (int) (marginLayoutParams.leftMargin * f);
                int i13 = paddingLeft + i12;
                childAt.layout(i13, i11, i13 + measuredWidth, measuredHeight + i11);
                paddingLeft = i12 + measuredWidth + ((int) (marginLayoutParams.rightMargin * f)) + paddingLeft;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int childCount = getChildCount();
        if (shouldRemeasureIntrinsicSizes(this.originalHeightMeasureSpec, i3, this.intrinsicHeight) || shouldRemeasureIntrinsicSizes(this.originalWidthMeasureSpec, i2, this.intrinsicWidth)) {
            this.originalHeightMeasureSpec = i3;
            this.originalWidthMeasureSpec = i2;
            measureIntrinsicSize(i2, i3);
            saveOriginalChildSizes(childCount);
        }
        WeakReference<View> weakReference = this.siblingSwipeableView;
        if (weakReference == null || weakReference.get() == null) {
            this.siblingSwipeableView = new WeakReference<>(findSiblingSwipeableView());
        }
        int swipeMaxOvershoot = this.siblingSwipeableView.get() != null ? ((SwipeableListItem) this.siblingSwipeableView.get()).getSwipeMaxOvershoot() : 0;
        int calculateFullRevealableWidth = calculateFullRevealableWidth();
        setVisibility(this.revealedWidth == 0 ? 4 : 0);
        int i4 = this.revealedWidth;
        if (i4 == 0) {
            setMeasuredDimension(0, this.intrinsicHeight);
            return;
        }
        if (childCount == 0) {
            setMeasuredDimension(i4, this.intrinsicHeight);
            return;
        }
        if (this.primaryActionSwipeMode != 0) {
            int i5 = this.intrinsicWidth;
            if (i4 > swipeMaxOvershoot + i5 && calculateFullRevealableWidth > i5) {
                measureByGrowingPrimarySwipeAction(calculateFullRevealableWidth);
                return;
            }
        }
        measureByPreservingSwipeActionRatios(childCount);
    }

    public void resetIntrinsicWidth() {
        this.intrinsicWidth = -1;
        requestLayout();
    }

    public void setMinChildWidth(int i2) {
        if (this.minChildWidth != i2) {
            this.minChildWidth = i2;
            requestLayout();
        }
    }

    @Override // com.google.android.material.listitem.RevealableListItem
    public void setPrimaryActionSwipeMode(int i2) {
        this.primaryActionSwipeMode = i2;
    }

    @Override // com.google.android.material.listitem.RevealableListItem
    public void setRevealedWidth(int i2) {
        int max = Math.max(0, i2);
        if (this.revealedWidth != max) {
            this.revealedWidth = max;
            requestLayout();
        }
    }
}
