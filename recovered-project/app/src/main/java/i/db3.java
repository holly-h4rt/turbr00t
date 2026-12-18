package i;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class db3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ View f4327;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ int f4328;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ ac3 f4329;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ kb3 f4330;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ ac3 f4331;

    public db3(kb3 kb3Var, ac3 ac3Var, ac3 ac3Var2, int i2, View view) {
        this.f4330 = kb3Var;
        this.f4329 = ac3Var;
        this.f4331 = ac3Var2;
        this.f4328 = i2;
        this.f4327 = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        j21 m3441;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        kb3 kb3Var = this.f4330;
        jb3 jb3Var = kb3Var.f8329;
        jb3Var.mo6101(animatedFraction);
        float mo6105 = jb3Var.mo6105();
        PathInterpolator pathInterpolator = fb3.f5487;
        int i2 = Build.VERSION.SDK_INT;
        ac3 ac3Var = this.f4329;
        qb3 pb3Var = i2 >= 34 ? new pb3(ac3Var) : i2 >= 30 ? new ob3(ac3Var) : new nb3(ac3Var);
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            int i4 = this.f4328 & i3;
            xb3 xb3Var = ac3Var.f2670;
            if (i4 == 0) {
                m3441 = xb3Var.mo8815(i3);
            } else {
                j21 mo8815 = xb3Var.mo8815(i3);
                j21 mo88152 = this.f4331.f2670.mo8815(i3);
                float f = 1.0f - mo6105;
                m3441 = ac3.m3441(mo8815, (int) (((mo8815.f7524 - mo88152.f7524) * f) + 0.5d), (int) (((mo8815.f7523 - mo88152.f7523) * f) + 0.5d), (int) (((mo8815.f7525 - mo88152.f7525) * f) + 0.5d), (int) (((mo8815.f7522 - mo88152.f7522) * f) + 0.5d));
            }
            pb3Var.mo7648(i3, m3441);
        }
        fb3.m5339(this.f4327, pb3Var.mo6747(), Collections.singletonList(kb3Var));
    }
}
