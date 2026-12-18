package i;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.WeakHashMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class u32 extends y0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final WeakHashMap f14406 = new WeakHashMap();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final v32 f14407;

    public u32(v32 v32Var) {
        this.f14407 = v32Var;
    }

    @Override // i.y0
    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        y0 y0Var = (y0) this.f14406.get(view);
        return y0Var != null ? y0Var.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // i.y0
    public final i1 getAccessibilityNodeProvider(View view) {
        y0 y0Var = (y0) this.f14406.get(view);
        return y0Var != null ? y0Var.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
    }

    @Override // i.y0
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        y0 y0Var = (y0) this.f14406.get(view);
        if (y0Var != null) {
            y0Var.onInitializeAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // i.y0
    public final void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
        v32 v32Var = this.f14407;
        if (!v32Var.shouldIgnore() && v32Var.mRecyclerView.getLayoutManager() != null) {
            v32Var.mRecyclerView.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, f1Var);
            y0 y0Var = (y0) this.f14406.get(view);
            if (y0Var != null) {
                y0Var.onInitializeAccessibilityNodeInfo(view, f1Var);
                return;
            }
        }
        super.onInitializeAccessibilityNodeInfo(view, f1Var);
    }

    @Override // i.y0
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        y0 y0Var = (y0) this.f14406.get(view);
        if (y0Var != null) {
            y0Var.onPopulateAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // i.y0
    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        y0 y0Var = (y0) this.f14406.get(viewGroup);
        return y0Var != null ? y0Var.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // i.y0
    public final boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
        v32 v32Var = this.f14407;
        if (v32Var.shouldIgnore() || v32Var.mRecyclerView.getLayoutManager() == null) {
            return super.performAccessibilityAction(view, i2, bundle);
        }
        y0 y0Var = (y0) this.f14406.get(view);
        if (y0Var == null ? !super.performAccessibilityAction(view, i2, bundle) : !y0Var.performAccessibilityAction(view, i2, bundle)) {
            return v32Var.mRecyclerView.getLayoutManager().performAccessibilityActionForItem(view, i2, bundle);
        }
        return true;
    }

    @Override // i.y0
    public final void sendAccessibilityEvent(View view, int i2) {
        y0 y0Var = (y0) this.f14406.get(view);
        if (y0Var != null) {
            y0Var.sendAccessibilityEvent(view, i2);
        } else {
            super.sendAccessibilityEvent(view, i2);
        }
    }

    @Override // i.y0
    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        y0 y0Var = (y0) this.f14406.get(view);
        if (y0Var != null) {
            y0Var.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        } else {
            super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        }
    }
}
