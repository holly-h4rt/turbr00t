package i;

import android.animation.ValueAnimator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class si0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f13487;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f13488;

    public /* synthetic */ si0(Object obj, int i2) {
        this.f13488 = i2;
        this.f13487 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f13488;
        Object obj = this.f13487;
        if (i2 != 0) {
            if (i2 == 1) {
                ((wl2) obj).m9808(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            } else {
                ((k31) obj).f8149 = valueAnimator.getAnimatedFraction();
                return;
            }
        }
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        ti0 ti0Var = (ti0) obj;
        ti0Var.f14112.setAlpha(floatValue);
        ti0Var.f14105.setAlpha(floatValue);
        ti0Var.f14096.invalidate();
    }
}
