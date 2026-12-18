package i;

import android.transition.Transition;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qp0 implements Transition.TransitionListener {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ z4 f12422;

    public qp0(z4 z4Var) {
        this.f12422 = z4Var;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        this.f12422.run();
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
    }
}
