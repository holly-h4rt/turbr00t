package i;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.media3.ui.DefaultTimeBar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.motion.MaterialMainContainerBackHelper;
import com.google.android.material.navigation.DrawerLayoutUtils;
import com.google.android.material.progressindicator.DeterminateDrawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class n20 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f9967;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f9968;

    public /* synthetic */ n20(y93 y93Var, View view) {
        this.f9968 = 4;
        this.f9967 = y93Var;
    }

    public /* synthetic */ n20(Object obj, int i2) {
        this.f9968 = i2;
        this.f9967 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f9968;
        Object obj = this.f9967;
        if (i2 == 0) {
            DefaultTimeBar defaultTimeBar = (DefaultTimeBar) obj;
            int i3 = DefaultTimeBar.f1233;
            defaultTimeBar.f1262 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            defaultTimeBar.invalidate(defaultTimeBar.f1237);
            return;
        }
        if (i2 == 1) {
            DeterminateDrawable.m3037((DeterminateDrawable) obj, valueAnimator);
            return;
        }
        if (i2 == 2) {
            DrawerLayoutUtils.m3030((DrawerLayout) obj, valueAnimator);
        } else if (i2 != 3) {
            ((View) ((ab3) ((y93) obj).f16662).f2648.getParent()).invalidate();
        } else {
            MaterialMainContainerBackHelper.lambda$createCornerAnimator$1((ClippableRoundedCornerLayout) obj, valueAnimator);
        }
    }
}
