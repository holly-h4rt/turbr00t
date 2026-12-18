package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v10 extends AnimatorListenerAdapter {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ ViewPropertyAnimator f14942;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ z10 f14943;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ int f14944;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ int f14945;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ androidx.recyclerview.widget.y f14946;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ View f14947;

    public v10(z10 z10Var, androidx.recyclerview.widget.y yVar, int i2, View view, int i3, ViewPropertyAnimator viewPropertyAnimator) {
        this.f14943 = z10Var;
        this.f14946 = yVar;
        this.f14945 = i2;
        this.f14947 = view;
        this.f14944 = i3;
        this.f14942 = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f14945;
        View view = this.f14947;
        if (i2 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f14944 != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f14942.setListener(null);
        z10 z10Var = this.f14943;
        androidx.recyclerview.widget.y yVar = this.f14946;
        z10Var.dispatchMoveFinished(yVar);
        z10Var.f17077.remove(yVar);
        z10Var.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f14943.dispatchMoveStarting(this.f14946);
    }
}
