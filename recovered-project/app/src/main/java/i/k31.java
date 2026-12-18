package i;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k31 implements Animator.AnimatorListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public float f8149;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f8150;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean f8151 = false;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public boolean f8152 = false;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ q31 f8153;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ androidx.recyclerview.widget.y f8154;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final androidx.recyclerview.widget.y f8155;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f8156;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final float f8157;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f8158;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public float f8159;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final ValueAnimator f8160;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f8161;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float f8162;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float f8163;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float f8164;

    public k31(q31 q31Var, androidx.recyclerview.widget.y yVar, int i2, float f, float f2, float f3, float f4, int i3, androidx.recyclerview.widget.y yVar2) {
        this.f8153 = q31Var;
        this.f8150 = i3;
        this.f8154 = yVar2;
        this.f8156 = i2;
        this.f8155 = yVar;
        this.f8163 = f;
        this.f8162 = f2;
        this.f8164 = f3;
        this.f8157 = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f8160 = ofFloat;
        ofFloat.addUpdateListener(new si0(this, 2));
        ofFloat.setTarget(yVar.itemView);
        ofFloat.addListener(this);
        this.f8149 = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f8149 = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        m6465(animator);
        if (this.f8151) {
            return;
        }
        int i2 = this.f8150;
        androidx.recyclerview.widget.y yVar = this.f8154;
        q31 q31Var = this.f8153;
        if (i2 <= 0) {
            q31Var.f11984.clearView(q31Var.f11982, yVar);
        } else {
            q31Var.f11998.add(yVar.itemView);
            this.f8161 = true;
            if (i2 > 0) {
                q31Var.f11982.post(new ye0(q31Var, this, i2));
            }
        }
        View view = q31Var.f12000;
        View view2 = yVar.itemView;
        if (view == view2 && view2 == view) {
            q31Var.f12000 = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6465(Animator animator) {
        if (!this.f8152) {
            this.f8155.setIsRecyclable(true);
        }
        this.f8152 = true;
    }
}
