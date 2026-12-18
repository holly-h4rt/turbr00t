package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import i.g71;
import i.jm1;
import i.m02;
import i.qe3;
import i.tm1;
import i.w83;
import i.wm1;
import i.y61;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MotionEffect extends MotionHelper {
    public int O;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public int f693;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f694;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f695;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public boolean f696;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f697;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f698;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public float f699;

    public MotionEffect(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f699 = 0.1f;
        this.f697 = 49;
        this.O = 50;
        this.f698 = 0;
        this.f695 = 0;
        this.f696 = true;
        this.f693 = -1;
        this.f694 = -1;
        m2153(context, attributeSet);
    }

    public MotionEffect(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f699 = 0.1f;
        this.f697 = 49;
        this.O = 50;
        this.f698 = 0;
        this.f695 = 0;
        this.f696 = true;
        this.f693 = -1;
        this.f694 = -1;
        m2153(context, attributeSet);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void mo2152(MotionLayout motionLayout, HashMap hashMap) {
        y61 y61Var;
        y61 y61Var2;
        y61 y61Var3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        MotionEffect motionEffect = this;
        HashMap hashMap2 = hashMap;
        int i7 = 1;
        View[] m2196 = motionEffect.m2196((ConstraintLayout) motionEffect.getParent());
        if (m2196 == null) {
            qe3.m8517();
            return;
        }
        y61 y61Var4 = new y61();
        y61 y61Var5 = new y61();
        y61Var4.m10050(Float.valueOf(motionEffect.f699), "alpha");
        y61Var5.m10050(Float.valueOf(motionEffect.f699), "alpha");
        int i8 = motionEffect.f697;
        y61Var4.f15584 = i8;
        y61Var5.f15584 = motionEffect.O;
        g71 g71Var = new g71();
        g71Var.f15584 = i8;
        g71Var.f5977 = 0;
        g71Var.m5495(0, "percentX");
        g71Var.m5495(0, "percentY");
        g71 g71Var2 = new g71();
        g71Var2.f15584 = motionEffect.O;
        g71Var2.f5977 = 0;
        g71Var2.m5495(1, "percentX");
        g71Var2.m5495(1, "percentY");
        y61 y61Var6 = null;
        if (motionEffect.f698 > 0) {
            y61Var = new y61();
            y61Var2 = new y61();
            y61Var.m10050(Integer.valueOf(motionEffect.f698), "translationX");
            y61Var.f15584 = motionEffect.O;
            y61Var2.m10050(0, "translationX");
            y61Var2.f15584 = motionEffect.O - 1;
        } else {
            y61Var = null;
            y61Var2 = null;
        }
        if (motionEffect.f695 > 0) {
            y61Var6 = new y61();
            y61Var3 = new y61();
            y61Var6.m10050(Integer.valueOf(motionEffect.f695), "translationY");
            y61Var6.f15584 = motionEffect.O;
            y61Var3.m10050(0, "translationY");
            y61Var3.f15584 = motionEffect.O - 1;
        } else {
            y61Var3 = null;
        }
        int i9 = motionEffect.f694;
        if (i9 == -1) {
            int[] iArr2 = new int[4];
            int i10 = 0;
            i3 = 3;
            i4 = 2;
            while (i10 < m2196.length) {
                jm1 jm1Var = (jm1) hashMap2.get(m2196[i10]);
                if (jm1Var == null) {
                    iArr = iArr2;
                    i6 = i7;
                } else {
                    i6 = i7;
                    tm1 tm1Var = jm1Var.f7900;
                    float f = tm1Var.f14179;
                    tm1 tm1Var2 = jm1Var.f7896;
                    iArr = iArr2;
                    float f2 = f - tm1Var2.f14179;
                    float f3 = tm1Var.f14180 - tm1Var2.f14180;
                    if (f3 < 0.0f) {
                        iArr[i6] = iArr[i6] + 1;
                    }
                    if (f3 > 0.0f) {
                        iArr[0] = iArr[0] + 1;
                    }
                    if (f2 > 0.0f) {
                        iArr[3] = iArr[3] + 1;
                    }
                    if (f2 < 0.0f) {
                        iArr[2] = iArr[2] + 1;
                    }
                }
                i10++;
                i7 = i6;
                iArr2 = iArr;
            }
            int[] iArr3 = iArr2;
            i2 = i7;
            int i11 = iArr3[0];
            i9 = 0;
            while (i7 < 4) {
                int i12 = iArr3[i7];
                if (i11 < i12) {
                    i9 = i7;
                    i11 = i12;
                }
                i7++;
            }
        } else {
            i2 = 1;
            i3 = 3;
            i4 = 2;
        }
        int i13 = 0;
        while (i13 < m2196.length) {
            jm1 jm1Var2 = (jm1) hashMap2.get(m2196[i13]);
            if (jm1Var2 == null) {
                i5 = i13;
            } else {
                tm1 tm1Var3 = jm1Var2.f7900;
                float f4 = tm1Var3.f14179;
                tm1 tm1Var4 = jm1Var2.f7896;
                i5 = i13;
                float f5 = f4 - tm1Var4.f14179;
                float f6 = tm1Var3.f14180 - tm1Var4.f14180;
                if (i9 != 0 ? i9 != i2 ? i9 != i4 ? i9 != i3 || f5 <= 0.0f || (motionEffect.f696 && f6 != 0.0f) : f5 >= 0.0f || (motionEffect.f696 && f6 != 0.0f) : f6 >= 0.0f || (motionEffect.f696 && f5 != 0.0f) : f6 <= 0.0f || (motionEffect.f696 && f5 != 0.0f)) {
                    int i14 = motionEffect.f693;
                    if (i14 == -1) {
                        jm1Var2.m6341(y61Var4);
                        jm1Var2.m6341(y61Var5);
                        jm1Var2.m6341(g71Var);
                        jm1Var2.m6341(g71Var2);
                        if (motionEffect.f698 > 0) {
                            jm1Var2.m6341(y61Var);
                            jm1Var2.m6341(y61Var2);
                        }
                        if (motionEffect.f695 > 0) {
                            jm1Var2.m6341(y61Var6);
                            jm1Var2.m6341(y61Var3);
                        }
                    } else {
                        wm1 wm1Var = motionLayout.f708;
                        if (wm1Var != null) {
                            Iterator it = ((ArrayList) wm1Var.f15818.f9497).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    w83 w83Var = (w83) it.next();
                                    if (w83Var.f15627 == i14) {
                                        ArrayList arrayList = (ArrayList) w83Var.f15620.f4900.get(-1);
                                        if (arrayList != null) {
                                            jm1Var2.f7910.addAll(arrayList);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            i13 = i5 + 1;
            hashMap2 = hashMap;
            i3 = 3;
            i4 = 2;
            i2 = 1;
            motionEffect = this;
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m2153(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9285);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 3) {
                    int i3 = obtainStyledAttributes.getInt(index, this.f697);
                    this.f697 = i3;
                    this.f697 = Math.max(Math.min(i3, 99), 0);
                } else if (index == 1) {
                    int i4 = obtainStyledAttributes.getInt(index, this.O);
                    this.O = i4;
                    this.O = Math.max(Math.min(i4, 99), 0);
                } else if (index == 5) {
                    this.f698 = obtainStyledAttributes.getDimensionPixelOffset(index, this.f698);
                } else if (index == 6) {
                    this.f695 = obtainStyledAttributes.getDimensionPixelOffset(index, this.f695);
                } else if (index == 0) {
                    this.f699 = obtainStyledAttributes.getFloat(index, this.f699);
                } else if (index == 2) {
                    this.f694 = obtainStyledAttributes.getInt(index, this.f694);
                } else if (index == 4) {
                    this.f696 = obtainStyledAttributes.getBoolean(index, this.f696);
                } else if (index == 7) {
                    this.f693 = obtainStyledAttributes.getResourceId(index, this.f693);
                }
            }
            int i5 = this.f697;
            int i6 = this.O;
            if (i5 == i6) {
                if (i5 > 0) {
                    this.f697 = i5 - 1;
                } else {
                    this.O = i6 + 1;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }
}
