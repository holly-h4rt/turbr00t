package i;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class vb3 extends ub3 {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final ac3 f15153;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f15153 = ac3.m3442(null, windowInsets);
    }

    public vb3(ac3 ac3Var, WindowInsets windowInsets) {
        super(ac3Var, windowInsets);
    }

    @Override // i.rb3, i.xb3
    /* renamed from: ۦۖۜ */
    public boolean mo8813(int i2) {
        return this.f12862.isVisible(yb3.m10138(i2));
    }

    @Override // i.rb3, i.xb3
    /* renamed from: ۦۖۡ */
    public j21 mo8815(int i2) {
        return j21.m6186(this.f12862.getInsets(yb3.m10138(i2)));
    }

    @Override // i.rb3, i.xb3
    /* renamed from: ۦۖۢ */
    public final void mo8816(View view) {
    }

    @Override // i.rb3, i.xb3
    /* renamed from: ۦۖۦ */
    public j21 mo8817(int i2) {
        return j21.m6186(this.f12862.getInsetsIgnoringVisibility(yb3.m10138(i2)));
    }
}
