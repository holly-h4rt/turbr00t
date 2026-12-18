package androidx.recyclerview.widget;

import android.view.View;
import i.ws1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f1486;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f1487;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f1488;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ws1 f1489;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f1490;

    public e() {
        m2500();
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f1488 + ", mCoordinate=" + this.f1490 + ", mLayoutFromEnd=" + this.f1487 + ", mValid=" + this.f1486 + '}';
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2498(int i2, View view) {
        int min;
        int m9838 = this.f1489.m9838();
        if (m9838 >= 0) {
            boolean z = this.f1487;
            ws1 ws1Var = this.f1489;
            if (z) {
                this.f1490 = this.f1489.m9838() + ws1Var.mo2515(view);
            } else {
                this.f1490 = ws1Var.mo2508(view);
            }
            this.f1488 = i2;
            return;
        }
        this.f1488 = i2;
        boolean z2 = this.f1487;
        ws1 ws1Var2 = this.f1489;
        if (z2) {
            int mo2513 = (ws1Var2.mo2513() - m9838) - this.f1489.mo2515(view);
            this.f1490 = this.f1489.mo2513() - mo2513;
            if (mo2513 <= 0) {
                return;
            }
            int mo2516 = this.f1490 - this.f1489.mo2516(view);
            int mo2504 = this.f1489.mo2504();
            int min2 = mo2516 - (Math.min(this.f1489.mo2508(view) - mo2504, 0) + mo2504);
            if (min2 >= 0) {
                return;
            }
            min = Math.min(mo2513, -min2) + this.f1490;
        } else {
            int mo2508 = ws1Var2.mo2508(view);
            int mo25042 = mo2508 - this.f1489.mo2504();
            this.f1490 = mo2508;
            if (mo25042 <= 0) {
                return;
            }
            int mo25132 = (this.f1489.mo2513() - Math.min(0, (this.f1489.mo2513() - m9838) - this.f1489.mo2515(view))) - (this.f1489.mo2516(view) + mo2508);
            if (mo25132 >= 0) {
                return;
            } else {
                min = this.f1490 - Math.min(mo25042, -mo25132);
            }
        }
        this.f1490 = min;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2499() {
        boolean z = this.f1487;
        ws1 ws1Var = this.f1489;
        this.f1490 = z ? ws1Var.mo2513() : ws1Var.mo2504();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2500() {
        this.f1488 = -1;
        this.f1490 = Integer.MIN_VALUE;
        this.f1487 = false;
        this.f1486 = false;
    }
}
