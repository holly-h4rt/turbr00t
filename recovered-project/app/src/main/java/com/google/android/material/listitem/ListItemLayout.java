package com.google.android.material.listitem;

import android.R;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.listitem.ListItemLayout;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import i.a1;
import i.f1;
import i.f30;
import i.jk;
import i.jw0;
import i.k63;
import i.l63;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class ListItemLayout extends FrameLayout {
    private static final int DEFAULT_SIGNIFICANT_VEL_THRESHOLD = 500;
    public static final int POSITION_FIRST = 0;
    public static final int POSITION_LAST = 2;
    public static final int POSITION_MIDDLE = 1;
    public static final int POSITION_SINGLE = 3;
    private static final int SETTLING_DURATION = 350;
    private RevealableListItem activeSwipeToRevealLayout;
    private View contentView;
    private GestureDetector gestureDetector;
    private int lastStableSwipeState;
    private boolean originalClipToPadding;
    private int originalContentViewLeft;
    private int[] positionState;
    private int revealViewOffset;
    private final StateSettlingTracker stateSettlingTracker;
    private View.AccessibilityDelegate swipeAccessibilityDelegate;
    private int swipeState;
    private View swipeToRevealLayoutLeft;
    private View swipeToRevealLayoutRight;
    private l63 viewDragHelper;
    private static final int[] FIRST_STATE_SET = {R.attr.state_first};
    private static final int[] MIDDLE_STATE_SET = {R.attr.state_middle};
    private static final int[] LAST_STATE_SET = {R.attr.state_last};
    private static final int[] SINGLE_STATE_SET = {R.attr.state_single};
    private static final TimeInterpolator CUBIC_BEZIER_INTERPOLATOR = new PathInterpolator(0.42f, 1.67f, 0.21f, 0.9f);

    /* compiled from: RBMods */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Position {
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public class StateSettlingTracker {
        private final Runnable continueSettlingRunnable;
        private boolean isContinueSettlingRunnablePosted;
        private int targetRevealGravity;
        private int targetSwipeState;

        private StateSettlingTracker() {
            this.continueSettlingRunnable = new Runnable() { // from class: com.google.android.material.listitem.a
                @Override // java.lang.Runnable
                public final void run() {
                    ListItemLayout.StateSettlingTracker.this.lambda$new$0();
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void continueSettlingToState(int i2, int i3) {
            this.targetSwipeState = i2;
            this.targetRevealGravity = i3;
            if (this.isContinueSettlingRunnablePosted) {
                return;
            }
            ListItemLayout.this.post(this.continueSettlingRunnable);
            this.isContinueSettlingRunnablePosted = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0() {
            this.isContinueSettlingRunnablePosted = false;
            if (ListItemLayout.this.viewDragHelper != null && ListItemLayout.this.viewDragHelper.m6700()) {
                continueSettlingToState(this.targetSwipeState, this.targetRevealGravity);
            } else if (ListItemLayout.this.swipeState == 2) {
                ListItemLayout.this.setSwipeStateInternal(this.targetSwipeState, this.targetRevealGravity);
            }
        }
    }

    public ListItemLayout(Context context) {
        this(context, null);
    }

    public ListItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.R.attr.listItemLayoutStyle);
    }

    public ListItemLayout(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, com.google.android.material.R.style.Widget_Material3_ListItemLayout);
    }

    public ListItemLayout(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i2, i3), attributeSet, i2);
        this.swipeState = 3;
        this.lastStableSwipeState = 3;
        this.stateSettlingTracker = new StateSettlingTracker();
        getContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T extends View & RevealableListItem> T castToView(RevealableListItem revealableListItem) {
        return (T) ((View) revealableListItem);
    }

    private GestureDetector createGestureDetector() {
        return new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.google.android.material.listitem.ListItemLayout.2
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (ListItemLayout.this.getParent() == null) {
                    return false;
                }
                ListItemLayout.this.getParent().requestDisallowInterceptTouchEvent(true);
                return false;
            }
        });
    }

    private View.AccessibilityDelegate createSwipeAccessibilityDelegate() {
        return new View.AccessibilityDelegate() { // from class: com.google.android.material.listitem.ListItemLayout.3
            private void addSwipeAccessibilityActions(View view, f1 f1Var) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (shouldAddAccessibilityAction(childAt)) {
                            f1Var.m5242(new a1(getAccessibilityActionId(childAt), childAt.getContentDescription()));
                        }
                    }
                }
            }

            private int getAccessibilityActionId(View view) {
                return view.getId();
            }

            private boolean performRevealViewAction(View view, int i2) {
                if (!(view instanceof ViewGroup)) {
                    return false;
                }
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    if (getAccessibilityActionId(childAt) == i2) {
                        return childAt.performClick();
                    }
                }
                return false;
            }

            private boolean shouldAddAccessibilityAction(View view) {
                return view.isClickable() && view.getContentDescription() != null && view.isEnabled() && view.getVisibility() == 0;
            }

            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                f1 f1Var = new f1(accessibilityNodeInfo);
                addSwipeAccessibilityActions(ListItemLayout.this.swipeToRevealLayoutLeft, f1Var);
                addSwipeAccessibilityActions(ListItemLayout.this.swipeToRevealLayoutRight, f1Var);
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
                if (performRevealViewAction(ListItemLayout.this.swipeToRevealLayoutLeft, i2) || performRevealViewAction(ListItemLayout.this.swipeToRevealLayoutRight, i2)) {
                    return true;
                }
                return super.performAccessibilityAction(view, i2, bundle);
            }
        };
    }

    private l63 createViewDragHelper() {
        return new l63(getContext(), this, new k63() { // from class: com.google.android.material.listitem.ListItemLayout.1
            /* JADX WARN: Multi-variable type inference failed */
            private int calculateMaxSwipeDistance(RevealableListItem revealableListItem) {
                int marginStart;
                int marginEnd;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((View) revealableListItem).getLayoutParams();
                if (revealableListItem.getPrimaryActionSwipeMode() != 0) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ListItemLayout.this.contentView.getLayoutParams();
                    marginStart = ListItemUtils.isRightAligned((View) revealableListItem) ? marginLayoutParams2.leftMargin : marginLayoutParams2.rightMargin;
                    marginEnd = ListItemLayout.this.contentView.getMeasuredWidth();
                } else {
                    marginStart = marginLayoutParams.getMarginStart() + revealableListItem.getIntrinsicWidth();
                    marginEnd = marginLayoutParams.getMarginEnd();
                }
                return marginEnd + marginStart;
            }

            private int calculateTargetSwipeState(int i2, RevealableListItem revealableListItem, float f, int i3) {
                if (!ListItemLayout.this.swipeToRevealLayoutExistsForGravity(i2)) {
                    return 3;
                }
                if (i2 != 3) {
                    f = -f;
                }
                return calculateTargetSwipeStateForRevealLayout(i3, f, revealableListItem, ListItemLayout.this.getSwipeRevealViewRevealedOffset(i2), ListItemLayout.this.getSwipeToActionOffset(i2));
            }

            private int calculateTargetSwipeStateForRevealLayout(int i2, float f, RevealableListItem revealableListItem, int i3, int i4) {
                boolean z = revealableListItem.getPrimaryActionSwipeMode() != 0;
                boolean z2 = revealableListItem.getPrimaryActionSwipeMode() == 2;
                if (f <= 500.0f) {
                    if (f >= -500.0f) {
                        if (z) {
                            if (Math.abs(i2 - i4) >= Math.abs(i2 - i3)) {
                                if (z2) {
                                    i3 = i4;
                                }
                            }
                        }
                        if (Math.abs(i2 - i3) < Math.abs(i2 - ListItemLayout.this.getSwipeViewClosedOffset())) {
                            if (!z || !z2) {
                                return 4;
                            }
                        }
                    } else if (!z2 && ListItemLayout.this.lastStableSwipeState == 5) {
                        return 4;
                    }
                    return 3;
                }
                if (!z) {
                    return 4;
                }
                if (ListItemLayout.this.lastStableSwipeState == 3 && !z2) {
                    return 4;
                }
                return 5;
            }

            @Override // i.k63
            public int clampViewPositionHorizontal(View view, int i2, int i3) {
                if (!(ListItemLayout.this.contentView instanceof SwipeableListItem) || !ListItemLayout.this.swipeToRevealLayoutExists()) {
                    return 0;
                }
                SwipeableListItem swipeableListItem = (SwipeableListItem) ListItemLayout.this.contentView;
                int i4 = ListItemLayout.this.originalContentViewLeft;
                int i5 = ListItemLayout.this.originalContentViewLeft;
                if (ListItemLayout.this.swipeToRevealLayoutRight instanceof RevealableListItem) {
                    i4 = ListItemLayout.this.originalContentViewLeft - (swipeableListItem.getSwipeMaxOvershoot() + calculateMaxSwipeDistance((RevealableListItem) ListItemLayout.this.swipeToRevealLayoutRight));
                }
                if (ListItemLayout.this.swipeToRevealLayoutLeft instanceof RevealableListItem) {
                    int calculateMaxSwipeDistance = calculateMaxSwipeDistance((RevealableListItem) ListItemLayout.this.swipeToRevealLayoutLeft);
                    i5 = swipeableListItem.getSwipeMaxOvershoot() + calculateMaxSwipeDistance + ListItemLayout.this.originalContentViewLeft;
                }
                return Math.max(i4, Math.min(i2, i5));
            }

            @Override // i.k63
            public int getViewHorizontalDragRange(View view) {
                if (!(ListItemLayout.this.contentView instanceof SwipeableListItem)) {
                    return 0;
                }
                SwipeableListItem swipeableListItem = (SwipeableListItem) ListItemLayout.this.contentView;
                int intrinsicWidth = ListItemLayout.this.swipeToRevealLayoutLeft instanceof RevealableListItem ? ((RevealableListItem) ListItemLayout.this.swipeToRevealLayoutLeft).getIntrinsicWidth() + swipeableListItem.getSwipeMaxOvershoot() : 0;
                if (ListItemLayout.this.swipeToRevealLayoutRight instanceof RevealableListItem) {
                    return intrinsicWidth + swipeableListItem.getSwipeMaxOvershoot() + ((RevealableListItem) ListItemLayout.this.swipeToRevealLayoutRight).getIntrinsicWidth();
                }
                return intrinsicWidth;
            }

            @Override // i.k63
            public void onViewPositionChanged(View view, int i2, int i3, int i4, int i5) {
                if (ListItemLayout.this.viewDragHelper != null && (ListItemLayout.this.contentView instanceof SwipeableListItem) && ListItemLayout.this.swipeToRevealLayoutExists()) {
                    ListItemLayout.this.updateSwipeProgress(i2);
                    if (ListItemLayout.this.viewDragHelper.f8840 != 1 || ListItemLayout.this.activeSwipeToRevealLayout == null) {
                        return;
                    }
                    ListItemLayout listItemLayout = ListItemLayout.this;
                    listItemLayout.setSwipeStateInternal(1, listItemLayout.getAbsoluteRevealGravity((View) listItemLayout.activeSwipeToRevealLayout));
                }
            }

            @Override // i.k63
            public void onViewReleased(View view, float f, float f2) {
                int left;
                if ((ListItemLayout.this.contentView instanceof SwipeableListItem) && ListItemLayout.this.swipeToRevealLayoutExists() && (left = view.getLeft()) != ListItemLayout.this.originalContentViewLeft) {
                    int i2 = left > ListItemLayout.this.originalContentViewLeft ? 3 : 5;
                    ListItemLayout listItemLayout = ListItemLayout.this;
                    RevealableListItem revealableListItem = (RevealableListItem) (i2 == 3 ? listItemLayout.swipeToRevealLayoutLeft : listItemLayout.swipeToRevealLayoutRight);
                    if (revealableListItem != null) {
                        int calculateTargetSwipeState = calculateTargetSwipeState(i2, revealableListItem, f, left);
                        ListItemLayout listItemLayout2 = ListItemLayout.this;
                        listItemLayout2.startSettling(listItemLayout2.contentView, calculateTargetSwipeState, i2);
                    }
                }
            }

            @Override // i.k63
            public boolean tryCaptureView(View view, int i2) {
                if ((!(ListItemLayout.this.contentView instanceof SwipeableListItem) || ((SwipeableListItem) ListItemLayout.this.contentView).isSwipeEnabled()) && ListItemLayout.this.swipeToRevealLayoutExists() && ListItemLayout.this.contentView != null) {
                    ListItemLayout.this.viewDragHelper.m6703(i2, ListItemLayout.this.contentView);
                }
                return false;
            }
        });
    }

    private boolean ensureSwipeToRevealSetupIfNeeded() {
        if (!swipeToRevealLayoutExists() || this.contentView == null) {
            return false;
        }
        if (this.viewDragHelper == null) {
            this.viewDragHelper = createViewDragHelper();
        }
        if (this.gestureDetector == null) {
            this.gestureDetector = createGestureDetector();
        }
        if (this.swipeAccessibilityDelegate == null) {
            View.AccessibilityDelegate createSwipeAccessibilityDelegate = createSwipeAccessibilityDelegate();
            this.swipeAccessibilityDelegate = createSwipeAccessibilityDelegate;
            this.contentView.setAccessibilityDelegate(createSwipeAccessibilityDelegate);
        }
        if (getClipToPadding()) {
            this.originalClipToPadding = getClipToPadding();
            setClipToPadding(false);
        }
        return true;
    }

    private int getAbsoluteHorizontalGravity(int i2) {
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection()) & 7;
        if (absoluteGravity != 3) {
            return (absoluteGravity == 5 || getLayoutDirection() != 1) ? 5 : 3;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getAbsoluteRevealGravity(View view) {
        return ListItemUtils.isRightAligned(view) ? 5 : 3;
    }

    private int getOffsetForSwipeState(int i2, int i3) {
        String m5276;
        if (!swipeToRevealLayoutExistsForGravity(i3)) {
            m5276 = f30.m5276(i3, "No RevealableListItem with gravity ");
        } else {
            if (i2 == 3) {
                return getSwipeViewClosedOffset();
            }
            if (i2 == 4) {
                return getSwipeRevealViewRevealedOffset(i3);
            }
            if (i2 == 5) {
                return getSwipeToActionOffset(i3);
            }
            m5276 = f30.m5276(i2, "Invalid state to get swipe offset: ");
        }
        jk.m6316(m5276);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public int getSwipeRevealViewRevealedOffset(int i2) {
        View view = isRevealGravityLeft(i2) ? this.swipeToRevealLayoutLeft : this.swipeToRevealLayoutRight;
        if (view == 0) {
            return 0;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return this.originalContentViewLeft + ((isRevealGravityLeft(i2) ? 1 : -1) * (((RevealableListItem) view).getIntrinsicWidth() + layoutParams.leftMargin + layoutParams.rightMargin));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getSwipeToActionOffset(int i2) {
        View view = this.contentView;
        if (view == null) {
            return 0;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return this.originalContentViewLeft + ((isRevealGravityLeft(i2) ? 1 : -1) * (this.contentView.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getSwipeViewClosedOffset() {
        return this.originalContentViewLeft;
    }

    private boolean isRevealGravityLeft(int i2) {
        return getAbsoluteHorizontalGravity(i2) == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setSwipeState$0(boolean z, int i2, int i3) {
        if (z) {
            startSettling(this.contentView, i2, i3);
            return;
        }
        l63 l63Var = this.viewDragHelper;
        if (l63Var != null) {
            l63Var.m6702();
        }
        int offsetForSwipeState = getOffsetForSwipeState(i2, i3);
        View view = this.contentView;
        view.offsetLeftAndRight(offsetForSwipeState - view.getLeft());
        updateSwipeProgress(offsetForSwipeState);
        setSwipeStateInternal(i2, i3);
    }

    private void layoutRevealView(View view, int i2, int i3) {
        int i4;
        int measuredWidth;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (ListItemUtils.isRightAligned(view)) {
            measuredWidth = i3 - layoutParams.rightMargin;
            i4 = measuredWidth - view.getMeasuredWidth();
        } else {
            i4 = layoutParams.leftMargin + i2;
            measuredWidth = view.getMeasuredWidth() + i4;
        }
        view.layout(i4, view.getTop(), measuredWidth, view.getBottom());
    }

    private void maybeSwapRevealLayoutsForGravity() {
        View view = this.swipeToRevealLayoutLeft;
        boolean z = false;
        boolean z2 = view != null && ListItemUtils.isRightAligned(view);
        View view2 = this.swipeToRevealLayoutRight;
        if (view2 != null && !ListItemUtils.isRightAligned(view2)) {
            z = true;
        }
        if (!z2 || !z) {
            if (z2) {
                if (this.swipeToRevealLayoutRight == null) {
                    this.swipeToRevealLayoutRight = this.swipeToRevealLayoutLeft;
                    this.swipeToRevealLayoutLeft = null;
                }
                jk.m6318("Cannot have more than one RevealableListItem with the same absolute gravity.");
                return;
            }
            if (z) {
                if (this.swipeToRevealLayoutLeft == null) {
                    this.swipeToRevealLayoutLeft = this.swipeToRevealLayoutRight;
                    this.swipeToRevealLayoutRight = null;
                }
                jk.m6318("Cannot have more than one RevealableListItem with the same absolute gravity.");
                return;
            }
            return;
        }
        View view3 = this.swipeToRevealLayoutLeft;
        this.swipeToRevealLayoutLeft = this.swipeToRevealLayoutRight;
        this.swipeToRevealLayoutRight = view3;
        this.revealViewOffset *= -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setSwipeStateInternal(int i2, int i3) {
        RevealableListItem revealableListItem;
        Object obj;
        int absoluteHorizontalGravity = getAbsoluteHorizontalGravity(i3);
        if (i2 == this.swipeState && ((obj = this.activeSwipeToRevealLayout) == null || getAbsoluteRevealGravity((View) obj) == absoluteHorizontalGravity)) {
            return;
        }
        if (i2 == 3 || swipeToRevealLayoutExistsForGravity(absoluteHorizontalGravity)) {
            if (i2 == 5 && ((revealableListItem = this.activeSwipeToRevealLayout) == null || revealableListItem.getPrimaryActionSwipeMode() == 0)) {
                return;
            }
            RevealableListItem revealableListItem2 = (RevealableListItem) (isRevealGravityLeft(absoluteHorizontalGravity) ? this.swipeToRevealLayoutLeft : this.swipeToRevealLayoutRight);
            this.activeSwipeToRevealLayout = revealableListItem2;
            this.swipeState = i2;
            if (i2 != 1 && i2 != 2) {
                this.lastStableSwipeState = i2;
            }
            if (revealableListItem2 != 0) {
                absoluteHorizontalGravity = ((FrameLayout.LayoutParams) ((View) revealableListItem2).getLayoutParams()).gravity;
            }
            SwipeableListItem swipeableListItem = (SwipeableListItem) this.contentView;
            View castToView = castToView(this.activeSwipeToRevealLayout);
            if (absoluteHorizontalGravity == -1) {
                absoluteHorizontalGravity = 8388613;
            }
            swipeableListItem.onSwipeStateChanged(i2, castToView, absoluteHorizontalGravity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSettling(View view, int i2, int i3) {
        boolean m6706;
        if (this.viewDragHelper != null) {
            int offsetForSwipeState = getOffsetForSwipeState(i2, i3);
            l63 l63Var = this.viewDragHelper;
            if (i2 == 4) {
                int top = view.getTop();
                Interpolator interpolator = (Interpolator) CUBIC_BEZIER_INTERPOLATOR;
                l63Var.f8845 = view;
                l63Var.f8841 = -1;
                OverScroller overScroller = l63Var.f8824;
                int left = view.getLeft();
                int top2 = l63Var.f8845.getTop();
                int i4 = offsetForSwipeState - left;
                int i5 = top - top2;
                if (i4 == 0 && i5 == 0) {
                    overScroller.abortAnimation();
                    m6706 = false;
                    l63Var.m6688(0);
                } else {
                    if (interpolator != null) {
                        l63Var.f8842 = interpolator;
                    } else {
                        l63Var.f8842 = l63.f8822;
                    }
                    overScroller.startScroll(left, top2, i4, i5, SETTLING_DURATION);
                    l63Var.m6688(2);
                    m6706 = true;
                }
                if (!m6706 && l63Var.f8840 == 0 && l63Var.f8845 != null) {
                    l63Var.f8845 = null;
                }
            } else {
                m6706 = l63Var.m6706(view, offsetForSwipeState, view.getTop());
            }
            if (!m6706) {
                setSwipeStateInternal(i2, i3);
            } else {
                setSwipeStateInternal(2, i3);
                this.stateSettlingTracker.continueSettlingToState(i2, i3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean swipeToRevealLayoutExists() {
        return (this.swipeToRevealLayoutLeft instanceof RevealableListItem) || (this.swipeToRevealLayoutRight instanceof RevealableListItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean swipeToRevealLayoutExistsForGravity(int i2) {
        maybeSwapRevealLayoutsForGravity();
        return (isRevealGravityLeft(i2) ? this.swipeToRevealLayoutLeft : this.swipeToRevealLayoutRight) instanceof RevealableListItem;
    }

    private void updateAlphaFade(int i2, int i3) {
        if (i3 == i2) {
            i3 = getSwipeViewClosedOffset();
        }
        int i4 = (i3 + i2) / 2;
        this.contentView.setAlpha(AnimationUtils.lerp(1.0f, 0.0f, (this.revealViewOffset - i4) / (i2 - i4)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if ((r2 instanceof com.google.android.material.listitem.RevealableListItem) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        r6.activeSwipeToRevealLayout = (com.google.android.material.listitem.RevealableListItem) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0025, code lost:
    
        if ((r2 instanceof com.google.android.material.listitem.RevealableListItem) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateSwipeProgress(int i2) {
        KeyEvent.Callback callback;
        int i3;
        if ((this.contentView instanceof SwipeableListItem) && swipeToRevealLayoutExists()) {
            int i4 = i2 - this.originalContentViewLeft;
            this.revealViewOffset = i4;
            boolean z = i4 > 0;
            if (z) {
                callback = this.swipeToRevealLayoutLeft;
            }
            if (i4 < 0) {
                callback = this.swipeToRevealLayoutRight;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.contentView.getLayoutParams();
            View view = this.swipeToRevealLayoutLeft;
            if (view instanceof RevealableListItem) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                int max = Math.max(0, ((Math.abs(this.originalContentViewLeft - this.contentView.getLeft()) - layoutParams.leftMargin) - layoutParams2.getMarginStart()) - layoutParams2.getMarginEnd());
                if (!z) {
                    max = 0;
                }
                ((RevealableListItem) this.swipeToRevealLayoutLeft).setRevealedWidth(max);
            }
            View view2 = this.swipeToRevealLayoutRight;
            if (view2 instanceof RevealableListItem) {
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                ((RevealableListItem) this.swipeToRevealLayoutRight).setRevealedWidth(i4 < 0 ? Math.max(0, ((Math.abs(this.originalContentViewLeft - this.contentView.getLeft()) - layoutParams.rightMargin) - layoutParams3.getMarginStart()) - layoutParams3.getMarginEnd()) : 0);
            }
            ((SwipeableListItem) this.contentView).onSwipe(this.revealViewOffset);
            if (i4 < 0 && (this.swipeToRevealLayoutRight instanceof RevealableListItem)) {
                i3 = 5;
            } else {
                if (!z || !(this.swipeToRevealLayoutLeft instanceof RevealableListItem)) {
                    this.contentView.setAlpha(1.0f);
                    return;
                }
                i3 = 3;
            }
            updateAlphaFade(getSwipeToActionOffset(i3), getSwipeRevealViewRevealedOffset(i3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        String str;
        super.addView(view, i2, layoutParams);
        if (view instanceof RevealableListItem) {
            if (ListItemUtils.isRightAligned(view)) {
                if (this.swipeToRevealLayoutRight == null) {
                    this.swipeToRevealLayoutRight = view;
                    ((RevealableListItem) view).setRevealedWidth(0);
                    view.setElevation(getElevation() - 1.0f);
                    return;
                }
                str = "Only one RevealableListItem with end gravity is supported.";
            } else {
                if (this.swipeToRevealLayoutLeft == null) {
                    this.swipeToRevealLayoutLeft = view;
                    ((RevealableListItem) view).setRevealedWidth(0);
                    view.setElevation(getElevation() - 1.0f);
                    return;
                }
                str = "Only one RevealableListItem with start gravity is supported.";
            }
        } else {
            if (this.contentView == null || !(view instanceof SwipeableListItem)) {
                if (view instanceof SwipeableListItem) {
                    this.contentView = view;
                    return;
                }
                return;
            }
            str = "Only one SwipeableListItem view is allowed in a ListItemLayout.";
        }
        jw0.m6358(str);
    }

    public int getSwipeState() {
        return this.swipeState;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i2) {
        return this.positionState == null ? super.onCreateDrawableState(i2) : View.mergeDrawableStates(super.onCreateDrawableState(i2 + 1), this.positionState);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!ensureSwipeToRevealSetupIfNeeded()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3 || actionMasked == 1) {
            this.viewDragHelper.m6701();
            return false;
        }
        this.gestureDetector.onTouchEvent(motionEvent);
        return this.viewDragHelper.m6705(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        maybeSwapRevealLayoutsForGravity();
        if (this.contentView != null && swipeToRevealLayoutExists() && ensureSwipeToRevealSetupIfNeeded()) {
            this.originalContentViewLeft = this.contentView.getLeft();
            int right = this.contentView.getRight();
            this.contentView.offsetLeftAndRight(this.revealViewOffset);
            View view = this.swipeToRevealLayoutLeft;
            if (view != null) {
                layoutRevealView(view, this.originalContentViewLeft, right);
            }
            View view2 = this.swipeToRevealLayoutRight;
            if (view2 != null) {
                layoutRevealView(view2, this.originalContentViewLeft, right);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (ensureSwipeToRevealSetupIfNeeded()) {
            this.viewDragHelper.m6690(motionEvent);
            this.gestureDetector.onTouchEvent(motionEvent);
            if (this.viewDragHelper.f8840 == 1) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view == this.swipeToRevealLayoutLeft) {
            this.swipeToRevealLayoutLeft = null;
        } else if (view == this.swipeToRevealLayoutRight) {
            this.swipeToRevealLayoutRight = null;
        } else if (this.contentView == view) {
            this.contentView = null;
        }
        if (!swipeToRevealLayoutExists() || this.contentView == null) {
            this.viewDragHelper = null;
            this.gestureDetector = null;
            this.swipeAccessibilityDelegate = null;
            setClipToPadding(this.originalClipToPadding);
        }
    }

    public void setSwipeState(int i2, int i3) {
        setSwipeState(i2, i3, true);
    }

    public void setSwipeState(final int i2, final int i3, final boolean z) {
        String str;
        if (i2 != 3 && i2 != 4 && i2 != 5) {
            str = f30.m5276(i2, "Invalid swipe state: ");
        } else if (!(this.contentView instanceof SwipeableListItem) || !swipeToRevealLayoutExists()) {
            str = "ListItemLayout must have a SwipeableListItem child and a RevealableListItem child to be swiped.";
        } else {
            if (i2 == 3 || swipeToRevealLayoutExistsForGravity(i3)) {
                Runnable runnable = new Runnable() { // from class: i.ha1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ListItemLayout.this.lambda$setSwipeState$0(z, i2, i3);
                    }
                };
                if (isLaidOut()) {
                    runnable.run();
                    return;
                } else {
                    post(runnable);
                    return;
                }
            }
            str = f30.m5276(i3, "No RevealableListItem is defined for the given gravity: ");
        }
        jk.m6316(str);
    }

    public <T extends View & RevealableListItem> void setSwipeState(int i2, T t) {
        setSwipeState(i2, (int) t, true);
    }

    public <T extends View & RevealableListItem> void setSwipeState(int i2, T t, boolean z) {
        if (t == this.swipeToRevealLayoutLeft || t == this.swipeToRevealLayoutRight) {
            setSwipeState(i2, ((FrameLayout.LayoutParams) t.getLayoutParams()).gravity, z);
        } else {
            jk.m6316("revealView must be a child of ListItemLayout.");
        }
    }

    public void updateAppearance(int i2) {
        if (i2 == 0) {
            this.positionState = FIRST_STATE_SET;
        } else if (i2 == 1) {
            this.positionState = MIDDLE_STATE_SET;
        } else if (i2 == 2) {
            this.positionState = LAST_STATE_SET;
        } else if (i2 == 3) {
            this.positionState = SINGLE_STATE_SET;
        }
        refreshDrawableState();
    }

    public void updateAppearance(int i2, int i3) {
        if (i2 < 0 || i3 < 0) {
            this.positionState = null;
        } else if (i3 == 1) {
            this.positionState = SINGLE_STATE_SET;
        } else if (i2 == 0) {
            this.positionState = FIRST_STATE_SET;
        } else if (i2 == i3 - 1) {
            this.positionState = LAST_STATE_SET;
        } else {
            this.positionState = MIDDLE_STATE_SET;
        }
        refreshDrawableState();
    }
}
