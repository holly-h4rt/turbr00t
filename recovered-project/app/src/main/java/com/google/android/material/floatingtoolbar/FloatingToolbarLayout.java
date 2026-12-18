package com.google.android.material.floatingtoolbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import i.ac3;
import i.i63;
import i.j21;
import i.tr1;
import i.u53;
import i.z53;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FloatingToolbarLayout extends FrameLayout {
    private static final int DEF_STYLE_RES = R.style.Widget_Material3_FloatingToolbar;
    private static final String TAG = "FloatingToolbarLayout";
    private int bottomMarginWindowInset;
    private int leftMarginWindowInset;
    private boolean marginBottomSystemWindowInsets;
    private boolean marginLeftSystemWindowInsets;
    private boolean marginRightSystemWindowInsets;
    private boolean marginTopSystemWindowInsets;
    private Rect originalMargins;
    private int rightMarginWindowInset;
    private int topMarginWindowInset;

    public FloatingToolbarLayout(Context context) {
        this(context, null);
    }

    public FloatingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.floatingToolbarStyle);
    }

    public FloatingToolbarLayout(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, DEF_STYLE_RES);
    }

    public FloatingToolbarLayout(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i2, i3), attributeSet, i2);
        Context context2 = getContext();
        TintTypedArray obtainTintedStyledAttributes = ThemeEnforcement.obtainTintedStyledAttributes(context2, attributeSet, R.styleable.FloatingToolbar, i2, i3, new int[0]);
        int i4 = R.styleable.FloatingToolbar_backgroundTint;
        if (obtainTintedStyledAttributes.hasValue(i4)) {
            int color = obtainTintedStyledAttributes.getColor(i4, 0);
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(ShapeAppearanceModel.builder(context2, attributeSet, i2, i3).build());
            materialShapeDrawable.setFillColor(ColorStateList.valueOf(color));
            setBackground(materialShapeDrawable);
        }
        this.marginLeftSystemWindowInsets = obtainTintedStyledAttributes.getBoolean(R.styleable.FloatingToolbar_marginLeftSystemWindowInsets, true);
        this.marginTopSystemWindowInsets = obtainTintedStyledAttributes.getBoolean(R.styleable.FloatingToolbar_marginTopSystemWindowInsets, false);
        this.marginRightSystemWindowInsets = obtainTintedStyledAttributes.getBoolean(R.styleable.FloatingToolbar_marginRightSystemWindowInsets, true);
        this.marginBottomSystemWindowInsets = obtainTintedStyledAttributes.getBoolean(R.styleable.FloatingToolbar_marginBottomSystemWindowInsets, true);
        tr1 tr1Var = new tr1() { // from class: com.google.android.material.floatingtoolbar.FloatingToolbarLayout.1
            @Override // i.tr1
            public ac3 onApplyWindowInsets(View view, ac3 ac3Var) {
                if (FloatingToolbarLayout.this.marginLeftSystemWindowInsets || FloatingToolbarLayout.this.marginRightSystemWindowInsets || FloatingToolbarLayout.this.marginTopSystemWindowInsets || FloatingToolbarLayout.this.marginBottomSystemWindowInsets) {
                    j21 mo8815 = ac3Var.f2670.mo8815(655);
                    FloatingToolbarLayout.this.bottomMarginWindowInset = mo8815.f7522;
                    FloatingToolbarLayout.this.topMarginWindowInset = mo8815.f7523;
                    FloatingToolbarLayout.this.rightMarginWindowInset = mo8815.f7525;
                    FloatingToolbarLayout.this.leftMarginWindowInset = mo8815.f7524;
                    FloatingToolbarLayout.this.updateMargins();
                }
                return ac3Var;
            }
        };
        u53 u53Var = i63.f7043;
        z53.m10315(this, tr1Var);
        obtainTintedStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMargins() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Rect rect = this.originalMargins;
        if (rect != null) {
            int i2 = rect.left + (this.marginLeftSystemWindowInsets ? this.leftMarginWindowInset : 0);
            int i3 = rect.right + (this.marginRightSystemWindowInsets ? this.rightMarginWindowInset : 0);
            int i4 = rect.top + (this.marginTopSystemWindowInsets ? this.topMarginWindowInset : 0);
            int i5 = rect.bottom + (this.marginBottomSystemWindowInsets ? this.bottomMarginWindowInset : 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.bottomMargin == i5 && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3 && marginLayoutParams.topMargin == i4) {
                return;
            }
            marginLayoutParams.bottomMargin = i5;
            marginLayoutParams.leftMargin = i2;
            marginLayoutParams.rightMargin = i3;
            marginLayoutParams.topMargin = i4;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            this.originalMargins = null;
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        this.originalMargins = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        updateMargins();
    }
}
