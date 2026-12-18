package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Matrix;
import android.view.View;
import androidx.transition.ChangeTransform;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ap extends AnimatorListenerAdapter {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final View f2801;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final cp f2802;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f2803;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final bp f2804;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final Matrix f2805;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Matrix f2806 = new Matrix();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f2807;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean f2808;

    public ap(View view, cp cpVar, bp bpVar, Matrix matrix, boolean z, boolean z2) {
        this.f2808 = z;
        this.f2803 = z2;
        this.f2801 = view;
        this.f2802 = cpVar;
        this.f2804 = bpVar;
        this.f2805 = matrix;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f2807 = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        boolean z = this.f2807;
        cp cpVar = this.f2802;
        View view = this.f2801;
        if (!z) {
            if (this.f2808 && this.f2803) {
                Matrix matrix = this.f2806;
                matrix.set(this.f2805);
                view.setTag(R.id.transition_transform, matrix);
                float f = cpVar.f3803;
                float f2 = cpVar.f3802;
                float f3 = cpVar.f3804;
                float f4 = cpVar.f3799;
                float f5 = cpVar.f3797;
                float f6 = cpVar.f3798;
                float f7 = cpVar.f3800;
                float f8 = cpVar.f3801;
                qo qoVar = ChangeTransform.f1617;
                view.setTranslationX(f);
                view.setTranslationY(f2);
                u53 u53Var = i63.f7043;
                z53.m10320(view, f3);
                view.setScaleX(f4);
                view.setScaleY(f5);
                view.setRotationX(f6);
                view.setRotationY(f7);
                view.setRotation(f8);
            } else {
                view.setTag(R.id.transition_transform, null);
                view.setTag(R.id.parent_matrix, null);
            }
        }
        z83.f17189.mo5104(view, null);
        float f9 = cpVar.f3803;
        float f10 = cpVar.f3802;
        float f11 = cpVar.f3804;
        float f12 = cpVar.f3799;
        float f13 = cpVar.f3797;
        float f14 = cpVar.f3798;
        float f15 = cpVar.f3800;
        float f16 = cpVar.f3801;
        qo qoVar2 = ChangeTransform.f1617;
        view.setTranslationX(f9);
        view.setTranslationY(f10);
        u53 u53Var2 = i63.f7043;
        z53.m10320(view, f11);
        view.setScaleX(f12);
        view.setScaleY(f13);
        view.setRotationX(f14);
        view.setRotationY(f15);
        view.setRotation(f16);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        Matrix matrix = this.f2804.f3346;
        Matrix matrix2 = this.f2806;
        matrix2.set(matrix);
        View view = this.f2801;
        view.setTag(R.id.transition_transform, matrix2);
        cp cpVar = this.f2802;
        float f = cpVar.f3803;
        float f2 = cpVar.f3802;
        float f3 = cpVar.f3804;
        float f4 = cpVar.f3799;
        float f5 = cpVar.f3797;
        float f6 = cpVar.f3798;
        float f7 = cpVar.f3800;
        float f8 = cpVar.f3801;
        qo qoVar = ChangeTransform.f1617;
        view.setTranslationX(f);
        view.setTranslationY(f2);
        u53 u53Var = i63.f7043;
        z53.m10320(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        qo qoVar = ChangeTransform.f1617;
        View view = this.f2801;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        u53 u53Var = i63.f7043;
        z53.m10320(view, 0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        view.setRotation(0.0f);
    }
}
