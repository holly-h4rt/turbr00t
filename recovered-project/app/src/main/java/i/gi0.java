package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.transition.Transition;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class gi0 extends AnimatorListenerAdapter implements us2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f6197 = false;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final View f6198;

    public gi0(View view) {
        this.f6198 = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        z83.m10337(this.f6198, 1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        boolean z2 = this.f6197;
        View view = this.f6198;
        if (z2) {
            view.setLayerType(0, null);
        }
        if (z) {
            return;
        }
        z83.m10337(view, 1.0f);
        z83.f17189.getClass();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.f6198;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f6197 = true;
            view.setLayerType(2, null);
        }
    }

    @Override // i.us2
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionEnd(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionPause(Transition transition) {
        View view = this.f6198;
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(view.getVisibility() == 0 ? z83.f17189.mo5328(view) : 0.0f));
    }

    @Override // i.us2
    public final void onTransitionResume(Transition transition) {
        this.f6198.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // i.us2
    public final void onTransitionStart(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionStart(Transition transition, boolean z) {
    }
}
