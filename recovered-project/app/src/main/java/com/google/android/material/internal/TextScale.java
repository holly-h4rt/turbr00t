package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.Transition;
import i.ft2;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class TextScale extends Transition {
    private static final String PROPNAME_SCALE = "android:textscale:scale";

    private void captureValues(ft2 ft2Var) {
        View view = ft2Var.f5772;
        if (view instanceof TextView) {
            ft2Var.f5773.put(PROPNAME_SCALE, Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(ft2 ft2Var) {
        captureValues(ft2Var);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(ft2 ft2Var) {
        captureValues(ft2Var);
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, ft2 ft2Var, ft2 ft2Var2) {
        if (ft2Var != null && ft2Var2 != null && (ft2Var.f5772 instanceof TextView)) {
            View view = ft2Var2.f5772;
            if (view instanceof TextView) {
                final TextView textView = (TextView) view;
                HashMap hashMap = ft2Var.f5773;
                HashMap hashMap2 = ft2Var2.f5773;
                float floatValue = hashMap.get(PROPNAME_SCALE) != null ? ((Float) hashMap.get(PROPNAME_SCALE)).floatValue() : 1.0f;
                float floatValue2 = hashMap2.get(PROPNAME_SCALE) != null ? ((Float) hashMap2.get(PROPNAME_SCALE)).floatValue() : 1.0f;
                if (floatValue != floatValue2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(floatValue, floatValue2);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.internal.TextScale.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            textView.setScaleX(floatValue3);
                            textView.setScaleY(floatValue3);
                        }
                    });
                    return ofFloat;
                }
            }
        }
        return null;
    }
}
