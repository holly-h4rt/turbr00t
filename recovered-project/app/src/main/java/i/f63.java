package i;

import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class f63 {
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m5320(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static CharSequence m5321(View view) {
        return view.getStateDescription();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static WindowInsets m5322(View view, WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static fc3 m5323(View view) {
        WindowInsetsController windowInsetsController = view.getWindowInsetsController();
        if (windowInsetsController != null) {
            return new fc3(windowInsetsController);
        }
        return null;
    }
}
