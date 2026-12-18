package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ri0 extends AnimatorListenerAdapter {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ ti0 f12933;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f12934 = false;

    public ri0(ti0 ti0Var) {
        this.f12933 = ti0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f12934 = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f12934) {
            this.f12934 = false;
            return;
        }
        ti0 ti0Var = this.f12933;
        if (((Float) ti0Var.f14118.getAnimatedValue()).floatValue() == 0.0f) {
            ti0Var.f14116 = 0;
            ti0Var.m9329(0);
        } else {
            ti0Var.f14116 = 2;
            ti0Var.f14096.invalidate();
        }
    }
}
