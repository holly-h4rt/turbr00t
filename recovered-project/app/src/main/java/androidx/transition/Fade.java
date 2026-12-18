package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.turbr00t.idm.R;
import i.bd3;
import i.ft2;
import i.gi0;
import i.uv2;
import i.z83;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class Fade extends Visibility {
    public Fade(int i2) {
        setMode(i2);
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bd3.f3217);
        setMode(uv2.m9579(obtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, getMode()));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static float m2573(ft2 ft2Var, float f) {
        Float f2;
        return (ft2Var == null || (f2 = (Float) ft2Var.f5773.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public final void captureStartValues(ft2 ft2Var) {
        float f;
        super.captureStartValues(ft2Var);
        Float f2 = (Float) ft2Var.f5772.getTag(R.id.transition_pause_alpha);
        if (f2 == null) {
            if (ft2Var.f5772.getVisibility() == 0) {
                f = z83.f17189.mo5328(ft2Var.f5772);
            } else {
                f = 0.0f;
            }
            f2 = Float.valueOf(f);
        }
        ft2Var.f5773.put("android:fade:transitionAlpha", f2);
    }

    @Override // androidx.transition.Transition
    public final boolean isSeekingSupported() {
        return true;
    }

    @Override // androidx.transition.Visibility
    public final Animator onAppear(ViewGroup viewGroup, View view, ft2 ft2Var, ft2 ft2Var2) {
        z83.f17189.getClass();
        return m2574(m2573(ft2Var, 0.0f), 1.0f, view);
    }

    @Override // androidx.transition.Visibility
    public final Animator onDisappear(ViewGroup viewGroup, View view, ft2 ft2Var, ft2 ft2Var2) {
        z83.f17189.getClass();
        ObjectAnimator m2574 = m2574(m2573(ft2Var, 1.0f), 0.0f, view);
        if (m2574 == null) {
            z83.m10337(view, m2573(ft2Var2, 1.0f));
        }
        return m2574;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final ObjectAnimator m2574(float f, float f2, View view) {
        if (f == f2) {
            return null;
        }
        z83.m10337(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, z83.f17188, f2);
        gi0 gi0Var = new gi0(view);
        ofFloat.addListener(gi0Var);
        getRootTransition().addListener(gi0Var);
        return ofFloat;
    }
}
