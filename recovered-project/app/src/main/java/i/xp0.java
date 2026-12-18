package i;

import androidx.transition.Transition;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xp0 implements us2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ z4 f16361;

    public xp0(z4 z4Var) {
        this.f16361 = z4Var;
    }

    @Override // i.us2
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionEnd(Transition transition) {
        this.f16361.run();
    }

    @Override // i.us2
    public final void onTransitionPause(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionResume(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionStart(Transition transition) {
    }
}
