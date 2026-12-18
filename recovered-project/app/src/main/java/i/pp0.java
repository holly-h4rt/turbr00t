package i;

import android.transition.Transition;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pp0 implements Transition.TransitionListener {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ rp0 f11775;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f11776;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f11777;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ Object f11778;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f11779;

    public pp0(rp0 rp0Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f11775 = rp0Var;
        this.f11778 = obj;
        this.f11777 = arrayList;
        this.f11779 = obj2;
        this.f11776 = arrayList2;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        rp0 rp0Var = this.f11775;
        Object obj = this.f11778;
        if (obj != null) {
            rp0Var.m8882(obj, this.f11777, null);
        }
        Object obj2 = this.f11779;
        if (obj2 != null) {
            rp0Var.m8882(obj2, this.f11776, null);
        }
    }
}
