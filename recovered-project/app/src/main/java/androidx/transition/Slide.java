package androidx.transition;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import i.bd3;
import i.ft2;
import i.jk;
import i.lt2;
import i.of2;
import i.pf2;
import i.qf2;
import i.uv2;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class Slide extends Visibility {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final of2 f1629;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final pf2 f1630;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final of2 f1633;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final pf2 f1636;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public qf2 f1637;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final DecelerateInterpolator f1632 = new DecelerateInterpolator();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final AccelerateInterpolator f1634 = new AccelerateInterpolator();

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final of2 f1631 = new of2(2);

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final of2 f1635 = new of2(3);

    static {
        int i2 = 0;
        f1633 = new of2(i2);
        int i3 = 1;
        f1629 = new of2(i3);
        f1630 = new pf2(i2);
        f1636 = new pf2(i3);
    }

    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1637 = f1636;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bd3.f3220);
        int m9579 = uv2.m9579(obtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        obtainStyledAttributes.recycle();
        m2576(m9579);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public final void captureEndValues(ft2 ft2Var) {
        super.captureEndValues(ft2Var);
        int[] iArr = new int[2];
        ft2Var.f5772.getLocationOnScreen(iArr);
        ft2Var.f5773.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public final void captureStartValues(ft2 ft2Var) {
        super.captureStartValues(ft2Var);
        int[] iArr = new int[2];
        ft2Var.f5772.getLocationOnScreen(iArr);
        ft2Var.f5773.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.Transition
    public final boolean isSeekingSupported() {
        return true;
    }

    @Override // androidx.transition.Visibility
    public final Animator onAppear(ViewGroup viewGroup, View view, ft2 ft2Var, ft2 ft2Var2) {
        int[] iArr = (int[]) ft2Var2.f5773.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return lt2.m6859(view, ft2Var2, iArr[0], iArr[1], this.f1637.mo6303(viewGroup, view), this.f1637.mo5631(viewGroup, view), translationX, translationY, f1632, this);
    }

    @Override // androidx.transition.Visibility
    public final Animator onDisappear(ViewGroup viewGroup, View view, ft2 ft2Var, ft2 ft2Var2) {
        int[] iArr = (int[]) ft2Var.f5773.get("android:slide:screenPosition");
        return lt2.m6859(view, ft2Var, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f1637.mo6303(viewGroup, view), this.f1637.mo5631(viewGroup, view), f1634, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [i.af2, java.lang.Object, i.zs2] */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m2576(int i2) {
        qf2 qf2Var;
        if (i2 == 3) {
            qf2Var = f1633;
        } else if (i2 == 5) {
            qf2Var = f1631;
        } else if (i2 == 48) {
            qf2Var = f1630;
        } else if (i2 == 80) {
            qf2Var = f1636;
        } else if (i2 == 8388611) {
            qf2Var = f1629;
        } else {
            if (i2 != 8388613) {
                jk.m6316("Invalid slide direction");
                return;
            }
            qf2Var = f1635;
        }
        this.f1637 = qf2Var;
        ?? obj = new Object();
        obj.f2707 = i2;
        setPropagation(obj);
    }
}
