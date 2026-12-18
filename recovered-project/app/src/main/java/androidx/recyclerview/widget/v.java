package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Interpolator f1517;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f1518;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f1519;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f1520;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f1521;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f1522;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f1523;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2545(int i2, int i3, Interpolator interpolator, int i4) {
        this.f1522 = i2;
        this.f1521 = i3;
        this.f1523 = i4;
        this.f1517 = interpolator;
        this.f1518 = true;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2546(RecyclerView recyclerView) {
        String str;
        int i2 = this.f1519;
        if (i2 < 0) {
            if (!this.f1518) {
                this.f1520 = 0;
                return;
            }
            Interpolator interpolator = this.f1517;
            if (interpolator == null || this.f1523 >= 1) {
                int i3 = this.f1523;
                if (i3 >= 1) {
                    recyclerView.mViewFlinger.m2549(this.f1522, this.f1521, interpolator, i3);
                    this.f1520++;
                } else {
                    str = "Scroll duration must be a positive number";
                }
            } else {
                str = "If you provide an interpolator, you must set a positive duration";
            }
            jk.m6318(str);
            return;
        }
        this.f1519 = -1;
        recyclerView.jumpToPositionForSmoothScroller(i2);
        this.f1518 = false;
    }
}
