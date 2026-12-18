package i;

import androidx.transition.Transition;
import androidx.transition.TransitionSet;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class bt2 extends ws2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Transition f3422;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f3423 = 1;

    public /* synthetic */ bt2() {
    }

    public bt2(Transition transition) {
        this.f3422 = transition;
    }

    @Override // i.ws2, i.us2
    public final void onTransitionEnd(Transition transition) {
        int i2 = this.f3423;
        Transition transition2 = this.f3422;
        if (i2 != 0) {
            TransitionSet transitionSet = (TransitionSet) transition2;
            int i3 = transitionSet.f1642 - 1;
            transitionSet.f1642 = i3;
            if (i3 == 0) {
                transitionSet.f1641 = false;
                transitionSet.end();
            }
        } else {
            transition2.runAnimators();
        }
        transition.removeListener(this);
    }

    @Override // i.ws2, i.us2
    public void onTransitionStart(Transition transition) {
        if (this.f3423 == 1) {
            TransitionSet transitionSet = (TransitionSet) this.f3422;
            if (transitionSet.f1641) {
                return;
            }
            transitionSet.start();
            transitionSet.f1641 = true;
        }
    }
}
