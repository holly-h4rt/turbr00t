package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.d;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import i.a1;
import i.bi1;
import i.f1;
import i.i63;
import i.q1;
import i.y0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class BottomSheetDragHandleView extends AppCompatImageView implements AccessibilityManager.AccessibilityStateChangeListener {
    private static final int DEF_STYLE_RES = R.style.Widget_Material3_BottomSheet_DragHandle;
    private final AccessibilityManager accessibilityManager;
    private BottomSheetBehavior<?> bottomSheetBehavior;
    private final BottomSheetBehavior.BottomSheetCallback bottomSheetCallback;
    private final String clickToCollapseActionLabel;
    private boolean clickToExpand;
    private final String clickToExpandActionLabel;
    private final String clickToHalfExpandActionLabel;
    private final GestureDetector gestureDetector;
    private final GestureDetector.OnGestureListener gestureListener;
    private boolean hasClickListener;
    private boolean hasTouchListener;

    /* compiled from: RBMods */
    /* renamed from: com.google.android.material.bottomsheet.BottomSheetDragHandleView$1 */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 extends BottomSheetBehavior.BottomSheetCallback {
        public AnonymousClass1() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(View view, int i2) {
            BottomSheetDragHandleView.this.onBottomSheetStateChanged(i2);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: com.google.android.material.bottomsheet.BottomSheetDragHandleView$2 */
    /* loaded from: classes2.dex */
    public class AnonymousClass2 extends GestureDetector.SimpleOnGestureListener {
        public AnonymousClass2() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (BottomSheetDragHandleView.this.bottomSheetBehavior == null || !BottomSheetDragHandleView.this.bottomSheetBehavior.isHideable()) {
                return super.onDoubleTap(motionEvent);
            }
            BottomSheetDragHandleView.this.bottomSheetBehavior.setState(5);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return BottomSheetDragHandleView.this.isClickable();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            BottomSheetDragHandleView.this.performLongClick(motionEvent.getX(), motionEvent.getY());
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return BottomSheetDragHandleView.this.expandOrCollapseBottomSheetIfPossible();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: com.google.android.material.bottomsheet.BottomSheetDragHandleView$3 */
    /* loaded from: classes2.dex */
    public class AnonymousClass3 extends y0 {
        public AnonymousClass3() {
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
        @Override // i.y0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
            Resources resources;
            int i2;
            String string;
            super.onInitializeAccessibilityNodeInfo(view, f1Var);
            if (!BottomSheetDragHandleView.this.hasAttachedBehavior()) {
                return;
            }
            CharSequence contentDescription = BottomSheetDragHandleView.this.getContentDescription();
            int state = BottomSheetDragHandleView.this.bottomSheetBehavior.getState();
            if (state == 3) {
                resources = BottomSheetDragHandleView.this.getResources();
                i2 = R.string.bottomsheet_state_expanded;
            } else if (state == 4) {
                resources = BottomSheetDragHandleView.this.getResources();
                i2 = R.string.bottomsheet_state_collapsed;
            } else {
                if (state != 6) {
                    string = null;
                    if (TextUtils.isEmpty(string)) {
                        if (!TextUtils.isEmpty(contentDescription)) {
                            string = string + ". " + ((Object) contentDescription);
                        }
                        f1Var.m5230(string);
                        return;
                    }
                    return;
                }
                resources = BottomSheetDragHandleView.this.getResources();
                i2 = R.string.bottomsheet_state_half_expanded;
            }
            string = resources.getString(i2);
            if (TextUtils.isEmpty(string)) {
            }
        }

        @Override // i.y0
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 1) {
                BottomSheetDragHandleView.this.expandOrCollapseBottomSheetIfPossible();
            }
        }
    }

    public BottomSheetDragHandleView(Context context) {
        this(context, null);
    }

    public BottomSheetDragHandleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomSheetDragHandleStyle);
    }

    public BottomSheetDragHandleView(Context context, AttributeSet attributeSet, int i2) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i2, DEF_STYLE_RES), attributeSet, i2);
        this.hasTouchListener = false;
        this.hasClickListener = false;
        this.clickToExpandActionLabel = getResources().getString(R.string.bottomsheet_action_expand_description);
        this.clickToHalfExpandActionLabel = getResources().getString(R.string.bottomsheet_action_half_expand_description);
        this.clickToCollapseActionLabel = getResources().getString(R.string.bottomsheet_action_collapse_description);
        this.bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: com.google.android.material.bottomsheet.BottomSheetDragHandleView.1
            public AnonymousClass1() {
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onSlide(View view, float f) {
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onStateChanged(View view, int i22) {
                BottomSheetDragHandleView.this.onBottomSheetStateChanged(i22);
            }
        };
        AnonymousClass2 anonymousClass2 = new GestureDetector.SimpleOnGestureListener() { // from class: com.google.android.material.bottomsheet.BottomSheetDragHandleView.2
            public AnonymousClass2() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                if (BottomSheetDragHandleView.this.bottomSheetBehavior == null || !BottomSheetDragHandleView.this.bottomSheetBehavior.isHideable()) {
                    return super.onDoubleTap(motionEvent);
                }
                BottomSheetDragHandleView.this.bottomSheetBehavior.setState(5);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                return BottomSheetDragHandleView.this.isClickable();
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                BottomSheetDragHandleView.this.performLongClick(motionEvent.getX(), motionEvent.getY());
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                return BottomSheetDragHandleView.this.expandOrCollapseBottomSheetIfPossible();
            }
        };
        this.gestureListener = anonymousClass2;
        Context context2 = getContext();
        setTooltipText(getResources().getString(R.string.bottomsheet_drag_handle_content_description));
        this.gestureDetector = new GestureDetector(context2, anonymousClass2, new Handler(Looper.getMainLooper()));
        this.accessibilityManager = (AccessibilityManager) context2.getSystemService("accessibility");
        i63.m6030(this, new y0() { // from class: com.google.android.material.bottomsheet.BottomSheetDragHandleView.3
            public AnonymousClass3() {
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
            /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
            @Override // i.y0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
                Resources resources;
                int i22;
                String string;
                super.onInitializeAccessibilityNodeInfo(view, f1Var);
                if (!BottomSheetDragHandleView.this.hasAttachedBehavior()) {
                    return;
                }
                CharSequence contentDescription = BottomSheetDragHandleView.this.getContentDescription();
                int state = BottomSheetDragHandleView.this.bottomSheetBehavior.getState();
                if (state == 3) {
                    resources = BottomSheetDragHandleView.this.getResources();
                    i22 = R.string.bottomsheet_state_expanded;
                } else if (state == 4) {
                    resources = BottomSheetDragHandleView.this.getResources();
                    i22 = R.string.bottomsheet_state_collapsed;
                } else {
                    if (state != 6) {
                        string = null;
                        if (TextUtils.isEmpty(string)) {
                            if (!TextUtils.isEmpty(contentDescription)) {
                                string = string + ". " + ((Object) contentDescription);
                            }
                            f1Var.m5230(string);
                            return;
                        }
                        return;
                    }
                    resources = BottomSheetDragHandleView.this.getResources();
                    i22 = R.string.bottomsheet_state_half_expanded;
                }
                string = resources.getString(i22);
                if (TextUtils.isEmpty(string)) {
                }
            }

            @Override // i.y0
            public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 1) {
                    BottomSheetDragHandleView.this.expandOrCollapseBottomSheetIfPossible();
                }
            }
        });
    }

    public boolean expandOrCollapseBottomSheetIfPossible() {
        if (!hasAttachedBehavior()) {
            return false;
        }
        int nextState = getNextState();
        if (nextState != -1) {
            this.bottomSheetBehavior.setState(nextState);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.material.bottomsheet.BottomSheetDragHandleView] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
    private BottomSheetBehavior<?> findParentBottomSheetBehavior() {
        while (true) {
            this = getParentView(this);
            if (this == 0) {
                return null;
            }
            ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
            if (layoutParams instanceof d) {
                CoordinatorLayout.Behavior behavior = ((d) layoutParams).f1014;
                if (behavior instanceof BottomSheetBehavior) {
                    return (BottomSheetBehavior) behavior;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        if (r5.bottomSheetBehavior.canCollapse() != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        if (r5.bottomSheetBehavior.canCollapse() != false) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int getNextState() {
        if (hasAttachedBehavior()) {
            boolean z = (this.bottomSheetBehavior.isFitToContents() || this.bottomSheetBehavior.shouldSkipHalfExpandedStateWhenDragging()) ? false : true;
            int state = this.bottomSheetBehavior.getState();
            if (state != 3) {
                if (state != 4) {
                    if (state == 6) {
                        if (!this.clickToExpand) {
                        }
                    }
                } else if (z) {
                    return 6;
                }
                return 3;
            }
            if (z) {
                return 6;
            }
        }
        return -1;
    }

    private static View getParentView(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public boolean hasAttachedBehavior() {
        return this.bottomSheetBehavior != null;
    }

    public /* synthetic */ boolean lambda$onBottomSheetStateChanged$0(View view, q1 q1Var) {
        return expandOrCollapseBottomSheetIfPossible();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBottomSheetStateChanged(int i2) {
        boolean z;
        if (i2 != 4) {
            z = i2 != 3;
            int nextState = getNextState();
            i63.m6025(this, a1.f2480, nextState == 3 ? nextState != 4 ? nextState != 6 ? null : this.clickToHalfExpandActionLabel : this.clickToCollapseActionLabel : this.clickToExpandActionLabel, new bi1(this, 15));
        }
        this.clickToExpand = z;
        int nextState2 = getNextState();
        i63.m6025(this, a1.f2480, nextState2 == 3 ? nextState2 != 4 ? nextState2 != 6 ? null : this.clickToHalfExpandActionLabel : this.clickToCollapseActionLabel : this.clickToExpandActionLabel, new bi1(this, 15));
    }

    private void setBottomSheetBehavior(BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior<?> bottomSheetBehavior2 = this.bottomSheetBehavior;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.removeBottomSheetCallback(this.bottomSheetCallback);
            this.bottomSheetBehavior.setAccessibilityDelegateView(null);
            this.bottomSheetBehavior.setDragHandleView(null);
        }
        this.bottomSheetBehavior = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setAccessibilityDelegateView(this);
            this.bottomSheetBehavior.setDragHandleView(this);
            onBottomSheetStateChanged(this.bottomSheetBehavior.getState());
            this.bottomSheetBehavior.addBottomSheetCallback(this.bottomSheetCallback);
        }
        setClickable(hasAttachedBehavior());
    }

    /* renamed from: ۦۖ۫ */
    public static /* synthetic */ boolean m2831(BottomSheetDragHandleView bottomSheetDragHandleView, View view) {
        return bottomSheetDragHandleView.lambda$onBottomSheetStateChanged$0(view, null);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z) {
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setBottomSheetBehavior(findParentBottomSheetBehavior());
        AccessibilityManager accessibilityManager = this.accessibilityManager;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            onAccessibilityStateChanged(this.accessibilityManager.isEnabled());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.accessibilityManager;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        return (isEnabled() && (i2 == 23 || i2 == 66)) ? this.hasClickListener ? performClick() : expandOrCollapseBottomSheetIfPossible() : super.onKeyDown(i2, keyEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return (this.hasClickListener || this.hasTouchListener) ? super.onTouchEvent(motionEvent) : this.gestureDetector.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.hasClickListener = onClickListener != null;
        super.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.hasTouchListener = onTouchListener != null;
        super.setOnTouchListener(onTouchListener);
    }
}
