package i;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xr1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final xr1 f16371 = new Object();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9939(Object obj, int i2, Object obj2) {
        obj.getClass();
        obj2.getClass();
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i2, (OnBackInvokedCallback) obj2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final OnBackInvokedCallback m9940(lq0 lq0Var) {
        lq0Var.getClass();
        return new g8(lq0Var, 2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9941(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
