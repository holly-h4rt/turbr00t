package com.google.android.material.shape;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class MarkerEdgeTreatment extends EdgeTreatment {
    private final float radius;

    public MarkerEdgeTreatment(float f) {
        this.radius = f - 0.001f;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public boolean forceIntersection() {
        return true;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float f, float f2, float f3, ShapePath shapePath) {
        double d = this.radius;
        float f4 = (float) ((d * 1.4142135623730951d) / 2.0d);
        float sqrt = (float) Math.sqrt(Math.pow(d, 2.0d) - Math.pow(f4, 2.0d));
        double d2 = this.radius;
        shapePath.reset(f2 - f4, ((float) (-((d2 * 1.4142135623730951d) - d2))) + sqrt);
        double d3 = this.radius;
        shapePath.lineTo(f2, (float) (-((d3 * 1.4142135623730951d) - d3)));
        double d4 = this.radius;
        shapePath.lineTo(f2 + f4, ((float) (-((1.4142135623730951d * d4) - d4))) + sqrt);
    }
}
