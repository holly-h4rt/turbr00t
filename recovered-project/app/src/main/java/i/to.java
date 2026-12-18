package i;

import android.view.ViewGroup;
import androidx.transition.Transition;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class to extends ws2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ViewGroup f14199;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f14200 = false;

    public to(ViewGroup viewGroup) {
        this.f14199 = viewGroup;
    }

    @Override // i.ws2, i.us2
    public final void onTransitionCancel(Transition transition) {
        e10.m5055(this.f14199, false);
        this.f14200 = true;
    }

    @Override // i.ws2, i.us2
    public final void onTransitionEnd(Transition transition) {
        if (!this.f14200) {
            e10.m5055(this.f14199, false);
        }
        transition.removeListener(this);
    }

    @Override // i.ws2, i.us2
    public final void onTransitionPause(Transition transition) {
        e10.m5055(this.f14199, false);
    }

    @Override // i.ws2, i.us2
    public final void onTransitionResume(Transition transition) {
        e10.m5055(this.f14199, true);
    }
}
