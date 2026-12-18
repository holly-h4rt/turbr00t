package androidx.drawerlayout.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import i.a1;
import i.f1;
import i.i63;
import i.u53;
import i.y0;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a extends y0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ DrawerLayout f1086;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Rect f1087 = new Rect();

    public a(DrawerLayout drawerLayout) {
        this.f1086 = drawerLayout;
    }

    @Override // i.y0
    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        CharSequence drawerTitle;
        if (accessibilityEvent.getEventType() != 32) {
            return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }
        List<CharSequence> text = accessibilityEvent.getText();
        DrawerLayout drawerLayout = this.f1086;
        View findVisibleDrawer = drawerLayout.findVisibleDrawer();
        if (findVisibleDrawer != null && (drawerTitle = drawerLayout.getDrawerTitle(drawerLayout.getDrawerViewAbsoluteGravity(findVisibleDrawer))) != null) {
            text.add(drawerTitle);
        }
        return true;
    }

    @Override // i.y0
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
    }

    @Override // i.y0
    public final void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = f1Var.f5306;
        if (DrawerLayout.CAN_HIDE_DESCENDANTS) {
            super.onInitializeAccessibilityNodeInfo(view, f1Var);
        } else {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
            f1 f1Var2 = new f1(obtain);
            super.onInitializeAccessibilityNodeInfo(view, f1Var2);
            f1Var.f5305 = -1;
            accessibilityNodeInfo.setSource(view);
            u53 u53Var = i63.f7043;
            Object parentForAccessibility = view.getParentForAccessibility();
            if (parentForAccessibility instanceof View) {
                accessibilityNodeInfo.setParent((View) parentForAccessibility);
            }
            Rect rect = this.f1087;
            f1Var2.m5237(rect);
            accessibilityNodeInfo.setBoundsInScreen(rect);
            accessibilityNodeInfo.setVisibleToUser(obtain.isVisibleToUser());
            accessibilityNodeInfo.setPackageName(obtain.getPackageName());
            f1Var.m5232(obtain.getClassName());
            f1Var.m5230(obtain.getContentDescription());
            accessibilityNodeInfo.setEnabled(obtain.isEnabled());
            accessibilityNodeInfo.setFocused(obtain.isFocused());
            accessibilityNodeInfo.setAccessibilityFocused(obtain.isAccessibilityFocused());
            accessibilityNodeInfo.setSelected(obtain.isSelected());
            f1Var.m5243(obtain.getActions());
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (DrawerLayout.includeChildForAccessibility(childAt)) {
                    accessibilityNodeInfo.addChild(childAt);
                }
            }
        }
        f1Var.m5232("androidx.drawerlayout.widget.DrawerLayout");
        accessibilityNodeInfo.setFocusable(false);
        accessibilityNodeInfo.setFocused(false);
        accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) a1.f2476.f2484);
        accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) a1.f2477.f2484);
    }

    @Override // i.y0
    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        if (DrawerLayout.CAN_HIDE_DESCENDANTS || DrawerLayout.includeChildForAccessibility(view)) {
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
        return false;
    }
}
