package i;

import android.graphics.Canvas;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class u92 extends b23 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f14527;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ y92 f14528;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public float f14529;

    public u92(y92 y92Var, float f, float f2) {
        this.f14528 = y92Var;
        this.f14527 = f;
        this.f14529 = f2;
    }

    @Override // i.b23
    /* renamed from: ۦۗۚ */
    public void mo3659(String str) {
        y92 y92Var = this.f14528;
        if (y92Var.m10109()) {
            w92 w92Var = (w92) y92Var.f16652;
            if (w92Var.f15646) {
                ((Canvas) y92Var.f16660).drawText(str, this.f14527, this.f14529, w92Var.f15647);
            }
            w92 w92Var2 = (w92) y92Var.f16652;
            if (w92Var2.f15648) {
                ((Canvas) y92Var.f16660).drawText(str, this.f14527, this.f14529, w92Var2.f15642);
            }
        }
        this.f14527 = ((w92) y92Var.f16652).f15647.measureText(str) + this.f14527;
    }
}
