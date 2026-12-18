package i;

import androidx.cardview.widget.CardView;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class yn implements ao {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10156(zn znVar) {
        float f;
        float f2;
        androidx.cardview.widget.a aVar = (androidx.cardview.widget.a) znVar;
        if (!aVar.f634.getUseCompatPadding()) {
            aVar.m2126(0, 0, 0, 0);
            return;
        }
        b72 b72Var = aVar.f635;
        float f3 = b72Var.f3042;
        float f4 = b72Var.f3050;
        CardView cardView = aVar.f634;
        if (cardView.getPreventCornerOverlap()) {
            f = (float) (((1.0d - c72.f3596) * f4) + f3);
        } else {
            int i2 = c72.f3595;
            f = f3;
        }
        int ceil = (int) Math.ceil(f);
        if (cardView.getPreventCornerOverlap()) {
            f2 = (float) (((1.0d - c72.f3596) * f4) + (f3 * 1.5f));
        } else {
            f2 = f3 * 1.5f;
        }
        int ceil2 = (int) Math.ceil(f2);
        aVar.m2126(ceil, ceil2, ceil, ceil2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10157(zn znVar, float f) {
        androidx.cardview.widget.a aVar = (androidx.cardview.widget.a) znVar;
        b72 b72Var = aVar.f635;
        boolean useCompatPadding = aVar.f634.getUseCompatPadding();
        boolean preventCornerOverlap = aVar.f634.getPreventCornerOverlap();
        if (f != b72Var.f3042 || b72Var.f3043 != useCompatPadding || b72Var.f3047 != preventCornerOverlap) {
            b72Var.f3042 = f;
            b72Var.f3043 = useCompatPadding;
            b72Var.f3047 = preventCornerOverlap;
            b72Var.m3689(null);
            b72Var.invalidateSelf();
        }
        m10156(znVar);
    }
}
