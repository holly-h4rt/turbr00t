package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class t63 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final u63 f13840 = new u63();

    /* renamed from: ۦۖۢ */
    public void mo2317() {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9237() {
        u63 u63Var = this.f13840;
        if (u63Var != null && !u63Var.f14470) {
            u63Var.f14470 = true;
            synchronized (u63Var.f14472) {
                Iterator it = u63Var.f14471.values().iterator();
                while (it.hasNext()) {
                    u63.m9450((AutoCloseable) it.next());
                }
                Iterator it2 = u63Var.f14473.iterator();
                while (it2.hasNext()) {
                    u63.m9450((AutoCloseable) it2.next());
                }
                u63Var.f14473.clear();
            }
        }
        mo2317();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9238(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        u63 u63Var = this.f13840;
        if (u63Var != null) {
            if (u63Var.f14470) {
                u63.m9450(autoCloseable);
                return;
            }
            synchronized (u63Var.f14472) {
                autoCloseable2 = (AutoCloseable) u63Var.f14471.put(str, autoCloseable);
            }
            u63.m9450(autoCloseable2);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final AutoCloseable m9239(String str) {
        AutoCloseable autoCloseable;
        u63 u63Var = this.f13840;
        if (u63Var == null) {
            return null;
        }
        synchronized (u63Var.f14472) {
            autoCloseable = (AutoCloseable) u63Var.f14471.get(str);
        }
        return autoCloseable;
    }
}
