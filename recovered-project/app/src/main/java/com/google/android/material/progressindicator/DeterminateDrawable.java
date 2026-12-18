package com.google.android.material.progressindicator;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;
import com.google.android.material.progressindicator.DrawingDelegate;
import i.h6;
import i.jl0;
import i.n20;
import i.qk0;
import i.s7;
import i.sg2;
import i.td0;
import i.tg2;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class DeterminateDrawable<S extends BaseProgressIndicatorSpec> extends DrawableWithAnimatedVisibilityChange {
    private static final int AMPLITUDE_ANIMATION_DURATION_MS = 500;
    static final float FULL_AMPLITUDE_PROGRESS_MAX = 0.9f;
    static final float FULL_AMPLITUDE_PROGRESS_MIN = 0.1f;
    static final float GAP_RAMP_DOWN_THRESHOLD = 0.01f;
    private static final jl0 INDICATOR_LENGTH_IN_LEVEL = new jl0("indicatorLevel") { // from class: com.google.android.material.progressindicator.DeterminateDrawable.1
        public AnonymousClass1(String str) {
            super(str);
        }

        @Override // i.jl0
        public float getValue(DeterminateDrawable<?> determinateDrawable) {
            return determinateDrawable.getIndicatorFraction() * 10000.0f;
        }

        @Override // i.jl0
        public void setValue(DeterminateDrawable<?> determinateDrawable, float f) {
            determinateDrawable.setIndicatorFraction(f / 10000.0f);
            determinateDrawable.maybeStartAmplitudeAnimator((int) f);
        }
    };
    static final int MAX_DRAWABLE_LEVEL = 10000;
    private static final int PHASE_ANIMATION_DURATION_MS = 1000;
    private static final float SPRING_FORCE_STIFFNESS = 50.0f;
    private final DrawingDelegate.ActiveIndicator activeIndicator;
    private ValueAnimator amplitudeAnimator;
    private TimeInterpolator amplitudeInterpolator;
    private TimeInterpolator amplitudeOffInterpolator;
    private TimeInterpolator amplitudeOnInterpolator;
    private DrawingDelegate<S> drawingDelegate;
    private final ValueAnimator phaseAnimator;
    private boolean skipAnimationOnLevelChange;
    private final sg2 springAnimation;
    private float targetAmplitudeFraction;

    /* compiled from: RBMods */
    /* renamed from: com.google.android.material.progressindicator.DeterminateDrawable$1 */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 extends jl0 {
        public AnonymousClass1(String str) {
            super(str);
        }

        @Override // i.jl0
        public float getValue(DeterminateDrawable<?> determinateDrawable) {
            return determinateDrawable.getIndicatorFraction() * 10000.0f;
        }

        @Override // i.jl0
        public void setValue(DeterminateDrawable<?> determinateDrawable, float f) {
            determinateDrawable.setIndicatorFraction(f / 10000.0f);
            determinateDrawable.maybeStartAmplitudeAnimator((int) f);
        }
    }

    public DeterminateDrawable(Context context, BaseProgressIndicatorSpec baseProgressIndicatorSpec, DrawingDelegate<S> drawingDelegate) {
        super(context, baseProgressIndicatorSpec);
        this.skipAnimationOnLevelChange = false;
        setDrawingDelegate(drawingDelegate);
        DrawingDelegate.ActiveIndicator activeIndicator = new DrawingDelegate.ActiveIndicator();
        this.activeIndicator = activeIndicator;
        activeIndicator.isDeterminate = true;
        sg2 sg2Var = new sg2(this, INDICATOR_LENGTH_IN_LEVEL);
        this.springAnimation = sg2Var;
        tg2 tg2Var = new tg2();
        tg2Var.m9326(1.0f);
        tg2Var.m9325(SPRING_FORCE_STIFFNESS);
        sg2Var.f13475 = tg2Var;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.phaseAnimator = valueAnimator;
        valueAnimator.setDuration(1000L);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(new s7(2, this, baseProgressIndicatorSpec));
        if (baseProgressIndicatorSpec.hasWavyEffect(true) && baseProgressIndicatorSpec.waveSpeed != 0) {
            valueAnimator.start();
        }
        setGrowFraction(1.0f);
    }

    public static DeterminateDrawable<CircularProgressIndicatorSpec> createCircularDrawable(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return createCircularDrawable(context, circularProgressIndicatorSpec, new CircularDrawingDelegate(circularProgressIndicatorSpec));
    }

    public static DeterminateDrawable<CircularProgressIndicatorSpec> createCircularDrawable(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec, CircularDrawingDelegate circularDrawingDelegate) {
        return new DeterminateDrawable<>(context, circularProgressIndicatorSpec, circularDrawingDelegate);
    }

    public static DeterminateDrawable<LinearProgressIndicatorSpec> createLinearDrawable(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return createLinearDrawable(context, linearProgressIndicatorSpec, new LinearDrawingDelegate(linearProgressIndicatorSpec));
    }

    public static DeterminateDrawable<LinearProgressIndicatorSpec> createLinearDrawable(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec, LinearDrawingDelegate linearDrawingDelegate) {
        return new DeterminateDrawable<>(context, linearProgressIndicatorSpec, linearDrawingDelegate);
    }

    private float getAmplitudeFractionFromLevel(int i2) {
        float f = i2;
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.baseSpec;
        return (f < baseProgressIndicatorSpec.waveAmplitudeRampProgressMin * 10000.0f || f > baseProgressIndicatorSpec.waveAmplitudeRampProgressMax * 10000.0f) ? 0.0f : 1.0f;
    }

    public float getIndicatorFraction() {
        return this.activeIndicator.endFraction;
    }

    public /* synthetic */ void lambda$maybeInitializeAmplitudeAnimator$1(ValueAnimator valueAnimator) {
        this.activeIndicator.amplitudeFraction = this.amplitudeInterpolator.getInterpolation(this.amplitudeAnimator.getAnimatedFraction());
    }

    public /* synthetic */ void lambda$new$0(BaseProgressIndicatorSpec baseProgressIndicatorSpec, ValueAnimator valueAnimator) {
        if (baseProgressIndicatorSpec.hasWavyEffect(true) && baseProgressIndicatorSpec.waveSpeed != 0 && isVisible()) {
            invalidateSelf();
        }
    }

    private void maybeInitializeAmplitudeAnimator() {
        if (this.amplitudeAnimator == null) {
            Context context = this.context;
            int i2 = R.attr.motionEasingStandardInterpolator;
            TimeInterpolator timeInterpolator = AnimationUtils.LINEAR_INTERPOLATOR;
            this.amplitudeOnInterpolator = MotionUtils.resolveThemeInterpolator(context, i2, timeInterpolator);
            this.amplitudeOffInterpolator = MotionUtils.resolveThemeInterpolator(this.context, R.attr.motionEasingEmphasizedAccelerateInterpolator, timeInterpolator);
            ValueAnimator valueAnimator = new ValueAnimator();
            this.amplitudeAnimator = valueAnimator;
            valueAnimator.setDuration(500L);
            this.amplitudeAnimator.setFloatValues(0.0f, 1.0f);
            this.amplitudeAnimator.setInterpolator(null);
            this.amplitudeAnimator.addUpdateListener(new n20(this, 1));
        }
    }

    public void maybeStartAmplitudeAnimator(int i2) {
        if (this.baseSpec.hasWavyEffect(true)) {
            maybeInitializeAmplitudeAnimator();
            float amplitudeFractionFromLevel = getAmplitudeFractionFromLevel(i2);
            float f = this.targetAmplitudeFraction;
            ValueAnimator valueAnimator = this.amplitudeAnimator;
            if (amplitudeFractionFromLevel == f) {
                if (valueAnimator.isRunning()) {
                    return;
                }
                setAmplitudeFraction(amplitudeFractionFromLevel);
                return;
            }
            if (valueAnimator.isRunning()) {
                this.amplitudeAnimator.cancel();
            }
            this.targetAmplitudeFraction = amplitudeFractionFromLevel;
            if (amplitudeFractionFromLevel == 1.0f) {
                this.amplitudeInterpolator = this.amplitudeOnInterpolator;
                this.amplitudeAnimator.start();
            } else {
                this.amplitudeInterpolator = this.amplitudeOffInterpolator;
                this.amplitudeAnimator.reverse();
            }
        }
    }

    private void setAmplitudeFraction(float f) {
        this.activeIndicator.amplitudeFraction = f;
        invalidateSelf();
    }

    public void setIndicatorFraction(float f) {
        this.activeIndicator.endFraction = f;
        invalidateSelf();
    }

    private void updateSpringMinVisibleChange() {
        int width = getBounds().width();
        int height = getBounds().height();
        if (width <= 0 || height <= 0) {
            return;
        }
        boolean z = this.drawingDelegate instanceof LinearDrawingDelegate;
        sg2 sg2Var = this.springAnimation;
        if (z) {
            sg2Var.m9476(10000.0f / width);
        } else {
            sg2Var.m9476((float) (10000.0d / (Math.min(height, width) * 3.141592653589793d)));
        }
    }

    /* renamed from: ۦۖۨ */
    public static /* synthetic */ void m3037(DeterminateDrawable determinateDrawable, ValueAnimator valueAnimator) {
        determinateDrawable.lambda$maybeInitializeAmplitudeAnimator$1(valueAnimator);
    }

    /* renamed from: ۦۖ۫ */
    public static /* synthetic */ void m3038(DeterminateDrawable determinateDrawable, BaseProgressIndicatorSpec baseProgressIndicatorSpec, ValueAnimator valueAnimator) {
        determinateDrawable.lambda$new$0(baseProgressIndicatorSpec, valueAnimator);
    }

    public void addSpringAnimationEndListener(td0 td0Var) {
        ArrayList arrayList = this.springAnimation.f14597;
        if (arrayList.contains(td0Var)) {
            return;
        }
        arrayList.add(td0Var);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    public /* bridge */ /* synthetic */ void clearAnimationCallbacks() {
        super.clearAnimationCallbacks();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i2;
        int alpha;
        DrawingDelegate<S> drawingDelegate;
        int i3;
        Paint paint;
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.clipBounds)) {
            canvas.save();
            this.drawingDelegate.validateSpecAndAdjustCanvas(canvas, getBounds(), getGrowFraction(), isShowing(), isHiding());
            this.activeIndicator.phaseFraction = getPhaseFraction();
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setAntiAlias(true);
            DrawingDelegate.ActiveIndicator activeIndicator = this.activeIndicator;
            BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.baseSpec;
            activeIndicator.color = baseProgressIndicatorSpec.indicatorColors[0];
            int i4 = baseProgressIndicatorSpec.indicatorTrackGapSize;
            DrawingDelegate<S> drawingDelegate2 = this.drawingDelegate;
            float f = 0.0f;
            if (i4 > 0) {
                if (!(drawingDelegate2 instanceof LinearDrawingDelegate)) {
                    i4 = (int) ((qk0.m8562(getIndicatorFraction(), 0.0f, GAP_RAMP_DOWN_THRESHOLD) * i4) / GAP_RAMP_DOWN_THRESHOLD);
                }
                DrawingDelegate<S> drawingDelegate3 = this.drawingDelegate;
                Paint paint2 = this.paint;
                f = getIndicatorFraction();
                i2 = this.baseSpec.trackColor;
                alpha = getAlpha();
                paint = paint2;
                drawingDelegate = drawingDelegate3;
                i3 = i4;
            } else {
                Paint paint3 = this.paint;
                i2 = baseProgressIndicatorSpec.trackColor;
                alpha = getAlpha();
                drawingDelegate = drawingDelegate2;
                i3 = 0;
                paint = paint3;
            }
            drawingDelegate.fillTrack(canvas, paint, f, 1.0f, i2, alpha, i3);
            this.drawingDelegate.fillIndicator(canvas, this.paint, this.activeIndicator, getAlpha());
            this.drawingDelegate.drawStopIndicator(canvas, this.paint, this.baseSpec.indicatorColors[0], getAlpha());
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    public DrawingDelegate<S> getDrawingDelegate() {
        return this.drawingDelegate;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.drawingDelegate.getPreferredHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.drawingDelegate.getPreferredWidth();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    public tg2 getSpringForce() {
        return this.springAnimation.f13475;
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    public /* bridge */ /* synthetic */ boolean hideNow() {
        return super.hideNow();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    public /* bridge */ /* synthetic */ boolean isHiding() {
        return super.isHiding();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    public /* bridge */ /* synthetic */ boolean isShowing() {
        return super.isShowing();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.springAnimation.m9158();
        setIndicatorFraction(getLevel() / 10000.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i2) {
        float amplitudeFractionFromLevel = getAmplitudeFractionFromLevel(i2);
        if (this.skipAnimationOnLevelChange) {
            this.springAnimation.m9158();
            setIndicatorFraction(i2 / 10000.0f);
            setAmplitudeFraction(amplitudeFractionFromLevel);
        } else {
            updateSpringMinVisibleChange();
            sg2 sg2Var = this.springAnimation;
            sg2Var.f14600 = getIndicatorFraction() * 10000.0f;
            sg2Var.f14602 = true;
            this.springAnimation.m9157(i2);
        }
        return true;
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    public /* bridge */ /* synthetic */ void registerAnimationCallback(h6 h6Var) {
        super.registerAnimationCallback(h6Var);
    }

    public void removeSpringAnimationEndListener(td0 td0Var) {
        ArrayList arrayList = this.springAnimation.f14597;
        int indexOf = arrayList.indexOf(td0Var);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i2) {
        super.setAlpha(i2);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    public void setDrawingDelegate(DrawingDelegate<S> drawingDelegate) {
        this.drawingDelegate = drawingDelegate;
    }

    public void setEnforcedDrawing(boolean z) {
        ValueAnimator valueAnimator = this.phaseAnimator;
        if (z) {
            if (valueAnimator.isRunning()) {
                return;
            }
            this.phaseAnimator.start();
        } else if (valueAnimator.isRunning()) {
            this.phaseAnimator.cancel();
        }
    }

    public void setLevelByFraction(float f) {
        setLevel((int) (f * 10000.0f));
    }

    public void setSpringForce(tg2 tg2Var) {
        this.springAnimation.f13475 = tg2Var;
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2, boolean z3) {
        return super.setVisible(z, z2, z3);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    public boolean setVisibleInternal(boolean z, boolean z2, boolean z3) {
        boolean visibleInternal = super.setVisibleInternal(z, z2, z3);
        float systemAnimatorDurationScale = this.animatorDurationScaleProvider.getSystemAnimatorDurationScale(this.context.getContentResolver());
        if (systemAnimatorDurationScale == 0.0f) {
            this.skipAnimationOnLevelChange = true;
        } else {
            this.skipAnimationOnLevelChange = false;
            this.springAnimation.f13475.m9325(SPRING_FORCE_STIFFNESS / systemAnimatorDurationScale);
        }
        return visibleInternal;
    }

    public void setWaveAmplitudeRampProgressMax(float f) {
        this.baseSpec.waveAmplitudeRampProgressMax = f;
        invalidateSelf();
    }

    public void setWaveAmplitudeRampProgressMin(float f) {
        this.baseSpec.waveAmplitudeRampProgressMin = f;
        invalidateSelf();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    public /* bridge */ /* synthetic */ boolean unregisterAnimationCallback(h6 h6Var) {
        return super.unregisterAnimationCallback(h6Var);
    }
}
