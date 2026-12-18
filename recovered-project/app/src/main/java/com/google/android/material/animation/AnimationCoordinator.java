package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import i.sg2;
import i.td0;
import i.ud0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class AnimationCoordinator {
    private final List<Animator> durationAnimations = new ArrayList();
    private final List<ud0> dynamicAnimations = new ArrayList();
    private final List<Listener> listeners = new ArrayList();
    private int animationsRunning = 0;
    private boolean started = false;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public interface Listener {
        void onAnimationsEnd();

        void onAnimationsStart();
    }

    private void notifyAnimationsEnd() {
        Iterator<Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onAnimationsEnd();
        }
        this.started = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAnimationFinished() {
        int i2 = this.animationsRunning - 1;
        this.animationsRunning = i2;
        if (i2 == 0) {
            notifyAnimationsEnd();
        }
    }

    public void addAnimator(Animator animator) {
        this.durationAnimations.add(animator);
    }

    public void addDynamicAnimation(ud0 ud0Var) {
        this.dynamicAnimations.add(ud0Var);
    }

    public void addListener(Listener listener) {
        this.listeners.add(listener);
    }

    public void clear() {
        ArrayList arrayList = new ArrayList(this.durationAnimations);
        this.durationAnimations.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).end();
        }
        ArrayList arrayList2 = new ArrayList(this.dynamicAnimations);
        this.dynamicAnimations.clear();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ud0 ud0Var = (ud0) it2.next();
            if (ud0Var instanceof sg2) {
                sg2 sg2Var = (sg2) ud0Var;
                if (sg2Var.f13475.f14070 > 0.0d) {
                    sg2Var.m9158();
                } else {
                    sg2Var.mo9159();
                }
            } else {
                ud0Var.mo9159();
            }
        }
        this.listeners.clear();
        this.animationsRunning = 0;
        this.started = false;
    }

    public void removeListener(Listener listener) {
        this.listeners.remove(listener);
    }

    public void start() {
        if (this.started) {
            return;
        }
        this.started = true;
        Iterator<Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onAnimationsStart();
        }
        this.animationsRunning = this.dynamicAnimations.size();
        if (!this.durationAnimations.isEmpty()) {
            this.animationsRunning++;
        }
        if (this.animationsRunning == 0) {
            notifyAnimationsEnd();
            return;
        }
        td0 td0Var = new td0() { // from class: com.google.android.material.animation.AnimationCoordinator.1
            @Override // i.td0
            public void onAnimationEnd(ud0 ud0Var, boolean z, float f, float f2) {
                ArrayList arrayList = ud0Var.f14597;
                int indexOf = arrayList.indexOf(this);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, null);
                }
                AnimationCoordinator.this.onAnimationFinished();
            }
        };
        for (ud0 ud0Var : this.dynamicAnimations) {
            ArrayList arrayList = ud0Var.f14597;
            if (!arrayList.contains(td0Var)) {
                arrayList.add(td0Var);
            }
            ud0Var.mo9156();
        }
        if (this.durationAnimations.isEmpty()) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.playTogether(animatorSet, new ArrayList(this.durationAnimations));
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.animation.AnimationCoordinator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                AnimationCoordinator.this.onAnimationFinished();
            }
        });
        animatorSet.start();
    }
}
