package i;

import android.os.Looper;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ir1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final /* synthetic */ int f7403 = 0;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final om2 f7404;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public sb2 f7405;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final z1 f7406;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public sb2 f7407;

    public ir1(z1 z1Var) {
        this.f7406 = z1Var;
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            this.f7404 = new om2(myLooper);
        } else {
            jk.m6313("Object must not be null");
            throw null;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m6150(ir1 ir1Var, Runnable runnable) {
        sb2 sb2Var = ir1Var.f7407;
        if (sb2Var != null) {
            sb2Var.execute(runnable);
        } else {
            ir1Var.f7404.execute(runnable);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final hr1 m6151(ns1 ns1Var) {
        hr1 hr1Var = new hr1(ns1Var, this);
        ns1 ns1Var2 = hr1Var.f6824;
        if (ns1Var2 != null) {
            m6150(this, new fs1(ns1Var2, 1));
        }
        xq0 xq0Var = new xq0(this, hr1Var, false, 9);
        sb2 sb2Var = this.f7405;
        if (sb2Var != null) {
            sb2Var.execute(xq0Var);
        } else {
            this.f7404.execute(xq0Var);
        }
        return hr1Var;
    }
}
