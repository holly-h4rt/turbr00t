package com.google.android.material.transition;

import androidx.transition.Transition;
import i.us2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
abstract class TransitionListenerAdapter implements us2 {
    @Override // i.us2
    public void onTransitionCancel(Transition transition) {
    }

    @Override // i.us2
    public void onTransitionEnd(Transition transition) {
    }

    @Override // i.us2
    public void onTransitionEnd(Transition transition, boolean z) {
        onTransitionEnd(transition);
    }

    @Override // i.us2
    public void onTransitionPause(Transition transition) {
    }

    @Override // i.us2
    public void onTransitionResume(Transition transition) {
    }

    @Override // i.us2
    public void onTransitionStart(Transition transition) {
    }

    @Override // i.us2
    public void onTransitionStart(Transition transition, boolean z) {
        onTransitionStart(transition);
    }
}
