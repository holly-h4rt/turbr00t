package com.google.android.material.bottomappbar;

import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.ShapePath;
import i.f30;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class BottomAppBarTopEdgeTreatment extends EdgeTreatment implements Cloneable {
    private static final int ANGLE_LEFT = 180;
    private static final int ANGLE_UP = 270;
    private static final int ARC_HALF = 180;
    private static final int ARC_QUARTER = 90;
    private static final float ROUNDED_CORNER_FAB_OFFSET = 1.75f;
    private float cradleVerticalOffset;
    private float fabCornerSize = -1.0f;
    private float fabDiameter;
    private float fabMargin;
    private float horizontalOffset;
    private float roundedCornerRadius;

    public BottomAppBarTopEdgeTreatment(float f, float f2, float f3) {
        this.fabMargin = f;
        this.roundedCornerRadius = f2;
        setCradleVerticalOffset(f3);
        this.horizontalOffset = 0.0f;
    }

    public float getCradleVerticalOffset() {
        return this.cradleVerticalOffset;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float f, float f2, float f3, ShapePath shapePath) {
        ShapePath shapePath2;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        ShapePath shapePath3;
        float f10;
        float f11 = this.fabDiameter;
        if (f11 != 0.0f) {
            float f12 = ((this.fabMargin * 2.0f) + f11) / 2.0f;
            float f13 = f3 * this.roundedCornerRadius;
            float f14 = f2 + this.horizontalOffset;
            float m5282 = f30.m5282(1.0f, f3, f12, this.cradleVerticalOffset * f3);
            if (m5282 / f12 < 1.0f) {
                float f15 = this.fabCornerSize;
                float f16 = f15 * f3;
                boolean z = f15 == -1.0f || Math.abs((f15 * 2.0f) - f11) < 0.1f;
                if (z) {
                    f4 = m5282;
                    f5 = 0.0f;
                } else {
                    f5 = ROUNDED_CORNER_FAB_OFFSET;
                    f4 = 0.0f;
                }
                float f17 = f12 + f13;
                float f18 = f4 + f13;
                float sqrt = (float) Math.sqrt((f17 * f17) - (f18 * f18));
                float f19 = f14 - sqrt;
                float f20 = f14 + sqrt;
                float degrees = (float) Math.toDegrees(Math.atan(sqrt / f18));
                float f21 = 90.0f;
                float f22 = (90.0f - degrees) + f5;
                shapePath.lineTo(f19, 0.0f);
                float f23 = f19 - f13;
                float f24 = f19 + f13;
                float f25 = f13 * 2.0f;
                shapePath.addArc(f23, 0.0f, f24, f25, 270.0f, degrees);
                if (z) {
                    float f26 = f14 - f12;
                    f9 = (-f12) - f4;
                    f6 = f14 + f12;
                    f7 = f12 - f4;
                    f21 = 180.0f - f22;
                    f8 = (f22 * 2.0f) - 180.0f;
                    f10 = f26;
                    shapePath3 = shapePath;
                } else {
                    float f27 = this.fabMargin;
                    float f28 = f16 * 2.0f;
                    float f29 = f27 + f28;
                    float f30 = f14 - f12;
                    float f31 = f16 + f27;
                    shapePath.addArc(f30, -f31, f29 + f30, f31, 180.0f - f22, ((f22 * 2.0f) - 180.0f) / 2.0f);
                    f6 = f14 + f12;
                    float f32 = this.fabMargin;
                    shapePath.lineTo(f6 - ((f32 / 2.0f) + f16), f32 + f16);
                    float f33 = this.fabMargin;
                    float f34 = f6 - (f28 + f33);
                    f7 = f16 + f33;
                    f8 = f22 - 90.0f;
                    f9 = -f7;
                    shapePath3 = shapePath;
                    f10 = f34;
                }
                shapePath3.addArc(f10, f9, f6, f7, f21, f8);
                shapePath.addArc(f20 - f13, 0.0f, f20 + f13, f25, 270.0f - degrees, degrees);
                shapePath2 = shapePath;
                shapePath2.lineTo(f, 0.0f);
            }
        }
        shapePath2 = shapePath;
        shapePath2.lineTo(f, 0.0f);
    }

    public float getFabCornerRadius() {
        return this.fabCornerSize;
    }

    public float getFabCradleMargin() {
        return this.fabMargin;
    }

    public float getFabCradleRoundedCornerRadius() {
        return this.roundedCornerRadius;
    }

    public float getFabDiameter() {
        return this.fabDiameter;
    }

    public float getHorizontalOffset() {
        return this.horizontalOffset;
    }

    public void setCradleVerticalOffset(float f) {
        if (f >= 0.0f) {
            this.cradleVerticalOffset = f;
        } else {
            jk.m6316("cradleVerticalOffset must be positive.");
        }
    }

    public void setFabCornerSize(float f) {
        this.fabCornerSize = f;
    }

    public void setFabCradleMargin(float f) {
        this.fabMargin = f;
    }

    public void setFabCradleRoundedCornerRadius(float f) {
        this.roundedCornerRadius = f;
    }

    public void setFabDiameter(float f) {
        this.fabDiameter = f;
    }

    public void setHorizontalOffset(float f) {
        this.horizontalOffset = f;
    }
}
