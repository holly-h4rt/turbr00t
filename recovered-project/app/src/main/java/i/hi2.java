package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hi2 extends km1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ug2 f6661;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ii2 f6662;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public gi2 f6663;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.ii2, i.gi2, java.lang.Object] */
    public hi2() {
        ?? obj = new Object();
        obj.f7274 = false;
        this.f6662 = obj;
        this.f6663 = obj;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return this.f6663.getInterpolation(f);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5836(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        ii2 ii2Var = this.f6662;
        this.f6663 = ii2Var;
        ii2Var.f7275 = f;
        boolean z = f > f2;
        ii2Var.f7274 = z;
        if (z) {
            f3 = -f3;
            f7 = f - f2;
        } else {
            f7 = f2 - f;
        }
        ii2Var.m6124(f3, f7, f5, f6, f4);
    }

    @Override // i.km1
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float mo5837() {
        return this.f6663.mo5637();
    }
}
