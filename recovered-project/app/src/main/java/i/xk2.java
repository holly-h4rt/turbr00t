package i;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xk2 extends Animation {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16319;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f16320;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ SwipeRefreshLayout f16321;

    public xk2(SwipeRefreshLayout swipeRefreshLayout, int i2, int i3) {
        this.f16321 = swipeRefreshLayout;
        this.f16319 = i2;
        this.f16320 = i3;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        this.f16321.f1569.setAlpha((int) (((this.f16320 - r0) * f) + this.f16319));
    }
}
