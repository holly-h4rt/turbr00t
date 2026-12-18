package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w73 extends AnimatorListenerAdapter {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ View f15595;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15596;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f15597;

    public /* synthetic */ w73(View view, int i2, Object obj) {
        this.f15596 = i2;
        this.f15597 = obj;
        this.f15595 = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.f15596 != 0) {
            super.onAnimationCancel(animator);
        } else {
            ((f83) this.f15597).onAnimationCancel(this.f15595);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f15596;
        View view = this.f15595;
        Object obj = this.f15597;
        if (i2 == 0) {
            ((f83) obj).onAnimationEnd(view);
            return;
        }
        kb3 kb3Var = (kb3) obj;
        kb3Var.f8329.mo6101(1.0f);
        fb3.m5335(view, kb3Var);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (this.f15596 != 0) {
            super.onAnimationStart(animator);
        } else {
            ((f83) this.f15597).onAnimationStart(this.f15595);
        }
    }
}
