package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import i.jw0;
import i.kv;
import i.m02;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Constraints extends ViewGroup {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public e f945;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class LayoutParams extends ConstraintLayout.LayoutParams {

        /* renamed from: ۦۙۖ, reason: contains not printable characters */
        public final float f946;

        /* renamed from: ۦۙۗ, reason: contains not printable characters */
        public final float f947;

        /* renamed from: ۦۙۘ, reason: contains not printable characters */
        public final float f948;

        /* renamed from: ۦۙۙ, reason: contains not printable characters */
        public final boolean f949;

        /* renamed from: ۦۙۚ, reason: contains not printable characters */
        public final float f950;

        /* renamed from: ۦۚ۟, reason: contains not printable characters */
        public final float f951;

        /* renamed from: ۦۚۤ, reason: contains not printable characters */
        public final float f952;

        /* renamed from: ۦۚۥ, reason: contains not printable characters */
        public final float f953;

        /* renamed from: ۦۚۦ, reason: contains not printable characters */
        public final float f954;

        /* renamed from: ۦۚۧ, reason: contains not printable characters */
        public final float f955;

        /* renamed from: ۦۚۨ, reason: contains not printable characters */
        public final float f956;

        /* renamed from: ۦۚ۫, reason: contains not printable characters */
        public final float f957;

        /* renamed from: ۦۚ۬, reason: contains not printable characters */
        public final float f958;

        public LayoutParams() {
            super(-2, -2);
            this.f946 = 1.0f;
            this.f949 = false;
            this.f950 = 0.0f;
            this.f947 = 0.0f;
            this.f948 = 0.0f;
            this.f958 = 0.0f;
            this.f954 = 1.0f;
            this.f955 = 1.0f;
            this.f952 = 0.0f;
            this.f953 = 0.0f;
            this.f957 = 0.0f;
            this.f956 = 0.0f;
            this.f951 = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f946 = 1.0f;
            this.f949 = false;
            this.f950 = 0.0f;
            this.f947 = 0.0f;
            this.f948 = 0.0f;
            this.f958 = 0.0f;
            this.f954 = 1.0f;
            this.f955 = 1.0f;
            this.f952 = 0.0f;
            this.f953 = 0.0f;
            this.f957 = 0.0f;
            this.f956 = 0.0f;
            this.f951 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9297);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 15) {
                    this.f946 = obtainStyledAttributes.getFloat(index, this.f946);
                } else if (index == 28) {
                    this.f950 = obtainStyledAttributes.getFloat(index, this.f950);
                    this.f949 = true;
                } else if (index == 23) {
                    this.f948 = obtainStyledAttributes.getFloat(index, this.f948);
                } else if (index == 24) {
                    this.f958 = obtainStyledAttributes.getFloat(index, this.f958);
                } else if (index == 22) {
                    this.f947 = obtainStyledAttributes.getFloat(index, this.f947);
                } else if (index == 20) {
                    this.f954 = obtainStyledAttributes.getFloat(index, this.f954);
                } else if (index == 21) {
                    this.f955 = obtainStyledAttributes.getFloat(index, this.f955);
                } else if (index == 16) {
                    this.f952 = obtainStyledAttributes.getFloat(index, this.f952);
                } else if (index == 17) {
                    this.f953 = obtainStyledAttributes.getFloat(index, this.f953);
                } else if (index == 18) {
                    this.f957 = obtainStyledAttributes.getFloat(index, this.f957);
                } else if (index == 19) {
                    this.f956 = obtainStyledAttributes.getFloat(index, this.f956);
                } else if (index == 27) {
                    this.f951 = obtainStyledAttributes.getFloat(index, this.f951);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public e getConstraintSet() {
        e eVar = this.f945;
        if (eVar == null) {
            eVar = new e();
            this.f945 = eVar;
        }
        int childCount = getChildCount();
        HashMap hashMap = eVar.f992;
        hashMap.clear();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (eVar.f990 && id == -1) {
                jw0.m6363("All children of ConstraintLayout must have ids to use ConstraintSet");
                return null;
            }
            if (!hashMap.containsKey(Integer.valueOf(id))) {
                hashMap.put(Integer.valueOf(id), new d());
            }
            d dVar = (d) hashMap.get(Integer.valueOf(id));
            if (dVar != null) {
                if (childAt instanceof ConstraintHelper) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) childAt;
                    kv kvVar = dVar.f978;
                    dVar.m2207(id, layoutParams);
                    if (constraintHelper instanceof Barrier) {
                        kvVar.f8678 = 1;
                        Barrier barrier = (Barrier) constraintHelper;
                        kvVar.f8679 = barrier.getType();
                        kvVar.f8681 = barrier.getReferencedIds();
                        kvVar.f8680 = barrier.getMargin();
                    }
                }
                dVar.m2207(id, layoutParams);
            }
        }
        return this.f945;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
    }
}
