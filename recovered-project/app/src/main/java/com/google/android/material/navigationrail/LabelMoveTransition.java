package com.google.android.material.navigationrail;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import i.ft2;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
class LabelMoveTransition extends Transition {
    private static final float HORIZONTAL_DISTANCE = -30.0f;
    private static final String LABEL_VISIBILITY = "NavigationRailLabelVisibility";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createAnimator$0(View view, ValueAnimator valueAnimator) {
        view.setTranslationX((1.0f - valueAnimator.getAnimatedFraction()) * HORIZONTAL_DISTANCE);
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(ft2 ft2Var) {
        ft2Var.f5773.put(LABEL_VISIBILITY, Integer.valueOf(ft2Var.f5772.getVisibility()));
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(ft2 ft2Var) {
        ft2Var.f5773.put(LABEL_VISIBILITY, Integer.valueOf(ft2Var.f5772.getVisibility()));
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, ft2 ft2Var, ft2 ft2Var2) {
        if (ft2Var != null) {
            HashMap hashMap = ft2Var.f5773;
            if (ft2Var2 != null) {
                HashMap hashMap2 = ft2Var2.f5773;
                if (hashMap.get(LABEL_VISIBILITY) != null && hashMap2.get(LABEL_VISIBILITY) != null && ((Integer) hashMap.get(LABEL_VISIBILITY)).intValue() == 8 && ((Integer) hashMap2.get(LABEL_VISIBILITY)).intValue() == 0) {
                    final View view = ft2Var2.f5772;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.navigationrail.a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LabelMoveTransition.lambda$createAnimator$0(view, valueAnimator);
                        }
                    });
                    return ofFloat;
                }
            }
        }
        return null;
    }
}
