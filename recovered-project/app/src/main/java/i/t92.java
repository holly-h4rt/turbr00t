package i;

import android.graphics.Canvas;
import android.graphics.Path;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t92 extends u92 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Path f13889;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ y92 f13890;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t92(y92 y92Var, Path path, float f) {
        super(y92Var, f, 0.0f);
        this.f13890 = y92Var;
        this.f13889 = path;
    }

    @Override // i.u92, i.b23
    /* renamed from: ۦۗۚ */
    public final void mo3659(String str) {
        String str2;
        y92 y92Var = this.f13890;
        if (y92Var.m10109()) {
            w92 w92Var = (w92) y92Var.f16652;
            if (w92Var.f15646) {
                ((Canvas) y92Var.f16660).drawTextOnPath(str, this.f13889, this.f14527, this.f14529, w92Var.f15647);
                str2 = str;
            } else {
                str2 = str;
            }
            w92 w92Var2 = (w92) y92Var.f16652;
            if (w92Var2.f15648) {
                ((Canvas) y92Var.f16660).drawTextOnPath(str2, this.f13889, this.f14527, this.f14529, w92Var2.f15642);
            }
        } else {
            str2 = str;
        }
        this.f14527 = ((w92) y92Var.f16652).f15647.measureText(str2) + this.f14527;
    }
}
