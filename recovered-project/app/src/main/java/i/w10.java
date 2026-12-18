package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w10 extends AnimatorListenerAdapter {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ z10 f15515;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ View f15516;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ x10 f15517;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15518;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ ViewPropertyAnimator f15519;

    public /* synthetic */ w10(z10 z10Var, x10 x10Var, ViewPropertyAnimator viewPropertyAnimator, View view, int i2) {
        this.f15518 = i2;
        this.f15515 = z10Var;
        this.f15517 = x10Var;
        this.f15519 = viewPropertyAnimator;
        this.f15516 = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        androidx.recyclerview.widget.y yVar;
        int i2 = this.f15518;
        x10 x10Var = this.f15517;
        z10 z10Var = this.f15515;
        View view = this.f15516;
        this.f15519.setListener(null);
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        if (i2 != 0) {
            z10Var.dispatchChangeFinished(x10Var.f16017, false);
            arrayList = z10Var.f17073;
            yVar = x10Var.f16017;
        } else {
            z10Var.dispatchChangeFinished(x10Var.f16018, true);
            arrayList = z10Var.f17073;
            yVar = x10Var.f16018;
        }
        arrayList.remove(yVar);
        z10Var.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        androidx.recyclerview.widget.y yVar;
        boolean z;
        int i2 = this.f15518;
        x10 x10Var = this.f15517;
        z10 z10Var = this.f15515;
        if (i2 != 0) {
            yVar = x10Var.f16017;
            z = false;
        } else {
            yVar = x10Var.f16018;
            z = true;
        }
        z10Var.dispatchChangeStarting(yVar, z);
    }
}
