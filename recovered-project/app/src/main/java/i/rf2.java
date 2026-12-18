package i;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.slidingpanelayout.widget.SlidingPaneLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rf2 extends y0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ SlidingPaneLayout f12907;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Rect f12908 = new Rect();

    public rf2(SlidingPaneLayout slidingPaneLayout) {
        this.f12907 = slidingPaneLayout;
    }

    @Override // i.y0
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName(SlidingPaneLayout.class.getName());
    }

    @Override // i.y0
    public final void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = f1Var.f5306;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        f1 f1Var2 = new f1(obtain);
        super.onInitializeAccessibilityNodeInfo(view, f1Var2);
        Rect rect = this.f12908;
        obtain.getBoundsInParent(rect);
        f1Var.m5239(rect);
        f1Var2.m5237(rect);
        accessibilityNodeInfo.setBoundsInScreen(rect);
        accessibilityNodeInfo.setVisibleToUser(obtain.isVisibleToUser());
        accessibilityNodeInfo.setPackageName(obtain.getPackageName());
        f1Var.m5232(obtain.getClassName());
        f1Var.m5230(obtain.getContentDescription());
        accessibilityNodeInfo.setEnabled(obtain.isEnabled());
        accessibilityNodeInfo.setClickable(obtain.isClickable());
        accessibilityNodeInfo.setFocusable(obtain.isFocusable());
        accessibilityNodeInfo.setFocused(obtain.isFocused());
        accessibilityNodeInfo.setAccessibilityFocused(obtain.isAccessibilityFocused());
        accessibilityNodeInfo.setSelected(obtain.isSelected());
        accessibilityNodeInfo.setLongClickable(obtain.isLongClickable());
        f1Var.m5243(obtain.getActions());
        accessibilityNodeInfo.setMovementGranularities(obtain.getMovementGranularities());
        f1Var.m5232(SlidingPaneLayout.class.getName());
        f1Var.f5305 = -1;
        accessibilityNodeInfo.setSource(view);
        u53 u53Var = i63.f7043;
        Object parentForAccessibility = view.getParentForAccessibility();
        if (parentForAccessibility instanceof View) {
            accessibilityNodeInfo.setParent((View) parentForAccessibility);
        }
        SlidingPaneLayout slidingPaneLayout = this.f12907;
        int childCount = slidingPaneLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = slidingPaneLayout.getChildAt(i2);
            if (!slidingPaneLayout.m2553(childAt) && childAt.getVisibility() == 0) {
                childAt.setImportantForAccessibility(1);
                accessibilityNodeInfo.addChild(childAt);
            }
        }
    }

    @Override // i.y0
    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        if (this.f12907.m2553(view)) {
            return false;
        }
        return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }
}
