package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import androidx.transition.Visibility;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class k93 extends AnimatorListenerAdapter implements us2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ Visibility f8293;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f8294 = true;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final View f8295;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ViewGroup f8296;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final View f8297;

    public k93(Visibility visibility, ViewGroup viewGroup, View view, View view2) {
        this.f8293 = visibility;
        this.f8296 = viewGroup;
        this.f8295 = view;
        this.f8297 = view2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        m6486();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        m6486();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.f8296.getOverlay().remove(this.f8295);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.f8295;
        if (view.getParent() == null) {
            this.f8296.getOverlay().add(view);
        } else {
            this.f8293.cancel();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            View view = this.f8297;
            View view2 = this.f8295;
            view.setTag(R.id.save_overlay_view, view2);
            this.f8296.getOverlay().add(view2);
            this.f8294 = true;
        }
    }

    @Override // i.us2
    public final void onTransitionCancel(Transition transition) {
        if (this.f8294) {
            m6486();
        }
    }

    @Override // i.us2
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // i.us2
    public final void onTransitionPause(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionResume(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionStart(Transition transition) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6486() {
        this.f8297.setTag(R.id.save_overlay_view, null);
        this.f8296.getOverlay().remove(this.f8295);
        this.f8294 = false;
    }
}
