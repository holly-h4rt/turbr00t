package i;

import android.app.Activity;
import android.app.FragmentManager;
import i.x42;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class v42 {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m9607(Activity activity) {
        x42.a.Companion.getClass();
        w42.m9770(activity);
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new x42(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9608(Activity activity, c81 c81Var) {
        c81Var.getClass();
        if (activity instanceof k81) {
            e81 lifecycle = ((k81) activity).getLifecycle();
            if (lifecycle instanceof n81) {
                ((n81) lifecycle).m7516(c81Var);
            }
        }
    }
}
