package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import i.m02;
import i.rm1;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MotionHelper extends ConstraintHelper implements rm1 {

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f700;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public float f701;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f702;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public View[] f703;

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f702 = false;
        this.f700 = false;
        mo2130(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f702 = false;
        this.f700 = false;
        mo2130(attributeSet);
    }

    public float getProgress() {
        return this.f701;
    }

    public void setProgress(float f) {
        this.f701 = f;
        int i2 = 0;
        if (this.f872 > 0) {
            this.f703 = m2196((ConstraintLayout) getParent());
            while (i2 < this.f872) {
                View view = this.f703[i2];
                i2++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i2 < childCount) {
            viewGroup.getChildAt(i2);
            i2++;
        }
    }

    /* renamed from: ۦۖۖ */
    public void mo2152(MotionLayout motionLayout, HashMap hashMap) {
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۚ */
    public final void mo2130(AttributeSet attributeSet) {
        super.mo2130(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m02.f9314);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 1) {
                    this.f702 = obtainStyledAttributes.getBoolean(index, this.f702);
                } else if (index == 0) {
                    this.f700 = obtainStyledAttributes.getBoolean(index, this.f700);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: ۦۖ۫ */
    public void mo2128(int i2) {
    }
}
