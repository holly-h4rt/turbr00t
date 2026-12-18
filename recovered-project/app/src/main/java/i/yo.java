package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.Matrix;
import android.widget.ImageView;
import androidx.transition.Transition;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yo extends AnimatorListenerAdapter implements us2 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f16904 = true;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Matrix f16905;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ImageView f16906;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Matrix f16907;

    public yo(ImageView imageView, Matrix matrix, Matrix matrix2) {
        this.f16906 = imageView;
        this.f16905 = matrix;
        this.f16907 = matrix2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f16904 = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        this.f16904 = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        Matrix matrix = (Matrix) ((ObjectAnimator) animator).getAnimatedValue();
        ImageView imageView = this.f16906;
        imageView.setTag(R.id.transition_image_transform, matrix);
        ji.m6272(imageView, this.f16907);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        ImageView imageView = this.f16906;
        Matrix matrix = (Matrix) imageView.getTag(R.id.transition_image_transform);
        if (matrix != null) {
            ji.m6272(imageView, matrix);
            imageView.setTag(R.id.transition_image_transform, null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f16904 = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        this.f16904 = false;
    }

    @Override // i.us2
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionEnd(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionPause(Transition transition) {
        if (this.f16904) {
            ImageView imageView = this.f16906;
            imageView.setTag(R.id.transition_image_transform, this.f16905);
            ji.m6272(imageView, this.f16907);
        }
    }

    @Override // i.us2
    public final void onTransitionResume(Transition transition) {
        ImageView imageView = this.f16906;
        Matrix matrix = (Matrix) imageView.getTag(R.id.transition_image_transform);
        if (matrix != null) {
            ji.m6272(imageView, matrix);
            imageView.setTag(R.id.transition_image_transform, null);
        }
    }

    @Override // i.us2
    public final void onTransitionStart(Transition transition) {
    }
}
