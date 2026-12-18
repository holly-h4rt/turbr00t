package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.VirtualLayout;
import i.i93;
import i.kt0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MotionPlaceholder extends VirtualLayout {
    public MotionPlaceholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MotionPlaceholder(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onMeasure(int i2, int i3) {
        mo2132(null, i2, i3);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* renamed from: ۦۖۖ */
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

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۚ */
    public final void mo2130(AttributeSet attributeSet) {
        super.mo2130(attributeSet);
        this.f873 = new i93();
        m2191();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void mo2154(kt0 kt0Var, SparseArray sparseArray) {
    }
}
