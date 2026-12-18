package i;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class a63 {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m3340(View view, int i2, int i3) {
        view.setScrollIndicators(i2, i3);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static ac3 m3341(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        ac3 m3442 = ac3.m3442(null, rootWindowInsets);
        xb3 xb3Var = m3442.f2670;
        xb3Var.mo8810(m3442);
        xb3Var.mo8816(view.getRootView());
        return m3442;
    }
}
