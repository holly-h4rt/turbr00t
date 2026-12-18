package i;

import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yk1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Runnable f16821;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final CopyOnWriteArrayList f16820 = new CopyOnWriteArrayList();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final HashMap f16822 = new HashMap();

    public yk1(Runnable runnable) {
        this.f16821 = runnable;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m10144(il1 il1Var) {
        this.f16820.remove(il1Var);
        xk1 xk1Var = (xk1) this.f16822.remove(il1Var);
        if (xk1Var != null) {
            xk1Var.f16318.mo5098(xk1Var.f16317);
            xk1Var.f16317 = null;
        }
        this.f16821.run();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10145(final il1 il1Var, k81 k81Var, final d81 d81Var) {
        e81 lifecycle = k81Var.getLifecycle();
        HashMap hashMap = this.f16822;
        xk1 xk1Var = (xk1) hashMap.remove(il1Var);
        if (xk1Var != null) {
            xk1Var.f16318.mo5098(xk1Var.f16317);
            xk1Var.f16317 = null;
        }
        hashMap.put(il1Var, new xk1(lifecycle, new i81() { // from class: i.wk1
            @Override // i.i81
            public final void onStateChanged(k81 k81Var2, c81 c81Var) {
                yk1 yk1Var = yk1.this;
                Runnable runnable = yk1Var.f16821;
                CopyOnWriteArrayList copyOnWriteArrayList = yk1Var.f16820;
                c81.Companion.getClass();
                d81 d81Var2 = d81Var;
                d81Var2.getClass();
                int ordinal = d81Var2.ordinal();
                c81 c81Var2 = null;
                c81 c81Var3 = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : c81.ON_RESUME : c81.ON_START : c81.ON_CREATE;
                il1 il1Var2 = il1Var;
                if (c81Var == c81Var3) {
                    copyOnWriteArrayList.add(il1Var2);
                } else {
                    c81 c81Var4 = c81.ON_DESTROY;
                    if (c81Var == c81Var4) {
                        yk1Var.m10144(il1Var2);
                        return;
                    }
                    int ordinal2 = d81Var2.ordinal();
                    if (ordinal2 == 2) {
                        c81Var2 = c81Var4;
                    } else if (ordinal2 == 3) {
                        c81Var2 = c81.ON_STOP;
                    } else if (ordinal2 == 4) {
                        c81Var2 = c81.ON_PAUSE;
                    }
                    if (c81Var != c81Var2) {
                        return;
                    } else {
                        copyOnWriteArrayList.remove(il1Var2);
                    }
                }
                runnable.run();
            }
        }));
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10146(il1 il1Var, k81 k81Var) {
        this.f16820.add(il1Var);
        this.f16821.run();
        e81 lifecycle = k81Var.getLifecycle();
        HashMap hashMap = this.f16822;
        xk1 xk1Var = (xk1) hashMap.remove(il1Var);
        if (xk1Var != null) {
            xk1Var.f16318.mo5098(xk1Var.f16317);
            xk1Var.f16317 = null;
        }
        hashMap.put(il1Var, new xk1(lifecycle, new jt(1, this, il1Var)));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m10147(MenuItem menuItem) {
        Iterator it = this.f16820.iterator();
        while (it.hasNext()) {
            if (((to0) ((il1) it.next())).f14201.dispatchOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }
}
