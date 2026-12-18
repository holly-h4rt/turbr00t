package i;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class x53 {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static WindowInsets m9884(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static WindowInsets m9885(View view, WindowInsets windowInsets) {
        int i2 = m63.f9451;
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m9886(View view) {
        view.requestApplyInsets();
    }
}
