package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import androidx.core.content.ContextCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.slider.BaseOnChangeListener;
import com.google.android.material.slider.BaseOnSliderTouchListener;
import com.google.android.material.slider.BaseSlider;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.google.android.material.tooltip.TooltipDrawable;
import i.a1;
import i.ao1;
import i.b1;
import i.e63;
import i.f1;
import i.f30;
import i.f63;
import i.i63;
import i.jk;
import i.qe3;
import i.qk0;
import i.u53;
import i.vk0;
import i.vs1;
import i.wh0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.math.BigDecimal;
import java.math.MathContext;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public abstract class BaseSlider<S extends BaseSlider<S, L, T>, L extends BaseOnChangeListener<S>, T extends BaseOnSliderTouchListener<S>> extends View {
    private static final int DEFAULT_LABEL_ANIMATION_ENTER_DURATION = 83;
    private static final int DEFAULT_LABEL_ANIMATION_EXIT_DURATION = 117;
    private static final String EXCEPTION_ILLEGAL_CONTINUOUS_MODE_TICK_COUNT = "The continuousModeTickCount(%s) must be greater than or equal to 0";
    private static final String EXCEPTION_ILLEGAL_DISCRETE_VALUE = "Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)";
    private static final String EXCEPTION_ILLEGAL_MIN_SEPARATION = "minSeparation(%s) must be greater or equal to 0";
    private static final String EXCEPTION_ILLEGAL_MIN_SEPARATION_STEP_SIZE = "minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)";
    private static final String EXCEPTION_ILLEGAL_MIN_SEPARATION_STEP_SIZE_UNIT = "minSeparation(%s) cannot be set as a dimension when using stepSize(%s)";
    private static final String EXCEPTION_ILLEGAL_STEP_SIZE = "The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range";
    private static final String EXCEPTION_ILLEGAL_VALUE = "Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)";
    private static final String EXCEPTION_ILLEGAL_VALUE_FROM = "valueFrom(%s) must be smaller than valueTo(%s)";
    private static final int HALO_ALPHA = 63;
    private static final float LEFT_LABEL_PIVOT_X = 1.2f;
    private static final float LEFT_LABEL_PIVOT_Y = 0.5f;
    private static final int MAX_TIMEOUT_TOOLTIP_WITH_ACCESSIBILITY = 120000;
    private static final int MIN_TIMEOUT_TOOLTIP_WITH_ACCESSIBILITY = 10000;
    private static final float RIGHT_LABEL_PIVOT_X = -0.2f;
    private static final float RIGHT_LABEL_PIVOT_Y = 0.5f;
    private static final String TAG = "BaseSlider";
    private static final double THRESHOLD = 1.0E-4d;
    private static final float THUMB_WIDTH_PRESSED_RATIO = 0.5f;
    private static final int TIMEOUT_SEND_ACCESSIBILITY_EVENT = 200;
    private static final float TOP_LABEL_PIVOT_X = 0.5f;
    private static final float TOP_LABEL_PIVOT_Y = 1.2f;
    private static final float TOUCH_SLOP_RATIO = 0.8f;
    private static final int TRACK_CORNER_SIZE_UNSET = -1;
    static final int UNIT_PX = 0;
    static final int UNIT_VALUE = 1;
    private static final String WARNING_FLOATING_POINT_ERROR = "Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.";
    private static final String WARNING_PARSE_ERROR = "Error parsing value(%s), valueFrom(%s), and valueTo(%s) into a float.";
    private BaseSlider<S, L, T>.AccessibilityEventSender accessibilityEventSender;
    private final AccessibilityHelper accessibilityHelper;
    private final AccessibilityManager accessibilityManager;
    private int accessibilityMinTouchTargetSize;
    private int activeThumbIdx;
    private final Paint activeTicksPaint;
    private final Paint activeTrackPaint;
    private final RectF activeTrackRect;
    private boolean centered;
    private final List<L> changeListeners;
    private int continuousModeTickCount;
    private final RectF cornerRect;
    private Drawable customThumbDrawable;
    private List<Drawable> customThumbDrawablesForValues;
    private final List<MaterialShapeDrawable> defaultThumbDrawables;
    private int defaultThumbHeight;
    private int defaultThumbRadius;
    private int defaultThumbTrackGapSize;
    private int defaultThumbWidth;
    private int defaultTickActiveRadius;
    private int defaultTickInactiveRadius;
    private int defaultTrackThickness;
    private boolean dirtyConfig;
    List<Rect> exclusionRects;
    private int focusedThumbIdx;
    private boolean forceDrawCompatHalo;
    private LabelFormatter formatter;
    private ColorStateList haloColor;
    private final Paint haloPaint;
    private int haloRadius;
    private final Rect iconRect;
    private final RectF iconRectF;
    private final Paint inactiveTicksPaint;
    private final RectF inactiveTrackLeftRect;
    private final Paint inactiveTrackPaint;
    private final RectF inactiveTrackRightRect;
    private boolean isLongPress;
    private int labelBehavior;
    private int labelPadding;
    private final Rect labelRect;
    private int labelStyle;
    private final List<TooltipDrawable> labels;
    private boolean labelsAreAnimatedIn;
    private ValueAnimator labelsInAnimator;
    private ValueAnimator labelsOutAnimator;
    private MotionEvent lastEvent;
    private int minTickSpacing;
    private int minTouchTargetSize;
    private int minTrackSidePadding;
    private int minWidgetThickness;
    private final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
    private final ViewTreeObserver.OnScrollChangedListener onScrollChangedListener;
    private List<Float> previousDownTouchEventValues;
    private final Runnable resetActiveThumbIndex;
    private final Matrix rotationMatrix;
    private final int scaledTouchSlop;
    private int separationUnit;
    private float stepSize;
    private final Paint stopIndicatorPaint;
    private boolean thisAndAncestorsVisible;
    private float thumbElevation;
    private int thumbHeight;
    private final int thumbHeightDecreaseFocusRing;
    private boolean thumbIsPressed;
    private final Paint thumbPaint;
    private ColorStateList thumbStrokeColor;
    private float thumbStrokeWidth;
    private ColorStateList thumbTintList;
    private int thumbTrackGapSize;
    private int thumbWidth;
    private int tickActiveRadius;
    private ColorStateList tickColorActive;
    private ColorStateList tickColorInactive;
    private int tickInactiveRadius;
    private int tickVisibilityMode;
    private float[] ticksCoordinates;
    private final int tooltipTimeoutMillis;
    private float touchDownAxis1;
    private float touchDownAxis2;
    private final List<T> touchListeners;
    private float touchPosition;
    private ColorStateList trackColorActive;
    private ColorStateList trackColorInactive;
    private int trackCornerSize;
    private ColorStateList trackIconActiveColor;
    private Drawable trackIconActiveEnd;
    private boolean trackIconActiveEndMutated;
    private Drawable trackIconActiveStart;
    private boolean trackIconActiveStartMutated;
    private ColorStateList trackIconInactiveColor;
    private Drawable trackIconInactiveEnd;
    private boolean trackIconInactiveEndMutated;
    private Drawable trackIconInactiveStart;
    private boolean trackIconInactiveStartMutated;
    private int trackIconPadding;
    private int trackIconSize;
    private int trackInsideCornerSize;
    private final Path trackPath;
    private int trackSidePadding;
    private int trackStopIndicatorSize;
    private int trackThickness;
    private int trackWidth;
    private float valueFrom;
    private float valueTo;
    private ArrayList<Float> values;
    private final Rect viewRect;
    private int widgetOrientation;
    private int widgetThickness;
    static final int DEF_STYLE_RES = R.style.Widget_MaterialComponents_Slider;
    private static final int LABEL_ANIMATION_ENTER_DURATION_ATTR = R.attr.motionDurationMedium4;
    private static final int LABEL_ANIMATION_EXIT_DURATION_ATTR = R.attr.motionDurationShort3;
    private static final int LABEL_ANIMATION_ENTER_EASING_ATTR = R.attr.motionEasingEmphasizedInterpolator;
    private static final int LABEL_ANIMATION_EXIT_EASING_ATTR = R.attr.motionEasingEmphasizedAccelerateInterpolator;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public class AccessibilityEventSender implements Runnable {
        int virtualViewId;

        private AccessibilityEventSender() {
            this.virtualViewId = -1;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.accessibilityHelper.sendEventForVirtualView(this.virtualViewId, 4);
        }

        public void setVirtualViewId(int i2) {
            this.virtualViewId = i2;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class AccessibilityHelper extends wh0 {
        private final BaseSlider<?, ?, ?> slider;
        final Rect virtualViewBounds;

        public AccessibilityHelper(BaseSlider<?, ?, ?> baseSlider) {
            super(baseSlider);
            this.virtualViewBounds = new Rect();
            this.slider = baseSlider;
        }

        private String startOrEndDescription(int i2) {
            Context context;
            int i3;
            if (i2 == this.slider.getValues().size() - 1) {
                context = this.slider.getContext();
                i3 = R.string.material_slider_range_end;
            } else {
                if (i2 != 0) {
                    return "";
                }
                context = this.slider.getContext();
                i3 = R.string.material_slider_range_start;
            }
            return context.getString(i3);
        }

        @Override // i.wh0
        public int getVirtualViewAt(float f, float f2) {
            for (int i2 = 0; i2 < this.slider.getValues().size(); i2++) {
                this.slider.updateBoundsForVirtualViewId(i2, this.virtualViewBounds);
                if (this.virtualViewBounds.contains((int) f, (int) f2)) {
                    return i2;
                }
            }
            return -1;
        }

        @Override // i.wh0
        public void getVisibleVirtualViews(List<Integer> list) {
            for (int i2 = 0; i2 < this.slider.getValues().size(); i2++) {
                list.add(Integer.valueOf(i2));
            }
        }

        @Override // i.wh0
        public boolean onPerformActionForVirtualView(int i2, int i3, Bundle bundle) {
            if (!this.slider.isEnabled()) {
                return false;
            }
            if (i3 == 4096 || i3 == 8192) {
                float calculateStepIncrement = this.slider.calculateStepIncrement(20);
                if (i3 == 8192) {
                    calculateStepIncrement = -calculateStepIncrement;
                }
                if (this.slider.isRtl()) {
                    calculateStepIncrement = -calculateStepIncrement;
                }
                if (!this.slider.snapThumbToValue(i2, qk0.m8562(this.slider.getValues().get(i2).floatValue() + calculateStepIncrement, this.slider.getValueFrom(), this.slider.getValueTo()))) {
                    return false;
                }
                this.slider.setActiveThumbIndex(i2);
                this.slider.scheduleTooltipTimeout();
            } else {
                if (i3 != 16908349 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                    return false;
                }
                if (!this.slider.snapThumbToValue(i2, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                    return false;
                }
            }
            this.slider.updateHaloHotspot();
            this.slider.postInvalidate();
            return true;
        }

        @Override // i.wh0
        public void onPopulateNodeForVirtualView(int i2, f1 f1Var) {
            Object tag;
            f1Var.m5242(a1.f2474);
            AccessibilityNodeInfo accessibilityNodeInfo = f1Var.f5306;
            List<Float> values = this.slider.getValues();
            float floatValue = values.get(i2).floatValue();
            float valueFrom = this.slider.getValueFrom();
            float valueTo = this.slider.getValueTo();
            if (this.slider.isEnabled()) {
                if (floatValue > valueFrom) {
                    f1Var.m5243(8192);
                }
                if (floatValue < valueTo) {
                    f1Var.m5243(4096);
                }
            }
            NumberFormat numberInstance = NumberFormat.getNumberInstance();
            numberInstance.setMaximumFractionDigits(2);
            try {
                valueFrom = numberInstance.parse(numberInstance.format(valueFrom)).floatValue();
                valueTo = numberInstance.parse(numberInstance.format(valueTo)).floatValue();
                floatValue = numberInstance.parse(numberInstance.format(floatValue)).floatValue();
            } catch (ParseException unused) {
                String unused2 = BaseSlider.TAG;
            }
            accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, valueFrom, valueTo, floatValue));
            f1Var.m5232(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.slider.getContentDescription() != null) {
                sb.append(this.slider.getContentDescription());
                sb.append(",");
            }
            String formatValue = this.slider.formatValue(floatValue);
            String string = this.slider.getContext().getString(R.string.material_slider_value);
            if (values.size() > 1) {
                string = startOrEndDescription(i2);
            }
            BaseSlider<?, ?, ?> baseSlider = this.slider;
            u53 u53Var = i63.f7043;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                tag = f63.m5321(baseSlider);
            } else {
                tag = baseSlider.getTag(com.turbr00t.idm.R.id.tag_state_description);
                if (!CharSequence.class.isInstance(tag)) {
                    tag = null;
                }
            }
            CharSequence charSequence = (CharSequence) tag;
            if (TextUtils.isEmpty(charSequence)) {
                Locale.getDefault();
                sb.append(string + ", " + formatValue);
            } else if (i3 >= 30) {
                b1.m3583(accessibilityNodeInfo, charSequence);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
            }
            f1Var.m5230(sb.toString());
            this.slider.updateBoundsForVirtualViewId(i2, this.virtualViewBounds);
            f1Var.m5239(this.virtualViewBounds);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum FullCornerDirection {
        BOTH,
        LEFT,
        RIGHT,
        NONE
    }

    /* compiled from: RBMods */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Orientation {
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new Parcelable.Creator<SliderState>() { // from class: com.google.android.material.slider.BaseSlider.SliderState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SliderState createFromParcel(Parcel parcel) {
                return new SliderState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SliderState[] newArray(int i2) {
                return new SliderState[i2];
            }
        };
        boolean hasFocus;
        float stepSize;
        float valueFrom;
        float valueTo;
        ArrayList<Float> values;

        private SliderState(Parcel parcel) {
            super(parcel);
            this.valueFrom = parcel.readFloat();
            this.valueTo = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.values = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.stepSize = parcel.readFloat();
            this.hasFocus = parcel.createBooleanArray()[0];
        }

        public SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeFloat(this.valueFrom);
            parcel.writeFloat(this.valueTo);
            parcel.writeList(this.values);
            parcel.writeFloat(this.stepSize);
            parcel.writeBooleanArray(new boolean[]{this.hasFocus});
        }
    }

    public BaseSlider(Context context) {
        this(context, null);
    }

    public BaseSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.sliderStyle);
    }

    public BaseSlider(Context context, AttributeSet attributeSet, int i2) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i2, DEF_STYLE_RES), attributeSet, i2);
        this.labels = new ArrayList();
        this.changeListeners = new ArrayList();
        this.touchListeners = new ArrayList();
        this.labelsAreAnimatedIn = false;
        this.defaultThumbWidth = -1;
        this.defaultThumbTrackGapSize = -1;
        this.defaultThumbHeight = -1;
        this.centered = false;
        this.trackIconActiveStartMutated = false;
        this.trackIconActiveEndMutated = false;
        this.trackIconInactiveStartMutated = false;
        this.trackIconInactiveEndMutated = false;
        this.viewRect = new Rect();
        this.exclusionRects = new ArrayList();
        this.previousDownTouchEventValues = new ArrayList();
        this.thumbIsPressed = false;
        this.values = new ArrayList<>();
        this.activeThumbIdx = -1;
        this.focusedThumbIdx = -1;
        this.stepSize = 0.0f;
        this.continuousModeTickCount = 0;
        this.isLongPress = false;
        this.trackPath = new Path();
        this.activeTrackRect = new RectF();
        this.inactiveTrackLeftRect = new RectF();
        this.inactiveTrackRightRect = new RectF();
        this.cornerRect = new RectF();
        this.labelRect = new Rect();
        this.iconRectF = new RectF();
        this.iconRect = new Rect();
        this.rotationMatrix = new Matrix();
        this.defaultThumbDrawables = new ArrayList();
        this.customThumbDrawablesForValues = Collections.EMPTY_LIST;
        this.separationUnit = 0;
        this.onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.material.slider.b
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                BaseSlider.this.updateLabels();
            }
        };
        this.onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.material.slider.c
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                BaseSlider.this.updateLabels();
            }
        };
        this.resetActiveThumbIndex = new Runnable() { // from class: com.google.android.material.slider.d
            @Override // java.lang.Runnable
            public final void run() {
                BaseSlider.this.lambda$new$0();
            }
        };
        Context context2 = getContext();
        this.thisAndAncestorsVisible = isShown();
        this.inactiveTrackPaint = new Paint();
        this.activeTrackPaint = new Paint();
        Paint paint = new Paint(1);
        this.thumbPaint = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        this.haloPaint = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.inactiveTicksPaint = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.activeTicksPaint = paint4;
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.stopIndicatorPaint = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        this.thumbHeightDecreaseFocusRing = context2.getResources().getDimensionPixelSize(R.dimen.m3_slider_focus_ring_thumb_height_decrease);
        loadResources(context2.getResources());
        processAttributes(context2, attributeSet, i2);
        setFocusable(true);
        setClickable(true);
        this.scaledTouchSlop = ViewConfiguration.get(context2).getScaledTouchSlop();
        AccessibilityHelper accessibilityHelper = new AccessibilityHelper(this);
        this.accessibilityHelper = accessibilityHelper;
        i63.m6030(this, accessibilityHelper);
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.accessibilityManager = accessibilityManager;
        this.tooltipTimeoutMillis = accessibilityManager.getRecommendedTimeoutMillis(10000, 6);
    }

    private void adjustCustomThumbDrawableBounds(int i2, Drawable drawable) {
        int i3;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            i3 = this.thumbHeight;
        } else {
            float max = Math.max(i2, this.thumbHeight) / Math.max(intrinsicWidth, intrinsicHeight);
            i2 = (int) (intrinsicWidth * max);
            i3 = (int) (intrinsicHeight * max);
        }
        drawable.setBounds(0, 0, i2, i3);
    }

    private void adjustCustomThumbDrawableBounds(Drawable drawable) {
        adjustCustomThumbDrawableBounds(this.thumbWidth, drawable);
    }

    private void attachLabelToContentView(TooltipDrawable tooltipDrawable) {
        tooltipDrawable.setRelativeToView(ViewUtils.getContentView(this));
    }

    private void calculateBoundsAndDrawTrackIcon(Canvas canvas, RectF rectF, Drawable drawable, boolean z) {
        if (drawable != null) {
            calculateTrackIconBounds(rectF, this.iconRectF, this.trackIconSize, this.trackIconPadding, z);
            if (this.iconRectF.isEmpty()) {
                return;
            }
            drawTrackIcon(canvas, this.iconRectF, drawable);
        }
    }

    private float calculateEndTrackCornerSize(float f) {
        if (this.values.isEmpty() || !hasGapBetweenThumbAndTrack()) {
            return f;
        }
        float valueToX = valueToX(this.values.get((isRtl() || isVertical()) ? 0 : this.values.size() - 1).floatValue()) - this.trackSidePadding;
        float f2 = this.trackWidth;
        return valueToX > f2 - f ? Math.max(f2 - valueToX, this.trackInsideCornerSize) : f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002f, code lost:
    
        if (isRtl() != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0038, code lost:
    
        r0 = -r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0036, code lost:
    
        if (isRtl() == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Float calculateIncrementForKey(int i2) {
        float calculateStepIncrement = this.isLongPress ? calculateStepIncrement(20) : calculateStepIncrement();
        if (i2 != 21) {
            if (i2 != 22) {
                if (i2 == 69) {
                    return Float.valueOf(-calculateStepIncrement);
                }
                if (i2 != 70 && i2 != 81) {
                    return null;
                }
            }
        }
        return Float.valueOf(calculateStepIncrement);
    }

    private void calculateLabelBounds(TooltipDrawable tooltipDrawable, float f) {
        int intrinsicWidth;
        int intrinsicWidth2;
        int calculateTrackCenter;
        int intrinsicHeight;
        int i2;
        int i3;
        boolean isVertical = isVertical();
        int i4 = this.trackSidePadding;
        float normalizeValue = normalizeValue(f);
        int i5 = this.trackWidth;
        if (isVertical) {
            intrinsicWidth = (i4 + ((int) (normalizeValue * i5))) - (tooltipDrawable.getIntrinsicHeight() / 2);
            intrinsicWidth2 = tooltipDrawable.getIntrinsicHeight() + intrinsicWidth;
            if (!isRtl()) {
                i3 = (this.thumbHeight / 2) + this.labelPadding + calculateTrackCenter();
                i2 = tooltipDrawable.getIntrinsicWidth() + i3;
                this.labelRect.set(intrinsicWidth, i3, intrinsicWidth2, i2);
            }
            calculateTrackCenter = calculateTrackCenter() - ((this.thumbHeight / 2) + this.labelPadding);
            intrinsicHeight = tooltipDrawable.getIntrinsicWidth();
        } else {
            intrinsicWidth = (i4 + ((int) (normalizeValue * i5))) - (tooltipDrawable.getIntrinsicWidth() / 2);
            intrinsicWidth2 = tooltipDrawable.getIntrinsicWidth() + intrinsicWidth;
            calculateTrackCenter = calculateTrackCenter() - ((this.thumbHeight / 2) + this.labelPadding);
            intrinsicHeight = tooltipDrawable.getIntrinsicHeight();
        }
        i3 = calculateTrackCenter - intrinsicHeight;
        i2 = calculateTrackCenter;
        this.labelRect.set(intrinsicWidth, i3, intrinsicWidth2, i2);
    }

    private float calculateStartTrackCornerSize(float f) {
        if (this.values.isEmpty() || !hasGapBetweenThumbAndTrack()) {
            return f;
        }
        float valueToX = valueToX(this.values.get((isRtl() || isVertical()) ? this.values.size() - 1 : 0).floatValue()) - this.trackSidePadding;
        return valueToX < f ? Math.max(valueToX, this.trackInsideCornerSize) : f;
    }

    private float calculateStepIncrement() {
        float f = this.stepSize;
        if (f == 0.0f) {
            return 1.0f;
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float calculateStepIncrement(int i2) {
        float calculateStepIncrement = calculateStepIncrement();
        return (this.valueTo - this.valueFrom) / calculateStepIncrement > i2 ? calculateStepIncrement * Math.round(r1 / r2) : calculateStepIncrement;
    }

    private int calculateThumbTrackGapSize(int i2) {
        if (!this.thumbIsPressed || i2 != this.activeThumbIdx || this.customThumbDrawable != null || !this.customThumbDrawablesForValues.isEmpty()) {
            return this.thumbTrackGapSize;
        }
        return this.thumbTrackGapSize - ((this.thumbWidth - Math.round(this.thumbWidth * 0.5f)) / 2);
    }

    private int calculateTrackCenter() {
        int i2 = this.widgetThickness / 2;
        int i3 = 0;
        if ((this.labelBehavior == 1 || shouldAlwaysShowLabel()) && !this.labels.isEmpty()) {
            i3 = this.labels.get(0).getIntrinsicHeight();
        }
        return i2 + i3;
    }

    private void calculateTrackIconBounds(RectF rectF, RectF rectF2, int i2, int i3, boolean z) {
        if (rectF.right - rectF.left < (i3 << 1) + i2) {
            rectF2.setEmpty();
            return;
        }
        float f = z ^ (isRtl() || isVertical()) ? rectF.left + i3 : (rectF.right - i3) - i2;
        float f2 = i2;
        float calculateTrackCenter = calculateTrackCenter() - (f2 / 2.0f);
        rectF2.set(f, calculateTrackCenter, f + f2, f2 + calculateTrackCenter);
    }

    private int convertToTickVisibilityMode(boolean z) {
        return z ? 0 : 2;
    }

    private ValueAnimator createLabelAnimator(boolean z) {
        ValueAnimator valueAnimator;
        float f;
        int resolveThemeDuration;
        Context context;
        int i2;
        TimeInterpolator timeInterpolator;
        if (z) {
            valueAnimator = this.labelsOutAnimator;
            f = 0.0f;
        } else {
            valueAnimator = this.labelsInAnimator;
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(getAnimatorCurrentValueOrDefault(valueAnimator, f), z ? 1.0f : 0.0f);
        if (z) {
            resolveThemeDuration = MotionUtils.resolveThemeDuration(getContext(), LABEL_ANIMATION_ENTER_DURATION_ATTR, 83);
            context = getContext();
            i2 = LABEL_ANIMATION_ENTER_EASING_ATTR;
            timeInterpolator = AnimationUtils.DECELERATE_INTERPOLATOR;
        } else {
            resolveThemeDuration = MotionUtils.resolveThemeDuration(getContext(), LABEL_ANIMATION_EXIT_DURATION_ATTR, 117);
            context = getContext();
            i2 = LABEL_ANIMATION_EXIT_EASING_ATTR;
            timeInterpolator = AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR;
        }
        TimeInterpolator resolveThemeInterpolator = MotionUtils.resolveThemeInterpolator(context, i2, timeInterpolator);
        ofFloat.setDuration(resolveThemeDuration);
        ofFloat.setInterpolator(resolveThemeInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.slider.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                BaseSlider.this.lambda$createLabelAnimator$1(valueAnimator2);
            }
        });
        return ofFloat;
    }

    private void createLabelPool() {
        if (this.labels.size() > this.values.size()) {
            List<TooltipDrawable> subList = this.labels.subList(this.values.size(), this.labels.size());
            for (TooltipDrawable tooltipDrawable : subList) {
                if (isAttachedToWindow()) {
                    detachLabelFromContentView(tooltipDrawable);
                }
            }
            subList.clear();
        }
        while (true) {
            if (this.labels.size() >= this.values.size()) {
                break;
            }
            TooltipDrawable createFromAttributes = TooltipDrawable.createFromAttributes(getContext(), null, 0, this.labelStyle);
            this.labels.add(createFromAttributes);
            if (isAttachedToWindow()) {
                attachLabelToContentView(createFromAttributes);
            }
        }
        int i2 = this.labels.size() != 1 ? 1 : 0;
        Iterator<TooltipDrawable> it = this.labels.iterator();
        while (it.hasNext()) {
            it.next().setStrokeWidth(i2);
        }
    }

    private MaterialShapeDrawable createNewDefaultThumb() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        materialShapeDrawable.setShadowCompatibilityMode(2);
        materialShapeDrawable.setFillColor(getThumbTintList());
        materialShapeDrawable.setShapeAppearanceModel(ShapeAppearanceModel.builder().setAllCorners(0, this.thumbWidth / 2.0f).build());
        materialShapeDrawable.setBounds(0, 0, this.thumbWidth, this.thumbHeight);
        materialShapeDrawable.setElevation(getThumbElevation());
        materialShapeDrawable.setStrokeWidth(getThumbStrokeWidth());
        materialShapeDrawable.setStrokeTint(getThumbStrokeColor());
        materialShapeDrawable.setState(getDrawableState());
        return materialShapeDrawable;
    }

    private void detachLabelFromContentView(TooltipDrawable tooltipDrawable) {
        ViewGroup contentView = ViewUtils.getContentView(this);
        if (contentView != null) {
            contentView.getOverlay().remove(tooltipDrawable);
            tooltipDrawable.detachView(contentView);
        }
    }

    private float dimenToValue(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        float f2 = (f - this.trackSidePadding) / this.trackWidth;
        float f3 = this.valueFrom;
        return f30.m5282(f3, this.valueTo, f2, f3);
    }

    private void dispatchOnChangedFromUser(int i2) {
        Iterator<L> it = this.changeListeners.iterator();
        while (it.hasNext()) {
            it.next().onValueChange(this, this.values.get(i2).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.accessibilityManager;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        scheduleAccessibilityEventSender(i2);
        this.accessibilityHelper.invalidateVirtualView(i2);
    }

    private void dispatchOnChangedProgrammatically() {
        for (L l : this.changeListeners) {
            Iterator<Float> it = this.values.iterator();
            while (it.hasNext()) {
                l.onValueChange(this, it.next().floatValue(), false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b4, code lost:
    
        if (r0[0] == 0.5f) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void drawActiveTracks(Canvas canvas, int i2, int i3) {
        BaseSlider<S, L, T> baseSlider;
        Canvas canvas2;
        float[] activeRange = getActiveRange();
        float f = this.trackSidePadding;
        float f2 = i2;
        float f3 = (activeRange[1] * f2) + f;
        float f4 = (activeRange[0] * f2) + f;
        if (f4 >= f3) {
            this.activeTrackRect.setEmpty();
            return;
        }
        FullCornerDirection fullCornerDirection = FullCornerDirection.NONE;
        if (this.values.size() == 1 && !isCentered()) {
            fullCornerDirection = (isRtl() || isVertical()) ? FullCornerDirection.RIGHT : FullCornerDirection.LEFT;
        }
        FullCornerDirection fullCornerDirection2 = fullCornerDirection;
        int i4 = 0;
        while (i4 < this.values.size()) {
            if (this.values.size() > 1) {
                f3 = i4 > 0 ? this.valueToX(this.values.get(i4 - 1).floatValue()) : f4;
                float valueToX = this.valueToX(this.values.get(i4).floatValue());
                if (this.isRtl() || this.isVertical()) {
                    f4 = valueToX;
                } else {
                    f4 = f3;
                    f3 = valueToX;
                }
            }
            int trackCornerSize = this.getTrackCornerSize();
            int ordinal = fullCornerDirection2.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    f4 += this.calculateThumbTrackGapSize(i4);
                    f3 += trackCornerSize;
                } else if (ordinal == 3) {
                    if (i4 > 0) {
                        f4 += this.calculateThumbTrackGapSize(i4 - 1);
                    } else if (activeRange[1] == 0.5f) {
                        f4 += this.calculateThumbTrackGapSize(i4);
                    }
                }
                RectF rectF = this.activeTrackRect;
                if (f4 < f3) {
                    rectF.setEmpty();
                    baseSlider = this;
                    canvas2 = canvas;
                } else {
                    float f5 = i3;
                    float f6 = this.trackThickness / 2.0f;
                    rectF.set(f4, f5 - f6, f3, f6 + f5);
                    baseSlider = this;
                    canvas2 = canvas;
                    baseSlider.updateTrack(canvas2, this.activeTrackPaint, this.activeTrackRect, trackCornerSize, fullCornerDirection2);
                }
                i4++;
                this = baseSlider;
                canvas = canvas2;
            } else {
                f4 -= trackCornerSize;
            }
            f3 -= this.calculateThumbTrackGapSize(i4);
            RectF rectF2 = this.activeTrackRect;
            if (f4 < f3) {
            }
            i4++;
            this = baseSlider;
            canvas = canvas2;
        }
    }

    private void drawInactiveTrackSection(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF, FullCornerDirection fullCornerDirection, int i2) {
        if (f2 - f > getTrackCornerSize() - i2) {
            rectF.set(f, f3, f2, f4);
        } else {
            rectF.setEmpty();
        }
        updateTrack(canvas, this.inactiveTrackPaint, rectF, getTrackCornerSize(), fullCornerDirection);
    }

    private void drawInactiveTracks(Canvas canvas, int i2, int i3) {
        int calculateThumbTrackGapSize;
        int calculateThumbTrackGapSize2;
        float[] activeRange = getActiveRange();
        float f = i3;
        float f2 = this.trackThickness / 2.0f;
        float f3 = f - f2;
        float f4 = f2 + f;
        int i4 = 0;
        if (isCentered() && activeRange[0] == 0.5f) {
            calculateThumbTrackGapSize = this.thumbTrackGapSize;
        } else {
            calculateThumbTrackGapSize = calculateThumbTrackGapSize((isRtl() || isVertical()) ? this.values.size() - 1 : 0);
        }
        int i5 = calculateThumbTrackGapSize;
        float f5 = i2;
        drawInactiveTrackSection(this.trackSidePadding - getTrackCornerSize(), ((activeRange[0] * f5) + this.trackSidePadding) - i5, f3, f4, canvas, this.inactiveTrackLeftRect, FullCornerDirection.LEFT, i5);
        if (isCentered() && activeRange[1] == 0.5f) {
            calculateThumbTrackGapSize2 = this.thumbTrackGapSize;
        } else {
            if (!isRtl() && !isVertical()) {
                i4 = this.values.size() - 1;
            }
            calculateThumbTrackGapSize2 = calculateThumbTrackGapSize(i4);
        }
        int i6 = calculateThumbTrackGapSize2;
        drawInactiveTrackSection((activeRange[1] * f5) + this.trackSidePadding + i6, r1 + i2 + getTrackCornerSize(), f3, f4, canvas, this.inactiveTrackRightRect, FullCornerDirection.RIGHT, i6);
    }

    private void drawStopIndicator(Canvas canvas, float f, float f2) {
        for (int i2 = 0; i2 < this.values.size(); i2++) {
            float valueToX = valueToX(this.values.get(i2).floatValue());
            float calculateThumbTrackGapSize = (this.thumbWidth / 2.0f) + calculateThumbTrackGapSize(i2);
            if (f >= valueToX - calculateThumbTrackGapSize && f <= valueToX + calculateThumbTrackGapSize) {
                return;
            }
        }
        boolean isVertical = isVertical();
        Paint paint = this.stopIndicatorPaint;
        if (isVertical) {
            canvas.drawPoint(f2, f, paint);
        } else {
            canvas.drawPoint(f, f2, paint);
        }
    }

    private void drawThumbDrawable(Canvas canvas, int i2, int i3, float f, Drawable drawable) {
        canvas.save();
        if (isVertical()) {
            canvas.concat(this.rotationMatrix);
        }
        canvas.translate((this.trackSidePadding + ((int) (normalizeValue(f) * i2))) - (drawable.getBounds().width() / 2.0f), i3 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    private void drawThumbs(Canvas canvas, int i2, int i3) {
        List list;
        int i4 = 0;
        while (i4 < this.values.size()) {
            float floatValue = this.values.get(i4).floatValue();
            Drawable drawable = this.customThumbDrawable;
            if (drawable == null) {
                if (i4 < this.customThumbDrawablesForValues.size()) {
                    list = this.customThumbDrawablesForValues;
                } else {
                    if (!this.isEnabled()) {
                        canvas.drawCircle((this.normalizeValue(floatValue) * i2) + this.trackSidePadding, i3, this.getThumbRadius(), this.thumbPaint);
                    }
                    list = this.defaultThumbDrawables;
                }
                drawable = (Drawable) list.get(i4);
            }
            Canvas canvas2 = canvas;
            int i5 = i2;
            int i6 = i3;
            Drawable drawable2 = drawable;
            BaseSlider<S, L, T> baseSlider = this;
            baseSlider.drawThumbDrawable(canvas2, i5, i6, floatValue, drawable2);
            i4++;
            this = baseSlider;
            canvas = canvas2;
            i2 = i5;
            i3 = i6;
        }
    }

    private void drawTicks(int i2, int i3, Canvas canvas, Paint paint) {
        while (i2 < i3) {
            boolean isVertical = isVertical();
            float[] fArr = this.ticksCoordinates;
            float f = isVertical ? fArr[i2 + 1] : fArr[i2];
            if (!isOverlappingThumb(f) && (!isCentered() || !isOverlappingCenterGap(f))) {
                float[] fArr2 = this.ticksCoordinates;
                canvas.drawPoint(fArr2[i2], fArr2[i2 + 1], paint);
            }
            i2 += 2;
        }
    }

    private void drawTrackIcon(Canvas canvas, RectF rectF, Drawable drawable) {
        if (isVertical()) {
            this.rotationMatrix.mapRect(rectF);
        }
        rectF.round(this.iconRect);
        drawable.setBounds(this.iconRect);
        drawable.draw(canvas);
    }

    private void drawTrackIcons(Canvas canvas, RectF rectF, RectF rectF2) {
        if (hasTrackIcons()) {
            this.values.size();
            calculateBoundsAndDrawTrackIcon(canvas, rectF, this.trackIconActiveStart, true);
            calculateBoundsAndDrawTrackIcon(canvas, rectF2, this.trackIconInactiveStart, true);
            calculateBoundsAndDrawTrackIcon(canvas, rectF, this.trackIconActiveEnd, false);
            calculateBoundsAndDrawTrackIcon(canvas, rectF2, this.trackIconInactiveEnd, false);
        }
    }

    private void ensureLabelsAdded(boolean z) {
        if (!this.labelsAreAnimatedIn) {
            this.labelsAreAnimatedIn = true;
            ValueAnimator createLabelAnimator = createLabelAnimator(true);
            this.labelsInAnimator = createLabelAnimator;
            this.labelsOutAnimator = null;
            createLabelAnimator.start();
        }
        Iterator<TooltipDrawable> it = this.labels.iterator();
        if (z) {
            for (int i2 = 0; i2 < this.values.size() && it.hasNext(); i2++) {
                if (i2 != this.focusedThumbIdx) {
                    setValueForLabel(it.next(), this.values.get(i2).floatValue());
                }
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.labels.size()), Integer.valueOf(this.values.size())));
        }
        setValueForLabel(it.next(), this.values.get(this.focusedThumbIdx).floatValue());
    }

    private void ensureLabelsRemoved() {
        if (this.labelsAreAnimatedIn) {
            this.labelsAreAnimatedIn = false;
            ValueAnimator createLabelAnimator = createLabelAnimator(false);
            this.labelsOutAnimator = createLabelAnimator;
            this.labelsInAnimator = null;
            createLabelAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.slider.BaseSlider.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    ViewOverlay contentViewOverlay = BaseSlider.this.getContentViewOverlay();
                    if (contentViewOverlay != null) {
                        Iterator it = BaseSlider.this.labels.iterator();
                        while (it.hasNext()) {
                            contentViewOverlay.remove((TooltipDrawable) it.next());
                        }
                    }
                }
            });
            this.labelsOutAnimator.start();
        }
    }

    private void focusThumbOnFocusGained(int i2) {
        if (i2 == 1) {
            moveFocus(Integer.MAX_VALUE);
            return;
        }
        if (i2 == 2) {
            moveFocus(Integer.MIN_VALUE);
        } else if (i2 == 17) {
            moveFocusInAbsoluteDirection(Integer.MAX_VALUE);
        } else if (i2 == 66) {
            moveFocusInAbsoluteDirection(Integer.MIN_VALUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String formatValue(float f) {
        if (hasLabelFormatter()) {
            return this.formatter.getFormattedValue(f);
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    private float[] getActiveRange() {
        float floatValue = this.values.get(0).floatValue();
        float floatValue2 = ((Float) vs1.m9742(1, this.values)).floatValue();
        if (this.values.size() == 1) {
            floatValue = this.valueFrom;
        }
        float normalizeValue = normalizeValue(floatValue);
        float normalizeValue2 = normalizeValue(floatValue2);
        if (isCentered()) {
            float min = Math.min(0.5f, normalizeValue2);
            normalizeValue2 = Math.max(0.5f, normalizeValue2);
            normalizeValue = min;
        }
        return (isCentered() || !(isRtl() || isVertical())) ? new float[]{normalizeValue, normalizeValue2} : new float[]{normalizeValue2, normalizeValue};
    }

    private static float getAnimatorCurrentValueOrDefault(ValueAnimator valueAnimator, float f) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f;
        }
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return floatValue;
    }

    private RippleDrawable getBackgroundRipple() {
        Drawable background = getBackground();
        if (background instanceof DrawableWrapper) {
            background = ((DrawableWrapper) background).getDrawable();
        }
        if (background instanceof RippleDrawable) {
            return (RippleDrawable) background;
        }
        return null;
    }

    private float getClampedValue(int i2, float f) {
        float minSeparation = getMinSeparation();
        if (this.separationUnit == 0) {
            minSeparation = dimenToValue(minSeparation);
        }
        if (isRtl() || isVertical()) {
            minSeparation = -minSeparation;
        }
        int i3 = i2 + 1;
        int i4 = i2 - 1;
        return qk0.m8562(f, i4 < 0 ? this.valueFrom : this.values.get(i4).floatValue() + minSeparation, i3 >= this.values.size() ? this.valueTo : this.values.get(i3).floatValue() - minSeparation);
    }

    private int getColorForState(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewOverlay getContentViewOverlay() {
        ViewGroup contentView = ViewUtils.getContentView(this);
        if (contentView == null) {
            return null;
        }
        return contentView.getOverlay();
    }

    private float[] getCornerRadii(float f, float f2) {
        return isVertical() ? new float[]{f, f, f, f, f2, f2, f2, f2} : new float[]{f, f, f2, f2, f2, f2, f, f};
    }

    private int getDesiredTickCount() {
        return (int) (((this.valueTo - this.valueFrom) / this.stepSize) + 1.0f);
    }

    private FocusRingDrawable getFocusRing() {
        return FocusRingDrawable.find(getBackground());
    }

    private int getMaxTickCount() {
        return (this.trackWidth / this.minTickSpacing) + 1;
    }

    private float getValueOfTouchPosition() {
        double snapPosition = snapPosition(this.touchPosition);
        if (isRtl() || isVertical()) {
            snapPosition = 1.0d - snapPosition;
        }
        float f = this.valueTo;
        return (float) ((snapPosition * (f - r4)) + this.valueFrom);
    }

    private float getValueOfTouchPositionAbsolute() {
        float f = this.touchPosition;
        if (isRtl() || isVertical()) {
            f = 1.0f - f;
        }
        float f2 = this.valueTo;
        float f3 = this.valueFrom;
        return f30.m5282(f2, f3, f, f3);
    }

    private boolean hasGapBetweenThumbAndTrack() {
        return this.thumbTrackGapSize > 0;
    }

    private boolean hasTrackIcons() {
        return (this.trackIconActiveStart == null && this.trackIconActiveEnd == null && this.trackIconInactiveStart == null && this.trackIconInactiveEnd == null) ? false : true;
    }

    private Drawable initializeCustomThumbDrawable(Drawable drawable) {
        Drawable newDrawable = drawable.mutate().getConstantState().newDrawable();
        adjustCustomThumbDrawableBounds(newDrawable);
        return newDrawable;
    }

    private void invalidateTrack() {
        this.inactiveTrackPaint.setStrokeWidth(this.trackThickness);
        this.activeTrackPaint.setStrokeWidth(this.trackThickness);
    }

    private boolean isFocusRingEnabled() {
        FocusRingDrawable focusRing = getFocusRing();
        return focusRing != null && focusRing.isFocusRingEnabled();
    }

    private boolean isInHorizontalScrollingContainer() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollHorizontally(1) || viewGroup.canScrollHorizontally(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    private boolean isInVerticalScrollingContainer() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    private static boolean isMouseEvent(MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 3;
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [int, boolean] */
    private boolean isMultipleOfStepSize(double d) {
        return (Math.abs(Math.round(r2) - new BigDecimal(Double.toString(d)).divide(new BigDecimal(Float.toString(this.stepSize)), MathContext.DECIMAL64).doubleValue()) > THRESHOLD ? 1 : (Math.abs(Math.round(r2) - new BigDecimal(Double.toString(d)).divide(new BigDecimal(Float.toString(this.stepSize)), MathContext.DECIMAL64).doubleValue()) == THRESHOLD ? 0 : -1)) >>> 31;
    }

    private boolean isOverlappingCenterGap(float f) {
        float f2 = ((this.trackSidePadding << 1) + this.trackWidth) / 2.0f;
        float f3 = this.thumbTrackGapSize;
        return f >= f2 - f3 && f <= f2 + f3;
    }

    private boolean isOverlappingThumb(float f) {
        for (int i2 = 0; i2 < this.values.size(); i2++) {
            float valueToX = valueToX(this.values.get(i2).floatValue());
            float calculateThumbTrackGapSize = (this.thumbWidth / 2.0f) + calculateThumbTrackGapSize(i2);
            if (f >= valueToX - calculateThumbTrackGapSize && f <= valueToX + calculateThumbTrackGapSize) {
                return true;
            }
        }
        return false;
    }

    private boolean isPotentialHorizontalScroll(MotionEvent motionEvent) {
        return !isMouseEvent(motionEvent) && isInHorizontalScrollingContainer();
    }

    private boolean isPotentialVerticalScroll(MotionEvent motionEvent) {
        return !isMouseEvent(motionEvent) && isInVerticalScrollingContainer();
    }

    private boolean isSliderVisibleOnScreen() {
        Rect rect = new Rect();
        ViewUtils.getContentView(this).getHitRect(rect);
        return getLocalVisibleRect(rect) && isThisAndAncestorsVisible();
    }

    private boolean isThisAndAncestorsVisible() {
        return this.thisAndAncestorsVisible;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createLabelAnimator$1(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Iterator<TooltipDrawable> it = this.labels.iterator();
        while (it.hasNext()) {
            it.next().setRevealFraction(floatValue);
        }
        postInvalidateOnAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        setActiveThumbIndex(-1);
        invalidate();
    }

    private void loadResources(Resources resources) {
        this.minWidgetThickness = resources.getDimensionPixelSize(R.dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_side_padding);
        this.minTrackSidePadding = dimensionPixelOffset;
        this.trackSidePadding = dimensionPixelOffset;
        this.defaultThumbRadius = resources.getDimensionPixelSize(R.dimen.mtrl_slider_thumb_radius);
        this.defaultTrackThickness = resources.getDimensionPixelSize(R.dimen.mtrl_slider_track_height);
        int i2 = R.dimen.mtrl_slider_tick_radius;
        this.defaultTickActiveRadius = resources.getDimensionPixelSize(i2);
        this.defaultTickInactiveRadius = resources.getDimensionPixelSize(i2);
        this.minTickSpacing = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_min_spacing);
        this.labelPadding = resources.getDimensionPixelSize(R.dimen.mtrl_slider_label_padding);
        this.trackIconPadding = resources.getDimensionPixelOffset(R.dimen.m3_slider_track_icon_padding);
        this.accessibilityMinTouchTargetSize = resources.getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
    }

    private void maybeDrawCompatHalo(Canvas canvas, int i2, int i3) {
        if (shouldDrawCompatHalo()) {
            float[] fArr = {(normalizeValue(this.values.get(this.focusedThumbIdx).floatValue()) * i2) + this.trackSidePadding, i3};
            if (isVertical()) {
                this.rotationMatrix.mapPoints(fArr);
            }
            canvas.drawCircle(fArr[0], fArr[1], this.haloRadius, this.haloPaint);
        }
    }

    private void maybeDrawStopIndicator(Canvas canvas, int i2) {
        if (this.trackStopIndicatorSize <= 0 || this.values.isEmpty()) {
            return;
        }
        float floatValue = ((Float) vs1.m9742(1, this.values)).floatValue();
        float f = this.valueTo;
        if (floatValue < f) {
            drawStopIndicator(canvas, valueToX(f), i2);
        }
        if (isCentered() || (this.values.size() > 1 && this.values.get(0).floatValue() > this.valueFrom)) {
            drawStopIndicator(canvas, valueToX(this.valueFrom), i2);
        }
    }

    private void maybeDrawTicks(Canvas canvas) {
        float[] fArr = this.ticksCoordinates;
        if (fArr == null || fArr.length == 0) {
            return;
        }
        float[] activeRange = getActiveRange();
        int ceil = (int) Math.ceil(((this.ticksCoordinates.length / 2.0f) - 1.0f) * activeRange[0]);
        int floor = (int) Math.floor(((this.ticksCoordinates.length / 2.0f) - 1.0f) * activeRange[1]);
        if (ceil > 0) {
            drawTicks(0, ceil << 1, canvas, this.inactiveTicksPaint);
        }
        if (ceil <= floor) {
            drawTicks(ceil << 1, (floor + 1) << 1, canvas, this.activeTicksPaint);
        }
        int i2 = (floor + 1) << 1;
        int length = this.ticksCoordinates.length;
        if (i2 < length) {
            drawTicks(i2, length, canvas, this.inactiveTicksPaint);
        }
    }

    private boolean maybeIncreaseTrackSidePadding() {
        int max = Math.max(Math.max(Math.max((this.thumbWidth / 2) - this.defaultThumbRadius, 0), Math.max((this.trackThickness - this.defaultTrackThickness) / 2, 0)), Math.max(Math.max(this.tickActiveRadius - this.defaultTickActiveRadius, 0), Math.max(this.tickInactiveRadius - this.defaultTickInactiveRadius, 0))) + this.minTrackSidePadding;
        if (this.trackSidePadding == max) {
            return false;
        }
        this.trackSidePadding = max;
        if (isLaidOut()) {
            updateTrackWidth(isVertical() ? getHeight() : getWidth());
        }
        return true;
    }

    private boolean maybeIncreaseWidgetThickness() {
        int paddingTop;
        int paddingBottom;
        if (isVertical()) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        int i2 = paddingBottom + paddingTop;
        int max = Math.max(this.minWidgetThickness, Math.max(this.trackThickness + i2, this.thumbHeight + i2));
        if (max == this.widgetThickness) {
            return false;
        }
        this.widgetThickness = max;
        return true;
    }

    private boolean moveFocus(int i2) {
        int i3 = this.focusedThumbIdx;
        long j = i3 + i2;
        long size = this.values.size() - 1;
        if (j < 0) {
            j = 0;
        } else if (j > size) {
            j = size;
        }
        int i4 = (int) j;
        this.focusedThumbIdx = i4;
        if (i4 == i3) {
            return false;
        }
        this.activeThumbIdx = i4;
        updateThumbWidthWhenPressed();
        updateHaloHotspot();
        postInvalidate();
        return true;
    }

    private boolean moveFocusInAbsoluteDirection(int i2) {
        if (isRtl() || isVertical()) {
            i2 = i2 == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i2;
        }
        return moveFocus(i2);
    }

    private float normalizeValue(float f) {
        float f2 = this.valueFrom;
        float f3 = (f - f2) / (this.valueTo - f2);
        return (isRtl() || isVertical()) ? 1.0f - f3 : f3;
    }

    private void onStartTrackingTouch() {
        Iterator<T> it = this.touchListeners.iterator();
        while (it.hasNext()) {
            it.next().onStartTrackingTouch(this);
        }
    }

    private void onStopTrackingTouch() {
        Iterator<T> it = this.touchListeners.iterator();
        while (it.hasNext()) {
            it.next().onStopTrackingTouch(this);
        }
    }

    private void positionLabel(TooltipDrawable tooltipDrawable, float f) {
        calculateLabelBounds(tooltipDrawable, f);
        if (isVertical()) {
            RectF rectF = new RectF(this.labelRect);
            this.rotationMatrix.mapRect(rectF);
            rectF.round(this.labelRect);
        }
        DescendantOffsetUtils.offsetDescendantRect(ViewUtils.getContentView(this), this, this.labelRect);
        tooltipDrawable.setBounds(this.labelRect);
    }

    private void processAttributes(Context context, AttributeSet attributeSet, int i2) {
        int i3;
        int i4;
        TypedArray obtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context, attributeSet, R.styleable.Slider, i2, DEF_STYLE_RES, new int[0]);
        setOrientation(obtainStyledAttributes.getInt(R.styleable.Slider_android_orientation, 0));
        this.labelStyle = obtainStyledAttributes.getResourceId(R.styleable.Slider_labelStyle, R.style.Widget_MaterialComponents_Tooltip);
        this.valueFrom = obtainStyledAttributes.getFloat(R.styleable.Slider_android_valueFrom, 0.0f);
        this.valueTo = obtainStyledAttributes.getFloat(R.styleable.Slider_android_valueTo, 1.0f);
        setCentered(obtainStyledAttributes.getBoolean(R.styleable.Slider_centered, false));
        this.stepSize = obtainStyledAttributes.getFloat(R.styleable.Slider_android_stepSize, 0.0f);
        this.continuousModeTickCount = obtainStyledAttributes.getInt(R.styleable.Slider_continuousModeTickCount, 0);
        this.minTouchTargetSize = (int) Math.ceil(obtainStyledAttributes.getDimension(R.styleable.Slider_minTouchTargetSize, MaterialAttributes.resolveMinimumAccessibleTouchTarget(context)));
        int i5 = R.styleable.Slider_trackColor;
        if (obtainStyledAttributes.hasValue(i5)) {
            i3 = i5;
        } else {
            i5 = R.styleable.Slider_trackColorInactive;
            i3 = R.styleable.Slider_trackColorActive;
        }
        ColorStateList colorStateList = MaterialResources.getColorStateList(context, obtainStyledAttributes, i5);
        if (colorStateList == null) {
            colorStateList = ContextCompat.getColorStateList(context, R.color.material_slider_inactive_track_color);
        }
        setTrackInactiveTintList(colorStateList);
        ColorStateList colorStateList2 = MaterialResources.getColorStateList(context, obtainStyledAttributes, i3);
        if (colorStateList2 == null) {
            colorStateList2 = ContextCompat.getColorStateList(context, R.color.material_slider_active_track_color);
        }
        setTrackActiveTintList(colorStateList2);
        ColorStateList colorStateList3 = MaterialResources.getColorStateList(context, obtainStyledAttributes, R.styleable.Slider_thumbColor);
        if (colorStateList3 == null) {
            colorStateList3 = ContextCompat.getColorStateList(context, R.color.material_slider_thumb_color);
        }
        setThumbTintList(colorStateList3);
        int i6 = R.styleable.Slider_thumbStrokeColor;
        if (obtainStyledAttributes.hasValue(i6)) {
            setThumbStrokeColor(MaterialResources.getColorStateList(context, obtainStyledAttributes, i6));
        }
        setThumbStrokeWidth(obtainStyledAttributes.getDimension(R.styleable.Slider_thumbStrokeWidth, 0.0f));
        ColorStateList colorStateList4 = MaterialResources.getColorStateList(context, obtainStyledAttributes, R.styleable.Slider_haloColor);
        if (colorStateList4 == null) {
            colorStateList4 = ContextCompat.getColorStateList(context, R.color.material_slider_halo_color);
        }
        setHaloTintList(colorStateList4);
        int i7 = R.styleable.Slider_tickVisibilityMode;
        this.tickVisibilityMode = obtainStyledAttributes.hasValue(i7) ? obtainStyledAttributes.getInt(i7, -1) : convertToTickVisibilityMode(obtainStyledAttributes.getBoolean(R.styleable.Slider_tickVisible, true));
        int i8 = R.styleable.Slider_tickColor;
        if (obtainStyledAttributes.hasValue(i8)) {
            i4 = i8;
        } else {
            i8 = R.styleable.Slider_tickColorInactive;
            i4 = R.styleable.Slider_tickColorActive;
        }
        ColorStateList colorStateList5 = MaterialResources.getColorStateList(context, obtainStyledAttributes, i8);
        if (colorStateList5 == null) {
            colorStateList5 = ContextCompat.getColorStateList(context, R.color.material_slider_inactive_tick_marks_color);
        }
        setTickInactiveTintList(colorStateList5);
        ColorStateList colorStateList6 = MaterialResources.getColorStateList(context, obtainStyledAttributes, i4);
        if (colorStateList6 == null) {
            colorStateList6 = ContextCompat.getColorStateList(context, R.color.material_slider_active_tick_marks_color);
        }
        setTickActiveTintList(colorStateList6);
        setThumbTrackGapSize(obtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_thumbTrackGapSize, 0));
        setTrackStopIndicatorSize(obtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_trackStopIndicatorSize, 0));
        setTrackCornerSize(obtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_trackCornerSize, -1));
        setTrackInsideCornerSize(obtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_trackInsideCornerSize, 0));
        setTrackIconActiveStart(MaterialResources.getDrawable(context, obtainStyledAttributes, R.styleable.Slider_trackIconActiveStart));
        setTrackIconActiveEnd(MaterialResources.getDrawable(context, obtainStyledAttributes, R.styleable.Slider_trackIconActiveEnd));
        setTrackIconActiveColor(MaterialResources.getColorStateList(context, obtainStyledAttributes, R.styleable.Slider_trackIconActiveColor));
        setTrackIconInactiveStart(MaterialResources.getDrawable(context, obtainStyledAttributes, R.styleable.Slider_trackIconInactiveStart));
        setTrackIconInactiveEnd(MaterialResources.getDrawable(context, obtainStyledAttributes, R.styleable.Slider_trackIconInactiveEnd));
        setTrackIconInactiveColor(MaterialResources.getColorStateList(context, obtainStyledAttributes, R.styleable.Slider_trackIconInactiveColor));
        setTrackIconSize(obtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_trackIconSize, 0));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_thumbRadius, 0) << 1;
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_thumbWidth, dimensionPixelSize);
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_thumbHeight, dimensionPixelSize);
        setThumbWidth(dimensionPixelSize2);
        setThumbHeight(dimensionPixelSize3);
        setHaloRadius(obtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_haloRadius, 0));
        setThumbElevation(obtainStyledAttributes.getDimension(R.styleable.Slider_thumbElevation, 0.0f));
        setTrackHeight(obtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_trackHeight, 0));
        setTickActiveRadius(obtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_tickRadiusActive, this.trackStopIndicatorSize / 2));
        setTickInactiveRadius(obtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_tickRadiusInactive, this.trackStopIndicatorSize / 2));
        setLabelBehavior(obtainStyledAttributes.getInt(R.styleable.Slider_labelBehavior, 0));
        if (!obtainStyledAttributes.getBoolean(R.styleable.Slider_android_enabled, true)) {
            setEnabled(false);
        }
        setValues(Float.valueOf(this.valueFrom));
        obtainStyledAttributes.recycle();
    }

    private void resetThumbWidth() {
        int i2;
        if (!hasGapBetweenThumbAndTrack() || (i2 = this.defaultThumbWidth) == -1 || this.defaultThumbTrackGapSize == -1) {
            return;
        }
        setThumbSize(i2, this.defaultThumbHeight, Integer.valueOf(this.activeThumbIdx));
    }

    private void scheduleAccessibilityEventSender(int i2) {
        BaseSlider<S, L, T>.AccessibilityEventSender accessibilityEventSender = this.accessibilityEventSender;
        if (accessibilityEventSender == null) {
            this.accessibilityEventSender = new AccessibilityEventSender();
        } else {
            removeCallbacks(accessibilityEventSender);
        }
        this.accessibilityEventSender.setVirtualViewId(i2);
        postDelayed(this.accessibilityEventSender, 200L);
    }

    private void setThumbSize(int i2, int i3, Integer num) {
        for (int i4 = 0; i4 < this.defaultThumbDrawables.size(); i4++) {
            if (num == null || i4 == num.intValue()) {
                this.defaultThumbDrawables.get(i4).setShapeAppearanceModel(ShapeAppearanceModel.builder().setAllCorners(0, i2 / 2.0f).build());
                this.defaultThumbDrawables.get(i4).setBounds(0, 0, i2, i3 >= 0 ? i3 : this.thumbHeight);
            }
        }
        updateWidgetLayout(false);
    }

    private void setValueForLabel(TooltipDrawable tooltipDrawable, float f) {
        tooltipDrawable.setText(formatValue(f));
        positionLabel(tooltipDrawable, f);
        ViewOverlay contentViewOverlay = getContentViewOverlay();
        if (contentViewOverlay != null) {
            contentViewOverlay.add(tooltipDrawable);
        }
    }

    private void setValuesInternal(ArrayList<Float> arrayList) {
        if (arrayList.isEmpty()) {
            jk.m6316("At least one value must be set");
            return;
        }
        Collections.sort(arrayList);
        if (this.values.size() == arrayList.size() && this.values.equals(arrayList)) {
            return;
        }
        this.values = arrayList;
        this.dirtyConfig = true;
        updateDefaultThumbDrawables();
        this.focusedThumbIdx = 0;
        updateHaloHotspot();
        createLabelPool();
        dispatchOnChangedProgrammatically();
        postInvalidate();
    }

    private boolean shouldAlwaysShowLabel() {
        return this.labelBehavior == 3;
    }

    private boolean shouldDrawCompatHalo() {
        return this.forceDrawCompatHalo || getBackgroundRipple() == null;
    }

    private boolean snapActiveThumbToValue(float f) {
        return snapThumbToValue(this.activeThumbIdx, f);
    }

    private double snapPosition(float f) {
        float f2 = this.stepSize;
        if (f2 <= 0.0f) {
            return f;
        }
        return Math.round(f * r2) / ((int) ((this.valueTo - this.valueFrom) / f2));
    }

    private void snapThumbToPreviousDownTouchEventValue() {
        if (this.activeThumbIdx == -1 || this.previousDownTouchEventValues.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < this.values.size(); i2++) {
            if (i2 == this.activeThumbIdx) {
                snapThumbToValue(i2, this.previousDownTouchEventValues.get(i2).floatValue());
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean snapThumbToValue(int i2, float f) {
        this.focusedThumbIdx = i2;
        if (Math.abs(f - this.values.get(i2).floatValue()) < THRESHOLD) {
            return false;
        }
        this.values.set(i2, Float.valueOf(getClampedValue(i2, f)));
        dispatchOnChangedFromUser(i2);
        return true;
    }

    private boolean snapTouchPosition() {
        return snapActiveThumbToValue(getValueOfTouchPosition());
    }

    private void updateDefaultThumbDrawables() {
        if (this.defaultThumbDrawables.size() != this.values.size()) {
            this.defaultThumbDrawables.clear();
            for (int i2 = 0; i2 < this.values.size(); i2++) {
                this.defaultThumbDrawables.add(createNewDefaultThumb());
            }
        }
    }

    private void updateFocusRingBounds(float f, float f2) {
        float f3;
        float f4;
        float f5;
        float f6;
        FocusRingDrawable focusRing = getFocusRing();
        if (focusRing != null) {
            float dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.m3_slider_focus_ring_padding);
            float f7 = (dimensionPixelOffset * 2.0f) + (this.thumbWidth / 2.0f);
            float f8 = (this.thumbHeight / 2.0f) + dimensionPixelOffset;
            if (isVertical()) {
                f3 = f2 - f8;
                float f9 = f2 + f8;
                f4 = f - f7;
                f5 = f + f7;
                f6 = f9;
            } else {
                f3 = f - f7;
                f6 = f + f7;
                f4 = f2 - f8;
                f5 = f2 + f8;
            }
            focusRing.mutate();
            focusRing.setFocusRingBounds((int) f3, (int) f4, (int) f6, (int) f5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHaloHotspot() {
        RippleDrawable backgroundRipple;
        float normalizeValue = (normalizeValue(this.values.get(this.focusedThumbIdx).floatValue()) * this.trackWidth) + this.trackSidePadding;
        int calculateTrackCenter = calculateTrackCenter();
        if (!shouldDrawCompatHalo() && getMeasuredWidth() > 0 && (backgroundRipple = getBackgroundRipple()) != null) {
            float f = this.haloRadius;
            float[] fArr = {normalizeValue - f, calculateTrackCenter - r3, f + normalizeValue, r3 + calculateTrackCenter};
            if (isVertical()) {
                this.rotationMatrix.mapPoints(fArr);
            }
            backgroundRipple.setHotspotBounds((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3]);
        }
        updateFocusRingBounds(normalizeValue, calculateTrackCenter);
    }

    private void updateLabelPivots() {
        float f;
        boolean isVertical = isVertical();
        boolean isRtl = isRtl();
        float f2 = 0.5f;
        if (isVertical && isRtl) {
            f = RIGHT_LABEL_PIVOT_X;
        } else if (isVertical) {
            f = 1.2f;
        } else {
            f = 0.5f;
            f2 = 1.2f;
        }
        Iterator<TooltipDrawable> it = this.labels.iterator();
        while (it.hasNext()) {
            it.next().setPivots(f, f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLabels() {
        updateLabelPivots();
        int i2 = this.labelBehavior;
        if (i2 == 0 || i2 == 1) {
            if (this.activeThumbIdx != -1 && isEnabled()) {
                ensureLabelsAdded(false);
                return;
            }
        } else if (i2 != 2) {
            if (i2 != 3) {
                vk0.m9710(i2, "Unexpected labelBehavior: ");
                return;
            } else if (isEnabled() && isSliderVisibleOnScreen()) {
                ensureLabelsAdded(true);
                return;
            }
        }
        ensureLabelsRemoved();
    }

    private void updateRotationMatrix() {
        float calculateTrackCenter = calculateTrackCenter();
        this.rotationMatrix.reset();
        this.rotationMatrix.setRotate(90.0f, calculateTrackCenter, calculateTrackCenter);
    }

    private void updateThumbWidthWhenPressed() {
        if (hasGapBetweenThumbAndTrack() && this.customThumbDrawable == null && this.customThumbDrawablesForValues.isEmpty()) {
            int i2 = this.thumbWidth;
            this.defaultThumbWidth = i2;
            this.defaultThumbHeight = this.thumbHeight;
            this.defaultThumbTrackGapSize = this.thumbTrackGapSize;
            setThumbSize(Math.round(i2 * 0.5f), isFocusRingEnabled() ? this.thumbHeight - this.thumbHeightDecreaseFocusRing : -1, Integer.valueOf(this.activeThumbIdx));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0025, code lost:
    
        if (r0 > getMaxTickCount()) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateTicksCoordinates() {
        int min;
        validateConfigurationIfDirty();
        if (this.stepSize <= 0.0f) {
            min = this.continuousModeTickCount;
        } else {
            int i2 = this.tickVisibilityMode;
            if (i2 != 0) {
                if (i2 == 1) {
                    min = getDesiredTickCount();
                } else if (i2 != 2) {
                    ao1.m3533(i2, "Unexpected tickVisibilityMode: ");
                    return;
                }
                min = 0;
            } else {
                min = Math.min(getDesiredTickCount(), getMaxTickCount());
            }
        }
        updateTicksCoordinates(min);
    }

    private void updateTicksCoordinates(int i2) {
        if (i2 == 0) {
            this.ticksCoordinates = null;
            return;
        }
        float[] fArr = this.ticksCoordinates;
        if (fArr == null || fArr.length != (i2 << 1)) {
            this.ticksCoordinates = new float[i2 << 1];
        }
        float f = this.trackWidth / (i2 - 1);
        float calculateTrackCenter = calculateTrackCenter();
        for (int i3 = 0; i3 < (i2 << 1); i3 += 2) {
            float[] fArr2 = this.ticksCoordinates;
            fArr2[i3] = ((i3 / 2.0f) * f) + this.trackSidePadding;
            fArr2[i3 + 1] = calculateTrackCenter;
        }
        if (isVertical()) {
            this.rotationMatrix.mapPoints(this.ticksCoordinates);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateTrack(Canvas canvas, Paint paint, RectF rectF, float f, FullCornerDirection fullCornerDirection) {
        int i2;
        if (rectF.isEmpty()) {
            return;
        }
        float calculateStartTrackCornerSize = calculateStartTrackCornerSize(f);
        float calculateEndTrackCornerSize = calculateEndTrackCornerSize(f);
        int ordinal = fullCornerDirection.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                calculateStartTrackCornerSize = this.trackInsideCornerSize;
            } else if (ordinal == 3) {
                i2 = this.trackInsideCornerSize;
                calculateStartTrackCornerSize = i2;
            }
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeCap(Paint.Cap.BUTT);
            if (hasGapBetweenThumbAndTrack()) {
                paint.setAntiAlias(true);
            }
            RectF rectF2 = new RectF(rectF);
            if (isVertical()) {
                this.rotationMatrix.mapRect(rectF2);
            }
            this.trackPath.reset();
            if (rectF.width() < calculateStartTrackCornerSize + calculateEndTrackCornerSize) {
                this.trackPath.addRoundRect(rectF2, getCornerRadii(calculateStartTrackCornerSize, calculateEndTrackCornerSize), Path.Direction.CW);
                canvas.drawPath(this.trackPath, paint);
                return;
            }
            float min = Math.min(calculateStartTrackCornerSize, calculateEndTrackCornerSize);
            float max = Math.max(calculateStartTrackCornerSize, calculateEndTrackCornerSize);
            canvas.save();
            this.trackPath.addRoundRect(rectF2, min, min, Path.Direction.CW);
            canvas.clipPath(this.trackPath);
            int ordinal2 = fullCornerDirection.ordinal();
            RectF rectF3 = this.cornerRect;
            if (ordinal2 == 1) {
                float f2 = rectF.left;
                rectF3.set(f2, rectF.top, (2.0f * max) + f2, rectF.bottom);
            } else if (ordinal2 != 2) {
                rectF3.set(rectF.centerX() - max, rectF.top, rectF.centerX() + max, rectF.bottom);
            } else {
                float f3 = rectF.right;
                rectF3.set(f3 - (2.0f * max), rectF.top, f3, rectF.bottom);
            }
            if (isVertical()) {
                this.rotationMatrix.mapRect(this.cornerRect);
            }
            canvas.drawRoundRect(this.cornerRect, max, max, paint);
            canvas.restore();
            return;
        }
        i2 = this.trackInsideCornerSize;
        calculateEndTrackCornerSize = i2;
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.BUTT);
        if (hasGapBetweenThumbAndTrack()) {
        }
        RectF rectF22 = new RectF(rectF);
        if (isVertical()) {
        }
        this.trackPath.reset();
        if (rectF.width() < calculateStartTrackCornerSize + calculateEndTrackCornerSize) {
        }
    }

    private void updateTrackIconActiveEnd() {
        Drawable drawable = this.trackIconActiveEnd;
        if (drawable != null) {
            boolean z = this.trackIconActiveEndMutated;
            if (!z && this.trackIconActiveColor != null) {
                drawable = drawable.mutate();
                this.trackIconActiveEnd = drawable;
                z = true;
                this.trackIconActiveEndMutated = true;
            }
            if (z) {
                drawable.setTintList(this.trackIconActiveColor);
            }
        }
    }

    private void updateTrackIconActiveStart() {
        Drawable drawable = this.trackIconActiveStart;
        if (drawable != null) {
            boolean z = this.trackIconActiveStartMutated;
            if (!z && this.trackIconActiveColor != null) {
                drawable = drawable.mutate();
                this.trackIconActiveStart = drawable;
                z = true;
                this.trackIconActiveStartMutated = true;
            }
            if (z) {
                drawable.setTintList(this.trackIconActiveColor);
            }
        }
    }

    private void updateTrackIconInactiveEnd() {
        Drawable drawable = this.trackIconInactiveEnd;
        if (drawable != null) {
            boolean z = this.trackIconInactiveEndMutated;
            if (!z && this.trackIconInactiveColor != null) {
                drawable = drawable.mutate();
                this.trackIconInactiveEnd = drawable;
                z = true;
                this.trackIconInactiveEndMutated = true;
            }
            if (z) {
                drawable.setTintList(this.trackIconInactiveColor);
            }
        }
    }

    private void updateTrackIconInactiveStart() {
        Drawable drawable = this.trackIconInactiveStart;
        if (drawable != null) {
            boolean z = this.trackIconInactiveStartMutated;
            if (!z && this.trackIconInactiveColor != null) {
                drawable = drawable.mutate();
                this.trackIconInactiveStart = drawable;
                z = true;
                this.trackIconInactiveStartMutated = true;
            }
            if (z) {
                drawable.setTintList(this.trackIconInactiveColor);
            }
        }
    }

    private void updateTrackWidth(int i2) {
        this.trackWidth = Math.max(i2 - (this.trackSidePadding << 1), 0);
        updateTicksCoordinates();
    }

    private void updateWidgetLayout(boolean z) {
        boolean maybeIncreaseWidgetThickness = maybeIncreaseWidgetThickness();
        boolean maybeIncreaseTrackSidePadding = maybeIncreaseTrackSidePadding();
        if (isVertical()) {
            updateRotationMatrix();
        }
        if (maybeIncreaseWidgetThickness || z) {
            requestLayout();
        } else if (maybeIncreaseTrackSidePadding) {
            postInvalidate();
        }
    }

    private void validateConfigurationIfDirty() {
        if (this.dirtyConfig) {
            validateValues();
            validateStepSize();
            validateMinSeparation();
            warnAboutFloatingPointError();
            this.dirtyConfig = false;
        }
    }

    private void validateMinSeparation() {
        float minSeparation = getMinSeparation();
        if (minSeparation < 0.0f) {
            throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal to 0");
        }
        float f = this.stepSize;
        if (f <= 0.0f || minSeparation <= 0.0f) {
            return;
        }
        if (this.separationUnit != 1) {
            throw new IllegalStateException("minSeparation(" + minSeparation + ") cannot be set as a dimension when using stepSize(" + this.stepSize + ")");
        }
        if (minSeparation < f || !isMultipleOfStepSize(minSeparation)) {
            float f2 = this.stepSize;
            throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal and a multiple of stepSize(" + f2 + ") when using stepSize(" + f2 + ")");
        }
    }

    private void validateStepSize() {
        if (this.stepSize <= 0.0f || valueLandsOnTick(this.valueTo)) {
            return;
        }
        throw new IllegalStateException("The stepSize(" + this.stepSize + ") must be 0, or a factor of the valueFrom(" + this.valueFrom + ")-valueTo(" + this.valueTo + ") range");
    }

    private void validateValues() {
        float f = this.valueFrom;
        if (f >= this.valueTo) {
            throw new IllegalStateException("valueFrom(" + f + ") must be smaller than valueTo(" + this.valueTo + ")");
        }
        Iterator<Float> it = this.values.iterator();
        while (it.hasNext()) {
            Float next = it.next();
            if (next.floatValue() < this.valueFrom || next.floatValue() > this.valueTo) {
                throw new IllegalStateException("Slider value(" + next + ") must be greater or equal to valueFrom(" + this.valueFrom + "), and lower or equal to valueTo(" + this.valueTo + ")");
            }
            if (this.stepSize > 0.0f && !valueLandsOnTick(next.floatValue())) {
                float f2 = this.valueFrom;
                float f3 = this.stepSize;
                throw new IllegalStateException("Value(" + next + ") must be equal to valueFrom(" + f2 + ") plus a multiple of stepSize(" + f3 + ") when using stepSize(" + f3 + ")");
            }
        }
    }

    private boolean valueLandsOnTick(float f) {
        return isMultipleOfStepSize(new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.valueFrom)), MathContext.DECIMAL64).doubleValue());
    }

    private float valueToX(float f) {
        return (normalizeValue(f) * this.trackWidth) + this.trackSidePadding;
    }

    private void warnAboutFloatingPointError() {
        float f = this.stepSize;
        if (f != 0.0f) {
            if (((int) f) != f) {
            }
            if (((int) r0) != this.valueFrom) {
            }
            if (((int) r2) != this.valueTo) {
            }
        }
    }

    public void addOnChangeListener(L l) {
        this.changeListeners.add(l);
    }

    public void addOnSliderTouchListener(T t) {
        this.touchListeners.add(t);
    }

    public void clearOnChangeListeners() {
        this.changeListeners.clear();
    }

    public void clearOnSliderTouchListeners() {
        this.touchListeners.clear();
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.accessibilityHelper.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.inactiveTrackPaint.setColor(getColorForState(this.trackColorInactive));
        this.activeTrackPaint.setColor(getColorForState(this.trackColorActive));
        this.inactiveTicksPaint.setColor(getColorForState(this.tickColorInactive));
        this.activeTicksPaint.setColor(getColorForState(this.tickColorActive));
        this.stopIndicatorPaint.setColor(getColorForState(this.tickColorInactive));
        for (TooltipDrawable tooltipDrawable : this.labels) {
            if (tooltipDrawable.isStateful()) {
                tooltipDrawable.setState(getDrawableState());
            }
        }
        for (int i2 = 0; i2 < this.defaultThumbDrawables.size(); i2++) {
            if (this.defaultThumbDrawables.get(i2).isStateful()) {
                this.defaultThumbDrawables.get(i2).setState(getDrawableState());
            }
        }
        this.haloPaint.setColor(getColorForState(this.haloColor));
        this.haloPaint.setAlpha(63);
    }

    public void forceDrawCompatHalo(boolean z) {
        this.forceDrawCompatHalo = z;
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.accessibilityHelper.getAccessibilityFocusedVirtualViewId();
    }

    public int getActiveThumbIndex() {
        return this.activeThumbIdx;
    }

    public int getContinuousModeTickCount() {
        return this.continuousModeTickCount;
    }

    public int getFocusedThumbIndex() {
        return this.focusedThumbIdx;
    }

    public int getHaloRadius() {
        return this.haloRadius;
    }

    public ColorStateList getHaloTintList() {
        return this.haloColor;
    }

    public int getLabelBehavior() {
        return this.labelBehavior;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.stepSize;
    }

    public float getThumbElevation() {
        return this.thumbElevation;
    }

    public int getThumbHeight() {
        return this.thumbHeight;
    }

    public int getThumbRadius() {
        return this.thumbWidth / 2;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.thumbStrokeColor;
    }

    public float getThumbStrokeWidth() {
        return this.thumbStrokeWidth;
    }

    public ColorStateList getThumbTintList() {
        return this.thumbTintList;
    }

    public int getThumbTrackGapSize() {
        return this.thumbTrackGapSize;
    }

    public int getThumbWidth() {
        return this.thumbWidth;
    }

    public int getTickActiveRadius() {
        return this.tickActiveRadius;
    }

    public ColorStateList getTickActiveTintList() {
        return this.tickColorActive;
    }

    public int getTickInactiveRadius() {
        return this.tickInactiveRadius;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.tickColorInactive;
    }

    public ColorStateList getTickTintList() {
        if (this.tickColorInactive.equals(this.tickColorActive)) {
            return this.tickColorActive;
        }
        jk.m6318("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
        return null;
    }

    public int getTickVisibilityMode() {
        return this.tickVisibilityMode;
    }

    public ColorStateList getTrackActiveTintList() {
        return this.trackColorActive;
    }

    public int getTrackCornerSize() {
        int i2 = this.trackCornerSize;
        return i2 == -1 ? this.trackThickness / 2 : i2;
    }

    public int getTrackHeight() {
        return this.trackThickness;
    }

    public ColorStateList getTrackIconActiveColor() {
        return this.trackIconActiveColor;
    }

    public Drawable getTrackIconActiveEnd() {
        return this.trackIconActiveEnd;
    }

    public Drawable getTrackIconActiveStart() {
        return this.trackIconActiveStart;
    }

    public ColorStateList getTrackIconInactiveColor() {
        return this.trackIconInactiveColor;
    }

    public Drawable getTrackIconInactiveEnd() {
        return this.trackIconInactiveEnd;
    }

    public Drawable getTrackIconInactiveStart() {
        return this.trackIconInactiveStart;
    }

    public int getTrackIconSize() {
        return this.trackIconSize;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.trackColorInactive;
    }

    public int getTrackInsideCornerSize() {
        return this.trackInsideCornerSize;
    }

    public int getTrackSidePadding() {
        return this.trackSidePadding;
    }

    public int getTrackStopIndicatorSize() {
        return this.trackStopIndicatorSize;
    }

    public ColorStateList getTrackTintList() {
        if (this.trackColorInactive.equals(this.trackColorActive)) {
            return this.trackColorActive;
        }
        jk.m6318("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
        return null;
    }

    public int getTrackWidth() {
        return this.trackWidth;
    }

    public float getValueFrom() {
        return this.valueFrom;
    }

    public float getValueTo() {
        return this.valueTo;
    }

    public List<Float> getValues() {
        return new ArrayList(this.values);
    }

    public boolean hasLabelFormatter() {
        return this.formatter != null;
    }

    public boolean isCentered() {
        return this.centered;
    }

    public final boolean isRtl() {
        return getLayoutDirection() == 1;
    }

    public boolean isTickVisible() {
        int i2 = this.tickVisibilityMode;
        if (i2 == 0) {
            return true;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ao1.m3533(i2, "Unexpected tickVisibilityMode: ");
            }
        } else if (getDesiredTickCount() <= getMaxTickCount()) {
            return true;
        }
        return false;
    }

    public boolean isVertical() {
        return this.widgetOrientation == 1;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.thisAndAncestorsVisible = isShown();
        getViewTreeObserver().addOnScrollChangedListener(this.onScrollChangedListener);
        getViewTreeObserver().addOnGlobalLayoutListener(this.onGlobalLayoutListener);
        Iterator<TooltipDrawable> it = this.labels.iterator();
        while (it.hasNext()) {
            attachLabelToContentView(it.next());
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        BaseSlider<S, L, T>.AccessibilityEventSender accessibilityEventSender = this.accessibilityEventSender;
        if (accessibilityEventSender != null) {
            removeCallbacks(accessibilityEventSender);
        }
        this.labelsAreAnimatedIn = false;
        Iterator<TooltipDrawable> it = this.labels.iterator();
        while (it.hasNext()) {
            detachLabelFromContentView(it.next());
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.onScrollChangedListener);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF;
        RectF rectF2;
        if (this.dirtyConfig) {
            validateConfigurationIfDirty();
            updateTicksCoordinates();
        }
        super.onDraw(canvas);
        int calculateTrackCenter = calculateTrackCenter();
        drawInactiveTracks(canvas, this.trackWidth, calculateTrackCenter);
        drawActiveTracks(canvas, this.trackWidth, calculateTrackCenter);
        if (isRtl() || isVertical()) {
            rectF = this.activeTrackRect;
            rectF2 = this.inactiveTrackLeftRect;
        } else {
            rectF = this.activeTrackRect;
            rectF2 = this.inactiveTrackRightRect;
        }
        drawTrackIcons(canvas, rectF, rectF2);
        maybeDrawTicks(canvas);
        maybeDrawStopIndicator(canvas, calculateTrackCenter);
        if ((this.thumbIsPressed || isFocused()) && isEnabled()) {
            maybeDrawCompatHalo(canvas, this.trackWidth, calculateTrackCenter);
        }
        updateLabels();
        drawThumbs(canvas, this.trackWidth, calculateTrackCenter);
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i2, Rect rect) {
        super.onFocusChanged(z, i2, rect);
        if (!z) {
            resetThumbWidth();
            this.activeThumbIdx = -1;
            this.accessibilityHelper.clearKeyboardFocusForVirtualView(this.focusedThumbIdx);
        } else {
            if (this.activeThumbIdx == -1) {
                focusThumbOnFocusGained(i2);
                this.activeThumbIdx = this.focusedThumbIdx;
            }
            resetThumbWidth();
            updateThumbWidthWhenPressed();
            this.accessibilityHelper.requestKeyboardFocusForVirtualView(this.focusedThumbIdx);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (isEnabled()) {
            this.activeThumbIdx = this.focusedThumbIdx;
            this.isLongPress |= keyEvent.isLongPress();
            Float calculateIncrementForKey = calculateIncrementForKey(i2);
            if (calculateIncrementForKey != null) {
                if (!snapActiveThumbToValue(calculateIncrementForKey.floatValue() + this.values.get(this.activeThumbIdx).floatValue())) {
                    return true;
                }
                updateHaloHotspot();
                postInvalidate();
                return true;
            }
            if (i2 == 61) {
                resetThumbWidth();
                if (keyEvent.hasNoModifiers()) {
                    return moveFocus(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return moveFocus(-1);
                }
                return false;
            }
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i2, KeyEvent keyEvent) {
        this.isLongPress = false;
        return super.onKeyUp(i2, keyEvent);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        Rect rect = this.viewRect;
        rect.left = 0;
        rect.top = 0;
        rect.right = i4 - i2;
        rect.bottom = i5 - i3;
        if (!this.exclusionRects.contains(rect)) {
            this.exclusionRects.add(this.viewRect);
        }
        List<Rect> list = this.exclusionRects;
        u53 u53Var = i63.f7043;
        e63.m5083(this, list);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.widgetThickness + ((this.labelBehavior == 1 || shouldAlwaysShowLabel()) ? this.labels.get(0).getIntrinsicHeight() : 0), 1073741824);
        if (isVertical()) {
            super.onMeasure(makeMeasureSpec, i3);
        } else {
            super.onMeasure(i2, makeMeasureSpec);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.valueFrom = sliderState.valueFrom;
        this.valueTo = sliderState.valueTo;
        setValuesInternal(sliderState.values);
        this.stepSize = sliderState.stepSize;
        if (sliderState.hasFocus) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.valueFrom = this.valueFrom;
        sliderState.valueTo = this.valueTo;
        sliderState.values = new ArrayList<>(this.values);
        sliderState.stepSize = this.stepSize;
        sliderState.hasFocus = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        if (isVertical()) {
            i2 = i3;
        }
        updateTrackWidth(i2);
        updateHaloHotspot();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x009d, code lost:
    
        if (pickActiveThumb() == false) goto L67;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        float y = isVertical() ? motionEvent.getY() : motionEvent.getX();
        float x = isVertical() ? motionEvent.getX() : motionEvent.getY();
        float f = (y - this.trackSidePadding) / this.trackWidth;
        this.touchPosition = f;
        float max = Math.max(0.0f, f);
        this.touchPosition = max;
        this.touchPosition = Math.min(1.0f, max);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.touchDownAxis1 = y;
            this.touchDownAxis2 = x;
            this.previousDownTouchEventValues.clear();
            this.previousDownTouchEventValues = getValues();
            if ((isVertical() || !isPotentialVerticalScroll(motionEvent)) && (!isVertical() || !isPotentialHorizontalScroll(motionEvent))) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (pickActiveThumb()) {
                    requestFocus();
                    this.thumbIsPressed = true;
                    updateThumbWidthWhenPressed();
                    onStartTrackingTouch();
                }
            }
            setPressed(this.thumbIsPressed);
            this.lastEvent = MotionEvent.obtain(motionEvent);
            return true;
        }
        if (actionMasked == 1) {
            this.thumbIsPressed = false;
            MotionEvent motionEvent2 = this.lastEvent;
            if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.lastEvent.getX() - motionEvent.getX()) <= this.scaledTouchSlop && Math.abs(this.lastEvent.getY() - motionEvent.getY()) <= this.scaledTouchSlop && pickActiveThumb()) {
                onStartTrackingTouch();
            }
            if (this.activeThumbIdx != -1) {
                snapTouchPosition();
            }
            invalidate();
            setPressed(this.thumbIsPressed);
            this.lastEvent = MotionEvent.obtain(motionEvent);
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                this.thumbIsPressed = false;
                snapThumbToPreviousDownTouchEventValue();
            }
        } else if (!this.thumbIsPressed) {
            if (!isVertical() && isPotentialVerticalScroll(motionEvent) && Math.abs(y - this.touchDownAxis1) < this.scaledTouchSlop) {
                return false;
            }
            if (isVertical() && isPotentialHorizontalScroll(motionEvent) && Math.abs(x - this.touchDownAxis2) < this.scaledTouchSlop * TOUCH_SLOP_RATIO) {
                return false;
            }
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        setPressed(this.thumbIsPressed);
        this.lastEvent = MotionEvent.obtain(motionEvent);
        return true;
        updateHaloHotspot();
        resetThumbWidth();
        this.activeThumbIdx = -1;
        onStopTrackingTouch();
        invalidate();
        setPressed(this.thumbIsPressed);
        this.lastEvent = MotionEvent.obtain(motionEvent);
        return true;
        snapTouchPosition();
        updateHaloHotspot();
        invalidate();
        setPressed(this.thumbIsPressed);
        this.lastEvent = MotionEvent.obtain(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        this.thisAndAncestorsVisible = z;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i2) {
        ViewOverlay contentViewOverlay;
        super.onVisibilityChanged(view, i2);
        if (i2 == 0 || (contentViewOverlay = getContentViewOverlay()) == null) {
            return;
        }
        Iterator<TooltipDrawable> it = this.labels.iterator();
        while (it.hasNext()) {
            contentViewOverlay.remove(it.next());
        }
    }

    public boolean pickActiveThumb() {
        if (this.activeThumbIdx != -1) {
            return true;
        }
        float valueOfTouchPositionAbsolute = getValueOfTouchPositionAbsolute();
        float valueToX = valueToX(valueOfTouchPositionAbsolute);
        this.activeThumbIdx = 0;
        float abs = Math.abs(this.values.get(0).floatValue() - valueOfTouchPositionAbsolute);
        for (int i2 = 1; i2 < this.values.size(); i2++) {
            float abs2 = Math.abs(this.values.get(i2).floatValue() - valueOfTouchPositionAbsolute);
            float valueToX2 = valueToX(this.values.get(i2).floatValue());
            if (Float.compare(abs2, abs) > 0) {
                break;
            }
            boolean z = isRtl() || isVertical() ? valueToX2 - valueToX > 0.0f : valueToX2 - valueToX < 0.0f;
            if (Float.compare(abs2, abs) >= 0) {
                if (Float.compare(abs2, abs) != 0) {
                    continue;
                } else {
                    if (Math.abs(valueToX2 - valueToX) < this.scaledTouchSlop) {
                        this.activeThumbIdx = -1;
                        break;
                    }
                    if (!z) {
                    }
                }
            }
            this.activeThumbIdx = i2;
            abs = abs2;
        }
        if (this.activeThumbIdx != -1) {
            return true;
        }
        return false;
    }

    public void removeOnChangeListener(L l) {
        this.changeListeners.remove(l);
    }

    public void removeOnSliderTouchListener(T t) {
        this.touchListeners.remove(t);
    }

    public void scheduleTooltipTimeout() {
        removeCallbacks(this.resetActiveThumbIndex);
        postDelayed(this.resetActiveThumbIndex, this.tooltipTimeoutMillis);
    }

    public void setActiveThumbIndex(int i2) {
        this.activeThumbIdx = i2;
    }

    public void setCentered(boolean z) {
        if (this.centered != z) {
            this.centered = z;
            float f = this.valueFrom;
            if (z) {
                setValues(Float.valueOf((f + this.valueTo) / 2.0f));
            } else {
                setValues(Float.valueOf(f));
            }
            updateWidgetLayout(true);
        }
    }

    public void setContinuousModeTickCount(int i2) {
        if (i2 < 0) {
            jk.m6316(f30.m5269(i2, "The continuousModeTickCount(", ") must be greater than or equal to 0"));
        } else if (this.continuousModeTickCount != i2) {
            this.continuousModeTickCount = i2;
            this.dirtyConfig = true;
            postInvalidate();
        }
    }

    public void setCustomThumbDrawable(int i2) {
        setCustomThumbDrawable(getResources().getDrawable(i2));
    }

    public void setCustomThumbDrawable(Drawable drawable) {
        this.customThumbDrawable = initializeCustomThumbDrawable(drawable);
        this.customThumbDrawablesForValues.clear();
        postInvalidate();
    }

    public void setCustomThumbDrawablesForValues(int... iArr) {
        int length = iArr.length;
        Drawable[] drawableArr = new Drawable[length];
        for (int i2 = 0; i2 < length; i2++) {
            drawableArr[i2] = getResources().getDrawable(iArr[i2]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    public void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.customThumbDrawable = null;
        this.customThumbDrawablesForValues = new ArrayList();
        for (Drawable drawable : drawableArr) {
            this.customThumbDrawablesForValues.add(initializeCustomThumbDrawable(drawable));
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i2) {
        if (i2 < 0 || i2 >= this.values.size()) {
            jk.m6316("index out of range");
            return;
        }
        this.focusedThumbIdx = i2;
        this.accessibilityHelper.requestKeyboardFocusForVirtualView(i2);
        postInvalidate();
    }

    public void setHaloRadius(int i2) {
        if (i2 != this.haloRadius) {
            this.haloRadius = i2;
            RippleDrawable backgroundRipple = getBackgroundRipple();
            if (shouldDrawCompatHalo() || backgroundRipple == null) {
                postInvalidate();
            } else {
                DrawableUtils.setRippleDrawableRadius(backgroundRipple, this.haloRadius);
            }
        }
    }

    public void setHaloRadiusResource(int i2) {
        setHaloRadius(getResources().getDimensionPixelSize(i2));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.haloColor)) {
            return;
        }
        this.haloColor = colorStateList;
        RippleDrawable backgroundRipple = getBackgroundRipple();
        if (!shouldDrawCompatHalo() && backgroundRipple != null) {
            backgroundRipple.setColor(colorStateList);
            return;
        }
        this.haloPaint.setColor(getColorForState(colorStateList));
        this.haloPaint.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i2) {
        if (this.labelBehavior != i2) {
            this.labelBehavior = i2;
            updateWidgetLayout(true);
        }
    }

    public void setLabelFormatter(LabelFormatter labelFormatter) {
        this.formatter = labelFormatter;
    }

    public void setOrientation(int i2) {
        if (this.widgetOrientation != i2) {
            this.widgetOrientation = i2;
            updateWidgetLayout(true);
        }
    }

    public void setSeparationUnit(int i2) {
        this.separationUnit = i2;
        this.dirtyConfig = true;
        postInvalidate();
    }

    public void setStepSize(float f) {
        if (f >= 0.0f) {
            if (this.stepSize != f) {
                this.stepSize = f;
                this.dirtyConfig = true;
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The stepSize(" + f + ") must be 0, or a factor of the valueFrom(" + this.valueFrom + ")-valueTo(" + this.valueTo + ") range");
    }

    public void setThumbElevation(float f) {
        if (f != this.thumbElevation) {
            this.thumbElevation = f;
            for (int i2 = 0; i2 < this.defaultThumbDrawables.size(); i2++) {
                this.defaultThumbDrawables.get(i2).setElevation(this.thumbElevation);
            }
        }
    }

    public void setThumbElevationResource(int i2) {
        setThumbElevation(getResources().getDimension(i2));
    }

    public void setThumbHeight(int i2) {
        if (i2 != this.thumbHeight) {
            this.thumbHeight = i2;
            for (int i3 = 0; i3 < this.defaultThumbDrawables.size(); i3++) {
                this.defaultThumbDrawables.get(i3).setBounds(0, 0, this.thumbWidth, this.thumbHeight);
            }
            Drawable drawable = this.customThumbDrawable;
            if (drawable != null) {
                adjustCustomThumbDrawableBounds(drawable);
            }
            Iterator<Drawable> it = this.customThumbDrawablesForValues.iterator();
            while (it.hasNext()) {
                adjustCustomThumbDrawableBounds(it.next());
            }
            updateWidgetLayout(false);
        }
    }

    public void setThumbHeightResource(int i2) {
        setThumbHeight(getResources().getDimensionPixelSize(i2));
    }

    public void setThumbRadius(int i2) {
        int i3 = i2 << 1;
        setThumbWidth(i3);
        setThumbHeight(i3);
    }

    public void setThumbRadiusResource(int i2) {
        setThumbRadius(getResources().getDimensionPixelSize(i2));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        if (colorStateList != this.thumbStrokeColor) {
            this.thumbStrokeColor = colorStateList;
            for (int i2 = 0; i2 < this.defaultThumbDrawables.size(); i2++) {
                this.defaultThumbDrawables.get(i2).setStrokeColor(colorStateList);
            }
            postInvalidate();
        }
    }

    public void setThumbStrokeColorResource(int i2) {
        if (i2 != 0) {
            setThumbStrokeColor(ContextCompat.getColorStateList(getContext(), i2));
        }
    }

    public void setThumbStrokeWidth(float f) {
        if (f != this.thumbStrokeWidth) {
            this.thumbStrokeWidth = f;
            for (int i2 = 0; i2 < this.defaultThumbDrawables.size(); i2++) {
                this.defaultThumbDrawables.get(i2).setStrokeWidth(f);
            }
            postInvalidate();
        }
    }

    public void setThumbStrokeWidthResource(int i2) {
        if (i2 != 0) {
            setThumbStrokeWidth(getResources().getDimension(i2));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.thumbTintList)) {
            return;
        }
        this.thumbTintList = colorStateList;
        for (int i2 = 0; i2 < this.defaultThumbDrawables.size(); i2++) {
            this.defaultThumbDrawables.get(i2).setFillColor(this.thumbTintList);
        }
        invalidate();
    }

    public void setThumbTrackGapSize(int i2) {
        if (this.thumbTrackGapSize != i2) {
            this.thumbTrackGapSize = i2;
            invalidate();
        }
    }

    public void setThumbWidth(int i2) {
        if (i2 != this.thumbWidth) {
            this.thumbWidth = i2;
            Drawable drawable = this.customThumbDrawable;
            if (drawable != null) {
                adjustCustomThumbDrawableBounds(i2, drawable);
            }
            for (int i3 = 0; i3 < this.customThumbDrawablesForValues.size(); i3++) {
                adjustCustomThumbDrawableBounds(i2, this.customThumbDrawablesForValues.get(i3));
            }
            setThumbSize(i2, -1, null);
        }
    }

    public void setThumbWidthResource(int i2) {
        setThumbWidth(getResources().getDimensionPixelSize(i2));
    }

    public void setTickActiveRadius(int i2) {
        if (this.tickActiveRadius != i2) {
            this.tickActiveRadius = i2;
            this.activeTicksPaint.setStrokeWidth(i2 << 1);
            updateWidgetLayout(false);
        }
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.tickColorActive)) {
            return;
        }
        this.tickColorActive = colorStateList;
        this.activeTicksPaint.setColor(getColorForState(colorStateList));
        invalidate();
    }

    public void setTickInactiveRadius(int i2) {
        if (this.tickInactiveRadius != i2) {
            this.tickInactiveRadius = i2;
            this.inactiveTicksPaint.setStrokeWidth(i2 << 1);
            updateWidgetLayout(false);
        }
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.tickColorInactive)) {
            return;
        }
        this.tickColorInactive = colorStateList;
        this.inactiveTicksPaint.setColor(getColorForState(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisibilityMode(int i2) {
        if (this.tickVisibilityMode != i2) {
            this.tickVisibilityMode = i2;
            postInvalidate();
        }
    }

    public void setTickVisible(boolean z) {
        setTickVisibilityMode(convertToTickVisibilityMode(z));
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.trackColorActive)) {
            return;
        }
        this.trackColorActive = colorStateList;
        this.activeTrackPaint.setColor(getColorForState(colorStateList));
        invalidate();
    }

    public void setTrackCornerSize(int i2) {
        if (this.trackCornerSize != i2) {
            this.trackCornerSize = i2;
            invalidate();
        }
    }

    public void setTrackHeight(int i2) {
        if (this.trackThickness != i2) {
            this.trackThickness = i2;
            invalidateTrack();
            updateWidgetLayout(false);
        }
    }

    public void setTrackIconActiveColor(ColorStateList colorStateList) {
        if (colorStateList != this.trackIconActiveColor) {
            this.trackIconActiveColor = colorStateList;
            updateTrackIconActiveStart();
            updateTrackIconActiveEnd();
            invalidate();
        }
    }

    public void setTrackIconActiveEnd(int i2) {
        setTrackIconActiveEnd(i2 != 0 ? qe3.m8512(getContext(), i2) : null);
    }

    public void setTrackIconActiveEnd(Drawable drawable) {
        if (drawable != this.trackIconActiveEnd) {
            this.trackIconActiveEnd = drawable;
            this.trackIconActiveEndMutated = false;
            updateTrackIconActiveEnd();
            invalidate();
        }
    }

    public void setTrackIconActiveStart(int i2) {
        setTrackIconActiveStart(i2 != 0 ? qe3.m8512(getContext(), i2) : null);
    }

    public void setTrackIconActiveStart(Drawable drawable) {
        if (drawable != this.trackIconActiveStart) {
            this.trackIconActiveStart = drawable;
            this.trackIconActiveStartMutated = false;
            updateTrackIconActiveStart();
            invalidate();
        }
    }

    public void setTrackIconInactiveColor(ColorStateList colorStateList) {
        if (colorStateList != this.trackIconInactiveColor) {
            this.trackIconInactiveColor = colorStateList;
            updateTrackIconInactiveStart();
            updateTrackIconInactiveEnd();
            invalidate();
        }
    }

    public void setTrackIconInactiveEnd(int i2) {
        setTrackIconInactiveEnd(i2 != 0 ? qe3.m8512(getContext(), i2) : null);
    }

    public void setTrackIconInactiveEnd(Drawable drawable) {
        if (drawable != this.trackIconInactiveEnd) {
            this.trackIconInactiveEnd = drawable;
            this.trackIconInactiveEndMutated = false;
            updateTrackIconInactiveEnd();
            invalidate();
        }
    }

    public void setTrackIconInactiveStart(int i2) {
        setTrackIconInactiveStart(i2 != 0 ? qe3.m8512(getContext(), i2) : null);
    }

    public void setTrackIconInactiveStart(Drawable drawable) {
        if (drawable != this.trackIconInactiveStart) {
            this.trackIconInactiveStart = drawable;
            this.trackIconInactiveStartMutated = false;
            updateTrackIconInactiveStart();
            invalidate();
        }
    }

    public void setTrackIconSize(int i2) {
        if (this.trackIconSize != i2) {
            this.trackIconSize = i2;
            invalidate();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.trackColorInactive)) {
            return;
        }
        this.trackColorInactive = colorStateList;
        this.inactiveTrackPaint.setColor(getColorForState(colorStateList));
        invalidate();
    }

    public void setTrackInsideCornerSize(int i2) {
        if (this.trackInsideCornerSize != i2) {
            this.trackInsideCornerSize = i2;
            invalidate();
        }
    }

    public void setTrackStopIndicatorSize(int i2) {
        if (this.trackStopIndicatorSize != i2) {
            this.trackStopIndicatorSize = i2;
            this.stopIndicatorPaint.setStrokeWidth(i2);
            invalidate();
        }
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.valueFrom = f;
        this.dirtyConfig = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.valueTo = f;
        this.dirtyConfig = true;
        postInvalidate();
    }

    public void setValues(List<Float> list) {
        setValuesInternal(new ArrayList<>(list));
    }

    public void setValues(Float... fArr) {
        ArrayList<Float> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
    }

    public void updateBoundsForVirtualViewId(int i2, Rect rect) {
        int normalizeValue = this.trackSidePadding + ((int) (normalizeValue(getValues().get(i2).floatValue()) * this.trackWidth));
        int calculateTrackCenter = calculateTrackCenter();
        int max = Math.max(this.minTouchTargetSize, this.accessibilityMinTouchTargetSize) / 2;
        int max2 = Math.max(this.thumbWidth / 2, max);
        int max3 = Math.max(this.thumbHeight / 2, max);
        RectF rectF = new RectF(normalizeValue - max2, calculateTrackCenter - max3, normalizeValue + max2, calculateTrackCenter + max3);
        if (isVertical()) {
            this.rotationMatrix.mapRect(rectF);
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
