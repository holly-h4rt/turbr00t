package com.google.android.material.dockedtoolbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.TintTypedArray;
import androidx.coordinatorlayout.widget.d;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import i.ac3;
import i.j21;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class DockedToolbarLayout extends FrameLayout {
    private static final int DEF_STYLE_RES = R.style.Widget_Material3_DockedToolbar;
    private static final String TAG = "DockedToolbarLayout";
    private Boolean paddingBottomSystemWindowInsets;
    private Boolean paddingTopSystemWindowInsets;

    public DockedToolbarLayout(Context context) {
        this(context, null);
    }

    public DockedToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.dockedToolbarStyle);
    }

    public DockedToolbarLayout(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, DEF_STYLE_RES);
    }

    public DockedToolbarLayout(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i2, i3), attributeSet, i2);
        Context context2 = getContext();
        TintTypedArray obtainTintedStyledAttributes = ThemeEnforcement.obtainTintedStyledAttributes(context2, attributeSet, R.styleable.DockedToolbar, i2, i3, new int[0]);
        int i4 = R.styleable.DockedToolbar_backgroundTint;
        if (obtainTintedStyledAttributes.hasValue(i4)) {
            int color = obtainTintedStyledAttributes.getColor(i4, 0);
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(ShapeAppearanceModel.builder(context2, attributeSet, i2, i3).build());
            materialShapeDrawable.setFillColor(ColorStateList.valueOf(color));
            setBackground(materialShapeDrawable);
        }
        int i5 = R.styleable.DockedToolbar_paddingTopSystemWindowInsets;
        if (obtainTintedStyledAttributes.hasValue(i5)) {
            this.paddingTopSystemWindowInsets = Boolean.valueOf(obtainTintedStyledAttributes.getBoolean(i5, true));
        }
        int i6 = R.styleable.DockedToolbar_paddingBottomSystemWindowInsets;
        if (obtainTintedStyledAttributes.hasValue(i6)) {
            this.paddingBottomSystemWindowInsets = Boolean.valueOf(obtainTintedStyledAttributes.getBoolean(i6, true));
        }
        ViewUtils.doOnApplyWindowInsets(this, new ViewUtils.OnApplyWindowInsetsListener() { // from class: com.google.android.material.dockedtoolbar.DockedToolbarLayout.1
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            public ac3 onApplyWindowInsets(View view, ac3 ac3Var, ViewUtils.RelativePadding relativePadding) {
                if (DockedToolbarLayout.this.paddingTopSystemWindowInsets == null || DockedToolbarLayout.this.paddingBottomSystemWindowInsets == null || DockedToolbarLayout.this.paddingTopSystemWindowInsets.booleanValue() || DockedToolbarLayout.this.paddingBottomSystemWindowInsets.booleanValue()) {
                    j21 mo8815 = ac3Var.f2670.mo8815(655);
                    int i7 = mo8815.f7522;
                    int i8 = mo8815.f7523;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    int i9 = (DockedToolbarLayout.this.hasGravity(layoutParams, 48) && DockedToolbarLayout.this.paddingTopSystemWindowInsets == null && DockedToolbarLayout.this.getFitsSystemWindows()) ? i8 : 0;
                    int i10 = (DockedToolbarLayout.this.hasGravity(layoutParams, 80) && DockedToolbarLayout.this.paddingBottomSystemWindowInsets == null && DockedToolbarLayout.this.getFitsSystemWindows()) ? i7 : 0;
                    if (DockedToolbarLayout.this.paddingBottomSystemWindowInsets != null) {
                        if (!DockedToolbarLayout.this.paddingBottomSystemWindowInsets.booleanValue()) {
                            i7 = 0;
                        }
                        i10 = i7;
                    }
                    if (DockedToolbarLayout.this.paddingTopSystemWindowInsets != null) {
                        if (!DockedToolbarLayout.this.paddingTopSystemWindowInsets.booleanValue()) {
                            i8 = 0;
                        }
                        i9 = i8;
                    }
                    relativePadding.top += i9;
                    relativePadding.bottom += i10;
                    relativePadding.applyToView(view);
                }
                return ac3Var;
            }
        });
        setImportantForAccessibility(1);
        obtainTintedStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasGravity(ViewGroup.LayoutParams layoutParams, int i2) {
        if (layoutParams instanceof d) {
            if ((((d) layoutParams).f1015 & i2) == i2) {
                return true;
            }
        } else if ((layoutParams instanceof FrameLayout.LayoutParams) && (((FrameLayout.LayoutParams) layoutParams).gravity & i2) == i2) {
            return true;
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (View.MeasureSpec.getMode(i3) != 1073741824) {
            int childCount = getChildCount();
            int max = Math.max(getMeasuredHeight(), getPaddingBottom() + getPaddingTop() + getSuggestedMinimumHeight());
            for (int i4 = 0; i4 < childCount; i4++) {
                measureChild(getChildAt(i4), i2, View.MeasureSpec.makeMeasureSpec(max, 1073741824));
            }
            setMeasuredDimension(getMeasuredWidth(), max);
        }
    }
}
