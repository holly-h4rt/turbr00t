package i;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class uc0 {
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m9470(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static OnBackInvokedCallback m9471(Runnable runnable) {
        Objects.requireNonNull(runnable);
        return new g8(runnable, 3);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static OnBackInvokedDispatcher m9472(DrawerLayout drawerLayout) {
        return drawerLayout.findOnBackInvokedDispatcher();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m9473(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
    }
}
