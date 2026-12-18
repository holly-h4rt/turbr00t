package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import i.ft2;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ChangeScroll extends Transition {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final String[] f1616 = {"android:changeScroll:x", "android:changeScroll:y"};

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m2569(ft2 ft2Var) {
        HashMap hashMap = ft2Var.f5773;
        hashMap.put("android:changeScroll:x", Integer.valueOf(ft2Var.f5772.getScrollX()));
        hashMap.put("android:changeScroll:y", Integer.valueOf(ft2Var.f5772.getScrollY()));
    }

    @Override // androidx.transition.Transition
    public final void captureEndValues(ft2 ft2Var) {
        m2569(ft2Var);
    }

    @Override // androidx.transition.Transition
    public final void captureStartValues(ft2 ft2Var) {
        m2569(ft2Var);
    }

    @Override // androidx.transition.Transition
    public final Animator createAnimator(ViewGroup viewGroup, ft2 ft2Var, ft2 ft2Var2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (ft2Var == null) {
            return null;
        }
        HashMap hashMap = ft2Var.f5773;
        if (ft2Var2 == null) {
            return null;
        }
        HashMap hashMap2 = ft2Var2.f5773;
        View view = ft2Var2.f5772;
        int intValue = ((Integer) hashMap.get("android:changeScroll:x")).intValue();
        int intValue2 = ((Integer) hashMap2.get("android:changeScroll:x")).intValue();
        int intValue3 = ((Integer) hashMap.get("android:changeScroll:y")).intValue();
        int intValue4 = ((Integer) hashMap2.get("android:changeScroll:y")).intValue();
        if (intValue != intValue2) {
            view.setScrollX(intValue);
            objectAnimator = ObjectAnimator.ofInt(view, "scrollX", intValue, intValue2);
        } else {
            objectAnimator = null;
        }
        if (intValue3 != intValue4) {
            view.setScrollY(intValue3);
            objectAnimator2 = ObjectAnimator.ofInt(view, "scrollY", intValue3, intValue4);
        }
        if (objectAnimator == null) {
            return objectAnimator2;
        }
        if (objectAnimator2 == null) {
            return objectAnimator;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimator, objectAnimator2);
        return animatorSet;
    }

    @Override // androidx.transition.Transition
    public final String[] getTransitionProperties() {
        return f1616;
    }

    @Override // androidx.transition.Transition
    public final boolean isSeekingSupported() {
        return true;
    }
}
