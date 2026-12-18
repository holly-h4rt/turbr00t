package i;

import android.view.View;
import androidx.transition.Transition;
import com.turbr00t.idm.R;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zo extends ws2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Object f17426;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f17427 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Object f17428;

    public /* synthetic */ zo() {
    }

    public zo(xs2 xs2Var, aa aaVar) {
        this.f17428 = xs2Var;
        this.f17426 = aaVar;
    }

    @Override // i.ws2, i.us2
    public final void onTransitionEnd(Transition transition) {
        if (this.f17427 != 0) {
            ((ArrayList) ((aa) this.f17426).get(((xs2) this.f17428).f16380)).remove(transition);
            transition.removeListener(this);
            return;
        }
        transition.removeListener(this);
        View view = (View) this.f17426;
        int i2 = sr0.f13587;
        sr0 sr0Var = (sr0) view.getTag(R.id.ghost_view);
        if (sr0Var != null) {
            int i3 = sr0Var.f13592 - 1;
            sr0Var.f13592 = i3;
            if (i3 <= 0) {
                ((pr0) sr0Var.getParent()).removeView(sr0Var);
            }
        }
        view.setTag(R.id.transition_transform, null);
        view.setTag(R.id.parent_matrix, null);
    }

    @Override // i.ws2, i.us2
    public void onTransitionPause(Transition transition) {
        if (this.f17427 == 0) {
            ((nr0) this.f17428).setVisibility(4);
        }
    }

    @Override // i.ws2, i.us2
    public void onTransitionResume(Transition transition) {
        if (this.f17427 == 0) {
            ((nr0) this.f17428).setVisibility(0);
        }
    }
}
