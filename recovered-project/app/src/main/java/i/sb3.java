package i;

import android.view.WindowInsets;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class sb3 extends rb3 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public j21 f13425;

    public sb3(ac3 ac3Var, WindowInsets windowInsets) {
        super(ac3Var, windowInsets);
        this.f13425 = null;
    }

    @Override // i.xb3
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public void mo9121(j21 j21Var) {
        this.f13425 = j21Var;
    }

    @Override // i.xb3
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean mo9122() {
        return this.f12862.isConsumed();
    }

    @Override // i.xb3
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final j21 mo9123() {
        j21 j21Var = this.f13425;
        if (j21Var != null) {
            return j21Var;
        }
        WindowInsets windowInsets = this.f12862;
        j21 m6189 = j21.m6189(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.f13425 = m6189;
        return m6189;
    }

    @Override // i.xb3
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ac3 mo9124() {
        return ac3.m3442(null, this.f12862.consumeStableInsets());
    }

    @Override // i.xb3
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public ac3 mo9125() {
        return ac3.m3442(null, this.f12862.consumeSystemWindowInsets());
    }
}
