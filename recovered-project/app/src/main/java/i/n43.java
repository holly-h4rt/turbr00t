package i;

import android.content.res.ColorStateList;
import android.graphics.Paint;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n43 extends q43 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Paint.Join f9993;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f9994;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public float f9995;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public Paint.Cap f9996;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float f9997;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public ct f9998;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public ct f9999;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f10000;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public float f10001;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float f10002;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f10003;

    public float getFillAlpha() {
        return this.f10003;
    }

    public int getFillColor() {
        return this.f9998.f3841;
    }

    public float getStrokeAlpha() {
        return this.f10002;
    }

    public int getStrokeColor() {
        return this.f9999.f3841;
    }

    public float getStrokeWidth() {
        return this.f9997;
    }

    public float getTrimPathEnd() {
        return this.f10001;
    }

    public float getTrimPathOffset() {
        return this.f9995;
    }

    public float getTrimPathStart() {
        return this.f10000;
    }

    public void setFillAlpha(float f) {
        this.f10003 = f;
    }

    public void setFillColor(int i2) {
        this.f9998.f3841 = i2;
    }

    public void setStrokeAlpha(float f) {
        this.f10002 = f;
    }

    public void setStrokeColor(int i2) {
        this.f9999.f3841 = i2;
    }

    public void setStrokeWidth(float f) {
        this.f9997 = f;
    }

    public void setTrimPathEnd(float f) {
        this.f10001 = f;
    }

    public void setTrimPathOffset(float f) {
        this.f9995 = f;
    }

    public void setTrimPathStart(float f) {
        this.f10000 = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // i.p43
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo7462(int[] iArr) {
        boolean z;
        ct ctVar;
        ct ctVar2 = this.f9998;
        boolean z2 = true;
        if (ctVar2.m4066()) {
            ColorStateList colorStateList = (ColorStateList) ctVar2.f3842;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != ctVar2.f3841) {
                ctVar2.f3841 = colorForState;
                z = true;
                ctVar = this.f9999;
                if (ctVar.m4066()) {
                    ColorStateList colorStateList2 = (ColorStateList) ctVar.f3842;
                    int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                    if (colorForState2 != ctVar.f3841) {
                        ctVar.f3841 = colorForState2;
                        return z | z2;
                    }
                }
                z2 = false;
                return z | z2;
            }
        }
        z = false;
        ctVar = this.f9999;
        if (ctVar.m4066()) {
        }
        z2 = false;
        return z | z2;
    }

    @Override // i.p43
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean mo7463() {
        return this.f9998.m4066() || this.f9999.m4066();
    }
}
