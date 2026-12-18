package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u10 extends AnimatorListenerAdapter {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ z10 f14363;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ ViewPropertyAnimator f14364;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ androidx.recyclerview.widget.y f14365;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f14366 = 1;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ View f14367;

    public u10(z10 z10Var, androidx.recyclerview.widget.y yVar, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f14363 = z10Var;
        this.f14365 = yVar;
        this.f14367 = view;
        this.f14364 = viewPropertyAnimator;
    }

    public u10(z10 z10Var, androidx.recyclerview.widget.y yVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f14363 = z10Var;
        this.f14365 = yVar;
        this.f14364 = viewPropertyAnimator;
        this.f14367 = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.f14366 != 1) {
            super.onAnimationCancel(animator);
        } else {
            this.f14367.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        int i2 = this.f14366;
        androidx.recyclerview.widget.y yVar = this.f14365;
        z10 z10Var = this.f14363;
        this.f14364.setListener(null);
        if (i2 != 0) {
            z10Var.dispatchAddFinished(yVar);
            arrayList = z10Var.f17080;
        } else {
            this.f14367.setAlpha(1.0f);
            z10Var.dispatchRemoveFinished(yVar);
            arrayList = z10Var.f17078;
        }
        arrayList.remove(yVar);
        z10Var.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f14366;
        androidx.recyclerview.widget.y yVar = this.f14365;
        z10 z10Var = this.f14363;
        if (i2 != 0) {
            z10Var.dispatchAddStarting(yVar);
        } else {
            z10Var.dispatchRemoveStarting(yVar);
        }
    }
}
