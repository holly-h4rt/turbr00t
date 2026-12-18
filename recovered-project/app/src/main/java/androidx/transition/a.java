package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import i.aa;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class a extends AnimatorListenerAdapter {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Transition f1643;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ aa f1644;

    public a(Transition transition, aa aaVar) {
        this.f1643 = transition;
        this.f1644 = aaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f1644.remove(animator);
        this.f1643.mCurrentAnimators.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f1643.mCurrentAnimators.add(animator);
    }
}
