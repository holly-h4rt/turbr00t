package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import i.bo;
import i.fs2;
import i.m02;
import i.vm1;
import i.zh1;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Carousel extends MotionHelper {
    public MotionLayout O;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public float f636;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public int f637;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public int f638;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public int f639;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f640;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public boolean f641;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f642;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public int f643;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public float f644;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f645;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f646;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final ArrayList f647;

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f647 = new ArrayList();
        this.f645 = 0;
        this.f646 = -1;
        this.f641 = false;
        this.f642 = -1;
        this.f639 = -1;
        this.f640 = -1;
        this.f643 = -1;
        this.f644 = 0.9f;
        this.f637 = 4;
        this.f638 = 1;
        this.f636 = 2.0f;
        new zh1(this, 3);
        m2127(context, attributeSet);
    }

    public Carousel(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f647 = new ArrayList();
        this.f645 = 0;
        this.f646 = -1;
        this.f641 = false;
        this.f642 = -1;
        this.f639 = -1;
        this.f640 = -1;
        this.f643 = -1;
        this.f644 = 0.9f;
        this.f637 = 4;
        this.f638 = 1;
        this.f636 = 2.0f;
        new zh1(this, 3);
        m2127(context, attributeSet);
    }

    public int getCount() {
        return 0;
    }

    public int getCurrentIndex() {
        return this.f645;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        fs2 fs2Var;
        fs2 fs2Var2;
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            ArrayList arrayList = this.f647;
            arrayList.clear();
            for (int i2 = 0; i2 < this.f872; i2++) {
                arrayList.add(motionLayout.getViewById(this.f871[i2]));
            }
            this.O = motionLayout;
            if (this.f638 == 2) {
                vm1 m2164 = motionLayout.m2164(this.f639);
                if (m2164 != null && (fs2Var2 = m2164.f15356) != null) {
                    fs2Var2.f5758 = 5;
                }
                vm1 m21642 = this.O.m2164(this.f642);
                if (m21642 == null || (fs2Var = m21642.f15356) == null) {
                    return;
                }
                fs2Var.f5758 = 5;
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f647.clear();
    }

    public void setAdapter(bo boVar) {
    }

    public void setInfinite(boolean z) {
        this.f641 = z;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m2127(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9300);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 3) {
                    this.f646 = obtainStyledAttributes.getResourceId(index, this.f646);
                } else if (index == 1) {
                    this.f642 = obtainStyledAttributes.getResourceId(index, this.f642);
                } else if (index == 4) {
                    this.f639 = obtainStyledAttributes.getResourceId(index, this.f639);
                } else if (index == 2) {
                    this.f637 = obtainStyledAttributes.getInt(index, this.f637);
                } else if (index == 7) {
                    this.f640 = obtainStyledAttributes.getResourceId(index, this.f640);
                } else if (index == 6) {
                    this.f643 = obtainStyledAttributes.getResourceId(index, this.f643);
                } else if (index == 9) {
                    this.f644 = obtainStyledAttributes.getFloat(index, this.f644);
                } else if (index == 8) {
                    this.f638 = obtainStyledAttributes.getInt(index, this.f638);
                } else if (index == 10) {
                    this.f636 = obtainStyledAttributes.getFloat(index, this.f636);
                } else if (index == 5) {
                    this.f641 = obtainStyledAttributes.getBoolean(index, this.f641);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, i.rm1
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo2128(int i2) {
        int i3;
        int i4 = this.f645;
        if (i2 != this.f643) {
            if (i2 == this.f640) {
                i3 = i4 - 1;
            }
            throw null;
        }
        i3 = i4 + 1;
        this.f645 = i3;
        throw null;
    }
}
