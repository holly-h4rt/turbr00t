package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import i.i93;
import i.m02;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class VirtualLayout extends ConstraintHelper {

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f967;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f968;

    public VirtualLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VirtualLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f968 || this.f967) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i2 = 0; i2 < this.f872; i2++) {
                    View viewById = constraintLayout.getViewById(this.f871[i2]);
                    if (viewById != null) {
                        if (this.f968) {
                            viewById.setVisibility(visibility);
                        }
                        if (this.f967 && elevation > 0.0f) {
                            viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                        }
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
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        m2192();
    }

    /* renamed from: ۦۖۖ */
    public void mo2132(i93 i93Var, int i2, int i3) {
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۚ */
    public void mo2130(AttributeSet attributeSet) {
        super.mo2130(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m02.f9301);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 6) {
                    this.f968 = true;
                } else if (index == 22) {
                    this.f967 = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۦ */
    public final void mo2150(ConstraintLayout constraintLayout) {
        m2193(constraintLayout);
    }
}
