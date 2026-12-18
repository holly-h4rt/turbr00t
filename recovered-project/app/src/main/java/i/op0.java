package i;

import android.transition.Transition;
import android.view.View;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class op0 implements Transition.TransitionListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f10833;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ View f10834;

    public op0(View view, ArrayList arrayList) {
        this.f10834 = view;
        this.f10833 = arrayList;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
        this.f10834.setVisibility(8);
        ArrayList arrayList = this.f10833;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((View) arrayList.get(i2)).setVisibility(0);
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        transition.removeListener(this);
        transition.addListener(this);
    }
}
