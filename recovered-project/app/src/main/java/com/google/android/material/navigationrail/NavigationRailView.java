package com.google.android.material.navigationrail;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.transition.ChangeBounds;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import androidx.transition.Visibility;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.BaselineLayout;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.navigation.NavigationBarDividerView;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.resources.MaterialResources;
import i.ac3;
import i.j21;
import i.ys2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class NavigationRailView extends NavigationBarView {
    static final int COLLAPSED_MAX_ITEM_COUNT = 7;
    private static final TimeInterpolator CUBIC_BEZIER_INTERPOLATOR = new PathInterpolator(0.38f, 1.21f, 0.22f, 1.0f);
    private static final int DEFAULT_HEADER_GRAVITY = 49;
    static final int DEFAULT_MENU_GRAVITY = 49;
    private static final int EXPAND_DURATION = 500;
    private static final int FADE_DURATION = 100;
    static final int NO_ITEM_MINIMUM_HEIGHT = -1;
    private int collapsedIconGravity;
    private int collapsedItemGravity;
    private int collapsedItemMinHeight;
    private int collapsedItemSpacing;
    private NavigationRailFrameLayout contentContainer;
    private final int contentMarginTop;
    private boolean expanded;
    private int expandedIconGravity;
    private int expandedItemGravity;
    private int expandedItemMinHeight;
    private int expandedItemSpacing;
    private final int headerMarginBottom;
    private View headerView;
    private final int maxExpandedWidth;
    private final int minExpandedWidth;
    private Boolean paddingBottomSystemWindowInsets;
    private Boolean paddingStartSystemWindowInsets;
    private Boolean paddingTopSystemWindowInsets;
    private final boolean scrollingEnabled;
    private boolean submenuDividersEnabled;

    public NavigationRailView(Context context) {
        this(context, null);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.navigationRailStyle);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, R.style.Widget_MaterialComponents_NavigationRailView);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.paddingTopSystemWindowInsets = null;
        this.paddingBottomSystemWindowInsets = null;
        this.paddingStartSystemWindowInsets = null;
        this.expanded = false;
        this.collapsedItemMinHeight = -1;
        this.collapsedIconGravity = 0;
        this.collapsedItemGravity = 49;
        Context context2 = getContext();
        this.expandedItemSpacing = getContext().getResources().getDimensionPixelSize(R.dimen.m3_navigation_rail_expanded_item_spacing);
        this.expandedItemGravity = NavigationBarView.ITEM_GRAVITY_START_CENTER;
        this.expandedIconGravity = 1;
        TintTypedArray obtainTintedStyledAttributes = ThemeEnforcement.obtainTintedStyledAttributes(context2, attributeSet, R.styleable.NavigationRailView, i2, i3, new int[0]);
        int i4 = R.styleable.NavigationRailView_contentMarginTop;
        Resources resources = getResources();
        int i5 = R.dimen.mtrl_navigation_rail_margin;
        this.contentMarginTop = obtainTintedStyledAttributes.getDimensionPixelSize(i4, resources.getDimensionPixelSize(i5));
        this.headerMarginBottom = obtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationRailView_headerMarginBottom, getResources().getDimensionPixelSize(i5));
        this.scrollingEnabled = obtainTintedStyledAttributes.getBoolean(R.styleable.NavigationRailView_scrollingEnabled, false);
        setSubmenuDividersEnabled(obtainTintedStyledAttributes.getBoolean(R.styleable.NavigationRailView_submenuDividersEnabled, false));
        addContentContainer();
        int resourceId = obtainTintedStyledAttributes.getResourceId(R.styleable.NavigationRailView_headerLayout, 0);
        if (resourceId != 0) {
            addHeaderView(resourceId);
        }
        setMenuGravity(obtainTintedStyledAttributes.getInt(R.styleable.NavigationRailView_menuGravity, 49));
        int i6 = R.styleable.NavigationRailView_itemMinHeight;
        int dimensionPixelSize = obtainTintedStyledAttributes.getDimensionPixelSize(i6, -1);
        int dimensionPixelSize2 = obtainTintedStyledAttributes.getDimensionPixelSize(i6, -1);
        int i7 = R.styleable.NavigationRailView_collapsedItemMinHeight;
        dimensionPixelSize = obtainTintedStyledAttributes.hasValue(i7) ? obtainTintedStyledAttributes.getDimensionPixelSize(i7, -1) : dimensionPixelSize;
        int i8 = R.styleable.NavigationRailView_expandedItemMinHeight;
        dimensionPixelSize2 = obtainTintedStyledAttributes.hasValue(i8) ? obtainTintedStyledAttributes.getDimensionPixelSize(i8, -1) : dimensionPixelSize2;
        setCollapsedItemMinimumHeight(dimensionPixelSize);
        setExpandedItemMinimumHeight(dimensionPixelSize2);
        this.minExpandedWidth = obtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationRailView_expandedMinWidth, context2.getResources().getDimensionPixelSize(R.dimen.m3_navigation_rail_min_expanded_width));
        this.maxExpandedWidth = obtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationRailView_expandedMaxWidth, context2.getResources().getDimensionPixelSize(R.dimen.m3_navigation_rail_max_expanded_width));
        int i9 = R.styleable.NavigationRailView_paddingTopSystemWindowInsets;
        if (obtainTintedStyledAttributes.hasValue(i9)) {
            this.paddingTopSystemWindowInsets = Boolean.valueOf(obtainTintedStyledAttributes.getBoolean(i9, false));
        }
        int i10 = R.styleable.NavigationRailView_paddingBottomSystemWindowInsets;
        if (obtainTintedStyledAttributes.hasValue(i10)) {
            this.paddingBottomSystemWindowInsets = Boolean.valueOf(obtainTintedStyledAttributes.getBoolean(i10, false));
        }
        int i11 = R.styleable.NavigationRailView_paddingStartSystemWindowInsets;
        if (obtainTintedStyledAttributes.hasValue(i11)) {
            this.paddingStartSystemWindowInsets = Boolean.valueOf(obtainTintedStyledAttributes.getBoolean(i11, false));
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.m3_navigation_rail_item_padding_top_with_large_font);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.m3_navigation_rail_item_padding_bottom_with_large_font);
        float lerp = AnimationUtils.lerp(0.0f, 1.0f, 0.3f, 1.0f, MaterialResources.getFontScale(context2) - 1.0f);
        float lerp2 = AnimationUtils.lerp(getItemPaddingTop(), dimensionPixelOffset, lerp);
        float lerp3 = AnimationUtils.lerp(getItemPaddingBottom(), dimensionPixelOffset2, lerp);
        setItemPaddingTop(Math.round(lerp2));
        setItemPaddingBottom(Math.round(lerp3));
        setCollapsedItemSpacing(obtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationRailView_itemSpacing, 0));
        setExpanded(obtainTintedStyledAttributes.getBoolean(R.styleable.NavigationRailView_expanded, false));
        obtainTintedStyledAttributes.recycle();
        applyWindowInsets();
    }

    private void addContentContainer() {
        View view;
        View view2 = (View) getMenuView();
        NavigationRailFrameLayout navigationRailFrameLayout = new NavigationRailFrameLayout(getContext());
        this.contentContainer = navigationRailFrameLayout;
        navigationRailFrameLayout.setPaddingTop(this.contentMarginTop);
        this.contentContainer.setScrollingEnabled(this.scrollingEnabled);
        this.contentContainer.setClipChildren(false);
        this.contentContainer.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        view2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.contentContainer.addView(view2);
        if (this.scrollingEnabled) {
            ScrollView scrollView = new ScrollView(getContext());
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.addView(this.contentContainer);
            scrollView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            view = scrollView;
        } else {
            view = this.contentContainer;
        }
        addView(view);
    }

    private void applyWindowInsets() {
        ViewUtils.doOnApplyWindowInsets(this, new ViewUtils.OnApplyWindowInsetsListener() { // from class: com.google.android.material.navigationrail.NavigationRailView.1
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            public ac3 onApplyWindowInsets(View view, ac3 ac3Var, ViewUtils.RelativePadding relativePadding) {
                int i2;
                int i3;
                int i4;
                j21 mo8815 = ac3Var.f2670.mo8815(519);
                j21 mo88152 = ac3Var.f2670.mo8815(128);
                NavigationRailView navigationRailView = NavigationRailView.this;
                if (navigationRailView.shouldApplyWindowInsetPadding(navigationRailView.paddingTopSystemWindowInsets)) {
                    relativePadding.top += mo8815.f7523;
                }
                NavigationRailView navigationRailView2 = NavigationRailView.this;
                if (navigationRailView2.shouldApplyWindowInsetPadding(navigationRailView2.paddingBottomSystemWindowInsets)) {
                    relativePadding.bottom += mo8815.f7522;
                }
                NavigationRailView navigationRailView3 = NavigationRailView.this;
                if (navigationRailView3.shouldApplyWindowInsetPadding(navigationRailView3.paddingStartSystemWindowInsets)) {
                    if (ViewUtils.isLayoutRtl(view)) {
                        i2 = relativePadding.start;
                        i3 = mo8815.f7525;
                        i4 = mo88152.f7525;
                    } else {
                        i2 = relativePadding.start;
                        i3 = mo8815.f7524;
                        i4 = mo88152.f7524;
                    }
                    relativePadding.start = Math.max(i3, i4) + i2;
                }
                relativePadding.applyToView(view);
                return ac3Var;
            }
        });
    }

    private int getMaxChildWidth() {
        int childCount = getNavigationRailMenuView().getChildCount();
        int i2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getNavigationRailMenuView().getChildAt(i3);
            if (childAt.getVisibility() != 8 && !(childAt instanceof NavigationBarDividerView)) {
                i2 = Math.max(i2, childAt.getMeasuredWidth());
            }
        }
        return i2;
    }

    private NavigationRailMenuView getNavigationRailMenuView() {
        return (NavigationRailMenuView) getMenuView();
    }

    private int makeExpandedWidthMeasureSpec(int i2, int i3) {
        int min = Math.min(this.minExpandedWidth, View.MeasureSpec.getSize(i2));
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            return i2;
        }
        int max = Math.max(i3, min);
        View view = this.headerView;
        if (view != null) {
            max = Math.max(max, view.getMeasuredWidth());
        }
        return View.MeasureSpec.makeMeasureSpec(Math.max(getSuggestedMinimumWidth(), Math.min(max, this.maxExpandedWidth)), 1073741824);
    }

    private int makeMinWidthSpec(int i2) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i2) == 1073741824 || suggestedMinimumWidth <= 0) {
            return i2;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i2), getPaddingRight() + getPaddingLeft() + suggestedMinimumWidth), 1073741824);
    }

    private void setExpanded(boolean z) {
        if (this.expanded != z) {
            startTransitionAnimation();
            this.expanded = z;
            int i2 = this.collapsedIconGravity;
            int i3 = this.collapsedItemSpacing;
            int i4 = this.collapsedItemMinHeight;
            int i5 = this.collapsedItemGravity;
            if (z) {
                i2 = this.expandedIconGravity;
                i3 = this.expandedItemSpacing;
                i4 = this.expandedItemMinHeight;
                i5 = this.expandedItemGravity;
            }
            getNavigationRailMenuView().setItemGravity(i5);
            super.setItemIconGravity(i2);
            getNavigationRailMenuView().setItemSpacing(i3);
            getNavigationRailMenuView().setItemMinimumHeight(i4);
            getNavigationRailMenuView().setExpanded(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldApplyWindowInsetPadding(Boolean bool) {
        return bool != null ? bool.booleanValue() : getFitsSystemWindows();
    }

    private void startTransitionAnimation() {
        BaselineLayout expandedLabelGroup;
        if (isLaidOut()) {
            Transition interpolator = new ChangeBounds().setDuration(500L).setInterpolator(CUBIC_BEZIER_INTERPOLATOR);
            Transition duration = new Visibility().setDuration(100L);
            Transition duration2 = new Visibility().setDuration(100L);
            LabelMoveTransition labelMoveTransition = new LabelMoveTransition();
            Transition duration3 = new Visibility().setDuration(100L);
            int childCount = getNavigationRailMenuView().getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getNavigationRailMenuView().getChildAt(i2);
                if (childAt instanceof NavigationBarItemView) {
                    NavigationBarItemView navigationBarItemView = (NavigationBarItemView) childAt;
                    interpolator.excludeTarget((View) navigationBarItemView.getLabelGroup(), true);
                    interpolator.excludeTarget((View) navigationBarItemView.getExpandedLabelGroup(), true);
                    if (this.expanded) {
                        duration2.addTarget(navigationBarItemView.getExpandedLabelGroup());
                        expandedLabelGroup = navigationBarItemView.getLabelGroup();
                    } else {
                        duration2.addTarget(navigationBarItemView.getLabelGroup());
                        expandedLabelGroup = navigationBarItemView.getExpandedLabelGroup();
                    }
                    duration.addTarget(expandedLabelGroup);
                    labelMoveTransition.addTarget(navigationBarItemView.getExpandedLabelGroup());
                }
                duration3.addTarget(childAt);
            }
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.m2585(0);
            transitionSet.m2583(interpolator);
            transitionSet.m2583(duration);
            transitionSet.m2583(labelMoveTransition);
            if (!this.expanded) {
                transitionSet.m2583(duration3);
            }
            TransitionSet transitionSet2 = new TransitionSet();
            transitionSet2.m2585(0);
            transitionSet2.m2583(duration2);
            if (this.expanded) {
                transitionSet2.m2583(duration3);
            }
            TransitionSet transitionSet3 = new TransitionSet();
            transitionSet3.m2585(1);
            transitionSet3.m2583(transitionSet2);
            transitionSet3.m2583(transitionSet);
            ys2.m10219((ViewGroup) getParent(), transitionSet3);
        }
    }

    public void addHeaderView(int i2) {
        addHeaderView(LayoutInflater.from(getContext()).inflate(i2, (ViewGroup) this, false));
    }

    public void addHeaderView(View view) {
        removeHeaderView();
        this.headerView = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.bottomMargin = this.headerMarginBottom;
        this.contentContainer.addView(view, 0, layoutParams);
    }

    public void collapse() {
        if (this.expanded) {
            setExpanded(false);
            announceForAccessibility(getResources().getString(R.string.nav_rail_collapsed_a11y_label));
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public NavigationRailMenuView createNavigationBarMenuView(Context context) {
        return new NavigationRailMenuView(context);
    }

    public void expand() {
        if (this.expanded) {
            return;
        }
        setExpanded(true);
        announceForAccessibility(getResources().getString(R.string.nav_rail_expanded_a11y_label));
    }

    public int getCollapsedItemMinimumHeight() {
        return this.collapsedItemMinHeight;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getCollapsedMaxItemCount() {
        return 7;
    }

    public int getExpandedItemMinimumHeight() {
        return this.expandedItemMinHeight;
    }

    public View getHeaderView() {
        return this.headerView;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getItemGravity() {
        return getNavigationRailMenuView().getItemGravity();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getItemIconGravity() {
        return getNavigationRailMenuView().getItemIconGravity();
    }

    public int getItemMinimumHeight() {
        return getNavigationRailMenuView().getItemMinimumHeight();
    }

    public int getItemSpacing() {
        return getNavigationRailMenuView().getItemSpacing();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return Integer.MAX_VALUE;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    public boolean getSubmenuDividersEnabled() {
        return this.submenuDividersEnabled;
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public boolean isSubMenuSupported() {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        int makeMinWidthSpec = makeMinWidthSpec(i2);
        if (this.expanded) {
            measureChild(getNavigationRailMenuView(), i2, i3);
            View view = this.headerView;
            if (view != null) {
                measureChild(view, i2, i3);
            }
            makeMinWidthSpec = makeExpandedWidthMeasureSpec(i2, getMaxChildWidth());
            if (getItemActiveIndicatorExpandedWidth() == -1) {
                getNavigationRailMenuView().updateActiveIndicator(View.MeasureSpec.getSize(makeMinWidthSpec));
            }
        }
        super.onMeasure(makeMinWidthSpec, i3);
        if (this.contentContainer.getMeasuredHeight() < getMeasuredHeight()) {
            measureChild(this.contentContainer, makeMinWidthSpec, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void removeHeaderView() {
        View view = this.headerView;
        if (view != null) {
            this.contentContainer.removeView(view);
            this.headerView = null;
        }
    }

    public void setCollapsedItemMinimumHeight(int i2) {
        this.collapsedItemMinHeight = i2;
        if (this.expanded) {
            return;
        }
        ((NavigationRailMenuView) getMenuView()).setItemMinimumHeight(i2);
    }

    public void setCollapsedItemSpacing(int i2) {
        this.collapsedItemSpacing = i2;
        if (this.expanded) {
            return;
        }
        getNavigationRailMenuView().setItemSpacing(i2);
    }

    public void setExpandedItemMinimumHeight(int i2) {
        this.expandedItemMinHeight = i2;
        if (this.expanded) {
            ((NavigationRailMenuView) getMenuView()).setItemMinimumHeight(i2);
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void setItemGravity(int i2) {
        this.collapsedItemGravity = i2;
        this.expandedItemGravity = i2;
        super.setItemGravity(i2);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void setItemIconGravity(int i2) {
        this.collapsedIconGravity = i2;
        this.expandedIconGravity = i2;
        super.setItemIconGravity(i2);
    }

    public void setItemMinimumHeight(int i2) {
        this.collapsedItemMinHeight = i2;
        this.expandedItemMinHeight = i2;
        ((NavigationRailMenuView) getMenuView()).setItemMinimumHeight(i2);
    }

    public void setItemSpacing(int i2) {
        this.collapsedItemSpacing = i2;
        this.expandedItemSpacing = i2;
        getNavigationRailMenuView().setItemSpacing(i2);
    }

    public void setMenuGravity(int i2) {
        getNavigationRailMenuView().setMenuGravity(i2);
    }

    public void setSubmenuDividersEnabled(boolean z) {
        if (this.submenuDividersEnabled != z) {
            this.submenuDividersEnabled = z;
            getNavigationRailMenuView().setSubmenuDividersEnabled(z);
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public boolean shouldAddMenuView() {
        return true;
    }
}
