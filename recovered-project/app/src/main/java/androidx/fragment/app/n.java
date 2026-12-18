package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class n implements View.OnAttachStateChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ v f1164;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ o f1165;

    public n(o oVar, v vVar) {
        this.f1165 = oVar;
        this.f1164 = vVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        v vVar = this.f1164;
        Fragment fragment = vVar.f1186;
        vVar.m2327();
        f.m2300((ViewGroup) fragment.mView.getParent(), this.f1165.f1166).m2306();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
