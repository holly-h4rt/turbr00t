package i;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class yp0 extends tp0 {
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static boolean m10172(Transition transition) {
        return (tp0.m9374(transition.getTargetIds()) && tp0.m9374(transition.getTargetNames()) && tp0.m9374(transition.getTargetTypes())) ? false : true;
    }

    @Override // i.tp0
    /* renamed from: ۥۡ۬ۗ */
    public final void mo8867(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            m10173(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // i.tp0
    /* renamed from: ۦۖۖ */
    public final Object mo8868(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.m2583((Transition) obj);
        return transitionSet;
    }

    @Override // i.tp0
    /* renamed from: ۦۖۘ */
    public final void mo8869(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            tp0.m9373(view, rect);
            ((Transition) obj).setEpicenterCallback(new up0(0, rect));
        }
    }

    @Override // i.tp0
    /* renamed from: ۦۖۙ */
    public final void mo8870(Object obj, Rect rect) {
        ((Transition) obj).setEpicenterCallback(new up0(1, rect));
    }

    @Override // i.tp0
    /* renamed from: ۦۖۚ */
    public final void mo8871(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).addListener(new vp0(view, arrayList));
    }

    @Override // i.tp0
    /* renamed from: ۦۖۛ */
    public final void mo8872(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((Transition) obj).addListener(new wp0(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // i.tp0
    /* renamed from: ۦۖۜ */
    public final void mo8873(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            tp0.m9372((View) arrayList.get(i2), targets);
        }
        targets.add(view);
        arrayList.add(view);
        mo8879(transitionSet, arrayList);
    }

    @Override // i.tp0
    /* renamed from: ۦۖ۟ */
    public final void mo8874(Object obj, sn snVar, z4 z4Var) {
        Transition transition = (Transition) obj;
        snVar.m9180(new s4(27, transition, z4Var));
        transition.addListener(new xp0(z4Var));
    }

    @Override // i.tp0
    /* renamed from: ۦۖ۠ */
    public final boolean mo8875(Object obj) {
        return obj instanceof Transition;
    }

    @Override // i.tp0
    /* renamed from: ۦۖۡ */
    public final Object mo8876(Object obj) {
        if (obj != null) {
            return ((Transition) obj).mo2582clone();
        }
        return null;
    }

    @Override // i.tp0
    /* renamed from: ۦۖۤ */
    public final Object mo8877(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        } else if (transition2 != null) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.m2583(transition);
            transitionSet.m2583(transition2);
            transitionSet.m2585(1);
            transition = transitionSet;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet2 = new TransitionSet();
        if (transition != null) {
            transitionSet2.m2583(transition);
        }
        transitionSet2.m2583(transition3);
        return transitionSet2;
    }

    @Override // i.tp0
    /* renamed from: ۦۖۥ */
    public final Object mo8878(Object obj, Object obj2) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.m2583((Transition) obj);
        }
        transitionSet.m2583((Transition) obj2);
        return transitionSet;
    }

    @Override // i.tp0
    /* renamed from: ۦۖۨ */
    public final void mo8879(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition != null) {
            int i2 = 0;
            if (transition instanceof TransitionSet) {
                TransitionSet transitionSet = (TransitionSet) transition;
                int size = transitionSet.f1639.size();
                while (i2 < size) {
                    mo8879((i2 < 0 || i2 >= transitionSet.f1639.size()) ? null : (Transition) transitionSet.f1639.get(i2), arrayList);
                    i2++;
                }
                return;
            }
            if (m10172(transition) || !tp0.m9374(transition.getTargets())) {
                return;
            }
            int size2 = arrayList.size();
            while (i2 < size2) {
                transition.addTarget((View) arrayList.get(i2));
                i2++;
            }
        }
    }

    @Override // i.tp0
    /* renamed from: ۦۖ۫ */
    public final void mo8880(View view, Object obj) {
        ((Transition) obj).addTarget(view);
    }

    @Override // i.tp0
    /* renamed from: ۦۖ۬ */
    public final void mo8881(ViewGroup viewGroup, Object obj) {
        ys2.m10219(viewGroup, (Transition) obj);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m10173(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        Transition transition = (Transition) obj;
        int i2 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int size = transitionSet.f1639.size();
            while (i2 < size) {
                m10173((i2 < 0 || i2 >= transitionSet.f1639.size()) ? null : (Transition) transitionSet.f1639.get(i2), arrayList, arrayList2);
                i2++;
            }
            return;
        }
        if (m10172(transition)) {
            return;
        }
        List<View> targets = transition.getTargets();
        if (targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size2 = arrayList2 == null ? 0 : arrayList2.size();
            while (i2 < size2) {
                transition.addTarget((View) arrayList2.get(i2));
                i2++;
            }
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                transition.removeTarget((View) arrayList.get(size3));
            }
        }
    }
}
