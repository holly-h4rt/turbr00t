package i;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.BaseInterpolator;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e83 extends v73 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final WeakReference f4927;

    public e83(View view) {
        this.f4927 = new WeakReference(view.animate());
    }

    @Override // i.v73
    /* renamed from: ۦۖ۠ */
    public final v73 mo4784(BaseInterpolator baseInterpolator) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f4927.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setInterpolator(baseInterpolator);
        }
        return this;
    }

    @Override // i.v73
    /* renamed from: ۦۖۡ */
    public final v73 mo4785(ei0 ei0Var) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f4927.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setListener(new kz0(ei0Var, 1));
        }
        return this;
    }

    @Override // i.v73
    /* renamed from: ۦۖۢ */
    public final v73 mo4786() {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f4927.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setDuration(250L);
        }
        return this;
    }

    @Override // i.v73
    /* renamed from: ۦۖۨ */
    public final v73 mo4788(float f) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f4927.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.scaleX(f);
        }
        return this;
    }

    @Override // i.v73
    /* renamed from: ۦۖ۬ */
    public final v73 mo4789(float f) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f4927.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.scaleY(f);
        }
        return this;
    }
}
