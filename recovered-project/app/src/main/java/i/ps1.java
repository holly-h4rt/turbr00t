package i;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ps1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final View f11810;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ViewTreeObserver f11811;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Runnable f11812;

    public ps1(View view, Runnable runnable) {
        this.f11810 = view;
        this.f11811 = view.getViewTreeObserver();
        this.f11812 = runnable;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m8245(View view, Runnable runnable) {
        if (view == null) {
            jk.m6313("view == null");
            return;
        }
        ps1 ps1Var = new ps1(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(ps1Var);
        view.addOnAttachStateChangeListener(ps1Var);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.f11811.isAlive();
        View view = this.f11810;
        (isAlive ? this.f11811 : view.getViewTreeObserver()).removeOnPreDrawListener(this);
        view.removeOnAttachStateChangeListener(this);
        this.f11812.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f11811 = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.f11811.isAlive();
        View view2 = this.f11810;
        (isAlive ? this.f11811 : view2.getViewTreeObserver()).removeOnPreDrawListener(this);
        view2.removeOnAttachStateChangeListener(this);
    }
}
