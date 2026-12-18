package androidx.slidingpanelayout.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.slidingpanelayout.widget.SlidingPaneLayout;
import i.k63;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class a extends k63 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ SlidingPaneLayout f1560;

    public a(SlidingPaneLayout slidingPaneLayout) {
        this.f1560 = slidingPaneLayout;
    }

    @Override // i.k63
    public final int clampViewPositionHorizontal(View view, int i2, int i3) {
        SlidingPaneLayout slidingPaneLayout = this.f1560;
        SlidingPaneLayout.LayoutParams layoutParams = (SlidingPaneLayout.LayoutParams) slidingPaneLayout.f1538.getLayoutParams();
        if (!slidingPaneLayout.m2555()) {
            int paddingLeft = slidingPaneLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            return Math.min(Math.max(i2, paddingLeft), slidingPaneLayout.f1547 + paddingLeft);
        }
        int width = slidingPaneLayout.getWidth() - (slidingPaneLayout.f1538.getWidth() + (slidingPaneLayout.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin));
        return Math.max(Math.min(i2, width), width - slidingPaneLayout.f1547);
    }

    @Override // i.k63
    public final int clampViewPositionVertical(View view, int i2, int i3) {
        return view.getTop();
    }

    @Override // i.k63
    public final int getViewHorizontalDragRange(View view) {
        return this.f1560.f1547;
    }

    @Override // i.k63
    public final void onEdgeDragStarted(int i2, int i3) {
        SlidingPaneLayout slidingPaneLayout = this.f1560;
        slidingPaneLayout.f1548.m6703(i3, slidingPaneLayout.f1538);
    }

    @Override // i.k63
    public final void onViewCaptured(View view, int i2) {
        SlidingPaneLayout slidingPaneLayout = this.f1560;
        int childCount = slidingPaneLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = slidingPaneLayout.getChildAt(i3);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    @Override // i.k63
    public final void onViewDragStateChanged(int i2) {
        boolean z;
        SlidingPaneLayout slidingPaneLayout = this.f1560;
        if (slidingPaneLayout.f1548.f8840 == 0) {
            float f = slidingPaneLayout.f1552;
            View view = slidingPaneLayout.f1538;
            if (f == 0.0f) {
                slidingPaneLayout.m2551(view);
                slidingPaneLayout.sendAccessibilityEvent(32);
                z = false;
            } else {
                slidingPaneLayout.sendAccessibilityEvent(32);
                z = true;
            }
            slidingPaneLayout.O = z;
        }
    }

    @Override // i.k63
    public final void onViewPositionChanged(View view, int i2, int i3, int i4, int i5) {
        int paddingLeft;
        int i6;
        SlidingPaneLayout slidingPaneLayout = this.f1560;
        if (slidingPaneLayout.f1538 == null) {
            slidingPaneLayout.f1552 = 0.0f;
        } else {
            boolean m2555 = slidingPaneLayout.m2555();
            SlidingPaneLayout.LayoutParams layoutParams = (SlidingPaneLayout.LayoutParams) slidingPaneLayout.f1538.getLayoutParams();
            int width = slidingPaneLayout.f1538.getWidth();
            if (m2555) {
                i2 = (slidingPaneLayout.getWidth() - i2) - width;
                paddingLeft = slidingPaneLayout.getPaddingRight();
                i6 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            } else {
                paddingLeft = slidingPaneLayout.getPaddingLeft();
                i6 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            }
            float f = (i2 - (paddingLeft + i6)) / slidingPaneLayout.f1547;
            slidingPaneLayout.f1552 = f;
            if (slidingPaneLayout.f1546 != 0) {
                slidingPaneLayout.m2552(f);
            }
            if (layoutParams.f1558) {
                slidingPaneLayout.m2554(slidingPaneLayout.f1539, slidingPaneLayout.f1552, slidingPaneLayout.f1538);
            }
        }
        slidingPaneLayout.invalidate();
    }

    @Override // i.k63
    public final void onViewReleased(View view, float f, float f2) {
        int paddingLeft;
        SlidingPaneLayout.LayoutParams layoutParams = (SlidingPaneLayout.LayoutParams) view.getLayoutParams();
        SlidingPaneLayout slidingPaneLayout = this.f1560;
        if (slidingPaneLayout.m2555()) {
            int paddingRight = slidingPaneLayout.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            if (f < 0.0f || (f == 0.0f && slidingPaneLayout.f1552 > 0.5f)) {
                paddingRight += slidingPaneLayout.f1547;
            }
            paddingLeft = (slidingPaneLayout.getWidth() - paddingRight) - slidingPaneLayout.f1538.getWidth();
        } else {
            paddingLeft = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + slidingPaneLayout.getPaddingLeft();
            if (f > 0.0f || (f == 0.0f && slidingPaneLayout.f1552 > 0.5f)) {
                paddingLeft += slidingPaneLayout.f1547;
            }
        }
        slidingPaneLayout.f1548.m6689(paddingLeft, view.getTop());
        slidingPaneLayout.invalidate();
    }

    @Override // i.k63
    public final boolean tryCaptureView(View view, int i2) {
        if (this.f1560.f1545) {
            return false;
        }
        return ((SlidingPaneLayout.LayoutParams) view.getLayoutParams()).f1556;
    }
}
