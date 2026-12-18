package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import i.le2;
import i.m02;
import i.me2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ReactiveGuide extends View implements le2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f963;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f964;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f965;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f966;

    public ReactiveGuide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f963 = -1;
        this.f964 = false;
        this.f966 = 0;
        this.f965 = true;
        super.setVisibility(8);
        m2204(attributeSet);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f963 = -1;
        this.f964 = false;
        this.f966 = 0;
        this.f965 = true;
        super.setVisibility(8);
        m2204(attributeSet);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    public int getApplyToConstraintSetId() {
        return this.f966;
    }

    public int getAttributeId() {
        return this.f963;
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    public void setAnimateChange(boolean z) {
        this.f964 = z;
    }

    public void setApplyToConstraintSetId(int i2) {
        this.f966 = i2;
    }

    public void setAttributeId(int i2) {
        HashSet hashSet;
        me2 sharedValues = ConstraintLayout.getSharedValues();
        int i3 = this.f963;
        if (i3 != -1 && (hashSet = (HashSet) sharedValues.f9577.get(Integer.valueOf(i3))) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                le2 le2Var = (le2) weakReference.get();
                if (le2Var == null || le2Var == this) {
                    arrayList.add(weakReference);
                }
            }
            hashSet.removeAll(arrayList);
        }
        this.f963 = i2;
        if (i2 != -1) {
            sharedValues.m7214(i2, this);
        }
    }

    public void setGuidelineBegin(int i2) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f894 = i2;
        setLayoutParams(layoutParams);
    }

    public void setGuidelineEnd(int i2) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f893 = i2;
        setLayoutParams(layoutParams);
    }

    public void setGuidelinePercent(float f) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f895 = f;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2204(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m02.f9294);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 3) {
                    this.f963 = obtainStyledAttributes.getResourceId(index, this.f963);
                } else if (index == 0) {
                    this.f964 = obtainStyledAttributes.getBoolean(index, this.f964);
                } else if (index == 2) {
                    this.f966 = obtainStyledAttributes.getResourceId(index, this.f966);
                } else if (index == 1) {
                    this.f965 = obtainStyledAttributes.getBoolean(index, this.f965);
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f963 != -1) {
            ConstraintLayout.getSharedValues().m7214(this.f963, this);
        }
    }
}
