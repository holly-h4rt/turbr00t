package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewManager;
import androidx.transition.Transition;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r6 extends AnimatorListenerAdapter {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f12758;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f12759;

    public /* synthetic */ r6(Object obj, int i2) {
        this.f12759 = i2;
        this.f12758 = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f12759;
        Object obj = this.f12758;
        if (i2 == 0) {
            u6 u6Var = (u6) obj;
            ArrayList arrayList = new ArrayList(u6Var.f14462);
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((h6) arrayList.get(i3)).onAnimationEnd(u6Var);
            }
            return;
        }
        if (i2 != 1) {
            ((Transition) obj).end();
            animator.removeListener(this);
            return;
        }
        wl2 wl2Var = (wl2) ((yy) obj).f17018;
        int i4 = wl2Var.f15813;
        yl2 yl2Var = wl2Var.f15812;
        if (i4 == 1) {
            yl2Var.f16879.start();
            yl2Var.f16835 = true;
            return;
        }
        yl2Var.m10152();
        ViewManager viewManager = yl2Var.f16851;
        if (i4 != 4) {
            if (viewManager == null) {
                return;
            }
        } else if (viewManager == null) {
            return;
        }
        try {
            viewManager.removeView(yl2Var);
        } catch (Exception unused) {
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (this.f12759 != 0) {
            super.onAnimationStart(animator);
            return;
        }
        u6 u6Var = (u6) this.f12758;
        ArrayList arrayList = new ArrayList(u6Var.f14462);
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((h6) arrayList.get(i2)).onAnimationStart(u6Var);
        }
    }
}
