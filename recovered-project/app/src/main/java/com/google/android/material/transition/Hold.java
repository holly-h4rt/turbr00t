package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Visibility;
import i.ft2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class Hold extends Visibility {
    @Override // androidx.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, ft2 ft2Var, ft2 ft2Var2) {
        return ValueAnimator.ofFloat(0.0f);
    }

    @Override // androidx.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, ft2 ft2Var, ft2 ft2Var2) {
        return ValueAnimator.ofFloat(0.0f);
    }
}
