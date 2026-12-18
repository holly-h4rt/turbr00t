package acr.browser.lightning.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import i.a63;
import i.ac3;
import i.d43;
import i.i63;
import i.j21;
import i.m31;
import i.u53;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class BrowserCoordinatorLayout extends CoordinatorLayout {
    private static final int FALLBACK_EDGE_WIDTH_DP = 24;

    public BrowserCoordinatorLayout(Context context) {
        super(context, null);
    }

    public BrowserCoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BrowserCoordinatorLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    private Rect createSystemGestureExclusionRect(boolean z, boolean z2, int i2, int i3, int i4) {
        int min;
        int i5;
        if (i2 <= 0 || (min = Math.min(i4, d43.m4435(Math.min(i2, m31.DEFAULT_DRAG_ANIMATION_DURATION)))) <= 0) {
            return null;
        }
        if (z2) {
            i4 = min;
            i5 = 0;
        } else {
            i5 = i4 - min;
        }
        int min2 = Math.min(i3, getSystemGestureEdgeWidth(z));
        return z ? new Rect(0, i5, min2, i4) : new Rect(i3 - min2, i5, i3, i4);
    }

    private int getSystemGestureEdgeWidth(boolean z) {
        u53 u53Var = i63.f7043;
        ac3 m3341 = a63.m3341(this);
        if (m3341 != null) {
            j21 mo9468 = m3341.f2670.mo9468();
            int i2 = z ? mo9468.f7524 : mo9468.f7525;
            if (i2 > 0) {
                return i2;
            }
        }
        return d43.m4435(24.0f);
    }

    private void setSystemGestureExclusionRectsV29() {
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            setSystemGestureExclusionRects(new ArrayList<>(0));
            return;
        }
        ArrayList arrayList = new ArrayList(2);
        Rect createSystemGestureExclusionRect = createSystemGestureExclusionRect(true, d43.m4567(getContext()).f11341, d43.m4567(getContext()).f11344, width, height);
        Rect createSystemGestureExclusionRect2 = createSystemGestureExclusionRect(false, d43.m4567(getContext()).f11342, d43.m4567(getContext()).f11340, width, height);
        if (createSystemGestureExclusionRect != null) {
            arrayList.add(createSystemGestureExclusionRect);
        }
        if (createSystemGestureExclusionRect2 != null) {
            arrayList.add(createSystemGestureExclusionRect2);
        }
        setSystemGestureExclusionRects(arrayList);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        setSystemGestureExclusionRectsV29();
    }
}
