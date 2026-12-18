package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.d;
import i.dw;
import i.i93;
import i.kt0;
import i.m02;
import i.vl0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Flow extends VirtualLayout {

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public vl0 f659;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onMeasure(int i2, int i3) {
        mo2132(this.f659, i2, i3);
    }

    public void setFirstHorizontalBias(float f) {
        this.f659.f15310 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i2) {
        this.f659.f15289 = i2;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.f659.f15307 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i2) {
        this.f659.f15292 = i2;
        requestLayout();
    }

    public void setHorizontalAlign(int i2) {
        this.f659.f15303 = i2;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.f659.f15291 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i2) {
        this.f659.f15312 = i2;
        requestLayout();
    }

    public void setHorizontalStyle(int i2) {
        this.f659.f15294 = i2;
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.f659.f15308 = f;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i2) {
        this.f659.f15293 = i2;
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.f659.f15311 = f;
        requestLayout();
    }

    public void setLastVerticalStyle(int i2) {
        this.f659.f15290 = i2;
        requestLayout();
    }

    public void setMaxElementsWrap(int i2) {
        this.f659.f15305 = i2;
        requestLayout();
    }

    public void setOrientation(int i2) {
        this.f659.f15296 = i2;
        requestLayout();
    }

    public void setPadding(int i2) {
        vl0 vl0Var = this.f659;
        vl0Var.f7116 = i2;
        vl0Var.f7112 = i2;
        vl0Var.f7113 = i2;
        vl0Var.f7110 = i2;
        requestLayout();
    }

    public void setPaddingBottom(int i2) {
        this.f659.f7112 = i2;
        requestLayout();
    }

    public void setPaddingLeft(int i2) {
        this.f659.f7111 = i2;
        requestLayout();
    }

    public void setPaddingRight(int i2) {
        this.f659.f7115 = i2;
        requestLayout();
    }

    public void setPaddingTop(int i2) {
        this.f659.f7116 = i2;
        requestLayout();
    }

    public void setVerticalAlign(int i2) {
        this.f659.f15306 = i2;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.f659.f15309 = f;
        requestLayout();
    }

    public void setVerticalGap(int i2) {
        this.f659.f15302 = i2;
        requestLayout();
    }

    public void setVerticalStyle(int i2) {
        this.f659.f15288 = i2;
        requestLayout();
    }

    public void setWrapMode(int i2) {
        this.f659.f15304 = i2;
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void mo2132(i93 i93Var, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i93Var == null) {
            setMeasuredDimension(0, 0);
        } else {
            i93Var.mo6079(mode, size, mode2, size2);
            setMeasuredDimension(i93Var.f7107, i93Var.f7106);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void mo2133(dw dwVar, boolean z) {
        vl0 vl0Var = this.f659;
        int i2 = vl0Var.f7113;
        if (i2 > 0 || vl0Var.f7110 > 0) {
            if (z) {
                vl0Var.f7111 = vl0Var.f7110;
            } else {
                vl0Var.f7111 = i2;
                i2 = vl0Var.f7110;
            }
            vl0Var.f7115 = i2;
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۚ */
    public final void mo2130(AttributeSet attributeSet) {
        vl0 vl0Var;
        int dimensionPixelSize;
        vl0 vl0Var2;
        int dimensionPixelSize2;
        super.mo2130(attributeSet);
        this.f659 = new vl0();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m02.f9301);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 0) {
                    this.f659.f15296 = obtainStyledAttributes.getInt(index, 0);
                } else {
                    if (index == 1) {
                        vl0Var2 = this.f659;
                        dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                        vl0Var2.f7116 = dimensionPixelSize2;
                        vl0Var2.f7112 = dimensionPixelSize2;
                        vl0Var2.f7113 = dimensionPixelSize2;
                    } else {
                        if (index == 18) {
                            vl0Var = this.f659;
                            dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                            vl0Var.f7113 = dimensionPixelSize;
                            vl0Var.f7111 = dimensionPixelSize;
                        } else if (index == 19) {
                            vl0Var2 = this.f659;
                            dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                        } else if (index == 2) {
                            this.f659.f7111 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                        } else if (index == 3) {
                            this.f659.f7116 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                        } else if (index == 4) {
                            vl0Var = this.f659;
                            dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                        } else if (index == 5) {
                            this.f659.f7112 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                        } else if (index == 54) {
                            this.f659.f15304 = obtainStyledAttributes.getInt(index, 0);
                        } else if (index == 44) {
                            this.f659.f15294 = obtainStyledAttributes.getInt(index, 0);
                        } else if (index == 53) {
                            this.f659.f15288 = obtainStyledAttributes.getInt(index, 0);
                        } else if (index == 38) {
                            this.f659.f15289 = obtainStyledAttributes.getInt(index, 0);
                        } else if (index == 46) {
                            this.f659.f15293 = obtainStyledAttributes.getInt(index, 0);
                        } else if (index == 40) {
                            this.f659.f15292 = obtainStyledAttributes.getInt(index, 0);
                        } else if (index == 48) {
                            this.f659.f15290 = obtainStyledAttributes.getInt(index, 0);
                        } else if (index == 42) {
                            this.f659.f15291 = obtainStyledAttributes.getFloat(index, 0.5f);
                        } else if (index == 37) {
                            this.f659.f15310 = obtainStyledAttributes.getFloat(index, 0.5f);
                        } else if (index == 45) {
                            this.f659.f15308 = obtainStyledAttributes.getFloat(index, 0.5f);
                        } else if (index == 39) {
                            this.f659.f15307 = obtainStyledAttributes.getFloat(index, 0.5f);
                        } else if (index == 47) {
                            this.f659.f15311 = obtainStyledAttributes.getFloat(index, 0.5f);
                        } else if (index == 51) {
                            this.f659.f15309 = obtainStyledAttributes.getFloat(index, 0.5f);
                        } else if (index == 41) {
                            this.f659.f15303 = obtainStyledAttributes.getInt(index, 2);
                        } else if (index == 50) {
                            this.f659.f15306 = obtainStyledAttributes.getInt(index, 2);
                        } else if (index == 43) {
                            this.f659.f15312 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                        } else if (index == 52) {
                            this.f659.f15302 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                        } else if (index == 49) {
                            this.f659.f15305 = obtainStyledAttributes.getInt(index, -1);
                        }
                        vl0Var.f7115 = dimensionPixelSize;
                    }
                    vl0Var2.f7110 = dimensionPixelSize2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f873 = this.f659;
        m2191();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void mo2134(d dVar, kt0 kt0Var, Constraints.LayoutParams layoutParams, SparseArray sparseArray) {
        super.mo2134(dVar, kt0Var, layoutParams, sparseArray);
        if (kt0Var instanceof vl0) {
            vl0 vl0Var = (vl0) kt0Var;
            int i2 = layoutParams.f918;
            if (i2 != -1) {
                vl0Var.f15296 = i2;
            }
        }
    }
}
