package com.rengwuxian.materialedittext;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.flexbox.FlexItem;
import i.b23;
import i.d43;
import i.f1;
import i.g02;
import i.ic1;
import i.jc1;
import i.mw;
import i.o9;
import i.ti1;
import i.vs1;
import i.yq1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MaterialEditText extends AppCompatEditText {
    public static final int FLOATING_LABEL_HIGHLIGHT = 2;
    public static final int FLOATING_LABEL_NONE = 0;
    public static final int FLOATING_LABEL_NORMAL = 1;
    private Typeface accentTypeface;
    private boolean autoValidate;
    private int baseColor;
    private int bottomEllipsisSize;
    private float bottomLines;
    yq1 bottomLinesAnimator;
    private int bottomSpacing;
    private int bottomTextSize;
    private boolean charactersCountValid;
    private boolean checkCharactersCountAtBeginning;
    private Bitmap[] clearButtonBitmaps;
    private boolean clearButtonClicking;
    private boolean clearButtonTouched;
    private float currentBottomLines;
    private int errorColor;
    private int extraPaddingBottom;
    private int extraPaddingLeft;
    private int extraPaddingRight;
    private int extraPaddingTop;
    private boolean firstShown;
    private boolean floatingLabelAlwaysShown;
    private boolean floatingLabelAnimating;
    private boolean floatingLabelEnabled;
    private float floatingLabelFraction;
    private int floatingLabelPadding;
    private boolean floatingLabelShown;
    private CharSequence floatingLabelText;
    private int floatingLabelTextColor;
    private int floatingLabelTextSize;
    private o9 focusEvaluator;
    private float focusFraction;
    private String helperText;
    private boolean helperTextAlwaysShown;
    private int helperTextColor;
    private boolean hideUnderline;
    private boolean highlightExtension;
    private boolean highlightFloatingLabel;
    private Bitmap[] iconLeftBitmaps;
    private int iconOuterHeight;
    private int iconOuterWidth;
    private int iconPadding;
    private int iconPaddingTop;
    private Bitmap[] iconRightBitmaps;
    private int iconSize;
    View.OnFocusChangeListener innerFocusChangeListener;
    private int innerPaddingBottom;
    private int innerPaddingLeft;
    private int innerPaddingRight;
    private int innerPaddingTop;
    yq1 labelAnimator;
    yq1 labelFocusAnimator;
    private ic1 lengthChecker;
    private ForegroundColorSpan mForegroundColorSpan;
    private StyleSpan mStyleSpan;
    private TextWatcher mTextWatcher;
    private int maxCharacters;
    private int minBottomLines;
    private int minBottomTextLines;
    private int minCharacters;
    View.OnFocusChangeListener outerFocusChangeListener;
    Paint paint;
    private int primaryColor;
    private boolean programmaticChange;
    private boolean showClearButton;
    private boolean singleLineEllipsis;
    private String tempErrorText;
    private ColorStateList textColorHintStateList;
    private ColorStateList textColorStateList;
    StaticLayout textLayout;
    TextPaint textPaint;
    private Typeface typeface;
    private int underlineColor;
    private boolean validateOnFocusLost;
    private List<jc1> validators;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, i.o9] */
    public MaterialEditText(Context context) {
        super(context);
        this.helperTextColor = -1;
        this.focusEvaluator = new Object();
        this.paint = new Paint(1);
        this.textPaint = new TextPaint(1);
        this.highlightExtension = false;
        this.programmaticChange = false;
        this.mTextWatcher = new ti1(this, 0);
        this.mStyleSpan = new StyleSpan(1);
        m3282(context, null);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, i.o9] */
    public MaterialEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.helperTextColor = -1;
        this.focusEvaluator = new Object();
        this.paint = new Paint(1);
        this.textPaint = new TextPaint(1);
        this.highlightExtension = false;
        this.programmaticChange = false;
        this.mTextWatcher = new ti1(this, 0);
        this.mStyleSpan = new StyleSpan(1);
        m3282(context, attributeSet);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, i.o9] */
    public MaterialEditText(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.helperTextColor = -1;
        this.focusEvaluator = new Object();
        this.paint = new Paint(1);
        this.textPaint = new TextPaint(1);
        this.highlightExtension = false;
        this.programmaticChange = false;
        this.mTextWatcher = new ti1(this, 0);
        this.mStyleSpan = new StyleSpan(1);
        m3282(context, attributeSet);
    }

    private int getBottomEllipsisWidth() {
        if (!this.singleLineEllipsis) {
            return 0;
        }
        return m3281(4) + (this.bottomEllipsisSize * 5);
    }

    private int getButtonsCount() {
        return isShowClearButton() ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public yq1 getLabelAnimator() {
        yq1 yq1Var = this.labelAnimator;
        if (yq1Var == null) {
            yq1Var = yq1.m10175(this, "floatingLabelFraction", 0.0f, 1.0f);
            this.labelAnimator = yq1Var;
        }
        yq1Var.m10176(this.floatingLabelAnimating ? 300L : 0L);
        return this.labelAnimator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public yq1 getLabelFocusAnimator() {
        yq1 yq1Var = this.labelFocusAnimator;
        if (yq1Var != null) {
            return yq1Var;
        }
        yq1 m10175 = yq1.m10175(this, "focusFraction", 0.0f, 1.0f);
        this.labelFocusAnimator = m10175;
        return m10175;
    }

    private void setFloatingLabelInternal(int i2) {
        if (i2 == 1) {
            this.floatingLabelEnabled = true;
        } else {
            if (i2 == 2) {
                this.floatingLabelEnabled = true;
                this.highlightFloatingLabel = true;
                return;
            }
            this.floatingLabelEnabled = false;
        }
        this.highlightFloatingLabel = false;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static boolean m3270(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public MaterialEditText addValidator(jc1 jc1Var) {
        if (this.validators == null) {
            this.validators = new ArrayList();
        }
        this.validators.add(jc1Var);
        return this;
    }

    public void clearValidators() {
        List<jc1> list = this.validators;
        if (list != null) {
            list.clear();
        }
    }

    public Typeface getAccentTypeface() {
        return this.accentTypeface;
    }

    public int getBaseColor() {
        return this.baseColor;
    }

    public int getBottomTextSize() {
        return this.bottomTextSize;
    }

    public float getCurrentBottomLines() {
        return this.currentBottomLines;
    }

    @Override // android.widget.TextView
    public CharSequence getError() {
        return this.tempErrorText;
    }

    public int getErrorColor() {
        return this.errorColor;
    }

    public float getFloatingLabelFraction() {
        return this.floatingLabelFraction;
    }

    public int getFloatingLabelPadding() {
        return this.floatingLabelPadding;
    }

    public CharSequence getFloatingLabelText() {
        return this.floatingLabelText;
    }

    public int getFloatingLabelTextColor() {
        return this.floatingLabelTextColor;
    }

    public int getFloatingLabelTextSize() {
        return this.floatingLabelTextSize;
    }

    public float getFocusFraction() {
        return this.focusFraction;
    }

    public String getHelperText() {
        return this.helperText;
    }

    public int getHelperTextColor() {
        return this.helperTextColor;
    }

    public int getInnerPaddingBottom() {
        return this.innerPaddingBottom;
    }

    public int getInnerPaddingLeft() {
        return this.innerPaddingLeft;
    }

    public int getInnerPaddingRight() {
        return this.innerPaddingRight;
    }

    public int getInnerPaddingTop() {
        return this.innerPaddingTop;
    }

    public int getMaxCharacters() {
        return this.maxCharacters;
    }

    public int getMinBottomTextLines() {
        return this.minBottomTextLines;
    }

    public int getMinCharacters() {
        return this.minCharacters;
    }

    public int getPrimaryColor() {
        return this.primaryColor;
    }

    public int getUnderlineColor() {
        return this.underlineColor;
    }

    public List<jc1> getValidators() {
        return this.validators;
    }

    public boolean hasValidators() {
        List<jc1> list = this.validators;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public void highlightExtension() {
        if (!this.highlightExtension || this.mForegroundColorSpan == null) {
            return;
        }
        try {
            Editable text = getText();
            if (text != null) {
                text.removeSpan(this.mStyleSpan);
                text.removeSpan(this.mForegroundColorSpan);
                int lastIndexOf = lastIndexOf(text, '.');
                if (lastIndexOf != -1) {
                    text.setSpan(this.mForegroundColorSpan, lastIndexOf, text.length(), 0);
                    text.setSpan(this.mStyleSpan, lastIndexOf, text.length(), 0);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public boolean isAutoValidate() {
        return this.autoValidate;
    }

    public boolean isCharactersCountValid() {
        return this.charactersCountValid;
    }

    public boolean isFloatingLabelAlwaysShown() {
        return this.floatingLabelAlwaysShown;
    }

    public boolean isFloatingLabelAnimating() {
        return this.floatingLabelAnimating;
    }

    public boolean isHelperTextAlwaysShown() {
        return this.helperTextAlwaysShown;
    }

    public boolean isHideUnderline() {
        return this.hideUnderline;
    }

    public boolean isProgrammaticChange() {
        return this.programmaticChange;
    }

    public boolean isShowClearButton() {
        return this.showClearButton;
    }

    public boolean isValid(String str) {
        if (str == null) {
            return false;
        }
        return Pattern.compile(str).matcher(getText()).matches();
    }

    public boolean isValidateOnFocusLost() {
        return this.validateOnFocusLost;
    }

    public int lastIndexOf(Editable editable, char c) {
        try {
            for (int length = editable.length() - 1; length >= 0; length--) {
                if (editable.charAt(length) == c) {
                    return length;
                }
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.firstShown) {
            return;
        }
        this.firstShown = true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int i2;
        float f;
        float f2;
        float f3;
        float f4;
        int m3281;
        Canvas canvas2 = canvas;
        int i3 = 0;
        int scrollX = getScrollX() + (this.iconLeftBitmaps == null ? 0 : this.iconOuterWidth + this.iconPadding);
        int scrollX2 = getScrollX() + (this.iconRightBitmaps == null ? getWidth() : (getWidth() - this.iconOuterWidth) - this.iconPadding);
        int height = ((getHeight() + getScrollY()) - getPaddingBottom()) + this.iconPaddingTop;
        this.paint.setAlpha(255);
        Bitmap[] bitmapArr = this.iconLeftBitmaps;
        if (bitmapArr != null) {
            Bitmap bitmap = bitmapArr[!m3277() ? (char) 3 : !isEnabled() ? (char) 2 : hasFocus() ? (char) 1 : (char) 0];
            int i4 = scrollX - this.iconPadding;
            int i5 = this.iconOuterWidth;
            int width = ((i5 - bitmap.getWidth()) / 2) + (i4 - i5);
            int i6 = this.bottomSpacing + height;
            int i7 = this.iconOuterHeight;
            canvas2.drawBitmap(bitmap, width, ((i7 - bitmap.getHeight()) / 2) + (i6 - i7), this.paint);
        }
        Bitmap[] bitmapArr2 = this.iconRightBitmaps;
        if (bitmapArr2 != null) {
            Bitmap bitmap2 = bitmapArr2[!m3277() ? (char) 3 : !isEnabled() ? (char) 2 : hasFocus() ? (char) 1 : (char) 0];
            int width2 = ((this.iconOuterWidth - bitmap2.getWidth()) / 2) + this.iconPadding + scrollX2;
            int i8 = this.bottomSpacing + height;
            int i9 = this.iconOuterHeight;
            canvas2.drawBitmap(bitmap2, width2, ((i9 - bitmap2.getHeight()) / 2) + (i8 - i9), this.paint);
        }
        if (hasFocus() && this.showClearButton && !TextUtils.isEmpty(getText())) {
            this.paint.setAlpha(255);
            int i10 = m3270(getContext()) ? scrollX : scrollX2 - this.iconOuterWidth;
            Bitmap bitmap3 = this.clearButtonBitmaps[0];
            int width3 = ((this.iconOuterWidth - bitmap3.getWidth()) / 2) + i10;
            int i11 = this.bottomSpacing + height;
            int i12 = this.iconOuterHeight;
            canvas2.drawBitmap(bitmap3, width3, ((i12 - bitmap3.getHeight()) / 2) + (i11 - i12), this.paint);
        }
        if (!this.hideUnderline) {
            int i13 = height + this.bottomSpacing;
            if (!m3277()) {
                this.paint.setColor(this.errorColor);
                canvas2.drawRect(scrollX, i13, scrollX2, m3281(2) + i13, this.paint);
            } else if (isEnabled()) {
                boolean hasFocus = hasFocus();
                Paint paint = this.paint;
                if (hasFocus) {
                    paint.setColor(this.primaryColor);
                    f2 = scrollX;
                    f3 = i13;
                    f4 = scrollX2;
                    m3281 = m3281(2);
                } else {
                    int i14 = this.underlineColor;
                    if (i14 == 0) {
                        i14 = (this.baseColor & FlexItem.MAX_SIZE) | 503316480;
                    }
                    paint.setColor(i14);
                    f2 = scrollX;
                    f3 = i13;
                    f4 = scrollX2;
                    m3281 = m3281(1);
                }
                canvas2 = canvas;
                canvas2.drawRect(f2, f3, f4, m3281 + i13, this.paint);
                height = i13;
            } else {
                Paint paint2 = this.paint;
                int i15 = this.underlineColor;
                if (i15 == 0) {
                    i15 = (this.baseColor & FlexItem.MAX_SIZE) | 1140850688;
                }
                paint2.setColor(i15);
                float m32812 = m3281(1);
                float f5 = 0.0f;
                while (f5 < getWidth()) {
                    float f6 = scrollX + f5;
                    float f7 = m32812;
                    canvas.drawRect(f6, i13, f6 + m32812, m3281(1) + i13, this.paint);
                    f5 = (3.0f * f7) + f5;
                    m32812 = f7;
                }
            }
            canvas2 = canvas;
            height = i13;
        }
        this.textPaint.setTextSize(this.bottomTextSize);
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        float f8 = fontMetrics.ascent;
        float f9 = fontMetrics.descent;
        float f10 = (-f8) - f9;
        float f11 = this.bottomTextSize + f8 + f9;
        if ((hasFocus() && (this.minCharacters > 0 || this.maxCharacters > 0)) || !isCharactersCountValid()) {
            this.textPaint.setColor(isCharactersCountValid() ? (this.baseColor & FlexItem.MAX_SIZE) | 1140850688 : this.errorColor);
            String m3284 = m3284(getContext());
            canvas2.drawText(m3284, m3270(getContext()) ? scrollX : scrollX2 - this.textPaint.measureText(m3284), this.bottomSpacing + height + f10, this.textPaint);
        }
        if (this.textLayout != null && (this.tempErrorText != null || ((this.helperTextAlwaysShown || hasFocus()) && !TextUtils.isEmpty(this.helperText)))) {
            TextPaint textPaint = this.textPaint;
            if (this.tempErrorText != null) {
                i2 = this.errorColor;
            } else {
                i2 = this.helperTextColor;
                if (i2 == -1) {
                    i2 = (this.baseColor & FlexItem.MAX_SIZE) | 1140850688;
                }
            }
            textPaint.setColor(i2);
            canvas2.save();
            if (m3270(getContext())) {
                f = scrollX2 - this.textLayout.getWidth();
            } else {
                Context context = getContext();
                if (!m3270(context)) {
                    i3 = getBottomEllipsisWidth();
                } else if (this.minCharacters > 0 || this.maxCharacters > 0) {
                    i3 = (int) this.textPaint.measureText(m3284(context));
                }
                f = i3 + scrollX;
            }
            canvas2.translate(f, (this.bottomSpacing + height) - f11);
            this.textLayout.draw(canvas2);
            canvas2.restore();
        }
        if (this.floatingLabelEnabled && !TextUtils.isEmpty(this.floatingLabelText)) {
            this.textPaint.setTextSize(this.floatingLabelTextSize);
            TextPaint textPaint2 = this.textPaint;
            o9 o9Var = this.focusEvaluator;
            float f12 = this.focusFraction;
            int i16 = this.floatingLabelTextColor;
            if (i16 == -1) {
                i16 = (16777215 & this.baseColor) | 1140850688;
            }
            textPaint2.setColor(((Integer) o9Var.mo3847(f12, Integer.valueOf(i16), Integer.valueOf(this.primaryColor))).intValue());
            float measureText = this.textPaint.measureText(this.floatingLabelText.toString());
            int width4 = ((getGravity() & 5) == 5 || m3270(getContext())) ? (int) (scrollX2 - measureText) : (getGravity() & 3) == 3 ? scrollX : ((int) (((((getWidth() - getInnerPaddingLeft()) - getInnerPaddingRight()) - measureText) / 2.0f) + getInnerPaddingLeft())) + scrollX;
            int scrollY = (int) ((((this.innerPaddingTop + this.floatingLabelTextSize) + r6) - (this.floatingLabelPadding * (this.floatingLabelAlwaysShown ? 1.0f : this.floatingLabelFraction))) + getScrollY());
            this.textPaint.setAlpha((int) (((this.focusFraction * 0.74f) + 0.26f) * (this.floatingLabelAlwaysShown ? 1.0f : this.floatingLabelFraction) * 255.0f * (this.floatingLabelTextColor == -1 ? Color.alpha(r7) / 256.0f : 1.0f)));
            canvas2.drawText(this.floatingLabelText.toString(), width4, scrollY, this.textPaint);
        }
        if (hasFocus() && this.singleLineEllipsis && getScrollX() != 0) {
            this.paint.setColor(m3277() ? this.primaryColor : this.errorColor);
            float f13 = height + this.bottomSpacing;
            if (m3270(getContext())) {
                scrollX = scrollX2;
            }
            int i17 = m3270(getContext()) ? -1 : 1;
            int i18 = this.bottomEllipsisSize;
            float f14 = ((i17 * i18) / 2) + scrollX;
            float f15 = i18 / 2;
            canvas2.drawCircle(f14, f13 + f15, f15, this.paint);
            int i19 = this.bottomEllipsisSize;
            float f16 = (((i17 * i19) * 5) / 2) + scrollX;
            float f17 = i19 / 2;
            canvas2.drawCircle(f16, f13 + f17, f17, this.paint);
            int i20 = this.bottomEllipsisSize;
            float f18 = (((i17 * i20) * 9) / 2) + scrollX;
            float f19 = i20 / 2;
            canvas2.drawCircle(f18, f13 + f19, f19, this.paint);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!TextUtils.isEmpty(getHint()) || TextUtils.isEmpty(this.floatingLabelText)) {
            return;
        }
        f1 f1Var = new f1(accessibilityNodeInfo);
        f1Var.m5235(this.floatingLabelText);
        f1Var.m5229(TextUtils.isEmpty(getText()));
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z) {
            m3285(getContext());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0099, code lost:
    
        if (r4.clearButtonTouched == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
    
        if (r0 != false) goto L46;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.singleLineEllipsis && getScrollX() > 0 && motionEvent.getAction() == 0 && motionEvent.getX() < m3281(20) && motionEvent.getY() > (getHeight() - this.extraPaddingBottom) - this.innerPaddingBottom && motionEvent.getY() < getHeight() - this.innerPaddingBottom) {
            setSelection(0);
            return false;
        }
        if (hasFocus() && this.showClearButton) {
            int action = motionEvent.getAction();
            if (action == 0) {
                if (m3274(motionEvent)) {
                    this.clearButtonTouched = true;
                    this.clearButtonClicking = true;
                    return true;
                }
                if (this.clearButtonClicking) {
                    this.clearButtonClicking = false;
                }
            } else if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.clearButtonTouched = false;
                        this.clearButtonClicking = false;
                    }
                }
                if (this.clearButtonClicking && !m3274(motionEvent)) {
                    this.clearButtonClicking = false;
                }
            } else {
                if (this.clearButtonClicking) {
                    if (!TextUtils.isEmpty(getText())) {
                        setText((CharSequence) null);
                    }
                    this.clearButtonClicking = false;
                }
                boolean z = this.clearButtonTouched;
                this.clearButtonTouched = false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentTypeface(Typeface typeface) {
        this.accentTypeface = typeface;
        this.textPaint.setTypeface(typeface);
        postInvalidate();
    }

    public void setAutoValidate(boolean z) {
        this.autoValidate = z;
        if (z) {
            validate();
        }
    }

    public void setBaseColor(int i2) {
        if (this.baseColor != i2) {
            this.baseColor = i2;
        }
        m3273(true);
        postInvalidate();
    }

    public void setBottomTextSize(int i2) {
        this.bottomTextSize = i2;
        m3276(getContext());
    }

    public void setCurrentBottomLines(float f) {
        this.currentBottomLines = f;
        m3276(getContext());
    }

    @Override // android.widget.TextView
    public void setError(CharSequence charSequence) {
        this.tempErrorText = charSequence == null ? null : charSequence.toString();
        if (m3285(getContext())) {
            postInvalidate();
        }
    }

    public void setErrorColor(int i2) {
        this.errorColor = i2;
        postInvalidate();
    }

    public void setFloatingLabel(int i2) {
        setFloatingLabelInternal(i2);
        m3276(getContext());
    }

    public void setFloatingLabelAlwaysShown(boolean z) {
        this.floatingLabelAlwaysShown = z;
        invalidate();
    }

    public void setFloatingLabelAnimating(boolean z) {
        this.floatingLabelAnimating = z;
    }

    public void setFloatingLabelFraction(float f) {
        this.floatingLabelFraction = f;
        invalidate();
    }

    public void setFloatingLabelPadding(int i2) {
        this.floatingLabelPadding = i2;
        postInvalidate();
    }

    public void setFloatingLabelText(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getHint();
        }
        this.floatingLabelText = charSequence;
        postInvalidate();
    }

    public void setFloatingLabelTextColor(int i2) {
        this.floatingLabelTextColor = i2;
        postInvalidate();
    }

    public void setFloatingLabelTextSize(int i2) {
        this.floatingLabelTextSize = i2;
        m3276(getContext());
    }

    public void setFocusFraction(float f) {
        this.focusFraction = f;
        invalidate();
    }

    public void setHelperText(CharSequence charSequence) {
        this.helperText = charSequence == null ? null : charSequence.toString();
        if (m3285(getContext())) {
            postInvalidate();
        }
    }

    public void setHelperTextAlwaysShown(boolean z) {
        this.helperTextAlwaysShown = z;
        invalidate();
    }

    public void setHelperTextColor(int i2) {
        this.helperTextColor = i2;
        postInvalidate();
    }

    public void setHideUnderline(boolean z) {
        this.hideUnderline = z;
        m3276(getContext());
        postInvalidate();
    }

    public void setIconLeft(int i2) {
        this.iconLeftBitmaps = m3278(getContext(), i2);
        m3276(getContext());
    }

    public void setIconLeft(Bitmap bitmap) {
        this.iconLeftBitmaps = m3279(bitmap);
        m3276(getContext());
    }

    public void setIconLeft(Drawable drawable) {
        this.iconLeftBitmaps = m3283(drawable);
        m3276(getContext());
    }

    public void setIconLeftRaw(Bitmap bitmap) {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.iconLeftBitmaps = new Bitmap[]{bitmap.copy(config, true), bitmap.copy(config, true), bitmap.copy(config, true), bitmap.copy(config, true)};
        m3276(getContext());
    }

    public void setIconRight(int i2) {
        this.iconRightBitmaps = m3278(getContext(), i2);
        m3276(getContext());
    }

    public void setIconRight(Bitmap bitmap) {
        this.iconRightBitmaps = m3279(bitmap);
        m3276(getContext());
    }

    public void setIconRight(Drawable drawable) {
        this.iconRightBitmaps = m3283(drawable);
        m3276(getContext());
    }

    public void setLengthChecker(ic1 ic1Var) {
    }

    public void setMaxCharacters(int i2) {
        this.maxCharacters = i2;
        m3275();
        m3276(getContext());
        postInvalidate();
    }

    public void setMetHintTextColor(int i2) {
        this.textColorHintStateList = ColorStateList.valueOf(i2);
        m3271(false);
    }

    public void setMetHintTextColor(ColorStateList colorStateList) {
        this.textColorHintStateList = colorStateList;
        m3271(false);
    }

    public void setMetTextColor(int i2) {
        this.textColorStateList = ColorStateList.valueOf(i2);
        m3272(false);
    }

    public void setMetTextColor(ColorStateList colorStateList) {
        this.textColorStateList = colorStateList;
        m3272(false);
    }

    public void setMinBottomTextLines(int i2) {
        this.minBottomTextLines = i2;
        m3275();
        m3276(getContext());
        postInvalidate();
    }

    public void setMinCharacters(int i2) {
        this.minCharacters = i2;
        m3275();
        m3276(getContext());
        postInvalidate();
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        if (this.innerFocusChangeListener == null) {
            super.setOnFocusChangeListener(onFocusChangeListener);
        } else {
            this.outerFocusChangeListener = onFocusChangeListener;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
        super.setPadding(i2, i3, i4, i5);
    }

    public void setPaddings(int i2, int i3, int i4, int i5) {
        this.innerPaddingTop = i3;
        this.innerPaddingBottom = i5;
        this.innerPaddingLeft = i2;
        this.innerPaddingRight = i4;
        m3280(getContext());
    }

    public void setPrimaryColor(int i2) {
        this.primaryColor = i2;
        postInvalidate();
    }

    public void setProgrammaticChange(boolean z) {
        this.programmaticChange = z;
    }

    public void setShowClearButton(boolean z) {
        this.showClearButton = z;
        m3280(getContext());
    }

    public void setSingleLineEllipsis() {
        setSingleLineEllipsis(true);
    }

    public void setSingleLineEllipsis(boolean z) {
        this.singleLineEllipsis = z;
        m3275();
        m3276(getContext());
        postInvalidate();
    }

    public final void setTextProgrammatically(CharSequence charSequence) {
        this.programmaticChange = true;
        setText(charSequence);
        this.programmaticChange = false;
    }

    public void setUnderlineColor(int i2) {
        if (this.underlineColor != i2) {
            this.underlineColor = i2;
            postInvalidate();
        }
    }

    public void setValidateOnFocusLost(boolean z) {
        this.validateOnFocusLost = z;
    }

    public boolean validate() {
        List<jc1> list = this.validators;
        if (list == null || list.isEmpty()) {
            return true;
        }
        getText().length();
        Iterator<jc1> it = this.validators.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            mw.m7332();
            return false;
        }
        setError(null);
        postInvalidate();
        return true;
    }

    public boolean validate(String str, CharSequence charSequence) {
        boolean isValid = isValid(str);
        if (!isValid) {
            setError(charSequence);
        }
        postInvalidate();
        return isValid;
    }

    public boolean validateWith(jc1 jc1Var) {
        getText().length();
        throw null;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m3271(boolean z) {
        ColorStateList colorStateList = this.textColorHintStateList;
        if (colorStateList == null || z) {
            setHintTextColor((this.baseColor & FlexItem.MAX_SIZE) | 1140850688);
        } else {
            setHintTextColor(colorStateList);
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m3272(boolean z) {
        ColorStateList colorStateList = this.textColorStateList;
        if (colorStateList != null && !z) {
            setTextColor(colorStateList);
            return;
        }
        int[][] iArr = {new int[]{R.attr.state_enabled}, EditText.EMPTY_STATE_SET};
        int i2 = this.baseColor & FlexItem.MAX_SIZE;
        ColorStateList colorStateList2 = new ColorStateList(iArr, new int[]{(-553648128) | i2, i2 | 1140850688});
        this.textColorStateList = colorStateList2;
        setTextColor(colorStateList2);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m3273(boolean z) {
        if (TextUtils.isEmpty(getText())) {
            m3271(z);
        } else {
            Editable text = getText();
            setText((CharSequence) null);
            m3271(z);
            setText(text);
            setSelection(text.length());
            this.floatingLabelFraction = 1.0f;
            this.floatingLabelShown = true;
        }
        m3272(z);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean m3274(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int scrollX = getScrollX() + (this.iconLeftBitmaps == null ? 0 : this.iconOuterWidth + this.iconPadding);
        int scrollX2 = getScrollX() + (this.iconRightBitmaps == null ? getWidth() : (getWidth() - this.iconOuterWidth) - this.iconPadding);
        if (!m3270(getContext())) {
            scrollX = scrollX2 - this.iconOuterWidth;
        }
        int height = ((getHeight() + getScrollY()) - getPaddingBottom()) + this.bottomSpacing;
        int i2 = this.iconOuterHeight;
        int i3 = height - i2;
        return x >= ((float) scrollX) && x < ((float) (scrollX + this.iconOuterWidth)) && y >= ((float) i3) && y < ((float) (i3 + i2));
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m3275() {
        int i2 = 1;
        boolean z = this.minCharacters > 0 || this.maxCharacters > 0 || this.singleLineEllipsis || this.tempErrorText != null || this.helperText != null;
        int i3 = this.minBottomTextLines;
        if (i3 > 0) {
            i2 = i3;
        } else if (!z) {
            i2 = 0;
        }
        this.minBottomLines = i2;
        this.currentBottomLines = i2;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m3276(Context context) {
        this.extraPaddingTop = (this.floatingLabelEnabled ? this.floatingLabelTextSize + this.floatingLabelPadding : this.floatingLabelPadding) + this.iconPaddingTop;
        this.textPaint.setTextSize(this.bottomTextSize);
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        int i2 = (int) ((fontMetrics.descent - fontMetrics.ascent) * this.currentBottomLines);
        boolean z = this.hideUnderline;
        int i3 = this.bottomSpacing;
        if (!z) {
            i3 <<= 1;
        }
        this.extraPaddingBottom = i2 + i3;
        this.extraPaddingLeft = this.iconLeftBitmaps == null ? 0 : this.iconOuterWidth + this.iconPadding;
        this.extraPaddingRight = this.iconRightBitmaps != null ? this.iconPadding + this.iconOuterWidth : 0;
        m3280(context);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean m3277() {
        return this.tempErrorText == null && isCharactersCountValid();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Bitmap[] m3278(Context context, int i2) {
        if (i2 != -1) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeResource(context.getResources(), i2, options);
                int max = Math.max(options.outWidth, options.outHeight);
                int i3 = this.iconSize;
                options.inSampleSize = max > i3 ? max / i3 : 1;
                options.inJustDecodeBounds = false;
                return m3279(BitmapFactory.decodeResource(context.getResources(), i2, options));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final Bitmap[] m3279(Bitmap bitmap) {
        int i2;
        if (bitmap != null) {
            try {
                Bitmap[] bitmapArr = new Bitmap[4];
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int max = Math.max(width, height);
                int i3 = this.iconSize;
                if (max != i3 && max > i3) {
                    float f = i3;
                    if (width > i3) {
                        i2 = (int) ((height / width) * f);
                    } else {
                        i3 = (int) ((width / height) * f);
                        i2 = i3;
                    }
                    bitmap = Bitmap.createScaledBitmap(bitmap, i3, i2, false);
                }
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                bitmapArr[0] = bitmap.copy(config, true);
                Canvas canvas = new Canvas(bitmapArr[0]);
                int i4 = this.baseColor;
                int i5 = (b23.m3639(i4) ? -16777216 : -1979711488) | (i4 & FlexItem.MAX_SIZE);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                canvas.drawColor(i5, mode);
                bitmapArr[1] = bitmap.copy(config, true);
                new Canvas(bitmapArr[1]).drawColor(this.primaryColor, mode);
                bitmapArr[2] = bitmap.copy(config, true);
                Canvas canvas2 = new Canvas(bitmapArr[2]);
                int i6 = this.baseColor;
                canvas2.drawColor((b23.m3639(i6) ? 1275068416 : 1107296256) | (16777215 & i6), mode);
                bitmapArr[3] = bitmap.copy(config, true);
                new Canvas(bitmapArr[3]).drawColor(this.errorColor, mode);
                return bitmapArr;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m3280(Context context) {
        int buttonsCount = this.iconOuterWidth * getButtonsCount();
        int i2 = 0;
        if (!m3270(context)) {
            i2 = buttonsCount;
            buttonsCount = 0;
        }
        super.setPadding(this.innerPaddingLeft + this.extraPaddingLeft + buttonsCount, this.innerPaddingTop + this.extraPaddingTop, this.innerPaddingRight + this.extraPaddingRight + i2, this.innerPaddingBottom + this.extraPaddingBottom);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int m3281(int i2) {
        return Math.round(TypedValue.applyDimension(1, i2, getContext().getResources().getDisplayMetrics()));
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m3282(Context context, AttributeSet attributeSet) {
        this.iconSize = m3281(32);
        this.iconOuterWidth = m3281(48);
        this.iconOuterHeight = m3281(32);
        this.bottomSpacing = context.getResources().getDimensionPixelSize(com.turbr00t.idm.R.dimen.inner_components_spacing);
        this.bottomEllipsisSize = context.getResources().getDimensionPixelSize(com.turbr00t.idm.R.dimen.bottom_ellipsis_height);
        boolean m4716 = d43.m4716(context);
        int i2 = m4716 ? -1 : -16777216;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5862);
        this.textColorStateList = obtainStyledAttributes.getColorStateList(28);
        this.textColorHintStateList = obtainStyledAttributes.getColorStateList(29);
        int i3 = 2;
        this.baseColor = obtainStyledAttributes.getColor(2, i2);
        this.highlightExtension = obtainStyledAttributes.getBoolean(18, false);
        Integer m7863 = d43.m4567(context).m7863(null);
        if (m7863 != null) {
            this.baseColor = m7863.intValue();
        }
        this.mForegroundColorSpan = new ForegroundColorSpan(d43.m4483(getContext()));
        if (this.highlightExtension) {
            addTextChangedListener(this.mTextWatcher);
        }
        Integer m7855 = d43.m4567(context).m7855(null);
        this.primaryColor = m7855 != null ? m7855.intValue() : m7863 != null ? m7863.intValue() : obtainStyledAttributes.getColor(26, Color.parseColor(m4716 ? "#CCFFFFFF" : "#7E57C2"));
        setFloatingLabelInternal(obtainStyledAttributes.getInt(7, 0));
        this.errorColor = obtainStyledAttributes.getColor(6, -1619666);
        this.minCharacters = obtainStyledAttributes.getInt(25, 0);
        this.maxCharacters = obtainStyledAttributes.getInt(23, 0);
        this.singleLineEllipsis = obtainStyledAttributes.getBoolean(27, false);
        this.helperText = obtainStyledAttributes.getString(14);
        this.helperTextColor = obtainStyledAttributes.getColor(16, -1);
        this.minBottomTextLines = obtainStyledAttributes.getInt(24, 0);
        String string = obtainStyledAttributes.getString(0);
        if (string != null && !isInEditMode()) {
            Typeface createFromAsset = Typeface.createFromAsset(getContext().getAssets(), string);
            this.accentTypeface = createFromAsset;
            this.textPaint.setTypeface(createFromAsset);
        }
        String string2 = obtainStyledAttributes.getString(30);
        if (string2 != null && !isInEditMode()) {
            Typeface createFromAsset2 = Typeface.createFromAsset(getContext().getAssets(), string2);
            this.typeface = createFromAsset2;
            setTypeface(createFromAsset2);
        }
        String string3 = obtainStyledAttributes.getString(11);
        this.floatingLabelText = string3;
        if (string3 == null) {
            this.floatingLabelText = getHint();
        }
        this.floatingLabelPadding = obtainStyledAttributes.getDimensionPixelSize(10, this.bottomSpacing);
        this.floatingLabelTextSize = obtainStyledAttributes.getDimensionPixelSize(13, context.getResources().getDimensionPixelSize(com.turbr00t.idm.R.dimen.floating_label_text_size));
        this.floatingLabelTextColor = obtainStyledAttributes.getColor(12, -1);
        int i4 = 1;
        this.floatingLabelAnimating = obtainStyledAttributes.getBoolean(9, true);
        this.bottomTextSize = obtainStyledAttributes.getDimensionPixelSize(3, context.getResources().getDimensionPixelSize(com.turbr00t.idm.R.dimen.bottom_text_size));
        this.hideUnderline = obtainStyledAttributes.getBoolean(17, false);
        this.underlineColor = obtainStyledAttributes.getColor(31, 0);
        this.autoValidate = obtainStyledAttributes.getBoolean(1, false);
        this.iconLeftBitmaps = m3278(context, obtainStyledAttributes.getResourceId(19, -1));
        this.iconRightBitmaps = m3278(context, obtainStyledAttributes.getResourceId(22, -1));
        this.showClearButton = obtainStyledAttributes.getBoolean(5, false);
        this.clearButtonBitmaps = m3278(context, com.turbr00t.idm.R.drawable.met_ic_clear);
        this.iconPadding = obtainStyledAttributes.getDimensionPixelSize(20, m3281(16));
        this.iconPaddingTop = obtainStyledAttributes.getDimensionPixelSize(21, 0);
        this.floatingLabelAlwaysShown = obtainStyledAttributes.getBoolean(8, false);
        this.helperTextAlwaysShown = obtainStyledAttributes.getBoolean(15, false);
        this.validateOnFocusLost = obtainStyledAttributes.getBoolean(32, false);
        this.checkCharactersCountAtBeginning = obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom});
        int dimensionPixelSize = obtainStyledAttributes2.getDimensionPixelSize(0, 0);
        this.innerPaddingLeft = obtainStyledAttributes2.getDimensionPixelSize(1, dimensionPixelSize);
        this.innerPaddingTop = obtainStyledAttributes2.getDimensionPixelSize(2, dimensionPixelSize);
        this.innerPaddingRight = obtainStyledAttributes2.getDimensionPixelSize(3, dimensionPixelSize);
        this.innerPaddingBottom = obtainStyledAttributes2.getDimensionPixelSize(4, dimensionPixelSize);
        obtainStyledAttributes2.recycle();
        setBackground(null);
        if (this.singleLineEllipsis) {
            TransformationMethod transformationMethod = getTransformationMethod();
            setSingleLine();
            setTransformationMethod(transformationMethod);
        }
        m3275();
        m3276(context);
        m3273(false);
        addTextChangedListener(new ti1(this, i3));
        a aVar = new a(this);
        this.innerFocusChangeListener = aVar;
        super.setOnFocusChangeListener(aVar);
        addTextChangedListener(new ti1(this, i4));
        m3286();
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Bitmap[] m3283(Drawable drawable) {
        if (drawable != null) {
            try {
                Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
                int i2 = this.iconSize;
                return m3279(Bitmap.createScaledBitmap(createBitmap, i2, i2, false));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final String m3284(Context context) {
        StringBuilder sb;
        int i2;
        int i3;
        if (this.minCharacters > 0) {
            int i4 = this.maxCharacters;
            boolean m3270 = m3270(context);
            if (i4 <= 0) {
                if (!m3270) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(getText().length());
                    sb2.append(" / ");
                    return vs1.m9731(sb2, this.minCharacters, "+");
                }
                sb = new StringBuilder("+");
            } else if (m3270) {
                sb = new StringBuilder();
                sb.append(this.maxCharacters);
                sb.append("-");
            } else {
                sb = new StringBuilder();
                sb.append(getText().length());
                sb.append(" / ");
                sb.append(this.minCharacters);
                sb.append("-");
                i3 = this.maxCharacters;
            }
            i2 = this.minCharacters;
            sb.append(i2);
            sb.append(" / ");
            i3 = getText().length();
        } else if (m3270(context)) {
            sb = new StringBuilder();
            i2 = this.maxCharacters;
            sb.append(i2);
            sb.append(" / ");
            i3 = getText().length();
        } else {
            sb = new StringBuilder();
            sb.append(getText().length());
            sb.append(" / ");
            i3 = this.maxCharacters;
        }
        sb.append(i3);
        return sb.toString();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m3285(Context context) {
        int max;
        if (getWidth() == 0) {
            return false;
        }
        this.textPaint.setTextSize(this.bottomTextSize);
        if (this.tempErrorText == null && this.helperText == null) {
            max = this.minBottomLines;
        } else {
            Layout.Alignment alignment = ((getGravity() & 5) == 5 || m3270(context)) ? Layout.Alignment.ALIGN_OPPOSITE : (getGravity() & 3) == 3 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
            String str = this.tempErrorText;
            if (str == null) {
                str = this.helperText;
            }
            StaticLayout staticLayout = new StaticLayout(str, this.textPaint, (((getWidth() - (m3270(context) ? (this.minCharacters > 0 || this.maxCharacters > 0) ? (int) this.textPaint.measureText(m3284(context)) : 0 : getBottomEllipsisWidth())) - (m3270(context) ? getBottomEllipsisWidth() : (this.minCharacters > 0 || this.maxCharacters > 0) ? (int) this.textPaint.measureText(m3284(context)) : 0)) - getPaddingLeft()) - getPaddingRight(), alignment, 1.0f, 0.0f, true);
            this.textLayout = staticLayout;
            max = Math.max(staticLayout.getLineCount(), this.minBottomTextLines);
        }
        float f = max;
        if (this.bottomLines != f) {
            yq1 yq1Var = this.bottomLinesAnimator;
            if (yq1Var == null) {
                this.bottomLinesAnimator = yq1.m10175(this, "currentBottomLines", f);
            } else {
                yq1Var.mo3347();
                this.bottomLinesAnimator.mo6466(f);
            }
            this.bottomLinesAnimator.m6477(false);
        }
        this.bottomLines = f;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0025, code lost:
    
        if (r0 <= r2) goto L19;
     */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3286() {
        boolean z;
        if ((this.firstShown || this.checkCharactersCountAtBeginning) && (this.minCharacters > 0 || this.maxCharacters > 0)) {
            Editable text = getText();
            z = false;
            int length = text == null ? 0 : text.length();
            if (length >= this.minCharacters) {
                int i2 = this.maxCharacters;
                if (i2 > 0) {
                }
            }
            this.charactersCountValid = z;
        }
        z = true;
        this.charactersCountValid = z;
    }
}
