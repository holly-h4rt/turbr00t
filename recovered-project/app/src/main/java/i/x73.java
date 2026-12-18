package i;

import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x73 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final WeakReference f16123;

    public x73(View view) {
        this.f16123 = new WeakReference(view);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m9895(f83 f83Var) {
        View view = (View) this.f16123.get();
        if (view != null) {
            if (f83Var != null) {
                view.animate().setListener(new w73(view, 0, f83Var));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m9896() {
        View view = (View) this.f16123.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9897(Interpolator interpolator) {
        View view = (View) this.f16123.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m9898(float f) {
        View view = (View) this.f16123.get();
        if (view != null) {
            view.animate().translationX(f);
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m9899(float f) {
        View view = (View) this.f16123.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9900() {
        View view = (View) this.f16123.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9901(float f) {
        View view = (View) this.f16123.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9902(long j) {
        View view = (View) this.f16123.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }
}
