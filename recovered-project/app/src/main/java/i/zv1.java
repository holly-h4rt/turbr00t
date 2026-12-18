package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.ui.DefaultTimeBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zv1 extends AnimatorListenerAdapter {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ bw1 f17496;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f17497;

    public /* synthetic */ zv1(bw1 bw1Var, int i2) {
        this.f17497 = i2;
        this.f17496 = bw1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup;
        int i2 = this.f17497;
        bw1 bw1Var = this.f17496;
        if (i2 == 0) {
            View view = bw1Var.f3460;
            if (view != null) {
                view.setVisibility(4);
            }
            ViewGroup viewGroup2 = bw1Var.f3462;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(4);
            }
            ViewGroup viewGroup3 = bw1Var.f3455;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(4);
            }
            viewGroup = bw1Var.f3454;
            if (viewGroup == null) {
                return;
            }
        } else {
            if (i2 == 2 || i2 == 3) {
                bw1Var.m3862(0);
                return;
            }
            if (i2 == 4) {
                viewGroup = bw1Var.f3458;
                if (viewGroup == null) {
                    return;
                }
            } else if (i2 != 5) {
                super.onAnimationEnd(animator);
                return;
            } else {
                viewGroup = bw1Var.f3456;
                if (viewGroup == null) {
                    return;
                }
            }
        }
        viewGroup.setVisibility(4);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ValueAnimator valueAnimator;
        int i2 = this.f17497;
        bw1 bw1Var = this.f17496;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    bw1Var.m3862(4);
                    return;
                }
                if (i2 != 4) {
                    ViewGroup viewGroup = bw1Var.f3458;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                        return;
                    }
                    return;
                }
                ViewGroup viewGroup2 = bw1Var.f3456;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                    viewGroup2.setTranslationX(viewGroup2.getWidth());
                    viewGroup2.scrollTo(viewGroup2.getWidth(), 0);
                    return;
                }
                return;
            }
            View view = bw1Var.f3460;
            if (view != null) {
                view.setVisibility(0);
            }
            ViewGroup viewGroup3 = bw1Var.f3462;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            ViewGroup viewGroup4 = bw1Var.f3455;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(0);
            }
            ViewGroup viewGroup5 = bw1Var.f3454;
            if (viewGroup5 != null) {
                viewGroup5.setVisibility(bw1Var.O ? 0 : 4);
            }
            View view2 = bw1Var.f3449;
            if (!(view2 instanceof DefaultTimeBar) || bw1Var.O) {
                return;
            }
            DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view2;
            valueAnimator = defaultTimeBar.f1264;
            if (valueAnimator.isStarted()) {
                valueAnimator.cancel();
            }
            defaultTimeBar.f1267 = false;
            valueAnimator.setFloatValues(defaultTimeBar.f1262, 1.0f);
        } else {
            View view3 = bw1Var.f3449;
            if (!(view3 instanceof DefaultTimeBar) || bw1Var.O) {
                return;
            }
            DefaultTimeBar defaultTimeBar2 = (DefaultTimeBar) view3;
            valueAnimator = defaultTimeBar2.f1264;
            if (valueAnimator.isStarted()) {
                valueAnimator.cancel();
            }
            valueAnimator.setFloatValues(defaultTimeBar2.f1262, 0.0f);
        }
        valueAnimator.setDuration(250L);
        valueAnimator.start();
    }
}
