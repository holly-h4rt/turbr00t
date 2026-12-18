package i;

import android.view.ViewGroup;
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import com.turbr00t.idm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ys2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final AutoTransition f16969 = new AutoTransition();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final ThreadLocal f16968 = new ThreadLocal();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final ArrayList f16970 = new ArrayList();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m10218(ViewGroup viewGroup) {
        f16970.remove(viewGroup);
        ArrayList arrayList = (ArrayList) m10220().get(viewGroup);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ((Transition) arrayList2.get(size)).forceToEnd(viewGroup);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.ViewTreeObserver$OnPreDrawListener, java.lang.Object, android.view.View$OnAttachStateChangeListener, i.xs2] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m10219(ViewGroup viewGroup, Transition transition) {
        ArrayList arrayList = f16970;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (transition == null) {
            transition = f16969;
        }
        Transition mo2582clone = transition.mo2582clone();
        ArrayList arrayList2 = (ArrayList) m10220().get(viewGroup);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((Transition) it.next()).pause(viewGroup);
            }
        }
        if (mo2582clone != null) {
            mo2582clone.captureValues(viewGroup, true);
        }
        if (viewGroup.getTag(R.id.transition_current_scene) != null) {
            mw.m7332();
            return;
        }
        viewGroup.setTag(R.id.transition_current_scene, null);
        if (mo2582clone != null) {
            ?? obj = new Object();
            obj.f16379 = mo2582clone;
            obj.f16380 = viewGroup;
            viewGroup.addOnAttachStateChangeListener(obj);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(obj);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [i.df2, i.aa, java.lang.Object] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static aa m10220() {
        aa aaVar;
        ThreadLocal threadLocal = f16968;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (aaVar = (aa) weakReference.get()) != null) {
            return aaVar;
        }
        ?? df2Var = new df2(0);
        threadLocal.set(new WeakReference(df2Var));
        return df2Var;
    }
}
