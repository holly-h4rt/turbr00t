package i;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rr0 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ sr0 f13008;

    public rr0(sr0 sr0Var) {
        this.f13008 = sr0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view;
        sr0 sr0Var = this.f13008;
        sr0Var.postInvalidateOnAnimation();
        ViewGroup viewGroup = sr0Var.f13590;
        if (viewGroup == null || (view = sr0Var.f13591) == null) {
            return true;
        }
        viewGroup.endViewTransition(view);
        sr0Var.f13590.postInvalidateOnAnimation();
        sr0Var.f13590 = null;
        sr0Var.f13591 = null;
        return true;
    }
}
