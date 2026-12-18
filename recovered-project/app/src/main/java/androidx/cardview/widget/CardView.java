package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import i.ao;
import i.b72;
import i.l02;
import i.yn;
import i.zn;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class CardView extends FrameLayout {
    private static final int[] COLOR_BACKGROUND_ATTR = {R.attr.colorBackground};
    private static final ao IMPL = new Object();
    private final zn mCardViewDelegate;
    private boolean mCompatPadding;
    final Rect mContentPadding;
    private boolean mPreventCornerOverlap;
    final Rect mShadowBounds;
    int mUserSetMinHeight;
    int mUserSetMinWidth;

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.turbr00t.idm.R.attr.cardViewStyle);
    }

    public CardView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Resources resources;
        int i3;
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.mContentPadding = rect;
        this.mShadowBounds = new Rect();
        a aVar = new a(this);
        this.mCardViewDelegate = aVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l02.f8734, i2, com.turbr00t.idm.R.style.CardView);
        if (obtainStyledAttributes.hasValue(2)) {
            valueOf = obtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(COLOR_BACKGROUND_ATTR);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                resources = getResources();
                i3 = com.turbr00t.idm.R.color.cardview_light_background;
            } else {
                resources = getResources();
                i3 = com.turbr00t.idm.R.color.cardview_dark_background;
            }
            valueOf = ColorStateList.valueOf(resources.getColor(i3));
        }
        float dimension = obtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(5, 0.0f);
        this.mCompatPadding = obtainStyledAttributes.getBoolean(7, false);
        this.mPreventCornerOverlap = obtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.mUserSetMinWidth = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.mUserSetMinHeight = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        yn ynVar = (yn) IMPL;
        ynVar.getClass();
        b72 b72Var = new b72(dimension, valueOf);
        aVar.f635 = b72Var;
        setBackgroundDrawable(b72Var);
        setClipToOutline(true);
        setElevation(dimension2);
        ynVar.m10157(aVar, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        ao aoVar = IMPL;
        zn znVar = this.mCardViewDelegate;
        ((yn) aoVar).getClass();
        return ((a) znVar).f635.f3048;
    }

    public float getCardElevation() {
        ao aoVar = IMPL;
        zn znVar = this.mCardViewDelegate;
        ((yn) aoVar).getClass();
        return ((a) znVar).f634.getElevation();
    }

    public int getContentPaddingBottom() {
        return this.mContentPadding.bottom;
    }

    public int getContentPaddingLeft() {
        return this.mContentPadding.left;
    }

    public int getContentPaddingRight() {
        return this.mContentPadding.right;
    }

    public int getContentPaddingTop() {
        return this.mContentPadding.top;
    }

    public float getMaxCardElevation() {
        ao aoVar = IMPL;
        zn znVar = this.mCardViewDelegate;
        ((yn) aoVar).getClass();
        return ((a) znVar).f635.f3042;
    }

    public boolean getPreventCornerOverlap() {
        return this.mPreventCornerOverlap;
    }

    public float getRadius() {
        ao aoVar = IMPL;
        zn znVar = this.mCardViewDelegate;
        ((yn) aoVar).getClass();
        return ((a) znVar).f635.f3050;
    }

    public boolean getUseCompatPadding() {
        return this.mCompatPadding;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        ao aoVar = IMPL;
        if (!(aoVar instanceof yn)) {
            int mode = View.MeasureSpec.getMode(i2);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                zn znVar = this.mCardViewDelegate;
                ((yn) aoVar).getClass();
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(((a) znVar).f635.f3050 * 2.0f), View.MeasureSpec.getSize(i2)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i3);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                zn znVar2 = this.mCardViewDelegate;
                ((yn) aoVar).getClass();
                i3 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(((a) znVar2).f635.f3050 * 2.0f), View.MeasureSpec.getSize(i3)), mode2);
            }
        }
        super.onMeasure(i2, i3);
    }

    public void setCardBackgroundColor(int i2) {
        ao aoVar = IMPL;
        zn znVar = this.mCardViewDelegate;
        ColorStateList valueOf = ColorStateList.valueOf(i2);
        ((yn) aoVar).getClass();
        b72 b72Var = ((a) znVar).f635;
        if (valueOf == null) {
            b72Var.getClass();
            valueOf = ColorStateList.valueOf(0);
        }
        b72Var.f3048 = valueOf;
        b72Var.f3049.setColor(valueOf.getColorForState(b72Var.getState(), b72Var.f3048.getDefaultColor()));
        b72Var.invalidateSelf();
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        ao aoVar = IMPL;
        zn znVar = this.mCardViewDelegate;
        ((yn) aoVar).getClass();
        b72 b72Var = ((a) znVar).f635;
        if (colorStateList == null) {
            b72Var.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        b72Var.f3048 = colorStateList;
        b72Var.f3049.setColor(colorStateList.getColorForState(b72Var.getState(), b72Var.f3048.getDefaultColor()));
        b72Var.invalidateSelf();
    }

    public void setCardElevation(float f) {
        ao aoVar = IMPL;
        zn znVar = this.mCardViewDelegate;
        ((yn) aoVar).getClass();
        ((a) znVar).f634.setElevation(f);
    }

    public void setContentPadding(int i2, int i3, int i4, int i5) {
        this.mContentPadding.set(i2, i3, i4, i5);
        ((yn) IMPL).m10156(this.mCardViewDelegate);
    }

    public void setMaxCardElevation(float f) {
        ((yn) IMPL).m10157(this.mCardViewDelegate, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i2) {
        this.mUserSetMinHeight = i2;
        super.setMinimumHeight(i2);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i2) {
        this.mUserSetMinWidth = i2;
        super.setMinimumWidth(i2);
    }

    @Override // android.view.View
    public void setPadding(int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i2, int i3, int i4, int i5) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.mPreventCornerOverlap) {
            this.mPreventCornerOverlap = z;
            ao aoVar = IMPL;
            zn znVar = this.mCardViewDelegate;
            yn ynVar = (yn) aoVar;
            ynVar.getClass();
            ynVar.m10157(znVar, ((a) znVar).f635.f3042);
        }
    }

    public void setRadius(float f) {
        ao aoVar = IMPL;
        zn znVar = this.mCardViewDelegate;
        ((yn) aoVar).getClass();
        b72 b72Var = ((a) znVar).f635;
        if (f != b72Var.f3050) {
            b72Var.f3050 = f;
            b72Var.m3689(null);
            b72Var.invalidateSelf();
        }
    }

    public void setUseCompatPadding(boolean z) {
        if (this.mCompatPadding != z) {
            this.mCompatPadding = z;
            ao aoVar = IMPL;
            zn znVar = this.mCardViewDelegate;
            yn ynVar = (yn) aoVar;
            ynVar.getClass();
            ynVar.m10157(znVar, ((a) znVar).f635.f3042);
        }
    }
}
