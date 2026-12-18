package i;

import android.view.WindowInsets;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ub3 extends tb3 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public j21 f14576;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public j21 f14577;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public j21 f14578;

    public ub3(ac3 ac3Var, WindowInsets windowInsets) {
        super(ac3Var, windowInsets);
        this.f14578 = null;
        this.f14577 = null;
        this.f14576 = null;
    }

    @Override // i.sb3, i.xb3
    /* renamed from: ۦۖۗ */
    public void mo9121(j21 j21Var) {
    }

    @Override // i.rb3, i.xb3
    /* renamed from: ۦۖۘ */
    public ac3 mo8811(int i2, int i3, int i4, int i5) {
        return ac3.m3442(null, this.f12862.inset(i2, i3, i4, i5));
    }

    @Override // i.xb3
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public j21 mo9467() {
        j21 j21Var = this.f14576;
        if (j21Var != null) {
            return j21Var;
        }
        j21 m6186 = j21.m6186(this.f12862.getTappableElementInsets());
        this.f14576 = m6186;
        return m6186;
    }

    @Override // i.xb3
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public j21 mo9468() {
        j21 j21Var = this.f14578;
        if (j21Var != null) {
            return j21Var;
        }
        j21 m6186 = j21.m6186(this.f12862.getSystemGestureInsets());
        this.f14578 = m6186;
        return m6186;
    }

    @Override // i.xb3
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public j21 mo9469() {
        j21 j21Var = this.f14577;
        if (j21Var != null) {
            return j21Var;
        }
        j21 m6186 = j21.m6186(this.f12862.getMandatorySystemGestureInsets());
        this.f14577 = m6186;
        return m6186;
    }
}
