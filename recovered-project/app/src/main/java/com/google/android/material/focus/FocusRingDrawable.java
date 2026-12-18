package com.google.android.material.focus;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.animation.OvershootInterpolator;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearance;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.google.android.material.shape.StateListShapeAppearanceModel;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FocusRingDrawable extends DrawableWrapper {
    private static final int ANIMATION_DURATION = 300;
    private static final boolean DEBUG_COLORS = false;
    private static final Drawable EMPTY_DRAWABLE = new ColorDrawable(0);
    private static final int[] FOCUSED_STATE_SET = {R.attr.state_focused, R.attr.state_window_focused};
    private static final TimeInterpolator INTERPOLATOR = new OvershootInterpolator(4.0f);
    private static final FloatProperty<FocusRingDrawable> PROPERTY_INTERPOLATION = new FloatProperty<FocusRingDrawable>("interpolation") { // from class: com.google.android.material.focus.FocusRingDrawable.1
        @Override // android.util.Property
        public Float get(FocusRingDrawable focusRingDrawable) {
            return Float.valueOf(focusRingDrawable.interpolation);
        }

        @Override // android.util.FloatProperty
        public void setValue(FocusRingDrawable focusRingDrawable, float f) {
            focusRingDrawable.interpolation = f;
            focusRingDrawable.invalidateSelf();
        }
    };
    private ObjectAnimator animator;
    private boolean focused;
    private float interpolation;
    private WeakReference<MaterialShapeDrawable> materialShapeDrawable;
    private final Matrix matrix;
    private boolean mutated;
    private final Paint paint;
    private final ShapeAppearancePathProvider pathProvider;
    private boolean previousStateSetEmpty;
    private float shapeAppearanceCornerSize;
    private final Path shapeAppearancePath;
    private FocusRingState state;
    private final Path tmpPath;
    private final Rect tmpRect;
    private final RectF tmpRectF;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class FocusRingState extends Drawable.ConstantState {
        int mChangingConfigurations;
        private Rect ringCustomBounds;
        private boolean ringEnabled;
        private int ringEnabledAttr;
        private boolean ringEnabledInflated;
        private int ringInnerColor;
        private int ringInnerColorAttr;
        private float ringInnerInset;
        private int ringInnerInsetAttr;
        private float ringInnerStrokeWidth;
        private int ringInnerStrokeWidthAttr;
        private float ringInset;
        private int ringInsetAttr;
        private int ringOuterColor;
        private int ringOuterColorAttr;
        private float ringOuterStrokeWidth;
        private int ringOuterStrokeWidthAttr;
        private float ringRadius;
        private int ringRadiusAttr;
        private ShapeAppearance ringShapeAppearance;
        private int ringShapeAppearanceAttr;
        private int ringShapeAppearanceResId;
        private int[] ringStateSet;
        Drawable.ConstantState wrappedState;

        public FocusRingState(FocusRingState focusRingState) {
            this.mChangingConfigurations = 0;
            this.ringEnabled = false;
            this.ringEnabledAttr = Integer.MIN_VALUE;
            this.ringEnabledInflated = false;
            this.ringOuterColor = Integer.MIN_VALUE;
            this.ringOuterColorAttr = Integer.MIN_VALUE;
            this.ringInnerColor = Integer.MIN_VALUE;
            this.ringInnerColorAttr = Integer.MIN_VALUE;
            this.ringOuterStrokeWidth = Float.NaN;
            this.ringOuterStrokeWidthAttr = Integer.MIN_VALUE;
            this.ringInnerStrokeWidth = Float.NaN;
            this.ringInnerStrokeWidthAttr = Integer.MIN_VALUE;
            this.ringRadius = Float.NaN;
            this.ringRadiusAttr = Integer.MIN_VALUE;
            this.ringInset = Float.NaN;
            this.ringInsetAttr = Integer.MIN_VALUE;
            this.ringInnerInset = Float.NaN;
            this.ringInnerInsetAttr = Integer.MIN_VALUE;
            this.ringShapeAppearance = null;
            this.ringShapeAppearanceResId = Integer.MIN_VALUE;
            this.ringShapeAppearanceAttr = Integer.MIN_VALUE;
            this.ringCustomBounds = null;
            this.ringStateSet = FocusRingDrawable.FOCUSED_STATE_SET;
            if (focusRingState != null) {
                this.wrappedState = focusRingState.wrappedState;
                this.mChangingConfigurations = focusRingState.mChangingConfigurations;
                this.ringEnabled = focusRingState.ringEnabled;
                this.ringEnabledAttr = focusRingState.ringEnabledAttr;
                this.ringEnabledInflated = focusRingState.ringEnabledInflated;
                this.ringOuterColor = focusRingState.ringOuterColor;
                this.ringOuterColorAttr = focusRingState.ringOuterColorAttr;
                this.ringInnerColor = focusRingState.ringInnerColor;
                this.ringInnerColorAttr = focusRingState.ringInnerColorAttr;
                this.ringOuterStrokeWidth = focusRingState.ringOuterStrokeWidth;
                this.ringOuterStrokeWidthAttr = focusRingState.ringOuterStrokeWidthAttr;
                this.ringInnerStrokeWidth = focusRingState.ringInnerStrokeWidth;
                this.ringInnerStrokeWidthAttr = focusRingState.ringInnerStrokeWidthAttr;
                this.ringRadius = focusRingState.ringRadius;
                this.ringRadiusAttr = focusRingState.ringRadiusAttr;
                this.ringInset = focusRingState.ringInset;
                this.ringInsetAttr = focusRingState.ringInsetAttr;
                this.ringInnerInset = focusRingState.ringInnerInset;
                this.ringInnerInsetAttr = focusRingState.ringInnerInsetAttr;
                this.ringShapeAppearanceResId = focusRingState.ringShapeAppearanceResId;
                this.ringShapeAppearanceAttr = focusRingState.ringShapeAppearanceAttr;
                ShapeAppearance shapeAppearance = focusRingState.ringShapeAppearance;
                if (shapeAppearance instanceof ShapeAppearanceModel) {
                    shapeAppearance = ((ShapeAppearanceModel) shapeAppearance).toBuilder().build();
                } else if (shapeAppearance instanceof StateListShapeAppearanceModel) {
                    shapeAppearance = ((StateListShapeAppearanceModel) shapeAppearance).toBuilder().build();
                }
                this.ringShapeAppearance = shapeAppearance;
                if (focusRingState.ringCustomBounds != null) {
                    this.ringCustomBounds = new Rect(focusRingState.ringCustomBounds);
                }
                int[] iArr = focusRingState.ringStateSet;
                this.ringStateSet = Arrays.copyOf(iArr, iArr.length);
            }
        }

        public boolean canConstantState() {
            return this.wrappedState != null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            Drawable.ConstantState constantState = this.wrappedState;
            return this.mChangingConfigurations | (constantState != null ? constantState.getChangingConfigurations() : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new FocusRingDrawable(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new FocusRingDrawable(this, resources);
        }
    }

    public FocusRingDrawable() {
        super(null);
        this.paint = new Paint(1);
        this.tmpRectF = new RectF();
        this.tmpRect = new Rect();
        this.tmpPath = new Path();
        this.shapeAppearancePath = new Path();
        this.matrix = new Matrix();
        this.pathProvider = ShapeAppearancePathProvider.getInstanceOrCreate();
        this.shapeAppearanceCornerSize = -1.0f;
        this.interpolation = 1.0f;
        this.focused = false;
        this.mutated = false;
        this.state = new FocusRingState(null);
    }

    public FocusRingDrawable(Context context, Drawable drawable) {
        super(drawable);
        this.paint = new Paint(1);
        this.tmpRectF = new RectF();
        this.tmpRect = new Rect();
        this.tmpPath = new Path();
        this.shapeAppearancePath = new Path();
        this.matrix = new Matrix();
        this.pathProvider = ShapeAppearancePathProvider.getInstanceOrCreate();
        this.shapeAppearanceCornerSize = -1.0f;
        this.interpolation = 1.0f;
        this.focused = false;
        this.mutated = false;
        FocusRingState focusRingState = new FocusRingState(null);
        this.state = focusRingState;
        if (drawable != null) {
            focusRingState.wrappedState = drawable.getConstantState();
        }
        init(context.getTheme());
    }

    private FocusRingDrawable(FocusRingState focusRingState, Resources resources) {
        super(null);
        this.paint = new Paint(1);
        this.tmpRectF = new RectF();
        this.tmpRect = new Rect();
        this.tmpPath = new Path();
        this.shapeAppearancePath = new Path();
        this.matrix = new Matrix();
        this.pathProvider = ShapeAppearancePathProvider.getInstanceOrCreate();
        this.shapeAppearanceCornerSize = -1.0f;
        this.interpolation = 1.0f;
        this.focused = false;
        this.mutated = false;
        FocusRingState focusRingState2 = new FocusRingState(focusRingState);
        this.state = focusRingState2;
        Drawable.ConstantState constantState = focusRingState2.wrappedState;
        if (constantState != null) {
            setDrawable(resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
        }
        updateLocalState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.graphics.drawable.Drawable] */
    private void calculateBounds(RectF rectF) {
        Rect rect;
        ?? r4;
        if (this.state.ringCustomBounds != null) {
            rect = this.state.ringCustomBounds;
        } else {
            WeakReference<MaterialShapeDrawable> weakReference = this.materialShapeDrawable;
            if (weakReference == null || weakReference.get() == null) {
                boolean z = getDrawable() instanceof RippleDrawable;
                this = this;
                if (z) {
                    RippleDrawable rippleDrawable = (RippleDrawable) getDrawable();
                    rippleDrawable.getHotspotBounds(this.tmpRect);
                    int radius = rippleDrawable.getRadius();
                    if (radius > 0) {
                        this.tmpRect.inset(Math.max(0, (this.tmpRect.width() / 2) - radius), Math.max(0, (this.tmpRect.height() / 2) - radius));
                    }
                    rect = this.tmpRect;
                }
            } else {
                r4 = this.materialShapeDrawable.get();
            }
            rect = r4.getBounds();
        }
        rectF.set(rect);
    }

    private float calculateInnerInset() {
        return ((this.state.ringInnerStrokeWidth / 2.0f) * this.interpolation) + this.state.ringInset + this.state.ringInnerInset;
    }

    private float calculateInnerRadius(float f) {
        return Math.max(0.0f, f - (this.state.ringOuterStrokeWidth / 2.0f));
    }

    private float calculateOuterInset() {
        return ((this.state.ringOuterStrokeWidth / 2.0f) * this.interpolation) + this.state.ringInset;
    }

    private float calculateOuterRadius() {
        int radius;
        if (!Float.isNaN(this.state.ringRadius)) {
            return this.state.ringRadius;
        }
        float f = this.shapeAppearanceCornerSize;
        if (f >= 0.0f) {
            return f;
        }
        WeakReference<MaterialShapeDrawable> weakReference = this.materialShapeDrawable;
        if (weakReference != null && weakReference.get() != null) {
            float calculateRoundRectCornerSize = this.materialShapeDrawable.get().calculateRoundRectCornerSize();
            if (calculateRoundRectCornerSize >= 0.0f) {
                return Math.max(0.0f, calculateRoundRectCornerSize - (this.state.ringOuterStrokeWidth / 2.0f));
            }
        }
        Drawable drawable = getDrawable();
        if (!(drawable instanceof RippleDrawable) || (radius = ((RippleDrawable) drawable).getRadius()) < 0) {
            return 0.0f;
        }
        return radius;
    }

    private void calculateShapeAppearanceRoundRectOrPath() {
        if (this.state.ringShapeAppearance != null) {
            updateShapeAppearanceCornerSizeOrPath(this.state.ringShapeAppearance);
        } else {
            if (updateFocusRingShapeAppearanceFromWrappedDrawable()) {
                return;
            }
            this.shapeAppearanceCornerSize = -1.0f;
            this.shapeAppearancePath.reset();
        }
    }

    private ObjectAnimator createAnimator() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, PROPERTY_INTERPOLATION, 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(INTERPOLATOR);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.focus.FocusRingDrawable.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                FocusRingDrawable.this.interpolation = 1.0f;
                FocusRingDrawable.this.invalidateSelf();
            }
        });
        return ofFloat;
    }

    private void drawPath(Canvas canvas, Path path, float f, float f2, int i2) {
        calculateBounds(this.tmpRectF);
        float f3 = f * 2.0f;
        float width = 1.0f - (f3 / this.tmpRectF.width());
        float height = 1.0f - (f3 / this.tmpRectF.height());
        this.matrix.reset();
        this.matrix.postScale(width, height, this.tmpRectF.centerX(), this.tmpRectF.centerY());
        path.transform(this.matrix, this.tmpPath);
        this.paint.setStrokeWidth(f2 * this.interpolation);
        this.paint.setColor(i2);
        canvas.drawPath(this.tmpPath, this.paint);
    }

    private void drawRoundRect(Canvas canvas, float f, float f2, float f3, int i2) {
        calculateBounds(this.tmpRectF);
        this.tmpRectF.inset(f2, f2);
        this.paint.setStrokeWidth(f3 * this.interpolation);
        this.paint.setColor(i2);
        canvas.drawRoundRect(this.tmpRectF, f, f, this.paint);
    }

    public static FocusRingDrawable find(Drawable drawable) {
        if (drawable instanceof FocusRingDrawable) {
            return (FocusRingDrawable) drawable;
        }
        if (drawable instanceof DrawableWrapper) {
            Drawable drawable2 = ((DrawableWrapper) drawable).getDrawable();
            if (drawable2 instanceof FocusRingDrawable) {
                return (FocusRingDrawable) drawable2;
            }
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            for (int i2 = 0; i2 < layerDrawable.getNumberOfLayers(); i2++) {
                Drawable drawable3 = layerDrawable.getDrawable(i2);
                if (drawable3 instanceof FocusRingDrawable) {
                    return (FocusRingDrawable) drawable3;
                }
            }
        }
        return null;
    }

    public static FocusRingDrawable findAndMutate(Drawable drawable) {
        if (drawable == null || find(drawable) == null) {
            return null;
        }
        drawable.mutate();
        return find(drawable);
    }

    private float[] getCornerRadiiOrNull(GradientDrawable gradientDrawable) {
        try {
            return gradientDrawable.getCornerRadii();
        } catch (NullPointerException unused) {
            return null;
        }
    }

    private float getCornerRadius(GradientDrawable gradientDrawable) {
        try {
            return gradientDrawable.getCornerRadius();
        } catch (NullPointerException unused) {
            return -1.0f;
        }
    }

    private Path getNonEmptyPath() {
        if (!this.shapeAppearancePath.isEmpty()) {
            return this.shapeAppearancePath;
        }
        WeakReference<MaterialShapeDrawable> weakReference = this.materialShapeDrawable;
        if (weakReference != null && weakReference.get() != null) {
            Path path = this.materialShapeDrawable.get().getPath();
            if (!path.isEmpty()) {
                return path;
            }
        }
        return null;
    }

    private int getResIdIfReference(TypedArray typedArray, int i2) {
        if (typedArray.getType(i2) == 1) {
            return typedArray.getResourceId(i2, Integer.MIN_VALUE);
        }
        return Integer.MIN_VALUE;
    }

    private int getValueDataIfAttr(TypedArray typedArray, int i2) {
        if (typedArray.getType(i2) == 2) {
            TypedValue typedValue = new TypedValue();
            if (typedArray.getValue(i2, typedValue)) {
                return typedValue.data;
            }
        }
        return Integer.MIN_VALUE;
    }

    private void inflateChildDrawable(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        FocusRingState focusRingState;
        Drawable.ConstantState constantState;
        int depth = xmlPullParser.getDepth();
        Drawable drawable = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= depth)) {
                break;
            } else if (next == 2) {
                drawable = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            }
        }
        if (drawable != null) {
            setDrawable(drawable);
            focusRingState = this.state;
            constantState = drawable.getConstantState();
        } else {
            Drawable drawable2 = EMPTY_DRAWABLE;
            setDrawable(drawable2);
            focusRingState = this.state;
            constantState = drawable2.getConstantState();
        }
        focusRingState.wrappedState = constantState;
    }

    private void init(Resources.Theme theme) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(com.google.android.material.R.styleable.FocusRingDrawable);
        updateStateFromTypedArrayWithThemeAttrsAndDefaults(obtainStyledAttributes, theme);
        obtainStyledAttributes.recycle();
        updateLocalState();
    }

    public static FocusRingDrawable layer(Context context, LayerDrawable layerDrawable) {
        return layer(context, layerDrawable, null);
    }

    public static FocusRingDrawable layer(Context context, LayerDrawable layerDrawable, MaterialShapeDrawable materialShapeDrawable) {
        if (!shouldUseFocusRing(context)) {
            return null;
        }
        FocusRingDrawable focusRingDrawable = new FocusRingDrawable(context, EMPTY_DRAWABLE);
        if (materialShapeDrawable != null) {
            focusRingDrawable.setFocusRingMaterialShapeDrawable(materialShapeDrawable);
        }
        layerDrawable.addLayer(focusRingDrawable);
        focusRingDrawable.setCallback(layerDrawable);
        return focusRingDrawable;
    }

    private void maybeAnimate(boolean z) {
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.animator = null;
        }
        if (!z) {
            this.interpolation = 1.0f;
            return;
        }
        ObjectAnimator createAnimator = createAnimator();
        this.animator = createAnimator;
        createAnimator.start();
    }

    private int maybeResolveColor(int i2, Resources.Theme theme, int i3, TypedArray typedArray, int i4, int i5) {
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (i3 != Integer.MIN_VALUE) {
            TypedValue typedValue = new TypedValue();
            if (theme.resolveAttribute(i3, typedValue, true)) {
                return typedValue.data;
            }
        }
        return typedArray.getColor(i4, i5);
    }

    private float maybeResolveDimension(float f, Resources.Theme theme, int i2, TypedArray typedArray, int i3, int i4) {
        if (!Float.isNaN(f)) {
            return f;
        }
        Resources resources = theme.getResources();
        if (i2 != Float.MIN_VALUE) {
            TypedValue typedValue = new TypedValue();
            if (theme.resolveAttribute(i2, typedValue, true)) {
                return typedValue.getDimension(resources.getDisplayMetrics());
            }
        }
        float dimension = typedArray.getDimension(i3, Float.NaN);
        if (!Float.isNaN(dimension)) {
            return dimension;
        }
        if (i4 != 0) {
            return resources.getDimension(i4);
        }
        return Float.NaN;
    }

    private static boolean shouldUseFocusRing(Context context) {
        return MaterialAttributes.resolveBoolean(context.getTheme(), com.google.android.material.R.attr.focusRingsEnabled, false);
    }

    private ShapeAppearance toShapeAppearance(Drawable drawable) {
        if (drawable instanceof ShapeDrawable) {
            return toShapeAppearance((ShapeDrawable) drawable);
        }
        if (drawable instanceof GradientDrawable) {
            return toShapeAppearance((GradientDrawable) drawable);
        }
        return null;
    }

    private ShapeAppearance toShapeAppearance(GradientDrawable gradientDrawable) {
        ShapeAppearanceModel.Builder allCornerSizes;
        float[] cornerRadiiOrNull = getCornerRadiiOrNull(gradientDrawable);
        if (cornerRadiiOrNull != null) {
            allCornerSizes = ShapeAppearanceModel.builder().setTopLeftCornerSize(Math.min(cornerRadiiOrNull[0], cornerRadiiOrNull[1])).setTopRightCornerSize(Math.min(cornerRadiiOrNull[2], cornerRadiiOrNull[3])).setBottomRightCornerSize(Math.min(cornerRadiiOrNull[4], cornerRadiiOrNull[5])).setBottomLeftCornerSize(Math.min(cornerRadiiOrNull[6], cornerRadiiOrNull[7]));
        } else {
            float cornerRadius = getCornerRadius(gradientDrawable);
            if (cornerRadius <= 0.0f) {
                return null;
            }
            allCornerSizes = ShapeAppearanceModel.builder().setAllCornerSizes(cornerRadius);
        }
        return allCornerSizes.build();
    }

    private ShapeAppearance toShapeAppearance(ShapeDrawable shapeDrawable) {
        Outline outline = new Outline();
        shapeDrawable.getOutline(outline);
        if (outline.getRadius() > 0.0f) {
            return ShapeAppearanceModel.builder().setAllCornerSizes(outline.getRadius()).build();
        }
        return null;
    }

    private void updateLocalState() {
        this.paint.setStyle(Paint.Style.STROKE);
        if (Float.isNaN(this.state.ringOuterStrokeWidth)) {
            return;
        }
        this.paint.setStrokeWidth(this.state.ringOuterStrokeWidth);
    }

    private void updateShapeAppearanceCornerSizeOrPath(ShapeAppearance shapeAppearance) {
        calculateBounds(this.tmpRectF);
        ShapeAppearanceModel shapeForState = shapeAppearance.getShapeForState(FOCUSED_STATE_SET);
        if (!shapeForState.isRoundRect(this.tmpRectF)) {
            this.pathProvider.calculatePath(shapeForState, null, 1.0f, this.tmpRectF, null, this.shapeAppearancePath);
            this.shapeAppearanceCornerSize = -1.0f;
        } else {
            float calculateOuterInset = calculateOuterInset();
            this.tmpRectF.inset(calculateOuterInset, calculateOuterInset);
            this.shapeAppearanceCornerSize = shapeForState.getTopLeftCornerSize().getCornerSize(this.tmpRectF);
            this.shapeAppearancePath.reset();
        }
    }

    private void updateStateFromTypedArrayWithThemeAttrsAndDefaults(TypedArray typedArray, Resources.Theme theme) {
        int i2;
        TypedValue resolve;
        if (this.state.ringEnabledAttr != Integer.MIN_VALUE && (resolve = MaterialAttributes.resolve(theme, this.state.ringEnabledAttr)) != null) {
            this.state.ringEnabled = resolve.data != 0;
            this.state.ringEnabledInflated = true;
        }
        if (!this.state.ringEnabledInflated) {
            FocusRingState focusRingState = this.state;
            focusRingState.ringEnabled = MaterialAttributes.resolveBoolean(theme, com.google.android.material.R.attr.focusRingsEnabled, focusRingState.ringEnabled);
        }
        if (this.state.ringEnabled) {
            FocusRingState focusRingState2 = this.state;
            focusRingState2.ringOuterColor = maybeResolveColor(focusRingState2.ringOuterColor, theme, this.state.ringOuterColorAttr, typedArray, com.google.android.material.R.styleable.FocusRingDrawable_focusRingsOuterStrokeColor, -16777216);
            FocusRingState focusRingState3 = this.state;
            focusRingState3.ringInnerColor = maybeResolveColor(focusRingState3.ringInnerColor, theme, this.state.ringInnerColorAttr, typedArray, com.google.android.material.R.styleable.FocusRingDrawable_focusRingsInnerStrokeColor, -1);
            FocusRingState focusRingState4 = this.state;
            focusRingState4.ringOuterStrokeWidth = maybeResolveDimension(focusRingState4.ringOuterStrokeWidth, theme, this.state.ringOuterStrokeWidthAttr, typedArray, com.google.android.material.R.styleable.FocusRingDrawable_focusRingsOuterStrokeWidth, com.google.android.material.R.dimen.mtrl_focus_ring_outer_stroke_width);
            FocusRingState focusRingState5 = this.state;
            focusRingState5.ringInnerStrokeWidth = maybeResolveDimension(focusRingState5.ringInnerStrokeWidth, theme, this.state.ringInnerStrokeWidthAttr, typedArray, com.google.android.material.R.styleable.FocusRingDrawable_focusRingsInnerStrokeWidth, com.google.android.material.R.dimen.mtrl_focus_ring_inner_stroke_width);
            FocusRingState focusRingState6 = this.state;
            focusRingState6.ringRadius = maybeResolveDimension(focusRingState6.ringRadius, theme, this.state.ringRadiusAttr, typedArray, com.google.android.material.R.styleable.FocusRingDrawable_focusRingsRadius, 0);
            FocusRingState focusRingState7 = this.state;
            focusRingState7.ringInset = maybeResolveDimension(focusRingState7.ringInset, theme, this.state.ringInsetAttr, typedArray, com.google.android.material.R.styleable.FocusRingDrawable_focusRingsInset, 0);
            if (Float.isNaN(this.state.ringInset)) {
                this.state.ringInset = 0.0f;
            }
            FocusRingState focusRingState8 = this.state;
            focusRingState8.ringInnerInset = maybeResolveDimension(focusRingState8.ringInnerInset, theme, this.state.ringInnerInsetAttr, typedArray, com.google.android.material.R.styleable.FocusRingDrawable_focusRingsInnerStrokeInset, com.google.android.material.R.dimen.mtrl_focus_ring_inner_stroke_inset);
            int i3 = this.state.ringShapeAppearanceResId;
            FocusRingState focusRingState9 = this.state;
            if (i3 != Integer.MIN_VALUE) {
                i2 = focusRingState9.ringShapeAppearanceResId;
            } else {
                TypedValue resolve2 = MaterialAttributes.resolve(theme, focusRingState9.ringShapeAppearanceAttr != Integer.MIN_VALUE ? this.state.ringShapeAppearanceAttr : com.google.android.material.R.attr.focusRingsShapeAppearance);
                if (resolve2 == null) {
                    return;
                }
                focusRingState9 = this.state;
                i2 = resolve2.resourceId;
            }
            focusRingState9.ringShapeAppearance = ShapeAppearanceModel.builder(theme, i2).build();
        }
    }

    private void updateStateFromTypedArrayWithoutThemeAttrsOrDefaults(TypedArray typedArray) {
        FocusRingState focusRingState = this.state;
        int i2 = com.google.android.material.R.styleable.FocusRingDrawable_focusRingsEnabled;
        focusRingState.ringEnabledAttr = getValueDataIfAttr(typedArray, i2);
        if (this.state.ringEnabledAttr == Integer.MIN_VALUE && typedArray.hasValue(i2)) {
            FocusRingState focusRingState2 = this.state;
            focusRingState2.ringEnabled = typedArray.getBoolean(i2, focusRingState2.ringEnabled);
            this.state.ringEnabledInflated = true;
        }
        FocusRingState focusRingState3 = this.state;
        int i3 = com.google.android.material.R.styleable.FocusRingDrawable_focusRingsOuterStrokeColor;
        focusRingState3.ringOuterColorAttr = getValueDataIfAttr(typedArray, i3);
        if (this.state.ringOuterColorAttr == Integer.MIN_VALUE) {
            this.state.ringOuterColor = typedArray.getColor(i3, Integer.MIN_VALUE);
        }
        FocusRingState focusRingState4 = this.state;
        int i4 = com.google.android.material.R.styleable.FocusRingDrawable_focusRingsInnerStrokeColor;
        focusRingState4.ringInnerColorAttr = getValueDataIfAttr(typedArray, i4);
        if (this.state.ringInnerColorAttr == Integer.MIN_VALUE) {
            this.state.ringInnerColor = typedArray.getColor(i4, Integer.MIN_VALUE);
        }
        FocusRingState focusRingState5 = this.state;
        int i5 = com.google.android.material.R.styleable.FocusRingDrawable_focusRingsOuterStrokeWidth;
        focusRingState5.ringOuterStrokeWidthAttr = getValueDataIfAttr(typedArray, i5);
        if (this.state.ringOuterStrokeWidthAttr == Integer.MIN_VALUE) {
            this.state.ringOuterStrokeWidth = typedArray.getDimension(i5, Float.NaN);
        }
        FocusRingState focusRingState6 = this.state;
        int i6 = com.google.android.material.R.styleable.FocusRingDrawable_focusRingsInnerStrokeWidth;
        focusRingState6.ringInnerStrokeWidthAttr = getValueDataIfAttr(typedArray, i6);
        if (this.state.ringInnerStrokeWidthAttr == Integer.MIN_VALUE) {
            this.state.ringInnerStrokeWidth = typedArray.getDimension(i6, Float.NaN);
        }
        this.state.ringInnerStrokeWidthAttr = getValueDataIfAttr(typedArray, i6);
        if (this.state.ringInnerStrokeWidthAttr == Integer.MIN_VALUE) {
            this.state.ringInnerStrokeWidth = typedArray.getDimension(i6, Float.NaN);
        }
        FocusRingState focusRingState7 = this.state;
        int i7 = com.google.android.material.R.styleable.FocusRingDrawable_focusRingsRadius;
        focusRingState7.ringRadiusAttr = getValueDataIfAttr(typedArray, i7);
        if (this.state.ringRadiusAttr == Integer.MIN_VALUE) {
            this.state.ringRadius = typedArray.getDimension(i7, Float.NaN);
        }
        FocusRingState focusRingState8 = this.state;
        int i8 = com.google.android.material.R.styleable.FocusRingDrawable_focusRingsInset;
        focusRingState8.ringInsetAttr = getValueDataIfAttr(typedArray, i8);
        if (this.state.ringInsetAttr == Integer.MIN_VALUE) {
            this.state.ringInset = typedArray.getDimension(i8, Float.NaN);
        }
        FocusRingState focusRingState9 = this.state;
        int i9 = com.google.android.material.R.styleable.FocusRingDrawable_focusRingsInnerStrokeInset;
        focusRingState9.ringInnerInsetAttr = getValueDataIfAttr(typedArray, i9);
        if (this.state.ringInnerInsetAttr == Integer.MIN_VALUE) {
            this.state.ringInnerInset = typedArray.getDimension(i9, Float.NaN);
        }
        FocusRingState focusRingState10 = this.state;
        int i10 = com.google.android.material.R.styleable.FocusRingDrawable_focusRingsShapeAppearance;
        focusRingState10.ringShapeAppearanceAttr = getValueDataIfAttr(typedArray, i10);
        this.state.ringShapeAppearanceResId = getResIdIfReference(typedArray, i10);
    }

    public static Drawable wrap(Context context, Drawable drawable) {
        return shouldUseFocusRing(context) ? new FocusRingDrawable(context, drawable) : drawable;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        init(theme);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return true;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.state.ringEnabled && this.focused) {
            float calculateOuterInset = calculateOuterInset();
            float calculateInnerInset = calculateInnerInset();
            Path nonEmptyPath = getNonEmptyPath();
            if (nonEmptyPath != null) {
                drawPath(canvas, nonEmptyPath, calculateInnerInset, this.state.ringInnerStrokeWidth, this.state.ringInnerColor);
                drawPath(canvas, nonEmptyPath, calculateOuterInset, this.state.ringOuterStrokeWidth, this.state.ringOuterColor);
            } else {
                float calculateOuterRadius = calculateOuterRadius();
                drawRoundRect(canvas, calculateInnerRadius(calculateOuterRadius), calculateInnerInset, this.state.ringInnerStrokeWidth, this.state.ringInnerColor);
                drawRoundRect(canvas, calculateOuterRadius, calculateOuterInset, this.state.ringOuterStrokeWidth, this.state.ringOuterColor);
            }
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (!this.state.canConstantState()) {
            return null;
        }
        this.state.mChangingConfigurations = getChangingConfigurations();
        return this.state;
    }

    public Rect getFocusRingBounds() {
        return this.state.ringCustomBounds;
    }

    public float getFocusRingInnerInset() {
        return this.state.ringInnerInset;
    }

    public int getFocusRingInnerStrokeColor() {
        return this.state.ringInnerColor;
    }

    public float getFocusRingInnerStrokeWidth() {
        return this.state.ringInnerStrokeWidth;
    }

    public float getFocusRingInset() {
        return this.state.ringInset;
    }

    public MaterialShapeDrawable getFocusRingMaterialShapeDrawable() {
        WeakReference<MaterialShapeDrawable> weakReference = this.materialShapeDrawable;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int getFocusRingOuterStrokeColor() {
        return this.state.ringOuterColor;
    }

    public float getFocusRingOuterStrokeWidth() {
        return this.state.ringOuterStrokeWidth;
    }

    public float getFocusRingRadius() {
        return this.state.ringRadius;
    }

    public ShapeAppearance getFocusRingShapeAppearance() {
        return this.state.ringShapeAppearance;
    }

    public int[] getFocusRingStateSet() {
        return this.state.ringStateSet;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean hasFocusStateSpecified() {
        try {
            if (!super.hasFocusStateSpecified()) {
                if (!this.state.ringEnabled) {
                    return false;
                }
            }
            return true;
        } catch (NoSuchMethodError unused) {
            return this.state.ringEnabled;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        int[] iArr = com.google.android.material.R.styleable.FocusRingDrawable;
        TypedArray obtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, iArr, 0, 0) : resources.obtainAttributes(attributeSet, iArr);
        updateStateFromTypedArrayWithoutThemeAttrsOrDefaults(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        inflateChildDrawable(resources, xmlPullParser, attributeSet, theme);
    }

    public boolean isFocusRingEnabled() {
        return this.state.ringEnabled;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Drawable drawable = getDrawable();
        return drawable != null && drawable.isProjected();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return super.isStateful() || this.state.ringEnabled;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.animator = null;
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.mutated && super.mutate() == this) {
            this.state = new FocusRingState(this.state);
            Drawable drawable = getDrawable();
            if (drawable != null) {
                this.state.wrappedState = drawable.getConstantState();
            }
            this.mutated = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.state.ringEnabled) {
            calculateShapeAppearanceRoundRectOrPath();
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        if (!this.state.ringEnabled) {
            this.focused = false;
            return super.onStateChange(iArr);
        }
        boolean stateSetMatches = StateSet.stateSetMatches(this.state.ringStateSet, iArr);
        boolean z = this.focused != stateSetMatches;
        this.focused = stateSetMatches;
        if (z && iArr.length > 0 && !this.previousStateSetEmpty) {
            maybeAnimate(stateSetMatches);
        }
        this.previousStateSetEmpty = iArr.length == 0;
        return super.onStateChange(iArr) || z;
    }

    public void setFocusRingBounds(int i2, int i3, int i4, int i5) {
        if (this.state.ringCustomBounds == null) {
            this.state.ringCustomBounds = new Rect();
        }
        this.state.ringCustomBounds.set(i2, i3, i4, i5);
    }

    public void setFocusRingBounds(Rect rect) {
        this.state.ringCustomBounds = rect;
    }

    public void setFocusRingEnabled(boolean z) {
        this.state.ringEnabled = z;
    }

    public void setFocusRingInnerInset(float f) {
        this.state.ringInnerInset = f;
    }

    public void setFocusRingInnerStrokeColor(int i2) {
        this.state.ringInnerColor = i2;
    }

    public void setFocusRingInnerStrokeWidth(float f) {
        this.state.ringInnerStrokeWidth = f;
    }

    public void setFocusRingInset(float f) {
        this.state.ringInset = f;
    }

    public void setFocusRingMaterialShapeDrawable(MaterialShapeDrawable materialShapeDrawable) {
        this.materialShapeDrawable = new WeakReference<>(materialShapeDrawable);
    }

    public void setFocusRingOuterStrokeColor(int i2) {
        this.state.ringOuterColor = i2;
    }

    public void setFocusRingOuterStrokeWidth(float f) {
        this.state.ringOuterStrokeWidth = f;
    }

    public void setFocusRingRadius(float f) {
        this.state.ringRadius = f;
    }

    public void setFocusRingShapeAppearance(ShapeAppearance shapeAppearance) {
        this.state.ringShapeAppearance = shapeAppearance;
    }

    public void setFocusRingStateSet(int[] iArr) {
        this.state.ringStateSet = iArr;
    }

    public boolean updateFocusRingShapeAppearanceFromWrappedDrawable() {
        ShapeAppearance shapeAppearance = toShapeAppearance(getDrawable());
        if (shapeAppearance == null) {
            return false;
        }
        updateShapeAppearanceCornerSizeOrPath(shapeAppearance);
        return true;
    }
}
