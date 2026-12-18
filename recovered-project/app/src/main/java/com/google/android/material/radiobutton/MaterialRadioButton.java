package com.google.android.material.radiobutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MaterialRadioButton extends AppCompatRadioButton {
    private static final int DEF_STYLE_RES = R.style.Widget_MaterialComponents_CompoundButton_RadioButton;
    private static final int[][] ENABLED_CHECKED_STATES = {new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private ColorStateList materialThemeColorsTintList;
    private boolean useMaterialThemeColors;

    public MaterialRadioButton(Context context) {
        this(context, null);
    }

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.turbr00t.idm.R.attr.radioButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialRadioButton(Context context, AttributeSet attributeSet, int i2) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i2, r4), attributeSet, i2);
        int i3 = DEF_STYLE_RES;
        Context context2 = getContext();
        TypedArray obtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R.styleable.MaterialRadioButton, i2, i3, new int[0]);
        int i4 = R.styleable.MaterialRadioButton_buttonTint;
        if (obtainStyledAttributes.hasValue(i4)) {
            setButtonTintList(MaterialResources.getColorStateList(context2, obtainStyledAttributes, i4));
        }
        int i5 = R.styleable.MaterialRadioButton_rippleColor;
        if (obtainStyledAttributes.hasValue(i5)) {
            setRippleColor(MaterialResources.getColorStateList(context2, obtainStyledAttributes, i5));
        }
        this.useMaterialThemeColors = obtainStyledAttributes.getBoolean(R.styleable.MaterialRadioButton_useMaterialThemeColors, false);
        obtainStyledAttributes.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        ColorStateList colorStateList = this.materialThemeColorsTintList;
        if (colorStateList != null) {
            return colorStateList;
        }
        int color = MaterialColors.getColor(this, com.turbr00t.idm.R.attr.colorControlActivated);
        int color2 = MaterialColors.getColor(this, R.attr.colorOnSurface);
        int color3 = MaterialColors.getColor(this, R.attr.colorSurface);
        int[][] iArr = ENABLED_CHECKED_STATES;
        int[] iArr2 = new int[iArr.length];
        iArr2[0] = MaterialColors.layer(color3, color, 1.0f);
        iArr2[1] = MaterialColors.layer(color3, color2, 0.54f);
        iArr2[2] = MaterialColors.layer(color3, color2, 0.38f);
        iArr2[3] = MaterialColors.layer(color3, color2, 0.38f);
        ColorStateList colorStateList2 = new ColorStateList(iArr, iArr2);
        this.materialThemeColorsTintList = colorStateList2;
        return colorStateList2;
    }

    private void setRippleColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            Drawable background = getBackground();
            if (background instanceof DrawableWrapper) {
                background = ((DrawableWrapper) background).getDrawable();
            }
            if (background instanceof RippleDrawable) {
                ((RippleDrawable) background).setColor(colorStateList);
            }
        }
    }

    public boolean isUseMaterialThemeColors() {
        return this.useMaterialThemeColors;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.useMaterialThemeColors && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.useMaterialThemeColors = z;
        setButtonTintList(z ? getMaterialThemeColorsTintList() : null);
    }
}
