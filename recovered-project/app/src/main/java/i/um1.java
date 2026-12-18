package i;

import acr.browser.lightning.view.Barcode;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class um1 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final vm1 f14746;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f14747;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f14748;

    public um1(Context context, vm1 vm1Var, XmlResourceParser xmlResourceParser) {
        this.f14747 = -1;
        this.f14748 = 17;
        this.f14746 = vm1Var;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), m02.f9312);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 1) {
                this.f14747 = obtainStyledAttributes.getResourceId(index, this.f14747);
            } else if (index == 0) {
                this.f14748 = obtainStyledAttributes.getInt(index, this.f14748);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x02a0, code lost:
    
        if (r1.getProgress() <= 0.5f) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02a8  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        gb gbVar;
        vm1 vm1Var = this.f14746;
        wm1 wm1Var = vm1Var.f15363;
        MotionLayout motionLayout = wm1Var.f15835;
        if (motionLayout.f723) {
            int i2 = 1;
            int i3 = 0;
            if (vm1Var.f15361 != -1) {
                vm1 vm1Var2 = wm1Var.f15836;
                int i4 = this.f14748;
                int i5 = i4 & 1;
                int i6 = (i5 == 0 && (i4 & Barcode.QR_CODE) == 0) ? 0 : 1;
                int i7 = i4 & 16;
                if (i7 == 0 && (i4 & 4096) == 0) {
                    i2 = 0;
                }
                if (i6 != 0 && i2 != 0) {
                    if (vm1Var2 != vm1Var) {
                        motionLayout.setTransition(vm1Var);
                    }
                    if (motionLayout.getCurrentState() != motionLayout.getEndState()) {
                    }
                    if (vm1Var != vm1Var2) {
                        int i8 = vm1Var.f15368;
                        int i9 = vm1Var.f15361;
                        int i10 = motionLayout.f706;
                        if (i9 == -1) {
                            if (i10 == i8) {
                                return;
                            }
                        } else if (i10 != i9 && i10 != i8) {
                            return;
                        }
                    }
                    if (i3 == 0 && i5 != 0) {
                        motionLayout.setTransition(vm1Var);
                        motionLayout.m2174();
                    }
                    if (i2 == 0 && i7 != 0) {
                        motionLayout.setTransition(vm1Var);
                        motionLayout.m2171(0.0f);
                        return;
                    } else if (i3 == 0 && (i4 & Barcode.QR_CODE) != 0) {
                        motionLayout.setTransition(vm1Var);
                        motionLayout.setProgress(1.0f);
                        return;
                    } else {
                        if (i2 != 0 || (i4 & 4096) == 0) {
                            return;
                        }
                        motionLayout.setTransition(vm1Var);
                        motionLayout.setProgress(0.0f);
                        return;
                    }
                }
                i3 = i2;
                i2 = i3;
                i3 = i6;
                if (vm1Var != vm1Var2) {
                }
                if (i3 == 0) {
                }
                if (i2 == 0) {
                }
                if (i3 == 0) {
                }
                if (i2 != 0) {
                    return;
                } else {
                    return;
                }
            }
            int currentState = motionLayout.getCurrentState();
            if (currentState == -1) {
                int i11 = vm1Var.f15368;
                if (!motionLayout.isAttachedToWindow()) {
                    qm1 qm1Var = motionLayout.f757;
                    if (qm1Var == null) {
                        qm1Var = new qm1(motionLayout);
                        motionLayout.f757 = qm1Var;
                    }
                    qm1Var.f12399 = i11;
                    return;
                }
                pm1 pm1Var = motionLayout.f751;
                HashMap hashMap = motionLayout.f721;
                wm1 wm1Var2 = motionLayout.f708;
                if (wm1Var2 != null && (gbVar = wm1Var2.f15834) != null) {
                    int i12 = motionLayout.f706;
                    bi2 bi2Var = (bi2) ((SparseArray) gbVar.f6062).get(i11);
                    if (bi2Var == null) {
                        i12 = i11;
                    } else {
                        ArrayList arrayList = bi2Var.f3278;
                        int i13 = bi2Var.f3280;
                        if (i13 != i12) {
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (i12 == ((ci2) it.next()).f3735) {
                                        break;
                                    }
                                } else {
                                    i12 = i13;
                                    break;
                                }
                            }
                        }
                    }
                    if (i12 != -1) {
                        i11 = i12;
                    }
                }
                int i14 = motionLayout.f706;
                if (i14 != i11) {
                    if (motionLayout.f705 != i11) {
                        if (motionLayout.f707 == i11) {
                            motionLayout.m2171(1.0f);
                            return;
                        }
                        motionLayout.f707 = i11;
                        if (i14 == -1) {
                            motionLayout.f720 = false;
                            motionLayout.f725 = 1.0f;
                            motionLayout.f727 = 0.0f;
                            motionLayout.f724 = 0.0f;
                            motionLayout.O = motionLayout.getNanoTime();
                            motionLayout.f722 = motionLayout.getNanoTime();
                            motionLayout.f717 = false;
                            motionLayout.f709 = null;
                            motionLayout.f726 = motionLayout.f708.m9824() / 1000.0f;
                            motionLayout.f705 = -1;
                            motionLayout.f708.m9815(-1, motionLayout.f707);
                            SparseArray sparseArray = new SparseArray();
                            int childCount = motionLayout.getChildCount();
                            hashMap.clear();
                            for (int i15 = 0; i15 < childCount; i15++) {
                                View childAt = motionLayout.getChildAt(i15);
                                hashMap.put(childAt, new jm1(childAt));
                                sparseArray.put(childAt.getId(), (jm1) hashMap.get(childAt));
                            }
                            motionLayout.f718 = true;
                            pm1Var.m8227(null, motionLayout.f708.m9822(i11));
                            motionLayout.m2162();
                            pm1Var.m8231();
                            int childCount2 = motionLayout.getChildCount();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt2 = motionLayout.getChildAt(i16);
                                jm1 jm1Var = (jm1) hashMap.get(childAt2);
                                if (jm1Var != null) {
                                    tm1 tm1Var = jm1Var.f7896;
                                    tm1Var.f14185 = 0.0f;
                                    tm1Var.f14184 = 0.0f;
                                    tm1Var.m9356(childAt2.getX(), childAt2.getY(), childAt2.getWidth(), childAt2.getHeight());
                                    hm1 hm1Var = jm1Var.f7901;
                                    hm1Var.getClass();
                                    childAt2.getX();
                                    childAt2.getY();
                                    childAt2.getWidth();
                                    childAt2.getHeight();
                                    hm1Var.f6739 = childAt2.getVisibility();
                                    hm1Var.f6733 = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                                    hm1Var.f6734 = childAt2.getElevation();
                                    hm1Var.f6735 = childAt2.getRotation();
                                    hm1Var.f6747 = childAt2.getRotationX();
                                    hm1Var.f6736 = childAt2.getRotationY();
                                    hm1Var.f6748 = childAt2.getScaleX();
                                    hm1Var.f6742 = childAt2.getScaleY();
                                    hm1Var.f6740 = childAt2.getPivotX();
                                    hm1Var.f6741 = childAt2.getPivotY();
                                    hm1Var.f6745 = childAt2.getTranslationX();
                                    hm1Var.f6746 = childAt2.getTranslationY();
                                    hm1Var.f6743 = childAt2.getTranslationZ();
                                }
                            }
                            int width = motionLayout.getWidth();
                            int height = motionLayout.getHeight();
                            if (motionLayout.f735 != null) {
                                for (int i17 = 0; i17 < childCount; i17++) {
                                    jm1 jm1Var2 = (jm1) hashMap.get(motionLayout.getChildAt(i17));
                                    if (jm1Var2 != null) {
                                        motionLayout.f708.m9817(jm1Var2);
                                    }
                                }
                                Iterator it2 = motionLayout.f735.iterator();
                                while (it2.hasNext()) {
                                    ((MotionHelper) it2.next()).mo2152(motionLayout, hashMap);
                                }
                                for (int i18 = 0; i18 < childCount; i18++) {
                                    jm1 jm1Var3 = (jm1) hashMap.get(motionLayout.getChildAt(i18));
                                    if (jm1Var3 != null) {
                                        jm1Var3.m6338(width, height, motionLayout.getNanoTime());
                                    }
                                }
                            } else {
                                for (int i19 = 0; i19 < childCount; i19++) {
                                    jm1 jm1Var4 = (jm1) hashMap.get(motionLayout.getChildAt(i19));
                                    if (jm1Var4 != null) {
                                        motionLayout.f708.m9817(jm1Var4);
                                        jm1Var4.m6338(width, height, motionLayout.getNanoTime());
                                    }
                                }
                            }
                            vm1 vm1Var3 = motionLayout.f708.f15836;
                            float f = vm1Var3 != null ? vm1Var3.f15362 : 0.0f;
                            if (f != 0.0f) {
                                float f2 = Float.MAX_VALUE;
                                float f3 = -3.4028235E38f;
                                for (int i20 = 0; i20 < childCount; i20++) {
                                    tm1 tm1Var2 = ((jm1) hashMap.get(motionLayout.getChildAt(i20))).f7900;
                                    float f4 = tm1Var2.f14180 + tm1Var2.f14179;
                                    f2 = Math.min(f2, f4);
                                    f3 = Math.max(f3, f4);
                                }
                                while (i3 < childCount) {
                                    jm1 jm1Var5 = (jm1) hashMap.get(motionLayout.getChildAt(i3));
                                    tm1 tm1Var3 = jm1Var5.f7900;
                                    float f5 = tm1Var3.f14179;
                                    float f6 = tm1Var3.f14180;
                                    jm1Var5.f7890 = 1.0f / (1.0f - f);
                                    jm1Var5.f7889 = f - ((((f5 + f6) - f2) * f) / (f3 - f2));
                                    i3++;
                                }
                            }
                            motionLayout.f727 = 0.0f;
                            motionLayout.f724 = 0.0f;
                            motionLayout.f718 = true;
                            motionLayout.invalidate();
                            return;
                        }
                        motionLayout.m2175(i14, i11);
                        motionLayout.m2171(1.0f);
                        motionLayout.f724 = 0.0f;
                    }
                    motionLayout.m2171(0.0f);
                    return;
                }
                return;
            }
            vm1 vm1Var4 = new vm1(wm1Var, vm1Var);
            vm1Var4.f15361 = currentState;
            vm1Var4.f15368 = vm1Var.f15368;
            motionLayout.setTransition(vm1Var4);
            motionLayout.m2174();
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9499(MotionLayout motionLayout) {
        View findViewById;
        int i2 = this.f14747;
        if (i2 != -1 && (findViewById = motionLayout.findViewById(i2)) != null) {
            findViewById.setOnClickListener(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.view.View] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9500(MotionLayout motionLayout, int i2, vm1 vm1Var) {
        int i3 = this.f14747;
        MotionLayout motionLayout2 = motionLayout;
        if (i3 != -1) {
            motionLayout2 = motionLayout.findViewById(i3);
        }
        if (motionLayout2 == null) {
            return;
        }
        int i4 = vm1Var.f15361;
        int i5 = vm1Var.f15368;
        if (i4 != -1) {
            int i6 = this.f14748;
            int i7 = i6 & 1;
            if (!((i7 != 0 && i2 == i4) | (i7 != 0 && i2 == i4) | ((i6 & Barcode.QR_CODE) != 0 && i2 == i4) | ((i6 & 16) != 0 && i2 == i5) | ((i6 & 4096) != 0 && i2 == i5))) {
                return;
            }
        }
        motionLayout2.setOnClickListener(this);
    }
}
