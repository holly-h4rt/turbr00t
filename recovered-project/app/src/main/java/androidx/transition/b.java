package androidx.transition;

import i.vs2;
import i.ws2;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class b extends ws2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ TransitionSet f1645;

    public b(TransitionSet transitionSet) {
        this.f1645 = transitionSet;
    }

    @Override // i.ws2, i.us2
    public final void onTransitionCancel(Transition transition) {
        TransitionSet transitionSet = this.f1645;
        transitionSet.f1639.remove(transition);
        if (transitionSet.hasAnimators()) {
            return;
        }
        transitionSet.notifyListeners(vs2.f15426, false);
        transitionSet.mEnded = true;
        transitionSet.notifyListeners(vs2.f15425, false);
    }
}
