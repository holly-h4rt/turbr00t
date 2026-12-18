package com.google.android.material.animation;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface AnimatableView {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public interface Listener {
        void onAnimationEnd();
    }

    void startAnimation(Listener listener);

    void stopAnimation();
}
