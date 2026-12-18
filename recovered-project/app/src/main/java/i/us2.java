package i;

import androidx.transition.Transition;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface us2 {
    void onTransitionCancel(Transition transition);

    void onTransitionEnd(Transition transition);

    default void onTransitionEnd(Transition transition, boolean z) {
        onTransitionEnd(transition);
    }

    void onTransitionPause(Transition transition);

    void onTransitionResume(Transition transition);

    void onTransitionStart(Transition transition);

    default void onTransitionStart(Transition transition, boolean z) {
        onTransitionStart(transition);
    }
}
