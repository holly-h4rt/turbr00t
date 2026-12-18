package com.google.android.material.shape;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class InterpolateOnScrollPositionChangeHelper {
    private ScrollView containingScrollView;
    private MaterialShapeDrawable materialShapeDrawable;
    private View shapedView;
    private final int[] scrollLocation = new int[2];
    private final int[] containerLocation = new int[2];
    private final ViewTreeObserver.OnScrollChangedListener scrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper.1
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            InterpolateOnScrollPositionChangeHelper.this.updateInterpolationForScreenPosition();
        }
    };

    public InterpolateOnScrollPositionChangeHelper(View view, MaterialShapeDrawable materialShapeDrawable, ScrollView scrollView) {
        this.shapedView = view;
        this.materialShapeDrawable = materialShapeDrawable;
        this.containingScrollView = scrollView;
    }

    public void setContainingScrollView(ScrollView scrollView) {
        this.containingScrollView = scrollView;
    }

    public void setMaterialShapeDrawable(MaterialShapeDrawable materialShapeDrawable) {
        this.materialShapeDrawable = materialShapeDrawable;
    }

    public void startListeningForScrollChanges(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.addOnScrollChangedListener(this.scrollChangedListener);
    }

    public void stopListeningForScrollChanges(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.removeOnScrollChangedListener(this.scrollChangedListener);
    }

    public void updateInterpolationForScreenPosition() {
        float f;
        ScrollView scrollView = this.containingScrollView;
        if (scrollView != null) {
            if (scrollView.getChildCount() == 0) {
                jk.m6318("Scroll bar must contain a child to calculate interpolation.");
                return;
            }
            this.containingScrollView.getLocationInWindow(this.scrollLocation);
            this.containingScrollView.getChildAt(0).getLocationInWindow(this.containerLocation);
            int top = (this.shapedView.getTop() - this.scrollLocation[1]) + this.containerLocation[1];
            int height = this.shapedView.getHeight();
            int height2 = this.containingScrollView.getHeight();
            MaterialShapeDrawable materialShapeDrawable = this.materialShapeDrawable;
            if (top < 0) {
                f = (top / height) + 1.0f;
            } else {
                if (top + height <= height2) {
                    if (materialShapeDrawable.getInterpolation() != 1.0f) {
                        this.materialShapeDrawable.setInterpolation(1.0f);
                        this.shapedView.invalidate();
                    }
                    return;
                }
                f = 1.0f - ((r0 - height2) / height);
            }
            materialShapeDrawable.setInterpolation(Math.max(0.0f, Math.min(1.0f, f)));
            this.shapedView.invalidate();
        }
    }
}
