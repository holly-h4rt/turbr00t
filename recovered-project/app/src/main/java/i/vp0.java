package i;

import android.view.View;
import androidx.transition.Transition;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vp0 implements us2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f15390;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ View f15391;

    public vp0(View view, ArrayList arrayList) {
        this.f15391 = view;
        this.f15390 = arrayList;
    }

    @Override // i.us2
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
        this.f15391.setVisibility(8);
        ArrayList arrayList = this.f15390;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((View) arrayList.get(i2)).setVisibility(0);
        }
    }

    @Override // i.us2
    public final void onTransitionPause(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionResume(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionStart(Transition transition) {
        transition.removeListener(this);
        transition.addListener(this);
    }
}
