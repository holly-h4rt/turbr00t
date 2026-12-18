package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.helper.widget.MotionEffect;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import androidx.core.widget.NestedScrollView;
import i.ap1;
import i.bt1;
import i.dw;
import i.e73;
import i.fc2;
import i.fs2;
import i.g30;
import i.gb;
import i.hi2;
import i.iv;
import i.jm1;
import i.k71;
import i.km1;
import i.m02;
import i.ma;
import i.mm1;
import i.mz;
import i.ne0;
import i.nm1;
import i.o83;
import i.om1;
import i.pm1;
import i.qe3;
import i.qm1;
import i.rm1;
import i.sm1;
import i.tm1;
import i.ug2;
import i.um1;
import i.v83;
import i.vm1;
import i.vs1;
import i.w8;
import i.w83;
import i.wm1;
import i.zf;
import i.zh1;
import i.zw1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MotionLayout extends ConstraintLayout implements ap1 {

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public static boolean f704;
    public long O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f705;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f706;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f707;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public wm1 f708;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public km1 f709;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public float f710;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Interpolator f711;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public g30 f712;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final hi2 f713;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final nm1 f714;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public rm1 f715;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f716;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public boolean f717;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public boolean f718;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public om1 f719;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public boolean f720;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final HashMap f721;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public long f722;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f723;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public float f724;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public float f725;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public float f726;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public float f727;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f728;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f729;

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public float f730;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public boolean f731;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public float f732;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public int f733;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public ArrayList f734;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public ArrayList f735;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public ArrayList f736;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public long f737;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public CopyOnWriteArrayList f738;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public int f739;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public float f740;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public boolean f741;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public float f742;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public float f743;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public boolean f744;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public long f745;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public int f746;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public int f747;

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public sm1 f748;

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public final RectF f749;

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public View f750;

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public final pm1 f751;

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public boolean f752;

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final zf f753;

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public boolean f754;

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public final Rect f755;

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public boolean f756;

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public qm1 f757;

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public bt1 f758;

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public int f759;

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public int f760;

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public int f761;

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public int f762;

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public float f763;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public int f764;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public int f765;

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public final ArrayList f766;

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public Matrix f767;

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f711 = null;
        this.f710 = 0.0f;
        this.f705 = -1;
        this.f706 = -1;
        this.f707 = -1;
        this.f728 = 0;
        this.f729 = 0;
        this.f723 = true;
        this.f721 = new HashMap();
        this.f722 = 0L;
        this.f726 = 1.0f;
        this.f727 = 0.0f;
        this.f724 = 0.0f;
        this.f725 = 0.0f;
        this.f718 = false;
        this.f716 = 0;
        this.f720 = false;
        this.f713 = new hi2();
        this.f714 = new nm1(this);
        this.f741 = false;
        this.f744 = false;
        this.f736 = null;
        this.f734 = null;
        this.f735 = null;
        this.f738 = null;
        this.f739 = 0;
        this.f737 = -1L;
        this.f732 = 0.0f;
        this.f733 = 0;
        this.f730 = 0.0f;
        this.f731 = false;
        this.f753 = new zf(1);
        this.f754 = false;
        this.f758 = null;
        this.f755 = new Rect();
        this.f756 = false;
        this.f748 = sm1.f13538;
        this.f751 = new pm1(this);
        this.f752 = false;
        this.f749 = new RectF();
        this.f750 = null;
        this.f767 = null;
        this.f766 = new ArrayList();
        m2167(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f711 = null;
        this.f710 = 0.0f;
        this.f705 = -1;
        this.f706 = -1;
        this.f707 = -1;
        this.f728 = 0;
        this.f729 = 0;
        this.f723 = true;
        this.f721 = new HashMap();
        this.f722 = 0L;
        this.f726 = 1.0f;
        this.f727 = 0.0f;
        this.f724 = 0.0f;
        this.f725 = 0.0f;
        this.f718 = false;
        this.f716 = 0;
        this.f720 = false;
        this.f713 = new hi2();
        this.f714 = new nm1(this);
        this.f741 = false;
        this.f744 = false;
        this.f736 = null;
        this.f734 = null;
        this.f735 = null;
        this.f738 = null;
        this.f739 = 0;
        this.f737 = -1L;
        this.f732 = 0.0f;
        this.f733 = 0;
        this.f730 = 0.0f;
        this.f731 = false;
        this.f753 = new zf(1);
        this.f754 = false;
        this.f758 = null;
        this.f755 = new Rect();
        this.f756 = false;
        this.f748 = sm1.f13538;
        this.f751 = new pm1(this);
        this.f752 = false;
        this.f749 = new RectF();
        this.f750 = null;
        this.f767 = null;
        this.f766 = new ArrayList();
        m2167(attributeSet);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static Rect m2159(MotionLayout motionLayout, dw dwVar) {
        Rect rect = motionLayout.f755;
        rect.top = dwVar.m4971();
        rect.left = dwVar.m4941();
        rect.right = dwVar.m4940() + rect.left;
        rect.bottom = dwVar.m4945() + rect.top;
        return rect;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        int i2;
        int i3;
        int i4;
        Paint paint;
        Paint paint2;
        int i5;
        om1 om1Var;
        jm1 jm1Var;
        Paint paint3;
        om1 om1Var2;
        int i6;
        Paint paint4;
        float f;
        Paint paint5;
        int i7;
        double d;
        Paint paint6;
        float f2;
        int i8;
        String resourceEntryName;
        ma maVar;
        ArrayList arrayList = this.f735;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).getClass();
            }
        }
        m2170(false);
        wm1 wm1Var = this.f708;
        if (wm1Var != null && (maVar = wm1Var.f15818) != null) {
            ArrayList arrayList2 = (ArrayList) maVar.f9492;
            ArrayList arrayList3 = (ArrayList) maVar.f9491;
            if (arrayList3 != null) {
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    ((v83) it2.next()).m9625();
                }
                ((ArrayList) maVar.f9491).removeAll(arrayList2);
                arrayList2.clear();
                if (((ArrayList) maVar.f9491).isEmpty()) {
                    maVar.f9491 = null;
                }
            }
        }
        super.dispatchDraw(canvas);
        if (this.f708 != null) {
            if ((this.f716 & 1) == 1 && !isInEditMode()) {
                this.f739++;
                long nanoTime = getNanoTime();
                long j = this.f737;
                if (j != -1) {
                    if (nanoTime - j > 200000000) {
                        this.f732 = ((int) ((this.f739 / (((float) r10) * 1.0E-9f)) * 100.0f)) / 100.0f;
                        this.f739 = 0;
                    }
                    Paint paint7 = new Paint();
                    paint7.setTextSize(42.0f);
                    float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.f732);
                    sb.append(" fps ");
                    int i9 = this.f705;
                    StringBuilder m10436 = zw1.m10436(vs1.m9757(sb, i9 != -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i9), " -> "));
                    int i10 = this.f707;
                    m10436.append(i10 != -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i10));
                    m10436.append(" (progress: ");
                    m10436.append(progress);
                    m10436.append(" ) state=");
                    i8 = this.f706;
                    if (i8 != -1) {
                        resourceEntryName = "undefined";
                    } else {
                        resourceEntryName = i8 != -1 ? getContext().getResources().getResourceEntryName(i8) : "UNDEFINED";
                    }
                    m10436.append(resourceEntryName);
                    String sb2 = m10436.toString();
                    paint7.setColor(-16777216);
                    canvas.drawText(sb2, 11.0f, getHeight() - 29, paint7);
                    paint7.setColor(-7864184);
                    canvas.drawText(sb2, 10.0f, getHeight() - 30, paint7);
                }
                this.f737 = nanoTime;
                Paint paint72 = new Paint();
                paint72.setTextSize(42.0f);
                float progress2 = ((int) (getProgress() * 1000.0f)) / 10.0f;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.f732);
                sb3.append(" fps ");
                int i92 = this.f705;
                StringBuilder m104362 = zw1.m10436(vs1.m9757(sb3, i92 != -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i92), " -> "));
                int i102 = this.f707;
                m104362.append(i102 != -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i102));
                m104362.append(" (progress: ");
                m104362.append(progress2);
                m104362.append(" ) state=");
                i8 = this.f706;
                if (i8 != -1) {
                }
                m104362.append(resourceEntryName);
                String sb22 = m104362.toString();
                paint72.setColor(-16777216);
                canvas.drawText(sb22, 11.0f, getHeight() - 29, paint72);
                paint72.setColor(-7864184);
                canvas.drawText(sb22, 10.0f, getHeight() - 30, paint72);
            }
            if (this.f716 > 1) {
                om1 om1Var3 = this.f719;
                if (om1Var3 == null) {
                    om1Var3 = new om1(this);
                    this.f719 = om1Var3;
                }
                int m9824 = this.f708.m9824();
                int i11 = this.f716;
                Paint paint8 = om1Var3.f10821;
                Paint paint9 = om1Var3.f10817;
                Paint paint10 = om1Var3.f10819;
                int i12 = om1Var3.f10812;
                Paint paint11 = om1Var3.f10816;
                MotionLayout motionLayout = om1Var3.f10813;
                HashMap hashMap = this.f721;
                if (hashMap != null && hashMap.size() != 0) {
                    canvas.save();
                    if (!motionLayout.isInEditMode() && (i11 & 1) == 2) {
                        String str = motionLayout.getContext().getResources().getResourceName(motionLayout.f707) + ":" + motionLayout.getProgress();
                        canvas.drawText(str, 10.0f, motionLayout.getHeight() - 30, om1Var3.f10822);
                        canvas.drawText(str, 11.0f, motionLayout.getHeight() - 29, paint11);
                    }
                    Iterator it3 = hashMap.values().iterator();
                    while (it3.hasNext()) {
                        jm1 jm1Var2 = (jm1) it3.next();
                        tm1 tm1Var = jm1Var2.f7896;
                        ArrayList arrayList4 = jm1Var2.f7918;
                        int i13 = tm1Var.f14183;
                        Iterator it4 = arrayList4.iterator();
                        while (it4.hasNext()) {
                            i13 = Math.max(i13, ((tm1) it4.next()).f14183);
                            it3 = it3;
                        }
                        Iterator it5 = it3;
                        int max = Math.max(i13, jm1Var2.f7900.f14183);
                        if (i11 > 0 && max == 0) {
                            max = 1;
                        }
                        if (max == 0) {
                            om1Var = om1Var3;
                            i2 = m9824;
                            i4 = i11;
                            paint = paint8;
                            paint2 = paint10;
                            i5 = i12;
                        } else {
                            float[] fArr = om1Var3.f10825;
                            int[] iArr = om1Var3.f10823;
                            if (fArr != null) {
                                double[] mo3802 = jm1Var2.f7899[0].mo3802();
                                if (iArr != null) {
                                    Iterator it6 = arrayList4.iterator();
                                    int i14 = 0;
                                    while (it6.hasNext()) {
                                        iArr[i14] = ((tm1) it6.next()).f14189;
                                        i14++;
                                        fArr = fArr;
                                    }
                                }
                                float[] fArr2 = fArr;
                                int i15 = 0;
                                int i16 = 0;
                                while (i15 < mo3802.length) {
                                    double[] dArr = mo3802;
                                    int i17 = i15;
                                    jm1Var2.f7899[0].mo3806(dArr[i17], jm1Var2.f7893);
                                    jm1Var2.f7896.m9358(dArr[i17], jm1Var2.f7894, jm1Var2.f7893, fArr2, i16);
                                    i16 += 2;
                                    i15 = i17 + 1;
                                    mo3802 = dArr;
                                    m9824 = m9824;
                                }
                                i2 = m9824;
                                i3 = i16 / 2;
                            } else {
                                i2 = m9824;
                                i3 = 0;
                            }
                            om1Var3.f10814 = i3;
                            if (max >= 1) {
                                int i18 = i2 / 16;
                                float[] fArr3 = om1Var3.f10824;
                                if (fArr3 == null || fArr3.length != (i18 << 1)) {
                                    om1Var3.f10824 = new float[i18 << 1];
                                    om1Var3.f10818 = new Path();
                                }
                                float f3 = i12;
                                canvas.translate(f3, f3);
                                paint11.setColor(1996488704);
                                paint10.setColor(1996488704);
                                paint9.setColor(1996488704);
                                paint8.setColor(1996488704);
                                float[] fArr4 = om1Var3.f10824;
                                float f4 = 1.0f / (i18 - 1);
                                float f5 = 1.0f;
                                HashMap hashMap2 = jm1Var2.f7915;
                                o83 o83Var = hashMap2 == null ? null : (o83) hashMap2.get("translationX");
                                HashMap hashMap3 = jm1Var2.f7915;
                                i4 = i11;
                                o83 o83Var2 = hashMap3 == null ? null : (o83) hashMap3.get("translationY");
                                HashMap hashMap4 = jm1Var2.f7916;
                                e73 e73Var = hashMap4 == null ? null : (e73) hashMap4.get("translationX");
                                HashMap hashMap5 = jm1Var2.f7916;
                                e73 e73Var2 = hashMap5 == null ? null : (e73) hashMap5.get("translationY");
                                int i19 = 0;
                                while (true) {
                                    float f6 = 0.0f;
                                    if (i19 >= i18) {
                                        break;
                                    }
                                    int i20 = i18;
                                    float f7 = i19 * f4;
                                    float f8 = jm1Var2.f7890;
                                    if (f8 != f5) {
                                        float f9 = jm1Var2.f7889;
                                        if (f7 < f9) {
                                            f2 = f9;
                                            f = 0.0f;
                                        } else {
                                            f2 = f9;
                                            f = f7;
                                        }
                                        i6 = i19;
                                        paint4 = paint8;
                                        if (f > f2 && f < 1.0d) {
                                            f = Math.min((f - f2) * f8, f5);
                                        }
                                    } else {
                                        i6 = i19;
                                        paint4 = paint8;
                                        f = f7;
                                    }
                                    double d2 = f;
                                    ne0 ne0Var = tm1Var.f14182;
                                    Iterator it7 = arrayList4.iterator();
                                    float f10 = Float.NaN;
                                    while (it7.hasNext()) {
                                        Iterator it8 = it7;
                                        tm1 tm1Var2 = (tm1) it7.next();
                                        tm1 tm1Var3 = tm1Var;
                                        ne0 ne0Var2 = tm1Var2.f14182;
                                        if (ne0Var2 != null) {
                                            float f11 = tm1Var2.f14185;
                                            if (f11 < f) {
                                                f6 = f11;
                                                ne0Var = ne0Var2;
                                            } else if (Float.isNaN(f10)) {
                                                f10 = tm1Var2.f14185;
                                            }
                                        }
                                        it7 = it8;
                                        tm1Var = tm1Var3;
                                    }
                                    tm1 tm1Var4 = tm1Var;
                                    if (ne0Var != null) {
                                        if (Float.isNaN(f10)) {
                                            f10 = 1.0f;
                                        }
                                        paint5 = paint10;
                                        i7 = i12;
                                        d = (((float) ne0Var.mo5150((f - f6) / r25)) * (f10 - f6)) + f6;
                                    } else {
                                        paint5 = paint10;
                                        i7 = i12;
                                        d = d2;
                                    }
                                    jm1Var2.f7899[0].mo3806(d, jm1Var2.f7893);
                                    w8 w8Var = jm1Var2.f7891;
                                    if (w8Var != null) {
                                        double[] dArr2 = jm1Var2.f7893;
                                        paint6 = paint5;
                                        if (dArr2.length > 0) {
                                            w8Var.mo3806(d, dArr2);
                                        }
                                    } else {
                                        paint6 = paint5;
                                    }
                                    int i21 = i6 << 1;
                                    jm1Var2.f7896.m9358(d, jm1Var2.f7894, jm1Var2.f7893, fArr4, i21);
                                    if (e73Var != null) {
                                        fArr4[i21] = e73Var.m5089(f) + fArr4[i21];
                                    } else if (o83Var != null) {
                                        fArr4[i21] = o83Var.m7635(f) + fArr4[i21];
                                    }
                                    if (e73Var2 != null) {
                                        int i22 = i21 + 1;
                                        fArr4[i22] = e73Var2.m5089(f) + fArr4[i22];
                                    } else if (o83Var2 != null) {
                                        int i23 = i21 + 1;
                                        fArr4[i23] = o83Var2.m7635(f) + fArr4[i23];
                                    }
                                    i19 = i6 + 1;
                                    i18 = i20;
                                    paint8 = paint4;
                                    tm1Var = tm1Var4;
                                    i12 = i7;
                                    paint10 = paint6;
                                    f5 = 1.0f;
                                }
                                tm1 tm1Var5 = tm1Var;
                                Paint paint12 = paint8;
                                om1Var3.m7687(canvas, max, om1Var3.f10814, jm1Var2);
                                paint11.setColor(-21965);
                                paint9.setColor(-2067046);
                                paint2 = paint10;
                                paint2.setColor(-2067046);
                                Paint paint13 = paint12;
                                paint13.setColor(-13391360);
                                int i24 = i12;
                                float f12 = -i24;
                                canvas.translate(f12, f12);
                                om1Var3.m7687(canvas, max, om1Var3.f10814, jm1Var2);
                                char c = 5;
                                if (max == 5) {
                                    float[] fArr5 = om1Var3.f10820;
                                    om1Var3.f10818.reset();
                                    int i25 = 0;
                                    while (i25 <= 50) {
                                        char c2 = c;
                                        int i26 = i25;
                                        jm1Var2.f7899[0].mo3806(jm1Var2.m6340(i25 / 50.0f, null), jm1Var2.f7893);
                                        int[] iArr2 = jm1Var2.f7894;
                                        double[] dArr3 = jm1Var2.f7893;
                                        tm1 tm1Var6 = tm1Var5;
                                        float f13 = tm1Var6.f14179;
                                        float f14 = tm1Var6.f14180;
                                        float f15 = tm1Var6.f14181;
                                        float f16 = tm1Var6.f14193;
                                        int i27 = i24;
                                        float[] fArr6 = fArr5;
                                        int i28 = 0;
                                        while (true) {
                                            jm1Var = jm1Var2;
                                            paint3 = paint13;
                                            if (i28 >= iArr2.length) {
                                                break;
                                            }
                                            float f17 = (float) dArr3[i28];
                                            int i29 = iArr2[i28];
                                            if (i29 == 1) {
                                                f13 = f17;
                                            } else if (i29 == 2) {
                                                f14 = f17;
                                            } else if (i29 == 3) {
                                                f15 = f17;
                                            } else if (i29 == 4) {
                                                f16 = f17;
                                            }
                                            i28++;
                                            jm1Var2 = jm1Var;
                                            paint13 = paint3;
                                        }
                                        if (tm1Var6.f14191 != null) {
                                            double d3 = f13;
                                            double d4 = f14;
                                            om1Var2 = om1Var3;
                                            f13 = (float) (((Math.sin(d4) * d3) + 0.0d) - (f15 / 2.0f));
                                            f14 = (float) ((0.0d - (Math.cos(d4) * d3)) - (f16 / 2.0f));
                                        } else {
                                            om1Var2 = om1Var3;
                                        }
                                        float f18 = f15 + f13;
                                        float f19 = f16 + f14;
                                        float f20 = f13 + 0.0f;
                                        float f21 = f14 + 0.0f;
                                        float f22 = f18 + 0.0f;
                                        float f23 = f19 + 0.0f;
                                        fArr6[0] = f20;
                                        fArr6[1] = f21;
                                        fArr6[2] = f22;
                                        fArr6[3] = f21;
                                        fArr6[4] = f22;
                                        fArr6[c2] = f23;
                                        fArr6[6] = f20;
                                        fArr6[7] = f23;
                                        om1 om1Var4 = om1Var2;
                                        om1Var4.f10818.moveTo(f20, f21);
                                        om1Var4.f10818.lineTo(fArr6[2], fArr6[3]);
                                        om1Var4.f10818.lineTo(fArr6[4], fArr6[c2]);
                                        om1Var4.f10818.lineTo(fArr6[6], fArr6[7]);
                                        om1Var4.f10818.close();
                                        i25 = i26 + 1;
                                        om1Var3 = om1Var4;
                                        tm1Var5 = tm1Var6;
                                        c = c2;
                                        fArr5 = fArr6;
                                        jm1Var2 = jm1Var;
                                        paint13 = paint3;
                                        i24 = i27;
                                    }
                                    i5 = i24;
                                    om1Var = om1Var3;
                                    paint = paint13;
                                    paint11.setColor(1140850688);
                                    canvas.translate(2.0f, 2.0f);
                                    canvas.drawPath(om1Var.f10818, paint11);
                                    canvas.translate(-2.0f, -2.0f);
                                    paint11.setColor(-65536);
                                    canvas.drawPath(om1Var.f10818, paint11);
                                } else {
                                    i5 = i24;
                                    paint = paint13;
                                }
                            } else {
                                i4 = i11;
                                paint = paint8;
                                paint2 = paint10;
                                i5 = i12;
                            }
                            om1Var = om1Var3;
                        }
                        om1Var3 = om1Var;
                        paint10 = paint2;
                        it3 = it5;
                        m9824 = i2;
                        i11 = i4;
                        paint8 = paint;
                        i12 = i5;
                    }
                    canvas.restore();
                }
            }
            ArrayList arrayList5 = this.f735;
            if (arrayList5 != null) {
                Iterator it9 = arrayList5.iterator();
                while (it9.hasNext()) {
                    ((MotionHelper) it9.next()).getClass();
                }
            }
        }
    }

    public int[] getConstraintSetIds() {
        wm1 wm1Var = this.f708;
        if (wm1Var == null) {
            return null;
        }
        SparseArray sparseArray = wm1Var.f15832;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = sparseArray.keyAt(i2);
        }
        return iArr;
    }

    public int getCurrentState() {
        return this.f706;
    }

    public ArrayList<vm1> getDefinedTransitions() {
        wm1 wm1Var = this.f708;
        if (wm1Var == null) {
            return null;
        }
        return wm1Var.f15829;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [i.g30, java.lang.Object] */
    public g30 getDesignTool() {
        g30 g30Var = this.f712;
        if (g30Var != null) {
            return g30Var;
        }
        ?? obj = new Object();
        this.f712 = obj;
        return obj;
    }

    public int getEndState() {
        return this.f707;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f724;
    }

    public wm1 getScene() {
        return this.f708;
    }

    public int getStartState() {
        return this.f705;
    }

    public float getTargetPosition() {
        return this.f725;
    }

    public Bundle getTransitionState() {
        qm1 qm1Var = this.f757;
        if (qm1Var == null) {
            qm1Var = new qm1(this);
            this.f757 = qm1Var;
        }
        MotionLayout motionLayout = qm1Var.f12398;
        qm1Var.f12399 = motionLayout.f707;
        qm1Var.f12402 = motionLayout.f705;
        qm1Var.f12400 = motionLayout.getVelocity();
        qm1Var.f12401 = motionLayout.getProgress();
        qm1 qm1Var2 = this.f757;
        qm1Var2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", qm1Var2.f12401);
        bundle.putFloat("motion.velocity", qm1Var2.f12400);
        bundle.putInt("motion.StartState", qm1Var2.f12402);
        bundle.putInt("motion.EndState", qm1Var2.f12399);
        return bundle;
    }

    public long getTransitionTimeMs() {
        if (this.f708 != null) {
            this.f726 = r0.m9824() / 1000.0f;
        }
        return this.f726 * 1000.0f;
    }

    public float getVelocity() {
        return this.f710;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void loadLayoutDescription(int i2) {
        vm1 vm1Var;
        if (i2 == 0) {
            this.f708 = null;
            return;
        }
        try {
            wm1 wm1Var = new wm1(getContext(), this, i2);
            this.f708 = wm1Var;
            if (this.f706 == -1) {
                this.f706 = wm1Var.m9821();
                this.f705 = this.f708.m9821();
                vm1 vm1Var2 = this.f708.f15836;
                this.f707 = vm1Var2 != null ? vm1Var2.f15368 : -1;
            }
            if (!isAttachedToWindow()) {
                this.f708 = null;
                return;
            }
            try {
                Display display = getDisplay();
                if (display != null) {
                    display.getRotation();
                }
                wm1 wm1Var2 = this.f708;
                if (wm1Var2 != null) {
                    e m9822 = wm1Var2.m9822(this.f706);
                    this.f708.m9811(this);
                    ArrayList arrayList = this.f735;
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((MotionHelper) it.next()).getClass();
                        }
                    }
                    if (m9822 != null) {
                        m9822.m2223(this);
                    }
                    this.f705 = this.f706;
                }
                m2160();
                qm1 qm1Var = this.f757;
                if (qm1Var != null) {
                    if (this.f756) {
                        post(new mm1(0, this));
                        return;
                    } else {
                        qm1Var.m8660();
                        return;
                    }
                }
                wm1 wm1Var3 = this.f708;
                if (wm1Var3 == null || (vm1Var = wm1Var3.f15836) == null || vm1Var.f15354 != 4) {
                    return;
                }
                m2174();
                setState(sm1.f13539);
                setState(sm1.f13541);
            } catch (Exception e) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e);
            }
        } catch (Exception e2) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        vm1 vm1Var;
        int i2;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            display.getRotation();
        }
        wm1 wm1Var = this.f708;
        if (wm1Var != null && (i2 = this.f706) != -1) {
            e m9822 = wm1Var.m9822(i2);
            this.f708.m9811(this);
            ArrayList arrayList = this.f735;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((MotionHelper) it.next()).getClass();
                }
            }
            if (m9822 != null) {
                m9822.m2223(this);
            }
            this.f705 = this.f706;
        }
        m2160();
        qm1 qm1Var = this.f757;
        if (qm1Var != null) {
            if (this.f756) {
                post(new mm1(1, this));
                return;
            } else {
                qm1Var.m8660();
                return;
            }
        }
        wm1 wm1Var2 = this.f708;
        if (wm1Var2 == null || (vm1Var = wm1Var2.f15836) == null || vm1Var.f15354 != 4) {
            return;
        }
        m2174();
        setState(sm1.f13539);
        setState(sm1.f13541);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00ed  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        fs2 fs2Var;
        int i2;
        RectF m5441;
        Iterator it;
        wm1 wm1Var = this.f708;
        if (wm1Var != null && this.f723) {
            ma maVar = wm1Var.f15818;
            if (maVar != null) {
                ArrayList arrayList = (ArrayList) maVar.f9497;
                MotionLayout motionLayout = (MotionLayout) maVar.f9495;
                int currentState = motionLayout.getCurrentState();
                if (currentState != -1) {
                    if (((HashSet) maVar.f9496) == null) {
                        maVar.f9496 = new HashSet();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            w83 w83Var = (w83) it2.next();
                            int childCount = motionLayout.getChildCount();
                            for (int i3 = 0; i3 < childCount; i3++) {
                                View childAt = motionLayout.getChildAt(i3);
                                if (w83Var.m9780(childAt)) {
                                    childAt.getId();
                                    ((HashSet) maVar.f9496).add(childAt);
                                }
                            }
                        }
                    }
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    Rect rect = new Rect();
                    int action = motionEvent.getAction();
                    ArrayList arrayList2 = (ArrayList) maVar.f9491;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        Iterator it3 = ((ArrayList) maVar.f9491).iterator();
                        while (it3.hasNext()) {
                            v83 v83Var = (v83) it3.next();
                            Rect rect2 = v83Var.f15065;
                            if (action != 1) {
                                if (action == 2) {
                                    v83Var.f15075.f7902.getHitRect(rect2);
                                    if (!rect2.contains((int) x, (int) y) && !v83Var.f15072) {
                                        v83Var.m9624();
                                    }
                                }
                            } else if (!v83Var.f15072) {
                                v83Var.m9624();
                            }
                        }
                    }
                    if (action == 0 || action == 1) {
                        wm1 wm1Var2 = motionLayout.f708;
                        e m9822 = wm1Var2 == null ? null : wm1Var2.m9822(currentState);
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            w83 w83Var2 = (w83) it4.next();
                            int i4 = w83Var2.f15626;
                            if (i4 == 1) {
                                if (action == 0) {
                                    it = ((HashSet) maVar.f9496).iterator();
                                    while (it.hasNext()) {
                                        View view = (View) it.next();
                                        if (w83Var2.m9780(view)) {
                                            view.getHitRect(rect);
                                            if (rect.contains((int) x, (int) y)) {
                                                w83Var2.m9779(maVar, (MotionLayout) maVar.f9495, currentState, m9822, view);
                                            }
                                        }
                                    }
                                }
                            } else if (i4 == 2) {
                                if (action == 1) {
                                    it = ((HashSet) maVar.f9496).iterator();
                                    while (it.hasNext()) {
                                    }
                                }
                            } else if (i4 == 3 && action == 0) {
                                it = ((HashSet) maVar.f9496).iterator();
                                while (it.hasNext()) {
                                }
                            }
                        }
                    }
                }
            }
            vm1 vm1Var = this.f708.f15836;
            if (vm1Var != null && !vm1Var.f15358 && (fs2Var = vm1Var.f15356) != null && ((motionEvent.getAction() != 0 || (m5441 = fs2Var.m5441(this, new RectF())) == null || m5441.contains(motionEvent.getX(), motionEvent.getY())) && (i2 = fs2Var.f5749) != -1)) {
                View view2 = this.f750;
                if (view2 == null || view2.getId() != i2) {
                    this.f750 = findViewById(i2);
                }
                View view3 = this.f750;
                if (view3 != null) {
                    float left = view3.getLeft();
                    float top = this.f750.getTop();
                    float right = this.f750.getRight();
                    float bottom = this.f750.getBottom();
                    RectF rectF = this.f749;
                    rectF.set(left, top, right, bottom);
                    if (rectF.contains(motionEvent.getX(), motionEvent.getY()) && !m2168(this.f750.getLeft(), this.f750.getTop(), this.f750, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.f754 = true;
        try {
            if (this.f708 == null) {
                super.onLayout(z, i2, i3, i4, i5);
            } else {
                int i6 = i4 - i2;
                int i7 = i5 - i3;
                if (this.f747 != i6 || this.f746 != i7) {
                    m2162();
                    m2170(true);
                }
                this.f747 = i6;
                this.f746 = i7;
            }
        } finally {
            this.f754 = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fc, code lost:
    
        if (r10 < r11) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0108, code lost:
    
        r10 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0106, code lost:
    
        if (r10 <= r11) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i2, int i3) {
        boolean z;
        float f;
        int childCount;
        Interpolator interpolator;
        if (this.f708 == null) {
            super.onMeasure(i2, i3);
            return;
        }
        boolean z2 = true;
        boolean z3 = (this.f728 == i2 && this.f729 == i3) ? false : true;
        if (this.f752) {
            this.f752 = false;
            m2160();
            m2161();
            z3 = true;
        }
        if (this.mDirtyHierarchy) {
            z3 = true;
        }
        this.f728 = i2;
        this.f729 = i3;
        int m9821 = this.f708.m9821();
        vm1 vm1Var = this.f708.f15836;
        int i4 = vm1Var == null ? -1 : vm1Var.f15368;
        pm1 pm1Var = this.f751;
        if ((!z3 && m9821 == pm1Var.f11751 && i4 == pm1Var.f11752) || this.f705 == -1) {
            if (z3) {
                super.onMeasure(i2, i3);
            }
            z = true;
        } else {
            super.onMeasure(i2, i3);
            pm1Var.m8227(this.f708.m9822(m9821), this.f708.m9822(i4));
            pm1Var.m8228();
            pm1Var.f11751 = m9821;
            pm1Var.f11752 = i4;
            z = false;
        }
        if (this.f731 || z) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int m4940 = this.mLayoutWidget.m4940() + getPaddingRight() + getPaddingLeft();
            int m4945 = this.mLayoutWidget.m4945() + paddingBottom;
            int i5 = this.f759;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                m4940 = (int) ((this.f763 * (this.f760 - r1)) + this.f764);
                requestLayout();
            }
            int i6 = this.f762;
            if (i6 == Integer.MIN_VALUE || i6 == 0) {
                m4945 = (int) ((this.f763 * (this.f761 - r2)) + this.f765);
                requestLayout();
            }
            setMeasuredDimension(m4940, m4945);
        }
        float signum = Math.signum(this.f725 - this.f724);
        long nanoTime = getNanoTime();
        km1 km1Var = this.f709;
        float f2 = this.f724 + (!(km1Var instanceof hi2) ? ((((float) (nanoTime - this.O)) * signum) * 1.0E-9f) / this.f726 : 0.0f);
        if (this.f717) {
            f2 = this.f725;
        }
        if (signum > 0.0f) {
            f = this.f725;
        }
        if (signum <= 0.0f) {
            f = this.f725;
        }
        z2 = false;
        if (km1Var != null && !z2) {
            f2 = this.f720 ? km1Var.getInterpolation(((float) (nanoTime - this.f722)) * 1.0E-9f) : km1Var.getInterpolation(f2);
        }
        if (signum > 0.0f) {
            float f3 = this.f725;
            if (f2 >= f3) {
                f2 = f3;
                this.f763 = f2;
                childCount = getChildCount();
                long nanoTime2 = getNanoTime();
                interpolator = this.f711;
                if (interpolator != null) {
                    f2 = interpolator.getInterpolation(f2);
                }
                float f4 = f2;
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = getChildAt(i7);
                    jm1 jm1Var = (jm1) this.f721.get(childAt);
                    if (jm1Var != null) {
                        jm1Var.m6336(f4, nanoTime2, childAt, this.f753);
                    }
                }
                if (this.f731) {
                    return;
                }
                requestLayout();
                return;
            }
        }
        if (signum <= 0.0f) {
            float f5 = this.f725;
            if (f2 <= f5) {
                f2 = f5;
            }
        }
        this.f763 = f2;
        childCount = getChildCount();
        long nanoTime22 = getNanoTime();
        interpolator = this.f711;
        if (interpolator != null) {
        }
        float f42 = f2;
        while (i7 < childCount) {
        }
        if (this.f731) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // i.zo1
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr, int i4) {
        vm1 vm1Var;
        boolean z;
        float f;
        fs2 fs2Var;
        float f2;
        fs2 fs2Var2;
        fs2 fs2Var3;
        fs2 fs2Var4;
        int i5;
        wm1 wm1Var = this.f708;
        if (wm1Var == null || (vm1Var = wm1Var.f15836) == null || (z = vm1Var.f15358)) {
            return;
        }
        int i6 = -1;
        if (z || (fs2Var4 = vm1Var.f15356) == null || (i5 = fs2Var4.f5749) == -1 || view.getId() == i5) {
            vm1 vm1Var2 = wm1Var.f15836;
            if ((vm1Var2 == null || (fs2Var3 = vm1Var2.f15356) == null) ? false : fs2Var3.f5768) {
                fs2 fs2Var5 = vm1Var.f15356;
                if (fs2Var5 != null && (fs2Var5.f5760 & 4) != 0) {
                    i6 = i3;
                }
                float f3 = this.f727;
                if ((f3 == 1.0f || f3 == 0.0f) && view.canScrollVertically(i6)) {
                    return;
                }
            }
            fs2 fs2Var6 = vm1Var.f15356;
            if (fs2Var6 == null || (fs2Var6.f5760 & 1) == 0) {
                f = 0.0f;
            } else {
                float f4 = i2;
                float f5 = i3;
                vm1 vm1Var3 = wm1Var.f15836;
                if (vm1Var3 == null || (fs2Var2 = vm1Var3.f15356) == null) {
                    f = 0.0f;
                    f2 = 0.0f;
                } else {
                    float[] fArr = fs2Var2.f5744;
                    f = 0.0f;
                    fs2Var2.f5741.m2163(fs2Var2.f5751, fs2Var2.f5741.getProgress(), fs2Var2.f5755, fs2Var2.f5754, fArr);
                    float f6 = fs2Var2.f5745;
                    if (f6 != 0.0f) {
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f2 = (f4 * f6) / fArr[0];
                    } else {
                        if (fArr[1] == 0.0f) {
                            fArr[1] = 1.0E-7f;
                        }
                        f2 = (f5 * fs2Var2.f5746) / fArr[1];
                    }
                }
                float f7 = this.f724;
                if ((f7 <= f && f2 < f) || (f7 >= 1.0f && f2 > f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new zh1((ViewGroup) view, 15));
                    return;
                }
            }
            float f8 = this.f727;
            long nanoTime = getNanoTime();
            float f9 = i2;
            this.f742 = f9;
            float f10 = i3;
            this.f740 = f10;
            this.f743 = (float) ((nanoTime - this.f745) * 1.0E-9d);
            this.f745 = nanoTime;
            vm1 vm1Var4 = wm1Var.f15836;
            if (vm1Var4 != null && (fs2Var = vm1Var4.f15356) != null) {
                float[] fArr2 = fs2Var.f5744;
                MotionLayout motionLayout = fs2Var.f5741;
                float progress = motionLayout.getProgress();
                if (!fs2Var.f5743) {
                    fs2Var.f5743 = true;
                    motionLayout.setProgress(progress);
                }
                fs2Var.f5741.m2163(fs2Var.f5751, progress, fs2Var.f5755, fs2Var.f5754, fArr2);
                if (Math.abs((fs2Var.f5746 * fArr2[1]) + (fs2Var.f5745 * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f11 = fs2Var.f5745;
                float max = Math.max(Math.min(progress + (f11 != f ? (f9 * f11) / fArr2[0] : (f10 * fs2Var.f5746) / fArr2[1]), 1.0f), f);
                if (max != motionLayout.getProgress()) {
                    motionLayout.setProgress(max);
                }
            }
            if (f8 != this.f727) {
                iArr[0] = i2;
                iArr[1] = i3;
            }
            m2170(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.f741 = true;
        }
    }

    @Override // i.zo1
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6) {
    }

    @Override // i.ap1
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (this.f741 || i2 != 0 || i3 != 0) {
            iArr[0] = iArr[0] + i4;
            iArr[1] = iArr[1] + i5;
        }
        this.f741 = false;
    }

    @Override // i.zo1
    public final void onNestedScrollAccepted(View view, View view2, int i2, int i3) {
        this.f745 = getNanoTime();
        this.f743 = 0.0f;
        this.f742 = 0.0f;
        this.f740 = 0.0f;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        fs2 fs2Var;
        wm1 wm1Var = this.f708;
        if (wm1Var != null) {
            boolean isRtl = isRtl();
            wm1Var.f15825 = isRtl;
            vm1 vm1Var = wm1Var.f15836;
            if (vm1Var == null || (fs2Var = vm1Var.f15356) == null) {
                return;
            }
            fs2Var.m5443(isRtl);
        }
    }

    @Override // i.zo1
    public final boolean onStartNestedScroll(View view, View view2, int i2, int i3) {
        vm1 vm1Var;
        fs2 fs2Var;
        wm1 wm1Var = this.f708;
        return (wm1Var == null || (vm1Var = wm1Var.f15836) == null || (fs2Var = vm1Var.f15356) == null || (fs2Var.f5760 & 2) != 0) ? false : true;
    }

    @Override // i.zo1
    public final void onStopNestedScroll(View view, int i2) {
        fs2 fs2Var;
        int i3;
        wm1 wm1Var = this.f708;
        if (wm1Var != null) {
            float f = this.f743;
            if (f != 0.0f) {
                float f2 = this.f742 / f;
                float f3 = this.f740 / f;
                vm1 vm1Var = wm1Var.f15836;
                if (vm1Var == null || (fs2Var = vm1Var.f15356) == null) {
                    return;
                }
                float[] fArr = fs2Var.f5744;
                fs2Var.f5743 = false;
                MotionLayout motionLayout = fs2Var.f5741;
                float progress = motionLayout.getProgress();
                fs2Var.f5741.m2163(fs2Var.f5751, progress, fs2Var.f5755, fs2Var.f5754, fArr);
                float f4 = fs2Var.f5745;
                float f5 = f4 != 0.0f ? (f2 * f4) / fArr[0] : (f3 * fs2Var.f5746) / fArr[1];
                if (!Float.isNaN(f5)) {
                    progress += f5 / 3.0f;
                }
                if (progress == 0.0f || progress == 1.0f || (i3 = fs2Var.f5758) == 3) {
                    return;
                }
                motionLayout.m2176(((double) progress) >= 0.5d ? 1.0f : 0.0f, f5, i3);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:228:0x0544, code lost:
    
        if (1.0f > r6) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0550, code lost:
    
        if (1.0f > r5) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0755, code lost:
    
        if (1.0f > r6) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0762, code lost:
    
        if (1.0f > r4) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00de, code lost:
    
        if (r8.contains(r14.getX(), r14.getY()) == false) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x07b5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wm1 wm1Var;
        vm1 vm1Var;
        boolean z;
        mz mzVar;
        mz mzVar2;
        fs2 fs2Var;
        int i2;
        char c;
        char c2;
        int i3;
        float f;
        float f2;
        int i4;
        char c3;
        char c4;
        VelocityTracker velocityTracker;
        float yVelocity;
        boolean z2;
        View findViewById;
        float right;
        int i5;
        int i6;
        float f3;
        double d;
        int i7;
        int i8;
        float f4;
        int i9;
        View findViewById2;
        boolean z3;
        float f5;
        float[] fArr;
        float f6;
        VelocityTracker velocityTracker2;
        boolean z4;
        MotionEvent motionEvent2;
        vm1 vm1Var2;
        int i10;
        Iterator it;
        RectF rectF;
        float f7;
        vm1 vm1Var3;
        float f8;
        float f9;
        wm1 wm1Var2 = this.f708;
        if (wm1Var2 == null || !this.f723 || !wm1Var2.m9814() || ((vm1Var = (wm1Var = this.f708).f15836) != null && vm1Var.f15358)) {
            return super.onTouchEvent(motionEvent);
        }
        int currentState = getCurrentState();
        MotionLayout motionLayout = wm1Var.f15835;
        RectF rectF2 = new RectF();
        mz mzVar3 = wm1Var.f15826;
        if (mzVar3 == null) {
            motionLayout.getClass();
            mzVar3 = mz.f9935;
            mzVar3.f9939 = VelocityTracker.obtain();
            wm1Var.f15826 = mzVar3;
        }
        VelocityTracker velocityTracker3 = (VelocityTracker) mzVar3.f9939;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
        }
        if (currentState != -1) {
            int action = motionEvent.getAction();
            if (action == 0) {
                wm1Var.f15819 = motionEvent.getRawX();
                wm1Var.f15820 = motionEvent.getRawY();
                wm1Var.f15824 = motionEvent;
                wm1Var.f15821 = false;
                fs2 fs2Var2 = wm1Var.f15836.f15356;
                if (fs2Var2 != null) {
                    RectF m5442 = fs2Var2.m5442(motionLayout, rectF2);
                    if (m5442 != null && !m5442.contains(wm1Var.f15824.getX(), wm1Var.f15824.getY())) {
                        wm1Var.f15824 = null;
                        wm1Var.f15821 = true;
                        z = true;
                        vm1 vm1Var4 = this.f708.f15836;
                        return (vm1Var4.f15352 & 4) != 0 ? vm1Var4.f15356.f5743 : z;
                    }
                    RectF m5441 = wm1Var.f15836.f15356.m5441(motionLayout, rectF2);
                    if (m5441 == null || m5441.contains(wm1Var.f15824.getX(), wm1Var.f15824.getY())) {
                        wm1Var.f15822 = false;
                    } else {
                        wm1Var.f15822 = true;
                    }
                    fs2 fs2Var3 = wm1Var.f15836.f15356;
                    float f10 = wm1Var.f15819;
                    float f11 = wm1Var.f15820;
                    fs2Var3.f5747 = f10;
                    fs2Var3.f5740 = f11;
                }
            } else if (action == 2 && !wm1Var.f15821) {
                float rawY = motionEvent.getRawY() - wm1Var.f15820;
                float rawX = motionEvent.getRawX() - wm1Var.f15819;
                if ((rawX != 0.0d || rawY != 0.0d) && (motionEvent2 = wm1Var.f15824) != null) {
                    if (currentState != -1) {
                        gb gbVar = wm1Var.f15834;
                        if (gbVar == null || (i10 = gbVar.m5517(currentState)) == -1) {
                            i10 = currentState;
                        }
                        ArrayList arrayList = new ArrayList();
                        Iterator it2 = wm1Var.f15829.iterator();
                        while (it2.hasNext()) {
                            vm1 vm1Var5 = (vm1) it2.next();
                            if (vm1Var5.f15361 == i10 || vm1Var5.f15368 == i10) {
                                arrayList.add(vm1Var5);
                            }
                        }
                        RectF rectF3 = new RectF();
                        Iterator it3 = arrayList.iterator();
                        float f12 = 0.0f;
                        vm1Var2 = null;
                        while (it3.hasNext()) {
                            vm1 vm1Var6 = (vm1) it3.next();
                            if (vm1Var6.f15358) {
                                it = it3;
                            } else {
                                fs2 fs2Var4 = vm1Var6.f15356;
                                if (fs2Var4 != null) {
                                    fs2Var4.m5443(wm1Var.f15825);
                                    RectF m54412 = vm1Var6.f15356.m5441(motionLayout, rectF3);
                                    if (m54412 != null) {
                                        it = it3;
                                    } else {
                                        it = it3;
                                    }
                                    RectF m54422 = vm1Var6.f15356.m5442(motionLayout, rectF3);
                                    if (m54422 == null || m54422.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                        fs2 fs2Var5 = vm1Var6.f15356;
                                        float f13 = (fs2Var5.f5746 * rawY) + (fs2Var5.f5745 * rawX);
                                        if (fs2Var5.f5753) {
                                            float x = motionEvent2.getX();
                                            vm1Var6.f15356.getClass();
                                            float y = motionEvent2.getY();
                                            vm1Var6.f15356.getClass();
                                            rectF = rectF3;
                                            f7 = f12;
                                            vm1Var3 = vm1Var2;
                                            f8 = rawY;
                                            f9 = rawX;
                                            f13 = ((float) (Math.atan2(rawY + r11, rawX + r7) - Math.atan2(x - 0.5f, y - 0.5f))) * 10.0f;
                                        } else {
                                            rectF = rectF3;
                                            f7 = f12;
                                            vm1Var3 = vm1Var2;
                                            f8 = rawY;
                                            f9 = rawX;
                                        }
                                        float f14 = f13 * (vm1Var6.f15368 == currentState ? -1.0f : 1.1f);
                                        if (f14 > f7) {
                                            f12 = f14;
                                            vm1Var2 = vm1Var6;
                                            rawY = f8;
                                            it3 = it;
                                            rectF3 = rectF;
                                            rawX = f9;
                                        }
                                        f12 = f7;
                                        vm1Var2 = vm1Var3;
                                        rawY = f8;
                                        it3 = it;
                                        rectF3 = rectF;
                                        rawX = f9;
                                    }
                                } else {
                                    it = it3;
                                }
                            }
                            rectF = rectF3;
                            f7 = f12;
                            vm1Var3 = vm1Var2;
                            f8 = rawY;
                            f9 = rawX;
                            f12 = f7;
                            vm1Var2 = vm1Var3;
                            rawY = f8;
                            it3 = it;
                            rectF3 = rectF;
                            rawX = f9;
                        }
                    } else {
                        vm1Var2 = wm1Var.f15836;
                    }
                    if (vm1Var2 != null) {
                        setTransition(vm1Var2);
                        RectF m54413 = wm1Var.f15836.f15356.m5441(motionLayout, rectF2);
                        wm1Var.f15822 = (m54413 == null || m54413.contains(wm1Var.f15824.getX(), wm1Var.f15824.getY())) ? false : true;
                        fs2 fs2Var6 = wm1Var.f15836.f15356;
                        float f15 = wm1Var.f15819;
                        float f16 = wm1Var.f15820;
                        fs2Var6.f5747 = f15;
                        fs2Var6.f5740 = f16;
                        fs2Var6.f5743 = false;
                    }
                }
            }
            z = true;
            vm1 vm1Var42 = this.f708.f15836;
            if ((vm1Var42.f15352 & 4) != 0) {
            }
        }
        if (!wm1Var.f15821) {
            vm1 vm1Var7 = wm1Var.f15836;
            if (vm1Var7 != null && (fs2Var = vm1Var7.f15356) != null) {
                float[] fArr2 = fs2Var.f5744;
                if (!wm1Var.f15822) {
                    mz mzVar4 = wm1Var.f15826;
                    MotionLayout motionLayout2 = fs2Var.f5741;
                    boolean z5 = fs2Var.f5753;
                    sm1 sm1Var = sm1.f13540;
                    if (z5) {
                        int[] iArr = fs2Var.f5748;
                        VelocityTracker velocityTracker4 = (VelocityTracker) mzVar4.f9939;
                        if (velocityTracker4 != null) {
                            velocityTracker4.addMovement(motionEvent);
                        }
                        int action2 = motionEvent.getAction();
                        if (action2 != 0) {
                            if (action2 == 1) {
                                fs2Var.f5743 = false;
                                VelocityTracker velocityTracker5 = (VelocityTracker) mzVar4.f9939;
                                if (velocityTracker5 != null) {
                                    velocityTracker5.computeCurrentVelocity(16);
                                }
                                VelocityTracker velocityTracker6 = (VelocityTracker) mzVar4.f9939;
                                float xVelocity = velocityTracker6 != null ? velocityTracker6.getXVelocity() : 0.0f;
                                VelocityTracker velocityTracker7 = (VelocityTracker) mzVar4.f9939;
                                float yVelocity2 = velocityTracker7 != null ? velocityTracker7.getYVelocity() : 0.0f;
                                float progress = motionLayout2.getProgress();
                                float width = motionLayout2.getWidth() / 2.0f;
                                float height = motionLayout2.getHeight() / 2.0f;
                                int i11 = fs2Var.f5752;
                                if (i11 != -1) {
                                    findViewById = motionLayout2.findViewById(i11);
                                    motionLayout2.getLocationOnScreen(iArr);
                                    right = ((findViewById.getRight() + findViewById.getLeft()) / 2.0f) + iArr[0];
                                    i5 = iArr[1];
                                } else {
                                    int i12 = fs2Var.f5751;
                                    if (i12 != -1) {
                                        findViewById = motionLayout2.findViewById(((jm1) motionLayout2.f721.get(motionLayout2.findViewById(i12))).f7896.f14186);
                                        motionLayout2.getLocationOnScreen(iArr);
                                        right = ((findViewById.getRight() + findViewById.getLeft()) / 2.0f) + iArr[0];
                                        i5 = iArr[1];
                                    }
                                    float rawX2 = motionEvent.getRawX() - width;
                                    float rawY2 = motionEvent.getRawY() - height;
                                    double degrees = Math.toDegrees(Math.atan2(rawY2, rawX2));
                                    i6 = fs2Var.f5751;
                                    if (i6 == -1) {
                                        f3 = rawY2;
                                        d = degrees;
                                        i7 = 7;
                                        i8 = 3;
                                        fs2Var.f5741.m2163(i6, progress, fs2Var.f5755, fs2Var.f5754, fArr2);
                                        fArr2[1] = (float) Math.toDegrees(fArr2[1]);
                                    } else {
                                        f3 = rawY2;
                                        d = degrees;
                                        i7 = 7;
                                        i8 = 3;
                                        fArr2[1] = 360.0f;
                                    }
                                    float degrees2 = ((float) (Math.toDegrees(Math.atan2(yVelocity2 + f3, xVelocity + rawX2)) - d)) * 62.5f;
                                    f4 = Float.isNaN(degrees2) ? (((degrees2 * 3.0f) * fs2Var.f5762) / fArr2[1]) + progress : progress;
                                    if (f4 != 0.0f || f4 == 1.0f || (i9 = fs2Var.f5758) == i8) {
                                        if (0.0f < f4) {
                                        }
                                        motionLayout2.setState(sm1Var);
                                    } else {
                                        float f17 = (degrees2 * fs2Var.f5762) / fArr2[1];
                                        float f18 = ((double) f4) < 0.5d ? 0.0f : 1.0f;
                                        if (i9 == 6) {
                                            if (progress + f17 < 0.0f) {
                                                f17 = Math.abs(f17);
                                            }
                                            f18 = 1.0f;
                                        }
                                        if (fs2Var.f5758 == i7) {
                                            if (progress + f17 > 1.0f) {
                                                f17 = -Math.abs(f17);
                                            }
                                            f18 = 0.0f;
                                        }
                                        motionLayout2.m2176(f18, f17 * 3.0f, fs2Var.f5758);
                                        if (0.0f < progress) {
                                        }
                                        motionLayout2.setState(sm1Var);
                                    }
                                }
                                View view = findViewById;
                                width = right;
                                height = ((view.getBottom() + view.getTop()) / 2.0f) + i5;
                                float rawX22 = motionEvent.getRawX() - width;
                                float rawY22 = motionEvent.getRawY() - height;
                                double degrees3 = Math.toDegrees(Math.atan2(rawY22, rawX22));
                                i6 = fs2Var.f5751;
                                if (i6 == -1) {
                                }
                                float degrees22 = ((float) (Math.toDegrees(Math.atan2(yVelocity2 + f3, xVelocity + rawX22)) - d)) * 62.5f;
                                if (Float.isNaN(degrees22)) {
                                }
                                if (f4 != 0.0f) {
                                }
                                if (0.0f < f4) {
                                }
                                motionLayout2.setState(sm1Var);
                            } else if (action2 == 2) {
                                motionEvent.getRawY();
                                motionEvent.getRawX();
                                float width2 = motionLayout2.getWidth() / 2.0f;
                                float height2 = motionLayout2.getHeight() / 2.0f;
                                int i13 = fs2Var.f5752;
                                if (i13 != -1) {
                                    View findViewById3 = motionLayout2.findViewById(i13);
                                    motionLayout2.getLocationOnScreen(iArr);
                                    float right2 = iArr[0] + ((findViewById3.getRight() + findViewById3.getLeft()) / 2.0f);
                                    float bottom = iArr[1] + ((findViewById3.getBottom() + findViewById3.getTop()) / 2.0f);
                                    width2 = right2;
                                    height2 = bottom;
                                } else {
                                    int i14 = fs2Var.f5751;
                                    if (i14 != -1 && (findViewById2 = motionLayout2.findViewById(((jm1) motionLayout2.f721.get(motionLayout2.findViewById(i14))).f7896.f14186)) != null) {
                                        motionLayout2.getLocationOnScreen(iArr);
                                        width2 = iArr[0] + ((findViewById2.getRight() + findViewById2.getLeft()) / 2.0f);
                                        height2 = ((findViewById2.getBottom() + findViewById2.getTop()) / 2.0f) + iArr[1];
                                    }
                                }
                                float rawX3 = motionEvent.getRawX() - width2;
                                float rawY3 = motionEvent.getRawY() - height2;
                                float atan2 = (float) (((Math.atan2(motionEvent.getRawY() - height2, motionEvent.getRawX() - width2) - Math.atan2(fs2Var.f5740 - height2, fs2Var.f5747 - width2)) * 180.0d) / 3.141592653589793d);
                                if (atan2 > 330.0f) {
                                    atan2 -= 360.0f;
                                } else if (atan2 < -330.0f) {
                                    atan2 += 360.0f;
                                }
                                float f19 = atan2;
                                if (Math.abs(f19) > 0.01d || fs2Var.f5743) {
                                    float progress2 = motionLayout2.getProgress();
                                    if (fs2Var.f5743) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                        fs2Var.f5743 = true;
                                        motionLayout2.setProgress(progress2);
                                    }
                                    int i15 = fs2Var.f5751;
                                    boolean z6 = z3;
                                    if (i15 != -1) {
                                        f5 = f19;
                                        fArr = fArr2;
                                        f6 = 1.0f;
                                        fs2Var.f5741.m2163(i15, progress2, fs2Var.f5755, fs2Var.f5754, fArr);
                                        fArr[z6 ? 1 : 0] = (float) Math.toDegrees(fArr[z6 ? 1 : 0]);
                                    } else {
                                        f5 = f19;
                                        fArr = fArr2;
                                        f6 = 1.0f;
                                        fArr[z6 ? 1 : 0] = 360.0f;
                                    }
                                    float max = Math.max(Math.min(((fs2Var.f5762 * f5) / fArr[z6 ? 1 : 0]) + progress2, f6), 0.0f);
                                    float progress3 = motionLayout2.getProgress();
                                    if (max != progress3) {
                                        if (progress3 != 0.0f) {
                                            z4 = progress3 != f6;
                                            motionLayout2.setProgress(max);
                                            velocityTracker2 = (VelocityTracker) mzVar4.f9939;
                                            if (velocityTracker2 != null) {
                                                velocityTracker2.computeCurrentVelocity(1000);
                                            }
                                            VelocityTracker velocityTracker8 = (VelocityTracker) mzVar4.f9939;
                                            float xVelocity2 = velocityTracker8 == null ? velocityTracker8.getXVelocity() : 0.0f;
                                            VelocityTracker velocityTracker9 = (VelocityTracker) mzVar4.f9939;
                                            double yVelocity3 = velocityTracker9 == null ? velocityTracker9.getYVelocity() : 0.0f;
                                            double d2 = xVelocity2;
                                            yVelocity = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(yVelocity3, d2) - r26) * Math.hypot(yVelocity3, d2)) / Math.hypot(rawX3, rawY3)));
                                            motionLayout2.f710 = yVelocity;
                                            fs2Var.f5747 = motionEvent.getRawX();
                                            fs2Var.f5740 = motionEvent.getRawY();
                                        }
                                        motionLayout2.m2169(z4);
                                        motionLayout2.setProgress(max);
                                        velocityTracker2 = (VelocityTracker) mzVar4.f9939;
                                        if (velocityTracker2 != null) {
                                        }
                                        VelocityTracker velocityTracker82 = (VelocityTracker) mzVar4.f9939;
                                        if (velocityTracker82 == null) {
                                        }
                                        VelocityTracker velocityTracker92 = (VelocityTracker) mzVar4.f9939;
                                        double yVelocity32 = velocityTracker92 == null ? velocityTracker92.getYVelocity() : 0.0f;
                                        double d22 = xVelocity2;
                                        yVelocity = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(yVelocity32, d22) - r26) * Math.hypot(yVelocity32, d22)) / Math.hypot(rawX3, rawY3)));
                                        motionLayout2.f710 = yVelocity;
                                        fs2Var.f5747 = motionEvent.getRawX();
                                        fs2Var.f5740 = motionEvent.getRawY();
                                    } else {
                                        motionLayout2.f710 = 0.0f;
                                        fs2Var.f5747 = motionEvent.getRawX();
                                        fs2Var.f5740 = motionEvent.getRawY();
                                    }
                                }
                            }
                        }
                        fs2Var.f5747 = motionEvent.getRawX();
                        fs2Var.f5740 = motionEvent.getRawY();
                        fs2Var.f5743 = false;
                    } else {
                        VelocityTracker velocityTracker10 = (VelocityTracker) mzVar4.f9939;
                        if (velocityTracker10 != null) {
                            velocityTracker10.addMovement(motionEvent);
                        }
                        int action3 = motionEvent.getAction();
                        if (action3 != 0) {
                            if (action3 == 1) {
                                fs2Var.f5743 = false;
                                VelocityTracker velocityTracker11 = (VelocityTracker) mzVar4.f9939;
                                if (velocityTracker11 != null) {
                                    velocityTracker11.computeCurrentVelocity(1000);
                                }
                                VelocityTracker velocityTracker12 = (VelocityTracker) mzVar4.f9939;
                                float xVelocity3 = velocityTracker12 != null ? velocityTracker12.getXVelocity() : 0.0f;
                                VelocityTracker velocityTracker13 = (VelocityTracker) mzVar4.f9939;
                                float yVelocity4 = velocityTracker13 != null ? velocityTracker13.getYVelocity() : 0.0f;
                                float progress4 = motionLayout2.getProgress();
                                int i16 = fs2Var.f5751;
                                MotionLayout motionLayout3 = fs2Var.f5741;
                                if (i16 != -1) {
                                    i2 = 3;
                                    motionLayout3.m2163(i16, progress4, fs2Var.f5755, fs2Var.f5754, fArr2);
                                    c = 1;
                                    c2 = 0;
                                } else {
                                    i2 = 3;
                                    float min = Math.min(motionLayout3.getWidth(), motionLayout2.getHeight());
                                    c = 1;
                                    fArr2[1] = fs2Var.f5746 * min;
                                    c2 = 0;
                                    fArr2[0] = min * fs2Var.f5745;
                                }
                                float f20 = fs2Var.f5745 != 0.0f ? xVelocity3 / fArr2[c2] : yVelocity4 / fArr2[c];
                                float f21 = !Float.isNaN(f20) ? (f20 / 3.0f) + progress4 : progress4;
                                if (f21 == 0.0f || f21 == 1.0f || (i3 = fs2Var.f5758) == i2) {
                                    if (0.0f < f21) {
                                    }
                                    motionLayout2.setState(sm1Var);
                                } else {
                                    float f22 = ((double) f21) < 0.5d ? 0.0f : 1.0f;
                                    if (i3 == 6) {
                                        if (progress4 + f20 < 0.0f) {
                                            f20 = Math.abs(f20);
                                        }
                                        f22 = 1.0f;
                                    }
                                    if (fs2Var.f5758 == 7) {
                                        if (progress4 + f20 > 1.0f) {
                                            f20 = -Math.abs(f20);
                                        }
                                        f = 0.0f;
                                    } else {
                                        f = f22;
                                    }
                                    motionLayout2.m2176(f, f20, fs2Var.f5758);
                                    if (0.0f < progress4) {
                                    }
                                    motionLayout2.setState(sm1Var);
                                }
                            } else if (action3 == 2) {
                                float rawY4 = motionEvent.getRawY() - fs2Var.f5740;
                                float rawX4 = motionEvent.getRawX() - fs2Var.f5747;
                                if (Math.abs((fs2Var.f5746 * rawY4) + (fs2Var.f5745 * rawX4)) > fs2Var.f5761 || fs2Var.f5743) {
                                    float progress5 = motionLayout2.getProgress();
                                    if (!fs2Var.f5743) {
                                        fs2Var.f5743 = true;
                                        motionLayout2.setProgress(progress5);
                                    }
                                    int i17 = fs2Var.f5751;
                                    MotionLayout motionLayout4 = fs2Var.f5741;
                                    if (i17 != -1) {
                                        f2 = rawX4;
                                        i4 = 6;
                                        motionLayout4.m2163(i17, progress5, fs2Var.f5755, fs2Var.f5754, fArr2);
                                        c3 = 1;
                                        c4 = 0;
                                    } else {
                                        f2 = rawX4;
                                        i4 = 6;
                                        float min2 = Math.min(motionLayout4.getWidth(), motionLayout2.getHeight());
                                        c3 = 1;
                                        fArr2[1] = fs2Var.f5746 * min2;
                                        c4 = 0;
                                        fArr2[0] = min2 * fs2Var.f5745;
                                    }
                                    if (Math.abs(((fs2Var.f5746 * fArr2[c3]) + (fs2Var.f5745 * fArr2[c4])) * fs2Var.f5762) < 0.01d) {
                                        fArr2[0] = 0.01f;
                                        fArr2[c3] = 0.01f;
                                    }
                                    float max2 = Math.max(Math.min(progress5 + (fs2Var.f5745 != 0.0f ? f2 / fArr2[0] : rawY4 / fArr2[c3]), 1.0f), 0.0f);
                                    if (fs2Var.f5758 == i4) {
                                        max2 = Math.max(max2, 0.01f);
                                    }
                                    if (fs2Var.f5758 == 7) {
                                        max2 = Math.min(max2, 0.99f);
                                    }
                                    float progress6 = motionLayout2.getProgress();
                                    if (max2 != progress6) {
                                        if (progress6 != 0.0f) {
                                            z2 = progress6 != 1.0f;
                                            motionLayout2.setProgress(max2);
                                            velocityTracker = (VelocityTracker) mzVar4.f9939;
                                            if (velocityTracker != null) {
                                                velocityTracker.computeCurrentVelocity(1000);
                                            }
                                            VelocityTracker velocityTracker14 = (VelocityTracker) mzVar4.f9939;
                                            float xVelocity4 = velocityTracker14 == null ? velocityTracker14.getXVelocity() : 0.0f;
                                            VelocityTracker velocityTracker15 = (VelocityTracker) mzVar4.f9939;
                                            yVelocity = fs2Var.f5745 == 0.0f ? xVelocity4 / fArr2[0] : (velocityTracker15 == null ? velocityTracker15.getYVelocity() : 0.0f) / fArr2[1];
                                            motionLayout2.f710 = yVelocity;
                                            fs2Var.f5747 = motionEvent.getRawX();
                                            fs2Var.f5740 = motionEvent.getRawY();
                                        }
                                        motionLayout2.m2169(z2);
                                        motionLayout2.setProgress(max2);
                                        velocityTracker = (VelocityTracker) mzVar4.f9939;
                                        if (velocityTracker != null) {
                                        }
                                        VelocityTracker velocityTracker142 = (VelocityTracker) mzVar4.f9939;
                                        if (velocityTracker142 == null) {
                                        }
                                        VelocityTracker velocityTracker152 = (VelocityTracker) mzVar4.f9939;
                                        if (fs2Var.f5745 == 0.0f) {
                                        }
                                        motionLayout2.f710 = yVelocity;
                                        fs2Var.f5747 = motionEvent.getRawX();
                                        fs2Var.f5740 = motionEvent.getRawY();
                                    } else {
                                        motionLayout2.f710 = 0.0f;
                                        fs2Var.f5747 = motionEvent.getRawX();
                                        fs2Var.f5740 = motionEvent.getRawY();
                                    }
                                }
                            }
                        }
                        fs2Var.f5747 = motionEvent.getRawX();
                        fs2Var.f5740 = motionEvent.getRawY();
                        fs2Var.f5743 = false;
                    }
                    vm1 vm1Var422 = this.f708.f15836;
                    if ((vm1Var422.f15352 & 4) != 0) {
                    }
                }
            }
            wm1Var.f15819 = motionEvent.getRawX();
            wm1Var.f15820 = motionEvent.getRawY();
            z = true;
            if (motionEvent.getAction() == 1 && (mzVar = wm1Var.f15826) != null) {
                VelocityTracker velocityTracker16 = (VelocityTracker) mzVar.f9939;
                if (velocityTracker16 != null) {
                    velocityTracker16.recycle();
                    mzVar2 = null;
                    mzVar.f9939 = null;
                } else {
                    mzVar2 = null;
                }
                wm1Var.f15826 = mzVar2;
                int i18 = this.f706;
                if (i18 != -1) {
                    wm1Var.m9823(i18, this);
                }
            }
            vm1 vm1Var4222 = this.f708.f15836;
            if ((vm1Var4222.f15352 & 4) != 0) {
            }
        }
        z = true;
        vm1 vm1Var42222 = this.f708.f15836;
        if ((vm1Var42222.f15352 & 4) != 0) {
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            CopyOnWriteArrayList copyOnWriteArrayList = this.f738;
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList();
                this.f738 = copyOnWriteArrayList;
            }
            copyOnWriteArrayList.add(motionHelper);
            if (motionHelper.f702) {
                ArrayList arrayList = this.f736;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f736 = arrayList;
                }
                arrayList.add(motionHelper);
            }
            if (motionHelper.f700) {
                ArrayList arrayList2 = this.f734;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.f734 = arrayList2;
                }
                arrayList2.add(motionHelper);
            }
            if (motionHelper instanceof MotionEffect) {
                ArrayList arrayList3 = this.f735;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    this.f735 = arrayList3;
                }
                arrayList3.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.f736;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.f734;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void parseLayoutDescription(int i2) {
        this.mConstraintLayoutSpec = null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        wm1 wm1Var;
        vm1 vm1Var;
        if (!this.f731 && this.f706 == -1 && (wm1Var = this.f708) != null && (vm1Var = wm1Var.f15836) != null) {
            int i2 = vm1Var.f15351;
            if (i2 == 0) {
                return;
            }
            if (i2 == 2) {
                int childCount = getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    ((jm1) this.f721.get(getChildAt(i3))).f7897 = true;
                }
                return;
            }
        }
        super.requestLayout();
    }

    public void setDebugMode(int i2) {
        this.f716 = i2;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z) {
        this.f756 = z;
    }

    public void setInteractionEnabled(boolean z) {
        this.f723 = z;
    }

    public void setInterpolatedProgress(float f) {
        if (this.f708 != null) {
            setState(sm1.f13541);
            Interpolator m9816 = this.f708.m9816();
            if (m9816 != null) {
                f = m9816.getInterpolation(f);
            }
        }
        setProgress(f);
    }

    public void setOnHide(float f) {
        ArrayList arrayList = this.f734;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((MotionHelper) this.f734.get(i2)).setProgress(f);
            }
        }
    }

    public void setOnShow(float f) {
        ArrayList arrayList = this.f736;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((MotionHelper) this.f736.get(i2)).setProgress(f);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5.f724 == 0.0f) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        setState(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0054, code lost:
    
        if (r5.f724 == 1.0f) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setProgress(float f) {
        if (!isAttachedToWindow()) {
            qm1 qm1Var = this.f757;
            if (qm1Var == null) {
                qm1Var = new qm1(this);
                this.f757 = qm1Var;
            }
            qm1Var.f12401 = f;
            return;
        }
        sm1 sm1Var = sm1.f13540;
        sm1 sm1Var2 = sm1.f13541;
        if (f <= 0.0f) {
            if (this.f724 == 1.0f && this.f706 == this.f707) {
                setState(sm1Var2);
            }
            this.f706 = this.f705;
        } else if (f >= 1.0f) {
            if (this.f724 == 0.0f && this.f706 == this.f705) {
                setState(sm1Var2);
            }
            this.f706 = this.f707;
        } else {
            this.f706 = -1;
            setState(sm1Var2);
        }
        if (this.f708 != null) {
            this.f717 = true;
            this.f725 = f;
            this.f727 = f;
            this.O = -1L;
            this.f722 = -1L;
            this.f709 = null;
            this.f718 = true;
            invalidate();
        }
    }

    public void setScene(wm1 wm1Var) {
        fs2 fs2Var;
        this.f708 = wm1Var;
        boolean isRtl = isRtl();
        wm1Var.f15825 = isRtl;
        vm1 vm1Var = wm1Var.f15836;
        if (vm1Var != null && (fs2Var = vm1Var.f15356) != null) {
            fs2Var.m5443(isRtl);
        }
        m2162();
    }

    public void setStartState(int i2) {
        if (isAttachedToWindow()) {
            this.f706 = i2;
            return;
        }
        qm1 qm1Var = this.f757;
        if (qm1Var == null) {
            qm1Var = new qm1(this);
            this.f757 = qm1Var;
        }
        qm1Var.f12402 = i2;
        qm1Var.f12399 = i2;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void setState(int i2, int i3, int i4) {
        setState(sm1.f13539);
        this.f706 = i2;
        this.f705 = -1;
        this.f707 = -1;
        iv ivVar = this.mConstraintLayoutSpec;
        if (ivVar != null) {
            ivVar.m6161(i3, i4, i2);
            return;
        }
        wm1 wm1Var = this.f708;
        if (wm1Var != null) {
            wm1Var.m9822(i2).m2223(this);
        }
    }

    public void setState(sm1 sm1Var) {
        sm1 sm1Var2 = sm1.f13540;
        if (sm1Var == sm1Var2 && this.f706 == -1) {
            return;
        }
        sm1 sm1Var3 = this.f748;
        this.f748 = sm1Var;
        sm1 sm1Var4 = sm1.f13541;
        if (sm1Var3 == sm1Var4 && sm1Var == sm1Var4) {
            m2165();
        }
        int ordinal = sm1Var3.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            if (sm1Var == sm1Var4) {
                m2165();
            }
            if (sm1Var != sm1Var2) {
                return;
            }
        } else if (ordinal != 2 || sm1Var != sm1Var2) {
            return;
        }
        m2166();
    }

    public void setTransition(int i2) {
        wm1 wm1Var;
        int i3;
        if (this.f708 != null) {
            vm1 m2164 = m2164(i2);
            this.f705 = m2164.f15361;
            this.f707 = m2164.f15368;
            if (!isAttachedToWindow()) {
                qm1 qm1Var = this.f757;
                if (qm1Var == null) {
                    qm1Var = new qm1(this);
                    this.f757 = qm1Var;
                }
                qm1Var.f12402 = this.f705;
                qm1Var.f12399 = this.f707;
                return;
            }
            int i4 = this.f706;
            float f = i4 == this.f705 ? 0.0f : i4 == this.f707 ? 1.0f : Float.NaN;
            wm1 wm1Var2 = this.f708;
            wm1Var2.f15836 = m2164;
            fs2 fs2Var = m2164.f15356;
            if (fs2Var != null) {
                fs2Var.m5443(wm1Var2.f15825);
            }
            this.f751.m8227(this.f708.m9822(this.f705), this.f708.m9822(this.f707));
            m2162();
            if (this.f724 != f) {
                if (f == 0.0f) {
                    m2169(true);
                    wm1Var = this.f708;
                    i3 = this.f705;
                } else if (f == 1.0f) {
                    m2169(false);
                    wm1Var = this.f708;
                    i3 = this.f707;
                }
                wm1Var.m9822(i3).m2223(this);
            }
            this.f724 = Float.isNaN(f) ? 0.0f : f;
            if (!Float.isNaN(f)) {
                setProgress(f);
            } else {
                qe3.m8514();
                m2171(0.0f);
            }
        }
    }

    public void setTransition(vm1 vm1Var) {
        fs2 fs2Var;
        wm1 wm1Var = this.f708;
        wm1Var.f15836 = vm1Var;
        if (vm1Var != null && (fs2Var = vm1Var.f15356) != null) {
            fs2Var.m5443(wm1Var.f15825);
        }
        setState(sm1.f13539);
        int i2 = this.f706;
        vm1 vm1Var2 = this.f708.f15836;
        float f = i2 == (vm1Var2 == null ? -1 : vm1Var2.f15368) ? 1.0f : 0.0f;
        this.f724 = f;
        this.f727 = f;
        this.f725 = f;
        this.O = (vm1Var.f15352 & 1) != 0 ? -1L : getNanoTime();
        int m9821 = this.f708.m9821();
        wm1 wm1Var2 = this.f708;
        vm1 vm1Var3 = wm1Var2.f15836;
        int i3 = vm1Var3 != null ? vm1Var3.f15368 : -1;
        if (m9821 == this.f705 && i3 == this.f707) {
            return;
        }
        this.f705 = m9821;
        this.f707 = i3;
        wm1Var2.m9815(m9821, i3);
        e m9822 = this.f708.m9822(this.f705);
        e m98222 = this.f708.m9822(this.f707);
        pm1 pm1Var = this.f751;
        pm1Var.m8227(m9822, m98222);
        int i4 = this.f705;
        int i5 = this.f707;
        pm1Var.f11751 = i4;
        pm1Var.f11752 = i5;
        pm1Var.m8228();
        m2162();
    }

    public void setTransitionDuration(int i2) {
        wm1 wm1Var = this.f708;
        if (wm1Var != null) {
            vm1 vm1Var = wm1Var.f15836;
            if (vm1Var != null) {
                vm1Var.f15365 = Math.max(i2, 8);
            } else {
                wm1Var.f15831 = i2;
            }
        }
    }

    public void setTransitionListener(rm1 rm1Var) {
        this.f715 = rm1Var;
    }

    public void setTransitionState(Bundle bundle) {
        qm1 qm1Var = this.f757;
        if (qm1Var == null) {
            qm1Var = new qm1(this);
            this.f757 = qm1Var;
        }
        qm1Var.f12401 = bundle.getFloat("motion.progress");
        qm1Var.f12400 = bundle.getFloat("motion.velocity");
        qm1Var.f12402 = bundle.getInt("motion.StartState");
        qm1Var.f12399 = bundle.getInt("motion.EndState");
        if (isAttachedToWindow()) {
            this.f757.m8660();
        }
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return qe3.O(context, this.f705) + "->" + qe3.O(context, this.f707) + " (pos:" + this.f724 + " Dpos/Dt:" + this.f710;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, android.view.View$OnTouchListener] */
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m2160() {
        vm1 vm1Var;
        fs2 fs2Var;
        View view;
        wm1 wm1Var = this.f708;
        if (wm1Var != null) {
            if (wm1Var.m9823(this.f706, this)) {
                requestLayout();
                return;
            }
            int i2 = this.f706;
            if (i2 != -1) {
                wm1 wm1Var2 = this.f708;
                ArrayList arrayList = wm1Var2.f15828;
                ArrayList arrayList2 = wm1Var2.f15829;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    vm1 vm1Var2 = (vm1) it.next();
                    if (vm1Var2.f15353.size() > 0) {
                        Iterator it2 = vm1Var2.f15353.iterator();
                        while (it2.hasNext()) {
                            ((um1) it2.next()).m9499(this);
                        }
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    vm1 vm1Var3 = (vm1) it3.next();
                    if (vm1Var3.f15353.size() > 0) {
                        Iterator it4 = vm1Var3.f15353.iterator();
                        while (it4.hasNext()) {
                            ((um1) it4.next()).m9499(this);
                        }
                    }
                }
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    vm1 vm1Var4 = (vm1) it5.next();
                    if (vm1Var4.f15353.size() > 0) {
                        Iterator it6 = vm1Var4.f15353.iterator();
                        while (it6.hasNext()) {
                            ((um1) it6.next()).m9500(this, i2, vm1Var4);
                        }
                    }
                }
                Iterator it7 = arrayList.iterator();
                while (it7.hasNext()) {
                    vm1 vm1Var5 = (vm1) it7.next();
                    if (vm1Var5.f15353.size() > 0) {
                        Iterator it8 = vm1Var5.f15353.iterator();
                        while (it8.hasNext()) {
                            ((um1) it8.next()).m9500(this, i2, vm1Var5);
                        }
                    }
                }
            }
            if (!this.f708.m9814() || (vm1Var = this.f708.f15836) == null || (fs2Var = vm1Var.f15356) == null) {
                return;
            }
            MotionLayout motionLayout = fs2Var.f5741;
            int i3 = fs2Var.f5751;
            if (i3 != -1) {
                view = motionLayout.findViewById(i3);
                if (view == null) {
                    qe3.O(motionLayout.getContext(), fs2Var.f5751);
                }
            } else {
                view = null;
            }
            if (view instanceof NestedScrollView) {
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                nestedScrollView.setOnTouchListener(new Object());
                nestedScrollView.setOnScrollChangeListener(new fc2(7));
            }
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m2161() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.f715 == null && ((copyOnWriteArrayList = this.f738) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        ArrayList arrayList = this.f766;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            rm1 rm1Var = this.f715;
            if (rm1Var != null) {
                rm1Var.mo2128(num.intValue());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.f738;
            if (copyOnWriteArrayList2 != null) {
                Iterator it2 = copyOnWriteArrayList2.iterator();
                while (it2.hasNext()) {
                    ((rm1) it2.next()).mo2128(num.intValue());
                }
            }
        }
        arrayList.clear();
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m2162() {
        this.f751.m8228();
        invalidate();
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m2163(int i2, float f, float f2, float f3, float[] fArr) {
        View viewById = getViewById(i2);
        jm1 jm1Var = (jm1) this.f721.get(viewById);
        if (jm1Var != null) {
            jm1Var.m6337(f, f2, f3, fArr);
            viewById.getY();
        } else if (viewById != null) {
            viewById.getContext().getResources().getResourceName(i2);
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final vm1 m2164(int i2) {
        Iterator it = this.f708.f15829.iterator();
        while (it.hasNext()) {
            vm1 vm1Var = (vm1) it.next();
            if (vm1Var.f15367 == i2) {
                return vm1Var;
            }
        }
        return null;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m2165() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        CopyOnWriteArrayList copyOnWriteArrayList2;
        if ((this.f715 == null && ((copyOnWriteArrayList2 = this.f738) == null || copyOnWriteArrayList2.isEmpty())) || this.f730 == this.f727) {
            return;
        }
        if (this.f733 != -1 && (copyOnWriteArrayList = this.f738) != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((rm1) it.next()).getClass();
            }
        }
        this.f733 = -1;
        this.f730 = this.f727;
        CopyOnWriteArrayList copyOnWriteArrayList3 = this.f738;
        if (copyOnWriteArrayList3 != null) {
            Iterator it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                ((rm1) it2.next()).getClass();
            }
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m2166() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.f715 != null || ((copyOnWriteArrayList = this.f738) != null && !copyOnWriteArrayList.isEmpty())) && this.f733 == -1) {
            this.f733 = this.f706;
            ArrayList arrayList = this.f766;
            int intValue = !arrayList.isEmpty() ? ((Integer) vs1.m9742(1, arrayList)).intValue() : -1;
            int i2 = this.f706;
            if (intValue != i2 && i2 != -1) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        m2161();
        bt1 bt1Var = this.f758;
        if (bt1Var != null) {
            bt1Var.run();
            this.f758 = null;
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m2167(AttributeSet attributeSet) {
        wm1 wm1Var;
        wm1 wm1Var2;
        f704 = isInEditMode();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m02.f9309);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 2) {
                    this.f708 = new wm1(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == 1) {
                    this.f706 = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == 4) {
                    this.f725 = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.f718 = true;
                } else if (index == 0) {
                    z = obtainStyledAttributes.getBoolean(index, z);
                } else if (index == 5) {
                    if (this.f716 == 0) {
                        this.f716 = obtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == 3) {
                    this.f716 = obtainStyledAttributes.getInt(index, 0);
                }
            }
            obtainStyledAttributes.recycle();
            if (!z) {
                this.f708 = null;
            }
        }
        if (this.f716 != 0 && (wm1Var2 = this.f708) != null) {
            int m9821 = wm1Var2.m9821();
            wm1 wm1Var3 = this.f708;
            e m9822 = wm1Var3.m9822(wm1Var3.m9821());
            qe3.O(getContext(), m9821);
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (m9822.m2220(childAt.getId()) == null) {
                    qe3.m8515(childAt);
                }
            }
            Integer[] numArr = (Integer[]) m9822.f992.keySet().toArray(new Integer[0]);
            int length = numArr.length;
            int[] iArr = new int[length];
            for (int i4 = 0; i4 < length; i4++) {
                iArr[i4] = numArr[i4].intValue();
            }
            for (int i5 = 0; i5 < length; i5++) {
                int i6 = iArr[i5];
                qe3.O(getContext(), i6);
                findViewById(iArr[i5]);
                int i7 = m9822.m2222(i6).f978.f8629;
                int i8 = m9822.m2222(i6).f978.f8636;
            }
            SparseIntArray sparseIntArray = new SparseIntArray();
            SparseIntArray sparseIntArray2 = new SparseIntArray();
            Iterator it = this.f708.f15829.iterator();
            while (it.hasNext()) {
                vm1 vm1Var = (vm1) it.next();
                vm1 vm1Var2 = this.f708.f15836;
                int i9 = vm1Var.f15361;
                int i10 = vm1Var.f15368;
                qe3.O(getContext(), i9);
                qe3.O(getContext(), i10);
                if (sparseIntArray.get(i9) == i10) {
                }
                if (sparseIntArray2.get(i10) == i9) {
                }
                sparseIntArray.put(i9, i10);
                sparseIntArray2.put(i10, i9);
                if (this.f708.m9822(i9) == null) {
                }
                if (this.f708.m9822(i10) == null) {
                }
            }
        }
        if (this.f706 != -1 || (wm1Var = this.f708) == null) {
            return;
        }
        this.f706 = wm1Var.m9821();
        this.f705 = this.f708.m9821();
        vm1 vm1Var3 = this.f708.f15836;
        this.f707 = vm1Var3 != null ? vm1Var3.f15368 : -1;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean m2168(float f, float f2, View view, MotionEvent motionEvent) {
        boolean z;
        boolean onTouchEvent;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (m2168((r3.getLeft() + f) - view.getScrollX(), (r3.getTop() + f2) - view.getScrollY(), viewGroup.getChildAt(childCount), motionEvent)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (!z) {
            RectF rectF = this.f749;
            rectF.set(f, f2, (view.getRight() + f) - view.getLeft(), (view.getBottom() + f2) - view.getTop());
            if (motionEvent.getAction() != 0 || rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                float f3 = -f;
                float f4 = -f2;
                Matrix matrix = view.getMatrix();
                if (matrix.isIdentity()) {
                    motionEvent.offsetLocation(f3, f4);
                    onTouchEvent = view.onTouchEvent(motionEvent);
                    motionEvent.offsetLocation(-f3, -f4);
                } else {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(f3, f4);
                    Matrix matrix2 = this.f767;
                    if (matrix2 == null) {
                        matrix2 = new Matrix();
                        this.f767 = matrix2;
                    }
                    matrix.invert(matrix2);
                    obtain.transform(this.f767);
                    onTouchEvent = view.onTouchEvent(obtain);
                    obtain.recycle();
                }
                if (onTouchEvent) {
                    return true;
                }
            }
        }
        return z;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m2169(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            jm1 jm1Var = (jm1) this.f721.get(getChildAt(i2));
            if (jm1Var != null && "button".equals(qe3.m8515(jm1Var.f7902)) && jm1Var.f7913 != null) {
                int i3 = 0;
                while (true) {
                    k71[] k71VarArr = jm1Var.f7913;
                    if (i3 < k71VarArr.length) {
                        k71VarArr[i3].m6481(z ? -100.0f : 100.0f, jm1Var.f7902);
                        i3++;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x006f, code lost:
    
        if (r12 <= r14) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0232, code lost:
    
        if (r1 != r2) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x023f, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0240, code lost:
    
        r21.f706 = r2;
        r7 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x023d, code lost:
    
        if (r1 == r2) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0065, code lost:
    
        if (r12 < r14) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0071, code lost:
    
        r12 = r14;
        r21.f718 = false;
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0114, code lost:
    
        if (r3 < r9) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0120, code lost:
    
        r3 = r9;
        r21.f718 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x011e, code lost:
    
        if (r3 <= r9) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0162  */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2170(boolean z) {
        float f;
        char c;
        float f2;
        sm1 sm1Var;
        int childCount;
        Interpolator interpolator;
        int i2;
        float f3;
        int i3;
        float f4;
        float f5;
        int i4;
        if (this.O == -1) {
            this.O = getNanoTime();
        }
        float f6 = this.f724;
        float f7 = 0.0f;
        if (f6 > 0.0f && f6 < 1.0f) {
            this.f706 = -1;
        }
        boolean z2 = true;
        boolean z3 = false;
        if (this.f744 || (this.f718 && (z || this.f725 != f6))) {
            float signum = Math.signum(this.f725 - f6);
            long nanoTime = getNanoTime();
            km1 km1Var = this.f709;
            float f8 = km1Var == null ? ((((float) (nanoTime - this.O)) * signum) * 1.0E-9f) / this.f726 : 0.0f;
            float f9 = this.f724 + f8;
            if (this.f717) {
                f9 = this.f725;
            }
            if (signum > 0.0f) {
                f = this.f725;
            }
            if (signum <= 0.0f) {
                f = this.f725;
            }
            boolean z4 = false;
            this.f724 = f9;
            this.f727 = f9;
            this.O = nanoTime;
            if (km1Var == null || z4) {
                this.f710 = f8;
            } else if (this.f720) {
                f2 = km1Var.getInterpolation(((float) (nanoTime - this.f722)) * 1.0E-9f);
                km1 km1Var2 = this.f709;
                hi2 hi2Var = this.f713;
                c = km1Var2 == hi2Var ? hi2Var.f6663.mo5638() ? (char) 2 : (char) 1 : (char) 0;
                this.f724 = f2;
                this.O = nanoTime;
                km1 km1Var3 = this.f709;
                if (km1Var3 != null) {
                    float mo5837 = km1Var3.mo5837();
                    this.f710 = mo5837;
                    if (Math.abs(mo5837) * this.f726 <= 1.0E-5f && c == 2) {
                        this.f718 = false;
                    }
                    if (mo5837 > 0.0f && f2 >= 1.0f) {
                        this.f724 = 1.0f;
                        this.f718 = false;
                        f2 = 1.0f;
                    }
                    if (mo5837 < 0.0f && f2 <= 0.0f) {
                        this.f724 = 0.0f;
                        this.f718 = false;
                        f2 = 0.0f;
                    }
                }
                if (Math.abs(this.f710) > 1.0E-5f) {
                    setState(sm1.f13541);
                }
                sm1Var = sm1.f13540;
                if (c != 1) {
                    if (signum > 0.0f) {
                        f5 = this.f725;
                    }
                    if (signum <= 0.0f) {
                        f5 = this.f725;
                    }
                    if (f2 >= 1.0f || f2 <= 0.0f) {
                        this.f718 = false;
                        setState(sm1Var);
                    }
                }
                childCount = getChildCount();
                this.f744 = false;
                long nanoTime2 = getNanoTime();
                this.f763 = f2;
                Interpolator interpolator2 = this.f711;
                float interpolation = interpolator2 != null ? f2 : interpolator2.getInterpolation(f2);
                interpolator = this.f711;
                if (interpolator != null) {
                    float interpolation2 = interpolator.getInterpolation((signum / this.f726) + f2);
                    this.f710 = interpolation2;
                    this.f710 = interpolation2 - this.f711.getInterpolation(f2);
                }
                i2 = 0;
                while (i2 < childCount) {
                    View childAt = getChildAt(i2);
                    jm1 jm1Var = (jm1) this.f721.get(childAt);
                    if (jm1Var != null) {
                        f4 = f7;
                        this.f744 = jm1Var.m6336(interpolation, nanoTime2, childAt, this.f753) | this.f744;
                    } else {
                        f4 = f7;
                    }
                    i2++;
                    f7 = f4;
                }
                f3 = f7;
                boolean z5 = (signum <= 0.0f && f2 >= this.f725) || (signum <= f3 && f2 <= this.f725);
                if (!this.f744 && !this.f718 && z5) {
                    setState(sm1Var);
                }
                if (this.f731) {
                    requestLayout();
                }
                this.f744 = (!z5) | this.f744;
                if (f2 <= f3 && (i3 = this.f705) != -1 && this.f706 != i3) {
                    this.f706 = i3;
                    this.f708.m9822(i3).m2224(this);
                    setState(sm1Var);
                    z3 = true;
                }
                if (f2 >= 1.0d) {
                    int i5 = this.f706;
                    int i6 = this.f707;
                    if (i5 != i6) {
                        this.f706 = i6;
                        this.f708.m9822(i6).m2224(this);
                        setState(sm1Var);
                        z3 = true;
                    }
                }
                if (!this.f744 || this.f718) {
                    invalidate();
                } else if ((signum > 0.0f && f2 == 1.0f) || (signum < f3 && f2 == f3)) {
                    setState(sm1Var);
                }
                if (!this.f744 && !this.f718 && ((signum > 0.0f && f2 == 1.0f) || (signum < f3 && f2 == f3))) {
                    m2160();
                }
            } else {
                float interpolation3 = km1Var.getInterpolation(f9);
                km1 km1Var4 = this.f709;
                this.f710 = km1Var4 != null ? km1Var4.mo5837() : ((km1Var4.getInterpolation(f9 + f8) - interpolation3) * signum) / f8;
                f9 = interpolation3;
            }
            c = 0;
            f2 = f9;
            if (Math.abs(this.f710) > 1.0E-5f) {
            }
            sm1Var = sm1.f13540;
            if (c != 1) {
            }
            childCount = getChildCount();
            this.f744 = false;
            long nanoTime22 = getNanoTime();
            this.f763 = f2;
            Interpolator interpolator22 = this.f711;
            if (interpolator22 != null) {
            }
            interpolator = this.f711;
            if (interpolator != null) {
            }
            i2 = 0;
            while (i2 < childCount) {
            }
            f3 = f7;
            if (signum <= 0.0f) {
            }
            if (!this.f744) {
                setState(sm1Var);
            }
            if (this.f731) {
            }
            this.f744 = (!z5) | this.f744;
            if (f2 <= f3) {
                this.f706 = i3;
                this.f708.m9822(i3).m2224(this);
                setState(sm1Var);
                z3 = true;
            }
            if (f2 >= 1.0d) {
            }
            if (this.f744) {
            }
            invalidate();
            if (!this.f744) {
                m2160();
            }
        } else {
            f3 = 0.0f;
        }
        float f10 = this.f724;
        if (f10 >= 1.0f) {
            int i7 = this.f706;
            i4 = this.f707;
        } else if (f10 <= f3) {
            int i8 = this.f706;
            i4 = this.f705;
        }
        this.f752 |= z3;
        if (z3 && !this.f754) {
            requestLayout();
        }
        this.f727 = this.f724;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m2171(float f) {
        if (this.f708 != null) {
            float f2 = this.f724;
            float f3 = this.f727;
            if (f2 != f3 && this.f717) {
                this.f724 = f3;
                f2 = f3;
            }
            if (f2 != f) {
                this.f720 = false;
                this.f725 = f;
                this.f726 = r0.m9824() / 1000.0f;
                setProgress(this.f725);
                this.f709 = null;
                this.f711 = this.f708.m9816();
                this.f717 = false;
                this.f722 = getNanoTime();
                this.f718 = true;
                this.f727 = f2;
                this.f724 = f2;
                invalidate();
            }
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final void m2172(int i2, e eVar) {
        wm1 wm1Var = this.f708;
        if (wm1Var != null) {
            wm1Var.f15832.put(i2, eVar);
        }
        this.f751.m8227(this.f708.m9822(this.f705), this.f708.m9822(this.f707));
        m2162();
        if (this.f706 == i2) {
            eVar.m2223(this);
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m2173(int i2, View... viewArr) {
        MotionLayout motionLayout;
        e eVar;
        wm1 wm1Var = this.f708;
        if (wm1Var != null) {
            ma maVar = wm1Var.f15818;
            maVar.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) maVar.f9497).iterator();
            w83 w83Var = null;
            while (it.hasNext()) {
                w83 w83Var2 = (w83) it.next();
                if (w83Var2.f15627 == i2) {
                    for (View view : viewArr) {
                        if (w83Var2.m9778(view)) {
                            arrayList.add(view);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        w83Var = w83Var2;
                    } else {
                        View[] viewArr2 = (View[]) arrayList.toArray(new View[0]);
                        MotionLayout motionLayout2 = (MotionLayout) maVar.f9495;
                        int currentState = motionLayout2.getCurrentState();
                        if (w83Var2.f15619 != 2) {
                            if (currentState == -1) {
                                motionLayout2.toString();
                            } else {
                                wm1 wm1Var2 = motionLayout2.f708;
                                e m9822 = wm1Var2 == null ? null : wm1Var2.m9822(currentState);
                                if (m9822 != null) {
                                    eVar = m9822;
                                    w83Var = w83Var2;
                                    motionLayout = (MotionLayout) maVar.f9495;
                                }
                            }
                            w83Var = w83Var2;
                            arrayList.clear();
                        } else {
                            w83Var = w83Var2;
                            motionLayout = (MotionLayout) maVar.f9495;
                            eVar = null;
                        }
                        w83Var.m9779(maVar, motionLayout, currentState, eVar, viewArr2);
                        arrayList.clear();
                    }
                }
            }
            if (w83Var == null) {
            }
        }
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void m2174() {
        m2171(1.0f);
        this.f758 = null;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m2175(int i2, int i3) {
        if (!isAttachedToWindow()) {
            qm1 qm1Var = this.f757;
            if (qm1Var == null) {
                qm1Var = new qm1(this);
                this.f757 = qm1Var;
            }
            qm1Var.f12402 = i2;
            qm1Var.f12399 = i3;
            return;
        }
        wm1 wm1Var = this.f708;
        if (wm1Var != null) {
            this.f705 = i2;
            this.f707 = i3;
            wm1Var.m9815(i2, i3);
            this.f751.m8227(this.f708.m9822(i2), this.f708.m9822(i3));
            m2162();
            this.f724 = 0.0f;
            m2171(0.0f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
    
        if (r16 != 7) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if ((((r15 * r4) - (((r1 * r4) * r4) / 2.0f)) + r0) > 1.0f) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        r1 = r13.f724;
        r4 = r13.f726;
        r5 = r13.f708.m9820();
        r0 = r13.f708.f15836;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r0 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007c, code lost:
    
        r0 = r0.f15356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
    
        if (r0 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
    
        r6 = r0.f5742;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0085, code lost:
    
        r13.f713.m5836(r1, r14, r15, r4, r5, r6);
        r13.f710 = 0.0f;
        r0 = r13.f706;
        r13.f725 = r14;
        r13.f706 = r0;
        r13.f709 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0084, code lost:
    
        r6 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        if ((((((r1 * r2) * r2) / 2.0f) + (r15 * r2)) + r0) >= 0.0f) goto L24;
     */
    /* JADX WARN: Type inference failed for: r7v3, types: [i.ug2, java.lang.Object] */
    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2176(float f, float f2, int i2) {
        hi2 hi2Var;
        fs2 fs2Var;
        fs2 fs2Var2;
        fs2 fs2Var3;
        fs2 fs2Var4;
        fs2 fs2Var5;
        fs2 fs2Var6;
        fs2 fs2Var7;
        if (this.f708 == null || this.f724 == f) {
            return;
        }
        this.f720 = true;
        this.f722 = getNanoTime();
        float m9824 = this.f708.m9824() / 1000.0f;
        this.f726 = m9824;
        this.f725 = f;
        this.f718 = true;
        hi2 hi2Var2 = this.f713;
        float f3 = 1.0f;
        float f4 = 0.0f;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            nm1 nm1Var = this.f714;
            if (i2 != 4) {
                if (i2 == 5) {
                    float f5 = this.f724;
                    float m9820 = this.f708.m9820();
                    if (f2 > 0.0f) {
                        float f6 = f2 / m9820;
                    } else {
                        float f7 = (-f2) / m9820;
                    }
                } else if (i2 != 6) {
                }
                this.f717 = false;
                this.f722 = getNanoTime();
                invalidate();
            }
            float f8 = this.f724;
            float m98202 = this.f708.m9820();
            nm1Var.f10305 = f2;
            nm1Var.f10304 = f8;
            nm1Var.f10306 = m98202;
            this.f709 = nm1Var;
            this.f717 = false;
            this.f722 = getNanoTime();
            invalidate();
        }
        if (i2 == 1 || i2 == 7) {
            f3 = 0.0f;
        } else if (i2 != 2 && i2 != 6) {
            f3 = f;
        }
        wm1 wm1Var = this.f708;
        vm1 vm1Var = wm1Var.f15836;
        int i3 = (vm1Var == null || (fs2Var7 = vm1Var.f15356) == null) ? 0 : fs2Var7.f5759;
        float f9 = this.f724;
        if (i3 == 0) {
            float m98203 = wm1Var.m9820();
            vm1 vm1Var2 = this.f708.f15836;
            if (vm1Var2 != null && (fs2Var6 = vm1Var2.f15356) != null) {
                f4 = fs2Var6.f5742;
            }
            hi2Var2.m5836(f9, f3, f2, m9824, m98203, f4);
            hi2Var = hi2Var2;
        } else {
            hi2Var = hi2Var2;
            float f10 = (vm1Var == null || (fs2Var5 = vm1Var.f15356) == null) ? 0.0f : fs2Var5.f5766;
            float f11 = (vm1Var == null || (fs2Var4 = vm1Var.f15356) == null) ? 0.0f : fs2Var4.f5763;
            float f12 = (vm1Var == null || (fs2Var3 = vm1Var.f15356) == null) ? 0.0f : fs2Var3.f5765;
            float f13 = (vm1Var == null || (fs2Var2 = vm1Var.f15356) == null) ? 0.0f : fs2Var2.O;
            int i4 = (vm1Var == null || (fs2Var = vm1Var.f15356) == null) ? 0 : fs2Var.f5764;
            ug2 ug2Var = hi2Var.f6661;
            ug2 ug2Var2 = ug2Var;
            if (ug2Var == null) {
                ?? obj = new Object();
                obj.f14688 = 0.5d;
                obj.f14684 = 0;
                hi2Var.f6661 = obj;
                ug2Var2 = obj;
            }
            hi2Var.f6663 = ug2Var2;
            ug2Var2.f14689 = f3;
            ug2Var2.f14688 = f12;
            ug2Var2.f14681 = f9;
            ug2Var2.f14687 = f11;
            ug2Var2.f14685 = f10;
            ug2Var2.f14686 = f13;
            ug2Var2.f14684 = i4;
            ug2Var2.f14683 = 0.0f;
        }
        int i5 = this.f706;
        this.f725 = f3;
        this.f706 = i5;
        this.f709 = hi2Var;
        this.f717 = false;
        this.f722 = getNanoTime();
        invalidate();
    }
}
