package i;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qm1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ MotionLayout f12398;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public float f12401 = Float.NaN;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public float f12400 = Float.NaN;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f12402 = -1;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f12399 = -1;

    public qm1(MotionLayout motionLayout) {
        this.f12398 = motionLayout;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x02c0, code lost:
    
        if (r1 > 0.0f) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x02d3, code lost:
    
        r2.m2171(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x02d1, code lost:
    
        r3 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x02cf, code lost:
    
        if (r4 > 0.5f) goto L122;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8660() {
        float f;
        float f2;
        gb gbVar;
        int i2 = this.f12402;
        MotionLayout motionLayout = this.f12398;
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (i2 == -1 && this.f12399 == -1) {
            f = 1.0f;
        } else {
            int i3 = this.f12399;
            if (i2 == -1) {
                if (motionLayout.isAttachedToWindow()) {
                    pm1 pm1Var = motionLayout.f751;
                    HashMap hashMap = motionLayout.f721;
                    wm1 wm1Var = motionLayout.f708;
                    if (wm1Var != null && (gbVar = wm1Var.f15834) != null) {
                        int i4 = motionLayout.f706;
                        bi2 bi2Var = (bi2) ((SparseArray) gbVar.f6062).get(i3);
                        if (bi2Var == null) {
                            i4 = i3;
                        } else {
                            ArrayList arrayList = bi2Var.f3278;
                            int i5 = bi2Var.f3280;
                            if (i5 != i4) {
                                Iterator it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (i4 == ((ci2) it.next()).f3735) {
                                            break;
                                        }
                                    } else {
                                        i4 = i5;
                                        break;
                                    }
                                }
                            }
                        }
                        if (i4 != -1) {
                            i3 = i4;
                        }
                    }
                    int i6 = motionLayout.f706;
                    if (i6 != i3) {
                        if (motionLayout.f705 == i3) {
                            motionLayout.m2171(0.0f);
                        } else if (motionLayout.f707 == i3) {
                            motionLayout.m2171(1.0f);
                        } else {
                            motionLayout.f707 = i3;
                            if (i6 != -1) {
                                motionLayout.m2175(i6, i3);
                                motionLayout.m2171(1.0f);
                                motionLayout.f724 = 0.0f;
                                motionLayout.m2174();
                            } else {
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
                                for (int i7 = 0; i7 < childCount; i7++) {
                                    View childAt = motionLayout.getChildAt(i7);
                                    hashMap.put(childAt, new jm1(childAt));
                                    sparseArray.put(childAt.getId(), (jm1) hashMap.get(childAt));
                                }
                                motionLayout.f718 = true;
                                pm1Var.m8227(null, motionLayout.f708.m9822(i3));
                                motionLayout.m2162();
                                pm1Var.m8231();
                                int childCount2 = motionLayout.getChildCount();
                                int i8 = 0;
                                while (i8 < childCount2) {
                                    View childAt2 = motionLayout.getChildAt(i8);
                                    jm1 jm1Var = (jm1) hashMap.get(childAt2);
                                    if (jm1Var == null) {
                                        f2 = f4;
                                    } else {
                                        tm1 tm1Var = jm1Var.f7896;
                                        tm1Var.f14185 = 0.0f;
                                        tm1Var.f14184 = 0.0f;
                                        f2 = f4;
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
                                    i8++;
                                    f4 = f2;
                                }
                                f = f4;
                                int width = motionLayout.getWidth();
                                int height = motionLayout.getHeight();
                                if (motionLayout.f735 != null) {
                                    for (int i9 = 0; i9 < childCount; i9++) {
                                        jm1 jm1Var2 = (jm1) hashMap.get(motionLayout.getChildAt(i9));
                                        if (jm1Var2 != null) {
                                            motionLayout.f708.m9817(jm1Var2);
                                        }
                                    }
                                    Iterator it2 = motionLayout.f735.iterator();
                                    while (it2.hasNext()) {
                                        ((MotionHelper) it2.next()).mo2152(motionLayout, hashMap);
                                    }
                                    for (int i10 = 0; i10 < childCount; i10++) {
                                        jm1 jm1Var3 = (jm1) hashMap.get(motionLayout.getChildAt(i10));
                                        if (jm1Var3 != null) {
                                            jm1Var3.m6338(width, height, motionLayout.getNanoTime());
                                        }
                                    }
                                } else {
                                    for (int i11 = 0; i11 < childCount; i11++) {
                                        jm1 jm1Var4 = (jm1) hashMap.get(motionLayout.getChildAt(i11));
                                        if (jm1Var4 != null) {
                                            motionLayout.f708.m9817(jm1Var4);
                                            jm1Var4.m6338(width, height, motionLayout.getNanoTime());
                                        }
                                    }
                                }
                                vm1 vm1Var = motionLayout.f708.f15836;
                                float f5 = vm1Var != null ? vm1Var.f15362 : 0.0f;
                                if (f5 != 0.0f) {
                                    float f6 = Float.MAX_VALUE;
                                    float f7 = -3.4028235E38f;
                                    for (int i12 = 0; i12 < childCount; i12++) {
                                        tm1 tm1Var2 = ((jm1) hashMap.get(motionLayout.getChildAt(i12))).f7900;
                                        float f8 = tm1Var2.f14180 + tm1Var2.f14179;
                                        f6 = Math.min(f6, f8);
                                        f7 = Math.max(f7, f8);
                                    }
                                    for (int i13 = 0; i13 < childCount; i13++) {
                                        jm1 jm1Var5 = (jm1) hashMap.get(motionLayout.getChildAt(i13));
                                        tm1 tm1Var3 = jm1Var5.f7900;
                                        float f9 = tm1Var3.f14179;
                                        float f10 = tm1Var3.f14180;
                                        jm1Var5.f7890 = f / (f - f5);
                                        jm1Var5.f7889 = f5 - ((((f9 + f10) - f6) * f5) / (f7 - f6));
                                    }
                                }
                                motionLayout.f727 = 0.0f;
                                motionLayout.f724 = 0.0f;
                                motionLayout.f718 = true;
                                motionLayout.invalidate();
                            }
                        }
                    }
                } else {
                    qm1 qm1Var = motionLayout.f757;
                    if (qm1Var == null) {
                        qm1Var = new qm1(motionLayout);
                        motionLayout.f757 = qm1Var;
                    }
                    qm1Var.f12399 = i3;
                }
                f = 1.0f;
            } else {
                f = 1.0f;
                if (i3 == -1) {
                    motionLayout.setState(i2, -1, -1);
                } else {
                    motionLayout.m2175(i2, i3);
                }
            }
            motionLayout.setState(sm1.f13539);
        }
        boolean isNaN = Float.isNaN(this.f12400);
        float f11 = this.f12401;
        if (isNaN) {
            if (Float.isNaN(f11)) {
                return;
            }
            motionLayout.setProgress(this.f12401);
            return;
        }
        float f12 = this.f12400;
        if (motionLayout.isAttachedToWindow()) {
            motionLayout.setProgress(f11);
            motionLayout.setState(sm1.f13541);
            motionLayout.f710 = f12;
            if (f12 == 0.0f) {
                if (f11 != 0.0f && f11 != f) {
                }
            }
        } else {
            qm1 qm1Var2 = motionLayout.f757;
            if (qm1Var2 == null) {
                qm1Var2 = new qm1(motionLayout);
                motionLayout.f757 = qm1Var2;
            }
            qm1Var2.f12401 = f11;
            qm1Var2.f12400 = f12;
        }
        this.f12401 = Float.NaN;
        this.f12400 = Float.NaN;
        this.f12402 = -1;
        this.f12399 = -1;
    }
}
