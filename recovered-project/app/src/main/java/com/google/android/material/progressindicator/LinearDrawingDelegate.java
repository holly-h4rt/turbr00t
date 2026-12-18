package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.math.MathUtils;
import com.google.android.material.progressindicator.DrawingDelegate;
import i.qk0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class LinearDrawingDelegate extends DrawingDelegate<LinearProgressIndicatorSpec> {
    private float adjustedWavelength;
    private int cachedWavelength;
    private float displayedAmplitude;
    private float displayedCornerRadius;
    private float displayedInnerCornerRadius;
    private float displayedTrackThickness;
    private boolean drawingDeterminateIndicator;
    Pair<DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint, DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint> endPoints;
    private float totalTrackLengthFraction;
    private float trackLength;

    public LinearDrawingDelegate(LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(linearProgressIndicatorSpec);
        this.trackLength = 300.0f;
        this.endPoints = new Pair<>(new DrawingDelegate.PathPoint(), new DrawingDelegate.PathPoint());
    }

    private void calculateDisplayedPath(PathMeasure pathMeasure, Path path, Pair<DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint, DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint> pair, float f, float f2, float f3, float f4) {
        boolean z = this.drawingDeterminateIndicator;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) this.spec;
        int i2 = z ? linearProgressIndicatorSpec.wavelengthDeterminate : linearProgressIndicatorSpec.wavelengthIndeterminate;
        if (pathMeasure == this.activePathMeasure && i2 != this.cachedWavelength) {
            this.cachedWavelength = i2;
            invalidateCachedPaths();
        }
        path.rewind();
        float f5 = (-this.trackLength) / 2.0f;
        boolean hasWavyEffect = ((LinearProgressIndicatorSpec) this.spec).hasWavyEffect(this.drawingDeterminateIndicator);
        if (hasWavyEffect) {
            float f6 = this.trackLength;
            float f7 = this.adjustedWavelength;
            float f8 = f6 / f7;
            float f9 = f4 / f8;
            float f10 = f8 / (f8 + 1.0f);
            f = (f + f9) * f10;
            f2 = (f2 + f9) * f10;
            f5 -= f4 * f7;
        }
        float length = pathMeasure.getLength() * f;
        float length2 = pathMeasure.getLength() * f2;
        pathMeasure.getSegment(length, length2, path, true);
        DrawingDelegate.PathPoint pathPoint = (DrawingDelegate.PathPoint) pair.first;
        pathPoint.reset();
        pathMeasure.getPosTan(length, pathPoint.posVec, pathPoint.tanVec);
        DrawingDelegate.PathPoint pathPoint2 = (DrawingDelegate.PathPoint) pair.second;
        pathPoint2.reset();
        pathMeasure.getPosTan(length2, pathPoint2.posVec, pathPoint2.tanVec);
        this.transform.reset();
        this.transform.setTranslate(f5, 0.0f);
        pathPoint.translate(f5, 0.0f);
        pathPoint2.translate(f5, 0.0f);
        if (hasWavyEffect) {
            float f11 = this.displayedAmplitude * f3;
            this.transform.postScale(1.0f, f11);
            pathPoint.scale(1.0f, f11);
            pathPoint2.scale(1.0f, f11);
        }
        path.transform(this.transform);
    }

    private void drawLine(Canvas canvas, Paint paint, float f, float f2, int i2, int i3, int i4, float f3, float f4, boolean z) {
        float f5;
        float f6;
        Paint paint2;
        Canvas canvas2;
        DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint pathPoint;
        DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint pathPoint2;
        float f7;
        float f8;
        float f9;
        float f10;
        float m8562 = qk0.m8562(f, 0.0f, 1.0f);
        float m85622 = qk0.m8562(f2, 0.0f, 1.0f);
        float lerp = MathUtils.lerp(1.0f - this.totalTrackLengthFraction, 1.0f, m8562);
        float lerp2 = MathUtils.lerp(1.0f - this.totalTrackLengthFraction, 1.0f, m85622);
        int m85623 = (int) ((qk0.m8562(lerp, 0.0f, 0.01f) * i3) / 0.01f);
        float m85624 = 1.0f - qk0.m8562(lerp2, 0.99f, 1.0f);
        float f11 = this.trackLength;
        int i5 = (int) ((lerp * f11) + m85623);
        int i6 = (int) ((lerp2 * f11) - ((int) ((m85624 * i4) / 0.01f)));
        float f12 = this.displayedCornerRadius;
        float f13 = this.displayedInnerCornerRadius;
        if (f12 != f13) {
            float max = Math.max(f12, f13);
            float f14 = this.trackLength;
            float f15 = max / f14;
            float lerp3 = MathUtils.lerp(this.displayedCornerRadius, this.displayedInnerCornerRadius, qk0.m8562(i5 / f14, 0.0f, f15) / f15);
            float f16 = this.displayedCornerRadius;
            float f17 = this.displayedInnerCornerRadius;
            float f18 = this.trackLength;
            f6 = MathUtils.lerp(f16, f17, qk0.m8562((f18 - i6) / f18, 0.0f, f15) / f15);
            f5 = lerp3;
        } else {
            f5 = f12;
            f6 = f5;
        }
        float f19 = (-this.trackLength) / 2.0f;
        boolean z2 = false;
        boolean z3 = ((LinearProgressIndicatorSpec) this.spec).hasWavyEffect(this.drawingDeterminateIndicator) && z && f3 > 0.0f;
        if (i5 <= i6) {
            float f20 = i5 + f5;
            float f21 = i6 - f6;
            float f22 = f5 * 2.0f;
            float f23 = 2.0f * f6;
            paint.setColor(i2);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.displayedTrackThickness);
            ((DrawingDelegate.PathPoint) this.endPoints.first).reset();
            ((DrawingDelegate.PathPoint) this.endPoints.second).reset();
            ((DrawingDelegate.PathPoint) this.endPoints.first).translate(f20 + f19, 0.0f);
            ((DrawingDelegate.PathPoint) this.endPoints.second).translate(f19 + f21, 0.0f);
            if (i5 == 0 && f21 + f6 < f20 + f5) {
                Pair<DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint, DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint> pair = this.endPoints;
                pathPoint = (DrawingDelegate.PathPoint) pair.first;
                float f24 = this.displayedTrackThickness;
                pathPoint2 = (DrawingDelegate.PathPoint) pair.second;
                f7 = f24;
                z2 = true;
                f8 = f5;
                f10 = f22;
                f9 = f23;
            } else {
                if (f20 - f5 <= f21 - f6) {
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeCap(((LinearProgressIndicatorSpec) this.spec).useStrokeCap() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
                    if (z3) {
                        paint2 = paint;
                        PathMeasure pathMeasure = this.activePathMeasure;
                        Path path = this.displayedActivePath;
                        Pair<DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint, DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint> pair2 = this.endPoints;
                        float f25 = this.trackLength;
                        calculateDisplayedPath(pathMeasure, path, pair2, f20 / f25, f21 / f25, f3, f4);
                        canvas2 = canvas;
                        canvas2.drawPath(this.displayedActivePath, paint2);
                    } else {
                        Pair<DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint, DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint> pair3 = this.endPoints;
                        float[] fArr = ((DrawingDelegate.PathPoint) pair3.first).posVec;
                        float f26 = fArr[0];
                        float f27 = fArr[1];
                        float[] fArr2 = ((DrawingDelegate.PathPoint) pair3.second).posVec;
                        canvas.drawLine(f26, f27, fArr2[0], fArr2[1], paint);
                        paint2 = paint;
                        canvas2 = canvas;
                    }
                    if (((LinearProgressIndicatorSpec) this.spec).useStrokeCap()) {
                        return;
                    }
                    if (f20 > 0.0f && f5 > 0.0f) {
                        drawRoundedBlock(canvas2, paint2, (DrawingDelegate.PathPoint) this.endPoints.first, f22, this.displayedTrackThickness, f5);
                    }
                    if (f21 >= this.trackLength || f6 <= 0.0f) {
                        return;
                    }
                    drawRoundedBlock(canvas, paint, (DrawingDelegate.PathPoint) this.endPoints.second, f23, this.displayedTrackThickness, f6);
                    return;
                }
                Pair<DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint, DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint> pair4 = this.endPoints;
                pathPoint = (DrawingDelegate.PathPoint) pair4.second;
                float f28 = this.displayedTrackThickness;
                pathPoint2 = (DrawingDelegate.PathPoint) pair4.first;
                f7 = f28;
                f8 = f6;
                f9 = f22;
                f10 = f23;
                f6 = f5;
            }
            drawRoundedBlock(canvas, paint, pathPoint, f10, f7, f8, pathPoint2, f9, f7, f6, z2);
        }
    }

    private void drawRoundedBlock(Canvas canvas, Paint paint, DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint pathPoint, float f, float f2, float f3) {
        drawRoundedBlock(canvas, paint, pathPoint, f, f2, f3, null, 0.0f, 0.0f, 0.0f, false);
    }

    private void drawRoundedBlock(Canvas canvas, Paint paint, DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint pathPoint, float f, float f2, float f3, DrawingDelegate<LinearProgressIndicatorSpec>.PathPoint pathPoint2, float f4, float f5, float f6, boolean z) {
        float f7;
        float f8;
        float min = Math.min(f2, this.displayedTrackThickness);
        float f9 = (-f) / 2.0f;
        float f10 = (-min) / 2.0f;
        float f11 = f / 2.0f;
        float f12 = min / 2.0f;
        RectF rectF = new RectF(f9, f10, f11, f12);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (pathPoint2 != null) {
            float min2 = Math.min(f5, this.displayedTrackThickness);
            float min3 = Math.min(f4 / 2.0f, (f6 * min2) / this.displayedTrackThickness);
            RectF rectF2 = new RectF();
            float[] fArr = pathPoint2.posVec;
            if (z) {
                float f13 = (fArr[0] - min3) - (pathPoint.posVec[0] - f3);
                if (f13 > 0.0f) {
                    pathPoint2.translate((-f13) / 2.0f, 0.0f);
                    f8 = f4 + f13;
                } else {
                    f8 = f4;
                }
                rectF2.set(0.0f, f10, f11, f12);
            } else {
                float f14 = (fArr[0] + min3) - (pathPoint.posVec[0] + f3);
                if (f14 < 0.0f) {
                    pathPoint2.translate((-f14) / 2.0f, 0.0f);
                    f7 = f4 - f14;
                } else {
                    f7 = f4;
                }
                rectF2.set(f9, f10, 0.0f, f12);
                f8 = f7;
            }
            RectF rectF3 = new RectF((-f8) / 2.0f, (-min2) / 2.0f, f8 / 2.0f, min2 / 2.0f);
            float[] fArr2 = pathPoint2.posVec;
            canvas.translate(fArr2[0], fArr2[1]);
            canvas.rotate(vectorToCanvasRotation(pathPoint2.tanVec));
            Path path = new Path();
            path.addRoundRect(rectF3, min3, min3, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.rotate(-vectorToCanvasRotation(pathPoint2.tanVec));
            float[] fArr3 = pathPoint2.posVec;
            canvas.translate(-fArr3[0], -fArr3[1]);
            float[] fArr4 = pathPoint.posVec;
            canvas.translate(fArr4[0], fArr4[1]);
            canvas.rotate(vectorToCanvasRotation(pathPoint.tanVec));
            canvas.drawRect(rectF2, paint);
        } else {
            float[] fArr5 = pathPoint.posVec;
            canvas.translate(fArr5[0], fArr5[1]);
            canvas.rotate(vectorToCanvasRotation(pathPoint.tanVec));
        }
        canvas.drawRoundRect(rectF, f3, f3, paint);
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a1, code lost:
    
        if (((com.google.android.material.progressindicator.LinearProgressIndicatorSpec) r7.spec).hideAnimationBehavior == 1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a3, code lost:
    
        r8.scale(1.0f, -1.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0096, code lost:
    
        if (((com.google.android.material.progressindicator.LinearProgressIndicatorSpec) r7.spec).showAnimationBehavior != 2) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x008d, code lost:
    
        if (r12 != false) goto L14;
     */
    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void adjustCanvas(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        if (this.trackLength != rect.width()) {
            this.trackLength = rect.width();
            invalidateCachedPaths();
        }
        float preferredHeight = getPreferredHeight();
        canvas.translate((rect.width() / 2.0f) + rect.left, Math.max(0.0f, (rect.height() - preferredHeight) / 2.0f) + (rect.height() / 2.0f) + rect.top);
        if (((LinearProgressIndicatorSpec) this.spec).drawHorizontallyInverse) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f2 = this.trackLength / 2.0f;
        float f3 = preferredHeight / 2.0f;
        canvas.clipRect(-f2, -f3, f2, f3);
        this.displayedTrackThickness = ((LinearProgressIndicatorSpec) this.spec).trackThickness * f;
        this.displayedCornerRadius = Math.min(r0 / 2, r9.getTrackCornerRadiusInPx()) * f;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) this.spec;
        this.displayedAmplitude = linearProgressIndicatorSpec.waveAmplitude * f;
        this.displayedInnerCornerRadius = Math.min(linearProgressIndicatorSpec.trackThickness / 2.0f, linearProgressIndicatorSpec.getTrackInnerCornerRadiusInPx()) * f;
        if (!z) {
        }
        if (z2) {
        }
        if (z || (z2 && ((LinearProgressIndicatorSpec) this.spec).hideAnimationBehavior != 3)) {
            canvas.translate(0.0f, ((1.0f - f) * ((LinearProgressIndicatorSpec) this.spec).trackThickness) / 2.0f);
        }
        if (z2 && ((LinearProgressIndicatorSpec) this.spec).hideAnimationBehavior == 3) {
            this.totalTrackLengthFraction = f;
        } else {
            this.totalTrackLengthFraction = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void drawStopIndicator(Canvas canvas, Paint paint, int i2, int i3) {
        int compositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(i2, i3);
        this.drawingDeterminateIndicator = false;
        int actualTrackStopIndicatorSize = ((LinearProgressIndicatorSpec) this.spec).getActualTrackStopIndicatorSize();
        if (actualTrackStopIndicatorSize <= 0 || compositeARGBWithAlpha == 0) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(compositeARGBWithAlpha);
        Integer num = ((LinearProgressIndicatorSpec) this.spec).trackStopIndicatorPadding;
        float f = actualTrackStopIndicatorSize;
        drawRoundedBlock(canvas, paint, new DrawingDelegate.PathPoint(new float[]{(this.trackLength / 2.0f) - (num != null ? (((LinearProgressIndicatorSpec) this.spec).trackStopIndicatorSize / 2.0f) + num.floatValue() : this.displayedTrackThickness / 2.0f), 0.0f}, new float[]{1.0f, 0.0f}), f, f, (this.displayedCornerRadius * f) / this.displayedTrackThickness);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void fillIndicator(Canvas canvas, Paint paint, DrawingDelegate.ActiveIndicator activeIndicator, int i2) {
        int compositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(activeIndicator.color, i2);
        this.drawingDeterminateIndicator = activeIndicator.isDeterminate;
        float f = activeIndicator.startFraction;
        float f2 = activeIndicator.endFraction;
        int i3 = activeIndicator.gapSize;
        drawLine(canvas, paint, f, f2, compositeARGBWithAlpha, i3, i3, activeIndicator.amplitudeFraction, activeIndicator.phaseFraction, true);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void fillTrack(Canvas canvas, Paint paint, float f, float f2, int i2, int i3, int i4) {
        int compositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(i2, i3);
        this.drawingDeterminateIndicator = false;
        drawLine(canvas, paint, f, f2, compositeARGBWithAlpha, i4, i4, 0.0f, 0.0f, false);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredHeight() {
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) this.spec;
        return (linearProgressIndicatorSpec.waveAmplitude << 1) + linearProgressIndicatorSpec.trackThickness;
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredWidth() {
        return -1;
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void invalidateCachedPaths() {
        this.cachedActivePath.rewind();
        if (((LinearProgressIndicatorSpec) this.spec).hasWavyEffect(this.drawingDeterminateIndicator)) {
            boolean z = this.drawingDeterminateIndicator;
            LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) this.spec;
            int i2 = z ? linearProgressIndicatorSpec.wavelengthDeterminate : linearProgressIndicatorSpec.wavelengthIndeterminate;
            float f = this.trackLength;
            int i3 = (int) (f / i2);
            this.adjustedWavelength = f / i3;
            for (int i4 = 0; i4 <= i3; i4++) {
                int i5 = i4 << 1;
                float f2 = i5 + 1;
                this.cachedActivePath.cubicTo(i5 + 0.48f, 0.0f, f2 - 0.48f, 1.0f, f2, 1.0f);
                float f3 = i5 + 2;
                this.cachedActivePath.cubicTo(f2 + 0.48f, 1.0f, f3 - 0.48f, 0.0f, f3, 0.0f);
            }
            this.transform.reset();
            this.transform.setScale(this.adjustedWavelength / 2.0f, -2.0f);
            this.transform.postTranslate(0.0f, 1.0f);
            this.cachedActivePath.transform(this.transform);
        } else {
            this.cachedActivePath.lineTo(this.trackLength, 0.0f);
        }
        this.activePathMeasure.setPath(this.cachedActivePath, false);
    }
}
