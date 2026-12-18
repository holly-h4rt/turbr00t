package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.transition.Transition;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jt2 extends AnimatorListenerAdapter implements us2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float f7990;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final float f7991;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float f7992;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final float f7993;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f7994;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final View f7995;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final View f7996;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int[] f7997;

    public jt2(View view, View view2, float f, float f2) {
        this.f7995 = view;
        this.f7996 = view2;
        this.f7991 = f;
        this.f7993 = f2;
        int[] iArr = (int[]) view2.getTag(R.id.transition_position);
        this.f7997 = iArr;
        if (iArr != null) {
            view2.setTag(R.id.transition_position, null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f7994 = true;
        float f = this.f7991;
        View view = this.f7995;
        view.setTranslationX(f);
        view.setTranslationY(this.f7993);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        float f = this.f7991;
        View view = this.f7995;
        view.setTranslationX(f);
        view.setTranslationY(this.f7993);
    }

    @Override // i.us2
    public final void onTransitionCancel(Transition transition) {
        this.f7994 = true;
        float f = this.f7991;
        View view = this.f7995;
        view.setTranslationX(f);
        view.setTranslationY(this.f7993);
    }

    @Override // i.us2
    public final void onTransitionEnd(Transition transition) {
        onTransitionEnd(transition, false);
    }

    @Override // i.us2
    public final void onTransitionEnd(Transition transition, boolean z) {
        if (this.f7994) {
            return;
        }
        this.f7996.setTag(R.id.transition_position, null);
    }

    @Override // i.us2
    public final void onTransitionPause(Transition transition) {
        int[] iArr = this.f7997;
        if (iArr == null) {
            iArr = new int[2];
            this.f7997 = iArr;
        }
        View view = this.f7995;
        view.getLocationOnScreen(iArr);
        this.f7996.setTag(R.id.transition_position, this.f7997);
        this.f7992 = view.getTranslationX();
        this.f7990 = view.getTranslationY();
        view.setTranslationX(this.f7991);
        view.setTranslationY(this.f7993);
    }

    @Override // i.us2
    public final void onTransitionResume(Transition transition) {
        float f = this.f7992;
        View view = this.f7995;
        view.setTranslationX(f);
        view.setTranslationY(this.f7990);
    }

    @Override // i.us2
    public final void onTransitionStart(Transition transition) {
    }
}
