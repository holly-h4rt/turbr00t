package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cp {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final float f3797;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final float f3798;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final float f3799;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final float f3800;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final float f3801;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float f3802;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float f3803;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float f3804;

    public cp(View view) {
        this.f3803 = view.getTranslationX();
        this.f3802 = view.getTranslationY();
        u53 u53Var = i63.f7043;
        this.f3804 = z53.m10326(view);
        this.f3799 = view.getScaleX();
        this.f3797 = view.getScaleY();
        this.f3798 = view.getRotationX();
        this.f3800 = view.getRotationY();
        this.f3801 = view.getRotation();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cp)) {
            return false;
        }
        cp cpVar = (cp) obj;
        return cpVar.f3803 == this.f3803 && cpVar.f3802 == this.f3802 && cpVar.f3804 == this.f3804 && cpVar.f3799 == this.f3799 && cpVar.f3797 == this.f3797 && cpVar.f3798 == this.f3798 && cpVar.f3800 == this.f3800 && cpVar.f3801 == this.f3801;
    }

    public final int hashCode() {
        float f = this.f3803;
        int floatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
        float f2 = this.f3802;
        int floatToIntBits2 = (floatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
        float f3 = this.f3804;
        int floatToIntBits3 = (floatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
        float f4 = this.f3799;
        int floatToIntBits4 = (floatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
        float f5 = this.f3797;
        int floatToIntBits5 = (floatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
        float f6 = this.f3798;
        int floatToIntBits6 = (floatToIntBits5 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
        float f7 = this.f3800;
        int floatToIntBits7 = (floatToIntBits6 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
        float f8 = this.f3801;
        return floatToIntBits7 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0);
    }
}
