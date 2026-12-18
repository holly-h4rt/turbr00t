package i;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pm1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f11751;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f11752;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ MotionLayout f11754;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ew f11756 = new ew();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ew f11755 = new ew();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public androidx.constraintlayout.widget.e f11757 = null;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public androidx.constraintlayout.widget.e f11753 = null;

    public pm1(MotionLayout motionLayout) {
        this.f11754 = motionLayout;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static dw m8225(ew ewVar, View view) {
        if (ewVar.f4697 == view) {
            return ewVar;
        }
        ArrayList arrayList = ewVar.f5226;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            dw dwVar = (dw) arrayList.get(i2);
            if (dwVar.f4697 == view) {
                return dwVar;
            }
        }
        return null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m8226(ew ewVar, ew ewVar2) {
        ArrayList arrayList = ewVar.f5226;
        HashMap hashMap = new HashMap();
        hashMap.put(ewVar, ewVar2);
        ewVar2.f5226.clear();
        ewVar2.mo4952(ewVar, hashMap);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            dw dwVar = (dw) it.next();
            dw ggVar = dwVar instanceof gg ? new gg() : dwVar instanceof ps0 ? new ps0() : dwVar instanceof vl0 ? new vl0() : dwVar instanceof kv1 ? new i93() : dwVar instanceof kt0 ? new kt0() : new dw();
            ewVar2.f5226.add(ggVar);
            dw dwVar2 = ggVar.f4672;
            if (dwVar2 != null) {
                ((ew) dwVar2).f5226.remove(ggVar);
                ggVar.mo4962();
            }
            ggVar.f4672 = ewVar2;
            hashMap.put(dwVar, ggVar);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            dw dwVar3 = (dw) it2.next();
            ((dw) hashMap.get(dwVar3)).mo4952(dwVar3, hashMap);
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m8227(androidx.constraintlayout.widget.e eVar, androidx.constraintlayout.widget.e eVar2) {
        ew ewVar;
        ew ewVar2;
        ew ewVar3;
        ew ewVar4;
        this.f11757 = eVar;
        this.f11753 = eVar2;
        this.f11756 = new ew();
        this.f11755 = new ew();
        ew ewVar5 = this.f11756;
        MotionLayout motionLayout = this.f11754;
        ewVar = ((ConstraintLayout) motionLayout).mLayoutWidget;
        sg sgVar = ewVar.f5242;
        ewVar5.f5242 = sgVar;
        ewVar5.f5245.f3545 = sgVar;
        ew ewVar6 = this.f11755;
        ewVar2 = ((ConstraintLayout) motionLayout).mLayoutWidget;
        sg sgVar2 = ewVar2.f5242;
        ewVar6.f5242 = sgVar2;
        ewVar6.f5245.f3545 = sgVar2;
        this.f11756.f5226.clear();
        this.f11755.f5226.clear();
        ewVar3 = ((ConstraintLayout) motionLayout).mLayoutWidget;
        m8226(ewVar3, this.f11756);
        ewVar4 = ((ConstraintLayout) motionLayout).mLayoutWidget;
        m8226(ewVar4, this.f11755);
        if (motionLayout.f724 > 0.5d) {
            if (eVar != null) {
                m8229(this.f11756, eVar);
            }
            m8229(this.f11755, eVar2);
        } else {
            m8229(this.f11755, eVar2);
            if (eVar != null) {
                m8229(this.f11756, eVar);
            }
        }
        this.f11756.f5239 = motionLayout.isRtl();
        ew ewVar7 = this.f11756;
        ewVar7.f5227.m9278(ewVar7);
        this.f11755.f5239 = motionLayout.isRtl();
        ew ewVar8 = this.f11755;
        ewVar8.f5227.m9278(ewVar8);
        ViewGroup.LayoutParams layoutParams = motionLayout.getLayoutParams();
        if (layoutParams != null) {
            int i2 = layoutParams.width;
            cw cwVar = cw.f3899;
            if (i2 == -2) {
                this.f11756.m4977(cwVar);
                this.f11755.m4977(cwVar);
            }
            if (layoutParams.height == -2) {
                this.f11756.m4974(cwVar);
                this.f11755.m4974(cwVar);
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m8228() {
        ew ewVar;
        boolean z;
        MotionLayout motionLayout = this.f11754;
        int i2 = motionLayout.f728;
        int i3 = motionLayout.f729;
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        motionLayout.f759 = mode;
        motionLayout.f762 = mode2;
        m8230(i2, i3);
        int i4 = 0;
        if (!(motionLayout.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
            m8230(i2, i3);
            motionLayout.f764 = this.f11756.m4940();
            motionLayout.f765 = this.f11756.m4945();
            motionLayout.f760 = this.f11755.m4940();
            int m4945 = this.f11755.m4945();
            motionLayout.f761 = m4945;
            motionLayout.f731 = (motionLayout.f764 == motionLayout.f760 && motionLayout.f765 == m4945) ? false : true;
        }
        int i5 = motionLayout.f764;
        int i6 = motionLayout.f765;
        int i7 = motionLayout.f759;
        if (i7 == Integer.MIN_VALUE || i7 == 0) {
            i5 = (int) ((motionLayout.f763 * (motionLayout.f760 - i5)) + i5);
        }
        int i8 = motionLayout.f762;
        if (i8 == Integer.MIN_VALUE || i8 == 0) {
            i6 = (int) ((motionLayout.f763 * (motionLayout.f761 - i6)) + i6);
        }
        ew ewVar2 = this.f11756;
        if (ewVar2.f5228 || this.f11755.f5228) {
            ewVar = ewVar2;
            z = true;
        } else {
            ewVar = ewVar2;
            z = false;
        }
        motionLayout.resolveMeasuredDimension(i2, i3, i5, i6, z, ewVar.f5229 || this.f11755.f5229);
        HashMap hashMap = motionLayout.f721;
        int childCount = motionLayout.getChildCount();
        motionLayout.f751.m8231();
        motionLayout.f718 = true;
        SparseArray sparseArray = new SparseArray();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = motionLayout.getChildAt(i9);
            sparseArray.put(childAt.getId(), (jm1) hashMap.get(childAt));
        }
        int width = motionLayout.getWidth();
        int height = motionLayout.getHeight();
        vm1 vm1Var = motionLayout.f708.f15836;
        int i10 = vm1Var != null ? vm1Var.f15357 : -1;
        if (i10 != -1) {
            for (int i11 = 0; i11 < childCount; i11++) {
                jm1 jm1Var = (jm1) hashMap.get(motionLayout.getChildAt(i11));
                if (jm1Var != null) {
                    jm1Var.O = i10;
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[hashMap.size()];
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            jm1 jm1Var2 = (jm1) hashMap.get(motionLayout.getChildAt(i13));
            int i14 = jm1Var2.f7896.f14186;
            if (i14 != -1) {
                sparseBooleanArray.put(i14, true);
                iArr[i12] = jm1Var2.f7896.f14186;
                i12++;
            }
        }
        if (motionLayout.f735 != null) {
            for (int i15 = 0; i15 < i12; i15++) {
                jm1 jm1Var3 = (jm1) hashMap.get(motionLayout.findViewById(iArr[i15]));
                if (jm1Var3 != null) {
                    motionLayout.f708.m9817(jm1Var3);
                }
            }
            Iterator it = motionLayout.f735.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).mo2152(motionLayout, hashMap);
            }
            for (int i16 = 0; i16 < i12; i16++) {
                jm1 jm1Var4 = (jm1) hashMap.get(motionLayout.findViewById(iArr[i16]));
                if (jm1Var4 != null) {
                    jm1Var4.m6338(width, height, motionLayout.getNanoTime());
                }
            }
        } else {
            for (int i17 = 0; i17 < i12; i17++) {
                jm1 jm1Var5 = (jm1) hashMap.get(motionLayout.findViewById(iArr[i17]));
                if (jm1Var5 != null) {
                    motionLayout.f708.m9817(jm1Var5);
                    jm1Var5.m6338(width, height, motionLayout.getNanoTime());
                }
            }
        }
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = motionLayout.getChildAt(i18);
            jm1 jm1Var6 = (jm1) hashMap.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && jm1Var6 != null) {
                motionLayout.f708.m9817(jm1Var6);
                jm1Var6.m6338(width, height, motionLayout.getNanoTime());
            }
        }
        vm1 vm1Var2 = motionLayout.f708.f15836;
        float f = vm1Var2 != null ? vm1Var2.f15362 : 0.0f;
        if (f != 0.0f) {
            double d = f;
            float abs = Math.abs(f);
            float f2 = -3.4028235E38f;
            float f3 = Float.MAX_VALUE;
            float f4 = -3.4028235E38f;
            float f5 = Float.MAX_VALUE;
            for (int i19 = 0; i19 < childCount; i19++) {
                jm1 jm1Var7 = (jm1) hashMap.get(motionLayout.getChildAt(i19));
                if (!Float.isNaN(jm1Var7.f7892)) {
                    for (int i20 = 0; i20 < childCount; i20++) {
                        jm1 jm1Var8 = (jm1) hashMap.get(motionLayout.getChildAt(i20));
                        if (!Float.isNaN(jm1Var8.f7892)) {
                            f3 = Math.min(f3, jm1Var8.f7892);
                            f2 = Math.max(f2, jm1Var8.f7892);
                        }
                    }
                    while (i4 < childCount) {
                        jm1 jm1Var9 = (jm1) hashMap.get(motionLayout.getChildAt(i4));
                        if (!Float.isNaN(jm1Var9.f7892)) {
                            jm1Var9.f7890 = 1.0f / (1.0f - abs);
                            float f6 = jm1Var9.f7892;
                            jm1Var9.f7889 = abs - (d < 0.0d ? ((f2 - f6) / (f2 - f3)) * abs : ((f6 - f3) * abs) / (f2 - f3));
                        }
                        i4++;
                    }
                    return;
                }
                tm1 tm1Var = jm1Var7.f7900;
                float f7 = tm1Var.f14179;
                float f8 = tm1Var.f14180;
                float f9 = d < 0.0d ? f8 - f7 : f8 + f7;
                f5 = Math.min(f5, f9);
                f4 = Math.max(f4, f9);
            }
            while (i4 < childCount) {
                jm1 jm1Var10 = (jm1) hashMap.get(motionLayout.getChildAt(i4));
                tm1 tm1Var2 = jm1Var10.f7900;
                float f10 = tm1Var2.f14179;
                float f11 = tm1Var2.f14180;
                float f12 = d < 0.0d ? f11 - f10 : f11 + f10;
                jm1Var10.f7890 = 1.0f / (1.0f - abs);
                jm1Var10.f7889 = abs - (((f12 - f5) * abs) / (f4 - f5));
                i4++;
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m8229(ew ewVar, androidx.constraintlayout.widget.e eVar) {
        androidx.constraintlayout.widget.d dVar;
        androidx.constraintlayout.widget.d dVar2;
        SparseArray<dw> sparseArray = new SparseArray<>();
        Constraints.LayoutParams layoutParams = new Constraints.LayoutParams();
        sparseArray.clear();
        sparseArray.put(0, ewVar);
        MotionLayout motionLayout = this.f11754;
        sparseArray.put(motionLayout.getId(), ewVar);
        if (eVar != null && eVar.f991 != 0) {
            ew ewVar2 = this.f11755;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(motionLayout.getHeight(), 1073741824);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(motionLayout.getWidth(), 1073741824);
            boolean z = MotionLayout.f704;
            motionLayout.resolveSystem(ewVar2, optimizationLevel, makeMeasureSpec, makeMeasureSpec2);
        }
        Iterator it = ewVar.f5226.iterator();
        while (it.hasNext()) {
            dw dwVar = (dw) it.next();
            dwVar.f4698 = true;
            sparseArray.put(dwVar.f4697.getId(), dwVar);
        }
        Iterator it2 = ewVar.f5226.iterator();
        while (it2.hasNext()) {
            dw dwVar2 = (dw) it2.next();
            View view = dwVar2.f4697;
            int id = view.getId();
            HashMap hashMap = eVar.f992;
            if (hashMap.containsKey(Integer.valueOf(id)) && (dVar2 = (androidx.constraintlayout.widget.d) hashMap.get(Integer.valueOf(id))) != null) {
                dVar2.m2209(layoutParams);
            }
            dwVar2.m4975(eVar.m2222(view.getId()).f978.f8636);
            dwVar2.m4978(eVar.m2222(view.getId()).f978.f8629);
            if (view instanceof ConstraintHelper) {
                ConstraintHelper constraintHelper = (ConstraintHelper) view;
                int id2 = constraintHelper.getId();
                HashMap hashMap2 = eVar.f992;
                if (hashMap2.containsKey(Integer.valueOf(id2)) && (dVar = (androidx.constraintlayout.widget.d) hashMap2.get(Integer.valueOf(id2))) != null && (dwVar2 instanceof kt0)) {
                    constraintHelper.mo2134(dVar, (kt0) dwVar2, layoutParams, sparseArray);
                }
                if (view instanceof Barrier) {
                    ((Barrier) view).m2191();
                }
            }
            layoutParams.resolveLayoutDirection(motionLayout.getLayoutDirection());
            boolean z2 = MotionLayout.f704;
            motionLayout.applyConstraintsFromLayoutParams(false, view, dwVar2, layoutParams, sparseArray);
            dwVar2.f4695 = eVar.m2222(view.getId()).f985.f9859 == 1 ? view.getVisibility() : eVar.m2222(view.getId()).f985.f9857;
        }
        Iterator it3 = ewVar.f5226.iterator();
        while (it3.hasNext()) {
            dw dwVar3 = (dw) it3.next();
            if (dwVar3 instanceof i93) {
                ConstraintHelper constraintHelper2 = (ConstraintHelper) dwVar3.f4697;
                kt0 kt0Var = (kt0) dwVar3;
                constraintHelper2.mo2154(kt0Var, sparseArray);
                i93 i93Var = (i93) kt0Var;
                for (int i2 = 0; i2 < i93Var.f8571; i2++) {
                    dw dwVar4 = i93Var.f8570[i2];
                    if (dwVar4 != null) {
                        dwVar4.f4654 = true;
                    }
                }
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8230(int i2, int i3) {
        int i4;
        int i5;
        MotionLayout motionLayout = this.f11754;
        int optimizationLevel = motionLayout.getOptimizationLevel();
        if (motionLayout.f706 == motionLayout.getStartState()) {
            ew ewVar = this.f11755;
            androidx.constraintlayout.widget.e eVar = this.f11753;
            motionLayout.resolveSystem(ewVar, optimizationLevel, (eVar == null || eVar.f991 == 0) ? i2 : i3, (eVar == null || eVar.f991 == 0) ? i3 : i2);
            androidx.constraintlayout.widget.e eVar2 = this.f11757;
            if (eVar2 != null) {
                ew ewVar2 = this.f11756;
                if (eVar2.f991 != 0) {
                    i3 = i2;
                    i2 = i3;
                }
                motionLayout.resolveSystem(ewVar2, optimizationLevel, i2, i3);
                return;
            }
            return;
        }
        androidx.constraintlayout.widget.e eVar3 = this.f11757;
        if (eVar3 != null) {
            ew ewVar3 = this.f11756;
            if (eVar3.f991 == 0) {
                i5 = i2;
                i4 = i3;
            } else {
                i4 = i2;
                i5 = i3;
            }
            motionLayout.resolveSystem(ewVar3, optimizationLevel, i5, i4);
        }
        ew ewVar4 = this.f11755;
        androidx.constraintlayout.widget.e eVar4 = this.f11753;
        int i6 = (eVar4 == null || eVar4.f991 == 0) ? i2 : i3;
        if (eVar4 == null || eVar4.f991 == 0) {
            i2 = i3;
        }
        motionLayout.resolveSystem(ewVar4, optimizationLevel, i6, i2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8231() {
        HashMap hashMap;
        int[] iArr;
        MotionLayout motionLayout = this.f11754;
        int childCount = motionLayout.getChildCount();
        HashMap hashMap2 = motionLayout.f721;
        hashMap2.clear();
        SparseArray sparseArray = new SparseArray();
        int[] iArr2 = new int[childCount];
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = motionLayout.getChildAt(i2);
            jm1 jm1Var = new jm1(childAt);
            int id = childAt.getId();
            iArr2[i2] = id;
            sparseArray.put(id, jm1Var);
            hashMap2.put(childAt, jm1Var);
        }
        int i3 = 0;
        while (i3 < childCount) {
            View childAt2 = motionLayout.getChildAt(i3);
            jm1 jm1Var2 = (jm1) hashMap2.get(childAt2);
            if (jm1Var2 == null) {
                hashMap = hashMap2;
                iArr = iArr2;
            } else {
                Rect rect = jm1Var2.f7903;
                tm1 tm1Var = jm1Var2.f7896;
                if (this.f11757 != null) {
                    dw m8225 = m8225(this.f11756, childAt2);
                    if (m8225 != null) {
                        Rect m2159 = MotionLayout.m2159(motionLayout, m8225);
                        androidx.constraintlayout.widget.e eVar = this.f11757;
                        int width = motionLayout.getWidth();
                        int height = motionLayout.getHeight();
                        int i4 = eVar.f991;
                        if (i4 != 0) {
                            jm1.m6334(m2159, rect, i4, width, height);
                        }
                        tm1Var.f14185 = 0.0f;
                        tm1Var.f14184 = 0.0f;
                        jm1Var2.m6339(tm1Var);
                        hashMap = hashMap2;
                        iArr = iArr2;
                        tm1Var.m9356(m2159.left, m2159.top, m2159.width(), m2159.height());
                        androidx.constraintlayout.widget.d m2222 = eVar.m2222(jm1Var2.f7904);
                        tm1Var.m9357(m2222);
                        lv lvVar = m2222.f980;
                        jm1Var2.f7892 = lvVar.f9163;
                        jm1Var2.f7901.m5864(m2159, eVar, i4, jm1Var2.f7904);
                        jm1Var2.f7914 = m2222.f979.f10387;
                        jm1Var2.f7908 = lvVar.f9162;
                        jm1Var2.f7905 = lvVar.f9161;
                        Context context = jm1Var2.f7902.getContext();
                        int i5 = lvVar.f9157;
                        jm1Var2.f7906 = i5 != -2 ? i5 != -1 ? i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != 4 ? i5 != 5 ? null : new OvershootInterpolator() : new BounceInterpolator() : new DecelerateInterpolator() : new AccelerateInterpolator() : new AccelerateDecelerateInterpolator() : new im1(ne0.m7539(lvVar.f9156), 0) : AnimationUtils.loadInterpolator(context, lvVar.f9155);
                    } else {
                        hashMap = hashMap2;
                        iArr = iArr2;
                        if (motionLayout.f716 != 0) {
                            qe3.m8514();
                            qe3.m8515(childAt2);
                            childAt2.getClass();
                        }
                    }
                } else {
                    hashMap = hashMap2;
                    iArr = iArr2;
                }
                if (this.f11753 != null) {
                    dw m82252 = m8225(this.f11755, childAt2);
                    if (m82252 != null) {
                        Rect m21592 = MotionLayout.m2159(motionLayout, m82252);
                        androidx.constraintlayout.widget.e eVar2 = this.f11753;
                        int width2 = motionLayout.getWidth();
                        int height2 = motionLayout.getHeight();
                        tm1 tm1Var2 = jm1Var2.f7900;
                        int i6 = eVar2.f991;
                        if (i6 != 0) {
                            jm1.m6334(m21592, rect, i6, width2, height2);
                        } else {
                            rect = m21592;
                        }
                        tm1Var2.f14185 = 1.0f;
                        tm1Var2.f14184 = 1.0f;
                        jm1Var2.m6339(tm1Var2);
                        tm1Var2.m9356(rect.left, rect.top, rect.width(), rect.height());
                        tm1Var2.m9357(eVar2.m2222(jm1Var2.f7904));
                        jm1Var2.f7898.m5864(rect, eVar2, i6, jm1Var2.f7904);
                    } else if (motionLayout.f716 != 0) {
                        qe3.m8514();
                        qe3.m8515(childAt2);
                        childAt2.getClass();
                    }
                }
            }
            i3++;
            hashMap2 = hashMap;
            iArr2 = iArr;
        }
        int[] iArr3 = iArr2;
        for (int i7 = 0; i7 < childCount; i7++) {
            jm1 jm1Var3 = (jm1) sparseArray.get(iArr3[i7]);
            int i8 = jm1Var3.f7896.f14186;
            if (i8 != -1) {
                jm1 jm1Var4 = (jm1) sparseArray.get(i8);
                jm1Var3.f7896.m9355(jm1Var4, jm1Var4.f7896);
                jm1Var3.f7900.m9355(jm1Var4, jm1Var4.f7900);
            }
        }
    }
}
