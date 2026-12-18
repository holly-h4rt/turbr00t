package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Rect;
import android.view.View;
import androidx.transition.ChangeClipBounds;
import androidx.transition.Transition;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class vo extends AnimatorListenerAdapter implements us2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Rect f15380;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Rect f15381;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final View f15382;

    public vo(View view, Rect rect, Rect rect2) {
        this.f15382 = view;
        this.f15381 = rect;
        this.f15380 = rect2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        this.f15382.setClipBounds(!z ? this.f15380 : this.f15381);
    }

    @Override // i.us2
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionEnd(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionPause(Transition transition) {
        View view = this.f15382;
        Rect clipBounds = view.getClipBounds();
        if (clipBounds == null) {
            clipBounds = ChangeClipBounds.f1612;
        }
        view.setTag(R.id.transition_clip, clipBounds);
        view.setClipBounds(this.f15380);
    }

    @Override // i.us2
    public final void onTransitionResume(Transition transition) {
        View view = this.f15382;
        view.setClipBounds((Rect) view.getTag(R.id.transition_clip));
        view.setTag(R.id.transition_clip, null);
    }

    @Override // i.us2
    public final void onTransitionStart(Transition transition) {
    }
}
