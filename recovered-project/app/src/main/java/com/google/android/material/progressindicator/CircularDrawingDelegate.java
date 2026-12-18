package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Pair;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.math.MathUtils;
import com.google.android.material.progressindicator.DrawingDelegate;
import i.qk0;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class CircularDrawingDelegate extends DrawingDelegate<CircularProgressIndicatorSpec> {
    private static final float QUARTER_CIRCLE_CONTROL_HANDLE_LENGTH = 0.5522848f;
    private static final float ROUND_CAP_RAMP_DOWN_THRESHHOLD = 0.01f;
    private float adjustedRadius;
    private float adjustedWavelength;
    private final RectF arcBounds;
    private float cachedAmplitude;
    private float cachedRadius;
    private int cachedWavelength;
    private float displayedAmplitude;
    private float displayedCornerRadius;
    private float displayedTrackThickness;
    private boolean drawingDeterminateIndicator;
    private final Pair<DrawingDelegate<CircularProgressIndicatorSpec>.PathPoint, DrawingDelegate<CircularProgressIndicatorSpec>.PathPoint> endPoints;
    private float totalTrackLengthFraction;

    public CircularDrawingDelegate(CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(circularProgressIndicatorSpec);
        this.arcBounds = new RectF();
        this.endPoints = new Pair<>(new DrawingDelegate.PathPoint(), new DrawingDelegate.PathPoint());
    }

    private void appendCubicPerHalfCycle(Path path, DrawingDelegate<CircularProgressIndicatorSpec>.PathPoint pathPoint, DrawingDelegate<CircularProgressIndicatorSpec>.PathPoint pathPoint2) {
        float f = (this.adjustedWavelength / 2.0f) * 0.48f;
        DrawingDelegate.PathPoint pathPoint3 = new DrawingDelegate.PathPoint(this, pathPoint);
        DrawingDelegate.PathPoint pathPoint4 = new DrawingDelegate.PathPoint(this, pathPoint2);
        pathPoint3.moveAlong(f);
        pathPoint4.moveAlong(-f);
        float[] fArr = pathPoint3.posVec;
        float f2 = fArr[0];
        float f3 = fArr[1];
        float[] fArr2 = pathPoint4.posVec;
        float f4 = fArr2[0];
        float f5 = fArr2[1];
        float[] fArr3 = pathPoint2.posVec;
        path.cubicTo(f2, f3, f4, f5, fArr3[0], fArr3[1]);
    }

    private void calculateDisplayedPath(PathMeasure pathMeasure, Path path, Pair<DrawingDelegate<CircularProgressIndicatorSpec>.PathPoint, DrawingDelegate<CircularProgressIndicatorSpec>.PathPoint> pair, float f, float f2, float f3, float f4) {
        float f5 = this.displayedAmplitude * f3;
        boolean z = this.drawingDeterminateIndicator;
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = (CircularProgressIndicatorSpec) this.spec;
        int i2 = z ? circularProgressIndicatorSpec.wavelengthDeterminate : circularProgressIndicatorSpec.wavelengthIndeterminate;
        float f6 = this.adjustedRadius;
        if (f6 != this.cachedRadius || (pathMeasure == this.activePathMeasure && (f5 != this.cachedAmplitude || i2 != this.cachedWavelength))) {
            this.cachedAmplitude = f5;
            this.cachedWavelength = i2;
            this.cachedRadius = f6;
            invalidateCachedPaths();
        }
        path.rewind();
        float f7 = 0.0f;
        float m8562 = qk0.m8562(f2, 0.0f, 1.0f);
        if (((CircularProgressIndicatorSpec) this.spec).hasWavyEffect(this.drawingDeterminateIndicator)) {
            float f8 = f4 / ((float) ((this.adjustedRadius * 6.283185307179586d) / this.adjustedWavelength));
            f += f8;
            f7 = 0.0f - (f8 * 360.0f);
        }
        float f9 = f % 1.0f;
        float length = (pathMeasure.getLength() * f9) / 2.0f;
        float length2 = (pathMeasure.getLength() * (f9 + m8562)) / 2.0f;
        pathMeasure.getSegment(length, length2, path, true);
        DrawingDelegate.PathPoint pathPoint = (DrawingDelegate.PathPoint) pair.first;
        pathPoint.reset();
        pathMeasure.getPosTan(length, pathPoint.posVec, pathPoint.tanVec);
        DrawingDelegate.PathPoint pathPoint2 = (DrawingDelegate.PathPoint) pair.second;
        pathPoint2.reset();
        pathMeasure.getPosTan(length2, pathPoint2.posVec, pathPoint2.tanVec);
        this.transform.reset();
        this.transform.setRotate(f7);
        pathPoint.rotate(f7);
        pathPoint2.rotate(f7);
        path.transform(this.transform);
    }

    private void createWavyPath(PathMeasure pathMeasure, Path path, float f) {
        path.rewind();
        float length = pathMeasure.getLength();
        boolean z = this.drawingDeterminateIndicator;
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = (CircularProgressIndicatorSpec) this.spec;
        int i2 = 1;
        int max = Math.max(3, (int) ((length / (z ? circularProgressIndicatorSpec.wavelengthDeterminate : circularProgressIndicatorSpec.wavelengthIndeterminate)) / 2.0f)) << 1;
        this.adjustedWavelength = length / max;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < max; i3++) {
            DrawingDelegate.PathPoint pathPoint = new DrawingDelegate.PathPoint();
            float f2 = i3;
            pathMeasure.getPosTan(this.adjustedWavelength * f2, pathPoint.posVec, pathPoint.tanVec);
            DrawingDelegate.PathPoint pathPoint2 = new DrawingDelegate.PathPoint();
            float f3 = this.adjustedWavelength;
            pathMeasure.getPosTan((f3 / 2.0f) + (f2 * f3), pathPoint2.posVec, pathPoint2.tanVec);
            arrayList.add(pathPoint);
            pathPoint2.moveAcross(f * 2.0f);
            arrayList.add(pathPoint2);
        }
        arrayList.add((DrawingDelegate.PathPoint) arrayList.get(0));
        DrawingDelegate<CircularProgressIndicatorSpec>.PathPoint pathPoint3 = (DrawingDelegate.PathPoint) arrayList.get(0);
        float[] fArr = pathPoint3.posVec;
        path.moveTo(fArr[0], fArr[1]);
        while (i2 < arrayList.size()) {
            DrawingDelegate<CircularProgressIndicatorSpec>.PathPoint pathPoint4 = (DrawingDelegate.PathPoint) arrayList.get(i2);
            appendCubicPerHalfCycle(path, pathPoint3, pathPoint4);
            i2++;
            pathPoint3 = pathPoint4;
        }
    }

    private void drawArc(Canvas canvas, Paint paint, float f, float f2, int i2, int i3, int i4, float f3, float f4, boolean z) {
        float f5 = f2 >= f ? f2 - f : (f2 + 1.0f) - f;
        float f6 = f % 1.0f;
        if (f6 < 0.0f) {
            f6 += 1.0f;
        }
        if (this.totalTrackLengthFraction < 1.0f) {
            float f7 = f6 + f5;
            if (f7 > 1.0f) {
                drawArc(canvas, paint, f6, 1.0f, i2, i3, 0, f3, f4, z);
                drawArc(canvas, paint, 1.0f, f7, i2, 0, i4, f3, f4, z);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.displayedCornerRadius / this.adjustedRadius);
        float f8 = f5 - 0.99f;
        if (f8 >= 0.0f) {
            float f9 = ((f8 * degrees) / 180.0f) / ROUND_CAP_RAMP_DOWN_THRESHHOLD;
            f5 += f9;
            if (!z) {
                f6 -= f9 / 2.0f;
            }
        }
        float lerp = MathUtils.lerp(1.0f - this.totalTrackLengthFraction, 1.0f, f6);
        float lerp2 = MathUtils.lerp(0.0f, this.totalTrackLengthFraction, f5);
        float degrees2 = (float) Math.toDegrees(i3 / this.adjustedRadius);
        float degrees3 = ((lerp2 * 360.0f) - degrees2) - ((float) Math.toDegrees(i4 / this.adjustedRadius));
        float f10 = (lerp * 360.0f) + degrees2;
        if (degrees3 > 0.0f) {
            boolean z2 = ((CircularProgressIndicatorSpec) this.spec).hasWavyEffect(this.drawingDeterminateIndicator) && z && f3 > 0.0f;
            paint.setAntiAlias(true);
            paint.setColor(i2);
            paint.setStrokeWidth(this.displayedTrackThickness);
            float f11 = this.displayedCornerRadius * 2.0f;
            float f12 = degrees * 2.0f;
            if (degrees3 < f12) {
                float f13 = degrees3 / f12;
                float f14 = (degrees * f13) + f10;
                DrawingDelegate<CircularProgressIndicatorSpec>.PathPoint pathPoint = new DrawingDelegate.PathPoint();
                if (z2) {
                    float length = (this.activePathMeasure.getLength() * (f14 / 360.0f)) / 2.0f;
                    float f15 = this.displayedAmplitude * f3;
                    float f16 = this.adjustedRadius;
                    if (f16 != this.cachedRadius || f15 != this.cachedAmplitude) {
                        this.cachedAmplitude = f15;
                        this.cachedRadius = f16;
                        invalidateCachedPaths();
                    }
                    this.activePathMeasure.getPosTan(length, pathPoint.posVec, pathPoint.tanVec);
                } else {
                    pathPoint.rotate(f14 + 90.0f);
                    pathPoint.moveAcross(-this.adjustedRadius);
                }
                paint.setStyle(Paint.Style.FILL);
                drawRoundedBlock(canvas, paint, pathPoint, f11, this.displayedTrackThickness, f13);
                return;
            }
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(((CircularProgressIndicatorSpec) this.spec).useStrokeCap() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            float f17 = f10 + degrees;
            float f18 = degrees3 - f12;
            ((DrawingDelegate.PathPoint) this.endPoints.first).reset();
            ((DrawingDelegate.PathPoint) this.endPoints.second).reset();
            if (z2) {
                calculateDisplayedPath(this.activePathMeasure, this.displayedActivePath, this.endPoints, f17 / 360.0f, f18 / 360.0f, f3, f4);
                canvas.drawPath(this.displayedActivePath, paint);
            } else {
                ((DrawingDelegate.PathPoint) this.endPoints.first).rotate(f17 + 90.0f);
                ((DrawingDelegate.PathPoint) this.endPoints.first).moveAcross(-this.adjustedRadius);
                ((DrawingDelegate.PathPoint) this.endPoints.second).rotate(f17 + f18 + 90.0f);
                ((DrawingDelegate.PathPoint) this.endPoints.second).moveAcross(-this.adjustedRadius);
                RectF rectF = this.arcBounds;
                float f19 = this.adjustedRadius;
                float f20 = -f19;
                rectF.set(f20, f20, f19, f19);
                canvas.drawArc(this.arcBounds, f17, f18, false, paint);
            }
            if (((CircularProgressIndicatorSpec) this.spec).useStrokeCap() || this.displayedCornerRadius <= 0.0f) {
                return;
            }
            paint.setStyle(Paint.Style.FILL);
            drawRoundedBlock(canvas, paint, (DrawingDelegate.PathPoint) this.endPoints.first, f11, this.displayedTrackThickness);
            drawRoundedBlock(canvas, paint, (DrawingDelegate.PathPoint) this.endPoints.second, f11, this.displayedTrackThickness);
        }
    }

    private void drawRoundedBlock(Canvas canvas, Paint paint, DrawingDelegate<CircularProgressIndicatorSpec>.PathPoint pathPoint, float f, float f2) {
        drawRoundedBlock(canvas, paint, pathPoint, f, f2, 1.0f);
    }

    private void drawRoundedBlock(Canvas canvas, Paint paint, DrawingDelegate<CircularProgressIndicatorSpec>.PathPoint pathPoint, float f, float f2, float f3) {
        float min = Math.min(f2, this.displayedTrackThickness);
        float f4 = f / 2.0f;
        float min2 = Math.min(f4, (this.displayedCornerRadius * min) / this.displayedTrackThickness);
        RectF rectF = new RectF((-f) / 2.0f, (-min) / 2.0f, f4, min / 2.0f);
        canvas.save();
        float[] fArr = pathPoint.posVec;
        canvas.translate(fArr[0], fArr[1]);
        canvas.rotate(vectorToCanvasRotation(pathPoint.tanVec));
        canvas.scale(f3, f3);
        canvas.drawRoundRect(rectF, min2, min2, paint);
        canvas.restore();
    }

    private int getSize() {
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = (CircularProgressIndicatorSpec) this.spec;
        return (circularProgressIndicatorSpec.indicatorInset << 1) + circularProgressIndicatorSpec.indicatorSize;
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void adjustCanvas(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        float f2;
        float width = rect.width() / getPreferredWidth();
        float height = rect.height() / getPreferredHeight();
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = (CircularProgressIndicatorSpec) this.spec;
        float f3 = (circularProgressIndicatorSpec.indicatorSize / 2.0f) + circularProgressIndicatorSpec.indicatorInset;
        canvas.translate((f3 * width) + rect.left, (f3 * height) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(width, height);
        if (((CircularProgressIndicatorSpec) this.spec).indicatorDirection != 0) {
            canvas.scale(1.0f, -1.0f);
            if (Build.VERSION.SDK_INT == 29) {
                canvas.rotate(0.1f);
            }
        }
        float f4 = -f3;
        canvas.clipRect(f4, f4, f3, f3);
        this.displayedTrackThickness = ((CircularProgressIndicatorSpec) this.spec).trackThickness * f;
        this.displayedCornerRadius = Math.min(r9 / 2, r8.getTrackCornerRadiusInPx()) * f;
        CircularProgressIndicatorSpec circularProgressIndicatorSpec2 = (CircularProgressIndicatorSpec) this.spec;
        this.displayedAmplitude = circularProgressIndicatorSpec2.waveAmplitude * f;
        int i2 = circularProgressIndicatorSpec2.indicatorSize;
        int i3 = circularProgressIndicatorSpec2.trackThickness;
        float f5 = (i2 - i3) / 2.0f;
        this.adjustedRadius = f5;
        if (z || z2) {
            float f6 = ((1.0f - f) * i3) / 2.0f;
            if ((z && circularProgressIndicatorSpec2.showAnimationBehavior == 2) || (z2 && circularProgressIndicatorSpec2.hideAnimationBehavior == 1)) {
                f2 = f5 + f6;
            } else if ((z && circularProgressIndicatorSpec2.showAnimationBehavior == 1) || (z2 && circularProgressIndicatorSpec2.hideAnimationBehavior == 2)) {
                f2 = f5 - f6;
            }
            this.adjustedRadius = f2;
        }
        if (z2 && circularProgressIndicatorSpec2.hideAnimationBehavior == 3) {
            this.totalTrackLengthFraction = f;
        } else {
            this.totalTrackLengthFraction = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void drawStopIndicator(Canvas canvas, Paint paint, int i2, int i3) {
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void fillIndicator(Canvas canvas, Paint paint, DrawingDelegate.ActiveIndicator activeIndicator, int i2) {
        int compositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(activeIndicator.color, i2);
        canvas.save();
        canvas.rotate(activeIndicator.rotationDegree);
        this.drawingDeterminateIndicator = activeIndicator.isDeterminate;
        float f = activeIndicator.startFraction;
        float f2 = activeIndicator.endFraction;
        int i3 = activeIndicator.gapSize;
        drawArc(canvas, paint, f, f2, compositeARGBWithAlpha, i3, i3, activeIndicator.amplitudeFraction, activeIndicator.phaseFraction, true);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void fillTrack(Canvas canvas, Paint paint, float f, float f2, int i2, int i3, int i4) {
        int compositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(i2, i3);
        this.drawingDeterminateIndicator = false;
        drawArc(canvas, paint, f, f2, compositeARGBWithAlpha, i4, i4, 0.0f, 0.0f, false);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredHeight() {
        return getSize();
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredWidth() {
        return getSize();
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void invalidateCachedPaths() {
        this.cachedActivePath.rewind();
        this.cachedActivePath.moveTo(1.0f, 0.0f);
        for (int i2 = 0; i2 < 2; i2++) {
            this.cachedActivePath.cubicTo(1.0f, QUARTER_CIRCLE_CONTROL_HANDLE_LENGTH, QUARTER_CIRCLE_CONTROL_HANDLE_LENGTH, 1.0f, 0.0f, 1.0f);
            this.cachedActivePath.cubicTo(-0.5522848f, 1.0f, -1.0f, QUARTER_CIRCLE_CONTROL_HANDLE_LENGTH, -1.0f, 0.0f);
            this.cachedActivePath.cubicTo(-1.0f, -0.5522848f, -0.5522848f, -1.0f, 0.0f, -1.0f);
            this.cachedActivePath.cubicTo(QUARTER_CIRCLE_CONTROL_HANDLE_LENGTH, -1.0f, 1.0f, -0.5522848f, 1.0f, 0.0f);
        }
        this.transform.reset();
        Matrix matrix = this.transform;
        float f = this.adjustedRadius;
        matrix.setScale(f, f);
        this.cachedActivePath.transform(this.transform);
        if (((CircularProgressIndicatorSpec) this.spec).hasWavyEffect(this.drawingDeterminateIndicator)) {
            this.activePathMeasure.setPath(this.cachedActivePath, false);
            createWavyPath(this.activePathMeasure, this.cachedActivePath, this.cachedAmplitude);
        }
        this.activePathMeasure.setPath(this.cachedActivePath, false);
    }
}
