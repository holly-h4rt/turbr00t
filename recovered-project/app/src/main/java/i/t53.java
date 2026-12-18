package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t53 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final kd0 f13829;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final s53 f13830;

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, i.kd0] */
    public t53(s53 s53Var) {
        this.f13830 = s53Var;
        ?? obj = new Object();
        obj.f8346 = 0;
        this.f13829 = obj;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m9232(View view) {
        s53 s53Var = this.f13830;
        int mo2523 = s53Var.mo2523();
        int mo2525 = s53Var.mo2525();
        int mo2524 = s53Var.mo2524(view);
        int mo2521 = s53Var.mo2521(view);
        kd0 kd0Var = this.f13829;
        kd0Var.f8345 = mo2523;
        kd0Var.f8347 = mo2525;
        kd0Var.f8344 = mo2524;
        kd0Var.f8343 = mo2521;
        kd0Var.f8346 = 24579;
        return kd0Var.m6526();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final View m9233(int i2, int i3, int i4, int i5) {
        s53 s53Var = this.f13830;
        int mo2523 = s53Var.mo2523();
        int mo2525 = s53Var.mo2525();
        int i6 = i3 > i2 ? 1 : -1;
        View view = null;
        while (i2 != i3) {
            View mo2522 = s53Var.mo2522(i2);
            int mo2524 = s53Var.mo2524(mo2522);
            int mo2521 = s53Var.mo2521(mo2522);
            kd0 kd0Var = this.f13829;
            kd0Var.f8345 = mo2523;
            kd0Var.f8347 = mo2525;
            kd0Var.f8344 = mo2524;
            kd0Var.f8343 = mo2521;
            if (i4 != 0) {
                kd0Var.f8346 = i4;
                if (kd0Var.m6526()) {
                    return mo2522;
                }
            }
            if (i5 != 0) {
                kd0Var.f8346 = i5;
                if (kd0Var.m6526()) {
                    view = mo2522;
                }
            }
            i2 += i6;
        }
        return view;
    }
}
