package i;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ds1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public OnBackInvokedDispatcher f4589;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f4590;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final OnBackInvokedCallback f4591;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f4592;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final t9 f4593 = new t9();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Runnable f4594;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public ur1 f4595;

    public ds1(Runnable runnable) {
        OnBackInvokedCallback m9940;
        this.f4594 = runnable;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            if (i2 >= 34) {
                m9940 = zr1.f17446.m10422(new vr1(this, 0), new vr1(this, 1), new wr1(this, 0), new wr1(this, 1));
            } else {
                m9940 = xr1.f16371.m9940(new wr1(this, 2));
            }
            this.f4591 = m9940;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m4910() {
        boolean z;
        boolean z2 = this.f4592;
        t9 t9Var = this.f4593;
        if (t9Var == null || !t9Var.isEmpty()) {
            Iterator it = t9Var.iterator();
            while (it.hasNext()) {
                if (((ur1) it.next()).f14830) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        this.f4592 = z;
        if (z == z2 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        m4911(z);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m4911(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f4589;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.f4591) == null) {
            return;
        }
        xr1 xr1Var = xr1.f16371;
        boolean z2 = this.f4590;
        if (z) {
            if (z2) {
                return;
            }
            xr1Var.m9939(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f4590 = true;
            return;
        }
        if (z2) {
            xr1Var.m9941(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f4590 = false;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m4912() {
        Object obj;
        if (this.f4595 == null) {
            t9 t9Var = this.f4593;
            ListIterator listIterator = t9Var.listIterator(t9Var.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                } else {
                    obj = listIterator.previous();
                    if (((ur1) obj).f14830) {
                        break;
                    }
                }
            }
        }
        this.f4595 = null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m4913(k81 k81Var, ur1 ur1Var) {
        ur1Var.getClass();
        e81 lifecycle = k81Var.getLifecycle();
        if (((n81) lifecycle).f10101 != d81.f4273) {
            ur1Var.f14829.add(new as1(this, lifecycle, ur1Var));
            m4910();
            ur1Var.f14831 = new cs1(0, this, ds1.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m4914() {
        ur1 ur1Var;
        ur1 ur1Var2 = this.f4595;
        if (ur1Var2 == null) {
            t9 t9Var = this.f4593;
            ListIterator listIterator = t9Var.listIterator(t9Var.mo3951());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    ur1Var = 0;
                    break;
                } else {
                    ur1Var = listIterator.previous();
                    if (((ur1) ur1Var).f14830) {
                        break;
                    }
                }
            }
            ur1Var2 = ur1Var;
        }
        this.f4595 = null;
        if (ur1Var2 != null) {
            ur1Var2.mo8479();
        } else {
            this.f4594.run();
        }
    }
}
