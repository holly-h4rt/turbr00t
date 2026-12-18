package i;

import android.view.animation.Interpolator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class im1 implements Interpolator {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f7337;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f7338;

    public /* synthetic */ im1(Object obj, int i2) {
        this.f7338 = i2;
        this.f7337 = obj;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        int i2 = this.f7338;
        Object obj = this.f7337;
        return (i2 == 0 || i2 == 1 || i2 == 2) ? (float) ((ne0) obj).mo5150(f) : ((l63) obj).f8842.getInterpolation(f);
    }
}
