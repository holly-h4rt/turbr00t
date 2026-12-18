package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class j93 extends AnimatorListenerAdapter implements us2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f7645;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f7646 = false;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f7647 = true;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f7648;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final View f7649;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ViewGroup f7650;

    public j93(int i2, View view) {
        this.f7649 = view;
        this.f7648 = i2;
        this.f7650 = (ViewGroup) view.getParent();
        m6207(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f7646 = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f7646) {
            z83.m10339(this.f7649, this.f7648);
            ViewGroup viewGroup = this.f7650;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m6207(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        if (!this.f7646) {
            z83.m10339(this.f7649, this.f7648);
            ViewGroup viewGroup = this.f7650;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m6207(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            z83.m10339(this.f7649, 0);
            ViewGroup viewGroup = this.f7650;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override // i.us2
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // i.us2
    public final void onTransitionPause(Transition transition) {
        m6207(false);
        if (this.f7646) {
            return;
        }
        z83.m10339(this.f7649, this.f7648);
    }

    @Override // i.us2
    public final void onTransitionResume(Transition transition) {
        m6207(true);
        if (this.f7646) {
            return;
        }
        z83.m10339(this.f7649, 0);
    }

    @Override // i.us2
    public final void onTransitionStart(Transition transition) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6207(boolean z) {
        ViewGroup viewGroup;
        if (!this.f7647 || this.f7645 == z || (viewGroup = this.f7650) == null) {
            return;
        }
        this.f7645 = z;
        e10.m5055(viewGroup, z);
    }
}
