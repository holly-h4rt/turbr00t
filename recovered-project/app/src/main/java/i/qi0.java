package i;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qi0 extends l32 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ti0 f12327;

    public qi0(ti0 ti0Var) {
        this.f12327 = ti0Var;
    }

    @Override // i.l32
    public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        ti0 ti0Var = this.f12327;
        int i4 = ti0Var.f14111;
        int computeVerticalScrollRange = ti0Var.f14096.computeVerticalScrollRange();
        int i5 = ti0Var.f14095;
        ti0Var.f14119 = computeVerticalScrollRange - i5 > 0 && i5 >= i4;
        int computeHorizontalScrollRange = ti0Var.f14096.computeHorizontalScrollRange();
        int i6 = ti0Var.f14094;
        boolean z = computeHorizontalScrollRange - i6 > 0 && i6 >= i4;
        ti0Var.f14120 = z;
        boolean z2 = ti0Var.f14119;
        if (!z2 && !z) {
            if (ti0Var.f14115 != 0) {
                ti0Var.m9329(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i5;
            ti0Var.f14100 = (int) ((((f / 2.0f) + computeVerticalScrollOffset) * f) / computeVerticalScrollRange);
            ti0Var.f14099 = Math.min(i5, (i5 * i5) / computeVerticalScrollRange);
        }
        if (ti0Var.f14120) {
            float f2 = computeHorizontalScrollOffset;
            float f3 = i6;
            ti0Var.f14102 = (int) ((((f3 / 2.0f) + f2) * f3) / computeHorizontalScrollRange);
            ti0Var.f14098 = Math.min(i6, (i6 * i6) / computeHorizontalScrollRange);
        }
        int i7 = ti0Var.f14115;
        if (i7 == 0 || i7 == 1) {
            ti0Var.m9329(1);
        }
    }
}
