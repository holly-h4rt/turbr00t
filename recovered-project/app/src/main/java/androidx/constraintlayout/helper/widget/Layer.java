package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import i.dw;
import i.m02;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Layer extends ConstraintHelper {
    public float O;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public boolean f676;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public float f677;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public float f678;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public float f679;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public float f680;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public float f681;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public float f682;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final boolean f683;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public View[] f684;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public float f685;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public float f686;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public float f687;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public float f688;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public float f689;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public ConstraintLayout f690;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public float f691;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public boolean f692;

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f687 = Float.NaN;
        this.f685 = Float.NaN;
        this.f686 = Float.NaN;
        this.f691 = 1.0f;
        this.f688 = 1.0f;
        this.O = Float.NaN;
        this.f689 = Float.NaN;
        this.f681 = Float.NaN;
        this.f682 = Float.NaN;
        this.f679 = Float.NaN;
        this.f680 = Float.NaN;
        this.f683 = true;
        this.f684 = null;
        this.f677 = 0.0f;
        this.f678 = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f687 = Float.NaN;
        this.f685 = Float.NaN;
        this.f686 = Float.NaN;
        this.f691 = 1.0f;
        this.f688 = 1.0f;
        this.O = Float.NaN;
        this.f689 = Float.NaN;
        this.f681 = Float.NaN;
        this.f682 = Float.NaN;
        this.f679 = Float.NaN;
        this.f680 = Float.NaN;
        this.f683 = true;
        this.f684 = null;
        this.f677 = 0.0f;
        this.f678 = 0.0f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f690 = (ConstraintLayout) getParent();
        if (this.f676 || this.f692) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i2 = 0; i2 < this.f872; i2++) {
                View viewById = this.f690.getViewById(this.f871[i2]);
                if (viewById != null) {
                    if (this.f676) {
                        viewById.setVisibility(visibility);
                    }
                    if (this.f692 && elevation > 0.0f) {
                        viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        m2192();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.f687 = f;
        m2151();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.f685 = f;
        m2151();
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this.f686 = f;
        m2151();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.f691 = f;
        m2151();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.f688 = f;
        m2151();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.f677 = f;
        m2151();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.f678 = f;
        m2151();
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        m2192();
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m2146() {
        if (this.f690 != null) {
            if (this.f683 || Float.isNaN(this.O) || Float.isNaN(this.f689)) {
                if (!Float.isNaN(this.f687) && !Float.isNaN(this.f685)) {
                    this.f689 = this.f685;
                    this.O = this.f687;
                    return;
                }
                View[] m2196 = m2196(this.f690);
                int left = m2196[0].getLeft();
                int top = m2196[0].getTop();
                int right = m2196[0].getRight();
                int bottom = m2196[0].getBottom();
                for (int i2 = 0; i2 < this.f872; i2++) {
                    View view = m2196[i2];
                    left = Math.min(left, view.getLeft());
                    top = Math.min(top, view.getTop());
                    right = Math.max(right, view.getRight());
                    bottom = Math.max(bottom, view.getBottom());
                }
                this.f681 = right;
                this.f682 = bottom;
                this.f679 = left;
                this.f680 = top;
                this.O = Float.isNaN(this.f687) ? (left + right) / 2 : this.f687;
                this.f689 = Float.isNaN(this.f685) ? (top + bottom) / 2 : this.f685;
            }
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m2147() {
        int i2;
        if (this.f690 == null || (i2 = this.f872) == 0) {
            return;
        }
        View[] viewArr = this.f684;
        if (viewArr == null || viewArr.length != i2) {
            this.f684 = new View[i2];
        }
        for (int i3 = 0; i3 < this.f872; i3++) {
            this.f684[i3] = this.f690.getViewById(this.f871[i3]);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void mo2148() {
        m2147();
        this.O = Float.NaN;
        this.f689 = Float.NaN;
        dw dwVar = ((ConstraintLayout.LayoutParams) getLayoutParams()).f935;
        dwVar.m4975(0);
        dwVar.m4978(0);
        m2146();
        layout(((int) this.f679) - getPaddingLeft(), ((int) this.f680) - getPaddingTop(), getPaddingRight() + ((int) this.f681), getPaddingBottom() + ((int) this.f682));
        m2151();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۚ */
    public final void mo2130(AttributeSet attributeSet) {
        super.mo2130(attributeSet);
        this.f868 = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m02.f9301);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 6) {
                    this.f676 = true;
                } else if (index == 22) {
                    this.f692 = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void mo2149(ConstraintLayout constraintLayout) {
        this.f690 = constraintLayout;
        float rotation = getRotation();
        if (rotation == 0.0f && Float.isNaN(this.f686)) {
            return;
        }
        this.f686 = rotation;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void mo2150(ConstraintLayout constraintLayout) {
        m2193(constraintLayout);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m2151() {
        if (this.f690 != null) {
            if (this.f684 == null) {
                m2147();
            }
            m2146();
            double radians = Float.isNaN(this.f686) ? 0.0d : Math.toRadians(this.f686);
            float sin = (float) Math.sin(radians);
            float cos = (float) Math.cos(radians);
            float f = this.f691;
            float f2 = f * cos;
            float f3 = this.f688;
            float f4 = (-f3) * sin;
            float f5 = f * sin;
            float f6 = f3 * cos;
            for (int i2 = 0; i2 < this.f872; i2++) {
                View view = this.f684[i2];
                int right = (view.getRight() + view.getLeft()) / 2;
                int bottom = (view.getBottom() + view.getTop()) / 2;
                float f7 = right - this.O;
                float f8 = bottom - this.f689;
                float f9 = (((f4 * f8) + (f2 * f7)) - f7) + this.f677;
                float f10 = (((f6 * f8) + (f7 * f5)) - f8) + this.f678;
                view.setTranslationX(f9);
                view.setTranslationY(f10);
                view.setScaleY(this.f688);
                view.setScaleX(this.f691);
                if (!Float.isNaN(this.f686)) {
                    view.setRotation(this.f686);
                }
            }
        }
    }
}
