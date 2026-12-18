package i;

import android.view.View;
import android.view.WindowInsetsAnimation;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ib3 extends jb3 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final WindowInsetsAnimation f7200;

    public ib3(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f7200 = windowInsetsAnimation;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static j21 m6098(WindowInsetsAnimation.Bounds bounds) {
        return j21.m6186(bounds.getUpperBound());
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static j21 m6099(WindowInsetsAnimation.Bounds bounds) {
        return j21.m6186(bounds.getLowerBound());
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m6100(View view, cb3 cb3Var) {
        view.setWindowInsetsAnimationCallback(new hb3(cb3Var));
    }

    @Override // i.jb3
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo6101(float f) {
        this.f7200.setFraction(f);
    }

    @Override // i.jb3
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int mo6102() {
        return this.f7200.getTypeMask();
    }

    @Override // i.jb3
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final long mo6103() {
        return this.f7200.getDurationMillis();
    }

    @Override // i.jb3
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float mo6104() {
        return this.f7200.getAlpha();
    }

    @Override // i.jb3
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float mo6105() {
        return this.f7200.getInterpolatedFraction();
    }
}
