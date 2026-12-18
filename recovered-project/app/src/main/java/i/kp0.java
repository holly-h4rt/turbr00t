package i;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class kp0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final jp0 f8494 = jp0.f7946;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m6566(h93 h93Var) {
        if (FragmentManager.isLoggingEnabled(3)) {
            h93Var.f6525.getClass();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static jp0 m6567(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
                parentFragmentManager.getClass();
                if (parentFragmentManager.getStrictModePolicy() != null) {
                    jp0 strictModePolicy = parentFragmentManager.getStrictModePolicy();
                    strictModePolicy.getClass();
                    return strictModePolicy;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return f8494;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final void m6568(Fragment fragment, String str) {
        str.getClass();
        m6566(new h93(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + str));
        m6567(fragment).getClass();
    }
}
