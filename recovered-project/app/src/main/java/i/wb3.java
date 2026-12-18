package i;

import android.view.WindowInsets;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wb3 extends vb3 {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final ac3 f15697;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f15697 = ac3.m3442(null, windowInsets);
    }

    public wb3(ac3 ac3Var, WindowInsets windowInsets) {
        super(ac3Var, windowInsets);
    }

    @Override // i.vb3, i.rb3, i.xb3
    /* renamed from: ۦۖۜ */
    public boolean mo8813(int i2) {
        return this.f12862.isVisible(zb3.m10347(i2));
    }

    @Override // i.vb3, i.rb3, i.xb3
    /* renamed from: ۦۖۡ */
    public j21 mo8815(int i2) {
        return j21.m6186(this.f12862.getInsets(zb3.m10347(i2)));
    }

    @Override // i.vb3, i.rb3, i.xb3
    /* renamed from: ۦۖۦ */
    public j21 mo8817(int i2) {
        return j21.m6186(this.f12862.getInsetsIgnoringVisibility(zb3.m10347(i2)));
    }
}
